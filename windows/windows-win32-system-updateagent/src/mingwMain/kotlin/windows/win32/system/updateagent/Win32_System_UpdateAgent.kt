@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.system.updateagent

import kotlinx.cinterop.*
import windows.runtime.*

typealias AddServiceFlag = Int

const val asfAllowPendingRegistration: Int = 1

const val asfAllowOnlineRegistration: Int = 2

const val asfRegisterServiceWithAU: Int = 4

val LIBID_WUApiLib: CValue<GUID> get() = guidOf(0xb596cc9fu, 0x56e5u, 0x419eu, 0xa622e01bb457431euL)

const val UPDATE_LOCKDOWN_WEBSITE_ACCESS: UInt = 0x1u

const val WU_S_SERVICE_STOP: Int = 2359297

const val WU_S_SELFUPDATE: Int = 2359298

const val WU_S_UPDATE_ERROR: Int = 2359299

const val WU_S_MARKED_FOR_DISCONNECT: Int = 2359300

const val WU_S_REBOOT_REQUIRED: Int = 2359301

const val WU_S_ALREADY_INSTALLED: Int = 2359302

const val WU_S_ALREADY_UNINSTALLED: Int = 2359303

const val WU_S_ALREADY_DOWNLOADED: Int = 2359304

const val WU_S_SOME_UPDATES_SKIPPED_ON_BATTERY: Int = 2359305

const val WU_S_ALREADY_REVERTED: Int = 2359306

const val WU_S_SEARCH_CRITERIA_NOT_SUPPORTED: Int = 2359312

const val WU_S_UH_INSTALLSTILLPENDING: Int = 2367509

const val WU_S_UH_DOWNLOAD_SIZE_CALCULATED: Int = 2367510

const val WU_S_SIH_NOOP: Int = 2379777

const val WU_S_DM_ALREADYDOWNLOADING: Int = 2383873

const val WU_S_METADATA_SKIPPED_BY_ENFORCEMENTMODE: Int = 2388225

const val WU_S_METADATA_IGNORED_SIGNATURE_VERIFICATION: Int = 2388226

const val WU_S_SEARCH_LOAD_SHEDDING: Int = 2392065

const val WU_S_AAD_DEVICE_TICKET_NOT_NEEDED: Int = 2392066

const val WU_E_NO_SERVICE: Int = -2145124351

const val WU_E_MAX_CAPACITY_REACHED: Int = -2145124350

const val WU_E_UNKNOWN_ID: Int = -2145124349

const val WU_E_NOT_INITIALIZED: Int = -2145124348

const val WU_E_RANGEOVERLAP: Int = -2145124347

const val WU_E_TOOMANYRANGES: Int = -2145124346

const val WU_E_INVALIDINDEX: Int = -2145124345

const val WU_E_ITEMNOTFOUND: Int = -2145124344

const val WU_E_OPERATIONINPROGRESS: Int = -2145124343

const val WU_E_COULDNOTCANCEL: Int = -2145124342

const val WU_E_CALL_CANCELLED: Int = -2145124341

const val WU_E_NOOP: Int = -2145124340

const val WU_E_XML_MISSINGDATA: Int = -2145124339

const val WU_E_XML_INVALID: Int = -2145124338

const val WU_E_CYCLE_DETECTED: Int = -2145124337

const val WU_E_TOO_DEEP_RELATION: Int = -2145124336

const val WU_E_INVALID_RELATIONSHIP: Int = -2145124335

const val WU_E_REG_VALUE_INVALID: Int = -2145124334

const val WU_E_DUPLICATE_ITEM: Int = -2145124333

const val WU_E_INVALID_INSTALL_REQUESTED: Int = -2145124332

const val WU_E_INSTALL_NOT_ALLOWED: Int = -2145124330

const val WU_E_NOT_APPLICABLE: Int = -2145124329

const val WU_E_NO_USERTOKEN: Int = -2145124328

const val WU_E_EXCLUSIVE_INSTALL_CONFLICT: Int = -2145124327

const val WU_E_POLICY_NOT_SET: Int = -2145124326

const val WU_E_SELFUPDATE_IN_PROGRESS: Int = -2145124325

const val WU_E_INVALID_UPDATE: Int = -2145124323

const val WU_E_SERVICE_STOP: Int = -2145124322

const val WU_E_NO_CONNECTION: Int = -2145124321

const val WU_E_NO_INTERACTIVE_USER: Int = -2145124320

const val WU_E_TIME_OUT: Int = -2145124319

const val WU_E_ALL_UPDATES_FAILED: Int = -2145124318

const val WU_E_EULAS_DECLINED: Int = -2145124317

const val WU_E_NO_UPDATE: Int = -2145124316

const val WU_E_USER_ACCESS_DISABLED: Int = -2145124315

const val WU_E_INVALID_UPDATE_TYPE: Int = -2145124314

const val WU_E_URL_TOO_LONG: Int = -2145124313

const val WU_E_UNINSTALL_NOT_ALLOWED: Int = -2145124312

const val WU_E_INVALID_PRODUCT_LICENSE: Int = -2145124311

const val WU_E_MISSING_HANDLER: Int = -2145124310

const val WU_E_LEGACYSERVER: Int = -2145124309

const val WU_E_BIN_SOURCE_ABSENT: Int = -2145124308

const val WU_E_SOURCE_ABSENT: Int = -2145124307

const val WU_E_WU_DISABLED: Int = -2145124306

const val WU_E_CALL_CANCELLED_BY_POLICY: Int = -2145124305

const val WU_E_INVALID_PROXY_SERVER: Int = -2145124304

const val WU_E_INVALID_FILE: Int = -2145124303

const val WU_E_INVALID_CRITERIA: Int = -2145124302

const val WU_E_EULA_UNAVAILABLE: Int = -2145124301

const val WU_E_DOWNLOAD_FAILED: Int = -2145124300

const val WU_E_UPDATE_NOT_PROCESSED: Int = -2145124299

const val WU_E_INVALID_OPERATION: Int = -2145124298

const val WU_E_NOT_SUPPORTED: Int = -2145124297

const val WU_E_WINHTTP_INVALID_FILE: Int = -2145124296

const val WU_E_TOO_MANY_RESYNC: Int = -2145124295

const val WU_E_NO_SERVER_CORE_SUPPORT: Int = -2145124288

const val WU_E_SYSPREP_IN_PROGRESS: Int = -2145124287

const val WU_E_UNKNOWN_SERVICE: Int = -2145124286

const val WU_E_NO_UI_SUPPORT: Int = -2145124285

const val WU_E_PER_MACHINE_UPDATE_ACCESS_DENIED: Int = -2145124284

const val WU_E_UNSUPPORTED_SEARCHSCOPE: Int = -2145124283

const val WU_E_BAD_FILE_URL: Int = -2145124282

const val WU_E_REVERT_NOT_ALLOWED: Int = -2145124281

const val WU_E_INVALID_NOTIFICATION_INFO: Int = -2145124280

const val WU_E_OUTOFRANGE: Int = -2145124279

const val WU_E_SETUP_IN_PROGRESS: Int = -2145124278

const val WU_E_ORPHANED_DOWNLOAD_JOB: Int = -2145124277

const val WU_E_LOW_BATTERY: Int = -2145124276

const val WU_E_INFRASTRUCTUREFILE_INVALID_FORMAT: Int = -2145124275

const val WU_E_INFRASTRUCTUREFILE_REQUIRES_SSL: Int = -2145124274

const val WU_E_IDLESHUTDOWN_OPCOUNT_DISCOVERY: Int = -2145124273

const val WU_E_IDLESHUTDOWN_OPCOUNT_SEARCH: Int = -2145124272

const val WU_E_IDLESHUTDOWN_OPCOUNT_DOWNLOAD: Int = -2145124271

const val WU_E_IDLESHUTDOWN_OPCOUNT_INSTALL: Int = -2145124270

const val WU_E_IDLESHUTDOWN_OPCOUNT_OTHER: Int = -2145124269

const val WU_E_INTERACTIVE_CALL_CANCELLED: Int = -2145124268

const val WU_E_AU_CALL_CANCELLED: Int = -2145124267

const val WU_E_SYSTEM_UNSUPPORTED: Int = -2145124266

const val WU_E_NO_SUCH_HANDLER_PLUGIN: Int = -2145124265

const val WU_E_INVALID_SERIALIZATION_VERSION: Int = -2145124264

const val WU_E_NETWORK_COST_EXCEEDS_POLICY: Int = -2145124263

const val WU_E_CALL_CANCELLED_BY_HIDE: Int = -2145124262

const val WU_E_CALL_CANCELLED_BY_INVALID: Int = -2145124261

const val WU_E_INVALID_VOLUMEID: Int = -2145124260

const val WU_E_UNRECOGNIZED_VOLUMEID: Int = -2145124259

const val WU_E_EXTENDEDERROR_NOTSET: Int = -2145124258

const val WU_E_EXTENDEDERROR_FAILED: Int = -2145124257

const val WU_E_IDLESHUTDOWN_OPCOUNT_SERVICEREGISTRATION: Int = -2145124256

const val WU_E_FILETRUST_SHA2SIGNATURE_MISSING: Int = -2145124255

const val WU_E_UPDATE_NOT_APPROVED: Int = -2145124254

const val WU_E_CALL_CANCELLED_BY_INTERACTIVE_SEARCH: Int = -2145124253

const val WU_E_INSTALL_JOB_RESUME_NOT_ALLOWED: Int = -2145124252

const val WU_E_INSTALL_JOB_NOT_SUSPENDED: Int = -2145124251

const val WU_E_INSTALL_USERCONTEXT_ACCESSDENIED: Int = -2145124250

const val WU_E_FEATURE_CONTAINMENT_NOT_ENABLED: Int = -2145124249

const val WU_E_COULD_NOT_EVALUATE_PROPERTY: Int = -2145124248

const val WU_E_SERVICE_UNEXPECTED_EXIT: Int = -2145124247

const val WU_E_ACCESS_DENIED_CALLER_IDENTITY: Int = -2145124246

const val WU_E_SERVICE_REENABLE_ACCESS_DENIED: Int = -2145124245

const val WU_E_UPDATE_SESSIONDATA_CONFLICT: Int = -2145124244

const val WU_E_UNEXPECTED: Int = -2145120257

const val WU_E_MSI_WRONG_VERSION: Int = -2145120255

const val WU_E_MSI_NOT_CONFIGURED: Int = -2145120254

const val WU_E_MSP_DISABLED: Int = -2145120253

const val WU_E_MSI_WRONG_APP_CONTEXT: Int = -2145120252

const val WU_E_MSI_NOT_PRESENT: Int = -2145120251

const val WU_E_MSP_UNEXPECTED: Int = -2145116161

const val WU_E_PT_SOAPCLIENT_BASE: Int = -2145107968

const val WU_E_PT_SOAPCLIENT_INITIALIZE: Int = -2145107967

const val WU_E_PT_SOAPCLIENT_OUTOFMEMORY: Int = -2145107966

const val WU_E_PT_SOAPCLIENT_GENERATE: Int = -2145107965

const val WU_E_PT_SOAPCLIENT_CONNECT: Int = -2145107964

const val WU_E_PT_SOAPCLIENT_SEND: Int = -2145107963

const val WU_E_PT_SOAPCLIENT_SERVER: Int = -2145107962

const val WU_E_PT_SOAPCLIENT_SOAPFAULT: Int = -2145107961

const val WU_E_PT_SOAPCLIENT_PARSEFAULT: Int = -2145107960

const val WU_E_PT_SOAPCLIENT_READ: Int = -2145107959

const val WU_E_PT_SOAPCLIENT_PARSE: Int = -2145107958

const val WU_E_PT_SOAP_VERSION: Int = -2145107957

const val WU_E_PT_SOAP_MUST_UNDERSTAND: Int = -2145107956

const val WU_E_PT_SOAP_CLIENT: Int = -2145107955

const val WU_E_PT_SOAP_SERVER: Int = -2145107954

const val WU_E_PT_WMI_ERROR: Int = -2145107953

const val WU_E_PT_EXCEEDED_MAX_SERVER_TRIPS: Int = -2145107952

const val WU_E_PT_SUS_SERVER_NOT_SET: Int = -2145107951

const val WU_E_PT_DOUBLE_INITIALIZATION: Int = -2145107950

const val WU_E_PT_INVALID_COMPUTER_NAME: Int = -2145107949

const val WU_E_PT_REFRESH_CACHE_REQUIRED: Int = -2145107947

const val WU_E_PT_HTTP_STATUS_BAD_REQUEST: Int = -2145107946

const val WU_E_PT_HTTP_STATUS_DENIED: Int = -2145107945

const val WU_E_PT_HTTP_STATUS_FORBIDDEN: Int = -2145107944

const val WU_E_PT_HTTP_STATUS_NOT_FOUND: Int = -2145107943

const val WU_E_PT_HTTP_STATUS_BAD_METHOD: Int = -2145107942

const val WU_E_PT_HTTP_STATUS_PROXY_AUTH_REQ: Int = -2145107941

const val WU_E_PT_HTTP_STATUS_REQUEST_TIMEOUT: Int = -2145107940

const val WU_E_PT_HTTP_STATUS_CONFLICT: Int = -2145107939

const val WU_E_PT_HTTP_STATUS_GONE: Int = -2145107938

const val WU_E_PT_HTTP_STATUS_SERVER_ERROR: Int = -2145107937

const val WU_E_PT_HTTP_STATUS_NOT_SUPPORTED: Int = -2145107936

const val WU_E_PT_HTTP_STATUS_BAD_GATEWAY: Int = -2145107935

const val WU_E_PT_HTTP_STATUS_SERVICE_UNAVAIL: Int = -2145107934

const val WU_E_PT_HTTP_STATUS_GATEWAY_TIMEOUT: Int = -2145107933

const val WU_E_PT_HTTP_STATUS_VERSION_NOT_SUP: Int = -2145107932

const val WU_E_PT_FILE_LOCATIONS_CHANGED: Int = -2145107931

const val WU_E_PT_REGISTRATION_NOT_SUPPORTED: Int = -2145107930

const val WU_E_PT_NO_AUTH_PLUGINS_REQUESTED: Int = -2145107929

const val WU_E_PT_NO_AUTH_COOKIES_CREATED: Int = -2145107928

const val WU_E_PT_INVALID_CONFIG_PROP: Int = -2145107927

const val WU_E_PT_CONFIG_PROP_MISSING: Int = -2145107926

const val WU_E_PT_HTTP_STATUS_NOT_MAPPED: Int = -2145107925

const val WU_E_PT_WINHTTP_NAME_NOT_RESOLVED: Int = -2145107924

const val WU_E_PT_LOAD_SHEDDING: Int = -2145107923

const val WU_E_PT_CLIENT_ENFORCED_LOAD_SHEDDING: Int = -2145107922

const val WU_E_PT_SAME_REDIR_ID: Int = -2145103827

const val WU_E_PT_NO_MANAGED_RECOVER: Int = -2145103826

const val WU_E_PT_ECP_SUCCEEDED_WITH_ERRORS: Int = -2145107921

const val WU_E_PT_ECP_INIT_FAILED: Int = -2145107920

const val WU_E_PT_ECP_INVALID_FILE_FORMAT: Int = -2145107919

const val WU_E_PT_ECP_INVALID_METADATA: Int = -2145107918

const val WU_E_PT_ECP_FAILURE_TO_EXTRACT_DIGEST: Int = -2145107917

const val WU_E_PT_ECP_FAILURE_TO_DECOMPRESS_CAB_FILE: Int = -2145107916

const val WU_E_PT_ECP_FILE_LOCATION_ERROR: Int = -2145107915

const val WU_E_PT_CATALOG_SYNC_REQUIRED: Int = -2145123274

const val WU_E_PT_SECURITY_VERIFICATION_FAILURE: Int = -2145123273

const val WU_E_PT_ENDPOINT_UNREACHABLE: Int = -2145123272

const val WU_E_PT_INVALID_FORMAT: Int = -2145123271

const val WU_E_PT_INVALID_URL: Int = -2145123270

const val WU_E_PT_NWS_NOT_LOADED: Int = -2145123269

const val WU_E_PT_PROXY_AUTH_SCHEME_NOT_SUPPORTED: Int = -2145123268

const val WU_E_SERVICEPROP_NOTAVAIL: Int = -2145123267

const val WU_E_PT_ENDPOINT_REFRESH_REQUIRED: Int = -2145123266

const val WU_E_PT_ENDPOINTURL_NOTAVAIL: Int = -2145123265

const val WU_E_PT_ENDPOINT_DISCONNECTED: Int = -2145123264

const val WU_E_PT_INVALID_OPERATION: Int = -2145123263

const val WU_E_PT_OBJECT_FAULTED: Int = -2145123262

const val WU_E_PT_NUMERIC_OVERFLOW: Int = -2145123261

const val WU_E_PT_OPERATION_ABORTED: Int = -2145123260

const val WU_E_PT_OPERATION_ABANDONED: Int = -2145123259

const val WU_E_PT_QUOTA_EXCEEDED: Int = -2145123258

const val WU_E_PT_NO_TRANSLATION_AVAILABLE: Int = -2145123257

const val WU_E_PT_ADDRESS_IN_USE: Int = -2145123256

const val WU_E_PT_ADDRESS_NOT_AVAILABLE: Int = -2145123255

const val WU_E_PT_OTHER: Int = -2145123254

const val WU_E_PT_SECURITY_SYSTEM_FAILURE: Int = -2145123253

const val WU_E_PT_DATA_BOUNDARY_RESTRICTED: Int = -2145107712

const val WU_E_PT_GENERAL_AAD_CLIENT_ERROR: Int = -2145107711

const val WU_E_PT_UNEXPECTED: Int = -2145103873

const val WU_E_REDIRECTOR_LOAD_XML: Int = -2145103871

const val WU_E_REDIRECTOR_S_FALSE: Int = -2145103870

const val WU_E_REDIRECTOR_ID_SMALLER: Int = -2145103869

const val WU_E_REDIRECTOR_UNKNOWN_SERVICE: Int = -2145103868

const val WU_E_REDIRECTOR_UNSUPPORTED_CONTENTTYPE: Int = -2145103867

const val WU_E_REDIRECTOR_INVALID_RESPONSE: Int = -2145103866

const val WU_E_REDIRECTOR_ATTRPROVIDER_EXCEEDED_MAX_NAMEVALUE: Int = -2145103864

const val WU_E_REDIRECTOR_ATTRPROVIDER_INVALID_NAME: Int = -2145103863

const val WU_E_REDIRECTOR_ATTRPROVIDER_INVALID_VALUE: Int = -2145103862

const val WU_E_REDIRECTOR_SLS_GENERIC_ERROR: Int = -2145103861

const val WU_E_REDIRECTOR_CONNECT_POLICY: Int = -2145103860

const val WU_E_REDIRECTOR_ONLINE_DISALLOWED: Int = -2145103859

const val WU_E_REDIRECTOR_UNEXPECTED: Int = -2145103617

const val WU_E_SIH_VERIFY_DOWNLOAD_ENGINE: Int = -2145103615

const val WU_E_SIH_VERIFY_DOWNLOAD_PAYLOAD: Int = -2145103614

const val WU_E_SIH_VERIFY_STAGE_ENGINE: Int = -2145103613

const val WU_E_SIH_VERIFY_STAGE_PAYLOAD: Int = -2145103612

const val WU_E_SIH_ACTION_NOT_FOUND: Int = -2145103611

const val WU_E_SIH_SLS_PARSE: Int = -2145103610

const val WU_E_SIH_INVALIDHASH: Int = -2145103609

const val WU_E_SIH_NO_ENGINE: Int = -2145103608

const val WU_E_SIH_POST_REBOOT_INSTALL_FAILED: Int = -2145103607

const val WU_E_SIH_POST_REBOOT_NO_CACHED_SLS_RESPONSE: Int = -2145103606

const val WU_E_SIH_PARSE: Int = -2145103605

const val WU_E_SIH_SECURITY: Int = -2145103604

const val WU_E_SIH_PPL: Int = -2145103603

const val WU_E_SIH_POLICY: Int = -2145103602

const val WU_E_SIH_STDEXCEPTION: Int = -2145103601

const val WU_E_SIH_NONSTDEXCEPTION: Int = -2145103600

const val WU_E_SIH_ENGINE_EXCEPTION: Int = -2145103599

const val WU_E_SIH_BLOCKED_FOR_PLATFORM: Int = -2145103598

const val WU_E_SIH_ANOTHER_INSTANCE_RUNNING: Int = -2145103597

const val WU_E_SIH_DNSRESILIENCY_OFF: Int = -2145103596

const val WU_E_SIH_UNEXPECTED: Int = -2145103361

const val WU_E_DRV_PRUNED: Int = -2145075199

const val WU_E_DRV_NOPROP_OR_LEGACY: Int = -2145075198

const val WU_E_DRV_REG_MISMATCH: Int = -2145075197

const val WU_E_DRV_NO_METADATA: Int = -2145075196

const val WU_E_DRV_MISSING_ATTRIBUTE: Int = -2145075195

const val WU_E_DRV_SYNC_FAILED: Int = -2145075194

const val WU_E_DRV_NO_PRINTER_CONTENT: Int = -2145075193

const val WU_E_DRV_DEVICE_PROBLEM: Int = -2145075192

const val WU_E_DRV_UNEXPECTED: Int = -2145071105

const val WU_E_DS_SHUTDOWN: Int = -2145091584

const val WU_E_DS_INUSE: Int = -2145091583

const val WU_E_DS_INVALID: Int = -2145091582

const val WU_E_DS_TABLEMISSING: Int = -2145091581

const val WU_E_DS_TABLEINCORRECT: Int = -2145091580

const val WU_E_DS_INVALIDTABLENAME: Int = -2145091579

const val WU_E_DS_BADVERSION: Int = -2145091578

const val WU_E_DS_NODATA: Int = -2145091577

const val WU_E_DS_MISSINGDATA: Int = -2145091576

const val WU_E_DS_MISSINGREF: Int = -2145091575

const val WU_E_DS_UNKNOWNHANDLER: Int = -2145091574

const val WU_E_DS_CANTDELETE: Int = -2145091573

const val WU_E_DS_LOCKTIMEOUTEXPIRED: Int = -2145091572

const val WU_E_DS_NOCATEGORIES: Int = -2145091571

const val WU_E_DS_ROWEXISTS: Int = -2145091570

const val WU_E_DS_STOREFILELOCKED: Int = -2145091569

const val WU_E_DS_CANNOTREGISTER: Int = -2145091568

const val WU_E_DS_UNABLETOSTART: Int = -2145091567

const val WU_E_DS_DUPLICATEUPDATEID: Int = -2145091565

const val WU_E_DS_UNKNOWNSERVICE: Int = -2145091564

const val WU_E_DS_SERVICEEXPIRED: Int = -2145091563

const val WU_E_DS_DECLINENOTALLOWED: Int = -2145091562

const val WU_E_DS_TABLESESSIONMISMATCH: Int = -2145091561

const val WU_E_DS_SESSIONLOCKMISMATCH: Int = -2145091560

const val WU_E_DS_NEEDWINDOWSSERVICE: Int = -2145091559

const val WU_E_DS_INVALIDOPERATION: Int = -2145091558

const val WU_E_DS_SCHEMAMISMATCH: Int = -2145091557

const val WU_E_DS_RESETREQUIRED: Int = -2145091556

const val WU_E_DS_IMPERSONATED: Int = -2145091555

const val WU_E_DS_DATANOTAVAILABLE: Int = -2145091554

const val WU_E_DS_DATANOTLOADED: Int = -2145091553

const val WU_E_DS_NODATA_NOSUCHREVISION: Int = -2145091552

const val WU_E_DS_NODATA_NOSUCHUPDATE: Int = -2145091551

const val WU_E_DS_NODATA_EULA: Int = -2145091550

const val WU_E_DS_NODATA_SERVICE: Int = -2145091549

const val WU_E_DS_NODATA_COOKIE: Int = -2145091548

const val WU_E_DS_NODATA_TIMER: Int = -2145091547

const val WU_E_DS_NODATA_CCR: Int = -2145091546

const val WU_E_DS_NODATA_FILE: Int = -2145091545

const val WU_E_DS_NODATA_DOWNLOADJOB: Int = -2145091544

const val WU_E_DS_NODATA_TMI: Int = -2145091543

const val WU_E_DS_UNKNOWNSERVICE_NOTFOUND: Int = -2145091542

const val WU_E_DS_UNKNOWNSERVICE_DELETEPENDING: Int = -2145091541

const val WU_E_DS_UNKNOWNSERVICE_REMOVED: Int = -2145091540

const val WU_E_DS_UNEXPECTED: Int = -2145087489

const val WU_E_INVENTORY_PARSEFAILED: Int = -2145087487

const val WU_E_INVENTORY_GET_INVENTORY_TYPE_FAILED: Int = -2145087486

const val WU_E_INVENTORY_RESULT_UPLOAD_FAILED: Int = -2145087485

const val WU_E_INVENTORY_UNEXPECTED: Int = -2145087484

const val WU_E_INVENTORY_WMI_ERROR: Int = -2145087483

const val WU_E_AU_NOSERVICE: Int = -2145083392

const val WU_E_AU_NONLEGACYSERVER: Int = -2145083390

const val WU_E_AU_LEGACYCLIENTDISABLED: Int = -2145083389

const val WU_E_AU_PAUSED: Int = -2145083388

const val WU_E_AU_NO_REGISTERED_SERVICE: Int = -2145083387

const val WU_E_AU_DETECT_SVCID_MISMATCH: Int = -2145083386

const val WU_E_REBOOT_IN_PROGRESS: Int = -2145083385

const val WU_E_AU_OOBE_IN_PROGRESS: Int = -2145083384

const val WU_E_AU_UNEXPECTED: Int = -2145079297

const val WU_E_UH_REMOTEUNAVAILABLE: Int = -2145116160

const val WU_E_UH_LOCALONLY: Int = -2145116159

const val WU_E_UH_UNKNOWNHANDLER: Int = -2145116158

const val WU_E_UH_REMOTEALREADYACTIVE: Int = -2145116157

const val WU_E_UH_DOESNOTSUPPORTACTION: Int = -2145116156

const val WU_E_UH_WRONGHANDLER: Int = -2145116155

const val WU_E_UH_INVALIDMETADATA: Int = -2145116154

const val WU_E_UH_INSTALLERHUNG: Int = -2145116153

const val WU_E_UH_OPERATIONCANCELLED: Int = -2145116152

const val WU_E_UH_BADHANDLERXML: Int = -2145116151

const val WU_E_UH_CANREQUIREINPUT: Int = -2145116150

const val WU_E_UH_INSTALLERFAILURE: Int = -2145116149

const val WU_E_UH_FALLBACKTOSELFCONTAINED: Int = -2145116148

const val WU_E_UH_NEEDANOTHERDOWNLOAD: Int = -2145116147

const val WU_E_UH_NOTIFYFAILURE: Int = -2145116146

const val WU_E_UH_INCONSISTENT_FILE_NAMES: Int = -2145116145

const val WU_E_UH_FALLBACKERROR: Int = -2145116144

const val WU_E_UH_TOOMANYDOWNLOADREQUESTS: Int = -2145116143

const val WU_E_UH_UNEXPECTEDCBSRESPONSE: Int = -2145116142

const val WU_E_UH_BADCBSPACKAGEID: Int = -2145116141

const val WU_E_UH_POSTREBOOTSTILLPENDING: Int = -2145116140

const val WU_E_UH_POSTREBOOTRESULTUNKNOWN: Int = -2145116139

const val WU_E_UH_POSTREBOOTUNEXPECTEDSTATE: Int = -2145116138

const val WU_E_UH_NEW_SERVICING_STACK_REQUIRED: Int = -2145116137

const val WU_E_UH_CALLED_BACK_FAILURE: Int = -2145116136

const val WU_E_UH_CUSTOMINSTALLER_INVALID_SIGNATURE: Int = -2145116135

const val WU_E_UH_UNSUPPORTED_INSTALLCONTEXT: Int = -2145116134

const val WU_E_UH_INVALID_TARGETSESSION: Int = -2145116133

const val WU_E_UH_DECRYPTFAILURE: Int = -2145116132

const val WU_E_UH_HANDLER_DISABLEDUNTILREBOOT: Int = -2145116131

const val WU_E_UH_APPX_NOT_PRESENT: Int = -2145116130

const val WU_E_UH_NOTREADYTOCOMMIT: Int = -2145116129

const val WU_E_UH_APPX_INVALID_PACKAGE_VOLUME: Int = -2145116128

const val WU_E_UH_APPX_DEFAULT_PACKAGE_VOLUME_UNAVAILABLE: Int = -2145116127

const val WU_E_UH_APPX_INSTALLED_PACKAGE_VOLUME_UNAVAILABLE: Int = -2145116126

const val WU_E_UH_APPX_PACKAGE_FAMILY_NOT_FOUND: Int = -2145116125

const val WU_E_UH_APPX_SYSTEM_VOLUME_NOT_FOUND: Int = -2145116124

const val WU_E_UH_UA_SESSION_INFO_VERSION_NOT_SUPPORTED: Int = -2145116123

const val WU_E_UH_RESERVICING_REQUIRED_BASELINE: Int = -2145116122

const val WU_E_UH_TIMEOUT: Int = -2145116121

const val WU_E_UH_DRV_PREINSTALL_OPERATION_FAILED: Int = -2145116120

const val WU_E_UH_DRV_INSTALL_REJECTED_REBOOT_LEVEL: Int = -2145116119

const val WU_E_UH_UNEXPECTED: Int = -2145112065

const val WU_E_DM_URLNOTAVAILABLE: Int = -2145099775

const val WU_E_DM_INCORRECTFILEHASH: Int = -2145099774

const val WU_E_DM_UNKNOWNALGORITHM: Int = -2145099773

const val WU_E_DM_NEEDDOWNLOADREQUEST: Int = -2145099772

const val WU_E_DM_NONETWORK: Int = -2145099771

const val WU_E_DM_WRONGBITSVERSION: Int = -2145099770

const val WU_E_DM_NOTDOWNLOADED: Int = -2145099769

const val WU_E_DM_FAILTOCONNECTTOBITS: Int = -2145099768

const val WU_E_DM_BITSTRANSFERERROR: Int = -2145099767

const val WU_E_DM_DOWNLOADLOCATIONCHANGED: Int = -2145099766

const val WU_E_DM_CONTENTCHANGED: Int = -2145099765

const val WU_E_DM_DOWNLOADLIMITEDBYUPDATESIZE: Int = -2145099764

const val WU_E_DM_UNAUTHORIZED: Int = -2145099762

const val WU_E_DM_BG_ERROR_TOKEN_REQUIRED: Int = -2145099761

const val WU_E_DM_DOWNLOADSANDBOXNOTFOUND: Int = -2145099760

const val WU_E_DM_DOWNLOADFILEPATHUNKNOWN: Int = -2145099759

const val WU_E_DM_DOWNLOADFILEMISSING: Int = -2145099758

const val WU_E_DM_UPDATEREMOVED: Int = -2145099757

const val WU_E_DM_READRANGEFAILED: Int = -2145099756

const val WU_E_DM_UNAUTHORIZED_NO_USER: Int = -2145099754

const val WU_E_DM_UNAUTHORIZED_LOCAL_USER: Int = -2145099753

const val WU_E_DM_UNAUTHORIZED_DOMAIN_USER: Int = -2145099752

const val WU_E_DM_UNAUTHORIZED_MSA_USER: Int = -2145099751

const val WU_E_DM_FALLINGBACKTOBITS: Int = -2145099750

const val WU_E_DM_DOWNLOAD_VOLUME_CONFLICT: Int = -2145099749

const val WU_E_DM_SANDBOX_HASH_MISMATCH: Int = -2145099748

const val WU_E_DM_HARDRESERVEID_CONFLICT: Int = -2145099747

const val WU_E_DM_DOSVC_REQUIRED: Int = -2145099746

const val WU_E_DM_DOWNLOADTYPE_CONFLICT: Int = -2145099745

const val WU_E_DM_UNEXPECTED: Int = -2145095681

const val WU_E_SETUP_INVALID_INFDATA: Int = -2145071103

const val WU_E_SETUP_INVALID_IDENTDATA: Int = -2145071102

const val WU_E_SETUP_ALREADY_INITIALIZED: Int = -2145071101

const val WU_E_SETUP_NOT_INITIALIZED: Int = -2145071100

const val WU_E_SETUP_SOURCE_VERSION_MISMATCH: Int = -2145071099

const val WU_E_SETUP_TARGET_VERSION_GREATER: Int = -2145071098

const val WU_E_SETUP_REGISTRATION_FAILED: Int = -2145071097

const val WU_E_SELFUPDATE_SKIP_ON_FAILURE: Int = -2145071096

const val WU_E_SETUP_SKIP_UPDATE: Int = -2145071095

const val WU_E_SETUP_UNSUPPORTED_CONFIGURATION: Int = -2145071094

const val WU_E_SETUP_BLOCKED_CONFIGURATION: Int = -2145071093

const val WU_E_SETUP_REBOOT_TO_FIX: Int = -2145071092

const val WU_E_SETUP_ALREADYRUNNING: Int = -2145071091

const val WU_E_SETUP_REBOOTREQUIRED: Int = -2145071090

const val WU_E_SETUP_HANDLER_EXEC_FAILURE: Int = -2145071089

const val WU_E_SETUP_INVALID_REGISTRY_DATA: Int = -2145071088

const val WU_E_SELFUPDATE_REQUIRED: Int = -2145071087

const val WU_E_SELFUPDATE_REQUIRED_ADMIN: Int = -2145071086

const val WU_E_SETUP_WRONG_SERVER_VERSION: Int = -2145071085

const val WU_E_SETUP_DEFERRABLE_REBOOT_PENDING: Int = -2145071084

const val WU_E_SETUP_NON_DEFERRABLE_REBOOT_PENDING: Int = -2145071083

const val WU_E_SETUP_FAIL: Int = -2145071082

const val WU_E_SETUP_UNEXPECTED: Int = -2145067009

const val WU_E_EE_UNKNOWN_EXPRESSION: Int = -2145067007

const val WU_E_EE_INVALID_EXPRESSION: Int = -2145067006

const val WU_E_EE_MISSING_METADATA: Int = -2145067005

const val WU_E_EE_INVALID_VERSION: Int = -2145067004

const val WU_E_EE_NOT_INITIALIZED: Int = -2145067003

const val WU_E_EE_INVALID_ATTRIBUTEDATA: Int = -2145067002

const val WU_E_EE_CLUSTER_ERROR: Int = -2145067001

const val WU_E_EE_UNEXPECTED: Int = -2145062913

const val WU_E_INSTALLATION_RESULTS_UNKNOWN_VERSION: Int = -2145112063

const val WU_E_INSTALLATION_RESULTS_INVALID_DATA: Int = -2145112062

const val WU_E_INSTALLATION_RESULTS_NOT_FOUND: Int = -2145112061

const val WU_E_TRAYICON_FAILURE: Int = -2145112060

const val WU_E_NON_UI_MODE: Int = -2145107971

const val WU_E_WUCLTUI_UNSUPPORTED_VERSION: Int = -2145107970

const val WU_E_AUCLIENT_UNEXPECTED: Int = -2145107969

const val WU_E_REPORTER_EVENTCACHECORRUPT: Int = -2145062911

const val WU_E_REPORTER_EVENTNAMESPACEPARSEFAILED: Int = -2145062910

const val WU_E_INVALID_EVENT: Int = -2145062909

const val WU_E_SERVER_BUSY: Int = -2145062908

const val WU_E_CALLBACK_COOKIE_NOT_FOUND: Int = -2145062907

const val WU_E_REPORTER_UNEXPECTED: Int = -2145058817

const val WU_E_OL_INVALID_SCANFILE: Int = -2145095679

const val WU_E_OL_NEWCLIENT_REQUIRED: Int = -2145095678

const val WU_E_INVALID_EVENT_PAYLOAD: Int = -2145095677

const val WU_E_INVALID_EVENT_PAYLOADSIZE: Int = -2145095676

const val WU_E_SERVICE_NOT_REGISTERED: Int = -2145095675

const val WU_E_OL_UNEXPECTED: Int = -2145091585

const val WU_E_METADATA_NOOP: Int = -2145095424

const val WU_E_METADATA_CONFIG_INVALID_BINARY_ENCODING: Int = -2145095423

const val WU_E_METADATA_FETCH_CONFIG: Int = -2145095422

const val WU_E_METADATA_INVALID_PARAMETER: Int = -2145095420

const val WU_E_METADATA_UNEXPECTED: Int = -2145095419

const val WU_E_METADATA_NO_VERIFICATION_DATA: Int = -2145095418

const val WU_E_METADATA_BAD_FRAGMENTSIGNING_CONFIG: Int = -2145095417

const val WU_E_METADATA_FAILURE_PROCESSING_FRAGMENTSIGNING_CONFIG: Int = -2145095416

const val WU_E_METADATA_XML_MISSING: Int = -2145095392

const val WU_E_METADATA_XML_FRAGMENTSIGNING_MISSING: Int = -2145095391

const val WU_E_METADATA_XML_MODE_MISSING: Int = -2145095390

const val WU_E_METADATA_XML_MODE_INVALID: Int = -2145095389

const val WU_E_METADATA_XML_VALIDITY_INVALID: Int = -2145095388

const val WU_E_METADATA_XML_LEAFCERT_MISSING: Int = -2145095387

const val WU_E_METADATA_XML_INTERMEDIATECERT_MISSING: Int = -2145095386

const val WU_E_METADATA_XML_LEAFCERT_ID_MISSING: Int = -2145095385

const val WU_E_METADATA_XML_BASE64CERDATA_MISSING: Int = -2145095384

const val WU_E_METADATA_BAD_SIGNATURE: Int = -2145095360

const val WU_E_METADATA_UNSUPPORTED_HASH_ALG: Int = -2145095359

const val WU_E_METADATA_SIGNATURE_VERIFY_FAILED: Int = -2145095358

const val WU_E_METADATATRUST_CERTIFICATECHAIN_VERIFICATION: Int = -2145095344

const val WU_E_METADATATRUST_UNTRUSTED_CERTIFICATECHAIN: Int = -2145095343

const val WU_E_METADATA_TIMESTAMP_TOKEN_MISSING: Int = -2145095328

const val WU_E_METADATA_TIMESTAMP_TOKEN_VERIFICATION_FAILED: Int = -2145095327

const val WU_E_METADATA_TIMESTAMP_TOKEN_UNTRUSTED: Int = -2145095326

const val WU_E_METADATA_TIMESTAMP_TOKEN_VALIDITY_WINDOW: Int = -2145095325

const val WU_E_METADATA_TIMESTAMP_TOKEN_SIGNATURE: Int = -2145095324

const val WU_E_METADATA_TIMESTAMP_TOKEN_CERTCHAIN: Int = -2145095323

const val WU_E_METADATA_TIMESTAMP_TOKEN_REFRESHONLINE: Int = -2145095322

const val WU_E_METADATA_TIMESTAMP_TOKEN_ALL_BAD: Int = -2145095321

const val WU_E_METADATA_TIMESTAMP_TOKEN_NODATA: Int = -2145095320

const val WU_E_METADATA_TIMESTAMP_TOKEN_CACHELOOKUP: Int = -2145095319

const val WU_E_METADATA_TIMESTAMP_TOKEN_VALIDITYWINDOW_UNEXPECTED: Int = -2145095298

const val WU_E_METADATA_TIMESTAMP_TOKEN_UNEXPECTED: Int = -2145095297

const val WU_E_METADATA_CERT_MISSING: Int = -2145095296

const val WU_E_METADATA_LEAFCERT_BAD_TRANSPORT_ENCODING: Int = -2145095295

const val WU_E_METADATA_INTCERT_BAD_TRANSPORT_ENCODING: Int = -2145095294

const val WU_E_METADATA_CERT_UNTRUSTED: Int = -2145095293

const val WU_E_WUTASK_INPROGRESS: Int = -2145079295

const val WU_E_WUTASK_STATUS_DISABLED: Int = -2145079294

const val WU_E_WUTASK_NOT_STARTED: Int = -2145079293

const val WU_E_WUTASK_RETRY: Int = -2145079292

const val WU_E_WUTASK_CANCELINSTALL_DISALLOWED: Int = -2145079291

const val WU_E_UNKNOWN_HARDWARECAPABILITY: Int = -2145079039

const val WU_E_BAD_XML_HARDWARECAPABILITY: Int = -2145079038

const val WU_E_WMI_NOT_SUPPORTED: Int = -2145079037

const val WU_E_UPDATE_MERGE_NOT_ALLOWED: Int = -2145079036

const val WU_E_SKIPPED_UPDATE_INSTALLATION: Int = -2145079035

const val WU_E_SLS_INVALID_REVISION: Int = -2145078783

const val WU_E_FILETRUST_DUALSIGNATURE_RSA: Int = -2145078527

const val WU_E_FILETRUST_DUALSIGNATURE_ECC: Int = -2145078526

const val WU_E_TRUST_SUBJECT_NOT_TRUSTED: Int = -2145078525

const val WU_E_TRUST_PROVIDER_UNKNOWN: Int = -2145078524

const val c_szUpdatePropertyName_ContainsUpdateBootstrapper: String = "ContainsUpdateBootstrapper"

const val c_szUpdatePropertyName_DoesUpdateRequireReboot: String = "DoesUpdateRequireReboot"

typealias AutoDownloadMode = Int

const val adLetWindowsUpdateDecide: Int = 0

const val adNeverAutoDownload: Int = 1

const val adAlwaysAutoDownload: Int = 2

typealias AutoSelectionMode = Int

const val asLetWindowsUpdateDecide: Int = 0

const val asAutoSelectIfDownloaded: Int = 1

const val asNeverAutoSelect: Int = 2

const val asAlwaysAutoSelect: Int = 3

val AutomaticUpdates: CValue<GUID> get() = guidOf(0xbfe18e9cu, 0x6d87u, 0x4450u, 0xb37ce02f0b373803uL)

typealias AutomaticUpdatesNotificationLevel = Int

const val aunlNotConfigured: Int = 0

const val aunlDisabled: Int = 1

const val aunlNotifyBeforeDownload: Int = 2

const val aunlNotifyBeforeInstallation: Int = 3

const val aunlScheduledInstallation: Int = 4

typealias AutomaticUpdatesPermissionType = Int

const val auptSetNotificationLevel: Int = 1

const val auptDisableAutomaticUpdates: Int = 2

const val auptSetIncludeRecommendedUpdates: Int = 3

const val auptSetFeaturedUpdatesEnabled: Int = 4

const val auptSetNonAdministratorsElevated: Int = 5

typealias AutomaticUpdatesScheduledInstallationDay = Int

const val ausidEveryDay: Int = 0

const val ausidEverySunday: Int = 1

const val ausidEveryMonday: Int = 2

const val ausidEveryTuesday: Int = 3

const val ausidEveryWednesday: Int = 4

const val ausidEveryThursday: Int = 5

const val ausidEveryFriday: Int = 6

const val ausidEverySaturday: Int = 7

typealias AutomaticUpdatesUserType = Int

const val auutCurrentUser: Int = 1

const val auutLocalAdministrator: Int = 2

typealias DeploymentAction = Int

const val daNone: Int = 0

const val daInstallation: Int = 1

const val daUninstallation: Int = 2

const val daDetection: Int = 3

const val daOptionalInstallation: Int = 4

typealias DownloadPhase = Int

const val dphInitializing: Int = 1

const val dphDownloading: Int = 2

const val dphVerifying: Int = 3

typealias DownloadPriority = Int

const val dpLow: Int = 1

const val dpNormal: Int = 2

const val dpHigh: Int = 3

const val dpExtraHigh: Int = 4

typealias DownloadType = Int

const val downloadTypeFull: Int = 0

const val downloadTypeUpdateBootstrapper: Int = 1

private fun abiIAutomaticUpdates_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIAutomaticUpdates_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIAutomaticUpdates_9(self: COpaquePointer?): Int = method(self, 9).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIAutomaticUpdates_10(self: COpaquePointer?): Int = method(self, 10).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIAutomaticUpdates_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomaticUpdates_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomaticUpdates_13(self: COpaquePointer?): Int = method(self, 13).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IAutomaticUpdates(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun DetectNow(): Int = checkHresult(abiIAutomaticUpdates_7(ptr))
    fun Pause(): Int = checkHresult(abiIAutomaticUpdates_8(ptr))
    fun Resume(): Int = checkHresult(abiIAutomaticUpdates_9(ptr))
    fun ShowSettingsDialog(): Int = checkHresult(abiIAutomaticUpdates_10(ptr))
    fun get_Settings(retval: CPointer<*>?): Int = checkHresult(abiIAutomaticUpdates_11(ptr, retval))
    fun get_Settings(retval: CValuesRef<*>?): Int = memScoped { get_Settings(retval?.getPointer(this)) }
    fun get_ServiceEnabled(retval: CPointer<*>?): Int = checkHresult(abiIAutomaticUpdates_12(ptr, retval))
    fun get_ServiceEnabled(retval: CValuesRef<*>?): Int = memScoped { get_ServiceEnabled(retval?.getPointer(this)) }
    fun EnableService(): Int = checkHresult(abiIAutomaticUpdates_13(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x673425bfu, 0xc082u, 0x4c7cu, 0xbdfd569464b8e0ceuL)
    }
}

interface IAutomaticUpdatesImpl : windows.win32.system.com.IDispatchImpl {
    fun DetectNow(): Int
    fun Pause(): Int
    fun Resume(): Int
    fun ShowSettingsDialog(): Int
    fun get_Settings(retval: COpaquePointer?): Int
    fun get_ServiceEnabled(retval: COpaquePointer?): Int
    fun EnableService(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x673425bfu, 0xc082u, 0x4c7cu, 0xbdfd569464b8e0ceuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x673425bfu, 0xc082u, 0x4c7cu, 0xbdfd569464b8e0ceuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAutomaticUpdatesImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IAutomaticUpdatesImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IAutomaticUpdatesImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IAutomaticUpdatesImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IAutomaticUpdatesImpl).DetectNow() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IAutomaticUpdatesImpl).Pause() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IAutomaticUpdatesImpl).Resume() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IAutomaticUpdatesImpl).ShowSettingsDialog() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAutomaticUpdatesImpl).get_Settings(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAutomaticUpdatesImpl).get_ServiceEnabled(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IAutomaticUpdatesImpl).EnableService() } },
            ))
        }
    }
}

private fun abiIAutomaticUpdates2_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IAutomaticUpdates2(ptr: COpaquePointer) : IAutomaticUpdates(ptr) {
    fun get_Results(retval: CPointer<*>?): Int = checkHresult(abiIAutomaticUpdates2_14(ptr, retval))
    fun get_Results(retval: CValuesRef<*>?): Int = memScoped { get_Results(retval?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4a2f5c31u, 0xcfd9u, 0x410eu, 0xb7fb29a653973a0fuL)
    }
}

interface IAutomaticUpdates2Impl : IAutomaticUpdatesImpl {
    fun get_Results(retval: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4a2f5c31u, 0xcfd9u, 0x410eu, 0xb7fb29a653973a0fuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x4a2f5c31u, 0xcfd9u, 0x410eu, 0xb7fb29a653973a0fuL), guidOf(0x673425bfu, 0xc082u, 0x4c7cu, 0xbdfd569464b8e0ceuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAutomaticUpdates2Impl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IAutomaticUpdates2Impl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IAutomaticUpdates2Impl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IAutomaticUpdates2Impl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IAutomaticUpdates2Impl).DetectNow() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IAutomaticUpdates2Impl).Pause() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IAutomaticUpdates2Impl).Resume() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IAutomaticUpdates2Impl).ShowSettingsDialog() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAutomaticUpdates2Impl).get_Settings(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAutomaticUpdates2Impl).get_ServiceEnabled(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IAutomaticUpdates2Impl).EnableService() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAutomaticUpdates2Impl).get_Results(a0) } },
            ))
        }
    }
}

private fun abiIAutomaticUpdatesResults_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomaticUpdatesResults_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IAutomaticUpdatesResults(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_LastSearchSuccessDate(retval: CPointer<*>?): Int = checkHresult(abiIAutomaticUpdatesResults_7(ptr, retval))
    fun get_LastSearchSuccessDate(retval: CValuesRef<*>?): Int = memScoped { get_LastSearchSuccessDate(retval?.getPointer(this)) }
    fun get_LastInstallationSuccessDate(retval: CPointer<*>?): Int = checkHresult(abiIAutomaticUpdatesResults_8(ptr, retval))
    fun get_LastInstallationSuccessDate(retval: CValuesRef<*>?): Int = memScoped { get_LastInstallationSuccessDate(retval?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe7a4d634u, 0x7942u, 0x4dd9u, 0xa11182228ba33901uL)
    }
}

interface IAutomaticUpdatesResultsImpl : windows.win32.system.com.IDispatchImpl {
    fun get_LastSearchSuccessDate(retval: COpaquePointer?): Int
    fun get_LastInstallationSuccessDate(retval: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe7a4d634u, 0x7942u, 0x4dd9u, 0xa11182228ba33901uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xe7a4d634u, 0x7942u, 0x4dd9u, 0xa11182228ba33901uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAutomaticUpdatesResultsImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IAutomaticUpdatesResultsImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IAutomaticUpdatesResultsImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IAutomaticUpdatesResultsImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAutomaticUpdatesResultsImpl).get_LastSearchSuccessDate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAutomaticUpdatesResultsImpl).get_LastInstallationSuccessDate(a0) } },
            ))
        }
    }
}

private fun abiIAutomaticUpdatesSettings_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomaticUpdatesSettings_8(self: COpaquePointer?, a0: Int): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIAutomaticUpdatesSettings_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomaticUpdatesSettings_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomaticUpdatesSettings_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomaticUpdatesSettings_12(self: COpaquePointer?, a0: Int): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIAutomaticUpdatesSettings_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomaticUpdatesSettings_14(self: COpaquePointer?, a0: Int): Int = method(self, 14).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIAutomaticUpdatesSettings_15(self: COpaquePointer?): Int = method(self, 15).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIAutomaticUpdatesSettings_16(self: COpaquePointer?): Int = method(self, 16).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IAutomaticUpdatesSettings(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_NotificationLevel(retval: CPointer<*>?): Int = checkHresult(abiIAutomaticUpdatesSettings_7(ptr, retval))
    fun get_NotificationLevel(retval: CValuesRef<*>?): Int = memScoped { get_NotificationLevel(retval?.getPointer(this)) }
    fun put_NotificationLevel(value0: Int): Int = checkHresult(abiIAutomaticUpdatesSettings_8(ptr, value0))
    fun get_ReadOnly(retval: CPointer<*>?): Int = checkHresult(abiIAutomaticUpdatesSettings_9(ptr, retval))
    fun get_ReadOnly(retval: CValuesRef<*>?): Int = memScoped { get_ReadOnly(retval?.getPointer(this)) }
    fun get_Required(retval: CPointer<*>?): Int = checkHresult(abiIAutomaticUpdatesSettings_10(ptr, retval))
    fun get_Required(retval: CValuesRef<*>?): Int = memScoped { get_Required(retval?.getPointer(this)) }
    fun get_ScheduledInstallationDay(retval: CPointer<*>?): Int = checkHresult(abiIAutomaticUpdatesSettings_11(ptr, retval))
    fun get_ScheduledInstallationDay(retval: CValuesRef<*>?): Int = memScoped { get_ScheduledInstallationDay(retval?.getPointer(this)) }
    fun put_ScheduledInstallationDay(value0: Int): Int = checkHresult(abiIAutomaticUpdatesSettings_12(ptr, value0))
    fun get_ScheduledInstallationTime(retval: CPointer<*>?): Int = checkHresult(abiIAutomaticUpdatesSettings_13(ptr, retval))
    fun get_ScheduledInstallationTime(retval: CValuesRef<*>?): Int = memScoped { get_ScheduledInstallationTime(retval?.getPointer(this)) }
    fun put_ScheduledInstallationTime(value0: Int): Int = checkHresult(abiIAutomaticUpdatesSettings_14(ptr, value0))
    fun Refresh(): Int = checkHresult(abiIAutomaticUpdatesSettings_15(ptr))
    fun Save(): Int = checkHresult(abiIAutomaticUpdatesSettings_16(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2ee48f22u, 0xaf3cu, 0x405fu, 0x8970f71be12ee9a2uL)
    }
}

interface IAutomaticUpdatesSettingsImpl : windows.win32.system.com.IDispatchImpl {
    fun get_NotificationLevel(retval: COpaquePointer?): Int
    fun put_NotificationLevel(value0: Int): Int
    fun get_ReadOnly(retval: COpaquePointer?): Int
    fun get_Required(retval: COpaquePointer?): Int
    fun get_ScheduledInstallationDay(retval: COpaquePointer?): Int
    fun put_ScheduledInstallationDay(value0: Int): Int
    fun get_ScheduledInstallationTime(retval: COpaquePointer?): Int
    fun put_ScheduledInstallationTime(value0: Int): Int
    fun Refresh(): Int
    fun Save(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2ee48f22u, 0xaf3cu, 0x405fu, 0x8970f71be12ee9a2uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2ee48f22u, 0xaf3cu, 0x405fu, 0x8970f71be12ee9a2uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAutomaticUpdatesSettingsImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IAutomaticUpdatesSettingsImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IAutomaticUpdatesSettingsImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IAutomaticUpdatesSettingsImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAutomaticUpdatesSettingsImpl).get_NotificationLevel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IAutomaticUpdatesSettingsImpl).put_NotificationLevel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAutomaticUpdatesSettingsImpl).get_ReadOnly(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAutomaticUpdatesSettingsImpl).get_Required(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAutomaticUpdatesSettingsImpl).get_ScheduledInstallationDay(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IAutomaticUpdatesSettingsImpl).put_ScheduledInstallationDay(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAutomaticUpdatesSettingsImpl).get_ScheduledInstallationTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IAutomaticUpdatesSettingsImpl).put_ScheduledInstallationTime(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IAutomaticUpdatesSettingsImpl).Refresh() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IAutomaticUpdatesSettingsImpl).Save() } },
            ))
        }
    }
}

private fun abiIAutomaticUpdatesSettings2_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomaticUpdatesSettings2_18(self: COpaquePointer?, a0: Short): Int = method(self, 18).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIAutomaticUpdatesSettings2_19(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

open class IAutomaticUpdatesSettings2(ptr: COpaquePointer) : IAutomaticUpdatesSettings(ptr) {
    fun get_IncludeRecommendedUpdates(retval: CPointer<*>?): Int = checkHresult(abiIAutomaticUpdatesSettings2_17(ptr, retval))
    fun get_IncludeRecommendedUpdates(retval: CValuesRef<*>?): Int = memScoped { get_IncludeRecommendedUpdates(retval?.getPointer(this)) }
    fun put_IncludeRecommendedUpdates(value0: Short): Int = checkHresult(abiIAutomaticUpdatesSettings2_18(ptr, value0))
    fun CheckPermission(userType: Int, permissionType: Int, userHasPermission: CPointer<*>?): Int = checkHresult(abiIAutomaticUpdatesSettings2_19(ptr, userType, permissionType, userHasPermission))
    fun CheckPermission(userType: Int, permissionType: Int, userHasPermission: CValuesRef<*>?): Int = memScoped { CheckPermission(userType, permissionType, userHasPermission?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6abc136au, 0xc3cau, 0x4384u, 0x8171cb2b1e59b8dcuL)
    }
}

interface IAutomaticUpdatesSettings2Impl : IAutomaticUpdatesSettingsImpl {
    fun get_IncludeRecommendedUpdates(retval: COpaquePointer?): Int
    fun put_IncludeRecommendedUpdates(value0: Short): Int
    fun CheckPermission(userType: Int, permissionType: Int, userHasPermission: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6abc136au, 0xc3cau, 0x4384u, 0x8171cb2b1e59b8dcuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x6abc136au, 0xc3cau, 0x4384u, 0x8171cb2b1e59b8dcuL), guidOf(0x2ee48f22u, 0xaf3cu, 0x405fu, 0x8970f71be12ee9a2uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAutomaticUpdatesSettings2Impl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IAutomaticUpdatesSettings2Impl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IAutomaticUpdatesSettings2Impl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IAutomaticUpdatesSettings2Impl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAutomaticUpdatesSettings2Impl).get_NotificationLevel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IAutomaticUpdatesSettings2Impl).put_NotificationLevel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAutomaticUpdatesSettings2Impl).get_ReadOnly(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAutomaticUpdatesSettings2Impl).get_Required(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAutomaticUpdatesSettings2Impl).get_ScheduledInstallationDay(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IAutomaticUpdatesSettings2Impl).put_ScheduledInstallationDay(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAutomaticUpdatesSettings2Impl).get_ScheduledInstallationTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IAutomaticUpdatesSettings2Impl).put_ScheduledInstallationTime(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IAutomaticUpdatesSettings2Impl).Refresh() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IAutomaticUpdatesSettings2Impl).Save() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAutomaticUpdatesSettings2Impl).get_IncludeRecommendedUpdates(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IAutomaticUpdatesSettings2Impl).put_IncludeRecommendedUpdates(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IAutomaticUpdatesSettings2Impl).CheckPermission(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIAutomaticUpdatesSettings3_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomaticUpdatesSettings3_21(self: COpaquePointer?, a0: Short): Int = method(self, 21).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIAutomaticUpdatesSettings3_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAutomaticUpdatesSettings3_23(self: COpaquePointer?, a0: Short): Int = method(self, 23).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class IAutomaticUpdatesSettings3(ptr: COpaquePointer) : IAutomaticUpdatesSettings2(ptr) {
    fun get_NonAdministratorsElevated(retval: CPointer<*>?): Int = checkHresult(abiIAutomaticUpdatesSettings3_20(ptr, retval))
    fun get_NonAdministratorsElevated(retval: CValuesRef<*>?): Int = memScoped { get_NonAdministratorsElevated(retval?.getPointer(this)) }
    fun put_NonAdministratorsElevated(value0: Short): Int = checkHresult(abiIAutomaticUpdatesSettings3_21(ptr, value0))
    fun get_FeaturedUpdatesEnabled(retval: CPointer<*>?): Int = checkHresult(abiIAutomaticUpdatesSettings3_22(ptr, retval))
    fun get_FeaturedUpdatesEnabled(retval: CValuesRef<*>?): Int = memScoped { get_FeaturedUpdatesEnabled(retval?.getPointer(this)) }
    fun put_FeaturedUpdatesEnabled(value0: Short): Int = checkHresult(abiIAutomaticUpdatesSettings3_23(ptr, value0))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb587f5c3u, 0xf57eu, 0x485fu, 0xbbf50d181c5cd0dcuL)
    }
}

interface IAutomaticUpdatesSettings3Impl : IAutomaticUpdatesSettings2Impl {
    fun get_NonAdministratorsElevated(retval: COpaquePointer?): Int
    fun put_NonAdministratorsElevated(value0: Short): Int
    fun get_FeaturedUpdatesEnabled(retval: COpaquePointer?): Int
    fun put_FeaturedUpdatesEnabled(value0: Short): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb587f5c3u, 0xf57eu, 0x485fu, 0xbbf50d181c5cd0dcuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb587f5c3u, 0xf57eu, 0x485fu, 0xbbf50d181c5cd0dcuL), guidOf(0x6abc136au, 0xc3cau, 0x4384u, 0x8171cb2b1e59b8dcuL), guidOf(0x2ee48f22u, 0xaf3cu, 0x405fu, 0x8970f71be12ee9a2uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAutomaticUpdatesSettings3Impl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IAutomaticUpdatesSettings3Impl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IAutomaticUpdatesSettings3Impl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IAutomaticUpdatesSettings3Impl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAutomaticUpdatesSettings3Impl).get_NotificationLevel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IAutomaticUpdatesSettings3Impl).put_NotificationLevel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAutomaticUpdatesSettings3Impl).get_ReadOnly(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAutomaticUpdatesSettings3Impl).get_Required(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAutomaticUpdatesSettings3Impl).get_ScheduledInstallationDay(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IAutomaticUpdatesSettings3Impl).put_ScheduledInstallationDay(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAutomaticUpdatesSettings3Impl).get_ScheduledInstallationTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IAutomaticUpdatesSettings3Impl).put_ScheduledInstallationTime(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IAutomaticUpdatesSettings3Impl).Refresh() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IAutomaticUpdatesSettings3Impl).Save() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAutomaticUpdatesSettings3Impl).get_IncludeRecommendedUpdates(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IAutomaticUpdatesSettings3Impl).put_IncludeRecommendedUpdates(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IAutomaticUpdatesSettings3Impl).CheckPermission(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAutomaticUpdatesSettings3Impl).get_NonAdministratorsElevated(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IAutomaticUpdatesSettings3Impl).put_NonAdministratorsElevated(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAutomaticUpdatesSettings3Impl).get_FeaturedUpdatesEnabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IAutomaticUpdatesSettings3Impl).put_FeaturedUpdatesEnabled(a0) } },
            ))
        }
    }
}

private fun abiICategory_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICategory_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICategory_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICategory_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICategory_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICategory_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICategory_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICategory_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICategory_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ICategory(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Name(retval: CPointer<*>?): Int = checkHresult(abiICategory_7(ptr, retval))
    fun get_Name(retval: CValuesRef<*>?): Int = memScoped { get_Name(retval?.getPointer(this)) }
    fun get_CategoryID(retval: CPointer<*>?): Int = checkHresult(abiICategory_8(ptr, retval))
    fun get_CategoryID(retval: CValuesRef<*>?): Int = memScoped { get_CategoryID(retval?.getPointer(this)) }
    fun get_Children(retval: CPointer<*>?): Int = checkHresult(abiICategory_9(ptr, retval))
    fun get_Children(retval: CValuesRef<*>?): Int = memScoped { get_Children(retval?.getPointer(this)) }
    fun get_Description(retval: CPointer<*>?): Int = checkHresult(abiICategory_10(ptr, retval))
    fun get_Description(retval: CValuesRef<*>?): Int = memScoped { get_Description(retval?.getPointer(this)) }
    fun get_Image(retval: CPointer<*>?): Int = checkHresult(abiICategory_11(ptr, retval))
    fun get_Image(retval: CValuesRef<*>?): Int = memScoped { get_Image(retval?.getPointer(this)) }
    fun get_Order(retval: CPointer<*>?): Int = checkHresult(abiICategory_12(ptr, retval))
    fun get_Order(retval: CValuesRef<*>?): Int = memScoped { get_Order(retval?.getPointer(this)) }
    fun get_Parent(retval: CPointer<*>?): Int = checkHresult(abiICategory_13(ptr, retval))
    fun get_Parent(retval: CValuesRef<*>?): Int = memScoped { get_Parent(retval?.getPointer(this)) }
    fun get_Type(retval: CPointer<*>?): Int = checkHresult(abiICategory_14(ptr, retval))
    fun get_Type(retval: CValuesRef<*>?): Int = memScoped { get_Type(retval?.getPointer(this)) }
    fun get_Updates(retval: CPointer<*>?): Int = checkHresult(abiICategory_15(ptr, retval))
    fun get_Updates(retval: CValuesRef<*>?): Int = memScoped { get_Updates(retval?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x81ddc1b8u, 0x9d35u, 0x47a6u, 0xb4715b80f519223buL)
    }
}

interface ICategoryImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Name(retval: COpaquePointer?): Int
    fun get_CategoryID(retval: COpaquePointer?): Int
    fun get_Children(retval: COpaquePointer?): Int
    fun get_Description(retval: COpaquePointer?): Int
    fun get_Image(retval: COpaquePointer?): Int
    fun get_Order(retval: COpaquePointer?): Int
    fun get_Parent(retval: COpaquePointer?): Int
    fun get_Type(retval: COpaquePointer?): Int
    fun get_Updates(retval: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x81ddc1b8u, 0x9d35u, 0x47a6u, 0xb4715b80f519223buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x81ddc1b8u, 0x9d35u, 0x47a6u, 0xb4715b80f519223buL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICategoryImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ICategoryImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ICategoryImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ICategoryImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICategoryImpl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICategoryImpl).get_CategoryID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICategoryImpl).get_Children(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICategoryImpl).get_Description(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICategoryImpl).get_Image(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICategoryImpl).get_Order(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICategoryImpl).get_Parent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICategoryImpl).get_Type(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICategoryImpl).get_Updates(a0) } },
            ))
        }
    }
}

private fun abiICategoryCollection_7(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiICategoryCollection_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICategoryCollection_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ICategoryCollection(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Item(index: Int, retval: CPointer<*>?): Int = checkHresult(abiICategoryCollection_7(ptr, index, retval))
    fun get_Item(index: Int, retval: CValuesRef<*>?): Int = memScoped { get_Item(index, retval?.getPointer(this)) }
    fun get__NewEnum(retval: CPointer<*>?): Int = checkHresult(abiICategoryCollection_8(ptr, retval))
    fun get__NewEnum(retval: CValuesRef<*>?): Int = memScoped { get__NewEnum(retval?.getPointer(this)) }
    fun get_Count(retval: CPointer<*>?): Int = checkHresult(abiICategoryCollection_9(ptr, retval))
    fun get_Count(retval: CValuesRef<*>?): Int = memScoped { get_Count(retval?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3a56bfb8u, 0x576cu, 0x43f7u, 0x9335fe4838fd7e37uL)
    }
}

interface ICategoryCollectionImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Item(index: Int, retval: COpaquePointer?): Int
    fun get__NewEnum(retval: COpaquePointer?): Int
    fun get_Count(retval: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3a56bfb8u, 0x576cu, 0x43f7u, 0x9335fe4838fd7e37uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3a56bfb8u, 0x576cu, 0x43f7u, 0x9335fe4838fd7e37uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICategoryCollectionImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ICategoryCollectionImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ICategoryCollectionImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ICategoryCollectionImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ICategoryCollectionImpl).get_Item(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICategoryCollectionImpl).get__NewEnum(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICategoryCollectionImpl).get_Count(a0) } },
            ))
        }
    }
}

private fun abiIDownloadCompletedCallback_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IDownloadCompletedCallback(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Invoke(downloadJob: CPointer<*>?, callbackArgs: CPointer<*>?): Int = checkHresult(abiIDownloadCompletedCallback_3(ptr, downloadJob, callbackArgs))
    fun Invoke(downloadJob: CValuesRef<*>?, callbackArgs: CValuesRef<*>?): Int = memScoped { Invoke(downloadJob?.getPointer(this), callbackArgs?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x77254866u, 0x9f5bu, 0x4c8eu, 0xb9e2c77a8530d64buL)
    }
}

interface IDownloadCompletedCallbackImpl {
    fun Invoke(downloadJob: COpaquePointer?, callbackArgs: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x77254866u, 0x9f5bu, 0x4c8eu, 0xb9e2c77a8530d64buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x77254866u, 0x9f5bu, 0x4c8eu, 0xb9e2c77a8530d64buL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDownloadCompletedCallbackImpl).Invoke(a0, a1) } },
            ))
        }
    }
}

open class IDownloadCompletedCallbackArgs(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfa565b23u, 0x498cu, 0x47a0u, 0x979de7d5b1813360uL)
    }
}

interface IDownloadCompletedCallbackArgsImpl : windows.win32.system.com.IDispatchImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfa565b23u, 0x498cu, 0x47a0u, 0x979de7d5b1813360uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xfa565b23u, 0x498cu, 0x47a0u, 0x979de7d5b1813360uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDownloadCompletedCallbackArgsImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDownloadCompletedCallbackArgsImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IDownloadCompletedCallbackArgsImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IDownloadCompletedCallbackArgsImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
            ))
        }
    }
}

private fun abiIDownloadJob_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDownloadJob_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDownloadJob_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDownloadJob_10(self: COpaquePointer?): Int = method(self, 10).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDownloadJob_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDownloadJob_12(self: COpaquePointer?): Int = method(self, 12).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IDownloadJob(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_AsyncState(retval: CPointer<*>?): Int = checkHresult(abiIDownloadJob_7(ptr, retval))
    fun get_AsyncState(retval: CValuesRef<*>?): Int = memScoped { get_AsyncState(retval?.getPointer(this)) }
    fun get_IsCompleted(retval: CPointer<*>?): Int = checkHresult(abiIDownloadJob_8(ptr, retval))
    fun get_IsCompleted(retval: CValuesRef<*>?): Int = memScoped { get_IsCompleted(retval?.getPointer(this)) }
    fun get_Updates(retval: CPointer<*>?): Int = checkHresult(abiIDownloadJob_9(ptr, retval))
    fun get_Updates(retval: CValuesRef<*>?): Int = memScoped { get_Updates(retval?.getPointer(this)) }
    fun CleanUp(): Int = checkHresult(abiIDownloadJob_10(ptr))
    fun GetProgress(retval: CPointer<*>?): Int = checkHresult(abiIDownloadJob_11(ptr, retval))
    fun GetProgress(retval: CValuesRef<*>?): Int = memScoped { GetProgress(retval?.getPointer(this)) }
    fun RequestAbort(): Int = checkHresult(abiIDownloadJob_12(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc574de85u, 0x7358u, 0x43f6u, 0xaae88697e62d8ba7uL)
    }
}

interface IDownloadJobImpl : windows.win32.system.com.IDispatchImpl {
    fun get_AsyncState(retval: COpaquePointer?): Int
    fun get_IsCompleted(retval: COpaquePointer?): Int
    fun get_Updates(retval: COpaquePointer?): Int
    fun CleanUp(): Int
    fun GetProgress(retval: COpaquePointer?): Int
    fun RequestAbort(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc574de85u, 0x7358u, 0x43f6u, 0xaae88697e62d8ba7uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc574de85u, 0x7358u, 0x43f6u, 0xaae88697e62d8ba7uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDownloadJobImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDownloadJobImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IDownloadJobImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IDownloadJobImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDownloadJobImpl).get_AsyncState(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDownloadJobImpl).get_IsCompleted(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDownloadJobImpl).get_Updates(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDownloadJobImpl).CleanUp() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDownloadJobImpl).GetProgress(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDownloadJobImpl).RequestAbort() } },
            ))
        }
    }
}

private fun abiIDownloadProgress_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDownloadProgress_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDownloadProgress_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDownloadProgress_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDownloadProgress_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDownloadProgress_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDownloadProgress_13(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIDownloadProgress_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDownloadProgress_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IDownloadProgress(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_CurrentUpdateBytesDownloaded(retval: CPointer<*>?): Int = checkHresult(abiIDownloadProgress_7(ptr, retval))
    fun get_CurrentUpdateBytesDownloaded(retval: CValuesRef<*>?): Int = memScoped { get_CurrentUpdateBytesDownloaded(retval?.getPointer(this)) }
    fun get_CurrentUpdateBytesToDownload(retval: CPointer<*>?): Int = checkHresult(abiIDownloadProgress_8(ptr, retval))
    fun get_CurrentUpdateBytesToDownload(retval: CValuesRef<*>?): Int = memScoped { get_CurrentUpdateBytesToDownload(retval?.getPointer(this)) }
    fun get_CurrentUpdateIndex(retval: CPointer<*>?): Int = checkHresult(abiIDownloadProgress_9(ptr, retval))
    fun get_CurrentUpdateIndex(retval: CValuesRef<*>?): Int = memScoped { get_CurrentUpdateIndex(retval?.getPointer(this)) }
    fun get_PercentComplete(retval: CPointer<*>?): Int = checkHresult(abiIDownloadProgress_10(ptr, retval))
    fun get_PercentComplete(retval: CValuesRef<*>?): Int = memScoped { get_PercentComplete(retval?.getPointer(this)) }
    fun get_TotalBytesDownloaded(retval: CPointer<*>?): Int = checkHresult(abiIDownloadProgress_11(ptr, retval))
    fun get_TotalBytesDownloaded(retval: CValuesRef<*>?): Int = memScoped { get_TotalBytesDownloaded(retval?.getPointer(this)) }
    fun get_TotalBytesToDownload(retval: CPointer<*>?): Int = checkHresult(abiIDownloadProgress_12(ptr, retval))
    fun get_TotalBytesToDownload(retval: CValuesRef<*>?): Int = memScoped { get_TotalBytesToDownload(retval?.getPointer(this)) }
    fun GetUpdateResult(updateIndex: Int, retval: CPointer<*>?): Int = checkHresult(abiIDownloadProgress_13(ptr, updateIndex, retval))
    fun GetUpdateResult(updateIndex: Int, retval: CValuesRef<*>?): Int = memScoped { GetUpdateResult(updateIndex, retval?.getPointer(this)) }
    fun get_CurrentUpdateDownloadPhase(retval: CPointer<*>?): Int = checkHresult(abiIDownloadProgress_14(ptr, retval))
    fun get_CurrentUpdateDownloadPhase(retval: CValuesRef<*>?): Int = memScoped { get_CurrentUpdateDownloadPhase(retval?.getPointer(this)) }
    fun get_CurrentUpdatePercentComplete(retval: CPointer<*>?): Int = checkHresult(abiIDownloadProgress_15(ptr, retval))
    fun get_CurrentUpdatePercentComplete(retval: CValuesRef<*>?): Int = memScoped { get_CurrentUpdatePercentComplete(retval?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd31a5bacu, 0xf719u, 0x4178u, 0x9dbb5e2cb47fd18auL)
    }
}

interface IDownloadProgressImpl : windows.win32.system.com.IDispatchImpl {
    fun get_CurrentUpdateBytesDownloaded(retval: COpaquePointer?): Int
    fun get_CurrentUpdateBytesToDownload(retval: COpaquePointer?): Int
    fun get_CurrentUpdateIndex(retval: COpaquePointer?): Int
    fun get_PercentComplete(retval: COpaquePointer?): Int
    fun get_TotalBytesDownloaded(retval: COpaquePointer?): Int
    fun get_TotalBytesToDownload(retval: COpaquePointer?): Int
    fun GetUpdateResult(updateIndex: Int, retval: COpaquePointer?): Int
    fun get_CurrentUpdateDownloadPhase(retval: COpaquePointer?): Int
    fun get_CurrentUpdatePercentComplete(retval: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd31a5bacu, 0xf719u, 0x4178u, 0x9dbb5e2cb47fd18auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd31a5bacu, 0xf719u, 0x4178u, 0x9dbb5e2cb47fd18auL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDownloadProgressImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDownloadProgressImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IDownloadProgressImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IDownloadProgressImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDownloadProgressImpl).get_CurrentUpdateBytesDownloaded(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDownloadProgressImpl).get_CurrentUpdateBytesToDownload(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDownloadProgressImpl).get_CurrentUpdateIndex(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDownloadProgressImpl).get_PercentComplete(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDownloadProgressImpl).get_TotalBytesDownloaded(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDownloadProgressImpl).get_TotalBytesToDownload(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IDownloadProgressImpl).GetUpdateResult(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDownloadProgressImpl).get_CurrentUpdateDownloadPhase(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDownloadProgressImpl).get_CurrentUpdatePercentComplete(a0) } },
            ))
        }
    }
}

private fun abiIDownloadProgressChangedCallback_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IDownloadProgressChangedCallback(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Invoke(downloadJob: CPointer<*>?, callbackArgs: CPointer<*>?): Int = checkHresult(abiIDownloadProgressChangedCallback_3(ptr, downloadJob, callbackArgs))
    fun Invoke(downloadJob: CValuesRef<*>?, callbackArgs: CValuesRef<*>?): Int = memScoped { Invoke(downloadJob?.getPointer(this), callbackArgs?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8c3f1cddu, 0x6173u, 0x4591u, 0xaebda56a53ca77c1uL)
    }
}

interface IDownloadProgressChangedCallbackImpl {
    fun Invoke(downloadJob: COpaquePointer?, callbackArgs: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8c3f1cddu, 0x6173u, 0x4591u, 0xaebda56a53ca77c1uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x8c3f1cddu, 0x6173u, 0x4591u, 0xaebda56a53ca77c1uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDownloadProgressChangedCallbackImpl).Invoke(a0, a1) } },
            ))
        }
    }
}

private fun abiIDownloadProgressChangedCallbackArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IDownloadProgressChangedCallbackArgs(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Progress(retval: CPointer<*>?): Int = checkHresult(abiIDownloadProgressChangedCallbackArgs_7(ptr, retval))
    fun get_Progress(retval: CValuesRef<*>?): Int = memScoped { get_Progress(retval?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x324ff2c6u, 0x4981u, 0x4b04u, 0x941257481745ab24uL)
    }
}

interface IDownloadProgressChangedCallbackArgsImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Progress(retval: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x324ff2c6u, 0x4981u, 0x4b04u, 0x941257481745ab24uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x324ff2c6u, 0x4981u, 0x4b04u, 0x941257481745ab24uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDownloadProgressChangedCallbackArgsImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDownloadProgressChangedCallbackArgsImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IDownloadProgressChangedCallbackArgsImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IDownloadProgressChangedCallbackArgsImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDownloadProgressChangedCallbackArgsImpl).get_Progress(a0) } },
            ))
        }
    }
}

private fun abiIDownloadResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDownloadResult_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDownloadResult_9(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

open class IDownloadResult(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_HResult(retval: CPointer<*>?): Int = checkHresult(abiIDownloadResult_7(ptr, retval))
    fun get_HResult(retval: CValuesRef<*>?): Int = memScoped { get_HResult(retval?.getPointer(this)) }
    fun get_ResultCode(retval: CPointer<*>?): Int = checkHresult(abiIDownloadResult_8(ptr, retval))
    fun get_ResultCode(retval: CValuesRef<*>?): Int = memScoped { get_ResultCode(retval?.getPointer(this)) }
    fun GetUpdateResult(updateIndex: Int, retval: CPointer<*>?): Int = checkHresult(abiIDownloadResult_9(ptr, updateIndex, retval))
    fun GetUpdateResult(updateIndex: Int, retval: CValuesRef<*>?): Int = memScoped { GetUpdateResult(updateIndex, retval?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdaa4fdd0u, 0x4727u, 0x4dbeu, 0xa1e7745dca317144uL)
    }
}

interface IDownloadResultImpl : windows.win32.system.com.IDispatchImpl {
    fun get_HResult(retval: COpaquePointer?): Int
    fun get_ResultCode(retval: COpaquePointer?): Int
    fun GetUpdateResult(updateIndex: Int, retval: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdaa4fdd0u, 0x4727u, 0x4dbeu, 0xa1e7745dca317144uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xdaa4fdd0u, 0x4727u, 0x4dbeu, 0xa1e7745dca317144uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDownloadResultImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDownloadResultImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IDownloadResultImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IDownloadResultImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDownloadResultImpl).get_HResult(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDownloadResultImpl).get_ResultCode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IDownloadResultImpl).GetUpdateResult(a0, a1) } },
            ))
        }
    }
}

private fun abiIImageInformation_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIImageInformation_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIImageInformation_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIImageInformation_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IImageInformation(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_AltText(retval: CPointer<*>?): Int = checkHresult(abiIImageInformation_7(ptr, retval))
    fun get_AltText(retval: CValuesRef<*>?): Int = memScoped { get_AltText(retval?.getPointer(this)) }
    fun get_Height(retval: CPointer<*>?): Int = checkHresult(abiIImageInformation_8(ptr, retval))
    fun get_Height(retval: CValuesRef<*>?): Int = memScoped { get_Height(retval?.getPointer(this)) }
    fun get_Source(retval: CPointer<*>?): Int = checkHresult(abiIImageInformation_9(ptr, retval))
    fun get_Source(retval: CValuesRef<*>?): Int = memScoped { get_Source(retval?.getPointer(this)) }
    fun get_Width(retval: CPointer<*>?): Int = checkHresult(abiIImageInformation_10(ptr, retval))
    fun get_Width(retval: CValuesRef<*>?): Int = memScoped { get_Width(retval?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7c907864u, 0x346cu, 0x4aebu, 0x8f3f57da289f969fuL)
    }
}

interface IImageInformationImpl : windows.win32.system.com.IDispatchImpl {
    fun get_AltText(retval: COpaquePointer?): Int
    fun get_Height(retval: COpaquePointer?): Int
    fun get_Source(retval: COpaquePointer?): Int
    fun get_Width(retval: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7c907864u, 0x346cu, 0x4aebu, 0x8f3f57da289f969fuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x7c907864u, 0x346cu, 0x4aebu, 0x8f3f57da289f969fuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IImageInformationImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IImageInformationImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IImageInformationImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IImageInformationImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IImageInformationImpl).get_AltText(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IImageInformationImpl).get_Height(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IImageInformationImpl).get_Source(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IImageInformationImpl).get_Width(a0) } },
            ))
        }
    }
}

private fun abiIInstallationAgent_7(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

open class IInstallationAgent(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun RecordInstallationResult(installationResultCookie: CPointer<*>?, hresult: Int, extendedReportingData: CPointer<*>?): Int = checkHresult(abiIInstallationAgent_7(ptr, installationResultCookie, hresult, extendedReportingData))
    fun RecordInstallationResult(installationResultCookie: CValuesRef<*>?, hresult: Int, extendedReportingData: CValuesRef<*>?): Int = memScoped { RecordInstallationResult(installationResultCookie?.getPointer(this), hresult, extendedReportingData?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x925cbc18u, 0xa2eau, 0x4648u, 0xbf1cec8badcfe20auL)
    }
}

interface IInstallationAgentImpl : windows.win32.system.com.IDispatchImpl {
    fun RecordInstallationResult(installationResultCookie: COpaquePointer?, hresult: Int, extendedReportingData: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x925cbc18u, 0xa2eau, 0x4648u, 0xbf1cec8badcfe20auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x925cbc18u, 0xa2eau, 0x4648u, 0xbf1cec8badcfe20auL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInstallationAgentImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IInstallationAgentImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IInstallationAgentImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IInstallationAgentImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IInstallationAgentImpl).RecordInstallationResult(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIInstallationBehavior_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInstallationBehavior_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInstallationBehavior_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInstallationBehavior_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IInstallationBehavior(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_CanRequestUserInput(retval: CPointer<*>?): Int = checkHresult(abiIInstallationBehavior_7(ptr, retval))
    fun get_CanRequestUserInput(retval: CValuesRef<*>?): Int = memScoped { get_CanRequestUserInput(retval?.getPointer(this)) }
    fun get_Impact(retval: CPointer<*>?): Int = checkHresult(abiIInstallationBehavior_8(ptr, retval))
    fun get_Impact(retval: CValuesRef<*>?): Int = memScoped { get_Impact(retval?.getPointer(this)) }
    fun get_RebootBehavior(retval: CPointer<*>?): Int = checkHresult(abiIInstallationBehavior_9(ptr, retval))
    fun get_RebootBehavior(retval: CValuesRef<*>?): Int = memScoped { get_RebootBehavior(retval?.getPointer(this)) }
    fun get_RequiresNetworkConnectivity(retval: CPointer<*>?): Int = checkHresult(abiIInstallationBehavior_10(ptr, retval))
    fun get_RequiresNetworkConnectivity(retval: CValuesRef<*>?): Int = memScoped { get_RequiresNetworkConnectivity(retval?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd9a59339u, 0xe245u, 0x4dbdu, 0x96864d5763e39624uL)
    }
}

interface IInstallationBehaviorImpl : windows.win32.system.com.IDispatchImpl {
    fun get_CanRequestUserInput(retval: COpaquePointer?): Int
    fun get_Impact(retval: COpaquePointer?): Int
    fun get_RebootBehavior(retval: COpaquePointer?): Int
    fun get_RequiresNetworkConnectivity(retval: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd9a59339u, 0xe245u, 0x4dbdu, 0x96864d5763e39624uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd9a59339u, 0xe245u, 0x4dbdu, 0x96864d5763e39624uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInstallationBehaviorImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IInstallationBehaviorImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IInstallationBehaviorImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IInstallationBehaviorImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInstallationBehaviorImpl).get_CanRequestUserInput(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInstallationBehaviorImpl).get_Impact(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInstallationBehaviorImpl).get_RebootBehavior(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInstallationBehaviorImpl).get_RequiresNetworkConnectivity(a0) } },
            ))
        }
    }
}

private fun abiIInstallationCompletedCallback_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IInstallationCompletedCallback(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Invoke(installationJob: CPointer<*>?, callbackArgs: CPointer<*>?): Int = checkHresult(abiIInstallationCompletedCallback_3(ptr, installationJob, callbackArgs))
    fun Invoke(installationJob: CValuesRef<*>?, callbackArgs: CValuesRef<*>?): Int = memScoped { Invoke(installationJob?.getPointer(this), callbackArgs?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x45f4f6f3u, 0xd602u, 0x4f98u, 0x9a8a3efa152ad2d3uL)
    }
}

interface IInstallationCompletedCallbackImpl {
    fun Invoke(installationJob: COpaquePointer?, callbackArgs: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x45f4f6f3u, 0xd602u, 0x4f98u, 0x9a8a3efa152ad2d3uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x45f4f6f3u, 0xd602u, 0x4f98u, 0x9a8a3efa152ad2d3uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IInstallationCompletedCallbackImpl).Invoke(a0, a1) } },
            ))
        }
    }
}

open class IInstallationCompletedCallbackArgs(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x250e2106u, 0x8efbu, 0x4705u, 0x9653ef13c581b6a1uL)
    }
}

interface IInstallationCompletedCallbackArgsImpl : windows.win32.system.com.IDispatchImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x250e2106u, 0x8efbu, 0x4705u, 0x9653ef13c581b6a1uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x250e2106u, 0x8efbu, 0x4705u, 0x9653ef13c581b6a1uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInstallationCompletedCallbackArgsImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IInstallationCompletedCallbackArgsImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IInstallationCompletedCallbackArgsImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IInstallationCompletedCallbackArgsImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
            ))
        }
    }
}

private fun abiIInstallationJob_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInstallationJob_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInstallationJob_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInstallationJob_10(self: COpaquePointer?): Int = method(self, 10).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIInstallationJob_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInstallationJob_12(self: COpaquePointer?): Int = method(self, 12).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IInstallationJob(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_AsyncState(retval: CPointer<*>?): Int = checkHresult(abiIInstallationJob_7(ptr, retval))
    fun get_AsyncState(retval: CValuesRef<*>?): Int = memScoped { get_AsyncState(retval?.getPointer(this)) }
    fun get_IsCompleted(retval: CPointer<*>?): Int = checkHresult(abiIInstallationJob_8(ptr, retval))
    fun get_IsCompleted(retval: CValuesRef<*>?): Int = memScoped { get_IsCompleted(retval?.getPointer(this)) }
    fun get_Updates(retval: CPointer<*>?): Int = checkHresult(abiIInstallationJob_9(ptr, retval))
    fun get_Updates(retval: CValuesRef<*>?): Int = memScoped { get_Updates(retval?.getPointer(this)) }
    fun CleanUp(): Int = checkHresult(abiIInstallationJob_10(ptr))
    fun GetProgress(retval: CPointer<*>?): Int = checkHresult(abiIInstallationJob_11(ptr, retval))
    fun GetProgress(retval: CValuesRef<*>?): Int = memScoped { GetProgress(retval?.getPointer(this)) }
    fun RequestAbort(): Int = checkHresult(abiIInstallationJob_12(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5c209f0bu, 0xbad5u, 0x432au, 0x95564699bed2638auL)
    }
}

interface IInstallationJobImpl : windows.win32.system.com.IDispatchImpl {
    fun get_AsyncState(retval: COpaquePointer?): Int
    fun get_IsCompleted(retval: COpaquePointer?): Int
    fun get_Updates(retval: COpaquePointer?): Int
    fun CleanUp(): Int
    fun GetProgress(retval: COpaquePointer?): Int
    fun RequestAbort(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5c209f0bu, 0xbad5u, 0x432au, 0x95564699bed2638auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x5c209f0bu, 0xbad5u, 0x432au, 0x95564699bed2638auL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInstallationJobImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IInstallationJobImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IInstallationJobImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IInstallationJobImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInstallationJobImpl).get_AsyncState(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInstallationJobImpl).get_IsCompleted(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInstallationJobImpl).get_Updates(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IInstallationJobImpl).CleanUp() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInstallationJobImpl).GetProgress(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IInstallationJobImpl).RequestAbort() } },
            ))
        }
    }
}

private fun abiIInstallationProgress_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInstallationProgress_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInstallationProgress_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInstallationProgress_10(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

open class IInstallationProgress(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_CurrentUpdateIndex(retval: CPointer<*>?): Int = checkHresult(abiIInstallationProgress_7(ptr, retval))
    fun get_CurrentUpdateIndex(retval: CValuesRef<*>?): Int = memScoped { get_CurrentUpdateIndex(retval?.getPointer(this)) }
    fun get_CurrentUpdatePercentComplete(retval: CPointer<*>?): Int = checkHresult(abiIInstallationProgress_8(ptr, retval))
    fun get_CurrentUpdatePercentComplete(retval: CValuesRef<*>?): Int = memScoped { get_CurrentUpdatePercentComplete(retval?.getPointer(this)) }
    fun get_PercentComplete(retval: CPointer<*>?): Int = checkHresult(abiIInstallationProgress_9(ptr, retval))
    fun get_PercentComplete(retval: CValuesRef<*>?): Int = memScoped { get_PercentComplete(retval?.getPointer(this)) }
    fun GetUpdateResult(updateIndex: Int, retval: CPointer<*>?): Int = checkHresult(abiIInstallationProgress_10(ptr, updateIndex, retval))
    fun GetUpdateResult(updateIndex: Int, retval: CValuesRef<*>?): Int = memScoped { GetUpdateResult(updateIndex, retval?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x345c8244u, 0x43a3u, 0x4e32u, 0xa36865f073b76f36uL)
    }
}

interface IInstallationProgressImpl : windows.win32.system.com.IDispatchImpl {
    fun get_CurrentUpdateIndex(retval: COpaquePointer?): Int
    fun get_CurrentUpdatePercentComplete(retval: COpaquePointer?): Int
    fun get_PercentComplete(retval: COpaquePointer?): Int
    fun GetUpdateResult(updateIndex: Int, retval: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x345c8244u, 0x43a3u, 0x4e32u, 0xa36865f073b76f36uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x345c8244u, 0x43a3u, 0x4e32u, 0xa36865f073b76f36uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInstallationProgressImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IInstallationProgressImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IInstallationProgressImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IInstallationProgressImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInstallationProgressImpl).get_CurrentUpdateIndex(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInstallationProgressImpl).get_CurrentUpdatePercentComplete(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInstallationProgressImpl).get_PercentComplete(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IInstallationProgressImpl).GetUpdateResult(a0, a1) } },
            ))
        }
    }
}

private fun abiIInstallationProgressChangedCallback_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IInstallationProgressChangedCallback(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Invoke(installationJob: CPointer<*>?, callbackArgs: CPointer<*>?): Int = checkHresult(abiIInstallationProgressChangedCallback_3(ptr, installationJob, callbackArgs))
    fun Invoke(installationJob: CValuesRef<*>?, callbackArgs: CValuesRef<*>?): Int = memScoped { Invoke(installationJob?.getPointer(this), callbackArgs?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe01402d5u, 0xf8dau, 0x43bau, 0xa01238894bd048f1uL)
    }
}

interface IInstallationProgressChangedCallbackImpl {
    fun Invoke(installationJob: COpaquePointer?, callbackArgs: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe01402d5u, 0xf8dau, 0x43bau, 0xa01238894bd048f1uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xe01402d5u, 0xf8dau, 0x43bau, 0xa01238894bd048f1uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IInstallationProgressChangedCallbackImpl).Invoke(a0, a1) } },
            ))
        }
    }
}

private fun abiIInstallationProgressChangedCallbackArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IInstallationProgressChangedCallbackArgs(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Progress(retval: CPointer<*>?): Int = checkHresult(abiIInstallationProgressChangedCallbackArgs_7(ptr, retval))
    fun get_Progress(retval: CValuesRef<*>?): Int = memScoped { get_Progress(retval?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe4f14e1eu, 0x689du, 0x4218u, 0xa0b9bc189c484a01uL)
    }
}

interface IInstallationProgressChangedCallbackArgsImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Progress(retval: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe4f14e1eu, 0x689du, 0x4218u, 0xa0b9bc189c484a01uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xe4f14e1eu, 0x689du, 0x4218u, 0xa0b9bc189c484a01uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInstallationProgressChangedCallbackArgsImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IInstallationProgressChangedCallbackArgsImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IInstallationProgressChangedCallbackArgsImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IInstallationProgressChangedCallbackArgsImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInstallationProgressChangedCallbackArgsImpl).get_Progress(a0) } },
            ))
        }
    }
}

private fun abiIInstallationResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInstallationResult_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInstallationResult_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInstallationResult_10(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

open class IInstallationResult(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_HResult(retval: CPointer<*>?): Int = checkHresult(abiIInstallationResult_7(ptr, retval))
    fun get_HResult(retval: CValuesRef<*>?): Int = memScoped { get_HResult(retval?.getPointer(this)) }
    fun get_RebootRequired(retval: CPointer<*>?): Int = checkHresult(abiIInstallationResult_8(ptr, retval))
    fun get_RebootRequired(retval: CValuesRef<*>?): Int = memScoped { get_RebootRequired(retval?.getPointer(this)) }
    fun get_ResultCode(retval: CPointer<*>?): Int = checkHresult(abiIInstallationResult_9(ptr, retval))
    fun get_ResultCode(retval: CValuesRef<*>?): Int = memScoped { get_ResultCode(retval?.getPointer(this)) }
    fun GetUpdateResult(updateIndex: Int, retval: CPointer<*>?): Int = checkHresult(abiIInstallationResult_10(ptr, updateIndex, retval))
    fun GetUpdateResult(updateIndex: Int, retval: CValuesRef<*>?): Int = memScoped { GetUpdateResult(updateIndex, retval?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa43c56d6u, 0x7451u, 0x48d4u, 0xaf96b6cd2d0d9b7auL)
    }
}

interface IInstallationResultImpl : windows.win32.system.com.IDispatchImpl {
    fun get_HResult(retval: COpaquePointer?): Int
    fun get_RebootRequired(retval: COpaquePointer?): Int
    fun get_ResultCode(retval: COpaquePointer?): Int
    fun GetUpdateResult(updateIndex: Int, retval: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa43c56d6u, 0x7451u, 0x48d4u, 0xaf96b6cd2d0d9b7auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa43c56d6u, 0x7451u, 0x48d4u, 0xaf96b6cd2d0d9b7auL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInstallationResultImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IInstallationResultImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IInstallationResultImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IInstallationResultImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInstallationResultImpl).get_HResult(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInstallationResultImpl).get_RebootRequired(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInstallationResultImpl).get_ResultCode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IInstallationResultImpl).GetUpdateResult(a0, a1) } },
            ))
        }
    }
}

private fun abiIInvalidProductLicenseException_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IInvalidProductLicenseException(ptr: COpaquePointer) : IUpdateException(ptr) {
    fun get_Product(retval: CPointer<*>?): Int = checkHresult(abiIInvalidProductLicenseException_10(ptr, retval))
    fun get_Product(retval: CValuesRef<*>?): Int = memScoped { get_Product(retval?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa37d00f5u, 0x7bb0u, 0x4953u, 0xb414f9e98326f2e8uL)
    }
}

interface IInvalidProductLicenseExceptionImpl : IUpdateExceptionImpl {
    fun get_Product(retval: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa37d00f5u, 0x7bb0u, 0x4953u, 0xb414f9e98326f2e8uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa37d00f5u, 0x7bb0u, 0x4953u, 0xb414f9e98326f2e8uL), guidOf(0xa376dd5eu, 0x9d4u, 0x427fu, 0xaf7cfed5b6e1c1d6uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInvalidProductLicenseExceptionImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IInvalidProductLicenseExceptionImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IInvalidProductLicenseExceptionImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IInvalidProductLicenseExceptionImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInvalidProductLicenseExceptionImpl).get_Message(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInvalidProductLicenseExceptionImpl).get_HResult(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInvalidProductLicenseExceptionImpl).get_Context(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInvalidProductLicenseExceptionImpl).get_Product(a0) } },
            ))
        }
    }
}

private fun abiISearchCompletedCallback_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class ISearchCompletedCallback(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Invoke(searchJob: CPointer<*>?, callbackArgs: CPointer<*>?): Int = checkHresult(abiISearchCompletedCallback_3(ptr, searchJob, callbackArgs))
    fun Invoke(searchJob: CValuesRef<*>?, callbackArgs: CValuesRef<*>?): Int = memScoped { Invoke(searchJob?.getPointer(this), callbackArgs?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x88aee058u, 0xd4b0u, 0x4725u, 0xa2f1814a67ae964cuL)
    }
}

interface ISearchCompletedCallbackImpl {
    fun Invoke(searchJob: COpaquePointer?, callbackArgs: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x88aee058u, 0xd4b0u, 0x4725u, 0xa2f1814a67ae964cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x88aee058u, 0xd4b0u, 0x4725u, 0xa2f1814a67ae964cuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISearchCompletedCallbackImpl).Invoke(a0, a1) } },
            ))
        }
    }
}

open class ISearchCompletedCallbackArgs(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa700a634u, 0x2850u, 0x4c47u, 0x938a9e4b6e5af9a6uL)
    }
}

interface ISearchCompletedCallbackArgsImpl : windows.win32.system.com.IDispatchImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa700a634u, 0x2850u, 0x4c47u, 0x938a9e4b6e5af9a6uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa700a634u, 0x2850u, 0x4c47u, 0x938a9e4b6e5af9a6uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISearchCompletedCallbackArgsImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISearchCompletedCallbackArgsImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISearchCompletedCallbackArgsImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISearchCompletedCallbackArgsImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
            ))
        }
    }
}

private fun abiISearchJob_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISearchJob_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISearchJob_9(self: COpaquePointer?): Int = method(self, 9).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiISearchJob_10(self: COpaquePointer?): Int = method(self, 10).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class ISearchJob(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_AsyncState(retval: CPointer<*>?): Int = checkHresult(abiISearchJob_7(ptr, retval))
    fun get_AsyncState(retval: CValuesRef<*>?): Int = memScoped { get_AsyncState(retval?.getPointer(this)) }
    fun get_IsCompleted(retval: CPointer<*>?): Int = checkHresult(abiISearchJob_8(ptr, retval))
    fun get_IsCompleted(retval: CValuesRef<*>?): Int = memScoped { get_IsCompleted(retval?.getPointer(this)) }
    fun CleanUp(): Int = checkHresult(abiISearchJob_9(ptr))
    fun RequestAbort(): Int = checkHresult(abiISearchJob_10(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7366ea16u, 0x7a1au, 0x4ea2u, 0xb042973d3e9cd99buL)
    }
}

interface ISearchJobImpl : windows.win32.system.com.IDispatchImpl {
    fun get_AsyncState(retval: COpaquePointer?): Int
    fun get_IsCompleted(retval: COpaquePointer?): Int
    fun CleanUp(): Int
    fun RequestAbort(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7366ea16u, 0x7a1au, 0x4ea2u, 0xb042973d3e9cd99buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x7366ea16u, 0x7a1au, 0x4ea2u, 0xb042973d3e9cd99buL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISearchJobImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISearchJobImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISearchJobImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISearchJobImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISearchJobImpl).get_AsyncState(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISearchJobImpl).get_IsCompleted(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ISearchJobImpl).CleanUp() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ISearchJobImpl).RequestAbort() } },
            ))
        }
    }
}

private fun abiISearchResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISearchResult_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISearchResult_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISearchResult_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ISearchResult(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_ResultCode(retval: CPointer<*>?): Int = checkHresult(abiISearchResult_7(ptr, retval))
    fun get_ResultCode(retval: CValuesRef<*>?): Int = memScoped { get_ResultCode(retval?.getPointer(this)) }
    fun get_RootCategories(retval: CPointer<*>?): Int = checkHresult(abiISearchResult_8(ptr, retval))
    fun get_RootCategories(retval: CValuesRef<*>?): Int = memScoped { get_RootCategories(retval?.getPointer(this)) }
    fun get_Updates(retval: CPointer<*>?): Int = checkHresult(abiISearchResult_9(ptr, retval))
    fun get_Updates(retval: CValuesRef<*>?): Int = memScoped { get_Updates(retval?.getPointer(this)) }
    fun get_Warnings(retval: CPointer<*>?): Int = checkHresult(abiISearchResult_10(ptr, retval))
    fun get_Warnings(retval: CValuesRef<*>?): Int = memScoped { get_Warnings(retval?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd40cff62u, 0xe08cu, 0x4498u, 0x941a01e25f0fd33cuL)
    }
}

interface ISearchResultImpl : windows.win32.system.com.IDispatchImpl {
    fun get_ResultCode(retval: COpaquePointer?): Int
    fun get_RootCategories(retval: COpaquePointer?): Int
    fun get_Updates(retval: COpaquePointer?): Int
    fun get_Warnings(retval: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd40cff62u, 0xe08cu, 0x4498u, 0x941a01e25f0fd33cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd40cff62u, 0xe08cu, 0x4498u, 0x941a01e25f0fd33cuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISearchResultImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISearchResultImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISearchResultImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISearchResultImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISearchResultImpl).get_ResultCode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISearchResultImpl).get_RootCategories(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISearchResultImpl).get_Updates(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISearchResultImpl).get_Warnings(a0) } },
            ))
        }
    }
}

private fun abiIStringCollection_7(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIStringCollection_8(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIStringCollection_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStringCollection_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStringCollection_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStringCollection_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIStringCollection_13(self: COpaquePointer?): Int = method(self, 13).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIStringCollection_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStringCollection_15(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIStringCollection_16(self: COpaquePointer?, a0: Int): Int = method(self, 16).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class IStringCollection(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Item(index: Int, retval: CPointer<*>?): Int = checkHresult(abiIStringCollection_7(ptr, index, retval))
    fun get_Item(index: Int, retval: CValuesRef<*>?): Int = memScoped { get_Item(index, retval?.getPointer(this)) }
    fun put_Item(index: Int, value0: CPointer<*>?): Int = checkHresult(abiIStringCollection_8(ptr, index, value0))
    fun put_Item(index: Int, value0: CValuesRef<*>?): Int = memScoped { put_Item(index, value0?.getPointer(this)) }
    fun get__NewEnum(retval: CPointer<*>?): Int = checkHresult(abiIStringCollection_9(ptr, retval))
    fun get__NewEnum(retval: CValuesRef<*>?): Int = memScoped { get__NewEnum(retval?.getPointer(this)) }
    fun get_Count(retval: CPointer<*>?): Int = checkHresult(abiIStringCollection_10(ptr, retval))
    fun get_Count(retval: CValuesRef<*>?): Int = memScoped { get_Count(retval?.getPointer(this)) }
    fun get_ReadOnly(retval: CPointer<*>?): Int = checkHresult(abiIStringCollection_11(ptr, retval))
    fun get_ReadOnly(retval: CValuesRef<*>?): Int = memScoped { get_ReadOnly(retval?.getPointer(this)) }
    fun Add(value0: CPointer<*>?, retval: CPointer<*>?): Int = checkHresult(abiIStringCollection_12(ptr, value0, retval))
    fun Add(value0: CValuesRef<*>?, retval: CValuesRef<*>?): Int = memScoped { Add(value0?.getPointer(this), retval?.getPointer(this)) }
    fun Clear(): Int = checkHresult(abiIStringCollection_13(ptr))
    fun Copy(retval: CPointer<*>?): Int = checkHresult(abiIStringCollection_14(ptr, retval))
    fun Copy(retval: CValuesRef<*>?): Int = memScoped { Copy(retval?.getPointer(this)) }
    fun Insert(index: Int, value0: CPointer<*>?): Int = checkHresult(abiIStringCollection_15(ptr, index, value0))
    fun Insert(index: Int, value0: CValuesRef<*>?): Int = memScoped { Insert(index, value0?.getPointer(this)) }
    fun RemoveAt(index: Int): Int = checkHresult(abiIStringCollection_16(ptr, index))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xeff90582u, 0x2ddcu, 0x480fu, 0xa06d60f3fbc362c3uL)
    }
}

interface IStringCollectionImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Item(index: Int, retval: COpaquePointer?): Int
    fun put_Item(index: Int, value0: COpaquePointer?): Int
    fun get__NewEnum(retval: COpaquePointer?): Int
    fun get_Count(retval: COpaquePointer?): Int
    fun get_ReadOnly(retval: COpaquePointer?): Int
    fun Add(value0: COpaquePointer?, retval: COpaquePointer?): Int
    fun Clear(): Int
    fun Copy(retval: COpaquePointer?): Int
    fun Insert(index: Int, value0: COpaquePointer?): Int
    fun RemoveAt(index: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xeff90582u, 0x2ddcu, 0x480fu, 0xa06d60f3fbc362c3uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xeff90582u, 0x2ddcu, 0x480fu, 0xa06d60f3fbc362c3uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IStringCollectionImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IStringCollectionImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IStringCollectionImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IStringCollectionImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IStringCollectionImpl).get_Item(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IStringCollectionImpl).put_Item(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IStringCollectionImpl).get__NewEnum(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IStringCollectionImpl).get_Count(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IStringCollectionImpl).get_ReadOnly(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IStringCollectionImpl).Add(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IStringCollectionImpl).Clear() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IStringCollectionImpl).Copy(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IStringCollectionImpl).Insert(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IStringCollectionImpl).RemoveAt(a0) } },
            ))
        }
    }
}

private fun abiISystemInformation_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemInformation_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ISystemInformation(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_OemHardwareSupportLink(retval: CPointer<*>?): Int = checkHresult(abiISystemInformation_7(ptr, retval))
    fun get_OemHardwareSupportLink(retval: CValuesRef<*>?): Int = memScoped { get_OemHardwareSupportLink(retval?.getPointer(this)) }
    fun get_RebootRequired(retval: CPointer<*>?): Int = checkHresult(abiISystemInformation_8(ptr, retval))
    fun get_RebootRequired(retval: CValuesRef<*>?): Int = memScoped { get_RebootRequired(retval?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xade87bf7u, 0x7b56u, 0x4275u, 0x8fabb9b0e591844buL)
    }
}

interface ISystemInformationImpl : windows.win32.system.com.IDispatchImpl {
    fun get_OemHardwareSupportLink(retval: COpaquePointer?): Int
    fun get_RebootRequired(retval: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xade87bf7u, 0x7b56u, 0x4275u, 0x8fabb9b0e591844buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xade87bf7u, 0x7b56u, 0x4275u, 0x8fabb9b0e591844buL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISystemInformationImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISystemInformationImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISystemInformationImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISystemInformationImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISystemInformationImpl).get_OemHardwareSupportLink(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISystemInformationImpl).get_RebootRequired(a0) } },
            ))
        }
    }
}

private fun abiIUpdate_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdate_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdate_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdate_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdate_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdate_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdate_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdate_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdate_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdate_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdate_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdate_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdate_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdate_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdate_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdate_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdate_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdate_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdate_25(self: COpaquePointer?, a0: Short): Int = method(self, 25).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIUpdate_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdate_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdate_28(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdate_29(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdate_30(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdate_31(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdate_32(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 32).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdate_33(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 33).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdate_34(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 34).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdate_35(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 35).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdate_36(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 36).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdate_37(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 37).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdate_38(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 38).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdate_39(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 39).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdate_40(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 40).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdate_41(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 41).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdate_42(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 42).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdate_43(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 43).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdate_44(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 44).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdate_45(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 45).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdate_46(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 46).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdate_47(self: COpaquePointer?): Int = method(self, 47).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIUpdate_48(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 48).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdate_49(self: COpaquePointer?, a0: CPointer<*>?, a1: Short): Int = method(self, 49).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIUpdate_50(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 50).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdate_51(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 51).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IUpdate(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Title(retval: CPointer<*>?): Int = checkHresult(abiIUpdate_7(ptr, retval))
    fun get_Title(retval: CValuesRef<*>?): Int = memScoped { get_Title(retval?.getPointer(this)) }
    fun get_AutoSelectOnWebSites(retval: CPointer<*>?): Int = checkHresult(abiIUpdate_8(ptr, retval))
    fun get_AutoSelectOnWebSites(retval: CValuesRef<*>?): Int = memScoped { get_AutoSelectOnWebSites(retval?.getPointer(this)) }
    fun get_BundledUpdates(retval: CPointer<*>?): Int = checkHresult(abiIUpdate_9(ptr, retval))
    fun get_BundledUpdates(retval: CValuesRef<*>?): Int = memScoped { get_BundledUpdates(retval?.getPointer(this)) }
    fun get_CanRequireSource(retval: CPointer<*>?): Int = checkHresult(abiIUpdate_10(ptr, retval))
    fun get_CanRequireSource(retval: CValuesRef<*>?): Int = memScoped { get_CanRequireSource(retval?.getPointer(this)) }
    fun get_Categories(retval: CPointer<*>?): Int = checkHresult(abiIUpdate_11(ptr, retval))
    fun get_Categories(retval: CValuesRef<*>?): Int = memScoped { get_Categories(retval?.getPointer(this)) }
    fun get_Deadline(retval: CPointer<*>?): Int = checkHresult(abiIUpdate_12(ptr, retval))
    fun get_Deadline(retval: CValuesRef<*>?): Int = memScoped { get_Deadline(retval?.getPointer(this)) }
    fun get_DeltaCompressedContentAvailable(retval: CPointer<*>?): Int = checkHresult(abiIUpdate_13(ptr, retval))
    fun get_DeltaCompressedContentAvailable(retval: CValuesRef<*>?): Int = memScoped { get_DeltaCompressedContentAvailable(retval?.getPointer(this)) }
    fun get_DeltaCompressedContentPreferred(retval: CPointer<*>?): Int = checkHresult(abiIUpdate_14(ptr, retval))
    fun get_DeltaCompressedContentPreferred(retval: CValuesRef<*>?): Int = memScoped { get_DeltaCompressedContentPreferred(retval?.getPointer(this)) }
    fun get_Description(retval: CPointer<*>?): Int = checkHresult(abiIUpdate_15(ptr, retval))
    fun get_Description(retval: CValuesRef<*>?): Int = memScoped { get_Description(retval?.getPointer(this)) }
    fun get_EulaAccepted(retval: CPointer<*>?): Int = checkHresult(abiIUpdate_16(ptr, retval))
    fun get_EulaAccepted(retval: CValuesRef<*>?): Int = memScoped { get_EulaAccepted(retval?.getPointer(this)) }
    fun get_EulaText(retval: CPointer<*>?): Int = checkHresult(abiIUpdate_17(ptr, retval))
    fun get_EulaText(retval: CValuesRef<*>?): Int = memScoped { get_EulaText(retval?.getPointer(this)) }
    fun get_HandlerID(retval: CPointer<*>?): Int = checkHresult(abiIUpdate_18(ptr, retval))
    fun get_HandlerID(retval: CValuesRef<*>?): Int = memScoped { get_HandlerID(retval?.getPointer(this)) }
    fun get_Identity(retval: CPointer<*>?): Int = checkHresult(abiIUpdate_19(ptr, retval))
    fun get_Identity(retval: CValuesRef<*>?): Int = memScoped { get_Identity(retval?.getPointer(this)) }
    fun get_Image(retval: CPointer<*>?): Int = checkHresult(abiIUpdate_20(ptr, retval))
    fun get_Image(retval: CValuesRef<*>?): Int = memScoped { get_Image(retval?.getPointer(this)) }
    fun get_InstallationBehavior(retval: CPointer<*>?): Int = checkHresult(abiIUpdate_21(ptr, retval))
    fun get_InstallationBehavior(retval: CValuesRef<*>?): Int = memScoped { get_InstallationBehavior(retval?.getPointer(this)) }
    fun get_IsBeta(retval: CPointer<*>?): Int = checkHresult(abiIUpdate_22(ptr, retval))
    fun get_IsBeta(retval: CValuesRef<*>?): Int = memScoped { get_IsBeta(retval?.getPointer(this)) }
    fun get_IsDownloaded(retval: CPointer<*>?): Int = checkHresult(abiIUpdate_23(ptr, retval))
    fun get_IsDownloaded(retval: CValuesRef<*>?): Int = memScoped { get_IsDownloaded(retval?.getPointer(this)) }
    fun get_IsHidden(retval: CPointer<*>?): Int = checkHresult(abiIUpdate_24(ptr, retval))
    fun get_IsHidden(retval: CValuesRef<*>?): Int = memScoped { get_IsHidden(retval?.getPointer(this)) }
    fun put_IsHidden(value0: Short): Int = checkHresult(abiIUpdate_25(ptr, value0))
    fun get_IsInstalled(retval: CPointer<*>?): Int = checkHresult(abiIUpdate_26(ptr, retval))
    fun get_IsInstalled(retval: CValuesRef<*>?): Int = memScoped { get_IsInstalled(retval?.getPointer(this)) }
    fun get_IsMandatory(retval: CPointer<*>?): Int = checkHresult(abiIUpdate_27(ptr, retval))
    fun get_IsMandatory(retval: CValuesRef<*>?): Int = memScoped { get_IsMandatory(retval?.getPointer(this)) }
    fun get_IsUninstallable(retval: CPointer<*>?): Int = checkHresult(abiIUpdate_28(ptr, retval))
    fun get_IsUninstallable(retval: CValuesRef<*>?): Int = memScoped { get_IsUninstallable(retval?.getPointer(this)) }
    fun get_Languages(retval: CPointer<*>?): Int = checkHresult(abiIUpdate_29(ptr, retval))
    fun get_Languages(retval: CValuesRef<*>?): Int = memScoped { get_Languages(retval?.getPointer(this)) }
    fun get_LastDeploymentChangeTime(retval: CPointer<*>?): Int = checkHresult(abiIUpdate_30(ptr, retval))
    fun get_LastDeploymentChangeTime(retval: CValuesRef<*>?): Int = memScoped { get_LastDeploymentChangeTime(retval?.getPointer(this)) }
    fun get_MaxDownloadSize(retval: CPointer<*>?): Int = checkHresult(abiIUpdate_31(ptr, retval))
    fun get_MaxDownloadSize(retval: CValuesRef<*>?): Int = memScoped { get_MaxDownloadSize(retval?.getPointer(this)) }
    fun get_MinDownloadSize(retval: CPointer<*>?): Int = checkHresult(abiIUpdate_32(ptr, retval))
    fun get_MinDownloadSize(retval: CValuesRef<*>?): Int = memScoped { get_MinDownloadSize(retval?.getPointer(this)) }
    fun get_MoreInfoUrls(retval: CPointer<*>?): Int = checkHresult(abiIUpdate_33(ptr, retval))
    fun get_MoreInfoUrls(retval: CValuesRef<*>?): Int = memScoped { get_MoreInfoUrls(retval?.getPointer(this)) }
    fun get_MsrcSeverity(retval: CPointer<*>?): Int = checkHresult(abiIUpdate_34(ptr, retval))
    fun get_MsrcSeverity(retval: CValuesRef<*>?): Int = memScoped { get_MsrcSeverity(retval?.getPointer(this)) }
    fun get_RecommendedCpuSpeed(retval: CPointer<*>?): Int = checkHresult(abiIUpdate_35(ptr, retval))
    fun get_RecommendedCpuSpeed(retval: CValuesRef<*>?): Int = memScoped { get_RecommendedCpuSpeed(retval?.getPointer(this)) }
    fun get_RecommendedHardDiskSpace(retval: CPointer<*>?): Int = checkHresult(abiIUpdate_36(ptr, retval))
    fun get_RecommendedHardDiskSpace(retval: CValuesRef<*>?): Int = memScoped { get_RecommendedHardDiskSpace(retval?.getPointer(this)) }
    fun get_RecommendedMemory(retval: CPointer<*>?): Int = checkHresult(abiIUpdate_37(ptr, retval))
    fun get_RecommendedMemory(retval: CValuesRef<*>?): Int = memScoped { get_RecommendedMemory(retval?.getPointer(this)) }
    fun get_ReleaseNotes(retval: CPointer<*>?): Int = checkHresult(abiIUpdate_38(ptr, retval))
    fun get_ReleaseNotes(retval: CValuesRef<*>?): Int = memScoped { get_ReleaseNotes(retval?.getPointer(this)) }
    fun get_SecurityBulletinIDs(retval: CPointer<*>?): Int = checkHresult(abiIUpdate_39(ptr, retval))
    fun get_SecurityBulletinIDs(retval: CValuesRef<*>?): Int = memScoped { get_SecurityBulletinIDs(retval?.getPointer(this)) }
    fun get_SupersededUpdateIDs(retval: CPointer<*>?): Int = checkHresult(abiIUpdate_40(ptr, retval))
    fun get_SupersededUpdateIDs(retval: CValuesRef<*>?): Int = memScoped { get_SupersededUpdateIDs(retval?.getPointer(this)) }
    fun get_SupportUrl(retval: CPointer<*>?): Int = checkHresult(abiIUpdate_41(ptr, retval))
    fun get_SupportUrl(retval: CValuesRef<*>?): Int = memScoped { get_SupportUrl(retval?.getPointer(this)) }
    fun get_Type(retval: CPointer<*>?): Int = checkHresult(abiIUpdate_42(ptr, retval))
    fun get_Type(retval: CValuesRef<*>?): Int = memScoped { get_Type(retval?.getPointer(this)) }
    fun get_UninstallationNotes(retval: CPointer<*>?): Int = checkHresult(abiIUpdate_43(ptr, retval))
    fun get_UninstallationNotes(retval: CValuesRef<*>?): Int = memScoped { get_UninstallationNotes(retval?.getPointer(this)) }
    fun get_UninstallationBehavior(retval: CPointer<*>?): Int = checkHresult(abiIUpdate_44(ptr, retval))
    fun get_UninstallationBehavior(retval: CValuesRef<*>?): Int = memScoped { get_UninstallationBehavior(retval?.getPointer(this)) }
    fun get_UninstallationSteps(retval: CPointer<*>?): Int = checkHresult(abiIUpdate_45(ptr, retval))
    fun get_UninstallationSteps(retval: CValuesRef<*>?): Int = memScoped { get_UninstallationSteps(retval?.getPointer(this)) }
    fun get_KBArticleIDs(retval: CPointer<*>?): Int = checkHresult(abiIUpdate_46(ptr, retval))
    fun get_KBArticleIDs(retval: CValuesRef<*>?): Int = memScoped { get_KBArticleIDs(retval?.getPointer(this)) }
    fun AcceptEula(): Int = checkHresult(abiIUpdate_47(ptr))
    fun get_DeploymentAction(retval: CPointer<*>?): Int = checkHresult(abiIUpdate_48(ptr, retval))
    fun get_DeploymentAction(retval: CValuesRef<*>?): Int = memScoped { get_DeploymentAction(retval?.getPointer(this)) }
    fun CopyFromCache(path: CPointer<*>?, toExtractCabFiles: Short): Int = checkHresult(abiIUpdate_49(ptr, path, toExtractCabFiles))
    fun CopyFromCache(path: CValuesRef<*>?, toExtractCabFiles: Short): Int = memScoped { CopyFromCache(path?.getPointer(this), toExtractCabFiles) }
    fun get_DownloadPriority(retval: CPointer<*>?): Int = checkHresult(abiIUpdate_50(ptr, retval))
    fun get_DownloadPriority(retval: CValuesRef<*>?): Int = memScoped { get_DownloadPriority(retval?.getPointer(this)) }
    fun get_DownloadContents(retval: CPointer<*>?): Int = checkHresult(abiIUpdate_51(ptr, retval))
    fun get_DownloadContents(retval: CValuesRef<*>?): Int = memScoped { get_DownloadContents(retval?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6a92b07au, 0xd821u, 0x4682u, 0xb4235c805022cc4duL)
    }
}

interface IUpdateImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Title(retval: COpaquePointer?): Int
    fun get_AutoSelectOnWebSites(retval: COpaquePointer?): Int
    fun get_BundledUpdates(retval: COpaquePointer?): Int
    fun get_CanRequireSource(retval: COpaquePointer?): Int
    fun get_Categories(retval: COpaquePointer?): Int
    fun get_Deadline(retval: COpaquePointer?): Int
    fun get_DeltaCompressedContentAvailable(retval: COpaquePointer?): Int
    fun get_DeltaCompressedContentPreferred(retval: COpaquePointer?): Int
    fun get_Description(retval: COpaquePointer?): Int
    fun get_EulaAccepted(retval: COpaquePointer?): Int
    fun get_EulaText(retval: COpaquePointer?): Int
    fun get_HandlerID(retval: COpaquePointer?): Int
    fun get_Identity(retval: COpaquePointer?): Int
    fun get_Image(retval: COpaquePointer?): Int
    fun get_InstallationBehavior(retval: COpaquePointer?): Int
    fun get_IsBeta(retval: COpaquePointer?): Int
    fun get_IsDownloaded(retval: COpaquePointer?): Int
    fun get_IsHidden(retval: COpaquePointer?): Int
    fun put_IsHidden(value0: Short): Int
    fun get_IsInstalled(retval: COpaquePointer?): Int
    fun get_IsMandatory(retval: COpaquePointer?): Int
    fun get_IsUninstallable(retval: COpaquePointer?): Int
    fun get_Languages(retval: COpaquePointer?): Int
    fun get_LastDeploymentChangeTime(retval: COpaquePointer?): Int
    fun get_MaxDownloadSize(retval: COpaquePointer?): Int
    fun get_MinDownloadSize(retval: COpaquePointer?): Int
    fun get_MoreInfoUrls(retval: COpaquePointer?): Int
    fun get_MsrcSeverity(retval: COpaquePointer?): Int
    fun get_RecommendedCpuSpeed(retval: COpaquePointer?): Int
    fun get_RecommendedHardDiskSpace(retval: COpaquePointer?): Int
    fun get_RecommendedMemory(retval: COpaquePointer?): Int
    fun get_ReleaseNotes(retval: COpaquePointer?): Int
    fun get_SecurityBulletinIDs(retval: COpaquePointer?): Int
    fun get_SupersededUpdateIDs(retval: COpaquePointer?): Int
    fun get_SupportUrl(retval: COpaquePointer?): Int
    fun get_Type(retval: COpaquePointer?): Int
    fun get_UninstallationNotes(retval: COpaquePointer?): Int
    fun get_UninstallationBehavior(retval: COpaquePointer?): Int
    fun get_UninstallationSteps(retval: COpaquePointer?): Int
    fun get_KBArticleIDs(retval: COpaquePointer?): Int
    fun AcceptEula(): Int
    fun get_DeploymentAction(retval: COpaquePointer?): Int
    fun CopyFromCache(path: COpaquePointer?, toExtractCabFiles: Short): Int
    fun get_DownloadPriority(retval: COpaquePointer?): Int
    fun get_DownloadContents(retval: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6a92b07au, 0xd821u, 0x4682u, 0xb4235c805022cc4duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x6a92b07au, 0xd821u, 0x4682u, 0xb4235c805022cc4duL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IUpdateImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IUpdateImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IUpdateImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateImpl).get_Title(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateImpl).get_AutoSelectOnWebSites(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateImpl).get_BundledUpdates(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateImpl).get_CanRequireSource(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateImpl).get_Categories(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateImpl).get_Deadline(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateImpl).get_DeltaCompressedContentAvailable(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateImpl).get_DeltaCompressedContentPreferred(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateImpl).get_Description(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateImpl).get_EulaAccepted(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateImpl).get_EulaText(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateImpl).get_HandlerID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateImpl).get_Identity(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateImpl).get_Image(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateImpl).get_InstallationBehavior(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateImpl).get_IsBeta(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateImpl).get_IsDownloaded(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateImpl).get_IsHidden(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IUpdateImpl).put_IsHidden(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateImpl).get_IsInstalled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateImpl).get_IsMandatory(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateImpl).get_IsUninstallable(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateImpl).get_Languages(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateImpl).get_LastDeploymentChangeTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateImpl).get_MaxDownloadSize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateImpl).get_MinDownloadSize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateImpl).get_MoreInfoUrls(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateImpl).get_MsrcSeverity(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateImpl).get_RecommendedCpuSpeed(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateImpl).get_RecommendedHardDiskSpace(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateImpl).get_RecommendedMemory(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateImpl).get_ReleaseNotes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateImpl).get_SecurityBulletinIDs(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateImpl).get_SupersededUpdateIDs(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateImpl).get_SupportUrl(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateImpl).get_Type(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateImpl).get_UninstallationNotes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateImpl).get_UninstallationBehavior(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateImpl).get_UninstallationSteps(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateImpl).get_KBArticleIDs(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IUpdateImpl).AcceptEula() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateImpl).get_DeploymentAction(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Short -> implemented(self) { (it as IUpdateImpl).CopyFromCache(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateImpl).get_DownloadPriority(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateImpl).get_DownloadContents(a0) } },
            ))
        }
    }
}

private fun abiIUpdate2_52(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 52).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdate2_53(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 53).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdate2_54(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 54).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdate2_55(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 55).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IUpdate2(ptr: COpaquePointer) : IUpdate(ptr) {
    fun get_RebootRequired(retval: CPointer<*>?): Int = checkHresult(abiIUpdate2_52(ptr, retval))
    fun get_RebootRequired(retval: CValuesRef<*>?): Int = memScoped { get_RebootRequired(retval?.getPointer(this)) }
    fun get_IsPresent(retval: CPointer<*>?): Int = checkHresult(abiIUpdate2_53(ptr, retval))
    fun get_IsPresent(retval: CValuesRef<*>?): Int = memScoped { get_IsPresent(retval?.getPointer(this)) }
    fun get_CveIDs(retval: CPointer<*>?): Int = checkHresult(abiIUpdate2_54(ptr, retval))
    fun get_CveIDs(retval: CValuesRef<*>?): Int = memScoped { get_CveIDs(retval?.getPointer(this)) }
    fun CopyToCache(pFiles: CPointer<*>?): Int = checkHresult(abiIUpdate2_55(ptr, pFiles))
    fun CopyToCache(pFiles: CValuesRef<*>?): Int = memScoped { CopyToCache(pFiles?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x144fe9b0u, 0xd23du, 0x4a8bu, 0x8634fb4457533b7auL)
    }
}

interface IUpdate2Impl : IUpdateImpl {
    fun get_RebootRequired(retval: COpaquePointer?): Int
    fun get_IsPresent(retval: COpaquePointer?): Int
    fun get_CveIDs(retval: COpaquePointer?): Int
    fun CopyToCache(pFiles: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x144fe9b0u, 0xd23du, 0x4a8bu, 0x8634fb4457533b7auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x144fe9b0u, 0xd23du, 0x4a8bu, 0x8634fb4457533b7auL), guidOf(0x6a92b07au, 0xd821u, 0x4682u, 0xb4235c805022cc4duL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate2Impl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IUpdate2Impl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IUpdate2Impl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IUpdate2Impl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate2Impl).get_Title(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate2Impl).get_AutoSelectOnWebSites(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate2Impl).get_BundledUpdates(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate2Impl).get_CanRequireSource(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate2Impl).get_Categories(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate2Impl).get_Deadline(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate2Impl).get_DeltaCompressedContentAvailable(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate2Impl).get_DeltaCompressedContentPreferred(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate2Impl).get_Description(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate2Impl).get_EulaAccepted(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate2Impl).get_EulaText(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate2Impl).get_HandlerID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate2Impl).get_Identity(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate2Impl).get_Image(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate2Impl).get_InstallationBehavior(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate2Impl).get_IsBeta(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate2Impl).get_IsDownloaded(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate2Impl).get_IsHidden(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IUpdate2Impl).put_IsHidden(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate2Impl).get_IsInstalled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate2Impl).get_IsMandatory(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate2Impl).get_IsUninstallable(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate2Impl).get_Languages(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate2Impl).get_LastDeploymentChangeTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate2Impl).get_MaxDownloadSize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate2Impl).get_MinDownloadSize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate2Impl).get_MoreInfoUrls(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate2Impl).get_MsrcSeverity(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate2Impl).get_RecommendedCpuSpeed(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate2Impl).get_RecommendedHardDiskSpace(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate2Impl).get_RecommendedMemory(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate2Impl).get_ReleaseNotes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate2Impl).get_SecurityBulletinIDs(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate2Impl).get_SupersededUpdateIDs(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate2Impl).get_SupportUrl(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate2Impl).get_Type(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate2Impl).get_UninstallationNotes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate2Impl).get_UninstallationBehavior(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate2Impl).get_UninstallationSteps(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate2Impl).get_KBArticleIDs(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IUpdate2Impl).AcceptEula() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate2Impl).get_DeploymentAction(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Short -> implemented(self) { (it as IUpdate2Impl).CopyFromCache(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate2Impl).get_DownloadPriority(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate2Impl).get_DownloadContents(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate2Impl).get_RebootRequired(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate2Impl).get_IsPresent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate2Impl).get_CveIDs(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate2Impl).CopyToCache(a0) } },
            ))
        }
    }
}

private fun abiIUpdate3_56(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 56).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IUpdate3(ptr: COpaquePointer) : IUpdate2(ptr) {
    fun get_BrowseOnly(retval: CPointer<*>?): Int = checkHresult(abiIUpdate3_56(ptr, retval))
    fun get_BrowseOnly(retval: CValuesRef<*>?): Int = memScoped { get_BrowseOnly(retval?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x112eda6bu, 0x95b3u, 0x476fu, 0x9d90aee82c6b8181uL)
    }
}

interface IUpdate3Impl : IUpdate2Impl {
    fun get_BrowseOnly(retval: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x112eda6bu, 0x95b3u, 0x476fu, 0x9d90aee82c6b8181uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x112eda6bu, 0x95b3u, 0x476fu, 0x9d90aee82c6b8181uL), guidOf(0x144fe9b0u, 0xd23du, 0x4a8bu, 0x8634fb4457533b7auL), guidOf(0x6a92b07au, 0xd821u, 0x4682u, 0xb4235c805022cc4duL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate3Impl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IUpdate3Impl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IUpdate3Impl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IUpdate3Impl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate3Impl).get_Title(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate3Impl).get_AutoSelectOnWebSites(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate3Impl).get_BundledUpdates(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate3Impl).get_CanRequireSource(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate3Impl).get_Categories(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate3Impl).get_Deadline(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate3Impl).get_DeltaCompressedContentAvailable(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate3Impl).get_DeltaCompressedContentPreferred(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate3Impl).get_Description(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate3Impl).get_EulaAccepted(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate3Impl).get_EulaText(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate3Impl).get_HandlerID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate3Impl).get_Identity(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate3Impl).get_Image(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate3Impl).get_InstallationBehavior(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate3Impl).get_IsBeta(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate3Impl).get_IsDownloaded(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate3Impl).get_IsHidden(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IUpdate3Impl).put_IsHidden(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate3Impl).get_IsInstalled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate3Impl).get_IsMandatory(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate3Impl).get_IsUninstallable(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate3Impl).get_Languages(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate3Impl).get_LastDeploymentChangeTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate3Impl).get_MaxDownloadSize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate3Impl).get_MinDownloadSize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate3Impl).get_MoreInfoUrls(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate3Impl).get_MsrcSeverity(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate3Impl).get_RecommendedCpuSpeed(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate3Impl).get_RecommendedHardDiskSpace(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate3Impl).get_RecommendedMemory(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate3Impl).get_ReleaseNotes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate3Impl).get_SecurityBulletinIDs(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate3Impl).get_SupersededUpdateIDs(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate3Impl).get_SupportUrl(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate3Impl).get_Type(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate3Impl).get_UninstallationNotes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate3Impl).get_UninstallationBehavior(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate3Impl).get_UninstallationSteps(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate3Impl).get_KBArticleIDs(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IUpdate3Impl).AcceptEula() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate3Impl).get_DeploymentAction(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Short -> implemented(self) { (it as IUpdate3Impl).CopyFromCache(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate3Impl).get_DownloadPriority(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate3Impl).get_DownloadContents(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate3Impl).get_RebootRequired(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate3Impl).get_IsPresent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate3Impl).get_CveIDs(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate3Impl).CopyToCache(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate3Impl).get_BrowseOnly(a0) } },
            ))
        }
    }
}

private fun abiIUpdate4_57(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 57).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IUpdate4(ptr: COpaquePointer) : IUpdate3(ptr) {
    fun get_PerUser(retval: CPointer<*>?): Int = checkHresult(abiIUpdate4_57(ptr, retval))
    fun get_PerUser(retval: CValuesRef<*>?): Int = memScoped { get_PerUser(retval?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x27e94b0du, 0x5139u, 0x49a2u, 0x9a6193522dc54652uL)
    }
}

interface IUpdate4Impl : IUpdate3Impl {
    fun get_PerUser(retval: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x27e94b0du, 0x5139u, 0x49a2u, 0x9a6193522dc54652uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x27e94b0du, 0x5139u, 0x49a2u, 0x9a6193522dc54652uL), guidOf(0x112eda6bu, 0x95b3u, 0x476fu, 0x9d90aee82c6b8181uL), guidOf(0x144fe9b0u, 0xd23du, 0x4a8bu, 0x8634fb4457533b7auL), guidOf(0x6a92b07au, 0xd821u, 0x4682u, 0xb4235c805022cc4duL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate4Impl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IUpdate4Impl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IUpdate4Impl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IUpdate4Impl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate4Impl).get_Title(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate4Impl).get_AutoSelectOnWebSites(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate4Impl).get_BundledUpdates(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate4Impl).get_CanRequireSource(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate4Impl).get_Categories(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate4Impl).get_Deadline(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate4Impl).get_DeltaCompressedContentAvailable(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate4Impl).get_DeltaCompressedContentPreferred(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate4Impl).get_Description(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate4Impl).get_EulaAccepted(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate4Impl).get_EulaText(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate4Impl).get_HandlerID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate4Impl).get_Identity(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate4Impl).get_Image(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate4Impl).get_InstallationBehavior(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate4Impl).get_IsBeta(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate4Impl).get_IsDownloaded(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate4Impl).get_IsHidden(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IUpdate4Impl).put_IsHidden(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate4Impl).get_IsInstalled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate4Impl).get_IsMandatory(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate4Impl).get_IsUninstallable(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate4Impl).get_Languages(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate4Impl).get_LastDeploymentChangeTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate4Impl).get_MaxDownloadSize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate4Impl).get_MinDownloadSize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate4Impl).get_MoreInfoUrls(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate4Impl).get_MsrcSeverity(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate4Impl).get_RecommendedCpuSpeed(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate4Impl).get_RecommendedHardDiskSpace(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate4Impl).get_RecommendedMemory(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate4Impl).get_ReleaseNotes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate4Impl).get_SecurityBulletinIDs(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate4Impl).get_SupersededUpdateIDs(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate4Impl).get_SupportUrl(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate4Impl).get_Type(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate4Impl).get_UninstallationNotes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate4Impl).get_UninstallationBehavior(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate4Impl).get_UninstallationSteps(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate4Impl).get_KBArticleIDs(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IUpdate4Impl).AcceptEula() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate4Impl).get_DeploymentAction(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Short -> implemented(self) { (it as IUpdate4Impl).CopyFromCache(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate4Impl).get_DownloadPriority(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate4Impl).get_DownloadContents(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate4Impl).get_RebootRequired(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate4Impl).get_IsPresent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate4Impl).get_CveIDs(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate4Impl).CopyToCache(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate4Impl).get_BrowseOnly(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate4Impl).get_PerUser(a0) } },
            ))
        }
    }
}

private fun abiIUpdate5_58(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 58).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdate5_59(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 59).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IUpdate5(ptr: COpaquePointer) : IUpdate4(ptr) {
    fun get_AutoSelection(retval: CPointer<*>?): Int = checkHresult(abiIUpdate5_58(ptr, retval))
    fun get_AutoSelection(retval: CValuesRef<*>?): Int = memScoped { get_AutoSelection(retval?.getPointer(this)) }
    fun get_AutoDownload(retval: CPointer<*>?): Int = checkHresult(abiIUpdate5_59(ptr, retval))
    fun get_AutoDownload(retval: CValuesRef<*>?): Int = memScoped { get_AutoDownload(retval?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc1c2f21au, 0xd2f4u, 0x4902u, 0xb5c68a081c19a890uL)
    }
}

interface IUpdate5Impl : IUpdate4Impl {
    fun get_AutoSelection(retval: COpaquePointer?): Int
    fun get_AutoDownload(retval: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc1c2f21au, 0xd2f4u, 0x4902u, 0xb5c68a081c19a890uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc1c2f21au, 0xd2f4u, 0x4902u, 0xb5c68a081c19a890uL), guidOf(0x27e94b0du, 0x5139u, 0x49a2u, 0x9a6193522dc54652uL), guidOf(0x112eda6bu, 0x95b3u, 0x476fu, 0x9d90aee82c6b8181uL), guidOf(0x144fe9b0u, 0xd23du, 0x4a8bu, 0x8634fb4457533b7auL), guidOf(0x6a92b07au, 0xd821u, 0x4682u, 0xb4235c805022cc4duL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate5Impl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IUpdate5Impl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IUpdate5Impl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IUpdate5Impl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate5Impl).get_Title(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate5Impl).get_AutoSelectOnWebSites(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate5Impl).get_BundledUpdates(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate5Impl).get_CanRequireSource(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate5Impl).get_Categories(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate5Impl).get_Deadline(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate5Impl).get_DeltaCompressedContentAvailable(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate5Impl).get_DeltaCompressedContentPreferred(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate5Impl).get_Description(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate5Impl).get_EulaAccepted(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate5Impl).get_EulaText(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate5Impl).get_HandlerID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate5Impl).get_Identity(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate5Impl).get_Image(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate5Impl).get_InstallationBehavior(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate5Impl).get_IsBeta(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate5Impl).get_IsDownloaded(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate5Impl).get_IsHidden(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IUpdate5Impl).put_IsHidden(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate5Impl).get_IsInstalled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate5Impl).get_IsMandatory(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate5Impl).get_IsUninstallable(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate5Impl).get_Languages(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate5Impl).get_LastDeploymentChangeTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate5Impl).get_MaxDownloadSize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate5Impl).get_MinDownloadSize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate5Impl).get_MoreInfoUrls(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate5Impl).get_MsrcSeverity(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate5Impl).get_RecommendedCpuSpeed(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate5Impl).get_RecommendedHardDiskSpace(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate5Impl).get_RecommendedMemory(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate5Impl).get_ReleaseNotes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate5Impl).get_SecurityBulletinIDs(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate5Impl).get_SupersededUpdateIDs(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate5Impl).get_SupportUrl(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate5Impl).get_Type(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate5Impl).get_UninstallationNotes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate5Impl).get_UninstallationBehavior(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate5Impl).get_UninstallationSteps(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate5Impl).get_KBArticleIDs(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IUpdate5Impl).AcceptEula() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate5Impl).get_DeploymentAction(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Short -> implemented(self) { (it as IUpdate5Impl).CopyFromCache(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate5Impl).get_DownloadPriority(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate5Impl).get_DownloadContents(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate5Impl).get_RebootRequired(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate5Impl).get_IsPresent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate5Impl).get_CveIDs(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate5Impl).CopyToCache(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate5Impl).get_BrowseOnly(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate5Impl).get_PerUser(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate5Impl).get_AutoSelection(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdate5Impl).get_AutoDownload(a0) } },
            ))
        }
    }
}

private fun abiIUpdateCollection_7(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIUpdateCollection_8(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIUpdateCollection_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdateCollection_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdateCollection_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdateCollection_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIUpdateCollection_13(self: COpaquePointer?): Int = method(self, 13).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIUpdateCollection_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdateCollection_15(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIUpdateCollection_16(self: COpaquePointer?, a0: Int): Int = method(self, 16).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class IUpdateCollection(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Item(index: Int, retval: CPointer<*>?): Int = checkHresult(abiIUpdateCollection_7(ptr, index, retval))
    fun get_Item(index: Int, retval: CValuesRef<*>?): Int = memScoped { get_Item(index, retval?.getPointer(this)) }
    fun put_Item(index: Int, value0: CPointer<*>?): Int = checkHresult(abiIUpdateCollection_8(ptr, index, value0))
    fun put_Item(index: Int, value0: CValuesRef<*>?): Int = memScoped { put_Item(index, value0?.getPointer(this)) }
    fun get__NewEnum(retval: CPointer<*>?): Int = checkHresult(abiIUpdateCollection_9(ptr, retval))
    fun get__NewEnum(retval: CValuesRef<*>?): Int = memScoped { get__NewEnum(retval?.getPointer(this)) }
    fun get_Count(retval: CPointer<*>?): Int = checkHresult(abiIUpdateCollection_10(ptr, retval))
    fun get_Count(retval: CValuesRef<*>?): Int = memScoped { get_Count(retval?.getPointer(this)) }
    fun get_ReadOnly(retval: CPointer<*>?): Int = checkHresult(abiIUpdateCollection_11(ptr, retval))
    fun get_ReadOnly(retval: CValuesRef<*>?): Int = memScoped { get_ReadOnly(retval?.getPointer(this)) }
    fun Add(value0: CPointer<*>?, retval: CPointer<*>?): Int = checkHresult(abiIUpdateCollection_12(ptr, value0, retval))
    fun Add(value0: CValuesRef<*>?, retval: CValuesRef<*>?): Int = memScoped { Add(value0?.getPointer(this), retval?.getPointer(this)) }
    fun Clear(): Int = checkHresult(abiIUpdateCollection_13(ptr))
    fun Copy(retval: CPointer<*>?): Int = checkHresult(abiIUpdateCollection_14(ptr, retval))
    fun Copy(retval: CValuesRef<*>?): Int = memScoped { Copy(retval?.getPointer(this)) }
    fun Insert(index: Int, value0: CPointer<*>?): Int = checkHresult(abiIUpdateCollection_15(ptr, index, value0))
    fun Insert(index: Int, value0: CValuesRef<*>?): Int = memScoped { Insert(index, value0?.getPointer(this)) }
    fun RemoveAt(index: Int): Int = checkHresult(abiIUpdateCollection_16(ptr, index))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7f7438cu, 0x7709u, 0x4ca5u, 0xb51891279288134euL)
    }
}

interface IUpdateCollectionImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Item(index: Int, retval: COpaquePointer?): Int
    fun put_Item(index: Int, value0: COpaquePointer?): Int
    fun get__NewEnum(retval: COpaquePointer?): Int
    fun get_Count(retval: COpaquePointer?): Int
    fun get_ReadOnly(retval: COpaquePointer?): Int
    fun Add(value0: COpaquePointer?, retval: COpaquePointer?): Int
    fun Clear(): Int
    fun Copy(retval: COpaquePointer?): Int
    fun Insert(index: Int, value0: COpaquePointer?): Int
    fun RemoveAt(index: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7f7438cu, 0x7709u, 0x4ca5u, 0xb51891279288134euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x7f7438cu, 0x7709u, 0x4ca5u, 0xb51891279288134euL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateCollectionImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IUpdateCollectionImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IUpdateCollectionImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IUpdateCollectionImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IUpdateCollectionImpl).get_Item(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IUpdateCollectionImpl).put_Item(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateCollectionImpl).get__NewEnum(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateCollectionImpl).get_Count(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateCollectionImpl).get_ReadOnly(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUpdateCollectionImpl).Add(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IUpdateCollectionImpl).Clear() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateCollectionImpl).Copy(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IUpdateCollectionImpl).Insert(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IUpdateCollectionImpl).RemoveAt(a0) } },
            ))
        }
    }
}

private fun abiIUpdateDownloadContent_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IUpdateDownloadContent(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_DownloadUrl(retval: CPointer<*>?): Int = checkHresult(abiIUpdateDownloadContent_7(ptr, retval))
    fun get_DownloadUrl(retval: CValuesRef<*>?): Int = memScoped { get_DownloadUrl(retval?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x54a2cb2du, 0x9a0cu, 0x48b6u, 0x8a509abb69ee2d02uL)
    }
}

interface IUpdateDownloadContentImpl : windows.win32.system.com.IDispatchImpl {
    fun get_DownloadUrl(retval: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x54a2cb2du, 0x9a0cu, 0x48b6u, 0x8a509abb69ee2d02uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x54a2cb2du, 0x9a0cu, 0x48b6u, 0x8a509abb69ee2d02uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateDownloadContentImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IUpdateDownloadContentImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IUpdateDownloadContentImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IUpdateDownloadContentImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateDownloadContentImpl).get_DownloadUrl(a0) } },
            ))
        }
    }
}

private fun abiIUpdateDownloadContent2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IUpdateDownloadContent2(ptr: COpaquePointer) : IUpdateDownloadContent(ptr) {
    fun get_IsDeltaCompressedContent(retval: CPointer<*>?): Int = checkHresult(abiIUpdateDownloadContent2_8(ptr, retval))
    fun get_IsDeltaCompressedContent(retval: CValuesRef<*>?): Int = memScoped { get_IsDeltaCompressedContent(retval?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc97ad11bu, 0xf257u, 0x420bu, 0x9d9f377f733f6f68uL)
    }
}

interface IUpdateDownloadContent2Impl : IUpdateDownloadContentImpl {
    fun get_IsDeltaCompressedContent(retval: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc97ad11bu, 0xf257u, 0x420bu, 0x9d9f377f733f6f68uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc97ad11bu, 0xf257u, 0x420bu, 0x9d9f377f733f6f68uL), guidOf(0x54a2cb2du, 0x9a0cu, 0x48b6u, 0x8a509abb69ee2d02uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateDownloadContent2Impl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IUpdateDownloadContent2Impl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IUpdateDownloadContent2Impl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IUpdateDownloadContent2Impl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateDownloadContent2Impl).get_DownloadUrl(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateDownloadContent2Impl).get_IsDeltaCompressedContent(a0) } },
            ))
        }
    }
}

private fun abiIUpdateDownloadContentCollection_7(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIUpdateDownloadContentCollection_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdateDownloadContentCollection_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IUpdateDownloadContentCollection(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Item(index: Int, retval: CPointer<*>?): Int = checkHresult(abiIUpdateDownloadContentCollection_7(ptr, index, retval))
    fun get_Item(index: Int, retval: CValuesRef<*>?): Int = memScoped { get_Item(index, retval?.getPointer(this)) }
    fun get__NewEnum(retval: CPointer<*>?): Int = checkHresult(abiIUpdateDownloadContentCollection_8(ptr, retval))
    fun get__NewEnum(retval: CValuesRef<*>?): Int = memScoped { get__NewEnum(retval?.getPointer(this)) }
    fun get_Count(retval: CPointer<*>?): Int = checkHresult(abiIUpdateDownloadContentCollection_9(ptr, retval))
    fun get_Count(retval: CValuesRef<*>?): Int = memScoped { get_Count(retval?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbc5513c8u, 0xb3b8u, 0x4bf7u, 0xa4d4361c0d8c88bauL)
    }
}

interface IUpdateDownloadContentCollectionImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Item(index: Int, retval: COpaquePointer?): Int
    fun get__NewEnum(retval: COpaquePointer?): Int
    fun get_Count(retval: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbc5513c8u, 0xb3b8u, 0x4bf7u, 0xa4d4361c0d8c88bauL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xbc5513c8u, 0xb3b8u, 0x4bf7u, 0xa4d4361c0d8c88bauL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateDownloadContentCollectionImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IUpdateDownloadContentCollectionImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IUpdateDownloadContentCollectionImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IUpdateDownloadContentCollectionImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IUpdateDownloadContentCollectionImpl).get_Item(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateDownloadContentCollectionImpl).get__NewEnum(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateDownloadContentCollectionImpl).get_Count(a0) } },
            ))
        }
    }
}

private fun abiIUpdateDownloadResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdateDownloadResult_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IUpdateDownloadResult(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_HResult(retval: CPointer<*>?): Int = checkHresult(abiIUpdateDownloadResult_7(ptr, retval))
    fun get_HResult(retval: CValuesRef<*>?): Int = memScoped { get_HResult(retval?.getPointer(this)) }
    fun get_ResultCode(retval: CPointer<*>?): Int = checkHresult(abiIUpdateDownloadResult_8(ptr, retval))
    fun get_ResultCode(retval: CValuesRef<*>?): Int = memScoped { get_ResultCode(retval?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbf99af76u, 0xb575u, 0x42adu, 0x8aa433cbb5477af1uL)
    }
}

interface IUpdateDownloadResultImpl : windows.win32.system.com.IDispatchImpl {
    fun get_HResult(retval: COpaquePointer?): Int
    fun get_ResultCode(retval: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbf99af76u, 0xb575u, 0x42adu, 0x8aa433cbb5477af1uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xbf99af76u, 0xb575u, 0x42adu, 0x8aa433cbb5477af1uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateDownloadResultImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IUpdateDownloadResultImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IUpdateDownloadResultImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IUpdateDownloadResultImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateDownloadResultImpl).get_HResult(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateDownloadResultImpl).get_ResultCode(a0) } },
            ))
        }
    }
}

private fun abiIUpdateDownloader_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdateDownloader_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdateDownloader_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdateDownloader_10(self: COpaquePointer?, a0: Short): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIUpdateDownloader_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdateDownloader_12(self: COpaquePointer?, a0: Int): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIUpdateDownloader_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdateDownloader_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdateDownloader_15(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CValue<windows.win32.system.variant.VARIANT>, a3: CPointer<*>?): Int = memScoped { method(self, 15).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), byValue(a2.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a3)) }

private fun abiIUpdateDownloader_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdateDownloader_17(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IUpdateDownloader(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_ClientApplicationID(retval: CPointer<*>?): Int = checkHresult(abiIUpdateDownloader_7(ptr, retval))
    fun get_ClientApplicationID(retval: CValuesRef<*>?): Int = memScoped { get_ClientApplicationID(retval?.getPointer(this)) }
    fun put_ClientApplicationID(value0: CPointer<*>?): Int = checkHresult(abiIUpdateDownloader_8(ptr, value0))
    fun put_ClientApplicationID(value0: CValuesRef<*>?): Int = memScoped { put_ClientApplicationID(value0?.getPointer(this)) }
    fun get_IsForced(retval: CPointer<*>?): Int = checkHresult(abiIUpdateDownloader_9(ptr, retval))
    fun get_IsForced(retval: CValuesRef<*>?): Int = memScoped { get_IsForced(retval?.getPointer(this)) }
    fun put_IsForced(value0: Short): Int = checkHresult(abiIUpdateDownloader_10(ptr, value0))
    fun get_Priority(retval: CPointer<*>?): Int = checkHresult(abiIUpdateDownloader_11(ptr, retval))
    fun get_Priority(retval: CValuesRef<*>?): Int = memScoped { get_Priority(retval?.getPointer(this)) }
    fun put_Priority(value0: Int): Int = checkHresult(abiIUpdateDownloader_12(ptr, value0))
    fun get_Updates(retval: CPointer<*>?): Int = checkHresult(abiIUpdateDownloader_13(ptr, retval))
    fun get_Updates(retval: CValuesRef<*>?): Int = memScoped { get_Updates(retval?.getPointer(this)) }
    fun put_Updates(value0: CPointer<*>?): Int = checkHresult(abiIUpdateDownloader_14(ptr, value0))
    fun put_Updates(value0: CValuesRef<*>?): Int = memScoped { put_Updates(value0?.getPointer(this)) }
    fun BeginDownload(onProgressChanged: CPointer<*>?, onCompleted: CPointer<*>?, state: CValue<windows.win32.system.variant.VARIANT>, retval: CPointer<*>?): Int = checkHresult(abiIUpdateDownloader_15(ptr, onProgressChanged, onCompleted, state, retval))
    fun BeginDownload(onProgressChanged: CValuesRef<*>?, onCompleted: CValuesRef<*>?, state: CValue<windows.win32.system.variant.VARIANT>, retval: CValuesRef<*>?): Int = memScoped { BeginDownload(onProgressChanged?.getPointer(this), onCompleted?.getPointer(this), state, retval?.getPointer(this)) }
    fun Download(retval: CPointer<*>?): Int = checkHresult(abiIUpdateDownloader_16(ptr, retval))
    fun Download(retval: CValuesRef<*>?): Int = memScoped { Download(retval?.getPointer(this)) }
    fun EndDownload(value0: CPointer<*>?, retval: CPointer<*>?): Int = checkHresult(abiIUpdateDownloader_17(ptr, value0, retval))
    fun EndDownload(value0: CValuesRef<*>?, retval: CValuesRef<*>?): Int = memScoped { EndDownload(value0?.getPointer(this), retval?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x68f1c6f9u, 0x7eccu, 0x4666u, 0xa464247fe12496c3uL)
    }
}

interface IUpdateDownloaderImpl : windows.win32.system.com.IDispatchImpl {
    fun get_ClientApplicationID(retval: COpaquePointer?): Int
    fun put_ClientApplicationID(value0: COpaquePointer?): Int
    fun get_IsForced(retval: COpaquePointer?): Int
    fun put_IsForced(value0: Short): Int
    fun get_Priority(retval: COpaquePointer?): Int
    fun put_Priority(value0: Int): Int
    fun get_Updates(retval: COpaquePointer?): Int
    fun put_Updates(value0: COpaquePointer?): Int
    fun Download(retval: COpaquePointer?): Int
    fun EndDownload(value0: COpaquePointer?, retval: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x68f1c6f9u, 0x7eccu, 0x4666u, 0xa464247fe12496c3uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x68f1c6f9u, 0x7eccu, 0x4666u, 0xa464247fe12496c3uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateDownloaderImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IUpdateDownloaderImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IUpdateDownloaderImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IUpdateDownloaderImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateDownloaderImpl).get_ClientApplicationID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateDownloaderImpl).put_ClientApplicationID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateDownloaderImpl).get_IsForced(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IUpdateDownloaderImpl).put_IsForced(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateDownloaderImpl).get_Priority(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IUpdateDownloaderImpl).put_Priority(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateDownloaderImpl).get_Updates(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateDownloaderImpl).put_Updates(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateDownloaderImpl).Download(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUpdateDownloaderImpl).EndDownload(a0, a1) } },
            ))
        }
    }
}

private fun abiIUpdateDownloaderEx_18(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?, a3: CValue<windows.win32.system.variant.VARIANT>, a4: CPointer<*>?): Int = memScoped { method(self, 18).toCPointer<CFunction<(Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2), byValue(a3.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a4)) }

private fun abiIUpdateDownloaderEx_19(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

open class IUpdateDownloaderEx(ptr: COpaquePointer) : IUpdateDownloader(ptr) {
    fun BeginDownload2(downloadType: Int, onProgressChanged: CPointer<*>?, onCompleted: CPointer<*>?, state: CValue<windows.win32.system.variant.VARIANT>, retval: CPointer<*>?): Int = checkHresult(abiIUpdateDownloaderEx_18(ptr, downloadType, onProgressChanged, onCompleted, state, retval))
    fun BeginDownload2(downloadType: Int, onProgressChanged: CValuesRef<*>?, onCompleted: CValuesRef<*>?, state: CValue<windows.win32.system.variant.VARIANT>, retval: CValuesRef<*>?): Int = memScoped { BeginDownload2(downloadType, onProgressChanged?.getPointer(this), onCompleted?.getPointer(this), state, retval?.getPointer(this)) }
    fun Download2(downloadType: Int, retval: CPointer<*>?): Int = checkHresult(abiIUpdateDownloaderEx_19(ptr, downloadType, retval))
    fun Download2(downloadType: Int, retval: CValuesRef<*>?): Int = memScoped { Download2(downloadType, retval?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x94726306u, 0xf12au, 0x482au, 0xa774fb4f870d98c0uL)
    }
}

interface IUpdateDownloaderExImpl : IUpdateDownloaderImpl {
    fun Download2(downloadType: Int, retval: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x94726306u, 0xf12au, 0x482au, 0xa774fb4f870d98c0uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x94726306u, 0xf12au, 0x482au, 0xa774fb4f870d98c0uL), guidOf(0x68f1c6f9u, 0x7eccu, 0x4666u, 0xa464247fe12496c3uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateDownloaderExImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IUpdateDownloaderExImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IUpdateDownloaderExImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IUpdateDownloaderExImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateDownloaderExImpl).get_ClientApplicationID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateDownloaderExImpl).put_ClientApplicationID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateDownloaderExImpl).get_IsForced(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IUpdateDownloaderExImpl).put_IsForced(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateDownloaderExImpl).get_Priority(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IUpdateDownloaderExImpl).put_Priority(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateDownloaderExImpl).get_Updates(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateDownloaderExImpl).put_Updates(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateDownloaderExImpl).Download(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUpdateDownloaderExImpl).EndDownload(a0, a1) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IUpdateDownloaderExImpl).Download2(a0, a1) } },
            ))
        }
    }
}

private fun abiIUpdateEx_60(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 60).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIUpdateEx_61(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 61).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IUpdateEx(ptr: COpaquePointer) : IUpdate5(ptr) {
    fun get_ExtendedStaticProperty(propertyName: CPointer<*>?, retval: CPointer<*>?): Int = checkHresult(abiIUpdateEx_60(ptr, propertyName, retval))
    fun get_ExtendedStaticProperty(propertyName: CValuesRef<*>?, retval: CValuesRef<*>?): Int = memScoped { get_ExtendedStaticProperty(propertyName?.getPointer(this), retval?.getPointer(this)) }
    fun EvaluateExtendedDynamicProperty(propertyName: CPointer<*>?, retval: CPointer<*>?): Int = checkHresult(abiIUpdateEx_61(ptr, propertyName, retval))
    fun EvaluateExtendedDynamicProperty(propertyName: CValuesRef<*>?, retval: CValuesRef<*>?): Int = memScoped { EvaluateExtendedDynamicProperty(propertyName?.getPointer(this), retval?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x769355a3u, 0xc5a0u, 0x497cu, 0xa606560a36d2121cuL)
    }
}

interface IUpdateExImpl : IUpdate5Impl {
    fun get_ExtendedStaticProperty(propertyName: COpaquePointer?, retval: COpaquePointer?): Int
    fun EvaluateExtendedDynamicProperty(propertyName: COpaquePointer?, retval: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x769355a3u, 0xc5a0u, 0x497cu, 0xa606560a36d2121cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x769355a3u, 0xc5a0u, 0x497cu, 0xa606560a36d2121cuL), guidOf(0xc1c2f21au, 0xd2f4u, 0x4902u, 0xb5c68a081c19a890uL), guidOf(0x27e94b0du, 0x5139u, 0x49a2u, 0x9a6193522dc54652uL), guidOf(0x112eda6bu, 0x95b3u, 0x476fu, 0x9d90aee82c6b8181uL), guidOf(0x144fe9b0u, 0xd23du, 0x4a8bu, 0x8634fb4457533b7auL), guidOf(0x6a92b07au, 0xd821u, 0x4682u, 0xb4235c805022cc4duL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateExImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IUpdateExImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IUpdateExImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IUpdateExImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateExImpl).get_Title(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateExImpl).get_AutoSelectOnWebSites(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateExImpl).get_BundledUpdates(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateExImpl).get_CanRequireSource(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateExImpl).get_Categories(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateExImpl).get_Deadline(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateExImpl).get_DeltaCompressedContentAvailable(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateExImpl).get_DeltaCompressedContentPreferred(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateExImpl).get_Description(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateExImpl).get_EulaAccepted(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateExImpl).get_EulaText(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateExImpl).get_HandlerID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateExImpl).get_Identity(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateExImpl).get_Image(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateExImpl).get_InstallationBehavior(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateExImpl).get_IsBeta(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateExImpl).get_IsDownloaded(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateExImpl).get_IsHidden(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IUpdateExImpl).put_IsHidden(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateExImpl).get_IsInstalled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateExImpl).get_IsMandatory(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateExImpl).get_IsUninstallable(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateExImpl).get_Languages(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateExImpl).get_LastDeploymentChangeTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateExImpl).get_MaxDownloadSize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateExImpl).get_MinDownloadSize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateExImpl).get_MoreInfoUrls(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateExImpl).get_MsrcSeverity(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateExImpl).get_RecommendedCpuSpeed(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateExImpl).get_RecommendedHardDiskSpace(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateExImpl).get_RecommendedMemory(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateExImpl).get_ReleaseNotes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateExImpl).get_SecurityBulletinIDs(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateExImpl).get_SupersededUpdateIDs(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateExImpl).get_SupportUrl(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateExImpl).get_Type(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateExImpl).get_UninstallationNotes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateExImpl).get_UninstallationBehavior(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateExImpl).get_UninstallationSteps(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateExImpl).get_KBArticleIDs(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IUpdateExImpl).AcceptEula() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateExImpl).get_DeploymentAction(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Short -> implemented(self) { (it as IUpdateExImpl).CopyFromCache(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateExImpl).get_DownloadPriority(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateExImpl).get_DownloadContents(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateExImpl).get_RebootRequired(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateExImpl).get_IsPresent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateExImpl).get_CveIDs(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateExImpl).CopyToCache(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateExImpl).get_BrowseOnly(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateExImpl).get_PerUser(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateExImpl).get_AutoSelection(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateExImpl).get_AutoDownload(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUpdateExImpl).get_ExtendedStaticProperty(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUpdateExImpl).EvaluateExtendedDynamicProperty(a0, a1) } },
            ))
        }
    }
}

private fun abiIUpdateException_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdateException_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdateException_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IUpdateException(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Message(retval: CPointer<*>?): Int = checkHresult(abiIUpdateException_7(ptr, retval))
    fun get_Message(retval: CValuesRef<*>?): Int = memScoped { get_Message(retval?.getPointer(this)) }
    fun get_HResult(retval: CPointer<*>?): Int = checkHresult(abiIUpdateException_8(ptr, retval))
    fun get_HResult(retval: CValuesRef<*>?): Int = memScoped { get_HResult(retval?.getPointer(this)) }
    fun get_Context(retval: CPointer<*>?): Int = checkHresult(abiIUpdateException_9(ptr, retval))
    fun get_Context(retval: CValuesRef<*>?): Int = memScoped { get_Context(retval?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa376dd5eu, 0x9d4u, 0x427fu, 0xaf7cfed5b6e1c1d6uL)
    }
}

interface IUpdateExceptionImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Message(retval: COpaquePointer?): Int
    fun get_HResult(retval: COpaquePointer?): Int
    fun get_Context(retval: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa376dd5eu, 0x9d4u, 0x427fu, 0xaf7cfed5b6e1c1d6uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa376dd5eu, 0x9d4u, 0x427fu, 0xaf7cfed5b6e1c1d6uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateExceptionImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IUpdateExceptionImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IUpdateExceptionImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IUpdateExceptionImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateExceptionImpl).get_Message(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateExceptionImpl).get_HResult(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateExceptionImpl).get_Context(a0) } },
            ))
        }
    }
}

private fun abiIUpdateExceptionCollection_7(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIUpdateExceptionCollection_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdateExceptionCollection_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IUpdateExceptionCollection(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Item(index: Int, retval: CPointer<*>?): Int = checkHresult(abiIUpdateExceptionCollection_7(ptr, index, retval))
    fun get_Item(index: Int, retval: CValuesRef<*>?): Int = memScoped { get_Item(index, retval?.getPointer(this)) }
    fun get__NewEnum(retval: CPointer<*>?): Int = checkHresult(abiIUpdateExceptionCollection_8(ptr, retval))
    fun get__NewEnum(retval: CValuesRef<*>?): Int = memScoped { get__NewEnum(retval?.getPointer(this)) }
    fun get_Count(retval: CPointer<*>?): Int = checkHresult(abiIUpdateExceptionCollection_9(ptr, retval))
    fun get_Count(retval: CValuesRef<*>?): Int = memScoped { get_Count(retval?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x503626a3u, 0x8e14u, 0x4729u, 0x93550fe664bd2321uL)
    }
}

interface IUpdateExceptionCollectionImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Item(index: Int, retval: COpaquePointer?): Int
    fun get__NewEnum(retval: COpaquePointer?): Int
    fun get_Count(retval: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x503626a3u, 0x8e14u, 0x4729u, 0x93550fe664bd2321uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x503626a3u, 0x8e14u, 0x4729u, 0x93550fe664bd2321uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateExceptionCollectionImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IUpdateExceptionCollectionImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IUpdateExceptionCollectionImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IUpdateExceptionCollectionImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IUpdateExceptionCollectionImpl).get_Item(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateExceptionCollectionImpl).get__NewEnum(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateExceptionCollectionImpl).get_Count(a0) } },
            ))
        }
    }
}

private fun abiIUpdateHistoryEntry_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdateHistoryEntry_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdateHistoryEntry_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdateHistoryEntry_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdateHistoryEntry_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdateHistoryEntry_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdateHistoryEntry_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdateHistoryEntry_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdateHistoryEntry_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdateHistoryEntry_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdateHistoryEntry_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdateHistoryEntry_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdateHistoryEntry_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdateHistoryEntry_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IUpdateHistoryEntry(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Operation(retval: CPointer<*>?): Int = checkHresult(abiIUpdateHistoryEntry_7(ptr, retval))
    fun get_Operation(retval: CValuesRef<*>?): Int = memScoped { get_Operation(retval?.getPointer(this)) }
    fun get_ResultCode(retval: CPointer<*>?): Int = checkHresult(abiIUpdateHistoryEntry_8(ptr, retval))
    fun get_ResultCode(retval: CValuesRef<*>?): Int = memScoped { get_ResultCode(retval?.getPointer(this)) }
    fun get_HResult(retval: CPointer<*>?): Int = checkHresult(abiIUpdateHistoryEntry_9(ptr, retval))
    fun get_HResult(retval: CValuesRef<*>?): Int = memScoped { get_HResult(retval?.getPointer(this)) }
    fun get_Date(retval: CPointer<*>?): Int = checkHresult(abiIUpdateHistoryEntry_10(ptr, retval))
    fun get_Date(retval: CValuesRef<*>?): Int = memScoped { get_Date(retval?.getPointer(this)) }
    fun get_UpdateIdentity(retval: CPointer<*>?): Int = checkHresult(abiIUpdateHistoryEntry_11(ptr, retval))
    fun get_UpdateIdentity(retval: CValuesRef<*>?): Int = memScoped { get_UpdateIdentity(retval?.getPointer(this)) }
    fun get_Title(retval: CPointer<*>?): Int = checkHresult(abiIUpdateHistoryEntry_12(ptr, retval))
    fun get_Title(retval: CValuesRef<*>?): Int = memScoped { get_Title(retval?.getPointer(this)) }
    fun get_Description(retval: CPointer<*>?): Int = checkHresult(abiIUpdateHistoryEntry_13(ptr, retval))
    fun get_Description(retval: CValuesRef<*>?): Int = memScoped { get_Description(retval?.getPointer(this)) }
    fun get_UnmappedResultCode(retval: CPointer<*>?): Int = checkHresult(abiIUpdateHistoryEntry_14(ptr, retval))
    fun get_UnmappedResultCode(retval: CValuesRef<*>?): Int = memScoped { get_UnmappedResultCode(retval?.getPointer(this)) }
    fun get_ClientApplicationID(retval: CPointer<*>?): Int = checkHresult(abiIUpdateHistoryEntry_15(ptr, retval))
    fun get_ClientApplicationID(retval: CValuesRef<*>?): Int = memScoped { get_ClientApplicationID(retval?.getPointer(this)) }
    fun get_ServerSelection(retval: CPointer<*>?): Int = checkHresult(abiIUpdateHistoryEntry_16(ptr, retval))
    fun get_ServerSelection(retval: CValuesRef<*>?): Int = memScoped { get_ServerSelection(retval?.getPointer(this)) }
    fun get_ServiceID(retval: CPointer<*>?): Int = checkHresult(abiIUpdateHistoryEntry_17(ptr, retval))
    fun get_ServiceID(retval: CValuesRef<*>?): Int = memScoped { get_ServiceID(retval?.getPointer(this)) }
    fun get_UninstallationSteps(retval: CPointer<*>?): Int = checkHresult(abiIUpdateHistoryEntry_18(ptr, retval))
    fun get_UninstallationSteps(retval: CValuesRef<*>?): Int = memScoped { get_UninstallationSteps(retval?.getPointer(this)) }
    fun get_UninstallationNotes(retval: CPointer<*>?): Int = checkHresult(abiIUpdateHistoryEntry_19(ptr, retval))
    fun get_UninstallationNotes(retval: CValuesRef<*>?): Int = memScoped { get_UninstallationNotes(retval?.getPointer(this)) }
    fun get_SupportUrl(retval: CPointer<*>?): Int = checkHresult(abiIUpdateHistoryEntry_20(ptr, retval))
    fun get_SupportUrl(retval: CValuesRef<*>?): Int = memScoped { get_SupportUrl(retval?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbe56a644u, 0xaf0eu, 0x4e0eu, 0xa311c1d8e695cbffuL)
    }
}

interface IUpdateHistoryEntryImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Operation(retval: COpaquePointer?): Int
    fun get_ResultCode(retval: COpaquePointer?): Int
    fun get_HResult(retval: COpaquePointer?): Int
    fun get_Date(retval: COpaquePointer?): Int
    fun get_UpdateIdentity(retval: COpaquePointer?): Int
    fun get_Title(retval: COpaquePointer?): Int
    fun get_Description(retval: COpaquePointer?): Int
    fun get_UnmappedResultCode(retval: COpaquePointer?): Int
    fun get_ClientApplicationID(retval: COpaquePointer?): Int
    fun get_ServerSelection(retval: COpaquePointer?): Int
    fun get_ServiceID(retval: COpaquePointer?): Int
    fun get_UninstallationSteps(retval: COpaquePointer?): Int
    fun get_UninstallationNotes(retval: COpaquePointer?): Int
    fun get_SupportUrl(retval: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbe56a644u, 0xaf0eu, 0x4e0eu, 0xa311c1d8e695cbffuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xbe56a644u, 0xaf0eu, 0x4e0eu, 0xa311c1d8e695cbffuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateHistoryEntryImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IUpdateHistoryEntryImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IUpdateHistoryEntryImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IUpdateHistoryEntryImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateHistoryEntryImpl).get_Operation(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateHistoryEntryImpl).get_ResultCode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateHistoryEntryImpl).get_HResult(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateHistoryEntryImpl).get_Date(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateHistoryEntryImpl).get_UpdateIdentity(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateHistoryEntryImpl).get_Title(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateHistoryEntryImpl).get_Description(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateHistoryEntryImpl).get_UnmappedResultCode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateHistoryEntryImpl).get_ClientApplicationID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateHistoryEntryImpl).get_ServerSelection(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateHistoryEntryImpl).get_ServiceID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateHistoryEntryImpl).get_UninstallationSteps(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateHistoryEntryImpl).get_UninstallationNotes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateHistoryEntryImpl).get_SupportUrl(a0) } },
            ))
        }
    }
}

private fun abiIUpdateHistoryEntry2_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IUpdateHistoryEntry2(ptr: COpaquePointer) : IUpdateHistoryEntry(ptr) {
    fun get_Categories(retval: CPointer<*>?): Int = checkHresult(abiIUpdateHistoryEntry2_21(ptr, retval))
    fun get_Categories(retval: CValuesRef<*>?): Int = memScoped { get_Categories(retval?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc2bfb780u, 0x4539u, 0x4132u, 0xab8c0a8772013ab6uL)
    }
}

interface IUpdateHistoryEntry2Impl : IUpdateHistoryEntryImpl {
    fun get_Categories(retval: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc2bfb780u, 0x4539u, 0x4132u, 0xab8c0a8772013ab6uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc2bfb780u, 0x4539u, 0x4132u, 0xab8c0a8772013ab6uL), guidOf(0xbe56a644u, 0xaf0eu, 0x4e0eu, 0xa311c1d8e695cbffuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateHistoryEntry2Impl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IUpdateHistoryEntry2Impl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IUpdateHistoryEntry2Impl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IUpdateHistoryEntry2Impl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateHistoryEntry2Impl).get_Operation(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateHistoryEntry2Impl).get_ResultCode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateHistoryEntry2Impl).get_HResult(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateHistoryEntry2Impl).get_Date(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateHistoryEntry2Impl).get_UpdateIdentity(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateHistoryEntry2Impl).get_Title(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateHistoryEntry2Impl).get_Description(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateHistoryEntry2Impl).get_UnmappedResultCode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateHistoryEntry2Impl).get_ClientApplicationID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateHistoryEntry2Impl).get_ServerSelection(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateHistoryEntry2Impl).get_ServiceID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateHistoryEntry2Impl).get_UninstallationSteps(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateHistoryEntry2Impl).get_UninstallationNotes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateHistoryEntry2Impl).get_SupportUrl(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateHistoryEntry2Impl).get_Categories(a0) } },
            ))
        }
    }
}

private fun abiIUpdateHistoryEntryCollection_7(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIUpdateHistoryEntryCollection_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdateHistoryEntryCollection_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IUpdateHistoryEntryCollection(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Item(index: Int, retval: CPointer<*>?): Int = checkHresult(abiIUpdateHistoryEntryCollection_7(ptr, index, retval))
    fun get_Item(index: Int, retval: CValuesRef<*>?): Int = memScoped { get_Item(index, retval?.getPointer(this)) }
    fun get__NewEnum(retval: CPointer<*>?): Int = checkHresult(abiIUpdateHistoryEntryCollection_8(ptr, retval))
    fun get__NewEnum(retval: CValuesRef<*>?): Int = memScoped { get__NewEnum(retval?.getPointer(this)) }
    fun get_Count(retval: CPointer<*>?): Int = checkHresult(abiIUpdateHistoryEntryCollection_9(ptr, retval))
    fun get_Count(retval: CValuesRef<*>?): Int = memScoped { get_Count(retval?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa7f04f3cu, 0xa290u, 0x435bu, 0xaadfa116c3357a5cuL)
    }
}

interface IUpdateHistoryEntryCollectionImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Item(index: Int, retval: COpaquePointer?): Int
    fun get__NewEnum(retval: COpaquePointer?): Int
    fun get_Count(retval: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa7f04f3cu, 0xa290u, 0x435bu, 0xaadfa116c3357a5cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa7f04f3cu, 0xa290u, 0x435bu, 0xaadfa116c3357a5cuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateHistoryEntryCollectionImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IUpdateHistoryEntryCollectionImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IUpdateHistoryEntryCollectionImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IUpdateHistoryEntryCollectionImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IUpdateHistoryEntryCollectionImpl).get_Item(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateHistoryEntryCollectionImpl).get__NewEnum(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateHistoryEntryCollectionImpl).get_Count(a0) } },
            ))
        }
    }
}

private fun abiIUpdateIdentity_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdateIdentity_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IUpdateIdentity(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_RevisionNumber(retval: CPointer<*>?): Int = checkHresult(abiIUpdateIdentity_7(ptr, retval))
    fun get_RevisionNumber(retval: CValuesRef<*>?): Int = memScoped { get_RevisionNumber(retval?.getPointer(this)) }
    fun get_UpdateID(retval: CPointer<*>?): Int = checkHresult(abiIUpdateIdentity_8(ptr, retval))
    fun get_UpdateID(retval: CValuesRef<*>?): Int = memScoped { get_UpdateID(retval?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x46297823u, 0x9940u, 0x4c09u, 0xaed9cd3ea6d05968uL)
    }
}

interface IUpdateIdentityImpl : windows.win32.system.com.IDispatchImpl {
    fun get_RevisionNumber(retval: COpaquePointer?): Int
    fun get_UpdateID(retval: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x46297823u, 0x9940u, 0x4c09u, 0xaed9cd3ea6d05968uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x46297823u, 0x9940u, 0x4c09u, 0xaed9cd3ea6d05968uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateIdentityImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IUpdateIdentityImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IUpdateIdentityImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IUpdateIdentityImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateIdentityImpl).get_RevisionNumber(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateIdentityImpl).get_UpdateID(a0) } },
            ))
        }
    }
}

private fun abiIUpdateInstallationResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdateInstallationResult_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdateInstallationResult_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IUpdateInstallationResult(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_HResult(retval: CPointer<*>?): Int = checkHresult(abiIUpdateInstallationResult_7(ptr, retval))
    fun get_HResult(retval: CValuesRef<*>?): Int = memScoped { get_HResult(retval?.getPointer(this)) }
    fun get_RebootRequired(retval: CPointer<*>?): Int = checkHresult(abiIUpdateInstallationResult_8(ptr, retval))
    fun get_RebootRequired(retval: CValuesRef<*>?): Int = memScoped { get_RebootRequired(retval?.getPointer(this)) }
    fun get_ResultCode(retval: CPointer<*>?): Int = checkHresult(abiIUpdateInstallationResult_9(ptr, retval))
    fun get_ResultCode(retval: CValuesRef<*>?): Int = memScoped { get_ResultCode(retval?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd940f0f8u, 0x3cbbu, 0x4fd0u, 0x993f471e7f2328aduL)
    }
}

interface IUpdateInstallationResultImpl : windows.win32.system.com.IDispatchImpl {
    fun get_HResult(retval: COpaquePointer?): Int
    fun get_RebootRequired(retval: COpaquePointer?): Int
    fun get_ResultCode(retval: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd940f0f8u, 0x3cbbu, 0x4fd0u, 0x993f471e7f2328aduL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd940f0f8u, 0x3cbbu, 0x4fd0u, 0x993f471e7f2328aduL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateInstallationResultImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IUpdateInstallationResultImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IUpdateInstallationResultImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IUpdateInstallationResultImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateInstallationResultImpl).get_HResult(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateInstallationResultImpl).get_RebootRequired(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateInstallationResultImpl).get_ResultCode(a0) } },
            ))
        }
    }
}

private fun abiIUpdateInstaller_7_65920(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdateInstaller_8_65921(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdateInstaller_9_65922(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdateInstaller_10(self: COpaquePointer?, a0: Short): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIUpdateInstaller_11_65924(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdateInstaller_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdateInstaller_13_65926(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdateInstaller_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdateInstaller_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdateInstaller_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdateInstaller_17(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CValue<windows.win32.system.variant.VARIANT>, a3: CPointer<*>?): Int = memScoped { method(self, 17).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), byValue(a2.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a3)) }

private fun abiIUpdateInstaller_18(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CValue<windows.win32.system.variant.VARIANT>, a3: CPointer<*>?): Int = memScoped { method(self, 18).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), byValue(a2.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a3)) }

private fun abiIUpdateInstaller_19(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIUpdateInstaller_20(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIUpdateInstaller_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdateInstaller_22(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIUpdateInstaller_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdateInstaller_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdateInstaller_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdateInstaller_26(self: COpaquePointer?, a0: Short): Int = method(self, 26).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIUpdateInstaller_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IUpdateInstaller(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_ClientApplicationID(retval: CPointer<*>?): Int = checkHresult(abiIUpdateInstaller_7_65920(ptr, retval))
    fun get_ClientApplicationID(retval: CValuesRef<*>?): Int = memScoped { get_ClientApplicationID(retval?.getPointer(this)) }
    fun put_ClientApplicationID(value0: CPointer<*>?): Int = checkHresult(abiIUpdateInstaller_8_65921(ptr, value0))
    fun put_ClientApplicationID(value0: CValuesRef<*>?): Int = memScoped { put_ClientApplicationID(value0?.getPointer(this)) }
    fun get_IsForced(retval: CPointer<*>?): Int = checkHresult(abiIUpdateInstaller_9_65922(ptr, retval))
    fun get_IsForced(retval: CValuesRef<*>?): Int = memScoped { get_IsForced(retval?.getPointer(this)) }
    fun put_IsForced(value0: Short): Int = checkHresult(abiIUpdateInstaller_10(ptr, value0))
    fun get_ParentHwnd(retval: CPointer<*>?): Int = checkHresult(abiIUpdateInstaller_11_65924(ptr, retval))
    fun get_ParentHwnd(retval: CValuesRef<*>?): Int = memScoped { get_ParentHwnd(retval?.getPointer(this)) }
    fun put_ParentHwnd(value0: CPointer<*>?): Int = checkHresult(abiIUpdateInstaller_12(ptr, value0))
    fun put_ParentHwnd(value0: CValuesRef<*>?): Int = memScoped { put_ParentHwnd(value0?.getPointer(this)) }
    fun put_ParentWindow(value0: CPointer<*>?): Int = checkHresult(abiIUpdateInstaller_13_65926(ptr, value0))
    fun put_ParentWindow(value0: CValuesRef<*>?): Int = memScoped { put_ParentWindow(value0?.getPointer(this)) }
    fun get_ParentWindow(retval: CPointer<*>?): Int = checkHresult(abiIUpdateInstaller_14(ptr, retval))
    fun get_ParentWindow(retval: CValuesRef<*>?): Int = memScoped { get_ParentWindow(retval?.getPointer(this)) }
    fun get_Updates(retval: CPointer<*>?): Int = checkHresult(abiIUpdateInstaller_15(ptr, retval))
    fun get_Updates(retval: CValuesRef<*>?): Int = memScoped { get_Updates(retval?.getPointer(this)) }
    fun put_Updates(value0: CPointer<*>?): Int = checkHresult(abiIUpdateInstaller_16(ptr, value0))
    fun put_Updates(value0: CValuesRef<*>?): Int = memScoped { put_Updates(value0?.getPointer(this)) }
    fun BeginInstall(onProgressChanged: CPointer<*>?, onCompleted: CPointer<*>?, state: CValue<windows.win32.system.variant.VARIANT>, retval: CPointer<*>?): Int = checkHresult(abiIUpdateInstaller_17(ptr, onProgressChanged, onCompleted, state, retval))
    fun BeginInstall(onProgressChanged: CValuesRef<*>?, onCompleted: CValuesRef<*>?, state: CValue<windows.win32.system.variant.VARIANT>, retval: CValuesRef<*>?): Int = memScoped { BeginInstall(onProgressChanged?.getPointer(this), onCompleted?.getPointer(this), state, retval?.getPointer(this)) }
    fun BeginUninstall(onProgressChanged: CPointer<*>?, onCompleted: CPointer<*>?, state: CValue<windows.win32.system.variant.VARIANT>, retval: CPointer<*>?): Int = checkHresult(abiIUpdateInstaller_18(ptr, onProgressChanged, onCompleted, state, retval))
    fun BeginUninstall(onProgressChanged: CValuesRef<*>?, onCompleted: CValuesRef<*>?, state: CValue<windows.win32.system.variant.VARIANT>, retval: CValuesRef<*>?): Int = memScoped { BeginUninstall(onProgressChanged?.getPointer(this), onCompleted?.getPointer(this), state, retval?.getPointer(this)) }
    fun EndInstall(value0: CPointer<*>?, retval: CPointer<*>?): Int = checkHresult(abiIUpdateInstaller_19(ptr, value0, retval))
    fun EndInstall(value0: CValuesRef<*>?, retval: CValuesRef<*>?): Int = memScoped { EndInstall(value0?.getPointer(this), retval?.getPointer(this)) }
    fun EndUninstall(value0: CPointer<*>?, retval: CPointer<*>?): Int = checkHresult(abiIUpdateInstaller_20(ptr, value0, retval))
    fun EndUninstall(value0: CValuesRef<*>?, retval: CValuesRef<*>?): Int = memScoped { EndUninstall(value0?.getPointer(this), retval?.getPointer(this)) }
    fun Install(retval: CPointer<*>?): Int = checkHresult(abiIUpdateInstaller_21(ptr, retval))
    fun Install(retval: CValuesRef<*>?): Int = memScoped { Install(retval?.getPointer(this)) }
    fun RunWizard(dialogTitle: CPointer<*>?, retval: CPointer<*>?): Int = checkHresult(abiIUpdateInstaller_22(ptr, dialogTitle, retval))
    fun RunWizard(dialogTitle: CValuesRef<*>?, retval: CValuesRef<*>?): Int = memScoped { RunWizard(dialogTitle?.getPointer(this), retval?.getPointer(this)) }
    fun get_IsBusy(retval: CPointer<*>?): Int = checkHresult(abiIUpdateInstaller_23(ptr, retval))
    fun get_IsBusy(retval: CValuesRef<*>?): Int = memScoped { get_IsBusy(retval?.getPointer(this)) }
    fun Uninstall(retval: CPointer<*>?): Int = checkHresult(abiIUpdateInstaller_24(ptr, retval))
    fun Uninstall(retval: CValuesRef<*>?): Int = memScoped { Uninstall(retval?.getPointer(this)) }
    fun get_AllowSourcePrompts(retval: CPointer<*>?): Int = checkHresult(abiIUpdateInstaller_25(ptr, retval))
    fun get_AllowSourcePrompts(retval: CValuesRef<*>?): Int = memScoped { get_AllowSourcePrompts(retval?.getPointer(this)) }
    fun put_AllowSourcePrompts(value0: Short): Int = checkHresult(abiIUpdateInstaller_26(ptr, value0))
    fun get_RebootRequiredBeforeInstallation(retval: CPointer<*>?): Int = checkHresult(abiIUpdateInstaller_27(ptr, retval))
    fun get_RebootRequiredBeforeInstallation(retval: CValuesRef<*>?): Int = memScoped { get_RebootRequiredBeforeInstallation(retval?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7b929c68u, 0xccdcu, 0x4226u, 0x96b18724600b54c2uL)
    }
}

interface IUpdateInstallerImpl : windows.win32.system.com.IDispatchImpl {
    fun get_ClientApplicationID(retval: COpaquePointer?): Int
    fun put_ClientApplicationID(value0: COpaquePointer?): Int
    fun get_IsForced(retval: COpaquePointer?): Int
    fun put_IsForced(value0: Short): Int
    fun get_ParentHwnd(retval: COpaquePointer?): Int
    fun put_ParentHwnd(value0: COpaquePointer?): Int
    fun put_ParentWindow(value0: COpaquePointer?): Int
    fun get_ParentWindow(retval: COpaquePointer?): Int
    fun get_Updates(retval: COpaquePointer?): Int
    fun put_Updates(value0: COpaquePointer?): Int
    fun EndInstall(value0: COpaquePointer?, retval: COpaquePointer?): Int
    fun EndUninstall(value0: COpaquePointer?, retval: COpaquePointer?): Int
    fun Install(retval: COpaquePointer?): Int
    fun RunWizard(dialogTitle: COpaquePointer?, retval: COpaquePointer?): Int
    fun get_IsBusy(retval: COpaquePointer?): Int
    fun Uninstall(retval: COpaquePointer?): Int
    fun get_AllowSourcePrompts(retval: COpaquePointer?): Int
    fun put_AllowSourcePrompts(value0: Short): Int
    fun get_RebootRequiredBeforeInstallation(retval: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7b929c68u, 0xccdcu, 0x4226u, 0x96b18724600b54c2uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x7b929c68u, 0xccdcu, 0x4226u, 0x96b18724600b54c2uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateInstallerImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IUpdateInstallerImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IUpdateInstallerImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IUpdateInstallerImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateInstallerImpl).get_ClientApplicationID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateInstallerImpl).put_ClientApplicationID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateInstallerImpl).get_IsForced(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IUpdateInstallerImpl).put_IsForced(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateInstallerImpl).get_ParentHwnd(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateInstallerImpl).put_ParentHwnd(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateInstallerImpl).put_ParentWindow(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateInstallerImpl).get_ParentWindow(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateInstallerImpl).get_Updates(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateInstallerImpl).put_Updates(a0) } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUpdateInstallerImpl).EndInstall(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUpdateInstallerImpl).EndUninstall(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateInstallerImpl).Install(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUpdateInstallerImpl).RunWizard(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateInstallerImpl).get_IsBusy(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateInstallerImpl).Uninstall(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateInstallerImpl).get_AllowSourcePrompts(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IUpdateInstallerImpl).put_AllowSourcePrompts(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateInstallerImpl).get_RebootRequiredBeforeInstallation(a0) } },
            ))
        }
    }
}

private fun abiIUpdateInstaller2_28(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdateInstaller2_29(self: COpaquePointer?, a0: Short): Int = method(self, 29).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class IUpdateInstaller2(ptr: COpaquePointer) : IUpdateInstaller(ptr) {
    fun get_ForceQuiet(retval: CPointer<*>?): Int = checkHresult(abiIUpdateInstaller2_28(ptr, retval))
    fun get_ForceQuiet(retval: CValuesRef<*>?): Int = memScoped { get_ForceQuiet(retval?.getPointer(this)) }
    fun put_ForceQuiet(value0: Short): Int = checkHresult(abiIUpdateInstaller2_29(ptr, value0))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3442d4feu, 0x224du, 0x4ceeu, 0x98cf30e0c4d229e6uL)
    }
}

interface IUpdateInstaller2Impl : IUpdateInstallerImpl {
    fun get_ForceQuiet(retval: COpaquePointer?): Int
    fun put_ForceQuiet(value0: Short): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3442d4feu, 0x224du, 0x4ceeu, 0x98cf30e0c4d229e6uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3442d4feu, 0x224du, 0x4ceeu, 0x98cf30e0c4d229e6uL), guidOf(0x7b929c68u, 0xccdcu, 0x4226u, 0x96b18724600b54c2uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateInstaller2Impl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IUpdateInstaller2Impl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IUpdateInstaller2Impl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IUpdateInstaller2Impl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateInstaller2Impl).get_ClientApplicationID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateInstaller2Impl).put_ClientApplicationID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateInstaller2Impl).get_IsForced(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IUpdateInstaller2Impl).put_IsForced(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateInstaller2Impl).get_ParentHwnd(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateInstaller2Impl).put_ParentHwnd(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateInstaller2Impl).put_ParentWindow(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateInstaller2Impl).get_ParentWindow(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateInstaller2Impl).get_Updates(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateInstaller2Impl).put_Updates(a0) } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUpdateInstaller2Impl).EndInstall(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUpdateInstaller2Impl).EndUninstall(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateInstaller2Impl).Install(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUpdateInstaller2Impl).RunWizard(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateInstaller2Impl).get_IsBusy(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateInstaller2Impl).Uninstall(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateInstaller2Impl).get_AllowSourcePrompts(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IUpdateInstaller2Impl).put_AllowSourcePrompts(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateInstaller2Impl).get_RebootRequiredBeforeInstallation(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateInstaller2Impl).get_ForceQuiet(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IUpdateInstaller2Impl).put_ForceQuiet(a0) } },
            ))
        }
    }
}

private fun abiIUpdateInstaller3_30(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdateInstaller3_31(self: COpaquePointer?, a0: Short): Int = method(self, 31).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class IUpdateInstaller3(ptr: COpaquePointer) : IUpdateInstaller2(ptr) {
    fun get_AttemptCloseAppsIfNecessary(retval: CPointer<*>?): Int = checkHresult(abiIUpdateInstaller3_30(ptr, retval))
    fun get_AttemptCloseAppsIfNecessary(retval: CValuesRef<*>?): Int = memScoped { get_AttemptCloseAppsIfNecessary(retval?.getPointer(this)) }
    fun put_AttemptCloseAppsIfNecessary(value0: Short): Int = checkHresult(abiIUpdateInstaller3_31(ptr, value0))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x16d11c35u, 0x99au, 0x48d0u, 0x83385fae64047f8euL)
    }
}

interface IUpdateInstaller3Impl : IUpdateInstaller2Impl {
    fun get_AttemptCloseAppsIfNecessary(retval: COpaquePointer?): Int
    fun put_AttemptCloseAppsIfNecessary(value0: Short): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x16d11c35u, 0x99au, 0x48d0u, 0x83385fae64047f8euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x16d11c35u, 0x99au, 0x48d0u, 0x83385fae64047f8euL), guidOf(0x3442d4feu, 0x224du, 0x4ceeu, 0x98cf30e0c4d229e6uL), guidOf(0x7b929c68u, 0xccdcu, 0x4226u, 0x96b18724600b54c2uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateInstaller3Impl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IUpdateInstaller3Impl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IUpdateInstaller3Impl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IUpdateInstaller3Impl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateInstaller3Impl).get_ClientApplicationID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateInstaller3Impl).put_ClientApplicationID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateInstaller3Impl).get_IsForced(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IUpdateInstaller3Impl).put_IsForced(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateInstaller3Impl).get_ParentHwnd(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateInstaller3Impl).put_ParentHwnd(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateInstaller3Impl).put_ParentWindow(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateInstaller3Impl).get_ParentWindow(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateInstaller3Impl).get_Updates(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateInstaller3Impl).put_Updates(a0) } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUpdateInstaller3Impl).EndInstall(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUpdateInstaller3Impl).EndUninstall(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateInstaller3Impl).Install(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUpdateInstaller3Impl).RunWizard(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateInstaller3Impl).get_IsBusy(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateInstaller3Impl).Uninstall(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateInstaller3Impl).get_AllowSourcePrompts(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IUpdateInstaller3Impl).put_AllowSourcePrompts(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateInstaller3Impl).get_RebootRequiredBeforeInstallation(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateInstaller3Impl).get_ForceQuiet(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IUpdateInstaller3Impl).put_ForceQuiet(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateInstaller3Impl).get_AttemptCloseAppsIfNecessary(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IUpdateInstaller3Impl).put_AttemptCloseAppsIfNecessary(a0) } },
            ))
        }
    }
}

private fun abiIUpdateInstaller4_32(self: COpaquePointer?, a0: UInt): Int = method(self, 32).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class IUpdateInstaller4(ptr: COpaquePointer) : IUpdateInstaller3(ptr) {
    fun Commit(dwFlags: UInt): Int = checkHresult(abiIUpdateInstaller4_32(ptr, dwFlags))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xef8208eau, 0x2304u, 0x492du, 0x910923813b0958e1uL)
    }
}

interface IUpdateInstaller4Impl : IUpdateInstaller3Impl {
    fun Commit(dwFlags: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xef8208eau, 0x2304u, 0x492du, 0x910923813b0958e1uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xef8208eau, 0x2304u, 0x492du, 0x910923813b0958e1uL), guidOf(0x16d11c35u, 0x99au, 0x48d0u, 0x83385fae64047f8euL), guidOf(0x3442d4feu, 0x224du, 0x4ceeu, 0x98cf30e0c4d229e6uL), guidOf(0x7b929c68u, 0xccdcu, 0x4226u, 0x96b18724600b54c2uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateInstaller4Impl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IUpdateInstaller4Impl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IUpdateInstaller4Impl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IUpdateInstaller4Impl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateInstaller4Impl).get_ClientApplicationID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateInstaller4Impl).put_ClientApplicationID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateInstaller4Impl).get_IsForced(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IUpdateInstaller4Impl).put_IsForced(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateInstaller4Impl).get_ParentHwnd(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateInstaller4Impl).put_ParentHwnd(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateInstaller4Impl).put_ParentWindow(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateInstaller4Impl).get_ParentWindow(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateInstaller4Impl).get_Updates(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateInstaller4Impl).put_Updates(a0) } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUpdateInstaller4Impl).EndInstall(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUpdateInstaller4Impl).EndUninstall(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateInstaller4Impl).Install(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUpdateInstaller4Impl).RunWizard(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateInstaller4Impl).get_IsBusy(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateInstaller4Impl).Uninstall(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateInstaller4Impl).get_AllowSourcePrompts(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IUpdateInstaller4Impl).put_AllowSourcePrompts(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateInstaller4Impl).get_RebootRequiredBeforeInstallation(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateInstaller4Impl).get_ForceQuiet(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IUpdateInstaller4Impl).put_ForceQuiet(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateInstaller4Impl).get_AttemptCloseAppsIfNecessary(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IUpdateInstaller4Impl).put_AttemptCloseAppsIfNecessary(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IUpdateInstaller4Impl).Commit(a0) } },
            ))
        }
    }
}

private fun abiIUpdateLockdown_3(self: COpaquePointer?, a0: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class IUpdateLockdown(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun LockDown(flags: Int): Int = checkHresult(abiIUpdateLockdown_3(ptr, flags))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa976c28du, 0x75a1u, 0x42aau, 0x94ae8af8b872089auL)
    }
}

interface IUpdateLockdownImpl {
    fun LockDown(flags: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa976c28du, 0x75a1u, 0x42aau, 0x94ae8af8b872089auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa976c28du, 0x75a1u, 0x42aau, 0x94ae8af8b872089auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IUpdateLockdownImpl).LockDown(a0) } },
            ))
        }
    }
}

private fun abiIUpdateSearcher_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdateSearcher_8(self: COpaquePointer?, a0: Short): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIUpdateSearcher_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdateSearcher_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdateSearcher_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdateSearcher_12(self: COpaquePointer?, a0: Short): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIUpdateSearcher_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdateSearcher_14(self: COpaquePointer?, a0: Int): Int = method(self, 14).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIUpdateSearcher_15(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CValue<windows.win32.system.variant.VARIANT>, a3: CPointer<*>?): Int = memScoped { method(self, 15).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), byValue(a2.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a3)) }

private fun abiIUpdateSearcher_16(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIUpdateSearcher_17(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIUpdateSearcher_18(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

private fun abiIUpdateSearcher_19(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIUpdateSearcher_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdateSearcher_21(self: COpaquePointer?, a0: Short): Int = method(self, 21).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIUpdateSearcher_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdateSearcher_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdateSearcher_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IUpdateSearcher(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_CanAutomaticallyUpgradeService(retval: CPointer<*>?): Int = checkHresult(abiIUpdateSearcher_7(ptr, retval))
    fun get_CanAutomaticallyUpgradeService(retval: CValuesRef<*>?): Int = memScoped { get_CanAutomaticallyUpgradeService(retval?.getPointer(this)) }
    fun put_CanAutomaticallyUpgradeService(value0: Short): Int = checkHresult(abiIUpdateSearcher_8(ptr, value0))
    fun get_ClientApplicationID(retval: CPointer<*>?): Int = checkHresult(abiIUpdateSearcher_9(ptr, retval))
    fun get_ClientApplicationID(retval: CValuesRef<*>?): Int = memScoped { get_ClientApplicationID(retval?.getPointer(this)) }
    fun put_ClientApplicationID(value0: CPointer<*>?): Int = checkHresult(abiIUpdateSearcher_10(ptr, value0))
    fun put_ClientApplicationID(value0: CValuesRef<*>?): Int = memScoped { put_ClientApplicationID(value0?.getPointer(this)) }
    fun get_IncludePotentiallySupersededUpdates(retval: CPointer<*>?): Int = checkHresult(abiIUpdateSearcher_11(ptr, retval))
    fun get_IncludePotentiallySupersededUpdates(retval: CValuesRef<*>?): Int = memScoped { get_IncludePotentiallySupersededUpdates(retval?.getPointer(this)) }
    fun put_IncludePotentiallySupersededUpdates(value0: Short): Int = checkHresult(abiIUpdateSearcher_12(ptr, value0))
    fun get_ServerSelection(retval: CPointer<*>?): Int = checkHresult(abiIUpdateSearcher_13(ptr, retval))
    fun get_ServerSelection(retval: CValuesRef<*>?): Int = memScoped { get_ServerSelection(retval?.getPointer(this)) }
    fun put_ServerSelection(value0: Int): Int = checkHresult(abiIUpdateSearcher_14(ptr, value0))
    fun BeginSearch(criteria: CPointer<*>?, onCompleted: CPointer<*>?, state: CValue<windows.win32.system.variant.VARIANT>, retval: CPointer<*>?): Int = checkHresult(abiIUpdateSearcher_15(ptr, criteria, onCompleted, state, retval))
    fun BeginSearch(criteria: CValuesRef<*>?, onCompleted: CValuesRef<*>?, state: CValue<windows.win32.system.variant.VARIANT>, retval: CValuesRef<*>?): Int = memScoped { BeginSearch(criteria?.getPointer(this), onCompleted?.getPointer(this), state, retval?.getPointer(this)) }
    fun EndSearch(searchJob: CPointer<*>?, retval: CPointer<*>?): Int = checkHresult(abiIUpdateSearcher_16(ptr, searchJob, retval))
    fun EndSearch(searchJob: CValuesRef<*>?, retval: CValuesRef<*>?): Int = memScoped { EndSearch(searchJob?.getPointer(this), retval?.getPointer(this)) }
    fun EscapeString(unescaped: CPointer<*>?, retval: CPointer<*>?): Int = checkHresult(abiIUpdateSearcher_17(ptr, unescaped, retval))
    fun EscapeString(unescaped: CValuesRef<*>?, retval: CValuesRef<*>?): Int = memScoped { EscapeString(unescaped?.getPointer(this), retval?.getPointer(this)) }
    fun QueryHistory(startIndex: Int, count: Int, retval: CPointer<*>?): Int = checkHresult(abiIUpdateSearcher_18(ptr, startIndex, count, retval))
    fun QueryHistory(startIndex: Int, count: Int, retval: CValuesRef<*>?): Int = memScoped { QueryHistory(startIndex, count, retval?.getPointer(this)) }
    fun Search(criteria: CPointer<*>?, retval: CPointer<*>?): Int = checkHresult(abiIUpdateSearcher_19(ptr, criteria, retval))
    fun Search(criteria: CValuesRef<*>?, retval: CValuesRef<*>?): Int = memScoped { Search(criteria?.getPointer(this), retval?.getPointer(this)) }
    fun get_Online(retval: CPointer<*>?): Int = checkHresult(abiIUpdateSearcher_20(ptr, retval))
    fun get_Online(retval: CValuesRef<*>?): Int = memScoped { get_Online(retval?.getPointer(this)) }
    fun put_Online(value0: Short): Int = checkHresult(abiIUpdateSearcher_21(ptr, value0))
    fun GetTotalHistoryCount(retval: CPointer<*>?): Int = checkHresult(abiIUpdateSearcher_22(ptr, retval))
    fun GetTotalHistoryCount(retval: CValuesRef<*>?): Int = memScoped { GetTotalHistoryCount(retval?.getPointer(this)) }
    fun get_ServiceID(retval: CPointer<*>?): Int = checkHresult(abiIUpdateSearcher_23(ptr, retval))
    fun get_ServiceID(retval: CValuesRef<*>?): Int = memScoped { get_ServiceID(retval?.getPointer(this)) }
    fun put_ServiceID(value0: CPointer<*>?): Int = checkHresult(abiIUpdateSearcher_24(ptr, value0))
    fun put_ServiceID(value0: CValuesRef<*>?): Int = memScoped { put_ServiceID(value0?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8f45abf1u, 0xf9aeu, 0x4b95u, 0xa933f0f66e5056eauL)
    }
}

interface IUpdateSearcherImpl : windows.win32.system.com.IDispatchImpl {
    fun get_CanAutomaticallyUpgradeService(retval: COpaquePointer?): Int
    fun put_CanAutomaticallyUpgradeService(value0: Short): Int
    fun get_ClientApplicationID(retval: COpaquePointer?): Int
    fun put_ClientApplicationID(value0: COpaquePointer?): Int
    fun get_IncludePotentiallySupersededUpdates(retval: COpaquePointer?): Int
    fun put_IncludePotentiallySupersededUpdates(value0: Short): Int
    fun get_ServerSelection(retval: COpaquePointer?): Int
    fun put_ServerSelection(value0: Int): Int
    fun EndSearch(searchJob: COpaquePointer?, retval: COpaquePointer?): Int
    fun EscapeString(unescaped: COpaquePointer?, retval: COpaquePointer?): Int
    fun QueryHistory(startIndex: Int, count: Int, retval: COpaquePointer?): Int
    fun Search(criteria: COpaquePointer?, retval: COpaquePointer?): Int
    fun get_Online(retval: COpaquePointer?): Int
    fun put_Online(value0: Short): Int
    fun GetTotalHistoryCount(retval: COpaquePointer?): Int
    fun get_ServiceID(retval: COpaquePointer?): Int
    fun put_ServiceID(value0: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8f45abf1u, 0xf9aeu, 0x4b95u, 0xa933f0f66e5056eauL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x8f45abf1u, 0xf9aeu, 0x4b95u, 0xa933f0f66e5056eauL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateSearcherImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IUpdateSearcherImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IUpdateSearcherImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IUpdateSearcherImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateSearcherImpl).get_CanAutomaticallyUpgradeService(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IUpdateSearcherImpl).put_CanAutomaticallyUpgradeService(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateSearcherImpl).get_ClientApplicationID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateSearcherImpl).put_ClientApplicationID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateSearcherImpl).get_IncludePotentiallySupersededUpdates(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IUpdateSearcherImpl).put_IncludePotentiallySupersededUpdates(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateSearcherImpl).get_ServerSelection(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IUpdateSearcherImpl).put_ServerSelection(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUpdateSearcherImpl).EndSearch(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUpdateSearcherImpl).EscapeString(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IUpdateSearcherImpl).QueryHistory(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUpdateSearcherImpl).Search(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateSearcherImpl).get_Online(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IUpdateSearcherImpl).put_Online(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateSearcherImpl).GetTotalHistoryCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateSearcherImpl).get_ServiceID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateSearcherImpl).put_ServiceID(a0) } },
            ))
        }
    }
}

private fun abiIUpdateSearcher2_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdateSearcher2_26(self: COpaquePointer?, a0: Short): Int = method(self, 26).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class IUpdateSearcher2(ptr: COpaquePointer) : IUpdateSearcher(ptr) {
    fun get_IgnoreDownloadPriority(retval: CPointer<*>?): Int = checkHresult(abiIUpdateSearcher2_25(ptr, retval))
    fun get_IgnoreDownloadPriority(retval: CValuesRef<*>?): Int = memScoped { get_IgnoreDownloadPriority(retval?.getPointer(this)) }
    fun put_IgnoreDownloadPriority(value0: Short): Int = checkHresult(abiIUpdateSearcher2_26(ptr, value0))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4cbdcb2du, 0x1589u, 0x4bebu, 0xbd1c3e582ff0add0uL)
    }
}

interface IUpdateSearcher2Impl : IUpdateSearcherImpl {
    fun get_IgnoreDownloadPriority(retval: COpaquePointer?): Int
    fun put_IgnoreDownloadPriority(value0: Short): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4cbdcb2du, 0x1589u, 0x4bebu, 0xbd1c3e582ff0add0uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x4cbdcb2du, 0x1589u, 0x4bebu, 0xbd1c3e582ff0add0uL), guidOf(0x8f45abf1u, 0xf9aeu, 0x4b95u, 0xa933f0f66e5056eauL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateSearcher2Impl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IUpdateSearcher2Impl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IUpdateSearcher2Impl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IUpdateSearcher2Impl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateSearcher2Impl).get_CanAutomaticallyUpgradeService(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IUpdateSearcher2Impl).put_CanAutomaticallyUpgradeService(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateSearcher2Impl).get_ClientApplicationID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateSearcher2Impl).put_ClientApplicationID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateSearcher2Impl).get_IncludePotentiallySupersededUpdates(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IUpdateSearcher2Impl).put_IncludePotentiallySupersededUpdates(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateSearcher2Impl).get_ServerSelection(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IUpdateSearcher2Impl).put_ServerSelection(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUpdateSearcher2Impl).EndSearch(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUpdateSearcher2Impl).EscapeString(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IUpdateSearcher2Impl).QueryHistory(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUpdateSearcher2Impl).Search(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateSearcher2Impl).get_Online(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IUpdateSearcher2Impl).put_Online(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateSearcher2Impl).GetTotalHistoryCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateSearcher2Impl).get_ServiceID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateSearcher2Impl).put_ServiceID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateSearcher2Impl).get_IgnoreDownloadPriority(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IUpdateSearcher2Impl).put_IgnoreDownloadPriority(a0) } },
            ))
        }
    }
}

private fun abiIUpdateSearcher3_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdateSearcher3_28(self: COpaquePointer?, a0: Int): Int = method(self, 28).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class IUpdateSearcher3(ptr: COpaquePointer) : IUpdateSearcher2(ptr) {
    fun get_SearchScope(retval: CPointer<*>?): Int = checkHresult(abiIUpdateSearcher3_27(ptr, retval))
    fun get_SearchScope(retval: CValuesRef<*>?): Int = memScoped { get_SearchScope(retval?.getPointer(this)) }
    fun put_SearchScope(value0: Int): Int = checkHresult(abiIUpdateSearcher3_28(ptr, value0))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4c6895du, 0xeaf2u, 0x4034u, 0x97f3311de9be413auL)
    }
}

interface IUpdateSearcher3Impl : IUpdateSearcher2Impl {
    fun get_SearchScope(retval: COpaquePointer?): Int
    fun put_SearchScope(value0: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4c6895du, 0xeaf2u, 0x4034u, 0x97f3311de9be413auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x4c6895du, 0xeaf2u, 0x4034u, 0x97f3311de9be413auL), guidOf(0x4cbdcb2du, 0x1589u, 0x4bebu, 0xbd1c3e582ff0add0uL), guidOf(0x8f45abf1u, 0xf9aeu, 0x4b95u, 0xa933f0f66e5056eauL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateSearcher3Impl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IUpdateSearcher3Impl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IUpdateSearcher3Impl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IUpdateSearcher3Impl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateSearcher3Impl).get_CanAutomaticallyUpgradeService(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IUpdateSearcher3Impl).put_CanAutomaticallyUpgradeService(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateSearcher3Impl).get_ClientApplicationID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateSearcher3Impl).put_ClientApplicationID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateSearcher3Impl).get_IncludePotentiallySupersededUpdates(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IUpdateSearcher3Impl).put_IncludePotentiallySupersededUpdates(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateSearcher3Impl).get_ServerSelection(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IUpdateSearcher3Impl).put_ServerSelection(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUpdateSearcher3Impl).EndSearch(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUpdateSearcher3Impl).EscapeString(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IUpdateSearcher3Impl).QueryHistory(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUpdateSearcher3Impl).Search(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateSearcher3Impl).get_Online(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IUpdateSearcher3Impl).put_Online(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateSearcher3Impl).GetTotalHistoryCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateSearcher3Impl).get_ServiceID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateSearcher3Impl).put_ServiceID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateSearcher3Impl).get_IgnoreDownloadPriority(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IUpdateSearcher3Impl).put_IgnoreDownloadPriority(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateSearcher3Impl).get_SearchScope(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IUpdateSearcher3Impl).put_SearchScope(a0) } },
            ))
        }
    }
}

private fun abiIUpdateService_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdateService_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdateService_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdateService_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdateService_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdateService_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdateService_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdateService_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdateService_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdateService_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdateService_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdateService_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdateService_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IUpdateService(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Name(retval: CPointer<*>?): Int = checkHresult(abiIUpdateService_7(ptr, retval))
    fun get_Name(retval: CValuesRef<*>?): Int = memScoped { get_Name(retval?.getPointer(this)) }
    fun get_ContentValidationCert(retval: CPointer<*>?): Int = checkHresult(abiIUpdateService_8(ptr, retval))
    fun get_ContentValidationCert(retval: CValuesRef<*>?): Int = memScoped { get_ContentValidationCert(retval?.getPointer(this)) }
    fun get_ExpirationDate(retval: CPointer<*>?): Int = checkHresult(abiIUpdateService_9(ptr, retval))
    fun get_ExpirationDate(retval: CValuesRef<*>?): Int = memScoped { get_ExpirationDate(retval?.getPointer(this)) }
    fun get_IsManaged(retval: CPointer<*>?): Int = checkHresult(abiIUpdateService_10(ptr, retval))
    fun get_IsManaged(retval: CValuesRef<*>?): Int = memScoped { get_IsManaged(retval?.getPointer(this)) }
    fun get_IsRegisteredWithAU(retval: CPointer<*>?): Int = checkHresult(abiIUpdateService_11(ptr, retval))
    fun get_IsRegisteredWithAU(retval: CValuesRef<*>?): Int = memScoped { get_IsRegisteredWithAU(retval?.getPointer(this)) }
    fun get_IssueDate(retval: CPointer<*>?): Int = checkHresult(abiIUpdateService_12(ptr, retval))
    fun get_IssueDate(retval: CValuesRef<*>?): Int = memScoped { get_IssueDate(retval?.getPointer(this)) }
    fun get_OffersWindowsUpdates(retval: CPointer<*>?): Int = checkHresult(abiIUpdateService_13(ptr, retval))
    fun get_OffersWindowsUpdates(retval: CValuesRef<*>?): Int = memScoped { get_OffersWindowsUpdates(retval?.getPointer(this)) }
    fun get_RedirectUrls(retval: CPointer<*>?): Int = checkHresult(abiIUpdateService_14(ptr, retval))
    fun get_RedirectUrls(retval: CValuesRef<*>?): Int = memScoped { get_RedirectUrls(retval?.getPointer(this)) }
    fun get_ServiceID(retval: CPointer<*>?): Int = checkHresult(abiIUpdateService_15(ptr, retval))
    fun get_ServiceID(retval: CValuesRef<*>?): Int = memScoped { get_ServiceID(retval?.getPointer(this)) }
    fun get_IsScanPackageService(retval: CPointer<*>?): Int = checkHresult(abiIUpdateService_16(ptr, retval))
    fun get_IsScanPackageService(retval: CValuesRef<*>?): Int = memScoped { get_IsScanPackageService(retval?.getPointer(this)) }
    fun get_CanRegisterWithAU(retval: CPointer<*>?): Int = checkHresult(abiIUpdateService_17(ptr, retval))
    fun get_CanRegisterWithAU(retval: CValuesRef<*>?): Int = memScoped { get_CanRegisterWithAU(retval?.getPointer(this)) }
    fun get_ServiceUrl(retval: CPointer<*>?): Int = checkHresult(abiIUpdateService_18(ptr, retval))
    fun get_ServiceUrl(retval: CValuesRef<*>?): Int = memScoped { get_ServiceUrl(retval?.getPointer(this)) }
    fun get_SetupPrefix(retval: CPointer<*>?): Int = checkHresult(abiIUpdateService_19(ptr, retval))
    fun get_SetupPrefix(retval: CValuesRef<*>?): Int = memScoped { get_SetupPrefix(retval?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x76b3b17eu, 0xaed6u, 0x4da5u, 0x85f083587f81abe3uL)
    }
}

interface IUpdateServiceImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Name(retval: COpaquePointer?): Int
    fun get_ContentValidationCert(retval: COpaquePointer?): Int
    fun get_ExpirationDate(retval: COpaquePointer?): Int
    fun get_IsManaged(retval: COpaquePointer?): Int
    fun get_IsRegisteredWithAU(retval: COpaquePointer?): Int
    fun get_IssueDate(retval: COpaquePointer?): Int
    fun get_OffersWindowsUpdates(retval: COpaquePointer?): Int
    fun get_RedirectUrls(retval: COpaquePointer?): Int
    fun get_ServiceID(retval: COpaquePointer?): Int
    fun get_IsScanPackageService(retval: COpaquePointer?): Int
    fun get_CanRegisterWithAU(retval: COpaquePointer?): Int
    fun get_ServiceUrl(retval: COpaquePointer?): Int
    fun get_SetupPrefix(retval: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x76b3b17eu, 0xaed6u, 0x4da5u, 0x85f083587f81abe3uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x76b3b17eu, 0xaed6u, 0x4da5u, 0x85f083587f81abe3uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateServiceImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IUpdateServiceImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IUpdateServiceImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IUpdateServiceImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateServiceImpl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateServiceImpl).get_ContentValidationCert(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateServiceImpl).get_ExpirationDate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateServiceImpl).get_IsManaged(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateServiceImpl).get_IsRegisteredWithAU(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateServiceImpl).get_IssueDate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateServiceImpl).get_OffersWindowsUpdates(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateServiceImpl).get_RedirectUrls(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateServiceImpl).get_ServiceID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateServiceImpl).get_IsScanPackageService(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateServiceImpl).get_CanRegisterWithAU(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateServiceImpl).get_ServiceUrl(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateServiceImpl).get_SetupPrefix(a0) } },
            ))
        }
    }
}

private fun abiIUpdateService2_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IUpdateService2(ptr: COpaquePointer) : IUpdateService(ptr) {
    fun get_IsDefaultAUService(retval: CPointer<*>?): Int = checkHresult(abiIUpdateService2_20(ptr, retval))
    fun get_IsDefaultAUService(retval: CValuesRef<*>?): Int = memScoped { get_IsDefaultAUService(retval?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1518b460u, 0x6518u, 0x4172u, 0x940fc75883b24cebuL)
    }
}

interface IUpdateService2Impl : IUpdateServiceImpl {
    fun get_IsDefaultAUService(retval: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1518b460u, 0x6518u, 0x4172u, 0x940fc75883b24cebuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x1518b460u, 0x6518u, 0x4172u, 0x940fc75883b24cebuL), guidOf(0x76b3b17eu, 0xaed6u, 0x4da5u, 0x85f083587f81abe3uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateService2Impl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IUpdateService2Impl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IUpdateService2Impl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IUpdateService2Impl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateService2Impl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateService2Impl).get_ContentValidationCert(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateService2Impl).get_ExpirationDate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateService2Impl).get_IsManaged(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateService2Impl).get_IsRegisteredWithAU(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateService2Impl).get_IssueDate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateService2Impl).get_OffersWindowsUpdates(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateService2Impl).get_RedirectUrls(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateService2Impl).get_ServiceID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateService2Impl).get_IsScanPackageService(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateService2Impl).get_CanRegisterWithAU(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateService2Impl).get_ServiceUrl(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateService2Impl).get_SetupPrefix(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateService2Impl).get_IsDefaultAUService(a0) } },
            ))
        }
    }
}

private fun abiIUpdateServiceCollection_7(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIUpdateServiceCollection_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdateServiceCollection_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IUpdateServiceCollection(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Item(index: Int, retval: CPointer<*>?): Int = checkHresult(abiIUpdateServiceCollection_7(ptr, index, retval))
    fun get_Item(index: Int, retval: CValuesRef<*>?): Int = memScoped { get_Item(index, retval?.getPointer(this)) }
    fun get__NewEnum(retval: CPointer<*>?): Int = checkHresult(abiIUpdateServiceCollection_8(ptr, retval))
    fun get__NewEnum(retval: CValuesRef<*>?): Int = memScoped { get__NewEnum(retval?.getPointer(this)) }
    fun get_Count(retval: CPointer<*>?): Int = checkHresult(abiIUpdateServiceCollection_9(ptr, retval))
    fun get_Count(retval: CValuesRef<*>?): Int = memScoped { get_Count(retval?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9b0353aau, 0xe52u, 0x44ffu, 0xb8b01f7fa0437f88uL)
    }
}

interface IUpdateServiceCollectionImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Item(index: Int, retval: COpaquePointer?): Int
    fun get__NewEnum(retval: COpaquePointer?): Int
    fun get_Count(retval: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9b0353aau, 0xe52u, 0x44ffu, 0xb8b01f7fa0437f88uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x9b0353aau, 0xe52u, 0x44ffu, 0xb8b01f7fa0437f88uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateServiceCollectionImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IUpdateServiceCollectionImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IUpdateServiceCollectionImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IUpdateServiceCollectionImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IUpdateServiceCollectionImpl).get_Item(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateServiceCollectionImpl).get__NewEnum(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateServiceCollectionImpl).get_Count(a0) } },
            ))
        }
    }
}

private fun abiIUpdateServiceManager_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdateServiceManager_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIUpdateServiceManager_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdateServiceManager_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdateServiceManager_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdateServiceManager_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int, a3: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2, address(a3))

private fun abiIUpdateServiceManager_13(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 13).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

open class IUpdateServiceManager(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Services(retval: CPointer<*>?): Int = checkHresult(abiIUpdateServiceManager_7(ptr, retval))
    fun get_Services(retval: CValuesRef<*>?): Int = memScoped { get_Services(retval?.getPointer(this)) }
    fun AddService(serviceID: CPointer<*>?, authorizationCabPath: CPointer<*>?, retval: CPointer<*>?): Int = checkHresult(abiIUpdateServiceManager_8(ptr, serviceID, authorizationCabPath, retval))
    fun AddService(serviceID: CValuesRef<*>?, authorizationCabPath: CValuesRef<*>?, retval: CValuesRef<*>?): Int = memScoped { AddService(serviceID?.getPointer(this), authorizationCabPath?.getPointer(this), retval?.getPointer(this)) }
    fun RegisterServiceWithAU(serviceID: CPointer<*>?): Int = checkHresult(abiIUpdateServiceManager_9(ptr, serviceID))
    fun RegisterServiceWithAU(serviceID: CValuesRef<*>?): Int = memScoped { RegisterServiceWithAU(serviceID?.getPointer(this)) }
    fun RemoveService(serviceID: CPointer<*>?): Int = checkHresult(abiIUpdateServiceManager_10(ptr, serviceID))
    fun RemoveService(serviceID: CValuesRef<*>?): Int = memScoped { RemoveService(serviceID?.getPointer(this)) }
    fun UnregisterServiceWithAU(serviceID: CPointer<*>?): Int = checkHresult(abiIUpdateServiceManager_11(ptr, serviceID))
    fun UnregisterServiceWithAU(serviceID: CValuesRef<*>?): Int = memScoped { UnregisterServiceWithAU(serviceID?.getPointer(this)) }
    fun AddScanPackageService(serviceName: CPointer<*>?, scanFileLocation: CPointer<*>?, flags: Int, ppService: CPointer<*>?): Int = checkHresult(abiIUpdateServiceManager_12(ptr, serviceName, scanFileLocation, flags, ppService))
    fun AddScanPackageService(serviceName: CValuesRef<*>?, scanFileLocation: CValuesRef<*>?, flags: Int, ppService: CValuesRef<*>?): Int = memScoped { AddScanPackageService(serviceName?.getPointer(this), scanFileLocation?.getPointer(this), flags, ppService?.getPointer(this)) }
    fun SetOption(optionName: CPointer<*>?, optionValue: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIUpdateServiceManager_13(ptr, optionName, optionValue))
    fun SetOption(optionName: CValuesRef<*>?, optionValue: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { SetOption(optionName?.getPointer(this), optionValue) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x23857e3cu, 0x2bau, 0x44a3u, 0x9423b1c900805f37uL)
    }
}

interface IUpdateServiceManagerImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Services(retval: COpaquePointer?): Int
    fun AddService(serviceID: COpaquePointer?, authorizationCabPath: COpaquePointer?, retval: COpaquePointer?): Int
    fun RegisterServiceWithAU(serviceID: COpaquePointer?): Int
    fun RemoveService(serviceID: COpaquePointer?): Int
    fun UnregisterServiceWithAU(serviceID: COpaquePointer?): Int
    fun AddScanPackageService(serviceName: COpaquePointer?, scanFileLocation: COpaquePointer?, flags: Int, ppService: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x23857e3cu, 0x2bau, 0x44a3u, 0x9423b1c900805f37uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x23857e3cu, 0x2bau, 0x44a3u, 0x9423b1c900805f37uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateServiceManagerImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IUpdateServiceManagerImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IUpdateServiceManagerImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IUpdateServiceManagerImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateServiceManagerImpl).get_Services(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IUpdateServiceManagerImpl).AddService(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateServiceManagerImpl).RegisterServiceWithAU(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateServiceManagerImpl).RemoveService(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateServiceManagerImpl).UnregisterServiceWithAU(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as IUpdateServiceManagerImpl).AddScanPackageService(a0, a1, a2, a3) } },
                null,
            ))
        }
    }
}

private fun abiIUpdateServiceManager2_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdateServiceManager2_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdateServiceManager2_16(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIUpdateServiceManager2_17(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2), address(a3))

open class IUpdateServiceManager2(ptr: COpaquePointer) : IUpdateServiceManager(ptr) {
    fun get_ClientApplicationID(retval: CPointer<*>?): Int = checkHresult(abiIUpdateServiceManager2_14(ptr, retval))
    fun get_ClientApplicationID(retval: CValuesRef<*>?): Int = memScoped { get_ClientApplicationID(retval?.getPointer(this)) }
    fun put_ClientApplicationID(value0: CPointer<*>?): Int = checkHresult(abiIUpdateServiceManager2_15(ptr, value0))
    fun put_ClientApplicationID(value0: CValuesRef<*>?): Int = memScoped { put_ClientApplicationID(value0?.getPointer(this)) }
    fun QueryServiceRegistration(serviceID: CPointer<*>?, retval: CPointer<*>?): Int = checkHresult(abiIUpdateServiceManager2_16(ptr, serviceID, retval))
    fun QueryServiceRegistration(serviceID: CValuesRef<*>?, retval: CValuesRef<*>?): Int = memScoped { QueryServiceRegistration(serviceID?.getPointer(this), retval?.getPointer(this)) }
    fun AddService2(serviceID: CPointer<*>?, flags: Int, authorizationCabPath: CPointer<*>?, retval: CPointer<*>?): Int = checkHresult(abiIUpdateServiceManager2_17(ptr, serviceID, flags, authorizationCabPath, retval))
    fun AddService2(serviceID: CValuesRef<*>?, flags: Int, authorizationCabPath: CValuesRef<*>?, retval: CValuesRef<*>?): Int = memScoped { AddService2(serviceID?.getPointer(this), flags, authorizationCabPath?.getPointer(this), retval?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbb8531du, 0x7e8du, 0x424fu, 0x986ca0b8f60a3e7buL)
    }
}

interface IUpdateServiceManager2Impl : IUpdateServiceManagerImpl {
    fun get_ClientApplicationID(retval: COpaquePointer?): Int
    fun put_ClientApplicationID(value0: COpaquePointer?): Int
    fun QueryServiceRegistration(serviceID: COpaquePointer?, retval: COpaquePointer?): Int
    fun AddService2(serviceID: COpaquePointer?, flags: Int, authorizationCabPath: COpaquePointer?, retval: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbb8531du, 0x7e8du, 0x424fu, 0x986ca0b8f60a3e7buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xbb8531du, 0x7e8du, 0x424fu, 0x986ca0b8f60a3e7buL), guidOf(0x23857e3cu, 0x2bau, 0x44a3u, 0x9423b1c900805f37uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateServiceManager2Impl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IUpdateServiceManager2Impl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IUpdateServiceManager2Impl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IUpdateServiceManager2Impl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateServiceManager2Impl).get_Services(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IUpdateServiceManager2Impl).AddService(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateServiceManager2Impl).RegisterServiceWithAU(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateServiceManager2Impl).RemoveService(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateServiceManager2Impl).UnregisterServiceWithAU(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as IUpdateServiceManager2Impl).AddScanPackageService(a0, a1, a2, a3) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateServiceManager2Impl).get_ClientApplicationID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateServiceManager2Impl).put_ClientApplicationID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUpdateServiceManager2Impl).QueryServiceRegistration(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IUpdateServiceManager2Impl).AddService2(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIUpdateServiceRegistration_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdateServiceRegistration_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdateServiceRegistration_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdateServiceRegistration_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IUpdateServiceRegistration(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_RegistrationState(retval: CPointer<*>?): Int = checkHresult(abiIUpdateServiceRegistration_7(ptr, retval))
    fun get_RegistrationState(retval: CValuesRef<*>?): Int = memScoped { get_RegistrationState(retval?.getPointer(this)) }
    fun get_ServiceID(retval: CPointer<*>?): Int = checkHresult(abiIUpdateServiceRegistration_8(ptr, retval))
    fun get_ServiceID(retval: CValuesRef<*>?): Int = memScoped { get_ServiceID(retval?.getPointer(this)) }
    fun get_IsPendingRegistrationWithAU(retval: CPointer<*>?): Int = checkHresult(abiIUpdateServiceRegistration_9(ptr, retval))
    fun get_IsPendingRegistrationWithAU(retval: CValuesRef<*>?): Int = memScoped { get_IsPendingRegistrationWithAU(retval?.getPointer(this)) }
    fun get_Service(retval: CPointer<*>?): Int = checkHresult(abiIUpdateServiceRegistration_10(ptr, retval))
    fun get_Service(retval: CValuesRef<*>?): Int = memScoped { get_Service(retval?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdde02280u, 0x12b3u, 0x4e0bu, 0x937b6747f6acb286uL)
    }
}

interface IUpdateServiceRegistrationImpl : windows.win32.system.com.IDispatchImpl {
    fun get_RegistrationState(retval: COpaquePointer?): Int
    fun get_ServiceID(retval: COpaquePointer?): Int
    fun get_IsPendingRegistrationWithAU(retval: COpaquePointer?): Int
    fun get_Service(retval: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdde02280u, 0x12b3u, 0x4e0bu, 0x937b6747f6acb286uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xdde02280u, 0x12b3u, 0x4e0bu, 0x937b6747f6acb286uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateServiceRegistrationImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IUpdateServiceRegistrationImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IUpdateServiceRegistrationImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IUpdateServiceRegistrationImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateServiceRegistrationImpl).get_RegistrationState(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateServiceRegistrationImpl).get_ServiceID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateServiceRegistrationImpl).get_IsPendingRegistrationWithAU(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateServiceRegistrationImpl).get_Service(a0) } },
            ))
        }
    }
}

private fun abiIUpdateSession_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdateSession_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdateSession_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdateSession_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdateSession_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdateSession_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdateSession_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdateSession_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IUpdateSession(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_ClientApplicationID(retval: CPointer<*>?): Int = checkHresult(abiIUpdateSession_7(ptr, retval))
    fun get_ClientApplicationID(retval: CValuesRef<*>?): Int = memScoped { get_ClientApplicationID(retval?.getPointer(this)) }
    fun put_ClientApplicationID(value0: CPointer<*>?): Int = checkHresult(abiIUpdateSession_8(ptr, value0))
    fun put_ClientApplicationID(value0: CValuesRef<*>?): Int = memScoped { put_ClientApplicationID(value0?.getPointer(this)) }
    fun get_ReadOnly(retval: CPointer<*>?): Int = checkHresult(abiIUpdateSession_9(ptr, retval))
    fun get_ReadOnly(retval: CValuesRef<*>?): Int = memScoped { get_ReadOnly(retval?.getPointer(this)) }
    fun get_WebProxy(retval: CPointer<*>?): Int = checkHresult(abiIUpdateSession_10(ptr, retval))
    fun get_WebProxy(retval: CValuesRef<*>?): Int = memScoped { get_WebProxy(retval?.getPointer(this)) }
    fun put_WebProxy(value0: CPointer<*>?): Int = checkHresult(abiIUpdateSession_11(ptr, value0))
    fun put_WebProxy(value0: CValuesRef<*>?): Int = memScoped { put_WebProxy(value0?.getPointer(this)) }
    fun CreateUpdateSearcher(retval: CPointer<*>?): Int = checkHresult(abiIUpdateSession_12(ptr, retval))
    fun CreateUpdateSearcher(retval: CValuesRef<*>?): Int = memScoped { CreateUpdateSearcher(retval?.getPointer(this)) }
    fun CreateUpdateDownloader(retval: CPointer<*>?): Int = checkHresult(abiIUpdateSession_13(ptr, retval))
    fun CreateUpdateDownloader(retval: CValuesRef<*>?): Int = memScoped { CreateUpdateDownloader(retval?.getPointer(this)) }
    fun CreateUpdateInstaller(retval: CPointer<*>?): Int = checkHresult(abiIUpdateSession_14(ptr, retval))
    fun CreateUpdateInstaller(retval: CValuesRef<*>?): Int = memScoped { CreateUpdateInstaller(retval?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x816858a4u, 0x260du, 0x4260u, 0x933a2585f1abc76buL)
    }
}

interface IUpdateSessionImpl : windows.win32.system.com.IDispatchImpl {
    fun get_ClientApplicationID(retval: COpaquePointer?): Int
    fun put_ClientApplicationID(value0: COpaquePointer?): Int
    fun get_ReadOnly(retval: COpaquePointer?): Int
    fun get_WebProxy(retval: COpaquePointer?): Int
    fun put_WebProxy(value0: COpaquePointer?): Int
    fun CreateUpdateSearcher(retval: COpaquePointer?): Int
    fun CreateUpdateDownloader(retval: COpaquePointer?): Int
    fun CreateUpdateInstaller(retval: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x816858a4u, 0x260du, 0x4260u, 0x933a2585f1abc76buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x816858a4u, 0x260du, 0x4260u, 0x933a2585f1abc76buL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateSessionImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IUpdateSessionImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IUpdateSessionImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IUpdateSessionImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateSessionImpl).get_ClientApplicationID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateSessionImpl).put_ClientApplicationID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateSessionImpl).get_ReadOnly(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateSessionImpl).get_WebProxy(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateSessionImpl).put_WebProxy(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateSessionImpl).CreateUpdateSearcher(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateSessionImpl).CreateUpdateDownloader(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateSessionImpl).CreateUpdateInstaller(a0) } },
            ))
        }
    }
}

private fun abiIUpdateSession2_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdateSession2_16(self: COpaquePointer?, a0: UInt): Int = method(self, 16).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class IUpdateSession2(ptr: COpaquePointer) : IUpdateSession(ptr) {
    fun get_UserLocale(retval: CPointer<*>?): Int = checkHresult(abiIUpdateSession2_15(ptr, retval))
    fun get_UserLocale(retval: CValuesRef<*>?): Int = memScoped { get_UserLocale(retval?.getPointer(this)) }
    fun put_UserLocale(lcid: UInt): Int = checkHresult(abiIUpdateSession2_16(ptr, lcid))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x91caf7b0u, 0xeb23u, 0x49edu, 0x9937c52d817f46f7uL)
    }
}

interface IUpdateSession2Impl : IUpdateSessionImpl {
    fun get_UserLocale(retval: COpaquePointer?): Int
    fun put_UserLocale(lcid: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x91caf7b0u, 0xeb23u, 0x49edu, 0x9937c52d817f46f7uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x91caf7b0u, 0xeb23u, 0x49edu, 0x9937c52d817f46f7uL), guidOf(0x816858a4u, 0x260du, 0x4260u, 0x933a2585f1abc76buL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateSession2Impl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IUpdateSession2Impl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IUpdateSession2Impl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IUpdateSession2Impl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateSession2Impl).get_ClientApplicationID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateSession2Impl).put_ClientApplicationID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateSession2Impl).get_ReadOnly(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateSession2Impl).get_WebProxy(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateSession2Impl).put_WebProxy(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateSession2Impl).CreateUpdateSearcher(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateSession2Impl).CreateUpdateDownloader(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateSession2Impl).CreateUpdateInstaller(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateSession2Impl).get_UserLocale(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IUpdateSession2Impl).put_UserLocale(a0) } },
            ))
        }
    }
}

private fun abiIUpdateSession3_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUpdateSession3_18(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: Int, a3: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1, a2, address(a3))

open class IUpdateSession3(ptr: COpaquePointer) : IUpdateSession2(ptr) {
    fun CreateUpdateServiceManager(retval: CPointer<*>?): Int = checkHresult(abiIUpdateSession3_17(ptr, retval))
    fun CreateUpdateServiceManager(retval: CValuesRef<*>?): Int = memScoped { CreateUpdateServiceManager(retval?.getPointer(this)) }
    fun QueryHistory(criteria: CPointer<*>?, startIndex: Int, count: Int, retval: CPointer<*>?): Int = checkHresult(abiIUpdateSession3_18(ptr, criteria, startIndex, count, retval))
    fun QueryHistory(criteria: CValuesRef<*>?, startIndex: Int, count: Int, retval: CValuesRef<*>?): Int = memScoped { QueryHistory(criteria?.getPointer(this), startIndex, count, retval?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x918efd1eu, 0xb5d8u, 0x4c90u, 0x8540aeb9bdc56f9duL)
    }
}

interface IUpdateSession3Impl : IUpdateSession2Impl {
    fun CreateUpdateServiceManager(retval: COpaquePointer?): Int
    fun QueryHistory(criteria: COpaquePointer?, startIndex: Int, count: Int, retval: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x918efd1eu, 0xb5d8u, 0x4c90u, 0x8540aeb9bdc56f9duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x918efd1eu, 0xb5d8u, 0x4c90u, 0x8540aeb9bdc56f9duL), guidOf(0x91caf7b0u, 0xeb23u, 0x49edu, 0x9937c52d817f46f7uL), guidOf(0x816858a4u, 0x260du, 0x4260u, 0x933a2585f1abc76buL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateSession3Impl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IUpdateSession3Impl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IUpdateSession3Impl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IUpdateSession3Impl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateSession3Impl).get_ClientApplicationID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateSession3Impl).put_ClientApplicationID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateSession3Impl).get_ReadOnly(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateSession3Impl).get_WebProxy(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateSession3Impl).put_WebProxy(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateSession3Impl).CreateUpdateSearcher(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateSession3Impl).CreateUpdateDownloader(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateSession3Impl).CreateUpdateInstaller(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateSession3Impl).get_UserLocale(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IUpdateSession3Impl).put_UserLocale(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUpdateSession3Impl).CreateUpdateServiceManager(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as IUpdateSession3Impl).QueryHistory(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIWebProxy_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebProxy_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebProxy_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebProxy_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebProxy_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebProxy_12(self: COpaquePointer?, a0: Short): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIWebProxy_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebProxy_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebProxy_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebProxy_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebProxy_17(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWebProxy_18(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWebProxy_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebProxy_20(self: COpaquePointer?, a0: Short): Int = method(self, 20).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class IWebProxy(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Address(retval: CPointer<*>?): Int = checkHresult(abiIWebProxy_7(ptr, retval))
    fun get_Address(retval: CValuesRef<*>?): Int = memScoped { get_Address(retval?.getPointer(this)) }
    fun put_Address(value0: CPointer<*>?): Int = checkHresult(abiIWebProxy_8(ptr, value0))
    fun put_Address(value0: CValuesRef<*>?): Int = memScoped { put_Address(value0?.getPointer(this)) }
    fun get_BypassList(retval: CPointer<*>?): Int = checkHresult(abiIWebProxy_9(ptr, retval))
    fun get_BypassList(retval: CValuesRef<*>?): Int = memScoped { get_BypassList(retval?.getPointer(this)) }
    fun put_BypassList(value0: CPointer<*>?): Int = checkHresult(abiIWebProxy_10(ptr, value0))
    fun put_BypassList(value0: CValuesRef<*>?): Int = memScoped { put_BypassList(value0?.getPointer(this)) }
    fun get_BypassProxyOnLocal(retval: CPointer<*>?): Int = checkHresult(abiIWebProxy_11(ptr, retval))
    fun get_BypassProxyOnLocal(retval: CValuesRef<*>?): Int = memScoped { get_BypassProxyOnLocal(retval?.getPointer(this)) }
    fun put_BypassProxyOnLocal(value0: Short): Int = checkHresult(abiIWebProxy_12(ptr, value0))
    fun get_ReadOnly(retval: CPointer<*>?): Int = checkHresult(abiIWebProxy_13(ptr, retval))
    fun get_ReadOnly(retval: CValuesRef<*>?): Int = memScoped { get_ReadOnly(retval?.getPointer(this)) }
    fun get_UserName(retval: CPointer<*>?): Int = checkHresult(abiIWebProxy_14(ptr, retval))
    fun get_UserName(retval: CValuesRef<*>?): Int = memScoped { get_UserName(retval?.getPointer(this)) }
    fun put_UserName(value0: CPointer<*>?): Int = checkHresult(abiIWebProxy_15(ptr, value0))
    fun put_UserName(value0: CValuesRef<*>?): Int = memScoped { put_UserName(value0?.getPointer(this)) }
    fun SetPassword(value0: CPointer<*>?): Int = checkHresult(abiIWebProxy_16(ptr, value0))
    fun SetPassword(value0: CValuesRef<*>?): Int = memScoped { SetPassword(value0?.getPointer(this)) }
    fun PromptForCredentials(parentWindow: CPointer<*>?, title: CPointer<*>?): Int = checkHresult(abiIWebProxy_17(ptr, parentWindow, title))
    fun PromptForCredentials(parentWindow: CValuesRef<*>?, title: CValuesRef<*>?): Int = memScoped { PromptForCredentials(parentWindow?.getPointer(this), title?.getPointer(this)) }
    fun PromptForCredentialsFromHwnd(parentWindow: CPointer<*>?, title: CPointer<*>?): Int = checkHresult(abiIWebProxy_18(ptr, parentWindow, title))
    fun PromptForCredentialsFromHwnd(parentWindow: CValuesRef<*>?, title: CValuesRef<*>?): Int = memScoped { PromptForCredentialsFromHwnd(parentWindow?.getPointer(this), title?.getPointer(this)) }
    fun get_AutoDetect(retval: CPointer<*>?): Int = checkHresult(abiIWebProxy_19(ptr, retval))
    fun get_AutoDetect(retval: CValuesRef<*>?): Int = memScoped { get_AutoDetect(retval?.getPointer(this)) }
    fun put_AutoDetect(value0: Short): Int = checkHresult(abiIWebProxy_20(ptr, value0))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x174c81feu, 0xaecdu, 0x4daeu, 0xb8a02c6318dd86a8uL)
    }
}

interface IWebProxyImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Address(retval: COpaquePointer?): Int
    fun put_Address(value0: COpaquePointer?): Int
    fun get_BypassList(retval: COpaquePointer?): Int
    fun put_BypassList(value0: COpaquePointer?): Int
    fun get_BypassProxyOnLocal(retval: COpaquePointer?): Int
    fun put_BypassProxyOnLocal(value0: Short): Int
    fun get_ReadOnly(retval: COpaquePointer?): Int
    fun get_UserName(retval: COpaquePointer?): Int
    fun put_UserName(value0: COpaquePointer?): Int
    fun SetPassword(value0: COpaquePointer?): Int
    fun PromptForCredentials(parentWindow: COpaquePointer?, title: COpaquePointer?): Int
    fun PromptForCredentialsFromHwnd(parentWindow: COpaquePointer?, title: COpaquePointer?): Int
    fun get_AutoDetect(retval: COpaquePointer?): Int
    fun put_AutoDetect(value0: Short): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x174c81feu, 0xaecdu, 0x4daeu, 0xb8a02c6318dd86a8uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x174c81feu, 0xaecdu, 0x4daeu, 0xb8a02c6318dd86a8uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWebProxyImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IWebProxyImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IWebProxyImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IWebProxyImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWebProxyImpl).get_Address(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWebProxyImpl).put_Address(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWebProxyImpl).get_BypassList(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWebProxyImpl).put_BypassList(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWebProxyImpl).get_BypassProxyOnLocal(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IWebProxyImpl).put_BypassProxyOnLocal(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWebProxyImpl).get_ReadOnly(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWebProxyImpl).get_UserName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWebProxyImpl).put_UserName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWebProxyImpl).SetPassword(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWebProxyImpl).PromptForCredentials(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWebProxyImpl).PromptForCredentialsFromHwnd(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWebProxyImpl).get_AutoDetect(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IWebProxyImpl).put_AutoDetect(a0) } },
            ))
        }
    }
}

private fun abiIWindowsDriverUpdate_52(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 52).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsDriverUpdate_53(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 53).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsDriverUpdate_54(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 54).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsDriverUpdate_55(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 55).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsDriverUpdate_56(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 56).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsDriverUpdate_57(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 57).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsDriverUpdate_58(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 58).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsDriverUpdate_59(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 59).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IWindowsDriverUpdate(ptr: COpaquePointer) : IUpdate(ptr) {
    fun get_DriverClass(retval: CPointer<*>?): Int = checkHresult(abiIWindowsDriverUpdate_52(ptr, retval))
    fun get_DriverClass(retval: CValuesRef<*>?): Int = memScoped { get_DriverClass(retval?.getPointer(this)) }
    fun get_DriverHardwareID(retval: CPointer<*>?): Int = checkHresult(abiIWindowsDriverUpdate_53(ptr, retval))
    fun get_DriverHardwareID(retval: CValuesRef<*>?): Int = memScoped { get_DriverHardwareID(retval?.getPointer(this)) }
    fun get_DriverManufacturer(retval: CPointer<*>?): Int = checkHresult(abiIWindowsDriverUpdate_54(ptr, retval))
    fun get_DriverManufacturer(retval: CValuesRef<*>?): Int = memScoped { get_DriverManufacturer(retval?.getPointer(this)) }
    fun get_DriverModel(retval: CPointer<*>?): Int = checkHresult(abiIWindowsDriverUpdate_55(ptr, retval))
    fun get_DriverModel(retval: CValuesRef<*>?): Int = memScoped { get_DriverModel(retval?.getPointer(this)) }
    fun get_DriverProvider(retval: CPointer<*>?): Int = checkHresult(abiIWindowsDriverUpdate_56(ptr, retval))
    fun get_DriverProvider(retval: CValuesRef<*>?): Int = memScoped { get_DriverProvider(retval?.getPointer(this)) }
    fun get_DriverVerDate(retval: CPointer<*>?): Int = checkHresult(abiIWindowsDriverUpdate_57(ptr, retval))
    fun get_DriverVerDate(retval: CValuesRef<*>?): Int = memScoped { get_DriverVerDate(retval?.getPointer(this)) }
    fun get_DeviceProblemNumber(retval: CPointer<*>?): Int = checkHresult(abiIWindowsDriverUpdate_58(ptr, retval))
    fun get_DeviceProblemNumber(retval: CValuesRef<*>?): Int = memScoped { get_DeviceProblemNumber(retval?.getPointer(this)) }
    fun get_DeviceStatus(retval: CPointer<*>?): Int = checkHresult(abiIWindowsDriverUpdate_59(ptr, retval))
    fun get_DeviceStatus(retval: CValuesRef<*>?): Int = memScoped { get_DeviceStatus(retval?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb383cd1au, 0x5ce9u, 0x4504u, 0x9f63764b1236f191uL)
    }
}

interface IWindowsDriverUpdateImpl : IUpdateImpl {
    fun get_DriverClass(retval: COpaquePointer?): Int
    fun get_DriverHardwareID(retval: COpaquePointer?): Int
    fun get_DriverManufacturer(retval: COpaquePointer?): Int
    fun get_DriverModel(retval: COpaquePointer?): Int
    fun get_DriverProvider(retval: COpaquePointer?): Int
    fun get_DriverVerDate(retval: COpaquePointer?): Int
    fun get_DeviceProblemNumber(retval: COpaquePointer?): Int
    fun get_DeviceStatus(retval: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb383cd1au, 0x5ce9u, 0x4504u, 0x9f63764b1236f191uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb383cd1au, 0x5ce9u, 0x4504u, 0x9f63764b1236f191uL), guidOf(0x6a92b07au, 0xd821u, 0x4682u, 0xb4235c805022cc4duL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdateImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdateImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdateImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdateImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdateImpl).get_Title(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdateImpl).get_AutoSelectOnWebSites(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdateImpl).get_BundledUpdates(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdateImpl).get_CanRequireSource(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdateImpl).get_Categories(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdateImpl).get_Deadline(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdateImpl).get_DeltaCompressedContentAvailable(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdateImpl).get_DeltaCompressedContentPreferred(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdateImpl).get_Description(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdateImpl).get_EulaAccepted(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdateImpl).get_EulaText(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdateImpl).get_HandlerID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdateImpl).get_Identity(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdateImpl).get_Image(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdateImpl).get_InstallationBehavior(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdateImpl).get_IsBeta(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdateImpl).get_IsDownloaded(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdateImpl).get_IsHidden(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IWindowsDriverUpdateImpl).put_IsHidden(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdateImpl).get_IsInstalled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdateImpl).get_IsMandatory(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdateImpl).get_IsUninstallable(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdateImpl).get_Languages(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdateImpl).get_LastDeploymentChangeTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdateImpl).get_MaxDownloadSize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdateImpl).get_MinDownloadSize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdateImpl).get_MoreInfoUrls(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdateImpl).get_MsrcSeverity(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdateImpl).get_RecommendedCpuSpeed(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdateImpl).get_RecommendedHardDiskSpace(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdateImpl).get_RecommendedMemory(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdateImpl).get_ReleaseNotes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdateImpl).get_SecurityBulletinIDs(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdateImpl).get_SupersededUpdateIDs(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdateImpl).get_SupportUrl(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdateImpl).get_Type(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdateImpl).get_UninstallationNotes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdateImpl).get_UninstallationBehavior(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdateImpl).get_UninstallationSteps(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdateImpl).get_KBArticleIDs(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdateImpl).AcceptEula() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdateImpl).get_DeploymentAction(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Short -> implemented(self) { (it as IWindowsDriverUpdateImpl).CopyFromCache(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdateImpl).get_DownloadPriority(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdateImpl).get_DownloadContents(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdateImpl).get_DriverClass(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdateImpl).get_DriverHardwareID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdateImpl).get_DriverManufacturer(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdateImpl).get_DriverModel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdateImpl).get_DriverProvider(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdateImpl).get_DriverVerDate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdateImpl).get_DeviceProblemNumber(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdateImpl).get_DeviceStatus(a0) } },
            ))
        }
    }
}

private fun abiIWindowsDriverUpdate2_60(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 60).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsDriverUpdate2_61(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 61).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsDriverUpdate2_62(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 62).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsDriverUpdate2_63(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 63).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IWindowsDriverUpdate2(ptr: COpaquePointer) : IWindowsDriverUpdate(ptr) {
    fun get_RebootRequired(retval: CPointer<*>?): Int = checkHresult(abiIWindowsDriverUpdate2_60(ptr, retval))
    fun get_RebootRequired(retval: CValuesRef<*>?): Int = memScoped { get_RebootRequired(retval?.getPointer(this)) }
    fun get_IsPresent(retval: CPointer<*>?): Int = checkHresult(abiIWindowsDriverUpdate2_61(ptr, retval))
    fun get_IsPresent(retval: CValuesRef<*>?): Int = memScoped { get_IsPresent(retval?.getPointer(this)) }
    fun get_CveIDs(retval: CPointer<*>?): Int = checkHresult(abiIWindowsDriverUpdate2_62(ptr, retval))
    fun get_CveIDs(retval: CValuesRef<*>?): Int = memScoped { get_CveIDs(retval?.getPointer(this)) }
    fun CopyToCache(pFiles: CPointer<*>?): Int = checkHresult(abiIWindowsDriverUpdate2_63(ptr, pFiles))
    fun CopyToCache(pFiles: CValuesRef<*>?): Int = memScoped { CopyToCache(pFiles?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x615c4269u, 0x7a48u, 0x43bdu, 0x96b7bf6ca27d6c3euL)
    }
}

interface IWindowsDriverUpdate2Impl : IWindowsDriverUpdateImpl {
    fun get_RebootRequired(retval: COpaquePointer?): Int
    fun get_IsPresent(retval: COpaquePointer?): Int
    fun get_CveIDs(retval: COpaquePointer?): Int
    fun CopyToCache(pFiles: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x615c4269u, 0x7a48u, 0x43bdu, 0x96b7bf6ca27d6c3euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x615c4269u, 0x7a48u, 0x43bdu, 0x96b7bf6ca27d6c3euL), guidOf(0xb383cd1au, 0x5ce9u, 0x4504u, 0x9f63764b1236f191uL), guidOf(0x6a92b07au, 0xd821u, 0x4682u, 0xb4235c805022cc4duL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate2Impl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate2Impl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate2Impl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate2Impl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate2Impl).get_Title(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate2Impl).get_AutoSelectOnWebSites(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate2Impl).get_BundledUpdates(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate2Impl).get_CanRequireSource(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate2Impl).get_Categories(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate2Impl).get_Deadline(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate2Impl).get_DeltaCompressedContentAvailable(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate2Impl).get_DeltaCompressedContentPreferred(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate2Impl).get_Description(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate2Impl).get_EulaAccepted(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate2Impl).get_EulaText(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate2Impl).get_HandlerID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate2Impl).get_Identity(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate2Impl).get_Image(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate2Impl).get_InstallationBehavior(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate2Impl).get_IsBeta(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate2Impl).get_IsDownloaded(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate2Impl).get_IsHidden(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IWindowsDriverUpdate2Impl).put_IsHidden(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate2Impl).get_IsInstalled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate2Impl).get_IsMandatory(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate2Impl).get_IsUninstallable(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate2Impl).get_Languages(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate2Impl).get_LastDeploymentChangeTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate2Impl).get_MaxDownloadSize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate2Impl).get_MinDownloadSize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate2Impl).get_MoreInfoUrls(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate2Impl).get_MsrcSeverity(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate2Impl).get_RecommendedCpuSpeed(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate2Impl).get_RecommendedHardDiskSpace(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate2Impl).get_RecommendedMemory(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate2Impl).get_ReleaseNotes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate2Impl).get_SecurityBulletinIDs(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate2Impl).get_SupersededUpdateIDs(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate2Impl).get_SupportUrl(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate2Impl).get_Type(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate2Impl).get_UninstallationNotes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate2Impl).get_UninstallationBehavior(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate2Impl).get_UninstallationSteps(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate2Impl).get_KBArticleIDs(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate2Impl).AcceptEula() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate2Impl).get_DeploymentAction(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Short -> implemented(self) { (it as IWindowsDriverUpdate2Impl).CopyFromCache(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate2Impl).get_DownloadPriority(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate2Impl).get_DownloadContents(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate2Impl).get_DriverClass(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate2Impl).get_DriverHardwareID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate2Impl).get_DriverManufacturer(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate2Impl).get_DriverModel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate2Impl).get_DriverProvider(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate2Impl).get_DriverVerDate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate2Impl).get_DeviceProblemNumber(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate2Impl).get_DeviceStatus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate2Impl).get_RebootRequired(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate2Impl).get_IsPresent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate2Impl).get_CveIDs(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate2Impl).CopyToCache(a0) } },
            ))
        }
    }
}

private fun abiIWindowsDriverUpdate3_64(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 64).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IWindowsDriverUpdate3(ptr: COpaquePointer) : IWindowsDriverUpdate2(ptr) {
    fun get_BrowseOnly(retval: CPointer<*>?): Int = checkHresult(abiIWindowsDriverUpdate3_64(ptr, retval))
    fun get_BrowseOnly(retval: CValuesRef<*>?): Int = memScoped { get_BrowseOnly(retval?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x49ebd502u, 0x4a96u, 0x41bdu, 0x9e3e4c5057f4250cuL)
    }
}

interface IWindowsDriverUpdate3Impl : IWindowsDriverUpdate2Impl {
    fun get_BrowseOnly(retval: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x49ebd502u, 0x4a96u, 0x41bdu, 0x9e3e4c5057f4250cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x49ebd502u, 0x4a96u, 0x41bdu, 0x9e3e4c5057f4250cuL), guidOf(0x615c4269u, 0x7a48u, 0x43bdu, 0x96b7bf6ca27d6c3euL), guidOf(0xb383cd1au, 0x5ce9u, 0x4504u, 0x9f63764b1236f191uL), guidOf(0x6a92b07au, 0xd821u, 0x4682u, 0xb4235c805022cc4duL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate3Impl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate3Impl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate3Impl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate3Impl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate3Impl).get_Title(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate3Impl).get_AutoSelectOnWebSites(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate3Impl).get_BundledUpdates(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate3Impl).get_CanRequireSource(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate3Impl).get_Categories(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate3Impl).get_Deadline(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate3Impl).get_DeltaCompressedContentAvailable(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate3Impl).get_DeltaCompressedContentPreferred(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate3Impl).get_Description(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate3Impl).get_EulaAccepted(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate3Impl).get_EulaText(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate3Impl).get_HandlerID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate3Impl).get_Identity(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate3Impl).get_Image(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate3Impl).get_InstallationBehavior(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate3Impl).get_IsBeta(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate3Impl).get_IsDownloaded(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate3Impl).get_IsHidden(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IWindowsDriverUpdate3Impl).put_IsHidden(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate3Impl).get_IsInstalled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate3Impl).get_IsMandatory(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate3Impl).get_IsUninstallable(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate3Impl).get_Languages(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate3Impl).get_LastDeploymentChangeTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate3Impl).get_MaxDownloadSize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate3Impl).get_MinDownloadSize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate3Impl).get_MoreInfoUrls(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate3Impl).get_MsrcSeverity(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate3Impl).get_RecommendedCpuSpeed(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate3Impl).get_RecommendedHardDiskSpace(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate3Impl).get_RecommendedMemory(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate3Impl).get_ReleaseNotes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate3Impl).get_SecurityBulletinIDs(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate3Impl).get_SupersededUpdateIDs(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate3Impl).get_SupportUrl(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate3Impl).get_Type(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate3Impl).get_UninstallationNotes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate3Impl).get_UninstallationBehavior(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate3Impl).get_UninstallationSteps(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate3Impl).get_KBArticleIDs(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate3Impl).AcceptEula() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate3Impl).get_DeploymentAction(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Short -> implemented(self) { (it as IWindowsDriverUpdate3Impl).CopyFromCache(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate3Impl).get_DownloadPriority(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate3Impl).get_DownloadContents(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate3Impl).get_DriverClass(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate3Impl).get_DriverHardwareID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate3Impl).get_DriverManufacturer(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate3Impl).get_DriverModel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate3Impl).get_DriverProvider(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate3Impl).get_DriverVerDate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate3Impl).get_DeviceProblemNumber(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate3Impl).get_DeviceStatus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate3Impl).get_RebootRequired(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate3Impl).get_IsPresent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate3Impl).get_CveIDs(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate3Impl).CopyToCache(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate3Impl).get_BrowseOnly(a0) } },
            ))
        }
    }
}

private fun abiIWindowsDriverUpdate4_65(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 65).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsDriverUpdate4_66(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 66).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IWindowsDriverUpdate4(ptr: COpaquePointer) : IWindowsDriverUpdate3(ptr) {
    fun get_WindowsDriverUpdateEntries(retval: CPointer<*>?): Int = checkHresult(abiIWindowsDriverUpdate4_65(ptr, retval))
    fun get_WindowsDriverUpdateEntries(retval: CValuesRef<*>?): Int = memScoped { get_WindowsDriverUpdateEntries(retval?.getPointer(this)) }
    fun get_PerUser(retval: CPointer<*>?): Int = checkHresult(abiIWindowsDriverUpdate4_66(ptr, retval))
    fun get_PerUser(retval: CValuesRef<*>?): Int = memScoped { get_PerUser(retval?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4c6a2bu, 0xc19u, 0x4c69u, 0x9f5ca269b2560db9uL)
    }
}

interface IWindowsDriverUpdate4Impl : IWindowsDriverUpdate3Impl {
    fun get_WindowsDriverUpdateEntries(retval: COpaquePointer?): Int
    fun get_PerUser(retval: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4c6a2bu, 0xc19u, 0x4c69u, 0x9f5ca269b2560db9uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x4c6a2bu, 0xc19u, 0x4c69u, 0x9f5ca269b2560db9uL), guidOf(0x49ebd502u, 0x4a96u, 0x41bdu, 0x9e3e4c5057f4250cuL), guidOf(0x615c4269u, 0x7a48u, 0x43bdu, 0x96b7bf6ca27d6c3euL), guidOf(0xb383cd1au, 0x5ce9u, 0x4504u, 0x9f63764b1236f191uL), guidOf(0x6a92b07au, 0xd821u, 0x4682u, 0xb4235c805022cc4duL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate4Impl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate4Impl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate4Impl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate4Impl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate4Impl).get_Title(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate4Impl).get_AutoSelectOnWebSites(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate4Impl).get_BundledUpdates(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate4Impl).get_CanRequireSource(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate4Impl).get_Categories(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate4Impl).get_Deadline(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate4Impl).get_DeltaCompressedContentAvailable(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate4Impl).get_DeltaCompressedContentPreferred(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate4Impl).get_Description(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate4Impl).get_EulaAccepted(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate4Impl).get_EulaText(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate4Impl).get_HandlerID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate4Impl).get_Identity(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate4Impl).get_Image(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate4Impl).get_InstallationBehavior(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate4Impl).get_IsBeta(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate4Impl).get_IsDownloaded(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate4Impl).get_IsHidden(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IWindowsDriverUpdate4Impl).put_IsHidden(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate4Impl).get_IsInstalled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate4Impl).get_IsMandatory(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate4Impl).get_IsUninstallable(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate4Impl).get_Languages(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate4Impl).get_LastDeploymentChangeTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate4Impl).get_MaxDownloadSize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate4Impl).get_MinDownloadSize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate4Impl).get_MoreInfoUrls(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate4Impl).get_MsrcSeverity(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate4Impl).get_RecommendedCpuSpeed(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate4Impl).get_RecommendedHardDiskSpace(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate4Impl).get_RecommendedMemory(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate4Impl).get_ReleaseNotes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate4Impl).get_SecurityBulletinIDs(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate4Impl).get_SupersededUpdateIDs(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate4Impl).get_SupportUrl(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate4Impl).get_Type(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate4Impl).get_UninstallationNotes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate4Impl).get_UninstallationBehavior(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate4Impl).get_UninstallationSteps(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate4Impl).get_KBArticleIDs(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate4Impl).AcceptEula() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate4Impl).get_DeploymentAction(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Short -> implemented(self) { (it as IWindowsDriverUpdate4Impl).CopyFromCache(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate4Impl).get_DownloadPriority(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate4Impl).get_DownloadContents(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate4Impl).get_DriverClass(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate4Impl).get_DriverHardwareID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate4Impl).get_DriverManufacturer(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate4Impl).get_DriverModel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate4Impl).get_DriverProvider(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate4Impl).get_DriverVerDate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate4Impl).get_DeviceProblemNumber(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate4Impl).get_DeviceStatus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate4Impl).get_RebootRequired(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate4Impl).get_IsPresent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate4Impl).get_CveIDs(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate4Impl).CopyToCache(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate4Impl).get_BrowseOnly(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate4Impl).get_WindowsDriverUpdateEntries(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate4Impl).get_PerUser(a0) } },
            ))
        }
    }
}

private fun abiIWindowsDriverUpdate5_67(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 67).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsDriverUpdate5_68(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 68).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IWindowsDriverUpdate5(ptr: COpaquePointer) : IWindowsDriverUpdate4(ptr) {
    fun get_AutoSelection(retval: CPointer<*>?): Int = checkHresult(abiIWindowsDriverUpdate5_67(ptr, retval))
    fun get_AutoSelection(retval: CValuesRef<*>?): Int = memScoped { get_AutoSelection(retval?.getPointer(this)) }
    fun get_AutoDownload(retval: CPointer<*>?): Int = checkHresult(abiIWindowsDriverUpdate5_68(ptr, retval))
    fun get_AutoDownload(retval: CValuesRef<*>?): Int = memScoped { get_AutoDownload(retval?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x70cf5c82u, 0x8642u, 0x42bbu, 0x9dbc0cfd263c6c4fuL)
    }
}

interface IWindowsDriverUpdate5Impl : IWindowsDriverUpdate4Impl {
    fun get_AutoSelection(retval: COpaquePointer?): Int
    fun get_AutoDownload(retval: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x70cf5c82u, 0x8642u, 0x42bbu, 0x9dbc0cfd263c6c4fuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x70cf5c82u, 0x8642u, 0x42bbu, 0x9dbc0cfd263c6c4fuL), guidOf(0x4c6a2bu, 0xc19u, 0x4c69u, 0x9f5ca269b2560db9uL), guidOf(0x49ebd502u, 0x4a96u, 0x41bdu, 0x9e3e4c5057f4250cuL), guidOf(0x615c4269u, 0x7a48u, 0x43bdu, 0x96b7bf6ca27d6c3euL), guidOf(0xb383cd1au, 0x5ce9u, 0x4504u, 0x9f63764b1236f191uL), guidOf(0x6a92b07au, 0xd821u, 0x4682u, 0xb4235c805022cc4duL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate5Impl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate5Impl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate5Impl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate5Impl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate5Impl).get_Title(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate5Impl).get_AutoSelectOnWebSites(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate5Impl).get_BundledUpdates(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate5Impl).get_CanRequireSource(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate5Impl).get_Categories(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate5Impl).get_Deadline(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate5Impl).get_DeltaCompressedContentAvailable(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate5Impl).get_DeltaCompressedContentPreferred(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate5Impl).get_Description(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate5Impl).get_EulaAccepted(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate5Impl).get_EulaText(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate5Impl).get_HandlerID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate5Impl).get_Identity(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate5Impl).get_Image(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate5Impl).get_InstallationBehavior(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate5Impl).get_IsBeta(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate5Impl).get_IsDownloaded(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate5Impl).get_IsHidden(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IWindowsDriverUpdate5Impl).put_IsHidden(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate5Impl).get_IsInstalled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate5Impl).get_IsMandatory(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate5Impl).get_IsUninstallable(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate5Impl).get_Languages(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate5Impl).get_LastDeploymentChangeTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate5Impl).get_MaxDownloadSize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate5Impl).get_MinDownloadSize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate5Impl).get_MoreInfoUrls(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate5Impl).get_MsrcSeverity(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate5Impl).get_RecommendedCpuSpeed(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate5Impl).get_RecommendedHardDiskSpace(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate5Impl).get_RecommendedMemory(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate5Impl).get_ReleaseNotes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate5Impl).get_SecurityBulletinIDs(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate5Impl).get_SupersededUpdateIDs(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate5Impl).get_SupportUrl(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate5Impl).get_Type(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate5Impl).get_UninstallationNotes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate5Impl).get_UninstallationBehavior(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate5Impl).get_UninstallationSteps(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate5Impl).get_KBArticleIDs(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate5Impl).AcceptEula() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate5Impl).get_DeploymentAction(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Short -> implemented(self) { (it as IWindowsDriverUpdate5Impl).CopyFromCache(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate5Impl).get_DownloadPriority(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate5Impl).get_DownloadContents(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate5Impl).get_DriverClass(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate5Impl).get_DriverHardwareID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate5Impl).get_DriverManufacturer(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate5Impl).get_DriverModel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate5Impl).get_DriverProvider(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate5Impl).get_DriverVerDate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate5Impl).get_DeviceProblemNumber(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate5Impl).get_DeviceStatus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate5Impl).get_RebootRequired(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate5Impl).get_IsPresent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate5Impl).get_CveIDs(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate5Impl).CopyToCache(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate5Impl).get_BrowseOnly(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate5Impl).get_WindowsDriverUpdateEntries(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate5Impl).get_PerUser(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate5Impl).get_AutoSelection(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdate5Impl).get_AutoDownload(a0) } },
            ))
        }
    }
}

private fun abiIWindowsDriverUpdateEntry_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsDriverUpdateEntry_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsDriverUpdateEntry_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsDriverUpdateEntry_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsDriverUpdateEntry_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsDriverUpdateEntry_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsDriverUpdateEntry_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsDriverUpdateEntry_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IWindowsDriverUpdateEntry(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_DriverClass(retval: CPointer<*>?): Int = checkHresult(abiIWindowsDriverUpdateEntry_7(ptr, retval))
    fun get_DriverClass(retval: CValuesRef<*>?): Int = memScoped { get_DriverClass(retval?.getPointer(this)) }
    fun get_DriverHardwareID(retval: CPointer<*>?): Int = checkHresult(abiIWindowsDriverUpdateEntry_8(ptr, retval))
    fun get_DriverHardwareID(retval: CValuesRef<*>?): Int = memScoped { get_DriverHardwareID(retval?.getPointer(this)) }
    fun get_DriverManufacturer(retval: CPointer<*>?): Int = checkHresult(abiIWindowsDriverUpdateEntry_9(ptr, retval))
    fun get_DriverManufacturer(retval: CValuesRef<*>?): Int = memScoped { get_DriverManufacturer(retval?.getPointer(this)) }
    fun get_DriverModel(retval: CPointer<*>?): Int = checkHresult(abiIWindowsDriverUpdateEntry_10(ptr, retval))
    fun get_DriverModel(retval: CValuesRef<*>?): Int = memScoped { get_DriverModel(retval?.getPointer(this)) }
    fun get_DriverProvider(retval: CPointer<*>?): Int = checkHresult(abiIWindowsDriverUpdateEntry_11(ptr, retval))
    fun get_DriverProvider(retval: CValuesRef<*>?): Int = memScoped { get_DriverProvider(retval?.getPointer(this)) }
    fun get_DriverVerDate(retval: CPointer<*>?): Int = checkHresult(abiIWindowsDriverUpdateEntry_12(ptr, retval))
    fun get_DriverVerDate(retval: CValuesRef<*>?): Int = memScoped { get_DriverVerDate(retval?.getPointer(this)) }
    fun get_DeviceProblemNumber(retval: CPointer<*>?): Int = checkHresult(abiIWindowsDriverUpdateEntry_13(ptr, retval))
    fun get_DeviceProblemNumber(retval: CValuesRef<*>?): Int = memScoped { get_DeviceProblemNumber(retval?.getPointer(this)) }
    fun get_DeviceStatus(retval: CPointer<*>?): Int = checkHresult(abiIWindowsDriverUpdateEntry_14(ptr, retval))
    fun get_DeviceStatus(retval: CValuesRef<*>?): Int = memScoped { get_DeviceStatus(retval?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xed8bfe40u, 0xa60bu, 0x42eau, 0x9652817dfcfa23ecuL)
    }
}

interface IWindowsDriverUpdateEntryImpl : windows.win32.system.com.IDispatchImpl {
    fun get_DriverClass(retval: COpaquePointer?): Int
    fun get_DriverHardwareID(retval: COpaquePointer?): Int
    fun get_DriverManufacturer(retval: COpaquePointer?): Int
    fun get_DriverModel(retval: COpaquePointer?): Int
    fun get_DriverProvider(retval: COpaquePointer?): Int
    fun get_DriverVerDate(retval: COpaquePointer?): Int
    fun get_DeviceProblemNumber(retval: COpaquePointer?): Int
    fun get_DeviceStatus(retval: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xed8bfe40u, 0xa60bu, 0x42eau, 0x9652817dfcfa23ecuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xed8bfe40u, 0xa60bu, 0x42eau, 0x9652817dfcfa23ecuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdateEntryImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdateEntryImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdateEntryImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdateEntryImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdateEntryImpl).get_DriverClass(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdateEntryImpl).get_DriverHardwareID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdateEntryImpl).get_DriverManufacturer(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdateEntryImpl).get_DriverModel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdateEntryImpl).get_DriverProvider(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdateEntryImpl).get_DriverVerDate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdateEntryImpl).get_DeviceProblemNumber(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdateEntryImpl).get_DeviceStatus(a0) } },
            ))
        }
    }
}

private fun abiIWindowsDriverUpdateEntryCollection_7(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIWindowsDriverUpdateEntryCollection_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsDriverUpdateEntryCollection_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IWindowsDriverUpdateEntryCollection(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Item(index: Int, retval: CPointer<*>?): Int = checkHresult(abiIWindowsDriverUpdateEntryCollection_7(ptr, index, retval))
    fun get_Item(index: Int, retval: CValuesRef<*>?): Int = memScoped { get_Item(index, retval?.getPointer(this)) }
    fun get__NewEnum(retval: CPointer<*>?): Int = checkHresult(abiIWindowsDriverUpdateEntryCollection_8(ptr, retval))
    fun get__NewEnum(retval: CValuesRef<*>?): Int = memScoped { get__NewEnum(retval?.getPointer(this)) }
    fun get_Count(retval: CPointer<*>?): Int = checkHresult(abiIWindowsDriverUpdateEntryCollection_9(ptr, retval))
    fun get_Count(retval: CValuesRef<*>?): Int = memScoped { get_Count(retval?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd521700u, 0xa372u, 0x4befu, 0x828b3d00c10adebduL)
    }
}

interface IWindowsDriverUpdateEntryCollectionImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Item(index: Int, retval: COpaquePointer?): Int
    fun get__NewEnum(retval: COpaquePointer?): Int
    fun get_Count(retval: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd521700u, 0xa372u, 0x4befu, 0x828b3d00c10adebduL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd521700u, 0xa372u, 0x4befu, 0x828b3d00c10adebduL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdateEntryCollectionImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdateEntryCollectionImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdateEntryCollectionImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdateEntryCollectionImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdateEntryCollectionImpl).get_Item(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdateEntryCollectionImpl).get__NewEnum(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDriverUpdateEntryCollectionImpl).get_Count(a0) } },
            ))
        }
    }
}

private fun abiIWindowsUpdateAgentInfo_7(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>, a1: CPointer<*>?): Int = memScoped { method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a1)) }

open class IWindowsUpdateAgentInfo(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun GetInfo(varInfoIdentifier: CValue<windows.win32.system.variant.VARIANT>, retval: CPointer<*>?): Int = checkHresult(abiIWindowsUpdateAgentInfo_7(ptr, varInfoIdentifier, retval))
    fun GetInfo(varInfoIdentifier: CValue<windows.win32.system.variant.VARIANT>, retval: CValuesRef<*>?): Int = memScoped { GetInfo(varInfoIdentifier, retval?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x85713fa1u, 0x7796u, 0x4fa2u, 0xbe3be2d6124dd373uL)
    }
}

interface IWindowsUpdateAgentInfoImpl : windows.win32.system.com.IDispatchImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x85713fa1u, 0x7796u, 0x4fa2u, 0xbe3be2d6124dd373uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x85713fa1u, 0x7796u, 0x4fa2u, 0xbe3be2d6124dd373uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsUpdateAgentInfoImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IWindowsUpdateAgentInfoImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IWindowsUpdateAgentInfoImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IWindowsUpdateAgentInfoImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                null,
            ))
        }
    }
}

val InstallationAgent: CValue<GUID> get() = guidOf(0x317e92fcu, 0x1679u, 0x46fdu, 0xa0b5f08914dd8623uL)

typealias InstallationImpact = Int

const val iiNormal: Int = 0

const val iiMinor: Int = 1

const val iiRequiresExclusiveHandling: Int = 2

typealias InstallationRebootBehavior = Int

const val irbNeverReboots: Int = 0

const val irbAlwaysRequiresReboot: Int = 1

const val irbCanRequestReboot: Int = 2

typealias OperationResultCode = Int

const val orcNotStarted: Int = 0

const val orcInProgress: Int = 1

const val orcSucceeded: Int = 2

const val orcSucceededWithErrors: Int = 3

const val orcFailed: Int = 4

const val orcAborted: Int = 5

typealias SearchScope = Int

const val searchScopeDefault: Int = 0

const val searchScopeMachineOnly: Int = 1

const val searchScopeCurrentUserOnly: Int = 2

const val searchScopeMachineAndCurrentUser: Int = 3

const val searchScopeMachineAndAllUsers: Int = 4

const val searchScopeAllUsers: Int = 5

typealias ServerSelection = Int

const val ssDefault: Int = 0

const val ssManagedServer: Int = 1

const val ssWindowsUpdate: Int = 2

const val ssOthers: Int = 3

val StringCollection: CValue<GUID> get() = guidOf(0x72c97d74u, 0x7c3bu, 0x40aeu, 0xb77dabdb22eba6fbuL)

val SystemInformation: CValue<GUID> get() = guidOf(0xc01b9ba0u, 0xbea7u, 0x41bau, 0xb604d0a36f469133uL)

val UpdateCollection: CValue<GUID> get() = guidOf(0x13639463u, 0xdbu, 0x4646u, 0x803d528026140d88uL)

val UpdateDownloader: CValue<GUID> get() = guidOf(0x5baf654au, 0x5a07u, 0x4264u, 0xa2559ff54c7151e7uL)

typealias UpdateExceptionContext = Int

const val uecGeneral: Int = 1

const val uecWindowsDriver: Int = 2

const val uecWindowsInstaller: Int = 3

const val uecSearchIncomplete: Int = 4

val UpdateInstaller: CValue<GUID> get() = guidOf(0xd2e0fe7fu, 0xd23eu, 0x48e1u, 0x93c06fa8cc346474uL)

typealias UpdateLockdownOption = Int

const val uloForWebsiteAccess: Int = 1

typealias UpdateOperation = Int

const val uoInstallation: Int = 1

const val uoUninstallation: Int = 2

val UpdateSearcher: CValue<GUID> get() = guidOf(0xb699e5e8u, 0x67ffu, 0x4177u, 0x88b03684a3388bfbuL)

val UpdateServiceManager: CValue<GUID> get() = guidOf(0xf8d253d9u, 0x89a4u, 0x4daau, 0x87b61168369f0b21uL)

typealias UpdateServiceOption = Int

const val usoNonVolatileService: Int = 1

typealias UpdateServiceRegistrationState = Int

const val usrsNotRegistered: Int = 1

const val usrsRegistrationPending: Int = 2

const val usrsRegistered: Int = 3

val UpdateSession: CValue<GUID> get() = guidOf(0x4cb43d7fu, 0x7eeeu, 0x4906u, 0x869860da1c38f2feuL)

typealias UpdateType = Int

const val utSoftware: Int = 1

const val utDriver: Int = 2

val WebProxy: CValue<GUID> get() = guidOf(0x650503cfu, 0x9108u, 0x4ddcu, 0xa2ce6c2341e1c582uL)

val WindowsUpdateAgentInfo: CValue<GUID> get() = guidOf(0xc2e88c2fu, 0x6f5bu, 0x4aaau, 0x894b55c847ad3a2duL)

