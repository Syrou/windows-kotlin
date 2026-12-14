@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.system.transactionserver

import kotlinx.cinterop.*
import windows.runtime.*

val Catalog: CValue<GUID> get() = guidOf(0x6eb22881u, 0x8a19u, 0x11d0u, 0x81b600a0c9231c29uL)

val CatalogCollection: CValue<GUID> get() = guidOf(0x6eb22883u, 0x8a19u, 0x11d0u, 0x81b600a0c9231c29uL)

val CatalogObject: CValue<GUID> get() = guidOf(0x6eb22882u, 0x8a19u, 0x11d0u, 0x81b600a0c9231c29uL)

val ComponentUtil: CValue<GUID> get() = guidOf(0x6eb22884u, 0x8a19u, 0x11d0u, 0x81b600a0c9231c29uL)

private fun abiICatalog_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiICatalog_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiICatalog_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICatalog_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ICatalog(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun GetCollection(bstrCollName: CPointer<*>?, ppCatalogCollection: CPointer<*>?): Int = checkHresult(abiICatalog_7(ptr, bstrCollName, ppCatalogCollection))
    fun GetCollection(bstrCollName: CValuesRef<*>?, ppCatalogCollection: CValuesRef<*>?): Int = memScoped { GetCollection(bstrCollName?.getPointer(this), ppCatalogCollection?.getPointer(this)) }
    fun Connect(bstrConnectString: CPointer<*>?, ppCatalogCollection: CPointer<*>?): Int = checkHresult(abiICatalog_8(ptr, bstrConnectString, ppCatalogCollection))
    fun Connect(bstrConnectString: CValuesRef<*>?, ppCatalogCollection: CValuesRef<*>?): Int = memScoped { Connect(bstrConnectString?.getPointer(this), ppCatalogCollection?.getPointer(this)) }
    fun get_MajorVersion(retval: CPointer<*>?): Int = checkHresult(abiICatalog_9(ptr, retval))
    fun get_MajorVersion(retval: CValuesRef<*>?): Int = memScoped { get_MajorVersion(retval?.getPointer(this)) }
    fun get_MinorVersion(retval: CPointer<*>?): Int = checkHresult(abiICatalog_10(ptr, retval))
    fun get_MinorVersion(retval: CValuesRef<*>?): Int = memScoped { get_MinorVersion(retval?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6eb22870u, 0x8a19u, 0x11d0u, 0x81b600a0c9231c29uL)
    }
}

interface ICatalogImpl : windows.win32.system.com.IDispatchImpl {
    fun GetCollection(bstrCollName: COpaquePointer?, ppCatalogCollection: COpaquePointer?): Int
    fun Connect(bstrConnectString: COpaquePointer?, ppCatalogCollection: COpaquePointer?): Int
    fun get_MajorVersion(retval: COpaquePointer?): Int
    fun get_MinorVersion(retval: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6eb22870u, 0x8a19u, 0x11d0u, 0x81b600a0c9231c29uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x6eb22870u, 0x8a19u, 0x11d0u, 0x81b600a0c9231c29uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICatalogImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ICatalogImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ICatalogImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ICatalogImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ICatalogImpl).GetCollection(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ICatalogImpl).Connect(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICatalogImpl).get_MajorVersion(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICatalogImpl).get_MinorVersion(a0) } },
            ))
        }
    }
}

private fun abiIComponentUtil_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIComponentUtil_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIComponentUtil_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIComponentUtil_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

open class IComponentUtil(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun InstallComponent(bstrDLLFile: CPointer<*>?, bstrTypelibFile: CPointer<*>?, bstrProxyStubDLLFile: CPointer<*>?): Int = checkHresult(abiIComponentUtil_7(ptr, bstrDLLFile, bstrTypelibFile, bstrProxyStubDLLFile))
    fun InstallComponent(bstrDLLFile: CValuesRef<*>?, bstrTypelibFile: CValuesRef<*>?, bstrProxyStubDLLFile: CValuesRef<*>?): Int = memScoped { InstallComponent(bstrDLLFile?.getPointer(this), bstrTypelibFile?.getPointer(this), bstrProxyStubDLLFile?.getPointer(this)) }
    fun ImportComponent(bstrCLSID: CPointer<*>?): Int = checkHresult(abiIComponentUtil_8(ptr, bstrCLSID))
    fun ImportComponent(bstrCLSID: CValuesRef<*>?): Int = memScoped { ImportComponent(bstrCLSID?.getPointer(this)) }
    fun ImportComponentByName(bstrProgID: CPointer<*>?): Int = checkHresult(abiIComponentUtil_9(ptr, bstrProgID))
    fun ImportComponentByName(bstrProgID: CValuesRef<*>?): Int = memScoped { ImportComponentByName(bstrProgID?.getPointer(this)) }
    fun GetCLSIDs(bstrDLLFile: CPointer<*>?, bstrTypelibFile: CPointer<*>?, aCLSIDs: CPointer<*>?): Int = checkHresult(abiIComponentUtil_10(ptr, bstrDLLFile, bstrTypelibFile, aCLSIDs))
    fun GetCLSIDs(bstrDLLFile: CValuesRef<*>?, bstrTypelibFile: CValuesRef<*>?, aCLSIDs: CValuesRef<*>?): Int = memScoped { GetCLSIDs(bstrDLLFile?.getPointer(this), bstrTypelibFile?.getPointer(this), aCLSIDs?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6eb22873u, 0x8a19u, 0x11d0u, 0x81b600a0c9231c29uL)
    }
}

interface IComponentUtilImpl : windows.win32.system.com.IDispatchImpl {
    fun InstallComponent(bstrDLLFile: COpaquePointer?, bstrTypelibFile: COpaquePointer?, bstrProxyStubDLLFile: COpaquePointer?): Int
    fun ImportComponent(bstrCLSID: COpaquePointer?): Int
    fun ImportComponentByName(bstrProgID: COpaquePointer?): Int
    fun GetCLSIDs(bstrDLLFile: COpaquePointer?, bstrTypelibFile: COpaquePointer?, aCLSIDs: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6eb22873u, 0x8a19u, 0x11d0u, 0x81b600a0c9231c29uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x6eb22873u, 0x8a19u, 0x11d0u, 0x81b600a0c9231c29uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IComponentUtilImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IComponentUtilImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IComponentUtilImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IComponentUtilImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IComponentUtilImpl).InstallComponent(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IComponentUtilImpl).ImportComponent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IComponentUtilImpl).ImportComponentByName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IComponentUtilImpl).GetCLSIDs(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIPackageUtil_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2)

private fun abiIPackageUtil_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2)

private fun abiIPackageUtil_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IPackageUtil(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun InstallPackage(bstrPackageFile: CPointer<*>?, bstrInstallPath: CPointer<*>?, lOptions: Int): Int = checkHresult(abiIPackageUtil_7(ptr, bstrPackageFile, bstrInstallPath, lOptions))
    fun InstallPackage(bstrPackageFile: CValuesRef<*>?, bstrInstallPath: CValuesRef<*>?, lOptions: Int): Int = memScoped { InstallPackage(bstrPackageFile?.getPointer(this), bstrInstallPath?.getPointer(this), lOptions) }
    fun ExportPackage(bstrPackageID: CPointer<*>?, bstrPackageFile: CPointer<*>?, lOptions: Int): Int = checkHresult(abiIPackageUtil_8(ptr, bstrPackageID, bstrPackageFile, lOptions))
    fun ExportPackage(bstrPackageID: CValuesRef<*>?, bstrPackageFile: CValuesRef<*>?, lOptions: Int): Int = memScoped { ExportPackage(bstrPackageID?.getPointer(this), bstrPackageFile?.getPointer(this), lOptions) }
    fun ShutdownPackage(bstrPackageID: CPointer<*>?): Int = checkHresult(abiIPackageUtil_9(ptr, bstrPackageID))
    fun ShutdownPackage(bstrPackageID: CValuesRef<*>?): Int = memScoped { ShutdownPackage(bstrPackageID?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6eb22874u, 0x8a19u, 0x11d0u, 0x81b600a0c9231c29uL)
    }
}

interface IPackageUtilImpl : windows.win32.system.com.IDispatchImpl {
    fun InstallPackage(bstrPackageFile: COpaquePointer?, bstrInstallPath: COpaquePointer?, lOptions: Int): Int
    fun ExportPackage(bstrPackageID: COpaquePointer?, bstrPackageFile: COpaquePointer?, lOptions: Int): Int
    fun ShutdownPackage(bstrPackageID: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6eb22874u, 0x8a19u, 0x11d0u, 0x81b600a0c9231c29uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x6eb22874u, 0x8a19u, 0x11d0u, 0x81b600a0c9231c29uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPackageUtilImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IPackageUtilImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IPackageUtilImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IPackageUtilImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int -> implemented(self) { (it as IPackageUtilImpl).InstallPackage(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int -> implemented(self) { (it as IPackageUtilImpl).ExportPackage(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPackageUtilImpl).ShutdownPackage(a0) } },
            ))
        }
    }
}

private fun abiIRemoteComponentUtil_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIRemoteComponentUtil_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

open class IRemoteComponentUtil(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun InstallRemoteComponent(bstrServer: CPointer<*>?, bstrPackageID: CPointer<*>?, bstrCLSID: CPointer<*>?): Int = checkHresult(abiIRemoteComponentUtil_7(ptr, bstrServer, bstrPackageID, bstrCLSID))
    fun InstallRemoteComponent(bstrServer: CValuesRef<*>?, bstrPackageID: CValuesRef<*>?, bstrCLSID: CValuesRef<*>?): Int = memScoped { InstallRemoteComponent(bstrServer?.getPointer(this), bstrPackageID?.getPointer(this), bstrCLSID?.getPointer(this)) }
    fun InstallRemoteComponentByName(bstrServer: CPointer<*>?, bstrPackageName: CPointer<*>?, bstrProgID: CPointer<*>?): Int = checkHresult(abiIRemoteComponentUtil_8(ptr, bstrServer, bstrPackageName, bstrProgID))
    fun InstallRemoteComponentByName(bstrServer: CValuesRef<*>?, bstrPackageName: CValuesRef<*>?, bstrProgID: CValuesRef<*>?): Int = memScoped { InstallRemoteComponentByName(bstrServer?.getPointer(this), bstrPackageName?.getPointer(this), bstrProgID?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6eb22875u, 0x8a19u, 0x11d0u, 0x81b600a0c9231c29uL)
    }
}

interface IRemoteComponentUtilImpl : windows.win32.system.com.IDispatchImpl {
    fun InstallRemoteComponent(bstrServer: COpaquePointer?, bstrPackageID: COpaquePointer?, bstrCLSID: COpaquePointer?): Int
    fun InstallRemoteComponentByName(bstrServer: COpaquePointer?, bstrPackageName: COpaquePointer?, bstrProgID: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6eb22875u, 0x8a19u, 0x11d0u, 0x81b600a0c9231c29uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x6eb22875u, 0x8a19u, 0x11d0u, 0x81b600a0c9231c29uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRemoteComponentUtilImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IRemoteComponentUtilImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IRemoteComponentUtilImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IRemoteComponentUtilImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IRemoteComponentUtilImpl).InstallRemoteComponent(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IRemoteComponentUtilImpl).InstallRemoteComponentByName(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIRoleAssociationUtil_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRoleAssociationUtil_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IRoleAssociationUtil(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun AssociateRole(bstrRoleID: CPointer<*>?): Int = checkHresult(abiIRoleAssociationUtil_7(ptr, bstrRoleID))
    fun AssociateRole(bstrRoleID: CValuesRef<*>?): Int = memScoped { AssociateRole(bstrRoleID?.getPointer(this)) }
    fun AssociateRoleByName(bstrRoleName: CPointer<*>?): Int = checkHresult(abiIRoleAssociationUtil_8(ptr, bstrRoleName))
    fun AssociateRoleByName(bstrRoleName: CValuesRef<*>?): Int = memScoped { AssociateRoleByName(bstrRoleName?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6eb22876u, 0x8a19u, 0x11d0u, 0x81b600a0c9231c29uL)
    }
}

interface IRoleAssociationUtilImpl : windows.win32.system.com.IDispatchImpl {
    fun AssociateRole(bstrRoleID: COpaquePointer?): Int
    fun AssociateRoleByName(bstrRoleName: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6eb22876u, 0x8a19u, 0x11d0u, 0x81b600a0c9231c29uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x6eb22876u, 0x8a19u, 0x11d0u, 0x81b600a0c9231c29uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRoleAssociationUtilImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IRoleAssociationUtilImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IRoleAssociationUtilImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IRoleAssociationUtilImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRoleAssociationUtilImpl).AssociateRole(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRoleAssociationUtilImpl).AssociateRoleByName(a0) } },
            ))
        }
    }
}

typealias MTSAdminErrorCodes = Int

const val mtsErrObjectErrors: Int = -2146368511

const val mtsErrObjectInvalid: Int = -2146368510

const val mtsErrKeyMissing: Int = -2146368509

const val mtsErrAlreadyInstalled: Int = -2146368508

const val mtsErrDownloadFailed: Int = -2146368507

const val mtsErrPDFWriteFail: Int = -2146368505

const val mtsErrPDFReadFail: Int = -2146368504

const val mtsErrPDFVersion: Int = -2146368503

const val mtsErrCoReqCompInstalled: Int = -2146368496

const val mtsErrBadPath: Int = -2146368502

const val mtsErrPackageExists: Int = -2146368501

const val mtsErrRoleExists: Int = -2146368500

const val mtsErrCantCopyFile: Int = -2146368499

const val mtsErrNoTypeLib: Int = -2146368498

const val mtsErrNoUser: Int = -2146368497

const val mtsErrInvalidUserids: Int = -2146368496

const val mtsErrNoRegistryCLSID: Int = -2146368495

const val mtsErrBadRegistryProgID: Int = -2146368494

const val mtsErrAuthenticationLevel: Int = -2146368493

const val mtsErrUserPasswdNotValid: Int = -2146368492

const val mtsErrNoRegistryRead: Int = -2146368491

const val mtsErrNoRegistryWrite: Int = -2146368490

const val mtsErrNoRegistryRepair: Int = -2146368489

const val mtsErrCLSIDOrIIDMismatch: Int = -2146368488

const val mtsErrRemoteInterface: Int = -2146368487

const val mtsErrDllRegisterServer: Int = -2146368486

const val mtsErrNoServerShare: Int = -2146368485

const val mtsErrNoAccessToUNC: Int = -2146368484

const val mtsErrDllLoadFailed: Int = -2146368483

const val mtsErrBadRegistryLibID: Int = -2146368482

const val mtsErrPackDirNotFound: Int = -2146368481

const val mtsErrTreatAs: Int = -2146368480

const val mtsErrBadForward: Int = -2146368479

const val mtsErrBadIID: Int = -2146368478

const val mtsErrRegistrarFailed: Int = -2146368477

const val mtsErrCompFileDoesNotExist: Int = -2146368476

const val mtsErrCompFileLoadDLLFail: Int = -2146368475

const val mtsErrCompFileGetClassObj: Int = -2146368474

const val mtsErrCompFileClassNotAvail: Int = -2146368473

const val mtsErrCompFileBadTLB: Int = -2146368472

const val mtsErrCompFileNotInstallable: Int = -2146368471

const val mtsErrNotChangeable: Int = -2146368470

const val mtsErrNotDeletable: Int = -2146368469

const val mtsErrSession: Int = -2146368468

const val mtsErrCompFileNoRegistrar: Int = -2146368460

typealias MTSPackageExportOptions = Int

const val mtsExportUsers: Int = 1

typealias MTSPackageInstallOptions = Int

const val mtsInstallUsers: Int = 1

val PackageUtil: CValue<GUID> get() = guidOf(0x6eb22885u, 0x8a19u, 0x11d0u, 0x81b600a0c9231c29uL)

val RemoteComponentUtil: CValue<GUID> get() = guidOf(0x6eb22886u, 0x8a19u, 0x11d0u, 0x81b600a0c9231c29uL)

val RoleAssociationUtil: CValue<GUID> get() = guidOf(0x6eb22887u, 0x8a19u, 0x11d0u, 0x81b600a0c9231c29uL)

