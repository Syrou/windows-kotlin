@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.graphics.directwrite

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(1)

const val DWRITE_ALPHA_MAX: UInt = 0xffu

const val FACILITY_DWRITE: UInt = 0x898u

const val DWRITE_ERR_BASE: UInt = 0x5000u

const val DWRITE_E_REMOTEFONT: Int = -2003283955

const val DWRITE_E_DOWNLOADCANCELLED: Int = -2003283954

const val DWRITE_E_DOWNLOADFAILED: Int = -2003283953

const val DWRITE_E_TOOMANYDOWNLOADS: Int = -2003283952

const val DWRITE_STANDARD_FONT_AXIS_COUNT: UInt = 0x5u

const val DWRITE_NO_PALETTE_INDEX: UInt = 0xffffu

fun DWriteCreateFactory(factoryType: Int, iid: CPointer<*>?, factory: CPointer<*>?): Int = proc(procs, 0, "DWrite.dll", "DWriteCreateFactory").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(factoryType, address(iid), address(factory))

fun DWriteCreateFactory(factoryType: Int, iid: CValuesRef<*>?, factory: CValuesRef<*>?): Int = memScoped { DWriteCreateFactory(factoryType, iid?.getPointer(this), factory?.getPointer(this)) }

typealias DWRITE_AUTOMATIC_FONT_AXES = Int

const val DWRITE_AUTOMATIC_FONT_AXES_NONE: Int = 0

const val DWRITE_AUTOMATIC_FONT_AXES_OPTICAL_SIZE: Int = 1

typealias DWRITE_BASELINE = Int

const val DWRITE_BASELINE_DEFAULT: Int = 0

const val DWRITE_BASELINE_ROMAN: Int = 1

const val DWRITE_BASELINE_CENTRAL: Int = 2

const val DWRITE_BASELINE_MATH: Int = 3

const val DWRITE_BASELINE_HANGING: Int = 4

const val DWRITE_BASELINE_IDEOGRAPHIC_BOTTOM: Int = 5

const val DWRITE_BASELINE_IDEOGRAPHIC_TOP: Int = 6

const val DWRITE_BASELINE_MINIMUM: Int = 7

const val DWRITE_BASELINE_MAXIMUM: Int = 8

class DWRITE_BITMAP_DATA_BGRA32(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var width: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var height: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var pixels: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

typealias DWRITE_BREAK_CONDITION = Int

const val DWRITE_BREAK_CONDITION_NEUTRAL: Int = 0

const val DWRITE_BREAK_CONDITION_CAN_BREAK: Int = 1

const val DWRITE_BREAK_CONDITION_MAY_NOT_BREAK: Int = 2

const val DWRITE_BREAK_CONDITION_MUST_BREAK: Int = 3

class DWRITE_CARET_METRICS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(6, 2)

    var slopeRise: Short
        get() = memberAt<ShortVar>(0L).value
        set(value) {
            memberAt<ShortVar>(0L).value = value
        }
    var slopeRun: Short
        get() = memberAt<ShortVar>(2L).value
        set(value) {
            memberAt<ShortVar>(2L).value = value
        }
    var offset: Short
        get() = memberAt<ShortVar>(4L).value
        set(value) {
            memberAt<ShortVar>(4L).value = value
        }
}

class DWRITE_CLUSTER_METRICS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var width: Float
        get() = memberAt<FloatVar>(0L).value
        set(value) {
            memberAt<FloatVar>(0L).value = value
        }
    var length: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    var _bitfield: UShort
        get() = memberAt<UShortVar>(6L).value
        set(value) {
            memberAt<UShortVar>(6L).value = value
        }
}

typealias DWRITE_COLOR_COMPOSITE_MODE = Int

const val DWRITE_COLOR_COMPOSITE_CLEAR: Int = 0

const val DWRITE_COLOR_COMPOSITE_SRC: Int = 1

const val DWRITE_COLOR_COMPOSITE_DEST: Int = 2

const val DWRITE_COLOR_COMPOSITE_SRC_OVER: Int = 3

const val DWRITE_COLOR_COMPOSITE_DEST_OVER: Int = 4

const val DWRITE_COLOR_COMPOSITE_SRC_IN: Int = 5

const val DWRITE_COLOR_COMPOSITE_DEST_IN: Int = 6

const val DWRITE_COLOR_COMPOSITE_SRC_OUT: Int = 7

const val DWRITE_COLOR_COMPOSITE_DEST_OUT: Int = 8

const val DWRITE_COLOR_COMPOSITE_SRC_ATOP: Int = 9

const val DWRITE_COLOR_COMPOSITE_DEST_ATOP: Int = 10

const val DWRITE_COLOR_COMPOSITE_XOR: Int = 11

const val DWRITE_COLOR_COMPOSITE_PLUS: Int = 12

const val DWRITE_COLOR_COMPOSITE_SCREEN: Int = 13

const val DWRITE_COLOR_COMPOSITE_OVERLAY: Int = 14

const val DWRITE_COLOR_COMPOSITE_DARKEN: Int = 15

const val DWRITE_COLOR_COMPOSITE_LIGHTEN: Int = 16

const val DWRITE_COLOR_COMPOSITE_COLOR_DODGE: Int = 17

const val DWRITE_COLOR_COMPOSITE_COLOR_BURN: Int = 18

const val DWRITE_COLOR_COMPOSITE_HARD_LIGHT: Int = 19

const val DWRITE_COLOR_COMPOSITE_SOFT_LIGHT: Int = 20

const val DWRITE_COLOR_COMPOSITE_DIFFERENCE: Int = 21

const val DWRITE_COLOR_COMPOSITE_EXCLUSION: Int = 22

const val DWRITE_COLOR_COMPOSITE_MULTIPLY: Int = 23

const val DWRITE_COLOR_COMPOSITE_HSL_HUE: Int = 24

const val DWRITE_COLOR_COMPOSITE_HSL_SATURATION: Int = 25

const val DWRITE_COLOR_COMPOSITE_HSL_COLOR: Int = 26

const val DWRITE_COLOR_COMPOSITE_HSL_LUMINOSITY: Int = 27

class DWRITE_COLOR_F(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var r: Float
        get() = memberAt<FloatVar>(0L).value
        set(value) {
            memberAt<FloatVar>(0L).value = value
        }
    var g: Float
        get() = memberAt<FloatVar>(4L).value
        set(value) {
            memberAt<FloatVar>(4L).value = value
        }
    var b: Float
        get() = memberAt<FloatVar>(8L).value
        set(value) {
            memberAt<FloatVar>(8L).value = value
        }
    var a: Float
        get() = memberAt<FloatVar>(12L).value
        set(value) {
            memberAt<FloatVar>(12L).value = value
        }
}

class DWRITE_COLOR_GLYPH_RUN(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(88, 8)

    val glyphRun: DWRITE_GLYPH_RUN get() = memberAt(0L)
    var glyphRunDescription: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var baselineOriginX: Float
        get() = memberAt<FloatVar>(56L).value
        set(value) {
            memberAt<FloatVar>(56L).value = value
        }
    var baselineOriginY: Float
        get() = memberAt<FloatVar>(60L).value
        set(value) {
            memberAt<FloatVar>(60L).value = value
        }
    val runColor: DWRITE_COLOR_F get() = memberAt(64L)
    var paletteIndex: UShort
        get() = memberAt<UShortVar>(80L).value
        set(value) {
            memberAt<UShortVar>(80L).value = value
        }
}

class DWRITE_COLOR_GLYPH_RUN1(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(96, 8)

    val Base: DWRITE_COLOR_GLYPH_RUN get() = memberAt(0L)
    var glyphImageFormat: Int
        get() = memberAt<IntVar>(88L).value
        set(value) {
            memberAt<IntVar>(88L).value = value
        }
    var measuringMode: Int
        get() = memberAt<IntVar>(92L).value
        set(value) {
            memberAt<IntVar>(92L).value = value
        }
}

typealias DWRITE_CONTAINER_TYPE = Int

const val DWRITE_CONTAINER_TYPE_UNKNOWN: Int = 0

const val DWRITE_CONTAINER_TYPE_WOFF: Int = 1

const val DWRITE_CONTAINER_TYPE_WOFF2: Int = 2

typealias DWRITE_FACTORY_TYPE = Int

const val DWRITE_FACTORY_TYPE_SHARED: Int = 0

const val DWRITE_FACTORY_TYPE_ISOLATED: Int = 1

class DWRITE_FILE_FRAGMENT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var fileOffset: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var fragmentSize: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
}

typealias DWRITE_FLOW_DIRECTION = Int

const val DWRITE_FLOW_DIRECTION_TOP_TO_BOTTOM: Int = 0

const val DWRITE_FLOW_DIRECTION_BOTTOM_TO_TOP: Int = 1

const val DWRITE_FLOW_DIRECTION_LEFT_TO_RIGHT: Int = 2

const val DWRITE_FLOW_DIRECTION_RIGHT_TO_LEFT: Int = 3

typealias DWRITE_FONT_AXIS_ATTRIBUTES = Int

const val DWRITE_FONT_AXIS_ATTRIBUTES_NONE: Int = 0

const val DWRITE_FONT_AXIS_ATTRIBUTES_VARIABLE: Int = 1

const val DWRITE_FONT_AXIS_ATTRIBUTES_HIDDEN: Int = 2

class DWRITE_FONT_AXIS_RANGE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var axisTag: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var minValue: Float
        get() = memberAt<FloatVar>(4L).value
        set(value) {
            memberAt<FloatVar>(4L).value = value
        }
    var maxValue: Float
        get() = memberAt<FloatVar>(8L).value
        set(value) {
            memberAt<FloatVar>(8L).value = value
        }
}

typealias DWRITE_FONT_AXIS_TAG = UInt

const val DWRITE_FONT_AXIS_TAG_WEIGHT: UInt = 0x74686777u

const val DWRITE_FONT_AXIS_TAG_WIDTH: UInt = 0x68746477u

const val DWRITE_FONT_AXIS_TAG_SLANT: UInt = 0x746e6c73u

const val DWRITE_FONT_AXIS_TAG_OPTICAL_SIZE: UInt = 0x7a73706fu

const val DWRITE_FONT_AXIS_TAG_ITALIC: UInt = 0x6c617469u

class DWRITE_FONT_AXIS_VALUE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var axisTag: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var value: Float
        get() = memberAt<FloatVar>(4L).value
        set(value) {
            memberAt<FloatVar>(4L).value = value
        }
}

typealias DWRITE_FONT_FACE_TYPE = Int

const val DWRITE_FONT_FACE_TYPE_CFF: Int = 0

const val DWRITE_FONT_FACE_TYPE_TRUETYPE: Int = 1

const val DWRITE_FONT_FACE_TYPE_OPENTYPE_COLLECTION: Int = 2

const val DWRITE_FONT_FACE_TYPE_TYPE1: Int = 3

const val DWRITE_FONT_FACE_TYPE_VECTOR: Int = 4

const val DWRITE_FONT_FACE_TYPE_BITMAP: Int = 5

const val DWRITE_FONT_FACE_TYPE_UNKNOWN: Int = 6

const val DWRITE_FONT_FACE_TYPE_RAW_CFF: Int = 7

const val DWRITE_FONT_FACE_TYPE_TRUETYPE_COLLECTION: Int = 2

typealias DWRITE_FONT_FAMILY_MODEL = Int

const val DWRITE_FONT_FAMILY_MODEL_TYPOGRAPHIC: Int = 0

const val DWRITE_FONT_FAMILY_MODEL_WEIGHT_STRETCH_STYLE: Int = 1

class DWRITE_FONT_FEATURE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var nameTag: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var parameter: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

typealias DWRITE_FONT_FEATURE_TAG = UInt

const val DWRITE_FONT_FEATURE_TAG_ALTERNATIVE_FRACTIONS: UInt = 0x63726661u

const val DWRITE_FONT_FEATURE_TAG_PETITE_CAPITALS_FROM_CAPITALS: UInt = 0x63703263u

const val DWRITE_FONT_FEATURE_TAG_SMALL_CAPITALS_FROM_CAPITALS: UInt = 0x63733263u

const val DWRITE_FONT_FEATURE_TAG_CONTEXTUAL_ALTERNATES: UInt = 0x746c6163u

const val DWRITE_FONT_FEATURE_TAG_CASE_SENSITIVE_FORMS: UInt = 0x65736163u

const val DWRITE_FONT_FEATURE_TAG_GLYPH_COMPOSITION_DECOMPOSITION: UInt = 0x706d6363u

const val DWRITE_FONT_FEATURE_TAG_CONTEXTUAL_LIGATURES: UInt = 0x67696c63u

const val DWRITE_FONT_FEATURE_TAG_CAPITAL_SPACING: UInt = 0x70737063u

const val DWRITE_FONT_FEATURE_TAG_CONTEXTUAL_SWASH: UInt = 0x68777363u

const val DWRITE_FONT_FEATURE_TAG_CURSIVE_POSITIONING: UInt = 0x73727563u

const val DWRITE_FONT_FEATURE_TAG_DEFAULT: UInt = 0x746c6664u

const val DWRITE_FONT_FEATURE_TAG_DISCRETIONARY_LIGATURES: UInt = 0x67696c64u

const val DWRITE_FONT_FEATURE_TAG_EXPERT_FORMS: UInt = 0x74707865u

const val DWRITE_FONT_FEATURE_TAG_FRACTIONS: UInt = 0x63617266u

const val DWRITE_FONT_FEATURE_TAG_FULL_WIDTH: UInt = 0x64697766u

const val DWRITE_FONT_FEATURE_TAG_HALF_FORMS: UInt = 0x666c6168u

const val DWRITE_FONT_FEATURE_TAG_HALANT_FORMS: UInt = 0x6e6c6168u

const val DWRITE_FONT_FEATURE_TAG_ALTERNATE_HALF_WIDTH: UInt = 0x746c6168u

const val DWRITE_FONT_FEATURE_TAG_HISTORICAL_FORMS: UInt = 0x74736968u

const val DWRITE_FONT_FEATURE_TAG_HORIZONTAL_KANA_ALTERNATES: UInt = 0x616e6b68u

const val DWRITE_FONT_FEATURE_TAG_HISTORICAL_LIGATURES: UInt = 0x67696c68u

const val DWRITE_FONT_FEATURE_TAG_HALF_WIDTH: UInt = 0x64697768u

const val DWRITE_FONT_FEATURE_TAG_HOJO_KANJI_FORMS: UInt = 0x6f6a6f68u

const val DWRITE_FONT_FEATURE_TAG_JIS04_FORMS: UInt = 0x3430706au

const val DWRITE_FONT_FEATURE_TAG_JIS78_FORMS: UInt = 0x3837706au

const val DWRITE_FONT_FEATURE_TAG_JIS83_FORMS: UInt = 0x3338706au

const val DWRITE_FONT_FEATURE_TAG_JIS90_FORMS: UInt = 0x3039706au

const val DWRITE_FONT_FEATURE_TAG_KERNING: UInt = 0x6e72656bu

const val DWRITE_FONT_FEATURE_TAG_STANDARD_LIGATURES: UInt = 0x6167696cu

const val DWRITE_FONT_FEATURE_TAG_LINING_FIGURES: UInt = 0x6d756e6cu

const val DWRITE_FONT_FEATURE_TAG_LOCALIZED_FORMS: UInt = 0x6c636f6cu

const val DWRITE_FONT_FEATURE_TAG_MARK_POSITIONING: UInt = 0x6b72616du

const val DWRITE_FONT_FEATURE_TAG_MATHEMATICAL_GREEK: UInt = 0x6b72676du

const val DWRITE_FONT_FEATURE_TAG_MARK_TO_MARK_POSITIONING: UInt = 0x6b6d6b6du

const val DWRITE_FONT_FEATURE_TAG_ALTERNATE_ANNOTATION_FORMS: UInt = 0x746c616eu

const val DWRITE_FONT_FEATURE_TAG_NLC_KANJI_FORMS: UInt = 0x6b636c6eu

const val DWRITE_FONT_FEATURE_TAG_OLD_STYLE_FIGURES: UInt = 0x6d756e6fu

const val DWRITE_FONT_FEATURE_TAG_ORDINALS: UInt = 0x6e64726fu

const val DWRITE_FONT_FEATURE_TAG_PROPORTIONAL_ALTERNATE_WIDTH: UInt = 0x746c6170u

const val DWRITE_FONT_FEATURE_TAG_PETITE_CAPITALS: UInt = 0x70616370u

const val DWRITE_FONT_FEATURE_TAG_PROPORTIONAL_FIGURES: UInt = 0x6d756e70u

const val DWRITE_FONT_FEATURE_TAG_PROPORTIONAL_WIDTHS: UInt = 0x64697770u

const val DWRITE_FONT_FEATURE_TAG_QUARTER_WIDTHS: UInt = 0x64697771u

const val DWRITE_FONT_FEATURE_TAG_REQUIRED_LIGATURES: UInt = 0x67696c72u

const val DWRITE_FONT_FEATURE_TAG_RUBY_NOTATION_FORMS: UInt = 0x79627572u

const val DWRITE_FONT_FEATURE_TAG_STYLISTIC_ALTERNATES: UInt = 0x746c6173u

const val DWRITE_FONT_FEATURE_TAG_SCIENTIFIC_INFERIORS: UInt = 0x666e6973u

const val DWRITE_FONT_FEATURE_TAG_SMALL_CAPITALS: UInt = 0x70636d73u

const val DWRITE_FONT_FEATURE_TAG_SIMPLIFIED_FORMS: UInt = 0x6c706d73u

const val DWRITE_FONT_FEATURE_TAG_STYLISTIC_SET_1: UInt = 0x31307373u

const val DWRITE_FONT_FEATURE_TAG_STYLISTIC_SET_2: UInt = 0x32307373u

const val DWRITE_FONT_FEATURE_TAG_STYLISTIC_SET_3: UInt = 0x33307373u

const val DWRITE_FONT_FEATURE_TAG_STYLISTIC_SET_4: UInt = 0x34307373u

const val DWRITE_FONT_FEATURE_TAG_STYLISTIC_SET_5: UInt = 0x35307373u

const val DWRITE_FONT_FEATURE_TAG_STYLISTIC_SET_6: UInt = 0x36307373u

const val DWRITE_FONT_FEATURE_TAG_STYLISTIC_SET_7: UInt = 0x37307373u

const val DWRITE_FONT_FEATURE_TAG_STYLISTIC_SET_8: UInt = 0x38307373u

const val DWRITE_FONT_FEATURE_TAG_STYLISTIC_SET_9: UInt = 0x39307373u

const val DWRITE_FONT_FEATURE_TAG_STYLISTIC_SET_10: UInt = 0x30317373u

const val DWRITE_FONT_FEATURE_TAG_STYLISTIC_SET_11: UInt = 0x31317373u

const val DWRITE_FONT_FEATURE_TAG_STYLISTIC_SET_12: UInt = 0x32317373u

const val DWRITE_FONT_FEATURE_TAG_STYLISTIC_SET_13: UInt = 0x33317373u

const val DWRITE_FONT_FEATURE_TAG_STYLISTIC_SET_14: UInt = 0x34317373u

const val DWRITE_FONT_FEATURE_TAG_STYLISTIC_SET_15: UInt = 0x35317373u

const val DWRITE_FONT_FEATURE_TAG_STYLISTIC_SET_16: UInt = 0x36317373u

const val DWRITE_FONT_FEATURE_TAG_STYLISTIC_SET_17: UInt = 0x37317373u

const val DWRITE_FONT_FEATURE_TAG_STYLISTIC_SET_18: UInt = 0x38317373u

const val DWRITE_FONT_FEATURE_TAG_STYLISTIC_SET_19: UInt = 0x39317373u

const val DWRITE_FONT_FEATURE_TAG_STYLISTIC_SET_20: UInt = 0x30327373u

const val DWRITE_FONT_FEATURE_TAG_SUBSCRIPT: UInt = 0x73627573u

const val DWRITE_FONT_FEATURE_TAG_SUPERSCRIPT: UInt = 0x73707573u

const val DWRITE_FONT_FEATURE_TAG_SWASH: UInt = 0x68737773u

const val DWRITE_FONT_FEATURE_TAG_TITLING: UInt = 0x6c746974u

const val DWRITE_FONT_FEATURE_TAG_TRADITIONAL_NAME_FORMS: UInt = 0x6d616e74u

const val DWRITE_FONT_FEATURE_TAG_TABULAR_FIGURES: UInt = 0x6d756e74u

const val DWRITE_FONT_FEATURE_TAG_TRADITIONAL_FORMS: UInt = 0x64617274u

const val DWRITE_FONT_FEATURE_TAG_THIRD_WIDTHS: UInt = 0x64697774u

const val DWRITE_FONT_FEATURE_TAG_UNICASE: UInt = 0x63696e75u

const val DWRITE_FONT_FEATURE_TAG_VERTICAL_WRITING: UInt = 0x74726576u

const val DWRITE_FONT_FEATURE_TAG_VERTICAL_ALTERNATES_AND_ROTATION: UInt = 0x32747276u

const val DWRITE_FONT_FEATURE_TAG_SLASHED_ZERO: UInt = 0x6f72657au

typealias DWRITE_FONT_FILE_TYPE = Int

const val DWRITE_FONT_FILE_TYPE_UNKNOWN: Int = 0

const val DWRITE_FONT_FILE_TYPE_CFF: Int = 1

const val DWRITE_FONT_FILE_TYPE_TRUETYPE: Int = 2

const val DWRITE_FONT_FILE_TYPE_OPENTYPE_COLLECTION: Int = 3

const val DWRITE_FONT_FILE_TYPE_TYPE1_PFM: Int = 4

const val DWRITE_FONT_FILE_TYPE_TYPE1_PFB: Int = 5

const val DWRITE_FONT_FILE_TYPE_VECTOR: Int = 6

const val DWRITE_FONT_FILE_TYPE_BITMAP: Int = 7

const val DWRITE_FONT_FILE_TYPE_TRUETYPE_COLLECTION: Int = 3

typealias DWRITE_FONT_LINE_GAP_USAGE = Int

const val DWRITE_FONT_LINE_GAP_USAGE_DEFAULT: Int = 0

const val DWRITE_FONT_LINE_GAP_USAGE_DISABLED: Int = 1

const val DWRITE_FONT_LINE_GAP_USAGE_ENABLED: Int = 2

class DWRITE_FONT_METRICS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 2)

    var designUnitsPerEm: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var ascent: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var descent: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    var lineGap: Short
        get() = memberAt<ShortVar>(6L).value
        set(value) {
            memberAt<ShortVar>(6L).value = value
        }
    var capHeight: UShort
        get() = memberAt<UShortVar>(8L).value
        set(value) {
            memberAt<UShortVar>(8L).value = value
        }
    var xHeight: UShort
        get() = memberAt<UShortVar>(10L).value
        set(value) {
            memberAt<UShortVar>(10L).value = value
        }
    var underlinePosition: Short
        get() = memberAt<ShortVar>(12L).value
        set(value) {
            memberAt<ShortVar>(12L).value = value
        }
    var underlineThickness: UShort
        get() = memberAt<UShortVar>(14L).value
        set(value) {
            memberAt<UShortVar>(14L).value = value
        }
    var strikethroughPosition: Short
        get() = memberAt<ShortVar>(16L).value
        set(value) {
            memberAt<ShortVar>(16L).value = value
        }
    var strikethroughThickness: UShort
        get() = memberAt<UShortVar>(18L).value
        set(value) {
            memberAt<UShortVar>(18L).value = value
        }
}

class DWRITE_FONT_METRICS1(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 4)

    val Base: DWRITE_FONT_METRICS get() = memberAt(0L)
    var glyphBoxLeft: Short
        get() = memberAt<ShortVar>(20L).value
        set(value) {
            memberAt<ShortVar>(20L).value = value
        }
    var glyphBoxTop: Short
        get() = memberAt<ShortVar>(22L).value
        set(value) {
            memberAt<ShortVar>(22L).value = value
        }
    var glyphBoxRight: Short
        get() = memberAt<ShortVar>(24L).value
        set(value) {
            memberAt<ShortVar>(24L).value = value
        }
    var glyphBoxBottom: Short
        get() = memberAt<ShortVar>(26L).value
        set(value) {
            memberAt<ShortVar>(26L).value = value
        }
    var subscriptPositionX: Short
        get() = memberAt<ShortVar>(28L).value
        set(value) {
            memberAt<ShortVar>(28L).value = value
        }
    var subscriptPositionY: Short
        get() = memberAt<ShortVar>(30L).value
        set(value) {
            memberAt<ShortVar>(30L).value = value
        }
    var subscriptSizeX: Short
        get() = memberAt<ShortVar>(32L).value
        set(value) {
            memberAt<ShortVar>(32L).value = value
        }
    var subscriptSizeY: Short
        get() = memberAt<ShortVar>(34L).value
        set(value) {
            memberAt<ShortVar>(34L).value = value
        }
    var superscriptPositionX: Short
        get() = memberAt<ShortVar>(36L).value
        set(value) {
            memberAt<ShortVar>(36L).value = value
        }
    var superscriptPositionY: Short
        get() = memberAt<ShortVar>(38L).value
        set(value) {
            memberAt<ShortVar>(38L).value = value
        }
    var superscriptSizeX: Short
        get() = memberAt<ShortVar>(40L).value
        set(value) {
            memberAt<ShortVar>(40L).value = value
        }
    var superscriptSizeY: Short
        get() = memberAt<ShortVar>(42L).value
        set(value) {
            memberAt<ShortVar>(42L).value = value
        }
    var hasTypographicMetrics: Int
        get() = memberAt<IntVar>(44L).value
        set(value) {
            memberAt<IntVar>(44L).value = value
        }
}

class DWRITE_FONT_PROPERTY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var propertyId: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var propertyValue: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var localeName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

typealias DWRITE_FONT_PROPERTY_ID = Int

const val DWRITE_FONT_PROPERTY_ID_NONE: Int = 0

const val DWRITE_FONT_PROPERTY_ID_WEIGHT_STRETCH_STYLE_FAMILY_NAME: Int = 1

const val DWRITE_FONT_PROPERTY_ID_TYPOGRAPHIC_FAMILY_NAME: Int = 2

const val DWRITE_FONT_PROPERTY_ID_WEIGHT_STRETCH_STYLE_FACE_NAME: Int = 3

const val DWRITE_FONT_PROPERTY_ID_FULL_NAME: Int = 4

const val DWRITE_FONT_PROPERTY_ID_WIN32_FAMILY_NAME: Int = 5

const val DWRITE_FONT_PROPERTY_ID_POSTSCRIPT_NAME: Int = 6

const val DWRITE_FONT_PROPERTY_ID_DESIGN_SCRIPT_LANGUAGE_TAG: Int = 7

const val DWRITE_FONT_PROPERTY_ID_SUPPORTED_SCRIPT_LANGUAGE_TAG: Int = 8

const val DWRITE_FONT_PROPERTY_ID_SEMANTIC_TAG: Int = 9

const val DWRITE_FONT_PROPERTY_ID_WEIGHT: Int = 10

const val DWRITE_FONT_PROPERTY_ID_STRETCH: Int = 11

const val DWRITE_FONT_PROPERTY_ID_STYLE: Int = 12

const val DWRITE_FONT_PROPERTY_ID_TYPOGRAPHIC_FACE_NAME: Int = 13

const val DWRITE_FONT_PROPERTY_ID_TOTAL: Int = 13

const val DWRITE_FONT_PROPERTY_ID_TOTAL_RS3: Int = 14

const val DWRITE_FONT_PROPERTY_ID_PREFERRED_FAMILY_NAME: Int = 2

const val DWRITE_FONT_PROPERTY_ID_FAMILY_NAME: Int = 1

const val DWRITE_FONT_PROPERTY_ID_FACE_NAME: Int = 3

typealias DWRITE_FONT_SIMULATIONS = Int

const val DWRITE_FONT_SIMULATIONS_NONE: Int = 0

const val DWRITE_FONT_SIMULATIONS_BOLD: Int = 1

const val DWRITE_FONT_SIMULATIONS_OBLIQUE: Int = 2

typealias DWRITE_FONT_SOURCE_TYPE = Int

const val DWRITE_FONT_SOURCE_TYPE_UNKNOWN: Int = 0

const val DWRITE_FONT_SOURCE_TYPE_PER_MACHINE: Int = 1

const val DWRITE_FONT_SOURCE_TYPE_PER_USER: Int = 2

const val DWRITE_FONT_SOURCE_TYPE_APPX_PACKAGE: Int = 3

const val DWRITE_FONT_SOURCE_TYPE_REMOTE_FONT_PROVIDER: Int = 4

typealias DWRITE_FONT_STRETCH = Int

const val DWRITE_FONT_STRETCH_UNDEFINED: Int = 0

const val DWRITE_FONT_STRETCH_ULTRA_CONDENSED: Int = 1

const val DWRITE_FONT_STRETCH_EXTRA_CONDENSED: Int = 2

const val DWRITE_FONT_STRETCH_CONDENSED: Int = 3

const val DWRITE_FONT_STRETCH_SEMI_CONDENSED: Int = 4

const val DWRITE_FONT_STRETCH_NORMAL: Int = 5

const val DWRITE_FONT_STRETCH_MEDIUM: Int = 5

const val DWRITE_FONT_STRETCH_SEMI_EXPANDED: Int = 6

const val DWRITE_FONT_STRETCH_EXPANDED: Int = 7

const val DWRITE_FONT_STRETCH_EXTRA_EXPANDED: Int = 8

const val DWRITE_FONT_STRETCH_ULTRA_EXPANDED: Int = 9

typealias DWRITE_FONT_STYLE = Int

const val DWRITE_FONT_STYLE_NORMAL: Int = 0

const val DWRITE_FONT_STYLE_OBLIQUE: Int = 1

const val DWRITE_FONT_STYLE_ITALIC: Int = 2

typealias DWRITE_FONT_WEIGHT = Int

const val DWRITE_FONT_WEIGHT_THIN: Int = 100

const val DWRITE_FONT_WEIGHT_EXTRA_LIGHT: Int = 200

const val DWRITE_FONT_WEIGHT_ULTRA_LIGHT: Int = 200

const val DWRITE_FONT_WEIGHT_LIGHT: Int = 300

const val DWRITE_FONT_WEIGHT_SEMI_LIGHT: Int = 350

const val DWRITE_FONT_WEIGHT_NORMAL: Int = 400

const val DWRITE_FONT_WEIGHT_REGULAR: Int = 400

const val DWRITE_FONT_WEIGHT_MEDIUM: Int = 500

const val DWRITE_FONT_WEIGHT_DEMI_BOLD: Int = 600

const val DWRITE_FONT_WEIGHT_SEMI_BOLD: Int = 600

const val DWRITE_FONT_WEIGHT_BOLD: Int = 700

const val DWRITE_FONT_WEIGHT_EXTRA_BOLD: Int = 800

const val DWRITE_FONT_WEIGHT_ULTRA_BOLD: Int = 800

const val DWRITE_FONT_WEIGHT_BLACK: Int = 900

const val DWRITE_FONT_WEIGHT_HEAVY: Int = 900

const val DWRITE_FONT_WEIGHT_EXTRA_BLACK: Int = 950

const val DWRITE_FONT_WEIGHT_ULTRA_BLACK: Int = 950

class DWRITE_GLYPH_IMAGE_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    var imageData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var imageDataSize: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var uniqueDataId: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var pixelsPerEm: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    val pixelSize: windows.win32.graphics.direct2d.common.D2D_SIZE_U get() = memberAt(20L)
    val horizontalLeftOrigin: platform.windows.POINT get() = memberAt(28L)
    val horizontalRightOrigin: platform.windows.POINT get() = memberAt(36L)
    val verticalTopOrigin: platform.windows.POINT get() = memberAt(44L)
    val verticalBottomOrigin: platform.windows.POINT get() = memberAt(52L)
}

typealias DWRITE_GLYPH_IMAGE_FORMATS = Int

const val DWRITE_GLYPH_IMAGE_FORMATS_NONE: Int = 0

const val DWRITE_GLYPH_IMAGE_FORMATS_TRUETYPE: Int = 1

const val DWRITE_GLYPH_IMAGE_FORMATS_CFF: Int = 2

const val DWRITE_GLYPH_IMAGE_FORMATS_COLR: Int = 4

const val DWRITE_GLYPH_IMAGE_FORMATS_SVG: Int = 8

const val DWRITE_GLYPH_IMAGE_FORMATS_PNG: Int = 16

const val DWRITE_GLYPH_IMAGE_FORMATS_JPEG: Int = 32

const val DWRITE_GLYPH_IMAGE_FORMATS_TIFF: Int = 64

const val DWRITE_GLYPH_IMAGE_FORMATS_PREMULTIPLIED_B8G8R8A8: Int = 128

const val DWRITE_GLYPH_IMAGE_FORMATS_COLR_PAINT_TREE: Int = 256

class DWRITE_GLYPH_METRICS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(28, 4)

    var leftSideBearing: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var advanceWidth: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var rightSideBearing: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var topSideBearing: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var advanceHeight: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var bottomSideBearing: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
    var verticalOriginY: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
}

class DWRITE_GLYPH_OFFSET(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var advanceOffset: Float
        get() = memberAt<FloatVar>(0L).value
        set(value) {
            memberAt<FloatVar>(0L).value = value
        }
    var ascenderOffset: Float
        get() = memberAt<FloatVar>(4L).value
        set(value) {
            memberAt<FloatVar>(4L).value = value
        }
}

typealias DWRITE_GLYPH_ORIENTATION_ANGLE = Int

const val DWRITE_GLYPH_ORIENTATION_ANGLE_0_DEGREES: Int = 0

const val DWRITE_GLYPH_ORIENTATION_ANGLE_90_DEGREES: Int = 1

const val DWRITE_GLYPH_ORIENTATION_ANGLE_180_DEGREES: Int = 2

const val DWRITE_GLYPH_ORIENTATION_ANGLE_270_DEGREES: Int = 3

class DWRITE_GLYPH_RUN(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var fontFace: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var fontEmSize: Float
        get() = memberAt<FloatVar>(8L).value
        set(value) {
            memberAt<FloatVar>(8L).value = value
        }
    var glyphCount: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var glyphIndices: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var glyphAdvances: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var glyphOffsets: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var isSideways: Int
        get() = memberAt<IntVar>(40L).value
        set(value) {
            memberAt<IntVar>(40L).value = value
        }
    var bidiLevel: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
}

class DWRITE_GLYPH_RUN_DESCRIPTION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var localeName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var string: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var stringLength: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var clusterMap: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var textPosition: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
}

typealias DWRITE_GRID_FIT_MODE = Int

const val DWRITE_GRID_FIT_MODE_DEFAULT: Int = 0

const val DWRITE_GRID_FIT_MODE_DISABLED: Int = 1

const val DWRITE_GRID_FIT_MODE_ENABLED: Int = 2

class DWRITE_HIT_TEST_METRICS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(36, 4)

    var textPosition: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var length: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var left: Float
        get() = memberAt<FloatVar>(8L).value
        set(value) {
            memberAt<FloatVar>(8L).value = value
        }
    var top: Float
        get() = memberAt<FloatVar>(12L).value
        set(value) {
            memberAt<FloatVar>(12L).value = value
        }
    var width: Float
        get() = memberAt<FloatVar>(16L).value
        set(value) {
            memberAt<FloatVar>(16L).value = value
        }
    var height: Float
        get() = memberAt<FloatVar>(20L).value
        set(value) {
            memberAt<FloatVar>(20L).value = value
        }
    var bidiLevel: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var isText: Int
        get() = memberAt<IntVar>(28L).value
        set(value) {
            memberAt<IntVar>(28L).value = value
        }
    var isTrimmed: Int
        get() = memberAt<IntVar>(32L).value
        set(value) {
            memberAt<IntVar>(32L).value = value
        }
}

typealias DWRITE_INFORMATIONAL_STRING_ID = Int

const val DWRITE_INFORMATIONAL_STRING_NONE: Int = 0

const val DWRITE_INFORMATIONAL_STRING_COPYRIGHT_NOTICE: Int = 1

const val DWRITE_INFORMATIONAL_STRING_VERSION_STRINGS: Int = 2

const val DWRITE_INFORMATIONAL_STRING_TRADEMARK: Int = 3

const val DWRITE_INFORMATIONAL_STRING_MANUFACTURER: Int = 4

const val DWRITE_INFORMATIONAL_STRING_DESIGNER: Int = 5

const val DWRITE_INFORMATIONAL_STRING_DESIGNER_URL: Int = 6

const val DWRITE_INFORMATIONAL_STRING_DESCRIPTION: Int = 7

const val DWRITE_INFORMATIONAL_STRING_FONT_VENDOR_URL: Int = 8

const val DWRITE_INFORMATIONAL_STRING_LICENSE_DESCRIPTION: Int = 9

const val DWRITE_INFORMATIONAL_STRING_LICENSE_INFO_URL: Int = 10

const val DWRITE_INFORMATIONAL_STRING_WIN32_FAMILY_NAMES: Int = 11

const val DWRITE_INFORMATIONAL_STRING_WIN32_SUBFAMILY_NAMES: Int = 12

const val DWRITE_INFORMATIONAL_STRING_TYPOGRAPHIC_FAMILY_NAMES: Int = 13

const val DWRITE_INFORMATIONAL_STRING_TYPOGRAPHIC_SUBFAMILY_NAMES: Int = 14

const val DWRITE_INFORMATIONAL_STRING_SAMPLE_TEXT: Int = 15

const val DWRITE_INFORMATIONAL_STRING_FULL_NAME: Int = 16

const val DWRITE_INFORMATIONAL_STRING_POSTSCRIPT_NAME: Int = 17

const val DWRITE_INFORMATIONAL_STRING_POSTSCRIPT_CID_NAME: Int = 18

const val DWRITE_INFORMATIONAL_STRING_WEIGHT_STRETCH_STYLE_FAMILY_NAME: Int = 19

const val DWRITE_INFORMATIONAL_STRING_DESIGN_SCRIPT_LANGUAGE_TAG: Int = 20

const val DWRITE_INFORMATIONAL_STRING_SUPPORTED_SCRIPT_LANGUAGE_TAG: Int = 21

const val DWRITE_INFORMATIONAL_STRING_PREFERRED_FAMILY_NAMES: Int = 13

const val DWRITE_INFORMATIONAL_STRING_PREFERRED_SUBFAMILY_NAMES: Int = 14

const val DWRITE_INFORMATIONAL_STRING_WWS_FAMILY_NAME: Int = 19

class DWRITE_INLINE_OBJECT_METRICS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var width: Float
        get() = memberAt<FloatVar>(0L).value
        set(value) {
            memberAt<FloatVar>(0L).value = value
        }
    var height: Float
        get() = memberAt<FloatVar>(4L).value
        set(value) {
            memberAt<FloatVar>(4L).value = value
        }
    var baseline: Float
        get() = memberAt<FloatVar>(8L).value
        set(value) {
            memberAt<FloatVar>(8L).value = value
        }
    var supportsSideways: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
}

class DWRITE_JUSTIFICATION_OPPORTUNITY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var expansionMinimum: Float
        get() = memberAt<FloatVar>(0L).value
        set(value) {
            memberAt<FloatVar>(0L).value = value
        }
    var expansionMaximum: Float
        get() = memberAt<FloatVar>(4L).value
        set(value) {
            memberAt<FloatVar>(4L).value = value
        }
    var compressionMaximum: Float
        get() = memberAt<FloatVar>(8L).value
        set(value) {
            memberAt<FloatVar>(8L).value = value
        }
    var _bitfield: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

class DWRITE_LINE_BREAKPOINT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1, 1)

    var _bitfield: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
}

class DWRITE_LINE_METRICS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    var length: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var trailingWhitespaceLength: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var newlineLength: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var height: Float
        get() = memberAt<FloatVar>(12L).value
        set(value) {
            memberAt<FloatVar>(12L).value = value
        }
    var baseline: Float
        get() = memberAt<FloatVar>(16L).value
        set(value) {
            memberAt<FloatVar>(16L).value = value
        }
    var isTrimmed: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
}

class DWRITE_LINE_METRICS1(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 4)

    val Base: DWRITE_LINE_METRICS get() = memberAt(0L)
    var leadingBefore: Float
        get() = memberAt<FloatVar>(24L).value
        set(value) {
            memberAt<FloatVar>(24L).value = value
        }
    var leadingAfter: Float
        get() = memberAt<FloatVar>(28L).value
        set(value) {
            memberAt<FloatVar>(28L).value = value
        }
}

class DWRITE_LINE_SPACING(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    var method: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var height: Float
        get() = memberAt<FloatVar>(4L).value
        set(value) {
            memberAt<FloatVar>(4L).value = value
        }
    var baseline: Float
        get() = memberAt<FloatVar>(8L).value
        set(value) {
            memberAt<FloatVar>(8L).value = value
        }
    var leadingBefore: Float
        get() = memberAt<FloatVar>(12L).value
        set(value) {
            memberAt<FloatVar>(12L).value = value
        }
    var fontLineGapUsage: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
}

typealias DWRITE_LINE_SPACING_METHOD = Int

const val DWRITE_LINE_SPACING_METHOD_DEFAULT: Int = 0

const val DWRITE_LINE_SPACING_METHOD_UNIFORM: Int = 1

const val DWRITE_LINE_SPACING_METHOD_PROPORTIONAL: Int = 2

typealias DWRITE_LOCALITY = Int

const val DWRITE_LOCALITY_REMOTE: Int = 0

const val DWRITE_LOCALITY_PARTIAL: Int = 1

const val DWRITE_LOCALITY_LOCAL: Int = 2

class DWRITE_MATRIX(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    var m11: Float
        get() = memberAt<FloatVar>(0L).value
        set(value) {
            memberAt<FloatVar>(0L).value = value
        }
    var m12: Float
        get() = memberAt<FloatVar>(4L).value
        set(value) {
            memberAt<FloatVar>(4L).value = value
        }
    var m21: Float
        get() = memberAt<FloatVar>(8L).value
        set(value) {
            memberAt<FloatVar>(8L).value = value
        }
    var m22: Float
        get() = memberAt<FloatVar>(12L).value
        set(value) {
            memberAt<FloatVar>(12L).value = value
        }
    var dx: Float
        get() = memberAt<FloatVar>(16L).value
        set(value) {
            memberAt<FloatVar>(16L).value = value
        }
    var dy: Float
        get() = memberAt<FloatVar>(20L).value
        set(value) {
            memberAt<FloatVar>(20L).value = value
        }
}

typealias DWRITE_MEASURING_MODE = Int

const val DWRITE_MEASURING_MODE_NATURAL: Int = 0

const val DWRITE_MEASURING_MODE_GDI_CLASSIC: Int = 1

const val DWRITE_MEASURING_MODE_GDI_NATURAL: Int = 2

typealias DWRITE_NUMBER_SUBSTITUTION_METHOD = Int

const val DWRITE_NUMBER_SUBSTITUTION_METHOD_FROM_CULTURE: Int = 0

const val DWRITE_NUMBER_SUBSTITUTION_METHOD_CONTEXTUAL: Int = 1

const val DWRITE_NUMBER_SUBSTITUTION_METHOD_NONE: Int = 2

const val DWRITE_NUMBER_SUBSTITUTION_METHOD_NATIONAL: Int = 3

const val DWRITE_NUMBER_SUBSTITUTION_METHOD_TRADITIONAL: Int = 4

typealias DWRITE_OPTICAL_ALIGNMENT = Int

const val DWRITE_OPTICAL_ALIGNMENT_NONE: Int = 0

const val DWRITE_OPTICAL_ALIGNMENT_NO_SIDE_BEARINGS: Int = 1

typealias DWRITE_OUTLINE_THRESHOLD = Int

const val DWRITE_OUTLINE_THRESHOLD_ANTIALIASED: Int = 0

const val DWRITE_OUTLINE_THRESHOLD_ALIASED: Int = 1

class DWRITE_OVERHANG_METRICS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var left: Float
        get() = memberAt<FloatVar>(0L).value
        set(value) {
            memberAt<FloatVar>(0L).value = value
        }
    var top: Float
        get() = memberAt<FloatVar>(4L).value
        set(value) {
            memberAt<FloatVar>(4L).value = value
        }
    var right: Float
        get() = memberAt<FloatVar>(8L).value
        set(value) {
            memberAt<FloatVar>(8L).value = value
        }
    var bottom: Float
        get() = memberAt<FloatVar>(12L).value
        set(value) {
            memberAt<FloatVar>(12L).value = value
        }
}

typealias DWRITE_PAINT_ATTRIBUTES = Int

const val DWRITE_PAINT_ATTRIBUTES_NONE: Int = 0

const val DWRITE_PAINT_ATTRIBUTES_USES_PALETTE: Int = 1

const val DWRITE_PAINT_ATTRIBUTES_USES_TEXT_COLOR: Int = 2

class DWRITE_PAINT_COLOR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(28, 4)

    val value: DWRITE_COLOR_F get() = memberAt(0L)
    var paletteEntryIndex: UShort
        get() = memberAt<UShortVar>(16L).value
        set(value) {
            memberAt<UShortVar>(16L).value = value
        }
    var alphaMultiplier: Float
        get() = memberAt<FloatVar>(20L).value
        set(value) {
            memberAt<FloatVar>(20L).value = value
        }
    var colorAttributes: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
}

class DWRITE_PAINT_ELEMENT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(36, 4)

    class PAINT_UNION(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(32, 4)

        class PAINT_LAYERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(4, 4)

            var childCount: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
        }

        class PAINT_SOLID_GLYPH(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(32, 4)

            var glyphIndex: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
            val color: DWRITE_PAINT_COLOR get() = memberAt(4L)
        }

        class PAINT_LINEAR_GRADIENT(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(32, 4)

            var extendMode: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
            var gradientStopCount: UInt
                get() = memberAt<UIntVar>(4L).value
                set(value) {
                    memberAt<UIntVar>(4L).value = value
                }
            var x0: Float
                get() = memberAt<FloatVar>(8L).value
                set(value) {
                    memberAt<FloatVar>(8L).value = value
                }
            var y0: Float
                get() = memberAt<FloatVar>(12L).value
                set(value) {
                    memberAt<FloatVar>(12L).value = value
                }
            var x1: Float
                get() = memberAt<FloatVar>(16L).value
                set(value) {
                    memberAt<FloatVar>(16L).value = value
                }
            var y1: Float
                get() = memberAt<FloatVar>(20L).value
                set(value) {
                    memberAt<FloatVar>(20L).value = value
                }
            var x2: Float
                get() = memberAt<FloatVar>(24L).value
                set(value) {
                    memberAt<FloatVar>(24L).value = value
                }
            var y2: Float
                get() = memberAt<FloatVar>(28L).value
                set(value) {
                    memberAt<FloatVar>(28L).value = value
                }
        }

        class PAINT_RADIAL_GRADIENT(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(32, 4)

            var extendMode: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
            var gradientStopCount: UInt
                get() = memberAt<UIntVar>(4L).value
                set(value) {
                    memberAt<UIntVar>(4L).value = value
                }
            var x0: Float
                get() = memberAt<FloatVar>(8L).value
                set(value) {
                    memberAt<FloatVar>(8L).value = value
                }
            var y0: Float
                get() = memberAt<FloatVar>(12L).value
                set(value) {
                    memberAt<FloatVar>(12L).value = value
                }
            var radius0: Float
                get() = memberAt<FloatVar>(16L).value
                set(value) {
                    memberAt<FloatVar>(16L).value = value
                }
            var x1: Float
                get() = memberAt<FloatVar>(20L).value
                set(value) {
                    memberAt<FloatVar>(20L).value = value
                }
            var y1: Float
                get() = memberAt<FloatVar>(24L).value
                set(value) {
                    memberAt<FloatVar>(24L).value = value
                }
            var radius1: Float
                get() = memberAt<FloatVar>(28L).value
                set(value) {
                    memberAt<FloatVar>(28L).value = value
                }
        }

        class PAINT_SWEEP_GRADIENT(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(24, 4)

            var extendMode: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
            var gradientStopCount: UInt
                get() = memberAt<UIntVar>(4L).value
                set(value) {
                    memberAt<UIntVar>(4L).value = value
                }
            var centerX: Float
                get() = memberAt<FloatVar>(8L).value
                set(value) {
                    memberAt<FloatVar>(8L).value = value
                }
            var centerY: Float
                get() = memberAt<FloatVar>(12L).value
                set(value) {
                    memberAt<FloatVar>(12L).value = value
                }
            var startAngle: Float
                get() = memberAt<FloatVar>(16L).value
                set(value) {
                    memberAt<FloatVar>(16L).value = value
                }
            var endAngle: Float
                get() = memberAt<FloatVar>(20L).value
                set(value) {
                    memberAt<FloatVar>(20L).value = value
                }
        }

        class PAINT_GLYPH(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(4, 4)

            var glyphIndex: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
        }

        class PAINT_COLOR_GLYPH(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(20, 4)

            var glyphIndex: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
            val clipBox: windows.win32.graphics.direct2d.common.D2D_RECT_F get() = memberAt(4L)
        }

        class PAINT_COMPOSITE(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(4, 4)

            var mode: Int
                get() = memberAt<IntVar>(0L).value
                set(value) {
                    memberAt<IntVar>(0L).value = value
                }
        }

        val layers: PAINT_LAYERS get() = memberAt(0L)
        val solidGlyph: PAINT_SOLID_GLYPH get() = memberAt(0L)
        val solid: DWRITE_PAINT_COLOR get() = memberAt(0L)
        val linearGradient: PAINT_LINEAR_GRADIENT get() = memberAt(0L)
        val radialGradient: PAINT_RADIAL_GRADIENT get() = memberAt(0L)
        val sweepGradient: PAINT_SWEEP_GRADIENT get() = memberAt(0L)
        val glyph: PAINT_GLYPH get() = memberAt(0L)
        val colorGlyph: PAINT_COLOR_GLYPH get() = memberAt(0L)
        val transform: DWRITE_MATRIX get() = memberAt(0L)
        val composite: PAINT_COMPOSITE get() = memberAt(0L)
    }

    var paintType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val paint: PAINT_UNION get() = memberAt(4L)
}

typealias DWRITE_PAINT_FEATURE_LEVEL = Int

const val DWRITE_PAINT_FEATURE_LEVEL_NONE: Int = 0

const val DWRITE_PAINT_FEATURE_LEVEL_COLR_V0: Int = 1

const val DWRITE_PAINT_FEATURE_LEVEL_COLR_V1: Int = 2

typealias DWRITE_PAINT_TYPE = Int

const val DWRITE_PAINT_TYPE_NONE: Int = 0

const val DWRITE_PAINT_TYPE_LAYERS: Int = 1

const val DWRITE_PAINT_TYPE_SOLID_GLYPH: Int = 2

const val DWRITE_PAINT_TYPE_SOLID: Int = 3

const val DWRITE_PAINT_TYPE_LINEAR_GRADIENT: Int = 4

const val DWRITE_PAINT_TYPE_RADIAL_GRADIENT: Int = 5

const val DWRITE_PAINT_TYPE_SWEEP_GRADIENT: Int = 6

const val DWRITE_PAINT_TYPE_GLYPH: Int = 7

const val DWRITE_PAINT_TYPE_COLOR_GLYPH: Int = 8

const val DWRITE_PAINT_TYPE_TRANSFORM: Int = 9

const val DWRITE_PAINT_TYPE_COMPOSITE: Int = 10

class DWRITE_PANOSE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(10, 1)

    class _text_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(10, 1)

        var familyKind: UByte
            get() = memberAt<UByteVar>(0L).value
            set(value) {
                memberAt<UByteVar>(0L).value = value
            }
        var serifStyle: UByte
            get() = memberAt<UByteVar>(1L).value
            set(value) {
                memberAt<UByteVar>(1L).value = value
            }
        var weight: UByte
            get() = memberAt<UByteVar>(2L).value
            set(value) {
                memberAt<UByteVar>(2L).value = value
            }
        var proportion: UByte
            get() = memberAt<UByteVar>(3L).value
            set(value) {
                memberAt<UByteVar>(3L).value = value
            }
        var contrast: UByte
            get() = memberAt<UByteVar>(4L).value
            set(value) {
                memberAt<UByteVar>(4L).value = value
            }
        var strokeVariation: UByte
            get() = memberAt<UByteVar>(5L).value
            set(value) {
                memberAt<UByteVar>(5L).value = value
            }
        var armStyle: UByte
            get() = memberAt<UByteVar>(6L).value
            set(value) {
                memberAt<UByteVar>(6L).value = value
            }
        var letterform: UByte
            get() = memberAt<UByteVar>(7L).value
            set(value) {
                memberAt<UByteVar>(7L).value = value
            }
        var midline: UByte
            get() = memberAt<UByteVar>(8L).value
            set(value) {
                memberAt<UByteVar>(8L).value = value
            }
        var xHeight: UByte
            get() = memberAt<UByteVar>(9L).value
            set(value) {
                memberAt<UByteVar>(9L).value = value
            }
    }

    class _script_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(10, 1)

        var familyKind: UByte
            get() = memberAt<UByteVar>(0L).value
            set(value) {
                memberAt<UByteVar>(0L).value = value
            }
        var toolKind: UByte
            get() = memberAt<UByteVar>(1L).value
            set(value) {
                memberAt<UByteVar>(1L).value = value
            }
        var weight: UByte
            get() = memberAt<UByteVar>(2L).value
            set(value) {
                memberAt<UByteVar>(2L).value = value
            }
        var spacing: UByte
            get() = memberAt<UByteVar>(3L).value
            set(value) {
                memberAt<UByteVar>(3L).value = value
            }
        var aspectRatio: UByte
            get() = memberAt<UByteVar>(4L).value
            set(value) {
                memberAt<UByteVar>(4L).value = value
            }
        var contrast: UByte
            get() = memberAt<UByteVar>(5L).value
            set(value) {
                memberAt<UByteVar>(5L).value = value
            }
        var scriptTopology: UByte
            get() = memberAt<UByteVar>(6L).value
            set(value) {
                memberAt<UByteVar>(6L).value = value
            }
        var scriptForm: UByte
            get() = memberAt<UByteVar>(7L).value
            set(value) {
                memberAt<UByteVar>(7L).value = value
            }
        var finials: UByte
            get() = memberAt<UByteVar>(8L).value
            set(value) {
                memberAt<UByteVar>(8L).value = value
            }
        var xAscent: UByte
            get() = memberAt<UByteVar>(9L).value
            set(value) {
                memberAt<UByteVar>(9L).value = value
            }
    }

    class _decorative_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(10, 1)

        var familyKind: UByte
            get() = memberAt<UByteVar>(0L).value
            set(value) {
                memberAt<UByteVar>(0L).value = value
            }
        var decorativeClass: UByte
            get() = memberAt<UByteVar>(1L).value
            set(value) {
                memberAt<UByteVar>(1L).value = value
            }
        var weight: UByte
            get() = memberAt<UByteVar>(2L).value
            set(value) {
                memberAt<UByteVar>(2L).value = value
            }
        var aspect: UByte
            get() = memberAt<UByteVar>(3L).value
            set(value) {
                memberAt<UByteVar>(3L).value = value
            }
        var contrast: UByte
            get() = memberAt<UByteVar>(4L).value
            set(value) {
                memberAt<UByteVar>(4L).value = value
            }
        var serifVariant: UByte
            get() = memberAt<UByteVar>(5L).value
            set(value) {
                memberAt<UByteVar>(5L).value = value
            }
        var fill: UByte
            get() = memberAt<UByteVar>(6L).value
            set(value) {
                memberAt<UByteVar>(6L).value = value
            }
        var lining: UByte
            get() = memberAt<UByteVar>(7L).value
            set(value) {
                memberAt<UByteVar>(7L).value = value
            }
        var decorativeTopology: UByte
            get() = memberAt<UByteVar>(8L).value
            set(value) {
                memberAt<UByteVar>(8L).value = value
            }
        var characterRange: UByte
            get() = memberAt<UByteVar>(9L).value
            set(value) {
                memberAt<UByteVar>(9L).value = value
            }
    }

    class _symbol_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(10, 1)

        var familyKind: UByte
            get() = memberAt<UByteVar>(0L).value
            set(value) {
                memberAt<UByteVar>(0L).value = value
            }
        var symbolKind: UByte
            get() = memberAt<UByteVar>(1L).value
            set(value) {
                memberAt<UByteVar>(1L).value = value
            }
        var weight: UByte
            get() = memberAt<UByteVar>(2L).value
            set(value) {
                memberAt<UByteVar>(2L).value = value
            }
        var spacing: UByte
            get() = memberAt<UByteVar>(3L).value
            set(value) {
                memberAt<UByteVar>(3L).value = value
            }
        var aspectRatioAndContrast: UByte
            get() = memberAt<UByteVar>(4L).value
            set(value) {
                memberAt<UByteVar>(4L).value = value
            }
        var aspectRatio94: UByte
            get() = memberAt<UByteVar>(5L).value
            set(value) {
                memberAt<UByteVar>(5L).value = value
            }
        var aspectRatio119: UByte
            get() = memberAt<UByteVar>(6L).value
            set(value) {
                memberAt<UByteVar>(6L).value = value
            }
        var aspectRatio157: UByte
            get() = memberAt<UByteVar>(7L).value
            set(value) {
                memberAt<UByteVar>(7L).value = value
            }
        var aspectRatio163: UByte
            get() = memberAt<UByteVar>(8L).value
            set(value) {
                memberAt<UByteVar>(8L).value = value
            }
        var aspectRatio211: UByte
            get() = memberAt<UByteVar>(9L).value
            set(value) {
                memberAt<UByteVar>(9L).value = value
            }
    }

    val values: CPointer<UByteVar> get() = arrayMemberAt(0L)
    var familyKind: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    val text: _text_e__Struct get() = memberAt(0L)
    val script: _script_e__Struct get() = memberAt(0L)
    val decorative: _decorative_e__Struct get() = memberAt(0L)
    val symbol: _symbol_e__Struct get() = memberAt(0L)
}

typealias DWRITE_PANOSE_ARM_STYLE = Int

const val DWRITE_PANOSE_ARM_STYLE_ANY: Int = 0

const val DWRITE_PANOSE_ARM_STYLE_NO_FIT: Int = 1

const val DWRITE_PANOSE_ARM_STYLE_STRAIGHT_ARMS_HORIZONTAL: Int = 2

const val DWRITE_PANOSE_ARM_STYLE_STRAIGHT_ARMS_WEDGE: Int = 3

const val DWRITE_PANOSE_ARM_STYLE_STRAIGHT_ARMS_VERTICAL: Int = 4

const val DWRITE_PANOSE_ARM_STYLE_STRAIGHT_ARMS_SINGLE_SERIF: Int = 5

const val DWRITE_PANOSE_ARM_STYLE_STRAIGHT_ARMS_DOUBLE_SERIF: Int = 6

const val DWRITE_PANOSE_ARM_STYLE_NONSTRAIGHT_ARMS_HORIZONTAL: Int = 7

const val DWRITE_PANOSE_ARM_STYLE_NONSTRAIGHT_ARMS_WEDGE: Int = 8

const val DWRITE_PANOSE_ARM_STYLE_NONSTRAIGHT_ARMS_VERTICAL: Int = 9

const val DWRITE_PANOSE_ARM_STYLE_NONSTRAIGHT_ARMS_SINGLE_SERIF: Int = 10

const val DWRITE_PANOSE_ARM_STYLE_NONSTRAIGHT_ARMS_DOUBLE_SERIF: Int = 11

const val DWRITE_PANOSE_ARM_STYLE_STRAIGHT_ARMS_HORZ: Int = 2

const val DWRITE_PANOSE_ARM_STYLE_STRAIGHT_ARMS_VERT: Int = 4

const val DWRITE_PANOSE_ARM_STYLE_BENT_ARMS_HORZ: Int = 7

const val DWRITE_PANOSE_ARM_STYLE_BENT_ARMS_WEDGE: Int = 8

const val DWRITE_PANOSE_ARM_STYLE_BENT_ARMS_VERT: Int = 9

const val DWRITE_PANOSE_ARM_STYLE_BENT_ARMS_SINGLE_SERIF: Int = 10

const val DWRITE_PANOSE_ARM_STYLE_BENT_ARMS_DOUBLE_SERIF: Int = 11

typealias DWRITE_PANOSE_ASPECT = Int

const val DWRITE_PANOSE_ASPECT_ANY: Int = 0

const val DWRITE_PANOSE_ASPECT_NO_FIT: Int = 1

const val DWRITE_PANOSE_ASPECT_SUPER_CONDENSED: Int = 2

const val DWRITE_PANOSE_ASPECT_VERY_CONDENSED: Int = 3

const val DWRITE_PANOSE_ASPECT_CONDENSED: Int = 4

const val DWRITE_PANOSE_ASPECT_NORMAL: Int = 5

const val DWRITE_PANOSE_ASPECT_EXTENDED: Int = 6

const val DWRITE_PANOSE_ASPECT_VERY_EXTENDED: Int = 7

const val DWRITE_PANOSE_ASPECT_SUPER_EXTENDED: Int = 8

const val DWRITE_PANOSE_ASPECT_MONOSPACED: Int = 9

typealias DWRITE_PANOSE_ASPECT_RATIO = Int

const val DWRITE_PANOSE_ASPECT_RATIO_ANY: Int = 0

const val DWRITE_PANOSE_ASPECT_RATIO_NO_FIT: Int = 1

const val DWRITE_PANOSE_ASPECT_RATIO_VERY_CONDENSED: Int = 2

const val DWRITE_PANOSE_ASPECT_RATIO_CONDENSED: Int = 3

const val DWRITE_PANOSE_ASPECT_RATIO_NORMAL: Int = 4

const val DWRITE_PANOSE_ASPECT_RATIO_EXPANDED: Int = 5

const val DWRITE_PANOSE_ASPECT_RATIO_VERY_EXPANDED: Int = 6

typealias DWRITE_PANOSE_CHARACTER_RANGES = Int

const val DWRITE_PANOSE_CHARACTER_RANGES_ANY: Int = 0

const val DWRITE_PANOSE_CHARACTER_RANGES_NO_FIT: Int = 1

const val DWRITE_PANOSE_CHARACTER_RANGES_EXTENDED_COLLECTION: Int = 2

const val DWRITE_PANOSE_CHARACTER_RANGES_LITERALS: Int = 3

const val DWRITE_PANOSE_CHARACTER_RANGES_NO_LOWER_CASE: Int = 4

const val DWRITE_PANOSE_CHARACTER_RANGES_SMALL_CAPS: Int = 5

typealias DWRITE_PANOSE_CONTRAST = Int

const val DWRITE_PANOSE_CONTRAST_ANY: Int = 0

const val DWRITE_PANOSE_CONTRAST_NO_FIT: Int = 1

const val DWRITE_PANOSE_CONTRAST_NONE: Int = 2

const val DWRITE_PANOSE_CONTRAST_VERY_LOW: Int = 3

const val DWRITE_PANOSE_CONTRAST_LOW: Int = 4

const val DWRITE_PANOSE_CONTRAST_MEDIUM_LOW: Int = 5

const val DWRITE_PANOSE_CONTRAST_MEDIUM: Int = 6

const val DWRITE_PANOSE_CONTRAST_MEDIUM_HIGH: Int = 7

const val DWRITE_PANOSE_CONTRAST_HIGH: Int = 8

const val DWRITE_PANOSE_CONTRAST_VERY_HIGH: Int = 9

const val DWRITE_PANOSE_CONTRAST_HORIZONTAL_LOW: Int = 10

const val DWRITE_PANOSE_CONTRAST_HORIZONTAL_MEDIUM: Int = 11

const val DWRITE_PANOSE_CONTRAST_HORIZONTAL_HIGH: Int = 12

const val DWRITE_PANOSE_CONTRAST_BROKEN: Int = 13

typealias DWRITE_PANOSE_DECORATIVE_CLASS = Int

const val DWRITE_PANOSE_DECORATIVE_CLASS_ANY: Int = 0

const val DWRITE_PANOSE_DECORATIVE_CLASS_NO_FIT: Int = 1

const val DWRITE_PANOSE_DECORATIVE_CLASS_DERIVATIVE: Int = 2

const val DWRITE_PANOSE_DECORATIVE_CLASS_NONSTANDARD_TOPOLOGY: Int = 3

const val DWRITE_PANOSE_DECORATIVE_CLASS_NONSTANDARD_ELEMENTS: Int = 4

const val DWRITE_PANOSE_DECORATIVE_CLASS_NONSTANDARD_ASPECT: Int = 5

const val DWRITE_PANOSE_DECORATIVE_CLASS_INITIALS: Int = 6

const val DWRITE_PANOSE_DECORATIVE_CLASS_CARTOON: Int = 7

const val DWRITE_PANOSE_DECORATIVE_CLASS_PICTURE_STEMS: Int = 8

const val DWRITE_PANOSE_DECORATIVE_CLASS_ORNAMENTED: Int = 9

const val DWRITE_PANOSE_DECORATIVE_CLASS_TEXT_AND_BACKGROUND: Int = 10

const val DWRITE_PANOSE_DECORATIVE_CLASS_COLLAGE: Int = 11

const val DWRITE_PANOSE_DECORATIVE_CLASS_MONTAGE: Int = 12

typealias DWRITE_PANOSE_DECORATIVE_TOPOLOGY = Int

const val DWRITE_PANOSE_DECORATIVE_TOPOLOGY_ANY: Int = 0

const val DWRITE_PANOSE_DECORATIVE_TOPOLOGY_NO_FIT: Int = 1

const val DWRITE_PANOSE_DECORATIVE_TOPOLOGY_STANDARD: Int = 2

const val DWRITE_PANOSE_DECORATIVE_TOPOLOGY_SQUARE: Int = 3

const val DWRITE_PANOSE_DECORATIVE_TOPOLOGY_MULTIPLE_SEGMENT: Int = 4

const val DWRITE_PANOSE_DECORATIVE_TOPOLOGY_ART_DECO: Int = 5

const val DWRITE_PANOSE_DECORATIVE_TOPOLOGY_UNEVEN_WEIGHTING: Int = 6

const val DWRITE_PANOSE_DECORATIVE_TOPOLOGY_DIVERSE_ARMS: Int = 7

const val DWRITE_PANOSE_DECORATIVE_TOPOLOGY_DIVERSE_FORMS: Int = 8

const val DWRITE_PANOSE_DECORATIVE_TOPOLOGY_LOMBARDIC_FORMS: Int = 9

const val DWRITE_PANOSE_DECORATIVE_TOPOLOGY_UPPER_CASE_IN_LOWER_CASE: Int = 10

const val DWRITE_PANOSE_DECORATIVE_TOPOLOGY_IMPLIED_TOPOLOGY: Int = 11

const val DWRITE_PANOSE_DECORATIVE_TOPOLOGY_HORSESHOE_E_AND_A: Int = 12

const val DWRITE_PANOSE_DECORATIVE_TOPOLOGY_CURSIVE: Int = 13

const val DWRITE_PANOSE_DECORATIVE_TOPOLOGY_BLACKLETTER: Int = 14

const val DWRITE_PANOSE_DECORATIVE_TOPOLOGY_SWASH_VARIANCE: Int = 15

typealias DWRITE_PANOSE_FAMILY = Int

const val DWRITE_PANOSE_FAMILY_ANY: Int = 0

const val DWRITE_PANOSE_FAMILY_NO_FIT: Int = 1

const val DWRITE_PANOSE_FAMILY_TEXT_DISPLAY: Int = 2

const val DWRITE_PANOSE_FAMILY_SCRIPT: Int = 3

const val DWRITE_PANOSE_FAMILY_DECORATIVE: Int = 4

const val DWRITE_PANOSE_FAMILY_SYMBOL: Int = 5

const val DWRITE_PANOSE_FAMILY_PICTORIAL: Int = 5

typealias DWRITE_PANOSE_FILL = Int

const val DWRITE_PANOSE_FILL_ANY: Int = 0

const val DWRITE_PANOSE_FILL_NO_FIT: Int = 1

const val DWRITE_PANOSE_FILL_STANDARD_SOLID_FILL: Int = 2

const val DWRITE_PANOSE_FILL_NO_FILL: Int = 3

const val DWRITE_PANOSE_FILL_PATTERNED_FILL: Int = 4

const val DWRITE_PANOSE_FILL_COMPLEX_FILL: Int = 5

const val DWRITE_PANOSE_FILL_SHAPED_FILL: Int = 6

const val DWRITE_PANOSE_FILL_DRAWN_DISTRESSED: Int = 7

typealias DWRITE_PANOSE_FINIALS = Int

const val DWRITE_PANOSE_FINIALS_ANY: Int = 0

const val DWRITE_PANOSE_FINIALS_NO_FIT: Int = 1

const val DWRITE_PANOSE_FINIALS_NONE_NO_LOOPS: Int = 2

const val DWRITE_PANOSE_FINIALS_NONE_CLOSED_LOOPS: Int = 3

const val DWRITE_PANOSE_FINIALS_NONE_OPEN_LOOPS: Int = 4

const val DWRITE_PANOSE_FINIALS_SHARP_NO_LOOPS: Int = 5

const val DWRITE_PANOSE_FINIALS_SHARP_CLOSED_LOOPS: Int = 6

const val DWRITE_PANOSE_FINIALS_SHARP_OPEN_LOOPS: Int = 7

const val DWRITE_PANOSE_FINIALS_TAPERED_NO_LOOPS: Int = 8

const val DWRITE_PANOSE_FINIALS_TAPERED_CLOSED_LOOPS: Int = 9

const val DWRITE_PANOSE_FINIALS_TAPERED_OPEN_LOOPS: Int = 10

const val DWRITE_PANOSE_FINIALS_ROUND_NO_LOOPS: Int = 11

const val DWRITE_PANOSE_FINIALS_ROUND_CLOSED_LOOPS: Int = 12

const val DWRITE_PANOSE_FINIALS_ROUND_OPEN_LOOPS: Int = 13

typealias DWRITE_PANOSE_LETTERFORM = Int

const val DWRITE_PANOSE_LETTERFORM_ANY: Int = 0

const val DWRITE_PANOSE_LETTERFORM_NO_FIT: Int = 1

const val DWRITE_PANOSE_LETTERFORM_NORMAL_CONTACT: Int = 2

const val DWRITE_PANOSE_LETTERFORM_NORMAL_WEIGHTED: Int = 3

const val DWRITE_PANOSE_LETTERFORM_NORMAL_BOXED: Int = 4

const val DWRITE_PANOSE_LETTERFORM_NORMAL_FLATTENED: Int = 5

const val DWRITE_PANOSE_LETTERFORM_NORMAL_ROUNDED: Int = 6

const val DWRITE_PANOSE_LETTERFORM_NORMAL_OFF_CENTER: Int = 7

const val DWRITE_PANOSE_LETTERFORM_NORMAL_SQUARE: Int = 8

const val DWRITE_PANOSE_LETTERFORM_OBLIQUE_CONTACT: Int = 9

const val DWRITE_PANOSE_LETTERFORM_OBLIQUE_WEIGHTED: Int = 10

const val DWRITE_PANOSE_LETTERFORM_OBLIQUE_BOXED: Int = 11

const val DWRITE_PANOSE_LETTERFORM_OBLIQUE_FLATTENED: Int = 12

const val DWRITE_PANOSE_LETTERFORM_OBLIQUE_ROUNDED: Int = 13

const val DWRITE_PANOSE_LETTERFORM_OBLIQUE_OFF_CENTER: Int = 14

const val DWRITE_PANOSE_LETTERFORM_OBLIQUE_SQUARE: Int = 15

typealias DWRITE_PANOSE_LINING = Int

const val DWRITE_PANOSE_LINING_ANY: Int = 0

const val DWRITE_PANOSE_LINING_NO_FIT: Int = 1

const val DWRITE_PANOSE_LINING_NONE: Int = 2

const val DWRITE_PANOSE_LINING_INLINE: Int = 3

const val DWRITE_PANOSE_LINING_OUTLINE: Int = 4

const val DWRITE_PANOSE_LINING_ENGRAVED: Int = 5

const val DWRITE_PANOSE_LINING_SHADOW: Int = 6

const val DWRITE_PANOSE_LINING_RELIEF: Int = 7

const val DWRITE_PANOSE_LINING_BACKDROP: Int = 8

typealias DWRITE_PANOSE_MIDLINE = Int

const val DWRITE_PANOSE_MIDLINE_ANY: Int = 0

const val DWRITE_PANOSE_MIDLINE_NO_FIT: Int = 1

const val DWRITE_PANOSE_MIDLINE_STANDARD_TRIMMED: Int = 2

const val DWRITE_PANOSE_MIDLINE_STANDARD_POINTED: Int = 3

const val DWRITE_PANOSE_MIDLINE_STANDARD_SERIFED: Int = 4

const val DWRITE_PANOSE_MIDLINE_HIGH_TRIMMED: Int = 5

const val DWRITE_PANOSE_MIDLINE_HIGH_POINTED: Int = 6

const val DWRITE_PANOSE_MIDLINE_HIGH_SERIFED: Int = 7

const val DWRITE_PANOSE_MIDLINE_CONSTANT_TRIMMED: Int = 8

const val DWRITE_PANOSE_MIDLINE_CONSTANT_POINTED: Int = 9

const val DWRITE_PANOSE_MIDLINE_CONSTANT_SERIFED: Int = 10

const val DWRITE_PANOSE_MIDLINE_LOW_TRIMMED: Int = 11

const val DWRITE_PANOSE_MIDLINE_LOW_POINTED: Int = 12

const val DWRITE_PANOSE_MIDLINE_LOW_SERIFED: Int = 13

typealias DWRITE_PANOSE_PROPORTION = Int

const val DWRITE_PANOSE_PROPORTION_ANY: Int = 0

const val DWRITE_PANOSE_PROPORTION_NO_FIT: Int = 1

const val DWRITE_PANOSE_PROPORTION_OLD_STYLE: Int = 2

const val DWRITE_PANOSE_PROPORTION_MODERN: Int = 3

const val DWRITE_PANOSE_PROPORTION_EVEN_WIDTH: Int = 4

const val DWRITE_PANOSE_PROPORTION_EXPANDED: Int = 5

const val DWRITE_PANOSE_PROPORTION_CONDENSED: Int = 6

const val DWRITE_PANOSE_PROPORTION_VERY_EXPANDED: Int = 7

const val DWRITE_PANOSE_PROPORTION_VERY_CONDENSED: Int = 8

const val DWRITE_PANOSE_PROPORTION_MONOSPACED: Int = 9

typealias DWRITE_PANOSE_SCRIPT_FORM = Int

const val DWRITE_PANOSE_SCRIPT_FORM_ANY: Int = 0

const val DWRITE_PANOSE_SCRIPT_FORM_NO_FIT: Int = 1

const val DWRITE_PANOSE_SCRIPT_FORM_UPRIGHT_NO_WRAPPING: Int = 2

const val DWRITE_PANOSE_SCRIPT_FORM_UPRIGHT_SOME_WRAPPING: Int = 3

const val DWRITE_PANOSE_SCRIPT_FORM_UPRIGHT_MORE_WRAPPING: Int = 4

const val DWRITE_PANOSE_SCRIPT_FORM_UPRIGHT_EXTREME_WRAPPING: Int = 5

const val DWRITE_PANOSE_SCRIPT_FORM_OBLIQUE_NO_WRAPPING: Int = 6

const val DWRITE_PANOSE_SCRIPT_FORM_OBLIQUE_SOME_WRAPPING: Int = 7

const val DWRITE_PANOSE_SCRIPT_FORM_OBLIQUE_MORE_WRAPPING: Int = 8

const val DWRITE_PANOSE_SCRIPT_FORM_OBLIQUE_EXTREME_WRAPPING: Int = 9

const val DWRITE_PANOSE_SCRIPT_FORM_EXAGGERATED_NO_WRAPPING: Int = 10

const val DWRITE_PANOSE_SCRIPT_FORM_EXAGGERATED_SOME_WRAPPING: Int = 11

const val DWRITE_PANOSE_SCRIPT_FORM_EXAGGERATED_MORE_WRAPPING: Int = 12

const val DWRITE_PANOSE_SCRIPT_FORM_EXAGGERATED_EXTREME_WRAPPING: Int = 13

typealias DWRITE_PANOSE_SCRIPT_TOPOLOGY = Int

const val DWRITE_PANOSE_SCRIPT_TOPOLOGY_ANY: Int = 0

const val DWRITE_PANOSE_SCRIPT_TOPOLOGY_NO_FIT: Int = 1

const val DWRITE_PANOSE_SCRIPT_TOPOLOGY_ROMAN_DISCONNECTED: Int = 2

const val DWRITE_PANOSE_SCRIPT_TOPOLOGY_ROMAN_TRAILING: Int = 3

const val DWRITE_PANOSE_SCRIPT_TOPOLOGY_ROMAN_CONNECTED: Int = 4

const val DWRITE_PANOSE_SCRIPT_TOPOLOGY_CURSIVE_DISCONNECTED: Int = 5

const val DWRITE_PANOSE_SCRIPT_TOPOLOGY_CURSIVE_TRAILING: Int = 6

const val DWRITE_PANOSE_SCRIPT_TOPOLOGY_CURSIVE_CONNECTED: Int = 7

const val DWRITE_PANOSE_SCRIPT_TOPOLOGY_BLACKLETTER_DISCONNECTED: Int = 8

const val DWRITE_PANOSE_SCRIPT_TOPOLOGY_BLACKLETTER_TRAILING: Int = 9

const val DWRITE_PANOSE_SCRIPT_TOPOLOGY_BLACKLETTER_CONNECTED: Int = 10

typealias DWRITE_PANOSE_SERIF_STYLE = Int

const val DWRITE_PANOSE_SERIF_STYLE_ANY: Int = 0

const val DWRITE_PANOSE_SERIF_STYLE_NO_FIT: Int = 1

const val DWRITE_PANOSE_SERIF_STYLE_COVE: Int = 2

const val DWRITE_PANOSE_SERIF_STYLE_OBTUSE_COVE: Int = 3

const val DWRITE_PANOSE_SERIF_STYLE_SQUARE_COVE: Int = 4

const val DWRITE_PANOSE_SERIF_STYLE_OBTUSE_SQUARE_COVE: Int = 5

const val DWRITE_PANOSE_SERIF_STYLE_SQUARE: Int = 6

const val DWRITE_PANOSE_SERIF_STYLE_THIN: Int = 7

const val DWRITE_PANOSE_SERIF_STYLE_OVAL: Int = 8

const val DWRITE_PANOSE_SERIF_STYLE_EXAGGERATED: Int = 9

const val DWRITE_PANOSE_SERIF_STYLE_TRIANGLE: Int = 10

const val DWRITE_PANOSE_SERIF_STYLE_NORMAL_SANS: Int = 11

const val DWRITE_PANOSE_SERIF_STYLE_OBTUSE_SANS: Int = 12

const val DWRITE_PANOSE_SERIF_STYLE_PERPENDICULAR_SANS: Int = 13

const val DWRITE_PANOSE_SERIF_STYLE_FLARED: Int = 14

const val DWRITE_PANOSE_SERIF_STYLE_ROUNDED: Int = 15

const val DWRITE_PANOSE_SERIF_STYLE_SCRIPT: Int = 16

const val DWRITE_PANOSE_SERIF_STYLE_PERP_SANS: Int = 13

const val DWRITE_PANOSE_SERIF_STYLE_BONE: Int = 8

typealias DWRITE_PANOSE_SPACING = Int

const val DWRITE_PANOSE_SPACING_ANY: Int = 0

const val DWRITE_PANOSE_SPACING_NO_FIT: Int = 1

const val DWRITE_PANOSE_SPACING_PROPORTIONAL_SPACED: Int = 2

const val DWRITE_PANOSE_SPACING_MONOSPACED: Int = 3

typealias DWRITE_PANOSE_STROKE_VARIATION = Int

const val DWRITE_PANOSE_STROKE_VARIATION_ANY: Int = 0

const val DWRITE_PANOSE_STROKE_VARIATION_NO_FIT: Int = 1

const val DWRITE_PANOSE_STROKE_VARIATION_NO_VARIATION: Int = 2

const val DWRITE_PANOSE_STROKE_VARIATION_GRADUAL_DIAGONAL: Int = 3

const val DWRITE_PANOSE_STROKE_VARIATION_GRADUAL_TRANSITIONAL: Int = 4

const val DWRITE_PANOSE_STROKE_VARIATION_GRADUAL_VERTICAL: Int = 5

const val DWRITE_PANOSE_STROKE_VARIATION_GRADUAL_HORIZONTAL: Int = 6

const val DWRITE_PANOSE_STROKE_VARIATION_RAPID_VERTICAL: Int = 7

const val DWRITE_PANOSE_STROKE_VARIATION_RAPID_HORIZONTAL: Int = 8

const val DWRITE_PANOSE_STROKE_VARIATION_INSTANT_VERTICAL: Int = 9

const val DWRITE_PANOSE_STROKE_VARIATION_INSTANT_HORIZONTAL: Int = 10

typealias DWRITE_PANOSE_SYMBOL_ASPECT_RATIO = Int

const val DWRITE_PANOSE_SYMBOL_ASPECT_RATIO_ANY: Int = 0

const val DWRITE_PANOSE_SYMBOL_ASPECT_RATIO_NO_FIT: Int = 1

const val DWRITE_PANOSE_SYMBOL_ASPECT_RATIO_NO_WIDTH: Int = 2

const val DWRITE_PANOSE_SYMBOL_ASPECT_RATIO_EXCEPTIONALLY_WIDE: Int = 3

const val DWRITE_PANOSE_SYMBOL_ASPECT_RATIO_SUPER_WIDE: Int = 4

const val DWRITE_PANOSE_SYMBOL_ASPECT_RATIO_VERY_WIDE: Int = 5

const val DWRITE_PANOSE_SYMBOL_ASPECT_RATIO_WIDE: Int = 6

const val DWRITE_PANOSE_SYMBOL_ASPECT_RATIO_NORMAL: Int = 7

const val DWRITE_PANOSE_SYMBOL_ASPECT_RATIO_NARROW: Int = 8

const val DWRITE_PANOSE_SYMBOL_ASPECT_RATIO_VERY_NARROW: Int = 9

typealias DWRITE_PANOSE_SYMBOL_KIND = Int

const val DWRITE_PANOSE_SYMBOL_KIND_ANY: Int = 0

const val DWRITE_PANOSE_SYMBOL_KIND_NO_FIT: Int = 1

const val DWRITE_PANOSE_SYMBOL_KIND_MONTAGES: Int = 2

const val DWRITE_PANOSE_SYMBOL_KIND_PICTURES: Int = 3

const val DWRITE_PANOSE_SYMBOL_KIND_SHAPES: Int = 4

const val DWRITE_PANOSE_SYMBOL_KIND_SCIENTIFIC: Int = 5

const val DWRITE_PANOSE_SYMBOL_KIND_MUSIC: Int = 6

const val DWRITE_PANOSE_SYMBOL_KIND_EXPERT: Int = 7

const val DWRITE_PANOSE_SYMBOL_KIND_PATTERNS: Int = 8

const val DWRITE_PANOSE_SYMBOL_KIND_BOARDERS: Int = 9

const val DWRITE_PANOSE_SYMBOL_KIND_ICONS: Int = 10

const val DWRITE_PANOSE_SYMBOL_KIND_LOGOS: Int = 11

const val DWRITE_PANOSE_SYMBOL_KIND_INDUSTRY_SPECIFIC: Int = 12

typealias DWRITE_PANOSE_TOOL_KIND = Int

const val DWRITE_PANOSE_TOOL_KIND_ANY: Int = 0

const val DWRITE_PANOSE_TOOL_KIND_NO_FIT: Int = 1

const val DWRITE_PANOSE_TOOL_KIND_FLAT_NIB: Int = 2

const val DWRITE_PANOSE_TOOL_KIND_PRESSURE_POINT: Int = 3

const val DWRITE_PANOSE_TOOL_KIND_ENGRAVED: Int = 4

const val DWRITE_PANOSE_TOOL_KIND_BALL: Int = 5

const val DWRITE_PANOSE_TOOL_KIND_BRUSH: Int = 6

const val DWRITE_PANOSE_TOOL_KIND_ROUGH: Int = 7

const val DWRITE_PANOSE_TOOL_KIND_FELT_PEN_BRUSH_TIP: Int = 8

const val DWRITE_PANOSE_TOOL_KIND_WILD_BRUSH: Int = 9

typealias DWRITE_PANOSE_WEIGHT = Int

const val DWRITE_PANOSE_WEIGHT_ANY: Int = 0

const val DWRITE_PANOSE_WEIGHT_NO_FIT: Int = 1

const val DWRITE_PANOSE_WEIGHT_VERY_LIGHT: Int = 2

const val DWRITE_PANOSE_WEIGHT_LIGHT: Int = 3

const val DWRITE_PANOSE_WEIGHT_THIN: Int = 4

const val DWRITE_PANOSE_WEIGHT_BOOK: Int = 5

const val DWRITE_PANOSE_WEIGHT_MEDIUM: Int = 6

const val DWRITE_PANOSE_WEIGHT_DEMI: Int = 7

const val DWRITE_PANOSE_WEIGHT_BOLD: Int = 8

const val DWRITE_PANOSE_WEIGHT_HEAVY: Int = 9

const val DWRITE_PANOSE_WEIGHT_BLACK: Int = 10

const val DWRITE_PANOSE_WEIGHT_EXTRA_BLACK: Int = 11

const val DWRITE_PANOSE_WEIGHT_NORD: Int = 11

typealias DWRITE_PANOSE_XASCENT = Int

const val DWRITE_PANOSE_XASCENT_ANY: Int = 0

const val DWRITE_PANOSE_XASCENT_NO_FIT: Int = 1

const val DWRITE_PANOSE_XASCENT_VERY_LOW: Int = 2

const val DWRITE_PANOSE_XASCENT_LOW: Int = 3

const val DWRITE_PANOSE_XASCENT_MEDIUM: Int = 4

const val DWRITE_PANOSE_XASCENT_HIGH: Int = 5

const val DWRITE_PANOSE_XASCENT_VERY_HIGH: Int = 6

typealias DWRITE_PANOSE_XHEIGHT = Int

const val DWRITE_PANOSE_XHEIGHT_ANY: Int = 0

const val DWRITE_PANOSE_XHEIGHT_NO_FIT: Int = 1

const val DWRITE_PANOSE_XHEIGHT_CONSTANT_SMALL: Int = 2

const val DWRITE_PANOSE_XHEIGHT_CONSTANT_STANDARD: Int = 3

const val DWRITE_PANOSE_XHEIGHT_CONSTANT_LARGE: Int = 4

const val DWRITE_PANOSE_XHEIGHT_DUCKING_SMALL: Int = 5

const val DWRITE_PANOSE_XHEIGHT_DUCKING_STANDARD: Int = 6

const val DWRITE_PANOSE_XHEIGHT_DUCKING_LARGE: Int = 7

const val DWRITE_PANOSE_XHEIGHT_CONSTANT_STD: Int = 3

const val DWRITE_PANOSE_XHEIGHT_DUCKING_STD: Int = 6

typealias DWRITE_PARAGRAPH_ALIGNMENT = Int

const val DWRITE_PARAGRAPH_ALIGNMENT_NEAR: Int = 0

const val DWRITE_PARAGRAPH_ALIGNMENT_FAR: Int = 1

const val DWRITE_PARAGRAPH_ALIGNMENT_CENTER: Int = 2

typealias DWRITE_PIXEL_GEOMETRY = Int

const val DWRITE_PIXEL_GEOMETRY_FLAT: Int = 0

const val DWRITE_PIXEL_GEOMETRY_RGB: Int = 1

const val DWRITE_PIXEL_GEOMETRY_BGR: Int = 2

typealias DWRITE_READING_DIRECTION = Int

const val DWRITE_READING_DIRECTION_LEFT_TO_RIGHT: Int = 0

const val DWRITE_READING_DIRECTION_RIGHT_TO_LEFT: Int = 1

const val DWRITE_READING_DIRECTION_TOP_TO_BOTTOM: Int = 2

const val DWRITE_READING_DIRECTION_BOTTOM_TO_TOP: Int = 3

typealias DWRITE_RENDERING_MODE = Int

const val DWRITE_RENDERING_MODE_DEFAULT: Int = 0

const val DWRITE_RENDERING_MODE_ALIASED: Int = 1

const val DWRITE_RENDERING_MODE_GDI_CLASSIC: Int = 2

const val DWRITE_RENDERING_MODE_GDI_NATURAL: Int = 3

const val DWRITE_RENDERING_MODE_NATURAL: Int = 4

const val DWRITE_RENDERING_MODE_NATURAL_SYMMETRIC: Int = 5

const val DWRITE_RENDERING_MODE_OUTLINE: Int = 6

const val DWRITE_RENDERING_MODE_CLEARTYPE_GDI_CLASSIC: Int = 2

const val DWRITE_RENDERING_MODE_CLEARTYPE_GDI_NATURAL: Int = 3

const val DWRITE_RENDERING_MODE_CLEARTYPE_NATURAL: Int = 4

const val DWRITE_RENDERING_MODE_CLEARTYPE_NATURAL_SYMMETRIC: Int = 5

typealias DWRITE_RENDERING_MODE1 = Int

const val DWRITE_RENDERING_MODE1_DEFAULT: Int = 0

const val DWRITE_RENDERING_MODE1_ALIASED: Int = 1

const val DWRITE_RENDERING_MODE1_GDI_CLASSIC: Int = 2

const val DWRITE_RENDERING_MODE1_GDI_NATURAL: Int = 3

const val DWRITE_RENDERING_MODE1_NATURAL: Int = 4

const val DWRITE_RENDERING_MODE1_NATURAL_SYMMETRIC: Int = 5

const val DWRITE_RENDERING_MODE1_OUTLINE: Int = 6

const val DWRITE_RENDERING_MODE1_NATURAL_SYMMETRIC_DOWNSAMPLED: Int = 7

class DWRITE_SCRIPT_ANALYSIS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var script: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var shapes: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
}

class DWRITE_SCRIPT_PROPERTIES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    var isoScriptCode: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var isoScriptNumber: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var clusterLookahead: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var justificationCharacter: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var _bitfield: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

typealias DWRITE_SCRIPT_SHAPES = Int

const val DWRITE_SCRIPT_SHAPES_DEFAULT: Int = 0

const val DWRITE_SCRIPT_SHAPES_NO_VISUAL: Int = 1

class DWRITE_SHAPING_GLYPH_PROPERTIES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(2, 2)

    var _bitfield: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
}

class DWRITE_SHAPING_TEXT_PROPERTIES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(2, 2)

    var _bitfield: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
}

class DWRITE_STRIKETHROUGH(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var width: Float
        get() = memberAt<FloatVar>(0L).value
        set(value) {
            memberAt<FloatVar>(0L).value = value
        }
    var thickness: Float
        get() = memberAt<FloatVar>(4L).value
        set(value) {
            memberAt<FloatVar>(4L).value = value
        }
    var offset: Float
        get() = memberAt<FloatVar>(8L).value
        set(value) {
            memberAt<FloatVar>(8L).value = value
        }
    var readingDirection: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var flowDirection: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var localeName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var measuringMode: Int
        get() = memberAt<IntVar>(32L).value
        set(value) {
            memberAt<IntVar>(32L).value = value
        }
}

typealias DWRITE_TEXTURE_TYPE = Int

const val DWRITE_TEXTURE_ALIASED_1x1: Int = 0

const val DWRITE_TEXTURE_CLEARTYPE_3x1: Int = 1

typealias DWRITE_TEXT_ALIGNMENT = Int

const val DWRITE_TEXT_ALIGNMENT_LEADING: Int = 0

const val DWRITE_TEXT_ALIGNMENT_TRAILING: Int = 1

const val DWRITE_TEXT_ALIGNMENT_CENTER: Int = 2

const val DWRITE_TEXT_ALIGNMENT_JUSTIFIED: Int = 3

typealias DWRITE_TEXT_ANTIALIAS_MODE = Int

const val DWRITE_TEXT_ANTIALIAS_MODE_CLEARTYPE: Int = 0

const val DWRITE_TEXT_ANTIALIAS_MODE_GRAYSCALE: Int = 1

class DWRITE_TEXT_METRICS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(36, 4)

    var left: Float
        get() = memberAt<FloatVar>(0L).value
        set(value) {
            memberAt<FloatVar>(0L).value = value
        }
    var top: Float
        get() = memberAt<FloatVar>(4L).value
        set(value) {
            memberAt<FloatVar>(4L).value = value
        }
    var width: Float
        get() = memberAt<FloatVar>(8L).value
        set(value) {
            memberAt<FloatVar>(8L).value = value
        }
    var widthIncludingTrailingWhitespace: Float
        get() = memberAt<FloatVar>(12L).value
        set(value) {
            memberAt<FloatVar>(12L).value = value
        }
    var height: Float
        get() = memberAt<FloatVar>(16L).value
        set(value) {
            memberAt<FloatVar>(16L).value = value
        }
    var layoutWidth: Float
        get() = memberAt<FloatVar>(20L).value
        set(value) {
            memberAt<FloatVar>(20L).value = value
        }
    var layoutHeight: Float
        get() = memberAt<FloatVar>(24L).value
        set(value) {
            memberAt<FloatVar>(24L).value = value
        }
    var maxBidiReorderingDepth: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var lineCount: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
}

class DWRITE_TEXT_METRICS1(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 4)

    val Base: DWRITE_TEXT_METRICS get() = memberAt(0L)
    var heightIncludingTrailingWhitespace: Float
        get() = memberAt<FloatVar>(36L).value
        set(value) {
            memberAt<FloatVar>(36L).value = value
        }
}

class DWRITE_TEXT_RANGE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var startPosition: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var length: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class DWRITE_TRIMMING(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var granularity: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var delimiter: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var delimiterCount: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

typealias DWRITE_TRIMMING_GRANULARITY = Int

const val DWRITE_TRIMMING_GRANULARITY_NONE: Int = 0

const val DWRITE_TRIMMING_GRANULARITY_CHARACTER: Int = 1

const val DWRITE_TRIMMING_GRANULARITY_WORD: Int = 2

class DWRITE_TYPOGRAPHIC_FEATURES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var features: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var featureCount: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class DWRITE_UNDERLINE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var width: Float
        get() = memberAt<FloatVar>(0L).value
        set(value) {
            memberAt<FloatVar>(0L).value = value
        }
    var thickness: Float
        get() = memberAt<FloatVar>(4L).value
        set(value) {
            memberAt<FloatVar>(4L).value = value
        }
    var offset: Float
        get() = memberAt<FloatVar>(8L).value
        set(value) {
            memberAt<FloatVar>(8L).value = value
        }
    var runHeight: Float
        get() = memberAt<FloatVar>(12L).value
        set(value) {
            memberAt<FloatVar>(12L).value = value
        }
    var readingDirection: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var flowDirection: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
    var localeName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var measuringMode: Int
        get() = memberAt<IntVar>(32L).value
        set(value) {
            memberAt<IntVar>(32L).value = value
        }
}

class DWRITE_UNICODE_RANGE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var first: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var last: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

typealias DWRITE_VERTICAL_GLYPH_ORIENTATION = Int

const val DWRITE_VERTICAL_GLYPH_ORIENTATION_DEFAULT: Int = 0

const val DWRITE_VERTICAL_GLYPH_ORIENTATION_STACKED: Int = 1

typealias DWRITE_WORD_WRAPPING = Int

const val DWRITE_WORD_WRAPPING_WRAP: Int = 0

const val DWRITE_WORD_WRAPPING_NO_WRAP: Int = 1

const val DWRITE_WORD_WRAPPING_EMERGENCY_BREAK: Int = 2

const val DWRITE_WORD_WRAPPING_WHOLE_WORD: Int = 3

const val DWRITE_WORD_WRAPPING_CHARACTER: Int = 4

private fun abiIDWriteAsyncResult_3(self: COpaquePointer?): COpaquePointer? = method(self, 3).toCPointer<CFunction<(Long) -> Long>>()!!(address(self)).toCPointer<COpaque>()

private fun abiIDWriteAsyncResult_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IDWriteAsyncResult(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetWaitHandle(): COpaquePointer? = abiIDWriteAsyncResult_3(ptr)
    fun GetResult(): Int = checkHresult(abiIDWriteAsyncResult_4(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xce25f8fdu, 0x863bu, 0x4d13u, 0x9651c1f88dc73fe2uL)
    }
}

interface IDWriteAsyncResultImpl {
    fun GetResult(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xce25f8fdu, 0x863bu, 0x4d13u, 0x9651c1f88dc73fe2uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xce25f8fdu, 0x863bu, 0x4d13u, 0x9651c1f88dc73fe2uL)), listOf(
                null,
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteAsyncResultImpl).GetResult() } },
            ))
        }
    }
}

private fun abiIDWriteBitmapRenderTarget_3(self: COpaquePointer?, a0: Float, a1: Float, a2: Int, a3: CPointer<*>?, a4: CPointer<*>?, a5: UInt, a6: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Float, Float, Int, Long, Long, Int, Long) -> Int>>()!!(address(self), a0, a1, a2, address(a3), address(a4), a5.toInt(), address(a6))

private fun abiIDWriteBitmapRenderTarget_4(self: COpaquePointer?): COpaquePointer? = method(self, 4).toCPointer<CFunction<(Long) -> Long>>()!!(address(self)).toCPointer<COpaque>()

private fun abiIDWriteBitmapRenderTarget_5(self: COpaquePointer?): Float = method(self, 5).toCPointer<CFunction<(Long) -> Float>>()!!(address(self))

private fun abiIDWriteBitmapRenderTarget_6(self: COpaquePointer?, a0: Float): Int = method(self, 6).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiIDWriteBitmapRenderTarget_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDWriteBitmapRenderTarget_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDWriteBitmapRenderTarget_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDWriteBitmapRenderTarget_10(self: COpaquePointer?, a0: UInt, a1: UInt): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1.toInt())

open class IDWriteBitmapRenderTarget(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun DrawGlyphRun(baselineOriginX: Float, baselineOriginY: Float, measuringMode: Int, glyphRun: CPointer<*>?, renderingParams: CPointer<*>?, textColor: UInt, blackBoxRect: CPointer<*>?): Int = checkHresult(abiIDWriteBitmapRenderTarget_3(ptr, baselineOriginX, baselineOriginY, measuringMode, glyphRun, renderingParams, textColor, blackBoxRect))
    fun DrawGlyphRun(baselineOriginX: Float, baselineOriginY: Float, measuringMode: Int, glyphRun: CValuesRef<*>?, renderingParams: CValuesRef<*>?, textColor: UInt, blackBoxRect: CValuesRef<*>?): Int = memScoped { DrawGlyphRun(baselineOriginX, baselineOriginY, measuringMode, glyphRun?.getPointer(this), renderingParams?.getPointer(this), textColor, blackBoxRect?.getPointer(this)) }
    fun GetMemoryDC(): COpaquePointer? = abiIDWriteBitmapRenderTarget_4(ptr)
    fun GetPixelsPerDip(): Float = abiIDWriteBitmapRenderTarget_5(ptr)
    fun SetPixelsPerDip(pixelsPerDip: Float): Int = checkHresult(abiIDWriteBitmapRenderTarget_6(ptr, pixelsPerDip))
    fun GetCurrentTransform(transform: CPointer<*>?): Int = checkHresult(abiIDWriteBitmapRenderTarget_7(ptr, transform))
    fun GetCurrentTransform(transform: CValuesRef<*>?): Int = memScoped { GetCurrentTransform(transform?.getPointer(this)) }
    fun SetCurrentTransform(transform: CPointer<*>?): Int = checkHresult(abiIDWriteBitmapRenderTarget_8(ptr, transform))
    fun SetCurrentTransform(transform: CValuesRef<*>?): Int = memScoped { SetCurrentTransform(transform?.getPointer(this)) }
    fun GetSize(size: CPointer<*>?): Int = checkHresult(abiIDWriteBitmapRenderTarget_9(ptr, size))
    fun GetSize(size: CValuesRef<*>?): Int = memScoped { GetSize(size?.getPointer(this)) }
    fun Resize(width: UInt, height: UInt): Int = checkHresult(abiIDWriteBitmapRenderTarget_10(ptr, width, height))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5e5a32a3u, 0x8dffu, 0x4773u, 0x9ff60696eab77267uL)
    }
}

interface IDWriteBitmapRenderTargetImpl {
    fun DrawGlyphRun(baselineOriginX: Float, baselineOriginY: Float, measuringMode: Int, glyphRun: COpaquePointer?, renderingParams: COpaquePointer?, textColor: UInt, blackBoxRect: COpaquePointer?): Int
    fun SetPixelsPerDip(pixelsPerDip: Float): Int
    fun GetCurrentTransform(transform: COpaquePointer?): Int
    fun SetCurrentTransform(transform: COpaquePointer?): Int
    fun GetSize(size: COpaquePointer?): Int
    fun Resize(width: UInt, height: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5e5a32a3u, 0x8dffu, 0x4773u, 0x9ff60696eab77267uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x5e5a32a3u, 0x8dffu, 0x4773u, 0x9ff60696eab77267uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Float, a1: Float, a2: Int, a3: COpaquePointer?, a4: COpaquePointer?, a5: UInt, a6: COpaquePointer? -> implemented(self) { (it as IDWriteBitmapRenderTargetImpl).DrawGlyphRun(a0, a1, a2, a3, a4, a5, a6) } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as IDWriteBitmapRenderTargetImpl).SetPixelsPerDip(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteBitmapRenderTargetImpl).GetCurrentTransform(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteBitmapRenderTargetImpl).SetCurrentTransform(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteBitmapRenderTargetImpl).GetSize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt -> implemented(self) { (it as IDWriteBitmapRenderTargetImpl).Resize(a0, a1) } },
            ))
        }
    }
}

private fun abiIDWriteBitmapRenderTarget1_11(self: COpaquePointer?): Int = method(self, 11).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDWriteBitmapRenderTarget1_12(self: COpaquePointer?, a0: Int): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class IDWriteBitmapRenderTarget1(ptr: COpaquePointer) : IDWriteBitmapRenderTarget(ptr) {
    fun GetTextAntialiasMode(): Int = abiIDWriteBitmapRenderTarget1_11(ptr)
    fun SetTextAntialiasMode(antialiasMode: Int): Int = checkHresult(abiIDWriteBitmapRenderTarget1_12(ptr, antialiasMode))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x791e8298u, 0x3ef3u, 0x4230u, 0x9880c9bdecc42064uL)
    }
}

interface IDWriteBitmapRenderTarget1Impl : IDWriteBitmapRenderTargetImpl {
    fun GetTextAntialiasMode(): Int
    fun SetTextAntialiasMode(antialiasMode: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x791e8298u, 0x3ef3u, 0x4230u, 0x9880c9bdecc42064uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x791e8298u, 0x3ef3u, 0x4230u, 0x9880c9bdecc42064uL), guidOf(0x5e5a32a3u, 0x8dffu, 0x4773u, 0x9ff60696eab77267uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Float, a1: Float, a2: Int, a3: COpaquePointer?, a4: COpaquePointer?, a5: UInt, a6: COpaquePointer? -> implemented(self) { (it as IDWriteBitmapRenderTarget1Impl).DrawGlyphRun(a0, a1, a2, a3, a4, a5, a6) } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as IDWriteBitmapRenderTarget1Impl).SetPixelsPerDip(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteBitmapRenderTarget1Impl).GetCurrentTransform(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteBitmapRenderTarget1Impl).SetCurrentTransform(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteBitmapRenderTarget1Impl).GetSize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt -> implemented(self) { (it as IDWriteBitmapRenderTarget1Impl).Resize(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteBitmapRenderTarget1Impl).GetTextAntialiasMode() } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDWriteBitmapRenderTarget1Impl).SetTextAntialiasMode(a0) } },
            ))
        }
    }
}

private fun abiIDWriteBitmapRenderTarget2_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IDWriteBitmapRenderTarget2(ptr: COpaquePointer) : IDWriteBitmapRenderTarget1(ptr) {
    fun GetBitmapData(bitmapData: CPointer<*>?): Int = checkHresult(abiIDWriteBitmapRenderTarget2_13(ptr, bitmapData))
    fun GetBitmapData(bitmapData: CValuesRef<*>?): Int = memScoped { GetBitmapData(bitmapData?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc553a742u, 0xfc01u, 0x44dau, 0xa66eb8b9ed6c3995uL)
    }
}

interface IDWriteBitmapRenderTarget2Impl : IDWriteBitmapRenderTarget1Impl {
    fun GetBitmapData(bitmapData: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc553a742u, 0xfc01u, 0x44dau, 0xa66eb8b9ed6c3995uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc553a742u, 0xfc01u, 0x44dau, 0xa66eb8b9ed6c3995uL), guidOf(0x791e8298u, 0x3ef3u, 0x4230u, 0x9880c9bdecc42064uL), guidOf(0x5e5a32a3u, 0x8dffu, 0x4773u, 0x9ff60696eab77267uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Float, a1: Float, a2: Int, a3: COpaquePointer?, a4: COpaquePointer?, a5: UInt, a6: COpaquePointer? -> implemented(self) { (it as IDWriteBitmapRenderTarget2Impl).DrawGlyphRun(a0, a1, a2, a3, a4, a5, a6) } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as IDWriteBitmapRenderTarget2Impl).SetPixelsPerDip(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteBitmapRenderTarget2Impl).GetCurrentTransform(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteBitmapRenderTarget2Impl).SetCurrentTransform(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteBitmapRenderTarget2Impl).GetSize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt -> implemented(self) { (it as IDWriteBitmapRenderTarget2Impl).Resize(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteBitmapRenderTarget2Impl).GetTextAntialiasMode() } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDWriteBitmapRenderTarget2Impl).SetTextAntialiasMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteBitmapRenderTarget2Impl).GetBitmapData(a0) } },
            ))
        }
    }
}

private fun abiIDWriteBitmapRenderTarget3_14(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDWriteBitmapRenderTarget3_15(self: COpaquePointer?, a0: Float, a1: Float, a2: Int, a3: CPointer<*>?, a4: Int, a5: UInt, a6: UInt, a7: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Float, Float, Int, Long, Int, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, a2, address(a3), a4, a5.toInt(), a6.toInt(), address(a7))

private fun abiIDWriteBitmapRenderTarget3_16(self: COpaquePointer?, a0: Float, a1: Float, a2: Int, a3: CPointer<*>?, a4: CPointer<*>?, a5: UInt, a6: UInt, a7: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Float, Float, Int, Long, Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, a2, address(a3), address(a4), a5.toInt(), a6.toInt(), address(a7))

open class IDWriteBitmapRenderTarget3(ptr: COpaquePointer) : IDWriteBitmapRenderTarget2(ptr) {
    fun GetPaintFeatureLevel(): Int = abiIDWriteBitmapRenderTarget3_14(ptr)
    fun DrawPaintGlyphRun(baselineOriginX: Float, baselineOriginY: Float, measuringMode: Int, glyphRun: CPointer<*>?, glyphImageFormat: Int, textColor: UInt, colorPaletteIndex: UInt, blackBoxRect: CPointer<*>?): Int = checkHresult(abiIDWriteBitmapRenderTarget3_15(ptr, baselineOriginX, baselineOriginY, measuringMode, glyphRun, glyphImageFormat, textColor, colorPaletteIndex, blackBoxRect))
    fun DrawPaintGlyphRun(baselineOriginX: Float, baselineOriginY: Float, measuringMode: Int, glyphRun: CValuesRef<*>?, glyphImageFormat: Int, textColor: UInt, colorPaletteIndex: UInt, blackBoxRect: CValuesRef<*>?): Int = memScoped { DrawPaintGlyphRun(baselineOriginX, baselineOriginY, measuringMode, glyphRun?.getPointer(this), glyphImageFormat, textColor, colorPaletteIndex, blackBoxRect?.getPointer(this)) }
    fun DrawGlyphRunWithColorSupport(baselineOriginX: Float, baselineOriginY: Float, measuringMode: Int, glyphRun: CPointer<*>?, renderingParams: CPointer<*>?, textColor: UInt, colorPaletteIndex: UInt, blackBoxRect: CPointer<*>?): Int = checkHresult(abiIDWriteBitmapRenderTarget3_16(ptr, baselineOriginX, baselineOriginY, measuringMode, glyphRun, renderingParams, textColor, colorPaletteIndex, blackBoxRect))
    fun DrawGlyphRunWithColorSupport(baselineOriginX: Float, baselineOriginY: Float, measuringMode: Int, glyphRun: CValuesRef<*>?, renderingParams: CValuesRef<*>?, textColor: UInt, colorPaletteIndex: UInt, blackBoxRect: CValuesRef<*>?): Int = memScoped { DrawGlyphRunWithColorSupport(baselineOriginX, baselineOriginY, measuringMode, glyphRun?.getPointer(this), renderingParams?.getPointer(this), textColor, colorPaletteIndex, blackBoxRect?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xaeec37dbu, 0xc337u, 0x40f1u, 0x8e2a9a41b167b238uL)
    }
}

interface IDWriteBitmapRenderTarget3Impl : IDWriteBitmapRenderTarget2Impl {
    fun GetPaintFeatureLevel(): Int
    fun DrawPaintGlyphRun(baselineOriginX: Float, baselineOriginY: Float, measuringMode: Int, glyphRun: COpaquePointer?, glyphImageFormat: Int, textColor: UInt, colorPaletteIndex: UInt, blackBoxRect: COpaquePointer?): Int
    fun DrawGlyphRunWithColorSupport(baselineOriginX: Float, baselineOriginY: Float, measuringMode: Int, glyphRun: COpaquePointer?, renderingParams: COpaquePointer?, textColor: UInt, colorPaletteIndex: UInt, blackBoxRect: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xaeec37dbu, 0xc337u, 0x40f1u, 0x8e2a9a41b167b238uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xaeec37dbu, 0xc337u, 0x40f1u, 0x8e2a9a41b167b238uL), guidOf(0xc553a742u, 0xfc01u, 0x44dau, 0xa66eb8b9ed6c3995uL), guidOf(0x791e8298u, 0x3ef3u, 0x4230u, 0x9880c9bdecc42064uL), guidOf(0x5e5a32a3u, 0x8dffu, 0x4773u, 0x9ff60696eab77267uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Float, a1: Float, a2: Int, a3: COpaquePointer?, a4: COpaquePointer?, a5: UInt, a6: COpaquePointer? -> implemented(self) { (it as IDWriteBitmapRenderTarget3Impl).DrawGlyphRun(a0, a1, a2, a3, a4, a5, a6) } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as IDWriteBitmapRenderTarget3Impl).SetPixelsPerDip(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteBitmapRenderTarget3Impl).GetCurrentTransform(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteBitmapRenderTarget3Impl).SetCurrentTransform(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteBitmapRenderTarget3Impl).GetSize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt -> implemented(self) { (it as IDWriteBitmapRenderTarget3Impl).Resize(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteBitmapRenderTarget3Impl).GetTextAntialiasMode() } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDWriteBitmapRenderTarget3Impl).SetTextAntialiasMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteBitmapRenderTarget3Impl).GetBitmapData(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteBitmapRenderTarget3Impl).GetPaintFeatureLevel() } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: Float, a2: Int, a3: COpaquePointer?, a4: Int, a5: UInt, a6: UInt, a7: COpaquePointer? -> implemented(self) { (it as IDWriteBitmapRenderTarget3Impl).DrawPaintGlyphRun(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: Float, a2: Int, a3: COpaquePointer?, a4: COpaquePointer?, a5: UInt, a6: UInt, a7: COpaquePointer? -> implemented(self) { (it as IDWriteBitmapRenderTarget3Impl).DrawGlyphRunWithColorSupport(a0, a1, a2, a3, a4, a5, a6, a7) } },
            ))
        }
    }
}

private fun abiIDWriteColorGlyphRunEnumerator_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDWriteColorGlyphRunEnumerator_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IDWriteColorGlyphRunEnumerator(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun MoveNext(hasRun: CPointer<*>?): Int = checkHresult(abiIDWriteColorGlyphRunEnumerator_3(ptr, hasRun))
    fun MoveNext(hasRun: CValuesRef<*>?): Int = memScoped { MoveNext(hasRun?.getPointer(this)) }
    fun GetCurrentRun(colorGlyphRun: CPointer<*>?): Int = checkHresult(abiIDWriteColorGlyphRunEnumerator_4(ptr, colorGlyphRun))
    fun GetCurrentRun(colorGlyphRun: CValuesRef<*>?): Int = memScoped { GetCurrentRun(colorGlyphRun?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd31fbe17u, 0xf157u, 0x41a2u, 0x8d24cb779e0560e8uL)
    }
}

interface IDWriteColorGlyphRunEnumeratorImpl {
    fun MoveNext(hasRun: COpaquePointer?): Int
    fun GetCurrentRun(colorGlyphRun: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd31fbe17u, 0xf157u, 0x41a2u, 0x8d24cb779e0560e8uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd31fbe17u, 0xf157u, 0x41a2u, 0x8d24cb779e0560e8uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteColorGlyphRunEnumeratorImpl).MoveNext(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteColorGlyphRunEnumeratorImpl).GetCurrentRun(a0) } },
            ))
        }
    }
}

private fun abiIDWriteColorGlyphRunEnumerator1_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IDWriteColorGlyphRunEnumerator1(ptr: COpaquePointer) : IDWriteColorGlyphRunEnumerator(ptr) {
    fun GetCurrentRun_5(colorGlyphRun: CPointer<*>?): Int = checkHresult(abiIDWriteColorGlyphRunEnumerator1_5(ptr, colorGlyphRun))
    fun GetCurrentRun_5(colorGlyphRun: CValuesRef<*>?): Int = memScoped { GetCurrentRun_5(colorGlyphRun?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7c5f86dau, 0xc7a1u, 0x4f05u, 0xb8e155a179fe5a35uL)
    }
}

interface IDWriteColorGlyphRunEnumerator1Impl : IDWriteColorGlyphRunEnumeratorImpl {
    fun GetCurrentRun_5(colorGlyphRun: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7c5f86dau, 0xc7a1u, 0x4f05u, 0xb8e155a179fe5a35uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x7c5f86dau, 0xc7a1u, 0x4f05u, 0xb8e155a179fe5a35uL), guidOf(0xd31fbe17u, 0xf157u, 0x41a2u, 0x8d24cb779e0560e8uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteColorGlyphRunEnumerator1Impl).MoveNext(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteColorGlyphRunEnumerator1Impl).GetCurrentRun(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteColorGlyphRunEnumerator1Impl).GetCurrentRun_5(a0) } },
            ))
        }
    }
}

private fun abiIDWriteFactory_3(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiIDWriteFactory_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3))

private fun abiIDWriteFactory_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDWriteFactory_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDWriteFactory_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIDWriteFactory_8(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3))

private fun abiIDWriteFactory_9(self: COpaquePointer?, a0: Int, a1: UInt, a2: CPointer<*>?, a3: UInt, a4: Int, a5: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Int, Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1.toInt(), address(a2), a3.toInt(), a4, address(a5))

private fun abiIDWriteFactory_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDWriteFactory_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIDWriteFactory_12(self: COpaquePointer?, a0: Float, a1: Float, a2: Float, a3: Int, a4: Int, a5: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Float, Float, Float, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, a2, a3, a4, address(a5))

private fun abiIDWriteFactory_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDWriteFactory_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDWriteFactory_15(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int, a3: Int, a4: Int, a5: Float, a6: CPointer<*>?, a7: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Long, Int, Int, Int, Float, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2, a3, a4, a5, address(a6), address(a7))

private fun abiIDWriteFactory_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDWriteFactory_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDWriteFactory_18(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: Float, a4: Float, a5: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long, Int, Long, Float, Float, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), a3, a4, address(a5))

private fun abiIDWriteFactory_19(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: Float, a4: Float, a5: Float, a6: CPointer<*>?, a7: Int, a8: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long, Int, Long, Float, Float, Float, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), a3, a4, a5, address(a6), a7, address(a8))

private fun abiIDWriteFactory_20(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIDWriteFactory_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDWriteFactory_22(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: Int, a3: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1), a2, address(a3))

private fun abiIDWriteFactory_23(self: COpaquePointer?, a0: CPointer<*>?, a1: Float, a2: CPointer<*>?, a3: Int, a4: Int, a5: Float, a6: Float, a7: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long, Float, Long, Int, Int, Float, Float, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2), a3, a4, a5, a6, address(a7))

open class IDWriteFactory(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetSystemFontCollection(fontCollection: CPointer<*>?, checkForUpdates: Int): Int = checkHresult(abiIDWriteFactory_3(ptr, fontCollection, checkForUpdates))
    fun GetSystemFontCollection(fontCollection: CValuesRef<*>?, checkForUpdates: Int): Int = memScoped { GetSystemFontCollection(fontCollection?.getPointer(this), checkForUpdates) }
    fun CreateCustomFontCollection(collectionLoader: CPointer<*>?, collectionKey: CPointer<*>?, collectionKeySize: UInt, fontCollection: CPointer<*>?): Int = checkHresult(abiIDWriteFactory_4(ptr, collectionLoader, collectionKey, collectionKeySize, fontCollection))
    fun CreateCustomFontCollection(collectionLoader: CValuesRef<*>?, collectionKey: CValuesRef<*>?, collectionKeySize: UInt, fontCollection: CValuesRef<*>?): Int = memScoped { CreateCustomFontCollection(collectionLoader?.getPointer(this), collectionKey?.getPointer(this), collectionKeySize, fontCollection?.getPointer(this)) }
    fun RegisterFontCollectionLoader(fontCollectionLoader: CPointer<*>?): Int = checkHresult(abiIDWriteFactory_5(ptr, fontCollectionLoader))
    fun RegisterFontCollectionLoader(fontCollectionLoader: CValuesRef<*>?): Int = memScoped { RegisterFontCollectionLoader(fontCollectionLoader?.getPointer(this)) }
    fun UnregisterFontCollectionLoader(fontCollectionLoader: CPointer<*>?): Int = checkHresult(abiIDWriteFactory_6(ptr, fontCollectionLoader))
    fun UnregisterFontCollectionLoader(fontCollectionLoader: CValuesRef<*>?): Int = memScoped { UnregisterFontCollectionLoader(fontCollectionLoader?.getPointer(this)) }
    fun CreateFontFileReference(filePath: CPointer<*>?, lastWriteTime: CPointer<*>?, fontFile: CPointer<*>?): Int = checkHresult(abiIDWriteFactory_7(ptr, filePath, lastWriteTime, fontFile))
    fun CreateFontFileReference(filePath: CValuesRef<*>?, lastWriteTime: CValuesRef<*>?, fontFile: CValuesRef<*>?): Int = memScoped { CreateFontFileReference(filePath?.getPointer(this), lastWriteTime?.getPointer(this), fontFile?.getPointer(this)) }
    fun CreateCustomFontFileReference(fontFileReferenceKey: CPointer<*>?, fontFileReferenceKeySize: UInt, fontFileLoader: CPointer<*>?, fontFile: CPointer<*>?): Int = checkHresult(abiIDWriteFactory_8(ptr, fontFileReferenceKey, fontFileReferenceKeySize, fontFileLoader, fontFile))
    fun CreateCustomFontFileReference(fontFileReferenceKey: CValuesRef<*>?, fontFileReferenceKeySize: UInt, fontFileLoader: CValuesRef<*>?, fontFile: CValuesRef<*>?): Int = memScoped { CreateCustomFontFileReference(fontFileReferenceKey?.getPointer(this), fontFileReferenceKeySize, fontFileLoader?.getPointer(this), fontFile?.getPointer(this)) }
    fun CreateFontFace(fontFaceType: Int, numberOfFiles: UInt, fontFiles: CPointer<*>?, faceIndex: UInt, fontFaceSimulationFlags: Int, fontFace: CPointer<*>?): Int = checkHresult(abiIDWriteFactory_9(ptr, fontFaceType, numberOfFiles, fontFiles, faceIndex, fontFaceSimulationFlags, fontFace))
    fun CreateFontFace(fontFaceType: Int, numberOfFiles: UInt, fontFiles: CValuesRef<*>?, faceIndex: UInt, fontFaceSimulationFlags: Int, fontFace: CValuesRef<*>?): Int = memScoped { CreateFontFace(fontFaceType, numberOfFiles, fontFiles?.getPointer(this), faceIndex, fontFaceSimulationFlags, fontFace?.getPointer(this)) }
    fun CreateRenderingParams(renderingParams: CPointer<*>?): Int = checkHresult(abiIDWriteFactory_10(ptr, renderingParams))
    fun CreateRenderingParams(renderingParams: CValuesRef<*>?): Int = memScoped { CreateRenderingParams(renderingParams?.getPointer(this)) }
    fun CreateMonitorRenderingParams(monitor: CPointer<*>?, renderingParams: CPointer<*>?): Int = checkHresult(abiIDWriteFactory_11(ptr, monitor, renderingParams))
    fun CreateMonitorRenderingParams(monitor: CValuesRef<*>?, renderingParams: CValuesRef<*>?): Int = memScoped { CreateMonitorRenderingParams(monitor?.getPointer(this), renderingParams?.getPointer(this)) }
    fun CreateCustomRenderingParams(gamma: Float, enhancedContrast: Float, clearTypeLevel: Float, pixelGeometry: Int, renderingMode: Int, renderingParams: CPointer<*>?): Int = checkHresult(abiIDWriteFactory_12(ptr, gamma, enhancedContrast, clearTypeLevel, pixelGeometry, renderingMode, renderingParams))
    fun CreateCustomRenderingParams(gamma: Float, enhancedContrast: Float, clearTypeLevel: Float, pixelGeometry: Int, renderingMode: Int, renderingParams: CValuesRef<*>?): Int = memScoped { CreateCustomRenderingParams(gamma, enhancedContrast, clearTypeLevel, pixelGeometry, renderingMode, renderingParams?.getPointer(this)) }
    fun RegisterFontFileLoader(fontFileLoader: CPointer<*>?): Int = checkHresult(abiIDWriteFactory_13(ptr, fontFileLoader))
    fun RegisterFontFileLoader(fontFileLoader: CValuesRef<*>?): Int = memScoped { RegisterFontFileLoader(fontFileLoader?.getPointer(this)) }
    fun UnregisterFontFileLoader(fontFileLoader: CPointer<*>?): Int = checkHresult(abiIDWriteFactory_14(ptr, fontFileLoader))
    fun UnregisterFontFileLoader(fontFileLoader: CValuesRef<*>?): Int = memScoped { UnregisterFontFileLoader(fontFileLoader?.getPointer(this)) }
    fun CreateTextFormat(fontFamilyName: CPointer<*>?, fontCollection: CPointer<*>?, fontWeight: Int, fontStyle: Int, fontStretch: Int, fontSize: Float, localeName: CPointer<*>?, textFormat: CPointer<*>?): Int = checkHresult(abiIDWriteFactory_15(ptr, fontFamilyName, fontCollection, fontWeight, fontStyle, fontStretch, fontSize, localeName, textFormat))
    fun CreateTextFormat(fontFamilyName: CValuesRef<*>?, fontCollection: CValuesRef<*>?, fontWeight: Int, fontStyle: Int, fontStretch: Int, fontSize: Float, localeName: CValuesRef<*>?, textFormat: CValuesRef<*>?): Int = memScoped { CreateTextFormat(fontFamilyName?.getPointer(this), fontCollection?.getPointer(this), fontWeight, fontStyle, fontStretch, fontSize, localeName?.getPointer(this), textFormat?.getPointer(this)) }
    fun CreateTypography(typography: CPointer<*>?): Int = checkHresult(abiIDWriteFactory_16(ptr, typography))
    fun CreateTypography(typography: CValuesRef<*>?): Int = memScoped { CreateTypography(typography?.getPointer(this)) }
    fun GetGdiInterop(gdiInterop: CPointer<*>?): Int = checkHresult(abiIDWriteFactory_17(ptr, gdiInterop))
    fun GetGdiInterop(gdiInterop: CValuesRef<*>?): Int = memScoped { GetGdiInterop(gdiInterop?.getPointer(this)) }
    fun CreateTextLayout(string: CPointer<*>?, stringLength: UInt, textFormat: CPointer<*>?, maxWidth: Float, maxHeight: Float, textLayout: CPointer<*>?): Int = checkHresult(abiIDWriteFactory_18(ptr, string, stringLength, textFormat, maxWidth, maxHeight, textLayout))
    fun CreateTextLayout(string: CValuesRef<*>?, stringLength: UInt, textFormat: CValuesRef<*>?, maxWidth: Float, maxHeight: Float, textLayout: CValuesRef<*>?): Int = memScoped { CreateTextLayout(string?.getPointer(this), stringLength, textFormat?.getPointer(this), maxWidth, maxHeight, textLayout?.getPointer(this)) }
    fun CreateGdiCompatibleTextLayout(string: CPointer<*>?, stringLength: UInt, textFormat: CPointer<*>?, layoutWidth: Float, layoutHeight: Float, pixelsPerDip: Float, transform: CPointer<*>?, useGdiNatural: Int, textLayout: CPointer<*>?): Int = checkHresult(abiIDWriteFactory_19(ptr, string, stringLength, textFormat, layoutWidth, layoutHeight, pixelsPerDip, transform, useGdiNatural, textLayout))
    fun CreateGdiCompatibleTextLayout(string: CValuesRef<*>?, stringLength: UInt, textFormat: CValuesRef<*>?, layoutWidth: Float, layoutHeight: Float, pixelsPerDip: Float, transform: CValuesRef<*>?, useGdiNatural: Int, textLayout: CValuesRef<*>?): Int = memScoped { CreateGdiCompatibleTextLayout(string?.getPointer(this), stringLength, textFormat?.getPointer(this), layoutWidth, layoutHeight, pixelsPerDip, transform?.getPointer(this), useGdiNatural, textLayout?.getPointer(this)) }
    fun CreateEllipsisTrimmingSign(textFormat: CPointer<*>?, trimmingSign: CPointer<*>?): Int = checkHresult(abiIDWriteFactory_20(ptr, textFormat, trimmingSign))
    fun CreateEllipsisTrimmingSign(textFormat: CValuesRef<*>?, trimmingSign: CValuesRef<*>?): Int = memScoped { CreateEllipsisTrimmingSign(textFormat?.getPointer(this), trimmingSign?.getPointer(this)) }
    fun CreateTextAnalyzer(textAnalyzer: CPointer<*>?): Int = checkHresult(abiIDWriteFactory_21(ptr, textAnalyzer))
    fun CreateTextAnalyzer(textAnalyzer: CValuesRef<*>?): Int = memScoped { CreateTextAnalyzer(textAnalyzer?.getPointer(this)) }
    fun CreateNumberSubstitution(substitutionMethod: Int, localeName: CPointer<*>?, ignoreUserOverride: Int, numberSubstitution: CPointer<*>?): Int = checkHresult(abiIDWriteFactory_22(ptr, substitutionMethod, localeName, ignoreUserOverride, numberSubstitution))
    fun CreateNumberSubstitution(substitutionMethod: Int, localeName: CValuesRef<*>?, ignoreUserOverride: Int, numberSubstitution: CValuesRef<*>?): Int = memScoped { CreateNumberSubstitution(substitutionMethod, localeName?.getPointer(this), ignoreUserOverride, numberSubstitution?.getPointer(this)) }
    fun CreateGlyphRunAnalysis(glyphRun: CPointer<*>?, pixelsPerDip: Float, transform: CPointer<*>?, renderingMode: Int, measuringMode: Int, baselineOriginX: Float, baselineOriginY: Float, glyphRunAnalysis: CPointer<*>?): Int = checkHresult(abiIDWriteFactory_23(ptr, glyphRun, pixelsPerDip, transform, renderingMode, measuringMode, baselineOriginX, baselineOriginY, glyphRunAnalysis))
    fun CreateGlyphRunAnalysis(glyphRun: CValuesRef<*>?, pixelsPerDip: Float, transform: CValuesRef<*>?, renderingMode: Int, measuringMode: Int, baselineOriginX: Float, baselineOriginY: Float, glyphRunAnalysis: CValuesRef<*>?): Int = memScoped { CreateGlyphRunAnalysis(glyphRun?.getPointer(this), pixelsPerDip, transform?.getPointer(this), renderingMode, measuringMode, baselineOriginX, baselineOriginY, glyphRunAnalysis?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb859ee5au, 0xd838u, 0x4b5bu, 0xa2e81adc7d93db48uL)
    }
}

interface IDWriteFactoryImpl {
    fun GetSystemFontCollection(fontCollection: COpaquePointer?, checkForUpdates: Int): Int
    fun CreateCustomFontCollection(collectionLoader: COpaquePointer?, collectionKey: COpaquePointer?, collectionKeySize: UInt, fontCollection: COpaquePointer?): Int
    fun RegisterFontCollectionLoader(fontCollectionLoader: COpaquePointer?): Int
    fun UnregisterFontCollectionLoader(fontCollectionLoader: COpaquePointer?): Int
    fun CreateFontFileReference(filePath: COpaquePointer?, lastWriteTime: COpaquePointer?, fontFile: COpaquePointer?): Int
    fun CreateCustomFontFileReference(fontFileReferenceKey: COpaquePointer?, fontFileReferenceKeySize: UInt, fontFileLoader: COpaquePointer?, fontFile: COpaquePointer?): Int
    fun CreateFontFace(fontFaceType: Int, numberOfFiles: UInt, fontFiles: COpaquePointer?, faceIndex: UInt, fontFaceSimulationFlags: Int, fontFace: COpaquePointer?): Int
    fun CreateRenderingParams(renderingParams: COpaquePointer?): Int
    fun CreateMonitorRenderingParams(monitor: COpaquePointer?, renderingParams: COpaquePointer?): Int
    fun CreateCustomRenderingParams(gamma: Float, enhancedContrast: Float, clearTypeLevel: Float, pixelGeometry: Int, renderingMode: Int, renderingParams: COpaquePointer?): Int
    fun RegisterFontFileLoader(fontFileLoader: COpaquePointer?): Int
    fun UnregisterFontFileLoader(fontFileLoader: COpaquePointer?): Int
    fun CreateTextFormat(fontFamilyName: COpaquePointer?, fontCollection: COpaquePointer?, fontWeight: Int, fontStyle: Int, fontStretch: Int, fontSize: Float, localeName: COpaquePointer?, textFormat: COpaquePointer?): Int
    fun CreateTypography(typography: COpaquePointer?): Int
    fun GetGdiInterop(gdiInterop: COpaquePointer?): Int
    fun CreateTextLayout(string: COpaquePointer?, stringLength: UInt, textFormat: COpaquePointer?, maxWidth: Float, maxHeight: Float, textLayout: COpaquePointer?): Int
    fun CreateGdiCompatibleTextLayout(string: COpaquePointer?, stringLength: UInt, textFormat: COpaquePointer?, layoutWidth: Float, layoutHeight: Float, pixelsPerDip: Float, transform: COpaquePointer?, useGdiNatural: Int, textLayout: COpaquePointer?): Int
    fun CreateEllipsisTrimmingSign(textFormat: COpaquePointer?, trimmingSign: COpaquePointer?): Int
    fun CreateTextAnalyzer(textAnalyzer: COpaquePointer?): Int
    fun CreateNumberSubstitution(substitutionMethod: Int, localeName: COpaquePointer?, ignoreUserOverride: Int, numberSubstitution: COpaquePointer?): Int
    fun CreateGlyphRunAnalysis(glyphRun: COpaquePointer?, pixelsPerDip: Float, transform: COpaquePointer?, renderingMode: Int, measuringMode: Int, baselineOriginX: Float, baselineOriginY: Float, glyphRunAnalysis: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb859ee5au, 0xd838u, 0x4b5bu, 0xa2e81adc7d93db48uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb859ee5au, 0xd838u, 0x4b5bu, 0xa2e81adc7d93db48uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IDWriteFactoryImpl).GetSystemFontCollection(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IDWriteFactoryImpl).CreateCustomFontCollection(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFactoryImpl).RegisterFontCollectionLoader(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFactoryImpl).UnregisterFontCollectionLoader(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDWriteFactoryImpl).CreateFontFileReference(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IDWriteFactoryImpl).CreateCustomFontFileReference(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: UInt, a2: COpaquePointer?, a3: UInt, a4: Int, a5: COpaquePointer? -> implemented(self) { (it as IDWriteFactoryImpl).CreateFontFace(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFactoryImpl).CreateRenderingParams(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDWriteFactoryImpl).CreateMonitorRenderingParams(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: Float, a2: Float, a3: Int, a4: Int, a5: COpaquePointer? -> implemented(self) { (it as IDWriteFactoryImpl).CreateCustomRenderingParams(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFactoryImpl).RegisterFontFileLoader(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFactoryImpl).UnregisterFontFileLoader(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int, a3: Int, a4: Int, a5: Float, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IDWriteFactoryImpl).CreateTextFormat(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFactoryImpl).CreateTypography(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFactoryImpl).GetGdiInterop(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: Float, a4: Float, a5: COpaquePointer? -> implemented(self) { (it as IDWriteFactoryImpl).CreateTextLayout(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: Float, a4: Float, a5: Float, a6: COpaquePointer?, a7: Int, a8: COpaquePointer? -> implemented(self) { (it as IDWriteFactoryImpl).CreateGdiCompatibleTextLayout(a0, a1, a2, a3, a4, a5, a6, a7, a8) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDWriteFactoryImpl).CreateEllipsisTrimmingSign(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFactoryImpl).CreateTextAnalyzer(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as IDWriteFactoryImpl).CreateNumberSubstitution(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Float, a2: COpaquePointer?, a3: Int, a4: Int, a5: Float, a6: Float, a7: COpaquePointer? -> implemented(self) { (it as IDWriteFactoryImpl).CreateGlyphRunAnalysis(a0, a1, a2, a3, a4, a5, a6, a7) } },
            ))
        }
    }
}

private fun abiIDWriteFactory1_24(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 24).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiIDWriteFactory1_25(self: COpaquePointer?, a0: Float, a1: Float, a2: Float, a3: Float, a4: Int, a5: Int, a6: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Float, Float, Float, Float, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, a2, a3, a4, a5, address(a6))

open class IDWriteFactory1(ptr: COpaquePointer) : IDWriteFactory(ptr) {
    fun GetEudcFontCollection(fontCollection: CPointer<*>?, checkForUpdates: Int): Int = checkHresult(abiIDWriteFactory1_24(ptr, fontCollection, checkForUpdates))
    fun GetEudcFontCollection(fontCollection: CValuesRef<*>?, checkForUpdates: Int): Int = memScoped { GetEudcFontCollection(fontCollection?.getPointer(this), checkForUpdates) }
    fun CreateCustomRenderingParams_25(gamma: Float, enhancedContrast: Float, enhancedContrastGrayscale: Float, clearTypeLevel: Float, pixelGeometry: Int, renderingMode: Int, renderingParams: CPointer<*>?): Int = checkHresult(abiIDWriteFactory1_25(ptr, gamma, enhancedContrast, enhancedContrastGrayscale, clearTypeLevel, pixelGeometry, renderingMode, renderingParams))
    fun CreateCustomRenderingParams_25(gamma: Float, enhancedContrast: Float, enhancedContrastGrayscale: Float, clearTypeLevel: Float, pixelGeometry: Int, renderingMode: Int, renderingParams: CValuesRef<*>?): Int = memScoped { CreateCustomRenderingParams_25(gamma, enhancedContrast, enhancedContrastGrayscale, clearTypeLevel, pixelGeometry, renderingMode, renderingParams?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x30572f99u, 0xdac6u, 0x41dbu, 0xa16e0486307e606auL)
    }
}

interface IDWriteFactory1Impl : IDWriteFactoryImpl {
    fun GetEudcFontCollection(fontCollection: COpaquePointer?, checkForUpdates: Int): Int
    fun CreateCustomRenderingParams_25(gamma: Float, enhancedContrast: Float, enhancedContrastGrayscale: Float, clearTypeLevel: Float, pixelGeometry: Int, renderingMode: Int, renderingParams: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x30572f99u, 0xdac6u, 0x41dbu, 0xa16e0486307e606auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x30572f99u, 0xdac6u, 0x41dbu, 0xa16e0486307e606auL), guidOf(0xb859ee5au, 0xd838u, 0x4b5bu, 0xa2e81adc7d93db48uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IDWriteFactory1Impl).GetSystemFontCollection(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IDWriteFactory1Impl).CreateCustomFontCollection(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFactory1Impl).RegisterFontCollectionLoader(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFactory1Impl).UnregisterFontCollectionLoader(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDWriteFactory1Impl).CreateFontFileReference(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IDWriteFactory1Impl).CreateCustomFontFileReference(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: UInt, a2: COpaquePointer?, a3: UInt, a4: Int, a5: COpaquePointer? -> implemented(self) { (it as IDWriteFactory1Impl).CreateFontFace(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFactory1Impl).CreateRenderingParams(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDWriteFactory1Impl).CreateMonitorRenderingParams(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: Float, a2: Float, a3: Int, a4: Int, a5: COpaquePointer? -> implemented(self) { (it as IDWriteFactory1Impl).CreateCustomRenderingParams(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFactory1Impl).RegisterFontFileLoader(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFactory1Impl).UnregisterFontFileLoader(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int, a3: Int, a4: Int, a5: Float, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IDWriteFactory1Impl).CreateTextFormat(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFactory1Impl).CreateTypography(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFactory1Impl).GetGdiInterop(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: Float, a4: Float, a5: COpaquePointer? -> implemented(self) { (it as IDWriteFactory1Impl).CreateTextLayout(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: Float, a4: Float, a5: Float, a6: COpaquePointer?, a7: Int, a8: COpaquePointer? -> implemented(self) { (it as IDWriteFactory1Impl).CreateGdiCompatibleTextLayout(a0, a1, a2, a3, a4, a5, a6, a7, a8) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDWriteFactory1Impl).CreateEllipsisTrimmingSign(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFactory1Impl).CreateTextAnalyzer(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as IDWriteFactory1Impl).CreateNumberSubstitution(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Float, a2: COpaquePointer?, a3: Int, a4: Int, a5: Float, a6: Float, a7: COpaquePointer? -> implemented(self) { (it as IDWriteFactory1Impl).CreateGlyphRunAnalysis(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IDWriteFactory1Impl).GetEudcFontCollection(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: Float, a2: Float, a3: Float, a4: Int, a5: Int, a6: COpaquePointer? -> implemented(self) { (it as IDWriteFactory1Impl).CreateCustomRenderingParams_25(a0, a1, a2, a3, a4, a5, a6) } },
            ))
        }
    }
}

private fun abiIDWriteFactory2_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDWriteFactory2_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDWriteFactory2_28(self: COpaquePointer?, a0: Float, a1: Float, a2: CPointer<*>?, a3: CPointer<*>?, a4: Int, a5: CPointer<*>?, a6: UInt, a7: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Float, Float, Long, Long, Int, Long, Int, Long) -> Int>>()!!(address(self), a0, a1, address(a2), address(a3), a4, address(a5), a6.toInt(), address(a7))

private fun abiIDWriteFactory2_29(self: COpaquePointer?, a0: Float, a1: Float, a2: Float, a3: Float, a4: Int, a5: Int, a6: Int, a7: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Float, Float, Float, Float, Int, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, a2, a3, a4, a5, a6, address(a7))

private fun abiIDWriteFactory2_30(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int, a3: Int, a4: Int, a5: Int, a6: Float, a7: Float, a8: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long, Long, Int, Int, Int, Int, Float, Float, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2, a3, a4, a5, a6, a7, address(a8))

open class IDWriteFactory2(ptr: COpaquePointer) : IDWriteFactory1(ptr) {
    fun GetSystemFontFallback(fontFallback: CPointer<*>?): Int = checkHresult(abiIDWriteFactory2_26(ptr, fontFallback))
    fun GetSystemFontFallback(fontFallback: CValuesRef<*>?): Int = memScoped { GetSystemFontFallback(fontFallback?.getPointer(this)) }
    fun CreateFontFallbackBuilder(fontFallbackBuilder: CPointer<*>?): Int = checkHresult(abiIDWriteFactory2_27(ptr, fontFallbackBuilder))
    fun CreateFontFallbackBuilder(fontFallbackBuilder: CValuesRef<*>?): Int = memScoped { CreateFontFallbackBuilder(fontFallbackBuilder?.getPointer(this)) }
    fun TranslateColorGlyphRun(baselineOriginX: Float, baselineOriginY: Float, glyphRun: CPointer<*>?, glyphRunDescription: CPointer<*>?, measuringMode: Int, worldToDeviceTransform: CPointer<*>?, colorPaletteIndex: UInt, colorLayers: CPointer<*>?): Int = checkHresult(abiIDWriteFactory2_28(ptr, baselineOriginX, baselineOriginY, glyphRun, glyphRunDescription, measuringMode, worldToDeviceTransform, colorPaletteIndex, colorLayers))
    fun TranslateColorGlyphRun(baselineOriginX: Float, baselineOriginY: Float, glyphRun: CValuesRef<*>?, glyphRunDescription: CValuesRef<*>?, measuringMode: Int, worldToDeviceTransform: CValuesRef<*>?, colorPaletteIndex: UInt, colorLayers: CValuesRef<*>?): Int = memScoped { TranslateColorGlyphRun(baselineOriginX, baselineOriginY, glyphRun?.getPointer(this), glyphRunDescription?.getPointer(this), measuringMode, worldToDeviceTransform?.getPointer(this), colorPaletteIndex, colorLayers?.getPointer(this)) }
    fun CreateCustomRenderingParams_29(gamma: Float, enhancedContrast: Float, grayscaleEnhancedContrast: Float, clearTypeLevel: Float, pixelGeometry: Int, renderingMode: Int, gridFitMode: Int, renderingParams: CPointer<*>?): Int = checkHresult(abiIDWriteFactory2_29(ptr, gamma, enhancedContrast, grayscaleEnhancedContrast, clearTypeLevel, pixelGeometry, renderingMode, gridFitMode, renderingParams))
    fun CreateCustomRenderingParams_29(gamma: Float, enhancedContrast: Float, grayscaleEnhancedContrast: Float, clearTypeLevel: Float, pixelGeometry: Int, renderingMode: Int, gridFitMode: Int, renderingParams: CValuesRef<*>?): Int = memScoped { CreateCustomRenderingParams_29(gamma, enhancedContrast, grayscaleEnhancedContrast, clearTypeLevel, pixelGeometry, renderingMode, gridFitMode, renderingParams?.getPointer(this)) }
    fun CreateGlyphRunAnalysis_30(glyphRun: CPointer<*>?, transform: CPointer<*>?, renderingMode: Int, measuringMode: Int, gridFitMode: Int, antialiasMode: Int, baselineOriginX: Float, baselineOriginY: Float, glyphRunAnalysis: CPointer<*>?): Int = checkHresult(abiIDWriteFactory2_30(ptr, glyphRun, transform, renderingMode, measuringMode, gridFitMode, antialiasMode, baselineOriginX, baselineOriginY, glyphRunAnalysis))
    fun CreateGlyphRunAnalysis_30(glyphRun: CValuesRef<*>?, transform: CValuesRef<*>?, renderingMode: Int, measuringMode: Int, gridFitMode: Int, antialiasMode: Int, baselineOriginX: Float, baselineOriginY: Float, glyphRunAnalysis: CValuesRef<*>?): Int = memScoped { CreateGlyphRunAnalysis_30(glyphRun?.getPointer(this), transform?.getPointer(this), renderingMode, measuringMode, gridFitMode, antialiasMode, baselineOriginX, baselineOriginY, glyphRunAnalysis?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x439fc60u, 0xca44u, 0x4994u, 0x8dee3a9af7b732ecuL)
    }
}

interface IDWriteFactory2Impl : IDWriteFactory1Impl {
    fun GetSystemFontFallback(fontFallback: COpaquePointer?): Int
    fun CreateFontFallbackBuilder(fontFallbackBuilder: COpaquePointer?): Int
    fun TranslateColorGlyphRun(baselineOriginX: Float, baselineOriginY: Float, glyphRun: COpaquePointer?, glyphRunDescription: COpaquePointer?, measuringMode: Int, worldToDeviceTransform: COpaquePointer?, colorPaletteIndex: UInt, colorLayers: COpaquePointer?): Int
    fun CreateCustomRenderingParams_29(gamma: Float, enhancedContrast: Float, grayscaleEnhancedContrast: Float, clearTypeLevel: Float, pixelGeometry: Int, renderingMode: Int, gridFitMode: Int, renderingParams: COpaquePointer?): Int
    fun CreateGlyphRunAnalysis_30(glyphRun: COpaquePointer?, transform: COpaquePointer?, renderingMode: Int, measuringMode: Int, gridFitMode: Int, antialiasMode: Int, baselineOriginX: Float, baselineOriginY: Float, glyphRunAnalysis: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x439fc60u, 0xca44u, 0x4994u, 0x8dee3a9af7b732ecuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x439fc60u, 0xca44u, 0x4994u, 0x8dee3a9af7b732ecuL), guidOf(0x30572f99u, 0xdac6u, 0x41dbu, 0xa16e0486307e606auL), guidOf(0xb859ee5au, 0xd838u, 0x4b5bu, 0xa2e81adc7d93db48uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IDWriteFactory2Impl).GetSystemFontCollection(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IDWriteFactory2Impl).CreateCustomFontCollection(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFactory2Impl).RegisterFontCollectionLoader(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFactory2Impl).UnregisterFontCollectionLoader(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDWriteFactory2Impl).CreateFontFileReference(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IDWriteFactory2Impl).CreateCustomFontFileReference(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: UInt, a2: COpaquePointer?, a3: UInt, a4: Int, a5: COpaquePointer? -> implemented(self) { (it as IDWriteFactory2Impl).CreateFontFace(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFactory2Impl).CreateRenderingParams(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDWriteFactory2Impl).CreateMonitorRenderingParams(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: Float, a2: Float, a3: Int, a4: Int, a5: COpaquePointer? -> implemented(self) { (it as IDWriteFactory2Impl).CreateCustomRenderingParams(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFactory2Impl).RegisterFontFileLoader(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFactory2Impl).UnregisterFontFileLoader(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int, a3: Int, a4: Int, a5: Float, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IDWriteFactory2Impl).CreateTextFormat(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFactory2Impl).CreateTypography(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFactory2Impl).GetGdiInterop(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: Float, a4: Float, a5: COpaquePointer? -> implemented(self) { (it as IDWriteFactory2Impl).CreateTextLayout(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: Float, a4: Float, a5: Float, a6: COpaquePointer?, a7: Int, a8: COpaquePointer? -> implemented(self) { (it as IDWriteFactory2Impl).CreateGdiCompatibleTextLayout(a0, a1, a2, a3, a4, a5, a6, a7, a8) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDWriteFactory2Impl).CreateEllipsisTrimmingSign(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFactory2Impl).CreateTextAnalyzer(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as IDWriteFactory2Impl).CreateNumberSubstitution(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Float, a2: COpaquePointer?, a3: Int, a4: Int, a5: Float, a6: Float, a7: COpaquePointer? -> implemented(self) { (it as IDWriteFactory2Impl).CreateGlyphRunAnalysis(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IDWriteFactory2Impl).GetEudcFontCollection(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: Float, a2: Float, a3: Float, a4: Int, a5: Int, a6: COpaquePointer? -> implemented(self) { (it as IDWriteFactory2Impl).CreateCustomRenderingParams_25(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFactory2Impl).GetSystemFontFallback(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFactory2Impl).CreateFontFallbackBuilder(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: Float, a2: COpaquePointer?, a3: COpaquePointer?, a4: Int, a5: COpaquePointer?, a6: UInt, a7: COpaquePointer? -> implemented(self) { (it as IDWriteFactory2Impl).TranslateColorGlyphRun(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: Float, a2: Float, a3: Float, a4: Int, a5: Int, a6: Int, a7: COpaquePointer? -> implemented(self) { (it as IDWriteFactory2Impl).CreateCustomRenderingParams_29(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int, a3: Int, a4: Int, a5: Int, a6: Float, a7: Float, a8: COpaquePointer? -> implemented(self) { (it as IDWriteFactory2Impl).CreateGlyphRunAnalysis_30(a0, a1, a2, a3, a4, a5, a6, a7, a8) } },
            ))
        }
    }
}

private fun abiIDWriteFactory3_31(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int, a3: Int, a4: Int, a5: Int, a6: Float, a7: Float, a8: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Long, Long, Int, Int, Int, Int, Float, Float, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2, a3, a4, a5, a6, a7, address(a8))

private fun abiIDWriteFactory3_32(self: COpaquePointer?, a0: Float, a1: Float, a2: Float, a3: Float, a4: Int, a5: Int, a6: Int, a7: CPointer<*>?): Int = method(self, 32).toCPointer<CFunction<(Long, Float, Float, Float, Float, Int, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, a2, a3, a4, a5, a6, address(a7))

private fun abiIDWriteFactory3_33(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: Int, a3: CPointer<*>?): Int = method(self, 33).toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2, address(a3))

private fun abiIDWriteFactory3_34(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: Int, a4: CPointer<*>?): Int = method(self, 34).toCPointer<CFunction<(Long, Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), a3, address(a4))

private fun abiIDWriteFactory3_35(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 35).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDWriteFactory3_36(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 36).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDWriteFactory3_37(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 37).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIDWriteFactory3_38(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: Int): Int = method(self, 38).toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(self), a0, address(a1), a2)

private fun abiIDWriteFactory3_39(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 39).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IDWriteFactory3(ptr: COpaquePointer) : IDWriteFactory2(ptr) {
    fun CreateGlyphRunAnalysis_31(glyphRun: CPointer<*>?, transform: CPointer<*>?, renderingMode: Int, measuringMode: Int, gridFitMode: Int, antialiasMode: Int, baselineOriginX: Float, baselineOriginY: Float, glyphRunAnalysis: CPointer<*>?): Int = checkHresult(abiIDWriteFactory3_31(ptr, glyphRun, transform, renderingMode, measuringMode, gridFitMode, antialiasMode, baselineOriginX, baselineOriginY, glyphRunAnalysis))
    fun CreateGlyphRunAnalysis_31(glyphRun: CValuesRef<*>?, transform: CValuesRef<*>?, renderingMode: Int, measuringMode: Int, gridFitMode: Int, antialiasMode: Int, baselineOriginX: Float, baselineOriginY: Float, glyphRunAnalysis: CValuesRef<*>?): Int = memScoped { CreateGlyphRunAnalysis_31(glyphRun?.getPointer(this), transform?.getPointer(this), renderingMode, measuringMode, gridFitMode, antialiasMode, baselineOriginX, baselineOriginY, glyphRunAnalysis?.getPointer(this)) }
    fun CreateCustomRenderingParams_32(gamma: Float, enhancedContrast: Float, grayscaleEnhancedContrast: Float, clearTypeLevel: Float, pixelGeometry: Int, renderingMode: Int, gridFitMode: Int, renderingParams: CPointer<*>?): Int = checkHresult(abiIDWriteFactory3_32(ptr, gamma, enhancedContrast, grayscaleEnhancedContrast, clearTypeLevel, pixelGeometry, renderingMode, gridFitMode, renderingParams))
    fun CreateCustomRenderingParams_32(gamma: Float, enhancedContrast: Float, grayscaleEnhancedContrast: Float, clearTypeLevel: Float, pixelGeometry: Int, renderingMode: Int, gridFitMode: Int, renderingParams: CValuesRef<*>?): Int = memScoped { CreateCustomRenderingParams_32(gamma, enhancedContrast, grayscaleEnhancedContrast, clearTypeLevel, pixelGeometry, renderingMode, gridFitMode, renderingParams?.getPointer(this)) }
    fun CreateFontFaceReference(fontFile: CPointer<*>?, faceIndex: UInt, fontSimulations: Int, fontFaceReference: CPointer<*>?): Int = checkHresult(abiIDWriteFactory3_33(ptr, fontFile, faceIndex, fontSimulations, fontFaceReference))
    fun CreateFontFaceReference(fontFile: CValuesRef<*>?, faceIndex: UInt, fontSimulations: Int, fontFaceReference: CValuesRef<*>?): Int = memScoped { CreateFontFaceReference(fontFile?.getPointer(this), faceIndex, fontSimulations, fontFaceReference?.getPointer(this)) }
    fun CreateFontFaceReference_34(filePath: CPointer<*>?, lastWriteTime: CPointer<*>?, faceIndex: UInt, fontSimulations: Int, fontFaceReference: CPointer<*>?): Int = checkHresult(abiIDWriteFactory3_34(ptr, filePath, lastWriteTime, faceIndex, fontSimulations, fontFaceReference))
    fun CreateFontFaceReference_34(filePath: CValuesRef<*>?, lastWriteTime: CValuesRef<*>?, faceIndex: UInt, fontSimulations: Int, fontFaceReference: CValuesRef<*>?): Int = memScoped { CreateFontFaceReference_34(filePath?.getPointer(this), lastWriteTime?.getPointer(this), faceIndex, fontSimulations, fontFaceReference?.getPointer(this)) }
    fun GetSystemFontSet(fontSet: CPointer<*>?): Int = checkHresult(abiIDWriteFactory3_35(ptr, fontSet))
    fun GetSystemFontSet(fontSet: CValuesRef<*>?): Int = memScoped { GetSystemFontSet(fontSet?.getPointer(this)) }
    fun CreateFontSetBuilder(fontSetBuilder: CPointer<*>?): Int = checkHresult(abiIDWriteFactory3_36(ptr, fontSetBuilder))
    fun CreateFontSetBuilder(fontSetBuilder: CValuesRef<*>?): Int = memScoped { CreateFontSetBuilder(fontSetBuilder?.getPointer(this)) }
    fun CreateFontCollectionFromFontSet(fontSet: CPointer<*>?, fontCollection: CPointer<*>?): Int = checkHresult(abiIDWriteFactory3_37(ptr, fontSet, fontCollection))
    fun CreateFontCollectionFromFontSet(fontSet: CValuesRef<*>?, fontCollection: CValuesRef<*>?): Int = memScoped { CreateFontCollectionFromFontSet(fontSet?.getPointer(this), fontCollection?.getPointer(this)) }
    fun GetSystemFontCollection_38(includeDownloadableFonts: Int, fontCollection: CPointer<*>?, checkForUpdates: Int): Int = checkHresult(abiIDWriteFactory3_38(ptr, includeDownloadableFonts, fontCollection, checkForUpdates))
    fun GetSystemFontCollection_38(includeDownloadableFonts: Int, fontCollection: CValuesRef<*>?, checkForUpdates: Int): Int = memScoped { GetSystemFontCollection_38(includeDownloadableFonts, fontCollection?.getPointer(this), checkForUpdates) }
    fun GetFontDownloadQueue(fontDownloadQueue: CPointer<*>?): Int = checkHresult(abiIDWriteFactory3_39(ptr, fontDownloadQueue))
    fun GetFontDownloadQueue(fontDownloadQueue: CValuesRef<*>?): Int = memScoped { GetFontDownloadQueue(fontDownloadQueue?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9a1b41c3u, 0xd3bbu, 0x466au, 0x87fcfe67556a3b65uL)
    }
}

interface IDWriteFactory3Impl : IDWriteFactory2Impl {
    fun CreateGlyphRunAnalysis_31(glyphRun: COpaquePointer?, transform: COpaquePointer?, renderingMode: Int, measuringMode: Int, gridFitMode: Int, antialiasMode: Int, baselineOriginX: Float, baselineOriginY: Float, glyphRunAnalysis: COpaquePointer?): Int
    fun CreateCustomRenderingParams_32(gamma: Float, enhancedContrast: Float, grayscaleEnhancedContrast: Float, clearTypeLevel: Float, pixelGeometry: Int, renderingMode: Int, gridFitMode: Int, renderingParams: COpaquePointer?): Int
    fun CreateFontFaceReference(fontFile: COpaquePointer?, faceIndex: UInt, fontSimulations: Int, fontFaceReference: COpaquePointer?): Int
    fun CreateFontFaceReference_34(filePath: COpaquePointer?, lastWriteTime: COpaquePointer?, faceIndex: UInt, fontSimulations: Int, fontFaceReference: COpaquePointer?): Int
    fun GetSystemFontSet(fontSet: COpaquePointer?): Int
    fun CreateFontSetBuilder(fontSetBuilder: COpaquePointer?): Int
    fun CreateFontCollectionFromFontSet(fontSet: COpaquePointer?, fontCollection: COpaquePointer?): Int
    fun GetSystemFontCollection_38(includeDownloadableFonts: Int, fontCollection: COpaquePointer?, checkForUpdates: Int): Int
    fun GetFontDownloadQueue(fontDownloadQueue: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9a1b41c3u, 0xd3bbu, 0x466au, 0x87fcfe67556a3b65uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x9a1b41c3u, 0xd3bbu, 0x466au, 0x87fcfe67556a3b65uL), guidOf(0x439fc60u, 0xca44u, 0x4994u, 0x8dee3a9af7b732ecuL), guidOf(0x30572f99u, 0xdac6u, 0x41dbu, 0xa16e0486307e606auL), guidOf(0xb859ee5au, 0xd838u, 0x4b5bu, 0xa2e81adc7d93db48uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IDWriteFactory3Impl).GetSystemFontCollection(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IDWriteFactory3Impl).CreateCustomFontCollection(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFactory3Impl).RegisterFontCollectionLoader(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFactory3Impl).UnregisterFontCollectionLoader(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDWriteFactory3Impl).CreateFontFileReference(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IDWriteFactory3Impl).CreateCustomFontFileReference(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: UInt, a2: COpaquePointer?, a3: UInt, a4: Int, a5: COpaquePointer? -> implemented(self) { (it as IDWriteFactory3Impl).CreateFontFace(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFactory3Impl).CreateRenderingParams(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDWriteFactory3Impl).CreateMonitorRenderingParams(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: Float, a2: Float, a3: Int, a4: Int, a5: COpaquePointer? -> implemented(self) { (it as IDWriteFactory3Impl).CreateCustomRenderingParams(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFactory3Impl).RegisterFontFileLoader(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFactory3Impl).UnregisterFontFileLoader(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int, a3: Int, a4: Int, a5: Float, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IDWriteFactory3Impl).CreateTextFormat(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFactory3Impl).CreateTypography(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFactory3Impl).GetGdiInterop(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: Float, a4: Float, a5: COpaquePointer? -> implemented(self) { (it as IDWriteFactory3Impl).CreateTextLayout(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: Float, a4: Float, a5: Float, a6: COpaquePointer?, a7: Int, a8: COpaquePointer? -> implemented(self) { (it as IDWriteFactory3Impl).CreateGdiCompatibleTextLayout(a0, a1, a2, a3, a4, a5, a6, a7, a8) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDWriteFactory3Impl).CreateEllipsisTrimmingSign(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFactory3Impl).CreateTextAnalyzer(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as IDWriteFactory3Impl).CreateNumberSubstitution(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Float, a2: COpaquePointer?, a3: Int, a4: Int, a5: Float, a6: Float, a7: COpaquePointer? -> implemented(self) { (it as IDWriteFactory3Impl).CreateGlyphRunAnalysis(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IDWriteFactory3Impl).GetEudcFontCollection(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: Float, a2: Float, a3: Float, a4: Int, a5: Int, a6: COpaquePointer? -> implemented(self) { (it as IDWriteFactory3Impl).CreateCustomRenderingParams_25(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFactory3Impl).GetSystemFontFallback(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFactory3Impl).CreateFontFallbackBuilder(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: Float, a2: COpaquePointer?, a3: COpaquePointer?, a4: Int, a5: COpaquePointer?, a6: UInt, a7: COpaquePointer? -> implemented(self) { (it as IDWriteFactory3Impl).TranslateColorGlyphRun(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: Float, a2: Float, a3: Float, a4: Int, a5: Int, a6: Int, a7: COpaquePointer? -> implemented(self) { (it as IDWriteFactory3Impl).CreateCustomRenderingParams_29(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int, a3: Int, a4: Int, a5: Int, a6: Float, a7: Float, a8: COpaquePointer? -> implemented(self) { (it as IDWriteFactory3Impl).CreateGlyphRunAnalysis_30(a0, a1, a2, a3, a4, a5, a6, a7, a8) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int, a3: Int, a4: Int, a5: Int, a6: Float, a7: Float, a8: COpaquePointer? -> implemented(self) { (it as IDWriteFactory3Impl).CreateGlyphRunAnalysis_31(a0, a1, a2, a3, a4, a5, a6, a7, a8) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: Float, a2: Float, a3: Float, a4: Int, a5: Int, a6: Int, a7: COpaquePointer? -> implemented(self) { (it as IDWriteFactory3Impl).CreateCustomRenderingParams_32(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as IDWriteFactory3Impl).CreateFontFaceReference(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: Int, a4: COpaquePointer? -> implemented(self) { (it as IDWriteFactory3Impl).CreateFontFaceReference_34(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFactory3Impl).GetSystemFontSet(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFactory3Impl).CreateFontSetBuilder(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDWriteFactory3Impl).CreateFontCollectionFromFontSet(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: Int -> implemented(self) { (it as IDWriteFactory3Impl).GetSystemFontCollection_38(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFactory3Impl).GetFontDownloadQueue(a0) } },
            ))
        }
    }
}

private fun abiIDWriteFactory4_40(self: COpaquePointer?, a0: CValue<windows.win32.graphics.direct2d.common.D2D_POINT_2F>, a1: CPointer<*>?, a2: CPointer<*>?, a3: Int, a4: Int, a5: CPointer<*>?, a6: UInt, a7: CPointer<*>?): Int = memScoped { method(self, 40).toCPointer<CFunction<(Long, Long, Long, Long, Int, Int, Long, Int, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.graphics.direct2d.common.D2D_POINT_2F>()), address(a1), address(a2), a3, a4, address(a5), a6.toInt(), address(a7)) }

private fun abiIDWriteFactory4_41(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<windows.win32.graphics.direct2d.common.D2D_POINT_2F>, a2: CPointer<*>?): Int = memScoped { method(self, 41).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<windows.win32.graphics.direct2d.common.D2D_POINT_2F>()), address(a2)) }

private fun abiIDWriteFactory4_42(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CValue<windows.win32.graphics.direct2d.common.D2D_POINT_2F>, a3: CPointer<*>?, a4: CPointer<*>?): Int = memScoped { method(self, 42).toCPointer<CFunction<(Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1, byValue(a2.getPointer(this), sizeOf<windows.win32.graphics.direct2d.common.D2D_POINT_2F>()), address(a3), address(a4)) }

open class IDWriteFactory4(ptr: COpaquePointer) : IDWriteFactory3(ptr) {
    fun TranslateColorGlyphRun_40(baselineOrigin: CValue<windows.win32.graphics.direct2d.common.D2D_POINT_2F>, glyphRun: CPointer<*>?, glyphRunDescription: CPointer<*>?, desiredGlyphImageFormats: Int, measuringMode: Int, worldAndDpiTransform: CPointer<*>?, colorPaletteIndex: UInt, colorLayers: CPointer<*>?): Int = checkHresult(abiIDWriteFactory4_40(ptr, baselineOrigin, glyphRun, glyphRunDescription, desiredGlyphImageFormats, measuringMode, worldAndDpiTransform, colorPaletteIndex, colorLayers))
    fun TranslateColorGlyphRun_40(baselineOrigin: CValue<windows.win32.graphics.direct2d.common.D2D_POINT_2F>, glyphRun: CValuesRef<*>?, glyphRunDescription: CValuesRef<*>?, desiredGlyphImageFormats: Int, measuringMode: Int, worldAndDpiTransform: CValuesRef<*>?, colorPaletteIndex: UInt, colorLayers: CValuesRef<*>?): Int = memScoped { TranslateColorGlyphRun_40(baselineOrigin, glyphRun?.getPointer(this), glyphRunDescription?.getPointer(this), desiredGlyphImageFormats, measuringMode, worldAndDpiTransform?.getPointer(this), colorPaletteIndex, colorLayers?.getPointer(this)) }
    fun ComputeGlyphOrigins(glyphRun: CPointer<*>?, baselineOrigin: CValue<windows.win32.graphics.direct2d.common.D2D_POINT_2F>, glyphOrigins: CPointer<*>?): Int = checkHresult(abiIDWriteFactory4_41(ptr, glyphRun, baselineOrigin, glyphOrigins))
    fun ComputeGlyphOrigins(glyphRun: CValuesRef<*>?, baselineOrigin: CValue<windows.win32.graphics.direct2d.common.D2D_POINT_2F>, glyphOrigins: CValuesRef<*>?): Int = memScoped { ComputeGlyphOrigins(glyphRun?.getPointer(this), baselineOrigin, glyphOrigins?.getPointer(this)) }
    fun ComputeGlyphOrigins_42(glyphRun: CPointer<*>?, measuringMode: Int, baselineOrigin: CValue<windows.win32.graphics.direct2d.common.D2D_POINT_2F>, worldAndDpiTransform: CPointer<*>?, glyphOrigins: CPointer<*>?): Int = checkHresult(abiIDWriteFactory4_42(ptr, glyphRun, measuringMode, baselineOrigin, worldAndDpiTransform, glyphOrigins))
    fun ComputeGlyphOrigins_42(glyphRun: CValuesRef<*>?, measuringMode: Int, baselineOrigin: CValue<windows.win32.graphics.direct2d.common.D2D_POINT_2F>, worldAndDpiTransform: CValuesRef<*>?, glyphOrigins: CValuesRef<*>?): Int = memScoped { ComputeGlyphOrigins_42(glyphRun?.getPointer(this), measuringMode, baselineOrigin, worldAndDpiTransform?.getPointer(this), glyphOrigins?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4b0b5bd3u, 0x797u, 0x4549u, 0x8ac5fe915cc53856uL)
    }
}

interface IDWriteFactory4Impl : IDWriteFactory3Impl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4b0b5bd3u, 0x797u, 0x4549u, 0x8ac5fe915cc53856uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x4b0b5bd3u, 0x797u, 0x4549u, 0x8ac5fe915cc53856uL), guidOf(0x9a1b41c3u, 0xd3bbu, 0x466au, 0x87fcfe67556a3b65uL), guidOf(0x439fc60u, 0xca44u, 0x4994u, 0x8dee3a9af7b732ecuL), guidOf(0x30572f99u, 0xdac6u, 0x41dbu, 0xa16e0486307e606auL), guidOf(0xb859ee5au, 0xd838u, 0x4b5bu, 0xa2e81adc7d93db48uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IDWriteFactory4Impl).GetSystemFontCollection(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IDWriteFactory4Impl).CreateCustomFontCollection(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFactory4Impl).RegisterFontCollectionLoader(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFactory4Impl).UnregisterFontCollectionLoader(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDWriteFactory4Impl).CreateFontFileReference(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IDWriteFactory4Impl).CreateCustomFontFileReference(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: UInt, a2: COpaquePointer?, a3: UInt, a4: Int, a5: COpaquePointer? -> implemented(self) { (it as IDWriteFactory4Impl).CreateFontFace(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFactory4Impl).CreateRenderingParams(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDWriteFactory4Impl).CreateMonitorRenderingParams(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: Float, a2: Float, a3: Int, a4: Int, a5: COpaquePointer? -> implemented(self) { (it as IDWriteFactory4Impl).CreateCustomRenderingParams(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFactory4Impl).RegisterFontFileLoader(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFactory4Impl).UnregisterFontFileLoader(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int, a3: Int, a4: Int, a5: Float, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IDWriteFactory4Impl).CreateTextFormat(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFactory4Impl).CreateTypography(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFactory4Impl).GetGdiInterop(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: Float, a4: Float, a5: COpaquePointer? -> implemented(self) { (it as IDWriteFactory4Impl).CreateTextLayout(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: Float, a4: Float, a5: Float, a6: COpaquePointer?, a7: Int, a8: COpaquePointer? -> implemented(self) { (it as IDWriteFactory4Impl).CreateGdiCompatibleTextLayout(a0, a1, a2, a3, a4, a5, a6, a7, a8) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDWriteFactory4Impl).CreateEllipsisTrimmingSign(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFactory4Impl).CreateTextAnalyzer(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as IDWriteFactory4Impl).CreateNumberSubstitution(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Float, a2: COpaquePointer?, a3: Int, a4: Int, a5: Float, a6: Float, a7: COpaquePointer? -> implemented(self) { (it as IDWriteFactory4Impl).CreateGlyphRunAnalysis(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IDWriteFactory4Impl).GetEudcFontCollection(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: Float, a2: Float, a3: Float, a4: Int, a5: Int, a6: COpaquePointer? -> implemented(self) { (it as IDWriteFactory4Impl).CreateCustomRenderingParams_25(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFactory4Impl).GetSystemFontFallback(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFactory4Impl).CreateFontFallbackBuilder(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: Float, a2: COpaquePointer?, a3: COpaquePointer?, a4: Int, a5: COpaquePointer?, a6: UInt, a7: COpaquePointer? -> implemented(self) { (it as IDWriteFactory4Impl).TranslateColorGlyphRun(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: Float, a2: Float, a3: Float, a4: Int, a5: Int, a6: Int, a7: COpaquePointer? -> implemented(self) { (it as IDWriteFactory4Impl).CreateCustomRenderingParams_29(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int, a3: Int, a4: Int, a5: Int, a6: Float, a7: Float, a8: COpaquePointer? -> implemented(self) { (it as IDWriteFactory4Impl).CreateGlyphRunAnalysis_30(a0, a1, a2, a3, a4, a5, a6, a7, a8) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int, a3: Int, a4: Int, a5: Int, a6: Float, a7: Float, a8: COpaquePointer? -> implemented(self) { (it as IDWriteFactory4Impl).CreateGlyphRunAnalysis_31(a0, a1, a2, a3, a4, a5, a6, a7, a8) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: Float, a2: Float, a3: Float, a4: Int, a5: Int, a6: Int, a7: COpaquePointer? -> implemented(self) { (it as IDWriteFactory4Impl).CreateCustomRenderingParams_32(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as IDWriteFactory4Impl).CreateFontFaceReference(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: Int, a4: COpaquePointer? -> implemented(self) { (it as IDWriteFactory4Impl).CreateFontFaceReference_34(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFactory4Impl).GetSystemFontSet(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFactory4Impl).CreateFontSetBuilder(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDWriteFactory4Impl).CreateFontCollectionFromFontSet(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: Int -> implemented(self) { (it as IDWriteFactory4Impl).GetSystemFontCollection_38(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFactory4Impl).GetFontDownloadQueue(a0) } },
                null,
                null,
                null,
            ))
        }
    }
}

private fun abiIDWriteFactory5_43(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 43).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDWriteFactory5_44(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 44).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDWriteFactory5_45(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 45).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIDWriteFactory5_46(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 46).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIDWriteFactory5_47(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?): Int = method(self, 47).toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1), a2.toInt(), address(a3))

open class IDWriteFactory5(ptr: COpaquePointer) : IDWriteFactory4(ptr) {
    fun CreateFontSetBuilder_43(fontSetBuilder: CPointer<*>?): Int = checkHresult(abiIDWriteFactory5_43(ptr, fontSetBuilder))
    fun CreateFontSetBuilder_43(fontSetBuilder: CValuesRef<*>?): Int = memScoped { CreateFontSetBuilder_43(fontSetBuilder?.getPointer(this)) }
    fun CreateInMemoryFontFileLoader(newLoader: CPointer<*>?): Int = checkHresult(abiIDWriteFactory5_44(ptr, newLoader))
    fun CreateInMemoryFontFileLoader(newLoader: CValuesRef<*>?): Int = memScoped { CreateInMemoryFontFileLoader(newLoader?.getPointer(this)) }
    fun CreateHttpFontFileLoader(referrerUrl: CPointer<*>?, extraHeaders: CPointer<*>?, newLoader: CPointer<*>?): Int = checkHresult(abiIDWriteFactory5_45(ptr, referrerUrl, extraHeaders, newLoader))
    fun CreateHttpFontFileLoader(referrerUrl: CValuesRef<*>?, extraHeaders: CValuesRef<*>?, newLoader: CValuesRef<*>?): Int = memScoped { CreateHttpFontFileLoader(referrerUrl?.getPointer(this), extraHeaders?.getPointer(this), newLoader?.getPointer(this)) }
    fun AnalyzeContainerType(fileData: CPointer<*>?, fileDataSize: UInt): Int = abiIDWriteFactory5_46(ptr, fileData, fileDataSize)
    fun AnalyzeContainerType(fileData: CValuesRef<*>?, fileDataSize: UInt): Int = memScoped { AnalyzeContainerType(fileData?.getPointer(this), fileDataSize) }
    fun UnpackFontFile(containerType: Int, fileData: CPointer<*>?, fileDataSize: UInt, unpackedFontStream: CPointer<*>?): Int = checkHresult(abiIDWriteFactory5_47(ptr, containerType, fileData, fileDataSize, unpackedFontStream))
    fun UnpackFontFile(containerType: Int, fileData: CValuesRef<*>?, fileDataSize: UInt, unpackedFontStream: CValuesRef<*>?): Int = memScoped { UnpackFontFile(containerType, fileData?.getPointer(this), fileDataSize, unpackedFontStream?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x958db99au, 0xbe2au, 0x4f09u, 0xaf7d65189803d1d3uL)
    }
}

interface IDWriteFactory5Impl : IDWriteFactory4Impl {
    fun CreateFontSetBuilder_43(fontSetBuilder: COpaquePointer?): Int
    fun CreateInMemoryFontFileLoader(newLoader: COpaquePointer?): Int
    fun CreateHttpFontFileLoader(referrerUrl: COpaquePointer?, extraHeaders: COpaquePointer?, newLoader: COpaquePointer?): Int
    fun AnalyzeContainerType(fileData: COpaquePointer?, fileDataSize: UInt): Int
    fun UnpackFontFile(containerType: Int, fileData: COpaquePointer?, fileDataSize: UInt, unpackedFontStream: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x958db99au, 0xbe2au, 0x4f09u, 0xaf7d65189803d1d3uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x958db99au, 0xbe2au, 0x4f09u, 0xaf7d65189803d1d3uL), guidOf(0x4b0b5bd3u, 0x797u, 0x4549u, 0x8ac5fe915cc53856uL), guidOf(0x9a1b41c3u, 0xd3bbu, 0x466au, 0x87fcfe67556a3b65uL), guidOf(0x439fc60u, 0xca44u, 0x4994u, 0x8dee3a9af7b732ecuL), guidOf(0x30572f99u, 0xdac6u, 0x41dbu, 0xa16e0486307e606auL), guidOf(0xb859ee5au, 0xd838u, 0x4b5bu, 0xa2e81adc7d93db48uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IDWriteFactory5Impl).GetSystemFontCollection(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IDWriteFactory5Impl).CreateCustomFontCollection(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFactory5Impl).RegisterFontCollectionLoader(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFactory5Impl).UnregisterFontCollectionLoader(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDWriteFactory5Impl).CreateFontFileReference(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IDWriteFactory5Impl).CreateCustomFontFileReference(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: UInt, a2: COpaquePointer?, a3: UInt, a4: Int, a5: COpaquePointer? -> implemented(self) { (it as IDWriteFactory5Impl).CreateFontFace(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFactory5Impl).CreateRenderingParams(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDWriteFactory5Impl).CreateMonitorRenderingParams(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: Float, a2: Float, a3: Int, a4: Int, a5: COpaquePointer? -> implemented(self) { (it as IDWriteFactory5Impl).CreateCustomRenderingParams(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFactory5Impl).RegisterFontFileLoader(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFactory5Impl).UnregisterFontFileLoader(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int, a3: Int, a4: Int, a5: Float, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IDWriteFactory5Impl).CreateTextFormat(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFactory5Impl).CreateTypography(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFactory5Impl).GetGdiInterop(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: Float, a4: Float, a5: COpaquePointer? -> implemented(self) { (it as IDWriteFactory5Impl).CreateTextLayout(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: Float, a4: Float, a5: Float, a6: COpaquePointer?, a7: Int, a8: COpaquePointer? -> implemented(self) { (it as IDWriteFactory5Impl).CreateGdiCompatibleTextLayout(a0, a1, a2, a3, a4, a5, a6, a7, a8) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDWriteFactory5Impl).CreateEllipsisTrimmingSign(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFactory5Impl).CreateTextAnalyzer(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as IDWriteFactory5Impl).CreateNumberSubstitution(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Float, a2: COpaquePointer?, a3: Int, a4: Int, a5: Float, a6: Float, a7: COpaquePointer? -> implemented(self) { (it as IDWriteFactory5Impl).CreateGlyphRunAnalysis(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IDWriteFactory5Impl).GetEudcFontCollection(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: Float, a2: Float, a3: Float, a4: Int, a5: Int, a6: COpaquePointer? -> implemented(self) { (it as IDWriteFactory5Impl).CreateCustomRenderingParams_25(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFactory5Impl).GetSystemFontFallback(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFactory5Impl).CreateFontFallbackBuilder(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: Float, a2: COpaquePointer?, a3: COpaquePointer?, a4: Int, a5: COpaquePointer?, a6: UInt, a7: COpaquePointer? -> implemented(self) { (it as IDWriteFactory5Impl).TranslateColorGlyphRun(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: Float, a2: Float, a3: Float, a4: Int, a5: Int, a6: Int, a7: COpaquePointer? -> implemented(self) { (it as IDWriteFactory5Impl).CreateCustomRenderingParams_29(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int, a3: Int, a4: Int, a5: Int, a6: Float, a7: Float, a8: COpaquePointer? -> implemented(self) { (it as IDWriteFactory5Impl).CreateGlyphRunAnalysis_30(a0, a1, a2, a3, a4, a5, a6, a7, a8) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int, a3: Int, a4: Int, a5: Int, a6: Float, a7: Float, a8: COpaquePointer? -> implemented(self) { (it as IDWriteFactory5Impl).CreateGlyphRunAnalysis_31(a0, a1, a2, a3, a4, a5, a6, a7, a8) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: Float, a2: Float, a3: Float, a4: Int, a5: Int, a6: Int, a7: COpaquePointer? -> implemented(self) { (it as IDWriteFactory5Impl).CreateCustomRenderingParams_32(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as IDWriteFactory5Impl).CreateFontFaceReference(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: Int, a4: COpaquePointer? -> implemented(self) { (it as IDWriteFactory5Impl).CreateFontFaceReference_34(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFactory5Impl).GetSystemFontSet(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFactory5Impl).CreateFontSetBuilder(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDWriteFactory5Impl).CreateFontCollectionFromFontSet(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: Int -> implemented(self) { (it as IDWriteFactory5Impl).GetSystemFontCollection_38(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFactory5Impl).GetFontDownloadQueue(a0) } },
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFactory5Impl).CreateFontSetBuilder_43(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFactory5Impl).CreateInMemoryFontFileLoader(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDWriteFactory5Impl).CreateHttpFontFileLoader(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IDWriteFactory5Impl).AnalyzeContainerType(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IDWriteFactory5Impl).UnpackFontFile(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIDWriteFactory6_48(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: Int, a3: CPointer<*>?, a4: UInt, a5: CPointer<*>?): Int = method(self, 48).toCPointer<CFunction<(Long, Long, Int, Int, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2, address(a3), a4.toInt(), address(a5))

private fun abiIDWriteFactory6_49(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 49).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiIDWriteFactory6_50(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 50).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIDWriteFactory6_51(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?): Int = method(self, 51).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

private fun abiIDWriteFactory6_52(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 52).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIDWriteFactory6_53(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 53).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDWriteFactory6_54(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: UInt, a4: Float, a5: CPointer<*>?, a6: CPointer<*>?): Int = method(self, 54).toCPointer<CFunction<(Long, Long, Long, Long, Int, Float, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), a3.toInt(), a4, address(a5), address(a6))

open class IDWriteFactory6(ptr: COpaquePointer) : IDWriteFactory5(ptr) {
    fun CreateFontFaceReference_48(fontFile: CPointer<*>?, faceIndex: UInt, fontSimulations: Int, fontAxisValues: CPointer<*>?, fontAxisValueCount: UInt, fontFaceReference: CPointer<*>?): Int = checkHresult(abiIDWriteFactory6_48(ptr, fontFile, faceIndex, fontSimulations, fontAxisValues, fontAxisValueCount, fontFaceReference))
    fun CreateFontFaceReference_48(fontFile: CValuesRef<*>?, faceIndex: UInt, fontSimulations: Int, fontAxisValues: CValuesRef<*>?, fontAxisValueCount: UInt, fontFaceReference: CValuesRef<*>?): Int = memScoped { CreateFontFaceReference_48(fontFile?.getPointer(this), faceIndex, fontSimulations, fontAxisValues?.getPointer(this), fontAxisValueCount, fontFaceReference?.getPointer(this)) }
    fun CreateFontResource(fontFile: CPointer<*>?, faceIndex: UInt, fontResource: CPointer<*>?): Int = checkHresult(abiIDWriteFactory6_49(ptr, fontFile, faceIndex, fontResource))
    fun CreateFontResource(fontFile: CValuesRef<*>?, faceIndex: UInt, fontResource: CValuesRef<*>?): Int = memScoped { CreateFontResource(fontFile?.getPointer(this), faceIndex, fontResource?.getPointer(this)) }
    fun GetSystemFontSet_50(includeDownloadableFonts: Int, fontSet: CPointer<*>?): Int = checkHresult(abiIDWriteFactory6_50(ptr, includeDownloadableFonts, fontSet))
    fun GetSystemFontSet_50(includeDownloadableFonts: Int, fontSet: CValuesRef<*>?): Int = memScoped { GetSystemFontSet_50(includeDownloadableFonts, fontSet?.getPointer(this)) }
    fun GetSystemFontCollection_51(includeDownloadableFonts: Int, fontFamilyModel: Int, fontCollection: CPointer<*>?): Int = checkHresult(abiIDWriteFactory6_51(ptr, includeDownloadableFonts, fontFamilyModel, fontCollection))
    fun GetSystemFontCollection_51(includeDownloadableFonts: Int, fontFamilyModel: Int, fontCollection: CValuesRef<*>?): Int = memScoped { GetSystemFontCollection_51(includeDownloadableFonts, fontFamilyModel, fontCollection?.getPointer(this)) }
    fun CreateFontCollectionFromFontSet_52(fontSet: CPointer<*>?, fontFamilyModel: Int, fontCollection: CPointer<*>?): Int = checkHresult(abiIDWriteFactory6_52(ptr, fontSet, fontFamilyModel, fontCollection))
    fun CreateFontCollectionFromFontSet_52(fontSet: CValuesRef<*>?, fontFamilyModel: Int, fontCollection: CValuesRef<*>?): Int = memScoped { CreateFontCollectionFromFontSet_52(fontSet?.getPointer(this), fontFamilyModel, fontCollection?.getPointer(this)) }
    fun CreateFontSetBuilder_53(fontSetBuilder: CPointer<*>?): Int = checkHresult(abiIDWriteFactory6_53(ptr, fontSetBuilder))
    fun CreateFontSetBuilder_53(fontSetBuilder: CValuesRef<*>?): Int = memScoped { CreateFontSetBuilder_53(fontSetBuilder?.getPointer(this)) }
    fun CreateTextFormat_54(fontFamilyName: CPointer<*>?, fontCollection: CPointer<*>?, fontAxisValues: CPointer<*>?, fontAxisValueCount: UInt, fontSize: Float, localeName: CPointer<*>?, textFormat: CPointer<*>?): Int = checkHresult(abiIDWriteFactory6_54(ptr, fontFamilyName, fontCollection, fontAxisValues, fontAxisValueCount, fontSize, localeName, textFormat))
    fun CreateTextFormat_54(fontFamilyName: CValuesRef<*>?, fontCollection: CValuesRef<*>?, fontAxisValues: CValuesRef<*>?, fontAxisValueCount: UInt, fontSize: Float, localeName: CValuesRef<*>?, textFormat: CValuesRef<*>?): Int = memScoped { CreateTextFormat_54(fontFamilyName?.getPointer(this), fontCollection?.getPointer(this), fontAxisValues?.getPointer(this), fontAxisValueCount, fontSize, localeName?.getPointer(this), textFormat?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf3744d80u, 0x21f7u, 0x42ebu, 0xb35d995bc72fc223uL)
    }
}

interface IDWriteFactory6Impl : IDWriteFactory5Impl {
    fun CreateFontFaceReference_48(fontFile: COpaquePointer?, faceIndex: UInt, fontSimulations: Int, fontAxisValues: COpaquePointer?, fontAxisValueCount: UInt, fontFaceReference: COpaquePointer?): Int
    fun CreateFontResource(fontFile: COpaquePointer?, faceIndex: UInt, fontResource: COpaquePointer?): Int
    fun GetSystemFontSet_50(includeDownloadableFonts: Int, fontSet: COpaquePointer?): Int
    fun GetSystemFontCollection_51(includeDownloadableFonts: Int, fontFamilyModel: Int, fontCollection: COpaquePointer?): Int
    fun CreateFontCollectionFromFontSet_52(fontSet: COpaquePointer?, fontFamilyModel: Int, fontCollection: COpaquePointer?): Int
    fun CreateFontSetBuilder_53(fontSetBuilder: COpaquePointer?): Int
    fun CreateTextFormat_54(fontFamilyName: COpaquePointer?, fontCollection: COpaquePointer?, fontAxisValues: COpaquePointer?, fontAxisValueCount: UInt, fontSize: Float, localeName: COpaquePointer?, textFormat: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf3744d80u, 0x21f7u, 0x42ebu, 0xb35d995bc72fc223uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf3744d80u, 0x21f7u, 0x42ebu, 0xb35d995bc72fc223uL), guidOf(0x958db99au, 0xbe2au, 0x4f09u, 0xaf7d65189803d1d3uL), guidOf(0x4b0b5bd3u, 0x797u, 0x4549u, 0x8ac5fe915cc53856uL), guidOf(0x9a1b41c3u, 0xd3bbu, 0x466au, 0x87fcfe67556a3b65uL), guidOf(0x439fc60u, 0xca44u, 0x4994u, 0x8dee3a9af7b732ecuL), guidOf(0x30572f99u, 0xdac6u, 0x41dbu, 0xa16e0486307e606auL), guidOf(0xb859ee5au, 0xd838u, 0x4b5bu, 0xa2e81adc7d93db48uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IDWriteFactory6Impl).GetSystemFontCollection(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IDWriteFactory6Impl).CreateCustomFontCollection(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFactory6Impl).RegisterFontCollectionLoader(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFactory6Impl).UnregisterFontCollectionLoader(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDWriteFactory6Impl).CreateFontFileReference(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IDWriteFactory6Impl).CreateCustomFontFileReference(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: UInt, a2: COpaquePointer?, a3: UInt, a4: Int, a5: COpaquePointer? -> implemented(self) { (it as IDWriteFactory6Impl).CreateFontFace(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFactory6Impl).CreateRenderingParams(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDWriteFactory6Impl).CreateMonitorRenderingParams(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: Float, a2: Float, a3: Int, a4: Int, a5: COpaquePointer? -> implemented(self) { (it as IDWriteFactory6Impl).CreateCustomRenderingParams(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFactory6Impl).RegisterFontFileLoader(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFactory6Impl).UnregisterFontFileLoader(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int, a3: Int, a4: Int, a5: Float, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IDWriteFactory6Impl).CreateTextFormat(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFactory6Impl).CreateTypography(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFactory6Impl).GetGdiInterop(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: Float, a4: Float, a5: COpaquePointer? -> implemented(self) { (it as IDWriteFactory6Impl).CreateTextLayout(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: Float, a4: Float, a5: Float, a6: COpaquePointer?, a7: Int, a8: COpaquePointer? -> implemented(self) { (it as IDWriteFactory6Impl).CreateGdiCompatibleTextLayout(a0, a1, a2, a3, a4, a5, a6, a7, a8) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDWriteFactory6Impl).CreateEllipsisTrimmingSign(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFactory6Impl).CreateTextAnalyzer(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as IDWriteFactory6Impl).CreateNumberSubstitution(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Float, a2: COpaquePointer?, a3: Int, a4: Int, a5: Float, a6: Float, a7: COpaquePointer? -> implemented(self) { (it as IDWriteFactory6Impl).CreateGlyphRunAnalysis(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IDWriteFactory6Impl).GetEudcFontCollection(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: Float, a2: Float, a3: Float, a4: Int, a5: Int, a6: COpaquePointer? -> implemented(self) { (it as IDWriteFactory6Impl).CreateCustomRenderingParams_25(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFactory6Impl).GetSystemFontFallback(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFactory6Impl).CreateFontFallbackBuilder(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: Float, a2: COpaquePointer?, a3: COpaquePointer?, a4: Int, a5: COpaquePointer?, a6: UInt, a7: COpaquePointer? -> implemented(self) { (it as IDWriteFactory6Impl).TranslateColorGlyphRun(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: Float, a2: Float, a3: Float, a4: Int, a5: Int, a6: Int, a7: COpaquePointer? -> implemented(self) { (it as IDWriteFactory6Impl).CreateCustomRenderingParams_29(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int, a3: Int, a4: Int, a5: Int, a6: Float, a7: Float, a8: COpaquePointer? -> implemented(self) { (it as IDWriteFactory6Impl).CreateGlyphRunAnalysis_30(a0, a1, a2, a3, a4, a5, a6, a7, a8) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int, a3: Int, a4: Int, a5: Int, a6: Float, a7: Float, a8: COpaquePointer? -> implemented(self) { (it as IDWriteFactory6Impl).CreateGlyphRunAnalysis_31(a0, a1, a2, a3, a4, a5, a6, a7, a8) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: Float, a2: Float, a3: Float, a4: Int, a5: Int, a6: Int, a7: COpaquePointer? -> implemented(self) { (it as IDWriteFactory6Impl).CreateCustomRenderingParams_32(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as IDWriteFactory6Impl).CreateFontFaceReference(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: Int, a4: COpaquePointer? -> implemented(self) { (it as IDWriteFactory6Impl).CreateFontFaceReference_34(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFactory6Impl).GetSystemFontSet(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFactory6Impl).CreateFontSetBuilder(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDWriteFactory6Impl).CreateFontCollectionFromFontSet(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: Int -> implemented(self) { (it as IDWriteFactory6Impl).GetSystemFontCollection_38(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFactory6Impl).GetFontDownloadQueue(a0) } },
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFactory6Impl).CreateFontSetBuilder_43(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFactory6Impl).CreateInMemoryFontFileLoader(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDWriteFactory6Impl).CreateHttpFontFileLoader(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IDWriteFactory6Impl).AnalyzeContainerType(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IDWriteFactory6Impl).UnpackFontFile(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: Int, a3: COpaquePointer?, a4: UInt, a5: COpaquePointer? -> implemented(self) { (it as IDWriteFactory6Impl).CreateFontFaceReference_48(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDWriteFactory6Impl).CreateFontResource(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IDWriteFactory6Impl).GetSystemFontSet_50(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IDWriteFactory6Impl).GetSystemFontCollection_51(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IDWriteFactory6Impl).CreateFontCollectionFromFontSet_52(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFactory6Impl).CreateFontSetBuilder_53(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt, a4: Float, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as IDWriteFactory6Impl).CreateTextFormat_54(a0, a1, a2, a3, a4, a5, a6) } },
            ))
        }
    }
}

private fun abiIDWriteFactory7_55(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 55).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIDWriteFactory7_56(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?): Int = method(self, 56).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

open class IDWriteFactory7(ptr: COpaquePointer) : IDWriteFactory6(ptr) {
    fun GetSystemFontSet_55(includeDownloadableFonts: Int, fontSet: CPointer<*>?): Int = checkHresult(abiIDWriteFactory7_55(ptr, includeDownloadableFonts, fontSet))
    fun GetSystemFontSet_55(includeDownloadableFonts: Int, fontSet: CValuesRef<*>?): Int = memScoped { GetSystemFontSet_55(includeDownloadableFonts, fontSet?.getPointer(this)) }
    fun GetSystemFontCollection_56(includeDownloadableFonts: Int, fontFamilyModel: Int, fontCollection: CPointer<*>?): Int = checkHresult(abiIDWriteFactory7_56(ptr, includeDownloadableFonts, fontFamilyModel, fontCollection))
    fun GetSystemFontCollection_56(includeDownloadableFonts: Int, fontFamilyModel: Int, fontCollection: CValuesRef<*>?): Int = memScoped { GetSystemFontCollection_56(includeDownloadableFonts, fontFamilyModel, fontCollection?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x35d0e0b3u, 0x9076u, 0x4d2eu, 0xa016a91b568a06b4uL)
    }
}

interface IDWriteFactory7Impl : IDWriteFactory6Impl {
    fun GetSystemFontSet_55(includeDownloadableFonts: Int, fontSet: COpaquePointer?): Int
    fun GetSystemFontCollection_56(includeDownloadableFonts: Int, fontFamilyModel: Int, fontCollection: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x35d0e0b3u, 0x9076u, 0x4d2eu, 0xa016a91b568a06b4uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x35d0e0b3u, 0x9076u, 0x4d2eu, 0xa016a91b568a06b4uL), guidOf(0xf3744d80u, 0x21f7u, 0x42ebu, 0xb35d995bc72fc223uL), guidOf(0x958db99au, 0xbe2au, 0x4f09u, 0xaf7d65189803d1d3uL), guidOf(0x4b0b5bd3u, 0x797u, 0x4549u, 0x8ac5fe915cc53856uL), guidOf(0x9a1b41c3u, 0xd3bbu, 0x466au, 0x87fcfe67556a3b65uL), guidOf(0x439fc60u, 0xca44u, 0x4994u, 0x8dee3a9af7b732ecuL), guidOf(0x30572f99u, 0xdac6u, 0x41dbu, 0xa16e0486307e606auL), guidOf(0xb859ee5au, 0xd838u, 0x4b5bu, 0xa2e81adc7d93db48uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IDWriteFactory7Impl).GetSystemFontCollection(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IDWriteFactory7Impl).CreateCustomFontCollection(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFactory7Impl).RegisterFontCollectionLoader(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFactory7Impl).UnregisterFontCollectionLoader(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDWriteFactory7Impl).CreateFontFileReference(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IDWriteFactory7Impl).CreateCustomFontFileReference(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: UInt, a2: COpaquePointer?, a3: UInt, a4: Int, a5: COpaquePointer? -> implemented(self) { (it as IDWriteFactory7Impl).CreateFontFace(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFactory7Impl).CreateRenderingParams(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDWriteFactory7Impl).CreateMonitorRenderingParams(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: Float, a2: Float, a3: Int, a4: Int, a5: COpaquePointer? -> implemented(self) { (it as IDWriteFactory7Impl).CreateCustomRenderingParams(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFactory7Impl).RegisterFontFileLoader(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFactory7Impl).UnregisterFontFileLoader(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int, a3: Int, a4: Int, a5: Float, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IDWriteFactory7Impl).CreateTextFormat(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFactory7Impl).CreateTypography(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFactory7Impl).GetGdiInterop(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: Float, a4: Float, a5: COpaquePointer? -> implemented(self) { (it as IDWriteFactory7Impl).CreateTextLayout(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: Float, a4: Float, a5: Float, a6: COpaquePointer?, a7: Int, a8: COpaquePointer? -> implemented(self) { (it as IDWriteFactory7Impl).CreateGdiCompatibleTextLayout(a0, a1, a2, a3, a4, a5, a6, a7, a8) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDWriteFactory7Impl).CreateEllipsisTrimmingSign(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFactory7Impl).CreateTextAnalyzer(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as IDWriteFactory7Impl).CreateNumberSubstitution(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Float, a2: COpaquePointer?, a3: Int, a4: Int, a5: Float, a6: Float, a7: COpaquePointer? -> implemented(self) { (it as IDWriteFactory7Impl).CreateGlyphRunAnalysis(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IDWriteFactory7Impl).GetEudcFontCollection(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: Float, a2: Float, a3: Float, a4: Int, a5: Int, a6: COpaquePointer? -> implemented(self) { (it as IDWriteFactory7Impl).CreateCustomRenderingParams_25(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFactory7Impl).GetSystemFontFallback(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFactory7Impl).CreateFontFallbackBuilder(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: Float, a2: COpaquePointer?, a3: COpaquePointer?, a4: Int, a5: COpaquePointer?, a6: UInt, a7: COpaquePointer? -> implemented(self) { (it as IDWriteFactory7Impl).TranslateColorGlyphRun(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: Float, a2: Float, a3: Float, a4: Int, a5: Int, a6: Int, a7: COpaquePointer? -> implemented(self) { (it as IDWriteFactory7Impl).CreateCustomRenderingParams_29(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int, a3: Int, a4: Int, a5: Int, a6: Float, a7: Float, a8: COpaquePointer? -> implemented(self) { (it as IDWriteFactory7Impl).CreateGlyphRunAnalysis_30(a0, a1, a2, a3, a4, a5, a6, a7, a8) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int, a3: Int, a4: Int, a5: Int, a6: Float, a7: Float, a8: COpaquePointer? -> implemented(self) { (it as IDWriteFactory7Impl).CreateGlyphRunAnalysis_31(a0, a1, a2, a3, a4, a5, a6, a7, a8) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: Float, a2: Float, a3: Float, a4: Int, a5: Int, a6: Int, a7: COpaquePointer? -> implemented(self) { (it as IDWriteFactory7Impl).CreateCustomRenderingParams_32(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as IDWriteFactory7Impl).CreateFontFaceReference(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: Int, a4: COpaquePointer? -> implemented(self) { (it as IDWriteFactory7Impl).CreateFontFaceReference_34(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFactory7Impl).GetSystemFontSet(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFactory7Impl).CreateFontSetBuilder(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDWriteFactory7Impl).CreateFontCollectionFromFontSet(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: Int -> implemented(self) { (it as IDWriteFactory7Impl).GetSystemFontCollection_38(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFactory7Impl).GetFontDownloadQueue(a0) } },
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFactory7Impl).CreateFontSetBuilder_43(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFactory7Impl).CreateInMemoryFontFileLoader(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDWriteFactory7Impl).CreateHttpFontFileLoader(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IDWriteFactory7Impl).AnalyzeContainerType(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IDWriteFactory7Impl).UnpackFontFile(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: Int, a3: COpaquePointer?, a4: UInt, a5: COpaquePointer? -> implemented(self) { (it as IDWriteFactory7Impl).CreateFontFaceReference_48(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDWriteFactory7Impl).CreateFontResource(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IDWriteFactory7Impl).GetSystemFontSet_50(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IDWriteFactory7Impl).GetSystemFontCollection_51(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IDWriteFactory7Impl).CreateFontCollectionFromFontSet_52(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFactory7Impl).CreateFontSetBuilder_53(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt, a4: Float, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as IDWriteFactory7Impl).CreateTextFormat_54(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IDWriteFactory7Impl).GetSystemFontSet_55(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IDWriteFactory7Impl).GetSystemFontCollection_56(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIDWriteFactory8_57(self: COpaquePointer?, a0: CValue<windows.win32.graphics.direct2d.common.D2D_POINT_2F>, a1: CPointer<*>?, a2: CPointer<*>?, a3: Int, a4: Int, a5: Int, a6: CPointer<*>?, a7: UInt, a8: CPointer<*>?): Int = memScoped { method(self, 57).toCPointer<CFunction<(Long, Long, Long, Long, Int, Int, Int, Long, Int, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.graphics.direct2d.common.D2D_POINT_2F>()), address(a1), address(a2), a3, a4, a5, address(a6), a7.toInt(), address(a8)) }

open class IDWriteFactory8(ptr: COpaquePointer) : IDWriteFactory7(ptr) {
    fun TranslateColorGlyphRun_57(baselineOrigin: CValue<windows.win32.graphics.direct2d.common.D2D_POINT_2F>, glyphRun: CPointer<*>?, glyphRunDescription: CPointer<*>?, desiredGlyphImageFormats: Int, paintFeatureLevel: Int, measuringMode: Int, worldAndDpiTransform: CPointer<*>?, colorPaletteIndex: UInt, colorEnumerator: CPointer<*>?): Int = checkHresult(abiIDWriteFactory8_57(ptr, baselineOrigin, glyphRun, glyphRunDescription, desiredGlyphImageFormats, paintFeatureLevel, measuringMode, worldAndDpiTransform, colorPaletteIndex, colorEnumerator))
    fun TranslateColorGlyphRun_57(baselineOrigin: CValue<windows.win32.graphics.direct2d.common.D2D_POINT_2F>, glyphRun: CValuesRef<*>?, glyphRunDescription: CValuesRef<*>?, desiredGlyphImageFormats: Int, paintFeatureLevel: Int, measuringMode: Int, worldAndDpiTransform: CValuesRef<*>?, colorPaletteIndex: UInt, colorEnumerator: CValuesRef<*>?): Int = memScoped { TranslateColorGlyphRun_57(baselineOrigin, glyphRun?.getPointer(this), glyphRunDescription?.getPointer(this), desiredGlyphImageFormats, paintFeatureLevel, measuringMode, worldAndDpiTransform?.getPointer(this), colorPaletteIndex, colorEnumerator?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xee0a7fb5u, 0xdef4u, 0x4c23u, 0xa454c9c7dc878398uL)
    }
}

interface IDWriteFactory8Impl : IDWriteFactory7Impl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xee0a7fb5u, 0xdef4u, 0x4c23u, 0xa454c9c7dc878398uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xee0a7fb5u, 0xdef4u, 0x4c23u, 0xa454c9c7dc878398uL), guidOf(0x35d0e0b3u, 0x9076u, 0x4d2eu, 0xa016a91b568a06b4uL), guidOf(0xf3744d80u, 0x21f7u, 0x42ebu, 0xb35d995bc72fc223uL), guidOf(0x958db99au, 0xbe2au, 0x4f09u, 0xaf7d65189803d1d3uL), guidOf(0x4b0b5bd3u, 0x797u, 0x4549u, 0x8ac5fe915cc53856uL), guidOf(0x9a1b41c3u, 0xd3bbu, 0x466au, 0x87fcfe67556a3b65uL), guidOf(0x439fc60u, 0xca44u, 0x4994u, 0x8dee3a9af7b732ecuL), guidOf(0x30572f99u, 0xdac6u, 0x41dbu, 0xa16e0486307e606auL), guidOf(0xb859ee5au, 0xd838u, 0x4b5bu, 0xa2e81adc7d93db48uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IDWriteFactory8Impl).GetSystemFontCollection(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IDWriteFactory8Impl).CreateCustomFontCollection(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFactory8Impl).RegisterFontCollectionLoader(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFactory8Impl).UnregisterFontCollectionLoader(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDWriteFactory8Impl).CreateFontFileReference(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IDWriteFactory8Impl).CreateCustomFontFileReference(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: UInt, a2: COpaquePointer?, a3: UInt, a4: Int, a5: COpaquePointer? -> implemented(self) { (it as IDWriteFactory8Impl).CreateFontFace(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFactory8Impl).CreateRenderingParams(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDWriteFactory8Impl).CreateMonitorRenderingParams(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: Float, a2: Float, a3: Int, a4: Int, a5: COpaquePointer? -> implemented(self) { (it as IDWriteFactory8Impl).CreateCustomRenderingParams(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFactory8Impl).RegisterFontFileLoader(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFactory8Impl).UnregisterFontFileLoader(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int, a3: Int, a4: Int, a5: Float, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IDWriteFactory8Impl).CreateTextFormat(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFactory8Impl).CreateTypography(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFactory8Impl).GetGdiInterop(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: Float, a4: Float, a5: COpaquePointer? -> implemented(self) { (it as IDWriteFactory8Impl).CreateTextLayout(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: Float, a4: Float, a5: Float, a6: COpaquePointer?, a7: Int, a8: COpaquePointer? -> implemented(self) { (it as IDWriteFactory8Impl).CreateGdiCompatibleTextLayout(a0, a1, a2, a3, a4, a5, a6, a7, a8) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDWriteFactory8Impl).CreateEllipsisTrimmingSign(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFactory8Impl).CreateTextAnalyzer(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as IDWriteFactory8Impl).CreateNumberSubstitution(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Float, a2: COpaquePointer?, a3: Int, a4: Int, a5: Float, a6: Float, a7: COpaquePointer? -> implemented(self) { (it as IDWriteFactory8Impl).CreateGlyphRunAnalysis(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IDWriteFactory8Impl).GetEudcFontCollection(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: Float, a2: Float, a3: Float, a4: Int, a5: Int, a6: COpaquePointer? -> implemented(self) { (it as IDWriteFactory8Impl).CreateCustomRenderingParams_25(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFactory8Impl).GetSystemFontFallback(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFactory8Impl).CreateFontFallbackBuilder(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: Float, a2: COpaquePointer?, a3: COpaquePointer?, a4: Int, a5: COpaquePointer?, a6: UInt, a7: COpaquePointer? -> implemented(self) { (it as IDWriteFactory8Impl).TranslateColorGlyphRun(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: Float, a2: Float, a3: Float, a4: Int, a5: Int, a6: Int, a7: COpaquePointer? -> implemented(self) { (it as IDWriteFactory8Impl).CreateCustomRenderingParams_29(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int, a3: Int, a4: Int, a5: Int, a6: Float, a7: Float, a8: COpaquePointer? -> implemented(self) { (it as IDWriteFactory8Impl).CreateGlyphRunAnalysis_30(a0, a1, a2, a3, a4, a5, a6, a7, a8) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int, a3: Int, a4: Int, a5: Int, a6: Float, a7: Float, a8: COpaquePointer? -> implemented(self) { (it as IDWriteFactory8Impl).CreateGlyphRunAnalysis_31(a0, a1, a2, a3, a4, a5, a6, a7, a8) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: Float, a2: Float, a3: Float, a4: Int, a5: Int, a6: Int, a7: COpaquePointer? -> implemented(self) { (it as IDWriteFactory8Impl).CreateCustomRenderingParams_32(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as IDWriteFactory8Impl).CreateFontFaceReference(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: Int, a4: COpaquePointer? -> implemented(self) { (it as IDWriteFactory8Impl).CreateFontFaceReference_34(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFactory8Impl).GetSystemFontSet(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFactory8Impl).CreateFontSetBuilder(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDWriteFactory8Impl).CreateFontCollectionFromFontSet(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: Int -> implemented(self) { (it as IDWriteFactory8Impl).GetSystemFontCollection_38(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFactory8Impl).GetFontDownloadQueue(a0) } },
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFactory8Impl).CreateFontSetBuilder_43(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFactory8Impl).CreateInMemoryFontFileLoader(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDWriteFactory8Impl).CreateHttpFontFileLoader(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IDWriteFactory8Impl).AnalyzeContainerType(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IDWriteFactory8Impl).UnpackFontFile(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: Int, a3: COpaquePointer?, a4: UInt, a5: COpaquePointer? -> implemented(self) { (it as IDWriteFactory8Impl).CreateFontFaceReference_48(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDWriteFactory8Impl).CreateFontResource(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IDWriteFactory8Impl).GetSystemFontSet_50(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IDWriteFactory8Impl).GetSystemFontCollection_51(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IDWriteFactory8Impl).CreateFontCollectionFromFontSet_52(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFactory8Impl).CreateFontSetBuilder_53(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt, a4: Float, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as IDWriteFactory8Impl).CreateTextFormat_54(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IDWriteFactory8Impl).GetSystemFontSet_55(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IDWriteFactory8Impl).GetSystemFontCollection_56(a0, a1, a2) } },
                null,
            ))
        }
    }
}

private fun abiIDWriteFont_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDWriteFont_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDWriteFont_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDWriteFont_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDWriteFont_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDWriteFont_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDWriteFont_9(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

private fun abiIDWriteFont_10(self: COpaquePointer?): Int = method(self, 10).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDWriteFont_11(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 11).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

private fun abiIDWriteFont_12(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIDWriteFont_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IDWriteFont(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetFontFamily(fontFamily: CPointer<*>?): Int = checkHresult(abiIDWriteFont_3(ptr, fontFamily))
    fun GetFontFamily(fontFamily: CValuesRef<*>?): Int = memScoped { GetFontFamily(fontFamily?.getPointer(this)) }
    fun GetWeight(): Int = abiIDWriteFont_4(ptr)
    fun GetStretch(): Int = abiIDWriteFont_5(ptr)
    fun GetStyle(): Int = abiIDWriteFont_6(ptr)
    fun IsSymbolFont(): Int = abiIDWriteFont_7(ptr)
    fun GetFaceNames(names: CPointer<*>?): Int = checkHresult(abiIDWriteFont_8(ptr, names))
    fun GetFaceNames(names: CValuesRef<*>?): Int = memScoped { GetFaceNames(names?.getPointer(this)) }
    fun GetInformationalStrings(informationalStringID: Int, informationalStrings: CPointer<*>?, exists: CPointer<*>?): Int = checkHresult(abiIDWriteFont_9(ptr, informationalStringID, informationalStrings, exists))
    fun GetInformationalStrings(informationalStringID: Int, informationalStrings: CValuesRef<*>?, exists: CValuesRef<*>?): Int = memScoped { GetInformationalStrings(informationalStringID, informationalStrings?.getPointer(this), exists?.getPointer(this)) }
    fun GetSimulations(): Int = abiIDWriteFont_10(ptr)
    fun GetMetrics(fontMetrics: CPointer<*>?): Unit = abiIDWriteFont_11(ptr, fontMetrics)
    fun GetMetrics(fontMetrics: CValuesRef<*>?): Unit = memScoped { GetMetrics(fontMetrics?.getPointer(this)) }
    fun HasCharacter(unicodeValue: UInt, exists: CPointer<*>?): Int = checkHresult(abiIDWriteFont_12(ptr, unicodeValue, exists))
    fun HasCharacter(unicodeValue: UInt, exists: CValuesRef<*>?): Int = memScoped { HasCharacter(unicodeValue, exists?.getPointer(this)) }
    fun CreateFontFace(fontFace: CPointer<*>?): Int = checkHresult(abiIDWriteFont_13(ptr, fontFace))
    fun CreateFontFace(fontFace: CValuesRef<*>?): Int = memScoped { CreateFontFace(fontFace?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xacd16696u, 0x8c14u, 0x4f5du, 0x877efe3fc1d32737uL)
    }
}

interface IDWriteFontImpl {
    fun GetFontFamily(fontFamily: COpaquePointer?): Int
    fun GetWeight(): Int
    fun GetStretch(): Int
    fun GetStyle(): Int
    fun IsSymbolFont(): Int
    fun GetFaceNames(names: COpaquePointer?): Int
    fun GetInformationalStrings(informationalStringID: Int, informationalStrings: COpaquePointer?, exists: COpaquePointer?): Int
    fun GetSimulations(): Int
    fun HasCharacter(unicodeValue: UInt, exists: COpaquePointer?): Int
    fun CreateFontFace(fontFace: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xacd16696u, 0x8c14u, 0x4f5du, 0x877efe3fc1d32737uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xacd16696u, 0x8c14u, 0x4f5du, 0x877efe3fc1d32737uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFontImpl).GetFontFamily(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteFontImpl).GetWeight() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteFontImpl).GetStretch() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteFontImpl).GetStyle() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteFontImpl).IsSymbolFont() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFontImpl).GetFaceNames(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDWriteFontImpl).GetInformationalStrings(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteFontImpl).GetSimulations() } },
                null,
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IDWriteFontImpl).HasCharacter(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFontImpl).CreateFontFace(a0) } },
            ))
        }
    }
}

private fun abiIDWriteFont1_14(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 14).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

private fun abiIDWriteFont1_15(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 15).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

private fun abiIDWriteFont1_16(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIDWriteFont1_17(self: COpaquePointer?): Int = method(self, 17).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IDWriteFont1(ptr: COpaquePointer) : IDWriteFont(ptr) {
    fun GetMetrics_14(fontMetrics: CPointer<*>?): Unit = abiIDWriteFont1_14(ptr, fontMetrics)
    fun GetMetrics_14(fontMetrics: CValuesRef<*>?): Unit = memScoped { GetMetrics_14(fontMetrics?.getPointer(this)) }
    fun GetPanose(panose: CPointer<*>?): Unit = abiIDWriteFont1_15(ptr, panose)
    fun GetPanose(panose: CValuesRef<*>?): Unit = memScoped { GetPanose(panose?.getPointer(this)) }
    fun GetUnicodeRanges(maxRangeCount: UInt, unicodeRanges: CPointer<*>?, actualRangeCount: CPointer<*>?): Int = checkHresult(abiIDWriteFont1_16(ptr, maxRangeCount, unicodeRanges, actualRangeCount))
    fun GetUnicodeRanges(maxRangeCount: UInt, unicodeRanges: CValuesRef<*>?, actualRangeCount: CValuesRef<*>?): Int = memScoped { GetUnicodeRanges(maxRangeCount, unicodeRanges?.getPointer(this), actualRangeCount?.getPointer(this)) }
    fun IsMonospacedFont(): Int = abiIDWriteFont1_17(ptr)

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xacd16696u, 0x8c14u, 0x4f5du, 0x877efe3fc1d32738uL)
    }
}

interface IDWriteFont1Impl : IDWriteFontImpl {
    fun GetUnicodeRanges(maxRangeCount: UInt, unicodeRanges: COpaquePointer?, actualRangeCount: COpaquePointer?): Int
    fun IsMonospacedFont(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xacd16696u, 0x8c14u, 0x4f5du, 0x877efe3fc1d32738uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xacd16696u, 0x8c14u, 0x4f5du, 0x877efe3fc1d32738uL), guidOf(0xacd16696u, 0x8c14u, 0x4f5du, 0x877efe3fc1d32737uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFont1Impl).GetFontFamily(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteFont1Impl).GetWeight() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteFont1Impl).GetStretch() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteFont1Impl).GetStyle() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteFont1Impl).IsSymbolFont() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFont1Impl).GetFaceNames(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDWriteFont1Impl).GetInformationalStrings(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteFont1Impl).GetSimulations() } },
                null,
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IDWriteFont1Impl).HasCharacter(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFont1Impl).CreateFontFace(a0) } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDWriteFont1Impl).GetUnicodeRanges(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteFont1Impl).IsMonospacedFont() } },
            ))
        }
    }
}

private fun abiIDWriteFont2_18(self: COpaquePointer?): Int = method(self, 18).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IDWriteFont2(ptr: COpaquePointer) : IDWriteFont1(ptr) {
    fun IsColorFont(): Int = abiIDWriteFont2_18(ptr)

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x29748ed6u, 0x8c9cu, 0x4a6au, 0xbe0bd912e8538944uL)
    }
}

interface IDWriteFont2Impl : IDWriteFont1Impl {
    fun IsColorFont(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x29748ed6u, 0x8c9cu, 0x4a6au, 0xbe0bd912e8538944uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x29748ed6u, 0x8c9cu, 0x4a6au, 0xbe0bd912e8538944uL), guidOf(0xacd16696u, 0x8c14u, 0x4f5du, 0x877efe3fc1d32738uL), guidOf(0xacd16696u, 0x8c14u, 0x4f5du, 0x877efe3fc1d32737uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFont2Impl).GetFontFamily(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteFont2Impl).GetWeight() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteFont2Impl).GetStretch() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteFont2Impl).GetStyle() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteFont2Impl).IsSymbolFont() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFont2Impl).GetFaceNames(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDWriteFont2Impl).GetInformationalStrings(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteFont2Impl).GetSimulations() } },
                null,
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IDWriteFont2Impl).HasCharacter(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFont2Impl).CreateFontFace(a0) } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDWriteFont2Impl).GetUnicodeRanges(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteFont2Impl).IsMonospacedFont() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteFont2Impl).IsColorFont() } },
            ))
        }
    }
}

private fun abiIDWriteFont3_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDWriteFont3_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDWriteFont3_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDWriteFont3_22(self: COpaquePointer?, a0: UInt): Int = method(self, 22).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIDWriteFont3_23(self: COpaquePointer?): Int = method(self, 23).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IDWriteFont3(ptr: COpaquePointer) : IDWriteFont2(ptr) {
    fun CreateFontFace_19(fontFace: CPointer<*>?): Int = checkHresult(abiIDWriteFont3_19(ptr, fontFace))
    fun CreateFontFace_19(fontFace: CValuesRef<*>?): Int = memScoped { CreateFontFace_19(fontFace?.getPointer(this)) }
    fun Equals(font: CPointer<*>?): Int = abiIDWriteFont3_20(ptr, font)
    fun Equals(font: CValuesRef<*>?): Int = memScoped { Equals(font?.getPointer(this)) }
    fun GetFontFaceReference(fontFaceReference: CPointer<*>?): Int = checkHresult(abiIDWriteFont3_21(ptr, fontFaceReference))
    fun GetFontFaceReference(fontFaceReference: CValuesRef<*>?): Int = memScoped { GetFontFaceReference(fontFaceReference?.getPointer(this)) }
    fun HasCharacter_22(unicodeValue: UInt): Int = abiIDWriteFont3_22(ptr, unicodeValue)
    fun GetLocality(): Int = abiIDWriteFont3_23(ptr)

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x29748ed6u, 0x8c9cu, 0x4a6au, 0xbe0bd912e8538944uL)
    }
}

interface IDWriteFont3Impl : IDWriteFont2Impl {
    fun CreateFontFace_19(fontFace: COpaquePointer?): Int
    fun Equals(font: COpaquePointer?): Int
    fun GetFontFaceReference(fontFaceReference: COpaquePointer?): Int
    fun HasCharacter_22(unicodeValue: UInt): Int
    fun GetLocality(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x29748ed6u, 0x8c9cu, 0x4a6au, 0xbe0bd912e8538944uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x29748ed6u, 0x8c9cu, 0x4a6au, 0xbe0bd912e8538944uL), guidOf(0x29748ed6u, 0x8c9cu, 0x4a6au, 0xbe0bd912e8538944uL), guidOf(0xacd16696u, 0x8c14u, 0x4f5du, 0x877efe3fc1d32738uL), guidOf(0xacd16696u, 0x8c14u, 0x4f5du, 0x877efe3fc1d32737uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFont3Impl).GetFontFamily(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteFont3Impl).GetWeight() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteFont3Impl).GetStretch() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteFont3Impl).GetStyle() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteFont3Impl).IsSymbolFont() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFont3Impl).GetFaceNames(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDWriteFont3Impl).GetInformationalStrings(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteFont3Impl).GetSimulations() } },
                null,
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IDWriteFont3Impl).HasCharacter(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFont3Impl).CreateFontFace(a0) } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDWriteFont3Impl).GetUnicodeRanges(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteFont3Impl).IsMonospacedFont() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteFont3Impl).IsColorFont() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFont3Impl).CreateFontFace_19(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFont3Impl).Equals(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFont3Impl).GetFontFaceReference(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IDWriteFont3Impl).HasCharacter_22(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteFont3Impl).GetLocality() } },
            ))
        }
    }
}

private fun abiIDWriteFontCollection_3(self: COpaquePointer?): UInt = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self)).toUInt()

private fun abiIDWriteFontCollection_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIDWriteFontCollection_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIDWriteFontCollection_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IDWriteFontCollection(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetFontFamilyCount(): UInt = abiIDWriteFontCollection_3(ptr)
    fun GetFontFamily(index: UInt, fontFamily: CPointer<*>?): Int = checkHresult(abiIDWriteFontCollection_4(ptr, index, fontFamily))
    fun GetFontFamily(index: UInt, fontFamily: CValuesRef<*>?): Int = memScoped { GetFontFamily(index, fontFamily?.getPointer(this)) }
    fun FindFamilyName(familyName: CPointer<*>?, index: CPointer<*>?, exists: CPointer<*>?): Int = checkHresult(abiIDWriteFontCollection_5(ptr, familyName, index, exists))
    fun FindFamilyName(familyName: CValuesRef<*>?, index: CValuesRef<*>?, exists: CValuesRef<*>?): Int = memScoped { FindFamilyName(familyName?.getPointer(this), index?.getPointer(this), exists?.getPointer(this)) }
    fun GetFontFromFontFace(fontFace: CPointer<*>?, font: CPointer<*>?): Int = checkHresult(abiIDWriteFontCollection_6(ptr, fontFace, font))
    fun GetFontFromFontFace(fontFace: CValuesRef<*>?, font: CValuesRef<*>?): Int = memScoped { GetFontFromFontFace(fontFace?.getPointer(this), font?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa84cee02u, 0x3eeau, 0x4eeeu, 0xa82787c1a02a0fccuL)
    }
}

interface IDWriteFontCollectionImpl {
    fun GetFontFamily(index: UInt, fontFamily: COpaquePointer?): Int
    fun FindFamilyName(familyName: COpaquePointer?, index: COpaquePointer?, exists: COpaquePointer?): Int
    fun GetFontFromFontFace(fontFace: COpaquePointer?, font: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa84cee02u, 0x3eeau, 0x4eeeu, 0xa82787c1a02a0fccuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa84cee02u, 0x3eeau, 0x4eeeu, 0xa82787c1a02a0fccuL)), listOf(
                null,
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IDWriteFontCollectionImpl).GetFontFamily(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDWriteFontCollectionImpl).FindFamilyName(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDWriteFontCollectionImpl).GetFontFromFontFace(a0, a1) } },
            ))
        }
    }
}

private fun abiIDWriteFontCollection1_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDWriteFontCollection1_8(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

open class IDWriteFontCollection1(ptr: COpaquePointer) : IDWriteFontCollection(ptr) {
    fun GetFontSet(fontSet: CPointer<*>?): Int = checkHresult(abiIDWriteFontCollection1_7(ptr, fontSet))
    fun GetFontSet(fontSet: CValuesRef<*>?): Int = memScoped { GetFontSet(fontSet?.getPointer(this)) }
    fun GetFontFamily_8(index: UInt, fontFamily: CPointer<*>?): Int = checkHresult(abiIDWriteFontCollection1_8(ptr, index, fontFamily))
    fun GetFontFamily_8(index: UInt, fontFamily: CValuesRef<*>?): Int = memScoped { GetFontFamily_8(index, fontFamily?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x53585141u, 0xd9f8u, 0x4095u, 0x8321d73cf6bd116cuL)
    }
}

interface IDWriteFontCollection1Impl : IDWriteFontCollectionImpl {
    fun GetFontSet(fontSet: COpaquePointer?): Int
    fun GetFontFamily_8(index: UInt, fontFamily: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x53585141u, 0xd9f8u, 0x4095u, 0x8321d73cf6bd116cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x53585141u, 0xd9f8u, 0x4095u, 0x8321d73cf6bd116cuL), guidOf(0xa84cee02u, 0x3eeau, 0x4eeeu, 0xa82787c1a02a0fccuL)), listOf(
                null,
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IDWriteFontCollection1Impl).GetFontFamily(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDWriteFontCollection1Impl).FindFamilyName(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDWriteFontCollection1Impl).GetFontFromFontFace(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFontCollection1Impl).GetFontSet(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IDWriteFontCollection1Impl).GetFontFamily_8(a0, a1) } },
            ))
        }
    }
}

private fun abiIDWriteFontCollection2_9(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIDWriteFontCollection2_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3))

private fun abiIDWriteFontCollection2_11(self: COpaquePointer?): Int = method(self, 11).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDWriteFontCollection2_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IDWriteFontCollection2(ptr: COpaquePointer) : IDWriteFontCollection1(ptr) {
    fun GetFontFamily_9(index: UInt, fontFamily: CPointer<*>?): Int = checkHresult(abiIDWriteFontCollection2_9(ptr, index, fontFamily))
    fun GetFontFamily_9(index: UInt, fontFamily: CValuesRef<*>?): Int = memScoped { GetFontFamily_9(index, fontFamily?.getPointer(this)) }
    fun GetMatchingFonts(familyName: CPointer<*>?, fontAxisValues: CPointer<*>?, fontAxisValueCount: UInt, fontList: CPointer<*>?): Int = checkHresult(abiIDWriteFontCollection2_10(ptr, familyName, fontAxisValues, fontAxisValueCount, fontList))
    fun GetMatchingFonts(familyName: CValuesRef<*>?, fontAxisValues: CValuesRef<*>?, fontAxisValueCount: UInt, fontList: CValuesRef<*>?): Int = memScoped { GetMatchingFonts(familyName?.getPointer(this), fontAxisValues?.getPointer(this), fontAxisValueCount, fontList?.getPointer(this)) }
    fun GetFontFamilyModel(): Int = abiIDWriteFontCollection2_11(ptr)
    fun GetFontSet_12(fontSet: CPointer<*>?): Int = checkHresult(abiIDWriteFontCollection2_12(ptr, fontSet))
    fun GetFontSet_12(fontSet: CValuesRef<*>?): Int = memScoped { GetFontSet_12(fontSet?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x514039c6u, 0x4617u, 0x4064u, 0xbf8b92ea83e506e0uL)
    }
}

interface IDWriteFontCollection2Impl : IDWriteFontCollection1Impl {
    fun GetFontFamily_9(index: UInt, fontFamily: COpaquePointer?): Int
    fun GetMatchingFonts(familyName: COpaquePointer?, fontAxisValues: COpaquePointer?, fontAxisValueCount: UInt, fontList: COpaquePointer?): Int
    fun GetFontFamilyModel(): Int
    fun GetFontSet_12(fontSet: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x514039c6u, 0x4617u, 0x4064u, 0xbf8b92ea83e506e0uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x514039c6u, 0x4617u, 0x4064u, 0xbf8b92ea83e506e0uL), guidOf(0x53585141u, 0xd9f8u, 0x4095u, 0x8321d73cf6bd116cuL), guidOf(0xa84cee02u, 0x3eeau, 0x4eeeu, 0xa82787c1a02a0fccuL)), listOf(
                null,
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IDWriteFontCollection2Impl).GetFontFamily(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDWriteFontCollection2Impl).FindFamilyName(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDWriteFontCollection2Impl).GetFontFromFontFace(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFontCollection2Impl).GetFontSet(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IDWriteFontCollection2Impl).GetFontFamily_8(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IDWriteFontCollection2Impl).GetFontFamily_9(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IDWriteFontCollection2Impl).GetMatchingFonts(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteFontCollection2Impl).GetFontFamilyModel() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFontCollection2Impl).GetFontSet_12(a0) } },
            ))
        }
    }
}

private fun abiIDWriteFontCollection3_13(self: COpaquePointer?): COpaquePointer? = method(self, 13).toCPointer<CFunction<(Long) -> Long>>()!!(address(self)).toCPointer<COpaque>()

open class IDWriteFontCollection3(ptr: COpaquePointer) : IDWriteFontCollection2(ptr) {
    fun GetExpirationEvent(): COpaquePointer? = abiIDWriteFontCollection3_13(ptr)

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa4d055a6u, 0xf9e3u, 0x4e25u, 0x93b79e309f3af8e9uL)
    }
}

interface IDWriteFontCollection3Impl : IDWriteFontCollection2Impl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa4d055a6u, 0xf9e3u, 0x4e25u, 0x93b79e309f3af8e9uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa4d055a6u, 0xf9e3u, 0x4e25u, 0x93b79e309f3af8e9uL), guidOf(0x514039c6u, 0x4617u, 0x4064u, 0xbf8b92ea83e506e0uL), guidOf(0x53585141u, 0xd9f8u, 0x4095u, 0x8321d73cf6bd116cuL), guidOf(0xa84cee02u, 0x3eeau, 0x4eeeu, 0xa82787c1a02a0fccuL)), listOf(
                null,
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IDWriteFontCollection3Impl).GetFontFamily(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDWriteFontCollection3Impl).FindFamilyName(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDWriteFontCollection3Impl).GetFontFromFontFace(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFontCollection3Impl).GetFontSet(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IDWriteFontCollection3Impl).GetFontFamily_8(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IDWriteFontCollection3Impl).GetFontFamily_9(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IDWriteFontCollection3Impl).GetMatchingFonts(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteFontCollection3Impl).GetFontFamilyModel() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFontCollection3Impl).GetFontSet_12(a0) } },
                null,
            ))
        }
    }
}

private fun abiIDWriteFontCollectionLoader_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3))

open class IDWriteFontCollectionLoader(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun CreateEnumeratorFromKey(factory: CPointer<*>?, collectionKey: CPointer<*>?, collectionKeySize: UInt, fontFileEnumerator: CPointer<*>?): Int = checkHresult(abiIDWriteFontCollectionLoader_3(ptr, factory, collectionKey, collectionKeySize, fontFileEnumerator))
    fun CreateEnumeratorFromKey(factory: CValuesRef<*>?, collectionKey: CValuesRef<*>?, collectionKeySize: UInt, fontFileEnumerator: CValuesRef<*>?): Int = memScoped { CreateEnumeratorFromKey(factory?.getPointer(this), collectionKey?.getPointer(this), collectionKeySize, fontFileEnumerator?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcca920e4u, 0x52f0u, 0x492bu, 0xbfa829c72ee0a468uL)
    }
}

interface IDWriteFontCollectionLoaderImpl {
    fun CreateEnumeratorFromKey(factory: COpaquePointer?, collectionKey: COpaquePointer?, collectionKeySize: UInt, fontFileEnumerator: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcca920e4u, 0x52f0u, 0x492bu, 0xbfa829c72ee0a468uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xcca920e4u, 0x52f0u, 0x492bu, 0xbfa829c72ee0a468uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IDWriteFontCollectionLoaderImpl).CreateEnumeratorFromKey(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIDWriteFontDownloadListener_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int): Unit = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Int) -> Unit>>()!!(address(self), address(a0), address(a1), a2)

open class IDWriteFontDownloadListener(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun DownloadCompleted(downloadQueue: CPointer<*>?, context: CPointer<*>?, downloadResult: Int): Unit = abiIDWriteFontDownloadListener_3(ptr, downloadQueue, context, downloadResult)
    fun DownloadCompleted(downloadQueue: CValuesRef<*>?, context: CValuesRef<*>?, downloadResult: Int): Unit = memScoped { DownloadCompleted(downloadQueue?.getPointer(this), context?.getPointer(this), downloadResult) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb06fe5b9u, 0x43ecu, 0x4393u, 0x881bdbe4dc72fda7uL)
    }
}

interface IDWriteFontDownloadListenerImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb06fe5b9u, 0x43ecu, 0x4393u, 0x881bdbe4dc72fda7uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb06fe5b9u, 0x43ecu, 0x4393u, 0x881bdbe4dc72fda7uL)), listOf(
                null,
            ))
        }
    }
}

private fun abiIDWriteFontDownloadQueue_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIDWriteFontDownloadQueue_4(self: COpaquePointer?, a0: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIDWriteFontDownloadQueue_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDWriteFontDownloadQueue_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDWriteFontDownloadQueue_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDWriteFontDownloadQueue_8(self: COpaquePointer?): ULong = method(self, 8).toCPointer<CFunction<(Long) -> Long>>()!!(address(self)).toULong()

open class IDWriteFontDownloadQueue(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun AddListener(listener: CPointer<*>?, token: CPointer<*>?): Int = checkHresult(abiIDWriteFontDownloadQueue_3(ptr, listener, token))
    fun AddListener(listener: CValuesRef<*>?, token: CValuesRef<*>?): Int = memScoped { AddListener(listener?.getPointer(this), token?.getPointer(this)) }
    fun RemoveListener(token: UInt): Int = checkHresult(abiIDWriteFontDownloadQueue_4(ptr, token))
    fun IsEmpty(): Int = abiIDWriteFontDownloadQueue_5(ptr)
    fun BeginDownload(context: CPointer<*>?): Int = checkHresult(abiIDWriteFontDownloadQueue_6(ptr, context))
    fun BeginDownload(context: CValuesRef<*>?): Int = memScoped { BeginDownload(context?.getPointer(this)) }
    fun CancelDownload(): Int = checkHresult(abiIDWriteFontDownloadQueue_7(ptr))
    fun GetGenerationCount(): ULong = abiIDWriteFontDownloadQueue_8(ptr)

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb71e6052u, 0x5aeau, 0x4fa3u, 0x832ef60d431f7e91uL)
    }
}

interface IDWriteFontDownloadQueueImpl {
    fun AddListener(listener: COpaquePointer?, token: COpaquePointer?): Int
    fun RemoveListener(token: UInt): Int
    fun IsEmpty(): Int
    fun BeginDownload(context: COpaquePointer?): Int
    fun CancelDownload(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb71e6052u, 0x5aeau, 0x4fa3u, 0x832ef60d431f7e91uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb71e6052u, 0x5aeau, 0x4fa3u, 0x832ef60d431f7e91uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDWriteFontDownloadQueueImpl).AddListener(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IDWriteFontDownloadQueueImpl).RemoveListener(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteFontDownloadQueueImpl).IsEmpty() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFontDownloadQueueImpl).BeginDownload(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteFontDownloadQueueImpl).CancelDownload() } },
                null,
            ))
        }
    }
}

private fun abiIDWriteFontFace_3(self: COpaquePointer?): Int = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDWriteFontFace_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIDWriteFontFace_5(self: COpaquePointer?): UInt = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self)).toUInt()

private fun abiIDWriteFontFace_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDWriteFontFace_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDWriteFontFace_8(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 8).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

private fun abiIDWriteFontFace_9(self: COpaquePointer?): UShort = method(self, 9).toCPointer<CFunction<(Long) -> Int>>()!!(address(self)).toUShort()

private fun abiIDWriteFontFace_10(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: Int): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Int, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), a3)

private fun abiIDWriteFontFace_11(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiIDWriteFontFace_12(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), address(a3), address(a4))

private fun abiIDWriteFontFace_13(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 13).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

private fun abiIDWriteFontFace_14(self: COpaquePointer?, a0: Float, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: UInt, a5: Int, a6: Int, a7: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Float, Long, Long, Long, Int, Int, Int, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2), address(a3), a4.toInt(), a5, a6, address(a7))

private fun abiIDWriteFontFace_15(self: COpaquePointer?, a0: Float, a1: Float, a2: Int, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Float, Float, Int, Long, Long) -> Int>>()!!(address(self), a0, a1, a2, address(a3), address(a4))

private fun abiIDWriteFontFace_16(self: COpaquePointer?, a0: Float, a1: Float, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Float, Float, Long, Long) -> Int>>()!!(address(self), a0, a1, address(a2), address(a3))

private fun abiIDWriteFontFace_17(self: COpaquePointer?, a0: Float, a1: Float, a2: CPointer<*>?, a3: Int, a4: CPointer<*>?, a5: UInt, a6: CPointer<*>?, a7: Int): Int = method(self, 17).toCPointer<CFunction<(Long, Float, Float, Long, Int, Long, Int, Long, Int) -> Int>>()!!(address(self), a0, a1, address(a2), a3, address(a4), a5.toInt(), address(a6), a7)

open class IDWriteFontFace(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetType(): Int = abiIDWriteFontFace_3(ptr)
    fun GetFiles(numberOfFiles: CPointer<*>?, fontFiles: CPointer<*>?): Int = checkHresult(abiIDWriteFontFace_4(ptr, numberOfFiles, fontFiles))
    fun GetFiles(numberOfFiles: CValuesRef<*>?, fontFiles: CValuesRef<*>?): Int = memScoped { GetFiles(numberOfFiles?.getPointer(this), fontFiles?.getPointer(this)) }
    fun GetIndex(): UInt = abiIDWriteFontFace_5(ptr)
    fun GetSimulations(): Int = abiIDWriteFontFace_6(ptr)
    fun IsSymbolFont(): Int = abiIDWriteFontFace_7(ptr)
    fun GetMetrics(fontFaceMetrics: CPointer<*>?): Unit = abiIDWriteFontFace_8(ptr, fontFaceMetrics)
    fun GetMetrics(fontFaceMetrics: CValuesRef<*>?): Unit = memScoped { GetMetrics(fontFaceMetrics?.getPointer(this)) }
    fun GetGlyphCount(): UShort = abiIDWriteFontFace_9(ptr)
    fun GetDesignGlyphMetrics(glyphIndices: CPointer<*>?, glyphCount: UInt, glyphMetrics: CPointer<*>?, isSideways: Int): Int = checkHresult(abiIDWriteFontFace_10(ptr, glyphIndices, glyphCount, glyphMetrics, isSideways))
    fun GetDesignGlyphMetrics(glyphIndices: CValuesRef<*>?, glyphCount: UInt, glyphMetrics: CValuesRef<*>?, isSideways: Int): Int = memScoped { GetDesignGlyphMetrics(glyphIndices?.getPointer(this), glyphCount, glyphMetrics?.getPointer(this), isSideways) }
    fun GetGlyphIndices(codePoints: CPointer<*>?, codePointCount: UInt, glyphIndices: CPointer<*>?): Int = checkHresult(abiIDWriteFontFace_11(ptr, codePoints, codePointCount, glyphIndices))
    fun GetGlyphIndices(codePoints: CValuesRef<*>?, codePointCount: UInt, glyphIndices: CValuesRef<*>?): Int = memScoped { GetGlyphIndices(codePoints?.getPointer(this), codePointCount, glyphIndices?.getPointer(this)) }
    fun TryGetFontTable(openTypeTableTag: UInt, tableData: CPointer<*>?, tableSize: CPointer<*>?, tableContext: CPointer<*>?, exists: CPointer<*>?): Int = checkHresult(abiIDWriteFontFace_12(ptr, openTypeTableTag, tableData, tableSize, tableContext, exists))
    fun TryGetFontTable(openTypeTableTag: UInt, tableData: CValuesRef<*>?, tableSize: CValuesRef<*>?, tableContext: CValuesRef<*>?, exists: CValuesRef<*>?): Int = memScoped { TryGetFontTable(openTypeTableTag, tableData?.getPointer(this), tableSize?.getPointer(this), tableContext?.getPointer(this), exists?.getPointer(this)) }
    fun ReleaseFontTable(tableContext: CPointer<*>?): Unit = abiIDWriteFontFace_13(ptr, tableContext)
    fun ReleaseFontTable(tableContext: CValuesRef<*>?): Unit = memScoped { ReleaseFontTable(tableContext?.getPointer(this)) }
    fun GetGlyphRunOutline(emSize: Float, glyphIndices: CPointer<*>?, glyphAdvances: CPointer<*>?, glyphOffsets: CPointer<*>?, glyphCount: UInt, isSideways: Int, isRightToLeft: Int, geometrySink: CPointer<*>?): Int = checkHresult(abiIDWriteFontFace_14(ptr, emSize, glyphIndices, glyphAdvances, glyphOffsets, glyphCount, isSideways, isRightToLeft, geometrySink))
    fun GetGlyphRunOutline(emSize: Float, glyphIndices: CValuesRef<*>?, glyphAdvances: CValuesRef<*>?, glyphOffsets: CValuesRef<*>?, glyphCount: UInt, isSideways: Int, isRightToLeft: Int, geometrySink: CValuesRef<*>?): Int = memScoped { GetGlyphRunOutline(emSize, glyphIndices?.getPointer(this), glyphAdvances?.getPointer(this), glyphOffsets?.getPointer(this), glyphCount, isSideways, isRightToLeft, geometrySink?.getPointer(this)) }
    fun GetRecommendedRenderingMode(emSize: Float, pixelsPerDip: Float, measuringMode: Int, renderingParams: CPointer<*>?, renderingMode: CPointer<*>?): Int = checkHresult(abiIDWriteFontFace_15(ptr, emSize, pixelsPerDip, measuringMode, renderingParams, renderingMode))
    fun GetRecommendedRenderingMode(emSize: Float, pixelsPerDip: Float, measuringMode: Int, renderingParams: CValuesRef<*>?, renderingMode: CValuesRef<*>?): Int = memScoped { GetRecommendedRenderingMode(emSize, pixelsPerDip, measuringMode, renderingParams?.getPointer(this), renderingMode?.getPointer(this)) }
    fun GetGdiCompatibleMetrics(emSize: Float, pixelsPerDip: Float, transform: CPointer<*>?, fontFaceMetrics: CPointer<*>?): Int = checkHresult(abiIDWriteFontFace_16(ptr, emSize, pixelsPerDip, transform, fontFaceMetrics))
    fun GetGdiCompatibleMetrics(emSize: Float, pixelsPerDip: Float, transform: CValuesRef<*>?, fontFaceMetrics: CValuesRef<*>?): Int = memScoped { GetGdiCompatibleMetrics(emSize, pixelsPerDip, transform?.getPointer(this), fontFaceMetrics?.getPointer(this)) }
    fun GetGdiCompatibleGlyphMetrics(emSize: Float, pixelsPerDip: Float, transform: CPointer<*>?, useGdiNatural: Int, glyphIndices: CPointer<*>?, glyphCount: UInt, glyphMetrics: CPointer<*>?, isSideways: Int): Int = checkHresult(abiIDWriteFontFace_17(ptr, emSize, pixelsPerDip, transform, useGdiNatural, glyphIndices, glyphCount, glyphMetrics, isSideways))
    fun GetGdiCompatibleGlyphMetrics(emSize: Float, pixelsPerDip: Float, transform: CValuesRef<*>?, useGdiNatural: Int, glyphIndices: CValuesRef<*>?, glyphCount: UInt, glyphMetrics: CValuesRef<*>?, isSideways: Int): Int = memScoped { GetGdiCompatibleGlyphMetrics(emSize, pixelsPerDip, transform?.getPointer(this), useGdiNatural, glyphIndices?.getPointer(this), glyphCount, glyphMetrics?.getPointer(this), isSideways) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5f49804du, 0x7024u, 0x4d43u, 0xbfa9d25984f53849uL)
    }
}

interface IDWriteFontFaceImpl {
    fun GetType(): Int
    fun GetFiles(numberOfFiles: COpaquePointer?, fontFiles: COpaquePointer?): Int
    fun GetSimulations(): Int
    fun IsSymbolFont(): Int
    fun GetDesignGlyphMetrics(glyphIndices: COpaquePointer?, glyphCount: UInt, glyphMetrics: COpaquePointer?, isSideways: Int): Int
    fun GetGlyphIndices(codePoints: COpaquePointer?, codePointCount: UInt, glyphIndices: COpaquePointer?): Int
    fun TryGetFontTable(openTypeTableTag: UInt, tableData: COpaquePointer?, tableSize: COpaquePointer?, tableContext: COpaquePointer?, exists: COpaquePointer?): Int
    fun GetGlyphRunOutline(emSize: Float, glyphIndices: COpaquePointer?, glyphAdvances: COpaquePointer?, glyphOffsets: COpaquePointer?, glyphCount: UInt, isSideways: Int, isRightToLeft: Int, geometrySink: COpaquePointer?): Int
    fun GetRecommendedRenderingMode(emSize: Float, pixelsPerDip: Float, measuringMode: Int, renderingParams: COpaquePointer?, renderingMode: COpaquePointer?): Int
    fun GetGdiCompatibleMetrics(emSize: Float, pixelsPerDip: Float, transform: COpaquePointer?, fontFaceMetrics: COpaquePointer?): Int
    fun GetGdiCompatibleGlyphMetrics(emSize: Float, pixelsPerDip: Float, transform: COpaquePointer?, useGdiNatural: Int, glyphIndices: COpaquePointer?, glyphCount: UInt, glyphMetrics: COpaquePointer?, isSideways: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5f49804du, 0x7024u, 0x4d43u, 0xbfa9d25984f53849uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x5f49804du, 0x7024u, 0x4d43u, 0xbfa9d25984f53849uL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteFontFaceImpl).GetType() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDWriteFontFaceImpl).GetFiles(a0, a1) } },
                null,
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteFontFaceImpl).GetSimulations() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteFontFaceImpl).IsSymbolFont() } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: Int -> implemented(self) { (it as IDWriteFontFaceImpl).GetDesignGlyphMetrics(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDWriteFontFaceImpl).GetGlyphIndices(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IDWriteFontFaceImpl).TryGetFontTable(a0, a1, a2, a3, a4) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: Float, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: UInt, a5: Int, a6: Int, a7: COpaquePointer? -> implemented(self) { (it as IDWriteFontFaceImpl).GetGlyphRunOutline(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: Float, a2: Int, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IDWriteFontFaceImpl).GetRecommendedRenderingMode(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: Float, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IDWriteFontFaceImpl).GetGdiCompatibleMetrics(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: Float, a2: COpaquePointer?, a3: Int, a4: COpaquePointer?, a5: UInt, a6: COpaquePointer?, a7: Int -> implemented(self) { (it as IDWriteFontFaceImpl).GetGdiCompatibleGlyphMetrics(a0, a1, a2, a3, a4, a5, a6, a7) } },
            ))
        }
    }
}

private fun abiIDWriteFontFace1_18(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 18).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

private fun abiIDWriteFontFace1_19(self: COpaquePointer?, a0: Float, a1: Float, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Float, Float, Long, Long) -> Int>>()!!(address(self), a0, a1, address(a2), address(a3))

private fun abiIDWriteFontFace1_20(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 20).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

private fun abiIDWriteFontFace1_21(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIDWriteFontFace1_22(self: COpaquePointer?): Int = method(self, 22).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDWriteFontFace1_23(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: Int): Int = method(self, 23).toCPointer<CFunction<(Long, Int, Long, Long, Int) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), a3)

private fun abiIDWriteFontFace1_24(self: COpaquePointer?, a0: Float, a1: Float, a2: CPointer<*>?, a3: Int, a4: Int, a5: UInt, a6: CPointer<*>?, a7: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Float, Float, Long, Int, Int, Int, Long, Long) -> Int>>()!!(address(self), a0, a1, address(a2), a3, a4, a5.toInt(), address(a6), address(a7))

private fun abiIDWriteFontFace1_25(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIDWriteFontFace1_26(self: COpaquePointer?): Int = method(self, 26).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDWriteFontFace1_27(self: COpaquePointer?, a0: Float, a1: Float, a2: Float, a3: CPointer<*>?, a4: Int, a5: Int, a6: Int, a7: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Float, Float, Float, Long, Int, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, a2, address(a3), a4, a5, a6, address(a7))

private fun abiIDWriteFontFace1_28(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIDWriteFontFace1_29(self: COpaquePointer?): Int = method(self, 29).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IDWriteFontFace1(ptr: COpaquePointer) : IDWriteFontFace(ptr) {
    fun GetMetrics_18(fontMetrics: CPointer<*>?): Unit = abiIDWriteFontFace1_18(ptr, fontMetrics)
    fun GetMetrics_18(fontMetrics: CValuesRef<*>?): Unit = memScoped { GetMetrics_18(fontMetrics?.getPointer(this)) }
    fun GetGdiCompatibleMetrics_19(emSize: Float, pixelsPerDip: Float, transform: CPointer<*>?, fontMetrics: CPointer<*>?): Int = checkHresult(abiIDWriteFontFace1_19(ptr, emSize, pixelsPerDip, transform, fontMetrics))
    fun GetGdiCompatibleMetrics_19(emSize: Float, pixelsPerDip: Float, transform: CValuesRef<*>?, fontMetrics: CValuesRef<*>?): Int = memScoped { GetGdiCompatibleMetrics_19(emSize, pixelsPerDip, transform?.getPointer(this), fontMetrics?.getPointer(this)) }
    fun GetCaretMetrics(caretMetrics: CPointer<*>?): Unit = abiIDWriteFontFace1_20(ptr, caretMetrics)
    fun GetCaretMetrics(caretMetrics: CValuesRef<*>?): Unit = memScoped { GetCaretMetrics(caretMetrics?.getPointer(this)) }
    fun GetUnicodeRanges(maxRangeCount: UInt, unicodeRanges: CPointer<*>?, actualRangeCount: CPointer<*>?): Int = checkHresult(abiIDWriteFontFace1_21(ptr, maxRangeCount, unicodeRanges, actualRangeCount))
    fun GetUnicodeRanges(maxRangeCount: UInt, unicodeRanges: CValuesRef<*>?, actualRangeCount: CValuesRef<*>?): Int = memScoped { GetUnicodeRanges(maxRangeCount, unicodeRanges?.getPointer(this), actualRangeCount?.getPointer(this)) }
    fun IsMonospacedFont(): Int = abiIDWriteFontFace1_22(ptr)
    fun GetDesignGlyphAdvances(glyphCount: UInt, glyphIndices: CPointer<*>?, glyphAdvances: CPointer<*>?, isSideways: Int): Int = checkHresult(abiIDWriteFontFace1_23(ptr, glyphCount, glyphIndices, glyphAdvances, isSideways))
    fun GetDesignGlyphAdvances(glyphCount: UInt, glyphIndices: CValuesRef<*>?, glyphAdvances: CValuesRef<*>?, isSideways: Int): Int = memScoped { GetDesignGlyphAdvances(glyphCount, glyphIndices?.getPointer(this), glyphAdvances?.getPointer(this), isSideways) }
    fun GetGdiCompatibleGlyphAdvances(emSize: Float, pixelsPerDip: Float, transform: CPointer<*>?, useGdiNatural: Int, isSideways: Int, glyphCount: UInt, glyphIndices: CPointer<*>?, glyphAdvances: CPointer<*>?): Int = checkHresult(abiIDWriteFontFace1_24(ptr, emSize, pixelsPerDip, transform, useGdiNatural, isSideways, glyphCount, glyphIndices, glyphAdvances))
    fun GetGdiCompatibleGlyphAdvances(emSize: Float, pixelsPerDip: Float, transform: CValuesRef<*>?, useGdiNatural: Int, isSideways: Int, glyphCount: UInt, glyphIndices: CValuesRef<*>?, glyphAdvances: CValuesRef<*>?): Int = memScoped { GetGdiCompatibleGlyphAdvances(emSize, pixelsPerDip, transform?.getPointer(this), useGdiNatural, isSideways, glyphCount, glyphIndices?.getPointer(this), glyphAdvances?.getPointer(this)) }
    fun GetKerningPairAdjustments(glyphCount: UInt, glyphIndices: CPointer<*>?, glyphAdvanceAdjustments: CPointer<*>?): Int = checkHresult(abiIDWriteFontFace1_25(ptr, glyphCount, glyphIndices, glyphAdvanceAdjustments))
    fun GetKerningPairAdjustments(glyphCount: UInt, glyphIndices: CValuesRef<*>?, glyphAdvanceAdjustments: CValuesRef<*>?): Int = memScoped { GetKerningPairAdjustments(glyphCount, glyphIndices?.getPointer(this), glyphAdvanceAdjustments?.getPointer(this)) }
    fun HasKerningPairs(): Int = abiIDWriteFontFace1_26(ptr)
    fun GetRecommendedRenderingMode_27(fontEmSize: Float, dpiX: Float, dpiY: Float, transform: CPointer<*>?, isSideways: Int, outlineThreshold: Int, measuringMode: Int, renderingMode: CPointer<*>?): Int = checkHresult(abiIDWriteFontFace1_27(ptr, fontEmSize, dpiX, dpiY, transform, isSideways, outlineThreshold, measuringMode, renderingMode))
    fun GetRecommendedRenderingMode_27(fontEmSize: Float, dpiX: Float, dpiY: Float, transform: CValuesRef<*>?, isSideways: Int, outlineThreshold: Int, measuringMode: Int, renderingMode: CValuesRef<*>?): Int = memScoped { GetRecommendedRenderingMode_27(fontEmSize, dpiX, dpiY, transform?.getPointer(this), isSideways, outlineThreshold, measuringMode, renderingMode?.getPointer(this)) }
    fun GetVerticalGlyphVariants(glyphCount: UInt, nominalGlyphIndices: CPointer<*>?, verticalGlyphIndices: CPointer<*>?): Int = checkHresult(abiIDWriteFontFace1_28(ptr, glyphCount, nominalGlyphIndices, verticalGlyphIndices))
    fun GetVerticalGlyphVariants(glyphCount: UInt, nominalGlyphIndices: CValuesRef<*>?, verticalGlyphIndices: CValuesRef<*>?): Int = memScoped { GetVerticalGlyphVariants(glyphCount, nominalGlyphIndices?.getPointer(this), verticalGlyphIndices?.getPointer(this)) }
    fun HasVerticalGlyphVariants(): Int = abiIDWriteFontFace1_29(ptr)

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa71efdb4u, 0x9fdbu, 0x4838u, 0xad90cfc3be8c3dafuL)
    }
}

interface IDWriteFontFace1Impl : IDWriteFontFaceImpl {
    fun GetGdiCompatibleMetrics_19(emSize: Float, pixelsPerDip: Float, transform: COpaquePointer?, fontMetrics: COpaquePointer?): Int
    fun GetUnicodeRanges(maxRangeCount: UInt, unicodeRanges: COpaquePointer?, actualRangeCount: COpaquePointer?): Int
    fun IsMonospacedFont(): Int
    fun GetDesignGlyphAdvances(glyphCount: UInt, glyphIndices: COpaquePointer?, glyphAdvances: COpaquePointer?, isSideways: Int): Int
    fun GetGdiCompatibleGlyphAdvances(emSize: Float, pixelsPerDip: Float, transform: COpaquePointer?, useGdiNatural: Int, isSideways: Int, glyphCount: UInt, glyphIndices: COpaquePointer?, glyphAdvances: COpaquePointer?): Int
    fun GetKerningPairAdjustments(glyphCount: UInt, glyphIndices: COpaquePointer?, glyphAdvanceAdjustments: COpaquePointer?): Int
    fun HasKerningPairs(): Int
    fun GetRecommendedRenderingMode_27(fontEmSize: Float, dpiX: Float, dpiY: Float, transform: COpaquePointer?, isSideways: Int, outlineThreshold: Int, measuringMode: Int, renderingMode: COpaquePointer?): Int
    fun GetVerticalGlyphVariants(glyphCount: UInt, nominalGlyphIndices: COpaquePointer?, verticalGlyphIndices: COpaquePointer?): Int
    fun HasVerticalGlyphVariants(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa71efdb4u, 0x9fdbu, 0x4838u, 0xad90cfc3be8c3dafuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa71efdb4u, 0x9fdbu, 0x4838u, 0xad90cfc3be8c3dafuL), guidOf(0x5f49804du, 0x7024u, 0x4d43u, 0xbfa9d25984f53849uL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace1Impl).GetType() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace1Impl).GetFiles(a0, a1) } },
                null,
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace1Impl).GetSimulations() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace1Impl).IsSymbolFont() } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: Int -> implemented(self) { (it as IDWriteFontFace1Impl).GetDesignGlyphMetrics(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace1Impl).GetGlyphIndices(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace1Impl).TryGetFontTable(a0, a1, a2, a3, a4) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: Float, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: UInt, a5: Int, a6: Int, a7: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace1Impl).GetGlyphRunOutline(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: Float, a2: Int, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace1Impl).GetRecommendedRenderingMode(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: Float, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace1Impl).GetGdiCompatibleMetrics(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: Float, a2: COpaquePointer?, a3: Int, a4: COpaquePointer?, a5: UInt, a6: COpaquePointer?, a7: Int -> implemented(self) { (it as IDWriteFontFace1Impl).GetGdiCompatibleGlyphMetrics(a0, a1, a2, a3, a4, a5, a6, a7) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: Float, a1: Float, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace1Impl).GetGdiCompatibleMetrics_19(a0, a1, a2, a3) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace1Impl).GetUnicodeRanges(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace1Impl).IsMonospacedFont() } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: Int -> implemented(self) { (it as IDWriteFontFace1Impl).GetDesignGlyphAdvances(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: Float, a2: COpaquePointer?, a3: Int, a4: Int, a5: UInt, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace1Impl).GetGdiCompatibleGlyphAdvances(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace1Impl).GetKerningPairAdjustments(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace1Impl).HasKerningPairs() } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: Float, a2: Float, a3: COpaquePointer?, a4: Int, a5: Int, a6: Int, a7: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace1Impl).GetRecommendedRenderingMode_27(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace1Impl).GetVerticalGlyphVariants(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace1Impl).HasVerticalGlyphVariants() } },
            ))
        }
    }
}

private fun abiIDWriteFontFace2_30(self: COpaquePointer?): Int = method(self, 30).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDWriteFontFace2_31(self: COpaquePointer?): UInt = method(self, 31).toCPointer<CFunction<(Long) -> Int>>()!!(address(self)).toUInt()

private fun abiIDWriteFontFace2_32(self: COpaquePointer?): UInt = method(self, 32).toCPointer<CFunction<(Long) -> Int>>()!!(address(self)).toUInt()

private fun abiIDWriteFontFace2_33(self: COpaquePointer?, a0: UInt, a1: UInt, a2: UInt, a3: CPointer<*>?): Int = method(self, 33).toCPointer<CFunction<(Long, Int, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), a2.toInt(), address(a3))

private fun abiIDWriteFontFace2_34(self: COpaquePointer?, a0: Float, a1: Float, a2: Float, a3: CPointer<*>?, a4: Int, a5: Int, a6: Int, a7: CPointer<*>?, a8: CPointer<*>?, a9: CPointer<*>?): Int = method(self, 34).toCPointer<CFunction<(Long, Float, Float, Float, Long, Int, Int, Int, Long, Long, Long) -> Int>>()!!(address(self), a0, a1, a2, address(a3), a4, a5, a6, address(a7), address(a8), address(a9))

open class IDWriteFontFace2(ptr: COpaquePointer) : IDWriteFontFace1(ptr) {
    fun IsColorFont(): Int = abiIDWriteFontFace2_30(ptr)
    fun GetColorPaletteCount(): UInt = abiIDWriteFontFace2_31(ptr)
    fun GetPaletteEntryCount(): UInt = abiIDWriteFontFace2_32(ptr)
    fun GetPaletteEntries(colorPaletteIndex: UInt, firstEntryIndex: UInt, entryCount: UInt, paletteEntries: CPointer<*>?): Int = checkHresult(abiIDWriteFontFace2_33(ptr, colorPaletteIndex, firstEntryIndex, entryCount, paletteEntries))
    fun GetPaletteEntries(colorPaletteIndex: UInt, firstEntryIndex: UInt, entryCount: UInt, paletteEntries: CValuesRef<*>?): Int = memScoped { GetPaletteEntries(colorPaletteIndex, firstEntryIndex, entryCount, paletteEntries?.getPointer(this)) }
    fun GetRecommendedRenderingMode_34(fontEmSize: Float, dpiX: Float, dpiY: Float, transform: CPointer<*>?, isSideways: Int, outlineThreshold: Int, measuringMode: Int, renderingParams: CPointer<*>?, renderingMode: CPointer<*>?, gridFitMode: CPointer<*>?): Int = checkHresult(abiIDWriteFontFace2_34(ptr, fontEmSize, dpiX, dpiY, transform, isSideways, outlineThreshold, measuringMode, renderingParams, renderingMode, gridFitMode))
    fun GetRecommendedRenderingMode_34(fontEmSize: Float, dpiX: Float, dpiY: Float, transform: CValuesRef<*>?, isSideways: Int, outlineThreshold: Int, measuringMode: Int, renderingParams: CValuesRef<*>?, renderingMode: CValuesRef<*>?, gridFitMode: CValuesRef<*>?): Int = memScoped { GetRecommendedRenderingMode_34(fontEmSize, dpiX, dpiY, transform?.getPointer(this), isSideways, outlineThreshold, measuringMode, renderingParams?.getPointer(this), renderingMode?.getPointer(this), gridFitMode?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd8b768ffu, 0x64bcu, 0x4e66u, 0x982bec8e87f693f7uL)
    }
}

interface IDWriteFontFace2Impl : IDWriteFontFace1Impl {
    fun IsColorFont(): Int
    fun GetPaletteEntries(colorPaletteIndex: UInt, firstEntryIndex: UInt, entryCount: UInt, paletteEntries: COpaquePointer?): Int
    fun GetRecommendedRenderingMode_34(fontEmSize: Float, dpiX: Float, dpiY: Float, transform: COpaquePointer?, isSideways: Int, outlineThreshold: Int, measuringMode: Int, renderingParams: COpaquePointer?, renderingMode: COpaquePointer?, gridFitMode: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd8b768ffu, 0x64bcu, 0x4e66u, 0x982bec8e87f693f7uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd8b768ffu, 0x64bcu, 0x4e66u, 0x982bec8e87f693f7uL), guidOf(0xa71efdb4u, 0x9fdbu, 0x4838u, 0xad90cfc3be8c3dafuL), guidOf(0x5f49804du, 0x7024u, 0x4d43u, 0xbfa9d25984f53849uL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace2Impl).GetType() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace2Impl).GetFiles(a0, a1) } },
                null,
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace2Impl).GetSimulations() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace2Impl).IsSymbolFont() } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: Int -> implemented(self) { (it as IDWriteFontFace2Impl).GetDesignGlyphMetrics(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace2Impl).GetGlyphIndices(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace2Impl).TryGetFontTable(a0, a1, a2, a3, a4) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: Float, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: UInt, a5: Int, a6: Int, a7: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace2Impl).GetGlyphRunOutline(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: Float, a2: Int, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace2Impl).GetRecommendedRenderingMode(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: Float, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace2Impl).GetGdiCompatibleMetrics(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: Float, a2: COpaquePointer?, a3: Int, a4: COpaquePointer?, a5: UInt, a6: COpaquePointer?, a7: Int -> implemented(self) { (it as IDWriteFontFace2Impl).GetGdiCompatibleGlyphMetrics(a0, a1, a2, a3, a4, a5, a6, a7) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: Float, a1: Float, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace2Impl).GetGdiCompatibleMetrics_19(a0, a1, a2, a3) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace2Impl).GetUnicodeRanges(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace2Impl).IsMonospacedFont() } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: Int -> implemented(self) { (it as IDWriteFontFace2Impl).GetDesignGlyphAdvances(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: Float, a2: COpaquePointer?, a3: Int, a4: Int, a5: UInt, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace2Impl).GetGdiCompatibleGlyphAdvances(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace2Impl).GetKerningPairAdjustments(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace2Impl).HasKerningPairs() } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: Float, a2: Float, a3: COpaquePointer?, a4: Int, a5: Int, a6: Int, a7: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace2Impl).GetRecommendedRenderingMode_27(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace2Impl).GetVerticalGlyphVariants(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace2Impl).HasVerticalGlyphVariants() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace2Impl).IsColorFont() } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace2Impl).GetPaletteEntries(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: Float, a2: Float, a3: COpaquePointer?, a4: Int, a5: Int, a6: Int, a7: COpaquePointer?, a8: COpaquePointer?, a9: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace2Impl).GetRecommendedRenderingMode_34(a0, a1, a2, a3, a4, a5, a6, a7, a8, a9) } },
            ))
        }
    }
}

private fun abiIDWriteFontFace3_35(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 35).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDWriteFontFace3_36(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 36).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

private fun abiIDWriteFontFace3_37(self: COpaquePointer?): Int = method(self, 37).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDWriteFontFace3_38(self: COpaquePointer?): Int = method(self, 38).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDWriteFontFace3_39(self: COpaquePointer?): Int = method(self, 39).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDWriteFontFace3_40(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 40).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDWriteFontFace3_41(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 41).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDWriteFontFace3_42(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 42).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

private fun abiIDWriteFontFace3_43(self: COpaquePointer?, a0: UInt): Int = method(self, 43).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIDWriteFontFace3_44(self: COpaquePointer?, a0: Float, a1: Float, a2: Float, a3: CPointer<*>?, a4: Int, a5: Int, a6: Int, a7: CPointer<*>?, a8: CPointer<*>?, a9: CPointer<*>?): Int = method(self, 44).toCPointer<CFunction<(Long, Float, Float, Float, Long, Int, Int, Int, Long, Long, Long) -> Int>>()!!(address(self), a0, a1, a2, address(a3), a4, a5, a6, address(a7), address(a8), address(a9))

private fun abiIDWriteFontFace3_45(self: COpaquePointer?, a0: UInt): Int = method(self, 45).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIDWriteFontFace3_46(self: COpaquePointer?, a0: UShort): Int = method(self, 46).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIDWriteFontFace3_47(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: Int, a3: CPointer<*>?): Int = method(self, 47).toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2, address(a3))

private fun abiIDWriteFontFace3_48(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: Int, a3: CPointer<*>?): Int = method(self, 48).toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2, address(a3))

open class IDWriteFontFace3(ptr: COpaquePointer) : IDWriteFontFace2(ptr) {
    fun GetFontFaceReference(fontFaceReference: CPointer<*>?): Int = checkHresult(abiIDWriteFontFace3_35(ptr, fontFaceReference))
    fun GetFontFaceReference(fontFaceReference: CValuesRef<*>?): Int = memScoped { GetFontFaceReference(fontFaceReference?.getPointer(this)) }
    fun GetPanose(panose: CPointer<*>?): Unit = abiIDWriteFontFace3_36(ptr, panose)
    fun GetPanose(panose: CValuesRef<*>?): Unit = memScoped { GetPanose(panose?.getPointer(this)) }
    fun GetWeight(): Int = abiIDWriteFontFace3_37(ptr)
    fun GetStretch(): Int = abiIDWriteFontFace3_38(ptr)
    fun GetStyle(): Int = abiIDWriteFontFace3_39(ptr)
    fun GetFamilyNames(names: CPointer<*>?): Int = checkHresult(abiIDWriteFontFace3_40(ptr, names))
    fun GetFamilyNames(names: CValuesRef<*>?): Int = memScoped { GetFamilyNames(names?.getPointer(this)) }
    fun GetFaceNames(names: CPointer<*>?): Int = checkHresult(abiIDWriteFontFace3_41(ptr, names))
    fun GetFaceNames(names: CValuesRef<*>?): Int = memScoped { GetFaceNames(names?.getPointer(this)) }
    fun GetInformationalStrings(informationalStringID: Int, informationalStrings: CPointer<*>?, exists: CPointer<*>?): Int = checkHresult(abiIDWriteFontFace3_42(ptr, informationalStringID, informationalStrings, exists))
    fun GetInformationalStrings(informationalStringID: Int, informationalStrings: CValuesRef<*>?, exists: CValuesRef<*>?): Int = memScoped { GetInformationalStrings(informationalStringID, informationalStrings?.getPointer(this), exists?.getPointer(this)) }
    fun HasCharacter(unicodeValue: UInt): Int = abiIDWriteFontFace3_43(ptr, unicodeValue)
    fun GetRecommendedRenderingMode_44(fontEmSize: Float, dpiX: Float, dpiY: Float, transform: CPointer<*>?, isSideways: Int, outlineThreshold: Int, measuringMode: Int, renderingParams: CPointer<*>?, renderingMode: CPointer<*>?, gridFitMode: CPointer<*>?): Int = checkHresult(abiIDWriteFontFace3_44(ptr, fontEmSize, dpiX, dpiY, transform, isSideways, outlineThreshold, measuringMode, renderingParams, renderingMode, gridFitMode))
    fun GetRecommendedRenderingMode_44(fontEmSize: Float, dpiX: Float, dpiY: Float, transform: CValuesRef<*>?, isSideways: Int, outlineThreshold: Int, measuringMode: Int, renderingParams: CValuesRef<*>?, renderingMode: CValuesRef<*>?, gridFitMode: CValuesRef<*>?): Int = memScoped { GetRecommendedRenderingMode_44(fontEmSize, dpiX, dpiY, transform?.getPointer(this), isSideways, outlineThreshold, measuringMode, renderingParams?.getPointer(this), renderingMode?.getPointer(this), gridFitMode?.getPointer(this)) }
    fun IsCharacterLocal(unicodeValue: UInt): Int = abiIDWriteFontFace3_45(ptr, unicodeValue)
    fun IsGlyphLocal(glyphId: UShort): Int = abiIDWriteFontFace3_46(ptr, glyphId)
    fun AreCharactersLocal(characters: CPointer<*>?, characterCount: UInt, enqueueIfNotLocal: Int, isLocal: CPointer<*>?): Int = checkHresult(abiIDWriteFontFace3_47(ptr, characters, characterCount, enqueueIfNotLocal, isLocal))
    fun AreCharactersLocal(characters: CValuesRef<*>?, characterCount: UInt, enqueueIfNotLocal: Int, isLocal: CValuesRef<*>?): Int = memScoped { AreCharactersLocal(characters?.getPointer(this), characterCount, enqueueIfNotLocal, isLocal?.getPointer(this)) }
    fun AreGlyphsLocal(glyphIndices: CPointer<*>?, glyphCount: UInt, enqueueIfNotLocal: Int, isLocal: CPointer<*>?): Int = checkHresult(abiIDWriteFontFace3_48(ptr, glyphIndices, glyphCount, enqueueIfNotLocal, isLocal))
    fun AreGlyphsLocal(glyphIndices: CValuesRef<*>?, glyphCount: UInt, enqueueIfNotLocal: Int, isLocal: CValuesRef<*>?): Int = memScoped { AreGlyphsLocal(glyphIndices?.getPointer(this), glyphCount, enqueueIfNotLocal, isLocal?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd37d7598u, 0x9beu, 0x4222u, 0xa2362081341cc1f2uL)
    }
}

interface IDWriteFontFace3Impl : IDWriteFontFace2Impl {
    fun GetFontFaceReference(fontFaceReference: COpaquePointer?): Int
    fun GetWeight(): Int
    fun GetStretch(): Int
    fun GetStyle(): Int
    fun GetFamilyNames(names: COpaquePointer?): Int
    fun GetFaceNames(names: COpaquePointer?): Int
    fun GetInformationalStrings(informationalStringID: Int, informationalStrings: COpaquePointer?, exists: COpaquePointer?): Int
    fun HasCharacter(unicodeValue: UInt): Int
    fun GetRecommendedRenderingMode_44(fontEmSize: Float, dpiX: Float, dpiY: Float, transform: COpaquePointer?, isSideways: Int, outlineThreshold: Int, measuringMode: Int, renderingParams: COpaquePointer?, renderingMode: COpaquePointer?, gridFitMode: COpaquePointer?): Int
    fun IsCharacterLocal(unicodeValue: UInt): Int
    fun IsGlyphLocal(glyphId: UShort): Int
    fun AreCharactersLocal(characters: COpaquePointer?, characterCount: UInt, enqueueIfNotLocal: Int, isLocal: COpaquePointer?): Int
    fun AreGlyphsLocal(glyphIndices: COpaquePointer?, glyphCount: UInt, enqueueIfNotLocal: Int, isLocal: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd37d7598u, 0x9beu, 0x4222u, 0xa2362081341cc1f2uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd37d7598u, 0x9beu, 0x4222u, 0xa2362081341cc1f2uL), guidOf(0xd8b768ffu, 0x64bcu, 0x4e66u, 0x982bec8e87f693f7uL), guidOf(0xa71efdb4u, 0x9fdbu, 0x4838u, 0xad90cfc3be8c3dafuL), guidOf(0x5f49804du, 0x7024u, 0x4d43u, 0xbfa9d25984f53849uL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace3Impl).GetType() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace3Impl).GetFiles(a0, a1) } },
                null,
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace3Impl).GetSimulations() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace3Impl).IsSymbolFont() } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: Int -> implemented(self) { (it as IDWriteFontFace3Impl).GetDesignGlyphMetrics(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace3Impl).GetGlyphIndices(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace3Impl).TryGetFontTable(a0, a1, a2, a3, a4) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: Float, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: UInt, a5: Int, a6: Int, a7: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace3Impl).GetGlyphRunOutline(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: Float, a2: Int, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace3Impl).GetRecommendedRenderingMode(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: Float, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace3Impl).GetGdiCompatibleMetrics(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: Float, a2: COpaquePointer?, a3: Int, a4: COpaquePointer?, a5: UInt, a6: COpaquePointer?, a7: Int -> implemented(self) { (it as IDWriteFontFace3Impl).GetGdiCompatibleGlyphMetrics(a0, a1, a2, a3, a4, a5, a6, a7) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: Float, a1: Float, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace3Impl).GetGdiCompatibleMetrics_19(a0, a1, a2, a3) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace3Impl).GetUnicodeRanges(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace3Impl).IsMonospacedFont() } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: Int -> implemented(self) { (it as IDWriteFontFace3Impl).GetDesignGlyphAdvances(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: Float, a2: COpaquePointer?, a3: Int, a4: Int, a5: UInt, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace3Impl).GetGdiCompatibleGlyphAdvances(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace3Impl).GetKerningPairAdjustments(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace3Impl).HasKerningPairs() } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: Float, a2: Float, a3: COpaquePointer?, a4: Int, a5: Int, a6: Int, a7: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace3Impl).GetRecommendedRenderingMode_27(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace3Impl).GetVerticalGlyphVariants(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace3Impl).HasVerticalGlyphVariants() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace3Impl).IsColorFont() } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace3Impl).GetPaletteEntries(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: Float, a2: Float, a3: COpaquePointer?, a4: Int, a5: Int, a6: Int, a7: COpaquePointer?, a8: COpaquePointer?, a9: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace3Impl).GetRecommendedRenderingMode_34(a0, a1, a2, a3, a4, a5, a6, a7, a8, a9) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace3Impl).GetFontFaceReference(a0) } },
                null,
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace3Impl).GetWeight() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace3Impl).GetStretch() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace3Impl).GetStyle() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace3Impl).GetFamilyNames(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace3Impl).GetFaceNames(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace3Impl).GetInformationalStrings(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IDWriteFontFace3Impl).HasCharacter(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: Float, a2: Float, a3: COpaquePointer?, a4: Int, a5: Int, a6: Int, a7: COpaquePointer?, a8: COpaquePointer?, a9: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace3Impl).GetRecommendedRenderingMode_44(a0, a1, a2, a3, a4, a5, a6, a7, a8, a9) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IDWriteFontFace3Impl).IsCharacterLocal(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UShort -> implemented(self) { (it as IDWriteFontFace3Impl).IsGlyphLocal(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace3Impl).AreCharactersLocal(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace3Impl).AreGlyphsLocal(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIDWriteFontFace4_49(self: COpaquePointer?, a0: UShort, a1: UInt, a2: UInt, a3: CPointer<*>?): Int = method(self, 49).toCPointer<CFunction<(Long, Int, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), a2.toInt(), address(a3))

private fun abiIDWriteFontFace4_50(self: COpaquePointer?): Int = method(self, 50).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDWriteFontFace4_51(self: COpaquePointer?, a0: UShort, a1: UInt, a2: Int, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 51).toCPointer<CFunction<(Long, Int, Int, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), a2, address(a3), address(a4))

private fun abiIDWriteFontFace4_52(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 52).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

open class IDWriteFontFace4(ptr: COpaquePointer) : IDWriteFontFace3(ptr) {
    fun GetGlyphImageFormats(glyphId: UShort, pixelsPerEmFirst: UInt, pixelsPerEmLast: UInt, glyphImageFormats: CPointer<*>?): Int = checkHresult(abiIDWriteFontFace4_49(ptr, glyphId, pixelsPerEmFirst, pixelsPerEmLast, glyphImageFormats))
    fun GetGlyphImageFormats(glyphId: UShort, pixelsPerEmFirst: UInt, pixelsPerEmLast: UInt, glyphImageFormats: CValuesRef<*>?): Int = memScoped { GetGlyphImageFormats(glyphId, pixelsPerEmFirst, pixelsPerEmLast, glyphImageFormats?.getPointer(this)) }
    fun GetGlyphImageFormats_50(): Int = abiIDWriteFontFace4_50(ptr)
    fun GetGlyphImageData(glyphId: UShort, pixelsPerEm: UInt, glyphImageFormat: Int, glyphData: CPointer<*>?, glyphDataContext: CPointer<*>?): Int = checkHresult(abiIDWriteFontFace4_51(ptr, glyphId, pixelsPerEm, glyphImageFormat, glyphData, glyphDataContext))
    fun GetGlyphImageData(glyphId: UShort, pixelsPerEm: UInt, glyphImageFormat: Int, glyphData: CValuesRef<*>?, glyphDataContext: CValuesRef<*>?): Int = memScoped { GetGlyphImageData(glyphId, pixelsPerEm, glyphImageFormat, glyphData?.getPointer(this), glyphDataContext?.getPointer(this)) }
    fun ReleaseGlyphImageData(glyphDataContext: CPointer<*>?): Unit = abiIDWriteFontFace4_52(ptr, glyphDataContext)
    fun ReleaseGlyphImageData(glyphDataContext: CValuesRef<*>?): Unit = memScoped { ReleaseGlyphImageData(glyphDataContext?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x27f2a904u, 0x4eb8u, 0x441du, 0x96780563f53e3e2fuL)
    }
}

interface IDWriteFontFace4Impl : IDWriteFontFace3Impl {
    fun GetGlyphImageFormats(glyphId: UShort, pixelsPerEmFirst: UInt, pixelsPerEmLast: UInt, glyphImageFormats: COpaquePointer?): Int
    fun GetGlyphImageFormats_50(): Int
    fun GetGlyphImageData(glyphId: UShort, pixelsPerEm: UInt, glyphImageFormat: Int, glyphData: COpaquePointer?, glyphDataContext: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x27f2a904u, 0x4eb8u, 0x441du, 0x96780563f53e3e2fuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x27f2a904u, 0x4eb8u, 0x441du, 0x96780563f53e3e2fuL), guidOf(0xd37d7598u, 0x9beu, 0x4222u, 0xa2362081341cc1f2uL), guidOf(0xd8b768ffu, 0x64bcu, 0x4e66u, 0x982bec8e87f693f7uL), guidOf(0xa71efdb4u, 0x9fdbu, 0x4838u, 0xad90cfc3be8c3dafuL), guidOf(0x5f49804du, 0x7024u, 0x4d43u, 0xbfa9d25984f53849uL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace4Impl).GetType() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace4Impl).GetFiles(a0, a1) } },
                null,
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace4Impl).GetSimulations() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace4Impl).IsSymbolFont() } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: Int -> implemented(self) { (it as IDWriteFontFace4Impl).GetDesignGlyphMetrics(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace4Impl).GetGlyphIndices(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace4Impl).TryGetFontTable(a0, a1, a2, a3, a4) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: Float, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: UInt, a5: Int, a6: Int, a7: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace4Impl).GetGlyphRunOutline(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: Float, a2: Int, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace4Impl).GetRecommendedRenderingMode(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: Float, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace4Impl).GetGdiCompatibleMetrics(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: Float, a2: COpaquePointer?, a3: Int, a4: COpaquePointer?, a5: UInt, a6: COpaquePointer?, a7: Int -> implemented(self) { (it as IDWriteFontFace4Impl).GetGdiCompatibleGlyphMetrics(a0, a1, a2, a3, a4, a5, a6, a7) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: Float, a1: Float, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace4Impl).GetGdiCompatibleMetrics_19(a0, a1, a2, a3) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace4Impl).GetUnicodeRanges(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace4Impl).IsMonospacedFont() } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: Int -> implemented(self) { (it as IDWriteFontFace4Impl).GetDesignGlyphAdvances(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: Float, a2: COpaquePointer?, a3: Int, a4: Int, a5: UInt, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace4Impl).GetGdiCompatibleGlyphAdvances(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace4Impl).GetKerningPairAdjustments(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace4Impl).HasKerningPairs() } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: Float, a2: Float, a3: COpaquePointer?, a4: Int, a5: Int, a6: Int, a7: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace4Impl).GetRecommendedRenderingMode_27(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace4Impl).GetVerticalGlyphVariants(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace4Impl).HasVerticalGlyphVariants() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace4Impl).IsColorFont() } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace4Impl).GetPaletteEntries(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: Float, a2: Float, a3: COpaquePointer?, a4: Int, a5: Int, a6: Int, a7: COpaquePointer?, a8: COpaquePointer?, a9: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace4Impl).GetRecommendedRenderingMode_34(a0, a1, a2, a3, a4, a5, a6, a7, a8, a9) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace4Impl).GetFontFaceReference(a0) } },
                null,
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace4Impl).GetWeight() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace4Impl).GetStretch() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace4Impl).GetStyle() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace4Impl).GetFamilyNames(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace4Impl).GetFaceNames(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace4Impl).GetInformationalStrings(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IDWriteFontFace4Impl).HasCharacter(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: Float, a2: Float, a3: COpaquePointer?, a4: Int, a5: Int, a6: Int, a7: COpaquePointer?, a8: COpaquePointer?, a9: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace4Impl).GetRecommendedRenderingMode_44(a0, a1, a2, a3, a4, a5, a6, a7, a8, a9) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IDWriteFontFace4Impl).IsCharacterLocal(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UShort -> implemented(self) { (it as IDWriteFontFace4Impl).IsGlyphLocal(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace4Impl).AreCharactersLocal(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace4Impl).AreGlyphsLocal(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: UInt, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace4Impl).GetGlyphImageFormats(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace4Impl).GetGlyphImageFormats_50() } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: UInt, a2: Int, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace4Impl).GetGlyphImageData(a0, a1, a2, a3, a4) } },
                null,
            ))
        }
    }
}

private fun abiIDWriteFontFace5_53(self: COpaquePointer?): UInt = method(self, 53).toCPointer<CFunction<(Long) -> Int>>()!!(address(self)).toUInt()

private fun abiIDWriteFontFace5_54(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 54).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIDWriteFontFace5_55(self: COpaquePointer?): Int = method(self, 55).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDWriteFontFace5_56(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 56).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDWriteFontFace5_57(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 57).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IDWriteFontFace5(ptr: COpaquePointer) : IDWriteFontFace4(ptr) {
    fun GetFontAxisValueCount(): UInt = abiIDWriteFontFace5_53(ptr)
    fun GetFontAxisValues(fontAxisValues: CPointer<*>?, fontAxisValueCount: UInt): Int = checkHresult(abiIDWriteFontFace5_54(ptr, fontAxisValues, fontAxisValueCount))
    fun GetFontAxisValues(fontAxisValues: CValuesRef<*>?, fontAxisValueCount: UInt): Int = memScoped { GetFontAxisValues(fontAxisValues?.getPointer(this), fontAxisValueCount) }
    fun HasVariations(): Int = abiIDWriteFontFace5_55(ptr)
    fun GetFontResource(fontResource: CPointer<*>?): Int = checkHresult(abiIDWriteFontFace5_56(ptr, fontResource))
    fun GetFontResource(fontResource: CValuesRef<*>?): Int = memScoped { GetFontResource(fontResource?.getPointer(this)) }
    fun Equals(fontFace: CPointer<*>?): Int = abiIDWriteFontFace5_57(ptr, fontFace)
    fun Equals(fontFace: CValuesRef<*>?): Int = memScoped { Equals(fontFace?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x98eff3a5u, 0xb667u, 0x479au, 0xb145e2fa5b9fdc29uL)
    }
}

interface IDWriteFontFace5Impl : IDWriteFontFace4Impl {
    fun GetFontAxisValues(fontAxisValues: COpaquePointer?, fontAxisValueCount: UInt): Int
    fun HasVariations(): Int
    fun GetFontResource(fontResource: COpaquePointer?): Int
    fun Equals(fontFace: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x98eff3a5u, 0xb667u, 0x479au, 0xb145e2fa5b9fdc29uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x98eff3a5u, 0xb667u, 0x479au, 0xb145e2fa5b9fdc29uL), guidOf(0x27f2a904u, 0x4eb8u, 0x441du, 0x96780563f53e3e2fuL), guidOf(0xd37d7598u, 0x9beu, 0x4222u, 0xa2362081341cc1f2uL), guidOf(0xd8b768ffu, 0x64bcu, 0x4e66u, 0x982bec8e87f693f7uL), guidOf(0xa71efdb4u, 0x9fdbu, 0x4838u, 0xad90cfc3be8c3dafuL), guidOf(0x5f49804du, 0x7024u, 0x4d43u, 0xbfa9d25984f53849uL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace5Impl).GetType() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace5Impl).GetFiles(a0, a1) } },
                null,
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace5Impl).GetSimulations() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace5Impl).IsSymbolFont() } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: Int -> implemented(self) { (it as IDWriteFontFace5Impl).GetDesignGlyphMetrics(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace5Impl).GetGlyphIndices(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace5Impl).TryGetFontTable(a0, a1, a2, a3, a4) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: Float, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: UInt, a5: Int, a6: Int, a7: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace5Impl).GetGlyphRunOutline(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: Float, a2: Int, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace5Impl).GetRecommendedRenderingMode(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: Float, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace5Impl).GetGdiCompatibleMetrics(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: Float, a2: COpaquePointer?, a3: Int, a4: COpaquePointer?, a5: UInt, a6: COpaquePointer?, a7: Int -> implemented(self) { (it as IDWriteFontFace5Impl).GetGdiCompatibleGlyphMetrics(a0, a1, a2, a3, a4, a5, a6, a7) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: Float, a1: Float, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace5Impl).GetGdiCompatibleMetrics_19(a0, a1, a2, a3) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace5Impl).GetUnicodeRanges(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace5Impl).IsMonospacedFont() } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: Int -> implemented(self) { (it as IDWriteFontFace5Impl).GetDesignGlyphAdvances(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: Float, a2: COpaquePointer?, a3: Int, a4: Int, a5: UInt, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace5Impl).GetGdiCompatibleGlyphAdvances(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace5Impl).GetKerningPairAdjustments(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace5Impl).HasKerningPairs() } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: Float, a2: Float, a3: COpaquePointer?, a4: Int, a5: Int, a6: Int, a7: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace5Impl).GetRecommendedRenderingMode_27(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace5Impl).GetVerticalGlyphVariants(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace5Impl).HasVerticalGlyphVariants() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace5Impl).IsColorFont() } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace5Impl).GetPaletteEntries(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: Float, a2: Float, a3: COpaquePointer?, a4: Int, a5: Int, a6: Int, a7: COpaquePointer?, a8: COpaquePointer?, a9: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace5Impl).GetRecommendedRenderingMode_34(a0, a1, a2, a3, a4, a5, a6, a7, a8, a9) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace5Impl).GetFontFaceReference(a0) } },
                null,
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace5Impl).GetWeight() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace5Impl).GetStretch() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace5Impl).GetStyle() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace5Impl).GetFamilyNames(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace5Impl).GetFaceNames(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace5Impl).GetInformationalStrings(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IDWriteFontFace5Impl).HasCharacter(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: Float, a2: Float, a3: COpaquePointer?, a4: Int, a5: Int, a6: Int, a7: COpaquePointer?, a8: COpaquePointer?, a9: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace5Impl).GetRecommendedRenderingMode_44(a0, a1, a2, a3, a4, a5, a6, a7, a8, a9) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IDWriteFontFace5Impl).IsCharacterLocal(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UShort -> implemented(self) { (it as IDWriteFontFace5Impl).IsGlyphLocal(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace5Impl).AreCharactersLocal(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace5Impl).AreGlyphsLocal(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: UInt, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace5Impl).GetGlyphImageFormats(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace5Impl).GetGlyphImageFormats_50() } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: UInt, a2: Int, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace5Impl).GetGlyphImageData(a0, a1, a2, a3, a4) } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IDWriteFontFace5Impl).GetFontAxisValues(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace5Impl).HasVariations() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace5Impl).GetFontResource(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace5Impl).Equals(a0) } },
            ))
        }
    }
}

private fun abiIDWriteFontFace6_58(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 58).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIDWriteFontFace6_59(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 59).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

open class IDWriteFontFace6(ptr: COpaquePointer) : IDWriteFontFace5(ptr) {
    fun GetFamilyNames_58(fontFamilyModel: Int, names: CPointer<*>?): Int = checkHresult(abiIDWriteFontFace6_58(ptr, fontFamilyModel, names))
    fun GetFamilyNames_58(fontFamilyModel: Int, names: CValuesRef<*>?): Int = memScoped { GetFamilyNames_58(fontFamilyModel, names?.getPointer(this)) }
    fun GetFaceNames_59(fontFamilyModel: Int, names: CPointer<*>?): Int = checkHresult(abiIDWriteFontFace6_59(ptr, fontFamilyModel, names))
    fun GetFaceNames_59(fontFamilyModel: Int, names: CValuesRef<*>?): Int = memScoped { GetFaceNames_59(fontFamilyModel, names?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc4b1fe1bu, 0x6e84u, 0x47d5u, 0xb54ca597981b06aduL)
    }
}

interface IDWriteFontFace6Impl : IDWriteFontFace5Impl {
    fun GetFamilyNames_58(fontFamilyModel: Int, names: COpaquePointer?): Int
    fun GetFaceNames_59(fontFamilyModel: Int, names: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc4b1fe1bu, 0x6e84u, 0x47d5u, 0xb54ca597981b06aduL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc4b1fe1bu, 0x6e84u, 0x47d5u, 0xb54ca597981b06aduL), guidOf(0x98eff3a5u, 0xb667u, 0x479au, 0xb145e2fa5b9fdc29uL), guidOf(0x27f2a904u, 0x4eb8u, 0x441du, 0x96780563f53e3e2fuL), guidOf(0xd37d7598u, 0x9beu, 0x4222u, 0xa2362081341cc1f2uL), guidOf(0xd8b768ffu, 0x64bcu, 0x4e66u, 0x982bec8e87f693f7uL), guidOf(0xa71efdb4u, 0x9fdbu, 0x4838u, 0xad90cfc3be8c3dafuL), guidOf(0x5f49804du, 0x7024u, 0x4d43u, 0xbfa9d25984f53849uL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace6Impl).GetType() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace6Impl).GetFiles(a0, a1) } },
                null,
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace6Impl).GetSimulations() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace6Impl).IsSymbolFont() } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: Int -> implemented(self) { (it as IDWriteFontFace6Impl).GetDesignGlyphMetrics(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace6Impl).GetGlyphIndices(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace6Impl).TryGetFontTable(a0, a1, a2, a3, a4) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: Float, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: UInt, a5: Int, a6: Int, a7: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace6Impl).GetGlyphRunOutline(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: Float, a2: Int, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace6Impl).GetRecommendedRenderingMode(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: Float, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace6Impl).GetGdiCompatibleMetrics(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: Float, a2: COpaquePointer?, a3: Int, a4: COpaquePointer?, a5: UInt, a6: COpaquePointer?, a7: Int -> implemented(self) { (it as IDWriteFontFace6Impl).GetGdiCompatibleGlyphMetrics(a0, a1, a2, a3, a4, a5, a6, a7) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: Float, a1: Float, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace6Impl).GetGdiCompatibleMetrics_19(a0, a1, a2, a3) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace6Impl).GetUnicodeRanges(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace6Impl).IsMonospacedFont() } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: Int -> implemented(self) { (it as IDWriteFontFace6Impl).GetDesignGlyphAdvances(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: Float, a2: COpaquePointer?, a3: Int, a4: Int, a5: UInt, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace6Impl).GetGdiCompatibleGlyphAdvances(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace6Impl).GetKerningPairAdjustments(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace6Impl).HasKerningPairs() } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: Float, a2: Float, a3: COpaquePointer?, a4: Int, a5: Int, a6: Int, a7: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace6Impl).GetRecommendedRenderingMode_27(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace6Impl).GetVerticalGlyphVariants(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace6Impl).HasVerticalGlyphVariants() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace6Impl).IsColorFont() } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace6Impl).GetPaletteEntries(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: Float, a2: Float, a3: COpaquePointer?, a4: Int, a5: Int, a6: Int, a7: COpaquePointer?, a8: COpaquePointer?, a9: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace6Impl).GetRecommendedRenderingMode_34(a0, a1, a2, a3, a4, a5, a6, a7, a8, a9) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace6Impl).GetFontFaceReference(a0) } },
                null,
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace6Impl).GetWeight() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace6Impl).GetStretch() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace6Impl).GetStyle() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace6Impl).GetFamilyNames(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace6Impl).GetFaceNames(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace6Impl).GetInformationalStrings(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IDWriteFontFace6Impl).HasCharacter(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: Float, a2: Float, a3: COpaquePointer?, a4: Int, a5: Int, a6: Int, a7: COpaquePointer?, a8: COpaquePointer?, a9: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace6Impl).GetRecommendedRenderingMode_44(a0, a1, a2, a3, a4, a5, a6, a7, a8, a9) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IDWriteFontFace6Impl).IsCharacterLocal(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UShort -> implemented(self) { (it as IDWriteFontFace6Impl).IsGlyphLocal(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace6Impl).AreCharactersLocal(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace6Impl).AreGlyphsLocal(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: UInt, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace6Impl).GetGlyphImageFormats(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace6Impl).GetGlyphImageFormats_50() } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: UInt, a2: Int, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace6Impl).GetGlyphImageData(a0, a1, a2, a3, a4) } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IDWriteFontFace6Impl).GetFontAxisValues(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace6Impl).HasVariations() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace6Impl).GetFontResource(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace6Impl).Equals(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace6Impl).GetFamilyNames_58(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace6Impl).GetFaceNames_59(a0, a1) } },
            ))
        }
    }
}

private fun abiIDWriteFontFace7_60(self: COpaquePointer?, a0: Int): Int = method(self, 60).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIDWriteFontFace7_61(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?): Int = method(self, 61).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

open class IDWriteFontFace7(ptr: COpaquePointer) : IDWriteFontFace6(ptr) {
    fun GetPaintFeatureLevel(glyphImageFormat: Int): Int = abiIDWriteFontFace7_60(ptr, glyphImageFormat)
    fun CreatePaintReader(glyphImageFormat: Int, paintFeatureLevel: Int, paintReader: CPointer<*>?): Int = checkHresult(abiIDWriteFontFace7_61(ptr, glyphImageFormat, paintFeatureLevel, paintReader))
    fun CreatePaintReader(glyphImageFormat: Int, paintFeatureLevel: Int, paintReader: CValuesRef<*>?): Int = memScoped { CreatePaintReader(glyphImageFormat, paintFeatureLevel, paintReader?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3945b85bu, 0xbc95u, 0x40f7u, 0xb72c8b73bfc7e13buL)
    }
}

interface IDWriteFontFace7Impl : IDWriteFontFace6Impl {
    fun GetPaintFeatureLevel(glyphImageFormat: Int): Int
    fun CreatePaintReader(glyphImageFormat: Int, paintFeatureLevel: Int, paintReader: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3945b85bu, 0xbc95u, 0x40f7u, 0xb72c8b73bfc7e13buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3945b85bu, 0xbc95u, 0x40f7u, 0xb72c8b73bfc7e13buL), guidOf(0xc4b1fe1bu, 0x6e84u, 0x47d5u, 0xb54ca597981b06aduL), guidOf(0x98eff3a5u, 0xb667u, 0x479au, 0xb145e2fa5b9fdc29uL), guidOf(0x27f2a904u, 0x4eb8u, 0x441du, 0x96780563f53e3e2fuL), guidOf(0xd37d7598u, 0x9beu, 0x4222u, 0xa2362081341cc1f2uL), guidOf(0xd8b768ffu, 0x64bcu, 0x4e66u, 0x982bec8e87f693f7uL), guidOf(0xa71efdb4u, 0x9fdbu, 0x4838u, 0xad90cfc3be8c3dafuL), guidOf(0x5f49804du, 0x7024u, 0x4d43u, 0xbfa9d25984f53849uL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace7Impl).GetType() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace7Impl).GetFiles(a0, a1) } },
                null,
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace7Impl).GetSimulations() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace7Impl).IsSymbolFont() } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: Int -> implemented(self) { (it as IDWriteFontFace7Impl).GetDesignGlyphMetrics(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace7Impl).GetGlyphIndices(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace7Impl).TryGetFontTable(a0, a1, a2, a3, a4) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: Float, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: UInt, a5: Int, a6: Int, a7: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace7Impl).GetGlyphRunOutline(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: Float, a2: Int, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace7Impl).GetRecommendedRenderingMode(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: Float, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace7Impl).GetGdiCompatibleMetrics(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: Float, a2: COpaquePointer?, a3: Int, a4: COpaquePointer?, a5: UInt, a6: COpaquePointer?, a7: Int -> implemented(self) { (it as IDWriteFontFace7Impl).GetGdiCompatibleGlyphMetrics(a0, a1, a2, a3, a4, a5, a6, a7) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: Float, a1: Float, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace7Impl).GetGdiCompatibleMetrics_19(a0, a1, a2, a3) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace7Impl).GetUnicodeRanges(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace7Impl).IsMonospacedFont() } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: Int -> implemented(self) { (it as IDWriteFontFace7Impl).GetDesignGlyphAdvances(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: Float, a2: COpaquePointer?, a3: Int, a4: Int, a5: UInt, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace7Impl).GetGdiCompatibleGlyphAdvances(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace7Impl).GetKerningPairAdjustments(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace7Impl).HasKerningPairs() } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: Float, a2: Float, a3: COpaquePointer?, a4: Int, a5: Int, a6: Int, a7: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace7Impl).GetRecommendedRenderingMode_27(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace7Impl).GetVerticalGlyphVariants(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace7Impl).HasVerticalGlyphVariants() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace7Impl).IsColorFont() } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace7Impl).GetPaletteEntries(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: Float, a2: Float, a3: COpaquePointer?, a4: Int, a5: Int, a6: Int, a7: COpaquePointer?, a8: COpaquePointer?, a9: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace7Impl).GetRecommendedRenderingMode_34(a0, a1, a2, a3, a4, a5, a6, a7, a8, a9) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace7Impl).GetFontFaceReference(a0) } },
                null,
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace7Impl).GetWeight() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace7Impl).GetStretch() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace7Impl).GetStyle() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace7Impl).GetFamilyNames(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace7Impl).GetFaceNames(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace7Impl).GetInformationalStrings(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IDWriteFontFace7Impl).HasCharacter(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: Float, a2: Float, a3: COpaquePointer?, a4: Int, a5: Int, a6: Int, a7: COpaquePointer?, a8: COpaquePointer?, a9: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace7Impl).GetRecommendedRenderingMode_44(a0, a1, a2, a3, a4, a5, a6, a7, a8, a9) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IDWriteFontFace7Impl).IsCharacterLocal(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UShort -> implemented(self) { (it as IDWriteFontFace7Impl).IsGlyphLocal(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace7Impl).AreCharactersLocal(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace7Impl).AreGlyphsLocal(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: UInt, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace7Impl).GetGlyphImageFormats(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace7Impl).GetGlyphImageFormats_50() } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: UInt, a2: Int, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace7Impl).GetGlyphImageData(a0, a1, a2, a3, a4) } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IDWriteFontFace7Impl).GetFontAxisValues(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace7Impl).HasVariations() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace7Impl).GetFontResource(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace7Impl).Equals(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace7Impl).GetFamilyNames_58(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace7Impl).GetFaceNames_59(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDWriteFontFace7Impl).GetPaintFeatureLevel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IDWriteFontFace7Impl).CreatePaintReader(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIDWriteFontFaceReference_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDWriteFontFaceReference_4(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIDWriteFontFaceReference_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDWriteFontFaceReference_6(self: COpaquePointer?): UInt = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self)).toUInt()

private fun abiIDWriteFontFaceReference_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDWriteFontFaceReference_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDWriteFontFaceReference_9(self: COpaquePointer?): ULong = method(self, 9).toCPointer<CFunction<(Long) -> Long>>()!!(address(self)).toULong()

private fun abiIDWriteFontFaceReference_10(self: COpaquePointer?): ULong = method(self, 10).toCPointer<CFunction<(Long) -> Long>>()!!(address(self)).toULong()

private fun abiIDWriteFontFaceReference_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDWriteFontFaceReference_12(self: COpaquePointer?): Int = method(self, 12).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDWriteFontFaceReference_13(self: COpaquePointer?): Int = method(self, 13).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDWriteFontFaceReference_14(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIDWriteFontFaceReference_15(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIDWriteFontFaceReference_16(self: COpaquePointer?, a0: ULong, a1: ULong): Int = method(self, 16).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0.toLong(), a1.toLong())

open class IDWriteFontFaceReference(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun CreateFontFace(fontFace: CPointer<*>?): Int = checkHresult(abiIDWriteFontFaceReference_3(ptr, fontFace))
    fun CreateFontFace(fontFace: CValuesRef<*>?): Int = memScoped { CreateFontFace(fontFace?.getPointer(this)) }
    fun CreateFontFaceWithSimulations(fontFaceSimulationFlags: Int, fontFace: CPointer<*>?): Int = checkHresult(abiIDWriteFontFaceReference_4(ptr, fontFaceSimulationFlags, fontFace))
    fun CreateFontFaceWithSimulations(fontFaceSimulationFlags: Int, fontFace: CValuesRef<*>?): Int = memScoped { CreateFontFaceWithSimulations(fontFaceSimulationFlags, fontFace?.getPointer(this)) }
    fun Equals(fontFaceReference: CPointer<*>?): Int = abiIDWriteFontFaceReference_5(ptr, fontFaceReference)
    fun Equals(fontFaceReference: CValuesRef<*>?): Int = memScoped { Equals(fontFaceReference?.getPointer(this)) }
    fun GetFontFaceIndex(): UInt = abiIDWriteFontFaceReference_6(ptr)
    fun GetSimulations(): Int = abiIDWriteFontFaceReference_7(ptr)
    fun GetFontFile(fontFile: CPointer<*>?): Int = checkHresult(abiIDWriteFontFaceReference_8(ptr, fontFile))
    fun GetFontFile(fontFile: CValuesRef<*>?): Int = memScoped { GetFontFile(fontFile?.getPointer(this)) }
    fun GetLocalFileSize(): ULong = abiIDWriteFontFaceReference_9(ptr)
    fun GetFileSize(): ULong = abiIDWriteFontFaceReference_10(ptr)
    fun GetFileTime(lastWriteTime: CPointer<*>?): Int = checkHresult(abiIDWriteFontFaceReference_11(ptr, lastWriteTime))
    fun GetFileTime(lastWriteTime: CValuesRef<*>?): Int = memScoped { GetFileTime(lastWriteTime?.getPointer(this)) }
    fun GetLocality(): Int = abiIDWriteFontFaceReference_12(ptr)
    fun EnqueueFontDownloadRequest(): Int = checkHresult(abiIDWriteFontFaceReference_13(ptr))
    fun EnqueueCharacterDownloadRequest(characters: CPointer<*>?, characterCount: UInt): Int = checkHresult(abiIDWriteFontFaceReference_14(ptr, characters, characterCount))
    fun EnqueueCharacterDownloadRequest(characters: CValuesRef<*>?, characterCount: UInt): Int = memScoped { EnqueueCharacterDownloadRequest(characters?.getPointer(this), characterCount) }
    fun EnqueueGlyphDownloadRequest(glyphIndices: CPointer<*>?, glyphCount: UInt): Int = checkHresult(abiIDWriteFontFaceReference_15(ptr, glyphIndices, glyphCount))
    fun EnqueueGlyphDownloadRequest(glyphIndices: CValuesRef<*>?, glyphCount: UInt): Int = memScoped { EnqueueGlyphDownloadRequest(glyphIndices?.getPointer(this), glyphCount) }
    fun EnqueueFileFragmentDownloadRequest(fileOffset: ULong, fragmentSize: ULong): Int = checkHresult(abiIDWriteFontFaceReference_16(ptr, fileOffset, fragmentSize))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5e7fa7cau, 0xdde3u, 0x424cu, 0x89f09fcd6fed58cduL)
    }
}

interface IDWriteFontFaceReferenceImpl {
    fun CreateFontFace(fontFace: COpaquePointer?): Int
    fun CreateFontFaceWithSimulations(fontFaceSimulationFlags: Int, fontFace: COpaquePointer?): Int
    fun Equals(fontFaceReference: COpaquePointer?): Int
    fun GetSimulations(): Int
    fun GetFontFile(fontFile: COpaquePointer?): Int
    fun GetFileTime(lastWriteTime: COpaquePointer?): Int
    fun GetLocality(): Int
    fun EnqueueFontDownloadRequest(): Int
    fun EnqueueCharacterDownloadRequest(characters: COpaquePointer?, characterCount: UInt): Int
    fun EnqueueGlyphDownloadRequest(glyphIndices: COpaquePointer?, glyphCount: UInt): Int
    fun EnqueueFileFragmentDownloadRequest(fileOffset: ULong, fragmentSize: ULong): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5e7fa7cau, 0xdde3u, 0x424cu, 0x89f09fcd6fed58cduL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x5e7fa7cau, 0xdde3u, 0x424cu, 0x89f09fcd6fed58cduL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFontFaceReferenceImpl).CreateFontFace(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IDWriteFontFaceReferenceImpl).CreateFontFaceWithSimulations(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFontFaceReferenceImpl).Equals(a0) } },
                null,
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteFontFaceReferenceImpl).GetSimulations() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFontFaceReferenceImpl).GetFontFile(a0) } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFontFaceReferenceImpl).GetFileTime(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteFontFaceReferenceImpl).GetLocality() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteFontFaceReferenceImpl).EnqueueFontDownloadRequest() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IDWriteFontFaceReferenceImpl).EnqueueCharacterDownloadRequest(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IDWriteFontFaceReferenceImpl).EnqueueGlyphDownloadRequest(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong -> implemented(self) { (it as IDWriteFontFaceReferenceImpl).EnqueueFileFragmentDownloadRequest(a0, a1) } },
            ))
        }
    }
}

private fun abiIDWriteFontFaceReference1_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDWriteFontFaceReference1_18(self: COpaquePointer?): UInt = method(self, 18).toCPointer<CFunction<(Long) -> Int>>()!!(address(self)).toUInt()

private fun abiIDWriteFontFaceReference1_19(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 19).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

open class IDWriteFontFaceReference1(ptr: COpaquePointer) : IDWriteFontFaceReference(ptr) {
    fun CreateFontFace_17(fontFace: CPointer<*>?): Int = checkHresult(abiIDWriteFontFaceReference1_17(ptr, fontFace))
    fun CreateFontFace_17(fontFace: CValuesRef<*>?): Int = memScoped { CreateFontFace_17(fontFace?.getPointer(this)) }
    fun GetFontAxisValueCount(): UInt = abiIDWriteFontFaceReference1_18(ptr)
    fun GetFontAxisValues(fontAxisValues: CPointer<*>?, fontAxisValueCount: UInt): Int = checkHresult(abiIDWriteFontFaceReference1_19(ptr, fontAxisValues, fontAxisValueCount))
    fun GetFontAxisValues(fontAxisValues: CValuesRef<*>?, fontAxisValueCount: UInt): Int = memScoped { GetFontAxisValues(fontAxisValues?.getPointer(this), fontAxisValueCount) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc081fe77u, 0x2fd1u, 0x41acu, 0xa5a334983c4ba61auL)
    }
}

interface IDWriteFontFaceReference1Impl : IDWriteFontFaceReferenceImpl {
    fun CreateFontFace_17(fontFace: COpaquePointer?): Int
    fun GetFontAxisValues(fontAxisValues: COpaquePointer?, fontAxisValueCount: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc081fe77u, 0x2fd1u, 0x41acu, 0xa5a334983c4ba61auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc081fe77u, 0x2fd1u, 0x41acu, 0xa5a334983c4ba61auL), guidOf(0x5e7fa7cau, 0xdde3u, 0x424cu, 0x89f09fcd6fed58cduL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFontFaceReference1Impl).CreateFontFace(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IDWriteFontFaceReference1Impl).CreateFontFaceWithSimulations(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFontFaceReference1Impl).Equals(a0) } },
                null,
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteFontFaceReference1Impl).GetSimulations() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFontFaceReference1Impl).GetFontFile(a0) } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFontFaceReference1Impl).GetFileTime(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteFontFaceReference1Impl).GetLocality() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteFontFaceReference1Impl).EnqueueFontDownloadRequest() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IDWriteFontFaceReference1Impl).EnqueueCharacterDownloadRequest(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IDWriteFontFaceReference1Impl).EnqueueGlyphDownloadRequest(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong -> implemented(self) { (it as IDWriteFontFaceReference1Impl).EnqueueFileFragmentDownloadRequest(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFontFaceReference1Impl).CreateFontFace_17(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IDWriteFontFaceReference1Impl).GetFontAxisValues(a0, a1) } },
            ))
        }
    }
}

private fun abiIDWriteFontFallback_3(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt, a3: CPointer<*>?, a4: CPointer<*>?, a5: Int, a6: Int, a7: Int, a8: CPointer<*>?, a9: CPointer<*>?, a10: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int, Int, Long, Long, Int, Int, Int, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt(), address(a3), address(a4), a5, a6, a7, address(a8), address(a9), address(a10))

open class IDWriteFontFallback(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun MapCharacters(analysisSource: CPointer<*>?, textPosition: UInt, textLength: UInt, baseFontCollection: CPointer<*>?, baseFamilyName: CPointer<*>?, baseWeight: Int, baseStyle: Int, baseStretch: Int, mappedLength: CPointer<*>?, mappedFont: CPointer<*>?, scale: CPointer<*>?): Int = checkHresult(abiIDWriteFontFallback_3(ptr, analysisSource, textPosition, textLength, baseFontCollection, baseFamilyName, baseWeight, baseStyle, baseStretch, mappedLength, mappedFont, scale))
    fun MapCharacters(analysisSource: CValuesRef<*>?, textPosition: UInt, textLength: UInt, baseFontCollection: CValuesRef<*>?, baseFamilyName: CValuesRef<*>?, baseWeight: Int, baseStyle: Int, baseStretch: Int, mappedLength: CValuesRef<*>?, mappedFont: CValuesRef<*>?, scale: CValuesRef<*>?): Int = memScoped { MapCharacters(analysisSource?.getPointer(this), textPosition, textLength, baseFontCollection?.getPointer(this), baseFamilyName?.getPointer(this), baseWeight, baseStyle, baseStretch, mappedLength?.getPointer(this), mappedFont?.getPointer(this), scale?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xefa008f9u, 0xf7a1u, 0x48bfu, 0xb05cf224713cc0ffuL)
    }
}

interface IDWriteFontFallbackImpl {
    fun MapCharacters(analysisSource: COpaquePointer?, textPosition: UInt, textLength: UInt, baseFontCollection: COpaquePointer?, baseFamilyName: COpaquePointer?, baseWeight: Int, baseStyle: Int, baseStretch: Int, mappedLength: COpaquePointer?, mappedFont: COpaquePointer?, scale: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xefa008f9u, 0xf7a1u, 0x48bfu, 0xb05cf224713cc0ffuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xefa008f9u, 0xf7a1u, 0x48bfu, 0xb05cf224713cc0ffuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer?, a5: Int, a6: Int, a7: Int, a8: COpaquePointer?, a9: COpaquePointer?, a10: COpaquePointer? -> implemented(self) { (it as IDWriteFontFallbackImpl).MapCharacters(a0, a1, a2, a3, a4, a5, a6, a7, a8, a9, a10) } },
            ))
        }
    }
}

private fun abiIDWriteFontFallback1_4(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?, a6: UInt, a7: CPointer<*>?, a8: CPointer<*>?, a9: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int, Int, Long, Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt(), address(a3), address(a4), address(a5), a6.toInt(), address(a7), address(a8), address(a9))

open class IDWriteFontFallback1(ptr: COpaquePointer) : IDWriteFontFallback(ptr) {
    fun MapCharacters_4(analysisSource: CPointer<*>?, textPosition: UInt, textLength: UInt, baseFontCollection: CPointer<*>?, baseFamilyName: CPointer<*>?, fontAxisValues: CPointer<*>?, fontAxisValueCount: UInt, mappedLength: CPointer<*>?, scale: CPointer<*>?, mappedFontFace: CPointer<*>?): Int = checkHresult(abiIDWriteFontFallback1_4(ptr, analysisSource, textPosition, textLength, baseFontCollection, baseFamilyName, fontAxisValues, fontAxisValueCount, mappedLength, scale, mappedFontFace))
    fun MapCharacters_4(analysisSource: CValuesRef<*>?, textPosition: UInt, textLength: UInt, baseFontCollection: CValuesRef<*>?, baseFamilyName: CValuesRef<*>?, fontAxisValues: CValuesRef<*>?, fontAxisValueCount: UInt, mappedLength: CValuesRef<*>?, scale: CValuesRef<*>?, mappedFontFace: CValuesRef<*>?): Int = memScoped { MapCharacters_4(analysisSource?.getPointer(this), textPosition, textLength, baseFontCollection?.getPointer(this), baseFamilyName?.getPointer(this), fontAxisValues?.getPointer(this), fontAxisValueCount, mappedLength?.getPointer(this), scale?.getPointer(this), mappedFontFace?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2397599du, 0xdd0du, 0x4681u, 0xbd6af4f31eaade77uL)
    }
}

interface IDWriteFontFallback1Impl : IDWriteFontFallbackImpl {
    fun MapCharacters_4(analysisSource: COpaquePointer?, textPosition: UInt, textLength: UInt, baseFontCollection: COpaquePointer?, baseFamilyName: COpaquePointer?, fontAxisValues: COpaquePointer?, fontAxisValueCount: UInt, mappedLength: COpaquePointer?, scale: COpaquePointer?, mappedFontFace: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2397599du, 0xdd0du, 0x4681u, 0xbd6af4f31eaade77uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2397599du, 0xdd0du, 0x4681u, 0xbd6af4f31eaade77uL), guidOf(0xefa008f9u, 0xf7a1u, 0x48bfu, 0xb05cf224713cc0ffuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer?, a5: Int, a6: Int, a7: Int, a8: COpaquePointer?, a9: COpaquePointer?, a10: COpaquePointer? -> implemented(self) { (it as IDWriteFontFallback1Impl).MapCharacters(a0, a1, a2, a3, a4, a5, a6, a7, a8, a9, a10) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer?, a6: UInt, a7: COpaquePointer?, a8: COpaquePointer?, a9: COpaquePointer? -> implemented(self) { (it as IDWriteFontFallback1Impl).MapCharacters_4(a0, a1, a2, a3, a4, a5, a6, a7, a8, a9) } },
            ))
        }
    }
}

private fun abiIDWriteFontFallbackBuilder_3(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: UInt, a4: CPointer<*>?, a5: CPointer<*>?, a6: CPointer<*>?, a7: Float): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int, Long, Int, Long, Long, Long, Float) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), a3.toInt(), address(a4), address(a5), address(a6), a7)

private fun abiIDWriteFontFallbackBuilder_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDWriteFontFallbackBuilder_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IDWriteFontFallbackBuilder(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun AddMapping(ranges: CPointer<*>?, rangesCount: UInt, targetFamilyNames: CPointer<*>?, targetFamilyNamesCount: UInt, fontCollection: CPointer<*>?, localeName: CPointer<*>?, baseFamilyName: CPointer<*>?, scale: Float): Int = checkHresult(abiIDWriteFontFallbackBuilder_3(ptr, ranges, rangesCount, targetFamilyNames, targetFamilyNamesCount, fontCollection, localeName, baseFamilyName, scale))
    fun AddMapping(ranges: CValuesRef<*>?, rangesCount: UInt, targetFamilyNames: CValuesRef<*>?, targetFamilyNamesCount: UInt, fontCollection: CValuesRef<*>?, localeName: CValuesRef<*>?, baseFamilyName: CValuesRef<*>?, scale: Float): Int = memScoped { AddMapping(ranges?.getPointer(this), rangesCount, targetFamilyNames?.getPointer(this), targetFamilyNamesCount, fontCollection?.getPointer(this), localeName?.getPointer(this), baseFamilyName?.getPointer(this), scale) }
    fun AddMappings(fontFallback: CPointer<*>?): Int = checkHresult(abiIDWriteFontFallbackBuilder_4(ptr, fontFallback))
    fun AddMappings(fontFallback: CValuesRef<*>?): Int = memScoped { AddMappings(fontFallback?.getPointer(this)) }
    fun CreateFontFallback(fontFallback: CPointer<*>?): Int = checkHresult(abiIDWriteFontFallbackBuilder_5(ptr, fontFallback))
    fun CreateFontFallback(fontFallback: CValuesRef<*>?): Int = memScoped { CreateFontFallback(fontFallback?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfd882d06u, 0x8abau, 0x4fb8u, 0xb8498be8b73e14deuL)
    }
}

interface IDWriteFontFallbackBuilderImpl {
    fun AddMapping(ranges: COpaquePointer?, rangesCount: UInt, targetFamilyNames: COpaquePointer?, targetFamilyNamesCount: UInt, fontCollection: COpaquePointer?, localeName: COpaquePointer?, baseFamilyName: COpaquePointer?, scale: Float): Int
    fun AddMappings(fontFallback: COpaquePointer?): Int
    fun CreateFontFallback(fontFallback: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfd882d06u, 0x8abau, 0x4fb8u, 0xb8498be8b73e14deuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xfd882d06u, 0x8abau, 0x4fb8u, 0xb8498be8b73e14deuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: Float -> implemented(self) { (it as IDWriteFontFallbackBuilderImpl).AddMapping(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFontFallbackBuilderImpl).AddMappings(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFontFallbackBuilderImpl).CreateFontFallback(a0) } },
            ))
        }
    }
}

private fun abiIDWriteFontFamily_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDWriteFontFamily_7(self: COpaquePointer?, a0: Int, a1: Int, a2: Int, a3: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, a2, address(a3))

private fun abiIDWriteFontFamily_8(self: COpaquePointer?, a0: Int, a1: Int, a2: Int, a3: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, a2, address(a3))

open class IDWriteFontFamily(ptr: COpaquePointer) : IDWriteFontList(ptr) {
    fun GetFamilyNames(names: CPointer<*>?): Int = checkHresult(abiIDWriteFontFamily_6(ptr, names))
    fun GetFamilyNames(names: CValuesRef<*>?): Int = memScoped { GetFamilyNames(names?.getPointer(this)) }
    fun GetFirstMatchingFont(weight: Int, stretch: Int, style: Int, matchingFont: CPointer<*>?): Int = checkHresult(abiIDWriteFontFamily_7(ptr, weight, stretch, style, matchingFont))
    fun GetFirstMatchingFont(weight: Int, stretch: Int, style: Int, matchingFont: CValuesRef<*>?): Int = memScoped { GetFirstMatchingFont(weight, stretch, style, matchingFont?.getPointer(this)) }
    fun GetMatchingFonts(weight: Int, stretch: Int, style: Int, matchingFonts: CPointer<*>?): Int = checkHresult(abiIDWriteFontFamily_8(ptr, weight, stretch, style, matchingFonts))
    fun GetMatchingFonts(weight: Int, stretch: Int, style: Int, matchingFonts: CValuesRef<*>?): Int = memScoped { GetMatchingFonts(weight, stretch, style, matchingFonts?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xda20d8efu, 0x812au, 0x4c43u, 0x980262ec4abd7adduL)
    }
}

interface IDWriteFontFamilyImpl : IDWriteFontListImpl {
    fun GetFamilyNames(names: COpaquePointer?): Int
    fun GetFirstMatchingFont(weight: Int, stretch: Int, style: Int, matchingFont: COpaquePointer?): Int
    fun GetMatchingFonts(weight: Int, stretch: Int, style: Int, matchingFonts: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xda20d8efu, 0x812au, 0x4c43u, 0x980262ec4abd7adduL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xda20d8efu, 0x812au, 0x4c43u, 0x980262ec4abd7adduL), guidOf(0x1a0d8438u, 0x1d97u, 0x4ec1u, 0xaef9a2fb86ed6acbuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFontFamilyImpl).GetFontCollection(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IDWriteFontFamilyImpl).GetFont(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFontFamilyImpl).GetFamilyNames(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as IDWriteFontFamilyImpl).GetFirstMatchingFont(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as IDWriteFontFamilyImpl).GetMatchingFonts(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIDWriteFontFamily1_9(self: COpaquePointer?, a0: UInt): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIDWriteFontFamily1_10(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIDWriteFontFamily1_11(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

open class IDWriteFontFamily1(ptr: COpaquePointer) : IDWriteFontFamily(ptr) {
    fun GetFontLocality(listIndex: UInt): Int = abiIDWriteFontFamily1_9(ptr, listIndex)
    fun GetFont_10(listIndex: UInt, font: CPointer<*>?): Int = checkHresult(abiIDWriteFontFamily1_10(ptr, listIndex, font))
    fun GetFont_10(listIndex: UInt, font: CValuesRef<*>?): Int = memScoped { GetFont_10(listIndex, font?.getPointer(this)) }
    fun GetFontFaceReference(listIndex: UInt, fontFaceReference: CPointer<*>?): Int = checkHresult(abiIDWriteFontFamily1_11(ptr, listIndex, fontFaceReference))
    fun GetFontFaceReference(listIndex: UInt, fontFaceReference: CValuesRef<*>?): Int = memScoped { GetFontFaceReference(listIndex, fontFaceReference?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xda20d8efu, 0x812au, 0x4c43u, 0x980262ec4abd7adfuL)
    }
}

interface IDWriteFontFamily1Impl : IDWriteFontFamilyImpl {
    fun GetFontLocality(listIndex: UInt): Int
    fun GetFont_10(listIndex: UInt, font: COpaquePointer?): Int
    fun GetFontFaceReference(listIndex: UInt, fontFaceReference: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xda20d8efu, 0x812au, 0x4c43u, 0x980262ec4abd7adfuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xda20d8efu, 0x812au, 0x4c43u, 0x980262ec4abd7adfuL), guidOf(0xda20d8efu, 0x812au, 0x4c43u, 0x980262ec4abd7adduL), guidOf(0x1a0d8438u, 0x1d97u, 0x4ec1u, 0xaef9a2fb86ed6acbuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFontFamily1Impl).GetFontCollection(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IDWriteFontFamily1Impl).GetFont(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFontFamily1Impl).GetFamilyNames(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as IDWriteFontFamily1Impl).GetFirstMatchingFont(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as IDWriteFontFamily1Impl).GetMatchingFonts(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IDWriteFontFamily1Impl).GetFontLocality(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IDWriteFontFamily1Impl).GetFont_10(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IDWriteFontFamily1Impl).GetFontFaceReference(a0, a1) } },
            ))
        }
    }
}

private fun abiIDWriteFontFamily2_12(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiIDWriteFontFamily2_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IDWriteFontFamily2(ptr: COpaquePointer) : IDWriteFontFamily1(ptr) {
    fun GetMatchingFonts_12(fontAxisValues: CPointer<*>?, fontAxisValueCount: UInt, matchingFonts: CPointer<*>?): Int = checkHresult(abiIDWriteFontFamily2_12(ptr, fontAxisValues, fontAxisValueCount, matchingFonts))
    fun GetMatchingFonts_12(fontAxisValues: CValuesRef<*>?, fontAxisValueCount: UInt, matchingFonts: CValuesRef<*>?): Int = memScoped { GetMatchingFonts_12(fontAxisValues?.getPointer(this), fontAxisValueCount, matchingFonts?.getPointer(this)) }
    fun GetFontSet(fontSet: CPointer<*>?): Int = checkHresult(abiIDWriteFontFamily2_13(ptr, fontSet))
    fun GetFontSet(fontSet: CValuesRef<*>?): Int = memScoped { GetFontSet(fontSet?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3ed49e77u, 0xa398u, 0x4261u, 0xb9cfc126c2131ef3uL)
    }
}

interface IDWriteFontFamily2Impl : IDWriteFontFamily1Impl {
    fun GetMatchingFonts_12(fontAxisValues: COpaquePointer?, fontAxisValueCount: UInt, matchingFonts: COpaquePointer?): Int
    fun GetFontSet(fontSet: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3ed49e77u, 0xa398u, 0x4261u, 0xb9cfc126c2131ef3uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3ed49e77u, 0xa398u, 0x4261u, 0xb9cfc126c2131ef3uL), guidOf(0xda20d8efu, 0x812au, 0x4c43u, 0x980262ec4abd7adfuL), guidOf(0xda20d8efu, 0x812au, 0x4c43u, 0x980262ec4abd7adduL), guidOf(0x1a0d8438u, 0x1d97u, 0x4ec1u, 0xaef9a2fb86ed6acbuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFontFamily2Impl).GetFontCollection(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IDWriteFontFamily2Impl).GetFont(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFontFamily2Impl).GetFamilyNames(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as IDWriteFontFamily2Impl).GetFirstMatchingFont(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as IDWriteFontFamily2Impl).GetMatchingFonts(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IDWriteFontFamily2Impl).GetFontLocality(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IDWriteFontFamily2Impl).GetFont_10(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IDWriteFontFamily2Impl).GetFontFaceReference(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDWriteFontFamily2Impl).GetMatchingFonts_12(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFontFamily2Impl).GetFontSet(a0) } },
            ))
        }
    }
}

private fun abiIDWriteFontFile_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIDWriteFontFile_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDWriteFontFile_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

open class IDWriteFontFile(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetReferenceKey(fontFileReferenceKey: CPointer<*>?, fontFileReferenceKeySize: CPointer<*>?): Int = checkHresult(abiIDWriteFontFile_3(ptr, fontFileReferenceKey, fontFileReferenceKeySize))
    fun GetReferenceKey(fontFileReferenceKey: CValuesRef<*>?, fontFileReferenceKeySize: CValuesRef<*>?): Int = memScoped { GetReferenceKey(fontFileReferenceKey?.getPointer(this), fontFileReferenceKeySize?.getPointer(this)) }
    fun GetLoader(fontFileLoader: CPointer<*>?): Int = checkHresult(abiIDWriteFontFile_4(ptr, fontFileLoader))
    fun GetLoader(fontFileLoader: CValuesRef<*>?): Int = memScoped { GetLoader(fontFileLoader?.getPointer(this)) }
    fun Analyze(isSupportedFontType: CPointer<*>?, fontFileType: CPointer<*>?, fontFaceType: CPointer<*>?, numberOfFaces: CPointer<*>?): Int = checkHresult(abiIDWriteFontFile_5(ptr, isSupportedFontType, fontFileType, fontFaceType, numberOfFaces))
    fun Analyze(isSupportedFontType: CValuesRef<*>?, fontFileType: CValuesRef<*>?, fontFaceType: CValuesRef<*>?, numberOfFaces: CValuesRef<*>?): Int = memScoped { Analyze(isSupportedFontType?.getPointer(this), fontFileType?.getPointer(this), fontFaceType?.getPointer(this), numberOfFaces?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x739d886au, 0xcef5u, 0x47dcu, 0x87691a8b41bebbb0uL)
    }
}

interface IDWriteFontFileImpl {
    fun GetReferenceKey(fontFileReferenceKey: COpaquePointer?, fontFileReferenceKeySize: COpaquePointer?): Int
    fun GetLoader(fontFileLoader: COpaquePointer?): Int
    fun Analyze(isSupportedFontType: COpaquePointer?, fontFileType: COpaquePointer?, fontFaceType: COpaquePointer?, numberOfFaces: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x739d886au, 0xcef5u, 0x47dcu, 0x87691a8b41bebbb0uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x739d886au, 0xcef5u, 0x47dcu, 0x87691a8b41bebbb0uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDWriteFontFileImpl).GetReferenceKey(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFontFileImpl).GetLoader(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IDWriteFontFileImpl).Analyze(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIDWriteFontFileEnumerator_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDWriteFontFileEnumerator_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IDWriteFontFileEnumerator(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun MoveNext(hasCurrentFile: CPointer<*>?): Int = checkHresult(abiIDWriteFontFileEnumerator_3(ptr, hasCurrentFile))
    fun MoveNext(hasCurrentFile: CValuesRef<*>?): Int = memScoped { MoveNext(hasCurrentFile?.getPointer(this)) }
    fun GetCurrentFontFile(fontFile: CPointer<*>?): Int = checkHresult(abiIDWriteFontFileEnumerator_4(ptr, fontFile))
    fun GetCurrentFontFile(fontFile: CValuesRef<*>?): Int = memScoped { GetCurrentFontFile(fontFile?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x72755049u, 0x5ff7u, 0x435du, 0x83484be97cfa6c7cuL)
    }
}

interface IDWriteFontFileEnumeratorImpl {
    fun MoveNext(hasCurrentFile: COpaquePointer?): Int
    fun GetCurrentFontFile(fontFile: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x72755049u, 0x5ff7u, 0x435du, 0x83484be97cfa6c7cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x72755049u, 0x5ff7u, 0x435du, 0x83484be97cfa6c7cuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFontFileEnumeratorImpl).MoveNext(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFontFileEnumeratorImpl).GetCurrentFontFile(a0) } },
            ))
        }
    }
}

private fun abiIDWriteFontFileLoader_3(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

open class IDWriteFontFileLoader(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun CreateStreamFromKey(fontFileReferenceKey: CPointer<*>?, fontFileReferenceKeySize: UInt, fontFileStream: CPointer<*>?): Int = checkHresult(abiIDWriteFontFileLoader_3(ptr, fontFileReferenceKey, fontFileReferenceKeySize, fontFileStream))
    fun CreateStreamFromKey(fontFileReferenceKey: CValuesRef<*>?, fontFileReferenceKeySize: UInt, fontFileStream: CValuesRef<*>?): Int = memScoped { CreateStreamFromKey(fontFileReferenceKey?.getPointer(this), fontFileReferenceKeySize, fontFileStream?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x727cad4eu, 0xd6afu, 0x4c9eu, 0x8a08d695b11caa49uL)
    }
}

interface IDWriteFontFileLoaderImpl {
    fun CreateStreamFromKey(fontFileReferenceKey: COpaquePointer?, fontFileReferenceKeySize: UInt, fontFileStream: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x727cad4eu, 0xd6afu, 0x4c9eu, 0x8a08d695b11caa49uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x727cad4eu, 0xd6afu, 0x4c9eu, 0x8a08d695b11caa49uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDWriteFontFileLoaderImpl).CreateStreamFromKey(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIDWriteFontFileStream_3(self: COpaquePointer?, a0: CPointer<*>?, a1: ULong, a2: ULong, a3: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toLong(), a2.toLong(), address(a3))

private fun abiIDWriteFontFileStream_4(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 4).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

private fun abiIDWriteFontFileStream_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDWriteFontFileStream_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IDWriteFontFileStream(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun ReadFileFragment(fragmentStart: CPointer<*>?, fileOffset: ULong, fragmentSize: ULong, fragmentContext: CPointer<*>?): Int = checkHresult(abiIDWriteFontFileStream_3(ptr, fragmentStart, fileOffset, fragmentSize, fragmentContext))
    fun ReadFileFragment(fragmentStart: CValuesRef<*>?, fileOffset: ULong, fragmentSize: ULong, fragmentContext: CValuesRef<*>?): Int = memScoped { ReadFileFragment(fragmentStart?.getPointer(this), fileOffset, fragmentSize, fragmentContext?.getPointer(this)) }
    fun ReleaseFileFragment(fragmentContext: CPointer<*>?): Unit = abiIDWriteFontFileStream_4(ptr, fragmentContext)
    fun ReleaseFileFragment(fragmentContext: CValuesRef<*>?): Unit = memScoped { ReleaseFileFragment(fragmentContext?.getPointer(this)) }
    fun GetFileSize(fileSize: CPointer<*>?): Int = checkHresult(abiIDWriteFontFileStream_5(ptr, fileSize))
    fun GetFileSize(fileSize: CValuesRef<*>?): Int = memScoped { GetFileSize(fileSize?.getPointer(this)) }
    fun GetLastWriteTime(lastWriteTime: CPointer<*>?): Int = checkHresult(abiIDWriteFontFileStream_6(ptr, lastWriteTime))
    fun GetLastWriteTime(lastWriteTime: CValuesRef<*>?): Int = memScoped { GetLastWriteTime(lastWriteTime?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6d4865feu, 0xab8u, 0x4d91u, 0x8f625dd6be34a3e0uL)
    }
}

interface IDWriteFontFileStreamImpl {
    fun ReadFileFragment(fragmentStart: COpaquePointer?, fileOffset: ULong, fragmentSize: ULong, fragmentContext: COpaquePointer?): Int
    fun GetFileSize(fileSize: COpaquePointer?): Int
    fun GetLastWriteTime(lastWriteTime: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6d4865feu, 0xab8u, 0x4d91u, 0x8f625dd6be34a3e0uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x6d4865feu, 0xab8u, 0x4d91u, 0x8f625dd6be34a3e0uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: ULong, a2: ULong, a3: COpaquePointer? -> implemented(self) { (it as IDWriteFontFileStreamImpl).ReadFileFragment(a0, a1, a2, a3) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFontFileStreamImpl).GetFileSize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFontFileStreamImpl).GetLastWriteTime(a0) } },
            ))
        }
    }
}

private fun abiIDWriteFontList_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDWriteFontList_4(self: COpaquePointer?): UInt = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self)).toUInt()

private fun abiIDWriteFontList_5(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

open class IDWriteFontList(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetFontCollection(fontCollection: CPointer<*>?): Int = checkHresult(abiIDWriteFontList_3(ptr, fontCollection))
    fun GetFontCollection(fontCollection: CValuesRef<*>?): Int = memScoped { GetFontCollection(fontCollection?.getPointer(this)) }
    fun GetFontCount(): UInt = abiIDWriteFontList_4(ptr)
    fun GetFont(index: UInt, font: CPointer<*>?): Int = checkHresult(abiIDWriteFontList_5(ptr, index, font))
    fun GetFont(index: UInt, font: CValuesRef<*>?): Int = memScoped { GetFont(index, font?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1a0d8438u, 0x1d97u, 0x4ec1u, 0xaef9a2fb86ed6acbuL)
    }
}

interface IDWriteFontListImpl {
    fun GetFontCollection(fontCollection: COpaquePointer?): Int
    fun GetFont(index: UInt, font: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1a0d8438u, 0x1d97u, 0x4ec1u, 0xaef9a2fb86ed6acbuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x1a0d8438u, 0x1d97u, 0x4ec1u, 0xaef9a2fb86ed6acbuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFontListImpl).GetFontCollection(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IDWriteFontListImpl).GetFont(a0, a1) } },
            ))
        }
    }
}

private fun abiIDWriteFontList1_6(self: COpaquePointer?, a0: UInt): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIDWriteFontList1_7(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIDWriteFontList1_8(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

open class IDWriteFontList1(ptr: COpaquePointer) : IDWriteFontList(ptr) {
    fun GetFontLocality(listIndex: UInt): Int = abiIDWriteFontList1_6(ptr, listIndex)
    fun GetFont_7(listIndex: UInt, font: CPointer<*>?): Int = checkHresult(abiIDWriteFontList1_7(ptr, listIndex, font))
    fun GetFont_7(listIndex: UInt, font: CValuesRef<*>?): Int = memScoped { GetFont_7(listIndex, font?.getPointer(this)) }
    fun GetFontFaceReference(listIndex: UInt, fontFaceReference: CPointer<*>?): Int = checkHresult(abiIDWriteFontList1_8(ptr, listIndex, fontFaceReference))
    fun GetFontFaceReference(listIndex: UInt, fontFaceReference: CValuesRef<*>?): Int = memScoped { GetFontFaceReference(listIndex, fontFaceReference?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xda20d8efu, 0x812au, 0x4c43u, 0x980262ec4abd7adeuL)
    }
}

interface IDWriteFontList1Impl : IDWriteFontListImpl {
    fun GetFontLocality(listIndex: UInt): Int
    fun GetFont_7(listIndex: UInt, font: COpaquePointer?): Int
    fun GetFontFaceReference(listIndex: UInt, fontFaceReference: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xda20d8efu, 0x812au, 0x4c43u, 0x980262ec4abd7adeuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xda20d8efu, 0x812au, 0x4c43u, 0x980262ec4abd7adeuL), guidOf(0x1a0d8438u, 0x1d97u, 0x4ec1u, 0xaef9a2fb86ed6acbuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFontList1Impl).GetFontCollection(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IDWriteFontList1Impl).GetFont(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IDWriteFontList1Impl).GetFontLocality(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IDWriteFontList1Impl).GetFont_7(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IDWriteFontList1Impl).GetFontFaceReference(a0, a1) } },
            ))
        }
    }
}

private fun abiIDWriteFontList2_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IDWriteFontList2(ptr: COpaquePointer) : IDWriteFontList1(ptr) {
    fun GetFontSet(fontSet: CPointer<*>?): Int = checkHresult(abiIDWriteFontList2_9(ptr, fontSet))
    fun GetFontSet(fontSet: CValuesRef<*>?): Int = memScoped { GetFontSet(fontSet?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc0763a34u, 0x77afu, 0x445au, 0xb73508c37b0a5bf5uL)
    }
}

interface IDWriteFontList2Impl : IDWriteFontList1Impl {
    fun GetFontSet(fontSet: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc0763a34u, 0x77afu, 0x445au, 0xb73508c37b0a5bf5uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc0763a34u, 0x77afu, 0x445au, 0xb73508c37b0a5bf5uL), guidOf(0xda20d8efu, 0x812au, 0x4c43u, 0x980262ec4abd7adeuL), guidOf(0x1a0d8438u, 0x1d97u, 0x4ec1u, 0xaef9a2fb86ed6acbuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFontList2Impl).GetFontCollection(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IDWriteFontList2Impl).GetFont(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IDWriteFontList2Impl).GetFontLocality(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IDWriteFontList2Impl).GetFont_7(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IDWriteFontList2Impl).GetFontFaceReference(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFontList2Impl).GetFontSet(a0) } },
            ))
        }
    }
}

private fun abiIDWriteFontResource_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDWriteFontResource_4(self: COpaquePointer?): UInt = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self)).toUInt()

private fun abiIDWriteFontResource_5(self: COpaquePointer?): UInt = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self)).toUInt()

private fun abiIDWriteFontResource_6(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIDWriteFontResource_7(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIDWriteFontResource_8(self: COpaquePointer?, a0: UInt): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIDWriteFontResource_9(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIDWriteFontResource_10(self: COpaquePointer?, a0: UInt): UInt = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt()).toUInt()

private fun abiIDWriteFontResource_11(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2), address(a3))

private fun abiIDWriteFontResource_12(self: COpaquePointer?): Int = method(self, 12).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDWriteFontResource_13(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1), a2.toInt(), address(a3))

private fun abiIDWriteFontResource_14(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1), a2.toInt(), address(a3))

open class IDWriteFontResource(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetFontFile(fontFile: CPointer<*>?): Int = checkHresult(abiIDWriteFontResource_3(ptr, fontFile))
    fun GetFontFile(fontFile: CValuesRef<*>?): Int = memScoped { GetFontFile(fontFile?.getPointer(this)) }
    fun GetFontFaceIndex(): UInt = abiIDWriteFontResource_4(ptr)
    fun GetFontAxisCount(): UInt = abiIDWriteFontResource_5(ptr)
    fun GetDefaultFontAxisValues(fontAxisValues: CPointer<*>?, fontAxisValueCount: UInt): Int = checkHresult(abiIDWriteFontResource_6(ptr, fontAxisValues, fontAxisValueCount))
    fun GetDefaultFontAxisValues(fontAxisValues: CValuesRef<*>?, fontAxisValueCount: UInt): Int = memScoped { GetDefaultFontAxisValues(fontAxisValues?.getPointer(this), fontAxisValueCount) }
    fun GetFontAxisRanges(fontAxisRanges: CPointer<*>?, fontAxisRangeCount: UInt): Int = checkHresult(abiIDWriteFontResource_7(ptr, fontAxisRanges, fontAxisRangeCount))
    fun GetFontAxisRanges(fontAxisRanges: CValuesRef<*>?, fontAxisRangeCount: UInt): Int = memScoped { GetFontAxisRanges(fontAxisRanges?.getPointer(this), fontAxisRangeCount) }
    fun GetFontAxisAttributes(axisIndex: UInt): Int = abiIDWriteFontResource_8(ptr, axisIndex)
    fun GetAxisNames(axisIndex: UInt, names: CPointer<*>?): Int = checkHresult(abiIDWriteFontResource_9(ptr, axisIndex, names))
    fun GetAxisNames(axisIndex: UInt, names: CValuesRef<*>?): Int = memScoped { GetAxisNames(axisIndex, names?.getPointer(this)) }
    fun GetAxisValueNameCount(axisIndex: UInt): UInt = abiIDWriteFontResource_10(ptr, axisIndex)
    fun GetAxisValueNames(axisIndex: UInt, axisValueIndex: UInt, fontAxisRange: CPointer<*>?, names: CPointer<*>?): Int = checkHresult(abiIDWriteFontResource_11(ptr, axisIndex, axisValueIndex, fontAxisRange, names))
    fun GetAxisValueNames(axisIndex: UInt, axisValueIndex: UInt, fontAxisRange: CValuesRef<*>?, names: CValuesRef<*>?): Int = memScoped { GetAxisValueNames(axisIndex, axisValueIndex, fontAxisRange?.getPointer(this), names?.getPointer(this)) }
    fun HasVariations(): Int = abiIDWriteFontResource_12(ptr)
    fun CreateFontFace(fontSimulations: Int, fontAxisValues: CPointer<*>?, fontAxisValueCount: UInt, fontFace: CPointer<*>?): Int = checkHresult(abiIDWriteFontResource_13(ptr, fontSimulations, fontAxisValues, fontAxisValueCount, fontFace))
    fun CreateFontFace(fontSimulations: Int, fontAxisValues: CValuesRef<*>?, fontAxisValueCount: UInt, fontFace: CValuesRef<*>?): Int = memScoped { CreateFontFace(fontSimulations, fontAxisValues?.getPointer(this), fontAxisValueCount, fontFace?.getPointer(this)) }
    fun CreateFontFaceReference(fontSimulations: Int, fontAxisValues: CPointer<*>?, fontAxisValueCount: UInt, fontFaceReference: CPointer<*>?): Int = checkHresult(abiIDWriteFontResource_14(ptr, fontSimulations, fontAxisValues, fontAxisValueCount, fontFaceReference))
    fun CreateFontFaceReference(fontSimulations: Int, fontAxisValues: CValuesRef<*>?, fontAxisValueCount: UInt, fontFaceReference: CValuesRef<*>?): Int = memScoped { CreateFontFaceReference(fontSimulations, fontAxisValues?.getPointer(this), fontAxisValueCount, fontFaceReference?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1f803a76u, 0x6871u, 0x48e8u, 0x987fb975551c50f2uL)
    }
}

interface IDWriteFontResourceImpl {
    fun GetFontFile(fontFile: COpaquePointer?): Int
    fun GetDefaultFontAxisValues(fontAxisValues: COpaquePointer?, fontAxisValueCount: UInt): Int
    fun GetFontAxisRanges(fontAxisRanges: COpaquePointer?, fontAxisRangeCount: UInt): Int
    fun GetFontAxisAttributes(axisIndex: UInt): Int
    fun GetAxisNames(axisIndex: UInt, names: COpaquePointer?): Int
    fun GetAxisValueNames(axisIndex: UInt, axisValueIndex: UInt, fontAxisRange: COpaquePointer?, names: COpaquePointer?): Int
    fun HasVariations(): Int
    fun CreateFontFace(fontSimulations: Int, fontAxisValues: COpaquePointer?, fontAxisValueCount: UInt, fontFace: COpaquePointer?): Int
    fun CreateFontFaceReference(fontSimulations: Int, fontAxisValues: COpaquePointer?, fontAxisValueCount: UInt, fontFaceReference: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1f803a76u, 0x6871u, 0x48e8u, 0x987fb975551c50f2uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x1f803a76u, 0x6871u, 0x48e8u, 0x987fb975551c50f2uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFontResourceImpl).GetFontFile(a0) } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IDWriteFontResourceImpl).GetDefaultFontAxisValues(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IDWriteFontResourceImpl).GetFontAxisRanges(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IDWriteFontResourceImpl).GetFontAxisAttributes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IDWriteFontResourceImpl).GetAxisNames(a0, a1) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IDWriteFontResourceImpl).GetAxisValueNames(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteFontResourceImpl).HasVariations() } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IDWriteFontResourceImpl).CreateFontFace(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IDWriteFontResourceImpl).CreateFontFaceReference(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIDWriteFontSet_3(self: COpaquePointer?): UInt = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self)).toUInt()

private fun abiIDWriteFontSet_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIDWriteFontSet_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIDWriteFontSet_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIDWriteFontSet_7(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIDWriteFontSet_8(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

private fun abiIDWriteFontSet_9(self: COpaquePointer?, a0: UInt, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), a1, address(a2), address(a3))

private fun abiIDWriteFontSet_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIDWriteFontSet_11(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: Int, a3: Int, a4: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Int, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1, a2, a3, address(a4))

private fun abiIDWriteFontSet_12(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

open class IDWriteFontSet(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetFontCount(): UInt = abiIDWriteFontSet_3(ptr)
    fun GetFontFaceReference(listIndex: UInt, fontFaceReference: CPointer<*>?): Int = checkHresult(abiIDWriteFontSet_4(ptr, listIndex, fontFaceReference))
    fun GetFontFaceReference(listIndex: UInt, fontFaceReference: CValuesRef<*>?): Int = memScoped { GetFontFaceReference(listIndex, fontFaceReference?.getPointer(this)) }
    fun FindFontFaceReference(fontFaceReference: CPointer<*>?, listIndex: CPointer<*>?, exists: CPointer<*>?): Int = checkHresult(abiIDWriteFontSet_5(ptr, fontFaceReference, listIndex, exists))
    fun FindFontFaceReference(fontFaceReference: CValuesRef<*>?, listIndex: CValuesRef<*>?, exists: CValuesRef<*>?): Int = memScoped { FindFontFaceReference(fontFaceReference?.getPointer(this), listIndex?.getPointer(this), exists?.getPointer(this)) }
    fun FindFontFace(fontFace: CPointer<*>?, listIndex: CPointer<*>?, exists: CPointer<*>?): Int = checkHresult(abiIDWriteFontSet_6(ptr, fontFace, listIndex, exists))
    fun FindFontFace(fontFace: CValuesRef<*>?, listIndex: CValuesRef<*>?, exists: CValuesRef<*>?): Int = memScoped { FindFontFace(fontFace?.getPointer(this), listIndex?.getPointer(this), exists?.getPointer(this)) }
    fun GetPropertyValues(propertyID: Int, values: CPointer<*>?): Int = checkHresult(abiIDWriteFontSet_7(ptr, propertyID, values))
    fun GetPropertyValues(propertyID: Int, values: CValuesRef<*>?): Int = memScoped { GetPropertyValues(propertyID, values?.getPointer(this)) }
    fun GetPropertyValues_8(propertyID: Int, preferredLocaleNames: CPointer<*>?, values: CPointer<*>?): Int = checkHresult(abiIDWriteFontSet_8(ptr, propertyID, preferredLocaleNames, values))
    fun GetPropertyValues_8(propertyID: Int, preferredLocaleNames: CValuesRef<*>?, values: CValuesRef<*>?): Int = memScoped { GetPropertyValues_8(propertyID, preferredLocaleNames?.getPointer(this), values?.getPointer(this)) }
    fun GetPropertyValues_9(listIndex: UInt, propertyId: Int, exists: CPointer<*>?, values: CPointer<*>?): Int = checkHresult(abiIDWriteFontSet_9(ptr, listIndex, propertyId, exists, values))
    fun GetPropertyValues_9(listIndex: UInt, propertyId: Int, exists: CValuesRef<*>?, values: CValuesRef<*>?): Int = memScoped { GetPropertyValues_9(listIndex, propertyId, exists?.getPointer(this), values?.getPointer(this)) }
    fun GetPropertyOccurrenceCount(property: CPointer<*>?, propertyOccurrenceCount: CPointer<*>?): Int = checkHresult(abiIDWriteFontSet_10(ptr, property, propertyOccurrenceCount))
    fun GetPropertyOccurrenceCount(property: CValuesRef<*>?, propertyOccurrenceCount: CValuesRef<*>?): Int = memScoped { GetPropertyOccurrenceCount(property?.getPointer(this), propertyOccurrenceCount?.getPointer(this)) }
    fun GetMatchingFonts(familyName: CPointer<*>?, fontWeight: Int, fontStretch: Int, fontStyle: Int, filteredSet: CPointer<*>?): Int = checkHresult(abiIDWriteFontSet_11(ptr, familyName, fontWeight, fontStretch, fontStyle, filteredSet))
    fun GetMatchingFonts(familyName: CValuesRef<*>?, fontWeight: Int, fontStretch: Int, fontStyle: Int, filteredSet: CValuesRef<*>?): Int = memScoped { GetMatchingFonts(familyName?.getPointer(this), fontWeight, fontStretch, fontStyle, filteredSet?.getPointer(this)) }
    fun GetMatchingFonts_12(properties: CPointer<*>?, propertyCount: UInt, filteredSet: CPointer<*>?): Int = checkHresult(abiIDWriteFontSet_12(ptr, properties, propertyCount, filteredSet))
    fun GetMatchingFonts_12(properties: CValuesRef<*>?, propertyCount: UInt, filteredSet: CValuesRef<*>?): Int = memScoped { GetMatchingFonts_12(properties?.getPointer(this), propertyCount, filteredSet?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x53585141u, 0xd9f8u, 0x4095u, 0x8321d73cf6bd116buL)
    }
}

interface IDWriteFontSetImpl {
    fun GetFontFaceReference(listIndex: UInt, fontFaceReference: COpaquePointer?): Int
    fun FindFontFaceReference(fontFaceReference: COpaquePointer?, listIndex: COpaquePointer?, exists: COpaquePointer?): Int
    fun FindFontFace(fontFace: COpaquePointer?, listIndex: COpaquePointer?, exists: COpaquePointer?): Int
    fun GetPropertyValues(propertyID: Int, values: COpaquePointer?): Int
    fun GetPropertyValues_8(propertyID: Int, preferredLocaleNames: COpaquePointer?, values: COpaquePointer?): Int
    fun GetPropertyValues_9(listIndex: UInt, propertyId: Int, exists: COpaquePointer?, values: COpaquePointer?): Int
    fun GetPropertyOccurrenceCount(property: COpaquePointer?, propertyOccurrenceCount: COpaquePointer?): Int
    fun GetMatchingFonts(familyName: COpaquePointer?, fontWeight: Int, fontStretch: Int, fontStyle: Int, filteredSet: COpaquePointer?): Int
    fun GetMatchingFonts_12(properties: COpaquePointer?, propertyCount: UInt, filteredSet: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x53585141u, 0xd9f8u, 0x4095u, 0x8321d73cf6bd116buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x53585141u, 0xd9f8u, 0x4095u, 0x8321d73cf6bd116buL)), listOf(
                null,
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IDWriteFontSetImpl).GetFontFaceReference(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDWriteFontSetImpl).FindFontFaceReference(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDWriteFontSetImpl).FindFontFace(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IDWriteFontSetImpl).GetPropertyValues(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDWriteFontSetImpl).GetPropertyValues_8(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: Int, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IDWriteFontSetImpl).GetPropertyValues_9(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDWriteFontSetImpl).GetPropertyOccurrenceCount(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: Int, a3: Int, a4: COpaquePointer? -> implemented(self) { (it as IDWriteFontSetImpl).GetMatchingFonts(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDWriteFontSetImpl).GetMatchingFonts_12(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIDWriteFontSet1_13(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3))

private fun abiIDWriteFontSet1_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDWriteFontSet1_15(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiIDWriteFontSet1_16(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: Int, a3: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2, address(a3))

private fun abiIDWriteFontSet1_17(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: Int, a3: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2, address(a3))

private fun abiIDWriteFontSet1_18(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: Int, a3: CPointer<*>?, a4: UInt, a5: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long, Int, Int, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2, address(a3), a4.toInt(), address(a5))

private fun abiIDWriteFontSet1_19(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: Int, a3: CPointer<*>?, a4: UInt, a5: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long, Int, Int, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2, address(a3), a4.toInt(), address(a5))

private fun abiIDWriteFontSet1_20(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2.toInt(), address(a3))

private fun abiIDWriteFontSet1_21(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiIDWriteFontSet1_22(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIDWriteFontSet1_23(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIDWriteFontSet1_24(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIDWriteFontSet1_25(self: COpaquePointer?, a0: UInt): Int = method(self, 25).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class IDWriteFontSet1(ptr: COpaquePointer) : IDWriteFontSet(ptr) {
    fun GetMatchingFonts_13(fontProperty: CPointer<*>?, fontAxisValues: CPointer<*>?, fontAxisValueCount: UInt, matchingFonts: CPointer<*>?): Int = checkHresult(abiIDWriteFontSet1_13(ptr, fontProperty, fontAxisValues, fontAxisValueCount, matchingFonts))
    fun GetMatchingFonts_13(fontProperty: CValuesRef<*>?, fontAxisValues: CValuesRef<*>?, fontAxisValueCount: UInt, matchingFonts: CValuesRef<*>?): Int = memScoped { GetMatchingFonts_13(fontProperty?.getPointer(this), fontAxisValues?.getPointer(this), fontAxisValueCount, matchingFonts?.getPointer(this)) }
    fun GetFirstFontResources(filteredFontSet: CPointer<*>?): Int = checkHresult(abiIDWriteFontSet1_14(ptr, filteredFontSet))
    fun GetFirstFontResources(filteredFontSet: CValuesRef<*>?): Int = memScoped { GetFirstFontResources(filteredFontSet?.getPointer(this)) }
    fun GetFilteredFonts(indices: CPointer<*>?, indexCount: UInt, filteredFontSet: CPointer<*>?): Int = checkHresult(abiIDWriteFontSet1_15(ptr, indices, indexCount, filteredFontSet))
    fun GetFilteredFonts(indices: CValuesRef<*>?, indexCount: UInt, filteredFontSet: CValuesRef<*>?): Int = memScoped { GetFilteredFonts(indices?.getPointer(this), indexCount, filteredFontSet?.getPointer(this)) }
    fun GetFilteredFonts_16(fontAxisRanges: CPointer<*>?, fontAxisRangeCount: UInt, selectAnyRange: Int, filteredFontSet: CPointer<*>?): Int = checkHresult(abiIDWriteFontSet1_16(ptr, fontAxisRanges, fontAxisRangeCount, selectAnyRange, filteredFontSet))
    fun GetFilteredFonts_16(fontAxisRanges: CValuesRef<*>?, fontAxisRangeCount: UInt, selectAnyRange: Int, filteredFontSet: CValuesRef<*>?): Int = memScoped { GetFilteredFonts_16(fontAxisRanges?.getPointer(this), fontAxisRangeCount, selectAnyRange, filteredFontSet?.getPointer(this)) }
    fun GetFilteredFonts_17(properties: CPointer<*>?, propertyCount: UInt, selectAnyProperty: Int, filteredFontSet: CPointer<*>?): Int = checkHresult(abiIDWriteFontSet1_17(ptr, properties, propertyCount, selectAnyProperty, filteredFontSet))
    fun GetFilteredFonts_17(properties: CValuesRef<*>?, propertyCount: UInt, selectAnyProperty: Int, filteredFontSet: CValuesRef<*>?): Int = memScoped { GetFilteredFonts_17(properties?.getPointer(this), propertyCount, selectAnyProperty, filteredFontSet?.getPointer(this)) }
    fun GetFilteredFontIndices(fontAxisRanges: CPointer<*>?, fontAxisRangeCount: UInt, selectAnyRange: Int, indices: CPointer<*>?, maxIndexCount: UInt, actualIndexCount: CPointer<*>?): Int = checkHresult(abiIDWriteFontSet1_18(ptr, fontAxisRanges, fontAxisRangeCount, selectAnyRange, indices, maxIndexCount, actualIndexCount))
    fun GetFilteredFontIndices(fontAxisRanges: CValuesRef<*>?, fontAxisRangeCount: UInt, selectAnyRange: Int, indices: CValuesRef<*>?, maxIndexCount: UInt, actualIndexCount: CValuesRef<*>?): Int = memScoped { GetFilteredFontIndices(fontAxisRanges?.getPointer(this), fontAxisRangeCount, selectAnyRange, indices?.getPointer(this), maxIndexCount, actualIndexCount?.getPointer(this)) }
    fun GetFilteredFontIndices_19(properties: CPointer<*>?, propertyCount: UInt, selectAnyProperty: Int, indices: CPointer<*>?, maxIndexCount: UInt, actualIndexCount: CPointer<*>?): Int = checkHresult(abiIDWriteFontSet1_19(ptr, properties, propertyCount, selectAnyProperty, indices, maxIndexCount, actualIndexCount))
    fun GetFilteredFontIndices_19(properties: CValuesRef<*>?, propertyCount: UInt, selectAnyProperty: Int, indices: CValuesRef<*>?, maxIndexCount: UInt, actualIndexCount: CValuesRef<*>?): Int = memScoped { GetFilteredFontIndices_19(properties?.getPointer(this), propertyCount, selectAnyProperty, indices?.getPointer(this), maxIndexCount, actualIndexCount?.getPointer(this)) }
    fun GetFontAxisRanges(listIndex: UInt, fontAxisRanges: CPointer<*>?, maxFontAxisRangeCount: UInt, actualFontAxisRangeCount: CPointer<*>?): Int = checkHresult(abiIDWriteFontSet1_20(ptr, listIndex, fontAxisRanges, maxFontAxisRangeCount, actualFontAxisRangeCount))
    fun GetFontAxisRanges(listIndex: UInt, fontAxisRanges: CValuesRef<*>?, maxFontAxisRangeCount: UInt, actualFontAxisRangeCount: CValuesRef<*>?): Int = memScoped { GetFontAxisRanges(listIndex, fontAxisRanges?.getPointer(this), maxFontAxisRangeCount, actualFontAxisRangeCount?.getPointer(this)) }
    fun GetFontAxisRanges_21(fontAxisRanges: CPointer<*>?, maxFontAxisRangeCount: UInt, actualFontAxisRangeCount: CPointer<*>?): Int = checkHresult(abiIDWriteFontSet1_21(ptr, fontAxisRanges, maxFontAxisRangeCount, actualFontAxisRangeCount))
    fun GetFontAxisRanges_21(fontAxisRanges: CValuesRef<*>?, maxFontAxisRangeCount: UInt, actualFontAxisRangeCount: CValuesRef<*>?): Int = memScoped { GetFontAxisRanges_21(fontAxisRanges?.getPointer(this), maxFontAxisRangeCount, actualFontAxisRangeCount?.getPointer(this)) }
    fun GetFontFaceReference_22(listIndex: UInt, fontFaceReference: CPointer<*>?): Int = checkHresult(abiIDWriteFontSet1_22(ptr, listIndex, fontFaceReference))
    fun GetFontFaceReference_22(listIndex: UInt, fontFaceReference: CValuesRef<*>?): Int = memScoped { GetFontFaceReference_22(listIndex, fontFaceReference?.getPointer(this)) }
    fun CreateFontResource(listIndex: UInt, fontResource: CPointer<*>?): Int = checkHresult(abiIDWriteFontSet1_23(ptr, listIndex, fontResource))
    fun CreateFontResource(listIndex: UInt, fontResource: CValuesRef<*>?): Int = memScoped { CreateFontResource(listIndex, fontResource?.getPointer(this)) }
    fun CreateFontFace(listIndex: UInt, fontFace: CPointer<*>?): Int = checkHresult(abiIDWriteFontSet1_24(ptr, listIndex, fontFace))
    fun CreateFontFace(listIndex: UInt, fontFace: CValuesRef<*>?): Int = memScoped { CreateFontFace(listIndex, fontFace?.getPointer(this)) }
    fun GetFontLocality(listIndex: UInt): Int = abiIDWriteFontSet1_25(ptr, listIndex)

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7e9fda85u, 0x6c92u, 0x4053u, 0xbc477ae3530db4d3uL)
    }
}

interface IDWriteFontSet1Impl : IDWriteFontSetImpl {
    fun GetMatchingFonts_13(fontProperty: COpaquePointer?, fontAxisValues: COpaquePointer?, fontAxisValueCount: UInt, matchingFonts: COpaquePointer?): Int
    fun GetFirstFontResources(filteredFontSet: COpaquePointer?): Int
    fun GetFilteredFonts(indices: COpaquePointer?, indexCount: UInt, filteredFontSet: COpaquePointer?): Int
    fun GetFilteredFonts_16(fontAxisRanges: COpaquePointer?, fontAxisRangeCount: UInt, selectAnyRange: Int, filteredFontSet: COpaquePointer?): Int
    fun GetFilteredFonts_17(properties: COpaquePointer?, propertyCount: UInt, selectAnyProperty: Int, filteredFontSet: COpaquePointer?): Int
    fun GetFilteredFontIndices(fontAxisRanges: COpaquePointer?, fontAxisRangeCount: UInt, selectAnyRange: Int, indices: COpaquePointer?, maxIndexCount: UInt, actualIndexCount: COpaquePointer?): Int
    fun GetFilteredFontIndices_19(properties: COpaquePointer?, propertyCount: UInt, selectAnyProperty: Int, indices: COpaquePointer?, maxIndexCount: UInt, actualIndexCount: COpaquePointer?): Int
    fun GetFontAxisRanges(listIndex: UInt, fontAxisRanges: COpaquePointer?, maxFontAxisRangeCount: UInt, actualFontAxisRangeCount: COpaquePointer?): Int
    fun GetFontAxisRanges_21(fontAxisRanges: COpaquePointer?, maxFontAxisRangeCount: UInt, actualFontAxisRangeCount: COpaquePointer?): Int
    fun GetFontFaceReference_22(listIndex: UInt, fontFaceReference: COpaquePointer?): Int
    fun CreateFontResource(listIndex: UInt, fontResource: COpaquePointer?): Int
    fun CreateFontFace(listIndex: UInt, fontFace: COpaquePointer?): Int
    fun GetFontLocality(listIndex: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7e9fda85u, 0x6c92u, 0x4053u, 0xbc477ae3530db4d3uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x7e9fda85u, 0x6c92u, 0x4053u, 0xbc477ae3530db4d3uL), guidOf(0x53585141u, 0xd9f8u, 0x4095u, 0x8321d73cf6bd116buL)), listOf(
                null,
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IDWriteFontSet1Impl).GetFontFaceReference(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDWriteFontSet1Impl).FindFontFaceReference(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDWriteFontSet1Impl).FindFontFace(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IDWriteFontSet1Impl).GetPropertyValues(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDWriteFontSet1Impl).GetPropertyValues_8(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: Int, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IDWriteFontSet1Impl).GetPropertyValues_9(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDWriteFontSet1Impl).GetPropertyOccurrenceCount(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: Int, a3: Int, a4: COpaquePointer? -> implemented(self) { (it as IDWriteFontSet1Impl).GetMatchingFonts(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDWriteFontSet1Impl).GetMatchingFonts_12(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IDWriteFontSet1Impl).GetMatchingFonts_13(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFontSet1Impl).GetFirstFontResources(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDWriteFontSet1Impl).GetFilteredFonts(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as IDWriteFontSet1Impl).GetFilteredFonts_16(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as IDWriteFontSet1Impl).GetFilteredFonts_17(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: Int, a3: COpaquePointer?, a4: UInt, a5: COpaquePointer? -> implemented(self) { (it as IDWriteFontSet1Impl).GetFilteredFontIndices(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: Int, a3: COpaquePointer?, a4: UInt, a5: COpaquePointer? -> implemented(self) { (it as IDWriteFontSet1Impl).GetFilteredFontIndices_19(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IDWriteFontSet1Impl).GetFontAxisRanges(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDWriteFontSet1Impl).GetFontAxisRanges_21(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IDWriteFontSet1Impl).GetFontFaceReference_22(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IDWriteFontSet1Impl).CreateFontResource(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IDWriteFontSet1Impl).CreateFontFace(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IDWriteFontSet1Impl).GetFontLocality(a0) } },
            ))
        }
    }
}

private fun abiIDWriteFontSet2_26(self: COpaquePointer?): COpaquePointer? = method(self, 26).toCPointer<CFunction<(Long) -> Long>>()!!(address(self)).toCPointer<COpaque>()

open class IDWriteFontSet2(ptr: COpaquePointer) : IDWriteFontSet1(ptr) {
    fun GetExpirationEvent(): COpaquePointer? = abiIDWriteFontSet2_26(ptr)

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdc7ead19u, 0xe54cu, 0x43afu, 0xb2da4e2b79ba3f7fuL)
    }
}

interface IDWriteFontSet2Impl : IDWriteFontSet1Impl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdc7ead19u, 0xe54cu, 0x43afu, 0xb2da4e2b79ba3f7fuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xdc7ead19u, 0xe54cu, 0x43afu, 0xb2da4e2b79ba3f7fuL), guidOf(0x7e9fda85u, 0x6c92u, 0x4053u, 0xbc477ae3530db4d3uL), guidOf(0x53585141u, 0xd9f8u, 0x4095u, 0x8321d73cf6bd116buL)), listOf(
                null,
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IDWriteFontSet2Impl).GetFontFaceReference(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDWriteFontSet2Impl).FindFontFaceReference(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDWriteFontSet2Impl).FindFontFace(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IDWriteFontSet2Impl).GetPropertyValues(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDWriteFontSet2Impl).GetPropertyValues_8(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: Int, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IDWriteFontSet2Impl).GetPropertyValues_9(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDWriteFontSet2Impl).GetPropertyOccurrenceCount(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: Int, a3: Int, a4: COpaquePointer? -> implemented(self) { (it as IDWriteFontSet2Impl).GetMatchingFonts(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDWriteFontSet2Impl).GetMatchingFonts_12(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IDWriteFontSet2Impl).GetMatchingFonts_13(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFontSet2Impl).GetFirstFontResources(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDWriteFontSet2Impl).GetFilteredFonts(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as IDWriteFontSet2Impl).GetFilteredFonts_16(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as IDWriteFontSet2Impl).GetFilteredFonts_17(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: Int, a3: COpaquePointer?, a4: UInt, a5: COpaquePointer? -> implemented(self) { (it as IDWriteFontSet2Impl).GetFilteredFontIndices(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: Int, a3: COpaquePointer?, a4: UInt, a5: COpaquePointer? -> implemented(self) { (it as IDWriteFontSet2Impl).GetFilteredFontIndices_19(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IDWriteFontSet2Impl).GetFontAxisRanges(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDWriteFontSet2Impl).GetFontAxisRanges_21(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IDWriteFontSet2Impl).GetFontFaceReference_22(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IDWriteFontSet2Impl).CreateFontResource(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IDWriteFontSet2Impl).CreateFontFace(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IDWriteFontSet2Impl).GetFontLocality(a0) } },
                null,
            ))
        }
    }
}

private fun abiIDWriteFontSet3_27(self: COpaquePointer?, a0: UInt): Int = method(self, 27).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIDWriteFontSet3_28(self: COpaquePointer?, a0: UInt): UInt = method(self, 28).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt()).toUInt()

private fun abiIDWriteFontSet3_29(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: UInt): Int = method(self, 29).toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2.toInt())

open class IDWriteFontSet3(ptr: COpaquePointer) : IDWriteFontSet2(ptr) {
    fun GetFontSourceType(fontIndex: UInt): Int = abiIDWriteFontSet3_27(ptr, fontIndex)
    fun GetFontSourceNameLength(listIndex: UInt): UInt = abiIDWriteFontSet3_28(ptr, listIndex)
    fun GetFontSourceName(listIndex: UInt, stringBuffer: CPointer<*>?, stringBufferSize: UInt): Int = checkHresult(abiIDWriteFontSet3_29(ptr, listIndex, stringBuffer, stringBufferSize))
    fun GetFontSourceName(listIndex: UInt, stringBuffer: CValuesRef<*>?, stringBufferSize: UInt): Int = memScoped { GetFontSourceName(listIndex, stringBuffer?.getPointer(this), stringBufferSize) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7c073ef2u, 0xa7f4u, 0x4045u, 0x8c328ab8ae640f90uL)
    }
}

interface IDWriteFontSet3Impl : IDWriteFontSet2Impl {
    fun GetFontSourceType(fontIndex: UInt): Int
    fun GetFontSourceName(listIndex: UInt, stringBuffer: COpaquePointer?, stringBufferSize: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7c073ef2u, 0xa7f4u, 0x4045u, 0x8c328ab8ae640f90uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x7c073ef2u, 0xa7f4u, 0x4045u, 0x8c328ab8ae640f90uL), guidOf(0xdc7ead19u, 0xe54cu, 0x43afu, 0xb2da4e2b79ba3f7fuL), guidOf(0x7e9fda85u, 0x6c92u, 0x4053u, 0xbc477ae3530db4d3uL), guidOf(0x53585141u, 0xd9f8u, 0x4095u, 0x8321d73cf6bd116buL)), listOf(
                null,
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IDWriteFontSet3Impl).GetFontFaceReference(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDWriteFontSet3Impl).FindFontFaceReference(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDWriteFontSet3Impl).FindFontFace(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IDWriteFontSet3Impl).GetPropertyValues(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDWriteFontSet3Impl).GetPropertyValues_8(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: Int, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IDWriteFontSet3Impl).GetPropertyValues_9(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDWriteFontSet3Impl).GetPropertyOccurrenceCount(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: Int, a3: Int, a4: COpaquePointer? -> implemented(self) { (it as IDWriteFontSet3Impl).GetMatchingFonts(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDWriteFontSet3Impl).GetMatchingFonts_12(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IDWriteFontSet3Impl).GetMatchingFonts_13(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFontSet3Impl).GetFirstFontResources(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDWriteFontSet3Impl).GetFilteredFonts(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as IDWriteFontSet3Impl).GetFilteredFonts_16(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as IDWriteFontSet3Impl).GetFilteredFonts_17(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: Int, a3: COpaquePointer?, a4: UInt, a5: COpaquePointer? -> implemented(self) { (it as IDWriteFontSet3Impl).GetFilteredFontIndices(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: Int, a3: COpaquePointer?, a4: UInt, a5: COpaquePointer? -> implemented(self) { (it as IDWriteFontSet3Impl).GetFilteredFontIndices_19(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IDWriteFontSet3Impl).GetFontAxisRanges(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDWriteFontSet3Impl).GetFontAxisRanges_21(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IDWriteFontSet3Impl).GetFontFaceReference_22(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IDWriteFontSet3Impl).CreateFontResource(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IDWriteFontSet3Impl).CreateFontFace(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IDWriteFontSet3Impl).GetFontLocality(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IDWriteFontSet3Impl).GetFontSourceType(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as IDWriteFontSet3Impl).GetFontSourceName(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIDWriteFontSet4_30(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: Int, a3: Int, a4: Int, a5: Float, a6: CPointer<*>?): UInt = method(self, 30).toCPointer<CFunction<(Long, Long, Int, Int, Int, Int, Float, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2, a3, a4, a5, address(a6)).toUInt()

private fun abiIDWriteFontSet4_31(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: Int, a4: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), a3, address(a4))

open class IDWriteFontSet4(ptr: COpaquePointer) : IDWriteFontSet3(ptr) {
    fun ConvertWeightStretchStyleToFontAxisValues(inputAxisValues: CPointer<*>?, inputAxisCount: UInt, fontWeight: Int, fontStretch: Int, fontStyle: Int, fontSize: Float, outputAxisValues: CPointer<*>?): UInt = abiIDWriteFontSet4_30(ptr, inputAxisValues, inputAxisCount, fontWeight, fontStretch, fontStyle, fontSize, outputAxisValues)
    fun ConvertWeightStretchStyleToFontAxisValues(inputAxisValues: CValuesRef<*>?, inputAxisCount: UInt, fontWeight: Int, fontStretch: Int, fontStyle: Int, fontSize: Float, outputAxisValues: CValuesRef<*>?): UInt = memScoped { ConvertWeightStretchStyleToFontAxisValues(inputAxisValues?.getPointer(this), inputAxisCount, fontWeight, fontStretch, fontStyle, fontSize, outputAxisValues?.getPointer(this)) }
    fun GetMatchingFonts_31(familyName: CPointer<*>?, fontAxisValues: CPointer<*>?, fontAxisValueCount: UInt, allowedSimulations: Int, matchingFonts: CPointer<*>?): Int = checkHresult(abiIDWriteFontSet4_31(ptr, familyName, fontAxisValues, fontAxisValueCount, allowedSimulations, matchingFonts))
    fun GetMatchingFonts_31(familyName: CValuesRef<*>?, fontAxisValues: CValuesRef<*>?, fontAxisValueCount: UInt, allowedSimulations: Int, matchingFonts: CValuesRef<*>?): Int = memScoped { GetMatchingFonts_31(familyName?.getPointer(this), fontAxisValues?.getPointer(this), fontAxisValueCount, allowedSimulations, matchingFonts?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xeec175fcu, 0xbea9u, 0x4c86u, 0x8b53ccbdd7df0c82uL)
    }
}

interface IDWriteFontSet4Impl : IDWriteFontSet3Impl {
    fun GetMatchingFonts_31(familyName: COpaquePointer?, fontAxisValues: COpaquePointer?, fontAxisValueCount: UInt, allowedSimulations: Int, matchingFonts: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xeec175fcu, 0xbea9u, 0x4c86u, 0x8b53ccbdd7df0c82uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xeec175fcu, 0xbea9u, 0x4c86u, 0x8b53ccbdd7df0c82uL), guidOf(0x7c073ef2u, 0xa7f4u, 0x4045u, 0x8c328ab8ae640f90uL), guidOf(0xdc7ead19u, 0xe54cu, 0x43afu, 0xb2da4e2b79ba3f7fuL), guidOf(0x7e9fda85u, 0x6c92u, 0x4053u, 0xbc477ae3530db4d3uL), guidOf(0x53585141u, 0xd9f8u, 0x4095u, 0x8321d73cf6bd116buL)), listOf(
                null,
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IDWriteFontSet4Impl).GetFontFaceReference(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDWriteFontSet4Impl).FindFontFaceReference(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDWriteFontSet4Impl).FindFontFace(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IDWriteFontSet4Impl).GetPropertyValues(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDWriteFontSet4Impl).GetPropertyValues_8(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: Int, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IDWriteFontSet4Impl).GetPropertyValues_9(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDWriteFontSet4Impl).GetPropertyOccurrenceCount(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: Int, a3: Int, a4: COpaquePointer? -> implemented(self) { (it as IDWriteFontSet4Impl).GetMatchingFonts(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDWriteFontSet4Impl).GetMatchingFonts_12(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IDWriteFontSet4Impl).GetMatchingFonts_13(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFontSet4Impl).GetFirstFontResources(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDWriteFontSet4Impl).GetFilteredFonts(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as IDWriteFontSet4Impl).GetFilteredFonts_16(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as IDWriteFontSet4Impl).GetFilteredFonts_17(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: Int, a3: COpaquePointer?, a4: UInt, a5: COpaquePointer? -> implemented(self) { (it as IDWriteFontSet4Impl).GetFilteredFontIndices(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: Int, a3: COpaquePointer?, a4: UInt, a5: COpaquePointer? -> implemented(self) { (it as IDWriteFontSet4Impl).GetFilteredFontIndices_19(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IDWriteFontSet4Impl).GetFontAxisRanges(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDWriteFontSet4Impl).GetFontAxisRanges_21(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IDWriteFontSet4Impl).GetFontFaceReference_22(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IDWriteFontSet4Impl).CreateFontResource(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IDWriteFontSet4Impl).CreateFontFace(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IDWriteFontSet4Impl).GetFontLocality(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IDWriteFontSet4Impl).GetFontSourceType(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as IDWriteFontSet4Impl).GetFontSourceName(a0, a1, a2) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: Int, a4: COpaquePointer? -> implemented(self) { (it as IDWriteFontSet4Impl).GetMatchingFonts_31(a0, a1, a2, a3, a4) } },
            ))
        }
    }
}

private fun abiIDWriteFontSetBuilder_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt())

private fun abiIDWriteFontSetBuilder_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDWriteFontSetBuilder_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDWriteFontSetBuilder_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IDWriteFontSetBuilder(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun AddFontFaceReference(fontFaceReference: CPointer<*>?, properties: CPointer<*>?, propertyCount: UInt): Int = checkHresult(abiIDWriteFontSetBuilder_3(ptr, fontFaceReference, properties, propertyCount))
    fun AddFontFaceReference(fontFaceReference: CValuesRef<*>?, properties: CValuesRef<*>?, propertyCount: UInt): Int = memScoped { AddFontFaceReference(fontFaceReference?.getPointer(this), properties?.getPointer(this), propertyCount) }
    fun AddFontFaceReference_4(fontFaceReference: CPointer<*>?): Int = checkHresult(abiIDWriteFontSetBuilder_4(ptr, fontFaceReference))
    fun AddFontFaceReference_4(fontFaceReference: CValuesRef<*>?): Int = memScoped { AddFontFaceReference_4(fontFaceReference?.getPointer(this)) }
    fun AddFontSet(fontSet: CPointer<*>?): Int = checkHresult(abiIDWriteFontSetBuilder_5(ptr, fontSet))
    fun AddFontSet(fontSet: CValuesRef<*>?): Int = memScoped { AddFontSet(fontSet?.getPointer(this)) }
    fun CreateFontSet(fontSet: CPointer<*>?): Int = checkHresult(abiIDWriteFontSetBuilder_6(ptr, fontSet))
    fun CreateFontSet(fontSet: CValuesRef<*>?): Int = memScoped { CreateFontSet(fontSet?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2f642afeu, 0x9c68u, 0x4f40u, 0xb8be457401afcb3duL)
    }
}

interface IDWriteFontSetBuilderImpl {
    fun AddFontFaceReference(fontFaceReference: COpaquePointer?, properties: COpaquePointer?, propertyCount: UInt): Int
    fun AddFontFaceReference_4(fontFaceReference: COpaquePointer?): Int
    fun AddFontSet(fontSet: COpaquePointer?): Int
    fun CreateFontSet(fontSet: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2f642afeu, 0x9c68u, 0x4f40u, 0xb8be457401afcb3duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2f642afeu, 0x9c68u, 0x4f40u, 0xb8be457401afcb3duL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as IDWriteFontSetBuilderImpl).AddFontFaceReference(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFontSetBuilderImpl).AddFontFaceReference_4(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFontSetBuilderImpl).AddFontSet(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFontSetBuilderImpl).CreateFontSet(a0) } },
            ))
        }
    }
}

private fun abiIDWriteFontSetBuilder1_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IDWriteFontSetBuilder1(ptr: COpaquePointer) : IDWriteFontSetBuilder(ptr) {
    fun AddFontFile(fontFile: CPointer<*>?): Int = checkHresult(abiIDWriteFontSetBuilder1_7(ptr, fontFile))
    fun AddFontFile(fontFile: CValuesRef<*>?): Int = memScoped { AddFontFile(fontFile?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3ff7715fu, 0x3cdcu, 0x4dc6u, 0x9b72ec5621dccafduL)
    }
}

interface IDWriteFontSetBuilder1Impl : IDWriteFontSetBuilderImpl {
    fun AddFontFile(fontFile: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3ff7715fu, 0x3cdcu, 0x4dc6u, 0x9b72ec5621dccafduL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3ff7715fu, 0x3cdcu, 0x4dc6u, 0x9b72ec5621dccafduL), guidOf(0x2f642afeu, 0x9c68u, 0x4f40u, 0xb8be457401afcb3duL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as IDWriteFontSetBuilder1Impl).AddFontFaceReference(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFontSetBuilder1Impl).AddFontFaceReference_4(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFontSetBuilder1Impl).AddFontSet(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFontSetBuilder1Impl).CreateFontSet(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFontSetBuilder1Impl).AddFontFile(a0) } },
            ))
        }
    }
}

private fun abiIDWriteFontSetBuilder2_8(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: Int, a3: CPointer<*>?, a4: UInt, a5: CPointer<*>?, a6: UInt, a7: CPointer<*>?, a8: UInt): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Int, Int, Long, Int, Long, Int, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2, address(a3), a4.toInt(), address(a5), a6.toInt(), address(a7), a8.toInt())

private fun abiIDWriteFontSetBuilder2_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IDWriteFontSetBuilder2(ptr: COpaquePointer) : IDWriteFontSetBuilder1(ptr) {
    fun AddFont(fontFile: CPointer<*>?, fontFaceIndex: UInt, fontSimulations: Int, fontAxisValues: CPointer<*>?, fontAxisValueCount: UInt, fontAxisRanges: CPointer<*>?, fontAxisRangeCount: UInt, properties: CPointer<*>?, propertyCount: UInt): Int = checkHresult(abiIDWriteFontSetBuilder2_8(ptr, fontFile, fontFaceIndex, fontSimulations, fontAxisValues, fontAxisValueCount, fontAxisRanges, fontAxisRangeCount, properties, propertyCount))
    fun AddFont(fontFile: CValuesRef<*>?, fontFaceIndex: UInt, fontSimulations: Int, fontAxisValues: CValuesRef<*>?, fontAxisValueCount: UInt, fontAxisRanges: CValuesRef<*>?, fontAxisRangeCount: UInt, properties: CValuesRef<*>?, propertyCount: UInt): Int = memScoped { AddFont(fontFile?.getPointer(this), fontFaceIndex, fontSimulations, fontAxisValues?.getPointer(this), fontAxisValueCount, fontAxisRanges?.getPointer(this), fontAxisRangeCount, properties?.getPointer(this), propertyCount) }
    fun AddFontFile_9(filePath: CPointer<*>?): Int = checkHresult(abiIDWriteFontSetBuilder2_9(ptr, filePath))
    fun AddFontFile_9(filePath: CValuesRef<*>?): Int = memScoped { AddFontFile_9(filePath?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xee5ba612u, 0xb131u, 0x463cu, 0x8f4f3189b9401e45uL)
    }
}

interface IDWriteFontSetBuilder2Impl : IDWriteFontSetBuilder1Impl {
    fun AddFont(fontFile: COpaquePointer?, fontFaceIndex: UInt, fontSimulations: Int, fontAxisValues: COpaquePointer?, fontAxisValueCount: UInt, fontAxisRanges: COpaquePointer?, fontAxisRangeCount: UInt, properties: COpaquePointer?, propertyCount: UInt): Int
    fun AddFontFile_9(filePath: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xee5ba612u, 0xb131u, 0x463cu, 0x8f4f3189b9401e45uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xee5ba612u, 0xb131u, 0x463cu, 0x8f4f3189b9401e45uL), guidOf(0x3ff7715fu, 0x3cdcu, 0x4dc6u, 0x9b72ec5621dccafduL), guidOf(0x2f642afeu, 0x9c68u, 0x4f40u, 0xb8be457401afcb3duL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as IDWriteFontSetBuilder2Impl).AddFontFaceReference(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFontSetBuilder2Impl).AddFontFaceReference_4(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFontSetBuilder2Impl).AddFontSet(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFontSetBuilder2Impl).CreateFontSet(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFontSetBuilder2Impl).AddFontFile(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: Int, a3: COpaquePointer?, a4: UInt, a5: COpaquePointer?, a6: UInt, a7: COpaquePointer?, a8: UInt -> implemented(self) { (it as IDWriteFontSetBuilder2Impl).AddFont(a0, a1, a2, a3, a4, a5, a6, a7, a8) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteFontSetBuilder2Impl).AddFontFile_9(a0) } },
            ))
        }
    }
}

private fun abiIDWriteGdiInterop_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIDWriteGdiInterop_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIDWriteGdiInterop_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIDWriteGdiInterop_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIDWriteGdiInterop_7(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt, a3: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt(), address(a3))

open class IDWriteGdiInterop(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun CreateFontFromLOGFONT(logFont: CPointer<*>?, font: CPointer<*>?): Int = checkHresult(abiIDWriteGdiInterop_3(ptr, logFont, font))
    fun CreateFontFromLOGFONT(logFont: CValuesRef<*>?, font: CValuesRef<*>?): Int = memScoped { CreateFontFromLOGFONT(logFont?.getPointer(this), font?.getPointer(this)) }
    fun ConvertFontToLOGFONT(font: CPointer<*>?, logFont: CPointer<*>?, isSystemFont: CPointer<*>?): Int = checkHresult(abiIDWriteGdiInterop_4(ptr, font, logFont, isSystemFont))
    fun ConvertFontToLOGFONT(font: CValuesRef<*>?, logFont: CValuesRef<*>?, isSystemFont: CValuesRef<*>?): Int = memScoped { ConvertFontToLOGFONT(font?.getPointer(this), logFont?.getPointer(this), isSystemFont?.getPointer(this)) }
    fun ConvertFontFaceToLOGFONT(font: CPointer<*>?, logFont: CPointer<*>?): Int = checkHresult(abiIDWriteGdiInterop_5(ptr, font, logFont))
    fun ConvertFontFaceToLOGFONT(font: CValuesRef<*>?, logFont: CValuesRef<*>?): Int = memScoped { ConvertFontFaceToLOGFONT(font?.getPointer(this), logFont?.getPointer(this)) }
    fun CreateFontFaceFromHdc(hdc: CPointer<*>?, fontFace: CPointer<*>?): Int = checkHresult(abiIDWriteGdiInterop_6(ptr, hdc, fontFace))
    fun CreateFontFaceFromHdc(hdc: CValuesRef<*>?, fontFace: CValuesRef<*>?): Int = memScoped { CreateFontFaceFromHdc(hdc?.getPointer(this), fontFace?.getPointer(this)) }
    fun CreateBitmapRenderTarget(hdc: CPointer<*>?, width: UInt, height: UInt, renderTarget: CPointer<*>?): Int = checkHresult(abiIDWriteGdiInterop_7(ptr, hdc, width, height, renderTarget))
    fun CreateBitmapRenderTarget(hdc: CValuesRef<*>?, width: UInt, height: UInt, renderTarget: CValuesRef<*>?): Int = memScoped { CreateBitmapRenderTarget(hdc?.getPointer(this), width, height, renderTarget?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1edd9491u, 0x9853u, 0x4299u, 0x898f6432983b6f3auL)
    }
}

interface IDWriteGdiInteropImpl {
    fun CreateFontFromLOGFONT(logFont: COpaquePointer?, font: COpaquePointer?): Int
    fun ConvertFontToLOGFONT(font: COpaquePointer?, logFont: COpaquePointer?, isSystemFont: COpaquePointer?): Int
    fun ConvertFontFaceToLOGFONT(font: COpaquePointer?, logFont: COpaquePointer?): Int
    fun CreateFontFaceFromHdc(hdc: COpaquePointer?, fontFace: COpaquePointer?): Int
    fun CreateBitmapRenderTarget(hdc: COpaquePointer?, width: UInt, height: UInt, renderTarget: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1edd9491u, 0x9853u, 0x4299u, 0x898f6432983b6f3auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x1edd9491u, 0x9853u, 0x4299u, 0x898f6432983b6f3auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDWriteGdiInteropImpl).CreateFontFromLOGFONT(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDWriteGdiInteropImpl).ConvertFontToLOGFONT(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDWriteGdiInteropImpl).ConvertFontFaceToLOGFONT(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDWriteGdiInteropImpl).CreateFontFaceFromHdc(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IDWriteGdiInteropImpl).CreateBitmapRenderTarget(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIDWriteGdiInterop1_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIDWriteGdiInterop1_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIDWriteGdiInterop1_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIDWriteGdiInterop1_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

open class IDWriteGdiInterop1(ptr: COpaquePointer) : IDWriteGdiInterop(ptr) {
    fun CreateFontFromLOGFONT_8(logFont: CPointer<*>?, fontCollection: CPointer<*>?, font: CPointer<*>?): Int = checkHresult(abiIDWriteGdiInterop1_8(ptr, logFont, fontCollection, font))
    fun CreateFontFromLOGFONT_8(logFont: CValuesRef<*>?, fontCollection: CValuesRef<*>?, font: CValuesRef<*>?): Int = memScoped { CreateFontFromLOGFONT_8(logFont?.getPointer(this), fontCollection?.getPointer(this), font?.getPointer(this)) }
    fun GetFontSignature(fontFace: CPointer<*>?, fontSignature: CPointer<*>?): Int = checkHresult(abiIDWriteGdiInterop1_9(ptr, fontFace, fontSignature))
    fun GetFontSignature(fontFace: CValuesRef<*>?, fontSignature: CValuesRef<*>?): Int = memScoped { GetFontSignature(fontFace?.getPointer(this), fontSignature?.getPointer(this)) }
    fun GetFontSignature_10(font: CPointer<*>?, fontSignature: CPointer<*>?): Int = checkHresult(abiIDWriteGdiInterop1_10(ptr, font, fontSignature))
    fun GetFontSignature_10(font: CValuesRef<*>?, fontSignature: CValuesRef<*>?): Int = memScoped { GetFontSignature_10(font?.getPointer(this), fontSignature?.getPointer(this)) }
    fun GetMatchingFontsByLOGFONT(logFont: CPointer<*>?, fontSet: CPointer<*>?, filteredSet: CPointer<*>?): Int = checkHresult(abiIDWriteGdiInterop1_11(ptr, logFont, fontSet, filteredSet))
    fun GetMatchingFontsByLOGFONT(logFont: CValuesRef<*>?, fontSet: CValuesRef<*>?, filteredSet: CValuesRef<*>?): Int = memScoped { GetMatchingFontsByLOGFONT(logFont?.getPointer(this), fontSet?.getPointer(this), filteredSet?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4556be70u, 0x3abdu, 0x4f70u, 0x90be421780a6f515uL)
    }
}

interface IDWriteGdiInterop1Impl : IDWriteGdiInteropImpl {
    fun CreateFontFromLOGFONT_8(logFont: COpaquePointer?, fontCollection: COpaquePointer?, font: COpaquePointer?): Int
    fun GetFontSignature(fontFace: COpaquePointer?, fontSignature: COpaquePointer?): Int
    fun GetFontSignature_10(font: COpaquePointer?, fontSignature: COpaquePointer?): Int
    fun GetMatchingFontsByLOGFONT(logFont: COpaquePointer?, fontSet: COpaquePointer?, filteredSet: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4556be70u, 0x3abdu, 0x4f70u, 0x90be421780a6f515uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x4556be70u, 0x3abdu, 0x4f70u, 0x90be421780a6f515uL), guidOf(0x1edd9491u, 0x9853u, 0x4299u, 0x898f6432983b6f3auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDWriteGdiInterop1Impl).CreateFontFromLOGFONT(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDWriteGdiInterop1Impl).ConvertFontToLOGFONT(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDWriteGdiInterop1Impl).ConvertFontFaceToLOGFONT(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDWriteGdiInterop1Impl).CreateFontFaceFromHdc(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IDWriteGdiInterop1Impl).CreateBitmapRenderTarget(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDWriteGdiInterop1Impl).CreateFontFromLOGFONT_8(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDWriteGdiInterop1Impl).GetFontSignature(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDWriteGdiInterop1Impl).GetFontSignature_10(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDWriteGdiInterop1Impl).GetMatchingFontsByLOGFONT(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIDWriteGlyphRunAnalysis_3(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIDWriteGlyphRunAnalysis_4(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?, a3: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long, Long, Int) -> Int>>()!!(address(self), a0, address(a1), address(a2), a3.toInt())

private fun abiIDWriteGlyphRunAnalysis_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

open class IDWriteGlyphRunAnalysis(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetAlphaTextureBounds(textureType: Int, textureBounds: CPointer<*>?): Int = checkHresult(abiIDWriteGlyphRunAnalysis_3(ptr, textureType, textureBounds))
    fun GetAlphaTextureBounds(textureType: Int, textureBounds: CValuesRef<*>?): Int = memScoped { GetAlphaTextureBounds(textureType, textureBounds?.getPointer(this)) }
    fun CreateAlphaTexture(textureType: Int, textureBounds: CPointer<*>?, alphaValues: CPointer<*>?, bufferSize: UInt): Int = checkHresult(abiIDWriteGlyphRunAnalysis_4(ptr, textureType, textureBounds, alphaValues, bufferSize))
    fun CreateAlphaTexture(textureType: Int, textureBounds: CValuesRef<*>?, alphaValues: CValuesRef<*>?, bufferSize: UInt): Int = memScoped { CreateAlphaTexture(textureType, textureBounds?.getPointer(this), alphaValues?.getPointer(this), bufferSize) }
    fun GetAlphaBlendParams(renderingParams: CPointer<*>?, blendGamma: CPointer<*>?, blendEnhancedContrast: CPointer<*>?, blendClearTypeLevel: CPointer<*>?): Int = checkHresult(abiIDWriteGlyphRunAnalysis_5(ptr, renderingParams, blendGamma, blendEnhancedContrast, blendClearTypeLevel))
    fun GetAlphaBlendParams(renderingParams: CValuesRef<*>?, blendGamma: CValuesRef<*>?, blendEnhancedContrast: CValuesRef<*>?, blendClearTypeLevel: CValuesRef<*>?): Int = memScoped { GetAlphaBlendParams(renderingParams?.getPointer(this), blendGamma?.getPointer(this), blendEnhancedContrast?.getPointer(this), blendClearTypeLevel?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7d97dbf7u, 0xe085u, 0x42d4u, 0x81e36a883bded118uL)
    }
}

interface IDWriteGlyphRunAnalysisImpl {
    fun GetAlphaTextureBounds(textureType: Int, textureBounds: COpaquePointer?): Int
    fun CreateAlphaTexture(textureType: Int, textureBounds: COpaquePointer?, alphaValues: COpaquePointer?, bufferSize: UInt): Int
    fun GetAlphaBlendParams(renderingParams: COpaquePointer?, blendGamma: COpaquePointer?, blendEnhancedContrast: COpaquePointer?, blendClearTypeLevel: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7d97dbf7u, 0xe085u, 0x42d4u, 0x81e36a883bded118uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x7d97dbf7u, 0xe085u, 0x42d4u, 0x81e36a883bded118uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IDWriteGlyphRunAnalysisImpl).GetAlphaTextureBounds(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt -> implemented(self) { (it as IDWriteGlyphRunAnalysisImpl).CreateAlphaTexture(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IDWriteGlyphRunAnalysisImpl).GetAlphaBlendParams(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIDWriteInMemoryFontFileLoader_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3), address(a4))

private fun abiIDWriteInMemoryFontFileLoader_5(self: COpaquePointer?): UInt = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self)).toUInt()

open class IDWriteInMemoryFontFileLoader(ptr: COpaquePointer) : IDWriteFontFileLoader(ptr) {
    fun CreateInMemoryFontFileReference(factory: CPointer<*>?, fontData: CPointer<*>?, fontDataSize: UInt, ownerObject: CPointer<*>?, fontFile: CPointer<*>?): Int = checkHresult(abiIDWriteInMemoryFontFileLoader_4(ptr, factory, fontData, fontDataSize, ownerObject, fontFile))
    fun CreateInMemoryFontFileReference(factory: CValuesRef<*>?, fontData: CValuesRef<*>?, fontDataSize: UInt, ownerObject: CValuesRef<*>?, fontFile: CValuesRef<*>?): Int = memScoped { CreateInMemoryFontFileReference(factory?.getPointer(this), fontData?.getPointer(this), fontDataSize, ownerObject?.getPointer(this), fontFile?.getPointer(this)) }
    fun GetFileCount(): UInt = abiIDWriteInMemoryFontFileLoader_5(ptr)

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdc102f47u, 0xa12du, 0x4b1cu, 0x822d9e117e33043fuL)
    }
}

interface IDWriteInMemoryFontFileLoaderImpl : IDWriteFontFileLoaderImpl {
    fun CreateInMemoryFontFileReference(factory: COpaquePointer?, fontData: COpaquePointer?, fontDataSize: UInt, ownerObject: COpaquePointer?, fontFile: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdc102f47u, 0xa12du, 0x4b1cu, 0x822d9e117e33043fuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xdc102f47u, 0xa12du, 0x4b1cu, 0x822d9e117e33043fuL), guidOf(0x727cad4eu, 0xd6afu, 0x4c9eu, 0x8a08d695b11caa49uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDWriteInMemoryFontFileLoaderImpl).CreateStreamFromKey(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IDWriteInMemoryFontFileLoaderImpl).CreateInMemoryFontFileReference(a0, a1, a2, a3, a4) } },
                null,
            ))
        }
    }
}

private fun abiIDWriteInlineObject_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Float, a3: Float, a4: Int, a5: Int, a6: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Float, Float, Int, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2, a3, a4, a5, address(a6))

private fun abiIDWriteInlineObject_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDWriteInlineObject_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDWriteInlineObject_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IDWriteInlineObject(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Draw(clientDrawingContext: CPointer<*>?, renderer: CPointer<*>?, originX: Float, originY: Float, isSideways: Int, isRightToLeft: Int, clientDrawingEffect: CPointer<*>?): Int = checkHresult(abiIDWriteInlineObject_3(ptr, clientDrawingContext, renderer, originX, originY, isSideways, isRightToLeft, clientDrawingEffect))
    fun Draw(clientDrawingContext: CValuesRef<*>?, renderer: CValuesRef<*>?, originX: Float, originY: Float, isSideways: Int, isRightToLeft: Int, clientDrawingEffect: CValuesRef<*>?): Int = memScoped { Draw(clientDrawingContext?.getPointer(this), renderer?.getPointer(this), originX, originY, isSideways, isRightToLeft, clientDrawingEffect?.getPointer(this)) }
    fun GetMetrics(metrics: CPointer<*>?): Int = checkHresult(abiIDWriteInlineObject_4(ptr, metrics))
    fun GetMetrics(metrics: CValuesRef<*>?): Int = memScoped { GetMetrics(metrics?.getPointer(this)) }
    fun GetOverhangMetrics(overhangs: CPointer<*>?): Int = checkHresult(abiIDWriteInlineObject_5(ptr, overhangs))
    fun GetOverhangMetrics(overhangs: CValuesRef<*>?): Int = memScoped { GetOverhangMetrics(overhangs?.getPointer(this)) }
    fun GetBreakConditions(breakConditionBefore: CPointer<*>?, breakConditionAfter: CPointer<*>?): Int = checkHresult(abiIDWriteInlineObject_6(ptr, breakConditionBefore, breakConditionAfter))
    fun GetBreakConditions(breakConditionBefore: CValuesRef<*>?, breakConditionAfter: CValuesRef<*>?): Int = memScoped { GetBreakConditions(breakConditionBefore?.getPointer(this), breakConditionAfter?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8339fde3u, 0x106fu, 0x47abu, 0x83731c6295eb10b3uL)
    }
}

interface IDWriteInlineObjectImpl {
    fun Draw(clientDrawingContext: COpaquePointer?, renderer: COpaquePointer?, originX: Float, originY: Float, isSideways: Int, isRightToLeft: Int, clientDrawingEffect: COpaquePointer?): Int
    fun GetMetrics(metrics: COpaquePointer?): Int
    fun GetOverhangMetrics(overhangs: COpaquePointer?): Int
    fun GetBreakConditions(breakConditionBefore: COpaquePointer?, breakConditionAfter: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8339fde3u, 0x106fu, 0x47abu, 0x83731c6295eb10b3uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x8339fde3u, 0x106fu, 0x47abu, 0x83731c6295eb10b3uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Float, a3: Float, a4: Int, a5: Int, a6: COpaquePointer? -> implemented(self) { (it as IDWriteInlineObjectImpl).Draw(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteInlineObjectImpl).GetMetrics(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteInlineObjectImpl).GetOverhangMetrics(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDWriteInlineObjectImpl).GetBreakConditions(a0, a1) } },
            ))
        }
    }
}

private fun abiIDWriteLocalFontFileLoader_4(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiIDWriteLocalFontFileLoader_5(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: UInt): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Int, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), a3.toInt())

private fun abiIDWriteLocalFontFileLoader_6(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

open class IDWriteLocalFontFileLoader(ptr: COpaquePointer) : IDWriteFontFileLoader(ptr) {
    fun GetFilePathLengthFromKey(fontFileReferenceKey: CPointer<*>?, fontFileReferenceKeySize: UInt, filePathLength: CPointer<*>?): Int = checkHresult(abiIDWriteLocalFontFileLoader_4(ptr, fontFileReferenceKey, fontFileReferenceKeySize, filePathLength))
    fun GetFilePathLengthFromKey(fontFileReferenceKey: CValuesRef<*>?, fontFileReferenceKeySize: UInt, filePathLength: CValuesRef<*>?): Int = memScoped { GetFilePathLengthFromKey(fontFileReferenceKey?.getPointer(this), fontFileReferenceKeySize, filePathLength?.getPointer(this)) }
    fun GetFilePathFromKey(fontFileReferenceKey: CPointer<*>?, fontFileReferenceKeySize: UInt, filePath: CPointer<*>?, filePathSize: UInt): Int = checkHresult(abiIDWriteLocalFontFileLoader_5(ptr, fontFileReferenceKey, fontFileReferenceKeySize, filePath, filePathSize))
    fun GetFilePathFromKey(fontFileReferenceKey: CValuesRef<*>?, fontFileReferenceKeySize: UInt, filePath: CValuesRef<*>?, filePathSize: UInt): Int = memScoped { GetFilePathFromKey(fontFileReferenceKey?.getPointer(this), fontFileReferenceKeySize, filePath?.getPointer(this), filePathSize) }
    fun GetLastWriteTimeFromKey(fontFileReferenceKey: CPointer<*>?, fontFileReferenceKeySize: UInt, lastWriteTime: CPointer<*>?): Int = checkHresult(abiIDWriteLocalFontFileLoader_6(ptr, fontFileReferenceKey, fontFileReferenceKeySize, lastWriteTime))
    fun GetLastWriteTimeFromKey(fontFileReferenceKey: CValuesRef<*>?, fontFileReferenceKeySize: UInt, lastWriteTime: CValuesRef<*>?): Int = memScoped { GetLastWriteTimeFromKey(fontFileReferenceKey?.getPointer(this), fontFileReferenceKeySize, lastWriteTime?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb2d9f3ecu, 0xc9feu, 0x4a11u, 0xa2ecd86208f7c0a2uL)
    }
}

interface IDWriteLocalFontFileLoaderImpl : IDWriteFontFileLoaderImpl {
    fun GetFilePathLengthFromKey(fontFileReferenceKey: COpaquePointer?, fontFileReferenceKeySize: UInt, filePathLength: COpaquePointer?): Int
    fun GetFilePathFromKey(fontFileReferenceKey: COpaquePointer?, fontFileReferenceKeySize: UInt, filePath: COpaquePointer?, filePathSize: UInt): Int
    fun GetLastWriteTimeFromKey(fontFileReferenceKey: COpaquePointer?, fontFileReferenceKeySize: UInt, lastWriteTime: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb2d9f3ecu, 0xc9feu, 0x4a11u, 0xa2ecd86208f7c0a2uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb2d9f3ecu, 0xc9feu, 0x4a11u, 0xa2ecd86208f7c0a2uL), guidOf(0x727cad4eu, 0xd6afu, 0x4c9eu, 0x8a08d695b11caa49uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDWriteLocalFontFileLoaderImpl).CreateStreamFromKey(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDWriteLocalFontFileLoaderImpl).GetFilePathLengthFromKey(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: UInt -> implemented(self) { (it as IDWriteLocalFontFileLoaderImpl).GetFilePathFromKey(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDWriteLocalFontFileLoaderImpl).GetLastWriteTimeFromKey(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIDWriteLocalizedStrings_3(self: COpaquePointer?): UInt = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self)).toUInt()

private fun abiIDWriteLocalizedStrings_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIDWriteLocalizedStrings_5(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIDWriteLocalizedStrings_6(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: UInt): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2.toInt())

private fun abiIDWriteLocalizedStrings_7(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIDWriteLocalizedStrings_8(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: UInt): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2.toInt())

open class IDWriteLocalizedStrings(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetCount(): UInt = abiIDWriteLocalizedStrings_3(ptr)
    fun FindLocaleName(localeName: CPointer<*>?, index: CPointer<*>?, exists: CPointer<*>?): Int = checkHresult(abiIDWriteLocalizedStrings_4(ptr, localeName, index, exists))
    fun FindLocaleName(localeName: CValuesRef<*>?, index: CValuesRef<*>?, exists: CValuesRef<*>?): Int = memScoped { FindLocaleName(localeName?.getPointer(this), index?.getPointer(this), exists?.getPointer(this)) }
    fun GetLocaleNameLength(index: UInt, length: CPointer<*>?): Int = checkHresult(abiIDWriteLocalizedStrings_5(ptr, index, length))
    fun GetLocaleNameLength(index: UInt, length: CValuesRef<*>?): Int = memScoped { GetLocaleNameLength(index, length?.getPointer(this)) }
    fun GetLocaleName(index: UInt, localeName: CPointer<*>?, size: UInt): Int = checkHresult(abiIDWriteLocalizedStrings_6(ptr, index, localeName, size))
    fun GetLocaleName(index: UInt, localeName: CValuesRef<*>?, size: UInt): Int = memScoped { GetLocaleName(index, localeName?.getPointer(this), size) }
    fun GetStringLength(index: UInt, length: CPointer<*>?): Int = checkHresult(abiIDWriteLocalizedStrings_7(ptr, index, length))
    fun GetStringLength(index: UInt, length: CValuesRef<*>?): Int = memScoped { GetStringLength(index, length?.getPointer(this)) }
    fun GetString(index: UInt, stringBuffer: CPointer<*>?, size: UInt): Int = checkHresult(abiIDWriteLocalizedStrings_8(ptr, index, stringBuffer, size))
    fun GetString(index: UInt, stringBuffer: CValuesRef<*>?, size: UInt): Int = memScoped { GetString(index, stringBuffer?.getPointer(this), size) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8256209u, 0x99au, 0x4b34u, 0xb86dc22b110e7771uL)
    }
}

interface IDWriteLocalizedStringsImpl {
    fun FindLocaleName(localeName: COpaquePointer?, index: COpaquePointer?, exists: COpaquePointer?): Int
    fun GetLocaleNameLength(index: UInt, length: COpaquePointer?): Int
    fun GetLocaleName(index: UInt, localeName: COpaquePointer?, size: UInt): Int
    fun GetStringLength(index: UInt, length: COpaquePointer?): Int
    fun GetString(index: UInt, stringBuffer: COpaquePointer?, size: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8256209u, 0x99au, 0x4b34u, 0xb86dc22b110e7771uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x8256209u, 0x99au, 0x4b34u, 0xb86dc22b110e7771uL)), listOf(
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDWriteLocalizedStringsImpl).FindLocaleName(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IDWriteLocalizedStringsImpl).GetLocaleNameLength(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as IDWriteLocalizedStringsImpl).GetLocaleName(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IDWriteLocalizedStringsImpl).GetStringLength(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as IDWriteLocalizedStringsImpl).GetString(a0, a1, a2) } },
            ))
        }
    }
}

open class IDWriteNumberSubstitution(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x14885cc9u, 0xbab0u, 0x4f90u, 0xb6ed5c366a2cd03duL)
    }
}

interface IDWriteNumberSubstitutionImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x14885cc9u, 0xbab0u, 0x4f90u, 0xb6ed5c366a2cd03duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x14885cc9u, 0xbab0u, 0x4f90u, 0xb6ed5c366a2cd03duL)), listOf(
            ))
        }
    }
}

private fun abiIDWritePaintReader_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2.toInt(), address(a3), address(a4))

private fun abiIDWritePaintReader_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDWritePaintReader_5(self: COpaquePointer?, a0: UInt): Int = method(self, 5).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIDWritePaintReader_6(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIDWritePaintReader_7(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIDWritePaintReader_8(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIDWritePaintReader_9(self: COpaquePointer?): Int = method(self, 9).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDWritePaintReader_10(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2))

private fun abiIDWritePaintReader_11(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2))

open class IDWritePaintReader(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetCurrentGlyph(glyphIndex: UInt, paintElement: CPointer<*>?, structSize: UInt, clipBox: CPointer<*>?, glyphAttributes: CPointer<*>?): Int = checkHresult(abiIDWritePaintReader_3(ptr, glyphIndex, paintElement, structSize, clipBox, glyphAttributes))
    fun SetCurrentGlyph(glyphIndex: UInt, paintElement: CValuesRef<*>?, structSize: UInt, clipBox: CValuesRef<*>?, glyphAttributes: CValuesRef<*>?): Int = memScoped { SetCurrentGlyph(glyphIndex, paintElement?.getPointer(this), structSize, clipBox?.getPointer(this), glyphAttributes?.getPointer(this)) }
    fun SetTextColor(textColor: CPointer<*>?): Int = checkHresult(abiIDWritePaintReader_4(ptr, textColor))
    fun SetTextColor(textColor: CValuesRef<*>?): Int = memScoped { SetTextColor(textColor?.getPointer(this)) }
    fun SetColorPaletteIndex(colorPaletteIndex: UInt): Int = checkHresult(abiIDWritePaintReader_5(ptr, colorPaletteIndex))
    fun SetCustomColorPalette(paletteEntries: CPointer<*>?, paletteEntryCount: UInt): Int = checkHresult(abiIDWritePaintReader_6(ptr, paletteEntries, paletteEntryCount))
    fun SetCustomColorPalette(paletteEntries: CValuesRef<*>?, paletteEntryCount: UInt): Int = memScoped { SetCustomColorPalette(paletteEntries?.getPointer(this), paletteEntryCount) }
    fun MoveToFirstChild(paintElement: CPointer<*>?, structSize: UInt): Int = checkHresult(abiIDWritePaintReader_7(ptr, paintElement, structSize))
    fun MoveToFirstChild(paintElement: CValuesRef<*>?, structSize: UInt): Int = memScoped { MoveToFirstChild(paintElement?.getPointer(this), structSize) }
    fun MoveToNextSibling(paintElement: CPointer<*>?, structSize: UInt): Int = checkHresult(abiIDWritePaintReader_8(ptr, paintElement, structSize))
    fun MoveToNextSibling(paintElement: CValuesRef<*>?, structSize: UInt): Int = memScoped { MoveToNextSibling(paintElement?.getPointer(this), structSize) }
    fun MoveToParent(): Int = checkHresult(abiIDWritePaintReader_9(ptr))
    fun GetGradientStops(firstGradientStopIndex: UInt, gradientStopCount: UInt, gradientStops: CPointer<*>?): Int = checkHresult(abiIDWritePaintReader_10(ptr, firstGradientStopIndex, gradientStopCount, gradientStops))
    fun GetGradientStops(firstGradientStopIndex: UInt, gradientStopCount: UInt, gradientStops: CValuesRef<*>?): Int = memScoped { GetGradientStops(firstGradientStopIndex, gradientStopCount, gradientStops?.getPointer(this)) }
    fun GetGradientStopColors(firstGradientStopIndex: UInt, gradientStopCount: UInt, gradientStopColors: CPointer<*>?): Int = checkHresult(abiIDWritePaintReader_11(ptr, firstGradientStopIndex, gradientStopCount, gradientStopColors))
    fun GetGradientStopColors(firstGradientStopIndex: UInt, gradientStopCount: UInt, gradientStopColors: CValuesRef<*>?): Int = memScoped { GetGradientStopColors(firstGradientStopIndex, gradientStopCount, gradientStopColors?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8128e912u, 0x3b97u, 0x42a5u, 0xab6c24aad3a86e54uL)
    }
}

interface IDWritePaintReaderImpl {
    fun SetCurrentGlyph(glyphIndex: UInt, paintElement: COpaquePointer?, structSize: UInt, clipBox: COpaquePointer?, glyphAttributes: COpaquePointer?): Int
    fun SetTextColor(textColor: COpaquePointer?): Int
    fun SetColorPaletteIndex(colorPaletteIndex: UInt): Int
    fun SetCustomColorPalette(paletteEntries: COpaquePointer?, paletteEntryCount: UInt): Int
    fun MoveToFirstChild(paintElement: COpaquePointer?, structSize: UInt): Int
    fun MoveToNextSibling(paintElement: COpaquePointer?, structSize: UInt): Int
    fun MoveToParent(): Int
    fun GetGradientStops(firstGradientStopIndex: UInt, gradientStopCount: UInt, gradientStops: COpaquePointer?): Int
    fun GetGradientStopColors(firstGradientStopIndex: UInt, gradientStopCount: UInt, gradientStopColors: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8128e912u, 0x3b97u, 0x42a5u, 0xab6c24aad3a86e54uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x8128e912u, 0x3b97u, 0x42a5u, 0xab6c24aad3a86e54uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IDWritePaintReaderImpl).SetCurrentGlyph(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWritePaintReaderImpl).SetTextColor(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IDWritePaintReaderImpl).SetColorPaletteIndex(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IDWritePaintReaderImpl).SetCustomColorPalette(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IDWritePaintReaderImpl).MoveToFirstChild(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IDWritePaintReaderImpl).MoveToNextSibling(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWritePaintReaderImpl).MoveToParent() } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDWritePaintReaderImpl).GetGradientStops(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDWritePaintReaderImpl).GetGradientStopColors(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIDWritePixelSnapping_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIDWritePixelSnapping_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIDWritePixelSnapping_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IDWritePixelSnapping(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun IsPixelSnappingDisabled(clientDrawingContext: CPointer<*>?, isDisabled: CPointer<*>?): Int = checkHresult(abiIDWritePixelSnapping_3(ptr, clientDrawingContext, isDisabled))
    fun IsPixelSnappingDisabled(clientDrawingContext: CValuesRef<*>?, isDisabled: CValuesRef<*>?): Int = memScoped { IsPixelSnappingDisabled(clientDrawingContext?.getPointer(this), isDisabled?.getPointer(this)) }
    fun GetCurrentTransform(clientDrawingContext: CPointer<*>?, transform: CPointer<*>?): Int = checkHresult(abiIDWritePixelSnapping_4(ptr, clientDrawingContext, transform))
    fun GetCurrentTransform(clientDrawingContext: CValuesRef<*>?, transform: CValuesRef<*>?): Int = memScoped { GetCurrentTransform(clientDrawingContext?.getPointer(this), transform?.getPointer(this)) }
    fun GetPixelsPerDip(clientDrawingContext: CPointer<*>?, pixelsPerDip: CPointer<*>?): Int = checkHresult(abiIDWritePixelSnapping_5(ptr, clientDrawingContext, pixelsPerDip))
    fun GetPixelsPerDip(clientDrawingContext: CValuesRef<*>?, pixelsPerDip: CValuesRef<*>?): Int = memScoped { GetPixelsPerDip(clientDrawingContext?.getPointer(this), pixelsPerDip?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xeaf3a2dau, 0xecf4u, 0x4d24u, 0xb644b34f6842024buL)
    }
}

interface IDWritePixelSnappingImpl {
    fun IsPixelSnappingDisabled(clientDrawingContext: COpaquePointer?, isDisabled: COpaquePointer?): Int
    fun GetCurrentTransform(clientDrawingContext: COpaquePointer?, transform: COpaquePointer?): Int
    fun GetPixelsPerDip(clientDrawingContext: COpaquePointer?, pixelsPerDip: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xeaf3a2dau, 0xecf4u, 0x4d24u, 0xb644b34f6842024buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xeaf3a2dau, 0xecf4u, 0x4d24u, 0xb644b34f6842024buL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDWritePixelSnappingImpl).IsPixelSnappingDisabled(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDWritePixelSnappingImpl).GetCurrentTransform(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDWritePixelSnappingImpl).GetPixelsPerDip(a0, a1) } },
            ))
        }
    }
}

private fun abiIDWriteRemoteFontFileLoader_4(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiIDWriteRemoteFontFileLoader_5(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiIDWriteRemoteFontFileLoader_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

open class IDWriteRemoteFontFileLoader(ptr: COpaquePointer) : IDWriteFontFileLoader(ptr) {
    fun CreateRemoteStreamFromKey(fontFileReferenceKey: CPointer<*>?, fontFileReferenceKeySize: UInt, fontFileStream: CPointer<*>?): Int = checkHresult(abiIDWriteRemoteFontFileLoader_4(ptr, fontFileReferenceKey, fontFileReferenceKeySize, fontFileStream))
    fun CreateRemoteStreamFromKey(fontFileReferenceKey: CValuesRef<*>?, fontFileReferenceKeySize: UInt, fontFileStream: CValuesRef<*>?): Int = memScoped { CreateRemoteStreamFromKey(fontFileReferenceKey?.getPointer(this), fontFileReferenceKeySize, fontFileStream?.getPointer(this)) }
    fun GetLocalityFromKey(fontFileReferenceKey: CPointer<*>?, fontFileReferenceKeySize: UInt, locality: CPointer<*>?): Int = checkHresult(abiIDWriteRemoteFontFileLoader_5(ptr, fontFileReferenceKey, fontFileReferenceKeySize, locality))
    fun GetLocalityFromKey(fontFileReferenceKey: CValuesRef<*>?, fontFileReferenceKeySize: UInt, locality: CValuesRef<*>?): Int = memScoped { GetLocalityFromKey(fontFileReferenceKey?.getPointer(this), fontFileReferenceKeySize, locality?.getPointer(this)) }
    fun CreateFontFileReferenceFromUrl(factory: CPointer<*>?, baseUrl: CPointer<*>?, fontFileUrl: CPointer<*>?, fontFile: CPointer<*>?): Int = checkHresult(abiIDWriteRemoteFontFileLoader_6(ptr, factory, baseUrl, fontFileUrl, fontFile))
    fun CreateFontFileReferenceFromUrl(factory: CValuesRef<*>?, baseUrl: CValuesRef<*>?, fontFileUrl: CValuesRef<*>?, fontFile: CValuesRef<*>?): Int = memScoped { CreateFontFileReferenceFromUrl(factory?.getPointer(this), baseUrl?.getPointer(this), fontFileUrl?.getPointer(this), fontFile?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x68648c83u, 0x6edeu, 0x46c0u, 0xab4620083a887fdeuL)
    }
}

interface IDWriteRemoteFontFileLoaderImpl : IDWriteFontFileLoaderImpl {
    fun CreateRemoteStreamFromKey(fontFileReferenceKey: COpaquePointer?, fontFileReferenceKeySize: UInt, fontFileStream: COpaquePointer?): Int
    fun GetLocalityFromKey(fontFileReferenceKey: COpaquePointer?, fontFileReferenceKeySize: UInt, locality: COpaquePointer?): Int
    fun CreateFontFileReferenceFromUrl(factory: COpaquePointer?, baseUrl: COpaquePointer?, fontFileUrl: COpaquePointer?, fontFile: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x68648c83u, 0x6edeu, 0x46c0u, 0xab4620083a887fdeuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x68648c83u, 0x6edeu, 0x46c0u, 0xab4620083a887fdeuL), guidOf(0x727cad4eu, 0xd6afu, 0x4c9eu, 0x8a08d695b11caa49uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDWriteRemoteFontFileLoaderImpl).CreateStreamFromKey(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDWriteRemoteFontFileLoaderImpl).CreateRemoteStreamFromKey(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDWriteRemoteFontFileLoaderImpl).GetLocalityFromKey(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IDWriteRemoteFontFileLoaderImpl).CreateFontFileReferenceFromUrl(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIDWriteRemoteFontFileStream_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDWriteRemoteFontFileStream_8(self: COpaquePointer?, a0: ULong, a1: ULong, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), a0.toLong(), a1.toLong(), address(a2), address(a3))

private fun abiIDWriteRemoteFontFileStream_9(self: COpaquePointer?): Int = method(self, 9).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDWriteRemoteFontFileStream_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3))

open class IDWriteRemoteFontFileStream(ptr: COpaquePointer) : IDWriteFontFileStream(ptr) {
    fun GetLocalFileSize(localFileSize: CPointer<*>?): Int = checkHresult(abiIDWriteRemoteFontFileStream_7(ptr, localFileSize))
    fun GetLocalFileSize(localFileSize: CValuesRef<*>?): Int = memScoped { GetLocalFileSize(localFileSize?.getPointer(this)) }
    fun GetFileFragmentLocality(fileOffset: ULong, fragmentSize: ULong, isLocal: CPointer<*>?, partialSize: CPointer<*>?): Int = checkHresult(abiIDWriteRemoteFontFileStream_8(ptr, fileOffset, fragmentSize, isLocal, partialSize))
    fun GetFileFragmentLocality(fileOffset: ULong, fragmentSize: ULong, isLocal: CValuesRef<*>?, partialSize: CValuesRef<*>?): Int = memScoped { GetFileFragmentLocality(fileOffset, fragmentSize, isLocal?.getPointer(this), partialSize?.getPointer(this)) }
    fun GetLocality(): Int = abiIDWriteRemoteFontFileStream_9(ptr)
    fun BeginDownload(downloadOperationID: CPointer<*>?, fileFragments: CPointer<*>?, fragmentCount: UInt, asyncResult: CPointer<*>?): Int = checkHresult(abiIDWriteRemoteFontFileStream_10(ptr, downloadOperationID, fileFragments, fragmentCount, asyncResult))
    fun BeginDownload(downloadOperationID: CValuesRef<*>?, fileFragments: CValuesRef<*>?, fragmentCount: UInt, asyncResult: CValuesRef<*>?): Int = memScoped { BeginDownload(downloadOperationID?.getPointer(this), fileFragments?.getPointer(this), fragmentCount, asyncResult?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4db3757au, 0x2c72u, 0x4ed9u, 0xb2b61ababe1aff9cuL)
    }
}

interface IDWriteRemoteFontFileStreamImpl : IDWriteFontFileStreamImpl {
    fun GetLocalFileSize(localFileSize: COpaquePointer?): Int
    fun GetFileFragmentLocality(fileOffset: ULong, fragmentSize: ULong, isLocal: COpaquePointer?, partialSize: COpaquePointer?): Int
    fun GetLocality(): Int
    fun BeginDownload(downloadOperationID: COpaquePointer?, fileFragments: COpaquePointer?, fragmentCount: UInt, asyncResult: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4db3757au, 0x2c72u, 0x4ed9u, 0xb2b61ababe1aff9cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x4db3757au, 0x2c72u, 0x4ed9u, 0xb2b61ababe1aff9cuL), guidOf(0x6d4865feu, 0xab8u, 0x4d91u, 0x8f625dd6be34a3e0uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: ULong, a2: ULong, a3: COpaquePointer? -> implemented(self) { (it as IDWriteRemoteFontFileStreamImpl).ReadFileFragment(a0, a1, a2, a3) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteRemoteFontFileStreamImpl).GetFileSize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteRemoteFontFileStreamImpl).GetLastWriteTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteRemoteFontFileStreamImpl).GetLocalFileSize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IDWriteRemoteFontFileStreamImpl).GetFileFragmentLocality(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteRemoteFontFileStreamImpl).GetLocality() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IDWriteRemoteFontFileStreamImpl).BeginDownload(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIDWriteRenderingParams_3(self: COpaquePointer?): Float = method(self, 3).toCPointer<CFunction<(Long) -> Float>>()!!(address(self))

private fun abiIDWriteRenderingParams_4(self: COpaquePointer?): Float = method(self, 4).toCPointer<CFunction<(Long) -> Float>>()!!(address(self))

private fun abiIDWriteRenderingParams_5(self: COpaquePointer?): Float = method(self, 5).toCPointer<CFunction<(Long) -> Float>>()!!(address(self))

private fun abiIDWriteRenderingParams_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDWriteRenderingParams_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IDWriteRenderingParams(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetGamma(): Float = abiIDWriteRenderingParams_3(ptr)
    fun GetEnhancedContrast(): Float = abiIDWriteRenderingParams_4(ptr)
    fun GetClearTypeLevel(): Float = abiIDWriteRenderingParams_5(ptr)
    fun GetPixelGeometry(): Int = abiIDWriteRenderingParams_6(ptr)
    fun GetRenderingMode(): Int = abiIDWriteRenderingParams_7(ptr)

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2f0da53au, 0x2addu, 0x47cdu, 0x82eed9ec34688e75uL)
    }
}

interface IDWriteRenderingParamsImpl {
    fun GetPixelGeometry(): Int
    fun GetRenderingMode(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2f0da53au, 0x2addu, 0x47cdu, 0x82eed9ec34688e75uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2f0da53au, 0x2addu, 0x47cdu, 0x82eed9ec34688e75uL)), listOf(
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteRenderingParamsImpl).GetPixelGeometry() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteRenderingParamsImpl).GetRenderingMode() } },
            ))
        }
    }
}

private fun abiIDWriteRenderingParams1_8(self: COpaquePointer?): Float = method(self, 8).toCPointer<CFunction<(Long) -> Float>>()!!(address(self))

open class IDWriteRenderingParams1(ptr: COpaquePointer) : IDWriteRenderingParams(ptr) {
    fun GetGrayscaleEnhancedContrast(): Float = abiIDWriteRenderingParams1_8(ptr)

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x94413cf4u, 0xa6fcu, 0x4248u, 0x8b506674348fcad3uL)
    }
}

interface IDWriteRenderingParams1Impl : IDWriteRenderingParamsImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x94413cf4u, 0xa6fcu, 0x4248u, 0x8b506674348fcad3uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x94413cf4u, 0xa6fcu, 0x4248u, 0x8b506674348fcad3uL), guidOf(0x2f0da53au, 0x2addu, 0x47cdu, 0x82eed9ec34688e75uL)), listOf(
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteRenderingParams1Impl).GetPixelGeometry() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteRenderingParams1Impl).GetRenderingMode() } },
                null,
            ))
        }
    }
}

private fun abiIDWriteRenderingParams2_9(self: COpaquePointer?): Int = method(self, 9).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IDWriteRenderingParams2(ptr: COpaquePointer) : IDWriteRenderingParams1(ptr) {
    fun GetGridFitMode(): Int = abiIDWriteRenderingParams2_9(ptr)

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf9d711c3u, 0x9777u, 0x40aeu, 0x87e83e5af9bf0948uL)
    }
}

interface IDWriteRenderingParams2Impl : IDWriteRenderingParams1Impl {
    fun GetGridFitMode(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf9d711c3u, 0x9777u, 0x40aeu, 0x87e83e5af9bf0948uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf9d711c3u, 0x9777u, 0x40aeu, 0x87e83e5af9bf0948uL), guidOf(0x94413cf4u, 0xa6fcu, 0x4248u, 0x8b506674348fcad3uL), guidOf(0x2f0da53au, 0x2addu, 0x47cdu, 0x82eed9ec34688e75uL)), listOf(
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteRenderingParams2Impl).GetPixelGeometry() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteRenderingParams2Impl).GetRenderingMode() } },
                null,
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteRenderingParams2Impl).GetGridFitMode() } },
            ))
        }
    }
}

private fun abiIDWriteRenderingParams3_10(self: COpaquePointer?): Int = method(self, 10).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IDWriteRenderingParams3(ptr: COpaquePointer) : IDWriteRenderingParams2(ptr) {
    fun GetRenderingMode1(): Int = abiIDWriteRenderingParams3_10(ptr)

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb7924baau, 0x391bu, 0x412au, 0x8c5ce44cc2d867dcuL)
    }
}

interface IDWriteRenderingParams3Impl : IDWriteRenderingParams2Impl {
    fun GetRenderingMode1(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb7924baau, 0x391bu, 0x412au, 0x8c5ce44cc2d867dcuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb7924baau, 0x391bu, 0x412au, 0x8c5ce44cc2d867dcuL), guidOf(0xf9d711c3u, 0x9777u, 0x40aeu, 0x87e83e5af9bf0948uL), guidOf(0x94413cf4u, 0xa6fcu, 0x4248u, 0x8b506674348fcad3uL), guidOf(0x2f0da53au, 0x2addu, 0x47cdu, 0x82eed9ec34688e75uL)), listOf(
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteRenderingParams3Impl).GetPixelGeometry() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteRenderingParams3Impl).GetRenderingMode() } },
                null,
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteRenderingParams3Impl).GetGridFitMode() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteRenderingParams3Impl).GetRenderingMode1() } },
            ))
        }
    }
}

private fun abiIDWriteStringList_3(self: COpaquePointer?): UInt = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self)).toUInt()

private fun abiIDWriteStringList_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIDWriteStringList_5(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: UInt): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2.toInt())

private fun abiIDWriteStringList_6(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIDWriteStringList_7(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: UInt): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2.toInt())

open class IDWriteStringList(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetCount(): UInt = abiIDWriteStringList_3(ptr)
    fun GetLocaleNameLength(listIndex: UInt, length: CPointer<*>?): Int = checkHresult(abiIDWriteStringList_4(ptr, listIndex, length))
    fun GetLocaleNameLength(listIndex: UInt, length: CValuesRef<*>?): Int = memScoped { GetLocaleNameLength(listIndex, length?.getPointer(this)) }
    fun GetLocaleName(listIndex: UInt, localeName: CPointer<*>?, size: UInt): Int = checkHresult(abiIDWriteStringList_5(ptr, listIndex, localeName, size))
    fun GetLocaleName(listIndex: UInt, localeName: CValuesRef<*>?, size: UInt): Int = memScoped { GetLocaleName(listIndex, localeName?.getPointer(this), size) }
    fun GetStringLength(listIndex: UInt, length: CPointer<*>?): Int = checkHresult(abiIDWriteStringList_6(ptr, listIndex, length))
    fun GetStringLength(listIndex: UInt, length: CValuesRef<*>?): Int = memScoped { GetStringLength(listIndex, length?.getPointer(this)) }
    fun GetString(listIndex: UInt, stringBuffer: CPointer<*>?, stringBufferSize: UInt): Int = checkHresult(abiIDWriteStringList_7(ptr, listIndex, stringBuffer, stringBufferSize))
    fun GetString(listIndex: UInt, stringBuffer: CValuesRef<*>?, stringBufferSize: UInt): Int = memScoped { GetString(listIndex, stringBuffer?.getPointer(this), stringBufferSize) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcfee3140u, 0x1157u, 0x47cau, 0x8b8531bfcf3f2d0euL)
    }
}

interface IDWriteStringListImpl {
    fun GetLocaleNameLength(listIndex: UInt, length: COpaquePointer?): Int
    fun GetLocaleName(listIndex: UInt, localeName: COpaquePointer?, size: UInt): Int
    fun GetStringLength(listIndex: UInt, length: COpaquePointer?): Int
    fun GetString(listIndex: UInt, stringBuffer: COpaquePointer?, stringBufferSize: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcfee3140u, 0x1157u, 0x47cau, 0x8b8531bfcf3f2d0euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xcfee3140u, 0x1157u, 0x47cau, 0x8b8531bfcf3f2d0euL)), listOf(
                null,
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IDWriteStringListImpl).GetLocaleNameLength(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as IDWriteStringListImpl).GetLocaleName(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IDWriteStringListImpl).GetStringLength(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as IDWriteStringListImpl).GetString(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIDWriteTextAnalysisSink_3(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2))

private fun abiIDWriteTextAnalysisSink_4(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2))

private fun abiIDWriteTextAnalysisSink_5(self: COpaquePointer?, a0: UInt, a1: UInt, a2: UByte, a3: UByte): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Int, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), a2.toInt(), a3.toInt())

private fun abiIDWriteTextAnalysisSink_6(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2))

open class IDWriteTextAnalysisSink(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetScriptAnalysis(textPosition: UInt, textLength: UInt, scriptAnalysis: CPointer<*>?): Int = checkHresult(abiIDWriteTextAnalysisSink_3(ptr, textPosition, textLength, scriptAnalysis))
    fun SetScriptAnalysis(textPosition: UInt, textLength: UInt, scriptAnalysis: CValuesRef<*>?): Int = memScoped { SetScriptAnalysis(textPosition, textLength, scriptAnalysis?.getPointer(this)) }
    fun SetLineBreakpoints(textPosition: UInt, textLength: UInt, lineBreakpoints: CPointer<*>?): Int = checkHresult(abiIDWriteTextAnalysisSink_4(ptr, textPosition, textLength, lineBreakpoints))
    fun SetLineBreakpoints(textPosition: UInt, textLength: UInt, lineBreakpoints: CValuesRef<*>?): Int = memScoped { SetLineBreakpoints(textPosition, textLength, lineBreakpoints?.getPointer(this)) }
    fun SetBidiLevel(textPosition: UInt, textLength: UInt, explicitLevel: UByte, resolvedLevel: UByte): Int = checkHresult(abiIDWriteTextAnalysisSink_5(ptr, textPosition, textLength, explicitLevel, resolvedLevel))
    fun SetNumberSubstitution(textPosition: UInt, textLength: UInt, numberSubstitution: CPointer<*>?): Int = checkHresult(abiIDWriteTextAnalysisSink_6(ptr, textPosition, textLength, numberSubstitution))
    fun SetNumberSubstitution(textPosition: UInt, textLength: UInt, numberSubstitution: CValuesRef<*>?): Int = memScoped { SetNumberSubstitution(textPosition, textLength, numberSubstitution?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5810cd44u, 0xca0u, 0x4701u, 0xb3fabec5182ae4f6uL)
    }
}

interface IDWriteTextAnalysisSinkImpl {
    fun SetScriptAnalysis(textPosition: UInt, textLength: UInt, scriptAnalysis: COpaquePointer?): Int
    fun SetLineBreakpoints(textPosition: UInt, textLength: UInt, lineBreakpoints: COpaquePointer?): Int
    fun SetBidiLevel(textPosition: UInt, textLength: UInt, explicitLevel: UByte, resolvedLevel: UByte): Int
    fun SetNumberSubstitution(textPosition: UInt, textLength: UInt, numberSubstitution: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5810cd44u, 0xca0u, 0x4701u, 0xb3fabec5182ae4f6uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x5810cd44u, 0xca0u, 0x4701u, 0xb3fabec5182ae4f6uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDWriteTextAnalysisSinkImpl).SetScriptAnalysis(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDWriteTextAnalysisSinkImpl).SetLineBreakpoints(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: UByte, a3: UByte -> implemented(self) { (it as IDWriteTextAnalysisSinkImpl).SetBidiLevel(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDWriteTextAnalysisSinkImpl).SetNumberSubstitution(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIDWriteTextAnalysisSink1_7(self: COpaquePointer?, a0: UInt, a1: UInt, a2: Int, a3: UByte, a4: Int, a5: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Int, Int, Int, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), a2, a3.toInt(), a4, a5)

open class IDWriteTextAnalysisSink1(ptr: COpaquePointer) : IDWriteTextAnalysisSink(ptr) {
    fun SetGlyphOrientation(textPosition: UInt, textLength: UInt, glyphOrientationAngle: Int, adjustedBidiLevel: UByte, isSideways: Int, isRightToLeft: Int): Int = checkHresult(abiIDWriteTextAnalysisSink1_7(ptr, textPosition, textLength, glyphOrientationAngle, adjustedBidiLevel, isSideways, isRightToLeft))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb0d941a0u, 0x85e7u, 0x4d8bu, 0x9fd35ced9934482auL)
    }
}

interface IDWriteTextAnalysisSink1Impl : IDWriteTextAnalysisSinkImpl {
    fun SetGlyphOrientation(textPosition: UInt, textLength: UInt, glyphOrientationAngle: Int, adjustedBidiLevel: UByte, isSideways: Int, isRightToLeft: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb0d941a0u, 0x85e7u, 0x4d8bu, 0x9fd35ced9934482auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb0d941a0u, 0x85e7u, 0x4d8bu, 0x9fd35ced9934482auL), guidOf(0x5810cd44u, 0xca0u, 0x4701u, 0xb3fabec5182ae4f6uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDWriteTextAnalysisSink1Impl).SetScriptAnalysis(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDWriteTextAnalysisSink1Impl).SetLineBreakpoints(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: UByte, a3: UByte -> implemented(self) { (it as IDWriteTextAnalysisSink1Impl).SetBidiLevel(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDWriteTextAnalysisSink1Impl).SetNumberSubstitution(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: Int, a3: UByte, a4: Int, a5: Int -> implemented(self) { (it as IDWriteTextAnalysisSink1Impl).SetGlyphOrientation(a0, a1, a2, a3, a4, a5) } },
            ))
        }
    }
}

private fun abiIDWriteTextAnalysisSource_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIDWriteTextAnalysisSource_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIDWriteTextAnalysisSource_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDWriteTextAnalysisSource_6(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIDWriteTextAnalysisSource_7(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

open class IDWriteTextAnalysisSource(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetTextAtPosition(textPosition: UInt, textString: CPointer<*>?, textLength: CPointer<*>?): Int = checkHresult(abiIDWriteTextAnalysisSource_3(ptr, textPosition, textString, textLength))
    fun GetTextAtPosition(textPosition: UInt, textString: CValuesRef<*>?, textLength: CValuesRef<*>?): Int = memScoped { GetTextAtPosition(textPosition, textString?.getPointer(this), textLength?.getPointer(this)) }
    fun GetTextBeforePosition(textPosition: UInt, textString: CPointer<*>?, textLength: CPointer<*>?): Int = checkHresult(abiIDWriteTextAnalysisSource_4(ptr, textPosition, textString, textLength))
    fun GetTextBeforePosition(textPosition: UInt, textString: CValuesRef<*>?, textLength: CValuesRef<*>?): Int = memScoped { GetTextBeforePosition(textPosition, textString?.getPointer(this), textLength?.getPointer(this)) }
    fun GetParagraphReadingDirection(): Int = abiIDWriteTextAnalysisSource_5(ptr)
    fun GetLocaleName(textPosition: UInt, textLength: CPointer<*>?, localeName: CPointer<*>?): Int = checkHresult(abiIDWriteTextAnalysisSource_6(ptr, textPosition, textLength, localeName))
    fun GetLocaleName(textPosition: UInt, textLength: CValuesRef<*>?, localeName: CValuesRef<*>?): Int = memScoped { GetLocaleName(textPosition, textLength?.getPointer(this), localeName?.getPointer(this)) }
    fun GetNumberSubstitution(textPosition: UInt, textLength: CPointer<*>?, numberSubstitution: CPointer<*>?): Int = checkHresult(abiIDWriteTextAnalysisSource_7(ptr, textPosition, textLength, numberSubstitution))
    fun GetNumberSubstitution(textPosition: UInt, textLength: CValuesRef<*>?, numberSubstitution: CValuesRef<*>?): Int = memScoped { GetNumberSubstitution(textPosition, textLength?.getPointer(this), numberSubstitution?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x688e1a58u, 0x5094u, 0x47c8u, 0xadc8fbcea60ae92buL)
    }
}

interface IDWriteTextAnalysisSourceImpl {
    fun GetTextAtPosition(textPosition: UInt, textString: COpaquePointer?, textLength: COpaquePointer?): Int
    fun GetTextBeforePosition(textPosition: UInt, textString: COpaquePointer?, textLength: COpaquePointer?): Int
    fun GetParagraphReadingDirection(): Int
    fun GetLocaleName(textPosition: UInt, textLength: COpaquePointer?, localeName: COpaquePointer?): Int
    fun GetNumberSubstitution(textPosition: UInt, textLength: COpaquePointer?, numberSubstitution: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x688e1a58u, 0x5094u, 0x47c8u, 0xadc8fbcea60ae92buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x688e1a58u, 0x5094u, 0x47c8u, 0xadc8fbcea60ae92buL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDWriteTextAnalysisSourceImpl).GetTextAtPosition(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDWriteTextAnalysisSourceImpl).GetTextBeforePosition(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteTextAnalysisSourceImpl).GetParagraphReadingDirection() } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDWriteTextAnalysisSourceImpl).GetLocaleName(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDWriteTextAnalysisSourceImpl).GetNumberSubstitution(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIDWriteTextAnalysisSource1_8(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), address(a3))

open class IDWriteTextAnalysisSource1(ptr: COpaquePointer) : IDWriteTextAnalysisSource(ptr) {
    fun GetVerticalGlyphOrientation(textPosition: UInt, textLength: CPointer<*>?, glyphOrientation: CPointer<*>?, bidiLevel: CPointer<*>?): Int = checkHresult(abiIDWriteTextAnalysisSource1_8(ptr, textPosition, textLength, glyphOrientation, bidiLevel))
    fun GetVerticalGlyphOrientation(textPosition: UInt, textLength: CValuesRef<*>?, glyphOrientation: CValuesRef<*>?, bidiLevel: CValuesRef<*>?): Int = memScoped { GetVerticalGlyphOrientation(textPosition, textLength?.getPointer(this), glyphOrientation?.getPointer(this), bidiLevel?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x639cfad8u, 0xfb4u, 0x4b21u, 0xa58a067920120009uL)
    }
}

interface IDWriteTextAnalysisSource1Impl : IDWriteTextAnalysisSourceImpl {
    fun GetVerticalGlyphOrientation(textPosition: UInt, textLength: COpaquePointer?, glyphOrientation: COpaquePointer?, bidiLevel: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x639cfad8u, 0xfb4u, 0x4b21u, 0xa58a067920120009uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x639cfad8u, 0xfb4u, 0x4b21u, 0xa58a067920120009uL), guidOf(0x688e1a58u, 0x5094u, 0x47c8u, 0xadc8fbcea60ae92buL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDWriteTextAnalysisSource1Impl).GetTextAtPosition(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDWriteTextAnalysisSource1Impl).GetTextBeforePosition(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteTextAnalysisSource1Impl).GetParagraphReadingDirection() } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDWriteTextAnalysisSource1Impl).GetLocaleName(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDWriteTextAnalysisSource1Impl).GetNumberSubstitution(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IDWriteTextAnalysisSource1Impl).GetVerticalGlyphOrientation(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIDWriteTextAnalyzer_3(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt, a3: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt(), address(a3))

private fun abiIDWriteTextAnalyzer_4(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt, a3: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt(), address(a3))

private fun abiIDWriteTextAnalyzer_5(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt, a3: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt(), address(a3))

private fun abiIDWriteTextAnalyzer_6(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt(), address(a3))

private fun abiIDWriteTextAnalyzer_7(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: Int, a4: Int, a5: CPointer<*>?, a6: CPointer<*>?, a7: CPointer<*>?, a8: CPointer<*>?, a9: CPointer<*>?, a10: UInt, a11: UInt, a12: CPointer<*>?, a13: CPointer<*>?, a14: CPointer<*>?, a15: CPointer<*>?, a16: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int, Long, Int, Int, Long, Long, Long, Long, Long, Int, Int, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), a3, a4, address(a5), address(a6), address(a7), address(a8), address(a9), a10.toInt(), a11.toInt(), address(a12), address(a13), address(a14), address(a15), address(a16))

private fun abiIDWriteTextAnalyzer_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: UInt, a4: CPointer<*>?, a5: CPointer<*>?, a6: UInt, a7: CPointer<*>?, a8: Float, a9: Int, a10: Int, a11: CPointer<*>?, a12: CPointer<*>?, a13: CPointer<*>?, a14: CPointer<*>?, a15: UInt, a16: CPointer<*>?, a17: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long, Int, Long, Long, Int, Long, Float, Int, Int, Long, Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), a3.toInt(), address(a4), address(a5), a6.toInt(), address(a7), a8, a9, a10, address(a11), address(a12), address(a13), address(a14), a15.toInt(), address(a16), address(a17))

private fun abiIDWriteTextAnalyzer_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: UInt, a4: CPointer<*>?, a5: CPointer<*>?, a6: UInt, a7: CPointer<*>?, a8: Float, a9: Float, a10: CPointer<*>?, a11: Int, a12: Int, a13: Int, a14: CPointer<*>?, a15: CPointer<*>?, a16: CPointer<*>?, a17: CPointer<*>?, a18: UInt, a19: CPointer<*>?, a20: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Long, Int, Long, Long, Int, Long, Float, Float, Long, Int, Int, Int, Long, Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), a3.toInt(), address(a4), address(a5), a6.toInt(), address(a7), a8, a9, address(a10), a11, a12, a13, address(a14), address(a15), address(a16), address(a17), a18.toInt(), address(a19), address(a20))

open class IDWriteTextAnalyzer(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun AnalyzeScript(analysisSource: CPointer<*>?, textPosition: UInt, textLength: UInt, analysisSink: CPointer<*>?): Int = checkHresult(abiIDWriteTextAnalyzer_3(ptr, analysisSource, textPosition, textLength, analysisSink))
    fun AnalyzeScript(analysisSource: CValuesRef<*>?, textPosition: UInt, textLength: UInt, analysisSink: CValuesRef<*>?): Int = memScoped { AnalyzeScript(analysisSource?.getPointer(this), textPosition, textLength, analysisSink?.getPointer(this)) }
    fun AnalyzeBidi(analysisSource: CPointer<*>?, textPosition: UInt, textLength: UInt, analysisSink: CPointer<*>?): Int = checkHresult(abiIDWriteTextAnalyzer_4(ptr, analysisSource, textPosition, textLength, analysisSink))
    fun AnalyzeBidi(analysisSource: CValuesRef<*>?, textPosition: UInt, textLength: UInt, analysisSink: CValuesRef<*>?): Int = memScoped { AnalyzeBidi(analysisSource?.getPointer(this), textPosition, textLength, analysisSink?.getPointer(this)) }
    fun AnalyzeNumberSubstitution(analysisSource: CPointer<*>?, textPosition: UInt, textLength: UInt, analysisSink: CPointer<*>?): Int = checkHresult(abiIDWriteTextAnalyzer_5(ptr, analysisSource, textPosition, textLength, analysisSink))
    fun AnalyzeNumberSubstitution(analysisSource: CValuesRef<*>?, textPosition: UInt, textLength: UInt, analysisSink: CValuesRef<*>?): Int = memScoped { AnalyzeNumberSubstitution(analysisSource?.getPointer(this), textPosition, textLength, analysisSink?.getPointer(this)) }
    fun AnalyzeLineBreakpoints(analysisSource: CPointer<*>?, textPosition: UInt, textLength: UInt, analysisSink: CPointer<*>?): Int = checkHresult(abiIDWriteTextAnalyzer_6(ptr, analysisSource, textPosition, textLength, analysisSink))
    fun AnalyzeLineBreakpoints(analysisSource: CValuesRef<*>?, textPosition: UInt, textLength: UInt, analysisSink: CValuesRef<*>?): Int = memScoped { AnalyzeLineBreakpoints(analysisSource?.getPointer(this), textPosition, textLength, analysisSink?.getPointer(this)) }
    fun GetGlyphs(textString: CPointer<*>?, textLength: UInt, fontFace: CPointer<*>?, isSideways: Int, isRightToLeft: Int, scriptAnalysis: CPointer<*>?, localeName: CPointer<*>?, numberSubstitution: CPointer<*>?, features: CPointer<*>?, featureRangeLengths: CPointer<*>?, featureRanges: UInt, maxGlyphCount: UInt, clusterMap: CPointer<*>?, textProps: CPointer<*>?, glyphIndices: CPointer<*>?, glyphProps: CPointer<*>?, actualGlyphCount: CPointer<*>?): Int = checkHresult(abiIDWriteTextAnalyzer_7(ptr, textString, textLength, fontFace, isSideways, isRightToLeft, scriptAnalysis, localeName, numberSubstitution, features, featureRangeLengths, featureRanges, maxGlyphCount, clusterMap, textProps, glyphIndices, glyphProps, actualGlyphCount))
    fun GetGlyphs(textString: CValuesRef<*>?, textLength: UInt, fontFace: CValuesRef<*>?, isSideways: Int, isRightToLeft: Int, scriptAnalysis: CValuesRef<*>?, localeName: CValuesRef<*>?, numberSubstitution: CValuesRef<*>?, features: CValuesRef<*>?, featureRangeLengths: CValuesRef<*>?, featureRanges: UInt, maxGlyphCount: UInt, clusterMap: CValuesRef<*>?, textProps: CValuesRef<*>?, glyphIndices: CValuesRef<*>?, glyphProps: CValuesRef<*>?, actualGlyphCount: CValuesRef<*>?): Int = memScoped { GetGlyphs(textString?.getPointer(this), textLength, fontFace?.getPointer(this), isSideways, isRightToLeft, scriptAnalysis?.getPointer(this), localeName?.getPointer(this), numberSubstitution?.getPointer(this), features?.getPointer(this), featureRangeLengths?.getPointer(this), featureRanges, maxGlyphCount, clusterMap?.getPointer(this), textProps?.getPointer(this), glyphIndices?.getPointer(this), glyphProps?.getPointer(this), actualGlyphCount?.getPointer(this)) }
    fun GetGlyphPlacements(textString: CPointer<*>?, clusterMap: CPointer<*>?, textProps: CPointer<*>?, textLength: UInt, glyphIndices: CPointer<*>?, glyphProps: CPointer<*>?, glyphCount: UInt, fontFace: CPointer<*>?, fontEmSize: Float, isSideways: Int, isRightToLeft: Int, scriptAnalysis: CPointer<*>?, localeName: CPointer<*>?, features: CPointer<*>?, featureRangeLengths: CPointer<*>?, featureRanges: UInt, glyphAdvances: CPointer<*>?, glyphOffsets: CPointer<*>?): Int = checkHresult(abiIDWriteTextAnalyzer_8(ptr, textString, clusterMap, textProps, textLength, glyphIndices, glyphProps, glyphCount, fontFace, fontEmSize, isSideways, isRightToLeft, scriptAnalysis, localeName, features, featureRangeLengths, featureRanges, glyphAdvances, glyphOffsets))
    fun GetGlyphPlacements(textString: CValuesRef<*>?, clusterMap: CValuesRef<*>?, textProps: CValuesRef<*>?, textLength: UInt, glyphIndices: CValuesRef<*>?, glyphProps: CValuesRef<*>?, glyphCount: UInt, fontFace: CValuesRef<*>?, fontEmSize: Float, isSideways: Int, isRightToLeft: Int, scriptAnalysis: CValuesRef<*>?, localeName: CValuesRef<*>?, features: CValuesRef<*>?, featureRangeLengths: CValuesRef<*>?, featureRanges: UInt, glyphAdvances: CValuesRef<*>?, glyphOffsets: CValuesRef<*>?): Int = memScoped { GetGlyphPlacements(textString?.getPointer(this), clusterMap?.getPointer(this), textProps?.getPointer(this), textLength, glyphIndices?.getPointer(this), glyphProps?.getPointer(this), glyphCount, fontFace?.getPointer(this), fontEmSize, isSideways, isRightToLeft, scriptAnalysis?.getPointer(this), localeName?.getPointer(this), features?.getPointer(this), featureRangeLengths?.getPointer(this), featureRanges, glyphAdvances?.getPointer(this), glyphOffsets?.getPointer(this)) }
    fun GetGdiCompatibleGlyphPlacements(textString: CPointer<*>?, clusterMap: CPointer<*>?, textProps: CPointer<*>?, textLength: UInt, glyphIndices: CPointer<*>?, glyphProps: CPointer<*>?, glyphCount: UInt, fontFace: CPointer<*>?, fontEmSize: Float, pixelsPerDip: Float, transform: CPointer<*>?, useGdiNatural: Int, isSideways: Int, isRightToLeft: Int, scriptAnalysis: CPointer<*>?, localeName: CPointer<*>?, features: CPointer<*>?, featureRangeLengths: CPointer<*>?, featureRanges: UInt, glyphAdvances: CPointer<*>?, glyphOffsets: CPointer<*>?): Int = checkHresult(abiIDWriteTextAnalyzer_9(ptr, textString, clusterMap, textProps, textLength, glyphIndices, glyphProps, glyphCount, fontFace, fontEmSize, pixelsPerDip, transform, useGdiNatural, isSideways, isRightToLeft, scriptAnalysis, localeName, features, featureRangeLengths, featureRanges, glyphAdvances, glyphOffsets))
    fun GetGdiCompatibleGlyphPlacements(textString: CValuesRef<*>?, clusterMap: CValuesRef<*>?, textProps: CValuesRef<*>?, textLength: UInt, glyphIndices: CValuesRef<*>?, glyphProps: CValuesRef<*>?, glyphCount: UInt, fontFace: CValuesRef<*>?, fontEmSize: Float, pixelsPerDip: Float, transform: CValuesRef<*>?, useGdiNatural: Int, isSideways: Int, isRightToLeft: Int, scriptAnalysis: CValuesRef<*>?, localeName: CValuesRef<*>?, features: CValuesRef<*>?, featureRangeLengths: CValuesRef<*>?, featureRanges: UInt, glyphAdvances: CValuesRef<*>?, glyphOffsets: CValuesRef<*>?): Int = memScoped { GetGdiCompatibleGlyphPlacements(textString?.getPointer(this), clusterMap?.getPointer(this), textProps?.getPointer(this), textLength, glyphIndices?.getPointer(this), glyphProps?.getPointer(this), glyphCount, fontFace?.getPointer(this), fontEmSize, pixelsPerDip, transform?.getPointer(this), useGdiNatural, isSideways, isRightToLeft, scriptAnalysis?.getPointer(this), localeName?.getPointer(this), features?.getPointer(this), featureRangeLengths?.getPointer(this), featureRanges, glyphAdvances?.getPointer(this), glyphOffsets?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb7e6163eu, 0x7f46u, 0x43b4u, 0x84b3e4e6249c365duL)
    }
}

interface IDWriteTextAnalyzerImpl {
    fun AnalyzeScript(analysisSource: COpaquePointer?, textPosition: UInt, textLength: UInt, analysisSink: COpaquePointer?): Int
    fun AnalyzeBidi(analysisSource: COpaquePointer?, textPosition: UInt, textLength: UInt, analysisSink: COpaquePointer?): Int
    fun AnalyzeNumberSubstitution(analysisSource: COpaquePointer?, textPosition: UInt, textLength: UInt, analysisSink: COpaquePointer?): Int
    fun AnalyzeLineBreakpoints(analysisSource: COpaquePointer?, textPosition: UInt, textLength: UInt, analysisSink: COpaquePointer?): Int
    fun GetGlyphs(textString: COpaquePointer?, textLength: UInt, fontFace: COpaquePointer?, isSideways: Int, isRightToLeft: Int, scriptAnalysis: COpaquePointer?, localeName: COpaquePointer?, numberSubstitution: COpaquePointer?, features: COpaquePointer?, featureRangeLengths: COpaquePointer?, featureRanges: UInt, maxGlyphCount: UInt, clusterMap: COpaquePointer?, textProps: COpaquePointer?, glyphIndices: COpaquePointer?, glyphProps: COpaquePointer?, actualGlyphCount: COpaquePointer?): Int
    fun GetGlyphPlacements(textString: COpaquePointer?, clusterMap: COpaquePointer?, textProps: COpaquePointer?, textLength: UInt, glyphIndices: COpaquePointer?, glyphProps: COpaquePointer?, glyphCount: UInt, fontFace: COpaquePointer?, fontEmSize: Float, isSideways: Int, isRightToLeft: Int, scriptAnalysis: COpaquePointer?, localeName: COpaquePointer?, features: COpaquePointer?, featureRangeLengths: COpaquePointer?, featureRanges: UInt, glyphAdvances: COpaquePointer?, glyphOffsets: COpaquePointer?): Int
    fun GetGdiCompatibleGlyphPlacements(textString: COpaquePointer?, clusterMap: COpaquePointer?, textProps: COpaquePointer?, textLength: UInt, glyphIndices: COpaquePointer?, glyphProps: COpaquePointer?, glyphCount: UInt, fontFace: COpaquePointer?, fontEmSize: Float, pixelsPerDip: Float, transform: COpaquePointer?, useGdiNatural: Int, isSideways: Int, isRightToLeft: Int, scriptAnalysis: COpaquePointer?, localeName: COpaquePointer?, features: COpaquePointer?, featureRangeLengths: COpaquePointer?, featureRanges: UInt, glyphAdvances: COpaquePointer?, glyphOffsets: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb7e6163eu, 0x7f46u, 0x43b4u, 0x84b3e4e6249c365duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb7e6163eu, 0x7f46u, 0x43b4u, 0x84b3e4e6249c365duL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IDWriteTextAnalyzerImpl).AnalyzeScript(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IDWriteTextAnalyzerImpl).AnalyzeBidi(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IDWriteTextAnalyzerImpl).AnalyzeNumberSubstitution(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IDWriteTextAnalyzerImpl).AnalyzeLineBreakpoints(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: Int, a4: Int, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer?, a8: COpaquePointer?, a9: COpaquePointer?, a10: UInt, a11: UInt, a12: COpaquePointer?, a13: COpaquePointer?, a14: COpaquePointer?, a15: COpaquePointer?, a16: COpaquePointer? -> implemented(self) { (it as IDWriteTextAnalyzerImpl).GetGlyphs(a0, a1, a2, a3, a4, a5, a6, a7, a8, a9, a10, a11, a12, a13, a14, a15, a16) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer?, a5: COpaquePointer?, a6: UInt, a7: COpaquePointer?, a8: Float, a9: Int, a10: Int, a11: COpaquePointer?, a12: COpaquePointer?, a13: COpaquePointer?, a14: COpaquePointer?, a15: UInt, a16: COpaquePointer?, a17: COpaquePointer? -> implemented(self) { (it as IDWriteTextAnalyzerImpl).GetGlyphPlacements(a0, a1, a2, a3, a4, a5, a6, a7, a8, a9, a10, a11, a12, a13, a14, a15, a16, a17) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer?, a5: COpaquePointer?, a6: UInt, a7: COpaquePointer?, a8: Float, a9: Float, a10: COpaquePointer?, a11: Int, a12: Int, a13: Int, a14: COpaquePointer?, a15: COpaquePointer?, a16: COpaquePointer?, a17: COpaquePointer?, a18: UInt, a19: COpaquePointer?, a20: COpaquePointer? -> implemented(self) { (it as IDWriteTextAnalyzerImpl).GetGdiCompatibleGlyphPlacements(a0, a1, a2, a3, a4, a5, a6, a7, a8, a9, a10, a11, a12, a13, a14, a15, a16, a17, a18, a19, a20) } },
            ))
        }
    }
}

private fun abiIDWriteTextAnalyzer1_10(self: COpaquePointer?, a0: Float, a1: Float, a2: Float, a3: UInt, a4: UInt, a5: CPointer<*>?, a6: CPointer<*>?, a7: CPointer<*>?, a8: CPointer<*>?, a9: CPointer<*>?, a10: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Float, Float, Float, Int, Int, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), a0, a1, a2, a3.toInt(), a4.toInt(), address(a5), address(a6), address(a7), address(a8), address(a9), address(a10))

private fun abiIDWriteTextAnalyzer1_11(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: Int, a3: Int, a4: CValue<DWRITE_SCRIPT_ANALYSIS>, a5: CPointer<*>?, a6: CPointer<*>?, a7: CPointer<*>?): Int = memScoped { method(self, 11).toCPointer<CFunction<(Long, Long, Int, Int, Int, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1, a2, a3, byValue(a4.getPointer(this), sizeOf<DWRITE_SCRIPT_ANALYSIS>()), address(a5), address(a6), address(a7)) }

private fun abiIDWriteTextAnalyzer1_12(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt, a3: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt(), address(a3))

private fun abiIDWriteTextAnalyzer1_13(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

private fun abiIDWriteTextAnalyzer1_14(self: COpaquePointer?, a0: CValue<DWRITE_SCRIPT_ANALYSIS>, a1: CPointer<*>?): Int = memScoped { method(self, 14).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<DWRITE_SCRIPT_ANALYSIS>()), address(a1)) }

private fun abiIDWriteTextAnalyzer1_15(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3), address(a4), address(a5))

private fun abiIDWriteTextAnalyzer1_16(self: COpaquePointer?, a0: CPointer<*>?, a1: Float, a2: CValue<DWRITE_SCRIPT_ANALYSIS>, a3: UInt, a4: UInt, a5: CPointer<*>?, a6: CPointer<*>?, a7: CPointer<*>?, a8: CPointer<*>?): Int = memScoped { method(self, 16).toCPointer<CFunction<(Long, Long, Float, Long, Int, Int, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1, byValue(a2.getPointer(this), sizeOf<DWRITE_SCRIPT_ANALYSIS>()), a3.toInt(), a4.toInt(), address(a5), address(a6), address(a7), address(a8)) }

private fun abiIDWriteTextAnalyzer1_17(self: COpaquePointer?, a0: Float, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?, a6: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Float, Int, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), a0, a1.toInt(), address(a2), address(a3), address(a4), address(a5), address(a6))

private fun abiIDWriteTextAnalyzer1_18(self: COpaquePointer?, a0: CPointer<*>?, a1: Float, a2: CValue<DWRITE_SCRIPT_ANALYSIS>, a3: UInt, a4: UInt, a5: UInt, a6: CPointer<*>?, a7: CPointer<*>?, a8: CPointer<*>?, a9: CPointer<*>?, a10: CPointer<*>?, a11: CPointer<*>?, a12: CPointer<*>?, a13: CPointer<*>?, a14: CPointer<*>?, a15: CPointer<*>?, a16: CPointer<*>?): Int = memScoped { method(self, 18).toCPointer<CFunction<(Long, Long, Float, Long, Int, Int, Int, Long, Long, Long, Long, Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1, byValue(a2.getPointer(this), sizeOf<DWRITE_SCRIPT_ANALYSIS>()), a3.toInt(), a4.toInt(), a5.toInt(), address(a6), address(a7), address(a8), address(a9), address(a10), address(a11), address(a12), address(a13), address(a14), address(a15), address(a16)) }

open class IDWriteTextAnalyzer1(ptr: COpaquePointer) : IDWriteTextAnalyzer(ptr) {
    fun ApplyCharacterSpacing(leadingSpacing: Float, trailingSpacing: Float, minimumAdvanceWidth: Float, textLength: UInt, glyphCount: UInt, clusterMap: CPointer<*>?, glyphAdvances: CPointer<*>?, glyphOffsets: CPointer<*>?, glyphProperties: CPointer<*>?, modifiedGlyphAdvances: CPointer<*>?, modifiedGlyphOffsets: CPointer<*>?): Int = checkHresult(abiIDWriteTextAnalyzer1_10(ptr, leadingSpacing, trailingSpacing, minimumAdvanceWidth, textLength, glyphCount, clusterMap, glyphAdvances, glyphOffsets, glyphProperties, modifiedGlyphAdvances, modifiedGlyphOffsets))
    fun ApplyCharacterSpacing(leadingSpacing: Float, trailingSpacing: Float, minimumAdvanceWidth: Float, textLength: UInt, glyphCount: UInt, clusterMap: CValuesRef<*>?, glyphAdvances: CValuesRef<*>?, glyphOffsets: CValuesRef<*>?, glyphProperties: CValuesRef<*>?, modifiedGlyphAdvances: CValuesRef<*>?, modifiedGlyphOffsets: CValuesRef<*>?): Int = memScoped { ApplyCharacterSpacing(leadingSpacing, trailingSpacing, minimumAdvanceWidth, textLength, glyphCount, clusterMap?.getPointer(this), glyphAdvances?.getPointer(this), glyphOffsets?.getPointer(this), glyphProperties?.getPointer(this), modifiedGlyphAdvances?.getPointer(this), modifiedGlyphOffsets?.getPointer(this)) }
    fun GetBaseline(fontFace: CPointer<*>?, baseline: Int, isVertical: Int, isSimulationAllowed: Int, scriptAnalysis: CValue<DWRITE_SCRIPT_ANALYSIS>, localeName: CPointer<*>?, baselineCoordinate: CPointer<*>?, exists: CPointer<*>?): Int = checkHresult(abiIDWriteTextAnalyzer1_11(ptr, fontFace, baseline, isVertical, isSimulationAllowed, scriptAnalysis, localeName, baselineCoordinate, exists))
    fun GetBaseline(fontFace: CValuesRef<*>?, baseline: Int, isVertical: Int, isSimulationAllowed: Int, scriptAnalysis: CValue<DWRITE_SCRIPT_ANALYSIS>, localeName: CValuesRef<*>?, baselineCoordinate: CValuesRef<*>?, exists: CValuesRef<*>?): Int = memScoped { GetBaseline(fontFace?.getPointer(this), baseline, isVertical, isSimulationAllowed, scriptAnalysis, localeName?.getPointer(this), baselineCoordinate?.getPointer(this), exists?.getPointer(this)) }
    fun AnalyzeVerticalGlyphOrientation(analysisSource: CPointer<*>?, textPosition: UInt, textLength: UInt, analysisSink: CPointer<*>?): Int = checkHresult(abiIDWriteTextAnalyzer1_12(ptr, analysisSource, textPosition, textLength, analysisSink))
    fun AnalyzeVerticalGlyphOrientation(analysisSource: CValuesRef<*>?, textPosition: UInt, textLength: UInt, analysisSink: CValuesRef<*>?): Int = memScoped { AnalyzeVerticalGlyphOrientation(analysisSource?.getPointer(this), textPosition, textLength, analysisSink?.getPointer(this)) }
    fun GetGlyphOrientationTransform(glyphOrientationAngle: Int, isSideways: Int, transform: CPointer<*>?): Int = checkHresult(abiIDWriteTextAnalyzer1_13(ptr, glyphOrientationAngle, isSideways, transform))
    fun GetGlyphOrientationTransform(glyphOrientationAngle: Int, isSideways: Int, transform: CValuesRef<*>?): Int = memScoped { GetGlyphOrientationTransform(glyphOrientationAngle, isSideways, transform?.getPointer(this)) }
    fun GetScriptProperties(scriptAnalysis: CValue<DWRITE_SCRIPT_ANALYSIS>, scriptProperties: CPointer<*>?): Int = checkHresult(abiIDWriteTextAnalyzer1_14(ptr, scriptAnalysis, scriptProperties))
    fun GetScriptProperties(scriptAnalysis: CValue<DWRITE_SCRIPT_ANALYSIS>, scriptProperties: CValuesRef<*>?): Int = memScoped { GetScriptProperties(scriptAnalysis, scriptProperties?.getPointer(this)) }
    fun GetTextComplexity(textString: CPointer<*>?, textLength: UInt, fontFace: CPointer<*>?, isTextSimple: CPointer<*>?, textLengthRead: CPointer<*>?, glyphIndices: CPointer<*>?): Int = checkHresult(abiIDWriteTextAnalyzer1_15(ptr, textString, textLength, fontFace, isTextSimple, textLengthRead, glyphIndices))
    fun GetTextComplexity(textString: CValuesRef<*>?, textLength: UInt, fontFace: CValuesRef<*>?, isTextSimple: CValuesRef<*>?, textLengthRead: CValuesRef<*>?, glyphIndices: CValuesRef<*>?): Int = memScoped { GetTextComplexity(textString?.getPointer(this), textLength, fontFace?.getPointer(this), isTextSimple?.getPointer(this), textLengthRead?.getPointer(this), glyphIndices?.getPointer(this)) }
    fun GetJustificationOpportunities(fontFace: CPointer<*>?, fontEmSize: Float, scriptAnalysis: CValue<DWRITE_SCRIPT_ANALYSIS>, textLength: UInt, glyphCount: UInt, textString: CPointer<*>?, clusterMap: CPointer<*>?, glyphProperties: CPointer<*>?, justificationOpportunities: CPointer<*>?): Int = checkHresult(abiIDWriteTextAnalyzer1_16(ptr, fontFace, fontEmSize, scriptAnalysis, textLength, glyphCount, textString, clusterMap, glyphProperties, justificationOpportunities))
    fun GetJustificationOpportunities(fontFace: CValuesRef<*>?, fontEmSize: Float, scriptAnalysis: CValue<DWRITE_SCRIPT_ANALYSIS>, textLength: UInt, glyphCount: UInt, textString: CValuesRef<*>?, clusterMap: CValuesRef<*>?, glyphProperties: CValuesRef<*>?, justificationOpportunities: CValuesRef<*>?): Int = memScoped { GetJustificationOpportunities(fontFace?.getPointer(this), fontEmSize, scriptAnalysis, textLength, glyphCount, textString?.getPointer(this), clusterMap?.getPointer(this), glyphProperties?.getPointer(this), justificationOpportunities?.getPointer(this)) }
    fun JustifyGlyphAdvances(lineWidth: Float, glyphCount: UInt, justificationOpportunities: CPointer<*>?, glyphAdvances: CPointer<*>?, glyphOffsets: CPointer<*>?, justifiedGlyphAdvances: CPointer<*>?, justifiedGlyphOffsets: CPointer<*>?): Int = checkHresult(abiIDWriteTextAnalyzer1_17(ptr, lineWidth, glyphCount, justificationOpportunities, glyphAdvances, glyphOffsets, justifiedGlyphAdvances, justifiedGlyphOffsets))
    fun JustifyGlyphAdvances(lineWidth: Float, glyphCount: UInt, justificationOpportunities: CValuesRef<*>?, glyphAdvances: CValuesRef<*>?, glyphOffsets: CValuesRef<*>?, justifiedGlyphAdvances: CValuesRef<*>?, justifiedGlyphOffsets: CValuesRef<*>?): Int = memScoped { JustifyGlyphAdvances(lineWidth, glyphCount, justificationOpportunities?.getPointer(this), glyphAdvances?.getPointer(this), glyphOffsets?.getPointer(this), justifiedGlyphAdvances?.getPointer(this), justifiedGlyphOffsets?.getPointer(this)) }
    fun GetJustifiedGlyphs(fontFace: CPointer<*>?, fontEmSize: Float, scriptAnalysis: CValue<DWRITE_SCRIPT_ANALYSIS>, textLength: UInt, glyphCount: UInt, maxGlyphCount: UInt, clusterMap: CPointer<*>?, glyphIndices: CPointer<*>?, glyphAdvances: CPointer<*>?, justifiedGlyphAdvances: CPointer<*>?, justifiedGlyphOffsets: CPointer<*>?, glyphProperties: CPointer<*>?, actualGlyphCount: CPointer<*>?, modifiedClusterMap: CPointer<*>?, modifiedGlyphIndices: CPointer<*>?, modifiedGlyphAdvances: CPointer<*>?, modifiedGlyphOffsets: CPointer<*>?): Int = checkHresult(abiIDWriteTextAnalyzer1_18(ptr, fontFace, fontEmSize, scriptAnalysis, textLength, glyphCount, maxGlyphCount, clusterMap, glyphIndices, glyphAdvances, justifiedGlyphAdvances, justifiedGlyphOffsets, glyphProperties, actualGlyphCount, modifiedClusterMap, modifiedGlyphIndices, modifiedGlyphAdvances, modifiedGlyphOffsets))
    fun GetJustifiedGlyphs(fontFace: CValuesRef<*>?, fontEmSize: Float, scriptAnalysis: CValue<DWRITE_SCRIPT_ANALYSIS>, textLength: UInt, glyphCount: UInt, maxGlyphCount: UInt, clusterMap: CValuesRef<*>?, glyphIndices: CValuesRef<*>?, glyphAdvances: CValuesRef<*>?, justifiedGlyphAdvances: CValuesRef<*>?, justifiedGlyphOffsets: CValuesRef<*>?, glyphProperties: CValuesRef<*>?, actualGlyphCount: CValuesRef<*>?, modifiedClusterMap: CValuesRef<*>?, modifiedGlyphIndices: CValuesRef<*>?, modifiedGlyphAdvances: CValuesRef<*>?, modifiedGlyphOffsets: CValuesRef<*>?): Int = memScoped { GetJustifiedGlyphs(fontFace?.getPointer(this), fontEmSize, scriptAnalysis, textLength, glyphCount, maxGlyphCount, clusterMap?.getPointer(this), glyphIndices?.getPointer(this), glyphAdvances?.getPointer(this), justifiedGlyphAdvances?.getPointer(this), justifiedGlyphOffsets?.getPointer(this), glyphProperties?.getPointer(this), actualGlyphCount?.getPointer(this), modifiedClusterMap?.getPointer(this), modifiedGlyphIndices?.getPointer(this), modifiedGlyphAdvances?.getPointer(this), modifiedGlyphOffsets?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x80dad800u, 0xe21fu, 0x4e83u, 0x96cebfcce500db7cuL)
    }
}

interface IDWriteTextAnalyzer1Impl : IDWriteTextAnalyzerImpl {
    fun ApplyCharacterSpacing(leadingSpacing: Float, trailingSpacing: Float, minimumAdvanceWidth: Float, textLength: UInt, glyphCount: UInt, clusterMap: COpaquePointer?, glyphAdvances: COpaquePointer?, glyphOffsets: COpaquePointer?, glyphProperties: COpaquePointer?, modifiedGlyphAdvances: COpaquePointer?, modifiedGlyphOffsets: COpaquePointer?): Int
    fun AnalyzeVerticalGlyphOrientation(analysisSource: COpaquePointer?, textPosition: UInt, textLength: UInt, analysisSink: COpaquePointer?): Int
    fun GetGlyphOrientationTransform(glyphOrientationAngle: Int, isSideways: Int, transform: COpaquePointer?): Int
    fun GetTextComplexity(textString: COpaquePointer?, textLength: UInt, fontFace: COpaquePointer?, isTextSimple: COpaquePointer?, textLengthRead: COpaquePointer?, glyphIndices: COpaquePointer?): Int
    fun JustifyGlyphAdvances(lineWidth: Float, glyphCount: UInt, justificationOpportunities: COpaquePointer?, glyphAdvances: COpaquePointer?, glyphOffsets: COpaquePointer?, justifiedGlyphAdvances: COpaquePointer?, justifiedGlyphOffsets: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x80dad800u, 0xe21fu, 0x4e83u, 0x96cebfcce500db7cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x80dad800u, 0xe21fu, 0x4e83u, 0x96cebfcce500db7cuL), guidOf(0xb7e6163eu, 0x7f46u, 0x43b4u, 0x84b3e4e6249c365duL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IDWriteTextAnalyzer1Impl).AnalyzeScript(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IDWriteTextAnalyzer1Impl).AnalyzeBidi(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IDWriteTextAnalyzer1Impl).AnalyzeNumberSubstitution(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IDWriteTextAnalyzer1Impl).AnalyzeLineBreakpoints(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: Int, a4: Int, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer?, a8: COpaquePointer?, a9: COpaquePointer?, a10: UInt, a11: UInt, a12: COpaquePointer?, a13: COpaquePointer?, a14: COpaquePointer?, a15: COpaquePointer?, a16: COpaquePointer? -> implemented(self) { (it as IDWriteTextAnalyzer1Impl).GetGlyphs(a0, a1, a2, a3, a4, a5, a6, a7, a8, a9, a10, a11, a12, a13, a14, a15, a16) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer?, a5: COpaquePointer?, a6: UInt, a7: COpaquePointer?, a8: Float, a9: Int, a10: Int, a11: COpaquePointer?, a12: COpaquePointer?, a13: COpaquePointer?, a14: COpaquePointer?, a15: UInt, a16: COpaquePointer?, a17: COpaquePointer? -> implemented(self) { (it as IDWriteTextAnalyzer1Impl).GetGlyphPlacements(a0, a1, a2, a3, a4, a5, a6, a7, a8, a9, a10, a11, a12, a13, a14, a15, a16, a17) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer?, a5: COpaquePointer?, a6: UInt, a7: COpaquePointer?, a8: Float, a9: Float, a10: COpaquePointer?, a11: Int, a12: Int, a13: Int, a14: COpaquePointer?, a15: COpaquePointer?, a16: COpaquePointer?, a17: COpaquePointer?, a18: UInt, a19: COpaquePointer?, a20: COpaquePointer? -> implemented(self) { (it as IDWriteTextAnalyzer1Impl).GetGdiCompatibleGlyphPlacements(a0, a1, a2, a3, a4, a5, a6, a7, a8, a9, a10, a11, a12, a13, a14, a15, a16, a17, a18, a19, a20) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: Float, a2: Float, a3: UInt, a4: UInt, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer?, a8: COpaquePointer?, a9: COpaquePointer?, a10: COpaquePointer? -> implemented(self) { (it as IDWriteTextAnalyzer1Impl).ApplyCharacterSpacing(a0, a1, a2, a3, a4, a5, a6, a7, a8, a9, a10) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IDWriteTextAnalyzer1Impl).AnalyzeVerticalGlyphOrientation(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IDWriteTextAnalyzer1Impl).GetGlyphOrientationTransform(a0, a1, a2) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IDWriteTextAnalyzer1Impl).GetTextComplexity(a0, a1, a2, a3, a4, a5) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: Float, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as IDWriteTextAnalyzer1Impl).JustifyGlyphAdvances(a0, a1, a2, a3, a4, a5, a6) } },
                null,
            ))
        }
    }
}

private fun abiIDWriteTextAnalyzer2_19(self: COpaquePointer?, a0: Int, a1: Int, a2: Float, a3: Float, a4: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Int, Int, Float, Float, Long) -> Int>>()!!(address(self), a0, a1, a2, a3, address(a4))

private fun abiIDWriteTextAnalyzer2_20(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<DWRITE_SCRIPT_ANALYSIS>, a2: CPointer<*>?, a3: UInt, a4: CPointer<*>?, a5: CPointer<*>?): Int = memScoped { method(self, 20).toCPointer<CFunction<(Long, Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<DWRITE_SCRIPT_ANALYSIS>()), address(a2), a3.toInt(), address(a4), address(a5)) }

private fun abiIDWriteTextAnalyzer2_21(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<DWRITE_SCRIPT_ANALYSIS>, a2: CPointer<*>?, a3: UInt, a4: UInt, a5: CPointer<*>?, a6: CPointer<*>?): Int = memScoped { method(self, 21).toCPointer<CFunction<(Long, Long, Long, Long, Int, Int, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<DWRITE_SCRIPT_ANALYSIS>()), address(a2), a3.toInt(), a4.toInt(), address(a5), address(a6)) }

open class IDWriteTextAnalyzer2(ptr: COpaquePointer) : IDWriteTextAnalyzer1(ptr) {
    fun GetGlyphOrientationTransform_19(glyphOrientationAngle: Int, isSideways: Int, originX: Float, originY: Float, transform: CPointer<*>?): Int = checkHresult(abiIDWriteTextAnalyzer2_19(ptr, glyphOrientationAngle, isSideways, originX, originY, transform))
    fun GetGlyphOrientationTransform_19(glyphOrientationAngle: Int, isSideways: Int, originX: Float, originY: Float, transform: CValuesRef<*>?): Int = memScoped { GetGlyphOrientationTransform_19(glyphOrientationAngle, isSideways, originX, originY, transform?.getPointer(this)) }
    fun GetTypographicFeatures(fontFace: CPointer<*>?, scriptAnalysis: CValue<DWRITE_SCRIPT_ANALYSIS>, localeName: CPointer<*>?, maxTagCount: UInt, actualTagCount: CPointer<*>?, tags: CPointer<*>?): Int = checkHresult(abiIDWriteTextAnalyzer2_20(ptr, fontFace, scriptAnalysis, localeName, maxTagCount, actualTagCount, tags))
    fun GetTypographicFeatures(fontFace: CValuesRef<*>?, scriptAnalysis: CValue<DWRITE_SCRIPT_ANALYSIS>, localeName: CValuesRef<*>?, maxTagCount: UInt, actualTagCount: CValuesRef<*>?, tags: CValuesRef<*>?): Int = memScoped { GetTypographicFeatures(fontFace?.getPointer(this), scriptAnalysis, localeName?.getPointer(this), maxTagCount, actualTagCount?.getPointer(this), tags?.getPointer(this)) }
    fun CheckTypographicFeature(fontFace: CPointer<*>?, scriptAnalysis: CValue<DWRITE_SCRIPT_ANALYSIS>, localeName: CPointer<*>?, featureTag: UInt, glyphCount: UInt, glyphIndices: CPointer<*>?, featureApplies: CPointer<*>?): Int = checkHresult(abiIDWriteTextAnalyzer2_21(ptr, fontFace, scriptAnalysis, localeName, featureTag, glyphCount, glyphIndices, featureApplies))
    fun CheckTypographicFeature(fontFace: CValuesRef<*>?, scriptAnalysis: CValue<DWRITE_SCRIPT_ANALYSIS>, localeName: CValuesRef<*>?, featureTag: UInt, glyphCount: UInt, glyphIndices: CValuesRef<*>?, featureApplies: CValuesRef<*>?): Int = memScoped { CheckTypographicFeature(fontFace?.getPointer(this), scriptAnalysis, localeName?.getPointer(this), featureTag, glyphCount, glyphIndices?.getPointer(this), featureApplies?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x553a9ff3u, 0x5693u, 0x4df7u, 0xb52b74806f7f2eb9uL)
    }
}

interface IDWriteTextAnalyzer2Impl : IDWriteTextAnalyzer1Impl {
    fun GetGlyphOrientationTransform_19(glyphOrientationAngle: Int, isSideways: Int, originX: Float, originY: Float, transform: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x553a9ff3u, 0x5693u, 0x4df7u, 0xb52b74806f7f2eb9uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x553a9ff3u, 0x5693u, 0x4df7u, 0xb52b74806f7f2eb9uL), guidOf(0x80dad800u, 0xe21fu, 0x4e83u, 0x96cebfcce500db7cuL), guidOf(0xb7e6163eu, 0x7f46u, 0x43b4u, 0x84b3e4e6249c365duL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IDWriteTextAnalyzer2Impl).AnalyzeScript(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IDWriteTextAnalyzer2Impl).AnalyzeBidi(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IDWriteTextAnalyzer2Impl).AnalyzeNumberSubstitution(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IDWriteTextAnalyzer2Impl).AnalyzeLineBreakpoints(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: Int, a4: Int, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer?, a8: COpaquePointer?, a9: COpaquePointer?, a10: UInt, a11: UInt, a12: COpaquePointer?, a13: COpaquePointer?, a14: COpaquePointer?, a15: COpaquePointer?, a16: COpaquePointer? -> implemented(self) { (it as IDWriteTextAnalyzer2Impl).GetGlyphs(a0, a1, a2, a3, a4, a5, a6, a7, a8, a9, a10, a11, a12, a13, a14, a15, a16) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer?, a5: COpaquePointer?, a6: UInt, a7: COpaquePointer?, a8: Float, a9: Int, a10: Int, a11: COpaquePointer?, a12: COpaquePointer?, a13: COpaquePointer?, a14: COpaquePointer?, a15: UInt, a16: COpaquePointer?, a17: COpaquePointer? -> implemented(self) { (it as IDWriteTextAnalyzer2Impl).GetGlyphPlacements(a0, a1, a2, a3, a4, a5, a6, a7, a8, a9, a10, a11, a12, a13, a14, a15, a16, a17) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer?, a5: COpaquePointer?, a6: UInt, a7: COpaquePointer?, a8: Float, a9: Float, a10: COpaquePointer?, a11: Int, a12: Int, a13: Int, a14: COpaquePointer?, a15: COpaquePointer?, a16: COpaquePointer?, a17: COpaquePointer?, a18: UInt, a19: COpaquePointer?, a20: COpaquePointer? -> implemented(self) { (it as IDWriteTextAnalyzer2Impl).GetGdiCompatibleGlyphPlacements(a0, a1, a2, a3, a4, a5, a6, a7, a8, a9, a10, a11, a12, a13, a14, a15, a16, a17, a18, a19, a20) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: Float, a2: Float, a3: UInt, a4: UInt, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer?, a8: COpaquePointer?, a9: COpaquePointer?, a10: COpaquePointer? -> implemented(self) { (it as IDWriteTextAnalyzer2Impl).ApplyCharacterSpacing(a0, a1, a2, a3, a4, a5, a6, a7, a8, a9, a10) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IDWriteTextAnalyzer2Impl).AnalyzeVerticalGlyphOrientation(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IDWriteTextAnalyzer2Impl).GetGlyphOrientationTransform(a0, a1, a2) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IDWriteTextAnalyzer2Impl).GetTextComplexity(a0, a1, a2, a3, a4, a5) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: Float, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as IDWriteTextAnalyzer2Impl).JustifyGlyphAdvances(a0, a1, a2, a3, a4, a5, a6) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: Float, a3: Float, a4: COpaquePointer? -> implemented(self) { (it as IDWriteTextAnalyzer2Impl).GetGlyphOrientationTransform_19(a0, a1, a2, a3, a4) } },
                null,
                null,
            ))
        }
    }
}

private fun abiIDWriteTextFormat_3(self: COpaquePointer?, a0: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIDWriteTextFormat_4(self: COpaquePointer?, a0: Int): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIDWriteTextFormat_5(self: COpaquePointer?, a0: Int): Int = method(self, 5).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIDWriteTextFormat_6(self: COpaquePointer?, a0: Int): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIDWriteTextFormat_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIDWriteTextFormat_8(self: COpaquePointer?, a0: Float): Int = method(self, 8).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiIDWriteTextFormat_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIDWriteTextFormat_10(self: COpaquePointer?, a0: Int, a1: Float, a2: Float): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Float, Float) -> Int>>()!!(address(self), a0, a1, a2)

private fun abiIDWriteTextFormat_11(self: COpaquePointer?): Int = method(self, 11).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDWriteTextFormat_12(self: COpaquePointer?): Int = method(self, 12).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDWriteTextFormat_13(self: COpaquePointer?): Int = method(self, 13).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDWriteTextFormat_14(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDWriteTextFormat_15(self: COpaquePointer?): Int = method(self, 15).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDWriteTextFormat_16(self: COpaquePointer?): Float = method(self, 16).toCPointer<CFunction<(Long) -> Float>>()!!(address(self))

private fun abiIDWriteTextFormat_17(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIDWriteTextFormat_18(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIDWriteTextFormat_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDWriteTextFormat_20(self: COpaquePointer?): UInt = method(self, 20).toCPointer<CFunction<(Long) -> Int>>()!!(address(self)).toUInt()

private fun abiIDWriteTextFormat_21(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 21).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIDWriteTextFormat_22(self: COpaquePointer?): Int = method(self, 22).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDWriteTextFormat_23(self: COpaquePointer?): Int = method(self, 23).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDWriteTextFormat_24(self: COpaquePointer?): Int = method(self, 24).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDWriteTextFormat_25(self: COpaquePointer?): Float = method(self, 25).toCPointer<CFunction<(Long) -> Float>>()!!(address(self))

private fun abiIDWriteTextFormat_26(self: COpaquePointer?): UInt = method(self, 26).toCPointer<CFunction<(Long) -> Int>>()!!(address(self)).toUInt()

private fun abiIDWriteTextFormat_27(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 27).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

open class IDWriteTextFormat(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetTextAlignment(textAlignment: Int): Int = checkHresult(abiIDWriteTextFormat_3(ptr, textAlignment))
    fun SetParagraphAlignment(paragraphAlignment: Int): Int = checkHresult(abiIDWriteTextFormat_4(ptr, paragraphAlignment))
    fun SetWordWrapping(wordWrapping: Int): Int = checkHresult(abiIDWriteTextFormat_5(ptr, wordWrapping))
    fun SetReadingDirection(readingDirection: Int): Int = checkHresult(abiIDWriteTextFormat_6(ptr, readingDirection))
    fun SetFlowDirection(flowDirection: Int): Int = checkHresult(abiIDWriteTextFormat_7(ptr, flowDirection))
    fun SetIncrementalTabStop(incrementalTabStop: Float): Int = checkHresult(abiIDWriteTextFormat_8(ptr, incrementalTabStop))
    fun SetTrimming(trimmingOptions: CPointer<*>?, trimmingSign: CPointer<*>?): Int = checkHresult(abiIDWriteTextFormat_9(ptr, trimmingOptions, trimmingSign))
    fun SetTrimming(trimmingOptions: CValuesRef<*>?, trimmingSign: CValuesRef<*>?): Int = memScoped { SetTrimming(trimmingOptions?.getPointer(this), trimmingSign?.getPointer(this)) }
    fun SetLineSpacing(lineSpacingMethod: Int, lineSpacing: Float, baseline: Float): Int = checkHresult(abiIDWriteTextFormat_10(ptr, lineSpacingMethod, lineSpacing, baseline))
    fun GetTextAlignment(): Int = abiIDWriteTextFormat_11(ptr)
    fun GetParagraphAlignment(): Int = abiIDWriteTextFormat_12(ptr)
    fun GetWordWrapping(): Int = abiIDWriteTextFormat_13(ptr)
    fun GetReadingDirection(): Int = abiIDWriteTextFormat_14(ptr)
    fun GetFlowDirection(): Int = abiIDWriteTextFormat_15(ptr)
    fun GetIncrementalTabStop(): Float = abiIDWriteTextFormat_16(ptr)
    fun GetTrimming(trimmingOptions: CPointer<*>?, trimmingSign: CPointer<*>?): Int = checkHresult(abiIDWriteTextFormat_17(ptr, trimmingOptions, trimmingSign))
    fun GetTrimming(trimmingOptions: CValuesRef<*>?, trimmingSign: CValuesRef<*>?): Int = memScoped { GetTrimming(trimmingOptions?.getPointer(this), trimmingSign?.getPointer(this)) }
    fun GetLineSpacing(lineSpacingMethod: CPointer<*>?, lineSpacing: CPointer<*>?, baseline: CPointer<*>?): Int = checkHresult(abiIDWriteTextFormat_18(ptr, lineSpacingMethod, lineSpacing, baseline))
    fun GetLineSpacing(lineSpacingMethod: CValuesRef<*>?, lineSpacing: CValuesRef<*>?, baseline: CValuesRef<*>?): Int = memScoped { GetLineSpacing(lineSpacingMethod?.getPointer(this), lineSpacing?.getPointer(this), baseline?.getPointer(this)) }
    fun GetFontCollection(fontCollection: CPointer<*>?): Int = checkHresult(abiIDWriteTextFormat_19(ptr, fontCollection))
    fun GetFontCollection(fontCollection: CValuesRef<*>?): Int = memScoped { GetFontCollection(fontCollection?.getPointer(this)) }
    fun GetFontFamilyNameLength(): UInt = abiIDWriteTextFormat_20(ptr)
    fun GetFontFamilyName(fontFamilyName: CPointer<*>?, nameSize: UInt): Int = checkHresult(abiIDWriteTextFormat_21(ptr, fontFamilyName, nameSize))
    fun GetFontFamilyName(fontFamilyName: CValuesRef<*>?, nameSize: UInt): Int = memScoped { GetFontFamilyName(fontFamilyName?.getPointer(this), nameSize) }
    fun GetFontWeight(): Int = abiIDWriteTextFormat_22(ptr)
    fun GetFontStyle(): Int = abiIDWriteTextFormat_23(ptr)
    fun GetFontStretch(): Int = abiIDWriteTextFormat_24(ptr)
    fun GetFontSize(): Float = abiIDWriteTextFormat_25(ptr)
    fun GetLocaleNameLength(): UInt = abiIDWriteTextFormat_26(ptr)
    fun GetLocaleName(localeName: CPointer<*>?, nameSize: UInt): Int = checkHresult(abiIDWriteTextFormat_27(ptr, localeName, nameSize))
    fun GetLocaleName(localeName: CValuesRef<*>?, nameSize: UInt): Int = memScoped { GetLocaleName(localeName?.getPointer(this), nameSize) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9c906818u, 0x31d7u, 0x4fd3u, 0xa1517c5e225db55auL)
    }
}

interface IDWriteTextFormatImpl {
    fun SetTextAlignment(textAlignment: Int): Int
    fun SetParagraphAlignment(paragraphAlignment: Int): Int
    fun SetWordWrapping(wordWrapping: Int): Int
    fun SetReadingDirection(readingDirection: Int): Int
    fun SetFlowDirection(flowDirection: Int): Int
    fun SetIncrementalTabStop(incrementalTabStop: Float): Int
    fun SetTrimming(trimmingOptions: COpaquePointer?, trimmingSign: COpaquePointer?): Int
    fun SetLineSpacing(lineSpacingMethod: Int, lineSpacing: Float, baseline: Float): Int
    fun GetTextAlignment(): Int
    fun GetParagraphAlignment(): Int
    fun GetWordWrapping(): Int
    fun GetReadingDirection(): Int
    fun GetFlowDirection(): Int
    fun GetTrimming(trimmingOptions: COpaquePointer?, trimmingSign: COpaquePointer?): Int
    fun GetLineSpacing(lineSpacingMethod: COpaquePointer?, lineSpacing: COpaquePointer?, baseline: COpaquePointer?): Int
    fun GetFontCollection(fontCollection: COpaquePointer?): Int
    fun GetFontFamilyName(fontFamilyName: COpaquePointer?, nameSize: UInt): Int
    fun GetFontWeight(): Int
    fun GetFontStyle(): Int
    fun GetFontStretch(): Int
    fun GetLocaleName(localeName: COpaquePointer?, nameSize: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9c906818u, 0x31d7u, 0x4fd3u, 0xa1517c5e225db55auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x9c906818u, 0x31d7u, 0x4fd3u, 0xa1517c5e225db55auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDWriteTextFormatImpl).SetTextAlignment(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDWriteTextFormatImpl).SetParagraphAlignment(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDWriteTextFormatImpl).SetWordWrapping(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDWriteTextFormatImpl).SetReadingDirection(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDWriteTextFormatImpl).SetFlowDirection(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as IDWriteTextFormatImpl).SetIncrementalTabStop(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDWriteTextFormatImpl).SetTrimming(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Float, a2: Float -> implemented(self) { (it as IDWriteTextFormatImpl).SetLineSpacing(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteTextFormatImpl).GetTextAlignment() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteTextFormatImpl).GetParagraphAlignment() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteTextFormatImpl).GetWordWrapping() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteTextFormatImpl).GetReadingDirection() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteTextFormatImpl).GetFlowDirection() } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDWriteTextFormatImpl).GetTrimming(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDWriteTextFormatImpl).GetLineSpacing(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteTextFormatImpl).GetFontCollection(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IDWriteTextFormatImpl).GetFontFamilyName(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteTextFormatImpl).GetFontWeight() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteTextFormatImpl).GetFontStyle() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteTextFormatImpl).GetFontStretch() } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IDWriteTextFormatImpl).GetLocaleName(a0, a1) } },
            ))
        }
    }
}

private fun abiIDWriteTextFormat1_28(self: COpaquePointer?, a0: Int): Int = method(self, 28).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIDWriteTextFormat1_29(self: COpaquePointer?): Int = method(self, 29).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDWriteTextFormat1_30(self: COpaquePointer?, a0: Int): Int = method(self, 30).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIDWriteTextFormat1_31(self: COpaquePointer?): Int = method(self, 31).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDWriteTextFormat1_32(self: COpaquePointer?, a0: Int): Int = method(self, 32).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIDWriteTextFormat1_33(self: COpaquePointer?): Int = method(self, 33).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDWriteTextFormat1_34(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 34).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDWriteTextFormat1_35(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 35).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IDWriteTextFormat1(ptr: COpaquePointer) : IDWriteTextFormat(ptr) {
    fun SetVerticalGlyphOrientation(glyphOrientation: Int): Int = checkHresult(abiIDWriteTextFormat1_28(ptr, glyphOrientation))
    fun GetVerticalGlyphOrientation(): Int = abiIDWriteTextFormat1_29(ptr)
    fun SetLastLineWrapping(isLastLineWrappingEnabled: Int): Int = checkHresult(abiIDWriteTextFormat1_30(ptr, isLastLineWrappingEnabled))
    fun GetLastLineWrapping(): Int = abiIDWriteTextFormat1_31(ptr)
    fun SetOpticalAlignment(opticalAlignment: Int): Int = checkHresult(abiIDWriteTextFormat1_32(ptr, opticalAlignment))
    fun GetOpticalAlignment(): Int = abiIDWriteTextFormat1_33(ptr)
    fun SetFontFallback(fontFallback: CPointer<*>?): Int = checkHresult(abiIDWriteTextFormat1_34(ptr, fontFallback))
    fun SetFontFallback(fontFallback: CValuesRef<*>?): Int = memScoped { SetFontFallback(fontFallback?.getPointer(this)) }
    fun GetFontFallback(fontFallback: CPointer<*>?): Int = checkHresult(abiIDWriteTextFormat1_35(ptr, fontFallback))
    fun GetFontFallback(fontFallback: CValuesRef<*>?): Int = memScoped { GetFontFallback(fontFallback?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5f174b49u, 0xd8bu, 0x4cfbu, 0x8bcaf1cce9d06c67uL)
    }
}

interface IDWriteTextFormat1Impl : IDWriteTextFormatImpl {
    fun SetVerticalGlyphOrientation(glyphOrientation: Int): Int
    fun GetVerticalGlyphOrientation(): Int
    fun SetLastLineWrapping(isLastLineWrappingEnabled: Int): Int
    fun GetLastLineWrapping(): Int
    fun SetOpticalAlignment(opticalAlignment: Int): Int
    fun GetOpticalAlignment(): Int
    fun SetFontFallback(fontFallback: COpaquePointer?): Int
    fun GetFontFallback(fontFallback: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5f174b49u, 0xd8bu, 0x4cfbu, 0x8bcaf1cce9d06c67uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x5f174b49u, 0xd8bu, 0x4cfbu, 0x8bcaf1cce9d06c67uL), guidOf(0x9c906818u, 0x31d7u, 0x4fd3u, 0xa1517c5e225db55auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDWriteTextFormat1Impl).SetTextAlignment(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDWriteTextFormat1Impl).SetParagraphAlignment(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDWriteTextFormat1Impl).SetWordWrapping(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDWriteTextFormat1Impl).SetReadingDirection(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDWriteTextFormat1Impl).SetFlowDirection(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as IDWriteTextFormat1Impl).SetIncrementalTabStop(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDWriteTextFormat1Impl).SetTrimming(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Float, a2: Float -> implemented(self) { (it as IDWriteTextFormat1Impl).SetLineSpacing(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteTextFormat1Impl).GetTextAlignment() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteTextFormat1Impl).GetParagraphAlignment() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteTextFormat1Impl).GetWordWrapping() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteTextFormat1Impl).GetReadingDirection() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteTextFormat1Impl).GetFlowDirection() } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDWriteTextFormat1Impl).GetTrimming(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDWriteTextFormat1Impl).GetLineSpacing(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteTextFormat1Impl).GetFontCollection(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IDWriteTextFormat1Impl).GetFontFamilyName(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteTextFormat1Impl).GetFontWeight() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteTextFormat1Impl).GetFontStyle() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteTextFormat1Impl).GetFontStretch() } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IDWriteTextFormat1Impl).GetLocaleName(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDWriteTextFormat1Impl).SetVerticalGlyphOrientation(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteTextFormat1Impl).GetVerticalGlyphOrientation() } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDWriteTextFormat1Impl).SetLastLineWrapping(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteTextFormat1Impl).GetLastLineWrapping() } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDWriteTextFormat1Impl).SetOpticalAlignment(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteTextFormat1Impl).GetOpticalAlignment() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteTextFormat1Impl).SetFontFallback(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteTextFormat1Impl).GetFontFallback(a0) } },
            ))
        }
    }
}

private fun abiIDWriteTextFormat2_36(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 36).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDWriteTextFormat2_37(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 37).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IDWriteTextFormat2(ptr: COpaquePointer) : IDWriteTextFormat1(ptr) {
    fun SetLineSpacing_36(lineSpacingOptions: CPointer<*>?): Int = checkHresult(abiIDWriteTextFormat2_36(ptr, lineSpacingOptions))
    fun SetLineSpacing_36(lineSpacingOptions: CValuesRef<*>?): Int = memScoped { SetLineSpacing_36(lineSpacingOptions?.getPointer(this)) }
    fun GetLineSpacing_37(lineSpacingOptions: CPointer<*>?): Int = checkHresult(abiIDWriteTextFormat2_37(ptr, lineSpacingOptions))
    fun GetLineSpacing_37(lineSpacingOptions: CValuesRef<*>?): Int = memScoped { GetLineSpacing_37(lineSpacingOptions?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf67e0eddu, 0x9e3du, 0x4eccu, 0x8c324183253dfe70uL)
    }
}

interface IDWriteTextFormat2Impl : IDWriteTextFormat1Impl {
    fun SetLineSpacing_36(lineSpacingOptions: COpaquePointer?): Int
    fun GetLineSpacing_37(lineSpacingOptions: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf67e0eddu, 0x9e3du, 0x4eccu, 0x8c324183253dfe70uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf67e0eddu, 0x9e3du, 0x4eccu, 0x8c324183253dfe70uL), guidOf(0x5f174b49u, 0xd8bu, 0x4cfbu, 0x8bcaf1cce9d06c67uL), guidOf(0x9c906818u, 0x31d7u, 0x4fd3u, 0xa1517c5e225db55auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDWriteTextFormat2Impl).SetTextAlignment(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDWriteTextFormat2Impl).SetParagraphAlignment(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDWriteTextFormat2Impl).SetWordWrapping(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDWriteTextFormat2Impl).SetReadingDirection(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDWriteTextFormat2Impl).SetFlowDirection(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as IDWriteTextFormat2Impl).SetIncrementalTabStop(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDWriteTextFormat2Impl).SetTrimming(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Float, a2: Float -> implemented(self) { (it as IDWriteTextFormat2Impl).SetLineSpacing(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteTextFormat2Impl).GetTextAlignment() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteTextFormat2Impl).GetParagraphAlignment() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteTextFormat2Impl).GetWordWrapping() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteTextFormat2Impl).GetReadingDirection() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteTextFormat2Impl).GetFlowDirection() } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDWriteTextFormat2Impl).GetTrimming(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDWriteTextFormat2Impl).GetLineSpacing(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteTextFormat2Impl).GetFontCollection(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IDWriteTextFormat2Impl).GetFontFamilyName(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteTextFormat2Impl).GetFontWeight() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteTextFormat2Impl).GetFontStyle() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteTextFormat2Impl).GetFontStretch() } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IDWriteTextFormat2Impl).GetLocaleName(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDWriteTextFormat2Impl).SetVerticalGlyphOrientation(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteTextFormat2Impl).GetVerticalGlyphOrientation() } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDWriteTextFormat2Impl).SetLastLineWrapping(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteTextFormat2Impl).GetLastLineWrapping() } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDWriteTextFormat2Impl).SetOpticalAlignment(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteTextFormat2Impl).GetOpticalAlignment() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteTextFormat2Impl).SetFontFallback(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteTextFormat2Impl).GetFontFallback(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteTextFormat2Impl).SetLineSpacing_36(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteTextFormat2Impl).GetLineSpacing_37(a0) } },
            ))
        }
    }
}

private fun abiIDWriteTextFormat3_38(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 38).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIDWriteTextFormat3_39(self: COpaquePointer?): UInt = method(self, 39).toCPointer<CFunction<(Long) -> Int>>()!!(address(self)).toUInt()

private fun abiIDWriteTextFormat3_40(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 40).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIDWriteTextFormat3_41(self: COpaquePointer?): Int = method(self, 41).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDWriteTextFormat3_42(self: COpaquePointer?, a0: Int): Int = method(self, 42).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class IDWriteTextFormat3(ptr: COpaquePointer) : IDWriteTextFormat2(ptr) {
    fun SetFontAxisValues(fontAxisValues: CPointer<*>?, fontAxisValueCount: UInt): Int = checkHresult(abiIDWriteTextFormat3_38(ptr, fontAxisValues, fontAxisValueCount))
    fun SetFontAxisValues(fontAxisValues: CValuesRef<*>?, fontAxisValueCount: UInt): Int = memScoped { SetFontAxisValues(fontAxisValues?.getPointer(this), fontAxisValueCount) }
    fun GetFontAxisValueCount(): UInt = abiIDWriteTextFormat3_39(ptr)
    fun GetFontAxisValues(fontAxisValues: CPointer<*>?, fontAxisValueCount: UInt): Int = checkHresult(abiIDWriteTextFormat3_40(ptr, fontAxisValues, fontAxisValueCount))
    fun GetFontAxisValues(fontAxisValues: CValuesRef<*>?, fontAxisValueCount: UInt): Int = memScoped { GetFontAxisValues(fontAxisValues?.getPointer(this), fontAxisValueCount) }
    fun GetAutomaticFontAxes(): Int = abiIDWriteTextFormat3_41(ptr)
    fun SetAutomaticFontAxes(automaticFontAxes: Int): Int = checkHresult(abiIDWriteTextFormat3_42(ptr, automaticFontAxes))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6d3b5641u, 0xe550u, 0x430du, 0xa85bb7bf48a93427uL)
    }
}

interface IDWriteTextFormat3Impl : IDWriteTextFormat2Impl {
    fun SetFontAxisValues(fontAxisValues: COpaquePointer?, fontAxisValueCount: UInt): Int
    fun GetFontAxisValues(fontAxisValues: COpaquePointer?, fontAxisValueCount: UInt): Int
    fun GetAutomaticFontAxes(): Int
    fun SetAutomaticFontAxes(automaticFontAxes: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6d3b5641u, 0xe550u, 0x430du, 0xa85bb7bf48a93427uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x6d3b5641u, 0xe550u, 0x430du, 0xa85bb7bf48a93427uL), guidOf(0xf67e0eddu, 0x9e3du, 0x4eccu, 0x8c324183253dfe70uL), guidOf(0x5f174b49u, 0xd8bu, 0x4cfbu, 0x8bcaf1cce9d06c67uL), guidOf(0x9c906818u, 0x31d7u, 0x4fd3u, 0xa1517c5e225db55auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDWriteTextFormat3Impl).SetTextAlignment(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDWriteTextFormat3Impl).SetParagraphAlignment(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDWriteTextFormat3Impl).SetWordWrapping(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDWriteTextFormat3Impl).SetReadingDirection(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDWriteTextFormat3Impl).SetFlowDirection(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as IDWriteTextFormat3Impl).SetIncrementalTabStop(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDWriteTextFormat3Impl).SetTrimming(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Float, a2: Float -> implemented(self) { (it as IDWriteTextFormat3Impl).SetLineSpacing(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteTextFormat3Impl).GetTextAlignment() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteTextFormat3Impl).GetParagraphAlignment() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteTextFormat3Impl).GetWordWrapping() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteTextFormat3Impl).GetReadingDirection() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteTextFormat3Impl).GetFlowDirection() } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDWriteTextFormat3Impl).GetTrimming(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDWriteTextFormat3Impl).GetLineSpacing(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteTextFormat3Impl).GetFontCollection(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IDWriteTextFormat3Impl).GetFontFamilyName(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteTextFormat3Impl).GetFontWeight() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteTextFormat3Impl).GetFontStyle() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteTextFormat3Impl).GetFontStretch() } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IDWriteTextFormat3Impl).GetLocaleName(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDWriteTextFormat3Impl).SetVerticalGlyphOrientation(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteTextFormat3Impl).GetVerticalGlyphOrientation() } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDWriteTextFormat3Impl).SetLastLineWrapping(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteTextFormat3Impl).GetLastLineWrapping() } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDWriteTextFormat3Impl).SetOpticalAlignment(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteTextFormat3Impl).GetOpticalAlignment() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteTextFormat3Impl).SetFontFallback(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteTextFormat3Impl).GetFontFallback(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteTextFormat3Impl).SetLineSpacing_36(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteTextFormat3Impl).GetLineSpacing_37(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IDWriteTextFormat3Impl).SetFontAxisValues(a0, a1) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IDWriteTextFormat3Impl).GetFontAxisValues(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteTextFormat3Impl).GetAutomaticFontAxes() } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDWriteTextFormat3Impl).SetAutomaticFontAxes(a0) } },
            ))
        }
    }
}

private fun abiIDWriteTextLayout_28(self: COpaquePointer?, a0: Float): Int = method(self, 28).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiIDWriteTextLayout_29(self: COpaquePointer?, a0: Float): Int = method(self, 29).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiIDWriteTextLayout_30(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<DWRITE_TEXT_RANGE>): Int = memScoped { method(self, 30).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<DWRITE_TEXT_RANGE>())) }

private fun abiIDWriteTextLayout_31(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<DWRITE_TEXT_RANGE>): Int = memScoped { method(self, 31).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<DWRITE_TEXT_RANGE>())) }

private fun abiIDWriteTextLayout_32(self: COpaquePointer?, a0: Int, a1: CValue<DWRITE_TEXT_RANGE>): Int = memScoped { method(self, 32).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, byValue(a1.getPointer(this), sizeOf<DWRITE_TEXT_RANGE>())) }

private fun abiIDWriteTextLayout_33(self: COpaquePointer?, a0: Int, a1: CValue<DWRITE_TEXT_RANGE>): Int = memScoped { method(self, 33).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, byValue(a1.getPointer(this), sizeOf<DWRITE_TEXT_RANGE>())) }

private fun abiIDWriteTextLayout_34(self: COpaquePointer?, a0: Int, a1: CValue<DWRITE_TEXT_RANGE>): Int = memScoped { method(self, 34).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, byValue(a1.getPointer(this), sizeOf<DWRITE_TEXT_RANGE>())) }

private fun abiIDWriteTextLayout_35(self: COpaquePointer?, a0: Float, a1: CValue<DWRITE_TEXT_RANGE>): Int = memScoped { method(self, 35).toCPointer<CFunction<(Long, Float, Long) -> Int>>()!!(address(self), a0, byValue(a1.getPointer(this), sizeOf<DWRITE_TEXT_RANGE>())) }

private fun abiIDWriteTextLayout_36(self: COpaquePointer?, a0: Int, a1: CValue<DWRITE_TEXT_RANGE>): Int = memScoped { method(self, 36).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, byValue(a1.getPointer(this), sizeOf<DWRITE_TEXT_RANGE>())) }

private fun abiIDWriteTextLayout_37(self: COpaquePointer?, a0: Int, a1: CValue<DWRITE_TEXT_RANGE>): Int = memScoped { method(self, 37).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, byValue(a1.getPointer(this), sizeOf<DWRITE_TEXT_RANGE>())) }

private fun abiIDWriteTextLayout_38(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<DWRITE_TEXT_RANGE>): Int = memScoped { method(self, 38).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<DWRITE_TEXT_RANGE>())) }

private fun abiIDWriteTextLayout_39(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<DWRITE_TEXT_RANGE>): Int = memScoped { method(self, 39).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<DWRITE_TEXT_RANGE>())) }

private fun abiIDWriteTextLayout_40(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<DWRITE_TEXT_RANGE>): Int = memScoped { method(self, 40).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<DWRITE_TEXT_RANGE>())) }

private fun abiIDWriteTextLayout_41(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<DWRITE_TEXT_RANGE>): Int = memScoped { method(self, 41).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<DWRITE_TEXT_RANGE>())) }

private fun abiIDWriteTextLayout_42(self: COpaquePointer?): Float = method(self, 42).toCPointer<CFunction<(Long) -> Float>>()!!(address(self))

private fun abiIDWriteTextLayout_43(self: COpaquePointer?): Float = method(self, 43).toCPointer<CFunction<(Long) -> Float>>()!!(address(self))

private fun abiIDWriteTextLayout_44(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 44).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIDWriteTextLayout_45(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 45).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIDWriteTextLayout_46(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?): Int = method(self, 46).toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2.toInt(), address(a3))

private fun abiIDWriteTextLayout_47(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 47).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIDWriteTextLayout_48(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 48).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIDWriteTextLayout_49(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 49).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIDWriteTextLayout_50(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 50).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIDWriteTextLayout_51(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 51).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIDWriteTextLayout_52(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 52).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIDWriteTextLayout_53(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 53).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIDWriteTextLayout_54(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 54).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIDWriteTextLayout_55(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 55).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIDWriteTextLayout_56(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 56).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIDWriteTextLayout_57(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?): Int = method(self, 57).toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2.toInt(), address(a3))

private fun abiIDWriteTextLayout_58(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Float, a3: Float): Int = method(self, 58).toCPointer<CFunction<(Long, Long, Long, Float, Float) -> Int>>()!!(address(self), address(a0), address(a1), a2, a3)

private fun abiIDWriteTextLayout_59(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 59).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiIDWriteTextLayout_60(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 60).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDWriteTextLayout_61(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 61).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDWriteTextLayout_62(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 62).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiIDWriteTextLayout_63(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 63).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDWriteTextLayout_64(self: COpaquePointer?, a0: Float, a1: Float, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 64).toCPointer<CFunction<(Long, Float, Float, Long, Long, Long) -> Int>>()!!(address(self), a0, a1, address(a2), address(a3), address(a4))

private fun abiIDWriteTextLayout_65(self: COpaquePointer?, a0: UInt, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 65).toCPointer<CFunction<(Long, Int, Int, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), a1, address(a2), address(a3), address(a4))

private fun abiIDWriteTextLayout_66(self: COpaquePointer?, a0: UInt, a1: UInt, a2: Float, a3: Float, a4: CPointer<*>?, a5: UInt, a6: CPointer<*>?): Int = method(self, 66).toCPointer<CFunction<(Long, Int, Int, Float, Float, Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), a2, a3, address(a4), a5.toInt(), address(a6))

open class IDWriteTextLayout(ptr: COpaquePointer) : IDWriteTextFormat(ptr) {
    fun SetMaxWidth(maxWidth: Float): Int = checkHresult(abiIDWriteTextLayout_28(ptr, maxWidth))
    fun SetMaxHeight(maxHeight: Float): Int = checkHresult(abiIDWriteTextLayout_29(ptr, maxHeight))
    fun SetFontCollection(fontCollection: CPointer<*>?, textRange: CValue<DWRITE_TEXT_RANGE>): Int = checkHresult(abiIDWriteTextLayout_30(ptr, fontCollection, textRange))
    fun SetFontCollection(fontCollection: CValuesRef<*>?, textRange: CValue<DWRITE_TEXT_RANGE>): Int = memScoped { SetFontCollection(fontCollection?.getPointer(this), textRange) }
    fun SetFontFamilyName(fontFamilyName: CPointer<*>?, textRange: CValue<DWRITE_TEXT_RANGE>): Int = checkHresult(abiIDWriteTextLayout_31(ptr, fontFamilyName, textRange))
    fun SetFontFamilyName(fontFamilyName: CValuesRef<*>?, textRange: CValue<DWRITE_TEXT_RANGE>): Int = memScoped { SetFontFamilyName(fontFamilyName?.getPointer(this), textRange) }
    fun SetFontWeight(fontWeight: Int, textRange: CValue<DWRITE_TEXT_RANGE>): Int = checkHresult(abiIDWriteTextLayout_32(ptr, fontWeight, textRange))
    fun SetFontStyle(fontStyle: Int, textRange: CValue<DWRITE_TEXT_RANGE>): Int = checkHresult(abiIDWriteTextLayout_33(ptr, fontStyle, textRange))
    fun SetFontStretch(fontStretch: Int, textRange: CValue<DWRITE_TEXT_RANGE>): Int = checkHresult(abiIDWriteTextLayout_34(ptr, fontStretch, textRange))
    fun SetFontSize(fontSize: Float, textRange: CValue<DWRITE_TEXT_RANGE>): Int = checkHresult(abiIDWriteTextLayout_35(ptr, fontSize, textRange))
    fun SetUnderline(hasUnderline: Int, textRange: CValue<DWRITE_TEXT_RANGE>): Int = checkHresult(abiIDWriteTextLayout_36(ptr, hasUnderline, textRange))
    fun SetStrikethrough(hasStrikethrough: Int, textRange: CValue<DWRITE_TEXT_RANGE>): Int = checkHresult(abiIDWriteTextLayout_37(ptr, hasStrikethrough, textRange))
    fun SetDrawingEffect(drawingEffect: CPointer<*>?, textRange: CValue<DWRITE_TEXT_RANGE>): Int = checkHresult(abiIDWriteTextLayout_38(ptr, drawingEffect, textRange))
    fun SetDrawingEffect(drawingEffect: CValuesRef<*>?, textRange: CValue<DWRITE_TEXT_RANGE>): Int = memScoped { SetDrawingEffect(drawingEffect?.getPointer(this), textRange) }
    fun SetInlineObject(inlineObject: CPointer<*>?, textRange: CValue<DWRITE_TEXT_RANGE>): Int = checkHresult(abiIDWriteTextLayout_39(ptr, inlineObject, textRange))
    fun SetInlineObject(inlineObject: CValuesRef<*>?, textRange: CValue<DWRITE_TEXT_RANGE>): Int = memScoped { SetInlineObject(inlineObject?.getPointer(this), textRange) }
    fun SetTypography(typography: CPointer<*>?, textRange: CValue<DWRITE_TEXT_RANGE>): Int = checkHresult(abiIDWriteTextLayout_40(ptr, typography, textRange))
    fun SetTypography(typography: CValuesRef<*>?, textRange: CValue<DWRITE_TEXT_RANGE>): Int = memScoped { SetTypography(typography?.getPointer(this), textRange) }
    fun SetLocaleName(localeName: CPointer<*>?, textRange: CValue<DWRITE_TEXT_RANGE>): Int = checkHresult(abiIDWriteTextLayout_41(ptr, localeName, textRange))
    fun SetLocaleName(localeName: CValuesRef<*>?, textRange: CValue<DWRITE_TEXT_RANGE>): Int = memScoped { SetLocaleName(localeName?.getPointer(this), textRange) }
    fun GetMaxWidth(): Float = abiIDWriteTextLayout_42(ptr)
    fun GetMaxHeight(): Float = abiIDWriteTextLayout_43(ptr)
    fun GetFontCollection_44(currentPosition: UInt, fontCollection: CPointer<*>?, textRange: CPointer<*>?): Int = checkHresult(abiIDWriteTextLayout_44(ptr, currentPosition, fontCollection, textRange))
    fun GetFontCollection_44(currentPosition: UInt, fontCollection: CValuesRef<*>?, textRange: CValuesRef<*>?): Int = memScoped { GetFontCollection_44(currentPosition, fontCollection?.getPointer(this), textRange?.getPointer(this)) }
    fun GetFontFamilyNameLength_45(currentPosition: UInt, nameLength: CPointer<*>?, textRange: CPointer<*>?): Int = checkHresult(abiIDWriteTextLayout_45(ptr, currentPosition, nameLength, textRange))
    fun GetFontFamilyNameLength_45(currentPosition: UInt, nameLength: CValuesRef<*>?, textRange: CValuesRef<*>?): Int = memScoped { GetFontFamilyNameLength_45(currentPosition, nameLength?.getPointer(this), textRange?.getPointer(this)) }
    fun GetFontFamilyName_46(currentPosition: UInt, fontFamilyName: CPointer<*>?, nameSize: UInt, textRange: CPointer<*>?): Int = checkHresult(abiIDWriteTextLayout_46(ptr, currentPosition, fontFamilyName, nameSize, textRange))
    fun GetFontFamilyName_46(currentPosition: UInt, fontFamilyName: CValuesRef<*>?, nameSize: UInt, textRange: CValuesRef<*>?): Int = memScoped { GetFontFamilyName_46(currentPosition, fontFamilyName?.getPointer(this), nameSize, textRange?.getPointer(this)) }
    fun GetFontWeight_47(currentPosition: UInt, fontWeight: CPointer<*>?, textRange: CPointer<*>?): Int = checkHresult(abiIDWriteTextLayout_47(ptr, currentPosition, fontWeight, textRange))
    fun GetFontWeight_47(currentPosition: UInt, fontWeight: CValuesRef<*>?, textRange: CValuesRef<*>?): Int = memScoped { GetFontWeight_47(currentPosition, fontWeight?.getPointer(this), textRange?.getPointer(this)) }
    fun GetFontStyle_48(currentPosition: UInt, fontStyle: CPointer<*>?, textRange: CPointer<*>?): Int = checkHresult(abiIDWriteTextLayout_48(ptr, currentPosition, fontStyle, textRange))
    fun GetFontStyle_48(currentPosition: UInt, fontStyle: CValuesRef<*>?, textRange: CValuesRef<*>?): Int = memScoped { GetFontStyle_48(currentPosition, fontStyle?.getPointer(this), textRange?.getPointer(this)) }
    fun GetFontStretch_49(currentPosition: UInt, fontStretch: CPointer<*>?, textRange: CPointer<*>?): Int = checkHresult(abiIDWriteTextLayout_49(ptr, currentPosition, fontStretch, textRange))
    fun GetFontStretch_49(currentPosition: UInt, fontStretch: CValuesRef<*>?, textRange: CValuesRef<*>?): Int = memScoped { GetFontStretch_49(currentPosition, fontStretch?.getPointer(this), textRange?.getPointer(this)) }
    fun GetFontSize_50(currentPosition: UInt, fontSize: CPointer<*>?, textRange: CPointer<*>?): Int = checkHresult(abiIDWriteTextLayout_50(ptr, currentPosition, fontSize, textRange))
    fun GetFontSize_50(currentPosition: UInt, fontSize: CValuesRef<*>?, textRange: CValuesRef<*>?): Int = memScoped { GetFontSize_50(currentPosition, fontSize?.getPointer(this), textRange?.getPointer(this)) }
    fun GetUnderline(currentPosition: UInt, hasUnderline: CPointer<*>?, textRange: CPointer<*>?): Int = checkHresult(abiIDWriteTextLayout_51(ptr, currentPosition, hasUnderline, textRange))
    fun GetUnderline(currentPosition: UInt, hasUnderline: CValuesRef<*>?, textRange: CValuesRef<*>?): Int = memScoped { GetUnderline(currentPosition, hasUnderline?.getPointer(this), textRange?.getPointer(this)) }
    fun GetStrikethrough(currentPosition: UInt, hasStrikethrough: CPointer<*>?, textRange: CPointer<*>?): Int = checkHresult(abiIDWriteTextLayout_52(ptr, currentPosition, hasStrikethrough, textRange))
    fun GetStrikethrough(currentPosition: UInt, hasStrikethrough: CValuesRef<*>?, textRange: CValuesRef<*>?): Int = memScoped { GetStrikethrough(currentPosition, hasStrikethrough?.getPointer(this), textRange?.getPointer(this)) }
    fun GetDrawingEffect(currentPosition: UInt, drawingEffect: CPointer<*>?, textRange: CPointer<*>?): Int = checkHresult(abiIDWriteTextLayout_53(ptr, currentPosition, drawingEffect, textRange))
    fun GetDrawingEffect(currentPosition: UInt, drawingEffect: CValuesRef<*>?, textRange: CValuesRef<*>?): Int = memScoped { GetDrawingEffect(currentPosition, drawingEffect?.getPointer(this), textRange?.getPointer(this)) }
    fun GetInlineObject(currentPosition: UInt, inlineObject: CPointer<*>?, textRange: CPointer<*>?): Int = checkHresult(abiIDWriteTextLayout_54(ptr, currentPosition, inlineObject, textRange))
    fun GetInlineObject(currentPosition: UInt, inlineObject: CValuesRef<*>?, textRange: CValuesRef<*>?): Int = memScoped { GetInlineObject(currentPosition, inlineObject?.getPointer(this), textRange?.getPointer(this)) }
    fun GetTypography(currentPosition: UInt, typography: CPointer<*>?, textRange: CPointer<*>?): Int = checkHresult(abiIDWriteTextLayout_55(ptr, currentPosition, typography, textRange))
    fun GetTypography(currentPosition: UInt, typography: CValuesRef<*>?, textRange: CValuesRef<*>?): Int = memScoped { GetTypography(currentPosition, typography?.getPointer(this), textRange?.getPointer(this)) }
    fun GetLocaleNameLength_56(currentPosition: UInt, nameLength: CPointer<*>?, textRange: CPointer<*>?): Int = checkHresult(abiIDWriteTextLayout_56(ptr, currentPosition, nameLength, textRange))
    fun GetLocaleNameLength_56(currentPosition: UInt, nameLength: CValuesRef<*>?, textRange: CValuesRef<*>?): Int = memScoped { GetLocaleNameLength_56(currentPosition, nameLength?.getPointer(this), textRange?.getPointer(this)) }
    fun GetLocaleName_57(currentPosition: UInt, localeName: CPointer<*>?, nameSize: UInt, textRange: CPointer<*>?): Int = checkHresult(abiIDWriteTextLayout_57(ptr, currentPosition, localeName, nameSize, textRange))
    fun GetLocaleName_57(currentPosition: UInt, localeName: CValuesRef<*>?, nameSize: UInt, textRange: CValuesRef<*>?): Int = memScoped { GetLocaleName_57(currentPosition, localeName?.getPointer(this), nameSize, textRange?.getPointer(this)) }
    fun Draw(clientDrawingContext: CPointer<*>?, renderer: CPointer<*>?, originX: Float, originY: Float): Int = checkHresult(abiIDWriteTextLayout_58(ptr, clientDrawingContext, renderer, originX, originY))
    fun Draw(clientDrawingContext: CValuesRef<*>?, renderer: CValuesRef<*>?, originX: Float, originY: Float): Int = memScoped { Draw(clientDrawingContext?.getPointer(this), renderer?.getPointer(this), originX, originY) }
    fun GetLineMetrics(lineMetrics: CPointer<*>?, maxLineCount: UInt, actualLineCount: CPointer<*>?): Int = checkHresult(abiIDWriteTextLayout_59(ptr, lineMetrics, maxLineCount, actualLineCount))
    fun GetLineMetrics(lineMetrics: CValuesRef<*>?, maxLineCount: UInt, actualLineCount: CValuesRef<*>?): Int = memScoped { GetLineMetrics(lineMetrics?.getPointer(this), maxLineCount, actualLineCount?.getPointer(this)) }
    fun GetMetrics(textMetrics: CPointer<*>?): Int = checkHresult(abiIDWriteTextLayout_60(ptr, textMetrics))
    fun GetMetrics(textMetrics: CValuesRef<*>?): Int = memScoped { GetMetrics(textMetrics?.getPointer(this)) }
    fun GetOverhangMetrics(overhangs: CPointer<*>?): Int = checkHresult(abiIDWriteTextLayout_61(ptr, overhangs))
    fun GetOverhangMetrics(overhangs: CValuesRef<*>?): Int = memScoped { GetOverhangMetrics(overhangs?.getPointer(this)) }
    fun GetClusterMetrics(clusterMetrics: CPointer<*>?, maxClusterCount: UInt, actualClusterCount: CPointer<*>?): Int = checkHresult(abiIDWriteTextLayout_62(ptr, clusterMetrics, maxClusterCount, actualClusterCount))
    fun GetClusterMetrics(clusterMetrics: CValuesRef<*>?, maxClusterCount: UInt, actualClusterCount: CValuesRef<*>?): Int = memScoped { GetClusterMetrics(clusterMetrics?.getPointer(this), maxClusterCount, actualClusterCount?.getPointer(this)) }
    fun DetermineMinWidth(minWidth: CPointer<*>?): Int = checkHresult(abiIDWriteTextLayout_63(ptr, minWidth))
    fun DetermineMinWidth(minWidth: CValuesRef<*>?): Int = memScoped { DetermineMinWidth(minWidth?.getPointer(this)) }
    fun HitTestPoint(pointX: Float, pointY: Float, isTrailingHit: CPointer<*>?, isInside: CPointer<*>?, hitTestMetrics: CPointer<*>?): Int = checkHresult(abiIDWriteTextLayout_64(ptr, pointX, pointY, isTrailingHit, isInside, hitTestMetrics))
    fun HitTestPoint(pointX: Float, pointY: Float, isTrailingHit: CValuesRef<*>?, isInside: CValuesRef<*>?, hitTestMetrics: CValuesRef<*>?): Int = memScoped { HitTestPoint(pointX, pointY, isTrailingHit?.getPointer(this), isInside?.getPointer(this), hitTestMetrics?.getPointer(this)) }
    fun HitTestTextPosition(textPosition: UInt, isTrailingHit: Int, pointX: CPointer<*>?, pointY: CPointer<*>?, hitTestMetrics: CPointer<*>?): Int = checkHresult(abiIDWriteTextLayout_65(ptr, textPosition, isTrailingHit, pointX, pointY, hitTestMetrics))
    fun HitTestTextPosition(textPosition: UInt, isTrailingHit: Int, pointX: CValuesRef<*>?, pointY: CValuesRef<*>?, hitTestMetrics: CValuesRef<*>?): Int = memScoped { HitTestTextPosition(textPosition, isTrailingHit, pointX?.getPointer(this), pointY?.getPointer(this), hitTestMetrics?.getPointer(this)) }
    fun HitTestTextRange(textPosition: UInt, textLength: UInt, originX: Float, originY: Float, hitTestMetrics: CPointer<*>?, maxHitTestMetricsCount: UInt, actualHitTestMetricsCount: CPointer<*>?): Int = checkHresult(abiIDWriteTextLayout_66(ptr, textPosition, textLength, originX, originY, hitTestMetrics, maxHitTestMetricsCount, actualHitTestMetricsCount))
    fun HitTestTextRange(textPosition: UInt, textLength: UInt, originX: Float, originY: Float, hitTestMetrics: CValuesRef<*>?, maxHitTestMetricsCount: UInt, actualHitTestMetricsCount: CValuesRef<*>?): Int = memScoped { HitTestTextRange(textPosition, textLength, originX, originY, hitTestMetrics?.getPointer(this), maxHitTestMetricsCount, actualHitTestMetricsCount?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x53737037u, 0x6d14u, 0x410bu, 0x9bfe0b182bb70961uL)
    }
}

interface IDWriteTextLayoutImpl : IDWriteTextFormatImpl {
    fun SetMaxWidth(maxWidth: Float): Int
    fun SetMaxHeight(maxHeight: Float): Int
    fun GetFontCollection_44(currentPosition: UInt, fontCollection: COpaquePointer?, textRange: COpaquePointer?): Int
    fun GetFontFamilyNameLength_45(currentPosition: UInt, nameLength: COpaquePointer?, textRange: COpaquePointer?): Int
    fun GetFontFamilyName_46(currentPosition: UInt, fontFamilyName: COpaquePointer?, nameSize: UInt, textRange: COpaquePointer?): Int
    fun GetFontWeight_47(currentPosition: UInt, fontWeight: COpaquePointer?, textRange: COpaquePointer?): Int
    fun GetFontStyle_48(currentPosition: UInt, fontStyle: COpaquePointer?, textRange: COpaquePointer?): Int
    fun GetFontStretch_49(currentPosition: UInt, fontStretch: COpaquePointer?, textRange: COpaquePointer?): Int
    fun GetFontSize_50(currentPosition: UInt, fontSize: COpaquePointer?, textRange: COpaquePointer?): Int
    fun GetUnderline(currentPosition: UInt, hasUnderline: COpaquePointer?, textRange: COpaquePointer?): Int
    fun GetStrikethrough(currentPosition: UInt, hasStrikethrough: COpaquePointer?, textRange: COpaquePointer?): Int
    fun GetDrawingEffect(currentPosition: UInt, drawingEffect: COpaquePointer?, textRange: COpaquePointer?): Int
    fun GetInlineObject(currentPosition: UInt, inlineObject: COpaquePointer?, textRange: COpaquePointer?): Int
    fun GetTypography(currentPosition: UInt, typography: COpaquePointer?, textRange: COpaquePointer?): Int
    fun GetLocaleNameLength_56(currentPosition: UInt, nameLength: COpaquePointer?, textRange: COpaquePointer?): Int
    fun GetLocaleName_57(currentPosition: UInt, localeName: COpaquePointer?, nameSize: UInt, textRange: COpaquePointer?): Int
    fun Draw(clientDrawingContext: COpaquePointer?, renderer: COpaquePointer?, originX: Float, originY: Float): Int
    fun GetLineMetrics(lineMetrics: COpaquePointer?, maxLineCount: UInt, actualLineCount: COpaquePointer?): Int
    fun GetMetrics(textMetrics: COpaquePointer?): Int
    fun GetOverhangMetrics(overhangs: COpaquePointer?): Int
    fun GetClusterMetrics(clusterMetrics: COpaquePointer?, maxClusterCount: UInt, actualClusterCount: COpaquePointer?): Int
    fun DetermineMinWidth(minWidth: COpaquePointer?): Int
    fun HitTestPoint(pointX: Float, pointY: Float, isTrailingHit: COpaquePointer?, isInside: COpaquePointer?, hitTestMetrics: COpaquePointer?): Int
    fun HitTestTextPosition(textPosition: UInt, isTrailingHit: Int, pointX: COpaquePointer?, pointY: COpaquePointer?, hitTestMetrics: COpaquePointer?): Int
    fun HitTestTextRange(textPosition: UInt, textLength: UInt, originX: Float, originY: Float, hitTestMetrics: COpaquePointer?, maxHitTestMetricsCount: UInt, actualHitTestMetricsCount: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x53737037u, 0x6d14u, 0x410bu, 0x9bfe0b182bb70961uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x53737037u, 0x6d14u, 0x410bu, 0x9bfe0b182bb70961uL), guidOf(0x9c906818u, 0x31d7u, 0x4fd3u, 0xa1517c5e225db55auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDWriteTextLayoutImpl).SetTextAlignment(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDWriteTextLayoutImpl).SetParagraphAlignment(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDWriteTextLayoutImpl).SetWordWrapping(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDWriteTextLayoutImpl).SetReadingDirection(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDWriteTextLayoutImpl).SetFlowDirection(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as IDWriteTextLayoutImpl).SetIncrementalTabStop(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayoutImpl).SetTrimming(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Float, a2: Float -> implemented(self) { (it as IDWriteTextLayoutImpl).SetLineSpacing(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayoutImpl).GetTextAlignment() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayoutImpl).GetParagraphAlignment() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayoutImpl).GetWordWrapping() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayoutImpl).GetReadingDirection() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayoutImpl).GetFlowDirection() } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayoutImpl).GetTrimming(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayoutImpl).GetLineSpacing(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayoutImpl).GetFontCollection(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IDWriteTextLayoutImpl).GetFontFamilyName(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayoutImpl).GetFontWeight() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayoutImpl).GetFontStyle() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayoutImpl).GetFontStretch() } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IDWriteTextLayoutImpl).GetLocaleName(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as IDWriteTextLayoutImpl).SetMaxWidth(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as IDWriteTextLayoutImpl).SetMaxHeight(a0) } },
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayoutImpl).GetFontCollection_44(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayoutImpl).GetFontFamilyNameLength_45(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayoutImpl).GetFontFamilyName_46(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayoutImpl).GetFontWeight_47(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayoutImpl).GetFontStyle_48(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayoutImpl).GetFontStretch_49(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayoutImpl).GetFontSize_50(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayoutImpl).GetUnderline(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayoutImpl).GetStrikethrough(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayoutImpl).GetDrawingEffect(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayoutImpl).GetInlineObject(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayoutImpl).GetTypography(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayoutImpl).GetLocaleNameLength_56(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayoutImpl).GetLocaleName_57(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Float, a3: Float -> implemented(self) { (it as IDWriteTextLayoutImpl).Draw(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayoutImpl).GetLineMetrics(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayoutImpl).GetMetrics(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayoutImpl).GetOverhangMetrics(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayoutImpl).GetClusterMetrics(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayoutImpl).DetermineMinWidth(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: Float, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayoutImpl).HitTestPoint(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: Int, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayoutImpl).HitTestTextPosition(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: Float, a3: Float, a4: COpaquePointer?, a5: UInt, a6: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayoutImpl).HitTestTextRange(a0, a1, a2, a3, a4, a5, a6) } },
            ))
        }
    }
}

private fun abiIDWriteTextLayout1_67(self: COpaquePointer?, a0: Int, a1: CValue<DWRITE_TEXT_RANGE>): Int = memScoped { method(self, 67).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, byValue(a1.getPointer(this), sizeOf<DWRITE_TEXT_RANGE>())) }

private fun abiIDWriteTextLayout1_68(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 68).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIDWriteTextLayout1_69(self: COpaquePointer?, a0: Float, a1: Float, a2: Float, a3: CValue<DWRITE_TEXT_RANGE>): Int = memScoped { method(self, 69).toCPointer<CFunction<(Long, Float, Float, Float, Long) -> Int>>()!!(address(self), a0, a1, a2, byValue(a3.getPointer(this), sizeOf<DWRITE_TEXT_RANGE>())) }

private fun abiIDWriteTextLayout1_70(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 70).toCPointer<CFunction<(Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), address(a3), address(a4))

open class IDWriteTextLayout1(ptr: COpaquePointer) : IDWriteTextLayout(ptr) {
    fun SetPairKerning(isPairKerningEnabled: Int, textRange: CValue<DWRITE_TEXT_RANGE>): Int = checkHresult(abiIDWriteTextLayout1_67(ptr, isPairKerningEnabled, textRange))
    fun GetPairKerning(currentPosition: UInt, isPairKerningEnabled: CPointer<*>?, textRange: CPointer<*>?): Int = checkHresult(abiIDWriteTextLayout1_68(ptr, currentPosition, isPairKerningEnabled, textRange))
    fun GetPairKerning(currentPosition: UInt, isPairKerningEnabled: CValuesRef<*>?, textRange: CValuesRef<*>?): Int = memScoped { GetPairKerning(currentPosition, isPairKerningEnabled?.getPointer(this), textRange?.getPointer(this)) }
    fun SetCharacterSpacing(leadingSpacing: Float, trailingSpacing: Float, minimumAdvanceWidth: Float, textRange: CValue<DWRITE_TEXT_RANGE>): Int = checkHresult(abiIDWriteTextLayout1_69(ptr, leadingSpacing, trailingSpacing, minimumAdvanceWidth, textRange))
    fun GetCharacterSpacing(currentPosition: UInt, leadingSpacing: CPointer<*>?, trailingSpacing: CPointer<*>?, minimumAdvanceWidth: CPointer<*>?, textRange: CPointer<*>?): Int = checkHresult(abiIDWriteTextLayout1_70(ptr, currentPosition, leadingSpacing, trailingSpacing, minimumAdvanceWidth, textRange))
    fun GetCharacterSpacing(currentPosition: UInt, leadingSpacing: CValuesRef<*>?, trailingSpacing: CValuesRef<*>?, minimumAdvanceWidth: CValuesRef<*>?, textRange: CValuesRef<*>?): Int = memScoped { GetCharacterSpacing(currentPosition, leadingSpacing?.getPointer(this), trailingSpacing?.getPointer(this), minimumAdvanceWidth?.getPointer(this), textRange?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9064d822u, 0x80a7u, 0x465cu, 0xa986df65f78b8febuL)
    }
}

interface IDWriteTextLayout1Impl : IDWriteTextLayoutImpl {
    fun GetPairKerning(currentPosition: UInt, isPairKerningEnabled: COpaquePointer?, textRange: COpaquePointer?): Int
    fun GetCharacterSpacing(currentPosition: UInt, leadingSpacing: COpaquePointer?, trailingSpacing: COpaquePointer?, minimumAdvanceWidth: COpaquePointer?, textRange: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9064d822u, 0x80a7u, 0x465cu, 0xa986df65f78b8febuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x9064d822u, 0x80a7u, 0x465cu, 0xa986df65f78b8febuL), guidOf(0x53737037u, 0x6d14u, 0x410bu, 0x9bfe0b182bb70961uL), guidOf(0x9c906818u, 0x31d7u, 0x4fd3u, 0xa1517c5e225db55auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDWriteTextLayout1Impl).SetTextAlignment(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDWriteTextLayout1Impl).SetParagraphAlignment(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDWriteTextLayout1Impl).SetWordWrapping(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDWriteTextLayout1Impl).SetReadingDirection(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDWriteTextLayout1Impl).SetFlowDirection(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as IDWriteTextLayout1Impl).SetIncrementalTabStop(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout1Impl).SetTrimming(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Float, a2: Float -> implemented(self) { (it as IDWriteTextLayout1Impl).SetLineSpacing(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout1Impl).GetTextAlignment() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout1Impl).GetParagraphAlignment() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout1Impl).GetWordWrapping() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout1Impl).GetReadingDirection() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout1Impl).GetFlowDirection() } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout1Impl).GetTrimming(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout1Impl).GetLineSpacing(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout1Impl).GetFontCollection(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IDWriteTextLayout1Impl).GetFontFamilyName(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout1Impl).GetFontWeight() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout1Impl).GetFontStyle() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout1Impl).GetFontStretch() } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IDWriteTextLayout1Impl).GetLocaleName(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as IDWriteTextLayout1Impl).SetMaxWidth(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as IDWriteTextLayout1Impl).SetMaxHeight(a0) } },
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout1Impl).GetFontCollection_44(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout1Impl).GetFontFamilyNameLength_45(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout1Impl).GetFontFamilyName_46(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout1Impl).GetFontWeight_47(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout1Impl).GetFontStyle_48(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout1Impl).GetFontStretch_49(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout1Impl).GetFontSize_50(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout1Impl).GetUnderline(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout1Impl).GetStrikethrough(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout1Impl).GetDrawingEffect(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout1Impl).GetInlineObject(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout1Impl).GetTypography(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout1Impl).GetLocaleNameLength_56(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout1Impl).GetLocaleName_57(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Float, a3: Float -> implemented(self) { (it as IDWriteTextLayout1Impl).Draw(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout1Impl).GetLineMetrics(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout1Impl).GetMetrics(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout1Impl).GetOverhangMetrics(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout1Impl).GetClusterMetrics(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout1Impl).DetermineMinWidth(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: Float, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout1Impl).HitTestPoint(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: Int, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout1Impl).HitTestTextPosition(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: Float, a3: Float, a4: COpaquePointer?, a5: UInt, a6: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout1Impl).HitTestTextRange(a0, a1, a2, a3, a4, a5, a6) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout1Impl).GetPairKerning(a0, a1, a2) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout1Impl).GetCharacterSpacing(a0, a1, a2, a3, a4) } },
            ))
        }
    }
}

private fun abiIDWriteTextLayout2_71(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 71).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDWriteTextLayout2_72(self: COpaquePointer?, a0: Int): Int = method(self, 72).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIDWriteTextLayout2_73(self: COpaquePointer?): Int = method(self, 73).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDWriteTextLayout2_74(self: COpaquePointer?, a0: Int): Int = method(self, 74).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIDWriteTextLayout2_75(self: COpaquePointer?): Int = method(self, 75).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDWriteTextLayout2_76(self: COpaquePointer?, a0: Int): Int = method(self, 76).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIDWriteTextLayout2_77(self: COpaquePointer?): Int = method(self, 77).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDWriteTextLayout2_78(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 78).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDWriteTextLayout2_79(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 79).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IDWriteTextLayout2(ptr: COpaquePointer) : IDWriteTextLayout1(ptr) {
    fun GetMetrics_71(textMetrics: CPointer<*>?): Int = checkHresult(abiIDWriteTextLayout2_71(ptr, textMetrics))
    fun GetMetrics_71(textMetrics: CValuesRef<*>?): Int = memScoped { GetMetrics_71(textMetrics?.getPointer(this)) }
    fun SetVerticalGlyphOrientation(glyphOrientation: Int): Int = checkHresult(abiIDWriteTextLayout2_72(ptr, glyphOrientation))
    fun GetVerticalGlyphOrientation(): Int = abiIDWriteTextLayout2_73(ptr)
    fun SetLastLineWrapping(isLastLineWrappingEnabled: Int): Int = checkHresult(abiIDWriteTextLayout2_74(ptr, isLastLineWrappingEnabled))
    fun GetLastLineWrapping(): Int = abiIDWriteTextLayout2_75(ptr)
    fun SetOpticalAlignment(opticalAlignment: Int): Int = checkHresult(abiIDWriteTextLayout2_76(ptr, opticalAlignment))
    fun GetOpticalAlignment(): Int = abiIDWriteTextLayout2_77(ptr)
    fun SetFontFallback(fontFallback: CPointer<*>?): Int = checkHresult(abiIDWriteTextLayout2_78(ptr, fontFallback))
    fun SetFontFallback(fontFallback: CValuesRef<*>?): Int = memScoped { SetFontFallback(fontFallback?.getPointer(this)) }
    fun GetFontFallback(fontFallback: CPointer<*>?): Int = checkHresult(abiIDWriteTextLayout2_79(ptr, fontFallback))
    fun GetFontFallback(fontFallback: CValuesRef<*>?): Int = memScoped { GetFontFallback(fontFallback?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1093c18fu, 0x8d5eu, 0x43f0u, 0xb0640917311b525euL)
    }
}

interface IDWriteTextLayout2Impl : IDWriteTextLayout1Impl {
    fun GetMetrics_71(textMetrics: COpaquePointer?): Int
    fun SetVerticalGlyphOrientation(glyphOrientation: Int): Int
    fun GetVerticalGlyphOrientation(): Int
    fun SetLastLineWrapping(isLastLineWrappingEnabled: Int): Int
    fun GetLastLineWrapping(): Int
    fun SetOpticalAlignment(opticalAlignment: Int): Int
    fun GetOpticalAlignment(): Int
    fun SetFontFallback(fontFallback: COpaquePointer?): Int
    fun GetFontFallback(fontFallback: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1093c18fu, 0x8d5eu, 0x43f0u, 0xb0640917311b525euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x1093c18fu, 0x8d5eu, 0x43f0u, 0xb0640917311b525euL), guidOf(0x9064d822u, 0x80a7u, 0x465cu, 0xa986df65f78b8febuL), guidOf(0x53737037u, 0x6d14u, 0x410bu, 0x9bfe0b182bb70961uL), guidOf(0x9c906818u, 0x31d7u, 0x4fd3u, 0xa1517c5e225db55auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDWriteTextLayout2Impl).SetTextAlignment(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDWriteTextLayout2Impl).SetParagraphAlignment(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDWriteTextLayout2Impl).SetWordWrapping(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDWriteTextLayout2Impl).SetReadingDirection(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDWriteTextLayout2Impl).SetFlowDirection(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as IDWriteTextLayout2Impl).SetIncrementalTabStop(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout2Impl).SetTrimming(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Float, a2: Float -> implemented(self) { (it as IDWriteTextLayout2Impl).SetLineSpacing(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout2Impl).GetTextAlignment() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout2Impl).GetParagraphAlignment() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout2Impl).GetWordWrapping() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout2Impl).GetReadingDirection() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout2Impl).GetFlowDirection() } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout2Impl).GetTrimming(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout2Impl).GetLineSpacing(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout2Impl).GetFontCollection(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IDWriteTextLayout2Impl).GetFontFamilyName(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout2Impl).GetFontWeight() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout2Impl).GetFontStyle() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout2Impl).GetFontStretch() } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IDWriteTextLayout2Impl).GetLocaleName(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as IDWriteTextLayout2Impl).SetMaxWidth(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as IDWriteTextLayout2Impl).SetMaxHeight(a0) } },
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout2Impl).GetFontCollection_44(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout2Impl).GetFontFamilyNameLength_45(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout2Impl).GetFontFamilyName_46(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout2Impl).GetFontWeight_47(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout2Impl).GetFontStyle_48(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout2Impl).GetFontStretch_49(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout2Impl).GetFontSize_50(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout2Impl).GetUnderline(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout2Impl).GetStrikethrough(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout2Impl).GetDrawingEffect(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout2Impl).GetInlineObject(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout2Impl).GetTypography(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout2Impl).GetLocaleNameLength_56(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout2Impl).GetLocaleName_57(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Float, a3: Float -> implemented(self) { (it as IDWriteTextLayout2Impl).Draw(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout2Impl).GetLineMetrics(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout2Impl).GetMetrics(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout2Impl).GetOverhangMetrics(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout2Impl).GetClusterMetrics(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout2Impl).DetermineMinWidth(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: Float, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout2Impl).HitTestPoint(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: Int, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout2Impl).HitTestTextPosition(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: Float, a3: Float, a4: COpaquePointer?, a5: UInt, a6: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout2Impl).HitTestTextRange(a0, a1, a2, a3, a4, a5, a6) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout2Impl).GetPairKerning(a0, a1, a2) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout2Impl).GetCharacterSpacing(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout2Impl).GetMetrics_71(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDWriteTextLayout2Impl).SetVerticalGlyphOrientation(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout2Impl).GetVerticalGlyphOrientation() } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDWriteTextLayout2Impl).SetLastLineWrapping(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout2Impl).GetLastLineWrapping() } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDWriteTextLayout2Impl).SetOpticalAlignment(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout2Impl).GetOpticalAlignment() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout2Impl).SetFontFallback(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout2Impl).GetFontFallback(a0) } },
            ))
        }
    }
}

private fun abiIDWriteTextLayout3_80(self: COpaquePointer?): Int = method(self, 80).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDWriteTextLayout3_81(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 81).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDWriteTextLayout3_82(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 82).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDWriteTextLayout3_83(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 83).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

open class IDWriteTextLayout3(ptr: COpaquePointer) : IDWriteTextLayout2(ptr) {
    fun InvalidateLayout(): Int = checkHresult(abiIDWriteTextLayout3_80(ptr))
    fun SetLineSpacing_81(lineSpacingOptions: CPointer<*>?): Int = checkHresult(abiIDWriteTextLayout3_81(ptr, lineSpacingOptions))
    fun SetLineSpacing_81(lineSpacingOptions: CValuesRef<*>?): Int = memScoped { SetLineSpacing_81(lineSpacingOptions?.getPointer(this)) }
    fun GetLineSpacing_82(lineSpacingOptions: CPointer<*>?): Int = checkHresult(abiIDWriteTextLayout3_82(ptr, lineSpacingOptions))
    fun GetLineSpacing_82(lineSpacingOptions: CValuesRef<*>?): Int = memScoped { GetLineSpacing_82(lineSpacingOptions?.getPointer(this)) }
    fun GetLineMetrics_83(lineMetrics: CPointer<*>?, maxLineCount: UInt, actualLineCount: CPointer<*>?): Int = checkHresult(abiIDWriteTextLayout3_83(ptr, lineMetrics, maxLineCount, actualLineCount))
    fun GetLineMetrics_83(lineMetrics: CValuesRef<*>?, maxLineCount: UInt, actualLineCount: CValuesRef<*>?): Int = memScoped { GetLineMetrics_83(lineMetrics?.getPointer(this), maxLineCount, actualLineCount?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7ddcd52u, 0x20eu, 0x4de8u, 0xac336c953d83f92duL)
    }
}

interface IDWriteTextLayout3Impl : IDWriteTextLayout2Impl {
    fun InvalidateLayout(): Int
    fun SetLineSpacing_81(lineSpacingOptions: COpaquePointer?): Int
    fun GetLineSpacing_82(lineSpacingOptions: COpaquePointer?): Int
    fun GetLineMetrics_83(lineMetrics: COpaquePointer?, maxLineCount: UInt, actualLineCount: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7ddcd52u, 0x20eu, 0x4de8u, 0xac336c953d83f92duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x7ddcd52u, 0x20eu, 0x4de8u, 0xac336c953d83f92duL), guidOf(0x1093c18fu, 0x8d5eu, 0x43f0u, 0xb0640917311b525euL), guidOf(0x9064d822u, 0x80a7u, 0x465cu, 0xa986df65f78b8febuL), guidOf(0x53737037u, 0x6d14u, 0x410bu, 0x9bfe0b182bb70961uL), guidOf(0x9c906818u, 0x31d7u, 0x4fd3u, 0xa1517c5e225db55auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDWriteTextLayout3Impl).SetTextAlignment(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDWriteTextLayout3Impl).SetParagraphAlignment(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDWriteTextLayout3Impl).SetWordWrapping(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDWriteTextLayout3Impl).SetReadingDirection(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDWriteTextLayout3Impl).SetFlowDirection(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as IDWriteTextLayout3Impl).SetIncrementalTabStop(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout3Impl).SetTrimming(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Float, a2: Float -> implemented(self) { (it as IDWriteTextLayout3Impl).SetLineSpacing(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout3Impl).GetTextAlignment() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout3Impl).GetParagraphAlignment() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout3Impl).GetWordWrapping() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout3Impl).GetReadingDirection() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout3Impl).GetFlowDirection() } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout3Impl).GetTrimming(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout3Impl).GetLineSpacing(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout3Impl).GetFontCollection(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IDWriteTextLayout3Impl).GetFontFamilyName(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout3Impl).GetFontWeight() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout3Impl).GetFontStyle() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout3Impl).GetFontStretch() } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IDWriteTextLayout3Impl).GetLocaleName(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as IDWriteTextLayout3Impl).SetMaxWidth(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as IDWriteTextLayout3Impl).SetMaxHeight(a0) } },
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout3Impl).GetFontCollection_44(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout3Impl).GetFontFamilyNameLength_45(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout3Impl).GetFontFamilyName_46(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout3Impl).GetFontWeight_47(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout3Impl).GetFontStyle_48(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout3Impl).GetFontStretch_49(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout3Impl).GetFontSize_50(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout3Impl).GetUnderline(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout3Impl).GetStrikethrough(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout3Impl).GetDrawingEffect(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout3Impl).GetInlineObject(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout3Impl).GetTypography(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout3Impl).GetLocaleNameLength_56(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout3Impl).GetLocaleName_57(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Float, a3: Float -> implemented(self) { (it as IDWriteTextLayout3Impl).Draw(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout3Impl).GetLineMetrics(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout3Impl).GetMetrics(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout3Impl).GetOverhangMetrics(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout3Impl).GetClusterMetrics(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout3Impl).DetermineMinWidth(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: Float, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout3Impl).HitTestPoint(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: Int, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout3Impl).HitTestTextPosition(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: Float, a3: Float, a4: COpaquePointer?, a5: UInt, a6: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout3Impl).HitTestTextRange(a0, a1, a2, a3, a4, a5, a6) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout3Impl).GetPairKerning(a0, a1, a2) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout3Impl).GetCharacterSpacing(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout3Impl).GetMetrics_71(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDWriteTextLayout3Impl).SetVerticalGlyphOrientation(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout3Impl).GetVerticalGlyphOrientation() } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDWriteTextLayout3Impl).SetLastLineWrapping(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout3Impl).GetLastLineWrapping() } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDWriteTextLayout3Impl).SetOpticalAlignment(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout3Impl).GetOpticalAlignment() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout3Impl).SetFontFallback(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout3Impl).GetFontFallback(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout3Impl).InvalidateLayout() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout3Impl).SetLineSpacing_81(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout3Impl).GetLineSpacing_82(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout3Impl).GetLineMetrics_83(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIDWriteTextLayout4_84(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CValue<DWRITE_TEXT_RANGE>): Int = memScoped { method(self, 84).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), byValue(a2.getPointer(this), sizeOf<DWRITE_TEXT_RANGE>())) }

private fun abiIDWriteTextLayout4_85(self: COpaquePointer?, a0: UInt): UInt = method(self, 85).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt()).toUInt()

private fun abiIDWriteTextLayout4_86(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?): Int = method(self, 86).toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2.toInt(), address(a3))

private fun abiIDWriteTextLayout4_87(self: COpaquePointer?): Int = method(self, 87).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDWriteTextLayout4_88(self: COpaquePointer?, a0: Int): Int = method(self, 88).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class IDWriteTextLayout4(ptr: COpaquePointer) : IDWriteTextLayout3(ptr) {
    fun SetFontAxisValues(fontAxisValues: CPointer<*>?, fontAxisValueCount: UInt, textRange: CValue<DWRITE_TEXT_RANGE>): Int = checkHresult(abiIDWriteTextLayout4_84(ptr, fontAxisValues, fontAxisValueCount, textRange))
    fun SetFontAxisValues(fontAxisValues: CValuesRef<*>?, fontAxisValueCount: UInt, textRange: CValue<DWRITE_TEXT_RANGE>): Int = memScoped { SetFontAxisValues(fontAxisValues?.getPointer(this), fontAxisValueCount, textRange) }
    fun GetFontAxisValueCount(currentPosition: UInt): UInt = abiIDWriteTextLayout4_85(ptr, currentPosition)
    fun GetFontAxisValues(currentPosition: UInt, fontAxisValues: CPointer<*>?, fontAxisValueCount: UInt, textRange: CPointer<*>?): Int = checkHresult(abiIDWriteTextLayout4_86(ptr, currentPosition, fontAxisValues, fontAxisValueCount, textRange))
    fun GetFontAxisValues(currentPosition: UInt, fontAxisValues: CValuesRef<*>?, fontAxisValueCount: UInt, textRange: CValuesRef<*>?): Int = memScoped { GetFontAxisValues(currentPosition, fontAxisValues?.getPointer(this), fontAxisValueCount, textRange?.getPointer(this)) }
    fun GetAutomaticFontAxes(): Int = abiIDWriteTextLayout4_87(ptr)
    fun SetAutomaticFontAxes(automaticFontAxes: Int): Int = checkHresult(abiIDWriteTextLayout4_88(ptr, automaticFontAxes))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5a9bf42u, 0x223fu, 0x4441u, 0xb5fb8263685f55e9uL)
    }
}

interface IDWriteTextLayout4Impl : IDWriteTextLayout3Impl {
    fun GetFontAxisValues(currentPosition: UInt, fontAxisValues: COpaquePointer?, fontAxisValueCount: UInt, textRange: COpaquePointer?): Int
    fun GetAutomaticFontAxes(): Int
    fun SetAutomaticFontAxes(automaticFontAxes: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5a9bf42u, 0x223fu, 0x4441u, 0xb5fb8263685f55e9uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x5a9bf42u, 0x223fu, 0x4441u, 0xb5fb8263685f55e9uL), guidOf(0x7ddcd52u, 0x20eu, 0x4de8u, 0xac336c953d83f92duL), guidOf(0x1093c18fu, 0x8d5eu, 0x43f0u, 0xb0640917311b525euL), guidOf(0x9064d822u, 0x80a7u, 0x465cu, 0xa986df65f78b8febuL), guidOf(0x53737037u, 0x6d14u, 0x410bu, 0x9bfe0b182bb70961uL), guidOf(0x9c906818u, 0x31d7u, 0x4fd3u, 0xa1517c5e225db55auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDWriteTextLayout4Impl).SetTextAlignment(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDWriteTextLayout4Impl).SetParagraphAlignment(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDWriteTextLayout4Impl).SetWordWrapping(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDWriteTextLayout4Impl).SetReadingDirection(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDWriteTextLayout4Impl).SetFlowDirection(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as IDWriteTextLayout4Impl).SetIncrementalTabStop(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout4Impl).SetTrimming(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Float, a2: Float -> implemented(self) { (it as IDWriteTextLayout4Impl).SetLineSpacing(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout4Impl).GetTextAlignment() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout4Impl).GetParagraphAlignment() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout4Impl).GetWordWrapping() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout4Impl).GetReadingDirection() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout4Impl).GetFlowDirection() } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout4Impl).GetTrimming(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout4Impl).GetLineSpacing(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout4Impl).GetFontCollection(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IDWriteTextLayout4Impl).GetFontFamilyName(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout4Impl).GetFontWeight() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout4Impl).GetFontStyle() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout4Impl).GetFontStretch() } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IDWriteTextLayout4Impl).GetLocaleName(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as IDWriteTextLayout4Impl).SetMaxWidth(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as IDWriteTextLayout4Impl).SetMaxHeight(a0) } },
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout4Impl).GetFontCollection_44(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout4Impl).GetFontFamilyNameLength_45(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout4Impl).GetFontFamilyName_46(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout4Impl).GetFontWeight_47(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout4Impl).GetFontStyle_48(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout4Impl).GetFontStretch_49(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout4Impl).GetFontSize_50(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout4Impl).GetUnderline(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout4Impl).GetStrikethrough(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout4Impl).GetDrawingEffect(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout4Impl).GetInlineObject(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout4Impl).GetTypography(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout4Impl).GetLocaleNameLength_56(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout4Impl).GetLocaleName_57(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Float, a3: Float -> implemented(self) { (it as IDWriteTextLayout4Impl).Draw(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout4Impl).GetLineMetrics(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout4Impl).GetMetrics(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout4Impl).GetOverhangMetrics(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout4Impl).GetClusterMetrics(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout4Impl).DetermineMinWidth(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: Float, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout4Impl).HitTestPoint(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: Int, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout4Impl).HitTestTextPosition(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: Float, a3: Float, a4: COpaquePointer?, a5: UInt, a6: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout4Impl).HitTestTextRange(a0, a1, a2, a3, a4, a5, a6) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout4Impl).GetPairKerning(a0, a1, a2) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout4Impl).GetCharacterSpacing(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout4Impl).GetMetrics_71(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDWriteTextLayout4Impl).SetVerticalGlyphOrientation(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout4Impl).GetVerticalGlyphOrientation() } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDWriteTextLayout4Impl).SetLastLineWrapping(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout4Impl).GetLastLineWrapping() } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDWriteTextLayout4Impl).SetOpticalAlignment(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout4Impl).GetOpticalAlignment() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout4Impl).SetFontFallback(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout4Impl).GetFontFallback(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout4Impl).InvalidateLayout() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout4Impl).SetLineSpacing_81(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout4Impl).GetLineSpacing_82(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout4Impl).GetLineMetrics_83(a0, a1, a2) } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout4Impl).GetFontAxisValues(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDWriteTextLayout4Impl).GetAutomaticFontAxes() } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDWriteTextLayout4Impl).SetAutomaticFontAxes(a0) } },
            ))
        }
    }
}

private fun abiIDWriteTextRenderer_6(self: COpaquePointer?, a0: CPointer<*>?, a1: Float, a2: Float, a3: Int, a4: CPointer<*>?, a5: CPointer<*>?, a6: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Float, Float, Int, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1, a2, a3, address(a4), address(a5), address(a6))

private fun abiIDWriteTextRenderer_7(self: COpaquePointer?, a0: CPointer<*>?, a1: Float, a2: Float, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Float, Float, Long, Long) -> Int>>()!!(address(self), address(a0), a1, a2, address(a3), address(a4))

private fun abiIDWriteTextRenderer_8(self: COpaquePointer?, a0: CPointer<*>?, a1: Float, a2: Float, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Float, Float, Long, Long) -> Int>>()!!(address(self), address(a0), a1, a2, address(a3), address(a4))

private fun abiIDWriteTextRenderer_9(self: COpaquePointer?, a0: CPointer<*>?, a1: Float, a2: Float, a3: CPointer<*>?, a4: Int, a5: Int, a6: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Float, Float, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1, a2, address(a3), a4, a5, address(a6))

open class IDWriteTextRenderer(ptr: COpaquePointer) : IDWritePixelSnapping(ptr) {
    fun DrawGlyphRun(clientDrawingContext: CPointer<*>?, baselineOriginX: Float, baselineOriginY: Float, measuringMode: Int, glyphRun: CPointer<*>?, glyphRunDescription: CPointer<*>?, clientDrawingEffect: CPointer<*>?): Int = checkHresult(abiIDWriteTextRenderer_6(ptr, clientDrawingContext, baselineOriginX, baselineOriginY, measuringMode, glyphRun, glyphRunDescription, clientDrawingEffect))
    fun DrawGlyphRun(clientDrawingContext: CValuesRef<*>?, baselineOriginX: Float, baselineOriginY: Float, measuringMode: Int, glyphRun: CValuesRef<*>?, glyphRunDescription: CValuesRef<*>?, clientDrawingEffect: CValuesRef<*>?): Int = memScoped { DrawGlyphRun(clientDrawingContext?.getPointer(this), baselineOriginX, baselineOriginY, measuringMode, glyphRun?.getPointer(this), glyphRunDescription?.getPointer(this), clientDrawingEffect?.getPointer(this)) }
    fun DrawUnderline(clientDrawingContext: CPointer<*>?, baselineOriginX: Float, baselineOriginY: Float, underline: CPointer<*>?, clientDrawingEffect: CPointer<*>?): Int = checkHresult(abiIDWriteTextRenderer_7(ptr, clientDrawingContext, baselineOriginX, baselineOriginY, underline, clientDrawingEffect))
    fun DrawUnderline(clientDrawingContext: CValuesRef<*>?, baselineOriginX: Float, baselineOriginY: Float, underline: CValuesRef<*>?, clientDrawingEffect: CValuesRef<*>?): Int = memScoped { DrawUnderline(clientDrawingContext?.getPointer(this), baselineOriginX, baselineOriginY, underline?.getPointer(this), clientDrawingEffect?.getPointer(this)) }
    fun DrawStrikethrough(clientDrawingContext: CPointer<*>?, baselineOriginX: Float, baselineOriginY: Float, strikethrough: CPointer<*>?, clientDrawingEffect: CPointer<*>?): Int = checkHresult(abiIDWriteTextRenderer_8(ptr, clientDrawingContext, baselineOriginX, baselineOriginY, strikethrough, clientDrawingEffect))
    fun DrawStrikethrough(clientDrawingContext: CValuesRef<*>?, baselineOriginX: Float, baselineOriginY: Float, strikethrough: CValuesRef<*>?, clientDrawingEffect: CValuesRef<*>?): Int = memScoped { DrawStrikethrough(clientDrawingContext?.getPointer(this), baselineOriginX, baselineOriginY, strikethrough?.getPointer(this), clientDrawingEffect?.getPointer(this)) }
    fun DrawInlineObject(clientDrawingContext: CPointer<*>?, originX: Float, originY: Float, inlineObject: CPointer<*>?, isSideways: Int, isRightToLeft: Int, clientDrawingEffect: CPointer<*>?): Int = checkHresult(abiIDWriteTextRenderer_9(ptr, clientDrawingContext, originX, originY, inlineObject, isSideways, isRightToLeft, clientDrawingEffect))
    fun DrawInlineObject(clientDrawingContext: CValuesRef<*>?, originX: Float, originY: Float, inlineObject: CValuesRef<*>?, isSideways: Int, isRightToLeft: Int, clientDrawingEffect: CValuesRef<*>?): Int = memScoped { DrawInlineObject(clientDrawingContext?.getPointer(this), originX, originY, inlineObject?.getPointer(this), isSideways, isRightToLeft, clientDrawingEffect?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xef8a8135u, 0x5cc6u, 0x45feu, 0x8825c5a0724eb819uL)
    }
}

interface IDWriteTextRendererImpl : IDWritePixelSnappingImpl {
    fun DrawGlyphRun(clientDrawingContext: COpaquePointer?, baselineOriginX: Float, baselineOriginY: Float, measuringMode: Int, glyphRun: COpaquePointer?, glyphRunDescription: COpaquePointer?, clientDrawingEffect: COpaquePointer?): Int
    fun DrawUnderline(clientDrawingContext: COpaquePointer?, baselineOriginX: Float, baselineOriginY: Float, underline: COpaquePointer?, clientDrawingEffect: COpaquePointer?): Int
    fun DrawStrikethrough(clientDrawingContext: COpaquePointer?, baselineOriginX: Float, baselineOriginY: Float, strikethrough: COpaquePointer?, clientDrawingEffect: COpaquePointer?): Int
    fun DrawInlineObject(clientDrawingContext: COpaquePointer?, originX: Float, originY: Float, inlineObject: COpaquePointer?, isSideways: Int, isRightToLeft: Int, clientDrawingEffect: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xef8a8135u, 0x5cc6u, 0x45feu, 0x8825c5a0724eb819uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xef8a8135u, 0x5cc6u, 0x45feu, 0x8825c5a0724eb819uL), guidOf(0xeaf3a2dau, 0xecf4u, 0x4d24u, 0xb644b34f6842024buL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDWriteTextRendererImpl).IsPixelSnappingDisabled(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDWriteTextRendererImpl).GetCurrentTransform(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDWriteTextRendererImpl).GetPixelsPerDip(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Float, a2: Float, a3: Int, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as IDWriteTextRendererImpl).DrawGlyphRun(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Float, a2: Float, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IDWriteTextRendererImpl).DrawUnderline(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Float, a2: Float, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IDWriteTextRendererImpl).DrawStrikethrough(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Float, a2: Float, a3: COpaquePointer?, a4: Int, a5: Int, a6: COpaquePointer? -> implemented(self) { (it as IDWriteTextRendererImpl).DrawInlineObject(a0, a1, a2, a3, a4, a5, a6) } },
            ))
        }
    }
}

private fun abiIDWriteTextRenderer1_10(self: COpaquePointer?, a0: CPointer<*>?, a1: Float, a2: Float, a3: Int, a4: Int, a5: CPointer<*>?, a6: CPointer<*>?, a7: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Float, Float, Int, Int, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1, a2, a3, a4, address(a5), address(a6), address(a7))

private fun abiIDWriteTextRenderer1_11(self: COpaquePointer?, a0: CPointer<*>?, a1: Float, a2: Float, a3: Int, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Float, Float, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1, a2, a3, address(a4), address(a5))

private fun abiIDWriteTextRenderer1_12(self: COpaquePointer?, a0: CPointer<*>?, a1: Float, a2: Float, a3: Int, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Float, Float, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1, a2, a3, address(a4), address(a5))

private fun abiIDWriteTextRenderer1_13(self: COpaquePointer?, a0: CPointer<*>?, a1: Float, a2: Float, a3: Int, a4: CPointer<*>?, a5: Int, a6: Int, a7: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Float, Float, Int, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1, a2, a3, address(a4), a5, a6, address(a7))

open class IDWriteTextRenderer1(ptr: COpaquePointer) : IDWriteTextRenderer(ptr) {
    fun DrawGlyphRun_10(clientDrawingContext: CPointer<*>?, baselineOriginX: Float, baselineOriginY: Float, orientationAngle: Int, measuringMode: Int, glyphRun: CPointer<*>?, glyphRunDescription: CPointer<*>?, clientDrawingEffect: CPointer<*>?): Int = checkHresult(abiIDWriteTextRenderer1_10(ptr, clientDrawingContext, baselineOriginX, baselineOriginY, orientationAngle, measuringMode, glyphRun, glyphRunDescription, clientDrawingEffect))
    fun DrawGlyphRun_10(clientDrawingContext: CValuesRef<*>?, baselineOriginX: Float, baselineOriginY: Float, orientationAngle: Int, measuringMode: Int, glyphRun: CValuesRef<*>?, glyphRunDescription: CValuesRef<*>?, clientDrawingEffect: CValuesRef<*>?): Int = memScoped { DrawGlyphRun_10(clientDrawingContext?.getPointer(this), baselineOriginX, baselineOriginY, orientationAngle, measuringMode, glyphRun?.getPointer(this), glyphRunDescription?.getPointer(this), clientDrawingEffect?.getPointer(this)) }
    fun DrawUnderline_11(clientDrawingContext: CPointer<*>?, baselineOriginX: Float, baselineOriginY: Float, orientationAngle: Int, underline: CPointer<*>?, clientDrawingEffect: CPointer<*>?): Int = checkHresult(abiIDWriteTextRenderer1_11(ptr, clientDrawingContext, baselineOriginX, baselineOriginY, orientationAngle, underline, clientDrawingEffect))
    fun DrawUnderline_11(clientDrawingContext: CValuesRef<*>?, baselineOriginX: Float, baselineOriginY: Float, orientationAngle: Int, underline: CValuesRef<*>?, clientDrawingEffect: CValuesRef<*>?): Int = memScoped { DrawUnderline_11(clientDrawingContext?.getPointer(this), baselineOriginX, baselineOriginY, orientationAngle, underline?.getPointer(this), clientDrawingEffect?.getPointer(this)) }
    fun DrawStrikethrough_12(clientDrawingContext: CPointer<*>?, baselineOriginX: Float, baselineOriginY: Float, orientationAngle: Int, strikethrough: CPointer<*>?, clientDrawingEffect: CPointer<*>?): Int = checkHresult(abiIDWriteTextRenderer1_12(ptr, clientDrawingContext, baselineOriginX, baselineOriginY, orientationAngle, strikethrough, clientDrawingEffect))
    fun DrawStrikethrough_12(clientDrawingContext: CValuesRef<*>?, baselineOriginX: Float, baselineOriginY: Float, orientationAngle: Int, strikethrough: CValuesRef<*>?, clientDrawingEffect: CValuesRef<*>?): Int = memScoped { DrawStrikethrough_12(clientDrawingContext?.getPointer(this), baselineOriginX, baselineOriginY, orientationAngle, strikethrough?.getPointer(this), clientDrawingEffect?.getPointer(this)) }
    fun DrawInlineObject_13(clientDrawingContext: CPointer<*>?, originX: Float, originY: Float, orientationAngle: Int, inlineObject: CPointer<*>?, isSideways: Int, isRightToLeft: Int, clientDrawingEffect: CPointer<*>?): Int = checkHresult(abiIDWriteTextRenderer1_13(ptr, clientDrawingContext, originX, originY, orientationAngle, inlineObject, isSideways, isRightToLeft, clientDrawingEffect))
    fun DrawInlineObject_13(clientDrawingContext: CValuesRef<*>?, originX: Float, originY: Float, orientationAngle: Int, inlineObject: CValuesRef<*>?, isSideways: Int, isRightToLeft: Int, clientDrawingEffect: CValuesRef<*>?): Int = memScoped { DrawInlineObject_13(clientDrawingContext?.getPointer(this), originX, originY, orientationAngle, inlineObject?.getPointer(this), isSideways, isRightToLeft, clientDrawingEffect?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd3e0e934u, 0x22a0u, 0x427eu, 0xaae47d9574b59db1uL)
    }
}

interface IDWriteTextRenderer1Impl : IDWriteTextRendererImpl {
    fun DrawGlyphRun_10(clientDrawingContext: COpaquePointer?, baselineOriginX: Float, baselineOriginY: Float, orientationAngle: Int, measuringMode: Int, glyphRun: COpaquePointer?, glyphRunDescription: COpaquePointer?, clientDrawingEffect: COpaquePointer?): Int
    fun DrawUnderline_11(clientDrawingContext: COpaquePointer?, baselineOriginX: Float, baselineOriginY: Float, orientationAngle: Int, underline: COpaquePointer?, clientDrawingEffect: COpaquePointer?): Int
    fun DrawStrikethrough_12(clientDrawingContext: COpaquePointer?, baselineOriginX: Float, baselineOriginY: Float, orientationAngle: Int, strikethrough: COpaquePointer?, clientDrawingEffect: COpaquePointer?): Int
    fun DrawInlineObject_13(clientDrawingContext: COpaquePointer?, originX: Float, originY: Float, orientationAngle: Int, inlineObject: COpaquePointer?, isSideways: Int, isRightToLeft: Int, clientDrawingEffect: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd3e0e934u, 0x22a0u, 0x427eu, 0xaae47d9574b59db1uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd3e0e934u, 0x22a0u, 0x427eu, 0xaae47d9574b59db1uL), guidOf(0xef8a8135u, 0x5cc6u, 0x45feu, 0x8825c5a0724eb819uL), guidOf(0xeaf3a2dau, 0xecf4u, 0x4d24u, 0xb644b34f6842024buL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDWriteTextRenderer1Impl).IsPixelSnappingDisabled(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDWriteTextRenderer1Impl).GetCurrentTransform(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDWriteTextRenderer1Impl).GetPixelsPerDip(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Float, a2: Float, a3: Int, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as IDWriteTextRenderer1Impl).DrawGlyphRun(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Float, a2: Float, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IDWriteTextRenderer1Impl).DrawUnderline(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Float, a2: Float, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IDWriteTextRenderer1Impl).DrawStrikethrough(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Float, a2: Float, a3: COpaquePointer?, a4: Int, a5: Int, a6: COpaquePointer? -> implemented(self) { (it as IDWriteTextRenderer1Impl).DrawInlineObject(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Float, a2: Float, a3: Int, a4: Int, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IDWriteTextRenderer1Impl).DrawGlyphRun_10(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Float, a2: Float, a3: Int, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IDWriteTextRenderer1Impl).DrawUnderline_11(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Float, a2: Float, a3: Int, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IDWriteTextRenderer1Impl).DrawStrikethrough_12(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Float, a2: Float, a3: Int, a4: COpaquePointer?, a5: Int, a6: Int, a7: COpaquePointer? -> implemented(self) { (it as IDWriteTextRenderer1Impl).DrawInlineObject_13(a0, a1, a2, a3, a4, a5, a6, a7) } },
            ))
        }
    }
}

private fun abiIDWriteTypography_3(self: COpaquePointer?, a0: CValue<DWRITE_FONT_FEATURE>): Int = memScoped { method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<DWRITE_FONT_FEATURE>())) }

private fun abiIDWriteTypography_4(self: COpaquePointer?): UInt = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self)).toUInt()

private fun abiIDWriteTypography_5(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

open class IDWriteTypography(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun AddFontFeature(fontFeature: CValue<DWRITE_FONT_FEATURE>): Int = checkHresult(abiIDWriteTypography_3(ptr, fontFeature))
    fun GetFontFeatureCount(): UInt = abiIDWriteTypography_4(ptr)
    fun GetFontFeature(fontFeatureIndex: UInt, fontFeature: CPointer<*>?): Int = checkHresult(abiIDWriteTypography_5(ptr, fontFeatureIndex, fontFeature))
    fun GetFontFeature(fontFeatureIndex: UInt, fontFeature: CValuesRef<*>?): Int = memScoped { GetFontFeature(fontFeatureIndex, fontFeature?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x55f1112bu, 0x1dc2u, 0x4b3cu, 0x9541f46894ed85b6uL)
    }
}

interface IDWriteTypographyImpl {
    fun GetFontFeature(fontFeatureIndex: UInt, fontFeature: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x55f1112bu, 0x1dc2u, 0x4b3cu, 0x9541f46894ed85b6uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x55f1112bu, 0x1dc2u, 0x4b3cu, 0x9541f46894ed85b6uL)), listOf(
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IDWriteTypographyImpl).GetFontFeature(a0, a1) } },
            ))
        }
    }
}

