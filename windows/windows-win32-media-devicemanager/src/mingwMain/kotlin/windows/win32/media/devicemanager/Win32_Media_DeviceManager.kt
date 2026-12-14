@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.media.devicemanager

import kotlinx.cinterop.*
import windows.runtime.*

const val IOCTL_MTP_CUSTOM_COMMAND: UInt = 0x3150544du

const val MTP_NEXTPHASE_READ_DATA: UInt = 0x1u

const val MTP_NEXTPHASE_WRITE_DATA: UInt = 0x2u

const val MTP_NEXTPHASE_NO_DATA: UInt = 0x3u

const val RSA_KEY_LEN: UInt = 0x40u

const val SAC_SESSION_KEYLEN: UInt = 0x8u

const val SAC_PROTOCOL_WMDM: UInt = 0x1u

const val SAC_PROTOCOL_V1: UInt = 0x2u

const val SAC_CERT_X509: UInt = 0x1u

const val SAC_CERT_V1: UInt = 0x2u

val WMDM_DEVICE_PROTOCOL_MTP: CValue<GUID> get() = guidOf(0x979e54e5u, 0xafcu, 0x4604u, 0x8d93dc798a4bcf45uL)

val WMDM_DEVICE_PROTOCOL_RAPI: CValue<GUID> get() = guidOf(0x2a11ed91u, 0x8c8fu, 0x41e4u, 0x82d18386e003561cuL)

val WMDM_DEVICE_PROTOCOL_MSC: CValue<GUID> get() = guidOf(0xa4d2c26cu, 0xa881u, 0x44bbu, 0xbd5d1f703c71f7a9uL)

val WMDM_SERVICE_PROVIDER_VENDOR_MICROSOFT: CValue<GUID> get() = guidOf(0x7de8686du, 0x78eeu, 0x43eau, 0xa496c625ac91cc5duL)

const val WMDMID_LENGTH: UInt = 0x80u

const val WMDM_MAC_LENGTH: UInt = 0x8u

const val WMDM_S_NOT_ALL_PROPERTIES_APPLIED: Int = 282625

const val WMDM_S_NOT_ALL_PROPERTIES_RETRIEVED: Int = 282626

const val WMDM_E_BUSY: Int = -2147201024

const val WMDM_E_INTERFACEDEAD: Int = -2147201023

const val WMDM_E_INVALIDTYPE: Int = -2147201022

const val WMDM_E_PROCESSFAILED: Int = -2147201021

const val WMDM_E_NOTSUPPORTED: Int = -2147201020

const val WMDM_E_NOTCERTIFIED: Int = -2147201019

const val WMDM_E_NORIGHTS: Int = -2147201018

const val WMDM_E_CALL_OUT_OF_SEQUENCE: Int = -2147201017

const val WMDM_E_BUFFERTOOSMALL: Int = -2147201016

const val WMDM_E_MOREDATA: Int = -2147201015

const val WMDM_E_MAC_CHECK_FAILED: Int = -2147201014

const val WMDM_E_USER_CANCELLED: Int = -2147201013

const val WMDM_E_SDMI_TRIGGER: Int = -2147201012

const val WMDM_E_SDMI_NOMORECOPIES: Int = -2147201011

const val WMDM_E_REVOKED: Int = -2147201010

const val WMDM_E_LICENSE_NOTEXIST: Int = -2147201009

const val WMDM_E_INCORRECT_APPSEC: Int = -2147201008

const val WMDM_E_INCORRECT_RIGHTS: Int = -2147201007

const val WMDM_E_LICENSE_EXPIRED: Int = -2147201006

const val WMDM_E_CANTOPEN_PMSN_SERVICE_PIPE: Int = -2147201005

const val WMDM_E_TOO_MANY_SESSIONS: Int = -2147201005

const val WMDM_WMDM_REVOKED: UInt = 0x1u

const val WMDM_APP_REVOKED: UInt = 0x2u

const val WMDM_SP_REVOKED: UInt = 0x4u

const val WMDM_SCP_REVOKED: UInt = 0x8u

const val WMDM_GET_FORMAT_SUPPORT_AUDIO: UInt = 0x1u

const val WMDM_GET_FORMAT_SUPPORT_VIDEO: UInt = 0x2u

const val WMDM_GET_FORMAT_SUPPORT_FILE: UInt = 0x4u

const val WMDM_RIGHTS_PLAYBACKCOUNT: UInt = 0x1u

const val WMDM_RIGHTS_EXPIRATIONDATE: UInt = 0x2u

const val WMDM_RIGHTS_GROUPID: UInt = 0x4u

const val WMDM_RIGHTS_FREESERIALIDS: UInt = 0x8u

const val WMDM_RIGHTS_NAMEDSERIALIDS: UInt = 0x10u

const val WMDM_DEVICE_TYPE_PLAYBACK: UInt = 0x1u

const val WMDM_DEVICE_TYPE_RECORD: UInt = 0x2u

const val WMDM_DEVICE_TYPE_DECODE: UInt = 0x4u

const val WMDM_DEVICE_TYPE_ENCODE: UInt = 0x8u

const val WMDM_DEVICE_TYPE_STORAGE: UInt = 0x10u

const val WMDM_DEVICE_TYPE_VIRTUAL: UInt = 0x20u

const val WMDM_DEVICE_TYPE_SDMI: UInt = 0x40u

const val WMDM_DEVICE_TYPE_NONSDMI: UInt = 0x80u

const val WMDM_DEVICE_TYPE_NONREENTRANT: UInt = 0x100u

const val WMDM_DEVICE_TYPE_FILELISTRESYNC: UInt = 0x200u

const val WMDM_DEVICE_TYPE_VIEW_PREF_METADATAVIEW: UInt = 0x400u

const val WMDM_POWER_CAP_BATTERY: UInt = 0x1u

const val WMDM_POWER_CAP_EXTERNAL: UInt = 0x2u

const val WMDM_POWER_IS_BATTERY: UInt = 0x4u

const val WMDM_POWER_IS_EXTERNAL: UInt = 0x8u

const val WMDM_POWER_PERCENT_AVAILABLE: UInt = 0x10u

const val WMDM_STATUS_READY: UInt = 0x1u

const val WMDM_STATUS_BUSY: UInt = 0x2u

const val WMDM_STATUS_DEVICE_NOTPRESENT: UInt = 0x4u

const val WMDM_STATUS_DEVICECONTROL_PLAYING: UInt = 0x8u

const val WMDM_STATUS_DEVICECONTROL_RECORDING: UInt = 0x10u

const val WMDM_STATUS_DEVICECONTROL_PAUSED: UInt = 0x20u

const val WMDM_STATUS_DEVICECONTROL_REMOTE: UInt = 0x40u

const val WMDM_STATUS_DEVICECONTROL_STREAM: UInt = 0x80u

const val WMDM_STATUS_STORAGE_NOTPRESENT: UInt = 0x100u

const val WMDM_STATUS_STORAGE_INITIALIZING: UInt = 0x200u

const val WMDM_STATUS_STORAGE_BROKEN: UInt = 0x400u

const val WMDM_STATUS_STORAGE_NOTSUPPORTED: UInt = 0x800u

const val WMDM_STATUS_STORAGE_UNFORMATTED: UInt = 0x1000u

const val WMDM_STATUS_STORAGECONTROL_INSERTING: UInt = 0x2000u

const val WMDM_STATUS_STORAGECONTROL_DELETING: UInt = 0x4000u

const val WMDM_STATUS_STORAGECONTROL_APPENDING: UInt = 0x8000u

const val WMDM_STATUS_STORAGECONTROL_MOVING: UInt = 0x10000u

const val WMDM_STATUS_STORAGECONTROL_READING: UInt = 0x20000u

const val WMDM_DEVICECAP_CANPLAY: UInt = 0x1u

const val WMDM_DEVICECAP_CANSTREAMPLAY: UInt = 0x2u

const val WMDM_DEVICECAP_CANRECORD: UInt = 0x4u

const val WMDM_DEVICECAP_CANSTREAMRECORD: UInt = 0x8u

const val WMDM_DEVICECAP_CANPAUSE: UInt = 0x10u

const val WMDM_DEVICECAP_CANRESUME: UInt = 0x20u

const val WMDM_DEVICECAP_CANSTOP: UInt = 0x40u

const val WMDM_DEVICECAP_CANSEEK: UInt = 0x80u

const val WMDM_DEVICECAP_HASSECURECLOCK: UInt = 0x100u

const val WMDM_SEEK_REMOTECONTROL: UInt = 0x1u

const val WMDM_SEEK_STREAMINGAUDIO: UInt = 0x2u

const val WMDM_STORAGE_ATTR_FILESYSTEM: UInt = 0x1u

const val WMDM_STORAGE_ATTR_REMOVABLE: UInt = 0x2u

const val WMDM_STORAGE_ATTR_NONREMOVABLE: UInt = 0x4u

const val WMDM_FILE_ATTR_FOLDER: UInt = 0x8u

const val WMDM_FILE_ATTR_LINK: UInt = 0x10u

const val WMDM_FILE_ATTR_FILE: UInt = 0x20u

const val WMDM_FILE_ATTR_VIDEO: UInt = 0x40u

const val WMDM_STORAGE_ATTR_CANEDITMETADATA: UInt = 0x80u

const val WMDM_STORAGE_ATTR_FOLDERS: UInt = 0x100u

const val WMDM_FILE_ATTR_AUDIO: UInt = 0x1000u

const val WMDM_FILE_ATTR_DATA: UInt = 0x2000u

const val WMDM_FILE_ATTR_CANPLAY: UInt = 0x4000u

const val WMDM_FILE_ATTR_CANDELETE: UInt = 0x8000u

const val WMDM_FILE_ATTR_CANMOVE: UInt = 0x10000u

const val WMDM_FILE_ATTR_CANRENAME: UInt = 0x20000u

const val WMDM_FILE_ATTR_CANREAD: UInt = 0x40000u

const val WMDM_FILE_ATTR_MUSIC: UInt = 0x80000u

const val WMDM_FILE_CREATE_OVERWRITE: UInt = 0x100000u

const val WMDM_FILE_ATTR_AUDIOBOOK: UInt = 0x200000u

const val WMDM_FILE_ATTR_HIDDEN: UInt = 0x400000u

const val WMDM_FILE_ATTR_SYSTEM: UInt = 0x800000u

const val WMDM_FILE_ATTR_READONLY: UInt = 0x1000000u

const val WMDM_STORAGE_ATTR_HAS_FOLDERS: UInt = 0x2000000u

const val WMDM_STORAGE_ATTR_HAS_FILES: UInt = 0x4000000u

const val WMDM_STORAGE_IS_DEFAULT: UInt = 0x8000000u

const val WMDM_STORAGE_CONTAINS_DEFAULT: UInt = 0x10000000u

const val WMDM_STORAGE_ATTR_VIRTUAL: UInt = 0x20000000u

const val WMDM_STORAGECAP_FOLDERSINROOT: UInt = 0x1u

const val WMDM_STORAGECAP_FILESINROOT: UInt = 0x2u

const val WMDM_STORAGECAP_FOLDERSINFOLDERS: UInt = 0x4u

const val WMDM_STORAGECAP_FILESINFOLDERS: UInt = 0x8u

const val WMDM_STORAGECAP_FOLDERLIMITEXISTS: UInt = 0x10u

const val WMDM_STORAGECAP_FILELIMITEXISTS: UInt = 0x20u

const val WMDM_STORAGECAP_NOT_INITIALIZABLE: UInt = 0x40u

const val WMDM_MODE_BLOCK: UInt = 0x1u

const val WMDM_MODE_THREAD: UInt = 0x2u

const val WMDM_CONTENT_FILE: UInt = 0x4u

const val WMDM_CONTENT_FOLDER: UInt = 0x8u

const val WMDM_CONTENT_OPERATIONINTERFACE: UInt = 0x10u

const val WMDM_MODE_QUERY: UInt = 0x20u

const val WMDM_MODE_PROGRESS: UInt = 0x40u

const val WMDM_MODE_TRANSFER_PROTECTED: UInt = 0x80u

const val WMDM_MODE_TRANSFER_UNPROTECTED: UInt = 0x100u

const val WMDM_STORAGECONTROL_INSERTBEFORE: UInt = 0x200u

const val WMDM_STORAGECONTROL_INSERTAFTER: UInt = 0x400u

const val WMDM_STORAGECONTROL_INSERTINTO: UInt = 0x800u

const val WMDM_MODE_RECURSIVE: UInt = 0x1000u

const val WMDM_RIGHTS_PLAY_ON_PC: UInt = 0x1u

const val WMDM_RIGHTS_COPY_TO_NON_SDMI_DEVICE: UInt = 0x2u

const val WMDM_RIGHTS_COPY_TO_CD: UInt = 0x8u

const val WMDM_RIGHTS_COPY_TO_SDMI_DEVICE: UInt = 0x10u

const val WMDM_SEEK_BEGIN: UInt = 0x1u

const val WMDM_SEEK_CURRENT: UInt = 0x2u

const val WMDM_SEEK_END: UInt = 0x8u

const val DO_NOT_VIRTUALIZE_STORAGES_AS_DEVICES: UInt = 0x1u

const val ALLOW_OUTOFBAND_NOTIFICATION: UInt = 0x2u

const val MDSP_READ: UInt = 0x1u

const val MDSP_WRITE: UInt = 0x2u

const val MDSP_SEEK_BOF: UInt = 0x1u

const val MDSP_SEEK_CUR: UInt = 0x2u

const val MDSP_SEEK_EOF: UInt = 0x4u

const val WMDM_SCP_EXAMINE_EXTENSION: Int = 1

const val WMDM_SCP_EXAMINE_DATA: Int = 2

const val WMDM_SCP_DECIDE_DATA: Int = 8

const val WMDM_SCP_PROTECTED_OUTPUT: Int = 16

const val WMDM_SCP_UNPROTECTED_OUTPUT: Int = 32

const val WMDM_SCP_RIGHTS_DATA: Int = 64

const val WMDM_SCP_TRANSFER_OBJECTDATA: Int = 32

const val WMDM_SCP_NO_MORE_CHANGES: Int = 64

const val WMDM_SCP_DRMINFO_NOT_DRMPROTECTED: Int = 0

const val WMDM_SCP_DRMINFO_V1HEADER: Int = 1

const val WMDM_SCP_DRMINFO_V2HEADER: Int = 2

val SCP_EVENTID_ACQSECURECLOCK: CValue<GUID> get() = guidOf(0x86248cc9u, 0x4a59u, 0x43e2u, 0x914648a7f3f4140cuL)

val SCP_EVENTID_NEEDTOINDIV: CValue<GUID> get() = guidOf(0x87a507c7u, 0xb469u, 0x4386u, 0xb976d5d1ce538a6fuL)

val SCP_EVENTID_DRMINFO: CValue<GUID> get() = guidOf(0x213dd287u, 0x41d2u, 0x432bu, 0x9e3f3b4f7b3581dduL)

val SCP_PARAMID_DRMVERSION: CValue<GUID> get() = guidOf(0x41d0155du, 0x7cc7u, 0x4217u, 0xada9005074624da4uL)

const val SAC_MAC_LEN: UInt = 0x8u

const val WMDM_LOG_SEV_INFO: UInt = 0x1u

const val WMDM_LOG_SEV_WARN: UInt = 0x2u

const val WMDM_LOG_SEV_ERROR: UInt = 0x4u

const val WMDM_LOG_NOTIMESTAMP: UInt = 0x10u

const val g_wszWMDMFileName: String = "WMDM/FileName"

const val g_wszWMDMFormatCode: String = "WMDM/FormatCode"

const val g_wszWMDMLastModifiedDate: String = "WMDM/LastModifiedDate"

const val g_wszWMDMFileCreationDate: String = "WMDM/FileCreationDate"

const val g_wszWMDMFileSize: String = "WMDM/FileSize"

const val g_wszWMDMFileAttributes: String = "WMDM/FileAttributes"

const val g_wszAudioWAVECodec: String = "WMDM/AudioWAVECodec"

const val g_wszVideoFourCCCodec: String = "WMDM/VideoFourCCCodec"

const val g_wszWMDMTitle: String = "WMDM/Title"

const val g_wszWMDMAuthor: String = "WMDM/Author"

const val g_wszWMDMDescription: String = "WMDM/Description"

const val g_wszWMDMIsProtected: String = "WMDM/IsProtected"

const val g_wszWMDMAlbumTitle: String = "WMDM/AlbumTitle"

const val g_wszWMDMAlbumArtist: String = "WMDM/AlbumArtist"

const val g_wszWMDMTrack: String = "WMDM/Track"

const val g_wszWMDMGenre: String = "WMDM/Genre"

const val g_wszWMDMTrackMood: String = "WMDM/TrackMood"

const val g_wszWMDMAlbumCoverFormat: String = "WMDM/AlbumCoverFormat"

const val g_wszWMDMAlbumCoverSize: String = "WMDM/AlbumCoverSize"

const val g_wszWMDMAlbumCoverHeight: String = "WMDM/AlbumCoverHeight"

const val g_wszWMDMAlbumCoverWidth: String = "WMDM/AlbumCoverWidth"

const val g_wszWMDMAlbumCoverDuration: String = "WMDM/AlbumCoverDuration"

const val g_wszWMDMAlbumCoverData: String = "WMDM/AlbumCoverData"

const val g_wszWMDMYear: String = "WMDM/Year"

const val g_wszWMDMComposer: String = "WMDM/Composer"

const val g_wszWMDMCodec: String = "WMDM/Codec"

const val g_wszWMDMDRMId: String = "WMDM/DRMId"

const val g_wszWMDMBitrate: String = "WMDM/Bitrate"

const val g_wszWMDMBitRateType: String = "WMDM/BitRateType"

const val g_wszWMDMSampleRate: String = "WMDM/SampleRate"

const val g_wszWMDMNumChannels: String = "WMDM/NumChannels"

const val g_wszWMDMBlockAlignment: String = "WMDM/BlockAlignment"

const val g_wszWMDMAudioBitDepth: String = "WMDM/AudioBitDepth"

const val g_wszWMDMTotalBitrate: String = "WMDM/TotalBitrate"

const val g_wszWMDMVideoBitrate: String = "WMDM/VideoBitrate"

const val g_wszWMDMFrameRate: String = "WMDM/FrameRate"

const val g_wszWMDMScanType: String = "WMDM/ScanType"

const val g_wszWMDMKeyFrameDistance: String = "WMDM/KeyFrameDistance"

const val g_wszWMDMBufferSize: String = "WMDM/BufferSize"

const val g_wszWMDMQualitySetting: String = "WMDM/QualitySetting"

const val g_wszWMDMEncodingProfile: String = "WMDM/EncodingProfile"

const val g_wszWMDMDuration: String = "WMDM/Duration"

const val g_wszWMDMAlbumArt: String = "WMDM/AlbumArt"

const val g_wszWMDMBuyNow: String = "WMDM/BuyNow"

const val g_wszWMDMNonConsumable: String = "WMDM/NonConsumable"

const val g_wszWMDMediaClassPrimaryID: String = "WMDM/MediaClassPrimaryID"

const val g_wszWMDMMediaClassSecondaryID: String = "WMDM/MediaClassSecondaryID"

const val g_wszWMDMUserEffectiveRating: String = "WMDM/UserEffectiveRating"

const val g_wszWMDMUserRating: String = "WMDM/UserRating"

const val g_wszWMDMUserRatingOnDevice: String = "WMDM/UserRatingOnDevice"

const val g_wszWMDMPlayCount: String = "WMDM/PlayCount"

const val g_wszWMDMDevicePlayCount: String = "WMDM/DevicePlayCount"

const val g_wszWMDMAuthorDate: String = "WMDM/AuthorDate"

const val g_wszWMDMUserLastPlayTime: String = "WMDM/UserLastPlayTime"

const val g_wszWMDMSubTitle: String = "WMDM/SubTitle"

const val g_wszWMDMSubTitleDescription: String = "WMDM/SubTitleDescription"

const val g_wszWMDMMediaCredits: String = "WMDM/MediaCredits"

const val g_wszWMDMMediaStationName: String = "WMDM/MediaStationName"

const val g_wszWMDMMediaOriginalChannel: String = "WMDM/MediaOriginalChannel"

const val g_wszWMDMMediaOriginalBroadcastDateTime: String = "WMDM/MediaOriginalBroadcastDateTime"

const val g_wszWMDMProviderCopyright: String = "WMDM/ProviderCopyright"

const val g_wszWMDMSyncID: String = "WMDM/SyncID"

const val g_wszWMDMPersistentUniqueID: String = "WMDM/PersistentUniqueID"

const val g_wszWMDMWidth: String = "WMDM/Width"

const val g_wszWMDMHeight: String = "WMDM/Height"

const val g_wszWMDMSyncTime: String = "WMDM/SyncTime"

const val g_wszWMDMParentalRating: String = "WMDM/ParentalRating"

const val g_wszWMDMMetaGenre: String = "WMDM/MetaGenre"

const val g_wszWMDMIsRepeat: String = "WMDM/IsRepeat"

const val g_wszWMDMSupportedDeviceProperties: String = "WMDM/SupportedDeviceProperties"

const val g_wszWMDMDeviceFriendlyName: String = "WMDM/DeviceFriendlyName"

const val g_wszWMDMFormatsSupported: String = "WMDM/FormatsSupported"

const val g_wszWMDMFormatsSupportedAreOrdered: String = "WMDM/FormatsSupportedAreOrdered"

const val g_wszWMDMSyncRelationshipID: String = "WMDM/SyncRelationshipID"

const val g_wszWMDMDeviceModelName: String = "WMDM/DeviceModelName"

const val g_wszWMDMDeviceFirmwareVersion: String = "WMDM/DeviceFirmwareVersion"

const val g_wszWMDMDeviceVendorExtension: String = "WMDM/DeviceVendorExtension"

const val g_wszWMDMDeviceProtocol: String = "WMDM/DeviceProtocol"

const val g_wszWMDMDeviceServiceProviderVendor: String = "WMDM/DeviceServiceProviderVendor"

const val g_wszWMDMDeviceRevocationInfo: String = "WMDM/DeviceRevocationInfo"

const val g_wszWMDMCollectionID: String = "WMDM/CollectionID"

const val g_wszWMDMOwner: String = "WMDM/Owner"

const val g_wszWMDMEditor: String = "WMDM/Editor"

const val g_wszWMDMWebmaster: String = "WMDM/Webmaster"

const val g_wszWMDMSourceURL: String = "WMDM/SourceURL"

const val g_wszWMDMDestinationURL: String = "WMDM/DestinationURL"

const val g_wszWMDMCategory: String = "WMDM/Category"

const val g_wszWMDMTimeBookmark: String = "WMDM/TimeBookmark"

const val g_wszWMDMObjectBookmark: String = "WMDM/ObjectBookmark"

const val g_wszWMDMByteBookmark: String = "WMDM/ByteBookmark"

const val g_wszWMDMDataOffset: String = "WMDM/DataOffset"

const val g_wszWMDMDataLength: String = "WMDM/DataLength"

const val g_wszWMDMDataUnits: String = "WMDM/DataUnits"

const val g_wszWMDMTimeToLive: String = "WMDM/TimeToLive"

const val g_wszWMDMMediaGuid: String = "WMDM/MediaGuid"

const val g_wszWPDPassthroughPropertyValues: String = "WPD/PassthroughPropertyValues"

val EVENT_WMDM_CONTENT_TRANSFER: CValue<GUID> get() = guidOf(0x339c9bf4u, 0xbcfeu, 0x4ed8u, 0x94dfeaf8c26ab61buL)

const val MTP_COMMAND_MAX_PARAMS: UInt = 0x5u

const val MTP_RESPONSE_MAX_PARAMS: UInt = 0x5u

const val MTP_RESPONSE_OK: UShort = 8193u

private fun abiIComponentAuthenticate_3(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?, a3: UInt, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Int, Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2), a3.toInt(), address(a4), address(a5))

private fun abiIComponentAuthenticate_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IComponentAuthenticate(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SACAuth(dwProtocolID: UInt, dwPass: UInt, pbDataIn: CPointer<*>?, dwDataInLen: UInt, ppbDataOut: CPointer<*>?, pdwDataOutLen: CPointer<*>?): Int = checkHresult(abiIComponentAuthenticate_3(ptr, dwProtocolID, dwPass, pbDataIn, dwDataInLen, ppbDataOut, pdwDataOutLen))
    fun SACAuth(dwProtocolID: UInt, dwPass: UInt, pbDataIn: CValuesRef<*>?, dwDataInLen: UInt, ppbDataOut: CValuesRef<*>?, pdwDataOutLen: CValuesRef<*>?): Int = memScoped { SACAuth(dwProtocolID, dwPass, pbDataIn?.getPointer(this), dwDataInLen, ppbDataOut?.getPointer(this), pdwDataOutLen?.getPointer(this)) }
    fun SACGetProtocols(ppdwProtocols: CPointer<*>?, pdwProtocolCount: CPointer<*>?): Int = checkHresult(abiIComponentAuthenticate_4(ptr, ppdwProtocols, pdwProtocolCount))
    fun SACGetProtocols(ppdwProtocols: CValuesRef<*>?, pdwProtocolCount: CValuesRef<*>?): Int = memScoped { SACGetProtocols(ppdwProtocols?.getPointer(this), pdwProtocolCount?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa9889c00u, 0x6d2bu, 0x11d3u, 0x849600c04f79dbc0uL)
    }
}

interface IComponentAuthenticateImpl {
    fun SACAuth(dwProtocolID: UInt, dwPass: UInt, pbDataIn: COpaquePointer?, dwDataInLen: UInt, ppbDataOut: COpaquePointer?, pdwDataOutLen: COpaquePointer?): Int
    fun SACGetProtocols(ppdwProtocols: COpaquePointer?, pdwProtocolCount: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa9889c00u, 0x6d2bu, 0x11d3u, 0x849600c04f79dbc0uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa9889c00u, 0x6d2bu, 0x11d3u, 0x849600c04f79dbc0uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IComponentAuthenticateImpl).SACAuth(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IComponentAuthenticateImpl).SACGetProtocols(a0, a1) } },
            ))
        }
    }
}

private fun abiIMDSPDevice_3(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIMDSPDevice_4(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIMDSPDevice_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMDSPDevice_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMDSPDevice_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMDSPDevice_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMDSPDevice_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMDSPDevice_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMDSPDevice_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMDSPDevice_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiIMDSPDevice_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IMDSPDevice(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetName(pwszName: CPointer<*>?, nMaxChars: UInt): Int = checkHresult(abiIMDSPDevice_3(ptr, pwszName, nMaxChars))
    fun GetName(pwszName: CValuesRef<*>?, nMaxChars: UInt): Int = memScoped { GetName(pwszName?.getPointer(this), nMaxChars) }
    fun GetManufacturer(pwszName: CPointer<*>?, nMaxChars: UInt): Int = checkHresult(abiIMDSPDevice_4(ptr, pwszName, nMaxChars))
    fun GetManufacturer(pwszName: CValuesRef<*>?, nMaxChars: UInt): Int = memScoped { GetManufacturer(pwszName?.getPointer(this), nMaxChars) }
    fun GetVersion(pdwVersion: CPointer<*>?): Int = checkHresult(abiIMDSPDevice_5(ptr, pdwVersion))
    fun GetVersion(pdwVersion: CValuesRef<*>?): Int = memScoped { GetVersion(pdwVersion?.getPointer(this)) }
    fun GetType(pdwType: CPointer<*>?): Int = checkHresult(abiIMDSPDevice_6(ptr, pdwType))
    fun GetType(pdwType: CValuesRef<*>?): Int = memScoped { GetType(pdwType?.getPointer(this)) }
    fun GetSerialNumber(pSerialNumber: CPointer<*>?, abMac: CPointer<*>?): Int = checkHresult(abiIMDSPDevice_7(ptr, pSerialNumber, abMac))
    fun GetSerialNumber(pSerialNumber: CValuesRef<*>?, abMac: CValuesRef<*>?): Int = memScoped { GetSerialNumber(pSerialNumber?.getPointer(this), abMac?.getPointer(this)) }
    fun GetPowerSource(pdwPowerSource: CPointer<*>?, pdwPercentRemaining: CPointer<*>?): Int = checkHresult(abiIMDSPDevice_8(ptr, pdwPowerSource, pdwPercentRemaining))
    fun GetPowerSource(pdwPowerSource: CValuesRef<*>?, pdwPercentRemaining: CValuesRef<*>?): Int = memScoped { GetPowerSource(pdwPowerSource?.getPointer(this), pdwPercentRemaining?.getPointer(this)) }
    fun GetStatus(pdwStatus: CPointer<*>?): Int = checkHresult(abiIMDSPDevice_9(ptr, pdwStatus))
    fun GetStatus(pdwStatus: CValuesRef<*>?): Int = memScoped { GetStatus(pdwStatus?.getPointer(this)) }
    fun GetDeviceIcon(hIcon: CPointer<*>?): Int = checkHresult(abiIMDSPDevice_10(ptr, hIcon))
    fun GetDeviceIcon(hIcon: CValuesRef<*>?): Int = memScoped { GetDeviceIcon(hIcon?.getPointer(this)) }
    fun EnumStorage(ppEnumStorage: CPointer<*>?): Int = checkHresult(abiIMDSPDevice_11(ptr, ppEnumStorage))
    fun EnumStorage(ppEnumStorage: CValuesRef<*>?): Int = memScoped { EnumStorage(ppEnumStorage?.getPointer(this)) }
    fun GetFormatSupport(pFormatEx: CPointer<*>?, pnFormatCount: CPointer<*>?, pppwszMimeType: CPointer<*>?, pnMimeTypeCount: CPointer<*>?): Int = checkHresult(abiIMDSPDevice_12(ptr, pFormatEx, pnFormatCount, pppwszMimeType, pnMimeTypeCount))
    fun GetFormatSupport(pFormatEx: CValuesRef<*>?, pnFormatCount: CValuesRef<*>?, pppwszMimeType: CValuesRef<*>?, pnMimeTypeCount: CValuesRef<*>?): Int = memScoped { GetFormatSupport(pFormatEx?.getPointer(this), pnFormatCount?.getPointer(this), pppwszMimeType?.getPointer(this), pnMimeTypeCount?.getPointer(this)) }
    fun SendOpaqueCommand(pCommand: CPointer<*>?): Int = checkHresult(abiIMDSPDevice_13(ptr, pCommand))
    fun SendOpaqueCommand(pCommand: CValuesRef<*>?): Int = memScoped { SendOpaqueCommand(pCommand?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1dcb3a12u, 0x33edu, 0x11d3u, 0x847000c04f79dbc0uL)
    }
}

interface IMDSPDeviceImpl {
    fun GetName(pwszName: COpaquePointer?, nMaxChars: UInt): Int
    fun GetManufacturer(pwszName: COpaquePointer?, nMaxChars: UInt): Int
    fun GetVersion(pdwVersion: COpaquePointer?): Int
    fun GetType(pdwType: COpaquePointer?): Int
    fun GetSerialNumber(pSerialNumber: COpaquePointer?, abMac: COpaquePointer?): Int
    fun GetPowerSource(pdwPowerSource: COpaquePointer?, pdwPercentRemaining: COpaquePointer?): Int
    fun GetStatus(pdwStatus: COpaquePointer?): Int
    fun GetDeviceIcon(hIcon: COpaquePointer?): Int
    fun EnumStorage(ppEnumStorage: COpaquePointer?): Int
    fun GetFormatSupport(pFormatEx: COpaquePointer?, pnFormatCount: COpaquePointer?, pppwszMimeType: COpaquePointer?, pnMimeTypeCount: COpaquePointer?): Int
    fun SendOpaqueCommand(pCommand: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1dcb3a12u, 0x33edu, 0x11d3u, 0x847000c04f79dbc0uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x1dcb3a12u, 0x33edu, 0x11d3u, 0x847000c04f79dbc0uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IMDSPDeviceImpl).GetName(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IMDSPDeviceImpl).GetManufacturer(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMDSPDeviceImpl).GetVersion(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMDSPDeviceImpl).GetType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IMDSPDeviceImpl).GetSerialNumber(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IMDSPDeviceImpl).GetPowerSource(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMDSPDeviceImpl).GetStatus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMDSPDeviceImpl).GetDeviceIcon(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMDSPDeviceImpl).EnumStorage(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IMDSPDeviceImpl).GetFormatSupport(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMDSPDeviceImpl).SendOpaqueCommand(a0) } },
            ))
        }
    }
}

private fun abiIMDSPDevice2_14(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMDSPDevice2_15(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?, a6: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Int, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), address(a3), address(a4), address(a5), address(a6))

private fun abiIMDSPDevice2_16(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIMDSPDevice2_17(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 17).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

open class IMDSPDevice2(ptr: COpaquePointer) : IMDSPDevice(ptr) {
    fun GetStorage(pszStorageName: CPointer<*>?, ppStorage: CPointer<*>?): Int = checkHresult(abiIMDSPDevice2_14(ptr, pszStorageName, ppStorage))
    fun GetStorage(pszStorageName: CValuesRef<*>?, ppStorage: CValuesRef<*>?): Int = memScoped { GetStorage(pszStorageName?.getPointer(this), ppStorage?.getPointer(this)) }
    fun GetFormatSupport2(dwFlags: UInt, ppAudioFormatEx: CPointer<*>?, pnAudioFormatCount: CPointer<*>?, ppVideoFormatEx: CPointer<*>?, pnVideoFormatCount: CPointer<*>?, ppFileType: CPointer<*>?, pnFileTypeCount: CPointer<*>?): Int = checkHresult(abiIMDSPDevice2_15(ptr, dwFlags, ppAudioFormatEx, pnAudioFormatCount, ppVideoFormatEx, pnVideoFormatCount, ppFileType, pnFileTypeCount))
    fun GetFormatSupport2(dwFlags: UInt, ppAudioFormatEx: CValuesRef<*>?, pnAudioFormatCount: CValuesRef<*>?, ppVideoFormatEx: CValuesRef<*>?, pnVideoFormatCount: CValuesRef<*>?, ppFileType: CValuesRef<*>?, pnFileTypeCount: CValuesRef<*>?): Int = memScoped { GetFormatSupport2(dwFlags, ppAudioFormatEx?.getPointer(this), pnAudioFormatCount?.getPointer(this), ppVideoFormatEx?.getPointer(this), pnVideoFormatCount?.getPointer(this), ppFileType?.getPointer(this), pnFileTypeCount?.getPointer(this)) }
    fun GetSpecifyPropertyPages(ppSpecifyPropPages: CPointer<*>?, pppUnknowns: CPointer<*>?, pcUnks: CPointer<*>?): Int = checkHresult(abiIMDSPDevice2_16(ptr, ppSpecifyPropPages, pppUnknowns, pcUnks))
    fun GetSpecifyPropertyPages(ppSpecifyPropPages: CValuesRef<*>?, pppUnknowns: CValuesRef<*>?, pcUnks: CValuesRef<*>?): Int = memScoped { GetSpecifyPropertyPages(ppSpecifyPropPages?.getPointer(this), pppUnknowns?.getPointer(this), pcUnks?.getPointer(this)) }
    fun GetCanonicalName(pwszPnPName: CPointer<*>?, nMaxChars: UInt): Int = checkHresult(abiIMDSPDevice2_17(ptr, pwszPnPName, nMaxChars))
    fun GetCanonicalName(pwszPnPName: CValuesRef<*>?, nMaxChars: UInt): Int = memScoped { GetCanonicalName(pwszPnPName?.getPointer(this), nMaxChars) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x420d16adu, 0xc97du, 0x4e00u, 0x82aa00e9f4335ddduL)
    }
}

interface IMDSPDevice2Impl : IMDSPDeviceImpl {
    fun GetStorage(pszStorageName: COpaquePointer?, ppStorage: COpaquePointer?): Int
    fun GetFormatSupport2(dwFlags: UInt, ppAudioFormatEx: COpaquePointer?, pnAudioFormatCount: COpaquePointer?, ppVideoFormatEx: COpaquePointer?, pnVideoFormatCount: COpaquePointer?, ppFileType: COpaquePointer?, pnFileTypeCount: COpaquePointer?): Int
    fun GetSpecifyPropertyPages(ppSpecifyPropPages: COpaquePointer?, pppUnknowns: COpaquePointer?, pcUnks: COpaquePointer?): Int
    fun GetCanonicalName(pwszPnPName: COpaquePointer?, nMaxChars: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x420d16adu, 0xc97du, 0x4e00u, 0x82aa00e9f4335ddduL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x420d16adu, 0xc97du, 0x4e00u, 0x82aa00e9f4335ddduL), guidOf(0x1dcb3a12u, 0x33edu, 0x11d3u, 0x847000c04f79dbc0uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IMDSPDevice2Impl).GetName(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IMDSPDevice2Impl).GetManufacturer(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMDSPDevice2Impl).GetVersion(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMDSPDevice2Impl).GetType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IMDSPDevice2Impl).GetSerialNumber(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IMDSPDevice2Impl).GetPowerSource(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMDSPDevice2Impl).GetStatus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMDSPDevice2Impl).GetDeviceIcon(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMDSPDevice2Impl).EnumStorage(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IMDSPDevice2Impl).GetFormatSupport(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMDSPDevice2Impl).SendOpaqueCommand(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IMDSPDevice2Impl).GetStorage(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as IMDSPDevice2Impl).GetFormatSupport2(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IMDSPDevice2Impl).GetSpecifyPropertyPages(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IMDSPDevice2Impl).GetCanonicalName(a0, a1) } },
            ))
        }
    }
}

private fun abiIMDSPDevice3_18(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMDSPDevice3_19(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMDSPDevice3_20(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIMDSPDevice3_21(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Int, Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2.toInt(), address(a3), address(a4))

private fun abiIMDSPDevice3_22(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

open class IMDSPDevice3(ptr: COpaquePointer) : IMDSPDevice2(ptr) {
    fun GetProperty(pwszPropName: CPointer<*>?, pValue: CPointer<*>?): Int = checkHresult(abiIMDSPDevice3_18(ptr, pwszPropName, pValue))
    fun GetProperty(pwszPropName: CValuesRef<*>?, pValue: CValuesRef<*>?): Int = memScoped { GetProperty(pwszPropName?.getPointer(this), pValue?.getPointer(this)) }
    fun SetProperty(pwszPropName: CPointer<*>?, pValue: CPointer<*>?): Int = checkHresult(abiIMDSPDevice3_19(ptr, pwszPropName, pValue))
    fun SetProperty(pwszPropName: CValuesRef<*>?, pValue: CValuesRef<*>?): Int = memScoped { SetProperty(pwszPropName?.getPointer(this), pValue?.getPointer(this)) }
    fun GetFormatCapability(format: Int, pFormatSupport: CPointer<*>?): Int = checkHresult(abiIMDSPDevice3_20(ptr, format, pFormatSupport))
    fun GetFormatCapability(format: Int, pFormatSupport: CValuesRef<*>?): Int = memScoped { GetFormatCapability(format, pFormatSupport?.getPointer(this)) }
    fun DeviceIoControl(dwIoControlCode: UInt, lpInBuffer: CPointer<*>?, nInBufferSize: UInt, lpOutBuffer: CPointer<*>?, pnOutBufferSize: CPointer<*>?): Int = checkHresult(abiIMDSPDevice3_21(ptr, dwIoControlCode, lpInBuffer, nInBufferSize, lpOutBuffer, pnOutBufferSize))
    fun DeviceIoControl(dwIoControlCode: UInt, lpInBuffer: CValuesRef<*>?, nInBufferSize: UInt, lpOutBuffer: CValuesRef<*>?, pnOutBufferSize: CValuesRef<*>?): Int = memScoped { DeviceIoControl(dwIoControlCode, lpInBuffer?.getPointer(this), nInBufferSize, lpOutBuffer?.getPointer(this), pnOutBufferSize?.getPointer(this)) }
    fun FindStorage(findScope: Int, pwszUniqueID: CPointer<*>?, ppStorage: CPointer<*>?): Int = checkHresult(abiIMDSPDevice3_22(ptr, findScope, pwszUniqueID, ppStorage))
    fun FindStorage(findScope: Int, pwszUniqueID: CValuesRef<*>?, ppStorage: CValuesRef<*>?): Int = memScoped { FindStorage(findScope, pwszUniqueID?.getPointer(this), ppStorage?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1a839845u, 0xfc55u, 0x487cu, 0x976fee38ac0e8c4euL)
    }
}

interface IMDSPDevice3Impl : IMDSPDevice2Impl {
    fun GetProperty(pwszPropName: COpaquePointer?, pValue: COpaquePointer?): Int
    fun SetProperty(pwszPropName: COpaquePointer?, pValue: COpaquePointer?): Int
    fun GetFormatCapability(format: Int, pFormatSupport: COpaquePointer?): Int
    fun DeviceIoControl(dwIoControlCode: UInt, lpInBuffer: COpaquePointer?, nInBufferSize: UInt, lpOutBuffer: COpaquePointer?, pnOutBufferSize: COpaquePointer?): Int
    fun FindStorage(findScope: Int, pwszUniqueID: COpaquePointer?, ppStorage: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1a839845u, 0xfc55u, 0x487cu, 0x976fee38ac0e8c4euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x1a839845u, 0xfc55u, 0x487cu, 0x976fee38ac0e8c4euL), guidOf(0x420d16adu, 0xc97du, 0x4e00u, 0x82aa00e9f4335ddduL), guidOf(0x1dcb3a12u, 0x33edu, 0x11d3u, 0x847000c04f79dbc0uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IMDSPDevice3Impl).GetName(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IMDSPDevice3Impl).GetManufacturer(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMDSPDevice3Impl).GetVersion(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMDSPDevice3Impl).GetType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IMDSPDevice3Impl).GetSerialNumber(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IMDSPDevice3Impl).GetPowerSource(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMDSPDevice3Impl).GetStatus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMDSPDevice3Impl).GetDeviceIcon(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMDSPDevice3Impl).EnumStorage(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IMDSPDevice3Impl).GetFormatSupport(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMDSPDevice3Impl).SendOpaqueCommand(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IMDSPDevice3Impl).GetStorage(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as IMDSPDevice3Impl).GetFormatSupport2(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IMDSPDevice3Impl).GetSpecifyPropertyPages(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IMDSPDevice3Impl).GetCanonicalName(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IMDSPDevice3Impl).GetProperty(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IMDSPDevice3Impl).SetProperty(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IMDSPDevice3Impl).GetFormatCapability(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IMDSPDevice3Impl).DeviceIoControl(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IMDSPDevice3Impl).FindStorage(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIMDSPDeviceControl_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMDSPDeviceControl_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMDSPDeviceControl_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIMDSPDeviceControl_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMDSPDeviceControl_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIMDSPDeviceControl_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIMDSPDeviceControl_9(self: COpaquePointer?): Int = method(self, 9).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIMDSPDeviceControl_10(self: COpaquePointer?, a0: UInt, a1: Int): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1)

open class IMDSPDeviceControl(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetDCStatus(pdwStatus: CPointer<*>?): Int = checkHresult(abiIMDSPDeviceControl_3(ptr, pdwStatus))
    fun GetDCStatus(pdwStatus: CValuesRef<*>?): Int = memScoped { GetDCStatus(pdwStatus?.getPointer(this)) }
    fun GetCapabilities(pdwCapabilitiesMask: CPointer<*>?): Int = checkHresult(abiIMDSPDeviceControl_4(ptr, pdwCapabilitiesMask))
    fun GetCapabilities(pdwCapabilitiesMask: CValuesRef<*>?): Int = memScoped { GetCapabilities(pdwCapabilitiesMask?.getPointer(this)) }
    fun Play(): Int = checkHresult(abiIMDSPDeviceControl_5(ptr))
    fun Record(pFormat: CPointer<*>?): Int = checkHresult(abiIMDSPDeviceControl_6(ptr, pFormat))
    fun Record(pFormat: CValuesRef<*>?): Int = memScoped { Record(pFormat?.getPointer(this)) }
    fun Pause(): Int = checkHresult(abiIMDSPDeviceControl_7(ptr))
    fun Resume(): Int = checkHresult(abiIMDSPDeviceControl_8(ptr))
    fun Stop(): Int = checkHresult(abiIMDSPDeviceControl_9(ptr))
    fun Seek(fuMode: UInt, nOffset: Int): Int = checkHresult(abiIMDSPDeviceControl_10(ptr, fuMode, nOffset))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1dcb3a14u, 0x33edu, 0x11d3u, 0x847000c04f79dbc0uL)
    }
}

interface IMDSPDeviceControlImpl {
    fun GetDCStatus(pdwStatus: COpaquePointer?): Int
    fun GetCapabilities(pdwCapabilitiesMask: COpaquePointer?): Int
    fun Play(): Int
    fun Record(pFormat: COpaquePointer?): Int
    fun Pause(): Int
    fun Resume(): Int
    fun Stop(): Int
    fun Seek(fuMode: UInt, nOffset: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1dcb3a14u, 0x33edu, 0x11d3u, 0x847000c04f79dbc0uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x1dcb3a14u, 0x33edu, 0x11d3u, 0x847000c04f79dbc0uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMDSPDeviceControlImpl).GetDCStatus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMDSPDeviceControlImpl).GetCapabilities(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IMDSPDeviceControlImpl).Play() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMDSPDeviceControlImpl).Record(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IMDSPDeviceControlImpl).Pause() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IMDSPDeviceControlImpl).Resume() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IMDSPDeviceControlImpl).Stop() } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: Int -> implemented(self) { (it as IMDSPDeviceControlImpl).Seek(a0, a1) } },
            ))
        }
    }
}

private fun abiIMDSPDirectTransfer_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?, a6: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3), address(a4), address(a5), address(a6))

open class IMDSPDirectTransfer(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun TransferToDevice(pwszSourceFilePath: CPointer<*>?, pSourceOperation: CPointer<*>?, fuFlags: UInt, pwszDestinationName: CPointer<*>?, pSourceMetaData: CPointer<*>?, pTransferProgress: CPointer<*>?, ppNewObject: CPointer<*>?): Int = checkHresult(abiIMDSPDirectTransfer_3(ptr, pwszSourceFilePath, pSourceOperation, fuFlags, pwszDestinationName, pSourceMetaData, pTransferProgress, ppNewObject))
    fun TransferToDevice(pwszSourceFilePath: CValuesRef<*>?, pSourceOperation: CValuesRef<*>?, fuFlags: UInt, pwszDestinationName: CValuesRef<*>?, pSourceMetaData: CValuesRef<*>?, pTransferProgress: CValuesRef<*>?, ppNewObject: CValuesRef<*>?): Int = memScoped { TransferToDevice(pwszSourceFilePath?.getPointer(this), pSourceOperation?.getPointer(this), fuFlags, pwszDestinationName?.getPointer(this), pSourceMetaData?.getPointer(this), pTransferProgress?.getPointer(this), ppNewObject?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc2fe57a8u, 0x9304u, 0x478cu, 0x9ee447e397b912d7uL)
    }
}

interface IMDSPDirectTransferImpl {
    fun TransferToDevice(pwszSourceFilePath: COpaquePointer?, pSourceOperation: COpaquePointer?, fuFlags: UInt, pwszDestinationName: COpaquePointer?, pSourceMetaData: COpaquePointer?, pTransferProgress: COpaquePointer?, ppNewObject: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc2fe57a8u, 0x9304u, 0x478cu, 0x9ee447e397b912d7uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc2fe57a8u, 0x9304u, 0x478cu, 0x9ee447e397b912d7uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as IMDSPDirectTransferImpl).TransferToDevice(a0, a1, a2, a3, a4, a5, a6) } },
            ))
        }
    }
}

private fun abiIMDSPEnumDevice_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIMDSPEnumDevice_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIMDSPEnumDevice_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIMDSPEnumDevice_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IMDSPEnumDevice(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Next(celt: UInt, ppDevice: CPointer<*>?, pceltFetched: CPointer<*>?): Int = checkHresult(abiIMDSPEnumDevice_3(ptr, celt, ppDevice, pceltFetched))
    fun Next(celt: UInt, ppDevice: CValuesRef<*>?, pceltFetched: CValuesRef<*>?): Int = memScoped { Next(celt, ppDevice?.getPointer(this), pceltFetched?.getPointer(this)) }
    fun Skip(celt: UInt, pceltFetched: CPointer<*>?): Int = checkHresult(abiIMDSPEnumDevice_4(ptr, celt, pceltFetched))
    fun Skip(celt: UInt, pceltFetched: CValuesRef<*>?): Int = memScoped { Skip(celt, pceltFetched?.getPointer(this)) }
    fun Reset(): Int = checkHresult(abiIMDSPEnumDevice_5(ptr))
    fun Clone(ppEnumDevice: CPointer<*>?): Int = checkHresult(abiIMDSPEnumDevice_6(ptr, ppEnumDevice))
    fun Clone(ppEnumDevice: CValuesRef<*>?): Int = memScoped { Clone(ppEnumDevice?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1dcb3a11u, 0x33edu, 0x11d3u, 0x847000c04f79dbc0uL)
    }
}

interface IMDSPEnumDeviceImpl {
    fun Next(celt: UInt, ppDevice: COpaquePointer?, pceltFetched: COpaquePointer?): Int
    fun Skip(celt: UInt, pceltFetched: COpaquePointer?): Int
    fun Reset(): Int
    fun Clone(ppEnumDevice: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1dcb3a11u, 0x33edu, 0x11d3u, 0x847000c04f79dbc0uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x1dcb3a11u, 0x33edu, 0x11d3u, 0x847000c04f79dbc0uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IMDSPEnumDeviceImpl).Next(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IMDSPEnumDeviceImpl).Skip(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IMDSPEnumDeviceImpl).Reset() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMDSPEnumDeviceImpl).Clone(a0) } },
            ))
        }
    }
}

private fun abiIMDSPEnumStorage_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIMDSPEnumStorage_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIMDSPEnumStorage_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIMDSPEnumStorage_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IMDSPEnumStorage(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Next(celt: UInt, ppStorage: CPointer<*>?, pceltFetched: CPointer<*>?): Int = checkHresult(abiIMDSPEnumStorage_3(ptr, celt, ppStorage, pceltFetched))
    fun Next(celt: UInt, ppStorage: CValuesRef<*>?, pceltFetched: CValuesRef<*>?): Int = memScoped { Next(celt, ppStorage?.getPointer(this), pceltFetched?.getPointer(this)) }
    fun Skip(celt: UInt, pceltFetched: CPointer<*>?): Int = checkHresult(abiIMDSPEnumStorage_4(ptr, celt, pceltFetched))
    fun Skip(celt: UInt, pceltFetched: CValuesRef<*>?): Int = memScoped { Skip(celt, pceltFetched?.getPointer(this)) }
    fun Reset(): Int = checkHresult(abiIMDSPEnumStorage_5(ptr))
    fun Clone(ppEnumStorage: CPointer<*>?): Int = checkHresult(abiIMDSPEnumStorage_6(ptr, ppEnumStorage))
    fun Clone(ppEnumStorage: CValuesRef<*>?): Int = memScoped { Clone(ppEnumStorage?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1dcb3a15u, 0x33edu, 0x11d3u, 0x847000c04f79dbc0uL)
    }
}

interface IMDSPEnumStorageImpl {
    fun Next(celt: UInt, ppStorage: COpaquePointer?, pceltFetched: COpaquePointer?): Int
    fun Skip(celt: UInt, pceltFetched: COpaquePointer?): Int
    fun Reset(): Int
    fun Clone(ppEnumStorage: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1dcb3a15u, 0x33edu, 0x11d3u, 0x847000c04f79dbc0uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x1dcb3a15u, 0x33edu, 0x11d3u, 0x847000c04f79dbc0uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IMDSPEnumStorageImpl).Next(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IMDSPEnumStorageImpl).Skip(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IMDSPEnumStorageImpl).Reset() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMDSPEnumStorageImpl).Clone(a0) } },
            ))
        }
    }
}

private fun abiIMDSPObject_3(self: COpaquePointer?, a0: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIMDSPObject_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIMDSPObject_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIMDSPObject_6(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIMDSPObject_7(self: COpaquePointer?, a0: UInt, a1: UInt): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1.toInt())

private fun abiIMDSPObject_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMDSPObject_9(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIMDSPObject_10(self: COpaquePointer?): Int = method(self, 10).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IMDSPObject(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Open(fuMode: UInt): Int = checkHresult(abiIMDSPObject_3(ptr, fuMode))
    fun Read(pData: CPointer<*>?, pdwSize: CPointer<*>?, abMac: CPointer<*>?): Int = checkHresult(abiIMDSPObject_4(ptr, pData, pdwSize, abMac))
    fun Read(pData: CValuesRef<*>?, pdwSize: CValuesRef<*>?, abMac: CValuesRef<*>?): Int = memScoped { Read(pData?.getPointer(this), pdwSize?.getPointer(this), abMac?.getPointer(this)) }
    fun Write(pData: CPointer<*>?, pdwSize: CPointer<*>?, abMac: CPointer<*>?): Int = checkHresult(abiIMDSPObject_5(ptr, pData, pdwSize, abMac))
    fun Write(pData: CValuesRef<*>?, pdwSize: CValuesRef<*>?, abMac: CValuesRef<*>?): Int = memScoped { Write(pData?.getPointer(this), pdwSize?.getPointer(this), abMac?.getPointer(this)) }
    fun Delete(fuMode: UInt, pProgress: CPointer<*>?): Int = checkHresult(abiIMDSPObject_6(ptr, fuMode, pProgress))
    fun Delete(fuMode: UInt, pProgress: CValuesRef<*>?): Int = memScoped { Delete(fuMode, pProgress?.getPointer(this)) }
    fun Seek(fuFlags: UInt, dwOffset: UInt): Int = checkHresult(abiIMDSPObject_7(ptr, fuFlags, dwOffset))
    fun Rename(pwszNewName: CPointer<*>?, pProgress: CPointer<*>?): Int = checkHresult(abiIMDSPObject_8(ptr, pwszNewName, pProgress))
    fun Rename(pwszNewName: CValuesRef<*>?, pProgress: CValuesRef<*>?): Int = memScoped { Rename(pwszNewName?.getPointer(this), pProgress?.getPointer(this)) }
    fun Move(fuMode: UInt, pProgress: CPointer<*>?, pTarget: CPointer<*>?): Int = checkHresult(abiIMDSPObject_9(ptr, fuMode, pProgress, pTarget))
    fun Move(fuMode: UInt, pProgress: CValuesRef<*>?, pTarget: CValuesRef<*>?): Int = memScoped { Move(fuMode, pProgress?.getPointer(this), pTarget?.getPointer(this)) }
    fun Close(): Int = checkHresult(abiIMDSPObject_10(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1dcb3a18u, 0x33edu, 0x11d3u, 0x847000c04f79dbc0uL)
    }
}

interface IMDSPObjectImpl {
    fun Open(fuMode: UInt): Int
    fun Read(pData: COpaquePointer?, pdwSize: COpaquePointer?, abMac: COpaquePointer?): Int
    fun Write(pData: COpaquePointer?, pdwSize: COpaquePointer?, abMac: COpaquePointer?): Int
    fun Delete(fuMode: UInt, pProgress: COpaquePointer?): Int
    fun Seek(fuFlags: UInt, dwOffset: UInt): Int
    fun Rename(pwszNewName: COpaquePointer?, pProgress: COpaquePointer?): Int
    fun Move(fuMode: UInt, pProgress: COpaquePointer?, pTarget: COpaquePointer?): Int
    fun Close(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1dcb3a18u, 0x33edu, 0x11d3u, 0x847000c04f79dbc0uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x1dcb3a18u, 0x33edu, 0x11d3u, 0x847000c04f79dbc0uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IMDSPObjectImpl).Open(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IMDSPObjectImpl).Read(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IMDSPObjectImpl).Write(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IMDSPObjectImpl).Delete(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt -> implemented(self) { (it as IMDSPObjectImpl).Seek(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IMDSPObjectImpl).Rename(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IMDSPObjectImpl).Move(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IMDSPObjectImpl).Close() } },
            ))
        }
    }
}

private fun abiIMDSPObject2_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMDSPObject2_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IMDSPObject2(ptr: COpaquePointer) : IMDSPObject(ptr) {
    fun ReadOnClearChannel(pData: CPointer<*>?, pdwSize: CPointer<*>?): Int = checkHresult(abiIMDSPObject2_11(ptr, pData, pdwSize))
    fun ReadOnClearChannel(pData: CValuesRef<*>?, pdwSize: CValuesRef<*>?): Int = memScoped { ReadOnClearChannel(pData?.getPointer(this), pdwSize?.getPointer(this)) }
    fun WriteOnClearChannel(pData: CPointer<*>?, pdwSize: CPointer<*>?): Int = checkHresult(abiIMDSPObject2_12(ptr, pData, pdwSize))
    fun WriteOnClearChannel(pData: CValuesRef<*>?, pdwSize: CValuesRef<*>?): Int = memScoped { WriteOnClearChannel(pData?.getPointer(this), pdwSize?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3f34cd3eu, 0x5907u, 0x4341u, 0x9af997f4187c3aa5uL)
    }
}

interface IMDSPObject2Impl : IMDSPObjectImpl {
    fun ReadOnClearChannel(pData: COpaquePointer?, pdwSize: COpaquePointer?): Int
    fun WriteOnClearChannel(pData: COpaquePointer?, pdwSize: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3f34cd3eu, 0x5907u, 0x4341u, 0x9af997f4187c3aa5uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3f34cd3eu, 0x5907u, 0x4341u, 0x9af997f4187c3aa5uL), guidOf(0x1dcb3a18u, 0x33edu, 0x11d3u, 0x847000c04f79dbc0uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IMDSPObject2Impl).Open(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IMDSPObject2Impl).Read(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IMDSPObject2Impl).Write(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IMDSPObject2Impl).Delete(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt -> implemented(self) { (it as IMDSPObject2Impl).Seek(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IMDSPObject2Impl).Rename(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IMDSPObject2Impl).Move(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IMDSPObject2Impl).Close() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IMDSPObject2Impl).ReadOnClearChannel(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IMDSPObject2Impl).WriteOnClearChannel(a0, a1) } },
            ))
        }
    }
}

private fun abiIMDSPObjectInfo_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMDSPObjectInfo_4(self: COpaquePointer?, a0: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIMDSPObjectInfo_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMDSPObjectInfo_6(self: COpaquePointer?, a0: UInt): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIMDSPObjectInfo_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMDSPObjectInfo_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMDSPObjectInfo_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IMDSPObjectInfo(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetPlayLength(pdwLength: CPointer<*>?): Int = checkHresult(abiIMDSPObjectInfo_3(ptr, pdwLength))
    fun GetPlayLength(pdwLength: CValuesRef<*>?): Int = memScoped { GetPlayLength(pdwLength?.getPointer(this)) }
    fun SetPlayLength(dwLength: UInt): Int = checkHresult(abiIMDSPObjectInfo_4(ptr, dwLength))
    fun GetPlayOffset(pdwOffset: CPointer<*>?): Int = checkHresult(abiIMDSPObjectInfo_5(ptr, pdwOffset))
    fun GetPlayOffset(pdwOffset: CValuesRef<*>?): Int = memScoped { GetPlayOffset(pdwOffset?.getPointer(this)) }
    fun SetPlayOffset(dwOffset: UInt): Int = checkHresult(abiIMDSPObjectInfo_6(ptr, dwOffset))
    fun GetTotalLength(pdwLength: CPointer<*>?): Int = checkHresult(abiIMDSPObjectInfo_7(ptr, pdwLength))
    fun GetTotalLength(pdwLength: CValuesRef<*>?): Int = memScoped { GetTotalLength(pdwLength?.getPointer(this)) }
    fun GetLastPlayPosition(pdwLastPos: CPointer<*>?): Int = checkHresult(abiIMDSPObjectInfo_8(ptr, pdwLastPos))
    fun GetLastPlayPosition(pdwLastPos: CValuesRef<*>?): Int = memScoped { GetLastPlayPosition(pdwLastPos?.getPointer(this)) }
    fun GetLongestPlayPosition(pdwLongestPos: CPointer<*>?): Int = checkHresult(abiIMDSPObjectInfo_9(ptr, pdwLongestPos))
    fun GetLongestPlayPosition(pdwLongestPos: CValuesRef<*>?): Int = memScoped { GetLongestPlayPosition(pdwLongestPos?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1dcb3a19u, 0x33edu, 0x11d3u, 0x847000c04f79dbc0uL)
    }
}

interface IMDSPObjectInfoImpl {
    fun GetPlayLength(pdwLength: COpaquePointer?): Int
    fun SetPlayLength(dwLength: UInt): Int
    fun GetPlayOffset(pdwOffset: COpaquePointer?): Int
    fun SetPlayOffset(dwOffset: UInt): Int
    fun GetTotalLength(pdwLength: COpaquePointer?): Int
    fun GetLastPlayPosition(pdwLastPos: COpaquePointer?): Int
    fun GetLongestPlayPosition(pdwLongestPos: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1dcb3a19u, 0x33edu, 0x11d3u, 0x847000c04f79dbc0uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x1dcb3a19u, 0x33edu, 0x11d3u, 0x847000c04f79dbc0uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMDSPObjectInfoImpl).GetPlayLength(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IMDSPObjectInfoImpl).SetPlayLength(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMDSPObjectInfoImpl).GetPlayOffset(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IMDSPObjectInfoImpl).SetPlayOffset(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMDSPObjectInfoImpl).GetTotalLength(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMDSPObjectInfoImpl).GetLastPlayPosition(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMDSPObjectInfoImpl).GetLongestPlayPosition(a0) } },
            ))
        }
    }
}

private fun abiIMDSPRevoked_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IMDSPRevoked(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetRevocationURL(ppwszRevocationURL: CPointer<*>?, pdwBufferLen: CPointer<*>?): Int = checkHresult(abiIMDSPRevoked_3(ptr, ppwszRevocationURL, pdwBufferLen))
    fun GetRevocationURL(ppwszRevocationURL: CValuesRef<*>?, pdwBufferLen: CValuesRef<*>?): Int = memScoped { GetRevocationURL(ppwszRevocationURL?.getPointer(this), pdwBufferLen?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa4e8f2d4u, 0x3f31u, 0x464du, 0xb53d4fc335998184uL)
    }
}

interface IMDSPRevokedImpl {
    fun GetRevocationURL(ppwszRevocationURL: COpaquePointer?, pdwBufferLen: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa4e8f2d4u, 0x3f31u, 0x464du, 0xb53d4fc335998184uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa4e8f2d4u, 0x3f31u, 0x464du, 0xb53d4fc335998184uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IMDSPRevokedImpl).GetRevocationURL(a0, a1) } },
            ))
        }
    }
}

private fun abiIMDSPStorage_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIMDSPStorage_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMDSPStorage_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMDSPStorage_6(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIMDSPStorage_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMDSPStorage_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMDSPStorage_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIMDSPStorage_10(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), address(a3))

private fun abiIMDSPStorage_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMDSPStorage_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IMDSPStorage(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetAttributes(dwAttributes: UInt, pFormat: CPointer<*>?): Int = checkHresult(abiIMDSPStorage_3(ptr, dwAttributes, pFormat))
    fun SetAttributes(dwAttributes: UInt, pFormat: CValuesRef<*>?): Int = memScoped { SetAttributes(dwAttributes, pFormat?.getPointer(this)) }
    fun GetStorageGlobals(ppStorageGlobals: CPointer<*>?): Int = checkHresult(abiIMDSPStorage_4(ptr, ppStorageGlobals))
    fun GetStorageGlobals(ppStorageGlobals: CValuesRef<*>?): Int = memScoped { GetStorageGlobals(ppStorageGlobals?.getPointer(this)) }
    fun GetAttributes(pdwAttributes: CPointer<*>?, pFormat: CPointer<*>?): Int = checkHresult(abiIMDSPStorage_5(ptr, pdwAttributes, pFormat))
    fun GetAttributes(pdwAttributes: CValuesRef<*>?, pFormat: CValuesRef<*>?): Int = memScoped { GetAttributes(pdwAttributes?.getPointer(this), pFormat?.getPointer(this)) }
    fun GetName(pwszName: CPointer<*>?, nMaxChars: UInt): Int = checkHresult(abiIMDSPStorage_6(ptr, pwszName, nMaxChars))
    fun GetName(pwszName: CValuesRef<*>?, nMaxChars: UInt): Int = memScoped { GetName(pwszName?.getPointer(this), nMaxChars) }
    fun GetDate(pDateTimeUTC: CPointer<*>?): Int = checkHresult(abiIMDSPStorage_7(ptr, pDateTimeUTC))
    fun GetDate(pDateTimeUTC: CValuesRef<*>?): Int = memScoped { GetDate(pDateTimeUTC?.getPointer(this)) }
    fun GetSize(pdwSizeLow: CPointer<*>?, pdwSizeHigh: CPointer<*>?): Int = checkHresult(abiIMDSPStorage_8(ptr, pdwSizeLow, pdwSizeHigh))
    fun GetSize(pdwSizeLow: CValuesRef<*>?, pdwSizeHigh: CValuesRef<*>?): Int = memScoped { GetSize(pdwSizeLow?.getPointer(this), pdwSizeHigh?.getPointer(this)) }
    fun GetRights(ppRights: CPointer<*>?, pnRightsCount: CPointer<*>?, abMac: CPointer<*>?): Int = checkHresult(abiIMDSPStorage_9(ptr, ppRights, pnRightsCount, abMac))
    fun GetRights(ppRights: CValuesRef<*>?, pnRightsCount: CValuesRef<*>?, abMac: CValuesRef<*>?): Int = memScoped { GetRights(ppRights?.getPointer(this), pnRightsCount?.getPointer(this), abMac?.getPointer(this)) }
    fun CreateStorage(dwAttributes: UInt, pFormat: CPointer<*>?, pwszName: CPointer<*>?, ppNewStorage: CPointer<*>?): Int = checkHresult(abiIMDSPStorage_10(ptr, dwAttributes, pFormat, pwszName, ppNewStorage))
    fun CreateStorage(dwAttributes: UInt, pFormat: CValuesRef<*>?, pwszName: CValuesRef<*>?, ppNewStorage: CValuesRef<*>?): Int = memScoped { CreateStorage(dwAttributes, pFormat?.getPointer(this), pwszName?.getPointer(this), ppNewStorage?.getPointer(this)) }
    fun EnumStorage(ppEnumStorage: CPointer<*>?): Int = checkHresult(abiIMDSPStorage_11(ptr, ppEnumStorage))
    fun EnumStorage(ppEnumStorage: CValuesRef<*>?): Int = memScoped { EnumStorage(ppEnumStorage?.getPointer(this)) }
    fun SendOpaqueCommand(pCommand: CPointer<*>?): Int = checkHresult(abiIMDSPStorage_12(ptr, pCommand))
    fun SendOpaqueCommand(pCommand: CValuesRef<*>?): Int = memScoped { SendOpaqueCommand(pCommand?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1dcb3a16u, 0x33edu, 0x11d3u, 0x847000c04f79dbc0uL)
    }
}

interface IMDSPStorageImpl {
    fun SetAttributes(dwAttributes: UInt, pFormat: COpaquePointer?): Int
    fun GetStorageGlobals(ppStorageGlobals: COpaquePointer?): Int
    fun GetAttributes(pdwAttributes: COpaquePointer?, pFormat: COpaquePointer?): Int
    fun GetName(pwszName: COpaquePointer?, nMaxChars: UInt): Int
    fun GetDate(pDateTimeUTC: COpaquePointer?): Int
    fun GetSize(pdwSizeLow: COpaquePointer?, pdwSizeHigh: COpaquePointer?): Int
    fun GetRights(ppRights: COpaquePointer?, pnRightsCount: COpaquePointer?, abMac: COpaquePointer?): Int
    fun CreateStorage(dwAttributes: UInt, pFormat: COpaquePointer?, pwszName: COpaquePointer?, ppNewStorage: COpaquePointer?): Int
    fun EnumStorage(ppEnumStorage: COpaquePointer?): Int
    fun SendOpaqueCommand(pCommand: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1dcb3a16u, 0x33edu, 0x11d3u, 0x847000c04f79dbc0uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x1dcb3a16u, 0x33edu, 0x11d3u, 0x847000c04f79dbc0uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IMDSPStorageImpl).SetAttributes(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMDSPStorageImpl).GetStorageGlobals(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IMDSPStorageImpl).GetAttributes(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IMDSPStorageImpl).GetName(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMDSPStorageImpl).GetDate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IMDSPStorageImpl).GetSize(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IMDSPStorageImpl).GetRights(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IMDSPStorageImpl).CreateStorage(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMDSPStorageImpl).EnumStorage(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMDSPStorageImpl).SendOpaqueCommand(a0) } },
            ))
        }
    }
}

private fun abiIMDSPStorage2_13(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMDSPStorage2_14(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: ULong, a6: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Int, Int, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2), address(a3), address(a4), a5.toLong(), address(a6))

private fun abiIMDSPStorage2_15(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2), address(a3))

private fun abiIMDSPStorage2_16(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

open class IMDSPStorage2(ptr: COpaquePointer) : IMDSPStorage(ptr) {
    fun GetStorage(pszStorageName: CPointer<*>?, ppStorage: CPointer<*>?): Int = checkHresult(abiIMDSPStorage2_13(ptr, pszStorageName, ppStorage))
    fun GetStorage(pszStorageName: CValuesRef<*>?, ppStorage: CValuesRef<*>?): Int = memScoped { GetStorage(pszStorageName?.getPointer(this), ppStorage?.getPointer(this)) }
    fun CreateStorage2(dwAttributes: UInt, dwAttributesEx: UInt, pAudioFormat: CPointer<*>?, pVideoFormat: CPointer<*>?, pwszName: CPointer<*>?, qwFileSize: ULong, ppNewStorage: CPointer<*>?): Int = checkHresult(abiIMDSPStorage2_14(ptr, dwAttributes, dwAttributesEx, pAudioFormat, pVideoFormat, pwszName, qwFileSize, ppNewStorage))
    fun CreateStorage2(dwAttributes: UInt, dwAttributesEx: UInt, pAudioFormat: CValuesRef<*>?, pVideoFormat: CValuesRef<*>?, pwszName: CValuesRef<*>?, qwFileSize: ULong, ppNewStorage: CValuesRef<*>?): Int = memScoped { CreateStorage2(dwAttributes, dwAttributesEx, pAudioFormat?.getPointer(this), pVideoFormat?.getPointer(this), pwszName?.getPointer(this), qwFileSize, ppNewStorage?.getPointer(this)) }
    fun SetAttributes2(dwAttributes: UInt, dwAttributesEx: UInt, pAudioFormat: CPointer<*>?, pVideoFormat: CPointer<*>?): Int = checkHresult(abiIMDSPStorage2_15(ptr, dwAttributes, dwAttributesEx, pAudioFormat, pVideoFormat))
    fun SetAttributes2(dwAttributes: UInt, dwAttributesEx: UInt, pAudioFormat: CValuesRef<*>?, pVideoFormat: CValuesRef<*>?): Int = memScoped { SetAttributes2(dwAttributes, dwAttributesEx, pAudioFormat?.getPointer(this), pVideoFormat?.getPointer(this)) }
    fun GetAttributes2(pdwAttributes: CPointer<*>?, pdwAttributesEx: CPointer<*>?, pAudioFormat: CPointer<*>?, pVideoFormat: CPointer<*>?): Int = checkHresult(abiIMDSPStorage2_16(ptr, pdwAttributes, pdwAttributesEx, pAudioFormat, pVideoFormat))
    fun GetAttributes2(pdwAttributes: CValuesRef<*>?, pdwAttributesEx: CValuesRef<*>?, pAudioFormat: CValuesRef<*>?, pVideoFormat: CValuesRef<*>?): Int = memScoped { GetAttributes2(pdwAttributes?.getPointer(this), pdwAttributesEx?.getPointer(this), pAudioFormat?.getPointer(this), pVideoFormat?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa5e07a5u, 0x6454u, 0x4451u, 0x9c361c6ae7e2b1d6uL)
    }
}

interface IMDSPStorage2Impl : IMDSPStorageImpl {
    fun GetStorage(pszStorageName: COpaquePointer?, ppStorage: COpaquePointer?): Int
    fun CreateStorage2(dwAttributes: UInt, dwAttributesEx: UInt, pAudioFormat: COpaquePointer?, pVideoFormat: COpaquePointer?, pwszName: COpaquePointer?, qwFileSize: ULong, ppNewStorage: COpaquePointer?): Int
    fun SetAttributes2(dwAttributes: UInt, dwAttributesEx: UInt, pAudioFormat: COpaquePointer?, pVideoFormat: COpaquePointer?): Int
    fun GetAttributes2(pdwAttributes: COpaquePointer?, pdwAttributesEx: COpaquePointer?, pAudioFormat: COpaquePointer?, pVideoFormat: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa5e07a5u, 0x6454u, 0x4451u, 0x9c361c6ae7e2b1d6uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa5e07a5u, 0x6454u, 0x4451u, 0x9c361c6ae7e2b1d6uL), guidOf(0x1dcb3a16u, 0x33edu, 0x11d3u, 0x847000c04f79dbc0uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IMDSPStorage2Impl).SetAttributes(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMDSPStorage2Impl).GetStorageGlobals(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IMDSPStorage2Impl).GetAttributes(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IMDSPStorage2Impl).GetName(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMDSPStorage2Impl).GetDate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IMDSPStorage2Impl).GetSize(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IMDSPStorage2Impl).GetRights(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IMDSPStorage2Impl).CreateStorage(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMDSPStorage2Impl).EnumStorage(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMDSPStorage2Impl).SendOpaqueCommand(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IMDSPStorage2Impl).GetStorage(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: ULong, a6: COpaquePointer? -> implemented(self) { (it as IMDSPStorage2Impl).CreateStorage2(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IMDSPStorage2Impl).SetAttributes2(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IMDSPStorage2Impl).GetAttributes2(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIMDSPStorage3_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMDSPStorage3_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IMDSPStorage3(ptr: COpaquePointer) : IMDSPStorage2(ptr) {
    fun GetMetadata(pMetadata: CPointer<*>?): Int = checkHresult(abiIMDSPStorage3_17(ptr, pMetadata))
    fun GetMetadata(pMetadata: CValuesRef<*>?): Int = memScoped { GetMetadata(pMetadata?.getPointer(this)) }
    fun SetMetadata(pMetadata: CPointer<*>?): Int = checkHresult(abiIMDSPStorage3_18(ptr, pMetadata))
    fun SetMetadata(pMetadata: CValuesRef<*>?): Int = memScoped { SetMetadata(pMetadata?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6c669867u, 0x97edu, 0x4a67u, 0x97061c5529d2a414uL)
    }
}

interface IMDSPStorage3Impl : IMDSPStorage2Impl {
    fun GetMetadata(pMetadata: COpaquePointer?): Int
    fun SetMetadata(pMetadata: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6c669867u, 0x97edu, 0x4a67u, 0x97061c5529d2a414uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x6c669867u, 0x97edu, 0x4a67u, 0x97061c5529d2a414uL), guidOf(0xa5e07a5u, 0x6454u, 0x4451u, 0x9c361c6ae7e2b1d6uL), guidOf(0x1dcb3a16u, 0x33edu, 0x11d3u, 0x847000c04f79dbc0uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IMDSPStorage3Impl).SetAttributes(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMDSPStorage3Impl).GetStorageGlobals(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IMDSPStorage3Impl).GetAttributes(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IMDSPStorage3Impl).GetName(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMDSPStorage3Impl).GetDate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IMDSPStorage3Impl).GetSize(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IMDSPStorage3Impl).GetRights(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IMDSPStorage3Impl).CreateStorage(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMDSPStorage3Impl).EnumStorage(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMDSPStorage3Impl).SendOpaqueCommand(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IMDSPStorage3Impl).GetStorage(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: ULong, a6: COpaquePointer? -> implemented(self) { (it as IMDSPStorage3Impl).CreateStorage2(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IMDSPStorage3Impl).SetAttributes2(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IMDSPStorage3Impl).GetAttributes2(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMDSPStorage3Impl).GetMetadata(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMDSPStorage3Impl).SetMetadata(a0) } },
            ))
        }
    }
}

private fun abiIMDSPStorage4_19(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIMDSPStorage4_20(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMDSPStorage4_21(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: ULong, a4: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), a3.toLong(), address(a4))

private fun abiIMDSPStorage4_22(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIMDSPStorage4_23(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

private fun abiIMDSPStorage4_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IMDSPStorage4(ptr: COpaquePointer) : IMDSPStorage3(ptr) {
    fun SetReferences(dwRefs: UInt, ppISPStorage: CPointer<*>?): Int = checkHresult(abiIMDSPStorage4_19(ptr, dwRefs, ppISPStorage))
    fun SetReferences(dwRefs: UInt, ppISPStorage: CValuesRef<*>?): Int = memScoped { SetReferences(dwRefs, ppISPStorage?.getPointer(this)) }
    fun GetReferences(pdwRefs: CPointer<*>?, pppISPStorage: CPointer<*>?): Int = checkHresult(abiIMDSPStorage4_20(ptr, pdwRefs, pppISPStorage))
    fun GetReferences(pdwRefs: CValuesRef<*>?, pppISPStorage: CValuesRef<*>?): Int = memScoped { GetReferences(pdwRefs?.getPointer(this), pppISPStorage?.getPointer(this)) }
    fun CreateStorageWithMetadata(dwAttributes: UInt, pwszName: CPointer<*>?, pMetadata: CPointer<*>?, qwFileSize: ULong, ppNewStorage: CPointer<*>?): Int = checkHresult(abiIMDSPStorage4_21(ptr, dwAttributes, pwszName, pMetadata, qwFileSize, ppNewStorage))
    fun CreateStorageWithMetadata(dwAttributes: UInt, pwszName: CValuesRef<*>?, pMetadata: CValuesRef<*>?, qwFileSize: ULong, ppNewStorage: CValuesRef<*>?): Int = memScoped { CreateStorageWithMetadata(dwAttributes, pwszName?.getPointer(this), pMetadata?.getPointer(this), qwFileSize, ppNewStorage?.getPointer(this)) }
    fun GetSpecifiedMetadata(cProperties: UInt, ppwszPropNames: CPointer<*>?, pMetadata: CPointer<*>?): Int = checkHresult(abiIMDSPStorage4_22(ptr, cProperties, ppwszPropNames, pMetadata))
    fun GetSpecifiedMetadata(cProperties: UInt, ppwszPropNames: CValuesRef<*>?, pMetadata: CValuesRef<*>?): Int = memScoped { GetSpecifiedMetadata(cProperties, ppwszPropNames?.getPointer(this), pMetadata?.getPointer(this)) }
    fun FindStorage(findScope: Int, pwszUniqueID: CPointer<*>?, ppStorage: CPointer<*>?): Int = checkHresult(abiIMDSPStorage4_23(ptr, findScope, pwszUniqueID, ppStorage))
    fun FindStorage(findScope: Int, pwszUniqueID: CValuesRef<*>?, ppStorage: CValuesRef<*>?): Int = memScoped { FindStorage(findScope, pwszUniqueID?.getPointer(this), ppStorage?.getPointer(this)) }
    fun GetParent(ppStorage: CPointer<*>?): Int = checkHresult(abiIMDSPStorage4_24(ptr, ppStorage))
    fun GetParent(ppStorage: CValuesRef<*>?): Int = memScoped { GetParent(ppStorage?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3133b2c4u, 0x515cu, 0x481bu, 0xb1ce39327ecb4f74uL)
    }
}

interface IMDSPStorage4Impl : IMDSPStorage3Impl {
    fun SetReferences(dwRefs: UInt, ppISPStorage: COpaquePointer?): Int
    fun GetReferences(pdwRefs: COpaquePointer?, pppISPStorage: COpaquePointer?): Int
    fun CreateStorageWithMetadata(dwAttributes: UInt, pwszName: COpaquePointer?, pMetadata: COpaquePointer?, qwFileSize: ULong, ppNewStorage: COpaquePointer?): Int
    fun GetSpecifiedMetadata(cProperties: UInt, ppwszPropNames: COpaquePointer?, pMetadata: COpaquePointer?): Int
    fun FindStorage(findScope: Int, pwszUniqueID: COpaquePointer?, ppStorage: COpaquePointer?): Int
    fun GetParent(ppStorage: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3133b2c4u, 0x515cu, 0x481bu, 0xb1ce39327ecb4f74uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3133b2c4u, 0x515cu, 0x481bu, 0xb1ce39327ecb4f74uL), guidOf(0x6c669867u, 0x97edu, 0x4a67u, 0x97061c5529d2a414uL), guidOf(0xa5e07a5u, 0x6454u, 0x4451u, 0x9c361c6ae7e2b1d6uL), guidOf(0x1dcb3a16u, 0x33edu, 0x11d3u, 0x847000c04f79dbc0uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IMDSPStorage4Impl).SetAttributes(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMDSPStorage4Impl).GetStorageGlobals(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IMDSPStorage4Impl).GetAttributes(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IMDSPStorage4Impl).GetName(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMDSPStorage4Impl).GetDate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IMDSPStorage4Impl).GetSize(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IMDSPStorage4Impl).GetRights(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IMDSPStorage4Impl).CreateStorage(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMDSPStorage4Impl).EnumStorage(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMDSPStorage4Impl).SendOpaqueCommand(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IMDSPStorage4Impl).GetStorage(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: ULong, a6: COpaquePointer? -> implemented(self) { (it as IMDSPStorage4Impl).CreateStorage2(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IMDSPStorage4Impl).SetAttributes2(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IMDSPStorage4Impl).GetAttributes2(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMDSPStorage4Impl).GetMetadata(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMDSPStorage4Impl).SetMetadata(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IMDSPStorage4Impl).SetReferences(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IMDSPStorage4Impl).GetReferences(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: ULong, a4: COpaquePointer? -> implemented(self) { (it as IMDSPStorage4Impl).CreateStorageWithMetadata(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IMDSPStorage4Impl).GetSpecifiedMetadata(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IMDSPStorage4Impl).FindStorage(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMDSPStorage4Impl).GetParent(a0) } },
            ))
        }
    }
}

private fun abiIMDSPStorageGlobals_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMDSPStorageGlobals_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMDSPStorageGlobals_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMDSPStorageGlobals_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMDSPStorageGlobals_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMDSPStorageGlobals_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMDSPStorageGlobals_9(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIMDSPStorageGlobals_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMDSPStorageGlobals_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IMDSPStorageGlobals(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetCapabilities(pdwCapabilities: CPointer<*>?): Int = checkHresult(abiIMDSPStorageGlobals_3(ptr, pdwCapabilities))
    fun GetCapabilities(pdwCapabilities: CValuesRef<*>?): Int = memScoped { GetCapabilities(pdwCapabilities?.getPointer(this)) }
    fun GetSerialNumber(pSerialNum: CPointer<*>?, abMac: CPointer<*>?): Int = checkHresult(abiIMDSPStorageGlobals_4(ptr, pSerialNum, abMac))
    fun GetSerialNumber(pSerialNum: CValuesRef<*>?, abMac: CValuesRef<*>?): Int = memScoped { GetSerialNumber(pSerialNum?.getPointer(this), abMac?.getPointer(this)) }
    fun GetTotalSize(pdwTotalSizeLow: CPointer<*>?, pdwTotalSizeHigh: CPointer<*>?): Int = checkHresult(abiIMDSPStorageGlobals_5(ptr, pdwTotalSizeLow, pdwTotalSizeHigh))
    fun GetTotalSize(pdwTotalSizeLow: CValuesRef<*>?, pdwTotalSizeHigh: CValuesRef<*>?): Int = memScoped { GetTotalSize(pdwTotalSizeLow?.getPointer(this), pdwTotalSizeHigh?.getPointer(this)) }
    fun GetTotalFree(pdwFreeLow: CPointer<*>?, pdwFreeHigh: CPointer<*>?): Int = checkHresult(abiIMDSPStorageGlobals_6(ptr, pdwFreeLow, pdwFreeHigh))
    fun GetTotalFree(pdwFreeLow: CValuesRef<*>?, pdwFreeHigh: CValuesRef<*>?): Int = memScoped { GetTotalFree(pdwFreeLow?.getPointer(this), pdwFreeHigh?.getPointer(this)) }
    fun GetTotalBad(pdwBadLow: CPointer<*>?, pdwBadHigh: CPointer<*>?): Int = checkHresult(abiIMDSPStorageGlobals_7(ptr, pdwBadLow, pdwBadHigh))
    fun GetTotalBad(pdwBadLow: CValuesRef<*>?, pdwBadHigh: CValuesRef<*>?): Int = memScoped { GetTotalBad(pdwBadLow?.getPointer(this), pdwBadHigh?.getPointer(this)) }
    fun GetStatus(pdwStatus: CPointer<*>?): Int = checkHresult(abiIMDSPStorageGlobals_8(ptr, pdwStatus))
    fun GetStatus(pdwStatus: CValuesRef<*>?): Int = memScoped { GetStatus(pdwStatus?.getPointer(this)) }
    fun Initialize(fuMode: UInt, pProgress: CPointer<*>?): Int = checkHresult(abiIMDSPStorageGlobals_9(ptr, fuMode, pProgress))
    fun Initialize(fuMode: UInt, pProgress: CValuesRef<*>?): Int = memScoped { Initialize(fuMode, pProgress?.getPointer(this)) }
    fun GetDevice(ppDevice: CPointer<*>?): Int = checkHresult(abiIMDSPStorageGlobals_10(ptr, ppDevice))
    fun GetDevice(ppDevice: CValuesRef<*>?): Int = memScoped { GetDevice(ppDevice?.getPointer(this)) }
    fun GetRootStorage(ppRoot: CPointer<*>?): Int = checkHresult(abiIMDSPStorageGlobals_11(ptr, ppRoot))
    fun GetRootStorage(ppRoot: CValuesRef<*>?): Int = memScoped { GetRootStorage(ppRoot?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1dcb3a17u, 0x33edu, 0x11d3u, 0x847000c04f79dbc0uL)
    }
}

interface IMDSPStorageGlobalsImpl {
    fun GetCapabilities(pdwCapabilities: COpaquePointer?): Int
    fun GetSerialNumber(pSerialNum: COpaquePointer?, abMac: COpaquePointer?): Int
    fun GetTotalSize(pdwTotalSizeLow: COpaquePointer?, pdwTotalSizeHigh: COpaquePointer?): Int
    fun GetTotalFree(pdwFreeLow: COpaquePointer?, pdwFreeHigh: COpaquePointer?): Int
    fun GetTotalBad(pdwBadLow: COpaquePointer?, pdwBadHigh: COpaquePointer?): Int
    fun GetStatus(pdwStatus: COpaquePointer?): Int
    fun Initialize(fuMode: UInt, pProgress: COpaquePointer?): Int
    fun GetDevice(ppDevice: COpaquePointer?): Int
    fun GetRootStorage(ppRoot: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1dcb3a17u, 0x33edu, 0x11d3u, 0x847000c04f79dbc0uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x1dcb3a17u, 0x33edu, 0x11d3u, 0x847000c04f79dbc0uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMDSPStorageGlobalsImpl).GetCapabilities(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IMDSPStorageGlobalsImpl).GetSerialNumber(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IMDSPStorageGlobalsImpl).GetTotalSize(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IMDSPStorageGlobalsImpl).GetTotalFree(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IMDSPStorageGlobalsImpl).GetTotalBad(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMDSPStorageGlobalsImpl).GetStatus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IMDSPStorageGlobalsImpl).Initialize(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMDSPStorageGlobalsImpl).GetDevice(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMDSPStorageGlobalsImpl).GetRootStorage(a0) } },
            ))
        }
    }
}

private fun abiIMDServiceProvider_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMDServiceProvider_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IMDServiceProvider(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetDeviceCount(pdwCount: CPointer<*>?): Int = checkHresult(abiIMDServiceProvider_3(ptr, pdwCount))
    fun GetDeviceCount(pdwCount: CValuesRef<*>?): Int = memScoped { GetDeviceCount(pdwCount?.getPointer(this)) }
    fun EnumDevices(ppEnumDevice: CPointer<*>?): Int = checkHresult(abiIMDServiceProvider_4(ptr, ppEnumDevice))
    fun EnumDevices(ppEnumDevice: CValuesRef<*>?): Int = memScoped { EnumDevices(ppEnumDevice?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1dcb3a10u, 0x33edu, 0x11d3u, 0x847000c04f79dbc0uL)
    }
}

interface IMDServiceProviderImpl {
    fun GetDeviceCount(pdwCount: COpaquePointer?): Int
    fun EnumDevices(ppEnumDevice: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1dcb3a10u, 0x33edu, 0x11d3u, 0x847000c04f79dbc0uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x1dcb3a10u, 0x33edu, 0x11d3u, 0x847000c04f79dbc0uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMDServiceProviderImpl).GetDeviceCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMDServiceProviderImpl).EnumDevices(a0) } },
            ))
        }
    }
}

private fun abiIMDServiceProvider2_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

open class IMDServiceProvider2(ptr: COpaquePointer) : IMDServiceProvider(ptr) {
    fun CreateDevice(pwszDevicePath: CPointer<*>?, pdwCount: CPointer<*>?, pppDeviceArray: CPointer<*>?): Int = checkHresult(abiIMDServiceProvider2_5(ptr, pwszDevicePath, pdwCount, pppDeviceArray))
    fun CreateDevice(pwszDevicePath: CValuesRef<*>?, pdwCount: CValuesRef<*>?, pppDeviceArray: CValuesRef<*>?): Int = memScoped { CreateDevice(pwszDevicePath?.getPointer(this), pdwCount?.getPointer(this), pppDeviceArray?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb2fa24b7u, 0xcda3u, 0x4694u, 0x9862413ae1a34819uL)
    }
}

interface IMDServiceProvider2Impl : IMDServiceProviderImpl {
    fun CreateDevice(pwszDevicePath: COpaquePointer?, pdwCount: COpaquePointer?, pppDeviceArray: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb2fa24b7u, 0xcda3u, 0x4694u, 0x9862413ae1a34819uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb2fa24b7u, 0xcda3u, 0x4694u, 0x9862413ae1a34819uL), guidOf(0x1dcb3a10u, 0x33edu, 0x11d3u, 0x847000c04f79dbc0uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMDServiceProvider2Impl).GetDeviceCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMDServiceProvider2Impl).EnumDevices(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IMDServiceProvider2Impl).CreateDevice(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIMDServiceProvider3_6(self: COpaquePointer?, a0: UInt): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class IMDServiceProvider3(ptr: COpaquePointer) : IMDServiceProvider2(ptr) {
    fun SetDeviceEnumPreference(dwEnumPref: UInt): Int = checkHresult(abiIMDServiceProvider3_6(ptr, dwEnumPref))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4ed13ef3u, 0xa971u, 0x4d19u, 0x9f510e1826b2da57uL)
    }
}

interface IMDServiceProvider3Impl : IMDServiceProvider2Impl {
    fun SetDeviceEnumPreference(dwEnumPref: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4ed13ef3u, 0xa971u, 0x4d19u, 0x9f510e1826b2da57uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x4ed13ef3u, 0xa971u, 0x4d19u, 0x9f510e1826b2da57uL), guidOf(0xb2fa24b7u, 0xcda3u, 0x4694u, 0x9862413ae1a34819uL), guidOf(0x1dcb3a10u, 0x33edu, 0x11d3u, 0x847000c04f79dbc0uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMDServiceProvider3Impl).GetDeviceCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMDServiceProvider3Impl).EnumDevices(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IMDServiceProvider3Impl).CreateDevice(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IMDServiceProvider3Impl).SetDeviceEnumPreference(a0) } },
            ))
        }
    }
}

private fun abiISCPSecureAuthenticate_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ISCPSecureAuthenticate(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetSecureQuery(ppSecureQuery: CPointer<*>?): Int = checkHresult(abiISCPSecureAuthenticate_3(ptr, ppSecureQuery))
    fun GetSecureQuery(ppSecureQuery: CValuesRef<*>?): Int = memScoped { GetSecureQuery(ppSecureQuery?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1dcb3a0fu, 0x33edu, 0x11d3u, 0x847000c04f79dbc0uL)
    }
}

interface ISCPSecureAuthenticateImpl {
    fun GetSecureQuery(ppSecureQuery: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1dcb3a0fu, 0x33edu, 0x11d3u, 0x847000c04f79dbc0uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x1dcb3a0fu, 0x33edu, 0x11d3u, 0x847000c04f79dbc0uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISCPSecureAuthenticateImpl).GetSecureQuery(a0) } },
            ))
        }
    }
}

private fun abiISCPSecureAuthenticate2_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ISCPSecureAuthenticate2(ptr: COpaquePointer) : ISCPSecureAuthenticate(ptr) {
    fun GetSCPSession(ppSCPSession: CPointer<*>?): Int = checkHresult(abiISCPSecureAuthenticate2_4(ptr, ppSCPSession))
    fun GetSCPSession(ppSCPSession: CValuesRef<*>?): Int = memScoped { GetSCPSession(ppSCPSession?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb580cfaeu, 0x1672u, 0x47e2u, 0xacaa44bbecbcae5buL)
    }
}

interface ISCPSecureAuthenticate2Impl : ISCPSecureAuthenticateImpl {
    fun GetSCPSession(ppSCPSession: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb580cfaeu, 0x1672u, 0x47e2u, 0xacaa44bbecbcae5buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb580cfaeu, 0x1672u, 0x47e2u, 0xacaa44bbecbcae5buL), guidOf(0x1dcb3a0fu, 0x33edu, 0x11d3u, 0x847000c04f79dbc0uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISCPSecureAuthenticate2Impl).GetSecureQuery(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISCPSecureAuthenticate2Impl).GetSCPSession(a0) } },
            ))
        }
    }
}

private fun abiISCPSecureExchange_3(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3))

private fun abiISCPSecureExchange_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiISCPSecureExchange_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class ISCPSecureExchange(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun TransferContainerData(pData: CPointer<*>?, dwSize: UInt, pfuReadyFlags: CPointer<*>?, abMac: CPointer<*>?): Int = checkHresult(abiISCPSecureExchange_3(ptr, pData, dwSize, pfuReadyFlags, abMac))
    fun TransferContainerData(pData: CValuesRef<*>?, dwSize: UInt, pfuReadyFlags: CValuesRef<*>?, abMac: CValuesRef<*>?): Int = memScoped { TransferContainerData(pData?.getPointer(this), dwSize, pfuReadyFlags?.getPointer(this), abMac?.getPointer(this)) }
    fun ObjectData(pData: CPointer<*>?, pdwSize: CPointer<*>?, abMac: CPointer<*>?): Int = checkHresult(abiISCPSecureExchange_4(ptr, pData, pdwSize, abMac))
    fun ObjectData(pData: CValuesRef<*>?, pdwSize: CValuesRef<*>?, abMac: CValuesRef<*>?): Int = memScoped { ObjectData(pData?.getPointer(this), pdwSize?.getPointer(this), abMac?.getPointer(this)) }
    fun TransferComplete(): Int = checkHresult(abiISCPSecureExchange_5(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1dcb3a0eu, 0x33edu, 0x11d3u, 0x847000c04f79dbc0uL)
    }
}

interface ISCPSecureExchangeImpl {
    fun TransferContainerData(pData: COpaquePointer?, dwSize: UInt, pfuReadyFlags: COpaquePointer?, abMac: COpaquePointer?): Int
    fun ObjectData(pData: COpaquePointer?, pdwSize: COpaquePointer?, abMac: COpaquePointer?): Int
    fun TransferComplete(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1dcb3a0eu, 0x33edu, 0x11d3u, 0x847000c04f79dbc0uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x1dcb3a0eu, 0x33edu, 0x11d3u, 0x847000c04f79dbc0uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ISCPSecureExchangeImpl).TransferContainerData(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ISCPSecureExchangeImpl).ObjectData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ISCPSecureExchangeImpl).TransferComplete() } },
            ))
        }
    }
}

private fun abiISCPSecureExchange2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3), address(a4))

open class ISCPSecureExchange2(ptr: COpaquePointer) : ISCPSecureExchange(ptr) {
    fun TransferContainerData2(pData: CPointer<*>?, dwSize: UInt, pProgressCallback: CPointer<*>?, pfuReadyFlags: CPointer<*>?, abMac: CPointer<*>?): Int = checkHresult(abiISCPSecureExchange2_6(ptr, pData, dwSize, pProgressCallback, pfuReadyFlags, abMac))
    fun TransferContainerData2(pData: CValuesRef<*>?, dwSize: UInt, pProgressCallback: CValuesRef<*>?, pfuReadyFlags: CValuesRef<*>?, abMac: CValuesRef<*>?): Int = memScoped { TransferContainerData2(pData?.getPointer(this), dwSize, pProgressCallback?.getPointer(this), pfuReadyFlags?.getPointer(this), abMac?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6c62fc7bu, 0x2690u, 0x483fu, 0x9d440a20cb35577cuL)
    }
}

interface ISCPSecureExchange2Impl : ISCPSecureExchangeImpl {
    fun TransferContainerData2(pData: COpaquePointer?, dwSize: UInt, pProgressCallback: COpaquePointer?, pfuReadyFlags: COpaquePointer?, abMac: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6c62fc7bu, 0x2690u, 0x483fu, 0x9d440a20cb35577cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x6c62fc7bu, 0x2690u, 0x483fu, 0x9d440a20cb35577cuL), guidOf(0x1dcb3a0eu, 0x33edu, 0x11d3u, 0x847000c04f79dbc0uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ISCPSecureExchange2Impl).TransferContainerData(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ISCPSecureExchange2Impl).ObjectData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ISCPSecureExchange2Impl).TransferComplete() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ISCPSecureExchange2Impl).TransferContainerData2(a0, a1, a2, a3, a4) } },
            ))
        }
    }
}

private fun abiISCPSecureExchange3_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3), address(a4))

private fun abiISCPSecureExchange3_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiISCPSecureExchange3_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ISCPSecureExchange3(ptr: COpaquePointer) : ISCPSecureExchange2(ptr) {
    fun TransferContainerDataOnClearChannel(pDevice: CPointer<*>?, pData: CPointer<*>?, dwSize: UInt, pProgressCallback: CPointer<*>?, pfuReadyFlags: CPointer<*>?): Int = checkHresult(abiISCPSecureExchange3_7(ptr, pDevice, pData, dwSize, pProgressCallback, pfuReadyFlags))
    fun TransferContainerDataOnClearChannel(pDevice: CValuesRef<*>?, pData: CValuesRef<*>?, dwSize: UInt, pProgressCallback: CValuesRef<*>?, pfuReadyFlags: CValuesRef<*>?): Int = memScoped { TransferContainerDataOnClearChannel(pDevice?.getPointer(this), pData?.getPointer(this), dwSize, pProgressCallback?.getPointer(this), pfuReadyFlags?.getPointer(this)) }
    fun GetObjectDataOnClearChannel(pDevice: CPointer<*>?, pData: CPointer<*>?, pdwSize: CPointer<*>?): Int = checkHresult(abiISCPSecureExchange3_8(ptr, pDevice, pData, pdwSize))
    fun GetObjectDataOnClearChannel(pDevice: CValuesRef<*>?, pData: CValuesRef<*>?, pdwSize: CValuesRef<*>?): Int = memScoped { GetObjectDataOnClearChannel(pDevice?.getPointer(this), pData?.getPointer(this), pdwSize?.getPointer(this)) }
    fun TransferCompleteForDevice(pDevice: CPointer<*>?): Int = checkHresult(abiISCPSecureExchange3_9(ptr, pDevice))
    fun TransferCompleteForDevice(pDevice: CValuesRef<*>?): Int = memScoped { TransferCompleteForDevice(pDevice?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xab4e77e4u, 0x8908u, 0x4b17u, 0xbd2ab1dbe6dd69e1uL)
    }
}

interface ISCPSecureExchange3Impl : ISCPSecureExchange2Impl {
    fun TransferContainerDataOnClearChannel(pDevice: COpaquePointer?, pData: COpaquePointer?, dwSize: UInt, pProgressCallback: COpaquePointer?, pfuReadyFlags: COpaquePointer?): Int
    fun GetObjectDataOnClearChannel(pDevice: COpaquePointer?, pData: COpaquePointer?, pdwSize: COpaquePointer?): Int
    fun TransferCompleteForDevice(pDevice: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xab4e77e4u, 0x8908u, 0x4b17u, 0xbd2ab1dbe6dd69e1uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xab4e77e4u, 0x8908u, 0x4b17u, 0xbd2ab1dbe6dd69e1uL), guidOf(0x6c62fc7bu, 0x2690u, 0x483fu, 0x9d440a20cb35577cuL), guidOf(0x1dcb3a0eu, 0x33edu, 0x11d3u, 0x847000c04f79dbc0uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ISCPSecureExchange3Impl).TransferContainerData(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ISCPSecureExchange3Impl).ObjectData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ISCPSecureExchange3Impl).TransferComplete() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ISCPSecureExchange3Impl).TransferContainerData2(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ISCPSecureExchange3Impl).TransferContainerDataOnClearChannel(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ISCPSecureExchange3Impl).GetObjectDataOnClearChannel(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISCPSecureExchange3Impl).TransferCompleteForDevice(a0) } },
            ))
        }
    }
}

private fun abiISCPSecureQuery_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4))

private fun abiISCPSecureQuery_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: UInt, a4: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long, Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), a3.toInt(), address(a4))

private fun abiISCPSecureQuery_5(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: UInt, a3: UInt, a4: CPointer<*>?, a5: UInt, a6: CPointer<*>?, a7: CPointer<*>?, a8: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long, Int, Int, Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2.toInt(), a3.toInt(), address(a4), a5.toInt(), address(a6), address(a7), address(a8))

private fun abiISCPSecureQuery_6(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: UInt, a4: CPointer<*>?, a5: CPointer<*>?, a6: CPointer<*>?, a7: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int, Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), a3.toInt(), address(a4), address(a5), address(a6), address(a7))

open class ISCPSecureQuery(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetDataDemands(pfuFlags: CPointer<*>?, pdwMinRightsData: CPointer<*>?, pdwMinExamineData: CPointer<*>?, pdwMinDecideData: CPointer<*>?, abMac: CPointer<*>?): Int = checkHresult(abiISCPSecureQuery_3(ptr, pfuFlags, pdwMinRightsData, pdwMinExamineData, pdwMinDecideData, abMac))
    fun GetDataDemands(pfuFlags: CValuesRef<*>?, pdwMinRightsData: CValuesRef<*>?, pdwMinExamineData: CValuesRef<*>?, pdwMinDecideData: CValuesRef<*>?, abMac: CValuesRef<*>?): Int = memScoped { GetDataDemands(pfuFlags?.getPointer(this), pdwMinRightsData?.getPointer(this), pdwMinExamineData?.getPointer(this), pdwMinDecideData?.getPointer(this), abMac?.getPointer(this)) }
    fun ExamineData(fuFlags: UInt, pwszExtension: CPointer<*>?, pData: CPointer<*>?, dwSize: UInt, abMac: CPointer<*>?): Int = checkHresult(abiISCPSecureQuery_4(ptr, fuFlags, pwszExtension, pData, dwSize, abMac))
    fun ExamineData(fuFlags: UInt, pwszExtension: CValuesRef<*>?, pData: CValuesRef<*>?, dwSize: UInt, abMac: CValuesRef<*>?): Int = memScoped { ExamineData(fuFlags, pwszExtension?.getPointer(this), pData?.getPointer(this), dwSize, abMac?.getPointer(this)) }
    fun MakeDecision(fuFlags: UInt, pData: CPointer<*>?, dwSize: UInt, dwAppSec: UInt, pbSPSessionKey: CPointer<*>?, dwSessionKeyLen: UInt, pStorageGlobals: CPointer<*>?, ppExchange: CPointer<*>?, abMac: CPointer<*>?): Int = checkHresult(abiISCPSecureQuery_5(ptr, fuFlags, pData, dwSize, dwAppSec, pbSPSessionKey, dwSessionKeyLen, pStorageGlobals, ppExchange, abMac))
    fun MakeDecision(fuFlags: UInt, pData: CValuesRef<*>?, dwSize: UInt, dwAppSec: UInt, pbSPSessionKey: CValuesRef<*>?, dwSessionKeyLen: UInt, pStorageGlobals: CValuesRef<*>?, ppExchange: CValuesRef<*>?, abMac: CValuesRef<*>?): Int = memScoped { MakeDecision(fuFlags, pData?.getPointer(this), dwSize, dwAppSec, pbSPSessionKey?.getPointer(this), dwSessionKeyLen, pStorageGlobals?.getPointer(this), ppExchange?.getPointer(this), abMac?.getPointer(this)) }
    fun GetRights(pData: CPointer<*>?, dwSize: UInt, pbSPSessionKey: CPointer<*>?, dwSessionKeyLen: UInt, pStgGlobals: CPointer<*>?, ppRights: CPointer<*>?, pnRightsCount: CPointer<*>?, abMac: CPointer<*>?): Int = checkHresult(abiISCPSecureQuery_6(ptr, pData, dwSize, pbSPSessionKey, dwSessionKeyLen, pStgGlobals, ppRights, pnRightsCount, abMac))
    fun GetRights(pData: CValuesRef<*>?, dwSize: UInt, pbSPSessionKey: CValuesRef<*>?, dwSessionKeyLen: UInt, pStgGlobals: CValuesRef<*>?, ppRights: CValuesRef<*>?, pnRightsCount: CValuesRef<*>?, abMac: CValuesRef<*>?): Int = memScoped { GetRights(pData?.getPointer(this), dwSize, pbSPSessionKey?.getPointer(this), dwSessionKeyLen, pStgGlobals?.getPointer(this), ppRights?.getPointer(this), pnRightsCount?.getPointer(this), abMac?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1dcb3a0du, 0x33edu, 0x11d3u, 0x847000c04f79dbc0uL)
    }
}

interface ISCPSecureQueryImpl {
    fun GetDataDemands(pfuFlags: COpaquePointer?, pdwMinRightsData: COpaquePointer?, pdwMinExamineData: COpaquePointer?, pdwMinDecideData: COpaquePointer?, abMac: COpaquePointer?): Int
    fun ExamineData(fuFlags: UInt, pwszExtension: COpaquePointer?, pData: COpaquePointer?, dwSize: UInt, abMac: COpaquePointer?): Int
    fun MakeDecision(fuFlags: UInt, pData: COpaquePointer?, dwSize: UInt, dwAppSec: UInt, pbSPSessionKey: COpaquePointer?, dwSessionKeyLen: UInt, pStorageGlobals: COpaquePointer?, ppExchange: COpaquePointer?, abMac: COpaquePointer?): Int
    fun GetRights(pData: COpaquePointer?, dwSize: UInt, pbSPSessionKey: COpaquePointer?, dwSessionKeyLen: UInt, pStgGlobals: COpaquePointer?, ppRights: COpaquePointer?, pnRightsCount: COpaquePointer?, abMac: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1dcb3a0du, 0x33edu, 0x11d3u, 0x847000c04f79dbc0uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x1dcb3a0du, 0x33edu, 0x11d3u, 0x847000c04f79dbc0uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ISCPSecureQueryImpl).GetDataDemands(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISCPSecureQueryImpl).ExamineData(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer?, a5: UInt, a6: COpaquePointer?, a7: COpaquePointer?, a8: COpaquePointer? -> implemented(self) { (it as ISCPSecureQueryImpl).MakeDecision(a0, a1, a2, a3, a4, a5, a6, a7, a8) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISCPSecureQueryImpl).GetRights(a0, a1, a2, a3, a4, a5, a6, a7) } },
            ))
        }
    }
}

private fun abiISCPSecureQuery2_7(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: UInt, a3: UInt, a4: CPointer<*>?, a5: UInt, a6: CPointer<*>?, a7: CPointer<*>?, a8: UInt, a9: CPointer<*>?, a10: UInt, a11: CPointer<*>?, a12: CPointer<*>?, a13: CPointer<*>?, a14: CPointer<*>?, a15: CPointer<*>?, a16: CPointer<*>?, a17: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long, Int, Int, Long, Int, Long, Long, Int, Long, Int, Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2.toInt(), a3.toInt(), address(a4), a5.toInt(), address(a6), address(a7), a8.toInt(), address(a9), a10.toInt(), address(a11), address(a12), address(a13), address(a14), address(a15), address(a16), address(a17))

open class ISCPSecureQuery2(ptr: COpaquePointer) : ISCPSecureQuery(ptr) {
    fun MakeDecision2(fuFlags: UInt, pData: CPointer<*>?, dwSize: UInt, dwAppSec: UInt, pbSPSessionKey: CPointer<*>?, dwSessionKeyLen: UInt, pStorageGlobals: CPointer<*>?, pAppCertApp: CPointer<*>?, dwAppCertAppLen: UInt, pAppCertSP: CPointer<*>?, dwAppCertSPLen: UInt, pszRevocationURL: CPointer<*>?, pdwRevocationURLLen: CPointer<*>?, pdwRevocationBitFlag: CPointer<*>?, pqwFileSize: CPointer<*>?, pUnknown: CPointer<*>?, ppExchange: CPointer<*>?, abMac: CPointer<*>?): Int = checkHresult(abiISCPSecureQuery2_7(ptr, fuFlags, pData, dwSize, dwAppSec, pbSPSessionKey, dwSessionKeyLen, pStorageGlobals, pAppCertApp, dwAppCertAppLen, pAppCertSP, dwAppCertSPLen, pszRevocationURL, pdwRevocationURLLen, pdwRevocationBitFlag, pqwFileSize, pUnknown, ppExchange, abMac))
    fun MakeDecision2(fuFlags: UInt, pData: CValuesRef<*>?, dwSize: UInt, dwAppSec: UInt, pbSPSessionKey: CValuesRef<*>?, dwSessionKeyLen: UInt, pStorageGlobals: CValuesRef<*>?, pAppCertApp: CValuesRef<*>?, dwAppCertAppLen: UInt, pAppCertSP: CValuesRef<*>?, dwAppCertSPLen: UInt, pszRevocationURL: CValuesRef<*>?, pdwRevocationURLLen: CValuesRef<*>?, pdwRevocationBitFlag: CValuesRef<*>?, pqwFileSize: CValuesRef<*>?, pUnknown: CValuesRef<*>?, ppExchange: CValuesRef<*>?, abMac: CValuesRef<*>?): Int = memScoped { MakeDecision2(fuFlags, pData?.getPointer(this), dwSize, dwAppSec, pbSPSessionKey?.getPointer(this), dwSessionKeyLen, pStorageGlobals?.getPointer(this), pAppCertApp?.getPointer(this), dwAppCertAppLen, pAppCertSP?.getPointer(this), dwAppCertSPLen, pszRevocationURL?.getPointer(this), pdwRevocationURLLen?.getPointer(this), pdwRevocationBitFlag?.getPointer(this), pqwFileSize?.getPointer(this), pUnknown?.getPointer(this), ppExchange?.getPointer(this), abMac?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xebe17e25u, 0x4fd7u, 0x4632u, 0xaf466d93d4fcc72euL)
    }
}

interface ISCPSecureQuery2Impl : ISCPSecureQueryImpl {
    fun MakeDecision2(fuFlags: UInt, pData: COpaquePointer?, dwSize: UInt, dwAppSec: UInt, pbSPSessionKey: COpaquePointer?, dwSessionKeyLen: UInt, pStorageGlobals: COpaquePointer?, pAppCertApp: COpaquePointer?, dwAppCertAppLen: UInt, pAppCertSP: COpaquePointer?, dwAppCertSPLen: UInt, pszRevocationURL: COpaquePointer?, pdwRevocationURLLen: COpaquePointer?, pdwRevocationBitFlag: COpaquePointer?, pqwFileSize: COpaquePointer?, pUnknown: COpaquePointer?, ppExchange: COpaquePointer?, abMac: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xebe17e25u, 0x4fd7u, 0x4632u, 0xaf466d93d4fcc72euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xebe17e25u, 0x4fd7u, 0x4632u, 0xaf466d93d4fcc72euL), guidOf(0x1dcb3a0du, 0x33edu, 0x11d3u, 0x847000c04f79dbc0uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ISCPSecureQuery2Impl).GetDataDemands(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISCPSecureQuery2Impl).ExamineData(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer?, a5: UInt, a6: COpaquePointer?, a7: COpaquePointer?, a8: COpaquePointer? -> implemented(self) { (it as ISCPSecureQuery2Impl).MakeDecision(a0, a1, a2, a3, a4, a5, a6, a7, a8) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISCPSecureQuery2Impl).GetRights(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer?, a5: UInt, a6: COpaquePointer?, a7: COpaquePointer?, a8: UInt, a9: COpaquePointer?, a10: UInt, a11: COpaquePointer?, a12: COpaquePointer?, a13: COpaquePointer?, a14: COpaquePointer?, a15: COpaquePointer?, a16: COpaquePointer?, a17: COpaquePointer? -> implemented(self) { (it as ISCPSecureQuery2Impl).MakeDecision2(a0, a1, a2, a3, a4, a5, a6, a7, a8, a9, a10, a11, a12, a13, a14, a15, a16, a17) } },
            ))
        }
    }
}

private fun abiISCPSecureQuery3_8(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: UInt, a4: CPointer<*>?, a5: CPointer<*>?, a6: CPointer<*>?, a7: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Int, Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), a3.toInt(), address(a4), address(a5), address(a6), address(a7))

private fun abiISCPSecureQuery3_9(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: UInt, a3: UInt, a4: CPointer<*>?, a5: UInt, a6: CPointer<*>?, a7: CPointer<*>?, a8: CPointer<*>?, a9: UInt, a10: CPointer<*>?, a11: UInt, a12: CPointer<*>?, a13: CPointer<*>?, a14: CPointer<*>?, a15: CPointer<*>?, a16: CPointer<*>?, a17: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Long, Int, Int, Long, Int, Long, Long, Long, Int, Long, Int, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2.toInt(), a3.toInt(), address(a4), a5.toInt(), address(a6), address(a7), address(a8), a9.toInt(), address(a10), a11.toInt(), address(a12), address(a13), address(a14), address(a15), address(a16), address(a17))

open class ISCPSecureQuery3(ptr: COpaquePointer) : ISCPSecureQuery2(ptr) {
    fun GetRightsOnClearChannel(pData: CPointer<*>?, dwSize: UInt, pbSPSessionKey: CPointer<*>?, dwSessionKeyLen: UInt, pStgGlobals: CPointer<*>?, pProgressCallback: CPointer<*>?, ppRights: CPointer<*>?, pnRightsCount: CPointer<*>?): Int = checkHresult(abiISCPSecureQuery3_8(ptr, pData, dwSize, pbSPSessionKey, dwSessionKeyLen, pStgGlobals, pProgressCallback, ppRights, pnRightsCount))
    fun GetRightsOnClearChannel(pData: CValuesRef<*>?, dwSize: UInt, pbSPSessionKey: CValuesRef<*>?, dwSessionKeyLen: UInt, pStgGlobals: CValuesRef<*>?, pProgressCallback: CValuesRef<*>?, ppRights: CValuesRef<*>?, pnRightsCount: CValuesRef<*>?): Int = memScoped { GetRightsOnClearChannel(pData?.getPointer(this), dwSize, pbSPSessionKey?.getPointer(this), dwSessionKeyLen, pStgGlobals?.getPointer(this), pProgressCallback?.getPointer(this), ppRights?.getPointer(this), pnRightsCount?.getPointer(this)) }
    fun MakeDecisionOnClearChannel(fuFlags: UInt, pData: CPointer<*>?, dwSize: UInt, dwAppSec: UInt, pbSPSessionKey: CPointer<*>?, dwSessionKeyLen: UInt, pStorageGlobals: CPointer<*>?, pProgressCallback: CPointer<*>?, pAppCertApp: CPointer<*>?, dwAppCertAppLen: UInt, pAppCertSP: CPointer<*>?, dwAppCertSPLen: UInt, pszRevocationURL: CPointer<*>?, pdwRevocationURLLen: CPointer<*>?, pdwRevocationBitFlag: CPointer<*>?, pqwFileSize: CPointer<*>?, pUnknown: CPointer<*>?, ppExchange: CPointer<*>?): Int = checkHresult(abiISCPSecureQuery3_9(ptr, fuFlags, pData, dwSize, dwAppSec, pbSPSessionKey, dwSessionKeyLen, pStorageGlobals, pProgressCallback, pAppCertApp, dwAppCertAppLen, pAppCertSP, dwAppCertSPLen, pszRevocationURL, pdwRevocationURLLen, pdwRevocationBitFlag, pqwFileSize, pUnknown, ppExchange))
    fun MakeDecisionOnClearChannel(fuFlags: UInt, pData: CValuesRef<*>?, dwSize: UInt, dwAppSec: UInt, pbSPSessionKey: CValuesRef<*>?, dwSessionKeyLen: UInt, pStorageGlobals: CValuesRef<*>?, pProgressCallback: CValuesRef<*>?, pAppCertApp: CValuesRef<*>?, dwAppCertAppLen: UInt, pAppCertSP: CValuesRef<*>?, dwAppCertSPLen: UInt, pszRevocationURL: CValuesRef<*>?, pdwRevocationURLLen: CValuesRef<*>?, pdwRevocationBitFlag: CValuesRef<*>?, pqwFileSize: CValuesRef<*>?, pUnknown: CValuesRef<*>?, ppExchange: CValuesRef<*>?): Int = memScoped { MakeDecisionOnClearChannel(fuFlags, pData?.getPointer(this), dwSize, dwAppSec, pbSPSessionKey?.getPointer(this), dwSessionKeyLen, pStorageGlobals?.getPointer(this), pProgressCallback?.getPointer(this), pAppCertApp?.getPointer(this), dwAppCertAppLen, pAppCertSP?.getPointer(this), dwAppCertSPLen, pszRevocationURL?.getPointer(this), pdwRevocationURLLen?.getPointer(this), pdwRevocationBitFlag?.getPointer(this), pqwFileSize?.getPointer(this), pUnknown?.getPointer(this), ppExchange?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb7edd1a2u, 0x4dabu, 0x484bu, 0xb3c5ad39b8b4c0b1uL)
    }
}

interface ISCPSecureQuery3Impl : ISCPSecureQuery2Impl {
    fun GetRightsOnClearChannel(pData: COpaquePointer?, dwSize: UInt, pbSPSessionKey: COpaquePointer?, dwSessionKeyLen: UInt, pStgGlobals: COpaquePointer?, pProgressCallback: COpaquePointer?, ppRights: COpaquePointer?, pnRightsCount: COpaquePointer?): Int
    fun MakeDecisionOnClearChannel(fuFlags: UInt, pData: COpaquePointer?, dwSize: UInt, dwAppSec: UInt, pbSPSessionKey: COpaquePointer?, dwSessionKeyLen: UInt, pStorageGlobals: COpaquePointer?, pProgressCallback: COpaquePointer?, pAppCertApp: COpaquePointer?, dwAppCertAppLen: UInt, pAppCertSP: COpaquePointer?, dwAppCertSPLen: UInt, pszRevocationURL: COpaquePointer?, pdwRevocationURLLen: COpaquePointer?, pdwRevocationBitFlag: COpaquePointer?, pqwFileSize: COpaquePointer?, pUnknown: COpaquePointer?, ppExchange: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb7edd1a2u, 0x4dabu, 0x484bu, 0xb3c5ad39b8b4c0b1uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb7edd1a2u, 0x4dabu, 0x484bu, 0xb3c5ad39b8b4c0b1uL), guidOf(0xebe17e25u, 0x4fd7u, 0x4632u, 0xaf466d93d4fcc72euL), guidOf(0x1dcb3a0du, 0x33edu, 0x11d3u, 0x847000c04f79dbc0uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ISCPSecureQuery3Impl).GetDataDemands(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISCPSecureQuery3Impl).ExamineData(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer?, a5: UInt, a6: COpaquePointer?, a7: COpaquePointer?, a8: COpaquePointer? -> implemented(self) { (it as ISCPSecureQuery3Impl).MakeDecision(a0, a1, a2, a3, a4, a5, a6, a7, a8) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISCPSecureQuery3Impl).GetRights(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer?, a5: UInt, a6: COpaquePointer?, a7: COpaquePointer?, a8: UInt, a9: COpaquePointer?, a10: UInt, a11: COpaquePointer?, a12: COpaquePointer?, a13: COpaquePointer?, a14: COpaquePointer?, a15: COpaquePointer?, a16: COpaquePointer?, a17: COpaquePointer? -> implemented(self) { (it as ISCPSecureQuery3Impl).MakeDecision2(a0, a1, a2, a3, a4, a5, a6, a7, a8, a9, a10, a11, a12, a13, a14, a15, a16, a17) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISCPSecureQuery3Impl).GetRightsOnClearChannel(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer?, a5: UInt, a6: COpaquePointer?, a7: COpaquePointer?, a8: COpaquePointer?, a9: UInt, a10: COpaquePointer?, a11: UInt, a12: COpaquePointer?, a13: COpaquePointer?, a14: COpaquePointer?, a15: COpaquePointer?, a16: COpaquePointer?, a17: COpaquePointer? -> implemented(self) { (it as ISCPSecureQuery3Impl).MakeDecisionOnClearChannel(a0, a1, a2, a3, a4, a5, a6, a7, a8, a9, a10, a11, a12, a13, a14, a15, a16, a17) } },
            ))
        }
    }
}

private fun abiISCPSession_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt())

private fun abiISCPSession_4(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiISCPSession_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ISCPSession(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun BeginSession(pIDevice: CPointer<*>?, pCtx: CPointer<*>?, dwSizeCtx: UInt): Int = checkHresult(abiISCPSession_3(ptr, pIDevice, pCtx, dwSizeCtx))
    fun BeginSession(pIDevice: CValuesRef<*>?, pCtx: CValuesRef<*>?, dwSizeCtx: UInt): Int = memScoped { BeginSession(pIDevice?.getPointer(this), pCtx?.getPointer(this), dwSizeCtx) }
    fun EndSession(pCtx: CPointer<*>?, dwSizeCtx: UInt): Int = checkHresult(abiISCPSession_4(ptr, pCtx, dwSizeCtx))
    fun EndSession(pCtx: CValuesRef<*>?, dwSizeCtx: UInt): Int = memScoped { EndSession(pCtx?.getPointer(this), dwSizeCtx) }
    fun GetSecureQuery(ppSecureQuery: CPointer<*>?): Int = checkHresult(abiISCPSession_5(ptr, ppSecureQuery))
    fun GetSecureQuery(ppSecureQuery: CValuesRef<*>?): Int = memScoped { GetSecureQuery(ppSecureQuery?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x88a3e6edu, 0xeee4u, 0x4619u, 0xbbb3fd4fb62715d1uL)
    }
}

interface ISCPSessionImpl {
    fun BeginSession(pIDevice: COpaquePointer?, pCtx: COpaquePointer?, dwSizeCtx: UInt): Int
    fun EndSession(pCtx: COpaquePointer?, dwSizeCtx: UInt): Int
    fun GetSecureQuery(ppSecureQuery: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x88a3e6edu, 0xeee4u, 0x4619u, 0xbbb3fd4fb62715d1uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x88a3e6edu, 0xeee4u, 0x4619u, 0xbbb3fd4fb62715d1uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as ISCPSessionImpl).BeginSession(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as ISCPSessionImpl).EndSession(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISCPSessionImpl).GetSecureQuery(a0) } },
            ))
        }
    }
}

private fun abiIWMDMDevice_3(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIWMDMDevice_4(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIWMDMDevice_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMDMDevice_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMDMDevice_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWMDMDevice_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWMDMDevice_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMDMDevice_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMDMDevice_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMDMDevice_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiIWMDMDevice_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IWMDMDevice(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetName(pwszName: CPointer<*>?, nMaxChars: UInt): Int = checkHresult(abiIWMDMDevice_3(ptr, pwszName, nMaxChars))
    fun GetName(pwszName: CValuesRef<*>?, nMaxChars: UInt): Int = memScoped { GetName(pwszName?.getPointer(this), nMaxChars) }
    fun GetManufacturer(pwszName: CPointer<*>?, nMaxChars: UInt): Int = checkHresult(abiIWMDMDevice_4(ptr, pwszName, nMaxChars))
    fun GetManufacturer(pwszName: CValuesRef<*>?, nMaxChars: UInt): Int = memScoped { GetManufacturer(pwszName?.getPointer(this), nMaxChars) }
    fun GetVersion(pdwVersion: CPointer<*>?): Int = checkHresult(abiIWMDMDevice_5(ptr, pdwVersion))
    fun GetVersion(pdwVersion: CValuesRef<*>?): Int = memScoped { GetVersion(pdwVersion?.getPointer(this)) }
    fun GetType(pdwType: CPointer<*>?): Int = checkHresult(abiIWMDMDevice_6(ptr, pdwType))
    fun GetType(pdwType: CValuesRef<*>?): Int = memScoped { GetType(pdwType?.getPointer(this)) }
    fun GetSerialNumber(pSerialNumber: CPointer<*>?, abMac: CPointer<*>?): Int = checkHresult(abiIWMDMDevice_7(ptr, pSerialNumber, abMac))
    fun GetSerialNumber(pSerialNumber: CValuesRef<*>?, abMac: CValuesRef<*>?): Int = memScoped { GetSerialNumber(pSerialNumber?.getPointer(this), abMac?.getPointer(this)) }
    fun GetPowerSource(pdwPowerSource: CPointer<*>?, pdwPercentRemaining: CPointer<*>?): Int = checkHresult(abiIWMDMDevice_8(ptr, pdwPowerSource, pdwPercentRemaining))
    fun GetPowerSource(pdwPowerSource: CValuesRef<*>?, pdwPercentRemaining: CValuesRef<*>?): Int = memScoped { GetPowerSource(pdwPowerSource?.getPointer(this), pdwPercentRemaining?.getPointer(this)) }
    fun GetStatus(pdwStatus: CPointer<*>?): Int = checkHresult(abiIWMDMDevice_9(ptr, pdwStatus))
    fun GetStatus(pdwStatus: CValuesRef<*>?): Int = memScoped { GetStatus(pdwStatus?.getPointer(this)) }
    fun GetDeviceIcon(hIcon: CPointer<*>?): Int = checkHresult(abiIWMDMDevice_10(ptr, hIcon))
    fun GetDeviceIcon(hIcon: CValuesRef<*>?): Int = memScoped { GetDeviceIcon(hIcon?.getPointer(this)) }
    fun EnumStorage(ppEnumStorage: CPointer<*>?): Int = checkHresult(abiIWMDMDevice_11(ptr, ppEnumStorage))
    fun EnumStorage(ppEnumStorage: CValuesRef<*>?): Int = memScoped { EnumStorage(ppEnumStorage?.getPointer(this)) }
    fun GetFormatSupport(ppFormatEx: CPointer<*>?, pnFormatCount: CPointer<*>?, pppwszMimeType: CPointer<*>?, pnMimeTypeCount: CPointer<*>?): Int = checkHresult(abiIWMDMDevice_12(ptr, ppFormatEx, pnFormatCount, pppwszMimeType, pnMimeTypeCount))
    fun GetFormatSupport(ppFormatEx: CValuesRef<*>?, pnFormatCount: CValuesRef<*>?, pppwszMimeType: CValuesRef<*>?, pnMimeTypeCount: CValuesRef<*>?): Int = memScoped { GetFormatSupport(ppFormatEx?.getPointer(this), pnFormatCount?.getPointer(this), pppwszMimeType?.getPointer(this), pnMimeTypeCount?.getPointer(this)) }
    fun SendOpaqueCommand(pCommand: CPointer<*>?): Int = checkHresult(abiIWMDMDevice_13(ptr, pCommand))
    fun SendOpaqueCommand(pCommand: CValuesRef<*>?): Int = memScoped { SendOpaqueCommand(pCommand?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1dcb3a02u, 0x33edu, 0x11d3u, 0x847000c04f79dbc0uL)
    }
}

interface IWMDMDeviceImpl {
    fun GetName(pwszName: COpaquePointer?, nMaxChars: UInt): Int
    fun GetManufacturer(pwszName: COpaquePointer?, nMaxChars: UInt): Int
    fun GetVersion(pdwVersion: COpaquePointer?): Int
    fun GetType(pdwType: COpaquePointer?): Int
    fun GetSerialNumber(pSerialNumber: COpaquePointer?, abMac: COpaquePointer?): Int
    fun GetPowerSource(pdwPowerSource: COpaquePointer?, pdwPercentRemaining: COpaquePointer?): Int
    fun GetStatus(pdwStatus: COpaquePointer?): Int
    fun GetDeviceIcon(hIcon: COpaquePointer?): Int
    fun EnumStorage(ppEnumStorage: COpaquePointer?): Int
    fun GetFormatSupport(ppFormatEx: COpaquePointer?, pnFormatCount: COpaquePointer?, pppwszMimeType: COpaquePointer?, pnMimeTypeCount: COpaquePointer?): Int
    fun SendOpaqueCommand(pCommand: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1dcb3a02u, 0x33edu, 0x11d3u, 0x847000c04f79dbc0uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x1dcb3a02u, 0x33edu, 0x11d3u, 0x847000c04f79dbc0uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IWMDMDeviceImpl).GetName(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IWMDMDeviceImpl).GetManufacturer(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMDMDeviceImpl).GetVersion(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMDMDeviceImpl).GetType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMDMDeviceImpl).GetSerialNumber(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMDMDeviceImpl).GetPowerSource(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMDMDeviceImpl).GetStatus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMDMDeviceImpl).GetDeviceIcon(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMDMDeviceImpl).EnumStorage(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IWMDMDeviceImpl).GetFormatSupport(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMDMDeviceImpl).SendOpaqueCommand(a0) } },
            ))
        }
    }
}

private fun abiIWMDMDevice2_14(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWMDMDevice2_15(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?, a6: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Int, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), address(a3), address(a4), address(a5), address(a6))

private fun abiIWMDMDevice2_16(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIWMDMDevice2_17(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 17).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

open class IWMDMDevice2(ptr: COpaquePointer) : IWMDMDevice(ptr) {
    fun GetStorage(pszStorageName: CPointer<*>?, ppStorage: CPointer<*>?): Int = checkHresult(abiIWMDMDevice2_14(ptr, pszStorageName, ppStorage))
    fun GetStorage(pszStorageName: CValuesRef<*>?, ppStorage: CValuesRef<*>?): Int = memScoped { GetStorage(pszStorageName?.getPointer(this), ppStorage?.getPointer(this)) }
    fun GetFormatSupport2(dwFlags: UInt, ppAudioFormatEx: CPointer<*>?, pnAudioFormatCount: CPointer<*>?, ppVideoFormatEx: CPointer<*>?, pnVideoFormatCount: CPointer<*>?, ppFileType: CPointer<*>?, pnFileTypeCount: CPointer<*>?): Int = checkHresult(abiIWMDMDevice2_15(ptr, dwFlags, ppAudioFormatEx, pnAudioFormatCount, ppVideoFormatEx, pnVideoFormatCount, ppFileType, pnFileTypeCount))
    fun GetFormatSupport2(dwFlags: UInt, ppAudioFormatEx: CValuesRef<*>?, pnAudioFormatCount: CValuesRef<*>?, ppVideoFormatEx: CValuesRef<*>?, pnVideoFormatCount: CValuesRef<*>?, ppFileType: CValuesRef<*>?, pnFileTypeCount: CValuesRef<*>?): Int = memScoped { GetFormatSupport2(dwFlags, ppAudioFormatEx?.getPointer(this), pnAudioFormatCount?.getPointer(this), ppVideoFormatEx?.getPointer(this), pnVideoFormatCount?.getPointer(this), ppFileType?.getPointer(this), pnFileTypeCount?.getPointer(this)) }
    fun GetSpecifyPropertyPages(ppSpecifyPropPages: CPointer<*>?, pppUnknowns: CPointer<*>?, pcUnks: CPointer<*>?): Int = checkHresult(abiIWMDMDevice2_16(ptr, ppSpecifyPropPages, pppUnknowns, pcUnks))
    fun GetSpecifyPropertyPages(ppSpecifyPropPages: CValuesRef<*>?, pppUnknowns: CValuesRef<*>?, pcUnks: CValuesRef<*>?): Int = memScoped { GetSpecifyPropertyPages(ppSpecifyPropPages?.getPointer(this), pppUnknowns?.getPointer(this), pcUnks?.getPointer(this)) }
    fun GetCanonicalName(pwszPnPName: CPointer<*>?, nMaxChars: UInt): Int = checkHresult(abiIWMDMDevice2_17(ptr, pwszPnPName, nMaxChars))
    fun GetCanonicalName(pwszPnPName: CValuesRef<*>?, nMaxChars: UInt): Int = memScoped { GetCanonicalName(pwszPnPName?.getPointer(this), nMaxChars) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe34f3d37u, 0x9d67u, 0x4fc1u, 0x925262d28b2f8b55uL)
    }
}

interface IWMDMDevice2Impl : IWMDMDeviceImpl {
    fun GetStorage(pszStorageName: COpaquePointer?, ppStorage: COpaquePointer?): Int
    fun GetFormatSupport2(dwFlags: UInt, ppAudioFormatEx: COpaquePointer?, pnAudioFormatCount: COpaquePointer?, ppVideoFormatEx: COpaquePointer?, pnVideoFormatCount: COpaquePointer?, ppFileType: COpaquePointer?, pnFileTypeCount: COpaquePointer?): Int
    fun GetSpecifyPropertyPages(ppSpecifyPropPages: COpaquePointer?, pppUnknowns: COpaquePointer?, pcUnks: COpaquePointer?): Int
    fun GetCanonicalName(pwszPnPName: COpaquePointer?, nMaxChars: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe34f3d37u, 0x9d67u, 0x4fc1u, 0x925262d28b2f8b55uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xe34f3d37u, 0x9d67u, 0x4fc1u, 0x925262d28b2f8b55uL), guidOf(0x1dcb3a02u, 0x33edu, 0x11d3u, 0x847000c04f79dbc0uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IWMDMDevice2Impl).GetName(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IWMDMDevice2Impl).GetManufacturer(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMDMDevice2Impl).GetVersion(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMDMDevice2Impl).GetType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMDMDevice2Impl).GetSerialNumber(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMDMDevice2Impl).GetPowerSource(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMDMDevice2Impl).GetStatus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMDMDevice2Impl).GetDeviceIcon(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMDMDevice2Impl).EnumStorage(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IWMDMDevice2Impl).GetFormatSupport(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMDMDevice2Impl).SendOpaqueCommand(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMDMDevice2Impl).GetStorage(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as IWMDMDevice2Impl).GetFormatSupport2(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWMDMDevice2Impl).GetSpecifyPropertyPages(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IWMDMDevice2Impl).GetCanonicalName(a0, a1) } },
            ))
        }
    }
}

private fun abiIWMDMDevice3_18(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWMDMDevice3_19(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWMDMDevice3_20(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIWMDMDevice3_21(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Int, Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2.toInt(), address(a3), address(a4))

private fun abiIWMDMDevice3_22(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

open class IWMDMDevice3(ptr: COpaquePointer) : IWMDMDevice2(ptr) {
    fun GetProperty(pwszPropName: CPointer<*>?, pValue: CPointer<*>?): Int = checkHresult(abiIWMDMDevice3_18(ptr, pwszPropName, pValue))
    fun GetProperty(pwszPropName: CValuesRef<*>?, pValue: CValuesRef<*>?): Int = memScoped { GetProperty(pwszPropName?.getPointer(this), pValue?.getPointer(this)) }
    fun SetProperty(pwszPropName: CPointer<*>?, pValue: CPointer<*>?): Int = checkHresult(abiIWMDMDevice3_19(ptr, pwszPropName, pValue))
    fun SetProperty(pwszPropName: CValuesRef<*>?, pValue: CValuesRef<*>?): Int = memScoped { SetProperty(pwszPropName?.getPointer(this), pValue?.getPointer(this)) }
    fun GetFormatCapability(format: Int, pFormatSupport: CPointer<*>?): Int = checkHresult(abiIWMDMDevice3_20(ptr, format, pFormatSupport))
    fun GetFormatCapability(format: Int, pFormatSupport: CValuesRef<*>?): Int = memScoped { GetFormatCapability(format, pFormatSupport?.getPointer(this)) }
    fun DeviceIoControl(dwIoControlCode: UInt, lpInBuffer: CPointer<*>?, nInBufferSize: UInt, lpOutBuffer: CPointer<*>?, pnOutBufferSize: CPointer<*>?): Int = checkHresult(abiIWMDMDevice3_21(ptr, dwIoControlCode, lpInBuffer, nInBufferSize, lpOutBuffer, pnOutBufferSize))
    fun DeviceIoControl(dwIoControlCode: UInt, lpInBuffer: CValuesRef<*>?, nInBufferSize: UInt, lpOutBuffer: CValuesRef<*>?, pnOutBufferSize: CValuesRef<*>?): Int = memScoped { DeviceIoControl(dwIoControlCode, lpInBuffer?.getPointer(this), nInBufferSize, lpOutBuffer?.getPointer(this), pnOutBufferSize?.getPointer(this)) }
    fun FindStorage(findScope: Int, pwszUniqueID: CPointer<*>?, ppStorage: CPointer<*>?): Int = checkHresult(abiIWMDMDevice3_22(ptr, findScope, pwszUniqueID, ppStorage))
    fun FindStorage(findScope: Int, pwszUniqueID: CValuesRef<*>?, ppStorage: CValuesRef<*>?): Int = memScoped { FindStorage(findScope, pwszUniqueID?.getPointer(this), ppStorage?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6c03e4feu, 0x5dbu, 0x4ddau, 0x9e3c06233a6d5d65uL)
    }
}

interface IWMDMDevice3Impl : IWMDMDevice2Impl {
    fun GetProperty(pwszPropName: COpaquePointer?, pValue: COpaquePointer?): Int
    fun SetProperty(pwszPropName: COpaquePointer?, pValue: COpaquePointer?): Int
    fun GetFormatCapability(format: Int, pFormatSupport: COpaquePointer?): Int
    fun DeviceIoControl(dwIoControlCode: UInt, lpInBuffer: COpaquePointer?, nInBufferSize: UInt, lpOutBuffer: COpaquePointer?, pnOutBufferSize: COpaquePointer?): Int
    fun FindStorage(findScope: Int, pwszUniqueID: COpaquePointer?, ppStorage: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6c03e4feu, 0x5dbu, 0x4ddau, 0x9e3c06233a6d5d65uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x6c03e4feu, 0x5dbu, 0x4ddau, 0x9e3c06233a6d5d65uL), guidOf(0xe34f3d37u, 0x9d67u, 0x4fc1u, 0x925262d28b2f8b55uL), guidOf(0x1dcb3a02u, 0x33edu, 0x11d3u, 0x847000c04f79dbc0uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IWMDMDevice3Impl).GetName(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IWMDMDevice3Impl).GetManufacturer(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMDMDevice3Impl).GetVersion(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMDMDevice3Impl).GetType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMDMDevice3Impl).GetSerialNumber(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMDMDevice3Impl).GetPowerSource(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMDMDevice3Impl).GetStatus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMDMDevice3Impl).GetDeviceIcon(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMDMDevice3Impl).EnumStorage(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IWMDMDevice3Impl).GetFormatSupport(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMDMDevice3Impl).SendOpaqueCommand(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMDMDevice3Impl).GetStorage(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as IWMDMDevice3Impl).GetFormatSupport2(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWMDMDevice3Impl).GetSpecifyPropertyPages(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IWMDMDevice3Impl).GetCanonicalName(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMDMDevice3Impl).GetProperty(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMDMDevice3Impl).SetProperty(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IWMDMDevice3Impl).GetFormatCapability(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IWMDMDevice3Impl).DeviceIoControl(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWMDMDevice3Impl).FindStorage(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIWMDMDeviceControl_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMDMDeviceControl_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMDMDeviceControl_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWMDMDeviceControl_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMDMDeviceControl_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWMDMDeviceControl_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWMDMDeviceControl_9(self: COpaquePointer?): Int = method(self, 9).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWMDMDeviceControl_10(self: COpaquePointer?, a0: UInt, a1: Int): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1)

open class IWMDMDeviceControl(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetStatus(pdwStatus: CPointer<*>?): Int = checkHresult(abiIWMDMDeviceControl_3(ptr, pdwStatus))
    fun GetStatus(pdwStatus: CValuesRef<*>?): Int = memScoped { GetStatus(pdwStatus?.getPointer(this)) }
    fun GetCapabilities(pdwCapabilitiesMask: CPointer<*>?): Int = checkHresult(abiIWMDMDeviceControl_4(ptr, pdwCapabilitiesMask))
    fun GetCapabilities(pdwCapabilitiesMask: CValuesRef<*>?): Int = memScoped { GetCapabilities(pdwCapabilitiesMask?.getPointer(this)) }
    fun Play(): Int = checkHresult(abiIWMDMDeviceControl_5(ptr))
    fun Record(pFormat: CPointer<*>?): Int = checkHresult(abiIWMDMDeviceControl_6(ptr, pFormat))
    fun Record(pFormat: CValuesRef<*>?): Int = memScoped { Record(pFormat?.getPointer(this)) }
    fun Pause(): Int = checkHresult(abiIWMDMDeviceControl_7(ptr))
    fun Resume(): Int = checkHresult(abiIWMDMDeviceControl_8(ptr))
    fun Stop(): Int = checkHresult(abiIWMDMDeviceControl_9(ptr))
    fun Seek(fuMode: UInt, nOffset: Int): Int = checkHresult(abiIWMDMDeviceControl_10(ptr, fuMode, nOffset))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1dcb3a04u, 0x33edu, 0x11d3u, 0x847000c04f79dbc0uL)
    }
}

interface IWMDMDeviceControlImpl {
    fun GetStatus(pdwStatus: COpaquePointer?): Int
    fun GetCapabilities(pdwCapabilitiesMask: COpaquePointer?): Int
    fun Play(): Int
    fun Record(pFormat: COpaquePointer?): Int
    fun Pause(): Int
    fun Resume(): Int
    fun Stop(): Int
    fun Seek(fuMode: UInt, nOffset: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1dcb3a04u, 0x33edu, 0x11d3u, 0x847000c04f79dbc0uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x1dcb3a04u, 0x33edu, 0x11d3u, 0x847000c04f79dbc0uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMDMDeviceControlImpl).GetStatus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMDMDeviceControlImpl).GetCapabilities(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMDMDeviceControlImpl).Play() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMDMDeviceControlImpl).Record(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMDMDeviceControlImpl).Pause() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMDMDeviceControlImpl).Resume() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMDMDeviceControlImpl).Stop() } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: Int -> implemented(self) { (it as IWMDMDeviceControlImpl).Seek(a0, a1) } },
            ))
        }
    }
}

private fun abiIWMDMDeviceSession_3(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(self), a0, address(a1), a2.toInt())

private fun abiIWMDMDeviceSession_4(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(self), a0, address(a1), a2.toInt())

open class IWMDMDeviceSession(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun BeginSession(type: Int, pCtx: CPointer<*>?, dwSizeCtx: UInt): Int = checkHresult(abiIWMDMDeviceSession_3(ptr, type, pCtx, dwSizeCtx))
    fun BeginSession(type: Int, pCtx: CValuesRef<*>?, dwSizeCtx: UInt): Int = memScoped { BeginSession(type, pCtx?.getPointer(this), dwSizeCtx) }
    fun EndSession(type: Int, pCtx: CPointer<*>?, dwSizeCtx: UInt): Int = checkHresult(abiIWMDMDeviceSession_4(ptr, type, pCtx, dwSizeCtx))
    fun EndSession(type: Int, pCtx: CValuesRef<*>?, dwSizeCtx: UInt): Int = memScoped { EndSession(type, pCtx?.getPointer(this), dwSizeCtx) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x82af0a65u, 0x9d96u, 0x412cu, 0x83e53c43e4b06cc7uL)
    }
}

interface IWMDMDeviceSessionImpl {
    fun BeginSession(type: Int, pCtx: COpaquePointer?, dwSizeCtx: UInt): Int
    fun EndSession(type: Int, pCtx: COpaquePointer?, dwSizeCtx: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x82af0a65u, 0x9d96u, 0x412cu, 0x83e53c43e4b06cc7uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x82af0a65u, 0x9d96u, 0x412cu, 0x83e53c43e4b06cc7uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as IWMDMDeviceSessionImpl).BeginSession(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as IWMDMDeviceSessionImpl).EndSession(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIWMDMEnumDevice_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIWMDMEnumDevice_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIWMDMEnumDevice_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWMDMEnumDevice_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IWMDMEnumDevice(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Next(celt: UInt, ppDevice: CPointer<*>?, pceltFetched: CPointer<*>?): Int = checkHresult(abiIWMDMEnumDevice_3(ptr, celt, ppDevice, pceltFetched))
    fun Next(celt: UInt, ppDevice: CValuesRef<*>?, pceltFetched: CValuesRef<*>?): Int = memScoped { Next(celt, ppDevice?.getPointer(this), pceltFetched?.getPointer(this)) }
    fun Skip(celt: UInt, pceltFetched: CPointer<*>?): Int = checkHresult(abiIWMDMEnumDevice_4(ptr, celt, pceltFetched))
    fun Skip(celt: UInt, pceltFetched: CValuesRef<*>?): Int = memScoped { Skip(celt, pceltFetched?.getPointer(this)) }
    fun Reset(): Int = checkHresult(abiIWMDMEnumDevice_5(ptr))
    fun Clone(ppEnumDevice: CPointer<*>?): Int = checkHresult(abiIWMDMEnumDevice_6(ptr, ppEnumDevice))
    fun Clone(ppEnumDevice: CValuesRef<*>?): Int = memScoped { Clone(ppEnumDevice?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1dcb3a01u, 0x33edu, 0x11d3u, 0x847000c04f79dbc0uL)
    }
}

interface IWMDMEnumDeviceImpl {
    fun Next(celt: UInt, ppDevice: COpaquePointer?, pceltFetched: COpaquePointer?): Int
    fun Skip(celt: UInt, pceltFetched: COpaquePointer?): Int
    fun Reset(): Int
    fun Clone(ppEnumDevice: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1dcb3a01u, 0x33edu, 0x11d3u, 0x847000c04f79dbc0uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x1dcb3a01u, 0x33edu, 0x11d3u, 0x847000c04f79dbc0uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWMDMEnumDeviceImpl).Next(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IWMDMEnumDeviceImpl).Skip(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMDMEnumDeviceImpl).Reset() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMDMEnumDeviceImpl).Clone(a0) } },
            ))
        }
    }
}

private fun abiIWMDMEnumStorage_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIWMDMEnumStorage_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIWMDMEnumStorage_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWMDMEnumStorage_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IWMDMEnumStorage(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Next(celt: UInt, ppStorage: CPointer<*>?, pceltFetched: CPointer<*>?): Int = checkHresult(abiIWMDMEnumStorage_3(ptr, celt, ppStorage, pceltFetched))
    fun Next(celt: UInt, ppStorage: CValuesRef<*>?, pceltFetched: CValuesRef<*>?): Int = memScoped { Next(celt, ppStorage?.getPointer(this), pceltFetched?.getPointer(this)) }
    fun Skip(celt: UInt, pceltFetched: CPointer<*>?): Int = checkHresult(abiIWMDMEnumStorage_4(ptr, celt, pceltFetched))
    fun Skip(celt: UInt, pceltFetched: CValuesRef<*>?): Int = memScoped { Skip(celt, pceltFetched?.getPointer(this)) }
    fun Reset(): Int = checkHresult(abiIWMDMEnumStorage_5(ptr))
    fun Clone(ppEnumStorage: CPointer<*>?): Int = checkHresult(abiIWMDMEnumStorage_6(ptr, ppEnumStorage))
    fun Clone(ppEnumStorage: CValuesRef<*>?): Int = memScoped { Clone(ppEnumStorage?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1dcb3a05u, 0x33edu, 0x11d3u, 0x847000c04f79dbc0uL)
    }
}

interface IWMDMEnumStorageImpl {
    fun Next(celt: UInt, ppStorage: COpaquePointer?, pceltFetched: COpaquePointer?): Int
    fun Skip(celt: UInt, pceltFetched: COpaquePointer?): Int
    fun Reset(): Int
    fun Clone(ppEnumStorage: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1dcb3a05u, 0x33edu, 0x11d3u, 0x847000c04f79dbc0uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x1dcb3a05u, 0x33edu, 0x11d3u, 0x847000c04f79dbc0uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWMDMEnumStorageImpl).Next(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IWMDMEnumStorageImpl).Skip(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMDMEnumStorageImpl).Reset() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMDMEnumStorageImpl).Clone(a0) } },
            ))
        }
    }
}

private fun abiIWMDMLogger_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMDMLogger_4(self: COpaquePointer?, a0: Int): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIWMDMLogger_5(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIWMDMLogger_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMDMLogger_7(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIWMDMLogger_8(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: UInt): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long, Long, Int) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), a3.toInt())

private fun abiIWMDMLogger_9(self: COpaquePointer?): Int = method(self, 9).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWMDMLogger_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWMDMLogger_11(self: COpaquePointer?, a0: UInt, a1: UInt): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1.toInt())

open class IWMDMLogger(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun IsEnabled(pfEnabled: CPointer<*>?): Int = checkHresult(abiIWMDMLogger_3(ptr, pfEnabled))
    fun IsEnabled(pfEnabled: CValuesRef<*>?): Int = memScoped { IsEnabled(pfEnabled?.getPointer(this)) }
    fun Enable(fEnable: Int): Int = checkHresult(abiIWMDMLogger_4(ptr, fEnable))
    fun GetLogFileName(pszFilename: CPointer<*>?, nMaxChars: UInt): Int = checkHresult(abiIWMDMLogger_5(ptr, pszFilename, nMaxChars))
    fun GetLogFileName(pszFilename: CValuesRef<*>?, nMaxChars: UInt): Int = memScoped { GetLogFileName(pszFilename?.getPointer(this), nMaxChars) }
    fun SetLogFileName(pszFilename: CPointer<*>?): Int = checkHresult(abiIWMDMLogger_6(ptr, pszFilename))
    fun SetLogFileName(pszFilename: CValuesRef<*>?): Int = memScoped { SetLogFileName(pszFilename?.getPointer(this)) }
    fun LogString(dwFlags: UInt, pszSrcName: CPointer<*>?, pszLog: CPointer<*>?): Int = checkHresult(abiIWMDMLogger_7(ptr, dwFlags, pszSrcName, pszLog))
    fun LogString(dwFlags: UInt, pszSrcName: CValuesRef<*>?, pszLog: CValuesRef<*>?): Int = memScoped { LogString(dwFlags, pszSrcName?.getPointer(this), pszLog?.getPointer(this)) }
    fun LogDword(dwFlags: UInt, pszSrcName: CPointer<*>?, pszLogFormat: CPointer<*>?, dwLog: UInt): Int = checkHresult(abiIWMDMLogger_8(ptr, dwFlags, pszSrcName, pszLogFormat, dwLog))
    fun LogDword(dwFlags: UInt, pszSrcName: CValuesRef<*>?, pszLogFormat: CValuesRef<*>?, dwLog: UInt): Int = memScoped { LogDword(dwFlags, pszSrcName?.getPointer(this), pszLogFormat?.getPointer(this), dwLog) }
    fun Reset(): Int = checkHresult(abiIWMDMLogger_9(ptr))
    fun GetSizeParams(pdwMaxSize: CPointer<*>?, pdwShrinkToSize: CPointer<*>?): Int = checkHresult(abiIWMDMLogger_10(ptr, pdwMaxSize, pdwShrinkToSize))
    fun GetSizeParams(pdwMaxSize: CValuesRef<*>?, pdwShrinkToSize: CValuesRef<*>?): Int = memScoped { GetSizeParams(pdwMaxSize?.getPointer(this), pdwShrinkToSize?.getPointer(this)) }
    fun SetSizeParams(dwMaxSize: UInt, dwShrinkToSize: UInt): Int = checkHresult(abiIWMDMLogger_11(ptr, dwMaxSize, dwShrinkToSize))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x110a3200u, 0x5a79u, 0x11d3u, 0x8d78444553540000uL)
    }
}

interface IWMDMLoggerImpl {
    fun IsEnabled(pfEnabled: COpaquePointer?): Int
    fun Enable(fEnable: Int): Int
    fun GetLogFileName(pszFilename: COpaquePointer?, nMaxChars: UInt): Int
    fun SetLogFileName(pszFilename: COpaquePointer?): Int
    fun LogString(dwFlags: UInt, pszSrcName: COpaquePointer?, pszLog: COpaquePointer?): Int
    fun LogDword(dwFlags: UInt, pszSrcName: COpaquePointer?, pszLogFormat: COpaquePointer?, dwLog: UInt): Int
    fun Reset(): Int
    fun GetSizeParams(pdwMaxSize: COpaquePointer?, pdwShrinkToSize: COpaquePointer?): Int
    fun SetSizeParams(dwMaxSize: UInt, dwShrinkToSize: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x110a3200u, 0x5a79u, 0x11d3u, 0x8d78444553540000uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x110a3200u, 0x5a79u, 0x11d3u, 0x8d78444553540000uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMDMLoggerImpl).IsEnabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IWMDMLoggerImpl).Enable(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IWMDMLoggerImpl).GetLogFileName(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMDMLoggerImpl).SetLogFileName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWMDMLoggerImpl).LogString(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt -> implemented(self) { (it as IWMDMLoggerImpl).LogDword(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMDMLoggerImpl).Reset() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMDMLoggerImpl).GetSizeParams(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt -> implemented(self) { (it as IWMDMLoggerImpl).SetSizeParams(a0, a1) } },
            ))
        }
    }
}

private fun abiIWMDMMetaData_3(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?, a3: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long, Int) -> Int>>()!!(address(self), a0, address(a1), address(a2), a3.toInt())

private fun abiIWMDMMetaData_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiIWMDMMetaData_5(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), address(a3), address(a4))

private fun abiIWMDMMetaData_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IWMDMMetaData(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun AddItem(Type: Int, pwszTagName: CPointer<*>?, pValue: CPointer<*>?, iLength: UInt): Int = checkHresult(abiIWMDMMetaData_3(ptr, Type, pwszTagName, pValue, iLength))
    fun AddItem(Type: Int, pwszTagName: CValuesRef<*>?, pValue: CValuesRef<*>?, iLength: UInt): Int = memScoped { AddItem(Type, pwszTagName?.getPointer(this), pValue?.getPointer(this), iLength) }
    fun QueryByName(pwszTagName: CPointer<*>?, pType: CPointer<*>?, pValue: CPointer<*>?, pcbLength: CPointer<*>?): Int = checkHresult(abiIWMDMMetaData_4(ptr, pwszTagName, pType, pValue, pcbLength))
    fun QueryByName(pwszTagName: CValuesRef<*>?, pType: CValuesRef<*>?, pValue: CValuesRef<*>?, pcbLength: CValuesRef<*>?): Int = memScoped { QueryByName(pwszTagName?.getPointer(this), pType?.getPointer(this), pValue?.getPointer(this), pcbLength?.getPointer(this)) }
    fun QueryByIndex(iIndex: UInt, ppwszName: CPointer<*>?, pType: CPointer<*>?, ppValue: CPointer<*>?, pcbLength: CPointer<*>?): Int = checkHresult(abiIWMDMMetaData_5(ptr, iIndex, ppwszName, pType, ppValue, pcbLength))
    fun QueryByIndex(iIndex: UInt, ppwszName: CValuesRef<*>?, pType: CValuesRef<*>?, ppValue: CValuesRef<*>?, pcbLength: CValuesRef<*>?): Int = memScoped { QueryByIndex(iIndex, ppwszName?.getPointer(this), pType?.getPointer(this), ppValue?.getPointer(this), pcbLength?.getPointer(this)) }
    fun GetItemCount(iCount: CPointer<*>?): Int = checkHresult(abiIWMDMMetaData_6(ptr, iCount))
    fun GetItemCount(iCount: CValuesRef<*>?): Int = memScoped { GetItemCount(iCount?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xec3b0663u, 0x951u, 0x460au, 0x9a800dceed3c043cuL)
    }
}

interface IWMDMMetaDataImpl {
    fun AddItem(Type: Int, pwszTagName: COpaquePointer?, pValue: COpaquePointer?, iLength: UInt): Int
    fun QueryByName(pwszTagName: COpaquePointer?, pType: COpaquePointer?, pValue: COpaquePointer?, pcbLength: COpaquePointer?): Int
    fun QueryByIndex(iIndex: UInt, ppwszName: COpaquePointer?, pType: COpaquePointer?, ppValue: COpaquePointer?, pcbLength: COpaquePointer?): Int
    fun GetItemCount(iCount: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xec3b0663u, 0x951u, 0x460au, 0x9a800dceed3c043cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xec3b0663u, 0x951u, 0x460au, 0x9a800dceed3c043cuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt -> implemented(self) { (it as IWMDMMetaDataImpl).AddItem(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IWMDMMetaDataImpl).QueryByName(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IWMDMMetaDataImpl).QueryByIndex(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMDMMetaDataImpl).GetItemCount(a0) } },
            ))
        }
    }
}

private fun abiIWMDMNotification_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

open class IWMDMNotification(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun WMDMMessage(dwMessageType: UInt, pwszCanonicalName: CPointer<*>?): Int = checkHresult(abiIWMDMNotification_3(ptr, dwMessageType, pwszCanonicalName))
    fun WMDMMessage(dwMessageType: UInt, pwszCanonicalName: CValuesRef<*>?): Int = memScoped { WMDMMessage(dwMessageType, pwszCanonicalName?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3f5e95c0u, 0xf43u, 0x4ed4u, 0x93d2c89a45d59b81uL)
    }
}

interface IWMDMNotificationImpl {
    fun WMDMMessage(dwMessageType: UInt, pwszCanonicalName: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3f5e95c0u, 0xf43u, 0x4ed4u, 0x93d2c89a45d59b81uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3f5e95c0u, 0xf43u, 0x4ed4u, 0x93d2c89a45d59b81uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IWMDMNotificationImpl).WMDMMessage(a0, a1) } },
            ))
        }
    }
}

private fun abiIWMDMObjectInfo_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMDMObjectInfo_4(self: COpaquePointer?, a0: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIWMDMObjectInfo_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMDMObjectInfo_6(self: COpaquePointer?, a0: UInt): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIWMDMObjectInfo_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMDMObjectInfo_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMDMObjectInfo_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IWMDMObjectInfo(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetPlayLength(pdwLength: CPointer<*>?): Int = checkHresult(abiIWMDMObjectInfo_3(ptr, pdwLength))
    fun GetPlayLength(pdwLength: CValuesRef<*>?): Int = memScoped { GetPlayLength(pdwLength?.getPointer(this)) }
    fun SetPlayLength(dwLength: UInt): Int = checkHresult(abiIWMDMObjectInfo_4(ptr, dwLength))
    fun GetPlayOffset(pdwOffset: CPointer<*>?): Int = checkHresult(abiIWMDMObjectInfo_5(ptr, pdwOffset))
    fun GetPlayOffset(pdwOffset: CValuesRef<*>?): Int = memScoped { GetPlayOffset(pdwOffset?.getPointer(this)) }
    fun SetPlayOffset(dwOffset: UInt): Int = checkHresult(abiIWMDMObjectInfo_6(ptr, dwOffset))
    fun GetTotalLength(pdwLength: CPointer<*>?): Int = checkHresult(abiIWMDMObjectInfo_7(ptr, pdwLength))
    fun GetTotalLength(pdwLength: CValuesRef<*>?): Int = memScoped { GetTotalLength(pdwLength?.getPointer(this)) }
    fun GetLastPlayPosition(pdwLastPos: CPointer<*>?): Int = checkHresult(abiIWMDMObjectInfo_8(ptr, pdwLastPos))
    fun GetLastPlayPosition(pdwLastPos: CValuesRef<*>?): Int = memScoped { GetLastPlayPosition(pdwLastPos?.getPointer(this)) }
    fun GetLongestPlayPosition(pdwLongestPos: CPointer<*>?): Int = checkHresult(abiIWMDMObjectInfo_9(ptr, pdwLongestPos))
    fun GetLongestPlayPosition(pdwLongestPos: CValuesRef<*>?): Int = memScoped { GetLongestPlayPosition(pdwLongestPos?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1dcb3a09u, 0x33edu, 0x11d3u, 0x847000c04f79dbc0uL)
    }
}

interface IWMDMObjectInfoImpl {
    fun GetPlayLength(pdwLength: COpaquePointer?): Int
    fun SetPlayLength(dwLength: UInt): Int
    fun GetPlayOffset(pdwOffset: COpaquePointer?): Int
    fun SetPlayOffset(dwOffset: UInt): Int
    fun GetTotalLength(pdwLength: COpaquePointer?): Int
    fun GetLastPlayPosition(pdwLastPos: COpaquePointer?): Int
    fun GetLongestPlayPosition(pdwLongestPos: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1dcb3a09u, 0x33edu, 0x11d3u, 0x847000c04f79dbc0uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x1dcb3a09u, 0x33edu, 0x11d3u, 0x847000c04f79dbc0uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMDMObjectInfoImpl).GetPlayLength(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IWMDMObjectInfoImpl).SetPlayLength(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMDMObjectInfoImpl).GetPlayOffset(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IWMDMObjectInfoImpl).SetPlayOffset(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMDMObjectInfoImpl).GetTotalLength(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMDMObjectInfoImpl).GetLastPlayPosition(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMDMObjectInfoImpl).GetLongestPlayPosition(a0) } },
            ))
        }
    }
}

private fun abiIWMDMOperation_3(self: COpaquePointer?): Int = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWMDMOperation_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWMDMOperation_5(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIWMDMOperation_6(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIWMDMOperation_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWMDMOperation_8(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIWMDMOperation_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWMDMOperation_10(self: COpaquePointer?, a0: UInt, a1: UInt): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1.toInt())

private fun abiIWMDMOperation_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIWMDMOperation_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IWMDMOperation(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun BeginRead(): Int = checkHresult(abiIWMDMOperation_3(ptr))
    fun BeginWrite(): Int = checkHresult(abiIWMDMOperation_4(ptr))
    fun GetObjectName(pwszName: CPointer<*>?, nMaxChars: UInt): Int = checkHresult(abiIWMDMOperation_5(ptr, pwszName, nMaxChars))
    fun GetObjectName(pwszName: CValuesRef<*>?, nMaxChars: UInt): Int = memScoped { GetObjectName(pwszName?.getPointer(this), nMaxChars) }
    fun SetObjectName(pwszName: CPointer<*>?, nMaxChars: UInt): Int = checkHresult(abiIWMDMOperation_6(ptr, pwszName, nMaxChars))
    fun SetObjectName(pwszName: CValuesRef<*>?, nMaxChars: UInt): Int = memScoped { SetObjectName(pwszName?.getPointer(this), nMaxChars) }
    fun GetObjectAttributes(pdwAttributes: CPointer<*>?, pFormat: CPointer<*>?): Int = checkHresult(abiIWMDMOperation_7(ptr, pdwAttributes, pFormat))
    fun GetObjectAttributes(pdwAttributes: CValuesRef<*>?, pFormat: CValuesRef<*>?): Int = memScoped { GetObjectAttributes(pdwAttributes?.getPointer(this), pFormat?.getPointer(this)) }
    fun SetObjectAttributes(dwAttributes: UInt, pFormat: CPointer<*>?): Int = checkHresult(abiIWMDMOperation_8(ptr, dwAttributes, pFormat))
    fun SetObjectAttributes(dwAttributes: UInt, pFormat: CValuesRef<*>?): Int = memScoped { SetObjectAttributes(dwAttributes, pFormat?.getPointer(this)) }
    fun GetObjectTotalSize(pdwSize: CPointer<*>?, pdwSizeHigh: CPointer<*>?): Int = checkHresult(abiIWMDMOperation_9(ptr, pdwSize, pdwSizeHigh))
    fun GetObjectTotalSize(pdwSize: CValuesRef<*>?, pdwSizeHigh: CValuesRef<*>?): Int = memScoped { GetObjectTotalSize(pdwSize?.getPointer(this), pdwSizeHigh?.getPointer(this)) }
    fun SetObjectTotalSize(dwSize: UInt, dwSizeHigh: UInt): Int = checkHresult(abiIWMDMOperation_10(ptr, dwSize, dwSizeHigh))
    fun TransferObjectData(pData: CPointer<*>?, pdwSize: CPointer<*>?, abMac: CPointer<*>?): Int = checkHresult(abiIWMDMOperation_11(ptr, pData, pdwSize, abMac))
    fun TransferObjectData(pData: CValuesRef<*>?, pdwSize: CValuesRef<*>?, abMac: CValuesRef<*>?): Int = memScoped { TransferObjectData(pData?.getPointer(this), pdwSize?.getPointer(this), abMac?.getPointer(this)) }
    fun End(phCompletionCode: CPointer<*>?, pNewObject: CPointer<*>?): Int = checkHresult(abiIWMDMOperation_12(ptr, phCompletionCode, pNewObject))
    fun End(phCompletionCode: CValuesRef<*>?, pNewObject: CValuesRef<*>?): Int = memScoped { End(phCompletionCode?.getPointer(this), pNewObject?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1dcb3a0bu, 0x33edu, 0x11d3u, 0x847000c04f79dbc0uL)
    }
}

interface IWMDMOperationImpl {
    fun BeginRead(): Int
    fun BeginWrite(): Int
    fun GetObjectName(pwszName: COpaquePointer?, nMaxChars: UInt): Int
    fun SetObjectName(pwszName: COpaquePointer?, nMaxChars: UInt): Int
    fun GetObjectAttributes(pdwAttributes: COpaquePointer?, pFormat: COpaquePointer?): Int
    fun SetObjectAttributes(dwAttributes: UInt, pFormat: COpaquePointer?): Int
    fun GetObjectTotalSize(pdwSize: COpaquePointer?, pdwSizeHigh: COpaquePointer?): Int
    fun SetObjectTotalSize(dwSize: UInt, dwSizeHigh: UInt): Int
    fun TransferObjectData(pData: COpaquePointer?, pdwSize: COpaquePointer?, abMac: COpaquePointer?): Int
    fun End(phCompletionCode: COpaquePointer?, pNewObject: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1dcb3a0bu, 0x33edu, 0x11d3u, 0x847000c04f79dbc0uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x1dcb3a0bu, 0x33edu, 0x11d3u, 0x847000c04f79dbc0uL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMDMOperationImpl).BeginRead() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMDMOperationImpl).BeginWrite() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IWMDMOperationImpl).GetObjectName(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IWMDMOperationImpl).SetObjectName(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMDMOperationImpl).GetObjectAttributes(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IWMDMOperationImpl).SetObjectAttributes(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMDMOperationImpl).GetObjectTotalSize(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt -> implemented(self) { (it as IWMDMOperationImpl).SetObjectTotalSize(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWMDMOperationImpl).TransferObjectData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMDMOperationImpl).End(a0, a1) } },
            ))
        }
    }
}

private fun abiIWMDMOperation2_13(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2), address(a3))

private fun abiIWMDMOperation2_14(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

open class IWMDMOperation2(ptr: COpaquePointer) : IWMDMOperation(ptr) {
    fun SetObjectAttributes2(dwAttributes: UInt, dwAttributesEx: UInt, pFormat: CPointer<*>?, pVideoFormat: CPointer<*>?): Int = checkHresult(abiIWMDMOperation2_13(ptr, dwAttributes, dwAttributesEx, pFormat, pVideoFormat))
    fun SetObjectAttributes2(dwAttributes: UInt, dwAttributesEx: UInt, pFormat: CValuesRef<*>?, pVideoFormat: CValuesRef<*>?): Int = memScoped { SetObjectAttributes2(dwAttributes, dwAttributesEx, pFormat?.getPointer(this), pVideoFormat?.getPointer(this)) }
    fun GetObjectAttributes2(pdwAttributes: CPointer<*>?, pdwAttributesEx: CPointer<*>?, pAudioFormat: CPointer<*>?, pVideoFormat: CPointer<*>?): Int = checkHresult(abiIWMDMOperation2_14(ptr, pdwAttributes, pdwAttributesEx, pAudioFormat, pVideoFormat))
    fun GetObjectAttributes2(pdwAttributes: CValuesRef<*>?, pdwAttributesEx: CValuesRef<*>?, pAudioFormat: CValuesRef<*>?, pVideoFormat: CValuesRef<*>?): Int = memScoped { GetObjectAttributes2(pdwAttributes?.getPointer(this), pdwAttributesEx?.getPointer(this), pAudioFormat?.getPointer(this), pVideoFormat?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x33445b48u, 0x7df7u, 0x425cu, 0xad8f0fc6d82f9f75uL)
    }
}

interface IWMDMOperation2Impl : IWMDMOperationImpl {
    fun SetObjectAttributes2(dwAttributes: UInt, dwAttributesEx: UInt, pFormat: COpaquePointer?, pVideoFormat: COpaquePointer?): Int
    fun GetObjectAttributes2(pdwAttributes: COpaquePointer?, pdwAttributesEx: COpaquePointer?, pAudioFormat: COpaquePointer?, pVideoFormat: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x33445b48u, 0x7df7u, 0x425cu, 0xad8f0fc6d82f9f75uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x33445b48u, 0x7df7u, 0x425cu, 0xad8f0fc6d82f9f75uL), guidOf(0x1dcb3a0bu, 0x33edu, 0x11d3u, 0x847000c04f79dbc0uL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMDMOperation2Impl).BeginRead() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMDMOperation2Impl).BeginWrite() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IWMDMOperation2Impl).GetObjectName(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IWMDMOperation2Impl).SetObjectName(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMDMOperation2Impl).GetObjectAttributes(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IWMDMOperation2Impl).SetObjectAttributes(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMDMOperation2Impl).GetObjectTotalSize(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt -> implemented(self) { (it as IWMDMOperation2Impl).SetObjectTotalSize(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWMDMOperation2Impl).TransferObjectData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMDMOperation2Impl).End(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IWMDMOperation2Impl).SetObjectAttributes2(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IWMDMOperation2Impl).GetObjectAttributes2(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIWMDMOperation3_13(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IWMDMOperation3(ptr: COpaquePointer) : IWMDMOperation(ptr) {
    fun TransferObjectDataOnClearChannel(pData: CPointer<*>?, pdwSize: CPointer<*>?): Int = checkHresult(abiIWMDMOperation3_13(ptr, pData, pdwSize))
    fun TransferObjectDataOnClearChannel(pData: CValuesRef<*>?, pdwSize: CValuesRef<*>?): Int = memScoped { TransferObjectDataOnClearChannel(pData?.getPointer(this), pdwSize?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd1f9b46au, 0x9ca8u, 0x46d8u, 0x9d0f1ec9bae54919uL)
    }
}

interface IWMDMOperation3Impl : IWMDMOperationImpl {
    fun TransferObjectDataOnClearChannel(pData: COpaquePointer?, pdwSize: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd1f9b46au, 0x9ca8u, 0x46d8u, 0x9d0f1ec9bae54919uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd1f9b46au, 0x9ca8u, 0x46d8u, 0x9d0f1ec9bae54919uL), guidOf(0x1dcb3a0bu, 0x33edu, 0x11d3u, 0x847000c04f79dbc0uL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMDMOperation3Impl).BeginRead() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMDMOperation3Impl).BeginWrite() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IWMDMOperation3Impl).GetObjectName(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IWMDMOperation3Impl).SetObjectName(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMDMOperation3Impl).GetObjectAttributes(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IWMDMOperation3Impl).SetObjectAttributes(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMDMOperation3Impl).GetObjectTotalSize(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt -> implemented(self) { (it as IWMDMOperation3Impl).SetObjectTotalSize(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWMDMOperation3Impl).TransferObjectData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMDMOperation3Impl).End(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMDMOperation3Impl).TransferObjectDataOnClearChannel(a0, a1) } },
            ))
        }
    }
}

private fun abiIWMDMProgress_3(self: COpaquePointer?, a0: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIWMDMProgress_4(self: COpaquePointer?, a0: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIWMDMProgress_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IWMDMProgress(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Begin(dwEstimatedTicks: UInt): Int = checkHresult(abiIWMDMProgress_3(ptr, dwEstimatedTicks))
    fun Progress(dwTranspiredTicks: UInt): Int = checkHresult(abiIWMDMProgress_4(ptr, dwTranspiredTicks))
    fun End(): Int = checkHresult(abiIWMDMProgress_5(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1dcb3a0cu, 0x33edu, 0x11d3u, 0x847000c04f79dbc0uL)
    }
}

interface IWMDMProgressImpl {
    fun Begin(dwEstimatedTicks: UInt): Int
    fun Progress(dwTranspiredTicks: UInt): Int
    fun End(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1dcb3a0cu, 0x33edu, 0x11d3u, 0x847000c04f79dbc0uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x1dcb3a0cu, 0x33edu, 0x11d3u, 0x847000c04f79dbc0uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IWMDMProgressImpl).Begin(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IWMDMProgressImpl).Progress(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMDMProgressImpl).End() } },
            ))
        }
    }
}

private fun abiIWMDMProgress2_6(self: COpaquePointer?, a0: Int): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class IWMDMProgress2(ptr: COpaquePointer) : IWMDMProgress(ptr) {
    fun End2(hrCompletionCode: Int): Int = checkHresult(abiIWMDMProgress2_6(ptr, hrCompletionCode))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3a43f550u, 0xb383u, 0x4e92u, 0xb04ae6bbc660fefcuL)
    }
}

interface IWMDMProgress2Impl : IWMDMProgressImpl {
    fun End2(hrCompletionCode: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3a43f550u, 0xb383u, 0x4e92u, 0xb04ae6bbc660fefcuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3a43f550u, 0xb383u, 0x4e92u, 0xb04ae6bbc660fefcuL), guidOf(0x1dcb3a0cu, 0x33edu, 0x11d3u, 0x847000c04f79dbc0uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IWMDMProgress2Impl).Begin(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IWMDMProgress2Impl).Progress(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMDMProgress2Impl).End() } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IWMDMProgress2Impl).End2(a0) } },
            ))
        }
    }
}

private fun abiIWMDMProgress3_7(self: COpaquePointer?, a0: CValue<GUID>, a1: UInt, a2: CPointer<*>?): Int = memScoped { method(self, 7).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>()), a1.toInt(), address(a2)) }

private fun abiIWMDMProgress3_8(self: COpaquePointer?, a0: CValue<GUID>, a1: UInt, a2: CPointer<*>?): Int = memScoped { method(self, 8).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>()), a1.toInt(), address(a2)) }

private fun abiIWMDMProgress3_9(self: COpaquePointer?, a0: CValue<GUID>, a1: Int, a2: CPointer<*>?): Int = memScoped { method(self, 9).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>()), a1, address(a2)) }

open class IWMDMProgress3(ptr: COpaquePointer) : IWMDMProgress2(ptr) {
    fun Begin3(EventId: CValue<GUID>, dwEstimatedTicks: UInt, pContext: CPointer<*>?): Int = checkHresult(abiIWMDMProgress3_7(ptr, EventId, dwEstimatedTicks, pContext))
    fun Begin3(EventId: CValue<GUID>, dwEstimatedTicks: UInt, pContext: CValuesRef<*>?): Int = memScoped { Begin3(EventId, dwEstimatedTicks, pContext?.getPointer(this)) }
    fun Progress3(EventId: CValue<GUID>, dwTranspiredTicks: UInt, pContext: CPointer<*>?): Int = checkHresult(abiIWMDMProgress3_8(ptr, EventId, dwTranspiredTicks, pContext))
    fun Progress3(EventId: CValue<GUID>, dwTranspiredTicks: UInt, pContext: CValuesRef<*>?): Int = memScoped { Progress3(EventId, dwTranspiredTicks, pContext?.getPointer(this)) }
    fun End3(EventId: CValue<GUID>, hrCompletionCode: Int, pContext: CPointer<*>?): Int = checkHresult(abiIWMDMProgress3_9(ptr, EventId, hrCompletionCode, pContext))
    fun End3(EventId: CValue<GUID>, hrCompletionCode: Int, pContext: CValuesRef<*>?): Int = memScoped { End3(EventId, hrCompletionCode, pContext?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x21de01cbu, 0x3bb4u, 0x4929u, 0xb21a17af3f80f658uL)
    }
}

interface IWMDMProgress3Impl : IWMDMProgress2Impl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x21de01cbu, 0x3bb4u, 0x4929u, 0xb21a17af3f80f658uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x21de01cbu, 0x3bb4u, 0x4929u, 0xb21a17af3f80f658uL), guidOf(0x3a43f550u, 0xb383u, 0x4e92u, 0xb04ae6bbc660fefcuL), guidOf(0x1dcb3a0cu, 0x33edu, 0x11d3u, 0x847000c04f79dbc0uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IWMDMProgress3Impl).Begin(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IWMDMProgress3Impl).Progress(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMDMProgress3Impl).End() } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IWMDMProgress3Impl).End2(a0) } },
                null,
                null,
                null,
            ))
        }
    }
}

private fun abiIWMDMRevoked_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

open class IWMDMRevoked(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetRevocationURL(ppwszRevocationURL: CPointer<*>?, pdwBufferLen: CPointer<*>?, pdwRevokedBitFlag: CPointer<*>?): Int = checkHresult(abiIWMDMRevoked_3(ptr, ppwszRevocationURL, pdwBufferLen, pdwRevokedBitFlag))
    fun GetRevocationURL(ppwszRevocationURL: CValuesRef<*>?, pdwBufferLen: CValuesRef<*>?, pdwRevokedBitFlag: CValuesRef<*>?): Int = memScoped { GetRevocationURL(ppwszRevocationURL?.getPointer(this), pdwBufferLen?.getPointer(this), pdwRevokedBitFlag?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xebeccedbu, 0x88eeu, 0x4e55u, 0xb6a48d9f07d696aauL)
    }
}

interface IWMDMRevokedImpl {
    fun GetRevocationURL(ppwszRevocationURL: COpaquePointer?, pdwBufferLen: COpaquePointer?, pdwRevokedBitFlag: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xebeccedbu, 0x88eeu, 0x4e55u, 0xb6a48d9f07d696aauL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xebeccedbu, 0x88eeu, 0x4e55u, 0xb6a48d9f07d696aauL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWMDMRevokedImpl).GetRevocationURL(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIWMDMStorage_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIWMDMStorage_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMDMStorage_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWMDMStorage_6(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIWMDMStorage_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMDMStorage_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWMDMStorage_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIWMDMStorage_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMDMStorage_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IWMDMStorage(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetAttributes(dwAttributes: UInt, pFormat: CPointer<*>?): Int = checkHresult(abiIWMDMStorage_3(ptr, dwAttributes, pFormat))
    fun SetAttributes(dwAttributes: UInt, pFormat: CValuesRef<*>?): Int = memScoped { SetAttributes(dwAttributes, pFormat?.getPointer(this)) }
    fun GetStorageGlobals(ppStorageGlobals: CPointer<*>?): Int = checkHresult(abiIWMDMStorage_4(ptr, ppStorageGlobals))
    fun GetStorageGlobals(ppStorageGlobals: CValuesRef<*>?): Int = memScoped { GetStorageGlobals(ppStorageGlobals?.getPointer(this)) }
    fun GetAttributes(pdwAttributes: CPointer<*>?, pFormat: CPointer<*>?): Int = checkHresult(abiIWMDMStorage_5(ptr, pdwAttributes, pFormat))
    fun GetAttributes(pdwAttributes: CValuesRef<*>?, pFormat: CValuesRef<*>?): Int = memScoped { GetAttributes(pdwAttributes?.getPointer(this), pFormat?.getPointer(this)) }
    fun GetName(pwszName: CPointer<*>?, nMaxChars: UInt): Int = checkHresult(abiIWMDMStorage_6(ptr, pwszName, nMaxChars))
    fun GetName(pwszName: CValuesRef<*>?, nMaxChars: UInt): Int = memScoped { GetName(pwszName?.getPointer(this), nMaxChars) }
    fun GetDate(pDateTimeUTC: CPointer<*>?): Int = checkHresult(abiIWMDMStorage_7(ptr, pDateTimeUTC))
    fun GetDate(pDateTimeUTC: CValuesRef<*>?): Int = memScoped { GetDate(pDateTimeUTC?.getPointer(this)) }
    fun GetSize(pdwSizeLow: CPointer<*>?, pdwSizeHigh: CPointer<*>?): Int = checkHresult(abiIWMDMStorage_8(ptr, pdwSizeLow, pdwSizeHigh))
    fun GetSize(pdwSizeLow: CValuesRef<*>?, pdwSizeHigh: CValuesRef<*>?): Int = memScoped { GetSize(pdwSizeLow?.getPointer(this), pdwSizeHigh?.getPointer(this)) }
    fun GetRights(ppRights: CPointer<*>?, pnRightsCount: CPointer<*>?, abMac: CPointer<*>?): Int = checkHresult(abiIWMDMStorage_9(ptr, ppRights, pnRightsCount, abMac))
    fun GetRights(ppRights: CValuesRef<*>?, pnRightsCount: CValuesRef<*>?, abMac: CValuesRef<*>?): Int = memScoped { GetRights(ppRights?.getPointer(this), pnRightsCount?.getPointer(this), abMac?.getPointer(this)) }
    fun EnumStorage(pEnumStorage: CPointer<*>?): Int = checkHresult(abiIWMDMStorage_10(ptr, pEnumStorage))
    fun EnumStorage(pEnumStorage: CValuesRef<*>?): Int = memScoped { EnumStorage(pEnumStorage?.getPointer(this)) }
    fun SendOpaqueCommand(pCommand: CPointer<*>?): Int = checkHresult(abiIWMDMStorage_11(ptr, pCommand))
    fun SendOpaqueCommand(pCommand: CValuesRef<*>?): Int = memScoped { SendOpaqueCommand(pCommand?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1dcb3a06u, 0x33edu, 0x11d3u, 0x847000c04f79dbc0uL)
    }
}

interface IWMDMStorageImpl {
    fun SetAttributes(dwAttributes: UInt, pFormat: COpaquePointer?): Int
    fun GetStorageGlobals(ppStorageGlobals: COpaquePointer?): Int
    fun GetAttributes(pdwAttributes: COpaquePointer?, pFormat: COpaquePointer?): Int
    fun GetName(pwszName: COpaquePointer?, nMaxChars: UInt): Int
    fun GetDate(pDateTimeUTC: COpaquePointer?): Int
    fun GetSize(pdwSizeLow: COpaquePointer?, pdwSizeHigh: COpaquePointer?): Int
    fun GetRights(ppRights: COpaquePointer?, pnRightsCount: COpaquePointer?, abMac: COpaquePointer?): Int
    fun EnumStorage(pEnumStorage: COpaquePointer?): Int
    fun SendOpaqueCommand(pCommand: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1dcb3a06u, 0x33edu, 0x11d3u, 0x847000c04f79dbc0uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x1dcb3a06u, 0x33edu, 0x11d3u, 0x847000c04f79dbc0uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IWMDMStorageImpl).SetAttributes(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMDMStorageImpl).GetStorageGlobals(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMDMStorageImpl).GetAttributes(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IWMDMStorageImpl).GetName(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMDMStorageImpl).GetDate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMDMStorageImpl).GetSize(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWMDMStorageImpl).GetRights(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMDMStorageImpl).EnumStorage(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMDMStorageImpl).SendOpaqueCommand(a0) } },
            ))
        }
    }
}

private fun abiIWMDMStorage2_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWMDMStorage2_13(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2), address(a3))

private fun abiIWMDMStorage2_14(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

open class IWMDMStorage2(ptr: COpaquePointer) : IWMDMStorage(ptr) {
    fun GetStorage(pszStorageName: CPointer<*>?, ppStorage: CPointer<*>?): Int = checkHresult(abiIWMDMStorage2_12(ptr, pszStorageName, ppStorage))
    fun GetStorage(pszStorageName: CValuesRef<*>?, ppStorage: CValuesRef<*>?): Int = memScoped { GetStorage(pszStorageName?.getPointer(this), ppStorage?.getPointer(this)) }
    fun SetAttributes2(dwAttributes: UInt, dwAttributesEx: UInt, pFormat: CPointer<*>?, pVideoFormat: CPointer<*>?): Int = checkHresult(abiIWMDMStorage2_13(ptr, dwAttributes, dwAttributesEx, pFormat, pVideoFormat))
    fun SetAttributes2(dwAttributes: UInt, dwAttributesEx: UInt, pFormat: CValuesRef<*>?, pVideoFormat: CValuesRef<*>?): Int = memScoped { SetAttributes2(dwAttributes, dwAttributesEx, pFormat?.getPointer(this), pVideoFormat?.getPointer(this)) }
    fun GetAttributes2(pdwAttributes: CPointer<*>?, pdwAttributesEx: CPointer<*>?, pAudioFormat: CPointer<*>?, pVideoFormat: CPointer<*>?): Int = checkHresult(abiIWMDMStorage2_14(ptr, pdwAttributes, pdwAttributesEx, pAudioFormat, pVideoFormat))
    fun GetAttributes2(pdwAttributes: CValuesRef<*>?, pdwAttributesEx: CValuesRef<*>?, pAudioFormat: CValuesRef<*>?, pVideoFormat: CValuesRef<*>?): Int = memScoped { GetAttributes2(pdwAttributes?.getPointer(this), pdwAttributesEx?.getPointer(this), pAudioFormat?.getPointer(this), pVideoFormat?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1ed5a144u, 0x5cd5u, 0x4683u, 0x9eff72cbdb2d9533uL)
    }
}

interface IWMDMStorage2Impl : IWMDMStorageImpl {
    fun GetStorage(pszStorageName: COpaquePointer?, ppStorage: COpaquePointer?): Int
    fun SetAttributes2(dwAttributes: UInt, dwAttributesEx: UInt, pFormat: COpaquePointer?, pVideoFormat: COpaquePointer?): Int
    fun GetAttributes2(pdwAttributes: COpaquePointer?, pdwAttributesEx: COpaquePointer?, pAudioFormat: COpaquePointer?, pVideoFormat: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1ed5a144u, 0x5cd5u, 0x4683u, 0x9eff72cbdb2d9533uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x1ed5a144u, 0x5cd5u, 0x4683u, 0x9eff72cbdb2d9533uL), guidOf(0x1dcb3a06u, 0x33edu, 0x11d3u, 0x847000c04f79dbc0uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IWMDMStorage2Impl).SetAttributes(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMDMStorage2Impl).GetStorageGlobals(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMDMStorage2Impl).GetAttributes(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IWMDMStorage2Impl).GetName(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMDMStorage2Impl).GetDate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMDMStorage2Impl).GetSize(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWMDMStorage2Impl).GetRights(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMDMStorage2Impl).EnumStorage(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMDMStorage2Impl).SendOpaqueCommand(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMDMStorage2Impl).GetStorage(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IWMDMStorage2Impl).SetAttributes2(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IWMDMStorage2Impl).GetAttributes2(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIWMDMStorage3_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMDMStorage3_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMDMStorage3_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMDMStorage3_18(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

open class IWMDMStorage3(ptr: COpaquePointer) : IWMDMStorage2(ptr) {
    fun GetMetadata(ppMetadata: CPointer<*>?): Int = checkHresult(abiIWMDMStorage3_15(ptr, ppMetadata))
    fun GetMetadata(ppMetadata: CValuesRef<*>?): Int = memScoped { GetMetadata(ppMetadata?.getPointer(this)) }
    fun SetMetadata(pMetadata: CPointer<*>?): Int = checkHresult(abiIWMDMStorage3_16(ptr, pMetadata))
    fun SetMetadata(pMetadata: CValuesRef<*>?): Int = memScoped { SetMetadata(pMetadata?.getPointer(this)) }
    fun CreateEmptyMetadataObject(ppMetadata: CPointer<*>?): Int = checkHresult(abiIWMDMStorage3_17(ptr, ppMetadata))
    fun CreateEmptyMetadataObject(ppMetadata: CValuesRef<*>?): Int = memScoped { CreateEmptyMetadataObject(ppMetadata?.getPointer(this)) }
    fun SetEnumPreference(pMode: CPointer<*>?, nViews: UInt, pViews: CPointer<*>?): Int = checkHresult(abiIWMDMStorage3_18(ptr, pMode, nViews, pViews))
    fun SetEnumPreference(pMode: CValuesRef<*>?, nViews: UInt, pViews: CValuesRef<*>?): Int = memScoped { SetEnumPreference(pMode?.getPointer(this), nViews, pViews?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x97717eeau, 0x926au, 0x464eu, 0x96a4247b0216026euL)
    }
}

interface IWMDMStorage3Impl : IWMDMStorage2Impl {
    fun GetMetadata(ppMetadata: COpaquePointer?): Int
    fun SetMetadata(pMetadata: COpaquePointer?): Int
    fun CreateEmptyMetadataObject(ppMetadata: COpaquePointer?): Int
    fun SetEnumPreference(pMode: COpaquePointer?, nViews: UInt, pViews: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x97717eeau, 0x926au, 0x464eu, 0x96a4247b0216026euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x97717eeau, 0x926au, 0x464eu, 0x96a4247b0216026euL), guidOf(0x1ed5a144u, 0x5cd5u, 0x4683u, 0x9eff72cbdb2d9533uL), guidOf(0x1dcb3a06u, 0x33edu, 0x11d3u, 0x847000c04f79dbc0uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IWMDMStorage3Impl).SetAttributes(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMDMStorage3Impl).GetStorageGlobals(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMDMStorage3Impl).GetAttributes(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IWMDMStorage3Impl).GetName(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMDMStorage3Impl).GetDate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMDMStorage3Impl).GetSize(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWMDMStorage3Impl).GetRights(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMDMStorage3Impl).EnumStorage(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMDMStorage3Impl).SendOpaqueCommand(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMDMStorage3Impl).GetStorage(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IWMDMStorage3Impl).SetAttributes2(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IWMDMStorage3Impl).GetAttributes2(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMDMStorage3Impl).GetMetadata(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMDMStorage3Impl).SetMetadata(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMDMStorage3Impl).CreateEmptyMetadataObject(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IWMDMStorage3Impl).SetEnumPreference(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIWMDMStorage4_19(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIWMDMStorage4_20(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWMDMStorage4_21(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIWMDMStorage4_22(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIWMDMStorage4_23(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

private fun abiIWMDMStorage4_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IWMDMStorage4(ptr: COpaquePointer) : IWMDMStorage3(ptr) {
    fun SetReferences(dwRefs: UInt, ppIWMDMStorage: CPointer<*>?): Int = checkHresult(abiIWMDMStorage4_19(ptr, dwRefs, ppIWMDMStorage))
    fun SetReferences(dwRefs: UInt, ppIWMDMStorage: CValuesRef<*>?): Int = memScoped { SetReferences(dwRefs, ppIWMDMStorage?.getPointer(this)) }
    fun GetReferences(pdwRefs: CPointer<*>?, pppIWMDMStorage: CPointer<*>?): Int = checkHresult(abiIWMDMStorage4_20(ptr, pdwRefs, pppIWMDMStorage))
    fun GetReferences(pdwRefs: CValuesRef<*>?, pppIWMDMStorage: CValuesRef<*>?): Int = memScoped { GetReferences(pdwRefs?.getPointer(this), pppIWMDMStorage?.getPointer(this)) }
    fun GetRightsWithProgress(pIProgressCallback: CPointer<*>?, ppRights: CPointer<*>?, pnRightsCount: CPointer<*>?): Int = checkHresult(abiIWMDMStorage4_21(ptr, pIProgressCallback, ppRights, pnRightsCount))
    fun GetRightsWithProgress(pIProgressCallback: CValuesRef<*>?, ppRights: CValuesRef<*>?, pnRightsCount: CValuesRef<*>?): Int = memScoped { GetRightsWithProgress(pIProgressCallback?.getPointer(this), ppRights?.getPointer(this), pnRightsCount?.getPointer(this)) }
    fun GetSpecifiedMetadata(cProperties: UInt, ppwszPropNames: CPointer<*>?, ppMetadata: CPointer<*>?): Int = checkHresult(abiIWMDMStorage4_22(ptr, cProperties, ppwszPropNames, ppMetadata))
    fun GetSpecifiedMetadata(cProperties: UInt, ppwszPropNames: CValuesRef<*>?, ppMetadata: CValuesRef<*>?): Int = memScoped { GetSpecifiedMetadata(cProperties, ppwszPropNames?.getPointer(this), ppMetadata?.getPointer(this)) }
    fun FindStorage(findScope: Int, pwszUniqueID: CPointer<*>?, ppStorage: CPointer<*>?): Int = checkHresult(abiIWMDMStorage4_23(ptr, findScope, pwszUniqueID, ppStorage))
    fun FindStorage(findScope: Int, pwszUniqueID: CValuesRef<*>?, ppStorage: CValuesRef<*>?): Int = memScoped { FindStorage(findScope, pwszUniqueID?.getPointer(this), ppStorage?.getPointer(this)) }
    fun GetParent(ppStorage: CPointer<*>?): Int = checkHresult(abiIWMDMStorage4_24(ptr, ppStorage))
    fun GetParent(ppStorage: CValuesRef<*>?): Int = memScoped { GetParent(ppStorage?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc225bac5u, 0xa03au, 0x40b8u, 0x9a2391cf478c64a6uL)
    }
}

interface IWMDMStorage4Impl : IWMDMStorage3Impl {
    fun SetReferences(dwRefs: UInt, ppIWMDMStorage: COpaquePointer?): Int
    fun GetReferences(pdwRefs: COpaquePointer?, pppIWMDMStorage: COpaquePointer?): Int
    fun GetRightsWithProgress(pIProgressCallback: COpaquePointer?, ppRights: COpaquePointer?, pnRightsCount: COpaquePointer?): Int
    fun GetSpecifiedMetadata(cProperties: UInt, ppwszPropNames: COpaquePointer?, ppMetadata: COpaquePointer?): Int
    fun FindStorage(findScope: Int, pwszUniqueID: COpaquePointer?, ppStorage: COpaquePointer?): Int
    fun GetParent(ppStorage: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc225bac5u, 0xa03au, 0x40b8u, 0x9a2391cf478c64a6uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc225bac5u, 0xa03au, 0x40b8u, 0x9a2391cf478c64a6uL), guidOf(0x97717eeau, 0x926au, 0x464eu, 0x96a4247b0216026euL), guidOf(0x1ed5a144u, 0x5cd5u, 0x4683u, 0x9eff72cbdb2d9533uL), guidOf(0x1dcb3a06u, 0x33edu, 0x11d3u, 0x847000c04f79dbc0uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IWMDMStorage4Impl).SetAttributes(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMDMStorage4Impl).GetStorageGlobals(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMDMStorage4Impl).GetAttributes(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IWMDMStorage4Impl).GetName(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMDMStorage4Impl).GetDate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMDMStorage4Impl).GetSize(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWMDMStorage4Impl).GetRights(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMDMStorage4Impl).EnumStorage(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMDMStorage4Impl).SendOpaqueCommand(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMDMStorage4Impl).GetStorage(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IWMDMStorage4Impl).SetAttributes2(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IWMDMStorage4Impl).GetAttributes2(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMDMStorage4Impl).GetMetadata(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMDMStorage4Impl).SetMetadata(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMDMStorage4Impl).CreateEmptyMetadataObject(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IWMDMStorage4Impl).SetEnumPreference(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IWMDMStorage4Impl).SetReferences(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMDMStorage4Impl).GetReferences(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWMDMStorage4Impl).GetRightsWithProgress(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWMDMStorage4Impl).GetSpecifiedMetadata(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWMDMStorage4Impl).FindStorage(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMDMStorage4Impl).GetParent(a0) } },
            ))
        }
    }
}

private fun abiIWMDMStorageControl_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), address(a3), address(a4))

private fun abiIWMDMStorageControl_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIWMDMStorageControl_5(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIWMDMStorageControl_6(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), address(a3))

private fun abiIWMDMStorageControl_7(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

open class IWMDMStorageControl(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Insert(fuMode: UInt, pwszFile: CPointer<*>?, pOperation: CPointer<*>?, pProgress: CPointer<*>?, ppNewObject: CPointer<*>?): Int = checkHresult(abiIWMDMStorageControl_3(ptr, fuMode, pwszFile, pOperation, pProgress, ppNewObject))
    fun Insert(fuMode: UInt, pwszFile: CValuesRef<*>?, pOperation: CValuesRef<*>?, pProgress: CValuesRef<*>?, ppNewObject: CValuesRef<*>?): Int = memScoped { Insert(fuMode, pwszFile?.getPointer(this), pOperation?.getPointer(this), pProgress?.getPointer(this), ppNewObject?.getPointer(this)) }
    fun Delete(fuMode: UInt, pProgress: CPointer<*>?): Int = checkHresult(abiIWMDMStorageControl_4(ptr, fuMode, pProgress))
    fun Delete(fuMode: UInt, pProgress: CValuesRef<*>?): Int = memScoped { Delete(fuMode, pProgress?.getPointer(this)) }
    fun Rename(fuMode: UInt, pwszNewName: CPointer<*>?, pProgress: CPointer<*>?): Int = checkHresult(abiIWMDMStorageControl_5(ptr, fuMode, pwszNewName, pProgress))
    fun Rename(fuMode: UInt, pwszNewName: CValuesRef<*>?, pProgress: CValuesRef<*>?): Int = memScoped { Rename(fuMode, pwszNewName?.getPointer(this), pProgress?.getPointer(this)) }
    fun Read(fuMode: UInt, pwszFile: CPointer<*>?, pProgress: CPointer<*>?, pOperation: CPointer<*>?): Int = checkHresult(abiIWMDMStorageControl_6(ptr, fuMode, pwszFile, pProgress, pOperation))
    fun Read(fuMode: UInt, pwszFile: CValuesRef<*>?, pProgress: CValuesRef<*>?, pOperation: CValuesRef<*>?): Int = memScoped { Read(fuMode, pwszFile?.getPointer(this), pProgress?.getPointer(this), pOperation?.getPointer(this)) }
    fun Move(fuMode: UInt, pTargetObject: CPointer<*>?, pProgress: CPointer<*>?): Int = checkHresult(abiIWMDMStorageControl_7(ptr, fuMode, pTargetObject, pProgress))
    fun Move(fuMode: UInt, pTargetObject: CValuesRef<*>?, pProgress: CValuesRef<*>?): Int = memScoped { Move(fuMode, pTargetObject?.getPointer(this), pProgress?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1dcb3a08u, 0x33edu, 0x11d3u, 0x847000c04f79dbc0uL)
    }
}

interface IWMDMStorageControlImpl {
    fun Insert(fuMode: UInt, pwszFile: COpaquePointer?, pOperation: COpaquePointer?, pProgress: COpaquePointer?, ppNewObject: COpaquePointer?): Int
    fun Delete(fuMode: UInt, pProgress: COpaquePointer?): Int
    fun Rename(fuMode: UInt, pwszNewName: COpaquePointer?, pProgress: COpaquePointer?): Int
    fun Read(fuMode: UInt, pwszFile: COpaquePointer?, pProgress: COpaquePointer?, pOperation: COpaquePointer?): Int
    fun Move(fuMode: UInt, pTargetObject: COpaquePointer?, pProgress: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1dcb3a08u, 0x33edu, 0x11d3u, 0x847000c04f79dbc0uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x1dcb3a08u, 0x33edu, 0x11d3u, 0x847000c04f79dbc0uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IWMDMStorageControlImpl).Insert(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IWMDMStorageControlImpl).Delete(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWMDMStorageControlImpl).Rename(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IWMDMStorageControlImpl).Read(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWMDMStorageControlImpl).Move(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIWMDMStorageControl2_8(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?, a6: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), address(a3), address(a4), address(a5), address(a6))

open class IWMDMStorageControl2(ptr: COpaquePointer) : IWMDMStorageControl(ptr) {
    fun Insert2(fuMode: UInt, pwszFileSource: CPointer<*>?, pwszFileDest: CPointer<*>?, pOperation: CPointer<*>?, pProgress: CPointer<*>?, pUnknown: CPointer<*>?, ppNewObject: CPointer<*>?): Int = checkHresult(abiIWMDMStorageControl2_8(ptr, fuMode, pwszFileSource, pwszFileDest, pOperation, pProgress, pUnknown, ppNewObject))
    fun Insert2(fuMode: UInt, pwszFileSource: CValuesRef<*>?, pwszFileDest: CValuesRef<*>?, pOperation: CValuesRef<*>?, pProgress: CValuesRef<*>?, pUnknown: CValuesRef<*>?, ppNewObject: CValuesRef<*>?): Int = memScoped { Insert2(fuMode, pwszFileSource?.getPointer(this), pwszFileDest?.getPointer(this), pOperation?.getPointer(this), pProgress?.getPointer(this), pUnknown?.getPointer(this), ppNewObject?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x972c2e88u, 0xbd6cu, 0x4125u, 0x8e0984f837e637b6uL)
    }
}

interface IWMDMStorageControl2Impl : IWMDMStorageControlImpl {
    fun Insert2(fuMode: UInt, pwszFileSource: COpaquePointer?, pwszFileDest: COpaquePointer?, pOperation: COpaquePointer?, pProgress: COpaquePointer?, pUnknown: COpaquePointer?, ppNewObject: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x972c2e88u, 0xbd6cu, 0x4125u, 0x8e0984f837e637b6uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x972c2e88u, 0xbd6cu, 0x4125u, 0x8e0984f837e637b6uL), guidOf(0x1dcb3a08u, 0x33edu, 0x11d3u, 0x847000c04f79dbc0uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IWMDMStorageControl2Impl).Insert(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IWMDMStorageControl2Impl).Delete(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWMDMStorageControl2Impl).Rename(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IWMDMStorageControl2Impl).Read(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWMDMStorageControl2Impl).Move(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as IWMDMStorageControl2Impl).Insert2(a0, a1, a2, a3, a4, a5, a6) } },
            ))
        }
    }
}

private fun abiIWMDMStorageControl3_9(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?, a6: CPointer<*>?, a7: CPointer<*>?, a8: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Int, Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2), address(a3), address(a4), address(a5), address(a6), address(a7), address(a8))

open class IWMDMStorageControl3(ptr: COpaquePointer) : IWMDMStorageControl2(ptr) {
    fun Insert3(fuMode: UInt, fuType: UInt, pwszFileSource: CPointer<*>?, pwszFileDest: CPointer<*>?, pOperation: CPointer<*>?, pProgress: CPointer<*>?, pMetaData: CPointer<*>?, pUnknown: CPointer<*>?, ppNewObject: CPointer<*>?): Int = checkHresult(abiIWMDMStorageControl3_9(ptr, fuMode, fuType, pwszFileSource, pwszFileDest, pOperation, pProgress, pMetaData, pUnknown, ppNewObject))
    fun Insert3(fuMode: UInt, fuType: UInt, pwszFileSource: CValuesRef<*>?, pwszFileDest: CValuesRef<*>?, pOperation: CValuesRef<*>?, pProgress: CValuesRef<*>?, pMetaData: CValuesRef<*>?, pUnknown: CValuesRef<*>?, ppNewObject: CValuesRef<*>?): Int = memScoped { Insert3(fuMode, fuType, pwszFileSource?.getPointer(this), pwszFileDest?.getPointer(this), pOperation?.getPointer(this), pProgress?.getPointer(this), pMetaData?.getPointer(this), pUnknown?.getPointer(this), ppNewObject?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb3266365u, 0xd4f3u, 0x4696u, 0x8d53bd27ec60993auL)
    }
}

interface IWMDMStorageControl3Impl : IWMDMStorageControl2Impl {
    fun Insert3(fuMode: UInt, fuType: UInt, pwszFileSource: COpaquePointer?, pwszFileDest: COpaquePointer?, pOperation: COpaquePointer?, pProgress: COpaquePointer?, pMetaData: COpaquePointer?, pUnknown: COpaquePointer?, ppNewObject: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb3266365u, 0xd4f3u, 0x4696u, 0x8d53bd27ec60993auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb3266365u, 0xd4f3u, 0x4696u, 0x8d53bd27ec60993auL), guidOf(0x972c2e88u, 0xbd6cu, 0x4125u, 0x8e0984f837e637b6uL), guidOf(0x1dcb3a08u, 0x33edu, 0x11d3u, 0x847000c04f79dbc0uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IWMDMStorageControl3Impl).Insert(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IWMDMStorageControl3Impl).Delete(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWMDMStorageControl3Impl).Rename(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IWMDMStorageControl3Impl).Read(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWMDMStorageControl3Impl).Move(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as IWMDMStorageControl3Impl).Insert2(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer?, a8: COpaquePointer? -> implemented(self) { (it as IWMDMStorageControl3Impl).Insert3(a0, a1, a2, a3, a4, a5, a6, a7, a8) } },
            ))
        }
    }
}

private fun abiIWMDMStorageGlobals_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMDMStorageGlobals_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWMDMStorageGlobals_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWMDMStorageGlobals_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWMDMStorageGlobals_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWMDMStorageGlobals_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMDMStorageGlobals_9(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

open class IWMDMStorageGlobals(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetCapabilities(pdwCapabilities: CPointer<*>?): Int = checkHresult(abiIWMDMStorageGlobals_3(ptr, pdwCapabilities))
    fun GetCapabilities(pdwCapabilities: CValuesRef<*>?): Int = memScoped { GetCapabilities(pdwCapabilities?.getPointer(this)) }
    fun GetSerialNumber(pSerialNum: CPointer<*>?, abMac: CPointer<*>?): Int = checkHresult(abiIWMDMStorageGlobals_4(ptr, pSerialNum, abMac))
    fun GetSerialNumber(pSerialNum: CValuesRef<*>?, abMac: CValuesRef<*>?): Int = memScoped { GetSerialNumber(pSerialNum?.getPointer(this), abMac?.getPointer(this)) }
    fun GetTotalSize(pdwTotalSizeLow: CPointer<*>?, pdwTotalSizeHigh: CPointer<*>?): Int = checkHresult(abiIWMDMStorageGlobals_5(ptr, pdwTotalSizeLow, pdwTotalSizeHigh))
    fun GetTotalSize(pdwTotalSizeLow: CValuesRef<*>?, pdwTotalSizeHigh: CValuesRef<*>?): Int = memScoped { GetTotalSize(pdwTotalSizeLow?.getPointer(this), pdwTotalSizeHigh?.getPointer(this)) }
    fun GetTotalFree(pdwFreeLow: CPointer<*>?, pdwFreeHigh: CPointer<*>?): Int = checkHresult(abiIWMDMStorageGlobals_6(ptr, pdwFreeLow, pdwFreeHigh))
    fun GetTotalFree(pdwFreeLow: CValuesRef<*>?, pdwFreeHigh: CValuesRef<*>?): Int = memScoped { GetTotalFree(pdwFreeLow?.getPointer(this), pdwFreeHigh?.getPointer(this)) }
    fun GetTotalBad(pdwBadLow: CPointer<*>?, pdwBadHigh: CPointer<*>?): Int = checkHresult(abiIWMDMStorageGlobals_7(ptr, pdwBadLow, pdwBadHigh))
    fun GetTotalBad(pdwBadLow: CValuesRef<*>?, pdwBadHigh: CValuesRef<*>?): Int = memScoped { GetTotalBad(pdwBadLow?.getPointer(this), pdwBadHigh?.getPointer(this)) }
    fun GetStatus(pdwStatus: CPointer<*>?): Int = checkHresult(abiIWMDMStorageGlobals_8(ptr, pdwStatus))
    fun GetStatus(pdwStatus: CValuesRef<*>?): Int = memScoped { GetStatus(pdwStatus?.getPointer(this)) }
    fun Initialize(fuMode: UInt, pProgress: CPointer<*>?): Int = checkHresult(abiIWMDMStorageGlobals_9(ptr, fuMode, pProgress))
    fun Initialize(fuMode: UInt, pProgress: CValuesRef<*>?): Int = memScoped { Initialize(fuMode, pProgress?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1dcb3a07u, 0x33edu, 0x11d3u, 0x847000c04f79dbc0uL)
    }
}

interface IWMDMStorageGlobalsImpl {
    fun GetCapabilities(pdwCapabilities: COpaquePointer?): Int
    fun GetSerialNumber(pSerialNum: COpaquePointer?, abMac: COpaquePointer?): Int
    fun GetTotalSize(pdwTotalSizeLow: COpaquePointer?, pdwTotalSizeHigh: COpaquePointer?): Int
    fun GetTotalFree(pdwFreeLow: COpaquePointer?, pdwFreeHigh: COpaquePointer?): Int
    fun GetTotalBad(pdwBadLow: COpaquePointer?, pdwBadHigh: COpaquePointer?): Int
    fun GetStatus(pdwStatus: COpaquePointer?): Int
    fun Initialize(fuMode: UInt, pProgress: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1dcb3a07u, 0x33edu, 0x11d3u, 0x847000c04f79dbc0uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x1dcb3a07u, 0x33edu, 0x11d3u, 0x847000c04f79dbc0uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMDMStorageGlobalsImpl).GetCapabilities(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMDMStorageGlobalsImpl).GetSerialNumber(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMDMStorageGlobalsImpl).GetTotalSize(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMDMStorageGlobalsImpl).GetTotalFree(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMDMStorageGlobalsImpl).GetTotalBad(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMDMStorageGlobalsImpl).GetStatus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IWMDMStorageGlobalsImpl).Initialize(a0, a1) } },
            ))
        }
    }
}

private fun abiIWMDeviceManager_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMDeviceManager_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMDeviceManager_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IWMDeviceManager(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetRevision(pdwRevision: CPointer<*>?): Int = checkHresult(abiIWMDeviceManager_3(ptr, pdwRevision))
    fun GetRevision(pdwRevision: CValuesRef<*>?): Int = memScoped { GetRevision(pdwRevision?.getPointer(this)) }
    fun GetDeviceCount(pdwCount: CPointer<*>?): Int = checkHresult(abiIWMDeviceManager_4(ptr, pdwCount))
    fun GetDeviceCount(pdwCount: CValuesRef<*>?): Int = memScoped { GetDeviceCount(pdwCount?.getPointer(this)) }
    fun EnumDevices(ppEnumDevice: CPointer<*>?): Int = checkHresult(abiIWMDeviceManager_5(ptr, ppEnumDevice))
    fun EnumDevices(ppEnumDevice: CValuesRef<*>?): Int = memScoped { EnumDevices(ppEnumDevice?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1dcb3a00u, 0x33edu, 0x11d3u, 0x847000c04f79dbc0uL)
    }
}

interface IWMDeviceManagerImpl {
    fun GetRevision(pdwRevision: COpaquePointer?): Int
    fun GetDeviceCount(pdwCount: COpaquePointer?): Int
    fun EnumDevices(ppEnumDevice: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1dcb3a00u, 0x33edu, 0x11d3u, 0x847000c04f79dbc0uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x1dcb3a00u, 0x33edu, 0x11d3u, 0x847000c04f79dbc0uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMDeviceManagerImpl).GetRevision(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMDeviceManagerImpl).GetDeviceCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMDeviceManagerImpl).EnumDevices(a0) } },
            ))
        }
    }
}

private fun abiIWMDeviceManager2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWMDeviceManager2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMDeviceManager2_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IWMDeviceManager2(ptr: COpaquePointer) : IWMDeviceManager(ptr) {
    fun GetDeviceFromCanonicalName(pwszCanonicalName: CPointer<*>?, ppDevice: CPointer<*>?): Int = checkHresult(abiIWMDeviceManager2_6(ptr, pwszCanonicalName, ppDevice))
    fun GetDeviceFromCanonicalName(pwszCanonicalName: CValuesRef<*>?, ppDevice: CValuesRef<*>?): Int = memScoped { GetDeviceFromCanonicalName(pwszCanonicalName?.getPointer(this), ppDevice?.getPointer(this)) }
    fun EnumDevices2(ppEnumDevice: CPointer<*>?): Int = checkHresult(abiIWMDeviceManager2_7(ptr, ppEnumDevice))
    fun EnumDevices2(ppEnumDevice: CValuesRef<*>?): Int = memScoped { EnumDevices2(ppEnumDevice?.getPointer(this)) }
    fun Reinitialize(): Int = checkHresult(abiIWMDeviceManager2_8(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x923e5249u, 0x8731u, 0x4c5bu, 0x9b1cb8b60b6e46afuL)
    }
}

interface IWMDeviceManager2Impl : IWMDeviceManagerImpl {
    fun GetDeviceFromCanonicalName(pwszCanonicalName: COpaquePointer?, ppDevice: COpaquePointer?): Int
    fun EnumDevices2(ppEnumDevice: COpaquePointer?): Int
    fun Reinitialize(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x923e5249u, 0x8731u, 0x4c5bu, 0x9b1cb8b60b6e46afuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x923e5249u, 0x8731u, 0x4c5bu, 0x9b1cb8b60b6e46afuL), guidOf(0x1dcb3a00u, 0x33edu, 0x11d3u, 0x847000c04f79dbc0uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMDeviceManager2Impl).GetRevision(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMDeviceManager2Impl).GetDeviceCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMDeviceManager2Impl).EnumDevices(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMDeviceManager2Impl).GetDeviceFromCanonicalName(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMDeviceManager2Impl).EnumDevices2(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMDeviceManager2Impl).Reinitialize() } },
            ))
        }
    }
}

private fun abiIWMDeviceManager3_9(self: COpaquePointer?, a0: UInt): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class IWMDeviceManager3(ptr: COpaquePointer) : IWMDeviceManager2(ptr) {
    fun SetDeviceEnumPreference(dwEnumPref: UInt): Int = checkHresult(abiIWMDeviceManager3_9(ptr, dwEnumPref))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xaf185c41u, 0x100du, 0x46edu, 0xbe2e9ce8c44594efuL)
    }
}

interface IWMDeviceManager3Impl : IWMDeviceManager2Impl {
    fun SetDeviceEnumPreference(dwEnumPref: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xaf185c41u, 0x100du, 0x46edu, 0xbe2e9ce8c44594efuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xaf185c41u, 0x100du, 0x46edu, 0xbe2e9ce8c44594efuL), guidOf(0x923e5249u, 0x8731u, 0x4c5bu, 0x9b1cb8b60b6e46afuL), guidOf(0x1dcb3a00u, 0x33edu, 0x11d3u, 0x847000c04f79dbc0uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMDeviceManager3Impl).GetRevision(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMDeviceManager3Impl).GetDeviceCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMDeviceManager3Impl).EnumDevices(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMDeviceManager3Impl).GetDeviceFromCanonicalName(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMDeviceManager3Impl).EnumDevices2(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMDeviceManager3Impl).Reinitialize() } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IWMDeviceManager3Impl).SetDeviceEnumPreference(a0) } },
            ))
        }
    }
}

class MACINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 4)

    var fUsed: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val abMacState: CPointer<UByteVar> get() = arrayMemberAt(4L)
}

class MTP_COMMAND_DATA_IN(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(35, 1)

    var OpCode: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var NumParams: UInt
        get() = memberAt<UIntVar>(2L).value
        set(value) {
            memberAt<UIntVar>(2L).value = value
        }
    val Params: CPointer<UIntVar> get() = arrayMemberAt(6L)
    var NextPhase: UInt
        get() = memberAt<UIntVar>(26L).value
        set(value) {
            memberAt<UIntVar>(26L).value = value
        }
    var CommandWriteDataSize: UInt
        get() = memberAt<UIntVar>(30L).value
        set(value) {
            memberAt<UIntVar>(30L).value = value
        }
    val CommandWriteData: CPointer<UByteVar> get() = arrayMemberAt(34L)
}

class MTP_COMMAND_DATA_OUT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(31, 1)

    var ResponseCode: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var NumParams: UInt
        get() = memberAt<UIntVar>(2L).value
        set(value) {
            memberAt<UIntVar>(2L).value = value
        }
    val Params: CPointer<UIntVar> get() = arrayMemberAt(6L)
    var CommandReadDataSize: UInt
        get() = memberAt<UIntVar>(26L).value
        set(value) {
            memberAt<UIntVar>(26L).value = value
        }
    val CommandReadData: CPointer<UByteVar> get() = arrayMemberAt(30L)
}

val MediaDevMgr: CValue<GUID> get() = guidOf(0x25baad81u, 0x3560u, 0x11d3u, 0x847100c04f79dbc0uL)

val MediaDevMgrClassFactory: CValue<GUID> get() = guidOf(0x50040c1du, 0xbdbfu, 0x4924u, 0xb873f14d6c5bfd66uL)

class OPAQUECOMMAND(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    val guidCommand: GUID get() = memberAt(0L)
    var dwDataLen: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var pData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    val abMAC: CPointer<UByteVar> get() = arrayMemberAt(32L)
}

class WMDMDATETIME(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 2)

    var wYear: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var wMonth: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var wDay: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    var wHour: UShort
        get() = memberAt<UShortVar>(6L).value
        set(value) {
            memberAt<UShortVar>(6L).value = value
        }
    var wMinute: UShort
        get() = memberAt<UShortVar>(8L).value
        set(value) {
            memberAt<UShortVar>(8L).value = value
        }
    var wSecond: UShort
        get() = memberAt<UShortVar>(10L).value
        set(value) {
            memberAt<UShortVar>(10L).value = value
        }
}

class WMDMDetermineMaxPropStringLen(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 2)

    val sz001: CPointer<UShortVar> get() = arrayMemberAt(0L)
    val sz002: CPointer<UShortVar> get() = arrayMemberAt(0L)
    val sz003: CPointer<UShortVar> get() = arrayMemberAt(0L)
    val sz004: CPointer<UShortVar> get() = arrayMemberAt(0L)
    val sz005: CPointer<UShortVar> get() = arrayMemberAt(0L)
    val sz006: CPointer<UShortVar> get() = arrayMemberAt(0L)
    val sz007: CPointer<UShortVar> get() = arrayMemberAt(0L)
    val sz008: CPointer<UShortVar> get() = arrayMemberAt(0L)
    val sz009: CPointer<UShortVar> get() = arrayMemberAt(0L)
    val sz010: CPointer<UShortVar> get() = arrayMemberAt(0L)
    val sz011: CPointer<UShortVar> get() = arrayMemberAt(0L)
    val sz012: CPointer<UShortVar> get() = arrayMemberAt(0L)
    val sz013: CPointer<UShortVar> get() = arrayMemberAt(0L)
    val sz014: CPointer<UShortVar> get() = arrayMemberAt(0L)
    val sz015: CPointer<UShortVar> get() = arrayMemberAt(0L)
    val sz016: CPointer<UShortVar> get() = arrayMemberAt(0L)
    val sz017: CPointer<UShortVar> get() = arrayMemberAt(0L)
    val sz018: CPointer<UShortVar> get() = arrayMemberAt(0L)
    val sz019: CPointer<UShortVar> get() = arrayMemberAt(0L)
    val sz020: CPointer<UShortVar> get() = arrayMemberAt(0L)
    val sz021: CPointer<UShortVar> get() = arrayMemberAt(0L)
    val sz022: CPointer<UShortVar> get() = arrayMemberAt(0L)
    val sz023: CPointer<UShortVar> get() = arrayMemberAt(0L)
    val sz024: CPointer<UShortVar> get() = arrayMemberAt(0L)
    val sz025: CPointer<UShortVar> get() = arrayMemberAt(0L)
    val sz026: CPointer<UShortVar> get() = arrayMemberAt(0L)
    val sz027: CPointer<UShortVar> get() = arrayMemberAt(0L)
    val sz028: CPointer<UShortVar> get() = arrayMemberAt(0L)
    val sz029: CPointer<UShortVar> get() = arrayMemberAt(0L)
    val sz030: CPointer<UShortVar> get() = arrayMemberAt(0L)
    val sz031: CPointer<UShortVar> get() = arrayMemberAt(0L)
    val sz032: CPointer<UShortVar> get() = arrayMemberAt(0L)
    val sz033: CPointer<UShortVar> get() = arrayMemberAt(0L)
    val sz034: CPointer<UShortVar> get() = arrayMemberAt(0L)
    val sz035: CPointer<UShortVar> get() = arrayMemberAt(0L)
    val sz036: CPointer<UShortVar> get() = arrayMemberAt(0L)
    val sz037: CPointer<UShortVar> get() = arrayMemberAt(0L)
    val sz041: CPointer<UShortVar> get() = arrayMemberAt(0L)
    val sz043: CPointer<UShortVar> get() = arrayMemberAt(0L)
    val sz044: CPointer<UShortVar> get() = arrayMemberAt(0L)
    val sz045: CPointer<UShortVar> get() = arrayMemberAt(0L)
    val sz046: CPointer<UShortVar> get() = arrayMemberAt(0L)
    val sz047: CPointer<UShortVar> get() = arrayMemberAt(0L)
    val sz048: CPointer<UShortVar> get() = arrayMemberAt(0L)
    val sz049: CPointer<UShortVar> get() = arrayMemberAt(0L)
    val sz050: CPointer<UShortVar> get() = arrayMemberAt(0L)
    val sz051: CPointer<UShortVar> get() = arrayMemberAt(0L)
    val sz052: CPointer<UShortVar> get() = arrayMemberAt(0L)
    val sz053: CPointer<UShortVar> get() = arrayMemberAt(0L)
    val sz054: CPointer<UShortVar> get() = arrayMemberAt(0L)
    val sz055: CPointer<UShortVar> get() = arrayMemberAt(0L)
    val sz056: CPointer<UShortVar> get() = arrayMemberAt(0L)
    val sz057: CPointer<UShortVar> get() = arrayMemberAt(0L)
    val sz058: CPointer<UShortVar> get() = arrayMemberAt(0L)
    val sz059: CPointer<UShortVar> get() = arrayMemberAt(0L)
    val sz060: CPointer<UShortVar> get() = arrayMemberAt(0L)
    val sz061: CPointer<UShortVar> get() = arrayMemberAt(0L)
    val sz062: CPointer<UShortVar> get() = arrayMemberAt(0L)
    val sz063: CPointer<UShortVar> get() = arrayMemberAt(0L)
    val sz064: CPointer<UShortVar> get() = arrayMemberAt(0L)
    val sz065: CPointer<UShortVar> get() = arrayMemberAt(0L)
    val sz066: CPointer<UShortVar> get() = arrayMemberAt(0L)
    val sz067: CPointer<UShortVar> get() = arrayMemberAt(0L)
    val sz068: CPointer<UShortVar> get() = arrayMemberAt(0L)
    val sz069: CPointer<UShortVar> get() = arrayMemberAt(0L)
    val sz070: CPointer<UShortVar> get() = arrayMemberAt(0L)
    val sz071: CPointer<UShortVar> get() = arrayMemberAt(0L)
    val sz072: CPointer<UShortVar> get() = arrayMemberAt(0L)
    val sz073: CPointer<UShortVar> get() = arrayMemberAt(0L)
    val sz074: CPointer<UShortVar> get() = arrayMemberAt(0L)
    val sz075: CPointer<UShortVar> get() = arrayMemberAt(0L)
    val sz076: CPointer<UShortVar> get() = arrayMemberAt(0L)
    val sz077: CPointer<UShortVar> get() = arrayMemberAt(0L)
    val sz078: CPointer<UShortVar> get() = arrayMemberAt(0L)
    val sz079: CPointer<UShortVar> get() = arrayMemberAt(0L)
    val sz080: CPointer<UShortVar> get() = arrayMemberAt(0L)
    val sz081: CPointer<UShortVar> get() = arrayMemberAt(0L)
    val sz082: CPointer<UShortVar> get() = arrayMemberAt(0L)
    val sz083: CPointer<UShortVar> get() = arrayMemberAt(0L)
    val sz084: CPointer<UShortVar> get() = arrayMemberAt(0L)
    val sz085: CPointer<UShortVar> get() = arrayMemberAt(0L)
    val sz086: CPointer<UShortVar> get() = arrayMemberAt(0L)
}

val WMDMDevice: CValue<GUID> get() = guidOf(0x807b3cdfu, 0x357au, 0x11d3u, 0x847100c04f79dbc0uL)

val WMDMDeviceEnum: CValue<GUID> get() = guidOf(0x430e35afu, 0x3971u, 0x11d3u, 0x847400c04f79dbc0uL)

class WMDMID(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(140, 4)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwVendorID: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val pID: CPointer<UByteVar> get() = arrayMemberAt(8L)
    var SerialNumberLength: UInt
        get() = memberAt<UIntVar>(136L).value
        set(value) {
            memberAt<UIntVar>(136L).value = value
        }
}

val WMDMLogger: CValue<GUID> get() = guidOf(0x110a3202u, 0x5a79u, 0x11d3u, 0x8d78444553540000uL)

typealias WMDMMessage = Int

const val WMDM_MSG_DEVICE_ARRIVAL: Int = 0

const val WMDM_MSG_DEVICE_REMOVAL: Int = 1

const val WMDM_MSG_MEDIA_ARRIVAL: Int = 2

const val WMDM_MSG_MEDIA_REMOVAL: Int = 3

class WMDMMetadataView(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var pwszViewName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var nDepth: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var ppwszTags: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class WMDMRIGHTS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(36, 4)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwContentType: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var fuFlags: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var fuRights: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var dwAppSec: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var dwPlaybackCount: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    val ExpirationDate: WMDMDATETIME get() = memberAt(24L)
}

val WMDMStorage: CValue<GUID> get() = guidOf(0x807b3ce0u, 0x357au, 0x11d3u, 0x847100c04f79dbc0uL)

val WMDMStorageEnum: CValue<GUID> get() = guidOf(0xeb401a3bu, 0x3af7u, 0x11d3u, 0x847400c04f79dbc0uL)

val WMDMStorageGlobal: CValue<GUID> get() = guidOf(0x807b3ce1u, 0x357au, 0x11d3u, 0x847100c04f79dbc0uL)

typealias WMDM_ENUM_PROP_VALID_VALUES_FORM = Int

const val WMDM_ENUM_PROP_VALID_VALUES_ANY: Int = 0

const val WMDM_ENUM_PROP_VALID_VALUES_RANGE: Int = 1

const val WMDM_ENUM_PROP_VALID_VALUES_ENUM: Int = 2

typealias WMDM_FIND_SCOPE = Int

const val WMDM_FIND_SCOPE_GLOBAL: Int = 0

const val WMDM_FIND_SCOPE_IMMEDIATE_CHILDREN: Int = 1

typealias WMDM_FORMATCODE = Int

const val WMDM_FORMATCODE_NOTUSED: Int = 0

const val WMDM_FORMATCODE_ALLIMAGES: Int = -1

const val WMDM_FORMATCODE_UNDEFINED: Int = 12288

const val WMDM_FORMATCODE_ASSOCIATION: Int = 12289

const val WMDM_FORMATCODE_SCRIPT: Int = 12290

const val WMDM_FORMATCODE_EXECUTABLE: Int = 12291

const val WMDM_FORMATCODE_TEXT: Int = 12292

const val WMDM_FORMATCODE_HTML: Int = 12293

const val WMDM_FORMATCODE_DPOF: Int = 12294

const val WMDM_FORMATCODE_AIFF: Int = 12295

const val WMDM_FORMATCODE_WAVE: Int = 12296

const val WMDM_FORMATCODE_MP3: Int = 12297

const val WMDM_FORMATCODE_AVI: Int = 12298

const val WMDM_FORMATCODE_MPEG: Int = 12299

const val WMDM_FORMATCODE_ASF: Int = 12300

const val WMDM_FORMATCODE_RESERVED_FIRST: Int = 12301

const val WMDM_FORMATCODE_RESERVED_LAST: Int = 14335

const val WMDM_FORMATCODE_IMAGE_UNDEFINED: Int = 14336

const val WMDM_FORMATCODE_IMAGE_EXIF: Int = 14337

const val WMDM_FORMATCODE_IMAGE_TIFFEP: Int = 14338

const val WMDM_FORMATCODE_IMAGE_FLASHPIX: Int = 14339

const val WMDM_FORMATCODE_IMAGE_BMP: Int = 14340

const val WMDM_FORMATCODE_IMAGE_CIFF: Int = 14341

const val WMDM_FORMATCODE_IMAGE_GIF: Int = 14343

const val WMDM_FORMATCODE_IMAGE_JFIF: Int = 14344

const val WMDM_FORMATCODE_IMAGE_PCD: Int = 14345

const val WMDM_FORMATCODE_IMAGE_PICT: Int = 14346

const val WMDM_FORMATCODE_IMAGE_PNG: Int = 14347

const val WMDM_FORMATCODE_IMAGE_TIFF: Int = 14349

const val WMDM_FORMATCODE_IMAGE_TIFFIT: Int = 14350

const val WMDM_FORMATCODE_IMAGE_JP2: Int = 14351

const val WMDM_FORMATCODE_IMAGE_JPX: Int = 14352

const val WMDM_FORMATCODE_IMAGE_RESERVED_FIRST: Int = 14353

const val WMDM_FORMATCODE_IMAGE_RESERVED_LAST: Int = 16383

const val WMDM_FORMATCODE_UNDEFINEDFIRMWARE: Int = 47106

const val WMDM_FORMATCODE_WBMP: Int = 47107

const val WMDM_FORMATCODE_JPEGXR: Int = 47108

const val WMDM_FORMATCODE_WINDOWSIMAGEFORMAT: Int = 47233

const val WMDM_FORMATCODE_UNDEFINEDAUDIO: Int = 47360

const val WMDM_FORMATCODE_WMA: Int = 47361

const val WMDM_FORMATCODE_OGG: Int = 47362

const val WMDM_FORMATCODE_AAC: Int = 47363

const val WMDM_FORMATCODE_AUDIBLE: Int = 47364

const val WMDM_FORMATCODE_FLAC: Int = 47366

const val WMDM_FORMATCODE_QCELP: Int = 47367

const val WMDM_FORMATCODE_AMR: Int = 47368

const val WMDM_FORMATCODE_UNDEFINEDVIDEO: Int = 47488

const val WMDM_FORMATCODE_WMV: Int = 47489

const val WMDM_FORMATCODE_MP4: Int = 47490

const val WMDM_FORMATCODE_MP2: Int = 47491

const val WMDM_FORMATCODE_3GP: Int = 47492

const val WMDM_FORMATCODE_3G2: Int = 47493

const val WMDM_FORMATCODE_AVCHD: Int = 47494

const val WMDM_FORMATCODE_ATSCTS: Int = 47495

const val WMDM_FORMATCODE_DVBTS: Int = 47496

const val WMDM_FORMATCODE_MKV: Int = 47497

const val WMDM_FORMATCODE_MKA: Int = 47498

const val WMDM_FORMATCODE_MK3D: Int = 47499

const val WMDM_FORMATCODE_UNDEFINEDCOLLECTION: Int = 47616

const val WMDM_FORMATCODE_ABSTRACTMULTIMEDIAALBUM: Int = 47617

const val WMDM_FORMATCODE_ABSTRACTIMAGEALBUM: Int = 47618

const val WMDM_FORMATCODE_ABSTRACTAUDIOALBUM: Int = 47619

const val WMDM_FORMATCODE_ABSTRACTVIDEOALBUM: Int = 47620

const val WMDM_FORMATCODE_ABSTRACTAUDIOVIDEOPLAYLIST: Int = 47621

const val WMDM_FORMATCODE_ABSTRACTCONTACTGROUP: Int = 47622

const val WMDM_FORMATCODE_ABSTRACTMESSAGEFOLDER: Int = 47623

const val WMDM_FORMATCODE_ABSTRACTCHAPTEREDPRODUCTION: Int = 47624

const val WMDM_FORMATCODE_MEDIA_CAST: Int = 47627

const val WMDM_FORMATCODE_WPLPLAYLIST: Int = 47632

const val WMDM_FORMATCODE_M3UPLAYLIST: Int = 47633

const val WMDM_FORMATCODE_MPLPLAYLIST: Int = 47634

const val WMDM_FORMATCODE_ASXPLAYLIST: Int = 47635

const val WMDM_FORMATCODE_PLSPLAYLIST: Int = 47636

const val WMDM_FORMATCODE_UNDEFINEDDOCUMENT: Int = 47744

const val WMDM_FORMATCODE_ABSTRACTDOCUMENT: Int = 47745

const val WMDM_FORMATCODE_XMLDOCUMENT: Int = 47746

const val WMDM_FORMATCODE_MICROSOFTWORDDOCUMENT: Int = 47747

const val WMDM_FORMATCODE_MHTCOMPILEDHTMLDOCUMENT: Int = 47748

const val WMDM_FORMATCODE_MICROSOFTEXCELSPREADSHEET: Int = 47749

const val WMDM_FORMATCODE_MICROSOFTPOWERPOINTDOCUMENT: Int = 47750

const val WMDM_FORMATCODE_UNDEFINEDMESSAGE: Int = 47872

const val WMDM_FORMATCODE_ABSTRACTMESSAGE: Int = 47873

const val WMDM_FORMATCODE_UNDEFINEDCONTACT: Int = 48000

const val WMDM_FORMATCODE_ABSTRACTCONTACT: Int = 48001

const val WMDM_FORMATCODE_VCARD2: Int = 48002

const val WMDM_FORMATCODE_VCARD3: Int = 48003

const val WMDM_FORMATCODE_UNDEFINEDCALENDARITEM: Int = 48640

const val WMDM_FORMATCODE_ABSTRACTCALENDARITEM: Int = 48641

const val WMDM_FORMATCODE_VCALENDAR1: Int = 48642

const val WMDM_FORMATCODE_VCALENDAR2: Int = 48643

const val WMDM_FORMATCODE_UNDEFINEDWINDOWSEXECUTABLE: Int = 48768

const val WMDM_FORMATCODE_M4A: Int = 1297101889

const val WMDM_FORMATCODE_3GPA: Int = 860311617

const val WMDM_FORMATCODE_3G2A: Int = 860303937

const val WMDM_FORMATCODE_SECTION: Int = 48770

class WMDM_FORMAT_CAPABILITY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var nPropConfig: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pConfigs: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class WMDM_PROP_CONFIG(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var nPreference: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var nPropDesc: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var pPropDesc: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class WMDM_PROP_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(88, 8)

    class _ValidValues_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(72, 8)

        val ValidValuesRange: WMDM_PROP_VALUES_RANGE get() = memberAt(0L)
        val EnumeratedValidValues: WMDM_PROP_VALUES_ENUM get() = memberAt(0L)
    }

    var pwszPropName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var ValidValuesForm: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    val ValidValues: _ValidValues_e__Union get() = memberAt(16L)
}

class WMDM_PROP_VALUES_ENUM(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var cEnumValues: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pValues: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class WMDM_PROP_VALUES_RANGE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    val rangeMin: windows.win32.system.com.structuredstorage.PROPVARIANT get() = memberAt(0L)
    val rangeMax: windows.win32.system.com.structuredstorage.PROPVARIANT get() = memberAt(24L)
    val rangeStep: windows.win32.system.com.structuredstorage.PROPVARIANT get() = memberAt(48L)
}

typealias WMDM_SESSION_TYPE = Int

const val WMDM_SESSION_NONE: Int = 0

const val WMDM_SESSION_TRANSFER_TO_DEVICE: Int = 1

const val WMDM_SESSION_TRANSFER_FROM_DEVICE: Int = 16

const val WMDM_SESSION_DELETE: Int = 256

const val WMDM_SESSION_CUSTOM: Int = 4096

typealias WMDM_STORAGE_ENUM_MODE = Int

const val ENUM_MODE_RAW: Int = 0

const val ENUM_MODE_USE_DEVICE_PREF: Int = 1

const val ENUM_MODE_METADATA_VIEWS: Int = 2

typealias WMDM_TAG_DATATYPE = Int

const val WMDM_TYPE_DWORD: Int = 0

const val WMDM_TYPE_STRING: Int = 1

const val WMDM_TYPE_BINARY: Int = 2

const val WMDM_TYPE_BOOL: Int = 3

const val WMDM_TYPE_QWORD: Int = 4

const val WMDM_TYPE_WORD: Int = 5

const val WMDM_TYPE_GUID: Int = 6

const val WMDM_TYPE_DATE: Int = 7

class WMFILECAPABILITIES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var pwszMimeType: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var dwReserved: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

