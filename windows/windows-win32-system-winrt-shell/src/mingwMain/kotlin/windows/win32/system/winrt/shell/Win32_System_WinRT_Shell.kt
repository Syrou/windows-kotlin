@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.system.winrt.shell

import kotlinx.cinterop.*
import windows.runtime.*

typealias CreateProcessMethod = Int

const val CpCreateProcess: Int = 0

const val CpCreateProcessAsUser: Int = 1

const val CpAicLaunchAdminProcess: Int = 2

private fun abiIDDEInitializer_3(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?, a6: CPointer<*>?, a7: CPointer<*>?, a8: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int, Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2), address(a3), address(a4), address(a5), address(a6), address(a7), address(a8))

open class IDDEInitializer(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Initialize(fileExtensionOrProtocol: CPointer<*>?, method0: Int, currentDirectory: CPointer<*>?, execTarget: CPointer<*>?, site: CPointer<*>?, application: CPointer<*>?, targetFile: CPointer<*>?, arguments: CPointer<*>?, verb: CPointer<*>?): Int = checkHresult(abiIDDEInitializer_3(ptr, fileExtensionOrProtocol, method0, currentDirectory, execTarget, site, application, targetFile, arguments, verb))
    fun Initialize(fileExtensionOrProtocol: CValuesRef<*>?, method0: Int, currentDirectory: CValuesRef<*>?, execTarget: CValuesRef<*>?, site: CValuesRef<*>?, application: CValuesRef<*>?, targetFile: CValuesRef<*>?, arguments: CValuesRef<*>?, verb: CValuesRef<*>?): Int = memScoped { Initialize(fileExtensionOrProtocol?.getPointer(this), method0, currentDirectory?.getPointer(this), execTarget?.getPointer(this), site?.getPointer(this), application?.getPointer(this), targetFile?.getPointer(this), arguments?.getPointer(this), verb?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x30dc931fu, 0x33fcu, 0x4ffdu, 0xa168942258cf3ca4uL)
    }
}

interface IDDEInitializerImpl {
    fun Initialize(fileExtensionOrProtocol: COpaquePointer?, method0: Int, currentDirectory: COpaquePointer?, execTarget: COpaquePointer?, site: COpaquePointer?, application: COpaquePointer?, targetFile: COpaquePointer?, arguments: COpaquePointer?, verb: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x30dc931fu, 0x33fcu, 0x4ffdu, 0xa168942258cf3ca4uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x30dc931fu, 0x33fcu, 0x4ffdu, 0xa168942258cf3ca4uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer?, a8: COpaquePointer? -> implemented(self) { (it as IDDEInitializerImpl).Initialize(a0, a1, a2, a3, a4, a5, a6, a7, a8) } },
            ))
        }
    }
}

