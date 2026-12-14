@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.applicationmodel.useractivities.core

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiICoreUserActivityManagerStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiICoreUserActivityManagerStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: Long, a2: Long, a3: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1, a2, address(a3))

class CoreUserActivityManager(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        fun createUserActivitySessionInBackground(activity: windows.applicationmodel.useractivities.UserActivity?): windows.applicationmodel.useractivities.UserActivitySession? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICoreUserActivityManagerStatics_6(factory("Windows.ApplicationModel.UserActivities.Core.CoreUserActivityManager", guidOf(0xca3adb02u, 0xa4beu, 0x4d4du, 0xbfa86795f4264efbuL)), activity?.ptr, out.ptr))
            out.value?.let { windows.applicationmodel.useractivities.UserActivitySession(it) }
        }
    
        suspend fun deleteUserActivitySessionsInTimeRangeAsync(channel: windows.applicationmodel.useractivities.UserActivityChannel?, startTime: windows.foundation.DateTime, endTime: windows.foundation.DateTime): Unit {
            val operation = memScoped {
                val s1 = allocArray<LongVar>(1)
                startTime.write(s1)
                val s2 = allocArray<LongVar>(1)
                endTime.write(s2)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiICoreUserActivityManagerStatics_7(factory("Windows.ApplicationModel.UserActivities.Core.CoreUserActivityManager", guidOf(0xca3adb02u, 0xa4beu, 0x4d4du, 0xbfa86795f4264efbuL)), channel?.ptr, byValue(s1, 8L), byValue(s2, 8L), out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
                results(op, 8)
            }
        }
    
    }
}

