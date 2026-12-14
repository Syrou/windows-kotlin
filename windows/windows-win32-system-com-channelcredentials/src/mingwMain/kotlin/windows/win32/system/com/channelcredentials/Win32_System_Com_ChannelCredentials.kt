@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.system.com.channelcredentials

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIChannelCredentials_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: Int, a4: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), a3, a4)

private fun abiIChannelCredentials_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIChannelCredentials_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 9).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), byValue(a3.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIChannelCredentials_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIChannelCredentials_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIChannelCredentials_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 12).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), byValue(a3.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIChannelCredentials_13(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIChannelCredentials_14(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIChannelCredentials_15(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIChannelCredentials_16(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

open class IChannelCredentials(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun SetWindowsCredential(domain: CPointer<*>?, username: CPointer<*>?, password: CPointer<*>?, impersonationLevel: Int, allowNtlm: Int): Int = checkHresult(abiIChannelCredentials_7(ptr, domain, username, password, impersonationLevel, allowNtlm))
    fun SetWindowsCredential(domain: CValuesRef<*>?, username: CValuesRef<*>?, password: CValuesRef<*>?, impersonationLevel: Int, allowNtlm: Int): Int = memScoped { SetWindowsCredential(domain?.getPointer(this), username?.getPointer(this), password?.getPointer(this), impersonationLevel, allowNtlm) }
    fun SetUserNameCredential(username: CPointer<*>?, password: CPointer<*>?): Int = checkHresult(abiIChannelCredentials_8(ptr, username, password))
    fun SetUserNameCredential(username: CValuesRef<*>?, password: CValuesRef<*>?): Int = memScoped { SetUserNameCredential(username?.getPointer(this), password?.getPointer(this)) }
    fun SetClientCertificateFromStore(storeLocation: CPointer<*>?, storeName: CPointer<*>?, findYype: CPointer<*>?, findValue: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIChannelCredentials_9(ptr, storeLocation, storeName, findYype, findValue))
    fun SetClientCertificateFromStore(storeLocation: CValuesRef<*>?, storeName: CValuesRef<*>?, findYype: CValuesRef<*>?, findValue: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { SetClientCertificateFromStore(storeLocation?.getPointer(this), storeName?.getPointer(this), findYype?.getPointer(this), findValue) }
    fun SetClientCertificateFromStoreByName(subjectName: CPointer<*>?, storeLocation: CPointer<*>?, storeName: CPointer<*>?): Int = checkHresult(abiIChannelCredentials_10(ptr, subjectName, storeLocation, storeName))
    fun SetClientCertificateFromStoreByName(subjectName: CValuesRef<*>?, storeLocation: CValuesRef<*>?, storeName: CValuesRef<*>?): Int = memScoped { SetClientCertificateFromStoreByName(subjectName?.getPointer(this), storeLocation?.getPointer(this), storeName?.getPointer(this)) }
    fun SetClientCertificateFromFile(filename: CPointer<*>?, password: CPointer<*>?, keystorageFlags: CPointer<*>?): Int = checkHresult(abiIChannelCredentials_11(ptr, filename, password, keystorageFlags))
    fun SetClientCertificateFromFile(filename: CValuesRef<*>?, password: CValuesRef<*>?, keystorageFlags: CValuesRef<*>?): Int = memScoped { SetClientCertificateFromFile(filename?.getPointer(this), password?.getPointer(this), keystorageFlags?.getPointer(this)) }
    fun SetDefaultServiceCertificateFromStore(storeLocation: CPointer<*>?, storeName: CPointer<*>?, findType: CPointer<*>?, findValue: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIChannelCredentials_12(ptr, storeLocation, storeName, findType, findValue))
    fun SetDefaultServiceCertificateFromStore(storeLocation: CValuesRef<*>?, storeName: CValuesRef<*>?, findType: CValuesRef<*>?, findValue: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { SetDefaultServiceCertificateFromStore(storeLocation?.getPointer(this), storeName?.getPointer(this), findType?.getPointer(this), findValue) }
    fun SetDefaultServiceCertificateFromStoreByName(subjectName: CPointer<*>?, storeLocation: CPointer<*>?, storeName: CPointer<*>?): Int = checkHresult(abiIChannelCredentials_13(ptr, subjectName, storeLocation, storeName))
    fun SetDefaultServiceCertificateFromStoreByName(subjectName: CValuesRef<*>?, storeLocation: CValuesRef<*>?, storeName: CValuesRef<*>?): Int = memScoped { SetDefaultServiceCertificateFromStoreByName(subjectName?.getPointer(this), storeLocation?.getPointer(this), storeName?.getPointer(this)) }
    fun SetDefaultServiceCertificateFromFile(filename: CPointer<*>?, password: CPointer<*>?, keystorageFlags: CPointer<*>?): Int = checkHresult(abiIChannelCredentials_14(ptr, filename, password, keystorageFlags))
    fun SetDefaultServiceCertificateFromFile(filename: CValuesRef<*>?, password: CValuesRef<*>?, keystorageFlags: CValuesRef<*>?): Int = memScoped { SetDefaultServiceCertificateFromFile(filename?.getPointer(this), password?.getPointer(this), keystorageFlags?.getPointer(this)) }
    fun SetServiceCertificateAuthentication(storeLocation: CPointer<*>?, revocationMode: CPointer<*>?, certificateValidationMode: CPointer<*>?): Int = checkHresult(abiIChannelCredentials_15(ptr, storeLocation, revocationMode, certificateValidationMode))
    fun SetServiceCertificateAuthentication(storeLocation: CValuesRef<*>?, revocationMode: CValuesRef<*>?, certificateValidationMode: CValuesRef<*>?): Int = memScoped { SetServiceCertificateAuthentication(storeLocation?.getPointer(this), revocationMode?.getPointer(this), certificateValidationMode?.getPointer(this)) }
    fun SetIssuedToken(localIssuerAddres: CPointer<*>?, localIssuerBindingType: CPointer<*>?, localIssuerBinding: CPointer<*>?): Int = checkHresult(abiIChannelCredentials_16(ptr, localIssuerAddres, localIssuerBindingType, localIssuerBinding))
    fun SetIssuedToken(localIssuerAddres: CValuesRef<*>?, localIssuerBindingType: CValuesRef<*>?, localIssuerBinding: CValuesRef<*>?): Int = memScoped { SetIssuedToken(localIssuerAddres?.getPointer(this), localIssuerBindingType?.getPointer(this), localIssuerBinding?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x181b448cu, 0xc17cu, 0x4b17u, 0xac6d06699b93198fuL)
    }
}

interface IChannelCredentialsImpl : windows.win32.system.com.IDispatchImpl {
    fun SetWindowsCredential(domain: COpaquePointer?, username: COpaquePointer?, password: COpaquePointer?, impersonationLevel: Int, allowNtlm: Int): Int
    fun SetUserNameCredential(username: COpaquePointer?, password: COpaquePointer?): Int
    fun SetClientCertificateFromStoreByName(subjectName: COpaquePointer?, storeLocation: COpaquePointer?, storeName: COpaquePointer?): Int
    fun SetClientCertificateFromFile(filename: COpaquePointer?, password: COpaquePointer?, keystorageFlags: COpaquePointer?): Int
    fun SetDefaultServiceCertificateFromStoreByName(subjectName: COpaquePointer?, storeLocation: COpaquePointer?, storeName: COpaquePointer?): Int
    fun SetDefaultServiceCertificateFromFile(filename: COpaquePointer?, password: COpaquePointer?, keystorageFlags: COpaquePointer?): Int
    fun SetServiceCertificateAuthentication(storeLocation: COpaquePointer?, revocationMode: COpaquePointer?, certificateValidationMode: COpaquePointer?): Int
    fun SetIssuedToken(localIssuerAddres: COpaquePointer?, localIssuerBindingType: COpaquePointer?, localIssuerBinding: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x181b448cu, 0xc17cu, 0x4b17u, 0xac6d06699b93198fuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x181b448cu, 0xc17cu, 0x4b17u, 0xac6d06699b93198fuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IChannelCredentialsImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IChannelCredentialsImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IChannelCredentialsImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IChannelCredentialsImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: Int, a4: Int -> implemented(self) { (it as IChannelCredentialsImpl).SetWindowsCredential(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IChannelCredentialsImpl).SetUserNameCredential(a0, a1) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IChannelCredentialsImpl).SetClientCertificateFromStoreByName(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IChannelCredentialsImpl).SetClientCertificateFromFile(a0, a1, a2) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IChannelCredentialsImpl).SetDefaultServiceCertificateFromStoreByName(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IChannelCredentialsImpl).SetDefaultServiceCertificateFromFile(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IChannelCredentialsImpl).SetServiceCertificateAuthentication(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IChannelCredentialsImpl).SetIssuedToken(a0, a1, a2) } },
            ))
        }
    }
}

