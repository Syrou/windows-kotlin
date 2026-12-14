@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.ui.xaml.diagnostics

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(2)

const val E_UNKNOWNTYPE: Int = -2144665560

fun InitializeXamlDiagnostic(endPointName: CPointer<*>?, pid: UInt, wszDllXamlDiagnostics: CPointer<*>?, wszTAPDllName: CPointer<*>?, tapClsid: CValue<GUID>): Int = memScoped { proc(procs, 0, "Windows.UI.Xaml.dll", "InitializeXamlDiagnostic").toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(endPointName), pid.toInt(), address(wszDllXamlDiagnostics), address(wszTAPDllName), byValue(tapClsid.getPointer(this), sizeOf<GUID>())) }

fun InitializeXamlDiagnostic(endPointName: CValuesRef<*>?, pid: UInt, wszDllXamlDiagnostics: CValuesRef<*>?, wszTAPDllName: CValuesRef<*>?, tapClsid: CValue<GUID>): Int = memScoped { InitializeXamlDiagnostic(endPointName?.getPointer(this), pid, wszDllXamlDiagnostics?.getPointer(this), wszTAPDllName?.getPointer(this), tapClsid) }

fun InitializeXamlDiagnosticsEx(endPointName: CPointer<*>?, pid: UInt, wszDllXamlDiagnostics: CPointer<*>?, wszTAPDllName: CPointer<*>?, tapClsid: CValue<GUID>, wszInitializationData: CPointer<*>?): Int = memScoped { proc(procs, 1, "Windows.UI.Xaml.dll", "InitializeXamlDiagnosticsEx").toCPointer<CFunction<(Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(endPointName), pid.toInt(), address(wszDllXamlDiagnostics), address(wszTAPDllName), byValue(tapClsid.getPointer(this), sizeOf<GUID>()), address(wszInitializationData)) }

fun InitializeXamlDiagnosticsEx(endPointName: CValuesRef<*>?, pid: UInt, wszDllXamlDiagnostics: CValuesRef<*>?, wszTAPDllName: CValuesRef<*>?, tapClsid: CValue<GUID>, wszInitializationData: CValuesRef<*>?): Int = memScoped { InitializeXamlDiagnosticsEx(endPointName?.getPointer(this), pid, wszDllXamlDiagnostics?.getPointer(this), wszTAPDllName?.getPointer(this), tapClsid, wszInitializationData?.getPointer(this)) }

typealias BaseValueSource = Int

const val BaseValueSourceUnknown: Int = 0

const val BaseValueSourceDefault: Int = 1

const val BaseValueSourceBuiltInStyle: Int = 2

const val BaseValueSourceStyle: Int = 3

const val BaseValueSourceLocal: Int = 4

const val Inherited: Int = 5

const val DefaultStyleTrigger: Int = 6

const val TemplateTrigger: Int = 7

const val StyleTrigger: Int = 8

const val ImplicitStyleReference: Int = 9

const val ParentTemplate: Int = 10

const val ParentTemplateTrigger: Int = 11

const val Animation: Int = 12

const val Coercion: Int = 13

const val BaseValueSourceVisualState: Int = 14

class BitmapDescription(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var Width: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Height: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Format: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var AlphaMode: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
}

class CollectionElementValue(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var Index: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ValueType: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var Value: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var MetadataBits: Long
        get() = memberAt<LongVar>(24L).value
        set(value) {
            memberAt<LongVar>(24L).value = value
        }
}

class EnumType(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var Name: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var ValueInts: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var ValueStrings: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

private fun abiIBitmapData_3(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2), address(a3))

private fun abiIBitmapData_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBitmapData_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBitmapData_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IBitmapData(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun CopyBytesTo(sourceOffsetInBytes: UInt, maxBytesToCopy: UInt, pvBytes: CPointer<*>?, numberOfBytesCopied: CPointer<*>?): Int = checkHresult(abiIBitmapData_3(ptr, sourceOffsetInBytes, maxBytesToCopy, pvBytes, numberOfBytesCopied))
    fun CopyBytesTo(sourceOffsetInBytes: UInt, maxBytesToCopy: UInt, pvBytes: CValuesRef<*>?, numberOfBytesCopied: CValuesRef<*>?): Int = memScoped { CopyBytesTo(sourceOffsetInBytes, maxBytesToCopy, pvBytes?.getPointer(this), numberOfBytesCopied?.getPointer(this)) }
    fun GetStride(pStride: CPointer<*>?): Int = checkHresult(abiIBitmapData_4(ptr, pStride))
    fun GetStride(pStride: CValuesRef<*>?): Int = memScoped { GetStride(pStride?.getPointer(this)) }
    fun GetBitmapDescription(pBitmapDescription: CPointer<*>?): Int = checkHresult(abiIBitmapData_5(ptr, pBitmapDescription))
    fun GetBitmapDescription(pBitmapDescription: CValuesRef<*>?): Int = memScoped { GetBitmapDescription(pBitmapDescription?.getPointer(this)) }
    fun GetSourceBitmapDescription(pBitmapDescription: CPointer<*>?): Int = checkHresult(abiIBitmapData_6(ptr, pBitmapDescription))
    fun GetSourceBitmapDescription(pBitmapDescription: CValuesRef<*>?): Int = memScoped { GetSourceBitmapDescription(pBitmapDescription?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd1a34ef2u, 0xcad8u, 0x4635u, 0xa3d2fcda8d3f3cafuL)
    }
}

interface IBitmapDataImpl {
    fun CopyBytesTo(sourceOffsetInBytes: UInt, maxBytesToCopy: UInt, pvBytes: COpaquePointer?, numberOfBytesCopied: COpaquePointer?): Int
    fun GetStride(pStride: COpaquePointer?): Int
    fun GetBitmapDescription(pBitmapDescription: COpaquePointer?): Int
    fun GetSourceBitmapDescription(pBitmapDescription: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd1a34ef2u, 0xcad8u, 0x4635u, 0xa3d2fcda8d3f3cafuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd1a34ef2u, 0xcad8u, 0x4635u, 0xa3d2fcda8d3f3cafuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IBitmapDataImpl).CopyBytesTo(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBitmapDataImpl).GetStride(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBitmapDataImpl).GetBitmapDescription(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBitmapDataImpl).GetSourceBitmapDescription(a0) } },
            ))
        }
    }
}

private fun abiIVisualTreeService_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVisualTreeService_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVisualTreeService_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIVisualTreeService_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIVisualTreeService_7(self: COpaquePointer?, a0: ULong, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), a0.toLong(), address(a1), address(a2), address(a3), address(a4))

private fun abiIVisualTreeService_8(self: COpaquePointer?, a0: ULong, a1: ULong, a2: UInt): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), a0.toLong(), a1.toLong(), a2.toInt())

private fun abiIVisualTreeService_9(self: COpaquePointer?, a0: ULong, a1: UInt): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), a0.toLong(), a1.toInt())

private fun abiIVisualTreeService_10(self: COpaquePointer?, a0: ULong, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0.toLong(), address(a1))

private fun abiIVisualTreeService_11(self: COpaquePointer?, a0: ULong, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toLong(), a1.toInt(), address(a2), address(a3))

private fun abiIVisualTreeService_12(self: COpaquePointer?, a0: ULong, a1: ULong, a2: UInt): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), a0.toLong(), a1.toLong(), a2.toInt())

private fun abiIVisualTreeService_13(self: COpaquePointer?, a0: ULong, a1: UInt): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), a0.toLong(), a1.toInt())

private fun abiIVisualTreeService_14(self: COpaquePointer?, a0: ULong): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0.toLong())

open class IVisualTreeService(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun AdviseVisualTreeChange(pCallback: CPointer<*>?): Int = checkHresult(abiIVisualTreeService_3(ptr, pCallback))
    fun AdviseVisualTreeChange(pCallback: CValuesRef<*>?): Int = memScoped { AdviseVisualTreeChange(pCallback?.getPointer(this)) }
    fun UnadviseVisualTreeChange(pCallback: CPointer<*>?): Int = checkHresult(abiIVisualTreeService_4(ptr, pCallback))
    fun UnadviseVisualTreeChange(pCallback: CValuesRef<*>?): Int = memScoped { UnadviseVisualTreeChange(pCallback?.getPointer(this)) }
    fun GetEnums(pCount: CPointer<*>?, ppEnums: CPointer<*>?): Int = checkHresult(abiIVisualTreeService_5(ptr, pCount, ppEnums))
    fun GetEnums(pCount: CValuesRef<*>?, ppEnums: CValuesRef<*>?): Int = memScoped { GetEnums(pCount?.getPointer(this), ppEnums?.getPointer(this)) }
    fun CreateInstance(typeName: CPointer<*>?, value0: CPointer<*>?, pInstanceHandle: CPointer<*>?): Int = checkHresult(abiIVisualTreeService_6(ptr, typeName, value0, pInstanceHandle))
    fun CreateInstance(typeName: CValuesRef<*>?, value0: CValuesRef<*>?, pInstanceHandle: CValuesRef<*>?): Int = memScoped { CreateInstance(typeName?.getPointer(this), value0?.getPointer(this), pInstanceHandle?.getPointer(this)) }
    fun GetPropertyValuesChain(instanceHandle: ULong, pSourceCount: CPointer<*>?, ppPropertySources: CPointer<*>?, pPropertyCount: CPointer<*>?, ppPropertyValues: CPointer<*>?): Int = checkHresult(abiIVisualTreeService_7(ptr, instanceHandle, pSourceCount, ppPropertySources, pPropertyCount, ppPropertyValues))
    fun GetPropertyValuesChain(instanceHandle: ULong, pSourceCount: CValuesRef<*>?, ppPropertySources: CValuesRef<*>?, pPropertyCount: CValuesRef<*>?, ppPropertyValues: CValuesRef<*>?): Int = memScoped { GetPropertyValuesChain(instanceHandle, pSourceCount?.getPointer(this), ppPropertySources?.getPointer(this), pPropertyCount?.getPointer(this), ppPropertyValues?.getPointer(this)) }
    fun SetProperty(instanceHandle: ULong, value0: ULong, propertyIndex: UInt): Int = checkHresult(abiIVisualTreeService_8(ptr, instanceHandle, value0, propertyIndex))
    fun ClearProperty(instanceHandle: ULong, propertyIndex: UInt): Int = checkHresult(abiIVisualTreeService_9(ptr, instanceHandle, propertyIndex))
    fun GetCollectionCount(instanceHandle: ULong, pCollectionSize: CPointer<*>?): Int = checkHresult(abiIVisualTreeService_10(ptr, instanceHandle, pCollectionSize))
    fun GetCollectionCount(instanceHandle: ULong, pCollectionSize: CValuesRef<*>?): Int = memScoped { GetCollectionCount(instanceHandle, pCollectionSize?.getPointer(this)) }
    fun GetCollectionElements(instanceHandle: ULong, startIndex: UInt, pElementCount: CPointer<*>?, ppElementValues: CPointer<*>?): Int = checkHresult(abiIVisualTreeService_11(ptr, instanceHandle, startIndex, pElementCount, ppElementValues))
    fun GetCollectionElements(instanceHandle: ULong, startIndex: UInt, pElementCount: CValuesRef<*>?, ppElementValues: CValuesRef<*>?): Int = memScoped { GetCollectionElements(instanceHandle, startIndex, pElementCount?.getPointer(this), ppElementValues?.getPointer(this)) }
    fun AddChild(parent: ULong, child: ULong, index: UInt): Int = checkHresult(abiIVisualTreeService_12(ptr, parent, child, index))
    fun RemoveChild(parent: ULong, index: UInt): Int = checkHresult(abiIVisualTreeService_13(ptr, parent, index))
    fun ClearChildren(parent: ULong): Int = checkHresult(abiIVisualTreeService_14(ptr, parent))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa593b11au, 0xd17fu, 0x48bbu, 0x8f6683910731c8a5uL)
    }
}

interface IVisualTreeServiceImpl {
    fun AdviseVisualTreeChange(pCallback: COpaquePointer?): Int
    fun UnadviseVisualTreeChange(pCallback: COpaquePointer?): Int
    fun GetEnums(pCount: COpaquePointer?, ppEnums: COpaquePointer?): Int
    fun CreateInstance(typeName: COpaquePointer?, value0: COpaquePointer?, pInstanceHandle: COpaquePointer?): Int
    fun GetPropertyValuesChain(instanceHandle: ULong, pSourceCount: COpaquePointer?, ppPropertySources: COpaquePointer?, pPropertyCount: COpaquePointer?, ppPropertyValues: COpaquePointer?): Int
    fun SetProperty(instanceHandle: ULong, value0: ULong, propertyIndex: UInt): Int
    fun ClearProperty(instanceHandle: ULong, propertyIndex: UInt): Int
    fun GetCollectionCount(instanceHandle: ULong, pCollectionSize: COpaquePointer?): Int
    fun GetCollectionElements(instanceHandle: ULong, startIndex: UInt, pElementCount: COpaquePointer?, ppElementValues: COpaquePointer?): Int
    fun AddChild(parent: ULong, child: ULong, index: UInt): Int
    fun RemoveChild(parent: ULong, index: UInt): Int
    fun ClearChildren(parent: ULong): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa593b11au, 0xd17fu, 0x48bbu, 0x8f6683910731c8a5uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa593b11au, 0xd17fu, 0x48bbu, 0x8f6683910731c8a5uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVisualTreeServiceImpl).AdviseVisualTreeChange(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVisualTreeServiceImpl).UnadviseVisualTreeChange(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IVisualTreeServiceImpl).GetEnums(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IVisualTreeServiceImpl).CreateInstance(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IVisualTreeServiceImpl).GetPropertyValuesChain(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: UInt -> implemented(self) { (it as IVisualTreeServiceImpl).SetProperty(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt -> implemented(self) { (it as IVisualTreeServiceImpl).ClearProperty(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as IVisualTreeServiceImpl).GetCollectionCount(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IVisualTreeServiceImpl).GetCollectionElements(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: UInt -> implemented(self) { (it as IVisualTreeServiceImpl).AddChild(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt -> implemented(self) { (it as IVisualTreeServiceImpl).RemoveChild(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as IVisualTreeServiceImpl).ClearChildren(a0) } },
            ))
        }
    }
}

private fun abiIVisualTreeService2_15(self: COpaquePointer?, a0: ULong, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), a0.toLong(), address(a1), address(a2))

private fun abiIVisualTreeService2_16(self: COpaquePointer?, a0: ULong, a1: UInt, a2: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), a0.toLong(), a1.toInt(), address(a2))

private fun abiIVisualTreeService2_17(self: COpaquePointer?, a0: ULong, a1: ULong, a2: ULong): Int = method(self, 17).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), a0.toLong(), a1.toLong(), a2.toLong())

private fun abiIVisualTreeService2_18(self: COpaquePointer?, a0: ULong, a1: Int, a2: UInt, a3: UInt, a4: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long, Int, Int, Int, Long) -> Int>>()!!(address(self), a0.toLong(), a1, a2.toInt(), a3.toInt(), address(a4))

open class IVisualTreeService2(ptr: COpaquePointer) : IVisualTreeService(ptr) {
    fun GetPropertyIndex(`object`: ULong, propertyName: CPointer<*>?, pPropertyIndex: CPointer<*>?): Int = checkHresult(abiIVisualTreeService2_15(ptr, `object`, propertyName, pPropertyIndex))
    fun GetPropertyIndex(`object`: ULong, propertyName: CValuesRef<*>?, pPropertyIndex: CValuesRef<*>?): Int = memScoped { GetPropertyIndex(`object`, propertyName?.getPointer(this), pPropertyIndex?.getPointer(this)) }
    fun GetProperty(`object`: ULong, propertyIndex: UInt, pValue: CPointer<*>?): Int = checkHresult(abiIVisualTreeService2_16(ptr, `object`, propertyIndex, pValue))
    fun GetProperty(`object`: ULong, propertyIndex: UInt, pValue: CValuesRef<*>?): Int = memScoped { GetProperty(`object`, propertyIndex, pValue?.getPointer(this)) }
    fun ReplaceResource(resourceDictionary: ULong, key: ULong, newValue: ULong): Int = checkHresult(abiIVisualTreeService2_17(ptr, resourceDictionary, key, newValue))
    fun RenderTargetBitmap(handle: ULong, options: Int, maxPixelWidth: UInt, maxPixelHeight: UInt, ppBitmapData: CPointer<*>?): Int = checkHresult(abiIVisualTreeService2_18(ptr, handle, options, maxPixelWidth, maxPixelHeight, ppBitmapData))
    fun RenderTargetBitmap(handle: ULong, options: Int, maxPixelWidth: UInt, maxPixelHeight: UInt, ppBitmapData: CValuesRef<*>?): Int = memScoped { RenderTargetBitmap(handle, options, maxPixelWidth, maxPixelHeight, ppBitmapData?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x130f5136u, 0xec43u, 0x4f61u, 0x89c79801a36d2e95uL)
    }
}

interface IVisualTreeService2Impl : IVisualTreeServiceImpl {
    fun GetPropertyIndex(`object`: ULong, propertyName: COpaquePointer?, pPropertyIndex: COpaquePointer?): Int
    fun GetProperty(`object`: ULong, propertyIndex: UInt, pValue: COpaquePointer?): Int
    fun ReplaceResource(resourceDictionary: ULong, key: ULong, newValue: ULong): Int
    fun RenderTargetBitmap(handle: ULong, options: Int, maxPixelWidth: UInt, maxPixelHeight: UInt, ppBitmapData: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x130f5136u, 0xec43u, 0x4f61u, 0x89c79801a36d2e95uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x130f5136u, 0xec43u, 0x4f61u, 0x89c79801a36d2e95uL), guidOf(0xa593b11au, 0xd17fu, 0x48bbu, 0x8f6683910731c8a5uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVisualTreeService2Impl).AdviseVisualTreeChange(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVisualTreeService2Impl).UnadviseVisualTreeChange(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IVisualTreeService2Impl).GetEnums(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IVisualTreeService2Impl).CreateInstance(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IVisualTreeService2Impl).GetPropertyValuesChain(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: UInt -> implemented(self) { (it as IVisualTreeService2Impl).SetProperty(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt -> implemented(self) { (it as IVisualTreeService2Impl).ClearProperty(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as IVisualTreeService2Impl).GetCollectionCount(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IVisualTreeService2Impl).GetCollectionElements(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: UInt -> implemented(self) { (it as IVisualTreeService2Impl).AddChild(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt -> implemented(self) { (it as IVisualTreeService2Impl).RemoveChild(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as IVisualTreeService2Impl).ClearChildren(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IVisualTreeService2Impl).GetPropertyIndex(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IVisualTreeService2Impl).GetProperty(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: ULong -> implemented(self) { (it as IVisualTreeService2Impl).ReplaceResource(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IVisualTreeService2Impl).RenderTargetBitmap(a0, a1, a2, a3, a4) } },
            ))
        }
    }
}

private fun abiIVisualTreeService3_19(self: COpaquePointer?, a0: ULong, a1: CPointer<*>?, a2: Int, a3: UInt): Int = method(self, 19).toCPointer<CFunction<(Long, Long, Long, Int, Int) -> Int>>()!!(address(self), a0.toLong(), address(a1), a2, a3.toInt())

private fun abiIVisualTreeService3_20(self: COpaquePointer?, a0: ULong, a1: CPointer<*>?, a2: Int, a3: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), a0.toLong(), address(a1), a2, address(a3))

private fun abiIVisualTreeService3_21(self: COpaquePointer?, a0: ULong, a1: ULong, a2: ULong): Int = method(self, 21).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), a0.toLong(), a1.toLong(), a2.toLong())

private fun abiIVisualTreeService3_22(self: COpaquePointer?, a0: ULong, a1: ULong): Int = method(self, 22).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0.toLong(), a1.toLong())

open class IVisualTreeService3(ptr: COpaquePointer) : IVisualTreeService2(ptr) {
    fun ResolveResource(resourceContext: ULong, resourceName: CPointer<*>?, resourceType: Int, propertyIndex: UInt): Int = checkHresult(abiIVisualTreeService3_19(ptr, resourceContext, resourceName, resourceType, propertyIndex))
    fun ResolveResource(resourceContext: ULong, resourceName: CValuesRef<*>?, resourceType: Int, propertyIndex: UInt): Int = memScoped { ResolveResource(resourceContext, resourceName?.getPointer(this), resourceType, propertyIndex) }
    fun GetDictionaryItem(dictionaryHandle: ULong, resourceName: CPointer<*>?, resourceIsImplicitStyle: Int, resourceHandle: CPointer<*>?): Int = checkHresult(abiIVisualTreeService3_20(ptr, dictionaryHandle, resourceName, resourceIsImplicitStyle, resourceHandle))
    fun GetDictionaryItem(dictionaryHandle: ULong, resourceName: CValuesRef<*>?, resourceIsImplicitStyle: Int, resourceHandle: CValuesRef<*>?): Int = memScoped { GetDictionaryItem(dictionaryHandle, resourceName?.getPointer(this), resourceIsImplicitStyle, resourceHandle?.getPointer(this)) }
    fun AddDictionaryItem(dictionaryHandle: ULong, resourceKey: ULong, resourceHandle: ULong): Int = checkHresult(abiIVisualTreeService3_21(ptr, dictionaryHandle, resourceKey, resourceHandle))
    fun RemoveDictionaryItem(dictionaryHandle: ULong, resourceKey: ULong): Int = checkHresult(abiIVisualTreeService3_22(ptr, dictionaryHandle, resourceKey))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe79c6e0u, 0x85a0u, 0x4be8u, 0xb41a655cf1fd19bduL)
    }
}

interface IVisualTreeService3Impl : IVisualTreeService2Impl {
    fun ResolveResource(resourceContext: ULong, resourceName: COpaquePointer?, resourceType: Int, propertyIndex: UInt): Int
    fun GetDictionaryItem(dictionaryHandle: ULong, resourceName: COpaquePointer?, resourceIsImplicitStyle: Int, resourceHandle: COpaquePointer?): Int
    fun AddDictionaryItem(dictionaryHandle: ULong, resourceKey: ULong, resourceHandle: ULong): Int
    fun RemoveDictionaryItem(dictionaryHandle: ULong, resourceKey: ULong): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe79c6e0u, 0x85a0u, 0x4be8u, 0xb41a655cf1fd19bduL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xe79c6e0u, 0x85a0u, 0x4be8u, 0xb41a655cf1fd19bduL), guidOf(0x130f5136u, 0xec43u, 0x4f61u, 0x89c79801a36d2e95uL), guidOf(0xa593b11au, 0xd17fu, 0x48bbu, 0x8f6683910731c8a5uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVisualTreeService3Impl).AdviseVisualTreeChange(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVisualTreeService3Impl).UnadviseVisualTreeChange(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IVisualTreeService3Impl).GetEnums(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IVisualTreeService3Impl).CreateInstance(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IVisualTreeService3Impl).GetPropertyValuesChain(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: UInt -> implemented(self) { (it as IVisualTreeService3Impl).SetProperty(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt -> implemented(self) { (it as IVisualTreeService3Impl).ClearProperty(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as IVisualTreeService3Impl).GetCollectionCount(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IVisualTreeService3Impl).GetCollectionElements(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: UInt -> implemented(self) { (it as IVisualTreeService3Impl).AddChild(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt -> implemented(self) { (it as IVisualTreeService3Impl).RemoveChild(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as IVisualTreeService3Impl).ClearChildren(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IVisualTreeService3Impl).GetPropertyIndex(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IVisualTreeService3Impl).GetProperty(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: ULong -> implemented(self) { (it as IVisualTreeService3Impl).ReplaceResource(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IVisualTreeService3Impl).RenderTargetBitmap(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: Int, a3: UInt -> implemented(self) { (it as IVisualTreeService3Impl).ResolveResource(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as IVisualTreeService3Impl).GetDictionaryItem(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: ULong -> implemented(self) { (it as IVisualTreeService3Impl).AddDictionaryItem(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong -> implemented(self) { (it as IVisualTreeService3Impl).RemoveDictionaryItem(a0, a1) } },
            ))
        }
    }
}

private fun abiIVisualTreeServiceCallback_3(self: COpaquePointer?, a0: CValue<ParentChildRelation>, a1: CValue<VisualElement>, a2: Int): Int = memScoped { method(self, 3).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<ParentChildRelation>()), byValue(a1.getPointer(this), sizeOf<VisualElement>()), a2) }

open class IVisualTreeServiceCallback(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnVisualTreeChange(relation: CValue<ParentChildRelation>, element: CValue<VisualElement>, mutationType: Int): Int = checkHresult(abiIVisualTreeServiceCallback_3(ptr, relation, element, mutationType))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xaa7a8931u, 0x80e4u, 0x4fecu, 0x8f3b553f87b4966euL)
    }
}

interface IVisualTreeServiceCallbackImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xaa7a8931u, 0x80e4u, 0x4fecu, 0x8f3b553f87b4966euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xaa7a8931u, 0x80e4u, 0x4fecu, 0x8f3b553f87b4966euL)), listOf(
                null,
            ))
        }
    }
}

private fun abiIVisualTreeServiceCallback2_4(self: COpaquePointer?, a0: ULong, a1: Int, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), a0.toLong(), a1, address(a2))

open class IVisualTreeServiceCallback2(ptr: COpaquePointer) : IVisualTreeServiceCallback(ptr) {
    fun OnElementStateChanged(element: ULong, elementState: Int, context: CPointer<*>?): Int = checkHresult(abiIVisualTreeServiceCallback2_4(ptr, element, elementState, context))
    fun OnElementStateChanged(element: ULong, elementState: Int, context: CValuesRef<*>?): Int = memScoped { OnElementStateChanged(element, elementState, context?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbad9eb88u, 0xae77u, 0x4397u, 0xb9485fa2db0a19eauL)
    }
}

interface IVisualTreeServiceCallback2Impl : IVisualTreeServiceCallbackImpl {
    fun OnElementStateChanged(element: ULong, elementState: Int, context: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbad9eb88u, 0xae77u, 0x4397u, 0xb9485fa2db0a19eauL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xbad9eb88u, 0xae77u, 0x4397u, 0xb9485fa2db0a19eauL), guidOf(0xaa7a8931u, 0x80e4u, 0x4fecu, 0x8f3b553f87b4966euL)), listOf(
                null,
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IVisualTreeServiceCallback2Impl).OnElementStateChanged(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIXamlDiagnostics_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXamlDiagnostics_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXamlDiagnostics_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXamlDiagnostics_6(self: COpaquePointer?, a0: ULong, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0.toLong(), address(a1))

private fun abiIXamlDiagnostics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIXamlDiagnostics_8(self: COpaquePointer?, a0: CValue<platform.windows.RECT>, a1: CPointer<*>?, a2: CPointer<*>?): Int = memScoped { method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<platform.windows.RECT>()), address(a1), address(a2)) }

private fun abiIXamlDiagnostics_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIXamlDiagnostics_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IXamlDiagnostics(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetDispatcher(ppDispatcher: CPointer<*>?): Int = checkHresult(abiIXamlDiagnostics_3(ptr, ppDispatcher))
    fun GetDispatcher(ppDispatcher: CValuesRef<*>?): Int = memScoped { GetDispatcher(ppDispatcher?.getPointer(this)) }
    fun GetUiLayer(ppLayer: CPointer<*>?): Int = checkHresult(abiIXamlDiagnostics_4(ptr, ppLayer))
    fun GetUiLayer(ppLayer: CValuesRef<*>?): Int = memScoped { GetUiLayer(ppLayer?.getPointer(this)) }
    fun GetApplication(ppApplication: CPointer<*>?): Int = checkHresult(abiIXamlDiagnostics_5(ptr, ppApplication))
    fun GetApplication(ppApplication: CValuesRef<*>?): Int = memScoped { GetApplication(ppApplication?.getPointer(this)) }
    fun GetIInspectableFromHandle(instanceHandle: ULong, ppInstance: CPointer<*>?): Int = checkHresult(abiIXamlDiagnostics_6(ptr, instanceHandle, ppInstance))
    fun GetIInspectableFromHandle(instanceHandle: ULong, ppInstance: CValuesRef<*>?): Int = memScoped { GetIInspectableFromHandle(instanceHandle, ppInstance?.getPointer(this)) }
    fun GetHandleFromIInspectable(pInstance: CPointer<*>?, pHandle: CPointer<*>?): Int = checkHresult(abiIXamlDiagnostics_7(ptr, pInstance, pHandle))
    fun GetHandleFromIInspectable(pInstance: CValuesRef<*>?, pHandle: CValuesRef<*>?): Int = memScoped { GetHandleFromIInspectable(pInstance?.getPointer(this), pHandle?.getPointer(this)) }
    fun HitTest(rect: CValue<platform.windows.RECT>, pCount: CPointer<*>?, ppInstanceHandles: CPointer<*>?): Int = checkHresult(abiIXamlDiagnostics_8(ptr, rect, pCount, ppInstanceHandles))
    fun HitTest(rect: CValue<platform.windows.RECT>, pCount: CValuesRef<*>?, ppInstanceHandles: CValuesRef<*>?): Int = memScoped { HitTest(rect, pCount?.getPointer(this), ppInstanceHandles?.getPointer(this)) }
    fun RegisterInstance(pInstance: CPointer<*>?, pInstanceHandle: CPointer<*>?): Int = checkHresult(abiIXamlDiagnostics_9(ptr, pInstance, pInstanceHandle))
    fun RegisterInstance(pInstance: CValuesRef<*>?, pInstanceHandle: CValuesRef<*>?): Int = memScoped { RegisterInstance(pInstance?.getPointer(this), pInstanceHandle?.getPointer(this)) }
    fun GetInitializationData(pInitializationData: CPointer<*>?): Int = checkHresult(abiIXamlDiagnostics_10(ptr, pInitializationData))
    fun GetInitializationData(pInitializationData: CValuesRef<*>?): Int = memScoped { GetInitializationData(pInitializationData?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x18c9e2b6u, 0x3f43u, 0x4116u, 0x9f2bff935d7770d2uL)
    }
}

interface IXamlDiagnosticsImpl {
    fun GetDispatcher(ppDispatcher: COpaquePointer?): Int
    fun GetUiLayer(ppLayer: COpaquePointer?): Int
    fun GetApplication(ppApplication: COpaquePointer?): Int
    fun GetIInspectableFromHandle(instanceHandle: ULong, ppInstance: COpaquePointer?): Int
    fun GetHandleFromIInspectable(pInstance: COpaquePointer?, pHandle: COpaquePointer?): Int
    fun RegisterInstance(pInstance: COpaquePointer?, pInstanceHandle: COpaquePointer?): Int
    fun GetInitializationData(pInitializationData: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x18c9e2b6u, 0x3f43u, 0x4116u, 0x9f2bff935d7770d2uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x18c9e2b6u, 0x3f43u, 0x4116u, 0x9f2bff935d7770d2uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXamlDiagnosticsImpl).GetDispatcher(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXamlDiagnosticsImpl).GetUiLayer(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXamlDiagnosticsImpl).GetApplication(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as IXamlDiagnosticsImpl).GetIInspectableFromHandle(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXamlDiagnosticsImpl).GetHandleFromIInspectable(a0, a1) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXamlDiagnosticsImpl).RegisterInstance(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXamlDiagnosticsImpl).GetInitializationData(a0) } },
            ))
        }
    }
}

typealias MetadataBit = Int

const val None: Int = 0

const val IsValueHandle: Int = 1

const val IsPropertyReadOnly: Int = 2

const val IsValueCollection: Int = 4

const val IsValueCollectionReadOnly: Int = 8

const val IsValueBindingExpression: Int = 16

const val IsValueNull: Int = 32

const val IsValueHandleAndEvaluatedValue: Int = 64

class ParentChildRelation(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var Parent: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var Child: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var ChildIndex: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class PropertyChainSource(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    var Handle: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var TargetType: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var Name: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var Source: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    val SrcInfo: SourceInfo get() = memberAt(32L)
}

class PropertyChainValue(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(80, 8)

    var Index: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Type: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var DeclaringType: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var ValueType: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var ItemType: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var Value: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var Overridden: Int
        get() = memberAt<IntVar>(48L).value
        set(value) {
            memberAt<IntVar>(48L).value = value
        }
    var MetadataBits: Long
        get() = memberAt<LongVar>(56L).value
        set(value) {
            memberAt<LongVar>(56L).value = value
        }
    var PropertyName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var PropertyChainIndex: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
}

typealias RenderTargetBitmapOptions = Int

const val RenderTarget: Int = 0

const val RenderTargetAndChildren: Int = 1

typealias ResourceType = Int

const val ResourceTypeStatic: Int = 0

const val ResourceTypeTheme: Int = 1

class SourceInfo(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var FileName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var LineNumber: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var ColumnNumber: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var CharPosition: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var Hash: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

class VisualElement(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    var Handle: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    val SrcInfo: SourceInfo get() = memberAt(8L)
    var Type: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var Name: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var NumChildren: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
}

typealias VisualElementState = Int

const val ErrorResolved: Int = 0

const val ErrorResourceNotFound: Int = 1

const val ErrorInvalidResource: Int = 2

typealias VisualMutationType = Int

const val Add: Int = 0

const val Remove: Int = 1

