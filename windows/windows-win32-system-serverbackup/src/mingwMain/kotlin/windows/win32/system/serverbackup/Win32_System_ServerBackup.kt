@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.system.serverbackup

import kotlinx.cinterop.*
import windows.runtime.*

const val WSB_MAX_OB_STATUS_VALUE_TYPE_PAIR: UInt = 0x5u

const val WSB_MAX_OB_STATUS_ENTRY: UInt = 0x5u

const val WSBAPP_ASYNC_IN_PROGRESS: Int = 7995396

private fun abiIWsbApplicationAsync_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWsbApplicationAsync_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IWsbApplicationAsync(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun QueryStatus(phrResult: CPointer<*>?): Int = checkHresult(abiIWsbApplicationAsync_3(ptr, phrResult))
    fun QueryStatus(phrResult: CValuesRef<*>?): Int = memScoped { QueryStatus(phrResult?.getPointer(this)) }
    fun Abort(): Int = checkHresult(abiIWsbApplicationAsync_4(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x843f6f7u, 0x895cu, 0x44a6u, 0xb0c205a5022aa3a1uL)
    }
}

interface IWsbApplicationAsyncImpl {
    fun QueryStatus(phrResult: COpaquePointer?): Int
    fun Abort(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x843f6f7u, 0x895cu, 0x44a6u, 0xb0c205a5022aa3a1uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x843f6f7u, 0x895cu, 0x44a6u, 0xb0c205a5022aa3a1uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWsbApplicationAsyncImpl).QueryStatus(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWsbApplicationAsyncImpl).Abort() } },
            ))
        }
    }
}

private fun abiIWsbApplicationBackupSupport_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: UInt, a4: CPointer<*>?, a5: CPointer<*>?, a6: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), a3.toInt(), address(a4), address(a5), address(a6))

open class IWsbApplicationBackupSupport(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun CheckConsistency(wszWriterMetadata: CPointer<*>?, wszComponentName: CPointer<*>?, wszComponentLogicalPath: CPointer<*>?, cVolumes: UInt, rgwszSourceVolumePath: CPointer<*>?, rgwszSnapshotVolumePath: CPointer<*>?, ppAsync: CPointer<*>?): Int = checkHresult(abiIWsbApplicationBackupSupport_3(ptr, wszWriterMetadata, wszComponentName, wszComponentLogicalPath, cVolumes, rgwszSourceVolumePath, rgwszSnapshotVolumePath, ppAsync))
    fun CheckConsistency(wszWriterMetadata: CValuesRef<*>?, wszComponentName: CValuesRef<*>?, wszComponentLogicalPath: CValuesRef<*>?, cVolumes: UInt, rgwszSourceVolumePath: CValuesRef<*>?, rgwszSnapshotVolumePath: CValuesRef<*>?, ppAsync: CValuesRef<*>?): Int = memScoped { CheckConsistency(wszWriterMetadata?.getPointer(this), wszComponentName?.getPointer(this), wszComponentLogicalPath?.getPointer(this), cVolumes, rgwszSourceVolumePath?.getPointer(this), rgwszSnapshotVolumePath?.getPointer(this), ppAsync?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1eff3510u, 0x4a27u, 0x46adu, 0xb9e008332f0f4f6duL)
    }
}

interface IWsbApplicationBackupSupportImpl {
    fun CheckConsistency(wszWriterMetadata: COpaquePointer?, wszComponentName: COpaquePointer?, wszComponentLogicalPath: COpaquePointer?, cVolumes: UInt, rgwszSourceVolumePath: COpaquePointer?, rgwszSnapshotVolumePath: COpaquePointer?, ppAsync: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1eff3510u, 0x4a27u, 0x46adu, 0xb9e008332f0f4f6duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x1eff3510u, 0x4a27u, 0x46adu, 0xb9e008332f0f4f6duL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as IWsbApplicationBackupSupportImpl).CheckConsistency(a0, a1, a2, a3, a4, a5, a6) } },
            ))
        }
    }
}

private fun abiIWsbApplicationRestoreSupport_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: UByte): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), a3.toInt())

private fun abiIWsbApplicationRestoreSupport_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: UByte): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), a3.toInt())

private fun abiIWsbApplicationRestoreSupport_5(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), address(a3), address(a4))

private fun abiIWsbApplicationRestoreSupport_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IWsbApplicationRestoreSupport(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun PreRestore(wszWriterMetadata: CPointer<*>?, wszComponentName: CPointer<*>?, wszComponentLogicalPath: CPointer<*>?, bNoRollForward: UByte): Int = checkHresult(abiIWsbApplicationRestoreSupport_3(ptr, wszWriterMetadata, wszComponentName, wszComponentLogicalPath, bNoRollForward))
    fun PreRestore(wszWriterMetadata: CValuesRef<*>?, wszComponentName: CValuesRef<*>?, wszComponentLogicalPath: CValuesRef<*>?, bNoRollForward: UByte): Int = memScoped { PreRestore(wszWriterMetadata?.getPointer(this), wszComponentName?.getPointer(this), wszComponentLogicalPath?.getPointer(this), bNoRollForward) }
    fun PostRestore(wszWriterMetadata: CPointer<*>?, wszComponentName: CPointer<*>?, wszComponentLogicalPath: CPointer<*>?, bNoRollForward: UByte): Int = checkHresult(abiIWsbApplicationRestoreSupport_4(ptr, wszWriterMetadata, wszComponentName, wszComponentLogicalPath, bNoRollForward))
    fun PostRestore(wszWriterMetadata: CValuesRef<*>?, wszComponentName: CValuesRef<*>?, wszComponentLogicalPath: CValuesRef<*>?, bNoRollForward: UByte): Int = memScoped { PostRestore(wszWriterMetadata?.getPointer(this), wszComponentName?.getPointer(this), wszComponentLogicalPath?.getPointer(this), bNoRollForward) }
    fun OrderComponents(cComponents: UInt, rgComponentName: CPointer<*>?, rgComponentLogicalPaths: CPointer<*>?, prgComponentName: CPointer<*>?, prgComponentLogicalPath: CPointer<*>?): Int = checkHresult(abiIWsbApplicationRestoreSupport_5(ptr, cComponents, rgComponentName, rgComponentLogicalPaths, prgComponentName, prgComponentLogicalPath))
    fun OrderComponents(cComponents: UInt, rgComponentName: CValuesRef<*>?, rgComponentLogicalPaths: CValuesRef<*>?, prgComponentName: CValuesRef<*>?, prgComponentLogicalPath: CValuesRef<*>?): Int = memScoped { OrderComponents(cComponents, rgComponentName?.getPointer(this), rgComponentLogicalPaths?.getPointer(this), prgComponentName?.getPointer(this), prgComponentLogicalPath?.getPointer(this)) }
    fun IsRollForwardSupported(pbRollForwardSupported: CPointer<*>?): Int = checkHresult(abiIWsbApplicationRestoreSupport_6(ptr, pbRollForwardSupported))
    fun IsRollForwardSupported(pbRollForwardSupported: CValuesRef<*>?): Int = memScoped { IsRollForwardSupported(pbRollForwardSupported?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8d3bdb38u, 0x4ee8u, 0x4718u, 0x85f9c7dbc4ab77aauL)
    }
}

interface IWsbApplicationRestoreSupportImpl {
    fun PreRestore(wszWriterMetadata: COpaquePointer?, wszComponentName: COpaquePointer?, wszComponentLogicalPath: COpaquePointer?, bNoRollForward: UByte): Int
    fun PostRestore(wszWriterMetadata: COpaquePointer?, wszComponentName: COpaquePointer?, wszComponentLogicalPath: COpaquePointer?, bNoRollForward: UByte): Int
    fun OrderComponents(cComponents: UInt, rgComponentName: COpaquePointer?, rgComponentLogicalPaths: COpaquePointer?, prgComponentName: COpaquePointer?, prgComponentLogicalPath: COpaquePointer?): Int
    fun IsRollForwardSupported(pbRollForwardSupported: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8d3bdb38u, 0x4ee8u, 0x4718u, 0x85f9c7dbc4ab77aauL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x8d3bdb38u, 0x4ee8u, 0x4718u, 0x85f9c7dbc4ab77aauL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: UByte -> implemented(self) { (it as IWsbApplicationRestoreSupportImpl).PreRestore(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: UByte -> implemented(self) { (it as IWsbApplicationRestoreSupportImpl).PostRestore(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IWsbApplicationRestoreSupportImpl).OrderComponents(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWsbApplicationRestoreSupportImpl).IsRollForwardSupported(a0) } },
            ))
        }
    }
}

class WSB_OB_REGISTRATION_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var m_wszResourceDLL: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    val m_guidSnapinId: GUID get() = memberAt(8L)
    var m_dwProviderName: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var m_dwProviderIcon: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var m_bSupportsRemoting: UByte
        get() = memberAt<UByteVar>(32L).value
        set(value) {
            memberAt<UByteVar>(32L).value = value
        }
}

class WSB_OB_STATUS_ENTRY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var m_dwIcon: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var m_dwStatusEntryName: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var m_dwStatusEntryValue: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var m_cValueTypePair: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var m_rgValueTypePair: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

typealias WSB_OB_STATUS_ENTRY_PAIR_TYPE = Int

const val WSB_OB_ET_UNDEFINED: Int = 0

const val WSB_OB_ET_STRING: Int = 1

const val WSB_OB_ET_NUMBER: Int = 2

const val WSB_OB_ET_DATETIME: Int = 3

const val WSB_OB_ET_TIME: Int = 4

const val WSB_OB_ET_SIZE: Int = 5

const val WSB_OB_ET_MAX: Int = 6

class WSB_OB_STATUS_ENTRY_VALUE_TYPE_PAIR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var m_wszObStatusEntryPairValue: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var m_ObStatusEntryPairType: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
}

class WSB_OB_STATUS_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    val m_guidSnapinId: GUID get() = memberAt(0L)
    var m_cStatusEntry: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var m_rgStatusEntry: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

