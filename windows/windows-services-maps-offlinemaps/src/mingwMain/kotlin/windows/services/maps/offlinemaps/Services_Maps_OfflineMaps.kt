@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.services.maps.offlinemaps

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIOfflineMapPackage_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOfflineMapPackage_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOfflineMapPackage_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOfflineMapPackage_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_OfflineMapPackageStartDownloadResult: CValue<GUID> get() = guidOf(0x911272f7u, 0xf5aau, 0x5393u, 0x94a1e96adfad3da4uL)

private fun abiIOfflineMapPackage_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_OfflineMapPackageQueryResult: CValue<GUID> get() = guidOf(0xc01a663du, 0x6d9bu, 0x5385u, 0xae680a65a9544514uL)

private fun abiIOfflineMapPackageStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIOfflineMapPackageStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIOfflineMapPackageStatics_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class OfflineMapPackage(ptr: COpaquePointer) : Inspectable(ptr) {
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIOfflineMapPackage_6(ptr, out.ptr))
        out.value
    }
    val displayName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIOfflineMapPackage_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val enclosingRegionName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIOfflineMapPackage_8(ptr, out.ptr))
        takeHstring(out.value)
    }
    val estimatedSizeInBytes: ULong get() = memScoped {
        val out = alloc<ULongVar>()
        checkHresult(abiIOfflineMapPackage_9(ptr, out.ptr))
        out.value
    }
    fun onStatusChanged(handler: (windows.services.maps.offlinemaps.OfflineMapPackage?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 11, 10, delegate2(guidOf(0x2d2e0d20u, 0x826fu, 0x560cu, 0xb1c1b4bd6fbf329auL)) { a0, a1 ->
            val p0 = lent(a0) { windows.services.maps.offlinemaps.OfflineMapPackage(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    suspend fun requestStartDownloadAsync(): windows.services.maps.offlinemaps.OfflineMapPackageStartDownloadResult? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIOfflineMapPackage_12(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x8654a79eu, 0xc52fu, 0x5f98u, 0xaf0a522466c27246uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.services.maps.offlinemaps.OfflineMapPackageStartDownloadResult(it) }
            }
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa797673bu, 0xa5b5u, 0x4144u, 0xb525e68c8862664buL)
        suspend fun findPackagesAsync(queryPoint: windows.devices.geolocation.Geopoint?): windows.services.maps.offlinemaps.OfflineMapPackageQueryResult? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIOfflineMapPackageStatics_6(factory("Windows.Services.Maps.OfflineMaps.OfflineMapPackage", guidOf(0x185e7922u, 0xa831u, 0x4ab0u, 0x941f6998fa929285uL)), queryPoint?.ptr, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x8a4df3c9u, 0x2595u, 0x5becu, 0x8ba1c1d955f168c0uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.services.maps.offlinemaps.OfflineMapPackageQueryResult(it) }
                }
            }
        }
    
        suspend fun findPackagesInBoundingBoxAsync(queryBoundingBox: windows.devices.geolocation.GeoboundingBox?): windows.services.maps.offlinemaps.OfflineMapPackageQueryResult? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIOfflineMapPackageStatics_7(factory("Windows.Services.Maps.OfflineMaps.OfflineMapPackage", guidOf(0x185e7922u, 0xa831u, 0x4ab0u, 0x941f6998fa929285uL)), queryBoundingBox?.ptr, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x8a4df3c9u, 0x2595u, 0x5becu, 0x8ba1c1d955f168c0uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.services.maps.offlinemaps.OfflineMapPackageQueryResult(it) }
                }
            }
        }
    
        suspend fun findPackagesInGeocircleAsync(queryCircle: windows.devices.geolocation.Geocircle?): windows.services.maps.offlinemaps.OfflineMapPackageQueryResult? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIOfflineMapPackageStatics_8(factory("Windows.Services.Maps.OfflineMaps.OfflineMapPackage", guidOf(0x185e7922u, 0xa831u, 0x4ab0u, 0x941f6998fa929285uL)), queryCircle?.ptr, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x8a4df3c9u, 0x2595u, 0x5becu, 0x8ba1c1d955f168c0uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.services.maps.offlinemaps.OfflineMapPackageQueryResult(it) }
                }
            }
        }
    
    }
}

private fun abiIOfflineMapPackageQueryResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_OfflineMapPackage: CValue<GUID> get() = guidOf(0x2522ebc2u, 0xbd9fu, 0x551bu, 0xb90e6c28152958a0uL)

private fun abiIVectorView_1_6_18305(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_18306(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_OfflineMapPackage(ptr: COpaquePointer) : ComVector<windows.services.maps.offlinemaps.OfflineMapPackage?>(ptr) {
    override operator fun get(index: UInt): windows.services.maps.offlinemaps.OfflineMapPackage? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_18305(ptr, index, out.ptr))
        out.value?.let { windows.services.maps.offlinemaps.OfflineMapPackage(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_18306(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2522ebc2u, 0xbd9fu, 0x551bu, 0xb90e6c28152958a0uL)
    }
}

private fun abiIOfflineMapPackageQueryResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class OfflineMapPackageQueryResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIOfflineMapPackageQueryResult_6(ptr, out.ptr))
        out.value
    }
    val packages: windows.services.maps.offlinemaps.IVectorView_OfflineMapPackage? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIOfflineMapPackageQueryResult_7(ptr, out.ptr))
        out.value?.let { windows.services.maps.offlinemaps.IVectorView_OfflineMapPackage(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x55585411u, 0x39e1u, 0x4e41u, 0xa4e15f4872bee199uL)
    }
}

object OfflineMapPackageQueryStatus {
    const val Success: Int = 0
    const val UnknownError: Int = 1
    const val InvalidCredentials: Int = 2
    const val NetworkFailure: Int = 3
}

private fun abiIOfflineMapPackageStartDownloadResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class OfflineMapPackageStartDownloadResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIOfflineMapPackageStartDownloadResult_6(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd965b918u, 0xd4d6u, 0x4afeu, 0x93783ec71ef11c3duL)
    }
}

object OfflineMapPackageStartDownloadStatus {
    const val Success: Int = 0
    const val UnknownError: Int = 1
    const val InvalidCredentials: Int = 2
    const val DeniedWithoutCapability: Int = 3
}

object OfflineMapPackageStatus {
    const val NotDownloaded: Int = 0
    const val Downloading: Int = 1
    const val Downloaded: Int = 2
    const val Deleting: Int = 3
}

