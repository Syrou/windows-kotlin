@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.media.mediaplayer

import kotlinx.cinterop.*
import windows.runtime.*

val CLSID_XFeedsManager: CValue<GUID> get() = guidOf(0xfe6b11c3u, 0xc72eu, 0x4061u, 0x86c69d163121f229uL)

const val WMPGC_FLAGS_ALLOW_PREROLL: UInt = 0x1u

const val WMPGC_FLAGS_SUPPRESS_DIALOGS: UInt = 0x2u

const val WMPGC_FLAGS_IGNORE_AV_SYNC: UInt = 0x4u

const val WMPGC_FLAGS_DISABLE_PLUGINS: UInt = 0x8u

const val WMPGC_FLAGS_USE_CUSTOM_GRAPH: UInt = 0x10u

const val WMPUE_EC_USER: UInt = 0x8100u

const val WMP_MDRT_FLAGS_UNREPORTED_DELETED_ITEMS: UInt = 0x1u

const val WMP_MDRT_FLAGS_UNREPORTED_ADDED_ITEMS: UInt = 0x2u

const val IOCTL_WMP_METADATA_ROUND_TRIP: UInt = 0x31504d57u

const val IOCTL_WMP_DEVICE_CAN_SYNC: UInt = 0x32504d57u

const val EFFECT_CANGOFULLSCREEN: UInt = 0x1u

const val EFFECT_HASPROPERTYPAGE: UInt = 0x2u

const val EFFECT_VARIABLEFREQSTEP: UInt = 0x4u

const val EFFECT_WINDOWEDONLY: UInt = 0x8u

const val EFFECT2_FULLSCREENEXCLUSIVE: UInt = 0x10u

const val SA_BUFFER_SIZE: UInt = 0x400u

const val PLUGIN_INSTALLREGKEY: String = "Software\\Microsoft\\MediaPlayer\\UIPlugins"

const val PLUGIN_INSTALLREGKEY_FRIENDLYNAME: String = "FriendlyName"

const val PLUGIN_INSTALLREGKEY_DESCRIPTION: String = "Description"

const val PLUGIN_INSTALLREGKEY_CAPABILITIES: String = "Capabilities"

const val PLUGIN_INSTALLREGKEY_UNINSTALL: String = "UninstallPath"

const val PLUGIN_TYPE_BACKGROUND: UInt = 0x1u

const val PLUGIN_TYPE_SEPARATEWINDOW: UInt = 0x2u

const val PLUGIN_TYPE_DISPLAYAREA: UInt = 0x3u

const val PLUGIN_TYPE_SETTINGSAREA: UInt = 0x4u

const val PLUGIN_TYPE_METADATAAREA: UInt = 0x5u

const val PLUGIN_FLAGS_HASPROPERTYPAGE: UInt = 0x80000000u

const val PLUGIN_FLAGS_INSTALLAUTORUN: UInt = 0x40000000u

const val PLUGIN_FLAGS_LAUNCHPROPERTYPAGE: UInt = 0x20000000u

const val PLUGIN_FLAGS_ACCEPTSMEDIA: UInt = 0x10000000u

const val PLUGIN_FLAGS_ACCEPTSPLAYLISTS: UInt = 0x8000000u

const val PLUGIN_FLAGS_HASPRESETS: UInt = 0x4000000u

const val PLUGIN_FLAGS_HIDDEN: UInt = 0x2000000u

const val PLUGIN_MISC_PRESETCOUNT: String = "PresetCount"

const val PLUGIN_MISC_PRESETNAMES: String = "PresetNames"

const val PLUGIN_MISC_CURRENTPRESET: String = "CurrentPreset"

const val PLUGIN_SEPARATEWINDOW_RESIZABLE: String = "Resizable"

const val PLUGIN_SEPARATEWINDOW_DEFAULTWIDTH: String = "DefaultWidth"

const val PLUGIN_SEPARATEWINDOW_DEFAULTHEIGHT: String = "DefaultHeight"

const val PLUGIN_SEPARATEWINDOW_MINWIDTH: String = "MinWidth"

const val PLUGIN_SEPARATEWINDOW_MINHEIGHT: String = "MinHeight"

const val PLUGIN_SEPARATEWINDOW_MAXWIDTH: String = "MaxWidth"

const val PLUGIN_SEPARATEWINDOW_MAXHEIGHT: String = "MaxHeight"

const val PLUGIN_MISC_QUERYDESTROY: String = "QueryDestroy"

const val PLUGIN_ALL_MEDIASENDTO: String = "MediaSendTo"

const val PLUGIN_ALL_PLAYLISTSENDTO: String = "PlaylistSendTo"

const val SUBSCRIPTION_CAP_DEVICEAVAILABLE: UInt = 0x10u

const val SUBSCRIPTION_CAP_BACKGROUNDPROCESSING: UInt = 0x8u

const val SUBSCRIPTION_CAP_IS_CONTENTPARTNER: UInt = 0x40u

const val SUBSCRIPTION_CAP_ALTLOGIN: UInt = 0x80u

const val SUBSCRIPTION_CAP_ALLOWPLAY: UInt = 0x1u

const val SUBSCRIPTION_CAP_ALLOWCDBURN: UInt = 0x2u

const val SUBSCRIPTION_CAP_ALLOWPDATRANSFER: UInt = 0x4u

const val SUBSCRIPTION_CAP_PREPAREFORSYNC: UInt = 0x20u

const val SUBSCRIPTION_V1_CAPS: UInt = 0xfu

const val SUBSCRIPTION_CAP_UILESSMODE_ALLOWPLAY: UInt = 0x100u

const val WMP_SUBSCR_DL_TYPE_BACKGROUND: String = "background"

const val WMP_SUBSCR_DL_TYPE_REALTIME: String = "real time"

const val DISPID_FEEDS_RootFolder: UInt = 0x1000u

const val DISPID_FEEDS_IsSubscribed: UInt = 0x1001u

const val DISPID_FEEDS_ExistsFeed: UInt = 0x1002u

const val DISPID_FEEDS_GetFeed: UInt = 0x1003u

const val DISPID_FEEDS_ExistsFolder: UInt = 0x1004u

const val DISPID_FEEDS_GetFolder: UInt = 0x1005u

const val DISPID_FEEDS_DeleteFeed: UInt = 0x1006u

const val DISPID_FEEDS_DeleteFolder: UInt = 0x1007u

const val DISPID_FEEDS_GetFeedByUrl: UInt = 0x1008u

const val DISPID_FEEDS_BackgroundSync: UInt = 0x1009u

const val DISPID_FEEDS_BackgroundSyncStatus: UInt = 0x100au

const val DISPID_FEEDS_DefaultInterval: UInt = 0x100bu

const val DISPID_FEEDS_AsyncSyncAll: UInt = 0x100cu

const val DISPID_FEEDS_Normalize: UInt = 0x100du

const val DISPID_FEEDS_ItemCountLimit: UInt = 0x100eu

const val DISPID_FEEDSENUM_Count: UInt = 0x2000u

const val DISPID_FEEDSENUM_Item: UInt = 0x2001u

const val DISPID_FEEDFOLDER_Feeds: UInt = 0x3000u

const val DISPID_FEEDFOLDER_Subfolders: UInt = 0x3001u

const val DISPID_FEEDFOLDER_CreateFeed: UInt = 0x3002u

const val DISPID_FEEDFOLDER_CreateSubfolder: UInt = 0x3003u

const val DISPID_FEEDFOLDER_ExistsFeed: UInt = 0x3004u

const val DISPID_FEEDFOLDER_GetFeed: UInt = 0x3005u

const val DISPID_FEEDFOLDER_ExistsSubfolder: UInt = 0x3006u

const val DISPID_FEEDFOLDER_GetSubfolder: UInt = 0x3007u

const val DISPID_FEEDFOLDER_Delete: UInt = 0x3008u

const val DISPID_FEEDFOLDER_Name: UInt = 0x3009u

const val DISPID_FEEDFOLDER_Rename: UInt = 0x300au

const val DISPID_FEEDFOLDER_Path: UInt = 0x300bu

const val DISPID_FEEDFOLDER_Move: UInt = 0x300cu

const val DISPID_FEEDFOLDER_Parent: UInt = 0x300du

const val DISPID_FEEDFOLDER_IsRoot: UInt = 0x300eu

const val DISPID_FEEDFOLDER_TotalUnreadItemCount: UInt = 0x300fu

const val DISPID_FEEDFOLDER_TotalItemCount: UInt = 0x3010u

const val DISPID_FEEDFOLDER_GetWatcher: UInt = 0x3011u

const val DISPID_FEED_Xml: UInt = 0x4000u

const val DISPID_FEED_Name: UInt = 0x4001u

const val DISPID_FEED_Rename: UInt = 0x4002u

const val DISPID_FEED_Url: UInt = 0x4003u

const val DISPID_FEED_LocalId: UInt = 0x4004u

const val DISPID_FEED_Path: UInt = 0x4005u

const val DISPID_FEED_Move: UInt = 0x4006u

const val DISPID_FEED_Parent: UInt = 0x4007u

const val DISPID_FEED_LastWriteTime: UInt = 0x4008u

const val DISPID_FEED_Delete: UInt = 0x4009u

const val DISPID_FEED_Download: UInt = 0x400au

const val DISPID_FEED_AsyncDownload: UInt = 0x400bu

const val DISPID_FEED_CancelAsyncDownload: UInt = 0x400cu

const val DISPID_FEED_Interval: UInt = 0x400du

const val DISPID_FEED_SyncSetting: UInt = 0x400eu

const val DISPID_FEED_LastDownloadTime: UInt = 0x400fu

const val DISPID_FEED_LocalEnclosurePath: UInt = 0x4010u

const val DISPID_FEED_Items: UInt = 0x4011u

const val DISPID_FEED_GetItem: UInt = 0x4012u

const val DISPID_FEED_Title: UInt = 0x4013u

const val DISPID_FEED_Description: UInt = 0x4014u

const val DISPID_FEED_Link: UInt = 0x4015u

const val DISPID_FEED_Image: UInt = 0x4016u

const val DISPID_FEED_LastBuildDate: UInt = 0x4017u

const val DISPID_FEED_PubDate: UInt = 0x4018u

const val DISPID_FEED_Ttl: UInt = 0x4019u

const val DISPID_FEED_Language: UInt = 0x401au

const val DISPID_FEED_Copyright: UInt = 0x401bu

const val DISPID_FEED_DownloadEnclosuresAutomatically: UInt = 0x401cu

const val DISPID_FEED_DownloadStatus: UInt = 0x401du

const val DISPID_FEED_LastDownloadError: UInt = 0x401eu

const val DISPID_FEED_Merge: UInt = 0x401fu

const val DISPID_FEED_DownloadUrl: UInt = 0x4020u

const val DISPID_FEED_IsList: UInt = 0x4021u

const val DISPID_FEED_MarkAllItemsRead: UInt = 0x4022u

const val DISPID_FEED_GetWatcher: UInt = 0x4023u

const val DISPID_FEED_UnreadItemCount: UInt = 0x4024u

const val DISPID_FEED_ItemCount: UInt = 0x4025u

const val DISPID_FEED_MaxItemCount: UInt = 0x4026u

const val DISPID_FEED_GetItemByEffectiveId: UInt = 0x4027u

const val DISPID_FEED_LastItemDownloadTime: UInt = 0x4028u

const val DISPID_FEED_Username: UInt = 0x4029u

const val DISPID_FEED_Password: UInt = 0x402au

const val DISPID_FEED_SetCredentials: UInt = 0x402bu

const val DISPID_FEED_ClearCredentials: UInt = 0x402cu

const val DISPID_FEEDITEM_Xml: UInt = 0x5000u

const val DISPID_FEEDITEM_Title: UInt = 0x5001u

const val DISPID_FEEDITEM_Link: UInt = 0x5002u

const val DISPID_FEEDITEM_Guid: UInt = 0x5003u

const val DISPID_FEEDITEM_Description: UInt = 0x5004u

const val DISPID_FEEDITEM_PubDate: UInt = 0x5005u

const val DISPID_FEEDITEM_Comments: UInt = 0x5006u

const val DISPID_FEEDITEM_Author: UInt = 0x5007u

const val DISPID_FEEDITEM_Enclosure: UInt = 0x5008u

const val DISPID_FEEDITEM_IsRead: UInt = 0x5009u

const val DISPID_FEEDITEM_LocalId: UInt = 0x500au

const val DISPID_FEEDITEM_Parent: UInt = 0x500bu

const val DISPID_FEEDITEM_Delete: UInt = 0x500cu

const val DISPID_FEEDITEM_DownloadUrl: UInt = 0x500du

const val DISPID_FEEDITEM_LastDownloadTime: UInt = 0x500eu

const val DISPID_FEEDITEM_Modified: UInt = 0x500fu

const val DISPID_FEEDITEM_EffectiveId: UInt = 0x5010u

const val DISPID_FEEDENCLOSURE_Url: UInt = 0x6000u

const val DISPID_FEEDENCLOSURE_Type: UInt = 0x6001u

const val DISPID_FEEDENCLOSURE_Length: UInt = 0x6002u

const val DISPID_FEEDENCLOSURE_AsyncDownload: UInt = 0x6003u

const val DISPID_FEEDENCLOSURE_CancelAsyncDownload: UInt = 0x6004u

const val DISPID_FEEDENCLOSURE_DownloadStatus: UInt = 0x6005u

const val DISPID_FEEDENCLOSURE_LastDownloadError: UInt = 0x6006u

const val DISPID_FEEDENCLOSURE_LocalPath: UInt = 0x6007u

const val DISPID_FEEDENCLOSURE_Parent: UInt = 0x6008u

const val DISPID_FEEDENCLOSURE_DownloadUrl: UInt = 0x6009u

const val DISPID_FEEDENCLOSURE_DownloadMimeType: UInt = 0x600au

const val DISPID_FEEDENCLOSURE_RemoveFile: UInt = 0x600bu

const val DISPID_FEEDENCLOSURE_SetFile: UInt = 0x600cu

const val DISPID_FEEDFOLDEREVENTS_Error: UInt = 0x7000u

const val DISPID_FEEDFOLDEREVENTS_FolderAdded: UInt = 0x7001u

const val DISPID_FEEDFOLDEREVENTS_FolderDeleted: UInt = 0x7002u

const val DISPID_FEEDFOLDEREVENTS_FolderRenamed: UInt = 0x7003u

const val DISPID_FEEDFOLDEREVENTS_FolderMovedFrom: UInt = 0x7004u

const val DISPID_FEEDFOLDEREVENTS_FolderMovedTo: UInt = 0x7005u

const val DISPID_FEEDFOLDEREVENTS_FolderItemCountChanged: UInt = 0x7006u

const val DISPID_FEEDFOLDEREVENTS_FeedAdded: UInt = 0x7007u

const val DISPID_FEEDFOLDEREVENTS_FeedDeleted: UInt = 0x7008u

const val DISPID_FEEDFOLDEREVENTS_FeedRenamed: UInt = 0x7009u

const val DISPID_FEEDFOLDEREVENTS_FeedUrlChanged: UInt = 0x700au

const val DISPID_FEEDFOLDEREVENTS_FeedMovedFrom: UInt = 0x700bu

const val DISPID_FEEDFOLDEREVENTS_FeedMovedTo: UInt = 0x700cu

const val DISPID_FEEDFOLDEREVENTS_FeedDownloading: UInt = 0x700du

const val DISPID_FEEDFOLDEREVENTS_FeedDownloadCompleted: UInt = 0x700eu

const val DISPID_FEEDFOLDEREVENTS_FeedItemCountChanged: UInt = 0x700fu

const val DISPID_FEEDEVENTS_Error: UInt = 0x8000u

const val DISPID_FEEDEVENTS_FeedDeleted: UInt = 0x8001u

const val DISPID_FEEDEVENTS_FeedRenamed: UInt = 0x8002u

const val DISPID_FEEDEVENTS_FeedUrlChanged: UInt = 0x8003u

const val DISPID_FEEDEVENTS_FeedMoved: UInt = 0x8004u

const val DISPID_FEEDEVENTS_FeedDownloading: UInt = 0x8005u

const val DISPID_FEEDEVENTS_FeedDownloadCompleted: UInt = 0x8006u

const val DISPID_FEEDEVENTS_FeedItemCountChanged: UInt = 0x8007u

const val DISPID_DELTA: UInt = 0x32u

const val DISPID_WMPCORE_BASE: UInt = 0x0u

const val DISPID_WMPCORE_URL: UInt = 0x1u

const val DISPID_WMPCORE_OPENSTATE: UInt = 0x2u

const val DISPID_WMPCORE_CLOSE: UInt = 0x3u

const val DISPID_WMPCORE_CONTROLS: UInt = 0x4u

const val DISPID_WMPCORE_SETTINGS: UInt = 0x5u

const val DISPID_WMPCORE_CURRENTMEDIA: UInt = 0x6u

const val DISPID_WMPCORE_NETWORK: UInt = 0x7u

const val DISPID_WMPCORE_MEDIACOLLECTION: UInt = 0x8u

const val DISPID_WMPCORE_PLAYLISTCOLLECTION: UInt = 0x9u

const val DISPID_WMPCORE_PLAYSTATE: UInt = 0xau

const val DISPID_WMPCORE_VERSIONINFO: UInt = 0xbu

const val DISPID_WMPCORE_LAUNCHURL: UInt = 0xcu

const val DISPID_WMPCORE_CURRENTPLAYLIST: UInt = 0xdu

const val DISPID_WMPCORE_CDROMCOLLECTION: UInt = 0xeu

const val DISPID_WMPCORE_CLOSEDCAPTION: UInt = 0xfu

const val DISPID_WMPCORE_ISONLINE: UInt = 0x10u

const val DISPID_WMPCORE_ERROR: UInt = 0x11u

const val DISPID_WMPCORE_STATUS: UInt = 0x12u

const val DISPID_WMPCORE_LAST: UInt = 0x12u

const val DISPID_WMPOCX_BASE: UInt = 0x12u

const val DISPID_WMPOCX_ENABLED: UInt = 0x13u

const val DISPID_WMPOCX_TRANSPARENTATSTART: UInt = 0x14u

const val DISPID_WMPOCX_FULLSCREEN: UInt = 0x15u

const val DISPID_WMPOCX_ENABLECONTEXTMENU: UInt = 0x16u

const val DISPID_WMPOCX_UIMODE: UInt = 0x17u

const val DISPID_WMPOCX_LAST: UInt = 0x17u

const val DISPID_WMPOCX2_BASE: UInt = 0x17u

const val DISPID_WMPOCX2_STRETCHTOFIT: UInt = 0x18u

const val DISPID_WMPOCX2_WINDOWLESSVIDEO: UInt = 0x19u

const val DISPID_WMPOCX4_ISREMOTE: UInt = 0x1au

const val DISPID_WMPOCX4_PLAYERAPPLICATION: UInt = 0x1bu

const val DISPID_WMPOCX4_OPENPLAYER: UInt = 0x1cu

const val DISPID_WMPCORE2_BASE: UInt = 0x27u

const val DISPID_WMPCORE2_DVD: UInt = 0x28u

const val DISPID_WMPCORE3_NEWPLAYLIST: UInt = 0x29u

const val DISPID_WMPCORE3_NEWMEDIA: UInt = 0x2au

const val DISPID_WMPCONTROLS_PLAY: UInt = 0x33u

const val DISPID_WMPCONTROLS_STOP: UInt = 0x34u

const val DISPID_WMPCONTROLS_PAUSE: UInt = 0x35u

const val DISPID_WMPCONTROLS_FASTFORWARD: UInt = 0x36u

const val DISPID_WMPCONTROLS_FASTREVERSE: UInt = 0x37u

const val DISPID_WMPCONTROLS_CURRENTPOSITION: UInt = 0x38u

const val DISPID_WMPCONTROLS_CURRENTPOSITIONSTRING: UInt = 0x39u

const val DISPID_WMPCONTROLS_NEXT: UInt = 0x3au

const val DISPID_WMPCONTROLS_PREVIOUS: UInt = 0x3bu

const val DISPID_WMPCONTROLS_CURRENTITEM: UInt = 0x3cu

const val DISPID_WMPCONTROLS_CURRENTMARKER: UInt = 0x3du

const val DISPID_WMPCONTROLS_ISAVAILABLE: UInt = 0x3eu

const val DISPID_WMPCONTROLS_PLAYITEM: UInt = 0x3fu

const val DISPID_WMPCONTROLS2_STEP: UInt = 0x40u

const val DISPID_WMPCONTROLS3_AUDIOLANGUAGECOUNT: UInt = 0x41u

const val DISPID_WMPCONTROLS3_GETAUDIOLANGUAGEID: UInt = 0x42u

const val DISPID_WMPCONTROLS3_GETAUDIOLANGUAGEDESC: UInt = 0x43u

const val DISPID_WMPCONTROLS3_CURRENTAUDIOLANGUAGE: UInt = 0x44u

const val DISPID_WMPCONTROLS3_CURRENTAUDIOLANGUAGEINDEX: UInt = 0x45u

const val DISPID_WMPCONTROLS3_GETLANGUAGENAME: UInt = 0x46u

const val DISPID_WMPCONTROLS3_CURRENTPOSITIONTIMECODE: UInt = 0x47u

const val DISPID_WMPCONTROLSFAKE_TIMECOMPRESSION: UInt = 0x48u

const val DISPID_WMPSETTINGS_AUTOSTART: UInt = 0x65u

const val DISPID_WMPSETTINGS_BALANCE: UInt = 0x66u

const val DISPID_WMPSETTINGS_INVOKEURLS: UInt = 0x67u

const val DISPID_WMPSETTINGS_MUTE: UInt = 0x68u

const val DISPID_WMPSETTINGS_PLAYCOUNT: UInt = 0x69u

const val DISPID_WMPSETTINGS_RATE: UInt = 0x6au

const val DISPID_WMPSETTINGS_VOLUME: UInt = 0x6bu

const val DISPID_WMPSETTINGS_BASEURL: UInt = 0x6cu

const val DISPID_WMPSETTINGS_DEFAULTFRAME: UInt = 0x6du

const val DISPID_WMPSETTINGS_GETMODE: UInt = 0x6eu

const val DISPID_WMPSETTINGS_SETMODE: UInt = 0x6fu

const val DISPID_WMPSETTINGS_ENABLEERRORDIALOGS: UInt = 0x70u

const val DISPID_WMPSETTINGS_ISAVAILABLE: UInt = 0x71u

const val DISPID_WMPSETTINGS2_DEFAULTAUDIOLANGUAGE: UInt = 0x72u

const val DISPID_WMPSETTINGS2_LIBRARYACCESSRIGHTS: UInt = 0x73u

const val DISPID_WMPSETTINGS2_REQUESTLIBRARYACCESSRIGHTS: UInt = 0x74u

const val DISPID_WMPPLAYLIST_COUNT: UInt = 0xc9u

const val DISPID_WMPPLAYLIST_NAME: UInt = 0xcau

const val DISPID_WMPPLAYLIST_GETITEMINFO: UInt = 0xcbu

const val DISPID_WMPPLAYLIST_SETITEMINFO: UInt = 0xccu

const val DISPID_WMPPLAYLIST_CLEAR: UInt = 0xcdu

const val DISPID_WMPPLAYLIST_INSERTITEM: UInt = 0xceu

const val DISPID_WMPPLAYLIST_APPENDITEM: UInt = 0xcfu

const val DISPID_WMPPLAYLIST_REMOVEITEM: UInt = 0xd0u

const val DISPID_WMPPLAYLIST_MOVEITEM: UInt = 0xd1u

const val DISPID_WMPPLAYLIST_ATTRIBUTECOUNT: UInt = 0xd2u

const val DISPID_WMPPLAYLIST_ATTRIBUTENAME: UInt = 0xd3u

const val DISPID_WMPPLAYLIST_ITEM: UInt = 0xd4u

const val DISPID_WMPPLAYLIST_ISIDENTICAL: UInt = 0xd5u

const val DISPID_WMPCDROM_DRIVESPECIFIER: UInt = 0xfbu

const val DISPID_WMPCDROM_PLAYLIST: UInt = 0xfcu

const val DISPID_WMPCDROM_EJECT: UInt = 0xfdu

const val DISPID_WMPCDROMCOLLECTION_COUNT: UInt = 0x12du

const val DISPID_WMPCDROMCOLLECTION_ITEM: UInt = 0x12eu

const val DISPID_WMPCDROMCOLLECTION_GETBYDRIVESPECIFIER: UInt = 0x12fu

const val DISPID_WMPCDROMCOLLECTION_STARTMONITORINGCDROMS: UInt = 0x130u

const val DISPID_WMPCDROMCOLLECTION_STOPMONITORINGCDROMS: UInt = 0x131u

const val DISPID_WMPSTRINGCOLLECTION_COUNT: UInt = 0x191u

const val DISPID_WMPSTRINGCOLLECTION_ITEM: UInt = 0x192u

const val DISPID_WMPMEDIACOLLECTION_ADD: UInt = 0x1c4u

const val DISPID_WMPMEDIACOLLECTION_GETALL: UInt = 0x1c5u

const val DISPID_WMPMEDIACOLLECTION_GETBYNAME: UInt = 0x1c6u

const val DISPID_WMPMEDIACOLLECTION_GETBYGENRE: UInt = 0x1c7u

const val DISPID_WMPMEDIACOLLECTION_GETBYAUTHOR: UInt = 0x1c8u

const val DISPID_WMPMEDIACOLLECTION_GETBYALBUM: UInt = 0x1c9u

const val DISPID_WMPMEDIACOLLECTION_GETBYATTRIBUTE: UInt = 0x1cau

const val DISPID_WMPMEDIACOLLECTION_REMOVE: UInt = 0x1cbu

const val DISPID_WMPMEDIACOLLECTION_GETATTRIBUTESTRINGCOLLECTION: UInt = 0x1cdu

const val DISPID_WMPMEDIACOLLECTION_NEWQUERY: UInt = 0x1ceu

const val DISPID_WMPMEDIACOLLECTION_STARTMONITORING: UInt = 0x1cfu

const val DISPID_WMPMEDIACOLLECTION_STOPMONITORING: UInt = 0x1d0u

const val DISPID_WMPMEDIACOLLECTION_STARTCONTENTSCAN: UInt = 0x1d1u

const val DISPID_WMPMEDIACOLLECTION_STOPCONTENTSCAN: UInt = 0x1d2u

const val DISPID_WMPMEDIACOLLECTION_STARTSEARCH: UInt = 0x1d3u

const val DISPID_WMPMEDIACOLLECTION_STOPSEARCH: UInt = 0x1d4u

const val DISPID_WMPMEDIACOLLECTION_UPDATEMETADATA: UInt = 0x1d5u

const val DISPID_WMPMEDIACOLLECTION_GETMEDIAATOM: UInt = 0x1d6u

const val DISPID_WMPMEDIACOLLECTION_SETDELETED: UInt = 0x1d7u

const val DISPID_WMPMEDIACOLLECTION_ISDELETED: UInt = 0x1d8u

const val DISPID_WMPMEDIACOLLECTION_GETBYQUERYDESCRIPTION: UInt = 0x1d9u

const val DISPID_WMPMEDIACOLLECTION_FREEZECOLLECTIONCHANGE: UInt = 0x1dau

const val DISPID_WMPMEDIACOLLECTION_UNFREEZECOLLECTIONCHANGE: UInt = 0x1dbu

const val DISPID_WMPMEDIACOLLECTION_POSTCOLLECTIONCHANGE: UInt = 0x1dcu

const val DISPID_WMPPLAYLISTARRAY_COUNT: UInt = 0x1f5u

const val DISPID_WMPPLAYLISTARRAY_ITEM: UInt = 0x1f6u

const val DISPID_WMPPLAYLISTCOLLECTION_NEWPLAYLIST: UInt = 0x228u

const val DISPID_WMPPLAYLISTCOLLECTION_GETALL: UInt = 0x229u

const val DISPID_WMPPLAYLISTCOLLECTION_GETBYNAME: UInt = 0x22au

const val DISPID_WMPPLAYLISTCOLLECTION_GETBYQUERYDESCRIPTION: UInt = 0x22bu

const val DISPID_WMPPLAYLISTCOLLECTION_REMOVE: UInt = 0x22cu

const val DISPID_WMPPLAYLISTCOLLECTION_NEWQUERY: UInt = 0x22du

const val DISPID_WMPPLAYLISTCOLLECTION_STARTMONITORING: UInt = 0x22eu

const val DISPID_WMPPLAYLISTCOLLECTION_STOPMONITORING: UInt = 0x22fu

const val DISPID_WMPPLAYLISTCOLLECTION_SETDELETED: UInt = 0x230u

const val DISPID_WMPPLAYLISTCOLLECTION_ISDELETED: UInt = 0x231u

const val DISPID_WMPPLAYLISTCOLLECTION_IMPORTPLAYLIST: UInt = 0x232u

const val DISPID_WMPMEDIA_SOURCEURL: UInt = 0x2efu

const val DISPID_WMPMEDIA_IMAGESOURCEWIDTH: UInt = 0x2f0u

const val DISPID_WMPMEDIA_IMAGESOURCEHEIGHT: UInt = 0x2f1u

const val DISPID_WMPMEDIA_MARKERCOUNT: UInt = 0x2f2u

const val DISPID_WMPMEDIA_GETMARKERTIME: UInt = 0x2f3u

const val DISPID_WMPMEDIA_GETMARKERNAME: UInt = 0x2f4u

const val DISPID_WMPMEDIA_DURATION: UInt = 0x2f5u

const val DISPID_WMPMEDIA_DURATIONSTRING: UInt = 0x2f6u

const val DISPID_WMPMEDIA_ATTRIBUTECOUNT: UInt = 0x2f7u

const val DISPID_WMPMEDIA_GETATTRIBUTENAME: UInt = 0x2f8u

const val DISPID_WMPMEDIA_GETITEMINFO: UInt = 0x2f9u

const val DISPID_WMPMEDIA_SETITEMINFO: UInt = 0x2fau

const val DISPID_WMPMEDIA_ISIDENTICAL: UInt = 0x2fbu

const val DISPID_WMPMEDIA_NAME: UInt = 0x2fcu

const val DISPID_WMPMEDIA_GETITEMINFOBYATOM: UInt = 0x2fdu

const val DISPID_WMPMEDIA_ISMEMBEROF: UInt = 0x2feu

const val DISPID_WMPMEDIA_ISREADONLYITEM: UInt = 0x2ffu

const val DISPID_WMPMEDIA2_ERROR: UInt = 0x300u

const val DISPID_WMPMEDIA3_GETATTRIBUTECOUNTBYTYPE: UInt = 0x301u

const val DISPID_WMPMEDIA3_GETITEMINFOBYTYPE: UInt = 0x302u

const val DISPID_WMPNETWORK_BANDWIDTH: UInt = 0x321u

const val DISPID_WMPNETWORK_RECOVEREDPACKETS: UInt = 0x322u

const val DISPID_WMPNETWORK_SOURCEPROTOCOL: UInt = 0x323u

const val DISPID_WMPNETWORK_RECEIVEDPACKETS: UInt = 0x324u

const val DISPID_WMPNETWORK_LOSTPACKETS: UInt = 0x325u

const val DISPID_WMPNETWORK_RECEPTIONQUALITY: UInt = 0x326u

const val DISPID_WMPNETWORK_BUFFERINGCOUNT: UInt = 0x327u

const val DISPID_WMPNETWORK_BUFFERINGPROGRESS: UInt = 0x328u

const val DISPID_WMPNETWORK_BUFFERINGTIME: UInt = 0x329u

const val DISPID_WMPNETWORK_FRAMERATE: UInt = 0x32au

const val DISPID_WMPNETWORK_MAXBITRATE: UInt = 0x32bu

const val DISPID_WMPNETWORK_BITRATE: UInt = 0x32cu

const val DISPID_WMPNETWORK_GETPROXYSETTINGS: UInt = 0x32du

const val DISPID_WMPNETWORK_SETPROXYSETTINGS: UInt = 0x32eu

const val DISPID_WMPNETWORK_GETPROXYNAME: UInt = 0x32fu

const val DISPID_WMPNETWORK_SETPROXYNAME: UInt = 0x330u

const val DISPID_WMPNETWORK_GETPROXYPORT: UInt = 0x331u

const val DISPID_WMPNETWORK_SETPROXYPORT: UInt = 0x332u

const val DISPID_WMPNETWORK_GETPROXYEXCEPTIONLIST: UInt = 0x333u

const val DISPID_WMPNETWORK_SETPROXYEXCEPTIONLIST: UInt = 0x334u

const val DISPID_WMPNETWORK_GETPROXYBYPASSFORLOCAL: UInt = 0x335u

const val DISPID_WMPNETWORK_SETPROXYBYPASSFORLOCAL: UInt = 0x336u

const val DISPID_WMPNETWORK_MAXBANDWIDTH: UInt = 0x337u

const val DISPID_WMPNETWORK_DOWNLOADPROGRESS: UInt = 0x338u

const val DISPID_WMPNETWORK_ENCODEDFRAMERATE: UInt = 0x339u

const val DISPID_WMPNETWORK_FRAMESSKIPPED: UInt = 0x33au

const val DISPID_WMPERROR_CLEARERRORQUEUE: UInt = 0x353u

const val DISPID_WMPERROR_ERRORCOUNT: UInt = 0x354u

const val DISPID_WMPERROR_ITEM: UInt = 0x355u

const val DISPID_WMPERROR_WEBHELP: UInt = 0x356u

const val DISPID_WMPERRORITEM_ERRORCODE: UInt = 0x385u

const val DISPID_WMPERRORITEM_ERRORDESCRIPTION: UInt = 0x386u

const val DISPID_WMPERRORITEM_ERRORCONTEXT: UInt = 0x387u

const val DISPID_WMPERRORITEM_REMEDY: UInt = 0x388u

const val DISPID_WMPERRORITEM_CUSTOMURL: UInt = 0x389u

const val DISPID_WMPERRORITEM2_CONDITION: UInt = 0x38au

const val DISPID_WMPCLOSEDCAPTION_SAMISTYLE: UInt = 0x3b7u

const val DISPID_WMPCLOSEDCAPTION_SAMILANG: UInt = 0x3b8u

const val DISPID_WMPCLOSEDCAPTION_SAMIFILENAME: UInt = 0x3b9u

const val DISPID_WMPCLOSEDCAPTION_CAPTIONINGID: UInt = 0x3bau

const val DISPID_WMPCLOSEDCAPTION2_GETLANGCOUNT: UInt = 0x3bbu

const val DISPID_WMPCLOSEDCAPTION2_GETLANGNAME: UInt = 0x3bcu

const val DISPID_WMPCLOSEDCAPTION2_GETLANGID: UInt = 0x3bdu

const val DISPID_WMPCLOSEDCAPTION2_GETSTYLECOUNT: UInt = 0x3beu

const val DISPID_WMPCLOSEDCAPTION2_GETSTYLENAME: UInt = 0x3bfu

const val DISPID_WMPDVD_ISAVAILABLE: UInt = 0x3e9u

const val DISPID_WMPDVD_DOMAIN: UInt = 0x3eau

const val DISPID_WMPDVD_TOPMENU: UInt = 0x3ebu

const val DISPID_WMPDVD_TITLEMENU: UInt = 0x3ecu

const val DISPID_WMPDVD_BACK: UInt = 0x3edu

const val DISPID_WMPDVD_RESUME: UInt = 0x3eeu

const val DISPID_WMPMETADATA_PICTURE_MIMETYPE: UInt = 0x41bu

const val DISPID_WMPMETADATA_PICTURE_PICTURETYPE: UInt = 0x41cu

const val DISPID_WMPMETADATA_PICTURE_DESCRIPTION: UInt = 0x41du

const val DISPID_WMPMETADATA_PICTURE_URL: UInt = 0x41eu

const val DISPID_WMPMETADATA_TEXT_TEXT: UInt = 0x41fu

const val DISPID_WMPMETADATA_TEXT_DESCRIPTION: UInt = 0x420u

const val DISPID_WMPPLAYERAPP_SWITCHTOPLAYERAPPLICATION: UInt = 0x44du

const val DISPID_WMPPLAYERAPP_SWITCHTOCONTROL: UInt = 0x44eu

const val DISPID_WMPPLAYERAPP_PLAYERDOCKED: UInt = 0x44fu

const val DISPID_WMPPLAYERAPP_HASDISPLAY: UInt = 0x450u

const val DISPID_WMPPLAYERAPP_REMOTESTATUS: UInt = 0x451u

const val DISPID_WMPDOWNLOADMANAGER_GETDOWNLOADCOLLECTION: UInt = 0x47fu

const val DISPID_WMPDOWNLOADMANAGER_CREATEDOWNLOADCOLLECTION: UInt = 0x480u

const val DISPID_WMPDOWNLOADCOLLECTION_ID: UInt = 0x4b1u

const val DISPID_WMPDOWNLOADCOLLECTION_COUNT: UInt = 0x4b2u

const val DISPID_WMPDOWNLOADCOLLECTION_ITEM: UInt = 0x4b3u

const val DISPID_WMPDOWNLOADCOLLECTION_STARTDOWNLOAD: UInt = 0x4b4u

const val DISPID_WMPDOWNLOADCOLLECTION_REMOVEITEM: UInt = 0x4b5u

const val DISPID_WMPDOWNLOADCOLLECTION_CLEAR: UInt = 0x4b6u

const val DISPID_WMPDOWNLOADITEM_SOURCEURL: UInt = 0x4e3u

const val DISPID_WMPDOWNLOADITEM_SIZE: UInt = 0x4e4u

const val DISPID_WMPDOWNLOADITEM_TYPE: UInt = 0x4e5u

const val DISPID_WMPDOWNLOADITEM_PROGRESS: UInt = 0x4e6u

const val DISPID_WMPDOWNLOADITEM_DOWNLOADSTATE: UInt = 0x4e7u

const val DISPID_WMPDOWNLOADITEM_PAUSE: UInt = 0x4e8u

const val DISPID_WMPDOWNLOADITEM_RESUME: UInt = 0x4e9u

const val DISPID_WMPDOWNLOADITEM_CANCEL: UInt = 0x4eau

const val DISPID_WMPDOWNLOADITEM2_GETITEMINFO: UInt = 0x515u

const val DISPID_WMPQUERY_ADDCONDITION: UInt = 0x547u

const val DISPID_WMPQUERY_BEGINNEXTGROUP: UInt = 0x548u

const val DISPID_WMPMEDIACOLLECTION2_CREATEQUERY: UInt = 0x579u

const val DISPID_WMPMEDIACOLLECTION2_GETPLAYLISTBYQUERY: UInt = 0x57au

const val DISPID_WMPMEDIACOLLECTION2_GETSTRINGCOLLBYQUERY: UInt = 0x57bu

const val DISPID_WMPMEDIACOLLECTION2_GETBYATTRANDMEDIATYPE: UInt = 0x57cu

const val DISPID_WMPSTRINGCOLLECTION2_ISIDENTICAL: UInt = 0x5abu

const val DISPID_WMPSTRINGCOLLECTION2_GETITEMINFO: UInt = 0x5acu

const val DISPID_WMPSTRINGCOLLECTION2_GETATTRCOUNTBYTYPE: UInt = 0x5adu

const val DISPID_WMPSTRINGCOLLECTION2_GETITEMINFOBYTYPE: UInt = 0x5aeu

const val DISPID_WMPCORE_MIN: UInt = 0x1u

const val DISPID_WMPCORE_MAX: UInt = 0x5aeu

const val WMPCOREEVENT_BASE: UInt = 0x1388u

const val DISPID_WMPCOREEVENT_OPENSTATECHANGE: UInt = 0x1389u

const val DISPID_WMPCOREEVENT_STATUSCHANGE: UInt = 0x138au

const val WMPCOREEVENT_CONTROL_BASE: UInt = 0x13ecu

const val DISPID_WMPCOREEVENT_PLAYSTATECHANGE: UInt = 0x13edu

const val DISPID_WMPCOREEVENT_AUDIOLANGUAGECHANGE: UInt = 0x13eeu

const val WMPCOREEVENT_SEEK_BASE: UInt = 0x1450u

const val DISPID_WMPCOREEVENT_ENDOFSTREAM: UInt = 0x1451u

const val DISPID_WMPCOREEVENT_POSITIONCHANGE: UInt = 0x1452u

const val DISPID_WMPCOREEVENT_MARKERHIT: UInt = 0x1453u

const val DISPID_WMPCOREEVENT_DURATIONUNITCHANGE: UInt = 0x1454u

const val WMPCOREEVENT_CONTENT_BASE: UInt = 0x14b4u

const val DISPID_WMPCOREEVENT_SCRIPTCOMMAND: UInt = 0x14b5u

const val WMPCOREEVENT_NETWORK_BASE: UInt = 0x1518u

const val DISPID_WMPCOREEVENT_DISCONNECT: UInt = 0x1519u

const val DISPID_WMPCOREEVENT_BUFFERING: UInt = 0x151au

const val DISPID_WMPCOREEVENT_NEWSTREAM: UInt = 0x151bu

const val WMPCOREEVENT_ERROR_BASE: UInt = 0x157cu

const val DISPID_WMPCOREEVENT_ERROR: UInt = 0x157du

const val WMPCOREEVENT_WARNING_BASE: UInt = 0x15e0u

const val DISPID_WMPCOREEVENT_WARNING: UInt = 0x15e1u

const val WMPCOREEVENT_CDROM_BASE: UInt = 0x1644u

const val DISPID_WMPCOREEVENT_CDROMMEDIACHANGE: UInt = 0x1645u

const val WMPCOREEVENT_PLAYLIST_BASE: UInt = 0x16a8u

const val DISPID_WMPCOREEVENT_PLAYLISTCHANGE: UInt = 0x16a9u

const val DISPID_WMPCOREEVENT_MEDIACHANGE: UInt = 0x16aau

const val DISPID_WMPCOREEVENT_CURRENTMEDIAITEMAVAILABLE: UInt = 0x16abu

const val DISPID_WMPCOREEVENT_CURRENTPLAYLISTCHANGE: UInt = 0x16acu

const val DISPID_WMPCOREEVENT_CURRENTPLAYLISTITEMAVAILABLE: UInt = 0x16adu

const val DISPID_WMPCOREEVENT_CURRENTITEMCHANGE: UInt = 0x16aeu

const val DISPID_WMPCOREEVENT_MEDIACOLLECTIONCHANGE: UInt = 0x16afu

const val DISPID_WMPCOREEVENT_MEDIACOLLECTIONATTRIBUTESTRINGADDED: UInt = 0x16b0u

const val DISPID_WMPCOREEVENT_MEDIACOLLECTIONATTRIBUTESTRINGREMOVED: UInt = 0x16b1u

const val DISPID_WMPCOREEVENT_PLAYLISTCOLLECTIONCHANGE: UInt = 0x16b2u

const val DISPID_WMPCOREEVENT_PLAYLISTCOLLECTIONPLAYLISTADDED: UInt = 0x16b3u

const val DISPID_WMPCOREEVENT_PLAYLISTCOLLECTIONPLAYLISTREMOVED: UInt = 0x16b4u

const val DISPID_WMPCOREEVENT_MEDIACOLLECTIONCONTENTSCANADDEDITEM: UInt = 0x16b5u

const val DISPID_WMPCOREEVENT_MEDIACOLLECTIONCONTENTSCANPROGRESS: UInt = 0x16b6u

const val DISPID_WMPCOREEVENT_MEDIACOLLECTIONSEARCHFOUNDITEM: UInt = 0x16b7u

const val DISPID_WMPCOREEVENT_MEDIACOLLECTIONSEARCHPROGRESS: UInt = 0x16b8u

const val DISPID_WMPCOREEVENT_MEDIACOLLECTIONSEARCHCOMPLETE: UInt = 0x16b9u

const val DISPID_WMPCOREEVENT_PLAYLISTCOLLECTIONPLAYLISTSETASDELETED: UInt = 0x16bau

const val DISPID_WMPCOREEVENT_MODECHANGE: UInt = 0x16bbu

const val DISPID_WMPCOREEVENT_MEDIACOLLECTIONATTRIBUTESTRINGCHANGED: UInt = 0x16bcu

const val DISPID_WMPCOREEVENT_MEDIAERROR: UInt = 0x16bdu

const val DISPID_WMPCOREEVENT_DOMAINCHANGE: UInt = 0x16beu

const val DISPID_WMPCOREEVENT_OPENPLAYLISTSWITCH: UInt = 0x16bfu

const val DISPID_WMPCOREEVENT_STRINGCOLLECTIONCHANGE: UInt = 0x16c0u

const val DISPID_WMPCOREEVENT_MEDIACOLLECTIONMEDIAADDED: UInt = 0x16c1u

const val DISPID_WMPCOREEVENT_MEDIACOLLECTIONMEDIAREMOVED: UInt = 0x16c2u

const val WMPOCXEVENT_BASE: UInt = 0x1964u

const val DISPID_WMPOCXEVENT_SWITCHEDTOPLAYERAPPLICATION: UInt = 0x1965u

const val DISPID_WMPOCXEVENT_SWITCHEDTOCONTROL: UInt = 0x1966u

const val DISPID_WMPOCXEVENT_PLAYERDOCKEDSTATECHANGE: UInt = 0x1967u

const val DISPID_WMPOCXEVENT_PLAYERRECONNECT: UInt = 0x1968u

const val DISPID_WMPOCXEVENT_CLICK: UInt = 0x1969u

const val DISPID_WMPOCXEVENT_DOUBLECLICK: UInt = 0x196au

const val DISPID_WMPOCXEVENT_KEYDOWN: UInt = 0x196bu

const val DISPID_WMPOCXEVENT_KEYPRESS: UInt = 0x196cu

const val DISPID_WMPOCXEVENT_KEYUP: UInt = 0x196du

const val DISPID_WMPOCXEVENT_MOUSEDOWN: UInt = 0x196eu

const val DISPID_WMPOCXEVENT_MOUSEMOVE: UInt = 0x196fu

const val DISPID_WMPOCXEVENT_MOUSEUP: UInt = 0x1970u

const val DISPID_WMPOCXEVENT_DEVICECONNECT: UInt = 0x1971u

const val DISPID_WMPOCXEVENT_DEVICEDISCONNECT: UInt = 0x1972u

const val DISPID_WMPOCXEVENT_DEVICESTATUSCHANGE: UInt = 0x1973u

const val DISPID_WMPOCXEVENT_DEVICESYNCSTATECHANGE: UInt = 0x1974u

const val DISPID_WMPOCXEVENT_DEVICESYNCERROR: UInt = 0x1975u

const val DISPID_WMPOCXEVENT_CREATEPARTNERSHIPCOMPLETE: UInt = 0x1976u

const val DISPID_WMPOCXEVENT_CDROMRIPSTATECHANGE: UInt = 0x1977u

const val DISPID_WMPOCXEVENT_CDROMRIPMEDIAERROR: UInt = 0x1978u

const val DISPID_WMPOCXEVENT_CDROMBURNSTATECHANGE: UInt = 0x1979u

const val DISPID_WMPOCXEVENT_CDROMBURNMEDIAERROR: UInt = 0x197au

const val DISPID_WMPOCXEVENT_CDROMBURNERROR: UInt = 0x197bu

const val DISPID_WMPOCXEVENT_LIBRARYCONNECT: UInt = 0x197cu

const val DISPID_WMPOCXEVENT_LIBRARYDISCONNECT: UInt = 0x197du

const val DISPID_WMPOCXEVENT_FOLDERSCANSTATECHANGE: UInt = 0x197eu

const val DISPID_WMPOCXEVENT_DEVICEESTIMATION: UInt = 0x197fu

const val DISPID_WMPCONTROLS_BASE: UInt = 0x32u

const val DISPID_WMPSETTINGS_BASE: UInt = 0x64u

const val DISPID_WMPPLAYLIST_BASE: UInt = 0xc8u

const val DISPID_WMPCDROM_BASE: UInt = 0xfau

const val DISPID_WMPCDROMCOLLECTION_BASE: UInt = 0x12cu

const val DISPID_WMPSTRINGCOLLECTION_BASE: UInt = 0x190u

const val DISPID_WMPMEDIACOLLECTION_BASE: UInt = 0x1c2u

const val DISPID_WMPPLAYLISTARRAY_BASE: UInt = 0x1f4u

const val DISPID_WMPPLAYLISTCOLLECTION_BASE: UInt = 0x226u

const val DISPID_WMPMEDIA_BASE: UInt = 0x2eeu

const val DISPID_WMPNETWORK_BASE: UInt = 0x320u

const val DISPID_WMPERROR_BASE: UInt = 0x352u

const val DISPID_WMPERRORITEM_BASE: UInt = 0x384u

const val DISPID_WMPCLOSEDCAPTION_BASE: UInt = 0x3b6u

const val DISPID_WMPDVD_BASE: UInt = 0x3e8u

const val DISPID_WMPMETADATA_BASE: UInt = 0x41au

const val DISPID_WMPPLAYERAPP_BASE: UInt = 0x44cu

const val DISPID_WMPDOWNLOADMANAGER_BASE: UInt = 0x47eu

const val DISPID_WMPDOWNLOADCOLLECTION_BASE: UInt = 0x4b0u

const val DISPID_WMPDOWNLOADITEM_BASE: UInt = 0x4e2u

const val DISPID_WMPDOWNLOADITEM2_BASE: UInt = 0x514u

const val DISPID_WMPQUERY_BASE: UInt = 0x546u

const val DISPID_WMPMEDIACOLLECTION2_BASE: UInt = 0x578u

const val DISPID_WMPSTRINGCOLLECTION2_BASE: UInt = 0x5aau

val CLSID_WMPSkinManager: CValue<GUID> get() = guidOf(0xb2a7fd52u, 0x301fu, 0x4348u, 0xb93a638c6de49229uL)

val CLSID_WMPMediaPluginRegistrar: CValue<GUID> get() = guidOf(0x5569e7f5u, 0x424bu, 0x4b93u, 0x89ca79d17924689auL)

val WMP_PLUGINTYPE_DSP: CValue<GUID> get() = guidOf(0x6434baeau, 0x4954u, 0x498du, 0xabd52b07123e1f04uL)

val WMP_PLUGINTYPE_DSP_OUTOFPROC: CValue<GUID> get() = guidOf(0xef29b174u, 0xc347u, 0x44ccu, 0x9a4f2399118ff38cuL)

val WMP_PLUGINTYPE_RENDERING: CValue<GUID> get() = guidOf(0xa8554541u, 0x115du, 0x406au, 0xa4c751111c330183uL)

const val kfltTimedLevelMaximumFrequency: Float = 22050.0f

const val kfltTimedLevelMinimumFrequency: Float = 20.0f

const val g_szContentPartnerInfo_LoginState: String = "LoginState"

const val g_szContentPartnerInfo_MediaPlayerAccountType: String = "MediaPlayerAccountType"

const val g_szContentPartnerInfo_AccountType: String = "AccountType"

const val g_szContentPartnerInfo_HasCachedCredentials: String = "HasCachedCredentials"

const val g_szContentPartnerInfo_LicenseRefreshAdvanceWarning: String = "LicenseRefreshAdvanceWarning"

const val g_szContentPartnerInfo_PurchasedTrackRequiresReDownload: String = "PurchasedTrackRequiresReDownload"

const val g_szContentPartnerInfo_MaximumTrackPurchasePerPurchase: String = "MaximumNumberOfTracksPerPurchase"

const val g_szContentPartnerInfo_AccountBalance: String = "AccountBalance"

const val g_szContentPartnerInfo_UserName: String = "UserName"

const val g_szMediaPlayerTask_Burn: String = "Burn"

const val g_szMediaPlayerTask_Browse: String = "Browse"

const val g_szMediaPlayerTask_Sync: String = "Sync"

const val g_szItemInfo_PopupURL: String = "Popup"

const val g_szItemInfo_AuthenticationSuccessURL: String = "AuthenticationSuccessURL"

const val g_szItemInfo_LoginFailureURL: String = "LoginFailureURL"

const val g_szItemInfo_HTMLViewURL: String = "HTMLViewURL"

const val g_szItemInfo_PopupCaption: String = "PopupCaption"

const val g_szItemInfo_ALTLoginURL: String = "ALTLoginURL"

const val g_szItemInfo_ALTLoginCaption: String = "ALTLoginCaption"

const val g_szItemInfo_ForgetPasswordURL: String = "ForgotPassword"

const val g_szItemInfo_CreateAccountURL: String = "CreateAccount"

const val g_szItemInfo_ArtistArtURL: String = "ArtistArt"

const val g_szItemInfo_AlbumArtURL: String = "AlbumArt"

const val g_szItemInfo_ListArtURL: String = "ListArt"

const val g_szItemInfo_GenreArtURL: String = "GenreArt"

const val g_szItemInfo_SubGenreArtURL: String = "SubGenreArt"

const val g_szItemInfo_RadioArtURL: String = "RadioArt"

const val g_szItemInfo_TreeListIconURL: String = "CPListIDIcon"

const val g_szItemInfo_ErrorDescription: String = "CPErrorDescription"

const val g_szItemInfo_ErrorURL: String = "CPErrorURL"

const val g_szItemInfo_ErrorURLLinkText: String = "CPErrorURLLinkText"

const val g_szUnknownLocation: String = "UnknownLocation"

const val g_szRootLocation: String = "RootLocation"

const val g_szFlyoutMenu: String = "FlyoutMenu"

const val g_szOnlineStore: String = "OnlineStore"

const val g_szVideoRecent: String = "VideoRecent"

const val g_szVideoRoot: String = "VideoRoot"

const val g_szCPListID: String = "CPListID"

const val g_szAllCPListIDs: String = "AllCPListIDs"

const val g_szCPTrackID: String = "CPTrackID"

const val g_szAllCPTrackIDs: String = "AllCPTrackIDs"

const val g_szCPArtistID: String = "CPArtistID"

const val g_szAllCPArtistIDs: String = "AllCPArtistIDs"

const val g_szCPAlbumID: String = "CPAlbumID"

const val g_szAllCPAlbumIDs: String = "AllCPAlbumIDs"

const val g_szCPGenreID: String = "CPGenreID"

const val g_szAllCPGenreIDs: String = "AllCPGenreIDs"

const val g_szCPAlbumSubGenreID: String = "CPAlbumSubGenreID"

const val g_szAllCPAlbumSubGenreIDs: String = "AllCPAlbumSubGenreIDs"

const val g_szReleaseDateYear: String = "ReleaseDateYear"

const val g_szAllReleaseDateYears: String = "AllReleaseDateYears"

const val g_szCPRadioID: String = "CPRadioID"

const val g_szAllCPRadioIDs: String = "AllCPRadioIDs"

const val g_szAuthor: String = "Author"

const val g_szAllAuthors: String = "AllAuthors"

const val g_szWMParentalRating: String = "WMParentalRating"

const val g_szAllWMParentalRatings: String = "AllWMParentalRatings"

const val g_szAllUserEffectiveRatingStarss: String = "AllUserEffectiveRatingStarss"

const val g_szUserEffectiveRatingStars: String = "UserEffectiveRatingStars"

const val g_szUserPlaylist: String = "UserPlaylist"

const val g_szViewMode_Report: String = "ViewModeReport"

const val g_szViewMode_Details: String = "ViewModeDetails"

const val g_szViewMode_Icon: String = "ViewModeIcon"

const val g_szViewMode_Tile: String = "ViewModeTile"

const val g_szViewMode_OrderedList: String = "ViewModeOrderedList"

const val g_szContentPrice_Unknown: String = "PriceUnknown"

const val g_szContentPrice_CannotBuy: String = "PriceCannotBuy"

const val g_szContentPrice_Free: String = "PriceFree"

const val g_szRefreshLicensePlay: String = "RefreshForPlay"

const val g_szRefreshLicenseBurn: String = "RefreshForBurn"

const val g_szRefreshLicenseSync: String = "RefreshForSync"

const val g_szVerifyPermissionSync: String = "VerifyPermissionSync"

const val g_szStationEvent_Started: String = "TrackStarted"

const val g_szStationEvent_Complete: String = "TrackComplete"

const val g_szStationEvent_Skipped: String = "TrackSkipped"

val WMProfile_V40_DialUpMBR: CValue<GUID> get() = guidOf(0xfd7f47f1u, 0x72a6u, 0x45a4u, 0x80f03aecefc32c07uL)

val WMProfile_V40_IntranetMBR: CValue<GUID> get() = guidOf(0x82cd3321u, 0xa94au, 0x4ffcu, 0x9c2b092c10ca16e7uL)

val WMProfile_V40_2856100MBR: CValue<GUID> get() = guidOf(0x5a1c2206u, 0xdc5eu, 0x4186u, 0xbeb24c5a994b132euL)

val WMProfile_V40_6VoiceAudio: CValue<GUID> get() = guidOf(0xd508978au, 0x11a0u, 0x4d15u, 0xb0daacdc99d4f890uL)

val WMProfile_V40_16AMRadio: CValue<GUID> get() = guidOf(0xf4be81fu, 0xd57du, 0x41e1u, 0xb2e32fad986bfec2uL)

val WMProfile_V40_288FMRadioMono: CValue<GUID> get() = guidOf(0x7fa57fc8u, 0x6ea4u, 0x4645u, 0x8abfb6e5a8f814a1uL)

val WMProfile_V40_288FMRadioStereo: CValue<GUID> get() = guidOf(0x22fcf466u, 0xaa40u, 0x431fu, 0xa28906d0ea1a1e40uL)

val WMProfile_V40_56DialUpStereo: CValue<GUID> get() = guidOf(0xe8026f87u, 0xe905u, 0x4594u, 0xa3c700d00041d1d9uL)

val WMProfile_V40_64Audio: CValue<GUID> get() = guidOf(0x4820b3f7u, 0xcbecu, 0x41dcu, 0x939178598714c8e5uL)

val WMProfile_V40_96Audio: CValue<GUID> get() = guidOf(0xefa0ee3u, 0x9e64u, 0x41e2u, 0x837f3c0038f327bauL)

val WMProfile_V40_128Audio: CValue<GUID> get() = guidOf(0x93ddbe12u, 0x13dcu, 0x4e32u, 0xa35e40378e34279auL)

val WMProfile_V40_288VideoVoice: CValue<GUID> get() = guidOf(0xbb2bc274u, 0xeb6u, 0x4da9u, 0xb550ecf7f2b9948fuL)

val WMProfile_V40_288VideoAudio: CValue<GUID> get() = guidOf(0xac617f2du, 0x6cbeu, 0x4e84u, 0x8e9ace151a12a354uL)

val WMProfile_V40_288VideoWebServer: CValue<GUID> get() = guidOf(0xabf2f00du, 0xd555u, 0x4815u, 0x94ce8275f3a70bfeuL)

val WMProfile_V40_56DialUpVideo: CValue<GUID> get() = guidOf(0xe21713bbu, 0x652fu, 0x4dabu, 0x99de71e04400270fuL)

val WMProfile_V40_56DialUpVideoWebServer: CValue<GUID> get() = guidOf(0xb756ff10u, 0x520fu, 0x4749u, 0xa399b780e2fc9250uL)

val WMProfile_V40_100Video: CValue<GUID> get() = guidOf(0x8f99ddd8u, 0x6684u, 0x456bu, 0xa0a333e1316895f0uL)

val WMProfile_V40_250Video: CValue<GUID> get() = guidOf(0x541841c3u, 0x9339u, 0x4f7bu, 0x9a22b11540894e42uL)

val WMProfile_V40_512Video: CValue<GUID> get() = guidOf(0x70440e6du, 0xc4efu, 0x4f84u, 0x8cd0d5c28686e784uL)

val WMProfile_V40_1MBVideo: CValue<GUID> get() = guidOf(0xb4482a4cu, 0xcc17u, 0x4b07u, 0xa94e9818d5e0f13fuL)

val WMProfile_V40_3MBVideo: CValue<GUID> get() = guidOf(0x55374ac0u, 0x309bu, 0x4396u, 0xb88fe6e292113f28uL)

val WMProfile_V70_DialUpMBR: CValue<GUID> get() = guidOf(0x5b16e74bu, 0x4068u, 0x45b5u, 0xb80e7bf8c80d2c2fuL)

val WMProfile_V70_IntranetMBR: CValue<GUID> get() = guidOf(0x45880dcu, 0x34b6u, 0x4ca9u, 0xa32673557ed143f3uL)

val WMProfile_V70_2856100MBR: CValue<GUID> get() = guidOf(0x7df7a25u, 0x3fe2u, 0x4a5bu, 0x8b1e348b0721ca70uL)

val WMProfile_V70_288VideoVoice: CValue<GUID> get() = guidOf(0xb952f38eu, 0x7dbcu, 0x4533u, 0xa9cab00b1c6e9800uL)

val WMProfile_V70_288VideoAudio: CValue<GUID> get() = guidOf(0x58bba0eeu, 0x896au, 0x4948u, 0x995385b736f83947uL)

val WMProfile_V70_288VideoWebServer: CValue<GUID> get() = guidOf(0x70a32e2bu, 0xe2dfu, 0x4ebdu, 0x9105d9ca194a2d50uL)

val WMProfile_V70_56VideoWebServer: CValue<GUID> get() = guidOf(0xdef99e40u, 0x57bcu, 0x4ab3u, 0xb2d1b6e3caf64257uL)

val WMProfile_V70_64VideoISDN: CValue<GUID> get() = guidOf(0xc2b7a7e9u, 0x7b8eu, 0x4992u, 0xa1a1068217a3b311uL)

val WMProfile_V70_100Video: CValue<GUID> get() = guidOf(0xd9f3c932u, 0x5ea9u, 0x4c6du, 0x89b42686e515426euL)

val WMProfile_V70_256Video: CValue<GUID> get() = guidOf(0xafe69b3au, 0x403fu, 0x4a1bu, 0x80070e21cfb3df84uL)

val WMProfile_V70_384Video: CValue<GUID> get() = guidOf(0xf3d45fbbu, 0x8782u, 0x44dfu, 0x97c68678e2f9b13duL)

val WMProfile_V70_768Video: CValue<GUID> get() = guidOf(0x326ebb6u, 0xf76eu, 0x4964u, 0xb0dbe729978d35eeuL)

val WMProfile_V70_1500Video: CValue<GUID> get() = guidOf(0xb89164au, 0x5490u, 0x4686u, 0x9e375a80884e5146uL)

val WMProfile_V70_2000Video: CValue<GUID> get() = guidOf(0xaa980124u, 0xbf10u, 0x4e4fu, 0x9afd4329a7395cffuL)

val WMProfile_V70_700FilmContentVideo: CValue<GUID> get() = guidOf(0x7a747920u, 0x2449u, 0x4d76u, 0x99cbfdb0c90484d4uL)

val WMProfile_V70_1500FilmContentVideo: CValue<GUID> get() = guidOf(0xf6a5f6dfu, 0xee3fu, 0x434cu, 0xa433523ce55f516buL)

val WMProfile_V70_6VoiceAudio: CValue<GUID> get() = guidOf(0xeaba9fbfu, 0xb64fu, 0x49b3u, 0xaa0c73fbdd150ad0uL)

val WMProfile_V70_288FMRadioMono: CValue<GUID> get() = guidOf(0xc012a833u, 0xa03bu, 0x44a5u, 0x96dced95cc65582duL)

val WMProfile_V70_288FMRadioStereo: CValue<GUID> get() = guidOf(0xe96d67c9u, 0x1a39u, 0x4dc4u, 0xb900b1184dc83620uL)

val WMProfile_V70_56DialUpStereo: CValue<GUID> get() = guidOf(0x674ee767u, 0x949u, 0x4facu, 0x875ef4c9c292013buL)

val WMProfile_V70_64AudioISDN: CValue<GUID> get() = guidOf(0x91dea458u, 0x9d60u, 0x4212u, 0x9c59d40919c939e4uL)

val WMProfile_V70_64Audio: CValue<GUID> get() = guidOf(0xb29cffc6u, 0xf131u, 0x41dbu, 0xb5e899d8b0b945f4uL)

val WMProfile_V70_96Audio: CValue<GUID> get() = guidOf(0xa9d4b819u, 0x16ccu, 0x4a59u, 0x9f37693dbb0302d6uL)

val WMProfile_V70_128Audio: CValue<GUID> get() = guidOf(0xc64cf5dau, 0xdf45u, 0x40d3u, 0x8027de698d68dc66uL)

val WMProfile_V70_225VideoPDA: CValue<GUID> get() = guidOf(0xf55ea573u, 0x4c02u, 0x42b5u, 0x9026a8260c438a9fuL)

val WMProfile_V70_150VideoPDA: CValue<GUID> get() = guidOf(0xf472967u, 0xe3c6u, 0x4797u, 0x9694f0304c5e2f17uL)

val WMProfile_V80_255VideoPDA: CValue<GUID> get() = guidOf(0xfeedbcdfu, 0x3facu, 0x4c93u, 0xac0d47941ec72c0buL)

val WMProfile_V80_150VideoPDA: CValue<GUID> get() = guidOf(0xaee16dfau, 0x2c14u, 0x4a2fu, 0xad3fa3034031784fuL)

val WMProfile_V80_28856VideoMBR: CValue<GUID> get() = guidOf(0xd66920c4u, 0xc21fu, 0x4ec8u, 0xa0b495cf2bd57fc4uL)

val WMProfile_V80_100768VideoMBR: CValue<GUID> get() = guidOf(0x5bdb5a0eu, 0x979eu, 0x47d3u, 0x959673b386392a55uL)

val WMProfile_V80_288100VideoMBR: CValue<GUID> get() = guidOf(0xd8722c69u, 0x2419u, 0x4b36u, 0xb4e06e17b60564e5uL)

val WMProfile_V80_288Video: CValue<GUID> get() = guidOf(0x3df678d9u, 0x1352u, 0x4186u, 0xbbf874f0c19b6ae2uL)

val WMProfile_V80_56Video: CValue<GUID> get() = guidOf(0x254e8a96u, 0x2612u, 0x405cu, 0x8039f0bf725ced7duL)

val WMProfile_V80_100Video: CValue<GUID> get() = guidOf(0xa2e300b4u, 0xc2d4u, 0x4fc0u, 0xb5ddecbd948dc0dfuL)

val WMProfile_V80_256Video: CValue<GUID> get() = guidOf(0xbbc75500u, 0x33d2u, 0x4466u, 0xb86b122b201cc9aeuL)

val WMProfile_V80_384Video: CValue<GUID> get() = guidOf(0x29b00c2bu, 0x9a9u, 0x48bdu, 0xad09cdae117d1da7uL)

val WMProfile_V80_768Video: CValue<GUID> get() = guidOf(0x74d01102u, 0xe71au, 0x4820u, 0x8f0d13d2ec1e4872uL)

val WMProfile_V80_700NTSCVideo: CValue<GUID> get() = guidOf(0xc8c2985fu, 0xe5d9u, 0x4538u, 0x9e239b21bf78f745uL)

val WMProfile_V80_1400NTSCVideo: CValue<GUID> get() = guidOf(0x931d1beeu, 0x617au, 0x4bcdu, 0x9905ccd0786683eeuL)

val WMProfile_V80_384PALVideo: CValue<GUID> get() = guidOf(0x9227c692u, 0xae62u, 0x4f72u, 0xa7ea736062d0e21euL)

val WMProfile_V80_700PALVideo: CValue<GUID> get() = guidOf(0xec298949u, 0x639bu, 0x45e2u, 0x96fd4ab32d5919c2uL)

val WMProfile_V80_288MonoAudio: CValue<GUID> get() = guidOf(0x7ea3126du, 0xe1bau, 0x4716u, 0x89aff65cee0c0c67uL)

val WMProfile_V80_288StereoAudio: CValue<GUID> get() = guidOf(0x7e4cab5cu, 0x35dcu, 0x45bbu, 0xa7c019b28070d0ccuL)

val WMProfile_V80_32StereoAudio: CValue<GUID> get() = guidOf(0x60907f9fu, 0xb352u, 0x47e5u, 0xb2100ef1f47e9f9duL)

val WMProfile_V80_48StereoAudio: CValue<GUID> get() = guidOf(0x5ee06be5u, 0x492bu, 0x480au, 0x8a8f12f373ecf9d4uL)

val WMProfile_V80_64StereoAudio: CValue<GUID> get() = guidOf(0x9bb5bc4u, 0x3176u, 0x457fu, 0x8dd63cd919123e2duL)

val WMProfile_V80_96StereoAudio: CValue<GUID> get() = guidOf(0x1fc81930u, 0x61f2u, 0x436fu, 0x9d33349f2a1c0f10uL)

val WMProfile_V80_128StereoAudio: CValue<GUID> get() = guidOf(0x407b9450u, 0x8bdcu, 0x4ee5u, 0x88b86f527bd941f2uL)

val WMProfile_V80_288VideoOnly: CValue<GUID> get() = guidOf(0x8c45b4c7u, 0x4aebu, 0x4f78u, 0xa5ec88420b9dadefuL)

val WMProfile_V80_56VideoOnly: CValue<GUID> get() = guidOf(0x6e2a6955u, 0x81dfu, 0x4943u, 0xba5068a986a708f6uL)

val WMProfile_V80_FAIRVBRVideo: CValue<GUID> get() = guidOf(0x3510a862u, 0x5850u, 0x4886u, 0x835fd78ec6a64042uL)

val WMProfile_V80_HIGHVBRVideo: CValue<GUID> get() = guidOf(0xf10d9d3u, 0x3b04u, 0x4fb0u, 0xa3d388d4ac854accuL)

val WMProfile_V80_BESTVBRVideo: CValue<GUID> get() = guidOf(0x48439bau, 0x309cu, 0x440eu, 0x9cb43dcca3756423uL)

val LIBID_WMPLib: CValue<GUID> get() = guidOf(0x6bf52a50u, 0x394au, 0x11d3u, 0xb15300c04f79faa6uL)

typealias FEEDS_BACKGROUNDSYNC_ACTION = Int

const val FBSA_DISABLE: Int = 0

const val FBSA_ENABLE: Int = 1

const val FBSA_RUNNOW: Int = 2

typealias FEEDS_BACKGROUNDSYNC_STATUS = Int

const val FBSS_DISABLED: Int = 0

const val FBSS_ENABLED: Int = 1

typealias FEEDS_DOWNLOAD_ERROR = Int

const val FDE_NONE: Int = 0

const val FDE_DOWNLOAD_FAILED: Int = 1

const val FDE_INVALID_FEED_FORMAT: Int = 2

const val FDE_NORMALIZATION_FAILED: Int = 3

const val FDE_PERSISTENCE_FAILED: Int = 4

const val FDE_DOWNLOAD_BLOCKED: Int = 5

const val FDE_CANCELED: Int = 6

const val FDE_UNSUPPORTED_AUTH: Int = 7

const val FDE_BACKGROUND_DOWNLOAD_DISABLED: Int = 8

const val FDE_NOT_EXIST: Int = 9

const val FDE_UNSUPPORTED_MSXML: Int = 10

const val FDE_UNSUPPORTED_DTD: Int = 11

const val FDE_DOWNLOAD_SIZE_LIMIT_EXCEEDED: Int = 12

const val FDE_ACCESS_DENIED: Int = 13

const val FDE_AUTH_FAILED: Int = 14

const val FDE_INVALID_AUTH: Int = 15

typealias FEEDS_DOWNLOAD_STATUS = Int

const val FDS_NONE: Int = 0

const val FDS_PENDING: Int = 1

const val FDS_DOWNLOADING: Int = 2

const val FDS_DOWNLOADED: Int = 3

const val FDS_DOWNLOAD_FAILED: Int = 4

typealias FEEDS_ERROR_CODE = Int

const val FEC_E_ERRORBASE: Int = -1073479168

const val FEC_E_INVALIDMSXMLPROPERTY: Int = -1073479168

const val FEC_E_DOWNLOADSIZELIMITEXCEEDED: Int = -1073479167

typealias FEEDS_EVENTS_ITEM_COUNT_FLAGS = Int

const val FEICF_READ_ITEM_COUNT_CHANGED: Int = 1

const val FEICF_UNREAD_ITEM_COUNT_CHANGED: Int = 2

typealias FEEDS_EVENTS_MASK = Int

const val FEM_FOLDEREVENTS: Int = 1

const val FEM_FEEDEVENTS: Int = 2

typealias FEEDS_EVENTS_SCOPE = Int

const val FES_ALL: Int = 0

const val FES_SELF_ONLY: Int = 1

const val FES_SELF_AND_CHILDREN_ONLY: Int = 2

typealias FEEDS_SYNC_SETTING = Int

const val FSS_DEFAULT: Int = 0

const val FSS_INTERVAL: Int = 1

const val FSS_MANUAL: Int = 2

const val FSS_SUGGESTED: Int = 3

typealias FEEDS_XML_FILTER_FLAGS = Int

const val FXFF_ALL: Int = 0

const val FXFF_UNREAD: Int = 1

const val FXFF_READ: Int = 2

typealias FEEDS_XML_INCLUDE_FLAGS = Int

const val FXIF_NONE: Int = 0

const val FXIF_CF_EXTENSIONS: Int = 1

typealias FEEDS_XML_SORT_ORDER = Int

const val FXSO_NONE: Int = 0

const val FXSO_ASCENDING: Int = 1

const val FXSO_DESCENDING: Int = 2

typealias FEEDS_XML_SORT_PROPERTY = Int

const val FXSP_NONE: Int = 0

const val FXSP_PUBDATE: Int = 1

const val FXSP_DOWNLOADTIME: Int = 2

val FeedFolderWatcher: CValue<GUID> get() = guidOf(0x281001edu, 0x7765u, 0x4cb0u, 0x84afe9b387af01ffuL)

val FeedWatcher: CValue<GUID> get() = guidOf(0x18a6737bu, 0xf433u, 0x4687u, 0x89bca1b4dfb9f123uL)

val FeedsManager: CValue<GUID> get() = guidOf(0xfaeb54c4u, 0xf66fu, 0x4806u, 0x83a0805299f5e3aduL)

private fun abiIFeed_7(self: COpaquePointer?, a0: Int, a1: Int, a2: Int, a3: Int, a4: Int, a5: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Int, Int, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, a2, a3, a4, address(a5))

private fun abiIFeed_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFeed_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFeed_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFeed_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFeed_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFeed_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFeed_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFeed_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFeed_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFeed_17(self: COpaquePointer?): Int = method(self, 17).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIFeed_18(self: COpaquePointer?): Int = method(self, 18).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIFeed_19(self: COpaquePointer?): Int = method(self, 19).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIFeed_20(self: COpaquePointer?): Int = method(self, 20).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIFeed_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFeed_22(self: COpaquePointer?, a0: Int): Int = method(self, 22).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIFeed_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFeed_24(self: COpaquePointer?, a0: Int): Int = method(self, 24).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIFeed_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFeed_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFeed_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFeed_28(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIFeed_29(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFeed_30(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFeed_31(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFeed_32(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 32).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFeed_33(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 33).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFeed_34(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 34).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFeed_35(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 35).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFeed_36(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 36).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFeed_37(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 37).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFeed_38(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 38).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFeed_39(self: COpaquePointer?, a0: Int): Int = method(self, 39).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIFeed_40(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 40).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFeed_41(self: COpaquePointer?, a0: Short): Int = method(self, 41).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIFeed_42(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 42).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFeed_43(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 43).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFeed_44(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 44).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIFeed_45(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 45).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFeed_46(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 46).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFeed_47(self: COpaquePointer?): Int = method(self, 47).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIFeed_48(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?): Int = method(self, 48).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

private fun abiIFeed_49(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 49).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFeed_50(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 50).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IFeed(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun Xml(count: Int, sortProperty: Int, sortOrder: Int, filterFlags: Int, includeFlags: Int, xml: CPointer<*>?): Int = checkHresult(abiIFeed_7(ptr, count, sortProperty, sortOrder, filterFlags, includeFlags, xml))
    fun Xml(count: Int, sortProperty: Int, sortOrder: Int, filterFlags: Int, includeFlags: Int, xml: CValuesRef<*>?): Int = memScoped { Xml(count, sortProperty, sortOrder, filterFlags, includeFlags, xml?.getPointer(this)) }
    fun get_Name(name: CPointer<*>?): Int = checkHresult(abiIFeed_8(ptr, name))
    fun get_Name(name: CValuesRef<*>?): Int = memScoped { get_Name(name?.getPointer(this)) }
    fun Rename(name: CPointer<*>?): Int = checkHresult(abiIFeed_9(ptr, name))
    fun Rename(name: CValuesRef<*>?): Int = memScoped { Rename(name?.getPointer(this)) }
    fun get_Url(feedUrl: CPointer<*>?): Int = checkHresult(abiIFeed_10(ptr, feedUrl))
    fun get_Url(feedUrl: CValuesRef<*>?): Int = memScoped { get_Url(feedUrl?.getPointer(this)) }
    fun put_Url(feedUrl: CPointer<*>?): Int = checkHresult(abiIFeed_11(ptr, feedUrl))
    fun put_Url(feedUrl: CValuesRef<*>?): Int = memScoped { put_Url(feedUrl?.getPointer(this)) }
    fun get_LocalId(feedGuid: CPointer<*>?): Int = checkHresult(abiIFeed_12(ptr, feedGuid))
    fun get_LocalId(feedGuid: CValuesRef<*>?): Int = memScoped { get_LocalId(feedGuid?.getPointer(this)) }
    fun get_Path(path: CPointer<*>?): Int = checkHresult(abiIFeed_13(ptr, path))
    fun get_Path(path: CValuesRef<*>?): Int = memScoped { get_Path(path?.getPointer(this)) }
    fun Move(newParentPath: CPointer<*>?): Int = checkHresult(abiIFeed_14(ptr, newParentPath))
    fun Move(newParentPath: CValuesRef<*>?): Int = memScoped { Move(newParentPath?.getPointer(this)) }
    fun get_Parent(disp: CPointer<*>?): Int = checkHresult(abiIFeed_15(ptr, disp))
    fun get_Parent(disp: CValuesRef<*>?): Int = memScoped { get_Parent(disp?.getPointer(this)) }
    fun get_LastWriteTime(lastWrite: CPointer<*>?): Int = checkHresult(abiIFeed_16(ptr, lastWrite))
    fun get_LastWriteTime(lastWrite: CValuesRef<*>?): Int = memScoped { get_LastWriteTime(lastWrite?.getPointer(this)) }
    fun Delete(): Int = checkHresult(abiIFeed_17(ptr))
    fun Download(): Int = checkHresult(abiIFeed_18(ptr))
    fun AsyncDownload(): Int = checkHresult(abiIFeed_19(ptr))
    fun CancelAsyncDownload(): Int = checkHresult(abiIFeed_20(ptr))
    fun get_SyncSetting(syncSetting: CPointer<*>?): Int = checkHresult(abiIFeed_21(ptr, syncSetting))
    fun get_SyncSetting(syncSetting: CValuesRef<*>?): Int = memScoped { get_SyncSetting(syncSetting?.getPointer(this)) }
    fun put_SyncSetting(syncSetting: Int): Int = checkHresult(abiIFeed_22(ptr, syncSetting))
    fun get_Interval(minutes: CPointer<*>?): Int = checkHresult(abiIFeed_23(ptr, minutes))
    fun get_Interval(minutes: CValuesRef<*>?): Int = memScoped { get_Interval(minutes?.getPointer(this)) }
    fun put_Interval(minutes: Int): Int = checkHresult(abiIFeed_24(ptr, minutes))
    fun get_LastDownloadTime(lastDownload: CPointer<*>?): Int = checkHresult(abiIFeed_25(ptr, lastDownload))
    fun get_LastDownloadTime(lastDownload: CValuesRef<*>?): Int = memScoped { get_LastDownloadTime(lastDownload?.getPointer(this)) }
    fun get_LocalEnclosurePath(path: CPointer<*>?): Int = checkHresult(abiIFeed_26(ptr, path))
    fun get_LocalEnclosurePath(path: CValuesRef<*>?): Int = memScoped { get_LocalEnclosurePath(path?.getPointer(this)) }
    fun get_Items(disp: CPointer<*>?): Int = checkHresult(abiIFeed_27(ptr, disp))
    fun get_Items(disp: CValuesRef<*>?): Int = memScoped { get_Items(disp?.getPointer(this)) }
    fun GetItem(itemId: Int, disp: CPointer<*>?): Int = checkHresult(abiIFeed_28(ptr, itemId, disp))
    fun GetItem(itemId: Int, disp: CValuesRef<*>?): Int = memScoped { GetItem(itemId, disp?.getPointer(this)) }
    fun get_Title(title: CPointer<*>?): Int = checkHresult(abiIFeed_29(ptr, title))
    fun get_Title(title: CValuesRef<*>?): Int = memScoped { get_Title(title?.getPointer(this)) }
    fun get_Description(description: CPointer<*>?): Int = checkHresult(abiIFeed_30(ptr, description))
    fun get_Description(description: CValuesRef<*>?): Int = memScoped { get_Description(description?.getPointer(this)) }
    fun get_Link(homePage: CPointer<*>?): Int = checkHresult(abiIFeed_31(ptr, homePage))
    fun get_Link(homePage: CValuesRef<*>?): Int = memScoped { get_Link(homePage?.getPointer(this)) }
    fun get_Image(imageUrl: CPointer<*>?): Int = checkHresult(abiIFeed_32(ptr, imageUrl))
    fun get_Image(imageUrl: CValuesRef<*>?): Int = memScoped { get_Image(imageUrl?.getPointer(this)) }
    fun get_LastBuildDate(lastBuildDate: CPointer<*>?): Int = checkHresult(abiIFeed_33(ptr, lastBuildDate))
    fun get_LastBuildDate(lastBuildDate: CValuesRef<*>?): Int = memScoped { get_LastBuildDate(lastBuildDate?.getPointer(this)) }
    fun get_PubDate(lastPopulateDate: CPointer<*>?): Int = checkHresult(abiIFeed_34(ptr, lastPopulateDate))
    fun get_PubDate(lastPopulateDate: CValuesRef<*>?): Int = memScoped { get_PubDate(lastPopulateDate?.getPointer(this)) }
    fun get_Ttl(ttl: CPointer<*>?): Int = checkHresult(abiIFeed_35(ptr, ttl))
    fun get_Ttl(ttl: CValuesRef<*>?): Int = memScoped { get_Ttl(ttl?.getPointer(this)) }
    fun get_Language(language: CPointer<*>?): Int = checkHresult(abiIFeed_36(ptr, language))
    fun get_Language(language: CValuesRef<*>?): Int = memScoped { get_Language(language?.getPointer(this)) }
    fun get_Copyright(copyright: CPointer<*>?): Int = checkHresult(abiIFeed_37(ptr, copyright))
    fun get_Copyright(copyright: CValuesRef<*>?): Int = memScoped { get_Copyright(copyright?.getPointer(this)) }
    fun get_MaxItemCount(count: CPointer<*>?): Int = checkHresult(abiIFeed_38(ptr, count))
    fun get_MaxItemCount(count: CValuesRef<*>?): Int = memScoped { get_MaxItemCount(count?.getPointer(this)) }
    fun put_MaxItemCount(count: Int): Int = checkHresult(abiIFeed_39(ptr, count))
    fun get_DownloadEnclosuresAutomatically(downloadEnclosuresAutomatically: CPointer<*>?): Int = checkHresult(abiIFeed_40(ptr, downloadEnclosuresAutomatically))
    fun get_DownloadEnclosuresAutomatically(downloadEnclosuresAutomatically: CValuesRef<*>?): Int = memScoped { get_DownloadEnclosuresAutomatically(downloadEnclosuresAutomatically?.getPointer(this)) }
    fun put_DownloadEnclosuresAutomatically(downloadEnclosuresAutomatically: Short): Int = checkHresult(abiIFeed_41(ptr, downloadEnclosuresAutomatically))
    fun get_DownloadStatus(status: CPointer<*>?): Int = checkHresult(abiIFeed_42(ptr, status))
    fun get_DownloadStatus(status: CValuesRef<*>?): Int = memScoped { get_DownloadStatus(status?.getPointer(this)) }
    fun get_LastDownloadError(error: CPointer<*>?): Int = checkHresult(abiIFeed_43(ptr, error))
    fun get_LastDownloadError(error: CValuesRef<*>?): Int = memScoped { get_LastDownloadError(error?.getPointer(this)) }
    fun Merge(feedXml: CPointer<*>?, feedUrl: CPointer<*>?): Int = checkHresult(abiIFeed_44(ptr, feedXml, feedUrl))
    fun Merge(feedXml: CValuesRef<*>?, feedUrl: CValuesRef<*>?): Int = memScoped { Merge(feedXml?.getPointer(this), feedUrl?.getPointer(this)) }
    fun get_DownloadUrl(feedUrl: CPointer<*>?): Int = checkHresult(abiIFeed_45(ptr, feedUrl))
    fun get_DownloadUrl(feedUrl: CValuesRef<*>?): Int = memScoped { get_DownloadUrl(feedUrl?.getPointer(this)) }
    fun get_IsList(isList: CPointer<*>?): Int = checkHresult(abiIFeed_46(ptr, isList))
    fun get_IsList(isList: CValuesRef<*>?): Int = memScoped { get_IsList(isList?.getPointer(this)) }
    fun MarkAllItemsRead(): Int = checkHresult(abiIFeed_47(ptr))
    fun GetWatcher(scope: Int, mask: Int, disp: CPointer<*>?): Int = checkHresult(abiIFeed_48(ptr, scope, mask, disp))
    fun GetWatcher(scope: Int, mask: Int, disp: CValuesRef<*>?): Int = memScoped { GetWatcher(scope, mask, disp?.getPointer(this)) }
    fun get_UnreadItemCount(count: CPointer<*>?): Int = checkHresult(abiIFeed_49(ptr, count))
    fun get_UnreadItemCount(count: CValuesRef<*>?): Int = memScoped { get_UnreadItemCount(count?.getPointer(this)) }
    fun get_ItemCount(count: CPointer<*>?): Int = checkHresult(abiIFeed_50(ptr, count))
    fun get_ItemCount(count: CValuesRef<*>?): Int = memScoped { get_ItemCount(count?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf7f915d8u, 0x2edeu, 0x42bcu, 0x98e7a5d05063a757uL)
    }
}

interface IFeedImpl : windows.win32.system.com.IDispatchImpl {
    fun Xml(count: Int, sortProperty: Int, sortOrder: Int, filterFlags: Int, includeFlags: Int, xml: COpaquePointer?): Int
    fun get_Name(name: COpaquePointer?): Int
    fun Rename(name: COpaquePointer?): Int
    fun get_Url(feedUrl: COpaquePointer?): Int
    fun put_Url(feedUrl: COpaquePointer?): Int
    fun get_LocalId(feedGuid: COpaquePointer?): Int
    fun get_Path(path: COpaquePointer?): Int
    fun Move(newParentPath: COpaquePointer?): Int
    fun get_Parent(disp: COpaquePointer?): Int
    fun get_LastWriteTime(lastWrite: COpaquePointer?): Int
    fun Delete(): Int
    fun Download(): Int
    fun AsyncDownload(): Int
    fun CancelAsyncDownload(): Int
    fun get_SyncSetting(syncSetting: COpaquePointer?): Int
    fun put_SyncSetting(syncSetting: Int): Int
    fun get_Interval(minutes: COpaquePointer?): Int
    fun put_Interval(minutes: Int): Int
    fun get_LastDownloadTime(lastDownload: COpaquePointer?): Int
    fun get_LocalEnclosurePath(path: COpaquePointer?): Int
    fun get_Items(disp: COpaquePointer?): Int
    fun GetItem(itemId: Int, disp: COpaquePointer?): Int
    fun get_Title(title: COpaquePointer?): Int
    fun get_Description(description: COpaquePointer?): Int
    fun get_Link(homePage: COpaquePointer?): Int
    fun get_Image(imageUrl: COpaquePointer?): Int
    fun get_LastBuildDate(lastBuildDate: COpaquePointer?): Int
    fun get_PubDate(lastPopulateDate: COpaquePointer?): Int
    fun get_Ttl(ttl: COpaquePointer?): Int
    fun get_Language(language: COpaquePointer?): Int
    fun get_Copyright(copyright: COpaquePointer?): Int
    fun get_MaxItemCount(count: COpaquePointer?): Int
    fun put_MaxItemCount(count: Int): Int
    fun get_DownloadEnclosuresAutomatically(downloadEnclosuresAutomatically: COpaquePointer?): Int
    fun put_DownloadEnclosuresAutomatically(downloadEnclosuresAutomatically: Short): Int
    fun get_DownloadStatus(status: COpaquePointer?): Int
    fun get_LastDownloadError(error: COpaquePointer?): Int
    fun Merge(feedXml: COpaquePointer?, feedUrl: COpaquePointer?): Int
    fun get_DownloadUrl(feedUrl: COpaquePointer?): Int
    fun get_IsList(isList: COpaquePointer?): Int
    fun MarkAllItemsRead(): Int
    fun GetWatcher(scope: Int, mask: Int, disp: COpaquePointer?): Int
    fun get_UnreadItemCount(count: COpaquePointer?): Int
    fun get_ItemCount(count: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf7f915d8u, 0x2edeu, 0x42bcu, 0x98e7a5d05063a757uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf7f915d8u, 0x2edeu, 0x42bcu, 0x98e7a5d05063a757uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFeedImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IFeedImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IFeedImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IFeedImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: Int, a3: Int, a4: Int, a5: COpaquePointer? -> implemented(self) { (it as IFeedImpl).Xml(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFeedImpl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFeedImpl).Rename(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFeedImpl).get_Url(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFeedImpl).put_Url(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFeedImpl).get_LocalId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFeedImpl).get_Path(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFeedImpl).Move(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFeedImpl).get_Parent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFeedImpl).get_LastWriteTime(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFeedImpl).Delete() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFeedImpl).Download() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFeedImpl).AsyncDownload() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFeedImpl).CancelAsyncDownload() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFeedImpl).get_SyncSetting(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IFeedImpl).put_SyncSetting(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFeedImpl).get_Interval(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IFeedImpl).put_Interval(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFeedImpl).get_LastDownloadTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFeedImpl).get_LocalEnclosurePath(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFeedImpl).get_Items(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IFeedImpl).GetItem(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFeedImpl).get_Title(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFeedImpl).get_Description(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFeedImpl).get_Link(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFeedImpl).get_Image(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFeedImpl).get_LastBuildDate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFeedImpl).get_PubDate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFeedImpl).get_Ttl(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFeedImpl).get_Language(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFeedImpl).get_Copyright(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFeedImpl).get_MaxItemCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IFeedImpl).put_MaxItemCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFeedImpl).get_DownloadEnclosuresAutomatically(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IFeedImpl).put_DownloadEnclosuresAutomatically(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFeedImpl).get_DownloadStatus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFeedImpl).get_LastDownloadError(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IFeedImpl).Merge(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFeedImpl).get_DownloadUrl(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFeedImpl).get_IsList(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFeedImpl).MarkAllItemsRead() } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IFeedImpl).GetWatcher(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFeedImpl).get_UnreadItemCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFeedImpl).get_ItemCount(a0) } },
            ))
        }
    }
}

private fun abiIFeed2_51(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 51).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIFeed2_52(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 52).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFeed2_53(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 53).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFeed2_54(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 54).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFeed2_55(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 55).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIFeed2_56(self: COpaquePointer?): Int = method(self, 56).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IFeed2(ptr: COpaquePointer) : IFeed(ptr) {
    fun GetItemByEffectiveId(itemEffectiveId: Int, disp: CPointer<*>?): Int = checkHresult(abiIFeed2_51(ptr, itemEffectiveId, disp))
    fun GetItemByEffectiveId(itemEffectiveId: Int, disp: CValuesRef<*>?): Int = memScoped { GetItemByEffectiveId(itemEffectiveId, disp?.getPointer(this)) }
    fun get_LastItemDownloadTime(lastItemDownloadTime: CPointer<*>?): Int = checkHresult(abiIFeed2_52(ptr, lastItemDownloadTime))
    fun get_LastItemDownloadTime(lastItemDownloadTime: CValuesRef<*>?): Int = memScoped { get_LastItemDownloadTime(lastItemDownloadTime?.getPointer(this)) }
    fun get_Username(username: CPointer<*>?): Int = checkHresult(abiIFeed2_53(ptr, username))
    fun get_Username(username: CValuesRef<*>?): Int = memScoped { get_Username(username?.getPointer(this)) }
    fun get_Password(password: CPointer<*>?): Int = checkHresult(abiIFeed2_54(ptr, password))
    fun get_Password(password: CValuesRef<*>?): Int = memScoped { get_Password(password?.getPointer(this)) }
    fun SetCredentials(username: CPointer<*>?, password: CPointer<*>?): Int = checkHresult(abiIFeed2_55(ptr, username, password))
    fun SetCredentials(username: CValuesRef<*>?, password: CValuesRef<*>?): Int = memScoped { SetCredentials(username?.getPointer(this), password?.getPointer(this)) }
    fun ClearCredentials(): Int = checkHresult(abiIFeed2_56(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x33f2ea09u, 0x1398u, 0x4ab9u, 0xb6a4f94b49d0a42euL)
    }
}

interface IFeed2Impl : IFeedImpl {
    fun GetItemByEffectiveId(itemEffectiveId: Int, disp: COpaquePointer?): Int
    fun get_LastItemDownloadTime(lastItemDownloadTime: COpaquePointer?): Int
    fun get_Username(username: COpaquePointer?): Int
    fun get_Password(password: COpaquePointer?): Int
    fun SetCredentials(username: COpaquePointer?, password: COpaquePointer?): Int
    fun ClearCredentials(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x33f2ea09u, 0x1398u, 0x4ab9u, 0xb6a4f94b49d0a42euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x33f2ea09u, 0x1398u, 0x4ab9u, 0xb6a4f94b49d0a42euL), guidOf(0xf7f915d8u, 0x2edeu, 0x42bcu, 0x98e7a5d05063a757uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFeed2Impl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IFeed2Impl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IFeed2Impl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IFeed2Impl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: Int, a3: Int, a4: Int, a5: COpaquePointer? -> implemented(self) { (it as IFeed2Impl).Xml(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFeed2Impl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFeed2Impl).Rename(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFeed2Impl).get_Url(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFeed2Impl).put_Url(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFeed2Impl).get_LocalId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFeed2Impl).get_Path(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFeed2Impl).Move(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFeed2Impl).get_Parent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFeed2Impl).get_LastWriteTime(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFeed2Impl).Delete() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFeed2Impl).Download() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFeed2Impl).AsyncDownload() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFeed2Impl).CancelAsyncDownload() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFeed2Impl).get_SyncSetting(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IFeed2Impl).put_SyncSetting(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFeed2Impl).get_Interval(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IFeed2Impl).put_Interval(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFeed2Impl).get_LastDownloadTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFeed2Impl).get_LocalEnclosurePath(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFeed2Impl).get_Items(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IFeed2Impl).GetItem(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFeed2Impl).get_Title(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFeed2Impl).get_Description(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFeed2Impl).get_Link(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFeed2Impl).get_Image(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFeed2Impl).get_LastBuildDate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFeed2Impl).get_PubDate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFeed2Impl).get_Ttl(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFeed2Impl).get_Language(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFeed2Impl).get_Copyright(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFeed2Impl).get_MaxItemCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IFeed2Impl).put_MaxItemCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFeed2Impl).get_DownloadEnclosuresAutomatically(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IFeed2Impl).put_DownloadEnclosuresAutomatically(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFeed2Impl).get_DownloadStatus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFeed2Impl).get_LastDownloadError(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IFeed2Impl).Merge(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFeed2Impl).get_DownloadUrl(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFeed2Impl).get_IsList(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFeed2Impl).MarkAllItemsRead() } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IFeed2Impl).GetWatcher(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFeed2Impl).get_UnreadItemCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFeed2Impl).get_ItemCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IFeed2Impl).GetItemByEffectiveId(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFeed2Impl).get_LastItemDownloadTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFeed2Impl).get_Username(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFeed2Impl).get_Password(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IFeed2Impl).SetCredentials(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFeed2Impl).ClearCredentials() } },
            ))
        }
    }
}

private fun abiIFeedEnclosure_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFeedEnclosure_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFeedEnclosure_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFeedEnclosure_10(self: COpaquePointer?): Int = method(self, 10).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIFeedEnclosure_11(self: COpaquePointer?): Int = method(self, 11).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIFeedEnclosure_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFeedEnclosure_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFeedEnclosure_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFeedEnclosure_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFeedEnclosure_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFeedEnclosure_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFeedEnclosure_18(self: COpaquePointer?): Int = method(self, 18).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIFeedEnclosure_19(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

open class IFeedEnclosure(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Url(enclosureUrl: CPointer<*>?): Int = checkHresult(abiIFeedEnclosure_7(ptr, enclosureUrl))
    fun get_Url(enclosureUrl: CValuesRef<*>?): Int = memScoped { get_Url(enclosureUrl?.getPointer(this)) }
    fun get_Type(mimeType: CPointer<*>?): Int = checkHresult(abiIFeedEnclosure_8(ptr, mimeType))
    fun get_Type(mimeType: CValuesRef<*>?): Int = memScoped { get_Type(mimeType?.getPointer(this)) }
    fun get_Length(length: CPointer<*>?): Int = checkHresult(abiIFeedEnclosure_9(ptr, length))
    fun get_Length(length: CValuesRef<*>?): Int = memScoped { get_Length(length?.getPointer(this)) }
    fun AsyncDownload(): Int = checkHresult(abiIFeedEnclosure_10(ptr))
    fun CancelAsyncDownload(): Int = checkHresult(abiIFeedEnclosure_11(ptr))
    fun get_DownloadStatus(status: CPointer<*>?): Int = checkHresult(abiIFeedEnclosure_12(ptr, status))
    fun get_DownloadStatus(status: CValuesRef<*>?): Int = memScoped { get_DownloadStatus(status?.getPointer(this)) }
    fun get_LastDownloadError(error: CPointer<*>?): Int = checkHresult(abiIFeedEnclosure_13(ptr, error))
    fun get_LastDownloadError(error: CValuesRef<*>?): Int = memScoped { get_LastDownloadError(error?.getPointer(this)) }
    fun get_LocalPath(localPath: CPointer<*>?): Int = checkHresult(abiIFeedEnclosure_14(ptr, localPath))
    fun get_LocalPath(localPath: CValuesRef<*>?): Int = memScoped { get_LocalPath(localPath?.getPointer(this)) }
    fun get_Parent(disp: CPointer<*>?): Int = checkHresult(abiIFeedEnclosure_15(ptr, disp))
    fun get_Parent(disp: CValuesRef<*>?): Int = memScoped { get_Parent(disp?.getPointer(this)) }
    fun get_DownloadUrl(enclosureUrl: CPointer<*>?): Int = checkHresult(abiIFeedEnclosure_16(ptr, enclosureUrl))
    fun get_DownloadUrl(enclosureUrl: CValuesRef<*>?): Int = memScoped { get_DownloadUrl(enclosureUrl?.getPointer(this)) }
    fun get_DownloadMimeType(mimeType: CPointer<*>?): Int = checkHresult(abiIFeedEnclosure_17(ptr, mimeType))
    fun get_DownloadMimeType(mimeType: CValuesRef<*>?): Int = memScoped { get_DownloadMimeType(mimeType?.getPointer(this)) }
    fun RemoveFile(): Int = checkHresult(abiIFeedEnclosure_18(ptr))
    fun SetFile(downloadUrl: CPointer<*>?, downloadFilePath: CPointer<*>?, downloadMimeType: CPointer<*>?, enclosureFilename: CPointer<*>?): Int = checkHresult(abiIFeedEnclosure_19(ptr, downloadUrl, downloadFilePath, downloadMimeType, enclosureFilename))
    fun SetFile(downloadUrl: CValuesRef<*>?, downloadFilePath: CValuesRef<*>?, downloadMimeType: CValuesRef<*>?, enclosureFilename: CValuesRef<*>?): Int = memScoped { SetFile(downloadUrl?.getPointer(this), downloadFilePath?.getPointer(this), downloadMimeType?.getPointer(this), enclosureFilename?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x361c26f7u, 0x90a4u, 0x4e67u, 0xae093a36a546436auL)
    }
}

interface IFeedEnclosureImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Url(enclosureUrl: COpaquePointer?): Int
    fun get_Type(mimeType: COpaquePointer?): Int
    fun get_Length(length: COpaquePointer?): Int
    fun AsyncDownload(): Int
    fun CancelAsyncDownload(): Int
    fun get_DownloadStatus(status: COpaquePointer?): Int
    fun get_LastDownloadError(error: COpaquePointer?): Int
    fun get_LocalPath(localPath: COpaquePointer?): Int
    fun get_Parent(disp: COpaquePointer?): Int
    fun get_DownloadUrl(enclosureUrl: COpaquePointer?): Int
    fun get_DownloadMimeType(mimeType: COpaquePointer?): Int
    fun RemoveFile(): Int
    fun SetFile(downloadUrl: COpaquePointer?, downloadFilePath: COpaquePointer?, downloadMimeType: COpaquePointer?, enclosureFilename: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x361c26f7u, 0x90a4u, 0x4e67u, 0xae093a36a546436auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x361c26f7u, 0x90a4u, 0x4e67u, 0xae093a36a546436auL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFeedEnclosureImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IFeedEnclosureImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IFeedEnclosureImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IFeedEnclosureImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFeedEnclosureImpl).get_Url(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFeedEnclosureImpl).get_Type(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFeedEnclosureImpl).get_Length(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFeedEnclosureImpl).AsyncDownload() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFeedEnclosureImpl).CancelAsyncDownload() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFeedEnclosureImpl).get_DownloadStatus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFeedEnclosureImpl).get_LastDownloadError(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFeedEnclosureImpl).get_LocalPath(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFeedEnclosureImpl).get_Parent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFeedEnclosureImpl).get_DownloadUrl(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFeedEnclosureImpl).get_DownloadMimeType(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFeedEnclosureImpl).RemoveFile() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IFeedEnclosureImpl).SetFile(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIFeedEvents_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIFeedEvents_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFeedEvents_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIFeedEvents_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFeedEvents_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIFeedEvents_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFeedEvents_13(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiIFeedEvents_14(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

open class IFeedEvents(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun Error(): Int = checkHresult(abiIFeedEvents_7(ptr))
    fun FeedDeleted(path: CPointer<*>?): Int = checkHresult(abiIFeedEvents_8(ptr, path))
    fun FeedDeleted(path: CValuesRef<*>?): Int = memScoped { FeedDeleted(path?.getPointer(this)) }
    fun FeedRenamed(path: CPointer<*>?, oldPath: CPointer<*>?): Int = checkHresult(abiIFeedEvents_9(ptr, path, oldPath))
    fun FeedRenamed(path: CValuesRef<*>?, oldPath: CValuesRef<*>?): Int = memScoped { FeedRenamed(path?.getPointer(this), oldPath?.getPointer(this)) }
    fun FeedUrlChanged(path: CPointer<*>?): Int = checkHresult(abiIFeedEvents_10(ptr, path))
    fun FeedUrlChanged(path: CValuesRef<*>?): Int = memScoped { FeedUrlChanged(path?.getPointer(this)) }
    fun FeedMoved(path: CPointer<*>?, oldPath: CPointer<*>?): Int = checkHresult(abiIFeedEvents_11(ptr, path, oldPath))
    fun FeedMoved(path: CValuesRef<*>?, oldPath: CValuesRef<*>?): Int = memScoped { FeedMoved(path?.getPointer(this), oldPath?.getPointer(this)) }
    fun FeedDownloading(path: CPointer<*>?): Int = checkHresult(abiIFeedEvents_12(ptr, path))
    fun FeedDownloading(path: CValuesRef<*>?): Int = memScoped { FeedDownloading(path?.getPointer(this)) }
    fun FeedDownloadCompleted(path: CPointer<*>?, error: Int): Int = checkHresult(abiIFeedEvents_13(ptr, path, error))
    fun FeedDownloadCompleted(path: CValuesRef<*>?, error: Int): Int = memScoped { FeedDownloadCompleted(path?.getPointer(this), error) }
    fun FeedItemCountChanged(path: CPointer<*>?, itemCountType: Int): Int = checkHresult(abiIFeedEvents_14(ptr, path, itemCountType))
    fun FeedItemCountChanged(path: CValuesRef<*>?, itemCountType: Int): Int = memScoped { FeedItemCountChanged(path?.getPointer(this), itemCountType) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xabf35c99u, 0x681u, 0x47eau, 0x9a8c1436a375a99euL)
    }
}

interface IFeedEventsImpl : windows.win32.system.com.IDispatchImpl {
    fun Error(): Int
    fun FeedDeleted(path: COpaquePointer?): Int
    fun FeedRenamed(path: COpaquePointer?, oldPath: COpaquePointer?): Int
    fun FeedUrlChanged(path: COpaquePointer?): Int
    fun FeedMoved(path: COpaquePointer?, oldPath: COpaquePointer?): Int
    fun FeedDownloading(path: COpaquePointer?): Int
    fun FeedDownloadCompleted(path: COpaquePointer?, error: Int): Int
    fun FeedItemCountChanged(path: COpaquePointer?, itemCountType: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xabf35c99u, 0x681u, 0x47eau, 0x9a8c1436a375a99euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xabf35c99u, 0x681u, 0x47eau, 0x9a8c1436a375a99euL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFeedEventsImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IFeedEventsImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IFeedEventsImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IFeedEventsImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFeedEventsImpl).Error() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFeedEventsImpl).FeedDeleted(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IFeedEventsImpl).FeedRenamed(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFeedEventsImpl).FeedUrlChanged(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IFeedEventsImpl).FeedMoved(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFeedEventsImpl).FeedDownloading(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IFeedEventsImpl).FeedDownloadCompleted(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IFeedEventsImpl).FeedItemCountChanged(a0, a1) } },
            ))
        }
    }
}

private fun abiIFeedFolder_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFeedFolder_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFeedFolder_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIFeedFolder_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIFeedFolder_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIFeedFolder_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIFeedFolder_13(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIFeedFolder_14(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIFeedFolder_15(self: COpaquePointer?): Int = method(self, 15).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIFeedFolder_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFeedFolder_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFeedFolder_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFeedFolder_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFeedFolder_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFeedFolder_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFeedFolder_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFeedFolder_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFeedFolder_24(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

open class IFeedFolder(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Feeds(disp: CPointer<*>?): Int = checkHresult(abiIFeedFolder_7(ptr, disp))
    fun get_Feeds(disp: CValuesRef<*>?): Int = memScoped { get_Feeds(disp?.getPointer(this)) }
    fun get_Subfolders(disp: CPointer<*>?): Int = checkHresult(abiIFeedFolder_8(ptr, disp))
    fun get_Subfolders(disp: CValuesRef<*>?): Int = memScoped { get_Subfolders(disp?.getPointer(this)) }
    fun CreateFeed(feedName: CPointer<*>?, feedUrl: CPointer<*>?, disp: CPointer<*>?): Int = checkHresult(abiIFeedFolder_9(ptr, feedName, feedUrl, disp))
    fun CreateFeed(feedName: CValuesRef<*>?, feedUrl: CValuesRef<*>?, disp: CValuesRef<*>?): Int = memScoped { CreateFeed(feedName?.getPointer(this), feedUrl?.getPointer(this), disp?.getPointer(this)) }
    fun CreateSubfolder(folderName: CPointer<*>?, disp: CPointer<*>?): Int = checkHresult(abiIFeedFolder_10(ptr, folderName, disp))
    fun CreateSubfolder(folderName: CValuesRef<*>?, disp: CValuesRef<*>?): Int = memScoped { CreateSubfolder(folderName?.getPointer(this), disp?.getPointer(this)) }
    fun ExistsFeed(feedName: CPointer<*>?, exists: CPointer<*>?): Int = checkHresult(abiIFeedFolder_11(ptr, feedName, exists))
    fun ExistsFeed(feedName: CValuesRef<*>?, exists: CValuesRef<*>?): Int = memScoped { ExistsFeed(feedName?.getPointer(this), exists?.getPointer(this)) }
    fun GetFeed(feedName: CPointer<*>?, disp: CPointer<*>?): Int = checkHresult(abiIFeedFolder_12(ptr, feedName, disp))
    fun GetFeed(feedName: CValuesRef<*>?, disp: CValuesRef<*>?): Int = memScoped { GetFeed(feedName?.getPointer(this), disp?.getPointer(this)) }
    fun ExistsSubfolder(folderName: CPointer<*>?, exists: CPointer<*>?): Int = checkHresult(abiIFeedFolder_13(ptr, folderName, exists))
    fun ExistsSubfolder(folderName: CValuesRef<*>?, exists: CValuesRef<*>?): Int = memScoped { ExistsSubfolder(folderName?.getPointer(this), exists?.getPointer(this)) }
    fun GetSubfolder(folderName: CPointer<*>?, disp: CPointer<*>?): Int = checkHresult(abiIFeedFolder_14(ptr, folderName, disp))
    fun GetSubfolder(folderName: CValuesRef<*>?, disp: CValuesRef<*>?): Int = memScoped { GetSubfolder(folderName?.getPointer(this), disp?.getPointer(this)) }
    fun Delete(): Int = checkHresult(abiIFeedFolder_15(ptr))
    fun get_Name(folderName: CPointer<*>?): Int = checkHresult(abiIFeedFolder_16(ptr, folderName))
    fun get_Name(folderName: CValuesRef<*>?): Int = memScoped { get_Name(folderName?.getPointer(this)) }
    fun Rename(folderName: CPointer<*>?): Int = checkHresult(abiIFeedFolder_17(ptr, folderName))
    fun Rename(folderName: CValuesRef<*>?): Int = memScoped { Rename(folderName?.getPointer(this)) }
    fun get_Path(folderPath: CPointer<*>?): Int = checkHresult(abiIFeedFolder_18(ptr, folderPath))
    fun get_Path(folderPath: CValuesRef<*>?): Int = memScoped { get_Path(folderPath?.getPointer(this)) }
    fun Move(newParentPath: CPointer<*>?): Int = checkHresult(abiIFeedFolder_19(ptr, newParentPath))
    fun Move(newParentPath: CValuesRef<*>?): Int = memScoped { Move(newParentPath?.getPointer(this)) }
    fun get_Parent(disp: CPointer<*>?): Int = checkHresult(abiIFeedFolder_20(ptr, disp))
    fun get_Parent(disp: CValuesRef<*>?): Int = memScoped { get_Parent(disp?.getPointer(this)) }
    fun get_IsRoot(isRoot: CPointer<*>?): Int = checkHresult(abiIFeedFolder_21(ptr, isRoot))
    fun get_IsRoot(isRoot: CValuesRef<*>?): Int = memScoped { get_IsRoot(isRoot?.getPointer(this)) }
    fun get_TotalUnreadItemCount(count: CPointer<*>?): Int = checkHresult(abiIFeedFolder_22(ptr, count))
    fun get_TotalUnreadItemCount(count: CValuesRef<*>?): Int = memScoped { get_TotalUnreadItemCount(count?.getPointer(this)) }
    fun get_TotalItemCount(count: CPointer<*>?): Int = checkHresult(abiIFeedFolder_23(ptr, count))
    fun get_TotalItemCount(count: CValuesRef<*>?): Int = memScoped { get_TotalItemCount(count?.getPointer(this)) }
    fun GetWatcher(scope: Int, mask: Int, disp: CPointer<*>?): Int = checkHresult(abiIFeedFolder_24(ptr, scope, mask, disp))
    fun GetWatcher(scope: Int, mask: Int, disp: CValuesRef<*>?): Int = memScoped { GetWatcher(scope, mask, disp?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x81f04ad1u, 0x4194u, 0x4d7du, 0x86d611813cec163cuL)
    }
}

interface IFeedFolderImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Feeds(disp: COpaquePointer?): Int
    fun get_Subfolders(disp: COpaquePointer?): Int
    fun CreateFeed(feedName: COpaquePointer?, feedUrl: COpaquePointer?, disp: COpaquePointer?): Int
    fun CreateSubfolder(folderName: COpaquePointer?, disp: COpaquePointer?): Int
    fun ExistsFeed(feedName: COpaquePointer?, exists: COpaquePointer?): Int
    fun GetFeed(feedName: COpaquePointer?, disp: COpaquePointer?): Int
    fun ExistsSubfolder(folderName: COpaquePointer?, exists: COpaquePointer?): Int
    fun GetSubfolder(folderName: COpaquePointer?, disp: COpaquePointer?): Int
    fun Delete(): Int
    fun get_Name(folderName: COpaquePointer?): Int
    fun Rename(folderName: COpaquePointer?): Int
    fun get_Path(folderPath: COpaquePointer?): Int
    fun Move(newParentPath: COpaquePointer?): Int
    fun get_Parent(disp: COpaquePointer?): Int
    fun get_IsRoot(isRoot: COpaquePointer?): Int
    fun get_TotalUnreadItemCount(count: COpaquePointer?): Int
    fun get_TotalItemCount(count: COpaquePointer?): Int
    fun GetWatcher(scope: Int, mask: Int, disp: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x81f04ad1u, 0x4194u, 0x4d7du, 0x86d611813cec163cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x81f04ad1u, 0x4194u, 0x4d7du, 0x86d611813cec163cuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFeedFolderImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IFeedFolderImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IFeedFolderImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IFeedFolderImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFeedFolderImpl).get_Feeds(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFeedFolderImpl).get_Subfolders(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IFeedFolderImpl).CreateFeed(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IFeedFolderImpl).CreateSubfolder(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IFeedFolderImpl).ExistsFeed(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IFeedFolderImpl).GetFeed(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IFeedFolderImpl).ExistsSubfolder(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IFeedFolderImpl).GetSubfolder(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFeedFolderImpl).Delete() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFeedFolderImpl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFeedFolderImpl).Rename(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFeedFolderImpl).get_Path(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFeedFolderImpl).Move(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFeedFolderImpl).get_Parent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFeedFolderImpl).get_IsRoot(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFeedFolderImpl).get_TotalUnreadItemCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFeedFolderImpl).get_TotalItemCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IFeedFolderImpl).GetWatcher(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIFeedFolderEvents_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIFeedFolderEvents_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFeedFolderEvents_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFeedFolderEvents_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIFeedFolderEvents_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIFeedFolderEvents_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIFeedFolderEvents_13(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiIFeedFolderEvents_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFeedFolderEvents_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFeedFolderEvents_16(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIFeedFolderEvents_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFeedFolderEvents_18(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIFeedFolderEvents_19(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIFeedFolderEvents_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFeedFolderEvents_21(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 21).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiIFeedFolderEvents_22(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 22).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

open class IFeedFolderEvents(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun Error(): Int = checkHresult(abiIFeedFolderEvents_7(ptr))
    fun FolderAdded(path: CPointer<*>?): Int = checkHresult(abiIFeedFolderEvents_8(ptr, path))
    fun FolderAdded(path: CValuesRef<*>?): Int = memScoped { FolderAdded(path?.getPointer(this)) }
    fun FolderDeleted(path: CPointer<*>?): Int = checkHresult(abiIFeedFolderEvents_9(ptr, path))
    fun FolderDeleted(path: CValuesRef<*>?): Int = memScoped { FolderDeleted(path?.getPointer(this)) }
    fun FolderRenamed(path: CPointer<*>?, oldPath: CPointer<*>?): Int = checkHresult(abiIFeedFolderEvents_10(ptr, path, oldPath))
    fun FolderRenamed(path: CValuesRef<*>?, oldPath: CValuesRef<*>?): Int = memScoped { FolderRenamed(path?.getPointer(this), oldPath?.getPointer(this)) }
    fun FolderMovedFrom(path: CPointer<*>?, oldPath: CPointer<*>?): Int = checkHresult(abiIFeedFolderEvents_11(ptr, path, oldPath))
    fun FolderMovedFrom(path: CValuesRef<*>?, oldPath: CValuesRef<*>?): Int = memScoped { FolderMovedFrom(path?.getPointer(this), oldPath?.getPointer(this)) }
    fun FolderMovedTo(path: CPointer<*>?, oldPath: CPointer<*>?): Int = checkHresult(abiIFeedFolderEvents_12(ptr, path, oldPath))
    fun FolderMovedTo(path: CValuesRef<*>?, oldPath: CValuesRef<*>?): Int = memScoped { FolderMovedTo(path?.getPointer(this), oldPath?.getPointer(this)) }
    fun FolderItemCountChanged(path: CPointer<*>?, itemCountType: Int): Int = checkHresult(abiIFeedFolderEvents_13(ptr, path, itemCountType))
    fun FolderItemCountChanged(path: CValuesRef<*>?, itemCountType: Int): Int = memScoped { FolderItemCountChanged(path?.getPointer(this), itemCountType) }
    fun FeedAdded(path: CPointer<*>?): Int = checkHresult(abiIFeedFolderEvents_14(ptr, path))
    fun FeedAdded(path: CValuesRef<*>?): Int = memScoped { FeedAdded(path?.getPointer(this)) }
    fun FeedDeleted(path: CPointer<*>?): Int = checkHresult(abiIFeedFolderEvents_15(ptr, path))
    fun FeedDeleted(path: CValuesRef<*>?): Int = memScoped { FeedDeleted(path?.getPointer(this)) }
    fun FeedRenamed(path: CPointer<*>?, oldPath: CPointer<*>?): Int = checkHresult(abiIFeedFolderEvents_16(ptr, path, oldPath))
    fun FeedRenamed(path: CValuesRef<*>?, oldPath: CValuesRef<*>?): Int = memScoped { FeedRenamed(path?.getPointer(this), oldPath?.getPointer(this)) }
    fun FeedUrlChanged(path: CPointer<*>?): Int = checkHresult(abiIFeedFolderEvents_17(ptr, path))
    fun FeedUrlChanged(path: CValuesRef<*>?): Int = memScoped { FeedUrlChanged(path?.getPointer(this)) }
    fun FeedMovedFrom(path: CPointer<*>?, oldPath: CPointer<*>?): Int = checkHresult(abiIFeedFolderEvents_18(ptr, path, oldPath))
    fun FeedMovedFrom(path: CValuesRef<*>?, oldPath: CValuesRef<*>?): Int = memScoped { FeedMovedFrom(path?.getPointer(this), oldPath?.getPointer(this)) }
    fun FeedMovedTo(path: CPointer<*>?, oldPath: CPointer<*>?): Int = checkHresult(abiIFeedFolderEvents_19(ptr, path, oldPath))
    fun FeedMovedTo(path: CValuesRef<*>?, oldPath: CValuesRef<*>?): Int = memScoped { FeedMovedTo(path?.getPointer(this), oldPath?.getPointer(this)) }
    fun FeedDownloading(path: CPointer<*>?): Int = checkHresult(abiIFeedFolderEvents_20(ptr, path))
    fun FeedDownloading(path: CValuesRef<*>?): Int = memScoped { FeedDownloading(path?.getPointer(this)) }
    fun FeedDownloadCompleted(path: CPointer<*>?, error: Int): Int = checkHresult(abiIFeedFolderEvents_21(ptr, path, error))
    fun FeedDownloadCompleted(path: CValuesRef<*>?, error: Int): Int = memScoped { FeedDownloadCompleted(path?.getPointer(this), error) }
    fun FeedItemCountChanged(path: CPointer<*>?, itemCountType: Int): Int = checkHresult(abiIFeedFolderEvents_22(ptr, path, itemCountType))
    fun FeedItemCountChanged(path: CValuesRef<*>?, itemCountType: Int): Int = memScoped { FeedItemCountChanged(path?.getPointer(this), itemCountType) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x20a59fa6u, 0xa844u, 0x4630u, 0x9e98175f70b4d55buL)
    }
}

interface IFeedFolderEventsImpl : windows.win32.system.com.IDispatchImpl {
    fun Error(): Int
    fun FolderAdded(path: COpaquePointer?): Int
    fun FolderDeleted(path: COpaquePointer?): Int
    fun FolderRenamed(path: COpaquePointer?, oldPath: COpaquePointer?): Int
    fun FolderMovedFrom(path: COpaquePointer?, oldPath: COpaquePointer?): Int
    fun FolderMovedTo(path: COpaquePointer?, oldPath: COpaquePointer?): Int
    fun FolderItemCountChanged(path: COpaquePointer?, itemCountType: Int): Int
    fun FeedAdded(path: COpaquePointer?): Int
    fun FeedDeleted(path: COpaquePointer?): Int
    fun FeedRenamed(path: COpaquePointer?, oldPath: COpaquePointer?): Int
    fun FeedUrlChanged(path: COpaquePointer?): Int
    fun FeedMovedFrom(path: COpaquePointer?, oldPath: COpaquePointer?): Int
    fun FeedMovedTo(path: COpaquePointer?, oldPath: COpaquePointer?): Int
    fun FeedDownloading(path: COpaquePointer?): Int
    fun FeedDownloadCompleted(path: COpaquePointer?, error: Int): Int
    fun FeedItemCountChanged(path: COpaquePointer?, itemCountType: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x20a59fa6u, 0xa844u, 0x4630u, 0x9e98175f70b4d55buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x20a59fa6u, 0xa844u, 0x4630u, 0x9e98175f70b4d55buL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFeedFolderEventsImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IFeedFolderEventsImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IFeedFolderEventsImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IFeedFolderEventsImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFeedFolderEventsImpl).Error() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFeedFolderEventsImpl).FolderAdded(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFeedFolderEventsImpl).FolderDeleted(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IFeedFolderEventsImpl).FolderRenamed(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IFeedFolderEventsImpl).FolderMovedFrom(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IFeedFolderEventsImpl).FolderMovedTo(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IFeedFolderEventsImpl).FolderItemCountChanged(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFeedFolderEventsImpl).FeedAdded(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFeedFolderEventsImpl).FeedDeleted(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IFeedFolderEventsImpl).FeedRenamed(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFeedFolderEventsImpl).FeedUrlChanged(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IFeedFolderEventsImpl).FeedMovedFrom(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IFeedFolderEventsImpl).FeedMovedTo(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFeedFolderEventsImpl).FeedDownloading(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IFeedFolderEventsImpl).FeedDownloadCompleted(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IFeedFolderEventsImpl).FeedItemCountChanged(a0, a1) } },
            ))
        }
    }
}

private fun abiIFeedItem_7(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIFeedItem_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFeedItem_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFeedItem_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFeedItem_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFeedItem_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFeedItem_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFeedItem_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFeedItem_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFeedItem_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFeedItem_17(self: COpaquePointer?, a0: Short): Int = method(self, 17).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIFeedItem_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFeedItem_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFeedItem_20(self: COpaquePointer?): Int = method(self, 20).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIFeedItem_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFeedItem_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFeedItem_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IFeedItem(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun Xml(includeFlags: Int, xml: CPointer<*>?): Int = checkHresult(abiIFeedItem_7(ptr, includeFlags, xml))
    fun Xml(includeFlags: Int, xml: CValuesRef<*>?): Int = memScoped { Xml(includeFlags, xml?.getPointer(this)) }
    fun get_Title(title: CPointer<*>?): Int = checkHresult(abiIFeedItem_8(ptr, title))
    fun get_Title(title: CValuesRef<*>?): Int = memScoped { get_Title(title?.getPointer(this)) }
    fun get_Link(linkUrl: CPointer<*>?): Int = checkHresult(abiIFeedItem_9(ptr, linkUrl))
    fun get_Link(linkUrl: CValuesRef<*>?): Int = memScoped { get_Link(linkUrl?.getPointer(this)) }
    fun get_Guid(itemGuid: CPointer<*>?): Int = checkHresult(abiIFeedItem_10(ptr, itemGuid))
    fun get_Guid(itemGuid: CValuesRef<*>?): Int = memScoped { get_Guid(itemGuid?.getPointer(this)) }
    fun get_Description(description: CPointer<*>?): Int = checkHresult(abiIFeedItem_11(ptr, description))
    fun get_Description(description: CValuesRef<*>?): Int = memScoped { get_Description(description?.getPointer(this)) }
    fun get_PubDate(pubDate: CPointer<*>?): Int = checkHresult(abiIFeedItem_12(ptr, pubDate))
    fun get_PubDate(pubDate: CValuesRef<*>?): Int = memScoped { get_PubDate(pubDate?.getPointer(this)) }
    fun get_Comments(comments: CPointer<*>?): Int = checkHresult(abiIFeedItem_13(ptr, comments))
    fun get_Comments(comments: CValuesRef<*>?): Int = memScoped { get_Comments(comments?.getPointer(this)) }
    fun get_Author(author: CPointer<*>?): Int = checkHresult(abiIFeedItem_14(ptr, author))
    fun get_Author(author: CValuesRef<*>?): Int = memScoped { get_Author(author?.getPointer(this)) }
    fun get_Enclosure(disp: CPointer<*>?): Int = checkHresult(abiIFeedItem_15(ptr, disp))
    fun get_Enclosure(disp: CValuesRef<*>?): Int = memScoped { get_Enclosure(disp?.getPointer(this)) }
    fun get_IsRead(isRead: CPointer<*>?): Int = checkHresult(abiIFeedItem_16(ptr, isRead))
    fun get_IsRead(isRead: CValuesRef<*>?): Int = memScoped { get_IsRead(isRead?.getPointer(this)) }
    fun put_IsRead(isRead: Short): Int = checkHresult(abiIFeedItem_17(ptr, isRead))
    fun get_LocalId(itemId: CPointer<*>?): Int = checkHresult(abiIFeedItem_18(ptr, itemId))
    fun get_LocalId(itemId: CValuesRef<*>?): Int = memScoped { get_LocalId(itemId?.getPointer(this)) }
    fun get_Parent(disp: CPointer<*>?): Int = checkHresult(abiIFeedItem_19(ptr, disp))
    fun get_Parent(disp: CValuesRef<*>?): Int = memScoped { get_Parent(disp?.getPointer(this)) }
    fun Delete(): Int = checkHresult(abiIFeedItem_20(ptr))
    fun get_DownloadUrl(itemUrl: CPointer<*>?): Int = checkHresult(abiIFeedItem_21(ptr, itemUrl))
    fun get_DownloadUrl(itemUrl: CValuesRef<*>?): Int = memScoped { get_DownloadUrl(itemUrl?.getPointer(this)) }
    fun get_LastDownloadTime(lastDownload: CPointer<*>?): Int = checkHresult(abiIFeedItem_22(ptr, lastDownload))
    fun get_LastDownloadTime(lastDownload: CValuesRef<*>?): Int = memScoped { get_LastDownloadTime(lastDownload?.getPointer(this)) }
    fun get_Modified(modified: CPointer<*>?): Int = checkHresult(abiIFeedItem_23(ptr, modified))
    fun get_Modified(modified: CValuesRef<*>?): Int = memScoped { get_Modified(modified?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa1e6cadu, 0xa47u, 0x4da2u, 0xa13d5baaa5c8bd4fuL)
    }
}

interface IFeedItemImpl : windows.win32.system.com.IDispatchImpl {
    fun Xml(includeFlags: Int, xml: COpaquePointer?): Int
    fun get_Title(title: COpaquePointer?): Int
    fun get_Link(linkUrl: COpaquePointer?): Int
    fun get_Guid(itemGuid: COpaquePointer?): Int
    fun get_Description(description: COpaquePointer?): Int
    fun get_PubDate(pubDate: COpaquePointer?): Int
    fun get_Comments(comments: COpaquePointer?): Int
    fun get_Author(author: COpaquePointer?): Int
    fun get_Enclosure(disp: COpaquePointer?): Int
    fun get_IsRead(isRead: COpaquePointer?): Int
    fun put_IsRead(isRead: Short): Int
    fun get_LocalId(itemId: COpaquePointer?): Int
    fun get_Parent(disp: COpaquePointer?): Int
    fun Delete(): Int
    fun get_DownloadUrl(itemUrl: COpaquePointer?): Int
    fun get_LastDownloadTime(lastDownload: COpaquePointer?): Int
    fun get_Modified(modified: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa1e6cadu, 0xa47u, 0x4da2u, 0xa13d5baaa5c8bd4fuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa1e6cadu, 0xa47u, 0x4da2u, 0xa13d5baaa5c8bd4fuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFeedItemImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IFeedItemImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IFeedItemImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IFeedItemImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IFeedItemImpl).Xml(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFeedItemImpl).get_Title(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFeedItemImpl).get_Link(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFeedItemImpl).get_Guid(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFeedItemImpl).get_Description(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFeedItemImpl).get_PubDate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFeedItemImpl).get_Comments(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFeedItemImpl).get_Author(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFeedItemImpl).get_Enclosure(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFeedItemImpl).get_IsRead(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IFeedItemImpl).put_IsRead(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFeedItemImpl).get_LocalId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFeedItemImpl).get_Parent(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFeedItemImpl).Delete() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFeedItemImpl).get_DownloadUrl(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFeedItemImpl).get_LastDownloadTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFeedItemImpl).get_Modified(a0) } },
            ))
        }
    }
}

private fun abiIFeedItem2_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IFeedItem2(ptr: COpaquePointer) : IFeedItem(ptr) {
    fun get_EffectiveId(effectiveId: CPointer<*>?): Int = checkHresult(abiIFeedItem2_24(ptr, effectiveId))
    fun get_EffectiveId(effectiveId: CValuesRef<*>?): Int = memScoped { get_EffectiveId(effectiveId?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x79ac9ef4u, 0xf9c1u, 0x4d2bu, 0xa50ba7ffba4dcf37uL)
    }
}

interface IFeedItem2Impl : IFeedItemImpl {
    fun get_EffectiveId(effectiveId: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x79ac9ef4u, 0xf9c1u, 0x4d2bu, 0xa50ba7ffba4dcf37uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x79ac9ef4u, 0xf9c1u, 0x4d2bu, 0xa50ba7ffba4dcf37uL), guidOf(0xa1e6cadu, 0xa47u, 0x4da2u, 0xa13d5baaa5c8bd4fuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFeedItem2Impl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IFeedItem2Impl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IFeedItem2Impl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IFeedItem2Impl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IFeedItem2Impl).Xml(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFeedItem2Impl).get_Title(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFeedItem2Impl).get_Link(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFeedItem2Impl).get_Guid(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFeedItem2Impl).get_Description(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFeedItem2Impl).get_PubDate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFeedItem2Impl).get_Comments(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFeedItem2Impl).get_Author(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFeedItem2Impl).get_Enclosure(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFeedItem2Impl).get_IsRead(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IFeedItem2Impl).put_IsRead(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFeedItem2Impl).get_LocalId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFeedItem2Impl).get_Parent(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFeedItem2Impl).Delete() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFeedItem2Impl).get_DownloadUrl(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFeedItem2Impl).get_LastDownloadTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFeedItem2Impl).get_Modified(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFeedItem2Impl).get_EffectiveId(a0) } },
            ))
        }
    }
}

private fun abiIFeedsEnum_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFeedsEnum_8(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIFeedsEnum_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IFeedsEnum(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Count(count: CPointer<*>?): Int = checkHresult(abiIFeedsEnum_7(ptr, count))
    fun get_Count(count: CValuesRef<*>?): Int = memScoped { get_Count(count?.getPointer(this)) }
    fun Item(index: Int, disp: CPointer<*>?): Int = checkHresult(abiIFeedsEnum_8(ptr, index, disp))
    fun Item(index: Int, disp: CValuesRef<*>?): Int = memScoped { Item(index, disp?.getPointer(this)) }
    fun get__NewEnum(enumVar: CPointer<*>?): Int = checkHresult(abiIFeedsEnum_9(ptr, enumVar))
    fun get__NewEnum(enumVar: CValuesRef<*>?): Int = memScoped { get__NewEnum(enumVar?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe3cd0028u, 0x2eedu, 0x4c60u, 0x8faea3225309a836uL)
    }
}

interface IFeedsEnumImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Count(count: COpaquePointer?): Int
    fun Item(index: Int, disp: COpaquePointer?): Int
    fun get__NewEnum(enumVar: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe3cd0028u, 0x2eedu, 0x4c60u, 0x8faea3225309a836uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xe3cd0028u, 0x2eedu, 0x4c60u, 0x8faea3225309a836uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFeedsEnumImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IFeedsEnumImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IFeedsEnumImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IFeedsEnumImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFeedsEnumImpl).get_Count(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IFeedsEnumImpl).Item(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFeedsEnumImpl).get__NewEnum(a0) } },
            ))
        }
    }
}

private fun abiIFeedsManager_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFeedsManager_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIFeedsManager_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIFeedsManager_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIFeedsManager_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIFeedsManager_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIFeedsManager_13(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIFeedsManager_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFeedsManager_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFeedsManager_16(self: COpaquePointer?, a0: Int): Int = method(self, 16).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIFeedsManager_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFeedsManager_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFeedsManager_19(self: COpaquePointer?, a0: Int): Int = method(self, 19).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIFeedsManager_20(self: COpaquePointer?): Int = method(self, 20).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIFeedsManager_21(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIFeedsManager_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IFeedsManager(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_RootFolder(disp: CPointer<*>?): Int = checkHresult(abiIFeedsManager_7(ptr, disp))
    fun get_RootFolder(disp: CValuesRef<*>?): Int = memScoped { get_RootFolder(disp?.getPointer(this)) }
    fun IsSubscribed(feedUrl: CPointer<*>?, subscribed: CPointer<*>?): Int = checkHresult(abiIFeedsManager_8(ptr, feedUrl, subscribed))
    fun IsSubscribed(feedUrl: CValuesRef<*>?, subscribed: CValuesRef<*>?): Int = memScoped { IsSubscribed(feedUrl?.getPointer(this), subscribed?.getPointer(this)) }
    fun ExistsFeed(feedPath: CPointer<*>?, exists: CPointer<*>?): Int = checkHresult(abiIFeedsManager_9(ptr, feedPath, exists))
    fun ExistsFeed(feedPath: CValuesRef<*>?, exists: CValuesRef<*>?): Int = memScoped { ExistsFeed(feedPath?.getPointer(this), exists?.getPointer(this)) }
    fun GetFeed(feedPath: CPointer<*>?, disp: CPointer<*>?): Int = checkHresult(abiIFeedsManager_10(ptr, feedPath, disp))
    fun GetFeed(feedPath: CValuesRef<*>?, disp: CValuesRef<*>?): Int = memScoped { GetFeed(feedPath?.getPointer(this), disp?.getPointer(this)) }
    fun GetFeedByUrl(feedUrl: CPointer<*>?, disp: CPointer<*>?): Int = checkHresult(abiIFeedsManager_11(ptr, feedUrl, disp))
    fun GetFeedByUrl(feedUrl: CValuesRef<*>?, disp: CValuesRef<*>?): Int = memScoped { GetFeedByUrl(feedUrl?.getPointer(this), disp?.getPointer(this)) }
    fun ExistsFolder(folderPath: CPointer<*>?, exists: CPointer<*>?): Int = checkHresult(abiIFeedsManager_12(ptr, folderPath, exists))
    fun ExistsFolder(folderPath: CValuesRef<*>?, exists: CValuesRef<*>?): Int = memScoped { ExistsFolder(folderPath?.getPointer(this), exists?.getPointer(this)) }
    fun GetFolder(folderPath: CPointer<*>?, disp: CPointer<*>?): Int = checkHresult(abiIFeedsManager_13(ptr, folderPath, disp))
    fun GetFolder(folderPath: CValuesRef<*>?, disp: CValuesRef<*>?): Int = memScoped { GetFolder(folderPath?.getPointer(this), disp?.getPointer(this)) }
    fun DeleteFeed(feedPath: CPointer<*>?): Int = checkHresult(abiIFeedsManager_14(ptr, feedPath))
    fun DeleteFeed(feedPath: CValuesRef<*>?): Int = memScoped { DeleteFeed(feedPath?.getPointer(this)) }
    fun DeleteFolder(folderPath: CPointer<*>?): Int = checkHresult(abiIFeedsManager_15(ptr, folderPath))
    fun DeleteFolder(folderPath: CValuesRef<*>?): Int = memScoped { DeleteFolder(folderPath?.getPointer(this)) }
    fun BackgroundSync(action: Int): Int = checkHresult(abiIFeedsManager_16(ptr, action))
    fun get_BackgroundSyncStatus(status: CPointer<*>?): Int = checkHresult(abiIFeedsManager_17(ptr, status))
    fun get_BackgroundSyncStatus(status: CValuesRef<*>?): Int = memScoped { get_BackgroundSyncStatus(status?.getPointer(this)) }
    fun get_DefaultInterval(minutes: CPointer<*>?): Int = checkHresult(abiIFeedsManager_18(ptr, minutes))
    fun get_DefaultInterval(minutes: CValuesRef<*>?): Int = memScoped { get_DefaultInterval(minutes?.getPointer(this)) }
    fun put_DefaultInterval(minutes: Int): Int = checkHresult(abiIFeedsManager_19(ptr, minutes))
    fun AsyncSyncAll(): Int = checkHresult(abiIFeedsManager_20(ptr))
    fun Normalize(feedXmlIn: CPointer<*>?, feedXmlOut: CPointer<*>?): Int = checkHresult(abiIFeedsManager_21(ptr, feedXmlIn, feedXmlOut))
    fun Normalize(feedXmlIn: CValuesRef<*>?, feedXmlOut: CValuesRef<*>?): Int = memScoped { Normalize(feedXmlIn?.getPointer(this), feedXmlOut?.getPointer(this)) }
    fun get_ItemCountLimit(itemCountLimit: CPointer<*>?): Int = checkHresult(abiIFeedsManager_22(ptr, itemCountLimit))
    fun get_ItemCountLimit(itemCountLimit: CValuesRef<*>?): Int = memScoped { get_ItemCountLimit(itemCountLimit?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa74029ccu, 0x1f1au, 0x4906u, 0x88f0810638d86591uL)
    }
}

interface IFeedsManagerImpl : windows.win32.system.com.IDispatchImpl {
    fun get_RootFolder(disp: COpaquePointer?): Int
    fun IsSubscribed(feedUrl: COpaquePointer?, subscribed: COpaquePointer?): Int
    fun ExistsFeed(feedPath: COpaquePointer?, exists: COpaquePointer?): Int
    fun GetFeed(feedPath: COpaquePointer?, disp: COpaquePointer?): Int
    fun GetFeedByUrl(feedUrl: COpaquePointer?, disp: COpaquePointer?): Int
    fun ExistsFolder(folderPath: COpaquePointer?, exists: COpaquePointer?): Int
    fun GetFolder(folderPath: COpaquePointer?, disp: COpaquePointer?): Int
    fun DeleteFeed(feedPath: COpaquePointer?): Int
    fun DeleteFolder(folderPath: COpaquePointer?): Int
    fun BackgroundSync(action: Int): Int
    fun get_BackgroundSyncStatus(status: COpaquePointer?): Int
    fun get_DefaultInterval(minutes: COpaquePointer?): Int
    fun put_DefaultInterval(minutes: Int): Int
    fun AsyncSyncAll(): Int
    fun Normalize(feedXmlIn: COpaquePointer?, feedXmlOut: COpaquePointer?): Int
    fun get_ItemCountLimit(itemCountLimit: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa74029ccu, 0x1f1au, 0x4906u, 0x88f0810638d86591uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa74029ccu, 0x1f1au, 0x4906u, 0x88f0810638d86591uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFeedsManagerImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IFeedsManagerImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IFeedsManagerImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IFeedsManagerImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFeedsManagerImpl).get_RootFolder(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IFeedsManagerImpl).IsSubscribed(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IFeedsManagerImpl).ExistsFeed(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IFeedsManagerImpl).GetFeed(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IFeedsManagerImpl).GetFeedByUrl(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IFeedsManagerImpl).ExistsFolder(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IFeedsManagerImpl).GetFolder(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFeedsManagerImpl).DeleteFeed(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFeedsManagerImpl).DeleteFolder(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IFeedsManagerImpl).BackgroundSync(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFeedsManagerImpl).get_BackgroundSyncStatus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFeedsManagerImpl).get_DefaultInterval(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IFeedsManagerImpl).put_DefaultInterval(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFeedsManagerImpl).AsyncSyncAll() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IFeedsManagerImpl).Normalize(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFeedsManagerImpl).get_ItemCountLimit(a0) } },
            ))
        }
    }
}

private fun abiIWMPAudioRenderConfig_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPAudioRenderConfig_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IWMPAudioRenderConfig(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun get_audioOutputDevice(pbstrOutputDevice: CPointer<*>?): Int = checkHresult(abiIWMPAudioRenderConfig_3(ptr, pbstrOutputDevice))
    fun get_audioOutputDevice(pbstrOutputDevice: CValuesRef<*>?): Int = memScoped { get_audioOutputDevice(pbstrOutputDevice?.getPointer(this)) }
    fun put_audioOutputDevice(bstrOutputDevice: CPointer<*>?): Int = checkHresult(abiIWMPAudioRenderConfig_4(ptr, bstrOutputDevice))
    fun put_audioOutputDevice(bstrOutputDevice: CValuesRef<*>?): Int = memScoped { put_audioOutputDevice(bstrOutputDevice?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe79c6349u, 0x5997u, 0x4ce4u, 0x917c22a3391ec564uL)
    }
}

interface IWMPAudioRenderConfigImpl {
    fun get_audioOutputDevice(pbstrOutputDevice: COpaquePointer?): Int
    fun put_audioOutputDevice(bstrOutputDevice: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe79c6349u, 0x5997u, 0x4ce4u, 0x917c22a3391ec564uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xe79c6349u, 0x5997u, 0x4ce4u, 0x917c22a3391ec564uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPAudioRenderConfigImpl).get_audioOutputDevice(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPAudioRenderConfigImpl).put_audioOutputDevice(a0) } },
            ))
        }
    }
}

private fun abiIWMPCdrom_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPCdrom_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPCdrom_9(self: COpaquePointer?): Int = method(self, 9).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IWMPCdrom(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_driveSpecifier(pbstrDrive: CPointer<*>?): Int = checkHresult(abiIWMPCdrom_7(ptr, pbstrDrive))
    fun get_driveSpecifier(pbstrDrive: CValuesRef<*>?): Int = memScoped { get_driveSpecifier(pbstrDrive?.getPointer(this)) }
    fun get_playlist(ppPlaylist: CPointer<*>?): Int = checkHresult(abiIWMPCdrom_8(ptr, ppPlaylist))
    fun get_playlist(ppPlaylist: CValuesRef<*>?): Int = memScoped { get_playlist(ppPlaylist?.getPointer(this)) }
    fun eject(): Int = checkHresult(abiIWMPCdrom_9(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcfab6e98u, 0x8730u, 0x11d3u, 0xb38800c04f68574buL)
    }
}

interface IWMPCdromImpl : windows.win32.system.com.IDispatchImpl {
    fun get_driveSpecifier(pbstrDrive: COpaquePointer?): Int
    fun get_playlist(ppPlaylist: COpaquePointer?): Int
    fun eject(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcfab6e98u, 0x8730u, 0x11d3u, 0xb38800c04f68574buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xcfab6e98u, 0x8730u, 0x11d3u, 0xb38800c04f68574buL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPCdromImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IWMPCdromImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IWMPCdromImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IWMPCdromImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPCdromImpl).get_driveSpecifier(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPCdromImpl).get_playlist(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMPCdromImpl).eject() } },
            ))
        }
    }
}

private fun abiIWMPCdromBurn_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWMPCdromBurn_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWMPCdromBurn_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPCdromBurn_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPCdromBurn_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPCdromBurn_8(self: COpaquePointer?, a0: Int): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIWMPCdromBurn_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPCdromBurn_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPCdromBurn_11(self: COpaquePointer?): Int = method(self, 11).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWMPCdromBurn_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPCdromBurn_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPCdromBurn_14(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWMPCdromBurn_15(self: COpaquePointer?): Int = method(self, 15).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWMPCdromBurn_16(self: COpaquePointer?): Int = method(self, 16).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IWMPCdromBurn(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun isAvailable(bstrItem: CPointer<*>?, pIsAvailable: CPointer<*>?): Int = checkHresult(abiIWMPCdromBurn_3(ptr, bstrItem, pIsAvailable))
    fun isAvailable(bstrItem: CValuesRef<*>?, pIsAvailable: CValuesRef<*>?): Int = memScoped { isAvailable(bstrItem?.getPointer(this), pIsAvailable?.getPointer(this)) }
    fun getItemInfo(bstrItem: CPointer<*>?, pbstrVal: CPointer<*>?): Int = checkHresult(abiIWMPCdromBurn_4(ptr, bstrItem, pbstrVal))
    fun getItemInfo(bstrItem: CValuesRef<*>?, pbstrVal: CValuesRef<*>?): Int = memScoped { getItemInfo(bstrItem?.getPointer(this), pbstrVal?.getPointer(this)) }
    fun get_label(pbstrLabel: CPointer<*>?): Int = checkHresult(abiIWMPCdromBurn_5(ptr, pbstrLabel))
    fun get_label(pbstrLabel: CValuesRef<*>?): Int = memScoped { get_label(pbstrLabel?.getPointer(this)) }
    fun put_label(bstrLabel: CPointer<*>?): Int = checkHresult(abiIWMPCdromBurn_6(ptr, bstrLabel))
    fun put_label(bstrLabel: CValuesRef<*>?): Int = memScoped { put_label(bstrLabel?.getPointer(this)) }
    fun get_burnFormat(pwmpbf: CPointer<*>?): Int = checkHresult(abiIWMPCdromBurn_7(ptr, pwmpbf))
    fun get_burnFormat(pwmpbf: CValuesRef<*>?): Int = memScoped { get_burnFormat(pwmpbf?.getPointer(this)) }
    fun put_burnFormat(wmpbf: Int): Int = checkHresult(abiIWMPCdromBurn_8(ptr, wmpbf))
    fun get_burnPlaylist(ppPlaylist: CPointer<*>?): Int = checkHresult(abiIWMPCdromBurn_9(ptr, ppPlaylist))
    fun get_burnPlaylist(ppPlaylist: CValuesRef<*>?): Int = memScoped { get_burnPlaylist(ppPlaylist?.getPointer(this)) }
    fun put_burnPlaylist(pPlaylist: CPointer<*>?): Int = checkHresult(abiIWMPCdromBurn_10(ptr, pPlaylist))
    fun put_burnPlaylist(pPlaylist: CValuesRef<*>?): Int = memScoped { put_burnPlaylist(pPlaylist?.getPointer(this)) }
    fun refreshStatus(): Int = checkHresult(abiIWMPCdromBurn_11(ptr))
    fun get_burnState(pwmpbs: CPointer<*>?): Int = checkHresult(abiIWMPCdromBurn_12(ptr, pwmpbs))
    fun get_burnState(pwmpbs: CValuesRef<*>?): Int = memScoped { get_burnState(pwmpbs?.getPointer(this)) }
    fun get_burnProgress(plProgress: CPointer<*>?): Int = checkHresult(abiIWMPCdromBurn_13(ptr, plProgress))
    fun get_burnProgress(plProgress: CValuesRef<*>?): Int = memScoped { get_burnProgress(plProgress?.getPointer(this)) }
    fun startBurn(): Int = checkHresult(abiIWMPCdromBurn_14(ptr))
    fun stopBurn(): Int = checkHresult(abiIWMPCdromBurn_15(ptr))
    fun erase(): Int = checkHresult(abiIWMPCdromBurn_16(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbd94dbebu, 0x417fu, 0x4928u, 0xaa06087d56ed9b59uL)
    }
}

interface IWMPCdromBurnImpl {
    fun isAvailable(bstrItem: COpaquePointer?, pIsAvailable: COpaquePointer?): Int
    fun getItemInfo(bstrItem: COpaquePointer?, pbstrVal: COpaquePointer?): Int
    fun get_label(pbstrLabel: COpaquePointer?): Int
    fun put_label(bstrLabel: COpaquePointer?): Int
    fun get_burnFormat(pwmpbf: COpaquePointer?): Int
    fun put_burnFormat(wmpbf: Int): Int
    fun get_burnPlaylist(ppPlaylist: COpaquePointer?): Int
    fun put_burnPlaylist(pPlaylist: COpaquePointer?): Int
    fun refreshStatus(): Int
    fun get_burnState(pwmpbs: COpaquePointer?): Int
    fun get_burnProgress(plProgress: COpaquePointer?): Int
    fun startBurn(): Int
    fun stopBurn(): Int
    fun erase(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbd94dbebu, 0x417fu, 0x4928u, 0xaa06087d56ed9b59uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xbd94dbebu, 0x417fu, 0x4928u, 0xaa06087d56ed9b59uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMPCdromBurnImpl).isAvailable(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMPCdromBurnImpl).getItemInfo(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPCdromBurnImpl).get_label(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPCdromBurnImpl).put_label(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPCdromBurnImpl).get_burnFormat(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IWMPCdromBurnImpl).put_burnFormat(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPCdromBurnImpl).get_burnPlaylist(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPCdromBurnImpl).put_burnPlaylist(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMPCdromBurnImpl).refreshStatus() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPCdromBurnImpl).get_burnState(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPCdromBurnImpl).get_burnProgress(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMPCdromBurnImpl).startBurn() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMPCdromBurnImpl).stopBurn() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMPCdromBurnImpl).erase() } },
            ))
        }
    }
}

private fun abiIWMPCdromCollection_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPCdromCollection_8(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIWMPCdromCollection_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IWMPCdromCollection(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_count(plCount: CPointer<*>?): Int = checkHresult(abiIWMPCdromCollection_7(ptr, plCount))
    fun get_count(plCount: CValuesRef<*>?): Int = memScoped { get_count(plCount?.getPointer(this)) }
    fun item(lIndex: Int, ppItem: CPointer<*>?): Int = checkHresult(abiIWMPCdromCollection_8(ptr, lIndex, ppItem))
    fun item(lIndex: Int, ppItem: CValuesRef<*>?): Int = memScoped { item(lIndex, ppItem?.getPointer(this)) }
    fun getByDriveSpecifier(bstrDriveSpecifier: CPointer<*>?, ppCdrom: CPointer<*>?): Int = checkHresult(abiIWMPCdromCollection_9(ptr, bstrDriveSpecifier, ppCdrom))
    fun getByDriveSpecifier(bstrDriveSpecifier: CValuesRef<*>?, ppCdrom: CValuesRef<*>?): Int = memScoped { getByDriveSpecifier(bstrDriveSpecifier?.getPointer(this), ppCdrom?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xee4c8fe2u, 0x34b2u, 0x11d3u, 0xa3bf006097c9b344uL)
    }
}

interface IWMPCdromCollectionImpl : windows.win32.system.com.IDispatchImpl {
    fun get_count(plCount: COpaquePointer?): Int
    fun item(lIndex: Int, ppItem: COpaquePointer?): Int
    fun getByDriveSpecifier(bstrDriveSpecifier: COpaquePointer?, ppCdrom: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xee4c8fe2u, 0x34b2u, 0x11d3u, 0xa3bf006097c9b344uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xee4c8fe2u, 0x34b2u, 0x11d3u, 0xa3bf006097c9b344uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPCdromCollectionImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IWMPCdromCollectionImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IWMPCdromCollectionImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IWMPCdromCollectionImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPCdromCollectionImpl).get_count(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IWMPCdromCollectionImpl).item(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMPCdromCollectionImpl).getByDriveSpecifier(a0, a1) } },
            ))
        }
    }
}

private fun abiIWMPCdromRip_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPCdromRip_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPCdromRip_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWMPCdromRip_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IWMPCdromRip(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun get_ripState(pwmprs: CPointer<*>?): Int = checkHresult(abiIWMPCdromRip_3(ptr, pwmprs))
    fun get_ripState(pwmprs: CValuesRef<*>?): Int = memScoped { get_ripState(pwmprs?.getPointer(this)) }
    fun get_ripProgress(plProgress: CPointer<*>?): Int = checkHresult(abiIWMPCdromRip_4(ptr, plProgress))
    fun get_ripProgress(plProgress: CValuesRef<*>?): Int = memScoped { get_ripProgress(plProgress?.getPointer(this)) }
    fun startRip(): Int = checkHresult(abiIWMPCdromRip_5(ptr))
    fun stopRip(): Int = checkHresult(abiIWMPCdromRip_6(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x56e2294fu, 0x69edu, 0x4629u, 0xa869aea72c0dcc2cuL)
    }
}

interface IWMPCdromRipImpl {
    fun get_ripState(pwmprs: COpaquePointer?): Int
    fun get_ripProgress(plProgress: COpaquePointer?): Int
    fun startRip(): Int
    fun stopRip(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x56e2294fu, 0x69edu, 0x4629u, 0xa869aea72c0dcc2cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x56e2294fu, 0x69edu, 0x4629u, 0xa869aea72c0dcc2cuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPCdromRipImpl).get_ripState(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPCdromRipImpl).get_ripProgress(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMPCdromRipImpl).startRip() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMPCdromRipImpl).stopRip() } },
            ))
        }
    }
}

private fun abiIWMPClosedCaption_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPClosedCaption_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPClosedCaption_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPClosedCaption_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPClosedCaption_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPClosedCaption_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPClosedCaption_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPClosedCaption_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IWMPClosedCaption(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_SAMIStyle(pbstrSAMIStyle: CPointer<*>?): Int = checkHresult(abiIWMPClosedCaption_7(ptr, pbstrSAMIStyle))
    fun get_SAMIStyle(pbstrSAMIStyle: CValuesRef<*>?): Int = memScoped { get_SAMIStyle(pbstrSAMIStyle?.getPointer(this)) }
    fun put_SAMIStyle(bstrSAMIStyle: CPointer<*>?): Int = checkHresult(abiIWMPClosedCaption_8(ptr, bstrSAMIStyle))
    fun put_SAMIStyle(bstrSAMIStyle: CValuesRef<*>?): Int = memScoped { put_SAMIStyle(bstrSAMIStyle?.getPointer(this)) }
    fun get_SAMILang(pbstrSAMILang: CPointer<*>?): Int = checkHresult(abiIWMPClosedCaption_9(ptr, pbstrSAMILang))
    fun get_SAMILang(pbstrSAMILang: CValuesRef<*>?): Int = memScoped { get_SAMILang(pbstrSAMILang?.getPointer(this)) }
    fun put_SAMILang(bstrSAMILang: CPointer<*>?): Int = checkHresult(abiIWMPClosedCaption_10(ptr, bstrSAMILang))
    fun put_SAMILang(bstrSAMILang: CValuesRef<*>?): Int = memScoped { put_SAMILang(bstrSAMILang?.getPointer(this)) }
    fun get_SAMIFileName(pbstrSAMIFileName: CPointer<*>?): Int = checkHresult(abiIWMPClosedCaption_11(ptr, pbstrSAMIFileName))
    fun get_SAMIFileName(pbstrSAMIFileName: CValuesRef<*>?): Int = memScoped { get_SAMIFileName(pbstrSAMIFileName?.getPointer(this)) }
    fun put_SAMIFileName(bstrSAMIFileName: CPointer<*>?): Int = checkHresult(abiIWMPClosedCaption_12(ptr, bstrSAMIFileName))
    fun put_SAMIFileName(bstrSAMIFileName: CValuesRef<*>?): Int = memScoped { put_SAMIFileName(bstrSAMIFileName?.getPointer(this)) }
    fun get_captioningId(pbstrCaptioningID: CPointer<*>?): Int = checkHresult(abiIWMPClosedCaption_13(ptr, pbstrCaptioningID))
    fun get_captioningId(pbstrCaptioningID: CValuesRef<*>?): Int = memScoped { get_captioningId(pbstrCaptioningID?.getPointer(this)) }
    fun put_captioningId(bstrCaptioningID: CPointer<*>?): Int = checkHresult(abiIWMPClosedCaption_14(ptr, bstrCaptioningID))
    fun put_captioningId(bstrCaptioningID: CValuesRef<*>?): Int = memScoped { put_captioningId(bstrCaptioningID?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4f2df574u, 0xc588u, 0x11d3u, 0x9ed000c04fb6e937uL)
    }
}

interface IWMPClosedCaptionImpl : windows.win32.system.com.IDispatchImpl {
    fun get_SAMIStyle(pbstrSAMIStyle: COpaquePointer?): Int
    fun put_SAMIStyle(bstrSAMIStyle: COpaquePointer?): Int
    fun get_SAMILang(pbstrSAMILang: COpaquePointer?): Int
    fun put_SAMILang(bstrSAMILang: COpaquePointer?): Int
    fun get_SAMIFileName(pbstrSAMIFileName: COpaquePointer?): Int
    fun put_SAMIFileName(bstrSAMIFileName: COpaquePointer?): Int
    fun get_captioningId(pbstrCaptioningID: COpaquePointer?): Int
    fun put_captioningId(bstrCaptioningID: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4f2df574u, 0xc588u, 0x11d3u, 0x9ed000c04fb6e937uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x4f2df574u, 0xc588u, 0x11d3u, 0x9ed000c04fb6e937uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPClosedCaptionImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IWMPClosedCaptionImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IWMPClosedCaptionImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IWMPClosedCaptionImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPClosedCaptionImpl).get_SAMIStyle(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPClosedCaptionImpl).put_SAMIStyle(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPClosedCaptionImpl).get_SAMILang(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPClosedCaptionImpl).put_SAMILang(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPClosedCaptionImpl).get_SAMIFileName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPClosedCaptionImpl).put_SAMIFileName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPClosedCaptionImpl).get_captioningId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPClosedCaptionImpl).put_captioningId(a0) } },
            ))
        }
    }
}

private fun abiIWMPClosedCaption2_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPClosedCaption2_16(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIWMPClosedCaption2_17(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIWMPClosedCaption2_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPClosedCaption2_19(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

open class IWMPClosedCaption2(ptr: COpaquePointer) : IWMPClosedCaption(ptr) {
    fun get_SAMILangCount(plCount: CPointer<*>?): Int = checkHresult(abiIWMPClosedCaption2_15(ptr, plCount))
    fun get_SAMILangCount(plCount: CValuesRef<*>?): Int = memScoped { get_SAMILangCount(plCount?.getPointer(this)) }
    fun getSAMILangName(nIndex: Int, pbstrName: CPointer<*>?): Int = checkHresult(abiIWMPClosedCaption2_16(ptr, nIndex, pbstrName))
    fun getSAMILangName(nIndex: Int, pbstrName: CValuesRef<*>?): Int = memScoped { getSAMILangName(nIndex, pbstrName?.getPointer(this)) }
    fun getSAMILangID(nIndex: Int, plLangID: CPointer<*>?): Int = checkHresult(abiIWMPClosedCaption2_17(ptr, nIndex, plLangID))
    fun getSAMILangID(nIndex: Int, plLangID: CValuesRef<*>?): Int = memScoped { getSAMILangID(nIndex, plLangID?.getPointer(this)) }
    fun get_SAMIStyleCount(plCount: CPointer<*>?): Int = checkHresult(abiIWMPClosedCaption2_18(ptr, plCount))
    fun get_SAMIStyleCount(plCount: CValuesRef<*>?): Int = memScoped { get_SAMIStyleCount(plCount?.getPointer(this)) }
    fun getSAMIStyleName(nIndex: Int, pbstrName: CPointer<*>?): Int = checkHresult(abiIWMPClosedCaption2_19(ptr, nIndex, pbstrName))
    fun getSAMIStyleName(nIndex: Int, pbstrName: CValuesRef<*>?): Int = memScoped { getSAMIStyleName(nIndex, pbstrName?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x350ba78bu, 0x6bc8u, 0x4113u, 0xa5f5312056934eb6uL)
    }
}

interface IWMPClosedCaption2Impl : IWMPClosedCaptionImpl {
    fun get_SAMILangCount(plCount: COpaquePointer?): Int
    fun getSAMILangName(nIndex: Int, pbstrName: COpaquePointer?): Int
    fun getSAMILangID(nIndex: Int, plLangID: COpaquePointer?): Int
    fun get_SAMIStyleCount(plCount: COpaquePointer?): Int
    fun getSAMIStyleName(nIndex: Int, pbstrName: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x350ba78bu, 0x6bc8u, 0x4113u, 0xa5f5312056934eb6uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x350ba78bu, 0x6bc8u, 0x4113u, 0xa5f5312056934eb6uL), guidOf(0x4f2df574u, 0xc588u, 0x11d3u, 0x9ed000c04fb6e937uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPClosedCaption2Impl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IWMPClosedCaption2Impl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IWMPClosedCaption2Impl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IWMPClosedCaption2Impl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPClosedCaption2Impl).get_SAMIStyle(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPClosedCaption2Impl).put_SAMIStyle(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPClosedCaption2Impl).get_SAMILang(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPClosedCaption2Impl).put_SAMILang(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPClosedCaption2Impl).get_SAMIFileName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPClosedCaption2Impl).put_SAMIFileName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPClosedCaption2Impl).get_captioningId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPClosedCaption2Impl).put_captioningId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPClosedCaption2Impl).get_SAMILangCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IWMPClosedCaption2Impl).getSAMILangName(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IWMPClosedCaption2Impl).getSAMILangID(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPClosedCaption2Impl).get_SAMIStyleCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IWMPClosedCaption2Impl).getSAMIStyleName(a0, a1) } },
            ))
        }
    }
}

private fun abiIWMPContentContainer_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPContentContainer_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPContentContainer_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPContentContainer_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPContentContainer_7(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIWMPContentContainer_8(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

open class IWMPContentContainer(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetID(pContentID: CPointer<*>?): Int = checkHresult(abiIWMPContentContainer_3(ptr, pContentID))
    fun GetID(pContentID: CValuesRef<*>?): Int = memScoped { GetID(pContentID?.getPointer(this)) }
    fun GetPrice(pbstrPrice: CPointer<*>?): Int = checkHresult(abiIWMPContentContainer_4(ptr, pbstrPrice))
    fun GetPrice(pbstrPrice: CValuesRef<*>?): Int = memScoped { GetPrice(pbstrPrice?.getPointer(this)) }
    fun GetType(pbstrType: CPointer<*>?): Int = checkHresult(abiIWMPContentContainer_5(ptr, pbstrType))
    fun GetType(pbstrType: CValuesRef<*>?): Int = memScoped { GetType(pbstrType?.getPointer(this)) }
    fun GetContentCount(pcContent: CPointer<*>?): Int = checkHresult(abiIWMPContentContainer_6(ptr, pcContent))
    fun GetContentCount(pcContent: CValuesRef<*>?): Int = memScoped { GetContentCount(pcContent?.getPointer(this)) }
    fun GetContentPrice(idxContent: UInt, pbstrPrice: CPointer<*>?): Int = checkHresult(abiIWMPContentContainer_7(ptr, idxContent, pbstrPrice))
    fun GetContentPrice(idxContent: UInt, pbstrPrice: CValuesRef<*>?): Int = memScoped { GetContentPrice(idxContent, pbstrPrice?.getPointer(this)) }
    fun GetContentID(idxContent: UInt, pContentID: CPointer<*>?): Int = checkHresult(abiIWMPContentContainer_8(ptr, idxContent, pContentID))
    fun GetContentID(idxContent: UInt, pContentID: CValuesRef<*>?): Int = memScoped { GetContentID(idxContent, pContentID?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xad7f4d9cu, 0x1a9fu, 0x4ed2u, 0x9815ecc0b58cb616uL)
    }
}

interface IWMPContentContainerImpl {
    fun GetID(pContentID: COpaquePointer?): Int
    fun GetPrice(pbstrPrice: COpaquePointer?): Int
    fun GetType(pbstrType: COpaquePointer?): Int
    fun GetContentCount(pcContent: COpaquePointer?): Int
    fun GetContentPrice(idxContent: UInt, pbstrPrice: COpaquePointer?): Int
    fun GetContentID(idxContent: UInt, pContentID: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xad7f4d9cu, 0x1a9fu, 0x4ed2u, 0x9815ecc0b58cb616uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xad7f4d9cu, 0x1a9fu, 0x4ed2u, 0x9815ecc0b58cb616uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPContentContainerImpl).GetID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPContentContainerImpl).GetPrice(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPContentContainerImpl).GetType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPContentContainerImpl).GetContentCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IWMPContentContainerImpl).GetContentPrice(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IWMPContentContainerImpl).GetContentID(a0, a1) } },
            ))
        }
    }
}

private fun abiIWMPContentContainerList_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPContentContainerList_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPContentContainerList_5(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

open class IWMPContentContainerList(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetTransactionType(pwmptt: CPointer<*>?): Int = checkHresult(abiIWMPContentContainerList_3(ptr, pwmptt))
    fun GetTransactionType(pwmptt: CValuesRef<*>?): Int = memScoped { GetTransactionType(pwmptt?.getPointer(this)) }
    fun GetContainerCount(pcContainer: CPointer<*>?): Int = checkHresult(abiIWMPContentContainerList_4(ptr, pcContainer))
    fun GetContainerCount(pcContainer: CValuesRef<*>?): Int = memScoped { GetContainerCount(pcContainer?.getPointer(this)) }
    fun GetContainer(idxContainer: UInt, ppContent: CPointer<*>?): Int = checkHresult(abiIWMPContentContainerList_5(ptr, idxContainer, ppContent))
    fun GetContainer(idxContainer: UInt, ppContent: CValuesRef<*>?): Int = memScoped { GetContainer(idxContainer, ppContent?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa9937f78u, 0x802u, 0x4af8u, 0x8b8de3f045bc8ab5uL)
    }
}

interface IWMPContentContainerListImpl {
    fun GetTransactionType(pwmptt: COpaquePointer?): Int
    fun GetContainerCount(pcContainer: COpaquePointer?): Int
    fun GetContainer(idxContainer: UInt, ppContent: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa9937f78u, 0x802u, 0x4af8u, 0x8b8de3f045bc8ab5uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa9937f78u, 0x802u, 0x4af8u, 0x8b8de3f045bc8ab5uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPContentContainerListImpl).GetTransactionType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPContentContainerListImpl).GetContainerCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IWMPContentContainerListImpl).GetContainer(a0, a1) } },
            ))
        }
    }
}

private fun abiIWMPContentPartner_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPContentPartner_4(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIWMPContentPartner_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIWMPContentPartner_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWMPContentPartner_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: UInt, a4: CPointer<*>?, a5: CPointer<*>?, a6: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), a3.toInt(), address(a4), address(a5), address(a6))

private fun abiIWMPContentPartner_8(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: UInt, a5: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long, Long, Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), address(a3), a4.toInt(), address(a5))

private fun abiIWMPContentPartner_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIWMPContentPartner_10(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIWMPContentPartner_11(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

private fun abiIWMPContentPartner_12(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIWMPContentPartner_13(self: COpaquePointer?, a0: Int, a1: UInt, a2: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1.toInt(), address(a2))

private fun abiIWMPContentPartner_14(self: COpaquePointer?, a0: UInt, a1: Short, a2: CPointer<*>?, a3: Int, a4: UInt, a5: CPointer<*>?, a6: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Int, Int, Long, Int, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2), a3, a4.toInt(), address(a5), address(a6))

private fun abiIWMPContentPartner_15(self: COpaquePointer?, a0: UInt, a1: UInt, a2: UInt, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Int, Int, Int, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), a2.toInt(), address(a3), address(a4), address(a5))

private fun abiIWMPContentPartner_16(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?, a6: CPointer<*>?, a7: CPointer<*>?, a8: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Int, Long, Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2), address(a3), address(a4), address(a5), address(a6), address(a7), address(a8))

private fun abiIWMPContentPartner_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPContentPartner_18(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: UInt): Int = method(self, 18).toCPointer<CFunction<(Long, Long, Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), a4.toInt())

private fun abiIWMPContentPartner_19(self: COpaquePointer?, a0: CValue<windows.win32.system.com.BLOB>, a1: CValue<windows.win32.system.com.BLOB>, a2: Short, a3: Short): Int = memScoped { method(self, 19).toCPointer<CFunction<(Long, Long, Long, Int, Int) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.com.BLOB>()), byValue(a1.getPointer(this), sizeOf<windows.win32.system.com.BLOB>()), a2.toInt(), a3.toInt()) }

private fun abiIWMPContentPartner_20(self: COpaquePointer?, a0: CValue<windows.win32.system.com.BLOB>, a1: CValue<windows.win32.system.com.BLOB>): Int = memScoped { method(self, 20).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.com.BLOB>()), byValue(a1.getPointer(this), sizeOf<windows.win32.system.com.BLOB>())) }

private fun abiIWMPContentPartner_21(self: COpaquePointer?): Int = method(self, 21).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWMPContentPartner_22(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWMPContentPartner_23(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt, a3: UInt, a4: CPointer<*>?, a5: UInt): Int = method(self, 23).toCPointer<CFunction<(Long, Long, Int, Int, Int, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt(), a3.toInt(), address(a4), a5.toInt())

private fun abiIWMPContentPartner_24(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIWMPContentPartner_25(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IWMPContentPartner(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetCallback(pCallback: CPointer<*>?): Int = checkHresult(abiIWMPContentPartner_3(ptr, pCallback))
    fun SetCallback(pCallback: CValuesRef<*>?): Int = memScoped { SetCallback(pCallback?.getPointer(this)) }
    fun Notify(type: Int, pContext: CPointer<*>?): Int = checkHresult(abiIWMPContentPartner_4(ptr, type, pContext))
    fun Notify(type: Int, pContext: CValuesRef<*>?): Int = memScoped { Notify(type, pContext?.getPointer(this)) }
    fun GetItemInfo(bstrInfoName: CPointer<*>?, pContext: CPointer<*>?, pData: CPointer<*>?): Int = checkHresult(abiIWMPContentPartner_5(ptr, bstrInfoName, pContext, pData))
    fun GetItemInfo(bstrInfoName: CValuesRef<*>?, pContext: CValuesRef<*>?, pData: CValuesRef<*>?): Int = memScoped { GetItemInfo(bstrInfoName?.getPointer(this), pContext?.getPointer(this), pData?.getPointer(this)) }
    fun GetContentPartnerInfo(bstrInfoName: CPointer<*>?, pData: CPointer<*>?): Int = checkHresult(abiIWMPContentPartner_6(ptr, bstrInfoName, pData))
    fun GetContentPartnerInfo(bstrInfoName: CValuesRef<*>?, pData: CValuesRef<*>?): Int = memScoped { GetContentPartnerInfo(bstrInfoName?.getPointer(this), pData?.getPointer(this)) }
    fun GetCommands(location: CPointer<*>?, pLocationContext: CPointer<*>?, itemLocation: CPointer<*>?, cItemIDs: UInt, prgItemIDs: CPointer<*>?, pcItemIDs: CPointer<*>?, pprgItems: CPointer<*>?): Int = checkHresult(abiIWMPContentPartner_7(ptr, location, pLocationContext, itemLocation, cItemIDs, prgItemIDs, pcItemIDs, pprgItems))
    fun GetCommands(location: CValuesRef<*>?, pLocationContext: CValuesRef<*>?, itemLocation: CValuesRef<*>?, cItemIDs: UInt, prgItemIDs: CValuesRef<*>?, pcItemIDs: CValuesRef<*>?, pprgItems: CValuesRef<*>?): Int = memScoped { GetCommands(location?.getPointer(this), pLocationContext?.getPointer(this), itemLocation?.getPointer(this), cItemIDs, prgItemIDs?.getPointer(this), pcItemIDs?.getPointer(this), pprgItems?.getPointer(this)) }
    fun InvokeCommand(dwCommandID: UInt, location: CPointer<*>?, pLocationContext: CPointer<*>?, itemLocation: CPointer<*>?, cItemIDs: UInt, rgItemIDs: CPointer<*>?): Int = checkHresult(abiIWMPContentPartner_8(ptr, dwCommandID, location, pLocationContext, itemLocation, cItemIDs, rgItemIDs))
    fun InvokeCommand(dwCommandID: UInt, location: CValuesRef<*>?, pLocationContext: CValuesRef<*>?, itemLocation: CValuesRef<*>?, cItemIDs: UInt, rgItemIDs: CValuesRef<*>?): Int = memScoped { InvokeCommand(dwCommandID, location?.getPointer(this), pLocationContext?.getPointer(this), itemLocation?.getPointer(this), cItemIDs, rgItemIDs?.getPointer(this)) }
    fun CanBuySilent(pInfo: CPointer<*>?, pbstrTotalPrice: CPointer<*>?, pSilentOK: CPointer<*>?): Int = checkHresult(abiIWMPContentPartner_9(ptr, pInfo, pbstrTotalPrice, pSilentOK))
    fun CanBuySilent(pInfo: CValuesRef<*>?, pbstrTotalPrice: CValuesRef<*>?, pSilentOK: CValuesRef<*>?): Int = memScoped { CanBuySilent(pInfo?.getPointer(this), pbstrTotalPrice?.getPointer(this), pSilentOK?.getPointer(this)) }
    fun Buy(pInfo: CPointer<*>?, cookie: UInt): Int = checkHresult(abiIWMPContentPartner_10(ptr, pInfo, cookie))
    fun Buy(pInfo: CValuesRef<*>?, cookie: UInt): Int = memScoped { Buy(pInfo?.getPointer(this), cookie) }
    fun GetStreamingURL(st: Int, pStreamContext: CPointer<*>?, pbstrURL: CPointer<*>?): Int = checkHresult(abiIWMPContentPartner_11(ptr, st, pStreamContext, pbstrURL))
    fun GetStreamingURL(st: Int, pStreamContext: CValuesRef<*>?, pbstrURL: CValuesRef<*>?): Int = memScoped { GetStreamingURL(st, pStreamContext?.getPointer(this), pbstrURL?.getPointer(this)) }
    fun Download(pInfo: CPointer<*>?, cookie: UInt): Int = checkHresult(abiIWMPContentPartner_12(ptr, pInfo, cookie))
    fun Download(pInfo: CValuesRef<*>?, cookie: UInt): Int = memScoped { Download(pInfo?.getPointer(this), cookie) }
    fun DownloadTrackComplete(hrResult: Int, contentID: UInt, downloadTrackParam: CPointer<*>?): Int = checkHresult(abiIWMPContentPartner_13(ptr, hrResult, contentID, downloadTrackParam))
    fun DownloadTrackComplete(hrResult: Int, contentID: UInt, downloadTrackParam: CValuesRef<*>?): Int = memScoped { DownloadTrackComplete(hrResult, contentID, downloadTrackParam?.getPointer(this)) }
    fun RefreshLicense(dwCookie: UInt, fLocal: Short, bstrURL: CPointer<*>?, type: Int, contentID: UInt, bstrRefreshReason: CPointer<*>?, pReasonContext: CPointer<*>?): Int = checkHresult(abiIWMPContentPartner_14(ptr, dwCookie, fLocal, bstrURL, type, contentID, bstrRefreshReason, pReasonContext))
    fun RefreshLicense(dwCookie: UInt, fLocal: Short, bstrURL: CValuesRef<*>?, type: Int, contentID: UInt, bstrRefreshReason: CValuesRef<*>?, pReasonContext: CValuesRef<*>?): Int = memScoped { RefreshLicense(dwCookie, fLocal, bstrURL?.getPointer(this), type, contentID, bstrRefreshReason?.getPointer(this), pReasonContext?.getPointer(this)) }
    fun GetCatalogURL(dwCatalogVersion: UInt, dwCatalogSchemaVersion: UInt, catalogLCID: UInt, pdwNewCatalogVersion: CPointer<*>?, pbstrCatalogURL: CPointer<*>?, pExpirationDate: CPointer<*>?): Int = checkHresult(abiIWMPContentPartner_15(ptr, dwCatalogVersion, dwCatalogSchemaVersion, catalogLCID, pdwNewCatalogVersion, pbstrCatalogURL, pExpirationDate))
    fun GetCatalogURL(dwCatalogVersion: UInt, dwCatalogSchemaVersion: UInt, catalogLCID: UInt, pdwNewCatalogVersion: CValuesRef<*>?, pbstrCatalogURL: CValuesRef<*>?, pExpirationDate: CValuesRef<*>?): Int = memScoped { GetCatalogURL(dwCatalogVersion, dwCatalogSchemaVersion, catalogLCID, pdwNewCatalogVersion?.getPointer(this), pbstrCatalogURL?.getPointer(this), pExpirationDate?.getPointer(this)) }
    fun GetTemplate(task: Int, location: CPointer<*>?, pContext: CPointer<*>?, clickLocation: CPointer<*>?, pClickContext: CPointer<*>?, bstrFilter: CPointer<*>?, bstrViewParams: CPointer<*>?, pbstrTemplateURL: CPointer<*>?, pTemplateSize: CPointer<*>?): Int = checkHresult(abiIWMPContentPartner_16(ptr, task, location, pContext, clickLocation, pClickContext, bstrFilter, bstrViewParams, pbstrTemplateURL, pTemplateSize))
    fun GetTemplate(task: Int, location: CValuesRef<*>?, pContext: CValuesRef<*>?, clickLocation: CValuesRef<*>?, pClickContext: CValuesRef<*>?, bstrFilter: CValuesRef<*>?, bstrViewParams: CValuesRef<*>?, pbstrTemplateURL: CValuesRef<*>?, pTemplateSize: CValuesRef<*>?): Int = memScoped { GetTemplate(task, location?.getPointer(this), pContext?.getPointer(this), clickLocation?.getPointer(this), pClickContext?.getPointer(this), bstrFilter?.getPointer(this), bstrViewParams?.getPointer(this), pbstrTemplateURL?.getPointer(this), pTemplateSize?.getPointer(this)) }
    fun UpdateDevice(bstrDeviceName: CPointer<*>?): Int = checkHresult(abiIWMPContentPartner_17(ptr, bstrDeviceName))
    fun UpdateDevice(bstrDeviceName: CValuesRef<*>?): Int = memScoped { UpdateDevice(bstrDeviceName?.getPointer(this)) }
    fun GetListContents(location: CPointer<*>?, pContext: CPointer<*>?, bstrListType: CPointer<*>?, bstrParams: CPointer<*>?, dwListCookie: UInt): Int = checkHresult(abiIWMPContentPartner_18(ptr, location, pContext, bstrListType, bstrParams, dwListCookie))
    fun GetListContents(location: CValuesRef<*>?, pContext: CValuesRef<*>?, bstrListType: CValuesRef<*>?, bstrParams: CValuesRef<*>?, dwListCookie: UInt): Int = memScoped { GetListContents(location?.getPointer(this), pContext?.getPointer(this), bstrListType?.getPointer(this), bstrParams?.getPointer(this), dwListCookie) }
    fun Login(userInfo: CValue<windows.win32.system.com.BLOB>, pwdInfo: CValue<windows.win32.system.com.BLOB>, fUsedCachedCreds: Short, fOkToCache: Short): Int = checkHresult(abiIWMPContentPartner_19(ptr, userInfo, pwdInfo, fUsedCachedCreds, fOkToCache))
    fun Authenticate(userInfo: CValue<windows.win32.system.com.BLOB>, pwdInfo: CValue<windows.win32.system.com.BLOB>): Int = checkHresult(abiIWMPContentPartner_20(ptr, userInfo, pwdInfo))
    fun Logout(): Int = checkHresult(abiIWMPContentPartner_21(ptr))
    fun SendMessage(bstrMsg: CPointer<*>?, bstrParam: CPointer<*>?): Int = checkHresult(abiIWMPContentPartner_22(ptr, bstrMsg, bstrParam))
    fun SendMessage(bstrMsg: CValuesRef<*>?, bstrParam: CValuesRef<*>?): Int = memScoped { SendMessage(bstrMsg?.getPointer(this), bstrParam?.getPointer(this)) }
    fun StationEvent(bstrStationEventType: CPointer<*>?, StationId: UInt, PlaylistIndex: UInt, TrackID: UInt, TrackData: CPointer<*>?, dwSecondsPlayed: UInt): Int = checkHresult(abiIWMPContentPartner_23(ptr, bstrStationEventType, StationId, PlaylistIndex, TrackID, TrackData, dwSecondsPlayed))
    fun StationEvent(bstrStationEventType: CValuesRef<*>?, StationId: UInt, PlaylistIndex: UInt, TrackID: UInt, TrackData: CValuesRef<*>?, dwSecondsPlayed: UInt): Int = memScoped { StationEvent(bstrStationEventType?.getPointer(this), StationId, PlaylistIndex, TrackID, TrackData?.getPointer(this), dwSecondsPlayed) }
    fun CompareContainerListPrices(pListBase: CPointer<*>?, pListCompare: CPointer<*>?, pResult: CPointer<*>?): Int = checkHresult(abiIWMPContentPartner_24(ptr, pListBase, pListCompare, pResult))
    fun CompareContainerListPrices(pListBase: CValuesRef<*>?, pListCompare: CValuesRef<*>?, pResult: CValuesRef<*>?): Int = memScoped { CompareContainerListPrices(pListBase?.getPointer(this), pListCompare?.getPointer(this), pResult?.getPointer(this)) }
    fun VerifyPermission(bstrPermission: CPointer<*>?, pContext: CPointer<*>?): Int = checkHresult(abiIWMPContentPartner_25(ptr, bstrPermission, pContext))
    fun VerifyPermission(bstrPermission: CValuesRef<*>?, pContext: CValuesRef<*>?): Int = memScoped { VerifyPermission(bstrPermission?.getPointer(this), pContext?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x55455073u, 0x41b5u, 0x4e75u, 0x87b8f13bdb291d08uL)
    }
}

interface IWMPContentPartnerImpl {
    fun SetCallback(pCallback: COpaquePointer?): Int
    fun Notify(type: Int, pContext: COpaquePointer?): Int
    fun GetItemInfo(bstrInfoName: COpaquePointer?, pContext: COpaquePointer?, pData: COpaquePointer?): Int
    fun GetContentPartnerInfo(bstrInfoName: COpaquePointer?, pData: COpaquePointer?): Int
    fun GetCommands(location: COpaquePointer?, pLocationContext: COpaquePointer?, itemLocation: COpaquePointer?, cItemIDs: UInt, prgItemIDs: COpaquePointer?, pcItemIDs: COpaquePointer?, pprgItems: COpaquePointer?): Int
    fun InvokeCommand(dwCommandID: UInt, location: COpaquePointer?, pLocationContext: COpaquePointer?, itemLocation: COpaquePointer?, cItemIDs: UInt, rgItemIDs: COpaquePointer?): Int
    fun CanBuySilent(pInfo: COpaquePointer?, pbstrTotalPrice: COpaquePointer?, pSilentOK: COpaquePointer?): Int
    fun Buy(pInfo: COpaquePointer?, cookie: UInt): Int
    fun GetStreamingURL(st: Int, pStreamContext: COpaquePointer?, pbstrURL: COpaquePointer?): Int
    fun Download(pInfo: COpaquePointer?, cookie: UInt): Int
    fun DownloadTrackComplete(hrResult: Int, contentID: UInt, downloadTrackParam: COpaquePointer?): Int
    fun RefreshLicense(dwCookie: UInt, fLocal: Short, bstrURL: COpaquePointer?, type: Int, contentID: UInt, bstrRefreshReason: COpaquePointer?, pReasonContext: COpaquePointer?): Int
    fun GetCatalogURL(dwCatalogVersion: UInt, dwCatalogSchemaVersion: UInt, catalogLCID: UInt, pdwNewCatalogVersion: COpaquePointer?, pbstrCatalogURL: COpaquePointer?, pExpirationDate: COpaquePointer?): Int
    fun GetTemplate(task: Int, location: COpaquePointer?, pContext: COpaquePointer?, clickLocation: COpaquePointer?, pClickContext: COpaquePointer?, bstrFilter: COpaquePointer?, bstrViewParams: COpaquePointer?, pbstrTemplateURL: COpaquePointer?, pTemplateSize: COpaquePointer?): Int
    fun UpdateDevice(bstrDeviceName: COpaquePointer?): Int
    fun GetListContents(location: COpaquePointer?, pContext: COpaquePointer?, bstrListType: COpaquePointer?, bstrParams: COpaquePointer?, dwListCookie: UInt): Int
    fun Logout(): Int
    fun SendMessage(bstrMsg: COpaquePointer?, bstrParam: COpaquePointer?): Int
    fun StationEvent(bstrStationEventType: COpaquePointer?, StationId: UInt, PlaylistIndex: UInt, TrackID: UInt, TrackData: COpaquePointer?, dwSecondsPlayed: UInt): Int
    fun CompareContainerListPrices(pListBase: COpaquePointer?, pListCompare: COpaquePointer?, pResult: COpaquePointer?): Int
    fun VerifyPermission(bstrPermission: COpaquePointer?, pContext: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x55455073u, 0x41b5u, 0x4e75u, 0x87b8f13bdb291d08uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x55455073u, 0x41b5u, 0x4e75u, 0x87b8f13bdb291d08uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPContentPartnerImpl).SetCallback(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IWMPContentPartnerImpl).Notify(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWMPContentPartnerImpl).GetItemInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMPContentPartnerImpl).GetContentPartnerInfo(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as IWMPContentPartnerImpl).GetCommands(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: UInt, a5: COpaquePointer? -> implemented(self) { (it as IWMPContentPartnerImpl).InvokeCommand(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWMPContentPartnerImpl).CanBuySilent(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IWMPContentPartnerImpl).Buy(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWMPContentPartnerImpl).GetStreamingURL(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IWMPContentPartnerImpl).Download(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IWMPContentPartnerImpl).DownloadTrackComplete(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: Short, a2: COpaquePointer?, a3: Int, a4: UInt, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as IWMPContentPartnerImpl).RefreshLicense(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IWMPContentPartnerImpl).GetCatalogURL(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer?, a8: COpaquePointer? -> implemented(self) { (it as IWMPContentPartnerImpl).GetTemplate(a0, a1, a2, a3, a4, a5, a6, a7, a8) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPContentPartnerImpl).UpdateDevice(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: UInt -> implemented(self) { (it as IWMPContentPartnerImpl).GetListContents(a0, a1, a2, a3, a4) } },
                null,
                null,
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMPContentPartnerImpl).Logout() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMPContentPartnerImpl).SendMessage(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: UInt, a4: COpaquePointer?, a5: UInt -> implemented(self) { (it as IWMPContentPartnerImpl).StationEvent(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWMPContentPartnerImpl).CompareContainerListPrices(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMPContentPartnerImpl).VerifyPermission(a0, a1) } },
            ))
        }
    }
}

private fun abiIWMPContentPartnerCallback_3(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIWMPContentPartnerCallback_4(self: COpaquePointer?, a0: Int, a1: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1.toInt())

private fun abiIWMPContentPartnerCallback_5(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?, a4: Int): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long, Int, Long, Int) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2.toInt(), address(a3), a4)

private fun abiIWMPContentPartnerCallback_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIWMPContentPartnerCallback_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPContentPartnerCallback_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIWMPContentPartnerCallback_9(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2))

private fun abiIWMPContentPartnerCallback_10(self: COpaquePointer?, a0: UInt, a1: Int): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1)

private fun abiIWMPContentPartnerCallback_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIWMPContentPartnerCallback_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWMPContentPartnerCallback_13(self: COpaquePointer?, a0: UInt, a1: UInt, a2: Int): Int = method(self, 13).toCPointer<CFunction<(Long, Int, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), a2)

private fun abiIWMPContentPartnerCallback_14(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIWMPContentPartnerCallback_15(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2)

open class IWMPContentPartnerCallback(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Notify(type: Int, pContext: CPointer<*>?): Int = checkHresult(abiIWMPContentPartnerCallback_3(ptr, type, pContext))
    fun Notify(type: Int, pContext: CValuesRef<*>?): Int = memScoped { Notify(type, pContext?.getPointer(this)) }
    fun BuyComplete(hrResult: Int, dwBuyCookie: UInt): Int = checkHresult(abiIWMPContentPartnerCallback_4(ptr, hrResult, dwBuyCookie))
    fun DownloadTrack(cookie: UInt, bstrTrackURL: CPointer<*>?, dwServiceTrackID: UInt, bstrDownloadParams: CPointer<*>?, hrDownload: Int): Int = checkHresult(abiIWMPContentPartnerCallback_5(ptr, cookie, bstrTrackURL, dwServiceTrackID, bstrDownloadParams, hrDownload))
    fun DownloadTrack(cookie: UInt, bstrTrackURL: CValuesRef<*>?, dwServiceTrackID: UInt, bstrDownloadParams: CValuesRef<*>?, hrDownload: Int): Int = memScoped { DownloadTrack(cookie, bstrTrackURL?.getPointer(this), dwServiceTrackID, bstrDownloadParams?.getPointer(this), hrDownload) }
    fun GetCatalogVersion(pdwVersion: CPointer<*>?, pdwSchemaVersion: CPointer<*>?, plcid: CPointer<*>?): Int = checkHresult(abiIWMPContentPartnerCallback_6(ptr, pdwVersion, pdwSchemaVersion, plcid))
    fun GetCatalogVersion(pdwVersion: CValuesRef<*>?, pdwSchemaVersion: CValuesRef<*>?, plcid: CValuesRef<*>?): Int = memScoped { GetCatalogVersion(pdwVersion?.getPointer(this), pdwSchemaVersion?.getPointer(this), plcid?.getPointer(this)) }
    fun UpdateDeviceComplete(bstrDeviceName: CPointer<*>?): Int = checkHresult(abiIWMPContentPartnerCallback_7(ptr, bstrDeviceName))
    fun UpdateDeviceComplete(bstrDeviceName: CValuesRef<*>?): Int = memScoped { UpdateDeviceComplete(bstrDeviceName?.getPointer(this)) }
    fun ChangeView(bstrType: CPointer<*>?, bstrID: CPointer<*>?, bstrFilter: CPointer<*>?): Int = checkHresult(abiIWMPContentPartnerCallback_8(ptr, bstrType, bstrID, bstrFilter))
    fun ChangeView(bstrType: CValuesRef<*>?, bstrID: CValuesRef<*>?, bstrFilter: CValuesRef<*>?): Int = memScoped { ChangeView(bstrType?.getPointer(this), bstrID?.getPointer(this), bstrFilter?.getPointer(this)) }
    fun AddListContents(dwListCookie: UInt, cItems: UInt, prgItems: CPointer<*>?): Int = checkHresult(abiIWMPContentPartnerCallback_9(ptr, dwListCookie, cItems, prgItems))
    fun AddListContents(dwListCookie: UInt, cItems: UInt, prgItems: CValuesRef<*>?): Int = memScoped { AddListContents(dwListCookie, cItems, prgItems?.getPointer(this)) }
    fun ListContentsComplete(dwListCookie: UInt, hrSuccess: Int): Int = checkHresult(abiIWMPContentPartnerCallback_10(ptr, dwListCookie, hrSuccess))
    fun SendMessageComplete(bstrMsg: CPointer<*>?, bstrParam: CPointer<*>?, bstrResult: CPointer<*>?): Int = checkHresult(abiIWMPContentPartnerCallback_11(ptr, bstrMsg, bstrParam, bstrResult))
    fun SendMessageComplete(bstrMsg: CValuesRef<*>?, bstrParam: CValuesRef<*>?, bstrResult: CValuesRef<*>?): Int = memScoped { SendMessageComplete(bstrMsg?.getPointer(this), bstrParam?.getPointer(this), bstrResult?.getPointer(this)) }
    fun GetContentIDsInLibrary(pcContentIDs: CPointer<*>?, pprgIDs: CPointer<*>?): Int = checkHresult(abiIWMPContentPartnerCallback_12(ptr, pcContentIDs, pprgIDs))
    fun GetContentIDsInLibrary(pcContentIDs: CValuesRef<*>?, pprgIDs: CValuesRef<*>?): Int = memScoped { GetContentIDsInLibrary(pcContentIDs?.getPointer(this), pprgIDs?.getPointer(this)) }
    fun RefreshLicenseComplete(dwCookie: UInt, contentID: UInt, hrRefresh: Int): Int = checkHresult(abiIWMPContentPartnerCallback_13(ptr, dwCookie, contentID, hrRefresh))
    fun ShowPopup(lIndex: Int, bstrParameters: CPointer<*>?): Int = checkHresult(abiIWMPContentPartnerCallback_14(ptr, lIndex, bstrParameters))
    fun ShowPopup(lIndex: Int, bstrParameters: CValuesRef<*>?): Int = memScoped { ShowPopup(lIndex, bstrParameters?.getPointer(this)) }
    fun VerifyPermissionComplete(bstrPermission: CPointer<*>?, pContext: CPointer<*>?, hrPermission: Int): Int = checkHresult(abiIWMPContentPartnerCallback_15(ptr, bstrPermission, pContext, hrPermission))
    fun VerifyPermissionComplete(bstrPermission: CValuesRef<*>?, pContext: CValuesRef<*>?, hrPermission: Int): Int = memScoped { VerifyPermissionComplete(bstrPermission?.getPointer(this), pContext?.getPointer(this), hrPermission) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9e8f7da2u, 0x695u, 0x403cu, 0xb697da10fafaa676uL)
    }
}

interface IWMPContentPartnerCallbackImpl {
    fun Notify(type: Int, pContext: COpaquePointer?): Int
    fun BuyComplete(hrResult: Int, dwBuyCookie: UInt): Int
    fun DownloadTrack(cookie: UInt, bstrTrackURL: COpaquePointer?, dwServiceTrackID: UInt, bstrDownloadParams: COpaquePointer?, hrDownload: Int): Int
    fun GetCatalogVersion(pdwVersion: COpaquePointer?, pdwSchemaVersion: COpaquePointer?, plcid: COpaquePointer?): Int
    fun UpdateDeviceComplete(bstrDeviceName: COpaquePointer?): Int
    fun ChangeView(bstrType: COpaquePointer?, bstrID: COpaquePointer?, bstrFilter: COpaquePointer?): Int
    fun AddListContents(dwListCookie: UInt, cItems: UInt, prgItems: COpaquePointer?): Int
    fun ListContentsComplete(dwListCookie: UInt, hrSuccess: Int): Int
    fun SendMessageComplete(bstrMsg: COpaquePointer?, bstrParam: COpaquePointer?, bstrResult: COpaquePointer?): Int
    fun GetContentIDsInLibrary(pcContentIDs: COpaquePointer?, pprgIDs: COpaquePointer?): Int
    fun RefreshLicenseComplete(dwCookie: UInt, contentID: UInt, hrRefresh: Int): Int
    fun ShowPopup(lIndex: Int, bstrParameters: COpaquePointer?): Int
    fun VerifyPermissionComplete(bstrPermission: COpaquePointer?, pContext: COpaquePointer?, hrPermission: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9e8f7da2u, 0x695u, 0x403cu, 0xb697da10fafaa676uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x9e8f7da2u, 0x695u, 0x403cu, 0xb697da10fafaa676uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IWMPContentPartnerCallbackImpl).Notify(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: UInt -> implemented(self) { (it as IWMPContentPartnerCallbackImpl).BuyComplete(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: Int -> implemented(self) { (it as IWMPContentPartnerCallbackImpl).DownloadTrack(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWMPContentPartnerCallbackImpl).GetCatalogVersion(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPContentPartnerCallbackImpl).UpdateDeviceComplete(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWMPContentPartnerCallbackImpl).ChangeView(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IWMPContentPartnerCallbackImpl).AddListContents(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: Int -> implemented(self) { (it as IWMPContentPartnerCallbackImpl).ListContentsComplete(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWMPContentPartnerCallbackImpl).SendMessageComplete(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMPContentPartnerCallbackImpl).GetContentIDsInLibrary(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: Int -> implemented(self) { (it as IWMPContentPartnerCallbackImpl).RefreshLicenseComplete(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IWMPContentPartnerCallbackImpl).ShowPopup(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int -> implemented(self) { (it as IWMPContentPartnerCallbackImpl).VerifyPermissionComplete(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIWMPControls_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWMPControls_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWMPControls_9(self: COpaquePointer?): Int = method(self, 9).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWMPControls_10(self: COpaquePointer?): Int = method(self, 10).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWMPControls_11(self: COpaquePointer?): Int = method(self, 11).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWMPControls_12(self: COpaquePointer?): Int = method(self, 12).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWMPControls_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPControls_14(self: COpaquePointer?, a0: Double): Int = method(self, 14).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIWMPControls_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPControls_16(self: COpaquePointer?): Int = method(self, 16).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWMPControls_17(self: COpaquePointer?): Int = method(self, 17).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWMPControls_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPControls_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPControls_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPControls_21(self: COpaquePointer?, a0: Int): Int = method(self, 21).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIWMPControls_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IWMPControls(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_isAvailable(bstrItem: CPointer<*>?, pIsAvailable: CPointer<*>?): Int = checkHresult(abiIWMPControls_7(ptr, bstrItem, pIsAvailable))
    fun get_isAvailable(bstrItem: CValuesRef<*>?, pIsAvailable: CValuesRef<*>?): Int = memScoped { get_isAvailable(bstrItem?.getPointer(this), pIsAvailable?.getPointer(this)) }
    fun play(): Int = checkHresult(abiIWMPControls_8(ptr))
    fun stop(): Int = checkHresult(abiIWMPControls_9(ptr))
    fun pause(): Int = checkHresult(abiIWMPControls_10(ptr))
    fun fastForward(): Int = checkHresult(abiIWMPControls_11(ptr))
    fun fastReverse(): Int = checkHresult(abiIWMPControls_12(ptr))
    fun get_currentPosition(pdCurrentPosition: CPointer<*>?): Int = checkHresult(abiIWMPControls_13(ptr, pdCurrentPosition))
    fun get_currentPosition(pdCurrentPosition: CValuesRef<*>?): Int = memScoped { get_currentPosition(pdCurrentPosition?.getPointer(this)) }
    fun put_currentPosition(dCurrentPosition: Double): Int = checkHresult(abiIWMPControls_14(ptr, dCurrentPosition))
    fun get_currentPositionString(pbstrCurrentPosition: CPointer<*>?): Int = checkHresult(abiIWMPControls_15(ptr, pbstrCurrentPosition))
    fun get_currentPositionString(pbstrCurrentPosition: CValuesRef<*>?): Int = memScoped { get_currentPositionString(pbstrCurrentPosition?.getPointer(this)) }
    fun next(): Int = checkHresult(abiIWMPControls_16(ptr))
    fun previous(): Int = checkHresult(abiIWMPControls_17(ptr))
    fun get_currentItem(ppIWMPMedia: CPointer<*>?): Int = checkHresult(abiIWMPControls_18(ptr, ppIWMPMedia))
    fun get_currentItem(ppIWMPMedia: CValuesRef<*>?): Int = memScoped { get_currentItem(ppIWMPMedia?.getPointer(this)) }
    fun put_currentItem(pIWMPMedia: CPointer<*>?): Int = checkHresult(abiIWMPControls_19(ptr, pIWMPMedia))
    fun put_currentItem(pIWMPMedia: CValuesRef<*>?): Int = memScoped { put_currentItem(pIWMPMedia?.getPointer(this)) }
    fun get_currentMarker(plMarker: CPointer<*>?): Int = checkHresult(abiIWMPControls_20(ptr, plMarker))
    fun get_currentMarker(plMarker: CValuesRef<*>?): Int = memScoped { get_currentMarker(plMarker?.getPointer(this)) }
    fun put_currentMarker(lMarker: Int): Int = checkHresult(abiIWMPControls_21(ptr, lMarker))
    fun playItem(pIWMPMedia: CPointer<*>?): Int = checkHresult(abiIWMPControls_22(ptr, pIWMPMedia))
    fun playItem(pIWMPMedia: CValuesRef<*>?): Int = memScoped { playItem(pIWMPMedia?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x74c09e02u, 0xf828u, 0x11d2u, 0xa74b00a0c905f36euL)
    }
}

interface IWMPControlsImpl : windows.win32.system.com.IDispatchImpl {
    fun get_isAvailable(bstrItem: COpaquePointer?, pIsAvailable: COpaquePointer?): Int
    fun play(): Int
    fun stop(): Int
    fun pause(): Int
    fun fastForward(): Int
    fun fastReverse(): Int
    fun get_currentPosition(pdCurrentPosition: COpaquePointer?): Int
    fun put_currentPosition(dCurrentPosition: Double): Int
    fun get_currentPositionString(pbstrCurrentPosition: COpaquePointer?): Int
    fun next(): Int
    fun previous(): Int
    fun get_currentItem(ppIWMPMedia: COpaquePointer?): Int
    fun put_currentItem(pIWMPMedia: COpaquePointer?): Int
    fun get_currentMarker(plMarker: COpaquePointer?): Int
    fun put_currentMarker(lMarker: Int): Int
    fun playItem(pIWMPMedia: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x74c09e02u, 0xf828u, 0x11d2u, 0xa74b00a0c905f36euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x74c09e02u, 0xf828u, 0x11d2u, 0xa74b00a0c905f36euL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPControlsImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IWMPControlsImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IWMPControlsImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IWMPControlsImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMPControlsImpl).get_isAvailable(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMPControlsImpl).play() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMPControlsImpl).stop() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMPControlsImpl).pause() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMPControlsImpl).fastForward() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMPControlsImpl).fastReverse() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPControlsImpl).get_currentPosition(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Double -> implemented(self) { (it as IWMPControlsImpl).put_currentPosition(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPControlsImpl).get_currentPositionString(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMPControlsImpl).next() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMPControlsImpl).previous() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPControlsImpl).get_currentItem(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPControlsImpl).put_currentItem(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPControlsImpl).get_currentMarker(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IWMPControlsImpl).put_currentMarker(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPControlsImpl).playItem(a0) } },
            ))
        }
    }
}

private fun abiIWMPControls2_23(self: COpaquePointer?, a0: Int): Int = method(self, 23).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class IWMPControls2(ptr: COpaquePointer) : IWMPControls(ptr) {
    fun step(lStep: Int): Int = checkHresult(abiIWMPControls2_23(ptr, lStep))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6f030d25u, 0x890u, 0x480fu, 0x97751f7e40ab5b8euL)
    }
}

interface IWMPControls2Impl : IWMPControlsImpl {
    fun step(lStep: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6f030d25u, 0x890u, 0x480fu, 0x97751f7e40ab5b8euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x6f030d25u, 0x890u, 0x480fu, 0x97751f7e40ab5b8euL), guidOf(0x74c09e02u, 0xf828u, 0x11d2u, 0xa74b00a0c905f36euL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPControls2Impl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IWMPControls2Impl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IWMPControls2Impl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IWMPControls2Impl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMPControls2Impl).get_isAvailable(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMPControls2Impl).play() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMPControls2Impl).stop() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMPControls2Impl).pause() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMPControls2Impl).fastForward() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMPControls2Impl).fastReverse() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPControls2Impl).get_currentPosition(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Double -> implemented(self) { (it as IWMPControls2Impl).put_currentPosition(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPControls2Impl).get_currentPositionString(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMPControls2Impl).next() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMPControls2Impl).previous() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPControls2Impl).get_currentItem(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPControls2Impl).put_currentItem(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPControls2Impl).get_currentMarker(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IWMPControls2Impl).put_currentMarker(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPControls2Impl).playItem(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IWMPControls2Impl).step(a0) } },
            ))
        }
    }
}

private fun abiIWMPControls3_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPControls3_25(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIWMPControls3_26(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIWMPControls3_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPControls3_28(self: COpaquePointer?, a0: Int): Int = method(self, 28).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIWMPControls3_29(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPControls3_30(self: COpaquePointer?, a0: Int): Int = method(self, 30).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIWMPControls3_31(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIWMPControls3_32(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 32).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPControls3_33(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 33).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IWMPControls3(ptr: COpaquePointer) : IWMPControls2(ptr) {
    fun get_audioLanguageCount(plCount: CPointer<*>?): Int = checkHresult(abiIWMPControls3_24(ptr, plCount))
    fun get_audioLanguageCount(plCount: CValuesRef<*>?): Int = memScoped { get_audioLanguageCount(plCount?.getPointer(this)) }
    fun getAudioLanguageID(lIndex: Int, plLangID: CPointer<*>?): Int = checkHresult(abiIWMPControls3_25(ptr, lIndex, plLangID))
    fun getAudioLanguageID(lIndex: Int, plLangID: CValuesRef<*>?): Int = memScoped { getAudioLanguageID(lIndex, plLangID?.getPointer(this)) }
    fun getAudioLanguageDescription(lIndex: Int, pbstrLangDesc: CPointer<*>?): Int = checkHresult(abiIWMPControls3_26(ptr, lIndex, pbstrLangDesc))
    fun getAudioLanguageDescription(lIndex: Int, pbstrLangDesc: CValuesRef<*>?): Int = memScoped { getAudioLanguageDescription(lIndex, pbstrLangDesc?.getPointer(this)) }
    fun get_currentAudioLanguage(plLangID: CPointer<*>?): Int = checkHresult(abiIWMPControls3_27(ptr, plLangID))
    fun get_currentAudioLanguage(plLangID: CValuesRef<*>?): Int = memScoped { get_currentAudioLanguage(plLangID?.getPointer(this)) }
    fun put_currentAudioLanguage(lLangID: Int): Int = checkHresult(abiIWMPControls3_28(ptr, lLangID))
    fun get_currentAudioLanguageIndex(plIndex: CPointer<*>?): Int = checkHresult(abiIWMPControls3_29(ptr, plIndex))
    fun get_currentAudioLanguageIndex(plIndex: CValuesRef<*>?): Int = memScoped { get_currentAudioLanguageIndex(plIndex?.getPointer(this)) }
    fun put_currentAudioLanguageIndex(lIndex: Int): Int = checkHresult(abiIWMPControls3_30(ptr, lIndex))
    fun getLanguageName(lLangID: Int, pbstrLangName: CPointer<*>?): Int = checkHresult(abiIWMPControls3_31(ptr, lLangID, pbstrLangName))
    fun getLanguageName(lLangID: Int, pbstrLangName: CValuesRef<*>?): Int = memScoped { getLanguageName(lLangID, pbstrLangName?.getPointer(this)) }
    fun get_currentPositionTimecode(bstrTimecode: CPointer<*>?): Int = checkHresult(abiIWMPControls3_32(ptr, bstrTimecode))
    fun get_currentPositionTimecode(bstrTimecode: CValuesRef<*>?): Int = memScoped { get_currentPositionTimecode(bstrTimecode?.getPointer(this)) }
    fun put_currentPositionTimecode(bstrTimecode: CPointer<*>?): Int = checkHresult(abiIWMPControls3_33(ptr, bstrTimecode))
    fun put_currentPositionTimecode(bstrTimecode: CValuesRef<*>?): Int = memScoped { put_currentPositionTimecode(bstrTimecode?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa1d1110eu, 0xd545u, 0x476au, 0x9a78ac3e4cb1e6bduL)
    }
}

interface IWMPControls3Impl : IWMPControls2Impl {
    fun get_audioLanguageCount(plCount: COpaquePointer?): Int
    fun getAudioLanguageID(lIndex: Int, plLangID: COpaquePointer?): Int
    fun getAudioLanguageDescription(lIndex: Int, pbstrLangDesc: COpaquePointer?): Int
    fun get_currentAudioLanguage(plLangID: COpaquePointer?): Int
    fun put_currentAudioLanguage(lLangID: Int): Int
    fun get_currentAudioLanguageIndex(plIndex: COpaquePointer?): Int
    fun put_currentAudioLanguageIndex(lIndex: Int): Int
    fun getLanguageName(lLangID: Int, pbstrLangName: COpaquePointer?): Int
    fun get_currentPositionTimecode(bstrTimecode: COpaquePointer?): Int
    fun put_currentPositionTimecode(bstrTimecode: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa1d1110eu, 0xd545u, 0x476au, 0x9a78ac3e4cb1e6bduL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa1d1110eu, 0xd545u, 0x476au, 0x9a78ac3e4cb1e6bduL), guidOf(0x6f030d25u, 0x890u, 0x480fu, 0x97751f7e40ab5b8euL), guidOf(0x74c09e02u, 0xf828u, 0x11d2u, 0xa74b00a0c905f36euL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPControls3Impl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IWMPControls3Impl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IWMPControls3Impl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IWMPControls3Impl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMPControls3Impl).get_isAvailable(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMPControls3Impl).play() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMPControls3Impl).stop() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMPControls3Impl).pause() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMPControls3Impl).fastForward() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMPControls3Impl).fastReverse() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPControls3Impl).get_currentPosition(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Double -> implemented(self) { (it as IWMPControls3Impl).put_currentPosition(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPControls3Impl).get_currentPositionString(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMPControls3Impl).next() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMPControls3Impl).previous() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPControls3Impl).get_currentItem(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPControls3Impl).put_currentItem(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPControls3Impl).get_currentMarker(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IWMPControls3Impl).put_currentMarker(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPControls3Impl).playItem(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IWMPControls3Impl).step(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPControls3Impl).get_audioLanguageCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IWMPControls3Impl).getAudioLanguageID(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IWMPControls3Impl).getAudioLanguageDescription(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPControls3Impl).get_currentAudioLanguage(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IWMPControls3Impl).put_currentAudioLanguage(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPControls3Impl).get_currentAudioLanguageIndex(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IWMPControls3Impl).put_currentAudioLanguageIndex(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IWMPControls3Impl).getLanguageName(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPControls3Impl).get_currentPositionTimecode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPControls3Impl).put_currentPositionTimecode(a0) } },
            ))
        }
    }
}

private fun abiIWMPConvert_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIWMPConvert_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IWMPConvert(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun ConvertFile(bstrInputFile: CPointer<*>?, bstrDestinationFolder: CPointer<*>?, pbstrOutputFile: CPointer<*>?): Int = checkHresult(abiIWMPConvert_3(ptr, bstrInputFile, bstrDestinationFolder, pbstrOutputFile))
    fun ConvertFile(bstrInputFile: CValuesRef<*>?, bstrDestinationFolder: CValuesRef<*>?, pbstrOutputFile: CValuesRef<*>?): Int = memScoped { ConvertFile(bstrInputFile?.getPointer(this), bstrDestinationFolder?.getPointer(this), pbstrOutputFile?.getPointer(this)) }
    fun GetErrorURL(pbstrURL: CPointer<*>?): Int = checkHresult(abiIWMPConvert_4(ptr, pbstrURL))
    fun GetErrorURL(pbstrURL: CValuesRef<*>?): Int = memScoped { GetErrorURL(pbstrURL?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd683162fu, 0x57d4u, 0x4108u, 0x83734a9676d1c2e9uL)
    }
}

interface IWMPConvertImpl {
    fun ConvertFile(bstrInputFile: COpaquePointer?, bstrDestinationFolder: COpaquePointer?, pbstrOutputFile: COpaquePointer?): Int
    fun GetErrorURL(pbstrURL: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd683162fu, 0x57d4u, 0x4108u, 0x83734a9676d1c2e9uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd683162fu, 0x57d4u, 0x4108u, 0x83734a9676d1c2e9uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWMPConvertImpl).ConvertFile(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPConvertImpl).GetErrorURL(a0) } },
            ))
        }
    }
}

private fun abiIWMPCore_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWMPCore_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPCore_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPCore_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPCore_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPCore_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPCore_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPCore_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPCore_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPCore_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPCore_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPCore_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPCore_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPCore_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPCore_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPCore_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPCore_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPCore_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPCore_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPCore_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPCore_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IWMPCore(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun close(): Int = checkHresult(abiIWMPCore_7(ptr))
    fun get_URL(pbstrURL: CPointer<*>?): Int = checkHresult(abiIWMPCore_8(ptr, pbstrURL))
    fun get_URL(pbstrURL: CValuesRef<*>?): Int = memScoped { get_URL(pbstrURL?.getPointer(this)) }
    fun put_URL(bstrURL: CPointer<*>?): Int = checkHresult(abiIWMPCore_9(ptr, bstrURL))
    fun put_URL(bstrURL: CValuesRef<*>?): Int = memScoped { put_URL(bstrURL?.getPointer(this)) }
    fun get_openState(pwmpos: CPointer<*>?): Int = checkHresult(abiIWMPCore_10(ptr, pwmpos))
    fun get_openState(pwmpos: CValuesRef<*>?): Int = memScoped { get_openState(pwmpos?.getPointer(this)) }
    fun get_playState(pwmpps: CPointer<*>?): Int = checkHresult(abiIWMPCore_11(ptr, pwmpps))
    fun get_playState(pwmpps: CValuesRef<*>?): Int = memScoped { get_playState(pwmpps?.getPointer(this)) }
    fun get_controls(ppControl: CPointer<*>?): Int = checkHresult(abiIWMPCore_12(ptr, ppControl))
    fun get_controls(ppControl: CValuesRef<*>?): Int = memScoped { get_controls(ppControl?.getPointer(this)) }
    fun get_settings(ppSettings: CPointer<*>?): Int = checkHresult(abiIWMPCore_13(ptr, ppSettings))
    fun get_settings(ppSettings: CValuesRef<*>?): Int = memScoped { get_settings(ppSettings?.getPointer(this)) }
    fun get_currentMedia(ppMedia: CPointer<*>?): Int = checkHresult(abiIWMPCore_14(ptr, ppMedia))
    fun get_currentMedia(ppMedia: CValuesRef<*>?): Int = memScoped { get_currentMedia(ppMedia?.getPointer(this)) }
    fun put_currentMedia(pMedia: CPointer<*>?): Int = checkHresult(abiIWMPCore_15(ptr, pMedia))
    fun put_currentMedia(pMedia: CValuesRef<*>?): Int = memScoped { put_currentMedia(pMedia?.getPointer(this)) }
    fun get_mediaCollection(ppMediaCollection: CPointer<*>?): Int = checkHresult(abiIWMPCore_16(ptr, ppMediaCollection))
    fun get_mediaCollection(ppMediaCollection: CValuesRef<*>?): Int = memScoped { get_mediaCollection(ppMediaCollection?.getPointer(this)) }
    fun get_playlistCollection(ppPlaylistCollection: CPointer<*>?): Int = checkHresult(abiIWMPCore_17(ptr, ppPlaylistCollection))
    fun get_playlistCollection(ppPlaylistCollection: CValuesRef<*>?): Int = memScoped { get_playlistCollection(ppPlaylistCollection?.getPointer(this)) }
    fun get_versionInfo(pbstrVersionInfo: CPointer<*>?): Int = checkHresult(abiIWMPCore_18(ptr, pbstrVersionInfo))
    fun get_versionInfo(pbstrVersionInfo: CValuesRef<*>?): Int = memScoped { get_versionInfo(pbstrVersionInfo?.getPointer(this)) }
    fun launchURL(bstrURL: CPointer<*>?): Int = checkHresult(abiIWMPCore_19(ptr, bstrURL))
    fun launchURL(bstrURL: CValuesRef<*>?): Int = memScoped { launchURL(bstrURL?.getPointer(this)) }
    fun get_network(ppQNI: CPointer<*>?): Int = checkHresult(abiIWMPCore_20(ptr, ppQNI))
    fun get_network(ppQNI: CValuesRef<*>?): Int = memScoped { get_network(ppQNI?.getPointer(this)) }
    fun get_currentPlaylist(ppPL: CPointer<*>?): Int = checkHresult(abiIWMPCore_21(ptr, ppPL))
    fun get_currentPlaylist(ppPL: CValuesRef<*>?): Int = memScoped { get_currentPlaylist(ppPL?.getPointer(this)) }
    fun put_currentPlaylist(pPL: CPointer<*>?): Int = checkHresult(abiIWMPCore_22(ptr, pPL))
    fun put_currentPlaylist(pPL: CValuesRef<*>?): Int = memScoped { put_currentPlaylist(pPL?.getPointer(this)) }
    fun get_cdromCollection(ppCdromCollection: CPointer<*>?): Int = checkHresult(abiIWMPCore_23(ptr, ppCdromCollection))
    fun get_cdromCollection(ppCdromCollection: CValuesRef<*>?): Int = memScoped { get_cdromCollection(ppCdromCollection?.getPointer(this)) }
    fun get_closedCaption(ppClosedCaption: CPointer<*>?): Int = checkHresult(abiIWMPCore_24(ptr, ppClosedCaption))
    fun get_closedCaption(ppClosedCaption: CValuesRef<*>?): Int = memScoped { get_closedCaption(ppClosedCaption?.getPointer(this)) }
    fun get_isOnline(pfOnline: CPointer<*>?): Int = checkHresult(abiIWMPCore_25(ptr, pfOnline))
    fun get_isOnline(pfOnline: CValuesRef<*>?): Int = memScoped { get_isOnline(pfOnline?.getPointer(this)) }
    fun get_error(ppError: CPointer<*>?): Int = checkHresult(abiIWMPCore_26(ptr, ppError))
    fun get_error(ppError: CValuesRef<*>?): Int = memScoped { get_error(ppError?.getPointer(this)) }
    fun get_status(pbstrStatus: CPointer<*>?): Int = checkHresult(abiIWMPCore_27(ptr, pbstrStatus))
    fun get_status(pbstrStatus: CValuesRef<*>?): Int = memScoped { get_status(pbstrStatus?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd84cca99u, 0xcce2u, 0x11d2u, 0x9ecc0000f8085981uL)
    }
}

interface IWMPCoreImpl : windows.win32.system.com.IDispatchImpl {
    fun close(): Int
    fun get_URL(pbstrURL: COpaquePointer?): Int
    fun put_URL(bstrURL: COpaquePointer?): Int
    fun get_openState(pwmpos: COpaquePointer?): Int
    fun get_playState(pwmpps: COpaquePointer?): Int
    fun get_controls(ppControl: COpaquePointer?): Int
    fun get_settings(ppSettings: COpaquePointer?): Int
    fun get_currentMedia(ppMedia: COpaquePointer?): Int
    fun put_currentMedia(pMedia: COpaquePointer?): Int
    fun get_mediaCollection(ppMediaCollection: COpaquePointer?): Int
    fun get_playlistCollection(ppPlaylistCollection: COpaquePointer?): Int
    fun get_versionInfo(pbstrVersionInfo: COpaquePointer?): Int
    fun launchURL(bstrURL: COpaquePointer?): Int
    fun get_network(ppQNI: COpaquePointer?): Int
    fun get_currentPlaylist(ppPL: COpaquePointer?): Int
    fun put_currentPlaylist(pPL: COpaquePointer?): Int
    fun get_cdromCollection(ppCdromCollection: COpaquePointer?): Int
    fun get_closedCaption(ppClosedCaption: COpaquePointer?): Int
    fun get_isOnline(pfOnline: COpaquePointer?): Int
    fun get_error(ppError: COpaquePointer?): Int
    fun get_status(pbstrStatus: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd84cca99u, 0xcce2u, 0x11d2u, 0x9ecc0000f8085981uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd84cca99u, 0xcce2u, 0x11d2u, 0x9ecc0000f8085981uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPCoreImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IWMPCoreImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IWMPCoreImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IWMPCoreImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMPCoreImpl).close() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPCoreImpl).get_URL(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPCoreImpl).put_URL(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPCoreImpl).get_openState(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPCoreImpl).get_playState(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPCoreImpl).get_controls(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPCoreImpl).get_settings(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPCoreImpl).get_currentMedia(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPCoreImpl).put_currentMedia(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPCoreImpl).get_mediaCollection(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPCoreImpl).get_playlistCollection(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPCoreImpl).get_versionInfo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPCoreImpl).launchURL(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPCoreImpl).get_network(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPCoreImpl).get_currentPlaylist(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPCoreImpl).put_currentPlaylist(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPCoreImpl).get_cdromCollection(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPCoreImpl).get_closedCaption(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPCoreImpl).get_isOnline(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPCoreImpl).get_error(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPCoreImpl).get_status(a0) } },
            ))
        }
    }
}

private fun abiIWMPCore2_28(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IWMPCore2(ptr: COpaquePointer) : IWMPCore(ptr) {
    fun get_dvd(ppDVD: CPointer<*>?): Int = checkHresult(abiIWMPCore2_28(ptr, ppDVD))
    fun get_dvd(ppDVD: CValuesRef<*>?): Int = memScoped { get_dvd(ppDVD?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbc17e5b7u, 0x7561u, 0x4c18u, 0xbb9017d485775659uL)
    }
}

interface IWMPCore2Impl : IWMPCoreImpl {
    fun get_dvd(ppDVD: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbc17e5b7u, 0x7561u, 0x4c18u, 0xbb9017d485775659uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xbc17e5b7u, 0x7561u, 0x4c18u, 0xbb9017d485775659uL), guidOf(0xd84cca99u, 0xcce2u, 0x11d2u, 0x9ecc0000f8085981uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPCore2Impl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IWMPCore2Impl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IWMPCore2Impl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IWMPCore2Impl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMPCore2Impl).close() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPCore2Impl).get_URL(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPCore2Impl).put_URL(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPCore2Impl).get_openState(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPCore2Impl).get_playState(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPCore2Impl).get_controls(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPCore2Impl).get_settings(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPCore2Impl).get_currentMedia(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPCore2Impl).put_currentMedia(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPCore2Impl).get_mediaCollection(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPCore2Impl).get_playlistCollection(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPCore2Impl).get_versionInfo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPCore2Impl).launchURL(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPCore2Impl).get_network(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPCore2Impl).get_currentPlaylist(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPCore2Impl).put_currentPlaylist(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPCore2Impl).get_cdromCollection(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPCore2Impl).get_closedCaption(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPCore2Impl).get_isOnline(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPCore2Impl).get_error(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPCore2Impl).get_status(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPCore2Impl).get_dvd(a0) } },
            ))
        }
    }
}

private fun abiIWMPCore3_29(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIWMPCore3_30(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IWMPCore3(ptr: COpaquePointer) : IWMPCore2(ptr) {
    fun newPlaylist(bstrName: CPointer<*>?, bstrURL: CPointer<*>?, ppPlaylist: CPointer<*>?): Int = checkHresult(abiIWMPCore3_29(ptr, bstrName, bstrURL, ppPlaylist))
    fun newPlaylist(bstrName: CValuesRef<*>?, bstrURL: CValuesRef<*>?, ppPlaylist: CValuesRef<*>?): Int = memScoped { newPlaylist(bstrName?.getPointer(this), bstrURL?.getPointer(this), ppPlaylist?.getPointer(this)) }
    fun newMedia(bstrURL: CPointer<*>?, ppMedia: CPointer<*>?): Int = checkHresult(abiIWMPCore3_30(ptr, bstrURL, ppMedia))
    fun newMedia(bstrURL: CValuesRef<*>?, ppMedia: CValuesRef<*>?): Int = memScoped { newMedia(bstrURL?.getPointer(this), ppMedia?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7587c667u, 0x628fu, 0x499fu, 0x88e76a6f4e888464uL)
    }
}

interface IWMPCore3Impl : IWMPCore2Impl {
    fun newPlaylist(bstrName: COpaquePointer?, bstrURL: COpaquePointer?, ppPlaylist: COpaquePointer?): Int
    fun newMedia(bstrURL: COpaquePointer?, ppMedia: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7587c667u, 0x628fu, 0x499fu, 0x88e76a6f4e888464uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x7587c667u, 0x628fu, 0x499fu, 0x88e76a6f4e888464uL), guidOf(0xbc17e5b7u, 0x7561u, 0x4c18u, 0xbb9017d485775659uL), guidOf(0xd84cca99u, 0xcce2u, 0x11d2u, 0x9ecc0000f8085981uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPCore3Impl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IWMPCore3Impl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IWMPCore3Impl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IWMPCore3Impl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMPCore3Impl).close() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPCore3Impl).get_URL(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPCore3Impl).put_URL(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPCore3Impl).get_openState(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPCore3Impl).get_playState(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPCore3Impl).get_controls(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPCore3Impl).get_settings(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPCore3Impl).get_currentMedia(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPCore3Impl).put_currentMedia(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPCore3Impl).get_mediaCollection(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPCore3Impl).get_playlistCollection(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPCore3Impl).get_versionInfo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPCore3Impl).launchURL(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPCore3Impl).get_network(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPCore3Impl).get_currentPlaylist(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPCore3Impl).put_currentPlaylist(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPCore3Impl).get_cdromCollection(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPCore3Impl).get_closedCaption(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPCore3Impl).get_isOnline(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPCore3Impl).get_error(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPCore3Impl).get_status(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPCore3Impl).get_dvd(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWMPCore3Impl).newPlaylist(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMPCore3Impl).newMedia(a0, a1) } },
            ))
        }
    }
}

private fun abiIWMPDVD_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWMPDVD_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPDVD_9(self: COpaquePointer?): Int = method(self, 9).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWMPDVD_10(self: COpaquePointer?): Int = method(self, 10).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWMPDVD_11(self: COpaquePointer?): Int = method(self, 11).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWMPDVD_12(self: COpaquePointer?): Int = method(self, 12).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IWMPDVD(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_isAvailable(bstrItem: CPointer<*>?, pIsAvailable: CPointer<*>?): Int = checkHresult(abiIWMPDVD_7(ptr, bstrItem, pIsAvailable))
    fun get_isAvailable(bstrItem: CValuesRef<*>?, pIsAvailable: CValuesRef<*>?): Int = memScoped { get_isAvailable(bstrItem?.getPointer(this), pIsAvailable?.getPointer(this)) }
    fun get_domain(strDomain: CPointer<*>?): Int = checkHresult(abiIWMPDVD_8(ptr, strDomain))
    fun get_domain(strDomain: CValuesRef<*>?): Int = memScoped { get_domain(strDomain?.getPointer(this)) }
    fun topMenu(): Int = checkHresult(abiIWMPDVD_9(ptr))
    fun titleMenu(): Int = checkHresult(abiIWMPDVD_10(ptr))
    fun back(): Int = checkHresult(abiIWMPDVD_11(ptr))
    fun resume(): Int = checkHresult(abiIWMPDVD_12(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8da61686u, 0x4668u, 0x4a5cu, 0xae5d803193293dbeuL)
    }
}

interface IWMPDVDImpl : windows.win32.system.com.IDispatchImpl {
    fun get_isAvailable(bstrItem: COpaquePointer?, pIsAvailable: COpaquePointer?): Int
    fun get_domain(strDomain: COpaquePointer?): Int
    fun topMenu(): Int
    fun titleMenu(): Int
    fun back(): Int
    fun resume(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8da61686u, 0x4668u, 0x4a5cu, 0xae5d803193293dbeuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x8da61686u, 0x4668u, 0x4a5cu, 0xae5d803193293dbeuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPDVDImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IWMPDVDImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IWMPDVDImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IWMPDVDImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMPDVDImpl).get_isAvailable(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPDVDImpl).get_domain(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMPDVDImpl).topMenu() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMPDVDImpl).titleMenu() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMPDVDImpl).back() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMPDVDImpl).resume() } },
            ))
        }
    }
}

private fun abiIWMPDownloadCollection_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPDownloadCollection_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPDownloadCollection_9(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIWMPDownloadCollection_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIWMPDownloadCollection_11(self: COpaquePointer?, a0: Int): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIWMPDownloadCollection_12(self: COpaquePointer?): Int = method(self, 12).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IWMPDownloadCollection(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_id(plId: CPointer<*>?): Int = checkHresult(abiIWMPDownloadCollection_7(ptr, plId))
    fun get_id(plId: CValuesRef<*>?): Int = memScoped { get_id(plId?.getPointer(this)) }
    fun get_count(plCount: CPointer<*>?): Int = checkHresult(abiIWMPDownloadCollection_8(ptr, plCount))
    fun get_count(plCount: CValuesRef<*>?): Int = memScoped { get_count(plCount?.getPointer(this)) }
    fun item(lItem: Int, ppDownload: CPointer<*>?): Int = checkHresult(abiIWMPDownloadCollection_9(ptr, lItem, ppDownload))
    fun item(lItem: Int, ppDownload: CValuesRef<*>?): Int = memScoped { item(lItem, ppDownload?.getPointer(this)) }
    fun startDownload(bstrSourceURL: CPointer<*>?, bstrType: CPointer<*>?, ppDownload: CPointer<*>?): Int = checkHresult(abiIWMPDownloadCollection_10(ptr, bstrSourceURL, bstrType, ppDownload))
    fun startDownload(bstrSourceURL: CValuesRef<*>?, bstrType: CValuesRef<*>?, ppDownload: CValuesRef<*>?): Int = memScoped { startDownload(bstrSourceURL?.getPointer(this), bstrType?.getPointer(this), ppDownload?.getPointer(this)) }
    fun removeItem(lItem: Int): Int = checkHresult(abiIWMPDownloadCollection_11(ptr, lItem))
    fun Clear(): Int = checkHresult(abiIWMPDownloadCollection_12(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa319c7fu, 0x85f9u, 0x436cu, 0xb88e82fd88000e1cuL)
    }
}

interface IWMPDownloadCollectionImpl : windows.win32.system.com.IDispatchImpl {
    fun get_id(plId: COpaquePointer?): Int
    fun get_count(plCount: COpaquePointer?): Int
    fun item(lItem: Int, ppDownload: COpaquePointer?): Int
    fun startDownload(bstrSourceURL: COpaquePointer?, bstrType: COpaquePointer?, ppDownload: COpaquePointer?): Int
    fun removeItem(lItem: Int): Int
    fun Clear(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa319c7fu, 0x85f9u, 0x436cu, 0xb88e82fd88000e1cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa319c7fu, 0x85f9u, 0x436cu, 0xb88e82fd88000e1cuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPDownloadCollectionImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IWMPDownloadCollectionImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IWMPDownloadCollectionImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IWMPDownloadCollectionImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPDownloadCollectionImpl).get_id(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPDownloadCollectionImpl).get_count(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IWMPDownloadCollectionImpl).item(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWMPDownloadCollectionImpl).startDownload(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IWMPDownloadCollectionImpl).removeItem(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMPDownloadCollectionImpl).Clear() } },
            ))
        }
    }
}

private fun abiIWMPDownloadItem_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPDownloadItem_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPDownloadItem_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPDownloadItem_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPDownloadItem_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPDownloadItem_12(self: COpaquePointer?): Int = method(self, 12).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWMPDownloadItem_13(self: COpaquePointer?): Int = method(self, 13).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWMPDownloadItem_14(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IWMPDownloadItem(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_sourceURL(pbstrURL: CPointer<*>?): Int = checkHresult(abiIWMPDownloadItem_7(ptr, pbstrURL))
    fun get_sourceURL(pbstrURL: CValuesRef<*>?): Int = memScoped { get_sourceURL(pbstrURL?.getPointer(this)) }
    fun get_size(plSize: CPointer<*>?): Int = checkHresult(abiIWMPDownloadItem_8(ptr, plSize))
    fun get_size(plSize: CValuesRef<*>?): Int = memScoped { get_size(plSize?.getPointer(this)) }
    fun get_type(pbstrType: CPointer<*>?): Int = checkHresult(abiIWMPDownloadItem_9(ptr, pbstrType))
    fun get_type(pbstrType: CValuesRef<*>?): Int = memScoped { get_type(pbstrType?.getPointer(this)) }
    fun get_progress(plProgress: CPointer<*>?): Int = checkHresult(abiIWMPDownloadItem_10(ptr, plProgress))
    fun get_progress(plProgress: CValuesRef<*>?): Int = memScoped { get_progress(plProgress?.getPointer(this)) }
    fun get_downloadState(pwmpsdls: CPointer<*>?): Int = checkHresult(abiIWMPDownloadItem_11(ptr, pwmpsdls))
    fun get_downloadState(pwmpsdls: CValuesRef<*>?): Int = memScoped { get_downloadState(pwmpsdls?.getPointer(this)) }
    fun pause(): Int = checkHresult(abiIWMPDownloadItem_12(ptr))
    fun resume(): Int = checkHresult(abiIWMPDownloadItem_13(ptr))
    fun cancel(): Int = checkHresult(abiIWMPDownloadItem_14(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc9470e8eu, 0x3f6bu, 0x46a9u, 0xa0a9452815c34297uL)
    }
}

interface IWMPDownloadItemImpl : windows.win32.system.com.IDispatchImpl {
    fun get_sourceURL(pbstrURL: COpaquePointer?): Int
    fun get_size(plSize: COpaquePointer?): Int
    fun get_type(pbstrType: COpaquePointer?): Int
    fun get_progress(plProgress: COpaquePointer?): Int
    fun get_downloadState(pwmpsdls: COpaquePointer?): Int
    fun pause(): Int
    fun resume(): Int
    fun cancel(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc9470e8eu, 0x3f6bu, 0x46a9u, 0xa0a9452815c34297uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc9470e8eu, 0x3f6bu, 0x46a9u, 0xa0a9452815c34297uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPDownloadItemImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IWMPDownloadItemImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IWMPDownloadItemImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IWMPDownloadItemImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPDownloadItemImpl).get_sourceURL(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPDownloadItemImpl).get_size(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPDownloadItemImpl).get_type(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPDownloadItemImpl).get_progress(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPDownloadItemImpl).get_downloadState(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMPDownloadItemImpl).pause() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMPDownloadItemImpl).resume() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMPDownloadItemImpl).cancel() } },
            ))
        }
    }
}

private fun abiIWMPDownloadItem2_15(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IWMPDownloadItem2(ptr: COpaquePointer) : IWMPDownloadItem(ptr) {
    fun getItemInfo(bstrItemName: CPointer<*>?, pbstrVal: CPointer<*>?): Int = checkHresult(abiIWMPDownloadItem2_15(ptr, bstrItemName, pbstrVal))
    fun getItemInfo(bstrItemName: CValuesRef<*>?, pbstrVal: CValuesRef<*>?): Int = memScoped { getItemInfo(bstrItemName?.getPointer(this), pbstrVal?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9fbb3336u, 0x6da3u, 0x479du, 0xb8ff67d46e20a987uL)
    }
}

interface IWMPDownloadItem2Impl : IWMPDownloadItemImpl {
    fun getItemInfo(bstrItemName: COpaquePointer?, pbstrVal: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9fbb3336u, 0x6da3u, 0x479du, 0xb8ff67d46e20a987uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x9fbb3336u, 0x6da3u, 0x479du, 0xb8ff67d46e20a987uL), guidOf(0xc9470e8eu, 0x3f6bu, 0x46a9u, 0xa0a9452815c34297uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPDownloadItem2Impl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IWMPDownloadItem2Impl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IWMPDownloadItem2Impl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IWMPDownloadItem2Impl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPDownloadItem2Impl).get_sourceURL(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPDownloadItem2Impl).get_size(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPDownloadItem2Impl).get_type(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPDownloadItem2Impl).get_progress(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPDownloadItem2Impl).get_downloadState(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMPDownloadItem2Impl).pause() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMPDownloadItem2Impl).resume() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMPDownloadItem2Impl).cancel() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMPDownloadItem2Impl).getItemInfo(a0, a1) } },
            ))
        }
    }
}

private fun abiIWMPDownloadManager_7(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIWMPDownloadManager_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IWMPDownloadManager(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun getDownloadCollection(lCollectionId: Int, ppCollection: CPointer<*>?): Int = checkHresult(abiIWMPDownloadManager_7(ptr, lCollectionId, ppCollection))
    fun getDownloadCollection(lCollectionId: Int, ppCollection: CValuesRef<*>?): Int = memScoped { getDownloadCollection(lCollectionId, ppCollection?.getPointer(this)) }
    fun createDownloadCollection(ppCollection: CPointer<*>?): Int = checkHresult(abiIWMPDownloadManager_8(ptr, ppCollection))
    fun createDownloadCollection(ppCollection: CValuesRef<*>?): Int = memScoped { createDownloadCollection(ppCollection?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe15e9ad1u, 0x8f20u, 0x4cc4u, 0x9ec71a328ca86a0duL)
    }
}

interface IWMPDownloadManagerImpl : windows.win32.system.com.IDispatchImpl {
    fun getDownloadCollection(lCollectionId: Int, ppCollection: COpaquePointer?): Int
    fun createDownloadCollection(ppCollection: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe15e9ad1u, 0x8f20u, 0x4cc4u, 0x9ec71a328ca86a0duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xe15e9ad1u, 0x8f20u, 0x4cc4u, 0x9ec71a328ca86a0duL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPDownloadManagerImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IWMPDownloadManagerImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IWMPDownloadManagerImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IWMPDownloadManagerImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IWMPDownloadManagerImpl).getDownloadCollection(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPDownloadManagerImpl).createDownloadCollection(a0) } },
            ))
        }
    }
}

private fun abiIWMPEffects_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIWMPEffects_4(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

private fun abiIWMPEffects_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPEffects_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPEffects_7(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIWMPEffects_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPEffects_9(self: COpaquePointer?, a0: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIWMPEffects_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPEffects_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPEffects_12(self: COpaquePointer?, a0: Int): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIWMPEffects_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IWMPEffects(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Render(pLevels: CPointer<*>?, hdc: CPointer<*>?, prc: CPointer<*>?): Int = checkHresult(abiIWMPEffects_3(ptr, pLevels, hdc, prc))
    fun Render(pLevels: CValuesRef<*>?, hdc: CValuesRef<*>?, prc: CValuesRef<*>?): Int = memScoped { Render(pLevels?.getPointer(this), hdc?.getPointer(this), prc?.getPointer(this)) }
    fun MediaInfo(lChannelCount: Int, lSampleRate: Int, bstrTitle: CPointer<*>?): Int = checkHresult(abiIWMPEffects_4(ptr, lChannelCount, lSampleRate, bstrTitle))
    fun MediaInfo(lChannelCount: Int, lSampleRate: Int, bstrTitle: CValuesRef<*>?): Int = memScoped { MediaInfo(lChannelCount, lSampleRate, bstrTitle?.getPointer(this)) }
    fun GetCapabilities(pdwCapabilities: CPointer<*>?): Int = checkHresult(abiIWMPEffects_5(ptr, pdwCapabilities))
    fun GetCapabilities(pdwCapabilities: CValuesRef<*>?): Int = memScoped { GetCapabilities(pdwCapabilities?.getPointer(this)) }
    fun GetTitle(bstrTitle: CPointer<*>?): Int = checkHresult(abiIWMPEffects_6(ptr, bstrTitle))
    fun GetTitle(bstrTitle: CValuesRef<*>?): Int = memScoped { GetTitle(bstrTitle?.getPointer(this)) }
    fun GetPresetTitle(nPreset: Int, bstrPresetTitle: CPointer<*>?): Int = checkHresult(abiIWMPEffects_7(ptr, nPreset, bstrPresetTitle))
    fun GetPresetTitle(nPreset: Int, bstrPresetTitle: CValuesRef<*>?): Int = memScoped { GetPresetTitle(nPreset, bstrPresetTitle?.getPointer(this)) }
    fun GetPresetCount(pnPresetCount: CPointer<*>?): Int = checkHresult(abiIWMPEffects_8(ptr, pnPresetCount))
    fun GetPresetCount(pnPresetCount: CValuesRef<*>?): Int = memScoped { GetPresetCount(pnPresetCount?.getPointer(this)) }
    fun SetCurrentPreset(nPreset: Int): Int = checkHresult(abiIWMPEffects_9(ptr, nPreset))
    fun GetCurrentPreset(pnPreset: CPointer<*>?): Int = checkHresult(abiIWMPEffects_10(ptr, pnPreset))
    fun GetCurrentPreset(pnPreset: CValuesRef<*>?): Int = memScoped { GetCurrentPreset(pnPreset?.getPointer(this)) }
    fun DisplayPropertyPage(hwndOwner: CPointer<*>?): Int = checkHresult(abiIWMPEffects_11(ptr, hwndOwner))
    fun DisplayPropertyPage(hwndOwner: CValuesRef<*>?): Int = memScoped { DisplayPropertyPage(hwndOwner?.getPointer(this)) }
    fun GoFullscreen(fFullScreen: Int): Int = checkHresult(abiIWMPEffects_12(ptr, fFullScreen))
    fun RenderFullScreen(pLevels: CPointer<*>?): Int = checkHresult(abiIWMPEffects_13(ptr, pLevels))
    fun RenderFullScreen(pLevels: CValuesRef<*>?): Int = memScoped { RenderFullScreen(pLevels?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd3984c13u, 0xc3cbu, 0x48e2u, 0x8be55168340b4f35uL)
    }
}

interface IWMPEffectsImpl {
    fun Render(pLevels: COpaquePointer?, hdc: COpaquePointer?, prc: COpaquePointer?): Int
    fun MediaInfo(lChannelCount: Int, lSampleRate: Int, bstrTitle: COpaquePointer?): Int
    fun GetCapabilities(pdwCapabilities: COpaquePointer?): Int
    fun GetTitle(bstrTitle: COpaquePointer?): Int
    fun GetPresetTitle(nPreset: Int, bstrPresetTitle: COpaquePointer?): Int
    fun GetPresetCount(pnPresetCount: COpaquePointer?): Int
    fun SetCurrentPreset(nPreset: Int): Int
    fun GetCurrentPreset(pnPreset: COpaquePointer?): Int
    fun DisplayPropertyPage(hwndOwner: COpaquePointer?): Int
    fun GoFullscreen(fFullScreen: Int): Int
    fun RenderFullScreen(pLevels: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd3984c13u, 0xc3cbu, 0x48e2u, 0x8be55168340b4f35uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd3984c13u, 0xc3cbu, 0x48e2u, 0x8be55168340b4f35uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWMPEffectsImpl).Render(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IWMPEffectsImpl).MediaInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPEffectsImpl).GetCapabilities(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPEffectsImpl).GetTitle(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IWMPEffectsImpl).GetPresetTitle(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPEffectsImpl).GetPresetCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IWMPEffectsImpl).SetCurrentPreset(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPEffectsImpl).GetCurrentPreset(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPEffectsImpl).DisplayPropertyPage(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IWMPEffectsImpl).GoFullscreen(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPEffectsImpl).RenderFullScreen(a0) } },
            ))
        }
    }
}

private fun abiIWMPEffects2_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPEffects2_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPEffects2_16(self: COpaquePointer?): Int = method(self, 16).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWMPEffects2_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPEffects2_18(self: COpaquePointer?, a0: UInt, a1: ULong, a2: Long, a3: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toLong(), a2, address(a3))

private fun abiIWMPEffects2_19(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 19).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

open class IWMPEffects2(ptr: COpaquePointer) : IWMPEffects(ptr) {
    fun SetCore(pPlayer: CPointer<*>?): Int = checkHresult(abiIWMPEffects2_14(ptr, pPlayer))
    fun SetCore(pPlayer: CValuesRef<*>?): Int = memScoped { SetCore(pPlayer?.getPointer(this)) }
    fun Create(hwndParent: CPointer<*>?): Int = checkHresult(abiIWMPEffects2_15(ptr, hwndParent))
    fun Create(hwndParent: CValuesRef<*>?): Int = memScoped { Create(hwndParent?.getPointer(this)) }
    fun Destroy(): Int = checkHresult(abiIWMPEffects2_16(ptr))
    fun NotifyNewMedia(pMedia: CPointer<*>?): Int = checkHresult(abiIWMPEffects2_17(ptr, pMedia))
    fun NotifyNewMedia(pMedia: CValuesRef<*>?): Int = memScoped { NotifyNewMedia(pMedia?.getPointer(this)) }
    fun OnWindowMessage(msg: UInt, WParam: ULong, LParam: Long, plResultParam: CPointer<*>?): Int = checkHresult(abiIWMPEffects2_18(ptr, msg, WParam, LParam, plResultParam))
    fun OnWindowMessage(msg: UInt, WParam: ULong, LParam: Long, plResultParam: CValuesRef<*>?): Int = memScoped { OnWindowMessage(msg, WParam, LParam, plResultParam?.getPointer(this)) }
    fun RenderWindowed(pData: CPointer<*>?, fRequiredRender: Int): Int = checkHresult(abiIWMPEffects2_19(ptr, pData, fRequiredRender))
    fun RenderWindowed(pData: CValuesRef<*>?, fRequiredRender: Int): Int = memScoped { RenderWindowed(pData?.getPointer(this), fRequiredRender) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x695386ecu, 0xaa3cu, 0x4618u, 0xa5e1dd9a8b987632uL)
    }
}

interface IWMPEffects2Impl : IWMPEffectsImpl {
    fun SetCore(pPlayer: COpaquePointer?): Int
    fun Create(hwndParent: COpaquePointer?): Int
    fun Destroy(): Int
    fun NotifyNewMedia(pMedia: COpaquePointer?): Int
    fun OnWindowMessage(msg: UInt, WParam: ULong, LParam: Long, plResultParam: COpaquePointer?): Int
    fun RenderWindowed(pData: COpaquePointer?, fRequiredRender: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x695386ecu, 0xaa3cu, 0x4618u, 0xa5e1dd9a8b987632uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x695386ecu, 0xaa3cu, 0x4618u, 0xa5e1dd9a8b987632uL), guidOf(0xd3984c13u, 0xc3cbu, 0x48e2u, 0x8be55168340b4f35uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWMPEffects2Impl).Render(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IWMPEffects2Impl).MediaInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPEffects2Impl).GetCapabilities(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPEffects2Impl).GetTitle(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IWMPEffects2Impl).GetPresetTitle(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPEffects2Impl).GetPresetCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IWMPEffects2Impl).SetCurrentPreset(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPEffects2Impl).GetCurrentPreset(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPEffects2Impl).DisplayPropertyPage(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IWMPEffects2Impl).GoFullscreen(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPEffects2Impl).RenderFullScreen(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPEffects2Impl).SetCore(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPEffects2Impl).Create(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMPEffects2Impl).Destroy() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPEffects2Impl).NotifyNewMedia(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: ULong, a2: Long, a3: COpaquePointer? -> implemented(self) { (it as IWMPEffects2Impl).OnWindowMessage(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IWMPEffects2Impl).RenderWindowed(a0, a1) } },
            ))
        }
    }
}

private fun abiIWMPError_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWMPError_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPError_9(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIWMPError_10(self: COpaquePointer?): Int = method(self, 10).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IWMPError(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun clearErrorQueue(): Int = checkHresult(abiIWMPError_7(ptr))
    fun get_errorCount(plNumErrors: CPointer<*>?): Int = checkHresult(abiIWMPError_8(ptr, plNumErrors))
    fun get_errorCount(plNumErrors: CValuesRef<*>?): Int = memScoped { get_errorCount(plNumErrors?.getPointer(this)) }
    fun get_item(dwIndex: Int, ppErrorItem: CPointer<*>?): Int = checkHresult(abiIWMPError_9(ptr, dwIndex, ppErrorItem))
    fun get_item(dwIndex: Int, ppErrorItem: CValuesRef<*>?): Int = memScoped { get_item(dwIndex, ppErrorItem?.getPointer(this)) }
    fun webHelp(): Int = checkHresult(abiIWMPError_10(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa12dcf7du, 0x14abu, 0x4c1bu, 0xa8cd63909f06025buL)
    }
}

interface IWMPErrorImpl : windows.win32.system.com.IDispatchImpl {
    fun clearErrorQueue(): Int
    fun get_errorCount(plNumErrors: COpaquePointer?): Int
    fun get_item(dwIndex: Int, ppErrorItem: COpaquePointer?): Int
    fun webHelp(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa12dcf7du, 0x14abu, 0x4c1bu, 0xa8cd63909f06025buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa12dcf7du, 0x14abu, 0x4c1bu, 0xa8cd63909f06025buL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPErrorImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IWMPErrorImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IWMPErrorImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IWMPErrorImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMPErrorImpl).clearErrorQueue() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPErrorImpl).get_errorCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IWMPErrorImpl).get_item(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMPErrorImpl).webHelp() } },
            ))
        }
    }
}

private fun abiIWMPErrorItem_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPErrorItem_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPErrorItem_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPErrorItem_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPErrorItem_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IWMPErrorItem(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_errorCode(phr: CPointer<*>?): Int = checkHresult(abiIWMPErrorItem_7(ptr, phr))
    fun get_errorCode(phr: CValuesRef<*>?): Int = memScoped { get_errorCode(phr?.getPointer(this)) }
    fun get_errorDescription(pbstrDescription: CPointer<*>?): Int = checkHresult(abiIWMPErrorItem_8(ptr, pbstrDescription))
    fun get_errorDescription(pbstrDescription: CValuesRef<*>?): Int = memScoped { get_errorDescription(pbstrDescription?.getPointer(this)) }
    fun get_errorContext(pvarContext: CPointer<*>?): Int = checkHresult(abiIWMPErrorItem_9(ptr, pvarContext))
    fun get_errorContext(pvarContext: CValuesRef<*>?): Int = memScoped { get_errorContext(pvarContext?.getPointer(this)) }
    fun get_remedy(plRemedy: CPointer<*>?): Int = checkHresult(abiIWMPErrorItem_10(ptr, plRemedy))
    fun get_remedy(plRemedy: CValuesRef<*>?): Int = memScoped { get_remedy(plRemedy?.getPointer(this)) }
    fun get_customUrl(pbstrCustomUrl: CPointer<*>?): Int = checkHresult(abiIWMPErrorItem_11(ptr, pbstrCustomUrl))
    fun get_customUrl(pbstrCustomUrl: CValuesRef<*>?): Int = memScoped { get_customUrl(pbstrCustomUrl?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3614c646u, 0x3b3bu, 0x4de7u, 0xa81e930e3f2127b3uL)
    }
}

interface IWMPErrorItemImpl : windows.win32.system.com.IDispatchImpl {
    fun get_errorCode(phr: COpaquePointer?): Int
    fun get_errorDescription(pbstrDescription: COpaquePointer?): Int
    fun get_errorContext(pvarContext: COpaquePointer?): Int
    fun get_remedy(plRemedy: COpaquePointer?): Int
    fun get_customUrl(pbstrCustomUrl: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3614c646u, 0x3b3bu, 0x4de7u, 0xa81e930e3f2127b3uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3614c646u, 0x3b3bu, 0x4de7u, 0xa81e930e3f2127b3uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPErrorItemImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IWMPErrorItemImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IWMPErrorItemImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IWMPErrorItemImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPErrorItemImpl).get_errorCode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPErrorItemImpl).get_errorDescription(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPErrorItemImpl).get_errorContext(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPErrorItemImpl).get_remedy(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPErrorItemImpl).get_customUrl(a0) } },
            ))
        }
    }
}

private fun abiIWMPErrorItem2_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IWMPErrorItem2(ptr: COpaquePointer) : IWMPErrorItem(ptr) {
    fun get_condition(plCondition: CPointer<*>?): Int = checkHresult(abiIWMPErrorItem2_12(ptr, plCondition))
    fun get_condition(plCondition: CValuesRef<*>?): Int = memScoped { get_condition(plCondition?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf75ccec0u, 0xc67cu, 0x475cu, 0x931e8719870bee7duL)
    }
}

interface IWMPErrorItem2Impl : IWMPErrorItemImpl {
    fun get_condition(plCondition: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf75ccec0u, 0xc67cu, 0x475cu, 0x931e8719870bee7duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf75ccec0u, 0xc67cu, 0x475cu, 0x931e8719870bee7duL), guidOf(0x3614c646u, 0x3b3bu, 0x4de7u, 0xa81e930e3f2127b3uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPErrorItem2Impl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IWMPErrorItem2Impl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IWMPErrorItem2Impl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IWMPErrorItem2Impl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPErrorItem2Impl).get_errorCode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPErrorItem2Impl).get_errorDescription(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPErrorItem2Impl).get_errorContext(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPErrorItem2Impl).get_remedy(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPErrorItem2Impl).get_customUrl(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPErrorItem2Impl).get_condition(a0) } },
            ))
        }
    }
}

private fun abiIWMPEvents_3(self: COpaquePointer?, a0: Int): Unit = method(self, 3).toCPointer<CFunction<(Long, Int) -> Unit>>()!!(address(self), a0)

private fun abiIWMPEvents_4(self: COpaquePointer?, a0: Int): Unit = method(self, 4).toCPointer<CFunction<(Long, Int) -> Unit>>()!!(address(self), a0)

private fun abiIWMPEvents_5(self: COpaquePointer?, a0: Int): Unit = method(self, 5).toCPointer<CFunction<(Long, Int) -> Unit>>()!!(address(self), a0)

private fun abiIWMPEvents_6(self: COpaquePointer?): Unit = method(self, 6).toCPointer<CFunction<(Long) -> Unit>>()!!(address(self))

private fun abiIWMPEvents_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Unit = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Unit>>()!!(address(self), address(a0), address(a1))

private fun abiIWMPEvents_8(self: COpaquePointer?): Unit = method(self, 8).toCPointer<CFunction<(Long) -> Unit>>()!!(address(self))

private fun abiIWMPEvents_9(self: COpaquePointer?, a0: Int): Unit = method(self, 9).toCPointer<CFunction<(Long, Int) -> Unit>>()!!(address(self), a0)

private fun abiIWMPEvents_10(self: COpaquePointer?, a0: Short): Unit = method(self, 10).toCPointer<CFunction<(Long, Int) -> Unit>>()!!(address(self), a0.toInt())

private fun abiIWMPEvents_11(self: COpaquePointer?): Unit = method(self, 11).toCPointer<CFunction<(Long) -> Unit>>()!!(address(self))

private fun abiIWMPEvents_12(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?): Unit = method(self, 12).toCPointer<CFunction<(Long, Int, Int, Long) -> Unit>>()!!(address(self), a0, a1, address(a2))

private fun abiIWMPEvents_13(self: COpaquePointer?, a0: Int): Unit = method(self, 13).toCPointer<CFunction<(Long, Int) -> Unit>>()!!(address(self), a0)

private fun abiIWMPEvents_14(self: COpaquePointer?, a0: Double, a1: Double): Unit = method(self, 14).toCPointer<CFunction<(Long, Double, Double) -> Unit>>()!!(address(self), a0, a1)

private fun abiIWMPEvents_15(self: COpaquePointer?, a0: Int): Unit = method(self, 15).toCPointer<CFunction<(Long, Int) -> Unit>>()!!(address(self), a0)

private fun abiIWMPEvents_16(self: COpaquePointer?, a0: Int): Unit = method(self, 16).toCPointer<CFunction<(Long, Int) -> Unit>>()!!(address(self), a0)

private fun abiIWMPEvents_17(self: COpaquePointer?, a0: Int): Unit = method(self, 17).toCPointer<CFunction<(Long, Int) -> Unit>>()!!(address(self), a0)

private fun abiIWMPEvents_18(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Unit = method(self, 18).toCPointer<CFunction<(Long, Long, Int) -> Unit>>()!!(address(self), address(a0), a1)

private fun abiIWMPEvents_19(self: COpaquePointer?, a0: Int): Unit = method(self, 19).toCPointer<CFunction<(Long, Int) -> Unit>>()!!(address(self), a0)

private fun abiIWMPEvents_20(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 20).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

private fun abiIWMPEvents_21(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 21).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

private fun abiIWMPEvents_22(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 22).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

private fun abiIWMPEvents_23(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 23).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

private fun abiIWMPEvents_24(self: COpaquePointer?): Unit = method(self, 24).toCPointer<CFunction<(Long) -> Unit>>()!!(address(self))

private fun abiIWMPEvents_25(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Unit = method(self, 25).toCPointer<CFunction<(Long, Long, Long) -> Unit>>()!!(address(self), address(a0), address(a1))

private fun abiIWMPEvents_26(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Unit = method(self, 26).toCPointer<CFunction<(Long, Long, Long) -> Unit>>()!!(address(self), address(a0), address(a1))

private fun abiIWMPEvents_27(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Unit = method(self, 27).toCPointer<CFunction<(Long, Long, Long, Long) -> Unit>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIWMPEvents_28(self: COpaquePointer?): Unit = method(self, 28).toCPointer<CFunction<(Long) -> Unit>>()!!(address(self))

private fun abiIWMPEvents_29(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 29).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

private fun abiIWMPEvents_30(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 30).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

private fun abiIWMPEvents_31(self: COpaquePointer?, a0: CPointer<*>?, a1: Short): Unit = method(self, 31).toCPointer<CFunction<(Long, Long, Int) -> Unit>>()!!(address(self), address(a0), a1.toInt())

private fun abiIWMPEvents_32(self: COpaquePointer?, a0: CPointer<*>?, a1: Short): Unit = method(self, 32).toCPointer<CFunction<(Long, Long, Int) -> Unit>>()!!(address(self), address(a0), a1.toInt())

private fun abiIWMPEvents_33(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 33).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

private fun abiIWMPEvents_34(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 34).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

private fun abiIWMPEvents_35(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 35).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

private fun abiIWMPEvents_36(self: COpaquePointer?): Unit = method(self, 36).toCPointer<CFunction<(Long) -> Unit>>()!!(address(self))

private fun abiIWMPEvents_37(self: COpaquePointer?): Unit = method(self, 37).toCPointer<CFunction<(Long) -> Unit>>()!!(address(self))

private fun abiIWMPEvents_38(self: COpaquePointer?): Unit = method(self, 38).toCPointer<CFunction<(Long) -> Unit>>()!!(address(self))

private fun abiIWMPEvents_39(self: COpaquePointer?): Unit = method(self, 39).toCPointer<CFunction<(Long) -> Unit>>()!!(address(self))

private fun abiIWMPEvents_40(self: COpaquePointer?, a0: Short, a1: Short, a2: Int, a3: Int): Unit = method(self, 40).toCPointer<CFunction<(Long, Int, Int, Int, Int) -> Unit>>()!!(address(self), a0.toInt(), a1.toInt(), a2, a3)

private fun abiIWMPEvents_41(self: COpaquePointer?, a0: Short, a1: Short, a2: Int, a3: Int): Unit = method(self, 41).toCPointer<CFunction<(Long, Int, Int, Int, Int) -> Unit>>()!!(address(self), a0.toInt(), a1.toInt(), a2, a3)

private fun abiIWMPEvents_42(self: COpaquePointer?, a0: Short, a1: Short): Unit = method(self, 42).toCPointer<CFunction<(Long, Int, Int) -> Unit>>()!!(address(self), a0.toInt(), a1.toInt())

private fun abiIWMPEvents_43(self: COpaquePointer?, a0: Short): Unit = method(self, 43).toCPointer<CFunction<(Long, Int) -> Unit>>()!!(address(self), a0.toInt())

private fun abiIWMPEvents_44(self: COpaquePointer?, a0: Short, a1: Short): Unit = method(self, 44).toCPointer<CFunction<(Long, Int, Int) -> Unit>>()!!(address(self), a0.toInt(), a1.toInt())

private fun abiIWMPEvents_45(self: COpaquePointer?, a0: Short, a1: Short, a2: Int, a3: Int): Unit = method(self, 45).toCPointer<CFunction<(Long, Int, Int, Int, Int) -> Unit>>()!!(address(self), a0.toInt(), a1.toInt(), a2, a3)

private fun abiIWMPEvents_46(self: COpaquePointer?, a0: Short, a1: Short, a2: Int, a3: Int): Unit = method(self, 46).toCPointer<CFunction<(Long, Int, Int, Int, Int) -> Unit>>()!!(address(self), a0.toInt(), a1.toInt(), a2, a3)

private fun abiIWMPEvents_47(self: COpaquePointer?, a0: Short, a1: Short, a2: Int, a3: Int): Unit = method(self, 47).toCPointer<CFunction<(Long, Int, Int, Int, Int) -> Unit>>()!!(address(self), a0.toInt(), a1.toInt(), a2, a3)

open class IWMPEvents(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OpenStateChange(NewState: Int): Unit = abiIWMPEvents_3(ptr, NewState)
    fun PlayStateChange(NewState: Int): Unit = abiIWMPEvents_4(ptr, NewState)
    fun AudioLanguageChange(LangID: Int): Unit = abiIWMPEvents_5(ptr, LangID)
    fun StatusChange(): Unit = abiIWMPEvents_6(ptr)
    fun ScriptCommand(scType: CPointer<*>?, Param: CPointer<*>?): Unit = abiIWMPEvents_7(ptr, scType, Param)
    fun ScriptCommand(scType: CValuesRef<*>?, Param: CValuesRef<*>?): Unit = memScoped { ScriptCommand(scType?.getPointer(this), Param?.getPointer(this)) }
    fun NewStream(): Unit = abiIWMPEvents_8(ptr)
    fun Disconnect(Result: Int): Unit = abiIWMPEvents_9(ptr, Result)
    fun Buffering(Start: Short): Unit = abiIWMPEvents_10(ptr, Start)
    fun Error(): Unit = abiIWMPEvents_11(ptr)
    fun Warning(WarningType: Int, Param: Int, Description: CPointer<*>?): Unit = abiIWMPEvents_12(ptr, WarningType, Param, Description)
    fun Warning(WarningType: Int, Param: Int, Description: CValuesRef<*>?): Unit = memScoped { Warning(WarningType, Param, Description?.getPointer(this)) }
    fun EndOfStream(Result: Int): Unit = abiIWMPEvents_13(ptr, Result)
    fun PositionChange(oldPosition: Double, newPosition: Double): Unit = abiIWMPEvents_14(ptr, oldPosition, newPosition)
    fun MarkerHit(MarkerNum: Int): Unit = abiIWMPEvents_15(ptr, MarkerNum)
    fun DurationUnitChange(NewDurationUnit: Int): Unit = abiIWMPEvents_16(ptr, NewDurationUnit)
    fun CdromMediaChange(CdromNum: Int): Unit = abiIWMPEvents_17(ptr, CdromNum)
    fun PlaylistChange(Playlist: CPointer<*>?, change: Int): Unit = abiIWMPEvents_18(ptr, Playlist, change)
    fun PlaylistChange(Playlist: CValuesRef<*>?, change: Int): Unit = memScoped { PlaylistChange(Playlist?.getPointer(this), change) }
    fun CurrentPlaylistChange(change: Int): Unit = abiIWMPEvents_19(ptr, change)
    fun CurrentPlaylistItemAvailable(bstrItemName: CPointer<*>?): Unit = abiIWMPEvents_20(ptr, bstrItemName)
    fun CurrentPlaylistItemAvailable(bstrItemName: CValuesRef<*>?): Unit = memScoped { CurrentPlaylistItemAvailable(bstrItemName?.getPointer(this)) }
    fun MediaChange(Item: CPointer<*>?): Unit = abiIWMPEvents_21(ptr, Item)
    fun MediaChange(Item: CValuesRef<*>?): Unit = memScoped { MediaChange(Item?.getPointer(this)) }
    fun CurrentMediaItemAvailable(bstrItemName: CPointer<*>?): Unit = abiIWMPEvents_22(ptr, bstrItemName)
    fun CurrentMediaItemAvailable(bstrItemName: CValuesRef<*>?): Unit = memScoped { CurrentMediaItemAvailable(bstrItemName?.getPointer(this)) }
    fun CurrentItemChange(pdispMedia: CPointer<*>?): Unit = abiIWMPEvents_23(ptr, pdispMedia)
    fun CurrentItemChange(pdispMedia: CValuesRef<*>?): Unit = memScoped { CurrentItemChange(pdispMedia?.getPointer(this)) }
    fun MediaCollectionChange(): Unit = abiIWMPEvents_24(ptr)
    fun MediaCollectionAttributeStringAdded(bstrAttribName: CPointer<*>?, bstrAttribVal: CPointer<*>?): Unit = abiIWMPEvents_25(ptr, bstrAttribName, bstrAttribVal)
    fun MediaCollectionAttributeStringAdded(bstrAttribName: CValuesRef<*>?, bstrAttribVal: CValuesRef<*>?): Unit = memScoped { MediaCollectionAttributeStringAdded(bstrAttribName?.getPointer(this), bstrAttribVal?.getPointer(this)) }
    fun MediaCollectionAttributeStringRemoved(bstrAttribName: CPointer<*>?, bstrAttribVal: CPointer<*>?): Unit = abiIWMPEvents_26(ptr, bstrAttribName, bstrAttribVal)
    fun MediaCollectionAttributeStringRemoved(bstrAttribName: CValuesRef<*>?, bstrAttribVal: CValuesRef<*>?): Unit = memScoped { MediaCollectionAttributeStringRemoved(bstrAttribName?.getPointer(this), bstrAttribVal?.getPointer(this)) }
    fun MediaCollectionAttributeStringChanged(bstrAttribName: CPointer<*>?, bstrOldAttribVal: CPointer<*>?, bstrNewAttribVal: CPointer<*>?): Unit = abiIWMPEvents_27(ptr, bstrAttribName, bstrOldAttribVal, bstrNewAttribVal)
    fun MediaCollectionAttributeStringChanged(bstrAttribName: CValuesRef<*>?, bstrOldAttribVal: CValuesRef<*>?, bstrNewAttribVal: CValuesRef<*>?): Unit = memScoped { MediaCollectionAttributeStringChanged(bstrAttribName?.getPointer(this), bstrOldAttribVal?.getPointer(this), bstrNewAttribVal?.getPointer(this)) }
    fun PlaylistCollectionChange(): Unit = abiIWMPEvents_28(ptr)
    fun PlaylistCollectionPlaylistAdded(bstrPlaylistName: CPointer<*>?): Unit = abiIWMPEvents_29(ptr, bstrPlaylistName)
    fun PlaylistCollectionPlaylistAdded(bstrPlaylistName: CValuesRef<*>?): Unit = memScoped { PlaylistCollectionPlaylistAdded(bstrPlaylistName?.getPointer(this)) }
    fun PlaylistCollectionPlaylistRemoved(bstrPlaylistName: CPointer<*>?): Unit = abiIWMPEvents_30(ptr, bstrPlaylistName)
    fun PlaylistCollectionPlaylistRemoved(bstrPlaylistName: CValuesRef<*>?): Unit = memScoped { PlaylistCollectionPlaylistRemoved(bstrPlaylistName?.getPointer(this)) }
    fun PlaylistCollectionPlaylistSetAsDeleted(bstrPlaylistName: CPointer<*>?, varfIsDeleted: Short): Unit = abiIWMPEvents_31(ptr, bstrPlaylistName, varfIsDeleted)
    fun PlaylistCollectionPlaylistSetAsDeleted(bstrPlaylistName: CValuesRef<*>?, varfIsDeleted: Short): Unit = memScoped { PlaylistCollectionPlaylistSetAsDeleted(bstrPlaylistName?.getPointer(this), varfIsDeleted) }
    fun ModeChange(ModeName: CPointer<*>?, NewValue: Short): Unit = abiIWMPEvents_32(ptr, ModeName, NewValue)
    fun ModeChange(ModeName: CValuesRef<*>?, NewValue: Short): Unit = memScoped { ModeChange(ModeName?.getPointer(this), NewValue) }
    fun MediaError(pMediaObject: CPointer<*>?): Unit = abiIWMPEvents_33(ptr, pMediaObject)
    fun MediaError(pMediaObject: CValuesRef<*>?): Unit = memScoped { MediaError(pMediaObject?.getPointer(this)) }
    fun OpenPlaylistSwitch(pItem: CPointer<*>?): Unit = abiIWMPEvents_34(ptr, pItem)
    fun OpenPlaylistSwitch(pItem: CValuesRef<*>?): Unit = memScoped { OpenPlaylistSwitch(pItem?.getPointer(this)) }
    fun DomainChange(strDomain: CPointer<*>?): Unit = abiIWMPEvents_35(ptr, strDomain)
    fun DomainChange(strDomain: CValuesRef<*>?): Unit = memScoped { DomainChange(strDomain?.getPointer(this)) }
    fun SwitchedToPlayerApplication(): Unit = abiIWMPEvents_36(ptr)
    fun SwitchedToControl(): Unit = abiIWMPEvents_37(ptr)
    fun PlayerDockedStateChange(): Unit = abiIWMPEvents_38(ptr)
    fun PlayerReconnect(): Unit = abiIWMPEvents_39(ptr)
    fun Click(nButton: Short, nShiftState: Short, fX: Int, fY: Int): Unit = abiIWMPEvents_40(ptr, nButton, nShiftState, fX, fY)
    fun DoubleClick(nButton: Short, nShiftState: Short, fX: Int, fY: Int): Unit = abiIWMPEvents_41(ptr, nButton, nShiftState, fX, fY)
    fun KeyDown(nKeyCode: Short, nShiftState: Short): Unit = abiIWMPEvents_42(ptr, nKeyCode, nShiftState)
    fun KeyPress(nKeyAscii: Short): Unit = abiIWMPEvents_43(ptr, nKeyAscii)
    fun KeyUp(nKeyCode: Short, nShiftState: Short): Unit = abiIWMPEvents_44(ptr, nKeyCode, nShiftState)
    fun MouseDown(nButton: Short, nShiftState: Short, fX: Int, fY: Int): Unit = abiIWMPEvents_45(ptr, nButton, nShiftState, fX, fY)
    fun MouseMove(nButton: Short, nShiftState: Short, fX: Int, fY: Int): Unit = abiIWMPEvents_46(ptr, nButton, nShiftState, fX, fY)
    fun MouseUp(nButton: Short, nShiftState: Short, fX: Int, fY: Int): Unit = abiIWMPEvents_47(ptr, nButton, nShiftState, fX, fY)

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x19a6627bu, 0xda9eu, 0x47c1u, 0xbb2300b5e668236auL)
    }
}

interface IWMPEventsImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x19a6627bu, 0xda9eu, 0x47c1u, 0xbb2300b5e668236auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x19a6627bu, 0xda9eu, 0x47c1u, 0xbb2300b5e668236auL)), listOf(
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
            ))
        }
    }
}

private fun abiIWMPEvents2_48(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 48).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

private fun abiIWMPEvents2_49(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 49).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

private fun abiIWMPEvents2_50(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Unit = method(self, 50).toCPointer<CFunction<(Long, Long, Int) -> Unit>>()!!(address(self), address(a0), a1)

private fun abiIWMPEvents2_51(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Unit = method(self, 51).toCPointer<CFunction<(Long, Long, Int) -> Unit>>()!!(address(self), address(a0), a1)

private fun abiIWMPEvents2_52(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Unit = method(self, 52).toCPointer<CFunction<(Long, Long, Long) -> Unit>>()!!(address(self), address(a0), address(a1))

private fun abiIWMPEvents2_53(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Unit = method(self, 53).toCPointer<CFunction<(Long, Long, Int) -> Unit>>()!!(address(self), address(a0), a1)

open class IWMPEvents2(ptr: COpaquePointer) : IWMPEvents(ptr) {
    fun DeviceConnect(pDevice: CPointer<*>?): Unit = abiIWMPEvents2_48(ptr, pDevice)
    fun DeviceConnect(pDevice: CValuesRef<*>?): Unit = memScoped { DeviceConnect(pDevice?.getPointer(this)) }
    fun DeviceDisconnect(pDevice: CPointer<*>?): Unit = abiIWMPEvents2_49(ptr, pDevice)
    fun DeviceDisconnect(pDevice: CValuesRef<*>?): Unit = memScoped { DeviceDisconnect(pDevice?.getPointer(this)) }
    fun DeviceStatusChange(pDevice: CPointer<*>?, NewStatus: Int): Unit = abiIWMPEvents2_50(ptr, pDevice, NewStatus)
    fun DeviceStatusChange(pDevice: CValuesRef<*>?, NewStatus: Int): Unit = memScoped { DeviceStatusChange(pDevice?.getPointer(this), NewStatus) }
    fun DeviceSyncStateChange(pDevice: CPointer<*>?, NewState: Int): Unit = abiIWMPEvents2_51(ptr, pDevice, NewState)
    fun DeviceSyncStateChange(pDevice: CValuesRef<*>?, NewState: Int): Unit = memScoped { DeviceSyncStateChange(pDevice?.getPointer(this), NewState) }
    fun DeviceSyncError(pDevice: CPointer<*>?, pMedia: CPointer<*>?): Unit = abiIWMPEvents2_52(ptr, pDevice, pMedia)
    fun DeviceSyncError(pDevice: CValuesRef<*>?, pMedia: CValuesRef<*>?): Unit = memScoped { DeviceSyncError(pDevice?.getPointer(this), pMedia?.getPointer(this)) }
    fun CreatePartnershipComplete(pDevice: CPointer<*>?, hrResult: Int): Unit = abiIWMPEvents2_53(ptr, pDevice, hrResult)
    fun CreatePartnershipComplete(pDevice: CValuesRef<*>?, hrResult: Int): Unit = memScoped { CreatePartnershipComplete(pDevice?.getPointer(this), hrResult) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1e7601fau, 0x47eau, 0x4107u, 0x9ea99004ed9684ffuL)
    }
}

interface IWMPEvents2Impl : IWMPEventsImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1e7601fau, 0x47eau, 0x4107u, 0x9ea99004ed9684ffuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x1e7601fau, 0x47eau, 0x4107u, 0x9ea99004ed9684ffuL), guidOf(0x19a6627bu, 0xda9eu, 0x47c1u, 0xbb2300b5e668236auL)), listOf(
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
            ))
        }
    }
}

private fun abiIWMPEvents3_54(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Unit = method(self, 54).toCPointer<CFunction<(Long, Long, Int) -> Unit>>()!!(address(self), address(a0), a1)

private fun abiIWMPEvents3_55(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Unit = method(self, 55).toCPointer<CFunction<(Long, Long, Long) -> Unit>>()!!(address(self), address(a0), address(a1))

private fun abiIWMPEvents3_56(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Unit = method(self, 56).toCPointer<CFunction<(Long, Long, Int) -> Unit>>()!!(address(self), address(a0), a1)

private fun abiIWMPEvents3_57(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Unit = method(self, 57).toCPointer<CFunction<(Long, Long, Long) -> Unit>>()!!(address(self), address(a0), address(a1))

private fun abiIWMPEvents3_58(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Unit = method(self, 58).toCPointer<CFunction<(Long, Long, Int) -> Unit>>()!!(address(self), address(a0), a1)

private fun abiIWMPEvents3_59(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 59).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

private fun abiIWMPEvents3_60(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 60).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

private fun abiIWMPEvents3_61(self: COpaquePointer?, a0: Int): Unit = method(self, 61).toCPointer<CFunction<(Long, Int) -> Unit>>()!!(address(self), a0)

private fun abiIWMPEvents3_62(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: Int): Unit = method(self, 62).toCPointer<CFunction<(Long, Long, Int, Int) -> Unit>>()!!(address(self), address(a0), a1, a2)

private fun abiIWMPEvents3_63(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 63).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

private fun abiIWMPEvents3_64(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 64).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

open class IWMPEvents3(ptr: COpaquePointer) : IWMPEvents2(ptr) {
    fun CdromRipStateChange(pCdromRip: CPointer<*>?, wmprs: Int): Unit = abiIWMPEvents3_54(ptr, pCdromRip, wmprs)
    fun CdromRipStateChange(pCdromRip: CValuesRef<*>?, wmprs: Int): Unit = memScoped { CdromRipStateChange(pCdromRip?.getPointer(this), wmprs) }
    fun CdromRipMediaError(pCdromRip: CPointer<*>?, pMedia: CPointer<*>?): Unit = abiIWMPEvents3_55(ptr, pCdromRip, pMedia)
    fun CdromRipMediaError(pCdromRip: CValuesRef<*>?, pMedia: CValuesRef<*>?): Unit = memScoped { CdromRipMediaError(pCdromRip?.getPointer(this), pMedia?.getPointer(this)) }
    fun CdromBurnStateChange(pCdromBurn: CPointer<*>?, wmpbs: Int): Unit = abiIWMPEvents3_56(ptr, pCdromBurn, wmpbs)
    fun CdromBurnStateChange(pCdromBurn: CValuesRef<*>?, wmpbs: Int): Unit = memScoped { CdromBurnStateChange(pCdromBurn?.getPointer(this), wmpbs) }
    fun CdromBurnMediaError(pCdromBurn: CPointer<*>?, pMedia: CPointer<*>?): Unit = abiIWMPEvents3_57(ptr, pCdromBurn, pMedia)
    fun CdromBurnMediaError(pCdromBurn: CValuesRef<*>?, pMedia: CValuesRef<*>?): Unit = memScoped { CdromBurnMediaError(pCdromBurn?.getPointer(this), pMedia?.getPointer(this)) }
    fun CdromBurnError(pCdromBurn: CPointer<*>?, hrError: Int): Unit = abiIWMPEvents3_58(ptr, pCdromBurn, hrError)
    fun CdromBurnError(pCdromBurn: CValuesRef<*>?, hrError: Int): Unit = memScoped { CdromBurnError(pCdromBurn?.getPointer(this), hrError) }
    fun LibraryConnect(pLibrary: CPointer<*>?): Unit = abiIWMPEvents3_59(ptr, pLibrary)
    fun LibraryConnect(pLibrary: CValuesRef<*>?): Unit = memScoped { LibraryConnect(pLibrary?.getPointer(this)) }
    fun LibraryDisconnect(pLibrary: CPointer<*>?): Unit = abiIWMPEvents3_60(ptr, pLibrary)
    fun LibraryDisconnect(pLibrary: CValuesRef<*>?): Unit = memScoped { LibraryDisconnect(pLibrary?.getPointer(this)) }
    fun FolderScanStateChange(wmpfss: Int): Unit = abiIWMPEvents3_61(ptr, wmpfss)
    fun StringCollectionChange(pdispStringCollection: CPointer<*>?, change: Int, lCollectionIndex: Int): Unit = abiIWMPEvents3_62(ptr, pdispStringCollection, change, lCollectionIndex)
    fun StringCollectionChange(pdispStringCollection: CValuesRef<*>?, change: Int, lCollectionIndex: Int): Unit = memScoped { StringCollectionChange(pdispStringCollection?.getPointer(this), change, lCollectionIndex) }
    fun MediaCollectionMediaAdded(pdispMedia: CPointer<*>?): Unit = abiIWMPEvents3_63(ptr, pdispMedia)
    fun MediaCollectionMediaAdded(pdispMedia: CValuesRef<*>?): Unit = memScoped { MediaCollectionMediaAdded(pdispMedia?.getPointer(this)) }
    fun MediaCollectionMediaRemoved(pdispMedia: CPointer<*>?): Unit = abiIWMPEvents3_64(ptr, pdispMedia)
    fun MediaCollectionMediaRemoved(pdispMedia: CValuesRef<*>?): Unit = memScoped { MediaCollectionMediaRemoved(pdispMedia?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1f504270u, 0xa66bu, 0x4223u, 0x8e9626a06c63d69fuL)
    }
}

interface IWMPEvents3Impl : IWMPEvents2Impl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1f504270u, 0xa66bu, 0x4223u, 0x8e9626a06c63d69fuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x1f504270u, 0xa66bu, 0x4223u, 0x8e9626a06c63d69fuL), guidOf(0x1e7601fau, 0x47eau, 0x4107u, 0x9ea99004ed9684ffuL), guidOf(0x19a6627bu, 0xda9eu, 0x47c1u, 0xbb2300b5e668236auL)), listOf(
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
            ))
        }
    }
}

private fun abiIWMPEvents4_65(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: Long, a3: Long): Unit = method(self, 65).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Unit>>()!!(address(self), address(a0), a1, a2, a3)

open class IWMPEvents4(ptr: COpaquePointer) : IWMPEvents3(ptr) {
    fun DeviceEstimation(pDevice: CPointer<*>?, hrResult: Int, qwEstimatedUsedSpace: Long, qwEstimatedSpace: Long): Unit = abiIWMPEvents4_65(ptr, pDevice, hrResult, qwEstimatedUsedSpace, qwEstimatedSpace)
    fun DeviceEstimation(pDevice: CValuesRef<*>?, hrResult: Int, qwEstimatedUsedSpace: Long, qwEstimatedSpace: Long): Unit = memScoped { DeviceEstimation(pDevice?.getPointer(this), hrResult, qwEstimatedUsedSpace, qwEstimatedSpace) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x26dabcfau, 0x306bu, 0x404du, 0x9a6f630a8405048duL)
    }
}

interface IWMPEvents4Impl : IWMPEvents3Impl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x26dabcfau, 0x306bu, 0x404du, 0x9a6f630a8405048duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x26dabcfau, 0x306bu, 0x404du, 0x9a6f630a8405048duL), guidOf(0x1f504270u, 0xa66bu, 0x4223u, 0x8e9626a06c63d69fuL), guidOf(0x1e7601fau, 0x47eau, 0x4107u, 0x9ea99004ed9684ffuL), guidOf(0x19a6627bu, 0xda9eu, 0x47c1u, 0xbb2300b5e668236auL)), listOf(
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
            ))
        }
    }
}

private fun abiIWMPFolderMonitorServices_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPFolderMonitorServices_4(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIWMPFolderMonitorServices_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPFolderMonitorServices_6(self: COpaquePointer?, a0: Int): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIWMPFolderMonitorServices_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPFolderMonitorServices_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPFolderMonitorServices_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPFolderMonitorServices_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPFolderMonitorServices_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPFolderMonitorServices_12(self: COpaquePointer?): Int = method(self, 12).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWMPFolderMonitorServices_13(self: COpaquePointer?): Int = method(self, 13).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IWMPFolderMonitorServices(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun get_count(plCount: CPointer<*>?): Int = checkHresult(abiIWMPFolderMonitorServices_3(ptr, plCount))
    fun get_count(plCount: CValuesRef<*>?): Int = memScoped { get_count(plCount?.getPointer(this)) }
    fun item(lIndex: Int, pbstrFolder: CPointer<*>?): Int = checkHresult(abiIWMPFolderMonitorServices_4(ptr, lIndex, pbstrFolder))
    fun item(lIndex: Int, pbstrFolder: CValuesRef<*>?): Int = memScoped { item(lIndex, pbstrFolder?.getPointer(this)) }
    fun add(bstrFolder: CPointer<*>?): Int = checkHresult(abiIWMPFolderMonitorServices_5(ptr, bstrFolder))
    fun add(bstrFolder: CValuesRef<*>?): Int = memScoped { add(bstrFolder?.getPointer(this)) }
    fun remove(lIndex: Int): Int = checkHresult(abiIWMPFolderMonitorServices_6(ptr, lIndex))
    fun get_scanState(pwmpfss: CPointer<*>?): Int = checkHresult(abiIWMPFolderMonitorServices_7(ptr, pwmpfss))
    fun get_scanState(pwmpfss: CValuesRef<*>?): Int = memScoped { get_scanState(pwmpfss?.getPointer(this)) }
    fun get_currentFolder(pbstrFolder: CPointer<*>?): Int = checkHresult(abiIWMPFolderMonitorServices_8(ptr, pbstrFolder))
    fun get_currentFolder(pbstrFolder: CValuesRef<*>?): Int = memScoped { get_currentFolder(pbstrFolder?.getPointer(this)) }
    fun get_scannedFilesCount(plCount: CPointer<*>?): Int = checkHresult(abiIWMPFolderMonitorServices_9(ptr, plCount))
    fun get_scannedFilesCount(plCount: CValuesRef<*>?): Int = memScoped { get_scannedFilesCount(plCount?.getPointer(this)) }
    fun get_addedFilesCount(plCount: CPointer<*>?): Int = checkHresult(abiIWMPFolderMonitorServices_10(ptr, plCount))
    fun get_addedFilesCount(plCount: CValuesRef<*>?): Int = memScoped { get_addedFilesCount(plCount?.getPointer(this)) }
    fun get_updateProgress(plProgress: CPointer<*>?): Int = checkHresult(abiIWMPFolderMonitorServices_11(ptr, plProgress))
    fun get_updateProgress(plProgress: CValuesRef<*>?): Int = memScoped { get_updateProgress(plProgress?.getPointer(this)) }
    fun startScan(): Int = checkHresult(abiIWMPFolderMonitorServices_12(ptr))
    fun stopScan(): Int = checkHresult(abiIWMPFolderMonitorServices_13(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x788c8743u, 0xe57fu, 0x439du, 0xa4685bc77f2e59c6uL)
    }
}

interface IWMPFolderMonitorServicesImpl {
    fun get_count(plCount: COpaquePointer?): Int
    fun item(lIndex: Int, pbstrFolder: COpaquePointer?): Int
    fun add(bstrFolder: COpaquePointer?): Int
    fun remove(lIndex: Int): Int
    fun get_scanState(pwmpfss: COpaquePointer?): Int
    fun get_currentFolder(pbstrFolder: COpaquePointer?): Int
    fun get_scannedFilesCount(plCount: COpaquePointer?): Int
    fun get_addedFilesCount(plCount: COpaquePointer?): Int
    fun get_updateProgress(plProgress: COpaquePointer?): Int
    fun startScan(): Int
    fun stopScan(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x788c8743u, 0xe57fu, 0x439du, 0xa4685bc77f2e59c6uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x788c8743u, 0xe57fu, 0x439du, 0xa4685bc77f2e59c6uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPFolderMonitorServicesImpl).get_count(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IWMPFolderMonitorServicesImpl).item(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPFolderMonitorServicesImpl).add(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IWMPFolderMonitorServicesImpl).remove(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPFolderMonitorServicesImpl).get_scanState(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPFolderMonitorServicesImpl).get_currentFolder(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPFolderMonitorServicesImpl).get_scannedFilesCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPFolderMonitorServicesImpl).get_addedFilesCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPFolderMonitorServicesImpl).get_updateProgress(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMPFolderMonitorServicesImpl).startScan() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMPFolderMonitorServicesImpl).stopScan() } },
            ))
        }
    }
}

private fun abiIWMPGraphCreation_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWMPGraphCreation_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPGraphCreation_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IWMPGraphCreation(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GraphCreationPreRender(pFilterGraph: CPointer<*>?, pReserved: CPointer<*>?): Int = checkHresult(abiIWMPGraphCreation_3(ptr, pFilterGraph, pReserved))
    fun GraphCreationPreRender(pFilterGraph: CValuesRef<*>?, pReserved: CValuesRef<*>?): Int = memScoped { GraphCreationPreRender(pFilterGraph?.getPointer(this), pReserved?.getPointer(this)) }
    fun GraphCreationPostRender(pFilterGraph: CPointer<*>?): Int = checkHresult(abiIWMPGraphCreation_4(ptr, pFilterGraph))
    fun GraphCreationPostRender(pFilterGraph: CValuesRef<*>?): Int = memScoped { GraphCreationPostRender(pFilterGraph?.getPointer(this)) }
    fun GetGraphCreationFlags(pdwFlags: CPointer<*>?): Int = checkHresult(abiIWMPGraphCreation_5(ptr, pdwFlags))
    fun GetGraphCreationFlags(pdwFlags: CValuesRef<*>?): Int = memScoped { GetGraphCreationFlags(pdwFlags?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbfb377e5u, 0xc594u, 0x4369u, 0xa970de896d5ece74uL)
    }
}

interface IWMPGraphCreationImpl {
    fun GraphCreationPreRender(pFilterGraph: COpaquePointer?, pReserved: COpaquePointer?): Int
    fun GraphCreationPostRender(pFilterGraph: COpaquePointer?): Int
    fun GetGraphCreationFlags(pdwFlags: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbfb377e5u, 0xc594u, 0x4369u, 0xa970de896d5ece74uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xbfb377e5u, 0xc594u, 0x4369u, 0xa970de896d5ece74uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMPGraphCreationImpl).GraphCreationPreRender(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPGraphCreationImpl).GraphCreationPostRender(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPGraphCreationImpl).GetGraphCreationFlags(a0) } },
            ))
        }
    }
}

private fun abiIWMPLibrary_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPLibrary_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPLibrary_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPLibrary_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IWMPLibrary(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun get_name(pbstrName: CPointer<*>?): Int = checkHresult(abiIWMPLibrary_3(ptr, pbstrName))
    fun get_name(pbstrName: CValuesRef<*>?): Int = memScoped { get_name(pbstrName?.getPointer(this)) }
    fun get_type(pwmplt: CPointer<*>?): Int = checkHresult(abiIWMPLibrary_4(ptr, pwmplt))
    fun get_type(pwmplt: CValuesRef<*>?): Int = memScoped { get_type(pwmplt?.getPointer(this)) }
    fun get_mediaCollection(ppIWMPMediaCollection: CPointer<*>?): Int = checkHresult(abiIWMPLibrary_5(ptr, ppIWMPMediaCollection))
    fun get_mediaCollection(ppIWMPMediaCollection: CValuesRef<*>?): Int = memScoped { get_mediaCollection(ppIWMPMediaCollection?.getPointer(this)) }
    fun isIdentical(pIWMPLibrary: CPointer<*>?, pvbool: CPointer<*>?): Int = checkHresult(abiIWMPLibrary_6(ptr, pIWMPLibrary, pvbool))
    fun isIdentical(pIWMPLibrary: CValuesRef<*>?, pvbool: CValuesRef<*>?): Int = memScoped { isIdentical(pIWMPLibrary?.getPointer(this), pvbool?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3df47861u, 0x7df1u, 0x4c1fu, 0xa81b4c26f0f7a7c6uL)
    }
}

interface IWMPLibraryImpl {
    fun get_name(pbstrName: COpaquePointer?): Int
    fun get_type(pwmplt: COpaquePointer?): Int
    fun get_mediaCollection(ppIWMPMediaCollection: COpaquePointer?): Int
    fun isIdentical(pIWMPLibrary: COpaquePointer?, pvbool: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3df47861u, 0x7df1u, 0x4c1fu, 0xa81b4c26f0f7a7c6uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3df47861u, 0x7df1u, 0x4c1fu, 0xa81b4c26f0f7a7c6uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPLibraryImpl).get_name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPLibraryImpl).get_type(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPLibraryImpl).get_mediaCollection(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMPLibraryImpl).isIdentical(a0, a1) } },
            ))
        }
    }
}

private fun abiIWMPLibrary2_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IWMPLibrary2(ptr: COpaquePointer) : IWMPLibrary(ptr) {
    fun getItemInfo(bstrItemName: CPointer<*>?, pbstrVal: CPointer<*>?): Int = checkHresult(abiIWMPLibrary2_7(ptr, bstrItemName, pbstrVal))
    fun getItemInfo(bstrItemName: CValuesRef<*>?, pbstrVal: CValuesRef<*>?): Int = memScoped { getItemInfo(bstrItemName?.getPointer(this), pbstrVal?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdd578a4eu, 0x79b1u, 0x426cu, 0xbf8f3add9072500buL)
    }
}

interface IWMPLibrary2Impl : IWMPLibraryImpl {
    fun getItemInfo(bstrItemName: COpaquePointer?, pbstrVal: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdd578a4eu, 0x79b1u, 0x426cu, 0xbf8f3add9072500buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xdd578a4eu, 0x79b1u, 0x426cu, 0xbf8f3add9072500buL), guidOf(0x3df47861u, 0x7df1u, 0x4c1fu, 0xa81b4c26f0f7a7c6uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPLibrary2Impl).get_name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPLibrary2Impl).get_type(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPLibrary2Impl).get_mediaCollection(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMPLibrary2Impl).isIdentical(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMPLibrary2Impl).getItemInfo(a0, a1) } },
            ))
        }
    }
}

private fun abiIWMPLibraryServices_3(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIWMPLibraryServices_4(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

open class IWMPLibraryServices(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun getCountByType(wmplt: Int, plCount: CPointer<*>?): Int = checkHresult(abiIWMPLibraryServices_3(ptr, wmplt, plCount))
    fun getCountByType(wmplt: Int, plCount: CValuesRef<*>?): Int = memScoped { getCountByType(wmplt, plCount?.getPointer(this)) }
    fun getLibraryByType(wmplt: Int, lIndex: Int, ppIWMPLibrary: CPointer<*>?): Int = checkHresult(abiIWMPLibraryServices_4(ptr, wmplt, lIndex, ppIWMPLibrary))
    fun getLibraryByType(wmplt: Int, lIndex: Int, ppIWMPLibrary: CValuesRef<*>?): Int = memScoped { getLibraryByType(wmplt, lIndex, ppIWMPLibrary?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x39c2f8d5u, 0x1cf2u, 0x4d5eu, 0xae09d73492cf9eaauL)
    }
}

interface IWMPLibraryServicesImpl {
    fun getCountByType(wmplt: Int, plCount: COpaquePointer?): Int
    fun getLibraryByType(wmplt: Int, lIndex: Int, ppIWMPLibrary: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x39c2f8d5u, 0x1cf2u, 0x4d5eu, 0xae09d73492cf9eaauL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x39c2f8d5u, 0x1cf2u, 0x4d5eu, 0xae09d73492cf9eaauL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IWMPLibraryServicesImpl).getCountByType(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IWMPLibraryServicesImpl).getLibraryByType(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIWMPLibrarySharingServices_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPLibrarySharingServices_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPLibrarySharingServices_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IWMPLibrarySharingServices(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun isLibraryShared(pvbShared: CPointer<*>?): Int = checkHresult(abiIWMPLibrarySharingServices_3(ptr, pvbShared))
    fun isLibraryShared(pvbShared: CValuesRef<*>?): Int = memScoped { isLibraryShared(pvbShared?.getPointer(this)) }
    fun isLibrarySharingEnabled(pvbEnabled: CPointer<*>?): Int = checkHresult(abiIWMPLibrarySharingServices_4(ptr, pvbEnabled))
    fun isLibrarySharingEnabled(pvbEnabled: CValuesRef<*>?): Int = memScoped { isLibrarySharingEnabled(pvbEnabled?.getPointer(this)) }
    fun showLibrarySharing(): Int = checkHresult(abiIWMPLibrarySharingServices_5(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x82cba86bu, 0x9f04u, 0x474bu, 0xa365d6dd1466e541uL)
    }
}

interface IWMPLibrarySharingServicesImpl {
    fun isLibraryShared(pvbShared: COpaquePointer?): Int
    fun isLibrarySharingEnabled(pvbEnabled: COpaquePointer?): Int
    fun showLibrarySharing(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x82cba86bu, 0x9f04u, 0x474bu, 0xa365d6dd1466e541uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x82cba86bu, 0x9f04u, 0x474bu, 0xa365d6dd1466e541uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPLibrarySharingServicesImpl).isLibraryShared(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPLibrarySharingServicesImpl).isLibrarySharingEnabled(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMPLibrarySharingServicesImpl).showLibrarySharing() } },
            ))
        }
    }
}

private fun abiIWMPMedia_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWMPMedia_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPMedia_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPMedia_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPMedia_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPMedia_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPMedia_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPMedia_14(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIWMPMedia_15(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIWMPMedia_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPMedia_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPMedia_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPMedia_19(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIWMPMedia_20(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWMPMedia_21(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWMPMedia_22(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIWMPMedia_23(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWMPMedia_24(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IWMPMedia(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_isIdentical(pIWMPMedia: CPointer<*>?, pvbool: CPointer<*>?): Int = checkHresult(abiIWMPMedia_7(ptr, pIWMPMedia, pvbool))
    fun get_isIdentical(pIWMPMedia: CValuesRef<*>?, pvbool: CValuesRef<*>?): Int = memScoped { get_isIdentical(pIWMPMedia?.getPointer(this), pvbool?.getPointer(this)) }
    fun get_sourceURL(pbstrSourceURL: CPointer<*>?): Int = checkHresult(abiIWMPMedia_8(ptr, pbstrSourceURL))
    fun get_sourceURL(pbstrSourceURL: CValuesRef<*>?): Int = memScoped { get_sourceURL(pbstrSourceURL?.getPointer(this)) }
    fun get_name(pbstrName: CPointer<*>?): Int = checkHresult(abiIWMPMedia_9(ptr, pbstrName))
    fun get_name(pbstrName: CValuesRef<*>?): Int = memScoped { get_name(pbstrName?.getPointer(this)) }
    fun put_name(bstrName: CPointer<*>?): Int = checkHresult(abiIWMPMedia_10(ptr, bstrName))
    fun put_name(bstrName: CValuesRef<*>?): Int = memScoped { put_name(bstrName?.getPointer(this)) }
    fun get_imageSourceWidth(pWidth: CPointer<*>?): Int = checkHresult(abiIWMPMedia_11(ptr, pWidth))
    fun get_imageSourceWidth(pWidth: CValuesRef<*>?): Int = memScoped { get_imageSourceWidth(pWidth?.getPointer(this)) }
    fun get_imageSourceHeight(pHeight: CPointer<*>?): Int = checkHresult(abiIWMPMedia_12(ptr, pHeight))
    fun get_imageSourceHeight(pHeight: CValuesRef<*>?): Int = memScoped { get_imageSourceHeight(pHeight?.getPointer(this)) }
    fun get_markerCount(pMarkerCount: CPointer<*>?): Int = checkHresult(abiIWMPMedia_13(ptr, pMarkerCount))
    fun get_markerCount(pMarkerCount: CValuesRef<*>?): Int = memScoped { get_markerCount(pMarkerCount?.getPointer(this)) }
    fun getMarkerTime(MarkerNum: Int, pMarkerTime: CPointer<*>?): Int = checkHresult(abiIWMPMedia_14(ptr, MarkerNum, pMarkerTime))
    fun getMarkerTime(MarkerNum: Int, pMarkerTime: CValuesRef<*>?): Int = memScoped { getMarkerTime(MarkerNum, pMarkerTime?.getPointer(this)) }
    fun getMarkerName(MarkerNum: Int, pbstrMarkerName: CPointer<*>?): Int = checkHresult(abiIWMPMedia_15(ptr, MarkerNum, pbstrMarkerName))
    fun getMarkerName(MarkerNum: Int, pbstrMarkerName: CValuesRef<*>?): Int = memScoped { getMarkerName(MarkerNum, pbstrMarkerName?.getPointer(this)) }
    fun get_duration(pDuration: CPointer<*>?): Int = checkHresult(abiIWMPMedia_16(ptr, pDuration))
    fun get_duration(pDuration: CValuesRef<*>?): Int = memScoped { get_duration(pDuration?.getPointer(this)) }
    fun get_durationString(pbstrDuration: CPointer<*>?): Int = checkHresult(abiIWMPMedia_17(ptr, pbstrDuration))
    fun get_durationString(pbstrDuration: CValuesRef<*>?): Int = memScoped { get_durationString(pbstrDuration?.getPointer(this)) }
    fun get_attributeCount(plCount: CPointer<*>?): Int = checkHresult(abiIWMPMedia_18(ptr, plCount))
    fun get_attributeCount(plCount: CValuesRef<*>?): Int = memScoped { get_attributeCount(plCount?.getPointer(this)) }
    fun getAttributeName(lIndex: Int, pbstrItemName: CPointer<*>?): Int = checkHresult(abiIWMPMedia_19(ptr, lIndex, pbstrItemName))
    fun getAttributeName(lIndex: Int, pbstrItemName: CValuesRef<*>?): Int = memScoped { getAttributeName(lIndex, pbstrItemName?.getPointer(this)) }
    fun getItemInfo(bstrItemName: CPointer<*>?, pbstrVal: CPointer<*>?): Int = checkHresult(abiIWMPMedia_20(ptr, bstrItemName, pbstrVal))
    fun getItemInfo(bstrItemName: CValuesRef<*>?, pbstrVal: CValuesRef<*>?): Int = memScoped { getItemInfo(bstrItemName?.getPointer(this), pbstrVal?.getPointer(this)) }
    fun setItemInfo(bstrItemName: CPointer<*>?, bstrVal: CPointer<*>?): Int = checkHresult(abiIWMPMedia_21(ptr, bstrItemName, bstrVal))
    fun setItemInfo(bstrItemName: CValuesRef<*>?, bstrVal: CValuesRef<*>?): Int = memScoped { setItemInfo(bstrItemName?.getPointer(this), bstrVal?.getPointer(this)) }
    fun getItemInfoByAtom(lAtom: Int, pbstrVal: CPointer<*>?): Int = checkHresult(abiIWMPMedia_22(ptr, lAtom, pbstrVal))
    fun getItemInfoByAtom(lAtom: Int, pbstrVal: CValuesRef<*>?): Int = memScoped { getItemInfoByAtom(lAtom, pbstrVal?.getPointer(this)) }
    fun isMemberOf(pPlaylist: CPointer<*>?, pvarfIsMemberOf: CPointer<*>?): Int = checkHresult(abiIWMPMedia_23(ptr, pPlaylist, pvarfIsMemberOf))
    fun isMemberOf(pPlaylist: CValuesRef<*>?, pvarfIsMemberOf: CValuesRef<*>?): Int = memScoped { isMemberOf(pPlaylist?.getPointer(this), pvarfIsMemberOf?.getPointer(this)) }
    fun isReadOnlyItem(bstrItemName: CPointer<*>?, pvarfIsReadOnly: CPointer<*>?): Int = checkHresult(abiIWMPMedia_24(ptr, bstrItemName, pvarfIsReadOnly))
    fun isReadOnlyItem(bstrItemName: CValuesRef<*>?, pvarfIsReadOnly: CValuesRef<*>?): Int = memScoped { isReadOnlyItem(bstrItemName?.getPointer(this), pvarfIsReadOnly?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x94d55e95u, 0x3facu, 0x11d3u, 0xb15500c04f79faa6uL)
    }
}

interface IWMPMediaImpl : windows.win32.system.com.IDispatchImpl {
    fun get_isIdentical(pIWMPMedia: COpaquePointer?, pvbool: COpaquePointer?): Int
    fun get_sourceURL(pbstrSourceURL: COpaquePointer?): Int
    fun get_name(pbstrName: COpaquePointer?): Int
    fun put_name(bstrName: COpaquePointer?): Int
    fun get_imageSourceWidth(pWidth: COpaquePointer?): Int
    fun get_imageSourceHeight(pHeight: COpaquePointer?): Int
    fun get_markerCount(pMarkerCount: COpaquePointer?): Int
    fun getMarkerTime(MarkerNum: Int, pMarkerTime: COpaquePointer?): Int
    fun getMarkerName(MarkerNum: Int, pbstrMarkerName: COpaquePointer?): Int
    fun get_duration(pDuration: COpaquePointer?): Int
    fun get_durationString(pbstrDuration: COpaquePointer?): Int
    fun get_attributeCount(plCount: COpaquePointer?): Int
    fun getAttributeName(lIndex: Int, pbstrItemName: COpaquePointer?): Int
    fun getItemInfo(bstrItemName: COpaquePointer?, pbstrVal: COpaquePointer?): Int
    fun setItemInfo(bstrItemName: COpaquePointer?, bstrVal: COpaquePointer?): Int
    fun getItemInfoByAtom(lAtom: Int, pbstrVal: COpaquePointer?): Int
    fun isMemberOf(pPlaylist: COpaquePointer?, pvarfIsMemberOf: COpaquePointer?): Int
    fun isReadOnlyItem(bstrItemName: COpaquePointer?, pvarfIsReadOnly: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x94d55e95u, 0x3facu, 0x11d3u, 0xb15500c04f79faa6uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x94d55e95u, 0x3facu, 0x11d3u, 0xb15500c04f79faa6uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPMediaImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IWMPMediaImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IWMPMediaImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IWMPMediaImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMPMediaImpl).get_isIdentical(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPMediaImpl).get_sourceURL(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPMediaImpl).get_name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPMediaImpl).put_name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPMediaImpl).get_imageSourceWidth(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPMediaImpl).get_imageSourceHeight(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPMediaImpl).get_markerCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IWMPMediaImpl).getMarkerTime(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IWMPMediaImpl).getMarkerName(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPMediaImpl).get_duration(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPMediaImpl).get_durationString(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPMediaImpl).get_attributeCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IWMPMediaImpl).getAttributeName(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMPMediaImpl).getItemInfo(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMPMediaImpl).setItemInfo(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IWMPMediaImpl).getItemInfoByAtom(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMPMediaImpl).isMemberOf(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMPMediaImpl).isReadOnlyItem(a0, a1) } },
            ))
        }
    }
}

private fun abiIWMPMedia2_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IWMPMedia2(ptr: COpaquePointer) : IWMPMedia(ptr) {
    fun get_error(ppIWMPErrorItem: CPointer<*>?): Int = checkHresult(abiIWMPMedia2_25(ptr, ppIWMPErrorItem))
    fun get_error(ppIWMPErrorItem: CValuesRef<*>?): Int = memScoped { get_error(ppIWMPErrorItem?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xab7c88bbu, 0x143eu, 0x4ea4u, 0xacc3e4350b2106c3uL)
    }
}

interface IWMPMedia2Impl : IWMPMediaImpl {
    fun get_error(ppIWMPErrorItem: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xab7c88bbu, 0x143eu, 0x4ea4u, 0xacc3e4350b2106c3uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xab7c88bbu, 0x143eu, 0x4ea4u, 0xacc3e4350b2106c3uL), guidOf(0x94d55e95u, 0x3facu, 0x11d3u, 0xb15500c04f79faa6uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPMedia2Impl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IWMPMedia2Impl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IWMPMedia2Impl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IWMPMedia2Impl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMPMedia2Impl).get_isIdentical(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPMedia2Impl).get_sourceURL(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPMedia2Impl).get_name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPMedia2Impl).put_name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPMedia2Impl).get_imageSourceWidth(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPMedia2Impl).get_imageSourceHeight(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPMedia2Impl).get_markerCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IWMPMedia2Impl).getMarkerTime(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IWMPMedia2Impl).getMarkerName(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPMedia2Impl).get_duration(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPMedia2Impl).get_durationString(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPMedia2Impl).get_attributeCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IWMPMedia2Impl).getAttributeName(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMPMedia2Impl).getItemInfo(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMPMedia2Impl).setItemInfo(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IWMPMedia2Impl).getItemInfoByAtom(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMPMedia2Impl).isMemberOf(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMPMedia2Impl).isReadOnlyItem(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPMedia2Impl).get_error(a0) } },
            ))
        }
    }
}

private fun abiIWMPMedia3_26(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIWMPMedia3_27(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int, a3: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2, address(a3))

open class IWMPMedia3(ptr: COpaquePointer) : IWMPMedia2(ptr) {
    fun getAttributeCountByType(bstrType: CPointer<*>?, bstrLanguage: CPointer<*>?, plCount: CPointer<*>?): Int = checkHresult(abiIWMPMedia3_26(ptr, bstrType, bstrLanguage, plCount))
    fun getAttributeCountByType(bstrType: CValuesRef<*>?, bstrLanguage: CValuesRef<*>?, plCount: CValuesRef<*>?): Int = memScoped { getAttributeCountByType(bstrType?.getPointer(this), bstrLanguage?.getPointer(this), plCount?.getPointer(this)) }
    fun getItemInfoByType(bstrType: CPointer<*>?, bstrLanguage: CPointer<*>?, lIndex: Int, pvarValue: CPointer<*>?): Int = checkHresult(abiIWMPMedia3_27(ptr, bstrType, bstrLanguage, lIndex, pvarValue))
    fun getItemInfoByType(bstrType: CValuesRef<*>?, bstrLanguage: CValuesRef<*>?, lIndex: Int, pvarValue: CValuesRef<*>?): Int = memScoped { getItemInfoByType(bstrType?.getPointer(this), bstrLanguage?.getPointer(this), lIndex, pvarValue?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf118efc7u, 0xf03au, 0x4fb4u, 0x99c91c02a5c1065buL)
    }
}

interface IWMPMedia3Impl : IWMPMedia2Impl {
    fun getAttributeCountByType(bstrType: COpaquePointer?, bstrLanguage: COpaquePointer?, plCount: COpaquePointer?): Int
    fun getItemInfoByType(bstrType: COpaquePointer?, bstrLanguage: COpaquePointer?, lIndex: Int, pvarValue: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf118efc7u, 0xf03au, 0x4fb4u, 0x99c91c02a5c1065buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf118efc7u, 0xf03au, 0x4fb4u, 0x99c91c02a5c1065buL), guidOf(0xab7c88bbu, 0x143eu, 0x4ea4u, 0xacc3e4350b2106c3uL), guidOf(0x94d55e95u, 0x3facu, 0x11d3u, 0xb15500c04f79faa6uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPMedia3Impl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IWMPMedia3Impl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IWMPMedia3Impl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IWMPMedia3Impl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMPMedia3Impl).get_isIdentical(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPMedia3Impl).get_sourceURL(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPMedia3Impl).get_name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPMedia3Impl).put_name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPMedia3Impl).get_imageSourceWidth(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPMedia3Impl).get_imageSourceHeight(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPMedia3Impl).get_markerCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IWMPMedia3Impl).getMarkerTime(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IWMPMedia3Impl).getMarkerName(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPMedia3Impl).get_duration(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPMedia3Impl).get_durationString(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPMedia3Impl).get_attributeCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IWMPMedia3Impl).getAttributeName(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMPMedia3Impl).getItemInfo(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMPMedia3Impl).setItemInfo(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IWMPMedia3Impl).getItemInfoByAtom(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMPMedia3Impl).isMemberOf(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMPMedia3Impl).isReadOnlyItem(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPMedia3Impl).get_error(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWMPMedia3Impl).getAttributeCountByType(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as IWMPMedia3Impl).getItemInfoByType(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIWMPMediaCollection_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWMPMediaCollection_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPMediaCollection_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWMPMediaCollection_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWMPMediaCollection_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWMPMediaCollection_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWMPMediaCollection_13(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIWMPMediaCollection_14(self: COpaquePointer?, a0: CPointer<*>?, a1: Short): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIWMPMediaCollection_15(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIWMPMediaCollection_16(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWMPMediaCollection_17(self: COpaquePointer?, a0: CPointer<*>?, a1: Short): Int = method(self, 17).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIWMPMediaCollection_18(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IWMPMediaCollection(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun add(bstrURL: CPointer<*>?, ppItem: CPointer<*>?): Int = checkHresult(abiIWMPMediaCollection_7(ptr, bstrURL, ppItem))
    fun add(bstrURL: CValuesRef<*>?, ppItem: CValuesRef<*>?): Int = memScoped { add(bstrURL?.getPointer(this), ppItem?.getPointer(this)) }
    fun getAll(ppMediaItems: CPointer<*>?): Int = checkHresult(abiIWMPMediaCollection_8(ptr, ppMediaItems))
    fun getAll(ppMediaItems: CValuesRef<*>?): Int = memScoped { getAll(ppMediaItems?.getPointer(this)) }
    fun getByName(bstrName: CPointer<*>?, ppMediaItems: CPointer<*>?): Int = checkHresult(abiIWMPMediaCollection_9(ptr, bstrName, ppMediaItems))
    fun getByName(bstrName: CValuesRef<*>?, ppMediaItems: CValuesRef<*>?): Int = memScoped { getByName(bstrName?.getPointer(this), ppMediaItems?.getPointer(this)) }
    fun getByGenre(bstrGenre: CPointer<*>?, ppMediaItems: CPointer<*>?): Int = checkHresult(abiIWMPMediaCollection_10(ptr, bstrGenre, ppMediaItems))
    fun getByGenre(bstrGenre: CValuesRef<*>?, ppMediaItems: CValuesRef<*>?): Int = memScoped { getByGenre(bstrGenre?.getPointer(this), ppMediaItems?.getPointer(this)) }
    fun getByAuthor(bstrAuthor: CPointer<*>?, ppMediaItems: CPointer<*>?): Int = checkHresult(abiIWMPMediaCollection_11(ptr, bstrAuthor, ppMediaItems))
    fun getByAuthor(bstrAuthor: CValuesRef<*>?, ppMediaItems: CValuesRef<*>?): Int = memScoped { getByAuthor(bstrAuthor?.getPointer(this), ppMediaItems?.getPointer(this)) }
    fun getByAlbum(bstrAlbum: CPointer<*>?, ppMediaItems: CPointer<*>?): Int = checkHresult(abiIWMPMediaCollection_12(ptr, bstrAlbum, ppMediaItems))
    fun getByAlbum(bstrAlbum: CValuesRef<*>?, ppMediaItems: CValuesRef<*>?): Int = memScoped { getByAlbum(bstrAlbum?.getPointer(this), ppMediaItems?.getPointer(this)) }
    fun getByAttribute(bstrAttribute: CPointer<*>?, bstrValue: CPointer<*>?, ppMediaItems: CPointer<*>?): Int = checkHresult(abiIWMPMediaCollection_13(ptr, bstrAttribute, bstrValue, ppMediaItems))
    fun getByAttribute(bstrAttribute: CValuesRef<*>?, bstrValue: CValuesRef<*>?, ppMediaItems: CValuesRef<*>?): Int = memScoped { getByAttribute(bstrAttribute?.getPointer(this), bstrValue?.getPointer(this), ppMediaItems?.getPointer(this)) }
    fun remove(pItem: CPointer<*>?, varfDeleteFile: Short): Int = checkHresult(abiIWMPMediaCollection_14(ptr, pItem, varfDeleteFile))
    fun remove(pItem: CValuesRef<*>?, varfDeleteFile: Short): Int = memScoped { remove(pItem?.getPointer(this), varfDeleteFile) }
    fun getAttributeStringCollection(bstrAttribute: CPointer<*>?, bstrMediaType: CPointer<*>?, ppStringCollection: CPointer<*>?): Int = checkHresult(abiIWMPMediaCollection_15(ptr, bstrAttribute, bstrMediaType, ppStringCollection))
    fun getAttributeStringCollection(bstrAttribute: CValuesRef<*>?, bstrMediaType: CValuesRef<*>?, ppStringCollection: CValuesRef<*>?): Int = memScoped { getAttributeStringCollection(bstrAttribute?.getPointer(this), bstrMediaType?.getPointer(this), ppStringCollection?.getPointer(this)) }
    fun getMediaAtom(bstrItemName: CPointer<*>?, plAtom: CPointer<*>?): Int = checkHresult(abiIWMPMediaCollection_16(ptr, bstrItemName, plAtom))
    fun getMediaAtom(bstrItemName: CValuesRef<*>?, plAtom: CValuesRef<*>?): Int = memScoped { getMediaAtom(bstrItemName?.getPointer(this), plAtom?.getPointer(this)) }
    fun setDeleted(pItem: CPointer<*>?, varfIsDeleted: Short): Int = checkHresult(abiIWMPMediaCollection_17(ptr, pItem, varfIsDeleted))
    fun setDeleted(pItem: CValuesRef<*>?, varfIsDeleted: Short): Int = memScoped { setDeleted(pItem?.getPointer(this), varfIsDeleted) }
    fun isDeleted(pItem: CPointer<*>?, pvarfIsDeleted: CPointer<*>?): Int = checkHresult(abiIWMPMediaCollection_18(ptr, pItem, pvarfIsDeleted))
    fun isDeleted(pItem: CValuesRef<*>?, pvarfIsDeleted: CValuesRef<*>?): Int = memScoped { isDeleted(pItem?.getPointer(this), pvarfIsDeleted?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8363bc22u, 0xb4b4u, 0x4b19u, 0x989d1cd765749dd1uL)
    }
}

interface IWMPMediaCollectionImpl : windows.win32.system.com.IDispatchImpl {
    fun add(bstrURL: COpaquePointer?, ppItem: COpaquePointer?): Int
    fun getAll(ppMediaItems: COpaquePointer?): Int
    fun getByName(bstrName: COpaquePointer?, ppMediaItems: COpaquePointer?): Int
    fun getByGenre(bstrGenre: COpaquePointer?, ppMediaItems: COpaquePointer?): Int
    fun getByAuthor(bstrAuthor: COpaquePointer?, ppMediaItems: COpaquePointer?): Int
    fun getByAlbum(bstrAlbum: COpaquePointer?, ppMediaItems: COpaquePointer?): Int
    fun getByAttribute(bstrAttribute: COpaquePointer?, bstrValue: COpaquePointer?, ppMediaItems: COpaquePointer?): Int
    fun remove(pItem: COpaquePointer?, varfDeleteFile: Short): Int
    fun getAttributeStringCollection(bstrAttribute: COpaquePointer?, bstrMediaType: COpaquePointer?, ppStringCollection: COpaquePointer?): Int
    fun getMediaAtom(bstrItemName: COpaquePointer?, plAtom: COpaquePointer?): Int
    fun setDeleted(pItem: COpaquePointer?, varfIsDeleted: Short): Int
    fun isDeleted(pItem: COpaquePointer?, pvarfIsDeleted: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8363bc22u, 0xb4b4u, 0x4b19u, 0x989d1cd765749dd1uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x8363bc22u, 0xb4b4u, 0x4b19u, 0x989d1cd765749dd1uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPMediaCollectionImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IWMPMediaCollectionImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IWMPMediaCollectionImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IWMPMediaCollectionImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMPMediaCollectionImpl).add(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPMediaCollectionImpl).getAll(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMPMediaCollectionImpl).getByName(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMPMediaCollectionImpl).getByGenre(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMPMediaCollectionImpl).getByAuthor(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMPMediaCollectionImpl).getByAlbum(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWMPMediaCollectionImpl).getByAttribute(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Short -> implemented(self) { (it as IWMPMediaCollectionImpl).remove(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWMPMediaCollectionImpl).getAttributeStringCollection(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMPMediaCollectionImpl).getMediaAtom(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Short -> implemented(self) { (it as IWMPMediaCollectionImpl).setDeleted(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMPMediaCollectionImpl).isDeleted(a0, a1) } },
            ))
        }
    }
}

private fun abiIWMPMediaCollection2_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPMediaCollection2_20(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: Short, a4: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), a3.toInt(), address(a4))

private fun abiIWMPMediaCollection2_21(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: Short, a5: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long, Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), a4.toInt(), address(a5))

private fun abiIWMPMediaCollection2_22(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

open class IWMPMediaCollection2(ptr: COpaquePointer) : IWMPMediaCollection(ptr) {
    fun createQuery(ppQuery: CPointer<*>?): Int = checkHresult(abiIWMPMediaCollection2_19(ptr, ppQuery))
    fun createQuery(ppQuery: CValuesRef<*>?): Int = memScoped { createQuery(ppQuery?.getPointer(this)) }
    fun getPlaylistByQuery(pQuery: CPointer<*>?, bstrMediaType: CPointer<*>?, bstrSortAttribute: CPointer<*>?, fSortAscending: Short, ppPlaylist: CPointer<*>?): Int = checkHresult(abiIWMPMediaCollection2_20(ptr, pQuery, bstrMediaType, bstrSortAttribute, fSortAscending, ppPlaylist))
    fun getPlaylistByQuery(pQuery: CValuesRef<*>?, bstrMediaType: CValuesRef<*>?, bstrSortAttribute: CValuesRef<*>?, fSortAscending: Short, ppPlaylist: CValuesRef<*>?): Int = memScoped { getPlaylistByQuery(pQuery?.getPointer(this), bstrMediaType?.getPointer(this), bstrSortAttribute?.getPointer(this), fSortAscending, ppPlaylist?.getPointer(this)) }
    fun getStringCollectionByQuery(bstrAttribute: CPointer<*>?, pQuery: CPointer<*>?, bstrMediaType: CPointer<*>?, bstrSortAttribute: CPointer<*>?, fSortAscending: Short, ppStringCollection: CPointer<*>?): Int = checkHresult(abiIWMPMediaCollection2_21(ptr, bstrAttribute, pQuery, bstrMediaType, bstrSortAttribute, fSortAscending, ppStringCollection))
    fun getStringCollectionByQuery(bstrAttribute: CValuesRef<*>?, pQuery: CValuesRef<*>?, bstrMediaType: CValuesRef<*>?, bstrSortAttribute: CValuesRef<*>?, fSortAscending: Short, ppStringCollection: CValuesRef<*>?): Int = memScoped { getStringCollectionByQuery(bstrAttribute?.getPointer(this), pQuery?.getPointer(this), bstrMediaType?.getPointer(this), bstrSortAttribute?.getPointer(this), fSortAscending, ppStringCollection?.getPointer(this)) }
    fun getByAttributeAndMediaType(bstrAttribute: CPointer<*>?, bstrValue: CPointer<*>?, bstrMediaType: CPointer<*>?, ppMediaItems: CPointer<*>?): Int = checkHresult(abiIWMPMediaCollection2_22(ptr, bstrAttribute, bstrValue, bstrMediaType, ppMediaItems))
    fun getByAttributeAndMediaType(bstrAttribute: CValuesRef<*>?, bstrValue: CValuesRef<*>?, bstrMediaType: CValuesRef<*>?, ppMediaItems: CValuesRef<*>?): Int = memScoped { getByAttributeAndMediaType(bstrAttribute?.getPointer(this), bstrValue?.getPointer(this), bstrMediaType?.getPointer(this), ppMediaItems?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8ba957f5u, 0xfd8cu, 0x4791u, 0xb82df840401ee474uL)
    }
}

interface IWMPMediaCollection2Impl : IWMPMediaCollectionImpl {
    fun createQuery(ppQuery: COpaquePointer?): Int
    fun getPlaylistByQuery(pQuery: COpaquePointer?, bstrMediaType: COpaquePointer?, bstrSortAttribute: COpaquePointer?, fSortAscending: Short, ppPlaylist: COpaquePointer?): Int
    fun getStringCollectionByQuery(bstrAttribute: COpaquePointer?, pQuery: COpaquePointer?, bstrMediaType: COpaquePointer?, bstrSortAttribute: COpaquePointer?, fSortAscending: Short, ppStringCollection: COpaquePointer?): Int
    fun getByAttributeAndMediaType(bstrAttribute: COpaquePointer?, bstrValue: COpaquePointer?, bstrMediaType: COpaquePointer?, ppMediaItems: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8ba957f5u, 0xfd8cu, 0x4791u, 0xb82df840401ee474uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x8ba957f5u, 0xfd8cu, 0x4791u, 0xb82df840401ee474uL), guidOf(0x8363bc22u, 0xb4b4u, 0x4b19u, 0x989d1cd765749dd1uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPMediaCollection2Impl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IWMPMediaCollection2Impl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IWMPMediaCollection2Impl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IWMPMediaCollection2Impl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMPMediaCollection2Impl).add(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPMediaCollection2Impl).getAll(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMPMediaCollection2Impl).getByName(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMPMediaCollection2Impl).getByGenre(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMPMediaCollection2Impl).getByAuthor(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMPMediaCollection2Impl).getByAlbum(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWMPMediaCollection2Impl).getByAttribute(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Short -> implemented(self) { (it as IWMPMediaCollection2Impl).remove(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWMPMediaCollection2Impl).getAttributeStringCollection(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMPMediaCollection2Impl).getMediaAtom(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Short -> implemented(self) { (it as IWMPMediaCollection2Impl).setDeleted(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMPMediaCollection2Impl).isDeleted(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPMediaCollection2Impl).createQuery(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: Short, a4: COpaquePointer? -> implemented(self) { (it as IWMPMediaCollection2Impl).getPlaylistByQuery(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: Short, a5: COpaquePointer? -> implemented(self) { (it as IWMPMediaCollection2Impl).getStringCollectionByQuery(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IWMPMediaCollection2Impl).getByAttributeAndMediaType(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIWMPMediaPluginRegistrar_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: UInt, a4: CValue<GUID>, a5: CValue<GUID>, a6: UInt, a7: CPointer<*>?): Int = memScoped { method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long, Int, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), a3.toInt(), byValue(a4.getPointer(this), sizeOf<GUID>()), byValue(a5.getPointer(this), sizeOf<GUID>()), a6.toInt(), address(a7)) }

private fun abiIWMPMediaPluginRegistrar_4(self: COpaquePointer?, a0: CValue<GUID>, a1: CValue<GUID>): Int = memScoped { method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>()), byValue(a1.getPointer(this), sizeOf<GUID>())) }

open class IWMPMediaPluginRegistrar(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun WMPRegisterPlayerPlugin(pwszFriendlyName: CPointer<*>?, pwszDescription: CPointer<*>?, pwszUninstallString: CPointer<*>?, dwPriority: UInt, guidPluginType: CValue<GUID>, clsid: CValue<GUID>, cMediaTypes: UInt, pMediaTypes: CPointer<*>?): Int = checkHresult(abiIWMPMediaPluginRegistrar_3(ptr, pwszFriendlyName, pwszDescription, pwszUninstallString, dwPriority, guidPluginType, clsid, cMediaTypes, pMediaTypes))
    fun WMPRegisterPlayerPlugin(pwszFriendlyName: CValuesRef<*>?, pwszDescription: CValuesRef<*>?, pwszUninstallString: CValuesRef<*>?, dwPriority: UInt, guidPluginType: CValue<GUID>, clsid: CValue<GUID>, cMediaTypes: UInt, pMediaTypes: CValuesRef<*>?): Int = memScoped { WMPRegisterPlayerPlugin(pwszFriendlyName?.getPointer(this), pwszDescription?.getPointer(this), pwszUninstallString?.getPointer(this), dwPriority, guidPluginType, clsid, cMediaTypes, pMediaTypes?.getPointer(this)) }
    fun WMPUnRegisterPlayerPlugin(guidPluginType: CValue<GUID>, clsid: CValue<GUID>): Int = checkHresult(abiIWMPMediaPluginRegistrar_4(ptr, guidPluginType, clsid))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x68e27045u, 0x5bdu, 0x40b2u, 0x972023088c78e390uL)
    }
}

interface IWMPMediaPluginRegistrarImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x68e27045u, 0x5bdu, 0x40b2u, 0x972023088c78e390uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x68e27045u, 0x5bdu, 0x40b2u, 0x972023088c78e390uL)), listOf(
                null,
                null,
            ))
        }
    }
}

private fun abiIWMPMetadataPicture_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPMetadataPicture_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPMetadataPicture_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPMetadataPicture_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IWMPMetadataPicture(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_mimeType(pbstrMimeType: CPointer<*>?): Int = checkHresult(abiIWMPMetadataPicture_7(ptr, pbstrMimeType))
    fun get_mimeType(pbstrMimeType: CValuesRef<*>?): Int = memScoped { get_mimeType(pbstrMimeType?.getPointer(this)) }
    fun get_pictureType(pbstrPictureType: CPointer<*>?): Int = checkHresult(abiIWMPMetadataPicture_8(ptr, pbstrPictureType))
    fun get_pictureType(pbstrPictureType: CValuesRef<*>?): Int = memScoped { get_pictureType(pbstrPictureType?.getPointer(this)) }
    fun get_description(pbstrDescription: CPointer<*>?): Int = checkHresult(abiIWMPMetadataPicture_9(ptr, pbstrDescription))
    fun get_description(pbstrDescription: CValuesRef<*>?): Int = memScoped { get_description(pbstrDescription?.getPointer(this)) }
    fun get_URL(pbstrURL: CPointer<*>?): Int = checkHresult(abiIWMPMetadataPicture_10(ptr, pbstrURL))
    fun get_URL(pbstrURL: CValuesRef<*>?): Int = memScoped { get_URL(pbstrURL?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5c29bbe0u, 0xf87du, 0x4c45u, 0xaa28a70f0230ffa9uL)
    }
}

interface IWMPMetadataPictureImpl : windows.win32.system.com.IDispatchImpl {
    fun get_mimeType(pbstrMimeType: COpaquePointer?): Int
    fun get_pictureType(pbstrPictureType: COpaquePointer?): Int
    fun get_description(pbstrDescription: COpaquePointer?): Int
    fun get_URL(pbstrURL: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5c29bbe0u, 0xf87du, 0x4c45u, 0xaa28a70f0230ffa9uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x5c29bbe0u, 0xf87du, 0x4c45u, 0xaa28a70f0230ffa9uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPMetadataPictureImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IWMPMetadataPictureImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IWMPMetadataPictureImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IWMPMetadataPictureImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPMetadataPictureImpl).get_mimeType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPMetadataPictureImpl).get_pictureType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPMetadataPictureImpl).get_description(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPMetadataPictureImpl).get_URL(a0) } },
            ))
        }
    }
}

private fun abiIWMPMetadataText_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPMetadataText_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IWMPMetadataText(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_description(pbstrDescription: CPointer<*>?): Int = checkHresult(abiIWMPMetadataText_7(ptr, pbstrDescription))
    fun get_description(pbstrDescription: CValuesRef<*>?): Int = memScoped { get_description(pbstrDescription?.getPointer(this)) }
    fun get_text(pbstrText: CPointer<*>?): Int = checkHresult(abiIWMPMetadataText_8(ptr, pbstrText))
    fun get_text(pbstrText: CValuesRef<*>?): Int = memScoped { get_text(pbstrText?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x769a72dbu, 0x13d2u, 0x45e2u, 0x9c4853ca9d5b7450uL)
    }
}

interface IWMPMetadataTextImpl : windows.win32.system.com.IDispatchImpl {
    fun get_description(pbstrDescription: COpaquePointer?): Int
    fun get_text(pbstrText: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x769a72dbu, 0x13d2u, 0x45e2u, 0x9c4853ca9d5b7450uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x769a72dbu, 0x13d2u, 0x45e2u, 0x9c4853ca9d5b7450uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPMetadataTextImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IWMPMetadataTextImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IWMPMetadataTextImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IWMPMetadataTextImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPMetadataTextImpl).get_description(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPMetadataTextImpl).get_text(a0) } },
            ))
        }
    }
}

private fun abiIWMPNetwork_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPNetwork_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPNetwork_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPNetwork_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPNetwork_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPNetwork_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPNetwork_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPNetwork_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPNetwork_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPNetwork_16(self: COpaquePointer?, a0: Int): Int = method(self, 16).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIWMPNetwork_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPNetwork_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPNetwork_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPNetwork_20(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWMPNetwork_21(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 21).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiIWMPNetwork_22(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWMPNetwork_23(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWMPNetwork_24(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWMPNetwork_25(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 25).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiIWMPNetwork_26(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWMPNetwork_27(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWMPNetwork_28(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWMPNetwork_29(self: COpaquePointer?, a0: CPointer<*>?, a1: Short): Int = method(self, 29).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIWMPNetwork_30(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPNetwork_31(self: COpaquePointer?, a0: Int): Int = method(self, 31).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIWMPNetwork_32(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 32).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPNetwork_33(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 33).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPNetwork_34(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 34).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IWMPNetwork(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_bandWidth(plBandwidth: CPointer<*>?): Int = checkHresult(abiIWMPNetwork_7(ptr, plBandwidth))
    fun get_bandWidth(plBandwidth: CValuesRef<*>?): Int = memScoped { get_bandWidth(plBandwidth?.getPointer(this)) }
    fun get_recoveredPackets(plRecoveredPackets: CPointer<*>?): Int = checkHresult(abiIWMPNetwork_8(ptr, plRecoveredPackets))
    fun get_recoveredPackets(plRecoveredPackets: CValuesRef<*>?): Int = memScoped { get_recoveredPackets(plRecoveredPackets?.getPointer(this)) }
    fun get_sourceProtocol(pbstrSourceProtocol: CPointer<*>?): Int = checkHresult(abiIWMPNetwork_9(ptr, pbstrSourceProtocol))
    fun get_sourceProtocol(pbstrSourceProtocol: CValuesRef<*>?): Int = memScoped { get_sourceProtocol(pbstrSourceProtocol?.getPointer(this)) }
    fun get_receivedPackets(plReceivedPackets: CPointer<*>?): Int = checkHresult(abiIWMPNetwork_10(ptr, plReceivedPackets))
    fun get_receivedPackets(plReceivedPackets: CValuesRef<*>?): Int = memScoped { get_receivedPackets(plReceivedPackets?.getPointer(this)) }
    fun get_lostPackets(plLostPackets: CPointer<*>?): Int = checkHresult(abiIWMPNetwork_11(ptr, plLostPackets))
    fun get_lostPackets(plLostPackets: CValuesRef<*>?): Int = memScoped { get_lostPackets(plLostPackets?.getPointer(this)) }
    fun get_receptionQuality(plReceptionQuality: CPointer<*>?): Int = checkHresult(abiIWMPNetwork_12(ptr, plReceptionQuality))
    fun get_receptionQuality(plReceptionQuality: CValuesRef<*>?): Int = memScoped { get_receptionQuality(plReceptionQuality?.getPointer(this)) }
    fun get_bufferingCount(plBufferingCount: CPointer<*>?): Int = checkHresult(abiIWMPNetwork_13(ptr, plBufferingCount))
    fun get_bufferingCount(plBufferingCount: CValuesRef<*>?): Int = memScoped { get_bufferingCount(plBufferingCount?.getPointer(this)) }
    fun get_bufferingProgress(plBufferingProgress: CPointer<*>?): Int = checkHresult(abiIWMPNetwork_14(ptr, plBufferingProgress))
    fun get_bufferingProgress(plBufferingProgress: CValuesRef<*>?): Int = memScoped { get_bufferingProgress(plBufferingProgress?.getPointer(this)) }
    fun get_bufferingTime(plBufferingTime: CPointer<*>?): Int = checkHresult(abiIWMPNetwork_15(ptr, plBufferingTime))
    fun get_bufferingTime(plBufferingTime: CValuesRef<*>?): Int = memScoped { get_bufferingTime(plBufferingTime?.getPointer(this)) }
    fun put_bufferingTime(lBufferingTime: Int): Int = checkHresult(abiIWMPNetwork_16(ptr, lBufferingTime))
    fun get_frameRate(plFrameRate: CPointer<*>?): Int = checkHresult(abiIWMPNetwork_17(ptr, plFrameRate))
    fun get_frameRate(plFrameRate: CValuesRef<*>?): Int = memScoped { get_frameRate(plFrameRate?.getPointer(this)) }
    fun get_maxBitRate(plBitRate: CPointer<*>?): Int = checkHresult(abiIWMPNetwork_18(ptr, plBitRate))
    fun get_maxBitRate(plBitRate: CValuesRef<*>?): Int = memScoped { get_maxBitRate(plBitRate?.getPointer(this)) }
    fun get_bitRate(plBitRate: CPointer<*>?): Int = checkHresult(abiIWMPNetwork_19(ptr, plBitRate))
    fun get_bitRate(plBitRate: CValuesRef<*>?): Int = memScoped { get_bitRate(plBitRate?.getPointer(this)) }
    fun getProxySettings(bstrProtocol: CPointer<*>?, plProxySetting: CPointer<*>?): Int = checkHresult(abiIWMPNetwork_20(ptr, bstrProtocol, plProxySetting))
    fun getProxySettings(bstrProtocol: CValuesRef<*>?, plProxySetting: CValuesRef<*>?): Int = memScoped { getProxySettings(bstrProtocol?.getPointer(this), plProxySetting?.getPointer(this)) }
    fun setProxySettings(bstrProtocol: CPointer<*>?, lProxySetting: Int): Int = checkHresult(abiIWMPNetwork_21(ptr, bstrProtocol, lProxySetting))
    fun setProxySettings(bstrProtocol: CValuesRef<*>?, lProxySetting: Int): Int = memScoped { setProxySettings(bstrProtocol?.getPointer(this), lProxySetting) }
    fun getProxyName(bstrProtocol: CPointer<*>?, pbstrProxyName: CPointer<*>?): Int = checkHresult(abiIWMPNetwork_22(ptr, bstrProtocol, pbstrProxyName))
    fun getProxyName(bstrProtocol: CValuesRef<*>?, pbstrProxyName: CValuesRef<*>?): Int = memScoped { getProxyName(bstrProtocol?.getPointer(this), pbstrProxyName?.getPointer(this)) }
    fun setProxyName(bstrProtocol: CPointer<*>?, bstrProxyName: CPointer<*>?): Int = checkHresult(abiIWMPNetwork_23(ptr, bstrProtocol, bstrProxyName))
    fun setProxyName(bstrProtocol: CValuesRef<*>?, bstrProxyName: CValuesRef<*>?): Int = memScoped { setProxyName(bstrProtocol?.getPointer(this), bstrProxyName?.getPointer(this)) }
    fun getProxyPort(bstrProtocol: CPointer<*>?, lProxyPort: CPointer<*>?): Int = checkHresult(abiIWMPNetwork_24(ptr, bstrProtocol, lProxyPort))
    fun getProxyPort(bstrProtocol: CValuesRef<*>?, lProxyPort: CValuesRef<*>?): Int = memScoped { getProxyPort(bstrProtocol?.getPointer(this), lProxyPort?.getPointer(this)) }
    fun setProxyPort(bstrProtocol: CPointer<*>?, lProxyPort: Int): Int = checkHresult(abiIWMPNetwork_25(ptr, bstrProtocol, lProxyPort))
    fun setProxyPort(bstrProtocol: CValuesRef<*>?, lProxyPort: Int): Int = memScoped { setProxyPort(bstrProtocol?.getPointer(this), lProxyPort) }
    fun getProxyExceptionList(bstrProtocol: CPointer<*>?, pbstrExceptionList: CPointer<*>?): Int = checkHresult(abiIWMPNetwork_26(ptr, bstrProtocol, pbstrExceptionList))
    fun getProxyExceptionList(bstrProtocol: CValuesRef<*>?, pbstrExceptionList: CValuesRef<*>?): Int = memScoped { getProxyExceptionList(bstrProtocol?.getPointer(this), pbstrExceptionList?.getPointer(this)) }
    fun setProxyExceptionList(bstrProtocol: CPointer<*>?, pbstrExceptionList: CPointer<*>?): Int = checkHresult(abiIWMPNetwork_27(ptr, bstrProtocol, pbstrExceptionList))
    fun setProxyExceptionList(bstrProtocol: CValuesRef<*>?, pbstrExceptionList: CValuesRef<*>?): Int = memScoped { setProxyExceptionList(bstrProtocol?.getPointer(this), pbstrExceptionList?.getPointer(this)) }
    fun getProxyBypassForLocal(bstrProtocol: CPointer<*>?, pfBypassForLocal: CPointer<*>?): Int = checkHresult(abiIWMPNetwork_28(ptr, bstrProtocol, pfBypassForLocal))
    fun getProxyBypassForLocal(bstrProtocol: CValuesRef<*>?, pfBypassForLocal: CValuesRef<*>?): Int = memScoped { getProxyBypassForLocal(bstrProtocol?.getPointer(this), pfBypassForLocal?.getPointer(this)) }
    fun setProxyBypassForLocal(bstrProtocol: CPointer<*>?, fBypassForLocal: Short): Int = checkHresult(abiIWMPNetwork_29(ptr, bstrProtocol, fBypassForLocal))
    fun setProxyBypassForLocal(bstrProtocol: CValuesRef<*>?, fBypassForLocal: Short): Int = memScoped { setProxyBypassForLocal(bstrProtocol?.getPointer(this), fBypassForLocal) }
    fun get_maxBandwidth(lMaxBandwidth: CPointer<*>?): Int = checkHresult(abiIWMPNetwork_30(ptr, lMaxBandwidth))
    fun get_maxBandwidth(lMaxBandwidth: CValuesRef<*>?): Int = memScoped { get_maxBandwidth(lMaxBandwidth?.getPointer(this)) }
    fun put_maxBandwidth(lMaxBandwidth: Int): Int = checkHresult(abiIWMPNetwork_31(ptr, lMaxBandwidth))
    fun get_downloadProgress(plDownloadProgress: CPointer<*>?): Int = checkHresult(abiIWMPNetwork_32(ptr, plDownloadProgress))
    fun get_downloadProgress(plDownloadProgress: CValuesRef<*>?): Int = memScoped { get_downloadProgress(plDownloadProgress?.getPointer(this)) }
    fun get_encodedFrameRate(plFrameRate: CPointer<*>?): Int = checkHresult(abiIWMPNetwork_33(ptr, plFrameRate))
    fun get_encodedFrameRate(plFrameRate: CValuesRef<*>?): Int = memScoped { get_encodedFrameRate(plFrameRate?.getPointer(this)) }
    fun get_framesSkipped(plFrames: CPointer<*>?): Int = checkHresult(abiIWMPNetwork_34(ptr, plFrames))
    fun get_framesSkipped(plFrames: CValuesRef<*>?): Int = memScoped { get_framesSkipped(plFrames?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xec21b779u, 0xedefu, 0x462du, 0xbba4ad9dde2b29a7uL)
    }
}

interface IWMPNetworkImpl : windows.win32.system.com.IDispatchImpl {
    fun get_bandWidth(plBandwidth: COpaquePointer?): Int
    fun get_recoveredPackets(plRecoveredPackets: COpaquePointer?): Int
    fun get_sourceProtocol(pbstrSourceProtocol: COpaquePointer?): Int
    fun get_receivedPackets(plReceivedPackets: COpaquePointer?): Int
    fun get_lostPackets(plLostPackets: COpaquePointer?): Int
    fun get_receptionQuality(plReceptionQuality: COpaquePointer?): Int
    fun get_bufferingCount(plBufferingCount: COpaquePointer?): Int
    fun get_bufferingProgress(plBufferingProgress: COpaquePointer?): Int
    fun get_bufferingTime(plBufferingTime: COpaquePointer?): Int
    fun put_bufferingTime(lBufferingTime: Int): Int
    fun get_frameRate(plFrameRate: COpaquePointer?): Int
    fun get_maxBitRate(plBitRate: COpaquePointer?): Int
    fun get_bitRate(plBitRate: COpaquePointer?): Int
    fun getProxySettings(bstrProtocol: COpaquePointer?, plProxySetting: COpaquePointer?): Int
    fun setProxySettings(bstrProtocol: COpaquePointer?, lProxySetting: Int): Int
    fun getProxyName(bstrProtocol: COpaquePointer?, pbstrProxyName: COpaquePointer?): Int
    fun setProxyName(bstrProtocol: COpaquePointer?, bstrProxyName: COpaquePointer?): Int
    fun getProxyPort(bstrProtocol: COpaquePointer?, lProxyPort: COpaquePointer?): Int
    fun setProxyPort(bstrProtocol: COpaquePointer?, lProxyPort: Int): Int
    fun getProxyExceptionList(bstrProtocol: COpaquePointer?, pbstrExceptionList: COpaquePointer?): Int
    fun setProxyExceptionList(bstrProtocol: COpaquePointer?, pbstrExceptionList: COpaquePointer?): Int
    fun getProxyBypassForLocal(bstrProtocol: COpaquePointer?, pfBypassForLocal: COpaquePointer?): Int
    fun setProxyBypassForLocal(bstrProtocol: COpaquePointer?, fBypassForLocal: Short): Int
    fun get_maxBandwidth(lMaxBandwidth: COpaquePointer?): Int
    fun put_maxBandwidth(lMaxBandwidth: Int): Int
    fun get_downloadProgress(plDownloadProgress: COpaquePointer?): Int
    fun get_encodedFrameRate(plFrameRate: COpaquePointer?): Int
    fun get_framesSkipped(plFrames: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xec21b779u, 0xedefu, 0x462du, 0xbba4ad9dde2b29a7uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xec21b779u, 0xedefu, 0x462du, 0xbba4ad9dde2b29a7uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPNetworkImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IWMPNetworkImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IWMPNetworkImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IWMPNetworkImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPNetworkImpl).get_bandWidth(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPNetworkImpl).get_recoveredPackets(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPNetworkImpl).get_sourceProtocol(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPNetworkImpl).get_receivedPackets(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPNetworkImpl).get_lostPackets(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPNetworkImpl).get_receptionQuality(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPNetworkImpl).get_bufferingCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPNetworkImpl).get_bufferingProgress(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPNetworkImpl).get_bufferingTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IWMPNetworkImpl).put_bufferingTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPNetworkImpl).get_frameRate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPNetworkImpl).get_maxBitRate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPNetworkImpl).get_bitRate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMPNetworkImpl).getProxySettings(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IWMPNetworkImpl).setProxySettings(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMPNetworkImpl).getProxyName(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMPNetworkImpl).setProxyName(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMPNetworkImpl).getProxyPort(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IWMPNetworkImpl).setProxyPort(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMPNetworkImpl).getProxyExceptionList(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMPNetworkImpl).setProxyExceptionList(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMPNetworkImpl).getProxyBypassForLocal(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Short -> implemented(self) { (it as IWMPNetworkImpl).setProxyBypassForLocal(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPNetworkImpl).get_maxBandwidth(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IWMPNetworkImpl).put_maxBandwidth(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPNetworkImpl).get_downloadProgress(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPNetworkImpl).get_encodedFrameRate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPNetworkImpl).get_framesSkipped(a0) } },
            ))
        }
    }
}

private fun abiIWMPNodeRealEstate_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPNodeRealEstate_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIWMPNodeRealEstate_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIWMPNodeRealEstate_6(self: COpaquePointer?, a0: Int): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIWMPNodeRealEstate_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPNodeRealEstate_8(self: COpaquePointer?, a0: Int): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIWMPNodeRealEstate_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IWMPNodeRealEstate(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetDesiredSize(pSize: CPointer<*>?): Int = checkHresult(abiIWMPNodeRealEstate_3(ptr, pSize))
    fun GetDesiredSize(pSize: CValuesRef<*>?): Int = memScoped { GetDesiredSize(pSize?.getPointer(this)) }
    fun SetRects(pSrc: CPointer<*>?, pDest: CPointer<*>?, pClip: CPointer<*>?): Int = checkHresult(abiIWMPNodeRealEstate_4(ptr, pSrc, pDest, pClip))
    fun SetRects(pSrc: CValuesRef<*>?, pDest: CValuesRef<*>?, pClip: CValuesRef<*>?): Int = memScoped { SetRects(pSrc?.getPointer(this), pDest?.getPointer(this), pClip?.getPointer(this)) }
    fun GetRects(pSrc: CPointer<*>?, pDest: CPointer<*>?, pClip: CPointer<*>?): Int = checkHresult(abiIWMPNodeRealEstate_5(ptr, pSrc, pDest, pClip))
    fun GetRects(pSrc: CValuesRef<*>?, pDest: CValuesRef<*>?, pClip: CValuesRef<*>?): Int = memScoped { GetRects(pSrc?.getPointer(this), pDest?.getPointer(this), pClip?.getPointer(this)) }
    fun SetWindowless(fWindowless: Int): Int = checkHresult(abiIWMPNodeRealEstate_6(ptr, fWindowless))
    fun GetWindowless(pfWindowless: CPointer<*>?): Int = checkHresult(abiIWMPNodeRealEstate_7(ptr, pfWindowless))
    fun GetWindowless(pfWindowless: CValuesRef<*>?): Int = memScoped { GetWindowless(pfWindowless?.getPointer(this)) }
    fun SetFullScreen(fFullScreen: Int): Int = checkHresult(abiIWMPNodeRealEstate_8(ptr, fFullScreen))
    fun GetFullScreen(pfFullScreen: CPointer<*>?): Int = checkHresult(abiIWMPNodeRealEstate_9(ptr, pfFullScreen))
    fun GetFullScreen(pfFullScreen: CValuesRef<*>?): Int = memScoped { GetFullScreen(pfFullScreen?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x42751198u, 0x5a50u, 0x4460u, 0xbcb4709f8bdc8e59uL)
    }
}

interface IWMPNodeRealEstateImpl {
    fun GetDesiredSize(pSize: COpaquePointer?): Int
    fun SetRects(pSrc: COpaquePointer?, pDest: COpaquePointer?, pClip: COpaquePointer?): Int
    fun GetRects(pSrc: COpaquePointer?, pDest: COpaquePointer?, pClip: COpaquePointer?): Int
    fun SetWindowless(fWindowless: Int): Int
    fun GetWindowless(pfWindowless: COpaquePointer?): Int
    fun SetFullScreen(fFullScreen: Int): Int
    fun GetFullScreen(pfFullScreen: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x42751198u, 0x5a50u, 0x4460u, 0xbcb4709f8bdc8e59uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x42751198u, 0x5a50u, 0x4460u, 0xbcb4709f8bdc8e59uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPNodeRealEstateImpl).GetDesiredSize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWMPNodeRealEstateImpl).SetRects(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWMPNodeRealEstateImpl).GetRects(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IWMPNodeRealEstateImpl).SetWindowless(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPNodeRealEstateImpl).GetWindowless(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IWMPNodeRealEstateImpl).SetFullScreen(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPNodeRealEstateImpl).GetFullScreen(a0) } },
            ))
        }
    }
}

private fun abiIWMPNodeRealEstateHost_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPNodeRealEstateHost_4(self: COpaquePointer?, a0: Int): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class IWMPNodeRealEstateHost(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnDesiredSizeChange(pSize: CPointer<*>?): Int = checkHresult(abiIWMPNodeRealEstateHost_3(ptr, pSize))
    fun OnDesiredSizeChange(pSize: CValuesRef<*>?): Int = memScoped { OnDesiredSizeChange(pSize?.getPointer(this)) }
    fun OnFullScreenTransition(fFullScreen: Int): Int = checkHresult(abiIWMPNodeRealEstateHost_4(ptr, fFullScreen))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1491087du, 0x2c6bu, 0x44c8u, 0xb019b3c929d2ada9uL)
    }
}

interface IWMPNodeRealEstateHostImpl {
    fun OnDesiredSizeChange(pSize: COpaquePointer?): Int
    fun OnFullScreenTransition(fFullScreen: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1491087du, 0x2c6bu, 0x44c8u, 0xb019b3c929d2ada9uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x1491087du, 0x2c6bu, 0x44c8u, 0xb019b3c929d2ada9uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPNodeRealEstateHostImpl).OnDesiredSizeChange(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IWMPNodeRealEstateHostImpl).OnFullScreenTransition(a0) } },
            ))
        }
    }
}

private fun abiIWMPNodeWindowed_3(self: COpaquePointer?, a0: Long): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIWMPNodeWindowed_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IWMPNodeWindowed(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetOwnerWindow(hwnd: Long): Int = checkHresult(abiIWMPNodeWindowed_3(ptr, hwnd))
    fun GetOwnerWindow(phwnd: CPointer<*>?): Int = checkHresult(abiIWMPNodeWindowed_4(ptr, phwnd))
    fun GetOwnerWindow(phwnd: CValuesRef<*>?): Int = memScoped { GetOwnerWindow(phwnd?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x96740bfau, 0xc56au, 0x45d1u, 0xa3a4762914d4ade9uL)
    }
}

interface IWMPNodeWindowedImpl {
    fun SetOwnerWindow(hwnd: Long): Int
    fun GetOwnerWindow(phwnd: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x96740bfau, 0xc56au, 0x45d1u, 0xa3a4762914d4ade9uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x96740bfau, 0xc56au, 0x45d1u, 0xa3a4762914d4ade9uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Long -> implemented(self) { (it as IWMPNodeWindowedImpl).SetOwnerWindow(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPNodeWindowedImpl).GetOwnerWindow(a0) } },
            ))
        }
    }
}

private fun abiIWMPNodeWindowedHost_3(self: COpaquePointer?, a0: UInt, a1: ULong, a2: Long, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toLong(), a2, address(a3), address(a4))

open class IWMPNodeWindowedHost(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnWindowMessageFromRenderer(uMsg: UInt, wparam: ULong, lparam: Long, plRet: CPointer<*>?, pfHandled: CPointer<*>?): Int = checkHresult(abiIWMPNodeWindowedHost_3(ptr, uMsg, wparam, lparam, plRet, pfHandled))
    fun OnWindowMessageFromRenderer(uMsg: UInt, wparam: ULong, lparam: Long, plRet: CValuesRef<*>?, pfHandled: CValuesRef<*>?): Int = memScoped { OnWindowMessageFromRenderer(uMsg, wparam, lparam, plRet?.getPointer(this), pfHandled?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa300415au, 0x54aau, 0x4081u, 0xadbf3b13610d8958uL)
    }
}

interface IWMPNodeWindowedHostImpl {
    fun OnWindowMessageFromRenderer(uMsg: UInt, wparam: ULong, lparam: Long, plRet: COpaquePointer?, pfHandled: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa300415au, 0x54aau, 0x4081u, 0xadbf3b13610d8958uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa300415au, 0x54aau, 0x4081u, 0xadbf3b13610d8958uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: ULong, a2: Long, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IWMPNodeWindowedHostImpl).OnWindowMessageFromRenderer(a0, a1, a2, a3, a4) } },
            ))
        }
    }
}

private fun abiIWMPNodeWindowless_4(self: COpaquePointer?, a0: Long, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1))

open class IWMPNodeWindowless(ptr: COpaquePointer) : IWMPWindowMessageSink(ptr) {
    fun OnDraw(hdc: Long, prcDraw: CPointer<*>?): Int = checkHresult(abiIWMPNodeWindowless_4(ptr, hdc, prcDraw))
    fun OnDraw(hdc: Long, prcDraw: CValuesRef<*>?): Int = memScoped { OnDraw(hdc, prcDraw?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9b9199adu, 0x780cu, 0x4edau, 0xb816261eba5d1575uL)
    }
}

interface IWMPNodeWindowlessImpl : IWMPWindowMessageSinkImpl {
    fun OnDraw(hdc: Long, prcDraw: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9b9199adu, 0x780cu, 0x4edau, 0xb816261eba5d1575uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x9b9199adu, 0x780cu, 0x4edau, 0xb816261eba5d1575uL), guidOf(0x3a0daa30u, 0x908du, 0x4789u, 0xba87aed879b5c49buL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: ULong, a2: Long, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IWMPNodeWindowlessImpl).OnWindowMessage(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Long, a1: COpaquePointer? -> implemented(self) { (it as IWMPNodeWindowlessImpl).OnDraw(a0, a1) } },
            ))
        }
    }
}

private fun abiIWMPNodeWindowlessHost_3(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

open class IWMPNodeWindowlessHost(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun InvalidateRect(prc: CPointer<*>?, fErase: Int): Int = checkHresult(abiIWMPNodeWindowlessHost_3(ptr, prc, fErase))
    fun InvalidateRect(prc: CValuesRef<*>?, fErase: Int): Int = memScoped { InvalidateRect(prc?.getPointer(this), fErase) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbe7017c6u, 0xce34u, 0x4901u, 0x8106770381aa6e3euL)
    }
}

interface IWMPNodeWindowlessHostImpl {
    fun InvalidateRect(prc: COpaquePointer?, fErase: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbe7017c6u, 0xce34u, 0x4901u, 0x8106770381aa6e3euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xbe7017c6u, 0xce34u, 0x4901u, 0x8106770381aa6e3euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IWMPNodeWindowlessHostImpl).InvalidateRect(a0, a1) } },
            ))
        }
    }
}

private fun abiIWMPPlayer_28(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPPlayer_29(self: COpaquePointer?, a0: Short): Int = method(self, 29).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIWMPPlayer_30(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPPlayer_31(self: COpaquePointer?, a0: Short): Int = method(self, 31).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIWMPPlayer_32(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 32).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPPlayer_33(self: COpaquePointer?, a0: Short): Int = method(self, 33).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIWMPPlayer_34(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 34).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPPlayer_35(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 35).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IWMPPlayer(ptr: COpaquePointer) : IWMPCore(ptr) {
    fun get_enabled(pbEnabled: CPointer<*>?): Int = checkHresult(abiIWMPPlayer_28(ptr, pbEnabled))
    fun get_enabled(pbEnabled: CValuesRef<*>?): Int = memScoped { get_enabled(pbEnabled?.getPointer(this)) }
    fun put_enabled(bEnabled: Short): Int = checkHresult(abiIWMPPlayer_29(ptr, bEnabled))
    fun get_fullScreen(pbFullScreen: CPointer<*>?): Int = checkHresult(abiIWMPPlayer_30(ptr, pbFullScreen))
    fun get_fullScreen(pbFullScreen: CValuesRef<*>?): Int = memScoped { get_fullScreen(pbFullScreen?.getPointer(this)) }
    fun put_fullScreen(bFullScreen: Short): Int = checkHresult(abiIWMPPlayer_31(ptr, bFullScreen))
    fun get_enableContextMenu(pbEnableContextMenu: CPointer<*>?): Int = checkHresult(abiIWMPPlayer_32(ptr, pbEnableContextMenu))
    fun get_enableContextMenu(pbEnableContextMenu: CValuesRef<*>?): Int = memScoped { get_enableContextMenu(pbEnableContextMenu?.getPointer(this)) }
    fun put_enableContextMenu(bEnableContextMenu: Short): Int = checkHresult(abiIWMPPlayer_33(ptr, bEnableContextMenu))
    fun put_uiMode(bstrMode: CPointer<*>?): Int = checkHresult(abiIWMPPlayer_34(ptr, bstrMode))
    fun put_uiMode(bstrMode: CValuesRef<*>?): Int = memScoped { put_uiMode(bstrMode?.getPointer(this)) }
    fun get_uiMode(pbstrMode: CPointer<*>?): Int = checkHresult(abiIWMPPlayer_35(ptr, pbstrMode))
    fun get_uiMode(pbstrMode: CValuesRef<*>?): Int = memScoped { get_uiMode(pbstrMode?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6bf52a4fu, 0x394au, 0x11d3u, 0xb15300c04f79faa6uL)
    }
}

interface IWMPPlayerImpl : IWMPCoreImpl {
    fun get_enabled(pbEnabled: COpaquePointer?): Int
    fun put_enabled(bEnabled: Short): Int
    fun get_fullScreen(pbFullScreen: COpaquePointer?): Int
    fun put_fullScreen(bFullScreen: Short): Int
    fun get_enableContextMenu(pbEnableContextMenu: COpaquePointer?): Int
    fun put_enableContextMenu(bEnableContextMenu: Short): Int
    fun put_uiMode(bstrMode: COpaquePointer?): Int
    fun get_uiMode(pbstrMode: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6bf52a4fu, 0x394au, 0x11d3u, 0xb15300c04f79faa6uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x6bf52a4fu, 0x394au, 0x11d3u, 0xb15300c04f79faa6uL), guidOf(0xd84cca99u, 0xcce2u, 0x11d2u, 0x9ecc0000f8085981uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPPlayerImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IWMPPlayerImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IWMPPlayerImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IWMPPlayerImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMPPlayerImpl).close() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPPlayerImpl).get_URL(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPPlayerImpl).put_URL(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPPlayerImpl).get_openState(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPPlayerImpl).get_playState(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPPlayerImpl).get_controls(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPPlayerImpl).get_settings(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPPlayerImpl).get_currentMedia(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPPlayerImpl).put_currentMedia(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPPlayerImpl).get_mediaCollection(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPPlayerImpl).get_playlistCollection(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPPlayerImpl).get_versionInfo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPPlayerImpl).launchURL(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPPlayerImpl).get_network(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPPlayerImpl).get_currentPlaylist(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPPlayerImpl).put_currentPlaylist(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPPlayerImpl).get_cdromCollection(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPPlayerImpl).get_closedCaption(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPPlayerImpl).get_isOnline(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPPlayerImpl).get_error(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPPlayerImpl).get_status(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPPlayerImpl).get_enabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IWMPPlayerImpl).put_enabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPPlayerImpl).get_fullScreen(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IWMPPlayerImpl).put_fullScreen(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPPlayerImpl).get_enableContextMenu(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IWMPPlayerImpl).put_enableContextMenu(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPPlayerImpl).put_uiMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPPlayerImpl).get_uiMode(a0) } },
            ))
        }
    }
}

private fun abiIWMPPlayer2_28(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPPlayer2_29(self: COpaquePointer?, a0: Short): Int = method(self, 29).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIWMPPlayer2_30(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPPlayer2_31(self: COpaquePointer?, a0: Short): Int = method(self, 31).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIWMPPlayer2_32(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 32).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPPlayer2_33(self: COpaquePointer?, a0: Short): Int = method(self, 33).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIWMPPlayer2_34(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 34).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPPlayer2_35(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 35).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPPlayer2_36(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 36).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPPlayer2_37(self: COpaquePointer?, a0: Short): Int = method(self, 37).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIWMPPlayer2_38(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 38).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPPlayer2_39(self: COpaquePointer?, a0: Short): Int = method(self, 39).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class IWMPPlayer2(ptr: COpaquePointer) : IWMPCore(ptr) {
    fun get_enabled(pbEnabled: CPointer<*>?): Int = checkHresult(abiIWMPPlayer2_28(ptr, pbEnabled))
    fun get_enabled(pbEnabled: CValuesRef<*>?): Int = memScoped { get_enabled(pbEnabled?.getPointer(this)) }
    fun put_enabled(bEnabled: Short): Int = checkHresult(abiIWMPPlayer2_29(ptr, bEnabled))
    fun get_fullScreen(pbFullScreen: CPointer<*>?): Int = checkHresult(abiIWMPPlayer2_30(ptr, pbFullScreen))
    fun get_fullScreen(pbFullScreen: CValuesRef<*>?): Int = memScoped { get_fullScreen(pbFullScreen?.getPointer(this)) }
    fun put_fullScreen(bFullScreen: Short): Int = checkHresult(abiIWMPPlayer2_31(ptr, bFullScreen))
    fun get_enableContextMenu(pbEnableContextMenu: CPointer<*>?): Int = checkHresult(abiIWMPPlayer2_32(ptr, pbEnableContextMenu))
    fun get_enableContextMenu(pbEnableContextMenu: CValuesRef<*>?): Int = memScoped { get_enableContextMenu(pbEnableContextMenu?.getPointer(this)) }
    fun put_enableContextMenu(bEnableContextMenu: Short): Int = checkHresult(abiIWMPPlayer2_33(ptr, bEnableContextMenu))
    fun put_uiMode(bstrMode: CPointer<*>?): Int = checkHresult(abiIWMPPlayer2_34(ptr, bstrMode))
    fun put_uiMode(bstrMode: CValuesRef<*>?): Int = memScoped { put_uiMode(bstrMode?.getPointer(this)) }
    fun get_uiMode(pbstrMode: CPointer<*>?): Int = checkHresult(abiIWMPPlayer2_35(ptr, pbstrMode))
    fun get_uiMode(pbstrMode: CValuesRef<*>?): Int = memScoped { get_uiMode(pbstrMode?.getPointer(this)) }
    fun get_stretchToFit(pbEnabled: CPointer<*>?): Int = checkHresult(abiIWMPPlayer2_36(ptr, pbEnabled))
    fun get_stretchToFit(pbEnabled: CValuesRef<*>?): Int = memScoped { get_stretchToFit(pbEnabled?.getPointer(this)) }
    fun put_stretchToFit(bEnabled: Short): Int = checkHresult(abiIWMPPlayer2_37(ptr, bEnabled))
    fun get_windowlessVideo(pbEnabled: CPointer<*>?): Int = checkHresult(abiIWMPPlayer2_38(ptr, pbEnabled))
    fun get_windowlessVideo(pbEnabled: CValuesRef<*>?): Int = memScoped { get_windowlessVideo(pbEnabled?.getPointer(this)) }
    fun put_windowlessVideo(bEnabled: Short): Int = checkHresult(abiIWMPPlayer2_39(ptr, bEnabled))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe6b01d1u, 0xd407u, 0x4c85u, 0xbf5f1c01f6150280uL)
    }
}

interface IWMPPlayer2Impl : IWMPCoreImpl {
    fun get_enabled(pbEnabled: COpaquePointer?): Int
    fun put_enabled(bEnabled: Short): Int
    fun get_fullScreen(pbFullScreen: COpaquePointer?): Int
    fun put_fullScreen(bFullScreen: Short): Int
    fun get_enableContextMenu(pbEnableContextMenu: COpaquePointer?): Int
    fun put_enableContextMenu(bEnableContextMenu: Short): Int
    fun put_uiMode(bstrMode: COpaquePointer?): Int
    fun get_uiMode(pbstrMode: COpaquePointer?): Int
    fun get_stretchToFit(pbEnabled: COpaquePointer?): Int
    fun put_stretchToFit(bEnabled: Short): Int
    fun get_windowlessVideo(pbEnabled: COpaquePointer?): Int
    fun put_windowlessVideo(bEnabled: Short): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe6b01d1u, 0xd407u, 0x4c85u, 0xbf5f1c01f6150280uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xe6b01d1u, 0xd407u, 0x4c85u, 0xbf5f1c01f6150280uL), guidOf(0xd84cca99u, 0xcce2u, 0x11d2u, 0x9ecc0000f8085981uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPPlayer2Impl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IWMPPlayer2Impl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IWMPPlayer2Impl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IWMPPlayer2Impl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMPPlayer2Impl).close() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPPlayer2Impl).get_URL(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPPlayer2Impl).put_URL(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPPlayer2Impl).get_openState(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPPlayer2Impl).get_playState(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPPlayer2Impl).get_controls(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPPlayer2Impl).get_settings(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPPlayer2Impl).get_currentMedia(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPPlayer2Impl).put_currentMedia(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPPlayer2Impl).get_mediaCollection(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPPlayer2Impl).get_playlistCollection(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPPlayer2Impl).get_versionInfo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPPlayer2Impl).launchURL(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPPlayer2Impl).get_network(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPPlayer2Impl).get_currentPlaylist(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPPlayer2Impl).put_currentPlaylist(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPPlayer2Impl).get_cdromCollection(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPPlayer2Impl).get_closedCaption(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPPlayer2Impl).get_isOnline(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPPlayer2Impl).get_error(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPPlayer2Impl).get_status(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPPlayer2Impl).get_enabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IWMPPlayer2Impl).put_enabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPPlayer2Impl).get_fullScreen(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IWMPPlayer2Impl).put_fullScreen(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPPlayer2Impl).get_enableContextMenu(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IWMPPlayer2Impl).put_enableContextMenu(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPPlayer2Impl).put_uiMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPPlayer2Impl).get_uiMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPPlayer2Impl).get_stretchToFit(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IWMPPlayer2Impl).put_stretchToFit(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPPlayer2Impl).get_windowlessVideo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IWMPPlayer2Impl).put_windowlessVideo(a0) } },
            ))
        }
    }
}

private fun abiIWMPPlayer3_29(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPPlayer3_30(self: COpaquePointer?, a0: Short): Int = method(self, 30).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIWMPPlayer3_31(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPPlayer3_32(self: COpaquePointer?, a0: Short): Int = method(self, 32).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIWMPPlayer3_33(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 33).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPPlayer3_34(self: COpaquePointer?, a0: Short): Int = method(self, 34).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIWMPPlayer3_35(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 35).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPPlayer3_36(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 36).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPPlayer3_37(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 37).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPPlayer3_38(self: COpaquePointer?, a0: Short): Int = method(self, 38).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIWMPPlayer3_39(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 39).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPPlayer3_40(self: COpaquePointer?, a0: Short): Int = method(self, 40).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class IWMPPlayer3(ptr: COpaquePointer) : IWMPCore2(ptr) {
    fun get_enabled(pbEnabled: CPointer<*>?): Int = checkHresult(abiIWMPPlayer3_29(ptr, pbEnabled))
    fun get_enabled(pbEnabled: CValuesRef<*>?): Int = memScoped { get_enabled(pbEnabled?.getPointer(this)) }
    fun put_enabled(bEnabled: Short): Int = checkHresult(abiIWMPPlayer3_30(ptr, bEnabled))
    fun get_fullScreen(pbFullScreen: CPointer<*>?): Int = checkHresult(abiIWMPPlayer3_31(ptr, pbFullScreen))
    fun get_fullScreen(pbFullScreen: CValuesRef<*>?): Int = memScoped { get_fullScreen(pbFullScreen?.getPointer(this)) }
    fun put_fullScreen(bFullScreen: Short): Int = checkHresult(abiIWMPPlayer3_32(ptr, bFullScreen))
    fun get_enableContextMenu(pbEnableContextMenu: CPointer<*>?): Int = checkHresult(abiIWMPPlayer3_33(ptr, pbEnableContextMenu))
    fun get_enableContextMenu(pbEnableContextMenu: CValuesRef<*>?): Int = memScoped { get_enableContextMenu(pbEnableContextMenu?.getPointer(this)) }
    fun put_enableContextMenu(bEnableContextMenu: Short): Int = checkHresult(abiIWMPPlayer3_34(ptr, bEnableContextMenu))
    fun put_uiMode(bstrMode: CPointer<*>?): Int = checkHresult(abiIWMPPlayer3_35(ptr, bstrMode))
    fun put_uiMode(bstrMode: CValuesRef<*>?): Int = memScoped { put_uiMode(bstrMode?.getPointer(this)) }
    fun get_uiMode(pbstrMode: CPointer<*>?): Int = checkHresult(abiIWMPPlayer3_36(ptr, pbstrMode))
    fun get_uiMode(pbstrMode: CValuesRef<*>?): Int = memScoped { get_uiMode(pbstrMode?.getPointer(this)) }
    fun get_stretchToFit(pbEnabled: CPointer<*>?): Int = checkHresult(abiIWMPPlayer3_37(ptr, pbEnabled))
    fun get_stretchToFit(pbEnabled: CValuesRef<*>?): Int = memScoped { get_stretchToFit(pbEnabled?.getPointer(this)) }
    fun put_stretchToFit(bEnabled: Short): Int = checkHresult(abiIWMPPlayer3_38(ptr, bEnabled))
    fun get_windowlessVideo(pbEnabled: CPointer<*>?): Int = checkHresult(abiIWMPPlayer3_39(ptr, pbEnabled))
    fun get_windowlessVideo(pbEnabled: CValuesRef<*>?): Int = memScoped { get_windowlessVideo(pbEnabled?.getPointer(this)) }
    fun put_windowlessVideo(bEnabled: Short): Int = checkHresult(abiIWMPPlayer3_40(ptr, bEnabled))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x54062b68u, 0x52au, 0x4c25u, 0xa39f8b63346511d4uL)
    }
}

interface IWMPPlayer3Impl : IWMPCore2Impl {
    fun get_enabled(pbEnabled: COpaquePointer?): Int
    fun put_enabled(bEnabled: Short): Int
    fun get_fullScreen(pbFullScreen: COpaquePointer?): Int
    fun put_fullScreen(bFullScreen: Short): Int
    fun get_enableContextMenu(pbEnableContextMenu: COpaquePointer?): Int
    fun put_enableContextMenu(bEnableContextMenu: Short): Int
    fun put_uiMode(bstrMode: COpaquePointer?): Int
    fun get_uiMode(pbstrMode: COpaquePointer?): Int
    fun get_stretchToFit(pbEnabled: COpaquePointer?): Int
    fun put_stretchToFit(bEnabled: Short): Int
    fun get_windowlessVideo(pbEnabled: COpaquePointer?): Int
    fun put_windowlessVideo(bEnabled: Short): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x54062b68u, 0x52au, 0x4c25u, 0xa39f8b63346511d4uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x54062b68u, 0x52au, 0x4c25u, 0xa39f8b63346511d4uL), guidOf(0xbc17e5b7u, 0x7561u, 0x4c18u, 0xbb9017d485775659uL), guidOf(0xd84cca99u, 0xcce2u, 0x11d2u, 0x9ecc0000f8085981uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPPlayer3Impl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IWMPPlayer3Impl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IWMPPlayer3Impl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IWMPPlayer3Impl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMPPlayer3Impl).close() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPPlayer3Impl).get_URL(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPPlayer3Impl).put_URL(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPPlayer3Impl).get_openState(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPPlayer3Impl).get_playState(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPPlayer3Impl).get_controls(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPPlayer3Impl).get_settings(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPPlayer3Impl).get_currentMedia(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPPlayer3Impl).put_currentMedia(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPPlayer3Impl).get_mediaCollection(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPPlayer3Impl).get_playlistCollection(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPPlayer3Impl).get_versionInfo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPPlayer3Impl).launchURL(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPPlayer3Impl).get_network(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPPlayer3Impl).get_currentPlaylist(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPPlayer3Impl).put_currentPlaylist(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPPlayer3Impl).get_cdromCollection(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPPlayer3Impl).get_closedCaption(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPPlayer3Impl).get_isOnline(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPPlayer3Impl).get_error(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPPlayer3Impl).get_status(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPPlayer3Impl).get_dvd(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPPlayer3Impl).get_enabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IWMPPlayer3Impl).put_enabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPPlayer3Impl).get_fullScreen(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IWMPPlayer3Impl).put_fullScreen(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPPlayer3Impl).get_enableContextMenu(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IWMPPlayer3Impl).put_enableContextMenu(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPPlayer3Impl).put_uiMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPPlayer3Impl).get_uiMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPPlayer3Impl).get_stretchToFit(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IWMPPlayer3Impl).put_stretchToFit(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPPlayer3Impl).get_windowlessVideo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IWMPPlayer3Impl).put_windowlessVideo(a0) } },
            ))
        }
    }
}

private fun abiIWMPPlayer4_31(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPPlayer4_32(self: COpaquePointer?, a0: Short): Int = method(self, 32).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIWMPPlayer4_33(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 33).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPPlayer4_34(self: COpaquePointer?, a0: Short): Int = method(self, 34).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIWMPPlayer4_35(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 35).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPPlayer4_36(self: COpaquePointer?, a0: Short): Int = method(self, 36).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIWMPPlayer4_37(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 37).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPPlayer4_38(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 38).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPPlayer4_39(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 39).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPPlayer4_40(self: COpaquePointer?, a0: Short): Int = method(self, 40).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIWMPPlayer4_41(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 41).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPPlayer4_42(self: COpaquePointer?, a0: Short): Int = method(self, 42).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIWMPPlayer4_43(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 43).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPPlayer4_44(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 44).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPPlayer4_45(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 45).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IWMPPlayer4(ptr: COpaquePointer) : IWMPCore3(ptr) {
    fun get_enabled(pbEnabled: CPointer<*>?): Int = checkHresult(abiIWMPPlayer4_31(ptr, pbEnabled))
    fun get_enabled(pbEnabled: CValuesRef<*>?): Int = memScoped { get_enabled(pbEnabled?.getPointer(this)) }
    fun put_enabled(bEnabled: Short): Int = checkHresult(abiIWMPPlayer4_32(ptr, bEnabled))
    fun get_fullScreen(pbFullScreen: CPointer<*>?): Int = checkHresult(abiIWMPPlayer4_33(ptr, pbFullScreen))
    fun get_fullScreen(pbFullScreen: CValuesRef<*>?): Int = memScoped { get_fullScreen(pbFullScreen?.getPointer(this)) }
    fun put_fullScreen(bFullScreen: Short): Int = checkHresult(abiIWMPPlayer4_34(ptr, bFullScreen))
    fun get_enableContextMenu(pbEnableContextMenu: CPointer<*>?): Int = checkHresult(abiIWMPPlayer4_35(ptr, pbEnableContextMenu))
    fun get_enableContextMenu(pbEnableContextMenu: CValuesRef<*>?): Int = memScoped { get_enableContextMenu(pbEnableContextMenu?.getPointer(this)) }
    fun put_enableContextMenu(bEnableContextMenu: Short): Int = checkHresult(abiIWMPPlayer4_36(ptr, bEnableContextMenu))
    fun put_uiMode(bstrMode: CPointer<*>?): Int = checkHresult(abiIWMPPlayer4_37(ptr, bstrMode))
    fun put_uiMode(bstrMode: CValuesRef<*>?): Int = memScoped { put_uiMode(bstrMode?.getPointer(this)) }
    fun get_uiMode(pbstrMode: CPointer<*>?): Int = checkHresult(abiIWMPPlayer4_38(ptr, pbstrMode))
    fun get_uiMode(pbstrMode: CValuesRef<*>?): Int = memScoped { get_uiMode(pbstrMode?.getPointer(this)) }
    fun get_stretchToFit(pbEnabled: CPointer<*>?): Int = checkHresult(abiIWMPPlayer4_39(ptr, pbEnabled))
    fun get_stretchToFit(pbEnabled: CValuesRef<*>?): Int = memScoped { get_stretchToFit(pbEnabled?.getPointer(this)) }
    fun put_stretchToFit(bEnabled: Short): Int = checkHresult(abiIWMPPlayer4_40(ptr, bEnabled))
    fun get_windowlessVideo(pbEnabled: CPointer<*>?): Int = checkHresult(abiIWMPPlayer4_41(ptr, pbEnabled))
    fun get_windowlessVideo(pbEnabled: CValuesRef<*>?): Int = memScoped { get_windowlessVideo(pbEnabled?.getPointer(this)) }
    fun put_windowlessVideo(bEnabled: Short): Int = checkHresult(abiIWMPPlayer4_42(ptr, bEnabled))
    fun get_isRemote(pvarfIsRemote: CPointer<*>?): Int = checkHresult(abiIWMPPlayer4_43(ptr, pvarfIsRemote))
    fun get_isRemote(pvarfIsRemote: CValuesRef<*>?): Int = memScoped { get_isRemote(pvarfIsRemote?.getPointer(this)) }
    fun get_playerApplication(ppIWMPPlayerApplication: CPointer<*>?): Int = checkHresult(abiIWMPPlayer4_44(ptr, ppIWMPPlayerApplication))
    fun get_playerApplication(ppIWMPPlayerApplication: CValuesRef<*>?): Int = memScoped { get_playerApplication(ppIWMPPlayerApplication?.getPointer(this)) }
    fun openPlayer(bstrURL: CPointer<*>?): Int = checkHresult(abiIWMPPlayer4_45(ptr, bstrURL))
    fun openPlayer(bstrURL: CValuesRef<*>?): Int = memScoped { openPlayer(bstrURL?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6c497d62u, 0x8919u, 0x413cu, 0x82dbe935fb3ec584uL)
    }
}

interface IWMPPlayer4Impl : IWMPCore3Impl {
    fun get_enabled(pbEnabled: COpaquePointer?): Int
    fun put_enabled(bEnabled: Short): Int
    fun get_fullScreen(pbFullScreen: COpaquePointer?): Int
    fun put_fullScreen(bFullScreen: Short): Int
    fun get_enableContextMenu(pbEnableContextMenu: COpaquePointer?): Int
    fun put_enableContextMenu(bEnableContextMenu: Short): Int
    fun put_uiMode(bstrMode: COpaquePointer?): Int
    fun get_uiMode(pbstrMode: COpaquePointer?): Int
    fun get_stretchToFit(pbEnabled: COpaquePointer?): Int
    fun put_stretchToFit(bEnabled: Short): Int
    fun get_windowlessVideo(pbEnabled: COpaquePointer?): Int
    fun put_windowlessVideo(bEnabled: Short): Int
    fun get_isRemote(pvarfIsRemote: COpaquePointer?): Int
    fun get_playerApplication(ppIWMPPlayerApplication: COpaquePointer?): Int
    fun openPlayer(bstrURL: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6c497d62u, 0x8919u, 0x413cu, 0x82dbe935fb3ec584uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x6c497d62u, 0x8919u, 0x413cu, 0x82dbe935fb3ec584uL), guidOf(0x7587c667u, 0x628fu, 0x499fu, 0x88e76a6f4e888464uL), guidOf(0xbc17e5b7u, 0x7561u, 0x4c18u, 0xbb9017d485775659uL), guidOf(0xd84cca99u, 0xcce2u, 0x11d2u, 0x9ecc0000f8085981uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPPlayer4Impl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IWMPPlayer4Impl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IWMPPlayer4Impl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IWMPPlayer4Impl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMPPlayer4Impl).close() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPPlayer4Impl).get_URL(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPPlayer4Impl).put_URL(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPPlayer4Impl).get_openState(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPPlayer4Impl).get_playState(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPPlayer4Impl).get_controls(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPPlayer4Impl).get_settings(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPPlayer4Impl).get_currentMedia(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPPlayer4Impl).put_currentMedia(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPPlayer4Impl).get_mediaCollection(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPPlayer4Impl).get_playlistCollection(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPPlayer4Impl).get_versionInfo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPPlayer4Impl).launchURL(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPPlayer4Impl).get_network(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPPlayer4Impl).get_currentPlaylist(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPPlayer4Impl).put_currentPlaylist(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPPlayer4Impl).get_cdromCollection(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPPlayer4Impl).get_closedCaption(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPPlayer4Impl).get_isOnline(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPPlayer4Impl).get_error(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPPlayer4Impl).get_status(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPPlayer4Impl).get_dvd(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWMPPlayer4Impl).newPlaylist(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMPPlayer4Impl).newMedia(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPPlayer4Impl).get_enabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IWMPPlayer4Impl).put_enabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPPlayer4Impl).get_fullScreen(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IWMPPlayer4Impl).put_fullScreen(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPPlayer4Impl).get_enableContextMenu(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IWMPPlayer4Impl).put_enableContextMenu(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPPlayer4Impl).put_uiMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPPlayer4Impl).get_uiMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPPlayer4Impl).get_stretchToFit(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IWMPPlayer4Impl).put_stretchToFit(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPPlayer4Impl).get_windowlessVideo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IWMPPlayer4Impl).put_windowlessVideo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPPlayer4Impl).get_isRemote(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPPlayer4Impl).get_playerApplication(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPPlayer4Impl).openPlayer(a0) } },
            ))
        }
    }
}

private fun abiIWMPPlayerApplication_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWMPPlayerApplication_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWMPPlayerApplication_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPPlayerApplication_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IWMPPlayerApplication(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun switchToPlayerApplication(): Int = checkHresult(abiIWMPPlayerApplication_7(ptr))
    fun switchToControl(): Int = checkHresult(abiIWMPPlayerApplication_8(ptr))
    fun get_playerDocked(pbPlayerDocked: CPointer<*>?): Int = checkHresult(abiIWMPPlayerApplication_9(ptr, pbPlayerDocked))
    fun get_playerDocked(pbPlayerDocked: CValuesRef<*>?): Int = memScoped { get_playerDocked(pbPlayerDocked?.getPointer(this)) }
    fun get_hasDisplay(pbHasDisplay: CPointer<*>?): Int = checkHresult(abiIWMPPlayerApplication_10(ptr, pbHasDisplay))
    fun get_hasDisplay(pbHasDisplay: CValuesRef<*>?): Int = memScoped { get_hasDisplay(pbHasDisplay?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x40897764u, 0xceabu, 0x47beu, 0xad4a8e28537f9bbfuL)
    }
}

interface IWMPPlayerApplicationImpl : windows.win32.system.com.IDispatchImpl {
    fun switchToPlayerApplication(): Int
    fun switchToControl(): Int
    fun get_playerDocked(pbPlayerDocked: COpaquePointer?): Int
    fun get_hasDisplay(pbHasDisplay: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x40897764u, 0xceabu, 0x47beu, 0xad4a8e28537f9bbfuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x40897764u, 0xceabu, 0x47beu, 0xad4a8e28537f9bbfuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPPlayerApplicationImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IWMPPlayerApplicationImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IWMPPlayerApplicationImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IWMPPlayerApplicationImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMPPlayerApplicationImpl).switchToPlayerApplication() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMPPlayerApplicationImpl).switchToControl() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPPlayerApplicationImpl).get_playerDocked(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPPlayerApplicationImpl).get_hasDisplay(a0) } },
            ))
        }
    }
}

private fun abiIWMPPlayerServices_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPPlayerServices_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPPlayerServices_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

open class IWMPPlayerServices(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun activateUIPlugin(bstrPlugin: CPointer<*>?): Int = checkHresult(abiIWMPPlayerServices_3(ptr, bstrPlugin))
    fun activateUIPlugin(bstrPlugin: CValuesRef<*>?): Int = memScoped { activateUIPlugin(bstrPlugin?.getPointer(this)) }
    fun setTaskPane(bstrTaskPane: CPointer<*>?): Int = checkHresult(abiIWMPPlayerServices_4(ptr, bstrTaskPane))
    fun setTaskPane(bstrTaskPane: CValuesRef<*>?): Int = memScoped { setTaskPane(bstrTaskPane?.getPointer(this)) }
    fun setTaskPaneURL(bstrTaskPane: CPointer<*>?, bstrURL: CPointer<*>?, bstrFriendlyName: CPointer<*>?): Int = checkHresult(abiIWMPPlayerServices_5(ptr, bstrTaskPane, bstrURL, bstrFriendlyName))
    fun setTaskPaneURL(bstrTaskPane: CValuesRef<*>?, bstrURL: CValuesRef<*>?, bstrFriendlyName: CValuesRef<*>?): Int = memScoped { setTaskPaneURL(bstrTaskPane?.getPointer(this), bstrURL?.getPointer(this), bstrFriendlyName?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1d01fbdbu, 0xade2u, 0x4c8du, 0x9842c190b95c3306uL)
    }
}

interface IWMPPlayerServicesImpl {
    fun activateUIPlugin(bstrPlugin: COpaquePointer?): Int
    fun setTaskPane(bstrTaskPane: COpaquePointer?): Int
    fun setTaskPaneURL(bstrTaskPane: COpaquePointer?, bstrURL: COpaquePointer?, bstrFriendlyName: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1d01fbdbu, 0xade2u, 0x4c8du, 0x9842c190b95c3306uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x1d01fbdbu, 0xade2u, 0x4c8du, 0x9842c190b95c3306uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPPlayerServicesImpl).activateUIPlugin(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPPlayerServicesImpl).setTaskPane(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWMPPlayerServicesImpl).setTaskPaneURL(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIWMPPlayerServices2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IWMPPlayerServices2(ptr: COpaquePointer) : IWMPPlayerServices(ptr) {
    fun setBackgroundProcessingPriority(bstrPriority: CPointer<*>?): Int = checkHresult(abiIWMPPlayerServices2_6(ptr, bstrPriority))
    fun setBackgroundProcessingPriority(bstrPriority: CValuesRef<*>?): Int = memScoped { setBackgroundProcessingPriority(bstrPriority?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1bb1592fu, 0xf040u, 0x418au, 0x9f7117c7512b4d70uL)
    }
}

interface IWMPPlayerServices2Impl : IWMPPlayerServicesImpl {
    fun setBackgroundProcessingPriority(bstrPriority: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1bb1592fu, 0xf040u, 0x418au, 0x9f7117c7512b4d70uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x1bb1592fu, 0xf040u, 0x418au, 0x9f7117c7512b4d70uL), guidOf(0x1d01fbdbu, 0xade2u, 0x4c8du, 0x9842c190b95c3306uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPPlayerServices2Impl).activateUIPlugin(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPPlayerServices2Impl).setTaskPane(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWMPPlayerServices2Impl).setTaskPaneURL(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPPlayerServices2Impl).setBackgroundProcessingPriority(a0) } },
            ))
        }
    }
}

private fun abiIWMPPlaylist_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPPlaylist_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPPlaylist_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPPlaylist_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPPlaylist_11(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIWMPPlaylist_12(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIWMPPlaylist_13(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWMPPlaylist_14(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWMPPlaylist_15(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWMPPlaylist_16(self: COpaquePointer?): Int = method(self, 16).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWMPPlaylist_17(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIWMPPlaylist_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPPlaylist_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPPlaylist_20(self: COpaquePointer?, a0: Int, a1: Int): Int = method(self, 20).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1)

open class IWMPPlaylist(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_count(plCount: CPointer<*>?): Int = checkHresult(abiIWMPPlaylist_7(ptr, plCount))
    fun get_count(plCount: CValuesRef<*>?): Int = memScoped { get_count(plCount?.getPointer(this)) }
    fun get_name(pbstrName: CPointer<*>?): Int = checkHresult(abiIWMPPlaylist_8(ptr, pbstrName))
    fun get_name(pbstrName: CValuesRef<*>?): Int = memScoped { get_name(pbstrName?.getPointer(this)) }
    fun put_name(bstrName: CPointer<*>?): Int = checkHresult(abiIWMPPlaylist_9(ptr, bstrName))
    fun put_name(bstrName: CValuesRef<*>?): Int = memScoped { put_name(bstrName?.getPointer(this)) }
    fun get_attributeCount(plCount: CPointer<*>?): Int = checkHresult(abiIWMPPlaylist_10(ptr, plCount))
    fun get_attributeCount(plCount: CValuesRef<*>?): Int = memScoped { get_attributeCount(plCount?.getPointer(this)) }
    fun get_attributeName(lIndex: Int, pbstrAttributeName: CPointer<*>?): Int = checkHresult(abiIWMPPlaylist_11(ptr, lIndex, pbstrAttributeName))
    fun get_attributeName(lIndex: Int, pbstrAttributeName: CValuesRef<*>?): Int = memScoped { get_attributeName(lIndex, pbstrAttributeName?.getPointer(this)) }
    fun get_item(lIndex: Int, ppIWMPMedia: CPointer<*>?): Int = checkHresult(abiIWMPPlaylist_12(ptr, lIndex, ppIWMPMedia))
    fun get_item(lIndex: Int, ppIWMPMedia: CValuesRef<*>?): Int = memScoped { get_item(lIndex, ppIWMPMedia?.getPointer(this)) }
    fun getItemInfo(bstrName: CPointer<*>?, pbstrVal: CPointer<*>?): Int = checkHresult(abiIWMPPlaylist_13(ptr, bstrName, pbstrVal))
    fun getItemInfo(bstrName: CValuesRef<*>?, pbstrVal: CValuesRef<*>?): Int = memScoped { getItemInfo(bstrName?.getPointer(this), pbstrVal?.getPointer(this)) }
    fun setItemInfo(bstrName: CPointer<*>?, bstrValue: CPointer<*>?): Int = checkHresult(abiIWMPPlaylist_14(ptr, bstrName, bstrValue))
    fun setItemInfo(bstrName: CValuesRef<*>?, bstrValue: CValuesRef<*>?): Int = memScoped { setItemInfo(bstrName?.getPointer(this), bstrValue?.getPointer(this)) }
    fun get_isIdentical(pIWMPPlaylist: CPointer<*>?, pvbool: CPointer<*>?): Int = checkHresult(abiIWMPPlaylist_15(ptr, pIWMPPlaylist, pvbool))
    fun get_isIdentical(pIWMPPlaylist: CValuesRef<*>?, pvbool: CValuesRef<*>?): Int = memScoped { get_isIdentical(pIWMPPlaylist?.getPointer(this), pvbool?.getPointer(this)) }
    fun clear(): Int = checkHresult(abiIWMPPlaylist_16(ptr))
    fun insertItem(lIndex: Int, pIWMPMedia: CPointer<*>?): Int = checkHresult(abiIWMPPlaylist_17(ptr, lIndex, pIWMPMedia))
    fun insertItem(lIndex: Int, pIWMPMedia: CValuesRef<*>?): Int = memScoped { insertItem(lIndex, pIWMPMedia?.getPointer(this)) }
    fun appendItem(pIWMPMedia: CPointer<*>?): Int = checkHresult(abiIWMPPlaylist_18(ptr, pIWMPMedia))
    fun appendItem(pIWMPMedia: CValuesRef<*>?): Int = memScoped { appendItem(pIWMPMedia?.getPointer(this)) }
    fun removeItem(pIWMPMedia: CPointer<*>?): Int = checkHresult(abiIWMPPlaylist_19(ptr, pIWMPMedia))
    fun removeItem(pIWMPMedia: CValuesRef<*>?): Int = memScoped { removeItem(pIWMPMedia?.getPointer(this)) }
    fun moveItem(lIndexOld: Int, lIndexNew: Int): Int = checkHresult(abiIWMPPlaylist_20(ptr, lIndexOld, lIndexNew))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd5f0f4f1u, 0x130cu, 0x11d3u, 0xb14e00c04f79faa6uL)
    }
}

interface IWMPPlaylistImpl : windows.win32.system.com.IDispatchImpl {
    fun get_count(plCount: COpaquePointer?): Int
    fun get_name(pbstrName: COpaquePointer?): Int
    fun put_name(bstrName: COpaquePointer?): Int
    fun get_attributeCount(plCount: COpaquePointer?): Int
    fun get_attributeName(lIndex: Int, pbstrAttributeName: COpaquePointer?): Int
    fun get_item(lIndex: Int, ppIWMPMedia: COpaquePointer?): Int
    fun getItemInfo(bstrName: COpaquePointer?, pbstrVal: COpaquePointer?): Int
    fun setItemInfo(bstrName: COpaquePointer?, bstrValue: COpaquePointer?): Int
    fun get_isIdentical(pIWMPPlaylist: COpaquePointer?, pvbool: COpaquePointer?): Int
    fun clear(): Int
    fun insertItem(lIndex: Int, pIWMPMedia: COpaquePointer?): Int
    fun appendItem(pIWMPMedia: COpaquePointer?): Int
    fun removeItem(pIWMPMedia: COpaquePointer?): Int
    fun moveItem(lIndexOld: Int, lIndexNew: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd5f0f4f1u, 0x130cu, 0x11d3u, 0xb14e00c04f79faa6uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd5f0f4f1u, 0x130cu, 0x11d3u, 0xb14e00c04f79faa6uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPPlaylistImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IWMPPlaylistImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IWMPPlaylistImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IWMPPlaylistImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPPlaylistImpl).get_count(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPPlaylistImpl).get_name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPPlaylistImpl).put_name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPPlaylistImpl).get_attributeCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IWMPPlaylistImpl).get_attributeName(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IWMPPlaylistImpl).get_item(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMPPlaylistImpl).getItemInfo(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMPPlaylistImpl).setItemInfo(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMPPlaylistImpl).get_isIdentical(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMPPlaylistImpl).clear() } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IWMPPlaylistImpl).insertItem(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPPlaylistImpl).appendItem(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPPlaylistImpl).removeItem(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int -> implemented(self) { (it as IWMPPlaylistImpl).moveItem(a0, a1) } },
            ))
        }
    }
}

private fun abiIWMPPlaylistArray_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPPlaylistArray_8(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

open class IWMPPlaylistArray(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_count(plCount: CPointer<*>?): Int = checkHresult(abiIWMPPlaylistArray_7(ptr, plCount))
    fun get_count(plCount: CValuesRef<*>?): Int = memScoped { get_count(plCount?.getPointer(this)) }
    fun item(lIndex: Int, ppItem: CPointer<*>?): Int = checkHresult(abiIWMPPlaylistArray_8(ptr, lIndex, ppItem))
    fun item(lIndex: Int, ppItem: CValuesRef<*>?): Int = memScoped { item(lIndex, ppItem?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x679409c0u, 0x99f7u, 0x11d3u, 0x9fb700105aa620bbuL)
    }
}

interface IWMPPlaylistArrayImpl : windows.win32.system.com.IDispatchImpl {
    fun get_count(plCount: COpaquePointer?): Int
    fun item(lIndex: Int, ppItem: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x679409c0u, 0x99f7u, 0x11d3u, 0x9fb700105aa620bbuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x679409c0u, 0x99f7u, 0x11d3u, 0x9fb700105aa620bbuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPPlaylistArrayImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IWMPPlaylistArrayImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IWMPPlaylistArrayImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IWMPPlaylistArrayImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPPlaylistArrayImpl).get_count(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IWMPPlaylistArrayImpl).item(a0, a1) } },
            ))
        }
    }
}

private fun abiIWMPPlaylistCollection_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWMPPlaylistCollection_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPPlaylistCollection_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWMPPlaylistCollection_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPPlaylistCollection_11(self: COpaquePointer?, a0: CPointer<*>?, a1: Short): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIWMPPlaylistCollection_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWMPPlaylistCollection_13(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IWMPPlaylistCollection(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun newPlaylist(bstrName: CPointer<*>?, ppItem: CPointer<*>?): Int = checkHresult(abiIWMPPlaylistCollection_7(ptr, bstrName, ppItem))
    fun newPlaylist(bstrName: CValuesRef<*>?, ppItem: CValuesRef<*>?): Int = memScoped { newPlaylist(bstrName?.getPointer(this), ppItem?.getPointer(this)) }
    fun getAll(ppPlaylistArray: CPointer<*>?): Int = checkHresult(abiIWMPPlaylistCollection_8(ptr, ppPlaylistArray))
    fun getAll(ppPlaylistArray: CValuesRef<*>?): Int = memScoped { getAll(ppPlaylistArray?.getPointer(this)) }
    fun getByName(bstrName: CPointer<*>?, ppPlaylistArray: CPointer<*>?): Int = checkHresult(abiIWMPPlaylistCollection_9(ptr, bstrName, ppPlaylistArray))
    fun getByName(bstrName: CValuesRef<*>?, ppPlaylistArray: CValuesRef<*>?): Int = memScoped { getByName(bstrName?.getPointer(this), ppPlaylistArray?.getPointer(this)) }
    fun remove(pItem: CPointer<*>?): Int = checkHresult(abiIWMPPlaylistCollection_10(ptr, pItem))
    fun remove(pItem: CValuesRef<*>?): Int = memScoped { remove(pItem?.getPointer(this)) }
    fun setDeleted(pItem: CPointer<*>?, varfIsDeleted: Short): Int = checkHresult(abiIWMPPlaylistCollection_11(ptr, pItem, varfIsDeleted))
    fun setDeleted(pItem: CValuesRef<*>?, varfIsDeleted: Short): Int = memScoped { setDeleted(pItem?.getPointer(this), varfIsDeleted) }
    fun isDeleted(pItem: CPointer<*>?, pvarfIsDeleted: CPointer<*>?): Int = checkHresult(abiIWMPPlaylistCollection_12(ptr, pItem, pvarfIsDeleted))
    fun isDeleted(pItem: CValuesRef<*>?, pvarfIsDeleted: CValuesRef<*>?): Int = memScoped { isDeleted(pItem?.getPointer(this), pvarfIsDeleted?.getPointer(this)) }
    fun importPlaylist(pItem: CPointer<*>?, ppImportedItem: CPointer<*>?): Int = checkHresult(abiIWMPPlaylistCollection_13(ptr, pItem, ppImportedItem))
    fun importPlaylist(pItem: CValuesRef<*>?, ppImportedItem: CValuesRef<*>?): Int = memScoped { importPlaylist(pItem?.getPointer(this), ppImportedItem?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x10a13217u, 0x23a7u, 0x439bu, 0xb1c0d847c79b7774uL)
    }
}

interface IWMPPlaylistCollectionImpl : windows.win32.system.com.IDispatchImpl {
    fun newPlaylist(bstrName: COpaquePointer?, ppItem: COpaquePointer?): Int
    fun getAll(ppPlaylistArray: COpaquePointer?): Int
    fun getByName(bstrName: COpaquePointer?, ppPlaylistArray: COpaquePointer?): Int
    fun remove(pItem: COpaquePointer?): Int
    fun setDeleted(pItem: COpaquePointer?, varfIsDeleted: Short): Int
    fun isDeleted(pItem: COpaquePointer?, pvarfIsDeleted: COpaquePointer?): Int
    fun importPlaylist(pItem: COpaquePointer?, ppImportedItem: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x10a13217u, 0x23a7u, 0x439bu, 0xb1c0d847c79b7774uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x10a13217u, 0x23a7u, 0x439bu, 0xb1c0d847c79b7774uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPPlaylistCollectionImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IWMPPlaylistCollectionImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IWMPPlaylistCollectionImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IWMPPlaylistCollectionImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMPPlaylistCollectionImpl).newPlaylist(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPPlaylistCollectionImpl).getAll(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMPPlaylistCollectionImpl).getByName(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPPlaylistCollectionImpl).remove(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Short -> implemented(self) { (it as IWMPPlaylistCollectionImpl).setDeleted(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMPPlaylistCollectionImpl).isDeleted(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMPPlaylistCollectionImpl).importPlaylist(a0, a1) } },
            ))
        }
    }
}

private fun abiIWMPPlugin_3(self: COpaquePointer?, a0: ULong): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0.toLong())

private fun abiIWMPPlugin_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWMPPlugin_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPPlugin_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPPlugin_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPPlugin_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IWMPPlugin(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Init(dwPlaybackContext: ULong): Int = checkHresult(abiIWMPPlugin_3(ptr, dwPlaybackContext))
    fun Shutdown(): Int = checkHresult(abiIWMPPlugin_4(ptr))
    fun GetID(pGUID: CPointer<*>?): Int = checkHresult(abiIWMPPlugin_5(ptr, pGUID))
    fun GetID(pGUID: CValuesRef<*>?): Int = memScoped { GetID(pGUID?.getPointer(this)) }
    fun GetCaps(pdwFlags: CPointer<*>?): Int = checkHresult(abiIWMPPlugin_6(ptr, pdwFlags))
    fun GetCaps(pdwFlags: CValuesRef<*>?): Int = memScoped { GetCaps(pdwFlags?.getPointer(this)) }
    fun AdviseWMPServices(pWMPServices: CPointer<*>?): Int = checkHresult(abiIWMPPlugin_7(ptr, pWMPServices))
    fun AdviseWMPServices(pWMPServices: CValuesRef<*>?): Int = memScoped { AdviseWMPServices(pWMPServices?.getPointer(this)) }
    fun UnAdviseWMPServices(): Int = checkHresult(abiIWMPPlugin_8(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf1392a70u, 0x24cu, 0x42bbu, 0xa99873dfdfe7d5a7uL)
    }
}

interface IWMPPluginImpl {
    fun Init(dwPlaybackContext: ULong): Int
    fun Shutdown(): Int
    fun GetID(pGUID: COpaquePointer?): Int
    fun GetCaps(pdwFlags: COpaquePointer?): Int
    fun AdviseWMPServices(pWMPServices: COpaquePointer?): Int
    fun UnAdviseWMPServices(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf1392a70u, 0x24cu, 0x42bbu, 0xa99873dfdfe7d5a7uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf1392a70u, 0x24cu, 0x42bbu, 0xa99873dfdfe7d5a7uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as IWMPPluginImpl).Init(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMPPluginImpl).Shutdown() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPPluginImpl).GetID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPPluginImpl).GetCaps(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPPluginImpl).AdviseWMPServices(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMPPluginImpl).UnAdviseWMPServices() } },
            ))
        }
    }
}

private fun abiIWMPPluginEnable_3(self: COpaquePointer?, a0: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIWMPPluginEnable_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IWMPPluginEnable(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetEnable(fEnable: Int): Int = checkHresult(abiIWMPPluginEnable_3(ptr, fEnable))
    fun GetEnable(pfEnable: CPointer<*>?): Int = checkHresult(abiIWMPPluginEnable_4(ptr, pfEnable))
    fun GetEnable(pfEnable: CValuesRef<*>?): Int = memScoped { GetEnable(pfEnable?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5fca444cu, 0x7ad1u, 0x479du, 0xa4ef40566a5309d6uL)
    }
}

interface IWMPPluginEnableImpl {
    fun SetEnable(fEnable: Int): Int
    fun GetEnable(pfEnable: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5fca444cu, 0x7ad1u, 0x479du, 0xa4ef40566a5309d6uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x5fca444cu, 0x7ad1u, 0x479du, 0xa4ef40566a5309d6uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IWMPPluginEnableImpl).SetEnable(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPPluginEnableImpl).GetEnable(a0) } },
            ))
        }
    }
}

private fun abiIWMPPluginUI_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPPluginUI_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWMPPluginUI_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWMPPluginUI_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPPluginUI_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWMPPluginUI_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWMPPluginUI_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IWMPPluginUI(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetCore(pCore: CPointer<*>?): Int = checkHresult(abiIWMPPluginUI_3(ptr, pCore))
    fun SetCore(pCore: CValuesRef<*>?): Int = memScoped { SetCore(pCore?.getPointer(this)) }
    fun Create(hwndParent: CPointer<*>?, phwndWindow: CPointer<*>?): Int = checkHresult(abiIWMPPluginUI_4(ptr, hwndParent, phwndWindow))
    fun Create(hwndParent: CValuesRef<*>?, phwndWindow: CValuesRef<*>?): Int = memScoped { Create(hwndParent?.getPointer(this), phwndWindow?.getPointer(this)) }
    fun Destroy(): Int = checkHresult(abiIWMPPluginUI_5(ptr))
    fun DisplayPropertyPage(hwndParent: CPointer<*>?): Int = checkHresult(abiIWMPPluginUI_6(ptr, hwndParent))
    fun DisplayPropertyPage(hwndParent: CValuesRef<*>?): Int = memScoped { DisplayPropertyPage(hwndParent?.getPointer(this)) }
    fun GetProperty(pwszName: CPointer<*>?, pvarProperty: CPointer<*>?): Int = checkHresult(abiIWMPPluginUI_7(ptr, pwszName, pvarProperty))
    fun GetProperty(pwszName: CValuesRef<*>?, pvarProperty: CValuesRef<*>?): Int = memScoped { GetProperty(pwszName?.getPointer(this), pvarProperty?.getPointer(this)) }
    fun SetProperty(pwszName: CPointer<*>?, pvarProperty: CPointer<*>?): Int = checkHresult(abiIWMPPluginUI_8(ptr, pwszName, pvarProperty))
    fun SetProperty(pwszName: CValuesRef<*>?, pvarProperty: CValuesRef<*>?): Int = memScoped { SetProperty(pwszName?.getPointer(this), pvarProperty?.getPointer(this)) }
    fun TranslateAccelerator(lpmsg: CPointer<*>?): Int = checkHresult(abiIWMPPluginUI_9(ptr, lpmsg))
    fun TranslateAccelerator(lpmsg: CValuesRef<*>?): Int = memScoped { TranslateAccelerator(lpmsg?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4c5e8f9fu, 0xad3eu, 0x4bf9u, 0x9753fcd30d6d38dduL)
    }
}

interface IWMPPluginUIImpl {
    fun SetCore(pCore: COpaquePointer?): Int
    fun Create(hwndParent: COpaquePointer?, phwndWindow: COpaquePointer?): Int
    fun Destroy(): Int
    fun DisplayPropertyPage(hwndParent: COpaquePointer?): Int
    fun GetProperty(pwszName: COpaquePointer?, pvarProperty: COpaquePointer?): Int
    fun SetProperty(pwszName: COpaquePointer?, pvarProperty: COpaquePointer?): Int
    fun TranslateAccelerator(lpmsg: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4c5e8f9fu, 0xad3eu, 0x4bf9u, 0x9753fcd30d6d38dduL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x4c5e8f9fu, 0xad3eu, 0x4bf9u, 0x9753fcd30d6d38dduL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPPluginUIImpl).SetCore(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMPPluginUIImpl).Create(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMPPluginUIImpl).Destroy() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPPluginUIImpl).DisplayPropertyPage(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMPPluginUIImpl).GetProperty(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMPPluginUIImpl).SetProperty(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPPluginUIImpl).TranslateAccelerator(a0) } },
            ))
        }
    }
}

private fun abiIWMPQuery_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIWMPQuery_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IWMPQuery(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun addCondition(bstrAttribute: CPointer<*>?, bstrOperator: CPointer<*>?, bstrValue: CPointer<*>?): Int = checkHresult(abiIWMPQuery_7(ptr, bstrAttribute, bstrOperator, bstrValue))
    fun addCondition(bstrAttribute: CValuesRef<*>?, bstrOperator: CValuesRef<*>?, bstrValue: CValuesRef<*>?): Int = memScoped { addCondition(bstrAttribute?.getPointer(this), bstrOperator?.getPointer(this), bstrValue?.getPointer(this)) }
    fun beginNextGroup(): Int = checkHresult(abiIWMPQuery_8(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa00918f3u, 0xa6b0u, 0x4bfbu, 0x9189fd834c7bc5a5uL)
    }
}

interface IWMPQueryImpl : windows.win32.system.com.IDispatchImpl {
    fun addCondition(bstrAttribute: COpaquePointer?, bstrOperator: COpaquePointer?, bstrValue: COpaquePointer?): Int
    fun beginNextGroup(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa00918f3u, 0xa6b0u, 0x4bfbu, 0x9189fd834c7bc5a5uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa00918f3u, 0xa6b0u, 0x4bfbu, 0x9189fd834c7bc5a5uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPQueryImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IWMPQueryImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IWMPQueryImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IWMPQueryImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWMPQueryImpl).addCondition(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMPQueryImpl).beginNextGroup() } },
            ))
        }
    }
}

private fun abiIWMPRemoteMediaServices_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPRemoteMediaServices_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPRemoteMediaServices_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWMPRemoteMediaServices_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IWMPRemoteMediaServices(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetServiceType(pbstrType: CPointer<*>?): Int = checkHresult(abiIWMPRemoteMediaServices_3(ptr, pbstrType))
    fun GetServiceType(pbstrType: CValuesRef<*>?): Int = memScoped { GetServiceType(pbstrType?.getPointer(this)) }
    fun GetApplicationName(pbstrName: CPointer<*>?): Int = checkHresult(abiIWMPRemoteMediaServices_4(ptr, pbstrName))
    fun GetApplicationName(pbstrName: CValuesRef<*>?): Int = memScoped { GetApplicationName(pbstrName?.getPointer(this)) }
    fun GetScriptableObject(pbstrName: CPointer<*>?, ppDispatch: CPointer<*>?): Int = checkHresult(abiIWMPRemoteMediaServices_5(ptr, pbstrName, ppDispatch))
    fun GetScriptableObject(pbstrName: CValuesRef<*>?, ppDispatch: CValuesRef<*>?): Int = memScoped { GetScriptableObject(pbstrName?.getPointer(this), ppDispatch?.getPointer(this)) }
    fun GetCustomUIMode(pbstrFile: CPointer<*>?): Int = checkHresult(abiIWMPRemoteMediaServices_6(ptr, pbstrFile))
    fun GetCustomUIMode(pbstrFile: CValuesRef<*>?): Int = memScoped { GetCustomUIMode(pbstrFile?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcbb92747u, 0x741fu, 0x44feu, 0xab5bf1a48f3b2a59uL)
    }
}

interface IWMPRemoteMediaServicesImpl {
    fun GetServiceType(pbstrType: COpaquePointer?): Int
    fun GetApplicationName(pbstrName: COpaquePointer?): Int
    fun GetScriptableObject(pbstrName: COpaquePointer?, ppDispatch: COpaquePointer?): Int
    fun GetCustomUIMode(pbstrFile: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcbb92747u, 0x741fu, 0x44feu, 0xab5bf1a48f3b2a59uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xcbb92747u, 0x741fu, 0x44feu, 0xab5bf1a48f3b2a59uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPRemoteMediaServicesImpl).GetServiceType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPRemoteMediaServicesImpl).GetApplicationName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMPRemoteMediaServicesImpl).GetScriptableObject(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPRemoteMediaServicesImpl).GetCustomUIMode(a0) } },
            ))
        }
    }
}

private fun abiIWMPRenderConfig_3(self: COpaquePointer?, a0: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIWMPRenderConfig_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IWMPRenderConfig(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun put_inProcOnly(fInProc: Int): Int = checkHresult(abiIWMPRenderConfig_3(ptr, fInProc))
    fun get_inProcOnly(pfInProc: CPointer<*>?): Int = checkHresult(abiIWMPRenderConfig_4(ptr, pfInProc))
    fun get_inProcOnly(pfInProc: CValuesRef<*>?): Int = memScoped { get_inProcOnly(pfInProc?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x959506c1u, 0x314u, 0x4ec5u, 0x9e618528db5e5478uL)
    }
}

interface IWMPRenderConfigImpl {
    fun put_inProcOnly(fInProc: Int): Int
    fun get_inProcOnly(pfInProc: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x959506c1u, 0x314u, 0x4ec5u, 0x9e618528db5e5478uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x959506c1u, 0x314u, 0x4ec5u, 0x9e618528db5e5478uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IWMPRenderConfigImpl).put_inProcOnly(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPRenderConfigImpl).get_inProcOnly(a0) } },
            ))
        }
    }
}

private fun abiIWMPServices_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPServices_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IWMPServices(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetStreamTime(prt: CPointer<*>?): Int = checkHresult(abiIWMPServices_3(ptr, prt))
    fun GetStreamTime(prt: CValuesRef<*>?): Int = memScoped { GetStreamTime(prt?.getPointer(this)) }
    fun GetStreamState(pState: CPointer<*>?): Int = checkHresult(abiIWMPServices_4(ptr, pState))
    fun GetStreamState(pState: CValuesRef<*>?): Int = memScoped { GetStreamState(pState?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xafb6b76bu, 0x1e20u, 0x4198u, 0x83b3191db6e0b149uL)
    }
}

interface IWMPServicesImpl {
    fun GetStreamTime(prt: COpaquePointer?): Int
    fun GetStreamState(pState: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xafb6b76bu, 0x1e20u, 0x4198u, 0x83b3191db6e0b149uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xafb6b76bu, 0x1e20u, 0x4198u, 0x83b3191db6e0b149uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPServicesImpl).GetStreamTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPServicesImpl).GetStreamState(a0) } },
            ))
        }
    }
}

private fun abiIWMPSettings_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWMPSettings_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPSettings_9(self: COpaquePointer?, a0: Short): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIWMPSettings_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPSettings_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPSettings_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPSettings_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPSettings_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPSettings_15(self: COpaquePointer?, a0: Short): Int = method(self, 15).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIWMPSettings_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPSettings_17(self: COpaquePointer?, a0: Short): Int = method(self, 17).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIWMPSettings_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPSettings_19(self: COpaquePointer?, a0: Int): Int = method(self, 19).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIWMPSettings_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPSettings_21(self: COpaquePointer?, a0: Double): Int = method(self, 21).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIWMPSettings_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPSettings_23(self: COpaquePointer?, a0: Int): Int = method(self, 23).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIWMPSettings_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPSettings_25(self: COpaquePointer?, a0: Int): Int = method(self, 25).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIWMPSettings_26(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWMPSettings_27(self: COpaquePointer?, a0: CPointer<*>?, a1: Short): Int = method(self, 27).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIWMPSettings_28(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPSettings_29(self: COpaquePointer?, a0: Short): Int = method(self, 29).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class IWMPSettings(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_isAvailable(bstrItem: CPointer<*>?, pIsAvailable: CPointer<*>?): Int = checkHresult(abiIWMPSettings_7(ptr, bstrItem, pIsAvailable))
    fun get_isAvailable(bstrItem: CValuesRef<*>?, pIsAvailable: CValuesRef<*>?): Int = memScoped { get_isAvailable(bstrItem?.getPointer(this), pIsAvailable?.getPointer(this)) }
    fun get_autoStart(pfAutoStart: CPointer<*>?): Int = checkHresult(abiIWMPSettings_8(ptr, pfAutoStart))
    fun get_autoStart(pfAutoStart: CValuesRef<*>?): Int = memScoped { get_autoStart(pfAutoStart?.getPointer(this)) }
    fun put_autoStart(fAutoStart: Short): Int = checkHresult(abiIWMPSettings_9(ptr, fAutoStart))
    fun get_baseURL(pbstrBaseURL: CPointer<*>?): Int = checkHresult(abiIWMPSettings_10(ptr, pbstrBaseURL))
    fun get_baseURL(pbstrBaseURL: CValuesRef<*>?): Int = memScoped { get_baseURL(pbstrBaseURL?.getPointer(this)) }
    fun put_baseURL(bstrBaseURL: CPointer<*>?): Int = checkHresult(abiIWMPSettings_11(ptr, bstrBaseURL))
    fun put_baseURL(bstrBaseURL: CValuesRef<*>?): Int = memScoped { put_baseURL(bstrBaseURL?.getPointer(this)) }
    fun get_defaultFrame(pbstrDefaultFrame: CPointer<*>?): Int = checkHresult(abiIWMPSettings_12(ptr, pbstrDefaultFrame))
    fun get_defaultFrame(pbstrDefaultFrame: CValuesRef<*>?): Int = memScoped { get_defaultFrame(pbstrDefaultFrame?.getPointer(this)) }
    fun put_defaultFrame(bstrDefaultFrame: CPointer<*>?): Int = checkHresult(abiIWMPSettings_13(ptr, bstrDefaultFrame))
    fun put_defaultFrame(bstrDefaultFrame: CValuesRef<*>?): Int = memScoped { put_defaultFrame(bstrDefaultFrame?.getPointer(this)) }
    fun get_invokeURLs(pfInvokeURLs: CPointer<*>?): Int = checkHresult(abiIWMPSettings_14(ptr, pfInvokeURLs))
    fun get_invokeURLs(pfInvokeURLs: CValuesRef<*>?): Int = memScoped { get_invokeURLs(pfInvokeURLs?.getPointer(this)) }
    fun put_invokeURLs(fInvokeURLs: Short): Int = checkHresult(abiIWMPSettings_15(ptr, fInvokeURLs))
    fun get_mute(pfMute: CPointer<*>?): Int = checkHresult(abiIWMPSettings_16(ptr, pfMute))
    fun get_mute(pfMute: CValuesRef<*>?): Int = memScoped { get_mute(pfMute?.getPointer(this)) }
    fun put_mute(fMute: Short): Int = checkHresult(abiIWMPSettings_17(ptr, fMute))
    fun get_playCount(plCount: CPointer<*>?): Int = checkHresult(abiIWMPSettings_18(ptr, plCount))
    fun get_playCount(plCount: CValuesRef<*>?): Int = memScoped { get_playCount(plCount?.getPointer(this)) }
    fun put_playCount(lCount: Int): Int = checkHresult(abiIWMPSettings_19(ptr, lCount))
    fun get_rate(pdRate: CPointer<*>?): Int = checkHresult(abiIWMPSettings_20(ptr, pdRate))
    fun get_rate(pdRate: CValuesRef<*>?): Int = memScoped { get_rate(pdRate?.getPointer(this)) }
    fun put_rate(dRate: Double): Int = checkHresult(abiIWMPSettings_21(ptr, dRate))
    fun get_balance(plBalance: CPointer<*>?): Int = checkHresult(abiIWMPSettings_22(ptr, plBalance))
    fun get_balance(plBalance: CValuesRef<*>?): Int = memScoped { get_balance(plBalance?.getPointer(this)) }
    fun put_balance(lBalance: Int): Int = checkHresult(abiIWMPSettings_23(ptr, lBalance))
    fun get_volume(plVolume: CPointer<*>?): Int = checkHresult(abiIWMPSettings_24(ptr, plVolume))
    fun get_volume(plVolume: CValuesRef<*>?): Int = memScoped { get_volume(plVolume?.getPointer(this)) }
    fun put_volume(lVolume: Int): Int = checkHresult(abiIWMPSettings_25(ptr, lVolume))
    fun getMode(bstrMode: CPointer<*>?, pvarfMode: CPointer<*>?): Int = checkHresult(abiIWMPSettings_26(ptr, bstrMode, pvarfMode))
    fun getMode(bstrMode: CValuesRef<*>?, pvarfMode: CValuesRef<*>?): Int = memScoped { getMode(bstrMode?.getPointer(this), pvarfMode?.getPointer(this)) }
    fun setMode(bstrMode: CPointer<*>?, varfMode: Short): Int = checkHresult(abiIWMPSettings_27(ptr, bstrMode, varfMode))
    fun setMode(bstrMode: CValuesRef<*>?, varfMode: Short): Int = memScoped { setMode(bstrMode?.getPointer(this), varfMode) }
    fun get_enableErrorDialogs(pfEnableErrorDialogs: CPointer<*>?): Int = checkHresult(abiIWMPSettings_28(ptr, pfEnableErrorDialogs))
    fun get_enableErrorDialogs(pfEnableErrorDialogs: CValuesRef<*>?): Int = memScoped { get_enableErrorDialogs(pfEnableErrorDialogs?.getPointer(this)) }
    fun put_enableErrorDialogs(fEnableErrorDialogs: Short): Int = checkHresult(abiIWMPSettings_29(ptr, fEnableErrorDialogs))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9104d1abu, 0x80c9u, 0x4fedu, 0xabf02e6417a6df14uL)
    }
}

interface IWMPSettingsImpl : windows.win32.system.com.IDispatchImpl {
    fun get_isAvailable(bstrItem: COpaquePointer?, pIsAvailable: COpaquePointer?): Int
    fun get_autoStart(pfAutoStart: COpaquePointer?): Int
    fun put_autoStart(fAutoStart: Short): Int
    fun get_baseURL(pbstrBaseURL: COpaquePointer?): Int
    fun put_baseURL(bstrBaseURL: COpaquePointer?): Int
    fun get_defaultFrame(pbstrDefaultFrame: COpaquePointer?): Int
    fun put_defaultFrame(bstrDefaultFrame: COpaquePointer?): Int
    fun get_invokeURLs(pfInvokeURLs: COpaquePointer?): Int
    fun put_invokeURLs(fInvokeURLs: Short): Int
    fun get_mute(pfMute: COpaquePointer?): Int
    fun put_mute(fMute: Short): Int
    fun get_playCount(plCount: COpaquePointer?): Int
    fun put_playCount(lCount: Int): Int
    fun get_rate(pdRate: COpaquePointer?): Int
    fun put_rate(dRate: Double): Int
    fun get_balance(plBalance: COpaquePointer?): Int
    fun put_balance(lBalance: Int): Int
    fun get_volume(plVolume: COpaquePointer?): Int
    fun put_volume(lVolume: Int): Int
    fun getMode(bstrMode: COpaquePointer?, pvarfMode: COpaquePointer?): Int
    fun setMode(bstrMode: COpaquePointer?, varfMode: Short): Int
    fun get_enableErrorDialogs(pfEnableErrorDialogs: COpaquePointer?): Int
    fun put_enableErrorDialogs(fEnableErrorDialogs: Short): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9104d1abu, 0x80c9u, 0x4fedu, 0xabf02e6417a6df14uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x9104d1abu, 0x80c9u, 0x4fedu, 0xabf02e6417a6df14uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPSettingsImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IWMPSettingsImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IWMPSettingsImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IWMPSettingsImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMPSettingsImpl).get_isAvailable(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPSettingsImpl).get_autoStart(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IWMPSettingsImpl).put_autoStart(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPSettingsImpl).get_baseURL(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPSettingsImpl).put_baseURL(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPSettingsImpl).get_defaultFrame(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPSettingsImpl).put_defaultFrame(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPSettingsImpl).get_invokeURLs(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IWMPSettingsImpl).put_invokeURLs(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPSettingsImpl).get_mute(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IWMPSettingsImpl).put_mute(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPSettingsImpl).get_playCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IWMPSettingsImpl).put_playCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPSettingsImpl).get_rate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Double -> implemented(self) { (it as IWMPSettingsImpl).put_rate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPSettingsImpl).get_balance(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IWMPSettingsImpl).put_balance(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPSettingsImpl).get_volume(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IWMPSettingsImpl).put_volume(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMPSettingsImpl).getMode(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Short -> implemented(self) { (it as IWMPSettingsImpl).setMode(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPSettingsImpl).get_enableErrorDialogs(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IWMPSettingsImpl).put_enableErrorDialogs(a0) } },
            ))
        }
    }
}

private fun abiIWMPSettings2_30(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPSettings2_31(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPSettings2_32(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 32).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IWMPSettings2(ptr: COpaquePointer) : IWMPSettings(ptr) {
    fun get_defaultAudioLanguage(plLangID: CPointer<*>?): Int = checkHresult(abiIWMPSettings2_30(ptr, plLangID))
    fun get_defaultAudioLanguage(plLangID: CValuesRef<*>?): Int = memScoped { get_defaultAudioLanguage(plLangID?.getPointer(this)) }
    fun get_mediaAccessRights(pbstrRights: CPointer<*>?): Int = checkHresult(abiIWMPSettings2_31(ptr, pbstrRights))
    fun get_mediaAccessRights(pbstrRights: CValuesRef<*>?): Int = memScoped { get_mediaAccessRights(pbstrRights?.getPointer(this)) }
    fun requestMediaAccessRights(bstrDesiredAccess: CPointer<*>?, pvbAccepted: CPointer<*>?): Int = checkHresult(abiIWMPSettings2_32(ptr, bstrDesiredAccess, pvbAccepted))
    fun requestMediaAccessRights(bstrDesiredAccess: CValuesRef<*>?, pvbAccepted: CValuesRef<*>?): Int = memScoped { requestMediaAccessRights(bstrDesiredAccess?.getPointer(this), pvbAccepted?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfda937a4u, 0xeeceu, 0x4da5u, 0xa0b639bf89ade2c2uL)
    }
}

interface IWMPSettings2Impl : IWMPSettingsImpl {
    fun get_defaultAudioLanguage(plLangID: COpaquePointer?): Int
    fun get_mediaAccessRights(pbstrRights: COpaquePointer?): Int
    fun requestMediaAccessRights(bstrDesiredAccess: COpaquePointer?, pvbAccepted: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfda937a4u, 0xeeceu, 0x4da5u, 0xa0b639bf89ade2c2uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xfda937a4u, 0xeeceu, 0x4da5u, 0xa0b639bf89ade2c2uL), guidOf(0x9104d1abu, 0x80c9u, 0x4fedu, 0xabf02e6417a6df14uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPSettings2Impl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IWMPSettings2Impl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IWMPSettings2Impl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IWMPSettings2Impl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMPSettings2Impl).get_isAvailable(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPSettings2Impl).get_autoStart(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IWMPSettings2Impl).put_autoStart(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPSettings2Impl).get_baseURL(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPSettings2Impl).put_baseURL(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPSettings2Impl).get_defaultFrame(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPSettings2Impl).put_defaultFrame(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPSettings2Impl).get_invokeURLs(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IWMPSettings2Impl).put_invokeURLs(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPSettings2Impl).get_mute(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IWMPSettings2Impl).put_mute(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPSettings2Impl).get_playCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IWMPSettings2Impl).put_playCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPSettings2Impl).get_rate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Double -> implemented(self) { (it as IWMPSettings2Impl).put_rate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPSettings2Impl).get_balance(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IWMPSettings2Impl).put_balance(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPSettings2Impl).get_volume(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IWMPSettings2Impl).put_volume(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMPSettings2Impl).getMode(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Short -> implemented(self) { (it as IWMPSettings2Impl).setMode(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPSettings2Impl).get_enableErrorDialogs(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IWMPSettings2Impl).put_enableErrorDialogs(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPSettings2Impl).get_defaultAudioLanguage(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPSettings2Impl).get_mediaAccessRights(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMPSettings2Impl).requestMediaAccessRights(a0, a1) } },
            ))
        }
    }
}

private fun abiIWMPSkinManager_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IWMPSkinManager(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetVisualStyle(bstrPath: CPointer<*>?): Int = checkHresult(abiIWMPSkinManager_3(ptr, bstrPath))
    fun SetVisualStyle(bstrPath: CValuesRef<*>?): Int = memScoped { SetVisualStyle(bstrPath?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x76f2fa6u, 0xed30u, 0x448bu, 0x8cc53f3ef3529c7auL)
    }
}

interface IWMPSkinManagerImpl {
    fun SetVisualStyle(bstrPath: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x76f2fa6u, 0xed30u, 0x448bu, 0x8cc53f3ef3529c7auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x76f2fa6u, 0xed30u, 0x448bu, 0x8cc53f3ef3529c7auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPSkinManagerImpl).SetVisualStyle(a0) } },
            ))
        }
    }
}

private fun abiIWMPStringCollection_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPStringCollection_8(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

open class IWMPStringCollection(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_count(plCount: CPointer<*>?): Int = checkHresult(abiIWMPStringCollection_7(ptr, plCount))
    fun get_count(plCount: CValuesRef<*>?): Int = memScoped { get_count(plCount?.getPointer(this)) }
    fun item(lIndex: Int, pbstrString: CPointer<*>?): Int = checkHresult(abiIWMPStringCollection_8(ptr, lIndex, pbstrString))
    fun item(lIndex: Int, pbstrString: CValuesRef<*>?): Int = memScoped { item(lIndex, pbstrString?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4a976298u, 0x8c0du, 0x11d3u, 0xb38900c04f68574buL)
    }
}

interface IWMPStringCollectionImpl : windows.win32.system.com.IDispatchImpl {
    fun get_count(plCount: COpaquePointer?): Int
    fun item(lIndex: Int, pbstrString: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4a976298u, 0x8c0du, 0x11d3u, 0xb38900c04f68574buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x4a976298u, 0x8c0du, 0x11d3u, 0xb38900c04f68574buL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPStringCollectionImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IWMPStringCollectionImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IWMPStringCollectionImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IWMPStringCollectionImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPStringCollectionImpl).get_count(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IWMPStringCollectionImpl).item(a0, a1) } },
            ))
        }
    }
}

private fun abiIWMPStringCollection2_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWMPStringCollection2_10(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

private fun abiIWMPStringCollection2_11(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2), address(a3))

private fun abiIWMPStringCollection2_12(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?, a3: Int, a4: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Int, Long, Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2), a3, address(a4))

open class IWMPStringCollection2(ptr: COpaquePointer) : IWMPStringCollection(ptr) {
    fun isIdentical(pIWMPStringCollection2: CPointer<*>?, pvbool: CPointer<*>?): Int = checkHresult(abiIWMPStringCollection2_9(ptr, pIWMPStringCollection2, pvbool))
    fun isIdentical(pIWMPStringCollection2: CValuesRef<*>?, pvbool: CValuesRef<*>?): Int = memScoped { isIdentical(pIWMPStringCollection2?.getPointer(this), pvbool?.getPointer(this)) }
    fun getItemInfo(lCollectionIndex: Int, bstrItemName: CPointer<*>?, pbstrValue: CPointer<*>?): Int = checkHresult(abiIWMPStringCollection2_10(ptr, lCollectionIndex, bstrItemName, pbstrValue))
    fun getItemInfo(lCollectionIndex: Int, bstrItemName: CValuesRef<*>?, pbstrValue: CValuesRef<*>?): Int = memScoped { getItemInfo(lCollectionIndex, bstrItemName?.getPointer(this), pbstrValue?.getPointer(this)) }
    fun getAttributeCountByType(lCollectionIndex: Int, bstrType: CPointer<*>?, bstrLanguage: CPointer<*>?, plCount: CPointer<*>?): Int = checkHresult(abiIWMPStringCollection2_11(ptr, lCollectionIndex, bstrType, bstrLanguage, plCount))
    fun getAttributeCountByType(lCollectionIndex: Int, bstrType: CValuesRef<*>?, bstrLanguage: CValuesRef<*>?, plCount: CValuesRef<*>?): Int = memScoped { getAttributeCountByType(lCollectionIndex, bstrType?.getPointer(this), bstrLanguage?.getPointer(this), plCount?.getPointer(this)) }
    fun getItemInfoByType(lCollectionIndex: Int, bstrType: CPointer<*>?, bstrLanguage: CPointer<*>?, lAttributeIndex: Int, pvarValue: CPointer<*>?): Int = checkHresult(abiIWMPStringCollection2_12(ptr, lCollectionIndex, bstrType, bstrLanguage, lAttributeIndex, pvarValue))
    fun getItemInfoByType(lCollectionIndex: Int, bstrType: CValuesRef<*>?, bstrLanguage: CValuesRef<*>?, lAttributeIndex: Int, pvarValue: CValuesRef<*>?): Int = memScoped { getItemInfoByType(lCollectionIndex, bstrType?.getPointer(this), bstrLanguage?.getPointer(this), lAttributeIndex, pvarValue?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x46ad648du, 0x53f1u, 0x4a74u, 0x92e22a1b68d63fd4uL)
    }
}

interface IWMPStringCollection2Impl : IWMPStringCollectionImpl {
    fun isIdentical(pIWMPStringCollection2: COpaquePointer?, pvbool: COpaquePointer?): Int
    fun getItemInfo(lCollectionIndex: Int, bstrItemName: COpaquePointer?, pbstrValue: COpaquePointer?): Int
    fun getAttributeCountByType(lCollectionIndex: Int, bstrType: COpaquePointer?, bstrLanguage: COpaquePointer?, plCount: COpaquePointer?): Int
    fun getItemInfoByType(lCollectionIndex: Int, bstrType: COpaquePointer?, bstrLanguage: COpaquePointer?, lAttributeIndex: Int, pvarValue: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x46ad648du, 0x53f1u, 0x4a74u, 0x92e22a1b68d63fd4uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x46ad648du, 0x53f1u, 0x4a74u, 0x92e22a1b68d63fd4uL), guidOf(0x4a976298u, 0x8c0du, 0x11d3u, 0xb38900c04f68574buL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPStringCollection2Impl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IWMPStringCollection2Impl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IWMPStringCollection2Impl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IWMPStringCollection2Impl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPStringCollection2Impl).get_count(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IWMPStringCollection2Impl).item(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMPStringCollection2Impl).isIdentical(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWMPStringCollection2Impl).getItemInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IWMPStringCollection2Impl).getAttributeCountByType(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer?, a3: Int, a4: COpaquePointer? -> implemented(self) { (it as IWMPStringCollection2Impl).getItemInfoByType(a0, a1, a2, a3, a4) } },
            ))
        }
    }
}

private fun abiIWMPSubscriptionService_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIWMPSubscriptionService_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIWMPSubscriptionService_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIWMPSubscriptionService_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IWMPSubscriptionService(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun allowPlay(hwnd: CPointer<*>?, pMedia: CPointer<*>?, pfAllowPlay: CPointer<*>?): Int = checkHresult(abiIWMPSubscriptionService_3(ptr, hwnd, pMedia, pfAllowPlay))
    fun allowPlay(hwnd: CValuesRef<*>?, pMedia: CValuesRef<*>?, pfAllowPlay: CValuesRef<*>?): Int = memScoped { allowPlay(hwnd?.getPointer(this), pMedia?.getPointer(this), pfAllowPlay?.getPointer(this)) }
    fun allowCDBurn(hwnd: CPointer<*>?, pPlaylist: CPointer<*>?, pfAllowBurn: CPointer<*>?): Int = checkHresult(abiIWMPSubscriptionService_4(ptr, hwnd, pPlaylist, pfAllowBurn))
    fun allowCDBurn(hwnd: CValuesRef<*>?, pPlaylist: CValuesRef<*>?, pfAllowBurn: CValuesRef<*>?): Int = memScoped { allowCDBurn(hwnd?.getPointer(this), pPlaylist?.getPointer(this), pfAllowBurn?.getPointer(this)) }
    fun allowPDATransfer(hwnd: CPointer<*>?, pPlaylist: CPointer<*>?, pfAllowTransfer: CPointer<*>?): Int = checkHresult(abiIWMPSubscriptionService_5(ptr, hwnd, pPlaylist, pfAllowTransfer))
    fun allowPDATransfer(hwnd: CValuesRef<*>?, pPlaylist: CValuesRef<*>?, pfAllowTransfer: CValuesRef<*>?): Int = memScoped { allowPDATransfer(hwnd?.getPointer(this), pPlaylist?.getPointer(this), pfAllowTransfer?.getPointer(this)) }
    fun startBackgroundProcessing(hwnd: CPointer<*>?): Int = checkHresult(abiIWMPSubscriptionService_6(ptr, hwnd))
    fun startBackgroundProcessing(hwnd: CValuesRef<*>?): Int = memScoped { startBackgroundProcessing(hwnd?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x376055f8u, 0x2a59u, 0x4a73u, 0x9501dca5273a7a10uL)
    }
}

interface IWMPSubscriptionServiceImpl {
    fun allowPlay(hwnd: COpaquePointer?, pMedia: COpaquePointer?, pfAllowPlay: COpaquePointer?): Int
    fun allowCDBurn(hwnd: COpaquePointer?, pPlaylist: COpaquePointer?, pfAllowBurn: COpaquePointer?): Int
    fun allowPDATransfer(hwnd: COpaquePointer?, pPlaylist: COpaquePointer?, pfAllowTransfer: COpaquePointer?): Int
    fun startBackgroundProcessing(hwnd: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x376055f8u, 0x2a59u, 0x4a73u, 0x9501dca5273a7a10uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x376055f8u, 0x2a59u, 0x4a73u, 0x9501dca5273a7a10uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWMPSubscriptionServiceImpl).allowPlay(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWMPSubscriptionServiceImpl).allowCDBurn(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWMPSubscriptionServiceImpl).allowPDATransfer(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPSubscriptionServiceImpl).startBackgroundProcessing(a0) } },
            ))
        }
    }
}

private fun abiIWMPSubscriptionService2_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWMPSubscriptionService2_8(self: COpaquePointer?, a0: Int): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIWMPSubscriptionService2_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWMPSubscriptionService2_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

open class IWMPSubscriptionService2(ptr: COpaquePointer) : IWMPSubscriptionService(ptr) {
    fun stopBackgroundProcessing(): Int = checkHresult(abiIWMPSubscriptionService2_7(ptr))
    fun serviceEvent(event: Int): Int = checkHresult(abiIWMPSubscriptionService2_8(ptr, event))
    fun deviceAvailable(bstrDeviceName: CPointer<*>?, pCB: CPointer<*>?): Int = checkHresult(abiIWMPSubscriptionService2_9(ptr, bstrDeviceName, pCB))
    fun deviceAvailable(bstrDeviceName: CValuesRef<*>?, pCB: CValuesRef<*>?): Int = memScoped { deviceAvailable(bstrDeviceName?.getPointer(this), pCB?.getPointer(this)) }
    fun prepareForSync(bstrFilename: CPointer<*>?, bstrDeviceName: CPointer<*>?, pCB: CPointer<*>?): Int = checkHresult(abiIWMPSubscriptionService2_10(ptr, bstrFilename, bstrDeviceName, pCB))
    fun prepareForSync(bstrFilename: CValuesRef<*>?, bstrDeviceName: CValuesRef<*>?, pCB: CValuesRef<*>?): Int = memScoped { prepareForSync(bstrFilename?.getPointer(this), bstrDeviceName?.getPointer(this), pCB?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa94c120eu, 0xd600u, 0x4ec6u, 0xb05eec9d56d84de0uL)
    }
}

interface IWMPSubscriptionService2Impl : IWMPSubscriptionServiceImpl {
    fun stopBackgroundProcessing(): Int
    fun serviceEvent(event: Int): Int
    fun deviceAvailable(bstrDeviceName: COpaquePointer?, pCB: COpaquePointer?): Int
    fun prepareForSync(bstrFilename: COpaquePointer?, bstrDeviceName: COpaquePointer?, pCB: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa94c120eu, 0xd600u, 0x4ec6u, 0xb05eec9d56d84de0uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa94c120eu, 0xd600u, 0x4ec6u, 0xb05eec9d56d84de0uL), guidOf(0x376055f8u, 0x2a59u, 0x4a73u, 0x9501dca5273a7a10uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWMPSubscriptionService2Impl).allowPlay(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWMPSubscriptionService2Impl).allowCDBurn(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWMPSubscriptionService2Impl).allowPDATransfer(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPSubscriptionService2Impl).startBackgroundProcessing(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMPSubscriptionService2Impl).stopBackgroundProcessing() } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IWMPSubscriptionService2Impl).serviceEvent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMPSubscriptionService2Impl).deviceAvailable(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWMPSubscriptionService2Impl).prepareForSync(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIWMPSubscriptionServiceCallback_3(self: COpaquePointer?, a0: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class IWMPSubscriptionServiceCallback(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun onComplete(hrResult: Int): Int = checkHresult(abiIWMPSubscriptionServiceCallback_3(ptr, hrResult))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdd01d127u, 0x2dc2u, 0x4c3au, 0x876e63312079f9b0uL)
    }
}

interface IWMPSubscriptionServiceCallbackImpl {
    fun onComplete(hrResult: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdd01d127u, 0x2dc2u, 0x4c3au, 0x876e63312079f9b0uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xdd01d127u, 0x2dc2u, 0x4c3au, 0x876e63312079f9b0uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IWMPSubscriptionServiceCallbackImpl).onComplete(a0) } },
            ))
        }
    }
}

private fun abiIWMPSyncDevice_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPSyncDevice_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPSyncDevice_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPSyncDevice_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPSyncDevice_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPSyncDevice_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPSyncDevice_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPSyncDevice_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPSyncDevice_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPSyncDevice_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWMPSyncDevice_13(self: COpaquePointer?, a0: Short): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIWMPSyncDevice_14(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWMPSyncDevice_15(self: COpaquePointer?): Int = method(self, 15).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWMPSyncDevice_16(self: COpaquePointer?): Int = method(self, 16).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWMPSyncDevice_17(self: COpaquePointer?): Int = method(self, 17).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWMPSyncDevice_18(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IWMPSyncDevice(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun get_friendlyName(pbstrName: CPointer<*>?): Int = checkHresult(abiIWMPSyncDevice_3(ptr, pbstrName))
    fun get_friendlyName(pbstrName: CValuesRef<*>?): Int = memScoped { get_friendlyName(pbstrName?.getPointer(this)) }
    fun put_friendlyName(bstrName: CPointer<*>?): Int = checkHresult(abiIWMPSyncDevice_4(ptr, bstrName))
    fun put_friendlyName(bstrName: CValuesRef<*>?): Int = memScoped { put_friendlyName(bstrName?.getPointer(this)) }
    fun get_deviceName(pbstrName: CPointer<*>?): Int = checkHresult(abiIWMPSyncDevice_5(ptr, pbstrName))
    fun get_deviceName(pbstrName: CValuesRef<*>?): Int = memScoped { get_deviceName(pbstrName?.getPointer(this)) }
    fun get_deviceId(pbstrDeviceId: CPointer<*>?): Int = checkHresult(abiIWMPSyncDevice_6(ptr, pbstrDeviceId))
    fun get_deviceId(pbstrDeviceId: CValuesRef<*>?): Int = memScoped { get_deviceId(pbstrDeviceId?.getPointer(this)) }
    fun get_partnershipIndex(plIndex: CPointer<*>?): Int = checkHresult(abiIWMPSyncDevice_7(ptr, plIndex))
    fun get_partnershipIndex(plIndex: CValuesRef<*>?): Int = memScoped { get_partnershipIndex(plIndex?.getPointer(this)) }
    fun get_connected(pvbConnected: CPointer<*>?): Int = checkHresult(abiIWMPSyncDevice_8(ptr, pvbConnected))
    fun get_connected(pvbConnected: CValuesRef<*>?): Int = memScoped { get_connected(pvbConnected?.getPointer(this)) }
    fun get_status(pwmpds: CPointer<*>?): Int = checkHresult(abiIWMPSyncDevice_9(ptr, pwmpds))
    fun get_status(pwmpds: CValuesRef<*>?): Int = memScoped { get_status(pwmpds?.getPointer(this)) }
    fun get_syncState(pwmpss: CPointer<*>?): Int = checkHresult(abiIWMPSyncDevice_10(ptr, pwmpss))
    fun get_syncState(pwmpss: CValuesRef<*>?): Int = memScoped { get_syncState(pwmpss?.getPointer(this)) }
    fun get_progress(plProgress: CPointer<*>?): Int = checkHresult(abiIWMPSyncDevice_11(ptr, plProgress))
    fun get_progress(plProgress: CValuesRef<*>?): Int = memScoped { get_progress(plProgress?.getPointer(this)) }
    fun getItemInfo(bstrItemName: CPointer<*>?, pbstrVal: CPointer<*>?): Int = checkHresult(abiIWMPSyncDevice_12(ptr, bstrItemName, pbstrVal))
    fun getItemInfo(bstrItemName: CValuesRef<*>?, pbstrVal: CValuesRef<*>?): Int = memScoped { getItemInfo(bstrItemName?.getPointer(this), pbstrVal?.getPointer(this)) }
    fun createPartnership(vbShowUI: Short): Int = checkHresult(abiIWMPSyncDevice_13(ptr, vbShowUI))
    fun deletePartnership(): Int = checkHresult(abiIWMPSyncDevice_14(ptr))
    fun start(): Int = checkHresult(abiIWMPSyncDevice_15(ptr))
    fun stop(): Int = checkHresult(abiIWMPSyncDevice_16(ptr))
    fun showSettings(): Int = checkHresult(abiIWMPSyncDevice_17(ptr))
    fun isIdentical(pDevice: CPointer<*>?, pvbool: CPointer<*>?): Int = checkHresult(abiIWMPSyncDevice_18(ptr, pDevice, pvbool))
    fun isIdentical(pDevice: CValuesRef<*>?, pvbool: CValuesRef<*>?): Int = memScoped { isIdentical(pDevice?.getPointer(this), pvbool?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x82a2986cu, 0x293u, 0x4fd0u, 0xb279b21b86c058beuL)
    }
}

interface IWMPSyncDeviceImpl {
    fun get_friendlyName(pbstrName: COpaquePointer?): Int
    fun put_friendlyName(bstrName: COpaquePointer?): Int
    fun get_deviceName(pbstrName: COpaquePointer?): Int
    fun get_deviceId(pbstrDeviceId: COpaquePointer?): Int
    fun get_partnershipIndex(plIndex: COpaquePointer?): Int
    fun get_connected(pvbConnected: COpaquePointer?): Int
    fun get_status(pwmpds: COpaquePointer?): Int
    fun get_syncState(pwmpss: COpaquePointer?): Int
    fun get_progress(plProgress: COpaquePointer?): Int
    fun getItemInfo(bstrItemName: COpaquePointer?, pbstrVal: COpaquePointer?): Int
    fun createPartnership(vbShowUI: Short): Int
    fun deletePartnership(): Int
    fun start(): Int
    fun stop(): Int
    fun showSettings(): Int
    fun isIdentical(pDevice: COpaquePointer?, pvbool: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x82a2986cu, 0x293u, 0x4fd0u, 0xb279b21b86c058beuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x82a2986cu, 0x293u, 0x4fd0u, 0xb279b21b86c058beuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPSyncDeviceImpl).get_friendlyName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPSyncDeviceImpl).put_friendlyName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPSyncDeviceImpl).get_deviceName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPSyncDeviceImpl).get_deviceId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPSyncDeviceImpl).get_partnershipIndex(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPSyncDeviceImpl).get_connected(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPSyncDeviceImpl).get_status(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPSyncDeviceImpl).get_syncState(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPSyncDeviceImpl).get_progress(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMPSyncDeviceImpl).getItemInfo(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IWMPSyncDeviceImpl).createPartnership(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMPSyncDeviceImpl).deletePartnership() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMPSyncDeviceImpl).start() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMPSyncDeviceImpl).stop() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMPSyncDeviceImpl).showSettings() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMPSyncDeviceImpl).isIdentical(a0, a1) } },
            ))
        }
    }
}

private fun abiIWMPSyncDevice2_19(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IWMPSyncDevice2(ptr: COpaquePointer) : IWMPSyncDevice(ptr) {
    fun setItemInfo(bstrItemName: CPointer<*>?, bstrVal: CPointer<*>?): Int = checkHresult(abiIWMPSyncDevice2_19(ptr, bstrItemName, bstrVal))
    fun setItemInfo(bstrItemName: CValuesRef<*>?, bstrVal: CValuesRef<*>?): Int = memScoped { setItemInfo(bstrItemName?.getPointer(this), bstrVal?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x88afb4b2u, 0x140au, 0x44d2u, 0x91e64543da467cd1uL)
    }
}

interface IWMPSyncDevice2Impl : IWMPSyncDeviceImpl {
    fun setItemInfo(bstrItemName: COpaquePointer?, bstrVal: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x88afb4b2u, 0x140au, 0x44d2u, 0x91e64543da467cd1uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x88afb4b2u, 0x140au, 0x44d2u, 0x91e64543da467cd1uL), guidOf(0x82a2986cu, 0x293u, 0x4fd0u, 0xb279b21b86c058beuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPSyncDevice2Impl).get_friendlyName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPSyncDevice2Impl).put_friendlyName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPSyncDevice2Impl).get_deviceName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPSyncDevice2Impl).get_deviceId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPSyncDevice2Impl).get_partnershipIndex(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPSyncDevice2Impl).get_connected(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPSyncDevice2Impl).get_status(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPSyncDevice2Impl).get_syncState(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPSyncDevice2Impl).get_progress(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMPSyncDevice2Impl).getItemInfo(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IWMPSyncDevice2Impl).createPartnership(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMPSyncDevice2Impl).deletePartnership() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMPSyncDevice2Impl).start() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMPSyncDevice2Impl).stop() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMPSyncDevice2Impl).showSettings() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMPSyncDevice2Impl).isIdentical(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMPSyncDevice2Impl).setItemInfo(a0, a1) } },
            ))
        }
    }
}

private fun abiIWMPSyncDevice3_20(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWMPSyncDevice3_21(self: COpaquePointer?): Int = method(self, 21).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IWMPSyncDevice3(ptr: COpaquePointer) : IWMPSyncDevice2(ptr) {
    fun estimateSyncSize(pNonRulePlaylist: CPointer<*>?, pRulesPlaylist: CPointer<*>?): Int = checkHresult(abiIWMPSyncDevice3_20(ptr, pNonRulePlaylist, pRulesPlaylist))
    fun estimateSyncSize(pNonRulePlaylist: CValuesRef<*>?, pRulesPlaylist: CValuesRef<*>?): Int = memScoped { estimateSyncSize(pNonRulePlaylist?.getPointer(this), pRulesPlaylist?.getPointer(this)) }
    fun cancelEstimation(): Int = checkHresult(abiIWMPSyncDevice3_21(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb22c85f9u, 0x263cu, 0x4372u, 0xa0dab518db9b4098uL)
    }
}

interface IWMPSyncDevice3Impl : IWMPSyncDevice2Impl {
    fun estimateSyncSize(pNonRulePlaylist: COpaquePointer?, pRulesPlaylist: COpaquePointer?): Int
    fun cancelEstimation(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb22c85f9u, 0x263cu, 0x4372u, 0xa0dab518db9b4098uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb22c85f9u, 0x263cu, 0x4372u, 0xa0dab518db9b4098uL), guidOf(0x88afb4b2u, 0x140au, 0x44d2u, 0x91e64543da467cd1uL), guidOf(0x82a2986cu, 0x293u, 0x4fd0u, 0xb279b21b86c058beuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPSyncDevice3Impl).get_friendlyName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPSyncDevice3Impl).put_friendlyName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPSyncDevice3Impl).get_deviceName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPSyncDevice3Impl).get_deviceId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPSyncDevice3Impl).get_partnershipIndex(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPSyncDevice3Impl).get_connected(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPSyncDevice3Impl).get_status(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPSyncDevice3Impl).get_syncState(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPSyncDevice3Impl).get_progress(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMPSyncDevice3Impl).getItemInfo(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IWMPSyncDevice3Impl).createPartnership(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMPSyncDevice3Impl).deletePartnership() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMPSyncDevice3Impl).start() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMPSyncDevice3Impl).stop() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMPSyncDevice3Impl).showSettings() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMPSyncDevice3Impl).isIdentical(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMPSyncDevice3Impl).setItemInfo(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMPSyncDevice3Impl).estimateSyncSize(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMPSyncDevice3Impl).cancelEstimation() } },
            ))
        }
    }
}

private fun abiIWMPSyncServices_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPSyncServices_4(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

open class IWMPSyncServices(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun get_deviceCount(plCount: CPointer<*>?): Int = checkHresult(abiIWMPSyncServices_3(ptr, plCount))
    fun get_deviceCount(plCount: CValuesRef<*>?): Int = memScoped { get_deviceCount(plCount?.getPointer(this)) }
    fun getDevice(lIndex: Int, ppDevice: CPointer<*>?): Int = checkHresult(abiIWMPSyncServices_4(ptr, lIndex, ppDevice))
    fun getDevice(lIndex: Int, ppDevice: CValuesRef<*>?): Int = memScoped { getDevice(lIndex, ppDevice?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8b5050ffu, 0xe0a4u, 0x4808u, 0xb3a8893a9e1ed894uL)
    }
}

interface IWMPSyncServicesImpl {
    fun get_deviceCount(plCount: COpaquePointer?): Int
    fun getDevice(lIndex: Int, ppDevice: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8b5050ffu, 0xe0a4u, 0x4808u, 0xb3a8893a9e1ed894uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x8b5050ffu, 0xe0a4u, 0x4808u, 0xb3a8893a9e1ed894uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPSyncServicesImpl).get_deviceCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IWMPSyncServicesImpl).getDevice(a0, a1) } },
            ))
        }
    }
}

private fun abiIWMPTranscodePolicy_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IWMPTranscodePolicy(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun allowTranscode(pvbAllow: CPointer<*>?): Int = checkHresult(abiIWMPTranscodePolicy_3(ptr, pvbAllow))
    fun allowTranscode(pvbAllow: CValuesRef<*>?): Int = memScoped { allowTranscode(pvbAllow?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb64cbac3u, 0x401cu, 0x4327u, 0xa3e8b9feb3a8c25cuL)
    }
}

interface IWMPTranscodePolicyImpl {
    fun allowTranscode(pvbAllow: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb64cbac3u, 0x401cu, 0x4327u, 0xa3e8b9feb3a8c25cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb64cbac3u, 0x401cu, 0x4327u, 0xa3e8b9feb3a8c25cuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPTranscodePolicyImpl).allowTranscode(a0) } },
            ))
        }
    }
}

private fun abiIWMPUserEventSink_3(self: COpaquePointer?, a0: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class IWMPUserEventSink(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun NotifyUserEvent(EventCode: Int): Int = checkHresult(abiIWMPUserEventSink_3(ptr, EventCode))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcfccfa72u, 0xc343u, 0x48c3u, 0xa2deb7a4402e39f2uL)
    }
}

interface IWMPUserEventSinkImpl {
    fun NotifyUserEvent(EventCode: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcfccfa72u, 0xc343u, 0x48c3u, 0xa2deb7a4402e39f2uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xcfccfa72u, 0xc343u, 0x48c3u, 0xa2deb7a4402e39f2uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IWMPUserEventSinkImpl).NotifyUserEvent(a0) } },
            ))
        }
    }
}

private fun abiIWMPVideoRenderConfig_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IWMPVideoRenderConfig(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun put_presenterActivate(pActivate: CPointer<*>?): Int = checkHresult(abiIWMPVideoRenderConfig_3(ptr, pActivate))
    fun put_presenterActivate(pActivate: CValuesRef<*>?): Int = memScoped { put_presenterActivate(pActivate?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6d6cf803u, 0x1ec0u, 0x4c8du, 0xb3caf18e27282074uL)
    }
}

interface IWMPVideoRenderConfigImpl {
    fun put_presenterActivate(pActivate: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6d6cf803u, 0x1ec0u, 0x4c8du, 0xb3caf18e27282074uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x6d6cf803u, 0x1ec0u, 0x4c8du, 0xb3caf18e27282074uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPVideoRenderConfigImpl).put_presenterActivate(a0) } },
            ))
        }
    }
}

private fun abiIWMPWindowMessageSink_3(self: COpaquePointer?, a0: UInt, a1: ULong, a2: Long, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toLong(), a2, address(a3), address(a4))

open class IWMPWindowMessageSink(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnWindowMessage(uMsg: UInt, wparam: ULong, lparam: Long, plRet: CPointer<*>?, pfHandled: CPointer<*>?): Int = checkHresult(abiIWMPWindowMessageSink_3(ptr, uMsg, wparam, lparam, plRet, pfHandled))
    fun OnWindowMessage(uMsg: UInt, wparam: ULong, lparam: Long, plRet: CValuesRef<*>?, pfHandled: CValuesRef<*>?): Int = memScoped { OnWindowMessage(uMsg, wparam, lparam, plRet?.getPointer(this), pfHandled?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3a0daa30u, 0x908du, 0x4789u, 0xba87aed879b5c49buL)
    }
}

interface IWMPWindowMessageSinkImpl {
    fun OnWindowMessage(uMsg: UInt, wparam: ULong, lparam: Long, plRet: COpaquePointer?, pfHandled: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3a0daa30u, 0x908du, 0x4789u, 0xba87aed879b5c49buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3a0daa30u, 0x908du, 0x4789u, 0xba87aed879b5c49buL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: ULong, a2: Long, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IWMPWindowMessageSinkImpl).OnWindowMessage(a0, a1, a2, a3, a4) } },
            ))
        }
    }
}

private fun abiIXFeed_3(self: COpaquePointer?, a0: UInt, a1: Int, a2: Int, a3: Int, a4: Int, a5: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Int, Int, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1, a2, a3, a4, address(a5))

private fun abiIXFeed_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXFeed_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXFeed_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXFeed_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXFeed_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXFeed_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXFeed_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXFeed_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIXFeed_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXFeed_13(self: COpaquePointer?): Int = method(self, 13).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIXFeed_14(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIXFeed_15(self: COpaquePointer?): Int = method(self, 15).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIXFeed_16(self: COpaquePointer?): Int = method(self, 16).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIXFeed_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXFeed_18(self: COpaquePointer?, a0: Int): Int = method(self, 18).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIXFeed_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXFeed_20(self: COpaquePointer?, a0: UInt): Int = method(self, 20).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIXFeed_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXFeed_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXFeed_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXFeed_24(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIXFeed_25(self: COpaquePointer?): Int = method(self, 25).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIXFeed_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXFeed_27(self: COpaquePointer?, a0: UInt): Int = method(self, 27).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIXFeed_28(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXFeed_29(self: COpaquePointer?, a0: Int): Int = method(self, 29).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIXFeed_30(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXFeed_31(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXFeed_32(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 32).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIXFeed_33(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 33).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXFeed_34(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 34).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXFeed_35(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 35).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXFeed_36(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 36).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXFeed_37(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 37).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXFeed_38(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 38).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXFeed_39(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 39).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXFeed_40(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 40).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXFeed_41(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 41).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXFeed_42(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 42).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXFeed_43(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 43).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXFeed_44(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 44).toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(self), a0, a1, address(a2), address(a3))

private fun abiIXFeed_45(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 45).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXFeed_46(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 46).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IXFeed(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Xml(uiItemCount: UInt, sortProperty: Int, sortOrder: Int, filterFlags: Int, includeFlags: Int, pps: CPointer<*>?): Int = checkHresult(abiIXFeed_3(ptr, uiItemCount, sortProperty, sortOrder, filterFlags, includeFlags, pps))
    fun Xml(uiItemCount: UInt, sortProperty: Int, sortOrder: Int, filterFlags: Int, includeFlags: Int, pps: CValuesRef<*>?): Int = memScoped { Xml(uiItemCount, sortProperty, sortOrder, filterFlags, includeFlags, pps?.getPointer(this)) }
    fun Name(ppszName: CPointer<*>?): Int = checkHresult(abiIXFeed_4(ptr, ppszName))
    fun Name(ppszName: CValuesRef<*>?): Int = memScoped { Name(ppszName?.getPointer(this)) }
    fun Rename(pszName: CPointer<*>?): Int = checkHresult(abiIXFeed_5(ptr, pszName))
    fun Rename(pszName: CValuesRef<*>?): Int = memScoped { Rename(pszName?.getPointer(this)) }
    fun Url(ppszUrl: CPointer<*>?): Int = checkHresult(abiIXFeed_6(ptr, ppszUrl))
    fun Url(ppszUrl: CValuesRef<*>?): Int = memScoped { Url(ppszUrl?.getPointer(this)) }
    fun SetUrl(pszUrl: CPointer<*>?): Int = checkHresult(abiIXFeed_7(ptr, pszUrl))
    fun SetUrl(pszUrl: CValuesRef<*>?): Int = memScoped { SetUrl(pszUrl?.getPointer(this)) }
    fun LocalId(pguid: CPointer<*>?): Int = checkHresult(abiIXFeed_8(ptr, pguid))
    fun LocalId(pguid: CValuesRef<*>?): Int = memScoped { LocalId(pguid?.getPointer(this)) }
    fun Path(ppszPath: CPointer<*>?): Int = checkHresult(abiIXFeed_9(ptr, ppszPath))
    fun Path(ppszPath: CValuesRef<*>?): Int = memScoped { Path(ppszPath?.getPointer(this)) }
    fun Move(pszPath: CPointer<*>?): Int = checkHresult(abiIXFeed_10(ptr, pszPath))
    fun Move(pszPath: CValuesRef<*>?): Int = memScoped { Move(pszPath?.getPointer(this)) }
    fun Parent(riid: CPointer<*>?, ppv: CPointer<*>?): Int = checkHresult(abiIXFeed_11(ptr, riid, ppv))
    fun Parent(riid: CValuesRef<*>?, ppv: CValuesRef<*>?): Int = memScoped { Parent(riid?.getPointer(this), ppv?.getPointer(this)) }
    fun LastWriteTime(pstLastWriteTime: CPointer<*>?): Int = checkHresult(abiIXFeed_12(ptr, pstLastWriteTime))
    fun LastWriteTime(pstLastWriteTime: CValuesRef<*>?): Int = memScoped { LastWriteTime(pstLastWriteTime?.getPointer(this)) }
    fun Delete(): Int = checkHresult(abiIXFeed_13(ptr))
    fun Download(): Int = checkHresult(abiIXFeed_14(ptr))
    fun AsyncDownload(): Int = checkHresult(abiIXFeed_15(ptr))
    fun CancelAsyncDownload(): Int = checkHresult(abiIXFeed_16(ptr))
    fun SyncSetting(pfss: CPointer<*>?): Int = checkHresult(abiIXFeed_17(ptr, pfss))
    fun SyncSetting(pfss: CValuesRef<*>?): Int = memScoped { SyncSetting(pfss?.getPointer(this)) }
    fun SetSyncSetting(fss: Int): Int = checkHresult(abiIXFeed_18(ptr, fss))
    fun Interval(puiInterval: CPointer<*>?): Int = checkHresult(abiIXFeed_19(ptr, puiInterval))
    fun Interval(puiInterval: CValuesRef<*>?): Int = memScoped { Interval(puiInterval?.getPointer(this)) }
    fun SetInterval(uiInterval: UInt): Int = checkHresult(abiIXFeed_20(ptr, uiInterval))
    fun LastDownloadTime(pstLastDownloadTime: CPointer<*>?): Int = checkHresult(abiIXFeed_21(ptr, pstLastDownloadTime))
    fun LastDownloadTime(pstLastDownloadTime: CValuesRef<*>?): Int = memScoped { LastDownloadTime(pstLastDownloadTime?.getPointer(this)) }
    fun LocalEnclosurePath(ppszPath: CPointer<*>?): Int = checkHresult(abiIXFeed_22(ptr, ppszPath))
    fun LocalEnclosurePath(ppszPath: CValuesRef<*>?): Int = memScoped { LocalEnclosurePath(ppszPath?.getPointer(this)) }
    fun Items(ppfe: CPointer<*>?): Int = checkHresult(abiIXFeed_23(ptr, ppfe))
    fun Items(ppfe: CValuesRef<*>?): Int = memScoped { Items(ppfe?.getPointer(this)) }
    fun GetItem(uiId: UInt, riid: CPointer<*>?, ppv: CPointer<*>?): Int = checkHresult(abiIXFeed_24(ptr, uiId, riid, ppv))
    fun GetItem(uiId: UInt, riid: CValuesRef<*>?, ppv: CValuesRef<*>?): Int = memScoped { GetItem(uiId, riid?.getPointer(this), ppv?.getPointer(this)) }
    fun MarkAllItemsRead(): Int = checkHresult(abiIXFeed_25(ptr))
    fun MaxItemCount(puiMaxItemCount: CPointer<*>?): Int = checkHresult(abiIXFeed_26(ptr, puiMaxItemCount))
    fun MaxItemCount(puiMaxItemCount: CValuesRef<*>?): Int = memScoped { MaxItemCount(puiMaxItemCount?.getPointer(this)) }
    fun SetMaxItemCount(uiMaxItemCount: UInt): Int = checkHresult(abiIXFeed_27(ptr, uiMaxItemCount))
    fun DownloadEnclosuresAutomatically(pbDownloadEnclosuresAutomatically: CPointer<*>?): Int = checkHresult(abiIXFeed_28(ptr, pbDownloadEnclosuresAutomatically))
    fun DownloadEnclosuresAutomatically(pbDownloadEnclosuresAutomatically: CValuesRef<*>?): Int = memScoped { DownloadEnclosuresAutomatically(pbDownloadEnclosuresAutomatically?.getPointer(this)) }
    fun SetDownloadEnclosuresAutomatically(bDownloadEnclosuresAutomatically: Int): Int = checkHresult(abiIXFeed_29(ptr, bDownloadEnclosuresAutomatically))
    fun DownloadStatus(pfds: CPointer<*>?): Int = checkHresult(abiIXFeed_30(ptr, pfds))
    fun DownloadStatus(pfds: CValuesRef<*>?): Int = memScoped { DownloadStatus(pfds?.getPointer(this)) }
    fun LastDownloadError(pfde: CPointer<*>?): Int = checkHresult(abiIXFeed_31(ptr, pfde))
    fun LastDownloadError(pfde: CValuesRef<*>?): Int = memScoped { LastDownloadError(pfde?.getPointer(this)) }
    fun Merge(pStream: CPointer<*>?, pszUrl: CPointer<*>?): Int = checkHresult(abiIXFeed_32(ptr, pStream, pszUrl))
    fun Merge(pStream: CValuesRef<*>?, pszUrl: CValuesRef<*>?): Int = memScoped { Merge(pStream?.getPointer(this), pszUrl?.getPointer(this)) }
    fun DownloadUrl(ppszUrl: CPointer<*>?): Int = checkHresult(abiIXFeed_33(ptr, ppszUrl))
    fun DownloadUrl(ppszUrl: CValuesRef<*>?): Int = memScoped { DownloadUrl(ppszUrl?.getPointer(this)) }
    fun Title(ppszTitle: CPointer<*>?): Int = checkHresult(abiIXFeed_34(ptr, ppszTitle))
    fun Title(ppszTitle: CValuesRef<*>?): Int = memScoped { Title(ppszTitle?.getPointer(this)) }
    fun Description(ppszDescription: CPointer<*>?): Int = checkHresult(abiIXFeed_35(ptr, ppszDescription))
    fun Description(ppszDescription: CValuesRef<*>?): Int = memScoped { Description(ppszDescription?.getPointer(this)) }
    fun Link(ppszHomePage: CPointer<*>?): Int = checkHresult(abiIXFeed_36(ptr, ppszHomePage))
    fun Link(ppszHomePage: CValuesRef<*>?): Int = memScoped { Link(ppszHomePage?.getPointer(this)) }
    fun Image(ppszImageUrl: CPointer<*>?): Int = checkHresult(abiIXFeed_37(ptr, ppszImageUrl))
    fun Image(ppszImageUrl: CValuesRef<*>?): Int = memScoped { Image(ppszImageUrl?.getPointer(this)) }
    fun LastBuildDate(pstLastBuildDate: CPointer<*>?): Int = checkHresult(abiIXFeed_38(ptr, pstLastBuildDate))
    fun LastBuildDate(pstLastBuildDate: CValuesRef<*>?): Int = memScoped { LastBuildDate(pstLastBuildDate?.getPointer(this)) }
    fun PubDate(pstPubDate: CPointer<*>?): Int = checkHresult(abiIXFeed_39(ptr, pstPubDate))
    fun PubDate(pstPubDate: CValuesRef<*>?): Int = memScoped { PubDate(pstPubDate?.getPointer(this)) }
    fun Ttl(puiTtl: CPointer<*>?): Int = checkHresult(abiIXFeed_40(ptr, puiTtl))
    fun Ttl(puiTtl: CValuesRef<*>?): Int = memScoped { Ttl(puiTtl?.getPointer(this)) }
    fun Language(ppszLanguage: CPointer<*>?): Int = checkHresult(abiIXFeed_41(ptr, ppszLanguage))
    fun Language(ppszLanguage: CValuesRef<*>?): Int = memScoped { Language(ppszLanguage?.getPointer(this)) }
    fun Copyright(ppszCopyright: CPointer<*>?): Int = checkHresult(abiIXFeed_42(ptr, ppszCopyright))
    fun Copyright(ppszCopyright: CValuesRef<*>?): Int = memScoped { Copyright(ppszCopyright?.getPointer(this)) }
    fun IsList(pbIsList: CPointer<*>?): Int = checkHresult(abiIXFeed_43(ptr, pbIsList))
    fun IsList(pbIsList: CValuesRef<*>?): Int = memScoped { IsList(pbIsList?.getPointer(this)) }
    fun GetWatcher(scope: Int, mask: Int, riid: CPointer<*>?, ppv: CPointer<*>?): Int = checkHresult(abiIXFeed_44(ptr, scope, mask, riid, ppv))
    fun GetWatcher(scope: Int, mask: Int, riid: CValuesRef<*>?, ppv: CValuesRef<*>?): Int = memScoped { GetWatcher(scope, mask, riid?.getPointer(this), ppv?.getPointer(this)) }
    fun UnreadItemCount(puiUnreadItemCount: CPointer<*>?): Int = checkHresult(abiIXFeed_45(ptr, puiUnreadItemCount))
    fun UnreadItemCount(puiUnreadItemCount: CValuesRef<*>?): Int = memScoped { UnreadItemCount(puiUnreadItemCount?.getPointer(this)) }
    fun ItemCount(puiItemCount: CPointer<*>?): Int = checkHresult(abiIXFeed_46(ptr, puiItemCount))
    fun ItemCount(puiItemCount: CValuesRef<*>?): Int = memScoped { ItemCount(puiItemCount?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa44179a4u, 0xe0f6u, 0x403bu, 0xaf8dd080f425a451uL)
    }
}

interface IXFeedImpl {
    fun Xml(uiItemCount: UInt, sortProperty: Int, sortOrder: Int, filterFlags: Int, includeFlags: Int, pps: COpaquePointer?): Int
    fun Name(ppszName: COpaquePointer?): Int
    fun Rename(pszName: COpaquePointer?): Int
    fun Url(ppszUrl: COpaquePointer?): Int
    fun SetUrl(pszUrl: COpaquePointer?): Int
    fun LocalId(pguid: COpaquePointer?): Int
    fun Path(ppszPath: COpaquePointer?): Int
    fun Move(pszPath: COpaquePointer?): Int
    fun Parent(riid: COpaquePointer?, ppv: COpaquePointer?): Int
    fun LastWriteTime(pstLastWriteTime: COpaquePointer?): Int
    fun Delete(): Int
    fun Download(): Int
    fun AsyncDownload(): Int
    fun CancelAsyncDownload(): Int
    fun SyncSetting(pfss: COpaquePointer?): Int
    fun SetSyncSetting(fss: Int): Int
    fun Interval(puiInterval: COpaquePointer?): Int
    fun SetInterval(uiInterval: UInt): Int
    fun LastDownloadTime(pstLastDownloadTime: COpaquePointer?): Int
    fun LocalEnclosurePath(ppszPath: COpaquePointer?): Int
    fun Items(ppfe: COpaquePointer?): Int
    fun GetItem(uiId: UInt, riid: COpaquePointer?, ppv: COpaquePointer?): Int
    fun MarkAllItemsRead(): Int
    fun MaxItemCount(puiMaxItemCount: COpaquePointer?): Int
    fun SetMaxItemCount(uiMaxItemCount: UInt): Int
    fun DownloadEnclosuresAutomatically(pbDownloadEnclosuresAutomatically: COpaquePointer?): Int
    fun SetDownloadEnclosuresAutomatically(bDownloadEnclosuresAutomatically: Int): Int
    fun DownloadStatus(pfds: COpaquePointer?): Int
    fun LastDownloadError(pfde: COpaquePointer?): Int
    fun Merge(pStream: COpaquePointer?, pszUrl: COpaquePointer?): Int
    fun DownloadUrl(ppszUrl: COpaquePointer?): Int
    fun Title(ppszTitle: COpaquePointer?): Int
    fun Description(ppszDescription: COpaquePointer?): Int
    fun Link(ppszHomePage: COpaquePointer?): Int
    fun Image(ppszImageUrl: COpaquePointer?): Int
    fun LastBuildDate(pstLastBuildDate: COpaquePointer?): Int
    fun PubDate(pstPubDate: COpaquePointer?): Int
    fun Ttl(puiTtl: COpaquePointer?): Int
    fun Language(ppszLanguage: COpaquePointer?): Int
    fun Copyright(ppszCopyright: COpaquePointer?): Int
    fun IsList(pbIsList: COpaquePointer?): Int
    fun GetWatcher(scope: Int, mask: Int, riid: COpaquePointer?, ppv: COpaquePointer?): Int
    fun UnreadItemCount(puiUnreadItemCount: COpaquePointer?): Int
    fun ItemCount(puiItemCount: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa44179a4u, 0xe0f6u, 0x403bu, 0xaf8dd080f425a451uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa44179a4u, 0xe0f6u, 0x403bu, 0xaf8dd080f425a451uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: Int, a2: Int, a3: Int, a4: Int, a5: COpaquePointer? -> implemented(self) { (it as IXFeedImpl).Xml(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXFeedImpl).Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXFeedImpl).Rename(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXFeedImpl).Url(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXFeedImpl).SetUrl(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXFeedImpl).LocalId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXFeedImpl).Path(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXFeedImpl).Move(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXFeedImpl).Parent(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXFeedImpl).LastWriteTime(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IXFeedImpl).Delete() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IXFeedImpl).Download() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IXFeedImpl).AsyncDownload() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IXFeedImpl).CancelAsyncDownload() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXFeedImpl).SyncSetting(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IXFeedImpl).SetSyncSetting(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXFeedImpl).Interval(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IXFeedImpl).SetInterval(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXFeedImpl).LastDownloadTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXFeedImpl).LocalEnclosurePath(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXFeedImpl).Items(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IXFeedImpl).GetItem(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IXFeedImpl).MarkAllItemsRead() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXFeedImpl).MaxItemCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IXFeedImpl).SetMaxItemCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXFeedImpl).DownloadEnclosuresAutomatically(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IXFeedImpl).SetDownloadEnclosuresAutomatically(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXFeedImpl).DownloadStatus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXFeedImpl).LastDownloadError(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXFeedImpl).Merge(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXFeedImpl).DownloadUrl(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXFeedImpl).Title(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXFeedImpl).Description(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXFeedImpl).Link(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXFeedImpl).Image(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXFeedImpl).LastBuildDate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXFeedImpl).PubDate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXFeedImpl).Ttl(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXFeedImpl).Language(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXFeedImpl).Copyright(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXFeedImpl).IsList(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IXFeedImpl).GetWatcher(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXFeedImpl).UnreadItemCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXFeedImpl).ItemCount(a0) } },
            ))
        }
    }
}

private fun abiIXFeed2_47(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 47).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIXFeed2_48(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 48).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXFeed2_49(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 49).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXFeed2_50(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 50).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXFeed2_51(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 51).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIXFeed2_52(self: COpaquePointer?): Int = method(self, 52).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IXFeed2(ptr: COpaquePointer) : IXFeed(ptr) {
    fun GetItemByEffectiveId(uiEffectiveId: UInt, riid: CPointer<*>?, ppv: CPointer<*>?): Int = checkHresult(abiIXFeed2_47(ptr, uiEffectiveId, riid, ppv))
    fun GetItemByEffectiveId(uiEffectiveId: UInt, riid: CValuesRef<*>?, ppv: CValuesRef<*>?): Int = memScoped { GetItemByEffectiveId(uiEffectiveId, riid?.getPointer(this), ppv?.getPointer(this)) }
    fun LastItemDownloadTime(pstLastItemDownloadTime: CPointer<*>?): Int = checkHresult(abiIXFeed2_48(ptr, pstLastItemDownloadTime))
    fun LastItemDownloadTime(pstLastItemDownloadTime: CValuesRef<*>?): Int = memScoped { LastItemDownloadTime(pstLastItemDownloadTime?.getPointer(this)) }
    fun Username(ppszUsername: CPointer<*>?): Int = checkHresult(abiIXFeed2_49(ptr, ppszUsername))
    fun Username(ppszUsername: CValuesRef<*>?): Int = memScoped { Username(ppszUsername?.getPointer(this)) }
    fun Password(ppszPassword: CPointer<*>?): Int = checkHresult(abiIXFeed2_50(ptr, ppszPassword))
    fun Password(ppszPassword: CValuesRef<*>?): Int = memScoped { Password(ppszPassword?.getPointer(this)) }
    fun SetCredentials(pszUsername: CPointer<*>?, pszPassword: CPointer<*>?): Int = checkHresult(abiIXFeed2_51(ptr, pszUsername, pszPassword))
    fun SetCredentials(pszUsername: CValuesRef<*>?, pszPassword: CValuesRef<*>?): Int = memScoped { SetCredentials(pszUsername?.getPointer(this), pszPassword?.getPointer(this)) }
    fun ClearCredentials(): Int = checkHresult(abiIXFeed2_52(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xce528e77u, 0x3716u, 0x4eb7u, 0x956df5e37502e12auL)
    }
}

interface IXFeed2Impl : IXFeedImpl {
    fun GetItemByEffectiveId(uiEffectiveId: UInt, riid: COpaquePointer?, ppv: COpaquePointer?): Int
    fun LastItemDownloadTime(pstLastItemDownloadTime: COpaquePointer?): Int
    fun Username(ppszUsername: COpaquePointer?): Int
    fun Password(ppszPassword: COpaquePointer?): Int
    fun SetCredentials(pszUsername: COpaquePointer?, pszPassword: COpaquePointer?): Int
    fun ClearCredentials(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xce528e77u, 0x3716u, 0x4eb7u, 0x956df5e37502e12auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xce528e77u, 0x3716u, 0x4eb7u, 0x956df5e37502e12auL), guidOf(0xa44179a4u, 0xe0f6u, 0x403bu, 0xaf8dd080f425a451uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: Int, a2: Int, a3: Int, a4: Int, a5: COpaquePointer? -> implemented(self) { (it as IXFeed2Impl).Xml(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXFeed2Impl).Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXFeed2Impl).Rename(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXFeed2Impl).Url(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXFeed2Impl).SetUrl(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXFeed2Impl).LocalId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXFeed2Impl).Path(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXFeed2Impl).Move(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXFeed2Impl).Parent(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXFeed2Impl).LastWriteTime(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IXFeed2Impl).Delete() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IXFeed2Impl).Download() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IXFeed2Impl).AsyncDownload() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IXFeed2Impl).CancelAsyncDownload() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXFeed2Impl).SyncSetting(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IXFeed2Impl).SetSyncSetting(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXFeed2Impl).Interval(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IXFeed2Impl).SetInterval(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXFeed2Impl).LastDownloadTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXFeed2Impl).LocalEnclosurePath(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXFeed2Impl).Items(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IXFeed2Impl).GetItem(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IXFeed2Impl).MarkAllItemsRead() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXFeed2Impl).MaxItemCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IXFeed2Impl).SetMaxItemCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXFeed2Impl).DownloadEnclosuresAutomatically(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IXFeed2Impl).SetDownloadEnclosuresAutomatically(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXFeed2Impl).DownloadStatus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXFeed2Impl).LastDownloadError(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXFeed2Impl).Merge(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXFeed2Impl).DownloadUrl(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXFeed2Impl).Title(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXFeed2Impl).Description(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXFeed2Impl).Link(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXFeed2Impl).Image(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXFeed2Impl).LastBuildDate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXFeed2Impl).PubDate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXFeed2Impl).Ttl(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXFeed2Impl).Language(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXFeed2Impl).Copyright(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXFeed2Impl).IsList(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IXFeed2Impl).GetWatcher(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXFeed2Impl).UnreadItemCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXFeed2Impl).ItemCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IXFeed2Impl).GetItemByEffectiveId(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXFeed2Impl).LastItemDownloadTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXFeed2Impl).Username(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXFeed2Impl).Password(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXFeed2Impl).SetCredentials(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IXFeed2Impl).ClearCredentials() } },
            ))
        }
    }
}

private fun abiIXFeedEnclosure_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXFeedEnclosure_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXFeedEnclosure_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXFeedEnclosure_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIXFeedEnclosure_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIXFeedEnclosure_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXFeedEnclosure_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXFeedEnclosure_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXFeedEnclosure_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIXFeedEnclosure_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXFeedEnclosure_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXFeedEnclosure_14(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIXFeedEnclosure_15(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

open class IXFeedEnclosure(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Url(ppszUrl: CPointer<*>?): Int = checkHresult(abiIXFeedEnclosure_3(ptr, ppszUrl))
    fun Url(ppszUrl: CValuesRef<*>?): Int = memScoped { Url(ppszUrl?.getPointer(this)) }
    fun Type(ppszMimeType: CPointer<*>?): Int = checkHresult(abiIXFeedEnclosure_4(ptr, ppszMimeType))
    fun Type(ppszMimeType: CValuesRef<*>?): Int = memScoped { Type(ppszMimeType?.getPointer(this)) }
    fun Length(puiLength: CPointer<*>?): Int = checkHresult(abiIXFeedEnclosure_5(ptr, puiLength))
    fun Length(puiLength: CValuesRef<*>?): Int = memScoped { Length(puiLength?.getPointer(this)) }
    fun AsyncDownload(): Int = checkHresult(abiIXFeedEnclosure_6(ptr))
    fun CancelAsyncDownload(): Int = checkHresult(abiIXFeedEnclosure_7(ptr))
    fun DownloadStatus(pfds: CPointer<*>?): Int = checkHresult(abiIXFeedEnclosure_8(ptr, pfds))
    fun DownloadStatus(pfds: CValuesRef<*>?): Int = memScoped { DownloadStatus(pfds?.getPointer(this)) }
    fun LastDownloadError(pfde: CPointer<*>?): Int = checkHresult(abiIXFeedEnclosure_9(ptr, pfde))
    fun LastDownloadError(pfde: CValuesRef<*>?): Int = memScoped { LastDownloadError(pfde?.getPointer(this)) }
    fun LocalPath(ppszPath: CPointer<*>?): Int = checkHresult(abiIXFeedEnclosure_10(ptr, ppszPath))
    fun LocalPath(ppszPath: CValuesRef<*>?): Int = memScoped { LocalPath(ppszPath?.getPointer(this)) }
    fun Parent(riid: CPointer<*>?, ppv: CPointer<*>?): Int = checkHresult(abiIXFeedEnclosure_11(ptr, riid, ppv))
    fun Parent(riid: CValuesRef<*>?, ppv: CValuesRef<*>?): Int = memScoped { Parent(riid?.getPointer(this), ppv?.getPointer(this)) }
    fun DownloadUrl(ppszUrl: CPointer<*>?): Int = checkHresult(abiIXFeedEnclosure_12(ptr, ppszUrl))
    fun DownloadUrl(ppszUrl: CValuesRef<*>?): Int = memScoped { DownloadUrl(ppszUrl?.getPointer(this)) }
    fun DownloadMimeType(ppszMimeType: CPointer<*>?): Int = checkHresult(abiIXFeedEnclosure_13(ptr, ppszMimeType))
    fun DownloadMimeType(ppszMimeType: CValuesRef<*>?): Int = memScoped { DownloadMimeType(ppszMimeType?.getPointer(this)) }
    fun RemoveFile(): Int = checkHresult(abiIXFeedEnclosure_14(ptr))
    fun SetFile(pszDownloadUrl: CPointer<*>?, pszDownloadFilePath: CPointer<*>?, pszDownloadMimeType: CPointer<*>?, pszEnclosureFilename: CPointer<*>?): Int = checkHresult(abiIXFeedEnclosure_15(ptr, pszDownloadUrl, pszDownloadFilePath, pszDownloadMimeType, pszEnclosureFilename))
    fun SetFile(pszDownloadUrl: CValuesRef<*>?, pszDownloadFilePath: CValuesRef<*>?, pszDownloadMimeType: CValuesRef<*>?, pszEnclosureFilename: CValuesRef<*>?): Int = memScoped { SetFile(pszDownloadUrl?.getPointer(this), pszDownloadFilePath?.getPointer(this), pszDownloadMimeType?.getPointer(this), pszEnclosureFilename?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbfbfb953u, 0x644fu, 0x4792u, 0xb69cdfaca4cbf89auL)
    }
}

interface IXFeedEnclosureImpl {
    fun Url(ppszUrl: COpaquePointer?): Int
    fun Type(ppszMimeType: COpaquePointer?): Int
    fun Length(puiLength: COpaquePointer?): Int
    fun AsyncDownload(): Int
    fun CancelAsyncDownload(): Int
    fun DownloadStatus(pfds: COpaquePointer?): Int
    fun LastDownloadError(pfde: COpaquePointer?): Int
    fun LocalPath(ppszPath: COpaquePointer?): Int
    fun Parent(riid: COpaquePointer?, ppv: COpaquePointer?): Int
    fun DownloadUrl(ppszUrl: COpaquePointer?): Int
    fun DownloadMimeType(ppszMimeType: COpaquePointer?): Int
    fun RemoveFile(): Int
    fun SetFile(pszDownloadUrl: COpaquePointer?, pszDownloadFilePath: COpaquePointer?, pszDownloadMimeType: COpaquePointer?, pszEnclosureFilename: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbfbfb953u, 0x644fu, 0x4792u, 0xb69cdfaca4cbf89auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xbfbfb953u, 0x644fu, 0x4792u, 0xb69cdfaca4cbf89auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXFeedEnclosureImpl).Url(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXFeedEnclosureImpl).Type(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXFeedEnclosureImpl).Length(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IXFeedEnclosureImpl).AsyncDownload() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IXFeedEnclosureImpl).CancelAsyncDownload() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXFeedEnclosureImpl).DownloadStatus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXFeedEnclosureImpl).LastDownloadError(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXFeedEnclosureImpl).LocalPath(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXFeedEnclosureImpl).Parent(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXFeedEnclosureImpl).DownloadUrl(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXFeedEnclosureImpl).DownloadMimeType(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IXFeedEnclosureImpl).RemoveFile() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IXFeedEnclosureImpl).SetFile(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIXFeedEvents_3(self: COpaquePointer?): Int = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIXFeedEvents_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXFeedEvents_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIXFeedEvents_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXFeedEvents_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIXFeedEvents_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXFeedEvents_9(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiIXFeedEvents_10(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

open class IXFeedEvents(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Error(): Int = checkHresult(abiIXFeedEvents_3(ptr))
    fun FeedDeleted(pszPath: CPointer<*>?): Int = checkHresult(abiIXFeedEvents_4(ptr, pszPath))
    fun FeedDeleted(pszPath: CValuesRef<*>?): Int = memScoped { FeedDeleted(pszPath?.getPointer(this)) }
    fun FeedRenamed(pszPath: CPointer<*>?, pszOldPath: CPointer<*>?): Int = checkHresult(abiIXFeedEvents_5(ptr, pszPath, pszOldPath))
    fun FeedRenamed(pszPath: CValuesRef<*>?, pszOldPath: CValuesRef<*>?): Int = memScoped { FeedRenamed(pszPath?.getPointer(this), pszOldPath?.getPointer(this)) }
    fun FeedUrlChanged(pszPath: CPointer<*>?): Int = checkHresult(abiIXFeedEvents_6(ptr, pszPath))
    fun FeedUrlChanged(pszPath: CValuesRef<*>?): Int = memScoped { FeedUrlChanged(pszPath?.getPointer(this)) }
    fun FeedMoved(pszPath: CPointer<*>?, pszOldPath: CPointer<*>?): Int = checkHresult(abiIXFeedEvents_7(ptr, pszPath, pszOldPath))
    fun FeedMoved(pszPath: CValuesRef<*>?, pszOldPath: CValuesRef<*>?): Int = memScoped { FeedMoved(pszPath?.getPointer(this), pszOldPath?.getPointer(this)) }
    fun FeedDownloading(pszPath: CPointer<*>?): Int = checkHresult(abiIXFeedEvents_8(ptr, pszPath))
    fun FeedDownloading(pszPath: CValuesRef<*>?): Int = memScoped { FeedDownloading(pszPath?.getPointer(this)) }
    fun FeedDownloadCompleted(pszPath: CPointer<*>?, fde: Int): Int = checkHresult(abiIXFeedEvents_9(ptr, pszPath, fde))
    fun FeedDownloadCompleted(pszPath: CValuesRef<*>?, fde: Int): Int = memScoped { FeedDownloadCompleted(pszPath?.getPointer(this), fde) }
    fun FeedItemCountChanged(pszPath: CPointer<*>?, feicfFlags: Int): Int = checkHresult(abiIXFeedEvents_10(ptr, pszPath, feicfFlags))
    fun FeedItemCountChanged(pszPath: CValuesRef<*>?, feicfFlags: Int): Int = memScoped { FeedItemCountChanged(pszPath?.getPointer(this), feicfFlags) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1630852eu, 0x1263u, 0x465bu, 0x98e5fe60ffec4ac2uL)
    }
}

interface IXFeedEventsImpl {
    fun Error(): Int
    fun FeedDeleted(pszPath: COpaquePointer?): Int
    fun FeedRenamed(pszPath: COpaquePointer?, pszOldPath: COpaquePointer?): Int
    fun FeedUrlChanged(pszPath: COpaquePointer?): Int
    fun FeedMoved(pszPath: COpaquePointer?, pszOldPath: COpaquePointer?): Int
    fun FeedDownloading(pszPath: COpaquePointer?): Int
    fun FeedDownloadCompleted(pszPath: COpaquePointer?, fde: Int): Int
    fun FeedItemCountChanged(pszPath: COpaquePointer?, feicfFlags: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1630852eu, 0x1263u, 0x465bu, 0x98e5fe60ffec4ac2uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x1630852eu, 0x1263u, 0x465bu, 0x98e5fe60ffec4ac2uL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IXFeedEventsImpl).Error() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXFeedEventsImpl).FeedDeleted(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXFeedEventsImpl).FeedRenamed(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXFeedEventsImpl).FeedUrlChanged(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXFeedEventsImpl).FeedMoved(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXFeedEventsImpl).FeedDownloading(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IXFeedEventsImpl).FeedDownloadCompleted(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IXFeedEventsImpl).FeedItemCountChanged(a0, a1) } },
            ))
        }
    }
}

private fun abiIXFeedFolder_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXFeedFolder_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXFeedFolder_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiIXFeedFolder_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIXFeedFolder_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIXFeedFolder_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIXFeedFolder_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIXFeedFolder_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIXFeedFolder_11(self: COpaquePointer?): Int = method(self, 11).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIXFeedFolder_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXFeedFolder_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXFeedFolder_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXFeedFolder_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXFeedFolder_16(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIXFeedFolder_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXFeedFolder_18(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(self), a0, a1, address(a2), address(a3))

private fun abiIXFeedFolder_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXFeedFolder_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IXFeedFolder(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Feeds(ppfe: CPointer<*>?): Int = checkHresult(abiIXFeedFolder_3(ptr, ppfe))
    fun Feeds(ppfe: CValuesRef<*>?): Int = memScoped { Feeds(ppfe?.getPointer(this)) }
    fun Subfolders(ppfe: CPointer<*>?): Int = checkHresult(abiIXFeedFolder_4(ptr, ppfe))
    fun Subfolders(ppfe: CValuesRef<*>?): Int = memScoped { Subfolders(ppfe?.getPointer(this)) }
    fun CreateFeed(pszName: CPointer<*>?, pszUrl: CPointer<*>?, riid: CPointer<*>?, ppv: CPointer<*>?): Int = checkHresult(abiIXFeedFolder_5(ptr, pszName, pszUrl, riid, ppv))
    fun CreateFeed(pszName: CValuesRef<*>?, pszUrl: CValuesRef<*>?, riid: CValuesRef<*>?, ppv: CValuesRef<*>?): Int = memScoped { CreateFeed(pszName?.getPointer(this), pszUrl?.getPointer(this), riid?.getPointer(this), ppv?.getPointer(this)) }
    fun CreateSubfolder(pszName: CPointer<*>?, riid: CPointer<*>?, ppv: CPointer<*>?): Int = checkHresult(abiIXFeedFolder_6(ptr, pszName, riid, ppv))
    fun CreateSubfolder(pszName: CValuesRef<*>?, riid: CValuesRef<*>?, ppv: CValuesRef<*>?): Int = memScoped { CreateSubfolder(pszName?.getPointer(this), riid?.getPointer(this), ppv?.getPointer(this)) }
    fun ExistsFeed(pszName: CPointer<*>?, pbFeedExists: CPointer<*>?): Int = checkHresult(abiIXFeedFolder_7(ptr, pszName, pbFeedExists))
    fun ExistsFeed(pszName: CValuesRef<*>?, pbFeedExists: CValuesRef<*>?): Int = memScoped { ExistsFeed(pszName?.getPointer(this), pbFeedExists?.getPointer(this)) }
    fun ExistsSubfolder(pszName: CPointer<*>?, pbSubfolderExists: CPointer<*>?): Int = checkHresult(abiIXFeedFolder_8(ptr, pszName, pbSubfolderExists))
    fun ExistsSubfolder(pszName: CValuesRef<*>?, pbSubfolderExists: CValuesRef<*>?): Int = memScoped { ExistsSubfolder(pszName?.getPointer(this), pbSubfolderExists?.getPointer(this)) }
    fun GetFeed(pszName: CPointer<*>?, riid: CPointer<*>?, ppv: CPointer<*>?): Int = checkHresult(abiIXFeedFolder_9(ptr, pszName, riid, ppv))
    fun GetFeed(pszName: CValuesRef<*>?, riid: CValuesRef<*>?, ppv: CValuesRef<*>?): Int = memScoped { GetFeed(pszName?.getPointer(this), riid?.getPointer(this), ppv?.getPointer(this)) }
    fun GetSubfolder(pszName: CPointer<*>?, riid: CPointer<*>?, ppv: CPointer<*>?): Int = checkHresult(abiIXFeedFolder_10(ptr, pszName, riid, ppv))
    fun GetSubfolder(pszName: CValuesRef<*>?, riid: CValuesRef<*>?, ppv: CValuesRef<*>?): Int = memScoped { GetSubfolder(pszName?.getPointer(this), riid?.getPointer(this), ppv?.getPointer(this)) }
    fun Delete(): Int = checkHresult(abiIXFeedFolder_11(ptr))
    fun Name(ppszName: CPointer<*>?): Int = checkHresult(abiIXFeedFolder_12(ptr, ppszName))
    fun Name(ppszName: CValuesRef<*>?): Int = memScoped { Name(ppszName?.getPointer(this)) }
    fun Rename(pszName: CPointer<*>?): Int = checkHresult(abiIXFeedFolder_13(ptr, pszName))
    fun Rename(pszName: CValuesRef<*>?): Int = memScoped { Rename(pszName?.getPointer(this)) }
    fun Path(ppszPath: CPointer<*>?): Int = checkHresult(abiIXFeedFolder_14(ptr, ppszPath))
    fun Path(ppszPath: CValuesRef<*>?): Int = memScoped { Path(ppszPath?.getPointer(this)) }
    fun Move(pszPath: CPointer<*>?): Int = checkHresult(abiIXFeedFolder_15(ptr, pszPath))
    fun Move(pszPath: CValuesRef<*>?): Int = memScoped { Move(pszPath?.getPointer(this)) }
    fun Parent(riid: CPointer<*>?, ppv: CPointer<*>?): Int = checkHresult(abiIXFeedFolder_16(ptr, riid, ppv))
    fun Parent(riid: CValuesRef<*>?, ppv: CValuesRef<*>?): Int = memScoped { Parent(riid?.getPointer(this), ppv?.getPointer(this)) }
    fun IsRoot(pbIsRootFeedFolder: CPointer<*>?): Int = checkHresult(abiIXFeedFolder_17(ptr, pbIsRootFeedFolder))
    fun IsRoot(pbIsRootFeedFolder: CValuesRef<*>?): Int = memScoped { IsRoot(pbIsRootFeedFolder?.getPointer(this)) }
    fun GetWatcher(scope: Int, mask: Int, riid: CPointer<*>?, ppv: CPointer<*>?): Int = checkHresult(abiIXFeedFolder_18(ptr, scope, mask, riid, ppv))
    fun GetWatcher(scope: Int, mask: Int, riid: CValuesRef<*>?, ppv: CValuesRef<*>?): Int = memScoped { GetWatcher(scope, mask, riid?.getPointer(this), ppv?.getPointer(this)) }
    fun TotalUnreadItemCount(puiTotalUnreadItemCount: CPointer<*>?): Int = checkHresult(abiIXFeedFolder_19(ptr, puiTotalUnreadItemCount))
    fun TotalUnreadItemCount(puiTotalUnreadItemCount: CValuesRef<*>?): Int = memScoped { TotalUnreadItemCount(puiTotalUnreadItemCount?.getPointer(this)) }
    fun TotalItemCount(puiTotalItemCount: CPointer<*>?): Int = checkHresult(abiIXFeedFolder_20(ptr, puiTotalItemCount))
    fun TotalItemCount(puiTotalItemCount: CValuesRef<*>?): Int = memScoped { TotalItemCount(puiTotalItemCount?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4c963678u, 0x3a51u, 0x4b88u, 0x853198b90b6508f2uL)
    }
}

interface IXFeedFolderImpl {
    fun Feeds(ppfe: COpaquePointer?): Int
    fun Subfolders(ppfe: COpaquePointer?): Int
    fun CreateFeed(pszName: COpaquePointer?, pszUrl: COpaquePointer?, riid: COpaquePointer?, ppv: COpaquePointer?): Int
    fun CreateSubfolder(pszName: COpaquePointer?, riid: COpaquePointer?, ppv: COpaquePointer?): Int
    fun ExistsFeed(pszName: COpaquePointer?, pbFeedExists: COpaquePointer?): Int
    fun ExistsSubfolder(pszName: COpaquePointer?, pbSubfolderExists: COpaquePointer?): Int
    fun GetFeed(pszName: COpaquePointer?, riid: COpaquePointer?, ppv: COpaquePointer?): Int
    fun GetSubfolder(pszName: COpaquePointer?, riid: COpaquePointer?, ppv: COpaquePointer?): Int
    fun Delete(): Int
    fun Name(ppszName: COpaquePointer?): Int
    fun Rename(pszName: COpaquePointer?): Int
    fun Path(ppszPath: COpaquePointer?): Int
    fun Move(pszPath: COpaquePointer?): Int
    fun Parent(riid: COpaquePointer?, ppv: COpaquePointer?): Int
    fun IsRoot(pbIsRootFeedFolder: COpaquePointer?): Int
    fun GetWatcher(scope: Int, mask: Int, riid: COpaquePointer?, ppv: COpaquePointer?): Int
    fun TotalUnreadItemCount(puiTotalUnreadItemCount: COpaquePointer?): Int
    fun TotalItemCount(puiTotalItemCount: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4c963678u, 0x3a51u, 0x4b88u, 0x853198b90b6508f2uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x4c963678u, 0x3a51u, 0x4b88u, 0x853198b90b6508f2uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXFeedFolderImpl).Feeds(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXFeedFolderImpl).Subfolders(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IXFeedFolderImpl).CreateFeed(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IXFeedFolderImpl).CreateSubfolder(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXFeedFolderImpl).ExistsFeed(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXFeedFolderImpl).ExistsSubfolder(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IXFeedFolderImpl).GetFeed(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IXFeedFolderImpl).GetSubfolder(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IXFeedFolderImpl).Delete() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXFeedFolderImpl).Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXFeedFolderImpl).Rename(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXFeedFolderImpl).Path(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXFeedFolderImpl).Move(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXFeedFolderImpl).Parent(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXFeedFolderImpl).IsRoot(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IXFeedFolderImpl).GetWatcher(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXFeedFolderImpl).TotalUnreadItemCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXFeedFolderImpl).TotalItemCount(a0) } },
            ))
        }
    }
}

private fun abiIXFeedFolderEvents_3(self: COpaquePointer?): Int = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIXFeedFolderEvents_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXFeedFolderEvents_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXFeedFolderEvents_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIXFeedFolderEvents_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIXFeedFolderEvents_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIXFeedFolderEvents_9(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiIXFeedFolderEvents_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXFeedFolderEvents_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXFeedFolderEvents_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIXFeedFolderEvents_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXFeedFolderEvents_14(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIXFeedFolderEvents_15(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIXFeedFolderEvents_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXFeedFolderEvents_17(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 17).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiIXFeedFolderEvents_18(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 18).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

open class IXFeedFolderEvents(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Error(): Int = checkHresult(abiIXFeedFolderEvents_3(ptr))
    fun FolderAdded(pszPath: CPointer<*>?): Int = checkHresult(abiIXFeedFolderEvents_4(ptr, pszPath))
    fun FolderAdded(pszPath: CValuesRef<*>?): Int = memScoped { FolderAdded(pszPath?.getPointer(this)) }
    fun FolderDeleted(pszPath: CPointer<*>?): Int = checkHresult(abiIXFeedFolderEvents_5(ptr, pszPath))
    fun FolderDeleted(pszPath: CValuesRef<*>?): Int = memScoped { FolderDeleted(pszPath?.getPointer(this)) }
    fun FolderRenamed(pszPath: CPointer<*>?, pszOldPath: CPointer<*>?): Int = checkHresult(abiIXFeedFolderEvents_6(ptr, pszPath, pszOldPath))
    fun FolderRenamed(pszPath: CValuesRef<*>?, pszOldPath: CValuesRef<*>?): Int = memScoped { FolderRenamed(pszPath?.getPointer(this), pszOldPath?.getPointer(this)) }
    fun FolderMovedFrom(pszPath: CPointer<*>?, pszOldPath: CPointer<*>?): Int = checkHresult(abiIXFeedFolderEvents_7(ptr, pszPath, pszOldPath))
    fun FolderMovedFrom(pszPath: CValuesRef<*>?, pszOldPath: CValuesRef<*>?): Int = memScoped { FolderMovedFrom(pszPath?.getPointer(this), pszOldPath?.getPointer(this)) }
    fun FolderMovedTo(pszPath: CPointer<*>?, pszOldPath: CPointer<*>?): Int = checkHresult(abiIXFeedFolderEvents_8(ptr, pszPath, pszOldPath))
    fun FolderMovedTo(pszPath: CValuesRef<*>?, pszOldPath: CValuesRef<*>?): Int = memScoped { FolderMovedTo(pszPath?.getPointer(this), pszOldPath?.getPointer(this)) }
    fun FolderItemCountChanged(pszPath: CPointer<*>?, feicfFlags: Int): Int = checkHresult(abiIXFeedFolderEvents_9(ptr, pszPath, feicfFlags))
    fun FolderItemCountChanged(pszPath: CValuesRef<*>?, feicfFlags: Int): Int = memScoped { FolderItemCountChanged(pszPath?.getPointer(this), feicfFlags) }
    fun FeedAdded(pszPath: CPointer<*>?): Int = checkHresult(abiIXFeedFolderEvents_10(ptr, pszPath))
    fun FeedAdded(pszPath: CValuesRef<*>?): Int = memScoped { FeedAdded(pszPath?.getPointer(this)) }
    fun FeedDeleted(pszPath: CPointer<*>?): Int = checkHresult(abiIXFeedFolderEvents_11(ptr, pszPath))
    fun FeedDeleted(pszPath: CValuesRef<*>?): Int = memScoped { FeedDeleted(pszPath?.getPointer(this)) }
    fun FeedRenamed(pszPath: CPointer<*>?, pszOldPath: CPointer<*>?): Int = checkHresult(abiIXFeedFolderEvents_12(ptr, pszPath, pszOldPath))
    fun FeedRenamed(pszPath: CValuesRef<*>?, pszOldPath: CValuesRef<*>?): Int = memScoped { FeedRenamed(pszPath?.getPointer(this), pszOldPath?.getPointer(this)) }
    fun FeedUrlChanged(pszPath: CPointer<*>?): Int = checkHresult(abiIXFeedFolderEvents_13(ptr, pszPath))
    fun FeedUrlChanged(pszPath: CValuesRef<*>?): Int = memScoped { FeedUrlChanged(pszPath?.getPointer(this)) }
    fun FeedMovedFrom(pszPath: CPointer<*>?, pszOldPath: CPointer<*>?): Int = checkHresult(abiIXFeedFolderEvents_14(ptr, pszPath, pszOldPath))
    fun FeedMovedFrom(pszPath: CValuesRef<*>?, pszOldPath: CValuesRef<*>?): Int = memScoped { FeedMovedFrom(pszPath?.getPointer(this), pszOldPath?.getPointer(this)) }
    fun FeedMovedTo(pszPath: CPointer<*>?, pszOldPath: CPointer<*>?): Int = checkHresult(abiIXFeedFolderEvents_15(ptr, pszPath, pszOldPath))
    fun FeedMovedTo(pszPath: CValuesRef<*>?, pszOldPath: CValuesRef<*>?): Int = memScoped { FeedMovedTo(pszPath?.getPointer(this), pszOldPath?.getPointer(this)) }
    fun FeedDownloading(pszPath: CPointer<*>?): Int = checkHresult(abiIXFeedFolderEvents_16(ptr, pszPath))
    fun FeedDownloading(pszPath: CValuesRef<*>?): Int = memScoped { FeedDownloading(pszPath?.getPointer(this)) }
    fun FeedDownloadCompleted(pszPath: CPointer<*>?, fde: Int): Int = checkHresult(abiIXFeedFolderEvents_17(ptr, pszPath, fde))
    fun FeedDownloadCompleted(pszPath: CValuesRef<*>?, fde: Int): Int = memScoped { FeedDownloadCompleted(pszPath?.getPointer(this), fde) }
    fun FeedItemCountChanged(pszPath: CPointer<*>?, feicfFlags: Int): Int = checkHresult(abiIXFeedFolderEvents_18(ptr, pszPath, feicfFlags))
    fun FeedItemCountChanged(pszPath: CValuesRef<*>?, feicfFlags: Int): Int = memScoped { FeedItemCountChanged(pszPath?.getPointer(this), feicfFlags) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7964b769u, 0x234au, 0x4bb1u, 0xa5f490454c8ad07euL)
    }
}

interface IXFeedFolderEventsImpl {
    fun Error(): Int
    fun FolderAdded(pszPath: COpaquePointer?): Int
    fun FolderDeleted(pszPath: COpaquePointer?): Int
    fun FolderRenamed(pszPath: COpaquePointer?, pszOldPath: COpaquePointer?): Int
    fun FolderMovedFrom(pszPath: COpaquePointer?, pszOldPath: COpaquePointer?): Int
    fun FolderMovedTo(pszPath: COpaquePointer?, pszOldPath: COpaquePointer?): Int
    fun FolderItemCountChanged(pszPath: COpaquePointer?, feicfFlags: Int): Int
    fun FeedAdded(pszPath: COpaquePointer?): Int
    fun FeedDeleted(pszPath: COpaquePointer?): Int
    fun FeedRenamed(pszPath: COpaquePointer?, pszOldPath: COpaquePointer?): Int
    fun FeedUrlChanged(pszPath: COpaquePointer?): Int
    fun FeedMovedFrom(pszPath: COpaquePointer?, pszOldPath: COpaquePointer?): Int
    fun FeedMovedTo(pszPath: COpaquePointer?, pszOldPath: COpaquePointer?): Int
    fun FeedDownloading(pszPath: COpaquePointer?): Int
    fun FeedDownloadCompleted(pszPath: COpaquePointer?, fde: Int): Int
    fun FeedItemCountChanged(pszPath: COpaquePointer?, feicfFlags: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7964b769u, 0x234au, 0x4bb1u, 0xa5f490454c8ad07euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x7964b769u, 0x234au, 0x4bb1u, 0xa5f490454c8ad07euL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IXFeedFolderEventsImpl).Error() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXFeedFolderEventsImpl).FolderAdded(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXFeedFolderEventsImpl).FolderDeleted(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXFeedFolderEventsImpl).FolderRenamed(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXFeedFolderEventsImpl).FolderMovedFrom(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXFeedFolderEventsImpl).FolderMovedTo(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IXFeedFolderEventsImpl).FolderItemCountChanged(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXFeedFolderEventsImpl).FeedAdded(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXFeedFolderEventsImpl).FeedDeleted(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXFeedFolderEventsImpl).FeedRenamed(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXFeedFolderEventsImpl).FeedUrlChanged(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXFeedFolderEventsImpl).FeedMovedFrom(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXFeedFolderEventsImpl).FeedMovedTo(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXFeedFolderEventsImpl).FeedDownloading(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IXFeedFolderEventsImpl).FeedDownloadCompleted(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IXFeedFolderEventsImpl).FeedItemCountChanged(a0, a1) } },
            ))
        }
    }
}

private fun abiIXFeedItem_3(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIXFeedItem_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXFeedItem_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXFeedItem_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXFeedItem_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXFeedItem_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXFeedItem_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXFeedItem_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXFeedItem_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIXFeedItem_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXFeedItem_13(self: COpaquePointer?, a0: Int): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIXFeedItem_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXFeedItem_15(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIXFeedItem_16(self: COpaquePointer?): Int = method(self, 16).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIXFeedItem_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXFeedItem_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXFeedItem_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IXFeedItem(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Xml(fxif: Int, pps: CPointer<*>?): Int = checkHresult(abiIXFeedItem_3(ptr, fxif, pps))
    fun Xml(fxif: Int, pps: CValuesRef<*>?): Int = memScoped { Xml(fxif, pps?.getPointer(this)) }
    fun Title(ppszTitle: CPointer<*>?): Int = checkHresult(abiIXFeedItem_4(ptr, ppszTitle))
    fun Title(ppszTitle: CValuesRef<*>?): Int = memScoped { Title(ppszTitle?.getPointer(this)) }
    fun Link(ppszUrl: CPointer<*>?): Int = checkHresult(abiIXFeedItem_5(ptr, ppszUrl))
    fun Link(ppszUrl: CValuesRef<*>?): Int = memScoped { Link(ppszUrl?.getPointer(this)) }
    fun Guid(ppszGuid: CPointer<*>?): Int = checkHresult(abiIXFeedItem_6(ptr, ppszGuid))
    fun Guid(ppszGuid: CValuesRef<*>?): Int = memScoped { Guid(ppszGuid?.getPointer(this)) }
    fun Description(ppszDescription: CPointer<*>?): Int = checkHresult(abiIXFeedItem_7(ptr, ppszDescription))
    fun Description(ppszDescription: CValuesRef<*>?): Int = memScoped { Description(ppszDescription?.getPointer(this)) }
    fun PubDate(pstPubDate: CPointer<*>?): Int = checkHresult(abiIXFeedItem_8(ptr, pstPubDate))
    fun PubDate(pstPubDate: CValuesRef<*>?): Int = memScoped { PubDate(pstPubDate?.getPointer(this)) }
    fun Comments(ppszUrl: CPointer<*>?): Int = checkHresult(abiIXFeedItem_9(ptr, ppszUrl))
    fun Comments(ppszUrl: CValuesRef<*>?): Int = memScoped { Comments(ppszUrl?.getPointer(this)) }
    fun Author(ppszAuthor: CPointer<*>?): Int = checkHresult(abiIXFeedItem_10(ptr, ppszAuthor))
    fun Author(ppszAuthor: CValuesRef<*>?): Int = memScoped { Author(ppszAuthor?.getPointer(this)) }
    fun Enclosure(riid: CPointer<*>?, ppv: CPointer<*>?): Int = checkHresult(abiIXFeedItem_11(ptr, riid, ppv))
    fun Enclosure(riid: CValuesRef<*>?, ppv: CValuesRef<*>?): Int = memScoped { Enclosure(riid?.getPointer(this), ppv?.getPointer(this)) }
    fun IsRead(pbIsRead: CPointer<*>?): Int = checkHresult(abiIXFeedItem_12(ptr, pbIsRead))
    fun IsRead(pbIsRead: CValuesRef<*>?): Int = memScoped { IsRead(pbIsRead?.getPointer(this)) }
    fun SetIsRead(bIsRead: Int): Int = checkHresult(abiIXFeedItem_13(ptr, bIsRead))
    fun LocalId(puiId: CPointer<*>?): Int = checkHresult(abiIXFeedItem_14(ptr, puiId))
    fun LocalId(puiId: CValuesRef<*>?): Int = memScoped { LocalId(puiId?.getPointer(this)) }
    fun Parent(riid: CPointer<*>?, ppv: CPointer<*>?): Int = checkHresult(abiIXFeedItem_15(ptr, riid, ppv))
    fun Parent(riid: CValuesRef<*>?, ppv: CValuesRef<*>?): Int = memScoped { Parent(riid?.getPointer(this), ppv?.getPointer(this)) }
    fun Delete(): Int = checkHresult(abiIXFeedItem_16(ptr))
    fun DownloadUrl(ppszUrl: CPointer<*>?): Int = checkHresult(abiIXFeedItem_17(ptr, ppszUrl))
    fun DownloadUrl(ppszUrl: CValuesRef<*>?): Int = memScoped { DownloadUrl(ppszUrl?.getPointer(this)) }
    fun LastDownloadTime(pstLastDownloadTime: CPointer<*>?): Int = checkHresult(abiIXFeedItem_18(ptr, pstLastDownloadTime))
    fun LastDownloadTime(pstLastDownloadTime: CValuesRef<*>?): Int = memScoped { LastDownloadTime(pstLastDownloadTime?.getPointer(this)) }
    fun Modified(pstModifiedTime: CPointer<*>?): Int = checkHresult(abiIXFeedItem_19(ptr, pstModifiedTime))
    fun Modified(pstModifiedTime: CValuesRef<*>?): Int = memScoped { Modified(pstModifiedTime?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe757b2f5u, 0xe73eu, 0x434eu, 0xa1bf2bd7c3e60fcbuL)
    }
}

interface IXFeedItemImpl {
    fun Xml(fxif: Int, pps: COpaquePointer?): Int
    fun Title(ppszTitle: COpaquePointer?): Int
    fun Link(ppszUrl: COpaquePointer?): Int
    fun Guid(ppszGuid: COpaquePointer?): Int
    fun Description(ppszDescription: COpaquePointer?): Int
    fun PubDate(pstPubDate: COpaquePointer?): Int
    fun Comments(ppszUrl: COpaquePointer?): Int
    fun Author(ppszAuthor: COpaquePointer?): Int
    fun Enclosure(riid: COpaquePointer?, ppv: COpaquePointer?): Int
    fun IsRead(pbIsRead: COpaquePointer?): Int
    fun SetIsRead(bIsRead: Int): Int
    fun LocalId(puiId: COpaquePointer?): Int
    fun Parent(riid: COpaquePointer?, ppv: COpaquePointer?): Int
    fun Delete(): Int
    fun DownloadUrl(ppszUrl: COpaquePointer?): Int
    fun LastDownloadTime(pstLastDownloadTime: COpaquePointer?): Int
    fun Modified(pstModifiedTime: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe757b2f5u, 0xe73eu, 0x434eu, 0xa1bf2bd7c3e60fcbuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xe757b2f5u, 0xe73eu, 0x434eu, 0xa1bf2bd7c3e60fcbuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IXFeedItemImpl).Xml(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXFeedItemImpl).Title(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXFeedItemImpl).Link(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXFeedItemImpl).Guid(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXFeedItemImpl).Description(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXFeedItemImpl).PubDate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXFeedItemImpl).Comments(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXFeedItemImpl).Author(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXFeedItemImpl).Enclosure(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXFeedItemImpl).IsRead(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IXFeedItemImpl).SetIsRead(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXFeedItemImpl).LocalId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXFeedItemImpl).Parent(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IXFeedItemImpl).Delete() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXFeedItemImpl).DownloadUrl(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXFeedItemImpl).LastDownloadTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXFeedItemImpl).Modified(a0) } },
            ))
        }
    }
}

private fun abiIXFeedItem2_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IXFeedItem2(ptr: COpaquePointer) : IXFeedItem(ptr) {
    fun EffectiveId(puiEffectiveId: CPointer<*>?): Int = checkHresult(abiIXFeedItem2_20(ptr, puiEffectiveId))
    fun EffectiveId(puiEffectiveId: CValuesRef<*>?): Int = memScoped { EffectiveId(puiEffectiveId?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6cda2dc7u, 0x9013u, 0x4522u, 0x99702a9dd9ead5a3uL)
    }
}

interface IXFeedItem2Impl : IXFeedItemImpl {
    fun EffectiveId(puiEffectiveId: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6cda2dc7u, 0x9013u, 0x4522u, 0x99702a9dd9ead5a3uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x6cda2dc7u, 0x9013u, 0x4522u, 0x99702a9dd9ead5a3uL), guidOf(0xe757b2f5u, 0xe73eu, 0x434eu, 0xa1bf2bd7c3e60fcbuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IXFeedItem2Impl).Xml(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXFeedItem2Impl).Title(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXFeedItem2Impl).Link(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXFeedItem2Impl).Guid(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXFeedItem2Impl).Description(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXFeedItem2Impl).PubDate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXFeedItem2Impl).Comments(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXFeedItem2Impl).Author(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXFeedItem2Impl).Enclosure(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXFeedItem2Impl).IsRead(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IXFeedItem2Impl).SetIsRead(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXFeedItem2Impl).LocalId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXFeedItem2Impl).Parent(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IXFeedItem2Impl).Delete() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXFeedItem2Impl).DownloadUrl(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXFeedItem2Impl).LastDownloadTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXFeedItem2Impl).Modified(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXFeedItem2Impl).EffectiveId(a0) } },
            ))
        }
    }
}

private fun abiIXFeedsEnum_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXFeedsEnum_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

open class IXFeedsEnum(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Count(puiCount: CPointer<*>?): Int = checkHresult(abiIXFeedsEnum_3(ptr, puiCount))
    fun Count(puiCount: CValuesRef<*>?): Int = memScoped { Count(puiCount?.getPointer(this)) }
    fun Item(uiIndex: UInt, riid: CPointer<*>?, ppv: CPointer<*>?): Int = checkHresult(abiIXFeedsEnum_4(ptr, uiIndex, riid, ppv))
    fun Item(uiIndex: UInt, riid: CValuesRef<*>?, ppv: CValuesRef<*>?): Int = memScoped { Item(uiIndex, riid?.getPointer(this), ppv?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdc43a9d5u, 0x5015u, 0x4301u, 0x8c96a47434b4d658uL)
    }
}

interface IXFeedsEnumImpl {
    fun Count(puiCount: COpaquePointer?): Int
    fun Item(uiIndex: UInt, riid: COpaquePointer?, ppv: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdc43a9d5u, 0x5015u, 0x4301u, 0x8c96a47434b4d658uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xdc43a9d5u, 0x5015u, 0x4301u, 0x8c96a47434b4d658uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXFeedsEnumImpl).Count(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IXFeedsEnumImpl).Item(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIXFeedsManager_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIXFeedsManager_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIXFeedsManager_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIXFeedsManager_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIXFeedsManager_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIXFeedsManager_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIXFeedsManager_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIXFeedsManager_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXFeedsManager_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXFeedsManager_12(self: COpaquePointer?, a0: Int): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIXFeedsManager_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXFeedsManager_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXFeedsManager_15(self: COpaquePointer?, a0: UInt): Int = method(self, 15).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIXFeedsManager_16(self: COpaquePointer?): Int = method(self, 16).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIXFeedsManager_17(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIXFeedsManager_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IXFeedsManager(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun RootFolder(riid: CPointer<*>?, ppv: CPointer<*>?): Int = checkHresult(abiIXFeedsManager_3(ptr, riid, ppv))
    fun RootFolder(riid: CValuesRef<*>?, ppv: CValuesRef<*>?): Int = memScoped { RootFolder(riid?.getPointer(this), ppv?.getPointer(this)) }
    fun IsSubscribed(pszUrl: CPointer<*>?, pbSubscribed: CPointer<*>?): Int = checkHresult(abiIXFeedsManager_4(ptr, pszUrl, pbSubscribed))
    fun IsSubscribed(pszUrl: CValuesRef<*>?, pbSubscribed: CValuesRef<*>?): Int = memScoped { IsSubscribed(pszUrl?.getPointer(this), pbSubscribed?.getPointer(this)) }
    fun ExistsFeed(pszPath: CPointer<*>?, pbFeedExists: CPointer<*>?): Int = checkHresult(abiIXFeedsManager_5(ptr, pszPath, pbFeedExists))
    fun ExistsFeed(pszPath: CValuesRef<*>?, pbFeedExists: CValuesRef<*>?): Int = memScoped { ExistsFeed(pszPath?.getPointer(this), pbFeedExists?.getPointer(this)) }
    fun GetFeed(pszPath: CPointer<*>?, riid: CPointer<*>?, ppv: CPointer<*>?): Int = checkHresult(abiIXFeedsManager_6(ptr, pszPath, riid, ppv))
    fun GetFeed(pszPath: CValuesRef<*>?, riid: CValuesRef<*>?, ppv: CValuesRef<*>?): Int = memScoped { GetFeed(pszPath?.getPointer(this), riid?.getPointer(this), ppv?.getPointer(this)) }
    fun GetFeedByUrl(pszUrl: CPointer<*>?, riid: CPointer<*>?, ppv: CPointer<*>?): Int = checkHresult(abiIXFeedsManager_7(ptr, pszUrl, riid, ppv))
    fun GetFeedByUrl(pszUrl: CValuesRef<*>?, riid: CValuesRef<*>?, ppv: CValuesRef<*>?): Int = memScoped { GetFeedByUrl(pszUrl?.getPointer(this), riid?.getPointer(this), ppv?.getPointer(this)) }
    fun ExistsFolder(pszPath: CPointer<*>?, pbFolderExists: CPointer<*>?): Int = checkHresult(abiIXFeedsManager_8(ptr, pszPath, pbFolderExists))
    fun ExistsFolder(pszPath: CValuesRef<*>?, pbFolderExists: CValuesRef<*>?): Int = memScoped { ExistsFolder(pszPath?.getPointer(this), pbFolderExists?.getPointer(this)) }
    fun GetFolder(pszPath: CPointer<*>?, riid: CPointer<*>?, ppv: CPointer<*>?): Int = checkHresult(abiIXFeedsManager_9(ptr, pszPath, riid, ppv))
    fun GetFolder(pszPath: CValuesRef<*>?, riid: CValuesRef<*>?, ppv: CValuesRef<*>?): Int = memScoped { GetFolder(pszPath?.getPointer(this), riid?.getPointer(this), ppv?.getPointer(this)) }
    fun DeleteFeed(pszPath: CPointer<*>?): Int = checkHresult(abiIXFeedsManager_10(ptr, pszPath))
    fun DeleteFeed(pszPath: CValuesRef<*>?): Int = memScoped { DeleteFeed(pszPath?.getPointer(this)) }
    fun DeleteFolder(pszPath: CPointer<*>?): Int = checkHresult(abiIXFeedsManager_11(ptr, pszPath))
    fun DeleteFolder(pszPath: CValuesRef<*>?): Int = memScoped { DeleteFolder(pszPath?.getPointer(this)) }
    fun BackgroundSync(fbsa: Int): Int = checkHresult(abiIXFeedsManager_12(ptr, fbsa))
    fun BackgroundSyncStatus(pfbss: CPointer<*>?): Int = checkHresult(abiIXFeedsManager_13(ptr, pfbss))
    fun BackgroundSyncStatus(pfbss: CValuesRef<*>?): Int = memScoped { BackgroundSyncStatus(pfbss?.getPointer(this)) }
    fun DefaultInterval(puiInterval: CPointer<*>?): Int = checkHresult(abiIXFeedsManager_14(ptr, puiInterval))
    fun DefaultInterval(puiInterval: CValuesRef<*>?): Int = memScoped { DefaultInterval(puiInterval?.getPointer(this)) }
    fun SetDefaultInterval(uiInterval: UInt): Int = checkHresult(abiIXFeedsManager_15(ptr, uiInterval))
    fun AsyncSyncAll(): Int = checkHresult(abiIXFeedsManager_16(ptr))
    fun Normalize(pStreamIn: CPointer<*>?, ppStreamOut: CPointer<*>?): Int = checkHresult(abiIXFeedsManager_17(ptr, pStreamIn, ppStreamOut))
    fun Normalize(pStreamIn: CValuesRef<*>?, ppStreamOut: CValuesRef<*>?): Int = memScoped { Normalize(pStreamIn?.getPointer(this), ppStreamOut?.getPointer(this)) }
    fun ItemCountLimit(puiItemCountLimit: CPointer<*>?): Int = checkHresult(abiIXFeedsManager_18(ptr, puiItemCountLimit))
    fun ItemCountLimit(puiItemCountLimit: CValuesRef<*>?): Int = memScoped { ItemCountLimit(puiItemCountLimit?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5357e238u, 0xfb12u, 0x4acau, 0xa930cab7832b84bfuL)
    }
}

interface IXFeedsManagerImpl {
    fun RootFolder(riid: COpaquePointer?, ppv: COpaquePointer?): Int
    fun IsSubscribed(pszUrl: COpaquePointer?, pbSubscribed: COpaquePointer?): Int
    fun ExistsFeed(pszPath: COpaquePointer?, pbFeedExists: COpaquePointer?): Int
    fun GetFeed(pszPath: COpaquePointer?, riid: COpaquePointer?, ppv: COpaquePointer?): Int
    fun GetFeedByUrl(pszUrl: COpaquePointer?, riid: COpaquePointer?, ppv: COpaquePointer?): Int
    fun ExistsFolder(pszPath: COpaquePointer?, pbFolderExists: COpaquePointer?): Int
    fun GetFolder(pszPath: COpaquePointer?, riid: COpaquePointer?, ppv: COpaquePointer?): Int
    fun DeleteFeed(pszPath: COpaquePointer?): Int
    fun DeleteFolder(pszPath: COpaquePointer?): Int
    fun BackgroundSync(fbsa: Int): Int
    fun BackgroundSyncStatus(pfbss: COpaquePointer?): Int
    fun DefaultInterval(puiInterval: COpaquePointer?): Int
    fun SetDefaultInterval(uiInterval: UInt): Int
    fun AsyncSyncAll(): Int
    fun Normalize(pStreamIn: COpaquePointer?, ppStreamOut: COpaquePointer?): Int
    fun ItemCountLimit(puiItemCountLimit: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5357e238u, 0xfb12u, 0x4acau, 0xa930cab7832b84bfuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x5357e238u, 0xfb12u, 0x4acau, 0xa930cab7832b84bfuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXFeedsManagerImpl).RootFolder(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXFeedsManagerImpl).IsSubscribed(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXFeedsManagerImpl).ExistsFeed(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IXFeedsManagerImpl).GetFeed(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IXFeedsManagerImpl).GetFeedByUrl(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXFeedsManagerImpl).ExistsFolder(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IXFeedsManagerImpl).GetFolder(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXFeedsManagerImpl).DeleteFeed(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXFeedsManagerImpl).DeleteFolder(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IXFeedsManagerImpl).BackgroundSync(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXFeedsManagerImpl).BackgroundSyncStatus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXFeedsManagerImpl).DefaultInterval(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IXFeedsManagerImpl).SetDefaultInterval(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IXFeedsManagerImpl).AsyncSyncAll() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXFeedsManagerImpl).Normalize(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXFeedsManagerImpl).ItemCountLimit(a0) } },
            ))
        }
    }
}

typealias PlayerState = Int

const val stop_state: Int = 0

const val pause_state: Int = 1

const val play_state: Int = 2

class TimedLevel(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4112, 8)

    val frequency: CPointer<UByteVar> get() = arrayMemberAt(0L)
    val waveform: CPointer<UByteVar> get() = arrayMemberAt(2048L)
    var state: Int
        get() = memberAt<IntVar>(4096L).value
        set(value) {
            memberAt<IntVar>(4096L).value = value
        }
    var timeStamp: Long
        get() = memberAt<LongVar>(4104L).value
        set(value) {
            memberAt<LongVar>(4104L).value = value
        }
}

typealias WMPAccountType = Int

const val wmpatBuyOnly: Int = 1

const val wmpatSubscription: Int = 2

const val wmpatJanus: Int = 3

typealias WMPBurnFormat = Int

const val wmpbfAudioCD: Int = 0

const val wmpbfDataCD: Int = 1

typealias WMPBurnState = Int

const val wmpbsUnknown: Int = 0

const val wmpbsBusy: Int = 1

const val wmpbsReady: Int = 2

const val wmpbsWaitingForDisc: Int = 3

const val wmpbsRefreshStatusPending: Int = 4

const val wmpbsPreparingToBurn: Int = 5

const val wmpbsBurning: Int = 6

const val wmpbsStopped: Int = 7

const val wmpbsErasing: Int = 8

const val wmpbsDownloading: Int = 9

typealias WMPCallbackNotification = Int

const val wmpcnLoginStateChange: Int = 1

const val wmpcnAuthResult: Int = 2

const val wmpcnLicenseUpdated: Int = 3

const val wmpcnNewCatalogAvailable: Int = 4

const val wmpcnNewPluginAvailable: Int = 5

const val wmpcnDisableRadioSkipping: Int = 6

class WMPContextMenuInfo(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var dwID: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var bstrMenuText: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var bstrHelpText: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

typealias WMPDeviceStatus = Int

const val wmpdsUnknown: Int = 0

const val wmpdsPartnershipExists: Int = 1

const val wmpdsPartnershipDeclined: Int = 2

const val wmpdsPartnershipAnother: Int = 3

const val wmpdsManualDevice: Int = 4

const val wmpdsNewDevice: Int = 5

const val wmpdsLast: Int = 6

typealias WMPFolderScanState = Int

const val wmpfssUnknown: Int = 0

const val wmpfssScanning: Int = 1

const val wmpfssUpdating: Int = 2

const val wmpfssStopped: Int = 3

val WMPLib: CValue<GUID> get() = guidOf(0x6bf52a50u, 0x394au, 0x11d3u, 0xb15300c04f79faa6uL)

typealias WMPLibraryType = Int

const val wmpltUnknown: Int = 0

const val wmpltAll: Int = 1

const val wmpltLocal: Int = 2

const val wmpltRemote: Int = 3

const val wmpltDisc: Int = 4

const val wmpltPortableDevice: Int = 5

typealias WMPOpenState = Int

const val wmposUndefined: Int = 0

const val wmposPlaylistChanging: Int = 1

const val wmposPlaylistLocating: Int = 2

const val wmposPlaylistConnecting: Int = 3

const val wmposPlaylistLoading: Int = 4

const val wmposPlaylistOpening: Int = 5

const val wmposPlaylistOpenNoMedia: Int = 6

const val wmposPlaylistChanged: Int = 7

const val wmposMediaChanging: Int = 8

const val wmposMediaLocating: Int = 9

const val wmposMediaConnecting: Int = 10

const val wmposMediaLoading: Int = 11

const val wmposMediaOpening: Int = 12

const val wmposMediaOpen: Int = 13

const val wmposBeginCodecAcquisition: Int = 14

const val wmposEndCodecAcquisition: Int = 15

const val wmposBeginLicenseAcquisition: Int = 16

const val wmposEndLicenseAcquisition: Int = 17

const val wmposBeginIndividualization: Int = 18

const val wmposEndIndividualization: Int = 19

const val wmposMediaWaiting: Int = 20

const val wmposOpeningUnknownURL: Int = 21

typealias WMPPartnerNotification = Int

const val wmpsnBackgroundProcessingBegin: Int = 1

const val wmpsnBackgroundProcessingEnd: Int = 2

const val wmpsnCatalogDownloadFailure: Int = 3

const val wmpsnCatalogDownloadComplete: Int = 4

typealias WMPPlayState = Int

const val wmppsUndefined: Int = 0

const val wmppsStopped: Int = 1

const val wmppsPaused: Int = 2

const val wmppsPlaying: Int = 3

const val wmppsScanForward: Int = 4

const val wmppsScanReverse: Int = 5

const val wmppsBuffering: Int = 6

const val wmppsWaiting: Int = 7

const val wmppsMediaEnded: Int = 8

const val wmppsTransitioning: Int = 9

const val wmppsReady: Int = 10

const val wmppsReconnecting: Int = 11

const val wmppsLast: Int = 12

typealias WMPPlaylistChangeEventType = Int

const val wmplcUnknown: Int = 0

const val wmplcClear: Int = 1

const val wmplcInfoChange: Int = 2

const val wmplcMove: Int = 3

const val wmplcDelete: Int = 4

const val wmplcInsert: Int = 5

const val wmplcAppend: Int = 6

const val wmplcPrivate: Int = 7

const val wmplcNameChange: Int = 8

const val wmplcMorph: Int = 9

const val wmplcSort: Int = 10

const val wmplcLast: Int = 11

typealias WMPPlugin_Caps = Int

const val WMPPlugin_Caps_CannotConvertFormats: Int = 1

val WMPRemoteMediaServices: CValue<GUID> get() = guidOf(0xdf333473u, 0x2cf7u, 0x4be2u, 0x907f9aad5661364fuL)

typealias WMPRipState = Int

const val wmprsUnknown: Int = 0

const val wmprsRipping: Int = 1

const val wmprsStopped: Int = 2

typealias WMPServices_StreamState = Int

const val WMPServices_StreamState_Stop: Int = 0

const val WMPServices_StreamState_Pause: Int = 1

const val WMPServices_StreamState_Play: Int = 2

typealias WMPStreamingType = Int

const val wmpstUnknown: Int = 0

const val wmpstMusic: Int = 1

const val wmpstVideo: Int = 2

const val wmpstRadio: Int = 3

typealias WMPStringCollectionChangeEventType = Int

const val wmpsccetUnknown: Int = 0

const val wmpsccetInsert: Int = 1

const val wmpsccetChange: Int = 2

const val wmpsccetDelete: Int = 3

const val wmpsccetClear: Int = 4

const val wmpsccetBeginUpdates: Int = 5

const val wmpsccetEndUpdates: Int = 6

typealias WMPSubscriptionDownloadState = Int

const val wmpsdlsDownloading: Int = 0

const val wmpsdlsPaused: Int = 1

const val wmpsdlsProcessing: Int = 2

const val wmpsdlsCompleted: Int = 3

const val wmpsdlsCancelled: Int = 4

typealias WMPSubscriptionServiceEvent = Int

const val wmpsseCurrentBegin: Int = 1

const val wmpsseCurrentEnd: Int = 2

const val wmpsseFullBegin: Int = 3

const val wmpsseFullEnd: Int = 4

typealias WMPSyncState = Int

const val wmpssUnknown: Int = 0

const val wmpssSynchronizing: Int = 1

const val wmpssStopped: Int = 2

const val wmpssEstimating: Int = 3

const val wmpssLast: Int = 4

typealias WMPTaskType = Int

const val wmpttBrowse: Int = 1

const val wmpttSync: Int = 2

const val wmpttBurn: Int = 3

const val wmpttCurrent: Int = 4

typealias WMPTemplateSize = Int

const val wmptsSmall: Int = 0

const val wmptsMedium: Int = 1

const val wmptsLarge: Int = 2

typealias WMPTransactionType = Int

const val wmpttNoTransaction: Int = 0

const val wmpttDownload: Int = 1

const val wmpttBuy: Int = 2

class WMP_WMDM_METADATA_ROUND_TRIP_DEVICE2PC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(22, 1)

    var dwCurrentTransactionID: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwReturnedObjectCount: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwUnretrievedObjectCount: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwDeletedObjectStartingOffset: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    val wsObjectPathnameList: CPointer<UShortVar> get() = arrayMemberAt(20L)
}

class WMP_WMDM_METADATA_ROUND_TRIP_PC2DEVICE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 1)

    var dwChangesSinceTransactionID: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwResultSetStartingIndex: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

val WindowsMediaPlayer: CValue<GUID> get() = guidOf(0x6bf52a52u, 0x394au, 0x11d3u, 0xb15300c04f79faa6uL)

open class _WMPOCXEvents(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6bf52a51u, 0x394au, 0x11d3u, 0xb15300c04f79faa6uL)
    }
}

interface _WMPOCXEventsImpl : windows.win32.system.com.IDispatchImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6bf52a51u, 0x394au, 0x11d3u, 0xb15300c04f79faa6uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x6bf52a51u, 0x394au, 0x11d3u, 0xb15300c04f79faa6uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as _WMPOCXEventsImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as _WMPOCXEventsImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as _WMPOCXEventsImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as _WMPOCXEventsImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
            ))
        }
    }
}

