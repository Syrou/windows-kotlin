@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.ui.xaml.markup

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIComponentConnector_6(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

class IComponentConnector(ptr: COpaquePointer) : Inspectable(ptr) {
    fun connect(connectionId: Int, target: Inspectable?): Unit = memScoped {
        checkHresult(abiIComponentConnector_6(ptr, connectionId, target?.ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf6790987u, 0xe6e5u, 0x47f2u, 0x92c6eccce4ba159auL)
    }
}

private fun abiIComponentConnector2_6(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

class IComponentConnector2(ptr: COpaquePointer) : Inspectable(ptr) {
    fun getBindingConnector(connectionId: Int, target: Inspectable?): windows.ui.xaml.markup.IComponentConnector? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIComponentConnector2_6(ptr, connectionId, target?.ptr, out.ptr))
        out.value?.let { windows.ui.xaml.markup.IComponentConnector(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdc8f368bu, 0xecccu, 0x498eu, 0xb13991142254d7aeuL)
    }
}

private fun abiIDataTemplateComponent_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class IDataTemplateComponent(ptr: COpaquePointer) : Inspectable(ptr) {
    fun recycle(): Unit = memScoped {
        checkHresult(abiIDataTemplateComponent_6(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8429dc8u, 0x8ab0u, 0x4747u, 0xaa9afeadfc8da8e1uL)
    }
}

private fun abiIXamlBindScopeDiagnostics_6(self: COpaquePointer?, a0: Int, a1: Int): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1)

class IXamlBindScopeDiagnostics(ptr: COpaquePointer) : Inspectable(ptr) {
    fun disable(lineNumber: Int, columnNumber: Int): Unit = memScoped {
        checkHresult(abiIXamlBindScopeDiagnostics_6(ptr, lineNumber, columnNumber))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf264a29du, 0xbdedu, 0x43aau, 0xa5b026ac21a81eb8uL)
    }
}

private fun abiIXamlMember_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXamlMember_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXamlMember_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXamlMember_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXamlMember_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXamlMember_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXamlMember_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIXamlMember_13(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class IXamlMember(ptr: COpaquePointer) : Inspectable(ptr) {
    val isAttachable: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIXamlMember_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isDependencyProperty: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIXamlMember_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isReadOnly: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIXamlMember_8(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val name: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIXamlMember_9(ptr, out.ptr))
        takeHstring(out.value)
    }
    val targetType: windows.ui.xaml.markup.IXamlType? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIXamlMember_10(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.markup.IXamlType(it) }
    }
    val type: windows.ui.xaml.markup.IXamlType? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIXamlMember_11(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.markup.IXamlType(it) }
    }
    fun getValue(instance: Inspectable?): Inspectable? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIXamlMember_12(ptr, instance?.ptr, out.ptr))
        out.value?.let { Inspectable(it) }
    }
    fun setValue(instance: Inspectable?, value0: Inspectable?): Unit = memScoped {
        checkHresult(abiIXamlMember_13(ptr, instance?.ptr, value0?.ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc541f58cu, 0x43a9u, 0x4216u, 0xb718e0b11b14e93euL)
    }
}

private fun abiIXamlMetadataProvider_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class IXamlMetadataProvider(ptr: COpaquePointer) : Inspectable(ptr) {
    fun getXamlType(fullName: String): windows.ui.xaml.markup.IXamlType? = memScoped {
        val h0 = hstringOf(fullName)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIXamlMetadataProvider_7(ptr, h0, out.ptr))
        out.value?.let { windows.ui.xaml.markup.IXamlType(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb3765d69u, 0x68a5u, 0x4b32u, 0x8861fdb90c1f5836uL)
    }
}

private fun abiIXamlType_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXamlType_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXamlType_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXamlType_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXamlType_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXamlType_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXamlType_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXamlType_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXamlType_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXamlType_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXamlType_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXamlType_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXamlType_19(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIXamlType_20(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIXamlType_21(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIXamlType_22(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIXamlType_23(self: COpaquePointer?): Int = method(self, 23).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class IXamlType(ptr: COpaquePointer) : Inspectable(ptr) {
    val baseType: windows.ui.xaml.markup.IXamlType? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIXamlType_6(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.markup.IXamlType(it) }
    }
    val contentProperty: windows.ui.xaml.markup.IXamlMember? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIXamlType_7(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.markup.IXamlMember(it) }
    }
    val fullName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIXamlType_8(ptr, out.ptr))
        takeHstring(out.value)
    }
    val isArray: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIXamlType_9(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isCollection: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIXamlType_10(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isConstructible: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIXamlType_11(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isDictionary: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIXamlType_12(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isMarkupExtension: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIXamlType_13(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isBindable: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIXamlType_14(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val itemType: windows.ui.xaml.markup.IXamlType? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIXamlType_15(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.markup.IXamlType(it) }
    }
    val keyType: windows.ui.xaml.markup.IXamlType? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIXamlType_16(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.markup.IXamlType(it) }
    }
    fun activateInstance(): Inspectable? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIXamlType_18(ptr, out.ptr))
        out.value?.let { Inspectable(it) }
    }
    fun createFromString(value0: String): Inspectable? = memScoped {
        val h0 = hstringOf(value0)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIXamlType_19(ptr, h0, out.ptr))
        out.value?.let { Inspectable(it) }
    }
    fun getMember(name: String): windows.ui.xaml.markup.IXamlMember? = memScoped {
        val h0 = hstringOf(name)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIXamlType_20(ptr, h0, out.ptr))
        out.value?.let { windows.ui.xaml.markup.IXamlMember(it) }
    }
    fun addToVector(instance: Inspectable?, value0: Inspectable?): Unit = memScoped {
        checkHresult(abiIXamlType_21(ptr, instance?.ptr, value0?.ptr))
        Unit
    }
    fun addToMap(instance: Inspectable?, key: Inspectable?, value0: Inspectable?): Unit = memScoped {
        checkHresult(abiIXamlType_22(ptr, instance?.ptr, key?.ptr, value0?.ptr))
        Unit
    }
    fun runInitializer(): Unit = memScoped {
        checkHresult(abiIXamlType_23(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7920eab1u, 0xa2e5u, 0x479au, 0xbd506cef3c0b4970uL)
    }
}

private fun abiIXamlType2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IXamlType2(ptr: COpaquePointer) : Inspectable(ptr) {
    val boxedType: windows.ui.xaml.markup.IXamlType? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIXamlType2_6(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.markup.IXamlType(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9f0c6e3bu, 0x433bu, 0x56adu, 0x8f6978a4dd3e64f9uL)
    }
}

private fun abiIMarkupExtensionOverrides_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MarkupExtension(ptr: COpaquePointer) : Inspectable(ptr) {
    fun provideValue(): Inspectable? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMarkupExtensionOverrides_6(query(this@MarkupExtension.ptr, guidOf(0x393779bfu, 0xb9c0u, 0x4ffbu, 0xa57f58e7356e425fuL)), out.ptr))
        out.value?.let { Inspectable(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1ee3416du, 0x562bu, 0x486eu, 0x9ee50f0cbcc8048cuL)
    }
}

val IID_IVector_IRandomAccessStream: CValue<GUID> get() = guidOf(0x2736b66bu, 0xdaa3u, 0x5e0cu, 0x98426a0f44b5440buL)

private fun abiIVector_1_6_30777(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_7_30778(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_IRandomAccessStream: CValue<GUID> get() = guidOf(0x92cd0a46u, 0x2266u, 0x5cd6u, 0x9293e111299f2793uL)

private fun abiIVectorView_1_6_30779(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_30780(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_IRandomAccessStream(ptr: COpaquePointer) : ComVector<windows.storage.streams.IRandomAccessStream?>(ptr) {
    override operator fun get(index: UInt): windows.storage.streams.IRandomAccessStream? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_30779(ptr, index, out.ptr))
        out.value?.let { windows.storage.streams.IRandomAccessStream(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_30780(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x92cd0a46u, 0x2266u, 0x5cd6u, 0x9293e111299f2793uL)
    }
}

private fun abiIVector_1_8_30781(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_10_30782(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_11_30783(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_12_30784(self: COpaquePointer?, a0: UInt): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIVector_1_13_30785(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_14_30786(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIVector_1_15_30787(self: COpaquePointer?): Int = method(self, 15).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class IVector_IRandomAccessStream(ptr: COpaquePointer) : ComVector<windows.storage.streams.IRandomAccessStream?>(ptr) {
    override operator fun get(index: UInt): windows.storage.streams.IRandomAccessStream? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_30777(ptr, index, out.ptr))
        out.value?.let { windows.storage.streams.IRandomAccessStream(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_30778(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.ui.xaml.markup.IVectorView_IRandomAccessStream? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_30781(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.markup.IVectorView_IRandomAccessStream(it) }
    }
    operator fun set(index: UInt, value0: Inspectable?): Unit = memScoped {
        val q1 = value0?.let { query(it.ptr, guidOf(0x905a0fe1u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
        checkHresult(abiIVector_1_10_30782(ptr, index, q1))
        Unit
    }
    fun insertAt(index: UInt, value0: Inspectable?): Unit = memScoped {
        val q1 = value0?.let { query(it.ptr, guidOf(0x905a0fe1u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
        checkHresult(abiIVector_1_11_30783(ptr, index, q1))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_30784(ptr, index))
        Unit
    }
    fun append(value0: Inspectable?): Unit = memScoped {
        val q0 = value0?.let { query(it.ptr, guidOf(0x905a0fe1u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
        checkHresult(abiIVector_1_13_30785(ptr, q0))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_30786(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_30787(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2736b66bu, 0xdaa3u, 0x5e0cu, 0x98426a0f44b5440buL)
    }
}

private fun abiIXamlBinaryWriterStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

data class XamlBinaryWriterErrorInformation(val inputStreamIndex: UInt, val lineNumber: UInt, val linePosition: UInt) {
    fun write(memory: COpaquePointer) {
        fieldAt<UIntVar>(memory, 0L).value = inputStreamIndex
        fieldAt<UIntVar>(memory, 4L).value = lineNumber
        fieldAt<UIntVar>(memory, 8L).value = linePosition
    }

    companion object {
        fun read(memory: COpaquePointer): XamlBinaryWriterErrorInformation = XamlBinaryWriterErrorInformation(fieldAt<UIntVar>(memory, 0L).value, fieldAt<UIntVar>(memory, 4L).value, fieldAt<UIntVar>(memory, 8L).value)
    }
}

class XamlBinaryWriter(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x829d2ad3u, 0x620au, 0x46f6u, 0x845d436a05927100uL)
        fun write(inputStreams: Inspectable?, outputStreams: Inspectable?, xamlMetadataProvider: Inspectable?): windows.ui.xaml.markup.XamlBinaryWriterErrorInformation = memScoped {
            val q0 = inputStreams?.let { query(it.ptr, guidOf(0x2736b66bu, 0xdaa3u, 0x5e0cu, 0x98426a0f44b5440buL)) }
            val q1 = outputStreams?.let { query(it.ptr, guidOf(0x2736b66bu, 0xdaa3u, 0x5e0cu, 0x98426a0f44b5440buL)) }
            val q2 = xamlMetadataProvider?.let { query(it.ptr, guidOf(0xb3765d69u, 0x68a5u, 0x4b32u, 0x8861fdb90c1f5836uL)) }
            val out = allocArray<LongVar>(2)
            checkHresult(abiIXamlBinaryWriterStatics_6(factory("Windows.UI.Xaml.Markup.XamlBinaryWriter", guidOf(0xd8ed07au, 0x9b82u, 0x4aa8u, 0xb68b026f2de1cc86uL)), q0, q1, q2, out))
            windows.ui.xaml.markup.XamlBinaryWriterErrorInformation.read(out)
        }
    
    }
}

private fun abiIXamlBindingHelperStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXamlBindingHelperStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIXamlBindingHelperStatics_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIXamlBindingHelperStatics_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXamlBindingHelperStatics_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXamlBindingHelperStatics_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIXamlBindingHelperStatics_13(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UByte): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt())

private fun abiIXamlBindingHelperStatics_14(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UShort): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt())

private fun abiIXamlBindingHelperStatics_15(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Long): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2)

private fun abiIXamlBindingHelperStatics_16(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Double): Int = method(self, 16).toCPointer<CFunction<(Long, Long, Long, Double) -> Int>>()!!(address(self), address(a0), address(a1), a2)

private fun abiIXamlBindingHelperStatics_17(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int): Int = method(self, 17).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2)

private fun abiIXamlBindingHelperStatics_18(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt): Int = method(self, 18).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt())

private fun abiIXamlBindingHelperStatics_19(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Long): Int = method(self, 19).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2)

private fun abiIXamlBindingHelperStatics_20(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: ULong): Int = method(self, 20).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toLong())

private fun abiIXamlBindingHelperStatics_21(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Float): Int = method(self, 21).toCPointer<CFunction<(Long, Long, Long, Float) -> Int>>()!!(address(self), address(a0), address(a1), a2)

private fun abiIXamlBindingHelperStatics_22(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Long): Int = method(self, 22).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2)

private fun abiIXamlBindingHelperStatics_23(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Long): Int = method(self, 23).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2)

private fun abiIXamlBindingHelperStatics_24(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Long): Int = method(self, 24).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2)

private fun abiIXamlBindingHelperStatics_25(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Long): Int = method(self, 25).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2)

private fun abiIXamlBindingHelperStatics_26(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UByte): Int = method(self, 26).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt())

private fun abiIXamlBindingHelperStatics_27(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIXamlBindingHelperStatics_28(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

class XamlBindingHelper(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfaa6fb06u, 0x8ab9u, 0x4ef7u, 0x8ae7fbd30bbfd06duL)
        val dataTemplateComponentProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIXamlBindingHelperStatics_6(factory("Windows.UI.Xaml.Markup.XamlBindingHelper", guidOf(0xf65cfb71u, 0xc80cu, 0x4ffau, 0x86ee558754ee336duL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        fun getDataTemplateComponent(element: windows.ui.xaml.DependencyObject?): windows.ui.xaml.markup.IDataTemplateComponent? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIXamlBindingHelperStatics_7(factory("Windows.UI.Xaml.Markup.XamlBindingHelper", guidOf(0xf65cfb71u, 0xc80cu, 0x4ffau, 0x86ee558754ee336duL)), element?.ptr, out.ptr))
            out.value?.let { windows.ui.xaml.markup.IDataTemplateComponent(it) }
        }
    
        fun setDataTemplateComponent(element: windows.ui.xaml.DependencyObject?, value0: Inspectable?): Unit = memScoped {
            val q1 = value0?.let { query(it.ptr, guidOf(0x8429dc8u, 0x8ab0u, 0x4747u, 0xaa9afeadfc8da8e1uL)) }
            checkHresult(abiIXamlBindingHelperStatics_8(factory("Windows.UI.Xaml.Markup.XamlBindingHelper", guidOf(0xf65cfb71u, 0xc80cu, 0x4ffau, 0x86ee558754ee336duL)), element?.ptr, q1))
            Unit
        }
    
        fun suspendRendering(target: windows.ui.xaml.UIElement?): Unit = memScoped {
            checkHresult(abiIXamlBindingHelperStatics_9(factory("Windows.UI.Xaml.Markup.XamlBindingHelper", guidOf(0xf65cfb71u, 0xc80cu, 0x4ffau, 0x86ee558754ee336duL)), target?.ptr))
            Unit
        }
    
        fun resumeRendering(target: windows.ui.xaml.UIElement?): Unit = memScoped {
            checkHresult(abiIXamlBindingHelperStatics_10(factory("Windows.UI.Xaml.Markup.XamlBindingHelper", guidOf(0xf65cfb71u, 0xc80cu, 0x4ffau, 0x86ee558754ee336duL)), target?.ptr))
            Unit
        }
    
        fun setPropertyFromString(dependencyObject: Inspectable?, propertyToSet: windows.ui.xaml.DependencyProperty?, value0: String): Unit = memScoped {
            val h2 = hstringOf(value0)
            checkHresult(abiIXamlBindingHelperStatics_12(factory("Windows.UI.Xaml.Markup.XamlBindingHelper", guidOf(0xf65cfb71u, 0xc80cu, 0x4ffau, 0x86ee558754ee336duL)), dependencyObject?.ptr, propertyToSet?.ptr, h2))
            Unit
        }
    
        fun setPropertyFromBoolean(dependencyObject: Inspectable?, propertyToSet: windows.ui.xaml.DependencyProperty?, value0: Boolean): Unit = memScoped {
            checkHresult(abiIXamlBindingHelperStatics_13(factory("Windows.UI.Xaml.Markup.XamlBindingHelper", guidOf(0xf65cfb71u, 0xc80cu, 0x4ffau, 0x86ee558754ee336duL)), dependencyObject?.ptr, propertyToSet?.ptr, (if (value0) 1 else 0).toUByte()))
            Unit
        }
    
        fun setPropertyFromChar16(dependencyObject: Inspectable?, propertyToSet: windows.ui.xaml.DependencyProperty?, value0: Char): Unit = memScoped {
            checkHresult(abiIXamlBindingHelperStatics_14(factory("Windows.UI.Xaml.Markup.XamlBindingHelper", guidOf(0xf65cfb71u, 0xc80cu, 0x4ffau, 0x86ee558754ee336duL)), dependencyObject?.ptr, propertyToSet?.ptr, value0.code.toUShort()))
            Unit
        }
    
        fun setPropertyFromDateTime(dependencyObject: Inspectable?, propertyToSet: windows.ui.xaml.DependencyProperty?, value0: windows.foundation.DateTime): Unit = memScoped {
            val s2 = allocArray<LongVar>(1)
            value0.write(s2)
            checkHresult(abiIXamlBindingHelperStatics_15(factory("Windows.UI.Xaml.Markup.XamlBindingHelper", guidOf(0xf65cfb71u, 0xc80cu, 0x4ffau, 0x86ee558754ee336duL)), dependencyObject?.ptr, propertyToSet?.ptr, byValue(s2, 8L)))
            Unit
        }
    
        fun setPropertyFromDouble(dependencyObject: Inspectable?, propertyToSet: windows.ui.xaml.DependencyProperty?, value0: Double): Unit = memScoped {
            checkHresult(abiIXamlBindingHelperStatics_16(factory("Windows.UI.Xaml.Markup.XamlBindingHelper", guidOf(0xf65cfb71u, 0xc80cu, 0x4ffau, 0x86ee558754ee336duL)), dependencyObject?.ptr, propertyToSet?.ptr, value0))
            Unit
        }
    
        fun setPropertyFromInt32(dependencyObject: Inspectable?, propertyToSet: windows.ui.xaml.DependencyProperty?, value0: Int): Unit = memScoped {
            checkHresult(abiIXamlBindingHelperStatics_17(factory("Windows.UI.Xaml.Markup.XamlBindingHelper", guidOf(0xf65cfb71u, 0xc80cu, 0x4ffau, 0x86ee558754ee336duL)), dependencyObject?.ptr, propertyToSet?.ptr, value0))
            Unit
        }
    
        fun setPropertyFromUInt32(dependencyObject: Inspectable?, propertyToSet: windows.ui.xaml.DependencyProperty?, value0: UInt): Unit = memScoped {
            checkHresult(abiIXamlBindingHelperStatics_18(factory("Windows.UI.Xaml.Markup.XamlBindingHelper", guidOf(0xf65cfb71u, 0xc80cu, 0x4ffau, 0x86ee558754ee336duL)), dependencyObject?.ptr, propertyToSet?.ptr, value0))
            Unit
        }
    
        fun setPropertyFromInt64(dependencyObject: Inspectable?, propertyToSet: windows.ui.xaml.DependencyProperty?, value0: Long): Unit = memScoped {
            checkHresult(abiIXamlBindingHelperStatics_19(factory("Windows.UI.Xaml.Markup.XamlBindingHelper", guidOf(0xf65cfb71u, 0xc80cu, 0x4ffau, 0x86ee558754ee336duL)), dependencyObject?.ptr, propertyToSet?.ptr, value0))
            Unit
        }
    
        fun setPropertyFromUInt64(dependencyObject: Inspectable?, propertyToSet: windows.ui.xaml.DependencyProperty?, value0: ULong): Unit = memScoped {
            checkHresult(abiIXamlBindingHelperStatics_20(factory("Windows.UI.Xaml.Markup.XamlBindingHelper", guidOf(0xf65cfb71u, 0xc80cu, 0x4ffau, 0x86ee558754ee336duL)), dependencyObject?.ptr, propertyToSet?.ptr, value0))
            Unit
        }
    
        fun setPropertyFromSingle(dependencyObject: Inspectable?, propertyToSet: windows.ui.xaml.DependencyProperty?, value0: Float): Unit = memScoped {
            checkHresult(abiIXamlBindingHelperStatics_21(factory("Windows.UI.Xaml.Markup.XamlBindingHelper", guidOf(0xf65cfb71u, 0xc80cu, 0x4ffau, 0x86ee558754ee336duL)), dependencyObject?.ptr, propertyToSet?.ptr, value0))
            Unit
        }
    
        fun setPropertyFromPoint(dependencyObject: Inspectable?, propertyToSet: windows.ui.xaml.DependencyProperty?, value0: windows.foundation.Point): Unit = memScoped {
            val s2 = allocArray<LongVar>(1)
            value0.write(s2)
            checkHresult(abiIXamlBindingHelperStatics_22(factory("Windows.UI.Xaml.Markup.XamlBindingHelper", guidOf(0xf65cfb71u, 0xc80cu, 0x4ffau, 0x86ee558754ee336duL)), dependencyObject?.ptr, propertyToSet?.ptr, byValue(s2, 8L)))
            Unit
        }
    
        fun setPropertyFromRect(dependencyObject: Inspectable?, propertyToSet: windows.ui.xaml.DependencyProperty?, value0: windows.foundation.Rect): Unit = memScoped {
            val s2 = allocArray<LongVar>(2)
            value0.write(s2)
            checkHresult(abiIXamlBindingHelperStatics_23(factory("Windows.UI.Xaml.Markup.XamlBindingHelper", guidOf(0xf65cfb71u, 0xc80cu, 0x4ffau, 0x86ee558754ee336duL)), dependencyObject?.ptr, propertyToSet?.ptr, byValue(s2, 16L)))
            Unit
        }
    
        fun setPropertyFromSize(dependencyObject: Inspectable?, propertyToSet: windows.ui.xaml.DependencyProperty?, value0: windows.foundation.Size): Unit = memScoped {
            val s2 = allocArray<LongVar>(1)
            value0.write(s2)
            checkHresult(abiIXamlBindingHelperStatics_24(factory("Windows.UI.Xaml.Markup.XamlBindingHelper", guidOf(0xf65cfb71u, 0xc80cu, 0x4ffau, 0x86ee558754ee336duL)), dependencyObject?.ptr, propertyToSet?.ptr, byValue(s2, 8L)))
            Unit
        }
    
        fun setPropertyFromTimeSpan(dependencyObject: Inspectable?, propertyToSet: windows.ui.xaml.DependencyProperty?, value0: windows.foundation.TimeSpan): Unit = memScoped {
            val s2 = allocArray<LongVar>(1)
            value0.write(s2)
            checkHresult(abiIXamlBindingHelperStatics_25(factory("Windows.UI.Xaml.Markup.XamlBindingHelper", guidOf(0xf65cfb71u, 0xc80cu, 0x4ffau, 0x86ee558754ee336duL)), dependencyObject?.ptr, propertyToSet?.ptr, byValue(s2, 8L)))
            Unit
        }
    
        fun setPropertyFromByte(dependencyObject: Inspectable?, propertyToSet: windows.ui.xaml.DependencyProperty?, value0: UByte): Unit = memScoped {
            checkHresult(abiIXamlBindingHelperStatics_26(factory("Windows.UI.Xaml.Markup.XamlBindingHelper", guidOf(0xf65cfb71u, 0xc80cu, 0x4ffau, 0x86ee558754ee336duL)), dependencyObject?.ptr, propertyToSet?.ptr, value0))
            Unit
        }
    
        fun setPropertyFromUri(dependencyObject: Inspectable?, propertyToSet: windows.ui.xaml.DependencyProperty?, value0: windows.foundation.Uri?): Unit = memScoped {
            checkHresult(abiIXamlBindingHelperStatics_27(factory("Windows.UI.Xaml.Markup.XamlBindingHelper", guidOf(0xf65cfb71u, 0xc80cu, 0x4ffau, 0x86ee558754ee336duL)), dependencyObject?.ptr, propertyToSet?.ptr, value0?.ptr))
            Unit
        }
    
        fun setPropertyFromObject(dependencyObject: Inspectable?, propertyToSet: windows.ui.xaml.DependencyProperty?, value0: Inspectable?): Unit = memScoped {
            checkHresult(abiIXamlBindingHelperStatics_28(factory("Windows.UI.Xaml.Markup.XamlBindingHelper", guidOf(0xf65cfb71u, 0xc80cu, 0x4ffau, 0x86ee558754ee336duL)), dependencyObject?.ptr, propertyToSet?.ptr, value0?.ptr))
            Unit
        }
    
    }
}

private fun abiIXamlMarkupHelperStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class XamlMarkupHelper(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd0e6673cu, 0x5342u, 0x44efu, 0x85a7ed327a739d9auL)
        fun unloadObject(element: windows.ui.xaml.DependencyObject?): Unit = memScoped {
            checkHresult(abiIXamlMarkupHelperStatics_6(factory("Windows.UI.Xaml.Markup.XamlMarkupHelper", guidOf(0xc9bc3725u, 0xf34fu, 0x445cu, 0x81a26b72a5e8f072uL)), element?.ptr))
            Unit
        }
    
    }
}

private fun abiIXamlReaderStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIXamlReaderStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class XamlReader(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x24374cf1u, 0xccebu, 0x48bfu, 0xa51441b0186f84c2uL)
        fun load(xaml: String): Inspectable? = memScoped {
            val h0 = hstringOf(xaml)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIXamlReaderStatics_6(factory("Windows.UI.Xaml.Markup.XamlReader", guidOf(0x9891c6bdu, 0x534fu, 0x4955u, 0xb85a8a8dc0dca602uL)), h0, out.ptr))
            out.value?.let { Inspectable(it) }
        }
    
        fun loadWithInitialTemplateValidation(xaml: String): Inspectable? = memScoped {
            val h0 = hstringOf(xaml)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIXamlReaderStatics_7(factory("Windows.UI.Xaml.Markup.XamlReader", guidOf(0x9891c6bdu, 0x534fu, 0x4955u, 0xb85a8a8dc0dca602uL)), h0, out.ptr))
            out.value?.let { Inspectable(it) }
        }
    
    }
}

