@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.media.windowsmediaformat

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(11)

class AM_WMT_EVENT_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var hrStatus: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var pData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

const val WMT_VIDEOIMAGE_SAMPLE_INPUT_FRAME: UInt = 0x1u

const val WMT_VIDEOIMAGE_SAMPLE_OUTPUT_FRAME: UInt = 0x2u

const val WMT_VIDEOIMAGE_SAMPLE_USES_CURRENT_INPUT_FRAME: UInt = 0x4u

const val WMT_VIDEOIMAGE_SAMPLE_USES_PREVIOUS_INPUT_FRAME: UInt = 0x8u

const val WMT_VIDEOIMAGE_SAMPLE_MOTION: UInt = 0x1u

const val WMT_VIDEOIMAGE_SAMPLE_ROTATION: UInt = 0x2u

const val WMT_VIDEOIMAGE_SAMPLE_BLENDING: UInt = 0x4u

const val WMT_VIDEOIMAGE_SAMPLE_ADV_BLENDING: UInt = 0x8u

const val WMT_VIDEOIMAGE_INTEGER_DENOMINATOR: Int = 65536

const val WMT_VIDEOIMAGE_MAGIC_NUMBER: UInt = 0x1d4a45f2u

const val WMT_VIDEOIMAGE_MAGIC_NUMBER_2: UInt = 0x1d4a45f3u

const val WMT_VIDEOIMAGE_TRANSITION_BOW_TIE: UInt = 0xbu

const val WMT_VIDEOIMAGE_TRANSITION_CIRCLE: UInt = 0xcu

const val WMT_VIDEOIMAGE_TRANSITION_CROSS_FADE: UInt = 0xdu

const val WMT_VIDEOIMAGE_TRANSITION_DIAGONAL: UInt = 0xeu

const val WMT_VIDEOIMAGE_TRANSITION_DIAMOND: UInt = 0xfu

const val WMT_VIDEOIMAGE_TRANSITION_FADE_TO_COLOR: UInt = 0x10u

const val WMT_VIDEOIMAGE_TRANSITION_FILLED_V: UInt = 0x11u

const val WMT_VIDEOIMAGE_TRANSITION_FLIP: UInt = 0x12u

const val WMT_VIDEOIMAGE_TRANSITION_INSET: UInt = 0x13u

const val WMT_VIDEOIMAGE_TRANSITION_IRIS: UInt = 0x14u

const val WMT_VIDEOIMAGE_TRANSITION_PAGE_ROLL: UInt = 0x15u

const val WMT_VIDEOIMAGE_TRANSITION_RECTANGLE: UInt = 0x17u

const val WMT_VIDEOIMAGE_TRANSITION_REVEAL: UInt = 0x18u

const val WMT_VIDEOIMAGE_TRANSITION_SLIDE: UInt = 0x1bu

const val WMT_VIDEOIMAGE_TRANSITION_SPLIT: UInt = 0x1du

const val WMT_VIDEOIMAGE_TRANSITION_STAR: UInt = 0x1eu

const val WMT_VIDEOIMAGE_TRANSITION_WHEEL: UInt = 0x1fu

const val WM_SampleExtension_ContentType_Size: UInt = 0x1u

const val WM_SampleExtension_PixelAspectRatio_Size: UInt = 0x2u

const val WM_SampleExtension_Timecode_Size: UInt = 0xeu

const val WM_SampleExtension_SampleDuration_Size: UInt = 0x2u

const val WM_SampleExtension_ChromaLocation_Size: UInt = 0x1u

const val WM_SampleExtension_ColorSpaceInfo_Size: UInt = 0x3u

const val WM_CT_REPEAT_FIRST_FIELD: UInt = 0x10u

const val WM_CT_BOTTOM_FIELD_FIRST: UInt = 0x20u

const val WM_CT_TOP_FIELD_FIRST: UInt = 0x40u

const val WM_CT_INTERLACED: UInt = 0x80u

const val WM_CL_INTERLACED420: UInt = 0x0u

const val WM_CL_PROGRESSIVE420: UInt = 0x1u

const val WM_MAX_VIDEO_STREAMS: UInt = 0x3fu

const val WM_MAX_STREAMS: UInt = 0x3fu

const val WMDRM_IMPORT_INIT_STRUCT_DEFINED: UInt = 0x1u

const val DRM_OPL_TYPES: UInt = 0x1u

const val g_dwWMSpecialAttributes: UInt = 0x14u

const val g_wszWMDuration: String = "Duration"

const val g_wszWMBitrate: String = "Bitrate"

const val g_wszWMSeekable: String = "Seekable"

const val g_wszWMStridable: String = "Stridable"

const val g_wszWMBroadcast: String = "Broadcast"

const val g_wszWMProtected: String = "Is_Protected"

const val g_wszWMTrusted: String = "Is_Trusted"

const val g_wszWMSignature_Name: String = "Signature_Name"

const val g_wszWMHasAudio: String = "HasAudio"

const val g_wszWMHasImage: String = "HasImage"

const val g_wszWMHasScript: String = "HasScript"

const val g_wszWMHasVideo: String = "HasVideo"

const val g_wszWMCurrentBitrate: String = "CurrentBitrate"

const val g_wszWMOptimalBitrate: String = "OptimalBitrate"

const val g_wszWMHasAttachedImages: String = "HasAttachedImages"

const val g_wszWMSkipBackward: String = "Can_Skip_Backward"

const val g_wszWMSkipForward: String = "Can_Skip_Forward"

const val g_wszWMNumberOfFrames: String = "NumberOfFrames"

const val g_wszWMFileSize: String = "FileSize"

const val g_wszWMHasArbitraryDataStream: String = "HasArbitraryDataStream"

const val g_wszWMHasFileTransferStream: String = "HasFileTransferStream"

const val g_wszWMContainerFormat: String = "WM/ContainerFormat"

const val g_dwWMContentAttributes: UInt = 0x5u

const val g_wszWMTitle: String = "Title"

const val g_wszWMTitleSort: String = "TitleSort"

const val g_wszWMAuthor: String = "Author"

const val g_wszWMAuthorSort: String = "AuthorSort"

const val g_wszWMDescription: String = "Description"

const val g_wszWMRating: String = "Rating"

const val g_wszWMCopyright: String = "Copyright"

const val g_wszWMUse_DRM: String = "Use_DRM"

const val g_wszWMDRM_Flags: String = "DRM_Flags"

const val g_wszWMDRM_Level: String = "DRM_Level"

const val g_wszWMUse_Advanced_DRM: String = "Use_Advanced_DRM"

const val g_wszWMDRM_KeySeed: String = "DRM_KeySeed"

const val g_wszWMDRM_KeyID: String = "DRM_KeyID"

const val g_wszWMDRM_ContentID: String = "DRM_ContentID"

const val g_wszWMDRM_SourceID: String = "DRM_SourceID"

const val g_wszWMDRM_IndividualizedVersion: String = "DRM_IndividualizedVersion"

const val g_wszWMDRM_LicenseAcqURL: String = "DRM_LicenseAcqURL"

const val g_wszWMDRM_V1LicenseAcqURL: String = "DRM_V1LicenseAcqURL"

const val g_wszWMDRM_HeaderSignPrivKey: String = "DRM_HeaderSignPrivKey"

const val g_wszWMDRM_LASignaturePrivKey: String = "DRM_LASignaturePrivKey"

const val g_wszWMDRM_LASignatureCert: String = "DRM_LASignatureCert"

const val g_wszWMDRM_LASignatureLicSrvCert: String = "DRM_LASignatureLicSrvCert"

const val g_wszWMDRM_LASignatureRootCert: String = "DRM_LASignatureRootCert"

const val g_wszWMAlbumTitle: String = "WM/AlbumTitle"

const val g_wszWMAlbumTitleSort: String = "WM/AlbumTitleSort"

const val g_wszWMTrack: String = "WM/Track"

const val g_wszWMPromotionURL: String = "WM/PromotionURL"

const val g_wszWMAlbumCoverURL: String = "WM/AlbumCoverURL"

const val g_wszWMGenre: String = "WM/Genre"

const val g_wszWMYear: String = "WM/Year"

const val g_wszWMGenreID: String = "WM/GenreID"

const val g_wszWMMCDI: String = "WM/MCDI"

const val g_wszWMComposer: String = "WM/Composer"

const val g_wszWMComposerSort: String = "WM/ComposerSort"

const val g_wszWMLyrics: String = "WM/Lyrics"

const val g_wszWMTrackNumber: String = "WM/TrackNumber"

const val g_wszWMToolName: String = "WM/ToolName"

const val g_wszWMToolVersion: String = "WM/ToolVersion"

const val g_wszWMIsVBR: String = "IsVBR"

const val g_wszWMAlbumArtist: String = "WM/AlbumArtist"

const val g_wszWMAlbumArtistSort: String = "WM/AlbumArtistSort"

const val g_wszWMBannerImageType: String = "BannerImageType"

const val g_wszWMBannerImageData: String = "BannerImageData"

const val g_wszWMBannerImageURL: String = "BannerImageURL"

const val g_wszWMCopyrightURL: String = "CopyrightURL"

const val g_wszWMAspectRatioX: String = "AspectRatioX"

const val g_wszWMAspectRatioY: String = "AspectRatioY"

const val g_wszASFLeakyBucketPairs: String = "ASFLeakyBucketPairs"

const val g_dwWMNSCAttributes: UInt = 0x5u

const val g_wszWMNSCName: String = "NSC_Name"

const val g_wszWMNSCAddress: String = "NSC_Address"

const val g_wszWMNSCPhone: String = "NSC_Phone"

const val g_wszWMNSCEmail: String = "NSC_Email"

const val g_wszWMNSCDescription: String = "NSC_Description"

const val g_wszWMWriter: String = "WM/Writer"

const val g_wszWMConductor: String = "WM/Conductor"

const val g_wszWMProducer: String = "WM/Producer"

const val g_wszWMDirector: String = "WM/Director"

const val g_wszWMContentGroupDescription: String = "WM/ContentGroupDescription"

const val g_wszWMSubTitle: String = "WM/SubTitle"

const val g_wszWMPartOfSet: String = "WM/PartOfSet"

const val g_wszWMProtectionType: String = "WM/ProtectionType"

const val g_wszWMVideoHeight: String = "WM/VideoHeight"

const val g_wszWMVideoWidth: String = "WM/VideoWidth"

const val g_wszWMVideoFrameRate: String = "WM/VideoFrameRate"

const val g_wszWMMediaClassPrimaryID: String = "WM/MediaClassPrimaryID"

const val g_wszWMMediaClassSecondaryID: String = "WM/MediaClassSecondaryID"

const val g_wszWMPeriod: String = "WM/Period"

const val g_wszWMCategory: String = "WM/Category"

const val g_wszWMPicture: String = "WM/Picture"

const val g_wszWMLyrics_Synchronised: String = "WM/Lyrics_Synchronised"

const val g_wszWMOriginalLyricist: String = "WM/OriginalLyricist"

const val g_wszWMOriginalArtist: String = "WM/OriginalArtist"

const val g_wszWMOriginalAlbumTitle: String = "WM/OriginalAlbumTitle"

const val g_wszWMOriginalReleaseYear: String = "WM/OriginalReleaseYear"

const val g_wszWMOriginalFilename: String = "WM/OriginalFilename"

const val g_wszWMPublisher: String = "WM/Publisher"

const val g_wszWMEncodedBy: String = "WM/EncodedBy"

const val g_wszWMEncodingSettings: String = "WM/EncodingSettings"

const val g_wszWMEncodingTime: String = "WM/EncodingTime"

const val g_wszWMAuthorURL: String = "WM/AuthorURL"

const val g_wszWMUserWebURL: String = "WM/UserWebURL"

const val g_wszWMAudioFileURL: String = "WM/AudioFileURL"

const val g_wszWMAudioSourceURL: String = "WM/AudioSourceURL"

const val g_wszWMLanguage: String = "WM/Language"

const val g_wszWMParentalRating: String = "WM/ParentalRating"

const val g_wszWMBeatsPerMinute: String = "WM/BeatsPerMinute"

const val g_wszWMInitialKey: String = "WM/InitialKey"

const val g_wszWMMood: String = "WM/Mood"

const val g_wszWMText: String = "WM/Text"

const val g_wszWMDVDID: String = "WM/DVDID"

const val g_wszWMWMContentID: String = "WM/WMContentID"

const val g_wszWMWMCollectionID: String = "WM/WMCollectionID"

const val g_wszWMWMCollectionGroupID: String = "WM/WMCollectionGroupID"

const val g_wszWMUniqueFileIdentifier: String = "WM/UniqueFileIdentifier"

const val g_wszWMModifiedBy: String = "WM/ModifiedBy"

const val g_wszWMRadioStationName: String = "WM/RadioStationName"

const val g_wszWMRadioStationOwner: String = "WM/RadioStationOwner"

const val g_wszWMPlaylistDelay: String = "WM/PlaylistDelay"

const val g_wszWMCodec: String = "WM/Codec"

const val g_wszWMDRM: String = "WM/DRM"

const val g_wszWMISRC: String = "WM/ISRC"

const val g_wszWMProvider: String = "WM/Provider"

const val g_wszWMProviderRating: String = "WM/ProviderRating"

const val g_wszWMProviderStyle: String = "WM/ProviderStyle"

const val g_wszWMContentDistributor: String = "WM/ContentDistributor"

const val g_wszWMSubscriptionContentID: String = "WM/SubscriptionContentID"

const val g_wszWMWMADRCPeakReference: String = "WM/WMADRCPeakReference"

const val g_wszWMWMADRCPeakTarget: String = "WM/WMADRCPeakTarget"

const val g_wszWMWMADRCAverageReference: String = "WM/WMADRCAverageReference"

const val g_wszWMWMADRCAverageTarget: String = "WM/WMADRCAverageTarget"

const val g_wszWMStreamTypeInfo: String = "WM/StreamTypeInfo"

const val g_wszWMPeakBitrate: String = "WM/PeakBitrate"

const val g_wszWMASFPacketCount: String = "WM/ASFPacketCount"

const val g_wszWMASFSecurityObjectsSize: String = "WM/ASFSecurityObjectsSize"

const val g_wszWMSharedUserRating: String = "WM/SharedUserRating"

const val g_wszWMSubTitleDescription: String = "WM/SubTitleDescription"

const val g_wszWMMediaCredits: String = "WM/MediaCredits"

const val g_wszWMParentalRatingReason: String = "WM/ParentalRatingReason"

const val g_wszWMOriginalReleaseTime: String = "WM/OriginalReleaseTime"

const val g_wszWMMediaStationCallSign: String = "WM/MediaStationCallSign"

const val g_wszWMMediaStationName: String = "WM/MediaStationName"

const val g_wszWMMediaNetworkAffiliation: String = "WM/MediaNetworkAffiliation"

const val g_wszWMMediaOriginalChannel: String = "WM/MediaOriginalChannel"

const val g_wszWMMediaOriginalBroadcastDateTime: String = "WM/MediaOriginalBroadcastDateTime"

const val g_wszWMMediaIsStereo: String = "WM/MediaIsStereo"

const val g_wszWMVideoClosedCaptioning: String = "WM/VideoClosedCaptioning"

const val g_wszWMMediaIsRepeat: String = "WM/MediaIsRepeat"

const val g_wszWMMediaIsLive: String = "WM/MediaIsLive"

const val g_wszWMMediaIsTape: String = "WM/MediaIsTape"

const val g_wszWMMediaIsDelay: String = "WM/MediaIsDelay"

const val g_wszWMMediaIsSubtitled: String = "WM/MediaIsSubtitled"

const val g_wszWMMediaIsPremiere: String = "WM/MediaIsPremiere"

const val g_wszWMMediaIsFinale: String = "WM/MediaIsFinale"

const val g_wszWMMediaIsSAP: String = "WM/MediaIsSAP"

const val g_wszWMProviderCopyright: String = "WM/ProviderCopyright"

const val g_wszWMISAN: String = "WM/ISAN"

const val g_wszWMADID: String = "WM/ADID"

const val g_wszWMWMShadowFileSourceFileType: String = "WM/WMShadowFileSourceFileType"

const val g_wszWMWMShadowFileSourceDRMType: String = "WM/WMShadowFileSourceDRMType"

const val g_wszWMWMCPDistributor: String = "WM/WMCPDistributor"

const val g_wszWMWMCPDistributorID: String = "WM/WMCPDistributorID"

const val g_wszWMSeasonNumber: String = "WM/SeasonNumber"

const val g_wszWMEpisodeNumber: String = "WM/EpisodeNumber"

const val g_wszEarlyDataDelivery: String = "EarlyDataDelivery"

const val g_wszJustInTimeDecode: String = "JustInTimeDecode"

const val g_wszSingleOutputBuffer: String = "SingleOutputBuffer"

const val g_wszSoftwareScaling: String = "SoftwareScaling"

const val g_wszDeliverOnReceive: String = "DeliverOnReceive"

const val g_wszScrambledAudio: String = "ScrambledAudio"

const val g_wszDedicatedDeliveryThread: String = "DedicatedDeliveryThread"

const val g_wszEnableDiscreteOutput: String = "EnableDiscreteOutput"

const val g_wszSpeakerConfig: String = "SpeakerConfig"

const val g_wszDynamicRangeControl: String = "DynamicRangeControl"

const val g_wszAllowInterlacedOutput: String = "AllowInterlacedOutput"

const val g_wszVideoSampleDurations: String = "VideoSampleDurations"

const val g_wszStreamLanguage: String = "StreamLanguage"

const val g_wszEnableWMAProSPDIFOutput: String = "EnableWMAProSPDIFOutput"

const val g_wszDeinterlaceMode: String = "DeinterlaceMode"

const val g_wszInitialPatternForInverseTelecine: String = "InitialPatternForInverseTelecine"

const val g_wszJPEGCompressionQuality: String = "JPEGCompressionQuality"

const val g_wszWatermarkCLSID: String = "WatermarkCLSID"

const val g_wszWatermarkConfig: String = "WatermarkConfig"

const val g_wszInterlacedCoding: String = "InterlacedCoding"

const val g_wszFixedFrameRate: String = "FixedFrameRate"

const val g_wszOriginalSourceFormatTag: String = "_SOURCEFORMATTAG"

const val g_wszOriginalWaveFormat: String = "_ORIGINALWAVEFORMAT"

const val g_wszEDL: String = "_EDL"

const val g_wszComplexity: String = "_COMPLEXITYEX"

const val g_wszDecoderComplexityRequested: String = "_DECODERCOMPLEXITYPROFILE"

const val g_wszReloadIndexOnSeek: String = "ReloadIndexOnSeek"

const val g_wszStreamNumIndexObjects: String = "StreamNumIndexObjects"

const val g_wszFailSeekOnError: String = "FailSeekOnError"

const val g_wszPermitSeeksBeyondEndOfStream: String = "PermitSeeksBeyondEndOfStream"

const val g_wszUsePacketAtSeekPoint: String = "UsePacketAtSeekPoint"

const val g_wszSourceBufferTime: String = "SourceBufferTime"

const val g_wszSourceMaxBytesAtOnce: String = "SourceMaxBytesAtOnce"

const val g_wszVBREnabled: String = "_VBRENABLED"

const val g_wszVBRQuality: String = "_VBRQUALITY"

const val g_wszVBRBitrateMax: String = "_RMAX"

const val g_wszVBRBufferWindowMax: String = "_BMAX"

const val g_wszVBRPeak: String = "VBR Peak"

const val g_wszBufferAverage: String = "Buffer Average"

const val g_wszComplexityMax: String = "_COMPLEXITYEXMAX"

const val g_wszComplexityOffline: String = "_COMPLEXITYEXOFFLINE"

const val g_wszComplexityLive: String = "_COMPLEXITYEXLIVE"

const val g_wszIsVBRSupported: String = "_ISVBRSUPPORTED"

const val g_wszNumPasses: String = "_PASSESUSED"

const val g_wszMusicSpeechClassMode: String = "MusicSpeechClassMode"

const val g_wszMusicClassMode: String = "MusicClassMode"

const val g_wszSpeechClassMode: String = "SpeechClassMode"

const val g_wszMixedClassMode: String = "MixedClassMode"

const val g_wszSpeechCaps: String = "SpeechFormatCap"

const val g_wszPeakValue: String = "PeakValue"

const val g_wszAverageLevel: String = "AverageLevel"

const val g_wszFold6To2Channels3: String = "Fold6To2Channels3"

const val g_wszFoldToChannelsTemplate: String = "Fold%luTo%luChannels%lu"

const val g_wszDeviceConformanceTemplate: String = "DeviceConformanceTemplate"

const val g_wszEnableFrameInterpolation: String = "EnableFrameInterpolation"

const val g_wszNeedsPreviousSample: String = "NeedsPreviousSample"

const val g_wszWMIsCompilation: String = "WM/IsCompilation"

val WMMEDIASUBTYPE_Base: CValue<GUID> get() = guidOf(0x0u, 0x0u, 0x10u, 0x800000aa00389b71uL)

val WMMEDIATYPE_Video: CValue<GUID> get() = guidOf(0x73646976u, 0x0u, 0x10u, 0x800000aa00389b71uL)

val WMMEDIASUBTYPE_RGB1: CValue<GUID> get() = guidOf(0xe436eb78u, 0x524fu, 0x11ceu, 0x9f530020af0ba770uL)

val WMMEDIASUBTYPE_RGB4: CValue<GUID> get() = guidOf(0xe436eb79u, 0x524fu, 0x11ceu, 0x9f530020af0ba770uL)

val WMMEDIASUBTYPE_RGB8: CValue<GUID> get() = guidOf(0xe436eb7au, 0x524fu, 0x11ceu, 0x9f530020af0ba770uL)

val WMMEDIASUBTYPE_RGB565: CValue<GUID> get() = guidOf(0xe436eb7bu, 0x524fu, 0x11ceu, 0x9f530020af0ba770uL)

val WMMEDIASUBTYPE_RGB555: CValue<GUID> get() = guidOf(0xe436eb7cu, 0x524fu, 0x11ceu, 0x9f530020af0ba770uL)

val WMMEDIASUBTYPE_RGB24: CValue<GUID> get() = guidOf(0xe436eb7du, 0x524fu, 0x11ceu, 0x9f530020af0ba770uL)

val WMMEDIASUBTYPE_RGB32: CValue<GUID> get() = guidOf(0xe436eb7eu, 0x524fu, 0x11ceu, 0x9f530020af0ba770uL)

val WMMEDIASUBTYPE_I420: CValue<GUID> get() = guidOf(0x30323449u, 0x0u, 0x10u, 0x800000aa00389b71uL)

val WMMEDIASUBTYPE_IYUV: CValue<GUID> get() = guidOf(0x56555949u, 0x0u, 0x10u, 0x800000aa00389b71uL)

val WMMEDIASUBTYPE_YV12: CValue<GUID> get() = guidOf(0x32315659u, 0x0u, 0x10u, 0x800000aa00389b71uL)

val WMMEDIASUBTYPE_YUY2: CValue<GUID> get() = guidOf(0x32595559u, 0x0u, 0x10u, 0x800000aa00389b71uL)

val WMMEDIASUBTYPE_P422: CValue<GUID> get() = guidOf(0x32323450u, 0x0u, 0x10u, 0x800000aa00389b71uL)

val WMMEDIASUBTYPE_UYVY: CValue<GUID> get() = guidOf(0x59565955u, 0x0u, 0x10u, 0x800000aa00389b71uL)

val WMMEDIASUBTYPE_YVYU: CValue<GUID> get() = guidOf(0x55595659u, 0x0u, 0x10u, 0x800000aa00389b71uL)

val WMMEDIASUBTYPE_YVU9: CValue<GUID> get() = guidOf(0x39555659u, 0x0u, 0x10u, 0x800000aa00389b71uL)

val WMMEDIASUBTYPE_VIDEOIMAGE: CValue<GUID> get() = guidOf(0x1d4a45f2u, 0xe5f6u, 0x4b44u, 0x8388f0ae5c0e0c37uL)

val WMMEDIASUBTYPE_MP43: CValue<GUID> get() = guidOf(0x3334504du, 0x0u, 0x10u, 0x800000aa00389b71uL)

val WMMEDIASUBTYPE_MP4S: CValue<GUID> get() = guidOf(0x5334504du, 0x0u, 0x10u, 0x800000aa00389b71uL)

val WMMEDIASUBTYPE_M4S2: CValue<GUID> get() = guidOf(0x3253344du, 0x0u, 0x10u, 0x800000aa00389b71uL)

val WMMEDIASUBTYPE_WMV1: CValue<GUID> get() = guidOf(0x31564d57u, 0x0u, 0x10u, 0x800000aa00389b71uL)

val WMMEDIASUBTYPE_WMV2: CValue<GUID> get() = guidOf(0x32564d57u, 0x0u, 0x10u, 0x800000aa00389b71uL)

val WMMEDIASUBTYPE_MSS1: CValue<GUID> get() = guidOf(0x3153534du, 0x0u, 0x10u, 0x800000aa00389b71uL)

val WMMEDIASUBTYPE_MPEG2_VIDEO: CValue<GUID> get() = guidOf(0xe06d8026u, 0xdb46u, 0x11cfu, 0xb4d100805f6cbbeauL)

val WMMEDIATYPE_Audio: CValue<GUID> get() = guidOf(0x73647561u, 0x0u, 0x10u, 0x800000aa00389b71uL)

val WMMEDIASUBTYPE_PCM: CValue<GUID> get() = guidOf(0x1u, 0x0u, 0x10u, 0x800000aa00389b71uL)

val WMMEDIASUBTYPE_DRM: CValue<GUID> get() = guidOf(0x9u, 0x0u, 0x10u, 0x800000aa00389b71uL)

val WMMEDIASUBTYPE_WMAudioV9: CValue<GUID> get() = guidOf(0x162u, 0x0u, 0x10u, 0x800000aa00389b71uL)

val WMMEDIASUBTYPE_WMAudio_Lossless: CValue<GUID> get() = guidOf(0x163u, 0x0u, 0x10u, 0x800000aa00389b71uL)

val WMMEDIASUBTYPE_MSS2: CValue<GUID> get() = guidOf(0x3253534du, 0x0u, 0x10u, 0x800000aa00389b71uL)

val WMMEDIASUBTYPE_WMSP1: CValue<GUID> get() = guidOf(0xau, 0x0u, 0x10u, 0x800000aa00389b71uL)

val WMMEDIASUBTYPE_WMSP2: CValue<GUID> get() = guidOf(0xbu, 0x0u, 0x10u, 0x800000aa00389b71uL)

val WMMEDIASUBTYPE_WMV3: CValue<GUID> get() = guidOf(0x33564d57u, 0x0u, 0x10u, 0x800000aa00389b71uL)

val WMMEDIASUBTYPE_WMVP: CValue<GUID> get() = guidOf(0x50564d57u, 0x0u, 0x10u, 0x800000aa00389b71uL)

val WMMEDIASUBTYPE_WVP2: CValue<GUID> get() = guidOf(0x32505657u, 0x0u, 0x10u, 0x800000aa00389b71uL)

val WMMEDIASUBTYPE_WMVA: CValue<GUID> get() = guidOf(0x41564d57u, 0x0u, 0x10u, 0x800000aa00389b71uL)

val WMMEDIASUBTYPE_WVC1: CValue<GUID> get() = guidOf(0x31435657u, 0x0u, 0x10u, 0x800000aa00389b71uL)

val WMMEDIASUBTYPE_WMAudioV8: CValue<GUID> get() = guidOf(0x161u, 0x0u, 0x10u, 0x800000aa00389b71uL)

val WMMEDIASUBTYPE_WMAudioV7: CValue<GUID> get() = guidOf(0x161u, 0x0u, 0x10u, 0x800000aa00389b71uL)

val WMMEDIASUBTYPE_WMAudioV2: CValue<GUID> get() = guidOf(0x161u, 0x0u, 0x10u, 0x800000aa00389b71uL)

val WMMEDIASUBTYPE_ACELPnet: CValue<GUID> get() = guidOf(0x130u, 0x0u, 0x10u, 0x800000aa00389b71uL)

val WMMEDIASUBTYPE_MP3: CValue<GUID> get() = guidOf(0x55u, 0x0u, 0x10u, 0x800000aa00389b71uL)

val WMMEDIASUBTYPE_WebStream: CValue<GUID> get() = guidOf(0x776257d4u, 0xc627u, 0x41cbu, 0x8f817ac7ff1c40ccuL)

val WMMEDIATYPE_Script: CValue<GUID> get() = guidOf(0x73636d64u, 0x0u, 0x10u, 0x800000aa00389b71uL)

val WMMEDIATYPE_Image: CValue<GUID> get() = guidOf(0x34a50fd8u, 0x8aa5u, 0x4386u, 0x81fea0efe0488e31uL)

val WMMEDIATYPE_FileTransfer: CValue<GUID> get() = guidOf(0xd9e47579u, 0x930eu, 0x4427u, 0xadfcad80f290e470uL)

val WMMEDIATYPE_Text: CValue<GUID> get() = guidOf(0x9bba1ea7u, 0x5ab2u, 0x4829u, 0xba570940209bcf3euL)

val WMFORMAT_VideoInfo: CValue<GUID> get() = guidOf(0x5589f80u, 0xc356u, 0x11ceu, 0xbf0100aa0055595auL)

val WMFORMAT_MPEG2Video: CValue<GUID> get() = guidOf(0xe06d80e3u, 0xdb46u, 0x11cfu, 0xb4d100805f6cbbeauL)

val WMFORMAT_WaveFormatEx: CValue<GUID> get() = guidOf(0x5589f81u, 0xc356u, 0x11ceu, 0xbf0100aa0055595auL)

val WMFORMAT_Script: CValue<GUID> get() = guidOf(0x5c8510f2u, 0xdebeu, 0x4ca7u, 0xbba5f07a104f8dffuL)

val WMFORMAT_WebStream: CValue<GUID> get() = guidOf(0xda1e6b13u, 0x8359u, 0x4050u, 0xb398388e965bf00cuL)

val WMSCRIPTTYPE_TwoStrings: CValue<GUID> get() = guidOf(0x82f38a70u, 0xc29fu, 0x11d1u, 0x97ad00a0c95ea850uL)

val WM_SampleExtensionGUID_OutputCleanPoint: CValue<GUID> get() = guidOf(0xf72a3c6fu, 0x6eb4u, 0x4ebcu, 0xb19209ad9759e828uL)

val WM_SampleExtensionGUID_Timecode: CValue<GUID> get() = guidOf(0x399595ecu, 0x8667u, 0x4e2du, 0x8fdb98814ce76c1euL)

val WM_SampleExtensionGUID_ChromaLocation: CValue<GUID> get() = guidOf(0x4c5acca0u, 0x9276u, 0x4b2cu, 0x9e4ca0edefdd217euL)

val WM_SampleExtensionGUID_ColorSpaceInfo: CValue<GUID> get() = guidOf(0xf79ada56u, 0x30ebu, 0x4f2bu, 0x9f7af24b139a1157uL)

val WM_SampleExtensionGUID_UserDataInfo: CValue<GUID> get() = guidOf(0x732bb4fau, 0x78beu, 0x4549u, 0x99bd02db1a55b7a8uL)

val WM_SampleExtensionGUID_FileName: CValue<GUID> get() = guidOf(0xe165ec0eu, 0x19edu, 0x45d7u, 0xb4a725cbd1e28e9buL)

val WM_SampleExtensionGUID_ContentType: CValue<GUID> get() = guidOf(0xd590dc20u, 0x7bcu, 0x436cu, 0x9cf7f3bbfbf1a4dcuL)

val WM_SampleExtensionGUID_PixelAspectRatio: CValue<GUID> get() = guidOf(0x1b1ee554u, 0xf9eau, 0x4bc8u, 0x821a376b74e4c4b8uL)

val WM_SampleExtensionGUID_SampleDuration: CValue<GUID> get() = guidOf(0xc6bd9450u, 0x867fu, 0x4907u, 0x83a3c77921b733aduL)

val WM_SampleExtensionGUID_SampleProtectionSalt: CValue<GUID> get() = guidOf(0x5403deeeu, 0xb9eeu, 0x438fu, 0xaa833804997e569duL)

val CLSID_WMMUTEX_Language: CValue<GUID> get() = guidOf(0xd6e22a00u, 0x35dau, 0x11d1u, 0x903400a0c90349beuL)

val CLSID_WMMUTEX_Bitrate: CValue<GUID> get() = guidOf(0xd6e22a01u, 0x35dau, 0x11d1u, 0x903400a0c90349beuL)

val CLSID_WMMUTEX_Presentation: CValue<GUID> get() = guidOf(0xd6e22a02u, 0x35dau, 0x11d1u, 0x903400a0c90349beuL)

val CLSID_WMMUTEX_Unknown: CValue<GUID> get() = guidOf(0xd6e22a03u, 0x35dau, 0x11d1u, 0x903400a0c90349beuL)

val CLSID_WMBandwidthSharing_Exclusive: CValue<GUID> get() = guidOf(0xaf6060aau, 0x5197u, 0x11d2u, 0xb6af00c04fd908e9uL)

val CLSID_WMBandwidthSharing_Partial: CValue<GUID> get() = guidOf(0xaf6060abu, 0x5197u, 0x11d2u, 0xb6af00c04fd908e9uL)

val WMT_DMOCATEGORY_AUDIO_WATERMARK: CValue<GUID> get() = guidOf(0x65221c5au, 0xfa75u, 0x4b39u, 0xb50c06c336b6a3efuL)

val WMT_DMOCATEGORY_VIDEO_WATERMARK: CValue<GUID> get() = guidOf(0x187cc922u, 0x8efcu, 0x4404u, 0x9daf63f4830df1bcuL)

val CLSID_ClientNetManager: CValue<GUID> get() = guidOf(0xcd12a3ceu, 0x9c42u, 0x11d2u, 0xbeed0060082f2054uL)

fun WMIsContentProtected(pwszFileName: CPointer<*>?, pfIsProtected: CPointer<*>?): Int = proc(procs, 0, "WMVCore.dll", "WMIsContentProtected").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pwszFileName), address(pfIsProtected))

fun WMIsContentProtected(pwszFileName: CValuesRef<*>?, pfIsProtected: CValuesRef<*>?): Int = memScoped { WMIsContentProtected(pwszFileName?.getPointer(this), pfIsProtected?.getPointer(this)) }

fun WMCreateWriter(pUnkCert: CPointer<*>?, ppWriter: CPointer<*>?): Int = proc(procs, 1, "WMVCore.dll", "WMCreateWriter").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pUnkCert), address(ppWriter))

fun WMCreateWriter(pUnkCert: CValuesRef<*>?, ppWriter: CValuesRef<*>?): Int = memScoped { WMCreateWriter(pUnkCert?.getPointer(this), ppWriter?.getPointer(this)) }

fun WMCreateReader(pUnkCert: CPointer<*>?, dwRights: UInt, ppReader: CPointer<*>?): Int = proc(procs, 2, "WMVCore.dll", "WMCreateReader").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(pUnkCert), dwRights.toInt(), address(ppReader))

fun WMCreateReader(pUnkCert: CValuesRef<*>?, dwRights: UInt, ppReader: CValuesRef<*>?): Int = memScoped { WMCreateReader(pUnkCert?.getPointer(this), dwRights, ppReader?.getPointer(this)) }

fun WMCreateSyncReader(pUnkCert: CPointer<*>?, dwRights: UInt, ppSyncReader: CPointer<*>?): Int = proc(procs, 3, "WMVCore.dll", "WMCreateSyncReader").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(pUnkCert), dwRights.toInt(), address(ppSyncReader))

fun WMCreateSyncReader(pUnkCert: CValuesRef<*>?, dwRights: UInt, ppSyncReader: CValuesRef<*>?): Int = memScoped { WMCreateSyncReader(pUnkCert?.getPointer(this), dwRights, ppSyncReader?.getPointer(this)) }

fun WMCreateEditor(ppEditor: CPointer<*>?): Int = proc(procs, 4, "WMVCore.dll", "WMCreateEditor").toCPointer<CFunction<(Long) -> Int>>()!!(address(ppEditor))

fun WMCreateEditor(ppEditor: CValuesRef<*>?): Int = memScoped { WMCreateEditor(ppEditor?.getPointer(this)) }

fun WMCreateIndexer(ppIndexer: CPointer<*>?): Int = proc(procs, 5, "WMVCore.dll", "WMCreateIndexer").toCPointer<CFunction<(Long) -> Int>>()!!(address(ppIndexer))

fun WMCreateIndexer(ppIndexer: CValuesRef<*>?): Int = memScoped { WMCreateIndexer(ppIndexer?.getPointer(this)) }

fun WMCreateBackupRestorer(pCallback: CPointer<*>?, ppBackup: CPointer<*>?): Int = proc(procs, 6, "WMVCore.dll", "WMCreateBackupRestorer").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pCallback), address(ppBackup))

fun WMCreateBackupRestorer(pCallback: CValuesRef<*>?, ppBackup: CValuesRef<*>?): Int = memScoped { WMCreateBackupRestorer(pCallback?.getPointer(this), ppBackup?.getPointer(this)) }

fun WMCreateProfileManager(ppProfileManager: CPointer<*>?): Int = proc(procs, 7, "WMVCore.dll", "WMCreateProfileManager").toCPointer<CFunction<(Long) -> Int>>()!!(address(ppProfileManager))

fun WMCreateProfileManager(ppProfileManager: CValuesRef<*>?): Int = memScoped { WMCreateProfileManager(ppProfileManager?.getPointer(this)) }

fun WMCreateWriterFileSink(ppSink: CPointer<*>?): Int = proc(procs, 8, "WMVCore.dll", "WMCreateWriterFileSink").toCPointer<CFunction<(Long) -> Int>>()!!(address(ppSink))

fun WMCreateWriterFileSink(ppSink: CValuesRef<*>?): Int = memScoped { WMCreateWriterFileSink(ppSink?.getPointer(this)) }

fun WMCreateWriterNetworkSink(ppSink: CPointer<*>?): Int = proc(procs, 9, "WMVCore.dll", "WMCreateWriterNetworkSink").toCPointer<CFunction<(Long) -> Int>>()!!(address(ppSink))

fun WMCreateWriterNetworkSink(ppSink: CValuesRef<*>?): Int = memScoped { WMCreateWriterNetworkSink(ppSink?.getPointer(this)) }

fun WMCreateWriterPushSink(ppSink: CPointer<*>?): Int = proc(procs, 10, "WMVCore.dll", "WMCreateWriterPushSink").toCPointer<CFunction<(Long) -> Int>>()!!(address(ppSink))

fun WMCreateWriterPushSink(ppSink: CValuesRef<*>?): Int = memScoped { WMCreateWriterPushSink(ppSink?.getPointer(this)) }

class DRM_COPY_OPL(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var wMinimumCopyLevel: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    val oplIdIncludes: DRM_OPL_OUTPUT_IDS get() = memberAt(8L)
    val oplIdExcludes: DRM_OPL_OUTPUT_IDS get() = memberAt(24L)
}

class DRM_MINIMUM_OUTPUT_PROTECTION_LEVELS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(10, 2)

    var wCompressedDigitalVideo: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var wUncompressedDigitalVideo: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var wAnalogVideo: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    var wCompressedDigitalAudio: UShort
        get() = memberAt<UShortVar>(6L).value
        set(value) {
            memberAt<UShortVar>(6L).value = value
        }
    var wUncompressedDigitalAudio: UShort
        get() = memberAt<UShortVar>(8L).value
        set(value) {
            memberAt<UShortVar>(8L).value = value
        }
}

class DRM_OPL_OUTPUT_IDS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var cIds: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var rgIds: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class DRM_OUTPUT_PROTECTION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    val guidId: GUID get() = memberAt(0L)
    var bConfigData: UByte
        get() = memberAt<UByteVar>(16L).value
        set(value) {
            memberAt<UByteVar>(16L).value = value
        }
}

class DRM_PLAY_OPL(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    val minOPL: DRM_MINIMUM_OUTPUT_PROTECTION_LEVELS get() = memberAt(0L)
    val oplIdReserved: DRM_OPL_OUTPUT_IDS get() = memberAt(16L)
    val vopi: DRM_VIDEO_OUTPUT_PROTECTION_IDS get() = memberAt(32L)
}

class DRM_VAL16(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 1)

    val `val`: CPointer<UByteVar> get() = arrayMemberAt(0L)
}

class DRM_VIDEO_OUTPUT_PROTECTION_IDS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var cEntries: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var rgVop: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

private fun abiINSNetSourceCreator_3(self: COpaquePointer?): Int = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiINSNetSourceCreator_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: ULong): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4), a5.toLong())

private fun abiINSNetSourceCreator_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiINSNetSourceCreator_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINSNetSourceCreator_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiINSNetSourceCreator_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINSNetSourceCreator_9(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiINSNetSourceCreator_10(self: COpaquePointer?): Int = method(self, 10).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class INSNetSourceCreator(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Initialize(): Int = checkHresult(abiINSNetSourceCreator_3(ptr))
    fun CreateNetSource(pszStreamName: CPointer<*>?, pMonitor: CPointer<*>?, pData: CPointer<*>?, pUserContext: CPointer<*>?, pCallback: CPointer<*>?, qwContext: ULong): Int = checkHresult(abiINSNetSourceCreator_4(ptr, pszStreamName, pMonitor, pData, pUserContext, pCallback, qwContext))
    fun CreateNetSource(pszStreamName: CValuesRef<*>?, pMonitor: CValuesRef<*>?, pData: CValuesRef<*>?, pUserContext: CValuesRef<*>?, pCallback: CValuesRef<*>?, qwContext: ULong): Int = memScoped { CreateNetSource(pszStreamName?.getPointer(this), pMonitor?.getPointer(this), pData?.getPointer(this), pUserContext?.getPointer(this), pCallback?.getPointer(this), qwContext) }
    fun GetNetSourceProperties(pszStreamName: CPointer<*>?, ppPropertiesNode: CPointer<*>?): Int = checkHresult(abiINSNetSourceCreator_5(ptr, pszStreamName, ppPropertiesNode))
    fun GetNetSourceProperties(pszStreamName: CValuesRef<*>?, ppPropertiesNode: CValuesRef<*>?): Int = memScoped { GetNetSourceProperties(pszStreamName?.getPointer(this), ppPropertiesNode?.getPointer(this)) }
    fun GetNetSourceSharedNamespace(ppSharedNamespace: CPointer<*>?): Int = checkHresult(abiINSNetSourceCreator_6(ptr, ppSharedNamespace))
    fun GetNetSourceSharedNamespace(ppSharedNamespace: CValuesRef<*>?): Int = memScoped { GetNetSourceSharedNamespace(ppSharedNamespace?.getPointer(this)) }
    fun GetNetSourceAdminInterface(pszStreamName: CPointer<*>?, pVal: CPointer<*>?): Int = checkHresult(abiINSNetSourceCreator_7(ptr, pszStreamName, pVal))
    fun GetNetSourceAdminInterface(pszStreamName: CValuesRef<*>?, pVal: CValuesRef<*>?): Int = memScoped { GetNetSourceAdminInterface(pszStreamName?.getPointer(this), pVal?.getPointer(this)) }
    fun GetNumProtocolsSupported(pcProtocols: CPointer<*>?): Int = checkHresult(abiINSNetSourceCreator_8(ptr, pcProtocols))
    fun GetNumProtocolsSupported(pcProtocols: CValuesRef<*>?): Int = memScoped { GetNumProtocolsSupported(pcProtocols?.getPointer(this)) }
    fun GetProtocolName(dwProtocolNum: UInt, pwszProtocolName: CPointer<*>?, pcchProtocolName: CPointer<*>?): Int = checkHresult(abiINSNetSourceCreator_9(ptr, dwProtocolNum, pwszProtocolName, pcchProtocolName))
    fun GetProtocolName(dwProtocolNum: UInt, pwszProtocolName: CValuesRef<*>?, pcchProtocolName: CValuesRef<*>?): Int = memScoped { GetProtocolName(dwProtocolNum, pwszProtocolName?.getPointer(this), pcchProtocolName?.getPointer(this)) }
    fun Shutdown(): Int = checkHresult(abiINSNetSourceCreator_10(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc0e4080u, 0x9081u, 0x11d2u, 0xbeec0060082f2054uL)
    }
}

interface INSNetSourceCreatorImpl {
    fun Initialize(): Int
    fun CreateNetSource(pszStreamName: COpaquePointer?, pMonitor: COpaquePointer?, pData: COpaquePointer?, pUserContext: COpaquePointer?, pCallback: COpaquePointer?, qwContext: ULong): Int
    fun GetNetSourceProperties(pszStreamName: COpaquePointer?, ppPropertiesNode: COpaquePointer?): Int
    fun GetNetSourceSharedNamespace(ppSharedNamespace: COpaquePointer?): Int
    fun GetNetSourceAdminInterface(pszStreamName: COpaquePointer?, pVal: COpaquePointer?): Int
    fun GetNumProtocolsSupported(pcProtocols: COpaquePointer?): Int
    fun GetProtocolName(dwProtocolNum: UInt, pwszProtocolName: COpaquePointer?, pcchProtocolName: COpaquePointer?): Int
    fun Shutdown(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc0e4080u, 0x9081u, 0x11d2u, 0xbeec0060082f2054uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc0e4080u, 0x9081u, 0x11d2u, 0xbeec0060082f2054uL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as INSNetSourceCreatorImpl).Initialize() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: ULong -> implemented(self) { (it as INSNetSourceCreatorImpl).CreateNetSource(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as INSNetSourceCreatorImpl).GetNetSourceProperties(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INSNetSourceCreatorImpl).GetNetSourceSharedNamespace(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as INSNetSourceCreatorImpl).GetNetSourceAdminInterface(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INSNetSourceCreatorImpl).GetNumProtocolsSupported(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as INSNetSourceCreatorImpl).GetProtocolName(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as INSNetSourceCreatorImpl).Shutdown() } },
            ))
        }
    }
}

private fun abiINSSBuffer_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINSSBuffer_4(self: COpaquePointer?, a0: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiINSSBuffer_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINSSBuffer_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINSSBuffer_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class INSSBuffer(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetLength(pdwLength: CPointer<*>?): Int = checkHresult(abiINSSBuffer_3(ptr, pdwLength))
    fun GetLength(pdwLength: CValuesRef<*>?): Int = memScoped { GetLength(pdwLength?.getPointer(this)) }
    fun SetLength(dwLength: UInt): Int = checkHresult(abiINSSBuffer_4(ptr, dwLength))
    fun GetMaxLength(pdwLength: CPointer<*>?): Int = checkHresult(abiINSSBuffer_5(ptr, pdwLength))
    fun GetMaxLength(pdwLength: CValuesRef<*>?): Int = memScoped { GetMaxLength(pdwLength?.getPointer(this)) }
    fun GetBuffer(ppdwBuffer: CPointer<*>?): Int = checkHresult(abiINSSBuffer_6(ptr, ppdwBuffer))
    fun GetBuffer(ppdwBuffer: CValuesRef<*>?): Int = memScoped { GetBuffer(ppdwBuffer?.getPointer(this)) }
    fun GetBufferAndLength(ppdwBuffer: CPointer<*>?, pdwLength: CPointer<*>?): Int = checkHresult(abiINSSBuffer_7(ptr, ppdwBuffer, pdwLength))
    fun GetBufferAndLength(ppdwBuffer: CValuesRef<*>?, pdwLength: CValuesRef<*>?): Int = memScoped { GetBufferAndLength(ppdwBuffer?.getPointer(this), pdwLength?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe1cd3524u, 0x3d7u, 0x11d2u, 0x9eed006097d2d7cfuL)
    }
}

interface INSSBufferImpl {
    fun GetLength(pdwLength: COpaquePointer?): Int
    fun SetLength(dwLength: UInt): Int
    fun GetMaxLength(pdwLength: COpaquePointer?): Int
    fun GetBuffer(ppdwBuffer: COpaquePointer?): Int
    fun GetBufferAndLength(ppdwBuffer: COpaquePointer?, pdwLength: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe1cd3524u, 0x3d7u, 0x11d2u, 0x9eed006097d2d7cfuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xe1cd3524u, 0x3d7u, 0x11d2u, 0x9eed006097d2d7cfuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INSSBufferImpl).GetLength(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as INSSBufferImpl).SetLength(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INSSBufferImpl).GetMaxLength(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INSSBufferImpl).GetBuffer(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as INSSBufferImpl).GetBufferAndLength(a0, a1) } },
            ))
        }
    }
}

private fun abiINSSBuffer2_8(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiINSSBuffer2_9(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

open class INSSBuffer2(ptr: COpaquePointer) : INSSBuffer(ptr) {
    fun GetSampleProperties(cbProperties: UInt, pbProperties: CPointer<*>?): Int = checkHresult(abiINSSBuffer2_8(ptr, cbProperties, pbProperties))
    fun GetSampleProperties(cbProperties: UInt, pbProperties: CValuesRef<*>?): Int = memScoped { GetSampleProperties(cbProperties, pbProperties?.getPointer(this)) }
    fun SetSampleProperties(cbProperties: UInt, pbProperties: CPointer<*>?): Int = checkHresult(abiINSSBuffer2_9(ptr, cbProperties, pbProperties))
    fun SetSampleProperties(cbProperties: UInt, pbProperties: CValuesRef<*>?): Int = memScoped { SetSampleProperties(cbProperties, pbProperties?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4f528693u, 0x1035u, 0x43feu, 0xb428757561ad3a68uL)
    }
}

interface INSSBuffer2Impl : INSSBufferImpl {
    fun GetSampleProperties(cbProperties: UInt, pbProperties: COpaquePointer?): Int
    fun SetSampleProperties(cbProperties: UInt, pbProperties: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4f528693u, 0x1035u, 0x43feu, 0xb428757561ad3a68uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x4f528693u, 0x1035u, 0x43feu, 0xb428757561ad3a68uL), guidOf(0xe1cd3524u, 0x3d7u, 0x11d2u, 0x9eed006097d2d7cfuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INSSBuffer2Impl).GetLength(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as INSSBuffer2Impl).SetLength(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INSSBuffer2Impl).GetMaxLength(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INSSBuffer2Impl).GetBuffer(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as INSSBuffer2Impl).GetBufferAndLength(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as INSSBuffer2Impl).GetSampleProperties(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as INSSBuffer2Impl).SetSampleProperties(a0, a1) } },
            ))
        }
    }
}

private fun abiINSSBuffer3_10(self: COpaquePointer?, a0: CValue<GUID>, a1: CPointer<*>?, a2: UInt): Int = memScoped { method(self, 10).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>()), address(a1), a2.toInt()) }

private fun abiINSSBuffer3_11(self: COpaquePointer?, a0: CValue<GUID>, a1: CPointer<*>?, a2: CPointer<*>?): Int = memScoped { method(self, 11).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>()), address(a1), address(a2)) }

open class INSSBuffer3(ptr: COpaquePointer) : INSSBuffer2(ptr) {
    fun SetProperty(guidBufferProperty: CValue<GUID>, pvBufferProperty: CPointer<*>?, dwBufferPropertySize: UInt): Int = checkHresult(abiINSSBuffer3_10(ptr, guidBufferProperty, pvBufferProperty, dwBufferPropertySize))
    fun SetProperty(guidBufferProperty: CValue<GUID>, pvBufferProperty: CValuesRef<*>?, dwBufferPropertySize: UInt): Int = memScoped { SetProperty(guidBufferProperty, pvBufferProperty?.getPointer(this), dwBufferPropertySize) }
    fun GetProperty(guidBufferProperty: CValue<GUID>, pvBufferProperty: CPointer<*>?, pdwBufferPropertySize: CPointer<*>?): Int = checkHresult(abiINSSBuffer3_11(ptr, guidBufferProperty, pvBufferProperty, pdwBufferPropertySize))
    fun GetProperty(guidBufferProperty: CValue<GUID>, pvBufferProperty: CValuesRef<*>?, pdwBufferPropertySize: CValuesRef<*>?): Int = memScoped { GetProperty(guidBufferProperty, pvBufferProperty?.getPointer(this), pdwBufferPropertySize?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc87ceaafu, 0x75beu, 0x4bc4u, 0x84ebac2798507672uL)
    }
}

interface INSSBuffer3Impl : INSSBuffer2Impl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc87ceaafu, 0x75beu, 0x4bc4u, 0x84ebac2798507672uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc87ceaafu, 0x75beu, 0x4bc4u, 0x84ebac2798507672uL), guidOf(0x4f528693u, 0x1035u, 0x43feu, 0xb428757561ad3a68uL), guidOf(0xe1cd3524u, 0x3d7u, 0x11d2u, 0x9eed006097d2d7cfuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INSSBuffer3Impl).GetLength(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as INSSBuffer3Impl).SetLength(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INSSBuffer3Impl).GetMaxLength(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INSSBuffer3Impl).GetBuffer(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as INSSBuffer3Impl).GetBufferAndLength(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as INSSBuffer3Impl).GetSampleProperties(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as INSSBuffer3Impl).SetSampleProperties(a0, a1) } },
                null,
                null,
            ))
        }
    }
}

private fun abiINSSBuffer4_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINSSBuffer4_13(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), address(a3))

open class INSSBuffer4(ptr: COpaquePointer) : INSSBuffer3(ptr) {
    fun GetPropertyCount(pcBufferProperties: CPointer<*>?): Int = checkHresult(abiINSSBuffer4_12(ptr, pcBufferProperties))
    fun GetPropertyCount(pcBufferProperties: CValuesRef<*>?): Int = memScoped { GetPropertyCount(pcBufferProperties?.getPointer(this)) }
    fun GetPropertyByIndex(dwBufferPropertyIndex: UInt, pguidBufferProperty: CPointer<*>?, pvBufferProperty: CPointer<*>?, pdwBufferPropertySize: CPointer<*>?): Int = checkHresult(abiINSSBuffer4_13(ptr, dwBufferPropertyIndex, pguidBufferProperty, pvBufferProperty, pdwBufferPropertySize))
    fun GetPropertyByIndex(dwBufferPropertyIndex: UInt, pguidBufferProperty: CValuesRef<*>?, pvBufferProperty: CValuesRef<*>?, pdwBufferPropertySize: CValuesRef<*>?): Int = memScoped { GetPropertyByIndex(dwBufferPropertyIndex, pguidBufferProperty?.getPointer(this), pvBufferProperty?.getPointer(this), pdwBufferPropertySize?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb6b8fd5au, 0x32e2u, 0x49d4u, 0xa910c26cc85465eduL)
    }
}

interface INSSBuffer4Impl : INSSBuffer3Impl {
    fun GetPropertyCount(pcBufferProperties: COpaquePointer?): Int
    fun GetPropertyByIndex(dwBufferPropertyIndex: UInt, pguidBufferProperty: COpaquePointer?, pvBufferProperty: COpaquePointer?, pdwBufferPropertySize: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb6b8fd5au, 0x32e2u, 0x49d4u, 0xa910c26cc85465eduL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb6b8fd5au, 0x32e2u, 0x49d4u, 0xa910c26cc85465eduL), guidOf(0xc87ceaafu, 0x75beu, 0x4bc4u, 0x84ebac2798507672uL), guidOf(0x4f528693u, 0x1035u, 0x43feu, 0xb428757561ad3a68uL), guidOf(0xe1cd3524u, 0x3d7u, 0x11d2u, 0x9eed006097d2d7cfuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INSSBuffer4Impl).GetLength(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as INSSBuffer4Impl).SetLength(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INSSBuffer4Impl).GetMaxLength(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INSSBuffer4Impl).GetBuffer(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as INSSBuffer4Impl).GetBufferAndLength(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as INSSBuffer4Impl).GetSampleProperties(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as INSSBuffer4Impl).SetSampleProperties(a0, a1) } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INSSBuffer4Impl).GetPropertyCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as INSSBuffer4Impl).GetPropertyByIndex(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIWMAddressAccess_3(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIWMAddressAccess_4(self: COpaquePointer?, a0: Int, a1: UInt, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1.toInt(), address(a2))

private fun abiIWMAddressAccess_5(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIWMAddressAccess_6(self: COpaquePointer?, a0: Int, a1: UInt): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1.toInt())

open class IWMAddressAccess(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetAccessEntryCount(aeType: Int, pcEntries: CPointer<*>?): Int = checkHresult(abiIWMAddressAccess_3(ptr, aeType, pcEntries))
    fun GetAccessEntryCount(aeType: Int, pcEntries: CValuesRef<*>?): Int = memScoped { GetAccessEntryCount(aeType, pcEntries?.getPointer(this)) }
    fun GetAccessEntry(aeType: Int, dwEntryNum: UInt, pAddrAccessEntry: CPointer<*>?): Int = checkHresult(abiIWMAddressAccess_4(ptr, aeType, dwEntryNum, pAddrAccessEntry))
    fun GetAccessEntry(aeType: Int, dwEntryNum: UInt, pAddrAccessEntry: CValuesRef<*>?): Int = memScoped { GetAccessEntry(aeType, dwEntryNum, pAddrAccessEntry?.getPointer(this)) }
    fun AddAccessEntry(aeType: Int, pAddrAccessEntry: CPointer<*>?): Int = checkHresult(abiIWMAddressAccess_5(ptr, aeType, pAddrAccessEntry))
    fun AddAccessEntry(aeType: Int, pAddrAccessEntry: CValuesRef<*>?): Int = memScoped { AddAccessEntry(aeType, pAddrAccessEntry?.getPointer(this)) }
    fun RemoveAccessEntry(aeType: Int, dwEntryNum: UInt): Int = checkHresult(abiIWMAddressAccess_6(ptr, aeType, dwEntryNum))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbb3c6389u, 0x1633u, 0x4e92u, 0xaf149f3173ba39d0uL)
    }
}

interface IWMAddressAccessImpl {
    fun GetAccessEntryCount(aeType: Int, pcEntries: COpaquePointer?): Int
    fun GetAccessEntry(aeType: Int, dwEntryNum: UInt, pAddrAccessEntry: COpaquePointer?): Int
    fun AddAccessEntry(aeType: Int, pAddrAccessEntry: COpaquePointer?): Int
    fun RemoveAccessEntry(aeType: Int, dwEntryNum: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbb3c6389u, 0x1633u, 0x4e92u, 0xaf149f3173ba39d0uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xbb3c6389u, 0x1633u, 0x4e92u, 0xaf149f3173ba39d0uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IWMAddressAccessImpl).GetAccessEntryCount(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IWMAddressAccessImpl).GetAccessEntry(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IWMAddressAccessImpl).AddAccessEntry(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: UInt -> implemented(self) { (it as IWMAddressAccessImpl).RemoveAccessEntry(a0, a1) } },
            ))
        }
    }
}

private fun abiIWMAddressAccess2_7(self: COpaquePointer?, a0: Int, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(self), a0, a1.toInt(), address(a2), address(a3))

private fun abiIWMAddressAccess2_8(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

open class IWMAddressAccess2(ptr: COpaquePointer) : IWMAddressAccess(ptr) {
    fun GetAccessEntryEx(aeType: Int, dwEntryNum: UInt, pbstrAddress: CPointer<*>?, pbstrMask: CPointer<*>?): Int = checkHresult(abiIWMAddressAccess2_7(ptr, aeType, dwEntryNum, pbstrAddress, pbstrMask))
    fun GetAccessEntryEx(aeType: Int, dwEntryNum: UInt, pbstrAddress: CValuesRef<*>?, pbstrMask: CValuesRef<*>?): Int = memScoped { GetAccessEntryEx(aeType, dwEntryNum, pbstrAddress?.getPointer(this), pbstrMask?.getPointer(this)) }
    fun AddAccessEntryEx(aeType: Int, bstrAddress: CPointer<*>?, bstrMask: CPointer<*>?): Int = checkHresult(abiIWMAddressAccess2_8(ptr, aeType, bstrAddress, bstrMask))
    fun AddAccessEntryEx(aeType: Int, bstrAddress: CValuesRef<*>?, bstrMask: CValuesRef<*>?): Int = memScoped { AddAccessEntryEx(aeType, bstrAddress?.getPointer(this), bstrMask?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x65a83fc2u, 0x3e98u, 0x4d4du, 0x81b52a742886b33duL)
    }
}

interface IWMAddressAccess2Impl : IWMAddressAccessImpl {
    fun GetAccessEntryEx(aeType: Int, dwEntryNum: UInt, pbstrAddress: COpaquePointer?, pbstrMask: COpaquePointer?): Int
    fun AddAccessEntryEx(aeType: Int, bstrAddress: COpaquePointer?, bstrMask: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x65a83fc2u, 0x3e98u, 0x4d4du, 0x81b52a742886b33duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x65a83fc2u, 0x3e98u, 0x4d4du, 0x81b52a742886b33duL), guidOf(0xbb3c6389u, 0x1633u, 0x4e92u, 0xaf149f3173ba39d0uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IWMAddressAccess2Impl).GetAccessEntryCount(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IWMAddressAccess2Impl).GetAccessEntry(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IWMAddressAccess2Impl).AddAccessEntry(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: UInt -> implemented(self) { (it as IWMAddressAccess2Impl).RemoveAccessEntry(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IWMAddressAccess2Impl).GetAccessEntryEx(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWMAddressAccess2Impl).AddAccessEntryEx(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIWMAuthorizer_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMAuthorizer_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIWMAuthorizer_5(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), address(a3))

open class IWMAuthorizer(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetCertCount(pcCerts: CPointer<*>?): Int = checkHresult(abiIWMAuthorizer_3(ptr, pcCerts))
    fun GetCertCount(pcCerts: CValuesRef<*>?): Int = memScoped { GetCertCount(pcCerts?.getPointer(this)) }
    fun GetCert(dwIndex: UInt, ppbCertData: CPointer<*>?): Int = checkHresult(abiIWMAuthorizer_4(ptr, dwIndex, ppbCertData))
    fun GetCert(dwIndex: UInt, ppbCertData: CValuesRef<*>?): Int = memScoped { GetCert(dwIndex, ppbCertData?.getPointer(this)) }
    fun GetSharedData(dwCertIndex: UInt, pbSharedData: CPointer<*>?, pbCert: CPointer<*>?, ppbSharedData: CPointer<*>?): Int = checkHresult(abiIWMAuthorizer_5(ptr, dwCertIndex, pbSharedData, pbCert, ppbSharedData))
    fun GetSharedData(dwCertIndex: UInt, pbSharedData: CValuesRef<*>?, pbCert: CValuesRef<*>?, ppbSharedData: CValuesRef<*>?): Int = memScoped { GetSharedData(dwCertIndex, pbSharedData?.getPointer(this), pbCert?.getPointer(this), ppbSharedData?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd9b67d36u, 0xa9adu, 0x4eb4u, 0xbaefdb284ef5504cuL)
    }
}

interface IWMAuthorizerImpl {
    fun GetCertCount(pcCerts: COpaquePointer?): Int
    fun GetCert(dwIndex: UInt, ppbCertData: COpaquePointer?): Int
    fun GetSharedData(dwCertIndex: UInt, pbSharedData: COpaquePointer?, pbCert: COpaquePointer?, ppbSharedData: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd9b67d36u, 0xa9adu, 0x4eb4u, 0xbaefdb284ef5504cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd9b67d36u, 0xa9adu, 0x4eb4u, 0xbaefdb284ef5504cuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMAuthorizerImpl).GetCertCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IWMAuthorizerImpl).GetCert(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IWMAuthorizerImpl).GetSharedData(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIWMBackupRestoreProps_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMBackupRestoreProps_4(self: COpaquePointer?, a0: UShort, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), address(a3), address(a4), address(a5))

private fun abiIWMBackupRestoreProps_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiIWMBackupRestoreProps_6(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?, a3: UShort): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int, Long, Int) -> Int>>()!!(address(self), address(a0), a1, address(a2), a3.toInt())

private fun abiIWMBackupRestoreProps_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMBackupRestoreProps_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IWMBackupRestoreProps(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetPropCount(pcProps: CPointer<*>?): Int = checkHresult(abiIWMBackupRestoreProps_3(ptr, pcProps))
    fun GetPropCount(pcProps: CValuesRef<*>?): Int = memScoped { GetPropCount(pcProps?.getPointer(this)) }
    fun GetPropByIndex(wIndex: UShort, pwszName: CPointer<*>?, pcchNameLen: CPointer<*>?, pType: CPointer<*>?, pValue: CPointer<*>?, pcbLength: CPointer<*>?): Int = checkHresult(abiIWMBackupRestoreProps_4(ptr, wIndex, pwszName, pcchNameLen, pType, pValue, pcbLength))
    fun GetPropByIndex(wIndex: UShort, pwszName: CValuesRef<*>?, pcchNameLen: CValuesRef<*>?, pType: CValuesRef<*>?, pValue: CValuesRef<*>?, pcbLength: CValuesRef<*>?): Int = memScoped { GetPropByIndex(wIndex, pwszName?.getPointer(this), pcchNameLen?.getPointer(this), pType?.getPointer(this), pValue?.getPointer(this), pcbLength?.getPointer(this)) }
    fun GetPropByName(pszName: CPointer<*>?, pType: CPointer<*>?, pValue: CPointer<*>?, pcbLength: CPointer<*>?): Int = checkHresult(abiIWMBackupRestoreProps_5(ptr, pszName, pType, pValue, pcbLength))
    fun GetPropByName(pszName: CValuesRef<*>?, pType: CValuesRef<*>?, pValue: CValuesRef<*>?, pcbLength: CValuesRef<*>?): Int = memScoped { GetPropByName(pszName?.getPointer(this), pType?.getPointer(this), pValue?.getPointer(this), pcbLength?.getPointer(this)) }
    fun SetProp(pszName: CPointer<*>?, Type: Int, pValue: CPointer<*>?, cbLength: UShort): Int = checkHresult(abiIWMBackupRestoreProps_6(ptr, pszName, Type, pValue, cbLength))
    fun SetProp(pszName: CValuesRef<*>?, Type: Int, pValue: CValuesRef<*>?, cbLength: UShort): Int = memScoped { SetProp(pszName?.getPointer(this), Type, pValue?.getPointer(this), cbLength) }
    fun RemoveProp(pcwszName: CPointer<*>?): Int = checkHresult(abiIWMBackupRestoreProps_7(ptr, pcwszName))
    fun RemoveProp(pcwszName: CValuesRef<*>?): Int = memScoped { RemoveProp(pcwszName?.getPointer(this)) }
    fun RemoveAllProps(): Int = checkHresult(abiIWMBackupRestoreProps_8(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3c8e0da6u, 0x996fu, 0x4ff3u, 0xa1af4838f9377e2euL)
    }
}

interface IWMBackupRestorePropsImpl {
    fun GetPropCount(pcProps: COpaquePointer?): Int
    fun GetPropByIndex(wIndex: UShort, pwszName: COpaquePointer?, pcchNameLen: COpaquePointer?, pType: COpaquePointer?, pValue: COpaquePointer?, pcbLength: COpaquePointer?): Int
    fun GetPropByName(pszName: COpaquePointer?, pType: COpaquePointer?, pValue: COpaquePointer?, pcbLength: COpaquePointer?): Int
    fun SetProp(pszName: COpaquePointer?, Type: Int, pValue: COpaquePointer?, cbLength: UShort): Int
    fun RemoveProp(pcwszName: COpaquePointer?): Int
    fun RemoveAllProps(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3c8e0da6u, 0x996fu, 0x4ff3u, 0xa1af4838f9377e2euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3c8e0da6u, 0x996fu, 0x4ff3u, 0xa1af4838f9377e2euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMBackupRestorePropsImpl).GetPropCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IWMBackupRestorePropsImpl).GetPropByIndex(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IWMBackupRestorePropsImpl).GetPropByName(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: UShort -> implemented(self) { (it as IWMBackupRestorePropsImpl).SetProp(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMBackupRestorePropsImpl).RemoveProp(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMBackupRestorePropsImpl).RemoveAllProps() } },
            ))
        }
    }
}

private fun abiIWMBandwidthSharing_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMBandwidthSharing_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMBandwidthSharing_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWMBandwidthSharing_9(self: COpaquePointer?, a0: UInt, a1: UInt): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1.toInt())

open class IWMBandwidthSharing(ptr: COpaquePointer) : IWMStreamList(ptr) {
    fun GetType(pguidType: CPointer<*>?): Int = checkHresult(abiIWMBandwidthSharing_6(ptr, pguidType))
    fun GetType(pguidType: CValuesRef<*>?): Int = memScoped { GetType(pguidType?.getPointer(this)) }
    fun SetType(guidType: CPointer<*>?): Int = checkHresult(abiIWMBandwidthSharing_7(ptr, guidType))
    fun SetType(guidType: CValuesRef<*>?): Int = memScoped { SetType(guidType?.getPointer(this)) }
    fun GetBandwidth(pdwBitrate: CPointer<*>?, pmsBufferWindow: CPointer<*>?): Int = checkHresult(abiIWMBandwidthSharing_8(ptr, pdwBitrate, pmsBufferWindow))
    fun GetBandwidth(pdwBitrate: CValuesRef<*>?, pmsBufferWindow: CValuesRef<*>?): Int = memScoped { GetBandwidth(pdwBitrate?.getPointer(this), pmsBufferWindow?.getPointer(this)) }
    fun SetBandwidth(dwBitrate: UInt, msBufferWindow: UInt): Int = checkHresult(abiIWMBandwidthSharing_9(ptr, dwBitrate, msBufferWindow))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xad694af1u, 0xf8d9u, 0x42f8u, 0xbc4770311b0c4f9euL)
    }
}

interface IWMBandwidthSharingImpl : IWMStreamListImpl {
    fun GetType(pguidType: COpaquePointer?): Int
    fun SetType(guidType: COpaquePointer?): Int
    fun GetBandwidth(pdwBitrate: COpaquePointer?, pmsBufferWindow: COpaquePointer?): Int
    fun SetBandwidth(dwBitrate: UInt, msBufferWindow: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xad694af1u, 0xf8d9u, 0x42f8u, 0xbc4770311b0c4f9euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xad694af1u, 0xf8d9u, 0x42f8u, 0xbc4770311b0c4f9euL), guidOf(0x96406bddu, 0x2b2bu, 0x11d3u, 0xb36b00c04f6108ffuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMBandwidthSharingImpl).GetStreams(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UShort -> implemented(self) { (it as IWMBandwidthSharingImpl).AddStream(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UShort -> implemented(self) { (it as IWMBandwidthSharingImpl).RemoveStream(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMBandwidthSharingImpl).GetType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMBandwidthSharingImpl).SetType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMBandwidthSharingImpl).GetBandwidth(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt -> implemented(self) { (it as IWMBandwidthSharingImpl).SetBandwidth(a0, a1) } },
            ))
        }
    }
}

private fun abiIWMClientConnections_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMClientConnections_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

open class IWMClientConnections(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetClientCount(pcClients: CPointer<*>?): Int = checkHresult(abiIWMClientConnections_3(ptr, pcClients))
    fun GetClientCount(pcClients: CValuesRef<*>?): Int = memScoped { GetClientCount(pcClients?.getPointer(this)) }
    fun GetClientProperties(dwClientNum: UInt, pClientProperties: CPointer<*>?): Int = checkHresult(abiIWMClientConnections_4(ptr, dwClientNum, pClientProperties))
    fun GetClientProperties(dwClientNum: UInt, pClientProperties: CValuesRef<*>?): Int = memScoped { GetClientProperties(dwClientNum, pClientProperties?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x73c66010u, 0xa299u, 0x41dfu, 0xb1f0ccf03b09c1c6uL)
    }
}

interface IWMClientConnectionsImpl {
    fun GetClientCount(pcClients: COpaquePointer?): Int
    fun GetClientProperties(dwClientNum: UInt, pClientProperties: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x73c66010u, 0xa299u, 0x41dfu, 0xb1f0ccf03b09c1c6uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x73c66010u, 0xa299u, 0x41dfu, 0xb1f0ccf03b09c1c6uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMClientConnectionsImpl).GetClientCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IWMClientConnectionsImpl).GetClientProperties(a0, a1) } },
            ))
        }
    }
}

private fun abiIWMClientConnections2_5(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?, a6: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), address(a3), address(a4), address(a5), address(a6))

open class IWMClientConnections2(ptr: COpaquePointer) : IWMClientConnections(ptr) {
    fun GetClientInfo(dwClientNum: UInt, pwszNetworkAddress: CPointer<*>?, pcchNetworkAddress: CPointer<*>?, pwszPort: CPointer<*>?, pcchPort: CPointer<*>?, pwszDNSName: CPointer<*>?, pcchDNSName: CPointer<*>?): Int = checkHresult(abiIWMClientConnections2_5(ptr, dwClientNum, pwszNetworkAddress, pcchNetworkAddress, pwszPort, pcchPort, pwszDNSName, pcchDNSName))
    fun GetClientInfo(dwClientNum: UInt, pwszNetworkAddress: CValuesRef<*>?, pcchNetworkAddress: CValuesRef<*>?, pwszPort: CValuesRef<*>?, pcchPort: CValuesRef<*>?, pwszDNSName: CValuesRef<*>?, pcchDNSName: CValuesRef<*>?): Int = memScoped { GetClientInfo(dwClientNum, pwszNetworkAddress?.getPointer(this), pcchNetworkAddress?.getPointer(this), pwszPort?.getPointer(this), pcchPort?.getPointer(this), pwszDNSName?.getPointer(this), pcchDNSName?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4091571eu, 0x4701u, 0x4593u, 0xbb3dd5f5f0c74246uL)
    }
}

interface IWMClientConnections2Impl : IWMClientConnectionsImpl {
    fun GetClientInfo(dwClientNum: UInt, pwszNetworkAddress: COpaquePointer?, pcchNetworkAddress: COpaquePointer?, pwszPort: COpaquePointer?, pcchPort: COpaquePointer?, pwszDNSName: COpaquePointer?, pcchDNSName: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4091571eu, 0x4701u, 0x4593u, 0xbb3dd5f5f0c74246uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x4091571eu, 0x4701u, 0x4593u, 0xbb3dd5f5f0c74246uL), guidOf(0x73c66010u, 0xa299u, 0x41dfu, 0xb1f0ccf03b09c1c6uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMClientConnections2Impl).GetClientCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IWMClientConnections2Impl).GetClientProperties(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as IWMClientConnections2Impl).GetClientInfo(a0, a1, a2, a3, a4, a5, a6) } },
            ))
        }
    }
}

private fun abiIWMCodecInfo_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWMCodecInfo_4(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiIWMCodecInfo_5(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt, a3: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt(), address(a3))

open class IWMCodecInfo(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetCodecInfoCount(guidType: CPointer<*>?, pcCodecs: CPointer<*>?): Int = checkHresult(abiIWMCodecInfo_3(ptr, guidType, pcCodecs))
    fun GetCodecInfoCount(guidType: CValuesRef<*>?, pcCodecs: CValuesRef<*>?): Int = memScoped { GetCodecInfoCount(guidType?.getPointer(this), pcCodecs?.getPointer(this)) }
    fun GetCodecFormatCount(guidType: CPointer<*>?, dwCodecIndex: UInt, pcFormat: CPointer<*>?): Int = checkHresult(abiIWMCodecInfo_4(ptr, guidType, dwCodecIndex, pcFormat))
    fun GetCodecFormatCount(guidType: CValuesRef<*>?, dwCodecIndex: UInt, pcFormat: CValuesRef<*>?): Int = memScoped { GetCodecFormatCount(guidType?.getPointer(this), dwCodecIndex, pcFormat?.getPointer(this)) }
    fun GetCodecFormat(guidType: CPointer<*>?, dwCodecIndex: UInt, dwFormatIndex: UInt, ppIStreamConfig: CPointer<*>?): Int = checkHresult(abiIWMCodecInfo_5(ptr, guidType, dwCodecIndex, dwFormatIndex, ppIStreamConfig))
    fun GetCodecFormat(guidType: CValuesRef<*>?, dwCodecIndex: UInt, dwFormatIndex: UInt, ppIStreamConfig: CValuesRef<*>?): Int = memScoped { GetCodecFormat(guidType?.getPointer(this), dwCodecIndex, dwFormatIndex, ppIStreamConfig?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa970f41eu, 0x34deu, 0x4a98u, 0xb3bae4b3ca7528f0uL)
    }
}

interface IWMCodecInfoImpl {
    fun GetCodecInfoCount(guidType: COpaquePointer?, pcCodecs: COpaquePointer?): Int
    fun GetCodecFormatCount(guidType: COpaquePointer?, dwCodecIndex: UInt, pcFormat: COpaquePointer?): Int
    fun GetCodecFormat(guidType: COpaquePointer?, dwCodecIndex: UInt, dwFormatIndex: UInt, ppIStreamConfig: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa970f41eu, 0x34deu, 0x4a98u, 0xb3bae4b3ca7528f0uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa970f41eu, 0x34deu, 0x4a98u, 0xb3bae4b3ca7528f0uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMCodecInfoImpl).GetCodecInfoCount(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IWMCodecInfoImpl).GetCodecFormatCount(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IWMCodecInfoImpl).GetCodecFormat(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIWMCodecInfo2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3))

private fun abiIWMCodecInfo2_7(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int, Int, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt(), address(a3), address(a4), address(a5))

open class IWMCodecInfo2(ptr: COpaquePointer) : IWMCodecInfo(ptr) {
    fun GetCodecName(guidType: CPointer<*>?, dwCodecIndex: UInt, wszName: CPointer<*>?, pcchName: CPointer<*>?): Int = checkHresult(abiIWMCodecInfo2_6(ptr, guidType, dwCodecIndex, wszName, pcchName))
    fun GetCodecName(guidType: CValuesRef<*>?, dwCodecIndex: UInt, wszName: CValuesRef<*>?, pcchName: CValuesRef<*>?): Int = memScoped { GetCodecName(guidType?.getPointer(this), dwCodecIndex, wszName?.getPointer(this), pcchName?.getPointer(this)) }
    fun GetCodecFormatDesc(guidType: CPointer<*>?, dwCodecIndex: UInt, dwFormatIndex: UInt, ppIStreamConfig: CPointer<*>?, wszDesc: CPointer<*>?, pcchDesc: CPointer<*>?): Int = checkHresult(abiIWMCodecInfo2_7(ptr, guidType, dwCodecIndex, dwFormatIndex, ppIStreamConfig, wszDesc, pcchDesc))
    fun GetCodecFormatDesc(guidType: CValuesRef<*>?, dwCodecIndex: UInt, dwFormatIndex: UInt, ppIStreamConfig: CValuesRef<*>?, wszDesc: CValuesRef<*>?, pcchDesc: CValuesRef<*>?): Int = memScoped { GetCodecFormatDesc(guidType?.getPointer(this), dwCodecIndex, dwFormatIndex, ppIStreamConfig?.getPointer(this), wszDesc?.getPointer(this), pcchDesc?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xaa65e273u, 0xb686u, 0x4056u, 0x91ecdd768d4df710uL)
    }
}

interface IWMCodecInfo2Impl : IWMCodecInfoImpl {
    fun GetCodecName(guidType: COpaquePointer?, dwCodecIndex: UInt, wszName: COpaquePointer?, pcchName: COpaquePointer?): Int
    fun GetCodecFormatDesc(guidType: COpaquePointer?, dwCodecIndex: UInt, dwFormatIndex: UInt, ppIStreamConfig: COpaquePointer?, wszDesc: COpaquePointer?, pcchDesc: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xaa65e273u, 0xb686u, 0x4056u, 0x91ecdd768d4df710uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xaa65e273u, 0xb686u, 0x4056u, 0x91ecdd768d4df710uL), guidOf(0xa970f41eu, 0x34deu, 0x4a98u, 0xb3bae4b3ca7528f0uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMCodecInfo2Impl).GetCodecInfoCount(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IWMCodecInfo2Impl).GetCodecFormatCount(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IWMCodecInfo2Impl).GetCodecFormat(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IWMCodecInfo2Impl).GetCodecName(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IWMCodecInfo2Impl).GetCodecFormatDesc(a0, a1, a2, a3, a4, a5) } },
            ))
        }
    }
}

private fun abiIWMCodecInfo3_8(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?, a6: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Int, Int, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt(), address(a3), address(a4), address(a5), address(a6))

private fun abiIWMCodecInfo3_9(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3), address(a4), address(a5))

private fun abiIWMCodecInfo3_10(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: Int, a4: CPointer<*>?, a5: UInt): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Int, Long, Int, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), a3, address(a4), a5.toInt())

private fun abiIWMCodecInfo3_11(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3), address(a4), address(a5))

open class IWMCodecInfo3(ptr: COpaquePointer) : IWMCodecInfo2(ptr) {
    fun GetCodecFormatProp(guidType: CPointer<*>?, dwCodecIndex: UInt, dwFormatIndex: UInt, pszName: CPointer<*>?, pType: CPointer<*>?, pValue: CPointer<*>?, pdwSize: CPointer<*>?): Int = checkHresult(abiIWMCodecInfo3_8(ptr, guidType, dwCodecIndex, dwFormatIndex, pszName, pType, pValue, pdwSize))
    fun GetCodecFormatProp(guidType: CValuesRef<*>?, dwCodecIndex: UInt, dwFormatIndex: UInt, pszName: CValuesRef<*>?, pType: CValuesRef<*>?, pValue: CValuesRef<*>?, pdwSize: CValuesRef<*>?): Int = memScoped { GetCodecFormatProp(guidType?.getPointer(this), dwCodecIndex, dwFormatIndex, pszName?.getPointer(this), pType?.getPointer(this), pValue?.getPointer(this), pdwSize?.getPointer(this)) }
    fun GetCodecProp(guidType: CPointer<*>?, dwCodecIndex: UInt, pszName: CPointer<*>?, pType: CPointer<*>?, pValue: CPointer<*>?, pdwSize: CPointer<*>?): Int = checkHresult(abiIWMCodecInfo3_9(ptr, guidType, dwCodecIndex, pszName, pType, pValue, pdwSize))
    fun GetCodecProp(guidType: CValuesRef<*>?, dwCodecIndex: UInt, pszName: CValuesRef<*>?, pType: CValuesRef<*>?, pValue: CValuesRef<*>?, pdwSize: CValuesRef<*>?): Int = memScoped { GetCodecProp(guidType?.getPointer(this), dwCodecIndex, pszName?.getPointer(this), pType?.getPointer(this), pValue?.getPointer(this), pdwSize?.getPointer(this)) }
    fun SetCodecEnumerationSetting(guidType: CPointer<*>?, dwCodecIndex: UInt, pszName: CPointer<*>?, Type: Int, pValue: CPointer<*>?, dwSize: UInt): Int = checkHresult(abiIWMCodecInfo3_10(ptr, guidType, dwCodecIndex, pszName, Type, pValue, dwSize))
    fun SetCodecEnumerationSetting(guidType: CValuesRef<*>?, dwCodecIndex: UInt, pszName: CValuesRef<*>?, Type: Int, pValue: CValuesRef<*>?, dwSize: UInt): Int = memScoped { SetCodecEnumerationSetting(guidType?.getPointer(this), dwCodecIndex, pszName?.getPointer(this), Type, pValue?.getPointer(this), dwSize) }
    fun GetCodecEnumerationSetting(guidType: CPointer<*>?, dwCodecIndex: UInt, pszName: CPointer<*>?, pType: CPointer<*>?, pValue: CPointer<*>?, pdwSize: CPointer<*>?): Int = checkHresult(abiIWMCodecInfo3_11(ptr, guidType, dwCodecIndex, pszName, pType, pValue, pdwSize))
    fun GetCodecEnumerationSetting(guidType: CValuesRef<*>?, dwCodecIndex: UInt, pszName: CValuesRef<*>?, pType: CValuesRef<*>?, pValue: CValuesRef<*>?, pdwSize: CValuesRef<*>?): Int = memScoped { GetCodecEnumerationSetting(guidType?.getPointer(this), dwCodecIndex, pszName?.getPointer(this), pType?.getPointer(this), pValue?.getPointer(this), pdwSize?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7e51f487u, 0x4d93u, 0x4f98u, 0x8ab427d0565adc51uL)
    }
}

interface IWMCodecInfo3Impl : IWMCodecInfo2Impl {
    fun GetCodecFormatProp(guidType: COpaquePointer?, dwCodecIndex: UInt, dwFormatIndex: UInt, pszName: COpaquePointer?, pType: COpaquePointer?, pValue: COpaquePointer?, pdwSize: COpaquePointer?): Int
    fun GetCodecProp(guidType: COpaquePointer?, dwCodecIndex: UInt, pszName: COpaquePointer?, pType: COpaquePointer?, pValue: COpaquePointer?, pdwSize: COpaquePointer?): Int
    fun SetCodecEnumerationSetting(guidType: COpaquePointer?, dwCodecIndex: UInt, pszName: COpaquePointer?, Type: Int, pValue: COpaquePointer?, dwSize: UInt): Int
    fun GetCodecEnumerationSetting(guidType: COpaquePointer?, dwCodecIndex: UInt, pszName: COpaquePointer?, pType: COpaquePointer?, pValue: COpaquePointer?, pdwSize: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7e51f487u, 0x4d93u, 0x4f98u, 0x8ab427d0565adc51uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x7e51f487u, 0x4d93u, 0x4f98u, 0x8ab427d0565adc51uL), guidOf(0xaa65e273u, 0xb686u, 0x4056u, 0x91ecdd768d4df710uL), guidOf(0xa970f41eu, 0x34deu, 0x4a98u, 0xb3bae4b3ca7528f0uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMCodecInfo3Impl).GetCodecInfoCount(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IWMCodecInfo3Impl).GetCodecFormatCount(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IWMCodecInfo3Impl).GetCodecFormat(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IWMCodecInfo3Impl).GetCodecName(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IWMCodecInfo3Impl).GetCodecFormatDesc(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as IWMCodecInfo3Impl).GetCodecFormatProp(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IWMCodecInfo3Impl).GetCodecProp(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: Int, a4: COpaquePointer?, a5: UInt -> implemented(self) { (it as IWMCodecInfo3Impl).SetCodecEnumerationSetting(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IWMCodecInfo3Impl).GetCodecEnumerationSetting(a0, a1, a2, a3, a4, a5) } },
            ))
        }
    }
}

private fun abiIWMCredentialCallback_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: UInt, a4: CPointer<*>?, a5: UInt, a6: Int, a7: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long, Int, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), a3.toInt(), address(a4), a5.toInt(), a6, address(a7))

open class IWMCredentialCallback(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun AcquireCredentials(pwszRealm: CPointer<*>?, pwszSite: CPointer<*>?, pwszUser: CPointer<*>?, cchUser: UInt, pwszPassword: CPointer<*>?, cchPassword: UInt, hrStatus: Int, pdwFlags: CPointer<*>?): Int = checkHresult(abiIWMCredentialCallback_3(ptr, pwszRealm, pwszSite, pwszUser, cchUser, pwszPassword, cchPassword, hrStatus, pdwFlags))
    fun AcquireCredentials(pwszRealm: CValuesRef<*>?, pwszSite: CValuesRef<*>?, pwszUser: CValuesRef<*>?, cchUser: UInt, pwszPassword: CValuesRef<*>?, cchPassword: UInt, hrStatus: Int, pdwFlags: CValuesRef<*>?): Int = memScoped { AcquireCredentials(pwszRealm?.getPointer(this), pwszSite?.getPointer(this), pwszUser?.getPointer(this), cchUser, pwszPassword?.getPointer(this), cchPassword, hrStatus, pdwFlags?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x342e0eb7u, 0xe651u, 0x450cu, 0x975b2ace2c90c48euL)
    }
}

interface IWMCredentialCallbackImpl {
    fun AcquireCredentials(pwszRealm: COpaquePointer?, pwszSite: COpaquePointer?, pwszUser: COpaquePointer?, cchUser: UInt, pwszPassword: COpaquePointer?, cchPassword: UInt, hrStatus: Int, pdwFlags: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x342e0eb7u, 0xe651u, 0x450cu, 0x975b2ace2c90c48euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x342e0eb7u, 0xe651u, 0x450cu, 0x975b2ace2c90c48euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer?, a5: UInt, a6: Int, a7: COpaquePointer? -> implemented(self) { (it as IWMCredentialCallbackImpl).AcquireCredentials(a0, a1, a2, a3, a4, a5, a6, a7) } },
            ))
        }
    }
}

private fun abiIWMDRMEditor_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

open class IWMDRMEditor(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetDRMProperty(pwstrName: CPointer<*>?, pdwType: CPointer<*>?, pValue: CPointer<*>?, pcbLength: CPointer<*>?): Int = checkHresult(abiIWMDRMEditor_3(ptr, pwstrName, pdwType, pValue, pcbLength))
    fun GetDRMProperty(pwstrName: CValuesRef<*>?, pdwType: CValuesRef<*>?, pValue: CValuesRef<*>?, pcbLength: CValuesRef<*>?): Int = memScoped { GetDRMProperty(pwstrName?.getPointer(this), pdwType?.getPointer(this), pValue?.getPointer(this), pcbLength?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xff130ebcu, 0xa6c3u, 0x42a6u, 0xb401c3382c3e08b3uL)
    }
}

interface IWMDRMEditorImpl {
    fun GetDRMProperty(pwstrName: COpaquePointer?, pdwType: COpaquePointer?, pValue: COpaquePointer?, pcbLength: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xff130ebcu, 0xa6c3u, 0x42a6u, 0xb401c3382c3e08b3uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xff130ebcu, 0xa6c3u, 0x42a6u, 0xb401c3382c3e08b3uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IWMDRMEditorImpl).GetDRMProperty(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIWMDRMMessageParser_3(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3))

private fun abiIWMDRMMessageParser_4(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3), address(a4))

open class IWMDRMMessageParser(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun ParseRegistrationReqMsg(pbRegistrationReqMsg: CPointer<*>?, cbRegistrationReqMsg: UInt, ppDeviceCert: CPointer<*>?, pDeviceSerialNumber: CPointer<*>?): Int = checkHresult(abiIWMDRMMessageParser_3(ptr, pbRegistrationReqMsg, cbRegistrationReqMsg, ppDeviceCert, pDeviceSerialNumber))
    fun ParseRegistrationReqMsg(pbRegistrationReqMsg: CValuesRef<*>?, cbRegistrationReqMsg: UInt, ppDeviceCert: CValuesRef<*>?, pDeviceSerialNumber: CValuesRef<*>?): Int = memScoped { ParseRegistrationReqMsg(pbRegistrationReqMsg?.getPointer(this), cbRegistrationReqMsg, ppDeviceCert?.getPointer(this), pDeviceSerialNumber?.getPointer(this)) }
    fun ParseLicenseRequestMsg(pbLicenseRequestMsg: CPointer<*>?, cbLicenseRequestMsg: UInt, ppDeviceCert: CPointer<*>?, pDeviceSerialNumber: CPointer<*>?, pbstrAction: CPointer<*>?): Int = checkHresult(abiIWMDRMMessageParser_4(ptr, pbLicenseRequestMsg, cbLicenseRequestMsg, ppDeviceCert, pDeviceSerialNumber, pbstrAction))
    fun ParseLicenseRequestMsg(pbLicenseRequestMsg: CValuesRef<*>?, cbLicenseRequestMsg: UInt, ppDeviceCert: CValuesRef<*>?, pDeviceSerialNumber: CValuesRef<*>?, pbstrAction: CValuesRef<*>?): Int = memScoped { ParseLicenseRequestMsg(pbLicenseRequestMsg?.getPointer(this), cbLicenseRequestMsg, ppDeviceCert?.getPointer(this), pDeviceSerialNumber?.getPointer(this), pbstrAction?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa73a0072u, 0x25a0u, 0x4c99u, 0xb4a5ede8101a6c39uL)
    }
}

interface IWMDRMMessageParserImpl {
    fun ParseRegistrationReqMsg(pbRegistrationReqMsg: COpaquePointer?, cbRegistrationReqMsg: UInt, ppDeviceCert: COpaquePointer?, pDeviceSerialNumber: COpaquePointer?): Int
    fun ParseLicenseRequestMsg(pbLicenseRequestMsg: COpaquePointer?, cbLicenseRequestMsg: UInt, ppDeviceCert: COpaquePointer?, pDeviceSerialNumber: COpaquePointer?, pbstrAction: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa73a0072u, 0x25a0u, 0x4c99u, 0xb4a5ede8101a6c39uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa73a0072u, 0x25a0u, 0x4c99u, 0xb4a5ede8101a6c39uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IWMDRMMessageParserImpl).ParseRegistrationReqMsg(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IWMDRMMessageParserImpl).ParseLicenseRequestMsg(a0, a1, a2, a3, a4) } },
            ))
        }
    }
}

private fun abiIWMDRMReader_3(self: COpaquePointer?, a0: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIWMDRMReader_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWMDRMReader_5(self: COpaquePointer?, a0: UInt): Int = method(self, 5).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIWMDRMReader_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWMDRMReader_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWMDRMReader_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWMDRMReader_9(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?, a3: UShort): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Int, Long, Int) -> Int>>()!!(address(self), address(a0), a1, address(a2), a3.toInt())

private fun abiIWMDRMReader_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

open class IWMDRMReader(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun AcquireLicense(dwFlags: UInt): Int = checkHresult(abiIWMDRMReader_3(ptr, dwFlags))
    fun CancelLicenseAcquisition(): Int = checkHresult(abiIWMDRMReader_4(ptr))
    fun Individualize(dwFlags: UInt): Int = checkHresult(abiIWMDRMReader_5(ptr, dwFlags))
    fun CancelIndividualization(): Int = checkHresult(abiIWMDRMReader_6(ptr))
    fun MonitorLicenseAcquisition(): Int = checkHresult(abiIWMDRMReader_7(ptr))
    fun CancelMonitorLicenseAcquisition(): Int = checkHresult(abiIWMDRMReader_8(ptr))
    fun SetDRMProperty(pwstrName: CPointer<*>?, dwType: Int, pValue: CPointer<*>?, cbLength: UShort): Int = checkHresult(abiIWMDRMReader_9(ptr, pwstrName, dwType, pValue, cbLength))
    fun SetDRMProperty(pwstrName: CValuesRef<*>?, dwType: Int, pValue: CValuesRef<*>?, cbLength: UShort): Int = memScoped { SetDRMProperty(pwstrName?.getPointer(this), dwType, pValue?.getPointer(this), cbLength) }
    fun GetDRMProperty(pwstrName: CPointer<*>?, pdwType: CPointer<*>?, pValue: CPointer<*>?, pcbLength: CPointer<*>?): Int = checkHresult(abiIWMDRMReader_10(ptr, pwstrName, pdwType, pValue, pcbLength))
    fun GetDRMProperty(pwstrName: CValuesRef<*>?, pdwType: CValuesRef<*>?, pValue: CValuesRef<*>?, pcbLength: CValuesRef<*>?): Int = memScoped { GetDRMProperty(pwstrName?.getPointer(this), pdwType?.getPointer(this), pValue?.getPointer(this), pcbLength?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd2827540u, 0x3ee7u, 0x432cu, 0xb14cdc17f085d3b3uL)
    }
}

interface IWMDRMReaderImpl {
    fun AcquireLicense(dwFlags: UInt): Int
    fun CancelLicenseAcquisition(): Int
    fun Individualize(dwFlags: UInt): Int
    fun CancelIndividualization(): Int
    fun MonitorLicenseAcquisition(): Int
    fun CancelMonitorLicenseAcquisition(): Int
    fun SetDRMProperty(pwstrName: COpaquePointer?, dwType: Int, pValue: COpaquePointer?, cbLength: UShort): Int
    fun GetDRMProperty(pwstrName: COpaquePointer?, pdwType: COpaquePointer?, pValue: COpaquePointer?, pcbLength: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd2827540u, 0x3ee7u, 0x432cu, 0xb14cdc17f085d3b3uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd2827540u, 0x3ee7u, 0x432cu, 0xb14cdc17f085d3b3uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IWMDRMReaderImpl).AcquireLicense(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMDRMReaderImpl).CancelLicenseAcquisition() } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IWMDRMReaderImpl).Individualize(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMDRMReaderImpl).CancelIndividualization() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMDRMReaderImpl).MonitorLicenseAcquisition() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMDRMReaderImpl).CancelMonitorLicenseAcquisition() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: UShort -> implemented(self) { (it as IWMDRMReaderImpl).SetDRMProperty(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IWMDRMReaderImpl).GetDRMProperty(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIWMDRMReader2_11(self: COpaquePointer?, a0: Int): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIWMDRMReader2_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIWMDRMReader2_13(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIWMDRMReader2_14(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IWMDRMReader2(ptr: COpaquePointer) : IWMDRMReader(ptr) {
    fun SetEvaluateOutputLevelLicenses(fEvaluate: Int): Int = checkHresult(abiIWMDRMReader2_11(ptr, fEvaluate))
    fun GetPlayOutputLevels(pPlayOPL: CPointer<*>?, pcbLength: CPointer<*>?, pdwMinAppComplianceLevel: CPointer<*>?): Int = checkHresult(abiIWMDRMReader2_12(ptr, pPlayOPL, pcbLength, pdwMinAppComplianceLevel))
    fun GetPlayOutputLevels(pPlayOPL: CValuesRef<*>?, pcbLength: CValuesRef<*>?, pdwMinAppComplianceLevel: CValuesRef<*>?): Int = memScoped { GetPlayOutputLevels(pPlayOPL?.getPointer(this), pcbLength?.getPointer(this), pdwMinAppComplianceLevel?.getPointer(this)) }
    fun GetCopyOutputLevels(pCopyOPL: CPointer<*>?, pcbLength: CPointer<*>?, pdwMinAppComplianceLevel: CPointer<*>?): Int = checkHresult(abiIWMDRMReader2_13(ptr, pCopyOPL, pcbLength, pdwMinAppComplianceLevel))
    fun GetCopyOutputLevels(pCopyOPL: CValuesRef<*>?, pcbLength: CValuesRef<*>?, pdwMinAppComplianceLevel: CValuesRef<*>?): Int = memScoped { GetCopyOutputLevels(pCopyOPL?.getPointer(this), pcbLength?.getPointer(this), pdwMinAppComplianceLevel?.getPointer(this)) }
    fun TryNextLicense(): Int = checkHresult(abiIWMDRMReader2_14(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbefe7a75u, 0x9f1du, 0x4075u, 0xb9d9a3c37bda49a0uL)
    }
}

interface IWMDRMReader2Impl : IWMDRMReaderImpl {
    fun SetEvaluateOutputLevelLicenses(fEvaluate: Int): Int
    fun GetPlayOutputLevels(pPlayOPL: COpaquePointer?, pcbLength: COpaquePointer?, pdwMinAppComplianceLevel: COpaquePointer?): Int
    fun GetCopyOutputLevels(pCopyOPL: COpaquePointer?, pcbLength: COpaquePointer?, pdwMinAppComplianceLevel: COpaquePointer?): Int
    fun TryNextLicense(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbefe7a75u, 0x9f1du, 0x4075u, 0xb9d9a3c37bda49a0uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xbefe7a75u, 0x9f1du, 0x4075u, 0xb9d9a3c37bda49a0uL), guidOf(0xd2827540u, 0x3ee7u, 0x432cu, 0xb14cdc17f085d3b3uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IWMDRMReader2Impl).AcquireLicense(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMDRMReader2Impl).CancelLicenseAcquisition() } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IWMDRMReader2Impl).Individualize(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMDRMReader2Impl).CancelIndividualization() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMDRMReader2Impl).MonitorLicenseAcquisition() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMDRMReader2Impl).CancelMonitorLicenseAcquisition() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: UShort -> implemented(self) { (it as IWMDRMReader2Impl).SetDRMProperty(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IWMDRMReader2Impl).GetDRMProperty(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IWMDRMReader2Impl).SetEvaluateOutputLevelLicenses(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWMDRMReader2Impl).GetPlayOutputLevels(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWMDRMReader2Impl).GetCopyOutputLevels(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMDRMReader2Impl).TryNextLicense() } },
            ))
        }
    }
}

private fun abiIWMDRMReader3_15(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IWMDRMReader3(ptr: COpaquePointer) : IWMDRMReader2(ptr) {
    fun GetInclusionList(ppGuids: CPointer<*>?, pcGuids: CPointer<*>?): Int = checkHresult(abiIWMDRMReader3_15(ptr, ppGuids, pcGuids))
    fun GetInclusionList(ppGuids: CValuesRef<*>?, pcGuids: CValuesRef<*>?): Int = memScoped { GetInclusionList(ppGuids?.getPointer(this), pcGuids?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe08672deu, 0xf1e7u, 0x4ff4u, 0xa0a3fc4b08e4caf8uL)
    }
}

interface IWMDRMReader3Impl : IWMDRMReader2Impl {
    fun GetInclusionList(ppGuids: COpaquePointer?, pcGuids: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe08672deu, 0xf1e7u, 0x4ff4u, 0xa0a3fc4b08e4caf8uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xe08672deu, 0xf1e7u, 0x4ff4u, 0xa0a3fc4b08e4caf8uL), guidOf(0xbefe7a75u, 0x9f1du, 0x4075u, 0xb9d9a3c37bda49a0uL), guidOf(0xd2827540u, 0x3ee7u, 0x432cu, 0xb14cdc17f085d3b3uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IWMDRMReader3Impl).AcquireLicense(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMDRMReader3Impl).CancelLicenseAcquisition() } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IWMDRMReader3Impl).Individualize(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMDRMReader3Impl).CancelIndividualization() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMDRMReader3Impl).MonitorLicenseAcquisition() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMDRMReader3Impl).CancelMonitorLicenseAcquisition() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: UShort -> implemented(self) { (it as IWMDRMReader3Impl).SetDRMProperty(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IWMDRMReader3Impl).GetDRMProperty(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IWMDRMReader3Impl).SetEvaluateOutputLevelLicenses(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWMDRMReader3Impl).GetPlayOutputLevels(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWMDRMReader3Impl).GetCopyOutputLevels(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMDRMReader3Impl).TryNextLicense() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMDRMReader3Impl).GetInclusionList(a0, a1) } },
            ))
        }
    }
}

private fun abiIWMDRMTranscryptionManager_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IWMDRMTranscryptionManager(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun CreateTranscryptor(ppTranscryptor: CPointer<*>?): Int = checkHresult(abiIWMDRMTranscryptionManager_3(ptr, ppTranscryptor))
    fun CreateTranscryptor(ppTranscryptor: CValuesRef<*>?): Int = memScoped { CreateTranscryptor(ppTranscryptor?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb1a887b2u, 0xa4f0u, 0x407au, 0xb02eefbd23bbecdfuL)
    }
}

interface IWMDRMTranscryptionManagerImpl {
    fun CreateTranscryptor(ppTranscryptor: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb1a887b2u, 0xa4f0u, 0x407au, 0xb02eefbd23bbecdfuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb1a887b2u, 0xa4f0u, 0x407au, 0xb02eefbd23bbecdfuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMDRMTranscryptionManagerImpl).CreateTranscryptor(a0) } },
            ))
        }
    }
}

private fun abiIWMDRMTranscryptor_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3), address(a4), address(a5))

private fun abiIWMDRMTranscryptor_4(self: COpaquePointer?, a0: ULong): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0.toLong())

private fun abiIWMDRMTranscryptor_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWMDRMTranscryptor_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IWMDRMTranscryptor(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Initialize(bstrFileName: CPointer<*>?, pbLicenseRequestMsg: CPointer<*>?, cbLicenseRequestMsg: UInt, ppLicenseResponseMsg: CPointer<*>?, pCallback: CPointer<*>?, pvContext: CPointer<*>?): Int = checkHresult(abiIWMDRMTranscryptor_3(ptr, bstrFileName, pbLicenseRequestMsg, cbLicenseRequestMsg, ppLicenseResponseMsg, pCallback, pvContext))
    fun Initialize(bstrFileName: CValuesRef<*>?, pbLicenseRequestMsg: CValuesRef<*>?, cbLicenseRequestMsg: UInt, ppLicenseResponseMsg: CValuesRef<*>?, pCallback: CValuesRef<*>?, pvContext: CValuesRef<*>?): Int = memScoped { Initialize(bstrFileName?.getPointer(this), pbLicenseRequestMsg?.getPointer(this), cbLicenseRequestMsg, ppLicenseResponseMsg?.getPointer(this), pCallback?.getPointer(this), pvContext?.getPointer(this)) }
    fun Seek(hnsTime: ULong): Int = checkHresult(abiIWMDRMTranscryptor_4(ptr, hnsTime))
    fun Read(pbData: CPointer<*>?, pcbData: CPointer<*>?): Int = checkHresult(abiIWMDRMTranscryptor_5(ptr, pbData, pcbData))
    fun Read(pbData: CValuesRef<*>?, pcbData: CValuesRef<*>?): Int = memScoped { Read(pbData?.getPointer(this), pcbData?.getPointer(this)) }
    fun Close(): Int = checkHresult(abiIWMDRMTranscryptor_6(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x69059850u, 0x6e6fu, 0x4bb2u, 0x806f71863ddfc471uL)
    }
}

interface IWMDRMTranscryptorImpl {
    fun Initialize(bstrFileName: COpaquePointer?, pbLicenseRequestMsg: COpaquePointer?, cbLicenseRequestMsg: UInt, ppLicenseResponseMsg: COpaquePointer?, pCallback: COpaquePointer?, pvContext: COpaquePointer?): Int
    fun Seek(hnsTime: ULong): Int
    fun Read(pbData: COpaquePointer?, pcbData: COpaquePointer?): Int
    fun Close(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x69059850u, 0x6e6fu, 0x4bb2u, 0x806f71863ddfc471uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x69059850u, 0x6e6fu, 0x4bb2u, 0x806f71863ddfc471uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IWMDRMTranscryptorImpl).Initialize(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as IWMDRMTranscryptorImpl).Seek(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMDRMTranscryptorImpl).Read(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMDRMTranscryptorImpl).Close() } },
            ))
        }
    }
}

private fun abiIWMDRMTranscryptor2_7(self: COpaquePointer?, a0: ULong, a1: ULong, a2: Float, a3: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Float, Int) -> Int>>()!!(address(self), a0.toLong(), a1.toLong(), a2, a3)

private fun abiIWMDRMTranscryptor2_8(self: COpaquePointer?, a0: Int): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIWMDRMTranscryptor2_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMDRMTranscryptor2_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IWMDRMTranscryptor2(ptr: COpaquePointer) : IWMDRMTranscryptor(ptr) {
    fun SeekEx(cnsStartTime: ULong, cnsDuration: ULong, flRate: Float, fIncludeFileHeader: Int): Int = checkHresult(abiIWMDRMTranscryptor2_7(ptr, cnsStartTime, cnsDuration, flRate, fIncludeFileHeader))
    fun ZeroAdjustTimestamps(fEnable: Int): Int = checkHresult(abiIWMDRMTranscryptor2_8(ptr, fEnable))
    fun GetSeekStartTime(pcnsTime: CPointer<*>?): Int = checkHresult(abiIWMDRMTranscryptor2_9(ptr, pcnsTime))
    fun GetSeekStartTime(pcnsTime: CValuesRef<*>?): Int = memScoped { GetSeekStartTime(pcnsTime?.getPointer(this)) }
    fun GetDuration(pcnsDuration: CPointer<*>?): Int = checkHresult(abiIWMDRMTranscryptor2_10(ptr, pcnsDuration))
    fun GetDuration(pcnsDuration: CValuesRef<*>?): Int = memScoped { GetDuration(pcnsDuration?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe0da439fu, 0xd331u, 0x496au, 0xbece18e5bac5dd23uL)
    }
}

interface IWMDRMTranscryptor2Impl : IWMDRMTranscryptorImpl {
    fun SeekEx(cnsStartTime: ULong, cnsDuration: ULong, flRate: Float, fIncludeFileHeader: Int): Int
    fun ZeroAdjustTimestamps(fEnable: Int): Int
    fun GetSeekStartTime(pcnsTime: COpaquePointer?): Int
    fun GetDuration(pcnsDuration: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe0da439fu, 0xd331u, 0x496au, 0xbece18e5bac5dd23uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xe0da439fu, 0xd331u, 0x496au, 0xbece18e5bac5dd23uL), guidOf(0x69059850u, 0x6e6fu, 0x4bb2u, 0x806f71863ddfc471uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IWMDRMTranscryptor2Impl).Initialize(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as IWMDRMTranscryptor2Impl).Seek(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMDRMTranscryptor2Impl).Read(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMDRMTranscryptor2Impl).Close() } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: Float, a3: Int -> implemented(self) { (it as IWMDRMTranscryptor2Impl).SeekEx(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IWMDRMTranscryptor2Impl).ZeroAdjustTimestamps(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMDRMTranscryptor2Impl).GetSeekStartTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMDRMTranscryptor2Impl).GetDuration(a0) } },
            ))
        }
    }
}

private fun abiIWMDRMWriter_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWMDRMWriter_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWMDRMWriter_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiIWMDRMWriter_6(self: COpaquePointer?, a0: UShort, a1: CPointer<*>?, a2: Int, a3: CPointer<*>?, a4: UShort): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long, Int, Long, Int) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2, address(a3), a4.toInt())

open class IWMDRMWriter(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GenerateKeySeed(pwszKeySeed: CPointer<*>?, pcwchLength: CPointer<*>?): Int = checkHresult(abiIWMDRMWriter_3(ptr, pwszKeySeed, pcwchLength))
    fun GenerateKeySeed(pwszKeySeed: CValuesRef<*>?, pcwchLength: CValuesRef<*>?): Int = memScoped { GenerateKeySeed(pwszKeySeed?.getPointer(this), pcwchLength?.getPointer(this)) }
    fun GenerateKeyID(pwszKeyID: CPointer<*>?, pcwchLength: CPointer<*>?): Int = checkHresult(abiIWMDRMWriter_4(ptr, pwszKeyID, pcwchLength))
    fun GenerateKeyID(pwszKeyID: CValuesRef<*>?, pcwchLength: CValuesRef<*>?): Int = memScoped { GenerateKeyID(pwszKeyID?.getPointer(this), pcwchLength?.getPointer(this)) }
    fun GenerateSigningKeyPair(pwszPrivKey: CPointer<*>?, pcwchPrivKeyLength: CPointer<*>?, pwszPubKey: CPointer<*>?, pcwchPubKeyLength: CPointer<*>?): Int = checkHresult(abiIWMDRMWriter_5(ptr, pwszPrivKey, pcwchPrivKeyLength, pwszPubKey, pcwchPubKeyLength))
    fun GenerateSigningKeyPair(pwszPrivKey: CValuesRef<*>?, pcwchPrivKeyLength: CValuesRef<*>?, pwszPubKey: CValuesRef<*>?, pcwchPubKeyLength: CValuesRef<*>?): Int = memScoped { GenerateSigningKeyPair(pwszPrivKey?.getPointer(this), pcwchPrivKeyLength?.getPointer(this), pwszPubKey?.getPointer(this), pcwchPubKeyLength?.getPointer(this)) }
    fun SetDRMAttribute(wStreamNum: UShort, pszName: CPointer<*>?, Type: Int, pValue: CPointer<*>?, cbLength: UShort): Int = checkHresult(abiIWMDRMWriter_6(ptr, wStreamNum, pszName, Type, pValue, cbLength))
    fun SetDRMAttribute(wStreamNum: UShort, pszName: CValuesRef<*>?, Type: Int, pValue: CValuesRef<*>?, cbLength: UShort): Int = memScoped { SetDRMAttribute(wStreamNum, pszName?.getPointer(this), Type, pValue?.getPointer(this), cbLength) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd6ea5dd0u, 0x12a0u, 0x43f4u, 0x90aba3fd451e6a07uL)
    }
}

interface IWMDRMWriterImpl {
    fun GenerateKeySeed(pwszKeySeed: COpaquePointer?, pcwchLength: COpaquePointer?): Int
    fun GenerateKeyID(pwszKeyID: COpaquePointer?, pcwchLength: COpaquePointer?): Int
    fun GenerateSigningKeyPair(pwszPrivKey: COpaquePointer?, pcwchPrivKeyLength: COpaquePointer?, pwszPubKey: COpaquePointer?, pcwchPubKeyLength: COpaquePointer?): Int
    fun SetDRMAttribute(wStreamNum: UShort, pszName: COpaquePointer?, Type: Int, pValue: COpaquePointer?, cbLength: UShort): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd6ea5dd0u, 0x12a0u, 0x43f4u, 0x90aba3fd451e6a07uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd6ea5dd0u, 0x12a0u, 0x43f4u, 0x90aba3fd451e6a07uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMDRMWriterImpl).GenerateKeySeed(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMDRMWriterImpl).GenerateKeyID(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IWMDRMWriterImpl).GenerateSigningKeyPair(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: COpaquePointer?, a2: Int, a3: COpaquePointer?, a4: UShort -> implemented(self) { (it as IWMDRMWriterImpl).SetDRMAttribute(a0, a1, a2, a3, a4) } },
            ))
        }
    }
}

private fun abiIWMDRMWriter2_7(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: UInt): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(self), a0, address(a1), a2.toInt())

open class IWMDRMWriter2(ptr: COpaquePointer) : IWMDRMWriter(ptr) {
    fun SetWMDRMNetEncryption(fSamplesEncrypted: Int, pbKeyID: CPointer<*>?, cbKeyID: UInt): Int = checkHresult(abiIWMDRMWriter2_7(ptr, fSamplesEncrypted, pbKeyID, cbKeyID))
    fun SetWMDRMNetEncryption(fSamplesEncrypted: Int, pbKeyID: CValuesRef<*>?, cbKeyID: UInt): Int = memScoped { SetWMDRMNetEncryption(fSamplesEncrypted, pbKeyID?.getPointer(this), cbKeyID) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x38ee7a94u, 0x40e2u, 0x4e10u, 0xaa3f33fd3210ed5buL)
    }
}

interface IWMDRMWriter2Impl : IWMDRMWriterImpl {
    fun SetWMDRMNetEncryption(fSamplesEncrypted: Int, pbKeyID: COpaquePointer?, cbKeyID: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x38ee7a94u, 0x40e2u, 0x4e10u, 0xaa3f33fd3210ed5buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x38ee7a94u, 0x40e2u, 0x4e10u, 0xaa3f33fd3210ed5buL), guidOf(0xd6ea5dd0u, 0x12a0u, 0x43f4u, 0x90aba3fd451e6a07uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMDRMWriter2Impl).GenerateKeySeed(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMDRMWriter2Impl).GenerateKeyID(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IWMDRMWriter2Impl).GenerateSigningKeyPair(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: COpaquePointer?, a2: Int, a3: COpaquePointer?, a4: UShort -> implemented(self) { (it as IWMDRMWriter2Impl).SetDRMAttribute(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as IWMDRMWriter2Impl).SetWMDRMNetEncryption(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIWMDRMWriter3_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IWMDRMWriter3(ptr: COpaquePointer) : IWMDRMWriter2(ptr) {
    fun SetProtectStreamSamples(pImportInitStruct: CPointer<*>?): Int = checkHresult(abiIWMDRMWriter3_8(ptr, pImportInitStruct))
    fun SetProtectStreamSamples(pImportInitStruct: CValuesRef<*>?): Int = memScoped { SetProtectStreamSamples(pImportInitStruct?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa7184082u, 0xa4aau, 0x4ddeu, 0xac9ce75dbd1117ceuL)
    }
}

interface IWMDRMWriter3Impl : IWMDRMWriter2Impl {
    fun SetProtectStreamSamples(pImportInitStruct: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa7184082u, 0xa4aau, 0x4ddeu, 0xac9ce75dbd1117ceuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa7184082u, 0xa4aau, 0x4ddeu, 0xac9ce75dbd1117ceuL), guidOf(0x38ee7a94u, 0x40e2u, 0x4e10u, 0xaa3f33fd3210ed5buL), guidOf(0xd6ea5dd0u, 0x12a0u, 0x43f4u, 0x90aba3fd451e6a07uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMDRMWriter3Impl).GenerateKeySeed(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMDRMWriter3Impl).GenerateKeyID(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IWMDRMWriter3Impl).GenerateSigningKeyPair(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: COpaquePointer?, a2: Int, a3: COpaquePointer?, a4: UShort -> implemented(self) { (it as IWMDRMWriter3Impl).SetDRMAttribute(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as IWMDRMWriter3Impl).SetWMDRMNetEncryption(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMDRMWriter3Impl).SetProtectStreamSamples(a0) } },
            ))
        }
    }
}

private fun abiIWMDeviceRegistration_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: UInt, a3: CValue<DRM_VAL16>, a4: CPointer<*>?): Int = memScoped { method(self, 3).toCPointer<CFunction<(Long, Int, Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2.toInt(), byValue(a3.getPointer(this), sizeOf<DRM_VAL16>()), address(a4)) }

private fun abiIWMDeviceRegistration_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: UInt, a3: CValue<DRM_VAL16>): Int = memScoped { method(self, 4).toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2.toInt(), byValue(a3.getPointer(this), sizeOf<DRM_VAL16>())) }

private fun abiIWMDeviceRegistration_5(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIWMDeviceRegistration_6(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIWMDeviceRegistration_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMDeviceRegistration_8(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: UInt, a3: CValue<DRM_VAL16>, a4: CPointer<*>?): Int = memScoped { method(self, 8).toCPointer<CFunction<(Long, Int, Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2.toInt(), byValue(a3.getPointer(this), sizeOf<DRM_VAL16>()), address(a4)) }

open class IWMDeviceRegistration(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun RegisterDevice(dwRegisterType: UInt, pbCertificate: CPointer<*>?, cbCertificate: UInt, SerialNumber: CValue<DRM_VAL16>, ppDevice: CPointer<*>?): Int = checkHresult(abiIWMDeviceRegistration_3(ptr, dwRegisterType, pbCertificate, cbCertificate, SerialNumber, ppDevice))
    fun RegisterDevice(dwRegisterType: UInt, pbCertificate: CValuesRef<*>?, cbCertificate: UInt, SerialNumber: CValue<DRM_VAL16>, ppDevice: CValuesRef<*>?): Int = memScoped { RegisterDevice(dwRegisterType, pbCertificate?.getPointer(this), cbCertificate, SerialNumber, ppDevice?.getPointer(this)) }
    fun UnregisterDevice(dwRegisterType: UInt, pbCertificate: CPointer<*>?, cbCertificate: UInt, SerialNumber: CValue<DRM_VAL16>): Int = checkHresult(abiIWMDeviceRegistration_4(ptr, dwRegisterType, pbCertificate, cbCertificate, SerialNumber))
    fun UnregisterDevice(dwRegisterType: UInt, pbCertificate: CValuesRef<*>?, cbCertificate: UInt, SerialNumber: CValue<DRM_VAL16>): Int = memScoped { UnregisterDevice(dwRegisterType, pbCertificate?.getPointer(this), cbCertificate, SerialNumber) }
    fun GetRegistrationStats(dwRegisterType: UInt, pcRegisteredDevices: CPointer<*>?): Int = checkHresult(abiIWMDeviceRegistration_5(ptr, dwRegisterType, pcRegisteredDevices))
    fun GetRegistrationStats(dwRegisterType: UInt, pcRegisteredDevices: CValuesRef<*>?): Int = memScoped { GetRegistrationStats(dwRegisterType, pcRegisteredDevices?.getPointer(this)) }
    fun GetFirstRegisteredDevice(dwRegisterType: UInt, ppDevice: CPointer<*>?): Int = checkHresult(abiIWMDeviceRegistration_6(ptr, dwRegisterType, ppDevice))
    fun GetFirstRegisteredDevice(dwRegisterType: UInt, ppDevice: CValuesRef<*>?): Int = memScoped { GetFirstRegisteredDevice(dwRegisterType, ppDevice?.getPointer(this)) }
    fun GetNextRegisteredDevice(ppDevice: CPointer<*>?): Int = checkHresult(abiIWMDeviceRegistration_7(ptr, ppDevice))
    fun GetNextRegisteredDevice(ppDevice: CValuesRef<*>?): Int = memScoped { GetNextRegisteredDevice(ppDevice?.getPointer(this)) }
    fun GetRegisteredDeviceByID(dwRegisterType: UInt, pbCertificate: CPointer<*>?, cbCertificate: UInt, SerialNumber: CValue<DRM_VAL16>, ppDevice: CPointer<*>?): Int = checkHresult(abiIWMDeviceRegistration_8(ptr, dwRegisterType, pbCertificate, cbCertificate, SerialNumber, ppDevice))
    fun GetRegisteredDeviceByID(dwRegisterType: UInt, pbCertificate: CValuesRef<*>?, cbCertificate: UInt, SerialNumber: CValue<DRM_VAL16>, ppDevice: CValuesRef<*>?): Int = memScoped { GetRegisteredDeviceByID(dwRegisterType, pbCertificate?.getPointer(this), cbCertificate, SerialNumber, ppDevice?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf6211f03u, 0x8d21u, 0x4e94u, 0x93e68510805f2d99uL)
    }
}

interface IWMDeviceRegistrationImpl {
    fun GetRegistrationStats(dwRegisterType: UInt, pcRegisteredDevices: COpaquePointer?): Int
    fun GetFirstRegisteredDevice(dwRegisterType: UInt, ppDevice: COpaquePointer?): Int
    fun GetNextRegisteredDevice(ppDevice: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf6211f03u, 0x8d21u, 0x4e94u, 0x93e68510805f2d99uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf6211f03u, 0x8d21u, 0x4e94u, 0x93e68510805f2d99uL)), listOf(
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IWMDeviceRegistrationImpl).GetRegistrationStats(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IWMDeviceRegistrationImpl).GetFirstRegisteredDevice(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMDeviceRegistrationImpl).GetNextRegisteredDevice(a0) } },
                null,
            ))
        }
    }
}

private fun abiIWMGetSecureChannel_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IWMGetSecureChannel(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetPeerSecureChannelInterface(ppPeer: CPointer<*>?): Int = checkHresult(abiIWMGetSecureChannel_3(ptr, ppPeer))
    fun GetPeerSecureChannelInterface(ppPeer: CValuesRef<*>?): Int = memScoped { GetPeerSecureChannelInterface(ppPeer?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x94bc0598u, 0xc3d2u, 0x11d3u, 0xbedf00c04f612986uL)
    }
}

interface IWMGetSecureChannelImpl {
    fun GetPeerSecureChannelInterface(ppPeer: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x94bc0598u, 0xc3d2u, 0x11d3u, 0xbedf00c04f612986uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x94bc0598u, 0xc3d2u, 0x11d3u, 0xbedf00c04f612986uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMGetSecureChannelImpl).GetPeerSecureChannelInterface(a0) } },
            ))
        }
    }
}

private fun abiIWMHeaderInfo_3(self: COpaquePointer?, a0: UShort, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIWMHeaderInfo_4(self: COpaquePointer?, a0: UShort, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?, a6: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), address(a3), address(a4), address(a5), address(a6))

private fun abiIWMHeaderInfo_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4))

private fun abiIWMHeaderInfo_6(self: COpaquePointer?, a0: UShort, a1: CPointer<*>?, a2: Int, a3: CPointer<*>?, a4: UShort): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long, Int, Long, Int) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2, address(a3), a4.toInt())

private fun abiIWMHeaderInfo_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMHeaderInfo_8(self: COpaquePointer?, a0: UShort, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), address(a3))

private fun abiIWMHeaderInfo_9(self: COpaquePointer?, a0: CPointer<*>?, a1: ULong): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toLong())

private fun abiIWMHeaderInfo_10(self: COpaquePointer?, a0: UShort): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIWMHeaderInfo_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMHeaderInfo_12(self: COpaquePointer?, a0: UShort, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Int, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), address(a3), address(a4), address(a5))

private fun abiIWMHeaderInfo_13(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: ULong): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toLong())

private fun abiIWMHeaderInfo_14(self: COpaquePointer?, a0: UShort): Int = method(self, 14).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class IWMHeaderInfo(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetAttributeCount(wStreamNum: UShort, pcAttributes: CPointer<*>?): Int = checkHresult(abiIWMHeaderInfo_3(ptr, wStreamNum, pcAttributes))
    fun GetAttributeCount(wStreamNum: UShort, pcAttributes: CValuesRef<*>?): Int = memScoped { GetAttributeCount(wStreamNum, pcAttributes?.getPointer(this)) }
    fun GetAttributeByIndex(wIndex: UShort, pwStreamNum: CPointer<*>?, pwszName: CPointer<*>?, pcchNameLen: CPointer<*>?, pType: CPointer<*>?, pValue: CPointer<*>?, pcbLength: CPointer<*>?): Int = checkHresult(abiIWMHeaderInfo_4(ptr, wIndex, pwStreamNum, pwszName, pcchNameLen, pType, pValue, pcbLength))
    fun GetAttributeByIndex(wIndex: UShort, pwStreamNum: CValuesRef<*>?, pwszName: CValuesRef<*>?, pcchNameLen: CValuesRef<*>?, pType: CValuesRef<*>?, pValue: CValuesRef<*>?, pcbLength: CValuesRef<*>?): Int = memScoped { GetAttributeByIndex(wIndex, pwStreamNum?.getPointer(this), pwszName?.getPointer(this), pcchNameLen?.getPointer(this), pType?.getPointer(this), pValue?.getPointer(this), pcbLength?.getPointer(this)) }
    fun GetAttributeByName(pwStreamNum: CPointer<*>?, pszName: CPointer<*>?, pType: CPointer<*>?, pValue: CPointer<*>?, pcbLength: CPointer<*>?): Int = checkHresult(abiIWMHeaderInfo_5(ptr, pwStreamNum, pszName, pType, pValue, pcbLength))
    fun GetAttributeByName(pwStreamNum: CValuesRef<*>?, pszName: CValuesRef<*>?, pType: CValuesRef<*>?, pValue: CValuesRef<*>?, pcbLength: CValuesRef<*>?): Int = memScoped { GetAttributeByName(pwStreamNum?.getPointer(this), pszName?.getPointer(this), pType?.getPointer(this), pValue?.getPointer(this), pcbLength?.getPointer(this)) }
    fun SetAttribute(wStreamNum: UShort, pszName: CPointer<*>?, Type: Int, pValue: CPointer<*>?, cbLength: UShort): Int = checkHresult(abiIWMHeaderInfo_6(ptr, wStreamNum, pszName, Type, pValue, cbLength))
    fun SetAttribute(wStreamNum: UShort, pszName: CValuesRef<*>?, Type: Int, pValue: CValuesRef<*>?, cbLength: UShort): Int = memScoped { SetAttribute(wStreamNum, pszName?.getPointer(this), Type, pValue?.getPointer(this), cbLength) }
    fun GetMarkerCount(pcMarkers: CPointer<*>?): Int = checkHresult(abiIWMHeaderInfo_7(ptr, pcMarkers))
    fun GetMarkerCount(pcMarkers: CValuesRef<*>?): Int = memScoped { GetMarkerCount(pcMarkers?.getPointer(this)) }
    fun GetMarker(wIndex: UShort, pwszMarkerName: CPointer<*>?, pcchMarkerNameLen: CPointer<*>?, pcnsMarkerTime: CPointer<*>?): Int = checkHresult(abiIWMHeaderInfo_8(ptr, wIndex, pwszMarkerName, pcchMarkerNameLen, pcnsMarkerTime))
    fun GetMarker(wIndex: UShort, pwszMarkerName: CValuesRef<*>?, pcchMarkerNameLen: CValuesRef<*>?, pcnsMarkerTime: CValuesRef<*>?): Int = memScoped { GetMarker(wIndex, pwszMarkerName?.getPointer(this), pcchMarkerNameLen?.getPointer(this), pcnsMarkerTime?.getPointer(this)) }
    fun AddMarker(pwszMarkerName: CPointer<*>?, cnsMarkerTime: ULong): Int = checkHresult(abiIWMHeaderInfo_9(ptr, pwszMarkerName, cnsMarkerTime))
    fun AddMarker(pwszMarkerName: CValuesRef<*>?, cnsMarkerTime: ULong): Int = memScoped { AddMarker(pwszMarkerName?.getPointer(this), cnsMarkerTime) }
    fun RemoveMarker(wIndex: UShort): Int = checkHresult(abiIWMHeaderInfo_10(ptr, wIndex))
    fun GetScriptCount(pcScripts: CPointer<*>?): Int = checkHresult(abiIWMHeaderInfo_11(ptr, pcScripts))
    fun GetScriptCount(pcScripts: CValuesRef<*>?): Int = memScoped { GetScriptCount(pcScripts?.getPointer(this)) }
    fun GetScript(wIndex: UShort, pwszType: CPointer<*>?, pcchTypeLen: CPointer<*>?, pwszCommand: CPointer<*>?, pcchCommandLen: CPointer<*>?, pcnsScriptTime: CPointer<*>?): Int = checkHresult(abiIWMHeaderInfo_12(ptr, wIndex, pwszType, pcchTypeLen, pwszCommand, pcchCommandLen, pcnsScriptTime))
    fun GetScript(wIndex: UShort, pwszType: CValuesRef<*>?, pcchTypeLen: CValuesRef<*>?, pwszCommand: CValuesRef<*>?, pcchCommandLen: CValuesRef<*>?, pcnsScriptTime: CValuesRef<*>?): Int = memScoped { GetScript(wIndex, pwszType?.getPointer(this), pcchTypeLen?.getPointer(this), pwszCommand?.getPointer(this), pcchCommandLen?.getPointer(this), pcnsScriptTime?.getPointer(this)) }
    fun AddScript(pwszType: CPointer<*>?, pwszCommand: CPointer<*>?, cnsScriptTime: ULong): Int = checkHresult(abiIWMHeaderInfo_13(ptr, pwszType, pwszCommand, cnsScriptTime))
    fun AddScript(pwszType: CValuesRef<*>?, pwszCommand: CValuesRef<*>?, cnsScriptTime: ULong): Int = memScoped { AddScript(pwszType?.getPointer(this), pwszCommand?.getPointer(this), cnsScriptTime) }
    fun RemoveScript(wIndex: UShort): Int = checkHresult(abiIWMHeaderInfo_14(ptr, wIndex))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x96406bdau, 0x2b2bu, 0x11d3u, 0xb36b00c04f6108ffuL)
    }
}

interface IWMHeaderInfoImpl {
    fun GetAttributeCount(wStreamNum: UShort, pcAttributes: COpaquePointer?): Int
    fun GetAttributeByIndex(wIndex: UShort, pwStreamNum: COpaquePointer?, pwszName: COpaquePointer?, pcchNameLen: COpaquePointer?, pType: COpaquePointer?, pValue: COpaquePointer?, pcbLength: COpaquePointer?): Int
    fun GetAttributeByName(pwStreamNum: COpaquePointer?, pszName: COpaquePointer?, pType: COpaquePointer?, pValue: COpaquePointer?, pcbLength: COpaquePointer?): Int
    fun SetAttribute(wStreamNum: UShort, pszName: COpaquePointer?, Type: Int, pValue: COpaquePointer?, cbLength: UShort): Int
    fun GetMarkerCount(pcMarkers: COpaquePointer?): Int
    fun GetMarker(wIndex: UShort, pwszMarkerName: COpaquePointer?, pcchMarkerNameLen: COpaquePointer?, pcnsMarkerTime: COpaquePointer?): Int
    fun AddMarker(pwszMarkerName: COpaquePointer?, cnsMarkerTime: ULong): Int
    fun RemoveMarker(wIndex: UShort): Int
    fun GetScriptCount(pcScripts: COpaquePointer?): Int
    fun GetScript(wIndex: UShort, pwszType: COpaquePointer?, pcchTypeLen: COpaquePointer?, pwszCommand: COpaquePointer?, pcchCommandLen: COpaquePointer?, pcnsScriptTime: COpaquePointer?): Int
    fun AddScript(pwszType: COpaquePointer?, pwszCommand: COpaquePointer?, cnsScriptTime: ULong): Int
    fun RemoveScript(wIndex: UShort): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x96406bdau, 0x2b2bu, 0x11d3u, 0xb36b00c04f6108ffuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x96406bdau, 0x2b2bu, 0x11d3u, 0xb36b00c04f6108ffuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: COpaquePointer? -> implemented(self) { (it as IWMHeaderInfoImpl).GetAttributeCount(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as IWMHeaderInfoImpl).GetAttributeByIndex(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IWMHeaderInfoImpl).GetAttributeByName(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: COpaquePointer?, a2: Int, a3: COpaquePointer?, a4: UShort -> implemented(self) { (it as IWMHeaderInfoImpl).SetAttribute(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMHeaderInfoImpl).GetMarkerCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IWMHeaderInfoImpl).GetMarker(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: ULong -> implemented(self) { (it as IWMHeaderInfoImpl).AddMarker(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UShort -> implemented(self) { (it as IWMHeaderInfoImpl).RemoveMarker(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMHeaderInfoImpl).GetScriptCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IWMHeaderInfoImpl).GetScript(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: ULong -> implemented(self) { (it as IWMHeaderInfoImpl).AddScript(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UShort -> implemented(self) { (it as IWMHeaderInfoImpl).RemoveScript(a0) } },
            ))
        }
    }
}

private fun abiIWMHeaderInfo2_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMHeaderInfo2_16(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?, a6: CPointer<*>?, a7: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Int, Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), address(a3), address(a4), address(a5), address(a6), address(a7))

open class IWMHeaderInfo2(ptr: COpaquePointer) : IWMHeaderInfo(ptr) {
    fun GetCodecInfoCount(pcCodecInfos: CPointer<*>?): Int = checkHresult(abiIWMHeaderInfo2_15(ptr, pcCodecInfos))
    fun GetCodecInfoCount(pcCodecInfos: CValuesRef<*>?): Int = memScoped { GetCodecInfoCount(pcCodecInfos?.getPointer(this)) }
    fun GetCodecInfo(wIndex: UInt, pcchName: CPointer<*>?, pwszName: CPointer<*>?, pcchDescription: CPointer<*>?, pwszDescription: CPointer<*>?, pCodecType: CPointer<*>?, pcbCodecInfo: CPointer<*>?, pbCodecInfo: CPointer<*>?): Int = checkHresult(abiIWMHeaderInfo2_16(ptr, wIndex, pcchName, pwszName, pcchDescription, pwszDescription, pCodecType, pcbCodecInfo, pbCodecInfo))
    fun GetCodecInfo(wIndex: UInt, pcchName: CValuesRef<*>?, pwszName: CValuesRef<*>?, pcchDescription: CValuesRef<*>?, pwszDescription: CValuesRef<*>?, pCodecType: CValuesRef<*>?, pcbCodecInfo: CValuesRef<*>?, pbCodecInfo: CValuesRef<*>?): Int = memScoped { GetCodecInfo(wIndex, pcchName?.getPointer(this), pwszName?.getPointer(this), pcchDescription?.getPointer(this), pwszDescription?.getPointer(this), pCodecType?.getPointer(this), pcbCodecInfo?.getPointer(this), pbCodecInfo?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x15cf9781u, 0x454eu, 0x482eu, 0xb39385fae487a810uL)
    }
}

interface IWMHeaderInfo2Impl : IWMHeaderInfoImpl {
    fun GetCodecInfoCount(pcCodecInfos: COpaquePointer?): Int
    fun GetCodecInfo(wIndex: UInt, pcchName: COpaquePointer?, pwszName: COpaquePointer?, pcchDescription: COpaquePointer?, pwszDescription: COpaquePointer?, pCodecType: COpaquePointer?, pcbCodecInfo: COpaquePointer?, pbCodecInfo: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x15cf9781u, 0x454eu, 0x482eu, 0xb39385fae487a810uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x15cf9781u, 0x454eu, 0x482eu, 0xb39385fae487a810uL), guidOf(0x96406bdau, 0x2b2bu, 0x11d3u, 0xb36b00c04f6108ffuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: COpaquePointer? -> implemented(self) { (it as IWMHeaderInfo2Impl).GetAttributeCount(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as IWMHeaderInfo2Impl).GetAttributeByIndex(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IWMHeaderInfo2Impl).GetAttributeByName(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: COpaquePointer?, a2: Int, a3: COpaquePointer?, a4: UShort -> implemented(self) { (it as IWMHeaderInfo2Impl).SetAttribute(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMHeaderInfo2Impl).GetMarkerCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IWMHeaderInfo2Impl).GetMarker(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: ULong -> implemented(self) { (it as IWMHeaderInfo2Impl).AddMarker(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UShort -> implemented(self) { (it as IWMHeaderInfo2Impl).RemoveMarker(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMHeaderInfo2Impl).GetScriptCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IWMHeaderInfo2Impl).GetScript(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: ULong -> implemented(self) { (it as IWMHeaderInfo2Impl).AddScript(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UShort -> implemented(self) { (it as IWMHeaderInfo2Impl).RemoveScript(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMHeaderInfo2Impl).GetCodecInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IWMHeaderInfo2Impl).GetCodecInfo(a0, a1, a2, a3, a4, a5, a6, a7) } },
            ))
        }
    }
}

private fun abiIWMHeaderInfo3_17(self: COpaquePointer?, a0: UShort, a1: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIWMHeaderInfo3_18(self: COpaquePointer?, a0: UShort, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), address(a3), address(a4))

private fun abiIWMHeaderInfo3_19(self: COpaquePointer?, a0: UShort, a1: UShort, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?, a6: CPointer<*>?, a7: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Int, Int, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2), address(a3), address(a4), address(a5), address(a6), address(a7))

private fun abiIWMHeaderInfo3_20(self: COpaquePointer?, a0: UShort, a1: UShort, a2: Int, a3: UShort, a4: CPointer<*>?, a5: UInt): Int = method(self, 20).toCPointer<CFunction<(Long, Int, Int, Int, Int, Long, Int) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), a2, a3.toInt(), address(a4), a5.toInt())

private fun abiIWMHeaderInfo3_21(self: COpaquePointer?, a0: UShort, a1: CPointer<*>?, a2: CPointer<*>?, a3: Int, a4: UShort, a5: CPointer<*>?, a6: UInt): Int = method(self, 21).toCPointer<CFunction<(Long, Int, Long, Long, Int, Int, Long, Int) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), a3, a4.toInt(), address(a5), a6.toInt())

private fun abiIWMHeaderInfo3_22(self: COpaquePointer?, a0: UShort, a1: UShort): Int = method(self, 22).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1.toInt())

private fun abiIWMHeaderInfo3_23(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int, a3: UShort, a4: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2, a3.toInt(), address(a4))

open class IWMHeaderInfo3(ptr: COpaquePointer) : IWMHeaderInfo2(ptr) {
    fun GetAttributeCountEx(wStreamNum: UShort, pcAttributes: CPointer<*>?): Int = checkHresult(abiIWMHeaderInfo3_17(ptr, wStreamNum, pcAttributes))
    fun GetAttributeCountEx(wStreamNum: UShort, pcAttributes: CValuesRef<*>?): Int = memScoped { GetAttributeCountEx(wStreamNum, pcAttributes?.getPointer(this)) }
    fun GetAttributeIndices(wStreamNum: UShort, pwszName: CPointer<*>?, pwLangIndex: CPointer<*>?, pwIndices: CPointer<*>?, pwCount: CPointer<*>?): Int = checkHresult(abiIWMHeaderInfo3_18(ptr, wStreamNum, pwszName, pwLangIndex, pwIndices, pwCount))
    fun GetAttributeIndices(wStreamNum: UShort, pwszName: CValuesRef<*>?, pwLangIndex: CValuesRef<*>?, pwIndices: CValuesRef<*>?, pwCount: CValuesRef<*>?): Int = memScoped { GetAttributeIndices(wStreamNum, pwszName?.getPointer(this), pwLangIndex?.getPointer(this), pwIndices?.getPointer(this), pwCount?.getPointer(this)) }
    fun GetAttributeByIndexEx(wStreamNum: UShort, wIndex: UShort, pwszName: CPointer<*>?, pwNameLen: CPointer<*>?, pType: CPointer<*>?, pwLangIndex: CPointer<*>?, pValue: CPointer<*>?, pdwDataLength: CPointer<*>?): Int = checkHresult(abiIWMHeaderInfo3_19(ptr, wStreamNum, wIndex, pwszName, pwNameLen, pType, pwLangIndex, pValue, pdwDataLength))
    fun GetAttributeByIndexEx(wStreamNum: UShort, wIndex: UShort, pwszName: CValuesRef<*>?, pwNameLen: CValuesRef<*>?, pType: CValuesRef<*>?, pwLangIndex: CValuesRef<*>?, pValue: CValuesRef<*>?, pdwDataLength: CValuesRef<*>?): Int = memScoped { GetAttributeByIndexEx(wStreamNum, wIndex, pwszName?.getPointer(this), pwNameLen?.getPointer(this), pType?.getPointer(this), pwLangIndex?.getPointer(this), pValue?.getPointer(this), pdwDataLength?.getPointer(this)) }
    fun ModifyAttribute(wStreamNum: UShort, wIndex: UShort, Type: Int, wLangIndex: UShort, pValue: CPointer<*>?, dwLength: UInt): Int = checkHresult(abiIWMHeaderInfo3_20(ptr, wStreamNum, wIndex, Type, wLangIndex, pValue, dwLength))
    fun ModifyAttribute(wStreamNum: UShort, wIndex: UShort, Type: Int, wLangIndex: UShort, pValue: CValuesRef<*>?, dwLength: UInt): Int = memScoped { ModifyAttribute(wStreamNum, wIndex, Type, wLangIndex, pValue?.getPointer(this), dwLength) }
    fun AddAttribute(wStreamNum: UShort, pszName: CPointer<*>?, pwIndex: CPointer<*>?, Type: Int, wLangIndex: UShort, pValue: CPointer<*>?, dwLength: UInt): Int = checkHresult(abiIWMHeaderInfo3_21(ptr, wStreamNum, pszName, pwIndex, Type, wLangIndex, pValue, dwLength))
    fun AddAttribute(wStreamNum: UShort, pszName: CValuesRef<*>?, pwIndex: CValuesRef<*>?, Type: Int, wLangIndex: UShort, pValue: CValuesRef<*>?, dwLength: UInt): Int = memScoped { AddAttribute(wStreamNum, pszName?.getPointer(this), pwIndex?.getPointer(this), Type, wLangIndex, pValue?.getPointer(this), dwLength) }
    fun DeleteAttribute(wStreamNum: UShort, wIndex: UShort): Int = checkHresult(abiIWMHeaderInfo3_22(ptr, wStreamNum, wIndex))
    fun AddCodecInfo(pwszName: CPointer<*>?, pwszDescription: CPointer<*>?, codecType: Int, cbCodecInfo: UShort, pbCodecInfo: CPointer<*>?): Int = checkHresult(abiIWMHeaderInfo3_23(ptr, pwszName, pwszDescription, codecType, cbCodecInfo, pbCodecInfo))
    fun AddCodecInfo(pwszName: CValuesRef<*>?, pwszDescription: CValuesRef<*>?, codecType: Int, cbCodecInfo: UShort, pbCodecInfo: CValuesRef<*>?): Int = memScoped { AddCodecInfo(pwszName?.getPointer(this), pwszDescription?.getPointer(this), codecType, cbCodecInfo, pbCodecInfo?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x15cc68e3u, 0x27ccu, 0x4ecdu, 0xb2223f5d02d80bd5uL)
    }
}

interface IWMHeaderInfo3Impl : IWMHeaderInfo2Impl {
    fun GetAttributeCountEx(wStreamNum: UShort, pcAttributes: COpaquePointer?): Int
    fun GetAttributeIndices(wStreamNum: UShort, pwszName: COpaquePointer?, pwLangIndex: COpaquePointer?, pwIndices: COpaquePointer?, pwCount: COpaquePointer?): Int
    fun GetAttributeByIndexEx(wStreamNum: UShort, wIndex: UShort, pwszName: COpaquePointer?, pwNameLen: COpaquePointer?, pType: COpaquePointer?, pwLangIndex: COpaquePointer?, pValue: COpaquePointer?, pdwDataLength: COpaquePointer?): Int
    fun ModifyAttribute(wStreamNum: UShort, wIndex: UShort, Type: Int, wLangIndex: UShort, pValue: COpaquePointer?, dwLength: UInt): Int
    fun AddAttribute(wStreamNum: UShort, pszName: COpaquePointer?, pwIndex: COpaquePointer?, Type: Int, wLangIndex: UShort, pValue: COpaquePointer?, dwLength: UInt): Int
    fun DeleteAttribute(wStreamNum: UShort, wIndex: UShort): Int
    fun AddCodecInfo(pwszName: COpaquePointer?, pwszDescription: COpaquePointer?, codecType: Int, cbCodecInfo: UShort, pbCodecInfo: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x15cc68e3u, 0x27ccu, 0x4ecdu, 0xb2223f5d02d80bd5uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x15cc68e3u, 0x27ccu, 0x4ecdu, 0xb2223f5d02d80bd5uL), guidOf(0x15cf9781u, 0x454eu, 0x482eu, 0xb39385fae487a810uL), guidOf(0x96406bdau, 0x2b2bu, 0x11d3u, 0xb36b00c04f6108ffuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: COpaquePointer? -> implemented(self) { (it as IWMHeaderInfo3Impl).GetAttributeCount(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as IWMHeaderInfo3Impl).GetAttributeByIndex(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IWMHeaderInfo3Impl).GetAttributeByName(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: COpaquePointer?, a2: Int, a3: COpaquePointer?, a4: UShort -> implemented(self) { (it as IWMHeaderInfo3Impl).SetAttribute(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMHeaderInfo3Impl).GetMarkerCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IWMHeaderInfo3Impl).GetMarker(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: ULong -> implemented(self) { (it as IWMHeaderInfo3Impl).AddMarker(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UShort -> implemented(self) { (it as IWMHeaderInfo3Impl).RemoveMarker(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMHeaderInfo3Impl).GetScriptCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IWMHeaderInfo3Impl).GetScript(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: ULong -> implemented(self) { (it as IWMHeaderInfo3Impl).AddScript(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UShort -> implemented(self) { (it as IWMHeaderInfo3Impl).RemoveScript(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMHeaderInfo3Impl).GetCodecInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IWMHeaderInfo3Impl).GetCodecInfo(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: COpaquePointer? -> implemented(self) { (it as IWMHeaderInfo3Impl).GetAttributeCountEx(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IWMHeaderInfo3Impl).GetAttributeIndices(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: UShort, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IWMHeaderInfo3Impl).GetAttributeByIndexEx(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: UShort, a2: Int, a3: UShort, a4: COpaquePointer?, a5: UInt -> implemented(self) { (it as IWMHeaderInfo3Impl).ModifyAttribute(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: COpaquePointer?, a2: COpaquePointer?, a3: Int, a4: UShort, a5: COpaquePointer?, a6: UInt -> implemented(self) { (it as IWMHeaderInfo3Impl).AddAttribute(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: UShort -> implemented(self) { (it as IWMHeaderInfo3Impl).DeleteAttribute(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int, a3: UShort, a4: COpaquePointer? -> implemented(self) { (it as IWMHeaderInfo3Impl).AddCodecInfo(a0, a1, a2, a3, a4) } },
            ))
        }
    }
}

private fun abiIWMIStreamProps_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

open class IWMIStreamProps(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetProperty(pszName: CPointer<*>?, pType: CPointer<*>?, pValue: CPointer<*>?, pdwSize: CPointer<*>?): Int = checkHresult(abiIWMIStreamProps_3(ptr, pszName, pType, pValue, pdwSize))
    fun GetProperty(pszName: CValuesRef<*>?, pType: CValuesRef<*>?, pValue: CValuesRef<*>?, pdwSize: CValuesRef<*>?): Int = memScoped { GetProperty(pszName?.getPointer(this), pType?.getPointer(this), pValue?.getPointer(this), pdwSize?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6816dad3u, 0x2b4bu, 0x4c8eu, 0x8149874c3483a753uL)
    }
}

interface IWMIStreamPropsImpl {
    fun GetProperty(pszName: COpaquePointer?, pType: COpaquePointer?, pValue: COpaquePointer?, pdwSize: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6816dad3u, 0x2b4bu, 0x4c8eu, 0x8149874c3483a753uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x6816dad3u, 0x2b4bu, 0x4c8eu, 0x8149874c3483a753uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IWMIStreamPropsImpl).GetProperty(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIWMImageInfo_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMImageInfo_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?, a6: CPointer<*>?, a7: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), address(a3), address(a4), address(a5), address(a6), address(a7))

open class IWMImageInfo(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetImageCount(pcImages: CPointer<*>?): Int = checkHresult(abiIWMImageInfo_3(ptr, pcImages))
    fun GetImageCount(pcImages: CValuesRef<*>?): Int = memScoped { GetImageCount(pcImages?.getPointer(this)) }
    fun GetImage(wIndex: UInt, pcchMIMEType: CPointer<*>?, pwszMIMEType: CPointer<*>?, pcchDescription: CPointer<*>?, pwszDescription: CPointer<*>?, pImageType: CPointer<*>?, pcbImageData: CPointer<*>?, pbImageData: CPointer<*>?): Int = checkHresult(abiIWMImageInfo_4(ptr, wIndex, pcchMIMEType, pwszMIMEType, pcchDescription, pwszDescription, pImageType, pcbImageData, pbImageData))
    fun GetImage(wIndex: UInt, pcchMIMEType: CValuesRef<*>?, pwszMIMEType: CValuesRef<*>?, pcchDescription: CValuesRef<*>?, pwszDescription: CValuesRef<*>?, pImageType: CValuesRef<*>?, pcbImageData: CValuesRef<*>?, pbImageData: CValuesRef<*>?): Int = memScoped { GetImage(wIndex, pcchMIMEType?.getPointer(this), pwszMIMEType?.getPointer(this), pcchDescription?.getPointer(this), pwszDescription?.getPointer(this), pImageType?.getPointer(this), pcbImageData?.getPointer(this), pbImageData?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9f0aa3b6u, 0x7267u, 0x4d89u, 0x88f2ba915aa5c4c6uL)
    }
}

interface IWMImageInfoImpl {
    fun GetImageCount(pcImages: COpaquePointer?): Int
    fun GetImage(wIndex: UInt, pcchMIMEType: COpaquePointer?, pwszMIMEType: COpaquePointer?, pcchDescription: COpaquePointer?, pwszDescription: COpaquePointer?, pImageType: COpaquePointer?, pcbImageData: COpaquePointer?, pbImageData: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9f0aa3b6u, 0x7267u, 0x4d89u, 0x88f2ba915aa5c4c6uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x9f0aa3b6u, 0x7267u, 0x4d89u, 0x88f2ba915aa5c4c6uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMImageInfoImpl).GetImageCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IWMImageInfoImpl).GetImage(a0, a1, a2, a3, a4, a5, a6, a7) } },
            ))
        }
    }
}

private fun abiIWMIndexer_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIWMIndexer_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IWMIndexer(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun StartIndexing(pwszURL: CPointer<*>?, pCallback: CPointer<*>?, pvContext: CPointer<*>?): Int = checkHresult(abiIWMIndexer_3(ptr, pwszURL, pCallback, pvContext))
    fun StartIndexing(pwszURL: CValuesRef<*>?, pCallback: CValuesRef<*>?, pvContext: CValuesRef<*>?): Int = memScoped { StartIndexing(pwszURL?.getPointer(this), pCallback?.getPointer(this), pvContext?.getPointer(this)) }
    fun Cancel(): Int = checkHresult(abiIWMIndexer_4(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6d7cdc71u, 0x9888u, 0x11d3u, 0x8edc00c04f6109cfuL)
    }
}

interface IWMIndexerImpl {
    fun StartIndexing(pwszURL: COpaquePointer?, pCallback: COpaquePointer?, pvContext: COpaquePointer?): Int
    fun Cancel(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6d7cdc71u, 0x9888u, 0x11d3u, 0x8edc00c04f6109cfuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x6d7cdc71u, 0x9888u, 0x11d3u, 0x8edc00c04f6109cfuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWMIndexerImpl).StartIndexing(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMIndexerImpl).Cancel() } },
            ))
        }
    }
}

private fun abiIWMIndexer2_5(self: COpaquePointer?, a0: UShort, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), a1, address(a2), address(a3))

open class IWMIndexer2(ptr: COpaquePointer) : IWMIndexer(ptr) {
    fun Configure(wStreamNum: UShort, nIndexerType: Int, pvInterval: CPointer<*>?, pvIndexType: CPointer<*>?): Int = checkHresult(abiIWMIndexer2_5(ptr, wStreamNum, nIndexerType, pvInterval, pvIndexType))
    fun Configure(wStreamNum: UShort, nIndexerType: Int, pvInterval: CValuesRef<*>?, pvIndexType: CValuesRef<*>?): Int = memScoped { Configure(wStreamNum, nIndexerType, pvInterval?.getPointer(this), pvIndexType?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb70f1e42u, 0x6255u, 0x4df0u, 0xa6b902b212d9e2bbuL)
    }
}

interface IWMIndexer2Impl : IWMIndexerImpl {
    fun Configure(wStreamNum: UShort, nIndexerType: Int, pvInterval: COpaquePointer?, pvIndexType: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb70f1e42u, 0x6255u, 0x4df0u, 0xa6b902b212d9e2bbuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb70f1e42u, 0x6255u, 0x4df0u, 0xa6b902b212d9e2bbuL), guidOf(0x6d7cdc71u, 0x9888u, 0x11d3u, 0x8edc00c04f6109cfuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWMIndexer2Impl).StartIndexing(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMIndexer2Impl).Cancel() } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: Int, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IWMIndexer2Impl).Configure(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIWMInputMediaProps_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWMInputMediaProps_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IWMInputMediaProps(ptr: COpaquePointer) : IWMMediaProps(ptr) {
    fun GetConnectionName(pwszName: CPointer<*>?, pcchName: CPointer<*>?): Int = checkHresult(abiIWMInputMediaProps_6(ptr, pwszName, pcchName))
    fun GetConnectionName(pwszName: CValuesRef<*>?, pcchName: CValuesRef<*>?): Int = memScoped { GetConnectionName(pwszName?.getPointer(this), pcchName?.getPointer(this)) }
    fun GetGroupName(pwszName: CPointer<*>?, pcchName: CPointer<*>?): Int = checkHresult(abiIWMInputMediaProps_7(ptr, pwszName, pcchName))
    fun GetGroupName(pwszName: CValuesRef<*>?, pcchName: CValuesRef<*>?): Int = memScoped { GetGroupName(pwszName?.getPointer(this), pcchName?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x96406bd5u, 0x2b2bu, 0x11d3u, 0xb36b00c04f6108ffuL)
    }
}

interface IWMInputMediaPropsImpl : IWMMediaPropsImpl {
    fun GetConnectionName(pwszName: COpaquePointer?, pcchName: COpaquePointer?): Int
    fun GetGroupName(pwszName: COpaquePointer?, pcchName: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x96406bd5u, 0x2b2bu, 0x11d3u, 0xb36b00c04f6108ffuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x96406bd5u, 0x2b2bu, 0x11d3u, 0xb36b00c04f6108ffuL), guidOf(0x96406bceu, 0x2b2bu, 0x11d3u, 0xb36b00c04f6108ffuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMInputMediaPropsImpl).GetType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMInputMediaPropsImpl).GetMediaType(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMInputMediaPropsImpl).SetMediaType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMInputMediaPropsImpl).GetConnectionName(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMInputMediaPropsImpl).GetGroupName(a0, a1) } },
            ))
        }
    }
}

private fun abiIWMLanguageList_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMLanguageList_4(self: COpaquePointer?, a0: UShort, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIWMLanguageList_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IWMLanguageList(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetLanguageCount(pwCount: CPointer<*>?): Int = checkHresult(abiIWMLanguageList_3(ptr, pwCount))
    fun GetLanguageCount(pwCount: CValuesRef<*>?): Int = memScoped { GetLanguageCount(pwCount?.getPointer(this)) }
    fun GetLanguageDetails(wIndex: UShort, pwszLanguageString: CPointer<*>?, pcchLanguageStringLength: CPointer<*>?): Int = checkHresult(abiIWMLanguageList_4(ptr, wIndex, pwszLanguageString, pcchLanguageStringLength))
    fun GetLanguageDetails(wIndex: UShort, pwszLanguageString: CValuesRef<*>?, pcchLanguageStringLength: CValuesRef<*>?): Int = memScoped { GetLanguageDetails(wIndex, pwszLanguageString?.getPointer(this), pcchLanguageStringLength?.getPointer(this)) }
    fun AddLanguageByRFC1766String(pwszLanguageString: CPointer<*>?, pwIndex: CPointer<*>?): Int = checkHresult(abiIWMLanguageList_5(ptr, pwszLanguageString, pwIndex))
    fun AddLanguageByRFC1766String(pwszLanguageString: CValuesRef<*>?, pwIndex: CValuesRef<*>?): Int = memScoped { AddLanguageByRFC1766String(pwszLanguageString?.getPointer(this), pwIndex?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdf683f00u, 0x2d49u, 0x4d8eu, 0x92b7fb19f6a0dc57uL)
    }
}

interface IWMLanguageListImpl {
    fun GetLanguageCount(pwCount: COpaquePointer?): Int
    fun GetLanguageDetails(wIndex: UShort, pwszLanguageString: COpaquePointer?, pcchLanguageStringLength: COpaquePointer?): Int
    fun AddLanguageByRFC1766String(pwszLanguageString: COpaquePointer?, pwIndex: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdf683f00u, 0x2d49u, 0x4d8eu, 0x92b7fb19f6a0dc57uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xdf683f00u, 0x2d49u, 0x4d8eu, 0x92b7fb19f6a0dc57uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMLanguageListImpl).GetLanguageCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWMLanguageListImpl).GetLanguageDetails(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMLanguageListImpl).AddLanguageByRFC1766String(a0, a1) } },
            ))
        }
    }
}

private fun abiIWMLicenseBackup_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIWMLicenseBackup_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IWMLicenseBackup(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun BackupLicenses(dwFlags: UInt, pCallback: CPointer<*>?): Int = checkHresult(abiIWMLicenseBackup_3(ptr, dwFlags, pCallback))
    fun BackupLicenses(dwFlags: UInt, pCallback: CValuesRef<*>?): Int = memScoped { BackupLicenses(dwFlags, pCallback?.getPointer(this)) }
    fun CancelLicenseBackup(): Int = checkHresult(abiIWMLicenseBackup_4(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5e5ac9fu, 0x3fb6u, 0x4508u, 0xbb43a4067ba1ebe8uL)
    }
}

interface IWMLicenseBackupImpl {
    fun BackupLicenses(dwFlags: UInt, pCallback: COpaquePointer?): Int
    fun CancelLicenseBackup(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5e5ac9fu, 0x3fb6u, 0x4508u, 0xbb43a4067ba1ebe8uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x5e5ac9fu, 0x3fb6u, 0x4508u, 0xbb43a4067ba1ebe8uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IWMLicenseBackupImpl).BackupLicenses(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMLicenseBackupImpl).CancelLicenseBackup() } },
            ))
        }
    }
}

private fun abiIWMLicenseRestore_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIWMLicenseRestore_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IWMLicenseRestore(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun RestoreLicenses(dwFlags: UInt, pCallback: CPointer<*>?): Int = checkHresult(abiIWMLicenseRestore_3(ptr, dwFlags, pCallback))
    fun RestoreLicenses(dwFlags: UInt, pCallback: CValuesRef<*>?): Int = memScoped { RestoreLicenses(dwFlags, pCallback?.getPointer(this)) }
    fun CancelLicenseRestore(): Int = checkHresult(abiIWMLicenseRestore_4(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc70b6334u, 0xa22eu, 0x4efbu, 0xa24515e65a004a13uL)
    }
}

interface IWMLicenseRestoreImpl {
    fun RestoreLicenses(dwFlags: UInt, pCallback: COpaquePointer?): Int
    fun CancelLicenseRestore(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc70b6334u, 0xa22eu, 0x4efbu, 0xa24515e65a004a13uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc70b6334u, 0xa22eu, 0x4efbu, 0xa24515e65a004a13uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IWMLicenseRestoreImpl).RestoreLicenses(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMLicenseRestoreImpl).CancelLicenseRestore() } },
            ))
        }
    }
}

private fun abiIWMLicenseRevocationAgent_3(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: UInt, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), a3.toInt(), address(a4), address(a5))

private fun abiIWMLicenseRevocationAgent_4(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3))

open class IWMLicenseRevocationAgent(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetLRBChallenge(pMachineID: CPointer<*>?, dwMachineIDLength: UInt, pChallenge: CPointer<*>?, dwChallengeLength: UInt, pChallengeOutput: CPointer<*>?, pdwChallengeOutputLength: CPointer<*>?): Int = checkHresult(abiIWMLicenseRevocationAgent_3(ptr, pMachineID, dwMachineIDLength, pChallenge, dwChallengeLength, pChallengeOutput, pdwChallengeOutputLength))
    fun GetLRBChallenge(pMachineID: CValuesRef<*>?, dwMachineIDLength: UInt, pChallenge: CValuesRef<*>?, dwChallengeLength: UInt, pChallengeOutput: CValuesRef<*>?, pdwChallengeOutputLength: CValuesRef<*>?): Int = memScoped { GetLRBChallenge(pMachineID?.getPointer(this), dwMachineIDLength, pChallenge?.getPointer(this), dwChallengeLength, pChallengeOutput?.getPointer(this), pdwChallengeOutputLength?.getPointer(this)) }
    fun ProcessLRB(pSignedLRB: CPointer<*>?, dwSignedLRBLength: UInt, pSignedACK: CPointer<*>?, pdwSignedACKLength: CPointer<*>?): Int = checkHresult(abiIWMLicenseRevocationAgent_4(ptr, pSignedLRB, dwSignedLRBLength, pSignedACK, pdwSignedACKLength))
    fun ProcessLRB(pSignedLRB: CValuesRef<*>?, dwSignedLRBLength: UInt, pSignedACK: CValuesRef<*>?, pdwSignedACKLength: CValuesRef<*>?): Int = memScoped { ProcessLRB(pSignedLRB?.getPointer(this), dwSignedLRBLength, pSignedACK?.getPointer(this), pdwSignedACKLength?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6967f2c9u, 0x4e26u, 0x4b57u, 0x8894799880f7ac7buL)
    }
}

interface IWMLicenseRevocationAgentImpl {
    fun GetLRBChallenge(pMachineID: COpaquePointer?, dwMachineIDLength: UInt, pChallenge: COpaquePointer?, dwChallengeLength: UInt, pChallengeOutput: COpaquePointer?, pdwChallengeOutputLength: COpaquePointer?): Int
    fun ProcessLRB(pSignedLRB: COpaquePointer?, dwSignedLRBLength: UInt, pSignedACK: COpaquePointer?, pdwSignedACKLength: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6967f2c9u, 0x4e26u, 0x4b57u, 0x8894799880f7ac7buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x6967f2c9u, 0x4e26u, 0x4b57u, 0x8894799880f7ac7buL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IWMLicenseRevocationAgentImpl).GetLRBChallenge(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IWMLicenseRevocationAgentImpl).ProcessLRB(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIWMMediaProps_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMMediaProps_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWMMediaProps_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IWMMediaProps(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetType(pguidType: CPointer<*>?): Int = checkHresult(abiIWMMediaProps_3(ptr, pguidType))
    fun GetType(pguidType: CValuesRef<*>?): Int = memScoped { GetType(pguidType?.getPointer(this)) }
    fun GetMediaType(pType: CPointer<*>?, pcbType: CPointer<*>?): Int = checkHresult(abiIWMMediaProps_4(ptr, pType, pcbType))
    fun GetMediaType(pType: CValuesRef<*>?, pcbType: CValuesRef<*>?): Int = memScoped { GetMediaType(pType?.getPointer(this), pcbType?.getPointer(this)) }
    fun SetMediaType(pType: CPointer<*>?): Int = checkHresult(abiIWMMediaProps_5(ptr, pType))
    fun SetMediaType(pType: CValuesRef<*>?): Int = memScoped { SetMediaType(pType?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x96406bceu, 0x2b2bu, 0x11d3u, 0xb36b00c04f6108ffuL)
    }
}

interface IWMMediaPropsImpl {
    fun GetType(pguidType: COpaquePointer?): Int
    fun GetMediaType(pType: COpaquePointer?, pcbType: COpaquePointer?): Int
    fun SetMediaType(pType: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x96406bceu, 0x2b2bu, 0x11d3u, 0xb36b00c04f6108ffuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x96406bceu, 0x2b2bu, 0x11d3u, 0xb36b00c04f6108ffuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMMediaPropsImpl).GetType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMMediaPropsImpl).GetMediaType(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMMediaPropsImpl).SetMediaType(a0) } },
            ))
        }
    }
}

private fun abiIWMMetadataEditor_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMMetadataEditor_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWMMetadataEditor_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IWMMetadataEditor(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Open(pwszFilename: CPointer<*>?): Int = checkHresult(abiIWMMetadataEditor_3(ptr, pwszFilename))
    fun Open(pwszFilename: CValuesRef<*>?): Int = memScoped { Open(pwszFilename?.getPointer(this)) }
    fun Close(): Int = checkHresult(abiIWMMetadataEditor_4(ptr))
    fun Flush(): Int = checkHresult(abiIWMMetadataEditor_5(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x96406bd9u, 0x2b2bu, 0x11d3u, 0xb36b00c04f6108ffuL)
    }
}

interface IWMMetadataEditorImpl {
    fun Open(pwszFilename: COpaquePointer?): Int
    fun Close(): Int
    fun Flush(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x96406bd9u, 0x2b2bu, 0x11d3u, 0xb36b00c04f6108ffuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x96406bd9u, 0x2b2bu, 0x11d3u, 0xb36b00c04f6108ffuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMMetadataEditorImpl).Open(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMMetadataEditorImpl).Close() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMMetadataEditorImpl).Flush() } },
            ))
        }
    }
}

private fun abiIWMMetadataEditor2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt())

open class IWMMetadataEditor2(ptr: COpaquePointer) : IWMMetadataEditor(ptr) {
    fun OpenEx(pwszFilename: CPointer<*>?, dwDesiredAccess: UInt, dwShareMode: UInt): Int = checkHresult(abiIWMMetadataEditor2_6(ptr, pwszFilename, dwDesiredAccess, dwShareMode))
    fun OpenEx(pwszFilename: CValuesRef<*>?, dwDesiredAccess: UInt, dwShareMode: UInt): Int = memScoped { OpenEx(pwszFilename?.getPointer(this), dwDesiredAccess, dwShareMode) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x203cffe3u, 0x2e18u, 0x4fdfu, 0xb59d6e71530534cfuL)
    }
}

interface IWMMetadataEditor2Impl : IWMMetadataEditorImpl {
    fun OpenEx(pwszFilename: COpaquePointer?, dwDesiredAccess: UInt, dwShareMode: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x203cffe3u, 0x2e18u, 0x4fdfu, 0xb59d6e71530534cfuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x203cffe3u, 0x2e18u, 0x4fdfu, 0xb59d6e71530534cfuL), guidOf(0x96406bd9u, 0x2b2bu, 0x11d3u, 0xb36b00c04f6108ffuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMMetadataEditor2Impl).Open(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMMetadataEditor2Impl).Close() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMMetadataEditor2Impl).Flush() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt -> implemented(self) { (it as IWMMetadataEditor2Impl).OpenEx(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIWMMutualExclusion_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMMutualExclusion_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IWMMutualExclusion(ptr: COpaquePointer) : IWMStreamList(ptr) {
    fun GetType(pguidType: CPointer<*>?): Int = checkHresult(abiIWMMutualExclusion_6(ptr, pguidType))
    fun GetType(pguidType: CValuesRef<*>?): Int = memScoped { GetType(pguidType?.getPointer(this)) }
    fun SetType(guidType: CPointer<*>?): Int = checkHresult(abiIWMMutualExclusion_7(ptr, guidType))
    fun SetType(guidType: CValuesRef<*>?): Int = memScoped { SetType(guidType?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x96406bdeu, 0x2b2bu, 0x11d3u, 0xb36b00c04f6108ffuL)
    }
}

interface IWMMutualExclusionImpl : IWMStreamListImpl {
    fun GetType(pguidType: COpaquePointer?): Int
    fun SetType(guidType: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x96406bdeu, 0x2b2bu, 0x11d3u, 0xb36b00c04f6108ffuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x96406bdeu, 0x2b2bu, 0x11d3u, 0xb36b00c04f6108ffuL), guidOf(0x96406bddu, 0x2b2bu, 0x11d3u, 0xb36b00c04f6108ffuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMMutualExclusionImpl).GetStreams(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UShort -> implemented(self) { (it as IWMMutualExclusionImpl).AddStream(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UShort -> implemented(self) { (it as IWMMutualExclusionImpl).RemoveStream(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMMutualExclusionImpl).GetType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMMutualExclusionImpl).SetType(a0) } },
            ))
        }
    }
}

private fun abiIWMMutualExclusion2_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWMMutualExclusion2_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMMutualExclusion2_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMMutualExclusion2_11(self: COpaquePointer?): Int = method(self, 11).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWMMutualExclusion2_12(self: COpaquePointer?, a0: UShort): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIWMMutualExclusion2_13(self: COpaquePointer?, a0: UShort, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIWMMutualExclusion2_14(self: COpaquePointer?, a0: UShort, a1: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIWMMutualExclusion2_15(self: COpaquePointer?, a0: UShort, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIWMMutualExclusion2_16(self: COpaquePointer?, a0: UShort, a1: UShort): Int = method(self, 16).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1.toInt())

private fun abiIWMMutualExclusion2_17(self: COpaquePointer?, a0: UShort, a1: UShort): Int = method(self, 17).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1.toInt())

open class IWMMutualExclusion2(ptr: COpaquePointer) : IWMMutualExclusion(ptr) {
    fun GetName(pwszName: CPointer<*>?, pcchName: CPointer<*>?): Int = checkHresult(abiIWMMutualExclusion2_8(ptr, pwszName, pcchName))
    fun GetName(pwszName: CValuesRef<*>?, pcchName: CValuesRef<*>?): Int = memScoped { GetName(pwszName?.getPointer(this), pcchName?.getPointer(this)) }
    fun SetName(pwszName: CPointer<*>?): Int = checkHresult(abiIWMMutualExclusion2_9(ptr, pwszName))
    fun SetName(pwszName: CValuesRef<*>?): Int = memScoped { SetName(pwszName?.getPointer(this)) }
    fun GetRecordCount(pwRecordCount: CPointer<*>?): Int = checkHresult(abiIWMMutualExclusion2_10(ptr, pwRecordCount))
    fun GetRecordCount(pwRecordCount: CValuesRef<*>?): Int = memScoped { GetRecordCount(pwRecordCount?.getPointer(this)) }
    fun AddRecord(): Int = checkHresult(abiIWMMutualExclusion2_11(ptr))
    fun RemoveRecord(wRecordNumber: UShort): Int = checkHresult(abiIWMMutualExclusion2_12(ptr, wRecordNumber))
    fun GetRecordName(wRecordNumber: UShort, pwszRecordName: CPointer<*>?, pcchRecordName: CPointer<*>?): Int = checkHresult(abiIWMMutualExclusion2_13(ptr, wRecordNumber, pwszRecordName, pcchRecordName))
    fun GetRecordName(wRecordNumber: UShort, pwszRecordName: CValuesRef<*>?, pcchRecordName: CValuesRef<*>?): Int = memScoped { GetRecordName(wRecordNumber, pwszRecordName?.getPointer(this), pcchRecordName?.getPointer(this)) }
    fun SetRecordName(wRecordNumber: UShort, pwszRecordName: CPointer<*>?): Int = checkHresult(abiIWMMutualExclusion2_14(ptr, wRecordNumber, pwszRecordName))
    fun SetRecordName(wRecordNumber: UShort, pwszRecordName: CValuesRef<*>?): Int = memScoped { SetRecordName(wRecordNumber, pwszRecordName?.getPointer(this)) }
    fun GetStreamsForRecord(wRecordNumber: UShort, pwStreamNumArray: CPointer<*>?, pcStreams: CPointer<*>?): Int = checkHresult(abiIWMMutualExclusion2_15(ptr, wRecordNumber, pwStreamNumArray, pcStreams))
    fun GetStreamsForRecord(wRecordNumber: UShort, pwStreamNumArray: CValuesRef<*>?, pcStreams: CValuesRef<*>?): Int = memScoped { GetStreamsForRecord(wRecordNumber, pwStreamNumArray?.getPointer(this), pcStreams?.getPointer(this)) }
    fun AddStreamForRecord(wRecordNumber: UShort, wStreamNumber: UShort): Int = checkHresult(abiIWMMutualExclusion2_16(ptr, wRecordNumber, wStreamNumber))
    fun RemoveStreamForRecord(wRecordNumber: UShort, wStreamNumber: UShort): Int = checkHresult(abiIWMMutualExclusion2_17(ptr, wRecordNumber, wStreamNumber))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x302b57du, 0x89d1u, 0x4ba2u, 0x85c9166f2c53eb91uL)
    }
}

interface IWMMutualExclusion2Impl : IWMMutualExclusionImpl {
    fun GetName(pwszName: COpaquePointer?, pcchName: COpaquePointer?): Int
    fun SetName(pwszName: COpaquePointer?): Int
    fun GetRecordCount(pwRecordCount: COpaquePointer?): Int
    fun AddRecord(): Int
    fun RemoveRecord(wRecordNumber: UShort): Int
    fun GetRecordName(wRecordNumber: UShort, pwszRecordName: COpaquePointer?, pcchRecordName: COpaquePointer?): Int
    fun SetRecordName(wRecordNumber: UShort, pwszRecordName: COpaquePointer?): Int
    fun GetStreamsForRecord(wRecordNumber: UShort, pwStreamNumArray: COpaquePointer?, pcStreams: COpaquePointer?): Int
    fun AddStreamForRecord(wRecordNumber: UShort, wStreamNumber: UShort): Int
    fun RemoveStreamForRecord(wRecordNumber: UShort, wStreamNumber: UShort): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x302b57du, 0x89d1u, 0x4ba2u, 0x85c9166f2c53eb91uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x302b57du, 0x89d1u, 0x4ba2u, 0x85c9166f2c53eb91uL), guidOf(0x96406bdeu, 0x2b2bu, 0x11d3u, 0xb36b00c04f6108ffuL), guidOf(0x96406bddu, 0x2b2bu, 0x11d3u, 0xb36b00c04f6108ffuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMMutualExclusion2Impl).GetStreams(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UShort -> implemented(self) { (it as IWMMutualExclusion2Impl).AddStream(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UShort -> implemented(self) { (it as IWMMutualExclusion2Impl).RemoveStream(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMMutualExclusion2Impl).GetType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMMutualExclusion2Impl).SetType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMMutualExclusion2Impl).GetName(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMMutualExclusion2Impl).SetName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMMutualExclusion2Impl).GetRecordCount(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMMutualExclusion2Impl).AddRecord() } },
                staticCFunction { self: COpaquePointer?, a0: UShort -> implemented(self) { (it as IWMMutualExclusion2Impl).RemoveRecord(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWMMutualExclusion2Impl).GetRecordName(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: COpaquePointer? -> implemented(self) { (it as IWMMutualExclusion2Impl).SetRecordName(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWMMutualExclusion2Impl).GetStreamsForRecord(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: UShort -> implemented(self) { (it as IWMMutualExclusion2Impl).AddStreamForRecord(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: UShort -> implemented(self) { (it as IWMMutualExclusion2Impl).RemoveStreamForRecord(a0, a1) } },
            ))
        }
    }
}

private fun abiIWMOutputMediaProps_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWMOutputMediaProps_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IWMOutputMediaProps(ptr: COpaquePointer) : IWMMediaProps(ptr) {
    fun GetStreamGroupName(pwszName: CPointer<*>?, pcchName: CPointer<*>?): Int = checkHresult(abiIWMOutputMediaProps_6(ptr, pwszName, pcchName))
    fun GetStreamGroupName(pwszName: CValuesRef<*>?, pcchName: CValuesRef<*>?): Int = memScoped { GetStreamGroupName(pwszName?.getPointer(this), pcchName?.getPointer(this)) }
    fun GetConnectionName(pwszName: CPointer<*>?, pcchName: CPointer<*>?): Int = checkHresult(abiIWMOutputMediaProps_7(ptr, pwszName, pcchName))
    fun GetConnectionName(pwszName: CValuesRef<*>?, pcchName: CValuesRef<*>?): Int = memScoped { GetConnectionName(pwszName?.getPointer(this), pcchName?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x96406bd7u, 0x2b2bu, 0x11d3u, 0xb36b00c04f6108ffuL)
    }
}

interface IWMOutputMediaPropsImpl : IWMMediaPropsImpl {
    fun GetStreamGroupName(pwszName: COpaquePointer?, pcchName: COpaquePointer?): Int
    fun GetConnectionName(pwszName: COpaquePointer?, pcchName: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x96406bd7u, 0x2b2bu, 0x11d3u, 0xb36b00c04f6108ffuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x96406bd7u, 0x2b2bu, 0x11d3u, 0xb36b00c04f6108ffuL), guidOf(0x96406bceu, 0x2b2bu, 0x11d3u, 0xb36b00c04f6108ffuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMOutputMediaPropsImpl).GetType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMOutputMediaPropsImpl).GetMediaType(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMOutputMediaPropsImpl).SetMediaType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMOutputMediaPropsImpl).GetStreamGroupName(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMOutputMediaPropsImpl).GetConnectionName(a0, a1) } },
            ))
        }
    }
}

private fun abiIWMPacketSize_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPacketSize_4(self: COpaquePointer?, a0: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class IWMPacketSize(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetMaxPacketSize(pdwMaxPacketSize: CPointer<*>?): Int = checkHresult(abiIWMPacketSize_3(ptr, pdwMaxPacketSize))
    fun GetMaxPacketSize(pdwMaxPacketSize: CValuesRef<*>?): Int = memScoped { GetMaxPacketSize(pdwMaxPacketSize?.getPointer(this)) }
    fun SetMaxPacketSize(dwMaxPacketSize: UInt): Int = checkHresult(abiIWMPacketSize_4(ptr, dwMaxPacketSize))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcdfb97abu, 0x188fu, 0x40b3u, 0xb6435b7903975c59uL)
    }
}

interface IWMPacketSizeImpl {
    fun GetMaxPacketSize(pdwMaxPacketSize: COpaquePointer?): Int
    fun SetMaxPacketSize(dwMaxPacketSize: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcdfb97abu, 0x188fu, 0x40b3u, 0xb6435b7903975c59uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xcdfb97abu, 0x188fu, 0x40b3u, 0xb6435b7903975c59uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPacketSizeImpl).GetMaxPacketSize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IWMPacketSizeImpl).SetMaxPacketSize(a0) } },
            ))
        }
    }
}

private fun abiIWMPacketSize2_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPacketSize2_6(self: COpaquePointer?, a0: UInt): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class IWMPacketSize2(ptr: COpaquePointer) : IWMPacketSize(ptr) {
    fun GetMinPacketSize(pdwMinPacketSize: CPointer<*>?): Int = checkHresult(abiIWMPacketSize2_5(ptr, pdwMinPacketSize))
    fun GetMinPacketSize(pdwMinPacketSize: CValuesRef<*>?): Int = memScoped { GetMinPacketSize(pdwMinPacketSize?.getPointer(this)) }
    fun SetMinPacketSize(dwMinPacketSize: UInt): Int = checkHresult(abiIWMPacketSize2_6(ptr, dwMinPacketSize))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8bfc2b9eu, 0xb646u, 0x4233u, 0xa8771c6a079669dcuL)
    }
}

interface IWMPacketSize2Impl : IWMPacketSizeImpl {
    fun GetMinPacketSize(pdwMinPacketSize: COpaquePointer?): Int
    fun SetMinPacketSize(dwMinPacketSize: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8bfc2b9eu, 0xb646u, 0x4233u, 0xa8771c6a079669dcuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x8bfc2b9eu, 0xb646u, 0x4233u, 0xa8771c6a079669dcuL), guidOf(0xcdfb97abu, 0x188fu, 0x40b3u, 0xb6435b7903975c59uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPacketSize2Impl).GetMaxPacketSize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IWMPacketSize2Impl).SetMaxPacketSize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPacketSize2Impl).GetMinPacketSize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IWMPacketSize2Impl).SetMinPacketSize(a0) } },
            ))
        }
    }
}

private fun abiIWMPlayerHook_3(self: COpaquePointer?): Int = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IWMPlayerHook(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun PreDecode(): Int = checkHresult(abiIWMPlayerHook_3(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe5b7ca9au, 0xf1cu, 0x4f66u, 0x900274ec50d8b304uL)
    }
}

interface IWMPlayerHookImpl {
    fun PreDecode(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe5b7ca9au, 0xf1cu, 0x4f66u, 0x900274ec50d8b304uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xe5b7ca9au, 0xf1cu, 0x4f66u, 0x900274ec50d8b304uL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMPlayerHookImpl).PreDecode() } },
            ))
        }
    }
}

private fun abiIWMPlayerTimestampHook_3(self: COpaquePointer?, a0: Long, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1))

open class IWMPlayerTimestampHook(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun MapTimestamp(rtIn: Long, prtOut: CPointer<*>?): Int = checkHresult(abiIWMPlayerTimestampHook_3(ptr, rtIn, prtOut))
    fun MapTimestamp(rtIn: Long, prtOut: CValuesRef<*>?): Int = memScoped { MapTimestamp(rtIn, prtOut?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x28580ddau, 0xd98eu, 0x48d0u, 0xb7ae69e473a02825uL)
    }
}

interface IWMPlayerTimestampHookImpl {
    fun MapTimestamp(rtIn: Long, prtOut: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x28580ddau, 0xd98eu, 0x48d0u, 0xb7ae69e473a02825uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x28580ddau, 0xd98eu, 0x48d0u, 0xb7ae69e473a02825uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Long, a1: COpaquePointer? -> implemented(self) { (it as IWMPlayerTimestampHookImpl).MapTimestamp(a0, a1) } },
            ))
        }
    }
}

private fun abiIWMProfile_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMProfile_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWMProfile_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMProfile_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWMProfile_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMProfile_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMProfile_9(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIWMProfile_10(self: COpaquePointer?, a0: UShort, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIWMProfile_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMProfile_12(self: COpaquePointer?, a0: UShort): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIWMProfile_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMProfile_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMProfile_15(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWMProfile_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMProfile_17(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIWMProfile_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMProfile_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMProfile_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IWMProfile(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetVersion(pdwVersion: CPointer<*>?): Int = checkHresult(abiIWMProfile_3(ptr, pdwVersion))
    fun GetVersion(pdwVersion: CValuesRef<*>?): Int = memScoped { GetVersion(pdwVersion?.getPointer(this)) }
    fun GetName(pwszName: CPointer<*>?, pcchName: CPointer<*>?): Int = checkHresult(abiIWMProfile_4(ptr, pwszName, pcchName))
    fun GetName(pwszName: CValuesRef<*>?, pcchName: CValuesRef<*>?): Int = memScoped { GetName(pwszName?.getPointer(this), pcchName?.getPointer(this)) }
    fun SetName(pwszName: CPointer<*>?): Int = checkHresult(abiIWMProfile_5(ptr, pwszName))
    fun SetName(pwszName: CValuesRef<*>?): Int = memScoped { SetName(pwszName?.getPointer(this)) }
    fun GetDescription(pwszDescription: CPointer<*>?, pcchDescription: CPointer<*>?): Int = checkHresult(abiIWMProfile_6(ptr, pwszDescription, pcchDescription))
    fun GetDescription(pwszDescription: CValuesRef<*>?, pcchDescription: CValuesRef<*>?): Int = memScoped { GetDescription(pwszDescription?.getPointer(this), pcchDescription?.getPointer(this)) }
    fun SetDescription(pwszDescription: CPointer<*>?): Int = checkHresult(abiIWMProfile_7(ptr, pwszDescription))
    fun SetDescription(pwszDescription: CValuesRef<*>?): Int = memScoped { SetDescription(pwszDescription?.getPointer(this)) }
    fun GetStreamCount(pcStreams: CPointer<*>?): Int = checkHresult(abiIWMProfile_8(ptr, pcStreams))
    fun GetStreamCount(pcStreams: CValuesRef<*>?): Int = memScoped { GetStreamCount(pcStreams?.getPointer(this)) }
    fun GetStream(dwStreamIndex: UInt, ppConfig: CPointer<*>?): Int = checkHresult(abiIWMProfile_9(ptr, dwStreamIndex, ppConfig))
    fun GetStream(dwStreamIndex: UInt, ppConfig: CValuesRef<*>?): Int = memScoped { GetStream(dwStreamIndex, ppConfig?.getPointer(this)) }
    fun GetStreamByNumber(wStreamNum: UShort, ppConfig: CPointer<*>?): Int = checkHresult(abiIWMProfile_10(ptr, wStreamNum, ppConfig))
    fun GetStreamByNumber(wStreamNum: UShort, ppConfig: CValuesRef<*>?): Int = memScoped { GetStreamByNumber(wStreamNum, ppConfig?.getPointer(this)) }
    fun RemoveStream(pConfig: CPointer<*>?): Int = checkHresult(abiIWMProfile_11(ptr, pConfig))
    fun RemoveStream(pConfig: CValuesRef<*>?): Int = memScoped { RemoveStream(pConfig?.getPointer(this)) }
    fun RemoveStreamByNumber(wStreamNum: UShort): Int = checkHresult(abiIWMProfile_12(ptr, wStreamNum))
    fun AddStream(pConfig: CPointer<*>?): Int = checkHresult(abiIWMProfile_13(ptr, pConfig))
    fun AddStream(pConfig: CValuesRef<*>?): Int = memScoped { AddStream(pConfig?.getPointer(this)) }
    fun ReconfigStream(pConfig: CPointer<*>?): Int = checkHresult(abiIWMProfile_14(ptr, pConfig))
    fun ReconfigStream(pConfig: CValuesRef<*>?): Int = memScoped { ReconfigStream(pConfig?.getPointer(this)) }
    fun CreateNewStream(guidStreamType: CPointer<*>?, ppConfig: CPointer<*>?): Int = checkHresult(abiIWMProfile_15(ptr, guidStreamType, ppConfig))
    fun CreateNewStream(guidStreamType: CValuesRef<*>?, ppConfig: CValuesRef<*>?): Int = memScoped { CreateNewStream(guidStreamType?.getPointer(this), ppConfig?.getPointer(this)) }
    fun GetMutualExclusionCount(pcME: CPointer<*>?): Int = checkHresult(abiIWMProfile_16(ptr, pcME))
    fun GetMutualExclusionCount(pcME: CValuesRef<*>?): Int = memScoped { GetMutualExclusionCount(pcME?.getPointer(this)) }
    fun GetMutualExclusion(dwMEIndex: UInt, ppME: CPointer<*>?): Int = checkHresult(abiIWMProfile_17(ptr, dwMEIndex, ppME))
    fun GetMutualExclusion(dwMEIndex: UInt, ppME: CValuesRef<*>?): Int = memScoped { GetMutualExclusion(dwMEIndex, ppME?.getPointer(this)) }
    fun RemoveMutualExclusion(pME: CPointer<*>?): Int = checkHresult(abiIWMProfile_18(ptr, pME))
    fun RemoveMutualExclusion(pME: CValuesRef<*>?): Int = memScoped { RemoveMutualExclusion(pME?.getPointer(this)) }
    fun AddMutualExclusion(pME: CPointer<*>?): Int = checkHresult(abiIWMProfile_19(ptr, pME))
    fun AddMutualExclusion(pME: CValuesRef<*>?): Int = memScoped { AddMutualExclusion(pME?.getPointer(this)) }
    fun CreateNewMutualExclusion(ppME: CPointer<*>?): Int = checkHresult(abiIWMProfile_20(ptr, ppME))
    fun CreateNewMutualExclusion(ppME: CValuesRef<*>?): Int = memScoped { CreateNewMutualExclusion(ppME?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x96406bdbu, 0x2b2bu, 0x11d3u, 0xb36b00c04f6108ffuL)
    }
}

interface IWMProfileImpl {
    fun GetVersion(pdwVersion: COpaquePointer?): Int
    fun GetName(pwszName: COpaquePointer?, pcchName: COpaquePointer?): Int
    fun SetName(pwszName: COpaquePointer?): Int
    fun GetDescription(pwszDescription: COpaquePointer?, pcchDescription: COpaquePointer?): Int
    fun SetDescription(pwszDescription: COpaquePointer?): Int
    fun GetStreamCount(pcStreams: COpaquePointer?): Int
    fun GetStream(dwStreamIndex: UInt, ppConfig: COpaquePointer?): Int
    fun GetStreamByNumber(wStreamNum: UShort, ppConfig: COpaquePointer?): Int
    fun RemoveStream(pConfig: COpaquePointer?): Int
    fun RemoveStreamByNumber(wStreamNum: UShort): Int
    fun AddStream(pConfig: COpaquePointer?): Int
    fun ReconfigStream(pConfig: COpaquePointer?): Int
    fun CreateNewStream(guidStreamType: COpaquePointer?, ppConfig: COpaquePointer?): Int
    fun GetMutualExclusionCount(pcME: COpaquePointer?): Int
    fun GetMutualExclusion(dwMEIndex: UInt, ppME: COpaquePointer?): Int
    fun RemoveMutualExclusion(pME: COpaquePointer?): Int
    fun AddMutualExclusion(pME: COpaquePointer?): Int
    fun CreateNewMutualExclusion(ppME: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x96406bdbu, 0x2b2bu, 0x11d3u, 0xb36b00c04f6108ffuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x96406bdbu, 0x2b2bu, 0x11d3u, 0xb36b00c04f6108ffuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMProfileImpl).GetVersion(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMProfileImpl).GetName(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMProfileImpl).SetName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMProfileImpl).GetDescription(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMProfileImpl).SetDescription(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMProfileImpl).GetStreamCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IWMProfileImpl).GetStream(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: COpaquePointer? -> implemented(self) { (it as IWMProfileImpl).GetStreamByNumber(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMProfileImpl).RemoveStream(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UShort -> implemented(self) { (it as IWMProfileImpl).RemoveStreamByNumber(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMProfileImpl).AddStream(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMProfileImpl).ReconfigStream(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMProfileImpl).CreateNewStream(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMProfileImpl).GetMutualExclusionCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IWMProfileImpl).GetMutualExclusion(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMProfileImpl).RemoveMutualExclusion(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMProfileImpl).AddMutualExclusion(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMProfileImpl).CreateNewMutualExclusion(a0) } },
            ))
        }
    }
}

private fun abiIWMProfile2_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IWMProfile2(ptr: COpaquePointer) : IWMProfile(ptr) {
    fun GetProfileID(pguidID: CPointer<*>?): Int = checkHresult(abiIWMProfile2_21(ptr, pguidID))
    fun GetProfileID(pguidID: CValuesRef<*>?): Int = memScoped { GetProfileID(pguidID?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7e72d33u, 0xd94eu, 0x4be7u, 0x884360ae5ff7e5f5uL)
    }
}

interface IWMProfile2Impl : IWMProfileImpl {
    fun GetProfileID(pguidID: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7e72d33u, 0xd94eu, 0x4be7u, 0x884360ae5ff7e5f5uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x7e72d33u, 0xd94eu, 0x4be7u, 0x884360ae5ff7e5f5uL), guidOf(0x96406bdbu, 0x2b2bu, 0x11d3u, 0xb36b00c04f6108ffuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMProfile2Impl).GetVersion(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMProfile2Impl).GetName(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMProfile2Impl).SetName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMProfile2Impl).GetDescription(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMProfile2Impl).SetDescription(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMProfile2Impl).GetStreamCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IWMProfile2Impl).GetStream(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: COpaquePointer? -> implemented(self) { (it as IWMProfile2Impl).GetStreamByNumber(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMProfile2Impl).RemoveStream(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UShort -> implemented(self) { (it as IWMProfile2Impl).RemoveStreamByNumber(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMProfile2Impl).AddStream(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMProfile2Impl).ReconfigStream(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMProfile2Impl).CreateNewStream(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMProfile2Impl).GetMutualExclusionCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IWMProfile2Impl).GetMutualExclusion(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMProfile2Impl).RemoveMutualExclusion(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMProfile2Impl).AddMutualExclusion(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMProfile2Impl).CreateNewMutualExclusion(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMProfile2Impl).GetProfileID(a0) } },
            ))
        }
    }
}

private fun abiIWMProfile3_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMProfile3_23(self: COpaquePointer?, a0: Int): Int = method(self, 23).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIWMProfile3_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMProfile3_25(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIWMProfile3_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMProfile3_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMProfile3_28(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMProfile3_29(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMProfile3_30(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMProfile3_31(self: COpaquePointer?): Int = method(self, 31).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWMProfile3_32(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 32).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMProfile3_33(self: COpaquePointer?, a0: ULong, a1: CPointer<*>?): Int = method(self, 33).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0.toLong(), address(a1))

open class IWMProfile3(ptr: COpaquePointer) : IWMProfile2(ptr) {
    fun GetStorageFormat(pnStorageFormat: CPointer<*>?): Int = checkHresult(abiIWMProfile3_22(ptr, pnStorageFormat))
    fun GetStorageFormat(pnStorageFormat: CValuesRef<*>?): Int = memScoped { GetStorageFormat(pnStorageFormat?.getPointer(this)) }
    fun SetStorageFormat(nStorageFormat: Int): Int = checkHresult(abiIWMProfile3_23(ptr, nStorageFormat))
    fun GetBandwidthSharingCount(pcBS: CPointer<*>?): Int = checkHresult(abiIWMProfile3_24(ptr, pcBS))
    fun GetBandwidthSharingCount(pcBS: CValuesRef<*>?): Int = memScoped { GetBandwidthSharingCount(pcBS?.getPointer(this)) }
    fun GetBandwidthSharing(dwBSIndex: UInt, ppBS: CPointer<*>?): Int = checkHresult(abiIWMProfile3_25(ptr, dwBSIndex, ppBS))
    fun GetBandwidthSharing(dwBSIndex: UInt, ppBS: CValuesRef<*>?): Int = memScoped { GetBandwidthSharing(dwBSIndex, ppBS?.getPointer(this)) }
    fun RemoveBandwidthSharing(pBS: CPointer<*>?): Int = checkHresult(abiIWMProfile3_26(ptr, pBS))
    fun RemoveBandwidthSharing(pBS: CValuesRef<*>?): Int = memScoped { RemoveBandwidthSharing(pBS?.getPointer(this)) }
    fun AddBandwidthSharing(pBS: CPointer<*>?): Int = checkHresult(abiIWMProfile3_27(ptr, pBS))
    fun AddBandwidthSharing(pBS: CValuesRef<*>?): Int = memScoped { AddBandwidthSharing(pBS?.getPointer(this)) }
    fun CreateNewBandwidthSharing(ppBS: CPointer<*>?): Int = checkHresult(abiIWMProfile3_28(ptr, ppBS))
    fun CreateNewBandwidthSharing(ppBS: CValuesRef<*>?): Int = memScoped { CreateNewBandwidthSharing(ppBS?.getPointer(this)) }
    fun GetStreamPrioritization(ppSP: CPointer<*>?): Int = checkHresult(abiIWMProfile3_29(ptr, ppSP))
    fun GetStreamPrioritization(ppSP: CValuesRef<*>?): Int = memScoped { GetStreamPrioritization(ppSP?.getPointer(this)) }
    fun SetStreamPrioritization(pSP: CPointer<*>?): Int = checkHresult(abiIWMProfile3_30(ptr, pSP))
    fun SetStreamPrioritization(pSP: CValuesRef<*>?): Int = memScoped { SetStreamPrioritization(pSP?.getPointer(this)) }
    fun RemoveStreamPrioritization(): Int = checkHresult(abiIWMProfile3_31(ptr))
    fun CreateNewStreamPrioritization(ppSP: CPointer<*>?): Int = checkHresult(abiIWMProfile3_32(ptr, ppSP))
    fun CreateNewStreamPrioritization(ppSP: CValuesRef<*>?): Int = memScoped { CreateNewStreamPrioritization(ppSP?.getPointer(this)) }
    fun GetExpectedPacketCount(msDuration: ULong, pcPackets: CPointer<*>?): Int = checkHresult(abiIWMProfile3_33(ptr, msDuration, pcPackets))
    fun GetExpectedPacketCount(msDuration: ULong, pcPackets: CValuesRef<*>?): Int = memScoped { GetExpectedPacketCount(msDuration, pcPackets?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xef96ccu, 0xa461u, 0x4546u, 0x8bcdc9a28f0e06f5uL)
    }
}

interface IWMProfile3Impl : IWMProfile2Impl {
    fun GetStorageFormat(pnStorageFormat: COpaquePointer?): Int
    fun SetStorageFormat(nStorageFormat: Int): Int
    fun GetBandwidthSharingCount(pcBS: COpaquePointer?): Int
    fun GetBandwidthSharing(dwBSIndex: UInt, ppBS: COpaquePointer?): Int
    fun RemoveBandwidthSharing(pBS: COpaquePointer?): Int
    fun AddBandwidthSharing(pBS: COpaquePointer?): Int
    fun CreateNewBandwidthSharing(ppBS: COpaquePointer?): Int
    fun GetStreamPrioritization(ppSP: COpaquePointer?): Int
    fun SetStreamPrioritization(pSP: COpaquePointer?): Int
    fun RemoveStreamPrioritization(): Int
    fun CreateNewStreamPrioritization(ppSP: COpaquePointer?): Int
    fun GetExpectedPacketCount(msDuration: ULong, pcPackets: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xef96ccu, 0xa461u, 0x4546u, 0x8bcdc9a28f0e06f5uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xef96ccu, 0xa461u, 0x4546u, 0x8bcdc9a28f0e06f5uL), guidOf(0x7e72d33u, 0xd94eu, 0x4be7u, 0x884360ae5ff7e5f5uL), guidOf(0x96406bdbu, 0x2b2bu, 0x11d3u, 0xb36b00c04f6108ffuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMProfile3Impl).GetVersion(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMProfile3Impl).GetName(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMProfile3Impl).SetName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMProfile3Impl).GetDescription(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMProfile3Impl).SetDescription(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMProfile3Impl).GetStreamCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IWMProfile3Impl).GetStream(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: COpaquePointer? -> implemented(self) { (it as IWMProfile3Impl).GetStreamByNumber(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMProfile3Impl).RemoveStream(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UShort -> implemented(self) { (it as IWMProfile3Impl).RemoveStreamByNumber(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMProfile3Impl).AddStream(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMProfile3Impl).ReconfigStream(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMProfile3Impl).CreateNewStream(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMProfile3Impl).GetMutualExclusionCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IWMProfile3Impl).GetMutualExclusion(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMProfile3Impl).RemoveMutualExclusion(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMProfile3Impl).AddMutualExclusion(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMProfile3Impl).CreateNewMutualExclusion(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMProfile3Impl).GetProfileID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMProfile3Impl).GetStorageFormat(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IWMProfile3Impl).SetStorageFormat(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMProfile3Impl).GetBandwidthSharingCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IWMProfile3Impl).GetBandwidthSharing(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMProfile3Impl).RemoveBandwidthSharing(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMProfile3Impl).AddBandwidthSharing(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMProfile3Impl).CreateNewBandwidthSharing(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMProfile3Impl).GetStreamPrioritization(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMProfile3Impl).SetStreamPrioritization(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMProfile3Impl).RemoveStreamPrioritization() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMProfile3Impl).CreateNewStreamPrioritization(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as IWMProfile3Impl).GetExpectedPacketCount(a0, a1) } },
            ))
        }
    }
}

private fun abiIWMProfileManager_3(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIWMProfileManager_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWMProfileManager_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWMProfileManager_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIWMProfileManager_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMProfileManager_8(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

open class IWMProfileManager(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun CreateEmptyProfile(dwVersion: Int, ppProfile: CPointer<*>?): Int = checkHresult(abiIWMProfileManager_3(ptr, dwVersion, ppProfile))
    fun CreateEmptyProfile(dwVersion: Int, ppProfile: CValuesRef<*>?): Int = memScoped { CreateEmptyProfile(dwVersion, ppProfile?.getPointer(this)) }
    fun LoadProfileByID(guidProfile: CPointer<*>?, ppProfile: CPointer<*>?): Int = checkHresult(abiIWMProfileManager_4(ptr, guidProfile, ppProfile))
    fun LoadProfileByID(guidProfile: CValuesRef<*>?, ppProfile: CValuesRef<*>?): Int = memScoped { LoadProfileByID(guidProfile?.getPointer(this), ppProfile?.getPointer(this)) }
    fun LoadProfileByData(pwszProfile: CPointer<*>?, ppProfile: CPointer<*>?): Int = checkHresult(abiIWMProfileManager_5(ptr, pwszProfile, ppProfile))
    fun LoadProfileByData(pwszProfile: CValuesRef<*>?, ppProfile: CValuesRef<*>?): Int = memScoped { LoadProfileByData(pwszProfile?.getPointer(this), ppProfile?.getPointer(this)) }
    fun SaveProfile(pIWMProfile: CPointer<*>?, pwszProfile: CPointer<*>?, pdwLength: CPointer<*>?): Int = checkHresult(abiIWMProfileManager_6(ptr, pIWMProfile, pwszProfile, pdwLength))
    fun SaveProfile(pIWMProfile: CValuesRef<*>?, pwszProfile: CValuesRef<*>?, pdwLength: CValuesRef<*>?): Int = memScoped { SaveProfile(pIWMProfile?.getPointer(this), pwszProfile?.getPointer(this), pdwLength?.getPointer(this)) }
    fun GetSystemProfileCount(pcProfiles: CPointer<*>?): Int = checkHresult(abiIWMProfileManager_7(ptr, pcProfiles))
    fun GetSystemProfileCount(pcProfiles: CValuesRef<*>?): Int = memScoped { GetSystemProfileCount(pcProfiles?.getPointer(this)) }
    fun LoadSystemProfile(dwProfileIndex: UInt, ppProfile: CPointer<*>?): Int = checkHresult(abiIWMProfileManager_8(ptr, dwProfileIndex, ppProfile))
    fun LoadSystemProfile(dwProfileIndex: UInt, ppProfile: CValuesRef<*>?): Int = memScoped { LoadSystemProfile(dwProfileIndex, ppProfile?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd16679f2u, 0x6ca0u, 0x472du, 0x8d312f5d55aee155uL)
    }
}

interface IWMProfileManagerImpl {
    fun CreateEmptyProfile(dwVersion: Int, ppProfile: COpaquePointer?): Int
    fun LoadProfileByID(guidProfile: COpaquePointer?, ppProfile: COpaquePointer?): Int
    fun LoadProfileByData(pwszProfile: COpaquePointer?, ppProfile: COpaquePointer?): Int
    fun SaveProfile(pIWMProfile: COpaquePointer?, pwszProfile: COpaquePointer?, pdwLength: COpaquePointer?): Int
    fun GetSystemProfileCount(pcProfiles: COpaquePointer?): Int
    fun LoadSystemProfile(dwProfileIndex: UInt, ppProfile: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd16679f2u, 0x6ca0u, 0x472du, 0x8d312f5d55aee155uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd16679f2u, 0x6ca0u, 0x472du, 0x8d312f5d55aee155uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IWMProfileManagerImpl).CreateEmptyProfile(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMProfileManagerImpl).LoadProfileByID(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMProfileManagerImpl).LoadProfileByData(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWMProfileManagerImpl).SaveProfile(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMProfileManagerImpl).GetSystemProfileCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IWMProfileManagerImpl).LoadSystemProfile(a0, a1) } },
            ))
        }
    }
}

private fun abiIWMProfileManager2_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMProfileManager2_10(self: COpaquePointer?, a0: Int): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class IWMProfileManager2(ptr: COpaquePointer) : IWMProfileManager(ptr) {
    fun GetSystemProfileVersion(pdwVersion: CPointer<*>?): Int = checkHresult(abiIWMProfileManager2_9(ptr, pdwVersion))
    fun GetSystemProfileVersion(pdwVersion: CValuesRef<*>?): Int = memScoped { GetSystemProfileVersion(pdwVersion?.getPointer(this)) }
    fun SetSystemProfileVersion(dwVersion: Int): Int = checkHresult(abiIWMProfileManager2_10(ptr, dwVersion))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7a924e51u, 0x73c1u, 0x494du, 0x801923d37ed9b89auL)
    }
}

interface IWMProfileManager2Impl : IWMProfileManagerImpl {
    fun GetSystemProfileVersion(pdwVersion: COpaquePointer?): Int
    fun SetSystemProfileVersion(dwVersion: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7a924e51u, 0x73c1u, 0x494du, 0x801923d37ed9b89auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x7a924e51u, 0x73c1u, 0x494du, 0x801923d37ed9b89auL), guidOf(0xd16679f2u, 0x6ca0u, 0x472du, 0x8d312f5d55aee155uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IWMProfileManager2Impl).CreateEmptyProfile(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMProfileManager2Impl).LoadProfileByID(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMProfileManager2Impl).LoadProfileByData(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWMProfileManager2Impl).SaveProfile(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMProfileManager2Impl).GetSystemProfileCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IWMProfileManager2Impl).LoadSystemProfile(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMProfileManager2Impl).GetSystemProfileVersion(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IWMProfileManager2Impl).SetSystemProfileVersion(a0) } },
            ))
        }
    }
}

private fun abiIWMProfileManagerLanguage_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMProfileManagerLanguage_4(self: COpaquePointer?, a0: UShort): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class IWMProfileManagerLanguage(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetUserLanguageID(wLangID: CPointer<*>?): Int = checkHresult(abiIWMProfileManagerLanguage_3(ptr, wLangID))
    fun GetUserLanguageID(wLangID: CValuesRef<*>?): Int = memScoped { GetUserLanguageID(wLangID?.getPointer(this)) }
    fun SetUserLanguageID(wLangID: UShort): Int = checkHresult(abiIWMProfileManagerLanguage_4(ptr, wLangID))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xba4dcc78u, 0x7ee0u, 0x4ab8u, 0xb27adbce8bc51454uL)
    }
}

interface IWMProfileManagerLanguageImpl {
    fun GetUserLanguageID(wLangID: COpaquePointer?): Int
    fun SetUserLanguageID(wLangID: UShort): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xba4dcc78u, 0x7ee0u, 0x4ab8u, 0xb27adbce8bc51454uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xba4dcc78u, 0x7ee0u, 0x4ab8u, 0xb27adbce8bc51454uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMProfileManagerLanguageImpl).GetUserLanguageID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UShort -> implemented(self) { (it as IWMProfileManagerLanguageImpl).SetUserLanguageID(a0) } },
            ))
        }
    }
}

private fun abiIWMPropertyVault_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPropertyVault_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiIWMPropertyVault_5(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?, a3: UInt): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Int, Long, Int) -> Int>>()!!(address(self), address(a0), a1, address(a2), a3.toInt())

private fun abiIWMPropertyVault_6(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), address(a3), address(a4), address(a5))

private fun abiIWMPropertyVault_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMPropertyVault_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IWMPropertyVault(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetPropertyCount(pdwCount: CPointer<*>?): Int = checkHresult(abiIWMPropertyVault_3(ptr, pdwCount))
    fun GetPropertyCount(pdwCount: CValuesRef<*>?): Int = memScoped { GetPropertyCount(pdwCount?.getPointer(this)) }
    fun GetPropertyByName(pszName: CPointer<*>?, pType: CPointer<*>?, pValue: CPointer<*>?, pdwSize: CPointer<*>?): Int = checkHresult(abiIWMPropertyVault_4(ptr, pszName, pType, pValue, pdwSize))
    fun GetPropertyByName(pszName: CValuesRef<*>?, pType: CValuesRef<*>?, pValue: CValuesRef<*>?, pdwSize: CValuesRef<*>?): Int = memScoped { GetPropertyByName(pszName?.getPointer(this), pType?.getPointer(this), pValue?.getPointer(this), pdwSize?.getPointer(this)) }
    fun SetProperty(pszName: CPointer<*>?, pType: Int, pValue: CPointer<*>?, dwSize: UInt): Int = checkHresult(abiIWMPropertyVault_5(ptr, pszName, pType, pValue, dwSize))
    fun SetProperty(pszName: CValuesRef<*>?, pType: Int, pValue: CValuesRef<*>?, dwSize: UInt): Int = memScoped { SetProperty(pszName?.getPointer(this), pType, pValue?.getPointer(this), dwSize) }
    fun GetPropertyByIndex(dwIndex: UInt, pszName: CPointer<*>?, pdwNameLen: CPointer<*>?, pType: CPointer<*>?, pValue: CPointer<*>?, pdwSize: CPointer<*>?): Int = checkHresult(abiIWMPropertyVault_6(ptr, dwIndex, pszName, pdwNameLen, pType, pValue, pdwSize))
    fun GetPropertyByIndex(dwIndex: UInt, pszName: CValuesRef<*>?, pdwNameLen: CValuesRef<*>?, pType: CValuesRef<*>?, pValue: CValuesRef<*>?, pdwSize: CValuesRef<*>?): Int = memScoped { GetPropertyByIndex(dwIndex, pszName?.getPointer(this), pdwNameLen?.getPointer(this), pType?.getPointer(this), pValue?.getPointer(this), pdwSize?.getPointer(this)) }
    fun CopyPropertiesFrom(pIWMPropertyVault: CPointer<*>?): Int = checkHresult(abiIWMPropertyVault_7(ptr, pIWMPropertyVault))
    fun CopyPropertiesFrom(pIWMPropertyVault: CValuesRef<*>?): Int = memScoped { CopyPropertiesFrom(pIWMPropertyVault?.getPointer(this)) }
    fun Clear(): Int = checkHresult(abiIWMPropertyVault_8(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x72995a79u, 0x5090u, 0x42a4u, 0x9c8cd9d0b6d34be5uL)
    }
}

interface IWMPropertyVaultImpl {
    fun GetPropertyCount(pdwCount: COpaquePointer?): Int
    fun GetPropertyByName(pszName: COpaquePointer?, pType: COpaquePointer?, pValue: COpaquePointer?, pdwSize: COpaquePointer?): Int
    fun SetProperty(pszName: COpaquePointer?, pType: Int, pValue: COpaquePointer?, dwSize: UInt): Int
    fun GetPropertyByIndex(dwIndex: UInt, pszName: COpaquePointer?, pdwNameLen: COpaquePointer?, pType: COpaquePointer?, pValue: COpaquePointer?, pdwSize: COpaquePointer?): Int
    fun CopyPropertiesFrom(pIWMPropertyVault: COpaquePointer?): Int
    fun Clear(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x72995a79u, 0x5090u, 0x42a4u, 0x9c8cd9d0b6d34be5uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x72995a79u, 0x5090u, 0x42a4u, 0x9c8cd9d0b6d34be5uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPropertyVaultImpl).GetPropertyCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IWMPropertyVaultImpl).GetPropertyByName(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: UInt -> implemented(self) { (it as IWMPropertyVaultImpl).SetProperty(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IWMPropertyVaultImpl).GetPropertyByIndex(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMPropertyVaultImpl).CopyPropertiesFrom(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMPropertyVaultImpl).Clear() } },
            ))
        }
    }
}

private fun abiIWMProximityDetection_3(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: UInt, a4: UInt, a5: CPointer<*>?, a6: CPointer<*>?, a7: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int, Long, Int, Int, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), a3.toInt(), a4.toInt(), address(a5), address(a6), address(a7))

open class IWMProximityDetection(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun StartDetection(pbRegistrationMsg: CPointer<*>?, cbRegistrationMsg: UInt, pbLocalAddress: CPointer<*>?, cbLocalAddress: UInt, dwExtraPortsAllowed: UInt, ppRegistrationResponseMsg: CPointer<*>?, pCallback: CPointer<*>?, pvContext: CPointer<*>?): Int = checkHresult(abiIWMProximityDetection_3(ptr, pbRegistrationMsg, cbRegistrationMsg, pbLocalAddress, cbLocalAddress, dwExtraPortsAllowed, ppRegistrationResponseMsg, pCallback, pvContext))
    fun StartDetection(pbRegistrationMsg: CValuesRef<*>?, cbRegistrationMsg: UInt, pbLocalAddress: CValuesRef<*>?, cbLocalAddress: UInt, dwExtraPortsAllowed: UInt, ppRegistrationResponseMsg: CValuesRef<*>?, pCallback: CValuesRef<*>?, pvContext: CValuesRef<*>?): Int = memScoped { StartDetection(pbRegistrationMsg?.getPointer(this), cbRegistrationMsg, pbLocalAddress?.getPointer(this), cbLocalAddress, dwExtraPortsAllowed, ppRegistrationResponseMsg?.getPointer(this), pCallback?.getPointer(this), pvContext?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6a9fd8eeu, 0xb651u, 0x4bf0u, 0xb8497d4ece79a2b1uL)
    }
}

interface IWMProximityDetectionImpl {
    fun StartDetection(pbRegistrationMsg: COpaquePointer?, cbRegistrationMsg: UInt, pbLocalAddress: COpaquePointer?, cbLocalAddress: UInt, dwExtraPortsAllowed: UInt, ppRegistrationResponseMsg: COpaquePointer?, pCallback: COpaquePointer?, pvContext: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6a9fd8eeu, 0xb651u, 0x4bf0u, 0xb8497d4ece79a2b1uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x6a9fd8eeu, 0xb651u, 0x4bf0u, 0xb8497d4ece79a2b1uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: UInt, a4: UInt, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IWMProximityDetectionImpl).StartDetection(a0, a1, a2, a3, a4, a5, a6, a7) } },
            ))
        }
    }
}

private fun abiIWMReader_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIWMReader_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWMReader_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMReader_6(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIWMReader_7(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIWMReader_8(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIWMReader_9(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2))

private fun abiIWMReader_10(self: COpaquePointer?, a0: ULong, a1: ULong, a2: Float, a3: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long, Float, Long) -> Int>>()!!(address(self), a0.toLong(), a1.toLong(), a2, address(a3))

private fun abiIWMReader_11(self: COpaquePointer?): Int = method(self, 11).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWMReader_12(self: COpaquePointer?): Int = method(self, 12).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWMReader_13(self: COpaquePointer?): Int = method(self, 13).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IWMReader(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Open(pwszURL: CPointer<*>?, pCallback: CPointer<*>?, pvContext: CPointer<*>?): Int = checkHresult(abiIWMReader_3(ptr, pwszURL, pCallback, pvContext))
    fun Open(pwszURL: CValuesRef<*>?, pCallback: CValuesRef<*>?, pvContext: CValuesRef<*>?): Int = memScoped { Open(pwszURL?.getPointer(this), pCallback?.getPointer(this), pvContext?.getPointer(this)) }
    fun Close(): Int = checkHresult(abiIWMReader_4(ptr))
    fun GetOutputCount(pcOutputs: CPointer<*>?): Int = checkHresult(abiIWMReader_5(ptr, pcOutputs))
    fun GetOutputCount(pcOutputs: CValuesRef<*>?): Int = memScoped { GetOutputCount(pcOutputs?.getPointer(this)) }
    fun GetOutputProps(dwOutputNum: UInt, ppOutput: CPointer<*>?): Int = checkHresult(abiIWMReader_6(ptr, dwOutputNum, ppOutput))
    fun GetOutputProps(dwOutputNum: UInt, ppOutput: CValuesRef<*>?): Int = memScoped { GetOutputProps(dwOutputNum, ppOutput?.getPointer(this)) }
    fun SetOutputProps(dwOutputNum: UInt, pOutput: CPointer<*>?): Int = checkHresult(abiIWMReader_7(ptr, dwOutputNum, pOutput))
    fun SetOutputProps(dwOutputNum: UInt, pOutput: CValuesRef<*>?): Int = memScoped { SetOutputProps(dwOutputNum, pOutput?.getPointer(this)) }
    fun GetOutputFormatCount(dwOutputNumber: UInt, pcFormats: CPointer<*>?): Int = checkHresult(abiIWMReader_8(ptr, dwOutputNumber, pcFormats))
    fun GetOutputFormatCount(dwOutputNumber: UInt, pcFormats: CValuesRef<*>?): Int = memScoped { GetOutputFormatCount(dwOutputNumber, pcFormats?.getPointer(this)) }
    fun GetOutputFormat(dwOutputNumber: UInt, dwFormatNumber: UInt, ppProps: CPointer<*>?): Int = checkHresult(abiIWMReader_9(ptr, dwOutputNumber, dwFormatNumber, ppProps))
    fun GetOutputFormat(dwOutputNumber: UInt, dwFormatNumber: UInt, ppProps: CValuesRef<*>?): Int = memScoped { GetOutputFormat(dwOutputNumber, dwFormatNumber, ppProps?.getPointer(this)) }
    fun Start(cnsStart: ULong, cnsDuration: ULong, fRate: Float, pvContext: CPointer<*>?): Int = checkHresult(abiIWMReader_10(ptr, cnsStart, cnsDuration, fRate, pvContext))
    fun Start(cnsStart: ULong, cnsDuration: ULong, fRate: Float, pvContext: CValuesRef<*>?): Int = memScoped { Start(cnsStart, cnsDuration, fRate, pvContext?.getPointer(this)) }
    fun Stop(): Int = checkHresult(abiIWMReader_11(ptr))
    fun Pause(): Int = checkHresult(abiIWMReader_12(ptr))
    fun Resume(): Int = checkHresult(abiIWMReader_13(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x96406bd6u, 0x2b2bu, 0x11d3u, 0xb36b00c04f6108ffuL)
    }
}

interface IWMReaderImpl {
    fun Open(pwszURL: COpaquePointer?, pCallback: COpaquePointer?, pvContext: COpaquePointer?): Int
    fun Close(): Int
    fun GetOutputCount(pcOutputs: COpaquePointer?): Int
    fun GetOutputProps(dwOutputNum: UInt, ppOutput: COpaquePointer?): Int
    fun SetOutputProps(dwOutputNum: UInt, pOutput: COpaquePointer?): Int
    fun GetOutputFormatCount(dwOutputNumber: UInt, pcFormats: COpaquePointer?): Int
    fun GetOutputFormat(dwOutputNumber: UInt, dwFormatNumber: UInt, ppProps: COpaquePointer?): Int
    fun Start(cnsStart: ULong, cnsDuration: ULong, fRate: Float, pvContext: COpaquePointer?): Int
    fun Stop(): Int
    fun Pause(): Int
    fun Resume(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x96406bd6u, 0x2b2bu, 0x11d3u, 0xb36b00c04f6108ffuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x96406bd6u, 0x2b2bu, 0x11d3u, 0xb36b00c04f6108ffuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWMReaderImpl).Open(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMReaderImpl).Close() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMReaderImpl).GetOutputCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IWMReaderImpl).GetOutputProps(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IWMReaderImpl).SetOutputProps(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IWMReaderImpl).GetOutputFormatCount(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IWMReaderImpl).GetOutputFormat(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: Float, a3: COpaquePointer? -> implemented(self) { (it as IWMReaderImpl).Start(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMReaderImpl).Stop() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMReaderImpl).Pause() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMReaderImpl).Resume() } },
            ))
        }
    }
}

private fun abiIWMReaderAccelerator_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIWMReaderAccelerator_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

open class IWMReaderAccelerator(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetCodecInterface(dwOutputNum: UInt, riid: CPointer<*>?, ppvCodecInterface: CPointer<*>?): Int = checkHresult(abiIWMReaderAccelerator_3(ptr, dwOutputNum, riid, ppvCodecInterface))
    fun GetCodecInterface(dwOutputNum: UInt, riid: CValuesRef<*>?, ppvCodecInterface: CValuesRef<*>?): Int = memScoped { GetCodecInterface(dwOutputNum, riid?.getPointer(this), ppvCodecInterface?.getPointer(this)) }
    fun Notify(dwOutputNum: UInt, pSubtype: CPointer<*>?): Int = checkHresult(abiIWMReaderAccelerator_4(ptr, dwOutputNum, pSubtype))
    fun Notify(dwOutputNum: UInt, pSubtype: CValuesRef<*>?): Int = memScoped { Notify(dwOutputNum, pSubtype?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbddc4d08u, 0x944du, 0x4d52u, 0xa61246c3fda07dd4uL)
    }
}

interface IWMReaderAcceleratorImpl {
    fun GetCodecInterface(dwOutputNum: UInt, riid: COpaquePointer?, ppvCodecInterface: COpaquePointer?): Int
    fun Notify(dwOutputNum: UInt, pSubtype: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbddc4d08u, 0x944du, 0x4d52u, 0xa61246c3fda07dd4uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xbddc4d08u, 0x944du, 0x4d52u, 0xa61246c3fda07dd4uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWMReaderAcceleratorImpl).GetCodecInterface(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IWMReaderAcceleratorImpl).Notify(a0, a1) } },
            ))
        }
    }
}

private fun abiIWMReaderAdvanced_3(self: COpaquePointer?, a0: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIWMReaderAdvanced_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMReaderAdvanced_5(self: COpaquePointer?, a0: ULong): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0.toLong())

private fun abiIWMReaderAdvanced_6(self: COpaquePointer?, a0: Int): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIWMReaderAdvanced_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMReaderAdvanced_8(self: COpaquePointer?, a0: UShort, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIWMReaderAdvanced_9(self: COpaquePointer?, a0: UShort, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIWMReaderAdvanced_10(self: COpaquePointer?, a0: Int): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIWMReaderAdvanced_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMReaderAdvanced_12(self: COpaquePointer?, a0: UShort, a1: Int): Int = method(self, 12).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1)

private fun abiIWMReaderAdvanced_13(self: COpaquePointer?, a0: UShort, a1: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIWMReaderAdvanced_14(self: COpaquePointer?, a0: UInt, a1: Int): Int = method(self, 14).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1)

private fun abiIWMReaderAdvanced_15(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIWMReaderAdvanced_16(self: COpaquePointer?, a0: UShort, a1: Int): Int = method(self, 16).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1)

private fun abiIWMReaderAdvanced_17(self: COpaquePointer?, a0: UShort, a1: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIWMReaderAdvanced_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMReaderAdvanced_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMReaderAdvanced_20(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIWMReaderAdvanced_21(self: COpaquePointer?, a0: UShort, a1: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIWMReaderAdvanced_22(self: COpaquePointer?, a0: ULong): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0.toLong())

open class IWMReaderAdvanced(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetUserProvidedClock(fUserClock: Int): Int = checkHresult(abiIWMReaderAdvanced_3(ptr, fUserClock))
    fun GetUserProvidedClock(pfUserClock: CPointer<*>?): Int = checkHresult(abiIWMReaderAdvanced_4(ptr, pfUserClock))
    fun GetUserProvidedClock(pfUserClock: CValuesRef<*>?): Int = memScoped { GetUserProvidedClock(pfUserClock?.getPointer(this)) }
    fun DeliverTime(cnsTime: ULong): Int = checkHresult(abiIWMReaderAdvanced_5(ptr, cnsTime))
    fun SetManualStreamSelection(fSelection: Int): Int = checkHresult(abiIWMReaderAdvanced_6(ptr, fSelection))
    fun GetManualStreamSelection(pfSelection: CPointer<*>?): Int = checkHresult(abiIWMReaderAdvanced_7(ptr, pfSelection))
    fun GetManualStreamSelection(pfSelection: CValuesRef<*>?): Int = memScoped { GetManualStreamSelection(pfSelection?.getPointer(this)) }
    fun SetStreamsSelected(cStreamCount: UShort, pwStreamNumbers: CPointer<*>?, pSelections: CPointer<*>?): Int = checkHresult(abiIWMReaderAdvanced_8(ptr, cStreamCount, pwStreamNumbers, pSelections))
    fun SetStreamsSelected(cStreamCount: UShort, pwStreamNumbers: CValuesRef<*>?, pSelections: CValuesRef<*>?): Int = memScoped { SetStreamsSelected(cStreamCount, pwStreamNumbers?.getPointer(this), pSelections?.getPointer(this)) }
    fun GetStreamSelected(wStreamNum: UShort, pSelection: CPointer<*>?): Int = checkHresult(abiIWMReaderAdvanced_9(ptr, wStreamNum, pSelection))
    fun GetStreamSelected(wStreamNum: UShort, pSelection: CValuesRef<*>?): Int = memScoped { GetStreamSelected(wStreamNum, pSelection?.getPointer(this)) }
    fun SetReceiveSelectionCallbacks(fGetCallbacks: Int): Int = checkHresult(abiIWMReaderAdvanced_10(ptr, fGetCallbacks))
    fun GetReceiveSelectionCallbacks(pfGetCallbacks: CPointer<*>?): Int = checkHresult(abiIWMReaderAdvanced_11(ptr, pfGetCallbacks))
    fun GetReceiveSelectionCallbacks(pfGetCallbacks: CValuesRef<*>?): Int = memScoped { GetReceiveSelectionCallbacks(pfGetCallbacks?.getPointer(this)) }
    fun SetReceiveStreamSamples(wStreamNum: UShort, fReceiveStreamSamples: Int): Int = checkHresult(abiIWMReaderAdvanced_12(ptr, wStreamNum, fReceiveStreamSamples))
    fun GetReceiveStreamSamples(wStreamNum: UShort, pfReceiveStreamSamples: CPointer<*>?): Int = checkHresult(abiIWMReaderAdvanced_13(ptr, wStreamNum, pfReceiveStreamSamples))
    fun GetReceiveStreamSamples(wStreamNum: UShort, pfReceiveStreamSamples: CValuesRef<*>?): Int = memScoped { GetReceiveStreamSamples(wStreamNum, pfReceiveStreamSamples?.getPointer(this)) }
    fun SetAllocateForOutput(dwOutputNum: UInt, fAllocate: Int): Int = checkHresult(abiIWMReaderAdvanced_14(ptr, dwOutputNum, fAllocate))
    fun GetAllocateForOutput(dwOutputNum: UInt, pfAllocate: CPointer<*>?): Int = checkHresult(abiIWMReaderAdvanced_15(ptr, dwOutputNum, pfAllocate))
    fun GetAllocateForOutput(dwOutputNum: UInt, pfAllocate: CValuesRef<*>?): Int = memScoped { GetAllocateForOutput(dwOutputNum, pfAllocate?.getPointer(this)) }
    fun SetAllocateForStream(wStreamNum: UShort, fAllocate: Int): Int = checkHresult(abiIWMReaderAdvanced_16(ptr, wStreamNum, fAllocate))
    fun GetAllocateForStream(dwSreamNum: UShort, pfAllocate: CPointer<*>?): Int = checkHresult(abiIWMReaderAdvanced_17(ptr, dwSreamNum, pfAllocate))
    fun GetAllocateForStream(dwSreamNum: UShort, pfAllocate: CValuesRef<*>?): Int = memScoped { GetAllocateForStream(dwSreamNum, pfAllocate?.getPointer(this)) }
    fun GetStatistics(pStatistics: CPointer<*>?): Int = checkHresult(abiIWMReaderAdvanced_18(ptr, pStatistics))
    fun GetStatistics(pStatistics: CValuesRef<*>?): Int = memScoped { GetStatistics(pStatistics?.getPointer(this)) }
    fun SetClientInfo(pClientInfo: CPointer<*>?): Int = checkHresult(abiIWMReaderAdvanced_19(ptr, pClientInfo))
    fun SetClientInfo(pClientInfo: CValuesRef<*>?): Int = memScoped { SetClientInfo(pClientInfo?.getPointer(this)) }
    fun GetMaxOutputSampleSize(dwOutput: UInt, pcbMax: CPointer<*>?): Int = checkHresult(abiIWMReaderAdvanced_20(ptr, dwOutput, pcbMax))
    fun GetMaxOutputSampleSize(dwOutput: UInt, pcbMax: CValuesRef<*>?): Int = memScoped { GetMaxOutputSampleSize(dwOutput, pcbMax?.getPointer(this)) }
    fun GetMaxStreamSampleSize(wStream: UShort, pcbMax: CPointer<*>?): Int = checkHresult(abiIWMReaderAdvanced_21(ptr, wStream, pcbMax))
    fun GetMaxStreamSampleSize(wStream: UShort, pcbMax: CValuesRef<*>?): Int = memScoped { GetMaxStreamSampleSize(wStream, pcbMax?.getPointer(this)) }
    fun NotifyLateDelivery(cnsLateness: ULong): Int = checkHresult(abiIWMReaderAdvanced_22(ptr, cnsLateness))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x96406beau, 0x2b2bu, 0x11d3u, 0xb36b00c04f6108ffuL)
    }
}

interface IWMReaderAdvancedImpl {
    fun SetUserProvidedClock(fUserClock: Int): Int
    fun GetUserProvidedClock(pfUserClock: COpaquePointer?): Int
    fun DeliverTime(cnsTime: ULong): Int
    fun SetManualStreamSelection(fSelection: Int): Int
    fun GetManualStreamSelection(pfSelection: COpaquePointer?): Int
    fun SetStreamsSelected(cStreamCount: UShort, pwStreamNumbers: COpaquePointer?, pSelections: COpaquePointer?): Int
    fun GetStreamSelected(wStreamNum: UShort, pSelection: COpaquePointer?): Int
    fun SetReceiveSelectionCallbacks(fGetCallbacks: Int): Int
    fun GetReceiveSelectionCallbacks(pfGetCallbacks: COpaquePointer?): Int
    fun SetReceiveStreamSamples(wStreamNum: UShort, fReceiveStreamSamples: Int): Int
    fun GetReceiveStreamSamples(wStreamNum: UShort, pfReceiveStreamSamples: COpaquePointer?): Int
    fun SetAllocateForOutput(dwOutputNum: UInt, fAllocate: Int): Int
    fun GetAllocateForOutput(dwOutputNum: UInt, pfAllocate: COpaquePointer?): Int
    fun SetAllocateForStream(wStreamNum: UShort, fAllocate: Int): Int
    fun GetAllocateForStream(dwSreamNum: UShort, pfAllocate: COpaquePointer?): Int
    fun GetStatistics(pStatistics: COpaquePointer?): Int
    fun SetClientInfo(pClientInfo: COpaquePointer?): Int
    fun GetMaxOutputSampleSize(dwOutput: UInt, pcbMax: COpaquePointer?): Int
    fun GetMaxStreamSampleSize(wStream: UShort, pcbMax: COpaquePointer?): Int
    fun NotifyLateDelivery(cnsLateness: ULong): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x96406beau, 0x2b2bu, 0x11d3u, 0xb36b00c04f6108ffuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x96406beau, 0x2b2bu, 0x11d3u, 0xb36b00c04f6108ffuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IWMReaderAdvancedImpl).SetUserProvidedClock(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvancedImpl).GetUserProvidedClock(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as IWMReaderAdvancedImpl).DeliverTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IWMReaderAdvancedImpl).SetManualStreamSelection(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvancedImpl).GetManualStreamSelection(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvancedImpl).SetStreamsSelected(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvancedImpl).GetStreamSelected(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IWMReaderAdvancedImpl).SetReceiveSelectionCallbacks(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvancedImpl).GetReceiveSelectionCallbacks(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: Int -> implemented(self) { (it as IWMReaderAdvancedImpl).SetReceiveStreamSamples(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvancedImpl).GetReceiveStreamSamples(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: Int -> implemented(self) { (it as IWMReaderAdvancedImpl).SetAllocateForOutput(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvancedImpl).GetAllocateForOutput(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: Int -> implemented(self) { (it as IWMReaderAdvancedImpl).SetAllocateForStream(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvancedImpl).GetAllocateForStream(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvancedImpl).GetStatistics(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvancedImpl).SetClientInfo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvancedImpl).GetMaxOutputSampleSize(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvancedImpl).GetMaxStreamSampleSize(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as IWMReaderAdvancedImpl).NotifyLateDelivery(a0) } },
            ))
        }
    }
}

private fun abiIWMReaderAdvanced2_23(self: COpaquePointer?, a0: Int): Int = method(self, 23).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIWMReaderAdvanced2_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMReaderAdvanced2_25(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWMReaderAdvanced2_26(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIWMReaderAdvanced2_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMReaderAdvanced2_28(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMReaderAdvanced2_29(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWMReaderAdvanced2_30(self: COpaquePointer?, a0: UShort, a1: ULong, a2: Float, a3: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Int, Long, Float, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toLong(), a2, address(a3))

private fun abiIWMReaderAdvanced2_31(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), address(a3), address(a4))

private fun abiIWMReaderAdvanced2_32(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: Int, a3: CPointer<*>?, a4: UShort): Int = method(self, 32).toCPointer<CFunction<(Long, Int, Long, Int, Long, Int) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2, address(a3), a4.toInt())

private fun abiIWMReaderAdvanced2_33(self: COpaquePointer?, a0: ULong, a1: ULong, a2: Float): Int = method(self, 33).toCPointer<CFunction<(Long, Long, Long, Float) -> Int>>()!!(address(self), a0.toLong(), a1.toLong(), a2)

private fun abiIWMReaderAdvanced2_34(self: COpaquePointer?, a0: Int): Int = method(self, 34).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIWMReaderAdvanced2_35(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 35).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMReaderAdvanced2_36(self: COpaquePointer?): Int = method(self, 36).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWMReaderAdvanced2_37(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 37).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

open class IWMReaderAdvanced2(ptr: COpaquePointer) : IWMReaderAdvanced(ptr) {
    fun SetPlayMode(Mode: Int): Int = checkHresult(abiIWMReaderAdvanced2_23(ptr, Mode))
    fun GetPlayMode(pMode: CPointer<*>?): Int = checkHresult(abiIWMReaderAdvanced2_24(ptr, pMode))
    fun GetPlayMode(pMode: CValuesRef<*>?): Int = memScoped { GetPlayMode(pMode?.getPointer(this)) }
    fun GetBufferProgress(pdwPercent: CPointer<*>?, pcnsBuffering: CPointer<*>?): Int = checkHresult(abiIWMReaderAdvanced2_25(ptr, pdwPercent, pcnsBuffering))
    fun GetBufferProgress(pdwPercent: CValuesRef<*>?, pcnsBuffering: CValuesRef<*>?): Int = memScoped { GetBufferProgress(pdwPercent?.getPointer(this), pcnsBuffering?.getPointer(this)) }
    fun GetDownloadProgress(pdwPercent: CPointer<*>?, pqwBytesDownloaded: CPointer<*>?, pcnsDownload: CPointer<*>?): Int = checkHresult(abiIWMReaderAdvanced2_26(ptr, pdwPercent, pqwBytesDownloaded, pcnsDownload))
    fun GetDownloadProgress(pdwPercent: CValuesRef<*>?, pqwBytesDownloaded: CValuesRef<*>?, pcnsDownload: CValuesRef<*>?): Int = memScoped { GetDownloadProgress(pdwPercent?.getPointer(this), pqwBytesDownloaded?.getPointer(this), pcnsDownload?.getPointer(this)) }
    fun GetSaveAsProgress(pdwPercent: CPointer<*>?): Int = checkHresult(abiIWMReaderAdvanced2_27(ptr, pdwPercent))
    fun GetSaveAsProgress(pdwPercent: CValuesRef<*>?): Int = memScoped { GetSaveAsProgress(pdwPercent?.getPointer(this)) }
    fun SaveFileAs(pwszFilename: CPointer<*>?): Int = checkHresult(abiIWMReaderAdvanced2_28(ptr, pwszFilename))
    fun SaveFileAs(pwszFilename: CValuesRef<*>?): Int = memScoped { SaveFileAs(pwszFilename?.getPointer(this)) }
    fun GetProtocolName(pwszProtocol: CPointer<*>?, pcchProtocol: CPointer<*>?): Int = checkHresult(abiIWMReaderAdvanced2_29(ptr, pwszProtocol, pcchProtocol))
    fun GetProtocolName(pwszProtocol: CValuesRef<*>?, pcchProtocol: CValuesRef<*>?): Int = memScoped { GetProtocolName(pwszProtocol?.getPointer(this), pcchProtocol?.getPointer(this)) }
    fun StartAtMarker(wMarkerIndex: UShort, cnsDuration: ULong, fRate: Float, pvContext: CPointer<*>?): Int = checkHresult(abiIWMReaderAdvanced2_30(ptr, wMarkerIndex, cnsDuration, fRate, pvContext))
    fun StartAtMarker(wMarkerIndex: UShort, cnsDuration: ULong, fRate: Float, pvContext: CValuesRef<*>?): Int = memScoped { StartAtMarker(wMarkerIndex, cnsDuration, fRate, pvContext?.getPointer(this)) }
    fun GetOutputSetting(dwOutputNum: UInt, pszName: CPointer<*>?, pType: CPointer<*>?, pValue: CPointer<*>?, pcbLength: CPointer<*>?): Int = checkHresult(abiIWMReaderAdvanced2_31(ptr, dwOutputNum, pszName, pType, pValue, pcbLength))
    fun GetOutputSetting(dwOutputNum: UInt, pszName: CValuesRef<*>?, pType: CValuesRef<*>?, pValue: CValuesRef<*>?, pcbLength: CValuesRef<*>?): Int = memScoped { GetOutputSetting(dwOutputNum, pszName?.getPointer(this), pType?.getPointer(this), pValue?.getPointer(this), pcbLength?.getPointer(this)) }
    fun SetOutputSetting(dwOutputNum: UInt, pszName: CPointer<*>?, Type: Int, pValue: CPointer<*>?, cbLength: UShort): Int = checkHresult(abiIWMReaderAdvanced2_32(ptr, dwOutputNum, pszName, Type, pValue, cbLength))
    fun SetOutputSetting(dwOutputNum: UInt, pszName: CValuesRef<*>?, Type: Int, pValue: CValuesRef<*>?, cbLength: UShort): Int = memScoped { SetOutputSetting(dwOutputNum, pszName?.getPointer(this), Type, pValue?.getPointer(this), cbLength) }
    fun Preroll(cnsStart: ULong, cnsDuration: ULong, fRate: Float): Int = checkHresult(abiIWMReaderAdvanced2_33(ptr, cnsStart, cnsDuration, fRate))
    fun SetLogClientID(fLogClientID: Int): Int = checkHresult(abiIWMReaderAdvanced2_34(ptr, fLogClientID))
    fun GetLogClientID(pfLogClientID: CPointer<*>?): Int = checkHresult(abiIWMReaderAdvanced2_35(ptr, pfLogClientID))
    fun GetLogClientID(pfLogClientID: CValuesRef<*>?): Int = memScoped { GetLogClientID(pfLogClientID?.getPointer(this)) }
    fun StopBuffering(): Int = checkHresult(abiIWMReaderAdvanced2_36(ptr))
    fun OpenStream(pStream: CPointer<*>?, pCallback: CPointer<*>?, pvContext: CPointer<*>?): Int = checkHresult(abiIWMReaderAdvanced2_37(ptr, pStream, pCallback, pvContext))
    fun OpenStream(pStream: CValuesRef<*>?, pCallback: CValuesRef<*>?, pvContext: CValuesRef<*>?): Int = memScoped { OpenStream(pStream?.getPointer(this), pCallback?.getPointer(this), pvContext?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xae14a945u, 0xb90cu, 0x4d0du, 0x912780d665f7d73euL)
    }
}

interface IWMReaderAdvanced2Impl : IWMReaderAdvancedImpl {
    fun SetPlayMode(Mode: Int): Int
    fun GetPlayMode(pMode: COpaquePointer?): Int
    fun GetBufferProgress(pdwPercent: COpaquePointer?, pcnsBuffering: COpaquePointer?): Int
    fun GetDownloadProgress(pdwPercent: COpaquePointer?, pqwBytesDownloaded: COpaquePointer?, pcnsDownload: COpaquePointer?): Int
    fun GetSaveAsProgress(pdwPercent: COpaquePointer?): Int
    fun SaveFileAs(pwszFilename: COpaquePointer?): Int
    fun GetProtocolName(pwszProtocol: COpaquePointer?, pcchProtocol: COpaquePointer?): Int
    fun StartAtMarker(wMarkerIndex: UShort, cnsDuration: ULong, fRate: Float, pvContext: COpaquePointer?): Int
    fun GetOutputSetting(dwOutputNum: UInt, pszName: COpaquePointer?, pType: COpaquePointer?, pValue: COpaquePointer?, pcbLength: COpaquePointer?): Int
    fun SetOutputSetting(dwOutputNum: UInt, pszName: COpaquePointer?, Type: Int, pValue: COpaquePointer?, cbLength: UShort): Int
    fun Preroll(cnsStart: ULong, cnsDuration: ULong, fRate: Float): Int
    fun SetLogClientID(fLogClientID: Int): Int
    fun GetLogClientID(pfLogClientID: COpaquePointer?): Int
    fun StopBuffering(): Int
    fun OpenStream(pStream: COpaquePointer?, pCallback: COpaquePointer?, pvContext: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xae14a945u, 0xb90cu, 0x4d0du, 0x912780d665f7d73euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xae14a945u, 0xb90cu, 0x4d0du, 0x912780d665f7d73euL), guidOf(0x96406beau, 0x2b2bu, 0x11d3u, 0xb36b00c04f6108ffuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IWMReaderAdvanced2Impl).SetUserProvidedClock(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvanced2Impl).GetUserProvidedClock(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as IWMReaderAdvanced2Impl).DeliverTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IWMReaderAdvanced2Impl).SetManualStreamSelection(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvanced2Impl).GetManualStreamSelection(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvanced2Impl).SetStreamsSelected(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvanced2Impl).GetStreamSelected(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IWMReaderAdvanced2Impl).SetReceiveSelectionCallbacks(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvanced2Impl).GetReceiveSelectionCallbacks(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: Int -> implemented(self) { (it as IWMReaderAdvanced2Impl).SetReceiveStreamSamples(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvanced2Impl).GetReceiveStreamSamples(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: Int -> implemented(self) { (it as IWMReaderAdvanced2Impl).SetAllocateForOutput(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvanced2Impl).GetAllocateForOutput(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: Int -> implemented(self) { (it as IWMReaderAdvanced2Impl).SetAllocateForStream(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvanced2Impl).GetAllocateForStream(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvanced2Impl).GetStatistics(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvanced2Impl).SetClientInfo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvanced2Impl).GetMaxOutputSampleSize(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvanced2Impl).GetMaxStreamSampleSize(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as IWMReaderAdvanced2Impl).NotifyLateDelivery(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IWMReaderAdvanced2Impl).SetPlayMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvanced2Impl).GetPlayMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvanced2Impl).GetBufferProgress(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvanced2Impl).GetDownloadProgress(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvanced2Impl).GetSaveAsProgress(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvanced2Impl).SaveFileAs(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvanced2Impl).GetProtocolName(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: ULong, a2: Float, a3: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvanced2Impl).StartAtMarker(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvanced2Impl).GetOutputSetting(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: Int, a3: COpaquePointer?, a4: UShort -> implemented(self) { (it as IWMReaderAdvanced2Impl).SetOutputSetting(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: Float -> implemented(self) { (it as IWMReaderAdvanced2Impl).Preroll(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IWMReaderAdvanced2Impl).SetLogClientID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvanced2Impl).GetLogClientID(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvanced2Impl).StopBuffering() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvanced2Impl).OpenStream(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIWMReaderAdvanced3_38(self: COpaquePointer?): Int = method(self, 38).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWMReaderAdvanced3_39(self: COpaquePointer?, a0: UShort, a1: CPointer<*>?, a2: CPointer<*>?, a3: Int, a4: Float, a5: CPointer<*>?): Int = method(self, 39).toCPointer<CFunction<(Long, Int, Long, Long, Int, Float, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), a3, a4, address(a5))

open class IWMReaderAdvanced3(ptr: COpaquePointer) : IWMReaderAdvanced2(ptr) {
    fun StopNetStreaming(): Int = checkHresult(abiIWMReaderAdvanced3_38(ptr))
    fun StartAtPosition(wStreamNum: UShort, pvOffsetStart: CPointer<*>?, pvDuration: CPointer<*>?, dwOffsetFormat: Int, fRate: Float, pvContext: CPointer<*>?): Int = checkHresult(abiIWMReaderAdvanced3_39(ptr, wStreamNum, pvOffsetStart, pvDuration, dwOffsetFormat, fRate, pvContext))
    fun StartAtPosition(wStreamNum: UShort, pvOffsetStart: CValuesRef<*>?, pvDuration: CValuesRef<*>?, dwOffsetFormat: Int, fRate: Float, pvContext: CValuesRef<*>?): Int = memScoped { StartAtPosition(wStreamNum, pvOffsetStart?.getPointer(this), pvDuration?.getPointer(this), dwOffsetFormat, fRate, pvContext?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5dc0674bu, 0xf04bu, 0x4a4eu, 0x9f2ab1afde2c8100uL)
    }
}

interface IWMReaderAdvanced3Impl : IWMReaderAdvanced2Impl {
    fun StopNetStreaming(): Int
    fun StartAtPosition(wStreamNum: UShort, pvOffsetStart: COpaquePointer?, pvDuration: COpaquePointer?, dwOffsetFormat: Int, fRate: Float, pvContext: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5dc0674bu, 0xf04bu, 0x4a4eu, 0x9f2ab1afde2c8100uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x5dc0674bu, 0xf04bu, 0x4a4eu, 0x9f2ab1afde2c8100uL), guidOf(0xae14a945u, 0xb90cu, 0x4d0du, 0x912780d665f7d73euL), guidOf(0x96406beau, 0x2b2bu, 0x11d3u, 0xb36b00c04f6108ffuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IWMReaderAdvanced3Impl).SetUserProvidedClock(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvanced3Impl).GetUserProvidedClock(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as IWMReaderAdvanced3Impl).DeliverTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IWMReaderAdvanced3Impl).SetManualStreamSelection(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvanced3Impl).GetManualStreamSelection(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvanced3Impl).SetStreamsSelected(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvanced3Impl).GetStreamSelected(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IWMReaderAdvanced3Impl).SetReceiveSelectionCallbacks(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvanced3Impl).GetReceiveSelectionCallbacks(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: Int -> implemented(self) { (it as IWMReaderAdvanced3Impl).SetReceiveStreamSamples(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvanced3Impl).GetReceiveStreamSamples(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: Int -> implemented(self) { (it as IWMReaderAdvanced3Impl).SetAllocateForOutput(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvanced3Impl).GetAllocateForOutput(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: Int -> implemented(self) { (it as IWMReaderAdvanced3Impl).SetAllocateForStream(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvanced3Impl).GetAllocateForStream(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvanced3Impl).GetStatistics(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvanced3Impl).SetClientInfo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvanced3Impl).GetMaxOutputSampleSize(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvanced3Impl).GetMaxStreamSampleSize(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as IWMReaderAdvanced3Impl).NotifyLateDelivery(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IWMReaderAdvanced3Impl).SetPlayMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvanced3Impl).GetPlayMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvanced3Impl).GetBufferProgress(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvanced3Impl).GetDownloadProgress(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvanced3Impl).GetSaveAsProgress(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvanced3Impl).SaveFileAs(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvanced3Impl).GetProtocolName(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: ULong, a2: Float, a3: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvanced3Impl).StartAtMarker(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvanced3Impl).GetOutputSetting(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: Int, a3: COpaquePointer?, a4: UShort -> implemented(self) { (it as IWMReaderAdvanced3Impl).SetOutputSetting(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: Float -> implemented(self) { (it as IWMReaderAdvanced3Impl).Preroll(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IWMReaderAdvanced3Impl).SetLogClientID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvanced3Impl).GetLogClientID(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvanced3Impl).StopBuffering() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvanced3Impl).OpenStream(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvanced3Impl).StopNetStreaming() } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: COpaquePointer?, a2: COpaquePointer?, a3: Int, a4: Float, a5: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvanced3Impl).StartAtPosition(a0, a1, a2, a3, a4, a5) } },
            ))
        }
    }
}

private fun abiIWMReaderAdvanced4_40(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 40).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIWMReaderAdvanced4_41(self: COpaquePointer?, a0: UInt, a1: UShort, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 41).toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2), address(a3))

private fun abiIWMReaderAdvanced4_42(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 42).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMReaderAdvanced4_43(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 43).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMReaderAdvanced4_44(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 44).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIWMReaderAdvanced4_45(self: COpaquePointer?): Int = method(self, 45).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWMReaderAdvanced4_46(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 46).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMReaderAdvanced4_47(self: COpaquePointer?): Int = method(self, 47).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWMReaderAdvanced4_48(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 48).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IWMReaderAdvanced4(ptr: COpaquePointer) : IWMReaderAdvanced3(ptr) {
    fun GetLanguageCount(dwOutputNum: UInt, pwLanguageCount: CPointer<*>?): Int = checkHresult(abiIWMReaderAdvanced4_40(ptr, dwOutputNum, pwLanguageCount))
    fun GetLanguageCount(dwOutputNum: UInt, pwLanguageCount: CValuesRef<*>?): Int = memScoped { GetLanguageCount(dwOutputNum, pwLanguageCount?.getPointer(this)) }
    fun GetLanguage(dwOutputNum: UInt, wLanguage: UShort, pwszLanguageString: CPointer<*>?, pcchLanguageStringLength: CPointer<*>?): Int = checkHresult(abiIWMReaderAdvanced4_41(ptr, dwOutputNum, wLanguage, pwszLanguageString, pcchLanguageStringLength))
    fun GetLanguage(dwOutputNum: UInt, wLanguage: UShort, pwszLanguageString: CValuesRef<*>?, pcchLanguageStringLength: CValuesRef<*>?): Int = memScoped { GetLanguage(dwOutputNum, wLanguage, pwszLanguageString?.getPointer(this), pcchLanguageStringLength?.getPointer(this)) }
    fun GetMaxSpeedFactor(pdblFactor: CPointer<*>?): Int = checkHresult(abiIWMReaderAdvanced4_42(ptr, pdblFactor))
    fun GetMaxSpeedFactor(pdblFactor: CValuesRef<*>?): Int = memScoped { GetMaxSpeedFactor(pdblFactor?.getPointer(this)) }
    fun IsUsingFastCache(pfUsingFastCache: CPointer<*>?): Int = checkHresult(abiIWMReaderAdvanced4_43(ptr, pfUsingFastCache))
    fun IsUsingFastCache(pfUsingFastCache: CValuesRef<*>?): Int = memScoped { IsUsingFastCache(pfUsingFastCache?.getPointer(this)) }
    fun AddLogParam(wszNameSpace: CPointer<*>?, wszName: CPointer<*>?, wszValue: CPointer<*>?): Int = checkHresult(abiIWMReaderAdvanced4_44(ptr, wszNameSpace, wszName, wszValue))
    fun AddLogParam(wszNameSpace: CValuesRef<*>?, wszName: CValuesRef<*>?, wszValue: CValuesRef<*>?): Int = memScoped { AddLogParam(wszNameSpace?.getPointer(this), wszName?.getPointer(this), wszValue?.getPointer(this)) }
    fun SendLogParams(): Int = checkHresult(abiIWMReaderAdvanced4_45(ptr))
    fun CanSaveFileAs(pfCanSave: CPointer<*>?): Int = checkHresult(abiIWMReaderAdvanced4_46(ptr, pfCanSave))
    fun CanSaveFileAs(pfCanSave: CValuesRef<*>?): Int = memScoped { CanSaveFileAs(pfCanSave?.getPointer(this)) }
    fun CancelSaveFileAs(): Int = checkHresult(abiIWMReaderAdvanced4_47(ptr))
    fun GetURL(pwszURL: CPointer<*>?, pcchURL: CPointer<*>?): Int = checkHresult(abiIWMReaderAdvanced4_48(ptr, pwszURL, pcchURL))
    fun GetURL(pwszURL: CValuesRef<*>?, pcchURL: CValuesRef<*>?): Int = memScoped { GetURL(pwszURL?.getPointer(this), pcchURL?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x945a76a2u, 0x12aeu, 0x4d48u, 0xbd3ccd1d90399b85uL)
    }
}

interface IWMReaderAdvanced4Impl : IWMReaderAdvanced3Impl {
    fun GetLanguageCount(dwOutputNum: UInt, pwLanguageCount: COpaquePointer?): Int
    fun GetLanguage(dwOutputNum: UInt, wLanguage: UShort, pwszLanguageString: COpaquePointer?, pcchLanguageStringLength: COpaquePointer?): Int
    fun GetMaxSpeedFactor(pdblFactor: COpaquePointer?): Int
    fun IsUsingFastCache(pfUsingFastCache: COpaquePointer?): Int
    fun AddLogParam(wszNameSpace: COpaquePointer?, wszName: COpaquePointer?, wszValue: COpaquePointer?): Int
    fun SendLogParams(): Int
    fun CanSaveFileAs(pfCanSave: COpaquePointer?): Int
    fun CancelSaveFileAs(): Int
    fun GetURL(pwszURL: COpaquePointer?, pcchURL: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x945a76a2u, 0x12aeu, 0x4d48u, 0xbd3ccd1d90399b85uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x945a76a2u, 0x12aeu, 0x4d48u, 0xbd3ccd1d90399b85uL), guidOf(0x5dc0674bu, 0xf04bu, 0x4a4eu, 0x9f2ab1afde2c8100uL), guidOf(0xae14a945u, 0xb90cu, 0x4d0du, 0x912780d665f7d73euL), guidOf(0x96406beau, 0x2b2bu, 0x11d3u, 0xb36b00c04f6108ffuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IWMReaderAdvanced4Impl).SetUserProvidedClock(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvanced4Impl).GetUserProvidedClock(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as IWMReaderAdvanced4Impl).DeliverTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IWMReaderAdvanced4Impl).SetManualStreamSelection(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvanced4Impl).GetManualStreamSelection(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvanced4Impl).SetStreamsSelected(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvanced4Impl).GetStreamSelected(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IWMReaderAdvanced4Impl).SetReceiveSelectionCallbacks(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvanced4Impl).GetReceiveSelectionCallbacks(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: Int -> implemented(self) { (it as IWMReaderAdvanced4Impl).SetReceiveStreamSamples(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvanced4Impl).GetReceiveStreamSamples(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: Int -> implemented(self) { (it as IWMReaderAdvanced4Impl).SetAllocateForOutput(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvanced4Impl).GetAllocateForOutput(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: Int -> implemented(self) { (it as IWMReaderAdvanced4Impl).SetAllocateForStream(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvanced4Impl).GetAllocateForStream(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvanced4Impl).GetStatistics(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvanced4Impl).SetClientInfo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvanced4Impl).GetMaxOutputSampleSize(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvanced4Impl).GetMaxStreamSampleSize(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as IWMReaderAdvanced4Impl).NotifyLateDelivery(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IWMReaderAdvanced4Impl).SetPlayMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvanced4Impl).GetPlayMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvanced4Impl).GetBufferProgress(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvanced4Impl).GetDownloadProgress(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvanced4Impl).GetSaveAsProgress(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvanced4Impl).SaveFileAs(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvanced4Impl).GetProtocolName(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: ULong, a2: Float, a3: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvanced4Impl).StartAtMarker(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvanced4Impl).GetOutputSetting(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: Int, a3: COpaquePointer?, a4: UShort -> implemented(self) { (it as IWMReaderAdvanced4Impl).SetOutputSetting(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: Float -> implemented(self) { (it as IWMReaderAdvanced4Impl).Preroll(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IWMReaderAdvanced4Impl).SetLogClientID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvanced4Impl).GetLogClientID(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvanced4Impl).StopBuffering() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvanced4Impl).OpenStream(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvanced4Impl).StopNetStreaming() } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: COpaquePointer?, a2: COpaquePointer?, a3: Int, a4: Float, a5: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvanced4Impl).StartAtPosition(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvanced4Impl).GetLanguageCount(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UShort, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvanced4Impl).GetLanguage(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvanced4Impl).GetMaxSpeedFactor(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvanced4Impl).IsUsingFastCache(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvanced4Impl).AddLogParam(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvanced4Impl).SendLogParams() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvanced4Impl).CanSaveFileAs(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvanced4Impl).CancelSaveFileAs() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvanced4Impl).GetURL(a0, a1) } },
            ))
        }
    }
}

private fun abiIWMReaderAdvanced5_49(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 49).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

open class IWMReaderAdvanced5(ptr: COpaquePointer) : IWMReaderAdvanced4(ptr) {
    fun SetPlayerHook(dwOutputNum: UInt, pHook: CPointer<*>?): Int = checkHresult(abiIWMReaderAdvanced5_49(ptr, dwOutputNum, pHook))
    fun SetPlayerHook(dwOutputNum: UInt, pHook: CValuesRef<*>?): Int = memScoped { SetPlayerHook(dwOutputNum, pHook?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x24c44db0u, 0x55d1u, 0x49aeu, 0xa5ccf13815e36363uL)
    }
}

interface IWMReaderAdvanced5Impl : IWMReaderAdvanced4Impl {
    fun SetPlayerHook(dwOutputNum: UInt, pHook: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x24c44db0u, 0x55d1u, 0x49aeu, 0xa5ccf13815e36363uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x24c44db0u, 0x55d1u, 0x49aeu, 0xa5ccf13815e36363uL), guidOf(0x945a76a2u, 0x12aeu, 0x4d48u, 0xbd3ccd1d90399b85uL), guidOf(0x5dc0674bu, 0xf04bu, 0x4a4eu, 0x9f2ab1afde2c8100uL), guidOf(0xae14a945u, 0xb90cu, 0x4d0du, 0x912780d665f7d73euL), guidOf(0x96406beau, 0x2b2bu, 0x11d3u, 0xb36b00c04f6108ffuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IWMReaderAdvanced5Impl).SetUserProvidedClock(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvanced5Impl).GetUserProvidedClock(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as IWMReaderAdvanced5Impl).DeliverTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IWMReaderAdvanced5Impl).SetManualStreamSelection(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvanced5Impl).GetManualStreamSelection(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvanced5Impl).SetStreamsSelected(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvanced5Impl).GetStreamSelected(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IWMReaderAdvanced5Impl).SetReceiveSelectionCallbacks(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvanced5Impl).GetReceiveSelectionCallbacks(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: Int -> implemented(self) { (it as IWMReaderAdvanced5Impl).SetReceiveStreamSamples(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvanced5Impl).GetReceiveStreamSamples(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: Int -> implemented(self) { (it as IWMReaderAdvanced5Impl).SetAllocateForOutput(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvanced5Impl).GetAllocateForOutput(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: Int -> implemented(self) { (it as IWMReaderAdvanced5Impl).SetAllocateForStream(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvanced5Impl).GetAllocateForStream(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvanced5Impl).GetStatistics(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvanced5Impl).SetClientInfo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvanced5Impl).GetMaxOutputSampleSize(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvanced5Impl).GetMaxStreamSampleSize(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as IWMReaderAdvanced5Impl).NotifyLateDelivery(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IWMReaderAdvanced5Impl).SetPlayMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvanced5Impl).GetPlayMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvanced5Impl).GetBufferProgress(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvanced5Impl).GetDownloadProgress(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvanced5Impl).GetSaveAsProgress(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvanced5Impl).SaveFileAs(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvanced5Impl).GetProtocolName(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: ULong, a2: Float, a3: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvanced5Impl).StartAtMarker(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvanced5Impl).GetOutputSetting(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: Int, a3: COpaquePointer?, a4: UShort -> implemented(self) { (it as IWMReaderAdvanced5Impl).SetOutputSetting(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: Float -> implemented(self) { (it as IWMReaderAdvanced5Impl).Preroll(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IWMReaderAdvanced5Impl).SetLogClientID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvanced5Impl).GetLogClientID(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvanced5Impl).StopBuffering() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvanced5Impl).OpenStream(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvanced5Impl).StopNetStreaming() } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: COpaquePointer?, a2: COpaquePointer?, a3: Int, a4: Float, a5: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvanced5Impl).StartAtPosition(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvanced5Impl).GetLanguageCount(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UShort, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvanced5Impl).GetLanguage(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvanced5Impl).GetMaxSpeedFactor(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvanced5Impl).IsUsingFastCache(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvanced5Impl).AddLogParam(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvanced5Impl).SendLogParams() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvanced5Impl).CanSaveFileAs(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvanced5Impl).CancelSaveFileAs() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvanced5Impl).GetURL(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvanced5Impl).SetPlayerHook(a0, a1) } },
            ))
        }
    }
}

private fun abiIWMReaderAdvanced6_50(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt, a3: UInt, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 50).toCPointer<CFunction<(Long, Long, Int, Int, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt(), a3.toInt(), address(a4), address(a5))

open class IWMReaderAdvanced6(ptr: COpaquePointer) : IWMReaderAdvanced5(ptr) {
    fun SetProtectStreamSamples(pbCertificate: CPointer<*>?, cbCertificate: UInt, dwCertificateType: UInt, dwFlags: UInt, pbInitializationVector: CPointer<*>?, pcbInitializationVector: CPointer<*>?): Int = checkHresult(abiIWMReaderAdvanced6_50(ptr, pbCertificate, cbCertificate, dwCertificateType, dwFlags, pbInitializationVector, pcbInitializationVector))
    fun SetProtectStreamSamples(pbCertificate: CValuesRef<*>?, cbCertificate: UInt, dwCertificateType: UInt, dwFlags: UInt, pbInitializationVector: CValuesRef<*>?, pcbInitializationVector: CValuesRef<*>?): Int = memScoped { SetProtectStreamSamples(pbCertificate?.getPointer(this), cbCertificate, dwCertificateType, dwFlags, pbInitializationVector?.getPointer(this), pcbInitializationVector?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x18a2e7f8u, 0x428fu, 0x4acdu, 0x8a00e64639bc93deuL)
    }
}

interface IWMReaderAdvanced6Impl : IWMReaderAdvanced5Impl {
    fun SetProtectStreamSamples(pbCertificate: COpaquePointer?, cbCertificate: UInt, dwCertificateType: UInt, dwFlags: UInt, pbInitializationVector: COpaquePointer?, pcbInitializationVector: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x18a2e7f8u, 0x428fu, 0x4acdu, 0x8a00e64639bc93deuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x18a2e7f8u, 0x428fu, 0x4acdu, 0x8a00e64639bc93deuL), guidOf(0x24c44db0u, 0x55d1u, 0x49aeu, 0xa5ccf13815e36363uL), guidOf(0x945a76a2u, 0x12aeu, 0x4d48u, 0xbd3ccd1d90399b85uL), guidOf(0x5dc0674bu, 0xf04bu, 0x4a4eu, 0x9f2ab1afde2c8100uL), guidOf(0xae14a945u, 0xb90cu, 0x4d0du, 0x912780d665f7d73euL), guidOf(0x96406beau, 0x2b2bu, 0x11d3u, 0xb36b00c04f6108ffuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IWMReaderAdvanced6Impl).SetUserProvidedClock(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvanced6Impl).GetUserProvidedClock(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as IWMReaderAdvanced6Impl).DeliverTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IWMReaderAdvanced6Impl).SetManualStreamSelection(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvanced6Impl).GetManualStreamSelection(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvanced6Impl).SetStreamsSelected(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvanced6Impl).GetStreamSelected(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IWMReaderAdvanced6Impl).SetReceiveSelectionCallbacks(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvanced6Impl).GetReceiveSelectionCallbacks(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: Int -> implemented(self) { (it as IWMReaderAdvanced6Impl).SetReceiveStreamSamples(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvanced6Impl).GetReceiveStreamSamples(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: Int -> implemented(self) { (it as IWMReaderAdvanced6Impl).SetAllocateForOutput(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvanced6Impl).GetAllocateForOutput(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: Int -> implemented(self) { (it as IWMReaderAdvanced6Impl).SetAllocateForStream(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvanced6Impl).GetAllocateForStream(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvanced6Impl).GetStatistics(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvanced6Impl).SetClientInfo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvanced6Impl).GetMaxOutputSampleSize(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvanced6Impl).GetMaxStreamSampleSize(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as IWMReaderAdvanced6Impl).NotifyLateDelivery(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IWMReaderAdvanced6Impl).SetPlayMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvanced6Impl).GetPlayMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvanced6Impl).GetBufferProgress(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvanced6Impl).GetDownloadProgress(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvanced6Impl).GetSaveAsProgress(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvanced6Impl).SaveFileAs(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvanced6Impl).GetProtocolName(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: ULong, a2: Float, a3: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvanced6Impl).StartAtMarker(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvanced6Impl).GetOutputSetting(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: Int, a3: COpaquePointer?, a4: UShort -> implemented(self) { (it as IWMReaderAdvanced6Impl).SetOutputSetting(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: Float -> implemented(self) { (it as IWMReaderAdvanced6Impl).Preroll(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IWMReaderAdvanced6Impl).SetLogClientID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvanced6Impl).GetLogClientID(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvanced6Impl).StopBuffering() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvanced6Impl).OpenStream(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvanced6Impl).StopNetStreaming() } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: COpaquePointer?, a2: COpaquePointer?, a3: Int, a4: Float, a5: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvanced6Impl).StartAtPosition(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvanced6Impl).GetLanguageCount(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UShort, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvanced6Impl).GetLanguage(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvanced6Impl).GetMaxSpeedFactor(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvanced6Impl).IsUsingFastCache(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvanced6Impl).AddLogParam(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvanced6Impl).SendLogParams() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvanced6Impl).CanSaveFileAs(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvanced6Impl).CancelSaveFileAs() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvanced6Impl).GetURL(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvanced6Impl).SetPlayerHook(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: UInt, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IWMReaderAdvanced6Impl).SetProtectStreamSamples(a0, a1, a2, a3, a4, a5) } },
            ))
        }
    }
}

private fun abiIWMReaderAllocatorEx_3(self: COpaquePointer?, a0: UShort, a1: UInt, a2: CPointer<*>?, a3: UInt, a4: ULong, a5: ULong, a6: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Int, Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2), a3.toInt(), a4.toLong(), a5.toLong(), address(a6))

private fun abiIWMReaderAllocatorEx_4(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?, a3: UInt, a4: ULong, a5: ULong, a6: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Int, Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2), a3.toInt(), a4.toLong(), a5.toLong(), address(a6))

open class IWMReaderAllocatorEx(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun AllocateForStreamEx(wStreamNum: UShort, cbBuffer: UInt, ppBuffer: CPointer<*>?, dwFlags: UInt, cnsSampleTime: ULong, cnsSampleDuration: ULong, pvContext: CPointer<*>?): Int = checkHresult(abiIWMReaderAllocatorEx_3(ptr, wStreamNum, cbBuffer, ppBuffer, dwFlags, cnsSampleTime, cnsSampleDuration, pvContext))
    fun AllocateForStreamEx(wStreamNum: UShort, cbBuffer: UInt, ppBuffer: CValuesRef<*>?, dwFlags: UInt, cnsSampleTime: ULong, cnsSampleDuration: ULong, pvContext: CValuesRef<*>?): Int = memScoped { AllocateForStreamEx(wStreamNum, cbBuffer, ppBuffer?.getPointer(this), dwFlags, cnsSampleTime, cnsSampleDuration, pvContext?.getPointer(this)) }
    fun AllocateForOutputEx(dwOutputNum: UInt, cbBuffer: UInt, ppBuffer: CPointer<*>?, dwFlags: UInt, cnsSampleTime: ULong, cnsSampleDuration: ULong, pvContext: CPointer<*>?): Int = checkHresult(abiIWMReaderAllocatorEx_4(ptr, dwOutputNum, cbBuffer, ppBuffer, dwFlags, cnsSampleTime, cnsSampleDuration, pvContext))
    fun AllocateForOutputEx(dwOutputNum: UInt, cbBuffer: UInt, ppBuffer: CValuesRef<*>?, dwFlags: UInt, cnsSampleTime: ULong, cnsSampleDuration: ULong, pvContext: CValuesRef<*>?): Int = memScoped { AllocateForOutputEx(dwOutputNum, cbBuffer, ppBuffer?.getPointer(this), dwFlags, cnsSampleTime, cnsSampleDuration, pvContext?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9f762fa7u, 0xa22eu, 0x428du, 0x93c9ac82f3aafe5auL)
    }
}

interface IWMReaderAllocatorExImpl {
    fun AllocateForStreamEx(wStreamNum: UShort, cbBuffer: UInt, ppBuffer: COpaquePointer?, dwFlags: UInt, cnsSampleTime: ULong, cnsSampleDuration: ULong, pvContext: COpaquePointer?): Int
    fun AllocateForOutputEx(dwOutputNum: UInt, cbBuffer: UInt, ppBuffer: COpaquePointer?, dwFlags: UInt, cnsSampleTime: ULong, cnsSampleDuration: ULong, pvContext: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9f762fa7u, 0xa22eu, 0x428du, 0x93c9ac82f3aafe5auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x9f762fa7u, 0xa22eu, 0x428du, 0x93c9ac82f3aafe5auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: UInt, a2: COpaquePointer?, a3: UInt, a4: ULong, a5: ULong, a6: COpaquePointer? -> implemented(self) { (it as IWMReaderAllocatorExImpl).AllocateForStreamEx(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer?, a3: UInt, a4: ULong, a5: ULong, a6: COpaquePointer? -> implemented(self) { (it as IWMReaderAllocatorExImpl).AllocateForOutputEx(a0, a1, a2, a3, a4, a5, a6) } },
            ))
        }
    }
}

private fun abiIWMReaderCallback_4(self: COpaquePointer?, a0: UInt, a1: ULong, a2: ULong, a3: UInt, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long, Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toLong(), a2.toLong(), a3.toInt(), address(a4), address(a5))

open class IWMReaderCallback(ptr: COpaquePointer) : IWMStatusCallback(ptr) {
    fun OnSample(dwOutputNum: UInt, cnsSampleTime: ULong, cnsSampleDuration: ULong, dwFlags: UInt, pSample: CPointer<*>?, pvContext: CPointer<*>?): Int = checkHresult(abiIWMReaderCallback_4(ptr, dwOutputNum, cnsSampleTime, cnsSampleDuration, dwFlags, pSample, pvContext))
    fun OnSample(dwOutputNum: UInt, cnsSampleTime: ULong, cnsSampleDuration: ULong, dwFlags: UInt, pSample: CValuesRef<*>?, pvContext: CValuesRef<*>?): Int = memScoped { OnSample(dwOutputNum, cnsSampleTime, cnsSampleDuration, dwFlags, pSample?.getPointer(this), pvContext?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x96406bd8u, 0x2b2bu, 0x11d3u, 0xb36b00c04f6108ffuL)
    }
}

interface IWMReaderCallbackImpl : IWMStatusCallbackImpl {
    fun OnSample(dwOutputNum: UInt, cnsSampleTime: ULong, cnsSampleDuration: ULong, dwFlags: UInt, pSample: COpaquePointer?, pvContext: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x96406bd8u, 0x2b2bu, 0x11d3u, 0xb36b00c04f6108ffuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x96406bd8u, 0x2b2bu, 0x11d3u, 0xb36b00c04f6108ffuL), guidOf(0x6d7cdc70u, 0x9888u, 0x11d3u, 0x8edc00c04f6109cfuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: Int, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IWMReaderCallbackImpl).OnStatus(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: ULong, a2: ULong, a3: UInt, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IWMReaderCallbackImpl).OnSample(a0, a1, a2, a3, a4, a5) } },
            ))
        }
    }
}

private fun abiIWMReaderCallbackAdvanced_3(self: COpaquePointer?, a0: UShort, a1: ULong, a2: ULong, a3: UInt, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toLong(), a2.toLong(), a3.toInt(), address(a4), address(a5))

private fun abiIWMReaderCallbackAdvanced_4(self: COpaquePointer?, a0: ULong, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0.toLong(), address(a1))

private fun abiIWMReaderCallbackAdvanced_5(self: COpaquePointer?, a0: UShort, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), address(a3))

private fun abiIWMReaderCallbackAdvanced_6(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIWMReaderCallbackAdvanced_7(self: COpaquePointer?, a0: UShort, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2), address(a3))

private fun abiIWMReaderCallbackAdvanced_8(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2), address(a3))

open class IWMReaderCallbackAdvanced(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnStreamSample(wStreamNum: UShort, cnsSampleTime: ULong, cnsSampleDuration: ULong, dwFlags: UInt, pSample: CPointer<*>?, pvContext: CPointer<*>?): Int = checkHresult(abiIWMReaderCallbackAdvanced_3(ptr, wStreamNum, cnsSampleTime, cnsSampleDuration, dwFlags, pSample, pvContext))
    fun OnStreamSample(wStreamNum: UShort, cnsSampleTime: ULong, cnsSampleDuration: ULong, dwFlags: UInt, pSample: CValuesRef<*>?, pvContext: CValuesRef<*>?): Int = memScoped { OnStreamSample(wStreamNum, cnsSampleTime, cnsSampleDuration, dwFlags, pSample?.getPointer(this), pvContext?.getPointer(this)) }
    fun OnTime(cnsCurrentTime: ULong, pvContext: CPointer<*>?): Int = checkHresult(abiIWMReaderCallbackAdvanced_4(ptr, cnsCurrentTime, pvContext))
    fun OnTime(cnsCurrentTime: ULong, pvContext: CValuesRef<*>?): Int = memScoped { OnTime(cnsCurrentTime, pvContext?.getPointer(this)) }
    fun OnStreamSelection(wStreamCount: UShort, pStreamNumbers: CPointer<*>?, pSelections: CPointer<*>?, pvContext: CPointer<*>?): Int = checkHresult(abiIWMReaderCallbackAdvanced_5(ptr, wStreamCount, pStreamNumbers, pSelections, pvContext))
    fun OnStreamSelection(wStreamCount: UShort, pStreamNumbers: CValuesRef<*>?, pSelections: CValuesRef<*>?, pvContext: CValuesRef<*>?): Int = memScoped { OnStreamSelection(wStreamCount, pStreamNumbers?.getPointer(this), pSelections?.getPointer(this), pvContext?.getPointer(this)) }
    fun OnOutputPropsChanged(dwOutputNum: UInt, pMediaType: CPointer<*>?, pvContext: CPointer<*>?): Int = checkHresult(abiIWMReaderCallbackAdvanced_6(ptr, dwOutputNum, pMediaType, pvContext))
    fun OnOutputPropsChanged(dwOutputNum: UInt, pMediaType: CValuesRef<*>?, pvContext: CValuesRef<*>?): Int = memScoped { OnOutputPropsChanged(dwOutputNum, pMediaType?.getPointer(this), pvContext?.getPointer(this)) }
    fun AllocateForStream(wStreamNum: UShort, cbBuffer: UInt, ppBuffer: CPointer<*>?, pvContext: CPointer<*>?): Int = checkHresult(abiIWMReaderCallbackAdvanced_7(ptr, wStreamNum, cbBuffer, ppBuffer, pvContext))
    fun AllocateForStream(wStreamNum: UShort, cbBuffer: UInt, ppBuffer: CValuesRef<*>?, pvContext: CValuesRef<*>?): Int = memScoped { AllocateForStream(wStreamNum, cbBuffer, ppBuffer?.getPointer(this), pvContext?.getPointer(this)) }
    fun AllocateForOutput(dwOutputNum: UInt, cbBuffer: UInt, ppBuffer: CPointer<*>?, pvContext: CPointer<*>?): Int = checkHresult(abiIWMReaderCallbackAdvanced_8(ptr, dwOutputNum, cbBuffer, ppBuffer, pvContext))
    fun AllocateForOutput(dwOutputNum: UInt, cbBuffer: UInt, ppBuffer: CValuesRef<*>?, pvContext: CValuesRef<*>?): Int = memScoped { AllocateForOutput(dwOutputNum, cbBuffer, ppBuffer?.getPointer(this), pvContext?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x96406bebu, 0x2b2bu, 0x11d3u, 0xb36b00c04f6108ffuL)
    }
}

interface IWMReaderCallbackAdvancedImpl {
    fun OnStreamSample(wStreamNum: UShort, cnsSampleTime: ULong, cnsSampleDuration: ULong, dwFlags: UInt, pSample: COpaquePointer?, pvContext: COpaquePointer?): Int
    fun OnTime(cnsCurrentTime: ULong, pvContext: COpaquePointer?): Int
    fun OnStreamSelection(wStreamCount: UShort, pStreamNumbers: COpaquePointer?, pSelections: COpaquePointer?, pvContext: COpaquePointer?): Int
    fun OnOutputPropsChanged(dwOutputNum: UInt, pMediaType: COpaquePointer?, pvContext: COpaquePointer?): Int
    fun AllocateForStream(wStreamNum: UShort, cbBuffer: UInt, ppBuffer: COpaquePointer?, pvContext: COpaquePointer?): Int
    fun AllocateForOutput(dwOutputNum: UInt, cbBuffer: UInt, ppBuffer: COpaquePointer?, pvContext: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x96406bebu, 0x2b2bu, 0x11d3u, 0xb36b00c04f6108ffuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x96406bebu, 0x2b2bu, 0x11d3u, 0xb36b00c04f6108ffuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: ULong, a2: ULong, a3: UInt, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IWMReaderCallbackAdvancedImpl).OnStreamSample(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as IWMReaderCallbackAdvancedImpl).OnTime(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IWMReaderCallbackAdvancedImpl).OnStreamSelection(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWMReaderCallbackAdvancedImpl).OnOutputPropsChanged(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IWMReaderCallbackAdvancedImpl).AllocateForStream(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IWMReaderCallbackAdvancedImpl).AllocateForOutput(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIWMReaderNetworkConfig_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMReaderNetworkConfig_4(self: COpaquePointer?, a0: ULong): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0.toLong())

private fun abiIWMReaderNetworkConfig_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWMReaderNetworkConfig_6(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIWMReaderNetworkConfig_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWMReaderNetworkConfig_8(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiIWMReaderNetworkConfig_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIWMReaderNetworkConfig_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWMReaderNetworkConfig_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWMReaderNetworkConfig_12(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIWMReaderNetworkConfig_13(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIWMReaderNetworkConfig_14(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWMReaderNetworkConfig_15(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWMReaderNetworkConfig_16(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 16).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiIWMReaderNetworkConfig_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMReaderNetworkConfig_18(self: COpaquePointer?, a0: Int): Int = method(self, 18).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIWMReaderNetworkConfig_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMReaderNetworkConfig_20(self: COpaquePointer?, a0: Int): Int = method(self, 20).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIWMReaderNetworkConfig_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMReaderNetworkConfig_22(self: COpaquePointer?, a0: Int): Int = method(self, 22).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIWMReaderNetworkConfig_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMReaderNetworkConfig_24(self: COpaquePointer?, a0: Int): Int = method(self, 24).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIWMReaderNetworkConfig_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMReaderNetworkConfig_26(self: COpaquePointer?, a0: Int): Int = method(self, 26).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIWMReaderNetworkConfig_27(self: COpaquePointer?): Int = method(self, 27).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWMReaderNetworkConfig_28(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMReaderNetworkConfig_29(self: COpaquePointer?, a0: UInt): Int = method(self, 29).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIWMReaderNetworkConfig_30(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMReaderNetworkConfig_31(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIWMReaderNetworkConfig_32(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 32).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMReaderNetworkConfig_33(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 33).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIWMReaderNetworkConfig_34(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 34).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMReaderNetworkConfig_35(self: COpaquePointer?): Int = method(self, 35).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IWMReaderNetworkConfig(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetBufferingTime(pcnsBufferingTime: CPointer<*>?): Int = checkHresult(abiIWMReaderNetworkConfig_3(ptr, pcnsBufferingTime))
    fun GetBufferingTime(pcnsBufferingTime: CValuesRef<*>?): Int = memScoped { GetBufferingTime(pcnsBufferingTime?.getPointer(this)) }
    fun SetBufferingTime(cnsBufferingTime: ULong): Int = checkHresult(abiIWMReaderNetworkConfig_4(ptr, cnsBufferingTime))
    fun GetUDPPortRanges(pRangeArray: CPointer<*>?, pcRanges: CPointer<*>?): Int = checkHresult(abiIWMReaderNetworkConfig_5(ptr, pRangeArray, pcRanges))
    fun GetUDPPortRanges(pRangeArray: CValuesRef<*>?, pcRanges: CValuesRef<*>?): Int = memScoped { GetUDPPortRanges(pRangeArray?.getPointer(this), pcRanges?.getPointer(this)) }
    fun SetUDPPortRanges(pRangeArray: CPointer<*>?, cRanges: UInt): Int = checkHresult(abiIWMReaderNetworkConfig_6(ptr, pRangeArray, cRanges))
    fun SetUDPPortRanges(pRangeArray: CValuesRef<*>?, cRanges: UInt): Int = memScoped { SetUDPPortRanges(pRangeArray?.getPointer(this), cRanges) }
    fun GetProxySettings(pwszProtocol: CPointer<*>?, pProxySetting: CPointer<*>?): Int = checkHresult(abiIWMReaderNetworkConfig_7(ptr, pwszProtocol, pProxySetting))
    fun GetProxySettings(pwszProtocol: CValuesRef<*>?, pProxySetting: CValuesRef<*>?): Int = memScoped { GetProxySettings(pwszProtocol?.getPointer(this), pProxySetting?.getPointer(this)) }
    fun SetProxySettings(pwszProtocol: CPointer<*>?, ProxySetting: Int): Int = checkHresult(abiIWMReaderNetworkConfig_8(ptr, pwszProtocol, ProxySetting))
    fun SetProxySettings(pwszProtocol: CValuesRef<*>?, ProxySetting: Int): Int = memScoped { SetProxySettings(pwszProtocol?.getPointer(this), ProxySetting) }
    fun GetProxyHostName(pwszProtocol: CPointer<*>?, pwszHostName: CPointer<*>?, pcchHostName: CPointer<*>?): Int = checkHresult(abiIWMReaderNetworkConfig_9(ptr, pwszProtocol, pwszHostName, pcchHostName))
    fun GetProxyHostName(pwszProtocol: CValuesRef<*>?, pwszHostName: CValuesRef<*>?, pcchHostName: CValuesRef<*>?): Int = memScoped { GetProxyHostName(pwszProtocol?.getPointer(this), pwszHostName?.getPointer(this), pcchHostName?.getPointer(this)) }
    fun SetProxyHostName(pwszProtocol: CPointer<*>?, pwszHostName: CPointer<*>?): Int = checkHresult(abiIWMReaderNetworkConfig_10(ptr, pwszProtocol, pwszHostName))
    fun SetProxyHostName(pwszProtocol: CValuesRef<*>?, pwszHostName: CValuesRef<*>?): Int = memScoped { SetProxyHostName(pwszProtocol?.getPointer(this), pwszHostName?.getPointer(this)) }
    fun GetProxyPort(pwszProtocol: CPointer<*>?, pdwPort: CPointer<*>?): Int = checkHresult(abiIWMReaderNetworkConfig_11(ptr, pwszProtocol, pdwPort))
    fun GetProxyPort(pwszProtocol: CValuesRef<*>?, pdwPort: CValuesRef<*>?): Int = memScoped { GetProxyPort(pwszProtocol?.getPointer(this), pdwPort?.getPointer(this)) }
    fun SetProxyPort(pwszProtocol: CPointer<*>?, dwPort: UInt): Int = checkHresult(abiIWMReaderNetworkConfig_12(ptr, pwszProtocol, dwPort))
    fun SetProxyPort(pwszProtocol: CValuesRef<*>?, dwPort: UInt): Int = memScoped { SetProxyPort(pwszProtocol?.getPointer(this), dwPort) }
    fun GetProxyExceptionList(pwszProtocol: CPointer<*>?, pwszExceptionList: CPointer<*>?, pcchExceptionList: CPointer<*>?): Int = checkHresult(abiIWMReaderNetworkConfig_13(ptr, pwszProtocol, pwszExceptionList, pcchExceptionList))
    fun GetProxyExceptionList(pwszProtocol: CValuesRef<*>?, pwszExceptionList: CValuesRef<*>?, pcchExceptionList: CValuesRef<*>?): Int = memScoped { GetProxyExceptionList(pwszProtocol?.getPointer(this), pwszExceptionList?.getPointer(this), pcchExceptionList?.getPointer(this)) }
    fun SetProxyExceptionList(pwszProtocol: CPointer<*>?, pwszExceptionList: CPointer<*>?): Int = checkHresult(abiIWMReaderNetworkConfig_14(ptr, pwszProtocol, pwszExceptionList))
    fun SetProxyExceptionList(pwszProtocol: CValuesRef<*>?, pwszExceptionList: CValuesRef<*>?): Int = memScoped { SetProxyExceptionList(pwszProtocol?.getPointer(this), pwszExceptionList?.getPointer(this)) }
    fun GetProxyBypassForLocal(pwszProtocol: CPointer<*>?, pfBypassForLocal: CPointer<*>?): Int = checkHresult(abiIWMReaderNetworkConfig_15(ptr, pwszProtocol, pfBypassForLocal))
    fun GetProxyBypassForLocal(pwszProtocol: CValuesRef<*>?, pfBypassForLocal: CValuesRef<*>?): Int = memScoped { GetProxyBypassForLocal(pwszProtocol?.getPointer(this), pfBypassForLocal?.getPointer(this)) }
    fun SetProxyBypassForLocal(pwszProtocol: CPointer<*>?, fBypassForLocal: Int): Int = checkHresult(abiIWMReaderNetworkConfig_16(ptr, pwszProtocol, fBypassForLocal))
    fun SetProxyBypassForLocal(pwszProtocol: CValuesRef<*>?, fBypassForLocal: Int): Int = memScoped { SetProxyBypassForLocal(pwszProtocol?.getPointer(this), fBypassForLocal) }
    fun GetForceRerunAutoProxyDetection(pfForceRerunDetection: CPointer<*>?): Int = checkHresult(abiIWMReaderNetworkConfig_17(ptr, pfForceRerunDetection))
    fun GetForceRerunAutoProxyDetection(pfForceRerunDetection: CValuesRef<*>?): Int = memScoped { GetForceRerunAutoProxyDetection(pfForceRerunDetection?.getPointer(this)) }
    fun SetForceRerunAutoProxyDetection(fForceRerunDetection: Int): Int = checkHresult(abiIWMReaderNetworkConfig_18(ptr, fForceRerunDetection))
    fun GetEnableMulticast(pfEnableMulticast: CPointer<*>?): Int = checkHresult(abiIWMReaderNetworkConfig_19(ptr, pfEnableMulticast))
    fun GetEnableMulticast(pfEnableMulticast: CValuesRef<*>?): Int = memScoped { GetEnableMulticast(pfEnableMulticast?.getPointer(this)) }
    fun SetEnableMulticast(fEnableMulticast: Int): Int = checkHresult(abiIWMReaderNetworkConfig_20(ptr, fEnableMulticast))
    fun GetEnableHTTP(pfEnableHTTP: CPointer<*>?): Int = checkHresult(abiIWMReaderNetworkConfig_21(ptr, pfEnableHTTP))
    fun GetEnableHTTP(pfEnableHTTP: CValuesRef<*>?): Int = memScoped { GetEnableHTTP(pfEnableHTTP?.getPointer(this)) }
    fun SetEnableHTTP(fEnableHTTP: Int): Int = checkHresult(abiIWMReaderNetworkConfig_22(ptr, fEnableHTTP))
    fun GetEnableUDP(pfEnableUDP: CPointer<*>?): Int = checkHresult(abiIWMReaderNetworkConfig_23(ptr, pfEnableUDP))
    fun GetEnableUDP(pfEnableUDP: CValuesRef<*>?): Int = memScoped { GetEnableUDP(pfEnableUDP?.getPointer(this)) }
    fun SetEnableUDP(fEnableUDP: Int): Int = checkHresult(abiIWMReaderNetworkConfig_24(ptr, fEnableUDP))
    fun GetEnableTCP(pfEnableTCP: CPointer<*>?): Int = checkHresult(abiIWMReaderNetworkConfig_25(ptr, pfEnableTCP))
    fun GetEnableTCP(pfEnableTCP: CValuesRef<*>?): Int = memScoped { GetEnableTCP(pfEnableTCP?.getPointer(this)) }
    fun SetEnableTCP(fEnableTCP: Int): Int = checkHresult(abiIWMReaderNetworkConfig_26(ptr, fEnableTCP))
    fun ResetProtocolRollover(): Int = checkHresult(abiIWMReaderNetworkConfig_27(ptr))
    fun GetConnectionBandwidth(pdwConnectionBandwidth: CPointer<*>?): Int = checkHresult(abiIWMReaderNetworkConfig_28(ptr, pdwConnectionBandwidth))
    fun GetConnectionBandwidth(pdwConnectionBandwidth: CValuesRef<*>?): Int = memScoped { GetConnectionBandwidth(pdwConnectionBandwidth?.getPointer(this)) }
    fun SetConnectionBandwidth(dwConnectionBandwidth: UInt): Int = checkHresult(abiIWMReaderNetworkConfig_29(ptr, dwConnectionBandwidth))
    fun GetNumProtocolsSupported(pcProtocols: CPointer<*>?): Int = checkHresult(abiIWMReaderNetworkConfig_30(ptr, pcProtocols))
    fun GetNumProtocolsSupported(pcProtocols: CValuesRef<*>?): Int = memScoped { GetNumProtocolsSupported(pcProtocols?.getPointer(this)) }
    fun GetSupportedProtocolName(dwProtocolNum: UInt, pwszProtocolName: CPointer<*>?, pcchProtocolName: CPointer<*>?): Int = checkHresult(abiIWMReaderNetworkConfig_31(ptr, dwProtocolNum, pwszProtocolName, pcchProtocolName))
    fun GetSupportedProtocolName(dwProtocolNum: UInt, pwszProtocolName: CValuesRef<*>?, pcchProtocolName: CValuesRef<*>?): Int = memScoped { GetSupportedProtocolName(dwProtocolNum, pwszProtocolName?.getPointer(this), pcchProtocolName?.getPointer(this)) }
    fun AddLoggingUrl(pwszUrl: CPointer<*>?): Int = checkHresult(abiIWMReaderNetworkConfig_32(ptr, pwszUrl))
    fun AddLoggingUrl(pwszUrl: CValuesRef<*>?): Int = memScoped { AddLoggingUrl(pwszUrl?.getPointer(this)) }
    fun GetLoggingUrl(dwIndex: UInt, pwszUrl: CPointer<*>?, pcchUrl: CPointer<*>?): Int = checkHresult(abiIWMReaderNetworkConfig_33(ptr, dwIndex, pwszUrl, pcchUrl))
    fun GetLoggingUrl(dwIndex: UInt, pwszUrl: CValuesRef<*>?, pcchUrl: CValuesRef<*>?): Int = memScoped { GetLoggingUrl(dwIndex, pwszUrl?.getPointer(this), pcchUrl?.getPointer(this)) }
    fun GetLoggingUrlCount(pdwUrlCount: CPointer<*>?): Int = checkHresult(abiIWMReaderNetworkConfig_34(ptr, pdwUrlCount))
    fun GetLoggingUrlCount(pdwUrlCount: CValuesRef<*>?): Int = memScoped { GetLoggingUrlCount(pdwUrlCount?.getPointer(this)) }
    fun ResetLoggingUrlList(): Int = checkHresult(abiIWMReaderNetworkConfig_35(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x96406becu, 0x2b2bu, 0x11d3u, 0xb36b00c04f6108ffuL)
    }
}

interface IWMReaderNetworkConfigImpl {
    fun GetBufferingTime(pcnsBufferingTime: COpaquePointer?): Int
    fun SetBufferingTime(cnsBufferingTime: ULong): Int
    fun GetUDPPortRanges(pRangeArray: COpaquePointer?, pcRanges: COpaquePointer?): Int
    fun SetUDPPortRanges(pRangeArray: COpaquePointer?, cRanges: UInt): Int
    fun GetProxySettings(pwszProtocol: COpaquePointer?, pProxySetting: COpaquePointer?): Int
    fun SetProxySettings(pwszProtocol: COpaquePointer?, ProxySetting: Int): Int
    fun GetProxyHostName(pwszProtocol: COpaquePointer?, pwszHostName: COpaquePointer?, pcchHostName: COpaquePointer?): Int
    fun SetProxyHostName(pwszProtocol: COpaquePointer?, pwszHostName: COpaquePointer?): Int
    fun GetProxyPort(pwszProtocol: COpaquePointer?, pdwPort: COpaquePointer?): Int
    fun SetProxyPort(pwszProtocol: COpaquePointer?, dwPort: UInt): Int
    fun GetProxyExceptionList(pwszProtocol: COpaquePointer?, pwszExceptionList: COpaquePointer?, pcchExceptionList: COpaquePointer?): Int
    fun SetProxyExceptionList(pwszProtocol: COpaquePointer?, pwszExceptionList: COpaquePointer?): Int
    fun GetProxyBypassForLocal(pwszProtocol: COpaquePointer?, pfBypassForLocal: COpaquePointer?): Int
    fun SetProxyBypassForLocal(pwszProtocol: COpaquePointer?, fBypassForLocal: Int): Int
    fun GetForceRerunAutoProxyDetection(pfForceRerunDetection: COpaquePointer?): Int
    fun SetForceRerunAutoProxyDetection(fForceRerunDetection: Int): Int
    fun GetEnableMulticast(pfEnableMulticast: COpaquePointer?): Int
    fun SetEnableMulticast(fEnableMulticast: Int): Int
    fun GetEnableHTTP(pfEnableHTTP: COpaquePointer?): Int
    fun SetEnableHTTP(fEnableHTTP: Int): Int
    fun GetEnableUDP(pfEnableUDP: COpaquePointer?): Int
    fun SetEnableUDP(fEnableUDP: Int): Int
    fun GetEnableTCP(pfEnableTCP: COpaquePointer?): Int
    fun SetEnableTCP(fEnableTCP: Int): Int
    fun ResetProtocolRollover(): Int
    fun GetConnectionBandwidth(pdwConnectionBandwidth: COpaquePointer?): Int
    fun SetConnectionBandwidth(dwConnectionBandwidth: UInt): Int
    fun GetNumProtocolsSupported(pcProtocols: COpaquePointer?): Int
    fun GetSupportedProtocolName(dwProtocolNum: UInt, pwszProtocolName: COpaquePointer?, pcchProtocolName: COpaquePointer?): Int
    fun AddLoggingUrl(pwszUrl: COpaquePointer?): Int
    fun GetLoggingUrl(dwIndex: UInt, pwszUrl: COpaquePointer?, pcchUrl: COpaquePointer?): Int
    fun GetLoggingUrlCount(pdwUrlCount: COpaquePointer?): Int
    fun ResetLoggingUrlList(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x96406becu, 0x2b2bu, 0x11d3u, 0xb36b00c04f6108ffuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x96406becu, 0x2b2bu, 0x11d3u, 0xb36b00c04f6108ffuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMReaderNetworkConfigImpl).GetBufferingTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as IWMReaderNetworkConfigImpl).SetBufferingTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMReaderNetworkConfigImpl).GetUDPPortRanges(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IWMReaderNetworkConfigImpl).SetUDPPortRanges(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMReaderNetworkConfigImpl).GetProxySettings(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IWMReaderNetworkConfigImpl).SetProxySettings(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWMReaderNetworkConfigImpl).GetProxyHostName(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMReaderNetworkConfigImpl).SetProxyHostName(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMReaderNetworkConfigImpl).GetProxyPort(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IWMReaderNetworkConfigImpl).SetProxyPort(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWMReaderNetworkConfigImpl).GetProxyExceptionList(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMReaderNetworkConfigImpl).SetProxyExceptionList(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMReaderNetworkConfigImpl).GetProxyBypassForLocal(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IWMReaderNetworkConfigImpl).SetProxyBypassForLocal(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMReaderNetworkConfigImpl).GetForceRerunAutoProxyDetection(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IWMReaderNetworkConfigImpl).SetForceRerunAutoProxyDetection(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMReaderNetworkConfigImpl).GetEnableMulticast(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IWMReaderNetworkConfigImpl).SetEnableMulticast(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMReaderNetworkConfigImpl).GetEnableHTTP(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IWMReaderNetworkConfigImpl).SetEnableHTTP(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMReaderNetworkConfigImpl).GetEnableUDP(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IWMReaderNetworkConfigImpl).SetEnableUDP(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMReaderNetworkConfigImpl).GetEnableTCP(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IWMReaderNetworkConfigImpl).SetEnableTCP(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMReaderNetworkConfigImpl).ResetProtocolRollover() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMReaderNetworkConfigImpl).GetConnectionBandwidth(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IWMReaderNetworkConfigImpl).SetConnectionBandwidth(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMReaderNetworkConfigImpl).GetNumProtocolsSupported(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWMReaderNetworkConfigImpl).GetSupportedProtocolName(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMReaderNetworkConfigImpl).AddLoggingUrl(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWMReaderNetworkConfigImpl).GetLoggingUrl(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMReaderNetworkConfigImpl).GetLoggingUrlCount(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMReaderNetworkConfigImpl).ResetLoggingUrlList() } },
            ))
        }
    }
}

private fun abiIWMReaderNetworkConfig2_36(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 36).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMReaderNetworkConfig2_37(self: COpaquePointer?, a0: Int): Int = method(self, 37).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIWMReaderNetworkConfig2_38(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 38).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMReaderNetworkConfig2_39(self: COpaquePointer?, a0: Int): Int = method(self, 39).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIWMReaderNetworkConfig2_40(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 40).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMReaderNetworkConfig2_41(self: COpaquePointer?, a0: ULong): Int = method(self, 41).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0.toLong())

private fun abiIWMReaderNetworkConfig2_42(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 42).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMReaderNetworkConfig2_43(self: COpaquePointer?, a0: UInt): Int = method(self, 43).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIWMReaderNetworkConfig2_44(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 44).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMReaderNetworkConfig2_45(self: COpaquePointer?, a0: Int): Int = method(self, 45).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIWMReaderNetworkConfig2_46(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 46).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMReaderNetworkConfig2_47(self: COpaquePointer?, a0: Int): Int = method(self, 47).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIWMReaderNetworkConfig2_48(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 48).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IWMReaderNetworkConfig2(ptr: COpaquePointer) : IWMReaderNetworkConfig(ptr) {
    fun GetEnableContentCaching(pfEnableContentCaching: CPointer<*>?): Int = checkHresult(abiIWMReaderNetworkConfig2_36(ptr, pfEnableContentCaching))
    fun GetEnableContentCaching(pfEnableContentCaching: CValuesRef<*>?): Int = memScoped { GetEnableContentCaching(pfEnableContentCaching?.getPointer(this)) }
    fun SetEnableContentCaching(fEnableContentCaching: Int): Int = checkHresult(abiIWMReaderNetworkConfig2_37(ptr, fEnableContentCaching))
    fun GetEnableFastCache(pfEnableFastCache: CPointer<*>?): Int = checkHresult(abiIWMReaderNetworkConfig2_38(ptr, pfEnableFastCache))
    fun GetEnableFastCache(pfEnableFastCache: CValuesRef<*>?): Int = memScoped { GetEnableFastCache(pfEnableFastCache?.getPointer(this)) }
    fun SetEnableFastCache(fEnableFastCache: Int): Int = checkHresult(abiIWMReaderNetworkConfig2_39(ptr, fEnableFastCache))
    fun GetAcceleratedStreamingDuration(pcnsAccelDuration: CPointer<*>?): Int = checkHresult(abiIWMReaderNetworkConfig2_40(ptr, pcnsAccelDuration))
    fun GetAcceleratedStreamingDuration(pcnsAccelDuration: CValuesRef<*>?): Int = memScoped { GetAcceleratedStreamingDuration(pcnsAccelDuration?.getPointer(this)) }
    fun SetAcceleratedStreamingDuration(cnsAccelDuration: ULong): Int = checkHresult(abiIWMReaderNetworkConfig2_41(ptr, cnsAccelDuration))
    fun GetAutoReconnectLimit(pdwAutoReconnectLimit: CPointer<*>?): Int = checkHresult(abiIWMReaderNetworkConfig2_42(ptr, pdwAutoReconnectLimit))
    fun GetAutoReconnectLimit(pdwAutoReconnectLimit: CValuesRef<*>?): Int = memScoped { GetAutoReconnectLimit(pdwAutoReconnectLimit?.getPointer(this)) }
    fun SetAutoReconnectLimit(dwAutoReconnectLimit: UInt): Int = checkHresult(abiIWMReaderNetworkConfig2_43(ptr, dwAutoReconnectLimit))
    fun GetEnableResends(pfEnableResends: CPointer<*>?): Int = checkHresult(abiIWMReaderNetworkConfig2_44(ptr, pfEnableResends))
    fun GetEnableResends(pfEnableResends: CValuesRef<*>?): Int = memScoped { GetEnableResends(pfEnableResends?.getPointer(this)) }
    fun SetEnableResends(fEnableResends: Int): Int = checkHresult(abiIWMReaderNetworkConfig2_45(ptr, fEnableResends))
    fun GetEnableThinning(pfEnableThinning: CPointer<*>?): Int = checkHresult(abiIWMReaderNetworkConfig2_46(ptr, pfEnableThinning))
    fun GetEnableThinning(pfEnableThinning: CValuesRef<*>?): Int = memScoped { GetEnableThinning(pfEnableThinning?.getPointer(this)) }
    fun SetEnableThinning(fEnableThinning: Int): Int = checkHresult(abiIWMReaderNetworkConfig2_47(ptr, fEnableThinning))
    fun GetMaxNetPacketSize(pdwMaxNetPacketSize: CPointer<*>?): Int = checkHresult(abiIWMReaderNetworkConfig2_48(ptr, pdwMaxNetPacketSize))
    fun GetMaxNetPacketSize(pdwMaxNetPacketSize: CValuesRef<*>?): Int = memScoped { GetMaxNetPacketSize(pdwMaxNetPacketSize?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd979a853u, 0x42bu, 0x4050u, 0x8387c939db22013fuL)
    }
}

interface IWMReaderNetworkConfig2Impl : IWMReaderNetworkConfigImpl {
    fun GetEnableContentCaching(pfEnableContentCaching: COpaquePointer?): Int
    fun SetEnableContentCaching(fEnableContentCaching: Int): Int
    fun GetEnableFastCache(pfEnableFastCache: COpaquePointer?): Int
    fun SetEnableFastCache(fEnableFastCache: Int): Int
    fun GetAcceleratedStreamingDuration(pcnsAccelDuration: COpaquePointer?): Int
    fun SetAcceleratedStreamingDuration(cnsAccelDuration: ULong): Int
    fun GetAutoReconnectLimit(pdwAutoReconnectLimit: COpaquePointer?): Int
    fun SetAutoReconnectLimit(dwAutoReconnectLimit: UInt): Int
    fun GetEnableResends(pfEnableResends: COpaquePointer?): Int
    fun SetEnableResends(fEnableResends: Int): Int
    fun GetEnableThinning(pfEnableThinning: COpaquePointer?): Int
    fun SetEnableThinning(fEnableThinning: Int): Int
    fun GetMaxNetPacketSize(pdwMaxNetPacketSize: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd979a853u, 0x42bu, 0x4050u, 0x8387c939db22013fuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd979a853u, 0x42bu, 0x4050u, 0x8387c939db22013fuL), guidOf(0x96406becu, 0x2b2bu, 0x11d3u, 0xb36b00c04f6108ffuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMReaderNetworkConfig2Impl).GetBufferingTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as IWMReaderNetworkConfig2Impl).SetBufferingTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMReaderNetworkConfig2Impl).GetUDPPortRanges(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IWMReaderNetworkConfig2Impl).SetUDPPortRanges(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMReaderNetworkConfig2Impl).GetProxySettings(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IWMReaderNetworkConfig2Impl).SetProxySettings(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWMReaderNetworkConfig2Impl).GetProxyHostName(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMReaderNetworkConfig2Impl).SetProxyHostName(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMReaderNetworkConfig2Impl).GetProxyPort(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IWMReaderNetworkConfig2Impl).SetProxyPort(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWMReaderNetworkConfig2Impl).GetProxyExceptionList(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMReaderNetworkConfig2Impl).SetProxyExceptionList(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMReaderNetworkConfig2Impl).GetProxyBypassForLocal(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IWMReaderNetworkConfig2Impl).SetProxyBypassForLocal(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMReaderNetworkConfig2Impl).GetForceRerunAutoProxyDetection(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IWMReaderNetworkConfig2Impl).SetForceRerunAutoProxyDetection(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMReaderNetworkConfig2Impl).GetEnableMulticast(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IWMReaderNetworkConfig2Impl).SetEnableMulticast(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMReaderNetworkConfig2Impl).GetEnableHTTP(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IWMReaderNetworkConfig2Impl).SetEnableHTTP(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMReaderNetworkConfig2Impl).GetEnableUDP(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IWMReaderNetworkConfig2Impl).SetEnableUDP(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMReaderNetworkConfig2Impl).GetEnableTCP(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IWMReaderNetworkConfig2Impl).SetEnableTCP(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMReaderNetworkConfig2Impl).ResetProtocolRollover() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMReaderNetworkConfig2Impl).GetConnectionBandwidth(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IWMReaderNetworkConfig2Impl).SetConnectionBandwidth(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMReaderNetworkConfig2Impl).GetNumProtocolsSupported(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWMReaderNetworkConfig2Impl).GetSupportedProtocolName(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMReaderNetworkConfig2Impl).AddLoggingUrl(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWMReaderNetworkConfig2Impl).GetLoggingUrl(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMReaderNetworkConfig2Impl).GetLoggingUrlCount(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMReaderNetworkConfig2Impl).ResetLoggingUrlList() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMReaderNetworkConfig2Impl).GetEnableContentCaching(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IWMReaderNetworkConfig2Impl).SetEnableContentCaching(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMReaderNetworkConfig2Impl).GetEnableFastCache(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IWMReaderNetworkConfig2Impl).SetEnableFastCache(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMReaderNetworkConfig2Impl).GetAcceleratedStreamingDuration(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as IWMReaderNetworkConfig2Impl).SetAcceleratedStreamingDuration(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMReaderNetworkConfig2Impl).GetAutoReconnectLimit(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IWMReaderNetworkConfig2Impl).SetAutoReconnectLimit(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMReaderNetworkConfig2Impl).GetEnableResends(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IWMReaderNetworkConfig2Impl).SetEnableResends(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMReaderNetworkConfig2Impl).GetEnableThinning(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IWMReaderNetworkConfig2Impl).SetEnableThinning(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMReaderNetworkConfig2Impl).GetMaxNetPacketSize(a0) } },
            ))
        }
    }
}

private fun abiIWMReaderPlaylistBurn_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), address(a3))

private fun abiIWMReaderPlaylistBurn_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIWMReaderPlaylistBurn_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWMReaderPlaylistBurn_6(self: COpaquePointer?, a0: Int): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class IWMReaderPlaylistBurn(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun InitPlaylistBurn(cFiles: UInt, ppwszFilenames: CPointer<*>?, pCallback: CPointer<*>?, pvContext: CPointer<*>?): Int = checkHresult(abiIWMReaderPlaylistBurn_3(ptr, cFiles, ppwszFilenames, pCallback, pvContext))
    fun InitPlaylistBurn(cFiles: UInt, ppwszFilenames: CValuesRef<*>?, pCallback: CValuesRef<*>?, pvContext: CValuesRef<*>?): Int = memScoped { InitPlaylistBurn(cFiles, ppwszFilenames?.getPointer(this), pCallback?.getPointer(this), pvContext?.getPointer(this)) }
    fun GetInitResults(cFiles: UInt, phrStati: CPointer<*>?): Int = checkHresult(abiIWMReaderPlaylistBurn_4(ptr, cFiles, phrStati))
    fun GetInitResults(cFiles: UInt, phrStati: CValuesRef<*>?): Int = memScoped { GetInitResults(cFiles, phrStati?.getPointer(this)) }
    fun Cancel(): Int = checkHresult(abiIWMReaderPlaylistBurn_5(ptr))
    fun EndPlaylistBurn(hrBurnResult: Int): Int = checkHresult(abiIWMReaderPlaylistBurn_6(ptr, hrBurnResult))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf28c0300u, 0x9baau, 0x4477u, 0xa8461744d9cbf533uL)
    }
}

interface IWMReaderPlaylistBurnImpl {
    fun InitPlaylistBurn(cFiles: UInt, ppwszFilenames: COpaquePointer?, pCallback: COpaquePointer?, pvContext: COpaquePointer?): Int
    fun GetInitResults(cFiles: UInt, phrStati: COpaquePointer?): Int
    fun Cancel(): Int
    fun EndPlaylistBurn(hrBurnResult: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf28c0300u, 0x9baau, 0x4477u, 0xa8461744d9cbf533uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf28c0300u, 0x9baau, 0x4477u, 0xa8461744d9cbf533uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IWMReaderPlaylistBurnImpl).InitPlaylistBurn(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IWMReaderPlaylistBurnImpl).GetInitResults(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMReaderPlaylistBurnImpl).Cancel() } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IWMReaderPlaylistBurnImpl).EndPlaylistBurn(a0) } },
            ))
        }
    }
}

private fun abiIWMReaderStreamClock_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMReaderStreamClock_4(self: COpaquePointer?, a0: ULong, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), a0.toLong(), address(a1), address(a2))

private fun abiIWMReaderStreamClock_5(self: COpaquePointer?, a0: UInt): Int = method(self, 5).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class IWMReaderStreamClock(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetTime(pcnsNow: CPointer<*>?): Int = checkHresult(abiIWMReaderStreamClock_3(ptr, pcnsNow))
    fun GetTime(pcnsNow: CValuesRef<*>?): Int = memScoped { GetTime(pcnsNow?.getPointer(this)) }
    fun SetTimer(cnsWhen: ULong, pvParam: CPointer<*>?, pdwTimerId: CPointer<*>?): Int = checkHresult(abiIWMReaderStreamClock_4(ptr, cnsWhen, pvParam, pdwTimerId))
    fun SetTimer(cnsWhen: ULong, pvParam: CValuesRef<*>?, pdwTimerId: CValuesRef<*>?): Int = memScoped { SetTimer(cnsWhen, pvParam?.getPointer(this), pdwTimerId?.getPointer(this)) }
    fun KillTimer(dwTimerId: UInt): Int = checkHresult(abiIWMReaderStreamClock_5(ptr, dwTimerId))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x96406bedu, 0x2b2bu, 0x11d3u, 0xb36b00c04f6108ffuL)
    }
}

interface IWMReaderStreamClockImpl {
    fun GetTime(pcnsNow: COpaquePointer?): Int
    fun SetTimer(cnsWhen: ULong, pvParam: COpaquePointer?, pdwTimerId: COpaquePointer?): Int
    fun KillTimer(dwTimerId: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x96406bedu, 0x2b2bu, 0x11d3u, 0xb36b00c04f6108ffuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x96406bedu, 0x2b2bu, 0x11d3u, 0xb36b00c04f6108ffuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMReaderStreamClockImpl).GetTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWMReaderStreamClockImpl).SetTimer(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IWMReaderStreamClockImpl).KillTimer(a0) } },
            ))
        }
    }
}

private fun abiIWMReaderTimecode_3(self: COpaquePointer?, a0: UShort, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIWMReaderTimecode_4(self: COpaquePointer?, a0: UShort, a1: UShort, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2), address(a3))

open class IWMReaderTimecode(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetTimecodeRangeCount(wStreamNum: UShort, pwRangeCount: CPointer<*>?): Int = checkHresult(abiIWMReaderTimecode_3(ptr, wStreamNum, pwRangeCount))
    fun GetTimecodeRangeCount(wStreamNum: UShort, pwRangeCount: CValuesRef<*>?): Int = memScoped { GetTimecodeRangeCount(wStreamNum, pwRangeCount?.getPointer(this)) }
    fun GetTimecodeRangeBounds(wStreamNum: UShort, wRangeNum: UShort, pStartTimecode: CPointer<*>?, pEndTimecode: CPointer<*>?): Int = checkHresult(abiIWMReaderTimecode_4(ptr, wStreamNum, wRangeNum, pStartTimecode, pEndTimecode))
    fun GetTimecodeRangeBounds(wStreamNum: UShort, wRangeNum: UShort, pStartTimecode: CValuesRef<*>?, pEndTimecode: CValuesRef<*>?): Int = memScoped { GetTimecodeRangeBounds(wStreamNum, wRangeNum, pStartTimecode?.getPointer(this), pEndTimecode?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf369e2f0u, 0xe081u, 0x4fe6u, 0x8450b810b2f410d1uL)
    }
}

interface IWMReaderTimecodeImpl {
    fun GetTimecodeRangeCount(wStreamNum: UShort, pwRangeCount: COpaquePointer?): Int
    fun GetTimecodeRangeBounds(wStreamNum: UShort, wRangeNum: UShort, pStartTimecode: COpaquePointer?, pEndTimecode: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf369e2f0u, 0xe081u, 0x4fe6u, 0x8450b810b2f410d1uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf369e2f0u, 0xe081u, 0x4fe6u, 0x8450b810b2f410d1uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: COpaquePointer? -> implemented(self) { (it as IWMReaderTimecodeImpl).GetTimecodeRangeCount(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: UShort, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IWMReaderTimecodeImpl).GetTimecodeRangeBounds(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIWMReaderTypeNegotiation_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

open class IWMReaderTypeNegotiation(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun TryOutputProps(dwOutputNum: UInt, pOutput: CPointer<*>?): Int = checkHresult(abiIWMReaderTypeNegotiation_3(ptr, dwOutputNum, pOutput))
    fun TryOutputProps(dwOutputNum: UInt, pOutput: CValuesRef<*>?): Int = memScoped { TryOutputProps(dwOutputNum, pOutput?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfdbe5592u, 0x81a1u, 0x41eau, 0x93bd735cad1adc05uL)
    }
}

interface IWMReaderTypeNegotiationImpl {
    fun TryOutputProps(dwOutputNum: UInt, pOutput: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfdbe5592u, 0x81a1u, 0x41eau, 0x93bd735cad1adc05uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xfdbe5592u, 0x81a1u, 0x41eau, 0x93bd735cad1adc05uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IWMReaderTypeNegotiationImpl).TryOutputProps(a0, a1) } },
            ))
        }
    }
}

private fun abiIWMRegisterCallback_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWMRegisterCallback_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IWMRegisterCallback(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Advise(pCallback: CPointer<*>?, pvContext: CPointer<*>?): Int = checkHresult(abiIWMRegisterCallback_3(ptr, pCallback, pvContext))
    fun Advise(pCallback: CValuesRef<*>?, pvContext: CValuesRef<*>?): Int = memScoped { Advise(pCallback?.getPointer(this), pvContext?.getPointer(this)) }
    fun Unadvise(pCallback: CPointer<*>?, pvContext: CPointer<*>?): Int = checkHresult(abiIWMRegisterCallback_4(ptr, pCallback, pvContext))
    fun Unadvise(pCallback: CValuesRef<*>?, pvContext: CValuesRef<*>?): Int = memScoped { Unadvise(pCallback?.getPointer(this), pvContext?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcf4b1f99u, 0x4de2u, 0x4e49u, 0xa363252740d99bc1uL)
    }
}

interface IWMRegisterCallbackImpl {
    fun Advise(pCallback: COpaquePointer?, pvContext: COpaquePointer?): Int
    fun Unadvise(pCallback: COpaquePointer?, pvContext: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcf4b1f99u, 0x4de2u, 0x4e49u, 0xa363252740d99bc1uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xcf4b1f99u, 0x4de2u, 0x4e49u, 0xa363252740d99bc1uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMRegisterCallbackImpl).Advise(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMRegisterCallbackImpl).Unadvise(a0, a1) } },
            ))
        }
    }
}

private fun abiIWMRegisteredDevice_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMRegisteredDevice_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMRegisteredDevice_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMRegisteredDevice_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMRegisteredDevice_7(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIWMRegisteredDevice_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWMRegisteredDevice_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWMRegisteredDevice_10(self: COpaquePointer?, a0: Int): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIWMRegisteredDevice_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMRegisteredDevice_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMRegisteredDevice_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMRegisteredDevice_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMRegisteredDevice_15(self: COpaquePointer?): Int = method(self, 15).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWMRegisteredDevice_16(self: COpaquePointer?): Int = method(self, 16).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IWMRegisteredDevice(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetDeviceSerialNumber(pSerialNumber: CPointer<*>?): Int = checkHresult(abiIWMRegisteredDevice_3(ptr, pSerialNumber))
    fun GetDeviceSerialNumber(pSerialNumber: CValuesRef<*>?): Int = memScoped { GetDeviceSerialNumber(pSerialNumber?.getPointer(this)) }
    fun GetDeviceCertificate(ppCertificate: CPointer<*>?): Int = checkHresult(abiIWMRegisteredDevice_4(ptr, ppCertificate))
    fun GetDeviceCertificate(ppCertificate: CValuesRef<*>?): Int = memScoped { GetDeviceCertificate(ppCertificate?.getPointer(this)) }
    fun GetDeviceType(pdwType: CPointer<*>?): Int = checkHresult(abiIWMRegisteredDevice_5(ptr, pdwType))
    fun GetDeviceType(pdwType: CValuesRef<*>?): Int = memScoped { GetDeviceType(pdwType?.getPointer(this)) }
    fun GetAttributeCount(pcAttributes: CPointer<*>?): Int = checkHresult(abiIWMRegisteredDevice_6(ptr, pcAttributes))
    fun GetAttributeCount(pcAttributes: CValuesRef<*>?): Int = memScoped { GetAttributeCount(pcAttributes?.getPointer(this)) }
    fun GetAttributeByIndex(dwIndex: UInt, pbstrName: CPointer<*>?, pbstrValue: CPointer<*>?): Int = checkHresult(abiIWMRegisteredDevice_7(ptr, dwIndex, pbstrName, pbstrValue))
    fun GetAttributeByIndex(dwIndex: UInt, pbstrName: CValuesRef<*>?, pbstrValue: CValuesRef<*>?): Int = memScoped { GetAttributeByIndex(dwIndex, pbstrName?.getPointer(this), pbstrValue?.getPointer(this)) }
    fun GetAttributeByName(bstrName: CPointer<*>?, pbstrValue: CPointer<*>?): Int = checkHresult(abiIWMRegisteredDevice_8(ptr, bstrName, pbstrValue))
    fun GetAttributeByName(bstrName: CValuesRef<*>?, pbstrValue: CValuesRef<*>?): Int = memScoped { GetAttributeByName(bstrName?.getPointer(this), pbstrValue?.getPointer(this)) }
    fun SetAttributeByName(bstrName: CPointer<*>?, bstrValue: CPointer<*>?): Int = checkHresult(abiIWMRegisteredDevice_9(ptr, bstrName, bstrValue))
    fun SetAttributeByName(bstrName: CValuesRef<*>?, bstrValue: CValuesRef<*>?): Int = memScoped { SetAttributeByName(bstrName?.getPointer(this), bstrValue?.getPointer(this)) }
    fun Approve(fApprove: Int): Int = checkHresult(abiIWMRegisteredDevice_10(ptr, fApprove))
    fun IsValid(pfValid: CPointer<*>?): Int = checkHresult(abiIWMRegisteredDevice_11(ptr, pfValid))
    fun IsValid(pfValid: CValuesRef<*>?): Int = memScoped { IsValid(pfValid?.getPointer(this)) }
    fun IsApproved(pfApproved: CPointer<*>?): Int = checkHresult(abiIWMRegisteredDevice_12(ptr, pfApproved))
    fun IsApproved(pfApproved: CValuesRef<*>?): Int = memScoped { IsApproved(pfApproved?.getPointer(this)) }
    fun IsWmdrmCompliant(pfCompliant: CPointer<*>?): Int = checkHresult(abiIWMRegisteredDevice_13(ptr, pfCompliant))
    fun IsWmdrmCompliant(pfCompliant: CValuesRef<*>?): Int = memScoped { IsWmdrmCompliant(pfCompliant?.getPointer(this)) }
    fun IsOpened(pfOpened: CPointer<*>?): Int = checkHresult(abiIWMRegisteredDevice_14(ptr, pfOpened))
    fun IsOpened(pfOpened: CValuesRef<*>?): Int = memScoped { IsOpened(pfOpened?.getPointer(this)) }
    fun Open(): Int = checkHresult(abiIWMRegisteredDevice_15(ptr))
    fun Close(): Int = checkHresult(abiIWMRegisteredDevice_16(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa4503becu, 0x5508u, 0x4148u, 0x97acbfa75760a70duL)
    }
}

interface IWMRegisteredDeviceImpl {
    fun GetDeviceSerialNumber(pSerialNumber: COpaquePointer?): Int
    fun GetDeviceCertificate(ppCertificate: COpaquePointer?): Int
    fun GetDeviceType(pdwType: COpaquePointer?): Int
    fun GetAttributeCount(pcAttributes: COpaquePointer?): Int
    fun GetAttributeByIndex(dwIndex: UInt, pbstrName: COpaquePointer?, pbstrValue: COpaquePointer?): Int
    fun GetAttributeByName(bstrName: COpaquePointer?, pbstrValue: COpaquePointer?): Int
    fun SetAttributeByName(bstrName: COpaquePointer?, bstrValue: COpaquePointer?): Int
    fun Approve(fApprove: Int): Int
    fun IsValid(pfValid: COpaquePointer?): Int
    fun IsApproved(pfApproved: COpaquePointer?): Int
    fun IsWmdrmCompliant(pfCompliant: COpaquePointer?): Int
    fun IsOpened(pfOpened: COpaquePointer?): Int
    fun Open(): Int
    fun Close(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa4503becu, 0x5508u, 0x4148u, 0x97acbfa75760a70duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa4503becu, 0x5508u, 0x4148u, 0x97acbfa75760a70duL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMRegisteredDeviceImpl).GetDeviceSerialNumber(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMRegisteredDeviceImpl).GetDeviceCertificate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMRegisteredDeviceImpl).GetDeviceType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMRegisteredDeviceImpl).GetAttributeCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWMRegisteredDeviceImpl).GetAttributeByIndex(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMRegisteredDeviceImpl).GetAttributeByName(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMRegisteredDeviceImpl).SetAttributeByName(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IWMRegisteredDeviceImpl).Approve(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMRegisteredDeviceImpl).IsValid(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMRegisteredDeviceImpl).IsApproved(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMRegisteredDeviceImpl).IsWmdrmCompliant(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMRegisteredDeviceImpl).IsOpened(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMRegisteredDeviceImpl).Open() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMRegisteredDeviceImpl).Close() } },
            ))
        }
    }
}

private fun abiIWMSBufferAllocator_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIWMSBufferAllocator_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

open class IWMSBufferAllocator(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun AllocateBuffer(dwMaxBufferSize: UInt, ppBuffer: CPointer<*>?): Int = checkHresult(abiIWMSBufferAllocator_3(ptr, dwMaxBufferSize, ppBuffer))
    fun AllocateBuffer(dwMaxBufferSize: UInt, ppBuffer: CValuesRef<*>?): Int = memScoped { AllocateBuffer(dwMaxBufferSize, ppBuffer?.getPointer(this)) }
    fun AllocatePageSizeBuffer(dwMaxBufferSize: UInt, ppBuffer: CPointer<*>?): Int = checkHresult(abiIWMSBufferAllocator_4(ptr, dwMaxBufferSize, ppBuffer))
    fun AllocatePageSizeBuffer(dwMaxBufferSize: UInt, ppBuffer: CValuesRef<*>?): Int = memScoped { AllocatePageSizeBuffer(dwMaxBufferSize, ppBuffer?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x61103ca4u, 0x2033u, 0x11d2u, 0x9ef1006097d2d7cfuL)
    }
}

interface IWMSBufferAllocatorImpl {
    fun AllocateBuffer(dwMaxBufferSize: UInt, ppBuffer: COpaquePointer?): Int
    fun AllocatePageSizeBuffer(dwMaxBufferSize: UInt, ppBuffer: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x61103ca4u, 0x2033u, 0x11d2u, 0x9ef1006097d2d7cfuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x61103ca4u, 0x2033u, 0x11d2u, 0x9ef1006097d2d7cfuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IWMSBufferAllocatorImpl).AllocateBuffer(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IWMSBufferAllocatorImpl).AllocatePageSizeBuffer(a0, a1) } },
            ))
        }
    }
}

private fun abiIWMSInternalAdminNetSource_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), a3)

private fun abiIWMSInternalAdminNetSource_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMSInternalAdminNetSource_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: Int, a4: Int): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), a3, a4)

private fun abiIWMSInternalAdminNetSource_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiIWMSInternalAdminNetSource_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMSInternalAdminNetSource_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMSInternalAdminNetSource_9(self: COpaquePointer?, a0: UInt): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIWMSInternalAdminNetSource_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4), address(a5))

private fun abiIWMSInternalAdminNetSource_11(self: COpaquePointer?, a0: Int, a1: UInt): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1.toInt())

private fun abiIWMSInternalAdminNetSource_12(self: COpaquePointer?, a0: UInt): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIWMSInternalAdminNetSource_13(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

open class IWMSInternalAdminNetSource(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Initialize(pSharedNamespace: CPointer<*>?, pNamespaceNode: CPointer<*>?, pNetSourceCreator: CPointer<*>?, fEmbeddedInServer: Int): Int = checkHresult(abiIWMSInternalAdminNetSource_3(ptr, pSharedNamespace, pNamespaceNode, pNetSourceCreator, fEmbeddedInServer))
    fun Initialize(pSharedNamespace: CValuesRef<*>?, pNamespaceNode: CValuesRef<*>?, pNetSourceCreator: CValuesRef<*>?, fEmbeddedInServer: Int): Int = memScoped { Initialize(pSharedNamespace?.getPointer(this), pNamespaceNode?.getPointer(this), pNetSourceCreator?.getPointer(this), fEmbeddedInServer) }
    fun GetNetSourceCreator(ppNetSourceCreator: CPointer<*>?): Int = checkHresult(abiIWMSInternalAdminNetSource_4(ptr, ppNetSourceCreator))
    fun GetNetSourceCreator(ppNetSourceCreator: CValuesRef<*>?): Int = memScoped { GetNetSourceCreator(ppNetSourceCreator?.getPointer(this)) }
    fun SetCredentials(bstrRealm: CPointer<*>?, bstrName: CPointer<*>?, bstrPassword: CPointer<*>?, fPersist: Int, fConfirmedGood: Int): Int = checkHresult(abiIWMSInternalAdminNetSource_5(ptr, bstrRealm, bstrName, bstrPassword, fPersist, fConfirmedGood))
    fun SetCredentials(bstrRealm: CValuesRef<*>?, bstrName: CValuesRef<*>?, bstrPassword: CValuesRef<*>?, fPersist: Int, fConfirmedGood: Int): Int = memScoped { SetCredentials(bstrRealm?.getPointer(this), bstrName?.getPointer(this), bstrPassword?.getPointer(this), fPersist, fConfirmedGood) }
    fun GetCredentials(bstrRealm: CPointer<*>?, pbstrName: CPointer<*>?, pbstrPassword: CPointer<*>?, pfConfirmedGood: CPointer<*>?): Int = checkHresult(abiIWMSInternalAdminNetSource_6(ptr, bstrRealm, pbstrName, pbstrPassword, pfConfirmedGood))
    fun GetCredentials(bstrRealm: CValuesRef<*>?, pbstrName: CValuesRef<*>?, pbstrPassword: CValuesRef<*>?, pfConfirmedGood: CValuesRef<*>?): Int = memScoped { GetCredentials(bstrRealm?.getPointer(this), pbstrName?.getPointer(this), pbstrPassword?.getPointer(this), pfConfirmedGood?.getPointer(this)) }
    fun DeleteCredentials(bstrRealm: CPointer<*>?): Int = checkHresult(abiIWMSInternalAdminNetSource_7(ptr, bstrRealm))
    fun DeleteCredentials(bstrRealm: CValuesRef<*>?): Int = memScoped { DeleteCredentials(bstrRealm?.getPointer(this)) }
    fun GetCredentialFlags(lpdwFlags: CPointer<*>?): Int = checkHresult(abiIWMSInternalAdminNetSource_8(ptr, lpdwFlags))
    fun GetCredentialFlags(lpdwFlags: CValuesRef<*>?): Int = memScoped { GetCredentialFlags(lpdwFlags?.getPointer(this)) }
    fun SetCredentialFlags(dwFlags: UInt): Int = checkHresult(abiIWMSInternalAdminNetSource_9(ptr, dwFlags))
    fun FindProxyForURL(bstrProtocol: CPointer<*>?, bstrHost: CPointer<*>?, pfProxyEnabled: CPointer<*>?, pbstrProxyServer: CPointer<*>?, pdwProxyPort: CPointer<*>?, pdwProxyContext: CPointer<*>?): Int = checkHresult(abiIWMSInternalAdminNetSource_10(ptr, bstrProtocol, bstrHost, pfProxyEnabled, pbstrProxyServer, pdwProxyPort, pdwProxyContext))
    fun FindProxyForURL(bstrProtocol: CValuesRef<*>?, bstrHost: CValuesRef<*>?, pfProxyEnabled: CValuesRef<*>?, pbstrProxyServer: CValuesRef<*>?, pdwProxyPort: CValuesRef<*>?, pdwProxyContext: CValuesRef<*>?): Int = memScoped { FindProxyForURL(bstrProtocol?.getPointer(this), bstrHost?.getPointer(this), pfProxyEnabled?.getPointer(this), pbstrProxyServer?.getPointer(this), pdwProxyPort?.getPointer(this), pdwProxyContext?.getPointer(this)) }
    fun RegisterProxyFailure(hrParam: Int, dwProxyContext: UInt): Int = checkHresult(abiIWMSInternalAdminNetSource_11(ptr, hrParam, dwProxyContext))
    fun ShutdownProxyContext(dwProxyContext: UInt): Int = checkHresult(abiIWMSInternalAdminNetSource_12(ptr, dwProxyContext))
    fun IsUsingIE(dwProxyContext: UInt, pfIsUsingIE: CPointer<*>?): Int = checkHresult(abiIWMSInternalAdminNetSource_13(ptr, dwProxyContext, pfIsUsingIE))
    fun IsUsingIE(dwProxyContext: UInt, pfIsUsingIE: CValuesRef<*>?): Int = memScoped { IsUsingIE(dwProxyContext, pfIsUsingIE?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8bb23e5fu, 0xd127u, 0x4afbu, 0x8d02ae5b66d54c78uL)
    }
}

interface IWMSInternalAdminNetSourceImpl {
    fun Initialize(pSharedNamespace: COpaquePointer?, pNamespaceNode: COpaquePointer?, pNetSourceCreator: COpaquePointer?, fEmbeddedInServer: Int): Int
    fun GetNetSourceCreator(ppNetSourceCreator: COpaquePointer?): Int
    fun SetCredentials(bstrRealm: COpaquePointer?, bstrName: COpaquePointer?, bstrPassword: COpaquePointer?, fPersist: Int, fConfirmedGood: Int): Int
    fun GetCredentials(bstrRealm: COpaquePointer?, pbstrName: COpaquePointer?, pbstrPassword: COpaquePointer?, pfConfirmedGood: COpaquePointer?): Int
    fun DeleteCredentials(bstrRealm: COpaquePointer?): Int
    fun GetCredentialFlags(lpdwFlags: COpaquePointer?): Int
    fun SetCredentialFlags(dwFlags: UInt): Int
    fun FindProxyForURL(bstrProtocol: COpaquePointer?, bstrHost: COpaquePointer?, pfProxyEnabled: COpaquePointer?, pbstrProxyServer: COpaquePointer?, pdwProxyPort: COpaquePointer?, pdwProxyContext: COpaquePointer?): Int
    fun RegisterProxyFailure(hrParam: Int, dwProxyContext: UInt): Int
    fun ShutdownProxyContext(dwProxyContext: UInt): Int
    fun IsUsingIE(dwProxyContext: UInt, pfIsUsingIE: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8bb23e5fu, 0xd127u, 0x4afbu, 0x8d02ae5b66d54c78uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x8bb23e5fu, 0xd127u, 0x4afbu, 0x8d02ae5b66d54c78uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: Int -> implemented(self) { (it as IWMSInternalAdminNetSourceImpl).Initialize(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMSInternalAdminNetSourceImpl).GetNetSourceCreator(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: Int, a4: Int -> implemented(self) { (it as IWMSInternalAdminNetSourceImpl).SetCredentials(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IWMSInternalAdminNetSourceImpl).GetCredentials(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMSInternalAdminNetSourceImpl).DeleteCredentials(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMSInternalAdminNetSourceImpl).GetCredentialFlags(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IWMSInternalAdminNetSourceImpl).SetCredentialFlags(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IWMSInternalAdminNetSourceImpl).FindProxyForURL(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: UInt -> implemented(self) { (it as IWMSInternalAdminNetSourceImpl).RegisterProxyFailure(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IWMSInternalAdminNetSourceImpl).ShutdownProxyContext(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IWMSInternalAdminNetSourceImpl).IsUsingIE(a0, a1) } },
            ))
        }
    }
}

private fun abiIWMSInternalAdminNetSource2_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int, a3: CPointer<*>?, a4: CPointer<*>?, a5: Int, a6: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Int, Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2, address(a3), address(a4), a5, a6)

private fun abiIWMSInternalAdminNetSource2_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?, a6: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2, address(a3), address(a4), address(a5), address(a6))

private fun abiIWMSInternalAdminNetSource2_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2)

private fun abiIWMSInternalAdminNetSource2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?, a6: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4), address(a5), address(a6))

open class IWMSInternalAdminNetSource2(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetCredentialsEx(bstrRealm: CPointer<*>?, bstrUrl: CPointer<*>?, fProxy: Int, bstrName: CPointer<*>?, bstrPassword: CPointer<*>?, fPersist: Int, fConfirmedGood: Int): Int = checkHresult(abiIWMSInternalAdminNetSource2_3(ptr, bstrRealm, bstrUrl, fProxy, bstrName, bstrPassword, fPersist, fConfirmedGood))
    fun SetCredentialsEx(bstrRealm: CValuesRef<*>?, bstrUrl: CValuesRef<*>?, fProxy: Int, bstrName: CValuesRef<*>?, bstrPassword: CValuesRef<*>?, fPersist: Int, fConfirmedGood: Int): Int = memScoped { SetCredentialsEx(bstrRealm?.getPointer(this), bstrUrl?.getPointer(this), fProxy, bstrName?.getPointer(this), bstrPassword?.getPointer(this), fPersist, fConfirmedGood) }
    fun GetCredentialsEx(bstrRealm: CPointer<*>?, bstrUrl: CPointer<*>?, fProxy: Int, pdwUrlPolicy: CPointer<*>?, pbstrName: CPointer<*>?, pbstrPassword: CPointer<*>?, pfConfirmedGood: CPointer<*>?): Int = checkHresult(abiIWMSInternalAdminNetSource2_4(ptr, bstrRealm, bstrUrl, fProxy, pdwUrlPolicy, pbstrName, pbstrPassword, pfConfirmedGood))
    fun GetCredentialsEx(bstrRealm: CValuesRef<*>?, bstrUrl: CValuesRef<*>?, fProxy: Int, pdwUrlPolicy: CValuesRef<*>?, pbstrName: CValuesRef<*>?, pbstrPassword: CValuesRef<*>?, pfConfirmedGood: CValuesRef<*>?): Int = memScoped { GetCredentialsEx(bstrRealm?.getPointer(this), bstrUrl?.getPointer(this), fProxy, pdwUrlPolicy?.getPointer(this), pbstrName?.getPointer(this), pbstrPassword?.getPointer(this), pfConfirmedGood?.getPointer(this)) }
    fun DeleteCredentialsEx(bstrRealm: CPointer<*>?, bstrUrl: CPointer<*>?, fProxy: Int): Int = checkHresult(abiIWMSInternalAdminNetSource2_5(ptr, bstrRealm, bstrUrl, fProxy))
    fun DeleteCredentialsEx(bstrRealm: CValuesRef<*>?, bstrUrl: CValuesRef<*>?, fProxy: Int): Int = memScoped { DeleteCredentialsEx(bstrRealm?.getPointer(this), bstrUrl?.getPointer(this), fProxy) }
    fun FindProxyForURLEx(bstrProtocol: CPointer<*>?, bstrHost: CPointer<*>?, bstrUrl: CPointer<*>?, pfProxyEnabled: CPointer<*>?, pbstrProxyServer: CPointer<*>?, pdwProxyPort: CPointer<*>?, pdwProxyContext: CPointer<*>?): Int = checkHresult(abiIWMSInternalAdminNetSource2_6(ptr, bstrProtocol, bstrHost, bstrUrl, pfProxyEnabled, pbstrProxyServer, pdwProxyPort, pdwProxyContext))
    fun FindProxyForURLEx(bstrProtocol: CValuesRef<*>?, bstrHost: CValuesRef<*>?, bstrUrl: CValuesRef<*>?, pfProxyEnabled: CValuesRef<*>?, pbstrProxyServer: CValuesRef<*>?, pdwProxyPort: CValuesRef<*>?, pdwProxyContext: CValuesRef<*>?): Int = memScoped { FindProxyForURLEx(bstrProtocol?.getPointer(this), bstrHost?.getPointer(this), bstrUrl?.getPointer(this), pfProxyEnabled?.getPointer(this), pbstrProxyServer?.getPointer(this), pdwProxyPort?.getPointer(this), pdwProxyContext?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe74d58c3u, 0xcf77u, 0x4b51u, 0xaf17744687c43eaeuL)
    }
}

interface IWMSInternalAdminNetSource2Impl {
    fun SetCredentialsEx(bstrRealm: COpaquePointer?, bstrUrl: COpaquePointer?, fProxy: Int, bstrName: COpaquePointer?, bstrPassword: COpaquePointer?, fPersist: Int, fConfirmedGood: Int): Int
    fun GetCredentialsEx(bstrRealm: COpaquePointer?, bstrUrl: COpaquePointer?, fProxy: Int, pdwUrlPolicy: COpaquePointer?, pbstrName: COpaquePointer?, pbstrPassword: COpaquePointer?, pfConfirmedGood: COpaquePointer?): Int
    fun DeleteCredentialsEx(bstrRealm: COpaquePointer?, bstrUrl: COpaquePointer?, fProxy: Int): Int
    fun FindProxyForURLEx(bstrProtocol: COpaquePointer?, bstrHost: COpaquePointer?, bstrUrl: COpaquePointer?, pfProxyEnabled: COpaquePointer?, pbstrProxyServer: COpaquePointer?, pdwProxyPort: COpaquePointer?, pdwProxyContext: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe74d58c3u, 0xcf77u, 0x4b51u, 0xaf17744687c43eaeuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xe74d58c3u, 0xcf77u, 0x4b51u, 0xaf17744687c43eaeuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int, a3: COpaquePointer?, a4: COpaquePointer?, a5: Int, a6: Int -> implemented(self) { (it as IWMSInternalAdminNetSource2Impl).SetCredentialsEx(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as IWMSInternalAdminNetSource2Impl).GetCredentialsEx(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int -> implemented(self) { (it as IWMSInternalAdminNetSource2Impl).DeleteCredentialsEx(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as IWMSInternalAdminNetSource2Impl).FindProxyForURLEx(a0, a1, a2, a3, a4, a5, a6) } },
            ))
        }
    }
}

private fun abiIWMSInternalAdminNetSource3_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMSInternalAdminNetSource3_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?, a6: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4), address(a5), address(a6))

private fun abiIWMSInternalAdminNetSource3_9(self: COpaquePointer?, a0: Int, a1: ULong): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, a1.toLong())

private fun abiIWMSInternalAdminNetSource3_10(self: COpaquePointer?, a0: ULong): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0.toLong())

private fun abiIWMSInternalAdminNetSource3_11(self: COpaquePointer?, a0: ULong, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0.toLong(), address(a1))

private fun abiIWMSInternalAdminNetSource3_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int, a3: CPointer<*>?, a4: CPointer<*>?, a5: Int, a6: Int, a7: Int): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long, Int, Long, Long, Int, Int, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2, address(a3), address(a4), a5, a6, a7)

private fun abiIWMSInternalAdminNetSource3_13(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int, a3: Int, a4: CPointer<*>?, a5: CPointer<*>?, a6: CPointer<*>?, a7: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long, Int, Int, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2, a3, address(a4), address(a5), address(a6), address(a7))

open class IWMSInternalAdminNetSource3(ptr: COpaquePointer) : IWMSInternalAdminNetSource2(ptr) {
    fun GetNetSourceCreator2(ppNetSourceCreator: CPointer<*>?): Int = checkHresult(abiIWMSInternalAdminNetSource3_7(ptr, ppNetSourceCreator))
    fun GetNetSourceCreator2(ppNetSourceCreator: CValuesRef<*>?): Int = memScoped { GetNetSourceCreator2(ppNetSourceCreator?.getPointer(this)) }
    fun FindProxyForURLEx2(bstrProtocol: CPointer<*>?, bstrHost: CPointer<*>?, bstrUrl: CPointer<*>?, pfProxyEnabled: CPointer<*>?, pbstrProxyServer: CPointer<*>?, pdwProxyPort: CPointer<*>?, pqwProxyContext: CPointer<*>?): Int = checkHresult(abiIWMSInternalAdminNetSource3_8(ptr, bstrProtocol, bstrHost, bstrUrl, pfProxyEnabled, pbstrProxyServer, pdwProxyPort, pqwProxyContext))
    fun FindProxyForURLEx2(bstrProtocol: CValuesRef<*>?, bstrHost: CValuesRef<*>?, bstrUrl: CValuesRef<*>?, pfProxyEnabled: CValuesRef<*>?, pbstrProxyServer: CValuesRef<*>?, pdwProxyPort: CValuesRef<*>?, pqwProxyContext: CValuesRef<*>?): Int = memScoped { FindProxyForURLEx2(bstrProtocol?.getPointer(this), bstrHost?.getPointer(this), bstrUrl?.getPointer(this), pfProxyEnabled?.getPointer(this), pbstrProxyServer?.getPointer(this), pdwProxyPort?.getPointer(this), pqwProxyContext?.getPointer(this)) }
    fun RegisterProxyFailure2(hrParam: Int, qwProxyContext: ULong): Int = checkHresult(abiIWMSInternalAdminNetSource3_9(ptr, hrParam, qwProxyContext))
    fun ShutdownProxyContext2(qwProxyContext: ULong): Int = checkHresult(abiIWMSInternalAdminNetSource3_10(ptr, qwProxyContext))
    fun IsUsingIE2(qwProxyContext: ULong, pfIsUsingIE: CPointer<*>?): Int = checkHresult(abiIWMSInternalAdminNetSource3_11(ptr, qwProxyContext, pfIsUsingIE))
    fun IsUsingIE2(qwProxyContext: ULong, pfIsUsingIE: CValuesRef<*>?): Int = memScoped { IsUsingIE2(qwProxyContext, pfIsUsingIE?.getPointer(this)) }
    fun SetCredentialsEx2(bstrRealm: CPointer<*>?, bstrUrl: CPointer<*>?, fProxy: Int, bstrName: CPointer<*>?, bstrPassword: CPointer<*>?, fPersist: Int, fConfirmedGood: Int, fClearTextAuthentication: Int): Int = checkHresult(abiIWMSInternalAdminNetSource3_12(ptr, bstrRealm, bstrUrl, fProxy, bstrName, bstrPassword, fPersist, fConfirmedGood, fClearTextAuthentication))
    fun SetCredentialsEx2(bstrRealm: CValuesRef<*>?, bstrUrl: CValuesRef<*>?, fProxy: Int, bstrName: CValuesRef<*>?, bstrPassword: CValuesRef<*>?, fPersist: Int, fConfirmedGood: Int, fClearTextAuthentication: Int): Int = memScoped { SetCredentialsEx2(bstrRealm?.getPointer(this), bstrUrl?.getPointer(this), fProxy, bstrName?.getPointer(this), bstrPassword?.getPointer(this), fPersist, fConfirmedGood, fClearTextAuthentication) }
    fun GetCredentialsEx2(bstrRealm: CPointer<*>?, bstrUrl: CPointer<*>?, fProxy: Int, fClearTextAuthentication: Int, pdwUrlPolicy: CPointer<*>?, pbstrName: CPointer<*>?, pbstrPassword: CPointer<*>?, pfConfirmedGood: CPointer<*>?): Int = checkHresult(abiIWMSInternalAdminNetSource3_13(ptr, bstrRealm, bstrUrl, fProxy, fClearTextAuthentication, pdwUrlPolicy, pbstrName, pbstrPassword, pfConfirmedGood))
    fun GetCredentialsEx2(bstrRealm: CValuesRef<*>?, bstrUrl: CValuesRef<*>?, fProxy: Int, fClearTextAuthentication: Int, pdwUrlPolicy: CValuesRef<*>?, pbstrName: CValuesRef<*>?, pbstrPassword: CValuesRef<*>?, pfConfirmedGood: CValuesRef<*>?): Int = memScoped { GetCredentialsEx2(bstrRealm?.getPointer(this), bstrUrl?.getPointer(this), fProxy, fClearTextAuthentication, pdwUrlPolicy?.getPointer(this), pbstrName?.getPointer(this), pbstrPassword?.getPointer(this), pfConfirmedGood?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6b63d08eu, 0x4590u, 0x44afu, 0x9eb357ff1e73bf80uL)
    }
}

interface IWMSInternalAdminNetSource3Impl : IWMSInternalAdminNetSource2Impl {
    fun GetNetSourceCreator2(ppNetSourceCreator: COpaquePointer?): Int
    fun FindProxyForURLEx2(bstrProtocol: COpaquePointer?, bstrHost: COpaquePointer?, bstrUrl: COpaquePointer?, pfProxyEnabled: COpaquePointer?, pbstrProxyServer: COpaquePointer?, pdwProxyPort: COpaquePointer?, pqwProxyContext: COpaquePointer?): Int
    fun RegisterProxyFailure2(hrParam: Int, qwProxyContext: ULong): Int
    fun ShutdownProxyContext2(qwProxyContext: ULong): Int
    fun IsUsingIE2(qwProxyContext: ULong, pfIsUsingIE: COpaquePointer?): Int
    fun SetCredentialsEx2(bstrRealm: COpaquePointer?, bstrUrl: COpaquePointer?, fProxy: Int, bstrName: COpaquePointer?, bstrPassword: COpaquePointer?, fPersist: Int, fConfirmedGood: Int, fClearTextAuthentication: Int): Int
    fun GetCredentialsEx2(bstrRealm: COpaquePointer?, bstrUrl: COpaquePointer?, fProxy: Int, fClearTextAuthentication: Int, pdwUrlPolicy: COpaquePointer?, pbstrName: COpaquePointer?, pbstrPassword: COpaquePointer?, pfConfirmedGood: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6b63d08eu, 0x4590u, 0x44afu, 0x9eb357ff1e73bf80uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x6b63d08eu, 0x4590u, 0x44afu, 0x9eb357ff1e73bf80uL), guidOf(0xe74d58c3u, 0xcf77u, 0x4b51u, 0xaf17744687c43eaeuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int, a3: COpaquePointer?, a4: COpaquePointer?, a5: Int, a6: Int -> implemented(self) { (it as IWMSInternalAdminNetSource3Impl).SetCredentialsEx(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as IWMSInternalAdminNetSource3Impl).GetCredentialsEx(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int -> implemented(self) { (it as IWMSInternalAdminNetSource3Impl).DeleteCredentialsEx(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as IWMSInternalAdminNetSource3Impl).FindProxyForURLEx(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMSInternalAdminNetSource3Impl).GetNetSourceCreator2(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as IWMSInternalAdminNetSource3Impl).FindProxyForURLEx2(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: ULong -> implemented(self) { (it as IWMSInternalAdminNetSource3Impl).RegisterProxyFailure2(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as IWMSInternalAdminNetSource3Impl).ShutdownProxyContext2(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as IWMSInternalAdminNetSource3Impl).IsUsingIE2(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int, a3: COpaquePointer?, a4: COpaquePointer?, a5: Int, a6: Int, a7: Int -> implemented(self) { (it as IWMSInternalAdminNetSource3Impl).SetCredentialsEx2(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int, a3: Int, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IWMSInternalAdminNetSource3Impl).GetCredentialsEx2(a0, a1, a2, a3, a4, a5, a6, a7) } },
            ))
        }
    }
}

private fun abiIWMSecureChannel_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMSecureChannel_7(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIWMSecureChannel_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMSecureChannel_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMSecureChannel_10(self: COpaquePointer?): Int = method(self, 10).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWMSecureChannel_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWMSecureChannel_12(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIWMSecureChannel_13(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIWMSecureChannel_14(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWMSecureChannel_15(self: COpaquePointer?): Int = method(self, 15).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWMSecureChannel_16(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

open class IWMSecureChannel(ptr: COpaquePointer) : IWMAuthorizer(ptr) {
    fun WMSC_AddCertificate(pCert: CPointer<*>?): Int = checkHresult(abiIWMSecureChannel_6(ptr, pCert))
    fun WMSC_AddCertificate(pCert: CValuesRef<*>?): Int = memScoped { WMSC_AddCertificate(pCert?.getPointer(this)) }
    fun WMSC_AddSignature(pbCertSig: CPointer<*>?, cbCertSig: UInt): Int = checkHresult(abiIWMSecureChannel_7(ptr, pbCertSig, cbCertSig))
    fun WMSC_AddSignature(pbCertSig: CValuesRef<*>?, cbCertSig: UInt): Int = memScoped { WMSC_AddSignature(pbCertSig?.getPointer(this), cbCertSig) }
    fun WMSC_Connect(pOtherSide: CPointer<*>?): Int = checkHresult(abiIWMSecureChannel_8(ptr, pOtherSide))
    fun WMSC_Connect(pOtherSide: CValuesRef<*>?): Int = memScoped { WMSC_Connect(pOtherSide?.getPointer(this)) }
    fun WMSC_IsConnected(pfIsConnected: CPointer<*>?): Int = checkHresult(abiIWMSecureChannel_9(ptr, pfIsConnected))
    fun WMSC_IsConnected(pfIsConnected: CValuesRef<*>?): Int = memScoped { WMSC_IsConnected(pfIsConnected?.getPointer(this)) }
    fun WMSC_Disconnect(): Int = checkHresult(abiIWMSecureChannel_10(ptr))
    fun WMSC_GetValidCertificate(ppbCertificate: CPointer<*>?, pdwSignature: CPointer<*>?): Int = checkHresult(abiIWMSecureChannel_11(ptr, ppbCertificate, pdwSignature))
    fun WMSC_GetValidCertificate(ppbCertificate: CValuesRef<*>?, pdwSignature: CValuesRef<*>?): Int = memScoped { WMSC_GetValidCertificate(ppbCertificate?.getPointer(this), pdwSignature?.getPointer(this)) }
    fun WMSC_Encrypt(pbData: CPointer<*>?, cbData: UInt): Int = checkHresult(abiIWMSecureChannel_12(ptr, pbData, cbData))
    fun WMSC_Encrypt(pbData: CValuesRef<*>?, cbData: UInt): Int = memScoped { WMSC_Encrypt(pbData?.getPointer(this), cbData) }
    fun WMSC_Decrypt(pbData: CPointer<*>?, cbData: UInt): Int = checkHresult(abiIWMSecureChannel_13(ptr, pbData, cbData))
    fun WMSC_Decrypt(pbData: CValuesRef<*>?, cbData: UInt): Int = memScoped { WMSC_Decrypt(pbData?.getPointer(this), cbData) }
    fun WMSC_Lock(): Int = checkHresult(abiIWMSecureChannel_14(ptr))
    fun WMSC_Unlock(): Int = checkHresult(abiIWMSecureChannel_15(ptr))
    fun WMSC_SetSharedData(dwCertIndex: UInt, pbSharedData: CPointer<*>?): Int = checkHresult(abiIWMSecureChannel_16(ptr, dwCertIndex, pbSharedData))
    fun WMSC_SetSharedData(dwCertIndex: UInt, pbSharedData: CValuesRef<*>?): Int = memScoped { WMSC_SetSharedData(dwCertIndex, pbSharedData?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2720598au, 0xd0f2u, 0x4189u, 0xbd1091c46ef0936fuL)
    }
}

interface IWMSecureChannelImpl : IWMAuthorizerImpl {
    fun WMSC_AddCertificate(pCert: COpaquePointer?): Int
    fun WMSC_AddSignature(pbCertSig: COpaquePointer?, cbCertSig: UInt): Int
    fun WMSC_Connect(pOtherSide: COpaquePointer?): Int
    fun WMSC_IsConnected(pfIsConnected: COpaquePointer?): Int
    fun WMSC_Disconnect(): Int
    fun WMSC_GetValidCertificate(ppbCertificate: COpaquePointer?, pdwSignature: COpaquePointer?): Int
    fun WMSC_Encrypt(pbData: COpaquePointer?, cbData: UInt): Int
    fun WMSC_Decrypt(pbData: COpaquePointer?, cbData: UInt): Int
    fun WMSC_Lock(): Int
    fun WMSC_Unlock(): Int
    fun WMSC_SetSharedData(dwCertIndex: UInt, pbSharedData: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2720598au, 0xd0f2u, 0x4189u, 0xbd1091c46ef0936fuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2720598au, 0xd0f2u, 0x4189u, 0xbd1091c46ef0936fuL), guidOf(0xd9b67d36u, 0xa9adu, 0x4eb4u, 0xbaefdb284ef5504cuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMSecureChannelImpl).GetCertCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IWMSecureChannelImpl).GetCert(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IWMSecureChannelImpl).GetSharedData(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMSecureChannelImpl).WMSC_AddCertificate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IWMSecureChannelImpl).WMSC_AddSignature(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMSecureChannelImpl).WMSC_Connect(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMSecureChannelImpl).WMSC_IsConnected(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMSecureChannelImpl).WMSC_Disconnect() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMSecureChannelImpl).WMSC_GetValidCertificate(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IWMSecureChannelImpl).WMSC_Encrypt(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IWMSecureChannelImpl).WMSC_Decrypt(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMSecureChannelImpl).WMSC_Lock() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMSecureChannelImpl).WMSC_Unlock() } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IWMSecureChannelImpl).WMSC_SetSharedData(a0, a1) } },
            ))
        }
    }
}

private fun abiIWMStatusCallback_3(self: COpaquePointer?, a0: Int, a1: Int, a2: Int, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Int, Int, Long, Long) -> Int>>()!!(address(self), a0, a1, a2, address(a3), address(a4))

open class IWMStatusCallback(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnStatus(Status: Int, hr: Int, dwType: Int, pValue: CPointer<*>?, pvContext: CPointer<*>?): Int = checkHresult(abiIWMStatusCallback_3(ptr, Status, hr, dwType, pValue, pvContext))
    fun OnStatus(Status: Int, hr: Int, dwType: Int, pValue: CValuesRef<*>?, pvContext: CValuesRef<*>?): Int = memScoped { OnStatus(Status, hr, dwType, pValue?.getPointer(this), pvContext?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6d7cdc70u, 0x9888u, 0x11d3u, 0x8edc00c04f6109cfuL)
    }
}

interface IWMStatusCallbackImpl {
    fun OnStatus(Status: Int, hr: Int, dwType: Int, pValue: COpaquePointer?, pvContext: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6d7cdc70u, 0x9888u, 0x11d3u, 0x8edc00c04f6109cfuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x6d7cdc70u, 0x9888u, 0x11d3u, 0x8edc00c04f6109cfuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: Int, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IWMStatusCallbackImpl).OnStatus(a0, a1, a2, a3, a4) } },
            ))
        }
    }
}

private fun abiIWMStreamConfig_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMStreamConfig_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMStreamConfig_5(self: COpaquePointer?, a0: UShort): Int = method(self, 5).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIWMStreamConfig_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWMStreamConfig_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMStreamConfig_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWMStreamConfig_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMStreamConfig_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMStreamConfig_11(self: COpaquePointer?, a0: UInt): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIWMStreamConfig_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMStreamConfig_13(self: COpaquePointer?, a0: UInt): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class IWMStreamConfig(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetStreamType(pguidStreamType: CPointer<*>?): Int = checkHresult(abiIWMStreamConfig_3(ptr, pguidStreamType))
    fun GetStreamType(pguidStreamType: CValuesRef<*>?): Int = memScoped { GetStreamType(pguidStreamType?.getPointer(this)) }
    fun GetStreamNumber(pwStreamNum: CPointer<*>?): Int = checkHresult(abiIWMStreamConfig_4(ptr, pwStreamNum))
    fun GetStreamNumber(pwStreamNum: CValuesRef<*>?): Int = memScoped { GetStreamNumber(pwStreamNum?.getPointer(this)) }
    fun SetStreamNumber(wStreamNum: UShort): Int = checkHresult(abiIWMStreamConfig_5(ptr, wStreamNum))
    fun GetStreamName(pwszStreamName: CPointer<*>?, pcchStreamName: CPointer<*>?): Int = checkHresult(abiIWMStreamConfig_6(ptr, pwszStreamName, pcchStreamName))
    fun GetStreamName(pwszStreamName: CValuesRef<*>?, pcchStreamName: CValuesRef<*>?): Int = memScoped { GetStreamName(pwszStreamName?.getPointer(this), pcchStreamName?.getPointer(this)) }
    fun SetStreamName(pwszStreamName: CPointer<*>?): Int = checkHresult(abiIWMStreamConfig_7(ptr, pwszStreamName))
    fun SetStreamName(pwszStreamName: CValuesRef<*>?): Int = memScoped { SetStreamName(pwszStreamName?.getPointer(this)) }
    fun GetConnectionName(pwszInputName: CPointer<*>?, pcchInputName: CPointer<*>?): Int = checkHresult(abiIWMStreamConfig_8(ptr, pwszInputName, pcchInputName))
    fun GetConnectionName(pwszInputName: CValuesRef<*>?, pcchInputName: CValuesRef<*>?): Int = memScoped { GetConnectionName(pwszInputName?.getPointer(this), pcchInputName?.getPointer(this)) }
    fun SetConnectionName(pwszInputName: CPointer<*>?): Int = checkHresult(abiIWMStreamConfig_9(ptr, pwszInputName))
    fun SetConnectionName(pwszInputName: CValuesRef<*>?): Int = memScoped { SetConnectionName(pwszInputName?.getPointer(this)) }
    fun GetBitrate(pdwBitrate: CPointer<*>?): Int = checkHresult(abiIWMStreamConfig_10(ptr, pdwBitrate))
    fun GetBitrate(pdwBitrate: CValuesRef<*>?): Int = memScoped { GetBitrate(pdwBitrate?.getPointer(this)) }
    fun SetBitrate(pdwBitrate: UInt): Int = checkHresult(abiIWMStreamConfig_11(ptr, pdwBitrate))
    fun GetBufferWindow(pmsBufferWindow: CPointer<*>?): Int = checkHresult(abiIWMStreamConfig_12(ptr, pmsBufferWindow))
    fun GetBufferWindow(pmsBufferWindow: CValuesRef<*>?): Int = memScoped { GetBufferWindow(pmsBufferWindow?.getPointer(this)) }
    fun SetBufferWindow(msBufferWindow: UInt): Int = checkHresult(abiIWMStreamConfig_13(ptr, msBufferWindow))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x96406bdcu, 0x2b2bu, 0x11d3u, 0xb36b00c04f6108ffuL)
    }
}

interface IWMStreamConfigImpl {
    fun GetStreamType(pguidStreamType: COpaquePointer?): Int
    fun GetStreamNumber(pwStreamNum: COpaquePointer?): Int
    fun SetStreamNumber(wStreamNum: UShort): Int
    fun GetStreamName(pwszStreamName: COpaquePointer?, pcchStreamName: COpaquePointer?): Int
    fun SetStreamName(pwszStreamName: COpaquePointer?): Int
    fun GetConnectionName(pwszInputName: COpaquePointer?, pcchInputName: COpaquePointer?): Int
    fun SetConnectionName(pwszInputName: COpaquePointer?): Int
    fun GetBitrate(pdwBitrate: COpaquePointer?): Int
    fun SetBitrate(pdwBitrate: UInt): Int
    fun GetBufferWindow(pmsBufferWindow: COpaquePointer?): Int
    fun SetBufferWindow(msBufferWindow: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x96406bdcu, 0x2b2bu, 0x11d3u, 0xb36b00c04f6108ffuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x96406bdcu, 0x2b2bu, 0x11d3u, 0xb36b00c04f6108ffuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMStreamConfigImpl).GetStreamType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMStreamConfigImpl).GetStreamNumber(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UShort -> implemented(self) { (it as IWMStreamConfigImpl).SetStreamNumber(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMStreamConfigImpl).GetStreamName(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMStreamConfigImpl).SetStreamName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMStreamConfigImpl).GetConnectionName(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMStreamConfigImpl).SetConnectionName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMStreamConfigImpl).GetBitrate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IWMStreamConfigImpl).SetBitrate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMStreamConfigImpl).GetBufferWindow(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IWMStreamConfigImpl).SetBufferWindow(a0) } },
            ))
        }
    }
}

private fun abiIWMStreamConfig2_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMStreamConfig2_15(self: COpaquePointer?, a0: Int): Int = method(self, 15).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIWMStreamConfig2_16(self: COpaquePointer?, a0: CValue<GUID>, a1: UShort, a2: CPointer<*>?, a3: UInt): Int = memScoped { method(self, 16).toCPointer<CFunction<(Long, Long, Int, Long, Int) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>()), a1.toInt(), address(a2), a3.toInt()) }

private fun abiIWMStreamConfig2_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMStreamConfig2_18(self: COpaquePointer?, a0: UShort, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), address(a3), address(a4))

private fun abiIWMStreamConfig2_19(self: COpaquePointer?): Int = method(self, 19).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IWMStreamConfig2(ptr: COpaquePointer) : IWMStreamConfig(ptr) {
    fun GetTransportType(pnTransportType: CPointer<*>?): Int = checkHresult(abiIWMStreamConfig2_14(ptr, pnTransportType))
    fun GetTransportType(pnTransportType: CValuesRef<*>?): Int = memScoped { GetTransportType(pnTransportType?.getPointer(this)) }
    fun SetTransportType(nTransportType: Int): Int = checkHresult(abiIWMStreamConfig2_15(ptr, nTransportType))
    fun AddDataUnitExtension(guidExtensionSystemID: CValue<GUID>, cbExtensionDataSize: UShort, pbExtensionSystemInfo: CPointer<*>?, cbExtensionSystemInfo: UInt): Int = checkHresult(abiIWMStreamConfig2_16(ptr, guidExtensionSystemID, cbExtensionDataSize, pbExtensionSystemInfo, cbExtensionSystemInfo))
    fun AddDataUnitExtension(guidExtensionSystemID: CValue<GUID>, cbExtensionDataSize: UShort, pbExtensionSystemInfo: CValuesRef<*>?, cbExtensionSystemInfo: UInt): Int = memScoped { AddDataUnitExtension(guidExtensionSystemID, cbExtensionDataSize, pbExtensionSystemInfo?.getPointer(this), cbExtensionSystemInfo) }
    fun GetDataUnitExtensionCount(pcDataUnitExtensions: CPointer<*>?): Int = checkHresult(abiIWMStreamConfig2_17(ptr, pcDataUnitExtensions))
    fun GetDataUnitExtensionCount(pcDataUnitExtensions: CValuesRef<*>?): Int = memScoped { GetDataUnitExtensionCount(pcDataUnitExtensions?.getPointer(this)) }
    fun GetDataUnitExtension(wDataUnitExtensionNumber: UShort, pguidExtensionSystemID: CPointer<*>?, pcbExtensionDataSize: CPointer<*>?, pbExtensionSystemInfo: CPointer<*>?, pcbExtensionSystemInfo: CPointer<*>?): Int = checkHresult(abiIWMStreamConfig2_18(ptr, wDataUnitExtensionNumber, pguidExtensionSystemID, pcbExtensionDataSize, pbExtensionSystemInfo, pcbExtensionSystemInfo))
    fun GetDataUnitExtension(wDataUnitExtensionNumber: UShort, pguidExtensionSystemID: CValuesRef<*>?, pcbExtensionDataSize: CValuesRef<*>?, pbExtensionSystemInfo: CValuesRef<*>?, pcbExtensionSystemInfo: CValuesRef<*>?): Int = memScoped { GetDataUnitExtension(wDataUnitExtensionNumber, pguidExtensionSystemID?.getPointer(this), pcbExtensionDataSize?.getPointer(this), pbExtensionSystemInfo?.getPointer(this), pcbExtensionSystemInfo?.getPointer(this)) }
    fun RemoveAllDataUnitExtensions(): Int = checkHresult(abiIWMStreamConfig2_19(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7688d8cbu, 0xfc0du, 0x43bdu, 0x94595a8dec200cfauL)
    }
}

interface IWMStreamConfig2Impl : IWMStreamConfigImpl {
    fun GetTransportType(pnTransportType: COpaquePointer?): Int
    fun SetTransportType(nTransportType: Int): Int
    fun GetDataUnitExtensionCount(pcDataUnitExtensions: COpaquePointer?): Int
    fun GetDataUnitExtension(wDataUnitExtensionNumber: UShort, pguidExtensionSystemID: COpaquePointer?, pcbExtensionDataSize: COpaquePointer?, pbExtensionSystemInfo: COpaquePointer?, pcbExtensionSystemInfo: COpaquePointer?): Int
    fun RemoveAllDataUnitExtensions(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7688d8cbu, 0xfc0du, 0x43bdu, 0x94595a8dec200cfauL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x7688d8cbu, 0xfc0du, 0x43bdu, 0x94595a8dec200cfauL), guidOf(0x96406bdcu, 0x2b2bu, 0x11d3u, 0xb36b00c04f6108ffuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMStreamConfig2Impl).GetStreamType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMStreamConfig2Impl).GetStreamNumber(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UShort -> implemented(self) { (it as IWMStreamConfig2Impl).SetStreamNumber(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMStreamConfig2Impl).GetStreamName(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMStreamConfig2Impl).SetStreamName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMStreamConfig2Impl).GetConnectionName(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMStreamConfig2Impl).SetConnectionName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMStreamConfig2Impl).GetBitrate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IWMStreamConfig2Impl).SetBitrate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMStreamConfig2Impl).GetBufferWindow(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IWMStreamConfig2Impl).SetBufferWindow(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMStreamConfig2Impl).GetTransportType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IWMStreamConfig2Impl).SetTransportType(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMStreamConfig2Impl).GetDataUnitExtensionCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IWMStreamConfig2Impl).GetDataUnitExtension(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMStreamConfig2Impl).RemoveAllDataUnitExtensions() } },
            ))
        }
    }
}

private fun abiIWMStreamConfig3_20(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWMStreamConfig3_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IWMStreamConfig3(ptr: COpaquePointer) : IWMStreamConfig2(ptr) {
    fun GetLanguage(pwszLanguageString: CPointer<*>?, pcchLanguageStringLength: CPointer<*>?): Int = checkHresult(abiIWMStreamConfig3_20(ptr, pwszLanguageString, pcchLanguageStringLength))
    fun GetLanguage(pwszLanguageString: CValuesRef<*>?, pcchLanguageStringLength: CValuesRef<*>?): Int = memScoped { GetLanguage(pwszLanguageString?.getPointer(this), pcchLanguageStringLength?.getPointer(this)) }
    fun SetLanguage(pwszLanguageString: CPointer<*>?): Int = checkHresult(abiIWMStreamConfig3_21(ptr, pwszLanguageString))
    fun SetLanguage(pwszLanguageString: CValuesRef<*>?): Int = memScoped { SetLanguage(pwszLanguageString?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcb164104u, 0x3aa9u, 0x45a7u, 0x9ac94daee131d6e1uL)
    }
}

interface IWMStreamConfig3Impl : IWMStreamConfig2Impl {
    fun GetLanguage(pwszLanguageString: COpaquePointer?, pcchLanguageStringLength: COpaquePointer?): Int
    fun SetLanguage(pwszLanguageString: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcb164104u, 0x3aa9u, 0x45a7u, 0x9ac94daee131d6e1uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xcb164104u, 0x3aa9u, 0x45a7u, 0x9ac94daee131d6e1uL), guidOf(0x7688d8cbu, 0xfc0du, 0x43bdu, 0x94595a8dec200cfauL), guidOf(0x96406bdcu, 0x2b2bu, 0x11d3u, 0xb36b00c04f6108ffuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMStreamConfig3Impl).GetStreamType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMStreamConfig3Impl).GetStreamNumber(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UShort -> implemented(self) { (it as IWMStreamConfig3Impl).SetStreamNumber(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMStreamConfig3Impl).GetStreamName(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMStreamConfig3Impl).SetStreamName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMStreamConfig3Impl).GetConnectionName(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMStreamConfig3Impl).SetConnectionName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMStreamConfig3Impl).GetBitrate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IWMStreamConfig3Impl).SetBitrate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMStreamConfig3Impl).GetBufferWindow(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IWMStreamConfig3Impl).SetBufferWindow(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMStreamConfig3Impl).GetTransportType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IWMStreamConfig3Impl).SetTransportType(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMStreamConfig3Impl).GetDataUnitExtensionCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IWMStreamConfig3Impl).GetDataUnitExtension(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMStreamConfig3Impl).RemoveAllDataUnitExtensions() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMStreamConfig3Impl).GetLanguage(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMStreamConfig3Impl).SetLanguage(a0) } },
            ))
        }
    }
}

private fun abiIWMStreamList_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWMStreamList_4(self: COpaquePointer?, a0: UShort): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIWMStreamList_5(self: COpaquePointer?, a0: UShort): Int = method(self, 5).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class IWMStreamList(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetStreams(pwStreamNumArray: CPointer<*>?, pcStreams: CPointer<*>?): Int = checkHresult(abiIWMStreamList_3(ptr, pwStreamNumArray, pcStreams))
    fun GetStreams(pwStreamNumArray: CValuesRef<*>?, pcStreams: CValuesRef<*>?): Int = memScoped { GetStreams(pwStreamNumArray?.getPointer(this), pcStreams?.getPointer(this)) }
    fun AddStream(wStreamNum: UShort): Int = checkHresult(abiIWMStreamList_4(ptr, wStreamNum))
    fun RemoveStream(wStreamNum: UShort): Int = checkHresult(abiIWMStreamList_5(ptr, wStreamNum))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x96406bddu, 0x2b2bu, 0x11d3u, 0xb36b00c04f6108ffuL)
    }
}

interface IWMStreamListImpl {
    fun GetStreams(pwStreamNumArray: COpaquePointer?, pcStreams: COpaquePointer?): Int
    fun AddStream(wStreamNum: UShort): Int
    fun RemoveStream(wStreamNum: UShort): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x96406bddu, 0x2b2bu, 0x11d3u, 0xb36b00c04f6108ffuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x96406bddu, 0x2b2bu, 0x11d3u, 0xb36b00c04f6108ffuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMStreamListImpl).GetStreams(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UShort -> implemented(self) { (it as IWMStreamListImpl).AddStream(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UShort -> implemented(self) { (it as IWMStreamListImpl).RemoveStream(a0) } },
            ))
        }
    }
}

private fun abiIWMStreamPrioritization_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWMStreamPrioritization_4(self: COpaquePointer?, a0: CPointer<*>?, a1: UShort): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

open class IWMStreamPrioritization(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetPriorityRecords(pRecordArray: CPointer<*>?, pcRecords: CPointer<*>?): Int = checkHresult(abiIWMStreamPrioritization_3(ptr, pRecordArray, pcRecords))
    fun GetPriorityRecords(pRecordArray: CValuesRef<*>?, pcRecords: CValuesRef<*>?): Int = memScoped { GetPriorityRecords(pRecordArray?.getPointer(this), pcRecords?.getPointer(this)) }
    fun SetPriorityRecords(pRecordArray: CPointer<*>?, cRecords: UShort): Int = checkHresult(abiIWMStreamPrioritization_4(ptr, pRecordArray, cRecords))
    fun SetPriorityRecords(pRecordArray: CValuesRef<*>?, cRecords: UShort): Int = memScoped { SetPriorityRecords(pRecordArray?.getPointer(this), cRecords) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8c1c6090u, 0xf9a8u, 0x4748u, 0x8ec3dd1108ba1e77uL)
    }
}

interface IWMStreamPrioritizationImpl {
    fun GetPriorityRecords(pRecordArray: COpaquePointer?, pcRecords: COpaquePointer?): Int
    fun SetPriorityRecords(pRecordArray: COpaquePointer?, cRecords: UShort): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8c1c6090u, 0xf9a8u, 0x4748u, 0x8ec3dd1108ba1e77uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x8c1c6090u, 0xf9a8u, 0x4748u, 0x8ec3dd1108ba1e77uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMStreamPrioritizationImpl).GetPriorityRecords(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UShort -> implemented(self) { (it as IWMStreamPrioritizationImpl).SetPriorityRecords(a0, a1) } },
            ))
        }
    }
}

private fun abiIWMSyncReader_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMSyncReader_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWMSyncReader_5(self: COpaquePointer?, a0: ULong, a1: Long): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0.toLong(), a1)

private fun abiIWMSyncReader_6(self: COpaquePointer?, a0: UShort, a1: ULong, a2: Long): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toLong(), a2)

private fun abiIWMSyncReader_7(self: COpaquePointer?, a0: UShort, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?, a6: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), address(a3), address(a4), address(a5), address(a6))

private fun abiIWMSyncReader_8(self: COpaquePointer?, a0: UShort, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIWMSyncReader_9(self: COpaquePointer?, a0: UShort, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIWMSyncReader_10(self: COpaquePointer?, a0: UShort, a1: Int): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1)

private fun abiIWMSyncReader_11(self: COpaquePointer?, a0: UShort, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIWMSyncReader_12(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), address(a3), address(a4))

private fun abiIWMSyncReader_13(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: Int, a3: CPointer<*>?, a4: UShort): Int = method(self, 13).toCPointer<CFunction<(Long, Int, Long, Int, Long, Int) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2, address(a3), a4.toInt())

private fun abiIWMSyncReader_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMSyncReader_15(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIWMSyncReader_16(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIWMSyncReader_17(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIWMSyncReader_18(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2))

private fun abiIWMSyncReader_19(self: COpaquePointer?, a0: UShort, a1: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIWMSyncReader_20(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIWMSyncReader_21(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIWMSyncReader_22(self: COpaquePointer?, a0: UShort, a1: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIWMSyncReader_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IWMSyncReader(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Open(pwszFilename: CPointer<*>?): Int = checkHresult(abiIWMSyncReader_3(ptr, pwszFilename))
    fun Open(pwszFilename: CValuesRef<*>?): Int = memScoped { Open(pwszFilename?.getPointer(this)) }
    fun Close(): Int = checkHresult(abiIWMSyncReader_4(ptr))
    fun SetRange(cnsStartTime: ULong, cnsDuration: Long): Int = checkHresult(abiIWMSyncReader_5(ptr, cnsStartTime, cnsDuration))
    fun SetRangeByFrame(wStreamNum: UShort, qwFrameNumber: ULong, cFramesToRead: Long): Int = checkHresult(abiIWMSyncReader_6(ptr, wStreamNum, qwFrameNumber, cFramesToRead))
    fun GetNextSample(wStreamNum: UShort, ppSample: CPointer<*>?, pcnsSampleTime: CPointer<*>?, pcnsDuration: CPointer<*>?, pdwFlags: CPointer<*>?, pdwOutputNum: CPointer<*>?, pwStreamNum: CPointer<*>?): Int = checkHresult(abiIWMSyncReader_7(ptr, wStreamNum, ppSample, pcnsSampleTime, pcnsDuration, pdwFlags, pdwOutputNum, pwStreamNum))
    fun GetNextSample(wStreamNum: UShort, ppSample: CValuesRef<*>?, pcnsSampleTime: CValuesRef<*>?, pcnsDuration: CValuesRef<*>?, pdwFlags: CValuesRef<*>?, pdwOutputNum: CValuesRef<*>?, pwStreamNum: CValuesRef<*>?): Int = memScoped { GetNextSample(wStreamNum, ppSample?.getPointer(this), pcnsSampleTime?.getPointer(this), pcnsDuration?.getPointer(this), pdwFlags?.getPointer(this), pdwOutputNum?.getPointer(this), pwStreamNum?.getPointer(this)) }
    fun SetStreamsSelected(cStreamCount: UShort, pwStreamNumbers: CPointer<*>?, pSelections: CPointer<*>?): Int = checkHresult(abiIWMSyncReader_8(ptr, cStreamCount, pwStreamNumbers, pSelections))
    fun SetStreamsSelected(cStreamCount: UShort, pwStreamNumbers: CValuesRef<*>?, pSelections: CValuesRef<*>?): Int = memScoped { SetStreamsSelected(cStreamCount, pwStreamNumbers?.getPointer(this), pSelections?.getPointer(this)) }
    fun GetStreamSelected(wStreamNum: UShort, pSelection: CPointer<*>?): Int = checkHresult(abiIWMSyncReader_9(ptr, wStreamNum, pSelection))
    fun GetStreamSelected(wStreamNum: UShort, pSelection: CValuesRef<*>?): Int = memScoped { GetStreamSelected(wStreamNum, pSelection?.getPointer(this)) }
    fun SetReadStreamSamples(wStreamNum: UShort, fCompressed: Int): Int = checkHresult(abiIWMSyncReader_10(ptr, wStreamNum, fCompressed))
    fun GetReadStreamSamples(wStreamNum: UShort, pfCompressed: CPointer<*>?): Int = checkHresult(abiIWMSyncReader_11(ptr, wStreamNum, pfCompressed))
    fun GetReadStreamSamples(wStreamNum: UShort, pfCompressed: CValuesRef<*>?): Int = memScoped { GetReadStreamSamples(wStreamNum, pfCompressed?.getPointer(this)) }
    fun GetOutputSetting(dwOutputNum: UInt, pszName: CPointer<*>?, pType: CPointer<*>?, pValue: CPointer<*>?, pcbLength: CPointer<*>?): Int = checkHresult(abiIWMSyncReader_12(ptr, dwOutputNum, pszName, pType, pValue, pcbLength))
    fun GetOutputSetting(dwOutputNum: UInt, pszName: CValuesRef<*>?, pType: CValuesRef<*>?, pValue: CValuesRef<*>?, pcbLength: CValuesRef<*>?): Int = memScoped { GetOutputSetting(dwOutputNum, pszName?.getPointer(this), pType?.getPointer(this), pValue?.getPointer(this), pcbLength?.getPointer(this)) }
    fun SetOutputSetting(dwOutputNum: UInt, pszName: CPointer<*>?, Type: Int, pValue: CPointer<*>?, cbLength: UShort): Int = checkHresult(abiIWMSyncReader_13(ptr, dwOutputNum, pszName, Type, pValue, cbLength))
    fun SetOutputSetting(dwOutputNum: UInt, pszName: CValuesRef<*>?, Type: Int, pValue: CValuesRef<*>?, cbLength: UShort): Int = memScoped { SetOutputSetting(dwOutputNum, pszName?.getPointer(this), Type, pValue?.getPointer(this), cbLength) }
    fun GetOutputCount(pcOutputs: CPointer<*>?): Int = checkHresult(abiIWMSyncReader_14(ptr, pcOutputs))
    fun GetOutputCount(pcOutputs: CValuesRef<*>?): Int = memScoped { GetOutputCount(pcOutputs?.getPointer(this)) }
    fun GetOutputProps(dwOutputNum: UInt, ppOutput: CPointer<*>?): Int = checkHresult(abiIWMSyncReader_15(ptr, dwOutputNum, ppOutput))
    fun GetOutputProps(dwOutputNum: UInt, ppOutput: CValuesRef<*>?): Int = memScoped { GetOutputProps(dwOutputNum, ppOutput?.getPointer(this)) }
    fun SetOutputProps(dwOutputNum: UInt, pOutput: CPointer<*>?): Int = checkHresult(abiIWMSyncReader_16(ptr, dwOutputNum, pOutput))
    fun SetOutputProps(dwOutputNum: UInt, pOutput: CValuesRef<*>?): Int = memScoped { SetOutputProps(dwOutputNum, pOutput?.getPointer(this)) }
    fun GetOutputFormatCount(dwOutputNum: UInt, pcFormats: CPointer<*>?): Int = checkHresult(abiIWMSyncReader_17(ptr, dwOutputNum, pcFormats))
    fun GetOutputFormatCount(dwOutputNum: UInt, pcFormats: CValuesRef<*>?): Int = memScoped { GetOutputFormatCount(dwOutputNum, pcFormats?.getPointer(this)) }
    fun GetOutputFormat(dwOutputNum: UInt, dwFormatNum: UInt, ppProps: CPointer<*>?): Int = checkHresult(abiIWMSyncReader_18(ptr, dwOutputNum, dwFormatNum, ppProps))
    fun GetOutputFormat(dwOutputNum: UInt, dwFormatNum: UInt, ppProps: CValuesRef<*>?): Int = memScoped { GetOutputFormat(dwOutputNum, dwFormatNum, ppProps?.getPointer(this)) }
    fun GetOutputNumberForStream(wStreamNum: UShort, pdwOutputNum: CPointer<*>?): Int = checkHresult(abiIWMSyncReader_19(ptr, wStreamNum, pdwOutputNum))
    fun GetOutputNumberForStream(wStreamNum: UShort, pdwOutputNum: CValuesRef<*>?): Int = memScoped { GetOutputNumberForStream(wStreamNum, pdwOutputNum?.getPointer(this)) }
    fun GetStreamNumberForOutput(dwOutputNum: UInt, pwStreamNum: CPointer<*>?): Int = checkHresult(abiIWMSyncReader_20(ptr, dwOutputNum, pwStreamNum))
    fun GetStreamNumberForOutput(dwOutputNum: UInt, pwStreamNum: CValuesRef<*>?): Int = memScoped { GetStreamNumberForOutput(dwOutputNum, pwStreamNum?.getPointer(this)) }
    fun GetMaxOutputSampleSize(dwOutput: UInt, pcbMax: CPointer<*>?): Int = checkHresult(abiIWMSyncReader_21(ptr, dwOutput, pcbMax))
    fun GetMaxOutputSampleSize(dwOutput: UInt, pcbMax: CValuesRef<*>?): Int = memScoped { GetMaxOutputSampleSize(dwOutput, pcbMax?.getPointer(this)) }
    fun GetMaxStreamSampleSize(wStream: UShort, pcbMax: CPointer<*>?): Int = checkHresult(abiIWMSyncReader_22(ptr, wStream, pcbMax))
    fun GetMaxStreamSampleSize(wStream: UShort, pcbMax: CValuesRef<*>?): Int = memScoped { GetMaxStreamSampleSize(wStream, pcbMax?.getPointer(this)) }
    fun OpenStream(pStream: CPointer<*>?): Int = checkHresult(abiIWMSyncReader_23(ptr, pStream))
    fun OpenStream(pStream: CValuesRef<*>?): Int = memScoped { OpenStream(pStream?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9397f121u, 0x7705u, 0x4dc9u, 0xb04998b698188414uL)
    }
}

interface IWMSyncReaderImpl {
    fun Open(pwszFilename: COpaquePointer?): Int
    fun Close(): Int
    fun SetRange(cnsStartTime: ULong, cnsDuration: Long): Int
    fun SetRangeByFrame(wStreamNum: UShort, qwFrameNumber: ULong, cFramesToRead: Long): Int
    fun GetNextSample(wStreamNum: UShort, ppSample: COpaquePointer?, pcnsSampleTime: COpaquePointer?, pcnsDuration: COpaquePointer?, pdwFlags: COpaquePointer?, pdwOutputNum: COpaquePointer?, pwStreamNum: COpaquePointer?): Int
    fun SetStreamsSelected(cStreamCount: UShort, pwStreamNumbers: COpaquePointer?, pSelections: COpaquePointer?): Int
    fun GetStreamSelected(wStreamNum: UShort, pSelection: COpaquePointer?): Int
    fun SetReadStreamSamples(wStreamNum: UShort, fCompressed: Int): Int
    fun GetReadStreamSamples(wStreamNum: UShort, pfCompressed: COpaquePointer?): Int
    fun GetOutputSetting(dwOutputNum: UInt, pszName: COpaquePointer?, pType: COpaquePointer?, pValue: COpaquePointer?, pcbLength: COpaquePointer?): Int
    fun SetOutputSetting(dwOutputNum: UInt, pszName: COpaquePointer?, Type: Int, pValue: COpaquePointer?, cbLength: UShort): Int
    fun GetOutputCount(pcOutputs: COpaquePointer?): Int
    fun GetOutputProps(dwOutputNum: UInt, ppOutput: COpaquePointer?): Int
    fun SetOutputProps(dwOutputNum: UInt, pOutput: COpaquePointer?): Int
    fun GetOutputFormatCount(dwOutputNum: UInt, pcFormats: COpaquePointer?): Int
    fun GetOutputFormat(dwOutputNum: UInt, dwFormatNum: UInt, ppProps: COpaquePointer?): Int
    fun GetOutputNumberForStream(wStreamNum: UShort, pdwOutputNum: COpaquePointer?): Int
    fun GetStreamNumberForOutput(dwOutputNum: UInt, pwStreamNum: COpaquePointer?): Int
    fun GetMaxOutputSampleSize(dwOutput: UInt, pcbMax: COpaquePointer?): Int
    fun GetMaxStreamSampleSize(wStream: UShort, pcbMax: COpaquePointer?): Int
    fun OpenStream(pStream: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9397f121u, 0x7705u, 0x4dc9u, 0xb04998b698188414uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x9397f121u, 0x7705u, 0x4dc9u, 0xb04998b698188414uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMSyncReaderImpl).Open(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMSyncReaderImpl).Close() } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Long -> implemented(self) { (it as IWMSyncReaderImpl).SetRange(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: ULong, a2: Long -> implemented(self) { (it as IWMSyncReaderImpl).SetRangeByFrame(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as IWMSyncReaderImpl).GetNextSample(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWMSyncReaderImpl).SetStreamsSelected(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: COpaquePointer? -> implemented(self) { (it as IWMSyncReaderImpl).GetStreamSelected(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: Int -> implemented(self) { (it as IWMSyncReaderImpl).SetReadStreamSamples(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: COpaquePointer? -> implemented(self) { (it as IWMSyncReaderImpl).GetReadStreamSamples(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IWMSyncReaderImpl).GetOutputSetting(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: Int, a3: COpaquePointer?, a4: UShort -> implemented(self) { (it as IWMSyncReaderImpl).SetOutputSetting(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMSyncReaderImpl).GetOutputCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IWMSyncReaderImpl).GetOutputProps(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IWMSyncReaderImpl).SetOutputProps(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IWMSyncReaderImpl).GetOutputFormatCount(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IWMSyncReaderImpl).GetOutputFormat(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: COpaquePointer? -> implemented(self) { (it as IWMSyncReaderImpl).GetOutputNumberForStream(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IWMSyncReaderImpl).GetStreamNumberForOutput(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IWMSyncReaderImpl).GetMaxOutputSampleSize(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: COpaquePointer? -> implemented(self) { (it as IWMSyncReaderImpl).GetMaxStreamSampleSize(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMSyncReaderImpl).OpenStream(a0) } },
            ))
        }
    }
}

private fun abiIWMSyncReader2_24(self: COpaquePointer?, a0: UShort, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIWMSyncReader2_25(self: COpaquePointer?, a0: UShort, a1: ULong, a2: Long, a3: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toLong(), a2, address(a3))

private fun abiIWMSyncReader2_26(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIWMSyncReader2_27(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIWMSyncReader2_28(self: COpaquePointer?, a0: UShort, a1: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIWMSyncReader2_29(self: COpaquePointer?, a0: UShort, a1: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

open class IWMSyncReader2(ptr: COpaquePointer) : IWMSyncReader(ptr) {
    fun SetRangeByTimecode(wStreamNum: UShort, pStart: CPointer<*>?, pEnd: CPointer<*>?): Int = checkHresult(abiIWMSyncReader2_24(ptr, wStreamNum, pStart, pEnd))
    fun SetRangeByTimecode(wStreamNum: UShort, pStart: CValuesRef<*>?, pEnd: CValuesRef<*>?): Int = memScoped { SetRangeByTimecode(wStreamNum, pStart?.getPointer(this), pEnd?.getPointer(this)) }
    fun SetRangeByFrameEx(wStreamNum: UShort, qwFrameNumber: ULong, cFramesToRead: Long, pcnsStartTime: CPointer<*>?): Int = checkHresult(abiIWMSyncReader2_25(ptr, wStreamNum, qwFrameNumber, cFramesToRead, pcnsStartTime))
    fun SetRangeByFrameEx(wStreamNum: UShort, qwFrameNumber: ULong, cFramesToRead: Long, pcnsStartTime: CValuesRef<*>?): Int = memScoped { SetRangeByFrameEx(wStreamNum, qwFrameNumber, cFramesToRead, pcnsStartTime?.getPointer(this)) }
    fun SetAllocateForOutput(dwOutputNum: UInt, pAllocator: CPointer<*>?): Int = checkHresult(abiIWMSyncReader2_26(ptr, dwOutputNum, pAllocator))
    fun SetAllocateForOutput(dwOutputNum: UInt, pAllocator: CValuesRef<*>?): Int = memScoped { SetAllocateForOutput(dwOutputNum, pAllocator?.getPointer(this)) }
    fun GetAllocateForOutput(dwOutputNum: UInt, ppAllocator: CPointer<*>?): Int = checkHresult(abiIWMSyncReader2_27(ptr, dwOutputNum, ppAllocator))
    fun GetAllocateForOutput(dwOutputNum: UInt, ppAllocator: CValuesRef<*>?): Int = memScoped { GetAllocateForOutput(dwOutputNum, ppAllocator?.getPointer(this)) }
    fun SetAllocateForStream(wStreamNum: UShort, pAllocator: CPointer<*>?): Int = checkHresult(abiIWMSyncReader2_28(ptr, wStreamNum, pAllocator))
    fun SetAllocateForStream(wStreamNum: UShort, pAllocator: CValuesRef<*>?): Int = memScoped { SetAllocateForStream(wStreamNum, pAllocator?.getPointer(this)) }
    fun GetAllocateForStream(dwSreamNum: UShort, ppAllocator: CPointer<*>?): Int = checkHresult(abiIWMSyncReader2_29(ptr, dwSreamNum, ppAllocator))
    fun GetAllocateForStream(dwSreamNum: UShort, ppAllocator: CValuesRef<*>?): Int = memScoped { GetAllocateForStream(dwSreamNum, ppAllocator?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfaed3d21u, 0x1b6bu, 0x4af7u, 0x8cb63e189bbc187buL)
    }
}

interface IWMSyncReader2Impl : IWMSyncReaderImpl {
    fun SetRangeByTimecode(wStreamNum: UShort, pStart: COpaquePointer?, pEnd: COpaquePointer?): Int
    fun SetRangeByFrameEx(wStreamNum: UShort, qwFrameNumber: ULong, cFramesToRead: Long, pcnsStartTime: COpaquePointer?): Int
    fun SetAllocateForOutput(dwOutputNum: UInt, pAllocator: COpaquePointer?): Int
    fun GetAllocateForOutput(dwOutputNum: UInt, ppAllocator: COpaquePointer?): Int
    fun SetAllocateForStream(wStreamNum: UShort, pAllocator: COpaquePointer?): Int
    fun GetAllocateForStream(dwSreamNum: UShort, ppAllocator: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfaed3d21u, 0x1b6bu, 0x4af7u, 0x8cb63e189bbc187buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xfaed3d21u, 0x1b6bu, 0x4af7u, 0x8cb63e189bbc187buL), guidOf(0x9397f121u, 0x7705u, 0x4dc9u, 0xb04998b698188414uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMSyncReader2Impl).Open(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMSyncReader2Impl).Close() } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Long -> implemented(self) { (it as IWMSyncReader2Impl).SetRange(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: ULong, a2: Long -> implemented(self) { (it as IWMSyncReader2Impl).SetRangeByFrame(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as IWMSyncReader2Impl).GetNextSample(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWMSyncReader2Impl).SetStreamsSelected(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: COpaquePointer? -> implemented(self) { (it as IWMSyncReader2Impl).GetStreamSelected(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: Int -> implemented(self) { (it as IWMSyncReader2Impl).SetReadStreamSamples(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: COpaquePointer? -> implemented(self) { (it as IWMSyncReader2Impl).GetReadStreamSamples(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IWMSyncReader2Impl).GetOutputSetting(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: Int, a3: COpaquePointer?, a4: UShort -> implemented(self) { (it as IWMSyncReader2Impl).SetOutputSetting(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMSyncReader2Impl).GetOutputCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IWMSyncReader2Impl).GetOutputProps(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IWMSyncReader2Impl).SetOutputProps(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IWMSyncReader2Impl).GetOutputFormatCount(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IWMSyncReader2Impl).GetOutputFormat(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: COpaquePointer? -> implemented(self) { (it as IWMSyncReader2Impl).GetOutputNumberForStream(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IWMSyncReader2Impl).GetStreamNumberForOutput(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IWMSyncReader2Impl).GetMaxOutputSampleSize(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: COpaquePointer? -> implemented(self) { (it as IWMSyncReader2Impl).GetMaxStreamSampleSize(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMSyncReader2Impl).OpenStream(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWMSyncReader2Impl).SetRangeByTimecode(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: ULong, a2: Long, a3: COpaquePointer? -> implemented(self) { (it as IWMSyncReader2Impl).SetRangeByFrameEx(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IWMSyncReader2Impl).SetAllocateForOutput(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IWMSyncReader2Impl).GetAllocateForOutput(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: COpaquePointer? -> implemented(self) { (it as IWMSyncReader2Impl).SetAllocateForStream(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: COpaquePointer? -> implemented(self) { (it as IWMSyncReader2Impl).GetAllocateForStream(a0, a1) } },
            ))
        }
    }
}

private fun abiIWMVideoMediaProps_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMVideoMediaProps_7(self: COpaquePointer?, a0: Long): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIWMVideoMediaProps_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMVideoMediaProps_9(self: COpaquePointer?, a0: UInt): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class IWMVideoMediaProps(ptr: COpaquePointer) : IWMMediaProps(ptr) {
    fun GetMaxKeyFrameSpacing(pllTime: CPointer<*>?): Int = checkHresult(abiIWMVideoMediaProps_6(ptr, pllTime))
    fun GetMaxKeyFrameSpacing(pllTime: CValuesRef<*>?): Int = memScoped { GetMaxKeyFrameSpacing(pllTime?.getPointer(this)) }
    fun SetMaxKeyFrameSpacing(llTime: Long): Int = checkHresult(abiIWMVideoMediaProps_7(ptr, llTime))
    fun GetQuality(pdwQuality: CPointer<*>?): Int = checkHresult(abiIWMVideoMediaProps_8(ptr, pdwQuality))
    fun GetQuality(pdwQuality: CValuesRef<*>?): Int = memScoped { GetQuality(pdwQuality?.getPointer(this)) }
    fun SetQuality(dwQuality: UInt): Int = checkHresult(abiIWMVideoMediaProps_9(ptr, dwQuality))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x96406bcfu, 0x2b2bu, 0x11d3u, 0xb36b00c04f6108ffuL)
    }
}

interface IWMVideoMediaPropsImpl : IWMMediaPropsImpl {
    fun GetMaxKeyFrameSpacing(pllTime: COpaquePointer?): Int
    fun SetMaxKeyFrameSpacing(llTime: Long): Int
    fun GetQuality(pdwQuality: COpaquePointer?): Int
    fun SetQuality(dwQuality: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x96406bcfu, 0x2b2bu, 0x11d3u, 0xb36b00c04f6108ffuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x96406bcfu, 0x2b2bu, 0x11d3u, 0xb36b00c04f6108ffuL), guidOf(0x96406bceu, 0x2b2bu, 0x11d3u, 0xb36b00c04f6108ffuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMVideoMediaPropsImpl).GetType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMVideoMediaPropsImpl).GetMediaType(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMVideoMediaPropsImpl).SetMediaType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMVideoMediaPropsImpl).GetMaxKeyFrameSpacing(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Long -> implemented(self) { (it as IWMVideoMediaPropsImpl).SetMaxKeyFrameSpacing(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMVideoMediaPropsImpl).GetQuality(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IWMVideoMediaPropsImpl).SetQuality(a0) } },
            ))
        }
    }
}

private fun abiIWMWatermarkInfo_3(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIWMWatermarkInfo_4(self: COpaquePointer?, a0: Int, a1: UInt, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1.toInt(), address(a2))

open class IWMWatermarkInfo(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetWatermarkEntryCount(wmetType: Int, pdwCount: CPointer<*>?): Int = checkHresult(abiIWMWatermarkInfo_3(ptr, wmetType, pdwCount))
    fun GetWatermarkEntryCount(wmetType: Int, pdwCount: CValuesRef<*>?): Int = memScoped { GetWatermarkEntryCount(wmetType, pdwCount?.getPointer(this)) }
    fun GetWatermarkEntry(wmetType: Int, dwEntryNum: UInt, pEntry: CPointer<*>?): Int = checkHresult(abiIWMWatermarkInfo_4(ptr, wmetType, dwEntryNum, pEntry))
    fun GetWatermarkEntry(wmetType: Int, dwEntryNum: UInt, pEntry: CValuesRef<*>?): Int = memScoped { GetWatermarkEntry(wmetType, dwEntryNum, pEntry?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6f497062u, 0xf2e2u, 0x4624u, 0x8ea79dd40d81fc8duL)
    }
}

interface IWMWatermarkInfoImpl {
    fun GetWatermarkEntryCount(wmetType: Int, pdwCount: COpaquePointer?): Int
    fun GetWatermarkEntry(wmetType: Int, dwEntryNum: UInt, pEntry: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6f497062u, 0xf2e2u, 0x4624u, 0x8ea79dd40d81fc8duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x6f497062u, 0xf2e2u, 0x4624u, 0x8ea79dd40d81fc8duL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IWMWatermarkInfoImpl).GetWatermarkEntryCount(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IWMWatermarkInfoImpl).GetWatermarkEntry(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIWMWriter_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMWriter_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMWriter_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMWriter_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMWriter_7(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIWMWriter_8(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIWMWriter_9(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIWMWriter_10(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2))

private fun abiIWMWriter_11(self: COpaquePointer?): Int = method(self, 11).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWMWriter_12(self: COpaquePointer?): Int = method(self, 12).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWMWriter_13(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIWMWriter_14(self: COpaquePointer?, a0: UInt, a1: ULong, a2: UInt, a3: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toLong(), a2.toInt(), address(a3))

private fun abiIWMWriter_15(self: COpaquePointer?): Int = method(self, 15).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IWMWriter(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetProfileByID(guidProfile: CPointer<*>?): Int = checkHresult(abiIWMWriter_3(ptr, guidProfile))
    fun SetProfileByID(guidProfile: CValuesRef<*>?): Int = memScoped { SetProfileByID(guidProfile?.getPointer(this)) }
    fun SetProfile(pProfile: CPointer<*>?): Int = checkHresult(abiIWMWriter_4(ptr, pProfile))
    fun SetProfile(pProfile: CValuesRef<*>?): Int = memScoped { SetProfile(pProfile?.getPointer(this)) }
    fun SetOutputFilename(pwszFilename: CPointer<*>?): Int = checkHresult(abiIWMWriter_5(ptr, pwszFilename))
    fun SetOutputFilename(pwszFilename: CValuesRef<*>?): Int = memScoped { SetOutputFilename(pwszFilename?.getPointer(this)) }
    fun GetInputCount(pcInputs: CPointer<*>?): Int = checkHresult(abiIWMWriter_6(ptr, pcInputs))
    fun GetInputCount(pcInputs: CValuesRef<*>?): Int = memScoped { GetInputCount(pcInputs?.getPointer(this)) }
    fun GetInputProps(dwInputNum: UInt, ppInput: CPointer<*>?): Int = checkHresult(abiIWMWriter_7(ptr, dwInputNum, ppInput))
    fun GetInputProps(dwInputNum: UInt, ppInput: CValuesRef<*>?): Int = memScoped { GetInputProps(dwInputNum, ppInput?.getPointer(this)) }
    fun SetInputProps(dwInputNum: UInt, pInput: CPointer<*>?): Int = checkHresult(abiIWMWriter_8(ptr, dwInputNum, pInput))
    fun SetInputProps(dwInputNum: UInt, pInput: CValuesRef<*>?): Int = memScoped { SetInputProps(dwInputNum, pInput?.getPointer(this)) }
    fun GetInputFormatCount(dwInputNumber: UInt, pcFormats: CPointer<*>?): Int = checkHresult(abiIWMWriter_9(ptr, dwInputNumber, pcFormats))
    fun GetInputFormatCount(dwInputNumber: UInt, pcFormats: CValuesRef<*>?): Int = memScoped { GetInputFormatCount(dwInputNumber, pcFormats?.getPointer(this)) }
    fun GetInputFormat(dwInputNumber: UInt, dwFormatNumber: UInt, pProps: CPointer<*>?): Int = checkHresult(abiIWMWriter_10(ptr, dwInputNumber, dwFormatNumber, pProps))
    fun GetInputFormat(dwInputNumber: UInt, dwFormatNumber: UInt, pProps: CValuesRef<*>?): Int = memScoped { GetInputFormat(dwInputNumber, dwFormatNumber, pProps?.getPointer(this)) }
    fun BeginWriting(): Int = checkHresult(abiIWMWriter_11(ptr))
    fun EndWriting(): Int = checkHresult(abiIWMWriter_12(ptr))
    fun AllocateSample(dwSampleSize: UInt, ppSample: CPointer<*>?): Int = checkHresult(abiIWMWriter_13(ptr, dwSampleSize, ppSample))
    fun AllocateSample(dwSampleSize: UInt, ppSample: CValuesRef<*>?): Int = memScoped { AllocateSample(dwSampleSize, ppSample?.getPointer(this)) }
    fun WriteSample(dwInputNum: UInt, cnsSampleTime: ULong, dwFlags: UInt, pSample: CPointer<*>?): Int = checkHresult(abiIWMWriter_14(ptr, dwInputNum, cnsSampleTime, dwFlags, pSample))
    fun WriteSample(dwInputNum: UInt, cnsSampleTime: ULong, dwFlags: UInt, pSample: CValuesRef<*>?): Int = memScoped { WriteSample(dwInputNum, cnsSampleTime, dwFlags, pSample?.getPointer(this)) }
    fun Flush(): Int = checkHresult(abiIWMWriter_15(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x96406bd4u, 0x2b2bu, 0x11d3u, 0xb36b00c04f6108ffuL)
    }
}

interface IWMWriterImpl {
    fun SetProfileByID(guidProfile: COpaquePointer?): Int
    fun SetProfile(pProfile: COpaquePointer?): Int
    fun SetOutputFilename(pwszFilename: COpaquePointer?): Int
    fun GetInputCount(pcInputs: COpaquePointer?): Int
    fun GetInputProps(dwInputNum: UInt, ppInput: COpaquePointer?): Int
    fun SetInputProps(dwInputNum: UInt, pInput: COpaquePointer?): Int
    fun GetInputFormatCount(dwInputNumber: UInt, pcFormats: COpaquePointer?): Int
    fun GetInputFormat(dwInputNumber: UInt, dwFormatNumber: UInt, pProps: COpaquePointer?): Int
    fun BeginWriting(): Int
    fun EndWriting(): Int
    fun AllocateSample(dwSampleSize: UInt, ppSample: COpaquePointer?): Int
    fun WriteSample(dwInputNum: UInt, cnsSampleTime: ULong, dwFlags: UInt, pSample: COpaquePointer?): Int
    fun Flush(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x96406bd4u, 0x2b2bu, 0x11d3u, 0xb36b00c04f6108ffuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x96406bd4u, 0x2b2bu, 0x11d3u, 0xb36b00c04f6108ffuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMWriterImpl).SetProfileByID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMWriterImpl).SetProfile(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMWriterImpl).SetOutputFilename(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMWriterImpl).GetInputCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IWMWriterImpl).GetInputProps(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IWMWriterImpl).SetInputProps(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IWMWriterImpl).GetInputFormatCount(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IWMWriterImpl).GetInputFormat(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMWriterImpl).BeginWriting() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMWriterImpl).EndWriting() } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IWMWriterImpl).AllocateSample(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: ULong, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IWMWriterImpl).WriteSample(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMWriterImpl).Flush() } },
            ))
        }
    }
}

private fun abiIWMWriterAdvanced_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMWriterAdvanced_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIWMWriterAdvanced_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMWriterAdvanced_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMWriterAdvanced_7(self: COpaquePointer?, a0: UShort, a1: ULong, a2: UInt, a3: ULong, a4: UInt, a5: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long, Int, Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toLong(), a2.toInt(), a3.toLong(), a4.toInt(), address(a5))

private fun abiIWMWriterAdvanced_8(self: COpaquePointer?, a0: Int): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIWMWriterAdvanced_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMWriterAdvanced_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMWriterAdvanced_11(self: COpaquePointer?, a0: UShort, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIWMWriterAdvanced_12(self: COpaquePointer?, a0: UInt): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIWMWriterAdvanced_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IWMWriterAdvanced(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetSinkCount(pcSinks: CPointer<*>?): Int = checkHresult(abiIWMWriterAdvanced_3(ptr, pcSinks))
    fun GetSinkCount(pcSinks: CValuesRef<*>?): Int = memScoped { GetSinkCount(pcSinks?.getPointer(this)) }
    fun GetSink(dwSinkNum: UInt, ppSink: CPointer<*>?): Int = checkHresult(abiIWMWriterAdvanced_4(ptr, dwSinkNum, ppSink))
    fun GetSink(dwSinkNum: UInt, ppSink: CValuesRef<*>?): Int = memScoped { GetSink(dwSinkNum, ppSink?.getPointer(this)) }
    fun AddSink(pSink: CPointer<*>?): Int = checkHresult(abiIWMWriterAdvanced_5(ptr, pSink))
    fun AddSink(pSink: CValuesRef<*>?): Int = memScoped { AddSink(pSink?.getPointer(this)) }
    fun RemoveSink(pSink: CPointer<*>?): Int = checkHresult(abiIWMWriterAdvanced_6(ptr, pSink))
    fun RemoveSink(pSink: CValuesRef<*>?): Int = memScoped { RemoveSink(pSink?.getPointer(this)) }
    fun WriteStreamSample(wStreamNum: UShort, cnsSampleTime: ULong, msSampleSendTime: UInt, cnsSampleDuration: ULong, dwFlags: UInt, pSample: CPointer<*>?): Int = checkHresult(abiIWMWriterAdvanced_7(ptr, wStreamNum, cnsSampleTime, msSampleSendTime, cnsSampleDuration, dwFlags, pSample))
    fun WriteStreamSample(wStreamNum: UShort, cnsSampleTime: ULong, msSampleSendTime: UInt, cnsSampleDuration: ULong, dwFlags: UInt, pSample: CValuesRef<*>?): Int = memScoped { WriteStreamSample(wStreamNum, cnsSampleTime, msSampleSendTime, cnsSampleDuration, dwFlags, pSample?.getPointer(this)) }
    fun SetLiveSource(fIsLiveSource: Int): Int = checkHresult(abiIWMWriterAdvanced_8(ptr, fIsLiveSource))
    fun IsRealTime(pfRealTime: CPointer<*>?): Int = checkHresult(abiIWMWriterAdvanced_9(ptr, pfRealTime))
    fun IsRealTime(pfRealTime: CValuesRef<*>?): Int = memScoped { IsRealTime(pfRealTime?.getPointer(this)) }
    fun GetWriterTime(pcnsCurrentTime: CPointer<*>?): Int = checkHresult(abiIWMWriterAdvanced_10(ptr, pcnsCurrentTime))
    fun GetWriterTime(pcnsCurrentTime: CValuesRef<*>?): Int = memScoped { GetWriterTime(pcnsCurrentTime?.getPointer(this)) }
    fun GetStatistics(wStreamNum: UShort, pStats: CPointer<*>?): Int = checkHresult(abiIWMWriterAdvanced_11(ptr, wStreamNum, pStats))
    fun GetStatistics(wStreamNum: UShort, pStats: CValuesRef<*>?): Int = memScoped { GetStatistics(wStreamNum, pStats?.getPointer(this)) }
    fun SetSyncTolerance(msWindow: UInt): Int = checkHresult(abiIWMWriterAdvanced_12(ptr, msWindow))
    fun GetSyncTolerance(pmsWindow: CPointer<*>?): Int = checkHresult(abiIWMWriterAdvanced_13(ptr, pmsWindow))
    fun GetSyncTolerance(pmsWindow: CValuesRef<*>?): Int = memScoped { GetSyncTolerance(pmsWindow?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x96406be3u, 0x2b2bu, 0x11d3u, 0xb36b00c04f6108ffuL)
    }
}

interface IWMWriterAdvancedImpl {
    fun GetSinkCount(pcSinks: COpaquePointer?): Int
    fun GetSink(dwSinkNum: UInt, ppSink: COpaquePointer?): Int
    fun AddSink(pSink: COpaquePointer?): Int
    fun RemoveSink(pSink: COpaquePointer?): Int
    fun WriteStreamSample(wStreamNum: UShort, cnsSampleTime: ULong, msSampleSendTime: UInt, cnsSampleDuration: ULong, dwFlags: UInt, pSample: COpaquePointer?): Int
    fun SetLiveSource(fIsLiveSource: Int): Int
    fun IsRealTime(pfRealTime: COpaquePointer?): Int
    fun GetWriterTime(pcnsCurrentTime: COpaquePointer?): Int
    fun GetStatistics(wStreamNum: UShort, pStats: COpaquePointer?): Int
    fun SetSyncTolerance(msWindow: UInt): Int
    fun GetSyncTolerance(pmsWindow: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x96406be3u, 0x2b2bu, 0x11d3u, 0xb36b00c04f6108ffuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x96406be3u, 0x2b2bu, 0x11d3u, 0xb36b00c04f6108ffuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMWriterAdvancedImpl).GetSinkCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IWMWriterAdvancedImpl).GetSink(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMWriterAdvancedImpl).AddSink(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMWriterAdvancedImpl).RemoveSink(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: ULong, a2: UInt, a3: ULong, a4: UInt, a5: COpaquePointer? -> implemented(self) { (it as IWMWriterAdvancedImpl).WriteStreamSample(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IWMWriterAdvancedImpl).SetLiveSource(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMWriterAdvancedImpl).IsRealTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMWriterAdvancedImpl).GetWriterTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: COpaquePointer? -> implemented(self) { (it as IWMWriterAdvancedImpl).GetStatistics(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IWMWriterAdvancedImpl).SetSyncTolerance(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMWriterAdvancedImpl).GetSyncTolerance(a0) } },
            ))
        }
    }
}

private fun abiIWMWriterAdvanced2_14(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), address(a3), address(a4))

private fun abiIWMWriterAdvanced2_15(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: Int, a3: CPointer<*>?, a4: UShort): Int = method(self, 15).toCPointer<CFunction<(Long, Int, Long, Int, Long, Int) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2, address(a3), a4.toInt())

open class IWMWriterAdvanced2(ptr: COpaquePointer) : IWMWriterAdvanced(ptr) {
    fun GetInputSetting(dwInputNum: UInt, pszName: CPointer<*>?, pType: CPointer<*>?, pValue: CPointer<*>?, pcbLength: CPointer<*>?): Int = checkHresult(abiIWMWriterAdvanced2_14(ptr, dwInputNum, pszName, pType, pValue, pcbLength))
    fun GetInputSetting(dwInputNum: UInt, pszName: CValuesRef<*>?, pType: CValuesRef<*>?, pValue: CValuesRef<*>?, pcbLength: CValuesRef<*>?): Int = memScoped { GetInputSetting(dwInputNum, pszName?.getPointer(this), pType?.getPointer(this), pValue?.getPointer(this), pcbLength?.getPointer(this)) }
    fun SetInputSetting(dwInputNum: UInt, pszName: CPointer<*>?, Type: Int, pValue: CPointer<*>?, cbLength: UShort): Int = checkHresult(abiIWMWriterAdvanced2_15(ptr, dwInputNum, pszName, Type, pValue, cbLength))
    fun SetInputSetting(dwInputNum: UInt, pszName: CValuesRef<*>?, Type: Int, pValue: CValuesRef<*>?, cbLength: UShort): Int = memScoped { SetInputSetting(dwInputNum, pszName?.getPointer(this), Type, pValue?.getPointer(this), cbLength) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x962dc1ecu, 0xc046u, 0x4db8u, 0x9cc726ceae500817uL)
    }
}

interface IWMWriterAdvanced2Impl : IWMWriterAdvancedImpl {
    fun GetInputSetting(dwInputNum: UInt, pszName: COpaquePointer?, pType: COpaquePointer?, pValue: COpaquePointer?, pcbLength: COpaquePointer?): Int
    fun SetInputSetting(dwInputNum: UInt, pszName: COpaquePointer?, Type: Int, pValue: COpaquePointer?, cbLength: UShort): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x962dc1ecu, 0xc046u, 0x4db8u, 0x9cc726ceae500817uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x962dc1ecu, 0xc046u, 0x4db8u, 0x9cc726ceae500817uL), guidOf(0x96406be3u, 0x2b2bu, 0x11d3u, 0xb36b00c04f6108ffuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMWriterAdvanced2Impl).GetSinkCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IWMWriterAdvanced2Impl).GetSink(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMWriterAdvanced2Impl).AddSink(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMWriterAdvanced2Impl).RemoveSink(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: ULong, a2: UInt, a3: ULong, a4: UInt, a5: COpaquePointer? -> implemented(self) { (it as IWMWriterAdvanced2Impl).WriteStreamSample(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IWMWriterAdvanced2Impl).SetLiveSource(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMWriterAdvanced2Impl).IsRealTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMWriterAdvanced2Impl).GetWriterTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: COpaquePointer? -> implemented(self) { (it as IWMWriterAdvanced2Impl).GetStatistics(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IWMWriterAdvanced2Impl).SetSyncTolerance(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMWriterAdvanced2Impl).GetSyncTolerance(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IWMWriterAdvanced2Impl).GetInputSetting(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: Int, a3: COpaquePointer?, a4: UShort -> implemented(self) { (it as IWMWriterAdvanced2Impl).SetInputSetting(a0, a1, a2, a3, a4) } },
            ))
        }
    }
}

private fun abiIWMWriterAdvanced3_16(self: COpaquePointer?, a0: UShort, a1: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIWMWriterAdvanced3_17(self: COpaquePointer?): Int = method(self, 17).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IWMWriterAdvanced3(ptr: COpaquePointer) : IWMWriterAdvanced2(ptr) {
    fun GetStatisticsEx(wStreamNum: UShort, pStats: CPointer<*>?): Int = checkHresult(abiIWMWriterAdvanced3_16(ptr, wStreamNum, pStats))
    fun GetStatisticsEx(wStreamNum: UShort, pStats: CValuesRef<*>?): Int = memScoped { GetStatisticsEx(wStreamNum, pStats?.getPointer(this)) }
    fun SetNonBlocking(): Int = checkHresult(abiIWMWriterAdvanced3_17(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2cd6492du, 0x7c37u, 0x4e76u, 0x9d3b59261183a22euL)
    }
}

interface IWMWriterAdvanced3Impl : IWMWriterAdvanced2Impl {
    fun GetStatisticsEx(wStreamNum: UShort, pStats: COpaquePointer?): Int
    fun SetNonBlocking(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2cd6492du, 0x7c37u, 0x4e76u, 0x9d3b59261183a22euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2cd6492du, 0x7c37u, 0x4e76u, 0x9d3b59261183a22euL), guidOf(0x962dc1ecu, 0xc046u, 0x4db8u, 0x9cc726ceae500817uL), guidOf(0x96406be3u, 0x2b2bu, 0x11d3u, 0xb36b00c04f6108ffuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMWriterAdvanced3Impl).GetSinkCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IWMWriterAdvanced3Impl).GetSink(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMWriterAdvanced3Impl).AddSink(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMWriterAdvanced3Impl).RemoveSink(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: ULong, a2: UInt, a3: ULong, a4: UInt, a5: COpaquePointer? -> implemented(self) { (it as IWMWriterAdvanced3Impl).WriteStreamSample(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IWMWriterAdvanced3Impl).SetLiveSource(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMWriterAdvanced3Impl).IsRealTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMWriterAdvanced3Impl).GetWriterTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: COpaquePointer? -> implemented(self) { (it as IWMWriterAdvanced3Impl).GetStatistics(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IWMWriterAdvanced3Impl).SetSyncTolerance(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMWriterAdvanced3Impl).GetSyncTolerance(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IWMWriterAdvanced3Impl).GetInputSetting(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: Int, a3: COpaquePointer?, a4: UShort -> implemented(self) { (it as IWMWriterAdvanced3Impl).SetInputSetting(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: COpaquePointer? -> implemented(self) { (it as IWMWriterAdvanced3Impl).GetStatisticsEx(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMWriterAdvanced3Impl).SetNonBlocking() } },
            ))
        }
    }
}

private fun abiIWMWriterFileSink_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IWMWriterFileSink(ptr: COpaquePointer) : IWMWriterSink(ptr) {
    fun Open(pwszFilename: CPointer<*>?): Int = checkHresult(abiIWMWriterFileSink_8(ptr, pwszFilename))
    fun Open(pwszFilename: CValuesRef<*>?): Int = memScoped { Open(pwszFilename?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x96406be5u, 0x2b2bu, 0x11d3u, 0xb36b00c04f6108ffuL)
    }
}

interface IWMWriterFileSinkImpl : IWMWriterSinkImpl {
    fun Open(pwszFilename: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x96406be5u, 0x2b2bu, 0x11d3u, 0xb36b00c04f6108ffuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x96406be5u, 0x2b2bu, 0x11d3u, 0xb36b00c04f6108ffuL), guidOf(0x96406be4u, 0x2b2bu, 0x11d3u, 0xb36b00c04f6108ffuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMWriterFileSinkImpl).OnHeader(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMWriterFileSinkImpl).IsRealTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IWMWriterFileSinkImpl).AllocateDataUnit(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMWriterFileSinkImpl).OnDataUnit(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMWriterFileSinkImpl).OnEndWriting() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMWriterFileSinkImpl).Open(a0) } },
            ))
        }
    }
}

private fun abiIWMWriterFileSink2_9(self: COpaquePointer?, a0: ULong): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0.toLong())

private fun abiIWMWriterFileSink2_10(self: COpaquePointer?, a0: ULong): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0.toLong())

private fun abiIWMWriterFileSink2_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMWriterFileSink2_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMWriterFileSink2_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMWriterFileSink2_14(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWMWriterFileSink2_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IWMWriterFileSink2(ptr: COpaquePointer) : IWMWriterFileSink(ptr) {
    fun Start(cnsStartTime: ULong): Int = checkHresult(abiIWMWriterFileSink2_9(ptr, cnsStartTime))
    fun Stop(cnsStopTime: ULong): Int = checkHresult(abiIWMWriterFileSink2_10(ptr, cnsStopTime))
    fun IsStopped(pfStopped: CPointer<*>?): Int = checkHresult(abiIWMWriterFileSink2_11(ptr, pfStopped))
    fun IsStopped(pfStopped: CValuesRef<*>?): Int = memScoped { IsStopped(pfStopped?.getPointer(this)) }
    fun GetFileDuration(pcnsDuration: CPointer<*>?): Int = checkHresult(abiIWMWriterFileSink2_12(ptr, pcnsDuration))
    fun GetFileDuration(pcnsDuration: CValuesRef<*>?): Int = memScoped { GetFileDuration(pcnsDuration?.getPointer(this)) }
    fun GetFileSize(pcbFile: CPointer<*>?): Int = checkHresult(abiIWMWriterFileSink2_13(ptr, pcbFile))
    fun GetFileSize(pcbFile: CValuesRef<*>?): Int = memScoped { GetFileSize(pcbFile?.getPointer(this)) }
    fun Close(): Int = checkHresult(abiIWMWriterFileSink2_14(ptr))
    fun IsClosed(pfClosed: CPointer<*>?): Int = checkHresult(abiIWMWriterFileSink2_15(ptr, pfClosed))
    fun IsClosed(pfClosed: CValuesRef<*>?): Int = memScoped { IsClosed(pfClosed?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x14282ba7u, 0x4aefu, 0x4205u, 0x8ce5c229035a05bcuL)
    }
}

interface IWMWriterFileSink2Impl : IWMWriterFileSinkImpl {
    fun Start(cnsStartTime: ULong): Int
    fun Stop(cnsStopTime: ULong): Int
    fun IsStopped(pfStopped: COpaquePointer?): Int
    fun GetFileDuration(pcnsDuration: COpaquePointer?): Int
    fun GetFileSize(pcbFile: COpaquePointer?): Int
    fun Close(): Int
    fun IsClosed(pfClosed: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x14282ba7u, 0x4aefu, 0x4205u, 0x8ce5c229035a05bcuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x14282ba7u, 0x4aefu, 0x4205u, 0x8ce5c229035a05bcuL), guidOf(0x96406be5u, 0x2b2bu, 0x11d3u, 0xb36b00c04f6108ffuL), guidOf(0x96406be4u, 0x2b2bu, 0x11d3u, 0xb36b00c04f6108ffuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMWriterFileSink2Impl).OnHeader(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMWriterFileSink2Impl).IsRealTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IWMWriterFileSink2Impl).AllocateDataUnit(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMWriterFileSink2Impl).OnDataUnit(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMWriterFileSink2Impl).OnEndWriting() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMWriterFileSink2Impl).Open(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as IWMWriterFileSink2Impl).Start(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as IWMWriterFileSink2Impl).Stop(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMWriterFileSink2Impl).IsStopped(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMWriterFileSink2Impl).GetFileDuration(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMWriterFileSink2Impl).GetFileSize(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMWriterFileSink2Impl).Close() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMWriterFileSink2Impl).IsClosed(a0) } },
            ))
        }
    }
}

private fun abiIWMWriterFileSink3_16(self: COpaquePointer?, a0: Int): Int = method(self, 16).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIWMWriterFileSink3_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMWriterFileSink3_18(self: COpaquePointer?, a0: UShort, a1: Int): Int = method(self, 18).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1)

private fun abiIWMWriterFileSink3_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMWriterFileSink3_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMWriterFileSink3_21(self: COpaquePointer?, a0: Int, a1: Int): Int = method(self, 21).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1)

private fun abiIWMWriterFileSink3_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMWriterFileSink3_23(self: COpaquePointer?): Int = method(self, 23).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IWMWriterFileSink3(ptr: COpaquePointer) : IWMWriterFileSink2(ptr) {
    fun SetAutoIndexing(fDoAutoIndexing: Int): Int = checkHresult(abiIWMWriterFileSink3_16(ptr, fDoAutoIndexing))
    fun GetAutoIndexing(pfAutoIndexing: CPointer<*>?): Int = checkHresult(abiIWMWriterFileSink3_17(ptr, pfAutoIndexing))
    fun GetAutoIndexing(pfAutoIndexing: CValuesRef<*>?): Int = memScoped { GetAutoIndexing(pfAutoIndexing?.getPointer(this)) }
    fun SetControlStream(wStreamNumber: UShort, fShouldControlStartAndStop: Int): Int = checkHresult(abiIWMWriterFileSink3_18(ptr, wStreamNumber, fShouldControlStartAndStop))
    fun GetMode(pdwFileSinkMode: CPointer<*>?): Int = checkHresult(abiIWMWriterFileSink3_19(ptr, pdwFileSinkMode))
    fun GetMode(pdwFileSinkMode: CValuesRef<*>?): Int = memScoped { GetMode(pdwFileSinkMode?.getPointer(this)) }
    fun OnDataUnitEx(pFileSinkDataUnit: CPointer<*>?): Int = checkHresult(abiIWMWriterFileSink3_20(ptr, pFileSinkDataUnit))
    fun OnDataUnitEx(pFileSinkDataUnit: CValuesRef<*>?): Int = memScoped { OnDataUnitEx(pFileSinkDataUnit?.getPointer(this)) }
    fun SetUnbufferedIO(fUnbufferedIO: Int, fRestrictMemUsage: Int): Int = checkHresult(abiIWMWriterFileSink3_21(ptr, fUnbufferedIO, fRestrictMemUsage))
    fun GetUnbufferedIO(pfUnbufferedIO: CPointer<*>?): Int = checkHresult(abiIWMWriterFileSink3_22(ptr, pfUnbufferedIO))
    fun GetUnbufferedIO(pfUnbufferedIO: CValuesRef<*>?): Int = memScoped { GetUnbufferedIO(pfUnbufferedIO?.getPointer(this)) }
    fun CompleteOperations(): Int = checkHresult(abiIWMWriterFileSink3_23(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3fea4febu, 0x2945u, 0x47a7u, 0xa1ddc53a8fc4c45cuL)
    }
}

interface IWMWriterFileSink3Impl : IWMWriterFileSink2Impl {
    fun SetAutoIndexing(fDoAutoIndexing: Int): Int
    fun GetAutoIndexing(pfAutoIndexing: COpaquePointer?): Int
    fun SetControlStream(wStreamNumber: UShort, fShouldControlStartAndStop: Int): Int
    fun GetMode(pdwFileSinkMode: COpaquePointer?): Int
    fun OnDataUnitEx(pFileSinkDataUnit: COpaquePointer?): Int
    fun SetUnbufferedIO(fUnbufferedIO: Int, fRestrictMemUsage: Int): Int
    fun GetUnbufferedIO(pfUnbufferedIO: COpaquePointer?): Int
    fun CompleteOperations(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3fea4febu, 0x2945u, 0x47a7u, 0xa1ddc53a8fc4c45cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3fea4febu, 0x2945u, 0x47a7u, 0xa1ddc53a8fc4c45cuL), guidOf(0x14282ba7u, 0x4aefu, 0x4205u, 0x8ce5c229035a05bcuL), guidOf(0x96406be5u, 0x2b2bu, 0x11d3u, 0xb36b00c04f6108ffuL), guidOf(0x96406be4u, 0x2b2bu, 0x11d3u, 0xb36b00c04f6108ffuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMWriterFileSink3Impl).OnHeader(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMWriterFileSink3Impl).IsRealTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IWMWriterFileSink3Impl).AllocateDataUnit(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMWriterFileSink3Impl).OnDataUnit(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMWriterFileSink3Impl).OnEndWriting() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMWriterFileSink3Impl).Open(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as IWMWriterFileSink3Impl).Start(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as IWMWriterFileSink3Impl).Stop(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMWriterFileSink3Impl).IsStopped(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMWriterFileSink3Impl).GetFileDuration(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMWriterFileSink3Impl).GetFileSize(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMWriterFileSink3Impl).Close() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMWriterFileSink3Impl).IsClosed(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IWMWriterFileSink3Impl).SetAutoIndexing(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMWriterFileSink3Impl).GetAutoIndexing(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: Int -> implemented(self) { (it as IWMWriterFileSink3Impl).SetControlStream(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMWriterFileSink3Impl).GetMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMWriterFileSink3Impl).OnDataUnitEx(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int -> implemented(self) { (it as IWMWriterFileSink3Impl).SetUnbufferedIO(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMWriterFileSink3Impl).GetUnbufferedIO(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMWriterFileSink3Impl).CompleteOperations() } },
            ))
        }
    }
}

private fun abiIWMWriterNetworkSink_8(self: COpaquePointer?, a0: UInt): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIWMWriterNetworkSink_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMWriterNetworkSink_10(self: COpaquePointer?, a0: Int): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIWMWriterNetworkSink_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMWriterNetworkSink_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWMWriterNetworkSink_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMWriterNetworkSink_14(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWMWriterNetworkSink_15(self: COpaquePointer?): Int = method(self, 15).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IWMWriterNetworkSink(ptr: COpaquePointer) : IWMWriterSink(ptr) {
    fun SetMaximumClients(dwMaxClients: UInt): Int = checkHresult(abiIWMWriterNetworkSink_8(ptr, dwMaxClients))
    fun GetMaximumClients(pdwMaxClients: CPointer<*>?): Int = checkHresult(abiIWMWriterNetworkSink_9(ptr, pdwMaxClients))
    fun GetMaximumClients(pdwMaxClients: CValuesRef<*>?): Int = memScoped { GetMaximumClients(pdwMaxClients?.getPointer(this)) }
    fun SetNetworkProtocol(protocol: Int): Int = checkHresult(abiIWMWriterNetworkSink_10(ptr, protocol))
    fun GetNetworkProtocol(pProtocol: CPointer<*>?): Int = checkHresult(abiIWMWriterNetworkSink_11(ptr, pProtocol))
    fun GetNetworkProtocol(pProtocol: CValuesRef<*>?): Int = memScoped { GetNetworkProtocol(pProtocol?.getPointer(this)) }
    fun GetHostURL(pwszURL: CPointer<*>?, pcchURL: CPointer<*>?): Int = checkHresult(abiIWMWriterNetworkSink_12(ptr, pwszURL, pcchURL))
    fun GetHostURL(pwszURL: CValuesRef<*>?, pcchURL: CValuesRef<*>?): Int = memScoped { GetHostURL(pwszURL?.getPointer(this), pcchURL?.getPointer(this)) }
    fun Open(pdwPortNum: CPointer<*>?): Int = checkHresult(abiIWMWriterNetworkSink_13(ptr, pdwPortNum))
    fun Open(pdwPortNum: CValuesRef<*>?): Int = memScoped { Open(pdwPortNum?.getPointer(this)) }
    fun Disconnect(): Int = checkHresult(abiIWMWriterNetworkSink_14(ptr))
    fun Close(): Int = checkHresult(abiIWMWriterNetworkSink_15(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x96406be7u, 0x2b2bu, 0x11d3u, 0xb36b00c04f6108ffuL)
    }
}

interface IWMWriterNetworkSinkImpl : IWMWriterSinkImpl {
    fun SetMaximumClients(dwMaxClients: UInt): Int
    fun GetMaximumClients(pdwMaxClients: COpaquePointer?): Int
    fun SetNetworkProtocol(protocol: Int): Int
    fun GetNetworkProtocol(pProtocol: COpaquePointer?): Int
    fun GetHostURL(pwszURL: COpaquePointer?, pcchURL: COpaquePointer?): Int
    fun Open(pdwPortNum: COpaquePointer?): Int
    fun Disconnect(): Int
    fun Close(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x96406be7u, 0x2b2bu, 0x11d3u, 0xb36b00c04f6108ffuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x96406be7u, 0x2b2bu, 0x11d3u, 0xb36b00c04f6108ffuL), guidOf(0x96406be4u, 0x2b2bu, 0x11d3u, 0xb36b00c04f6108ffuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMWriterNetworkSinkImpl).OnHeader(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMWriterNetworkSinkImpl).IsRealTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IWMWriterNetworkSinkImpl).AllocateDataUnit(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMWriterNetworkSinkImpl).OnDataUnit(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMWriterNetworkSinkImpl).OnEndWriting() } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IWMWriterNetworkSinkImpl).SetMaximumClients(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMWriterNetworkSinkImpl).GetMaximumClients(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IWMWriterNetworkSinkImpl).SetNetworkProtocol(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMWriterNetworkSinkImpl).GetNetworkProtocol(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMWriterNetworkSinkImpl).GetHostURL(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMWriterNetworkSinkImpl).Open(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMWriterNetworkSinkImpl).Disconnect() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMWriterNetworkSinkImpl).Close() } },
            ))
        }
    }
}

private fun abiIWMWriterPostView_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWMWriterPostView_4(self: COpaquePointer?, a0: UShort, a1: Int): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1)

private fun abiIWMWriterPostView_5(self: COpaquePointer?, a0: UShort, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIWMWriterPostView_6(self: COpaquePointer?, a0: UShort, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIWMWriterPostView_7(self: COpaquePointer?, a0: UShort, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIWMWriterPostView_8(self: COpaquePointer?, a0: UShort, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIWMWriterPostView_9(self: COpaquePointer?, a0: UShort, a1: UInt, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2))

private fun abiIWMWriterPostView_10(self: COpaquePointer?, a0: UShort, a1: Int): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1)

private fun abiIWMWriterPostView_11(self: COpaquePointer?, a0: UShort, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

open class IWMWriterPostView(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetPostViewCallback(pCallback: CPointer<*>?, pvContext: CPointer<*>?): Int = checkHresult(abiIWMWriterPostView_3(ptr, pCallback, pvContext))
    fun SetPostViewCallback(pCallback: CValuesRef<*>?, pvContext: CValuesRef<*>?): Int = memScoped { SetPostViewCallback(pCallback?.getPointer(this), pvContext?.getPointer(this)) }
    fun SetReceivePostViewSamples(wStreamNum: UShort, fReceivePostViewSamples: Int): Int = checkHresult(abiIWMWriterPostView_4(ptr, wStreamNum, fReceivePostViewSamples))
    fun GetReceivePostViewSamples(wStreamNum: UShort, pfReceivePostViewSamples: CPointer<*>?): Int = checkHresult(abiIWMWriterPostView_5(ptr, wStreamNum, pfReceivePostViewSamples))
    fun GetReceivePostViewSamples(wStreamNum: UShort, pfReceivePostViewSamples: CValuesRef<*>?): Int = memScoped { GetReceivePostViewSamples(wStreamNum, pfReceivePostViewSamples?.getPointer(this)) }
    fun GetPostViewProps(wStreamNumber: UShort, ppOutput: CPointer<*>?): Int = checkHresult(abiIWMWriterPostView_6(ptr, wStreamNumber, ppOutput))
    fun GetPostViewProps(wStreamNumber: UShort, ppOutput: CValuesRef<*>?): Int = memScoped { GetPostViewProps(wStreamNumber, ppOutput?.getPointer(this)) }
    fun SetPostViewProps(wStreamNumber: UShort, pOutput: CPointer<*>?): Int = checkHresult(abiIWMWriterPostView_7(ptr, wStreamNumber, pOutput))
    fun SetPostViewProps(wStreamNumber: UShort, pOutput: CValuesRef<*>?): Int = memScoped { SetPostViewProps(wStreamNumber, pOutput?.getPointer(this)) }
    fun GetPostViewFormatCount(wStreamNumber: UShort, pcFormats: CPointer<*>?): Int = checkHresult(abiIWMWriterPostView_8(ptr, wStreamNumber, pcFormats))
    fun GetPostViewFormatCount(wStreamNumber: UShort, pcFormats: CValuesRef<*>?): Int = memScoped { GetPostViewFormatCount(wStreamNumber, pcFormats?.getPointer(this)) }
    fun GetPostViewFormat(wStreamNumber: UShort, dwFormatNumber: UInt, ppProps: CPointer<*>?): Int = checkHresult(abiIWMWriterPostView_9(ptr, wStreamNumber, dwFormatNumber, ppProps))
    fun GetPostViewFormat(wStreamNumber: UShort, dwFormatNumber: UInt, ppProps: CValuesRef<*>?): Int = memScoped { GetPostViewFormat(wStreamNumber, dwFormatNumber, ppProps?.getPointer(this)) }
    fun SetAllocateForPostView(wStreamNumber: UShort, fAllocate: Int): Int = checkHresult(abiIWMWriterPostView_10(ptr, wStreamNumber, fAllocate))
    fun GetAllocateForPostView(wStreamNumber: UShort, pfAllocate: CPointer<*>?): Int = checkHresult(abiIWMWriterPostView_11(ptr, wStreamNumber, pfAllocate))
    fun GetAllocateForPostView(wStreamNumber: UShort, pfAllocate: CValuesRef<*>?): Int = memScoped { GetAllocateForPostView(wStreamNumber, pfAllocate?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x81e20ce4u, 0x75efu, 0x491au, 0x8004fc53c45bdc3euL)
    }
}

interface IWMWriterPostViewImpl {
    fun SetPostViewCallback(pCallback: COpaquePointer?, pvContext: COpaquePointer?): Int
    fun SetReceivePostViewSamples(wStreamNum: UShort, fReceivePostViewSamples: Int): Int
    fun GetReceivePostViewSamples(wStreamNum: UShort, pfReceivePostViewSamples: COpaquePointer?): Int
    fun GetPostViewProps(wStreamNumber: UShort, ppOutput: COpaquePointer?): Int
    fun SetPostViewProps(wStreamNumber: UShort, pOutput: COpaquePointer?): Int
    fun GetPostViewFormatCount(wStreamNumber: UShort, pcFormats: COpaquePointer?): Int
    fun GetPostViewFormat(wStreamNumber: UShort, dwFormatNumber: UInt, ppProps: COpaquePointer?): Int
    fun SetAllocateForPostView(wStreamNumber: UShort, fAllocate: Int): Int
    fun GetAllocateForPostView(wStreamNumber: UShort, pfAllocate: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x81e20ce4u, 0x75efu, 0x491au, 0x8004fc53c45bdc3euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x81e20ce4u, 0x75efu, 0x491au, 0x8004fc53c45bdc3euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWMWriterPostViewImpl).SetPostViewCallback(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: Int -> implemented(self) { (it as IWMWriterPostViewImpl).SetReceivePostViewSamples(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: COpaquePointer? -> implemented(self) { (it as IWMWriterPostViewImpl).GetReceivePostViewSamples(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: COpaquePointer? -> implemented(self) { (it as IWMWriterPostViewImpl).GetPostViewProps(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: COpaquePointer? -> implemented(self) { (it as IWMWriterPostViewImpl).SetPostViewProps(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: COpaquePointer? -> implemented(self) { (it as IWMWriterPostViewImpl).GetPostViewFormatCount(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IWMWriterPostViewImpl).GetPostViewFormat(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: Int -> implemented(self) { (it as IWMWriterPostViewImpl).SetAllocateForPostView(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: COpaquePointer? -> implemented(self) { (it as IWMWriterPostViewImpl).GetAllocateForPostView(a0, a1) } },
            ))
        }
    }
}

private fun abiIWMWriterPostViewCallback_4(self: COpaquePointer?, a0: UShort, a1: ULong, a2: ULong, a3: UInt, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long, Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toLong(), a2.toLong(), a3.toInt(), address(a4), address(a5))

private fun abiIWMWriterPostViewCallback_5(self: COpaquePointer?, a0: UShort, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2), address(a3))

open class IWMWriterPostViewCallback(ptr: COpaquePointer) : IWMStatusCallback(ptr) {
    fun OnPostViewSample(wStreamNumber: UShort, cnsSampleTime: ULong, cnsSampleDuration: ULong, dwFlags: UInt, pSample: CPointer<*>?, pvContext: CPointer<*>?): Int = checkHresult(abiIWMWriterPostViewCallback_4(ptr, wStreamNumber, cnsSampleTime, cnsSampleDuration, dwFlags, pSample, pvContext))
    fun OnPostViewSample(wStreamNumber: UShort, cnsSampleTime: ULong, cnsSampleDuration: ULong, dwFlags: UInt, pSample: CValuesRef<*>?, pvContext: CValuesRef<*>?): Int = memScoped { OnPostViewSample(wStreamNumber, cnsSampleTime, cnsSampleDuration, dwFlags, pSample?.getPointer(this), pvContext?.getPointer(this)) }
    fun AllocateForPostView(wStreamNum: UShort, cbBuffer: UInt, ppBuffer: CPointer<*>?, pvContext: CPointer<*>?): Int = checkHresult(abiIWMWriterPostViewCallback_5(ptr, wStreamNum, cbBuffer, ppBuffer, pvContext))
    fun AllocateForPostView(wStreamNum: UShort, cbBuffer: UInt, ppBuffer: CValuesRef<*>?, pvContext: CValuesRef<*>?): Int = memScoped { AllocateForPostView(wStreamNum, cbBuffer, ppBuffer?.getPointer(this), pvContext?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd9d6549du, 0xa193u, 0x4f24u, 0xb30803123d9b7f8duL)
    }
}

interface IWMWriterPostViewCallbackImpl : IWMStatusCallbackImpl {
    fun OnPostViewSample(wStreamNumber: UShort, cnsSampleTime: ULong, cnsSampleDuration: ULong, dwFlags: UInt, pSample: COpaquePointer?, pvContext: COpaquePointer?): Int
    fun AllocateForPostView(wStreamNum: UShort, cbBuffer: UInt, ppBuffer: COpaquePointer?, pvContext: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd9d6549du, 0xa193u, 0x4f24u, 0xb30803123d9b7f8duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd9d6549du, 0xa193u, 0x4f24u, 0xb30803123d9b7f8duL), guidOf(0x6d7cdc70u, 0x9888u, 0x11d3u, 0x8edc00c04f6109cfuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: Int, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IWMWriterPostViewCallbackImpl).OnStatus(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: ULong, a2: ULong, a3: UInt, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IWMWriterPostViewCallbackImpl).OnPostViewSample(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IWMWriterPostViewCallbackImpl).AllocateForPostView(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIWMWriterPreprocess_3(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2))

private fun abiIWMWriterPreprocess_4(self: COpaquePointer?, a0: UInt, a1: UInt, a2: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), a2.toInt())

private fun abiIWMWriterPreprocess_5(self: COpaquePointer?, a0: UInt, a1: UInt): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1.toInt())

private fun abiIWMWriterPreprocess_6(self: COpaquePointer?, a0: UInt, a1: ULong, a2: UInt, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toLong(), a2.toInt(), address(a3))

private fun abiIWMWriterPreprocess_7(self: COpaquePointer?, a0: UInt, a1: UInt): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1.toInt())

open class IWMWriterPreprocess(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetMaxPreprocessingPasses(dwInputNum: UInt, dwFlags: UInt, pdwMaxNumPasses: CPointer<*>?): Int = checkHresult(abiIWMWriterPreprocess_3(ptr, dwInputNum, dwFlags, pdwMaxNumPasses))
    fun GetMaxPreprocessingPasses(dwInputNum: UInt, dwFlags: UInt, pdwMaxNumPasses: CValuesRef<*>?): Int = memScoped { GetMaxPreprocessingPasses(dwInputNum, dwFlags, pdwMaxNumPasses?.getPointer(this)) }
    fun SetNumPreprocessingPasses(dwInputNum: UInt, dwFlags: UInt, dwNumPasses: UInt): Int = checkHresult(abiIWMWriterPreprocess_4(ptr, dwInputNum, dwFlags, dwNumPasses))
    fun BeginPreprocessingPass(dwInputNum: UInt, dwFlags: UInt): Int = checkHresult(abiIWMWriterPreprocess_5(ptr, dwInputNum, dwFlags))
    fun PreprocessSample(dwInputNum: UInt, cnsSampleTime: ULong, dwFlags: UInt, pSample: CPointer<*>?): Int = checkHresult(abiIWMWriterPreprocess_6(ptr, dwInputNum, cnsSampleTime, dwFlags, pSample))
    fun PreprocessSample(dwInputNum: UInt, cnsSampleTime: ULong, dwFlags: UInt, pSample: CValuesRef<*>?): Int = memScoped { PreprocessSample(dwInputNum, cnsSampleTime, dwFlags, pSample?.getPointer(this)) }
    fun EndPreprocessingPass(dwInputNum: UInt, dwFlags: UInt): Int = checkHresult(abiIWMWriterPreprocess_7(ptr, dwInputNum, dwFlags))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfc54a285u, 0x38c4u, 0x45b5u, 0xaa2385b9f7cb424buL)
    }
}

interface IWMWriterPreprocessImpl {
    fun GetMaxPreprocessingPasses(dwInputNum: UInt, dwFlags: UInt, pdwMaxNumPasses: COpaquePointer?): Int
    fun SetNumPreprocessingPasses(dwInputNum: UInt, dwFlags: UInt, dwNumPasses: UInt): Int
    fun BeginPreprocessingPass(dwInputNum: UInt, dwFlags: UInt): Int
    fun PreprocessSample(dwInputNum: UInt, cnsSampleTime: ULong, dwFlags: UInt, pSample: COpaquePointer?): Int
    fun EndPreprocessingPass(dwInputNum: UInt, dwFlags: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfc54a285u, 0x38c4u, 0x45b5u, 0xaa2385b9f7cb424buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xfc54a285u, 0x38c4u, 0x45b5u, 0xaa2385b9f7cb424buL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IWMWriterPreprocessImpl).GetMaxPreprocessingPasses(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: UInt -> implemented(self) { (it as IWMWriterPreprocessImpl).SetNumPreprocessingPasses(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt -> implemented(self) { (it as IWMWriterPreprocessImpl).BeginPreprocessingPass(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: ULong, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IWMWriterPreprocessImpl).PreprocessSample(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt -> implemented(self) { (it as IWMWriterPreprocessImpl).EndPreprocessingPass(a0, a1) } },
            ))
        }
    }
}

private fun abiIWMWriterPushSink_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2)

private fun abiIWMWriterPushSink_9(self: COpaquePointer?): Int = method(self, 9).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWMWriterPushSink_10(self: COpaquePointer?): Int = method(self, 10).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IWMWriterPushSink(ptr: COpaquePointer) : IWMWriterSink(ptr) {
    fun Connect(pwszURL: CPointer<*>?, pwszTemplateURL: CPointer<*>?, fAutoDestroy: Int): Int = checkHresult(abiIWMWriterPushSink_8(ptr, pwszURL, pwszTemplateURL, fAutoDestroy))
    fun Connect(pwszURL: CValuesRef<*>?, pwszTemplateURL: CValuesRef<*>?, fAutoDestroy: Int): Int = memScoped { Connect(pwszURL?.getPointer(this), pwszTemplateURL?.getPointer(this), fAutoDestroy) }
    fun Disconnect(): Int = checkHresult(abiIWMWriterPushSink_9(ptr))
    fun EndSession(): Int = checkHresult(abiIWMWriterPushSink_10(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdc10e6a5u, 0x72cu, 0x467du, 0xbf576330a9dde12auL)
    }
}

interface IWMWriterPushSinkImpl : IWMWriterSinkImpl {
    fun Connect(pwszURL: COpaquePointer?, pwszTemplateURL: COpaquePointer?, fAutoDestroy: Int): Int
    fun Disconnect(): Int
    fun EndSession(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdc10e6a5u, 0x72cu, 0x467du, 0xbf576330a9dde12auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xdc10e6a5u, 0x72cu, 0x467du, 0xbf576330a9dde12auL), guidOf(0x96406be4u, 0x2b2bu, 0x11d3u, 0xb36b00c04f6108ffuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMWriterPushSinkImpl).OnHeader(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMWriterPushSinkImpl).IsRealTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IWMWriterPushSinkImpl).AllocateDataUnit(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMWriterPushSinkImpl).OnDataUnit(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMWriterPushSinkImpl).OnEndWriting() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int -> implemented(self) { (it as IWMWriterPushSinkImpl).Connect(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMWriterPushSinkImpl).Disconnect() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMWriterPushSinkImpl).EndSession() } },
            ))
        }
    }
}

private fun abiIWMWriterSink_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMWriterSink_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMWriterSink_5(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIWMWriterSink_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWMWriterSink_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IWMWriterSink(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnHeader(pHeader: CPointer<*>?): Int = checkHresult(abiIWMWriterSink_3(ptr, pHeader))
    fun OnHeader(pHeader: CValuesRef<*>?): Int = memScoped { OnHeader(pHeader?.getPointer(this)) }
    fun IsRealTime(pfRealTime: CPointer<*>?): Int = checkHresult(abiIWMWriterSink_4(ptr, pfRealTime))
    fun IsRealTime(pfRealTime: CValuesRef<*>?): Int = memScoped { IsRealTime(pfRealTime?.getPointer(this)) }
    fun AllocateDataUnit(cbDataUnit: UInt, ppDataUnit: CPointer<*>?): Int = checkHresult(abiIWMWriterSink_5(ptr, cbDataUnit, ppDataUnit))
    fun AllocateDataUnit(cbDataUnit: UInt, ppDataUnit: CValuesRef<*>?): Int = memScoped { AllocateDataUnit(cbDataUnit, ppDataUnit?.getPointer(this)) }
    fun OnDataUnit(pDataUnit: CPointer<*>?): Int = checkHresult(abiIWMWriterSink_6(ptr, pDataUnit))
    fun OnDataUnit(pDataUnit: CValuesRef<*>?): Int = memScoped { OnDataUnit(pDataUnit?.getPointer(this)) }
    fun OnEndWriting(): Int = checkHresult(abiIWMWriterSink_7(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x96406be4u, 0x2b2bu, 0x11d3u, 0xb36b00c04f6108ffuL)
    }
}

interface IWMWriterSinkImpl {
    fun OnHeader(pHeader: COpaquePointer?): Int
    fun IsRealTime(pfRealTime: COpaquePointer?): Int
    fun AllocateDataUnit(cbDataUnit: UInt, ppDataUnit: COpaquePointer?): Int
    fun OnDataUnit(pDataUnit: COpaquePointer?): Int
    fun OnEndWriting(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x96406be4u, 0x2b2bu, 0x11d3u, 0xb36b00c04f6108ffuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x96406be4u, 0x2b2bu, 0x11d3u, 0xb36b00c04f6108ffuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMWriterSinkImpl).OnHeader(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMWriterSinkImpl).IsRealTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IWMWriterSinkImpl).AllocateDataUnit(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWMWriterSinkImpl).OnDataUnit(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWMWriterSinkImpl).OnEndWriting() } },
            ))
        }
    }
}

typealias NETSOURCE_URLCREDPOLICY_SETTINGS = Int

const val NETSOURCE_URLCREDPOLICY_SETTING_SILENTLOGONOK: Int = 0

const val NETSOURCE_URLCREDPOLICY_SETTING_MUSTPROMPTUSER: Int = 1

const val NETSOURCE_URLCREDPOLICY_SETTING_ANONYMOUSONLY: Int = 2

typealias WEBSTREAM_SAMPLE_TYPE = Int

const val WEBSTREAM_SAMPLE_TYPE_FILE: Int = 1

const val WEBSTREAM_SAMPLE_TYPE_RENDER: Int = 2

class WMDRM_IMPORT_INIT_STRUCT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var dwVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var cbEncryptedSessionKeyMessage: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var pbEncryptedSessionKeyMessage: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var cbEncryptedKeyMessage: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var pbEncryptedKeyMessage: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

class WMMPEG2VIDEOINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(136, 8)

    val hdr: WMVIDEOINFOHEADER2 get() = memberAt(0L)
    var dwStartTimeCode: UInt
        get() = memberAt<UIntVar>(112L).value
        set(value) {
            memberAt<UIntVar>(112L).value = value
        }
    var cbSequenceHeader: UInt
        get() = memberAt<UIntVar>(116L).value
        set(value) {
            memberAt<UIntVar>(116L).value = value
        }
    var dwProfile: UInt
        get() = memberAt<UIntVar>(120L).value
        set(value) {
            memberAt<UIntVar>(120L).value = value
        }
    var dwLevel: UInt
        get() = memberAt<UIntVar>(124L).value
        set(value) {
            memberAt<UIntVar>(124L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(128L).value
        set(value) {
            memberAt<UIntVar>(128L).value = value
        }
    val dwSequenceHeader: CPointer<UIntVar> get() = arrayMemberAt(132L)
}

class WMSCRIPTFORMAT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    val scriptType: GUID get() = memberAt(0L)
}

typealias WMT_ATTR_DATATYPE = Int

const val WMT_TYPE_DWORD: Int = 0

const val WMT_TYPE_STRING: Int = 1

const val WMT_TYPE_BINARY: Int = 2

const val WMT_TYPE_BOOL: Int = 3

const val WMT_TYPE_QWORD: Int = 4

const val WMT_TYPE_WORD: Int = 5

const val WMT_TYPE_GUID: Int = 6

typealias WMT_ATTR_IMAGETYPE = Int

const val WMT_IMAGETYPE_BITMAP: Int = 1

const val WMT_IMAGETYPE_JPEG: Int = 2

const val WMT_IMAGETYPE_GIF: Int = 3

class WMT_BUFFER_SEGMENT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var pBuffer: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var cbOffset: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var cbLength: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

typealias WMT_CODEC_INFO_TYPE = Int

const val WMT_CODECINFO_AUDIO: Int = 0

const val WMT_CODECINFO_VIDEO: Int = 1

const val WMT_CODECINFO_UNKNOWN: Int = -1

class WMT_COLORSPACEINFO_EXTENSION_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(3, 1)

    var ucColorPrimaries: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var ucColorTransferChar: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var ucColorMatrixCoef: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
}

typealias WMT_CREDENTIAL_FLAGS = Int

const val WMT_CREDENTIAL_SAVE: Int = 1

const val WMT_CREDENTIAL_DONT_CACHE: Int = 2

const val WMT_CREDENTIAL_CLEAR_TEXT: Int = 4

const val WMT_CREDENTIAL_PROXY: Int = 8

const val WMT_CREDENTIAL_ENCRYPT: Int = 16

typealias WMT_DRMLA_TRUST = Int

const val WMT_DRMLA_UNTRUSTED: Int = 0

const val WMT_DRMLA_TRUSTED: Int = 1

const val WMT_DRMLA_TAMPERED: Int = 2

class WMT_FILESINK_DATA_UNIT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    val packetHeaderBuffer: WMT_BUFFER_SEGMENT get() = memberAt(0L)
    var cPayloads: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var pPayloadHeaderBuffers: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var cPayloadDataFragments: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var pPayloadDataFragments: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
}

typealias WMT_FILESINK_MODE = Int

const val WMT_FM_SINGLE_BUFFERS: Int = 1

const val WMT_FM_FILESINK_DATA_UNITS: Int = 2

const val WMT_FM_FILESINK_UNBUFFERED: Int = 4

typealias WMT_IMAGE_TYPE = Int

const val WMT_IT_NONE: Int = 0

const val WMT_IT_BITMAP: Int = 1

const val WMT_IT_JPEG: Int = 2

const val WMT_IT_GIF: Int = 3

typealias WMT_INDEXER_TYPE = Int

const val WMT_IT_PRESENTATION_TIME: Int = 0

const val WMT_IT_FRAME_NUMBERS: Int = 1

const val WMT_IT_TIMECODE: Int = 2

typealias WMT_INDEX_TYPE = Int

const val WMT_IT_NEAREST_DATA_UNIT: Int = 1

const val WMT_IT_NEAREST_OBJECT: Int = 2

const val WMT_IT_NEAREST_CLEAN_POINT: Int = 3

typealias WMT_MUSICSPEECH_CLASS_MODE = Int

const val WMT_MS_CLASS_MUSIC: Int = 0

const val WMT_MS_CLASS_SPEECH: Int = 1

const val WMT_MS_CLASS_MIXED: Int = 2

typealias WMT_NET_PROTOCOL = Int

const val WMT_PROTOCOL_HTTP: Int = 0

typealias WMT_OFFSET_FORMAT = Int

const val WMT_OFFSET_FORMAT_100NS: Int = 0

const val WMT_OFFSET_FORMAT_FRAME_NUMBERS: Int = 1

const val WMT_OFFSET_FORMAT_PLAYLIST_OFFSET: Int = 2

const val WMT_OFFSET_FORMAT_TIMECODE: Int = 3

const val WMT_OFFSET_FORMAT_100NS_APPROXIMATE: Int = 4

class WMT_PAYLOAD_FRAGMENT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var dwPayloadIndex: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val segmentData: WMT_BUFFER_SEGMENT get() = memberAt(8L)
}

typealias WMT_PLAY_MODE = Int

const val WMT_PLAY_MODE_AUTOSELECT: Int = 0

const val WMT_PLAY_MODE_LOCAL: Int = 1

const val WMT_PLAY_MODE_DOWNLOAD: Int = 2

const val WMT_PLAY_MODE_STREAMING: Int = 3

typealias WMT_PROXY_SETTINGS = Int

const val WMT_PROXY_SETTING_NONE: Int = 0

const val WMT_PROXY_SETTING_MANUAL: Int = 1

const val WMT_PROXY_SETTING_AUTO: Int = 2

const val WMT_PROXY_SETTING_BROWSER: Int = 3

const val WMT_PROXY_SETTING_MAX: Int = 4

typealias WMT_RIGHTS = Int

const val WMT_RIGHT_PLAYBACK: Int = 1

const val WMT_RIGHT_COPY_TO_NON_SDMI_DEVICE: Int = 2

const val WMT_RIGHT_COPY_TO_CD: Int = 8

const val WMT_RIGHT_COPY_TO_SDMI_DEVICE: Int = 16

const val WMT_RIGHT_ONE_TIME: Int = 32

const val WMT_RIGHT_SAVE_STREAM_PROTECTED: Int = 64

const val WMT_RIGHT_COPY: Int = 128

const val WMT_RIGHT_COLLABORATIVE_PLAY: Int = 256

const val WMT_RIGHT_SDMI_TRIGGER: Int = 65536

const val WMT_RIGHT_SDMI_NOMORECOPIES: Int = 131072

typealias WMT_STATUS = Int

const val WMT_ERROR: Int = 0

const val WMT_OPENED: Int = 1

const val WMT_BUFFERING_START: Int = 2

const val WMT_BUFFERING_STOP: Int = 3

const val WMT_EOF: Int = 4

const val WMT_END_OF_FILE: Int = 4

const val WMT_END_OF_SEGMENT: Int = 5

const val WMT_END_OF_STREAMING: Int = 6

const val WMT_LOCATING: Int = 7

const val WMT_CONNECTING: Int = 8

const val WMT_NO_RIGHTS: Int = 9

const val WMT_MISSING_CODEC: Int = 10

const val WMT_STARTED: Int = 11

const val WMT_STOPPED: Int = 12

const val WMT_CLOSED: Int = 13

const val WMT_STRIDING: Int = 14

const val WMT_TIMER: Int = 15

const val WMT_INDEX_PROGRESS: Int = 16

const val WMT_SAVEAS_START: Int = 17

const val WMT_SAVEAS_STOP: Int = 18

const val WMT_NEW_SOURCEFLAGS: Int = 19

const val WMT_NEW_METADATA: Int = 20

const val WMT_BACKUPRESTORE_BEGIN: Int = 21

const val WMT_SOURCE_SWITCH: Int = 22

const val WMT_ACQUIRE_LICENSE: Int = 23

const val WMT_INDIVIDUALIZE: Int = 24

const val WMT_NEEDS_INDIVIDUALIZATION: Int = 25

const val WMT_NO_RIGHTS_EX: Int = 26

const val WMT_BACKUPRESTORE_END: Int = 27

const val WMT_BACKUPRESTORE_CONNECTING: Int = 28

const val WMT_BACKUPRESTORE_DISCONNECTING: Int = 29

const val WMT_ERROR_WITHURL: Int = 30

const val WMT_RESTRICTED_LICENSE: Int = 31

const val WMT_CLIENT_CONNECT: Int = 32

const val WMT_CLIENT_DISCONNECT: Int = 33

const val WMT_NATIVE_OUTPUT_PROPS_CHANGED: Int = 34

const val WMT_RECONNECT_START: Int = 35

const val WMT_RECONNECT_END: Int = 36

const val WMT_CLIENT_CONNECT_EX: Int = 37

const val WMT_CLIENT_DISCONNECT_EX: Int = 38

const val WMT_SET_FEC_SPAN: Int = 39

const val WMT_PREROLL_READY: Int = 40

const val WMT_PREROLL_COMPLETE: Int = 41

const val WMT_CLIENT_PROPERTIES: Int = 42

const val WMT_LICENSEURL_SIGNATURE_STATE: Int = 43

const val WMT_INIT_PLAYLIST_BURN: Int = 44

const val WMT_TRANSCRYPTOR_INIT: Int = 45

const val WMT_TRANSCRYPTOR_SEEKED: Int = 46

const val WMT_TRANSCRYPTOR_READ: Int = 47

const val WMT_TRANSCRYPTOR_CLOSED: Int = 48

const val WMT_PROXIMITY_RESULT: Int = 49

const val WMT_PROXIMITY_COMPLETED: Int = 50

const val WMT_CONTENT_ENABLER: Int = 51

typealias WMT_STORAGE_FORMAT = Int

const val WMT_Storage_Format_MP3: Int = 0

const val WMT_Storage_Format_V1: Int = 1

typealias WMT_STREAM_SELECTION = Int

const val WMT_OFF: Int = 0

const val WMT_CLEANPOINT_ONLY: Int = 1

const val WMT_ON: Int = 2

class WMT_TIMECODE_EXTENSION_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(14, 2)

    var wRange: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var dwTimecode: UInt
        get() = memberAt<UIntVar>(2L).value
        set(value) {
            memberAt<UIntVar>(2L).value = value
        }
    var dwUserbits: UInt
        get() = memberAt<UIntVar>(6L).value
        set(value) {
            memberAt<UIntVar>(6L).value = value
        }
    var dwAmFlags: UInt
        get() = memberAt<UIntVar>(10L).value
        set(value) {
            memberAt<UIntVar>(10L).value = value
        }
}

typealias WMT_TIMECODE_FRAMERATE = Int

const val WMT_TIMECODE_FRAMERATE_30: Int = 0

const val WMT_TIMECODE_FRAMERATE_30DROP: Int = 1

const val WMT_TIMECODE_FRAMERATE_25: Int = 2

const val WMT_TIMECODE_FRAMERATE_24: Int = 3

typealias WMT_TRANSPORT_TYPE = Int

const val WMT_Transport_Type_Unreliable: Int = 0

const val WMT_Transport_Type_Reliable: Int = 1

typealias WMT_VERSION = Int

const val WMT_VER_4_0: Int = 262144

const val WMT_VER_7_0: Int = 458752

const val WMT_VER_8_0: Int = 524288

const val WMT_VER_9_0: Int = 589824

class WMT_VIDEOIMAGE_SAMPLE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(84, 4)

    var dwMagic: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var cbStruct: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwControlFlags: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwInputFlagsCur: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var lCurMotionXtoX: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var lCurMotionYtoX: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
    var lCurMotionXoffset: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var lCurMotionXtoY: Int
        get() = memberAt<IntVar>(28L).value
        set(value) {
            memberAt<IntVar>(28L).value = value
        }
    var lCurMotionYtoY: Int
        get() = memberAt<IntVar>(32L).value
        set(value) {
            memberAt<IntVar>(32L).value = value
        }
    var lCurMotionYoffset: Int
        get() = memberAt<IntVar>(36L).value
        set(value) {
            memberAt<IntVar>(36L).value = value
        }
    var lCurBlendCoef1: Int
        get() = memberAt<IntVar>(40L).value
        set(value) {
            memberAt<IntVar>(40L).value = value
        }
    var lCurBlendCoef2: Int
        get() = memberAt<IntVar>(44L).value
        set(value) {
            memberAt<IntVar>(44L).value = value
        }
    var dwInputFlagsPrev: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var lPrevMotionXtoX: Int
        get() = memberAt<IntVar>(52L).value
        set(value) {
            memberAt<IntVar>(52L).value = value
        }
    var lPrevMotionYtoX: Int
        get() = memberAt<IntVar>(56L).value
        set(value) {
            memberAt<IntVar>(56L).value = value
        }
    var lPrevMotionXoffset: Int
        get() = memberAt<IntVar>(60L).value
        set(value) {
            memberAt<IntVar>(60L).value = value
        }
    var lPrevMotionXtoY: Int
        get() = memberAt<IntVar>(64L).value
        set(value) {
            memberAt<IntVar>(64L).value = value
        }
    var lPrevMotionYtoY: Int
        get() = memberAt<IntVar>(68L).value
        set(value) {
            memberAt<IntVar>(68L).value = value
        }
    var lPrevMotionYoffset: Int
        get() = memberAt<IntVar>(72L).value
        set(value) {
            memberAt<IntVar>(72L).value = value
        }
    var lPrevBlendCoef1: Int
        get() = memberAt<IntVar>(76L).value
        set(value) {
            memberAt<IntVar>(76L).value = value
        }
    var lPrevBlendCoef2: Int
        get() = memberAt<IntVar>(80L).value
        set(value) {
            memberAt<IntVar>(80L).value = value
        }
}

class WMT_VIDEOIMAGE_SAMPLE2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(108, 4)

    var dwMagic: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwStructSize: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwControlFlags: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwViewportWidth: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var dwViewportHeight: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var dwCurrImageWidth: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var dwCurrImageHeight: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var fCurrRegionX0: Float
        get() = memberAt<FloatVar>(28L).value
        set(value) {
            memberAt<FloatVar>(28L).value = value
        }
    var fCurrRegionY0: Float
        get() = memberAt<FloatVar>(32L).value
        set(value) {
            memberAt<FloatVar>(32L).value = value
        }
    var fCurrRegionWidth: Float
        get() = memberAt<FloatVar>(36L).value
        set(value) {
            memberAt<FloatVar>(36L).value = value
        }
    var fCurrRegionHeight: Float
        get() = memberAt<FloatVar>(40L).value
        set(value) {
            memberAt<FloatVar>(40L).value = value
        }
    var fCurrBlendCoef: Float
        get() = memberAt<FloatVar>(44L).value
        set(value) {
            memberAt<FloatVar>(44L).value = value
        }
    var dwPrevImageWidth: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var dwPrevImageHeight: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    var fPrevRegionX0: Float
        get() = memberAt<FloatVar>(56L).value
        set(value) {
            memberAt<FloatVar>(56L).value = value
        }
    var fPrevRegionY0: Float
        get() = memberAt<FloatVar>(60L).value
        set(value) {
            memberAt<FloatVar>(60L).value = value
        }
    var fPrevRegionWidth: Float
        get() = memberAt<FloatVar>(64L).value
        set(value) {
            memberAt<FloatVar>(64L).value = value
        }
    var fPrevRegionHeight: Float
        get() = memberAt<FloatVar>(68L).value
        set(value) {
            memberAt<FloatVar>(68L).value = value
        }
    var fPrevBlendCoef: Float
        get() = memberAt<FloatVar>(72L).value
        set(value) {
            memberAt<FloatVar>(72L).value = value
        }
    var dwEffectType: UInt
        get() = memberAt<UIntVar>(76L).value
        set(value) {
            memberAt<UIntVar>(76L).value = value
        }
    var dwNumEffectParas: UInt
        get() = memberAt<UIntVar>(80L).value
        set(value) {
            memberAt<UIntVar>(80L).value = value
        }
    var fEffectPara0: Float
        get() = memberAt<FloatVar>(84L).value
        set(value) {
            memberAt<FloatVar>(84L).value = value
        }
    var fEffectPara1: Float
        get() = memberAt<FloatVar>(88L).value
        set(value) {
            memberAt<FloatVar>(88L).value = value
        }
    var fEffectPara2: Float
        get() = memberAt<FloatVar>(92L).value
        set(value) {
            memberAt<FloatVar>(92L).value = value
        }
    var fEffectPara3: Float
        get() = memberAt<FloatVar>(96L).value
        set(value) {
            memberAt<FloatVar>(96L).value = value
        }
    var fEffectPara4: Float
        get() = memberAt<FloatVar>(100L).value
        set(value) {
            memberAt<FloatVar>(100L).value = value
        }
    var bKeepPrevImage: Int
        get() = memberAt<IntVar>(104L).value
        set(value) {
            memberAt<IntVar>(104L).value = value
        }
}

class WMT_WATERMARK_ENTRY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var wmetType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val clsid: GUID get() = memberAt(4L)
    var cbDisplayName: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var pwszDisplayName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

typealias WMT_WATERMARK_ENTRY_TYPE = Int

const val WMT_WMETYPE_AUDIO: Int = 1

const val WMT_WMETYPE_VIDEO: Int = 2

class WMT_WEBSTREAM_FORMAT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 2)

    var cbSize: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var cbSampleHeaderFixedData: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var wVersion: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    var wReserved: UShort
        get() = memberAt<UShortVar>(6L).value
        set(value) {
            memberAt<UShortVar>(6L).value = value
        }
}

class WMT_WEBSTREAM_SAMPLE_HEADER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(10, 2)

    var cbLength: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var wPart: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var cTotalParts: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    var wSampleType: UShort
        get() = memberAt<UShortVar>(6L).value
        set(value) {
            memberAt<UShortVar>(6L).value = value
        }
    val wszURL: CPointer<UShortVar> get() = arrayMemberAt(8L)
}

class WMVIDEOINFOHEADER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(88, 8)

    val rcSource: platform.windows.RECT get() = memberAt(0L)
    val rcTarget: platform.windows.RECT get() = memberAt(16L)
    var dwBitRate: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var dwBitErrorRate: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var AvgTimePerFrame: Long
        get() = memberAt<LongVar>(40L).value
        set(value) {
            memberAt<LongVar>(40L).value = value
        }
    val bmiHeader: windows.win32.graphics.gdi.BITMAPINFOHEADER get() = memberAt(48L)
}

class WMVIDEOINFOHEADER2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(112, 8)

    val rcSource: platform.windows.RECT get() = memberAt(0L)
    val rcTarget: platform.windows.RECT get() = memberAt(16L)
    var dwBitRate: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var dwBitErrorRate: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var AvgTimePerFrame: Long
        get() = memberAt<LongVar>(40L).value
        set(value) {
            memberAt<LongVar>(40L).value = value
        }
    var dwInterlaceFlags: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var dwCopyProtectFlags: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    var dwPictAspectRatioX: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var dwPictAspectRatioY: UInt
        get() = memberAt<UIntVar>(60L).value
        set(value) {
            memberAt<UIntVar>(60L).value = value
        }
    var dwReserved1: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    var dwReserved2: UInt
        get() = memberAt<UIntVar>(68L).value
        set(value) {
            memberAt<UIntVar>(68L).value = value
        }
    val bmiHeader: windows.win32.graphics.gdi.BITMAPINFOHEADER get() = memberAt(72L)
}

class WM_ADDRESS_ACCESSENTRY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var dwIPAddress: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwMask: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

typealias WM_AETYPE = Int

const val WM_AETYPE_INCLUDE: Int = 105

const val WM_AETYPE_EXCLUDE: Int = 101

class WM_CLIENT_PROPERTIES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var dwIPAddress: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwPort: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class WM_CLIENT_PROPERTIES_EX(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pwszIPAddress: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pwszPort: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pwszDNSName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

typealias WM_DM_INTERLACED_TYPE = Int

const val WM_DM_NOTINTERLACED: Int = 0

const val WM_DM_DEINTERLACE_NORMAL: Int = 1

const val WM_DM_DEINTERLACE_HALFSIZE: Int = 2

const val WM_DM_DEINTERLACE_HALFSIZEDOUBLERATE: Int = 3

const val WM_DM_DEINTERLACE_INVERSETELECINE: Int = 4

const val WM_DM_DEINTERLACE_VERTICALHALFSIZEDOUBLERATE: Int = 5

typealias WM_DM_IT_FIRST_FRAME_COHERENCY = Int

const val WM_DM_IT_DISABLE_COHERENT_MODE: Int = 0

const val WM_DM_IT_FIRST_FRAME_IN_CLIP_IS_AA_TOP: Int = 1

const val WM_DM_IT_FIRST_FRAME_IN_CLIP_IS_BB_TOP: Int = 2

const val WM_DM_IT_FIRST_FRAME_IN_CLIP_IS_BC_TOP: Int = 3

const val WM_DM_IT_FIRST_FRAME_IN_CLIP_IS_CD_TOP: Int = 4

const val WM_DM_IT_FIRST_FRAME_IN_CLIP_IS_DD_TOP: Int = 5

const val WM_DM_IT_FIRST_FRAME_IN_CLIP_IS_AA_BOTTOM: Int = 6

const val WM_DM_IT_FIRST_FRAME_IN_CLIP_IS_BB_BOTTOM: Int = 7

const val WM_DM_IT_FIRST_FRAME_IN_CLIP_IS_BC_BOTTOM: Int = 8

const val WM_DM_IT_FIRST_FRAME_IN_CLIP_IS_CD_BOTTOM: Int = 9

const val WM_DM_IT_FIRST_FRAME_IN_CLIP_IS_DD_BOTTOM: Int = 10

class WM_LEAKY_BUCKET_PAIR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 1)

    var dwBitrate: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var msBufferWindow: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class WM_MEDIA_TYPE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(88, 8)

    val majortype: GUID get() = memberAt(0L)
    val subtype: GUID get() = memberAt(16L)
    var bFixedSizeSamples: Int
        get() = memberAt<IntVar>(32L).value
        set(value) {
            memberAt<IntVar>(32L).value = value
        }
    var bTemporalCompression: Int
        get() = memberAt<IntVar>(36L).value
        set(value) {
            memberAt<IntVar>(36L).value = value
        }
    var lSampleSize: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    val formattype: GUID get() = memberAt(44L)
    var pUnk: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var cbFormat: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
    var pbFormat: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
}

class WM_PICTURE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(29, 1)

    var pwszMIMEType: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var bPictureType: UByte
        get() = memberAt<UByteVar>(8L).value
        set(value) {
            memberAt<UByteVar>(8L).value = value
        }
    var pwszDescription: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(9L).value
        set(value) {
            memberAt<COpaquePointerVar>(9L).value = value
        }
    var dwDataLen: UInt
        get() = memberAt<UIntVar>(17L).value
        set(value) {
            memberAt<UIntVar>(17L).value = value
        }
    var pbData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(21L).value
        set(value) {
            memberAt<COpaquePointerVar>(21L).value = value
        }
}

typealias WM_PLAYBACK_DRC_LEVEL = Int

const val WM_PLAYBACK_DRC_HIGH: Int = 0

const val WM_PLAYBACK_DRC_MEDIUM: Int = 1

const val WM_PLAYBACK_DRC_LOW: Int = 2

class WM_PORT_NUMBER_RANGE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 2)

    var wPortBegin: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var wPortEnd: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
}

class WM_READER_CLIENTINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var wszLang: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var wszBrowserUserAgent: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var wszBrowserWebPage: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var qwReserved: ULong
        get() = memberAt<ULongVar>(32L).value
        set(value) {
            memberAt<ULongVar>(32L).value = value
        }
    var pReserved: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var wszHostExe: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var qwHostVersion: ULong
        get() = memberAt<ULongVar>(56L).value
        set(value) {
            memberAt<ULongVar>(56L).value = value
        }
    var wszPlayerUserAgent: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
}

class WM_READER_STATISTICS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwBandwidth: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var cPacketsReceived: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var cPacketsRecovered: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var cPacketsLost: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var wQuality: UShort
        get() = memberAt<UShortVar>(20L).value
        set(value) {
            memberAt<UShortVar>(20L).value = value
        }
}

typealias WM_SFEX_TYPE = Int

const val WM_SFEX_NOTASYNCPOINT: Int = 2

const val WM_SFEX_DATALOSS: Int = 4

typealias WM_SF_TYPE = Int

const val WM_SF_CLEANPOINT: Int = 1

const val WM_SF_DISCONTINUITY: Int = 2

const val WM_SF_DATALOSS: Int = 4

class WM_STREAM_PRIORITY_RECORD(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(6, 2)

    var wStreamNumber: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var fMandatory: Int
        get() = memberAt<IntVar>(2L).value
        set(value) {
            memberAt<IntVar>(2L).value = value
        }
}

class WM_STREAM_TYPE_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 1)

    val guidMajorType: GUID get() = memberAt(0L)
    var cbFormat: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class WM_SYNCHRONISED_LYRICS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(22, 1)

    var bTimeStampFormat: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var bContentType: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var pwszContentDescriptor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(2L).value
        set(value) {
            memberAt<COpaquePointerVar>(2L).value = value
        }
    var dwLyricsLen: UInt
        get() = memberAt<UIntVar>(10L).value
        set(value) {
            memberAt<UIntVar>(10L).value = value
        }
    var pbLyrics: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(14L).value
        set(value) {
            memberAt<COpaquePointerVar>(14L).value = value
        }
}

class WM_USER_TEXT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 1)

    var pwszDescription: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pwszText: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class WM_USER_WEB_URL(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 1)

    var pwszDescription: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pwszURL: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class WM_WRITER_STATISTICS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    var qwSampleCount: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var qwByteCount: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var qwDroppedSampleCount: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var qwDroppedByteCount: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
    var dwCurrentBitrate: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var dwAverageBitrate: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var dwExpectedBitrate: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var dwCurrentSampleRate: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var dwAverageSampleRate: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var dwExpectedSampleRate: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
}

class WM_WRITER_STATISTICS_EX(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(28, 4)

    var dwBitratePlusOverhead: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwCurrentSampleDropRateInQueue: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwCurrentSampleDropRateInCodec: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwCurrentSampleDropRateInMultiplexer: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var dwTotalSampleDropsInQueue: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var dwTotalSampleDropsInCodec: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var dwTotalSampleDropsInMultiplexer: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
}

typealias _AM_ASFWRITERCONFIG_PARAM = Int

const val AM_CONFIGASFWRITER_PARAM_AUTOINDEX: Int = 1

const val AM_CONFIGASFWRITER_PARAM_MULTIPASS: Int = 2

const val AM_CONFIGASFWRITER_PARAM_DONTCOMPRESS: Int = 3

