@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.globalization.fonts

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiILanguageFont_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILanguageFont_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILanguageFont_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILanguageFont_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILanguageFont_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class LanguageFont(ptr: COpaquePointer) : Inspectable(ptr) {
    val fontFamily: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILanguageFont_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val fontWeight: windows.ui.text.FontWeight get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiILanguageFont_7(ptr, out))
        windows.ui.text.FontWeight.read(out)
    }
    val fontStretch: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiILanguageFont_8(ptr, out.ptr))
        out.value
    }
    val fontStyle: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiILanguageFont_9(ptr, out.ptr))
        out.value
    }
    val scaleFactor: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiILanguageFont_10(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb12e5c3au, 0xb76du, 0x459bu, 0xbeeb901151cd77d1uL)
    }
}

private fun abiILanguageFontGroup_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILanguageFontGroup_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILanguageFontGroup_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILanguageFontGroup_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILanguageFontGroup_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILanguageFontGroup_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILanguageFontGroup_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILanguageFontGroup_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILanguageFontGroup_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILanguageFontGroup_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILanguageFontGroup_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILanguageFontGroupFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class LanguageFontGroup(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(languageTag: String) : this(newLanguageFontGroup0(languageTag))
    val uITextFont: windows.globalization.fonts.LanguageFont? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILanguageFontGroup_6(ptr, out.ptr))
        out.value?.let { windows.globalization.fonts.LanguageFont(it) }
    }
    val uIHeadingFont: windows.globalization.fonts.LanguageFont? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILanguageFontGroup_7(ptr, out.ptr))
        out.value?.let { windows.globalization.fonts.LanguageFont(it) }
    }
    val uITitleFont: windows.globalization.fonts.LanguageFont? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILanguageFontGroup_8(ptr, out.ptr))
        out.value?.let { windows.globalization.fonts.LanguageFont(it) }
    }
    val uICaptionFont: windows.globalization.fonts.LanguageFont? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILanguageFontGroup_9(ptr, out.ptr))
        out.value?.let { windows.globalization.fonts.LanguageFont(it) }
    }
    val uINotificationHeadingFont: windows.globalization.fonts.LanguageFont? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILanguageFontGroup_10(ptr, out.ptr))
        out.value?.let { windows.globalization.fonts.LanguageFont(it) }
    }
    val traditionalDocumentFont: windows.globalization.fonts.LanguageFont? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILanguageFontGroup_11(ptr, out.ptr))
        out.value?.let { windows.globalization.fonts.LanguageFont(it) }
    }
    val modernDocumentFont: windows.globalization.fonts.LanguageFont? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILanguageFontGroup_12(ptr, out.ptr))
        out.value?.let { windows.globalization.fonts.LanguageFont(it) }
    }
    val documentHeadingFont: windows.globalization.fonts.LanguageFont? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILanguageFontGroup_13(ptr, out.ptr))
        out.value?.let { windows.globalization.fonts.LanguageFont(it) }
    }
    val fixedWidthTextFont: windows.globalization.fonts.LanguageFont? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILanguageFontGroup_14(ptr, out.ptr))
        out.value?.let { windows.globalization.fonts.LanguageFont(it) }
    }
    val documentAlternate1Font: windows.globalization.fonts.LanguageFont? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILanguageFontGroup_15(ptr, out.ptr))
        out.value?.let { windows.globalization.fonts.LanguageFont(it) }
    }
    val documentAlternate2Font: windows.globalization.fonts.LanguageFont? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILanguageFontGroup_16(ptr, out.ptr))
        out.value?.let { windows.globalization.fonts.LanguageFont(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf33a7fc3u, 0x3a5cu, 0x4aeau, 0xb9ffb39fb242f7f6uL)
    }
}

private fun newLanguageFontGroup0(languageTag: String): COpaquePointer = memScoped {
    val h0 = hstringOf(languageTag)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiILanguageFontGroupFactory_6(factory("Windows.Globalization.Fonts.LanguageFontGroup", guidOf(0xfcaeac67u, 0x4e77u, 0x49c7u, 0xb856dde934fc735buL)), h0, out.ptr))
    out.value!!
}

