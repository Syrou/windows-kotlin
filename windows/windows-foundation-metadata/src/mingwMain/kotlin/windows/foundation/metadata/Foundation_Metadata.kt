@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.foundation.metadata

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIApiInformationStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIApiInformationStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIApiInformationStatics_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3))

private fun abiIApiInformationStatics_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIApiInformationStatics_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIApiInformationStatics_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIApiInformationStatics_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIApiInformationStatics_13(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIApiInformationStatics_14(self: COpaquePointer?, a0: CPointer<*>?, a1: UShort, a2: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiIApiInformationStatics_15(self: COpaquePointer?, a0: CPointer<*>?, a1: UShort, a2: UShort, a3: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt(), address(a3))

class ApiInformation(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        fun isTypePresent(typeName: String): Boolean = memScoped {
            val h0 = hstringOf(typeName)
            val out = alloc<UByteVar>()
            checkHresult(abiIApiInformationStatics_6(factory("Windows.Foundation.Metadata.ApiInformation", guidOf(0x997439feu, 0xf681u, 0x4a11u, 0xb416c13a47e8ba36uL)), h0, out.ptr))
            out.value.toInt() != 0
        }
    
        fun isMethodPresent(typeName: String, methodName: String): Boolean = memScoped {
            val h0 = hstringOf(typeName)
            val h1 = hstringOf(methodName)
            val out = alloc<UByteVar>()
            checkHresult(abiIApiInformationStatics_7(factory("Windows.Foundation.Metadata.ApiInformation", guidOf(0x997439feu, 0xf681u, 0x4a11u, 0xb416c13a47e8ba36uL)), h0, h1, out.ptr))
            out.value.toInt() != 0
        }
    
        fun isMethodPresent(typeName: String, methodName: String, inputParameterCount: UInt): Boolean = memScoped {
            val h0 = hstringOf(typeName)
            val h1 = hstringOf(methodName)
            val out = alloc<UByteVar>()
            checkHresult(abiIApiInformationStatics_8(factory("Windows.Foundation.Metadata.ApiInformation", guidOf(0x997439feu, 0xf681u, 0x4a11u, 0xb416c13a47e8ba36uL)), h0, h1, inputParameterCount, out.ptr))
            out.value.toInt() != 0
        }
    
        fun isEventPresent(typeName: String, eventName: String): Boolean = memScoped {
            val h0 = hstringOf(typeName)
            val h1 = hstringOf(eventName)
            val out = alloc<UByteVar>()
            checkHresult(abiIApiInformationStatics_9(factory("Windows.Foundation.Metadata.ApiInformation", guidOf(0x997439feu, 0xf681u, 0x4a11u, 0xb416c13a47e8ba36uL)), h0, h1, out.ptr))
            out.value.toInt() != 0
        }
    
        fun isPropertyPresent(typeName: String, propertyName: String): Boolean = memScoped {
            val h0 = hstringOf(typeName)
            val h1 = hstringOf(propertyName)
            val out = alloc<UByteVar>()
            checkHresult(abiIApiInformationStatics_10(factory("Windows.Foundation.Metadata.ApiInformation", guidOf(0x997439feu, 0xf681u, 0x4a11u, 0xb416c13a47e8ba36uL)), h0, h1, out.ptr))
            out.value.toInt() != 0
        }
    
        fun isReadOnlyPropertyPresent(typeName: String, propertyName: String): Boolean = memScoped {
            val h0 = hstringOf(typeName)
            val h1 = hstringOf(propertyName)
            val out = alloc<UByteVar>()
            checkHresult(abiIApiInformationStatics_11(factory("Windows.Foundation.Metadata.ApiInformation", guidOf(0x997439feu, 0xf681u, 0x4a11u, 0xb416c13a47e8ba36uL)), h0, h1, out.ptr))
            out.value.toInt() != 0
        }
    
        fun isWriteablePropertyPresent(typeName: String, propertyName: String): Boolean = memScoped {
            val h0 = hstringOf(typeName)
            val h1 = hstringOf(propertyName)
            val out = alloc<UByteVar>()
            checkHresult(abiIApiInformationStatics_12(factory("Windows.Foundation.Metadata.ApiInformation", guidOf(0x997439feu, 0xf681u, 0x4a11u, 0xb416c13a47e8ba36uL)), h0, h1, out.ptr))
            out.value.toInt() != 0
        }
    
        fun isEnumNamedValuePresent(enumTypeName: String, valueName: String): Boolean = memScoped {
            val h0 = hstringOf(enumTypeName)
            val h1 = hstringOf(valueName)
            val out = alloc<UByteVar>()
            checkHresult(abiIApiInformationStatics_13(factory("Windows.Foundation.Metadata.ApiInformation", guidOf(0x997439feu, 0xf681u, 0x4a11u, 0xb416c13a47e8ba36uL)), h0, h1, out.ptr))
            out.value.toInt() != 0
        }
    
        fun isApiContractPresent(contractName: String, majorVersion: UShort): Boolean = memScoped {
            val h0 = hstringOf(contractName)
            val out = alloc<UByteVar>()
            checkHresult(abiIApiInformationStatics_14(factory("Windows.Foundation.Metadata.ApiInformation", guidOf(0x997439feu, 0xf681u, 0x4a11u, 0xb416c13a47e8ba36uL)), h0, majorVersion, out.ptr))
            out.value.toInt() != 0
        }
    
        fun isApiContractPresent(contractName: String, majorVersion: UShort, minorVersion: UShort): Boolean = memScoped {
            val h0 = hstringOf(contractName)
            val out = alloc<UByteVar>()
            checkHresult(abiIApiInformationStatics_15(factory("Windows.Foundation.Metadata.ApiInformation", guidOf(0x997439feu, 0xf681u, 0x4a11u, 0xb416c13a47e8ba36uL)), h0, majorVersion, minorVersion, out.ptr))
            out.value.toInt() != 0
        }
    
    }
}

object AttributeTargets {
    const val All: Int = -1
    const val Delegate: Int = 1
    const val Enum: Int = 2
    const val Event: Int = 4
    const val Field: Int = 8
    const val Interface: Int = 16
    const val Method: Int = 64
    const val Parameter: Int = 128
    const val Property: Int = 256
    const val RuntimeClass: Int = 512
    const val Struct: Int = 1024
    const val InterfaceImpl: Int = 2048
    const val ApiContract: Int = 8192
}

object CompositionType {
    const val Protected: Int = 1
    const val Public: Int = 2
}

object DeprecationType {
    const val Deprecate: Int = 0
    const val Remove: Int = 1
}

object FeatureStage {
    const val AlwaysDisabled: Int = 0
    const val DisabledByDefault: Int = 1
    const val EnabledByDefault: Int = 2
    const val AlwaysEnabled: Int = 3
}

object GCPressureAmount {
    const val Low: Int = 0
    const val Medium: Int = 1
    const val High: Int = 2
}

object MarshalingType {
    const val None: Int = 1
    const val Agile: Int = 2
    const val Standard: Int = 3
    const val InvalidMarshaling: Int = 0
}

object Platform {
    const val Windows: Int = 0
    const val WindowsPhone: Int = 1
}

object ThreadingModel {
    const val STA: Int = 1
    const val MTA: Int = 2
    const val Both: Int = 3
    const val InvalidThreading: Int = 0
}

