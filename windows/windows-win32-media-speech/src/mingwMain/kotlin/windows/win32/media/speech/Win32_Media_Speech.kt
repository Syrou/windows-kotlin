@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.media.speech

import kotlinx.cinterop.*
import windows.runtime.*

const val SPDUI_EngineProperties: String = "EngineProperties"

const val SPDUI_AddRemoveWord: String = "AddRemoveWord"

const val SPDUI_UserTraining: String = "UserTraining"

const val SPDUI_MicTraining: String = "MicTraining"

const val SPDUI_RecoProfileProperties: String = "RecoProfileProperties"

const val SPDUI_AudioProperties: String = "AudioProperties"

const val SPDUI_AudioVolume: String = "AudioVolume"

const val SPDUI_UserEnrollment: String = "UserEnrollment"

const val SPDUI_ShareData: String = "ShareData"

const val SPDUI_Tutorial: String = "Tutorial"

const val SPREG_USER_ROOT: String = "HKEY_CURRENT_USER\\SOFTWARE\\Microsoft\\Speech"

const val SPREG_LOCAL_MACHINE_ROOT: String = "HKEY_LOCAL_MACHINE\\SOFTWARE\\Microsoft\\Speech"

const val SPCAT_AUDIOOUT: String = "HKEY_LOCAL_MACHINE\\SOFTWARE\\Microsoft\\Speech\\AudioOutput"

const val SPCAT_AUDIOIN: String = "HKEY_LOCAL_MACHINE\\SOFTWARE\\Microsoft\\Speech\\AudioInput"

const val SPCAT_VOICES: String = "HKEY_LOCAL_MACHINE\\SOFTWARE\\Microsoft\\Speech\\Voices"

const val SPCAT_RECOGNIZERS: String = "HKEY_LOCAL_MACHINE\\SOFTWARE\\Microsoft\\Speech\\Recognizers"

const val SPCAT_APPLEXICONS: String = "HKEY_LOCAL_MACHINE\\SOFTWARE\\Microsoft\\Speech\\AppLexicons"

const val SPCAT_PHONECONVERTERS: String = "HKEY_LOCAL_MACHINE\\SOFTWARE\\Microsoft\\Speech\\PhoneConverters"

const val SPCAT_TEXTNORMALIZERS: String = "HKEY_LOCAL_MACHINE\\SOFTWARE\\Microsoft\\Speech\\TextNormalizers"

const val SPCAT_RECOPROFILES: String = "HKEY_CURRENT_USER\\SOFTWARE\\Microsoft\\Speech\\RecoProfiles"

const val SPMMSYS_AUDIO_IN_TOKEN_ID: String = "HKEY_LOCAL_MACHINE\\SOFTWARE\\Microsoft\\Speech\\AudioInput\\TokenEnums\\MMAudioIn\\"

const val SPMMSYS_AUDIO_OUT_TOKEN_ID: String = "HKEY_LOCAL_MACHINE\\SOFTWARE\\Microsoft\\Speech\\AudioOutput\\TokenEnums\\MMAudioOut\\"

const val SPCURRENT_USER_LEXICON_TOKEN_ID: String = "HKEY_CURRENT_USER\\SOFTWARE\\Microsoft\\Speech\\CurrentUserLexicon"

const val SPCURRENT_USER_SHORTCUT_TOKEN_ID: String = "HKEY_CURRENT_USER\\SOFTWARE\\Microsoft\\Speech\\CurrentUserShortcut"

const val SPTOKENVALUE_CLSID: String = "CLSID"

const val SPTOKENKEY_FILES: String = "Files"

const val SPTOKENKEY_UI: String = "UI"

const val SPTOKENKEY_ATTRIBUTES: String = "Attributes"

const val SPTOKENKEY_RETAINEDAUDIO: String = "SecondsPerRetainedAudioEvent"

const val SPTOKENKEY_AUDIO_LATENCY_WARNING: String = "LatencyWarningThreshold"

const val SPTOKENKEY_AUDIO_LATENCY_TRUNCATE: String = "LatencyTruncateThreshold"

const val SPTOKENKEY_AUDIO_LATENCY_UPDATE_INTERVAL: String = "LatencyUpdateInterval"

const val SPVOICECATEGORY_TTSRATE: String = "DefaultTTSRate"

const val SPPROP_RESOURCE_USAGE: String = "ResourceUsage"

const val SPPROP_HIGH_CONFIDENCE_THRESHOLD: String = "HighConfidenceThreshold"

const val SPPROP_NORMAL_CONFIDENCE_THRESHOLD: String = "NormalConfidenceThreshold"

const val SPPROP_LOW_CONFIDENCE_THRESHOLD: String = "LowConfidenceThreshold"

const val SPPROP_RESPONSE_SPEED: String = "ResponseSpeed"

const val SPPROP_COMPLEX_RESPONSE_SPEED: String = "ComplexResponseSpeed"

const val SPPROP_ADAPTATION_ON: String = "AdaptationOn"

const val SPPROP_PERSISTED_BACKGROUND_ADAPTATION: String = "PersistedBackgroundAdaptation"

const val SPPROP_PERSISTED_LANGUAGE_MODEL_ADAPTATION: String = "PersistedLanguageModelAdaptation"

const val SPPROP_UX_IS_LISTENING: String = "UXIsListening"

const val SPTOPIC_SPELLING: String = "Spelling"

const val SPWILDCARD: String = "..."

const val SPDICTATION: String = "*"

const val SPINFDICTATION: String = "*+"

const val SPREG_SAFE_USER_TOKENS: String = "HKEY_LOCAL_MACHINE\\SOFTWARE\\Microsoft\\Speech\\UserTokens"

const val SP_LOW_CONFIDENCE: Int = -1

const val SP_NORMAL_CONFIDENCE: UInt = 0x0u

const val DEFAULT_WEIGHT: UInt = 0x1u

const val SP_MAX_WORD_LENGTH: UInt = 0x80u

const val SP_MAX_PRON_LENGTH: UInt = 0x180u

const val SP_EMULATE_RESULT: UInt = 0x40000000u

const val SP_STREAMPOS_ASAP: UInt = 0x0u

const val SP_STREAMPOS_REALTIME: Int = -1

const val SPRP_NORMAL: UInt = 0x0u

const val SP_MAX_LANGIDS: UInt = 0x14u

const val SPRECOEXTENSION: String = "RecoExtension"

const val SPALTERNATESCLSID: String = "AlternatesCLSID"

const val SR_LOCALIZED_DESCRIPTION: String = "Description"

const val SAPI_ERROR_BASE: UInt = 0x5000u

const val Speech_Default_Weight: Float = 1.0f

const val Speech_Max_Word_Length: Int = 128

const val Speech_Max_Pron_Length: Int = 384

const val Speech_StreamPos_Asap: Int = 0

const val Speech_StreamPos_RealTime: Int = -1

const val SpeechAllElements: Int = -1

typealias DISPIDSPRG = Int

const val DISPID_SRGId: Int = 1

const val DISPID_SRGRecoContext: Int = 2

const val DISPID_SRGState: Int = 3

const val DISPID_SRGRules: Int = 4

const val DISPID_SRGReset: Int = 5

const val DISPID_SRGCommit: Int = 6

const val DISPID_SRGCmdLoadFromFile: Int = 7

const val DISPID_SRGCmdLoadFromObject: Int = 8

const val DISPID_SRGCmdLoadFromResource: Int = 9

const val DISPID_SRGCmdLoadFromMemory: Int = 10

const val DISPID_SRGCmdLoadFromProprietaryGrammar: Int = 11

const val DISPID_SRGCmdSetRuleState: Int = 12

const val DISPID_SRGCmdSetRuleIdState: Int = 13

const val DISPID_SRGDictationLoad: Int = 14

const val DISPID_SRGDictationUnload: Int = 15

const val DISPID_SRGDictationSetState: Int = 16

const val DISPID_SRGSetWordSequenceData: Int = 17

const val DISPID_SRGSetTextSelection: Int = 18

const val DISPID_SRGIsPronounceable: Int = 19

typealias DISPIDSPTSI = Int

const val DISPIDSPTSI_ActiveOffset: Int = 1

const val DISPIDSPTSI_ActiveLength: Int = 2

const val DISPIDSPTSI_SelectionOffset: Int = 3

const val DISPIDSPTSI_SelectionLength: Int = 4

typealias DISPID_SpeechAudio = Int

const val DISPID_SAStatus: Int = 200

const val DISPID_SABufferInfo: Int = 201

const val DISPID_SADefaultFormat: Int = 202

const val DISPID_SAVolume: Int = 203

const val DISPID_SABufferNotifySize: Int = 204

const val DISPID_SAEventHandle: Int = 205

const val DISPID_SASetState: Int = 206

typealias DISPID_SpeechAudioBufferInfo = Int

const val DISPID_SABIMinNotification: Int = 1

const val DISPID_SABIBufferSize: Int = 2

const val DISPID_SABIEventBias: Int = 3

typealias DISPID_SpeechAudioFormat = Int

const val DISPID_SAFType: Int = 1

const val DISPID_SAFGuid: Int = 2

const val DISPID_SAFGetWaveFormatEx: Int = 3

const val DISPID_SAFSetWaveFormatEx: Int = 4

typealias DISPID_SpeechAudioStatus = Int

const val DISPID_SASFreeBufferSpace: Int = 1

const val DISPID_SASNonBlockingIO: Int = 2

const val DISPID_SASState: Int = 3

const val DISPID_SASCurrentSeekPosition: Int = 4

const val DISPID_SASCurrentDevicePosition: Int = 5

typealias DISPID_SpeechBaseStream = Int

const val DISPID_SBSFormat: Int = 1

const val DISPID_SBSRead: Int = 2

const val DISPID_SBSWrite: Int = 3

const val DISPID_SBSSeek: Int = 4

typealias DISPID_SpeechCustomStream = Int

const val DISPID_SCSBaseStream: Int = 100

typealias DISPID_SpeechDataKey = Int

const val DISPID_SDKSetBinaryValue: Int = 1

const val DISPID_SDKGetBinaryValue: Int = 2

const val DISPID_SDKSetStringValue: Int = 3

const val DISPID_SDKGetStringValue: Int = 4

const val DISPID_SDKSetLongValue: Int = 5

const val DISPID_SDKGetlongValue: Int = 6

const val DISPID_SDKOpenKey: Int = 7

const val DISPID_SDKCreateKey: Int = 8

const val DISPID_SDKDeleteKey: Int = 9

const val DISPID_SDKDeleteValue: Int = 10

const val DISPID_SDKEnumKeys: Int = 11

const val DISPID_SDKEnumValues: Int = 12

typealias DISPID_SpeechFileStream = Int

const val DISPID_SFSOpen: Int = 100

const val DISPID_SFSClose: Int = 101

typealias DISPID_SpeechGrammarRule = Int

const val DISPID_SGRAttributes: Int = 1

const val DISPID_SGRInitialState: Int = 2

const val DISPID_SGRName: Int = 3

const val DISPID_SGRId: Int = 4

const val DISPID_SGRClear: Int = 5

const val DISPID_SGRAddResource: Int = 6

const val DISPID_SGRAddState: Int = 7

typealias DISPID_SpeechGrammarRuleState = Int

const val DISPID_SGRSRule: Int = 1

const val DISPID_SGRSTransitions: Int = 2

const val DISPID_SGRSAddWordTransition: Int = 3

const val DISPID_SGRSAddRuleTransition: Int = 4

const val DISPID_SGRSAddSpecialTransition: Int = 5

typealias DISPID_SpeechGrammarRuleStateTransition = Int

const val DISPID_SGRSTType: Int = 1

const val DISPID_SGRSTText: Int = 2

const val DISPID_SGRSTRule: Int = 3

const val DISPID_SGRSTWeight: Int = 4

const val DISPID_SGRSTPropertyName: Int = 5

const val DISPID_SGRSTPropertyId: Int = 6

const val DISPID_SGRSTPropertyValue: Int = 7

const val DISPID_SGRSTNextState: Int = 8

typealias DISPID_SpeechGrammarRuleStateTransitions = Int

const val DISPID_SGRSTsCount: Int = 1

const val DISPID_SGRSTsItem: Int = 0

const val DISPID_SGRSTs_NewEnum: Int = -4

typealias DISPID_SpeechGrammarRules = Int

const val DISPID_SGRsCount: Int = 1

const val DISPID_SGRsDynamic: Int = 2

const val DISPID_SGRsAdd: Int = 3

const val DISPID_SGRsCommit: Int = 4

const val DISPID_SGRsCommitAndSave: Int = 5

const val DISPID_SGRsFindRule: Int = 6

const val DISPID_SGRsItem: Int = 0

const val DISPID_SGRs_NewEnum: Int = -4

typealias DISPID_SpeechLexicon = Int

const val DISPID_SLGenerationId: Int = 1

const val DISPID_SLGetWords: Int = 2

const val DISPID_SLAddPronunciation: Int = 3

const val DISPID_SLAddPronunciationByPhoneIds: Int = 4

const val DISPID_SLRemovePronunciation: Int = 5

const val DISPID_SLRemovePronunciationByPhoneIds: Int = 6

const val DISPID_SLGetPronunciations: Int = 7

const val DISPID_SLGetGenerationChange: Int = 8

typealias DISPID_SpeechLexiconProns = Int

const val DISPID_SLPsCount: Int = 1

const val DISPID_SLPsItem: Int = 0

const val DISPID_SLPs_NewEnum: Int = -4

typealias DISPID_SpeechLexiconPronunciation = Int

const val DISPID_SLPType: Int = 1

const val DISPID_SLPLangId: Int = 2

const val DISPID_SLPPartOfSpeech: Int = 3

const val DISPID_SLPPhoneIds: Int = 4

const val DISPID_SLPSymbolic: Int = 5

typealias DISPID_SpeechLexiconWord = Int

const val DISPID_SLWLangId: Int = 1

const val DISPID_SLWType: Int = 2

const val DISPID_SLWWord: Int = 3

const val DISPID_SLWPronunciations: Int = 4

typealias DISPID_SpeechLexiconWords = Int

const val DISPID_SLWsCount: Int = 1

const val DISPID_SLWsItem: Int = 0

const val DISPID_SLWs_NewEnum: Int = -4

typealias DISPID_SpeechMMSysAudio = Int

const val DISPID_SMSADeviceId: Int = 300

const val DISPID_SMSALineId: Int = 301

const val DISPID_SMSAMMHandle: Int = 302

typealias DISPID_SpeechMemoryStream = Int

const val DISPID_SMSSetData: Int = 100

const val DISPID_SMSGetData: Int = 101

typealias DISPID_SpeechObjectToken = Int

const val DISPID_SOTId: Int = 1

const val DISPID_SOTDataKey: Int = 2

const val DISPID_SOTCategory: Int = 3

const val DISPID_SOTGetDescription: Int = 4

const val DISPID_SOTSetId: Int = 5

const val DISPID_SOTGetAttribute: Int = 6

const val DISPID_SOTCreateInstance: Int = 7

const val DISPID_SOTRemove: Int = 8

const val DISPID_SOTGetStorageFileName: Int = 9

const val DISPID_SOTRemoveStorageFileName: Int = 10

const val DISPID_SOTIsUISupported: Int = 11

const val DISPID_SOTDisplayUI: Int = 12

const val DISPID_SOTMatchesAttributes: Int = 13

typealias DISPID_SpeechObjectTokenCategory = Int

const val DISPID_SOTCId: Int = 1

const val DISPID_SOTCDefault: Int = 2

const val DISPID_SOTCSetId: Int = 3

const val DISPID_SOTCGetDataKey: Int = 4

const val DISPID_SOTCEnumerateTokens: Int = 5

typealias DISPID_SpeechObjectTokens = Int

const val DISPID_SOTsCount: Int = 1

const val DISPID_SOTsItem: Int = 0

const val DISPID_SOTs_NewEnum: Int = -4

typealias DISPID_SpeechPhoneConverter = Int

const val DISPID_SPCLangId: Int = 1

const val DISPID_SPCPhoneToId: Int = 2

const val DISPID_SPCIdToPhone: Int = 3

typealias DISPID_SpeechPhraseAlternate = Int

const val DISPID_SPARecoResult: Int = 1

const val DISPID_SPAStartElementInResult: Int = 2

const val DISPID_SPANumberOfElementsInResult: Int = 3

const val DISPID_SPAPhraseInfo: Int = 4

const val DISPID_SPACommit: Int = 5

typealias DISPID_SpeechPhraseAlternates = Int

const val DISPID_SPAsCount: Int = 1

const val DISPID_SPAsItem: Int = 0

const val DISPID_SPAs_NewEnum: Int = -4

typealias DISPID_SpeechPhraseBuilder = Int

const val DISPID_SPPBRestorePhraseFromMemory: Int = 1

typealias DISPID_SpeechPhraseElement = Int

const val DISPID_SPEAudioTimeOffset: Int = 1

const val DISPID_SPEAudioSizeTime: Int = 2

const val DISPID_SPEAudioStreamOffset: Int = 3

const val DISPID_SPEAudioSizeBytes: Int = 4

const val DISPID_SPERetainedStreamOffset: Int = 5

const val DISPID_SPERetainedSizeBytes: Int = 6

const val DISPID_SPEDisplayText: Int = 7

const val DISPID_SPELexicalForm: Int = 8

const val DISPID_SPEPronunciation: Int = 9

const val DISPID_SPEDisplayAttributes: Int = 10

const val DISPID_SPERequiredConfidence: Int = 11

const val DISPID_SPEActualConfidence: Int = 12

const val DISPID_SPEEngineConfidence: Int = 13

typealias DISPID_SpeechPhraseElements = Int

const val DISPID_SPEsCount: Int = 1

const val DISPID_SPEsItem: Int = 0

const val DISPID_SPEs_NewEnum: Int = -4

typealias DISPID_SpeechPhraseInfo = Int

const val DISPID_SPILanguageId: Int = 1

const val DISPID_SPIGrammarId: Int = 2

const val DISPID_SPIStartTime: Int = 3

const val DISPID_SPIAudioStreamPosition: Int = 4

const val DISPID_SPIAudioSizeBytes: Int = 5

const val DISPID_SPIRetainedSizeBytes: Int = 6

const val DISPID_SPIAudioSizeTime: Int = 7

const val DISPID_SPIRule: Int = 8

const val DISPID_SPIProperties: Int = 9

const val DISPID_SPIElements: Int = 10

const val DISPID_SPIReplacements: Int = 11

const val DISPID_SPIEngineId: Int = 12

const val DISPID_SPIEnginePrivateData: Int = 13

const val DISPID_SPISaveToMemory: Int = 14

const val DISPID_SPIGetText: Int = 15

const val DISPID_SPIGetDisplayAttributes: Int = 16

typealias DISPID_SpeechPhraseProperties = Int

const val DISPID_SPPsCount: Int = 1

const val DISPID_SPPsItem: Int = 0

const val DISPID_SPPs_NewEnum: Int = -4

typealias DISPID_SpeechPhraseProperty = Int

const val DISPID_SPPName: Int = 1

const val DISPID_SPPId: Int = 2

const val DISPID_SPPValue: Int = 3

const val DISPID_SPPFirstElement: Int = 4

const val DISPID_SPPNumberOfElements: Int = 5

const val DISPID_SPPEngineConfidence: Int = 6

const val DISPID_SPPConfidence: Int = 7

const val DISPID_SPPParent: Int = 8

const val DISPID_SPPChildren: Int = 9

typealias DISPID_SpeechPhraseReplacement = Int

const val DISPID_SPRDisplayAttributes: Int = 1

const val DISPID_SPRText: Int = 2

const val DISPID_SPRFirstElement: Int = 3

const val DISPID_SPRNumberOfElements: Int = 4

typealias DISPID_SpeechPhraseReplacements = Int

const val DISPID_SPRsCount: Int = 1

const val DISPID_SPRsItem: Int = 0

const val DISPID_SPRs_NewEnum: Int = -4

typealias DISPID_SpeechPhraseRule = Int

const val DISPID_SPRuleName: Int = 1

const val DISPID_SPRuleId: Int = 2

const val DISPID_SPRuleFirstElement: Int = 3

const val DISPID_SPRuleNumberOfElements: Int = 4

const val DISPID_SPRuleParent: Int = 5

const val DISPID_SPRuleChildren: Int = 6

const val DISPID_SPRuleConfidence: Int = 7

const val DISPID_SPRuleEngineConfidence: Int = 8

typealias DISPID_SpeechPhraseRules = Int

const val DISPID_SPRulesCount: Int = 1

const val DISPID_SPRulesItem: Int = 0

const val DISPID_SPRules_NewEnum: Int = -4

typealias DISPID_SpeechRecoContext = Int

const val DISPID_SRCRecognizer: Int = 1

const val DISPID_SRCAudioInInterferenceStatus: Int = 2

const val DISPID_SRCRequestedUIType: Int = 3

const val DISPID_SRCVoice: Int = 4

const val DISPID_SRAllowVoiceFormatMatchingOnNextSet: Int = 5

const val DISPID_SRCVoicePurgeEvent: Int = 6

const val DISPID_SRCEventInterests: Int = 7

const val DISPID_SRCCmdMaxAlternates: Int = 8

const val DISPID_SRCState: Int = 9

const val DISPID_SRCRetainedAudio: Int = 10

const val DISPID_SRCRetainedAudioFormat: Int = 11

const val DISPID_SRCPause: Int = 12

const val DISPID_SRCResume: Int = 13

const val DISPID_SRCCreateGrammar: Int = 14

const val DISPID_SRCCreateResultFromMemory: Int = 15

const val DISPID_SRCBookmark: Int = 16

const val DISPID_SRCSetAdaptationData: Int = 17

typealias DISPID_SpeechRecoContextEvents = Int

const val DISPID_SRCEStartStream: Int = 1

const val DISPID_SRCEEndStream: Int = 2

const val DISPID_SRCEBookmark: Int = 3

const val DISPID_SRCESoundStart: Int = 4

const val DISPID_SRCESoundEnd: Int = 5

const val DISPID_SRCEPhraseStart: Int = 6

const val DISPID_SRCERecognition: Int = 7

const val DISPID_SRCEHypothesis: Int = 8

const val DISPID_SRCEPropertyNumberChange: Int = 9

const val DISPID_SRCEPropertyStringChange: Int = 10

const val DISPID_SRCEFalseRecognition: Int = 11

const val DISPID_SRCEInterference: Int = 12

const val DISPID_SRCERequestUI: Int = 13

const val DISPID_SRCERecognizerStateChange: Int = 14

const val DISPID_SRCEAdaptation: Int = 15

const val DISPID_SRCERecognitionForOtherContext: Int = 16

const val DISPID_SRCEAudioLevel: Int = 17

const val DISPID_SRCEEnginePrivate: Int = 18

typealias DISPID_SpeechRecoResult = Int

const val DISPID_SRRRecoContext: Int = 1

const val DISPID_SRRTimes: Int = 2

const val DISPID_SRRAudioFormat: Int = 3

const val DISPID_SRRPhraseInfo: Int = 4

const val DISPID_SRRAlternates: Int = 5

const val DISPID_SRRAudio: Int = 6

const val DISPID_SRRSpeakAudio: Int = 7

const val DISPID_SRRSaveToMemory: Int = 8

const val DISPID_SRRDiscardResultInfo: Int = 9

typealias DISPID_SpeechRecoResult2 = Int

const val DISPID_SRRSetTextFeedback: Int = 12

typealias DISPID_SpeechRecoResultTimes = Int

const val DISPID_SRRTStreamTime: Int = 1

const val DISPID_SRRTLength: Int = 2

const val DISPID_SRRTTickCount: Int = 3

const val DISPID_SRRTOffsetFromStart: Int = 4

typealias DISPID_SpeechRecognizer = Int

const val DISPID_SRRecognizer: Int = 1

const val DISPID_SRAllowAudioInputFormatChangesOnNextSet: Int = 2

const val DISPID_SRAudioInput: Int = 3

const val DISPID_SRAudioInputStream: Int = 4

const val DISPID_SRIsShared: Int = 5

const val DISPID_SRState: Int = 6

const val DISPID_SRStatus: Int = 7

const val DISPID_SRProfile: Int = 8

const val DISPID_SREmulateRecognition: Int = 9

const val DISPID_SRCreateRecoContext: Int = 10

const val DISPID_SRGetFormat: Int = 11

const val DISPID_SRSetPropertyNumber: Int = 12

const val DISPID_SRGetPropertyNumber: Int = 13

const val DISPID_SRSetPropertyString: Int = 14

const val DISPID_SRGetPropertyString: Int = 15

const val DISPID_SRIsUISupported: Int = 16

const val DISPID_SRDisplayUI: Int = 17

const val DISPID_SRGetRecognizers: Int = 18

const val DISPID_SVGetAudioInputs: Int = 19

const val DISPID_SVGetProfiles: Int = 20

typealias DISPID_SpeechRecognizerStatus = Int

const val DISPID_SRSAudioStatus: Int = 1

const val DISPID_SRSCurrentStreamPosition: Int = 2

const val DISPID_SRSCurrentStreamNumber: Int = 3

const val DISPID_SRSNumberOfActiveRules: Int = 4

const val DISPID_SRSClsidEngine: Int = 5

const val DISPID_SRSSupportedLanguages: Int = 6

typealias DISPID_SpeechVoice = Int

const val DISPID_SVStatus: Int = 1

const val DISPID_SVVoice: Int = 2

const val DISPID_SVAudioOutput: Int = 3

const val DISPID_SVAudioOutputStream: Int = 4

const val DISPID_SVRate: Int = 5

const val DISPID_SVVolume: Int = 6

const val DISPID_SVAllowAudioOuputFormatChangesOnNextSet: Int = 7

const val DISPID_SVEventInterests: Int = 8

const val DISPID_SVPriority: Int = 9

const val DISPID_SVAlertBoundary: Int = 10

const val DISPID_SVSyncronousSpeakTimeout: Int = 11

const val DISPID_SVSpeak: Int = 12

const val DISPID_SVSpeakStream: Int = 13

const val DISPID_SVPause: Int = 14

const val DISPID_SVResume: Int = 15

const val DISPID_SVSkip: Int = 16

const val DISPID_SVGetVoices: Int = 17

const val DISPID_SVGetAudioOutputs: Int = 18

const val DISPID_SVWaitUntilDone: Int = 19

const val DISPID_SVSpeakCompleteEvent: Int = 20

const val DISPID_SVIsUISupported: Int = 21

const val DISPID_SVDisplayUI: Int = 22

typealias DISPID_SpeechVoiceEvent = Int

const val DISPID_SVEStreamStart: Int = 1

const val DISPID_SVEStreamEnd: Int = 2

const val DISPID_SVEVoiceChange: Int = 3

const val DISPID_SVEBookmark: Int = 4

const val DISPID_SVEWord: Int = 5

const val DISPID_SVEPhoneme: Int = 6

const val DISPID_SVESentenceBoundary: Int = 7

const val DISPID_SVEViseme: Int = 8

const val DISPID_SVEAudioLevel: Int = 9

const val DISPID_SVEEnginePrivate: Int = 10

typealias DISPID_SpeechVoiceStatus = Int

const val DISPID_SVSCurrentStreamNumber: Int = 1

const val DISPID_SVSLastStreamNumberQueued: Int = 2

const val DISPID_SVSLastResult: Int = 3

const val DISPID_SVSRunningState: Int = 4

const val DISPID_SVSInputWordPosition: Int = 5

const val DISPID_SVSInputWordLength: Int = 6

const val DISPID_SVSInputSentencePosition: Int = 7

const val DISPID_SVSInputSentenceLength: Int = 8

const val DISPID_SVSLastBookmark: Int = 9

const val DISPID_SVSLastBookmarkId: Int = 10

const val DISPID_SVSPhonemeId: Int = 11

const val DISPID_SVSVisemeId: Int = 12

typealias DISPID_SpeechWaveFormatEx = Int

const val DISPID_SWFEFormatTag: Int = 1

const val DISPID_SWFEChannels: Int = 2

const val DISPID_SWFESamplesPerSec: Int = 3

const val DISPID_SWFEAvgBytesPerSec: Int = 4

const val DISPID_SWFEBlockAlign: Int = 5

const val DISPID_SWFEBitsPerSample: Int = 6

const val DISPID_SWFEExtraData: Int = 7

typealias DISPID_SpeechXMLRecoResult = Int

const val DISPID_SRRGetXMLResult: Int = 10

const val DISPID_SRRGetXMLErrorInfo: Int = 11

private fun abiIEnumSpObjectTokens_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIEnumSpObjectTokens_4(self: COpaquePointer?, a0: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIEnumSpObjectTokens_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIEnumSpObjectTokens_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEnumSpObjectTokens_7(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIEnumSpObjectTokens_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IEnumSpObjectTokens(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Next(celt: UInt, pelt: CPointer<*>?, pceltFetched: CPointer<*>?): Int = checkHresult(abiIEnumSpObjectTokens_3(ptr, celt, pelt, pceltFetched))
    fun Next(celt: UInt, pelt: CValuesRef<*>?, pceltFetched: CValuesRef<*>?): Int = memScoped { Next(celt, pelt?.getPointer(this), pceltFetched?.getPointer(this)) }
    fun Skip(celt: UInt): Int = checkHresult(abiIEnumSpObjectTokens_4(ptr, celt))
    fun Reset(): Int = checkHresult(abiIEnumSpObjectTokens_5(ptr))
    fun Clone(ppEnum: CPointer<*>?): Int = checkHresult(abiIEnumSpObjectTokens_6(ptr, ppEnum))
    fun Clone(ppEnum: CValuesRef<*>?): Int = memScoped { Clone(ppEnum?.getPointer(this)) }
    fun Item(Index: UInt, ppToken: CPointer<*>?): Int = checkHresult(abiIEnumSpObjectTokens_7(ptr, Index, ppToken))
    fun Item(Index: UInt, ppToken: CValuesRef<*>?): Int = memScoped { Item(Index, ppToken?.getPointer(this)) }
    fun GetCount(pCount: CPointer<*>?): Int = checkHresult(abiIEnumSpObjectTokens_8(ptr, pCount))
    fun GetCount(pCount: CValuesRef<*>?): Int = memScoped { GetCount(pCount?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6b64f9eu, 0x7fdau, 0x11d2u, 0xb4f200c04f797396uL)
    }
}

interface IEnumSpObjectTokensImpl {
    fun Next(celt: UInt, pelt: COpaquePointer?, pceltFetched: COpaquePointer?): Int
    fun Skip(celt: UInt): Int
    fun Reset(): Int
    fun Clone(ppEnum: COpaquePointer?): Int
    fun Item(Index: UInt, ppToken: COpaquePointer?): Int
    fun GetCount(pCount: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6b64f9eu, 0x7fdau, 0x11d2u, 0xb4f200c04f797396uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x6b64f9eu, 0x7fdau, 0x11d2u, 0xb4f200c04f797396uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IEnumSpObjectTokensImpl).Next(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IEnumSpObjectTokensImpl).Skip(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IEnumSpObjectTokensImpl).Reset() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEnumSpObjectTokensImpl).Clone(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IEnumSpObjectTokensImpl).Item(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEnumSpObjectTokensImpl).GetCount(a0) } },
            ))
        }
    }
}

private fun abiISpAudio_15(self: COpaquePointer?, a0: Int, a1: ULong): Int = method(self, 15).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, a1.toLong())

private fun abiISpAudio_16(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISpAudio_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpAudio_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpAudio_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpAudio_20(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISpAudio_21(self: COpaquePointer?): COpaquePointer? = method(self, 21).toCPointer<CFunction<(Long) -> Long>>()!!(address(self)).toCPointer<COpaque>()

private fun abiISpAudio_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpAudio_23(self: COpaquePointer?, a0: UInt): Int = method(self, 23).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiISpAudio_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpAudio_25(self: COpaquePointer?, a0: UInt): Int = method(self, 25).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class ISpAudio(ptr: COpaquePointer) : ISpStreamFormat(ptr) {
    fun SetState(NewState: Int, ullReserved: ULong): Int = checkHresult(abiISpAudio_15(ptr, NewState, ullReserved))
    fun SetFormat(rguidFmtId: CPointer<*>?, pWaveFormatEx: CPointer<*>?): Int = checkHresult(abiISpAudio_16(ptr, rguidFmtId, pWaveFormatEx))
    fun SetFormat(rguidFmtId: CValuesRef<*>?, pWaveFormatEx: CValuesRef<*>?): Int = memScoped { SetFormat(rguidFmtId?.getPointer(this), pWaveFormatEx?.getPointer(this)) }
    fun GetStatus(pStatus: CPointer<*>?): Int = checkHresult(abiISpAudio_17(ptr, pStatus))
    fun GetStatus(pStatus: CValuesRef<*>?): Int = memScoped { GetStatus(pStatus?.getPointer(this)) }
    fun SetBufferInfo(pBuffInfo: CPointer<*>?): Int = checkHresult(abiISpAudio_18(ptr, pBuffInfo))
    fun SetBufferInfo(pBuffInfo: CValuesRef<*>?): Int = memScoped { SetBufferInfo(pBuffInfo?.getPointer(this)) }
    fun GetBufferInfo(pBuffInfo: CPointer<*>?): Int = checkHresult(abiISpAudio_19(ptr, pBuffInfo))
    fun GetBufferInfo(pBuffInfo: CValuesRef<*>?): Int = memScoped { GetBufferInfo(pBuffInfo?.getPointer(this)) }
    fun GetDefaultFormat(pFormatId: CPointer<*>?, ppCoMemWaveFormatEx: CPointer<*>?): Int = checkHresult(abiISpAudio_20(ptr, pFormatId, ppCoMemWaveFormatEx))
    fun GetDefaultFormat(pFormatId: CValuesRef<*>?, ppCoMemWaveFormatEx: CValuesRef<*>?): Int = memScoped { GetDefaultFormat(pFormatId?.getPointer(this), ppCoMemWaveFormatEx?.getPointer(this)) }
    fun EventHandle(): COpaquePointer? = abiISpAudio_21(ptr)
    fun GetVolumeLevel(pLevel: CPointer<*>?): Int = checkHresult(abiISpAudio_22(ptr, pLevel))
    fun GetVolumeLevel(pLevel: CValuesRef<*>?): Int = memScoped { GetVolumeLevel(pLevel?.getPointer(this)) }
    fun SetVolumeLevel(Level: UInt): Int = checkHresult(abiISpAudio_23(ptr, Level))
    fun GetBufferNotifySize(pcbSize: CPointer<*>?): Int = checkHresult(abiISpAudio_24(ptr, pcbSize))
    fun GetBufferNotifySize(pcbSize: CValuesRef<*>?): Int = memScoped { GetBufferNotifySize(pcbSize?.getPointer(this)) }
    fun SetBufferNotifySize(cbSize: UInt): Int = checkHresult(abiISpAudio_25(ptr, cbSize))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc05c768fu, 0xfae8u, 0x4ec2u, 0x8e07338321c12452uL)
    }
}

interface ISpAudioImpl : ISpStreamFormatImpl {
    fun SetState(NewState: Int, ullReserved: ULong): Int
    fun SetFormat(rguidFmtId: COpaquePointer?, pWaveFormatEx: COpaquePointer?): Int
    fun GetStatus(pStatus: COpaquePointer?): Int
    fun SetBufferInfo(pBuffInfo: COpaquePointer?): Int
    fun GetBufferInfo(pBuffInfo: COpaquePointer?): Int
    fun GetDefaultFormat(pFormatId: COpaquePointer?, ppCoMemWaveFormatEx: COpaquePointer?): Int
    fun GetVolumeLevel(pLevel: COpaquePointer?): Int
    fun SetVolumeLevel(Level: UInt): Int
    fun GetBufferNotifySize(pcbSize: COpaquePointer?): Int
    fun SetBufferNotifySize(cbSize: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc05c768fu, 0xfae8u, 0x4ec2u, 0x8e07338321c12452uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc05c768fu, 0xfae8u, 0x4ec2u, 0x8e07338321c12452uL), guidOf(0xbed530beu, 0x2606u, 0x4f4du, 0xa1c054c5cda5566fuL), guidOf(0xcu, 0x0u, 0x0u, 0xc000000000000046uL), guidOf(0xc733a30u, 0x2a1cu, 0x11ceu, 0xade500aa0044773duL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISpAudioImpl).Read(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISpAudioImpl).Write(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Long, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISpAudioImpl).Seek(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ISpAudioImpl).SetSize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: ULong, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ISpAudioImpl).CopyTo(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ISpAudioImpl).Commit(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ISpAudioImpl).Revert() } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: UInt -> implemented(self) { (it as ISpAudioImpl).LockRegion(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: UInt -> implemented(self) { (it as ISpAudioImpl).UnlockRegion(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as ISpAudioImpl).Stat(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpAudioImpl).Clone(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISpAudioImpl).GetFormat(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: ULong -> implemented(self) { (it as ISpAudioImpl).SetState(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISpAudioImpl).SetFormat(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpAudioImpl).GetStatus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpAudioImpl).SetBufferInfo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpAudioImpl).GetBufferInfo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISpAudioImpl).GetDefaultFormat(a0, a1) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpAudioImpl).GetVolumeLevel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ISpAudioImpl).SetVolumeLevel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpAudioImpl).GetBufferNotifySize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ISpAudioImpl).SetBufferNotifySize(a0) } },
            ))
        }
    }
}

private fun abiISpCFGInterpreter_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISpCFGInterpreter_4(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt, a3: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt(), address(a3))

open class ISpCFGInterpreter(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun InitGrammar(pszGrammarName: CPointer<*>?, pvGrammarData: CPointer<*>?): Int = checkHresult(abiISpCFGInterpreter_3(ptr, pszGrammarName, pvGrammarData))
    fun InitGrammar(pszGrammarName: CValuesRef<*>?, pvGrammarData: CValuesRef<*>?): Int = memScoped { InitGrammar(pszGrammarName?.getPointer(this), pvGrammarData?.getPointer(this)) }
    fun Interpret(pPhrase: CPointer<*>?, ulFirstElement: UInt, ulCountOfElements: UInt, pSite: CPointer<*>?): Int = checkHresult(abiISpCFGInterpreter_4(ptr, pPhrase, ulFirstElement, ulCountOfElements, pSite))
    fun Interpret(pPhrase: CValuesRef<*>?, ulFirstElement: UInt, ulCountOfElements: UInt, pSite: CValuesRef<*>?): Int = memScoped { Interpret(pPhrase?.getPointer(this), ulFirstElement, ulCountOfElements, pSite?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf3d3f926u, 0x11fcu, 0x11d3u, 0xbb9700c04f8ee6c0uL)
    }
}

interface ISpCFGInterpreterImpl {
    fun InitGrammar(pszGrammarName: COpaquePointer?, pvGrammarData: COpaquePointer?): Int
    fun Interpret(pPhrase: COpaquePointer?, ulFirstElement: UInt, ulCountOfElements: UInt, pSite: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf3d3f926u, 0x11fcu, 0x11d3u, 0xbb9700c04f8ee6c0uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf3d3f926u, 0x11fcu, 0x11d3u, 0xbb9700c04f8ee6c0uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISpCFGInterpreterImpl).InitGrammar(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as ISpCFGInterpreterImpl).Interpret(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiISpCFGInterpreterSite_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpCFGInterpreterSite_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpCFGInterpreterSite_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class ISpCFGInterpreterSite(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun AddTextReplacement(pReplace: CPointer<*>?): Int = checkHresult(abiISpCFGInterpreterSite_3(ptr, pReplace))
    fun AddTextReplacement(pReplace: CValuesRef<*>?): Int = memScoped { AddTextReplacement(pReplace?.getPointer(this)) }
    fun AddProperty(pProperty: CPointer<*>?): Int = checkHresult(abiISpCFGInterpreterSite_4(ptr, pProperty))
    fun AddProperty(pProperty: CValuesRef<*>?): Int = memScoped { AddProperty(pProperty?.getPointer(this)) }
    fun GetResourceValue(pszResourceName: CPointer<*>?, ppCoMemResource: CPointer<*>?): Int = checkHresult(abiISpCFGInterpreterSite_5(ptr, pszResourceName, ppCoMemResource))
    fun GetResourceValue(pszResourceName: CValuesRef<*>?, ppCoMemResource: CValuesRef<*>?): Int = memScoped { GetResourceValue(pszResourceName?.getPointer(this), ppCoMemResource?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6a6ffad8u, 0x78b6u, 0x473du, 0xb84498152e4fb16buL)
    }
}

interface ISpCFGInterpreterSiteImpl {
    fun AddTextReplacement(pReplace: COpaquePointer?): Int
    fun AddProperty(pProperty: COpaquePointer?): Int
    fun GetResourceValue(pszResourceName: COpaquePointer?, ppCoMemResource: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6a6ffad8u, 0x78b6u, 0x473du, 0xb84498152e4fb16buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x6a6ffad8u, 0x78b6u, 0x473du, 0xb84498152e4fb16buL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpCFGInterpreterSiteImpl).AddTextReplacement(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpCFGInterpreterSiteImpl).AddProperty(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISpCFGInterpreterSiteImpl).GetResourceValue(a0, a1) } },
            ))
        }
    }
}

private fun abiISpContainerLexicon_9(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

open class ISpContainerLexicon(ptr: COpaquePointer) : ISpLexicon(ptr) {
    fun AddLexicon(pAddLexicon: CPointer<*>?, dwFlags: UInt): Int = checkHresult(abiISpContainerLexicon_9(ptr, pAddLexicon, dwFlags))
    fun AddLexicon(pAddLexicon: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { AddLexicon(pAddLexicon?.getPointer(this), dwFlags) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8565572fu, 0xc094u, 0x41ccu, 0xb56e10bd9c3ff044uL)
    }
}

interface ISpContainerLexiconImpl : ISpLexiconImpl {
    fun AddLexicon(pAddLexicon: COpaquePointer?, dwFlags: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8565572fu, 0xc094u, 0x41ccu, 0xb56e10bd9c3ff044uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x8565572fu, 0xc094u, 0x41ccu, 0xb56e10bd9c3ff044uL), guidOf(0xda41a7c2u, 0x5383u, 0x4db2u, 0x916b6c1719e3db58uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UShort, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as ISpContainerLexiconImpl).GetPronunciations(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UShort, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as ISpContainerLexiconImpl).AddPronunciation(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UShort, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as ISpContainerLexiconImpl).RemovePronunciation(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpContainerLexiconImpl).GetGeneration(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ISpContainerLexiconImpl).GetGenerationChange(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ISpContainerLexiconImpl).GetWords(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as ISpContainerLexiconImpl).AddLexicon(a0, a1) } },
            ))
        }
    }
}

private fun abiISpDataKey_3(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiISpDataKey_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiISpDataKey_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISpDataKey_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISpDataKey_7(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiISpDataKey_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISpDataKey_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISpDataKey_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISpDataKey_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpDataKey_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpDataKey_13(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiISpDataKey_14(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

open class ISpDataKey(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetData(pszValueName: CPointer<*>?, cbData: UInt, pData: CPointer<*>?): Int = checkHresult(abiISpDataKey_3(ptr, pszValueName, cbData, pData))
    fun SetData(pszValueName: CValuesRef<*>?, cbData: UInt, pData: CValuesRef<*>?): Int = memScoped { SetData(pszValueName?.getPointer(this), cbData, pData?.getPointer(this)) }
    fun GetData(pszValueName: CPointer<*>?, pcbData: CPointer<*>?, pData: CPointer<*>?): Int = checkHresult(abiISpDataKey_4(ptr, pszValueName, pcbData, pData))
    fun GetData(pszValueName: CValuesRef<*>?, pcbData: CValuesRef<*>?, pData: CValuesRef<*>?): Int = memScoped { GetData(pszValueName?.getPointer(this), pcbData?.getPointer(this), pData?.getPointer(this)) }
    fun SetStringValue(pszValueName: CPointer<*>?, pszValue: CPointer<*>?): Int = checkHresult(abiISpDataKey_5(ptr, pszValueName, pszValue))
    fun SetStringValue(pszValueName: CValuesRef<*>?, pszValue: CValuesRef<*>?): Int = memScoped { SetStringValue(pszValueName?.getPointer(this), pszValue?.getPointer(this)) }
    fun GetStringValue(pszValueName: CPointer<*>?, ppszValue: CPointer<*>?): Int = checkHresult(abiISpDataKey_6(ptr, pszValueName, ppszValue))
    fun GetStringValue(pszValueName: CValuesRef<*>?, ppszValue: CValuesRef<*>?): Int = memScoped { GetStringValue(pszValueName?.getPointer(this), ppszValue?.getPointer(this)) }
    fun SetDWORD(pszValueName: CPointer<*>?, dwValue: UInt): Int = checkHresult(abiISpDataKey_7(ptr, pszValueName, dwValue))
    fun SetDWORD(pszValueName: CValuesRef<*>?, dwValue: UInt): Int = memScoped { SetDWORD(pszValueName?.getPointer(this), dwValue) }
    fun GetDWORD(pszValueName: CPointer<*>?, pdwValue: CPointer<*>?): Int = checkHresult(abiISpDataKey_8(ptr, pszValueName, pdwValue))
    fun GetDWORD(pszValueName: CValuesRef<*>?, pdwValue: CValuesRef<*>?): Int = memScoped { GetDWORD(pszValueName?.getPointer(this), pdwValue?.getPointer(this)) }
    fun OpenKey(pszSubKeyName: CPointer<*>?, ppSubKey: CPointer<*>?): Int = checkHresult(abiISpDataKey_9(ptr, pszSubKeyName, ppSubKey))
    fun OpenKey(pszSubKeyName: CValuesRef<*>?, ppSubKey: CValuesRef<*>?): Int = memScoped { OpenKey(pszSubKeyName?.getPointer(this), ppSubKey?.getPointer(this)) }
    fun CreateKey(pszSubKey: CPointer<*>?, ppSubKey: CPointer<*>?): Int = checkHresult(abiISpDataKey_10(ptr, pszSubKey, ppSubKey))
    fun CreateKey(pszSubKey: CValuesRef<*>?, ppSubKey: CValuesRef<*>?): Int = memScoped { CreateKey(pszSubKey?.getPointer(this), ppSubKey?.getPointer(this)) }
    fun DeleteKey(pszSubKey: CPointer<*>?): Int = checkHresult(abiISpDataKey_11(ptr, pszSubKey))
    fun DeleteKey(pszSubKey: CValuesRef<*>?): Int = memScoped { DeleteKey(pszSubKey?.getPointer(this)) }
    fun DeleteValue(pszValueName: CPointer<*>?): Int = checkHresult(abiISpDataKey_12(ptr, pszValueName))
    fun DeleteValue(pszValueName: CValuesRef<*>?): Int = memScoped { DeleteValue(pszValueName?.getPointer(this)) }
    fun EnumKeys(Index: UInt, ppszSubKeyName: CPointer<*>?): Int = checkHresult(abiISpDataKey_13(ptr, Index, ppszSubKeyName))
    fun EnumKeys(Index: UInt, ppszSubKeyName: CValuesRef<*>?): Int = memScoped { EnumKeys(Index, ppszSubKeyName?.getPointer(this)) }
    fun EnumValues(Index: UInt, ppszValueName: CPointer<*>?): Int = checkHresult(abiISpDataKey_14(ptr, Index, ppszValueName))
    fun EnumValues(Index: UInt, ppszValueName: CValuesRef<*>?): Int = memScoped { EnumValues(Index, ppszValueName?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x14056581u, 0xe16cu, 0x11d2u, 0xbb9000c04f8ee6c0uL)
    }
}

interface ISpDataKeyImpl {
    fun SetData(pszValueName: COpaquePointer?, cbData: UInt, pData: COpaquePointer?): Int
    fun GetData(pszValueName: COpaquePointer?, pcbData: COpaquePointer?, pData: COpaquePointer?): Int
    fun SetStringValue(pszValueName: COpaquePointer?, pszValue: COpaquePointer?): Int
    fun GetStringValue(pszValueName: COpaquePointer?, ppszValue: COpaquePointer?): Int
    fun SetDWORD(pszValueName: COpaquePointer?, dwValue: UInt): Int
    fun GetDWORD(pszValueName: COpaquePointer?, pdwValue: COpaquePointer?): Int
    fun OpenKey(pszSubKeyName: COpaquePointer?, ppSubKey: COpaquePointer?): Int
    fun CreateKey(pszSubKey: COpaquePointer?, ppSubKey: COpaquePointer?): Int
    fun DeleteKey(pszSubKey: COpaquePointer?): Int
    fun DeleteValue(pszValueName: COpaquePointer?): Int
    fun EnumKeys(Index: UInt, ppszSubKeyName: COpaquePointer?): Int
    fun EnumValues(Index: UInt, ppszValueName: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x14056581u, 0xe16cu, 0x11d2u, 0xbb9000c04f8ee6c0uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x14056581u, 0xe16cu, 0x11d2u, 0xbb9000c04f8ee6c0uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISpDataKeyImpl).SetData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ISpDataKeyImpl).GetData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISpDataKeyImpl).SetStringValue(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISpDataKeyImpl).GetStringValue(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as ISpDataKeyImpl).SetDWORD(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISpDataKeyImpl).GetDWORD(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISpDataKeyImpl).OpenKey(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISpDataKeyImpl).CreateKey(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpDataKeyImpl).DeleteKey(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpDataKeyImpl).DeleteValue(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ISpDataKeyImpl).EnumKeys(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ISpDataKeyImpl).EnumValues(a0, a1) } },
            ))
        }
    }
}

private fun abiISpDisplayAlternates_3(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3))

private fun abiISpDisplayAlternates_4(self: COpaquePointer?, a0: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class ISpDisplayAlternates(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetDisplayAlternates(pPhrase: CPointer<*>?, cRequestCount: UInt, ppCoMemPhrases: CPointer<*>?, pcPhrasesReturned: CPointer<*>?): Int = checkHresult(abiISpDisplayAlternates_3(ptr, pPhrase, cRequestCount, ppCoMemPhrases, pcPhrasesReturned))
    fun GetDisplayAlternates(pPhrase: CValuesRef<*>?, cRequestCount: UInt, ppCoMemPhrases: CValuesRef<*>?, pcPhrasesReturned: CValuesRef<*>?): Int = memScoped { GetDisplayAlternates(pPhrase?.getPointer(this), cRequestCount, ppCoMemPhrases?.getPointer(this), pcPhrasesReturned?.getPointer(this)) }
    fun SetFullStopTrailSpace(ulTrailSpace: UInt): Int = checkHresult(abiISpDisplayAlternates_4(ptr, ulTrailSpace))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc8d7c7e2u, 0xddeu, 0x44b7u, 0xafe3b0c991fbeb5euL)
    }
}

interface ISpDisplayAlternatesImpl {
    fun GetDisplayAlternates(pPhrase: COpaquePointer?, cRequestCount: UInt, ppCoMemPhrases: COpaquePointer?, pcPhrasesReturned: COpaquePointer?): Int
    fun SetFullStopTrailSpace(ulTrailSpace: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc8d7c7e2u, 0xddeu, 0x44b7u, 0xafe3b0c991fbeb5euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc8d7c7e2u, 0xddeu, 0x44b7u, 0xafe3b0c991fbeb5euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ISpDisplayAlternatesImpl).GetDisplayAlternates(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ISpDisplayAlternatesImpl).SetFullStopTrailSpace(a0) } },
            ))
        }
    }
}

private fun abiISpEnginePronunciation_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: UShort, a4: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), a3.toInt(), address(a4))

private fun abiISpEnginePronunciation_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: UShort, a4: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), a3.toInt(), address(a4))

open class ISpEnginePronunciation(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Normalize(pszWord: CPointer<*>?, pszLeftContext: CPointer<*>?, pszRightContext: CPointer<*>?, LangID: UShort, pNormalizationList: CPointer<*>?): Int = checkHresult(abiISpEnginePronunciation_3(ptr, pszWord, pszLeftContext, pszRightContext, LangID, pNormalizationList))
    fun Normalize(pszWord: CValuesRef<*>?, pszLeftContext: CValuesRef<*>?, pszRightContext: CValuesRef<*>?, LangID: UShort, pNormalizationList: CValuesRef<*>?): Int = memScoped { Normalize(pszWord?.getPointer(this), pszLeftContext?.getPointer(this), pszRightContext?.getPointer(this), LangID, pNormalizationList?.getPointer(this)) }
    fun GetPronunciations(pszWord: CPointer<*>?, pszLeftContext: CPointer<*>?, pszRightContext: CPointer<*>?, LangID: UShort, pEnginePronunciationList: CPointer<*>?): Int = checkHresult(abiISpEnginePronunciation_4(ptr, pszWord, pszLeftContext, pszRightContext, LangID, pEnginePronunciationList))
    fun GetPronunciations(pszWord: CValuesRef<*>?, pszLeftContext: CValuesRef<*>?, pszRightContext: CValuesRef<*>?, LangID: UShort, pEnginePronunciationList: CValuesRef<*>?): Int = memScoped { GetPronunciations(pszWord?.getPointer(this), pszLeftContext?.getPointer(this), pszRightContext?.getPointer(this), LangID, pEnginePronunciationList?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc360ce4bu, 0x76d1u, 0x4214u, 0xad6852657d5083dauL)
    }
}

interface ISpEnginePronunciationImpl {
    fun Normalize(pszWord: COpaquePointer?, pszLeftContext: COpaquePointer?, pszRightContext: COpaquePointer?, LangID: UShort, pNormalizationList: COpaquePointer?): Int
    fun GetPronunciations(pszWord: COpaquePointer?, pszLeftContext: COpaquePointer?, pszRightContext: COpaquePointer?, LangID: UShort, pEnginePronunciationList: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc360ce4bu, 0x76d1u, 0x4214u, 0xad6852657d5083dauL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc360ce4bu, 0x76d1u, 0x4214u, 0xad6852657d5083dauL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: UShort, a4: COpaquePointer? -> implemented(self) { (it as ISpEnginePronunciationImpl).Normalize(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: UShort, a4: COpaquePointer? -> implemented(self) { (it as ISpEnginePronunciationImpl).GetPronunciations(a0, a1, a2, a3, a4) } },
            ))
        }
    }
}

private fun abiISpErrorLog_3(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?, a4: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Int, Long, Long, Int) -> Int>>()!!(address(self), a0, a1, address(a2), address(a3), a4.toInt())

open class ISpErrorLog(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun AddError(lLineNumber: Int, hr: Int, pszDescription: CPointer<*>?, pszHelpFile: CPointer<*>?, dwHelpContext: UInt): Int = checkHresult(abiISpErrorLog_3(ptr, lLineNumber, hr, pszDescription, pszHelpFile, dwHelpContext))
    fun AddError(lLineNumber: Int, hr: Int, pszDescription: CValuesRef<*>?, pszHelpFile: CValuesRef<*>?, dwHelpContext: UInt): Int = memScoped { AddError(lLineNumber, hr, pszDescription?.getPointer(this), pszHelpFile?.getPointer(this), dwHelpContext) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf4711347u, 0xe608u, 0x11d2u, 0xa08600c04f8ef9b5uL)
    }
}

interface ISpErrorLogImpl {
    fun AddError(lLineNumber: Int, hr: Int, pszDescription: COpaquePointer?, pszHelpFile: COpaquePointer?, dwHelpContext: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf4711347u, 0xe608u, 0x11d2u, 0xa08600c04f8ef9b5uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf4711347u, 0xe608u, 0x11d2u, 0xa08600c04f8ef9b5uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer?, a3: COpaquePointer?, a4: UInt -> implemented(self) { (it as ISpErrorLogImpl).AddError(a0, a1, a2, a3, a4) } },
            ))
        }
    }
}

private fun abiISpEventSink_3(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiISpEventSink_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ISpEventSink(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun AddEvents(pEventArray: CPointer<*>?, ulCount: UInt): Int = checkHresult(abiISpEventSink_3(ptr, pEventArray, ulCount))
    fun AddEvents(pEventArray: CValuesRef<*>?, ulCount: UInt): Int = memScoped { AddEvents(pEventArray?.getPointer(this), ulCount) }
    fun GetEventInterest(pullEventInterest: CPointer<*>?): Int = checkHresult(abiISpEventSink_4(ptr, pullEventInterest))
    fun GetEventInterest(pullEventInterest: CValuesRef<*>?): Int = memScoped { GetEventInterest(pullEventInterest?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbe7a9cc9u, 0x5f9eu, 0x11d2u, 0x960f00c04f8ee628uL)
    }
}

interface ISpEventSinkImpl {
    fun AddEvents(pEventArray: COpaquePointer?, ulCount: UInt): Int
    fun GetEventInterest(pullEventInterest: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbe7a9cc9u, 0x5f9eu, 0x11d2u, 0x960f00c04f8ee628uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xbe7a9cc9u, 0x5f9eu, 0x11d2u, 0x960f00c04f8ee628uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as ISpEventSinkImpl).AddEvents(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpEventSinkImpl).GetEventInterest(a0) } },
            ))
        }
    }
}

private fun abiISpEventSource_10(self: COpaquePointer?, a0: ULong, a1: ULong): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0.toLong(), a1.toLong())

private fun abiISpEventSource_11(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiISpEventSource_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ISpEventSource(ptr: COpaquePointer) : ISpNotifySource(ptr) {
    fun SetInterest(ullEventInterest: ULong, ullQueuedInterest: ULong): Int = checkHresult(abiISpEventSource_10(ptr, ullEventInterest, ullQueuedInterest))
    fun GetEvents(ulCount: UInt, pEventArray: CPointer<*>?, pulFetched: CPointer<*>?): Int = checkHresult(abiISpEventSource_11(ptr, ulCount, pEventArray, pulFetched))
    fun GetEvents(ulCount: UInt, pEventArray: CValuesRef<*>?, pulFetched: CValuesRef<*>?): Int = memScoped { GetEvents(ulCount, pEventArray?.getPointer(this), pulFetched?.getPointer(this)) }
    fun GetInfo(pInfo: CPointer<*>?): Int = checkHresult(abiISpEventSource_12(ptr, pInfo))
    fun GetInfo(pInfo: CValuesRef<*>?): Int = memScoped { GetInfo(pInfo?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbe7a9cceu, 0x5f9eu, 0x11d2u, 0x960f00c04f8ee628uL)
    }
}

interface ISpEventSourceImpl : ISpNotifySourceImpl {
    fun SetInterest(ullEventInterest: ULong, ullQueuedInterest: ULong): Int
    fun GetEvents(ulCount: UInt, pEventArray: COpaquePointer?, pulFetched: COpaquePointer?): Int
    fun GetInfo(pInfo: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbe7a9cceu, 0x5f9eu, 0x11d2u, 0x960f00c04f8ee628uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xbe7a9cceu, 0x5f9eu, 0x11d2u, 0x960f00c04f8ee628uL), guidOf(0x5eff4aefu, 0x8487u, 0x11d2u, 0x961c00c04f8ee628uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpEventSourceImpl).SetNotifySink(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: ULong, a3: Long -> implemented(self) { (it as ISpEventSourceImpl).SetNotifyWindowMessage(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: ULong, a2: Long -> implemented(self) { (it as ISpEventSourceImpl).SetNotifyCallbackFunction(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: ULong, a2: Long -> implemented(self) { (it as ISpEventSourceImpl).SetNotifyCallbackInterface(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ISpEventSourceImpl).SetNotifyWin32Event() } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ISpEventSourceImpl).WaitForNotifyEvent(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong -> implemented(self) { (it as ISpEventSourceImpl).SetInterest(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ISpEventSourceImpl).GetEvents(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpEventSourceImpl).GetInfo(a0) } },
            ))
        }
    }
}

private fun abiISpEventSource2_13(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

open class ISpEventSource2(ptr: COpaquePointer) : ISpEventSource(ptr) {
    fun GetEventsEx(ulCount: UInt, pEventArray: CPointer<*>?, pulFetched: CPointer<*>?): Int = checkHresult(abiISpEventSource2_13(ptr, ulCount, pEventArray, pulFetched))
    fun GetEventsEx(ulCount: UInt, pEventArray: CValuesRef<*>?, pulFetched: CValuesRef<*>?): Int = memScoped { GetEventsEx(ulCount, pEventArray?.getPointer(this), pulFetched?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2373a435u, 0x6a4bu, 0x429eu, 0xa6acd4231a61975buL)
    }
}

interface ISpEventSource2Impl : ISpEventSourceImpl {
    fun GetEventsEx(ulCount: UInt, pEventArray: COpaquePointer?, pulFetched: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2373a435u, 0x6a4bu, 0x429eu, 0xa6acd4231a61975buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2373a435u, 0x6a4bu, 0x429eu, 0xa6acd4231a61975buL), guidOf(0xbe7a9cceu, 0x5f9eu, 0x11d2u, 0x960f00c04f8ee628uL), guidOf(0x5eff4aefu, 0x8487u, 0x11d2u, 0x961c00c04f8ee628uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpEventSource2Impl).SetNotifySink(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: ULong, a3: Long -> implemented(self) { (it as ISpEventSource2Impl).SetNotifyWindowMessage(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: ULong, a2: Long -> implemented(self) { (it as ISpEventSource2Impl).SetNotifyCallbackFunction(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: ULong, a2: Long -> implemented(self) { (it as ISpEventSource2Impl).SetNotifyCallbackInterface(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ISpEventSource2Impl).SetNotifyWin32Event() } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ISpEventSource2Impl).WaitForNotifyEvent(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong -> implemented(self) { (it as ISpEventSource2Impl).SetInterest(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ISpEventSource2Impl).GetEvents(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpEventSource2Impl).GetInfo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ISpEventSource2Impl).GetEventsEx(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiISpGramCompBackend_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISpGramCompBackend_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ISpGramCompBackend(ptr: COpaquePointer) : ISpGrammarBuilder(ptr) {
    fun SetSaveObjects(pStream: CPointer<*>?, pErrorLog: CPointer<*>?): Int = checkHresult(abiISpGramCompBackend_11(ptr, pStream, pErrorLog))
    fun SetSaveObjects(pStream: CValuesRef<*>?, pErrorLog: CValuesRef<*>?): Int = memScoped { SetSaveObjects(pStream?.getPointer(this), pErrorLog?.getPointer(this)) }
    fun InitFromBinaryGrammar(pBinaryData: CPointer<*>?): Int = checkHresult(abiISpGramCompBackend_12(ptr, pBinaryData))
    fun InitFromBinaryGrammar(pBinaryData: CValuesRef<*>?): Int = memScoped { InitFromBinaryGrammar(pBinaryData?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3ddca27cu, 0x665cu, 0x4786u, 0x9f978c90c3488b61uL)
    }
}

interface ISpGramCompBackendImpl : ISpGrammarBuilderImpl {
    fun SetSaveObjects(pStream: COpaquePointer?, pErrorLog: COpaquePointer?): Int
    fun InitFromBinaryGrammar(pBinaryData: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3ddca27cu, 0x665cu, 0x4786u, 0x9f978c90c3488b61uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3ddca27cu, 0x665cu, 0x4786u, 0x9f978c90c3488b61uL), guidOf(0x8137828fu, 0x591au, 0x4a42u, 0xbe5849ea7ebaac68uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UShort -> implemented(self) { (it as ISpGramCompBackendImpl).ResetGrammar(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: Int, a4: COpaquePointer? -> implemented(self) { (it as ISpGramCompBackendImpl).GetRule(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpGramCompBackendImpl).ClearRule(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISpGramCompBackendImpl).CreateNewState(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: Int, a5: Float, a6: COpaquePointer? -> implemented(self) { (it as ISpGramCompBackendImpl).AddWordTransition(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: Float, a4: COpaquePointer? -> implemented(self) { (it as ISpGramCompBackendImpl).AddRuleTransition(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ISpGramCompBackendImpl).AddResource(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ISpGramCompBackendImpl).Commit(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISpGramCompBackendImpl).SetSaveObjects(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpGramCompBackendImpl).InitFromBinaryGrammar(a0) } },
            ))
        }
    }
}

private fun abiISpGrammarBuilder_3(self: COpaquePointer?, a0: UShort): Int = method(self, 3).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiISpGrammarBuilder_4(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt, a3: Int, a4: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt(), a3, address(a4))

private fun abiISpGrammarBuilder_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpGrammarBuilder_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISpGrammarBuilder_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: Int, a5: Float, a6: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long, Long, Int, Float, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), a4, a5, address(a6))

private fun abiISpGrammarBuilder_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: Float, a4: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long, Float, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), a3, address(a4))

private fun abiISpGrammarBuilder_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiISpGrammarBuilder_10(self: COpaquePointer?, a0: UInt): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class ISpGrammarBuilder(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun ResetGrammar(NewLanguage: UShort): Int = checkHresult(abiISpGrammarBuilder_3(ptr, NewLanguage))
    fun GetRule(pszRuleName: CPointer<*>?, dwRuleId: UInt, dwAttributes: UInt, fCreateIfNotExist: Int, phInitialState: CPointer<*>?): Int = checkHresult(abiISpGrammarBuilder_4(ptr, pszRuleName, dwRuleId, dwAttributes, fCreateIfNotExist, phInitialState))
    fun GetRule(pszRuleName: CValuesRef<*>?, dwRuleId: UInt, dwAttributes: UInt, fCreateIfNotExist: Int, phInitialState: CValuesRef<*>?): Int = memScoped { GetRule(pszRuleName?.getPointer(this), dwRuleId, dwAttributes, fCreateIfNotExist, phInitialState?.getPointer(this)) }
    fun ClearRule(hState: CPointer<*>?): Int = checkHresult(abiISpGrammarBuilder_5(ptr, hState))
    fun ClearRule(hState: CValuesRef<*>?): Int = memScoped { ClearRule(hState?.getPointer(this)) }
    fun CreateNewState(hState: CPointer<*>?, phState: CPointer<*>?): Int = checkHresult(abiISpGrammarBuilder_6(ptr, hState, phState))
    fun CreateNewState(hState: CValuesRef<*>?, phState: CValuesRef<*>?): Int = memScoped { CreateNewState(hState?.getPointer(this), phState?.getPointer(this)) }
    fun AddWordTransition(hFromState: CPointer<*>?, hToState: CPointer<*>?, psz: CPointer<*>?, pszSeparators: CPointer<*>?, eWordType: Int, Weight: Float, pPropInfo: CPointer<*>?): Int = checkHresult(abiISpGrammarBuilder_7(ptr, hFromState, hToState, psz, pszSeparators, eWordType, Weight, pPropInfo))
    fun AddWordTransition(hFromState: CValuesRef<*>?, hToState: CValuesRef<*>?, psz: CValuesRef<*>?, pszSeparators: CValuesRef<*>?, eWordType: Int, Weight: Float, pPropInfo: CValuesRef<*>?): Int = memScoped { AddWordTransition(hFromState?.getPointer(this), hToState?.getPointer(this), psz?.getPointer(this), pszSeparators?.getPointer(this), eWordType, Weight, pPropInfo?.getPointer(this)) }
    fun AddRuleTransition(hFromState: CPointer<*>?, hToState: CPointer<*>?, hRule: CPointer<*>?, Weight: Float, pPropInfo: CPointer<*>?): Int = checkHresult(abiISpGrammarBuilder_8(ptr, hFromState, hToState, hRule, Weight, pPropInfo))
    fun AddRuleTransition(hFromState: CValuesRef<*>?, hToState: CValuesRef<*>?, hRule: CValuesRef<*>?, Weight: Float, pPropInfo: CValuesRef<*>?): Int = memScoped { AddRuleTransition(hFromState?.getPointer(this), hToState?.getPointer(this), hRule?.getPointer(this), Weight, pPropInfo?.getPointer(this)) }
    fun AddResource(hRuleState: CPointer<*>?, pszResourceName: CPointer<*>?, pszResourceValue: CPointer<*>?): Int = checkHresult(abiISpGrammarBuilder_9(ptr, hRuleState, pszResourceName, pszResourceValue))
    fun AddResource(hRuleState: CValuesRef<*>?, pszResourceName: CValuesRef<*>?, pszResourceValue: CValuesRef<*>?): Int = memScoped { AddResource(hRuleState?.getPointer(this), pszResourceName?.getPointer(this), pszResourceValue?.getPointer(this)) }
    fun Commit(dwReserved: UInt): Int = checkHresult(abiISpGrammarBuilder_10(ptr, dwReserved))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8137828fu, 0x591au, 0x4a42u, 0xbe5849ea7ebaac68uL)
    }
}

interface ISpGrammarBuilderImpl {
    fun ResetGrammar(NewLanguage: UShort): Int
    fun GetRule(pszRuleName: COpaquePointer?, dwRuleId: UInt, dwAttributes: UInt, fCreateIfNotExist: Int, phInitialState: COpaquePointer?): Int
    fun ClearRule(hState: COpaquePointer?): Int
    fun CreateNewState(hState: COpaquePointer?, phState: COpaquePointer?): Int
    fun AddWordTransition(hFromState: COpaquePointer?, hToState: COpaquePointer?, psz: COpaquePointer?, pszSeparators: COpaquePointer?, eWordType: Int, Weight: Float, pPropInfo: COpaquePointer?): Int
    fun AddRuleTransition(hFromState: COpaquePointer?, hToState: COpaquePointer?, hRule: COpaquePointer?, Weight: Float, pPropInfo: COpaquePointer?): Int
    fun AddResource(hRuleState: COpaquePointer?, pszResourceName: COpaquePointer?, pszResourceValue: COpaquePointer?): Int
    fun Commit(dwReserved: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8137828fu, 0x591au, 0x4a42u, 0xbe5849ea7ebaac68uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x8137828fu, 0x591au, 0x4a42u, 0xbe5849ea7ebaac68uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UShort -> implemented(self) { (it as ISpGrammarBuilderImpl).ResetGrammar(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: Int, a4: COpaquePointer? -> implemented(self) { (it as ISpGrammarBuilderImpl).GetRule(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpGrammarBuilderImpl).ClearRule(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISpGrammarBuilderImpl).CreateNewState(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: Int, a5: Float, a6: COpaquePointer? -> implemented(self) { (it as ISpGrammarBuilderImpl).AddWordTransition(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: Float, a4: COpaquePointer? -> implemented(self) { (it as ISpGrammarBuilderImpl).AddRuleTransition(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ISpGrammarBuilderImpl).AddResource(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ISpGrammarBuilderImpl).Commit(a0) } },
            ))
        }
    }
}

private fun abiISpGrammarBuilder2_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), a3)

private fun abiISpGrammarBuilder2_4(self: COpaquePointer?, a0: Int): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class ISpGrammarBuilder2(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun AddTextSubset(hFromState: CPointer<*>?, hToState: CPointer<*>?, psz: CPointer<*>?, eMatchMode: Int): Int = checkHresult(abiISpGrammarBuilder2_3(ptr, hFromState, hToState, psz, eMatchMode))
    fun AddTextSubset(hFromState: CValuesRef<*>?, hToState: CValuesRef<*>?, psz: CValuesRef<*>?, eMatchMode: Int): Int = memScoped { AddTextSubset(hFromState?.getPointer(this), hToState?.getPointer(this), psz?.getPointer(this), eMatchMode) }
    fun SetPhoneticAlphabet(phoneticALphabet: Int): Int = checkHresult(abiISpGrammarBuilder2_4(ptr, phoneticALphabet))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8ab10026u, 0x20ccu, 0x4b20u, 0x8c22a49c9ba78f60uL)
    }
}

interface ISpGrammarBuilder2Impl {
    fun AddTextSubset(hFromState: COpaquePointer?, hToState: COpaquePointer?, psz: COpaquePointer?, eMatchMode: Int): Int
    fun SetPhoneticAlphabet(phoneticALphabet: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8ab10026u, 0x20ccu, 0x4b20u, 0x8c22a49c9ba78f60uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x8ab10026u, 0x20ccu, 0x4b20u, 0x8c22a49c9ba78f60uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: Int -> implemented(self) { (it as ISpGrammarBuilder2Impl).AddTextSubset(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ISpGrammarBuilder2Impl).SetPhoneticAlphabet(a0) } },
            ))
        }
    }
}

private fun abiISpGrammarCompiler_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4), a5.toInt())

open class ISpGrammarCompiler(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun CompileStream(pSource: CPointer<*>?, pDest: CPointer<*>?, pHeader: CPointer<*>?, pReserved: CPointer<*>?, pErrorLog: CPointer<*>?, dwFlags: UInt): Int = checkHresult(abiISpGrammarCompiler_3(ptr, pSource, pDest, pHeader, pReserved, pErrorLog, dwFlags))
    fun CompileStream(pSource: CValuesRef<*>?, pDest: CValuesRef<*>?, pHeader: CValuesRef<*>?, pReserved: CValuesRef<*>?, pErrorLog: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { CompileStream(pSource?.getPointer(this), pDest?.getPointer(this), pHeader?.getPointer(this), pReserved?.getPointer(this), pErrorLog?.getPointer(this), dwFlags) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb1e29d58u, 0xa675u, 0x11d2u, 0x830200c04f8ee6c0uL)
    }
}

interface ISpGrammarCompilerImpl {
    fun CompileStream(pSource: COpaquePointer?, pDest: COpaquePointer?, pHeader: COpaquePointer?, pReserved: COpaquePointer?, pErrorLog: COpaquePointer?, dwFlags: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb1e29d58u, 0xa675u, 0x11d2u, 0x830200c04f8ee6c0uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb1e29d58u, 0xa675u, 0x11d2u, 0x830200c04f8ee6c0uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: UInt -> implemented(self) { (it as ISpGrammarCompilerImpl).CompileStream(a0, a1, a2, a3, a4, a5) } },
            ))
        }
    }
}

private fun abiISpITNProcessor_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpITNProcessor_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ISpITNProcessor(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun LoadITNGrammar(pszCLSID: CPointer<*>?): Int = checkHresult(abiISpITNProcessor_3(ptr, pszCLSID))
    fun LoadITNGrammar(pszCLSID: CValuesRef<*>?): Int = memScoped { LoadITNGrammar(pszCLSID?.getPointer(this)) }
    fun ITNPhrase(pPhrase: CPointer<*>?): Int = checkHresult(abiISpITNProcessor_4(ptr, pPhrase))
    fun ITNPhrase(pPhrase: CValuesRef<*>?): Int = memScoped { ITNPhrase(pPhrase?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x12d7360fu, 0xa1c9u, 0x11d3u, 0xbc9000c04f72df9fuL)
    }
}

interface ISpITNProcessorImpl {
    fun LoadITNGrammar(pszCLSID: COpaquePointer?): Int
    fun ITNPhrase(pPhrase: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x12d7360fu, 0xa1c9u, 0x11d3u, 0xbc9000c04f72df9fuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x12d7360fu, 0xa1c9u, 0x11d3u, 0xbc9000c04f72df9fuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpITNProcessorImpl).LoadITNGrammar(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpITNProcessorImpl).ITNPhrase(a0) } },
            ))
        }
    }
}

private fun abiISpLexicon_3(self: COpaquePointer?, a0: CPointer<*>?, a1: UShort, a2: UInt, a3: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt(), address(a3))

private fun abiISpLexicon_4(self: COpaquePointer?, a0: CPointer<*>?, a1: UShort, a2: Int, a3: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2, address(a3))

private fun abiISpLexicon_5(self: COpaquePointer?, a0: CPointer<*>?, a1: UShort, a2: Int, a3: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2, address(a3))

private fun abiISpLexicon_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpLexicon_7(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiISpLexicon_8(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), address(a3))

open class ISpLexicon(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetPronunciations(pszWord: CPointer<*>?, LangID: UShort, dwFlags: UInt, pWordPronunciationList: CPointer<*>?): Int = checkHresult(abiISpLexicon_3(ptr, pszWord, LangID, dwFlags, pWordPronunciationList))
    fun GetPronunciations(pszWord: CValuesRef<*>?, LangID: UShort, dwFlags: UInt, pWordPronunciationList: CValuesRef<*>?): Int = memScoped { GetPronunciations(pszWord?.getPointer(this), LangID, dwFlags, pWordPronunciationList?.getPointer(this)) }
    fun AddPronunciation(pszWord: CPointer<*>?, LangID: UShort, ePartOfSpeech: Int, pszPronunciation: CPointer<*>?): Int = checkHresult(abiISpLexicon_4(ptr, pszWord, LangID, ePartOfSpeech, pszPronunciation))
    fun AddPronunciation(pszWord: CValuesRef<*>?, LangID: UShort, ePartOfSpeech: Int, pszPronunciation: CValuesRef<*>?): Int = memScoped { AddPronunciation(pszWord?.getPointer(this), LangID, ePartOfSpeech, pszPronunciation?.getPointer(this)) }
    fun RemovePronunciation(pszWord: CPointer<*>?, LangID: UShort, ePartOfSpeech: Int, pszPronunciation: CPointer<*>?): Int = checkHresult(abiISpLexicon_5(ptr, pszWord, LangID, ePartOfSpeech, pszPronunciation))
    fun RemovePronunciation(pszWord: CValuesRef<*>?, LangID: UShort, ePartOfSpeech: Int, pszPronunciation: CValuesRef<*>?): Int = memScoped { RemovePronunciation(pszWord?.getPointer(this), LangID, ePartOfSpeech, pszPronunciation?.getPointer(this)) }
    fun GetGeneration(pdwGeneration: CPointer<*>?): Int = checkHresult(abiISpLexicon_6(ptr, pdwGeneration))
    fun GetGeneration(pdwGeneration: CValuesRef<*>?): Int = memScoped { GetGeneration(pdwGeneration?.getPointer(this)) }
    fun GetGenerationChange(dwFlags: UInt, pdwGeneration: CPointer<*>?, pWordList: CPointer<*>?): Int = checkHresult(abiISpLexicon_7(ptr, dwFlags, pdwGeneration, pWordList))
    fun GetGenerationChange(dwFlags: UInt, pdwGeneration: CValuesRef<*>?, pWordList: CValuesRef<*>?): Int = memScoped { GetGenerationChange(dwFlags, pdwGeneration?.getPointer(this), pWordList?.getPointer(this)) }
    fun GetWords(dwFlags: UInt, pdwGeneration: CPointer<*>?, pdwCookie: CPointer<*>?, pWordList: CPointer<*>?): Int = checkHresult(abiISpLexicon_8(ptr, dwFlags, pdwGeneration, pdwCookie, pWordList))
    fun GetWords(dwFlags: UInt, pdwGeneration: CValuesRef<*>?, pdwCookie: CValuesRef<*>?, pWordList: CValuesRef<*>?): Int = memScoped { GetWords(dwFlags, pdwGeneration?.getPointer(this), pdwCookie?.getPointer(this), pWordList?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xda41a7c2u, 0x5383u, 0x4db2u, 0x916b6c1719e3db58uL)
    }
}

interface ISpLexiconImpl {
    fun GetPronunciations(pszWord: COpaquePointer?, LangID: UShort, dwFlags: UInt, pWordPronunciationList: COpaquePointer?): Int
    fun AddPronunciation(pszWord: COpaquePointer?, LangID: UShort, ePartOfSpeech: Int, pszPronunciation: COpaquePointer?): Int
    fun RemovePronunciation(pszWord: COpaquePointer?, LangID: UShort, ePartOfSpeech: Int, pszPronunciation: COpaquePointer?): Int
    fun GetGeneration(pdwGeneration: COpaquePointer?): Int
    fun GetGenerationChange(dwFlags: UInt, pdwGeneration: COpaquePointer?, pWordList: COpaquePointer?): Int
    fun GetWords(dwFlags: UInt, pdwGeneration: COpaquePointer?, pdwCookie: COpaquePointer?, pWordList: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xda41a7c2u, 0x5383u, 0x4db2u, 0x916b6c1719e3db58uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xda41a7c2u, 0x5383u, 0x4db2u, 0x916b6c1719e3db58uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UShort, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as ISpLexiconImpl).GetPronunciations(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UShort, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as ISpLexiconImpl).AddPronunciation(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UShort, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as ISpLexiconImpl).RemovePronunciation(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpLexiconImpl).GetGeneration(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ISpLexiconImpl).GetGenerationChange(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ISpLexiconImpl).GetWords(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiISpMMSysAudio_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpMMSysAudio_27(self: COpaquePointer?, a0: UInt): Int = method(self, 27).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiISpMMSysAudio_28(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpMMSysAudio_29(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpMMSysAudio_30(self: COpaquePointer?, a0: UInt): Int = method(self, 30).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class ISpMMSysAudio(ptr: COpaquePointer) : ISpAudio(ptr) {
    fun GetDeviceId(puDeviceId: CPointer<*>?): Int = checkHresult(abiISpMMSysAudio_26(ptr, puDeviceId))
    fun GetDeviceId(puDeviceId: CValuesRef<*>?): Int = memScoped { GetDeviceId(puDeviceId?.getPointer(this)) }
    fun SetDeviceId(uDeviceId: UInt): Int = checkHresult(abiISpMMSysAudio_27(ptr, uDeviceId))
    fun GetMMHandle(pHandle: CPointer<*>?): Int = checkHresult(abiISpMMSysAudio_28(ptr, pHandle))
    fun GetMMHandle(pHandle: CValuesRef<*>?): Int = memScoped { GetMMHandle(pHandle?.getPointer(this)) }
    fun GetLineId(puLineId: CPointer<*>?): Int = checkHresult(abiISpMMSysAudio_29(ptr, puLineId))
    fun GetLineId(puLineId: CValuesRef<*>?): Int = memScoped { GetLineId(puLineId?.getPointer(this)) }
    fun SetLineId(uLineId: UInt): Int = checkHresult(abiISpMMSysAudio_30(ptr, uLineId))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x15806f6eu, 0x1d70u, 0x4b48u, 0x98e63b1a007509abuL)
    }
}

interface ISpMMSysAudioImpl : ISpAudioImpl {
    fun GetDeviceId(puDeviceId: COpaquePointer?): Int
    fun SetDeviceId(uDeviceId: UInt): Int
    fun GetMMHandle(pHandle: COpaquePointer?): Int
    fun GetLineId(puLineId: COpaquePointer?): Int
    fun SetLineId(uLineId: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x15806f6eu, 0x1d70u, 0x4b48u, 0x98e63b1a007509abuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x15806f6eu, 0x1d70u, 0x4b48u, 0x98e63b1a007509abuL), guidOf(0xc05c768fu, 0xfae8u, 0x4ec2u, 0x8e07338321c12452uL), guidOf(0xbed530beu, 0x2606u, 0x4f4du, 0xa1c054c5cda5566fuL), guidOf(0xcu, 0x0u, 0x0u, 0xc000000000000046uL), guidOf(0xc733a30u, 0x2a1cu, 0x11ceu, 0xade500aa0044773duL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISpMMSysAudioImpl).Read(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISpMMSysAudioImpl).Write(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Long, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISpMMSysAudioImpl).Seek(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ISpMMSysAudioImpl).SetSize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: ULong, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ISpMMSysAudioImpl).CopyTo(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ISpMMSysAudioImpl).Commit(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ISpMMSysAudioImpl).Revert() } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: UInt -> implemented(self) { (it as ISpMMSysAudioImpl).LockRegion(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: UInt -> implemented(self) { (it as ISpMMSysAudioImpl).UnlockRegion(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as ISpMMSysAudioImpl).Stat(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpMMSysAudioImpl).Clone(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISpMMSysAudioImpl).GetFormat(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: ULong -> implemented(self) { (it as ISpMMSysAudioImpl).SetState(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISpMMSysAudioImpl).SetFormat(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpMMSysAudioImpl).GetStatus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpMMSysAudioImpl).SetBufferInfo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpMMSysAudioImpl).GetBufferInfo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISpMMSysAudioImpl).GetDefaultFormat(a0, a1) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpMMSysAudioImpl).GetVolumeLevel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ISpMMSysAudioImpl).SetVolumeLevel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpMMSysAudioImpl).GetBufferNotifySize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ISpMMSysAudioImpl).SetBufferNotifySize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpMMSysAudioImpl).GetDeviceId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ISpMMSysAudioImpl).SetDeviceId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpMMSysAudioImpl).GetMMHandle(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpMMSysAudioImpl).GetLineId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ISpMMSysAudioImpl).SetLineId(a0) } },
            ))
        }
    }
}

private fun abiISpNotifyCallback_0(self: COpaquePointer?, a0: ULong, a1: Long): Int = method(self, 0).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0.toLong(), a1)

open class ISpNotifyCallback(ptr: COpaquePointer) : ComObject(ptr) {
    fun NotifyCallback(wParam: ULong, lParam: Long): Int = checkHresult(abiISpNotifyCallback_0(ptr, wParam, lParam))
}

private fun abiISpNotifySink_3(self: COpaquePointer?): Int = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class ISpNotifySink(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Notify(): Int = checkHresult(abiISpNotifySink_3(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x259684dcu, 0x37c3u, 0x11d2u, 0x960300c04f8ee628uL)
    }
}

interface ISpNotifySinkImpl {
    fun Notify(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x259684dcu, 0x37c3u, 0x11d2u, 0x960300c04f8ee628uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x259684dcu, 0x37c3u, 0x11d2u, 0x960300c04f8ee628uL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ISpNotifySinkImpl).Notify() } },
            ))
        }
    }
}

private fun abiISpNotifySource_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpNotifySource_4(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: ULong, a3: Long): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toLong(), a3)

private fun abiISpNotifySource_5(self: COpaquePointer?, a0: CPointer<*>?, a1: ULong, a2: Long): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toLong(), a2)

private fun abiISpNotifySource_6(self: COpaquePointer?, a0: CPointer<*>?, a1: ULong, a2: Long): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toLong(), a2)

private fun abiISpNotifySource_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiISpNotifySource_8(self: COpaquePointer?, a0: UInt): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiISpNotifySource_9(self: COpaquePointer?): COpaquePointer? = method(self, 9).toCPointer<CFunction<(Long) -> Long>>()!!(address(self)).toCPointer<COpaque>()

open class ISpNotifySource(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetNotifySink(pNotifySink: CPointer<*>?): Int = checkHresult(abiISpNotifySource_3(ptr, pNotifySink))
    fun SetNotifySink(pNotifySink: CValuesRef<*>?): Int = memScoped { SetNotifySink(pNotifySink?.getPointer(this)) }
    fun SetNotifyWindowMessage(hWnd: CPointer<*>?, Msg: UInt, wParam: ULong, lParam: Long): Int = checkHresult(abiISpNotifySource_4(ptr, hWnd, Msg, wParam, lParam))
    fun SetNotifyWindowMessage(hWnd: CValuesRef<*>?, Msg: UInt, wParam: ULong, lParam: Long): Int = memScoped { SetNotifyWindowMessage(hWnd?.getPointer(this), Msg, wParam, lParam) }
    fun SetNotifyCallbackFunction(pfnCallback: CPointer<*>?, wParam: ULong, lParam: Long): Int = checkHresult(abiISpNotifySource_5(ptr, pfnCallback, wParam, lParam))
    fun SetNotifyCallbackFunction(pfnCallback: CValuesRef<*>?, wParam: ULong, lParam: Long): Int = memScoped { SetNotifyCallbackFunction(pfnCallback?.getPointer(this), wParam, lParam) }
    fun SetNotifyCallbackInterface(pSpCallback: CPointer<*>?, wParam: ULong, lParam: Long): Int = checkHresult(abiISpNotifySource_6(ptr, pSpCallback, wParam, lParam))
    fun SetNotifyCallbackInterface(pSpCallback: CValuesRef<*>?, wParam: ULong, lParam: Long): Int = memScoped { SetNotifyCallbackInterface(pSpCallback?.getPointer(this), wParam, lParam) }
    fun SetNotifyWin32Event(): Int = checkHresult(abiISpNotifySource_7(ptr))
    fun WaitForNotifyEvent(dwMilliseconds: UInt): Int = checkHresult(abiISpNotifySource_8(ptr, dwMilliseconds))
    fun GetNotifyEventHandle(): COpaquePointer? = abiISpNotifySource_9(ptr)

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5eff4aefu, 0x8487u, 0x11d2u, 0x961c00c04f8ee628uL)
    }
}

interface ISpNotifySourceImpl {
    fun SetNotifySink(pNotifySink: COpaquePointer?): Int
    fun SetNotifyWindowMessage(hWnd: COpaquePointer?, Msg: UInt, wParam: ULong, lParam: Long): Int
    fun SetNotifyCallbackFunction(pfnCallback: COpaquePointer?, wParam: ULong, lParam: Long): Int
    fun SetNotifyCallbackInterface(pSpCallback: COpaquePointer?, wParam: ULong, lParam: Long): Int
    fun SetNotifyWin32Event(): Int
    fun WaitForNotifyEvent(dwMilliseconds: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5eff4aefu, 0x8487u, 0x11d2u, 0x961c00c04f8ee628uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x5eff4aefu, 0x8487u, 0x11d2u, 0x961c00c04f8ee628uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpNotifySourceImpl).SetNotifySink(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: ULong, a3: Long -> implemented(self) { (it as ISpNotifySourceImpl).SetNotifyWindowMessage(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: ULong, a2: Long -> implemented(self) { (it as ISpNotifySourceImpl).SetNotifyCallbackFunction(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: ULong, a2: Long -> implemented(self) { (it as ISpNotifySourceImpl).SetNotifyCallbackInterface(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ISpNotifySourceImpl).SetNotifyWin32Event() } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ISpNotifySourceImpl).WaitForNotifyEvent(a0) } },
                null,
            ))
        }
    }
}

private fun abiISpNotifyTranslator_4(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: ULong, a3: Long): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toLong(), a3)

private fun abiISpNotifyTranslator_5(self: COpaquePointer?, a0: CPointer<*>?, a1: ULong, a2: Long): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toLong(), a2)

private fun abiISpNotifyTranslator_6(self: COpaquePointer?, a0: CPointer<*>?, a1: ULong, a2: Long): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toLong(), a2)

private fun abiISpNotifyTranslator_7(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiISpNotifyTranslator_8(self: COpaquePointer?, a0: UInt): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiISpNotifyTranslator_9(self: COpaquePointer?): COpaquePointer? = method(self, 9).toCPointer<CFunction<(Long) -> Long>>()!!(address(self)).toCPointer<COpaque>()

open class ISpNotifyTranslator(ptr: COpaquePointer) : ISpNotifySink(ptr) {
    fun InitWindowMessage(hWnd: CPointer<*>?, Msg: UInt, wParam: ULong, lParam: Long): Int = checkHresult(abiISpNotifyTranslator_4(ptr, hWnd, Msg, wParam, lParam))
    fun InitWindowMessage(hWnd: CValuesRef<*>?, Msg: UInt, wParam: ULong, lParam: Long): Int = memScoped { InitWindowMessage(hWnd?.getPointer(this), Msg, wParam, lParam) }
    fun InitCallback(pfnCallback: CPointer<*>?, wParam: ULong, lParam: Long): Int = checkHresult(abiISpNotifyTranslator_5(ptr, pfnCallback, wParam, lParam))
    fun InitCallback(pfnCallback: CValuesRef<*>?, wParam: ULong, lParam: Long): Int = memScoped { InitCallback(pfnCallback?.getPointer(this), wParam, lParam) }
    fun InitSpNotifyCallback(pSpCallback: CPointer<*>?, wParam: ULong, lParam: Long): Int = checkHresult(abiISpNotifyTranslator_6(ptr, pSpCallback, wParam, lParam))
    fun InitSpNotifyCallback(pSpCallback: CValuesRef<*>?, wParam: ULong, lParam: Long): Int = memScoped { InitSpNotifyCallback(pSpCallback?.getPointer(this), wParam, lParam) }
    fun InitWin32Event(hEvent: CPointer<*>?, fCloseHandleOnRelease: Int): Int = checkHresult(abiISpNotifyTranslator_7(ptr, hEvent, fCloseHandleOnRelease))
    fun InitWin32Event(hEvent: CValuesRef<*>?, fCloseHandleOnRelease: Int): Int = memScoped { InitWin32Event(hEvent?.getPointer(this), fCloseHandleOnRelease) }
    fun Wait(dwMilliseconds: UInt): Int = checkHresult(abiISpNotifyTranslator_8(ptr, dwMilliseconds))
    fun GetEventHandle(): COpaquePointer? = abiISpNotifyTranslator_9(ptr)

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xaca16614u, 0x5d3du, 0x11d2u, 0x960e00c04f8ee628uL)
    }
}

interface ISpNotifyTranslatorImpl : ISpNotifySinkImpl {
    fun InitWindowMessage(hWnd: COpaquePointer?, Msg: UInt, wParam: ULong, lParam: Long): Int
    fun InitCallback(pfnCallback: COpaquePointer?, wParam: ULong, lParam: Long): Int
    fun InitSpNotifyCallback(pSpCallback: COpaquePointer?, wParam: ULong, lParam: Long): Int
    fun InitWin32Event(hEvent: COpaquePointer?, fCloseHandleOnRelease: Int): Int
    fun Wait(dwMilliseconds: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xaca16614u, 0x5d3du, 0x11d2u, 0x960e00c04f8ee628uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xaca16614u, 0x5d3du, 0x11d2u, 0x960e00c04f8ee628uL), guidOf(0x259684dcu, 0x37c3u, 0x11d2u, 0x960300c04f8ee628uL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ISpNotifyTranslatorImpl).Notify() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: ULong, a3: Long -> implemented(self) { (it as ISpNotifyTranslatorImpl).InitWindowMessage(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: ULong, a2: Long -> implemented(self) { (it as ISpNotifyTranslatorImpl).InitCallback(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: ULong, a2: Long -> implemented(self) { (it as ISpNotifyTranslatorImpl).InitSpNotifyCallback(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as ISpNotifyTranslatorImpl).InitWin32Event(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ISpNotifyTranslatorImpl).Wait(a0) } },
                null,
            ))
        }
    }
}

private fun abiISpObjectToken_15(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2)

private fun abiISpObjectToken_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpObjectToken_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpObjectToken_18(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3))

private fun abiISpObjectToken_19(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: UInt, a4: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), a3.toInt(), address(a4))

private fun abiISpObjectToken_20(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int): Int = method(self, 20).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2)

private fun abiISpObjectToken_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpObjectToken_22(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3), address(a4))

private fun abiISpObjectToken_23(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: UInt, a5: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long, Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), a4.toInt(), address(a5))

private fun abiISpObjectToken_24(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class ISpObjectToken(ptr: COpaquePointer) : ISpDataKey(ptr) {
    fun SetId(pszCategoryId: CPointer<*>?, pszTokenId: CPointer<*>?, fCreateIfNotExist: Int): Int = checkHresult(abiISpObjectToken_15(ptr, pszCategoryId, pszTokenId, fCreateIfNotExist))
    fun SetId(pszCategoryId: CValuesRef<*>?, pszTokenId: CValuesRef<*>?, fCreateIfNotExist: Int): Int = memScoped { SetId(pszCategoryId?.getPointer(this), pszTokenId?.getPointer(this), fCreateIfNotExist) }
    fun GetId(ppszCoMemTokenId: CPointer<*>?): Int = checkHresult(abiISpObjectToken_16(ptr, ppszCoMemTokenId))
    fun GetId(ppszCoMemTokenId: CValuesRef<*>?): Int = memScoped { GetId(ppszCoMemTokenId?.getPointer(this)) }
    fun GetCategory(ppTokenCategory: CPointer<*>?): Int = checkHresult(abiISpObjectToken_17(ptr, ppTokenCategory))
    fun GetCategory(ppTokenCategory: CValuesRef<*>?): Int = memScoped { GetCategory(ppTokenCategory?.getPointer(this)) }
    fun CreateInstance(pUnkOuter: CPointer<*>?, dwClsContext: UInt, riid: CPointer<*>?, ppvObject: CPointer<*>?): Int = checkHresult(abiISpObjectToken_18(ptr, pUnkOuter, dwClsContext, riid, ppvObject))
    fun CreateInstance(pUnkOuter: CValuesRef<*>?, dwClsContext: UInt, riid: CValuesRef<*>?, ppvObject: CValuesRef<*>?): Int = memScoped { CreateInstance(pUnkOuter?.getPointer(this), dwClsContext, riid?.getPointer(this), ppvObject?.getPointer(this)) }
    fun GetStorageFileName(clsidCaller: CPointer<*>?, pszValueName: CPointer<*>?, pszFileNameSpecifier: CPointer<*>?, nFolder: UInt, ppszFilePath: CPointer<*>?): Int = checkHresult(abiISpObjectToken_19(ptr, clsidCaller, pszValueName, pszFileNameSpecifier, nFolder, ppszFilePath))
    fun GetStorageFileName(clsidCaller: CValuesRef<*>?, pszValueName: CValuesRef<*>?, pszFileNameSpecifier: CValuesRef<*>?, nFolder: UInt, ppszFilePath: CValuesRef<*>?): Int = memScoped { GetStorageFileName(clsidCaller?.getPointer(this), pszValueName?.getPointer(this), pszFileNameSpecifier?.getPointer(this), nFolder, ppszFilePath?.getPointer(this)) }
    fun RemoveStorageFileName(clsidCaller: CPointer<*>?, pszKeyName: CPointer<*>?, fDeleteFile: Int): Int = checkHresult(abiISpObjectToken_20(ptr, clsidCaller, pszKeyName, fDeleteFile))
    fun RemoveStorageFileName(clsidCaller: CValuesRef<*>?, pszKeyName: CValuesRef<*>?, fDeleteFile: Int): Int = memScoped { RemoveStorageFileName(clsidCaller?.getPointer(this), pszKeyName?.getPointer(this), fDeleteFile) }
    fun Remove(pclsidCaller: CPointer<*>?): Int = checkHresult(abiISpObjectToken_21(ptr, pclsidCaller))
    fun Remove(pclsidCaller: CValuesRef<*>?): Int = memScoped { Remove(pclsidCaller?.getPointer(this)) }
    fun IsUISupported(pszTypeOfUI: CPointer<*>?, pvExtraData: CPointer<*>?, cbExtraData: UInt, punkObject: CPointer<*>?, pfSupported: CPointer<*>?): Int = checkHresult(abiISpObjectToken_22(ptr, pszTypeOfUI, pvExtraData, cbExtraData, punkObject, pfSupported))
    fun IsUISupported(pszTypeOfUI: CValuesRef<*>?, pvExtraData: CValuesRef<*>?, cbExtraData: UInt, punkObject: CValuesRef<*>?, pfSupported: CValuesRef<*>?): Int = memScoped { IsUISupported(pszTypeOfUI?.getPointer(this), pvExtraData?.getPointer(this), cbExtraData, punkObject?.getPointer(this), pfSupported?.getPointer(this)) }
    fun DisplayUI(hwndParent: CPointer<*>?, pszTitle: CPointer<*>?, pszTypeOfUI: CPointer<*>?, pvExtraData: CPointer<*>?, cbExtraData: UInt, punkObject: CPointer<*>?): Int = checkHresult(abiISpObjectToken_23(ptr, hwndParent, pszTitle, pszTypeOfUI, pvExtraData, cbExtraData, punkObject))
    fun DisplayUI(hwndParent: CValuesRef<*>?, pszTitle: CValuesRef<*>?, pszTypeOfUI: CValuesRef<*>?, pvExtraData: CValuesRef<*>?, cbExtraData: UInt, punkObject: CValuesRef<*>?): Int = memScoped { DisplayUI(hwndParent?.getPointer(this), pszTitle?.getPointer(this), pszTypeOfUI?.getPointer(this), pvExtraData?.getPointer(this), cbExtraData, punkObject?.getPointer(this)) }
    fun MatchesAttributes(pszAttributes: CPointer<*>?, pfMatches: CPointer<*>?): Int = checkHresult(abiISpObjectToken_24(ptr, pszAttributes, pfMatches))
    fun MatchesAttributes(pszAttributes: CValuesRef<*>?, pfMatches: CValuesRef<*>?): Int = memScoped { MatchesAttributes(pszAttributes?.getPointer(this), pfMatches?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x14056589u, 0xe16cu, 0x11d2u, 0xbb9000c04f8ee6c0uL)
    }
}

interface ISpObjectTokenImpl : ISpDataKeyImpl {
    fun SetId(pszCategoryId: COpaquePointer?, pszTokenId: COpaquePointer?, fCreateIfNotExist: Int): Int
    fun GetId(ppszCoMemTokenId: COpaquePointer?): Int
    fun GetCategory(ppTokenCategory: COpaquePointer?): Int
    fun CreateInstance(pUnkOuter: COpaquePointer?, dwClsContext: UInt, riid: COpaquePointer?, ppvObject: COpaquePointer?): Int
    fun GetStorageFileName(clsidCaller: COpaquePointer?, pszValueName: COpaquePointer?, pszFileNameSpecifier: COpaquePointer?, nFolder: UInt, ppszFilePath: COpaquePointer?): Int
    fun RemoveStorageFileName(clsidCaller: COpaquePointer?, pszKeyName: COpaquePointer?, fDeleteFile: Int): Int
    fun Remove(pclsidCaller: COpaquePointer?): Int
    fun IsUISupported(pszTypeOfUI: COpaquePointer?, pvExtraData: COpaquePointer?, cbExtraData: UInt, punkObject: COpaquePointer?, pfSupported: COpaquePointer?): Int
    fun DisplayUI(hwndParent: COpaquePointer?, pszTitle: COpaquePointer?, pszTypeOfUI: COpaquePointer?, pvExtraData: COpaquePointer?, cbExtraData: UInt, punkObject: COpaquePointer?): Int
    fun MatchesAttributes(pszAttributes: COpaquePointer?, pfMatches: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x14056589u, 0xe16cu, 0x11d2u, 0xbb9000c04f8ee6c0uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x14056589u, 0xe16cu, 0x11d2u, 0xbb9000c04f8ee6c0uL), guidOf(0x14056581u, 0xe16cu, 0x11d2u, 0xbb9000c04f8ee6c0uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISpObjectTokenImpl).SetData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ISpObjectTokenImpl).GetData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISpObjectTokenImpl).SetStringValue(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISpObjectTokenImpl).GetStringValue(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as ISpObjectTokenImpl).SetDWORD(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISpObjectTokenImpl).GetDWORD(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISpObjectTokenImpl).OpenKey(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISpObjectTokenImpl).CreateKey(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpObjectTokenImpl).DeleteKey(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpObjectTokenImpl).DeleteValue(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ISpObjectTokenImpl).EnumKeys(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ISpObjectTokenImpl).EnumValues(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int -> implemented(self) { (it as ISpObjectTokenImpl).SetId(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpObjectTokenImpl).GetId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpObjectTokenImpl).GetCategory(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ISpObjectTokenImpl).CreateInstance(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISpObjectTokenImpl).GetStorageFileName(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int -> implemented(self) { (it as ISpObjectTokenImpl).RemoveStorageFileName(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpObjectTokenImpl).Remove(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ISpObjectTokenImpl).IsUISupported(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: UInt, a5: COpaquePointer? -> implemented(self) { (it as ISpObjectTokenImpl).DisplayUI(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISpObjectTokenImpl).MatchesAttributes(a0, a1) } },
            ))
        }
    }
}

private fun abiISpObjectTokenCategory_15(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiISpObjectTokenCategory_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpObjectTokenCategory_17(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiISpObjectTokenCategory_18(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiISpObjectTokenCategory_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpObjectTokenCategory_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ISpObjectTokenCategory(ptr: COpaquePointer) : ISpDataKey(ptr) {
    fun SetId(pszCategoryId: CPointer<*>?, fCreateIfNotExist: Int): Int = checkHresult(abiISpObjectTokenCategory_15(ptr, pszCategoryId, fCreateIfNotExist))
    fun SetId(pszCategoryId: CValuesRef<*>?, fCreateIfNotExist: Int): Int = memScoped { SetId(pszCategoryId?.getPointer(this), fCreateIfNotExist) }
    fun GetId(ppszCoMemCategoryId: CPointer<*>?): Int = checkHresult(abiISpObjectTokenCategory_16(ptr, ppszCoMemCategoryId))
    fun GetId(ppszCoMemCategoryId: CValuesRef<*>?): Int = memScoped { GetId(ppszCoMemCategoryId?.getPointer(this)) }
    fun GetDataKey(spdkl: Int, ppDataKey: CPointer<*>?): Int = checkHresult(abiISpObjectTokenCategory_17(ptr, spdkl, ppDataKey))
    fun GetDataKey(spdkl: Int, ppDataKey: CValuesRef<*>?): Int = memScoped { GetDataKey(spdkl, ppDataKey?.getPointer(this)) }
    fun EnumTokens(pzsReqAttribs: CPointer<*>?, pszOptAttribs: CPointer<*>?, ppEnum: CPointer<*>?): Int = checkHresult(abiISpObjectTokenCategory_18(ptr, pzsReqAttribs, pszOptAttribs, ppEnum))
    fun EnumTokens(pzsReqAttribs: CValuesRef<*>?, pszOptAttribs: CValuesRef<*>?, ppEnum: CValuesRef<*>?): Int = memScoped { EnumTokens(pzsReqAttribs?.getPointer(this), pszOptAttribs?.getPointer(this), ppEnum?.getPointer(this)) }
    fun SetDefaultTokenId(pszTokenId: CPointer<*>?): Int = checkHresult(abiISpObjectTokenCategory_19(ptr, pszTokenId))
    fun SetDefaultTokenId(pszTokenId: CValuesRef<*>?): Int = memScoped { SetDefaultTokenId(pszTokenId?.getPointer(this)) }
    fun GetDefaultTokenId(ppszCoMemTokenId: CPointer<*>?): Int = checkHresult(abiISpObjectTokenCategory_20(ptr, ppszCoMemTokenId))
    fun GetDefaultTokenId(ppszCoMemTokenId: CValuesRef<*>?): Int = memScoped { GetDefaultTokenId(ppszCoMemTokenId?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2d3d3845u, 0x39afu, 0x4850u, 0xbbf940b49780011duL)
    }
}

interface ISpObjectTokenCategoryImpl : ISpDataKeyImpl {
    fun SetId(pszCategoryId: COpaquePointer?, fCreateIfNotExist: Int): Int
    fun GetId(ppszCoMemCategoryId: COpaquePointer?): Int
    fun GetDataKey(spdkl: Int, ppDataKey: COpaquePointer?): Int
    fun EnumTokens(pzsReqAttribs: COpaquePointer?, pszOptAttribs: COpaquePointer?, ppEnum: COpaquePointer?): Int
    fun SetDefaultTokenId(pszTokenId: COpaquePointer?): Int
    fun GetDefaultTokenId(ppszCoMemTokenId: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2d3d3845u, 0x39afu, 0x4850u, 0xbbf940b49780011duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2d3d3845u, 0x39afu, 0x4850u, 0xbbf940b49780011duL), guidOf(0x14056581u, 0xe16cu, 0x11d2u, 0xbb9000c04f8ee6c0uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISpObjectTokenCategoryImpl).SetData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ISpObjectTokenCategoryImpl).GetData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISpObjectTokenCategoryImpl).SetStringValue(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISpObjectTokenCategoryImpl).GetStringValue(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as ISpObjectTokenCategoryImpl).SetDWORD(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISpObjectTokenCategoryImpl).GetDWORD(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISpObjectTokenCategoryImpl).OpenKey(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISpObjectTokenCategoryImpl).CreateKey(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpObjectTokenCategoryImpl).DeleteKey(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpObjectTokenCategoryImpl).DeleteValue(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ISpObjectTokenCategoryImpl).EnumKeys(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ISpObjectTokenCategoryImpl).EnumValues(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as ISpObjectTokenCategoryImpl).SetId(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpObjectTokenCategoryImpl).GetId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ISpObjectTokenCategoryImpl).GetDataKey(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ISpObjectTokenCategoryImpl).EnumTokens(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpObjectTokenCategoryImpl).SetDefaultTokenId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpObjectTokenCategoryImpl).GetDefaultTokenId(a0) } },
            ))
        }
    }
}

private fun abiISpObjectTokenEnumBuilder_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISpObjectTokenEnumBuilder_10(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiISpObjectTokenEnumBuilder_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiISpObjectTokenEnumBuilder_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpObjectTokenEnumBuilder_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ISpObjectTokenEnumBuilder(ptr: COpaquePointer) : IEnumSpObjectTokens(ptr) {
    fun SetAttribs(pszReqAttribs: CPointer<*>?, pszOptAttribs: CPointer<*>?): Int = checkHresult(abiISpObjectTokenEnumBuilder_9(ptr, pszReqAttribs, pszOptAttribs))
    fun SetAttribs(pszReqAttribs: CValuesRef<*>?, pszOptAttribs: CValuesRef<*>?): Int = memScoped { SetAttribs(pszReqAttribs?.getPointer(this), pszOptAttribs?.getPointer(this)) }
    fun AddTokens(cTokens: UInt, pToken: CPointer<*>?): Int = checkHresult(abiISpObjectTokenEnumBuilder_10(ptr, cTokens, pToken))
    fun AddTokens(cTokens: UInt, pToken: CValuesRef<*>?): Int = memScoped { AddTokens(cTokens, pToken?.getPointer(this)) }
    fun AddTokensFromDataKey(pDataKey: CPointer<*>?, pszSubKey: CPointer<*>?, pszCategoryId: CPointer<*>?): Int = checkHresult(abiISpObjectTokenEnumBuilder_11(ptr, pDataKey, pszSubKey, pszCategoryId))
    fun AddTokensFromDataKey(pDataKey: CValuesRef<*>?, pszSubKey: CValuesRef<*>?, pszCategoryId: CValuesRef<*>?): Int = memScoped { AddTokensFromDataKey(pDataKey?.getPointer(this), pszSubKey?.getPointer(this), pszCategoryId?.getPointer(this)) }
    fun AddTokensFromTokenEnum(pTokenEnum: CPointer<*>?): Int = checkHresult(abiISpObjectTokenEnumBuilder_12(ptr, pTokenEnum))
    fun AddTokensFromTokenEnum(pTokenEnum: CValuesRef<*>?): Int = memScoped { AddTokensFromTokenEnum(pTokenEnum?.getPointer(this)) }
    fun Sort(pszTokenIdToListFirst: CPointer<*>?): Int = checkHresult(abiISpObjectTokenEnumBuilder_13(ptr, pszTokenIdToListFirst))
    fun Sort(pszTokenIdToListFirst: CValuesRef<*>?): Int = memScoped { Sort(pszTokenIdToListFirst?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6b64f9fu, 0x7fdau, 0x11d2u, 0xb4f200c04f797396uL)
    }
}

interface ISpObjectTokenEnumBuilderImpl : IEnumSpObjectTokensImpl {
    fun SetAttribs(pszReqAttribs: COpaquePointer?, pszOptAttribs: COpaquePointer?): Int
    fun AddTokens(cTokens: UInt, pToken: COpaquePointer?): Int
    fun AddTokensFromDataKey(pDataKey: COpaquePointer?, pszSubKey: COpaquePointer?, pszCategoryId: COpaquePointer?): Int
    fun AddTokensFromTokenEnum(pTokenEnum: COpaquePointer?): Int
    fun Sort(pszTokenIdToListFirst: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6b64f9fu, 0x7fdau, 0x11d2u, 0xb4f200c04f797396uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x6b64f9fu, 0x7fdau, 0x11d2u, 0xb4f200c04f797396uL), guidOf(0x6b64f9eu, 0x7fdau, 0x11d2u, 0xb4f200c04f797396uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ISpObjectTokenEnumBuilderImpl).Next(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ISpObjectTokenEnumBuilderImpl).Skip(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ISpObjectTokenEnumBuilderImpl).Reset() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpObjectTokenEnumBuilderImpl).Clone(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ISpObjectTokenEnumBuilderImpl).Item(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpObjectTokenEnumBuilderImpl).GetCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISpObjectTokenEnumBuilderImpl).SetAttribs(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ISpObjectTokenEnumBuilderImpl).AddTokens(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ISpObjectTokenEnumBuilderImpl).AddTokensFromDataKey(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpObjectTokenEnumBuilderImpl).AddTokensFromTokenEnum(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpObjectTokenEnumBuilderImpl).Sort(a0) } },
            ))
        }
    }
}

private fun abiISpObjectTokenInit_25(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

open class ISpObjectTokenInit(ptr: COpaquePointer) : ISpObjectToken(ptr) {
    fun InitFromDataKey(pszCategoryId: CPointer<*>?, pszTokenId: CPointer<*>?, pDataKey: CPointer<*>?): Int = checkHresult(abiISpObjectTokenInit_25(ptr, pszCategoryId, pszTokenId, pDataKey))
    fun InitFromDataKey(pszCategoryId: CValuesRef<*>?, pszTokenId: CValuesRef<*>?, pDataKey: CValuesRef<*>?): Int = memScoped { InitFromDataKey(pszCategoryId?.getPointer(this), pszTokenId?.getPointer(this), pDataKey?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb8aab0cfu, 0x346fu, 0x49d8u, 0x9499c8b03f161d51uL)
    }
}

interface ISpObjectTokenInitImpl : ISpObjectTokenImpl {
    fun InitFromDataKey(pszCategoryId: COpaquePointer?, pszTokenId: COpaquePointer?, pDataKey: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb8aab0cfu, 0x346fu, 0x49d8u, 0x9499c8b03f161d51uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb8aab0cfu, 0x346fu, 0x49d8u, 0x9499c8b03f161d51uL), guidOf(0x14056589u, 0xe16cu, 0x11d2u, 0xbb9000c04f8ee6c0uL), guidOf(0x14056581u, 0xe16cu, 0x11d2u, 0xbb9000c04f8ee6c0uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISpObjectTokenInitImpl).SetData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ISpObjectTokenInitImpl).GetData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISpObjectTokenInitImpl).SetStringValue(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISpObjectTokenInitImpl).GetStringValue(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as ISpObjectTokenInitImpl).SetDWORD(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISpObjectTokenInitImpl).GetDWORD(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISpObjectTokenInitImpl).OpenKey(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISpObjectTokenInitImpl).CreateKey(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpObjectTokenInitImpl).DeleteKey(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpObjectTokenInitImpl).DeleteValue(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ISpObjectTokenInitImpl).EnumKeys(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ISpObjectTokenInitImpl).EnumValues(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int -> implemented(self) { (it as ISpObjectTokenInitImpl).SetId(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpObjectTokenInitImpl).GetId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpObjectTokenInitImpl).GetCategory(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ISpObjectTokenInitImpl).CreateInstance(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISpObjectTokenInitImpl).GetStorageFileName(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int -> implemented(self) { (it as ISpObjectTokenInitImpl).RemoveStorageFileName(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpObjectTokenInitImpl).Remove(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ISpObjectTokenInitImpl).IsUISupported(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: UInt, a5: COpaquePointer? -> implemented(self) { (it as ISpObjectTokenInitImpl).DisplayUI(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISpObjectTokenInitImpl).MatchesAttributes(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ISpObjectTokenInitImpl).InitFromDataKey(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiISpObjectWithToken_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpObjectWithToken_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ISpObjectWithToken(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetObjectToken(pToken: CPointer<*>?): Int = checkHresult(abiISpObjectWithToken_3(ptr, pToken))
    fun SetObjectToken(pToken: CValuesRef<*>?): Int = memScoped { SetObjectToken(pToken?.getPointer(this)) }
    fun GetObjectToken(ppToken: CPointer<*>?): Int = checkHresult(abiISpObjectWithToken_4(ptr, ppToken))
    fun GetObjectToken(ppToken: CValuesRef<*>?): Int = memScoped { GetObjectToken(ppToken?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5b559f40u, 0xe952u, 0x11d2u, 0xbb9100c04f8ee6c0uL)
    }
}

interface ISpObjectWithTokenImpl {
    fun SetObjectToken(pToken: COpaquePointer?): Int
    fun GetObjectToken(ppToken: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5b559f40u, 0xe952u, 0x11d2u, 0xbb9100c04f8ee6c0uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x5b559f40u, 0xe952u, 0x11d2u, 0xbb9100c04f8ee6c0uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpObjectWithTokenImpl).SetObjectToken(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpObjectWithTokenImpl).GetObjectToken(a0) } },
            ))
        }
    }
}

private fun abiISpPhoneConverter_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISpPhoneConverter_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class ISpPhoneConverter(ptr: COpaquePointer) : ISpObjectWithToken(ptr) {
    fun PhoneToId(pszPhone: CPointer<*>?, pId: CPointer<*>?): Int = checkHresult(abiISpPhoneConverter_5(ptr, pszPhone, pId))
    fun PhoneToId(pszPhone: CValuesRef<*>?, pId: CValuesRef<*>?): Int = memScoped { PhoneToId(pszPhone?.getPointer(this), pId?.getPointer(this)) }
    fun IdToPhone(pId: CPointer<*>?, pszPhone: CPointer<*>?): Int = checkHresult(abiISpPhoneConverter_6(ptr, pId, pszPhone))
    fun IdToPhone(pId: CValuesRef<*>?, pszPhone: CValuesRef<*>?): Int = memScoped { IdToPhone(pId?.getPointer(this), pszPhone?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8445c581u, 0xcacu, 0x4a38u, 0xabfe9b2ce2826455uL)
    }
}

interface ISpPhoneConverterImpl : ISpObjectWithTokenImpl {
    fun PhoneToId(pszPhone: COpaquePointer?, pId: COpaquePointer?): Int
    fun IdToPhone(pId: COpaquePointer?, pszPhone: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8445c581u, 0xcacu, 0x4a38u, 0xabfe9b2ce2826455uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x8445c581u, 0xcacu, 0x4a38u, 0xabfe9b2ce2826455uL), guidOf(0x5b559f40u, 0xe952u, 0x11d2u, 0xbb9100c04f8ee6c0uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpPhoneConverterImpl).SetObjectToken(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpPhoneConverterImpl).GetObjectToken(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISpPhoneConverterImpl).PhoneToId(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISpPhoneConverterImpl).IdToPhone(a0, a1) } },
            ))
        }
    }
}

private fun abiISpPhoneticAlphabetConverter_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpPhoneticAlphabetConverter_4(self: COpaquePointer?, a0: UShort): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiISpPhoneticAlphabetConverter_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt())

private fun abiISpPhoneticAlphabetConverter_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt())

private fun abiISpPhoneticAlphabetConverter_7(self: COpaquePointer?, a0: UInt, a1: Int, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1, address(a2))

open class ISpPhoneticAlphabetConverter(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetLangId(pLangID: CPointer<*>?): Int = checkHresult(abiISpPhoneticAlphabetConverter_3(ptr, pLangID))
    fun GetLangId(pLangID: CValuesRef<*>?): Int = memScoped { GetLangId(pLangID?.getPointer(this)) }
    fun SetLangId(LangID: UShort): Int = checkHresult(abiISpPhoneticAlphabetConverter_4(ptr, LangID))
    fun SAPI2UPS(pszSAPIId: CPointer<*>?, pszUPSId: CPointer<*>?, cMaxLength: UInt): Int = checkHresult(abiISpPhoneticAlphabetConverter_5(ptr, pszSAPIId, pszUPSId, cMaxLength))
    fun SAPI2UPS(pszSAPIId: CValuesRef<*>?, pszUPSId: CValuesRef<*>?, cMaxLength: UInt): Int = memScoped { SAPI2UPS(pszSAPIId?.getPointer(this), pszUPSId?.getPointer(this), cMaxLength) }
    fun UPS2SAPI(pszUPSId: CPointer<*>?, pszSAPIId: CPointer<*>?, cMaxLength: UInt): Int = checkHresult(abiISpPhoneticAlphabetConverter_6(ptr, pszUPSId, pszSAPIId, cMaxLength))
    fun UPS2SAPI(pszUPSId: CValuesRef<*>?, pszSAPIId: CValuesRef<*>?, cMaxLength: UInt): Int = memScoped { UPS2SAPI(pszUPSId?.getPointer(this), pszSAPIId?.getPointer(this), cMaxLength) }
    fun GetMaxConvertLength(cSrcLength: UInt, bSAPI2UPS: Int, pcMaxDestLength: CPointer<*>?): Int = checkHresult(abiISpPhoneticAlphabetConverter_7(ptr, cSrcLength, bSAPI2UPS, pcMaxDestLength))
    fun GetMaxConvertLength(cSrcLength: UInt, bSAPI2UPS: Int, pcMaxDestLength: CValuesRef<*>?): Int = memScoped { GetMaxConvertLength(cSrcLength, bSAPI2UPS, pcMaxDestLength?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x133adcd4u, 0x19b4u, 0x4020u, 0x9fdc842e78253b17uL)
    }
}

interface ISpPhoneticAlphabetConverterImpl {
    fun GetLangId(pLangID: COpaquePointer?): Int
    fun SetLangId(LangID: UShort): Int
    fun SAPI2UPS(pszSAPIId: COpaquePointer?, pszUPSId: COpaquePointer?, cMaxLength: UInt): Int
    fun UPS2SAPI(pszUPSId: COpaquePointer?, pszSAPIId: COpaquePointer?, cMaxLength: UInt): Int
    fun GetMaxConvertLength(cSrcLength: UInt, bSAPI2UPS: Int, pcMaxDestLength: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x133adcd4u, 0x19b4u, 0x4020u, 0x9fdc842e78253b17uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x133adcd4u, 0x19b4u, 0x4020u, 0x9fdc842e78253b17uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpPhoneticAlphabetConverterImpl).GetLangId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UShort -> implemented(self) { (it as ISpPhoneticAlphabetConverterImpl).SetLangId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as ISpPhoneticAlphabetConverterImpl).SAPI2UPS(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as ISpPhoneticAlphabetConverterImpl).UPS2SAPI(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as ISpPhoneticAlphabetConverterImpl).GetMaxConvertLength(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiISpPhoneticAlphabetSelection_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpPhoneticAlphabetSelection_4(self: COpaquePointer?, a0: Int): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class ISpPhoneticAlphabetSelection(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun IsAlphabetUPS(pfIsUPS: CPointer<*>?): Int = checkHresult(abiISpPhoneticAlphabetSelection_3(ptr, pfIsUPS))
    fun IsAlphabetUPS(pfIsUPS: CValuesRef<*>?): Int = memScoped { IsAlphabetUPS(pfIsUPS?.getPointer(this)) }
    fun SetAlphabetToUPS(fForceUPS: Int): Int = checkHresult(abiISpPhoneticAlphabetSelection_4(ptr, fForceUPS))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb2745efdu, 0x42ceu, 0x48cau, 0x81f1a96e02538a90uL)
    }
}

interface ISpPhoneticAlphabetSelectionImpl {
    fun IsAlphabetUPS(pfIsUPS: COpaquePointer?): Int
    fun SetAlphabetToUPS(fForceUPS: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb2745efdu, 0x42ceu, 0x48cau, 0x81f1a96e02538a90uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb2745efdu, 0x42ceu, 0x48cau, 0x81f1a96e02538a90uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpPhoneticAlphabetSelectionImpl).IsAlphabetUPS(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ISpPhoneticAlphabetSelectionImpl).SetAlphabetToUPS(a0) } },
            ))
        }
    }
}

private fun abiISpPhrase_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpPhrase_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpPhrase_5(self: COpaquePointer?, a0: UInt, a1: UInt, a2: Int, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Int, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), a2, address(a3), address(a4))

private fun abiISpPhrase_6(self: COpaquePointer?, a0: UInt): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class ISpPhrase(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetPhrase(ppCoMemPhrase: CPointer<*>?): Int = checkHresult(abiISpPhrase_3(ptr, ppCoMemPhrase))
    fun GetPhrase(ppCoMemPhrase: CValuesRef<*>?): Int = memScoped { GetPhrase(ppCoMemPhrase?.getPointer(this)) }
    fun GetSerializedPhrase(ppCoMemPhrase: CPointer<*>?): Int = checkHresult(abiISpPhrase_4(ptr, ppCoMemPhrase))
    fun GetSerializedPhrase(ppCoMemPhrase: CValuesRef<*>?): Int = memScoped { GetSerializedPhrase(ppCoMemPhrase?.getPointer(this)) }
    fun GetText(ulStart: UInt, ulCount: UInt, fUseTextReplacements: Int, ppszCoMemText: CPointer<*>?, pbDisplayAttributes: CPointer<*>?): Int = checkHresult(abiISpPhrase_5(ptr, ulStart, ulCount, fUseTextReplacements, ppszCoMemText, pbDisplayAttributes))
    fun GetText(ulStart: UInt, ulCount: UInt, fUseTextReplacements: Int, ppszCoMemText: CValuesRef<*>?, pbDisplayAttributes: CValuesRef<*>?): Int = memScoped { GetText(ulStart, ulCount, fUseTextReplacements, ppszCoMemText?.getPointer(this), pbDisplayAttributes?.getPointer(this)) }
    fun Discard(dwValueTypes: UInt): Int = checkHresult(abiISpPhrase_6(ptr, dwValueTypes))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1a5c0354u, 0xb621u, 0x4b5au, 0x8791d306ed379e53uL)
    }
}

interface ISpPhraseImpl {
    fun GetPhrase(ppCoMemPhrase: COpaquePointer?): Int
    fun GetSerializedPhrase(ppCoMemPhrase: COpaquePointer?): Int
    fun GetText(ulStart: UInt, ulCount: UInt, fUseTextReplacements: Int, ppszCoMemText: COpaquePointer?, pbDisplayAttributes: COpaquePointer?): Int
    fun Discard(dwValueTypes: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1a5c0354u, 0xb621u, 0x4b5au, 0x8791d306ed379e53uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x1a5c0354u, 0xb621u, 0x4b5au, 0x8791d306ed379e53uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpPhraseImpl).GetPhrase(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpPhraseImpl).GetSerializedPhrase(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: Int, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ISpPhraseImpl).GetText(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ISpPhraseImpl).Discard(a0) } },
            ))
        }
    }
}

private fun abiISpPhrase2_7(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiISpPhrase2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpPhrase2_9(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2))

open class ISpPhrase2(ptr: COpaquePointer) : ISpPhrase(ptr) {
    fun GetXMLResult(ppszCoMemXMLResult: CPointer<*>?, Options: Int): Int = checkHresult(abiISpPhrase2_7(ptr, ppszCoMemXMLResult, Options))
    fun GetXMLResult(ppszCoMemXMLResult: CValuesRef<*>?, Options: Int): Int = memScoped { GetXMLResult(ppszCoMemXMLResult?.getPointer(this), Options) }
    fun GetXMLErrorInfo(pSemanticErrorInfo: CPointer<*>?): Int = checkHresult(abiISpPhrase2_8(ptr, pSemanticErrorInfo))
    fun GetXMLErrorInfo(pSemanticErrorInfo: CValuesRef<*>?): Int = memScoped { GetXMLErrorInfo(pSemanticErrorInfo?.getPointer(this)) }
    fun GetAudio(ulStartElement: UInt, cElements: UInt, ppStream: CPointer<*>?): Int = checkHresult(abiISpPhrase2_9(ptr, ulStartElement, cElements, ppStream))
    fun GetAudio(ulStartElement: UInt, cElements: UInt, ppStream: CValuesRef<*>?): Int = memScoped { GetAudio(ulStartElement, cElements, ppStream?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf264da52u, 0xe457u, 0x4696u, 0xb856a737b717af79uL)
    }
}

interface ISpPhrase2Impl : ISpPhraseImpl {
    fun GetXMLResult(ppszCoMemXMLResult: COpaquePointer?, Options: Int): Int
    fun GetXMLErrorInfo(pSemanticErrorInfo: COpaquePointer?): Int
    fun GetAudio(ulStartElement: UInt, cElements: UInt, ppStream: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf264da52u, 0xe457u, 0x4696u, 0xb856a737b717af79uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf264da52u, 0xe457u, 0x4696u, 0xb856a737b717af79uL), guidOf(0x1a5c0354u, 0xb621u, 0x4b5au, 0x8791d306ed379e53uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpPhrase2Impl).GetPhrase(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpPhrase2Impl).GetSerializedPhrase(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: Int, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ISpPhrase2Impl).GetText(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ISpPhrase2Impl).Discard(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as ISpPhrase2Impl).GetXMLResult(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpPhrase2Impl).GetXMLErrorInfo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISpPhrase2Impl).GetAudio(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiISpPhraseAlt_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiISpPhraseAlt_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class ISpPhraseAlt(ptr: COpaquePointer) : ISpPhrase(ptr) {
    fun GetAltInfo(ppParent: CPointer<*>?, pulStartElementInParent: CPointer<*>?, pcElementsInParent: CPointer<*>?, pcElementsInAlt: CPointer<*>?): Int = checkHresult(abiISpPhraseAlt_7(ptr, ppParent, pulStartElementInParent, pcElementsInParent, pcElementsInAlt))
    fun GetAltInfo(ppParent: CValuesRef<*>?, pulStartElementInParent: CValuesRef<*>?, pcElementsInParent: CValuesRef<*>?, pcElementsInAlt: CValuesRef<*>?): Int = memScoped { GetAltInfo(ppParent?.getPointer(this), pulStartElementInParent?.getPointer(this), pcElementsInParent?.getPointer(this), pcElementsInAlt?.getPointer(this)) }
    fun Commit(): Int = checkHresult(abiISpPhraseAlt_8(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8fcebc98u, 0x4e49u, 0x4067u, 0x9c6cd86a0e092e3duL)
    }
}

interface ISpPhraseAltImpl : ISpPhraseImpl {
    fun GetAltInfo(ppParent: COpaquePointer?, pulStartElementInParent: COpaquePointer?, pcElementsInParent: COpaquePointer?, pcElementsInAlt: COpaquePointer?): Int
    fun Commit(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8fcebc98u, 0x4e49u, 0x4067u, 0x9c6cd86a0e092e3duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x8fcebc98u, 0x4e49u, 0x4067u, 0x9c6cd86a0e092e3duL), guidOf(0x1a5c0354u, 0xb621u, 0x4b5au, 0x8791d306ed379e53uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpPhraseAltImpl).GetPhrase(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpPhraseAltImpl).GetSerializedPhrase(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: Int, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ISpPhraseAltImpl).GetText(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ISpPhraseAltImpl).Discard(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ISpPhraseAltImpl).GetAltInfo(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ISpPhraseAltImpl).Commit() } },
            ))
        }
    }
}

private fun abiISpPhraseBuilder_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpPhraseBuilder_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpPhraseBuilder_9(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiISpPhraseBuilder_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiISpPhraseBuilder_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiISpPhraseBuilder_12(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

open class ISpPhraseBuilder(ptr: COpaquePointer) : ISpPhrase(ptr) {
    fun InitFromPhrase(pPhrase: CPointer<*>?): Int = checkHresult(abiISpPhraseBuilder_7(ptr, pPhrase))
    fun InitFromPhrase(pPhrase: CValuesRef<*>?): Int = memScoped { InitFromPhrase(pPhrase?.getPointer(this)) }
    fun InitFromSerializedPhrase(pPhrase: CPointer<*>?): Int = checkHresult(abiISpPhraseBuilder_8(ptr, pPhrase))
    fun InitFromSerializedPhrase(pPhrase: CValuesRef<*>?): Int = memScoped { InitFromSerializedPhrase(pPhrase?.getPointer(this)) }
    fun AddElements(cElements: UInt, pElement: CPointer<*>?): Int = checkHresult(abiISpPhraseBuilder_9(ptr, cElements, pElement))
    fun AddElements(cElements: UInt, pElement: CValuesRef<*>?): Int = memScoped { AddElements(cElements, pElement?.getPointer(this)) }
    fun AddRules(hParent: CPointer<*>?, pRule: CPointer<*>?, phNewRule: CPointer<*>?): Int = checkHresult(abiISpPhraseBuilder_10(ptr, hParent, pRule, phNewRule))
    fun AddRules(hParent: CValuesRef<*>?, pRule: CValuesRef<*>?, phNewRule: CValuesRef<*>?): Int = memScoped { AddRules(hParent?.getPointer(this), pRule?.getPointer(this), phNewRule?.getPointer(this)) }
    fun AddProperties(hParent: CPointer<*>?, pProperty: CPointer<*>?, phNewProperty: CPointer<*>?): Int = checkHresult(abiISpPhraseBuilder_11(ptr, hParent, pProperty, phNewProperty))
    fun AddProperties(hParent: CValuesRef<*>?, pProperty: CValuesRef<*>?, phNewProperty: CValuesRef<*>?): Int = memScoped { AddProperties(hParent?.getPointer(this), pProperty?.getPointer(this), phNewProperty?.getPointer(this)) }
    fun AddReplacements(cReplacements: UInt, pReplacements: CPointer<*>?): Int = checkHresult(abiISpPhraseBuilder_12(ptr, cReplacements, pReplacements))
    fun AddReplacements(cReplacements: UInt, pReplacements: CValuesRef<*>?): Int = memScoped { AddReplacements(cReplacements, pReplacements?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x88a3342au, 0xbedu, 0x4834u, 0x922b88d43173162fuL)
    }
}

interface ISpPhraseBuilderImpl : ISpPhraseImpl {
    fun InitFromPhrase(pPhrase: COpaquePointer?): Int
    fun InitFromSerializedPhrase(pPhrase: COpaquePointer?): Int
    fun AddElements(cElements: UInt, pElement: COpaquePointer?): Int
    fun AddRules(hParent: COpaquePointer?, pRule: COpaquePointer?, phNewRule: COpaquePointer?): Int
    fun AddProperties(hParent: COpaquePointer?, pProperty: COpaquePointer?, phNewProperty: COpaquePointer?): Int
    fun AddReplacements(cReplacements: UInt, pReplacements: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x88a3342au, 0xbedu, 0x4834u, 0x922b88d43173162fuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x88a3342au, 0xbedu, 0x4834u, 0x922b88d43173162fuL), guidOf(0x1a5c0354u, 0xb621u, 0x4b5au, 0x8791d306ed379e53uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpPhraseBuilderImpl).GetPhrase(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpPhraseBuilderImpl).GetSerializedPhrase(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: Int, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ISpPhraseBuilderImpl).GetText(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ISpPhraseBuilderImpl).Discard(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpPhraseBuilderImpl).InitFromPhrase(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpPhraseBuilderImpl).InitFromSerializedPhrase(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ISpPhraseBuilderImpl).AddElements(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ISpPhraseBuilderImpl).AddRules(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ISpPhraseBuilderImpl).AddProperties(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ISpPhraseBuilderImpl).AddReplacements(a0, a1) } },
            ))
        }
    }
}

private fun abiISpPrivateEngineCallEx_3(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3))

private fun abiISpPrivateEngineCallEx_4(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3))

open class ISpPrivateEngineCallEx(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun CallEngineSynchronize(pInFrame: CPointer<*>?, ulInFrameSize: UInt, ppCoMemOutFrame: CPointer<*>?, pulOutFrameSize: CPointer<*>?): Int = checkHresult(abiISpPrivateEngineCallEx_3(ptr, pInFrame, ulInFrameSize, ppCoMemOutFrame, pulOutFrameSize))
    fun CallEngineSynchronize(pInFrame: CValuesRef<*>?, ulInFrameSize: UInt, ppCoMemOutFrame: CValuesRef<*>?, pulOutFrameSize: CValuesRef<*>?): Int = memScoped { CallEngineSynchronize(pInFrame?.getPointer(this), ulInFrameSize, ppCoMemOutFrame?.getPointer(this), pulOutFrameSize?.getPointer(this)) }
    fun CallEngineImmediate(pInFrame: CPointer<*>?, ulInFrameSize: UInt, ppCoMemOutFrame: CPointer<*>?, pulOutFrameSize: CPointer<*>?): Int = checkHresult(abiISpPrivateEngineCallEx_4(ptr, pInFrame, ulInFrameSize, ppCoMemOutFrame, pulOutFrameSize))
    fun CallEngineImmediate(pInFrame: CValuesRef<*>?, ulInFrameSize: UInt, ppCoMemOutFrame: CValuesRef<*>?, pulOutFrameSize: CValuesRef<*>?): Int = memScoped { CallEngineImmediate(pInFrame?.getPointer(this), ulInFrameSize, ppCoMemOutFrame?.getPointer(this), pulOutFrameSize?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdefd682au, 0xfe0au, 0x42b9u, 0xbfa156d3d6cecfafuL)
    }
}

interface ISpPrivateEngineCallExImpl {
    fun CallEngineSynchronize(pInFrame: COpaquePointer?, ulInFrameSize: UInt, ppCoMemOutFrame: COpaquePointer?, pulOutFrameSize: COpaquePointer?): Int
    fun CallEngineImmediate(pInFrame: COpaquePointer?, ulInFrameSize: UInt, ppCoMemOutFrame: COpaquePointer?, pulOutFrameSize: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdefd682au, 0xfe0au, 0x42b9u, 0xbfa156d3d6cecfafuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xdefd682au, 0xfe0au, 0x42b9u, 0xbfa156d3d6cecfafuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ISpPrivateEngineCallExImpl).CallEngineSynchronize(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ISpPrivateEngineCallExImpl).CallEngineImmediate(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiISpProperties_3(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiISpProperties_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISpProperties_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISpProperties_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class ISpProperties(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetPropertyNum(pName: CPointer<*>?, lValue: Int): Int = checkHresult(abiISpProperties_3(ptr, pName, lValue))
    fun SetPropertyNum(pName: CValuesRef<*>?, lValue: Int): Int = memScoped { SetPropertyNum(pName?.getPointer(this), lValue) }
    fun GetPropertyNum(pName: CPointer<*>?, plValue: CPointer<*>?): Int = checkHresult(abiISpProperties_4(ptr, pName, plValue))
    fun GetPropertyNum(pName: CValuesRef<*>?, plValue: CValuesRef<*>?): Int = memScoped { GetPropertyNum(pName?.getPointer(this), plValue?.getPointer(this)) }
    fun SetPropertyString(pName: CPointer<*>?, pValue: CPointer<*>?): Int = checkHresult(abiISpProperties_5(ptr, pName, pValue))
    fun SetPropertyString(pName: CValuesRef<*>?, pValue: CValuesRef<*>?): Int = memScoped { SetPropertyString(pName?.getPointer(this), pValue?.getPointer(this)) }
    fun GetPropertyString(pName: CPointer<*>?, ppCoMemValue: CPointer<*>?): Int = checkHresult(abiISpProperties_6(ptr, pName, ppCoMemValue))
    fun GetPropertyString(pName: CValuesRef<*>?, ppCoMemValue: CValuesRef<*>?): Int = memScoped { GetPropertyString(pName?.getPointer(this), ppCoMemValue?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5b4fb971u, 0xb115u, 0x4de1u, 0xad97e482e3bf6ee4uL)
    }
}

interface ISpPropertiesImpl {
    fun SetPropertyNum(pName: COpaquePointer?, lValue: Int): Int
    fun GetPropertyNum(pName: COpaquePointer?, plValue: COpaquePointer?): Int
    fun SetPropertyString(pName: COpaquePointer?, pValue: COpaquePointer?): Int
    fun GetPropertyString(pName: COpaquePointer?, ppCoMemValue: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5b4fb971u, 0xb115u, 0x4de1u, 0xad97e482e3bf6ee4uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x5b4fb971u, 0xb115u, 0x4de1u, 0xad97e482e3bf6ee4uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as ISpPropertiesImpl).SetPropertyNum(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISpPropertiesImpl).GetPropertyNum(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISpPropertiesImpl).SetPropertyString(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISpPropertiesImpl).GetPropertyString(a0, a1) } },
            ))
        }
    }
}

private fun abiISpRecoContext_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpRecoContext_14(self: COpaquePointer?, a0: ULong, a1: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0.toLong(), address(a1))

private fun abiISpRecoContext_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpRecoContext_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpRecoContext_17(self: COpaquePointer?, a0: UInt): Int = method(self, 17).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiISpRecoContext_18(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

private fun abiISpRecoContext_19(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiISpRecoContext_20(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISpRecoContext_21(self: COpaquePointer?, a0: Int, a1: ULong, a2: Long): Int = method(self, 21).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, a1.toLong(), a2)

private fun abiISpRecoContext_22(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 22).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiISpRecoContext_23(self: COpaquePointer?, a0: UInt): Int = method(self, 23).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiISpRecoContext_24(self: COpaquePointer?, a0: UInt): Int = method(self, 24).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiISpRecoContext_25(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 25).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiISpRecoContext_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpRecoContext_27(self: COpaquePointer?, a0: ULong): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0.toLong())

private fun abiISpRecoContext_28(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpRecoContext_29(self: COpaquePointer?, a0: Int): Int = method(self, 29).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiISpRecoContext_30(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ISpRecoContext(ptr: COpaquePointer) : ISpEventSource(ptr) {
    fun GetRecognizer(ppRecognizer: CPointer<*>?): Int = checkHresult(abiISpRecoContext_13(ptr, ppRecognizer))
    fun GetRecognizer(ppRecognizer: CValuesRef<*>?): Int = memScoped { GetRecognizer(ppRecognizer?.getPointer(this)) }
    fun CreateGrammar(ullGrammarId: ULong, ppGrammar: CPointer<*>?): Int = checkHresult(abiISpRecoContext_14(ptr, ullGrammarId, ppGrammar))
    fun CreateGrammar(ullGrammarId: ULong, ppGrammar: CValuesRef<*>?): Int = memScoped { CreateGrammar(ullGrammarId, ppGrammar?.getPointer(this)) }
    fun GetStatus(pStatus: CPointer<*>?): Int = checkHresult(abiISpRecoContext_15(ptr, pStatus))
    fun GetStatus(pStatus: CValuesRef<*>?): Int = memScoped { GetStatus(pStatus?.getPointer(this)) }
    fun GetMaxAlternates(pcAlternates: CPointer<*>?): Int = checkHresult(abiISpRecoContext_16(ptr, pcAlternates))
    fun GetMaxAlternates(pcAlternates: CValuesRef<*>?): Int = memScoped { GetMaxAlternates(pcAlternates?.getPointer(this)) }
    fun SetMaxAlternates(cAlternates: UInt): Int = checkHresult(abiISpRecoContext_17(ptr, cAlternates))
    fun SetAudioOptions(Options: Int, pAudioFormatId: CPointer<*>?, pWaveFormatEx: CPointer<*>?): Int = checkHresult(abiISpRecoContext_18(ptr, Options, pAudioFormatId, pWaveFormatEx))
    fun SetAudioOptions(Options: Int, pAudioFormatId: CValuesRef<*>?, pWaveFormatEx: CValuesRef<*>?): Int = memScoped { SetAudioOptions(Options, pAudioFormatId?.getPointer(this), pWaveFormatEx?.getPointer(this)) }
    fun GetAudioOptions(pOptions: CPointer<*>?, pAudioFormatId: CPointer<*>?, ppCoMemWFEX: CPointer<*>?): Int = checkHresult(abiISpRecoContext_19(ptr, pOptions, pAudioFormatId, ppCoMemWFEX))
    fun GetAudioOptions(pOptions: CValuesRef<*>?, pAudioFormatId: CValuesRef<*>?, ppCoMemWFEX: CValuesRef<*>?): Int = memScoped { GetAudioOptions(pOptions?.getPointer(this), pAudioFormatId?.getPointer(this), ppCoMemWFEX?.getPointer(this)) }
    fun DeserializeResult(pSerializedResult: CPointer<*>?, ppResult: CPointer<*>?): Int = checkHresult(abiISpRecoContext_20(ptr, pSerializedResult, ppResult))
    fun DeserializeResult(pSerializedResult: CValuesRef<*>?, ppResult: CValuesRef<*>?): Int = memScoped { DeserializeResult(pSerializedResult?.getPointer(this), ppResult?.getPointer(this)) }
    fun Bookmark(Options: Int, ullStreamPosition: ULong, lparamEvent: Long): Int = checkHresult(abiISpRecoContext_21(ptr, Options, ullStreamPosition, lparamEvent))
    fun SetAdaptationData(pAdaptationData: CPointer<*>?, cch: UInt): Int = checkHresult(abiISpRecoContext_22(ptr, pAdaptationData, cch))
    fun SetAdaptationData(pAdaptationData: CValuesRef<*>?, cch: UInt): Int = memScoped { SetAdaptationData(pAdaptationData?.getPointer(this), cch) }
    fun Pause(dwReserved: UInt): Int = checkHresult(abiISpRecoContext_23(ptr, dwReserved))
    fun Resume(dwReserved: UInt): Int = checkHresult(abiISpRecoContext_24(ptr, dwReserved))
    fun SetVoice(pVoice: CPointer<*>?, fAllowFormatChanges: Int): Int = checkHresult(abiISpRecoContext_25(ptr, pVoice, fAllowFormatChanges))
    fun SetVoice(pVoice: CValuesRef<*>?, fAllowFormatChanges: Int): Int = memScoped { SetVoice(pVoice?.getPointer(this), fAllowFormatChanges) }
    fun GetVoice(ppVoice: CPointer<*>?): Int = checkHresult(abiISpRecoContext_26(ptr, ppVoice))
    fun GetVoice(ppVoice: CValuesRef<*>?): Int = memScoped { GetVoice(ppVoice?.getPointer(this)) }
    fun SetVoicePurgeEvent(ullEventInterest: ULong): Int = checkHresult(abiISpRecoContext_27(ptr, ullEventInterest))
    fun GetVoicePurgeEvent(pullEventInterest: CPointer<*>?): Int = checkHresult(abiISpRecoContext_28(ptr, pullEventInterest))
    fun GetVoicePurgeEvent(pullEventInterest: CValuesRef<*>?): Int = memScoped { GetVoicePurgeEvent(pullEventInterest?.getPointer(this)) }
    fun SetContextState(eContextState: Int): Int = checkHresult(abiISpRecoContext_29(ptr, eContextState))
    fun GetContextState(peContextState: CPointer<*>?): Int = checkHresult(abiISpRecoContext_30(ptr, peContextState))
    fun GetContextState(peContextState: CValuesRef<*>?): Int = memScoped { GetContextState(peContextState?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf740a62fu, 0x7c15u, 0x489eu, 0x8234940a33d9272duL)
    }
}

interface ISpRecoContextImpl : ISpEventSourceImpl {
    fun GetRecognizer(ppRecognizer: COpaquePointer?): Int
    fun CreateGrammar(ullGrammarId: ULong, ppGrammar: COpaquePointer?): Int
    fun GetStatus(pStatus: COpaquePointer?): Int
    fun GetMaxAlternates(pcAlternates: COpaquePointer?): Int
    fun SetMaxAlternates(cAlternates: UInt): Int
    fun SetAudioOptions(Options: Int, pAudioFormatId: COpaquePointer?, pWaveFormatEx: COpaquePointer?): Int
    fun GetAudioOptions(pOptions: COpaquePointer?, pAudioFormatId: COpaquePointer?, ppCoMemWFEX: COpaquePointer?): Int
    fun DeserializeResult(pSerializedResult: COpaquePointer?, ppResult: COpaquePointer?): Int
    fun Bookmark(Options: Int, ullStreamPosition: ULong, lparamEvent: Long): Int
    fun SetAdaptationData(pAdaptationData: COpaquePointer?, cch: UInt): Int
    fun Pause(dwReserved: UInt): Int
    fun Resume(dwReserved: UInt): Int
    fun SetVoice(pVoice: COpaquePointer?, fAllowFormatChanges: Int): Int
    fun GetVoice(ppVoice: COpaquePointer?): Int
    fun SetVoicePurgeEvent(ullEventInterest: ULong): Int
    fun GetVoicePurgeEvent(pullEventInterest: COpaquePointer?): Int
    fun SetContextState(eContextState: Int): Int
    fun GetContextState(peContextState: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf740a62fu, 0x7c15u, 0x489eu, 0x8234940a33d9272duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf740a62fu, 0x7c15u, 0x489eu, 0x8234940a33d9272duL), guidOf(0xbe7a9cceu, 0x5f9eu, 0x11d2u, 0x960f00c04f8ee628uL), guidOf(0x5eff4aefu, 0x8487u, 0x11d2u, 0x961c00c04f8ee628uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpRecoContextImpl).SetNotifySink(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: ULong, a3: Long -> implemented(self) { (it as ISpRecoContextImpl).SetNotifyWindowMessage(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: ULong, a2: Long -> implemented(self) { (it as ISpRecoContextImpl).SetNotifyCallbackFunction(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: ULong, a2: Long -> implemented(self) { (it as ISpRecoContextImpl).SetNotifyCallbackInterface(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ISpRecoContextImpl).SetNotifyWin32Event() } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ISpRecoContextImpl).WaitForNotifyEvent(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong -> implemented(self) { (it as ISpRecoContextImpl).SetInterest(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ISpRecoContextImpl).GetEvents(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpRecoContextImpl).GetInfo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpRecoContextImpl).GetRecognizer(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ISpRecoContextImpl).CreateGrammar(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpRecoContextImpl).GetStatus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpRecoContextImpl).GetMaxAlternates(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ISpRecoContextImpl).SetMaxAlternates(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ISpRecoContextImpl).SetAudioOptions(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ISpRecoContextImpl).GetAudioOptions(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISpRecoContextImpl).DeserializeResult(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: ULong, a2: Long -> implemented(self) { (it as ISpRecoContextImpl).Bookmark(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as ISpRecoContextImpl).SetAdaptationData(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ISpRecoContextImpl).Pause(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ISpRecoContextImpl).Resume(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as ISpRecoContextImpl).SetVoice(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpRecoContextImpl).GetVoice(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ISpRecoContextImpl).SetVoicePurgeEvent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpRecoContextImpl).GetVoicePurgeEvent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ISpRecoContextImpl).SetContextState(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpRecoContextImpl).GetContextState(a0) } },
            ))
        }
    }
}

private fun abiISpRecoContext2_3(self: COpaquePointer?, a0: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiISpRecoContext2_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpRecoContext2_5(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: UInt, a4: Int): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Int, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), a3.toInt(), a4)

open class ISpRecoContext2(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetGrammarOptions(eGrammarOptions: UInt): Int = checkHresult(abiISpRecoContext2_3(ptr, eGrammarOptions))
    fun GetGrammarOptions(peGrammarOptions: CPointer<*>?): Int = checkHresult(abiISpRecoContext2_4(ptr, peGrammarOptions))
    fun GetGrammarOptions(peGrammarOptions: CValuesRef<*>?): Int = memScoped { GetGrammarOptions(peGrammarOptions?.getPointer(this)) }
    fun SetAdaptationData2(pAdaptationData: CPointer<*>?, cch: UInt, pTopicName: CPointer<*>?, eAdaptationSettings: UInt, eRelevance: Int): Int = checkHresult(abiISpRecoContext2_5(ptr, pAdaptationData, cch, pTopicName, eAdaptationSettings, eRelevance))
    fun SetAdaptationData2(pAdaptationData: CValuesRef<*>?, cch: UInt, pTopicName: CValuesRef<*>?, eAdaptationSettings: UInt, eRelevance: Int): Int = memScoped { SetAdaptationData2(pAdaptationData?.getPointer(this), cch, pTopicName?.getPointer(this), eAdaptationSettings, eRelevance) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbead311cu, 0x52ffu, 0x437fu, 0x94646b21054ca73duL)
    }
}

interface ISpRecoContext2Impl {
    fun SetGrammarOptions(eGrammarOptions: UInt): Int
    fun GetGrammarOptions(peGrammarOptions: COpaquePointer?): Int
    fun SetAdaptationData2(pAdaptationData: COpaquePointer?, cch: UInt, pTopicName: COpaquePointer?, eAdaptationSettings: UInt, eRelevance: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbead311cu, 0x52ffu, 0x437fu, 0x94646b21054ca73duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xbead311cu, 0x52ffu, 0x437fu, 0x94646b21054ca73duL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ISpRecoContext2Impl).SetGrammarOptions(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpRecoContext2Impl).GetGrammarOptions(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: UInt, a4: Int -> implemented(self) { (it as ISpRecoContext2Impl).SetAdaptationData2(a0, a1, a2, a3, a4) } },
            ))
        }
    }
}

private fun abiISpRecoGrammar_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpRecoGrammar_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpRecoGrammar_13(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiISpRecoGrammar_14(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2)

private fun abiISpRecoGrammar_15(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: UShort, a4: Int): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), a3.toInt(), a4)

private fun abiISpRecoGrammar_16(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 16).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiISpRecoGrammar_17(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: UInt, a4: Int): Int = method(self, 17).toCPointer<CFunction<(Long, Long, Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), a3.toInt(), a4)

private fun abiISpRecoGrammar_18(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int): Int = method(self, 18).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2)

private fun abiISpRecoGrammar_19(self: COpaquePointer?, a0: UInt, a1: Int): Int = method(self, 19).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1)

private fun abiISpRecoGrammar_20(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 20).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiISpRecoGrammar_21(self: COpaquePointer?): Int = method(self, 21).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiISpRecoGrammar_22(self: COpaquePointer?, a0: Int): Int = method(self, 22).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiISpRecoGrammar_23(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiISpRecoGrammar_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpRecoGrammar_25(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISpRecoGrammar_26(self: COpaquePointer?, a0: Int): Int = method(self, 26).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiISpRecoGrammar_27(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISpRecoGrammar_28(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ISpRecoGrammar(ptr: COpaquePointer) : ISpGrammarBuilder(ptr) {
    fun GetGrammarId(pullGrammarId: CPointer<*>?): Int = checkHresult(abiISpRecoGrammar_11(ptr, pullGrammarId))
    fun GetGrammarId(pullGrammarId: CValuesRef<*>?): Int = memScoped { GetGrammarId(pullGrammarId?.getPointer(this)) }
    fun GetRecoContext(ppRecoCtxt: CPointer<*>?): Int = checkHresult(abiISpRecoGrammar_12(ptr, ppRecoCtxt))
    fun GetRecoContext(ppRecoCtxt: CValuesRef<*>?): Int = memScoped { GetRecoContext(ppRecoCtxt?.getPointer(this)) }
    fun LoadCmdFromFile(pszFileName: CPointer<*>?, Options: Int): Int = checkHresult(abiISpRecoGrammar_13(ptr, pszFileName, Options))
    fun LoadCmdFromFile(pszFileName: CValuesRef<*>?, Options: Int): Int = memScoped { LoadCmdFromFile(pszFileName?.getPointer(this), Options) }
    fun LoadCmdFromObject(rcid: CPointer<*>?, pszGrammarName: CPointer<*>?, Options: Int): Int = checkHresult(abiISpRecoGrammar_14(ptr, rcid, pszGrammarName, Options))
    fun LoadCmdFromObject(rcid: CValuesRef<*>?, pszGrammarName: CValuesRef<*>?, Options: Int): Int = memScoped { LoadCmdFromObject(rcid?.getPointer(this), pszGrammarName?.getPointer(this), Options) }
    fun LoadCmdFromResource(hModule: CPointer<*>?, pszResourceName: CPointer<*>?, pszResourceType: CPointer<*>?, wLanguage: UShort, Options: Int): Int = checkHresult(abiISpRecoGrammar_15(ptr, hModule, pszResourceName, pszResourceType, wLanguage, Options))
    fun LoadCmdFromResource(hModule: CValuesRef<*>?, pszResourceName: CValuesRef<*>?, pszResourceType: CValuesRef<*>?, wLanguage: UShort, Options: Int): Int = memScoped { LoadCmdFromResource(hModule?.getPointer(this), pszResourceName?.getPointer(this), pszResourceType?.getPointer(this), wLanguage, Options) }
    fun LoadCmdFromMemory(pGrammar: CPointer<*>?, Options: Int): Int = checkHresult(abiISpRecoGrammar_16(ptr, pGrammar, Options))
    fun LoadCmdFromMemory(pGrammar: CValuesRef<*>?, Options: Int): Int = memScoped { LoadCmdFromMemory(pGrammar?.getPointer(this), Options) }
    fun LoadCmdFromProprietaryGrammar(rguidParam: CPointer<*>?, pszStringParam: CPointer<*>?, pvDataPrarm: CPointer<*>?, cbDataSize: UInt, Options: Int): Int = checkHresult(abiISpRecoGrammar_17(ptr, rguidParam, pszStringParam, pvDataPrarm, cbDataSize, Options))
    fun LoadCmdFromProprietaryGrammar(rguidParam: CValuesRef<*>?, pszStringParam: CValuesRef<*>?, pvDataPrarm: CValuesRef<*>?, cbDataSize: UInt, Options: Int): Int = memScoped { LoadCmdFromProprietaryGrammar(rguidParam?.getPointer(this), pszStringParam?.getPointer(this), pvDataPrarm?.getPointer(this), cbDataSize, Options) }
    fun SetRuleState(pszName: CPointer<*>?, pReserved: CPointer<*>?, NewState: Int): Int = checkHresult(abiISpRecoGrammar_18(ptr, pszName, pReserved, NewState))
    fun SetRuleState(pszName: CValuesRef<*>?, pReserved: CValuesRef<*>?, NewState: Int): Int = memScoped { SetRuleState(pszName?.getPointer(this), pReserved?.getPointer(this), NewState) }
    fun SetRuleIdState(ulRuleId: UInt, NewState: Int): Int = checkHresult(abiISpRecoGrammar_19(ptr, ulRuleId, NewState))
    fun LoadDictation(pszTopicName: CPointer<*>?, Options: Int): Int = checkHresult(abiISpRecoGrammar_20(ptr, pszTopicName, Options))
    fun LoadDictation(pszTopicName: CValuesRef<*>?, Options: Int): Int = memScoped { LoadDictation(pszTopicName?.getPointer(this), Options) }
    fun UnloadDictation(): Int = checkHresult(abiISpRecoGrammar_21(ptr))
    fun SetDictationState(NewState: Int): Int = checkHresult(abiISpRecoGrammar_22(ptr, NewState))
    fun SetWordSequenceData(pText: CPointer<*>?, cchText: UInt, pInfo: CPointer<*>?): Int = checkHresult(abiISpRecoGrammar_23(ptr, pText, cchText, pInfo))
    fun SetWordSequenceData(pText: CValuesRef<*>?, cchText: UInt, pInfo: CValuesRef<*>?): Int = memScoped { SetWordSequenceData(pText?.getPointer(this), cchText, pInfo?.getPointer(this)) }
    fun SetTextSelection(pInfo: CPointer<*>?): Int = checkHresult(abiISpRecoGrammar_24(ptr, pInfo))
    fun SetTextSelection(pInfo: CValuesRef<*>?): Int = memScoped { SetTextSelection(pInfo?.getPointer(this)) }
    fun IsPronounceable(pszWord: CPointer<*>?, pWordPronounceable: CPointer<*>?): Int = checkHresult(abiISpRecoGrammar_25(ptr, pszWord, pWordPronounceable))
    fun IsPronounceable(pszWord: CValuesRef<*>?, pWordPronounceable: CValuesRef<*>?): Int = memScoped { IsPronounceable(pszWord?.getPointer(this), pWordPronounceable?.getPointer(this)) }
    fun SetGrammarState(eGrammarState: Int): Int = checkHresult(abiISpRecoGrammar_26(ptr, eGrammarState))
    fun SaveCmd(pStream: CPointer<*>?, ppszCoMemErrorText: CPointer<*>?): Int = checkHresult(abiISpRecoGrammar_27(ptr, pStream, ppszCoMemErrorText))
    fun SaveCmd(pStream: CValuesRef<*>?, ppszCoMemErrorText: CValuesRef<*>?): Int = memScoped { SaveCmd(pStream?.getPointer(this), ppszCoMemErrorText?.getPointer(this)) }
    fun GetGrammarState(peGrammarState: CPointer<*>?): Int = checkHresult(abiISpRecoGrammar_28(ptr, peGrammarState))
    fun GetGrammarState(peGrammarState: CValuesRef<*>?): Int = memScoped { GetGrammarState(peGrammarState?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2177db29u, 0x7f45u, 0x47d0u, 0x8554067e91c80502uL)
    }
}

interface ISpRecoGrammarImpl : ISpGrammarBuilderImpl {
    fun GetGrammarId(pullGrammarId: COpaquePointer?): Int
    fun GetRecoContext(ppRecoCtxt: COpaquePointer?): Int
    fun LoadCmdFromFile(pszFileName: COpaquePointer?, Options: Int): Int
    fun LoadCmdFromObject(rcid: COpaquePointer?, pszGrammarName: COpaquePointer?, Options: Int): Int
    fun LoadCmdFromResource(hModule: COpaquePointer?, pszResourceName: COpaquePointer?, pszResourceType: COpaquePointer?, wLanguage: UShort, Options: Int): Int
    fun LoadCmdFromMemory(pGrammar: COpaquePointer?, Options: Int): Int
    fun LoadCmdFromProprietaryGrammar(rguidParam: COpaquePointer?, pszStringParam: COpaquePointer?, pvDataPrarm: COpaquePointer?, cbDataSize: UInt, Options: Int): Int
    fun SetRuleState(pszName: COpaquePointer?, pReserved: COpaquePointer?, NewState: Int): Int
    fun SetRuleIdState(ulRuleId: UInt, NewState: Int): Int
    fun LoadDictation(pszTopicName: COpaquePointer?, Options: Int): Int
    fun UnloadDictation(): Int
    fun SetDictationState(NewState: Int): Int
    fun SetWordSequenceData(pText: COpaquePointer?, cchText: UInt, pInfo: COpaquePointer?): Int
    fun SetTextSelection(pInfo: COpaquePointer?): Int
    fun IsPronounceable(pszWord: COpaquePointer?, pWordPronounceable: COpaquePointer?): Int
    fun SetGrammarState(eGrammarState: Int): Int
    fun SaveCmd(pStream: COpaquePointer?, ppszCoMemErrorText: COpaquePointer?): Int
    fun GetGrammarState(peGrammarState: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2177db29u, 0x7f45u, 0x47d0u, 0x8554067e91c80502uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2177db29u, 0x7f45u, 0x47d0u, 0x8554067e91c80502uL), guidOf(0x8137828fu, 0x591au, 0x4a42u, 0xbe5849ea7ebaac68uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UShort -> implemented(self) { (it as ISpRecoGrammarImpl).ResetGrammar(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: Int, a4: COpaquePointer? -> implemented(self) { (it as ISpRecoGrammarImpl).GetRule(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpRecoGrammarImpl).ClearRule(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISpRecoGrammarImpl).CreateNewState(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: Int, a5: Float, a6: COpaquePointer? -> implemented(self) { (it as ISpRecoGrammarImpl).AddWordTransition(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: Float, a4: COpaquePointer? -> implemented(self) { (it as ISpRecoGrammarImpl).AddRuleTransition(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ISpRecoGrammarImpl).AddResource(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ISpRecoGrammarImpl).Commit(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpRecoGrammarImpl).GetGrammarId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpRecoGrammarImpl).GetRecoContext(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as ISpRecoGrammarImpl).LoadCmdFromFile(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int -> implemented(self) { (it as ISpRecoGrammarImpl).LoadCmdFromObject(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: UShort, a4: Int -> implemented(self) { (it as ISpRecoGrammarImpl).LoadCmdFromResource(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as ISpRecoGrammarImpl).LoadCmdFromMemory(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt, a4: Int -> implemented(self) { (it as ISpRecoGrammarImpl).LoadCmdFromProprietaryGrammar(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int -> implemented(self) { (it as ISpRecoGrammarImpl).SetRuleState(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: Int -> implemented(self) { (it as ISpRecoGrammarImpl).SetRuleIdState(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as ISpRecoGrammarImpl).LoadDictation(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ISpRecoGrammarImpl).UnloadDictation() } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ISpRecoGrammarImpl).SetDictationState(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISpRecoGrammarImpl).SetWordSequenceData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpRecoGrammarImpl).SetTextSelection(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISpRecoGrammarImpl).IsPronounceable(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ISpRecoGrammarImpl).SetGrammarState(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISpRecoGrammarImpl).SaveCmd(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpRecoGrammarImpl).GetGrammarState(a0) } },
            ))
        }
    }
}

private fun abiISpRecoGrammar2_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISpRecoGrammar2_4(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2), address(a3))

private fun abiISpRecoGrammar2_5(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2), address(a3))

private fun abiISpRecoGrammar2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: Int): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2)

private fun abiISpRecoGrammar2_7(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: Float): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int, Float) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2)

private fun abiISpRecoGrammar2_8(self: COpaquePointer?, a0: Float): Int = method(self, 8).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiISpRecoGrammar2_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpRecoGrammar2_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ISpRecoGrammar2(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetRules(ppCoMemRules: CPointer<*>?, puNumRules: CPointer<*>?): Int = checkHresult(abiISpRecoGrammar2_3(ptr, ppCoMemRules, puNumRules))
    fun GetRules(ppCoMemRules: CValuesRef<*>?, puNumRules: CValuesRef<*>?): Int = memScoped { GetRules(ppCoMemRules?.getPointer(this), puNumRules?.getPointer(this)) }
    fun LoadCmdFromFile2(pszFileName: CPointer<*>?, Options: Int, pszSharingUri: CPointer<*>?, pszBaseUri: CPointer<*>?): Int = checkHresult(abiISpRecoGrammar2_4(ptr, pszFileName, Options, pszSharingUri, pszBaseUri))
    fun LoadCmdFromFile2(pszFileName: CValuesRef<*>?, Options: Int, pszSharingUri: CValuesRef<*>?, pszBaseUri: CValuesRef<*>?): Int = memScoped { LoadCmdFromFile2(pszFileName?.getPointer(this), Options, pszSharingUri?.getPointer(this), pszBaseUri?.getPointer(this)) }
    fun LoadCmdFromMemory2(pGrammar: CPointer<*>?, Options: Int, pszSharingUri: CPointer<*>?, pszBaseUri: CPointer<*>?): Int = checkHresult(abiISpRecoGrammar2_5(ptr, pGrammar, Options, pszSharingUri, pszBaseUri))
    fun LoadCmdFromMemory2(pGrammar: CValuesRef<*>?, Options: Int, pszSharingUri: CValuesRef<*>?, pszBaseUri: CValuesRef<*>?): Int = memScoped { LoadCmdFromMemory2(pGrammar?.getPointer(this), Options, pszSharingUri?.getPointer(this), pszBaseUri?.getPointer(this)) }
    fun SetRulePriority(pszRuleName: CPointer<*>?, ulRuleId: UInt, nRulePriority: Int): Int = checkHresult(abiISpRecoGrammar2_6(ptr, pszRuleName, ulRuleId, nRulePriority))
    fun SetRulePriority(pszRuleName: CValuesRef<*>?, ulRuleId: UInt, nRulePriority: Int): Int = memScoped { SetRulePriority(pszRuleName?.getPointer(this), ulRuleId, nRulePriority) }
    fun SetRuleWeight(pszRuleName: CPointer<*>?, ulRuleId: UInt, flWeight: Float): Int = checkHresult(abiISpRecoGrammar2_7(ptr, pszRuleName, ulRuleId, flWeight))
    fun SetRuleWeight(pszRuleName: CValuesRef<*>?, ulRuleId: UInt, flWeight: Float): Int = memScoped { SetRuleWeight(pszRuleName?.getPointer(this), ulRuleId, flWeight) }
    fun SetDictationWeight(flWeight: Float): Int = checkHresult(abiISpRecoGrammar2_8(ptr, flWeight))
    fun SetGrammarLoader(pLoader: CPointer<*>?): Int = checkHresult(abiISpRecoGrammar2_9(ptr, pLoader))
    fun SetGrammarLoader(pLoader: CValuesRef<*>?): Int = memScoped { SetGrammarLoader(pLoader?.getPointer(this)) }
    fun SetSMLSecurityManager(pSMLSecurityManager: CPointer<*>?): Int = checkHresult(abiISpRecoGrammar2_10(ptr, pSMLSecurityManager))
    fun SetSMLSecurityManager(pSMLSecurityManager: CValuesRef<*>?): Int = memScoped { SetSMLSecurityManager(pSMLSecurityManager?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4b37bc9eu, 0x9ed6u, 0x44a3u, 0x93d318f022b79ec3uL)
    }
}

interface ISpRecoGrammar2Impl {
    fun GetRules(ppCoMemRules: COpaquePointer?, puNumRules: COpaquePointer?): Int
    fun LoadCmdFromFile2(pszFileName: COpaquePointer?, Options: Int, pszSharingUri: COpaquePointer?, pszBaseUri: COpaquePointer?): Int
    fun LoadCmdFromMemory2(pGrammar: COpaquePointer?, Options: Int, pszSharingUri: COpaquePointer?, pszBaseUri: COpaquePointer?): Int
    fun SetRulePriority(pszRuleName: COpaquePointer?, ulRuleId: UInt, nRulePriority: Int): Int
    fun SetRuleWeight(pszRuleName: COpaquePointer?, ulRuleId: UInt, flWeight: Float): Int
    fun SetDictationWeight(flWeight: Float): Int
    fun SetGrammarLoader(pLoader: COpaquePointer?): Int
    fun SetSMLSecurityManager(pSMLSecurityManager: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4b37bc9eu, 0x9ed6u, 0x44a3u, 0x93d318f022b79ec3uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x4b37bc9eu, 0x9ed6u, 0x44a3u, 0x93d318f022b79ec3uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISpRecoGrammar2Impl).GetRules(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ISpRecoGrammar2Impl).LoadCmdFromFile2(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ISpRecoGrammar2Impl).LoadCmdFromMemory2(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: Int -> implemented(self) { (it as ISpRecoGrammar2Impl).SetRulePriority(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: Float -> implemented(self) { (it as ISpRecoGrammar2Impl).SetRuleWeight(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as ISpRecoGrammar2Impl).SetDictationWeight(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpRecoGrammar2Impl).SetGrammarLoader(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpRecoGrammar2Impl).SetSMLSecurityManager(a0) } },
            ))
        }
    }
}

private fun abiISpRecoResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpRecoResult_8(self: COpaquePointer?, a0: UInt, a1: UInt, a2: UInt, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Int, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), a2.toInt(), address(a3), address(a4))

private fun abiISpRecoResult_9(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2))

private fun abiISpRecoResult_10(self: COpaquePointer?, a0: UInt, a1: UInt, a2: UInt, a3: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), a2.toInt(), address(a3))

private fun abiISpRecoResult_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpRecoResult_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISpRecoResult_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ISpRecoResult(ptr: COpaquePointer) : ISpPhrase(ptr) {
    fun GetResultTimes(pTimes: CPointer<*>?): Int = checkHresult(abiISpRecoResult_7(ptr, pTimes))
    fun GetResultTimes(pTimes: CValuesRef<*>?): Int = memScoped { GetResultTimes(pTimes?.getPointer(this)) }
    fun GetAlternates(ulStartElement: UInt, cElements: UInt, ulRequestCount: UInt, ppPhrases: CPointer<*>?, pcPhrasesReturned: CPointer<*>?): Int = checkHresult(abiISpRecoResult_8(ptr, ulStartElement, cElements, ulRequestCount, ppPhrases, pcPhrasesReturned))
    fun GetAlternates(ulStartElement: UInt, cElements: UInt, ulRequestCount: UInt, ppPhrases: CValuesRef<*>?, pcPhrasesReturned: CValuesRef<*>?): Int = memScoped { GetAlternates(ulStartElement, cElements, ulRequestCount, ppPhrases?.getPointer(this), pcPhrasesReturned?.getPointer(this)) }
    fun GetAudio(ulStartElement: UInt, cElements: UInt, ppStream: CPointer<*>?): Int = checkHresult(abiISpRecoResult_9(ptr, ulStartElement, cElements, ppStream))
    fun GetAudio(ulStartElement: UInt, cElements: UInt, ppStream: CValuesRef<*>?): Int = memScoped { GetAudio(ulStartElement, cElements, ppStream?.getPointer(this)) }
    fun SpeakAudio(ulStartElement: UInt, cElements: UInt, dwFlags: UInt, pulStreamNumber: CPointer<*>?): Int = checkHresult(abiISpRecoResult_10(ptr, ulStartElement, cElements, dwFlags, pulStreamNumber))
    fun SpeakAudio(ulStartElement: UInt, cElements: UInt, dwFlags: UInt, pulStreamNumber: CValuesRef<*>?): Int = memScoped { SpeakAudio(ulStartElement, cElements, dwFlags, pulStreamNumber?.getPointer(this)) }
    fun Serialize(ppCoMemSerializedResult: CPointer<*>?): Int = checkHresult(abiISpRecoResult_11(ptr, ppCoMemSerializedResult))
    fun Serialize(ppCoMemSerializedResult: CValuesRef<*>?): Int = memScoped { Serialize(ppCoMemSerializedResult?.getPointer(this)) }
    fun ScaleAudio(pAudioFormatId: CPointer<*>?, pWaveFormatEx: CPointer<*>?): Int = checkHresult(abiISpRecoResult_12(ptr, pAudioFormatId, pWaveFormatEx))
    fun ScaleAudio(pAudioFormatId: CValuesRef<*>?, pWaveFormatEx: CValuesRef<*>?): Int = memScoped { ScaleAudio(pAudioFormatId?.getPointer(this), pWaveFormatEx?.getPointer(this)) }
    fun GetRecoContext(ppRecoContext: CPointer<*>?): Int = checkHresult(abiISpRecoResult_13(ptr, ppRecoContext))
    fun GetRecoContext(ppRecoContext: CValuesRef<*>?): Int = memScoped { GetRecoContext(ppRecoContext?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x20b053beu, 0xe235u, 0x43cdu, 0x9a2a8d17a48b7842uL)
    }
}

interface ISpRecoResultImpl : ISpPhraseImpl {
    fun GetResultTimes(pTimes: COpaquePointer?): Int
    fun GetAlternates(ulStartElement: UInt, cElements: UInt, ulRequestCount: UInt, ppPhrases: COpaquePointer?, pcPhrasesReturned: COpaquePointer?): Int
    fun GetAudio(ulStartElement: UInt, cElements: UInt, ppStream: COpaquePointer?): Int
    fun SpeakAudio(ulStartElement: UInt, cElements: UInt, dwFlags: UInt, pulStreamNumber: COpaquePointer?): Int
    fun Serialize(ppCoMemSerializedResult: COpaquePointer?): Int
    fun ScaleAudio(pAudioFormatId: COpaquePointer?, pWaveFormatEx: COpaquePointer?): Int
    fun GetRecoContext(ppRecoContext: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x20b053beu, 0xe235u, 0x43cdu, 0x9a2a8d17a48b7842uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x20b053beu, 0xe235u, 0x43cdu, 0x9a2a8d17a48b7842uL), guidOf(0x1a5c0354u, 0xb621u, 0x4b5au, 0x8791d306ed379e53uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpRecoResultImpl).GetPhrase(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpRecoResultImpl).GetSerializedPhrase(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: Int, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ISpRecoResultImpl).GetText(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ISpRecoResultImpl).Discard(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpRecoResultImpl).GetResultTimes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ISpRecoResultImpl).GetAlternates(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISpRecoResultImpl).GetAudio(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as ISpRecoResultImpl).SpeakAudio(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpRecoResultImpl).Serialize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISpRecoResultImpl).ScaleAudio(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpRecoResultImpl).GetRecoContext(a0) } },
            ))
        }
    }
}

private fun abiISpRecoResult2_14(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISpRecoResult2_15(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?, a3: UInt): Int = method(self, 15).toCPointer<CFunction<(Long, Int, Int, Long, Int) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2), a3.toInt())

private fun abiISpRecoResult2_16(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 16).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

open class ISpRecoResult2(ptr: COpaquePointer) : ISpRecoResult(ptr) {
    fun CommitAlternate(pPhraseAlt: CPointer<*>?, ppNewResult: CPointer<*>?): Int = checkHresult(abiISpRecoResult2_14(ptr, pPhraseAlt, ppNewResult))
    fun CommitAlternate(pPhraseAlt: CValuesRef<*>?, ppNewResult: CValuesRef<*>?): Int = memScoped { CommitAlternate(pPhraseAlt?.getPointer(this), ppNewResult?.getPointer(this)) }
    fun CommitText(ulStartElement: UInt, cElements: UInt, pszCorrectedData: CPointer<*>?, eCommitFlags: UInt): Int = checkHresult(abiISpRecoResult2_15(ptr, ulStartElement, cElements, pszCorrectedData, eCommitFlags))
    fun CommitText(ulStartElement: UInt, cElements: UInt, pszCorrectedData: CValuesRef<*>?, eCommitFlags: UInt): Int = memScoped { CommitText(ulStartElement, cElements, pszCorrectedData?.getPointer(this), eCommitFlags) }
    fun SetTextFeedback(pszFeedback: CPointer<*>?, fSuccessful: Int): Int = checkHresult(abiISpRecoResult2_16(ptr, pszFeedback, fSuccessful))
    fun SetTextFeedback(pszFeedback: CValuesRef<*>?, fSuccessful: Int): Int = memScoped { SetTextFeedback(pszFeedback?.getPointer(this), fSuccessful) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x27cac6c4u, 0x88f2u, 0x41f2u, 0x88170c95e59f1e6euL)
    }
}

interface ISpRecoResult2Impl : ISpRecoResultImpl {
    fun CommitAlternate(pPhraseAlt: COpaquePointer?, ppNewResult: COpaquePointer?): Int
    fun CommitText(ulStartElement: UInt, cElements: UInt, pszCorrectedData: COpaquePointer?, eCommitFlags: UInt): Int
    fun SetTextFeedback(pszFeedback: COpaquePointer?, fSuccessful: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x27cac6c4u, 0x88f2u, 0x41f2u, 0x88170c95e59f1e6euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x27cac6c4u, 0x88f2u, 0x41f2u, 0x88170c95e59f1e6euL), guidOf(0x20b053beu, 0xe235u, 0x43cdu, 0x9a2a8d17a48b7842uL), guidOf(0x1a5c0354u, 0xb621u, 0x4b5au, 0x8791d306ed379e53uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpRecoResult2Impl).GetPhrase(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpRecoResult2Impl).GetSerializedPhrase(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: Int, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ISpRecoResult2Impl).GetText(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ISpRecoResult2Impl).Discard(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpRecoResult2Impl).GetResultTimes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ISpRecoResult2Impl).GetAlternates(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISpRecoResult2Impl).GetAudio(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as ISpRecoResult2Impl).SpeakAudio(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpRecoResult2Impl).Serialize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISpRecoResult2Impl).ScaleAudio(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpRecoResult2Impl).GetRecoContext(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISpRecoResult2Impl).CommitAlternate(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer?, a3: UInt -> implemented(self) { (it as ISpRecoResult2Impl).CommitText(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as ISpRecoResult2Impl).SetTextFeedback(a0, a1) } },
            ))
        }
    }
}

private fun abiISpRecognizer_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpRecognizer_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpRecognizer_9(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiISpRecognizer_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpRecognizer_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpRecognizer_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpRecognizer_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpRecognizer_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpRecognizer_15(self: COpaquePointer?): Int = method(self, 15).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiISpRecognizer_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpRecognizer_17(self: COpaquePointer?, a0: Int): Int = method(self, 17).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiISpRecognizer_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpRecognizer_19(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

private fun abiISpRecognizer_20(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3))

private fun abiISpRecognizer_21(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: UInt): Int = method(self, 21).toCPointer<CFunction<(Long, Long, Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), a4.toInt())

private fun abiISpRecognizer_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ISpRecognizer(ptr: COpaquePointer) : ISpProperties(ptr) {
    fun SetRecognizer(pRecognizer: CPointer<*>?): Int = checkHresult(abiISpRecognizer_7(ptr, pRecognizer))
    fun SetRecognizer(pRecognizer: CValuesRef<*>?): Int = memScoped { SetRecognizer(pRecognizer?.getPointer(this)) }
    fun GetRecognizer(ppRecognizer: CPointer<*>?): Int = checkHresult(abiISpRecognizer_8(ptr, ppRecognizer))
    fun GetRecognizer(ppRecognizer: CValuesRef<*>?): Int = memScoped { GetRecognizer(ppRecognizer?.getPointer(this)) }
    fun SetInput(pUnkInput: CPointer<*>?, fAllowFormatChanges: Int): Int = checkHresult(abiISpRecognizer_9(ptr, pUnkInput, fAllowFormatChanges))
    fun SetInput(pUnkInput: CValuesRef<*>?, fAllowFormatChanges: Int): Int = memScoped { SetInput(pUnkInput?.getPointer(this), fAllowFormatChanges) }
    fun GetInputObjectToken(ppToken: CPointer<*>?): Int = checkHresult(abiISpRecognizer_10(ptr, ppToken))
    fun GetInputObjectToken(ppToken: CValuesRef<*>?): Int = memScoped { GetInputObjectToken(ppToken?.getPointer(this)) }
    fun GetInputStream(ppStream: CPointer<*>?): Int = checkHresult(abiISpRecognizer_11(ptr, ppStream))
    fun GetInputStream(ppStream: CValuesRef<*>?): Int = memScoped { GetInputStream(ppStream?.getPointer(this)) }
    fun CreateRecoContext(ppNewCtxt: CPointer<*>?): Int = checkHresult(abiISpRecognizer_12(ptr, ppNewCtxt))
    fun CreateRecoContext(ppNewCtxt: CValuesRef<*>?): Int = memScoped { CreateRecoContext(ppNewCtxt?.getPointer(this)) }
    fun GetRecoProfile(ppToken: CPointer<*>?): Int = checkHresult(abiISpRecognizer_13(ptr, ppToken))
    fun GetRecoProfile(ppToken: CValuesRef<*>?): Int = memScoped { GetRecoProfile(ppToken?.getPointer(this)) }
    fun SetRecoProfile(pToken: CPointer<*>?): Int = checkHresult(abiISpRecognizer_14(ptr, pToken))
    fun SetRecoProfile(pToken: CValuesRef<*>?): Int = memScoped { SetRecoProfile(pToken?.getPointer(this)) }
    fun IsSharedInstance(): Int = checkHresult(abiISpRecognizer_15(ptr))
    fun GetRecoState(pState: CPointer<*>?): Int = checkHresult(abiISpRecognizer_16(ptr, pState))
    fun GetRecoState(pState: CValuesRef<*>?): Int = memScoped { GetRecoState(pState?.getPointer(this)) }
    fun SetRecoState(NewState: Int): Int = checkHresult(abiISpRecognizer_17(ptr, NewState))
    fun GetStatus(pStatus: CPointer<*>?): Int = checkHresult(abiISpRecognizer_18(ptr, pStatus))
    fun GetStatus(pStatus: CValuesRef<*>?): Int = memScoped { GetStatus(pStatus?.getPointer(this)) }
    fun GetFormat(WaveFormatType: Int, pFormatId: CPointer<*>?, ppCoMemWFEX: CPointer<*>?): Int = checkHresult(abiISpRecognizer_19(ptr, WaveFormatType, pFormatId, ppCoMemWFEX))
    fun GetFormat(WaveFormatType: Int, pFormatId: CValuesRef<*>?, ppCoMemWFEX: CValuesRef<*>?): Int = memScoped { GetFormat(WaveFormatType, pFormatId?.getPointer(this), ppCoMemWFEX?.getPointer(this)) }
    fun IsUISupported(pszTypeOfUI: CPointer<*>?, pvExtraData: CPointer<*>?, cbExtraData: UInt, pfSupported: CPointer<*>?): Int = checkHresult(abiISpRecognizer_20(ptr, pszTypeOfUI, pvExtraData, cbExtraData, pfSupported))
    fun IsUISupported(pszTypeOfUI: CValuesRef<*>?, pvExtraData: CValuesRef<*>?, cbExtraData: UInt, pfSupported: CValuesRef<*>?): Int = memScoped { IsUISupported(pszTypeOfUI?.getPointer(this), pvExtraData?.getPointer(this), cbExtraData, pfSupported?.getPointer(this)) }
    fun DisplayUI(hwndParent: CPointer<*>?, pszTitle: CPointer<*>?, pszTypeOfUI: CPointer<*>?, pvExtraData: CPointer<*>?, cbExtraData: UInt): Int = checkHresult(abiISpRecognizer_21(ptr, hwndParent, pszTitle, pszTypeOfUI, pvExtraData, cbExtraData))
    fun DisplayUI(hwndParent: CValuesRef<*>?, pszTitle: CValuesRef<*>?, pszTypeOfUI: CValuesRef<*>?, pvExtraData: CValuesRef<*>?, cbExtraData: UInt): Int = memScoped { DisplayUI(hwndParent?.getPointer(this), pszTitle?.getPointer(this), pszTypeOfUI?.getPointer(this), pvExtraData?.getPointer(this), cbExtraData) }
    fun EmulateRecognition(pPhrase: CPointer<*>?): Int = checkHresult(abiISpRecognizer_22(ptr, pPhrase))
    fun EmulateRecognition(pPhrase: CValuesRef<*>?): Int = memScoped { EmulateRecognition(pPhrase?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc2b5f241u, 0xdaa0u, 0x4507u, 0x9e165a1eaa2b7a5cuL)
    }
}

interface ISpRecognizerImpl : ISpPropertiesImpl {
    fun SetRecognizer(pRecognizer: COpaquePointer?): Int
    fun GetRecognizer(ppRecognizer: COpaquePointer?): Int
    fun SetInput(pUnkInput: COpaquePointer?, fAllowFormatChanges: Int): Int
    fun GetInputObjectToken(ppToken: COpaquePointer?): Int
    fun GetInputStream(ppStream: COpaquePointer?): Int
    fun CreateRecoContext(ppNewCtxt: COpaquePointer?): Int
    fun GetRecoProfile(ppToken: COpaquePointer?): Int
    fun SetRecoProfile(pToken: COpaquePointer?): Int
    fun IsSharedInstance(): Int
    fun GetRecoState(pState: COpaquePointer?): Int
    fun SetRecoState(NewState: Int): Int
    fun GetStatus(pStatus: COpaquePointer?): Int
    fun GetFormat(WaveFormatType: Int, pFormatId: COpaquePointer?, ppCoMemWFEX: COpaquePointer?): Int
    fun IsUISupported(pszTypeOfUI: COpaquePointer?, pvExtraData: COpaquePointer?, cbExtraData: UInt, pfSupported: COpaquePointer?): Int
    fun DisplayUI(hwndParent: COpaquePointer?, pszTitle: COpaquePointer?, pszTypeOfUI: COpaquePointer?, pvExtraData: COpaquePointer?, cbExtraData: UInt): Int
    fun EmulateRecognition(pPhrase: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc2b5f241u, 0xdaa0u, 0x4507u, 0x9e165a1eaa2b7a5cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc2b5f241u, 0xdaa0u, 0x4507u, 0x9e165a1eaa2b7a5cuL), guidOf(0x5b4fb971u, 0xb115u, 0x4de1u, 0xad97e482e3bf6ee4uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as ISpRecognizerImpl).SetPropertyNum(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISpRecognizerImpl).GetPropertyNum(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISpRecognizerImpl).SetPropertyString(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISpRecognizerImpl).GetPropertyString(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpRecognizerImpl).SetRecognizer(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpRecognizerImpl).GetRecognizer(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as ISpRecognizerImpl).SetInput(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpRecognizerImpl).GetInputObjectToken(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpRecognizerImpl).GetInputStream(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpRecognizerImpl).CreateRecoContext(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpRecognizerImpl).GetRecoProfile(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpRecognizerImpl).SetRecoProfile(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ISpRecognizerImpl).IsSharedInstance() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpRecognizerImpl).GetRecoState(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ISpRecognizerImpl).SetRecoState(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpRecognizerImpl).GetStatus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ISpRecognizerImpl).GetFormat(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as ISpRecognizerImpl).IsUISupported(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: UInt -> implemented(self) { (it as ISpRecognizerImpl).DisplayUI(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpRecognizerImpl).EmulateRecognition(a0) } },
            ))
        }
    }
}

private fun abiISpRecognizer2_3(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiISpRecognizer2_4(self: COpaquePointer?, a0: Int, a1: Int): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1)

private fun abiISpRecognizer2_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class ISpRecognizer2(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun EmulateRecognitionEx(pPhrase: CPointer<*>?, dwCompareFlags: UInt): Int = checkHresult(abiISpRecognizer2_3(ptr, pPhrase, dwCompareFlags))
    fun EmulateRecognitionEx(pPhrase: CValuesRef<*>?, dwCompareFlags: UInt): Int = memScoped { EmulateRecognitionEx(pPhrase?.getPointer(this), dwCompareFlags) }
    fun SetTrainingState(fDoingTraining: Int, fAdaptFromTrainingData: Int): Int = checkHresult(abiISpRecognizer2_4(ptr, fDoingTraining, fAdaptFromTrainingData))
    fun ResetAcousticModelAdaptation(): Int = checkHresult(abiISpRecognizer2_5(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8fc6d974u, 0xc81eu, 0x4098u, 0x93c50147f61ed4d3uL)
    }
}

interface ISpRecognizer2Impl {
    fun EmulateRecognitionEx(pPhrase: COpaquePointer?, dwCompareFlags: UInt): Int
    fun SetTrainingState(fDoingTraining: Int, fAdaptFromTrainingData: Int): Int
    fun ResetAcousticModelAdaptation(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8fc6d974u, 0xc81eu, 0x4098u, 0x93c50147f61ed4d3uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x8fc6d974u, 0xc81eu, 0x4098u, 0x93c50147f61ed4d3uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as ISpRecognizer2Impl).EmulateRecognitionEx(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int -> implemented(self) { (it as ISpRecognizer2Impl).SetTrainingState(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ISpRecognizer2Impl).ResetAcousticModelAdaptation() } },
            ))
        }
    }
}

private fun abiISpRegDataKey_15(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

open class ISpRegDataKey(ptr: COpaquePointer) : ISpDataKey(ptr) {
    fun SetKey(hkey: CPointer<*>?, fReadOnly: Int): Int = checkHresult(abiISpRegDataKey_15(ptr, hkey, fReadOnly))
    fun SetKey(hkey: CValuesRef<*>?, fReadOnly: Int): Int = memScoped { SetKey(hkey?.getPointer(this), fReadOnly) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x92a66e2bu, 0xc830u, 0x4149u, 0x83df6fc2ba1e7a5buL)
    }
}

interface ISpRegDataKeyImpl : ISpDataKeyImpl {
    fun SetKey(hkey: COpaquePointer?, fReadOnly: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x92a66e2bu, 0xc830u, 0x4149u, 0x83df6fc2ba1e7a5buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x92a66e2bu, 0xc830u, 0x4149u, 0x83df6fc2ba1e7a5buL), guidOf(0x14056581u, 0xe16cu, 0x11d2u, 0xbb9000c04f8ee6c0uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISpRegDataKeyImpl).SetData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ISpRegDataKeyImpl).GetData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISpRegDataKeyImpl).SetStringValue(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISpRegDataKeyImpl).GetStringValue(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as ISpRegDataKeyImpl).SetDWORD(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISpRegDataKeyImpl).GetDWORD(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISpRegDataKeyImpl).OpenKey(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISpRegDataKeyImpl).CreateKey(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpRegDataKeyImpl).DeleteKey(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpRegDataKeyImpl).DeleteValue(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ISpRegDataKeyImpl).EnumKeys(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ISpRegDataKeyImpl).EnumValues(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as ISpRegDataKeyImpl).SetKey(a0, a1) } },
            ))
        }
    }
}

private fun abiISpResourceManager_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISpResourceManager_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: Int, a4: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), a3, address(a4))

open class ISpResourceManager(ptr: COpaquePointer) : windows.win32.system.com.IServiceProvider(ptr) {
    fun SetObject(guidServiceId: CPointer<*>?, pUnkObject: CPointer<*>?): Int = checkHresult(abiISpResourceManager_4(ptr, guidServiceId, pUnkObject))
    fun SetObject(guidServiceId: CValuesRef<*>?, pUnkObject: CValuesRef<*>?): Int = memScoped { SetObject(guidServiceId?.getPointer(this), pUnkObject?.getPointer(this)) }
    fun GetObject(guidServiceId: CPointer<*>?, ObjectCLSID: CPointer<*>?, ObjectIID: CPointer<*>?, fReleaseWhenLastExternalRefReleased: Int, ppObject: CPointer<*>?): Int = checkHresult(abiISpResourceManager_5(ptr, guidServiceId, ObjectCLSID, ObjectIID, fReleaseWhenLastExternalRefReleased, ppObject))
    fun GetObject(guidServiceId: CValuesRef<*>?, ObjectCLSID: CValuesRef<*>?, ObjectIID: CValuesRef<*>?, fReleaseWhenLastExternalRefReleased: Int, ppObject: CValuesRef<*>?): Int = memScoped { GetObject(guidServiceId?.getPointer(this), ObjectCLSID?.getPointer(this), ObjectIID?.getPointer(this), fReleaseWhenLastExternalRefReleased, ppObject?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x93384e18u, 0x5014u, 0x43d5u, 0xadbba78e055926bduL)
    }
}

interface ISpResourceManagerImpl : windows.win32.system.com.IServiceProviderImpl {
    fun SetObject(guidServiceId: COpaquePointer?, pUnkObject: COpaquePointer?): Int
    fun GetObject(guidServiceId: COpaquePointer?, ObjectCLSID: COpaquePointer?, ObjectIID: COpaquePointer?, fReleaseWhenLastExternalRefReleased: Int, ppObject: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x93384e18u, 0x5014u, 0x43d5u, 0xadbba78e055926bduL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x93384e18u, 0x5014u, 0x43d5u, 0xadbba78e055926bduL), guidOf(0x6d5140c1u, 0x7436u, 0x11ceu, 0x803400aa006009fauL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ISpResourceManagerImpl).QueryService(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISpResourceManagerImpl).SetObject(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: Int, a4: COpaquePointer? -> implemented(self) { (it as ISpResourceManagerImpl).GetObject(a0, a1, a2, a3, a4) } },
            ))
        }
    }
}

private fun abiISpSRAlternates_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiISpSRAlternates_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

open class ISpSRAlternates(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetAlternates(pAltRequest: CPointer<*>?, ppAlts: CPointer<*>?, pcAlts: CPointer<*>?): Int = checkHresult(abiISpSRAlternates_3(ptr, pAltRequest, ppAlts, pcAlts))
    fun GetAlternates(pAltRequest: CValuesRef<*>?, ppAlts: CValuesRef<*>?, pcAlts: CValuesRef<*>?): Int = memScoped { GetAlternates(pAltRequest?.getPointer(this), ppAlts?.getPointer(this), pcAlts?.getPointer(this)) }
    fun Commit(pAltRequest: CPointer<*>?, pAlt: CPointer<*>?, ppvResultExtra: CPointer<*>?, pcbResultExtra: CPointer<*>?): Int = checkHresult(abiISpSRAlternates_4(ptr, pAltRequest, pAlt, ppvResultExtra, pcbResultExtra))
    fun Commit(pAltRequest: CValuesRef<*>?, pAlt: CValuesRef<*>?, ppvResultExtra: CValuesRef<*>?, pcbResultExtra: CValuesRef<*>?): Int = memScoped { Commit(pAltRequest?.getPointer(this), pAlt?.getPointer(this), ppvResultExtra?.getPointer(this), pcbResultExtra?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfece8294u, 0x2be1u, 0x408fu, 0x8e682de377092f0euL)
    }
}

interface ISpSRAlternatesImpl {
    fun GetAlternates(pAltRequest: COpaquePointer?, ppAlts: COpaquePointer?, pcAlts: COpaquePointer?): Int
    fun Commit(pAltRequest: COpaquePointer?, pAlt: COpaquePointer?, ppvResultExtra: COpaquePointer?, pcbResultExtra: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfece8294u, 0x2be1u, 0x408fu, 0x8e682de377092f0euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xfece8294u, 0x2be1u, 0x408fu, 0x8e682de377092f0euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ISpSRAlternatesImpl).GetAlternates(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ISpSRAlternatesImpl).Commit(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiISpSRAlternates2_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2)

open class ISpSRAlternates2(ptr: COpaquePointer) : ISpSRAlternates(ptr) {
    fun CommitText(pAltRequest: CPointer<*>?, pcszNewText: CPointer<*>?, commitFlags: Int): Int = checkHresult(abiISpSRAlternates2_5(ptr, pAltRequest, pcszNewText, commitFlags))
    fun CommitText(pAltRequest: CValuesRef<*>?, pcszNewText: CValuesRef<*>?, commitFlags: Int): Int = memScoped { CommitText(pAltRequest?.getPointer(this), pcszNewText?.getPointer(this), commitFlags) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf338f437u, 0xcb33u, 0x4020u, 0x9cabc71ff9ce12d3uL)
    }
}

interface ISpSRAlternates2Impl : ISpSRAlternatesImpl {
    fun CommitText(pAltRequest: COpaquePointer?, pcszNewText: COpaquePointer?, commitFlags: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf338f437u, 0xcb33u, 0x4020u, 0x9cabc71ff9ce12d3uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf338f437u, 0xcb33u, 0x4020u, 0x9cabc71ff9ce12d3uL), guidOf(0xfece8294u, 0x2be1u, 0x408fu, 0x8e682de377092f0euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ISpSRAlternates2Impl).GetAlternates(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ISpSRAlternates2Impl).Commit(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int -> implemented(self) { (it as ISpSRAlternates2Impl).CommitText(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiISpSREngine_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpSREngine_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiISpSREngine_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: Int, a6: Int, a7: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4), a5, a6, address(a7))

private fun abiISpSREngine_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpSREngine_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiISpSREngine_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpSREngine_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: UInt, a5: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), a4.toInt(), a5)

private fun abiISpSREngine_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpSREngine_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: Int, a4: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), a3, address(a4))

private fun abiISpSREngine_12(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: Int): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2)

private fun abiISpSREngine_13(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISpSREngine_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpSREngine_15(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiISpSREngine_16(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3))

private fun abiISpSREngine_17(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISpSREngine_18(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiISpSREngine_19(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISpSREngine_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpSREngine_21(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt): Int = method(self, 21).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt())

private fun abiISpSREngine_22(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt): Int = method(self, 22).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt())

private fun abiISpSREngine_23(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?, a3: Int): Int = method(self, 23).toCPointer<CFunction<(Long, Int, Long, Long, Int) -> Int>>()!!(address(self), a0, address(a1), address(a2), a3)

private fun abiISpSREngine_24(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2), address(a3))

private fun abiISpSREngine_25(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2), address(a3))

private fun abiISpSREngine_26(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2), address(a3))

private fun abiISpSREngine_27(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 27).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiISpSREngine_28(self: COpaquePointer?, a0: Int, a1: UInt, a2: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1.toInt(), address(a2))

private fun abiISpSREngine_29(self: COpaquePointer?, a0: Int, a1: UInt, a2: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1.toInt(), address(a2))

private fun abiISpSREngine_30(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3), address(a4))

private fun abiISpSREngine_31(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 31).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

open class ISpSREngine(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetSite(pSite: CPointer<*>?): Int = checkHresult(abiISpSREngine_3(ptr, pSite))
    fun SetSite(pSite: CValuesRef<*>?): Int = memScoped { SetSite(pSite?.getPointer(this)) }
    fun GetInputAudioFormat(pguidSourceFormatId: CPointer<*>?, pSourceWaveFormatEx: CPointer<*>?, pguidDesiredFormatId: CPointer<*>?, ppCoMemDesiredWaveFormatEx: CPointer<*>?): Int = checkHresult(abiISpSREngine_4(ptr, pguidSourceFormatId, pSourceWaveFormatEx, pguidDesiredFormatId, ppCoMemDesiredWaveFormatEx))
    fun GetInputAudioFormat(pguidSourceFormatId: CValuesRef<*>?, pSourceWaveFormatEx: CValuesRef<*>?, pguidDesiredFormatId: CValuesRef<*>?, ppCoMemDesiredWaveFormatEx: CValuesRef<*>?): Int = memScoped { GetInputAudioFormat(pguidSourceFormatId?.getPointer(this), pSourceWaveFormatEx?.getPointer(this), pguidDesiredFormatId?.getPointer(this), ppCoMemDesiredWaveFormatEx?.getPointer(this)) }
    fun RecognizeStream(rguidFmtId: CPointer<*>?, pWaveFormatEx: CPointer<*>?, hRequestSync: CPointer<*>?, hDataAvailable: CPointer<*>?, hExit: CPointer<*>?, fNewAudioStream: Int, fRealTimeAudio: Int, pAudioObjectToken: CPointer<*>?): Int = checkHresult(abiISpSREngine_5(ptr, rguidFmtId, pWaveFormatEx, hRequestSync, hDataAvailable, hExit, fNewAudioStream, fRealTimeAudio, pAudioObjectToken))
    fun RecognizeStream(rguidFmtId: CValuesRef<*>?, pWaveFormatEx: CValuesRef<*>?, hRequestSync: CValuesRef<*>?, hDataAvailable: CValuesRef<*>?, hExit: CValuesRef<*>?, fNewAudioStream: Int, fRealTimeAudio: Int, pAudioObjectToken: CValuesRef<*>?): Int = memScoped { RecognizeStream(rguidFmtId?.getPointer(this), pWaveFormatEx?.getPointer(this), hRequestSync?.getPointer(this), hDataAvailable?.getPointer(this), hExit?.getPointer(this), fNewAudioStream, fRealTimeAudio, pAudioObjectToken?.getPointer(this)) }
    fun SetRecoProfile(pProfile: CPointer<*>?): Int = checkHresult(abiISpSREngine_6(ptr, pProfile))
    fun SetRecoProfile(pProfile: CValuesRef<*>?): Int = memScoped { SetRecoProfile(pProfile?.getPointer(this)) }
    fun OnCreateGrammar(pvEngineRecoContext: CPointer<*>?, hSAPIGrammar: CPointer<*>?, ppvEngineGrammarContext: CPointer<*>?): Int = checkHresult(abiISpSREngine_7(ptr, pvEngineRecoContext, hSAPIGrammar, ppvEngineGrammarContext))
    fun OnCreateGrammar(pvEngineRecoContext: CValuesRef<*>?, hSAPIGrammar: CValuesRef<*>?, ppvEngineGrammarContext: CValuesRef<*>?): Int = memScoped { OnCreateGrammar(pvEngineRecoContext?.getPointer(this), hSAPIGrammar?.getPointer(this), ppvEngineGrammarContext?.getPointer(this)) }
    fun OnDeleteGrammar(pvEngineGrammar: CPointer<*>?): Int = checkHresult(abiISpSREngine_8(ptr, pvEngineGrammar))
    fun OnDeleteGrammar(pvEngineGrammar: CValuesRef<*>?): Int = memScoped { OnDeleteGrammar(pvEngineGrammar?.getPointer(this)) }
    fun LoadProprietaryGrammar(pvEngineGrammar: CPointer<*>?, rguidParam: CPointer<*>?, pszStringParam: CPointer<*>?, pvDataParam: CPointer<*>?, ulDataSize: UInt, Options: Int): Int = checkHresult(abiISpSREngine_9(ptr, pvEngineGrammar, rguidParam, pszStringParam, pvDataParam, ulDataSize, Options))
    fun LoadProprietaryGrammar(pvEngineGrammar: CValuesRef<*>?, rguidParam: CValuesRef<*>?, pszStringParam: CValuesRef<*>?, pvDataParam: CValuesRef<*>?, ulDataSize: UInt, Options: Int): Int = memScoped { LoadProprietaryGrammar(pvEngineGrammar?.getPointer(this), rguidParam?.getPointer(this), pszStringParam?.getPointer(this), pvDataParam?.getPointer(this), ulDataSize, Options) }
    fun UnloadProprietaryGrammar(pvEngineGrammar: CPointer<*>?): Int = checkHresult(abiISpSREngine_10(ptr, pvEngineGrammar))
    fun UnloadProprietaryGrammar(pvEngineGrammar: CValuesRef<*>?): Int = memScoped { UnloadProprietaryGrammar(pvEngineGrammar?.getPointer(this)) }
    fun SetProprietaryRuleState(pvEngineGrammar: CPointer<*>?, pszName: CPointer<*>?, pReserved: CPointer<*>?, NewState: Int, pcRulesChanged: CPointer<*>?): Int = checkHresult(abiISpSREngine_11(ptr, pvEngineGrammar, pszName, pReserved, NewState, pcRulesChanged))
    fun SetProprietaryRuleState(pvEngineGrammar: CValuesRef<*>?, pszName: CValuesRef<*>?, pReserved: CValuesRef<*>?, NewState: Int, pcRulesChanged: CValuesRef<*>?): Int = memScoped { SetProprietaryRuleState(pvEngineGrammar?.getPointer(this), pszName?.getPointer(this), pReserved?.getPointer(this), NewState, pcRulesChanged?.getPointer(this)) }
    fun SetProprietaryRuleIdState(pvEngineGrammar: CPointer<*>?, dwRuleId: UInt, NewState: Int): Int = checkHresult(abiISpSREngine_12(ptr, pvEngineGrammar, dwRuleId, NewState))
    fun SetProprietaryRuleIdState(pvEngineGrammar: CValuesRef<*>?, dwRuleId: UInt, NewState: Int): Int = memScoped { SetProprietaryRuleIdState(pvEngineGrammar?.getPointer(this), dwRuleId, NewState) }
    fun LoadSLM(pvEngineGrammar: CPointer<*>?, pszTopicName: CPointer<*>?): Int = checkHresult(abiISpSREngine_13(ptr, pvEngineGrammar, pszTopicName))
    fun LoadSLM(pvEngineGrammar: CValuesRef<*>?, pszTopicName: CValuesRef<*>?): Int = memScoped { LoadSLM(pvEngineGrammar?.getPointer(this), pszTopicName?.getPointer(this)) }
    fun UnloadSLM(pvEngineGrammar: CPointer<*>?): Int = checkHresult(abiISpSREngine_14(ptr, pvEngineGrammar))
    fun UnloadSLM(pvEngineGrammar: CValuesRef<*>?): Int = memScoped { UnloadSLM(pvEngineGrammar?.getPointer(this)) }
    fun SetSLMState(pvEngineGrammar: CPointer<*>?, NewState: Int): Int = checkHresult(abiISpSREngine_15(ptr, pvEngineGrammar, NewState))
    fun SetSLMState(pvEngineGrammar: CValuesRef<*>?, NewState: Int): Int = memScoped { SetSLMState(pvEngineGrammar?.getPointer(this), NewState) }
    fun SetWordSequenceData(pvEngineGrammar: CPointer<*>?, pText: CPointer<*>?, cchText: UInt, pInfo: CPointer<*>?): Int = checkHresult(abiISpSREngine_16(ptr, pvEngineGrammar, pText, cchText, pInfo))
    fun SetWordSequenceData(pvEngineGrammar: CValuesRef<*>?, pText: CValuesRef<*>?, cchText: UInt, pInfo: CValuesRef<*>?): Int = memScoped { SetWordSequenceData(pvEngineGrammar?.getPointer(this), pText?.getPointer(this), cchText, pInfo?.getPointer(this)) }
    fun SetTextSelection(pvEngineGrammar: CPointer<*>?, pInfo: CPointer<*>?): Int = checkHresult(abiISpSREngine_17(ptr, pvEngineGrammar, pInfo))
    fun SetTextSelection(pvEngineGrammar: CValuesRef<*>?, pInfo: CValuesRef<*>?): Int = memScoped { SetTextSelection(pvEngineGrammar?.getPointer(this), pInfo?.getPointer(this)) }
    fun IsPronounceable(pvEngineGrammar: CPointer<*>?, pszWord: CPointer<*>?, pWordPronounceable: CPointer<*>?): Int = checkHresult(abiISpSREngine_18(ptr, pvEngineGrammar, pszWord, pWordPronounceable))
    fun IsPronounceable(pvEngineGrammar: CValuesRef<*>?, pszWord: CValuesRef<*>?, pWordPronounceable: CValuesRef<*>?): Int = memScoped { IsPronounceable(pvEngineGrammar?.getPointer(this), pszWord?.getPointer(this), pWordPronounceable?.getPointer(this)) }
    fun OnCreateRecoContext(hSAPIRecoContext: CPointer<*>?, ppvEngineContext: CPointer<*>?): Int = checkHresult(abiISpSREngine_19(ptr, hSAPIRecoContext, ppvEngineContext))
    fun OnCreateRecoContext(hSAPIRecoContext: CValuesRef<*>?, ppvEngineContext: CValuesRef<*>?): Int = memScoped { OnCreateRecoContext(hSAPIRecoContext?.getPointer(this), ppvEngineContext?.getPointer(this)) }
    fun OnDeleteRecoContext(pvEngineContext: CPointer<*>?): Int = checkHresult(abiISpSREngine_20(ptr, pvEngineContext))
    fun OnDeleteRecoContext(pvEngineContext: CValuesRef<*>?): Int = memScoped { OnDeleteRecoContext(pvEngineContext?.getPointer(this)) }
    fun PrivateCall(pvEngineContext: CPointer<*>?, pCallFrame: CPointer<*>?, ulCallFrameSize: UInt): Int = checkHresult(abiISpSREngine_21(ptr, pvEngineContext, pCallFrame, ulCallFrameSize))
    fun PrivateCall(pvEngineContext: CValuesRef<*>?, pCallFrame: CValuesRef<*>?, ulCallFrameSize: UInt): Int = memScoped { PrivateCall(pvEngineContext?.getPointer(this), pCallFrame?.getPointer(this), ulCallFrameSize) }
    fun SetAdaptationData(pvEngineContext: CPointer<*>?, pAdaptationData: CPointer<*>?, cch: UInt): Int = checkHresult(abiISpSREngine_22(ptr, pvEngineContext, pAdaptationData, cch))
    fun SetAdaptationData(pvEngineContext: CValuesRef<*>?, pAdaptationData: CValuesRef<*>?, cch: UInt): Int = memScoped { SetAdaptationData(pvEngineContext?.getPointer(this), pAdaptationData?.getPointer(this), cch) }
    fun SetPropertyNum(eSrc: Int, pvSrcObj: CPointer<*>?, pName: CPointer<*>?, lValue: Int): Int = checkHresult(abiISpSREngine_23(ptr, eSrc, pvSrcObj, pName, lValue))
    fun SetPropertyNum(eSrc: Int, pvSrcObj: CValuesRef<*>?, pName: CValuesRef<*>?, lValue: Int): Int = memScoped { SetPropertyNum(eSrc, pvSrcObj?.getPointer(this), pName?.getPointer(this), lValue) }
    fun GetPropertyNum(eSrc: Int, pvSrcObj: CPointer<*>?, pName: CPointer<*>?, lValue: CPointer<*>?): Int = checkHresult(abiISpSREngine_24(ptr, eSrc, pvSrcObj, pName, lValue))
    fun GetPropertyNum(eSrc: Int, pvSrcObj: CValuesRef<*>?, pName: CValuesRef<*>?, lValue: CValuesRef<*>?): Int = memScoped { GetPropertyNum(eSrc, pvSrcObj?.getPointer(this), pName?.getPointer(this), lValue?.getPointer(this)) }
    fun SetPropertyString(eSrc: Int, pvSrcObj: CPointer<*>?, pName: CPointer<*>?, pValue: CPointer<*>?): Int = checkHresult(abiISpSREngine_25(ptr, eSrc, pvSrcObj, pName, pValue))
    fun SetPropertyString(eSrc: Int, pvSrcObj: CValuesRef<*>?, pName: CValuesRef<*>?, pValue: CValuesRef<*>?): Int = memScoped { SetPropertyString(eSrc, pvSrcObj?.getPointer(this), pName?.getPointer(this), pValue?.getPointer(this)) }
    fun GetPropertyString(eSrc: Int, pvSrcObj: CPointer<*>?, pName: CPointer<*>?, ppCoMemValue: CPointer<*>?): Int = checkHresult(abiISpSREngine_26(ptr, eSrc, pvSrcObj, pName, ppCoMemValue))
    fun GetPropertyString(eSrc: Int, pvSrcObj: CValuesRef<*>?, pName: CValuesRef<*>?, ppCoMemValue: CValuesRef<*>?): Int = memScoped { GetPropertyString(eSrc, pvSrcObj?.getPointer(this), pName?.getPointer(this), ppCoMemValue?.getPointer(this)) }
    fun SetGrammarState(pvEngineGrammar: CPointer<*>?, eGrammarState: Int): Int = checkHresult(abiISpSREngine_27(ptr, pvEngineGrammar, eGrammarState))
    fun SetGrammarState(pvEngineGrammar: CValuesRef<*>?, eGrammarState: Int): Int = memScoped { SetGrammarState(pvEngineGrammar?.getPointer(this), eGrammarState) }
    fun WordNotify(Action: Int, cWords: UInt, pWords: CPointer<*>?): Int = checkHresult(abiISpSREngine_28(ptr, Action, cWords, pWords))
    fun WordNotify(Action: Int, cWords: UInt, pWords: CValuesRef<*>?): Int = memScoped { WordNotify(Action, cWords, pWords?.getPointer(this)) }
    fun RuleNotify(Action: Int, cRules: UInt, pRules: CPointer<*>?): Int = checkHresult(abiISpSREngine_29(ptr, Action, cRules, pRules))
    fun RuleNotify(Action: Int, cRules: UInt, pRules: CValuesRef<*>?): Int = memScoped { RuleNotify(Action, cRules, pRules?.getPointer(this)) }
    fun PrivateCallEx(pvEngineContext: CPointer<*>?, pInCallFrame: CPointer<*>?, ulInCallFrameSize: UInt, ppvCoMemResponse: CPointer<*>?, pulResponseSize: CPointer<*>?): Int = checkHresult(abiISpSREngine_30(ptr, pvEngineContext, pInCallFrame, ulInCallFrameSize, ppvCoMemResponse, pulResponseSize))
    fun PrivateCallEx(pvEngineContext: CValuesRef<*>?, pInCallFrame: CValuesRef<*>?, ulInCallFrameSize: UInt, ppvCoMemResponse: CValuesRef<*>?, pulResponseSize: CValuesRef<*>?): Int = memScoped { PrivateCallEx(pvEngineContext?.getPointer(this), pInCallFrame?.getPointer(this), ulInCallFrameSize, ppvCoMemResponse?.getPointer(this), pulResponseSize?.getPointer(this)) }
    fun SetContextState(pvEngineContext: CPointer<*>?, eContextState: Int): Int = checkHresult(abiISpSREngine_31(ptr, pvEngineContext, eContextState))
    fun SetContextState(pvEngineContext: CValuesRef<*>?, eContextState: Int): Int = memScoped { SetContextState(pvEngineContext?.getPointer(this), eContextState) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2f472991u, 0x854bu, 0x4465u, 0xb613fbafb3ad8ed8uL)
    }
}

interface ISpSREngineImpl {
    fun SetSite(pSite: COpaquePointer?): Int
    fun GetInputAudioFormat(pguidSourceFormatId: COpaquePointer?, pSourceWaveFormatEx: COpaquePointer?, pguidDesiredFormatId: COpaquePointer?, ppCoMemDesiredWaveFormatEx: COpaquePointer?): Int
    fun RecognizeStream(rguidFmtId: COpaquePointer?, pWaveFormatEx: COpaquePointer?, hRequestSync: COpaquePointer?, hDataAvailable: COpaquePointer?, hExit: COpaquePointer?, fNewAudioStream: Int, fRealTimeAudio: Int, pAudioObjectToken: COpaquePointer?): Int
    fun SetRecoProfile(pProfile: COpaquePointer?): Int
    fun OnCreateGrammar(pvEngineRecoContext: COpaquePointer?, hSAPIGrammar: COpaquePointer?, ppvEngineGrammarContext: COpaquePointer?): Int
    fun OnDeleteGrammar(pvEngineGrammar: COpaquePointer?): Int
    fun LoadProprietaryGrammar(pvEngineGrammar: COpaquePointer?, rguidParam: COpaquePointer?, pszStringParam: COpaquePointer?, pvDataParam: COpaquePointer?, ulDataSize: UInt, Options: Int): Int
    fun UnloadProprietaryGrammar(pvEngineGrammar: COpaquePointer?): Int
    fun SetProprietaryRuleState(pvEngineGrammar: COpaquePointer?, pszName: COpaquePointer?, pReserved: COpaquePointer?, NewState: Int, pcRulesChanged: COpaquePointer?): Int
    fun SetProprietaryRuleIdState(pvEngineGrammar: COpaquePointer?, dwRuleId: UInt, NewState: Int): Int
    fun LoadSLM(pvEngineGrammar: COpaquePointer?, pszTopicName: COpaquePointer?): Int
    fun UnloadSLM(pvEngineGrammar: COpaquePointer?): Int
    fun SetSLMState(pvEngineGrammar: COpaquePointer?, NewState: Int): Int
    fun SetWordSequenceData(pvEngineGrammar: COpaquePointer?, pText: COpaquePointer?, cchText: UInt, pInfo: COpaquePointer?): Int
    fun SetTextSelection(pvEngineGrammar: COpaquePointer?, pInfo: COpaquePointer?): Int
    fun IsPronounceable(pvEngineGrammar: COpaquePointer?, pszWord: COpaquePointer?, pWordPronounceable: COpaquePointer?): Int
    fun OnCreateRecoContext(hSAPIRecoContext: COpaquePointer?, ppvEngineContext: COpaquePointer?): Int
    fun OnDeleteRecoContext(pvEngineContext: COpaquePointer?): Int
    fun PrivateCall(pvEngineContext: COpaquePointer?, pCallFrame: COpaquePointer?, ulCallFrameSize: UInt): Int
    fun SetAdaptationData(pvEngineContext: COpaquePointer?, pAdaptationData: COpaquePointer?, cch: UInt): Int
    fun SetPropertyNum(eSrc: Int, pvSrcObj: COpaquePointer?, pName: COpaquePointer?, lValue: Int): Int
    fun GetPropertyNum(eSrc: Int, pvSrcObj: COpaquePointer?, pName: COpaquePointer?, lValue: COpaquePointer?): Int
    fun SetPropertyString(eSrc: Int, pvSrcObj: COpaquePointer?, pName: COpaquePointer?, pValue: COpaquePointer?): Int
    fun GetPropertyString(eSrc: Int, pvSrcObj: COpaquePointer?, pName: COpaquePointer?, ppCoMemValue: COpaquePointer?): Int
    fun SetGrammarState(pvEngineGrammar: COpaquePointer?, eGrammarState: Int): Int
    fun WordNotify(Action: Int, cWords: UInt, pWords: COpaquePointer?): Int
    fun RuleNotify(Action: Int, cRules: UInt, pRules: COpaquePointer?): Int
    fun PrivateCallEx(pvEngineContext: COpaquePointer?, pInCallFrame: COpaquePointer?, ulInCallFrameSize: UInt, ppvCoMemResponse: COpaquePointer?, pulResponseSize: COpaquePointer?): Int
    fun SetContextState(pvEngineContext: COpaquePointer?, eContextState: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2f472991u, 0x854bu, 0x4465u, 0xb613fbafb3ad8ed8uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2f472991u, 0x854bu, 0x4465u, 0xb613fbafb3ad8ed8uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpSREngineImpl).SetSite(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ISpSREngineImpl).GetInputAudioFormat(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: Int, a6: Int, a7: COpaquePointer? -> implemented(self) { (it as ISpSREngineImpl).RecognizeStream(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpSREngineImpl).SetRecoProfile(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ISpSREngineImpl).OnCreateGrammar(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpSREngineImpl).OnDeleteGrammar(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: UInt, a5: Int -> implemented(self) { (it as ISpSREngineImpl).LoadProprietaryGrammar(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpSREngineImpl).UnloadProprietaryGrammar(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: Int, a4: COpaquePointer? -> implemented(self) { (it as ISpSREngineImpl).SetProprietaryRuleState(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: Int -> implemented(self) { (it as ISpSREngineImpl).SetProprietaryRuleIdState(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISpSREngineImpl).LoadSLM(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpSREngineImpl).UnloadSLM(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as ISpSREngineImpl).SetSLMState(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as ISpSREngineImpl).SetWordSequenceData(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISpSREngineImpl).SetTextSelection(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ISpSREngineImpl).IsPronounceable(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISpSREngineImpl).OnCreateRecoContext(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpSREngineImpl).OnDeleteRecoContext(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as ISpSREngineImpl).PrivateCall(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as ISpSREngineImpl).SetAdaptationData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer?, a3: Int -> implemented(self) { (it as ISpSREngineImpl).SetPropertyNum(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ISpSREngineImpl).GetPropertyNum(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ISpSREngineImpl).SetPropertyString(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ISpSREngineImpl).GetPropertyString(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as ISpSREngineImpl).SetGrammarState(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISpSREngineImpl).WordNotify(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISpSREngineImpl).RuleNotify(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ISpSREngineImpl).PrivateCallEx(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as ISpSREngineImpl).SetContextState(a0, a1) } },
            ))
        }
    }
}

private fun abiISpSREngine2_32(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 32).toCPointer<CFunction<(Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3), address(a4))

private fun abiISpSREngine2_33(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?, a4: Int, a5: Int): Int = method(self, 33).toCPointer<CFunction<(Long, Long, Long, Int, Long, Int, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3), a4, a5)

private fun abiISpSREngine2_34(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int): Int = method(self, 34).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2)

private fun abiISpSREngine2_35(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int): Int = method(self, 35).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2)

private fun abiISpSREngine2_36(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 36).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiISpSREngine2_37(self: COpaquePointer?, a0: CPointer<*>?, a1: Float): Int = method(self, 37).toCPointer<CFunction<(Long, Long, Float) -> Int>>()!!(address(self), address(a0), a1)

private fun abiISpSREngine2_38(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Float): Int = method(self, 38).toCPointer<CFunction<(Long, Long, Long, Float) -> Int>>()!!(address(self), address(a0), address(a1), a2)

private fun abiISpSREngine2_39(self: COpaquePointer?, a0: Int, a1: Int): Int = method(self, 39).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1)

private fun abiISpSREngine2_40(self: COpaquePointer?): Int = method(self, 40).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiISpSREngine2_41(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt): Int = method(self, 41).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt())

private fun abiISpSREngine2_42(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 42).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

open class ISpSREngine2(ptr: COpaquePointer) : ISpSREngine(ptr) {
    fun PrivateCallImmediate(pvEngineContext: CPointer<*>?, pInCallFrame: CPointer<*>?, ulInCallFrameSize: UInt, ppvCoMemResponse: CPointer<*>?, pulResponseSize: CPointer<*>?): Int = checkHresult(abiISpSREngine2_32(ptr, pvEngineContext, pInCallFrame, ulInCallFrameSize, ppvCoMemResponse, pulResponseSize))
    fun PrivateCallImmediate(pvEngineContext: CValuesRef<*>?, pInCallFrame: CValuesRef<*>?, ulInCallFrameSize: UInt, ppvCoMemResponse: CValuesRef<*>?, pulResponseSize: CValuesRef<*>?): Int = memScoped { PrivateCallImmediate(pvEngineContext?.getPointer(this), pInCallFrame?.getPointer(this), ulInCallFrameSize, ppvCoMemResponse?.getPointer(this), pulResponseSize?.getPointer(this)) }
    fun SetAdaptationData2(pvEngineContext: CPointer<*>?, pAdaptationData: CPointer<*>?, cch: UInt, pTopicName: CPointer<*>?, eSettings: Int, eRelevance: Int): Int = checkHresult(abiISpSREngine2_33(ptr, pvEngineContext, pAdaptationData, cch, pTopicName, eSettings, eRelevance))
    fun SetAdaptationData2(pvEngineContext: CValuesRef<*>?, pAdaptationData: CValuesRef<*>?, cch: UInt, pTopicName: CValuesRef<*>?, eSettings: Int, eRelevance: Int): Int = memScoped { SetAdaptationData2(pvEngineContext?.getPointer(this), pAdaptationData?.getPointer(this), cch, pTopicName?.getPointer(this), eSettings, eRelevance) }
    fun SetGrammarPrefix(pvEngineGrammar: CPointer<*>?, pszPrefix: CPointer<*>?, fIsPrefixRequired: Int): Int = checkHresult(abiISpSREngine2_34(ptr, pvEngineGrammar, pszPrefix, fIsPrefixRequired))
    fun SetGrammarPrefix(pvEngineGrammar: CValuesRef<*>?, pszPrefix: CValuesRef<*>?, fIsPrefixRequired: Int): Int = memScoped { SetGrammarPrefix(pvEngineGrammar?.getPointer(this), pszPrefix?.getPointer(this), fIsPrefixRequired) }
    fun SetRulePriority(hRule: CPointer<*>?, pvClientRuleContext: CPointer<*>?, nRulePriority: Int): Int = checkHresult(abiISpSREngine2_35(ptr, hRule, pvClientRuleContext, nRulePriority))
    fun SetRulePriority(hRule: CValuesRef<*>?, pvClientRuleContext: CValuesRef<*>?, nRulePriority: Int): Int = memScoped { SetRulePriority(hRule?.getPointer(this), pvClientRuleContext?.getPointer(this), nRulePriority) }
    fun EmulateRecognition(pPhrase: CPointer<*>?, dwCompareFlags: UInt): Int = checkHresult(abiISpSREngine2_36(ptr, pPhrase, dwCompareFlags))
    fun EmulateRecognition(pPhrase: CValuesRef<*>?, dwCompareFlags: UInt): Int = memScoped { EmulateRecognition(pPhrase?.getPointer(this), dwCompareFlags) }
    fun SetSLMWeight(pvEngineGrammar: CPointer<*>?, flWeight: Float): Int = checkHresult(abiISpSREngine2_37(ptr, pvEngineGrammar, flWeight))
    fun SetSLMWeight(pvEngineGrammar: CValuesRef<*>?, flWeight: Float): Int = memScoped { SetSLMWeight(pvEngineGrammar?.getPointer(this), flWeight) }
    fun SetRuleWeight(hRule: CPointer<*>?, pvClientRuleContext: CPointer<*>?, flWeight: Float): Int = checkHresult(abiISpSREngine2_38(ptr, hRule, pvClientRuleContext, flWeight))
    fun SetRuleWeight(hRule: CValuesRef<*>?, pvClientRuleContext: CValuesRef<*>?, flWeight: Float): Int = memScoped { SetRuleWeight(hRule?.getPointer(this), pvClientRuleContext?.getPointer(this), flWeight) }
    fun SetTrainingState(fDoingTraining: Int, fAdaptFromTrainingData: Int): Int = checkHresult(abiISpSREngine2_39(ptr, fDoingTraining, fAdaptFromTrainingData))
    fun ResetAcousticModelAdaptation(): Int = checkHresult(abiISpSREngine2_40(ptr))
    fun OnLoadCFG(pvEngineGrammar: CPointer<*>?, pGrammarData: CPointer<*>?, ulGrammarID: UInt): Int = checkHresult(abiISpSREngine2_41(ptr, pvEngineGrammar, pGrammarData, ulGrammarID))
    fun OnLoadCFG(pvEngineGrammar: CValuesRef<*>?, pGrammarData: CValuesRef<*>?, ulGrammarID: UInt): Int = memScoped { OnLoadCFG(pvEngineGrammar?.getPointer(this), pGrammarData?.getPointer(this), ulGrammarID) }
    fun OnUnloadCFG(pvEngineGrammar: CPointer<*>?, ulGrammarID: UInt): Int = checkHresult(abiISpSREngine2_42(ptr, pvEngineGrammar, ulGrammarID))
    fun OnUnloadCFG(pvEngineGrammar: CValuesRef<*>?, ulGrammarID: UInt): Int = memScoped { OnUnloadCFG(pvEngineGrammar?.getPointer(this), ulGrammarID) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7ba627d8u, 0x33f9u, 0x4375u, 0x90c59985aee5ede5uL)
    }
}

interface ISpSREngine2Impl : ISpSREngineImpl {
    fun PrivateCallImmediate(pvEngineContext: COpaquePointer?, pInCallFrame: COpaquePointer?, ulInCallFrameSize: UInt, ppvCoMemResponse: COpaquePointer?, pulResponseSize: COpaquePointer?): Int
    fun SetAdaptationData2(pvEngineContext: COpaquePointer?, pAdaptationData: COpaquePointer?, cch: UInt, pTopicName: COpaquePointer?, eSettings: Int, eRelevance: Int): Int
    fun SetGrammarPrefix(pvEngineGrammar: COpaquePointer?, pszPrefix: COpaquePointer?, fIsPrefixRequired: Int): Int
    fun SetRulePriority(hRule: COpaquePointer?, pvClientRuleContext: COpaquePointer?, nRulePriority: Int): Int
    fun EmulateRecognition(pPhrase: COpaquePointer?, dwCompareFlags: UInt): Int
    fun SetSLMWeight(pvEngineGrammar: COpaquePointer?, flWeight: Float): Int
    fun SetRuleWeight(hRule: COpaquePointer?, pvClientRuleContext: COpaquePointer?, flWeight: Float): Int
    fun SetTrainingState(fDoingTraining: Int, fAdaptFromTrainingData: Int): Int
    fun ResetAcousticModelAdaptation(): Int
    fun OnLoadCFG(pvEngineGrammar: COpaquePointer?, pGrammarData: COpaquePointer?, ulGrammarID: UInt): Int
    fun OnUnloadCFG(pvEngineGrammar: COpaquePointer?, ulGrammarID: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7ba627d8u, 0x33f9u, 0x4375u, 0x90c59985aee5ede5uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x7ba627d8u, 0x33f9u, 0x4375u, 0x90c59985aee5ede5uL), guidOf(0x2f472991u, 0x854bu, 0x4465u, 0xb613fbafb3ad8ed8uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpSREngine2Impl).SetSite(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ISpSREngine2Impl).GetInputAudioFormat(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: Int, a6: Int, a7: COpaquePointer? -> implemented(self) { (it as ISpSREngine2Impl).RecognizeStream(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpSREngine2Impl).SetRecoProfile(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ISpSREngine2Impl).OnCreateGrammar(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpSREngine2Impl).OnDeleteGrammar(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: UInt, a5: Int -> implemented(self) { (it as ISpSREngine2Impl).LoadProprietaryGrammar(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpSREngine2Impl).UnloadProprietaryGrammar(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: Int, a4: COpaquePointer? -> implemented(self) { (it as ISpSREngine2Impl).SetProprietaryRuleState(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: Int -> implemented(self) { (it as ISpSREngine2Impl).SetProprietaryRuleIdState(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISpSREngine2Impl).LoadSLM(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpSREngine2Impl).UnloadSLM(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as ISpSREngine2Impl).SetSLMState(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as ISpSREngine2Impl).SetWordSequenceData(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISpSREngine2Impl).SetTextSelection(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ISpSREngine2Impl).IsPronounceable(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISpSREngine2Impl).OnCreateRecoContext(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpSREngine2Impl).OnDeleteRecoContext(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as ISpSREngine2Impl).PrivateCall(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as ISpSREngine2Impl).SetAdaptationData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer?, a3: Int -> implemented(self) { (it as ISpSREngine2Impl).SetPropertyNum(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ISpSREngine2Impl).GetPropertyNum(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ISpSREngine2Impl).SetPropertyString(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ISpSREngine2Impl).GetPropertyString(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as ISpSREngine2Impl).SetGrammarState(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISpSREngine2Impl).WordNotify(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISpSREngine2Impl).RuleNotify(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ISpSREngine2Impl).PrivateCallEx(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as ISpSREngine2Impl).SetContextState(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ISpSREngine2Impl).PrivateCallImmediate(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: Int, a5: Int -> implemented(self) { (it as ISpSREngine2Impl).SetAdaptationData2(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int -> implemented(self) { (it as ISpSREngine2Impl).SetGrammarPrefix(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int -> implemented(self) { (it as ISpSREngine2Impl).SetRulePriority(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as ISpSREngine2Impl).EmulateRecognition(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Float -> implemented(self) { (it as ISpSREngine2Impl).SetSLMWeight(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Float -> implemented(self) { (it as ISpSREngine2Impl).SetRuleWeight(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int -> implemented(self) { (it as ISpSREngine2Impl).SetTrainingState(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ISpSREngine2Impl).ResetAcousticModelAdaptation() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as ISpSREngine2Impl).OnLoadCFG(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as ISpSREngine2Impl).OnUnloadCFG(a0, a1) } },
            ))
        }
    }
}

private fun abiISpSREngineSite_3(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiISpSREngineSite_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpSREngineSite_5(self: COpaquePointer?, a0: UInt): Int = method(self, 5).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiISpSREngineSite_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISpSREngineSite_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpSREngineSite_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISpSREngineSite_9(self: COpaquePointer?, a0: ULong): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0.toLong())

private fun abiISpSREngineSite_10(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiISpSREngineSite_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISpSREngineSite_12(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiISpSREngineSite_13(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISpSREngineSite_14(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISpSREngineSite_15(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiISpSREngineSite_16(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISpSREngineSite_17(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISpSREngineSite_18(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISpSREngineSite_19(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISpSREngineSite_20(self: COpaquePointer?, a0: ULong): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0.toLong())

open class ISpSREngineSite(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Read(pv: CPointer<*>?, cb: UInt, pcbRead: CPointer<*>?): Int = checkHresult(abiISpSREngineSite_3(ptr, pv, cb, pcbRead))
    fun Read(pv: CValuesRef<*>?, cb: UInt, pcbRead: CValuesRef<*>?): Int = memScoped { Read(pv?.getPointer(this), cb, pcbRead?.getPointer(this)) }
    fun DataAvailable(pcb: CPointer<*>?): Int = checkHresult(abiISpSREngineSite_4(ptr, pcb))
    fun DataAvailable(pcb: CValuesRef<*>?): Int = memScoped { DataAvailable(pcb?.getPointer(this)) }
    fun SetBufferNotifySize(cbSize: UInt): Int = checkHresult(abiISpSREngineSite_5(ptr, cbSize))
    fun ParseFromTransitions(pParseInfo: CPointer<*>?, ppNewPhrase: CPointer<*>?): Int = checkHresult(abiISpSREngineSite_6(ptr, pParseInfo, ppNewPhrase))
    fun ParseFromTransitions(pParseInfo: CValuesRef<*>?, ppNewPhrase: CValuesRef<*>?): Int = memScoped { ParseFromTransitions(pParseInfo?.getPointer(this), ppNewPhrase?.getPointer(this)) }
    fun Recognition(pResultInfo: CPointer<*>?): Int = checkHresult(abiISpSREngineSite_7(ptr, pResultInfo))
    fun Recognition(pResultInfo: CValuesRef<*>?): Int = memScoped { Recognition(pResultInfo?.getPointer(this)) }
    fun AddEvent(pEvent: CPointer<*>?, hSAPIRecoContext: CPointer<*>?): Int = checkHresult(abiISpSREngineSite_8(ptr, pEvent, hSAPIRecoContext))
    fun AddEvent(pEvent: CValuesRef<*>?, hSAPIRecoContext: CValuesRef<*>?): Int = memScoped { AddEvent(pEvent?.getPointer(this), hSAPIRecoContext?.getPointer(this)) }
    fun Synchronize(ullProcessedThruPos: ULong): Int = checkHresult(abiISpSREngineSite_9(ptr, ullProcessedThruPos))
    fun GetWordInfo(pWordEntry: CPointer<*>?, Options: Int): Int = checkHresult(abiISpSREngineSite_10(ptr, pWordEntry, Options))
    fun GetWordInfo(pWordEntry: CValuesRef<*>?, Options: Int): Int = memScoped { GetWordInfo(pWordEntry?.getPointer(this), Options) }
    fun SetWordClientContext(hWord: CPointer<*>?, pvClientContext: CPointer<*>?): Int = checkHresult(abiISpSREngineSite_11(ptr, hWord, pvClientContext))
    fun SetWordClientContext(hWord: CValuesRef<*>?, pvClientContext: CValuesRef<*>?): Int = memScoped { SetWordClientContext(hWord?.getPointer(this), pvClientContext?.getPointer(this)) }
    fun GetRuleInfo(pRuleEntry: CPointer<*>?, Options: Int): Int = checkHresult(abiISpSREngineSite_12(ptr, pRuleEntry, Options))
    fun GetRuleInfo(pRuleEntry: CValuesRef<*>?, Options: Int): Int = memScoped { GetRuleInfo(pRuleEntry?.getPointer(this), Options) }
    fun SetRuleClientContext(hRule: CPointer<*>?, pvClientContext: CPointer<*>?): Int = checkHresult(abiISpSREngineSite_13(ptr, hRule, pvClientContext))
    fun SetRuleClientContext(hRule: CValuesRef<*>?, pvClientContext: CValuesRef<*>?): Int = memScoped { SetRuleClientContext(hRule?.getPointer(this), pvClientContext?.getPointer(this)) }
    fun GetStateInfo(hState: CPointer<*>?, pStateInfo: CPointer<*>?): Int = checkHresult(abiISpSREngineSite_14(ptr, hState, pStateInfo))
    fun GetStateInfo(hState: CValuesRef<*>?, pStateInfo: CValuesRef<*>?): Int = memScoped { GetStateInfo(hState?.getPointer(this), pStateInfo?.getPointer(this)) }
    fun GetResource(hRule: CPointer<*>?, pszResourceName: CPointer<*>?, ppCoMemResource: CPointer<*>?): Int = checkHresult(abiISpSREngineSite_15(ptr, hRule, pszResourceName, ppCoMemResource))
    fun GetResource(hRule: CValuesRef<*>?, pszResourceName: CValuesRef<*>?, ppCoMemResource: CValuesRef<*>?): Int = memScoped { GetResource(hRule?.getPointer(this), pszResourceName?.getPointer(this), ppCoMemResource?.getPointer(this)) }
    fun GetTransitionProperty(ID: CPointer<*>?, ppCoMemProperty: CPointer<*>?): Int = checkHresult(abiISpSREngineSite_16(ptr, ID, ppCoMemProperty))
    fun GetTransitionProperty(ID: CValuesRef<*>?, ppCoMemProperty: CValuesRef<*>?): Int = memScoped { GetTransitionProperty(ID?.getPointer(this), ppCoMemProperty?.getPointer(this)) }
    fun IsAlternate(hRule: CPointer<*>?, hAltRule: CPointer<*>?): Int = checkHresult(abiISpSREngineSite_17(ptr, hRule, hAltRule))
    fun IsAlternate(hRule: CValuesRef<*>?, hAltRule: CValuesRef<*>?): Int = memScoped { IsAlternate(hRule?.getPointer(this), hAltRule?.getPointer(this)) }
    fun GetMaxAlternates(hRule: CPointer<*>?, pulNumAlts: CPointer<*>?): Int = checkHresult(abiISpSREngineSite_18(ptr, hRule, pulNumAlts))
    fun GetMaxAlternates(hRule: CValuesRef<*>?, pulNumAlts: CValuesRef<*>?): Int = memScoped { GetMaxAlternates(hRule?.getPointer(this), pulNumAlts?.getPointer(this)) }
    fun GetContextMaxAlternates(hContext: CPointer<*>?, pulNumAlts: CPointer<*>?): Int = checkHresult(abiISpSREngineSite_19(ptr, hContext, pulNumAlts))
    fun GetContextMaxAlternates(hContext: CValuesRef<*>?, pulNumAlts: CValuesRef<*>?): Int = memScoped { GetContextMaxAlternates(hContext?.getPointer(this), pulNumAlts?.getPointer(this)) }
    fun UpdateRecoPos(ullCurrentRecoPos: ULong): Int = checkHresult(abiISpSREngineSite_20(ptr, ullCurrentRecoPos))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3b414aecu, 0x720cu, 0x4883u, 0xb9ef178cd394fb3auL)
    }
}

interface ISpSREngineSiteImpl {
    fun Read(pv: COpaquePointer?, cb: UInt, pcbRead: COpaquePointer?): Int
    fun DataAvailable(pcb: COpaquePointer?): Int
    fun SetBufferNotifySize(cbSize: UInt): Int
    fun ParseFromTransitions(pParseInfo: COpaquePointer?, ppNewPhrase: COpaquePointer?): Int
    fun Recognition(pResultInfo: COpaquePointer?): Int
    fun AddEvent(pEvent: COpaquePointer?, hSAPIRecoContext: COpaquePointer?): Int
    fun Synchronize(ullProcessedThruPos: ULong): Int
    fun GetWordInfo(pWordEntry: COpaquePointer?, Options: Int): Int
    fun SetWordClientContext(hWord: COpaquePointer?, pvClientContext: COpaquePointer?): Int
    fun GetRuleInfo(pRuleEntry: COpaquePointer?, Options: Int): Int
    fun SetRuleClientContext(hRule: COpaquePointer?, pvClientContext: COpaquePointer?): Int
    fun GetStateInfo(hState: COpaquePointer?, pStateInfo: COpaquePointer?): Int
    fun GetResource(hRule: COpaquePointer?, pszResourceName: COpaquePointer?, ppCoMemResource: COpaquePointer?): Int
    fun GetTransitionProperty(ID: COpaquePointer?, ppCoMemProperty: COpaquePointer?): Int
    fun IsAlternate(hRule: COpaquePointer?, hAltRule: COpaquePointer?): Int
    fun GetMaxAlternates(hRule: COpaquePointer?, pulNumAlts: COpaquePointer?): Int
    fun GetContextMaxAlternates(hContext: COpaquePointer?, pulNumAlts: COpaquePointer?): Int
    fun UpdateRecoPos(ullCurrentRecoPos: ULong): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3b414aecu, 0x720cu, 0x4883u, 0xb9ef178cd394fb3auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3b414aecu, 0x720cu, 0x4883u, 0xb9ef178cd394fb3auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISpSREngineSiteImpl).Read(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpSREngineSiteImpl).DataAvailable(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ISpSREngineSiteImpl).SetBufferNotifySize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISpSREngineSiteImpl).ParseFromTransitions(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpSREngineSiteImpl).Recognition(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISpSREngineSiteImpl).AddEvent(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ISpSREngineSiteImpl).Synchronize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as ISpSREngineSiteImpl).GetWordInfo(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISpSREngineSiteImpl).SetWordClientContext(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as ISpSREngineSiteImpl).GetRuleInfo(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISpSREngineSiteImpl).SetRuleClientContext(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISpSREngineSiteImpl).GetStateInfo(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ISpSREngineSiteImpl).GetResource(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISpSREngineSiteImpl).GetTransitionProperty(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISpSREngineSiteImpl).IsAlternate(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISpSREngineSiteImpl).GetMaxAlternates(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISpSREngineSiteImpl).GetContextMaxAlternates(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ISpSREngineSiteImpl).UpdateRecoPos(a0) } },
            ))
        }
    }
}

private fun abiISpSREngineSite2_21(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISpSREngineSite2_22(self: COpaquePointer?, a0: ULong, a1: ULong): Int = method(self, 22).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0.toLong(), a1.toLong())

private fun abiISpSREngineSite2_23(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2))

private fun abiISpSREngineSite2_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ISpSREngineSite2(ptr: COpaquePointer) : ISpSREngineSite(ptr) {
    fun AddEventEx(pEvent: CPointer<*>?, hSAPIRecoContext: CPointer<*>?): Int = checkHresult(abiISpSREngineSite2_21(ptr, pEvent, hSAPIRecoContext))
    fun AddEventEx(pEvent: CValuesRef<*>?, hSAPIRecoContext: CValuesRef<*>?): Int = memScoped { AddEventEx(pEvent?.getPointer(this), hSAPIRecoContext?.getPointer(this)) }
    fun UpdateRecoPosEx(ullCurrentRecoPos: ULong, ullCurrentRecoTime: ULong): Int = checkHresult(abiISpSREngineSite2_22(ptr, ullCurrentRecoPos, ullCurrentRecoTime))
    fun GetRuleTransition(ulGrammarID: UInt, RuleIndex: UInt, pTrans: CPointer<*>?): Int = checkHresult(abiISpSREngineSite2_23(ptr, ulGrammarID, RuleIndex, pTrans))
    fun GetRuleTransition(ulGrammarID: UInt, RuleIndex: UInt, pTrans: CValuesRef<*>?): Int = memScoped { GetRuleTransition(ulGrammarID, RuleIndex, pTrans?.getPointer(this)) }
    fun RecognitionEx(pResultInfo: CPointer<*>?): Int = checkHresult(abiISpSREngineSite2_24(ptr, pResultInfo))
    fun RecognitionEx(pResultInfo: CValuesRef<*>?): Int = memScoped { RecognitionEx(pResultInfo?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7bc6e012u, 0x684au, 0x493eu, 0xbdd42bf5fbf48cfeuL)
    }
}

interface ISpSREngineSite2Impl : ISpSREngineSiteImpl {
    fun AddEventEx(pEvent: COpaquePointer?, hSAPIRecoContext: COpaquePointer?): Int
    fun UpdateRecoPosEx(ullCurrentRecoPos: ULong, ullCurrentRecoTime: ULong): Int
    fun GetRuleTransition(ulGrammarID: UInt, RuleIndex: UInt, pTrans: COpaquePointer?): Int
    fun RecognitionEx(pResultInfo: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7bc6e012u, 0x684au, 0x493eu, 0xbdd42bf5fbf48cfeuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x7bc6e012u, 0x684au, 0x493eu, 0xbdd42bf5fbf48cfeuL), guidOf(0x3b414aecu, 0x720cu, 0x4883u, 0xb9ef178cd394fb3auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISpSREngineSite2Impl).Read(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpSREngineSite2Impl).DataAvailable(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ISpSREngineSite2Impl).SetBufferNotifySize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISpSREngineSite2Impl).ParseFromTransitions(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpSREngineSite2Impl).Recognition(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISpSREngineSite2Impl).AddEvent(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ISpSREngineSite2Impl).Synchronize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as ISpSREngineSite2Impl).GetWordInfo(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISpSREngineSite2Impl).SetWordClientContext(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as ISpSREngineSite2Impl).GetRuleInfo(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISpSREngineSite2Impl).SetRuleClientContext(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISpSREngineSite2Impl).GetStateInfo(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ISpSREngineSite2Impl).GetResource(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISpSREngineSite2Impl).GetTransitionProperty(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISpSREngineSite2Impl).IsAlternate(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISpSREngineSite2Impl).GetMaxAlternates(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISpSREngineSite2Impl).GetContextMaxAlternates(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ISpSREngineSite2Impl).UpdateRecoPos(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISpSREngineSite2Impl).AddEventEx(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong -> implemented(self) { (it as ISpSREngineSite2Impl).UpdateRecoPosEx(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISpSREngineSite2Impl).GetRuleTransition(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpSREngineSite2Impl).RecognitionEx(a0) } },
            ))
        }
    }
}

private fun abiISpSerializeState_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt())

private fun abiISpSerializeState_4(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt())

open class ISpSerializeState(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetSerializedState(ppbData: CPointer<*>?, pulSize: CPointer<*>?, dwReserved: UInt): Int = checkHresult(abiISpSerializeState_3(ptr, ppbData, pulSize, dwReserved))
    fun GetSerializedState(ppbData: CValuesRef<*>?, pulSize: CValuesRef<*>?, dwReserved: UInt): Int = memScoped { GetSerializedState(ppbData?.getPointer(this), pulSize?.getPointer(this), dwReserved) }
    fun SetSerializedState(pbData: CPointer<*>?, ulSize: UInt, dwReserved: UInt): Int = checkHresult(abiISpSerializeState_4(ptr, pbData, ulSize, dwReserved))
    fun SetSerializedState(pbData: CValuesRef<*>?, ulSize: UInt, dwReserved: UInt): Int = memScoped { SetSerializedState(pbData?.getPointer(this), ulSize, dwReserved) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x21b501a0u, 0xec7u, 0x46c9u, 0x92c3a2bc784c54b9uL)
    }
}

interface ISpSerializeStateImpl {
    fun GetSerializedState(ppbData: COpaquePointer?, pulSize: COpaquePointer?, dwReserved: UInt): Int
    fun SetSerializedState(pbData: COpaquePointer?, ulSize: UInt, dwReserved: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x21b501a0u, 0xec7u, 0x46c9u, 0x92c3a2bc784c54b9uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x21b501a0u, 0xec7u, 0x46c9u, 0x92c3a2bc784c54b9uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as ISpSerializeStateImpl).GetSerializedState(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt -> implemented(self) { (it as ISpSerializeStateImpl).SetSerializedState(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiISpShortcut_3(self: COpaquePointer?, a0: CPointer<*>?, a1: UShort, a2: CPointer<*>?, a3: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), a3)

private fun abiISpShortcut_4(self: COpaquePointer?, a0: CPointer<*>?, a1: UShort, a2: CPointer<*>?, a3: Int): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), a3)

private fun abiISpShortcut_5(self: COpaquePointer?, a0: UShort, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiISpShortcut_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpShortcut_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISpShortcut_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiISpShortcut_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiISpShortcut_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class ISpShortcut(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun AddShortcut(pszDisplay: CPointer<*>?, LangID: UShort, pszSpoken: CPointer<*>?, shType: Int): Int = checkHresult(abiISpShortcut_3(ptr, pszDisplay, LangID, pszSpoken, shType))
    fun AddShortcut(pszDisplay: CValuesRef<*>?, LangID: UShort, pszSpoken: CValuesRef<*>?, shType: Int): Int = memScoped { AddShortcut(pszDisplay?.getPointer(this), LangID, pszSpoken?.getPointer(this), shType) }
    fun RemoveShortcut(pszDisplay: CPointer<*>?, LangID: UShort, pszSpoken: CPointer<*>?, shType: Int): Int = checkHresult(abiISpShortcut_4(ptr, pszDisplay, LangID, pszSpoken, shType))
    fun RemoveShortcut(pszDisplay: CValuesRef<*>?, LangID: UShort, pszSpoken: CValuesRef<*>?, shType: Int): Int = memScoped { RemoveShortcut(pszDisplay?.getPointer(this), LangID, pszSpoken?.getPointer(this), shType) }
    fun GetShortcuts(LangID: UShort, pShortcutpairList: CPointer<*>?): Int = checkHresult(abiISpShortcut_5(ptr, LangID, pShortcutpairList))
    fun GetShortcuts(LangID: UShort, pShortcutpairList: CValuesRef<*>?): Int = memScoped { GetShortcuts(LangID, pShortcutpairList?.getPointer(this)) }
    fun GetGeneration(pdwGeneration: CPointer<*>?): Int = checkHresult(abiISpShortcut_6(ptr, pdwGeneration))
    fun GetGeneration(pdwGeneration: CValuesRef<*>?): Int = memScoped { GetGeneration(pdwGeneration?.getPointer(this)) }
    fun GetWordsFromGenerationChange(pdwGeneration: CPointer<*>?, pWordList: CPointer<*>?): Int = checkHresult(abiISpShortcut_7(ptr, pdwGeneration, pWordList))
    fun GetWordsFromGenerationChange(pdwGeneration: CValuesRef<*>?, pWordList: CValuesRef<*>?): Int = memScoped { GetWordsFromGenerationChange(pdwGeneration?.getPointer(this), pWordList?.getPointer(this)) }
    fun GetWords(pdwGeneration: CPointer<*>?, pdwCookie: CPointer<*>?, pWordList: CPointer<*>?): Int = checkHresult(abiISpShortcut_8(ptr, pdwGeneration, pdwCookie, pWordList))
    fun GetWords(pdwGeneration: CValuesRef<*>?, pdwCookie: CValuesRef<*>?, pWordList: CValuesRef<*>?): Int = memScoped { GetWords(pdwGeneration?.getPointer(this), pdwCookie?.getPointer(this), pWordList?.getPointer(this)) }
    fun GetShortcutsForGeneration(pdwGeneration: CPointer<*>?, pdwCookie: CPointer<*>?, pShortcutpairList: CPointer<*>?): Int = checkHresult(abiISpShortcut_9(ptr, pdwGeneration, pdwCookie, pShortcutpairList))
    fun GetShortcutsForGeneration(pdwGeneration: CValuesRef<*>?, pdwCookie: CValuesRef<*>?, pShortcutpairList: CValuesRef<*>?): Int = memScoped { GetShortcutsForGeneration(pdwGeneration?.getPointer(this), pdwCookie?.getPointer(this), pShortcutpairList?.getPointer(this)) }
    fun GetGenerationChange(pdwGeneration: CPointer<*>?, pShortcutpairList: CPointer<*>?): Int = checkHresult(abiISpShortcut_10(ptr, pdwGeneration, pShortcutpairList))
    fun GetGenerationChange(pdwGeneration: CValuesRef<*>?, pShortcutpairList: CValuesRef<*>?): Int = memScoped { GetGenerationChange(pdwGeneration?.getPointer(this), pShortcutpairList?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3df681e2u, 0xea56u, 0x11d9u, 0x8bdef66bad1e3f3auL)
    }
}

interface ISpShortcutImpl {
    fun AddShortcut(pszDisplay: COpaquePointer?, LangID: UShort, pszSpoken: COpaquePointer?, shType: Int): Int
    fun RemoveShortcut(pszDisplay: COpaquePointer?, LangID: UShort, pszSpoken: COpaquePointer?, shType: Int): Int
    fun GetShortcuts(LangID: UShort, pShortcutpairList: COpaquePointer?): Int
    fun GetGeneration(pdwGeneration: COpaquePointer?): Int
    fun GetWordsFromGenerationChange(pdwGeneration: COpaquePointer?, pWordList: COpaquePointer?): Int
    fun GetWords(pdwGeneration: COpaquePointer?, pdwCookie: COpaquePointer?, pWordList: COpaquePointer?): Int
    fun GetShortcutsForGeneration(pdwGeneration: COpaquePointer?, pdwCookie: COpaquePointer?, pShortcutpairList: COpaquePointer?): Int
    fun GetGenerationChange(pdwGeneration: COpaquePointer?, pShortcutpairList: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3df681e2u, 0xea56u, 0x11d9u, 0x8bdef66bad1e3f3auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3df681e2u, 0xea56u, 0x11d9u, 0x8bdef66bad1e3f3auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UShort, a2: COpaquePointer?, a3: Int -> implemented(self) { (it as ISpShortcutImpl).AddShortcut(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UShort, a2: COpaquePointer?, a3: Int -> implemented(self) { (it as ISpShortcutImpl).RemoveShortcut(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: COpaquePointer? -> implemented(self) { (it as ISpShortcutImpl).GetShortcuts(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpShortcutImpl).GetGeneration(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISpShortcutImpl).GetWordsFromGenerationChange(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ISpShortcutImpl).GetWords(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ISpShortcutImpl).GetShortcutsForGeneration(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISpShortcutImpl).GetGenerationChange(a0, a1) } },
            ))
        }
    }
}

private fun abiISpStream_15(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiISpStream_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpStream_17(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?, a4: ULong): Int = method(self, 17).toCPointer<CFunction<(Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2), address(a3), a4.toLong())

private fun abiISpStream_18(self: COpaquePointer?): Int = method(self, 18).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class ISpStream(ptr: COpaquePointer) : ISpStreamFormat(ptr) {
    fun SetBaseStream(pStream: CPointer<*>?, rguidFormat: CPointer<*>?, pWaveFormatEx: CPointer<*>?): Int = checkHresult(abiISpStream_15(ptr, pStream, rguidFormat, pWaveFormatEx))
    fun SetBaseStream(pStream: CValuesRef<*>?, rguidFormat: CValuesRef<*>?, pWaveFormatEx: CValuesRef<*>?): Int = memScoped { SetBaseStream(pStream?.getPointer(this), rguidFormat?.getPointer(this), pWaveFormatEx?.getPointer(this)) }
    fun GetBaseStream(ppStream: CPointer<*>?): Int = checkHresult(abiISpStream_16(ptr, ppStream))
    fun GetBaseStream(ppStream: CValuesRef<*>?): Int = memScoped { GetBaseStream(ppStream?.getPointer(this)) }
    fun BindToFile(pszFileName: CPointer<*>?, eMode: Int, pFormatId: CPointer<*>?, pWaveFormatEx: CPointer<*>?, ullEventInterest: ULong): Int = checkHresult(abiISpStream_17(ptr, pszFileName, eMode, pFormatId, pWaveFormatEx, ullEventInterest))
    fun BindToFile(pszFileName: CValuesRef<*>?, eMode: Int, pFormatId: CValuesRef<*>?, pWaveFormatEx: CValuesRef<*>?, ullEventInterest: ULong): Int = memScoped { BindToFile(pszFileName?.getPointer(this), eMode, pFormatId?.getPointer(this), pWaveFormatEx?.getPointer(this), ullEventInterest) }
    fun Close(): Int = checkHresult(abiISpStream_18(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x12e3cca9u, 0x7518u, 0x44c5u, 0xa5e7ba5a79cb929euL)
    }
}

interface ISpStreamImpl : ISpStreamFormatImpl {
    fun SetBaseStream(pStream: COpaquePointer?, rguidFormat: COpaquePointer?, pWaveFormatEx: COpaquePointer?): Int
    fun GetBaseStream(ppStream: COpaquePointer?): Int
    fun BindToFile(pszFileName: COpaquePointer?, eMode: Int, pFormatId: COpaquePointer?, pWaveFormatEx: COpaquePointer?, ullEventInterest: ULong): Int
    fun Close(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x12e3cca9u, 0x7518u, 0x44c5u, 0xa5e7ba5a79cb929euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x12e3cca9u, 0x7518u, 0x44c5u, 0xa5e7ba5a79cb929euL), guidOf(0xbed530beu, 0x2606u, 0x4f4du, 0xa1c054c5cda5566fuL), guidOf(0xcu, 0x0u, 0x0u, 0xc000000000000046uL), guidOf(0xc733a30u, 0x2a1cu, 0x11ceu, 0xade500aa0044773duL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISpStreamImpl).Read(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISpStreamImpl).Write(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Long, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISpStreamImpl).Seek(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ISpStreamImpl).SetSize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: ULong, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ISpStreamImpl).CopyTo(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ISpStreamImpl).Commit(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ISpStreamImpl).Revert() } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: UInt -> implemented(self) { (it as ISpStreamImpl).LockRegion(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: UInt -> implemented(self) { (it as ISpStreamImpl).UnlockRegion(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as ISpStreamImpl).Stat(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpStreamImpl).Clone(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISpStreamImpl).GetFormat(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ISpStreamImpl).SetBaseStream(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpStreamImpl).GetBaseStream(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: COpaquePointer?, a4: ULong -> implemented(self) { (it as ISpStreamImpl).BindToFile(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ISpStreamImpl).Close() } },
            ))
        }
    }
}

private fun abiISpStreamFormat_14(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class ISpStreamFormat(ptr: COpaquePointer) : windows.win32.system.com.IStream(ptr) {
    fun GetFormat(pguidFormatId: CPointer<*>?, ppCoMemWaveFormatEx: CPointer<*>?): Int = checkHresult(abiISpStreamFormat_14(ptr, pguidFormatId, ppCoMemWaveFormatEx))
    fun GetFormat(pguidFormatId: CValuesRef<*>?, ppCoMemWaveFormatEx: CValuesRef<*>?): Int = memScoped { GetFormat(pguidFormatId?.getPointer(this), ppCoMemWaveFormatEx?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbed530beu, 0x2606u, 0x4f4du, 0xa1c054c5cda5566fuL)
    }
}

interface ISpStreamFormatImpl : windows.win32.system.com.IStreamImpl {
    fun GetFormat(pguidFormatId: COpaquePointer?, ppCoMemWaveFormatEx: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbed530beu, 0x2606u, 0x4f4du, 0xa1c054c5cda5566fuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xbed530beu, 0x2606u, 0x4f4du, 0xa1c054c5cda5566fuL), guidOf(0xcu, 0x0u, 0x0u, 0xc000000000000046uL), guidOf(0xc733a30u, 0x2a1cu, 0x11ceu, 0xade500aa0044773duL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISpStreamFormatImpl).Read(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISpStreamFormatImpl).Write(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Long, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISpStreamFormatImpl).Seek(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ISpStreamFormatImpl).SetSize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: ULong, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ISpStreamFormatImpl).CopyTo(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ISpStreamFormatImpl).Commit(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ISpStreamFormatImpl).Revert() } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: UInt -> implemented(self) { (it as ISpStreamFormatImpl).LockRegion(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: UInt -> implemented(self) { (it as ISpStreamFormatImpl).UnlockRegion(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as ISpStreamFormatImpl).Stat(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpStreamFormatImpl).Clone(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISpStreamFormatImpl).GetFormat(a0, a1) } },
            ))
        }
    }
}

private fun abiISpStreamFormatConverter_15(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: Int): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1, a2)

private fun abiISpStreamFormatConverter_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpStreamFormatConverter_17(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISpStreamFormatConverter_18(self: COpaquePointer?): Int = method(self, 18).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiISpStreamFormatConverter_19(self: COpaquePointer?, a0: ULong, a1: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0.toLong(), address(a1))

private fun abiISpStreamFormatConverter_20(self: COpaquePointer?, a0: ULong, a1: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0.toLong(), address(a1))

open class ISpStreamFormatConverter(ptr: COpaquePointer) : ISpStreamFormat(ptr) {
    fun SetBaseStream(pStream: CPointer<*>?, fSetFormatToBaseStreamFormat: Int, fWriteToBaseStream: Int): Int = checkHresult(abiISpStreamFormatConverter_15(ptr, pStream, fSetFormatToBaseStreamFormat, fWriteToBaseStream))
    fun SetBaseStream(pStream: CValuesRef<*>?, fSetFormatToBaseStreamFormat: Int, fWriteToBaseStream: Int): Int = memScoped { SetBaseStream(pStream?.getPointer(this), fSetFormatToBaseStreamFormat, fWriteToBaseStream) }
    fun GetBaseStream(ppStream: CPointer<*>?): Int = checkHresult(abiISpStreamFormatConverter_16(ptr, ppStream))
    fun GetBaseStream(ppStream: CValuesRef<*>?): Int = memScoped { GetBaseStream(ppStream?.getPointer(this)) }
    fun SetFormat(rguidFormatIdOfConvertedStream: CPointer<*>?, pWaveFormatExOfConvertedStream: CPointer<*>?): Int = checkHresult(abiISpStreamFormatConverter_17(ptr, rguidFormatIdOfConvertedStream, pWaveFormatExOfConvertedStream))
    fun SetFormat(rguidFormatIdOfConvertedStream: CValuesRef<*>?, pWaveFormatExOfConvertedStream: CValuesRef<*>?): Int = memScoped { SetFormat(rguidFormatIdOfConvertedStream?.getPointer(this), pWaveFormatExOfConvertedStream?.getPointer(this)) }
    fun ResetSeekPosition(): Int = checkHresult(abiISpStreamFormatConverter_18(ptr))
    fun ScaleConvertedToBaseOffset(ullOffsetConvertedStream: ULong, pullOffsetBaseStream: CPointer<*>?): Int = checkHresult(abiISpStreamFormatConverter_19(ptr, ullOffsetConvertedStream, pullOffsetBaseStream))
    fun ScaleConvertedToBaseOffset(ullOffsetConvertedStream: ULong, pullOffsetBaseStream: CValuesRef<*>?): Int = memScoped { ScaleConvertedToBaseOffset(ullOffsetConvertedStream, pullOffsetBaseStream?.getPointer(this)) }
    fun ScaleBaseToConvertedOffset(ullOffsetBaseStream: ULong, pullOffsetConvertedStream: CPointer<*>?): Int = checkHresult(abiISpStreamFormatConverter_20(ptr, ullOffsetBaseStream, pullOffsetConvertedStream))
    fun ScaleBaseToConvertedOffset(ullOffsetBaseStream: ULong, pullOffsetConvertedStream: CValuesRef<*>?): Int = memScoped { ScaleBaseToConvertedOffset(ullOffsetBaseStream, pullOffsetConvertedStream?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x678a932cu, 0xea71u, 0x4446u, 0x9b4178fda6280a29uL)
    }
}

interface ISpStreamFormatConverterImpl : ISpStreamFormatImpl {
    fun SetBaseStream(pStream: COpaquePointer?, fSetFormatToBaseStreamFormat: Int, fWriteToBaseStream: Int): Int
    fun GetBaseStream(ppStream: COpaquePointer?): Int
    fun SetFormat(rguidFormatIdOfConvertedStream: COpaquePointer?, pWaveFormatExOfConvertedStream: COpaquePointer?): Int
    fun ResetSeekPosition(): Int
    fun ScaleConvertedToBaseOffset(ullOffsetConvertedStream: ULong, pullOffsetBaseStream: COpaquePointer?): Int
    fun ScaleBaseToConvertedOffset(ullOffsetBaseStream: ULong, pullOffsetConvertedStream: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x678a932cu, 0xea71u, 0x4446u, 0x9b4178fda6280a29uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x678a932cu, 0xea71u, 0x4446u, 0x9b4178fda6280a29uL), guidOf(0xbed530beu, 0x2606u, 0x4f4du, 0xa1c054c5cda5566fuL), guidOf(0xcu, 0x0u, 0x0u, 0xc000000000000046uL), guidOf(0xc733a30u, 0x2a1cu, 0x11ceu, 0xade500aa0044773duL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISpStreamFormatConverterImpl).Read(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISpStreamFormatConverterImpl).Write(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Long, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISpStreamFormatConverterImpl).Seek(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ISpStreamFormatConverterImpl).SetSize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: ULong, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ISpStreamFormatConverterImpl).CopyTo(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ISpStreamFormatConverterImpl).Commit(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ISpStreamFormatConverterImpl).Revert() } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: UInt -> implemented(self) { (it as ISpStreamFormatConverterImpl).LockRegion(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: UInt -> implemented(self) { (it as ISpStreamFormatConverterImpl).UnlockRegion(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as ISpStreamFormatConverterImpl).Stat(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpStreamFormatConverterImpl).Clone(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISpStreamFormatConverterImpl).GetFormat(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: Int -> implemented(self) { (it as ISpStreamFormatConverterImpl).SetBaseStream(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpStreamFormatConverterImpl).GetBaseStream(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISpStreamFormatConverterImpl).SetFormat(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ISpStreamFormatConverterImpl).ResetSeekPosition() } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ISpStreamFormatConverterImpl).ScaleConvertedToBaseOffset(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as ISpStreamFormatConverterImpl).ScaleBaseToConvertedOffset(a0, a1) } },
            ))
        }
    }
}

private fun abiISpTTSEngine_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), address(a3), address(a4))

private fun abiISpTTSEngine_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

open class ISpTTSEngine(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Speak(dwSpeakFlags: UInt, rguidFormatId: CPointer<*>?, pWaveFormatEx: CPointer<*>?, pTextFragList: CPointer<*>?, pOutputSite: CPointer<*>?): Int = checkHresult(abiISpTTSEngine_3(ptr, dwSpeakFlags, rguidFormatId, pWaveFormatEx, pTextFragList, pOutputSite))
    fun Speak(dwSpeakFlags: UInt, rguidFormatId: CValuesRef<*>?, pWaveFormatEx: CValuesRef<*>?, pTextFragList: CValuesRef<*>?, pOutputSite: CValuesRef<*>?): Int = memScoped { Speak(dwSpeakFlags, rguidFormatId?.getPointer(this), pWaveFormatEx?.getPointer(this), pTextFragList?.getPointer(this), pOutputSite?.getPointer(this)) }
    fun GetOutputFormat(pTargetFmtId: CPointer<*>?, pTargetWaveFormatEx: CPointer<*>?, pOutputFormatId: CPointer<*>?, ppCoMemOutputWaveFormatEx: CPointer<*>?): Int = checkHresult(abiISpTTSEngine_4(ptr, pTargetFmtId, pTargetWaveFormatEx, pOutputFormatId, ppCoMemOutputWaveFormatEx))
    fun GetOutputFormat(pTargetFmtId: CValuesRef<*>?, pTargetWaveFormatEx: CValuesRef<*>?, pOutputFormatId: CValuesRef<*>?, ppCoMemOutputWaveFormatEx: CValuesRef<*>?): Int = memScoped { GetOutputFormat(pTargetFmtId?.getPointer(this), pTargetWaveFormatEx?.getPointer(this), pOutputFormatId?.getPointer(this), ppCoMemOutputWaveFormatEx?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa74d7c8eu, 0x4cc5u, 0x4f2fu, 0xa6eb804dee18500euL)
    }
}

interface ISpTTSEngineImpl {
    fun Speak(dwSpeakFlags: UInt, rguidFormatId: COpaquePointer?, pWaveFormatEx: COpaquePointer?, pTextFragList: COpaquePointer?, pOutputSite: COpaquePointer?): Int
    fun GetOutputFormat(pTargetFmtId: COpaquePointer?, pTargetWaveFormatEx: COpaquePointer?, pOutputFormatId: COpaquePointer?, ppCoMemOutputWaveFormatEx: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa74d7c8eu, 0x4cc5u, 0x4f2fu, 0xa6eb804dee18500euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa74d7c8eu, 0x4cc5u, 0x4f2fu, 0xa6eb804dee18500euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ISpTTSEngineImpl).Speak(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ISpTTSEngineImpl).GetOutputFormat(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiISpTTSEngineSite_5(self: COpaquePointer?): UInt = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self)).toUInt()

private fun abiISpTTSEngineSite_6(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiISpTTSEngineSite_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpTTSEngineSite_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpTTSEngineSite_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISpTTSEngineSite_10(self: COpaquePointer?, a0: Int): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class ISpTTSEngineSite(ptr: COpaquePointer) : ISpEventSink(ptr) {
    fun GetActions(): UInt = abiISpTTSEngineSite_5(ptr)
    fun Write(pBuff: CPointer<*>?, cb: UInt, pcbWritten: CPointer<*>?): Int = checkHresult(abiISpTTSEngineSite_6(ptr, pBuff, cb, pcbWritten))
    fun Write(pBuff: CValuesRef<*>?, cb: UInt, pcbWritten: CValuesRef<*>?): Int = memScoped { Write(pBuff?.getPointer(this), cb, pcbWritten?.getPointer(this)) }
    fun GetRate(pRateAdjust: CPointer<*>?): Int = checkHresult(abiISpTTSEngineSite_7(ptr, pRateAdjust))
    fun GetRate(pRateAdjust: CValuesRef<*>?): Int = memScoped { GetRate(pRateAdjust?.getPointer(this)) }
    fun GetVolume(pusVolume: CPointer<*>?): Int = checkHresult(abiISpTTSEngineSite_8(ptr, pusVolume))
    fun GetVolume(pusVolume: CValuesRef<*>?): Int = memScoped { GetVolume(pusVolume?.getPointer(this)) }
    fun GetSkipInfo(peType: CPointer<*>?, plNumItems: CPointer<*>?): Int = checkHresult(abiISpTTSEngineSite_9(ptr, peType, plNumItems))
    fun GetSkipInfo(peType: CValuesRef<*>?, plNumItems: CValuesRef<*>?): Int = memScoped { GetSkipInfo(peType?.getPointer(this), plNumItems?.getPointer(this)) }
    fun CompleteSkip(ulNumSkipped: Int): Int = checkHresult(abiISpTTSEngineSite_10(ptr, ulNumSkipped))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9880499bu, 0xcce9u, 0x11d2u, 0xb50300c04f797396uL)
    }
}

interface ISpTTSEngineSiteImpl : ISpEventSinkImpl {
    fun Write(pBuff: COpaquePointer?, cb: UInt, pcbWritten: COpaquePointer?): Int
    fun GetRate(pRateAdjust: COpaquePointer?): Int
    fun GetVolume(pusVolume: COpaquePointer?): Int
    fun GetSkipInfo(peType: COpaquePointer?, plNumItems: COpaquePointer?): Int
    fun CompleteSkip(ulNumSkipped: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9880499bu, 0xcce9u, 0x11d2u, 0xb50300c04f797396uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x9880499bu, 0xcce9u, 0x11d2u, 0xb50300c04f797396uL), guidOf(0xbe7a9cc9u, 0x5f9eu, 0x11d2u, 0x960f00c04f8ee628uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as ISpTTSEngineSiteImpl).AddEvents(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpTTSEngineSiteImpl).GetEventInterest(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISpTTSEngineSiteImpl).Write(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpTTSEngineSiteImpl).GetRate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpTTSEngineSiteImpl).GetVolume(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISpTTSEngineSiteImpl).GetSkipInfo(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ISpTTSEngineSiteImpl).CompleteSkip(a0) } },
            ))
        }
    }
}

private fun abiISpTask_0(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 0).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class ISpTask(ptr: COpaquePointer) : ComObject(ptr) {
    fun Execute(pvTaskData: CPointer<*>?, pfContinueProcessing: CPointer<*>?): Int = checkHresult(abiISpTask_0(ptr, pvTaskData, pfContinueProcessing))
    fun Execute(pvTaskData: CValuesRef<*>?, pfContinueProcessing: CValuesRef<*>?): Int = memScoped { Execute(pvTaskData?.getPointer(this), pfContinueProcessing?.getPointer(this)) }
}

private fun abiISpTaskManager_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpTaskManager_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpTaskManager_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4))

private fun abiISpTaskManager_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiISpTaskManager_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int, a3: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2, address(a3))

private fun abiISpTaskManager_8(self: COpaquePointer?, a0: UInt, a1: UInt): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1.toInt())

private fun abiISpTaskManager_9(self: COpaquePointer?, a0: UInt, a1: UInt): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1.toInt())

open class ISpTaskManager(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetThreadPoolInfo(pPoolInfo: CPointer<*>?): Int = checkHresult(abiISpTaskManager_3(ptr, pPoolInfo))
    fun SetThreadPoolInfo(pPoolInfo: CValuesRef<*>?): Int = memScoped { SetThreadPoolInfo(pPoolInfo?.getPointer(this)) }
    fun GetThreadPoolInfo(pPoolInfo: CPointer<*>?): Int = checkHresult(abiISpTaskManager_4(ptr, pPoolInfo))
    fun GetThreadPoolInfo(pPoolInfo: CValuesRef<*>?): Int = memScoped { GetThreadPoolInfo(pPoolInfo?.getPointer(this)) }
    fun QueueTask(pTask: CPointer<*>?, pvTaskData: CPointer<*>?, hCompEvent: CPointer<*>?, pdwGroupId: CPointer<*>?, pTaskID: CPointer<*>?): Int = checkHresult(abiISpTaskManager_5(ptr, pTask, pvTaskData, hCompEvent, pdwGroupId, pTaskID))
    fun QueueTask(pTask: CValuesRef<*>?, pvTaskData: CValuesRef<*>?, hCompEvent: CValuesRef<*>?, pdwGroupId: CValuesRef<*>?, pTaskID: CValuesRef<*>?): Int = memScoped { QueueTask(pTask?.getPointer(this), pvTaskData?.getPointer(this), hCompEvent?.getPointer(this), pdwGroupId?.getPointer(this), pTaskID?.getPointer(this)) }
    fun CreateReoccurringTask(pTask: CPointer<*>?, pvTaskData: CPointer<*>?, hCompEvent: CPointer<*>?, ppTaskCtrl: CPointer<*>?): Int = checkHresult(abiISpTaskManager_6(ptr, pTask, pvTaskData, hCompEvent, ppTaskCtrl))
    fun CreateReoccurringTask(pTask: CValuesRef<*>?, pvTaskData: CValuesRef<*>?, hCompEvent: CValuesRef<*>?, ppTaskCtrl: CValuesRef<*>?): Int = memScoped { CreateReoccurringTask(pTask?.getPointer(this), pvTaskData?.getPointer(this), hCompEvent?.getPointer(this), ppTaskCtrl?.getPointer(this)) }
    fun CreateThreadControl(pTask: CPointer<*>?, pvTaskData: CPointer<*>?, nPriority: Int, ppTaskCtrl: CPointer<*>?): Int = checkHresult(abiISpTaskManager_7(ptr, pTask, pvTaskData, nPriority, ppTaskCtrl))
    fun CreateThreadControl(pTask: CValuesRef<*>?, pvTaskData: CValuesRef<*>?, nPriority: Int, ppTaskCtrl: CValuesRef<*>?): Int = memScoped { CreateThreadControl(pTask?.getPointer(this), pvTaskData?.getPointer(this), nPriority, ppTaskCtrl?.getPointer(this)) }
    fun TerminateTask(dwTaskId: UInt, ulWaitPeriod: UInt): Int = checkHresult(abiISpTaskManager_8(ptr, dwTaskId, ulWaitPeriod))
    fun TerminateTaskGroup(dwGroupId: UInt, ulWaitPeriod: UInt): Int = checkHresult(abiISpTaskManager_9(ptr, dwGroupId, ulWaitPeriod))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2baeef81u, 0x2ca3u, 0x4331u, 0x98f326ec5abefb03uL)
    }
}

interface ISpTaskManagerImpl {
    fun SetThreadPoolInfo(pPoolInfo: COpaquePointer?): Int
    fun GetThreadPoolInfo(pPoolInfo: COpaquePointer?): Int
    fun QueueTask(pTask: COpaquePointer?, pvTaskData: COpaquePointer?, hCompEvent: COpaquePointer?, pdwGroupId: COpaquePointer?, pTaskID: COpaquePointer?): Int
    fun CreateReoccurringTask(pTask: COpaquePointer?, pvTaskData: COpaquePointer?, hCompEvent: COpaquePointer?, ppTaskCtrl: COpaquePointer?): Int
    fun CreateThreadControl(pTask: COpaquePointer?, pvTaskData: COpaquePointer?, nPriority: Int, ppTaskCtrl: COpaquePointer?): Int
    fun TerminateTask(dwTaskId: UInt, ulWaitPeriod: UInt): Int
    fun TerminateTaskGroup(dwGroupId: UInt, ulWaitPeriod: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2baeef81u, 0x2ca3u, 0x4331u, 0x98f326ec5abefb03uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2baeef81u, 0x2ca3u, 0x4331u, 0x98f326ec5abefb03uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpTaskManagerImpl).SetThreadPoolInfo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpTaskManagerImpl).GetThreadPoolInfo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ISpTaskManagerImpl).QueueTask(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ISpTaskManagerImpl).CreateReoccurringTask(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as ISpTaskManagerImpl).CreateThreadControl(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt -> implemented(self) { (it as ISpTaskManagerImpl).TerminateTask(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt -> implemented(self) { (it as ISpTaskManagerImpl).TerminateTaskGroup(a0, a1) } },
            ))
        }
    }
}

private fun abiISpThreadControl_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiISpThreadControl_5(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: UInt): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(self), a0, address(a1), a2.toInt())

private fun abiISpThreadControl_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiISpThreadControl_7(self: COpaquePointer?): COpaquePointer? = method(self, 7).toCPointer<CFunction<(Long) -> Long>>()!!(address(self)).toCPointer<COpaque>()

private fun abiISpThreadControl_8(self: COpaquePointer?): UInt = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self)).toUInt()

private fun abiISpThreadControl_9(self: COpaquePointer?): COpaquePointer? = method(self, 9).toCPointer<CFunction<(Long) -> Long>>()!!(address(self)).toCPointer<COpaque>()

private fun abiISpThreadControl_10(self: COpaquePointer?): COpaquePointer? = method(self, 10).toCPointer<CFunction<(Long) -> Long>>()!!(address(self)).toCPointer<COpaque>()

private fun abiISpThreadControl_11(self: COpaquePointer?): COpaquePointer? = method(self, 11).toCPointer<CFunction<(Long) -> Long>>()!!(address(self)).toCPointer<COpaque>()

private fun abiISpThreadControl_12(self: COpaquePointer?): COpaquePointer? = method(self, 12).toCPointer<CFunction<(Long) -> Long>>()!!(address(self)).toCPointer<COpaque>()

open class ISpThreadControl(ptr: COpaquePointer) : ISpNotifySink(ptr) {
    fun StartThread(dwFlags: UInt, phwnd: CPointer<*>?): Int = checkHresult(abiISpThreadControl_4(ptr, dwFlags, phwnd))
    fun StartThread(dwFlags: UInt, phwnd: CValuesRef<*>?): Int = memScoped { StartThread(dwFlags, phwnd?.getPointer(this)) }
    fun WaitForThreadDone(fForceStop: Int, phrThreadResult: CPointer<*>?, msTimeOut: UInt): Int = checkHresult(abiISpThreadControl_5(ptr, fForceStop, phrThreadResult, msTimeOut))
    fun WaitForThreadDone(fForceStop: Int, phrThreadResult: CValuesRef<*>?, msTimeOut: UInt): Int = memScoped { WaitForThreadDone(fForceStop, phrThreadResult?.getPointer(this), msTimeOut) }
    fun TerminateThread(): Int = checkHresult(abiISpThreadControl_6(ptr))
    fun ThreadHandle(): COpaquePointer? = abiISpThreadControl_7(ptr)
    fun ThreadId(): UInt = abiISpThreadControl_8(ptr)
    fun NotifyEvent(): COpaquePointer? = abiISpThreadControl_9(ptr)
    fun WindowHandle(): COpaquePointer? = abiISpThreadControl_10(ptr)
    fun ThreadCompleteEvent(): COpaquePointer? = abiISpThreadControl_11(ptr)
    fun ExitThreadEvent(): COpaquePointer? = abiISpThreadControl_12(ptr)

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa6be4d73u, 0x4403u, 0x4358u, 0xb22d0346e23b1764uL)
    }
}

interface ISpThreadControlImpl : ISpNotifySinkImpl {
    fun StartThread(dwFlags: UInt, phwnd: COpaquePointer?): Int
    fun WaitForThreadDone(fForceStop: Int, phrThreadResult: COpaquePointer?, msTimeOut: UInt): Int
    fun TerminateThread(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa6be4d73u, 0x4403u, 0x4358u, 0xb22d0346e23b1764uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa6be4d73u, 0x4403u, 0x4358u, 0xb22d0346e23b1764uL), guidOf(0x259684dcu, 0x37c3u, 0x11d2u, 0x960300c04f8ee628uL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ISpThreadControlImpl).Notify() } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ISpThreadControlImpl).StartThread(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as ISpThreadControlImpl).WaitForThreadDone(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ISpThreadControlImpl).TerminateThread() } },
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

private fun abiISpThreadTask_0(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 0).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISpThreadTask_1(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 1).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4))

private fun abiISpThreadTask_2(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: ULong, a4: Long): Long = method(self, 2).toCPointer<CFunction<(Long, Long, Long, Int, Long, Long) -> Long>>()!!(address(self), address(a0), address(a1), a2.toInt(), a3.toLong(), a4)

open class ISpThreadTask(ptr: COpaquePointer) : ComObject(ptr) {
    fun InitThread(pvTaskData: CPointer<*>?, hwnd: CPointer<*>?): Int = checkHresult(abiISpThreadTask_0(ptr, pvTaskData, hwnd))
    fun InitThread(pvTaskData: CValuesRef<*>?, hwnd: CValuesRef<*>?): Int = memScoped { InitThread(pvTaskData?.getPointer(this), hwnd?.getPointer(this)) }
    fun ThreadProc(pvTaskData: CPointer<*>?, hExitThreadEvent: CPointer<*>?, hNotifyEvent: CPointer<*>?, hwndWorker: CPointer<*>?, pfContinueProcessing: CPointer<*>?): Int = checkHresult(abiISpThreadTask_1(ptr, pvTaskData, hExitThreadEvent, hNotifyEvent, hwndWorker, pfContinueProcessing))
    fun ThreadProc(pvTaskData: CValuesRef<*>?, hExitThreadEvent: CValuesRef<*>?, hNotifyEvent: CValuesRef<*>?, hwndWorker: CValuesRef<*>?, pfContinueProcessing: CValuesRef<*>?): Int = memScoped { ThreadProc(pvTaskData?.getPointer(this), hExitThreadEvent?.getPointer(this), hNotifyEvent?.getPointer(this), hwndWorker?.getPointer(this), pfContinueProcessing?.getPointer(this)) }
    fun WindowMessage(pvTaskData: CPointer<*>?, hWnd: CPointer<*>?, Msg: UInt, wParam: ULong, lParam: Long): Long = abiISpThreadTask_2(ptr, pvTaskData, hWnd, Msg, wParam, lParam)
    fun WindowMessage(pvTaskData: CValuesRef<*>?, hWnd: CValuesRef<*>?, Msg: UInt, wParam: ULong, lParam: Long): Long = memScoped { WindowMessage(pvTaskData?.getPointer(this), hWnd?.getPointer(this), Msg, wParam, lParam) }
}

private fun abiISpTokenUI_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3), address(a4))

private fun abiISpTokenUI_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: UInt, a5: CPointer<*>?, a6: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), a4.toInt(), address(a5), address(a6))

open class ISpTokenUI(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun IsUISupported(pszTypeOfUI: CPointer<*>?, pvExtraData: CPointer<*>?, cbExtraData: UInt, punkObject: CPointer<*>?, pfSupported: CPointer<*>?): Int = checkHresult(abiISpTokenUI_3(ptr, pszTypeOfUI, pvExtraData, cbExtraData, punkObject, pfSupported))
    fun IsUISupported(pszTypeOfUI: CValuesRef<*>?, pvExtraData: CValuesRef<*>?, cbExtraData: UInt, punkObject: CValuesRef<*>?, pfSupported: CValuesRef<*>?): Int = memScoped { IsUISupported(pszTypeOfUI?.getPointer(this), pvExtraData?.getPointer(this), cbExtraData, punkObject?.getPointer(this), pfSupported?.getPointer(this)) }
    fun DisplayUI(hwndParent: CPointer<*>?, pszTitle: CPointer<*>?, pszTypeOfUI: CPointer<*>?, pvExtraData: CPointer<*>?, cbExtraData: UInt, pToken: CPointer<*>?, punkObject: CPointer<*>?): Int = checkHresult(abiISpTokenUI_4(ptr, hwndParent, pszTitle, pszTypeOfUI, pvExtraData, cbExtraData, pToken, punkObject))
    fun DisplayUI(hwndParent: CValuesRef<*>?, pszTitle: CValuesRef<*>?, pszTypeOfUI: CValuesRef<*>?, pvExtraData: CValuesRef<*>?, cbExtraData: UInt, pToken: CValuesRef<*>?, punkObject: CValuesRef<*>?): Int = memScoped { DisplayUI(hwndParent?.getPointer(this), pszTitle?.getPointer(this), pszTypeOfUI?.getPointer(this), pvExtraData?.getPointer(this), cbExtraData, pToken?.getPointer(this), punkObject?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf8e690f0u, 0x39cbu, 0x4843u, 0xb8d7c84696e1119duL)
    }
}

interface ISpTokenUIImpl {
    fun IsUISupported(pszTypeOfUI: COpaquePointer?, pvExtraData: COpaquePointer?, cbExtraData: UInt, punkObject: COpaquePointer?, pfSupported: COpaquePointer?): Int
    fun DisplayUI(hwndParent: COpaquePointer?, pszTitle: COpaquePointer?, pszTypeOfUI: COpaquePointer?, pvExtraData: COpaquePointer?, cbExtraData: UInt, pToken: COpaquePointer?, punkObject: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf8e690f0u, 0x39cbu, 0x4843u, 0xb8d7c84696e1119duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf8e690f0u, 0x39cbu, 0x4843u, 0xb8d7c84696e1119duL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ISpTokenUIImpl).IsUISupported(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: UInt, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as ISpTokenUIImpl).DisplayUI(a0, a1, a2, a3, a4, a5, a6) } },
            ))
        }
    }
}

private fun abiISpTranscript_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpTranscript_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ISpTranscript(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetTranscript(ppszTranscript: CPointer<*>?): Int = checkHresult(abiISpTranscript_3(ptr, ppszTranscript))
    fun GetTranscript(ppszTranscript: CValuesRef<*>?): Int = memScoped { GetTranscript(ppszTranscript?.getPointer(this)) }
    fun AppendTranscript(pszTranscript: CPointer<*>?): Int = checkHresult(abiISpTranscript_4(ptr, pszTranscript))
    fun AppendTranscript(pszTranscript: CValuesRef<*>?): Int = memScoped { AppendTranscript(pszTranscript?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x10f63bceu, 0x201au, 0x11d3u, 0xac7000c04f8ee6c0uL)
    }
}

interface ISpTranscriptImpl {
    fun GetTranscript(ppszTranscript: COpaquePointer?): Int
    fun AppendTranscript(pszTranscript: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x10f63bceu, 0x201au, 0x11d3u, 0xac7000c04f8ee6c0uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x10f63bceu, 0x201au, 0x11d3u, 0xac7000c04f8ee6c0uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpTranscriptImpl).GetTranscript(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpTranscriptImpl).AppendTranscript(a0) } },
            ))
        }
    }
}

private fun abiISpVoice_13(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiISpVoice_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpVoice_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpVoice_16(self: COpaquePointer?): Int = method(self, 16).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiISpVoice_17(self: COpaquePointer?): Int = method(self, 17).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiISpVoice_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpVoice_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpVoice_20(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiISpVoice_21(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiISpVoice_22(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISpVoice_23(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiISpVoice_24(self: COpaquePointer?, a0: Int): Int = method(self, 24).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiISpVoice_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpVoice_26(self: COpaquePointer?, a0: Int): Int = method(self, 26).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiISpVoice_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpVoice_28(self: COpaquePointer?, a0: Int): Int = method(self, 28).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiISpVoice_29(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpVoice_30(self: COpaquePointer?, a0: UShort): Int = method(self, 30).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiISpVoice_31(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpVoice_32(self: COpaquePointer?, a0: UInt): Int = method(self, 32).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiISpVoice_33(self: COpaquePointer?, a0: UInt): Int = method(self, 33).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiISpVoice_34(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 34).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpVoice_35(self: COpaquePointer?): COpaquePointer? = method(self, 35).toCPointer<CFunction<(Long) -> Long>>()!!(address(self)).toCPointer<COpaque>()

private fun abiISpVoice_36(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?): Int = method(self, 36).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3))

private fun abiISpVoice_37(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: UInt): Int = method(self, 37).toCPointer<CFunction<(Long, Long, Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), a4.toInt())

open class ISpVoice(ptr: COpaquePointer) : ISpEventSource(ptr) {
    fun SetOutput(pUnkOutput: CPointer<*>?, fAllowFormatChanges: Int): Int = checkHresult(abiISpVoice_13(ptr, pUnkOutput, fAllowFormatChanges))
    fun SetOutput(pUnkOutput: CValuesRef<*>?, fAllowFormatChanges: Int): Int = memScoped { SetOutput(pUnkOutput?.getPointer(this), fAllowFormatChanges) }
    fun GetOutputObjectToken(ppObjectToken: CPointer<*>?): Int = checkHresult(abiISpVoice_14(ptr, ppObjectToken))
    fun GetOutputObjectToken(ppObjectToken: CValuesRef<*>?): Int = memScoped { GetOutputObjectToken(ppObjectToken?.getPointer(this)) }
    fun GetOutputStream(ppStream: CPointer<*>?): Int = checkHresult(abiISpVoice_15(ptr, ppStream))
    fun GetOutputStream(ppStream: CValuesRef<*>?): Int = memScoped { GetOutputStream(ppStream?.getPointer(this)) }
    fun Pause(): Int = checkHresult(abiISpVoice_16(ptr))
    fun Resume(): Int = checkHresult(abiISpVoice_17(ptr))
    fun SetVoice(pToken: CPointer<*>?): Int = checkHresult(abiISpVoice_18(ptr, pToken))
    fun SetVoice(pToken: CValuesRef<*>?): Int = memScoped { SetVoice(pToken?.getPointer(this)) }
    fun GetVoice(ppToken: CPointer<*>?): Int = checkHresult(abiISpVoice_19(ptr, ppToken))
    fun GetVoice(ppToken: CValuesRef<*>?): Int = memScoped { GetVoice(ppToken?.getPointer(this)) }
    fun Speak(pwcs: CPointer<*>?, dwFlags: UInt, pulStreamNumber: CPointer<*>?): Int = checkHresult(abiISpVoice_20(ptr, pwcs, dwFlags, pulStreamNumber))
    fun Speak(pwcs: CValuesRef<*>?, dwFlags: UInt, pulStreamNumber: CValuesRef<*>?): Int = memScoped { Speak(pwcs?.getPointer(this), dwFlags, pulStreamNumber?.getPointer(this)) }
    fun SpeakStream(pStream: CPointer<*>?, dwFlags: UInt, pulStreamNumber: CPointer<*>?): Int = checkHresult(abiISpVoice_21(ptr, pStream, dwFlags, pulStreamNumber))
    fun SpeakStream(pStream: CValuesRef<*>?, dwFlags: UInt, pulStreamNumber: CValuesRef<*>?): Int = memScoped { SpeakStream(pStream?.getPointer(this), dwFlags, pulStreamNumber?.getPointer(this)) }
    fun GetStatus(pStatus: CPointer<*>?, ppszLastBookmark: CPointer<*>?): Int = checkHresult(abiISpVoice_22(ptr, pStatus, ppszLastBookmark))
    fun GetStatus(pStatus: CValuesRef<*>?, ppszLastBookmark: CValuesRef<*>?): Int = memScoped { GetStatus(pStatus?.getPointer(this), ppszLastBookmark?.getPointer(this)) }
    fun Skip(pItemType: CPointer<*>?, lNumItems: Int, pulNumSkipped: CPointer<*>?): Int = checkHresult(abiISpVoice_23(ptr, pItemType, lNumItems, pulNumSkipped))
    fun Skip(pItemType: CValuesRef<*>?, lNumItems: Int, pulNumSkipped: CValuesRef<*>?): Int = memScoped { Skip(pItemType?.getPointer(this), lNumItems, pulNumSkipped?.getPointer(this)) }
    fun SetPriority(ePriority: Int): Int = checkHresult(abiISpVoice_24(ptr, ePriority))
    fun GetPriority(pePriority: CPointer<*>?): Int = checkHresult(abiISpVoice_25(ptr, pePriority))
    fun GetPriority(pePriority: CValuesRef<*>?): Int = memScoped { GetPriority(pePriority?.getPointer(this)) }
    fun SetAlertBoundary(eBoundary: Int): Int = checkHresult(abiISpVoice_26(ptr, eBoundary))
    fun GetAlertBoundary(peBoundary: CPointer<*>?): Int = checkHresult(abiISpVoice_27(ptr, peBoundary))
    fun GetAlertBoundary(peBoundary: CValuesRef<*>?): Int = memScoped { GetAlertBoundary(peBoundary?.getPointer(this)) }
    fun SetRate(RateAdjust: Int): Int = checkHresult(abiISpVoice_28(ptr, RateAdjust))
    fun GetRate(pRateAdjust: CPointer<*>?): Int = checkHresult(abiISpVoice_29(ptr, pRateAdjust))
    fun GetRate(pRateAdjust: CValuesRef<*>?): Int = memScoped { GetRate(pRateAdjust?.getPointer(this)) }
    fun SetVolume(usVolume: UShort): Int = checkHresult(abiISpVoice_30(ptr, usVolume))
    fun GetVolume(pusVolume: CPointer<*>?): Int = checkHresult(abiISpVoice_31(ptr, pusVolume))
    fun GetVolume(pusVolume: CValuesRef<*>?): Int = memScoped { GetVolume(pusVolume?.getPointer(this)) }
    fun WaitUntilDone(msTimeout: UInt): Int = checkHresult(abiISpVoice_32(ptr, msTimeout))
    fun SetSyncSpeakTimeout(msTimeout: UInt): Int = checkHresult(abiISpVoice_33(ptr, msTimeout))
    fun GetSyncSpeakTimeout(pmsTimeout: CPointer<*>?): Int = checkHresult(abiISpVoice_34(ptr, pmsTimeout))
    fun GetSyncSpeakTimeout(pmsTimeout: CValuesRef<*>?): Int = memScoped { GetSyncSpeakTimeout(pmsTimeout?.getPointer(this)) }
    fun SpeakCompleteEvent(): COpaquePointer? = abiISpVoice_35(ptr)
    fun IsUISupported(pszTypeOfUI: CPointer<*>?, pvExtraData: CPointer<*>?, cbExtraData: UInt, pfSupported: CPointer<*>?): Int = checkHresult(abiISpVoice_36(ptr, pszTypeOfUI, pvExtraData, cbExtraData, pfSupported))
    fun IsUISupported(pszTypeOfUI: CValuesRef<*>?, pvExtraData: CValuesRef<*>?, cbExtraData: UInt, pfSupported: CValuesRef<*>?): Int = memScoped { IsUISupported(pszTypeOfUI?.getPointer(this), pvExtraData?.getPointer(this), cbExtraData, pfSupported?.getPointer(this)) }
    fun DisplayUI(hwndParent: CPointer<*>?, pszTitle: CPointer<*>?, pszTypeOfUI: CPointer<*>?, pvExtraData: CPointer<*>?, cbExtraData: UInt): Int = checkHresult(abiISpVoice_37(ptr, hwndParent, pszTitle, pszTypeOfUI, pvExtraData, cbExtraData))
    fun DisplayUI(hwndParent: CValuesRef<*>?, pszTitle: CValuesRef<*>?, pszTypeOfUI: CValuesRef<*>?, pvExtraData: CValuesRef<*>?, cbExtraData: UInt): Int = memScoped { DisplayUI(hwndParent?.getPointer(this), pszTitle?.getPointer(this), pszTypeOfUI?.getPointer(this), pvExtraData?.getPointer(this), cbExtraData) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6c44df74u, 0x72b9u, 0x4992u, 0xa1ecef996e0422d4uL)
    }
}

interface ISpVoiceImpl : ISpEventSourceImpl {
    fun SetOutput(pUnkOutput: COpaquePointer?, fAllowFormatChanges: Int): Int
    fun GetOutputObjectToken(ppObjectToken: COpaquePointer?): Int
    fun GetOutputStream(ppStream: COpaquePointer?): Int
    fun Pause(): Int
    fun Resume(): Int
    fun SetVoice(pToken: COpaquePointer?): Int
    fun GetVoice(ppToken: COpaquePointer?): Int
    fun Speak(pwcs: COpaquePointer?, dwFlags: UInt, pulStreamNumber: COpaquePointer?): Int
    fun SpeakStream(pStream: COpaquePointer?, dwFlags: UInt, pulStreamNumber: COpaquePointer?): Int
    fun GetStatus(pStatus: COpaquePointer?, ppszLastBookmark: COpaquePointer?): Int
    fun Skip(pItemType: COpaquePointer?, lNumItems: Int, pulNumSkipped: COpaquePointer?): Int
    fun SetPriority(ePriority: Int): Int
    fun GetPriority(pePriority: COpaquePointer?): Int
    fun SetAlertBoundary(eBoundary: Int): Int
    fun GetAlertBoundary(peBoundary: COpaquePointer?): Int
    fun SetRate(RateAdjust: Int): Int
    fun GetRate(pRateAdjust: COpaquePointer?): Int
    fun SetVolume(usVolume: UShort): Int
    fun GetVolume(pusVolume: COpaquePointer?): Int
    fun WaitUntilDone(msTimeout: UInt): Int
    fun SetSyncSpeakTimeout(msTimeout: UInt): Int
    fun GetSyncSpeakTimeout(pmsTimeout: COpaquePointer?): Int
    fun IsUISupported(pszTypeOfUI: COpaquePointer?, pvExtraData: COpaquePointer?, cbExtraData: UInt, pfSupported: COpaquePointer?): Int
    fun DisplayUI(hwndParent: COpaquePointer?, pszTitle: COpaquePointer?, pszTypeOfUI: COpaquePointer?, pvExtraData: COpaquePointer?, cbExtraData: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6c44df74u, 0x72b9u, 0x4992u, 0xa1ecef996e0422d4uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x6c44df74u, 0x72b9u, 0x4992u, 0xa1ecef996e0422d4uL), guidOf(0xbe7a9cceu, 0x5f9eu, 0x11d2u, 0x960f00c04f8ee628uL), guidOf(0x5eff4aefu, 0x8487u, 0x11d2u, 0x961c00c04f8ee628uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpVoiceImpl).SetNotifySink(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: ULong, a3: Long -> implemented(self) { (it as ISpVoiceImpl).SetNotifyWindowMessage(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: ULong, a2: Long -> implemented(self) { (it as ISpVoiceImpl).SetNotifyCallbackFunction(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: ULong, a2: Long -> implemented(self) { (it as ISpVoiceImpl).SetNotifyCallbackInterface(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ISpVoiceImpl).SetNotifyWin32Event() } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ISpVoiceImpl).WaitForNotifyEvent(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong -> implemented(self) { (it as ISpVoiceImpl).SetInterest(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ISpVoiceImpl).GetEvents(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpVoiceImpl).GetInfo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as ISpVoiceImpl).SetOutput(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpVoiceImpl).GetOutputObjectToken(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpVoiceImpl).GetOutputStream(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ISpVoiceImpl).Pause() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ISpVoiceImpl).Resume() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpVoiceImpl).SetVoice(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpVoiceImpl).GetVoice(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISpVoiceImpl).Speak(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISpVoiceImpl).SpeakStream(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISpVoiceImpl).GetStatus(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as ISpVoiceImpl).Skip(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ISpVoiceImpl).SetPriority(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpVoiceImpl).GetPriority(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ISpVoiceImpl).SetAlertBoundary(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpVoiceImpl).GetAlertBoundary(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ISpVoiceImpl).SetRate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpVoiceImpl).GetRate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UShort -> implemented(self) { (it as ISpVoiceImpl).SetVolume(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpVoiceImpl).GetVolume(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ISpVoiceImpl).WaitUntilDone(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ISpVoiceImpl).SetSyncSpeakTimeout(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpVoiceImpl).GetSyncSpeakTimeout(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as ISpVoiceImpl).IsUISupported(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: UInt -> implemented(self) { (it as ISpVoiceImpl).DisplayUI(a0, a1, a2, a3, a4) } },
            ))
        }
    }
}

private fun abiISpXMLRecoResult_14(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiISpXMLRecoResult_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ISpXMLRecoResult(ptr: COpaquePointer) : ISpRecoResult(ptr) {
    fun GetXMLResult(ppszCoMemXMLResult: CPointer<*>?, Options: Int): Int = checkHresult(abiISpXMLRecoResult_14(ptr, ppszCoMemXMLResult, Options))
    fun GetXMLResult(ppszCoMemXMLResult: CValuesRef<*>?, Options: Int): Int = memScoped { GetXMLResult(ppszCoMemXMLResult?.getPointer(this), Options) }
    fun GetXMLErrorInfo(pSemanticErrorInfo: CPointer<*>?): Int = checkHresult(abiISpXMLRecoResult_15(ptr, pSemanticErrorInfo))
    fun GetXMLErrorInfo(pSemanticErrorInfo: CValuesRef<*>?): Int = memScoped { GetXMLErrorInfo(pSemanticErrorInfo?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xae39362bu, 0x45a8u, 0x4074u, 0x9b9eccf49aa2d0b6uL)
    }
}

interface ISpXMLRecoResultImpl : ISpRecoResultImpl {
    fun GetXMLResult(ppszCoMemXMLResult: COpaquePointer?, Options: Int): Int
    fun GetXMLErrorInfo(pSemanticErrorInfo: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xae39362bu, 0x45a8u, 0x4074u, 0x9b9eccf49aa2d0b6uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xae39362bu, 0x45a8u, 0x4074u, 0x9b9eccf49aa2d0b6uL), guidOf(0x20b053beu, 0xe235u, 0x43cdu, 0x9a2a8d17a48b7842uL), guidOf(0x1a5c0354u, 0xb621u, 0x4b5au, 0x8791d306ed379e53uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpXMLRecoResultImpl).GetPhrase(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpXMLRecoResultImpl).GetSerializedPhrase(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: Int, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ISpXMLRecoResultImpl).GetText(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ISpXMLRecoResultImpl).Discard(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpXMLRecoResultImpl).GetResultTimes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ISpXMLRecoResultImpl).GetAlternates(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISpXMLRecoResultImpl).GetAudio(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as ISpXMLRecoResultImpl).SpeakAudio(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpXMLRecoResultImpl).Serialize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISpXMLRecoResultImpl).ScaleAudio(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpXMLRecoResultImpl).GetRecoContext(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as ISpXMLRecoResultImpl).GetXMLResult(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpXMLRecoResultImpl).GetXMLErrorInfo(a0) } },
            ))
        }
    }
}

private fun abiISpeechAudio_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechAudio_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechAudio_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechAudio_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechAudio_16(self: COpaquePointer?, a0: Int): Int = method(self, 16).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiISpeechAudio_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechAudio_18(self: COpaquePointer?, a0: Int): Int = method(self, 18).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiISpeechAudio_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechAudio_20(self: COpaquePointer?, a0: Int): Int = method(self, 20).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class ISpeechAudio(ptr: COpaquePointer) : ISpeechBaseStream(ptr) {
    fun get_Status(Status: CPointer<*>?): Int = checkHresult(abiISpeechAudio_12(ptr, Status))
    fun get_Status(Status: CValuesRef<*>?): Int = memScoped { get_Status(Status?.getPointer(this)) }
    fun get_BufferInfo(BufferInfo: CPointer<*>?): Int = checkHresult(abiISpeechAudio_13(ptr, BufferInfo))
    fun get_BufferInfo(BufferInfo: CValuesRef<*>?): Int = memScoped { get_BufferInfo(BufferInfo?.getPointer(this)) }
    fun get_DefaultFormat(StreamFormat: CPointer<*>?): Int = checkHresult(abiISpeechAudio_14(ptr, StreamFormat))
    fun get_DefaultFormat(StreamFormat: CValuesRef<*>?): Int = memScoped { get_DefaultFormat(StreamFormat?.getPointer(this)) }
    fun get_Volume(Volume: CPointer<*>?): Int = checkHresult(abiISpeechAudio_15(ptr, Volume))
    fun get_Volume(Volume: CValuesRef<*>?): Int = memScoped { get_Volume(Volume?.getPointer(this)) }
    fun put_Volume(Volume: Int): Int = checkHresult(abiISpeechAudio_16(ptr, Volume))
    fun get_BufferNotifySize(BufferNotifySize: CPointer<*>?): Int = checkHresult(abiISpeechAudio_17(ptr, BufferNotifySize))
    fun get_BufferNotifySize(BufferNotifySize: CValuesRef<*>?): Int = memScoped { get_BufferNotifySize(BufferNotifySize?.getPointer(this)) }
    fun put_BufferNotifySize(BufferNotifySize: Int): Int = checkHresult(abiISpeechAudio_18(ptr, BufferNotifySize))
    fun get_EventHandle(EventHandle: CPointer<*>?): Int = checkHresult(abiISpeechAudio_19(ptr, EventHandle))
    fun get_EventHandle(EventHandle: CValuesRef<*>?): Int = memScoped { get_EventHandle(EventHandle?.getPointer(this)) }
    fun SetState(State: Int): Int = checkHresult(abiISpeechAudio_20(ptr, State))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcff8e175u, 0x19eu, 0x11d3u, 0xa08e00c04f8ef9b5uL)
    }
}

interface ISpeechAudioImpl : ISpeechBaseStreamImpl {
    fun get_Status(Status: COpaquePointer?): Int
    fun get_BufferInfo(BufferInfo: COpaquePointer?): Int
    fun get_DefaultFormat(StreamFormat: COpaquePointer?): Int
    fun get_Volume(Volume: COpaquePointer?): Int
    fun put_Volume(Volume: Int): Int
    fun get_BufferNotifySize(BufferNotifySize: COpaquePointer?): Int
    fun put_BufferNotifySize(BufferNotifySize: Int): Int
    fun get_EventHandle(EventHandle: COpaquePointer?): Int
    fun SetState(State: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcff8e175u, 0x19eu, 0x11d3u, 0xa08e00c04f8ef9b5uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xcff8e175u, 0x19eu, 0x11d3u, 0xa08e00c04f8ef9b5uL), guidOf(0x6450336fu, 0x7d49u, 0x4cedu, 0x809749d6dee37294uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechAudioImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISpeechAudioImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISpeechAudioImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISpeechAudioImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechAudioImpl).get_Format(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechAudioImpl).putref_Format(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as ISpeechAudioImpl).Read(a0, a1, a2) } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechAudioImpl).get_Status(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechAudioImpl).get_BufferInfo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechAudioImpl).get_DefaultFormat(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechAudioImpl).get_Volume(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ISpeechAudioImpl).put_Volume(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechAudioImpl).get_BufferNotifySize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ISpeechAudioImpl).put_BufferNotifySize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechAudioImpl).get_EventHandle(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ISpeechAudioImpl).SetState(a0) } },
            ))
        }
    }
}

private fun abiISpeechAudioBufferInfo_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechAudioBufferInfo_8(self: COpaquePointer?, a0: Int): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiISpeechAudioBufferInfo_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechAudioBufferInfo_10(self: COpaquePointer?, a0: Int): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiISpeechAudioBufferInfo_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechAudioBufferInfo_12(self: COpaquePointer?, a0: Int): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class ISpeechAudioBufferInfo(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_MinNotification(MinNotification: CPointer<*>?): Int = checkHresult(abiISpeechAudioBufferInfo_7(ptr, MinNotification))
    fun get_MinNotification(MinNotification: CValuesRef<*>?): Int = memScoped { get_MinNotification(MinNotification?.getPointer(this)) }
    fun put_MinNotification(MinNotification: Int): Int = checkHresult(abiISpeechAudioBufferInfo_8(ptr, MinNotification))
    fun get_BufferSize(BufferSize: CPointer<*>?): Int = checkHresult(abiISpeechAudioBufferInfo_9(ptr, BufferSize))
    fun get_BufferSize(BufferSize: CValuesRef<*>?): Int = memScoped { get_BufferSize(BufferSize?.getPointer(this)) }
    fun put_BufferSize(BufferSize: Int): Int = checkHresult(abiISpeechAudioBufferInfo_10(ptr, BufferSize))
    fun get_EventBias(EventBias: CPointer<*>?): Int = checkHresult(abiISpeechAudioBufferInfo_11(ptr, EventBias))
    fun get_EventBias(EventBias: CValuesRef<*>?): Int = memScoped { get_EventBias(EventBias?.getPointer(this)) }
    fun put_EventBias(EventBias: Int): Int = checkHresult(abiISpeechAudioBufferInfo_12(ptr, EventBias))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x11b103d8u, 0x1142u, 0x4edfu, 0xa09382fb3915f8ccuL)
    }
}

interface ISpeechAudioBufferInfoImpl : windows.win32.system.com.IDispatchImpl {
    fun get_MinNotification(MinNotification: COpaquePointer?): Int
    fun put_MinNotification(MinNotification: Int): Int
    fun get_BufferSize(BufferSize: COpaquePointer?): Int
    fun put_BufferSize(BufferSize: Int): Int
    fun get_EventBias(EventBias: COpaquePointer?): Int
    fun put_EventBias(EventBias: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x11b103d8u, 0x1142u, 0x4edfu, 0xa09382fb3915f8ccuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x11b103d8u, 0x1142u, 0x4edfu, 0xa09382fb3915f8ccuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechAudioBufferInfoImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISpeechAudioBufferInfoImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISpeechAudioBufferInfoImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISpeechAudioBufferInfoImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechAudioBufferInfoImpl).get_MinNotification(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ISpeechAudioBufferInfoImpl).put_MinNotification(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechAudioBufferInfoImpl).get_BufferSize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ISpeechAudioBufferInfoImpl).put_BufferSize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechAudioBufferInfoImpl).get_EventBias(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ISpeechAudioBufferInfoImpl).put_EventBias(a0) } },
            ))
        }
    }
}

private fun abiISpeechAudioFormat_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechAudioFormat_8(self: COpaquePointer?, a0: Int): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiISpeechAudioFormat_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechAudioFormat_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechAudioFormat_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechAudioFormat_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ISpeechAudioFormat(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Type(AudioFormat: CPointer<*>?): Int = checkHresult(abiISpeechAudioFormat_7(ptr, AudioFormat))
    fun get_Type(AudioFormat: CValuesRef<*>?): Int = memScoped { get_Type(AudioFormat?.getPointer(this)) }
    fun put_Type(AudioFormat: Int): Int = checkHresult(abiISpeechAudioFormat_8(ptr, AudioFormat))
    fun get_Guid(Guid: CPointer<*>?): Int = checkHresult(abiISpeechAudioFormat_9(ptr, Guid))
    fun get_Guid(Guid: CValuesRef<*>?): Int = memScoped { get_Guid(Guid?.getPointer(this)) }
    fun put_Guid(Guid: CPointer<*>?): Int = checkHresult(abiISpeechAudioFormat_10(ptr, Guid))
    fun put_Guid(Guid: CValuesRef<*>?): Int = memScoped { put_Guid(Guid?.getPointer(this)) }
    fun GetWaveFormatEx(SpeechWaveFormatEx: CPointer<*>?): Int = checkHresult(abiISpeechAudioFormat_11(ptr, SpeechWaveFormatEx))
    fun GetWaveFormatEx(SpeechWaveFormatEx: CValuesRef<*>?): Int = memScoped { GetWaveFormatEx(SpeechWaveFormatEx?.getPointer(this)) }
    fun SetWaveFormatEx(SpeechWaveFormatEx: CPointer<*>?): Int = checkHresult(abiISpeechAudioFormat_12(ptr, SpeechWaveFormatEx))
    fun SetWaveFormatEx(SpeechWaveFormatEx: CValuesRef<*>?): Int = memScoped { SetWaveFormatEx(SpeechWaveFormatEx?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe6e9c590u, 0x3e18u, 0x40e3u, 0x8299061f98bde7c7uL)
    }
}

interface ISpeechAudioFormatImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Type(AudioFormat: COpaquePointer?): Int
    fun put_Type(AudioFormat: Int): Int
    fun get_Guid(Guid: COpaquePointer?): Int
    fun put_Guid(Guid: COpaquePointer?): Int
    fun GetWaveFormatEx(SpeechWaveFormatEx: COpaquePointer?): Int
    fun SetWaveFormatEx(SpeechWaveFormatEx: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe6e9c590u, 0x3e18u, 0x40e3u, 0x8299061f98bde7c7uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xe6e9c590u, 0x3e18u, 0x40e3u, 0x8299061f98bde7c7uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechAudioFormatImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISpeechAudioFormatImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISpeechAudioFormatImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISpeechAudioFormatImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechAudioFormatImpl).get_Type(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ISpeechAudioFormatImpl).put_Type(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechAudioFormatImpl).get_Guid(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechAudioFormatImpl).put_Guid(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechAudioFormatImpl).GetWaveFormatEx(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechAudioFormatImpl).SetWaveFormatEx(a0) } },
            ))
        }
    }
}

private fun abiISpeechAudioStatus_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechAudioStatus_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechAudioStatus_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechAudioStatus_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechAudioStatus_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ISpeechAudioStatus(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_FreeBufferSpace(FreeBufferSpace: CPointer<*>?): Int = checkHresult(abiISpeechAudioStatus_7(ptr, FreeBufferSpace))
    fun get_FreeBufferSpace(FreeBufferSpace: CValuesRef<*>?): Int = memScoped { get_FreeBufferSpace(FreeBufferSpace?.getPointer(this)) }
    fun get_NonBlockingIO(NonBlockingIO: CPointer<*>?): Int = checkHresult(abiISpeechAudioStatus_8(ptr, NonBlockingIO))
    fun get_NonBlockingIO(NonBlockingIO: CValuesRef<*>?): Int = memScoped { get_NonBlockingIO(NonBlockingIO?.getPointer(this)) }
    fun get_State(State: CPointer<*>?): Int = checkHresult(abiISpeechAudioStatus_9(ptr, State))
    fun get_State(State: CValuesRef<*>?): Int = memScoped { get_State(State?.getPointer(this)) }
    fun get_CurrentSeekPosition(CurrentSeekPosition: CPointer<*>?): Int = checkHresult(abiISpeechAudioStatus_10(ptr, CurrentSeekPosition))
    fun get_CurrentSeekPosition(CurrentSeekPosition: CValuesRef<*>?): Int = memScoped { get_CurrentSeekPosition(CurrentSeekPosition?.getPointer(this)) }
    fun get_CurrentDevicePosition(CurrentDevicePosition: CPointer<*>?): Int = checkHresult(abiISpeechAudioStatus_11(ptr, CurrentDevicePosition))
    fun get_CurrentDevicePosition(CurrentDevicePosition: CValuesRef<*>?): Int = memScoped { get_CurrentDevicePosition(CurrentDevicePosition?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc62d9c91u, 0x7458u, 0x47f6u, 0x862d1ef86fb0b278uL)
    }
}

interface ISpeechAudioStatusImpl : windows.win32.system.com.IDispatchImpl {
    fun get_FreeBufferSpace(FreeBufferSpace: COpaquePointer?): Int
    fun get_NonBlockingIO(NonBlockingIO: COpaquePointer?): Int
    fun get_State(State: COpaquePointer?): Int
    fun get_CurrentSeekPosition(CurrentSeekPosition: COpaquePointer?): Int
    fun get_CurrentDevicePosition(CurrentDevicePosition: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc62d9c91u, 0x7458u, 0x47f6u, 0x862d1ef86fb0b278uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc62d9c91u, 0x7458u, 0x47f6u, 0x862d1ef86fb0b278uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechAudioStatusImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISpeechAudioStatusImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISpeechAudioStatusImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISpeechAudioStatusImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechAudioStatusImpl).get_FreeBufferSpace(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechAudioStatusImpl).get_NonBlockingIO(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechAudioStatusImpl).get_State(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechAudioStatusImpl).get_CurrentSeekPosition(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechAudioStatusImpl).get_CurrentDevicePosition(a0) } },
            ))
        }
    }
}

private fun abiISpeechBaseStream_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechBaseStream_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechBaseStream_9(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiISpeechBaseStream_10(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>, a1: CPointer<*>?): Int = memScoped { method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a1)) }

private fun abiISpeechBaseStream_11(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>, a1: UInt, a2: CPointer<*>?): Int = memScoped { method(self, 11).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), a1.toInt(), address(a2)) }

open class ISpeechBaseStream(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Format(AudioFormat: CPointer<*>?): Int = checkHresult(abiISpeechBaseStream_7(ptr, AudioFormat))
    fun get_Format(AudioFormat: CValuesRef<*>?): Int = memScoped { get_Format(AudioFormat?.getPointer(this)) }
    fun putref_Format(AudioFormat: CPointer<*>?): Int = checkHresult(abiISpeechBaseStream_8(ptr, AudioFormat))
    fun putref_Format(AudioFormat: CValuesRef<*>?): Int = memScoped { putref_Format(AudioFormat?.getPointer(this)) }
    fun Read(Buffer: CPointer<*>?, NumberOfBytes: Int, BytesRead: CPointer<*>?): Int = checkHresult(abiISpeechBaseStream_9(ptr, Buffer, NumberOfBytes, BytesRead))
    fun Read(Buffer: CValuesRef<*>?, NumberOfBytes: Int, BytesRead: CValuesRef<*>?): Int = memScoped { Read(Buffer?.getPointer(this), NumberOfBytes, BytesRead?.getPointer(this)) }
    fun Write(Buffer: CValue<windows.win32.system.variant.VARIANT>, BytesWritten: CPointer<*>?): Int = checkHresult(abiISpeechBaseStream_10(ptr, Buffer, BytesWritten))
    fun Write(Buffer: CValue<windows.win32.system.variant.VARIANT>, BytesWritten: CValuesRef<*>?): Int = memScoped { Write(Buffer, BytesWritten?.getPointer(this)) }
    fun Seek(Position: CValue<windows.win32.system.variant.VARIANT>, Origin: UInt, NewPosition: CPointer<*>?): Int = checkHresult(abiISpeechBaseStream_11(ptr, Position, Origin, NewPosition))
    fun Seek(Position: CValue<windows.win32.system.variant.VARIANT>, Origin: UInt, NewPosition: CValuesRef<*>?): Int = memScoped { Seek(Position, Origin, NewPosition?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6450336fu, 0x7d49u, 0x4cedu, 0x809749d6dee37294uL)
    }
}

interface ISpeechBaseStreamImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Format(AudioFormat: COpaquePointer?): Int
    fun putref_Format(AudioFormat: COpaquePointer?): Int
    fun Read(Buffer: COpaquePointer?, NumberOfBytes: Int, BytesRead: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6450336fu, 0x7d49u, 0x4cedu, 0x809749d6dee37294uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x6450336fu, 0x7d49u, 0x4cedu, 0x809749d6dee37294uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechBaseStreamImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISpeechBaseStreamImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISpeechBaseStreamImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISpeechBaseStreamImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechBaseStreamImpl).get_Format(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechBaseStreamImpl).putref_Format(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as ISpeechBaseStreamImpl).Read(a0, a1, a2) } },
                null,
                null,
            ))
        }
    }
}

private fun abiISpeechCustomStream_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechCustomStream_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ISpeechCustomStream(ptr: COpaquePointer) : ISpeechBaseStream(ptr) {
    fun get_BaseStream(ppUnkStream: CPointer<*>?): Int = checkHresult(abiISpeechCustomStream_12(ptr, ppUnkStream))
    fun get_BaseStream(ppUnkStream: CValuesRef<*>?): Int = memScoped { get_BaseStream(ppUnkStream?.getPointer(this)) }
    fun putref_BaseStream(pUnkStream: CPointer<*>?): Int = checkHresult(abiISpeechCustomStream_13(ptr, pUnkStream))
    fun putref_BaseStream(pUnkStream: CValuesRef<*>?): Int = memScoped { putref_BaseStream(pUnkStream?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1a9e9f4fu, 0x104fu, 0x4db8u, 0xa115efd7fd0c97aeuL)
    }
}

interface ISpeechCustomStreamImpl : ISpeechBaseStreamImpl {
    fun get_BaseStream(ppUnkStream: COpaquePointer?): Int
    fun putref_BaseStream(pUnkStream: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1a9e9f4fu, 0x104fu, 0x4db8u, 0xa115efd7fd0c97aeuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x1a9e9f4fu, 0x104fu, 0x4db8u, 0xa115efd7fd0c97aeuL), guidOf(0x6450336fu, 0x7d49u, 0x4cedu, 0x809749d6dee37294uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechCustomStreamImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISpeechCustomStreamImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISpeechCustomStreamImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISpeechCustomStreamImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechCustomStreamImpl).get_Format(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechCustomStreamImpl).putref_Format(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as ISpeechCustomStreamImpl).Read(a0, a1, a2) } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechCustomStreamImpl).get_BaseStream(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechCustomStreamImpl).putref_BaseStream(a0) } },
            ))
        }
    }
}

private fun abiISpeechDataKey_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiISpeechDataKey_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISpeechDataKey_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISpeechDataKey_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISpeechDataKey_11(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiISpeechDataKey_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISpeechDataKey_13(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISpeechDataKey_14(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISpeechDataKey_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechDataKey_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechDataKey_17(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiISpeechDataKey_18(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

open class ISpeechDataKey(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun SetBinaryValue(ValueName: CPointer<*>?, Value: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiISpeechDataKey_7(ptr, ValueName, Value))
    fun SetBinaryValue(ValueName: CValuesRef<*>?, Value: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { SetBinaryValue(ValueName?.getPointer(this), Value) }
    fun GetBinaryValue(ValueName: CPointer<*>?, Value: CPointer<*>?): Int = checkHresult(abiISpeechDataKey_8(ptr, ValueName, Value))
    fun GetBinaryValue(ValueName: CValuesRef<*>?, Value: CValuesRef<*>?): Int = memScoped { GetBinaryValue(ValueName?.getPointer(this), Value?.getPointer(this)) }
    fun SetStringValue(ValueName: CPointer<*>?, Value: CPointer<*>?): Int = checkHresult(abiISpeechDataKey_9(ptr, ValueName, Value))
    fun SetStringValue(ValueName: CValuesRef<*>?, Value: CValuesRef<*>?): Int = memScoped { SetStringValue(ValueName?.getPointer(this), Value?.getPointer(this)) }
    fun GetStringValue(ValueName: CPointer<*>?, Value: CPointer<*>?): Int = checkHresult(abiISpeechDataKey_10(ptr, ValueName, Value))
    fun GetStringValue(ValueName: CValuesRef<*>?, Value: CValuesRef<*>?): Int = memScoped { GetStringValue(ValueName?.getPointer(this), Value?.getPointer(this)) }
    fun SetLongValue(ValueName: CPointer<*>?, Value: Int): Int = checkHresult(abiISpeechDataKey_11(ptr, ValueName, Value))
    fun SetLongValue(ValueName: CValuesRef<*>?, Value: Int): Int = memScoped { SetLongValue(ValueName?.getPointer(this), Value) }
    fun GetLongValue(ValueName: CPointer<*>?, Value: CPointer<*>?): Int = checkHresult(abiISpeechDataKey_12(ptr, ValueName, Value))
    fun GetLongValue(ValueName: CValuesRef<*>?, Value: CValuesRef<*>?): Int = memScoped { GetLongValue(ValueName?.getPointer(this), Value?.getPointer(this)) }
    fun OpenKey(SubKeyName: CPointer<*>?, SubKey: CPointer<*>?): Int = checkHresult(abiISpeechDataKey_13(ptr, SubKeyName, SubKey))
    fun OpenKey(SubKeyName: CValuesRef<*>?, SubKey: CValuesRef<*>?): Int = memScoped { OpenKey(SubKeyName?.getPointer(this), SubKey?.getPointer(this)) }
    fun CreateKey(SubKeyName: CPointer<*>?, SubKey: CPointer<*>?): Int = checkHresult(abiISpeechDataKey_14(ptr, SubKeyName, SubKey))
    fun CreateKey(SubKeyName: CValuesRef<*>?, SubKey: CValuesRef<*>?): Int = memScoped { CreateKey(SubKeyName?.getPointer(this), SubKey?.getPointer(this)) }
    fun DeleteKey(SubKeyName: CPointer<*>?): Int = checkHresult(abiISpeechDataKey_15(ptr, SubKeyName))
    fun DeleteKey(SubKeyName: CValuesRef<*>?): Int = memScoped { DeleteKey(SubKeyName?.getPointer(this)) }
    fun DeleteValue(ValueName: CPointer<*>?): Int = checkHresult(abiISpeechDataKey_16(ptr, ValueName))
    fun DeleteValue(ValueName: CValuesRef<*>?): Int = memScoped { DeleteValue(ValueName?.getPointer(this)) }
    fun EnumKeys(Index: Int, SubKeyName: CPointer<*>?): Int = checkHresult(abiISpeechDataKey_17(ptr, Index, SubKeyName))
    fun EnumKeys(Index: Int, SubKeyName: CValuesRef<*>?): Int = memScoped { EnumKeys(Index, SubKeyName?.getPointer(this)) }
    fun EnumValues(Index: Int, ValueName: CPointer<*>?): Int = checkHresult(abiISpeechDataKey_18(ptr, Index, ValueName))
    fun EnumValues(Index: Int, ValueName: CValuesRef<*>?): Int = memScoped { EnumValues(Index, ValueName?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xce17c09bu, 0x4efau, 0x44d5u, 0xa4c959d9585ab0cduL)
    }
}

interface ISpeechDataKeyImpl : windows.win32.system.com.IDispatchImpl {
    fun GetBinaryValue(ValueName: COpaquePointer?, Value: COpaquePointer?): Int
    fun SetStringValue(ValueName: COpaquePointer?, Value: COpaquePointer?): Int
    fun GetStringValue(ValueName: COpaquePointer?, Value: COpaquePointer?): Int
    fun SetLongValue(ValueName: COpaquePointer?, Value: Int): Int
    fun GetLongValue(ValueName: COpaquePointer?, Value: COpaquePointer?): Int
    fun OpenKey(SubKeyName: COpaquePointer?, SubKey: COpaquePointer?): Int
    fun CreateKey(SubKeyName: COpaquePointer?, SubKey: COpaquePointer?): Int
    fun DeleteKey(SubKeyName: COpaquePointer?): Int
    fun DeleteValue(ValueName: COpaquePointer?): Int
    fun EnumKeys(Index: Int, SubKeyName: COpaquePointer?): Int
    fun EnumValues(Index: Int, ValueName: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xce17c09bu, 0x4efau, 0x44d5u, 0xa4c959d9585ab0cduL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xce17c09bu, 0x4efau, 0x44d5u, 0xa4c959d9585ab0cduL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechDataKeyImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISpeechDataKeyImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISpeechDataKeyImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISpeechDataKeyImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISpeechDataKeyImpl).GetBinaryValue(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISpeechDataKeyImpl).SetStringValue(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISpeechDataKeyImpl).GetStringValue(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as ISpeechDataKeyImpl).SetLongValue(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISpeechDataKeyImpl).GetLongValue(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISpeechDataKeyImpl).OpenKey(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISpeechDataKeyImpl).CreateKey(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechDataKeyImpl).DeleteKey(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechDataKeyImpl).DeleteValue(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ISpeechDataKeyImpl).EnumKeys(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ISpeechDataKeyImpl).EnumValues(a0, a1) } },
            ))
        }
    }
}

private fun abiISpeechFileStream_12(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: Short): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1, a2.toInt())

private fun abiISpeechFileStream_13(self: COpaquePointer?): Int = method(self, 13).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class ISpeechFileStream(ptr: COpaquePointer) : ISpeechBaseStream(ptr) {
    fun Open(FileName: CPointer<*>?, FileMode: Int, DoEvents: Short): Int = checkHresult(abiISpeechFileStream_12(ptr, FileName, FileMode, DoEvents))
    fun Open(FileName: CValuesRef<*>?, FileMode: Int, DoEvents: Short): Int = memScoped { Open(FileName?.getPointer(this), FileMode, DoEvents) }
    fun Close(): Int = checkHresult(abiISpeechFileStream_13(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xaf67f125u, 0xab39u, 0x4e93u, 0xb4a2cc2e66e182a7uL)
    }
}

interface ISpeechFileStreamImpl : ISpeechBaseStreamImpl {
    fun Open(FileName: COpaquePointer?, FileMode: Int, DoEvents: Short): Int
    fun Close(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xaf67f125u, 0xab39u, 0x4e93u, 0xb4a2cc2e66e182a7uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xaf67f125u, 0xab39u, 0x4e93u, 0xb4a2cc2e66e182a7uL), guidOf(0x6450336fu, 0x7d49u, 0x4cedu, 0x809749d6dee37294uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechFileStreamImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISpeechFileStreamImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISpeechFileStreamImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISpeechFileStreamImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechFileStreamImpl).get_Format(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechFileStreamImpl).putref_Format(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as ISpeechFileStreamImpl).Read(a0, a1, a2) } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: Short -> implemented(self) { (it as ISpeechFileStreamImpl).Open(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ISpeechFileStreamImpl).Close() } },
            ))
        }
    }
}

private fun abiISpeechGrammarRule_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechGrammarRule_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechGrammarRule_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechGrammarRule_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechGrammarRule_11(self: COpaquePointer?): Int = method(self, 11).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiISpeechGrammarRule_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISpeechGrammarRule_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ISpeechGrammarRule(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Attributes(Attributes: CPointer<*>?): Int = checkHresult(abiISpeechGrammarRule_7(ptr, Attributes))
    fun get_Attributes(Attributes: CValuesRef<*>?): Int = memScoped { get_Attributes(Attributes?.getPointer(this)) }
    fun get_InitialState(State: CPointer<*>?): Int = checkHresult(abiISpeechGrammarRule_8(ptr, State))
    fun get_InitialState(State: CValuesRef<*>?): Int = memScoped { get_InitialState(State?.getPointer(this)) }
    fun get_Name(Name: CPointer<*>?): Int = checkHresult(abiISpeechGrammarRule_9(ptr, Name))
    fun get_Name(Name: CValuesRef<*>?): Int = memScoped { get_Name(Name?.getPointer(this)) }
    fun get_Id(Id: CPointer<*>?): Int = checkHresult(abiISpeechGrammarRule_10(ptr, Id))
    fun get_Id(Id: CValuesRef<*>?): Int = memScoped { get_Id(Id?.getPointer(this)) }
    fun Clear(): Int = checkHresult(abiISpeechGrammarRule_11(ptr))
    fun AddResource(ResourceName: CPointer<*>?, ResourceValue: CPointer<*>?): Int = checkHresult(abiISpeechGrammarRule_12(ptr, ResourceName, ResourceValue))
    fun AddResource(ResourceName: CValuesRef<*>?, ResourceValue: CValuesRef<*>?): Int = memScoped { AddResource(ResourceName?.getPointer(this), ResourceValue?.getPointer(this)) }
    fun AddState(State: CPointer<*>?): Int = checkHresult(abiISpeechGrammarRule_13(ptr, State))
    fun AddState(State: CValuesRef<*>?): Int = memScoped { AddState(State?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xafe719cfu, 0x5dd1u, 0x44f2u, 0x999c7a399f1cfcccuL)
    }
}

interface ISpeechGrammarRuleImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Attributes(Attributes: COpaquePointer?): Int
    fun get_InitialState(State: COpaquePointer?): Int
    fun get_Name(Name: COpaquePointer?): Int
    fun get_Id(Id: COpaquePointer?): Int
    fun Clear(): Int
    fun AddResource(ResourceName: COpaquePointer?, ResourceValue: COpaquePointer?): Int
    fun AddState(State: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xafe719cfu, 0x5dd1u, 0x44f2u, 0x999c7a399f1cfcccuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xafe719cfu, 0x5dd1u, 0x44f2u, 0x999c7a399f1cfcccuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechGrammarRuleImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISpeechGrammarRuleImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISpeechGrammarRuleImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISpeechGrammarRuleImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechGrammarRuleImpl).get_Attributes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechGrammarRuleImpl).get_InitialState(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechGrammarRuleImpl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechGrammarRuleImpl).get_Id(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ISpeechGrammarRuleImpl).Clear() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISpeechGrammarRuleImpl).AddResource(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechGrammarRuleImpl).AddState(a0) } },
            ))
        }
    }
}

private fun abiISpeechGrammarRuleState_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechGrammarRuleState_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechGrammarRuleState_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: Int, a4: CPointer<*>?, a5: Int, a6: CPointer<*>?, a7: Float): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Long, Int, Long, Int, Long, Float) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), a3, address(a4), a5, address(a6), a7)

private fun abiISpeechGrammarRuleState_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: Int, a4: CPointer<*>?, a5: Float): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long, Long, Int, Long, Float) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), a3, address(a4), a5)

private fun abiISpeechGrammarRuleState_11(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?, a3: Int, a4: CPointer<*>?, a5: Float): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Int, Long, Int, Long, Float) -> Int>>()!!(address(self), address(a0), a1, address(a2), a3, address(a4), a5)

open class ISpeechGrammarRuleState(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Rule(Rule: CPointer<*>?): Int = checkHresult(abiISpeechGrammarRuleState_7(ptr, Rule))
    fun get_Rule(Rule: CValuesRef<*>?): Int = memScoped { get_Rule(Rule?.getPointer(this)) }
    fun get_Transitions(Transitions: CPointer<*>?): Int = checkHresult(abiISpeechGrammarRuleState_8(ptr, Transitions))
    fun get_Transitions(Transitions: CValuesRef<*>?): Int = memScoped { get_Transitions(Transitions?.getPointer(this)) }
    fun AddWordTransition(DestState: CPointer<*>?, Words: CPointer<*>?, Separators: CPointer<*>?, Type: Int, PropertyName: CPointer<*>?, PropertyId: Int, PropertyValue: CPointer<*>?, Weight: Float): Int = checkHresult(abiISpeechGrammarRuleState_9(ptr, DestState, Words, Separators, Type, PropertyName, PropertyId, PropertyValue, Weight))
    fun AddWordTransition(DestState: CValuesRef<*>?, Words: CValuesRef<*>?, Separators: CValuesRef<*>?, Type: Int, PropertyName: CValuesRef<*>?, PropertyId: Int, PropertyValue: CValuesRef<*>?, Weight: Float): Int = memScoped { AddWordTransition(DestState?.getPointer(this), Words?.getPointer(this), Separators?.getPointer(this), Type, PropertyName?.getPointer(this), PropertyId, PropertyValue?.getPointer(this), Weight) }
    fun AddRuleTransition(DestinationState: CPointer<*>?, Rule: CPointer<*>?, PropertyName: CPointer<*>?, PropertyId: Int, PropertyValue: CPointer<*>?, Weight: Float): Int = checkHresult(abiISpeechGrammarRuleState_10(ptr, DestinationState, Rule, PropertyName, PropertyId, PropertyValue, Weight))
    fun AddRuleTransition(DestinationState: CValuesRef<*>?, Rule: CValuesRef<*>?, PropertyName: CValuesRef<*>?, PropertyId: Int, PropertyValue: CValuesRef<*>?, Weight: Float): Int = memScoped { AddRuleTransition(DestinationState?.getPointer(this), Rule?.getPointer(this), PropertyName?.getPointer(this), PropertyId, PropertyValue?.getPointer(this), Weight) }
    fun AddSpecialTransition(DestinationState: CPointer<*>?, Type: Int, PropertyName: CPointer<*>?, PropertyId: Int, PropertyValue: CPointer<*>?, Weight: Float): Int = checkHresult(abiISpeechGrammarRuleState_11(ptr, DestinationState, Type, PropertyName, PropertyId, PropertyValue, Weight))
    fun AddSpecialTransition(DestinationState: CValuesRef<*>?, Type: Int, PropertyName: CValuesRef<*>?, PropertyId: Int, PropertyValue: CValuesRef<*>?, Weight: Float): Int = memScoped { AddSpecialTransition(DestinationState?.getPointer(this), Type, PropertyName?.getPointer(this), PropertyId, PropertyValue?.getPointer(this), Weight) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd4286f2cu, 0xee67u, 0x45aeu, 0xb92828d695362edauL)
    }
}

interface ISpeechGrammarRuleStateImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Rule(Rule: COpaquePointer?): Int
    fun get_Transitions(Transitions: COpaquePointer?): Int
    fun AddWordTransition(DestState: COpaquePointer?, Words: COpaquePointer?, Separators: COpaquePointer?, Type: Int, PropertyName: COpaquePointer?, PropertyId: Int, PropertyValue: COpaquePointer?, Weight: Float): Int
    fun AddRuleTransition(DestinationState: COpaquePointer?, Rule: COpaquePointer?, PropertyName: COpaquePointer?, PropertyId: Int, PropertyValue: COpaquePointer?, Weight: Float): Int
    fun AddSpecialTransition(DestinationState: COpaquePointer?, Type: Int, PropertyName: COpaquePointer?, PropertyId: Int, PropertyValue: COpaquePointer?, Weight: Float): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd4286f2cu, 0xee67u, 0x45aeu, 0xb92828d695362edauL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd4286f2cu, 0xee67u, 0x45aeu, 0xb92828d695362edauL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechGrammarRuleStateImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISpeechGrammarRuleStateImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISpeechGrammarRuleStateImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISpeechGrammarRuleStateImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechGrammarRuleStateImpl).get_Rule(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechGrammarRuleStateImpl).get_Transitions(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: Int, a4: COpaquePointer?, a5: Int, a6: COpaquePointer?, a7: Float -> implemented(self) { (it as ISpeechGrammarRuleStateImpl).AddWordTransition(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: Int, a4: COpaquePointer?, a5: Float -> implemented(self) { (it as ISpeechGrammarRuleStateImpl).AddRuleTransition(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: Int, a4: COpaquePointer?, a5: Float -> implemented(self) { (it as ISpeechGrammarRuleStateImpl).AddSpecialTransition(a0, a1, a2, a3, a4, a5) } },
            ))
        }
    }
}

private fun abiISpeechGrammarRuleStateTransition_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechGrammarRuleStateTransition_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechGrammarRuleStateTransition_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechGrammarRuleStateTransition_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechGrammarRuleStateTransition_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechGrammarRuleStateTransition_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechGrammarRuleStateTransition_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechGrammarRuleStateTransition_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ISpeechGrammarRuleStateTransition(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Type(Type: CPointer<*>?): Int = checkHresult(abiISpeechGrammarRuleStateTransition_7(ptr, Type))
    fun get_Type(Type: CValuesRef<*>?): Int = memScoped { get_Type(Type?.getPointer(this)) }
    fun get_Text(Text: CPointer<*>?): Int = checkHresult(abiISpeechGrammarRuleStateTransition_8(ptr, Text))
    fun get_Text(Text: CValuesRef<*>?): Int = memScoped { get_Text(Text?.getPointer(this)) }
    fun get_Rule(Rule: CPointer<*>?): Int = checkHresult(abiISpeechGrammarRuleStateTransition_9(ptr, Rule))
    fun get_Rule(Rule: CValuesRef<*>?): Int = memScoped { get_Rule(Rule?.getPointer(this)) }
    fun get_Weight(Weight: CPointer<*>?): Int = checkHresult(abiISpeechGrammarRuleStateTransition_10(ptr, Weight))
    fun get_Weight(Weight: CValuesRef<*>?): Int = memScoped { get_Weight(Weight?.getPointer(this)) }
    fun get_PropertyName(PropertyName: CPointer<*>?): Int = checkHresult(abiISpeechGrammarRuleStateTransition_11(ptr, PropertyName))
    fun get_PropertyName(PropertyName: CValuesRef<*>?): Int = memScoped { get_PropertyName(PropertyName?.getPointer(this)) }
    fun get_PropertyId(PropertyId: CPointer<*>?): Int = checkHresult(abiISpeechGrammarRuleStateTransition_12(ptr, PropertyId))
    fun get_PropertyId(PropertyId: CValuesRef<*>?): Int = memScoped { get_PropertyId(PropertyId?.getPointer(this)) }
    fun get_PropertyValue(PropertyValue: CPointer<*>?): Int = checkHresult(abiISpeechGrammarRuleStateTransition_13(ptr, PropertyValue))
    fun get_PropertyValue(PropertyValue: CValuesRef<*>?): Int = memScoped { get_PropertyValue(PropertyValue?.getPointer(this)) }
    fun get_NextState(NextState: CPointer<*>?): Int = checkHresult(abiISpeechGrammarRuleStateTransition_14(ptr, NextState))
    fun get_NextState(NextState: CValuesRef<*>?): Int = memScoped { get_NextState(NextState?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcafd1db1u, 0x41d1u, 0x4a06u, 0x9863e2e81da17a9auL)
    }
}

interface ISpeechGrammarRuleStateTransitionImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Type(Type: COpaquePointer?): Int
    fun get_Text(Text: COpaquePointer?): Int
    fun get_Rule(Rule: COpaquePointer?): Int
    fun get_Weight(Weight: COpaquePointer?): Int
    fun get_PropertyName(PropertyName: COpaquePointer?): Int
    fun get_PropertyId(PropertyId: COpaquePointer?): Int
    fun get_PropertyValue(PropertyValue: COpaquePointer?): Int
    fun get_NextState(NextState: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcafd1db1u, 0x41d1u, 0x4a06u, 0x9863e2e81da17a9auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xcafd1db1u, 0x41d1u, 0x4a06u, 0x9863e2e81da17a9auL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechGrammarRuleStateTransitionImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISpeechGrammarRuleStateTransitionImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISpeechGrammarRuleStateTransitionImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISpeechGrammarRuleStateTransitionImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechGrammarRuleStateTransitionImpl).get_Type(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechGrammarRuleStateTransitionImpl).get_Text(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechGrammarRuleStateTransitionImpl).get_Rule(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechGrammarRuleStateTransitionImpl).get_Weight(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechGrammarRuleStateTransitionImpl).get_PropertyName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechGrammarRuleStateTransitionImpl).get_PropertyId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechGrammarRuleStateTransitionImpl).get_PropertyValue(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechGrammarRuleStateTransitionImpl).get_NextState(a0) } },
            ))
        }
    }
}

private fun abiISpeechGrammarRuleStateTransitions_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechGrammarRuleStateTransitions_8(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiISpeechGrammarRuleStateTransitions_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ISpeechGrammarRuleStateTransitions(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Count(Count: CPointer<*>?): Int = checkHresult(abiISpeechGrammarRuleStateTransitions_7(ptr, Count))
    fun get_Count(Count: CValuesRef<*>?): Int = memScoped { get_Count(Count?.getPointer(this)) }
    fun Item(Index: Int, Transition: CPointer<*>?): Int = checkHresult(abiISpeechGrammarRuleStateTransitions_8(ptr, Index, Transition))
    fun Item(Index: Int, Transition: CValuesRef<*>?): Int = memScoped { Item(Index, Transition?.getPointer(this)) }
    fun get__NewEnum(EnumVARIANT: CPointer<*>?): Int = checkHresult(abiISpeechGrammarRuleStateTransitions_9(ptr, EnumVARIANT))
    fun get__NewEnum(EnumVARIANT: CValuesRef<*>?): Int = memScoped { get__NewEnum(EnumVARIANT?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xeabce657u, 0x75bcu, 0x44a2u, 0xaa7fc56476742963uL)
    }
}

interface ISpeechGrammarRuleStateTransitionsImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Count(Count: COpaquePointer?): Int
    fun Item(Index: Int, Transition: COpaquePointer?): Int
    fun get__NewEnum(EnumVARIANT: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xeabce657u, 0x75bcu, 0x44a2u, 0xaa7fc56476742963uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xeabce657u, 0x75bcu, 0x44a2u, 0xaa7fc56476742963uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechGrammarRuleStateTransitionsImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISpeechGrammarRuleStateTransitionsImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISpeechGrammarRuleStateTransitionsImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISpeechGrammarRuleStateTransitionsImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechGrammarRuleStateTransitionsImpl).get_Count(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ISpeechGrammarRuleStateTransitionsImpl).Item(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechGrammarRuleStateTransitionsImpl).get__NewEnum(a0) } },
            ))
        }
    }
}

private fun abiISpeechGrammarRules_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechGrammarRules_8(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>, a1: CPointer<*>?): Int = memScoped { method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a1)) }

private fun abiISpeechGrammarRules_9(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiISpeechGrammarRules_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechGrammarRules_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechGrammarRules_12(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: Int, a3: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1, a2, address(a3))

private fun abiISpeechGrammarRules_13(self: COpaquePointer?): Int = method(self, 13).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiISpeechGrammarRules_14(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class ISpeechGrammarRules(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Count(Count: CPointer<*>?): Int = checkHresult(abiISpeechGrammarRules_7(ptr, Count))
    fun get_Count(Count: CValuesRef<*>?): Int = memScoped { get_Count(Count?.getPointer(this)) }
    fun FindRule(RuleNameOrId: CValue<windows.win32.system.variant.VARIANT>, Rule: CPointer<*>?): Int = checkHresult(abiISpeechGrammarRules_8(ptr, RuleNameOrId, Rule))
    fun FindRule(RuleNameOrId: CValue<windows.win32.system.variant.VARIANT>, Rule: CValuesRef<*>?): Int = memScoped { FindRule(RuleNameOrId, Rule?.getPointer(this)) }
    fun Item(Index: Int, Rule: CPointer<*>?): Int = checkHresult(abiISpeechGrammarRules_9(ptr, Index, Rule))
    fun Item(Index: Int, Rule: CValuesRef<*>?): Int = memScoped { Item(Index, Rule?.getPointer(this)) }
    fun get__NewEnum(EnumVARIANT: CPointer<*>?): Int = checkHresult(abiISpeechGrammarRules_10(ptr, EnumVARIANT))
    fun get__NewEnum(EnumVARIANT: CValuesRef<*>?): Int = memScoped { get__NewEnum(EnumVARIANT?.getPointer(this)) }
    fun get_Dynamic(Dynamic: CPointer<*>?): Int = checkHresult(abiISpeechGrammarRules_11(ptr, Dynamic))
    fun get_Dynamic(Dynamic: CValuesRef<*>?): Int = memScoped { get_Dynamic(Dynamic?.getPointer(this)) }
    fun Add(RuleName: CPointer<*>?, Attributes: Int, RuleId: Int, Rule: CPointer<*>?): Int = checkHresult(abiISpeechGrammarRules_12(ptr, RuleName, Attributes, RuleId, Rule))
    fun Add(RuleName: CValuesRef<*>?, Attributes: Int, RuleId: Int, Rule: CValuesRef<*>?): Int = memScoped { Add(RuleName?.getPointer(this), Attributes, RuleId, Rule?.getPointer(this)) }
    fun Commit(): Int = checkHresult(abiISpeechGrammarRules_13(ptr))
    fun CommitAndSave(ErrorText: CPointer<*>?, SaveStream: CPointer<*>?): Int = checkHresult(abiISpeechGrammarRules_14(ptr, ErrorText, SaveStream))
    fun CommitAndSave(ErrorText: CValuesRef<*>?, SaveStream: CValuesRef<*>?): Int = memScoped { CommitAndSave(ErrorText?.getPointer(this), SaveStream?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6ffa3b44u, 0xfc2du, 0x40d1u, 0x8afc32911c7f1ad1uL)
    }
}

interface ISpeechGrammarRulesImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Count(Count: COpaquePointer?): Int
    fun Item(Index: Int, Rule: COpaquePointer?): Int
    fun get__NewEnum(EnumVARIANT: COpaquePointer?): Int
    fun get_Dynamic(Dynamic: COpaquePointer?): Int
    fun Add(RuleName: COpaquePointer?, Attributes: Int, RuleId: Int, Rule: COpaquePointer?): Int
    fun Commit(): Int
    fun CommitAndSave(ErrorText: COpaquePointer?, SaveStream: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6ffa3b44u, 0xfc2du, 0x40d1u, 0x8afc32911c7f1ad1uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x6ffa3b44u, 0xfc2du, 0x40d1u, 0x8afc32911c7f1ad1uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechGrammarRulesImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISpeechGrammarRulesImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISpeechGrammarRulesImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISpeechGrammarRulesImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechGrammarRulesImpl).get_Count(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ISpeechGrammarRulesImpl).Item(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechGrammarRulesImpl).get__NewEnum(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechGrammarRulesImpl).get_Dynamic(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as ISpeechGrammarRulesImpl).Add(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ISpeechGrammarRulesImpl).Commit() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISpeechGrammarRulesImpl).CommitAndSave(a0, a1) } },
            ))
        }
    }
}

private fun abiISpeechLexicon_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechLexicon_8(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

private fun abiISpeechLexicon_9(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: Int, a3: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1, a2, address(a3))

private fun abiISpeechLexicon_10(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: Int, a3: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1, a2, address(a3))

private fun abiISpeechLexicon_11(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: Int, a3: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1, a2, address(a3))

private fun abiISpeechLexicon_12(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: Int, a3: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1, a2, address(a3))

private fun abiISpeechLexicon_13(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: Int, a3: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1, a2, address(a3))

private fun abiISpeechLexicon_14(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class ISpeechLexicon(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_GenerationId(GenerationId: CPointer<*>?): Int = checkHresult(abiISpeechLexicon_7(ptr, GenerationId))
    fun get_GenerationId(GenerationId: CValuesRef<*>?): Int = memScoped { get_GenerationId(GenerationId?.getPointer(this)) }
    fun GetWords(Flags: Int, GenerationID: CPointer<*>?, Words: CPointer<*>?): Int = checkHresult(abiISpeechLexicon_8(ptr, Flags, GenerationID, Words))
    fun GetWords(Flags: Int, GenerationID: CValuesRef<*>?, Words: CValuesRef<*>?): Int = memScoped { GetWords(Flags, GenerationID?.getPointer(this), Words?.getPointer(this)) }
    fun AddPronunciation(bstrWord: CPointer<*>?, LangId: Int, PartOfSpeech: Int, bstrPronunciation: CPointer<*>?): Int = checkHresult(abiISpeechLexicon_9(ptr, bstrWord, LangId, PartOfSpeech, bstrPronunciation))
    fun AddPronunciation(bstrWord: CValuesRef<*>?, LangId: Int, PartOfSpeech: Int, bstrPronunciation: CValuesRef<*>?): Int = memScoped { AddPronunciation(bstrWord?.getPointer(this), LangId, PartOfSpeech, bstrPronunciation?.getPointer(this)) }
    fun AddPronunciationByPhoneIds(bstrWord: CPointer<*>?, LangId: Int, PartOfSpeech: Int, PhoneIds: CPointer<*>?): Int = checkHresult(abiISpeechLexicon_10(ptr, bstrWord, LangId, PartOfSpeech, PhoneIds))
    fun AddPronunciationByPhoneIds(bstrWord: CValuesRef<*>?, LangId: Int, PartOfSpeech: Int, PhoneIds: CValuesRef<*>?): Int = memScoped { AddPronunciationByPhoneIds(bstrWord?.getPointer(this), LangId, PartOfSpeech, PhoneIds?.getPointer(this)) }
    fun RemovePronunciation(bstrWord: CPointer<*>?, LangId: Int, PartOfSpeech: Int, bstrPronunciation: CPointer<*>?): Int = checkHresult(abiISpeechLexicon_11(ptr, bstrWord, LangId, PartOfSpeech, bstrPronunciation))
    fun RemovePronunciation(bstrWord: CValuesRef<*>?, LangId: Int, PartOfSpeech: Int, bstrPronunciation: CValuesRef<*>?): Int = memScoped { RemovePronunciation(bstrWord?.getPointer(this), LangId, PartOfSpeech, bstrPronunciation?.getPointer(this)) }
    fun RemovePronunciationByPhoneIds(bstrWord: CPointer<*>?, LangId: Int, PartOfSpeech: Int, PhoneIds: CPointer<*>?): Int = checkHresult(abiISpeechLexicon_12(ptr, bstrWord, LangId, PartOfSpeech, PhoneIds))
    fun RemovePronunciationByPhoneIds(bstrWord: CValuesRef<*>?, LangId: Int, PartOfSpeech: Int, PhoneIds: CValuesRef<*>?): Int = memScoped { RemovePronunciationByPhoneIds(bstrWord?.getPointer(this), LangId, PartOfSpeech, PhoneIds?.getPointer(this)) }
    fun GetPronunciations(bstrWord: CPointer<*>?, LangId: Int, TypeFlags: Int, ppPronunciations: CPointer<*>?): Int = checkHresult(abiISpeechLexicon_13(ptr, bstrWord, LangId, TypeFlags, ppPronunciations))
    fun GetPronunciations(bstrWord: CValuesRef<*>?, LangId: Int, TypeFlags: Int, ppPronunciations: CValuesRef<*>?): Int = memScoped { GetPronunciations(bstrWord?.getPointer(this), LangId, TypeFlags, ppPronunciations?.getPointer(this)) }
    fun GetGenerationChange(GenerationID: CPointer<*>?, ppWords: CPointer<*>?): Int = checkHresult(abiISpeechLexicon_14(ptr, GenerationID, ppWords))
    fun GetGenerationChange(GenerationID: CValuesRef<*>?, ppWords: CValuesRef<*>?): Int = memScoped { GetGenerationChange(GenerationID?.getPointer(this), ppWords?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3da7627au, 0xc7aeu, 0x4b23u, 0x8708638c50362c25uL)
    }
}

interface ISpeechLexiconImpl : windows.win32.system.com.IDispatchImpl {
    fun get_GenerationId(GenerationId: COpaquePointer?): Int
    fun GetWords(Flags: Int, GenerationID: COpaquePointer?, Words: COpaquePointer?): Int
    fun AddPronunciation(bstrWord: COpaquePointer?, LangId: Int, PartOfSpeech: Int, bstrPronunciation: COpaquePointer?): Int
    fun AddPronunciationByPhoneIds(bstrWord: COpaquePointer?, LangId: Int, PartOfSpeech: Int, PhoneIds: COpaquePointer?): Int
    fun RemovePronunciation(bstrWord: COpaquePointer?, LangId: Int, PartOfSpeech: Int, bstrPronunciation: COpaquePointer?): Int
    fun RemovePronunciationByPhoneIds(bstrWord: COpaquePointer?, LangId: Int, PartOfSpeech: Int, PhoneIds: COpaquePointer?): Int
    fun GetPronunciations(bstrWord: COpaquePointer?, LangId: Int, TypeFlags: Int, ppPronunciations: COpaquePointer?): Int
    fun GetGenerationChange(GenerationID: COpaquePointer?, ppWords: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3da7627au, 0xc7aeu, 0x4b23u, 0x8708638c50362c25uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3da7627au, 0xc7aeu, 0x4b23u, 0x8708638c50362c25uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechLexiconImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISpeechLexiconImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISpeechLexiconImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISpeechLexiconImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechLexiconImpl).get_GenerationId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ISpeechLexiconImpl).GetWords(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as ISpeechLexiconImpl).AddPronunciation(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as ISpeechLexiconImpl).AddPronunciationByPhoneIds(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as ISpeechLexiconImpl).RemovePronunciation(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as ISpeechLexiconImpl).RemovePronunciationByPhoneIds(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as ISpeechLexiconImpl).GetPronunciations(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISpeechLexiconImpl).GetGenerationChange(a0, a1) } },
            ))
        }
    }
}

private fun abiISpeechLexiconPronunciation_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechLexiconPronunciation_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechLexiconPronunciation_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechLexiconPronunciation_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechLexiconPronunciation_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ISpeechLexiconPronunciation(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Type(LexiconType: CPointer<*>?): Int = checkHresult(abiISpeechLexiconPronunciation_7(ptr, LexiconType))
    fun get_Type(LexiconType: CValuesRef<*>?): Int = memScoped { get_Type(LexiconType?.getPointer(this)) }
    fun get_LangId(LangId: CPointer<*>?): Int = checkHresult(abiISpeechLexiconPronunciation_8(ptr, LangId))
    fun get_LangId(LangId: CValuesRef<*>?): Int = memScoped { get_LangId(LangId?.getPointer(this)) }
    fun get_PartOfSpeech(PartOfSpeech: CPointer<*>?): Int = checkHresult(abiISpeechLexiconPronunciation_9(ptr, PartOfSpeech))
    fun get_PartOfSpeech(PartOfSpeech: CValuesRef<*>?): Int = memScoped { get_PartOfSpeech(PartOfSpeech?.getPointer(this)) }
    fun get_PhoneIds(PhoneIds: CPointer<*>?): Int = checkHresult(abiISpeechLexiconPronunciation_10(ptr, PhoneIds))
    fun get_PhoneIds(PhoneIds: CValuesRef<*>?): Int = memScoped { get_PhoneIds(PhoneIds?.getPointer(this)) }
    fun get_Symbolic(Symbolic: CPointer<*>?): Int = checkHresult(abiISpeechLexiconPronunciation_11(ptr, Symbolic))
    fun get_Symbolic(Symbolic: CValuesRef<*>?): Int = memScoped { get_Symbolic(Symbolic?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x95252c5du, 0x9e43u, 0x4f4au, 0x989948ee73352f9fuL)
    }
}

interface ISpeechLexiconPronunciationImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Type(LexiconType: COpaquePointer?): Int
    fun get_LangId(LangId: COpaquePointer?): Int
    fun get_PartOfSpeech(PartOfSpeech: COpaquePointer?): Int
    fun get_PhoneIds(PhoneIds: COpaquePointer?): Int
    fun get_Symbolic(Symbolic: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x95252c5du, 0x9e43u, 0x4f4au, 0x989948ee73352f9fuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x95252c5du, 0x9e43u, 0x4f4au, 0x989948ee73352f9fuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechLexiconPronunciationImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISpeechLexiconPronunciationImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISpeechLexiconPronunciationImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISpeechLexiconPronunciationImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechLexiconPronunciationImpl).get_Type(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechLexiconPronunciationImpl).get_LangId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechLexiconPronunciationImpl).get_PartOfSpeech(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechLexiconPronunciationImpl).get_PhoneIds(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechLexiconPronunciationImpl).get_Symbolic(a0) } },
            ))
        }
    }
}

private fun abiISpeechLexiconPronunciations_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechLexiconPronunciations_8(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiISpeechLexiconPronunciations_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ISpeechLexiconPronunciations(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Count(Count: CPointer<*>?): Int = checkHresult(abiISpeechLexiconPronunciations_7(ptr, Count))
    fun get_Count(Count: CValuesRef<*>?): Int = memScoped { get_Count(Count?.getPointer(this)) }
    fun Item(Index: Int, Pronunciation: CPointer<*>?): Int = checkHresult(abiISpeechLexiconPronunciations_8(ptr, Index, Pronunciation))
    fun Item(Index: Int, Pronunciation: CValuesRef<*>?): Int = memScoped { Item(Index, Pronunciation?.getPointer(this)) }
    fun get__NewEnum(EnumVARIANT: CPointer<*>?): Int = checkHresult(abiISpeechLexiconPronunciations_9(ptr, EnumVARIANT))
    fun get__NewEnum(EnumVARIANT: CValuesRef<*>?): Int = memScoped { get__NewEnum(EnumVARIANT?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x72829128u, 0x5682u, 0x4704u, 0xa0d43e2bb6f2ead3uL)
    }
}

interface ISpeechLexiconPronunciationsImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Count(Count: COpaquePointer?): Int
    fun Item(Index: Int, Pronunciation: COpaquePointer?): Int
    fun get__NewEnum(EnumVARIANT: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x72829128u, 0x5682u, 0x4704u, 0xa0d43e2bb6f2ead3uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x72829128u, 0x5682u, 0x4704u, 0xa0d43e2bb6f2ead3uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechLexiconPronunciationsImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISpeechLexiconPronunciationsImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISpeechLexiconPronunciationsImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISpeechLexiconPronunciationsImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechLexiconPronunciationsImpl).get_Count(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ISpeechLexiconPronunciationsImpl).Item(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechLexiconPronunciationsImpl).get__NewEnum(a0) } },
            ))
        }
    }
}

private fun abiISpeechLexiconWord_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechLexiconWord_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechLexiconWord_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechLexiconWord_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ISpeechLexiconWord(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_LangId(LangId: CPointer<*>?): Int = checkHresult(abiISpeechLexiconWord_7(ptr, LangId))
    fun get_LangId(LangId: CValuesRef<*>?): Int = memScoped { get_LangId(LangId?.getPointer(this)) }
    fun get_Type(WordType: CPointer<*>?): Int = checkHresult(abiISpeechLexiconWord_8(ptr, WordType))
    fun get_Type(WordType: CValuesRef<*>?): Int = memScoped { get_Type(WordType?.getPointer(this)) }
    fun get_Word(Word: CPointer<*>?): Int = checkHresult(abiISpeechLexiconWord_9(ptr, Word))
    fun get_Word(Word: CValuesRef<*>?): Int = memScoped { get_Word(Word?.getPointer(this)) }
    fun get_Pronunciations(Pronunciations: CPointer<*>?): Int = checkHresult(abiISpeechLexiconWord_10(ptr, Pronunciations))
    fun get_Pronunciations(Pronunciations: CValuesRef<*>?): Int = memScoped { get_Pronunciations(Pronunciations?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4e5b933cu, 0xc9beu, 0x48edu, 0x88421ee51bb1d4ffuL)
    }
}

interface ISpeechLexiconWordImpl : windows.win32.system.com.IDispatchImpl {
    fun get_LangId(LangId: COpaquePointer?): Int
    fun get_Type(WordType: COpaquePointer?): Int
    fun get_Word(Word: COpaquePointer?): Int
    fun get_Pronunciations(Pronunciations: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4e5b933cu, 0xc9beu, 0x48edu, 0x88421ee51bb1d4ffuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x4e5b933cu, 0xc9beu, 0x48edu, 0x88421ee51bb1d4ffuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechLexiconWordImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISpeechLexiconWordImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISpeechLexiconWordImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISpeechLexiconWordImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechLexiconWordImpl).get_LangId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechLexiconWordImpl).get_Type(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechLexiconWordImpl).get_Word(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechLexiconWordImpl).get_Pronunciations(a0) } },
            ))
        }
    }
}

private fun abiISpeechLexiconWords_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechLexiconWords_8(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiISpeechLexiconWords_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ISpeechLexiconWords(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Count(Count: CPointer<*>?): Int = checkHresult(abiISpeechLexiconWords_7(ptr, Count))
    fun get_Count(Count: CValuesRef<*>?): Int = memScoped { get_Count(Count?.getPointer(this)) }
    fun Item(Index: Int, Word: CPointer<*>?): Int = checkHresult(abiISpeechLexiconWords_8(ptr, Index, Word))
    fun Item(Index: Int, Word: CValuesRef<*>?): Int = memScoped { Item(Index, Word?.getPointer(this)) }
    fun get__NewEnum(EnumVARIANT: CPointer<*>?): Int = checkHresult(abiISpeechLexiconWords_9(ptr, EnumVARIANT))
    fun get__NewEnum(EnumVARIANT: CValuesRef<*>?): Int = memScoped { get__NewEnum(EnumVARIANT?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8d199862u, 0x415eu, 0x47d5u, 0xac4ffaa608b424e6uL)
    }
}

interface ISpeechLexiconWordsImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Count(Count: COpaquePointer?): Int
    fun Item(Index: Int, Word: COpaquePointer?): Int
    fun get__NewEnum(EnumVARIANT: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8d199862u, 0x415eu, 0x47d5u, 0xac4ffaa608b424e6uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x8d199862u, 0x415eu, 0x47d5u, 0xac4ffaa608b424e6uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechLexiconWordsImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISpeechLexiconWordsImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISpeechLexiconWordsImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISpeechLexiconWordsImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechLexiconWordsImpl).get_Count(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ISpeechLexiconWordsImpl).Item(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechLexiconWordsImpl).get__NewEnum(a0) } },
            ))
        }
    }
}

private fun abiISpeechMMSysAudio_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechMMSysAudio_22(self: COpaquePointer?, a0: Int): Int = method(self, 22).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiISpeechMMSysAudio_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechMMSysAudio_24(self: COpaquePointer?, a0: Int): Int = method(self, 24).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiISpeechMMSysAudio_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ISpeechMMSysAudio(ptr: COpaquePointer) : ISpeechAudio(ptr) {
    fun get_DeviceId(DeviceId: CPointer<*>?): Int = checkHresult(abiISpeechMMSysAudio_21(ptr, DeviceId))
    fun get_DeviceId(DeviceId: CValuesRef<*>?): Int = memScoped { get_DeviceId(DeviceId?.getPointer(this)) }
    fun put_DeviceId(DeviceId: Int): Int = checkHresult(abiISpeechMMSysAudio_22(ptr, DeviceId))
    fun get_LineId(LineId: CPointer<*>?): Int = checkHresult(abiISpeechMMSysAudio_23(ptr, LineId))
    fun get_LineId(LineId: CValuesRef<*>?): Int = memScoped { get_LineId(LineId?.getPointer(this)) }
    fun put_LineId(LineId: Int): Int = checkHresult(abiISpeechMMSysAudio_24(ptr, LineId))
    fun get_MMHandle(Handle: CPointer<*>?): Int = checkHresult(abiISpeechMMSysAudio_25(ptr, Handle))
    fun get_MMHandle(Handle: CValuesRef<*>?): Int = memScoped { get_MMHandle(Handle?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3c76af6du, 0x1fd7u, 0x4831u, 0x81d13b71d5a13c44uL)
    }
}

interface ISpeechMMSysAudioImpl : ISpeechAudioImpl {
    fun get_DeviceId(DeviceId: COpaquePointer?): Int
    fun put_DeviceId(DeviceId: Int): Int
    fun get_LineId(LineId: COpaquePointer?): Int
    fun put_LineId(LineId: Int): Int
    fun get_MMHandle(Handle: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3c76af6du, 0x1fd7u, 0x4831u, 0x81d13b71d5a13c44uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3c76af6du, 0x1fd7u, 0x4831u, 0x81d13b71d5a13c44uL), guidOf(0xcff8e175u, 0x19eu, 0x11d3u, 0xa08e00c04f8ef9b5uL), guidOf(0x6450336fu, 0x7d49u, 0x4cedu, 0x809749d6dee37294uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechMMSysAudioImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISpeechMMSysAudioImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISpeechMMSysAudioImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISpeechMMSysAudioImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechMMSysAudioImpl).get_Format(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechMMSysAudioImpl).putref_Format(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as ISpeechMMSysAudioImpl).Read(a0, a1, a2) } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechMMSysAudioImpl).get_Status(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechMMSysAudioImpl).get_BufferInfo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechMMSysAudioImpl).get_DefaultFormat(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechMMSysAudioImpl).get_Volume(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ISpeechMMSysAudioImpl).put_Volume(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechMMSysAudioImpl).get_BufferNotifySize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ISpeechMMSysAudioImpl).put_BufferNotifySize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechMMSysAudioImpl).get_EventHandle(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ISpeechMMSysAudioImpl).SetState(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechMMSysAudioImpl).get_DeviceId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ISpeechMMSysAudioImpl).put_DeviceId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechMMSysAudioImpl).get_LineId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ISpeechMMSysAudioImpl).put_LineId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechMMSysAudioImpl).get_MMHandle(a0) } },
            ))
        }
    }
}

private fun abiISpeechMemoryStream_12(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiISpeechMemoryStream_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ISpeechMemoryStream(ptr: COpaquePointer) : ISpeechBaseStream(ptr) {
    fun SetData(Data: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiISpeechMemoryStream_12(ptr, Data))
    fun GetData(pData: CPointer<*>?): Int = checkHresult(abiISpeechMemoryStream_13(ptr, pData))
    fun GetData(pData: CValuesRef<*>?): Int = memScoped { GetData(pData?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xeeb14b68u, 0x808bu, 0x4abeu, 0xa5eab51da7588008uL)
    }
}

interface ISpeechMemoryStreamImpl : ISpeechBaseStreamImpl {
    fun GetData(pData: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xeeb14b68u, 0x808bu, 0x4abeu, 0xa5eab51da7588008uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xeeb14b68u, 0x808bu, 0x4abeu, 0xa5eab51da7588008uL), guidOf(0x6450336fu, 0x7d49u, 0x4cedu, 0x809749d6dee37294uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechMemoryStreamImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISpeechMemoryStreamImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISpeechMemoryStreamImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISpeechMemoryStreamImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechMemoryStreamImpl).get_Format(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechMemoryStreamImpl).putref_Format(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as ISpeechMemoryStreamImpl).Read(a0, a1, a2) } },
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechMemoryStreamImpl).GetData(a0) } },
            ))
        }
    }
}

private fun abiISpeechObjectToken_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechObjectToken_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechObjectToken_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechObjectToken_10(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiISpeechObjectToken_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Short): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt())

private fun abiISpeechObjectToken_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISpeechObjectToken_13(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiISpeechObjectToken_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechObjectToken_15(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: Int, a4: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), a3, address(a4))

private fun abiISpeechObjectToken_16(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Short): Int = method(self, 16).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt())

private fun abiISpeechObjectToken_17(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiISpeechObjectToken_18(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2), address(a3), address(a4))

private fun abiISpeechObjectToken_19(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class ISpeechObjectToken(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Id(ObjectId: CPointer<*>?): Int = checkHresult(abiISpeechObjectToken_7(ptr, ObjectId))
    fun get_Id(ObjectId: CValuesRef<*>?): Int = memScoped { get_Id(ObjectId?.getPointer(this)) }
    fun get_DataKey(DataKey: CPointer<*>?): Int = checkHresult(abiISpeechObjectToken_8(ptr, DataKey))
    fun get_DataKey(DataKey: CValuesRef<*>?): Int = memScoped { get_DataKey(DataKey?.getPointer(this)) }
    fun get_Category(Category: CPointer<*>?): Int = checkHresult(abiISpeechObjectToken_9(ptr, Category))
    fun get_Category(Category: CValuesRef<*>?): Int = memScoped { get_Category(Category?.getPointer(this)) }
    fun GetDescription(Locale: Int, Description: CPointer<*>?): Int = checkHresult(abiISpeechObjectToken_10(ptr, Locale, Description))
    fun GetDescription(Locale: Int, Description: CValuesRef<*>?): Int = memScoped { GetDescription(Locale, Description?.getPointer(this)) }
    fun SetId(Id: CPointer<*>?, CategoryID: CPointer<*>?, CreateIfNotExist: Short): Int = checkHresult(abiISpeechObjectToken_11(ptr, Id, CategoryID, CreateIfNotExist))
    fun SetId(Id: CValuesRef<*>?, CategoryID: CValuesRef<*>?, CreateIfNotExist: Short): Int = memScoped { SetId(Id?.getPointer(this), CategoryID?.getPointer(this), CreateIfNotExist) }
    fun GetAttribute(AttributeName: CPointer<*>?, AttributeValue: CPointer<*>?): Int = checkHresult(abiISpeechObjectToken_12(ptr, AttributeName, AttributeValue))
    fun GetAttribute(AttributeName: CValuesRef<*>?, AttributeValue: CValuesRef<*>?): Int = memScoped { GetAttribute(AttributeName?.getPointer(this), AttributeValue?.getPointer(this)) }
    fun CreateInstance(pUnkOuter: CPointer<*>?, ClsContext: UInt, Object: CPointer<*>?): Int = checkHresult(abiISpeechObjectToken_13(ptr, pUnkOuter, ClsContext, Object))
    fun CreateInstance(pUnkOuter: CValuesRef<*>?, ClsContext: UInt, Object: CValuesRef<*>?): Int = memScoped { CreateInstance(pUnkOuter?.getPointer(this), ClsContext, Object?.getPointer(this)) }
    fun Remove(ObjectStorageCLSID: CPointer<*>?): Int = checkHresult(abiISpeechObjectToken_14(ptr, ObjectStorageCLSID))
    fun Remove(ObjectStorageCLSID: CValuesRef<*>?): Int = memScoped { Remove(ObjectStorageCLSID?.getPointer(this)) }
    fun GetStorageFileName(ObjectStorageCLSID: CPointer<*>?, KeyName: CPointer<*>?, FileName: CPointer<*>?, Folder: Int, FilePath: CPointer<*>?): Int = checkHresult(abiISpeechObjectToken_15(ptr, ObjectStorageCLSID, KeyName, FileName, Folder, FilePath))
    fun GetStorageFileName(ObjectStorageCLSID: CValuesRef<*>?, KeyName: CValuesRef<*>?, FileName: CValuesRef<*>?, Folder: Int, FilePath: CValuesRef<*>?): Int = memScoped { GetStorageFileName(ObjectStorageCLSID?.getPointer(this), KeyName?.getPointer(this), FileName?.getPointer(this), Folder, FilePath?.getPointer(this)) }
    fun RemoveStorageFileName(ObjectStorageCLSID: CPointer<*>?, KeyName: CPointer<*>?, DeleteFile: Short): Int = checkHresult(abiISpeechObjectToken_16(ptr, ObjectStorageCLSID, KeyName, DeleteFile))
    fun RemoveStorageFileName(ObjectStorageCLSID: CValuesRef<*>?, KeyName: CValuesRef<*>?, DeleteFile: Short): Int = memScoped { RemoveStorageFileName(ObjectStorageCLSID?.getPointer(this), KeyName?.getPointer(this), DeleteFile) }
    fun IsUISupported(TypeOfUI: CPointer<*>?, ExtraData: CPointer<*>?, Object: CPointer<*>?, Supported: CPointer<*>?): Int = checkHresult(abiISpeechObjectToken_17(ptr, TypeOfUI, ExtraData, Object, Supported))
    fun IsUISupported(TypeOfUI: CValuesRef<*>?, ExtraData: CValuesRef<*>?, Object: CValuesRef<*>?, Supported: CValuesRef<*>?): Int = memScoped { IsUISupported(TypeOfUI?.getPointer(this), ExtraData?.getPointer(this), Object?.getPointer(this), Supported?.getPointer(this)) }
    fun DisplayUI(hWnd: Int, Title: CPointer<*>?, TypeOfUI: CPointer<*>?, ExtraData: CPointer<*>?, Object: CPointer<*>?): Int = checkHresult(abiISpeechObjectToken_18(ptr, hWnd, Title, TypeOfUI, ExtraData, Object))
    fun DisplayUI(hWnd: Int, Title: CValuesRef<*>?, TypeOfUI: CValuesRef<*>?, ExtraData: CValuesRef<*>?, Object: CValuesRef<*>?): Int = memScoped { DisplayUI(hWnd, Title?.getPointer(this), TypeOfUI?.getPointer(this), ExtraData?.getPointer(this), Object?.getPointer(this)) }
    fun MatchesAttributes(Attributes: CPointer<*>?, Matches: CPointer<*>?): Int = checkHresult(abiISpeechObjectToken_19(ptr, Attributes, Matches))
    fun MatchesAttributes(Attributes: CValuesRef<*>?, Matches: CValuesRef<*>?): Int = memScoped { MatchesAttributes(Attributes?.getPointer(this), Matches?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc74a3adcu, 0xb727u, 0x4500u, 0xa84ab526721c8b8cuL)
    }
}

interface ISpeechObjectTokenImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Id(ObjectId: COpaquePointer?): Int
    fun get_DataKey(DataKey: COpaquePointer?): Int
    fun get_Category(Category: COpaquePointer?): Int
    fun GetDescription(Locale: Int, Description: COpaquePointer?): Int
    fun SetId(Id: COpaquePointer?, CategoryID: COpaquePointer?, CreateIfNotExist: Short): Int
    fun GetAttribute(AttributeName: COpaquePointer?, AttributeValue: COpaquePointer?): Int
    fun CreateInstance(pUnkOuter: COpaquePointer?, ClsContext: UInt, Object: COpaquePointer?): Int
    fun Remove(ObjectStorageCLSID: COpaquePointer?): Int
    fun GetStorageFileName(ObjectStorageCLSID: COpaquePointer?, KeyName: COpaquePointer?, FileName: COpaquePointer?, Folder: Int, FilePath: COpaquePointer?): Int
    fun RemoveStorageFileName(ObjectStorageCLSID: COpaquePointer?, KeyName: COpaquePointer?, DeleteFile: Short): Int
    fun IsUISupported(TypeOfUI: COpaquePointer?, ExtraData: COpaquePointer?, Object: COpaquePointer?, Supported: COpaquePointer?): Int
    fun DisplayUI(hWnd: Int, Title: COpaquePointer?, TypeOfUI: COpaquePointer?, ExtraData: COpaquePointer?, Object: COpaquePointer?): Int
    fun MatchesAttributes(Attributes: COpaquePointer?, Matches: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc74a3adcu, 0xb727u, 0x4500u, 0xa84ab526721c8b8cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc74a3adcu, 0xb727u, 0x4500u, 0xa84ab526721c8b8cuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechObjectTokenImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISpeechObjectTokenImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISpeechObjectTokenImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISpeechObjectTokenImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechObjectTokenImpl).get_Id(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechObjectTokenImpl).get_DataKey(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechObjectTokenImpl).get_Category(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ISpeechObjectTokenImpl).GetDescription(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Short -> implemented(self) { (it as ISpeechObjectTokenImpl).SetId(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISpeechObjectTokenImpl).GetAttribute(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISpeechObjectTokenImpl).CreateInstance(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechObjectTokenImpl).Remove(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: Int, a4: COpaquePointer? -> implemented(self) { (it as ISpeechObjectTokenImpl).GetStorageFileName(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Short -> implemented(self) { (it as ISpeechObjectTokenImpl).RemoveStorageFileName(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ISpeechObjectTokenImpl).IsUISupported(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ISpeechObjectTokenImpl).DisplayUI(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISpeechObjectTokenImpl).MatchesAttributes(a0, a1) } },
            ))
        }
    }
}

private fun abiISpeechObjectTokenCategory_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechObjectTokenCategory_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechObjectTokenCategory_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechObjectTokenCategory_10(self: COpaquePointer?, a0: CPointer<*>?, a1: Short): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiISpeechObjectTokenCategory_11(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiISpeechObjectTokenCategory_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

open class ISpeechObjectTokenCategory(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Id(Id: CPointer<*>?): Int = checkHresult(abiISpeechObjectTokenCategory_7(ptr, Id))
    fun get_Id(Id: CValuesRef<*>?): Int = memScoped { get_Id(Id?.getPointer(this)) }
    fun put_Default(TokenId: CPointer<*>?): Int = checkHresult(abiISpeechObjectTokenCategory_8(ptr, TokenId))
    fun put_Default(TokenId: CValuesRef<*>?): Int = memScoped { put_Default(TokenId?.getPointer(this)) }
    fun get_Default(TokenId: CPointer<*>?): Int = checkHresult(abiISpeechObjectTokenCategory_9(ptr, TokenId))
    fun get_Default(TokenId: CValuesRef<*>?): Int = memScoped { get_Default(TokenId?.getPointer(this)) }
    fun SetId(Id: CPointer<*>?, CreateIfNotExist: Short): Int = checkHresult(abiISpeechObjectTokenCategory_10(ptr, Id, CreateIfNotExist))
    fun SetId(Id: CValuesRef<*>?, CreateIfNotExist: Short): Int = memScoped { SetId(Id?.getPointer(this), CreateIfNotExist) }
    fun GetDataKey(Location: Int, DataKey: CPointer<*>?): Int = checkHresult(abiISpeechObjectTokenCategory_11(ptr, Location, DataKey))
    fun GetDataKey(Location: Int, DataKey: CValuesRef<*>?): Int = memScoped { GetDataKey(Location, DataKey?.getPointer(this)) }
    fun EnumerateTokens(RequiredAttributes: CPointer<*>?, OptionalAttributes: CPointer<*>?, Tokens: CPointer<*>?): Int = checkHresult(abiISpeechObjectTokenCategory_12(ptr, RequiredAttributes, OptionalAttributes, Tokens))
    fun EnumerateTokens(RequiredAttributes: CValuesRef<*>?, OptionalAttributes: CValuesRef<*>?, Tokens: CValuesRef<*>?): Int = memScoped { EnumerateTokens(RequiredAttributes?.getPointer(this), OptionalAttributes?.getPointer(this), Tokens?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xca7eac50u, 0x2d01u, 0x4145u, 0x86d45ae7d70f4469uL)
    }
}

interface ISpeechObjectTokenCategoryImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Id(Id: COpaquePointer?): Int
    fun put_Default(TokenId: COpaquePointer?): Int
    fun get_Default(TokenId: COpaquePointer?): Int
    fun SetId(Id: COpaquePointer?, CreateIfNotExist: Short): Int
    fun GetDataKey(Location: Int, DataKey: COpaquePointer?): Int
    fun EnumerateTokens(RequiredAttributes: COpaquePointer?, OptionalAttributes: COpaquePointer?, Tokens: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xca7eac50u, 0x2d01u, 0x4145u, 0x86d45ae7d70f4469uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xca7eac50u, 0x2d01u, 0x4145u, 0x86d45ae7d70f4469uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechObjectTokenCategoryImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISpeechObjectTokenCategoryImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISpeechObjectTokenCategoryImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISpeechObjectTokenCategoryImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechObjectTokenCategoryImpl).get_Id(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechObjectTokenCategoryImpl).put_Default(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechObjectTokenCategoryImpl).get_Default(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Short -> implemented(self) { (it as ISpeechObjectTokenCategoryImpl).SetId(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ISpeechObjectTokenCategoryImpl).GetDataKey(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ISpeechObjectTokenCategoryImpl).EnumerateTokens(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiISpeechObjectTokens_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechObjectTokens_8(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiISpeechObjectTokens_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ISpeechObjectTokens(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Count(Count: CPointer<*>?): Int = checkHresult(abiISpeechObjectTokens_7(ptr, Count))
    fun get_Count(Count: CValuesRef<*>?): Int = memScoped { get_Count(Count?.getPointer(this)) }
    fun Item(Index: Int, Token: CPointer<*>?): Int = checkHresult(abiISpeechObjectTokens_8(ptr, Index, Token))
    fun Item(Index: Int, Token: CValuesRef<*>?): Int = memScoped { Item(Index, Token?.getPointer(this)) }
    fun get__NewEnum(ppEnumVARIANT: CPointer<*>?): Int = checkHresult(abiISpeechObjectTokens_9(ptr, ppEnumVARIANT))
    fun get__NewEnum(ppEnumVARIANT: CValuesRef<*>?): Int = memScoped { get__NewEnum(ppEnumVARIANT?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9285b776u, 0x2e7bu, 0x4bc0u, 0xb53e580eb6fa967fuL)
    }
}

interface ISpeechObjectTokensImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Count(Count: COpaquePointer?): Int
    fun Item(Index: Int, Token: COpaquePointer?): Int
    fun get__NewEnum(ppEnumVARIANT: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9285b776u, 0x2e7bu, 0x4bc0u, 0xb53e580eb6fa967fuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x9285b776u, 0x2e7bu, 0x4bc0u, 0xb53e580eb6fa967fuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechObjectTokensImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISpeechObjectTokensImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISpeechObjectTokensImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISpeechObjectTokensImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechObjectTokensImpl).get_Count(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ISpeechObjectTokensImpl).Item(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechObjectTokensImpl).get__NewEnum(a0) } },
            ))
        }
    }
}

private fun abiISpeechPhoneConverter_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechPhoneConverter_8(self: COpaquePointer?, a0: Int): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiISpeechPhoneConverter_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISpeechPhoneConverter_10(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>, a1: CPointer<*>?): Int = memScoped { method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a1)) }

open class ISpeechPhoneConverter(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_LanguageId(LanguageId: CPointer<*>?): Int = checkHresult(abiISpeechPhoneConverter_7(ptr, LanguageId))
    fun get_LanguageId(LanguageId: CValuesRef<*>?): Int = memScoped { get_LanguageId(LanguageId?.getPointer(this)) }
    fun put_LanguageId(LanguageId: Int): Int = checkHresult(abiISpeechPhoneConverter_8(ptr, LanguageId))
    fun PhoneToId(Phonemes: CPointer<*>?, IdArray: CPointer<*>?): Int = checkHresult(abiISpeechPhoneConverter_9(ptr, Phonemes, IdArray))
    fun PhoneToId(Phonemes: CValuesRef<*>?, IdArray: CValuesRef<*>?): Int = memScoped { PhoneToId(Phonemes?.getPointer(this), IdArray?.getPointer(this)) }
    fun IdToPhone(IdArray: CValue<windows.win32.system.variant.VARIANT>, Phonemes: CPointer<*>?): Int = checkHresult(abiISpeechPhoneConverter_10(ptr, IdArray, Phonemes))
    fun IdToPhone(IdArray: CValue<windows.win32.system.variant.VARIANT>, Phonemes: CValuesRef<*>?): Int = memScoped { IdToPhone(IdArray, Phonemes?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc3e4f353u, 0x433fu, 0x43d6u, 0x89a16a62a7054c3duL)
    }
}

interface ISpeechPhoneConverterImpl : windows.win32.system.com.IDispatchImpl {
    fun get_LanguageId(LanguageId: COpaquePointer?): Int
    fun put_LanguageId(LanguageId: Int): Int
    fun PhoneToId(Phonemes: COpaquePointer?, IdArray: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc3e4f353u, 0x433fu, 0x43d6u, 0x89a16a62a7054c3duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc3e4f353u, 0x433fu, 0x43d6u, 0x89a16a62a7054c3duL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechPhoneConverterImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISpeechPhoneConverterImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISpeechPhoneConverterImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISpeechPhoneConverterImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechPhoneConverterImpl).get_LanguageId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ISpeechPhoneConverterImpl).put_LanguageId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISpeechPhoneConverterImpl).PhoneToId(a0, a1) } },
                null,
            ))
        }
    }
}

private fun abiISpeechPhraseAlternate_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechPhraseAlternate_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechPhraseAlternate_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechPhraseAlternate_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechPhraseAlternate_11(self: COpaquePointer?): Int = method(self, 11).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class ISpeechPhraseAlternate(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_RecoResult(RecoResult: CPointer<*>?): Int = checkHresult(abiISpeechPhraseAlternate_7(ptr, RecoResult))
    fun get_RecoResult(RecoResult: CValuesRef<*>?): Int = memScoped { get_RecoResult(RecoResult?.getPointer(this)) }
    fun get_StartElementInResult(StartElement: CPointer<*>?): Int = checkHresult(abiISpeechPhraseAlternate_8(ptr, StartElement))
    fun get_StartElementInResult(StartElement: CValuesRef<*>?): Int = memScoped { get_StartElementInResult(StartElement?.getPointer(this)) }
    fun get_NumberOfElementsInResult(NumberOfElements: CPointer<*>?): Int = checkHresult(abiISpeechPhraseAlternate_9(ptr, NumberOfElements))
    fun get_NumberOfElementsInResult(NumberOfElements: CValuesRef<*>?): Int = memScoped { get_NumberOfElementsInResult(NumberOfElements?.getPointer(this)) }
    fun get_PhraseInfo(PhraseInfo: CPointer<*>?): Int = checkHresult(abiISpeechPhraseAlternate_10(ptr, PhraseInfo))
    fun get_PhraseInfo(PhraseInfo: CValuesRef<*>?): Int = memScoped { get_PhraseInfo(PhraseInfo?.getPointer(this)) }
    fun Commit(): Int = checkHresult(abiISpeechPhraseAlternate_11(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x27864a2au, 0x2b9fu, 0x4cb8u, 0x92d30d2722fd1e73uL)
    }
}

interface ISpeechPhraseAlternateImpl : windows.win32.system.com.IDispatchImpl {
    fun get_RecoResult(RecoResult: COpaquePointer?): Int
    fun get_StartElementInResult(StartElement: COpaquePointer?): Int
    fun get_NumberOfElementsInResult(NumberOfElements: COpaquePointer?): Int
    fun get_PhraseInfo(PhraseInfo: COpaquePointer?): Int
    fun Commit(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x27864a2au, 0x2b9fu, 0x4cb8u, 0x92d30d2722fd1e73uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x27864a2au, 0x2b9fu, 0x4cb8u, 0x92d30d2722fd1e73uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechPhraseAlternateImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISpeechPhraseAlternateImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISpeechPhraseAlternateImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISpeechPhraseAlternateImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechPhraseAlternateImpl).get_RecoResult(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechPhraseAlternateImpl).get_StartElementInResult(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechPhraseAlternateImpl).get_NumberOfElementsInResult(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechPhraseAlternateImpl).get_PhraseInfo(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ISpeechPhraseAlternateImpl).Commit() } },
            ))
        }
    }
}

private fun abiISpeechPhraseAlternates_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechPhraseAlternates_8(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiISpeechPhraseAlternates_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ISpeechPhraseAlternates(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Count(Count: CPointer<*>?): Int = checkHresult(abiISpeechPhraseAlternates_7(ptr, Count))
    fun get_Count(Count: CValuesRef<*>?): Int = memScoped { get_Count(Count?.getPointer(this)) }
    fun Item(Index: Int, PhraseAlternate: CPointer<*>?): Int = checkHresult(abiISpeechPhraseAlternates_8(ptr, Index, PhraseAlternate))
    fun Item(Index: Int, PhraseAlternate: CValuesRef<*>?): Int = memScoped { Item(Index, PhraseAlternate?.getPointer(this)) }
    fun get__NewEnum(EnumVARIANT: CPointer<*>?): Int = checkHresult(abiISpeechPhraseAlternates_9(ptr, EnumVARIANT))
    fun get__NewEnum(EnumVARIANT: CValuesRef<*>?): Int = memScoped { get__NewEnum(EnumVARIANT?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb238b6d5u, 0xf276u, 0x4c3du, 0xa6c12974801c3cc2uL)
    }
}

interface ISpeechPhraseAlternatesImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Count(Count: COpaquePointer?): Int
    fun Item(Index: Int, PhraseAlternate: COpaquePointer?): Int
    fun get__NewEnum(EnumVARIANT: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb238b6d5u, 0xf276u, 0x4c3du, 0xa6c12974801c3cc2uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb238b6d5u, 0xf276u, 0x4c3du, 0xa6c12974801c3cc2uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechPhraseAlternatesImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISpeechPhraseAlternatesImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISpeechPhraseAlternatesImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISpeechPhraseAlternatesImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechPhraseAlternatesImpl).get_Count(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ISpeechPhraseAlternatesImpl).Item(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechPhraseAlternatesImpl).get__NewEnum(a0) } },
            ))
        }
    }
}

private fun abiISpeechPhraseElement_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechPhraseElement_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechPhraseElement_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechPhraseElement_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechPhraseElement_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechPhraseElement_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechPhraseElement_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechPhraseElement_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechPhraseElement_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechPhraseElement_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechPhraseElement_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechPhraseElement_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechPhraseElement_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ISpeechPhraseElement(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_AudioTimeOffset(AudioTimeOffset: CPointer<*>?): Int = checkHresult(abiISpeechPhraseElement_7(ptr, AudioTimeOffset))
    fun get_AudioTimeOffset(AudioTimeOffset: CValuesRef<*>?): Int = memScoped { get_AudioTimeOffset(AudioTimeOffset?.getPointer(this)) }
    fun get_AudioSizeTime(AudioSizeTime: CPointer<*>?): Int = checkHresult(abiISpeechPhraseElement_8(ptr, AudioSizeTime))
    fun get_AudioSizeTime(AudioSizeTime: CValuesRef<*>?): Int = memScoped { get_AudioSizeTime(AudioSizeTime?.getPointer(this)) }
    fun get_AudioStreamOffset(AudioStreamOffset: CPointer<*>?): Int = checkHresult(abiISpeechPhraseElement_9(ptr, AudioStreamOffset))
    fun get_AudioStreamOffset(AudioStreamOffset: CValuesRef<*>?): Int = memScoped { get_AudioStreamOffset(AudioStreamOffset?.getPointer(this)) }
    fun get_AudioSizeBytes(AudioSizeBytes: CPointer<*>?): Int = checkHresult(abiISpeechPhraseElement_10(ptr, AudioSizeBytes))
    fun get_AudioSizeBytes(AudioSizeBytes: CValuesRef<*>?): Int = memScoped { get_AudioSizeBytes(AudioSizeBytes?.getPointer(this)) }
    fun get_RetainedStreamOffset(RetainedStreamOffset: CPointer<*>?): Int = checkHresult(abiISpeechPhraseElement_11(ptr, RetainedStreamOffset))
    fun get_RetainedStreamOffset(RetainedStreamOffset: CValuesRef<*>?): Int = memScoped { get_RetainedStreamOffset(RetainedStreamOffset?.getPointer(this)) }
    fun get_RetainedSizeBytes(RetainedSizeBytes: CPointer<*>?): Int = checkHresult(abiISpeechPhraseElement_12(ptr, RetainedSizeBytes))
    fun get_RetainedSizeBytes(RetainedSizeBytes: CValuesRef<*>?): Int = memScoped { get_RetainedSizeBytes(RetainedSizeBytes?.getPointer(this)) }
    fun get_DisplayText(DisplayText: CPointer<*>?): Int = checkHresult(abiISpeechPhraseElement_13(ptr, DisplayText))
    fun get_DisplayText(DisplayText: CValuesRef<*>?): Int = memScoped { get_DisplayText(DisplayText?.getPointer(this)) }
    fun get_LexicalForm(LexicalForm: CPointer<*>?): Int = checkHresult(abiISpeechPhraseElement_14(ptr, LexicalForm))
    fun get_LexicalForm(LexicalForm: CValuesRef<*>?): Int = memScoped { get_LexicalForm(LexicalForm?.getPointer(this)) }
    fun get_Pronunciation(Pronunciation: CPointer<*>?): Int = checkHresult(abiISpeechPhraseElement_15(ptr, Pronunciation))
    fun get_Pronunciation(Pronunciation: CValuesRef<*>?): Int = memScoped { get_Pronunciation(Pronunciation?.getPointer(this)) }
    fun get_DisplayAttributes(DisplayAttributes: CPointer<*>?): Int = checkHresult(abiISpeechPhraseElement_16(ptr, DisplayAttributes))
    fun get_DisplayAttributes(DisplayAttributes: CValuesRef<*>?): Int = memScoped { get_DisplayAttributes(DisplayAttributes?.getPointer(this)) }
    fun get_RequiredConfidence(RequiredConfidence: CPointer<*>?): Int = checkHresult(abiISpeechPhraseElement_17(ptr, RequiredConfidence))
    fun get_RequiredConfidence(RequiredConfidence: CValuesRef<*>?): Int = memScoped { get_RequiredConfidence(RequiredConfidence?.getPointer(this)) }
    fun get_ActualConfidence(ActualConfidence: CPointer<*>?): Int = checkHresult(abiISpeechPhraseElement_18(ptr, ActualConfidence))
    fun get_ActualConfidence(ActualConfidence: CValuesRef<*>?): Int = memScoped { get_ActualConfidence(ActualConfidence?.getPointer(this)) }
    fun get_EngineConfidence(EngineConfidence: CPointer<*>?): Int = checkHresult(abiISpeechPhraseElement_19(ptr, EngineConfidence))
    fun get_EngineConfidence(EngineConfidence: CValuesRef<*>?): Int = memScoped { get_EngineConfidence(EngineConfidence?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe6176f96u, 0xe373u, 0x4801u, 0xb2233b62c068c0b4uL)
    }
}

interface ISpeechPhraseElementImpl : windows.win32.system.com.IDispatchImpl {
    fun get_AudioTimeOffset(AudioTimeOffset: COpaquePointer?): Int
    fun get_AudioSizeTime(AudioSizeTime: COpaquePointer?): Int
    fun get_AudioStreamOffset(AudioStreamOffset: COpaquePointer?): Int
    fun get_AudioSizeBytes(AudioSizeBytes: COpaquePointer?): Int
    fun get_RetainedStreamOffset(RetainedStreamOffset: COpaquePointer?): Int
    fun get_RetainedSizeBytes(RetainedSizeBytes: COpaquePointer?): Int
    fun get_DisplayText(DisplayText: COpaquePointer?): Int
    fun get_LexicalForm(LexicalForm: COpaquePointer?): Int
    fun get_Pronunciation(Pronunciation: COpaquePointer?): Int
    fun get_DisplayAttributes(DisplayAttributes: COpaquePointer?): Int
    fun get_RequiredConfidence(RequiredConfidence: COpaquePointer?): Int
    fun get_ActualConfidence(ActualConfidence: COpaquePointer?): Int
    fun get_EngineConfidence(EngineConfidence: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe6176f96u, 0xe373u, 0x4801u, 0xb2233b62c068c0b4uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xe6176f96u, 0xe373u, 0x4801u, 0xb2233b62c068c0b4uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechPhraseElementImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISpeechPhraseElementImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISpeechPhraseElementImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISpeechPhraseElementImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechPhraseElementImpl).get_AudioTimeOffset(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechPhraseElementImpl).get_AudioSizeTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechPhraseElementImpl).get_AudioStreamOffset(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechPhraseElementImpl).get_AudioSizeBytes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechPhraseElementImpl).get_RetainedStreamOffset(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechPhraseElementImpl).get_RetainedSizeBytes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechPhraseElementImpl).get_DisplayText(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechPhraseElementImpl).get_LexicalForm(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechPhraseElementImpl).get_Pronunciation(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechPhraseElementImpl).get_DisplayAttributes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechPhraseElementImpl).get_RequiredConfidence(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechPhraseElementImpl).get_ActualConfidence(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechPhraseElementImpl).get_EngineConfidence(a0) } },
            ))
        }
    }
}

private fun abiISpeechPhraseElements_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechPhraseElements_8(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiISpeechPhraseElements_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ISpeechPhraseElements(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Count(Count: CPointer<*>?): Int = checkHresult(abiISpeechPhraseElements_7(ptr, Count))
    fun get_Count(Count: CValuesRef<*>?): Int = memScoped { get_Count(Count?.getPointer(this)) }
    fun Item(Index: Int, Element: CPointer<*>?): Int = checkHresult(abiISpeechPhraseElements_8(ptr, Index, Element))
    fun Item(Index: Int, Element: CValuesRef<*>?): Int = memScoped { Item(Index, Element?.getPointer(this)) }
    fun get__NewEnum(EnumVARIANT: CPointer<*>?): Int = checkHresult(abiISpeechPhraseElements_9(ptr, EnumVARIANT))
    fun get__NewEnum(EnumVARIANT: CValuesRef<*>?): Int = memScoped { get__NewEnum(EnumVARIANT?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x626b328u, 0x3478u, 0x467du, 0xa0b3d0853b93dda3uL)
    }
}

interface ISpeechPhraseElementsImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Count(Count: COpaquePointer?): Int
    fun Item(Index: Int, Element: COpaquePointer?): Int
    fun get__NewEnum(EnumVARIANT: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x626b328u, 0x3478u, 0x467du, 0xa0b3d0853b93dda3uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x626b328u, 0x3478u, 0x467du, 0xa0b3d0853b93dda3uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechPhraseElementsImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISpeechPhraseElementsImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISpeechPhraseElementsImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISpeechPhraseElementsImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechPhraseElementsImpl).get_Count(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ISpeechPhraseElementsImpl).Item(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechPhraseElementsImpl).get__NewEnum(a0) } },
            ))
        }
    }
}

private fun abiISpeechPhraseInfo_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechPhraseInfo_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechPhraseInfo_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechPhraseInfo_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechPhraseInfo_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechPhraseInfo_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechPhraseInfo_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechPhraseInfo_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechPhraseInfo_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechPhraseInfo_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechPhraseInfo_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechPhraseInfo_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechPhraseInfo_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechPhraseInfo_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechPhraseInfo_21(self: COpaquePointer?, a0: Int, a1: Int, a2: Short, a3: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Int, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, a2.toInt(), address(a3))

private fun abiISpeechPhraseInfo_22(self: COpaquePointer?, a0: Int, a1: Int, a2: Short, a3: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Int, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, a2.toInt(), address(a3))

open class ISpeechPhraseInfo(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_LanguageId(LanguageId: CPointer<*>?): Int = checkHresult(abiISpeechPhraseInfo_7(ptr, LanguageId))
    fun get_LanguageId(LanguageId: CValuesRef<*>?): Int = memScoped { get_LanguageId(LanguageId?.getPointer(this)) }
    fun get_GrammarId(GrammarId: CPointer<*>?): Int = checkHresult(abiISpeechPhraseInfo_8(ptr, GrammarId))
    fun get_GrammarId(GrammarId: CValuesRef<*>?): Int = memScoped { get_GrammarId(GrammarId?.getPointer(this)) }
    fun get_StartTime(StartTime: CPointer<*>?): Int = checkHresult(abiISpeechPhraseInfo_9(ptr, StartTime))
    fun get_StartTime(StartTime: CValuesRef<*>?): Int = memScoped { get_StartTime(StartTime?.getPointer(this)) }
    fun get_AudioStreamPosition(AudioStreamPosition: CPointer<*>?): Int = checkHresult(abiISpeechPhraseInfo_10(ptr, AudioStreamPosition))
    fun get_AudioStreamPosition(AudioStreamPosition: CValuesRef<*>?): Int = memScoped { get_AudioStreamPosition(AudioStreamPosition?.getPointer(this)) }
    fun get_AudioSizeBytes(pAudioSizeBytes: CPointer<*>?): Int = checkHresult(abiISpeechPhraseInfo_11(ptr, pAudioSizeBytes))
    fun get_AudioSizeBytes(pAudioSizeBytes: CValuesRef<*>?): Int = memScoped { get_AudioSizeBytes(pAudioSizeBytes?.getPointer(this)) }
    fun get_RetainedSizeBytes(RetainedSizeBytes: CPointer<*>?): Int = checkHresult(abiISpeechPhraseInfo_12(ptr, RetainedSizeBytes))
    fun get_RetainedSizeBytes(RetainedSizeBytes: CValuesRef<*>?): Int = memScoped { get_RetainedSizeBytes(RetainedSizeBytes?.getPointer(this)) }
    fun get_AudioSizeTime(AudioSizeTime: CPointer<*>?): Int = checkHresult(abiISpeechPhraseInfo_13(ptr, AudioSizeTime))
    fun get_AudioSizeTime(AudioSizeTime: CValuesRef<*>?): Int = memScoped { get_AudioSizeTime(AudioSizeTime?.getPointer(this)) }
    fun get_Rule(Rule: CPointer<*>?): Int = checkHresult(abiISpeechPhraseInfo_14(ptr, Rule))
    fun get_Rule(Rule: CValuesRef<*>?): Int = memScoped { get_Rule(Rule?.getPointer(this)) }
    fun get_Properties(Properties: CPointer<*>?): Int = checkHresult(abiISpeechPhraseInfo_15(ptr, Properties))
    fun get_Properties(Properties: CValuesRef<*>?): Int = memScoped { get_Properties(Properties?.getPointer(this)) }
    fun get_Elements(Elements: CPointer<*>?): Int = checkHresult(abiISpeechPhraseInfo_16(ptr, Elements))
    fun get_Elements(Elements: CValuesRef<*>?): Int = memScoped { get_Elements(Elements?.getPointer(this)) }
    fun get_Replacements(Replacements: CPointer<*>?): Int = checkHresult(abiISpeechPhraseInfo_17(ptr, Replacements))
    fun get_Replacements(Replacements: CValuesRef<*>?): Int = memScoped { get_Replacements(Replacements?.getPointer(this)) }
    fun get_EngineId(EngineIdGuid: CPointer<*>?): Int = checkHresult(abiISpeechPhraseInfo_18(ptr, EngineIdGuid))
    fun get_EngineId(EngineIdGuid: CValuesRef<*>?): Int = memScoped { get_EngineId(EngineIdGuid?.getPointer(this)) }
    fun get_EnginePrivateData(PrivateData: CPointer<*>?): Int = checkHresult(abiISpeechPhraseInfo_19(ptr, PrivateData))
    fun get_EnginePrivateData(PrivateData: CValuesRef<*>?): Int = memScoped { get_EnginePrivateData(PrivateData?.getPointer(this)) }
    fun SaveToMemory(PhraseBlock: CPointer<*>?): Int = checkHresult(abiISpeechPhraseInfo_20(ptr, PhraseBlock))
    fun SaveToMemory(PhraseBlock: CValuesRef<*>?): Int = memScoped { SaveToMemory(PhraseBlock?.getPointer(this)) }
    fun GetText(StartElement: Int, Elements: Int, UseReplacements: Short, Text: CPointer<*>?): Int = checkHresult(abiISpeechPhraseInfo_21(ptr, StartElement, Elements, UseReplacements, Text))
    fun GetText(StartElement: Int, Elements: Int, UseReplacements: Short, Text: CValuesRef<*>?): Int = memScoped { GetText(StartElement, Elements, UseReplacements, Text?.getPointer(this)) }
    fun GetDisplayAttributes(StartElement: Int, Elements: Int, UseReplacements: Short, DisplayAttributes: CPointer<*>?): Int = checkHresult(abiISpeechPhraseInfo_22(ptr, StartElement, Elements, UseReplacements, DisplayAttributes))
    fun GetDisplayAttributes(StartElement: Int, Elements: Int, UseReplacements: Short, DisplayAttributes: CValuesRef<*>?): Int = memScoped { GetDisplayAttributes(StartElement, Elements, UseReplacements, DisplayAttributes?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x961559cfu, 0x4e67u, 0x4662u, 0x8bf0d93f1fcd61b3uL)
    }
}

interface ISpeechPhraseInfoImpl : windows.win32.system.com.IDispatchImpl {
    fun get_LanguageId(LanguageId: COpaquePointer?): Int
    fun get_GrammarId(GrammarId: COpaquePointer?): Int
    fun get_StartTime(StartTime: COpaquePointer?): Int
    fun get_AudioStreamPosition(AudioStreamPosition: COpaquePointer?): Int
    fun get_AudioSizeBytes(pAudioSizeBytes: COpaquePointer?): Int
    fun get_RetainedSizeBytes(RetainedSizeBytes: COpaquePointer?): Int
    fun get_AudioSizeTime(AudioSizeTime: COpaquePointer?): Int
    fun get_Rule(Rule: COpaquePointer?): Int
    fun get_Properties(Properties: COpaquePointer?): Int
    fun get_Elements(Elements: COpaquePointer?): Int
    fun get_Replacements(Replacements: COpaquePointer?): Int
    fun get_EngineId(EngineIdGuid: COpaquePointer?): Int
    fun get_EnginePrivateData(PrivateData: COpaquePointer?): Int
    fun SaveToMemory(PhraseBlock: COpaquePointer?): Int
    fun GetText(StartElement: Int, Elements: Int, UseReplacements: Short, Text: COpaquePointer?): Int
    fun GetDisplayAttributes(StartElement: Int, Elements: Int, UseReplacements: Short, DisplayAttributes: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x961559cfu, 0x4e67u, 0x4662u, 0x8bf0d93f1fcd61b3uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x961559cfu, 0x4e67u, 0x4662u, 0x8bf0d93f1fcd61b3uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechPhraseInfoImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISpeechPhraseInfoImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISpeechPhraseInfoImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISpeechPhraseInfoImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechPhraseInfoImpl).get_LanguageId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechPhraseInfoImpl).get_GrammarId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechPhraseInfoImpl).get_StartTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechPhraseInfoImpl).get_AudioStreamPosition(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechPhraseInfoImpl).get_AudioSizeBytes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechPhraseInfoImpl).get_RetainedSizeBytes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechPhraseInfoImpl).get_AudioSizeTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechPhraseInfoImpl).get_Rule(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechPhraseInfoImpl).get_Properties(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechPhraseInfoImpl).get_Elements(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechPhraseInfoImpl).get_Replacements(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechPhraseInfoImpl).get_EngineId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechPhraseInfoImpl).get_EnginePrivateData(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechPhraseInfoImpl).SaveToMemory(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: Short, a3: COpaquePointer? -> implemented(self) { (it as ISpeechPhraseInfoImpl).GetText(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: Short, a3: COpaquePointer? -> implemented(self) { (it as ISpeechPhraseInfoImpl).GetDisplayAttributes(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiISpeechPhraseInfoBuilder_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class ISpeechPhraseInfoBuilder(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun RestorePhraseFromMemory(PhraseInMemory: CPointer<*>?, PhraseInfo: CPointer<*>?): Int = checkHresult(abiISpeechPhraseInfoBuilder_7(ptr, PhraseInMemory, PhraseInfo))
    fun RestorePhraseFromMemory(PhraseInMemory: CValuesRef<*>?, PhraseInfo: CValuesRef<*>?): Int = memScoped { RestorePhraseFromMemory(PhraseInMemory?.getPointer(this), PhraseInfo?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3b151836u, 0xdf3au, 0x4e0au, 0x846cd2adc9334333uL)
    }
}

interface ISpeechPhraseInfoBuilderImpl : windows.win32.system.com.IDispatchImpl {
    fun RestorePhraseFromMemory(PhraseInMemory: COpaquePointer?, PhraseInfo: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3b151836u, 0xdf3au, 0x4e0au, 0x846cd2adc9334333uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3b151836u, 0xdf3au, 0x4e0au, 0x846cd2adc9334333uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechPhraseInfoBuilderImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISpeechPhraseInfoBuilderImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISpeechPhraseInfoBuilderImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISpeechPhraseInfoBuilderImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISpeechPhraseInfoBuilderImpl).RestorePhraseFromMemory(a0, a1) } },
            ))
        }
    }
}

private fun abiISpeechPhraseProperties_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechPhraseProperties_8(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiISpeechPhraseProperties_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ISpeechPhraseProperties(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Count(Count: CPointer<*>?): Int = checkHresult(abiISpeechPhraseProperties_7(ptr, Count))
    fun get_Count(Count: CValuesRef<*>?): Int = memScoped { get_Count(Count?.getPointer(this)) }
    fun Item(Index: Int, Property: CPointer<*>?): Int = checkHresult(abiISpeechPhraseProperties_8(ptr, Index, Property))
    fun Item(Index: Int, Property: CValuesRef<*>?): Int = memScoped { Item(Index, Property?.getPointer(this)) }
    fun get__NewEnum(EnumVARIANT: CPointer<*>?): Int = checkHresult(abiISpeechPhraseProperties_9(ptr, EnumVARIANT))
    fun get__NewEnum(EnumVARIANT: CValuesRef<*>?): Int = memScoped { get__NewEnum(EnumVARIANT?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8166b47u, 0x102eu, 0x4b23u, 0xa599bdb98dbfd1f4uL)
    }
}

interface ISpeechPhrasePropertiesImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Count(Count: COpaquePointer?): Int
    fun Item(Index: Int, Property: COpaquePointer?): Int
    fun get__NewEnum(EnumVARIANT: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8166b47u, 0x102eu, 0x4b23u, 0xa599bdb98dbfd1f4uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x8166b47u, 0x102eu, 0x4b23u, 0xa599bdb98dbfd1f4uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechPhrasePropertiesImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISpeechPhrasePropertiesImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISpeechPhrasePropertiesImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISpeechPhrasePropertiesImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechPhrasePropertiesImpl).get_Count(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ISpeechPhrasePropertiesImpl).Item(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechPhrasePropertiesImpl).get__NewEnum(a0) } },
            ))
        }
    }
}

private fun abiISpeechPhraseProperty_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechPhraseProperty_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechPhraseProperty_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechPhraseProperty_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechPhraseProperty_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechPhraseProperty_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechPhraseProperty_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechPhraseProperty_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechPhraseProperty_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ISpeechPhraseProperty(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Name(Name: CPointer<*>?): Int = checkHresult(abiISpeechPhraseProperty_7(ptr, Name))
    fun get_Name(Name: CValuesRef<*>?): Int = memScoped { get_Name(Name?.getPointer(this)) }
    fun get_Id(Id: CPointer<*>?): Int = checkHresult(abiISpeechPhraseProperty_8(ptr, Id))
    fun get_Id(Id: CValuesRef<*>?): Int = memScoped { get_Id(Id?.getPointer(this)) }
    fun get_Value(Value: CPointer<*>?): Int = checkHresult(abiISpeechPhraseProperty_9(ptr, Value))
    fun get_Value(Value: CValuesRef<*>?): Int = memScoped { get_Value(Value?.getPointer(this)) }
    fun get_FirstElement(FirstElement: CPointer<*>?): Int = checkHresult(abiISpeechPhraseProperty_10(ptr, FirstElement))
    fun get_FirstElement(FirstElement: CValuesRef<*>?): Int = memScoped { get_FirstElement(FirstElement?.getPointer(this)) }
    fun get_NumberOfElements(NumberOfElements: CPointer<*>?): Int = checkHresult(abiISpeechPhraseProperty_11(ptr, NumberOfElements))
    fun get_NumberOfElements(NumberOfElements: CValuesRef<*>?): Int = memScoped { get_NumberOfElements(NumberOfElements?.getPointer(this)) }
    fun get_EngineConfidence(Confidence: CPointer<*>?): Int = checkHresult(abiISpeechPhraseProperty_12(ptr, Confidence))
    fun get_EngineConfidence(Confidence: CValuesRef<*>?): Int = memScoped { get_EngineConfidence(Confidence?.getPointer(this)) }
    fun get_Confidence(Confidence: CPointer<*>?): Int = checkHresult(abiISpeechPhraseProperty_13(ptr, Confidence))
    fun get_Confidence(Confidence: CValuesRef<*>?): Int = memScoped { get_Confidence(Confidence?.getPointer(this)) }
    fun get_Parent(ParentProperty: CPointer<*>?): Int = checkHresult(abiISpeechPhraseProperty_14(ptr, ParentProperty))
    fun get_Parent(ParentProperty: CValuesRef<*>?): Int = memScoped { get_Parent(ParentProperty?.getPointer(this)) }
    fun get_Children(Children: CPointer<*>?): Int = checkHresult(abiISpeechPhraseProperty_15(ptr, Children))
    fun get_Children(Children: CValuesRef<*>?): Int = memScoped { get_Children(Children?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xce563d48u, 0x961eu, 0x4732u, 0xa2e1378a42b430beuL)
    }
}

interface ISpeechPhrasePropertyImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Name(Name: COpaquePointer?): Int
    fun get_Id(Id: COpaquePointer?): Int
    fun get_Value(Value: COpaquePointer?): Int
    fun get_FirstElement(FirstElement: COpaquePointer?): Int
    fun get_NumberOfElements(NumberOfElements: COpaquePointer?): Int
    fun get_EngineConfidence(Confidence: COpaquePointer?): Int
    fun get_Confidence(Confidence: COpaquePointer?): Int
    fun get_Parent(ParentProperty: COpaquePointer?): Int
    fun get_Children(Children: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xce563d48u, 0x961eu, 0x4732u, 0xa2e1378a42b430beuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xce563d48u, 0x961eu, 0x4732u, 0xa2e1378a42b430beuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechPhrasePropertyImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISpeechPhrasePropertyImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISpeechPhrasePropertyImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISpeechPhrasePropertyImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechPhrasePropertyImpl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechPhrasePropertyImpl).get_Id(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechPhrasePropertyImpl).get_Value(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechPhrasePropertyImpl).get_FirstElement(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechPhrasePropertyImpl).get_NumberOfElements(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechPhrasePropertyImpl).get_EngineConfidence(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechPhrasePropertyImpl).get_Confidence(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechPhrasePropertyImpl).get_Parent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechPhrasePropertyImpl).get_Children(a0) } },
            ))
        }
    }
}

private fun abiISpeechPhraseReplacement_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechPhraseReplacement_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechPhraseReplacement_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechPhraseReplacement_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ISpeechPhraseReplacement(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_DisplayAttributes(DisplayAttributes: CPointer<*>?): Int = checkHresult(abiISpeechPhraseReplacement_7(ptr, DisplayAttributes))
    fun get_DisplayAttributes(DisplayAttributes: CValuesRef<*>?): Int = memScoped { get_DisplayAttributes(DisplayAttributes?.getPointer(this)) }
    fun get_Text(Text: CPointer<*>?): Int = checkHresult(abiISpeechPhraseReplacement_8(ptr, Text))
    fun get_Text(Text: CValuesRef<*>?): Int = memScoped { get_Text(Text?.getPointer(this)) }
    fun get_FirstElement(FirstElement: CPointer<*>?): Int = checkHresult(abiISpeechPhraseReplacement_9(ptr, FirstElement))
    fun get_FirstElement(FirstElement: CValuesRef<*>?): Int = memScoped { get_FirstElement(FirstElement?.getPointer(this)) }
    fun get_NumberOfElements(NumberOfElements: CPointer<*>?): Int = checkHresult(abiISpeechPhraseReplacement_10(ptr, NumberOfElements))
    fun get_NumberOfElements(NumberOfElements: CValuesRef<*>?): Int = memScoped { get_NumberOfElements(NumberOfElements?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2890a410u, 0x53a7u, 0x4fb5u, 0x94ec06d4998e3d02uL)
    }
}

interface ISpeechPhraseReplacementImpl : windows.win32.system.com.IDispatchImpl {
    fun get_DisplayAttributes(DisplayAttributes: COpaquePointer?): Int
    fun get_Text(Text: COpaquePointer?): Int
    fun get_FirstElement(FirstElement: COpaquePointer?): Int
    fun get_NumberOfElements(NumberOfElements: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2890a410u, 0x53a7u, 0x4fb5u, 0x94ec06d4998e3d02uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2890a410u, 0x53a7u, 0x4fb5u, 0x94ec06d4998e3d02uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechPhraseReplacementImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISpeechPhraseReplacementImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISpeechPhraseReplacementImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISpeechPhraseReplacementImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechPhraseReplacementImpl).get_DisplayAttributes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechPhraseReplacementImpl).get_Text(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechPhraseReplacementImpl).get_FirstElement(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechPhraseReplacementImpl).get_NumberOfElements(a0) } },
            ))
        }
    }
}

private fun abiISpeechPhraseReplacements_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechPhraseReplacements_8(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiISpeechPhraseReplacements_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ISpeechPhraseReplacements(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Count(Count: CPointer<*>?): Int = checkHresult(abiISpeechPhraseReplacements_7(ptr, Count))
    fun get_Count(Count: CValuesRef<*>?): Int = memScoped { get_Count(Count?.getPointer(this)) }
    fun Item(Index: Int, Reps: CPointer<*>?): Int = checkHresult(abiISpeechPhraseReplacements_8(ptr, Index, Reps))
    fun Item(Index: Int, Reps: CValuesRef<*>?): Int = memScoped { Item(Index, Reps?.getPointer(this)) }
    fun get__NewEnum(EnumVARIANT: CPointer<*>?): Int = checkHresult(abiISpeechPhraseReplacements_9(ptr, EnumVARIANT))
    fun get__NewEnum(EnumVARIANT: CValuesRef<*>?): Int = memScoped { get__NewEnum(EnumVARIANT?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x38bc662fu, 0x2257u, 0x4525u, 0x959e2069d2596c05uL)
    }
}

interface ISpeechPhraseReplacementsImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Count(Count: COpaquePointer?): Int
    fun Item(Index: Int, Reps: COpaquePointer?): Int
    fun get__NewEnum(EnumVARIANT: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x38bc662fu, 0x2257u, 0x4525u, 0x959e2069d2596c05uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x38bc662fu, 0x2257u, 0x4525u, 0x959e2069d2596c05uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechPhraseReplacementsImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISpeechPhraseReplacementsImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISpeechPhraseReplacementsImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISpeechPhraseReplacementsImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechPhraseReplacementsImpl).get_Count(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ISpeechPhraseReplacementsImpl).Item(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechPhraseReplacementsImpl).get__NewEnum(a0) } },
            ))
        }
    }
}

private fun abiISpeechPhraseRule_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechPhraseRule_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechPhraseRule_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechPhraseRule_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechPhraseRule_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechPhraseRule_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechPhraseRule_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechPhraseRule_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ISpeechPhraseRule(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Name(Name: CPointer<*>?): Int = checkHresult(abiISpeechPhraseRule_7(ptr, Name))
    fun get_Name(Name: CValuesRef<*>?): Int = memScoped { get_Name(Name?.getPointer(this)) }
    fun get_Id(Id: CPointer<*>?): Int = checkHresult(abiISpeechPhraseRule_8(ptr, Id))
    fun get_Id(Id: CValuesRef<*>?): Int = memScoped { get_Id(Id?.getPointer(this)) }
    fun get_FirstElement(FirstElement: CPointer<*>?): Int = checkHresult(abiISpeechPhraseRule_9(ptr, FirstElement))
    fun get_FirstElement(FirstElement: CValuesRef<*>?): Int = memScoped { get_FirstElement(FirstElement?.getPointer(this)) }
    fun get_NumberOfElements(NumberOfElements: CPointer<*>?): Int = checkHresult(abiISpeechPhraseRule_10(ptr, NumberOfElements))
    fun get_NumberOfElements(NumberOfElements: CValuesRef<*>?): Int = memScoped { get_NumberOfElements(NumberOfElements?.getPointer(this)) }
    fun get_Parent(Parent: CPointer<*>?): Int = checkHresult(abiISpeechPhraseRule_11(ptr, Parent))
    fun get_Parent(Parent: CValuesRef<*>?): Int = memScoped { get_Parent(Parent?.getPointer(this)) }
    fun get_Children(Children: CPointer<*>?): Int = checkHresult(abiISpeechPhraseRule_12(ptr, Children))
    fun get_Children(Children: CValuesRef<*>?): Int = memScoped { get_Children(Children?.getPointer(this)) }
    fun get_Confidence(ActualConfidence: CPointer<*>?): Int = checkHresult(abiISpeechPhraseRule_13(ptr, ActualConfidence))
    fun get_Confidence(ActualConfidence: CValuesRef<*>?): Int = memScoped { get_Confidence(ActualConfidence?.getPointer(this)) }
    fun get_EngineConfidence(EngineConfidence: CPointer<*>?): Int = checkHresult(abiISpeechPhraseRule_14(ptr, EngineConfidence))
    fun get_EngineConfidence(EngineConfidence: CValuesRef<*>?): Int = memScoped { get_EngineConfidence(EngineConfidence?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa7bfe112u, 0xa4a0u, 0x48d9u, 0xb602c313843f6964uL)
    }
}

interface ISpeechPhraseRuleImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Name(Name: COpaquePointer?): Int
    fun get_Id(Id: COpaquePointer?): Int
    fun get_FirstElement(FirstElement: COpaquePointer?): Int
    fun get_NumberOfElements(NumberOfElements: COpaquePointer?): Int
    fun get_Parent(Parent: COpaquePointer?): Int
    fun get_Children(Children: COpaquePointer?): Int
    fun get_Confidence(ActualConfidence: COpaquePointer?): Int
    fun get_EngineConfidence(EngineConfidence: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa7bfe112u, 0xa4a0u, 0x48d9u, 0xb602c313843f6964uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa7bfe112u, 0xa4a0u, 0x48d9u, 0xb602c313843f6964uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechPhraseRuleImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISpeechPhraseRuleImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISpeechPhraseRuleImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISpeechPhraseRuleImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechPhraseRuleImpl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechPhraseRuleImpl).get_Id(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechPhraseRuleImpl).get_FirstElement(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechPhraseRuleImpl).get_NumberOfElements(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechPhraseRuleImpl).get_Parent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechPhraseRuleImpl).get_Children(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechPhraseRuleImpl).get_Confidence(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechPhraseRuleImpl).get_EngineConfidence(a0) } },
            ))
        }
    }
}

private fun abiISpeechPhraseRules_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechPhraseRules_8(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiISpeechPhraseRules_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ISpeechPhraseRules(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Count(Count: CPointer<*>?): Int = checkHresult(abiISpeechPhraseRules_7(ptr, Count))
    fun get_Count(Count: CValuesRef<*>?): Int = memScoped { get_Count(Count?.getPointer(this)) }
    fun Item(Index: Int, Rule: CPointer<*>?): Int = checkHresult(abiISpeechPhraseRules_8(ptr, Index, Rule))
    fun Item(Index: Int, Rule: CValuesRef<*>?): Int = memScoped { Item(Index, Rule?.getPointer(this)) }
    fun get__NewEnum(EnumVARIANT: CPointer<*>?): Int = checkHresult(abiISpeechPhraseRules_9(ptr, EnumVARIANT))
    fun get__NewEnum(EnumVARIANT: CValuesRef<*>?): Int = memScoped { get__NewEnum(EnumVARIANT?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9047d593u, 0x1ddu, 0x4b72u, 0x81a3e4a0ca69f407uL)
    }
}

interface ISpeechPhraseRulesImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Count(Count: COpaquePointer?): Int
    fun Item(Index: Int, Rule: COpaquePointer?): Int
    fun get__NewEnum(EnumVARIANT: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9047d593u, 0x1ddu, 0x4b72u, 0x81a3e4a0ca69f407uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x9047d593u, 0x1ddu, 0x4b72u, 0x81a3e4a0ca69f407uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechPhraseRulesImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISpeechPhraseRulesImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISpeechPhraseRulesImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISpeechPhraseRulesImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechPhraseRulesImpl).get_Count(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ISpeechPhraseRulesImpl).Item(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechPhraseRulesImpl).get__NewEnum(a0) } },
            ))
        }
    }
}

private fun abiISpeechRecoContext_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechRecoContext_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechRecoContext_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechRecoContext_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechRecoContext_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechRecoContext_12(self: COpaquePointer?, a0: Short): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiISpeechRecoContext_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechRecoContext_14(self: COpaquePointer?, a0: Int): Int = method(self, 14).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiISpeechRecoContext_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechRecoContext_16(self: COpaquePointer?, a0: Int): Int = method(self, 16).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiISpeechRecoContext_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechRecoContext_18(self: COpaquePointer?, a0: Int): Int = method(self, 18).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiISpeechRecoContext_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechRecoContext_20(self: COpaquePointer?, a0: Int): Int = method(self, 20).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiISpeechRecoContext_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechRecoContext_22(self: COpaquePointer?, a0: Int): Int = method(self, 22).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiISpeechRecoContext_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechRecoContext_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechRecoContext_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechRecoContext_26(self: COpaquePointer?): Int = method(self, 26).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiISpeechRecoContext_27(self: COpaquePointer?): Int = method(self, 27).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiISpeechRecoContext_28(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>, a1: CPointer<*>?): Int = memScoped { method(self, 28).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a1)) }

private fun abiISpeechRecoContext_29(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISpeechRecoContext_30(self: COpaquePointer?, a0: Int, a1: CValue<windows.win32.system.variant.VARIANT>, a2: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 30).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), byValue(a2.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiISpeechRecoContext_31(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ISpeechRecoContext(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Recognizer(Recognizer: CPointer<*>?): Int = checkHresult(abiISpeechRecoContext_7(ptr, Recognizer))
    fun get_Recognizer(Recognizer: CValuesRef<*>?): Int = memScoped { get_Recognizer(Recognizer?.getPointer(this)) }
    fun get_AudioInputInterferenceStatus(Interference: CPointer<*>?): Int = checkHresult(abiISpeechRecoContext_8(ptr, Interference))
    fun get_AudioInputInterferenceStatus(Interference: CValuesRef<*>?): Int = memScoped { get_AudioInputInterferenceStatus(Interference?.getPointer(this)) }
    fun get_RequestedUIType(UIType: CPointer<*>?): Int = checkHresult(abiISpeechRecoContext_9(ptr, UIType))
    fun get_RequestedUIType(UIType: CValuesRef<*>?): Int = memScoped { get_RequestedUIType(UIType?.getPointer(this)) }
    fun putref_Voice(Voice: CPointer<*>?): Int = checkHresult(abiISpeechRecoContext_10(ptr, Voice))
    fun putref_Voice(Voice: CValuesRef<*>?): Int = memScoped { putref_Voice(Voice?.getPointer(this)) }
    fun get_Voice(Voice: CPointer<*>?): Int = checkHresult(abiISpeechRecoContext_11(ptr, Voice))
    fun get_Voice(Voice: CValuesRef<*>?): Int = memScoped { get_Voice(Voice?.getPointer(this)) }
    fun put_AllowVoiceFormatMatchingOnNextSet(Allow: Short): Int = checkHresult(abiISpeechRecoContext_12(ptr, Allow))
    fun get_AllowVoiceFormatMatchingOnNextSet(pAllow: CPointer<*>?): Int = checkHresult(abiISpeechRecoContext_13(ptr, pAllow))
    fun get_AllowVoiceFormatMatchingOnNextSet(pAllow: CValuesRef<*>?): Int = memScoped { get_AllowVoiceFormatMatchingOnNextSet(pAllow?.getPointer(this)) }
    fun put_VoicePurgeEvent(EventInterest: Int): Int = checkHresult(abiISpeechRecoContext_14(ptr, EventInterest))
    fun get_VoicePurgeEvent(EventInterest: CPointer<*>?): Int = checkHresult(abiISpeechRecoContext_15(ptr, EventInterest))
    fun get_VoicePurgeEvent(EventInterest: CValuesRef<*>?): Int = memScoped { get_VoicePurgeEvent(EventInterest?.getPointer(this)) }
    fun put_EventInterests(EventInterest: Int): Int = checkHresult(abiISpeechRecoContext_16(ptr, EventInterest))
    fun get_EventInterests(EventInterest: CPointer<*>?): Int = checkHresult(abiISpeechRecoContext_17(ptr, EventInterest))
    fun get_EventInterests(EventInterest: CValuesRef<*>?): Int = memScoped { get_EventInterests(EventInterest?.getPointer(this)) }
    fun put_CmdMaxAlternates(MaxAlternates: Int): Int = checkHresult(abiISpeechRecoContext_18(ptr, MaxAlternates))
    fun get_CmdMaxAlternates(MaxAlternates: CPointer<*>?): Int = checkHresult(abiISpeechRecoContext_19(ptr, MaxAlternates))
    fun get_CmdMaxAlternates(MaxAlternates: CValuesRef<*>?): Int = memScoped { get_CmdMaxAlternates(MaxAlternates?.getPointer(this)) }
    fun put_State(State: Int): Int = checkHresult(abiISpeechRecoContext_20(ptr, State))
    fun get_State(State: CPointer<*>?): Int = checkHresult(abiISpeechRecoContext_21(ptr, State))
    fun get_State(State: CValuesRef<*>?): Int = memScoped { get_State(State?.getPointer(this)) }
    fun put_RetainedAudio(Option: Int): Int = checkHresult(abiISpeechRecoContext_22(ptr, Option))
    fun get_RetainedAudio(Option: CPointer<*>?): Int = checkHresult(abiISpeechRecoContext_23(ptr, Option))
    fun get_RetainedAudio(Option: CValuesRef<*>?): Int = memScoped { get_RetainedAudio(Option?.getPointer(this)) }
    fun putref_RetainedAudioFormat(Format: CPointer<*>?): Int = checkHresult(abiISpeechRecoContext_24(ptr, Format))
    fun putref_RetainedAudioFormat(Format: CValuesRef<*>?): Int = memScoped { putref_RetainedAudioFormat(Format?.getPointer(this)) }
    fun get_RetainedAudioFormat(Format: CPointer<*>?): Int = checkHresult(abiISpeechRecoContext_25(ptr, Format))
    fun get_RetainedAudioFormat(Format: CValuesRef<*>?): Int = memScoped { get_RetainedAudioFormat(Format?.getPointer(this)) }
    fun Pause(): Int = checkHresult(abiISpeechRecoContext_26(ptr))
    fun Resume(): Int = checkHresult(abiISpeechRecoContext_27(ptr))
    fun CreateGrammar(GrammarId: CValue<windows.win32.system.variant.VARIANT>, Grammar: CPointer<*>?): Int = checkHresult(abiISpeechRecoContext_28(ptr, GrammarId, Grammar))
    fun CreateGrammar(GrammarId: CValue<windows.win32.system.variant.VARIANT>, Grammar: CValuesRef<*>?): Int = memScoped { CreateGrammar(GrammarId, Grammar?.getPointer(this)) }
    fun CreateResultFromMemory(ResultBlock: CPointer<*>?, Result: CPointer<*>?): Int = checkHresult(abiISpeechRecoContext_29(ptr, ResultBlock, Result))
    fun CreateResultFromMemory(ResultBlock: CValuesRef<*>?, Result: CValuesRef<*>?): Int = memScoped { CreateResultFromMemory(ResultBlock?.getPointer(this), Result?.getPointer(this)) }
    fun Bookmark(Options: Int, StreamPos: CValue<windows.win32.system.variant.VARIANT>, BookmarkId: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiISpeechRecoContext_30(ptr, Options, StreamPos, BookmarkId))
    fun SetAdaptationData(AdaptationString: CPointer<*>?): Int = checkHresult(abiISpeechRecoContext_31(ptr, AdaptationString))
    fun SetAdaptationData(AdaptationString: CValuesRef<*>?): Int = memScoped { SetAdaptationData(AdaptationString?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x580aa49du, 0x7e1eu, 0x4809u, 0xb8e257da806104b8uL)
    }
}

interface ISpeechRecoContextImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Recognizer(Recognizer: COpaquePointer?): Int
    fun get_AudioInputInterferenceStatus(Interference: COpaquePointer?): Int
    fun get_RequestedUIType(UIType: COpaquePointer?): Int
    fun putref_Voice(Voice: COpaquePointer?): Int
    fun get_Voice(Voice: COpaquePointer?): Int
    fun put_AllowVoiceFormatMatchingOnNextSet(Allow: Short): Int
    fun get_AllowVoiceFormatMatchingOnNextSet(pAllow: COpaquePointer?): Int
    fun put_VoicePurgeEvent(EventInterest: Int): Int
    fun get_VoicePurgeEvent(EventInterest: COpaquePointer?): Int
    fun put_EventInterests(EventInterest: Int): Int
    fun get_EventInterests(EventInterest: COpaquePointer?): Int
    fun put_CmdMaxAlternates(MaxAlternates: Int): Int
    fun get_CmdMaxAlternates(MaxAlternates: COpaquePointer?): Int
    fun put_State(State: Int): Int
    fun get_State(State: COpaquePointer?): Int
    fun put_RetainedAudio(Option: Int): Int
    fun get_RetainedAudio(Option: COpaquePointer?): Int
    fun putref_RetainedAudioFormat(Format: COpaquePointer?): Int
    fun get_RetainedAudioFormat(Format: COpaquePointer?): Int
    fun Pause(): Int
    fun Resume(): Int
    fun CreateResultFromMemory(ResultBlock: COpaquePointer?, Result: COpaquePointer?): Int
    fun SetAdaptationData(AdaptationString: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x580aa49du, 0x7e1eu, 0x4809u, 0xb8e257da806104b8uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x580aa49du, 0x7e1eu, 0x4809u, 0xb8e257da806104b8uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechRecoContextImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISpeechRecoContextImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISpeechRecoContextImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISpeechRecoContextImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechRecoContextImpl).get_Recognizer(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechRecoContextImpl).get_AudioInputInterferenceStatus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechRecoContextImpl).get_RequestedUIType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechRecoContextImpl).putref_Voice(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechRecoContextImpl).get_Voice(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as ISpeechRecoContextImpl).put_AllowVoiceFormatMatchingOnNextSet(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechRecoContextImpl).get_AllowVoiceFormatMatchingOnNextSet(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ISpeechRecoContextImpl).put_VoicePurgeEvent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechRecoContextImpl).get_VoicePurgeEvent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ISpeechRecoContextImpl).put_EventInterests(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechRecoContextImpl).get_EventInterests(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ISpeechRecoContextImpl).put_CmdMaxAlternates(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechRecoContextImpl).get_CmdMaxAlternates(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ISpeechRecoContextImpl).put_State(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechRecoContextImpl).get_State(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ISpeechRecoContextImpl).put_RetainedAudio(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechRecoContextImpl).get_RetainedAudio(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechRecoContextImpl).putref_RetainedAudioFormat(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechRecoContextImpl).get_RetainedAudioFormat(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ISpeechRecoContextImpl).Pause() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ISpeechRecoContextImpl).Resume() } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISpeechRecoContextImpl).CreateResultFromMemory(a0, a1) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechRecoContextImpl).SetAdaptationData(a0) } },
            ))
        }
    }
}

private fun abiISpeechRecoGrammar_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechRecoGrammar_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechRecoGrammar_9(self: COpaquePointer?, a0: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiISpeechRecoGrammar_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechRecoGrammar_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechRecoGrammar_12(self: COpaquePointer?, a0: Int): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiISpeechRecoGrammar_13(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiISpeechRecoGrammar_14(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2)

private fun abiISpeechRecoGrammar_15(self: COpaquePointer?, a0: Int, a1: CValue<windows.win32.system.variant.VARIANT>, a2: CValue<windows.win32.system.variant.VARIANT>, a3: Int, a4: Int): Int = memScoped { method(self, 15).toCPointer<CFunction<(Long, Int, Long, Long, Int, Int) -> Int>>()!!(address(self), a0, byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), byValue(a2.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), a3, a4) }

private fun abiISpeechRecoGrammar_16(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>, a1: Int): Int = memScoped { method(self, 16).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), a1) }

private fun abiISpeechRecoGrammar_17(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CValue<windows.win32.system.variant.VARIANT>, a3: Int): Int = memScoped { method(self, 17).toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), byValue(a2.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), a3) }

private fun abiISpeechRecoGrammar_18(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 18).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiISpeechRecoGrammar_19(self: COpaquePointer?, a0: Int, a1: Int): Int = method(self, 19).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1)

private fun abiISpeechRecoGrammar_20(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 20).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiISpeechRecoGrammar_21(self: COpaquePointer?): Int = method(self, 21).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiISpeechRecoGrammar_22(self: COpaquePointer?, a0: Int): Int = method(self, 22).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiISpeechRecoGrammar_23(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiISpeechRecoGrammar_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechRecoGrammar_25(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class ISpeechRecoGrammar(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Id(Id: CPointer<*>?): Int = checkHresult(abiISpeechRecoGrammar_7(ptr, Id))
    fun get_Id(Id: CValuesRef<*>?): Int = memScoped { get_Id(Id?.getPointer(this)) }
    fun get_RecoContext(RecoContext: CPointer<*>?): Int = checkHresult(abiISpeechRecoGrammar_8(ptr, RecoContext))
    fun get_RecoContext(RecoContext: CValuesRef<*>?): Int = memScoped { get_RecoContext(RecoContext?.getPointer(this)) }
    fun put_State(State: Int): Int = checkHresult(abiISpeechRecoGrammar_9(ptr, State))
    fun get_State(State: CPointer<*>?): Int = checkHresult(abiISpeechRecoGrammar_10(ptr, State))
    fun get_State(State: CValuesRef<*>?): Int = memScoped { get_State(State?.getPointer(this)) }
    fun get_Rules(Rules: CPointer<*>?): Int = checkHresult(abiISpeechRecoGrammar_11(ptr, Rules))
    fun get_Rules(Rules: CValuesRef<*>?): Int = memScoped { get_Rules(Rules?.getPointer(this)) }
    fun Reset(NewLanguage: Int): Int = checkHresult(abiISpeechRecoGrammar_12(ptr, NewLanguage))
    fun CmdLoadFromFile(FileName: CPointer<*>?, LoadOption: Int): Int = checkHresult(abiISpeechRecoGrammar_13(ptr, FileName, LoadOption))
    fun CmdLoadFromFile(FileName: CValuesRef<*>?, LoadOption: Int): Int = memScoped { CmdLoadFromFile(FileName?.getPointer(this), LoadOption) }
    fun CmdLoadFromObject(ClassId: CPointer<*>?, GrammarName: CPointer<*>?, LoadOption: Int): Int = checkHresult(abiISpeechRecoGrammar_14(ptr, ClassId, GrammarName, LoadOption))
    fun CmdLoadFromObject(ClassId: CValuesRef<*>?, GrammarName: CValuesRef<*>?, LoadOption: Int): Int = memScoped { CmdLoadFromObject(ClassId?.getPointer(this), GrammarName?.getPointer(this), LoadOption) }
    fun CmdLoadFromResource(hModule: Int, ResourceName: CValue<windows.win32.system.variant.VARIANT>, ResourceType: CValue<windows.win32.system.variant.VARIANT>, LanguageId: Int, LoadOption: Int): Int = checkHresult(abiISpeechRecoGrammar_15(ptr, hModule, ResourceName, ResourceType, LanguageId, LoadOption))
    fun CmdLoadFromMemory(GrammarData: CValue<windows.win32.system.variant.VARIANT>, LoadOption: Int): Int = checkHresult(abiISpeechRecoGrammar_16(ptr, GrammarData, LoadOption))
    fun CmdLoadFromProprietaryGrammar(ProprietaryGuid: CPointer<*>?, ProprietaryString: CPointer<*>?, ProprietaryData: CValue<windows.win32.system.variant.VARIANT>, LoadOption: Int): Int = checkHresult(abiISpeechRecoGrammar_17(ptr, ProprietaryGuid, ProprietaryString, ProprietaryData, LoadOption))
    fun CmdLoadFromProprietaryGrammar(ProprietaryGuid: CValuesRef<*>?, ProprietaryString: CValuesRef<*>?, ProprietaryData: CValue<windows.win32.system.variant.VARIANT>, LoadOption: Int): Int = memScoped { CmdLoadFromProprietaryGrammar(ProprietaryGuid?.getPointer(this), ProprietaryString?.getPointer(this), ProprietaryData, LoadOption) }
    fun CmdSetRuleState(Name: CPointer<*>?, State: Int): Int = checkHresult(abiISpeechRecoGrammar_18(ptr, Name, State))
    fun CmdSetRuleState(Name: CValuesRef<*>?, State: Int): Int = memScoped { CmdSetRuleState(Name?.getPointer(this), State) }
    fun CmdSetRuleIdState(RuleId: Int, State: Int): Int = checkHresult(abiISpeechRecoGrammar_19(ptr, RuleId, State))
    fun DictationLoad(TopicName: CPointer<*>?, LoadOption: Int): Int = checkHresult(abiISpeechRecoGrammar_20(ptr, TopicName, LoadOption))
    fun DictationLoad(TopicName: CValuesRef<*>?, LoadOption: Int): Int = memScoped { DictationLoad(TopicName?.getPointer(this), LoadOption) }
    fun DictationUnload(): Int = checkHresult(abiISpeechRecoGrammar_21(ptr))
    fun DictationSetState(State: Int): Int = checkHresult(abiISpeechRecoGrammar_22(ptr, State))
    fun SetWordSequenceData(Text: CPointer<*>?, TextLength: Int, Info: CPointer<*>?): Int = checkHresult(abiISpeechRecoGrammar_23(ptr, Text, TextLength, Info))
    fun SetWordSequenceData(Text: CValuesRef<*>?, TextLength: Int, Info: CValuesRef<*>?): Int = memScoped { SetWordSequenceData(Text?.getPointer(this), TextLength, Info?.getPointer(this)) }
    fun SetTextSelection(Info: CPointer<*>?): Int = checkHresult(abiISpeechRecoGrammar_24(ptr, Info))
    fun SetTextSelection(Info: CValuesRef<*>?): Int = memScoped { SetTextSelection(Info?.getPointer(this)) }
    fun IsPronounceable(Word: CPointer<*>?, WordPronounceable: CPointer<*>?): Int = checkHresult(abiISpeechRecoGrammar_25(ptr, Word, WordPronounceable))
    fun IsPronounceable(Word: CValuesRef<*>?, WordPronounceable: CValuesRef<*>?): Int = memScoped { IsPronounceable(Word?.getPointer(this), WordPronounceable?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb6d6f79fu, 0x2158u, 0x4e50u, 0xb5bc9a9ccd852a09uL)
    }
}

interface ISpeechRecoGrammarImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Id(Id: COpaquePointer?): Int
    fun get_RecoContext(RecoContext: COpaquePointer?): Int
    fun put_State(State: Int): Int
    fun get_State(State: COpaquePointer?): Int
    fun get_Rules(Rules: COpaquePointer?): Int
    fun Reset(NewLanguage: Int): Int
    fun CmdLoadFromFile(FileName: COpaquePointer?, LoadOption: Int): Int
    fun CmdLoadFromObject(ClassId: COpaquePointer?, GrammarName: COpaquePointer?, LoadOption: Int): Int
    fun CmdSetRuleState(Name: COpaquePointer?, State: Int): Int
    fun CmdSetRuleIdState(RuleId: Int, State: Int): Int
    fun DictationLoad(TopicName: COpaquePointer?, LoadOption: Int): Int
    fun DictationUnload(): Int
    fun DictationSetState(State: Int): Int
    fun SetWordSequenceData(Text: COpaquePointer?, TextLength: Int, Info: COpaquePointer?): Int
    fun SetTextSelection(Info: COpaquePointer?): Int
    fun IsPronounceable(Word: COpaquePointer?, WordPronounceable: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb6d6f79fu, 0x2158u, 0x4e50u, 0xb5bc9a9ccd852a09uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb6d6f79fu, 0x2158u, 0x4e50u, 0xb5bc9a9ccd852a09uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechRecoGrammarImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISpeechRecoGrammarImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISpeechRecoGrammarImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISpeechRecoGrammarImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechRecoGrammarImpl).get_Id(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechRecoGrammarImpl).get_RecoContext(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ISpeechRecoGrammarImpl).put_State(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechRecoGrammarImpl).get_State(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechRecoGrammarImpl).get_Rules(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ISpeechRecoGrammarImpl).Reset(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as ISpeechRecoGrammarImpl).CmdLoadFromFile(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int -> implemented(self) { (it as ISpeechRecoGrammarImpl).CmdLoadFromObject(a0, a1, a2) } },
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as ISpeechRecoGrammarImpl).CmdSetRuleState(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int -> implemented(self) { (it as ISpeechRecoGrammarImpl).CmdSetRuleIdState(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as ISpeechRecoGrammarImpl).DictationLoad(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ISpeechRecoGrammarImpl).DictationUnload() } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ISpeechRecoGrammarImpl).DictationSetState(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as ISpeechRecoGrammarImpl).SetWordSequenceData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechRecoGrammarImpl).SetTextSelection(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISpeechRecoGrammarImpl).IsPronounceable(a0, a1) } },
            ))
        }
    }
}

private fun abiISpeechRecoResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechRecoResult_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechRecoResult_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechRecoResult_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechRecoResult_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechRecoResult_12(self: COpaquePointer?, a0: Int, a1: Int, a2: Int, a3: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Int, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, a2, address(a3))

private fun abiISpeechRecoResult_13(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

private fun abiISpeechRecoResult_14(self: COpaquePointer?, a0: Int, a1: Int, a2: Int, a3: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Int, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, a2, address(a3))

private fun abiISpeechRecoResult_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechRecoResult_16(self: COpaquePointer?, a0: Int): Int = method(self, 16).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class ISpeechRecoResult(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_RecoContext(RecoContext: CPointer<*>?): Int = checkHresult(abiISpeechRecoResult_7(ptr, RecoContext))
    fun get_RecoContext(RecoContext: CValuesRef<*>?): Int = memScoped { get_RecoContext(RecoContext?.getPointer(this)) }
    fun get_Times(Times: CPointer<*>?): Int = checkHresult(abiISpeechRecoResult_8(ptr, Times))
    fun get_Times(Times: CValuesRef<*>?): Int = memScoped { get_Times(Times?.getPointer(this)) }
    fun putref_AudioFormat(Format: CPointer<*>?): Int = checkHresult(abiISpeechRecoResult_9(ptr, Format))
    fun putref_AudioFormat(Format: CValuesRef<*>?): Int = memScoped { putref_AudioFormat(Format?.getPointer(this)) }
    fun get_AudioFormat(Format: CPointer<*>?): Int = checkHresult(abiISpeechRecoResult_10(ptr, Format))
    fun get_AudioFormat(Format: CValuesRef<*>?): Int = memScoped { get_AudioFormat(Format?.getPointer(this)) }
    fun get_PhraseInfo(PhraseInfo: CPointer<*>?): Int = checkHresult(abiISpeechRecoResult_11(ptr, PhraseInfo))
    fun get_PhraseInfo(PhraseInfo: CValuesRef<*>?): Int = memScoped { get_PhraseInfo(PhraseInfo?.getPointer(this)) }
    fun Alternates(RequestCount: Int, StartElement: Int, Elements: Int, Alternates: CPointer<*>?): Int = checkHresult(abiISpeechRecoResult_12(ptr, RequestCount, StartElement, Elements, Alternates))
    fun Alternates(RequestCount: Int, StartElement: Int, Elements: Int, Alternates: CValuesRef<*>?): Int = memScoped { Alternates(RequestCount, StartElement, Elements, Alternates?.getPointer(this)) }
    fun Audio(StartElement: Int, Elements: Int, Stream: CPointer<*>?): Int = checkHresult(abiISpeechRecoResult_13(ptr, StartElement, Elements, Stream))
    fun Audio(StartElement: Int, Elements: Int, Stream: CValuesRef<*>?): Int = memScoped { Audio(StartElement, Elements, Stream?.getPointer(this)) }
    fun SpeakAudio(StartElement: Int, Elements: Int, Flags: Int, StreamNumber: CPointer<*>?): Int = checkHresult(abiISpeechRecoResult_14(ptr, StartElement, Elements, Flags, StreamNumber))
    fun SpeakAudio(StartElement: Int, Elements: Int, Flags: Int, StreamNumber: CValuesRef<*>?): Int = memScoped { SpeakAudio(StartElement, Elements, Flags, StreamNumber?.getPointer(this)) }
    fun SaveToMemory(ResultBlock: CPointer<*>?): Int = checkHresult(abiISpeechRecoResult_15(ptr, ResultBlock))
    fun SaveToMemory(ResultBlock: CValuesRef<*>?): Int = memScoped { SaveToMemory(ResultBlock?.getPointer(this)) }
    fun DiscardResultInfo(ValueTypes: Int): Int = checkHresult(abiISpeechRecoResult_16(ptr, ValueTypes))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xed2879cfu, 0xced9u, 0x4ee6u, 0xa534de0191d5468duL)
    }
}

interface ISpeechRecoResultImpl : windows.win32.system.com.IDispatchImpl {
    fun get_RecoContext(RecoContext: COpaquePointer?): Int
    fun get_Times(Times: COpaquePointer?): Int
    fun putref_AudioFormat(Format: COpaquePointer?): Int
    fun get_AudioFormat(Format: COpaquePointer?): Int
    fun get_PhraseInfo(PhraseInfo: COpaquePointer?): Int
    fun Alternates(RequestCount: Int, StartElement: Int, Elements: Int, Alternates: COpaquePointer?): Int
    fun Audio(StartElement: Int, Elements: Int, Stream: COpaquePointer?): Int
    fun SpeakAudio(StartElement: Int, Elements: Int, Flags: Int, StreamNumber: COpaquePointer?): Int
    fun SaveToMemory(ResultBlock: COpaquePointer?): Int
    fun DiscardResultInfo(ValueTypes: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xed2879cfu, 0xced9u, 0x4ee6u, 0xa534de0191d5468duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xed2879cfu, 0xced9u, 0x4ee6u, 0xa534de0191d5468duL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechRecoResultImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISpeechRecoResultImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISpeechRecoResultImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISpeechRecoResultImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechRecoResultImpl).get_RecoContext(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechRecoResultImpl).get_Times(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechRecoResultImpl).putref_AudioFormat(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechRecoResultImpl).get_AudioFormat(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechRecoResultImpl).get_PhraseInfo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as ISpeechRecoResultImpl).Alternates(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as ISpeechRecoResultImpl).Audio(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as ISpeechRecoResultImpl).SpeakAudio(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechRecoResultImpl).SaveToMemory(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ISpeechRecoResultImpl).DiscardResultInfo(a0) } },
            ))
        }
    }
}

private fun abiISpeechRecoResult2_17(self: COpaquePointer?, a0: CPointer<*>?, a1: Short): Int = method(self, 17).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

open class ISpeechRecoResult2(ptr: COpaquePointer) : ISpeechRecoResult(ptr) {
    fun SetTextFeedback(Feedback: CPointer<*>?, WasSuccessful: Short): Int = checkHresult(abiISpeechRecoResult2_17(ptr, Feedback, WasSuccessful))
    fun SetTextFeedback(Feedback: CValuesRef<*>?, WasSuccessful: Short): Int = memScoped { SetTextFeedback(Feedback?.getPointer(this), WasSuccessful) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8e0a246du, 0xd3c8u, 0x45deu, 0x865704290c458c3cuL)
    }
}

interface ISpeechRecoResult2Impl : ISpeechRecoResultImpl {
    fun SetTextFeedback(Feedback: COpaquePointer?, WasSuccessful: Short): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8e0a246du, 0xd3c8u, 0x45deu, 0x865704290c458c3cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x8e0a246du, 0xd3c8u, 0x45deu, 0x865704290c458c3cuL), guidOf(0xed2879cfu, 0xced9u, 0x4ee6u, 0xa534de0191d5468duL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechRecoResult2Impl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISpeechRecoResult2Impl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISpeechRecoResult2Impl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISpeechRecoResult2Impl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechRecoResult2Impl).get_RecoContext(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechRecoResult2Impl).get_Times(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechRecoResult2Impl).putref_AudioFormat(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechRecoResult2Impl).get_AudioFormat(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechRecoResult2Impl).get_PhraseInfo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as ISpeechRecoResult2Impl).Alternates(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as ISpeechRecoResult2Impl).Audio(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as ISpeechRecoResult2Impl).SpeakAudio(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechRecoResult2Impl).SaveToMemory(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ISpeechRecoResult2Impl).DiscardResultInfo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Short -> implemented(self) { (it as ISpeechRecoResult2Impl).SetTextFeedback(a0, a1) } },
            ))
        }
    }
}

private fun abiISpeechRecoResultDispatch_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechRecoResultDispatch_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechRecoResultDispatch_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechRecoResultDispatch_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechRecoResultDispatch_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechRecoResultDispatch_12(self: COpaquePointer?, a0: Int, a1: Int, a2: Int, a3: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Int, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, a2, address(a3))

private fun abiISpeechRecoResultDispatch_13(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

private fun abiISpeechRecoResultDispatch_14(self: COpaquePointer?, a0: Int, a1: Int, a2: Int, a3: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Int, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, a2, address(a3))

private fun abiISpeechRecoResultDispatch_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechRecoResultDispatch_16(self: COpaquePointer?, a0: Int): Int = method(self, 16).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiISpeechRecoResultDispatch_17(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiISpeechRecoResultDispatch_18(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4), address(a5))

private fun abiISpeechRecoResultDispatch_19(self: COpaquePointer?, a0: CPointer<*>?, a1: Short): Int = method(self, 19).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

open class ISpeechRecoResultDispatch(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_RecoContext(RecoContext: CPointer<*>?): Int = checkHresult(abiISpeechRecoResultDispatch_7(ptr, RecoContext))
    fun get_RecoContext(RecoContext: CValuesRef<*>?): Int = memScoped { get_RecoContext(RecoContext?.getPointer(this)) }
    fun get_Times(Times: CPointer<*>?): Int = checkHresult(abiISpeechRecoResultDispatch_8(ptr, Times))
    fun get_Times(Times: CValuesRef<*>?): Int = memScoped { get_Times(Times?.getPointer(this)) }
    fun putref_AudioFormat(Format: CPointer<*>?): Int = checkHresult(abiISpeechRecoResultDispatch_9(ptr, Format))
    fun putref_AudioFormat(Format: CValuesRef<*>?): Int = memScoped { putref_AudioFormat(Format?.getPointer(this)) }
    fun get_AudioFormat(Format: CPointer<*>?): Int = checkHresult(abiISpeechRecoResultDispatch_10(ptr, Format))
    fun get_AudioFormat(Format: CValuesRef<*>?): Int = memScoped { get_AudioFormat(Format?.getPointer(this)) }
    fun get_PhraseInfo(PhraseInfo: CPointer<*>?): Int = checkHresult(abiISpeechRecoResultDispatch_11(ptr, PhraseInfo))
    fun get_PhraseInfo(PhraseInfo: CValuesRef<*>?): Int = memScoped { get_PhraseInfo(PhraseInfo?.getPointer(this)) }
    fun Alternates(RequestCount: Int, StartElement: Int, Elements: Int, Alternates: CPointer<*>?): Int = checkHresult(abiISpeechRecoResultDispatch_12(ptr, RequestCount, StartElement, Elements, Alternates))
    fun Alternates(RequestCount: Int, StartElement: Int, Elements: Int, Alternates: CValuesRef<*>?): Int = memScoped { Alternates(RequestCount, StartElement, Elements, Alternates?.getPointer(this)) }
    fun Audio(StartElement: Int, Elements: Int, Stream: CPointer<*>?): Int = checkHresult(abiISpeechRecoResultDispatch_13(ptr, StartElement, Elements, Stream))
    fun Audio(StartElement: Int, Elements: Int, Stream: CValuesRef<*>?): Int = memScoped { Audio(StartElement, Elements, Stream?.getPointer(this)) }
    fun SpeakAudio(StartElement: Int, Elements: Int, Flags: Int, StreamNumber: CPointer<*>?): Int = checkHresult(abiISpeechRecoResultDispatch_14(ptr, StartElement, Elements, Flags, StreamNumber))
    fun SpeakAudio(StartElement: Int, Elements: Int, Flags: Int, StreamNumber: CValuesRef<*>?): Int = memScoped { SpeakAudio(StartElement, Elements, Flags, StreamNumber?.getPointer(this)) }
    fun SaveToMemory(ResultBlock: CPointer<*>?): Int = checkHresult(abiISpeechRecoResultDispatch_15(ptr, ResultBlock))
    fun SaveToMemory(ResultBlock: CValuesRef<*>?): Int = memScoped { SaveToMemory(ResultBlock?.getPointer(this)) }
    fun DiscardResultInfo(ValueTypes: Int): Int = checkHresult(abiISpeechRecoResultDispatch_16(ptr, ValueTypes))
    fun GetXMLResult(Options: Int, pResult: CPointer<*>?): Int = checkHresult(abiISpeechRecoResultDispatch_17(ptr, Options, pResult))
    fun GetXMLResult(Options: Int, pResult: CValuesRef<*>?): Int = memScoped { GetXMLResult(Options, pResult?.getPointer(this)) }
    fun GetXMLErrorInfo(LineNumber: CPointer<*>?, ScriptLine: CPointer<*>?, Source: CPointer<*>?, Description: CPointer<*>?, ResultCode: CPointer<*>?, IsError: CPointer<*>?): Int = checkHresult(abiISpeechRecoResultDispatch_18(ptr, LineNumber, ScriptLine, Source, Description, ResultCode, IsError))
    fun GetXMLErrorInfo(LineNumber: CValuesRef<*>?, ScriptLine: CValuesRef<*>?, Source: CValuesRef<*>?, Description: CValuesRef<*>?, ResultCode: CValuesRef<*>?, IsError: CValuesRef<*>?): Int = memScoped { GetXMLErrorInfo(LineNumber?.getPointer(this), ScriptLine?.getPointer(this), Source?.getPointer(this), Description?.getPointer(this), ResultCode?.getPointer(this), IsError?.getPointer(this)) }
    fun SetTextFeedback(Feedback: CPointer<*>?, WasSuccessful: Short): Int = checkHresult(abiISpeechRecoResultDispatch_19(ptr, Feedback, WasSuccessful))
    fun SetTextFeedback(Feedback: CValuesRef<*>?, WasSuccessful: Short): Int = memScoped { SetTextFeedback(Feedback?.getPointer(this), WasSuccessful) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6d60eb64u, 0xacedu, 0x40a6u, 0xbbf34e557f71dee2uL)
    }
}

interface ISpeechRecoResultDispatchImpl : windows.win32.system.com.IDispatchImpl {
    fun get_RecoContext(RecoContext: COpaquePointer?): Int
    fun get_Times(Times: COpaquePointer?): Int
    fun putref_AudioFormat(Format: COpaquePointer?): Int
    fun get_AudioFormat(Format: COpaquePointer?): Int
    fun get_PhraseInfo(PhraseInfo: COpaquePointer?): Int
    fun Alternates(RequestCount: Int, StartElement: Int, Elements: Int, Alternates: COpaquePointer?): Int
    fun Audio(StartElement: Int, Elements: Int, Stream: COpaquePointer?): Int
    fun SpeakAudio(StartElement: Int, Elements: Int, Flags: Int, StreamNumber: COpaquePointer?): Int
    fun SaveToMemory(ResultBlock: COpaquePointer?): Int
    fun DiscardResultInfo(ValueTypes: Int): Int
    fun GetXMLResult(Options: Int, pResult: COpaquePointer?): Int
    fun GetXMLErrorInfo(LineNumber: COpaquePointer?, ScriptLine: COpaquePointer?, Source: COpaquePointer?, Description: COpaquePointer?, ResultCode: COpaquePointer?, IsError: COpaquePointer?): Int
    fun SetTextFeedback(Feedback: COpaquePointer?, WasSuccessful: Short): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6d60eb64u, 0xacedu, 0x40a6u, 0xbbf34e557f71dee2uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x6d60eb64u, 0xacedu, 0x40a6u, 0xbbf34e557f71dee2uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechRecoResultDispatchImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISpeechRecoResultDispatchImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISpeechRecoResultDispatchImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISpeechRecoResultDispatchImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechRecoResultDispatchImpl).get_RecoContext(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechRecoResultDispatchImpl).get_Times(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechRecoResultDispatchImpl).putref_AudioFormat(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechRecoResultDispatchImpl).get_AudioFormat(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechRecoResultDispatchImpl).get_PhraseInfo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as ISpeechRecoResultDispatchImpl).Alternates(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as ISpeechRecoResultDispatchImpl).Audio(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as ISpeechRecoResultDispatchImpl).SpeakAudio(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechRecoResultDispatchImpl).SaveToMemory(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ISpeechRecoResultDispatchImpl).DiscardResultInfo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ISpeechRecoResultDispatchImpl).GetXMLResult(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as ISpeechRecoResultDispatchImpl).GetXMLErrorInfo(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Short -> implemented(self) { (it as ISpeechRecoResultDispatchImpl).SetTextFeedback(a0, a1) } },
            ))
        }
    }
}

private fun abiISpeechRecoResultTimes_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechRecoResultTimes_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechRecoResultTimes_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechRecoResultTimes_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ISpeechRecoResultTimes(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_StreamTime(Time: CPointer<*>?): Int = checkHresult(abiISpeechRecoResultTimes_7(ptr, Time))
    fun get_StreamTime(Time: CValuesRef<*>?): Int = memScoped { get_StreamTime(Time?.getPointer(this)) }
    fun get_Length(Length: CPointer<*>?): Int = checkHresult(abiISpeechRecoResultTimes_8(ptr, Length))
    fun get_Length(Length: CValuesRef<*>?): Int = memScoped { get_Length(Length?.getPointer(this)) }
    fun get_TickCount(TickCount: CPointer<*>?): Int = checkHresult(abiISpeechRecoResultTimes_9(ptr, TickCount))
    fun get_TickCount(TickCount: CValuesRef<*>?): Int = memScoped { get_TickCount(TickCount?.getPointer(this)) }
    fun get_OffsetFromStart(OffsetFromStart: CPointer<*>?): Int = checkHresult(abiISpeechRecoResultTimes_10(ptr, OffsetFromStart))
    fun get_OffsetFromStart(OffsetFromStart: CValuesRef<*>?): Int = memScoped { get_OffsetFromStart(OffsetFromStart?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x62b3b8fbu, 0xf6e7u, 0x41beu, 0xbdcb056b1c29efc0uL)
    }
}

interface ISpeechRecoResultTimesImpl : windows.win32.system.com.IDispatchImpl {
    fun get_StreamTime(Time: COpaquePointer?): Int
    fun get_Length(Length: COpaquePointer?): Int
    fun get_TickCount(TickCount: COpaquePointer?): Int
    fun get_OffsetFromStart(OffsetFromStart: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x62b3b8fbu, 0xf6e7u, 0x41beu, 0xbdcb056b1c29efc0uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x62b3b8fbu, 0xf6e7u, 0x41beu, 0xbdcb056b1c29efc0uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechRecoResultTimesImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISpeechRecoResultTimesImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISpeechRecoResultTimesImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISpeechRecoResultTimesImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechRecoResultTimesImpl).get_StreamTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechRecoResultTimesImpl).get_Length(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechRecoResultTimesImpl).get_TickCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechRecoResultTimesImpl).get_OffsetFromStart(a0) } },
            ))
        }
    }
}

private fun abiISpeechRecognizer_7_47662(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechRecognizer_8_47663(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechRecognizer_9_47664(self: COpaquePointer?, a0: Short): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiISpeechRecognizer_10_47665(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechRecognizer_11_47666(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechRecognizer_12_47667(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechRecognizer_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechRecognizer_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechRecognizer_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechRecognizer_16(self: COpaquePointer?, a0: Int): Int = method(self, 16).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiISpeechRecognizer_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechRecognizer_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechRecognizer_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechRecognizer_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechRecognizer_21(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>, a1: CPointer<*>?, a2: Int): Int = memScoped { method(self, 21).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a1), a2) }

private fun abiISpeechRecognizer_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechRecognizer_23(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiISpeechRecognizer_24(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiISpeechRecognizer_25(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiISpeechRecognizer_26(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiISpeechRecognizer_27(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiISpeechRecognizer_28(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiISpeechRecognizer_29(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2), address(a3))

private fun abiISpeechRecognizer_30(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiISpeechRecognizer_31(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiISpeechRecognizer_32(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 32).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

open class ISpeechRecognizer(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun putref_Recognizer(Recognizer: CPointer<*>?): Int = checkHresult(abiISpeechRecognizer_7_47662(ptr, Recognizer))
    fun putref_Recognizer(Recognizer: CValuesRef<*>?): Int = memScoped { putref_Recognizer(Recognizer?.getPointer(this)) }
    fun get_Recognizer(Recognizer: CPointer<*>?): Int = checkHresult(abiISpeechRecognizer_8_47663(ptr, Recognizer))
    fun get_Recognizer(Recognizer: CValuesRef<*>?): Int = memScoped { get_Recognizer(Recognizer?.getPointer(this)) }
    fun put_AllowAudioInputFormatChangesOnNextSet(Allow: Short): Int = checkHresult(abiISpeechRecognizer_9_47664(ptr, Allow))
    fun get_AllowAudioInputFormatChangesOnNextSet(Allow: CPointer<*>?): Int = checkHresult(abiISpeechRecognizer_10_47665(ptr, Allow))
    fun get_AllowAudioInputFormatChangesOnNextSet(Allow: CValuesRef<*>?): Int = memScoped { get_AllowAudioInputFormatChangesOnNextSet(Allow?.getPointer(this)) }
    fun putref_AudioInput(AudioInput: CPointer<*>?): Int = checkHresult(abiISpeechRecognizer_11_47666(ptr, AudioInput))
    fun putref_AudioInput(AudioInput: CValuesRef<*>?): Int = memScoped { putref_AudioInput(AudioInput?.getPointer(this)) }
    fun get_AudioInput(AudioInput: CPointer<*>?): Int = checkHresult(abiISpeechRecognizer_12_47667(ptr, AudioInput))
    fun get_AudioInput(AudioInput: CValuesRef<*>?): Int = memScoped { get_AudioInput(AudioInput?.getPointer(this)) }
    fun putref_AudioInputStream(AudioInputStream: CPointer<*>?): Int = checkHresult(abiISpeechRecognizer_13(ptr, AudioInputStream))
    fun putref_AudioInputStream(AudioInputStream: CValuesRef<*>?): Int = memScoped { putref_AudioInputStream(AudioInputStream?.getPointer(this)) }
    fun get_AudioInputStream(AudioInputStream: CPointer<*>?): Int = checkHresult(abiISpeechRecognizer_14(ptr, AudioInputStream))
    fun get_AudioInputStream(AudioInputStream: CValuesRef<*>?): Int = memScoped { get_AudioInputStream(AudioInputStream?.getPointer(this)) }
    fun get_IsShared(Shared: CPointer<*>?): Int = checkHresult(abiISpeechRecognizer_15(ptr, Shared))
    fun get_IsShared(Shared: CValuesRef<*>?): Int = memScoped { get_IsShared(Shared?.getPointer(this)) }
    fun put_State(State: Int): Int = checkHresult(abiISpeechRecognizer_16(ptr, State))
    fun get_State(State: CPointer<*>?): Int = checkHresult(abiISpeechRecognizer_17(ptr, State))
    fun get_State(State: CValuesRef<*>?): Int = memScoped { get_State(State?.getPointer(this)) }
    fun get_Status(Status: CPointer<*>?): Int = checkHresult(abiISpeechRecognizer_18(ptr, Status))
    fun get_Status(Status: CValuesRef<*>?): Int = memScoped { get_Status(Status?.getPointer(this)) }
    fun putref_Profile(Profile: CPointer<*>?): Int = checkHresult(abiISpeechRecognizer_19(ptr, Profile))
    fun putref_Profile(Profile: CValuesRef<*>?): Int = memScoped { putref_Profile(Profile?.getPointer(this)) }
    fun get_Profile(Profile: CPointer<*>?): Int = checkHresult(abiISpeechRecognizer_20(ptr, Profile))
    fun get_Profile(Profile: CValuesRef<*>?): Int = memScoped { get_Profile(Profile?.getPointer(this)) }
    fun EmulateRecognition(TextElements: CValue<windows.win32.system.variant.VARIANT>, ElementDisplayAttributes: CPointer<*>?, LanguageId: Int): Int = checkHresult(abiISpeechRecognizer_21(ptr, TextElements, ElementDisplayAttributes, LanguageId))
    fun EmulateRecognition(TextElements: CValue<windows.win32.system.variant.VARIANT>, ElementDisplayAttributes: CValuesRef<*>?, LanguageId: Int): Int = memScoped { EmulateRecognition(TextElements, ElementDisplayAttributes?.getPointer(this), LanguageId) }
    fun CreateRecoContext(NewContext: CPointer<*>?): Int = checkHresult(abiISpeechRecognizer_22(ptr, NewContext))
    fun CreateRecoContext(NewContext: CValuesRef<*>?): Int = memScoped { CreateRecoContext(NewContext?.getPointer(this)) }
    fun GetFormat(Type: Int, Format: CPointer<*>?): Int = checkHresult(abiISpeechRecognizer_23(ptr, Type, Format))
    fun GetFormat(Type: Int, Format: CValuesRef<*>?): Int = memScoped { GetFormat(Type, Format?.getPointer(this)) }
    fun SetPropertyNumber(Name: CPointer<*>?, Value: Int, Supported: CPointer<*>?): Int = checkHresult(abiISpeechRecognizer_24(ptr, Name, Value, Supported))
    fun SetPropertyNumber(Name: CValuesRef<*>?, Value: Int, Supported: CValuesRef<*>?): Int = memScoped { SetPropertyNumber(Name?.getPointer(this), Value, Supported?.getPointer(this)) }
    fun GetPropertyNumber(Name: CPointer<*>?, Value: CPointer<*>?, Supported: CPointer<*>?): Int = checkHresult(abiISpeechRecognizer_25(ptr, Name, Value, Supported))
    fun GetPropertyNumber(Name: CValuesRef<*>?, Value: CValuesRef<*>?, Supported: CValuesRef<*>?): Int = memScoped { GetPropertyNumber(Name?.getPointer(this), Value?.getPointer(this), Supported?.getPointer(this)) }
    fun SetPropertyString(Name: CPointer<*>?, Value: CPointer<*>?, Supported: CPointer<*>?): Int = checkHresult(abiISpeechRecognizer_26(ptr, Name, Value, Supported))
    fun SetPropertyString(Name: CValuesRef<*>?, Value: CValuesRef<*>?, Supported: CValuesRef<*>?): Int = memScoped { SetPropertyString(Name?.getPointer(this), Value?.getPointer(this), Supported?.getPointer(this)) }
    fun GetPropertyString(Name: CPointer<*>?, Value: CPointer<*>?, Supported: CPointer<*>?): Int = checkHresult(abiISpeechRecognizer_27(ptr, Name, Value, Supported))
    fun GetPropertyString(Name: CValuesRef<*>?, Value: CValuesRef<*>?, Supported: CValuesRef<*>?): Int = memScoped { GetPropertyString(Name?.getPointer(this), Value?.getPointer(this), Supported?.getPointer(this)) }
    fun IsUISupported(TypeOfUI: CPointer<*>?, ExtraData: CPointer<*>?, Supported: CPointer<*>?): Int = checkHresult(abiISpeechRecognizer_28(ptr, TypeOfUI, ExtraData, Supported))
    fun IsUISupported(TypeOfUI: CValuesRef<*>?, ExtraData: CValuesRef<*>?, Supported: CValuesRef<*>?): Int = memScoped { IsUISupported(TypeOfUI?.getPointer(this), ExtraData?.getPointer(this), Supported?.getPointer(this)) }
    fun DisplayUI(hWndParent: Int, Title: CPointer<*>?, TypeOfUI: CPointer<*>?, ExtraData: CPointer<*>?): Int = checkHresult(abiISpeechRecognizer_29(ptr, hWndParent, Title, TypeOfUI, ExtraData))
    fun DisplayUI(hWndParent: Int, Title: CValuesRef<*>?, TypeOfUI: CValuesRef<*>?, ExtraData: CValuesRef<*>?): Int = memScoped { DisplayUI(hWndParent, Title?.getPointer(this), TypeOfUI?.getPointer(this), ExtraData?.getPointer(this)) }
    fun GetRecognizers(RequiredAttributes: CPointer<*>?, OptionalAttributes: CPointer<*>?, ObjectTokens: CPointer<*>?): Int = checkHresult(abiISpeechRecognizer_30(ptr, RequiredAttributes, OptionalAttributes, ObjectTokens))
    fun GetRecognizers(RequiredAttributes: CValuesRef<*>?, OptionalAttributes: CValuesRef<*>?, ObjectTokens: CValuesRef<*>?): Int = memScoped { GetRecognizers(RequiredAttributes?.getPointer(this), OptionalAttributes?.getPointer(this), ObjectTokens?.getPointer(this)) }
    fun GetAudioInputs(RequiredAttributes: CPointer<*>?, OptionalAttributes: CPointer<*>?, ObjectTokens: CPointer<*>?): Int = checkHresult(abiISpeechRecognizer_31(ptr, RequiredAttributes, OptionalAttributes, ObjectTokens))
    fun GetAudioInputs(RequiredAttributes: CValuesRef<*>?, OptionalAttributes: CValuesRef<*>?, ObjectTokens: CValuesRef<*>?): Int = memScoped { GetAudioInputs(RequiredAttributes?.getPointer(this), OptionalAttributes?.getPointer(this), ObjectTokens?.getPointer(this)) }
    fun GetProfiles(RequiredAttributes: CPointer<*>?, OptionalAttributes: CPointer<*>?, ObjectTokens: CPointer<*>?): Int = checkHresult(abiISpeechRecognizer_32(ptr, RequiredAttributes, OptionalAttributes, ObjectTokens))
    fun GetProfiles(RequiredAttributes: CValuesRef<*>?, OptionalAttributes: CValuesRef<*>?, ObjectTokens: CValuesRef<*>?): Int = memScoped { GetProfiles(RequiredAttributes?.getPointer(this), OptionalAttributes?.getPointer(this), ObjectTokens?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2d5f1c0cu, 0xbd75u, 0x4b08u, 0x94783b11fea2586cuL)
    }
}

interface ISpeechRecognizerImpl : windows.win32.system.com.IDispatchImpl {
    fun putref_Recognizer(Recognizer: COpaquePointer?): Int
    fun get_Recognizer(Recognizer: COpaquePointer?): Int
    fun put_AllowAudioInputFormatChangesOnNextSet(Allow: Short): Int
    fun get_AllowAudioInputFormatChangesOnNextSet(Allow: COpaquePointer?): Int
    fun putref_AudioInput(AudioInput: COpaquePointer?): Int
    fun get_AudioInput(AudioInput: COpaquePointer?): Int
    fun putref_AudioInputStream(AudioInputStream: COpaquePointer?): Int
    fun get_AudioInputStream(AudioInputStream: COpaquePointer?): Int
    fun get_IsShared(Shared: COpaquePointer?): Int
    fun put_State(State: Int): Int
    fun get_State(State: COpaquePointer?): Int
    fun get_Status(Status: COpaquePointer?): Int
    fun putref_Profile(Profile: COpaquePointer?): Int
    fun get_Profile(Profile: COpaquePointer?): Int
    fun CreateRecoContext(NewContext: COpaquePointer?): Int
    fun GetFormat(Type: Int, Format: COpaquePointer?): Int
    fun SetPropertyNumber(Name: COpaquePointer?, Value: Int, Supported: COpaquePointer?): Int
    fun GetPropertyNumber(Name: COpaquePointer?, Value: COpaquePointer?, Supported: COpaquePointer?): Int
    fun SetPropertyString(Name: COpaquePointer?, Value: COpaquePointer?, Supported: COpaquePointer?): Int
    fun GetPropertyString(Name: COpaquePointer?, Value: COpaquePointer?, Supported: COpaquePointer?): Int
    fun IsUISupported(TypeOfUI: COpaquePointer?, ExtraData: COpaquePointer?, Supported: COpaquePointer?): Int
    fun DisplayUI(hWndParent: Int, Title: COpaquePointer?, TypeOfUI: COpaquePointer?, ExtraData: COpaquePointer?): Int
    fun GetRecognizers(RequiredAttributes: COpaquePointer?, OptionalAttributes: COpaquePointer?, ObjectTokens: COpaquePointer?): Int
    fun GetAudioInputs(RequiredAttributes: COpaquePointer?, OptionalAttributes: COpaquePointer?, ObjectTokens: COpaquePointer?): Int
    fun GetProfiles(RequiredAttributes: COpaquePointer?, OptionalAttributes: COpaquePointer?, ObjectTokens: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2d5f1c0cu, 0xbd75u, 0x4b08u, 0x94783b11fea2586cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2d5f1c0cu, 0xbd75u, 0x4b08u, 0x94783b11fea2586cuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechRecognizerImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISpeechRecognizerImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISpeechRecognizerImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISpeechRecognizerImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechRecognizerImpl).putref_Recognizer(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechRecognizerImpl).get_Recognizer(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as ISpeechRecognizerImpl).put_AllowAudioInputFormatChangesOnNextSet(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechRecognizerImpl).get_AllowAudioInputFormatChangesOnNextSet(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechRecognizerImpl).putref_AudioInput(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechRecognizerImpl).get_AudioInput(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechRecognizerImpl).putref_AudioInputStream(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechRecognizerImpl).get_AudioInputStream(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechRecognizerImpl).get_IsShared(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ISpeechRecognizerImpl).put_State(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechRecognizerImpl).get_State(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechRecognizerImpl).get_Status(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechRecognizerImpl).putref_Profile(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechRecognizerImpl).get_Profile(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechRecognizerImpl).CreateRecoContext(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ISpeechRecognizerImpl).GetFormat(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as ISpeechRecognizerImpl).SetPropertyNumber(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ISpeechRecognizerImpl).GetPropertyNumber(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ISpeechRecognizerImpl).SetPropertyString(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ISpeechRecognizerImpl).GetPropertyString(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ISpeechRecognizerImpl).IsUISupported(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ISpeechRecognizerImpl).DisplayUI(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ISpeechRecognizerImpl).GetRecognizers(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ISpeechRecognizerImpl).GetAudioInputs(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ISpeechRecognizerImpl).GetProfiles(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiISpeechRecognizerStatus_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechRecognizerStatus_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechRecognizerStatus_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechRecognizerStatus_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechRecognizerStatus_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechRecognizerStatus_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ISpeechRecognizerStatus(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_AudioStatus(AudioStatus: CPointer<*>?): Int = checkHresult(abiISpeechRecognizerStatus_7(ptr, AudioStatus))
    fun get_AudioStatus(AudioStatus: CValuesRef<*>?): Int = memScoped { get_AudioStatus(AudioStatus?.getPointer(this)) }
    fun get_CurrentStreamPosition(pCurrentStreamPos: CPointer<*>?): Int = checkHresult(abiISpeechRecognizerStatus_8(ptr, pCurrentStreamPos))
    fun get_CurrentStreamPosition(pCurrentStreamPos: CValuesRef<*>?): Int = memScoped { get_CurrentStreamPosition(pCurrentStreamPos?.getPointer(this)) }
    fun get_CurrentStreamNumber(StreamNumber: CPointer<*>?): Int = checkHresult(abiISpeechRecognizerStatus_9(ptr, StreamNumber))
    fun get_CurrentStreamNumber(StreamNumber: CValuesRef<*>?): Int = memScoped { get_CurrentStreamNumber(StreamNumber?.getPointer(this)) }
    fun get_NumberOfActiveRules(NumberOfActiveRules: CPointer<*>?): Int = checkHresult(abiISpeechRecognizerStatus_10(ptr, NumberOfActiveRules))
    fun get_NumberOfActiveRules(NumberOfActiveRules: CValuesRef<*>?): Int = memScoped { get_NumberOfActiveRules(NumberOfActiveRules?.getPointer(this)) }
    fun get_ClsidEngine(ClsidEngine: CPointer<*>?): Int = checkHresult(abiISpeechRecognizerStatus_11(ptr, ClsidEngine))
    fun get_ClsidEngine(ClsidEngine: CValuesRef<*>?): Int = memScoped { get_ClsidEngine(ClsidEngine?.getPointer(this)) }
    fun get_SupportedLanguages(SupportedLanguages: CPointer<*>?): Int = checkHresult(abiISpeechRecognizerStatus_12(ptr, SupportedLanguages))
    fun get_SupportedLanguages(SupportedLanguages: CValuesRef<*>?): Int = memScoped { get_SupportedLanguages(SupportedLanguages?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbff9e781u, 0x53ecu, 0x484eu, 0xbb8a0e1b5551e35cuL)
    }
}

interface ISpeechRecognizerStatusImpl : windows.win32.system.com.IDispatchImpl {
    fun get_AudioStatus(AudioStatus: COpaquePointer?): Int
    fun get_CurrentStreamPosition(pCurrentStreamPos: COpaquePointer?): Int
    fun get_CurrentStreamNumber(StreamNumber: COpaquePointer?): Int
    fun get_NumberOfActiveRules(NumberOfActiveRules: COpaquePointer?): Int
    fun get_ClsidEngine(ClsidEngine: COpaquePointer?): Int
    fun get_SupportedLanguages(SupportedLanguages: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbff9e781u, 0x53ecu, 0x484eu, 0xbb8a0e1b5551e35cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xbff9e781u, 0x53ecu, 0x484eu, 0xbb8a0e1b5551e35cuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechRecognizerStatusImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISpeechRecognizerStatusImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISpeechRecognizerStatusImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISpeechRecognizerStatusImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechRecognizerStatusImpl).get_AudioStatus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechRecognizerStatusImpl).get_CurrentStreamPosition(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechRecognizerStatusImpl).get_CurrentStreamNumber(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechRecognizerStatusImpl).get_NumberOfActiveRules(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechRecognizerStatusImpl).get_ClsidEngine(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechRecognizerStatusImpl).get_SupportedLanguages(a0) } },
            ))
        }
    }
}

private fun abiISpeechResourceLoader_7(self: COpaquePointer?, a0: CPointer<*>?, a1: Short, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3), address(a4), address(a5))

private fun abiISpeechResourceLoader_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiISpeechResourceLoader_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ISpeechResourceLoader(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun LoadResource(bstrResourceUri: CPointer<*>?, fAlwaysReload: Short, pStream: CPointer<*>?, pbstrMIMEType: CPointer<*>?, pfModified: CPointer<*>?, pbstrRedirectUrl: CPointer<*>?): Int = checkHresult(abiISpeechResourceLoader_7(ptr, bstrResourceUri, fAlwaysReload, pStream, pbstrMIMEType, pfModified, pbstrRedirectUrl))
    fun LoadResource(bstrResourceUri: CValuesRef<*>?, fAlwaysReload: Short, pStream: CValuesRef<*>?, pbstrMIMEType: CValuesRef<*>?, pfModified: CValuesRef<*>?, pbstrRedirectUrl: CValuesRef<*>?): Int = memScoped { LoadResource(bstrResourceUri?.getPointer(this), fAlwaysReload, pStream?.getPointer(this), pbstrMIMEType?.getPointer(this), pfModified?.getPointer(this), pbstrRedirectUrl?.getPointer(this)) }
    fun GetLocalCopy(bstrResourceUri: CPointer<*>?, pbstrLocalPath: CPointer<*>?, pbstrMIMEType: CPointer<*>?, pbstrRedirectUrl: CPointer<*>?): Int = checkHresult(abiISpeechResourceLoader_8(ptr, bstrResourceUri, pbstrLocalPath, pbstrMIMEType, pbstrRedirectUrl))
    fun GetLocalCopy(bstrResourceUri: CValuesRef<*>?, pbstrLocalPath: CValuesRef<*>?, pbstrMIMEType: CValuesRef<*>?, pbstrRedirectUrl: CValuesRef<*>?): Int = memScoped { GetLocalCopy(bstrResourceUri?.getPointer(this), pbstrLocalPath?.getPointer(this), pbstrMIMEType?.getPointer(this), pbstrRedirectUrl?.getPointer(this)) }
    fun ReleaseLocalCopy(pbstrLocalPath: CPointer<*>?): Int = checkHresult(abiISpeechResourceLoader_9(ptr, pbstrLocalPath))
    fun ReleaseLocalCopy(pbstrLocalPath: CValuesRef<*>?): Int = memScoped { ReleaseLocalCopy(pbstrLocalPath?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb9ac5783u, 0xfcd0u, 0x4b21u, 0xb119b4f8da8fd2c3uL)
    }
}

interface ISpeechResourceLoaderImpl : windows.win32.system.com.IDispatchImpl {
    fun LoadResource(bstrResourceUri: COpaquePointer?, fAlwaysReload: Short, pStream: COpaquePointer?, pbstrMIMEType: COpaquePointer?, pfModified: COpaquePointer?, pbstrRedirectUrl: COpaquePointer?): Int
    fun GetLocalCopy(bstrResourceUri: COpaquePointer?, pbstrLocalPath: COpaquePointer?, pbstrMIMEType: COpaquePointer?, pbstrRedirectUrl: COpaquePointer?): Int
    fun ReleaseLocalCopy(pbstrLocalPath: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb9ac5783u, 0xfcd0u, 0x4b21u, 0xb119b4f8da8fd2c3uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb9ac5783u, 0xfcd0u, 0x4b21u, 0xb119b4f8da8fd2c3uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechResourceLoaderImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISpeechResourceLoaderImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISpeechResourceLoaderImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISpeechResourceLoaderImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Short, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as ISpeechResourceLoaderImpl).LoadResource(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ISpeechResourceLoaderImpl).GetLocalCopy(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechResourceLoaderImpl).ReleaseLocalCopy(a0) } },
            ))
        }
    }
}

private fun abiISpeechTextSelectionInformation_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiISpeechTextSelectionInformation_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechTextSelectionInformation_9(self: COpaquePointer?, a0: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiISpeechTextSelectionInformation_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechTextSelectionInformation_11(self: COpaquePointer?, a0: Int): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiISpeechTextSelectionInformation_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechTextSelectionInformation_13(self: COpaquePointer?, a0: Int): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiISpeechTextSelectionInformation_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ISpeechTextSelectionInformation(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun put_ActiveOffset(ActiveOffset: Int): Int = checkHresult(abiISpeechTextSelectionInformation_7(ptr, ActiveOffset))
    fun get_ActiveOffset(ActiveOffset: CPointer<*>?): Int = checkHresult(abiISpeechTextSelectionInformation_8(ptr, ActiveOffset))
    fun get_ActiveOffset(ActiveOffset: CValuesRef<*>?): Int = memScoped { get_ActiveOffset(ActiveOffset?.getPointer(this)) }
    fun put_ActiveLength(ActiveLength: Int): Int = checkHresult(abiISpeechTextSelectionInformation_9(ptr, ActiveLength))
    fun get_ActiveLength(ActiveLength: CPointer<*>?): Int = checkHresult(abiISpeechTextSelectionInformation_10(ptr, ActiveLength))
    fun get_ActiveLength(ActiveLength: CValuesRef<*>?): Int = memScoped { get_ActiveLength(ActiveLength?.getPointer(this)) }
    fun put_SelectionOffset(SelectionOffset: Int): Int = checkHresult(abiISpeechTextSelectionInformation_11(ptr, SelectionOffset))
    fun get_SelectionOffset(SelectionOffset: CPointer<*>?): Int = checkHresult(abiISpeechTextSelectionInformation_12(ptr, SelectionOffset))
    fun get_SelectionOffset(SelectionOffset: CValuesRef<*>?): Int = memScoped { get_SelectionOffset(SelectionOffset?.getPointer(this)) }
    fun put_SelectionLength(SelectionLength: Int): Int = checkHresult(abiISpeechTextSelectionInformation_13(ptr, SelectionLength))
    fun get_SelectionLength(SelectionLength: CPointer<*>?): Int = checkHresult(abiISpeechTextSelectionInformation_14(ptr, SelectionLength))
    fun get_SelectionLength(SelectionLength: CValuesRef<*>?): Int = memScoped { get_SelectionLength(SelectionLength?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3b9c7e7au, 0x6eeeu, 0x4dedu, 0x909211657279adbeuL)
    }
}

interface ISpeechTextSelectionInformationImpl : windows.win32.system.com.IDispatchImpl {
    fun put_ActiveOffset(ActiveOffset: Int): Int
    fun get_ActiveOffset(ActiveOffset: COpaquePointer?): Int
    fun put_ActiveLength(ActiveLength: Int): Int
    fun get_ActiveLength(ActiveLength: COpaquePointer?): Int
    fun put_SelectionOffset(SelectionOffset: Int): Int
    fun get_SelectionOffset(SelectionOffset: COpaquePointer?): Int
    fun put_SelectionLength(SelectionLength: Int): Int
    fun get_SelectionLength(SelectionLength: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3b9c7e7au, 0x6eeeu, 0x4dedu, 0x909211657279adbeuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3b9c7e7au, 0x6eeeu, 0x4dedu, 0x909211657279adbeuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechTextSelectionInformationImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISpeechTextSelectionInformationImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISpeechTextSelectionInformationImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISpeechTextSelectionInformationImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ISpeechTextSelectionInformationImpl).put_ActiveOffset(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechTextSelectionInformationImpl).get_ActiveOffset(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ISpeechTextSelectionInformationImpl).put_ActiveLength(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechTextSelectionInformationImpl).get_ActiveLength(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ISpeechTextSelectionInformationImpl).put_SelectionOffset(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechTextSelectionInformationImpl).get_SelectionOffset(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ISpeechTextSelectionInformationImpl).put_SelectionLength(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechTextSelectionInformationImpl).get_SelectionLength(a0) } },
            ))
        }
    }
}

private fun abiISpeechVoice_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechVoice_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechVoice_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechVoice_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechVoice_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechVoice_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechVoice_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechVoice_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechVoice_15(self: COpaquePointer?, a0: Int): Int = method(self, 15).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiISpeechVoice_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechVoice_17(self: COpaquePointer?, a0: Int): Int = method(self, 17).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiISpeechVoice_18(self: COpaquePointer?, a0: Short): Int = method(self, 18).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiISpeechVoice_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechVoice_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechVoice_21(self: COpaquePointer?, a0: Int): Int = method(self, 21).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiISpeechVoice_22(self: COpaquePointer?, a0: Int): Int = method(self, 22).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiISpeechVoice_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechVoice_24(self: COpaquePointer?, a0: Int): Int = method(self, 24).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiISpeechVoice_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechVoice_26(self: COpaquePointer?, a0: Int): Int = method(self, 26).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiISpeechVoice_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechVoice_28(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiISpeechVoice_29(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiISpeechVoice_30(self: COpaquePointer?): Int = method(self, 30).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiISpeechVoice_31(self: COpaquePointer?): Int = method(self, 31).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiISpeechVoice_32(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 32).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiISpeechVoice_33(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 33).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiISpeechVoice_34(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 34).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiISpeechVoice_35(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 35).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiISpeechVoice_36(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 36).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechVoice_37(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 37).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiISpeechVoice_38(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 38).toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2), address(a3))

open class ISpeechVoice(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Status(Status: CPointer<*>?): Int = checkHresult(abiISpeechVoice_7(ptr, Status))
    fun get_Status(Status: CValuesRef<*>?): Int = memScoped { get_Status(Status?.getPointer(this)) }
    fun get_Voice(Voice: CPointer<*>?): Int = checkHresult(abiISpeechVoice_8(ptr, Voice))
    fun get_Voice(Voice: CValuesRef<*>?): Int = memScoped { get_Voice(Voice?.getPointer(this)) }
    fun putref_Voice(Voice: CPointer<*>?): Int = checkHresult(abiISpeechVoice_9(ptr, Voice))
    fun putref_Voice(Voice: CValuesRef<*>?): Int = memScoped { putref_Voice(Voice?.getPointer(this)) }
    fun get_AudioOutput(AudioOutput: CPointer<*>?): Int = checkHresult(abiISpeechVoice_10(ptr, AudioOutput))
    fun get_AudioOutput(AudioOutput: CValuesRef<*>?): Int = memScoped { get_AudioOutput(AudioOutput?.getPointer(this)) }
    fun putref_AudioOutput(AudioOutput: CPointer<*>?): Int = checkHresult(abiISpeechVoice_11(ptr, AudioOutput))
    fun putref_AudioOutput(AudioOutput: CValuesRef<*>?): Int = memScoped { putref_AudioOutput(AudioOutput?.getPointer(this)) }
    fun get_AudioOutputStream(AudioOutputStream: CPointer<*>?): Int = checkHresult(abiISpeechVoice_12(ptr, AudioOutputStream))
    fun get_AudioOutputStream(AudioOutputStream: CValuesRef<*>?): Int = memScoped { get_AudioOutputStream(AudioOutputStream?.getPointer(this)) }
    fun putref_AudioOutputStream(AudioOutputStream: CPointer<*>?): Int = checkHresult(abiISpeechVoice_13(ptr, AudioOutputStream))
    fun putref_AudioOutputStream(AudioOutputStream: CValuesRef<*>?): Int = memScoped { putref_AudioOutputStream(AudioOutputStream?.getPointer(this)) }
    fun get_Rate(Rate: CPointer<*>?): Int = checkHresult(abiISpeechVoice_14(ptr, Rate))
    fun get_Rate(Rate: CValuesRef<*>?): Int = memScoped { get_Rate(Rate?.getPointer(this)) }
    fun put_Rate(Rate: Int): Int = checkHresult(abiISpeechVoice_15(ptr, Rate))
    fun get_Volume(Volume: CPointer<*>?): Int = checkHresult(abiISpeechVoice_16(ptr, Volume))
    fun get_Volume(Volume: CValuesRef<*>?): Int = memScoped { get_Volume(Volume?.getPointer(this)) }
    fun put_Volume(Volume: Int): Int = checkHresult(abiISpeechVoice_17(ptr, Volume))
    fun put_AllowAudioOutputFormatChangesOnNextSet(Allow: Short): Int = checkHresult(abiISpeechVoice_18(ptr, Allow))
    fun get_AllowAudioOutputFormatChangesOnNextSet(Allow: CPointer<*>?): Int = checkHresult(abiISpeechVoice_19(ptr, Allow))
    fun get_AllowAudioOutputFormatChangesOnNextSet(Allow: CValuesRef<*>?): Int = memScoped { get_AllowAudioOutputFormatChangesOnNextSet(Allow?.getPointer(this)) }
    fun get_EventInterests(EventInterestFlags: CPointer<*>?): Int = checkHresult(abiISpeechVoice_20(ptr, EventInterestFlags))
    fun get_EventInterests(EventInterestFlags: CValuesRef<*>?): Int = memScoped { get_EventInterests(EventInterestFlags?.getPointer(this)) }
    fun put_EventInterests(EventInterestFlags: Int): Int = checkHresult(abiISpeechVoice_21(ptr, EventInterestFlags))
    fun put_Priority(Priority: Int): Int = checkHresult(abiISpeechVoice_22(ptr, Priority))
    fun get_Priority(Priority: CPointer<*>?): Int = checkHresult(abiISpeechVoice_23(ptr, Priority))
    fun get_Priority(Priority: CValuesRef<*>?): Int = memScoped { get_Priority(Priority?.getPointer(this)) }
    fun put_AlertBoundary(Boundary: Int): Int = checkHresult(abiISpeechVoice_24(ptr, Boundary))
    fun get_AlertBoundary(Boundary: CPointer<*>?): Int = checkHresult(abiISpeechVoice_25(ptr, Boundary))
    fun get_AlertBoundary(Boundary: CValuesRef<*>?): Int = memScoped { get_AlertBoundary(Boundary?.getPointer(this)) }
    fun put_SynchronousSpeakTimeout(msTimeout: Int): Int = checkHresult(abiISpeechVoice_26(ptr, msTimeout))
    fun get_SynchronousSpeakTimeout(msTimeout: CPointer<*>?): Int = checkHresult(abiISpeechVoice_27(ptr, msTimeout))
    fun get_SynchronousSpeakTimeout(msTimeout: CValuesRef<*>?): Int = memScoped { get_SynchronousSpeakTimeout(msTimeout?.getPointer(this)) }
    fun Speak(Text: CPointer<*>?, Flags: Int, StreamNumber: CPointer<*>?): Int = checkHresult(abiISpeechVoice_28(ptr, Text, Flags, StreamNumber))
    fun Speak(Text: CValuesRef<*>?, Flags: Int, StreamNumber: CValuesRef<*>?): Int = memScoped { Speak(Text?.getPointer(this), Flags, StreamNumber?.getPointer(this)) }
    fun SpeakStream(Stream: CPointer<*>?, Flags: Int, StreamNumber: CPointer<*>?): Int = checkHresult(abiISpeechVoice_29(ptr, Stream, Flags, StreamNumber))
    fun SpeakStream(Stream: CValuesRef<*>?, Flags: Int, StreamNumber: CValuesRef<*>?): Int = memScoped { SpeakStream(Stream?.getPointer(this), Flags, StreamNumber?.getPointer(this)) }
    fun Pause(): Int = checkHresult(abiISpeechVoice_30(ptr))
    fun Resume(): Int = checkHresult(abiISpeechVoice_31(ptr))
    fun Skip(Type: CPointer<*>?, NumItems: Int, NumSkipped: CPointer<*>?): Int = checkHresult(abiISpeechVoice_32(ptr, Type, NumItems, NumSkipped))
    fun Skip(Type: CValuesRef<*>?, NumItems: Int, NumSkipped: CValuesRef<*>?): Int = memScoped { Skip(Type?.getPointer(this), NumItems, NumSkipped?.getPointer(this)) }
    fun GetVoices(RequiredAttributes: CPointer<*>?, OptionalAttributes: CPointer<*>?, ObjectTokens: CPointer<*>?): Int = checkHresult(abiISpeechVoice_33(ptr, RequiredAttributes, OptionalAttributes, ObjectTokens))
    fun GetVoices(RequiredAttributes: CValuesRef<*>?, OptionalAttributes: CValuesRef<*>?, ObjectTokens: CValuesRef<*>?): Int = memScoped { GetVoices(RequiredAttributes?.getPointer(this), OptionalAttributes?.getPointer(this), ObjectTokens?.getPointer(this)) }
    fun GetAudioOutputs(RequiredAttributes: CPointer<*>?, OptionalAttributes: CPointer<*>?, ObjectTokens: CPointer<*>?): Int = checkHresult(abiISpeechVoice_34(ptr, RequiredAttributes, OptionalAttributes, ObjectTokens))
    fun GetAudioOutputs(RequiredAttributes: CValuesRef<*>?, OptionalAttributes: CValuesRef<*>?, ObjectTokens: CValuesRef<*>?): Int = memScoped { GetAudioOutputs(RequiredAttributes?.getPointer(this), OptionalAttributes?.getPointer(this), ObjectTokens?.getPointer(this)) }
    fun WaitUntilDone(msTimeout: Int, Done: CPointer<*>?): Int = checkHresult(abiISpeechVoice_35(ptr, msTimeout, Done))
    fun WaitUntilDone(msTimeout: Int, Done: CValuesRef<*>?): Int = memScoped { WaitUntilDone(msTimeout, Done?.getPointer(this)) }
    fun SpeakCompleteEvent(Handle: CPointer<*>?): Int = checkHresult(abiISpeechVoice_36(ptr, Handle))
    fun SpeakCompleteEvent(Handle: CValuesRef<*>?): Int = memScoped { SpeakCompleteEvent(Handle?.getPointer(this)) }
    fun IsUISupported(TypeOfUI: CPointer<*>?, ExtraData: CPointer<*>?, Supported: CPointer<*>?): Int = checkHresult(abiISpeechVoice_37(ptr, TypeOfUI, ExtraData, Supported))
    fun IsUISupported(TypeOfUI: CValuesRef<*>?, ExtraData: CValuesRef<*>?, Supported: CValuesRef<*>?): Int = memScoped { IsUISupported(TypeOfUI?.getPointer(this), ExtraData?.getPointer(this), Supported?.getPointer(this)) }
    fun DisplayUI(hWndParent: Int, Title: CPointer<*>?, TypeOfUI: CPointer<*>?, ExtraData: CPointer<*>?): Int = checkHresult(abiISpeechVoice_38(ptr, hWndParent, Title, TypeOfUI, ExtraData))
    fun DisplayUI(hWndParent: Int, Title: CValuesRef<*>?, TypeOfUI: CValuesRef<*>?, ExtraData: CValuesRef<*>?): Int = memScoped { DisplayUI(hWndParent, Title?.getPointer(this), TypeOfUI?.getPointer(this), ExtraData?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x269316d8u, 0x57bdu, 0x11d2u, 0x9eee00c04f797396uL)
    }
}

interface ISpeechVoiceImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Status(Status: COpaquePointer?): Int
    fun get_Voice(Voice: COpaquePointer?): Int
    fun putref_Voice(Voice: COpaquePointer?): Int
    fun get_AudioOutput(AudioOutput: COpaquePointer?): Int
    fun putref_AudioOutput(AudioOutput: COpaquePointer?): Int
    fun get_AudioOutputStream(AudioOutputStream: COpaquePointer?): Int
    fun putref_AudioOutputStream(AudioOutputStream: COpaquePointer?): Int
    fun get_Rate(Rate: COpaquePointer?): Int
    fun put_Rate(Rate: Int): Int
    fun get_Volume(Volume: COpaquePointer?): Int
    fun put_Volume(Volume: Int): Int
    fun put_AllowAudioOutputFormatChangesOnNextSet(Allow: Short): Int
    fun get_AllowAudioOutputFormatChangesOnNextSet(Allow: COpaquePointer?): Int
    fun get_EventInterests(EventInterestFlags: COpaquePointer?): Int
    fun put_EventInterests(EventInterestFlags: Int): Int
    fun put_Priority(Priority: Int): Int
    fun get_Priority(Priority: COpaquePointer?): Int
    fun put_AlertBoundary(Boundary: Int): Int
    fun get_AlertBoundary(Boundary: COpaquePointer?): Int
    fun put_SynchronousSpeakTimeout(msTimeout: Int): Int
    fun get_SynchronousSpeakTimeout(msTimeout: COpaquePointer?): Int
    fun Speak(Text: COpaquePointer?, Flags: Int, StreamNumber: COpaquePointer?): Int
    fun SpeakStream(Stream: COpaquePointer?, Flags: Int, StreamNumber: COpaquePointer?): Int
    fun Pause(): Int
    fun Resume(): Int
    fun Skip(Type: COpaquePointer?, NumItems: Int, NumSkipped: COpaquePointer?): Int
    fun GetVoices(RequiredAttributes: COpaquePointer?, OptionalAttributes: COpaquePointer?, ObjectTokens: COpaquePointer?): Int
    fun GetAudioOutputs(RequiredAttributes: COpaquePointer?, OptionalAttributes: COpaquePointer?, ObjectTokens: COpaquePointer?): Int
    fun WaitUntilDone(msTimeout: Int, Done: COpaquePointer?): Int
    fun SpeakCompleteEvent(Handle: COpaquePointer?): Int
    fun IsUISupported(TypeOfUI: COpaquePointer?, ExtraData: COpaquePointer?, Supported: COpaquePointer?): Int
    fun DisplayUI(hWndParent: Int, Title: COpaquePointer?, TypeOfUI: COpaquePointer?, ExtraData: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x269316d8u, 0x57bdu, 0x11d2u, 0x9eee00c04f797396uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x269316d8u, 0x57bdu, 0x11d2u, 0x9eee00c04f797396uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechVoiceImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISpeechVoiceImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISpeechVoiceImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISpeechVoiceImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechVoiceImpl).get_Status(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechVoiceImpl).get_Voice(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechVoiceImpl).putref_Voice(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechVoiceImpl).get_AudioOutput(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechVoiceImpl).putref_AudioOutput(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechVoiceImpl).get_AudioOutputStream(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechVoiceImpl).putref_AudioOutputStream(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechVoiceImpl).get_Rate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ISpeechVoiceImpl).put_Rate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechVoiceImpl).get_Volume(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ISpeechVoiceImpl).put_Volume(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as ISpeechVoiceImpl).put_AllowAudioOutputFormatChangesOnNextSet(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechVoiceImpl).get_AllowAudioOutputFormatChangesOnNextSet(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechVoiceImpl).get_EventInterests(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ISpeechVoiceImpl).put_EventInterests(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ISpeechVoiceImpl).put_Priority(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechVoiceImpl).get_Priority(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ISpeechVoiceImpl).put_AlertBoundary(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechVoiceImpl).get_AlertBoundary(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ISpeechVoiceImpl).put_SynchronousSpeakTimeout(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechVoiceImpl).get_SynchronousSpeakTimeout(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as ISpeechVoiceImpl).Speak(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as ISpeechVoiceImpl).SpeakStream(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ISpeechVoiceImpl).Pause() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ISpeechVoiceImpl).Resume() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as ISpeechVoiceImpl).Skip(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ISpeechVoiceImpl).GetVoices(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ISpeechVoiceImpl).GetAudioOutputs(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ISpeechVoiceImpl).WaitUntilDone(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechVoiceImpl).SpeakCompleteEvent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ISpeechVoiceImpl).IsUISupported(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ISpeechVoiceImpl).DisplayUI(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiISpeechVoiceStatus_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechVoiceStatus_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechVoiceStatus_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechVoiceStatus_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechVoiceStatus_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechVoiceStatus_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechVoiceStatus_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechVoiceStatus_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechVoiceStatus_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechVoiceStatus_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechVoiceStatus_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechVoiceStatus_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ISpeechVoiceStatus(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_CurrentStreamNumber(StreamNumber: CPointer<*>?): Int = checkHresult(abiISpeechVoiceStatus_7(ptr, StreamNumber))
    fun get_CurrentStreamNumber(StreamNumber: CValuesRef<*>?): Int = memScoped { get_CurrentStreamNumber(StreamNumber?.getPointer(this)) }
    fun get_LastStreamNumberQueued(StreamNumber: CPointer<*>?): Int = checkHresult(abiISpeechVoiceStatus_8(ptr, StreamNumber))
    fun get_LastStreamNumberQueued(StreamNumber: CValuesRef<*>?): Int = memScoped { get_LastStreamNumberQueued(StreamNumber?.getPointer(this)) }
    fun get_LastHResult(HResult: CPointer<*>?): Int = checkHresult(abiISpeechVoiceStatus_9(ptr, HResult))
    fun get_LastHResult(HResult: CValuesRef<*>?): Int = memScoped { get_LastHResult(HResult?.getPointer(this)) }
    fun get_RunningState(State: CPointer<*>?): Int = checkHresult(abiISpeechVoiceStatus_10(ptr, State))
    fun get_RunningState(State: CValuesRef<*>?): Int = memScoped { get_RunningState(State?.getPointer(this)) }
    fun get_InputWordPosition(Position: CPointer<*>?): Int = checkHresult(abiISpeechVoiceStatus_11(ptr, Position))
    fun get_InputWordPosition(Position: CValuesRef<*>?): Int = memScoped { get_InputWordPosition(Position?.getPointer(this)) }
    fun get_InputWordLength(Length: CPointer<*>?): Int = checkHresult(abiISpeechVoiceStatus_12(ptr, Length))
    fun get_InputWordLength(Length: CValuesRef<*>?): Int = memScoped { get_InputWordLength(Length?.getPointer(this)) }
    fun get_InputSentencePosition(Position: CPointer<*>?): Int = checkHresult(abiISpeechVoiceStatus_13(ptr, Position))
    fun get_InputSentencePosition(Position: CValuesRef<*>?): Int = memScoped { get_InputSentencePosition(Position?.getPointer(this)) }
    fun get_InputSentenceLength(Length: CPointer<*>?): Int = checkHresult(abiISpeechVoiceStatus_14(ptr, Length))
    fun get_InputSentenceLength(Length: CValuesRef<*>?): Int = memScoped { get_InputSentenceLength(Length?.getPointer(this)) }
    fun get_LastBookmark(Bookmark: CPointer<*>?): Int = checkHresult(abiISpeechVoiceStatus_15(ptr, Bookmark))
    fun get_LastBookmark(Bookmark: CValuesRef<*>?): Int = memScoped { get_LastBookmark(Bookmark?.getPointer(this)) }
    fun get_LastBookmarkId(BookmarkId: CPointer<*>?): Int = checkHresult(abiISpeechVoiceStatus_16(ptr, BookmarkId))
    fun get_LastBookmarkId(BookmarkId: CValuesRef<*>?): Int = memScoped { get_LastBookmarkId(BookmarkId?.getPointer(this)) }
    fun get_PhonemeId(PhoneId: CPointer<*>?): Int = checkHresult(abiISpeechVoiceStatus_17(ptr, PhoneId))
    fun get_PhonemeId(PhoneId: CValuesRef<*>?): Int = memScoped { get_PhonemeId(PhoneId?.getPointer(this)) }
    fun get_VisemeId(VisemeId: CPointer<*>?): Int = checkHresult(abiISpeechVoiceStatus_18(ptr, VisemeId))
    fun get_VisemeId(VisemeId: CValuesRef<*>?): Int = memScoped { get_VisemeId(VisemeId?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8be47b07u, 0x57f6u, 0x11d2u, 0x9eee00c04f797396uL)
    }
}

interface ISpeechVoiceStatusImpl : windows.win32.system.com.IDispatchImpl {
    fun get_CurrentStreamNumber(StreamNumber: COpaquePointer?): Int
    fun get_LastStreamNumberQueued(StreamNumber: COpaquePointer?): Int
    fun get_LastHResult(HResult: COpaquePointer?): Int
    fun get_RunningState(State: COpaquePointer?): Int
    fun get_InputWordPosition(Position: COpaquePointer?): Int
    fun get_InputWordLength(Length: COpaquePointer?): Int
    fun get_InputSentencePosition(Position: COpaquePointer?): Int
    fun get_InputSentenceLength(Length: COpaquePointer?): Int
    fun get_LastBookmark(Bookmark: COpaquePointer?): Int
    fun get_LastBookmarkId(BookmarkId: COpaquePointer?): Int
    fun get_PhonemeId(PhoneId: COpaquePointer?): Int
    fun get_VisemeId(VisemeId: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8be47b07u, 0x57f6u, 0x11d2u, 0x9eee00c04f797396uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x8be47b07u, 0x57f6u, 0x11d2u, 0x9eee00c04f797396uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechVoiceStatusImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISpeechVoiceStatusImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISpeechVoiceStatusImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISpeechVoiceStatusImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechVoiceStatusImpl).get_CurrentStreamNumber(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechVoiceStatusImpl).get_LastStreamNumberQueued(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechVoiceStatusImpl).get_LastHResult(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechVoiceStatusImpl).get_RunningState(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechVoiceStatusImpl).get_InputWordPosition(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechVoiceStatusImpl).get_InputWordLength(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechVoiceStatusImpl).get_InputSentencePosition(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechVoiceStatusImpl).get_InputSentenceLength(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechVoiceStatusImpl).get_LastBookmark(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechVoiceStatusImpl).get_LastBookmarkId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechVoiceStatusImpl).get_PhonemeId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechVoiceStatusImpl).get_VisemeId(a0) } },
            ))
        }
    }
}

private fun abiISpeechWaveFormatEx_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechWaveFormatEx_8(self: COpaquePointer?, a0: Short): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiISpeechWaveFormatEx_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechWaveFormatEx_10(self: COpaquePointer?, a0: Short): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiISpeechWaveFormatEx_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechWaveFormatEx_12(self: COpaquePointer?, a0: Int): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiISpeechWaveFormatEx_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechWaveFormatEx_14(self: COpaquePointer?, a0: Int): Int = method(self, 14).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiISpeechWaveFormatEx_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechWaveFormatEx_16(self: COpaquePointer?, a0: Short): Int = method(self, 16).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiISpeechWaveFormatEx_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechWaveFormatEx_18(self: COpaquePointer?, a0: Short): Int = method(self, 18).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiISpeechWaveFormatEx_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpeechWaveFormatEx_20(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

open class ISpeechWaveFormatEx(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_FormatTag(FormatTag: CPointer<*>?): Int = checkHresult(abiISpeechWaveFormatEx_7(ptr, FormatTag))
    fun get_FormatTag(FormatTag: CValuesRef<*>?): Int = memScoped { get_FormatTag(FormatTag?.getPointer(this)) }
    fun put_FormatTag(FormatTag: Short): Int = checkHresult(abiISpeechWaveFormatEx_8(ptr, FormatTag))
    fun get_Channels(Channels: CPointer<*>?): Int = checkHresult(abiISpeechWaveFormatEx_9(ptr, Channels))
    fun get_Channels(Channels: CValuesRef<*>?): Int = memScoped { get_Channels(Channels?.getPointer(this)) }
    fun put_Channels(Channels: Short): Int = checkHresult(abiISpeechWaveFormatEx_10(ptr, Channels))
    fun get_SamplesPerSec(SamplesPerSec: CPointer<*>?): Int = checkHresult(abiISpeechWaveFormatEx_11(ptr, SamplesPerSec))
    fun get_SamplesPerSec(SamplesPerSec: CValuesRef<*>?): Int = memScoped { get_SamplesPerSec(SamplesPerSec?.getPointer(this)) }
    fun put_SamplesPerSec(SamplesPerSec: Int): Int = checkHresult(abiISpeechWaveFormatEx_12(ptr, SamplesPerSec))
    fun get_AvgBytesPerSec(AvgBytesPerSec: CPointer<*>?): Int = checkHresult(abiISpeechWaveFormatEx_13(ptr, AvgBytesPerSec))
    fun get_AvgBytesPerSec(AvgBytesPerSec: CValuesRef<*>?): Int = memScoped { get_AvgBytesPerSec(AvgBytesPerSec?.getPointer(this)) }
    fun put_AvgBytesPerSec(AvgBytesPerSec: Int): Int = checkHresult(abiISpeechWaveFormatEx_14(ptr, AvgBytesPerSec))
    fun get_BlockAlign(BlockAlign: CPointer<*>?): Int = checkHresult(abiISpeechWaveFormatEx_15(ptr, BlockAlign))
    fun get_BlockAlign(BlockAlign: CValuesRef<*>?): Int = memScoped { get_BlockAlign(BlockAlign?.getPointer(this)) }
    fun put_BlockAlign(BlockAlign: Short): Int = checkHresult(abiISpeechWaveFormatEx_16(ptr, BlockAlign))
    fun get_BitsPerSample(BitsPerSample: CPointer<*>?): Int = checkHresult(abiISpeechWaveFormatEx_17(ptr, BitsPerSample))
    fun get_BitsPerSample(BitsPerSample: CValuesRef<*>?): Int = memScoped { get_BitsPerSample(BitsPerSample?.getPointer(this)) }
    fun put_BitsPerSample(BitsPerSample: Short): Int = checkHresult(abiISpeechWaveFormatEx_18(ptr, BitsPerSample))
    fun get_ExtraData(ExtraData: CPointer<*>?): Int = checkHresult(abiISpeechWaveFormatEx_19(ptr, ExtraData))
    fun get_ExtraData(ExtraData: CValuesRef<*>?): Int = memScoped { get_ExtraData(ExtraData?.getPointer(this)) }
    fun put_ExtraData(ExtraData: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiISpeechWaveFormatEx_20(ptr, ExtraData))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7a1ef0d5u, 0x1581u, 0x4741u, 0x88e4209a49f11a10uL)
    }
}

interface ISpeechWaveFormatExImpl : windows.win32.system.com.IDispatchImpl {
    fun get_FormatTag(FormatTag: COpaquePointer?): Int
    fun put_FormatTag(FormatTag: Short): Int
    fun get_Channels(Channels: COpaquePointer?): Int
    fun put_Channels(Channels: Short): Int
    fun get_SamplesPerSec(SamplesPerSec: COpaquePointer?): Int
    fun put_SamplesPerSec(SamplesPerSec: Int): Int
    fun get_AvgBytesPerSec(AvgBytesPerSec: COpaquePointer?): Int
    fun put_AvgBytesPerSec(AvgBytesPerSec: Int): Int
    fun get_BlockAlign(BlockAlign: COpaquePointer?): Int
    fun put_BlockAlign(BlockAlign: Short): Int
    fun get_BitsPerSample(BitsPerSample: COpaquePointer?): Int
    fun put_BitsPerSample(BitsPerSample: Short): Int
    fun get_ExtraData(ExtraData: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7a1ef0d5u, 0x1581u, 0x4741u, 0x88e4209a49f11a10uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x7a1ef0d5u, 0x1581u, 0x4741u, 0x88e4209a49f11a10uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechWaveFormatExImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISpeechWaveFormatExImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISpeechWaveFormatExImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISpeechWaveFormatExImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechWaveFormatExImpl).get_FormatTag(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as ISpeechWaveFormatExImpl).put_FormatTag(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechWaveFormatExImpl).get_Channels(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as ISpeechWaveFormatExImpl).put_Channels(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechWaveFormatExImpl).get_SamplesPerSec(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ISpeechWaveFormatExImpl).put_SamplesPerSec(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechWaveFormatExImpl).get_AvgBytesPerSec(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ISpeechWaveFormatExImpl).put_AvgBytesPerSec(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechWaveFormatExImpl).get_BlockAlign(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as ISpeechWaveFormatExImpl).put_BlockAlign(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechWaveFormatExImpl).get_BitsPerSample(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as ISpeechWaveFormatExImpl).put_BitsPerSample(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechWaveFormatExImpl).get_ExtraData(a0) } },
                null,
            ))
        }
    }
}

private fun abiISpeechXMLRecoResult_17(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiISpeechXMLRecoResult_18(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4), address(a5))

open class ISpeechXMLRecoResult(ptr: COpaquePointer) : ISpeechRecoResult(ptr) {
    fun GetXMLResult(Options: Int, pResult: CPointer<*>?): Int = checkHresult(abiISpeechXMLRecoResult_17(ptr, Options, pResult))
    fun GetXMLResult(Options: Int, pResult: CValuesRef<*>?): Int = memScoped { GetXMLResult(Options, pResult?.getPointer(this)) }
    fun GetXMLErrorInfo(LineNumber: CPointer<*>?, ScriptLine: CPointer<*>?, Source: CPointer<*>?, Description: CPointer<*>?, ResultCode: CPointer<*>?, IsError: CPointer<*>?): Int = checkHresult(abiISpeechXMLRecoResult_18(ptr, LineNumber, ScriptLine, Source, Description, ResultCode, IsError))
    fun GetXMLErrorInfo(LineNumber: CValuesRef<*>?, ScriptLine: CValuesRef<*>?, Source: CValuesRef<*>?, Description: CValuesRef<*>?, ResultCode: CValuesRef<*>?, IsError: CValuesRef<*>?): Int = memScoped { GetXMLErrorInfo(LineNumber?.getPointer(this), ScriptLine?.getPointer(this), Source?.getPointer(this), Description?.getPointer(this), ResultCode?.getPointer(this), IsError?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xaaec54afu, 0x8f85u, 0x4924u, 0x944db79d39d72e19uL)
    }
}

interface ISpeechXMLRecoResultImpl : ISpeechRecoResultImpl {
    fun GetXMLResult(Options: Int, pResult: COpaquePointer?): Int
    fun GetXMLErrorInfo(LineNumber: COpaquePointer?, ScriptLine: COpaquePointer?, Source: COpaquePointer?, Description: COpaquePointer?, ResultCode: COpaquePointer?, IsError: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xaaec54afu, 0x8f85u, 0x4924u, 0x944db79d39d72e19uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xaaec54afu, 0x8f85u, 0x4924u, 0x944db79d39d72e19uL), guidOf(0xed2879cfu, 0xced9u, 0x4ee6u, 0xa534de0191d5468duL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechXMLRecoResultImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISpeechXMLRecoResultImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISpeechXMLRecoResultImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISpeechXMLRecoResultImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechXMLRecoResultImpl).get_RecoContext(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechXMLRecoResultImpl).get_Times(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechXMLRecoResultImpl).putref_AudioFormat(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechXMLRecoResultImpl).get_AudioFormat(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechXMLRecoResultImpl).get_PhraseInfo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as ISpeechXMLRecoResultImpl).Alternates(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as ISpeechXMLRecoResultImpl).Audio(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as ISpeechXMLRecoResultImpl).SpeakAudio(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpeechXMLRecoResultImpl).SaveToMemory(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ISpeechXMLRecoResultImpl).DiscardResultInfo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ISpeechXMLRecoResultImpl).GetXMLResult(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as ISpeechXMLRecoResultImpl).GetXMLErrorInfo(a0, a1, a2, a3, a4, a5) } },
            ))
        }
    }
}

typealias PHONETICALPHABET = Int

const val PA_Ipa: Int = 0

const val PA_Ups: Int = 1

const val PA_Sapi: Int = 2

typealias SPADAPTATIONRELEVANCE = Int

const val SPAR_Unknown: Int = 0

const val SPAR_Low: Int = 1

const val SPAR_Medium: Int = 2

const val SPAR_High: Int = 3

typealias SPADAPTATIONSETTINGS = Int

const val SPADS_Default: Int = 0

const val SPADS_CurrentRecognizer: Int = 1

const val SPADS_RecoProfile: Int = 2

const val SPADS_Immediate: Int = 4

const val SPADS_Reset: Int = 8

const val SPADS_HighVolumeDataSource: Int = 16

class SPAUDIOBUFFERINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var ulMsMinNotification: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ulMsBufferSize: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var ulMsEventBias: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

typealias SPAUDIOOPTIONS = Int

const val SPAO_NONE: Int = 0

const val SPAO_RETAIN_AUDIO: Int = 1

typealias SPAUDIOSTATE = Int

const val SPAS_CLOSED: Int = 0

const val SPAS_STOP: Int = 1

const val SPAS_PAUSE: Int = 2

const val SPAS_RUN: Int = 3

class SPAUDIOSTATUS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var cbFreeBuffSpace: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var cbNonBlockingIO: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var State: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var CurSeekPos: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var CurDevicePos: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
    var dwAudioLevel: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var dwReserved2: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
}

class SPBINARYGRAMMAR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var ulTotalSerializedSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

typealias SPBOOKMARKOPTIONS = Int

const val SPBO_NONE: Int = 0

const val SPBO_PAUSE: Int = 1

const val SPBO_AHEAD: Int = 2

const val SPBO_TIME_UNITS: Int = 4

typealias SPCFGNOTIFY = Int

const val SPCFGN_ADD: Int = 0

const val SPCFGN_REMOVE: Int = 1

const val SPCFGN_INVALIDATE: Int = 2

const val SPCFGN_ACTIVATE: Int = 3

const val SPCFGN_DEACTIVATE: Int = 4

typealias SPCFGRULEATTRIBUTES = Int

const val SPRAF_TopLevel: Int = 1

const val SPRAF_Active: Int = 2

const val SPRAF_Export: Int = 4

const val SPRAF_Import: Int = 8

const val SPRAF_Interpreter: Int = 16

const val SPRAF_Dynamic: Int = 32

const val SPRAF_Root: Int = 64

const val SPRAF_AutoPause: Int = 65536

const val SPRAF_UserDelimited: Int = 131072

typealias SPCOMMITFLAGS = Int

const val SPCF_NONE: Int = 0

const val SPCF_ADD_TO_USER_LEXICON: Int = 1

const val SPCF_DEFINITE_CORRECTION: Int = 2

typealias SPCONTEXTSTATE = Int

const val SPCS_DISABLED: Int = 0

const val SPCS_ENABLED: Int = 1

typealias SPDATAKEYLOCATION = Int

const val SPDKL_DefaultLocation: Int = 0

const val SPDKL_CurrentUser: Int = 1

const val SPDKL_LocalMachine: Int = 2

const val SPDKL_CurrentConfig: Int = 5

typealias SPDISPLAYATTRIBUTES = Int

const val SPAF_ONE_TRAILING_SPACE: Int = 2

const val SPAF_TWO_TRAILING_SPACES: Int = 4

const val SPAF_CONSUME_LEADING_SPACES: Int = 8

const val SPAF_BUFFER_POSITION: Int = 16

const val SPAF_ALL: Int = 31

const val SPAF_USER_SPECIFIED: Int = 128

class SPDISPLAYPHRASE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var ulNumTokens: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pTokens: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class SPDISPLAYTOKEN(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var pszLexical: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pszDisplay: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var bDisplayAttributes: UByte
        get() = memberAt<UByteVar>(16L).value
        set(value) {
            memberAt<UByteVar>(16L).value = value
        }
}

typealias SPEAKFLAGS = Int

const val SPF_DEFAULT: Int = 0

const val SPF_ASYNC: Int = 1

const val SPF_PURGEBEFORESPEAK: Int = 2

const val SPF_IS_FILENAME: Int = 4

const val SPF_IS_XML: Int = 8

const val SPF_IS_NOT_XML: Int = 16

const val SPF_PERSIST_XML: Int = 32

const val SPF_NLP_SPEAK_PUNC: Int = 64

const val SPF_PARSE_SAPI: Int = 128

const val SPF_PARSE_SSML: Int = 256

const val SPF_PARSE_AUTODETECT: Int = 0

const val SPF_NLP_MASK: Int = 64

const val SPF_PARSE_MASK: Int = 384

const val SPF_VOICE_MASK: Int = 511

const val SPF_UNUSED_FLAGS: Int = -512

typealias SPENDSRSTREAMFLAGS = Int

const val SPESF_NONE: Int = 0

const val SPESF_STREAM_RELEASED: Int = 1

const val SPESF_EMULATED: Int = 2

class SPEVENT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var _bitfield: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var ulStreamNum: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var ullAudioStreamOffset: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var wParam: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var lParam: Long
        get() = memberAt<LongVar>(24L).value
        set(value) {
            memberAt<LongVar>(24L).value = value
        }
}

typealias SPEVENTENUM = Int

const val SPEI_UNDEFINED: Int = 0

const val SPEI_START_INPUT_STREAM: Int = 1

const val SPEI_END_INPUT_STREAM: Int = 2

const val SPEI_VOICE_CHANGE: Int = 3

const val SPEI_TTS_BOOKMARK: Int = 4

const val SPEI_WORD_BOUNDARY: Int = 5

const val SPEI_PHONEME: Int = 6

const val SPEI_SENTENCE_BOUNDARY: Int = 7

const val SPEI_VISEME: Int = 8

const val SPEI_TTS_AUDIO_LEVEL: Int = 9

const val SPEI_TTS_PRIVATE: Int = 15

const val SPEI_MIN_TTS: Int = 1

const val SPEI_MAX_TTS: Int = 15

const val SPEI_END_SR_STREAM: Int = 34

const val SPEI_SOUND_START: Int = 35

const val SPEI_SOUND_END: Int = 36

const val SPEI_PHRASE_START: Int = 37

const val SPEI_RECOGNITION: Int = 38

const val SPEI_HYPOTHESIS: Int = 39

const val SPEI_SR_BOOKMARK: Int = 40

const val SPEI_PROPERTY_NUM_CHANGE: Int = 41

const val SPEI_PROPERTY_STRING_CHANGE: Int = 42

const val SPEI_FALSE_RECOGNITION: Int = 43

const val SPEI_INTERFERENCE: Int = 44

const val SPEI_REQUEST_UI: Int = 45

const val SPEI_RECO_STATE_CHANGE: Int = 46

const val SPEI_ADAPTATION: Int = 47

const val SPEI_START_SR_STREAM: Int = 48

const val SPEI_RECO_OTHER_CONTEXT: Int = 49

const val SPEI_SR_AUDIO_LEVEL: Int = 50

const val SPEI_SR_RETAINEDAUDIO: Int = 51

const val SPEI_SR_PRIVATE: Int = 52

const val SPEI_RESERVED4: Int = 53

const val SPEI_RESERVED5: Int = 54

const val SPEI_RESERVED6: Int = 55

const val SPEI_MIN_SR: Int = 34

const val SPEI_MAX_SR: Int = 55

const val SPEI_RESERVED1: Int = 30

const val SPEI_RESERVED2: Int = 33

const val SPEI_RESERVED3: Int = 63

class SPEVENTEX(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var _bitfield: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var ulStreamNum: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var ullAudioStreamOffset: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var wParam: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var lParam: Long
        get() = memberAt<LongVar>(24L).value
        set(value) {
            memberAt<LongVar>(24L).value = value
        }
    var ullAudioTimeOffset: ULong
        get() = memberAt<ULongVar>(32L).value
        set(value) {
            memberAt<ULongVar>(32L).value = value
        }
}

typealias SPEVENTLPARAMTYPE = Int

const val SPET_LPARAM_IS_UNDEFINED: Int = 0

const val SPET_LPARAM_IS_TOKEN: Int = 1

const val SPET_LPARAM_IS_OBJECT: Int = 2

const val SPET_LPARAM_IS_POINTER: Int = 3

const val SPET_LPARAM_IS_STRING: Int = 4

class SPEVENTSOURCEINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var ullEventInterest: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var ullQueuedInterest: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var ulCount: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

typealias SPFILEMODE = Int

const val SPFM_OPEN_READONLY: Int = 0

const val SPFM_OPEN_READWRITE: Int = 1

const val SPFM_CREATE: Int = 2

const val SPFM_CREATE_ALWAYS: Int = 3

const val SPFM_NUM_MODES: Int = 4

typealias SPGRAMMARHANDLE = COpaquePointer?

typealias SPGRAMMAROPTIONS = Int

const val SPGO_SAPI: Int = 1

const val SPGO_SRGS: Int = 2

const val SPGO_UPS: Int = 4

const val SPGO_SRGS_MS_SCRIPT: Int = 8

const val SPGO_SRGS_W3C_SCRIPT: Int = 256

const val SPGO_SRGS_STG_SCRIPT: Int = 512

const val SPGO_SRGS_SCRIPT: Int = 778

const val SPGO_FILE: Int = 16

const val SPGO_HTTP: Int = 32

const val SPGO_RES: Int = 64

const val SPGO_OBJECT: Int = 128

const val SPGO_DEFAULT: Int = 1019

const val SPGO_ALL: Int = 1023

typealias SPGRAMMARSTATE = Int

const val SPGS_DISABLED: Int = 0

const val SPGS_ENABLED: Int = 1

const val SPGS_EXCLUSIVE: Int = 3

typealias SPGRAMMARWORDTYPE = Int

const val SPWT_DISPLAY: Int = 0

const val SPWT_LEXICAL: Int = 1

const val SPWT_PRONUNCIATION: Int = 2

const val SPWT_LEXICAL_NO_SPECIAL_CHARS: Int = 3

typealias SPINTERFERENCE = Int

const val SPINTERFERENCE_NONE: Int = 0

const val SPINTERFERENCE_NOISE: Int = 1

const val SPINTERFERENCE_NOSIGNAL: Int = 2

const val SPINTERFERENCE_TOOLOUD: Int = 3

const val SPINTERFERENCE_TOOQUIET: Int = 4

const val SPINTERFERENCE_TOOFAST: Int = 5

const val SPINTERFERENCE_TOOSLOW: Int = 6

const val SPINTERFERENCE_LATENCY_WARNING: Int = 7

const val SPINTERFERENCE_LATENCY_TRUNCATE_BEGIN: Int = 8

const val SPINTERFERENCE_LATENCY_TRUNCATE_END: Int = 9

typealias SPLEXICONTYPE = Int

const val eLEXTYPE_USER: Int = 1

const val eLEXTYPE_APP: Int = 2

const val eLEXTYPE_VENDORLEXICON: Int = 4

const val eLEXTYPE_LETTERTOSOUND: Int = 8

const val eLEXTYPE_MORPHOLOGY: Int = 16

const val eLEXTYPE_RESERVED4: Int = 32

const val eLEXTYPE_USER_SHORTCUT: Int = 64

const val eLEXTYPE_RESERVED6: Int = 128

const val eLEXTYPE_RESERVED7: Int = 256

const val eLEXTYPE_RESERVED8: Int = 512

const val eLEXTYPE_RESERVED9: Int = 1024

const val eLEXTYPE_RESERVED10: Int = 2048

const val eLEXTYPE_PRIVATE1: Int = 4096

const val eLEXTYPE_PRIVATE2: Int = 8192

const val eLEXTYPE_PRIVATE3: Int = 16384

const val eLEXTYPE_PRIVATE4: Int = 32768

const val eLEXTYPE_PRIVATE5: Int = 65536

const val eLEXTYPE_PRIVATE6: Int = 131072

const val eLEXTYPE_PRIVATE7: Int = 262144

const val eLEXTYPE_PRIVATE8: Int = 524288

const val eLEXTYPE_PRIVATE9: Int = 1048576

const val eLEXTYPE_PRIVATE10: Int = 2097152

const val eLEXTYPE_PRIVATE11: Int = 4194304

const val eLEXTYPE_PRIVATE12: Int = 8388608

const val eLEXTYPE_PRIVATE13: Int = 16777216

const val eLEXTYPE_PRIVATE14: Int = 33554432

const val eLEXTYPE_PRIVATE15: Int = 67108864

const val eLEXTYPE_PRIVATE16: Int = 134217728

const val eLEXTYPE_PRIVATE17: Int = 268435456

const val eLEXTYPE_PRIVATE18: Int = 536870912

const val eLEXTYPE_PRIVATE19: Int = 1073741824

const val eLEXTYPE_PRIVATE20: Int = -2147483648

typealias SPLOADOPTIONS = Int

const val SPLO_STATIC: Int = 0

const val SPLO_DYNAMIC: Int = 1

typealias SPMATCHINGMODE = Int

const val AllWords: Int = 0

const val Subsequence: Int = 1

const val OrderedSubset: Int = 3

const val SubsequenceContentRequired: Int = 5

const val OrderedSubsetContentRequired: Int = 7

class SPNORMALIZATIONLIST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var ulSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ppszzNormalizedList: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class SPPARSEINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(80, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var hRule: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var ullAudioStreamPosition: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var ulAudioSize: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var cTransitions: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var pPath: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    val SREngineID: GUID get() = memberAt(40L)
    var ulSREnginePrivateDataSize: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var pSREnginePrivateData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var fHypothesis: Int
        get() = memberAt<IntVar>(72L).value
        set(value) {
            memberAt<IntVar>(72L).value = value
        }
}

typealias SPPARTOFSPEECH = Int

const val SPPS_NotOverriden: Int = -1

const val SPPS_Unknown: Int = 0

const val SPPS_Noun: Int = 4096

const val SPPS_Verb: Int = 8192

const val SPPS_Modifier: Int = 12288

const val SPPS_Function: Int = 16384

const val SPPS_Interjection: Int = 20480

const val SPPS_Noncontent: Int = 24576

const val SPPS_LMA: Int = 28672

const val SPPS_SuppressWord: Int = 61440

class SPPATHENTRY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    var hTransition: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    val elem: SPPHRASEELEMENT get() = memberAt(8L)
}

class SPPHRASE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(176, 8)

    val Base: SPPHRASE_50 get() = memberAt(0L)
    var pSML: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(160L).value
        set(value) {
            memberAt<COpaquePointerVar>(160L).value = value
        }
    var pSemanticErrorInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(168L).value
        set(value) {
            memberAt<COpaquePointerVar>(168L).value = value
        }
}

class SPPHRASEALT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var pPhrase: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var ulStartElementInParent: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var cElementsInParent: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var cElementsInAlternate: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var pvAltExtra: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var cbAltExtra: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
}

class SPPHRASEALTREQUEST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var ulStartElement: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var cElements: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var ulRequestAltCount: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var pvResultExtra: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var cbResultExtra: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var pPhrase: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var pRecoContext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
}

class SPPHRASEELEMENT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    var ulAudioTimeOffset: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ulAudioSizeTime: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var ulAudioStreamOffset: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var ulAudioSizeBytes: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var ulRetainedStreamOffset: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var ulRetainedSizeBytes: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var pszDisplayText: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var pszLexicalForm: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var pszPronunciation: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var bDisplayAttributes: UByte
        get() = memberAt<UByteVar>(48L).value
        set(value) {
            memberAt<UByteVar>(48L).value = value
        }
    var RequiredConfidence: Byte
        get() = memberAt<ByteVar>(49L).value
        set(value) {
            memberAt<ByteVar>(49L).value = value
        }
    var ActualConfidence: Byte
        get() = memberAt<ByteVar>(50L).value
        set(value) {
            memberAt<ByteVar>(50L).value = value
        }
    var Reserved: UByte
        get() = memberAt<UByteVar>(51L).value
        set(value) {
            memberAt<UByteVar>(51L).value = value
        }
    var SREngineConfidence: Float
        get() = memberAt<FloatVar>(52L).value
        set(value) {
            memberAt<FloatVar>(52L).value = value
        }
}

class SPPHRASEPROPERTY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(80, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(4, 2)

            var bType: UByte
                get() = memberAt<UByteVar>(0L).value
                set(value) {
                    memberAt<UByteVar>(0L).value = value
                }
            var bReserved: UByte
                get() = memberAt<UByteVar>(1L).value
                set(value) {
                    memberAt<UByteVar>(1L).value = value
                }
            var usArrayIndex: UShort
                get() = memberAt<UShortVar>(2L).value
                set(value) {
                    memberAt<UShortVar>(2L).value = value
                }
        }

        var ulId: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    }

    var pszName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(8L)
    var pszValue: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    val vValue: windows.win32.system.variant.VARIANT get() = memberAt(24L)
    var ulFirstElement: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var ulCountOfElements: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    var pNextSibling: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var pFirstChild: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var SREngineConfidence: Float
        get() = memberAt<FloatVar>(72L).value
        set(value) {
            memberAt<FloatVar>(72L).value = value
        }
    var Confidence: Byte
        get() = memberAt<ByteVar>(76L).value
        set(value) {
            memberAt<ByteVar>(76L).value = value
        }
}

typealias SPPHRASEPROPERTYHANDLE = COpaquePointer?

typealias SPPHRASEPROPERTYUNIONTYPE = Int

const val SPPPUT_UNUSED: Int = 0

const val SPPPUT_ARRAY_INDEX: Int = 1

class SPPHRASEREPLACEMENT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var bDisplayAttributes: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var pszReplacementText: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var ulFirstElement: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var ulCountOfElements: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
}

typealias SPPHRASERNG = Int

const val SPPR_ALL_ELEMENTS: Int = -1

class SPPHRASERULE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var pszName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var ulId: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var ulFirstElement: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var ulCountOfElements: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var pNextSibling: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var pFirstChild: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var SREngineConfidence: Float
        get() = memberAt<FloatVar>(40L).value
        set(value) {
            memberAt<FloatVar>(40L).value = value
        }
    var Confidence: Byte
        get() = memberAt<ByteVar>(44L).value
        set(value) {
            memberAt<ByteVar>(44L).value = value
        }
}

typealias SPPHRASERULEHANDLE = COpaquePointer?

class SPPHRASE_50(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(160, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var LangID: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    var wHomophoneGroupId: UShort
        get() = memberAt<UShortVar>(6L).value
        set(value) {
            memberAt<UShortVar>(6L).value = value
        }
    var ullGrammarID: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var ftStartTime: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var ullAudioStreamPosition: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
    var ulAudioSizeBytes: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var ulRetainedSizeBytes: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var ulAudioSizeTime: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    val Rule: SPPHRASERULE get() = memberAt(48L)
    var pProperties: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(96L).value
        set(value) {
            memberAt<COpaquePointerVar>(96L).value = value
        }
    var pElements: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(104L).value
        set(value) {
            memberAt<COpaquePointerVar>(104L).value = value
        }
    var cReplacements: UInt
        get() = memberAt<UIntVar>(112L).value
        set(value) {
            memberAt<UIntVar>(112L).value = value
        }
    var pReplacements: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(120L).value
        set(value) {
            memberAt<COpaquePointerVar>(120L).value = value
        }
    val SREngineID: GUID get() = memberAt(128L)
    var ulSREnginePrivateDataSize: UInt
        get() = memberAt<UIntVar>(144L).value
        set(value) {
            memberAt<UIntVar>(144L).value = value
        }
    var pSREnginePrivateData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(152L).value
        set(value) {
            memberAt<COpaquePointerVar>(152L).value = value
        }
}

typealias SPPRONUNCIATIONFLAGS = Int

const val ePRONFLAG_USED: Int = 1

class SPPROPERTYINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var pszName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var ulId: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var pszValue: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    val vValue: windows.win32.system.variant.VARIANT get() = memberAt(24L)
}

typealias SPPROPSRC = Int

const val SPPROPSRC_RECO_INST: Int = 0

const val SPPROPSRC_RECO_CTX: Int = 1

const val SPPROPSRC_RECO_GRAMMAR: Int = 2

typealias SPRECOCONTEXTHANDLE = COpaquePointer?

class SPRECOCONTEXTSTATUS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(524, 4)

    var eInterference: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val szRequestTypeOfUI: CPointer<UShortVar> get() = arrayMemberAt(4L)
    var dwReserved1: UInt
        get() = memberAt<UIntVar>(516L).value
        set(value) {
            memberAt<UIntVar>(516L).value = value
        }
    var dwReserved2: UInt
        get() = memberAt<UIntVar>(520L).value
        set(value) {
            memberAt<UIntVar>(520L).value = value
        }
}

typealias SPRECOEVENTFLAGS = Int

const val SPREF_AutoPause: Int = 1

const val SPREF_Emulated: Int = 2

const val SPREF_SMLTimeout: Int = 4

const val SPREF_ExtendableParse: Int = 8

const val SPREF_ReSent: Int = 16

const val SPREF_Hypothesis: Int = 32

const val SPREF_FalseRecognition: Int = 64

class SPRECOGNIZERSTATUS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(128, 8)

    val AudioStatus: SPAUDIOSTATUS get() = memberAt(0L)
    var ullRecognitionStreamPos: ULong
        get() = memberAt<ULongVar>(40L).value
        set(value) {
            memberAt<ULongVar>(40L).value = value
        }
    var ulStreamNumber: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var ulNumActive: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    val clsidEngine: GUID get() = memberAt(56L)
    var cLangIDs: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
    val aLangID: CPointer<UShortVar> get() = arrayMemberAt(76L)
    var ullRecognitionStreamTime: ULong
        get() = memberAt<ULongVar>(120L).value
        set(value) {
            memberAt<ULongVar>(120L).value = value
        }
}

class SPRECORESULTINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(80, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var eResultType: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var fHypothesis: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var fProprietaryAutoPause: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var ullStreamPosStart: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var ullStreamPosEnd: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
    var hGrammar: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var ulSizeEngineData: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var pvEngineData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var pPhrase: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var aPhraseAlts: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var ulNumAlts: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
}

class SPRECORESULTINFOEX(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(96, 8)

    val Base: SPRECORESULTINFO get() = memberAt(0L)
    var ullStreamTimeStart: ULong
        get() = memberAt<ULongVar>(80L).value
        set(value) {
            memberAt<ULongVar>(80L).value = value
        }
    var ullStreamTimeEnd: ULong
        get() = memberAt<ULongVar>(88L).value
        set(value) {
            memberAt<ULongVar>(88L).value = value
        }
}

class SPRECORESULTTIMES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    val ftStreamTime: platform.windows.FILETIME get() = memberAt(0L)
    var ullLength: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var dwTickCount: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var ullStart: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
}

typealias SPRECOSTATE = Int

const val SPRST_INACTIVE: Int = 0

const val SPRST_ACTIVE: Int = 1

const val SPRST_ACTIVE_ALWAYS: Int = 2

const val SPRST_INACTIVE_WITH_PURGE: Int = 3

const val SPRST_NUM_STATES: Int = 4

typealias SPRESULTTYPE = Int

const val SPRT_CFG: Int = 0

const val SPRT_SLM: Int = 1

const val SPRT_PROPRIETARY: Int = 2

const val SPRT_FALSE_RECOGNITION: Int = 4

const val SPRT_TYPE_MASK: Int = 3

const val SPRT_EMULATED: Int = 8

const val SPRT_EXTENDABLE_PARSE: Int = 16

class SPRULE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var pszRuleName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var ulRuleId: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwAttributes: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

class SPRULEENTRY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var hRule: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var hInitialState: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var Attributes: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var pvClientRuleContext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var pvClientGrammarContext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
}

typealias SPRULEHANDLE = COpaquePointer?

typealias SPRULEINFOOPT = Int

const val SPRIO_NONE: Int = 0

typealias SPRULESTATE = Int

const val SPRS_INACTIVE: Int = 0

const val SPRS_ACTIVE: Int = 1

const val SPRS_ACTIVE_WITH_AUTO_PAUSE: Int = 3

const val SPRS_ACTIVE_USER_DELIMITED: Int = 4

typealias SPRUNSTATE = Int

const val SPRS_DONE: Int = 1

const val SPRS_IS_SPEAKING: Int = 2

class SPSEMANTICERRORINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var ulLineNumber: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pszScriptLine: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pszSource: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pszDescription: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var hrResultCode: Int
        get() = memberAt<IntVar>(32L).value
        set(value) {
            memberAt<IntVar>(32L).value = value
        }
}

typealias SPSEMANTICFORMAT = Int

const val SPSMF_SAPI_PROPERTIES: Int = 0

const val SPSMF_SRGS_SEMANTICINTERPRETATION_MS: Int = 1

const val SPSMF_SRGS_SAPIPROPERTIES: Int = 2

const val SPSMF_UPS: Int = 4

const val SPSMF_SRGS_SEMANTICINTERPRETATION_W3C: Int = 8

class SPSERIALIZEDEVENT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var _bitfield: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var ulStreamNum: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var ullAudioStreamOffset: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var SerializedwParam: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var SerializedlParam: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
}

class SPSERIALIZEDEVENT64(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var _bitfield: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var ulStreamNum: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var ullAudioStreamOffset: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var SerializedwParam: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var SerializedlParam: Long
        get() = memberAt<LongVar>(24L).value
        set(value) {
            memberAt<LongVar>(24L).value = value
        }
}

class SPSERIALIZEDPHRASE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var ulSerializedSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class SPSERIALIZEDRESULT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var ulSerializedSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class SPSHORTCUTPAIR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var pNextSHORTCUTPAIR: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var LangID: UShort
        get() = memberAt<UShortVar>(8L).value
        set(value) {
            memberAt<UShortVar>(8L).value = value
        }
    var shType: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var pszDisplay: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pszSpoken: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

class SPSHORTCUTPAIRLIST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var ulSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pvBuffer: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pFirstShortcutPair: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

typealias SPSHORTCUTTYPE = Int

const val SPSHT_NotOverriden: Int = -1

const val SPSHT_Unknown: Int = 0

const val SPSHT_EMAIL: Int = 4096

const val SPSHT_OTHER: Int = 8192

const val SPPS_RESERVED1: Int = 12288

const val SPPS_RESERVED2: Int = 16384

const val SPPS_RESERVED3: Int = 20480

const val SPPS_RESERVED4: Int = 61440

typealias SPSTATEHANDLE = COpaquePointer?

class SPSTATEINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var cAllocatedEntries: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pTransitions: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var cEpsilons: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var cRules: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var cWords: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var cSpecialTransitions: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
}

typealias SPSTREAMFORMAT = Int

const val SPSF_Default: Int = -1

const val SPSF_NoAssignedFormat: Int = 0

const val SPSF_Text: Int = 1

const val SPSF_NonStandardFormat: Int = 2

const val SPSF_ExtendedAudioFormat: Int = 3

const val SPSF_8kHz8BitMono: Int = 4

const val SPSF_8kHz8BitStereo: Int = 5

const val SPSF_8kHz16BitMono: Int = 6

const val SPSF_8kHz16BitStereo: Int = 7

const val SPSF_11kHz8BitMono: Int = 8

const val SPSF_11kHz8BitStereo: Int = 9

const val SPSF_11kHz16BitMono: Int = 10

const val SPSF_11kHz16BitStereo: Int = 11

const val SPSF_12kHz8BitMono: Int = 12

const val SPSF_12kHz8BitStereo: Int = 13

const val SPSF_12kHz16BitMono: Int = 14

const val SPSF_12kHz16BitStereo: Int = 15

const val SPSF_16kHz8BitMono: Int = 16

const val SPSF_16kHz8BitStereo: Int = 17

const val SPSF_16kHz16BitMono: Int = 18

const val SPSF_16kHz16BitStereo: Int = 19

const val SPSF_22kHz8BitMono: Int = 20

const val SPSF_22kHz8BitStereo: Int = 21

const val SPSF_22kHz16BitMono: Int = 22

const val SPSF_22kHz16BitStereo: Int = 23

const val SPSF_24kHz8BitMono: Int = 24

const val SPSF_24kHz8BitStereo: Int = 25

const val SPSF_24kHz16BitMono: Int = 26

const val SPSF_24kHz16BitStereo: Int = 27

const val SPSF_32kHz8BitMono: Int = 28

const val SPSF_32kHz8BitStereo: Int = 29

const val SPSF_32kHz16BitMono: Int = 30

const val SPSF_32kHz16BitStereo: Int = 31

const val SPSF_44kHz8BitMono: Int = 32

const val SPSF_44kHz8BitStereo: Int = 33

const val SPSF_44kHz16BitMono: Int = 34

const val SPSF_44kHz16BitStereo: Int = 35

const val SPSF_48kHz8BitMono: Int = 36

const val SPSF_48kHz8BitStereo: Int = 37

const val SPSF_48kHz16BitMono: Int = 38

const val SPSF_48kHz16BitStereo: Int = 39

const val SPSF_TrueSpeech_8kHz1BitMono: Int = 40

const val SPSF_CCITT_ALaw_8kHzMono: Int = 41

const val SPSF_CCITT_ALaw_8kHzStereo: Int = 42

const val SPSF_CCITT_ALaw_11kHzMono: Int = 43

const val SPSF_CCITT_ALaw_11kHzStereo: Int = 44

const val SPSF_CCITT_ALaw_22kHzMono: Int = 45

const val SPSF_CCITT_ALaw_22kHzStereo: Int = 46

const val SPSF_CCITT_ALaw_44kHzMono: Int = 47

const val SPSF_CCITT_ALaw_44kHzStereo: Int = 48

const val SPSF_CCITT_uLaw_8kHzMono: Int = 49

const val SPSF_CCITT_uLaw_8kHzStereo: Int = 50

const val SPSF_CCITT_uLaw_11kHzMono: Int = 51

const val SPSF_CCITT_uLaw_11kHzStereo: Int = 52

const val SPSF_CCITT_uLaw_22kHzMono: Int = 53

const val SPSF_CCITT_uLaw_22kHzStereo: Int = 54

const val SPSF_CCITT_uLaw_44kHzMono: Int = 55

const val SPSF_CCITT_uLaw_44kHzStereo: Int = 56

const val SPSF_ADPCM_8kHzMono: Int = 57

const val SPSF_ADPCM_8kHzStereo: Int = 58

const val SPSF_ADPCM_11kHzMono: Int = 59

const val SPSF_ADPCM_11kHzStereo: Int = 60

const val SPSF_ADPCM_22kHzMono: Int = 61

const val SPSF_ADPCM_22kHzStereo: Int = 62

const val SPSF_ADPCM_44kHzMono: Int = 63

const val SPSF_ADPCM_44kHzStereo: Int = 64

const val SPSF_GSM610_8kHzMono: Int = 65

const val SPSF_GSM610_11kHzMono: Int = 66

const val SPSF_GSM610_22kHzMono: Int = 67

const val SPSF_GSM610_44kHzMono: Int = 68

const val SPSF_NUM_FORMATS: Int = 69

typealias SPSTREAMFORMATTYPE = Int

const val SPWF_INPUT: Int = 0

const val SPWF_SRENGINE: Int = 1

class SPTEXTSELECTIONINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var ulStartActiveOffset: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var cchActiveChars: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var ulStartSelection: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var cchSelection: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

class SPTMTHREADINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var lPoolSize: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var lPriority: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var ulConcurrencyLimit: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var ulMaxQuickAllocThreads: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

class SPTRANSITIONENTRY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    class _Anonymous1_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        var fHasProperty: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
    }

    class _Anonymous2_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(24, 8)

        class _Anonymous1_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(24, 8)

            var hRuleInitialState: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(0L).value
                set(value) {
                    memberAt<COpaquePointerVar>(0L).value = value
                }
            var hRule: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(8L).value
                set(value) {
                    memberAt<COpaquePointerVar>(8L).value = value
                }
            var pvClientRuleContext: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(16L).value
                set(value) {
                    memberAt<COpaquePointerVar>(16L).value = value
                }
        }

        class _Anonymous2_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(16, 8)

            var hWord: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(0L).value
                set(value) {
                    memberAt<COpaquePointerVar>(0L).value = value
                }
            var pvClientWordContext: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(8L).value
                set(value) {
                    memberAt<COpaquePointerVar>(8L).value = value
                }
        }

        class _Anonymous3_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(8, 8)

            var pvGrammarCookie: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(0L).value
                set(value) {
                    memberAt<COpaquePointerVar>(0L).value = value
                }
        }

        val Anonymous1: _Anonymous1_e__Struct get() = memberAt(0L)
        val Anonymous2: _Anonymous2_e__Struct get() = memberAt(0L)
        val Anonymous3: _Anonymous3_e__Struct get() = memberAt(0L)
    }

    var ID: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var hNextState: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var Type: UByte
        get() = memberAt<UByteVar>(16L).value
        set(value) {
            memberAt<UByteVar>(16L).value = value
        }
    var RequiredConfidence: UByte
        get() = memberAt<UByteVar>(17L).value
        set(value) {
            memberAt<UByteVar>(17L).value = value
        }
    val Anonymous1: _Anonymous1_e__Struct get() = memberAt(20L)
    var Weight: Float
        get() = memberAt<FloatVar>(24L).value
        set(value) {
            memberAt<FloatVar>(24L).value = value
        }
    val Anonymous2: _Anonymous2_e__Union get() = memberAt(32L)
}

typealias SPTRANSITIONID = COpaquePointer?

class SPTRANSITIONPROPERTY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var pszName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var ulId: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var pszValue: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    val vValue: windows.win32.system.variant.VARIANT get() = memberAt(24L)
}

typealias SPTRANSITIONTYPE = Int

const val SPTRANSEPSILON: Int = 0

const val SPTRANSWORD: Int = 1

const val SPTRANSRULE: Int = 2

const val SPTRANSTEXTBUF: Int = 3

const val SPTRANSWILDCARD: Int = 4

const val SPTRANSDICTATION: Int = 5

typealias SPVACTIONS = Int

const val SPVA_Speak: Int = 0

const val SPVA_Silence: Int = 1

const val SPVA_Pronounce: Int = 2

const val SPVA_Bookmark: Int = 3

const val SPVA_SpellOut: Int = 4

const val SPVA_Section: Int = 5

const val SPVA_ParseUnknownTag: Int = 6

typealias SPVALUETYPE = Int

const val SPDF_PROPERTY: Int = 1

const val SPDF_REPLACEMENT: Int = 2

const val SPDF_RULE: Int = 4

const val SPDF_DISPLAYTEXT: Int = 8

const val SPDF_LEXICALFORM: Int = 16

const val SPDF_PRONUNCIATION: Int = 32

const val SPDF_AUDIO: Int = 64

const val SPDF_ALTERNATES: Int = 128

const val SPDF_ALL: Int = 255

class SPVCONTEXT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var pCategory: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pBefore: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pAfter: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

typealias SPVESACTIONS = Int

const val SPVES_CONTINUE: Int = 0

const val SPVES_ABORT: Int = 1

const val SPVES_SKIP: Int = 2

const val SPVES_RATE: Int = 4

const val SPVES_VOLUME: Int = 8

typealias SPVFEATURE = Int

const val SPVFEATURE_STRESSED: Int = 1

const val SPVFEATURE_EMPHASIS: Int = 2

typealias SPVISEMES = Int

const val SP_VISEME_0: Int = 0

const val SP_VISEME_1: Int = 1

const val SP_VISEME_2: Int = 2

const val SP_VISEME_3: Int = 3

const val SP_VISEME_4: Int = 4

const val SP_VISEME_5: Int = 5

const val SP_VISEME_6: Int = 6

const val SP_VISEME_7: Int = 7

const val SP_VISEME_8: Int = 8

const val SP_VISEME_9: Int = 9

const val SP_VISEME_10: Int = 10

const val SP_VISEME_11: Int = 11

const val SP_VISEME_12: Int = 12

const val SP_VISEME_13: Int = 13

const val SP_VISEME_14: Int = 14

const val SP_VISEME_15: Int = 15

const val SP_VISEME_16: Int = 16

const val SP_VISEME_17: Int = 17

const val SP_VISEME_18: Int = 18

const val SP_VISEME_19: Int = 19

const val SP_VISEME_20: Int = 20

const val SP_VISEME_21: Int = 21

typealias SPVLIMITS = Int

const val SPMIN_VOLUME: Int = 0

const val SPMAX_VOLUME: Int = 100

const val SPMIN_RATE: Int = -10

const val SPMAX_RATE: Int = 10

class SPVOICESTATUS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(52, 4)

    var ulCurrentStream: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ulLastStreamQueued: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var hrLastResult: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var dwRunningState: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var ulInputWordPos: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var ulInputWordLen: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var ulInputSentPos: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var ulInputSentLen: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var lBookmarkId: Int
        get() = memberAt<IntVar>(32L).value
        set(value) {
            memberAt<IntVar>(32L).value = value
        }
    var PhonemeId: UShort
        get() = memberAt<UShortVar>(36L).value
        set(value) {
            memberAt<UShortVar>(36L).value = value
        }
    var VisemeId: Int
        get() = memberAt<IntVar>(40L).value
        set(value) {
            memberAt<IntVar>(40L).value = value
        }
    var dwReserved1: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var dwReserved2: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
}

class SPVPITCH(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var MiddleAdj: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var RangeAdj: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
}

typealias SPVPRIORITY = Int

const val SPVPRI_NORMAL: Int = 0

const val SPVPRI_ALERT: Int = 1

const val SPVPRI_OVER: Int = 2

typealias SPVSKIPTYPE = Int

const val SPVST_SENTENCE: Int = 1

class SPVSTATE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    var eAction: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var LangID: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    var wReserved: UShort
        get() = memberAt<UShortVar>(6L).value
        set(value) {
            memberAt<UShortVar>(6L).value = value
        }
    var EmphAdj: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var RateAdj: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var Volume: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    val PitchAdj: SPVPITCH get() = memberAt(20L)
    var SilenceMSecs: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var pPhoneIds: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var ePartOfSpeech: Int
        get() = memberAt<IntVar>(40L).value
        set(value) {
            memberAt<IntVar>(40L).value = value
        }
    val Context: SPVCONTEXT get() = memberAt(48L)
}

class SPVTEXTFRAG(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(96, 8)

    var pNext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    val State: SPVSTATE get() = memberAt(8L)
    var pTextStart: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
    var ulTextLen: UInt
        get() = memberAt<UIntVar>(88L).value
        set(value) {
            memberAt<UIntVar>(88L).value = value
        }
    var ulTextSrcOffset: UInt
        get() = memberAt<UIntVar>(92L).value
        set(value) {
            memberAt<UIntVar>(92L).value = value
        }
}

class SPWORD(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var pNextWord: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var LangID: UShort
        get() = memberAt<UShortVar>(8L).value
        set(value) {
            memberAt<UShortVar>(8L).value = value
        }
    var wReserved: UShort
        get() = memberAt<UShortVar>(10L).value
        set(value) {
            memberAt<UShortVar>(10L).value = value
        }
    var eWordType: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var pszWord: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pFirstWordPronunciation: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

class SPWORDENTRY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var hWord: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var LangID: UShort
        get() = memberAt<UShortVar>(8L).value
        set(value) {
            memberAt<UShortVar>(8L).value = value
        }
    var pszDisplayText: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pszLexicalForm: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var aPhoneId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var pvClientContext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
}

typealias SPWORDHANDLE = COpaquePointer?

typealias SPWORDINFOOPT = Int

const val SPWIO_NONE: Int = 0

const val SPWIO_WANT_TEXT: Int = 1

class SPWORDLIST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var ulSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pvBuffer: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pFirstWord: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

typealias SPWORDPRONOUNCEABLE = Int

const val SPWP_UNKNOWN_WORD_UNPRONOUNCEABLE: Int = 0

const val SPWP_UNKNOWN_WORD_PRONOUNCEABLE: Int = 1

const val SPWP_KNOWN_WORD_PRONOUNCEABLE: Int = 2

class SPWORDPRONUNCIATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var pNextWordPronunciation: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var eLexiconType: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var LangID: UShort
        get() = memberAt<UShortVar>(12L).value
        set(value) {
            memberAt<UShortVar>(12L).value = value
        }
    var wPronunciationFlags: UShort
        get() = memberAt<UShortVar>(14L).value
        set(value) {
            memberAt<UShortVar>(14L).value = value
        }
    var ePartOfSpeech: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    val szPronunciation: CPointer<UShortVar> get() = arrayMemberAt(20L)
}

class SPWORDPRONUNCIATIONLIST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var ulSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pvBuffer: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pFirstWordPronunciation: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

typealias SPWORDTYPE = Int

const val eWORDTYPE_ADDED: Int = 1

const val eWORDTYPE_DELETED: Int = 2

typealias SPXMLRESULTOPTIONS = Int

const val SPXRO_SML: Int = 0

const val SPXRO_Alternates_SML: Int = 1

val SpAudioFormat: CValue<GUID> get() = guidOf(0x9ef96870u, 0xe160u, 0x4792u, 0x820d48cf0649e4ecuL)

val SpCompressedLexicon: CValue<GUID> get() = guidOf(0x90903716u, 0x2f42u, 0x11d3u, 0x9c2600c04f8ef87cuL)

val SpCustomStream: CValue<GUID> get() = guidOf(0x8dbef13fu, 0x1948u, 0x4aa8u, 0x8cf0048eebed95d8uL)

val SpDataKey: CValue<GUID> get() = guidOf(0xd9f6ee60u, 0x58c9u, 0x458bu, 0x88e12f908fd7f87cuL)

val SpFileStream: CValue<GUID> get() = guidOf(0x947812b3u, 0x2ae1u, 0x4644u, 0xba869e90ded7ec91uL)

val SpGramCompBackend: CValue<GUID> get() = guidOf(0xda93e903u, 0xc843u, 0x11d2u, 0xa08400c04f8ef9b5uL)

val SpGrammarCompiler: CValue<GUID> get() = guidOf(0xb1e29d59u, 0xa675u, 0x11d2u, 0x830200c04f8ee6c0uL)

val SpITNProcessor: CValue<GUID> get() = guidOf(0x12d73610u, 0xa1c9u, 0x11d3u, 0xbc9000c04f72df9fuL)

val SpInProcRecoContext: CValue<GUID> get() = guidOf(0x73ad6842u, 0xace0u, 0x45e8u, 0xa4dd8795881a2c2auL)

val SpInprocRecognizer: CValue<GUID> get() = guidOf(0x41b89b6bu, 0x9399u, 0x11d2u, 0x962300c04f8ee628uL)

val SpLexicon: CValue<GUID> get() = guidOf(0x655e396u, 0x25d0u, 0x11d3u, 0x9c2600c04f8ef87cuL)

val SpMMAudioEnum: CValue<GUID> get() = guidOf(0xab1890a0u, 0xe91fu, 0x11d2u, 0xbb9100c04f8ee6c0uL)

val SpMMAudioIn: CValue<GUID> get() = guidOf(0xcf3d2e50u, 0x53f2u, 0x11d2u, 0x960c00c04f8ee628uL)

val SpMMAudioOut: CValue<GUID> get() = guidOf(0xa8c680ebu, 0x3d32u, 0x11d2u, 0x9ee700c04f797396uL)

val SpMemoryStream: CValue<GUID> get() = guidOf(0x5fb7ef7du, 0xdff4u, 0x468au, 0xb6b72fcbd188f994uL)

val SpNotifyTranslator: CValue<GUID> get() = guidOf(0xe2ae5372u, 0x5d40u, 0x11d2u, 0x960e00c04f8ee628uL)

val SpNullPhoneConverter: CValue<GUID> get() = guidOf(0x455f24e9u, 0x7396u, 0x4a16u, 0x97157c0fdbe3efe3uL)

val SpObjectToken: CValue<GUID> get() = guidOf(0xef411752u, 0x3736u, 0x4cb4u, 0x9c8c8ef4ccb58efeuL)

val SpObjectTokenCategory: CValue<GUID> get() = guidOf(0xa910187fu, 0xc7au, 0x45acu, 0x92cc59edafb77b53uL)

val SpObjectTokenEnum: CValue<GUID> get() = guidOf(0x3918d75fu, 0xacbu, 0x41f2u, 0xb73392aa15bcecf6uL)

val SpPhoneConverter: CValue<GUID> get() = guidOf(0x9185f743u, 0x1143u, 0x4c28u, 0x86b5bff14f20e5c8uL)

val SpPhoneticAlphabetConverter: CValue<GUID> get() = guidOf(0x4f414126u, 0xdfe3u, 0x4629u, 0x99ee797978317eaduL)

val SpPhraseBuilder: CValue<GUID> get() = guidOf(0x777b6bbdu, 0x2ff2u, 0x11d3u, 0x88fe00c04f8ef9b5uL)

val SpPhraseInfoBuilder: CValue<GUID> get() = guidOf(0xc23fc28du, 0xc55fu, 0x4720u, 0x8b3291f73c2bd5d1uL)

val SpResourceManager: CValue<GUID> get() = guidOf(0x96749373u, 0x3391u, 0x11d2u, 0x9ee300c04f797396uL)

val SpSharedRecoContext: CValue<GUID> get() = guidOf(0x47206204u, 0x5ecau, 0x11d2u, 0x960f00c04f8ee628uL)

val SpSharedRecognizer: CValue<GUID> get() = guidOf(0x3bee4890u, 0x4fe9u, 0x4a37u, 0x8c1e5e7e12791c1fuL)

val SpShortcut: CValue<GUID> get() = guidOf(0xd722f1au, 0x9fcfu, 0x4e62u, 0x96d86df8f01a26aauL)

val SpStream: CValue<GUID> get() = guidOf(0x715d9c59u, 0x4442u, 0x11d2u, 0x960500c04f8ee628uL)

val SpStreamFormatConverter: CValue<GUID> get() = guidOf(0x7013943au, 0xe2ecu, 0x11d2u, 0xa08600c04f8ef9b5uL)

val SpTextSelectionInformation: CValue<GUID> get() = guidOf(0xf92030au, 0xcbfdu, 0x4ab8u, 0xa164ff5985547ff6uL)

val SpUnCompressedLexicon: CValue<GUID> get() = guidOf(0xc9e37c15u, 0xdf92u, 0x4727u, 0x85d672e5eeb6995auL)

val SpVoice: CValue<GUID> get() = guidOf(0x96749377u, 0x3391u, 0x11d2u, 0x9ee300c04f797396uL)

val SpW3CGrammarCompiler: CValue<GUID> get() = guidOf(0xd2c13906u, 0x51efu, 0x454eu, 0xbc67a52475ff074cuL)

val SpWaveFormatEx: CValue<GUID> get() = guidOf(0xc79a574cu, 0x63beu, 0x44b9u, 0x801f283f87f898beuL)

typealias SpeechAudioFormatType = Int

const val SAFTDefault: Int = -1

const val SAFTNoAssignedFormat: Int = 0

const val SAFTText: Int = 1

const val SAFTNonStandardFormat: Int = 2

const val SAFTExtendedAudioFormat: Int = 3

const val SAFT8kHz8BitMono: Int = 4

const val SAFT8kHz8BitStereo: Int = 5

const val SAFT8kHz16BitMono: Int = 6

const val SAFT8kHz16BitStereo: Int = 7

const val SAFT11kHz8BitMono: Int = 8

const val SAFT11kHz8BitStereo: Int = 9

const val SAFT11kHz16BitMono: Int = 10

const val SAFT11kHz16BitStereo: Int = 11

const val SAFT12kHz8BitMono: Int = 12

const val SAFT12kHz8BitStereo: Int = 13

const val SAFT12kHz16BitMono: Int = 14

const val SAFT12kHz16BitStereo: Int = 15

const val SAFT16kHz8BitMono: Int = 16

const val SAFT16kHz8BitStereo: Int = 17

const val SAFT16kHz16BitMono: Int = 18

const val SAFT16kHz16BitStereo: Int = 19

const val SAFT22kHz8BitMono: Int = 20

const val SAFT22kHz8BitStereo: Int = 21

const val SAFT22kHz16BitMono: Int = 22

const val SAFT22kHz16BitStereo: Int = 23

const val SAFT24kHz8BitMono: Int = 24

const val SAFT24kHz8BitStereo: Int = 25

const val SAFT24kHz16BitMono: Int = 26

const val SAFT24kHz16BitStereo: Int = 27

const val SAFT32kHz8BitMono: Int = 28

const val SAFT32kHz8BitStereo: Int = 29

const val SAFT32kHz16BitMono: Int = 30

const val SAFT32kHz16BitStereo: Int = 31

const val SAFT44kHz8BitMono: Int = 32

const val SAFT44kHz8BitStereo: Int = 33

const val SAFT44kHz16BitMono: Int = 34

const val SAFT44kHz16BitStereo: Int = 35

const val SAFT48kHz8BitMono: Int = 36

const val SAFT48kHz8BitStereo: Int = 37

const val SAFT48kHz16BitMono: Int = 38

const val SAFT48kHz16BitStereo: Int = 39

const val SAFTTrueSpeech_8kHz1BitMono: Int = 40

const val SAFTCCITT_ALaw_8kHzMono: Int = 41

const val SAFTCCITT_ALaw_8kHzStereo: Int = 42

const val SAFTCCITT_ALaw_11kHzMono: Int = 43

const val SAFTCCITT_ALaw_11kHzStereo: Int = 44

const val SAFTCCITT_ALaw_22kHzMono: Int = 45

const val SAFTCCITT_ALaw_22kHzStereo: Int = 46

const val SAFTCCITT_ALaw_44kHzMono: Int = 47

const val SAFTCCITT_ALaw_44kHzStereo: Int = 48

const val SAFTCCITT_uLaw_8kHzMono: Int = 49

const val SAFTCCITT_uLaw_8kHzStereo: Int = 50

const val SAFTCCITT_uLaw_11kHzMono: Int = 51

const val SAFTCCITT_uLaw_11kHzStereo: Int = 52

const val SAFTCCITT_uLaw_22kHzMono: Int = 53

const val SAFTCCITT_uLaw_22kHzStereo: Int = 54

const val SAFTCCITT_uLaw_44kHzMono: Int = 55

const val SAFTCCITT_uLaw_44kHzStereo: Int = 56

const val SAFTADPCM_8kHzMono: Int = 57

const val SAFTADPCM_8kHzStereo: Int = 58

const val SAFTADPCM_11kHzMono: Int = 59

const val SAFTADPCM_11kHzStereo: Int = 60

const val SAFTADPCM_22kHzMono: Int = 61

const val SAFTADPCM_22kHzStereo: Int = 62

const val SAFTADPCM_44kHzMono: Int = 63

const val SAFTADPCM_44kHzStereo: Int = 64

const val SAFTGSM610_8kHzMono: Int = 65

const val SAFTGSM610_11kHzMono: Int = 66

const val SAFTGSM610_22kHzMono: Int = 67

const val SAFTGSM610_44kHzMono: Int = 68

typealias SpeechAudioState = Int

const val SASClosed: Int = 0

const val SASStop: Int = 1

const val SASPause: Int = 2

const val SASRun: Int = 3

typealias SpeechBookmarkOptions = Int

const val SBONone: Int = 0

const val SBOPause: Int = 1

typealias SpeechDataKeyLocation = Int

const val SDKLDefaultLocation: Int = 0

const val SDKLCurrentUser: Int = 1

const val SDKLLocalMachine: Int = 2

const val SDKLCurrentConfig: Int = 5

typealias SpeechDiscardType = Int

const val SDTProperty: Int = 1

const val SDTReplacement: Int = 2

const val SDTRule: Int = 4

const val SDTDisplayText: Int = 8

const val SDTLexicalForm: Int = 16

const val SDTPronunciation: Int = 32

const val SDTAudio: Int = 64

const val SDTAlternates: Int = 128

const val SDTAll: Int = 255

typealias SpeechDisplayAttributes = Int

const val SDA_No_Trailing_Space: Int = 0

const val SDA_One_Trailing_Space: Int = 2

const val SDA_Two_Trailing_Spaces: Int = 4

const val SDA_Consume_Leading_Spaces: Int = 8

typealias SpeechEmulationCompareFlags = Int

const val SECFIgnoreCase: Int = 1

const val SECFIgnoreKanaType: Int = 65536

const val SECFIgnoreWidth: Int = 131072

const val SECFNoSpecialChars: Int = 536870912

const val SECFEmulateResult: Int = 1073741824

const val SECFDefault: Int = 196609

typealias SpeechEngineConfidence = Int

const val SECLowConfidence: Int = -1

const val SECNormalConfidence: Int = 0

const val SECHighConfidence: Int = 1

typealias SpeechFormatType = Int

const val SFTInput: Int = 0

const val SFTSREngine: Int = 1

typealias SpeechGrammarRuleStateTransitionType = Int

const val SGRSTTEpsilon: Int = 0

const val SGRSTTWord: Int = 1

const val SGRSTTRule: Int = 2

const val SGRSTTDictation: Int = 3

const val SGRSTTWildcard: Int = 4

const val SGRSTTTextBuffer: Int = 5

typealias SpeechGrammarState = Int

const val SGSEnabled: Int = 1

const val SGSDisabled: Int = 0

const val SGSExclusive: Int = 3

typealias SpeechGrammarWordType = Int

const val SGDisplay: Int = 0

const val SGLexical: Int = 1

const val SGPronounciation: Int = 2

const val SGLexicalNoSpecialChars: Int = 3

typealias SpeechInterference = Int

const val SINone: Int = 0

const val SINoise: Int = 1

const val SINoSignal: Int = 2

const val SITooLoud: Int = 3

const val SITooQuiet: Int = 4

const val SITooFast: Int = 5

const val SITooSlow: Int = 6

typealias SpeechLexiconType = Int

const val SLTUser: Int = 1

const val SLTApp: Int = 2

typealias SpeechLoadOption = Int

const val SLOStatic: Int = 0

const val SLODynamic: Int = 1

typealias SpeechPartOfSpeech = Int

const val SPSNotOverriden: Int = -1

const val SPSUnknown: Int = 0

const val SPSNoun: Int = 4096

const val SPSVerb: Int = 8192

const val SPSModifier: Int = 12288

const val SPSFunction: Int = 16384

const val SPSInterjection: Int = 20480

const val SPSLMA: Int = 28672

const val SPSSuppressWord: Int = 61440

typealias SpeechRecoContextState = Int

const val SRCS_Disabled: Int = 0

const val SRCS_Enabled: Int = 1

typealias SpeechRecoEvents = Int

const val SREStreamEnd: Int = 1

const val SRESoundStart: Int = 2

const val SRESoundEnd: Int = 4

const val SREPhraseStart: Int = 8

const val SRERecognition: Int = 16

const val SREHypothesis: Int = 32

const val SREBookmark: Int = 64

const val SREPropertyNumChange: Int = 128

const val SREPropertyStringChange: Int = 256

const val SREFalseRecognition: Int = 512

const val SREInterference: Int = 1024

const val SRERequestUI: Int = 2048

const val SREStateChange: Int = 4096

const val SREAdaptation: Int = 8192

const val SREStreamStart: Int = 16384

const val SRERecoOtherContext: Int = 32768

const val SREAudioLevel: Int = 65536

const val SREPrivate: Int = 262144

const val SREAllEvents: Int = 393215

typealias SpeechRecognitionType = Int

const val SRTStandard: Int = 0

const val SRTAutopause: Int = 1

const val SRTEmulated: Int = 2

const val SRTSMLTimeout: Int = 4

const val SRTExtendableParse: Int = 8

const val SRTReSent: Int = 16

typealias SpeechRecognizerState = Int

const val SRSInactive: Int = 0

const val SRSActive: Int = 1

const val SRSActiveAlways: Int = 2

const val SRSInactiveWithPurge: Int = 3

typealias SpeechRetainedAudioOptions = Int

const val SRAONone: Int = 0

const val SRAORetainAudio: Int = 1

typealias SpeechRuleAttributes = Int

const val SRATopLevel: Int = 1

const val SRADefaultToActive: Int = 2

const val SRAExport: Int = 4

const val SRAImport: Int = 8

const val SRAInterpreter: Int = 16

const val SRADynamic: Int = 32

const val SRARoot: Int = 64

typealias SpeechRuleState = Int

const val SGDSInactive: Int = 0

const val SGDSActive: Int = 1

const val SGDSActiveWithAutoPause: Int = 3

const val SGDSActiveUserDelimited: Int = 4

typealias SpeechRunState = Int

const val SRSEDone: Int = 1

const val SRSEIsSpeaking: Int = 2

typealias SpeechSpecialTransitionType = Int

const val SSTTWildcard: Int = 1

const val SSTTDictation: Int = 2

const val SSTTTextBuffer: Int = 3

typealias SpeechStreamFileMode = Int

const val SSFMOpenForRead: Int = 0

const val SSFMOpenReadWrite: Int = 1

const val SSFMCreate: Int = 2

const val SSFMCreateForWrite: Int = 3

typealias SpeechStreamSeekPositionType = UInt

const val SSSPTRelativeToStart: UInt = 0x0u

const val SSSPTRelativeToCurrentPosition: UInt = 0x1u

const val SSSPTRelativeToEnd: UInt = 0x2u

typealias SpeechTokenContext = UInt

const val STCInprocServer: UInt = 0x1u

const val STCInprocHandler: UInt = 0x2u

const val STCLocalServer: UInt = 0x4u

const val STCRemoteServer: UInt = 0x10u

const val STCAll: UInt = 0x17u

typealias SpeechTokenShellFolder = Int

const val STSF_AppData: Int = 26

const val STSF_LocalAppData: Int = 28

const val STSF_CommonAppData: Int = 35

const val STSF_FlagCreate: Int = 32768

typealias SpeechVisemeFeature = Int

const val SVF_None: Int = 0

const val SVF_Stressed: Int = 1

const val SVF_Emphasis: Int = 2

typealias SpeechVisemeType = Int

const val SVP_0: Int = 0

const val SVP_1: Int = 1

const val SVP_2: Int = 2

const val SVP_3: Int = 3

const val SVP_4: Int = 4

const val SVP_5: Int = 5

const val SVP_6: Int = 6

const val SVP_7: Int = 7

const val SVP_8: Int = 8

const val SVP_9: Int = 9

const val SVP_10: Int = 10

const val SVP_11: Int = 11

const val SVP_12: Int = 12

const val SVP_13: Int = 13

const val SVP_14: Int = 14

const val SVP_15: Int = 15

const val SVP_16: Int = 16

const val SVP_17: Int = 17

const val SVP_18: Int = 18

const val SVP_19: Int = 19

const val SVP_20: Int = 20

const val SVP_21: Int = 21

typealias SpeechVoiceEvents = Int

const val SVEStartInputStream: Int = 2

const val SVEEndInputStream: Int = 4

const val SVEVoiceChange: Int = 8

const val SVEBookmark: Int = 16

const val SVEWordBoundary: Int = 32

const val SVEPhoneme: Int = 64

const val SVESentenceBoundary: Int = 128

const val SVEViseme: Int = 256

const val SVEAudioLevel: Int = 512

const val SVEPrivate: Int = 32768

const val SVEAllEvents: Int = 33790

typealias SpeechVoicePriority = Int

const val SVPNormal: Int = 0

const val SVPAlert: Int = 1

const val SVPOver: Int = 2

typealias SpeechVoiceSpeakFlags = Int

const val SVSFDefault: Int = 0

const val SVSFlagsAsync: Int = 1

const val SVSFPurgeBeforeSpeak: Int = 2

const val SVSFIsFilename: Int = 4

const val SVSFIsXML: Int = 8

const val SVSFIsNotXML: Int = 16

const val SVSFPersistXML: Int = 32

const val SVSFNLPSpeakPunc: Int = 64

const val SVSFParseSapi: Int = 128

const val SVSFParseSsml: Int = 256

const val SVSFParseAutodetect: Int = 0

const val SVSFNLPMask: Int = 64

const val SVSFParseMask: Int = 384

const val SVSFVoiceMask: Int = 511

const val SVSFUnusedFlags: Int = -512

typealias SpeechWordPronounceable = Int

const val SWPUnknownWordUnpronounceable: Int = 0

const val SWPUnknownWordPronounceable: Int = 1

const val SWPKnownWordPronounceable: Int = 2

typealias SpeechWordType = Int

const val SWTAdded: Int = 1

const val SWTDeleted: Int = 2

private fun abi_ISpPrivateEngineCall_3(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abi_ISpPrivateEngineCall_4(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3))

open class _ISpPrivateEngineCall(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun CallEngine(pCallFrame: CPointer<*>?, ulCallFrameSize: UInt): Int = checkHresult(abi_ISpPrivateEngineCall_3(ptr, pCallFrame, ulCallFrameSize))
    fun CallEngine(pCallFrame: CValuesRef<*>?, ulCallFrameSize: UInt): Int = memScoped { CallEngine(pCallFrame?.getPointer(this), ulCallFrameSize) }
    fun CallEngineEx(pInFrame: CPointer<*>?, ulInFrameSize: UInt, ppCoMemOutFrame: CPointer<*>?, pulOutFrameSize: CPointer<*>?): Int = checkHresult(abi_ISpPrivateEngineCall_4(ptr, pInFrame, ulInFrameSize, ppCoMemOutFrame, pulOutFrameSize))
    fun CallEngineEx(pInFrame: CValuesRef<*>?, ulInFrameSize: UInt, ppCoMemOutFrame: CValuesRef<*>?, pulOutFrameSize: CValuesRef<*>?): Int = memScoped { CallEngineEx(pInFrame?.getPointer(this), ulInFrameSize, ppCoMemOutFrame?.getPointer(this), pulOutFrameSize?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8e7c791eu, 0x4467u, 0x11d3u, 0x972300c04f72db08uL)
    }
}

interface _ISpPrivateEngineCallImpl {
    fun CallEngine(pCallFrame: COpaquePointer?, ulCallFrameSize: UInt): Int
    fun CallEngineEx(pInFrame: COpaquePointer?, ulInFrameSize: UInt, ppCoMemOutFrame: COpaquePointer?, pulOutFrameSize: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8e7c791eu, 0x4467u, 0x11d3u, 0x972300c04f72db08uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x8e7c791eu, 0x4467u, 0x11d3u, 0x972300c04f72db08uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as _ISpPrivateEngineCallImpl).CallEngine(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as _ISpPrivateEngineCallImpl).CallEngineEx(a0, a1, a2, a3) } },
            ))
        }
    }
}

open class _ISpeechRecoContextEvents(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7b8fcb42u, 0xe9du, 0x4f00u, 0xa0487b04d6179d3duL)
    }
}

interface _ISpeechRecoContextEventsImpl : windows.win32.system.com.IDispatchImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7b8fcb42u, 0xe9du, 0x4f00u, 0xa0487b04d6179d3duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x7b8fcb42u, 0xe9du, 0x4f00u, 0xa0487b04d6179d3duL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as _ISpeechRecoContextEventsImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as _ISpeechRecoContextEventsImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as _ISpeechRecoContextEventsImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as _ISpeechRecoContextEventsImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
            ))
        }
    }
}

open class _ISpeechVoiceEvents(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa372acd1u, 0x3befu, 0x4bbdu, 0x8ffbcb3e2b416af8uL)
    }
}

interface _ISpeechVoiceEventsImpl : windows.win32.system.com.IDispatchImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa372acd1u, 0x3befu, 0x4bbdu, 0x8ffbcb3e2b416af8uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa372acd1u, 0x3befu, 0x4bbdu, 0x8ffbcb3e2b416af8uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as _ISpeechVoiceEventsImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as _ISpeechVoiceEventsImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as _ISpeechVoiceEventsImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as _ISpeechVoiceEventsImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
            ))
        }
    }
}

