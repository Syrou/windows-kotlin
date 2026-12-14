@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.ui.text

import kotlinx.cinterop.*
import windows.runtime.*

object CaretType {
    const val Normal: Int = 0
    const val Null: Int = 1
}

private fun abiIContentLinkInfo_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContentLinkInfo_7(self: COpaquePointer?, a0: UInt): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIContentLinkInfo_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContentLinkInfo_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContentLinkInfo_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContentLinkInfo_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContentLinkInfo_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContentLinkInfo_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContentLinkInfo_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContentLinkInfo_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ContentLinkInfo(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Text.ContentLinkInfo"))
    var id: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIContentLinkInfo_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIContentLinkInfo_7(ptr, value))
        }
    var displayText: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContentLinkInfo_8(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIContentLinkInfo_9(ptr, h0))
        }
    var secondaryText: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContentLinkInfo_10(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIContentLinkInfo_11(ptr, h0))
        }
    var uri: windows.foundation.Uri?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContentLinkInfo_12(ptr, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIContentLinkInfo_13(ptr, value?.ptr))
        }
    var linkContentKind: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContentLinkInfo_14(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIContentLinkInfo_15(ptr, h0))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1ed52525u, 0x1c5fu, 0x48cbu, 0xb33578b50a2ee642uL)
    }
}

object FindOptions {
    const val None: Int = 0
    const val Word: Int = 2
    const val Case: Int = 4
}

object FontStretch {
    const val Undefined: Int = 0
    const val UltraCondensed: Int = 1
    const val ExtraCondensed: Int = 2
    const val Condensed: Int = 3
    const val SemiCondensed: Int = 4
    const val Normal: Int = 5
    const val SemiExpanded: Int = 6
    const val Expanded: Int = 7
    const val ExtraExpanded: Int = 8
    const val UltraExpanded: Int = 9
}

object FontStyle {
    const val Normal: Int = 0
    const val Oblique: Int = 1
    const val Italic: Int = 2
}

data class FontWeight(val weight: UShort) {
    fun write(memory: COpaquePointer) {
        fieldAt<UShortVar>(memory, 0L).value = weight
    }

    companion object {
        fun read(memory: COpaquePointer): FontWeight = FontWeight(fieldAt<UShortVar>(memory, 0L).value)
    }
}

private fun abiIFontWeightsStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFontWeightsStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFontWeightsStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFontWeightsStatics_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFontWeightsStatics_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFontWeightsStatics_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFontWeightsStatics_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFontWeightsStatics_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFontWeightsStatics_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFontWeightsStatics_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFontWeightsStatics_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class FontWeights(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7880a444u, 0x1abu, 0x4997u, 0x8517df822a0c45f1uL)
        val black: windows.ui.text.FontWeight get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIFontWeightsStatics_6(factory("Windows.UI.Text.FontWeights", guidOf(0xb3b579d5u, 0x1ba9u, 0x48ebu, 0x9dadc095e8c23ba3uL)), out))
            windows.ui.text.FontWeight.read(out)
        }
    
        val bold: windows.ui.text.FontWeight get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIFontWeightsStatics_7(factory("Windows.UI.Text.FontWeights", guidOf(0xb3b579d5u, 0x1ba9u, 0x48ebu, 0x9dadc095e8c23ba3uL)), out))
            windows.ui.text.FontWeight.read(out)
        }
    
        val extraBlack: windows.ui.text.FontWeight get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIFontWeightsStatics_8(factory("Windows.UI.Text.FontWeights", guidOf(0xb3b579d5u, 0x1ba9u, 0x48ebu, 0x9dadc095e8c23ba3uL)), out))
            windows.ui.text.FontWeight.read(out)
        }
    
        val extraBold: windows.ui.text.FontWeight get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIFontWeightsStatics_9(factory("Windows.UI.Text.FontWeights", guidOf(0xb3b579d5u, 0x1ba9u, 0x48ebu, 0x9dadc095e8c23ba3uL)), out))
            windows.ui.text.FontWeight.read(out)
        }
    
        val extraLight: windows.ui.text.FontWeight get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIFontWeightsStatics_10(factory("Windows.UI.Text.FontWeights", guidOf(0xb3b579d5u, 0x1ba9u, 0x48ebu, 0x9dadc095e8c23ba3uL)), out))
            windows.ui.text.FontWeight.read(out)
        }
    
        val light: windows.ui.text.FontWeight get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIFontWeightsStatics_11(factory("Windows.UI.Text.FontWeights", guidOf(0xb3b579d5u, 0x1ba9u, 0x48ebu, 0x9dadc095e8c23ba3uL)), out))
            windows.ui.text.FontWeight.read(out)
        }
    
        val medium: windows.ui.text.FontWeight get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIFontWeightsStatics_12(factory("Windows.UI.Text.FontWeights", guidOf(0xb3b579d5u, 0x1ba9u, 0x48ebu, 0x9dadc095e8c23ba3uL)), out))
            windows.ui.text.FontWeight.read(out)
        }
    
        val normal: windows.ui.text.FontWeight get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIFontWeightsStatics_13(factory("Windows.UI.Text.FontWeights", guidOf(0xb3b579d5u, 0x1ba9u, 0x48ebu, 0x9dadc095e8c23ba3uL)), out))
            windows.ui.text.FontWeight.read(out)
        }
    
        val semiBold: windows.ui.text.FontWeight get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIFontWeightsStatics_14(factory("Windows.UI.Text.FontWeights", guidOf(0xb3b579d5u, 0x1ba9u, 0x48ebu, 0x9dadc095e8c23ba3uL)), out))
            windows.ui.text.FontWeight.read(out)
        }
    
        val semiLight: windows.ui.text.FontWeight get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIFontWeightsStatics_15(factory("Windows.UI.Text.FontWeights", guidOf(0xb3b579d5u, 0x1ba9u, 0x48ebu, 0x9dadc095e8c23ba3uL)), out))
            windows.ui.text.FontWeight.read(out)
        }
    
        val thin: windows.ui.text.FontWeight get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIFontWeightsStatics_16(factory("Windows.UI.Text.FontWeights", guidOf(0xb3b579d5u, 0x1ba9u, 0x48ebu, 0x9dadc095e8c23ba3uL)), out))
            windows.ui.text.FontWeight.read(out)
        }
    
    }
}

object FormatEffect {
    const val Off: Int = 0
    const val On: Int = 1
    const val Toggle: Int = 2
    const val Undefined: Int = 3
}

object HorizontalCharacterAlignment {
    const val Left: Int = 0
    const val Right: Int = 1
    const val Center: Int = 2
}

private fun abiITextCharacterFormat_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextCharacterFormat_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITextCharacterFormat_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextCharacterFormat_9(self: COpaquePointer?, a0: Long): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiITextCharacterFormat_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextCharacterFormat_11(self: COpaquePointer?, a0: Int): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITextCharacterFormat_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextCharacterFormat_13(self: COpaquePointer?, a0: Int): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITextCharacterFormat_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextCharacterFormat_15(self: COpaquePointer?, a0: Int): Int = method(self, 15).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITextCharacterFormat_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextCharacterFormat_17(self: COpaquePointer?, a0: Long): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiITextCharacterFormat_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextCharacterFormat_19(self: COpaquePointer?, a0: Int): Int = method(self, 19).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITextCharacterFormat_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextCharacterFormat_21(self: COpaquePointer?, a0: Int): Int = method(self, 21).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITextCharacterFormat_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextCharacterFormat_23(self: COpaquePointer?, a0: Float): Int = method(self, 23).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiITextCharacterFormat_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextCharacterFormat_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextCharacterFormat_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextCharacterFormat_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextCharacterFormat_28(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextCharacterFormat_29(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextCharacterFormat_30(self: COpaquePointer?, a0: Int): Int = method(self, 30).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITextCharacterFormat_31(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextCharacterFormat_32(self: COpaquePointer?, a0: Float): Int = method(self, 32).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiITextCharacterFormat_33(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 33).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextCharacterFormat_34(self: COpaquePointer?, a0: Int): Int = method(self, 34).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITextCharacterFormat_35(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 35).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextCharacterFormat_36(self: COpaquePointer?, a0: Float): Int = method(self, 36).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiITextCharacterFormat_37(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 37).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextCharacterFormat_38(self: COpaquePointer?, a0: Int): Int = method(self, 38).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITextCharacterFormat_39(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 39).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextCharacterFormat_40(self: COpaquePointer?, a0: Float): Int = method(self, 40).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiITextCharacterFormat_41(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 41).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextCharacterFormat_42(self: COpaquePointer?, a0: Int): Int = method(self, 42).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITextCharacterFormat_43(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 43).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextCharacterFormat_44(self: COpaquePointer?, a0: Int): Int = method(self, 44).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITextCharacterFormat_45(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 45).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextCharacterFormat_46(self: COpaquePointer?, a0: Int): Int = method(self, 46).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITextCharacterFormat_47(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 47).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextCharacterFormat_48(self: COpaquePointer?, a0: Int): Int = method(self, 48).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITextCharacterFormat_49(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 49).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextCharacterFormat_50(self: COpaquePointer?, a0: Int): Int = method(self, 50).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITextCharacterFormat_51(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 51).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextCharacterFormat_52(self: COpaquePointer?, a0: Int): Int = method(self, 52).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITextCharacterFormat_53(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 53).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextCharacterFormat_54(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 54).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextCharacterFormat_55(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 55).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class ITextCharacterFormat(ptr: COpaquePointer) : Inspectable(ptr) {
    var allCaps: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiITextCharacterFormat_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiITextCharacterFormat_7(ptr, value))
        }
    var backgroundColor: windows.ui.Color
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiITextCharacterFormat_8(ptr, out))
        windows.ui.Color.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiITextCharacterFormat_9(ptr, byValue(s0, 4L)))
        }
    var bold: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiITextCharacterFormat_10(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiITextCharacterFormat_11(ptr, value))
        }
    var fontStretch: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiITextCharacterFormat_12(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiITextCharacterFormat_13(ptr, value))
        }
    var fontStyle: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiITextCharacterFormat_14(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiITextCharacterFormat_15(ptr, value))
        }
    var foregroundColor: windows.ui.Color
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiITextCharacterFormat_16(ptr, out))
        windows.ui.Color.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiITextCharacterFormat_17(ptr, byValue(s0, 4L)))
        }
    var hidden: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiITextCharacterFormat_18(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiITextCharacterFormat_19(ptr, value))
        }
    var italic: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiITextCharacterFormat_20(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiITextCharacterFormat_21(ptr, value))
        }
    var kerning: Float
        get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiITextCharacterFormat_22(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiITextCharacterFormat_23(ptr, value))
        }
    var languageTag: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITextCharacterFormat_24(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiITextCharacterFormat_25(ptr, h0))
        }
    val linkType: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiITextCharacterFormat_26(ptr, out.ptr))
        out.value
    }
    var name: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITextCharacterFormat_27(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiITextCharacterFormat_28(ptr, h0))
        }
    var outline: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiITextCharacterFormat_29(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiITextCharacterFormat_30(ptr, value))
        }
    var position: Float
        get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiITextCharacterFormat_31(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiITextCharacterFormat_32(ptr, value))
        }
    var protectedText: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiITextCharacterFormat_33(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiITextCharacterFormat_34(ptr, value))
        }
    var size: Float
        get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiITextCharacterFormat_35(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiITextCharacterFormat_36(ptr, value))
        }
    var smallCaps: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiITextCharacterFormat_37(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiITextCharacterFormat_38(ptr, value))
        }
    var spacing: Float
        get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiITextCharacterFormat_39(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiITextCharacterFormat_40(ptr, value))
        }
    var strikethrough: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiITextCharacterFormat_41(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiITextCharacterFormat_42(ptr, value))
        }
    var subscript: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiITextCharacterFormat_43(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiITextCharacterFormat_44(ptr, value))
        }
    var superscript: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiITextCharacterFormat_45(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiITextCharacterFormat_46(ptr, value))
        }
    var textScript: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiITextCharacterFormat_47(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiITextCharacterFormat_48(ptr, value))
        }
    var underline: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiITextCharacterFormat_49(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiITextCharacterFormat_50(ptr, value))
        }
    var weight: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiITextCharacterFormat_51(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiITextCharacterFormat_52(ptr, value))
        }
    fun setClone(value0: Inspectable?): Unit = memScoped {
        val q0 = value0?.let { query(it.ptr, guidOf(0x5adef3dbu, 0x5fbu, 0x442du, 0x8065642afea02ceduL)) }
        checkHresult(abiITextCharacterFormat_53(ptr, q0))
        Unit
    }
    fun getClone(): windows.ui.text.ITextCharacterFormat? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITextCharacterFormat_54(ptr, out.ptr))
        out.value?.let { windows.ui.text.ITextCharacterFormat(it) }
    }
    fun isEqual(format: Inspectable?): Boolean = memScoped {
        val q0 = format?.let { query(it.ptr, guidOf(0x5adef3dbu, 0x5fbu, 0x442du, 0x8065642afea02ceduL)) }
        val out = alloc<UByteVar>()
        checkHresult(abiITextCharacterFormat_55(ptr, q0, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5adef3dbu, 0x5fbu, 0x442du, 0x8065642afea02ceduL)
    }
}

private fun abiITextDocument_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextDocument_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITextDocument_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextDocument_9(self: COpaquePointer?, a0: Float): Int = method(self, 9).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiITextDocument_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextDocument_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextDocument_12(self: COpaquePointer?, a0: UInt): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiITextDocument_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextDocument_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextDocument_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextDocument_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextDocument_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextDocument_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextDocument_19(self: COpaquePointer?): Int = method(self, 19).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiITextDocument_20(self: COpaquePointer?): Int = method(self, 20).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiITextDocument_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextDocument_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextDocument_23(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

private fun abiITextDocument_24(self: COpaquePointer?, a0: Long, a1: UInt, a2: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), a0, a1.toInt(), address(a2))

private fun abiITextDocument_26(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiITextDocument_27(self: COpaquePointer?): Int = method(self, 27).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiITextDocument_28(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiITextDocument_29(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextDocument_30(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextDocument_31(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiITextDocument_32(self: COpaquePointer?): Int = method(self, 32).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class ITextDocument(ptr: COpaquePointer) : Inspectable(ptr) {
    var caretType: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiITextDocument_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiITextDocument_7(ptr, value))
        }
    var defaultTabStop: Float
        get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiITextDocument_8(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiITextDocument_9(ptr, value))
        }
    val selection: windows.ui.text.ITextSelection? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITextDocument_10(ptr, out.ptr))
        out.value?.let { windows.ui.text.ITextSelection(it) }
    }
    var undoLimit: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiITextDocument_11(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiITextDocument_12(ptr, value))
        }
    fun canCopy(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiITextDocument_13(ptr, out.ptr))
        out.value.toInt() != 0
    }
    fun canPaste(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiITextDocument_14(ptr, out.ptr))
        out.value.toInt() != 0
    }
    fun canRedo(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiITextDocument_15(ptr, out.ptr))
        out.value.toInt() != 0
    }
    fun canUndo(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiITextDocument_16(ptr, out.ptr))
        out.value.toInt() != 0
    }
    fun applyDisplayUpdates(): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiITextDocument_17(ptr, out.ptr))
        out.value
    }
    fun batchDisplayUpdates(): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiITextDocument_18(ptr, out.ptr))
        out.value
    }
    fun beginUndoGroup(): Unit = memScoped {
        checkHresult(abiITextDocument_19(ptr))
        Unit
    }
    fun endUndoGroup(): Unit = memScoped {
        checkHresult(abiITextDocument_20(ptr))
        Unit
    }
    fun getDefaultCharacterFormat(): windows.ui.text.ITextCharacterFormat? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITextDocument_21(ptr, out.ptr))
        out.value?.let { windows.ui.text.ITextCharacterFormat(it) }
    }
    fun getDefaultParagraphFormat(): windows.ui.text.ITextParagraphFormat? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITextDocument_22(ptr, out.ptr))
        out.value?.let { windows.ui.text.ITextParagraphFormat(it) }
    }
    fun getRange(startPosition: Int, endPosition: Int): windows.ui.text.ITextRange? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITextDocument_23(ptr, startPosition, endPosition, out.ptr))
        out.value?.let { windows.ui.text.ITextRange(it) }
    }
    fun getRangeFromPoint(point: windows.foundation.Point, options: UInt): windows.ui.text.ITextRange? = memScoped {
        val s0 = allocArray<LongVar>(1)
        point.write(s0)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITextDocument_24(ptr, byValue(s0, 8L), options, out.ptr))
        out.value?.let { windows.ui.text.ITextRange(it) }
    }
    fun loadFromStream(options: UInt, value0: Inspectable?): Unit = memScoped {
        val q1 = value0?.let { query(it.ptr, guidOf(0x905a0fe1u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
        checkHresult(abiITextDocument_26(ptr, options, q1))
        Unit
    }
    fun redo(): Unit = memScoped {
        checkHresult(abiITextDocument_27(ptr))
        Unit
    }
    fun saveToStream(options: UInt, value0: Inspectable?): Unit = memScoped {
        val q1 = value0?.let { query(it.ptr, guidOf(0x905a0fe1u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
        checkHresult(abiITextDocument_28(ptr, options, q1))
        Unit
    }
    fun setDefaultCharacterFormat(value0: Inspectable?): Unit = memScoped {
        val q0 = value0?.let { query(it.ptr, guidOf(0x5adef3dbu, 0x5fbu, 0x442du, 0x8065642afea02ceduL)) }
        checkHresult(abiITextDocument_29(ptr, q0))
        Unit
    }
    fun setDefaultParagraphFormat(value0: Inspectable?): Unit = memScoped {
        val q0 = value0?.let { query(it.ptr, guidOf(0x2cf8cfa6u, 0x4676u, 0x498au, 0x93f5bbdbfc0bd883uL)) }
        checkHresult(abiITextDocument_30(ptr, q0))
        Unit
    }
    fun setText(options: UInt, value0: String): Unit = memScoped {
        val h1 = hstringOf(value0)
        checkHresult(abiITextDocument_31(ptr, options, h1))
        Unit
    }
    fun undo(): Unit = memScoped {
        checkHresult(abiITextDocument_32(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbeee4ddbu, 0x90b2u, 0x408cu, 0xa2f60a0ac31e33e4uL)
    }
}

private fun abiITextParagraphFormat_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextParagraphFormat_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITextParagraphFormat_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextParagraphFormat_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextParagraphFormat_10(self: COpaquePointer?, a0: Int): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITextParagraphFormat_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextParagraphFormat_12(self: COpaquePointer?, a0: Int): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITextParagraphFormat_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextParagraphFormat_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextParagraphFormat_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextParagraphFormat_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextParagraphFormat_17(self: COpaquePointer?, a0: Int): Int = method(self, 17).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITextParagraphFormat_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextParagraphFormat_19(self: COpaquePointer?, a0: Int): Int = method(self, 19).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITextParagraphFormat_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextParagraphFormat_21(self: COpaquePointer?, a0: Int): Int = method(self, 21).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITextParagraphFormat_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextParagraphFormat_23(self: COpaquePointer?, a0: Int): Int = method(self, 23).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITextParagraphFormat_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextParagraphFormat_25(self: COpaquePointer?, a0: Float): Int = method(self, 25).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiITextParagraphFormat_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextParagraphFormat_27(self: COpaquePointer?, a0: Int): Int = method(self, 27).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITextParagraphFormat_28(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextParagraphFormat_29(self: COpaquePointer?, a0: Int): Int = method(self, 29).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITextParagraphFormat_30(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextParagraphFormat_31(self: COpaquePointer?, a0: Int): Int = method(self, 31).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITextParagraphFormat_32(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 32).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextParagraphFormat_33(self: COpaquePointer?, a0: Float): Int = method(self, 33).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiITextParagraphFormat_34(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 34).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextParagraphFormat_35(self: COpaquePointer?, a0: Int): Int = method(self, 35).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITextParagraphFormat_36(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 36).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextParagraphFormat_37(self: COpaquePointer?, a0: Int): Int = method(self, 37).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITextParagraphFormat_38(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 38).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextParagraphFormat_39(self: COpaquePointer?, a0: Float): Int = method(self, 39).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiITextParagraphFormat_40(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 40).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextParagraphFormat_41(self: COpaquePointer?, a0: Float): Int = method(self, 41).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiITextParagraphFormat_42(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 42).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextParagraphFormat_43(self: COpaquePointer?, a0: Int): Int = method(self, 43).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITextParagraphFormat_44(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 44).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextParagraphFormat_45(self: COpaquePointer?, a0: Float, a1: Int, a2: Int): Int = method(self, 45).toCPointer<CFunction<(Long, Float, Int, Int) -> Int>>()!!(address(self), a0, a1, a2)

private fun abiITextParagraphFormat_46(self: COpaquePointer?): Int = method(self, 46).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiITextParagraphFormat_47(self: COpaquePointer?, a0: Float): Int = method(self, 47).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiITextParagraphFormat_48(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 48).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextParagraphFormat_50(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 50).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiITextParagraphFormat_51(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 51).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextParagraphFormat_52(self: COpaquePointer?, a0: Float, a1: Float, a2: Float): Int = method(self, 52).toCPointer<CFunction<(Long, Float, Float, Float) -> Int>>()!!(address(self), a0, a1, a2)

private fun abiITextParagraphFormat_53(self: COpaquePointer?, a0: Int, a1: Float): Int = method(self, 53).toCPointer<CFunction<(Long, Int, Float) -> Int>>()!!(address(self), a0, a1)

class ITextParagraphFormat(ptr: COpaquePointer) : Inspectable(ptr) {
    var alignment: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiITextParagraphFormat_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiITextParagraphFormat_7(ptr, value))
        }
    val firstLineIndent: Float get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiITextParagraphFormat_8(ptr, out.ptr))
        out.value
    }
    var keepTogether: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiITextParagraphFormat_9(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiITextParagraphFormat_10(ptr, value))
        }
    var keepWithNext: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiITextParagraphFormat_11(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiITextParagraphFormat_12(ptr, value))
        }
    val leftIndent: Float get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiITextParagraphFormat_13(ptr, out.ptr))
        out.value
    }
    val lineSpacing: Float get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiITextParagraphFormat_14(ptr, out.ptr))
        out.value
    }
    val lineSpacingRule: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiITextParagraphFormat_15(ptr, out.ptr))
        out.value
    }
    var listAlignment: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiITextParagraphFormat_16(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiITextParagraphFormat_17(ptr, value))
        }
    var listLevelIndex: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiITextParagraphFormat_18(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiITextParagraphFormat_19(ptr, value))
        }
    var listStart: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiITextParagraphFormat_20(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiITextParagraphFormat_21(ptr, value))
        }
    var listStyle: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiITextParagraphFormat_22(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiITextParagraphFormat_23(ptr, value))
        }
    var listTab: Float
        get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiITextParagraphFormat_24(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiITextParagraphFormat_25(ptr, value))
        }
    var listType: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiITextParagraphFormat_26(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiITextParagraphFormat_27(ptr, value))
        }
    var noLineNumber: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiITextParagraphFormat_28(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiITextParagraphFormat_29(ptr, value))
        }
    var pageBreakBefore: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiITextParagraphFormat_30(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiITextParagraphFormat_31(ptr, value))
        }
    var rightIndent: Float
        get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiITextParagraphFormat_32(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiITextParagraphFormat_33(ptr, value))
        }
    var rightToLeft: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiITextParagraphFormat_34(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiITextParagraphFormat_35(ptr, value))
        }
    var style: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiITextParagraphFormat_36(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiITextParagraphFormat_37(ptr, value))
        }
    var spaceAfter: Float
        get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiITextParagraphFormat_38(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiITextParagraphFormat_39(ptr, value))
        }
    var spaceBefore: Float
        get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiITextParagraphFormat_40(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiITextParagraphFormat_41(ptr, value))
        }
    var widowControl: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiITextParagraphFormat_42(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiITextParagraphFormat_43(ptr, value))
        }
    val tabCount: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiITextParagraphFormat_44(ptr, out.ptr))
        out.value
    }
    fun addTab(position: Float, align: Int, leader: Int): Unit = memScoped {
        checkHresult(abiITextParagraphFormat_45(ptr, position, align, leader))
        Unit
    }
    fun clearAllTabs(): Unit = memScoped {
        checkHresult(abiITextParagraphFormat_46(ptr))
        Unit
    }
    fun deleteTab(position: Float): Unit = memScoped {
        checkHresult(abiITextParagraphFormat_47(ptr, position))
        Unit
    }
    fun getClone(): windows.ui.text.ITextParagraphFormat? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITextParagraphFormat_48(ptr, out.ptr))
        out.value?.let { windows.ui.text.ITextParagraphFormat(it) }
    }
    fun isEqual(format: Inspectable?): Boolean = memScoped {
        val q0 = format?.let { query(it.ptr, guidOf(0x2cf8cfa6u, 0x4676u, 0x498au, 0x93f5bbdbfc0bd883uL)) }
        val out = alloc<UByteVar>()
        checkHresult(abiITextParagraphFormat_50(ptr, q0, out.ptr))
        out.value.toInt() != 0
    }
    fun setClone(format: Inspectable?): Unit = memScoped {
        val q0 = format?.let { query(it.ptr, guidOf(0x2cf8cfa6u, 0x4676u, 0x498au, 0x93f5bbdbfc0bd883uL)) }
        checkHresult(abiITextParagraphFormat_51(ptr, q0))
        Unit
    }
    fun setIndents(start: Float, left: Float, right: Float): Unit = memScoped {
        checkHresult(abiITextParagraphFormat_52(ptr, start, left, right))
        Unit
    }
    fun setLineSpacing(rule: Int, spacing: Float): Unit = memScoped {
        checkHresult(abiITextParagraphFormat_53(ptr, rule, spacing))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2cf8cfa6u, 0x4676u, 0x498au, 0x93f5bbdbfc0bd883uL)
    }
}

private fun abiITextRange_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextRange_7(self: COpaquePointer?, a0: UShort): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiITextRange_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextRange_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextRange_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextRange_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextRange_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextRange_13(self: COpaquePointer?, a0: Int): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITextRange_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextRange_15(self: COpaquePointer?, a0: Int): Int = method(self, 15).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITextRange_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextRange_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextRange_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextRange_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextRange_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextRange_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextRange_22(self: COpaquePointer?, a0: Int): Int = method(self, 22).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITextRange_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextRange_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextRange_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextRange_26(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiITextRange_27(self: COpaquePointer?, a0: Int): Int = method(self, 27).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITextRange_28(self: COpaquePointer?, a0: UByte): Int = method(self, 28).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiITextRange_29(self: COpaquePointer?): Int = method(self, 29).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiITextRange_30(self: COpaquePointer?): Int = method(self, 30).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiITextRange_31(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

private fun abiITextRange_32(self: COpaquePointer?, a0: Int, a1: UByte, a2: CPointer<*>?): Int = method(self, 32).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1.toInt(), address(a2))

private fun abiITextRange_33(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 33).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiITextRange_34(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: UInt, a3: CPointer<*>?): Int = method(self, 34).toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1, a2.toInt(), address(a3))

private fun abiITextRange_36(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 36).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextRange_37(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 37).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiITextRange_41(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 41).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiITextRange_42(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 42).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiITextRange_43(self: COpaquePointer?, a0: Int, a1: Int, a2: Int, a3: Int, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 43).toCPointer<CFunction<(Long, Int, Int, Int, Int, Long, Long) -> Int>>()!!(address(self), a0, a1, a2, a3, address(a4), address(a5))

private fun abiITextRange_44(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 44).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiITextRange_45(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 45).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiITextRange_46(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?): Int = method(self, 46).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

private fun abiITextRange_47(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?): Int = method(self, 47).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

private fun abiITextRange_48(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?): Int = method(self, 48).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

private fun abiITextRange_49(self: COpaquePointer?, a0: Int): Int = method(self, 49).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITextRange_50(self: COpaquePointer?, a0: UInt): Int = method(self, 50).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiITextRange_51(self: COpaquePointer?): Int = method(self, 51).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiITextRange_52(self: COpaquePointer?, a0: Int, a1: Int, a2: UByte): Int = method(self, 52).toCPointer<CFunction<(Long, Int, Int, Int) -> Int>>()!!(address(self), a0, a1, a2.toInt())

private fun abiITextRange_53(self: COpaquePointer?, a0: Long, a1: UInt, a2: UByte): Int = method(self, 53).toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(self), a0, a1.toInt(), a2.toInt())

private fun abiITextRange_54(self: COpaquePointer?, a0: Int, a1: Int): Int = method(self, 54).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1)

private fun abiITextRange_55(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 55).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiITextRange_56(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 56).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiITextRange_57(self: COpaquePointer?, a0: Int, a1: UByte, a2: CPointer<*>?): Int = method(self, 57).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1.toInt(), address(a2))

class ITextRange(ptr: COpaquePointer) : Inspectable(ptr) {
    var character: Char
        get() = memScoped {
        val out = alloc<UShortVar>()
        checkHresult(abiITextRange_6(ptr, out.ptr))
        out.value.toInt().toChar()
    }
        set(value) = memScoped {
            checkHresult(abiITextRange_7(ptr, value.code.toUShort()))
        }
    var characterFormat: windows.ui.text.ITextCharacterFormat?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITextRange_8(ptr, out.ptr))
        out.value?.let { windows.ui.text.ITextCharacterFormat(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x5adef3dbu, 0x5fbu, 0x442du, 0x8065642afea02ceduL)) }
            checkHresult(abiITextRange_9(ptr, q0))
        }
    var formattedText: windows.ui.text.ITextRange?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITextRange_10(ptr, out.ptr))
        out.value?.let { windows.ui.text.ITextRange(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x5b9e4e57u, 0xc072u, 0x42a0u, 0x8945af503ee54768uL)) }
            checkHresult(abiITextRange_11(ptr, q0))
        }
    var endPosition: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiITextRange_12(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiITextRange_13(ptr, value))
        }
    var gravity: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiITextRange_14(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiITextRange_15(ptr, value))
        }
    val length: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiITextRange_16(ptr, out.ptr))
        out.value
    }
    var link: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITextRange_17(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiITextRange_18(ptr, h0))
        }
    var paragraphFormat: windows.ui.text.ITextParagraphFormat?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITextRange_19(ptr, out.ptr))
        out.value?.let { windows.ui.text.ITextParagraphFormat(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x2cf8cfa6u, 0x4676u, 0x498au, 0x93f5bbdbfc0bd883uL)) }
            checkHresult(abiITextRange_20(ptr, q0))
        }
    var startPosition: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiITextRange_21(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiITextRange_22(ptr, value))
        }
    val storyLength: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiITextRange_23(ptr, out.ptr))
        out.value
    }
    var text: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITextRange_24(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiITextRange_25(ptr, h0))
        }
    fun canPaste(format: Int): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiITextRange_26(ptr, format, out.ptr))
        out.value.toInt() != 0
    }
    fun changeCase(value0: Int): Unit = memScoped {
        checkHresult(abiITextRange_27(ptr, value0))
        Unit
    }
    fun collapse(value0: Boolean): Unit = memScoped {
        checkHresult(abiITextRange_28(ptr, (if (value0) 1 else 0).toUByte()))
        Unit
    }
    fun copy(): Unit = memScoped {
        checkHresult(abiITextRange_29(ptr))
        Unit
    }
    fun cut(): Unit = memScoped {
        checkHresult(abiITextRange_30(ptr))
        Unit
    }
    fun delete(unit: Int, count: Int): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiITextRange_31(ptr, unit, count, out.ptr))
        out.value
    }
    fun endOf(unit: Int, extend: Boolean): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiITextRange_32(ptr, unit, (if (extend) 1 else 0).toUByte(), out.ptr))
        out.value
    }
    fun expand(unit: Int): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiITextRange_33(ptr, unit, out.ptr))
        out.value
    }
    fun findText(value0: String, scanLength: Int, options: UInt): Int = memScoped {
        val h0 = hstringOf(value0)
        val out = alloc<IntVar>()
        checkHresult(abiITextRange_34(ptr, h0, scanLength, options, out.ptr))
        out.value
    }
    fun getClone(): windows.ui.text.ITextRange? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITextRange_36(ptr, out.ptr))
        out.value?.let { windows.ui.text.ITextRange(it) }
    }
    fun getIndex(unit: Int): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiITextRange_37(ptr, unit, out.ptr))
        out.value
    }
    fun getTextViaStream(options: UInt, value0: Inspectable?): Unit = memScoped {
        val q1 = value0?.let { query(it.ptr, guidOf(0x905a0fe1u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
        checkHresult(abiITextRange_41(ptr, options, q1))
        Unit
    }
    fun inRange(range: Inspectable?): Boolean = memScoped {
        val q0 = range?.let { query(it.ptr, guidOf(0x5b9e4e57u, 0xc072u, 0x42a0u, 0x8945af503ee54768uL)) }
        val out = alloc<UByteVar>()
        checkHresult(abiITextRange_42(ptr, q0, out.ptr))
        out.value.toInt() != 0
    }
    fun insertImage(width: Int, height: Int, ascent: Int, verticalAlign: Int, alternateText: String, value0: Inspectable?): Unit = memScoped {
        val h4 = hstringOf(alternateText)
        val q5 = value0?.let { query(it.ptr, guidOf(0x905a0fe1u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
        checkHresult(abiITextRange_43(ptr, width, height, ascent, verticalAlign, h4, q5))
        Unit
    }
    fun inStory(range: Inspectable?): Boolean = memScoped {
        val q0 = range?.let { query(it.ptr, guidOf(0x5b9e4e57u, 0xc072u, 0x42a0u, 0x8945af503ee54768uL)) }
        val out = alloc<UByteVar>()
        checkHresult(abiITextRange_44(ptr, q0, out.ptr))
        out.value.toInt() != 0
    }
    fun isEqual(range: Inspectable?): Boolean = memScoped {
        val q0 = range?.let { query(it.ptr, guidOf(0x5b9e4e57u, 0xc072u, 0x42a0u, 0x8945af503ee54768uL)) }
        val out = alloc<UByteVar>()
        checkHresult(abiITextRange_45(ptr, q0, out.ptr))
        out.value.toInt() != 0
    }
    fun move(unit: Int, count: Int): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiITextRange_46(ptr, unit, count, out.ptr))
        out.value
    }
    fun moveEnd(unit: Int, count: Int): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiITextRange_47(ptr, unit, count, out.ptr))
        out.value
    }
    fun moveStart(unit: Int, count: Int): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiITextRange_48(ptr, unit, count, out.ptr))
        out.value
    }
    fun paste(format: Int): Unit = memScoped {
        checkHresult(abiITextRange_49(ptr, format))
        Unit
    }
    fun scrollIntoView(value0: UInt): Unit = memScoped {
        checkHresult(abiITextRange_50(ptr, value0))
        Unit
    }
    fun matchSelection(): Unit = memScoped {
        checkHresult(abiITextRange_51(ptr))
        Unit
    }
    fun setIndex(unit: Int, index: Int, extend: Boolean): Unit = memScoped {
        checkHresult(abiITextRange_52(ptr, unit, index, (if (extend) 1 else 0).toUByte()))
        Unit
    }
    fun setPoint(point: windows.foundation.Point, options: UInt, extend: Boolean): Unit = memScoped {
        val s0 = allocArray<LongVar>(1)
        point.write(s0)
        checkHresult(abiITextRange_53(ptr, byValue(s0, 8L), options, (if (extend) 1 else 0).toUByte()))
        Unit
    }
    fun setRange(startPosition: Int, endPosition: Int): Unit = memScoped {
        checkHresult(abiITextRange_54(ptr, startPosition, endPosition))
        Unit
    }
    fun setText(options: UInt, value0: String): Unit = memScoped {
        val h1 = hstringOf(value0)
        checkHresult(abiITextRange_55(ptr, options, h1))
        Unit
    }
    fun setTextViaStream(options: UInt, value0: Inspectable?): Unit = memScoped {
        val q1 = value0?.let { query(it.ptr, guidOf(0x905a0fe1u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
        checkHresult(abiITextRange_56(ptr, options, q1))
        Unit
    }
    fun startOf(unit: Int, extend: Boolean): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiITextRange_57(ptr, unit, (if (extend) 1 else 0).toUByte(), out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5b9e4e57u, 0xc072u, 0x42a0u, 0x8945af503ee54768uL)
    }
}

private fun abiITextSelection_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextSelection_7(self: COpaquePointer?, a0: UInt): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiITextSelection_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextSelection_9(self: COpaquePointer?, a0: Int, a1: UByte, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1.toInt(), address(a2))

private fun abiITextSelection_10(self: COpaquePointer?, a0: Int, a1: UByte, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1.toInt(), address(a2))

private fun abiITextSelection_11(self: COpaquePointer?, a0: Int, a1: Int, a2: UByte, a3: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, a2.toInt(), address(a3))

private fun abiITextSelection_12(self: COpaquePointer?, a0: Int, a1: Int, a2: UByte, a3: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Int, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, a2.toInt(), address(a3))

private fun abiITextSelection_13(self: COpaquePointer?, a0: Int, a1: Int, a2: UByte, a3: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Int, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, a2.toInt(), address(a3))

private fun abiITextSelection_14(self: COpaquePointer?, a0: Int, a1: Int, a2: UByte, a3: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Int, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, a2.toInt(), address(a3))

private fun abiITextSelection_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ITextSelection(ptr: COpaquePointer) : Inspectable(ptr) {
    var options: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiITextSelection_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiITextSelection_7(ptr, value))
        }
    val type: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiITextSelection_8(ptr, out.ptr))
        out.value
    }
    fun endKey(unit: Int, extend: Boolean): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiITextSelection_9(ptr, unit, (if (extend) 1 else 0).toUByte(), out.ptr))
        out.value
    }
    fun homeKey(unit: Int, extend: Boolean): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiITextSelection_10(ptr, unit, (if (extend) 1 else 0).toUByte(), out.ptr))
        out.value
    }
    fun moveDown(unit: Int, count: Int, extend: Boolean): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiITextSelection_11(ptr, unit, count, (if (extend) 1 else 0).toUByte(), out.ptr))
        out.value
    }
    fun moveLeft(unit: Int, count: Int, extend: Boolean): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiITextSelection_12(ptr, unit, count, (if (extend) 1 else 0).toUByte(), out.ptr))
        out.value
    }
    fun moveRight(unit: Int, count: Int, extend: Boolean): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiITextSelection_13(ptr, unit, count, (if (extend) 1 else 0).toUByte(), out.ptr))
        out.value
    }
    fun moveUp(unit: Int, count: Int, extend: Boolean): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiITextSelection_14(ptr, unit, count, (if (extend) 1 else 0).toUByte(), out.ptr))
        out.value
    }
    fun typeText(value0: String): Unit = memScoped {
        val h0 = hstringOf(value0)
        checkHresult(abiITextSelection_15(ptr, h0))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa6d36724u, 0xf28fu, 0x430au, 0xb2cfc343671ec0e9uL)
    }
}

object LetterCase {
    const val Lower: Int = 0
    const val Upper: Int = 1
}

object LineSpacingRule {
    const val Undefined: Int = 0
    const val Single: Int = 1
    const val OneAndHalf: Int = 2
    const val Double: Int = 3
    const val AtLeast: Int = 4
    const val Exactly: Int = 5
    const val Multiple: Int = 6
    const val Percent: Int = 7
}

object LinkType {
    const val Undefined: Int = 0
    const val NotALink: Int = 1
    const val ClientLink: Int = 2
    const val FriendlyLinkName: Int = 3
    const val FriendlyLinkAddress: Int = 4
    const val AutoLink: Int = 5
    const val AutoLinkEmail: Int = 6
    const val AutoLinkPhone: Int = 7
    const val AutoLinkPath: Int = 8
}

object MarkerAlignment {
    const val Undefined: Int = 0
    const val Left: Int = 1
    const val Center: Int = 2
    const val Right: Int = 3
}

object MarkerStyle {
    const val Undefined: Int = 0
    const val Parenthesis: Int = 1
    const val Parentheses: Int = 2
    const val Period: Int = 3
    const val Plain: Int = 4
    const val Minus: Int = 5
    const val NoNumber: Int = 6
}

object MarkerType {
    const val Undefined: Int = 0
    const val None: Int = 1
    const val Bullet: Int = 2
    const val Arabic: Int = 3
    const val LowercaseEnglishLetter: Int = 4
    const val UppercaseEnglishLetter: Int = 5
    const val LowercaseRoman: Int = 6
    const val UppercaseRoman: Int = 7
    const val UnicodeSequence: Int = 8
    const val CircledNumber: Int = 9
    const val BlackCircleWingding: Int = 10
    const val WhiteCircleWingding: Int = 11
    const val ArabicWide: Int = 12
    const val SimplifiedChinese: Int = 13
    const val TraditionalChinese: Int = 14
    const val JapanSimplifiedChinese: Int = 15
    const val JapanKorea: Int = 16
    const val ArabicDictionary: Int = 17
    const val ArabicAbjad: Int = 18
    const val Hebrew: Int = 19
    const val ThaiAlphabetic: Int = 20
    const val ThaiNumeric: Int = 21
    const val DevanagariVowel: Int = 22
    const val DevanagariConsonant: Int = 23
    const val DevanagariNumeric: Int = 24
}

object ParagraphAlignment {
    const val Undefined: Int = 0
    const val Left: Int = 1
    const val Center: Int = 2
    const val Right: Int = 3
    const val Justify: Int = 4
}

object ParagraphStyle {
    const val Undefined: Int = 0
    const val None: Int = 1
    const val Normal: Int = 2
    const val Heading1: Int = 3
    const val Heading2: Int = 4
    const val Heading3: Int = 5
    const val Heading4: Int = 6
    const val Heading5: Int = 7
    const val Heading6: Int = 8
    const val Heading7: Int = 9
    const val Heading8: Int = 10
    const val Heading9: Int = 11
}

object PointOptions {
    const val None: Int = 0
    const val IncludeInset: Int = 1
    const val Start: Int = 32
    const val ClientCoordinates: Int = 256
    const val AllowOffClient: Int = 512
    const val Transform: Int = 1024
    const val NoHorizontalScroll: Int = 65536
    const val NoVerticalScroll: Int = 262144
}

object RangeGravity {
    const val UIBehavior: Int = 0
    const val Backward: Int = 1
    const val Forward: Int = 2
    const val Inward: Int = 3
    const val Outward: Int = 4
}

object RichEditMathMode {
    const val NoMath: Int = 0
    const val MathOnly: Int = 1
}

private fun abiITextDocument2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextDocument2_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiITextDocument2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextDocument2_9(self: COpaquePointer?, a0: UByte): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiITextDocument3_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiITextDocument4_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextDocument4_8(self: COpaquePointer?, a0: Int): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

class RichEditTextDocument(ptr: COpaquePointer) : Inspectable(ptr) {
    var alignmentIncludesTrailingWhitespace: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiITextDocument2_6(query(this@RichEditTextDocument.ptr, guidOf(0xf2311112u, 0x8c89u, 0x49c9u, 0x9118f057cbb814eeuL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiITextDocument2_7(query(this@RichEditTextDocument.ptr, guidOf(0xf2311112u, 0x8c89u, 0x49c9u, 0x9118f057cbb814eeuL)), (if (value) 1 else 0).toUByte()))
        }
    var ignoreTrailingCharacterSpacing: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiITextDocument2_8(query(this@RichEditTextDocument.ptr, guidOf(0xf2311112u, 0x8c89u, 0x49c9u, 0x9118f057cbb814eeuL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiITextDocument2_9(query(this@RichEditTextDocument.ptr, guidOf(0xf2311112u, 0x8c89u, 0x49c9u, 0x9118f057cbb814eeuL)), (if (value) 1 else 0).toUByte()))
        }
    fun clearUndoRedoHistory(): Unit = memScoped {
        checkHresult(abiITextDocument3_6(query(this@RichEditTextDocument.ptr, guidOf(0x75ab03a1u, 0xa6f8u, 0x441du, 0xaa180a851d6e5e3cuL))))
        Unit
    }
    fun setMath(value0: String): Unit = memScoped {
        val h0 = hstringOf(value0)
        checkHresult(abiITextDocument4_6(query(this@RichEditTextDocument.ptr, guidOf(0x619c20f2u, 0xcb3bu, 0x4521u, 0x981f2865b1b93f04uL)), h0))
        Unit
    }
    fun setMathMode(mode: Int): Unit = memScoped {
        checkHresult(abiITextDocument4_8(query(this@RichEditTextDocument.ptr, guidOf(0x619c20f2u, 0xcb3bu, 0x4521u, 0x981f2865b1b93f04uL)), mode))
        Unit
    }
    var caretType: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiITextDocument_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiITextDocument_7(ptr, value))
        }
    var defaultTabStop: Float
        get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiITextDocument_8(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiITextDocument_9(ptr, value))
        }
    val selection: windows.ui.text.ITextSelection? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITextDocument_10(ptr, out.ptr))
        out.value?.let { windows.ui.text.ITextSelection(it) }
    }
    var undoLimit: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiITextDocument_11(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiITextDocument_12(ptr, value))
        }
    fun canCopy(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiITextDocument_13(ptr, out.ptr))
        out.value.toInt() != 0
    }
    fun canPaste(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiITextDocument_14(ptr, out.ptr))
        out.value.toInt() != 0
    }
    fun canRedo(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiITextDocument_15(ptr, out.ptr))
        out.value.toInt() != 0
    }
    fun canUndo(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiITextDocument_16(ptr, out.ptr))
        out.value.toInt() != 0
    }
    fun applyDisplayUpdates(): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiITextDocument_17(ptr, out.ptr))
        out.value
    }
    fun batchDisplayUpdates(): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiITextDocument_18(ptr, out.ptr))
        out.value
    }
    fun beginUndoGroup(): Unit = memScoped {
        checkHresult(abiITextDocument_19(ptr))
        Unit
    }
    fun endUndoGroup(): Unit = memScoped {
        checkHresult(abiITextDocument_20(ptr))
        Unit
    }
    fun getDefaultCharacterFormat(): windows.ui.text.ITextCharacterFormat? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITextDocument_21(ptr, out.ptr))
        out.value?.let { windows.ui.text.ITextCharacterFormat(it) }
    }
    fun getDefaultParagraphFormat(): windows.ui.text.ITextParagraphFormat? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITextDocument_22(ptr, out.ptr))
        out.value?.let { windows.ui.text.ITextParagraphFormat(it) }
    }
    fun getRange(startPosition: Int, endPosition: Int): windows.ui.text.ITextRange? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITextDocument_23(ptr, startPosition, endPosition, out.ptr))
        out.value?.let { windows.ui.text.ITextRange(it) }
    }
    fun getRangeFromPoint(point: windows.foundation.Point, options: UInt): windows.ui.text.ITextRange? = memScoped {
        val s0 = allocArray<LongVar>(1)
        point.write(s0)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITextDocument_24(ptr, byValue(s0, 8L), options, out.ptr))
        out.value?.let { windows.ui.text.ITextRange(it) }
    }
    fun loadFromStream(options: UInt, value0: Inspectable?): Unit = memScoped {
        val q1 = value0?.let { query(it.ptr, guidOf(0x905a0fe1u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
        checkHresult(abiITextDocument_26(ptr, options, q1))
        Unit
    }
    fun redo(): Unit = memScoped {
        checkHresult(abiITextDocument_27(ptr))
        Unit
    }
    fun saveToStream(options: UInt, value0: Inspectable?): Unit = memScoped {
        val q1 = value0?.let { query(it.ptr, guidOf(0x905a0fe1u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
        checkHresult(abiITextDocument_28(ptr, options, q1))
        Unit
    }
    fun setDefaultCharacterFormat(value0: Inspectable?): Unit = memScoped {
        val q0 = value0?.let { query(it.ptr, guidOf(0x5adef3dbu, 0x5fbu, 0x442du, 0x8065642afea02ceduL)) }
        checkHresult(abiITextDocument_29(ptr, q0))
        Unit
    }
    fun setDefaultParagraphFormat(value0: Inspectable?): Unit = memScoped {
        val q0 = value0?.let { query(it.ptr, guidOf(0x2cf8cfa6u, 0x4676u, 0x498au, 0x93f5bbdbfc0bd883uL)) }
        checkHresult(abiITextDocument_30(ptr, q0))
        Unit
    }
    fun setText(options: UInt, value0: String): Unit = memScoped {
        val h1 = hstringOf(value0)
        checkHresult(abiITextDocument_31(ptr, options, h1))
        Unit
    }
    fun undo(): Unit = memScoped {
        checkHresult(abiITextDocument_32(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbeee4ddbu, 0x90b2u, 0x408cu, 0xa2f60a0ac31e33e4uL)
    }
}

private fun abiIRichEditTextRange_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRichEditTextRange_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class RichEditTextRange(ptr: COpaquePointer) : Inspectable(ptr) {
    var contentLinkInfo: windows.ui.text.ContentLinkInfo?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRichEditTextRange_6(query(this@RichEditTextRange.ptr, guidOf(0x374e3515u, 0xba8au, 0x4a6eu, 0x8c590dde3d0cf5cduL)), out.ptr))
        out.value?.let { windows.ui.text.ContentLinkInfo(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIRichEditTextRange_7(query(this@RichEditTextRange.ptr, guidOf(0x374e3515u, 0xba8au, 0x4a6eu, 0x8c590dde3d0cf5cduL)), value?.ptr))
        }
    var character: Char
        get() = memScoped {
        val out = alloc<UShortVar>()
        checkHresult(abiITextRange_6(ptr, out.ptr))
        out.value.toInt().toChar()
    }
        set(value) = memScoped {
            checkHresult(abiITextRange_7(ptr, value.code.toUShort()))
        }
    var characterFormat: windows.ui.text.ITextCharacterFormat?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITextRange_8(ptr, out.ptr))
        out.value?.let { windows.ui.text.ITextCharacterFormat(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x5adef3dbu, 0x5fbu, 0x442du, 0x8065642afea02ceduL)) }
            checkHresult(abiITextRange_9(ptr, q0))
        }
    var formattedText: windows.ui.text.ITextRange?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITextRange_10(ptr, out.ptr))
        out.value?.let { windows.ui.text.ITextRange(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x5b9e4e57u, 0xc072u, 0x42a0u, 0x8945af503ee54768uL)) }
            checkHresult(abiITextRange_11(ptr, q0))
        }
    var endPosition: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiITextRange_12(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiITextRange_13(ptr, value))
        }
    var gravity: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiITextRange_14(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiITextRange_15(ptr, value))
        }
    val length: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiITextRange_16(ptr, out.ptr))
        out.value
    }
    var link: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITextRange_17(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiITextRange_18(ptr, h0))
        }
    var paragraphFormat: windows.ui.text.ITextParagraphFormat?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITextRange_19(ptr, out.ptr))
        out.value?.let { windows.ui.text.ITextParagraphFormat(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x2cf8cfa6u, 0x4676u, 0x498au, 0x93f5bbdbfc0bd883uL)) }
            checkHresult(abiITextRange_20(ptr, q0))
        }
    var startPosition: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiITextRange_21(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiITextRange_22(ptr, value))
        }
    val storyLength: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiITextRange_23(ptr, out.ptr))
        out.value
    }
    var text: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITextRange_24(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiITextRange_25(ptr, h0))
        }
    fun canPaste(format: Int): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiITextRange_26(ptr, format, out.ptr))
        out.value.toInt() != 0
    }
    fun changeCase(value0: Int): Unit = memScoped {
        checkHresult(abiITextRange_27(ptr, value0))
        Unit
    }
    fun collapse(value0: Boolean): Unit = memScoped {
        checkHresult(abiITextRange_28(ptr, (if (value0) 1 else 0).toUByte()))
        Unit
    }
    fun copy(): Unit = memScoped {
        checkHresult(abiITextRange_29(ptr))
        Unit
    }
    fun cut(): Unit = memScoped {
        checkHresult(abiITextRange_30(ptr))
        Unit
    }
    fun delete(unit: Int, count: Int): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiITextRange_31(ptr, unit, count, out.ptr))
        out.value
    }
    fun endOf(unit: Int, extend: Boolean): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiITextRange_32(ptr, unit, (if (extend) 1 else 0).toUByte(), out.ptr))
        out.value
    }
    fun expand(unit: Int): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiITextRange_33(ptr, unit, out.ptr))
        out.value
    }
    fun findText(value0: String, scanLength: Int, options: UInt): Int = memScoped {
        val h0 = hstringOf(value0)
        val out = alloc<IntVar>()
        checkHresult(abiITextRange_34(ptr, h0, scanLength, options, out.ptr))
        out.value
    }
    fun getClone(): windows.ui.text.ITextRange? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITextRange_36(ptr, out.ptr))
        out.value?.let { windows.ui.text.ITextRange(it) }
    }
    fun getIndex(unit: Int): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiITextRange_37(ptr, unit, out.ptr))
        out.value
    }
    fun getTextViaStream(options: UInt, value0: Inspectable?): Unit = memScoped {
        val q1 = value0?.let { query(it.ptr, guidOf(0x905a0fe1u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
        checkHresult(abiITextRange_41(ptr, options, q1))
        Unit
    }
    fun inRange(range: Inspectable?): Boolean = memScoped {
        val q0 = range?.let { query(it.ptr, guidOf(0x5b9e4e57u, 0xc072u, 0x42a0u, 0x8945af503ee54768uL)) }
        val out = alloc<UByteVar>()
        checkHresult(abiITextRange_42(ptr, q0, out.ptr))
        out.value.toInt() != 0
    }
    fun insertImage(width: Int, height: Int, ascent: Int, verticalAlign: Int, alternateText: String, value0: Inspectable?): Unit = memScoped {
        val h4 = hstringOf(alternateText)
        val q5 = value0?.let { query(it.ptr, guidOf(0x905a0fe1u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
        checkHresult(abiITextRange_43(ptr, width, height, ascent, verticalAlign, h4, q5))
        Unit
    }
    fun inStory(range: Inspectable?): Boolean = memScoped {
        val q0 = range?.let { query(it.ptr, guidOf(0x5b9e4e57u, 0xc072u, 0x42a0u, 0x8945af503ee54768uL)) }
        val out = alloc<UByteVar>()
        checkHresult(abiITextRange_44(ptr, q0, out.ptr))
        out.value.toInt() != 0
    }
    fun isEqual(range: Inspectable?): Boolean = memScoped {
        val q0 = range?.let { query(it.ptr, guidOf(0x5b9e4e57u, 0xc072u, 0x42a0u, 0x8945af503ee54768uL)) }
        val out = alloc<UByteVar>()
        checkHresult(abiITextRange_45(ptr, q0, out.ptr))
        out.value.toInt() != 0
    }
    fun move(unit: Int, count: Int): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiITextRange_46(ptr, unit, count, out.ptr))
        out.value
    }
    fun moveEnd(unit: Int, count: Int): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiITextRange_47(ptr, unit, count, out.ptr))
        out.value
    }
    fun moveStart(unit: Int, count: Int): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiITextRange_48(ptr, unit, count, out.ptr))
        out.value
    }
    fun paste(format: Int): Unit = memScoped {
        checkHresult(abiITextRange_49(ptr, format))
        Unit
    }
    fun scrollIntoView(value0: UInt): Unit = memScoped {
        checkHresult(abiITextRange_50(ptr, value0))
        Unit
    }
    fun matchSelection(): Unit = memScoped {
        checkHresult(abiITextRange_51(ptr))
        Unit
    }
    fun setIndex(unit: Int, index: Int, extend: Boolean): Unit = memScoped {
        checkHresult(abiITextRange_52(ptr, unit, index, (if (extend) 1 else 0).toUByte()))
        Unit
    }
    fun setPoint(point: windows.foundation.Point, options: UInt, extend: Boolean): Unit = memScoped {
        val s0 = allocArray<LongVar>(1)
        point.write(s0)
        checkHresult(abiITextRange_53(ptr, byValue(s0, 8L), options, (if (extend) 1 else 0).toUByte()))
        Unit
    }
    fun setRange(startPosition: Int, endPosition: Int): Unit = memScoped {
        checkHresult(abiITextRange_54(ptr, startPosition, endPosition))
        Unit
    }
    fun setText(options: UInt, value0: String): Unit = memScoped {
        val h1 = hstringOf(value0)
        checkHresult(abiITextRange_55(ptr, options, h1))
        Unit
    }
    fun setTextViaStream(options: UInt, value0: Inspectable?): Unit = memScoped {
        val q1 = value0?.let { query(it.ptr, guidOf(0x905a0fe1u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
        checkHresult(abiITextRange_56(ptr, options, q1))
        Unit
    }
    fun startOf(unit: Int, extend: Boolean): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiITextRange_57(ptr, unit, (if (extend) 1 else 0).toUByte(), out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5b9e4e57u, 0xc072u, 0x42a0u, 0x8945af503ee54768uL)
    }
}

object SelectionOptions {
    const val StartActive: Int = 1
    const val AtEndOfLine: Int = 2
    const val Overtype: Int = 4
    const val Active: Int = 8
    const val Replace: Int = 16
}

object SelectionType {
    const val None: Int = 0
    const val InsertionPoint: Int = 1
    const val Normal: Int = 2
    const val InlineShape: Int = 7
    const val Shape: Int = 8
}

object TabAlignment {
    const val Left: Int = 0
    const val Center: Int = 1
    const val Right: Int = 2
    const val Decimal: Int = 3
    const val Bar: Int = 4
}

object TabLeader {
    const val Spaces: Int = 0
    const val Dots: Int = 1
    const val Dashes: Int = 2
    const val Lines: Int = 3
    const val ThickLines: Int = 4
    const val Equals: Int = 5
}

private fun abiITextConstantsStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextConstantsStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextConstantsStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextConstantsStatics_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextConstantsStatics_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextConstantsStatics_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextConstantsStatics_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextConstantsStatics_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class TextConstants(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val autoColor: windows.ui.Color get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiITextConstantsStatics_6(factory("Windows.UI.Text.TextConstants", guidOf(0x779e7c33u, 0x189du, 0x4bfau, 0x97c810db135d976euL)), out))
            windows.ui.Color.read(out)
        }
    
        val minUnitCount: Int get() = memScoped {
            val out = alloc<IntVar>()
            checkHresult(abiITextConstantsStatics_7(factory("Windows.UI.Text.TextConstants", guidOf(0x779e7c33u, 0x189du, 0x4bfau, 0x97c810db135d976euL)), out.ptr))
            out.value
        }
    
        val maxUnitCount: Int get() = memScoped {
            val out = alloc<IntVar>()
            checkHresult(abiITextConstantsStatics_8(factory("Windows.UI.Text.TextConstants", guidOf(0x779e7c33u, 0x189du, 0x4bfau, 0x97c810db135d976euL)), out.ptr))
            out.value
        }
    
        val undefinedColor: windows.ui.Color get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiITextConstantsStatics_9(factory("Windows.UI.Text.TextConstants", guidOf(0x779e7c33u, 0x189du, 0x4bfau, 0x97c810db135d976euL)), out))
            windows.ui.Color.read(out)
        }
    
        val undefinedFloatValue: Float get() = memScoped {
            val out = alloc<FloatVar>()
            checkHresult(abiITextConstantsStatics_10(factory("Windows.UI.Text.TextConstants", guidOf(0x779e7c33u, 0x189du, 0x4bfau, 0x97c810db135d976euL)), out.ptr))
            out.value
        }
    
        val undefinedInt32Value: Int get() = memScoped {
            val out = alloc<IntVar>()
            checkHresult(abiITextConstantsStatics_11(factory("Windows.UI.Text.TextConstants", guidOf(0x779e7c33u, 0x189du, 0x4bfau, 0x97c810db135d976euL)), out.ptr))
            out.value
        }
    
        val undefinedFontStretch: Int get() = memScoped {
            val out = alloc<IntVar>()
            checkHresult(abiITextConstantsStatics_12(factory("Windows.UI.Text.TextConstants", guidOf(0x779e7c33u, 0x189du, 0x4bfau, 0x97c810db135d976euL)), out.ptr))
            out.value
        }
    
        val undefinedFontStyle: Int get() = memScoped {
            val out = alloc<IntVar>()
            checkHresult(abiITextConstantsStatics_13(factory("Windows.UI.Text.TextConstants", guidOf(0x779e7c33u, 0x189du, 0x4bfau, 0x97c810db135d976euL)), out.ptr))
            out.value
        }
    
    }
}

object TextDecorations {
    const val None: Int = 0
    const val Underline: Int = 1
    const val Strikethrough: Int = 2
}

object TextGetOptions {
    const val None: Int = 0
    const val AdjustCrlf: Int = 1
    const val UseCrlf: Int = 2
    const val UseObjectText: Int = 4
    const val AllowFinalEop: Int = 8
    const val NoHidden: Int = 32
    const val IncludeNumbering: Int = 64
    const val FormatRtf: Int = 8192
    const val UseLf: Int = 16777216
}

object TextRangeUnit {
    const val Character: Int = 0
    const val Word: Int = 1
    const val Sentence: Int = 2
    const val Paragraph: Int = 3
    const val Line: Int = 4
    const val Story: Int = 5
    const val Screen: Int = 6
    const val Section: Int = 7
    const val Window: Int = 8
    const val CharacterFormat: Int = 9
    const val ParagraphFormat: Int = 10
    const val Object: Int = 11
    const val HardParagraph: Int = 12
    const val Cluster: Int = 13
    const val Bold: Int = 14
    const val Italic: Int = 15
    const val Underline: Int = 16
    const val Strikethrough: Int = 17
    const val ProtectedText: Int = 18
    const val Link: Int = 19
    const val SmallCaps: Int = 20
    const val AllCaps: Int = 21
    const val Hidden: Int = 22
    const val Outline: Int = 23
    const val Shadow: Int = 24
    const val Imprint: Int = 25
    const val Disabled: Int = 26
    const val Revised: Int = 27
    const val Subscript: Int = 28
    const val Superscript: Int = 29
    const val FontBound: Int = 30
    const val LinkProtected: Int = 31
    const val ContentLink: Int = 32
}

object TextScript {
    const val Undefined: Int = 0
    const val Ansi: Int = 1
    const val EastEurope: Int = 2
    const val Cyrillic: Int = 3
    const val Greek: Int = 4
    const val Turkish: Int = 5
    const val Hebrew: Int = 6
    const val Arabic: Int = 7
    const val Baltic: Int = 8
    const val Vietnamese: Int = 9
    const val Default: Int = 10
    const val Symbol: Int = 11
    const val Thai: Int = 12
    const val ShiftJis: Int = 13
    const val GB2312: Int = 14
    const val Hangul: Int = 15
    const val Big5: Int = 16
    const val PC437: Int = 17
    const val Oem: Int = 18
    const val Mac: Int = 19
    const val Armenian: Int = 20
    const val Syriac: Int = 21
    const val Thaana: Int = 22
    const val Devanagari: Int = 23
    const val Bengali: Int = 24
    const val Gurmukhi: Int = 25
    const val Gujarati: Int = 26
    const val Oriya: Int = 27
    const val Tamil: Int = 28
    const val Telugu: Int = 29
    const val Kannada: Int = 30
    const val Malayalam: Int = 31
    const val Sinhala: Int = 32
    const val Lao: Int = 33
    const val Tibetan: Int = 34
    const val Myanmar: Int = 35
    const val Georgian: Int = 36
    const val Jamo: Int = 37
    const val Ethiopic: Int = 38
    const val Cherokee: Int = 39
    const val Aboriginal: Int = 40
    const val Ogham: Int = 41
    const val Runic: Int = 42
    const val Khmer: Int = 43
    const val Mongolian: Int = 44
    const val Braille: Int = 45
    const val Yi: Int = 46
    const val Limbu: Int = 47
    const val TaiLe: Int = 48
    const val NewTaiLue: Int = 49
    const val SylotiNagri: Int = 50
    const val Kharoshthi: Int = 51
    const val Kayahli: Int = 52
    const val UnicodeSymbol: Int = 53
    const val Emoji: Int = 54
    const val Glagolitic: Int = 55
    const val Lisu: Int = 56
    const val Vai: Int = 57
    const val NKo: Int = 58
    const val Osmanya: Int = 59
    const val PhagsPa: Int = 60
    const val Gothic: Int = 61
    const val Deseret: Int = 62
    const val Tifinagh: Int = 63
}

object TextSetOptions {
    const val None: Int = 0
    const val UnicodeBidi: Int = 1
    const val Unlink: Int = 8
    const val Unhide: Int = 16
    const val CheckTextLimit: Int = 32
    const val FormatRtf: Int = 8192
    const val ApplyRtfDocumentDefaults: Int = 16384
}

object UnderlineType {
    const val Undefined: Int = 0
    const val None: Int = 1
    const val Single: Int = 2
    const val Words: Int = 3
    const val Double: Int = 4
    const val Dotted: Int = 5
    const val Dash: Int = 6
    const val DashDot: Int = 7
    const val DashDotDot: Int = 8
    const val Wave: Int = 9
    const val Thick: Int = 10
    const val Thin: Int = 11
    const val DoubleWave: Int = 12
    const val HeavyWave: Int = 13
    const val LongDash: Int = 14
    const val ThickDash: Int = 15
    const val ThickDashDot: Int = 16
    const val ThickDashDotDot: Int = 17
    const val ThickDotted: Int = 18
    const val ThickLongDash: Int = 19
}

object VerticalCharacterAlignment {
    const val Top: Int = 0
    const val Baseline: Int = 1
    const val Bottom: Int = 2
}

