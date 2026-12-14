@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.system.diagnostics.tracelogging

import kotlinx.cinterop.*
import windows.runtime.*

const val WINEVENT_CHANNEL_CLASSIC_TRACE: Int = 0

const val WINEVENT_CHANNEL_GLOBAL_SYSTEM: Int = 8

const val WINEVENT_CHANNEL_GLOBAL_APPLICATION: Int = 9

const val WINEVENT_CHANNEL_GLOBAL_SECURITY: Int = 10

const val WINEVENT_CHANNEL_TRACELOGGING: Int = 11

const val WINEVENT_CHANNEL_PROVIDERMETADATA: Int = 12

const val WINEVENT_LEVEL_LOG_ALWAYS: Int = 0

const val WINEVENT_LEVEL_CRITICAL: Int = 1

const val WINEVENT_LEVEL_ERROR: Int = 2

const val WINEVENT_LEVEL_WARNING: Int = 3

const val WINEVENT_LEVEL_INFO: Int = 4

const val WINEVENT_LEVEL_VERBOSE: Int = 5

const val WINEVENT_LEVEL_RESERVED_6: Int = 6

const val WINEVENT_LEVEL_RESERVED_7: Int = 7

const val WINEVENT_LEVEL_RESERVED_8: Int = 8

const val WINEVENT_LEVEL_RESERVED_9: Int = 9

const val WINEVENT_LEVEL_RESERVED_10: Int = 10

const val WINEVENT_LEVEL_RESERVED_11: Int = 11

const val WINEVENT_LEVEL_RESERVED_12: Int = 12

const val WINEVENT_LEVEL_RESERVED_13: Int = 13

const val WINEVENT_LEVEL_RESERVED_14: Int = 14

const val WINEVENT_LEVEL_RESERVED_15: Int = 15

const val WINEVENT_OPCODE_INFO: Int = 0

const val WINEVENT_OPCODE_START: Int = 1

const val WINEVENT_OPCODE_STOP: Int = 2

const val WINEVENT_OPCODE_DC_START: Int = 3

const val WINEVENT_OPCODE_DC_STOP: Int = 4

const val WINEVENT_OPCODE_EXTENSION: Int = 5

const val WINEVENT_OPCODE_REPLY: Int = 6

const val WINEVENT_OPCODE_RESUME: Int = 7

const val WINEVENT_OPCODE_SUSPEND: Int = 8

const val WINEVENT_OPCODE_SEND: Int = 9

const val WINEVENT_OPCODE_RECEIVE: Int = 240

const val WINEVENT_OPCODE_RESERVED_241: Int = 241

const val WINEVENT_OPCODE_RESERVED_242: Int = 242

const val WINEVENT_OPCODE_RESERVED_243: Int = 243

const val WINEVENT_OPCODE_RESERVED_244: Int = 244

const val WINEVENT_OPCODE_RESERVED_245: Int = 245

const val WINEVENT_OPCODE_RESERVED_246: Int = 246

const val WINEVENT_OPCODE_RESERVED_247: Int = 247

const val WINEVENT_OPCODE_RESERVED_248: Int = 248

const val WINEVENT_OPCODE_RESERVED_249: Int = 249

const val WINEVENT_OPCODE_RESERVED_250: Int = 250

const val WINEVENT_OPCODE_RESERVED_251: Int = 251

const val WINEVENT_OPCODE_RESERVED_252: Int = 252

const val WINEVENT_OPCODE_RESERVED_253: Int = 253

const val WINEVENT_OPCODE_RESERVED_254: Int = 254

const val WINEVENT_OPCODE_RESERVED_255: Int = 255

const val WINEVENT_TASK_NONE: Int = 0

const val WINEVT_KEYWORD_ANY: Int = 0

const val WINEVENT_KEYWORD_RESPONSE_TIME: Long = 281474976710656L

const val WINEVENT_KEYWORD_RESERVED_49: Long = 562949953421312L

const val WINEVENT_KEYWORD_WDI_DIAG: Long = 1125899906842624L

const val WINEVENT_KEYWORD_SQM: Long = 2251799813685248L

const val WINEVENT_KEYWORD_AUDIT_FAILURE: Long = 4503599627370496L

const val WINEVENT_KEYWORD_AUDIT_SUCCESS: Long = 9007199254740992L

const val WINEVENT_KEYWORD_CORRELATION_HINT: Long = 18014398509481984L

const val WINEVENT_KEYWORD_EVENTLOG_CLASSIC: Long = 36028797018963968L

const val WINEVENT_KEYWORD_RESERVED_56: Long = 72057594037927936L

const val WINEVENT_KEYWORD_RESERVED_57: Long = 144115188075855872L

const val WINEVENT_KEYWORD_RESERVED_58: Long = 288230376151711744L

const val WINEVENT_KEYWORD_RESERVED_59: Long = 576460752303423488L

const val WINEVENT_KEYWORD_RESERVED_60: Long = 1152921504606846976L

const val WINEVENT_KEYWORD_RESERVED_61: Long = 2305843009213693952L

const val WINEVENT_KEYWORD_RESERVED_62: Long = 4611686018427387904L

const val WINEVENT_KEYWORD_RESERVED_63: ULong = 0x8000000000000000uL

const val MSG_category_Devices: Int = 1

const val MSG_category_Disk: Int = 2

const val MSG_category_Printers: Int = 3

const val MSG_category_Services: Int = 4

const val MSG_category_Shell: Int = 5

const val MSG_category_SystemEvent: Int = 6

const val MSG_category_Network: Int = 7

const val MSG_channel_Application: Int = 256

const val MSG_channel_Security: Int = 257

const val MSG_channel_System: Int = 258

const val MSG_keyword_AnyKeyword: Int = 268435456

const val MSG_keyword_ResponseTime: Int = 268435505

const val MSG_keyword_WDIDiag: Int = 268435507

const val MSG_keyword_SQM: Int = 268435508

const val MSG_keyword_AuditFailure: Int = 268435509

const val MSG_keyword_AuditSuccess: Int = 268435510

const val MSG_keyword_CorrelationHint: Int = 268435511

const val MSG_keyword_Classic: Int = 268435512

const val MSG_opcode_Info: Int = 805306368

const val MSG_opcode_Start: Int = 805371904

const val MSG_opcode_Stop: Int = 805437440

const val MSG_opcode_DCStart: Int = 805502976

const val MSG_opcode_DCStop: Int = 805568512

const val MSG_opcode_Extension: Int = 805634048

const val MSG_opcode_Reply: Int = 805699584

const val MSG_opcode_Resume: Int = 805765120

const val MSG_opcode_Suspend: Int = 805830656

const val MSG_opcode_Send: Int = 805896192

const val MSG_opcode_Receive: Int = 821035008

const val MSG_level_LogAlways: Int = 1342177280

const val MSG_level_Critical: Int = 1342177281

const val MSG_level_Error: Int = 1342177282

const val MSG_level_Warning: Int = 1342177283

const val MSG_level_Informational: Int = 1342177284

const val MSG_level_Verbose: Int = 1342177285

const val MSG_task_None: Int = 1879048192

const val MSG_channel_TraceClassic: Int = -1879048191

const val MSG_channel_TraceLogging: Int = -1879048190

const val MSG_channel_ProviderMetadata: Int = -1879048189

