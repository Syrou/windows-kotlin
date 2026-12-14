@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.media.librarysharingservices

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIWindowsMediaLibrarySharingDevice_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsMediaLibrarySharingDevice_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsMediaLibrarySharingDevice_9(self: COpaquePointer?, a0: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIWindowsMediaLibrarySharingDevice_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IWindowsMediaLibrarySharingDevice(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_DeviceID(deviceID: CPointer<*>?): Int = checkHresult(abiIWindowsMediaLibrarySharingDevice_7(ptr, deviceID))
    fun get_DeviceID(deviceID: CValuesRef<*>?): Int = memScoped { get_DeviceID(deviceID?.getPointer(this)) }
    fun get_Authorization(authorization: CPointer<*>?): Int = checkHresult(abiIWindowsMediaLibrarySharingDevice_8(ptr, authorization))
    fun get_Authorization(authorization: CValuesRef<*>?): Int = memScoped { get_Authorization(authorization?.getPointer(this)) }
    fun put_Authorization(authorization: Int): Int = checkHresult(abiIWindowsMediaLibrarySharingDevice_9(ptr, authorization))
    fun get_Properties(deviceProperties: CPointer<*>?): Int = checkHresult(abiIWindowsMediaLibrarySharingDevice_10(ptr, deviceProperties))
    fun get_Properties(deviceProperties: CValuesRef<*>?): Int = memScoped { get_Properties(deviceProperties?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3dccc293u, 0x4fd9u, 0x4191u, 0xa25b8e57c5d27bd4uL)
    }
}

interface IWindowsMediaLibrarySharingDeviceImpl : windows.win32.system.com.IDispatchImpl {
    fun get_DeviceID(deviceID: COpaquePointer?): Int
    fun get_Authorization(authorization: COpaquePointer?): Int
    fun put_Authorization(authorization: Int): Int
    fun get_Properties(deviceProperties: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3dccc293u, 0x4fd9u, 0x4191u, 0xa25b8e57c5d27bd4uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3dccc293u, 0x4fd9u, 0x4191u, 0xa25b8e57c5d27bd4uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsMediaLibrarySharingDeviceImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IWindowsMediaLibrarySharingDeviceImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IWindowsMediaLibrarySharingDeviceImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IWindowsMediaLibrarySharingDeviceImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsMediaLibrarySharingDeviceImpl).get_DeviceID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsMediaLibrarySharingDeviceImpl).get_Authorization(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IWindowsMediaLibrarySharingDeviceImpl).put_Authorization(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsMediaLibrarySharingDeviceImpl).get_Properties(a0) } },
            ))
        }
    }
}

private fun abiIWindowsMediaLibrarySharingDeviceProperties_7(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIWindowsMediaLibrarySharingDeviceProperties_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsMediaLibrarySharingDeviceProperties_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IWindowsMediaLibrarySharingDeviceProperties(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Item(index: Int, property: CPointer<*>?): Int = checkHresult(abiIWindowsMediaLibrarySharingDeviceProperties_7(ptr, index, property))
    fun get_Item(index: Int, property: CValuesRef<*>?): Int = memScoped { get_Item(index, property?.getPointer(this)) }
    fun get_Count(count: CPointer<*>?): Int = checkHresult(abiIWindowsMediaLibrarySharingDeviceProperties_8(ptr, count))
    fun get_Count(count: CValuesRef<*>?): Int = memScoped { get_Count(count?.getPointer(this)) }
    fun GetProperty(name: CPointer<*>?, property: CPointer<*>?): Int = checkHresult(abiIWindowsMediaLibrarySharingDeviceProperties_9(ptr, name, property))
    fun GetProperty(name: CValuesRef<*>?, property: CValuesRef<*>?): Int = memScoped { GetProperty(name?.getPointer(this), property?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc4623214u, 0x6b06u, 0x40c5u, 0xa623b2ff4c076bfduL)
    }
}

interface IWindowsMediaLibrarySharingDevicePropertiesImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Item(index: Int, property: COpaquePointer?): Int
    fun get_Count(count: COpaquePointer?): Int
    fun GetProperty(name: COpaquePointer?, property: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc4623214u, 0x6b06u, 0x40c5u, 0xa623b2ff4c076bfduL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc4623214u, 0x6b06u, 0x40c5u, 0xa623b2ff4c076bfduL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsMediaLibrarySharingDevicePropertiesImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IWindowsMediaLibrarySharingDevicePropertiesImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IWindowsMediaLibrarySharingDevicePropertiesImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IWindowsMediaLibrarySharingDevicePropertiesImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IWindowsMediaLibrarySharingDevicePropertiesImpl).get_Item(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsMediaLibrarySharingDevicePropertiesImpl).get_Count(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWindowsMediaLibrarySharingDevicePropertiesImpl).GetProperty(a0, a1) } },
            ))
        }
    }
}

private fun abiIWindowsMediaLibrarySharingDeviceProperty_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsMediaLibrarySharingDeviceProperty_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IWindowsMediaLibrarySharingDeviceProperty(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Name(name: CPointer<*>?): Int = checkHresult(abiIWindowsMediaLibrarySharingDeviceProperty_7(ptr, name))
    fun get_Name(name: CValuesRef<*>?): Int = memScoped { get_Name(name?.getPointer(this)) }
    fun get_Value(value0: CPointer<*>?): Int = checkHresult(abiIWindowsMediaLibrarySharingDeviceProperty_8(ptr, value0))
    fun get_Value(value0: CValuesRef<*>?): Int = memScoped { get_Value(value0?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x81e26927u, 0x7a7du, 0x40a7u, 0x81d4bddc02960e3euL)
    }
}

interface IWindowsMediaLibrarySharingDevicePropertyImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Name(name: COpaquePointer?): Int
    fun get_Value(value0: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x81e26927u, 0x7a7du, 0x40a7u, 0x81d4bddc02960e3euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x81e26927u, 0x7a7du, 0x40a7u, 0x81d4bddc02960e3euL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsMediaLibrarySharingDevicePropertyImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IWindowsMediaLibrarySharingDevicePropertyImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IWindowsMediaLibrarySharingDevicePropertyImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IWindowsMediaLibrarySharingDevicePropertyImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsMediaLibrarySharingDevicePropertyImpl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsMediaLibrarySharingDevicePropertyImpl).get_Value(a0) } },
            ))
        }
    }
}

private fun abiIWindowsMediaLibrarySharingDevices_7(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIWindowsMediaLibrarySharingDevices_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsMediaLibrarySharingDevices_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IWindowsMediaLibrarySharingDevices(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Item(index: Int, device: CPointer<*>?): Int = checkHresult(abiIWindowsMediaLibrarySharingDevices_7(ptr, index, device))
    fun get_Item(index: Int, device: CValuesRef<*>?): Int = memScoped { get_Item(index, device?.getPointer(this)) }
    fun get_Count(count: CPointer<*>?): Int = checkHresult(abiIWindowsMediaLibrarySharingDevices_8(ptr, count))
    fun get_Count(count: CValuesRef<*>?): Int = memScoped { get_Count(count?.getPointer(this)) }
    fun GetDevice(deviceID: CPointer<*>?, device: CPointer<*>?): Int = checkHresult(abiIWindowsMediaLibrarySharingDevices_9(ptr, deviceID, device))
    fun GetDevice(deviceID: CValuesRef<*>?, device: CValuesRef<*>?): Int = memScoped { GetDevice(deviceID?.getPointer(this), device?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1803f9d6u, 0xfe6du, 0x4546u, 0xbf5b992fe8ec12d1uL)
    }
}

interface IWindowsMediaLibrarySharingDevicesImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Item(index: Int, device: COpaquePointer?): Int
    fun get_Count(count: COpaquePointer?): Int
    fun GetDevice(deviceID: COpaquePointer?, device: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1803f9d6u, 0xfe6du, 0x4546u, 0xbf5b992fe8ec12d1uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x1803f9d6u, 0xfe6du, 0x4546u, 0xbf5b992fe8ec12d1uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsMediaLibrarySharingDevicesImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IWindowsMediaLibrarySharingDevicesImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IWindowsMediaLibrarySharingDevicesImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IWindowsMediaLibrarySharingDevicesImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IWindowsMediaLibrarySharingDevicesImpl).get_Item(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsMediaLibrarySharingDevicesImpl).get_Count(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWindowsMediaLibrarySharingDevicesImpl).GetDevice(a0, a1) } },
            ))
        }
    }
}

private fun abiIWindowsMediaLibrarySharingServices_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsMediaLibrarySharingServices_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsMediaLibrarySharingServices_9(self: COpaquePointer?, a0: Short): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIWindowsMediaLibrarySharingServices_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsMediaLibrarySharingServices_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsMediaLibrarySharingServices_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsMediaLibrarySharingServices_13(self: COpaquePointer?, a0: Short): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIWindowsMediaLibrarySharingServices_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsMediaLibrarySharingServices_15(self: COpaquePointer?, a0: Short): Int = method(self, 15).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIWindowsMediaLibrarySharingServices_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsMediaLibrarySharingServices_17(self: COpaquePointer?, a0: Short): Int = method(self, 17).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIWindowsMediaLibrarySharingServices_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsMediaLibrarySharingServices_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsMediaLibrarySharingServices_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsMediaLibrarySharingServices_21(self: COpaquePointer?, a0: Short): Int = method(self, 21).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIWindowsMediaLibrarySharingServices_22(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Short): Int = method(self, 22).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt())

private fun abiIWindowsMediaLibrarySharingServices_23(self: COpaquePointer?, a0: CPointer<*>?, a1: Short): Int = method(self, 23).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIWindowsMediaLibrarySharingServices_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsMediaLibrarySharingServices_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IWindowsMediaLibrarySharingServices(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun showShareMediaCPL(device: CPointer<*>?): Int = checkHresult(abiIWindowsMediaLibrarySharingServices_7(ptr, device))
    fun showShareMediaCPL(device: CValuesRef<*>?): Int = memScoped { showShareMediaCPL(device?.getPointer(this)) }
    fun get_userHomeMediaSharingState(sharingEnabled: CPointer<*>?): Int = checkHresult(abiIWindowsMediaLibrarySharingServices_8(ptr, sharingEnabled))
    fun get_userHomeMediaSharingState(sharingEnabled: CValuesRef<*>?): Int = memScoped { get_userHomeMediaSharingState(sharingEnabled?.getPointer(this)) }
    fun put_userHomeMediaSharingState(sharingEnabled: Short): Int = checkHresult(abiIWindowsMediaLibrarySharingServices_9(ptr, sharingEnabled))
    fun get_userHomeMediaSharingLibraryName(libraryName: CPointer<*>?): Int = checkHresult(abiIWindowsMediaLibrarySharingServices_10(ptr, libraryName))
    fun get_userHomeMediaSharingLibraryName(libraryName: CValuesRef<*>?): Int = memScoped { get_userHomeMediaSharingLibraryName(libraryName?.getPointer(this)) }
    fun put_userHomeMediaSharingLibraryName(libraryName: CPointer<*>?): Int = checkHresult(abiIWindowsMediaLibrarySharingServices_11(ptr, libraryName))
    fun put_userHomeMediaSharingLibraryName(libraryName: CValuesRef<*>?): Int = memScoped { put_userHomeMediaSharingLibraryName(libraryName?.getPointer(this)) }
    fun get_computerHomeMediaSharingAllowedState(sharingAllowed: CPointer<*>?): Int = checkHresult(abiIWindowsMediaLibrarySharingServices_12(ptr, sharingAllowed))
    fun get_computerHomeMediaSharingAllowedState(sharingAllowed: CValuesRef<*>?): Int = memScoped { get_computerHomeMediaSharingAllowedState(sharingAllowed?.getPointer(this)) }
    fun put_computerHomeMediaSharingAllowedState(sharingAllowed: Short): Int = checkHresult(abiIWindowsMediaLibrarySharingServices_13(ptr, sharingAllowed))
    fun get_userInternetMediaSharingState(sharingEnabled: CPointer<*>?): Int = checkHresult(abiIWindowsMediaLibrarySharingServices_14(ptr, sharingEnabled))
    fun get_userInternetMediaSharingState(sharingEnabled: CValuesRef<*>?): Int = memScoped { get_userInternetMediaSharingState(sharingEnabled?.getPointer(this)) }
    fun put_userInternetMediaSharingState(sharingEnabled: Short): Int = checkHresult(abiIWindowsMediaLibrarySharingServices_15(ptr, sharingEnabled))
    fun get_computerInternetMediaSharingAllowedState(sharingAllowed: CPointer<*>?): Int = checkHresult(abiIWindowsMediaLibrarySharingServices_16(ptr, sharingAllowed))
    fun get_computerInternetMediaSharingAllowedState(sharingAllowed: CValuesRef<*>?): Int = memScoped { get_computerInternetMediaSharingAllowedState(sharingAllowed?.getPointer(this)) }
    fun put_computerInternetMediaSharingAllowedState(sharingAllowed: Short): Int = checkHresult(abiIWindowsMediaLibrarySharingServices_17(ptr, sharingAllowed))
    fun get_internetMediaSharingSecurityGroup(securityGroup: CPointer<*>?): Int = checkHresult(abiIWindowsMediaLibrarySharingServices_18(ptr, securityGroup))
    fun get_internetMediaSharingSecurityGroup(securityGroup: CValuesRef<*>?): Int = memScoped { get_internetMediaSharingSecurityGroup(securityGroup?.getPointer(this)) }
    fun put_internetMediaSharingSecurityGroup(securityGroup: CPointer<*>?): Int = checkHresult(abiIWindowsMediaLibrarySharingServices_19(ptr, securityGroup))
    fun put_internetMediaSharingSecurityGroup(securityGroup: CValuesRef<*>?): Int = memScoped { put_internetMediaSharingSecurityGroup(securityGroup?.getPointer(this)) }
    fun get_allowSharingToAllDevices(sharingEnabled: CPointer<*>?): Int = checkHresult(abiIWindowsMediaLibrarySharingServices_20(ptr, sharingEnabled))
    fun get_allowSharingToAllDevices(sharingEnabled: CValuesRef<*>?): Int = memScoped { get_allowSharingToAllDevices(sharingEnabled?.getPointer(this)) }
    fun put_allowSharingToAllDevices(sharingEnabled: Short): Int = checkHresult(abiIWindowsMediaLibrarySharingServices_21(ptr, sharingEnabled))
    fun setDefaultAuthorization(MACAddresses: CPointer<*>?, friendlyName: CPointer<*>?, authorization: Short): Int = checkHresult(abiIWindowsMediaLibrarySharingServices_22(ptr, MACAddresses, friendlyName, authorization))
    fun setDefaultAuthorization(MACAddresses: CValuesRef<*>?, friendlyName: CValuesRef<*>?, authorization: Short): Int = memScoped { setDefaultAuthorization(MACAddresses?.getPointer(this), friendlyName?.getPointer(this), authorization) }
    fun setAuthorizationState(MACAddress: CPointer<*>?, authorizationState: Short): Int = checkHresult(abiIWindowsMediaLibrarySharingServices_23(ptr, MACAddress, authorizationState))
    fun setAuthorizationState(MACAddress: CValuesRef<*>?, authorizationState: Short): Int = memScoped { setAuthorizationState(MACAddress?.getPointer(this), authorizationState) }
    fun getAllDevices(devices: CPointer<*>?): Int = checkHresult(abiIWindowsMediaLibrarySharingServices_24(ptr, devices))
    fun getAllDevices(devices: CValuesRef<*>?): Int = memScoped { getAllDevices(devices?.getPointer(this)) }
    fun get_customSettingsApplied(customSettingsApplied: CPointer<*>?): Int = checkHresult(abiIWindowsMediaLibrarySharingServices_25(ptr, customSettingsApplied))
    fun get_customSettingsApplied(customSettingsApplied: CValuesRef<*>?): Int = memScoped { get_customSettingsApplied(customSettingsApplied?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1f5f85eu, 0xa81u, 0x40dau, 0xa7c821ef3af8440cuL)
    }
}

interface IWindowsMediaLibrarySharingServicesImpl : windows.win32.system.com.IDispatchImpl {
    fun showShareMediaCPL(device: COpaquePointer?): Int
    fun get_userHomeMediaSharingState(sharingEnabled: COpaquePointer?): Int
    fun put_userHomeMediaSharingState(sharingEnabled: Short): Int
    fun get_userHomeMediaSharingLibraryName(libraryName: COpaquePointer?): Int
    fun put_userHomeMediaSharingLibraryName(libraryName: COpaquePointer?): Int
    fun get_computerHomeMediaSharingAllowedState(sharingAllowed: COpaquePointer?): Int
    fun put_computerHomeMediaSharingAllowedState(sharingAllowed: Short): Int
    fun get_userInternetMediaSharingState(sharingEnabled: COpaquePointer?): Int
    fun put_userInternetMediaSharingState(sharingEnabled: Short): Int
    fun get_computerInternetMediaSharingAllowedState(sharingAllowed: COpaquePointer?): Int
    fun put_computerInternetMediaSharingAllowedState(sharingAllowed: Short): Int
    fun get_internetMediaSharingSecurityGroup(securityGroup: COpaquePointer?): Int
    fun put_internetMediaSharingSecurityGroup(securityGroup: COpaquePointer?): Int
    fun get_allowSharingToAllDevices(sharingEnabled: COpaquePointer?): Int
    fun put_allowSharingToAllDevices(sharingEnabled: Short): Int
    fun setDefaultAuthorization(MACAddresses: COpaquePointer?, friendlyName: COpaquePointer?, authorization: Short): Int
    fun setAuthorizationState(MACAddress: COpaquePointer?, authorizationState: Short): Int
    fun getAllDevices(devices: COpaquePointer?): Int
    fun get_customSettingsApplied(customSettingsApplied: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1f5f85eu, 0xa81u, 0x40dau, 0xa7c821ef3af8440cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x1f5f85eu, 0xa81u, 0x40dau, 0xa7c821ef3af8440cuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsMediaLibrarySharingServicesImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IWindowsMediaLibrarySharingServicesImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IWindowsMediaLibrarySharingServicesImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IWindowsMediaLibrarySharingServicesImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsMediaLibrarySharingServicesImpl).showShareMediaCPL(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsMediaLibrarySharingServicesImpl).get_userHomeMediaSharingState(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IWindowsMediaLibrarySharingServicesImpl).put_userHomeMediaSharingState(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsMediaLibrarySharingServicesImpl).get_userHomeMediaSharingLibraryName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsMediaLibrarySharingServicesImpl).put_userHomeMediaSharingLibraryName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsMediaLibrarySharingServicesImpl).get_computerHomeMediaSharingAllowedState(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IWindowsMediaLibrarySharingServicesImpl).put_computerHomeMediaSharingAllowedState(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsMediaLibrarySharingServicesImpl).get_userInternetMediaSharingState(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IWindowsMediaLibrarySharingServicesImpl).put_userInternetMediaSharingState(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsMediaLibrarySharingServicesImpl).get_computerInternetMediaSharingAllowedState(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IWindowsMediaLibrarySharingServicesImpl).put_computerInternetMediaSharingAllowedState(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsMediaLibrarySharingServicesImpl).get_internetMediaSharingSecurityGroup(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsMediaLibrarySharingServicesImpl).put_internetMediaSharingSecurityGroup(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsMediaLibrarySharingServicesImpl).get_allowSharingToAllDevices(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IWindowsMediaLibrarySharingServicesImpl).put_allowSharingToAllDevices(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Short -> implemented(self) { (it as IWindowsMediaLibrarySharingServicesImpl).setDefaultAuthorization(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Short -> implemented(self) { (it as IWindowsMediaLibrarySharingServicesImpl).setAuthorizationState(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsMediaLibrarySharingServicesImpl).getAllDevices(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsMediaLibrarySharingServicesImpl).get_customSettingsApplied(a0) } },
            ))
        }
    }
}

typealias WindowsMediaLibrarySharingDeviceAuthorizationStatus = Int

const val DEVICE_AUTHORIZATION_UNKNOWN: Int = 0

const val DEVICE_AUTHORIZATION_ALLOWED: Int = 1

const val DEVICE_AUTHORIZATION_DENIED: Int = 2

val WindowsMediaLibrarySharingServices: CValue<GUID> get() = guidOf(0xad581b00u, 0x7b64u, 0x4e59u, 0xa38dd2c5bf51ddb3uL)

