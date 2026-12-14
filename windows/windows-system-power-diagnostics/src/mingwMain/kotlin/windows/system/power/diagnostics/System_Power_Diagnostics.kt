@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.system.power.diagnostics

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIBackgroundEnergyDiagnosticsStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBackgroundEnergyDiagnosticsStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBackgroundEnergyDiagnosticsStatics_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class BackgroundEnergyDiagnostics(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val deviceSpecificConversionFactor: Double get() = memScoped {
            val out = alloc<DoubleVar>()
            checkHresult(abiIBackgroundEnergyDiagnosticsStatics_6(factory("Windows.System.Power.Diagnostics.BackgroundEnergyDiagnostics", guidOf(0xd7663702u, 0xd3a6u, 0x46e0u, 0x8f9b50b95bb4f9c5uL)), out.ptr))
            out.value
        }
    
        fun computeTotalEnergyUsage(): ULong = memScoped {
            val out = alloc<ULongVar>()
            checkHresult(abiIBackgroundEnergyDiagnosticsStatics_7(factory("Windows.System.Power.Diagnostics.BackgroundEnergyDiagnostics", guidOf(0xd7663702u, 0xd3a6u, 0x46e0u, 0x8f9b50b95bb4f9c5uL)), out.ptr))
            out.value
        }
    
        fun resetTotalEnergyUsage(): Unit = memScoped {
            checkHresult(abiIBackgroundEnergyDiagnosticsStatics_8(factory("Windows.System.Power.Diagnostics.BackgroundEnergyDiagnostics", guidOf(0xd7663702u, 0xd3a6u, 0x46e0u, 0x8f9b50b95bb4f9c5uL))))
            Unit
        }
    
    }
}

private fun abiIForegroundEnergyDiagnosticsStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIForegroundEnergyDiagnosticsStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIForegroundEnergyDiagnosticsStatics_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class ForegroundEnergyDiagnostics(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val deviceSpecificConversionFactor: Double get() = memScoped {
            val out = alloc<DoubleVar>()
            checkHresult(abiIForegroundEnergyDiagnosticsStatics_6(factory("Windows.System.Power.Diagnostics.ForegroundEnergyDiagnostics", guidOf(0x23ca0917u, 0xcd07u, 0x4609u, 0xbe158fe894c5e41euL)), out.ptr))
            out.value
        }
    
        fun computeTotalEnergyUsage(): ULong = memScoped {
            val out = alloc<ULongVar>()
            checkHresult(abiIForegroundEnergyDiagnosticsStatics_7(factory("Windows.System.Power.Diagnostics.ForegroundEnergyDiagnostics", guidOf(0x23ca0917u, 0xcd07u, 0x4609u, 0xbe158fe894c5e41euL)), out.ptr))
            out.value
        }
    
        fun resetTotalEnergyUsage(): Unit = memScoped {
            checkHresult(abiIForegroundEnergyDiagnosticsStatics_8(factory("Windows.System.Power.Diagnostics.ForegroundEnergyDiagnostics", guidOf(0x23ca0917u, 0xcd07u, 0x4609u, 0xbe158fe894c5e41euL))))
            Unit
        }
    
    }
}

