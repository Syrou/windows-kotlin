@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.ui.notifications

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiINotificationActivationCallback_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), a3.toInt())

open class INotificationActivationCallback(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Activate(appUserModelId: CPointer<*>?, invokedArgs: CPointer<*>?, data: CPointer<*>?, count: UInt): Int = checkHresult(abiINotificationActivationCallback_3(ptr, appUserModelId, invokedArgs, data, count))
    fun Activate(appUserModelId: CValuesRef<*>?, invokedArgs: CValuesRef<*>?, data: CValuesRef<*>?, count: UInt): Int = memScoped { Activate(appUserModelId?.getPointer(this), invokedArgs?.getPointer(this), data?.getPointer(this), count) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x53e31837u, 0x6600u, 0x4a81u, 0x939575cffe746f94uL)
    }
}

interface INotificationActivationCallbackImpl {
    fun Activate(appUserModelId: COpaquePointer?, invokedArgs: COpaquePointer?, data: COpaquePointer?, count: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x53e31837u, 0x6600u, 0x4a81u, 0x939575cffe746f94uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x53e31837u, 0x6600u, 0x4a81u, 0x939575cffe746f94uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt -> implemented(self) { (it as INotificationActivationCallbackImpl).Activate(a0, a1, a2, a3) } },
            ))
        }
    }
}

class NOTIFICATION_USER_INPUT_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var Key: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var Value: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

