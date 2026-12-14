@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.media.core.preview

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiISoundLevelBrokerStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SoundLevelBroker(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val soundLevel: Int get() = memScoped {
            val out = alloc<IntVar>()
            checkHresult(abiISoundLevelBrokerStatics_6(factory("Windows.Media.Core.Preview.SoundLevelBroker", guidOf(0x6a633961u, 0xdbedu, 0x464cu, 0xa09a33412f5caa3fuL)), out.ptr))
            out.value
        }
    
        fun onSoundLevelChanged(handler: (Inspectable?, Inspectable?) -> Unit): AutoCloseable = memScoped {
            subscribe(factory("Windows.Media.Core.Preview.SoundLevelBroker", guidOf(0x6a633961u, 0xdbedu, 0x464cu, 0xa09a33412f5caa3fuL)), 7, 8, delegate2(guidOf(0xc50898f6u, 0xc536u, 0x5f47u, 0x85838b2c2438a13buL)) { a0, a1 ->
                val p0 = lent(a0) { Inspectable(it) }
                val p1 = lent(a1) { Inspectable(it) }
                handler(p0, p1)
                p0?.release()
                p1?.release()
            })
        }
    
    }
}

