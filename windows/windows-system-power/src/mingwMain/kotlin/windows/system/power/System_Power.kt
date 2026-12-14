@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.system.power

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIBackgroundEnergyManagerStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBackgroundEnergyManagerStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBackgroundEnergyManagerStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBackgroundEnergyManagerStatics_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBackgroundEnergyManagerStatics_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBackgroundEnergyManagerStatics_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBackgroundEnergyManagerStatics_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBackgroundEnergyManagerStatics_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class BackgroundEnergyManager(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val lowUsageLevel: UInt get() = memScoped {
            val out = alloc<UIntVar>()
            checkHresult(abiIBackgroundEnergyManagerStatics_6(factory("Windows.System.Power.BackgroundEnergyManager", guidOf(0xb3161d95u, 0x1180u, 0x4376u, 0x96e14095568147ceuL)), out.ptr))
            out.value
        }
    
        val nearMaxAcceptableUsageLevel: UInt get() = memScoped {
            val out = alloc<UIntVar>()
            checkHresult(abiIBackgroundEnergyManagerStatics_7(factory("Windows.System.Power.BackgroundEnergyManager", guidOf(0xb3161d95u, 0x1180u, 0x4376u, 0x96e14095568147ceuL)), out.ptr))
            out.value
        }
    
        val maxAcceptableUsageLevel: UInt get() = memScoped {
            val out = alloc<UIntVar>()
            checkHresult(abiIBackgroundEnergyManagerStatics_8(factory("Windows.System.Power.BackgroundEnergyManager", guidOf(0xb3161d95u, 0x1180u, 0x4376u, 0x96e14095568147ceuL)), out.ptr))
            out.value
        }
    
        val excessiveUsageLevel: UInt get() = memScoped {
            val out = alloc<UIntVar>()
            checkHresult(abiIBackgroundEnergyManagerStatics_9(factory("Windows.System.Power.BackgroundEnergyManager", guidOf(0xb3161d95u, 0x1180u, 0x4376u, 0x96e14095568147ceuL)), out.ptr))
            out.value
        }
    
        val nearTerminationUsageLevel: UInt get() = memScoped {
            val out = alloc<UIntVar>()
            checkHresult(abiIBackgroundEnergyManagerStatics_10(factory("Windows.System.Power.BackgroundEnergyManager", guidOf(0xb3161d95u, 0x1180u, 0x4376u, 0x96e14095568147ceuL)), out.ptr))
            out.value
        }
    
        val terminationUsageLevel: UInt get() = memScoped {
            val out = alloc<UIntVar>()
            checkHresult(abiIBackgroundEnergyManagerStatics_11(factory("Windows.System.Power.BackgroundEnergyManager", guidOf(0xb3161d95u, 0x1180u, 0x4376u, 0x96e14095568147ceuL)), out.ptr))
            out.value
        }
    
        val recentEnergyUsage: UInt get() = memScoped {
            val out = alloc<UIntVar>()
            checkHresult(abiIBackgroundEnergyManagerStatics_12(factory("Windows.System.Power.BackgroundEnergyManager", guidOf(0xb3161d95u, 0x1180u, 0x4376u, 0x96e14095568147ceuL)), out.ptr))
            out.value
        }
    
        val recentEnergyUsageLevel: UInt get() = memScoped {
            val out = alloc<UIntVar>()
            checkHresult(abiIBackgroundEnergyManagerStatics_13(factory("Windows.System.Power.BackgroundEnergyManager", guidOf(0xb3161d95u, 0x1180u, 0x4376u, 0x96e14095568147ceuL)), out.ptr))
            out.value
        }
    
        fun onRecentEnergyUsageIncreased(handler: (Inspectable?, Inspectable?) -> Unit): AutoCloseable = memScoped {
            subscribe(factory("Windows.System.Power.BackgroundEnergyManager", guidOf(0xb3161d95u, 0x1180u, 0x4376u, 0x96e14095568147ceuL)), 14, 15, delegate2(guidOf(0xc50898f6u, 0xc536u, 0x5f47u, 0x85838b2c2438a13buL)) { a0, a1 ->
                val p0 = lent(a0) { Inspectable(it) }
                val p1 = lent(a1) { Inspectable(it) }
                handler(p0, p1)
                p0?.release()
                p1?.release()
            })
        }
    
        fun onRecentEnergyUsageReturnedToLow(handler: (Inspectable?, Inspectable?) -> Unit): AutoCloseable = memScoped {
            subscribe(factory("Windows.System.Power.BackgroundEnergyManager", guidOf(0xb3161d95u, 0x1180u, 0x4376u, 0x96e14095568147ceuL)), 16, 17, delegate2(guidOf(0xc50898f6u, 0xc536u, 0x5f47u, 0x85838b2c2438a13buL)) { a0, a1 ->
                val p0 = lent(a0) { Inspectable(it) }
                val p1 = lent(a1) { Inspectable(it) }
                handler(p0, p1)
                p0?.release()
                p1?.release()
            })
        }
    
    }
}

object BatteryStatus {
    const val NotPresent: Int = 0
    const val Discharging: Int = 1
    const val Idle: Int = 2
    const val Charging: Int = 3
}

object EnergySaverStatus {
    const val Disabled: Int = 0
    const val Off: Int = 1
    const val On: Int = 2
}

object EnergySaverStatus2 {
    const val Unknown: Int = 0
    const val Off: Int = 1
    const val Standard: Int = 2
    const val HighSavings: Int = 3
}

private fun abiIForegroundEnergyManagerStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIForegroundEnergyManagerStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIForegroundEnergyManagerStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIForegroundEnergyManagerStatics_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIForegroundEnergyManagerStatics_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIForegroundEnergyManagerStatics_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ForegroundEnergyManager(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val lowUsageLevel: UInt get() = memScoped {
            val out = alloc<UIntVar>()
            checkHresult(abiIForegroundEnergyManagerStatics_6(factory("Windows.System.Power.ForegroundEnergyManager", guidOf(0x9ff86872u, 0xe677u, 0x4814u, 0x9a205337ca732b98uL)), out.ptr))
            out.value
        }
    
        val nearMaxAcceptableUsageLevel: UInt get() = memScoped {
            val out = alloc<UIntVar>()
            checkHresult(abiIForegroundEnergyManagerStatics_7(factory("Windows.System.Power.ForegroundEnergyManager", guidOf(0x9ff86872u, 0xe677u, 0x4814u, 0x9a205337ca732b98uL)), out.ptr))
            out.value
        }
    
        val maxAcceptableUsageLevel: UInt get() = memScoped {
            val out = alloc<UIntVar>()
            checkHresult(abiIForegroundEnergyManagerStatics_8(factory("Windows.System.Power.ForegroundEnergyManager", guidOf(0x9ff86872u, 0xe677u, 0x4814u, 0x9a205337ca732b98uL)), out.ptr))
            out.value
        }
    
        val excessiveUsageLevel: UInt get() = memScoped {
            val out = alloc<UIntVar>()
            checkHresult(abiIForegroundEnergyManagerStatics_9(factory("Windows.System.Power.ForegroundEnergyManager", guidOf(0x9ff86872u, 0xe677u, 0x4814u, 0x9a205337ca732b98uL)), out.ptr))
            out.value
        }
    
        val recentEnergyUsage: UInt get() = memScoped {
            val out = alloc<UIntVar>()
            checkHresult(abiIForegroundEnergyManagerStatics_10(factory("Windows.System.Power.ForegroundEnergyManager", guidOf(0x9ff86872u, 0xe677u, 0x4814u, 0x9a205337ca732b98uL)), out.ptr))
            out.value
        }
    
        val recentEnergyUsageLevel: UInt get() = memScoped {
            val out = alloc<UIntVar>()
            checkHresult(abiIForegroundEnergyManagerStatics_11(factory("Windows.System.Power.ForegroundEnergyManager", guidOf(0x9ff86872u, 0xe677u, 0x4814u, 0x9a205337ca732b98uL)), out.ptr))
            out.value
        }
    
        fun onRecentEnergyUsageIncreased(handler: (Inspectable?, Inspectable?) -> Unit): AutoCloseable = memScoped {
            subscribe(factory("Windows.System.Power.ForegroundEnergyManager", guidOf(0x9ff86872u, 0xe677u, 0x4814u, 0x9a205337ca732b98uL)), 12, 13, delegate2(guidOf(0xc50898f6u, 0xc536u, 0x5f47u, 0x85838b2c2438a13buL)) { a0, a1 ->
                val p0 = lent(a0) { Inspectable(it) }
                val p1 = lent(a1) { Inspectable(it) }
                handler(p0, p1)
                p0?.release()
                p1?.release()
            })
        }
    
        fun onRecentEnergyUsageReturnedToLow(handler: (Inspectable?, Inspectable?) -> Unit): AutoCloseable = memScoped {
            subscribe(factory("Windows.System.Power.ForegroundEnergyManager", guidOf(0x9ff86872u, 0xe677u, 0x4814u, 0x9a205337ca732b98uL)), 14, 15, delegate2(guidOf(0xc50898f6u, 0xc536u, 0x5f47u, 0x85838b2c2438a13buL)) { a0, a1 ->
                val p0 = lent(a0) { Inspectable(it) }
                val p1 = lent(a1) { Inspectable(it) }
                handler(p0, p1)
                p0?.release()
                p1?.release()
            })
        }
    
    }
}

private fun abiIPowerManagerStatics2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPowerManagerStatics2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPowerManagerStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPowerManagerStatics_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPowerManagerStatics_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPowerManagerStatics_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPowerManagerStatics_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PowerManager(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val energySaverStatus2: Int get() = memScoped {
            val out = alloc<IntVar>()
            checkHresult(abiIPowerManagerStatics2_6(factory("Windows.System.Power.PowerManager", guidOf(0x67a446c3u, 0x4f2eu, 0x5d56u, 0xb2e87707c264745buL)), out.ptr))
            out.value
        }
    
        val isEnergySaverStatus2Supported: Boolean get() = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIPowerManagerStatics2_7(factory("Windows.System.Power.PowerManager", guidOf(0x67a446c3u, 0x4f2eu, 0x5d56u, 0xb2e87707c264745buL)), out.ptr))
            out.value.toInt() != 0
        }
    
        fun onEnergySaverStatus2Changed(handler: (Inspectable?, Inspectable?) -> Unit): AutoCloseable = memScoped {
            subscribe(factory("Windows.System.Power.PowerManager", guidOf(0x67a446c3u, 0x4f2eu, 0x5d56u, 0xb2e87707c264745buL)), 8, 9, delegate2(guidOf(0xc50898f6u, 0xc536u, 0x5f47u, 0x85838b2c2438a13buL)) { a0, a1 ->
                val p0 = lent(a0) { Inspectable(it) }
                val p1 = lent(a1) { Inspectable(it) }
                handler(p0, p1)
                p0?.release()
                p1?.release()
            })
        }
    
        val energySaverStatus: Int get() = memScoped {
            val out = alloc<IntVar>()
            checkHresult(abiIPowerManagerStatics_6(factory("Windows.System.Power.PowerManager", guidOf(0x1394825du, 0x62ceu, 0x4364u, 0x98d5aa28c7fbd15buL)), out.ptr))
            out.value
        }
    
        fun onEnergySaverStatusChanged(handler: (Inspectable?, Inspectable?) -> Unit): AutoCloseable = memScoped {
            subscribe(factory("Windows.System.Power.PowerManager", guidOf(0x1394825du, 0x62ceu, 0x4364u, 0x98d5aa28c7fbd15buL)), 7, 8, delegate2(guidOf(0xc50898f6u, 0xc536u, 0x5f47u, 0x85838b2c2438a13buL)) { a0, a1 ->
                val p0 = lent(a0) { Inspectable(it) }
                val p1 = lent(a1) { Inspectable(it) }
                handler(p0, p1)
                p0?.release()
                p1?.release()
            })
        }
    
        val batteryStatus: Int get() = memScoped {
            val out = alloc<IntVar>()
            checkHresult(abiIPowerManagerStatics_9(factory("Windows.System.Power.PowerManager", guidOf(0x1394825du, 0x62ceu, 0x4364u, 0x98d5aa28c7fbd15buL)), out.ptr))
            out.value
        }
    
        fun onBatteryStatusChanged(handler: (Inspectable?, Inspectable?) -> Unit): AutoCloseable = memScoped {
            subscribe(factory("Windows.System.Power.PowerManager", guidOf(0x1394825du, 0x62ceu, 0x4364u, 0x98d5aa28c7fbd15buL)), 10, 11, delegate2(guidOf(0xc50898f6u, 0xc536u, 0x5f47u, 0x85838b2c2438a13buL)) { a0, a1 ->
                val p0 = lent(a0) { Inspectable(it) }
                val p1 = lent(a1) { Inspectable(it) }
                handler(p0, p1)
                p0?.release()
                p1?.release()
            })
        }
    
        val powerSupplyStatus: Int get() = memScoped {
            val out = alloc<IntVar>()
            checkHresult(abiIPowerManagerStatics_12(factory("Windows.System.Power.PowerManager", guidOf(0x1394825du, 0x62ceu, 0x4364u, 0x98d5aa28c7fbd15buL)), out.ptr))
            out.value
        }
    
        fun onPowerSupplyStatusChanged(handler: (Inspectable?, Inspectable?) -> Unit): AutoCloseable = memScoped {
            subscribe(factory("Windows.System.Power.PowerManager", guidOf(0x1394825du, 0x62ceu, 0x4364u, 0x98d5aa28c7fbd15buL)), 13, 14, delegate2(guidOf(0xc50898f6u, 0xc536u, 0x5f47u, 0x85838b2c2438a13buL)) { a0, a1 ->
                val p0 = lent(a0) { Inspectable(it) }
                val p1 = lent(a1) { Inspectable(it) }
                handler(p0, p1)
                p0?.release()
                p1?.release()
            })
        }
    
        val remainingChargePercent: Int get() = memScoped {
            val out = alloc<IntVar>()
            checkHresult(abiIPowerManagerStatics_15(factory("Windows.System.Power.PowerManager", guidOf(0x1394825du, 0x62ceu, 0x4364u, 0x98d5aa28c7fbd15buL)), out.ptr))
            out.value
        }
    
        fun onRemainingChargePercentChanged(handler: (Inspectable?, Inspectable?) -> Unit): AutoCloseable = memScoped {
            subscribe(factory("Windows.System.Power.PowerManager", guidOf(0x1394825du, 0x62ceu, 0x4364u, 0x98d5aa28c7fbd15buL)), 16, 17, delegate2(guidOf(0xc50898f6u, 0xc536u, 0x5f47u, 0x85838b2c2438a13buL)) { a0, a1 ->
                val p0 = lent(a0) { Inspectable(it) }
                val p1 = lent(a1) { Inspectable(it) }
                handler(p0, p1)
                p0?.release()
                p1?.release()
            })
        }
    
        val remainingDischargeTime: windows.foundation.TimeSpan get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIPowerManagerStatics_18(factory("Windows.System.Power.PowerManager", guidOf(0x1394825du, 0x62ceu, 0x4364u, 0x98d5aa28c7fbd15buL)), out))
            windows.foundation.TimeSpan.read(out)
        }
    
        fun onRemainingDischargeTimeChanged(handler: (Inspectable?, Inspectable?) -> Unit): AutoCloseable = memScoped {
            subscribe(factory("Windows.System.Power.PowerManager", guidOf(0x1394825du, 0x62ceu, 0x4364u, 0x98d5aa28c7fbd15buL)), 19, 20, delegate2(guidOf(0xc50898f6u, 0xc536u, 0x5f47u, 0x85838b2c2438a13buL)) { a0, a1 ->
                val p0 = lent(a0) { Inspectable(it) }
                val p1 = lent(a1) { Inspectable(it) }
                handler(p0, p1)
                p0?.release()
                p1?.release()
            })
        }
    
    }
}

object PowerSupplyStatus {
    const val NotPresent: Int = 0
    const val Inadequate: Int = 1
    const val Adequate: Int = 2
}

