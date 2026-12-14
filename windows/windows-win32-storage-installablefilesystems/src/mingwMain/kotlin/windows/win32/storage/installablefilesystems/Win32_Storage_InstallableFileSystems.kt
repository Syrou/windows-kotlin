@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.storage.installablefilesystems

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(28)

const val FILTER_NAME_MAX_CHARS: UInt = 0xffu

const val VOLUME_NAME_MAX_CHARS: UInt = 0x400u

const val INSTANCE_NAME_MAX_CHARS: UInt = 0xffu

const val FLTFL_AGGREGATE_INFO_IS_MINIFILTER: UInt = 0x1u

const val FLTFL_AGGREGATE_INFO_IS_LEGACYFILTER: UInt = 0x2u

const val FLTFL_ASI_IS_MINIFILTER: UInt = 0x1u

const val FLTFL_ASI_IS_LEGACYFILTER: UInt = 0x2u

const val FLTFL_VSI_DETACHED_VOLUME: UInt = 0x1u

const val FLTFL_IASI_IS_MINIFILTER: UInt = 0x1u

const val FLTFL_IASI_IS_LEGACYFILTER: UInt = 0x2u

const val FLTFL_IASIM_DETACHED_VOLUME: UInt = 0x1u

const val FLTFL_IASIL_DETACHED_VOLUME: UInt = 0x1u

const val FLT_PORT_FLAG_SYNC_HANDLE: UInt = 0x1u

const val WNNC_NET_MSNET: UInt = 0x10000u

const val WNNC_NET_SMB: UInt = 0x20000u

const val WNNC_NET_NETWARE: UInt = 0x30000u

const val WNNC_NET_VINES: UInt = 0x40000u

const val WNNC_NET_10NET: UInt = 0x50000u

const val WNNC_NET_LOCUS: UInt = 0x60000u

const val WNNC_NET_SUN_PC_NFS: UInt = 0x70000u

const val WNNC_NET_LANSTEP: UInt = 0x80000u

const val WNNC_NET_9TILES: UInt = 0x90000u

const val WNNC_NET_LANTASTIC: UInt = 0xa0000u

const val WNNC_NET_AS400: UInt = 0xb0000u

const val WNNC_NET_FTP_NFS: UInt = 0xc0000u

const val WNNC_NET_PATHWORKS: UInt = 0xd0000u

const val WNNC_NET_LIFENET: UInt = 0xe0000u

const val WNNC_NET_POWERLAN: UInt = 0xf0000u

const val WNNC_NET_BWNFS: UInt = 0x100000u

const val WNNC_NET_COGENT: UInt = 0x110000u

const val WNNC_NET_FARALLON: UInt = 0x120000u

const val WNNC_NET_APPLETALK: UInt = 0x130000u

const val WNNC_NET_INTERGRAPH: UInt = 0x140000u

const val WNNC_NET_SYMFONET: UInt = 0x150000u

const val WNNC_NET_CLEARCASE: UInt = 0x160000u

const val WNNC_NET_FRONTIER: UInt = 0x170000u

const val WNNC_NET_BMC: UInt = 0x180000u

const val WNNC_NET_DCE: UInt = 0x190000u

const val WNNC_NET_AVID: UInt = 0x1a0000u

const val WNNC_NET_DOCUSPACE: UInt = 0x1b0000u

const val WNNC_NET_MANGOSOFT: UInt = 0x1c0000u

const val WNNC_NET_SERNET: UInt = 0x1d0000u

const val WNNC_NET_RIVERFRONT1: UInt = 0x1e0000u

const val WNNC_NET_RIVERFRONT2: UInt = 0x1f0000u

const val WNNC_NET_DECORB: UInt = 0x200000u

const val WNNC_NET_PROTSTOR: UInt = 0x210000u

const val WNNC_NET_FJ_REDIR: UInt = 0x220000u

const val WNNC_NET_DISTINCT: UInt = 0x230000u

const val WNNC_NET_TWINS: UInt = 0x240000u

const val WNNC_NET_RDR2SAMPLE: UInt = 0x250000u

const val WNNC_NET_CSC: UInt = 0x260000u

const val WNNC_NET_3IN1: UInt = 0x270000u

const val WNNC_NET_EXTENDNET: UInt = 0x290000u

const val WNNC_NET_STAC: UInt = 0x2a0000u

const val WNNC_NET_FOXBAT: UInt = 0x2b0000u

const val WNNC_NET_YAHOO: UInt = 0x2c0000u

const val WNNC_NET_EXIFS: UInt = 0x2d0000u

const val WNNC_NET_DAV: UInt = 0x2e0000u

const val WNNC_NET_KNOWARE: UInt = 0x2f0000u

const val WNNC_NET_OBJECT_DIRE: UInt = 0x300000u

const val WNNC_NET_MASFAX: UInt = 0x310000u

const val WNNC_NET_HOB_NFS: UInt = 0x320000u

const val WNNC_NET_SHIVA: UInt = 0x330000u

const val WNNC_NET_IBMAL: UInt = 0x340000u

const val WNNC_NET_LOCK: UInt = 0x350000u

const val WNNC_NET_TERMSRV: UInt = 0x360000u

const val WNNC_NET_SRT: UInt = 0x370000u

const val WNNC_NET_QUINCY: UInt = 0x380000u

const val WNNC_NET_OPENAFS: UInt = 0x390000u

const val WNNC_NET_AVID1: UInt = 0x3a0000u

const val WNNC_NET_DFS: UInt = 0x3b0000u

const val WNNC_NET_KWNP: UInt = 0x3c0000u

const val WNNC_NET_ZENWORKS: UInt = 0x3d0000u

const val WNNC_NET_DRIVEONWEB: UInt = 0x3e0000u

const val WNNC_NET_VMWARE: UInt = 0x3f0000u

const val WNNC_NET_RSFX: UInt = 0x400000u

const val WNNC_NET_MFILES: UInt = 0x410000u

const val WNNC_NET_MS_NFS: UInt = 0x420000u

const val WNNC_NET_GOOGLE: UInt = 0x430000u

const val WNNC_NET_NDFS: UInt = 0x440000u

const val WNNC_NET_DOCUSHARE: UInt = 0x450000u

const val WNNC_NET_AURISTOR_FS: UInt = 0x460000u

const val WNNC_NET_SECUREAGENT: UInt = 0x470000u

const val WNNC_NET_9P: UInt = 0x480000u

const val WNNC_CRED_MANAGER: UInt = 0xffff0000u

const val WNNC_NET_LANMAN: UInt = 0x20000u

fun FilterLoad(lpFilterName: CPointer<*>?): Int = proc(procs, 0, "FLTLIB.dll", "FilterLoad").toCPointer<CFunction<(Long) -> Int>>()!!(address(lpFilterName))

fun FilterLoad(lpFilterName: CValuesRef<*>?): Int = memScoped { FilterLoad(lpFilterName?.getPointer(this)) }

fun FilterUnload(lpFilterName: CPointer<*>?): Int = proc(procs, 1, "FLTLIB.dll", "FilterUnload").toCPointer<CFunction<(Long) -> Int>>()!!(address(lpFilterName))

fun FilterUnload(lpFilterName: CValuesRef<*>?): Int = memScoped { FilterUnload(lpFilterName?.getPointer(this)) }

fun FilterCreate(lpFilterName: CPointer<*>?, hFilter: CPointer<*>?): Int = proc(procs, 2, "FLTLIB.dll", "FilterCreate").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(lpFilterName), address(hFilter))

fun FilterCreate(lpFilterName: CValuesRef<*>?, hFilter: CValuesRef<*>?): Int = memScoped { FilterCreate(lpFilterName?.getPointer(this), hFilter?.getPointer(this)) }

fun FilterClose(hFilter: Long): Int = proc(procs, 3, "FLTLIB.dll", "FilterClose").toCPointer<CFunction<(Long) -> Int>>()!!(hFilter)

fun FilterInstanceCreate(lpFilterName: CPointer<*>?, lpVolumeName: CPointer<*>?, lpInstanceName: CPointer<*>?, hInstance: CPointer<*>?): Int = proc(procs, 4, "FLTLIB.dll", "FilterInstanceCreate").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(lpFilterName), address(lpVolumeName), address(lpInstanceName), address(hInstance))

fun FilterInstanceCreate(lpFilterName: CValuesRef<*>?, lpVolumeName: CValuesRef<*>?, lpInstanceName: CValuesRef<*>?, hInstance: CValuesRef<*>?): Int = memScoped { FilterInstanceCreate(lpFilterName?.getPointer(this), lpVolumeName?.getPointer(this), lpInstanceName?.getPointer(this), hInstance?.getPointer(this)) }

fun FilterInstanceClose(hInstance: Long): Int = proc(procs, 5, "FLTLIB.dll", "FilterInstanceClose").toCPointer<CFunction<(Long) -> Int>>()!!(hInstance)

fun FilterAttach(lpFilterName: CPointer<*>?, lpVolumeName: CPointer<*>?, lpInstanceName: CPointer<*>?, dwCreatedInstanceNameLength: UInt, lpCreatedInstanceName: CPointer<*>?): Int = proc(procs, 6, "FLTLIB.dll", "FilterAttach").toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(lpFilterName), address(lpVolumeName), address(lpInstanceName), dwCreatedInstanceNameLength.toInt(), address(lpCreatedInstanceName))

fun FilterAttach(lpFilterName: CValuesRef<*>?, lpVolumeName: CValuesRef<*>?, lpInstanceName: CValuesRef<*>?, dwCreatedInstanceNameLength: UInt, lpCreatedInstanceName: CValuesRef<*>?): Int = memScoped { FilterAttach(lpFilterName?.getPointer(this), lpVolumeName?.getPointer(this), lpInstanceName?.getPointer(this), dwCreatedInstanceNameLength, lpCreatedInstanceName?.getPointer(this)) }

fun FilterAttachAtAltitude(lpFilterName: CPointer<*>?, lpVolumeName: CPointer<*>?, lpAltitude: CPointer<*>?, lpInstanceName: CPointer<*>?, dwCreatedInstanceNameLength: UInt, lpCreatedInstanceName: CPointer<*>?): Int = proc(procs, 7, "FLTLIB.dll", "FilterAttachAtAltitude").toCPointer<CFunction<(Long, Long, Long, Long, Int, Long) -> Int>>()!!(address(lpFilterName), address(lpVolumeName), address(lpAltitude), address(lpInstanceName), dwCreatedInstanceNameLength.toInt(), address(lpCreatedInstanceName))

fun FilterAttachAtAltitude(lpFilterName: CValuesRef<*>?, lpVolumeName: CValuesRef<*>?, lpAltitude: CValuesRef<*>?, lpInstanceName: CValuesRef<*>?, dwCreatedInstanceNameLength: UInt, lpCreatedInstanceName: CValuesRef<*>?): Int = memScoped { FilterAttachAtAltitude(lpFilterName?.getPointer(this), lpVolumeName?.getPointer(this), lpAltitude?.getPointer(this), lpInstanceName?.getPointer(this), dwCreatedInstanceNameLength, lpCreatedInstanceName?.getPointer(this)) }

fun FilterDetach(lpFilterName: CPointer<*>?, lpVolumeName: CPointer<*>?, lpInstanceName: CPointer<*>?): Int = proc(procs, 8, "FLTLIB.dll", "FilterDetach").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(lpFilterName), address(lpVolumeName), address(lpInstanceName))

fun FilterDetach(lpFilterName: CValuesRef<*>?, lpVolumeName: CValuesRef<*>?, lpInstanceName: CValuesRef<*>?): Int = memScoped { FilterDetach(lpFilterName?.getPointer(this), lpVolumeName?.getPointer(this), lpInstanceName?.getPointer(this)) }

fun FilterFindFirst(dwInformationClass: Int, lpBuffer: CPointer<*>?, dwBufferSize: UInt, lpBytesReturned: CPointer<*>?, lpFilterFind: CPointer<*>?): Int = proc(procs, 9, "FLTLIB.dll", "FilterFindFirst").toCPointer<CFunction<(Int, Long, Int, Long, Long) -> Int>>()!!(dwInformationClass, address(lpBuffer), dwBufferSize.toInt(), address(lpBytesReturned), address(lpFilterFind))

fun FilterFindFirst(dwInformationClass: Int, lpBuffer: CValuesRef<*>?, dwBufferSize: UInt, lpBytesReturned: CValuesRef<*>?, lpFilterFind: CValuesRef<*>?): Int = memScoped { FilterFindFirst(dwInformationClass, lpBuffer?.getPointer(this), dwBufferSize, lpBytesReturned?.getPointer(this), lpFilterFind?.getPointer(this)) }

fun FilterFindNext(hFilterFind: CPointer<*>?, dwInformationClass: Int, lpBuffer: CPointer<*>?, dwBufferSize: UInt, lpBytesReturned: CPointer<*>?): Int = proc(procs, 10, "FLTLIB.dll", "FilterFindNext").toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(hFilterFind), dwInformationClass, address(lpBuffer), dwBufferSize.toInt(), address(lpBytesReturned))

fun FilterFindNext(hFilterFind: CValuesRef<*>?, dwInformationClass: Int, lpBuffer: CValuesRef<*>?, dwBufferSize: UInt, lpBytesReturned: CValuesRef<*>?): Int = memScoped { FilterFindNext(hFilterFind?.getPointer(this), dwInformationClass, lpBuffer?.getPointer(this), dwBufferSize, lpBytesReturned?.getPointer(this)) }

fun FilterFindClose(hFilterFind: CPointer<*>?): Int = proc(procs, 11, "FLTLIB.dll", "FilterFindClose").toCPointer<CFunction<(Long) -> Int>>()!!(address(hFilterFind))

fun FilterFindClose(hFilterFind: CValuesRef<*>?): Int = memScoped { FilterFindClose(hFilterFind?.getPointer(this)) }

fun FilterVolumeFindFirst(dwInformationClass: Int, lpBuffer: CPointer<*>?, dwBufferSize: UInt, lpBytesReturned: CPointer<*>?, lpVolumeFind: CPointer<*>?): Int = proc(procs, 12, "FLTLIB.dll", "FilterVolumeFindFirst").toCPointer<CFunction<(Int, Long, Int, Long, Long) -> Int>>()!!(dwInformationClass, address(lpBuffer), dwBufferSize.toInt(), address(lpBytesReturned), address(lpVolumeFind))

fun FilterVolumeFindFirst(dwInformationClass: Int, lpBuffer: CValuesRef<*>?, dwBufferSize: UInt, lpBytesReturned: CValuesRef<*>?, lpVolumeFind: CValuesRef<*>?): Int = memScoped { FilterVolumeFindFirst(dwInformationClass, lpBuffer?.getPointer(this), dwBufferSize, lpBytesReturned?.getPointer(this), lpVolumeFind?.getPointer(this)) }

fun FilterVolumeFindNext(hVolumeFind: CPointer<*>?, dwInformationClass: Int, lpBuffer: CPointer<*>?, dwBufferSize: UInt, lpBytesReturned: CPointer<*>?): Int = proc(procs, 13, "FLTLIB.dll", "FilterVolumeFindNext").toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(hVolumeFind), dwInformationClass, address(lpBuffer), dwBufferSize.toInt(), address(lpBytesReturned))

fun FilterVolumeFindNext(hVolumeFind: CValuesRef<*>?, dwInformationClass: Int, lpBuffer: CValuesRef<*>?, dwBufferSize: UInt, lpBytesReturned: CValuesRef<*>?): Int = memScoped { FilterVolumeFindNext(hVolumeFind?.getPointer(this), dwInformationClass, lpBuffer?.getPointer(this), dwBufferSize, lpBytesReturned?.getPointer(this)) }

fun FilterVolumeFindClose(hVolumeFind: CPointer<*>?): Int = proc(procs, 14, "FLTLIB.dll", "FilterVolumeFindClose").toCPointer<CFunction<(Long) -> Int>>()!!(address(hVolumeFind))

fun FilterVolumeFindClose(hVolumeFind: CValuesRef<*>?): Int = memScoped { FilterVolumeFindClose(hVolumeFind?.getPointer(this)) }

fun FilterInstanceFindFirst(lpFilterName: CPointer<*>?, dwInformationClass: Int, lpBuffer: CPointer<*>?, dwBufferSize: UInt, lpBytesReturned: CPointer<*>?, lpFilterInstanceFind: CPointer<*>?): Int = proc(procs, 15, "FLTLIB.dll", "FilterInstanceFindFirst").toCPointer<CFunction<(Long, Int, Long, Int, Long, Long) -> Int>>()!!(address(lpFilterName), dwInformationClass, address(lpBuffer), dwBufferSize.toInt(), address(lpBytesReturned), address(lpFilterInstanceFind))

fun FilterInstanceFindFirst(lpFilterName: CValuesRef<*>?, dwInformationClass: Int, lpBuffer: CValuesRef<*>?, dwBufferSize: UInt, lpBytesReturned: CValuesRef<*>?, lpFilterInstanceFind: CValuesRef<*>?): Int = memScoped { FilterInstanceFindFirst(lpFilterName?.getPointer(this), dwInformationClass, lpBuffer?.getPointer(this), dwBufferSize, lpBytesReturned?.getPointer(this), lpFilterInstanceFind?.getPointer(this)) }

fun FilterInstanceFindNext(hFilterInstanceFind: CPointer<*>?, dwInformationClass: Int, lpBuffer: CPointer<*>?, dwBufferSize: UInt, lpBytesReturned: CPointer<*>?): Int = proc(procs, 16, "FLTLIB.dll", "FilterInstanceFindNext").toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(hFilterInstanceFind), dwInformationClass, address(lpBuffer), dwBufferSize.toInt(), address(lpBytesReturned))

fun FilterInstanceFindNext(hFilterInstanceFind: CValuesRef<*>?, dwInformationClass: Int, lpBuffer: CValuesRef<*>?, dwBufferSize: UInt, lpBytesReturned: CValuesRef<*>?): Int = memScoped { FilterInstanceFindNext(hFilterInstanceFind?.getPointer(this), dwInformationClass, lpBuffer?.getPointer(this), dwBufferSize, lpBytesReturned?.getPointer(this)) }

fun FilterInstanceFindClose(hFilterInstanceFind: CPointer<*>?): Int = proc(procs, 17, "FLTLIB.dll", "FilterInstanceFindClose").toCPointer<CFunction<(Long) -> Int>>()!!(address(hFilterInstanceFind))

fun FilterInstanceFindClose(hFilterInstanceFind: CValuesRef<*>?): Int = memScoped { FilterInstanceFindClose(hFilterInstanceFind?.getPointer(this)) }

fun FilterVolumeInstanceFindFirst(lpVolumeName: CPointer<*>?, dwInformationClass: Int, lpBuffer: CPointer<*>?, dwBufferSize: UInt, lpBytesReturned: CPointer<*>?, lpVolumeInstanceFind: CPointer<*>?): Int = proc(procs, 18, "FLTLIB.dll", "FilterVolumeInstanceFindFirst").toCPointer<CFunction<(Long, Int, Long, Int, Long, Long) -> Int>>()!!(address(lpVolumeName), dwInformationClass, address(lpBuffer), dwBufferSize.toInt(), address(lpBytesReturned), address(lpVolumeInstanceFind))

fun FilterVolumeInstanceFindFirst(lpVolumeName: CValuesRef<*>?, dwInformationClass: Int, lpBuffer: CValuesRef<*>?, dwBufferSize: UInt, lpBytesReturned: CValuesRef<*>?, lpVolumeInstanceFind: CValuesRef<*>?): Int = memScoped { FilterVolumeInstanceFindFirst(lpVolumeName?.getPointer(this), dwInformationClass, lpBuffer?.getPointer(this), dwBufferSize, lpBytesReturned?.getPointer(this), lpVolumeInstanceFind?.getPointer(this)) }

fun FilterVolumeInstanceFindNext(hVolumeInstanceFind: CPointer<*>?, dwInformationClass: Int, lpBuffer: CPointer<*>?, dwBufferSize: UInt, lpBytesReturned: CPointer<*>?): Int = proc(procs, 19, "FLTLIB.dll", "FilterVolumeInstanceFindNext").toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(hVolumeInstanceFind), dwInformationClass, address(lpBuffer), dwBufferSize.toInt(), address(lpBytesReturned))

fun FilterVolumeInstanceFindNext(hVolumeInstanceFind: CValuesRef<*>?, dwInformationClass: Int, lpBuffer: CValuesRef<*>?, dwBufferSize: UInt, lpBytesReturned: CValuesRef<*>?): Int = memScoped { FilterVolumeInstanceFindNext(hVolumeInstanceFind?.getPointer(this), dwInformationClass, lpBuffer?.getPointer(this), dwBufferSize, lpBytesReturned?.getPointer(this)) }

fun FilterVolumeInstanceFindClose(hVolumeInstanceFind: CPointer<*>?): Int = proc(procs, 20, "FLTLIB.dll", "FilterVolumeInstanceFindClose").toCPointer<CFunction<(Long) -> Int>>()!!(address(hVolumeInstanceFind))

fun FilterVolumeInstanceFindClose(hVolumeInstanceFind: CValuesRef<*>?): Int = memScoped { FilterVolumeInstanceFindClose(hVolumeInstanceFind?.getPointer(this)) }

fun FilterGetInformation(hFilter: Long, dwInformationClass: Int, lpBuffer: CPointer<*>?, dwBufferSize: UInt, lpBytesReturned: CPointer<*>?): Int = proc(procs, 21, "FLTLIB.dll", "FilterGetInformation").toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(hFilter, dwInformationClass, address(lpBuffer), dwBufferSize.toInt(), address(lpBytesReturned))

fun FilterGetInformation(hFilter: Long, dwInformationClass: Int, lpBuffer: CValuesRef<*>?, dwBufferSize: UInt, lpBytesReturned: CValuesRef<*>?): Int = memScoped { FilterGetInformation(hFilter, dwInformationClass, lpBuffer?.getPointer(this), dwBufferSize, lpBytesReturned?.getPointer(this)) }

fun FilterInstanceGetInformation(hInstance: Long, dwInformationClass: Int, lpBuffer: CPointer<*>?, dwBufferSize: UInt, lpBytesReturned: CPointer<*>?): Int = proc(procs, 22, "FLTLIB.dll", "FilterInstanceGetInformation").toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(hInstance, dwInformationClass, address(lpBuffer), dwBufferSize.toInt(), address(lpBytesReturned))

fun FilterInstanceGetInformation(hInstance: Long, dwInformationClass: Int, lpBuffer: CValuesRef<*>?, dwBufferSize: UInt, lpBytesReturned: CValuesRef<*>?): Int = memScoped { FilterInstanceGetInformation(hInstance, dwInformationClass, lpBuffer?.getPointer(this), dwBufferSize, lpBytesReturned?.getPointer(this)) }

fun FilterConnectCommunicationPort(lpPortName: CPointer<*>?, dwOptions: UInt, lpContext: CPointer<*>?, wSizeOfContext: UShort, lpSecurityAttributes: CPointer<*>?, hPort: CPointer<*>?): Int = proc(procs, 23, "FLTLIB.dll", "FilterConnectCommunicationPort").toCPointer<CFunction<(Long, Int, Long, Int, Long, Long) -> Int>>()!!(address(lpPortName), dwOptions.toInt(), address(lpContext), wSizeOfContext.toInt(), address(lpSecurityAttributes), address(hPort))

fun FilterConnectCommunicationPort(lpPortName: CValuesRef<*>?, dwOptions: UInt, lpContext: CValuesRef<*>?, wSizeOfContext: UShort, lpSecurityAttributes: CValuesRef<*>?, hPort: CValuesRef<*>?): Int = memScoped { FilterConnectCommunicationPort(lpPortName?.getPointer(this), dwOptions, lpContext?.getPointer(this), wSizeOfContext, lpSecurityAttributes?.getPointer(this), hPort?.getPointer(this)) }

fun FilterSendMessage(hPort: CPointer<*>?, lpInBuffer: CPointer<*>?, dwInBufferSize: UInt, lpOutBuffer: CPointer<*>?, dwOutBufferSize: UInt, lpBytesReturned: CPointer<*>?): Int = proc(procs, 24, "FLTLIB.dll", "FilterSendMessage").toCPointer<CFunction<(Long, Long, Int, Long, Int, Long) -> Int>>()!!(address(hPort), address(lpInBuffer), dwInBufferSize.toInt(), address(lpOutBuffer), dwOutBufferSize.toInt(), address(lpBytesReturned))

fun FilterSendMessage(hPort: CValuesRef<*>?, lpInBuffer: CValuesRef<*>?, dwInBufferSize: UInt, lpOutBuffer: CValuesRef<*>?, dwOutBufferSize: UInt, lpBytesReturned: CValuesRef<*>?): Int = memScoped { FilterSendMessage(hPort?.getPointer(this), lpInBuffer?.getPointer(this), dwInBufferSize, lpOutBuffer?.getPointer(this), dwOutBufferSize, lpBytesReturned?.getPointer(this)) }

fun FilterGetMessage(hPort: CPointer<*>?, lpMessageBuffer: CPointer<*>?, dwMessageBufferSize: UInt, lpOverlapped: CPointer<*>?): Int = proc(procs, 25, "FLTLIB.dll", "FilterGetMessage").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(hPort), address(lpMessageBuffer), dwMessageBufferSize.toInt(), address(lpOverlapped))

fun FilterGetMessage(hPort: CValuesRef<*>?, lpMessageBuffer: CValuesRef<*>?, dwMessageBufferSize: UInt, lpOverlapped: CValuesRef<*>?): Int = memScoped { FilterGetMessage(hPort?.getPointer(this), lpMessageBuffer?.getPointer(this), dwMessageBufferSize, lpOverlapped?.getPointer(this)) }

fun FilterReplyMessage(hPort: CPointer<*>?, lpReplyBuffer: CPointer<*>?, dwReplyBufferSize: UInt): Int = proc(procs, 26, "FLTLIB.dll", "FilterReplyMessage").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(hPort), address(lpReplyBuffer), dwReplyBufferSize.toInt())

fun FilterReplyMessage(hPort: CValuesRef<*>?, lpReplyBuffer: CValuesRef<*>?, dwReplyBufferSize: UInt): Int = memScoped { FilterReplyMessage(hPort?.getPointer(this), lpReplyBuffer?.getPointer(this), dwReplyBufferSize) }

fun FilterGetDosName(lpVolumeName: CPointer<*>?, lpDosName: CPointer<*>?, dwDosNameBufferSize: UInt): Int = proc(procs, 27, "FLTLIB.dll", "FilterGetDosName").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(lpVolumeName), address(lpDosName), dwDosNameBufferSize.toInt())

fun FilterGetDosName(lpVolumeName: CValuesRef<*>?, lpDosName: CValuesRef<*>?, dwDosNameBufferSize: UInt): Int = memScoped { FilterGetDosName(lpVolumeName?.getPointer(this), lpDosName?.getPointer(this), dwDosNameBufferSize) }

class FILTER_AGGREGATE_BASIC_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    class _Type_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(16, 4)

        class _MiniFilter_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(16, 4)

            var FrameID: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
            var NumberOfInstances: UInt
                get() = memberAt<UIntVar>(4L).value
                set(value) {
                    memberAt<UIntVar>(4L).value = value
                }
            var FilterNameLength: UShort
                get() = memberAt<UShortVar>(8L).value
                set(value) {
                    memberAt<UShortVar>(8L).value = value
                }
            var FilterNameBufferOffset: UShort
                get() = memberAt<UShortVar>(10L).value
                set(value) {
                    memberAt<UShortVar>(10L).value = value
                }
            var FilterAltitudeLength: UShort
                get() = memberAt<UShortVar>(12L).value
                set(value) {
                    memberAt<UShortVar>(12L).value = value
                }
            var FilterAltitudeBufferOffset: UShort
                get() = memberAt<UShortVar>(14L).value
                set(value) {
                    memberAt<UShortVar>(14L).value = value
                }
        }

        class _LegacyFilter_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(4, 2)

            var FilterNameLength: UShort
                get() = memberAt<UShortVar>(0L).value
                set(value) {
                    memberAt<UShortVar>(0L).value = value
                }
            var FilterNameBufferOffset: UShort
                get() = memberAt<UShortVar>(2L).value
                set(value) {
                    memberAt<UShortVar>(2L).value = value
                }
        }

        val MiniFilter: _MiniFilter_e__Struct get() = memberAt(0L)
        val LegacyFilter: _LegacyFilter_e__Struct get() = memberAt(0L)
    }

    var NextEntryOffset: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val Type: _Type_e__Union get() = memberAt(8L)
}

class FILTER_AGGREGATE_STANDARD_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(28, 4)

    class _Type_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(20, 4)

        class _MiniFilter_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(20, 4)

            var Flags: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
            var FrameID: UInt
                get() = memberAt<UIntVar>(4L).value
                set(value) {
                    memberAt<UIntVar>(4L).value = value
                }
            var NumberOfInstances: UInt
                get() = memberAt<UIntVar>(8L).value
                set(value) {
                    memberAt<UIntVar>(8L).value = value
                }
            var FilterNameLength: UShort
                get() = memberAt<UShortVar>(12L).value
                set(value) {
                    memberAt<UShortVar>(12L).value = value
                }
            var FilterNameBufferOffset: UShort
                get() = memberAt<UShortVar>(14L).value
                set(value) {
                    memberAt<UShortVar>(14L).value = value
                }
            var FilterAltitudeLength: UShort
                get() = memberAt<UShortVar>(16L).value
                set(value) {
                    memberAt<UShortVar>(16L).value = value
                }
            var FilterAltitudeBufferOffset: UShort
                get() = memberAt<UShortVar>(18L).value
                set(value) {
                    memberAt<UShortVar>(18L).value = value
                }
        }

        class _LegacyFilter_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(12, 4)

            var Flags: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
            var FilterNameLength: UShort
                get() = memberAt<UShortVar>(4L).value
                set(value) {
                    memberAt<UShortVar>(4L).value = value
                }
            var FilterNameBufferOffset: UShort
                get() = memberAt<UShortVar>(6L).value
                set(value) {
                    memberAt<UShortVar>(6L).value = value
                }
            var FilterAltitudeLength: UShort
                get() = memberAt<UShortVar>(8L).value
                set(value) {
                    memberAt<UShortVar>(8L).value = value
                }
            var FilterAltitudeBufferOffset: UShort
                get() = memberAt<UShortVar>(10L).value
                set(value) {
                    memberAt<UShortVar>(10L).value = value
                }
        }

        val MiniFilter: _MiniFilter_e__Struct get() = memberAt(0L)
        val LegacyFilter: _LegacyFilter_e__Struct get() = memberAt(0L)
    }

    var NextEntryOffset: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val Type: _Type_e__Union get() = memberAt(8L)
}

class FILTER_FULL_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var NextEntryOffset: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var FrameID: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var NumberOfInstances: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var FilterNameLength: UShort
        get() = memberAt<UShortVar>(12L).value
        set(value) {
            memberAt<UShortVar>(12L).value = value
        }
    val FilterNameBuffer: CPointer<UShortVar> get() = arrayMemberAt(14L)
}

typealias FILTER_INFORMATION_CLASS = Int

const val FilterFullInformation: Int = 0

const val FilterAggregateBasicInformation: Int = 1

const val FilterAggregateStandardInformation: Int = 2

class FILTER_MESSAGE_HEADER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var ReplyLength: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var MessageId: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
}

class FILTER_REPLY_HEADER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var Status: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var MessageId: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
}

class FILTER_VOLUME_BASIC_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 2)

    var FilterVolumeNameLength: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    val FilterVolumeName: CPointer<UShortVar> get() = arrayMemberAt(2L)
}

typealias FILTER_VOLUME_INFORMATION_CLASS = Int

const val FilterVolumeBasicInformation: Int = 0

const val FilterVolumeStandardInformation: Int = 1

class FILTER_VOLUME_STANDARD_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    var NextEntryOffset: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var FrameID: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var FileSystemType: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var FilterVolumeNameLength: UShort
        get() = memberAt<UShortVar>(16L).value
        set(value) {
            memberAt<UShortVar>(16L).value = value
        }
    val FilterVolumeName: CPointer<UShortVar> get() = arrayMemberAt(18L)
}

typealias FLT_FILESYSTEM_TYPE = Int

const val FLT_FSTYPE_UNKNOWN: Int = 0

const val FLT_FSTYPE_RAW: Int = 1

const val FLT_FSTYPE_NTFS: Int = 2

const val FLT_FSTYPE_FAT: Int = 3

const val FLT_FSTYPE_CDFS: Int = 4

const val FLT_FSTYPE_UDFS: Int = 5

const val FLT_FSTYPE_LANMAN: Int = 6

const val FLT_FSTYPE_WEBDAV: Int = 7

const val FLT_FSTYPE_RDPDR: Int = 8

const val FLT_FSTYPE_NFS: Int = 9

const val FLT_FSTYPE_MS_NETWARE: Int = 10

const val FLT_FSTYPE_NETWARE: Int = 11

const val FLT_FSTYPE_BSUDF: Int = 12

const val FLT_FSTYPE_MUP: Int = 13

const val FLT_FSTYPE_RSFX: Int = 14

const val FLT_FSTYPE_ROXIO_UDF1: Int = 15

const val FLT_FSTYPE_ROXIO_UDF2: Int = 16

const val FLT_FSTYPE_ROXIO_UDF3: Int = 17

const val FLT_FSTYPE_TACIT: Int = 18

const val FLT_FSTYPE_FS_REC: Int = 19

const val FLT_FSTYPE_INCD: Int = 20

const val FLT_FSTYPE_INCD_FAT: Int = 21

const val FLT_FSTYPE_EXFAT: Int = 22

const val FLT_FSTYPE_PSFS: Int = 23

const val FLT_FSTYPE_GPFS: Int = 24

const val FLT_FSTYPE_NPFS: Int = 25

const val FLT_FSTYPE_MSFS: Int = 26

const val FLT_FSTYPE_CSVFS: Int = 27

const val FLT_FSTYPE_REFS: Int = 28

const val FLT_FSTYPE_OPENAFS: Int = 29

const val FLT_FSTYPE_CIMFS: Int = 30

typealias HFILTER = Long

typealias HFILTER_INSTANCE = Long

class INSTANCE_AGGREGATE_STANDARD_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 4)

    class _Type_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(32, 4)

        class _MiniFilter_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(32, 4)

            var Flags: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
            var FrameID: UInt
                get() = memberAt<UIntVar>(4L).value
                set(value) {
                    memberAt<UIntVar>(4L).value = value
                }
            var VolumeFileSystemType: Int
                get() = memberAt<IntVar>(8L).value
                set(value) {
                    memberAt<IntVar>(8L).value = value
                }
            var InstanceNameLength: UShort
                get() = memberAt<UShortVar>(12L).value
                set(value) {
                    memberAt<UShortVar>(12L).value = value
                }
            var InstanceNameBufferOffset: UShort
                get() = memberAt<UShortVar>(14L).value
                set(value) {
                    memberAt<UShortVar>(14L).value = value
                }
            var AltitudeLength: UShort
                get() = memberAt<UShortVar>(16L).value
                set(value) {
                    memberAt<UShortVar>(16L).value = value
                }
            var AltitudeBufferOffset: UShort
                get() = memberAt<UShortVar>(18L).value
                set(value) {
                    memberAt<UShortVar>(18L).value = value
                }
            var VolumeNameLength: UShort
                get() = memberAt<UShortVar>(20L).value
                set(value) {
                    memberAt<UShortVar>(20L).value = value
                }
            var VolumeNameBufferOffset: UShort
                get() = memberAt<UShortVar>(22L).value
                set(value) {
                    memberAt<UShortVar>(22L).value = value
                }
            var FilterNameLength: UShort
                get() = memberAt<UShortVar>(24L).value
                set(value) {
                    memberAt<UShortVar>(24L).value = value
                }
            var FilterNameBufferOffset: UShort
                get() = memberAt<UShortVar>(26L).value
                set(value) {
                    memberAt<UShortVar>(26L).value = value
                }
            var SupportedFeatures: UInt
                get() = memberAt<UIntVar>(28L).value
                set(value) {
                    memberAt<UIntVar>(28L).value = value
                }
        }

        class _LegacyFilter_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(20, 4)

            var Flags: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
            var AltitudeLength: UShort
                get() = memberAt<UShortVar>(4L).value
                set(value) {
                    memberAt<UShortVar>(4L).value = value
                }
            var AltitudeBufferOffset: UShort
                get() = memberAt<UShortVar>(6L).value
                set(value) {
                    memberAt<UShortVar>(6L).value = value
                }
            var VolumeNameLength: UShort
                get() = memberAt<UShortVar>(8L).value
                set(value) {
                    memberAt<UShortVar>(8L).value = value
                }
            var VolumeNameBufferOffset: UShort
                get() = memberAt<UShortVar>(10L).value
                set(value) {
                    memberAt<UShortVar>(10L).value = value
                }
            var FilterNameLength: UShort
                get() = memberAt<UShortVar>(12L).value
                set(value) {
                    memberAt<UShortVar>(12L).value = value
                }
            var FilterNameBufferOffset: UShort
                get() = memberAt<UShortVar>(14L).value
                set(value) {
                    memberAt<UShortVar>(14L).value = value
                }
            var SupportedFeatures: UInt
                get() = memberAt<UIntVar>(16L).value
                set(value) {
                    memberAt<UIntVar>(16L).value = value
                }
        }

        val MiniFilter: _MiniFilter_e__Struct get() = memberAt(0L)
        val LegacyFilter: _LegacyFilter_e__Struct get() = memberAt(0L)
    }

    var NextEntryOffset: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val Type: _Type_e__Union get() = memberAt(8L)
}

class INSTANCE_BASIC_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var NextEntryOffset: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var InstanceNameLength: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    var InstanceNameBufferOffset: UShort
        get() = memberAt<UShortVar>(6L).value
        set(value) {
            memberAt<UShortVar>(6L).value = value
        }
}

class INSTANCE_FULL_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    var NextEntryOffset: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var InstanceNameLength: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    var InstanceNameBufferOffset: UShort
        get() = memberAt<UShortVar>(6L).value
        set(value) {
            memberAt<UShortVar>(6L).value = value
        }
    var AltitudeLength: UShort
        get() = memberAt<UShortVar>(8L).value
        set(value) {
            memberAt<UShortVar>(8L).value = value
        }
    var AltitudeBufferOffset: UShort
        get() = memberAt<UShortVar>(10L).value
        set(value) {
            memberAt<UShortVar>(10L).value = value
        }
    var VolumeNameLength: UShort
        get() = memberAt<UShortVar>(12L).value
        set(value) {
            memberAt<UShortVar>(12L).value = value
        }
    var VolumeNameBufferOffset: UShort
        get() = memberAt<UShortVar>(14L).value
        set(value) {
            memberAt<UShortVar>(14L).value = value
        }
    var FilterNameLength: UShort
        get() = memberAt<UShortVar>(16L).value
        set(value) {
            memberAt<UShortVar>(16L).value = value
        }
    var FilterNameBufferOffset: UShort
        get() = memberAt<UShortVar>(18L).value
        set(value) {
            memberAt<UShortVar>(18L).value = value
        }
}

typealias INSTANCE_INFORMATION_CLASS = Int

const val InstanceBasicInformation: Int = 0

const val InstancePartialInformation: Int = 1

const val InstanceFullInformation: Int = 2

const val InstanceAggregateStandardInformation: Int = 3

class INSTANCE_PARTIAL_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var NextEntryOffset: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var InstanceNameLength: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    var InstanceNameBufferOffset: UShort
        get() = memberAt<UShortVar>(6L).value
        set(value) {
            memberAt<UShortVar>(6L).value = value
        }
    var AltitudeLength: UShort
        get() = memberAt<UShortVar>(8L).value
        set(value) {
            memberAt<UShortVar>(8L).value = value
        }
    var AltitudeBufferOffset: UShort
        get() = memberAt<UShortVar>(10L).value
        set(value) {
            memberAt<UShortVar>(10L).value = value
        }
}

