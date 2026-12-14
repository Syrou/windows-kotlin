@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.security.cryptography.catalog

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(36)

const val szOID_CATALOG_LIST: String = "1.3.6.1.4.1.311.12.1.1"

const val szOID_CATALOG_LIST_MEMBER: String = "1.3.6.1.4.1.311.12.1.2"

const val szOID_CATALOG_LIST_MEMBER2: String = "1.3.6.1.4.1.311.12.1.3"

const val CRYPTCAT_FILEEXT: String = "CAT"

const val CRYPTCAT_MAX_MEMBERTAG: UInt = 0x40u

const val CRYPTCAT_MEMBER_SORTED: UInt = 0x40000000u

const val CRYPTCAT_E_AREA_HEADER: UInt = 0x0u

const val CRYPTCAT_E_AREA_MEMBER: UInt = 0x10000u

const val CRYPTCAT_E_AREA_ATTRIBUTE: UInt = 0x20000u

const val CRYPTCAT_E_CDF_UNSUPPORTED: UInt = 0x1u

const val CRYPTCAT_E_CDF_DUPLICATE: UInt = 0x2u

const val CRYPTCAT_E_CDF_TAGNOTFOUND: UInt = 0x4u

const val CRYPTCAT_E_CDF_MEMBER_FILE_PATH: UInt = 0x10001u

const val CRYPTCAT_E_CDF_MEMBER_INDIRECTDATA: UInt = 0x10002u

const val CRYPTCAT_E_CDF_MEMBER_FILENOTFOUND: UInt = 0x10004u

const val CRYPTCAT_E_CDF_BAD_GUID_CONV: UInt = 0x20001u

const val CRYPTCAT_E_CDF_ATTR_TOOFEWVALUES: UInt = 0x20002u

const val CRYPTCAT_E_CDF_ATTR_TYPECOMBO: UInt = 0x20004u

const val CRYPTCAT_ADDCATALOG_NONE: UInt = 0x0u

const val CRYPTCAT_ADDCATALOG_HARDLINK: UInt = 0x1u

fun CryptCATOpen(pwszFileName: CPointer<*>?, fdwOpenFlags: UInt, hProv: ULong, dwPublicVersion: UInt, dwEncodingType: UInt): COpaquePointer? = proc(procs, 0, "WINTRUST.dll", "CryptCATOpen").toCPointer<CFunction<(Long, Int, Long, Int, Int) -> Long>>()!!(address(pwszFileName), fdwOpenFlags.toInt(), hProv.toLong(), dwPublicVersion.toInt(), dwEncodingType.toInt()).toCPointer<COpaque>()

fun CryptCATOpen(pwszFileName: CValuesRef<*>?, fdwOpenFlags: UInt, hProv: ULong, dwPublicVersion: UInt, dwEncodingType: UInt): COpaquePointer? = memScoped { CryptCATOpen(pwszFileName?.getPointer(this), fdwOpenFlags, hProv, dwPublicVersion, dwEncodingType) }

fun CryptCATClose(hCatalog: CPointer<*>?): Int = proc(procs, 1, "WINTRUST.dll", "CryptCATClose").toCPointer<CFunction<(Long) -> Int>>()!!(address(hCatalog))

fun CryptCATClose(hCatalog: CValuesRef<*>?): Int = memScoped { CryptCATClose(hCatalog?.getPointer(this)) }

fun CryptCATStoreFromHandle(hCatalog: CPointer<*>?): COpaquePointer? = proc(procs, 2, "WINTRUST.dll", "CryptCATStoreFromHandle").toCPointer<CFunction<(Long) -> Long>>()!!(address(hCatalog)).toCPointer<COpaque>()

fun CryptCATStoreFromHandle(hCatalog: CValuesRef<*>?): COpaquePointer? = memScoped { CryptCATStoreFromHandle(hCatalog?.getPointer(this)) }

fun CryptCATHandleFromStore(pCatStore: CPointer<*>?): COpaquePointer? = proc(procs, 3, "WINTRUST.dll", "CryptCATHandleFromStore").toCPointer<CFunction<(Long) -> Long>>()!!(address(pCatStore)).toCPointer<COpaque>()

fun CryptCATHandleFromStore(pCatStore: CValuesRef<*>?): COpaquePointer? = memScoped { CryptCATHandleFromStore(pCatStore?.getPointer(this)) }

fun CryptCATPersistStore(hCatalog: CPointer<*>?): Int = proc(procs, 4, "WINTRUST.dll", "CryptCATPersistStore").toCPointer<CFunction<(Long) -> Int>>()!!(address(hCatalog))

fun CryptCATPersistStore(hCatalog: CValuesRef<*>?): Int = memScoped { CryptCATPersistStore(hCatalog?.getPointer(this)) }

fun CryptCATGetCatAttrInfo(hCatalog: CPointer<*>?, pwszReferenceTag: CPointer<*>?): COpaquePointer? = proc(procs, 5, "WINTRUST.dll", "CryptCATGetCatAttrInfo").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(hCatalog), address(pwszReferenceTag)).toCPointer<COpaque>()

fun CryptCATGetCatAttrInfo(hCatalog: CValuesRef<*>?, pwszReferenceTag: CValuesRef<*>?): COpaquePointer? = memScoped { CryptCATGetCatAttrInfo(hCatalog?.getPointer(this), pwszReferenceTag?.getPointer(this)) }

fun CryptCATPutCatAttrInfo(hCatalog: CPointer<*>?, pwszReferenceTag: CPointer<*>?, dwAttrTypeAndAction: UInt, cbData: UInt, pbData: CPointer<*>?): COpaquePointer? = proc(procs, 6, "WINTRUST.dll", "CryptCATPutCatAttrInfo").toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Long>>()!!(address(hCatalog), address(pwszReferenceTag), dwAttrTypeAndAction.toInt(), cbData.toInt(), address(pbData)).toCPointer<COpaque>()

fun CryptCATPutCatAttrInfo(hCatalog: CValuesRef<*>?, pwszReferenceTag: CValuesRef<*>?, dwAttrTypeAndAction: UInt, cbData: UInt, pbData: CValuesRef<*>?): COpaquePointer? = memScoped { CryptCATPutCatAttrInfo(hCatalog?.getPointer(this), pwszReferenceTag?.getPointer(this), dwAttrTypeAndAction, cbData, pbData?.getPointer(this)) }

fun CryptCATEnumerateCatAttr(hCatalog: CPointer<*>?, pPrevAttr: CPointer<*>?): COpaquePointer? = proc(procs, 7, "WINTRUST.dll", "CryptCATEnumerateCatAttr").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(hCatalog), address(pPrevAttr)).toCPointer<COpaque>()

fun CryptCATEnumerateCatAttr(hCatalog: CValuesRef<*>?, pPrevAttr: CValuesRef<*>?): COpaquePointer? = memScoped { CryptCATEnumerateCatAttr(hCatalog?.getPointer(this), pPrevAttr?.getPointer(this)) }

fun CryptCATGetMemberInfo(hCatalog: CPointer<*>?, pwszReferenceTag: CPointer<*>?): COpaquePointer? = proc(procs, 8, "WINTRUST.dll", "CryptCATGetMemberInfo").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(hCatalog), address(pwszReferenceTag)).toCPointer<COpaque>()

fun CryptCATGetMemberInfo(hCatalog: CValuesRef<*>?, pwszReferenceTag: CValuesRef<*>?): COpaquePointer? = memScoped { CryptCATGetMemberInfo(hCatalog?.getPointer(this), pwszReferenceTag?.getPointer(this)) }

fun CryptCATAllocSortedMemberInfo(hCatalog: CPointer<*>?, pwszReferenceTag: CPointer<*>?): COpaquePointer? = proc(procs, 9, "WINTRUST.dll", "CryptCATAllocSortedMemberInfo").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(hCatalog), address(pwszReferenceTag)).toCPointer<COpaque>()

fun CryptCATAllocSortedMemberInfo(hCatalog: CValuesRef<*>?, pwszReferenceTag: CValuesRef<*>?): COpaquePointer? = memScoped { CryptCATAllocSortedMemberInfo(hCatalog?.getPointer(this), pwszReferenceTag?.getPointer(this)) }

fun CryptCATFreeSortedMemberInfo(hCatalog: CPointer<*>?, pCatMember: CPointer<*>?): Unit = proc(procs, 10, "WINTRUST.dll", "CryptCATFreeSortedMemberInfo").toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(hCatalog), address(pCatMember))

fun CryptCATFreeSortedMemberInfo(hCatalog: CValuesRef<*>?, pCatMember: CValuesRef<*>?): Unit = memScoped { CryptCATFreeSortedMemberInfo(hCatalog?.getPointer(this), pCatMember?.getPointer(this)) }

fun CryptCATGetAttrInfo(hCatalog: CPointer<*>?, pCatMember: CPointer<*>?, pwszReferenceTag: CPointer<*>?): COpaquePointer? = proc(procs, 11, "WINTRUST.dll", "CryptCATGetAttrInfo").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(address(hCatalog), address(pCatMember), address(pwszReferenceTag)).toCPointer<COpaque>()

fun CryptCATGetAttrInfo(hCatalog: CValuesRef<*>?, pCatMember: CValuesRef<*>?, pwszReferenceTag: CValuesRef<*>?): COpaquePointer? = memScoped { CryptCATGetAttrInfo(hCatalog?.getPointer(this), pCatMember?.getPointer(this), pwszReferenceTag?.getPointer(this)) }

fun CryptCATPutMemberInfo(hCatalog: CPointer<*>?, pwszFileName: CPointer<*>?, pwszReferenceTag: CPointer<*>?, pgSubjectType: CPointer<*>?, dwCertVersion: UInt, cbSIPIndirectData: UInt, pbSIPIndirectData: CPointer<*>?): COpaquePointer? = proc(procs, 12, "WINTRUST.dll", "CryptCATPutMemberInfo").toCPointer<CFunction<(Long, Long, Long, Long, Int, Int, Long) -> Long>>()!!(address(hCatalog), address(pwszFileName), address(pwszReferenceTag), address(pgSubjectType), dwCertVersion.toInt(), cbSIPIndirectData.toInt(), address(pbSIPIndirectData)).toCPointer<COpaque>()

fun CryptCATPutMemberInfo(hCatalog: CValuesRef<*>?, pwszFileName: CValuesRef<*>?, pwszReferenceTag: CValuesRef<*>?, pgSubjectType: CValuesRef<*>?, dwCertVersion: UInt, cbSIPIndirectData: UInt, pbSIPIndirectData: CValuesRef<*>?): COpaquePointer? = memScoped { CryptCATPutMemberInfo(hCatalog?.getPointer(this), pwszFileName?.getPointer(this), pwszReferenceTag?.getPointer(this), pgSubjectType?.getPointer(this), dwCertVersion, cbSIPIndirectData, pbSIPIndirectData?.getPointer(this)) }

fun CryptCATPutAttrInfo(hCatalog: CPointer<*>?, pCatMember: CPointer<*>?, pwszReferenceTag: CPointer<*>?, dwAttrTypeAndAction: UInt, cbData: UInt, pbData: CPointer<*>?): COpaquePointer? = proc(procs, 13, "WINTRUST.dll", "CryptCATPutAttrInfo").toCPointer<CFunction<(Long, Long, Long, Int, Int, Long) -> Long>>()!!(address(hCatalog), address(pCatMember), address(pwszReferenceTag), dwAttrTypeAndAction.toInt(), cbData.toInt(), address(pbData)).toCPointer<COpaque>()

fun CryptCATPutAttrInfo(hCatalog: CValuesRef<*>?, pCatMember: CValuesRef<*>?, pwszReferenceTag: CValuesRef<*>?, dwAttrTypeAndAction: UInt, cbData: UInt, pbData: CValuesRef<*>?): COpaquePointer? = memScoped { CryptCATPutAttrInfo(hCatalog?.getPointer(this), pCatMember?.getPointer(this), pwszReferenceTag?.getPointer(this), dwAttrTypeAndAction, cbData, pbData?.getPointer(this)) }

fun CryptCATEnumerateMember(hCatalog: CPointer<*>?, pPrevMember: CPointer<*>?): COpaquePointer? = proc(procs, 14, "WINTRUST.dll", "CryptCATEnumerateMember").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(hCatalog), address(pPrevMember)).toCPointer<COpaque>()

fun CryptCATEnumerateMember(hCatalog: CValuesRef<*>?, pPrevMember: CValuesRef<*>?): COpaquePointer? = memScoped { CryptCATEnumerateMember(hCatalog?.getPointer(this), pPrevMember?.getPointer(this)) }

fun CryptCATEnumerateAttr(hCatalog: CPointer<*>?, pCatMember: CPointer<*>?, pPrevAttr: CPointer<*>?): COpaquePointer? = proc(procs, 15, "WINTRUST.dll", "CryptCATEnumerateAttr").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(address(hCatalog), address(pCatMember), address(pPrevAttr)).toCPointer<COpaque>()

fun CryptCATEnumerateAttr(hCatalog: CValuesRef<*>?, pCatMember: CValuesRef<*>?, pPrevAttr: CValuesRef<*>?): COpaquePointer? = memScoped { CryptCATEnumerateAttr(hCatalog?.getPointer(this), pCatMember?.getPointer(this), pPrevAttr?.getPointer(this)) }

fun CryptCATCDFOpen(pwszFilePath: CPointer<*>?, pfnParseError: CPointer<*>?): COpaquePointer? = proc(procs, 16, "WINTRUST.dll", "CryptCATCDFOpen").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(pwszFilePath), address(pfnParseError)).toCPointer<COpaque>()

fun CryptCATCDFOpen(pwszFilePath: CValuesRef<*>?, pfnParseError: CValuesRef<*>?): COpaquePointer? = memScoped { CryptCATCDFOpen(pwszFilePath?.getPointer(this), pfnParseError?.getPointer(this)) }

fun CryptCATCDFClose(pCDF: CPointer<*>?): Int = proc(procs, 17, "WINTRUST.dll", "CryptCATCDFClose").toCPointer<CFunction<(Long) -> Int>>()!!(address(pCDF))

fun CryptCATCDFClose(pCDF: CValuesRef<*>?): Int = memScoped { CryptCATCDFClose(pCDF?.getPointer(this)) }

fun CryptCATCDFEnumCatAttributes(pCDF: CPointer<*>?, pPrevAttr: CPointer<*>?, pfnParseError: CPointer<*>?): COpaquePointer? = proc(procs, 18, "WINTRUST.dll", "CryptCATCDFEnumCatAttributes").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(address(pCDF), address(pPrevAttr), address(pfnParseError)).toCPointer<COpaque>()

fun CryptCATCDFEnumCatAttributes(pCDF: CValuesRef<*>?, pPrevAttr: CValuesRef<*>?, pfnParseError: CValuesRef<*>?): COpaquePointer? = memScoped { CryptCATCDFEnumCatAttributes(pCDF?.getPointer(this), pPrevAttr?.getPointer(this), pfnParseError?.getPointer(this)) }

fun CryptCATCDFEnumMembers(pCDF: CPointer<*>?, pPrevMember: CPointer<*>?, pfnParseError: CPointer<*>?): COpaquePointer? = proc(procs, 19, "WINTRUST.dll", "CryptCATCDFEnumMembers").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(address(pCDF), address(pPrevMember), address(pfnParseError)).toCPointer<COpaque>()

fun CryptCATCDFEnumMembers(pCDF: CValuesRef<*>?, pPrevMember: CValuesRef<*>?, pfnParseError: CValuesRef<*>?): COpaquePointer? = memScoped { CryptCATCDFEnumMembers(pCDF?.getPointer(this), pPrevMember?.getPointer(this), pfnParseError?.getPointer(this)) }

fun CryptCATCDFEnumAttributes(pCDF: CPointer<*>?, pMember: CPointer<*>?, pPrevAttr: CPointer<*>?, pfnParseError: CPointer<*>?): COpaquePointer? = proc(procs, 20, "WINTRUST.dll", "CryptCATCDFEnumAttributes").toCPointer<CFunction<(Long, Long, Long, Long) -> Long>>()!!(address(pCDF), address(pMember), address(pPrevAttr), address(pfnParseError)).toCPointer<COpaque>()

fun CryptCATCDFEnumAttributes(pCDF: CValuesRef<*>?, pMember: CValuesRef<*>?, pPrevAttr: CValuesRef<*>?, pfnParseError: CValuesRef<*>?): COpaquePointer? = memScoped { CryptCATCDFEnumAttributes(pCDF?.getPointer(this), pMember?.getPointer(this), pPrevAttr?.getPointer(this), pfnParseError?.getPointer(this)) }

fun IsCatalogFile(hFile: CPointer<*>?, pwszFileName: CPointer<*>?): Int = proc(procs, 21, "WINTRUST.dll", "IsCatalogFile").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hFile), address(pwszFileName))

fun IsCatalogFile(hFile: CValuesRef<*>?, pwszFileName: CValuesRef<*>?): Int = memScoped { IsCatalogFile(hFile?.getPointer(this), pwszFileName?.getPointer(this)) }

fun CryptCATAdminAcquireContext(phCatAdmin: CPointer<*>?, pgSubsystem: CPointer<*>?, dwFlags: UInt): Int = proc(procs, 22, "WINTRUST.dll", "CryptCATAdminAcquireContext").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(phCatAdmin), address(pgSubsystem), dwFlags.toInt())

fun CryptCATAdminAcquireContext(phCatAdmin: CValuesRef<*>?, pgSubsystem: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { CryptCATAdminAcquireContext(phCatAdmin?.getPointer(this), pgSubsystem?.getPointer(this), dwFlags) }

fun CryptCATAdminAcquireContext2(phCatAdmin: CPointer<*>?, pgSubsystem: CPointer<*>?, pwszHashAlgorithm: CPointer<*>?, pStrongHashPolicy: CPointer<*>?, dwFlags: UInt): Int = proc(procs, 23, "WINTRUST.dll", "CryptCATAdminAcquireContext2").toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Int>>()!!(address(phCatAdmin), address(pgSubsystem), address(pwszHashAlgorithm), address(pStrongHashPolicy), dwFlags.toInt())

fun CryptCATAdminAcquireContext2(phCatAdmin: CValuesRef<*>?, pgSubsystem: CValuesRef<*>?, pwszHashAlgorithm: CValuesRef<*>?, pStrongHashPolicy: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { CryptCATAdminAcquireContext2(phCatAdmin?.getPointer(this), pgSubsystem?.getPointer(this), pwszHashAlgorithm?.getPointer(this), pStrongHashPolicy?.getPointer(this), dwFlags) }

fun CryptCATAdminReleaseContext(hCatAdmin: Long, dwFlags: UInt): Int = proc(procs, 24, "WINTRUST.dll", "CryptCATAdminReleaseContext").toCPointer<CFunction<(Long, Int) -> Int>>()!!(hCatAdmin, dwFlags.toInt())

fun CryptCATAdminReleaseCatalogContext(hCatAdmin: Long, hCatInfo: Long, dwFlags: UInt): Int = proc(procs, 25, "WINTRUST.dll", "CryptCATAdminReleaseCatalogContext").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(hCatAdmin, hCatInfo, dwFlags.toInt())

fun CryptCATAdminEnumCatalogFromHash(hCatAdmin: Long, pbHash: CPointer<*>?, cbHash: UInt, dwFlags: UInt, phPrevCatInfo: CPointer<*>?): Long = proc(procs, 26, "WINTRUST.dll", "CryptCATAdminEnumCatalogFromHash").toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Long>>()!!(hCatAdmin, address(pbHash), cbHash.toInt(), dwFlags.toInt(), address(phPrevCatInfo))

fun CryptCATAdminEnumCatalogFromHash(hCatAdmin: Long, pbHash: CValuesRef<*>?, cbHash: UInt, dwFlags: UInt, phPrevCatInfo: CValuesRef<*>?): Long = memScoped { CryptCATAdminEnumCatalogFromHash(hCatAdmin, pbHash?.getPointer(this), cbHash, dwFlags, phPrevCatInfo?.getPointer(this)) }

fun CryptCATAdminCalcHashFromFileHandle(hFile: CPointer<*>?, pcbHash: CPointer<*>?, pbHash: CPointer<*>?, dwFlags: UInt): Int = proc(procs, 27, "WINTRUST.dll", "CryptCATAdminCalcHashFromFileHandle").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(hFile), address(pcbHash), address(pbHash), dwFlags.toInt())

fun CryptCATAdminCalcHashFromFileHandle(hFile: CValuesRef<*>?, pcbHash: CValuesRef<*>?, pbHash: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { CryptCATAdminCalcHashFromFileHandle(hFile?.getPointer(this), pcbHash?.getPointer(this), pbHash?.getPointer(this), dwFlags) }

fun CryptCATAdminCalcHashFromFileHandle2(hCatAdmin: Long, hFile: CPointer<*>?, pcbHash: CPointer<*>?, pbHash: CPointer<*>?, dwFlags: UInt): Int = proc(procs, 28, "WINTRUST.dll", "CryptCATAdminCalcHashFromFileHandle2").toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Int>>()!!(hCatAdmin, address(hFile), address(pcbHash), address(pbHash), dwFlags.toInt())

fun CryptCATAdminCalcHashFromFileHandle2(hCatAdmin: Long, hFile: CValuesRef<*>?, pcbHash: CValuesRef<*>?, pbHash: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { CryptCATAdminCalcHashFromFileHandle2(hCatAdmin, hFile?.getPointer(this), pcbHash?.getPointer(this), pbHash?.getPointer(this), dwFlags) }

fun CryptCATAdminAddCatalog(hCatAdmin: Long, pwszCatalogFile: CPointer<*>?, pwszSelectBaseName: CPointer<*>?, dwFlags: UInt): Long = proc(procs, 29, "WINTRUST.dll", "CryptCATAdminAddCatalog").toCPointer<CFunction<(Long, Long, Long, Int) -> Long>>()!!(hCatAdmin, address(pwszCatalogFile), address(pwszSelectBaseName), dwFlags.toInt())

fun CryptCATAdminAddCatalog(hCatAdmin: Long, pwszCatalogFile: CValuesRef<*>?, pwszSelectBaseName: CValuesRef<*>?, dwFlags: UInt): Long = memScoped { CryptCATAdminAddCatalog(hCatAdmin, pwszCatalogFile?.getPointer(this), pwszSelectBaseName?.getPointer(this), dwFlags) }

fun CryptCATAdminRemoveCatalog(hCatAdmin: Long, pwszCatalogFile: CPointer<*>?, dwFlags: UInt): Int = proc(procs, 30, "WINTRUST.dll", "CryptCATAdminRemoveCatalog").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(hCatAdmin, address(pwszCatalogFile), dwFlags.toInt())

fun CryptCATAdminRemoveCatalog(hCatAdmin: Long, pwszCatalogFile: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { CryptCATAdminRemoveCatalog(hCatAdmin, pwszCatalogFile?.getPointer(this), dwFlags) }

fun CryptCATCatalogInfoFromContext(hCatInfo: Long, psCatInfo: CPointer<*>?, dwFlags: UInt): Int = proc(procs, 31, "WINTRUST.dll", "CryptCATCatalogInfoFromContext").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(hCatInfo, address(psCatInfo), dwFlags.toInt())

fun CryptCATCatalogInfoFromContext(hCatInfo: Long, psCatInfo: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { CryptCATCatalogInfoFromContext(hCatInfo, psCatInfo?.getPointer(this), dwFlags) }

fun CryptCATAdminResolveCatalogPath(hCatAdmin: Long, pwszCatalogFile: CPointer<*>?, psCatInfo: CPointer<*>?, dwFlags: UInt): Int = proc(procs, 32, "WINTRUST.dll", "CryptCATAdminResolveCatalogPath").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(hCatAdmin, address(pwszCatalogFile), address(psCatInfo), dwFlags.toInt())

fun CryptCATAdminResolveCatalogPath(hCatAdmin: Long, pwszCatalogFile: CValuesRef<*>?, psCatInfo: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { CryptCATAdminResolveCatalogPath(hCatAdmin, pwszCatalogFile?.getPointer(this), psCatInfo?.getPointer(this), dwFlags) }

fun CryptCATAdminPauseServiceForBackup(dwFlags: UInt, fResume: Int): Int = proc(procs, 33, "WINTRUST.dll", "CryptCATAdminPauseServiceForBackup").toCPointer<CFunction<(Int, Int) -> Int>>()!!(dwFlags.toInt(), fResume)

fun CryptCATCDFEnumMembersByCDFTagEx(pCDF: CPointer<*>?, pwszPrevCDFTag: CPointer<*>?, pfnParseError: CPointer<*>?, ppMember: CPointer<*>?, fContinueOnError: Int, pvReserved: CPointer<*>?): COpaquePointer? = proc(procs, 34, "WINTRUST.dll", "CryptCATCDFEnumMembersByCDFTagEx").toCPointer<CFunction<(Long, Long, Long, Long, Int, Long) -> Long>>()!!(address(pCDF), address(pwszPrevCDFTag), address(pfnParseError), address(ppMember), fContinueOnError, address(pvReserved)).toCPointer<COpaque>()

fun CryptCATCDFEnumMembersByCDFTagEx(pCDF: CValuesRef<*>?, pwszPrevCDFTag: CValuesRef<*>?, pfnParseError: CValuesRef<*>?, ppMember: CValuesRef<*>?, fContinueOnError: Int, pvReserved: CValuesRef<*>?): COpaquePointer? = memScoped { CryptCATCDFEnumMembersByCDFTagEx(pCDF?.getPointer(this), pwszPrevCDFTag?.getPointer(this), pfnParseError?.getPointer(this), ppMember?.getPointer(this), fContinueOnError, pvReserved?.getPointer(this)) }

fun CryptCATCDFEnumAttributesWithCDFTag(pCDF: CPointer<*>?, pwszMemberTag: CPointer<*>?, pMember: CPointer<*>?, pPrevAttr: CPointer<*>?, pfnParseError: CPointer<*>?): COpaquePointer? = proc(procs, 35, "WINTRUST.dll", "CryptCATCDFEnumAttributesWithCDFTag").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Long>>()!!(address(pCDF), address(pwszMemberTag), address(pMember), address(pPrevAttr), address(pfnParseError)).toCPointer<COpaque>()

fun CryptCATCDFEnumAttributesWithCDFTag(pCDF: CValuesRef<*>?, pwszMemberTag: CValuesRef<*>?, pMember: CValuesRef<*>?, pPrevAttr: CValuesRef<*>?, pfnParseError: CValuesRef<*>?): COpaquePointer? = memScoped { CryptCATCDFEnumAttributesWithCDFTag(pCDF?.getPointer(this), pwszMemberTag?.getPointer(this), pMember?.getPointer(this), pPrevAttr?.getPointer(this), pfnParseError?.getPointer(this)) }

class CATALOG_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(524, 4)

    var cbStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val wszCatalogFile: CPointer<UShortVar> get() = arrayMemberAt(4L)
}

class CRYPTCATATTRIBUTE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var cbStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pwszReferenceTag: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var dwAttrTypeAndAction: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var cbValue: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var pbValue: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var dwReserved: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
}

typealias CRYPTCATATTRIBUTE_FLAGS = UInt

const val CRYPTCAT_ATTR_AUTHENTICATED: UInt = 0x10000000u

const val CRYPTCAT_ATTR_UNAUTHENTICATED: UInt = 0x20000000u

const val CRYPTCAT_ATTR_NAMEASCII: UInt = 0x1u

const val CRYPTCAT_ATTR_NAMEOBJID: UInt = 0x2u

const val CRYPTCAT_ATTR_DATAASCII: UInt = 0x10000u

const val CRYPTCAT_ATTR_DATABASE64: UInt = 0x20000u

const val CRYPTCAT_ATTR_DATAREPLACE: UInt = 0x40000u

const val CRYPTCAT_ATTR_NO_AUTO_COMPAT_ENTRY: UInt = 0x1000000u

class CRYPTCATCDF(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var cbStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var hFile: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var dwCurFilePos: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var dwLastMemberOffset: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var fEOF: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var pwszResultDir: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var hCATStore: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
}

class CRYPTCATMEMBER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(104, 8)

    var cbStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pwszReferenceTag: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pwszFileName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    val gSubjectType: GUID get() = memberAt(24L)
    var fdwMemberFlags: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var pIndirectData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var dwCertVersion: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var dwReserved: UInt
        get() = memberAt<UIntVar>(60L).value
        set(value) {
            memberAt<UIntVar>(60L).value = value
        }
    var hReserved: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    val sEncodedIndirectData: windows.win32.security.cryptography.CRYPT_INTEGER_BLOB get() = memberAt(72L)
    val sEncodedMemberInfo: windows.win32.security.cryptography.CRYPT_INTEGER_BLOB get() = memberAt(88L)
}

class CRYPTCATSTORE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    var cbStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwPublicVersion: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var pwszP7File: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var hProv: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var dwEncodingType: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var fdwStoreFlags: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var hReserved: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var hAttrs: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var hCryptMsg: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var hSorted: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
}

typealias CRYPTCAT_OPEN_FLAGS = UInt

const val CRYPTCAT_OPEN_ALWAYS: UInt = 0x2u

const val CRYPTCAT_OPEN_CREATENEW: UInt = 0x1u

const val CRYPTCAT_OPEN_EXISTING: UInt = 0x4u

const val CRYPTCAT_OPEN_EXCLUDE_PAGE_HASHES: UInt = 0x10000u

const val CRYPTCAT_OPEN_INCLUDE_PAGE_HASHES: UInt = 0x20000u

const val CRYPTCAT_OPEN_VERIFYSIGHASH: UInt = 0x10000000u

const val CRYPTCAT_OPEN_NO_CONTENT_HCRYPTMSG: UInt = 0x20000000u

const val CRYPTCAT_OPEN_SORTED: UInt = 0x40000000u

const val CRYPTCAT_OPEN_FLAGS_MASK: UInt = 0xffff0000u

typealias CRYPTCAT_VERSION = UInt

const val CRYPTCAT_VERSION_1: UInt = 0x100u

const val CRYPTCAT_VERSION_2: UInt = 0x200u

class MS_ADDINFO_CATALOGMEMBER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var cbStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pStore: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pMember: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

