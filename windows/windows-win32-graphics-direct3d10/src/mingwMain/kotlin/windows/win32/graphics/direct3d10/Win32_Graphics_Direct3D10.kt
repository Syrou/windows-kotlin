@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.graphics.direct3d10

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(29)

const val D3D10_16BIT_INDEX_STRIP_CUT_VALUE: UInt = 0xffffu

const val D3D10_32BIT_INDEX_STRIP_CUT_VALUE: UInt = 0xffffffffu

const val D3D10_8BIT_INDEX_STRIP_CUT_VALUE: UInt = 0xffu

const val D3D10_ARRAY_AXIS_ADDRESS_RANGE_BIT_COUNT: UInt = 0x9u

const val D3D10_CLIP_OR_CULL_DISTANCE_COUNT: UInt = 0x8u

const val D3D10_CLIP_OR_CULL_DISTANCE_ELEMENT_COUNT: UInt = 0x2u

const val D3D10_COMMONSHADER_CONSTANT_BUFFER_API_SLOT_COUNT: UInt = 0xeu

const val D3D10_COMMONSHADER_CONSTANT_BUFFER_COMPONENTS: UInt = 0x4u

const val D3D10_COMMONSHADER_CONSTANT_BUFFER_COMPONENT_BIT_COUNT: UInt = 0x20u

const val D3D10_COMMONSHADER_CONSTANT_BUFFER_HW_SLOT_COUNT: UInt = 0xfu

const val D3D10_COMMONSHADER_CONSTANT_BUFFER_REGISTER_COMPONENTS: UInt = 0x4u

const val D3D10_COMMONSHADER_CONSTANT_BUFFER_REGISTER_COUNT: UInt = 0xfu

const val D3D10_COMMONSHADER_CONSTANT_BUFFER_REGISTER_READS_PER_INST: UInt = 0x1u

const val D3D10_COMMONSHADER_CONSTANT_BUFFER_REGISTER_READ_PORTS: UInt = 0x1u

const val D3D10_COMMONSHADER_FLOWCONTROL_NESTING_LIMIT: UInt = 0x40u

const val D3D10_COMMONSHADER_IMMEDIATE_CONSTANT_BUFFER_REGISTER_COMPONENTS: UInt = 0x4u

const val D3D10_COMMONSHADER_IMMEDIATE_CONSTANT_BUFFER_REGISTER_COUNT: UInt = 0x1u

const val D3D10_COMMONSHADER_IMMEDIATE_CONSTANT_BUFFER_REGISTER_READS_PER_INST: UInt = 0x1u

const val D3D10_COMMONSHADER_IMMEDIATE_CONSTANT_BUFFER_REGISTER_READ_PORTS: UInt = 0x1u

const val D3D10_COMMONSHADER_IMMEDIATE_VALUE_COMPONENT_BIT_COUNT: UInt = 0x20u

const val D3D10_COMMONSHADER_INPUT_RESOURCE_REGISTER_COMPONENTS: UInt = 0x1u

const val D3D10_COMMONSHADER_INPUT_RESOURCE_REGISTER_COUNT: UInt = 0x80u

const val D3D10_COMMONSHADER_INPUT_RESOURCE_REGISTER_READS_PER_INST: UInt = 0x1u

const val D3D10_COMMONSHADER_INPUT_RESOURCE_REGISTER_READ_PORTS: UInt = 0x1u

const val D3D10_COMMONSHADER_INPUT_RESOURCE_SLOT_COUNT: UInt = 0x80u

const val D3D10_COMMONSHADER_SAMPLER_REGISTER_COMPONENTS: UInt = 0x1u

const val D3D10_COMMONSHADER_SAMPLER_REGISTER_COUNT: UInt = 0x10u

const val D3D10_COMMONSHADER_SAMPLER_REGISTER_READS_PER_INST: UInt = 0x1u

const val D3D10_COMMONSHADER_SAMPLER_REGISTER_READ_PORTS: UInt = 0x1u

const val D3D10_COMMONSHADER_SAMPLER_SLOT_COUNT: UInt = 0x10u

const val D3D10_COMMONSHADER_SUBROUTINE_NESTING_LIMIT: UInt = 0x20u

const val D3D10_COMMONSHADER_TEMP_REGISTER_COMPONENTS: UInt = 0x4u

const val D3D10_COMMONSHADER_TEMP_REGISTER_COMPONENT_BIT_COUNT: UInt = 0x20u

const val D3D10_COMMONSHADER_TEMP_REGISTER_COUNT: UInt = 0x1000u

const val D3D10_COMMONSHADER_TEMP_REGISTER_READS_PER_INST: UInt = 0x3u

const val D3D10_COMMONSHADER_TEMP_REGISTER_READ_PORTS: UInt = 0x3u

const val D3D10_COMMONSHADER_TEXCOORD_RANGE_REDUCTION_MAX: UInt = 0xau

const val D3D10_COMMONSHADER_TEXCOORD_RANGE_REDUCTION_MIN: Int = -10

const val D3D10_COMMONSHADER_TEXEL_OFFSET_MAX_NEGATIVE: Int = -8

const val D3D10_COMMONSHADER_TEXEL_OFFSET_MAX_POSITIVE: UInt = 0x7u

const val D3D10_DEFAULT_BLEND_FACTOR_ALPHA: Float = 1.0f

const val D3D10_DEFAULT_BLEND_FACTOR_BLUE: Float = 1.0f

const val D3D10_DEFAULT_BLEND_FACTOR_GREEN: Float = 1.0f

const val D3D10_DEFAULT_BLEND_FACTOR_RED: Float = 1.0f

const val D3D10_DEFAULT_BORDER_COLOR_COMPONENT: Float = 0.0f

const val D3D10_DEFAULT_DEPTH_BIAS: UInt = 0x0u

const val D3D10_DEFAULT_DEPTH_BIAS_CLAMP: Float = 0.0f

const val D3D10_DEFAULT_MAX_ANISOTROPY: Float = 16.0f

const val D3D10_DEFAULT_MIP_LOD_BIAS: Float = 0.0f

const val D3D10_DEFAULT_RENDER_TARGET_ARRAY_INDEX: UInt = 0x0u

const val D3D10_DEFAULT_SAMPLE_MASK: UInt = 0xffffffffu

const val D3D10_DEFAULT_SCISSOR_ENDX: UInt = 0x0u

const val D3D10_DEFAULT_SCISSOR_ENDY: UInt = 0x0u

const val D3D10_DEFAULT_SCISSOR_STARTX: UInt = 0x0u

const val D3D10_DEFAULT_SCISSOR_STARTY: UInt = 0x0u

const val D3D10_DEFAULT_SLOPE_SCALED_DEPTH_BIAS: Float = 0.0f

const val D3D10_DEFAULT_STENCIL_READ_MASK: UInt = 0xffu

const val D3D10_DEFAULT_STENCIL_REFERENCE: UInt = 0x0u

const val D3D10_DEFAULT_STENCIL_WRITE_MASK: UInt = 0xffu

const val D3D10_DEFAULT_VIEWPORT_AND_SCISSORRECT_INDEX: UInt = 0x0u

const val D3D10_DEFAULT_VIEWPORT_HEIGHT: UInt = 0x0u

const val D3D10_DEFAULT_VIEWPORT_MAX_DEPTH: Float = 0.0f

const val D3D10_DEFAULT_VIEWPORT_MIN_DEPTH: Float = 0.0f

const val D3D10_DEFAULT_VIEWPORT_TOPLEFTX: UInt = 0x0u

const val D3D10_DEFAULT_VIEWPORT_TOPLEFTY: UInt = 0x0u

const val D3D10_DEFAULT_VIEWPORT_WIDTH: UInt = 0x0u

const val D3D10_FLOAT16_FUSED_TOLERANCE_IN_ULP: Double = 0.6

const val D3D10_FLOAT32_MAX: Float = 3.4028235E38f

const val D3D10_FLOAT32_TO_INTEGER_TOLERANCE_IN_ULP: Float = 0.6f

const val D3D10_FLOAT_TO_SRGB_EXPONENT_DENOMINATOR: Float = 2.4f

const val D3D10_FLOAT_TO_SRGB_EXPONENT_NUMERATOR: Float = 1.0f

const val D3D10_FLOAT_TO_SRGB_OFFSET: Float = 0.055f

const val D3D10_FLOAT_TO_SRGB_SCALE_1: Float = 12.92f

const val D3D10_FLOAT_TO_SRGB_SCALE_2: Float = 1.055f

const val D3D10_FLOAT_TO_SRGB_THRESHOLD: Float = 0.0031308f

const val D3D10_FTOI_INSTRUCTION_MAX_INPUT: Float = 2.1474836E9f

const val D3D10_FTOI_INSTRUCTION_MIN_INPUT: Float = -2.1474836E9f

const val D3D10_FTOU_INSTRUCTION_MAX_INPUT: Float = 4.2949673E9f

const val D3D10_FTOU_INSTRUCTION_MIN_INPUT: Float = 0.0f

const val D3D10_GS_INPUT_PRIM_CONST_REGISTER_COMPONENTS: UInt = 0x1u

const val D3D10_GS_INPUT_PRIM_CONST_REGISTER_COMPONENT_BIT_COUNT: UInt = 0x20u

const val D3D10_GS_INPUT_PRIM_CONST_REGISTER_COUNT: UInt = 0x1u

const val D3D10_GS_INPUT_PRIM_CONST_REGISTER_READS_PER_INST: UInt = 0x2u

const val D3D10_GS_INPUT_PRIM_CONST_REGISTER_READ_PORTS: UInt = 0x1u

const val D3D10_GS_INPUT_REGISTER_COMPONENTS: UInt = 0x4u

const val D3D10_GS_INPUT_REGISTER_COMPONENT_BIT_COUNT: UInt = 0x20u

const val D3D10_GS_INPUT_REGISTER_COUNT: UInt = 0x10u

const val D3D10_GS_INPUT_REGISTER_READS_PER_INST: UInt = 0x2u

const val D3D10_GS_INPUT_REGISTER_READ_PORTS: UInt = 0x1u

const val D3D10_GS_INPUT_REGISTER_VERTICES: UInt = 0x6u

const val D3D10_GS_OUTPUT_ELEMENTS: UInt = 0x20u

const val D3D10_GS_OUTPUT_REGISTER_COMPONENTS: UInt = 0x4u

const val D3D10_GS_OUTPUT_REGISTER_COMPONENT_BIT_COUNT: UInt = 0x20u

const val D3D10_GS_OUTPUT_REGISTER_COUNT: UInt = 0x20u

const val D3D10_IA_DEFAULT_INDEX_BUFFER_OFFSET_IN_BYTES: UInt = 0x0u

const val D3D10_IA_DEFAULT_PRIMITIVE_TOPOLOGY: UInt = 0x0u

const val D3D10_IA_DEFAULT_VERTEX_BUFFER_OFFSET_IN_BYTES: UInt = 0x0u

const val D3D10_IA_INDEX_INPUT_RESOURCE_SLOT_COUNT: UInt = 0x1u

const val D3D10_IA_INSTANCE_ID_BIT_COUNT: UInt = 0x20u

const val D3D10_IA_INTEGER_ARITHMETIC_BIT_COUNT: UInt = 0x20u

const val D3D10_IA_PRIMITIVE_ID_BIT_COUNT: UInt = 0x20u

const val D3D10_IA_VERTEX_ID_BIT_COUNT: UInt = 0x20u

const val D3D10_IA_VERTEX_INPUT_RESOURCE_SLOT_COUNT: UInt = 0x10u

const val D3D10_IA_VERTEX_INPUT_STRUCTURE_ELEMENTS_COMPONENTS: UInt = 0x40u

const val D3D10_IA_VERTEX_INPUT_STRUCTURE_ELEMENT_COUNT: UInt = 0x10u

const val D3D10_INTEGER_DIVIDE_BY_ZERO_QUOTIENT: UInt = 0xffffffffu

const val D3D10_INTEGER_DIVIDE_BY_ZERO_REMAINDER: UInt = 0xffffffffu

const val D3D10_LINEAR_GAMMA: Float = 1.0f

const val D3D10_MAX_BORDER_COLOR_COMPONENT: Float = 1.0f

const val D3D10_MAX_DEPTH: Float = 1.0f

const val D3D10_MAX_MAXANISOTROPY: UInt = 0x10u

const val D3D10_MAX_MULTISAMPLE_SAMPLE_COUNT: UInt = 0x20u

const val D3D10_MAX_POSITION_VALUE: Float = 3.4028236E34f

const val D3D10_MAX_TEXTURE_DIMENSION_2_TO_EXP: UInt = 0x11u

const val D3D10_MIN_BORDER_COLOR_COMPONENT: Float = 0.0f

const val D3D10_MIN_DEPTH: Float = 0.0f

const val D3D10_MIN_MAXANISOTROPY: UInt = 0x0u

const val D3D10_MIP_LOD_BIAS_MAX: Float = 15.99f

const val D3D10_MIP_LOD_BIAS_MIN: Float = -16.0f

const val D3D10_MIP_LOD_FRACTIONAL_BIT_COUNT: UInt = 0x6u

const val D3D10_MIP_LOD_RANGE_BIT_COUNT: UInt = 0x8u

const val D3D10_MULTISAMPLE_ANTIALIAS_LINE_WIDTH: Float = 1.4f

const val D3D10_NONSAMPLE_FETCH_OUT_OF_RANGE_ACCESS_RESULT: UInt = 0x0u

const val D3D10_PIXEL_ADDRESS_RANGE_BIT_COUNT: UInt = 0xdu

const val D3D10_PRE_SCISSOR_PIXEL_ADDRESS_RANGE_BIT_COUNT: UInt = 0xfu

const val D3D10_PS_FRONTFACING_DEFAULT_VALUE: UInt = 0xffffffffu

const val D3D10_PS_FRONTFACING_FALSE_VALUE: UInt = 0x0u

const val D3D10_PS_FRONTFACING_TRUE_VALUE: UInt = 0xffffffffu

const val D3D10_PS_INPUT_REGISTER_COMPONENTS: UInt = 0x4u

const val D3D10_PS_INPUT_REGISTER_COMPONENT_BIT_COUNT: UInt = 0x20u

const val D3D10_PS_INPUT_REGISTER_COUNT: UInt = 0x20u

const val D3D10_PS_INPUT_REGISTER_READS_PER_INST: UInt = 0x2u

const val D3D10_PS_INPUT_REGISTER_READ_PORTS: UInt = 0x1u

const val D3D10_PS_LEGACY_PIXEL_CENTER_FRACTIONAL_COMPONENT: Float = 0.0f

const val D3D10_PS_OUTPUT_DEPTH_REGISTER_COMPONENTS: UInt = 0x1u

const val D3D10_PS_OUTPUT_DEPTH_REGISTER_COMPONENT_BIT_COUNT: UInt = 0x20u

const val D3D10_PS_OUTPUT_DEPTH_REGISTER_COUNT: UInt = 0x1u

const val D3D10_PS_OUTPUT_REGISTER_COMPONENTS: UInt = 0x4u

const val D3D10_PS_OUTPUT_REGISTER_COMPONENT_BIT_COUNT: UInt = 0x20u

const val D3D10_PS_OUTPUT_REGISTER_COUNT: UInt = 0x8u

const val D3D10_PS_PIXEL_CENTER_FRACTIONAL_COMPONENT: Float = 0.5f

const val D3D10_REQ_BLEND_OBJECT_COUNT_PER_CONTEXT: UInt = 0x1000u

const val D3D10_REQ_BUFFER_RESOURCE_TEXEL_COUNT_2_TO_EXP: UInt = 0x1bu

const val D3D10_REQ_CONSTANT_BUFFER_ELEMENT_COUNT: UInt = 0x1000u

const val D3D10_REQ_DEPTH_STENCIL_OBJECT_COUNT_PER_CONTEXT: UInt = 0x1000u

const val D3D10_REQ_DRAWINDEXED_INDEX_COUNT_2_TO_EXP: UInt = 0x20u

const val D3D10_REQ_DRAW_VERTEX_COUNT_2_TO_EXP: UInt = 0x20u

const val D3D10_REQ_FILTERING_HW_ADDRESSABLE_RESOURCE_DIMENSION: UInt = 0x2000u

const val D3D10_REQ_GS_INVOCATION_32BIT_OUTPUT_COMPONENT_LIMIT: UInt = 0x400u

const val D3D10_REQ_IMMEDIATE_CONSTANT_BUFFER_ELEMENT_COUNT: UInt = 0x1000u

const val D3D10_REQ_MAXANISOTROPY: UInt = 0x10u

const val D3D10_REQ_MIP_LEVELS: UInt = 0xeu

const val D3D10_REQ_MULTI_ELEMENT_STRUCTURE_SIZE_IN_BYTES: UInt = 0x800u

const val D3D10_REQ_RASTERIZER_OBJECT_COUNT_PER_CONTEXT: UInt = 0x1000u

const val D3D10_REQ_RENDER_TO_BUFFER_WINDOW_WIDTH: UInt = 0x2000u

const val D3D10_REQ_RESOURCE_SIZE_IN_MEGABYTES: UInt = 0x80u

const val D3D10_REQ_RESOURCE_VIEW_COUNT_PER_CONTEXT_2_TO_EXP: UInt = 0x14u

const val D3D10_REQ_SAMPLER_OBJECT_COUNT_PER_CONTEXT: UInt = 0x1000u

const val D3D10_REQ_TEXTURE1D_ARRAY_AXIS_DIMENSION: UInt = 0x200u

const val D3D10_REQ_TEXTURE1D_U_DIMENSION: UInt = 0x2000u

const val D3D10_REQ_TEXTURE2D_ARRAY_AXIS_DIMENSION: UInt = 0x200u

const val D3D10_REQ_TEXTURE2D_U_OR_V_DIMENSION: UInt = 0x2000u

const val D3D10_REQ_TEXTURE3D_U_V_OR_W_DIMENSION: UInt = 0x800u

const val D3D10_REQ_TEXTURECUBE_DIMENSION: UInt = 0x2000u

const val D3D10_RESINFO_INSTRUCTION_MISSING_COMPONENT_RETVAL: UInt = 0x0u

const val D3D10_SHADER_MAJOR_VERSION: UInt = 0x4u

const val D3D10_SHADER_MINOR_VERSION: UInt = 0x0u

const val D3D10_SHIFT_INSTRUCTION_PAD_VALUE: UInt = 0x0u

const val D3D10_SHIFT_INSTRUCTION_SHIFT_VALUE_BIT_COUNT: UInt = 0x5u

const val D3D10_SIMULTANEOUS_RENDER_TARGET_COUNT: UInt = 0x8u

const val D3D10_SO_BUFFER_MAX_STRIDE_IN_BYTES: UInt = 0x800u

const val D3D10_SO_BUFFER_MAX_WRITE_WINDOW_IN_BYTES: UInt = 0x100u

const val D3D10_SO_BUFFER_SLOT_COUNT: UInt = 0x4u

const val D3D10_SO_DDI_REGISTER_INDEX_DENOTING_GAP: UInt = 0xffffffffu

const val D3D10_SO_MULTIPLE_BUFFER_ELEMENTS_PER_BUFFER: UInt = 0x1u

const val D3D10_SO_SINGLE_BUFFER_COMPONENT_LIMIT: UInt = 0x40u

const val D3D10_SRGB_GAMMA: Float = 2.2f

const val D3D10_SRGB_TO_FLOAT_DENOMINATOR_1: Float = 12.92f

const val D3D10_SRGB_TO_FLOAT_DENOMINATOR_2: Float = 1.055f

const val D3D10_SRGB_TO_FLOAT_EXPONENT: Float = 2.4f

const val D3D10_SRGB_TO_FLOAT_OFFSET: Float = 0.055f

const val D3D10_SRGB_TO_FLOAT_THRESHOLD: Float = 0.04045f

const val D3D10_SRGB_TO_FLOAT_TOLERANCE_IN_ULP: Float = 0.5f

const val D3D10_STANDARD_COMPONENT_BIT_COUNT: UInt = 0x20u

const val D3D10_STANDARD_COMPONENT_BIT_COUNT_DOUBLED: UInt = 0x40u

const val D3D10_STANDARD_MAXIMUM_ELEMENT_ALIGNMENT_BYTE_MULTIPLE: UInt = 0x4u

const val D3D10_STANDARD_PIXEL_COMPONENT_COUNT: UInt = 0x80u

const val D3D10_STANDARD_PIXEL_ELEMENT_COUNT: UInt = 0x20u

const val D3D10_STANDARD_VECTOR_SIZE: UInt = 0x4u

const val D3D10_STANDARD_VERTEX_ELEMENT_COUNT: UInt = 0x10u

const val D3D10_STANDARD_VERTEX_TOTAL_COMPONENT_COUNT: UInt = 0x40u

const val D3D10_SUBPIXEL_FRACTIONAL_BIT_COUNT: UInt = 0x8u

const val D3D10_SUBTEXEL_FRACTIONAL_BIT_COUNT: UInt = 0x6u

const val D3D10_TEXEL_ADDRESS_RANGE_BIT_COUNT: UInt = 0x12u

const val D3D10_UNBOUND_MEMORY_ACCESS_RESULT: UInt = 0x0u

const val D3D10_VIEWPORT_AND_SCISSORRECT_MAX_INDEX: UInt = 0xfu

const val D3D10_VIEWPORT_AND_SCISSORRECT_OBJECT_COUNT_PER_PIPELINE: UInt = 0x10u

const val D3D10_VIEWPORT_BOUNDS_MAX: UInt = 0x3fffu

const val D3D10_VIEWPORT_BOUNDS_MIN: Int = -16384

const val D3D10_VS_INPUT_REGISTER_COMPONENTS: UInt = 0x4u

const val D3D10_VS_INPUT_REGISTER_COMPONENT_BIT_COUNT: UInt = 0x20u

const val D3D10_VS_INPUT_REGISTER_COUNT: UInt = 0x10u

const val D3D10_VS_INPUT_REGISTER_READS_PER_INST: UInt = 0x2u

const val D3D10_VS_INPUT_REGISTER_READ_PORTS: UInt = 0x1u

const val D3D10_VS_OUTPUT_REGISTER_COMPONENTS: UInt = 0x4u

const val D3D10_VS_OUTPUT_REGISTER_COMPONENT_BIT_COUNT: UInt = 0x20u

const val D3D10_VS_OUTPUT_REGISTER_COUNT: UInt = 0x10u

const val D3D10_WHQL_CONTEXT_COUNT_FOR_RESOURCE_LIMIT: UInt = 0xau

const val D3D10_WHQL_DRAWINDEXED_INDEX_COUNT_2_TO_EXP: UInt = 0x19u

const val D3D10_WHQL_DRAW_VERTEX_COUNT_2_TO_EXP: UInt = 0x19u

const val D3D_MAJOR_VERSION: UInt = 0xau

const val D3D_MINOR_VERSION: UInt = 0x0u

const val D3D_SPEC_DATE_DAY: UInt = 0x8u

const val D3D_SPEC_DATE_MONTH: UInt = 0x8u

const val D3D_SPEC_DATE_YEAR: UInt = 0x7d6u

const val D3D_SPEC_VERSION: Double = 1.050005

const val D3D10_1_IA_VERTEX_INPUT_STRUCTURE_ELEMENT_COUNT: UInt = 0x10u

const val D3D10_1_IA_VERTEX_INPUT_RESOURCE_SLOT_COUNT: UInt = 0x10u

const val _FACD3D10: UInt = 0x879u

const val D3D10_APPEND_ALIGNED_ELEMENT: UInt = 0xffffffffu

const val D3D10_FILTER_TYPE_MASK: UInt = 0x3u

const val D3D10_MIN_FILTER_SHIFT: UInt = 0x4u

const val D3D10_MAG_FILTER_SHIFT: UInt = 0x2u

const val D3D10_MIP_FILTER_SHIFT: UInt = 0x0u

const val D3D10_COMPARISON_FILTERING_BIT: UInt = 0x80u

const val D3D10_ANISOTROPIC_FILTERING_BIT: UInt = 0x40u

const val D3D10_TEXT_1BIT_BIT: UInt = 0x80000000u

const val D3D10_SDK_VERSION: UInt = 0x1du

const val D3D10_1_DEFAULT_SAMPLE_MASK: UInt = 0xffffffffu

const val D3D10_1_FLOAT16_FUSED_TOLERANCE_IN_ULP: Double = 0.6

const val D3D10_1_FLOAT32_TO_INTEGER_TOLERANCE_IN_ULP: Float = 0.6f

const val D3D10_1_GS_INPUT_REGISTER_COUNT: UInt = 0x20u

const val D3D10_1_IA_VERTEX_INPUT_STRUCTURE_ELEMENTS_COMPONENTS: UInt = 0x80u

const val D3D10_1_PS_OUTPUT_MASK_REGISTER_COMPONENTS: UInt = 0x1u

const val D3D10_1_PS_OUTPUT_MASK_REGISTER_COMPONENT_BIT_COUNT: UInt = 0x20u

const val D3D10_1_PS_OUTPUT_MASK_REGISTER_COUNT: UInt = 0x1u

const val D3D10_1_SHADER_MAJOR_VERSION: UInt = 0x4u

const val D3D10_1_SHADER_MINOR_VERSION: UInt = 0x1u

const val D3D10_1_SO_BUFFER_MAX_STRIDE_IN_BYTES: UInt = 0x800u

const val D3D10_1_SO_BUFFER_MAX_WRITE_WINDOW_IN_BYTES: UInt = 0x100u

const val D3D10_1_SO_BUFFER_SLOT_COUNT: UInt = 0x4u

const val D3D10_1_SO_MULTIPLE_BUFFER_ELEMENTS_PER_BUFFER: UInt = 0x1u

const val D3D10_1_SO_SINGLE_BUFFER_COMPONENT_LIMIT: UInt = 0x40u

const val D3D10_1_STANDARD_VERTEX_ELEMENT_COUNT: UInt = 0x20u

const val D3D10_1_SUBPIXEL_FRACTIONAL_BIT_COUNT: UInt = 0x8u

const val D3D10_1_VS_INPUT_REGISTER_COUNT: UInt = 0x20u

const val D3D10_1_VS_OUTPUT_REGISTER_COUNT: UInt = 0x20u

const val D3D10_SDK_LAYERS_VERSION: UInt = 0xbu

const val D3D10_DEBUG_FEATURE_FLUSH_PER_RENDER_OP: UInt = 0x1u

const val D3D10_DEBUG_FEATURE_FINISH_PER_RENDER_OP: UInt = 0x2u

const val D3D10_DEBUG_FEATURE_PRESENT_PER_RENDER_OP: UInt = 0x4u

val DXGI_DEBUG_D3D10: CValue<GUID> get() = guidOf(0x243b4c52u, 0x3606u, 0x4d3au, 0x99d7a7e7b33ed706uL)

const val D3D10_REGKEY_PATH: String = "Software\\Microsoft\\Direct3D"

const val D3D10_MUTE_DEBUG_OUTPUT: String = "MuteDebugOutput"

const val D3D10_ENABLE_BREAK_ON_MESSAGE: String = "EnableBreakOnMessage"

const val D3D10_INFOQUEUE_STORAGE_FILTER_OVERRIDE: String = "InfoQueueStorageFilterOverride"

const val D3D10_MUTE_CATEGORY: String = "Mute_CATEGORY_%s"

const val D3D10_MUTE_SEVERITY: String = "Mute_SEVERITY_%s"

const val D3D10_MUTE_ID_STRING: String = "Mute_ID_%s"

const val D3D10_MUTE_ID_DECIMAL: String = "Mute_ID_%d"

const val D3D10_UNMUTE_SEVERITY_INFO: String = "Unmute_SEVERITY_INFO"

const val D3D10_BREAKON_CATEGORY: String = "BreakOn_CATEGORY_%s"

const val D3D10_BREAKON_SEVERITY: String = "BreakOn_SEVERITY_%s"

const val D3D10_BREAKON_ID_STRING: String = "BreakOn_ID_%s"

const val D3D10_BREAKON_ID_DECIMAL: String = "BreakOn_ID_%d"

const val D3D10_APPSIZE_STRING: String = "Size"

const val D3D10_APPNAME_STRING: String = "Name"

const val D3D10_INFO_QUEUE_DEFAULT_MESSAGE_COUNT_LIMIT: UInt = 0x400u

const val D3D10_SHADER_DEBUG: UInt = 0x1u

const val D3D10_SHADER_SKIP_VALIDATION: UInt = 0x2u

const val D3D10_SHADER_SKIP_OPTIMIZATION: UInt = 0x4u

const val D3D10_SHADER_PACK_MATRIX_ROW_MAJOR: UInt = 0x8u

const val D3D10_SHADER_PACK_MATRIX_COLUMN_MAJOR: UInt = 0x10u

const val D3D10_SHADER_PARTIAL_PRECISION: UInt = 0x20u

const val D3D10_SHADER_FORCE_VS_SOFTWARE_NO_OPT: UInt = 0x40u

const val D3D10_SHADER_FORCE_PS_SOFTWARE_NO_OPT: UInt = 0x80u

const val D3D10_SHADER_NO_PRESHADER: UInt = 0x100u

const val D3D10_SHADER_AVOID_FLOW_CONTROL: UInt = 0x200u

const val D3D10_SHADER_PREFER_FLOW_CONTROL: UInt = 0x400u

const val D3D10_SHADER_ENABLE_STRICTNESS: UInt = 0x800u

const val D3D10_SHADER_ENABLE_BACKWARDS_COMPATIBILITY: UInt = 0x1000u

const val D3D10_SHADER_IEEE_STRICTNESS: UInt = 0x2000u

const val D3D10_SHADER_WARNINGS_ARE_ERRORS: UInt = 0x40000u

const val D3D10_SHADER_RESOURCES_MAY_ALIAS: UInt = 0x80000u

const val D3D10_ENABLE_UNBOUNDED_DESCRIPTOR_TABLES: UInt = 0x100000u

const val D3D10_ALL_RESOURCES_BOUND: UInt = 0x200000u

const val D3D10_SHADER_DEBUG_NAME_FOR_SOURCE: UInt = 0x400000u

const val D3D10_SHADER_DEBUG_NAME_FOR_BINARY: UInt = 0x800000u

const val D3D10_SHADER_OPTIMIZATION_LEVEL0: UInt = 0x4000u

const val D3D10_SHADER_OPTIMIZATION_LEVEL1: UInt = 0x0u

const val D3D10_SHADER_OPTIMIZATION_LEVEL3: UInt = 0x8000u

const val D3D10_SHADER_FLAGS2_FORCE_ROOT_SIGNATURE_LATEST: UInt = 0x0u

const val D3D10_SHADER_FLAGS2_FORCE_ROOT_SIGNATURE_1_0: UInt = 0x10u

const val D3D10_SHADER_FLAGS2_FORCE_ROOT_SIGNATURE_1_1: UInt = 0x20u

const val D3D10_EFFECT_COMPILE_CHILD_EFFECT: UInt = 0x1u

const val D3D10_EFFECT_COMPILE_ALLOW_SLOW_OPS: UInt = 0x2u

const val D3D10_EFFECT_SINGLE_THREADED: UInt = 0x8u

const val D3D10_EFFECT_VARIABLE_POOLED: UInt = 0x1u

const val D3D10_EFFECT_VARIABLE_ANNOTATION: UInt = 0x2u

const val D3D10_EFFECT_VARIABLE_EXPLICIT_BIND_POINT: UInt = 0x4u

val GUID_DeviceType: CValue<GUID> get() = guidOf(0xd722fb4du, 0x7a68u, 0x437au, 0xb20c5804ee2494a6uL)

fun D3D10CreateDevice(pAdapter: CPointer<*>?, DriverType: Int, Software: CPointer<*>?, Flags: UInt, SDKVersion: UInt, ppDevice: CPointer<*>?): Int = proc(procs, 0, "d3d10.dll", "D3D10CreateDevice").toCPointer<CFunction<(Long, Int, Long, Int, Int, Long) -> Int>>()!!(address(pAdapter), DriverType, address(Software), Flags.toInt(), SDKVersion.toInt(), address(ppDevice))

fun D3D10CreateDevice(pAdapter: CValuesRef<*>?, DriverType: Int, Software: CValuesRef<*>?, Flags: UInt, SDKVersion: UInt, ppDevice: CValuesRef<*>?): Int = memScoped { D3D10CreateDevice(pAdapter?.getPointer(this), DriverType, Software?.getPointer(this), Flags, SDKVersion, ppDevice?.getPointer(this)) }

fun D3D10CreateDeviceAndSwapChain(pAdapter: CPointer<*>?, DriverType: Int, Software: CPointer<*>?, Flags: UInt, SDKVersion: UInt, pSwapChainDesc: CPointer<*>?, ppSwapChain: CPointer<*>?, ppDevice: CPointer<*>?): Int = proc(procs, 1, "d3d10.dll", "D3D10CreateDeviceAndSwapChain").toCPointer<CFunction<(Long, Int, Long, Int, Int, Long, Long, Long) -> Int>>()!!(address(pAdapter), DriverType, address(Software), Flags.toInt(), SDKVersion.toInt(), address(pSwapChainDesc), address(ppSwapChain), address(ppDevice))

fun D3D10CreateDeviceAndSwapChain(pAdapter: CValuesRef<*>?, DriverType: Int, Software: CValuesRef<*>?, Flags: UInt, SDKVersion: UInt, pSwapChainDesc: CValuesRef<*>?, ppSwapChain: CValuesRef<*>?, ppDevice: CValuesRef<*>?): Int = memScoped { D3D10CreateDeviceAndSwapChain(pAdapter?.getPointer(this), DriverType, Software?.getPointer(this), Flags, SDKVersion, pSwapChainDesc?.getPointer(this), ppSwapChain?.getPointer(this), ppDevice?.getPointer(this)) }

fun D3D10CreateBlob(NumBytes: ULong, ppBuffer: CPointer<*>?): Int = proc(procs, 2, "d3d10.dll", "D3D10CreateBlob").toCPointer<CFunction<(Long, Long) -> Int>>()!!(NumBytes.toLong(), address(ppBuffer))

fun D3D10CreateBlob(NumBytes: ULong, ppBuffer: CValuesRef<*>?): Int = memScoped { D3D10CreateBlob(NumBytes, ppBuffer?.getPointer(this)) }

fun D3D10CompileShader(pSrcData: CPointer<*>?, SrcDataSize: ULong, pFileName: CPointer<*>?, pDefines: CPointer<*>?, pInclude: CPointer<*>?, pFunctionName: CPointer<*>?, pProfile: CPointer<*>?, Flags: UInt, ppShader: CPointer<*>?, ppErrorMsgs: CPointer<*>?): Int = proc(procs, 3, "d3d10.dll", "D3D10CompileShader").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(pSrcData), SrcDataSize.toLong(), address(pFileName), address(pDefines), address(pInclude), address(pFunctionName), address(pProfile), Flags.toInt(), address(ppShader), address(ppErrorMsgs))

fun D3D10CompileShader(pSrcData: CValuesRef<*>?, SrcDataSize: ULong, pFileName: CValuesRef<*>?, pDefines: CValuesRef<*>?, pInclude: CValuesRef<*>?, pFunctionName: CValuesRef<*>?, pProfile: CValuesRef<*>?, Flags: UInt, ppShader: CValuesRef<*>?, ppErrorMsgs: CValuesRef<*>?): Int = memScoped { D3D10CompileShader(pSrcData?.getPointer(this), SrcDataSize, pFileName?.getPointer(this), pDefines?.getPointer(this), pInclude?.getPointer(this), pFunctionName?.getPointer(this), pProfile?.getPointer(this), Flags, ppShader?.getPointer(this), ppErrorMsgs?.getPointer(this)) }

fun D3D10DisassembleShader(pShader: CPointer<*>?, BytecodeLength: ULong, EnableColorCode: Int, pComments: CPointer<*>?, ppDisassembly: CPointer<*>?): Int = proc(procs, 4, "d3d10.dll", "D3D10DisassembleShader").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(pShader), BytecodeLength.toLong(), EnableColorCode, address(pComments), address(ppDisassembly))

fun D3D10DisassembleShader(pShader: CValuesRef<*>?, BytecodeLength: ULong, EnableColorCode: Int, pComments: CValuesRef<*>?, ppDisassembly: CValuesRef<*>?): Int = memScoped { D3D10DisassembleShader(pShader?.getPointer(this), BytecodeLength, EnableColorCode, pComments?.getPointer(this), ppDisassembly?.getPointer(this)) }

fun D3D10GetPixelShaderProfile(pDevice: CPointer<*>?): COpaquePointer? = proc(procs, 5, "d3d10.dll", "D3D10GetPixelShaderProfile").toCPointer<CFunction<(Long) -> Long>>()!!(address(pDevice)).toCPointer<COpaque>()

fun D3D10GetPixelShaderProfile(pDevice: CValuesRef<*>?): COpaquePointer? = memScoped { D3D10GetPixelShaderProfile(pDevice?.getPointer(this)) }

fun D3D10GetVertexShaderProfile(pDevice: CPointer<*>?): COpaquePointer? = proc(procs, 6, "d3d10.dll", "D3D10GetVertexShaderProfile").toCPointer<CFunction<(Long) -> Long>>()!!(address(pDevice)).toCPointer<COpaque>()

fun D3D10GetVertexShaderProfile(pDevice: CValuesRef<*>?): COpaquePointer? = memScoped { D3D10GetVertexShaderProfile(pDevice?.getPointer(this)) }

fun D3D10GetGeometryShaderProfile(pDevice: CPointer<*>?): COpaquePointer? = proc(procs, 7, "d3d10.dll", "D3D10GetGeometryShaderProfile").toCPointer<CFunction<(Long) -> Long>>()!!(address(pDevice)).toCPointer<COpaque>()

fun D3D10GetGeometryShaderProfile(pDevice: CValuesRef<*>?): COpaquePointer? = memScoped { D3D10GetGeometryShaderProfile(pDevice?.getPointer(this)) }

fun D3D10ReflectShader(pShaderBytecode: CPointer<*>?, BytecodeLength: ULong, ppReflector: CPointer<*>?): Int = proc(procs, 8, "d3d10.dll", "D3D10ReflectShader").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pShaderBytecode), BytecodeLength.toLong(), address(ppReflector))

fun D3D10ReflectShader(pShaderBytecode: CValuesRef<*>?, BytecodeLength: ULong, ppReflector: CValuesRef<*>?): Int = memScoped { D3D10ReflectShader(pShaderBytecode?.getPointer(this), BytecodeLength, ppReflector?.getPointer(this)) }

fun D3D10PreprocessShader(pSrcData: CPointer<*>?, SrcDataSize: ULong, pFileName: CPointer<*>?, pDefines: CPointer<*>?, pInclude: CPointer<*>?, ppShaderText: CPointer<*>?, ppErrorMsgs: CPointer<*>?): Int = proc(procs, 9, "d3d10.dll", "D3D10PreprocessShader").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(pSrcData), SrcDataSize.toLong(), address(pFileName), address(pDefines), address(pInclude), address(ppShaderText), address(ppErrorMsgs))

fun D3D10PreprocessShader(pSrcData: CValuesRef<*>?, SrcDataSize: ULong, pFileName: CValuesRef<*>?, pDefines: CValuesRef<*>?, pInclude: CValuesRef<*>?, ppShaderText: CValuesRef<*>?, ppErrorMsgs: CValuesRef<*>?): Int = memScoped { D3D10PreprocessShader(pSrcData?.getPointer(this), SrcDataSize, pFileName?.getPointer(this), pDefines?.getPointer(this), pInclude?.getPointer(this), ppShaderText?.getPointer(this), ppErrorMsgs?.getPointer(this)) }

fun D3D10GetInputSignatureBlob(pShaderBytecode: CPointer<*>?, BytecodeLength: ULong, ppSignatureBlob: CPointer<*>?): Int = proc(procs, 10, "d3d10.dll", "D3D10GetInputSignatureBlob").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pShaderBytecode), BytecodeLength.toLong(), address(ppSignatureBlob))

fun D3D10GetInputSignatureBlob(pShaderBytecode: CValuesRef<*>?, BytecodeLength: ULong, ppSignatureBlob: CValuesRef<*>?): Int = memScoped { D3D10GetInputSignatureBlob(pShaderBytecode?.getPointer(this), BytecodeLength, ppSignatureBlob?.getPointer(this)) }

fun D3D10GetOutputSignatureBlob(pShaderBytecode: CPointer<*>?, BytecodeLength: ULong, ppSignatureBlob: CPointer<*>?): Int = proc(procs, 11, "d3d10.dll", "D3D10GetOutputSignatureBlob").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pShaderBytecode), BytecodeLength.toLong(), address(ppSignatureBlob))

fun D3D10GetOutputSignatureBlob(pShaderBytecode: CValuesRef<*>?, BytecodeLength: ULong, ppSignatureBlob: CValuesRef<*>?): Int = memScoped { D3D10GetOutputSignatureBlob(pShaderBytecode?.getPointer(this), BytecodeLength, ppSignatureBlob?.getPointer(this)) }

fun D3D10GetInputAndOutputSignatureBlob(pShaderBytecode: CPointer<*>?, BytecodeLength: ULong, ppSignatureBlob: CPointer<*>?): Int = proc(procs, 12, "d3d10.dll", "D3D10GetInputAndOutputSignatureBlob").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pShaderBytecode), BytecodeLength.toLong(), address(ppSignatureBlob))

fun D3D10GetInputAndOutputSignatureBlob(pShaderBytecode: CValuesRef<*>?, BytecodeLength: ULong, ppSignatureBlob: CValuesRef<*>?): Int = memScoped { D3D10GetInputAndOutputSignatureBlob(pShaderBytecode?.getPointer(this), BytecodeLength, ppSignatureBlob?.getPointer(this)) }

fun D3D10GetShaderDebugInfo(pShaderBytecode: CPointer<*>?, BytecodeLength: ULong, ppDebugInfo: CPointer<*>?): Int = proc(procs, 13, "d3d10.dll", "D3D10GetShaderDebugInfo").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pShaderBytecode), BytecodeLength.toLong(), address(ppDebugInfo))

fun D3D10GetShaderDebugInfo(pShaderBytecode: CValuesRef<*>?, BytecodeLength: ULong, ppDebugInfo: CValuesRef<*>?): Int = memScoped { D3D10GetShaderDebugInfo(pShaderBytecode?.getPointer(this), BytecodeLength, ppDebugInfo?.getPointer(this)) }

fun D3D10StateBlockMaskUnion(pA: CPointer<*>?, pB: CPointer<*>?, pResult: CPointer<*>?): Int = proc(procs, 14, "d3d10.dll", "D3D10StateBlockMaskUnion").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pA), address(pB), address(pResult))

fun D3D10StateBlockMaskUnion(pA: CValuesRef<*>?, pB: CValuesRef<*>?, pResult: CValuesRef<*>?): Int = memScoped { D3D10StateBlockMaskUnion(pA?.getPointer(this), pB?.getPointer(this), pResult?.getPointer(this)) }

fun D3D10StateBlockMaskIntersect(pA: CPointer<*>?, pB: CPointer<*>?, pResult: CPointer<*>?): Int = proc(procs, 15, "d3d10.dll", "D3D10StateBlockMaskIntersect").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pA), address(pB), address(pResult))

fun D3D10StateBlockMaskIntersect(pA: CValuesRef<*>?, pB: CValuesRef<*>?, pResult: CValuesRef<*>?): Int = memScoped { D3D10StateBlockMaskIntersect(pA?.getPointer(this), pB?.getPointer(this), pResult?.getPointer(this)) }

fun D3D10StateBlockMaskDifference(pA: CPointer<*>?, pB: CPointer<*>?, pResult: CPointer<*>?): Int = proc(procs, 16, "d3d10.dll", "D3D10StateBlockMaskDifference").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pA), address(pB), address(pResult))

fun D3D10StateBlockMaskDifference(pA: CValuesRef<*>?, pB: CValuesRef<*>?, pResult: CValuesRef<*>?): Int = memScoped { D3D10StateBlockMaskDifference(pA?.getPointer(this), pB?.getPointer(this), pResult?.getPointer(this)) }

fun D3D10StateBlockMaskEnableCapture(pMask: CPointer<*>?, StateType: Int, RangeStart: UInt, RangeLength: UInt): Int = proc(procs, 17, "d3d10.dll", "D3D10StateBlockMaskEnableCapture").toCPointer<CFunction<(Long, Int, Int, Int) -> Int>>()!!(address(pMask), StateType, RangeStart.toInt(), RangeLength.toInt())

fun D3D10StateBlockMaskEnableCapture(pMask: CValuesRef<*>?, StateType: Int, RangeStart: UInt, RangeLength: UInt): Int = memScoped { D3D10StateBlockMaskEnableCapture(pMask?.getPointer(this), StateType, RangeStart, RangeLength) }

fun D3D10StateBlockMaskDisableCapture(pMask: CPointer<*>?, StateType: Int, RangeStart: UInt, RangeLength: UInt): Int = proc(procs, 18, "d3d10.dll", "D3D10StateBlockMaskDisableCapture").toCPointer<CFunction<(Long, Int, Int, Int) -> Int>>()!!(address(pMask), StateType, RangeStart.toInt(), RangeLength.toInt())

fun D3D10StateBlockMaskDisableCapture(pMask: CValuesRef<*>?, StateType: Int, RangeStart: UInt, RangeLength: UInt): Int = memScoped { D3D10StateBlockMaskDisableCapture(pMask?.getPointer(this), StateType, RangeStart, RangeLength) }

fun D3D10StateBlockMaskEnableAll(pMask: CPointer<*>?): Int = proc(procs, 19, "d3d10.dll", "D3D10StateBlockMaskEnableAll").toCPointer<CFunction<(Long) -> Int>>()!!(address(pMask))

fun D3D10StateBlockMaskEnableAll(pMask: CValuesRef<*>?): Int = memScoped { D3D10StateBlockMaskEnableAll(pMask?.getPointer(this)) }

fun D3D10StateBlockMaskDisableAll(pMask: CPointer<*>?): Int = proc(procs, 20, "d3d10.dll", "D3D10StateBlockMaskDisableAll").toCPointer<CFunction<(Long) -> Int>>()!!(address(pMask))

fun D3D10StateBlockMaskDisableAll(pMask: CValuesRef<*>?): Int = memScoped { D3D10StateBlockMaskDisableAll(pMask?.getPointer(this)) }

fun D3D10StateBlockMaskGetSetting(pMask: CPointer<*>?, StateType: Int, Entry: UInt): Int = proc(procs, 21, "d3d10.dll", "D3D10StateBlockMaskGetSetting").toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(pMask), StateType, Entry.toInt())

fun D3D10StateBlockMaskGetSetting(pMask: CValuesRef<*>?, StateType: Int, Entry: UInt): Int = memScoped { D3D10StateBlockMaskGetSetting(pMask?.getPointer(this), StateType, Entry) }

fun D3D10CreateStateBlock(pDevice: CPointer<*>?, pStateBlockMask: CPointer<*>?, ppStateBlock: CPointer<*>?): Int = proc(procs, 22, "d3d10.dll", "D3D10CreateStateBlock").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pDevice), address(pStateBlockMask), address(ppStateBlock))

fun D3D10CreateStateBlock(pDevice: CValuesRef<*>?, pStateBlockMask: CValuesRef<*>?, ppStateBlock: CValuesRef<*>?): Int = memScoped { D3D10CreateStateBlock(pDevice?.getPointer(this), pStateBlockMask?.getPointer(this), ppStateBlock?.getPointer(this)) }

fun D3D10CompileEffectFromMemory(pData: CPointer<*>?, DataLength: ULong, pSrcFileName: CPointer<*>?, pDefines: CPointer<*>?, pInclude: CPointer<*>?, HLSLFlags: UInt, FXFlags: UInt, ppCompiledEffect: CPointer<*>?, ppErrors: CPointer<*>?): Int = proc(procs, 23, "d3d10.dll", "D3D10CompileEffectFromMemory").toCPointer<CFunction<(Long, Long, Long, Long, Long, Int, Int, Long, Long) -> Int>>()!!(address(pData), DataLength.toLong(), address(pSrcFileName), address(pDefines), address(pInclude), HLSLFlags.toInt(), FXFlags.toInt(), address(ppCompiledEffect), address(ppErrors))

fun D3D10CompileEffectFromMemory(pData: CValuesRef<*>?, DataLength: ULong, pSrcFileName: CValuesRef<*>?, pDefines: CValuesRef<*>?, pInclude: CValuesRef<*>?, HLSLFlags: UInt, FXFlags: UInt, ppCompiledEffect: CValuesRef<*>?, ppErrors: CValuesRef<*>?): Int = memScoped { D3D10CompileEffectFromMemory(pData?.getPointer(this), DataLength, pSrcFileName?.getPointer(this), pDefines?.getPointer(this), pInclude?.getPointer(this), HLSLFlags, FXFlags, ppCompiledEffect?.getPointer(this), ppErrors?.getPointer(this)) }

fun D3D10CreateEffectFromMemory(pData: CPointer<*>?, DataLength: ULong, FXFlags: UInt, pDevice: CPointer<*>?, pEffectPool: CPointer<*>?, ppEffect: CPointer<*>?): Int = proc(procs, 24, "d3d10.dll", "D3D10CreateEffectFromMemory").toCPointer<CFunction<(Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(pData), DataLength.toLong(), FXFlags.toInt(), address(pDevice), address(pEffectPool), address(ppEffect))

fun D3D10CreateEffectFromMemory(pData: CValuesRef<*>?, DataLength: ULong, FXFlags: UInt, pDevice: CValuesRef<*>?, pEffectPool: CValuesRef<*>?, ppEffect: CValuesRef<*>?): Int = memScoped { D3D10CreateEffectFromMemory(pData?.getPointer(this), DataLength, FXFlags, pDevice?.getPointer(this), pEffectPool?.getPointer(this), ppEffect?.getPointer(this)) }

fun D3D10CreateEffectPoolFromMemory(pData: CPointer<*>?, DataLength: ULong, FXFlags: UInt, pDevice: CPointer<*>?, ppEffectPool: CPointer<*>?): Int = proc(procs, 25, "d3d10.dll", "D3D10CreateEffectPoolFromMemory").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(pData), DataLength.toLong(), FXFlags.toInt(), address(pDevice), address(ppEffectPool))

fun D3D10CreateEffectPoolFromMemory(pData: CValuesRef<*>?, DataLength: ULong, FXFlags: UInt, pDevice: CValuesRef<*>?, ppEffectPool: CValuesRef<*>?): Int = memScoped { D3D10CreateEffectPoolFromMemory(pData?.getPointer(this), DataLength, FXFlags, pDevice?.getPointer(this), ppEffectPool?.getPointer(this)) }

fun D3D10DisassembleEffect(pEffect: CPointer<*>?, EnableColorCode: Int, ppDisassembly: CPointer<*>?): Int = proc(procs, 26, "d3d10.dll", "D3D10DisassembleEffect").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(pEffect), EnableColorCode, address(ppDisassembly))

fun D3D10DisassembleEffect(pEffect: CValuesRef<*>?, EnableColorCode: Int, ppDisassembly: CValuesRef<*>?): Int = memScoped { D3D10DisassembleEffect(pEffect?.getPointer(this), EnableColorCode, ppDisassembly?.getPointer(this)) }

fun D3D10CreateDevice1(pAdapter: CPointer<*>?, DriverType: Int, Software: CPointer<*>?, Flags: UInt, HardwareLevel: Int, SDKVersion: UInt, ppDevice: CPointer<*>?): Int = proc(procs, 27, "d3d10_1.dll", "D3D10CreateDevice1").toCPointer<CFunction<(Long, Int, Long, Int, Int, Int, Long) -> Int>>()!!(address(pAdapter), DriverType, address(Software), Flags.toInt(), HardwareLevel, SDKVersion.toInt(), address(ppDevice))

fun D3D10CreateDevice1(pAdapter: CValuesRef<*>?, DriverType: Int, Software: CValuesRef<*>?, Flags: UInt, HardwareLevel: Int, SDKVersion: UInt, ppDevice: CValuesRef<*>?): Int = memScoped { D3D10CreateDevice1(pAdapter?.getPointer(this), DriverType, Software?.getPointer(this), Flags, HardwareLevel, SDKVersion, ppDevice?.getPointer(this)) }

fun D3D10CreateDeviceAndSwapChain1(pAdapter: CPointer<*>?, DriverType: Int, Software: CPointer<*>?, Flags: UInt, HardwareLevel: Int, SDKVersion: UInt, pSwapChainDesc: CPointer<*>?, ppSwapChain: CPointer<*>?, ppDevice: CPointer<*>?): Int = proc(procs, 28, "d3d10_1.dll", "D3D10CreateDeviceAndSwapChain1").toCPointer<CFunction<(Long, Int, Long, Int, Int, Int, Long, Long, Long) -> Int>>()!!(address(pAdapter), DriverType, address(Software), Flags.toInt(), HardwareLevel, SDKVersion.toInt(), address(pSwapChainDesc), address(ppSwapChain), address(ppDevice))

fun D3D10CreateDeviceAndSwapChain1(pAdapter: CValuesRef<*>?, DriverType: Int, Software: CValuesRef<*>?, Flags: UInt, HardwareLevel: Int, SDKVersion: UInt, pSwapChainDesc: CValuesRef<*>?, ppSwapChain: CValuesRef<*>?, ppDevice: CValuesRef<*>?): Int = memScoped { D3D10CreateDeviceAndSwapChain1(pAdapter?.getPointer(this), DriverType, Software?.getPointer(this), Flags, HardwareLevel, SDKVersion, pSwapChainDesc?.getPointer(this), ppSwapChain?.getPointer(this), ppDevice?.getPointer(this)) }

typealias D3D10_ASYNC_GETDATA_FLAG = Int

const val D3D10_ASYNC_GETDATA_DONOTFLUSH: Int = 1

typealias D3D10_BIND_FLAG = Int

const val D3D10_BIND_VERTEX_BUFFER: Int = 1

const val D3D10_BIND_INDEX_BUFFER: Int = 2

const val D3D10_BIND_CONSTANT_BUFFER: Int = 4

const val D3D10_BIND_SHADER_RESOURCE: Int = 8

const val D3D10_BIND_STREAM_OUTPUT: Int = 16

const val D3D10_BIND_RENDER_TARGET: Int = 32

const val D3D10_BIND_DEPTH_STENCIL: Int = 64

typealias D3D10_BLEND = Int

const val D3D10_BLEND_ZERO: Int = 1

const val D3D10_BLEND_ONE: Int = 2

const val D3D10_BLEND_SRC_COLOR: Int = 3

const val D3D10_BLEND_INV_SRC_COLOR: Int = 4

const val D3D10_BLEND_SRC_ALPHA: Int = 5

const val D3D10_BLEND_INV_SRC_ALPHA: Int = 6

const val D3D10_BLEND_DEST_ALPHA: Int = 7

const val D3D10_BLEND_INV_DEST_ALPHA: Int = 8

const val D3D10_BLEND_DEST_COLOR: Int = 9

const val D3D10_BLEND_INV_DEST_COLOR: Int = 10

const val D3D10_BLEND_SRC_ALPHA_SAT: Int = 11

const val D3D10_BLEND_BLEND_FACTOR: Int = 14

const val D3D10_BLEND_INV_BLEND_FACTOR: Int = 15

const val D3D10_BLEND_SRC1_COLOR: Int = 16

const val D3D10_BLEND_INV_SRC1_COLOR: Int = 17

const val D3D10_BLEND_SRC1_ALPHA: Int = 18

const val D3D10_BLEND_INV_SRC1_ALPHA: Int = 19

class D3D10_BLEND_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(68, 4)

    var AlphaToCoverageEnable: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val BlendEnable: CPointer<IntVar> get() = arrayMemberAt(4L)
    var SrcBlend: Int
        get() = memberAt<IntVar>(36L).value
        set(value) {
            memberAt<IntVar>(36L).value = value
        }
    var DestBlend: Int
        get() = memberAt<IntVar>(40L).value
        set(value) {
            memberAt<IntVar>(40L).value = value
        }
    var BlendOp: Int
        get() = memberAt<IntVar>(44L).value
        set(value) {
            memberAt<IntVar>(44L).value = value
        }
    var SrcBlendAlpha: Int
        get() = memberAt<IntVar>(48L).value
        set(value) {
            memberAt<IntVar>(48L).value = value
        }
    var DestBlendAlpha: Int
        get() = memberAt<IntVar>(52L).value
        set(value) {
            memberAt<IntVar>(52L).value = value
        }
    var BlendOpAlpha: Int
        get() = memberAt<IntVar>(56L).value
        set(value) {
            memberAt<IntVar>(56L).value = value
        }
    val RenderTargetWriteMask: CPointer<UByteVar> get() = arrayMemberAt(60L)
}

class D3D10_BLEND_DESC1(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(264, 4)

    var AlphaToCoverageEnable: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var IndependentBlendEnable: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    val RenderTarget: CPointer<D3D10_RENDER_TARGET_BLEND_DESC1> get() = arrayMemberAt(8L)
}

typealias D3D10_BLEND_OP = Int

const val D3D10_BLEND_OP_ADD: Int = 1

const val D3D10_BLEND_OP_SUBTRACT: Int = 2

const val D3D10_BLEND_OP_REV_SUBTRACT: Int = 3

const val D3D10_BLEND_OP_MIN: Int = 4

const val D3D10_BLEND_OP_MAX: Int = 5

class D3D10_BOX(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    var left: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var top: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var front: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var right: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var bottom: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var back: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
}

class D3D10_BUFFER_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    var ByteWidth: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Usage: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var BindFlags: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var CPUAccessFlags: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var MiscFlags: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class D3D10_BUFFER_RTV(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    class _Anonymous1_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        var FirstElement: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        var ElementOffset: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
    }

    class _Anonymous2_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        var NumElements: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        var ElementWidth: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
    }

    val Anonymous1: _Anonymous1_e__Union get() = memberAt(0L)
    val Anonymous2: _Anonymous2_e__Union get() = memberAt(4L)
}

class D3D10_BUFFER_SRV(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    class _Anonymous1_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        var FirstElement: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        var ElementOffset: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
    }

    class _Anonymous2_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        var NumElements: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        var ElementWidth: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
    }

    val Anonymous1: _Anonymous1_e__Union get() = memberAt(0L)
    val Anonymous2: _Anonymous2_e__Union get() = memberAt(4L)
}

typealias D3D10_CLEAR_FLAG = Int

const val D3D10_CLEAR_DEPTH: Int = 1

const val D3D10_CLEAR_STENCIL: Int = 2

typealias D3D10_COLOR_WRITE_ENABLE = Int

const val D3D10_COLOR_WRITE_ENABLE_RED: Int = 1

const val D3D10_COLOR_WRITE_ENABLE_GREEN: Int = 2

const val D3D10_COLOR_WRITE_ENABLE_BLUE: Int = 4

const val D3D10_COLOR_WRITE_ENABLE_ALPHA: Int = 8

const val D3D10_COLOR_WRITE_ENABLE_ALL: Int = 15

typealias D3D10_COMPARISON_FUNC = Int

const val D3D10_COMPARISON_NEVER: Int = 1

const val D3D10_COMPARISON_LESS: Int = 2

const val D3D10_COMPARISON_EQUAL: Int = 3

const val D3D10_COMPARISON_LESS_EQUAL: Int = 4

const val D3D10_COMPARISON_GREATER: Int = 5

const val D3D10_COMPARISON_NOT_EQUAL: Int = 6

const val D3D10_COMPARISON_GREATER_EQUAL: Int = 7

const val D3D10_COMPARISON_ALWAYS: Int = 8

typealias D3D10_COUNTER = Int

const val D3D10_COUNTER_GPU_IDLE: Int = 0

const val D3D10_COUNTER_VERTEX_PROCESSING: Int = 1

const val D3D10_COUNTER_GEOMETRY_PROCESSING: Int = 2

const val D3D10_COUNTER_PIXEL_PROCESSING: Int = 3

const val D3D10_COUNTER_OTHER_GPU_PROCESSING: Int = 4

const val D3D10_COUNTER_HOST_ADAPTER_BANDWIDTH_UTILIZATION: Int = 5

const val D3D10_COUNTER_LOCAL_VIDMEM_BANDWIDTH_UTILIZATION: Int = 6

const val D3D10_COUNTER_VERTEX_THROUGHPUT_UTILIZATION: Int = 7

const val D3D10_COUNTER_TRIANGLE_SETUP_THROUGHPUT_UTILIZATION: Int = 8

const val D3D10_COUNTER_FILLRATE_THROUGHPUT_UTILIZATION: Int = 9

const val D3D10_COUNTER_VS_MEMORY_LIMITED: Int = 10

const val D3D10_COUNTER_VS_COMPUTATION_LIMITED: Int = 11

const val D3D10_COUNTER_GS_MEMORY_LIMITED: Int = 12

const val D3D10_COUNTER_GS_COMPUTATION_LIMITED: Int = 13

const val D3D10_COUNTER_PS_MEMORY_LIMITED: Int = 14

const val D3D10_COUNTER_PS_COMPUTATION_LIMITED: Int = 15

const val D3D10_COUNTER_POST_TRANSFORM_CACHE_HIT_RATE: Int = 16

const val D3D10_COUNTER_TEXTURE_CACHE_HIT_RATE: Int = 17

const val D3D10_COUNTER_DEVICE_DEPENDENT_0: Int = 1073741824

class D3D10_COUNTER_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var Counter: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var MiscFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class D3D10_COUNTER_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var LastDeviceDependentCounter: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var NumSimultaneousCounters: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var NumDetectableParallelUnits: UByte
        get() = memberAt<UByteVar>(8L).value
        set(value) {
            memberAt<UByteVar>(8L).value = value
        }
}

typealias D3D10_COUNTER_TYPE = Int

const val D3D10_COUNTER_TYPE_FLOAT32: Int = 0

const val D3D10_COUNTER_TYPE_UINT16: Int = 1

const val D3D10_COUNTER_TYPE_UINT32: Int = 2

const val D3D10_COUNTER_TYPE_UINT64: Int = 3

typealias D3D10_CPU_ACCESS_FLAG = Int

const val D3D10_CPU_ACCESS_WRITE: Int = 65536

const val D3D10_CPU_ACCESS_READ: Int = 131072

typealias D3D10_CREATE_DEVICE_FLAG = Int

const val D3D10_CREATE_DEVICE_SINGLETHREADED: Int = 1

const val D3D10_CREATE_DEVICE_DEBUG: Int = 2

const val D3D10_CREATE_DEVICE_SWITCH_TO_REF: Int = 4

const val D3D10_CREATE_DEVICE_PREVENT_INTERNAL_THREADING_OPTIMIZATIONS: Int = 8

const val D3D10_CREATE_DEVICE_ALLOW_NULL_FROM_MAP: Int = 16

const val D3D10_CREATE_DEVICE_BGRA_SUPPORT: Int = 32

const val D3D10_CREATE_DEVICE_PREVENT_ALTERING_LAYER_SETTINGS_FROM_REGISTRY: Int = 128

const val D3D10_CREATE_DEVICE_STRICT_VALIDATION: Int = 512

const val D3D10_CREATE_DEVICE_DEBUGGABLE: Int = 1024

typealias D3D10_CULL_MODE = Int

const val D3D10_CULL_NONE: Int = 1

const val D3D10_CULL_FRONT: Int = 2

const val D3D10_CULL_BACK: Int = 3

class D3D10_DEPTH_STENCILOP_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var StencilFailOp: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var StencilDepthFailOp: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var StencilPassOp: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var StencilFunc: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
}

class D3D10_DEPTH_STENCIL_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(52, 4)

    var DepthEnable: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var DepthWriteMask: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var DepthFunc: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var StencilEnable: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var StencilReadMask: UByte
        get() = memberAt<UByteVar>(16L).value
        set(value) {
            memberAt<UByteVar>(16L).value = value
        }
    var StencilWriteMask: UByte
        get() = memberAt<UByteVar>(17L).value
        set(value) {
            memberAt<UByteVar>(17L).value = value
        }
    val FrontFace: D3D10_DEPTH_STENCILOP_DESC get() = memberAt(20L)
    val BackFace: D3D10_DEPTH_STENCILOP_DESC get() = memberAt(36L)
}

class D3D10_DEPTH_STENCIL_VIEW_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(12, 4)

        val Texture1D: D3D10_TEX1D_DSV get() = memberAt(0L)
        val Texture1DArray: D3D10_TEX1D_ARRAY_DSV get() = memberAt(0L)
        val Texture2D: D3D10_TEX2D_DSV get() = memberAt(0L)
        val Texture2DArray: D3D10_TEX2D_ARRAY_DSV get() = memberAt(0L)
        val Texture2DMS: D3D10_TEX2DMS_DSV get() = memberAt(0L)
        val Texture2DMSArray: D3D10_TEX2DMS_ARRAY_DSV get() = memberAt(0L)
    }

    var Format: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var ViewDimension: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(8L)
}

typealias D3D10_DEPTH_WRITE_MASK = Int

const val D3D10_DEPTH_WRITE_MASK_ZERO: Int = 0

const val D3D10_DEPTH_WRITE_MASK_ALL: Int = 1

typealias D3D10_DEVICE_STATE_TYPES = Int

const val D3D10_DST_SO_BUFFERS: Int = 1

const val D3D10_DST_OM_RENDER_TARGETS: Int = 2

const val D3D10_DST_OM_DEPTH_STENCIL_STATE: Int = 3

const val D3D10_DST_OM_BLEND_STATE: Int = 4

const val D3D10_DST_VS: Int = 5

const val D3D10_DST_VS_SAMPLERS: Int = 6

const val D3D10_DST_VS_SHADER_RESOURCES: Int = 7

const val D3D10_DST_VS_CONSTANT_BUFFERS: Int = 8

const val D3D10_DST_GS: Int = 9

const val D3D10_DST_GS_SAMPLERS: Int = 10

const val D3D10_DST_GS_SHADER_RESOURCES: Int = 11

const val D3D10_DST_GS_CONSTANT_BUFFERS: Int = 12

const val D3D10_DST_PS: Int = 13

const val D3D10_DST_PS_SAMPLERS: Int = 14

const val D3D10_DST_PS_SHADER_RESOURCES: Int = 15

const val D3D10_DST_PS_CONSTANT_BUFFERS: Int = 16

const val D3D10_DST_IA_VERTEX_BUFFERS: Int = 17

const val D3D10_DST_IA_INDEX_BUFFER: Int = 18

const val D3D10_DST_IA_INPUT_LAYOUT: Int = 19

const val D3D10_DST_IA_PRIMITIVE_TOPOLOGY: Int = 20

const val D3D10_DST_RS_VIEWPORTS: Int = 21

const val D3D10_DST_RS_SCISSOR_RECTS: Int = 22

const val D3D10_DST_RS_RASTERIZER_STATE: Int = 23

const val D3D10_DST_PREDICATION: Int = 24

typealias D3D10_DRIVER_TYPE = Int

const val D3D10_DRIVER_TYPE_HARDWARE: Int = 0

const val D3D10_DRIVER_TYPE_REFERENCE: Int = 1

const val D3D10_DRIVER_TYPE_NULL: Int = 2

const val D3D10_DRIVER_TYPE_SOFTWARE: Int = 3

const val D3D10_DRIVER_TYPE_WARP: Int = 5

typealias D3D10_DSV_DIMENSION = Int

const val D3D10_DSV_DIMENSION_UNKNOWN: Int = 0

const val D3D10_DSV_DIMENSION_TEXTURE1D: Int = 1

const val D3D10_DSV_DIMENSION_TEXTURE1DARRAY: Int = 2

const val D3D10_DSV_DIMENSION_TEXTURE2D: Int = 3

const val D3D10_DSV_DIMENSION_TEXTURE2DARRAY: Int = 4

const val D3D10_DSV_DIMENSION_TEXTURE2DMS: Int = 5

const val D3D10_DSV_DIMENSION_TEXTURE2DMSARRAY: Int = 6

class D3D10_EFFECT_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    var IsChildEffect: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var ConstantBuffers: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var SharedConstantBuffers: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var GlobalVariables: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var SharedGlobalVariables: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var Techniques: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
}

class D3D10_EFFECT_SHADER_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var pInputSignature: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var IsInline: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var pBytecode: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var BytecodeLength: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var SODecl: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var NumInputSignatureEntries: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var NumOutputSignatureEntries: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
}

class D3D10_EFFECT_TYPE_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var TypeName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var Class: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var Type: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var Elements: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var Members: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var Rows: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var Columns: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var PackedSize: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var UnpackedSize: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var Stride: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
}

class D3D10_EFFECT_VARIABLE_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var Name: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var Semantic: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var Annotations: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var BufferOffset: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var ExplicitBindPoint: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
}

typealias D3D10_FEATURE_LEVEL1 = Int

const val D3D10_FEATURE_LEVEL_10_0: Int = 40960

const val D3D10_FEATURE_LEVEL_10_1: Int = 41216

const val D3D10_FEATURE_LEVEL_9_1: Int = 37120

const val D3D10_FEATURE_LEVEL_9_2: Int = 37376

const val D3D10_FEATURE_LEVEL_9_3: Int = 37632

typealias D3D10_FILL_MODE = Int

const val D3D10_FILL_WIREFRAME: Int = 2

const val D3D10_FILL_SOLID: Int = 3

typealias D3D10_FILTER = Int

const val D3D10_FILTER_MIN_MAG_MIP_POINT: Int = 0

const val D3D10_FILTER_MIN_MAG_POINT_MIP_LINEAR: Int = 1

const val D3D10_FILTER_MIN_POINT_MAG_LINEAR_MIP_POINT: Int = 4

const val D3D10_FILTER_MIN_POINT_MAG_MIP_LINEAR: Int = 5

const val D3D10_FILTER_MIN_LINEAR_MAG_MIP_POINT: Int = 16

const val D3D10_FILTER_MIN_LINEAR_MAG_POINT_MIP_LINEAR: Int = 17

const val D3D10_FILTER_MIN_MAG_LINEAR_MIP_POINT: Int = 20

const val D3D10_FILTER_MIN_MAG_MIP_LINEAR: Int = 21

const val D3D10_FILTER_ANISOTROPIC: Int = 85

const val D3D10_FILTER_COMPARISON_MIN_MAG_MIP_POINT: Int = 128

const val D3D10_FILTER_COMPARISON_MIN_MAG_POINT_MIP_LINEAR: Int = 129

const val D3D10_FILTER_COMPARISON_MIN_POINT_MAG_LINEAR_MIP_POINT: Int = 132

const val D3D10_FILTER_COMPARISON_MIN_POINT_MAG_MIP_LINEAR: Int = 133

const val D3D10_FILTER_COMPARISON_MIN_LINEAR_MAG_MIP_POINT: Int = 144

const val D3D10_FILTER_COMPARISON_MIN_LINEAR_MAG_POINT_MIP_LINEAR: Int = 145

const val D3D10_FILTER_COMPARISON_MIN_MAG_LINEAR_MIP_POINT: Int = 148

const val D3D10_FILTER_COMPARISON_MIN_MAG_MIP_LINEAR: Int = 149

const val D3D10_FILTER_COMPARISON_ANISOTROPIC: Int = 213

const val D3D10_FILTER_TEXT_1BIT: Int = -2147483648

typealias D3D10_FILTER_TYPE = Int

const val D3D10_FILTER_TYPE_POINT: Int = 0

const val D3D10_FILTER_TYPE_LINEAR: Int = 1

typealias D3D10_FORMAT_SUPPORT = Int

const val D3D10_FORMAT_SUPPORT_BUFFER: Int = 1

const val D3D10_FORMAT_SUPPORT_IA_VERTEX_BUFFER: Int = 2

const val D3D10_FORMAT_SUPPORT_IA_INDEX_BUFFER: Int = 4

const val D3D10_FORMAT_SUPPORT_SO_BUFFER: Int = 8

const val D3D10_FORMAT_SUPPORT_TEXTURE1D: Int = 16

const val D3D10_FORMAT_SUPPORT_TEXTURE2D: Int = 32

const val D3D10_FORMAT_SUPPORT_TEXTURE3D: Int = 64

const val D3D10_FORMAT_SUPPORT_TEXTURECUBE: Int = 128

const val D3D10_FORMAT_SUPPORT_SHADER_LOAD: Int = 256

const val D3D10_FORMAT_SUPPORT_SHADER_SAMPLE: Int = 512

const val D3D10_FORMAT_SUPPORT_SHADER_SAMPLE_COMPARISON: Int = 1024

const val D3D10_FORMAT_SUPPORT_SHADER_SAMPLE_MONO_TEXT: Int = 2048

const val D3D10_FORMAT_SUPPORT_MIP: Int = 4096

const val D3D10_FORMAT_SUPPORT_MIP_AUTOGEN: Int = 8192

const val D3D10_FORMAT_SUPPORT_RENDER_TARGET: Int = 16384

const val D3D10_FORMAT_SUPPORT_BLENDABLE: Int = 32768

const val D3D10_FORMAT_SUPPORT_DEPTH_STENCIL: Int = 65536

const val D3D10_FORMAT_SUPPORT_CPU_LOCKABLE: Int = 131072

const val D3D10_FORMAT_SUPPORT_MULTISAMPLE_RESOLVE: Int = 262144

const val D3D10_FORMAT_SUPPORT_DISPLAY: Int = 524288

const val D3D10_FORMAT_SUPPORT_CAST_WITHIN_BIT_LAYOUT: Int = 1048576

const val D3D10_FORMAT_SUPPORT_MULTISAMPLE_RENDERTARGET: Int = 2097152

const val D3D10_FORMAT_SUPPORT_MULTISAMPLE_LOAD: Int = 4194304

const val D3D10_FORMAT_SUPPORT_SHADER_GATHER: Int = 8388608

const val D3D10_FORMAT_SUPPORT_BACK_BUFFER_CAST: Int = 16777216

class D3D10_INFO_QUEUE_FILTER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(96, 8)

    val AllowList: D3D10_INFO_QUEUE_FILTER_DESC get() = memberAt(0L)
    val DenyList: D3D10_INFO_QUEUE_FILTER_DESC get() = memberAt(48L)
}

class D3D10_INFO_QUEUE_FILTER_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var NumCategories: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pCategoryList: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var NumSeverities: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var pSeverityList: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var NumIDs: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var pIDList: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
}

typealias D3D10_INPUT_CLASSIFICATION = Int

const val D3D10_INPUT_PER_VERTEX_DATA: Int = 0

const val D3D10_INPUT_PER_INSTANCE_DATA: Int = 1

class D3D10_INPUT_ELEMENT_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var SemanticName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var SemanticIndex: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var Format: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var InputSlot: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var AlignedByteOffset: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var InputSlotClass: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var InstanceDataStepRate: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
}

typealias D3D10_MAP = Int

const val D3D10_MAP_READ: Int = 1

const val D3D10_MAP_WRITE: Int = 2

const val D3D10_MAP_READ_WRITE: Int = 3

const val D3D10_MAP_WRITE_DISCARD: Int = 4

const val D3D10_MAP_WRITE_NO_OVERWRITE: Int = 5

class D3D10_MAPPED_TEXTURE2D(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var pData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var RowPitch: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class D3D10_MAPPED_TEXTURE3D(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var pData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var RowPitch: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var DepthPitch: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

typealias D3D10_MAP_FLAG = Int

const val D3D10_MAP_FLAG_DO_NOT_WAIT: Int = 1048576

class D3D10_MESSAGE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var Category: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var Severity: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var ID: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var pDescription: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var DescriptionByteLength: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
}

typealias D3D10_MESSAGE_CATEGORY = Int

const val D3D10_MESSAGE_CATEGORY_APPLICATION_DEFINED: Int = 0

const val D3D10_MESSAGE_CATEGORY_MISCELLANEOUS: Int = 1

const val D3D10_MESSAGE_CATEGORY_INITIALIZATION: Int = 2

const val D3D10_MESSAGE_CATEGORY_CLEANUP: Int = 3

const val D3D10_MESSAGE_CATEGORY_COMPILATION: Int = 4

const val D3D10_MESSAGE_CATEGORY_STATE_CREATION: Int = 5

const val D3D10_MESSAGE_CATEGORY_STATE_SETTING: Int = 6

const val D3D10_MESSAGE_CATEGORY_STATE_GETTING: Int = 7

const val D3D10_MESSAGE_CATEGORY_RESOURCE_MANIPULATION: Int = 8

const val D3D10_MESSAGE_CATEGORY_EXECUTION: Int = 9

const val D3D10_MESSAGE_CATEGORY_SHADER: Int = 10

typealias D3D10_MESSAGE_ID = Int

const val D3D10_MESSAGE_ID_UNKNOWN: Int = 0

const val D3D10_MESSAGE_ID_DEVICE_IASETVERTEXBUFFERS_HAZARD: Int = 1

const val D3D10_MESSAGE_ID_DEVICE_IASETINDEXBUFFER_HAZARD: Int = 2

const val D3D10_MESSAGE_ID_DEVICE_VSSETSHADERRESOURCES_HAZARD: Int = 3

const val D3D10_MESSAGE_ID_DEVICE_VSSETCONSTANTBUFFERS_HAZARD: Int = 4

const val D3D10_MESSAGE_ID_DEVICE_GSSETSHADERRESOURCES_HAZARD: Int = 5

const val D3D10_MESSAGE_ID_DEVICE_GSSETCONSTANTBUFFERS_HAZARD: Int = 6

const val D3D10_MESSAGE_ID_DEVICE_PSSETSHADERRESOURCES_HAZARD: Int = 7

const val D3D10_MESSAGE_ID_DEVICE_PSSETCONSTANTBUFFERS_HAZARD: Int = 8

const val D3D10_MESSAGE_ID_DEVICE_OMSETRENDERTARGETS_HAZARD: Int = 9

const val D3D10_MESSAGE_ID_DEVICE_SOSETTARGETS_HAZARD: Int = 10

const val D3D10_MESSAGE_ID_STRING_FROM_APPLICATION: Int = 11

const val D3D10_MESSAGE_ID_CORRUPTED_THIS: Int = 12

const val D3D10_MESSAGE_ID_CORRUPTED_PARAMETER1: Int = 13

const val D3D10_MESSAGE_ID_CORRUPTED_PARAMETER2: Int = 14

const val D3D10_MESSAGE_ID_CORRUPTED_PARAMETER3: Int = 15

const val D3D10_MESSAGE_ID_CORRUPTED_PARAMETER4: Int = 16

const val D3D10_MESSAGE_ID_CORRUPTED_PARAMETER5: Int = 17

const val D3D10_MESSAGE_ID_CORRUPTED_PARAMETER6: Int = 18

const val D3D10_MESSAGE_ID_CORRUPTED_PARAMETER7: Int = 19

const val D3D10_MESSAGE_ID_CORRUPTED_PARAMETER8: Int = 20

const val D3D10_MESSAGE_ID_CORRUPTED_PARAMETER9: Int = 21

const val D3D10_MESSAGE_ID_CORRUPTED_PARAMETER10: Int = 22

const val D3D10_MESSAGE_ID_CORRUPTED_PARAMETER11: Int = 23

const val D3D10_MESSAGE_ID_CORRUPTED_PARAMETER12: Int = 24

const val D3D10_MESSAGE_ID_CORRUPTED_PARAMETER13: Int = 25

const val D3D10_MESSAGE_ID_CORRUPTED_PARAMETER14: Int = 26

const val D3D10_MESSAGE_ID_CORRUPTED_PARAMETER15: Int = 27

const val D3D10_MESSAGE_ID_CORRUPTED_MULTITHREADING: Int = 28

const val D3D10_MESSAGE_ID_MESSAGE_REPORTING_OUTOFMEMORY: Int = 29

const val D3D10_MESSAGE_ID_IASETINPUTLAYOUT_UNBINDDELETINGOBJECT: Int = 30

const val D3D10_MESSAGE_ID_IASETVERTEXBUFFERS_UNBINDDELETINGOBJECT: Int = 31

const val D3D10_MESSAGE_ID_IASETINDEXBUFFER_UNBINDDELETINGOBJECT: Int = 32

const val D3D10_MESSAGE_ID_VSSETSHADER_UNBINDDELETINGOBJECT: Int = 33

const val D3D10_MESSAGE_ID_VSSETSHADERRESOURCES_UNBINDDELETINGOBJECT: Int = 34

const val D3D10_MESSAGE_ID_VSSETCONSTANTBUFFERS_UNBINDDELETINGOBJECT: Int = 35

const val D3D10_MESSAGE_ID_VSSETSAMPLERS_UNBINDDELETINGOBJECT: Int = 36

const val D3D10_MESSAGE_ID_GSSETSHADER_UNBINDDELETINGOBJECT: Int = 37

const val D3D10_MESSAGE_ID_GSSETSHADERRESOURCES_UNBINDDELETINGOBJECT: Int = 38

const val D3D10_MESSAGE_ID_GSSETCONSTANTBUFFERS_UNBINDDELETINGOBJECT: Int = 39

const val D3D10_MESSAGE_ID_GSSETSAMPLERS_UNBINDDELETINGOBJECT: Int = 40

const val D3D10_MESSAGE_ID_SOSETTARGETS_UNBINDDELETINGOBJECT: Int = 41

const val D3D10_MESSAGE_ID_PSSETSHADER_UNBINDDELETINGOBJECT: Int = 42

const val D3D10_MESSAGE_ID_PSSETSHADERRESOURCES_UNBINDDELETINGOBJECT: Int = 43

const val D3D10_MESSAGE_ID_PSSETCONSTANTBUFFERS_UNBINDDELETINGOBJECT: Int = 44

const val D3D10_MESSAGE_ID_PSSETSAMPLERS_UNBINDDELETINGOBJECT: Int = 45

const val D3D10_MESSAGE_ID_RSSETSTATE_UNBINDDELETINGOBJECT: Int = 46

const val D3D10_MESSAGE_ID_OMSETBLENDSTATE_UNBINDDELETINGOBJECT: Int = 47

const val D3D10_MESSAGE_ID_OMSETDEPTHSTENCILSTATE_UNBINDDELETINGOBJECT: Int = 48

const val D3D10_MESSAGE_ID_OMSETRENDERTARGETS_UNBINDDELETINGOBJECT: Int = 49

const val D3D10_MESSAGE_ID_SETPREDICATION_UNBINDDELETINGOBJECT: Int = 50

const val D3D10_MESSAGE_ID_GETPRIVATEDATA_MOREDATA: Int = 51

const val D3D10_MESSAGE_ID_SETPRIVATEDATA_INVALIDFREEDATA: Int = 52

const val D3D10_MESSAGE_ID_SETPRIVATEDATA_INVALIDIUNKNOWN: Int = 53

const val D3D10_MESSAGE_ID_SETPRIVATEDATA_INVALIDFLAGS: Int = 54

const val D3D10_MESSAGE_ID_SETPRIVATEDATA_CHANGINGPARAMS: Int = 55

const val D3D10_MESSAGE_ID_SETPRIVATEDATA_OUTOFMEMORY: Int = 56

const val D3D10_MESSAGE_ID_CREATEBUFFER_UNRECOGNIZEDFORMAT: Int = 57

const val D3D10_MESSAGE_ID_CREATEBUFFER_INVALIDSAMPLES: Int = 58

const val D3D10_MESSAGE_ID_CREATEBUFFER_UNRECOGNIZEDUSAGE: Int = 59

const val D3D10_MESSAGE_ID_CREATEBUFFER_UNRECOGNIZEDBINDFLAGS: Int = 60

const val D3D10_MESSAGE_ID_CREATEBUFFER_UNRECOGNIZEDCPUACCESSFLAGS: Int = 61

const val D3D10_MESSAGE_ID_CREATEBUFFER_UNRECOGNIZEDMISCFLAGS: Int = 62

const val D3D10_MESSAGE_ID_CREATEBUFFER_INVALIDCPUACCESSFLAGS: Int = 63

const val D3D10_MESSAGE_ID_CREATEBUFFER_INVALIDBINDFLAGS: Int = 64

const val D3D10_MESSAGE_ID_CREATEBUFFER_INVALIDINITIALDATA: Int = 65

const val D3D10_MESSAGE_ID_CREATEBUFFER_INVALIDDIMENSIONS: Int = 66

const val D3D10_MESSAGE_ID_CREATEBUFFER_INVALIDMIPLEVELS: Int = 67

const val D3D10_MESSAGE_ID_CREATEBUFFER_INVALIDMISCFLAGS: Int = 68

const val D3D10_MESSAGE_ID_CREATEBUFFER_INVALIDARG_RETURN: Int = 69

const val D3D10_MESSAGE_ID_CREATEBUFFER_OUTOFMEMORY_RETURN: Int = 70

const val D3D10_MESSAGE_ID_CREATEBUFFER_NULLDESC: Int = 71

const val D3D10_MESSAGE_ID_CREATEBUFFER_INVALIDCONSTANTBUFFERBINDINGS: Int = 72

const val D3D10_MESSAGE_ID_CREATEBUFFER_LARGEALLOCATION: Int = 73

const val D3D10_MESSAGE_ID_CREATETEXTURE1D_UNRECOGNIZEDFORMAT: Int = 74

const val D3D10_MESSAGE_ID_CREATETEXTURE1D_UNSUPPORTEDFORMAT: Int = 75

const val D3D10_MESSAGE_ID_CREATETEXTURE1D_INVALIDSAMPLES: Int = 76

const val D3D10_MESSAGE_ID_CREATETEXTURE1D_UNRECOGNIZEDUSAGE: Int = 77

const val D3D10_MESSAGE_ID_CREATETEXTURE1D_UNRECOGNIZEDBINDFLAGS: Int = 78

const val D3D10_MESSAGE_ID_CREATETEXTURE1D_UNRECOGNIZEDCPUACCESSFLAGS: Int = 79

const val D3D10_MESSAGE_ID_CREATETEXTURE1D_UNRECOGNIZEDMISCFLAGS: Int = 80

const val D3D10_MESSAGE_ID_CREATETEXTURE1D_INVALIDCPUACCESSFLAGS: Int = 81

const val D3D10_MESSAGE_ID_CREATETEXTURE1D_INVALIDBINDFLAGS: Int = 82

const val D3D10_MESSAGE_ID_CREATETEXTURE1D_INVALIDINITIALDATA: Int = 83

const val D3D10_MESSAGE_ID_CREATETEXTURE1D_INVALIDDIMENSIONS: Int = 84

const val D3D10_MESSAGE_ID_CREATETEXTURE1D_INVALIDMIPLEVELS: Int = 85

const val D3D10_MESSAGE_ID_CREATETEXTURE1D_INVALIDMISCFLAGS: Int = 86

const val D3D10_MESSAGE_ID_CREATETEXTURE1D_INVALIDARG_RETURN: Int = 87

const val D3D10_MESSAGE_ID_CREATETEXTURE1D_OUTOFMEMORY_RETURN: Int = 88

const val D3D10_MESSAGE_ID_CREATETEXTURE1D_NULLDESC: Int = 89

const val D3D10_MESSAGE_ID_CREATETEXTURE1D_LARGEALLOCATION: Int = 90

const val D3D10_MESSAGE_ID_CREATETEXTURE2D_UNRECOGNIZEDFORMAT: Int = 91

const val D3D10_MESSAGE_ID_CREATETEXTURE2D_UNSUPPORTEDFORMAT: Int = 92

const val D3D10_MESSAGE_ID_CREATETEXTURE2D_INVALIDSAMPLES: Int = 93

const val D3D10_MESSAGE_ID_CREATETEXTURE2D_UNRECOGNIZEDUSAGE: Int = 94

const val D3D10_MESSAGE_ID_CREATETEXTURE2D_UNRECOGNIZEDBINDFLAGS: Int = 95

const val D3D10_MESSAGE_ID_CREATETEXTURE2D_UNRECOGNIZEDCPUACCESSFLAGS: Int = 96

const val D3D10_MESSAGE_ID_CREATETEXTURE2D_UNRECOGNIZEDMISCFLAGS: Int = 97

const val D3D10_MESSAGE_ID_CREATETEXTURE2D_INVALIDCPUACCESSFLAGS: Int = 98

const val D3D10_MESSAGE_ID_CREATETEXTURE2D_INVALIDBINDFLAGS: Int = 99

const val D3D10_MESSAGE_ID_CREATETEXTURE2D_INVALIDINITIALDATA: Int = 100

const val D3D10_MESSAGE_ID_CREATETEXTURE2D_INVALIDDIMENSIONS: Int = 101

const val D3D10_MESSAGE_ID_CREATETEXTURE2D_INVALIDMIPLEVELS: Int = 102

const val D3D10_MESSAGE_ID_CREATETEXTURE2D_INVALIDMISCFLAGS: Int = 103

const val D3D10_MESSAGE_ID_CREATETEXTURE2D_INVALIDARG_RETURN: Int = 104

const val D3D10_MESSAGE_ID_CREATETEXTURE2D_OUTOFMEMORY_RETURN: Int = 105

const val D3D10_MESSAGE_ID_CREATETEXTURE2D_NULLDESC: Int = 106

const val D3D10_MESSAGE_ID_CREATETEXTURE2D_LARGEALLOCATION: Int = 107

const val D3D10_MESSAGE_ID_CREATETEXTURE3D_UNRECOGNIZEDFORMAT: Int = 108

const val D3D10_MESSAGE_ID_CREATETEXTURE3D_UNSUPPORTEDFORMAT: Int = 109

const val D3D10_MESSAGE_ID_CREATETEXTURE3D_INVALIDSAMPLES: Int = 110

const val D3D10_MESSAGE_ID_CREATETEXTURE3D_UNRECOGNIZEDUSAGE: Int = 111

const val D3D10_MESSAGE_ID_CREATETEXTURE3D_UNRECOGNIZEDBINDFLAGS: Int = 112

const val D3D10_MESSAGE_ID_CREATETEXTURE3D_UNRECOGNIZEDCPUACCESSFLAGS: Int = 113

const val D3D10_MESSAGE_ID_CREATETEXTURE3D_UNRECOGNIZEDMISCFLAGS: Int = 114

const val D3D10_MESSAGE_ID_CREATETEXTURE3D_INVALIDCPUACCESSFLAGS: Int = 115

const val D3D10_MESSAGE_ID_CREATETEXTURE3D_INVALIDBINDFLAGS: Int = 116

const val D3D10_MESSAGE_ID_CREATETEXTURE3D_INVALIDINITIALDATA: Int = 117

const val D3D10_MESSAGE_ID_CREATETEXTURE3D_INVALIDDIMENSIONS: Int = 118

const val D3D10_MESSAGE_ID_CREATETEXTURE3D_INVALIDMIPLEVELS: Int = 119

const val D3D10_MESSAGE_ID_CREATETEXTURE3D_INVALIDMISCFLAGS: Int = 120

const val D3D10_MESSAGE_ID_CREATETEXTURE3D_INVALIDARG_RETURN: Int = 121

const val D3D10_MESSAGE_ID_CREATETEXTURE3D_OUTOFMEMORY_RETURN: Int = 122

const val D3D10_MESSAGE_ID_CREATETEXTURE3D_NULLDESC: Int = 123

const val D3D10_MESSAGE_ID_CREATETEXTURE3D_LARGEALLOCATION: Int = 124

const val D3D10_MESSAGE_ID_CREATESHADERRESOURCEVIEW_UNRECOGNIZEDFORMAT: Int = 125

const val D3D10_MESSAGE_ID_CREATESHADERRESOURCEVIEW_INVALIDDESC: Int = 126

const val D3D10_MESSAGE_ID_CREATESHADERRESOURCEVIEW_INVALIDFORMAT: Int = 127

const val D3D10_MESSAGE_ID_CREATESHADERRESOURCEVIEW_INVALIDDIMENSIONS: Int = 128

const val D3D10_MESSAGE_ID_CREATESHADERRESOURCEVIEW_INVALIDRESOURCE: Int = 129

const val D3D10_MESSAGE_ID_CREATESHADERRESOURCEVIEW_TOOMANYOBJECTS: Int = 130

const val D3D10_MESSAGE_ID_CREATESHADERRESOURCEVIEW_INVALIDARG_RETURN: Int = 131

const val D3D10_MESSAGE_ID_CREATESHADERRESOURCEVIEW_OUTOFMEMORY_RETURN: Int = 132

const val D3D10_MESSAGE_ID_CREATERENDERTARGETVIEW_UNRECOGNIZEDFORMAT: Int = 133

const val D3D10_MESSAGE_ID_CREATERENDERTARGETVIEW_UNSUPPORTEDFORMAT: Int = 134

const val D3D10_MESSAGE_ID_CREATERENDERTARGETVIEW_INVALIDDESC: Int = 135

const val D3D10_MESSAGE_ID_CREATERENDERTARGETVIEW_INVALIDFORMAT: Int = 136

const val D3D10_MESSAGE_ID_CREATERENDERTARGETVIEW_INVALIDDIMENSIONS: Int = 137

const val D3D10_MESSAGE_ID_CREATERENDERTARGETVIEW_INVALIDRESOURCE: Int = 138

const val D3D10_MESSAGE_ID_CREATERENDERTARGETVIEW_TOOMANYOBJECTS: Int = 139

const val D3D10_MESSAGE_ID_CREATERENDERTARGETVIEW_INVALIDARG_RETURN: Int = 140

const val D3D10_MESSAGE_ID_CREATERENDERTARGETVIEW_OUTOFMEMORY_RETURN: Int = 141

const val D3D10_MESSAGE_ID_CREATEDEPTHSTENCILVIEW_UNRECOGNIZEDFORMAT: Int = 142

const val D3D10_MESSAGE_ID_CREATEDEPTHSTENCILVIEW_INVALIDDESC: Int = 143

const val D3D10_MESSAGE_ID_CREATEDEPTHSTENCILVIEW_INVALIDFORMAT: Int = 144

const val D3D10_MESSAGE_ID_CREATEDEPTHSTENCILVIEW_INVALIDDIMENSIONS: Int = 145

const val D3D10_MESSAGE_ID_CREATEDEPTHSTENCILVIEW_INVALIDRESOURCE: Int = 146

const val D3D10_MESSAGE_ID_CREATEDEPTHSTENCILVIEW_TOOMANYOBJECTS: Int = 147

const val D3D10_MESSAGE_ID_CREATEDEPTHSTENCILVIEW_INVALIDARG_RETURN: Int = 148

const val D3D10_MESSAGE_ID_CREATEDEPTHSTENCILVIEW_OUTOFMEMORY_RETURN: Int = 149

const val D3D10_MESSAGE_ID_CREATEINPUTLAYOUT_OUTOFMEMORY: Int = 150

const val D3D10_MESSAGE_ID_CREATEINPUTLAYOUT_TOOMANYELEMENTS: Int = 151

const val D3D10_MESSAGE_ID_CREATEINPUTLAYOUT_INVALIDFORMAT: Int = 152

const val D3D10_MESSAGE_ID_CREATEINPUTLAYOUT_INCOMPATIBLEFORMAT: Int = 153

const val D3D10_MESSAGE_ID_CREATEINPUTLAYOUT_INVALIDSLOT: Int = 154

const val D3D10_MESSAGE_ID_CREATEINPUTLAYOUT_INVALIDINPUTSLOTCLASS: Int = 155

const val D3D10_MESSAGE_ID_CREATEINPUTLAYOUT_STEPRATESLOTCLASSMISMATCH: Int = 156

const val D3D10_MESSAGE_ID_CREATEINPUTLAYOUT_INVALIDSLOTCLASSCHANGE: Int = 157

const val D3D10_MESSAGE_ID_CREATEINPUTLAYOUT_INVALIDSTEPRATECHANGE: Int = 158

const val D3D10_MESSAGE_ID_CREATEINPUTLAYOUT_INVALIDALIGNMENT: Int = 159

const val D3D10_MESSAGE_ID_CREATEINPUTLAYOUT_DUPLICATESEMANTIC: Int = 160

const val D3D10_MESSAGE_ID_CREATEINPUTLAYOUT_UNPARSEABLEINPUTSIGNATURE: Int = 161

const val D3D10_MESSAGE_ID_CREATEINPUTLAYOUT_NULLSEMANTIC: Int = 162

const val D3D10_MESSAGE_ID_CREATEINPUTLAYOUT_MISSINGELEMENT: Int = 163

const val D3D10_MESSAGE_ID_CREATEINPUTLAYOUT_NULLDESC: Int = 164

const val D3D10_MESSAGE_ID_CREATEVERTEXSHADER_OUTOFMEMORY: Int = 165

const val D3D10_MESSAGE_ID_CREATEVERTEXSHADER_INVALIDSHADERBYTECODE: Int = 166

const val D3D10_MESSAGE_ID_CREATEVERTEXSHADER_INVALIDSHADERTYPE: Int = 167

const val D3D10_MESSAGE_ID_CREATEGEOMETRYSHADER_OUTOFMEMORY: Int = 168

const val D3D10_MESSAGE_ID_CREATEGEOMETRYSHADER_INVALIDSHADERBYTECODE: Int = 169

const val D3D10_MESSAGE_ID_CREATEGEOMETRYSHADER_INVALIDSHADERTYPE: Int = 170

const val D3D10_MESSAGE_ID_CREATEGEOMETRYSHADERWITHSTREAMOUTPUT_OUTOFMEMORY: Int = 171

const val D3D10_MESSAGE_ID_CREATEGEOMETRYSHADERWITHSTREAMOUTPUT_INVALIDSHADERBYTECODE: Int = 172

const val D3D10_MESSAGE_ID_CREATEGEOMETRYSHADERWITHSTREAMOUTPUT_INVALIDSHADERTYPE: Int = 173

const val D3D10_MESSAGE_ID_CREATEGEOMETRYSHADERWITHSTREAMOUTPUT_INVALIDNUMENTRIES: Int = 174

const val D3D10_MESSAGE_ID_CREATEGEOMETRYSHADERWITHSTREAMOUTPUT_OUTPUTSTREAMSTRIDEUNUSED: Int = 175

const val D3D10_MESSAGE_ID_CREATEGEOMETRYSHADERWITHSTREAMOUTPUT_UNEXPECTEDDECL: Int = 176

const val D3D10_MESSAGE_ID_CREATEGEOMETRYSHADERWITHSTREAMOUTPUT_EXPECTEDDECL: Int = 177

const val D3D10_MESSAGE_ID_CREATEGEOMETRYSHADERWITHSTREAMOUTPUT_OUTPUTSLOT0EXPECTED: Int = 178

const val D3D10_MESSAGE_ID_CREATEGEOMETRYSHADERWITHSTREAMOUTPUT_INVALIDOUTPUTSLOT: Int = 179

const val D3D10_MESSAGE_ID_CREATEGEOMETRYSHADERWITHSTREAMOUTPUT_ONLYONEELEMENTPERSLOT: Int = 180

const val D3D10_MESSAGE_ID_CREATEGEOMETRYSHADERWITHSTREAMOUTPUT_INVALIDCOMPONENTCOUNT: Int = 181

const val D3D10_MESSAGE_ID_CREATEGEOMETRYSHADERWITHSTREAMOUTPUT_INVALIDSTARTCOMPONENTANDCOMPONENTCOUNT: Int = 182

const val D3D10_MESSAGE_ID_CREATEGEOMETRYSHADERWITHSTREAMOUTPUT_INVALIDGAPDEFINITION: Int = 183

const val D3D10_MESSAGE_ID_CREATEGEOMETRYSHADERWITHSTREAMOUTPUT_REPEATEDOUTPUT: Int = 184

const val D3D10_MESSAGE_ID_CREATEGEOMETRYSHADERWITHSTREAMOUTPUT_INVALIDOUTPUTSTREAMSTRIDE: Int = 185

const val D3D10_MESSAGE_ID_CREATEGEOMETRYSHADERWITHSTREAMOUTPUT_MISSINGSEMANTIC: Int = 186

const val D3D10_MESSAGE_ID_CREATEGEOMETRYSHADERWITHSTREAMOUTPUT_MASKMISMATCH: Int = 187

const val D3D10_MESSAGE_ID_CREATEGEOMETRYSHADERWITHSTREAMOUTPUT_CANTHAVEONLYGAPS: Int = 188

const val D3D10_MESSAGE_ID_CREATEGEOMETRYSHADERWITHSTREAMOUTPUT_DECLTOOCOMPLEX: Int = 189

const val D3D10_MESSAGE_ID_CREATEGEOMETRYSHADERWITHSTREAMOUTPUT_MISSINGOUTPUTSIGNATURE: Int = 190

const val D3D10_MESSAGE_ID_CREATEPIXELSHADER_OUTOFMEMORY: Int = 191

const val D3D10_MESSAGE_ID_CREATEPIXELSHADER_INVALIDSHADERBYTECODE: Int = 192

const val D3D10_MESSAGE_ID_CREATEPIXELSHADER_INVALIDSHADERTYPE: Int = 193

const val D3D10_MESSAGE_ID_CREATERASTERIZERSTATE_INVALIDFILLMODE: Int = 194

const val D3D10_MESSAGE_ID_CREATERASTERIZERSTATE_INVALIDCULLMODE: Int = 195

const val D3D10_MESSAGE_ID_CREATERASTERIZERSTATE_INVALIDDEPTHBIASCLAMP: Int = 196

const val D3D10_MESSAGE_ID_CREATERASTERIZERSTATE_INVALIDSLOPESCALEDDEPTHBIAS: Int = 197

const val D3D10_MESSAGE_ID_CREATERASTERIZERSTATE_TOOMANYOBJECTS: Int = 198

const val D3D10_MESSAGE_ID_CREATERASTERIZERSTATE_NULLDESC: Int = 199

const val D3D10_MESSAGE_ID_CREATEDEPTHSTENCILSTATE_INVALIDDEPTHWRITEMASK: Int = 200

const val D3D10_MESSAGE_ID_CREATEDEPTHSTENCILSTATE_INVALIDDEPTHFUNC: Int = 201

const val D3D10_MESSAGE_ID_CREATEDEPTHSTENCILSTATE_INVALIDFRONTFACESTENCILFAILOP: Int = 202

const val D3D10_MESSAGE_ID_CREATEDEPTHSTENCILSTATE_INVALIDFRONTFACESTENCILZFAILOP: Int = 203

const val D3D10_MESSAGE_ID_CREATEDEPTHSTENCILSTATE_INVALIDFRONTFACESTENCILPASSOP: Int = 204

const val D3D10_MESSAGE_ID_CREATEDEPTHSTENCILSTATE_INVALIDFRONTFACESTENCILFUNC: Int = 205

const val D3D10_MESSAGE_ID_CREATEDEPTHSTENCILSTATE_INVALIDBACKFACESTENCILFAILOP: Int = 206

const val D3D10_MESSAGE_ID_CREATEDEPTHSTENCILSTATE_INVALIDBACKFACESTENCILZFAILOP: Int = 207

const val D3D10_MESSAGE_ID_CREATEDEPTHSTENCILSTATE_INVALIDBACKFACESTENCILPASSOP: Int = 208

const val D3D10_MESSAGE_ID_CREATEDEPTHSTENCILSTATE_INVALIDBACKFACESTENCILFUNC: Int = 209

const val D3D10_MESSAGE_ID_CREATEDEPTHSTENCILSTATE_TOOMANYOBJECTS: Int = 210

const val D3D10_MESSAGE_ID_CREATEDEPTHSTENCILSTATE_NULLDESC: Int = 211

const val D3D10_MESSAGE_ID_CREATEBLENDSTATE_INVALIDSRCBLEND: Int = 212

const val D3D10_MESSAGE_ID_CREATEBLENDSTATE_INVALIDDESTBLEND: Int = 213

const val D3D10_MESSAGE_ID_CREATEBLENDSTATE_INVALIDBLENDOP: Int = 214

const val D3D10_MESSAGE_ID_CREATEBLENDSTATE_INVALIDSRCBLENDALPHA: Int = 215

const val D3D10_MESSAGE_ID_CREATEBLENDSTATE_INVALIDDESTBLENDALPHA: Int = 216

const val D3D10_MESSAGE_ID_CREATEBLENDSTATE_INVALIDBLENDOPALPHA: Int = 217

const val D3D10_MESSAGE_ID_CREATEBLENDSTATE_INVALIDRENDERTARGETWRITEMASK: Int = 218

const val D3D10_MESSAGE_ID_CREATEBLENDSTATE_TOOMANYOBJECTS: Int = 219

const val D3D10_MESSAGE_ID_CREATEBLENDSTATE_NULLDESC: Int = 220

const val D3D10_MESSAGE_ID_CREATESAMPLERSTATE_INVALIDFILTER: Int = 221

const val D3D10_MESSAGE_ID_CREATESAMPLERSTATE_INVALIDADDRESSU: Int = 222

const val D3D10_MESSAGE_ID_CREATESAMPLERSTATE_INVALIDADDRESSV: Int = 223

const val D3D10_MESSAGE_ID_CREATESAMPLERSTATE_INVALIDADDRESSW: Int = 224

const val D3D10_MESSAGE_ID_CREATESAMPLERSTATE_INVALIDMIPLODBIAS: Int = 225

const val D3D10_MESSAGE_ID_CREATESAMPLERSTATE_INVALIDMAXANISOTROPY: Int = 226

const val D3D10_MESSAGE_ID_CREATESAMPLERSTATE_INVALIDCOMPARISONFUNC: Int = 227

const val D3D10_MESSAGE_ID_CREATESAMPLERSTATE_INVALIDMINLOD: Int = 228

const val D3D10_MESSAGE_ID_CREATESAMPLERSTATE_INVALIDMAXLOD: Int = 229

const val D3D10_MESSAGE_ID_CREATESAMPLERSTATE_TOOMANYOBJECTS: Int = 230

const val D3D10_MESSAGE_ID_CREATESAMPLERSTATE_NULLDESC: Int = 231

const val D3D10_MESSAGE_ID_CREATEQUERYORPREDICATE_INVALIDQUERY: Int = 232

const val D3D10_MESSAGE_ID_CREATEQUERYORPREDICATE_INVALIDMISCFLAGS: Int = 233

const val D3D10_MESSAGE_ID_CREATEQUERYORPREDICATE_UNEXPECTEDMISCFLAG: Int = 234

const val D3D10_MESSAGE_ID_CREATEQUERYORPREDICATE_NULLDESC: Int = 235

const val D3D10_MESSAGE_ID_DEVICE_IASETPRIMITIVETOPOLOGY_TOPOLOGY_UNRECOGNIZED: Int = 236

const val D3D10_MESSAGE_ID_DEVICE_IASETPRIMITIVETOPOLOGY_TOPOLOGY_UNDEFINED: Int = 237

const val D3D10_MESSAGE_ID_IASETVERTEXBUFFERS_INVALIDBUFFER: Int = 238

const val D3D10_MESSAGE_ID_DEVICE_IASETVERTEXBUFFERS_OFFSET_TOO_LARGE: Int = 239

const val D3D10_MESSAGE_ID_DEVICE_IASETVERTEXBUFFERS_BUFFERS_EMPTY: Int = 240

const val D3D10_MESSAGE_ID_IASETINDEXBUFFER_INVALIDBUFFER: Int = 241

const val D3D10_MESSAGE_ID_DEVICE_IASETINDEXBUFFER_FORMAT_INVALID: Int = 242

const val D3D10_MESSAGE_ID_DEVICE_IASETINDEXBUFFER_OFFSET_TOO_LARGE: Int = 243

const val D3D10_MESSAGE_ID_DEVICE_IASETINDEXBUFFER_OFFSET_UNALIGNED: Int = 244

const val D3D10_MESSAGE_ID_DEVICE_VSSETSHADERRESOURCES_VIEWS_EMPTY: Int = 245

const val D3D10_MESSAGE_ID_VSSETCONSTANTBUFFERS_INVALIDBUFFER: Int = 246

const val D3D10_MESSAGE_ID_DEVICE_VSSETCONSTANTBUFFERS_BUFFERS_EMPTY: Int = 247

const val D3D10_MESSAGE_ID_DEVICE_VSSETSAMPLERS_SAMPLERS_EMPTY: Int = 248

const val D3D10_MESSAGE_ID_DEVICE_GSSETSHADERRESOURCES_VIEWS_EMPTY: Int = 249

const val D3D10_MESSAGE_ID_GSSETCONSTANTBUFFERS_INVALIDBUFFER: Int = 250

const val D3D10_MESSAGE_ID_DEVICE_GSSETCONSTANTBUFFERS_BUFFERS_EMPTY: Int = 251

const val D3D10_MESSAGE_ID_DEVICE_GSSETSAMPLERS_SAMPLERS_EMPTY: Int = 252

const val D3D10_MESSAGE_ID_SOSETTARGETS_INVALIDBUFFER: Int = 253

const val D3D10_MESSAGE_ID_DEVICE_SOSETTARGETS_OFFSET_UNALIGNED: Int = 254

const val D3D10_MESSAGE_ID_DEVICE_PSSETSHADERRESOURCES_VIEWS_EMPTY: Int = 255

const val D3D10_MESSAGE_ID_PSSETCONSTANTBUFFERS_INVALIDBUFFER: Int = 256

const val D3D10_MESSAGE_ID_DEVICE_PSSETCONSTANTBUFFERS_BUFFERS_EMPTY: Int = 257

const val D3D10_MESSAGE_ID_DEVICE_PSSETSAMPLERS_SAMPLERS_EMPTY: Int = 258

const val D3D10_MESSAGE_ID_DEVICE_RSSETVIEWPORTS_INVALIDVIEWPORT: Int = 259

const val D3D10_MESSAGE_ID_DEVICE_RSSETSCISSORRECTS_INVALIDSCISSOR: Int = 260

const val D3D10_MESSAGE_ID_CLEARRENDERTARGETVIEW_DENORMFLUSH: Int = 261

const val D3D10_MESSAGE_ID_CLEARDEPTHSTENCILVIEW_DENORMFLUSH: Int = 262

const val D3D10_MESSAGE_ID_CLEARDEPTHSTENCILVIEW_INVALID: Int = 263

const val D3D10_MESSAGE_ID_DEVICE_IAGETVERTEXBUFFERS_BUFFERS_EMPTY: Int = 264

const val D3D10_MESSAGE_ID_DEVICE_VSGETSHADERRESOURCES_VIEWS_EMPTY: Int = 265

const val D3D10_MESSAGE_ID_DEVICE_VSGETCONSTANTBUFFERS_BUFFERS_EMPTY: Int = 266

const val D3D10_MESSAGE_ID_DEVICE_VSGETSAMPLERS_SAMPLERS_EMPTY: Int = 267

const val D3D10_MESSAGE_ID_DEVICE_GSGETSHADERRESOURCES_VIEWS_EMPTY: Int = 268

const val D3D10_MESSAGE_ID_DEVICE_GSGETCONSTANTBUFFERS_BUFFERS_EMPTY: Int = 269

const val D3D10_MESSAGE_ID_DEVICE_GSGETSAMPLERS_SAMPLERS_EMPTY: Int = 270

const val D3D10_MESSAGE_ID_DEVICE_SOGETTARGETS_BUFFERS_EMPTY: Int = 271

const val D3D10_MESSAGE_ID_DEVICE_PSGETSHADERRESOURCES_VIEWS_EMPTY: Int = 272

const val D3D10_MESSAGE_ID_DEVICE_PSGETCONSTANTBUFFERS_BUFFERS_EMPTY: Int = 273

const val D3D10_MESSAGE_ID_DEVICE_PSGETSAMPLERS_SAMPLERS_EMPTY: Int = 274

const val D3D10_MESSAGE_ID_DEVICE_RSGETVIEWPORTS_VIEWPORTS_EMPTY: Int = 275

const val D3D10_MESSAGE_ID_DEVICE_RSGETSCISSORRECTS_RECTS_EMPTY: Int = 276

const val D3D10_MESSAGE_ID_DEVICE_GENERATEMIPS_RESOURCE_INVALID: Int = 277

const val D3D10_MESSAGE_ID_COPYSUBRESOURCEREGION_INVALIDDESTINATIONSUBRESOURCE: Int = 278

const val D3D10_MESSAGE_ID_COPYSUBRESOURCEREGION_INVALIDSOURCESUBRESOURCE: Int = 279

const val D3D10_MESSAGE_ID_COPYSUBRESOURCEREGION_INVALIDSOURCEBOX: Int = 280

const val D3D10_MESSAGE_ID_COPYSUBRESOURCEREGION_INVALIDSOURCE: Int = 281

const val D3D10_MESSAGE_ID_COPYSUBRESOURCEREGION_INVALIDDESTINATIONSTATE: Int = 282

const val D3D10_MESSAGE_ID_COPYSUBRESOURCEREGION_INVALIDSOURCESTATE: Int = 283

const val D3D10_MESSAGE_ID_COPYRESOURCE_INVALIDSOURCE: Int = 284

const val D3D10_MESSAGE_ID_COPYRESOURCE_INVALIDDESTINATIONSTATE: Int = 285

const val D3D10_MESSAGE_ID_COPYRESOURCE_INVALIDSOURCESTATE: Int = 286

const val D3D10_MESSAGE_ID_UPDATESUBRESOURCE_INVALIDDESTINATIONSUBRESOURCE: Int = 287

const val D3D10_MESSAGE_ID_UPDATESUBRESOURCE_INVALIDDESTINATIONBOX: Int = 288

const val D3D10_MESSAGE_ID_UPDATESUBRESOURCE_INVALIDDESTINATIONSTATE: Int = 289

const val D3D10_MESSAGE_ID_DEVICE_RESOLVESUBRESOURCE_DESTINATION_INVALID: Int = 290

const val D3D10_MESSAGE_ID_DEVICE_RESOLVESUBRESOURCE_DESTINATION_SUBRESOURCE_INVALID: Int = 291

const val D3D10_MESSAGE_ID_DEVICE_RESOLVESUBRESOURCE_SOURCE_INVALID: Int = 292

const val D3D10_MESSAGE_ID_DEVICE_RESOLVESUBRESOURCE_SOURCE_SUBRESOURCE_INVALID: Int = 293

const val D3D10_MESSAGE_ID_DEVICE_RESOLVESUBRESOURCE_FORMAT_INVALID: Int = 294

const val D3D10_MESSAGE_ID_BUFFER_MAP_INVALIDMAPTYPE: Int = 295

const val D3D10_MESSAGE_ID_BUFFER_MAP_INVALIDFLAGS: Int = 296

const val D3D10_MESSAGE_ID_BUFFER_MAP_ALREADYMAPPED: Int = 297

const val D3D10_MESSAGE_ID_BUFFER_MAP_DEVICEREMOVED_RETURN: Int = 298

const val D3D10_MESSAGE_ID_BUFFER_UNMAP_NOTMAPPED: Int = 299

const val D3D10_MESSAGE_ID_TEXTURE1D_MAP_INVALIDMAPTYPE: Int = 300

const val D3D10_MESSAGE_ID_TEXTURE1D_MAP_INVALIDSUBRESOURCE: Int = 301

const val D3D10_MESSAGE_ID_TEXTURE1D_MAP_INVALIDFLAGS: Int = 302

const val D3D10_MESSAGE_ID_TEXTURE1D_MAP_ALREADYMAPPED: Int = 303

const val D3D10_MESSAGE_ID_TEXTURE1D_MAP_DEVICEREMOVED_RETURN: Int = 304

const val D3D10_MESSAGE_ID_TEXTURE1D_UNMAP_INVALIDSUBRESOURCE: Int = 305

const val D3D10_MESSAGE_ID_TEXTURE1D_UNMAP_NOTMAPPED: Int = 306

const val D3D10_MESSAGE_ID_TEXTURE2D_MAP_INVALIDMAPTYPE: Int = 307

const val D3D10_MESSAGE_ID_TEXTURE2D_MAP_INVALIDSUBRESOURCE: Int = 308

const val D3D10_MESSAGE_ID_TEXTURE2D_MAP_INVALIDFLAGS: Int = 309

const val D3D10_MESSAGE_ID_TEXTURE2D_MAP_ALREADYMAPPED: Int = 310

const val D3D10_MESSAGE_ID_TEXTURE2D_MAP_DEVICEREMOVED_RETURN: Int = 311

const val D3D10_MESSAGE_ID_TEXTURE2D_UNMAP_INVALIDSUBRESOURCE: Int = 312

const val D3D10_MESSAGE_ID_TEXTURE2D_UNMAP_NOTMAPPED: Int = 313

const val D3D10_MESSAGE_ID_TEXTURE3D_MAP_INVALIDMAPTYPE: Int = 314

const val D3D10_MESSAGE_ID_TEXTURE3D_MAP_INVALIDSUBRESOURCE: Int = 315

const val D3D10_MESSAGE_ID_TEXTURE3D_MAP_INVALIDFLAGS: Int = 316

const val D3D10_MESSAGE_ID_TEXTURE3D_MAP_ALREADYMAPPED: Int = 317

const val D3D10_MESSAGE_ID_TEXTURE3D_MAP_DEVICEREMOVED_RETURN: Int = 318

const val D3D10_MESSAGE_ID_TEXTURE3D_UNMAP_INVALIDSUBRESOURCE: Int = 319

const val D3D10_MESSAGE_ID_TEXTURE3D_UNMAP_NOTMAPPED: Int = 320

const val D3D10_MESSAGE_ID_CHECKFORMATSUPPORT_FORMAT_DEPRECATED: Int = 321

const val D3D10_MESSAGE_ID_CHECKMULTISAMPLEQUALITYLEVELS_FORMAT_DEPRECATED: Int = 322

const val D3D10_MESSAGE_ID_SETEXCEPTIONMODE_UNRECOGNIZEDFLAGS: Int = 323

const val D3D10_MESSAGE_ID_SETEXCEPTIONMODE_INVALIDARG_RETURN: Int = 324

const val D3D10_MESSAGE_ID_SETEXCEPTIONMODE_DEVICEREMOVED_RETURN: Int = 325

const val D3D10_MESSAGE_ID_REF_SIMULATING_INFINITELY_FAST_HARDWARE: Int = 326

const val D3D10_MESSAGE_ID_REF_THREADING_MODE: Int = 327

const val D3D10_MESSAGE_ID_REF_UMDRIVER_EXCEPTION: Int = 328

const val D3D10_MESSAGE_ID_REF_KMDRIVER_EXCEPTION: Int = 329

const val D3D10_MESSAGE_ID_REF_HARDWARE_EXCEPTION: Int = 330

const val D3D10_MESSAGE_ID_REF_ACCESSING_INDEXABLE_TEMP_OUT_OF_RANGE: Int = 331

const val D3D10_MESSAGE_ID_REF_PROBLEM_PARSING_SHADER: Int = 332

const val D3D10_MESSAGE_ID_REF_OUT_OF_MEMORY: Int = 333

const val D3D10_MESSAGE_ID_REF_INFO: Int = 334

const val D3D10_MESSAGE_ID_DEVICE_DRAW_VERTEXPOS_OVERFLOW: Int = 335

const val D3D10_MESSAGE_ID_DEVICE_DRAWINDEXED_INDEXPOS_OVERFLOW: Int = 336

const val D3D10_MESSAGE_ID_DEVICE_DRAWINSTANCED_VERTEXPOS_OVERFLOW: Int = 337

const val D3D10_MESSAGE_ID_DEVICE_DRAWINSTANCED_INSTANCEPOS_OVERFLOW: Int = 338

const val D3D10_MESSAGE_ID_DEVICE_DRAWINDEXEDINSTANCED_INSTANCEPOS_OVERFLOW: Int = 339

const val D3D10_MESSAGE_ID_DEVICE_DRAWINDEXEDINSTANCED_INDEXPOS_OVERFLOW: Int = 340

const val D3D10_MESSAGE_ID_DEVICE_DRAW_VERTEX_SHADER_NOT_SET: Int = 341

const val D3D10_MESSAGE_ID_DEVICE_SHADER_LINKAGE_SEMANTICNAME_NOT_FOUND: Int = 342

const val D3D10_MESSAGE_ID_DEVICE_SHADER_LINKAGE_REGISTERINDEX: Int = 343

const val D3D10_MESSAGE_ID_DEVICE_SHADER_LINKAGE_COMPONENTTYPE: Int = 344

const val D3D10_MESSAGE_ID_DEVICE_SHADER_LINKAGE_REGISTERMASK: Int = 345

const val D3D10_MESSAGE_ID_DEVICE_SHADER_LINKAGE_SYSTEMVALUE: Int = 346

const val D3D10_MESSAGE_ID_DEVICE_SHADER_LINKAGE_NEVERWRITTEN_ALWAYSREADS: Int = 347

const val D3D10_MESSAGE_ID_DEVICE_DRAW_VERTEX_BUFFER_NOT_SET: Int = 348

const val D3D10_MESSAGE_ID_DEVICE_DRAW_INPUTLAYOUT_NOT_SET: Int = 349

const val D3D10_MESSAGE_ID_DEVICE_DRAW_CONSTANT_BUFFER_NOT_SET: Int = 350

const val D3D10_MESSAGE_ID_DEVICE_DRAW_CONSTANT_BUFFER_TOO_SMALL: Int = 351

const val D3D10_MESSAGE_ID_DEVICE_DRAW_SAMPLER_NOT_SET: Int = 352

const val D3D10_MESSAGE_ID_DEVICE_DRAW_SHADERRESOURCEVIEW_NOT_SET: Int = 353

const val D3D10_MESSAGE_ID_DEVICE_DRAW_VIEW_DIMENSION_MISMATCH: Int = 354

const val D3D10_MESSAGE_ID_DEVICE_DRAW_VERTEX_BUFFER_STRIDE_TOO_SMALL: Int = 355

const val D3D10_MESSAGE_ID_DEVICE_DRAW_VERTEX_BUFFER_TOO_SMALL: Int = 356

const val D3D10_MESSAGE_ID_DEVICE_DRAW_INDEX_BUFFER_NOT_SET: Int = 357

const val D3D10_MESSAGE_ID_DEVICE_DRAW_INDEX_BUFFER_FORMAT_INVALID: Int = 358

const val D3D10_MESSAGE_ID_DEVICE_DRAW_INDEX_BUFFER_TOO_SMALL: Int = 359

const val D3D10_MESSAGE_ID_DEVICE_DRAW_GS_INPUT_PRIMITIVE_MISMATCH: Int = 360

const val D3D10_MESSAGE_ID_DEVICE_DRAW_RESOURCE_RETURN_TYPE_MISMATCH: Int = 361

const val D3D10_MESSAGE_ID_DEVICE_DRAW_POSITION_NOT_PRESENT: Int = 362

const val D3D10_MESSAGE_ID_DEVICE_DRAW_OUTPUT_STREAM_NOT_SET: Int = 363

const val D3D10_MESSAGE_ID_DEVICE_DRAW_BOUND_RESOURCE_MAPPED: Int = 364

const val D3D10_MESSAGE_ID_DEVICE_DRAW_INVALID_PRIMITIVETOPOLOGY: Int = 365

const val D3D10_MESSAGE_ID_DEVICE_DRAW_VERTEX_OFFSET_UNALIGNED: Int = 366

const val D3D10_MESSAGE_ID_DEVICE_DRAW_VERTEX_STRIDE_UNALIGNED: Int = 367

const val D3D10_MESSAGE_ID_DEVICE_DRAW_INDEX_OFFSET_UNALIGNED: Int = 368

const val D3D10_MESSAGE_ID_DEVICE_DRAW_OUTPUT_STREAM_OFFSET_UNALIGNED: Int = 369

const val D3D10_MESSAGE_ID_DEVICE_DRAW_RESOURCE_FORMAT_LD_UNSUPPORTED: Int = 370

const val D3D10_MESSAGE_ID_DEVICE_DRAW_RESOURCE_FORMAT_SAMPLE_UNSUPPORTED: Int = 371

const val D3D10_MESSAGE_ID_DEVICE_DRAW_RESOURCE_FORMAT_SAMPLE_C_UNSUPPORTED: Int = 372

const val D3D10_MESSAGE_ID_DEVICE_DRAW_RESOURCE_MULTISAMPLE_UNSUPPORTED: Int = 373

const val D3D10_MESSAGE_ID_DEVICE_DRAW_SO_TARGETS_BOUND_WITHOUT_SOURCE: Int = 374

const val D3D10_MESSAGE_ID_DEVICE_DRAW_SO_STRIDE_LARGER_THAN_BUFFER: Int = 375

const val D3D10_MESSAGE_ID_DEVICE_DRAW_OM_RENDER_TARGET_DOES_NOT_SUPPORT_BLENDING: Int = 376

const val D3D10_MESSAGE_ID_DEVICE_DRAW_OM_DUAL_SOURCE_BLENDING_CAN_ONLY_HAVE_RENDER_TARGET_0: Int = 377

const val D3D10_MESSAGE_ID_DEVICE_REMOVAL_PROCESS_AT_FAULT: Int = 378

const val D3D10_MESSAGE_ID_DEVICE_REMOVAL_PROCESS_POSSIBLY_AT_FAULT: Int = 379

const val D3D10_MESSAGE_ID_DEVICE_REMOVAL_PROCESS_NOT_AT_FAULT: Int = 380

const val D3D10_MESSAGE_ID_DEVICE_OPEN_SHARED_RESOURCE_INVALIDARG_RETURN: Int = 381

const val D3D10_MESSAGE_ID_DEVICE_OPEN_SHARED_RESOURCE_OUTOFMEMORY_RETURN: Int = 382

const val D3D10_MESSAGE_ID_DEVICE_OPEN_SHARED_RESOURCE_BADINTERFACE_RETURN: Int = 383

const val D3D10_MESSAGE_ID_DEVICE_DRAW_VIEWPORT_NOT_SET: Int = 384

const val D3D10_MESSAGE_ID_CREATEINPUTLAYOUT_TRAILING_DIGIT_IN_SEMANTIC: Int = 385

const val D3D10_MESSAGE_ID_CREATEGEOMETRYSHADERWITHSTREAMOUTPUT_TRAILING_DIGIT_IN_SEMANTIC: Int = 386

const val D3D10_MESSAGE_ID_DEVICE_RSSETVIEWPORTS_DENORMFLUSH: Int = 387

const val D3D10_MESSAGE_ID_OMSETRENDERTARGETS_INVALIDVIEW: Int = 388

const val D3D10_MESSAGE_ID_DEVICE_SETTEXTFILTERSIZE_INVALIDDIMENSIONS: Int = 389

const val D3D10_MESSAGE_ID_DEVICE_DRAW_SAMPLER_MISMATCH: Int = 390

const val D3D10_MESSAGE_ID_CREATEINPUTLAYOUT_TYPE_MISMATCH: Int = 391

const val D3D10_MESSAGE_ID_BLENDSTATE_GETDESC_LEGACY: Int = 392

const val D3D10_MESSAGE_ID_SHADERRESOURCEVIEW_GETDESC_LEGACY: Int = 393

const val D3D10_MESSAGE_ID_CREATEQUERY_OUTOFMEMORY_RETURN: Int = 394

const val D3D10_MESSAGE_ID_CREATEPREDICATE_OUTOFMEMORY_RETURN: Int = 395

const val D3D10_MESSAGE_ID_CREATECOUNTER_OUTOFRANGE_COUNTER: Int = 396

const val D3D10_MESSAGE_ID_CREATECOUNTER_SIMULTANEOUS_ACTIVE_COUNTERS_EXHAUSTED: Int = 397

const val D3D10_MESSAGE_ID_CREATECOUNTER_UNSUPPORTED_WELLKNOWN_COUNTER: Int = 398

const val D3D10_MESSAGE_ID_CREATECOUNTER_OUTOFMEMORY_RETURN: Int = 399

const val D3D10_MESSAGE_ID_CREATECOUNTER_NONEXCLUSIVE_RETURN: Int = 400

const val D3D10_MESSAGE_ID_CREATECOUNTER_NULLDESC: Int = 401

const val D3D10_MESSAGE_ID_CHECKCOUNTER_OUTOFRANGE_COUNTER: Int = 402

const val D3D10_MESSAGE_ID_CHECKCOUNTER_UNSUPPORTED_WELLKNOWN_COUNTER: Int = 403

const val D3D10_MESSAGE_ID_SETPREDICATION_INVALID_PREDICATE_STATE: Int = 404

const val D3D10_MESSAGE_ID_QUERY_BEGIN_UNSUPPORTED: Int = 405

const val D3D10_MESSAGE_ID_PREDICATE_BEGIN_DURING_PREDICATION: Int = 406

const val D3D10_MESSAGE_ID_QUERY_BEGIN_DUPLICATE: Int = 407

const val D3D10_MESSAGE_ID_QUERY_BEGIN_ABANDONING_PREVIOUS_RESULTS: Int = 408

const val D3D10_MESSAGE_ID_PREDICATE_END_DURING_PREDICATION: Int = 409

const val D3D10_MESSAGE_ID_QUERY_END_ABANDONING_PREVIOUS_RESULTS: Int = 410

const val D3D10_MESSAGE_ID_QUERY_END_WITHOUT_BEGIN: Int = 411

const val D3D10_MESSAGE_ID_QUERY_GETDATA_INVALID_DATASIZE: Int = 412

const val D3D10_MESSAGE_ID_QUERY_GETDATA_INVALID_FLAGS: Int = 413

const val D3D10_MESSAGE_ID_QUERY_GETDATA_INVALID_CALL: Int = 414

const val D3D10_MESSAGE_ID_DEVICE_DRAW_PS_OUTPUT_TYPE_MISMATCH: Int = 415

const val D3D10_MESSAGE_ID_DEVICE_DRAW_RESOURCE_FORMAT_GATHER_UNSUPPORTED: Int = 416

const val D3D10_MESSAGE_ID_DEVICE_DRAW_INVALID_USE_OF_CENTER_MULTISAMPLE_PATTERN: Int = 417

const val D3D10_MESSAGE_ID_DEVICE_IASETVERTEXBUFFERS_STRIDE_TOO_LARGE: Int = 418

const val D3D10_MESSAGE_ID_DEVICE_IASETVERTEXBUFFERS_INVALIDRANGE: Int = 419

const val D3D10_MESSAGE_ID_CREATEINPUTLAYOUT_EMPTY_LAYOUT: Int = 420

const val D3D10_MESSAGE_ID_DEVICE_DRAW_RESOURCE_SAMPLE_COUNT_MISMATCH: Int = 421

const val D3D10_MESSAGE_ID_LIVE_OBJECT_SUMMARY: Int = 422

const val D3D10_MESSAGE_ID_LIVE_BUFFER: Int = 423

const val D3D10_MESSAGE_ID_LIVE_TEXTURE1D: Int = 424

const val D3D10_MESSAGE_ID_LIVE_TEXTURE2D: Int = 425

const val D3D10_MESSAGE_ID_LIVE_TEXTURE3D: Int = 426

const val D3D10_MESSAGE_ID_LIVE_SHADERRESOURCEVIEW: Int = 427

const val D3D10_MESSAGE_ID_LIVE_RENDERTARGETVIEW: Int = 428

const val D3D10_MESSAGE_ID_LIVE_DEPTHSTENCILVIEW: Int = 429

const val D3D10_MESSAGE_ID_LIVE_VERTEXSHADER: Int = 430

const val D3D10_MESSAGE_ID_LIVE_GEOMETRYSHADER: Int = 431

const val D3D10_MESSAGE_ID_LIVE_PIXELSHADER: Int = 432

const val D3D10_MESSAGE_ID_LIVE_INPUTLAYOUT: Int = 433

const val D3D10_MESSAGE_ID_LIVE_SAMPLER: Int = 434

const val D3D10_MESSAGE_ID_LIVE_BLENDSTATE: Int = 435

const val D3D10_MESSAGE_ID_LIVE_DEPTHSTENCILSTATE: Int = 436

const val D3D10_MESSAGE_ID_LIVE_RASTERIZERSTATE: Int = 437

const val D3D10_MESSAGE_ID_LIVE_QUERY: Int = 438

const val D3D10_MESSAGE_ID_LIVE_PREDICATE: Int = 439

const val D3D10_MESSAGE_ID_LIVE_COUNTER: Int = 440

const val D3D10_MESSAGE_ID_LIVE_DEVICE: Int = 441

const val D3D10_MESSAGE_ID_LIVE_SWAPCHAIN: Int = 442

const val D3D10_MESSAGE_ID_D3D10_MESSAGES_END: Int = 443

const val D3D10_MESSAGE_ID_D3D10L9_MESSAGES_START: Int = 1048576

const val D3D10_MESSAGE_ID_CREATEDEPTHSTENCILSTATE_STENCIL_NO_TWO_SIDED: Int = 1048577

const val D3D10_MESSAGE_ID_CREATERASTERIZERSTATE_DepthBiasClamp_NOT_SUPPORTED: Int = 1048578

const val D3D10_MESSAGE_ID_CREATESAMPLERSTATE_NO_COMPARISON_SUPPORT: Int = 1048579

const val D3D10_MESSAGE_ID_CREATESAMPLERSTATE_EXCESSIVE_ANISOTROPY: Int = 1048580

const val D3D10_MESSAGE_ID_CREATESAMPLERSTATE_BORDER_OUT_OF_RANGE: Int = 1048581

const val D3D10_MESSAGE_ID_VSSETSAMPLERS_NOT_SUPPORTED: Int = 1048582

const val D3D10_MESSAGE_ID_VSSETSAMPLERS_TOO_MANY_SAMPLERS: Int = 1048583

const val D3D10_MESSAGE_ID_PSSETSAMPLERS_TOO_MANY_SAMPLERS: Int = 1048584

const val D3D10_MESSAGE_ID_CREATERESOURCE_NO_ARRAYS: Int = 1048585

const val D3D10_MESSAGE_ID_CREATERESOURCE_NO_VB_AND_IB_BIND: Int = 1048586

const val D3D10_MESSAGE_ID_CREATERESOURCE_NO_TEXTURE_1D: Int = 1048587

const val D3D10_MESSAGE_ID_CREATERESOURCE_DIMENSION_OUT_OF_RANGE: Int = 1048588

const val D3D10_MESSAGE_ID_CREATERESOURCE_NOT_BINDABLE_AS_SHADER_RESOURCE: Int = 1048589

const val D3D10_MESSAGE_ID_OMSETRENDERTARGETS_TOO_MANY_RENDER_TARGETS: Int = 1048590

const val D3D10_MESSAGE_ID_OMSETRENDERTARGETS_NO_DIFFERING_BIT_DEPTHS: Int = 1048591

const val D3D10_MESSAGE_ID_IASETVERTEXBUFFERS_BAD_BUFFER_INDEX: Int = 1048592

const val D3D10_MESSAGE_ID_DEVICE_RSSETVIEWPORTS_TOO_MANY_VIEWPORTS: Int = 1048593

const val D3D10_MESSAGE_ID_DEVICE_IASETPRIMITIVETOPOLOGY_ADJACENCY_UNSUPPORTED: Int = 1048594

const val D3D10_MESSAGE_ID_DEVICE_RSSETSCISSORRECTS_TOO_MANY_SCISSORS: Int = 1048595

const val D3D10_MESSAGE_ID_COPYRESOURCE_ONLY_TEXTURE_2D_WITHIN_GPU_MEMORY: Int = 1048596

const val D3D10_MESSAGE_ID_COPYRESOURCE_NO_TEXTURE_3D_READBACK: Int = 1048597

const val D3D10_MESSAGE_ID_COPYRESOURCE_NO_TEXTURE_ONLY_READBACK: Int = 1048598

const val D3D10_MESSAGE_ID_CREATEINPUTLAYOUT_UNSUPPORTED_FORMAT: Int = 1048599

const val D3D10_MESSAGE_ID_CREATEBLENDSTATE_NO_ALPHA_TO_COVERAGE: Int = 1048600

const val D3D10_MESSAGE_ID_CREATERASTERIZERSTATE_DepthClipEnable_MUST_BE_TRUE: Int = 1048601

const val D3D10_MESSAGE_ID_DRAWINDEXED_STARTINDEXLOCATION_MUST_BE_POSITIVE: Int = 1048602

const val D3D10_MESSAGE_ID_CREATESHADERRESOURCEVIEW_MUST_USE_LOWEST_LOD: Int = 1048603

const val D3D10_MESSAGE_ID_CREATESAMPLERSTATE_MINLOD_MUST_NOT_BE_FRACTIONAL: Int = 1048604

const val D3D10_MESSAGE_ID_CREATESAMPLERSTATE_MAXLOD_MUST_BE_FLT_MAX: Int = 1048605

const val D3D10_MESSAGE_ID_CREATESHADERRESOURCEVIEW_FIRSTARRAYSLICE_MUST_BE_ZERO: Int = 1048606

const val D3D10_MESSAGE_ID_CREATESHADERRESOURCEVIEW_CUBES_MUST_HAVE_6_SIDES: Int = 1048607

const val D3D10_MESSAGE_ID_CREATERESOURCE_NOT_BINDABLE_AS_RENDER_TARGET: Int = 1048608

const val D3D10_MESSAGE_ID_CREATERESOURCE_NO_DWORD_INDEX_BUFFER: Int = 1048609

const val D3D10_MESSAGE_ID_CREATERESOURCE_MSAA_PRECLUDES_SHADER_RESOURCE: Int = 1048610

const val D3D10_MESSAGE_ID_CREATERESOURCE_PRESENTATION_PRECLUDES_SHADER_RESOURCE: Int = 1048611

const val D3D10_MESSAGE_ID_CREATEBLENDSTATE_NO_INDEPENDENT_BLEND_ENABLE: Int = 1048612

const val D3D10_MESSAGE_ID_CREATEBLENDSTATE_NO_INDEPENDENT_WRITE_MASKS: Int = 1048613

const val D3D10_MESSAGE_ID_CREATERESOURCE_NO_STREAM_OUT: Int = 1048614

const val D3D10_MESSAGE_ID_CREATERESOURCE_ONLY_VB_IB_FOR_BUFFERS: Int = 1048615

const val D3D10_MESSAGE_ID_CREATERESOURCE_NO_AUTOGEN_FOR_VOLUMES: Int = 1048616

const val D3D10_MESSAGE_ID_CREATERESOURCE_DXGI_FORMAT_R8G8B8A8_CANNOT_BE_SHARED: Int = 1048617

const val D3D10_MESSAGE_ID_VSSHADERRESOURCES_NOT_SUPPORTED: Int = 1048618

const val D3D10_MESSAGE_ID_GEOMETRY_SHADER_NOT_SUPPORTED: Int = 1048619

const val D3D10_MESSAGE_ID_STREAM_OUT_NOT_SUPPORTED: Int = 1048620

const val D3D10_MESSAGE_ID_TEXT_FILTER_NOT_SUPPORTED: Int = 1048621

const val D3D10_MESSAGE_ID_CREATEBLENDSTATE_NO_SEPARATE_ALPHA_BLEND: Int = 1048622

const val D3D10_MESSAGE_ID_CREATEBLENDSTATE_NO_MRT_BLEND: Int = 1048623

const val D3D10_MESSAGE_ID_CREATEBLENDSTATE_OPERATION_NOT_SUPPORTED: Int = 1048624

const val D3D10_MESSAGE_ID_CREATESAMPLERSTATE_NO_MIRRORONCE: Int = 1048625

const val D3D10_MESSAGE_ID_DRAWINSTANCED_NOT_SUPPORTED: Int = 1048626

const val D3D10_MESSAGE_ID_DRAWINDEXEDINSTANCED_NOT_SUPPORTED_BELOW_9_3: Int = 1048627

const val D3D10_MESSAGE_ID_DRAWINDEXED_POINTLIST_UNSUPPORTED: Int = 1048628

const val D3D10_MESSAGE_ID_SETBLENDSTATE_SAMPLE_MASK_CANNOT_BE_ZERO: Int = 1048629

const val D3D10_MESSAGE_ID_CREATERESOURCE_DIMENSION_EXCEEDS_FEATURE_LEVEL_DEFINITION: Int = 1048630

const val D3D10_MESSAGE_ID_CREATERESOURCE_ONLY_SINGLE_MIP_LEVEL_DEPTH_STENCIL_SUPPORTED: Int = 1048631

const val D3D10_MESSAGE_ID_DEVICE_RSSETSCISSORRECTS_NEGATIVESCISSOR: Int = 1048632

const val D3D10_MESSAGE_ID_SLOT_ZERO_MUST_BE_D3D10_INPUT_PER_VERTEX_DATA: Int = 1048633

const val D3D10_MESSAGE_ID_CREATERESOURCE_NON_POW_2_MIPMAP: Int = 1048634

const val D3D10_MESSAGE_ID_CREATESAMPLERSTATE_BORDER_NOT_SUPPORTED: Int = 1048635

const val D3D10_MESSAGE_ID_OMSETRENDERTARGETS_NO_SRGB_MRT: Int = 1048636

const val D3D10_MESSAGE_ID_COPYRESOURCE_NO_3D_MISMATCHED_UPDATES: Int = 1048637

const val D3D10_MESSAGE_ID_D3D10L9_MESSAGES_END: Int = 1048638

typealias D3D10_MESSAGE_SEVERITY = Int

const val D3D10_MESSAGE_SEVERITY_CORRUPTION: Int = 0

const val D3D10_MESSAGE_SEVERITY_ERROR: Int = 1

const val D3D10_MESSAGE_SEVERITY_WARNING: Int = 2

const val D3D10_MESSAGE_SEVERITY_INFO: Int = 3

const val D3D10_MESSAGE_SEVERITY_MESSAGE: Int = 4

class D3D10_PASS_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    var Name: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var Annotations: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var pIAInputSignature: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var IAInputSignatureSize: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
    var StencilRef: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var SampleMask: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    val BlendFactor: CPointer<FloatVar> get() = arrayMemberAt(40L)
}

class D3D10_PASS_SHADER_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var pShaderVariable: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var ShaderIndex: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

typealias D3D10_QUERY = Int

const val D3D10_QUERY_EVENT: Int = 0

const val D3D10_QUERY_OCCLUSION: Int = 1

const val D3D10_QUERY_TIMESTAMP: Int = 2

const val D3D10_QUERY_TIMESTAMP_DISJOINT: Int = 3

const val D3D10_QUERY_PIPELINE_STATISTICS: Int = 4

const val D3D10_QUERY_OCCLUSION_PREDICATE: Int = 5

const val D3D10_QUERY_SO_STATISTICS: Int = 6

const val D3D10_QUERY_SO_OVERFLOW_PREDICATE: Int = 7

class D3D10_QUERY_DATA_PIPELINE_STATISTICS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    var IAVertices: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var IAPrimitives: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var VSInvocations: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var GSInvocations: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
    var GSPrimitives: ULong
        get() = memberAt<ULongVar>(32L).value
        set(value) {
            memberAt<ULongVar>(32L).value = value
        }
    var CInvocations: ULong
        get() = memberAt<ULongVar>(40L).value
        set(value) {
            memberAt<ULongVar>(40L).value = value
        }
    var CPrimitives: ULong
        get() = memberAt<ULongVar>(48L).value
        set(value) {
            memberAt<ULongVar>(48L).value = value
        }
    var PSInvocations: ULong
        get() = memberAt<ULongVar>(56L).value
        set(value) {
            memberAt<ULongVar>(56L).value = value
        }
}

class D3D10_QUERY_DATA_SO_STATISTICS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var NumPrimitivesWritten: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var PrimitivesStorageNeeded: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
}

class D3D10_QUERY_DATA_TIMESTAMP_DISJOINT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var Frequency: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var Disjoint: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
}

class D3D10_QUERY_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var Query: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var MiscFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

typealias D3D10_QUERY_MISC_FLAG = Int

const val D3D10_QUERY_MISC_PREDICATEHINT: Int = 1

typealias D3D10_RAISE_FLAG = Int

const val D3D10_RAISE_FLAG_DRIVER_INTERNAL_ERROR: Int = 1

class D3D10_RASTERIZER_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 4)

    var FillMode: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var CullMode: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var FrontCounterClockwise: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var DepthBias: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var DepthBiasClamp: Float
        get() = memberAt<FloatVar>(16L).value
        set(value) {
            memberAt<FloatVar>(16L).value = value
        }
    var SlopeScaledDepthBias: Float
        get() = memberAt<FloatVar>(20L).value
        set(value) {
            memberAt<FloatVar>(20L).value = value
        }
    var DepthClipEnable: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var ScissorEnable: Int
        get() = memberAt<IntVar>(28L).value
        set(value) {
            memberAt<IntVar>(28L).value = value
        }
    var MultisampleEnable: Int
        get() = memberAt<IntVar>(32L).value
        set(value) {
            memberAt<IntVar>(32L).value = value
        }
    var AntialiasedLineEnable: Int
        get() = memberAt<IntVar>(36L).value
        set(value) {
            memberAt<IntVar>(36L).value = value
        }
}

class D3D10_RENDER_TARGET_BLEND_DESC1(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 4)

    var BlendEnable: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var SrcBlend: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var DestBlend: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var BlendOp: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var SrcBlendAlpha: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var DestBlendAlpha: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
    var BlendOpAlpha: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var RenderTargetWriteMask: UByte
        get() = memberAt<UByteVar>(28L).value
        set(value) {
            memberAt<UByteVar>(28L).value = value
        }
}

class D3D10_RENDER_TARGET_VIEW_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(12, 4)

        val Buffer: D3D10_BUFFER_RTV get() = memberAt(0L)
        val Texture1D: D3D10_TEX1D_RTV get() = memberAt(0L)
        val Texture1DArray: D3D10_TEX1D_ARRAY_RTV get() = memberAt(0L)
        val Texture2D: D3D10_TEX2D_RTV get() = memberAt(0L)
        val Texture2DArray: D3D10_TEX2D_ARRAY_RTV get() = memberAt(0L)
        val Texture2DMS: D3D10_TEX2DMS_RTV get() = memberAt(0L)
        val Texture2DMSArray: D3D10_TEX2DMS_ARRAY_RTV get() = memberAt(0L)
        val Texture3D: D3D10_TEX3D_RTV get() = memberAt(0L)
    }

    var Format: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var ViewDimension: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(8L)
}

typealias D3D10_RESOURCE_DIMENSION = Int

const val D3D10_RESOURCE_DIMENSION_UNKNOWN: Int = 0

const val D3D10_RESOURCE_DIMENSION_BUFFER: Int = 1

const val D3D10_RESOURCE_DIMENSION_TEXTURE1D: Int = 2

const val D3D10_RESOURCE_DIMENSION_TEXTURE2D: Int = 3

const val D3D10_RESOURCE_DIMENSION_TEXTURE3D: Int = 4

typealias D3D10_RESOURCE_MISC_FLAG = Int

const val D3D10_RESOURCE_MISC_GENERATE_MIPS: Int = 1

const val D3D10_RESOURCE_MISC_SHARED: Int = 2

const val D3D10_RESOURCE_MISC_TEXTURECUBE: Int = 4

const val D3D10_RESOURCE_MISC_SHARED_KEYEDMUTEX: Int = 16

const val D3D10_RESOURCE_MISC_GDI_COMPATIBLE: Int = 32

typealias D3D10_RTV_DIMENSION = Int

const val D3D10_RTV_DIMENSION_UNKNOWN: Int = 0

const val D3D10_RTV_DIMENSION_BUFFER: Int = 1

const val D3D10_RTV_DIMENSION_TEXTURE1D: Int = 2

const val D3D10_RTV_DIMENSION_TEXTURE1DARRAY: Int = 3

const val D3D10_RTV_DIMENSION_TEXTURE2D: Int = 4

const val D3D10_RTV_DIMENSION_TEXTURE2DARRAY: Int = 5

const val D3D10_RTV_DIMENSION_TEXTURE2DMS: Int = 6

const val D3D10_RTV_DIMENSION_TEXTURE2DMSARRAY: Int = 7

const val D3D10_RTV_DIMENSION_TEXTURE3D: Int = 8

class D3D10_SAMPLER_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(52, 4)

    var Filter: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var AddressU: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var AddressV: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var AddressW: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var MipLODBias: Float
        get() = memberAt<FloatVar>(16L).value
        set(value) {
            memberAt<FloatVar>(16L).value = value
        }
    var MaxAnisotropy: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var ComparisonFunc: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    val BorderColor: CPointer<FloatVar> get() = arrayMemberAt(28L)
    var MinLOD: Float
        get() = memberAt<FloatVar>(44L).value
        set(value) {
            memberAt<FloatVar>(44L).value = value
        }
    var MaxLOD: Float
        get() = memberAt<FloatVar>(48L).value
        set(value) {
            memberAt<FloatVar>(48L).value = value
        }
}

class D3D10_SHADER_BUFFER_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var Name: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var Type: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var Variables: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var Size: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var uFlags: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
}

class D3D10_SHADER_DEBUG_FILE_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var FileName: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var FileNameLen: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var FileData: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var FileLen: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

class D3D10_SHADER_DEBUG_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(84, 4)

    var Size: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Creator: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var EntrypointName: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var ShaderTarget: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var CompileFlags: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var Files: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var FileInfo: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var Instructions: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var InstructionInfo: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var Variables: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var VariableInfo: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var InputVariables: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var InputVariableInfo: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var Tokens: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    var TokenInfo: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var Scopes: UInt
        get() = memberAt<UIntVar>(60L).value
        set(value) {
            memberAt<UIntVar>(60L).value = value
        }
    var ScopeInfo: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    var ScopeVariables: UInt
        get() = memberAt<UIntVar>(68L).value
        set(value) {
            memberAt<UIntVar>(68L).value = value
        }
    var ScopeVariableInfo: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
    var UintOffset: UInt
        get() = memberAt<UIntVar>(76L).value
        set(value) {
            memberAt<UIntVar>(76L).value = value
        }
    var StringOffset: UInt
        get() = memberAt<UIntVar>(80L).value
        set(value) {
            memberAt<UIntVar>(80L).value = value
        }
}

class D3D10_SHADER_DEBUG_INPUT_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    var Var: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var InitialRegisterSet: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var InitialBank: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var InitialRegister: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var InitialComponent: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var InitialValue: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
}

class D3D10_SHADER_DEBUG_INST_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(396, 4)

    var Id: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Opcode: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var uOutputs: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val pOutputs: CPointer<D3D10_SHADER_DEBUG_OUTPUTREG_INFO> get() = arrayMemberAt(12L)
    var TokenId: UInt
        get() = memberAt<UIntVar>(372L).value
        set(value) {
            memberAt<UIntVar>(372L).value = value
        }
    var NestingLevel: UInt
        get() = memberAt<UIntVar>(376L).value
        set(value) {
            memberAt<UIntVar>(376L).value = value
        }
    var Scopes: UInt
        get() = memberAt<UIntVar>(380L).value
        set(value) {
            memberAt<UIntVar>(380L).value = value
        }
    var ScopeInfo: UInt
        get() = memberAt<UIntVar>(384L).value
        set(value) {
            memberAt<UIntVar>(384L).value = value
        }
    var AccessedVars: UInt
        get() = memberAt<UIntVar>(388L).value
        set(value) {
            memberAt<UIntVar>(388L).value = value
        }
    var AccessedVarsInfo: UInt
        get() = memberAt<UIntVar>(392L).value
        set(value) {
            memberAt<UIntVar>(392L).value = value
        }
}

class D3D10_SHADER_DEBUG_OUTPUTREG_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(180, 4)

    var OutputRegisterSet: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var OutputReg: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var TempArrayReg: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val OutputComponents: CPointer<UIntVar> get() = arrayMemberAt(12L)
    val OutputVars: CPointer<D3D10_SHADER_DEBUG_OUTPUTVAR> get() = arrayMemberAt(28L)
    var IndexReg: UInt
        get() = memberAt<UIntVar>(172L).value
        set(value) {
            memberAt<UIntVar>(172L).value = value
        }
    var IndexComp: UInt
        get() = memberAt<UIntVar>(176L).value
        set(value) {
            memberAt<UIntVar>(176L).value = value
        }
}

class D3D10_SHADER_DEBUG_OUTPUTVAR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(36, 4)

    var Var: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var uValueMin: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var uValueMax: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var iValueMin: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var iValueMax: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var fValueMin: Float
        get() = memberAt<FloatVar>(20L).value
        set(value) {
            memberAt<FloatVar>(20L).value = value
        }
    var fValueMax: Float
        get() = memberAt<FloatVar>(24L).value
        set(value) {
            memberAt<FloatVar>(24L).value = value
        }
    var bNaNPossible: Int
        get() = memberAt<IntVar>(28L).value
        set(value) {
            memberAt<IntVar>(28L).value = value
        }
    var bInfPossible: Int
        get() = memberAt<IntVar>(32L).value
        set(value) {
            memberAt<IntVar>(32L).value = value
        }
}

typealias D3D10_SHADER_DEBUG_REGTYPE = Int

const val D3D10_SHADER_DEBUG_REG_INPUT: Int = 0

const val D3D10_SHADER_DEBUG_REG_OUTPUT: Int = 1

const val D3D10_SHADER_DEBUG_REG_CBUFFER: Int = 2

const val D3D10_SHADER_DEBUG_REG_TBUFFER: Int = 3

const val D3D10_SHADER_DEBUG_REG_TEMP: Int = 4

const val D3D10_SHADER_DEBUG_REG_TEMPARRAY: Int = 5

const val D3D10_SHADER_DEBUG_REG_TEXTURE: Int = 6

const val D3D10_SHADER_DEBUG_REG_SAMPLER: Int = 7

const val D3D10_SHADER_DEBUG_REG_IMMEDIATECBUFFER: Int = 8

const val D3D10_SHADER_DEBUG_REG_LITERAL: Int = 9

const val D3D10_SHADER_DEBUG_REG_UNUSED: Int = 10

const val D3D11_SHADER_DEBUG_REG_INTERFACE_POINTERS: Int = 11

const val D3D11_SHADER_DEBUG_REG_UAV: Int = 12

typealias D3D10_SHADER_DEBUG_SCOPETYPE = Int

const val D3D10_SHADER_DEBUG_SCOPE_GLOBAL: Int = 0

const val D3D10_SHADER_DEBUG_SCOPE_BLOCK: Int = 1

const val D3D10_SHADER_DEBUG_SCOPE_FORLOOP: Int = 2

const val D3D10_SHADER_DEBUG_SCOPE_STRUCT: Int = 3

const val D3D10_SHADER_DEBUG_SCOPE_FUNC_PARAMS: Int = 4

const val D3D10_SHADER_DEBUG_SCOPE_STATEBLOCK: Int = 5

const val D3D10_SHADER_DEBUG_SCOPE_NAMESPACE: Int = 6

const val D3D10_SHADER_DEBUG_SCOPE_ANNOTATION: Int = 7

class D3D10_SHADER_DEBUG_SCOPEVAR_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(44, 4)

    var TokenId: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var VarType: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var Class: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var Rows: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var Columns: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var StructMemberScope: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var uArrayIndices: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var ArrayElements: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var ArrayStrides: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var uVariables: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var uFirstVariable: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
}

class D3D10_SHADER_DEBUG_SCOPE_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    var ScopeType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var Name: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var uNameLen: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var uVariables: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var VariableData: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class D3D10_SHADER_DEBUG_TOKEN_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    var File: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Line: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Column: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var TokenLength: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var TokenId: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

typealias D3D10_SHADER_DEBUG_VARTYPE = Int

const val D3D10_SHADER_DEBUG_VAR_VARIABLE: Int = 0

const val D3D10_SHADER_DEBUG_VAR_FUNCTION: Int = 1

class D3D10_SHADER_DEBUG_VAR_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    var TokenId: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Type: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var Register: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var Component: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var ScopeVar: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var ScopeVarOffset: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
}

class D3D10_SHADER_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(120, 8)

    var Version: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Creator: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var ConstantBuffers: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var BoundResources: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var InputParameters: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var OutputParameters: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var InstructionCount: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var TempRegisterCount: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var TempArrayCount: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var DefCount: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var DclCount: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    var TextureNormalInstructions: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var TextureLoadInstructions: UInt
        get() = memberAt<UIntVar>(60L).value
        set(value) {
            memberAt<UIntVar>(60L).value = value
        }
    var TextureCompInstructions: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    var TextureBiasInstructions: UInt
        get() = memberAt<UIntVar>(68L).value
        set(value) {
            memberAt<UIntVar>(68L).value = value
        }
    var TextureGradientInstructions: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
    var FloatInstructionCount: UInt
        get() = memberAt<UIntVar>(76L).value
        set(value) {
            memberAt<UIntVar>(76L).value = value
        }
    var IntInstructionCount: UInt
        get() = memberAt<UIntVar>(80L).value
        set(value) {
            memberAt<UIntVar>(80L).value = value
        }
    var UintInstructionCount: UInt
        get() = memberAt<UIntVar>(84L).value
        set(value) {
            memberAt<UIntVar>(84L).value = value
        }
    var StaticFlowControlCount: UInt
        get() = memberAt<UIntVar>(88L).value
        set(value) {
            memberAt<UIntVar>(88L).value = value
        }
    var DynamicFlowControlCount: UInt
        get() = memberAt<UIntVar>(92L).value
        set(value) {
            memberAt<UIntVar>(92L).value = value
        }
    var MacroInstructionCount: UInt
        get() = memberAt<UIntVar>(96L).value
        set(value) {
            memberAt<UIntVar>(96L).value = value
        }
    var ArrayInstructionCount: UInt
        get() = memberAt<UIntVar>(100L).value
        set(value) {
            memberAt<UIntVar>(100L).value = value
        }
    var CutInstructionCount: UInt
        get() = memberAt<UIntVar>(104L).value
        set(value) {
            memberAt<UIntVar>(104L).value = value
        }
    var EmitInstructionCount: UInt
        get() = memberAt<UIntVar>(108L).value
        set(value) {
            memberAt<UIntVar>(108L).value = value
        }
    var GSOutputTopology: Int
        get() = memberAt<IntVar>(112L).value
        set(value) {
            memberAt<IntVar>(112L).value = value
        }
    var GSMaxOutputVertexCount: UInt
        get() = memberAt<UIntVar>(116L).value
        set(value) {
            memberAt<UIntVar>(116L).value = value
        }
}

class D3D10_SHADER_INPUT_BIND_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var Name: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var Type: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var BindPoint: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var BindCount: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var uFlags: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var ReturnType: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var Dimension: Int
        get() = memberAt<IntVar>(28L).value
        set(value) {
            memberAt<IntVar>(28L).value = value
        }
    var NumSamples: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
}

class D3D10_SHADER_RESOURCE_VIEW_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(16, 4)

        val Buffer: D3D10_BUFFER_SRV get() = memberAt(0L)
        val Texture1D: D3D10_TEX1D_SRV get() = memberAt(0L)
        val Texture1DArray: D3D10_TEX1D_ARRAY_SRV get() = memberAt(0L)
        val Texture2D: D3D10_TEX2D_SRV get() = memberAt(0L)
        val Texture2DArray: D3D10_TEX2D_ARRAY_SRV get() = memberAt(0L)
        val Texture2DMS: D3D10_TEX2DMS_SRV get() = memberAt(0L)
        val Texture2DMSArray: D3D10_TEX2DMS_ARRAY_SRV get() = memberAt(0L)
        val Texture3D: D3D10_TEX3D_SRV get() = memberAt(0L)
        val TextureCube: D3D10_TEXCUBE_SRV get() = memberAt(0L)
    }

    var Format: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var ViewDimension: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(8L)
}

class D3D10_SHADER_RESOURCE_VIEW_DESC1(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(16, 4)

        val Buffer: D3D10_BUFFER_SRV get() = memberAt(0L)
        val Texture1D: D3D10_TEX1D_SRV get() = memberAt(0L)
        val Texture1DArray: D3D10_TEX1D_ARRAY_SRV get() = memberAt(0L)
        val Texture2D: D3D10_TEX2D_SRV get() = memberAt(0L)
        val Texture2DArray: D3D10_TEX2D_ARRAY_SRV get() = memberAt(0L)
        val Texture2DMS: D3D10_TEX2DMS_SRV get() = memberAt(0L)
        val Texture2DMSArray: D3D10_TEX2DMS_ARRAY_SRV get() = memberAt(0L)
        val Texture3D: D3D10_TEX3D_SRV get() = memberAt(0L)
        val TextureCube: D3D10_TEXCUBE_SRV get() = memberAt(0L)
        val TextureCubeArray: D3D10_TEXCUBE_ARRAY_SRV1 get() = memberAt(0L)
    }

    var Format: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var ViewDimension: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(8L)
}

class D3D10_SHADER_TYPE_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(28, 4)

    var Class: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var Type: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var Rows: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var Columns: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var Elements: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var Members: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var Offset: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
}

class D3D10_SHADER_VARIABLE_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var Name: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var StartOffset: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var Size: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var uFlags: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var DefaultValue: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

class D3D10_SIGNATURE_PARAMETER_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var SemanticName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var SemanticIndex: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var Register: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var SystemValueType: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var ComponentType: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
    var Mask: UByte
        get() = memberAt<UByteVar>(24L).value
        set(value) {
            memberAt<UByteVar>(24L).value = value
        }
    var ReadWriteMask: UByte
        get() = memberAt<UByteVar>(25L).value
        set(value) {
            memberAt<UByteVar>(25L).value = value
        }
}

class D3D10_SO_DECLARATION_ENTRY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var SemanticName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var SemanticIndex: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var StartComponent: UByte
        get() = memberAt<UByteVar>(12L).value
        set(value) {
            memberAt<UByteVar>(12L).value = value
        }
    var ComponentCount: UByte
        get() = memberAt<UByteVar>(13L).value
        set(value) {
            memberAt<UByteVar>(13L).value = value
        }
    var OutputSlot: UByte
        get() = memberAt<UByteVar>(14L).value
        set(value) {
            memberAt<UByteVar>(14L).value = value
        }
}

typealias D3D10_STANDARD_MULTISAMPLE_QUALITY_LEVELS = Int

const val D3D10_STANDARD_MULTISAMPLE_PATTERN: Int = -1

const val D3D10_CENTER_MULTISAMPLE_PATTERN: Int = -2

class D3D10_STATE_BLOCK_MASK(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(76, 1)

    var VS: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    val VSSamplers: CPointer<UByteVar> get() = arrayMemberAt(1L)
    val VSShaderResources: CPointer<UByteVar> get() = arrayMemberAt(3L)
    val VSConstantBuffers: CPointer<UByteVar> get() = arrayMemberAt(19L)
    var GS: UByte
        get() = memberAt<UByteVar>(21L).value
        set(value) {
            memberAt<UByteVar>(21L).value = value
        }
    val GSSamplers: CPointer<UByteVar> get() = arrayMemberAt(22L)
    val GSShaderResources: CPointer<UByteVar> get() = arrayMemberAt(24L)
    val GSConstantBuffers: CPointer<UByteVar> get() = arrayMemberAt(40L)
    var PS: UByte
        get() = memberAt<UByteVar>(42L).value
        set(value) {
            memberAt<UByteVar>(42L).value = value
        }
    val PSSamplers: CPointer<UByteVar> get() = arrayMemberAt(43L)
    val PSShaderResources: CPointer<UByteVar> get() = arrayMemberAt(45L)
    val PSConstantBuffers: CPointer<UByteVar> get() = arrayMemberAt(61L)
    val IAVertexBuffers: CPointer<UByteVar> get() = arrayMemberAt(63L)
    var IAIndexBuffer: UByte
        get() = memberAt<UByteVar>(65L).value
        set(value) {
            memberAt<UByteVar>(65L).value = value
        }
    var IAInputLayout: UByte
        get() = memberAt<UByteVar>(66L).value
        set(value) {
            memberAt<UByteVar>(66L).value = value
        }
    var IAPrimitiveTopology: UByte
        get() = memberAt<UByteVar>(67L).value
        set(value) {
            memberAt<UByteVar>(67L).value = value
        }
    var OMRenderTargets: UByte
        get() = memberAt<UByteVar>(68L).value
        set(value) {
            memberAt<UByteVar>(68L).value = value
        }
    var OMDepthStencilState: UByte
        get() = memberAt<UByteVar>(69L).value
        set(value) {
            memberAt<UByteVar>(69L).value = value
        }
    var OMBlendState: UByte
        get() = memberAt<UByteVar>(70L).value
        set(value) {
            memberAt<UByteVar>(70L).value = value
        }
    var RSViewports: UByte
        get() = memberAt<UByteVar>(71L).value
        set(value) {
            memberAt<UByteVar>(71L).value = value
        }
    var RSScissorRects: UByte
        get() = memberAt<UByteVar>(72L).value
        set(value) {
            memberAt<UByteVar>(72L).value = value
        }
    var RSRasterizerState: UByte
        get() = memberAt<UByteVar>(73L).value
        set(value) {
            memberAt<UByteVar>(73L).value = value
        }
    var SOBuffers: UByte
        get() = memberAt<UByteVar>(74L).value
        set(value) {
            memberAt<UByteVar>(74L).value = value
        }
    var Predication: UByte
        get() = memberAt<UByteVar>(75L).value
        set(value) {
            memberAt<UByteVar>(75L).value = value
        }
}

typealias D3D10_STENCIL_OP = Int

const val D3D10_STENCIL_OP_KEEP: Int = 1

const val D3D10_STENCIL_OP_ZERO: Int = 2

const val D3D10_STENCIL_OP_REPLACE: Int = 3

const val D3D10_STENCIL_OP_INCR_SAT: Int = 4

const val D3D10_STENCIL_OP_DECR_SAT: Int = 5

const val D3D10_STENCIL_OP_INVERT: Int = 6

const val D3D10_STENCIL_OP_INCR: Int = 7

const val D3D10_STENCIL_OP_DECR: Int = 8

class D3D10_SUBRESOURCE_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var pSysMem: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var SysMemPitch: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var SysMemSlicePitch: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

class D3D10_TECHNIQUE_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var Name: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var Passes: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var Annotations: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

class D3D10_TEX1D_ARRAY_DSV(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var MipSlice: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var FirstArraySlice: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var ArraySize: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class D3D10_TEX1D_ARRAY_RTV(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var MipSlice: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var FirstArraySlice: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var ArraySize: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class D3D10_TEX1D_ARRAY_SRV(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var MostDetailedMip: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var MipLevels: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var FirstArraySlice: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var ArraySize: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

class D3D10_TEX1D_DSV(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var MipSlice: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class D3D10_TEX1D_RTV(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var MipSlice: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class D3D10_TEX1D_SRV(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var MostDetailedMip: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var MipLevels: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class D3D10_TEX2DMS_ARRAY_DSV(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var FirstArraySlice: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ArraySize: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class D3D10_TEX2DMS_ARRAY_RTV(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var FirstArraySlice: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ArraySize: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class D3D10_TEX2DMS_ARRAY_SRV(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var FirstArraySlice: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ArraySize: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class D3D10_TEX2DMS_DSV(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var UnusedField_NothingToDefine: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class D3D10_TEX2DMS_RTV(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var UnusedField_NothingToDefine: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class D3D10_TEX2DMS_SRV(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var UnusedField_NothingToDefine: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class D3D10_TEX2D_ARRAY_DSV(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var MipSlice: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var FirstArraySlice: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var ArraySize: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class D3D10_TEX2D_ARRAY_RTV(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var MipSlice: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var FirstArraySlice: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var ArraySize: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class D3D10_TEX2D_ARRAY_SRV(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var MostDetailedMip: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var MipLevels: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var FirstArraySlice: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var ArraySize: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

class D3D10_TEX2D_DSV(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var MipSlice: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class D3D10_TEX2D_RTV(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var MipSlice: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class D3D10_TEX2D_SRV(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var MostDetailedMip: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var MipLevels: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class D3D10_TEX3D_RTV(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var MipSlice: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var FirstWSlice: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var WSize: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class D3D10_TEX3D_SRV(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var MostDetailedMip: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var MipLevels: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class D3D10_TEXCUBE_ARRAY_SRV1(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var MostDetailedMip: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var MipLevels: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var First2DArrayFace: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var NumCubes: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

class D3D10_TEXCUBE_SRV(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var MostDetailedMip: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var MipLevels: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class D3D10_TEXTURE1D_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 4)

    var Width: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var MipLevels: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var ArraySize: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var Format: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var Usage: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var BindFlags: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var CPUAccessFlags: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var MiscFlags: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
}

class D3D10_TEXTURE2D_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(44, 4)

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
    var MipLevels: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var ArraySize: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var Format: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    val SampleDesc: windows.win32.graphics.dxgi.common.DXGI_SAMPLE_DESC get() = memberAt(20L)
    var Usage: Int
        get() = memberAt<IntVar>(28L).value
        set(value) {
            memberAt<IntVar>(28L).value = value
        }
    var BindFlags: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var CPUAccessFlags: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var MiscFlags: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
}

class D3D10_TEXTURE3D_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(36, 4)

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
    var Depth: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var MipLevels: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var Format: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var Usage: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
    var BindFlags: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var CPUAccessFlags: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var MiscFlags: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
}

typealias D3D10_TEXTURECUBE_FACE = Int

const val D3D10_TEXTURECUBE_FACE_POSITIVE_X: Int = 0

const val D3D10_TEXTURECUBE_FACE_NEGATIVE_X: Int = 1

const val D3D10_TEXTURECUBE_FACE_POSITIVE_Y: Int = 2

const val D3D10_TEXTURECUBE_FACE_NEGATIVE_Y: Int = 3

const val D3D10_TEXTURECUBE_FACE_POSITIVE_Z: Int = 4

const val D3D10_TEXTURECUBE_FACE_NEGATIVE_Z: Int = 5

typealias D3D10_TEXTURE_ADDRESS_MODE = Int

const val D3D10_TEXTURE_ADDRESS_WRAP: Int = 1

const val D3D10_TEXTURE_ADDRESS_MIRROR: Int = 2

const val D3D10_TEXTURE_ADDRESS_CLAMP: Int = 3

const val D3D10_TEXTURE_ADDRESS_BORDER: Int = 4

const val D3D10_TEXTURE_ADDRESS_MIRROR_ONCE: Int = 5

typealias D3D10_USAGE = Int

const val D3D10_USAGE_DEFAULT: Int = 0

const val D3D10_USAGE_IMMUTABLE: Int = 1

const val D3D10_USAGE_DYNAMIC: Int = 2

const val D3D10_USAGE_STAGING: Int = 3

class D3D10_VIEWPORT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    var TopLeftX: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var TopLeftY: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var Width: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var Height: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var MinDepth: Float
        get() = memberAt<FloatVar>(16L).value
        set(value) {
            memberAt<FloatVar>(16L).value = value
        }
    var MaxDepth: Float
        get() = memberAt<FloatVar>(20L).value
        set(value) {
            memberAt<FloatVar>(20L).value = value
        }
}

private fun abiID3D10Asynchronous_7(self: COpaquePointer?): Unit = method(self, 7).toCPointer<CFunction<(Long) -> Unit>>()!!(address(self))

private fun abiID3D10Asynchronous_8(self: COpaquePointer?): Unit = method(self, 8).toCPointer<CFunction<(Long) -> Unit>>()!!(address(self))

private fun abiID3D10Asynchronous_9(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt())

private fun abiID3D10Asynchronous_10(self: COpaquePointer?): UInt = method(self, 10).toCPointer<CFunction<(Long) -> Int>>()!!(address(self)).toUInt()

open class ID3D10Asynchronous(ptr: COpaquePointer) : ID3D10DeviceChild(ptr) {
    fun Begin(): Unit = abiID3D10Asynchronous_7(ptr)
    fun End(): Unit = abiID3D10Asynchronous_8(ptr)
    fun GetData(pData: CPointer<*>?, DataSize: UInt, GetDataFlags: UInt): Int = checkHresult(abiID3D10Asynchronous_9(ptr, pData, DataSize, GetDataFlags))
    fun GetData(pData: CValuesRef<*>?, DataSize: UInt, GetDataFlags: UInt): Int = memScoped { GetData(pData?.getPointer(this), DataSize, GetDataFlags) }
    fun GetDataSize(): UInt = abiID3D10Asynchronous_10(ptr)

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9b7e4c0du, 0x342cu, 0x4106u, 0xa19f4f2704f689f0uL)
    }
}

interface ID3D10AsynchronousImpl : ID3D10DeviceChildImpl {
    fun GetData(pData: COpaquePointer?, DataSize: UInt, GetDataFlags: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9b7e4c0du, 0x342cu, 0x4106u, 0xa19f4f2704f689f0uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x9b7e4c0du, 0x342cu, 0x4106u, 0xa19f4f2704f689f0uL), guidOf(0x9b7e4c00u, 0x342cu, 0x4106u, 0xa19f4f2704f689f0uL)), listOf(
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID3D10AsynchronousImpl).GetPrivateData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ID3D10AsynchronousImpl).SetPrivateData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID3D10AsynchronousImpl).SetPrivateDataInterface(a0, a1) } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt -> implemented(self) { (it as ID3D10AsynchronousImpl).GetData(a0, a1, a2) } },
                null,
            ))
        }
    }
}

private fun abiID3D10BlendState_7(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 7).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

open class ID3D10BlendState(ptr: COpaquePointer) : ID3D10DeviceChild(ptr) {
    fun GetDesc(pDesc: CPointer<*>?): Unit = abiID3D10BlendState_7(ptr, pDesc)
    fun GetDesc(pDesc: CValuesRef<*>?): Unit = memScoped { GetDesc(pDesc?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xedad8d19u, 0x8a35u, 0x4d6du, 0x85662ea276cde161uL)
    }
}

interface ID3D10BlendStateImpl : ID3D10DeviceChildImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xedad8d19u, 0x8a35u, 0x4d6du, 0x85662ea276cde161uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xedad8d19u, 0x8a35u, 0x4d6du, 0x85662ea276cde161uL), guidOf(0x9b7e4c00u, 0x342cu, 0x4106u, 0xa19f4f2704f689f0uL)), listOf(
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID3D10BlendStateImpl).GetPrivateData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ID3D10BlendStateImpl).SetPrivateData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID3D10BlendStateImpl).SetPrivateDataInterface(a0, a1) } },
                null,
            ))
        }
    }
}

private fun abiID3D10BlendState1_8(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 8).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

open class ID3D10BlendState1(ptr: COpaquePointer) : ID3D10BlendState(ptr) {
    fun GetDesc1(pDesc: CPointer<*>?): Unit = abiID3D10BlendState1_8(ptr, pDesc)
    fun GetDesc1(pDesc: CValuesRef<*>?): Unit = memScoped { GetDesc1(pDesc?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xedad8d99u, 0x8a35u, 0x4d6du, 0x85662ea276cde161uL)
    }
}

interface ID3D10BlendState1Impl : ID3D10BlendStateImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xedad8d99u, 0x8a35u, 0x4d6du, 0x85662ea276cde161uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xedad8d99u, 0x8a35u, 0x4d6du, 0x85662ea276cde161uL), guidOf(0xedad8d19u, 0x8a35u, 0x4d6du, 0x85662ea276cde161uL), guidOf(0x9b7e4c00u, 0x342cu, 0x4106u, 0xa19f4f2704f689f0uL)), listOf(
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID3D10BlendState1Impl).GetPrivateData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ID3D10BlendState1Impl).SetPrivateData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID3D10BlendState1Impl).SetPrivateDataInterface(a0, a1) } },
                null,
                null,
            ))
        }
    }
}

private fun abiID3D10Buffer_10(self: COpaquePointer?, a0: Int, a1: UInt, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1.toInt(), address(a2))

private fun abiID3D10Buffer_11(self: COpaquePointer?): Unit = method(self, 11).toCPointer<CFunction<(Long) -> Unit>>()!!(address(self))

private fun abiID3D10Buffer_12(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 12).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

open class ID3D10Buffer(ptr: COpaquePointer) : ID3D10Resource(ptr) {
    fun Map(MapType: Int, MapFlags: UInt, ppData: CPointer<*>?): Int = checkHresult(abiID3D10Buffer_10(ptr, MapType, MapFlags, ppData))
    fun Map(MapType: Int, MapFlags: UInt, ppData: CValuesRef<*>?): Int = memScoped { Map(MapType, MapFlags, ppData?.getPointer(this)) }
    fun Unmap(): Unit = abiID3D10Buffer_11(ptr)
    fun GetDesc(pDesc: CPointer<*>?): Unit = abiID3D10Buffer_12(ptr, pDesc)
    fun GetDesc(pDesc: CValuesRef<*>?): Unit = memScoped { GetDesc(pDesc?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9b7e4c02u, 0x342cu, 0x4106u, 0xa19f4f2704f689f0uL)
    }
}

interface ID3D10BufferImpl : ID3D10ResourceImpl {
    fun Map(MapType: Int, MapFlags: UInt, ppData: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9b7e4c02u, 0x342cu, 0x4106u, 0xa19f4f2704f689f0uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x9b7e4c02u, 0x342cu, 0x4106u, 0xa19f4f2704f689f0uL), guidOf(0x9b7e4c01u, 0x342cu, 0x4106u, 0xa19f4f2704f689f0uL), guidOf(0x9b7e4c00u, 0x342cu, 0x4106u, 0xa19f4f2704f689f0uL)), listOf(
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID3D10BufferImpl).GetPrivateData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ID3D10BufferImpl).SetPrivateData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID3D10BufferImpl).SetPrivateDataInterface(a0, a1) } },
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: Int, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ID3D10BufferImpl).Map(a0, a1, a2) } },
                null,
                null,
            ))
        }
    }
}

private fun abiID3D10Counter_11(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 11).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

open class ID3D10Counter(ptr: COpaquePointer) : ID3D10Asynchronous(ptr) {
    fun GetDesc(pDesc: CPointer<*>?): Unit = abiID3D10Counter_11(ptr, pDesc)
    fun GetDesc(pDesc: CValuesRef<*>?): Unit = memScoped { GetDesc(pDesc?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9b7e4c11u, 0x342cu, 0x4106u, 0xa19f4f2704f689f0uL)
    }
}

interface ID3D10CounterImpl : ID3D10AsynchronousImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9b7e4c11u, 0x342cu, 0x4106u, 0xa19f4f2704f689f0uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x9b7e4c11u, 0x342cu, 0x4106u, 0xa19f4f2704f689f0uL), guidOf(0x9b7e4c0du, 0x342cu, 0x4106u, 0xa19f4f2704f689f0uL), guidOf(0x9b7e4c00u, 0x342cu, 0x4106u, 0xa19f4f2704f689f0uL)), listOf(
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID3D10CounterImpl).GetPrivateData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ID3D10CounterImpl).SetPrivateData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID3D10CounterImpl).SetPrivateDataInterface(a0, a1) } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt -> implemented(self) { (it as ID3D10CounterImpl).GetData(a0, a1, a2) } },
                null,
                null,
            ))
        }
    }
}

private fun abiID3D10Debug_3(self: COpaquePointer?, a0: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiID3D10Debug_4(self: COpaquePointer?): UInt = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self)).toUInt()

private fun abiID3D10Debug_5(self: COpaquePointer?, a0: UInt): Int = method(self, 5).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiID3D10Debug_6(self: COpaquePointer?): UInt = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self)).toUInt()

private fun abiID3D10Debug_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiID3D10Debug_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiID3D10Debug_9(self: COpaquePointer?): Int = method(self, 9).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class ID3D10Debug(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetFeatureMask(Mask: UInt): Int = checkHresult(abiID3D10Debug_3(ptr, Mask))
    fun GetFeatureMask(): UInt = abiID3D10Debug_4(ptr)
    fun SetPresentPerRenderOpDelay(Milliseconds: UInt): Int = checkHresult(abiID3D10Debug_5(ptr, Milliseconds))
    fun GetPresentPerRenderOpDelay(): UInt = abiID3D10Debug_6(ptr)
    fun SetSwapChain(pSwapChain: CPointer<*>?): Int = checkHresult(abiID3D10Debug_7(ptr, pSwapChain))
    fun SetSwapChain(pSwapChain: CValuesRef<*>?): Int = memScoped { SetSwapChain(pSwapChain?.getPointer(this)) }
    fun GetSwapChain(ppSwapChain: CPointer<*>?): Int = checkHresult(abiID3D10Debug_8(ptr, ppSwapChain))
    fun GetSwapChain(ppSwapChain: CValuesRef<*>?): Int = memScoped { GetSwapChain(ppSwapChain?.getPointer(this)) }
    fun Validate(): Int = checkHresult(abiID3D10Debug_9(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9b7e4e01u, 0x342cu, 0x4106u, 0xa19f4f2704f689f0uL)
    }
}

interface ID3D10DebugImpl {
    fun SetFeatureMask(Mask: UInt): Int
    fun SetPresentPerRenderOpDelay(Milliseconds: UInt): Int
    fun SetSwapChain(pSwapChain: COpaquePointer?): Int
    fun GetSwapChain(ppSwapChain: COpaquePointer?): Int
    fun Validate(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9b7e4e01u, 0x342cu, 0x4106u, 0xa19f4f2704f689f0uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x9b7e4e01u, 0x342cu, 0x4106u, 0xa19f4f2704f689f0uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ID3D10DebugImpl).SetFeatureMask(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ID3D10DebugImpl).SetPresentPerRenderOpDelay(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID3D10DebugImpl).SetSwapChain(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID3D10DebugImpl).GetSwapChain(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID3D10DebugImpl).Validate() } },
            ))
        }
    }
}

private fun abiID3D10DepthStencilState_7(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 7).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

open class ID3D10DepthStencilState(ptr: COpaquePointer) : ID3D10DeviceChild(ptr) {
    fun GetDesc(pDesc: CPointer<*>?): Unit = abiID3D10DepthStencilState_7(ptr, pDesc)
    fun GetDesc(pDesc: CValuesRef<*>?): Unit = memScoped { GetDesc(pDesc?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2b4b1cc8u, 0xa4adu, 0x41f8u, 0x8322ca86fc3ec675uL)
    }
}

interface ID3D10DepthStencilStateImpl : ID3D10DeviceChildImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2b4b1cc8u, 0xa4adu, 0x41f8u, 0x8322ca86fc3ec675uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2b4b1cc8u, 0xa4adu, 0x41f8u, 0x8322ca86fc3ec675uL), guidOf(0x9b7e4c00u, 0x342cu, 0x4106u, 0xa19f4f2704f689f0uL)), listOf(
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID3D10DepthStencilStateImpl).GetPrivateData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ID3D10DepthStencilStateImpl).SetPrivateData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID3D10DepthStencilStateImpl).SetPrivateDataInterface(a0, a1) } },
                null,
            ))
        }
    }
}

private fun abiID3D10DepthStencilView_8(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 8).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

open class ID3D10DepthStencilView(ptr: COpaquePointer) : ID3D10View(ptr) {
    fun GetDesc(pDesc: CPointer<*>?): Unit = abiID3D10DepthStencilView_8(ptr, pDesc)
    fun GetDesc(pDesc: CValuesRef<*>?): Unit = memScoped { GetDesc(pDesc?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9b7e4c09u, 0x342cu, 0x4106u, 0xa19f4f2704f689f0uL)
    }
}

interface ID3D10DepthStencilViewImpl : ID3D10ViewImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9b7e4c09u, 0x342cu, 0x4106u, 0xa19f4f2704f689f0uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x9b7e4c09u, 0x342cu, 0x4106u, 0xa19f4f2704f689f0uL), guidOf(0xc902b03fu, 0x60a7u, 0x49bau, 0x99362a3ab37a7e33uL), guidOf(0x9b7e4c00u, 0x342cu, 0x4106u, 0xa19f4f2704f689f0uL)), listOf(
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID3D10DepthStencilViewImpl).GetPrivateData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ID3D10DepthStencilViewImpl).SetPrivateData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID3D10DepthStencilViewImpl).SetPrivateDataInterface(a0, a1) } },
                null,
                null,
            ))
        }
    }
}

private fun abiID3D10Device_3(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?): Unit = method(self, 3).toCPointer<CFunction<(Long, Int, Int, Long) -> Unit>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2))

private fun abiID3D10Device_4(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?): Unit = method(self, 4).toCPointer<CFunction<(Long, Int, Int, Long) -> Unit>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2))

private fun abiID3D10Device_5(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 5).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

private fun abiID3D10Device_6(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?): Unit = method(self, 6).toCPointer<CFunction<(Long, Int, Int, Long) -> Unit>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2))

private fun abiID3D10Device_7(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 7).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

private fun abiID3D10Device_8(self: COpaquePointer?, a0: UInt, a1: UInt, a2: Int): Unit = method(self, 8).toCPointer<CFunction<(Long, Int, Int, Int) -> Unit>>()!!(address(self), a0.toInt(), a1.toInt(), a2)

private fun abiID3D10Device_9(self: COpaquePointer?, a0: UInt, a1: UInt): Unit = method(self, 9).toCPointer<CFunction<(Long, Int, Int) -> Unit>>()!!(address(self), a0.toInt(), a1.toInt())

private fun abiID3D10Device_10(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?): Unit = method(self, 10).toCPointer<CFunction<(Long, Int, Int, Long) -> Unit>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2))

private fun abiID3D10Device_11(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 11).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

private fun abiID3D10Device_12(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Unit = method(self, 12).toCPointer<CFunction<(Long, Int, Int, Long, Long, Long) -> Unit>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2), address(a3), address(a4))

private fun abiID3D10Device_13(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: UInt): Unit = method(self, 13).toCPointer<CFunction<(Long, Long, Int, Int) -> Unit>>()!!(address(self), address(a0), a1, a2.toInt())

private fun abiID3D10Device_14(self: COpaquePointer?, a0: UInt, a1: UInt, a2: UInt, a3: Int, a4: UInt): Unit = method(self, 14).toCPointer<CFunction<(Long, Int, Int, Int, Int, Int) -> Unit>>()!!(address(self), a0.toInt(), a1.toInt(), a2.toInt(), a3, a4.toInt())

private fun abiID3D10Device_15(self: COpaquePointer?, a0: UInt, a1: UInt, a2: UInt, a3: UInt): Unit = method(self, 15).toCPointer<CFunction<(Long, Int, Int, Int, Int) -> Unit>>()!!(address(self), a0.toInt(), a1.toInt(), a2.toInt(), a3.toInt())

private fun abiID3D10Device_16(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?): Unit = method(self, 16).toCPointer<CFunction<(Long, Int, Int, Long) -> Unit>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2))

private fun abiID3D10Device_17(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 17).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

private fun abiID3D10Device_18(self: COpaquePointer?, a0: Int): Unit = method(self, 18).toCPointer<CFunction<(Long, Int) -> Unit>>()!!(address(self), a0)

private fun abiID3D10Device_19(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?): Unit = method(self, 19).toCPointer<CFunction<(Long, Int, Int, Long) -> Unit>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2))

private fun abiID3D10Device_20(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?): Unit = method(self, 20).toCPointer<CFunction<(Long, Int, Int, Long) -> Unit>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2))

private fun abiID3D10Device_21(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Unit = method(self, 21).toCPointer<CFunction<(Long, Long, Int) -> Unit>>()!!(address(self), address(a0), a1)

private fun abiID3D10Device_22(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?): Unit = method(self, 22).toCPointer<CFunction<(Long, Int, Int, Long) -> Unit>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2))

private fun abiID3D10Device_23(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?): Unit = method(self, 23).toCPointer<CFunction<(Long, Int, Int, Long) -> Unit>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2))

private fun abiID3D10Device_24(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Unit = method(self, 24).toCPointer<CFunction<(Long, Int, Long, Long) -> Unit>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiID3D10Device_25(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt): Unit = method(self, 25).toCPointer<CFunction<(Long, Long, Long, Int) -> Unit>>()!!(address(self), address(a0), address(a1), a2.toInt())

private fun abiID3D10Device_26(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Unit = method(self, 26).toCPointer<CFunction<(Long, Long, Int) -> Unit>>()!!(address(self), address(a0), a1.toInt())

private fun abiID3D10Device_27(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Unit = method(self, 27).toCPointer<CFunction<(Long, Int, Long, Long) -> Unit>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiID3D10Device_28(self: COpaquePointer?): Unit = method(self, 28).toCPointer<CFunction<(Long) -> Unit>>()!!(address(self))

private fun abiID3D10Device_29(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 29).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

private fun abiID3D10Device_30(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Unit = method(self, 30).toCPointer<CFunction<(Long, Int, Long) -> Unit>>()!!(address(self), a0.toInt(), address(a1))

private fun abiID3D10Device_31(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Unit = method(self, 31).toCPointer<CFunction<(Long, Int, Long) -> Unit>>()!!(address(self), a0.toInt(), address(a1))

private fun abiID3D10Device_32(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt, a3: UInt, a4: UInt, a5: CPointer<*>?, a6: UInt, a7: CPointer<*>?): Unit = method(self, 32).toCPointer<CFunction<(Long, Long, Int, Int, Int, Int, Long, Int, Long) -> Unit>>()!!(address(self), address(a0), a1.toInt(), a2.toInt(), a3.toInt(), a4.toInt(), address(a5), a6.toInt(), address(a7))

private fun abiID3D10Device_33(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Unit = method(self, 33).toCPointer<CFunction<(Long, Long, Long) -> Unit>>()!!(address(self), address(a0), address(a1))

private fun abiID3D10Device_34(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?, a4: UInt, a5: UInt): Unit = method(self, 34).toCPointer<CFunction<(Long, Long, Int, Long, Long, Int, Int) -> Unit>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3), a4.toInt(), a5.toInt())

private fun abiID3D10Device_35(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Unit = method(self, 35).toCPointer<CFunction<(Long, Long, Long) -> Unit>>()!!(address(self), address(a0), address(a1))

private fun abiID3D10Device_36(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: Float, a3: UByte): Unit = method(self, 36).toCPointer<CFunction<(Long, Long, Int, Float, Int) -> Unit>>()!!(address(self), address(a0), a1.toInt(), a2, a3.toInt())

private fun abiID3D10Device_37(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 37).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

private fun abiID3D10Device_38(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: UInt, a4: Int): Unit = method(self, 38).toCPointer<CFunction<(Long, Long, Int, Long, Int, Int) -> Unit>>()!!(address(self), address(a0), a1.toInt(), address(a2), a3.toInt(), a4)

private fun abiID3D10Device_39(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?): Unit = method(self, 39).toCPointer<CFunction<(Long, Int, Int, Long) -> Unit>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2))

private fun abiID3D10Device_40(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?): Unit = method(self, 40).toCPointer<CFunction<(Long, Int, Int, Long) -> Unit>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2))

private fun abiID3D10Device_41(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 41).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

private fun abiID3D10Device_42(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?): Unit = method(self, 42).toCPointer<CFunction<(Long, Int, Int, Long) -> Unit>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2))

private fun abiID3D10Device_43(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 43).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

private fun abiID3D10Device_44(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?): Unit = method(self, 44).toCPointer<CFunction<(Long, Int, Int, Long) -> Unit>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2))

private fun abiID3D10Device_45(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 45).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

private fun abiID3D10Device_46(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Unit = method(self, 46).toCPointer<CFunction<(Long, Int, Int, Long, Long, Long) -> Unit>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2), address(a3), address(a4))

private fun abiID3D10Device_47(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Unit = method(self, 47).toCPointer<CFunction<(Long, Long, Long, Long) -> Unit>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiID3D10Device_48(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?): Unit = method(self, 48).toCPointer<CFunction<(Long, Int, Int, Long) -> Unit>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2))

private fun abiID3D10Device_49(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 49).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

private fun abiID3D10Device_50(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 50).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

private fun abiID3D10Device_51(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?): Unit = method(self, 51).toCPointer<CFunction<(Long, Int, Int, Long) -> Unit>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2))

private fun abiID3D10Device_52(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?): Unit = method(self, 52).toCPointer<CFunction<(Long, Int, Int, Long) -> Unit>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2))

private fun abiID3D10Device_53(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Unit = method(self, 53).toCPointer<CFunction<(Long, Long, Long) -> Unit>>()!!(address(self), address(a0), address(a1))

private fun abiID3D10Device_54(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?): Unit = method(self, 54).toCPointer<CFunction<(Long, Int, Int, Long) -> Unit>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2))

private fun abiID3D10Device_55(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?): Unit = method(self, 55).toCPointer<CFunction<(Long, Int, Int, Long) -> Unit>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2))

private fun abiID3D10Device_56(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Unit = method(self, 56).toCPointer<CFunction<(Long, Int, Long, Long) -> Unit>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiID3D10Device_57(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Unit = method(self, 57).toCPointer<CFunction<(Long, Long, Long, Long) -> Unit>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiID3D10Device_58(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Unit = method(self, 58).toCPointer<CFunction<(Long, Long, Long) -> Unit>>()!!(address(self), address(a0), address(a1))

private fun abiID3D10Device_59(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Unit = method(self, 59).toCPointer<CFunction<(Long, Int, Long, Long) -> Unit>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiID3D10Device_60(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 60).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

private fun abiID3D10Device_61(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Unit = method(self, 61).toCPointer<CFunction<(Long, Long, Long) -> Unit>>()!!(address(self), address(a0), address(a1))

private fun abiID3D10Device_62(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Unit = method(self, 62).toCPointer<CFunction<(Long, Long, Long) -> Unit>>()!!(address(self), address(a0), address(a1))

private fun abiID3D10Device_63(self: COpaquePointer?): Int = method(self, 63).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiID3D10Device_64(self: COpaquePointer?, a0: UInt): Int = method(self, 64).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiID3D10Device_65(self: COpaquePointer?): UInt = method(self, 65).toCPointer<CFunction<(Long) -> Int>>()!!(address(self)).toUInt()

private fun abiID3D10Device_66(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 66).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiID3D10Device_67(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 67).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiID3D10Device_68(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 68).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiID3D10Device_69(self: COpaquePointer?): Unit = method(self, 69).toCPointer<CFunction<(Long) -> Unit>>()!!(address(self))

private fun abiID3D10Device_70(self: COpaquePointer?): Unit = method(self, 70).toCPointer<CFunction<(Long) -> Unit>>()!!(address(self))

private fun abiID3D10Device_71(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 71).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiID3D10Device_72(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 72).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiID3D10Device_73(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 73).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiID3D10Device_74(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 74).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiID3D10Device_75(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 75).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiID3D10Device_76(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 76).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiID3D10Device_77(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 77).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiID3D10Device_78(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: ULong, a4: CPointer<*>?): Int = method(self, 78).toCPointer<CFunction<(Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), a3.toLong(), address(a4))

private fun abiID3D10Device_79(self: COpaquePointer?, a0: CPointer<*>?, a1: ULong, a2: CPointer<*>?): Int = method(self, 79).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toLong(), address(a2))

private fun abiID3D10Device_80(self: COpaquePointer?, a0: CPointer<*>?, a1: ULong, a2: CPointer<*>?): Int = method(self, 80).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toLong(), address(a2))

private fun abiID3D10Device_81(self: COpaquePointer?, a0: CPointer<*>?, a1: ULong, a2: CPointer<*>?, a3: UInt, a4: UInt, a5: CPointer<*>?): Int = method(self, 81).toCPointer<CFunction<(Long, Long, Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toLong(), address(a2), a3.toInt(), a4.toInt(), address(a5))

private fun abiID3D10Device_82(self: COpaquePointer?, a0: CPointer<*>?, a1: ULong, a2: CPointer<*>?): Int = method(self, 82).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toLong(), address(a2))

private fun abiID3D10Device_83(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 83).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiID3D10Device_84(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 84).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiID3D10Device_85(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 85).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiID3D10Device_86(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 86).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiID3D10Device_87(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 87).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiID3D10Device_88(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 88).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiID3D10Device_89(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 89).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiID3D10Device_90(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 90).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiID3D10Device_91(self: COpaquePointer?, a0: Int, a1: UInt, a2: CPointer<*>?): Int = method(self, 91).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1.toInt(), address(a2))

private fun abiID3D10Device_92(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 92).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

private fun abiID3D10Device_93(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?, a6: CPointer<*>?, a7: CPointer<*>?, a8: CPointer<*>?): Int = method(self, 93).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4), address(a5), address(a6), address(a7), address(a8))

private fun abiID3D10Device_94(self: COpaquePointer?): UInt = method(self, 94).toCPointer<CFunction<(Long) -> Int>>()!!(address(self)).toUInt()

private fun abiID3D10Device_95(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 95).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiID3D10Device_96(self: COpaquePointer?, a0: UInt, a1: UInt): Unit = method(self, 96).toCPointer<CFunction<(Long, Int, Int) -> Unit>>()!!(address(self), a0.toInt(), a1.toInt())

private fun abiID3D10Device_97(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Unit = method(self, 97).toCPointer<CFunction<(Long, Long, Long) -> Unit>>()!!(address(self), address(a0), address(a1))

open class ID3D10Device(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun VSSetConstantBuffers(StartSlot: UInt, NumBuffers: UInt, ppConstantBuffers: CPointer<*>?): Unit = abiID3D10Device_3(ptr, StartSlot, NumBuffers, ppConstantBuffers)
    fun VSSetConstantBuffers(StartSlot: UInt, NumBuffers: UInt, ppConstantBuffers: CValuesRef<*>?): Unit = memScoped { VSSetConstantBuffers(StartSlot, NumBuffers, ppConstantBuffers?.getPointer(this)) }
    fun PSSetShaderResources(StartSlot: UInt, NumViews: UInt, ppShaderResourceViews: CPointer<*>?): Unit = abiID3D10Device_4(ptr, StartSlot, NumViews, ppShaderResourceViews)
    fun PSSetShaderResources(StartSlot: UInt, NumViews: UInt, ppShaderResourceViews: CValuesRef<*>?): Unit = memScoped { PSSetShaderResources(StartSlot, NumViews, ppShaderResourceViews?.getPointer(this)) }
    fun PSSetShader(pPixelShader: CPointer<*>?): Unit = abiID3D10Device_5(ptr, pPixelShader)
    fun PSSetShader(pPixelShader: CValuesRef<*>?): Unit = memScoped { PSSetShader(pPixelShader?.getPointer(this)) }
    fun PSSetSamplers(StartSlot: UInt, NumSamplers: UInt, ppSamplers: CPointer<*>?): Unit = abiID3D10Device_6(ptr, StartSlot, NumSamplers, ppSamplers)
    fun PSSetSamplers(StartSlot: UInt, NumSamplers: UInt, ppSamplers: CValuesRef<*>?): Unit = memScoped { PSSetSamplers(StartSlot, NumSamplers, ppSamplers?.getPointer(this)) }
    fun VSSetShader(pVertexShader: CPointer<*>?): Unit = abiID3D10Device_7(ptr, pVertexShader)
    fun VSSetShader(pVertexShader: CValuesRef<*>?): Unit = memScoped { VSSetShader(pVertexShader?.getPointer(this)) }
    fun DrawIndexed(IndexCount: UInt, StartIndexLocation: UInt, BaseVertexLocation: Int): Unit = abiID3D10Device_8(ptr, IndexCount, StartIndexLocation, BaseVertexLocation)
    fun Draw(VertexCount: UInt, StartVertexLocation: UInt): Unit = abiID3D10Device_9(ptr, VertexCount, StartVertexLocation)
    fun PSSetConstantBuffers(StartSlot: UInt, NumBuffers: UInt, ppConstantBuffers: CPointer<*>?): Unit = abiID3D10Device_10(ptr, StartSlot, NumBuffers, ppConstantBuffers)
    fun PSSetConstantBuffers(StartSlot: UInt, NumBuffers: UInt, ppConstantBuffers: CValuesRef<*>?): Unit = memScoped { PSSetConstantBuffers(StartSlot, NumBuffers, ppConstantBuffers?.getPointer(this)) }
    fun IASetInputLayout(pInputLayout: CPointer<*>?): Unit = abiID3D10Device_11(ptr, pInputLayout)
    fun IASetInputLayout(pInputLayout: CValuesRef<*>?): Unit = memScoped { IASetInputLayout(pInputLayout?.getPointer(this)) }
    fun IASetVertexBuffers(StartSlot: UInt, NumBuffers: UInt, ppVertexBuffers: CPointer<*>?, pStrides: CPointer<*>?, pOffsets: CPointer<*>?): Unit = abiID3D10Device_12(ptr, StartSlot, NumBuffers, ppVertexBuffers, pStrides, pOffsets)
    fun IASetVertexBuffers(StartSlot: UInt, NumBuffers: UInt, ppVertexBuffers: CValuesRef<*>?, pStrides: CValuesRef<*>?, pOffsets: CValuesRef<*>?): Unit = memScoped { IASetVertexBuffers(StartSlot, NumBuffers, ppVertexBuffers?.getPointer(this), pStrides?.getPointer(this), pOffsets?.getPointer(this)) }
    fun IASetIndexBuffer(pIndexBuffer: CPointer<*>?, Format: Int, Offset: UInt): Unit = abiID3D10Device_13(ptr, pIndexBuffer, Format, Offset)
    fun IASetIndexBuffer(pIndexBuffer: CValuesRef<*>?, Format: Int, Offset: UInt): Unit = memScoped { IASetIndexBuffer(pIndexBuffer?.getPointer(this), Format, Offset) }
    fun DrawIndexedInstanced(IndexCountPerInstance: UInt, InstanceCount: UInt, StartIndexLocation: UInt, BaseVertexLocation: Int, StartInstanceLocation: UInt): Unit = abiID3D10Device_14(ptr, IndexCountPerInstance, InstanceCount, StartIndexLocation, BaseVertexLocation, StartInstanceLocation)
    fun DrawInstanced(VertexCountPerInstance: UInt, InstanceCount: UInt, StartVertexLocation: UInt, StartInstanceLocation: UInt): Unit = abiID3D10Device_15(ptr, VertexCountPerInstance, InstanceCount, StartVertexLocation, StartInstanceLocation)
    fun GSSetConstantBuffers(StartSlot: UInt, NumBuffers: UInt, ppConstantBuffers: CPointer<*>?): Unit = abiID3D10Device_16(ptr, StartSlot, NumBuffers, ppConstantBuffers)
    fun GSSetConstantBuffers(StartSlot: UInt, NumBuffers: UInt, ppConstantBuffers: CValuesRef<*>?): Unit = memScoped { GSSetConstantBuffers(StartSlot, NumBuffers, ppConstantBuffers?.getPointer(this)) }
    fun GSSetShader(pShader: CPointer<*>?): Unit = abiID3D10Device_17(ptr, pShader)
    fun GSSetShader(pShader: CValuesRef<*>?): Unit = memScoped { GSSetShader(pShader?.getPointer(this)) }
    fun IASetPrimitiveTopology(Topology: Int): Unit = abiID3D10Device_18(ptr, Topology)
    fun VSSetShaderResources(StartSlot: UInt, NumViews: UInt, ppShaderResourceViews: CPointer<*>?): Unit = abiID3D10Device_19(ptr, StartSlot, NumViews, ppShaderResourceViews)
    fun VSSetShaderResources(StartSlot: UInt, NumViews: UInt, ppShaderResourceViews: CValuesRef<*>?): Unit = memScoped { VSSetShaderResources(StartSlot, NumViews, ppShaderResourceViews?.getPointer(this)) }
    fun VSSetSamplers(StartSlot: UInt, NumSamplers: UInt, ppSamplers: CPointer<*>?): Unit = abiID3D10Device_20(ptr, StartSlot, NumSamplers, ppSamplers)
    fun VSSetSamplers(StartSlot: UInt, NumSamplers: UInt, ppSamplers: CValuesRef<*>?): Unit = memScoped { VSSetSamplers(StartSlot, NumSamplers, ppSamplers?.getPointer(this)) }
    fun SetPredication(pPredicate: CPointer<*>?, PredicateValue: Int): Unit = abiID3D10Device_21(ptr, pPredicate, PredicateValue)
    fun SetPredication(pPredicate: CValuesRef<*>?, PredicateValue: Int): Unit = memScoped { SetPredication(pPredicate?.getPointer(this), PredicateValue) }
    fun GSSetShaderResources(StartSlot: UInt, NumViews: UInt, ppShaderResourceViews: CPointer<*>?): Unit = abiID3D10Device_22(ptr, StartSlot, NumViews, ppShaderResourceViews)
    fun GSSetShaderResources(StartSlot: UInt, NumViews: UInt, ppShaderResourceViews: CValuesRef<*>?): Unit = memScoped { GSSetShaderResources(StartSlot, NumViews, ppShaderResourceViews?.getPointer(this)) }
    fun GSSetSamplers(StartSlot: UInt, NumSamplers: UInt, ppSamplers: CPointer<*>?): Unit = abiID3D10Device_23(ptr, StartSlot, NumSamplers, ppSamplers)
    fun GSSetSamplers(StartSlot: UInt, NumSamplers: UInt, ppSamplers: CValuesRef<*>?): Unit = memScoped { GSSetSamplers(StartSlot, NumSamplers, ppSamplers?.getPointer(this)) }
    fun OMSetRenderTargets(NumViews: UInt, ppRenderTargetViews: CPointer<*>?, pDepthStencilView: CPointer<*>?): Unit = abiID3D10Device_24(ptr, NumViews, ppRenderTargetViews, pDepthStencilView)
    fun OMSetRenderTargets(NumViews: UInt, ppRenderTargetViews: CValuesRef<*>?, pDepthStencilView: CValuesRef<*>?): Unit = memScoped { OMSetRenderTargets(NumViews, ppRenderTargetViews?.getPointer(this), pDepthStencilView?.getPointer(this)) }
    fun OMSetBlendState(pBlendState: CPointer<*>?, BlendFactor: CPointer<*>?, SampleMask: UInt): Unit = abiID3D10Device_25(ptr, pBlendState, BlendFactor, SampleMask)
    fun OMSetBlendState(pBlendState: CValuesRef<*>?, BlendFactor: CValuesRef<*>?, SampleMask: UInt): Unit = memScoped { OMSetBlendState(pBlendState?.getPointer(this), BlendFactor?.getPointer(this), SampleMask) }
    fun OMSetDepthStencilState(pDepthStencilState: CPointer<*>?, StencilRef: UInt): Unit = abiID3D10Device_26(ptr, pDepthStencilState, StencilRef)
    fun OMSetDepthStencilState(pDepthStencilState: CValuesRef<*>?, StencilRef: UInt): Unit = memScoped { OMSetDepthStencilState(pDepthStencilState?.getPointer(this), StencilRef) }
    fun SOSetTargets(NumBuffers: UInt, ppSOTargets: CPointer<*>?, pOffsets: CPointer<*>?): Unit = abiID3D10Device_27(ptr, NumBuffers, ppSOTargets, pOffsets)
    fun SOSetTargets(NumBuffers: UInt, ppSOTargets: CValuesRef<*>?, pOffsets: CValuesRef<*>?): Unit = memScoped { SOSetTargets(NumBuffers, ppSOTargets?.getPointer(this), pOffsets?.getPointer(this)) }
    fun DrawAuto(): Unit = abiID3D10Device_28(ptr)
    fun RSSetState(pRasterizerState: CPointer<*>?): Unit = abiID3D10Device_29(ptr, pRasterizerState)
    fun RSSetState(pRasterizerState: CValuesRef<*>?): Unit = memScoped { RSSetState(pRasterizerState?.getPointer(this)) }
    fun RSSetViewports(NumViewports: UInt, pViewports: CPointer<*>?): Unit = abiID3D10Device_30(ptr, NumViewports, pViewports)
    fun RSSetViewports(NumViewports: UInt, pViewports: CValuesRef<*>?): Unit = memScoped { RSSetViewports(NumViewports, pViewports?.getPointer(this)) }
    fun RSSetScissorRects(NumRects: UInt, pRects: CPointer<*>?): Unit = abiID3D10Device_31(ptr, NumRects, pRects)
    fun RSSetScissorRects(NumRects: UInt, pRects: CValuesRef<*>?): Unit = memScoped { RSSetScissorRects(NumRects, pRects?.getPointer(this)) }
    fun CopySubresourceRegion(pDstResource: CPointer<*>?, DstSubresource: UInt, DstX: UInt, DstY: UInt, DstZ: UInt, pSrcResource: CPointer<*>?, SrcSubresource: UInt, pSrcBox: CPointer<*>?): Unit = abiID3D10Device_32(ptr, pDstResource, DstSubresource, DstX, DstY, DstZ, pSrcResource, SrcSubresource, pSrcBox)
    fun CopySubresourceRegion(pDstResource: CValuesRef<*>?, DstSubresource: UInt, DstX: UInt, DstY: UInt, DstZ: UInt, pSrcResource: CValuesRef<*>?, SrcSubresource: UInt, pSrcBox: CValuesRef<*>?): Unit = memScoped { CopySubresourceRegion(pDstResource?.getPointer(this), DstSubresource, DstX, DstY, DstZ, pSrcResource?.getPointer(this), SrcSubresource, pSrcBox?.getPointer(this)) }
    fun CopyResource(pDstResource: CPointer<*>?, pSrcResource: CPointer<*>?): Unit = abiID3D10Device_33(ptr, pDstResource, pSrcResource)
    fun CopyResource(pDstResource: CValuesRef<*>?, pSrcResource: CValuesRef<*>?): Unit = memScoped { CopyResource(pDstResource?.getPointer(this), pSrcResource?.getPointer(this)) }
    fun UpdateSubresource(pDstResource: CPointer<*>?, DstSubresource: UInt, pDstBox: CPointer<*>?, pSrcData: CPointer<*>?, SrcRowPitch: UInt, SrcDepthPitch: UInt): Unit = abiID3D10Device_34(ptr, pDstResource, DstSubresource, pDstBox, pSrcData, SrcRowPitch, SrcDepthPitch)
    fun UpdateSubresource(pDstResource: CValuesRef<*>?, DstSubresource: UInt, pDstBox: CValuesRef<*>?, pSrcData: CValuesRef<*>?, SrcRowPitch: UInt, SrcDepthPitch: UInt): Unit = memScoped { UpdateSubresource(pDstResource?.getPointer(this), DstSubresource, pDstBox?.getPointer(this), pSrcData?.getPointer(this), SrcRowPitch, SrcDepthPitch) }
    fun ClearRenderTargetView(pRenderTargetView: CPointer<*>?, ColorRGBA: CPointer<*>?): Unit = abiID3D10Device_35(ptr, pRenderTargetView, ColorRGBA)
    fun ClearRenderTargetView(pRenderTargetView: CValuesRef<*>?, ColorRGBA: CValuesRef<*>?): Unit = memScoped { ClearRenderTargetView(pRenderTargetView?.getPointer(this), ColorRGBA?.getPointer(this)) }
    fun ClearDepthStencilView(pDepthStencilView: CPointer<*>?, ClearFlags: UInt, Depth: Float, Stencil: UByte): Unit = abiID3D10Device_36(ptr, pDepthStencilView, ClearFlags, Depth, Stencil)
    fun ClearDepthStencilView(pDepthStencilView: CValuesRef<*>?, ClearFlags: UInt, Depth: Float, Stencil: UByte): Unit = memScoped { ClearDepthStencilView(pDepthStencilView?.getPointer(this), ClearFlags, Depth, Stencil) }
    fun GenerateMips(pShaderResourceView: CPointer<*>?): Unit = abiID3D10Device_37(ptr, pShaderResourceView)
    fun GenerateMips(pShaderResourceView: CValuesRef<*>?): Unit = memScoped { GenerateMips(pShaderResourceView?.getPointer(this)) }
    fun ResolveSubresource(pDstResource: CPointer<*>?, DstSubresource: UInt, pSrcResource: CPointer<*>?, SrcSubresource: UInt, Format: Int): Unit = abiID3D10Device_38(ptr, pDstResource, DstSubresource, pSrcResource, SrcSubresource, Format)
    fun ResolveSubresource(pDstResource: CValuesRef<*>?, DstSubresource: UInt, pSrcResource: CValuesRef<*>?, SrcSubresource: UInt, Format: Int): Unit = memScoped { ResolveSubresource(pDstResource?.getPointer(this), DstSubresource, pSrcResource?.getPointer(this), SrcSubresource, Format) }
    fun VSGetConstantBuffers(StartSlot: UInt, NumBuffers: UInt, ppConstantBuffers: CPointer<*>?): Unit = abiID3D10Device_39(ptr, StartSlot, NumBuffers, ppConstantBuffers)
    fun VSGetConstantBuffers(StartSlot: UInt, NumBuffers: UInt, ppConstantBuffers: CValuesRef<*>?): Unit = memScoped { VSGetConstantBuffers(StartSlot, NumBuffers, ppConstantBuffers?.getPointer(this)) }
    fun PSGetShaderResources(StartSlot: UInt, NumViews: UInt, ppShaderResourceViews: CPointer<*>?): Unit = abiID3D10Device_40(ptr, StartSlot, NumViews, ppShaderResourceViews)
    fun PSGetShaderResources(StartSlot: UInt, NumViews: UInt, ppShaderResourceViews: CValuesRef<*>?): Unit = memScoped { PSGetShaderResources(StartSlot, NumViews, ppShaderResourceViews?.getPointer(this)) }
    fun PSGetShader(ppPixelShader: CPointer<*>?): Unit = abiID3D10Device_41(ptr, ppPixelShader)
    fun PSGetShader(ppPixelShader: CValuesRef<*>?): Unit = memScoped { PSGetShader(ppPixelShader?.getPointer(this)) }
    fun PSGetSamplers(StartSlot: UInt, NumSamplers: UInt, ppSamplers: CPointer<*>?): Unit = abiID3D10Device_42(ptr, StartSlot, NumSamplers, ppSamplers)
    fun PSGetSamplers(StartSlot: UInt, NumSamplers: UInt, ppSamplers: CValuesRef<*>?): Unit = memScoped { PSGetSamplers(StartSlot, NumSamplers, ppSamplers?.getPointer(this)) }
    fun VSGetShader(ppVertexShader: CPointer<*>?): Unit = abiID3D10Device_43(ptr, ppVertexShader)
    fun VSGetShader(ppVertexShader: CValuesRef<*>?): Unit = memScoped { VSGetShader(ppVertexShader?.getPointer(this)) }
    fun PSGetConstantBuffers(StartSlot: UInt, NumBuffers: UInt, ppConstantBuffers: CPointer<*>?): Unit = abiID3D10Device_44(ptr, StartSlot, NumBuffers, ppConstantBuffers)
    fun PSGetConstantBuffers(StartSlot: UInt, NumBuffers: UInt, ppConstantBuffers: CValuesRef<*>?): Unit = memScoped { PSGetConstantBuffers(StartSlot, NumBuffers, ppConstantBuffers?.getPointer(this)) }
    fun IAGetInputLayout(ppInputLayout: CPointer<*>?): Unit = abiID3D10Device_45(ptr, ppInputLayout)
    fun IAGetInputLayout(ppInputLayout: CValuesRef<*>?): Unit = memScoped { IAGetInputLayout(ppInputLayout?.getPointer(this)) }
    fun IAGetVertexBuffers(StartSlot: UInt, NumBuffers: UInt, ppVertexBuffers: CPointer<*>?, pStrides: CPointer<*>?, pOffsets: CPointer<*>?): Unit = abiID3D10Device_46(ptr, StartSlot, NumBuffers, ppVertexBuffers, pStrides, pOffsets)
    fun IAGetVertexBuffers(StartSlot: UInt, NumBuffers: UInt, ppVertexBuffers: CValuesRef<*>?, pStrides: CValuesRef<*>?, pOffsets: CValuesRef<*>?): Unit = memScoped { IAGetVertexBuffers(StartSlot, NumBuffers, ppVertexBuffers?.getPointer(this), pStrides?.getPointer(this), pOffsets?.getPointer(this)) }
    fun IAGetIndexBuffer(pIndexBuffer: CPointer<*>?, Format: CPointer<*>?, Offset: CPointer<*>?): Unit = abiID3D10Device_47(ptr, pIndexBuffer, Format, Offset)
    fun IAGetIndexBuffer(pIndexBuffer: CValuesRef<*>?, Format: CValuesRef<*>?, Offset: CValuesRef<*>?): Unit = memScoped { IAGetIndexBuffer(pIndexBuffer?.getPointer(this), Format?.getPointer(this), Offset?.getPointer(this)) }
    fun GSGetConstantBuffers(StartSlot: UInt, NumBuffers: UInt, ppConstantBuffers: CPointer<*>?): Unit = abiID3D10Device_48(ptr, StartSlot, NumBuffers, ppConstantBuffers)
    fun GSGetConstantBuffers(StartSlot: UInt, NumBuffers: UInt, ppConstantBuffers: CValuesRef<*>?): Unit = memScoped { GSGetConstantBuffers(StartSlot, NumBuffers, ppConstantBuffers?.getPointer(this)) }
    fun GSGetShader(ppGeometryShader: CPointer<*>?): Unit = abiID3D10Device_49(ptr, ppGeometryShader)
    fun GSGetShader(ppGeometryShader: CValuesRef<*>?): Unit = memScoped { GSGetShader(ppGeometryShader?.getPointer(this)) }
    fun IAGetPrimitiveTopology(pTopology: CPointer<*>?): Unit = abiID3D10Device_50(ptr, pTopology)
    fun IAGetPrimitiveTopology(pTopology: CValuesRef<*>?): Unit = memScoped { IAGetPrimitiveTopology(pTopology?.getPointer(this)) }
    fun VSGetShaderResources(StartSlot: UInt, NumViews: UInt, ppShaderResourceViews: CPointer<*>?): Unit = abiID3D10Device_51(ptr, StartSlot, NumViews, ppShaderResourceViews)
    fun VSGetShaderResources(StartSlot: UInt, NumViews: UInt, ppShaderResourceViews: CValuesRef<*>?): Unit = memScoped { VSGetShaderResources(StartSlot, NumViews, ppShaderResourceViews?.getPointer(this)) }
    fun VSGetSamplers(StartSlot: UInt, NumSamplers: UInt, ppSamplers: CPointer<*>?): Unit = abiID3D10Device_52(ptr, StartSlot, NumSamplers, ppSamplers)
    fun VSGetSamplers(StartSlot: UInt, NumSamplers: UInt, ppSamplers: CValuesRef<*>?): Unit = memScoped { VSGetSamplers(StartSlot, NumSamplers, ppSamplers?.getPointer(this)) }
    fun GetPredication(ppPredicate: CPointer<*>?, pPredicateValue: CPointer<*>?): Unit = abiID3D10Device_53(ptr, ppPredicate, pPredicateValue)
    fun GetPredication(ppPredicate: CValuesRef<*>?, pPredicateValue: CValuesRef<*>?): Unit = memScoped { GetPredication(ppPredicate?.getPointer(this), pPredicateValue?.getPointer(this)) }
    fun GSGetShaderResources(StartSlot: UInt, NumViews: UInt, ppShaderResourceViews: CPointer<*>?): Unit = abiID3D10Device_54(ptr, StartSlot, NumViews, ppShaderResourceViews)
    fun GSGetShaderResources(StartSlot: UInt, NumViews: UInt, ppShaderResourceViews: CValuesRef<*>?): Unit = memScoped { GSGetShaderResources(StartSlot, NumViews, ppShaderResourceViews?.getPointer(this)) }
    fun GSGetSamplers(StartSlot: UInt, NumSamplers: UInt, ppSamplers: CPointer<*>?): Unit = abiID3D10Device_55(ptr, StartSlot, NumSamplers, ppSamplers)
    fun GSGetSamplers(StartSlot: UInt, NumSamplers: UInt, ppSamplers: CValuesRef<*>?): Unit = memScoped { GSGetSamplers(StartSlot, NumSamplers, ppSamplers?.getPointer(this)) }
    fun OMGetRenderTargets(NumViews: UInt, ppRenderTargetViews: CPointer<*>?, ppDepthStencilView: CPointer<*>?): Unit = abiID3D10Device_56(ptr, NumViews, ppRenderTargetViews, ppDepthStencilView)
    fun OMGetRenderTargets(NumViews: UInt, ppRenderTargetViews: CValuesRef<*>?, ppDepthStencilView: CValuesRef<*>?): Unit = memScoped { OMGetRenderTargets(NumViews, ppRenderTargetViews?.getPointer(this), ppDepthStencilView?.getPointer(this)) }
    fun OMGetBlendState(ppBlendState: CPointer<*>?, BlendFactor: CPointer<*>?, pSampleMask: CPointer<*>?): Unit = abiID3D10Device_57(ptr, ppBlendState, BlendFactor, pSampleMask)
    fun OMGetBlendState(ppBlendState: CValuesRef<*>?, BlendFactor: CValuesRef<*>?, pSampleMask: CValuesRef<*>?): Unit = memScoped { OMGetBlendState(ppBlendState?.getPointer(this), BlendFactor?.getPointer(this), pSampleMask?.getPointer(this)) }
    fun OMGetDepthStencilState(ppDepthStencilState: CPointer<*>?, pStencilRef: CPointer<*>?): Unit = abiID3D10Device_58(ptr, ppDepthStencilState, pStencilRef)
    fun OMGetDepthStencilState(ppDepthStencilState: CValuesRef<*>?, pStencilRef: CValuesRef<*>?): Unit = memScoped { OMGetDepthStencilState(ppDepthStencilState?.getPointer(this), pStencilRef?.getPointer(this)) }
    fun SOGetTargets(NumBuffers: UInt, ppSOTargets: CPointer<*>?, pOffsets: CPointer<*>?): Unit = abiID3D10Device_59(ptr, NumBuffers, ppSOTargets, pOffsets)
    fun SOGetTargets(NumBuffers: UInt, ppSOTargets: CValuesRef<*>?, pOffsets: CValuesRef<*>?): Unit = memScoped { SOGetTargets(NumBuffers, ppSOTargets?.getPointer(this), pOffsets?.getPointer(this)) }
    fun RSGetState(ppRasterizerState: CPointer<*>?): Unit = abiID3D10Device_60(ptr, ppRasterizerState)
    fun RSGetState(ppRasterizerState: CValuesRef<*>?): Unit = memScoped { RSGetState(ppRasterizerState?.getPointer(this)) }
    fun RSGetViewports(NumViewports: CPointer<*>?, pViewports: CPointer<*>?): Unit = abiID3D10Device_61(ptr, NumViewports, pViewports)
    fun RSGetViewports(NumViewports: CValuesRef<*>?, pViewports: CValuesRef<*>?): Unit = memScoped { RSGetViewports(NumViewports?.getPointer(this), pViewports?.getPointer(this)) }
    fun RSGetScissorRects(NumRects: CPointer<*>?, pRects: CPointer<*>?): Unit = abiID3D10Device_62(ptr, NumRects, pRects)
    fun RSGetScissorRects(NumRects: CValuesRef<*>?, pRects: CValuesRef<*>?): Unit = memScoped { RSGetScissorRects(NumRects?.getPointer(this), pRects?.getPointer(this)) }
    fun GetDeviceRemovedReason(): Int = checkHresult(abiID3D10Device_63(ptr))
    fun SetExceptionMode(RaiseFlags: UInt): Int = checkHresult(abiID3D10Device_64(ptr, RaiseFlags))
    fun GetExceptionMode(): UInt = abiID3D10Device_65(ptr)
    fun GetPrivateData(guid: CPointer<*>?, pDataSize: CPointer<*>?, pData: CPointer<*>?): Int = checkHresult(abiID3D10Device_66(ptr, guid, pDataSize, pData))
    fun GetPrivateData(guid: CValuesRef<*>?, pDataSize: CValuesRef<*>?, pData: CValuesRef<*>?): Int = memScoped { GetPrivateData(guid?.getPointer(this), pDataSize?.getPointer(this), pData?.getPointer(this)) }
    fun SetPrivateData(guid: CPointer<*>?, DataSize: UInt, pData: CPointer<*>?): Int = checkHresult(abiID3D10Device_67(ptr, guid, DataSize, pData))
    fun SetPrivateData(guid: CValuesRef<*>?, DataSize: UInt, pData: CValuesRef<*>?): Int = memScoped { SetPrivateData(guid?.getPointer(this), DataSize, pData?.getPointer(this)) }
    fun SetPrivateDataInterface(guid: CPointer<*>?, pData: CPointer<*>?): Int = checkHresult(abiID3D10Device_68(ptr, guid, pData))
    fun SetPrivateDataInterface(guid: CValuesRef<*>?, pData: CValuesRef<*>?): Int = memScoped { SetPrivateDataInterface(guid?.getPointer(this), pData?.getPointer(this)) }
    fun ClearState(): Unit = abiID3D10Device_69(ptr)
    fun Flush(): Unit = abiID3D10Device_70(ptr)
    fun CreateBuffer(pDesc: CPointer<*>?, pInitialData: CPointer<*>?, ppBuffer: CPointer<*>?): Int = checkHresult(abiID3D10Device_71(ptr, pDesc, pInitialData, ppBuffer))
    fun CreateBuffer(pDesc: CValuesRef<*>?, pInitialData: CValuesRef<*>?, ppBuffer: CValuesRef<*>?): Int = memScoped { CreateBuffer(pDesc?.getPointer(this), pInitialData?.getPointer(this), ppBuffer?.getPointer(this)) }
    fun CreateTexture1D(pDesc: CPointer<*>?, pInitialData: CPointer<*>?, ppTexture1D: CPointer<*>?): Int = checkHresult(abiID3D10Device_72(ptr, pDesc, pInitialData, ppTexture1D))
    fun CreateTexture1D(pDesc: CValuesRef<*>?, pInitialData: CValuesRef<*>?, ppTexture1D: CValuesRef<*>?): Int = memScoped { CreateTexture1D(pDesc?.getPointer(this), pInitialData?.getPointer(this), ppTexture1D?.getPointer(this)) }
    fun CreateTexture2D(pDesc: CPointer<*>?, pInitialData: CPointer<*>?, ppTexture2D: CPointer<*>?): Int = checkHresult(abiID3D10Device_73(ptr, pDesc, pInitialData, ppTexture2D))
    fun CreateTexture2D(pDesc: CValuesRef<*>?, pInitialData: CValuesRef<*>?, ppTexture2D: CValuesRef<*>?): Int = memScoped { CreateTexture2D(pDesc?.getPointer(this), pInitialData?.getPointer(this), ppTexture2D?.getPointer(this)) }
    fun CreateTexture3D(pDesc: CPointer<*>?, pInitialData: CPointer<*>?, ppTexture3D: CPointer<*>?): Int = checkHresult(abiID3D10Device_74(ptr, pDesc, pInitialData, ppTexture3D))
    fun CreateTexture3D(pDesc: CValuesRef<*>?, pInitialData: CValuesRef<*>?, ppTexture3D: CValuesRef<*>?): Int = memScoped { CreateTexture3D(pDesc?.getPointer(this), pInitialData?.getPointer(this), ppTexture3D?.getPointer(this)) }
    fun CreateShaderResourceView(pResource: CPointer<*>?, pDesc: CPointer<*>?, ppSRView: CPointer<*>?): Int = checkHresult(abiID3D10Device_75(ptr, pResource, pDesc, ppSRView))
    fun CreateShaderResourceView(pResource: CValuesRef<*>?, pDesc: CValuesRef<*>?, ppSRView: CValuesRef<*>?): Int = memScoped { CreateShaderResourceView(pResource?.getPointer(this), pDesc?.getPointer(this), ppSRView?.getPointer(this)) }
    fun CreateRenderTargetView(pResource: CPointer<*>?, pDesc: CPointer<*>?, ppRTView: CPointer<*>?): Int = checkHresult(abiID3D10Device_76(ptr, pResource, pDesc, ppRTView))
    fun CreateRenderTargetView(pResource: CValuesRef<*>?, pDesc: CValuesRef<*>?, ppRTView: CValuesRef<*>?): Int = memScoped { CreateRenderTargetView(pResource?.getPointer(this), pDesc?.getPointer(this), ppRTView?.getPointer(this)) }
    fun CreateDepthStencilView(pResource: CPointer<*>?, pDesc: CPointer<*>?, ppDepthStencilView: CPointer<*>?): Int = checkHresult(abiID3D10Device_77(ptr, pResource, pDesc, ppDepthStencilView))
    fun CreateDepthStencilView(pResource: CValuesRef<*>?, pDesc: CValuesRef<*>?, ppDepthStencilView: CValuesRef<*>?): Int = memScoped { CreateDepthStencilView(pResource?.getPointer(this), pDesc?.getPointer(this), ppDepthStencilView?.getPointer(this)) }
    fun CreateInputLayout(pInputElementDescs: CPointer<*>?, NumElements: UInt, pShaderBytecodeWithInputSignature: CPointer<*>?, BytecodeLength: ULong, ppInputLayout: CPointer<*>?): Int = checkHresult(abiID3D10Device_78(ptr, pInputElementDescs, NumElements, pShaderBytecodeWithInputSignature, BytecodeLength, ppInputLayout))
    fun CreateInputLayout(pInputElementDescs: CValuesRef<*>?, NumElements: UInt, pShaderBytecodeWithInputSignature: CValuesRef<*>?, BytecodeLength: ULong, ppInputLayout: CValuesRef<*>?): Int = memScoped { CreateInputLayout(pInputElementDescs?.getPointer(this), NumElements, pShaderBytecodeWithInputSignature?.getPointer(this), BytecodeLength, ppInputLayout?.getPointer(this)) }
    fun CreateVertexShader(pShaderBytecode: CPointer<*>?, BytecodeLength: ULong, ppVertexShader: CPointer<*>?): Int = checkHresult(abiID3D10Device_79(ptr, pShaderBytecode, BytecodeLength, ppVertexShader))
    fun CreateVertexShader(pShaderBytecode: CValuesRef<*>?, BytecodeLength: ULong, ppVertexShader: CValuesRef<*>?): Int = memScoped { CreateVertexShader(pShaderBytecode?.getPointer(this), BytecodeLength, ppVertexShader?.getPointer(this)) }
    fun CreateGeometryShader(pShaderBytecode: CPointer<*>?, BytecodeLength: ULong, ppGeometryShader: CPointer<*>?): Int = checkHresult(abiID3D10Device_80(ptr, pShaderBytecode, BytecodeLength, ppGeometryShader))
    fun CreateGeometryShader(pShaderBytecode: CValuesRef<*>?, BytecodeLength: ULong, ppGeometryShader: CValuesRef<*>?): Int = memScoped { CreateGeometryShader(pShaderBytecode?.getPointer(this), BytecodeLength, ppGeometryShader?.getPointer(this)) }
    fun CreateGeometryShaderWithStreamOutput(pShaderBytecode: CPointer<*>?, BytecodeLength: ULong, pSODeclaration: CPointer<*>?, NumEntries: UInt, OutputStreamStride: UInt, ppGeometryShader: CPointer<*>?): Int = checkHresult(abiID3D10Device_81(ptr, pShaderBytecode, BytecodeLength, pSODeclaration, NumEntries, OutputStreamStride, ppGeometryShader))
    fun CreateGeometryShaderWithStreamOutput(pShaderBytecode: CValuesRef<*>?, BytecodeLength: ULong, pSODeclaration: CValuesRef<*>?, NumEntries: UInt, OutputStreamStride: UInt, ppGeometryShader: CValuesRef<*>?): Int = memScoped { CreateGeometryShaderWithStreamOutput(pShaderBytecode?.getPointer(this), BytecodeLength, pSODeclaration?.getPointer(this), NumEntries, OutputStreamStride, ppGeometryShader?.getPointer(this)) }
    fun CreatePixelShader(pShaderBytecode: CPointer<*>?, BytecodeLength: ULong, ppPixelShader: CPointer<*>?): Int = checkHresult(abiID3D10Device_82(ptr, pShaderBytecode, BytecodeLength, ppPixelShader))
    fun CreatePixelShader(pShaderBytecode: CValuesRef<*>?, BytecodeLength: ULong, ppPixelShader: CValuesRef<*>?): Int = memScoped { CreatePixelShader(pShaderBytecode?.getPointer(this), BytecodeLength, ppPixelShader?.getPointer(this)) }
    fun CreateBlendState(pBlendStateDesc: CPointer<*>?, ppBlendState: CPointer<*>?): Int = checkHresult(abiID3D10Device_83(ptr, pBlendStateDesc, ppBlendState))
    fun CreateBlendState(pBlendStateDesc: CValuesRef<*>?, ppBlendState: CValuesRef<*>?): Int = memScoped { CreateBlendState(pBlendStateDesc?.getPointer(this), ppBlendState?.getPointer(this)) }
    fun CreateDepthStencilState(pDepthStencilDesc: CPointer<*>?, ppDepthStencilState: CPointer<*>?): Int = checkHresult(abiID3D10Device_84(ptr, pDepthStencilDesc, ppDepthStencilState))
    fun CreateDepthStencilState(pDepthStencilDesc: CValuesRef<*>?, ppDepthStencilState: CValuesRef<*>?): Int = memScoped { CreateDepthStencilState(pDepthStencilDesc?.getPointer(this), ppDepthStencilState?.getPointer(this)) }
    fun CreateRasterizerState(pRasterizerDesc: CPointer<*>?, ppRasterizerState: CPointer<*>?): Int = checkHresult(abiID3D10Device_85(ptr, pRasterizerDesc, ppRasterizerState))
    fun CreateRasterizerState(pRasterizerDesc: CValuesRef<*>?, ppRasterizerState: CValuesRef<*>?): Int = memScoped { CreateRasterizerState(pRasterizerDesc?.getPointer(this), ppRasterizerState?.getPointer(this)) }
    fun CreateSamplerState(pSamplerDesc: CPointer<*>?, ppSamplerState: CPointer<*>?): Int = checkHresult(abiID3D10Device_86(ptr, pSamplerDesc, ppSamplerState))
    fun CreateSamplerState(pSamplerDesc: CValuesRef<*>?, ppSamplerState: CValuesRef<*>?): Int = memScoped { CreateSamplerState(pSamplerDesc?.getPointer(this), ppSamplerState?.getPointer(this)) }
    fun CreateQuery(pQueryDesc: CPointer<*>?, ppQuery: CPointer<*>?): Int = checkHresult(abiID3D10Device_87(ptr, pQueryDesc, ppQuery))
    fun CreateQuery(pQueryDesc: CValuesRef<*>?, ppQuery: CValuesRef<*>?): Int = memScoped { CreateQuery(pQueryDesc?.getPointer(this), ppQuery?.getPointer(this)) }
    fun CreatePredicate(pPredicateDesc: CPointer<*>?, ppPredicate: CPointer<*>?): Int = checkHresult(abiID3D10Device_88(ptr, pPredicateDesc, ppPredicate))
    fun CreatePredicate(pPredicateDesc: CValuesRef<*>?, ppPredicate: CValuesRef<*>?): Int = memScoped { CreatePredicate(pPredicateDesc?.getPointer(this), ppPredicate?.getPointer(this)) }
    fun CreateCounter(pCounterDesc: CPointer<*>?, ppCounter: CPointer<*>?): Int = checkHresult(abiID3D10Device_89(ptr, pCounterDesc, ppCounter))
    fun CreateCounter(pCounterDesc: CValuesRef<*>?, ppCounter: CValuesRef<*>?): Int = memScoped { CreateCounter(pCounterDesc?.getPointer(this), ppCounter?.getPointer(this)) }
    fun CheckFormatSupport(Format: Int, pFormatSupport: CPointer<*>?): Int = checkHresult(abiID3D10Device_90(ptr, Format, pFormatSupport))
    fun CheckFormatSupport(Format: Int, pFormatSupport: CValuesRef<*>?): Int = memScoped { CheckFormatSupport(Format, pFormatSupport?.getPointer(this)) }
    fun CheckMultisampleQualityLevels(Format: Int, SampleCount: UInt, pNumQualityLevels: CPointer<*>?): Int = checkHresult(abiID3D10Device_91(ptr, Format, SampleCount, pNumQualityLevels))
    fun CheckMultisampleQualityLevels(Format: Int, SampleCount: UInt, pNumQualityLevels: CValuesRef<*>?): Int = memScoped { CheckMultisampleQualityLevels(Format, SampleCount, pNumQualityLevels?.getPointer(this)) }
    fun CheckCounterInfo(pCounterInfo: CPointer<*>?): Unit = abiID3D10Device_92(ptr, pCounterInfo)
    fun CheckCounterInfo(pCounterInfo: CValuesRef<*>?): Unit = memScoped { CheckCounterInfo(pCounterInfo?.getPointer(this)) }
    fun CheckCounter(pDesc: CPointer<*>?, pType: CPointer<*>?, pActiveCounters: CPointer<*>?, szName: CPointer<*>?, pNameLength: CPointer<*>?, szUnits: CPointer<*>?, pUnitsLength: CPointer<*>?, szDescription: CPointer<*>?, pDescriptionLength: CPointer<*>?): Int = checkHresult(abiID3D10Device_93(ptr, pDesc, pType, pActiveCounters, szName, pNameLength, szUnits, pUnitsLength, szDescription, pDescriptionLength))
    fun CheckCounter(pDesc: CValuesRef<*>?, pType: CValuesRef<*>?, pActiveCounters: CValuesRef<*>?, szName: CValuesRef<*>?, pNameLength: CValuesRef<*>?, szUnits: CValuesRef<*>?, pUnitsLength: CValuesRef<*>?, szDescription: CValuesRef<*>?, pDescriptionLength: CValuesRef<*>?): Int = memScoped { CheckCounter(pDesc?.getPointer(this), pType?.getPointer(this), pActiveCounters?.getPointer(this), szName?.getPointer(this), pNameLength?.getPointer(this), szUnits?.getPointer(this), pUnitsLength?.getPointer(this), szDescription?.getPointer(this), pDescriptionLength?.getPointer(this)) }
    fun GetCreationFlags(): UInt = abiID3D10Device_94(ptr)
    fun OpenSharedResource(hResource: CPointer<*>?, ReturnedInterface: CPointer<*>?, ppResource: CPointer<*>?): Int = checkHresult(abiID3D10Device_95(ptr, hResource, ReturnedInterface, ppResource))
    fun OpenSharedResource(hResource: CValuesRef<*>?, ReturnedInterface: CValuesRef<*>?, ppResource: CValuesRef<*>?): Int = memScoped { OpenSharedResource(hResource?.getPointer(this), ReturnedInterface?.getPointer(this), ppResource?.getPointer(this)) }
    fun SetTextFilterSize(Width: UInt, Height: UInt): Unit = abiID3D10Device_96(ptr, Width, Height)
    fun GetTextFilterSize(pWidth: CPointer<*>?, pHeight: CPointer<*>?): Unit = abiID3D10Device_97(ptr, pWidth, pHeight)
    fun GetTextFilterSize(pWidth: CValuesRef<*>?, pHeight: CValuesRef<*>?): Unit = memScoped { GetTextFilterSize(pWidth?.getPointer(this), pHeight?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9b7e4c0fu, 0x342cu, 0x4106u, 0xa19f4f2704f689f0uL)
    }
}

interface ID3D10DeviceImpl {
    fun GetDeviceRemovedReason(): Int
    fun SetExceptionMode(RaiseFlags: UInt): Int
    fun GetPrivateData(guid: COpaquePointer?, pDataSize: COpaquePointer?, pData: COpaquePointer?): Int
    fun SetPrivateData(guid: COpaquePointer?, DataSize: UInt, pData: COpaquePointer?): Int
    fun SetPrivateDataInterface(guid: COpaquePointer?, pData: COpaquePointer?): Int
    fun CreateBuffer(pDesc: COpaquePointer?, pInitialData: COpaquePointer?, ppBuffer: COpaquePointer?): Int
    fun CreateTexture1D(pDesc: COpaquePointer?, pInitialData: COpaquePointer?, ppTexture1D: COpaquePointer?): Int
    fun CreateTexture2D(pDesc: COpaquePointer?, pInitialData: COpaquePointer?, ppTexture2D: COpaquePointer?): Int
    fun CreateTexture3D(pDesc: COpaquePointer?, pInitialData: COpaquePointer?, ppTexture3D: COpaquePointer?): Int
    fun CreateShaderResourceView(pResource: COpaquePointer?, pDesc: COpaquePointer?, ppSRView: COpaquePointer?): Int
    fun CreateRenderTargetView(pResource: COpaquePointer?, pDesc: COpaquePointer?, ppRTView: COpaquePointer?): Int
    fun CreateDepthStencilView(pResource: COpaquePointer?, pDesc: COpaquePointer?, ppDepthStencilView: COpaquePointer?): Int
    fun CreateInputLayout(pInputElementDescs: COpaquePointer?, NumElements: UInt, pShaderBytecodeWithInputSignature: COpaquePointer?, BytecodeLength: ULong, ppInputLayout: COpaquePointer?): Int
    fun CreateVertexShader(pShaderBytecode: COpaquePointer?, BytecodeLength: ULong, ppVertexShader: COpaquePointer?): Int
    fun CreateGeometryShader(pShaderBytecode: COpaquePointer?, BytecodeLength: ULong, ppGeometryShader: COpaquePointer?): Int
    fun CreateGeometryShaderWithStreamOutput(pShaderBytecode: COpaquePointer?, BytecodeLength: ULong, pSODeclaration: COpaquePointer?, NumEntries: UInt, OutputStreamStride: UInt, ppGeometryShader: COpaquePointer?): Int
    fun CreatePixelShader(pShaderBytecode: COpaquePointer?, BytecodeLength: ULong, ppPixelShader: COpaquePointer?): Int
    fun CreateBlendState(pBlendStateDesc: COpaquePointer?, ppBlendState: COpaquePointer?): Int
    fun CreateDepthStencilState(pDepthStencilDesc: COpaquePointer?, ppDepthStencilState: COpaquePointer?): Int
    fun CreateRasterizerState(pRasterizerDesc: COpaquePointer?, ppRasterizerState: COpaquePointer?): Int
    fun CreateSamplerState(pSamplerDesc: COpaquePointer?, ppSamplerState: COpaquePointer?): Int
    fun CreateQuery(pQueryDesc: COpaquePointer?, ppQuery: COpaquePointer?): Int
    fun CreatePredicate(pPredicateDesc: COpaquePointer?, ppPredicate: COpaquePointer?): Int
    fun CreateCounter(pCounterDesc: COpaquePointer?, ppCounter: COpaquePointer?): Int
    fun CheckFormatSupport(Format: Int, pFormatSupport: COpaquePointer?): Int
    fun CheckMultisampleQualityLevels(Format: Int, SampleCount: UInt, pNumQualityLevels: COpaquePointer?): Int
    fun CheckCounter(pDesc: COpaquePointer?, pType: COpaquePointer?, pActiveCounters: COpaquePointer?, szName: COpaquePointer?, pNameLength: COpaquePointer?, szUnits: COpaquePointer?, pUnitsLength: COpaquePointer?, szDescription: COpaquePointer?, pDescriptionLength: COpaquePointer?): Int
    fun OpenSharedResource(hResource: COpaquePointer?, ReturnedInterface: COpaquePointer?, ppResource: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9b7e4c0fu, 0x342cu, 0x4106u, 0xa19f4f2704f689f0uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x9b7e4c0fu, 0x342cu, 0x4106u, 0xa19f4f2704f689f0uL)), listOf(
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
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID3D10DeviceImpl).GetDeviceRemovedReason() } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ID3D10DeviceImpl).SetExceptionMode(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID3D10DeviceImpl).GetPrivateData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ID3D10DeviceImpl).SetPrivateData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID3D10DeviceImpl).SetPrivateDataInterface(a0, a1) } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID3D10DeviceImpl).CreateBuffer(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID3D10DeviceImpl).CreateTexture1D(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID3D10DeviceImpl).CreateTexture2D(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID3D10DeviceImpl).CreateTexture3D(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID3D10DeviceImpl).CreateShaderResourceView(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID3D10DeviceImpl).CreateRenderTargetView(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID3D10DeviceImpl).CreateDepthStencilView(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: ULong, a4: COpaquePointer? -> implemented(self) { (it as ID3D10DeviceImpl).CreateInputLayout(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: ULong, a2: COpaquePointer? -> implemented(self) { (it as ID3D10DeviceImpl).CreateVertexShader(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: ULong, a2: COpaquePointer? -> implemented(self) { (it as ID3D10DeviceImpl).CreateGeometryShader(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: ULong, a2: COpaquePointer?, a3: UInt, a4: UInt, a5: COpaquePointer? -> implemented(self) { (it as ID3D10DeviceImpl).CreateGeometryShaderWithStreamOutput(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: ULong, a2: COpaquePointer? -> implemented(self) { (it as ID3D10DeviceImpl).CreatePixelShader(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID3D10DeviceImpl).CreateBlendState(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID3D10DeviceImpl).CreateDepthStencilState(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID3D10DeviceImpl).CreateRasterizerState(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID3D10DeviceImpl).CreateSamplerState(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID3D10DeviceImpl).CreateQuery(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID3D10DeviceImpl).CreatePredicate(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID3D10DeviceImpl).CreateCounter(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ID3D10DeviceImpl).CheckFormatSupport(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ID3D10DeviceImpl).CheckMultisampleQualityLevels(a0, a1, a2) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer?, a8: COpaquePointer? -> implemented(self) { (it as ID3D10DeviceImpl).CheckCounter(a0, a1, a2, a3, a4, a5, a6, a7, a8) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID3D10DeviceImpl).OpenSharedResource(a0, a1, a2) } },
                null,
                null,
            ))
        }
    }
}

private fun abiID3D10Device1_98(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 98).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiID3D10Device1_99(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 99).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiID3D10Device1_100(self: COpaquePointer?): Int = method(self, 100).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class ID3D10Device1(ptr: COpaquePointer) : ID3D10Device(ptr) {
    fun CreateShaderResourceView1(pResource: CPointer<*>?, pDesc: CPointer<*>?, ppSRView: CPointer<*>?): Int = checkHresult(abiID3D10Device1_98(ptr, pResource, pDesc, ppSRView))
    fun CreateShaderResourceView1(pResource: CValuesRef<*>?, pDesc: CValuesRef<*>?, ppSRView: CValuesRef<*>?): Int = memScoped { CreateShaderResourceView1(pResource?.getPointer(this), pDesc?.getPointer(this), ppSRView?.getPointer(this)) }
    fun CreateBlendState1(pBlendStateDesc: CPointer<*>?, ppBlendState: CPointer<*>?): Int = checkHresult(abiID3D10Device1_99(ptr, pBlendStateDesc, ppBlendState))
    fun CreateBlendState1(pBlendStateDesc: CValuesRef<*>?, ppBlendState: CValuesRef<*>?): Int = memScoped { CreateBlendState1(pBlendStateDesc?.getPointer(this), ppBlendState?.getPointer(this)) }
    fun GetFeatureLevel(): Int = abiID3D10Device1_100(ptr)

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9b7e4c8fu, 0x342cu, 0x4106u, 0xa19f4f2704f689f0uL)
    }
}

interface ID3D10Device1Impl : ID3D10DeviceImpl {
    fun CreateShaderResourceView1(pResource: COpaquePointer?, pDesc: COpaquePointer?, ppSRView: COpaquePointer?): Int
    fun CreateBlendState1(pBlendStateDesc: COpaquePointer?, ppBlendState: COpaquePointer?): Int
    fun GetFeatureLevel(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9b7e4c8fu, 0x342cu, 0x4106u, 0xa19f4f2704f689f0uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x9b7e4c8fu, 0x342cu, 0x4106u, 0xa19f4f2704f689f0uL), guidOf(0x9b7e4c0fu, 0x342cu, 0x4106u, 0xa19f4f2704f689f0uL)), listOf(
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
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID3D10Device1Impl).GetDeviceRemovedReason() } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ID3D10Device1Impl).SetExceptionMode(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID3D10Device1Impl).GetPrivateData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ID3D10Device1Impl).SetPrivateData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID3D10Device1Impl).SetPrivateDataInterface(a0, a1) } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID3D10Device1Impl).CreateBuffer(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID3D10Device1Impl).CreateTexture1D(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID3D10Device1Impl).CreateTexture2D(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID3D10Device1Impl).CreateTexture3D(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID3D10Device1Impl).CreateShaderResourceView(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID3D10Device1Impl).CreateRenderTargetView(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID3D10Device1Impl).CreateDepthStencilView(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: ULong, a4: COpaquePointer? -> implemented(self) { (it as ID3D10Device1Impl).CreateInputLayout(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: ULong, a2: COpaquePointer? -> implemented(self) { (it as ID3D10Device1Impl).CreateVertexShader(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: ULong, a2: COpaquePointer? -> implemented(self) { (it as ID3D10Device1Impl).CreateGeometryShader(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: ULong, a2: COpaquePointer?, a3: UInt, a4: UInt, a5: COpaquePointer? -> implemented(self) { (it as ID3D10Device1Impl).CreateGeometryShaderWithStreamOutput(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: ULong, a2: COpaquePointer? -> implemented(self) { (it as ID3D10Device1Impl).CreatePixelShader(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID3D10Device1Impl).CreateBlendState(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID3D10Device1Impl).CreateDepthStencilState(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID3D10Device1Impl).CreateRasterizerState(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID3D10Device1Impl).CreateSamplerState(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID3D10Device1Impl).CreateQuery(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID3D10Device1Impl).CreatePredicate(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID3D10Device1Impl).CreateCounter(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ID3D10Device1Impl).CheckFormatSupport(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ID3D10Device1Impl).CheckMultisampleQualityLevels(a0, a1, a2) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer?, a8: COpaquePointer? -> implemented(self) { (it as ID3D10Device1Impl).CheckCounter(a0, a1, a2, a3, a4, a5, a6, a7, a8) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID3D10Device1Impl).OpenSharedResource(a0, a1, a2) } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID3D10Device1Impl).CreateShaderResourceView1(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID3D10Device1Impl).CreateBlendState1(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID3D10Device1Impl).GetFeatureLevel() } },
            ))
        }
    }
}

private fun abiID3D10DeviceChild_3(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 3).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

private fun abiID3D10DeviceChild_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiID3D10DeviceChild_5(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiID3D10DeviceChild_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class ID3D10DeviceChild(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetDevice(ppDevice: CPointer<*>?): Unit = abiID3D10DeviceChild_3(ptr, ppDevice)
    fun GetDevice(ppDevice: CValuesRef<*>?): Unit = memScoped { GetDevice(ppDevice?.getPointer(this)) }
    fun GetPrivateData(guid: CPointer<*>?, pDataSize: CPointer<*>?, pData: CPointer<*>?): Int = checkHresult(abiID3D10DeviceChild_4(ptr, guid, pDataSize, pData))
    fun GetPrivateData(guid: CValuesRef<*>?, pDataSize: CValuesRef<*>?, pData: CValuesRef<*>?): Int = memScoped { GetPrivateData(guid?.getPointer(this), pDataSize?.getPointer(this), pData?.getPointer(this)) }
    fun SetPrivateData(guid: CPointer<*>?, DataSize: UInt, pData: CPointer<*>?): Int = checkHresult(abiID3D10DeviceChild_5(ptr, guid, DataSize, pData))
    fun SetPrivateData(guid: CValuesRef<*>?, DataSize: UInt, pData: CValuesRef<*>?): Int = memScoped { SetPrivateData(guid?.getPointer(this), DataSize, pData?.getPointer(this)) }
    fun SetPrivateDataInterface(guid: CPointer<*>?, pData: CPointer<*>?): Int = checkHresult(abiID3D10DeviceChild_6(ptr, guid, pData))
    fun SetPrivateDataInterface(guid: CValuesRef<*>?, pData: CValuesRef<*>?): Int = memScoped { SetPrivateDataInterface(guid?.getPointer(this), pData?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9b7e4c00u, 0x342cu, 0x4106u, 0xa19f4f2704f689f0uL)
    }
}

interface ID3D10DeviceChildImpl {
    fun GetPrivateData(guid: COpaquePointer?, pDataSize: COpaquePointer?, pData: COpaquePointer?): Int
    fun SetPrivateData(guid: COpaquePointer?, DataSize: UInt, pData: COpaquePointer?): Int
    fun SetPrivateDataInterface(guid: COpaquePointer?, pData: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9b7e4c00u, 0x342cu, 0x4106u, 0xa19f4f2704f689f0uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x9b7e4c00u, 0x342cu, 0x4106u, 0xa19f4f2704f689f0uL)), listOf(
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID3D10DeviceChildImpl).GetPrivateData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ID3D10DeviceChildImpl).SetPrivateData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID3D10DeviceChildImpl).SetPrivateDataInterface(a0, a1) } },
            ))
        }
    }
}

private fun abiID3D10Effect_3(self: COpaquePointer?): Int = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiID3D10Effect_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiID3D10Effect_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiID3D10Effect_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiID3D10Effect_7(self: COpaquePointer?, a0: UInt): COpaquePointer? = method(self, 7).toCPointer<CFunction<(Long, Int) -> Long>>()!!(address(self), a0.toInt()).toCPointer<COpaque>()

private fun abiID3D10Effect_8(self: COpaquePointer?, a0: CPointer<*>?): COpaquePointer? = method(self, 8).toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(self), address(a0)).toCPointer<COpaque>()

private fun abiID3D10Effect_9(self: COpaquePointer?, a0: UInt): COpaquePointer? = method(self, 9).toCPointer<CFunction<(Long, Int) -> Long>>()!!(address(self), a0.toInt()).toCPointer<COpaque>()

private fun abiID3D10Effect_10(self: COpaquePointer?, a0: CPointer<*>?): COpaquePointer? = method(self, 10).toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(self), address(a0)).toCPointer<COpaque>()

private fun abiID3D10Effect_11(self: COpaquePointer?, a0: CPointer<*>?): COpaquePointer? = method(self, 11).toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(self), address(a0)).toCPointer<COpaque>()

private fun abiID3D10Effect_12(self: COpaquePointer?, a0: UInt): COpaquePointer? = method(self, 12).toCPointer<CFunction<(Long, Int) -> Long>>()!!(address(self), a0.toInt()).toCPointer<COpaque>()

private fun abiID3D10Effect_13(self: COpaquePointer?, a0: CPointer<*>?): COpaquePointer? = method(self, 13).toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(self), address(a0)).toCPointer<COpaque>()

private fun abiID3D10Effect_14(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiID3D10Effect_15(self: COpaquePointer?): Int = method(self, 15).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class ID3D10Effect(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun IsValid(): Int = abiID3D10Effect_3(ptr)
    fun IsPool(): Int = abiID3D10Effect_4(ptr)
    fun GetDevice(ppDevice: CPointer<*>?): Int = checkHresult(abiID3D10Effect_5(ptr, ppDevice))
    fun GetDevice(ppDevice: CValuesRef<*>?): Int = memScoped { GetDevice(ppDevice?.getPointer(this)) }
    fun GetDesc(pDesc: CPointer<*>?): Int = checkHresult(abiID3D10Effect_6(ptr, pDesc))
    fun GetDesc(pDesc: CValuesRef<*>?): Int = memScoped { GetDesc(pDesc?.getPointer(this)) }
    fun GetConstantBufferByIndex(Index: UInt): COpaquePointer? = abiID3D10Effect_7(ptr, Index)
    fun GetConstantBufferByName(Name: CPointer<*>?): COpaquePointer? = abiID3D10Effect_8(ptr, Name)
    fun GetConstantBufferByName(Name: CValuesRef<*>?): COpaquePointer? = memScoped { GetConstantBufferByName(Name?.getPointer(this)) }
    fun GetVariableByIndex(Index: UInt): COpaquePointer? = abiID3D10Effect_9(ptr, Index)
    fun GetVariableByName(Name: CPointer<*>?): COpaquePointer? = abiID3D10Effect_10(ptr, Name)
    fun GetVariableByName(Name: CValuesRef<*>?): COpaquePointer? = memScoped { GetVariableByName(Name?.getPointer(this)) }
    fun GetVariableBySemantic(Semantic: CPointer<*>?): COpaquePointer? = abiID3D10Effect_11(ptr, Semantic)
    fun GetVariableBySemantic(Semantic: CValuesRef<*>?): COpaquePointer? = memScoped { GetVariableBySemantic(Semantic?.getPointer(this)) }
    fun GetTechniqueByIndex(Index: UInt): COpaquePointer? = abiID3D10Effect_12(ptr, Index)
    fun GetTechniqueByName(Name: CPointer<*>?): COpaquePointer? = abiID3D10Effect_13(ptr, Name)
    fun GetTechniqueByName(Name: CValuesRef<*>?): COpaquePointer? = memScoped { GetTechniqueByName(Name?.getPointer(this)) }
    fun Optimize(): Int = checkHresult(abiID3D10Effect_14(ptr))
    fun IsOptimized(): Int = abiID3D10Effect_15(ptr)

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51b0ca8bu, 0xec0bu, 0x4519u, 0x870d8ee1cb5017c7uL)
    }
}

interface ID3D10EffectImpl {
    fun IsValid(): Int
    fun IsPool(): Int
    fun GetDevice(ppDevice: COpaquePointer?): Int
    fun GetDesc(pDesc: COpaquePointer?): Int
    fun Optimize(): Int
    fun IsOptimized(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51b0ca8bu, 0xec0bu, 0x4519u, 0x870d8ee1cb5017c7uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x51b0ca8bu, 0xec0bu, 0x4519u, 0x870d8ee1cb5017c7uL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID3D10EffectImpl).IsValid() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID3D10EffectImpl).IsPool() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID3D10EffectImpl).GetDevice(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID3D10EffectImpl).GetDesc(a0) } },
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID3D10EffectImpl).Optimize() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID3D10EffectImpl).IsOptimized() } },
            ))
        }
    }
}

private fun abiID3D10EffectBlendVariable_25(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiID3D10EffectBlendVariable_26(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

open class ID3D10EffectBlendVariable(ptr: COpaquePointer) : ID3D10EffectVariable(ptr) {
    fun GetBlendState(Index: UInt, ppBlendState: CPointer<*>?): Int = checkHresult(abiID3D10EffectBlendVariable_25(ptr, Index, ppBlendState))
    fun GetBlendState(Index: UInt, ppBlendState: CValuesRef<*>?): Int = memScoped { GetBlendState(Index, ppBlendState?.getPointer(this)) }
    fun GetBackingStore(Index: UInt, pBlendDesc: CPointer<*>?): Int = checkHresult(abiID3D10EffectBlendVariable_26(ptr, Index, pBlendDesc))
    fun GetBackingStore(Index: UInt, pBlendDesc: CValuesRef<*>?): Int = memScoped { GetBackingStore(Index, pBlendDesc?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1fcd2294u, 0xdf6du, 0x4eaeu, 0x86b30e9160cfb07buL)
    }
}

interface ID3D10EffectBlendVariableImpl : ID3D10EffectVariableImpl {
    fun GetBlendState(Index: UInt, ppBlendState: COpaquePointer?): Int
    fun GetBackingStore(Index: UInt, pBlendDesc: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1fcd2294u, 0xdf6du, 0x4eaeu, 0x86b30e9160cfb07buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x1fcd2294u, 0xdf6du, 0x4eaeu, 0x86b30e9160cfb07buL), guidOf(0xae897105u, 0xe6u, 0x45bfu, 0xbb8e281dd6db8e1buL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID3D10EffectBlendVariableImpl).IsValid() } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID3D10EffectBlendVariableImpl).GetDesc(a0) } },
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
                null,
                null,
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt -> implemented(self) { (it as ID3D10EffectBlendVariableImpl).SetRawValue(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt -> implemented(self) { (it as ID3D10EffectBlendVariableImpl).GetRawValue(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ID3D10EffectBlendVariableImpl).GetBlendState(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ID3D10EffectBlendVariableImpl).GetBackingStore(a0, a1) } },
            ))
        }
    }
}

private fun abiID3D10EffectConstantBuffer_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiID3D10EffectConstantBuffer_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiID3D10EffectConstantBuffer_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiID3D10EffectConstantBuffer_28(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ID3D10EffectConstantBuffer(ptr: COpaquePointer) : ID3D10EffectVariable(ptr) {
    fun SetConstantBuffer(pConstantBuffer: CPointer<*>?): Int = checkHresult(abiID3D10EffectConstantBuffer_25(ptr, pConstantBuffer))
    fun SetConstantBuffer(pConstantBuffer: CValuesRef<*>?): Int = memScoped { SetConstantBuffer(pConstantBuffer?.getPointer(this)) }
    fun GetConstantBuffer(ppConstantBuffer: CPointer<*>?): Int = checkHresult(abiID3D10EffectConstantBuffer_26(ptr, ppConstantBuffer))
    fun GetConstantBuffer(ppConstantBuffer: CValuesRef<*>?): Int = memScoped { GetConstantBuffer(ppConstantBuffer?.getPointer(this)) }
    fun SetTextureBuffer(pTextureBuffer: CPointer<*>?): Int = checkHresult(abiID3D10EffectConstantBuffer_27(ptr, pTextureBuffer))
    fun SetTextureBuffer(pTextureBuffer: CValuesRef<*>?): Int = memScoped { SetTextureBuffer(pTextureBuffer?.getPointer(this)) }
    fun GetTextureBuffer(ppTextureBuffer: CPointer<*>?): Int = checkHresult(abiID3D10EffectConstantBuffer_28(ptr, ppTextureBuffer))
    fun GetTextureBuffer(ppTextureBuffer: CValuesRef<*>?): Int = memScoped { GetTextureBuffer(ppTextureBuffer?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x56648f4du, 0xcc8bu, 0x4444u, 0xa5adb5a3d76e91b3uL)
    }
}

interface ID3D10EffectConstantBufferImpl : ID3D10EffectVariableImpl {
    fun SetConstantBuffer(pConstantBuffer: COpaquePointer?): Int
    fun GetConstantBuffer(ppConstantBuffer: COpaquePointer?): Int
    fun SetTextureBuffer(pTextureBuffer: COpaquePointer?): Int
    fun GetTextureBuffer(ppTextureBuffer: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x56648f4du, 0xcc8bu, 0x4444u, 0xa5adb5a3d76e91b3uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x56648f4du, 0xcc8bu, 0x4444u, 0xa5adb5a3d76e91b3uL), guidOf(0xae897105u, 0xe6u, 0x45bfu, 0xbb8e281dd6db8e1buL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID3D10EffectConstantBufferImpl).IsValid() } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID3D10EffectConstantBufferImpl).GetDesc(a0) } },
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
                null,
                null,
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt -> implemented(self) { (it as ID3D10EffectConstantBufferImpl).SetRawValue(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt -> implemented(self) { (it as ID3D10EffectConstantBufferImpl).GetRawValue(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID3D10EffectConstantBufferImpl).SetConstantBuffer(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID3D10EffectConstantBufferImpl).GetConstantBuffer(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID3D10EffectConstantBufferImpl).SetTextureBuffer(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID3D10EffectConstantBufferImpl).GetTextureBuffer(a0) } },
            ))
        }
    }
}

private fun abiID3D10EffectDepthStencilVariable_25(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiID3D10EffectDepthStencilVariable_26(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

open class ID3D10EffectDepthStencilVariable(ptr: COpaquePointer) : ID3D10EffectVariable(ptr) {
    fun GetDepthStencilState(Index: UInt, ppDepthStencilState: CPointer<*>?): Int = checkHresult(abiID3D10EffectDepthStencilVariable_25(ptr, Index, ppDepthStencilState))
    fun GetDepthStencilState(Index: UInt, ppDepthStencilState: CValuesRef<*>?): Int = memScoped { GetDepthStencilState(Index, ppDepthStencilState?.getPointer(this)) }
    fun GetBackingStore(Index: UInt, pDepthStencilDesc: CPointer<*>?): Int = checkHresult(abiID3D10EffectDepthStencilVariable_26(ptr, Index, pDepthStencilDesc))
    fun GetBackingStore(Index: UInt, pDepthStencilDesc: CValuesRef<*>?): Int = memScoped { GetBackingStore(Index, pDepthStencilDesc?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xaf482368u, 0x330au, 0x46a5u, 0x9a5c01c71af24c8duL)
    }
}

interface ID3D10EffectDepthStencilVariableImpl : ID3D10EffectVariableImpl {
    fun GetDepthStencilState(Index: UInt, ppDepthStencilState: COpaquePointer?): Int
    fun GetBackingStore(Index: UInt, pDepthStencilDesc: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xaf482368u, 0x330au, 0x46a5u, 0x9a5c01c71af24c8duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xaf482368u, 0x330au, 0x46a5u, 0x9a5c01c71af24c8duL), guidOf(0xae897105u, 0xe6u, 0x45bfu, 0xbb8e281dd6db8e1buL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID3D10EffectDepthStencilVariableImpl).IsValid() } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID3D10EffectDepthStencilVariableImpl).GetDesc(a0) } },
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
                null,
                null,
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt -> implemented(self) { (it as ID3D10EffectDepthStencilVariableImpl).SetRawValue(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt -> implemented(self) { (it as ID3D10EffectDepthStencilVariableImpl).GetRawValue(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ID3D10EffectDepthStencilVariableImpl).GetDepthStencilState(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ID3D10EffectDepthStencilVariableImpl).GetBackingStore(a0, a1) } },
            ))
        }
    }
}

private fun abiID3D10EffectDepthStencilViewVariable_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiID3D10EffectDepthStencilViewVariable_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiID3D10EffectDepthStencilViewVariable_27(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt): Int = method(self, 27).toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt())

private fun abiID3D10EffectDepthStencilViewVariable_28(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt): Int = method(self, 28).toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt())

open class ID3D10EffectDepthStencilViewVariable(ptr: COpaquePointer) : ID3D10EffectVariable(ptr) {
    fun SetDepthStencil(pResource: CPointer<*>?): Int = checkHresult(abiID3D10EffectDepthStencilViewVariable_25(ptr, pResource))
    fun SetDepthStencil(pResource: CValuesRef<*>?): Int = memScoped { SetDepthStencil(pResource?.getPointer(this)) }
    fun GetDepthStencil(ppResource: CPointer<*>?): Int = checkHresult(abiID3D10EffectDepthStencilViewVariable_26(ptr, ppResource))
    fun GetDepthStencil(ppResource: CValuesRef<*>?): Int = memScoped { GetDepthStencil(ppResource?.getPointer(this)) }
    fun SetDepthStencilArray(ppResources: CPointer<*>?, Offset: UInt, Count: UInt): Int = checkHresult(abiID3D10EffectDepthStencilViewVariable_27(ptr, ppResources, Offset, Count))
    fun SetDepthStencilArray(ppResources: CValuesRef<*>?, Offset: UInt, Count: UInt): Int = memScoped { SetDepthStencilArray(ppResources?.getPointer(this), Offset, Count) }
    fun GetDepthStencilArray(ppResources: CPointer<*>?, Offset: UInt, Count: UInt): Int = checkHresult(abiID3D10EffectDepthStencilViewVariable_28(ptr, ppResources, Offset, Count))
    fun GetDepthStencilArray(ppResources: CValuesRef<*>?, Offset: UInt, Count: UInt): Int = memScoped { GetDepthStencilArray(ppResources?.getPointer(this), Offset, Count) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3e02c918u, 0xcc79u, 0x4985u, 0xb6222d92ad701623uL)
    }
}

interface ID3D10EffectDepthStencilViewVariableImpl : ID3D10EffectVariableImpl {
    fun SetDepthStencil(pResource: COpaquePointer?): Int
    fun GetDepthStencil(ppResource: COpaquePointer?): Int
    fun SetDepthStencilArray(ppResources: COpaquePointer?, Offset: UInt, Count: UInt): Int
    fun GetDepthStencilArray(ppResources: COpaquePointer?, Offset: UInt, Count: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3e02c918u, 0xcc79u, 0x4985u, 0xb6222d92ad701623uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3e02c918u, 0xcc79u, 0x4985u, 0xb6222d92ad701623uL), guidOf(0xae897105u, 0xe6u, 0x45bfu, 0xbb8e281dd6db8e1buL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID3D10EffectDepthStencilViewVariableImpl).IsValid() } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID3D10EffectDepthStencilViewVariableImpl).GetDesc(a0) } },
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
                null,
                null,
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt -> implemented(self) { (it as ID3D10EffectDepthStencilViewVariableImpl).SetRawValue(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt -> implemented(self) { (it as ID3D10EffectDepthStencilViewVariableImpl).GetRawValue(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID3D10EffectDepthStencilViewVariableImpl).SetDepthStencil(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID3D10EffectDepthStencilViewVariableImpl).GetDepthStencil(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt -> implemented(self) { (it as ID3D10EffectDepthStencilViewVariableImpl).SetDepthStencilArray(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt -> implemented(self) { (it as ID3D10EffectDepthStencilViewVariableImpl).GetDepthStencilArray(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiID3D10EffectMatrixVariable_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiID3D10EffectMatrixVariable_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiID3D10EffectMatrixVariable_27(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt): Int = method(self, 27).toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt())

private fun abiID3D10EffectMatrixVariable_28(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt): Int = method(self, 28).toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt())

private fun abiID3D10EffectMatrixVariable_29(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiID3D10EffectMatrixVariable_30(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiID3D10EffectMatrixVariable_31(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt): Int = method(self, 31).toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt())

private fun abiID3D10EffectMatrixVariable_32(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt): Int = method(self, 32).toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt())

open class ID3D10EffectMatrixVariable(ptr: COpaquePointer) : ID3D10EffectVariable(ptr) {
    fun SetMatrix(pData: CPointer<*>?): Int = checkHresult(abiID3D10EffectMatrixVariable_25(ptr, pData))
    fun SetMatrix(pData: CValuesRef<*>?): Int = memScoped { SetMatrix(pData?.getPointer(this)) }
    fun GetMatrix(pData: CPointer<*>?): Int = checkHresult(abiID3D10EffectMatrixVariable_26(ptr, pData))
    fun GetMatrix(pData: CValuesRef<*>?): Int = memScoped { GetMatrix(pData?.getPointer(this)) }
    fun SetMatrixArray(pData: CPointer<*>?, Offset: UInt, Count: UInt): Int = checkHresult(abiID3D10EffectMatrixVariable_27(ptr, pData, Offset, Count))
    fun SetMatrixArray(pData: CValuesRef<*>?, Offset: UInt, Count: UInt): Int = memScoped { SetMatrixArray(pData?.getPointer(this), Offset, Count) }
    fun GetMatrixArray(pData: CPointer<*>?, Offset: UInt, Count: UInt): Int = checkHresult(abiID3D10EffectMatrixVariable_28(ptr, pData, Offset, Count))
    fun GetMatrixArray(pData: CValuesRef<*>?, Offset: UInt, Count: UInt): Int = memScoped { GetMatrixArray(pData?.getPointer(this), Offset, Count) }
    fun SetMatrixTranspose(pData: CPointer<*>?): Int = checkHresult(abiID3D10EffectMatrixVariable_29(ptr, pData))
    fun SetMatrixTranspose(pData: CValuesRef<*>?): Int = memScoped { SetMatrixTranspose(pData?.getPointer(this)) }
    fun GetMatrixTranspose(pData: CPointer<*>?): Int = checkHresult(abiID3D10EffectMatrixVariable_30(ptr, pData))
    fun GetMatrixTranspose(pData: CValuesRef<*>?): Int = memScoped { GetMatrixTranspose(pData?.getPointer(this)) }
    fun SetMatrixTransposeArray(pData: CPointer<*>?, Offset: UInt, Count: UInt): Int = checkHresult(abiID3D10EffectMatrixVariable_31(ptr, pData, Offset, Count))
    fun SetMatrixTransposeArray(pData: CValuesRef<*>?, Offset: UInt, Count: UInt): Int = memScoped { SetMatrixTransposeArray(pData?.getPointer(this), Offset, Count) }
    fun GetMatrixTransposeArray(pData: CPointer<*>?, Offset: UInt, Count: UInt): Int = checkHresult(abiID3D10EffectMatrixVariable_32(ptr, pData, Offset, Count))
    fun GetMatrixTransposeArray(pData: CValuesRef<*>?, Offset: UInt, Count: UInt): Int = memScoped { GetMatrixTransposeArray(pData?.getPointer(this), Offset, Count) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x50666c24u, 0xb82fu, 0x4eedu, 0xa1725b6e7e8522e0uL)
    }
}

interface ID3D10EffectMatrixVariableImpl : ID3D10EffectVariableImpl {
    fun SetMatrix(pData: COpaquePointer?): Int
    fun GetMatrix(pData: COpaquePointer?): Int
    fun SetMatrixArray(pData: COpaquePointer?, Offset: UInt, Count: UInt): Int
    fun GetMatrixArray(pData: COpaquePointer?, Offset: UInt, Count: UInt): Int
    fun SetMatrixTranspose(pData: COpaquePointer?): Int
    fun GetMatrixTranspose(pData: COpaquePointer?): Int
    fun SetMatrixTransposeArray(pData: COpaquePointer?, Offset: UInt, Count: UInt): Int
    fun GetMatrixTransposeArray(pData: COpaquePointer?, Offset: UInt, Count: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x50666c24u, 0xb82fu, 0x4eedu, 0xa1725b6e7e8522e0uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x50666c24u, 0xb82fu, 0x4eedu, 0xa1725b6e7e8522e0uL), guidOf(0xae897105u, 0xe6u, 0x45bfu, 0xbb8e281dd6db8e1buL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID3D10EffectMatrixVariableImpl).IsValid() } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID3D10EffectMatrixVariableImpl).GetDesc(a0) } },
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
                null,
                null,
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt -> implemented(self) { (it as ID3D10EffectMatrixVariableImpl).SetRawValue(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt -> implemented(self) { (it as ID3D10EffectMatrixVariableImpl).GetRawValue(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID3D10EffectMatrixVariableImpl).SetMatrix(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID3D10EffectMatrixVariableImpl).GetMatrix(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt -> implemented(self) { (it as ID3D10EffectMatrixVariableImpl).SetMatrixArray(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt -> implemented(self) { (it as ID3D10EffectMatrixVariableImpl).GetMatrixArray(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID3D10EffectMatrixVariableImpl).SetMatrixTranspose(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID3D10EffectMatrixVariableImpl).GetMatrixTranspose(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt -> implemented(self) { (it as ID3D10EffectMatrixVariableImpl).SetMatrixTransposeArray(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt -> implemented(self) { (it as ID3D10EffectMatrixVariableImpl).GetMatrixTransposeArray(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiID3D10EffectPass_0(self: COpaquePointer?): Int = method(self, 0).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiID3D10EffectPass_1(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 1).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiID3D10EffectPass_2(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 2).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiID3D10EffectPass_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiID3D10EffectPass_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiID3D10EffectPass_5(self: COpaquePointer?, a0: UInt): COpaquePointer? = method(self, 5).toCPointer<CFunction<(Long, Int) -> Long>>()!!(address(self), a0.toInt()).toCPointer<COpaque>()

private fun abiID3D10EffectPass_6(self: COpaquePointer?, a0: CPointer<*>?): COpaquePointer? = method(self, 6).toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(self), address(a0)).toCPointer<COpaque>()

private fun abiID3D10EffectPass_7(self: COpaquePointer?, a0: UInt): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiID3D10EffectPass_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ID3D10EffectPass(ptr: COpaquePointer) : ComObject(ptr) {
    fun IsValid(): Int = abiID3D10EffectPass_0(ptr)
    fun GetDesc(pDesc: CPointer<*>?): Int = checkHresult(abiID3D10EffectPass_1(ptr, pDesc))
    fun GetDesc(pDesc: CValuesRef<*>?): Int = memScoped { GetDesc(pDesc?.getPointer(this)) }
    fun GetVertexShaderDesc(pDesc: CPointer<*>?): Int = checkHresult(abiID3D10EffectPass_2(ptr, pDesc))
    fun GetVertexShaderDesc(pDesc: CValuesRef<*>?): Int = memScoped { GetVertexShaderDesc(pDesc?.getPointer(this)) }
    fun GetGeometryShaderDesc(pDesc: CPointer<*>?): Int = checkHresult(abiID3D10EffectPass_3(ptr, pDesc))
    fun GetGeometryShaderDesc(pDesc: CValuesRef<*>?): Int = memScoped { GetGeometryShaderDesc(pDesc?.getPointer(this)) }
    fun GetPixelShaderDesc(pDesc: CPointer<*>?): Int = checkHresult(abiID3D10EffectPass_4(ptr, pDesc))
    fun GetPixelShaderDesc(pDesc: CValuesRef<*>?): Int = memScoped { GetPixelShaderDesc(pDesc?.getPointer(this)) }
    fun GetAnnotationByIndex(Index: UInt): COpaquePointer? = abiID3D10EffectPass_5(ptr, Index)
    fun GetAnnotationByName(Name: CPointer<*>?): COpaquePointer? = abiID3D10EffectPass_6(ptr, Name)
    fun GetAnnotationByName(Name: CValuesRef<*>?): COpaquePointer? = memScoped { GetAnnotationByName(Name?.getPointer(this)) }
    fun Apply(Flags: UInt): Int = checkHresult(abiID3D10EffectPass_7(ptr, Flags))
    fun ComputeStateBlockMask(pStateBlockMask: CPointer<*>?): Int = checkHresult(abiID3D10EffectPass_8(ptr, pStateBlockMask))
    fun ComputeStateBlockMask(pStateBlockMask: CValuesRef<*>?): Int = memScoped { ComputeStateBlockMask(pStateBlockMask?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5cfbeb89u, 0x1a06u, 0x46e0u, 0xb282e3f9bfa36a54uL)
    }
}

interface ID3D10EffectPassImpl {
    fun IsValid(): Int
    fun GetDesc(pDesc: COpaquePointer?): Int
    fun GetVertexShaderDesc(pDesc: COpaquePointer?): Int
    fun GetGeometryShaderDesc(pDesc: COpaquePointer?): Int
    fun GetPixelShaderDesc(pDesc: COpaquePointer?): Int
    fun Apply(Flags: UInt): Int
    fun ComputeStateBlockMask(pStateBlockMask: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5cfbeb89u, 0x1a06u, 0x46e0u, 0xb282e3f9bfa36a54uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x5cfbeb89u, 0x1a06u, 0x46e0u, 0xb282e3f9bfa36a54uL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID3D10EffectPassImpl).IsValid() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID3D10EffectPassImpl).GetDesc(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID3D10EffectPassImpl).GetVertexShaderDesc(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID3D10EffectPassImpl).GetGeometryShaderDesc(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID3D10EffectPassImpl).GetPixelShaderDesc(a0) } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ID3D10EffectPassImpl).Apply(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID3D10EffectPassImpl).ComputeStateBlockMask(a0) } },
            ))
        }
    }
}

private fun abiID3D10EffectPool_3(self: COpaquePointer?): COpaquePointer? = method(self, 3).toCPointer<CFunction<(Long) -> Long>>()!!(address(self)).toCPointer<COpaque>()

open class ID3D10EffectPool(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun AsEffect(): COpaquePointer? = abiID3D10EffectPool_3(ptr)

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9537ab04u, 0x3250u, 0x412eu, 0x8213fcd2f8677933uL)
    }
}

interface ID3D10EffectPoolImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9537ab04u, 0x3250u, 0x412eu, 0x8213fcd2f8677933uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x9537ab04u, 0x3250u, 0x412eu, 0x8213fcd2f8677933uL)), listOf(
                null,
            ))
        }
    }
}

private fun abiID3D10EffectRasterizerVariable_25(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiID3D10EffectRasterizerVariable_26(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

open class ID3D10EffectRasterizerVariable(ptr: COpaquePointer) : ID3D10EffectVariable(ptr) {
    fun GetRasterizerState(Index: UInt, ppRasterizerState: CPointer<*>?): Int = checkHresult(abiID3D10EffectRasterizerVariable_25(ptr, Index, ppRasterizerState))
    fun GetRasterizerState(Index: UInt, ppRasterizerState: CValuesRef<*>?): Int = memScoped { GetRasterizerState(Index, ppRasterizerState?.getPointer(this)) }
    fun GetBackingStore(Index: UInt, pRasterizerDesc: CPointer<*>?): Int = checkHresult(abiID3D10EffectRasterizerVariable_26(ptr, Index, pRasterizerDesc))
    fun GetBackingStore(Index: UInt, pRasterizerDesc: CValuesRef<*>?): Int = memScoped { GetBackingStore(Index, pRasterizerDesc?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x21af9f0eu, 0x4d94u, 0x4ea9u, 0x97852cb76b8c0b34uL)
    }
}

interface ID3D10EffectRasterizerVariableImpl : ID3D10EffectVariableImpl {
    fun GetRasterizerState(Index: UInt, ppRasterizerState: COpaquePointer?): Int
    fun GetBackingStore(Index: UInt, pRasterizerDesc: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x21af9f0eu, 0x4d94u, 0x4ea9u, 0x97852cb76b8c0b34uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x21af9f0eu, 0x4d94u, 0x4ea9u, 0x97852cb76b8c0b34uL), guidOf(0xae897105u, 0xe6u, 0x45bfu, 0xbb8e281dd6db8e1buL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID3D10EffectRasterizerVariableImpl).IsValid() } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID3D10EffectRasterizerVariableImpl).GetDesc(a0) } },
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
                null,
                null,
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt -> implemented(self) { (it as ID3D10EffectRasterizerVariableImpl).SetRawValue(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt -> implemented(self) { (it as ID3D10EffectRasterizerVariableImpl).GetRawValue(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ID3D10EffectRasterizerVariableImpl).GetRasterizerState(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ID3D10EffectRasterizerVariableImpl).GetBackingStore(a0, a1) } },
            ))
        }
    }
}

private fun abiID3D10EffectRenderTargetViewVariable_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiID3D10EffectRenderTargetViewVariable_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiID3D10EffectRenderTargetViewVariable_27(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt): Int = method(self, 27).toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt())

private fun abiID3D10EffectRenderTargetViewVariable_28(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt): Int = method(self, 28).toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt())

open class ID3D10EffectRenderTargetViewVariable(ptr: COpaquePointer) : ID3D10EffectVariable(ptr) {
    fun SetRenderTarget(pResource: CPointer<*>?): Int = checkHresult(abiID3D10EffectRenderTargetViewVariable_25(ptr, pResource))
    fun SetRenderTarget(pResource: CValuesRef<*>?): Int = memScoped { SetRenderTarget(pResource?.getPointer(this)) }
    fun GetRenderTarget(ppResource: CPointer<*>?): Int = checkHresult(abiID3D10EffectRenderTargetViewVariable_26(ptr, ppResource))
    fun GetRenderTarget(ppResource: CValuesRef<*>?): Int = memScoped { GetRenderTarget(ppResource?.getPointer(this)) }
    fun SetRenderTargetArray(ppResources: CPointer<*>?, Offset: UInt, Count: UInt): Int = checkHresult(abiID3D10EffectRenderTargetViewVariable_27(ptr, ppResources, Offset, Count))
    fun SetRenderTargetArray(ppResources: CValuesRef<*>?, Offset: UInt, Count: UInt): Int = memScoped { SetRenderTargetArray(ppResources?.getPointer(this), Offset, Count) }
    fun GetRenderTargetArray(ppResources: CPointer<*>?, Offset: UInt, Count: UInt): Int = checkHresult(abiID3D10EffectRenderTargetViewVariable_28(ptr, ppResources, Offset, Count))
    fun GetRenderTargetArray(ppResources: CValuesRef<*>?, Offset: UInt, Count: UInt): Int = memScoped { GetRenderTargetArray(ppResources?.getPointer(this), Offset, Count) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x28ca0cc3u, 0xc2c9u, 0x40bbu, 0xb57f67b737122b17uL)
    }
}

interface ID3D10EffectRenderTargetViewVariableImpl : ID3D10EffectVariableImpl {
    fun SetRenderTarget(pResource: COpaquePointer?): Int
    fun GetRenderTarget(ppResource: COpaquePointer?): Int
    fun SetRenderTargetArray(ppResources: COpaquePointer?, Offset: UInt, Count: UInt): Int
    fun GetRenderTargetArray(ppResources: COpaquePointer?, Offset: UInt, Count: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x28ca0cc3u, 0xc2c9u, 0x40bbu, 0xb57f67b737122b17uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x28ca0cc3u, 0xc2c9u, 0x40bbu, 0xb57f67b737122b17uL), guidOf(0xae897105u, 0xe6u, 0x45bfu, 0xbb8e281dd6db8e1buL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID3D10EffectRenderTargetViewVariableImpl).IsValid() } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID3D10EffectRenderTargetViewVariableImpl).GetDesc(a0) } },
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
                null,
                null,
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt -> implemented(self) { (it as ID3D10EffectRenderTargetViewVariableImpl).SetRawValue(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt -> implemented(self) { (it as ID3D10EffectRenderTargetViewVariableImpl).GetRawValue(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID3D10EffectRenderTargetViewVariableImpl).SetRenderTarget(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID3D10EffectRenderTargetViewVariableImpl).GetRenderTarget(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt -> implemented(self) { (it as ID3D10EffectRenderTargetViewVariableImpl).SetRenderTargetArray(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt -> implemented(self) { (it as ID3D10EffectRenderTargetViewVariableImpl).GetRenderTargetArray(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiID3D10EffectSamplerVariable_25(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiID3D10EffectSamplerVariable_26(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

open class ID3D10EffectSamplerVariable(ptr: COpaquePointer) : ID3D10EffectVariable(ptr) {
    fun GetSampler(Index: UInt, ppSampler: CPointer<*>?): Int = checkHresult(abiID3D10EffectSamplerVariable_25(ptr, Index, ppSampler))
    fun GetSampler(Index: UInt, ppSampler: CValuesRef<*>?): Int = memScoped { GetSampler(Index, ppSampler?.getPointer(this)) }
    fun GetBackingStore(Index: UInt, pSamplerDesc: CPointer<*>?): Int = checkHresult(abiID3D10EffectSamplerVariable_26(ptr, Index, pSamplerDesc))
    fun GetBackingStore(Index: UInt, pSamplerDesc: CValuesRef<*>?): Int = memScoped { GetBackingStore(Index, pSamplerDesc?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6530d5c7u, 0x7e9u, 0x4271u, 0xa418e7ce4bd1e480uL)
    }
}

interface ID3D10EffectSamplerVariableImpl : ID3D10EffectVariableImpl {
    fun GetSampler(Index: UInt, ppSampler: COpaquePointer?): Int
    fun GetBackingStore(Index: UInt, pSamplerDesc: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6530d5c7u, 0x7e9u, 0x4271u, 0xa418e7ce4bd1e480uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x6530d5c7u, 0x7e9u, 0x4271u, 0xa418e7ce4bd1e480uL), guidOf(0xae897105u, 0xe6u, 0x45bfu, 0xbb8e281dd6db8e1buL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID3D10EffectSamplerVariableImpl).IsValid() } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID3D10EffectSamplerVariableImpl).GetDesc(a0) } },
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
                null,
                null,
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt -> implemented(self) { (it as ID3D10EffectSamplerVariableImpl).SetRawValue(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt -> implemented(self) { (it as ID3D10EffectSamplerVariableImpl).GetRawValue(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ID3D10EffectSamplerVariableImpl).GetSampler(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ID3D10EffectSamplerVariableImpl).GetBackingStore(a0, a1) } },
            ))
        }
    }
}

private fun abiID3D10EffectScalarVariable_25(self: COpaquePointer?, a0: Float): Int = method(self, 25).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiID3D10EffectScalarVariable_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiID3D10EffectScalarVariable_27(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt): Int = method(self, 27).toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt())

private fun abiID3D10EffectScalarVariable_28(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt): Int = method(self, 28).toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt())

private fun abiID3D10EffectScalarVariable_29(self: COpaquePointer?, a0: Int): Int = method(self, 29).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiID3D10EffectScalarVariable_30(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiID3D10EffectScalarVariable_31(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt): Int = method(self, 31).toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt())

private fun abiID3D10EffectScalarVariable_32(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt): Int = method(self, 32).toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt())

private fun abiID3D10EffectScalarVariable_33(self: COpaquePointer?, a0: Int): Int = method(self, 33).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiID3D10EffectScalarVariable_34(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 34).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiID3D10EffectScalarVariable_35(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt): Int = method(self, 35).toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt())

private fun abiID3D10EffectScalarVariable_36(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt): Int = method(self, 36).toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt())

open class ID3D10EffectScalarVariable(ptr: COpaquePointer) : ID3D10EffectVariable(ptr) {
    fun SetFloat(Value: Float): Int = checkHresult(abiID3D10EffectScalarVariable_25(ptr, Value))
    fun GetFloat(pValue: CPointer<*>?): Int = checkHresult(abiID3D10EffectScalarVariable_26(ptr, pValue))
    fun GetFloat(pValue: CValuesRef<*>?): Int = memScoped { GetFloat(pValue?.getPointer(this)) }
    fun SetFloatArray(pData: CPointer<*>?, Offset: UInt, Count: UInt): Int = checkHresult(abiID3D10EffectScalarVariable_27(ptr, pData, Offset, Count))
    fun SetFloatArray(pData: CValuesRef<*>?, Offset: UInt, Count: UInt): Int = memScoped { SetFloatArray(pData?.getPointer(this), Offset, Count) }
    fun GetFloatArray(pData: CPointer<*>?, Offset: UInt, Count: UInt): Int = checkHresult(abiID3D10EffectScalarVariable_28(ptr, pData, Offset, Count))
    fun GetFloatArray(pData: CValuesRef<*>?, Offset: UInt, Count: UInt): Int = memScoped { GetFloatArray(pData?.getPointer(this), Offset, Count) }
    fun SetInt(Value: Int): Int = checkHresult(abiID3D10EffectScalarVariable_29(ptr, Value))
    fun GetInt(pValue: CPointer<*>?): Int = checkHresult(abiID3D10EffectScalarVariable_30(ptr, pValue))
    fun GetInt(pValue: CValuesRef<*>?): Int = memScoped { GetInt(pValue?.getPointer(this)) }
    fun SetIntArray(pData: CPointer<*>?, Offset: UInt, Count: UInt): Int = checkHresult(abiID3D10EffectScalarVariable_31(ptr, pData, Offset, Count))
    fun SetIntArray(pData: CValuesRef<*>?, Offset: UInt, Count: UInt): Int = memScoped { SetIntArray(pData?.getPointer(this), Offset, Count) }
    fun GetIntArray(pData: CPointer<*>?, Offset: UInt, Count: UInt): Int = checkHresult(abiID3D10EffectScalarVariable_32(ptr, pData, Offset, Count))
    fun GetIntArray(pData: CValuesRef<*>?, Offset: UInt, Count: UInt): Int = memScoped { GetIntArray(pData?.getPointer(this), Offset, Count) }
    fun SetBool(Value: Int): Int = checkHresult(abiID3D10EffectScalarVariable_33(ptr, Value))
    fun GetBool(pValue: CPointer<*>?): Int = checkHresult(abiID3D10EffectScalarVariable_34(ptr, pValue))
    fun GetBool(pValue: CValuesRef<*>?): Int = memScoped { GetBool(pValue?.getPointer(this)) }
    fun SetBoolArray(pData: CPointer<*>?, Offset: UInt, Count: UInt): Int = checkHresult(abiID3D10EffectScalarVariable_35(ptr, pData, Offset, Count))
    fun SetBoolArray(pData: CValuesRef<*>?, Offset: UInt, Count: UInt): Int = memScoped { SetBoolArray(pData?.getPointer(this), Offset, Count) }
    fun GetBoolArray(pData: CPointer<*>?, Offset: UInt, Count: UInt): Int = checkHresult(abiID3D10EffectScalarVariable_36(ptr, pData, Offset, Count))
    fun GetBoolArray(pData: CValuesRef<*>?, Offset: UInt, Count: UInt): Int = memScoped { GetBoolArray(pData?.getPointer(this), Offset, Count) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe48f7bu, 0xd2c8u, 0x49e8u, 0xa86c022dee53431fuL)
    }
}

interface ID3D10EffectScalarVariableImpl : ID3D10EffectVariableImpl {
    fun SetFloat(Value: Float): Int
    fun GetFloat(pValue: COpaquePointer?): Int
    fun SetFloatArray(pData: COpaquePointer?, Offset: UInt, Count: UInt): Int
    fun GetFloatArray(pData: COpaquePointer?, Offset: UInt, Count: UInt): Int
    fun SetInt(Value: Int): Int
    fun GetInt(pValue: COpaquePointer?): Int
    fun SetIntArray(pData: COpaquePointer?, Offset: UInt, Count: UInt): Int
    fun GetIntArray(pData: COpaquePointer?, Offset: UInt, Count: UInt): Int
    fun SetBool(Value: Int): Int
    fun GetBool(pValue: COpaquePointer?): Int
    fun SetBoolArray(pData: COpaquePointer?, Offset: UInt, Count: UInt): Int
    fun GetBoolArray(pData: COpaquePointer?, Offset: UInt, Count: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe48f7bu, 0xd2c8u, 0x49e8u, 0xa86c022dee53431fuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xe48f7bu, 0xd2c8u, 0x49e8u, 0xa86c022dee53431fuL), guidOf(0xae897105u, 0xe6u, 0x45bfu, 0xbb8e281dd6db8e1buL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID3D10EffectScalarVariableImpl).IsValid() } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID3D10EffectScalarVariableImpl).GetDesc(a0) } },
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
                null,
                null,
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt -> implemented(self) { (it as ID3D10EffectScalarVariableImpl).SetRawValue(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt -> implemented(self) { (it as ID3D10EffectScalarVariableImpl).GetRawValue(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as ID3D10EffectScalarVariableImpl).SetFloat(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID3D10EffectScalarVariableImpl).GetFloat(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt -> implemented(self) { (it as ID3D10EffectScalarVariableImpl).SetFloatArray(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt -> implemented(self) { (it as ID3D10EffectScalarVariableImpl).GetFloatArray(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ID3D10EffectScalarVariableImpl).SetInt(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID3D10EffectScalarVariableImpl).GetInt(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt -> implemented(self) { (it as ID3D10EffectScalarVariableImpl).SetIntArray(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt -> implemented(self) { (it as ID3D10EffectScalarVariableImpl).GetIntArray(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ID3D10EffectScalarVariableImpl).SetBool(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID3D10EffectScalarVariableImpl).GetBool(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt -> implemented(self) { (it as ID3D10EffectScalarVariableImpl).SetBoolArray(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt -> implemented(self) { (it as ID3D10EffectScalarVariableImpl).GetBoolArray(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiID3D10EffectShaderResourceVariable_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiID3D10EffectShaderResourceVariable_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiID3D10EffectShaderResourceVariable_27(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt): Int = method(self, 27).toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt())

private fun abiID3D10EffectShaderResourceVariable_28(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt): Int = method(self, 28).toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt())

open class ID3D10EffectShaderResourceVariable(ptr: COpaquePointer) : ID3D10EffectVariable(ptr) {
    fun SetResource(pResource: CPointer<*>?): Int = checkHresult(abiID3D10EffectShaderResourceVariable_25(ptr, pResource))
    fun SetResource(pResource: CValuesRef<*>?): Int = memScoped { SetResource(pResource?.getPointer(this)) }
    fun GetResource(ppResource: CPointer<*>?): Int = checkHresult(abiID3D10EffectShaderResourceVariable_26(ptr, ppResource))
    fun GetResource(ppResource: CValuesRef<*>?): Int = memScoped { GetResource(ppResource?.getPointer(this)) }
    fun SetResourceArray(ppResources: CPointer<*>?, Offset: UInt, Count: UInt): Int = checkHresult(abiID3D10EffectShaderResourceVariable_27(ptr, ppResources, Offset, Count))
    fun SetResourceArray(ppResources: CValuesRef<*>?, Offset: UInt, Count: UInt): Int = memScoped { SetResourceArray(ppResources?.getPointer(this), Offset, Count) }
    fun GetResourceArray(ppResources: CPointer<*>?, Offset: UInt, Count: UInt): Int = checkHresult(abiID3D10EffectShaderResourceVariable_28(ptr, ppResources, Offset, Count))
    fun GetResourceArray(ppResources: CValuesRef<*>?, Offset: UInt, Count: UInt): Int = memScoped { GetResourceArray(ppResources?.getPointer(this), Offset, Count) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc0a7157bu, 0xd872u, 0x4b1du, 0x8073efc2acd4b1fcuL)
    }
}

interface ID3D10EffectShaderResourceVariableImpl : ID3D10EffectVariableImpl {
    fun SetResource(pResource: COpaquePointer?): Int
    fun GetResource(ppResource: COpaquePointer?): Int
    fun SetResourceArray(ppResources: COpaquePointer?, Offset: UInt, Count: UInt): Int
    fun GetResourceArray(ppResources: COpaquePointer?, Offset: UInt, Count: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc0a7157bu, 0xd872u, 0x4b1du, 0x8073efc2acd4b1fcuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc0a7157bu, 0xd872u, 0x4b1du, 0x8073efc2acd4b1fcuL), guidOf(0xae897105u, 0xe6u, 0x45bfu, 0xbb8e281dd6db8e1buL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID3D10EffectShaderResourceVariableImpl).IsValid() } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID3D10EffectShaderResourceVariableImpl).GetDesc(a0) } },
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
                null,
                null,
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt -> implemented(self) { (it as ID3D10EffectShaderResourceVariableImpl).SetRawValue(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt -> implemented(self) { (it as ID3D10EffectShaderResourceVariableImpl).GetRawValue(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID3D10EffectShaderResourceVariableImpl).SetResource(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID3D10EffectShaderResourceVariableImpl).GetResource(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt -> implemented(self) { (it as ID3D10EffectShaderResourceVariableImpl).SetResourceArray(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt -> implemented(self) { (it as ID3D10EffectShaderResourceVariableImpl).GetResourceArray(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiID3D10EffectShaderVariable_25(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiID3D10EffectShaderVariable_26(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiID3D10EffectShaderVariable_27(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiID3D10EffectShaderVariable_28(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiID3D10EffectShaderVariable_29(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2))

private fun abiID3D10EffectShaderVariable_30(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2))

open class ID3D10EffectShaderVariable(ptr: COpaquePointer) : ID3D10EffectVariable(ptr) {
    fun GetShaderDesc(ShaderIndex: UInt, pDesc: CPointer<*>?): Int = checkHresult(abiID3D10EffectShaderVariable_25(ptr, ShaderIndex, pDesc))
    fun GetShaderDesc(ShaderIndex: UInt, pDesc: CValuesRef<*>?): Int = memScoped { GetShaderDesc(ShaderIndex, pDesc?.getPointer(this)) }
    fun GetVertexShader(ShaderIndex: UInt, ppVS: CPointer<*>?): Int = checkHresult(abiID3D10EffectShaderVariable_26(ptr, ShaderIndex, ppVS))
    fun GetVertexShader(ShaderIndex: UInt, ppVS: CValuesRef<*>?): Int = memScoped { GetVertexShader(ShaderIndex, ppVS?.getPointer(this)) }
    fun GetGeometryShader(ShaderIndex: UInt, ppGS: CPointer<*>?): Int = checkHresult(abiID3D10EffectShaderVariable_27(ptr, ShaderIndex, ppGS))
    fun GetGeometryShader(ShaderIndex: UInt, ppGS: CValuesRef<*>?): Int = memScoped { GetGeometryShader(ShaderIndex, ppGS?.getPointer(this)) }
    fun GetPixelShader(ShaderIndex: UInt, ppPS: CPointer<*>?): Int = checkHresult(abiID3D10EffectShaderVariable_28(ptr, ShaderIndex, ppPS))
    fun GetPixelShader(ShaderIndex: UInt, ppPS: CValuesRef<*>?): Int = memScoped { GetPixelShader(ShaderIndex, ppPS?.getPointer(this)) }
    fun GetInputSignatureElementDesc(ShaderIndex: UInt, Element: UInt, pDesc: CPointer<*>?): Int = checkHresult(abiID3D10EffectShaderVariable_29(ptr, ShaderIndex, Element, pDesc))
    fun GetInputSignatureElementDesc(ShaderIndex: UInt, Element: UInt, pDesc: CValuesRef<*>?): Int = memScoped { GetInputSignatureElementDesc(ShaderIndex, Element, pDesc?.getPointer(this)) }
    fun GetOutputSignatureElementDesc(ShaderIndex: UInt, Element: UInt, pDesc: CPointer<*>?): Int = checkHresult(abiID3D10EffectShaderVariable_30(ptr, ShaderIndex, Element, pDesc))
    fun GetOutputSignatureElementDesc(ShaderIndex: UInt, Element: UInt, pDesc: CValuesRef<*>?): Int = memScoped { GetOutputSignatureElementDesc(ShaderIndex, Element, pDesc?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x80849279u, 0xc799u, 0x4797u, 0x8c330407a07d9e06uL)
    }
}

interface ID3D10EffectShaderVariableImpl : ID3D10EffectVariableImpl {
    fun GetShaderDesc(ShaderIndex: UInt, pDesc: COpaquePointer?): Int
    fun GetVertexShader(ShaderIndex: UInt, ppVS: COpaquePointer?): Int
    fun GetGeometryShader(ShaderIndex: UInt, ppGS: COpaquePointer?): Int
    fun GetPixelShader(ShaderIndex: UInt, ppPS: COpaquePointer?): Int
    fun GetInputSignatureElementDesc(ShaderIndex: UInt, Element: UInt, pDesc: COpaquePointer?): Int
    fun GetOutputSignatureElementDesc(ShaderIndex: UInt, Element: UInt, pDesc: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x80849279u, 0xc799u, 0x4797u, 0x8c330407a07d9e06uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x80849279u, 0xc799u, 0x4797u, 0x8c330407a07d9e06uL), guidOf(0xae897105u, 0xe6u, 0x45bfu, 0xbb8e281dd6db8e1buL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID3D10EffectShaderVariableImpl).IsValid() } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID3D10EffectShaderVariableImpl).GetDesc(a0) } },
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
                null,
                null,
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt -> implemented(self) { (it as ID3D10EffectShaderVariableImpl).SetRawValue(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt -> implemented(self) { (it as ID3D10EffectShaderVariableImpl).GetRawValue(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ID3D10EffectShaderVariableImpl).GetShaderDesc(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ID3D10EffectShaderVariableImpl).GetVertexShader(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ID3D10EffectShaderVariableImpl).GetGeometryShader(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ID3D10EffectShaderVariableImpl).GetPixelShader(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ID3D10EffectShaderVariableImpl).GetInputSignatureElementDesc(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ID3D10EffectShaderVariableImpl).GetOutputSignatureElementDesc(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiID3D10EffectStringVariable_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiID3D10EffectStringVariable_26(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt): Int = method(self, 26).toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt())

open class ID3D10EffectStringVariable(ptr: COpaquePointer) : ID3D10EffectVariable(ptr) {
    fun GetString(ppString: CPointer<*>?): Int = checkHresult(abiID3D10EffectStringVariable_25(ptr, ppString))
    fun GetString(ppString: CValuesRef<*>?): Int = memScoped { GetString(ppString?.getPointer(this)) }
    fun GetStringArray(ppStrings: CPointer<*>?, Offset: UInt, Count: UInt): Int = checkHresult(abiID3D10EffectStringVariable_26(ptr, ppStrings, Offset, Count))
    fun GetStringArray(ppStrings: CValuesRef<*>?, Offset: UInt, Count: UInt): Int = memScoped { GetStringArray(ppStrings?.getPointer(this), Offset, Count) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x71417501u, 0x8df9u, 0x4e0au, 0xa78a255f9756baffuL)
    }
}

interface ID3D10EffectStringVariableImpl : ID3D10EffectVariableImpl {
    fun GetString(ppString: COpaquePointer?): Int
    fun GetStringArray(ppStrings: COpaquePointer?, Offset: UInt, Count: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x71417501u, 0x8df9u, 0x4e0au, 0xa78a255f9756baffuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x71417501u, 0x8df9u, 0x4e0au, 0xa78a255f9756baffuL), guidOf(0xae897105u, 0xe6u, 0x45bfu, 0xbb8e281dd6db8e1buL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID3D10EffectStringVariableImpl).IsValid() } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID3D10EffectStringVariableImpl).GetDesc(a0) } },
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
                null,
                null,
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt -> implemented(self) { (it as ID3D10EffectStringVariableImpl).SetRawValue(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt -> implemented(self) { (it as ID3D10EffectStringVariableImpl).GetRawValue(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID3D10EffectStringVariableImpl).GetString(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt -> implemented(self) { (it as ID3D10EffectStringVariableImpl).GetStringArray(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiID3D10EffectTechnique_0(self: COpaquePointer?): Int = method(self, 0).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiID3D10EffectTechnique_1(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 1).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiID3D10EffectTechnique_2(self: COpaquePointer?, a0: UInt): COpaquePointer? = method(self, 2).toCPointer<CFunction<(Long, Int) -> Long>>()!!(address(self), a0.toInt()).toCPointer<COpaque>()

private fun abiID3D10EffectTechnique_3(self: COpaquePointer?, a0: CPointer<*>?): COpaquePointer? = method(self, 3).toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(self), address(a0)).toCPointer<COpaque>()

private fun abiID3D10EffectTechnique_4(self: COpaquePointer?, a0: UInt): COpaquePointer? = method(self, 4).toCPointer<CFunction<(Long, Int) -> Long>>()!!(address(self), a0.toInt()).toCPointer<COpaque>()

private fun abiID3D10EffectTechnique_5(self: COpaquePointer?, a0: CPointer<*>?): COpaquePointer? = method(self, 5).toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(self), address(a0)).toCPointer<COpaque>()

private fun abiID3D10EffectTechnique_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ID3D10EffectTechnique(ptr: COpaquePointer) : ComObject(ptr) {
    fun IsValid(): Int = abiID3D10EffectTechnique_0(ptr)
    fun GetDesc(pDesc: CPointer<*>?): Int = checkHresult(abiID3D10EffectTechnique_1(ptr, pDesc))
    fun GetDesc(pDesc: CValuesRef<*>?): Int = memScoped { GetDesc(pDesc?.getPointer(this)) }
    fun GetAnnotationByIndex(Index: UInt): COpaquePointer? = abiID3D10EffectTechnique_2(ptr, Index)
    fun GetAnnotationByName(Name: CPointer<*>?): COpaquePointer? = abiID3D10EffectTechnique_3(ptr, Name)
    fun GetAnnotationByName(Name: CValuesRef<*>?): COpaquePointer? = memScoped { GetAnnotationByName(Name?.getPointer(this)) }
    fun GetPassByIndex(Index: UInt): COpaquePointer? = abiID3D10EffectTechnique_4(ptr, Index)
    fun GetPassByName(Name: CPointer<*>?): COpaquePointer? = abiID3D10EffectTechnique_5(ptr, Name)
    fun GetPassByName(Name: CValuesRef<*>?): COpaquePointer? = memScoped { GetPassByName(Name?.getPointer(this)) }
    fun ComputeStateBlockMask(pStateBlockMask: CPointer<*>?): Int = checkHresult(abiID3D10EffectTechnique_6(ptr, pStateBlockMask))
    fun ComputeStateBlockMask(pStateBlockMask: CValuesRef<*>?): Int = memScoped { ComputeStateBlockMask(pStateBlockMask?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdb122ce8u, 0xd1c9u, 0x4292u, 0xb23724ed3de8b175uL)
    }
}

interface ID3D10EffectTechniqueImpl {
    fun IsValid(): Int
    fun GetDesc(pDesc: COpaquePointer?): Int
    fun ComputeStateBlockMask(pStateBlockMask: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdb122ce8u, 0xd1c9u, 0x4292u, 0xb23724ed3de8b175uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xdb122ce8u, 0xd1c9u, 0x4292u, 0xb23724ed3de8b175uL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID3D10EffectTechniqueImpl).IsValid() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID3D10EffectTechniqueImpl).GetDesc(a0) } },
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID3D10EffectTechniqueImpl).ComputeStateBlockMask(a0) } },
            ))
        }
    }
}

private fun abiID3D10EffectType_0(self: COpaquePointer?): Int = method(self, 0).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiID3D10EffectType_1(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 1).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiID3D10EffectType_2(self: COpaquePointer?, a0: UInt): COpaquePointer? = method(self, 2).toCPointer<CFunction<(Long, Int) -> Long>>()!!(address(self), a0.toInt()).toCPointer<COpaque>()

private fun abiID3D10EffectType_3(self: COpaquePointer?, a0: CPointer<*>?): COpaquePointer? = method(self, 3).toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(self), address(a0)).toCPointer<COpaque>()

private fun abiID3D10EffectType_4(self: COpaquePointer?, a0: CPointer<*>?): COpaquePointer? = method(self, 4).toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(self), address(a0)).toCPointer<COpaque>()

private fun abiID3D10EffectType_5(self: COpaquePointer?, a0: UInt): COpaquePointer? = method(self, 5).toCPointer<CFunction<(Long, Int) -> Long>>()!!(address(self), a0.toInt()).toCPointer<COpaque>()

private fun abiID3D10EffectType_6(self: COpaquePointer?, a0: UInt): COpaquePointer? = method(self, 6).toCPointer<CFunction<(Long, Int) -> Long>>()!!(address(self), a0.toInt()).toCPointer<COpaque>()

open class ID3D10EffectType(ptr: COpaquePointer) : ComObject(ptr) {
    fun IsValid(): Int = abiID3D10EffectType_0(ptr)
    fun GetDesc(pDesc: CPointer<*>?): Int = checkHresult(abiID3D10EffectType_1(ptr, pDesc))
    fun GetDesc(pDesc: CValuesRef<*>?): Int = memScoped { GetDesc(pDesc?.getPointer(this)) }
    fun GetMemberTypeByIndex(Index: UInt): COpaquePointer? = abiID3D10EffectType_2(ptr, Index)
    fun GetMemberTypeByName(Name: CPointer<*>?): COpaquePointer? = abiID3D10EffectType_3(ptr, Name)
    fun GetMemberTypeByName(Name: CValuesRef<*>?): COpaquePointer? = memScoped { GetMemberTypeByName(Name?.getPointer(this)) }
    fun GetMemberTypeBySemantic(Semantic: CPointer<*>?): COpaquePointer? = abiID3D10EffectType_4(ptr, Semantic)
    fun GetMemberTypeBySemantic(Semantic: CValuesRef<*>?): COpaquePointer? = memScoped { GetMemberTypeBySemantic(Semantic?.getPointer(this)) }
    fun GetMemberName(Index: UInt): COpaquePointer? = abiID3D10EffectType_5(ptr, Index)
    fun GetMemberSemantic(Index: UInt): COpaquePointer? = abiID3D10EffectType_6(ptr, Index)

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4e9e1ddcu, 0xcd9du, 0x4772u, 0xa83700180b9b88fduL)
    }
}

interface ID3D10EffectTypeImpl {
    fun IsValid(): Int
    fun GetDesc(pDesc: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4e9e1ddcu, 0xcd9du, 0x4772u, 0xa83700180b9b88fduL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x4e9e1ddcu, 0xcd9du, 0x4772u, 0xa83700180b9b88fduL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID3D10EffectTypeImpl).IsValid() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID3D10EffectTypeImpl).GetDesc(a0) } },
                null,
                null,
                null,
                null,
                null,
            ))
        }
    }
}

private fun abiID3D10EffectVariable_0(self: COpaquePointer?): Int = method(self, 0).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiID3D10EffectVariable_1(self: COpaquePointer?): COpaquePointer? = method(self, 1).toCPointer<CFunction<(Long) -> Long>>()!!(address(self)).toCPointer<COpaque>()

private fun abiID3D10EffectVariable_2(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 2).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiID3D10EffectVariable_3(self: COpaquePointer?, a0: UInt): COpaquePointer? = method(self, 3).toCPointer<CFunction<(Long, Int) -> Long>>()!!(address(self), a0.toInt()).toCPointer<COpaque>()

private fun abiID3D10EffectVariable_4(self: COpaquePointer?, a0: CPointer<*>?): COpaquePointer? = method(self, 4).toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(self), address(a0)).toCPointer<COpaque>()

private fun abiID3D10EffectVariable_5(self: COpaquePointer?, a0: UInt): COpaquePointer? = method(self, 5).toCPointer<CFunction<(Long, Int) -> Long>>()!!(address(self), a0.toInt()).toCPointer<COpaque>()

private fun abiID3D10EffectVariable_6(self: COpaquePointer?, a0: CPointer<*>?): COpaquePointer? = method(self, 6).toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(self), address(a0)).toCPointer<COpaque>()

private fun abiID3D10EffectVariable_7(self: COpaquePointer?, a0: CPointer<*>?): COpaquePointer? = method(self, 7).toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(self), address(a0)).toCPointer<COpaque>()

private fun abiID3D10EffectVariable_8(self: COpaquePointer?, a0: UInt): COpaquePointer? = method(self, 8).toCPointer<CFunction<(Long, Int) -> Long>>()!!(address(self), a0.toInt()).toCPointer<COpaque>()

private fun abiID3D10EffectVariable_9(self: COpaquePointer?): COpaquePointer? = method(self, 9).toCPointer<CFunction<(Long) -> Long>>()!!(address(self)).toCPointer<COpaque>()

private fun abiID3D10EffectVariable_10(self: COpaquePointer?): COpaquePointer? = method(self, 10).toCPointer<CFunction<(Long) -> Long>>()!!(address(self)).toCPointer<COpaque>()

private fun abiID3D10EffectVariable_11(self: COpaquePointer?): COpaquePointer? = method(self, 11).toCPointer<CFunction<(Long) -> Long>>()!!(address(self)).toCPointer<COpaque>()

private fun abiID3D10EffectVariable_12(self: COpaquePointer?): COpaquePointer? = method(self, 12).toCPointer<CFunction<(Long) -> Long>>()!!(address(self)).toCPointer<COpaque>()

private fun abiID3D10EffectVariable_13(self: COpaquePointer?): COpaquePointer? = method(self, 13).toCPointer<CFunction<(Long) -> Long>>()!!(address(self)).toCPointer<COpaque>()

private fun abiID3D10EffectVariable_14(self: COpaquePointer?): COpaquePointer? = method(self, 14).toCPointer<CFunction<(Long) -> Long>>()!!(address(self)).toCPointer<COpaque>()

private fun abiID3D10EffectVariable_15(self: COpaquePointer?): COpaquePointer? = method(self, 15).toCPointer<CFunction<(Long) -> Long>>()!!(address(self)).toCPointer<COpaque>()

private fun abiID3D10EffectVariable_16(self: COpaquePointer?): COpaquePointer? = method(self, 16).toCPointer<CFunction<(Long) -> Long>>()!!(address(self)).toCPointer<COpaque>()

private fun abiID3D10EffectVariable_17(self: COpaquePointer?): COpaquePointer? = method(self, 17).toCPointer<CFunction<(Long) -> Long>>()!!(address(self)).toCPointer<COpaque>()

private fun abiID3D10EffectVariable_18(self: COpaquePointer?): COpaquePointer? = method(self, 18).toCPointer<CFunction<(Long) -> Long>>()!!(address(self)).toCPointer<COpaque>()

private fun abiID3D10EffectVariable_19(self: COpaquePointer?): COpaquePointer? = method(self, 19).toCPointer<CFunction<(Long) -> Long>>()!!(address(self)).toCPointer<COpaque>()

private fun abiID3D10EffectVariable_20(self: COpaquePointer?): COpaquePointer? = method(self, 20).toCPointer<CFunction<(Long) -> Long>>()!!(address(self)).toCPointer<COpaque>()

private fun abiID3D10EffectVariable_21(self: COpaquePointer?): COpaquePointer? = method(self, 21).toCPointer<CFunction<(Long) -> Long>>()!!(address(self)).toCPointer<COpaque>()

private fun abiID3D10EffectVariable_22(self: COpaquePointer?): COpaquePointer? = method(self, 22).toCPointer<CFunction<(Long) -> Long>>()!!(address(self)).toCPointer<COpaque>()

private fun abiID3D10EffectVariable_23(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt): Int = method(self, 23).toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt())

private fun abiID3D10EffectVariable_24(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt): Int = method(self, 24).toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt())

open class ID3D10EffectVariable(ptr: COpaquePointer) : ComObject(ptr) {
    fun IsValid(): Int = abiID3D10EffectVariable_0(ptr)
    fun GetType(): COpaquePointer? = abiID3D10EffectVariable_1(ptr)
    fun GetDesc(pDesc: CPointer<*>?): Int = checkHresult(abiID3D10EffectVariable_2(ptr, pDesc))
    fun GetDesc(pDesc: CValuesRef<*>?): Int = memScoped { GetDesc(pDesc?.getPointer(this)) }
    fun GetAnnotationByIndex(Index: UInt): COpaquePointer? = abiID3D10EffectVariable_3(ptr, Index)
    fun GetAnnotationByName(Name: CPointer<*>?): COpaquePointer? = abiID3D10EffectVariable_4(ptr, Name)
    fun GetAnnotationByName(Name: CValuesRef<*>?): COpaquePointer? = memScoped { GetAnnotationByName(Name?.getPointer(this)) }
    fun GetMemberByIndex(Index: UInt): COpaquePointer? = abiID3D10EffectVariable_5(ptr, Index)
    fun GetMemberByName(Name: CPointer<*>?): COpaquePointer? = abiID3D10EffectVariable_6(ptr, Name)
    fun GetMemberByName(Name: CValuesRef<*>?): COpaquePointer? = memScoped { GetMemberByName(Name?.getPointer(this)) }
    fun GetMemberBySemantic(Semantic: CPointer<*>?): COpaquePointer? = abiID3D10EffectVariable_7(ptr, Semantic)
    fun GetMemberBySemantic(Semantic: CValuesRef<*>?): COpaquePointer? = memScoped { GetMemberBySemantic(Semantic?.getPointer(this)) }
    fun GetElement(Index: UInt): COpaquePointer? = abiID3D10EffectVariable_8(ptr, Index)
    fun GetParentConstantBuffer(): COpaquePointer? = abiID3D10EffectVariable_9(ptr)
    fun AsScalar(): COpaquePointer? = abiID3D10EffectVariable_10(ptr)
    fun AsVector(): COpaquePointer? = abiID3D10EffectVariable_11(ptr)
    fun AsMatrix(): COpaquePointer? = abiID3D10EffectVariable_12(ptr)
    fun AsString(): COpaquePointer? = abiID3D10EffectVariable_13(ptr)
    fun AsShaderResource(): COpaquePointer? = abiID3D10EffectVariable_14(ptr)
    fun AsRenderTargetView(): COpaquePointer? = abiID3D10EffectVariable_15(ptr)
    fun AsDepthStencilView(): COpaquePointer? = abiID3D10EffectVariable_16(ptr)
    fun AsConstantBuffer(): COpaquePointer? = abiID3D10EffectVariable_17(ptr)
    fun AsShader(): COpaquePointer? = abiID3D10EffectVariable_18(ptr)
    fun AsBlend(): COpaquePointer? = abiID3D10EffectVariable_19(ptr)
    fun AsDepthStencil(): COpaquePointer? = abiID3D10EffectVariable_20(ptr)
    fun AsRasterizer(): COpaquePointer? = abiID3D10EffectVariable_21(ptr)
    fun AsSampler(): COpaquePointer? = abiID3D10EffectVariable_22(ptr)
    fun SetRawValue(pData: CPointer<*>?, Offset: UInt, ByteCount: UInt): Int = checkHresult(abiID3D10EffectVariable_23(ptr, pData, Offset, ByteCount))
    fun SetRawValue(pData: CValuesRef<*>?, Offset: UInt, ByteCount: UInt): Int = memScoped { SetRawValue(pData?.getPointer(this), Offset, ByteCount) }
    fun GetRawValue(pData: CPointer<*>?, Offset: UInt, ByteCount: UInt): Int = checkHresult(abiID3D10EffectVariable_24(ptr, pData, Offset, ByteCount))
    fun GetRawValue(pData: CValuesRef<*>?, Offset: UInt, ByteCount: UInt): Int = memScoped { GetRawValue(pData?.getPointer(this), Offset, ByteCount) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xae897105u, 0xe6u, 0x45bfu, 0xbb8e281dd6db8e1buL)
    }
}

interface ID3D10EffectVariableImpl {
    fun IsValid(): Int
    fun GetDesc(pDesc: COpaquePointer?): Int
    fun SetRawValue(pData: COpaquePointer?, Offset: UInt, ByteCount: UInt): Int
    fun GetRawValue(pData: COpaquePointer?, Offset: UInt, ByteCount: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xae897105u, 0xe6u, 0x45bfu, 0xbb8e281dd6db8e1buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xae897105u, 0xe6u, 0x45bfu, 0xbb8e281dd6db8e1buL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID3D10EffectVariableImpl).IsValid() } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID3D10EffectVariableImpl).GetDesc(a0) } },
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
                null,
                null,
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt -> implemented(self) { (it as ID3D10EffectVariableImpl).SetRawValue(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt -> implemented(self) { (it as ID3D10EffectVariableImpl).GetRawValue(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiID3D10EffectVectorVariable_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiID3D10EffectVectorVariable_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiID3D10EffectVectorVariable_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiID3D10EffectVectorVariable_28(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiID3D10EffectVectorVariable_29(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiID3D10EffectVectorVariable_30(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiID3D10EffectVectorVariable_31(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt): Int = method(self, 31).toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt())

private fun abiID3D10EffectVectorVariable_32(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt): Int = method(self, 32).toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt())

private fun abiID3D10EffectVectorVariable_33(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt): Int = method(self, 33).toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt())

private fun abiID3D10EffectVectorVariable_34(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt): Int = method(self, 34).toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt())

private fun abiID3D10EffectVectorVariable_35(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt): Int = method(self, 35).toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt())

private fun abiID3D10EffectVectorVariable_36(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt): Int = method(self, 36).toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt())

open class ID3D10EffectVectorVariable(ptr: COpaquePointer) : ID3D10EffectVariable(ptr) {
    fun SetBoolVector(pData: CPointer<*>?): Int = checkHresult(abiID3D10EffectVectorVariable_25(ptr, pData))
    fun SetBoolVector(pData: CValuesRef<*>?): Int = memScoped { SetBoolVector(pData?.getPointer(this)) }
    fun SetIntVector(pData: CPointer<*>?): Int = checkHresult(abiID3D10EffectVectorVariable_26(ptr, pData))
    fun SetIntVector(pData: CValuesRef<*>?): Int = memScoped { SetIntVector(pData?.getPointer(this)) }
    fun SetFloatVector(pData: CPointer<*>?): Int = checkHresult(abiID3D10EffectVectorVariable_27(ptr, pData))
    fun SetFloatVector(pData: CValuesRef<*>?): Int = memScoped { SetFloatVector(pData?.getPointer(this)) }
    fun GetBoolVector(pData: CPointer<*>?): Int = checkHresult(abiID3D10EffectVectorVariable_28(ptr, pData))
    fun GetBoolVector(pData: CValuesRef<*>?): Int = memScoped { GetBoolVector(pData?.getPointer(this)) }
    fun GetIntVector(pData: CPointer<*>?): Int = checkHresult(abiID3D10EffectVectorVariable_29(ptr, pData))
    fun GetIntVector(pData: CValuesRef<*>?): Int = memScoped { GetIntVector(pData?.getPointer(this)) }
    fun GetFloatVector(pData: CPointer<*>?): Int = checkHresult(abiID3D10EffectVectorVariable_30(ptr, pData))
    fun GetFloatVector(pData: CValuesRef<*>?): Int = memScoped { GetFloatVector(pData?.getPointer(this)) }
    fun SetBoolVectorArray(pData: CPointer<*>?, Offset: UInt, Count: UInt): Int = checkHresult(abiID3D10EffectVectorVariable_31(ptr, pData, Offset, Count))
    fun SetBoolVectorArray(pData: CValuesRef<*>?, Offset: UInt, Count: UInt): Int = memScoped { SetBoolVectorArray(pData?.getPointer(this), Offset, Count) }
    fun SetIntVectorArray(pData: CPointer<*>?, Offset: UInt, Count: UInt): Int = checkHresult(abiID3D10EffectVectorVariable_32(ptr, pData, Offset, Count))
    fun SetIntVectorArray(pData: CValuesRef<*>?, Offset: UInt, Count: UInt): Int = memScoped { SetIntVectorArray(pData?.getPointer(this), Offset, Count) }
    fun SetFloatVectorArray(pData: CPointer<*>?, Offset: UInt, Count: UInt): Int = checkHresult(abiID3D10EffectVectorVariable_33(ptr, pData, Offset, Count))
    fun SetFloatVectorArray(pData: CValuesRef<*>?, Offset: UInt, Count: UInt): Int = memScoped { SetFloatVectorArray(pData?.getPointer(this), Offset, Count) }
    fun GetBoolVectorArray(pData: CPointer<*>?, Offset: UInt, Count: UInt): Int = checkHresult(abiID3D10EffectVectorVariable_34(ptr, pData, Offset, Count))
    fun GetBoolVectorArray(pData: CValuesRef<*>?, Offset: UInt, Count: UInt): Int = memScoped { GetBoolVectorArray(pData?.getPointer(this), Offset, Count) }
    fun GetIntVectorArray(pData: CPointer<*>?, Offset: UInt, Count: UInt): Int = checkHresult(abiID3D10EffectVectorVariable_35(ptr, pData, Offset, Count))
    fun GetIntVectorArray(pData: CValuesRef<*>?, Offset: UInt, Count: UInt): Int = memScoped { GetIntVectorArray(pData?.getPointer(this), Offset, Count) }
    fun GetFloatVectorArray(pData: CPointer<*>?, Offset: UInt, Count: UInt): Int = checkHresult(abiID3D10EffectVectorVariable_36(ptr, pData, Offset, Count))
    fun GetFloatVectorArray(pData: CValuesRef<*>?, Offset: UInt, Count: UInt): Int = memScoped { GetFloatVectorArray(pData?.getPointer(this), Offset, Count) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x62b98c44u, 0x1f82u, 0x4c67u, 0xbcd072cf8f217e81uL)
    }
}

interface ID3D10EffectVectorVariableImpl : ID3D10EffectVariableImpl {
    fun SetBoolVector(pData: COpaquePointer?): Int
    fun SetIntVector(pData: COpaquePointer?): Int
    fun SetFloatVector(pData: COpaquePointer?): Int
    fun GetBoolVector(pData: COpaquePointer?): Int
    fun GetIntVector(pData: COpaquePointer?): Int
    fun GetFloatVector(pData: COpaquePointer?): Int
    fun SetBoolVectorArray(pData: COpaquePointer?, Offset: UInt, Count: UInt): Int
    fun SetIntVectorArray(pData: COpaquePointer?, Offset: UInt, Count: UInt): Int
    fun SetFloatVectorArray(pData: COpaquePointer?, Offset: UInt, Count: UInt): Int
    fun GetBoolVectorArray(pData: COpaquePointer?, Offset: UInt, Count: UInt): Int
    fun GetIntVectorArray(pData: COpaquePointer?, Offset: UInt, Count: UInt): Int
    fun GetFloatVectorArray(pData: COpaquePointer?, Offset: UInt, Count: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x62b98c44u, 0x1f82u, 0x4c67u, 0xbcd072cf8f217e81uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x62b98c44u, 0x1f82u, 0x4c67u, 0xbcd072cf8f217e81uL), guidOf(0xae897105u, 0xe6u, 0x45bfu, 0xbb8e281dd6db8e1buL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID3D10EffectVectorVariableImpl).IsValid() } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID3D10EffectVectorVariableImpl).GetDesc(a0) } },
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
                null,
                null,
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt -> implemented(self) { (it as ID3D10EffectVectorVariableImpl).SetRawValue(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt -> implemented(self) { (it as ID3D10EffectVectorVariableImpl).GetRawValue(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID3D10EffectVectorVariableImpl).SetBoolVector(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID3D10EffectVectorVariableImpl).SetIntVector(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID3D10EffectVectorVariableImpl).SetFloatVector(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID3D10EffectVectorVariableImpl).GetBoolVector(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID3D10EffectVectorVariableImpl).GetIntVector(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID3D10EffectVectorVariableImpl).GetFloatVector(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt -> implemented(self) { (it as ID3D10EffectVectorVariableImpl).SetBoolVectorArray(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt -> implemented(self) { (it as ID3D10EffectVectorVariableImpl).SetIntVectorArray(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt -> implemented(self) { (it as ID3D10EffectVectorVariableImpl).SetFloatVectorArray(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt -> implemented(self) { (it as ID3D10EffectVectorVariableImpl).GetBoolVectorArray(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt -> implemented(self) { (it as ID3D10EffectVectorVariableImpl).GetIntVectorArray(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt -> implemented(self) { (it as ID3D10EffectVectorVariableImpl).GetFloatVectorArray(a0, a1, a2) } },
            ))
        }
    }
}

open class ID3D10GeometryShader(ptr: COpaquePointer) : ID3D10DeviceChild(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6316be88u, 0x54cdu, 0x4040u, 0xab4420461bc81f68uL)
    }
}

interface ID3D10GeometryShaderImpl : ID3D10DeviceChildImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6316be88u, 0x54cdu, 0x4040u, 0xab4420461bc81f68uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x6316be88u, 0x54cdu, 0x4040u, 0xab4420461bc81f68uL), guidOf(0x9b7e4c00u, 0x342cu, 0x4106u, 0xa19f4f2704f689f0uL)), listOf(
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID3D10GeometryShaderImpl).GetPrivateData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ID3D10GeometryShaderImpl).SetPrivateData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID3D10GeometryShaderImpl).SetPrivateDataInterface(a0, a1) } },
            ))
        }
    }
}

private fun abiID3D10InfoQueue_3(self: COpaquePointer?, a0: ULong): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0.toLong())

private fun abiID3D10InfoQueue_4(self: COpaquePointer?): Unit = method(self, 4).toCPointer<CFunction<(Long) -> Unit>>()!!(address(self))

private fun abiID3D10InfoQueue_5(self: COpaquePointer?, a0: ULong, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), a0.toLong(), address(a1), address(a2))

private fun abiID3D10InfoQueue_6(self: COpaquePointer?): ULong = method(self, 6).toCPointer<CFunction<(Long) -> Long>>()!!(address(self)).toULong()

private fun abiID3D10InfoQueue_7(self: COpaquePointer?): ULong = method(self, 7).toCPointer<CFunction<(Long) -> Long>>()!!(address(self)).toULong()

private fun abiID3D10InfoQueue_8(self: COpaquePointer?): ULong = method(self, 8).toCPointer<CFunction<(Long) -> Long>>()!!(address(self)).toULong()

private fun abiID3D10InfoQueue_9(self: COpaquePointer?): ULong = method(self, 9).toCPointer<CFunction<(Long) -> Long>>()!!(address(self)).toULong()

private fun abiID3D10InfoQueue_10(self: COpaquePointer?): ULong = method(self, 10).toCPointer<CFunction<(Long) -> Long>>()!!(address(self)).toULong()

private fun abiID3D10InfoQueue_11(self: COpaquePointer?): ULong = method(self, 11).toCPointer<CFunction<(Long) -> Long>>()!!(address(self)).toULong()

private fun abiID3D10InfoQueue_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiID3D10InfoQueue_13(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiID3D10InfoQueue_14(self: COpaquePointer?): Unit = method(self, 14).toCPointer<CFunction<(Long) -> Unit>>()!!(address(self))

private fun abiID3D10InfoQueue_15(self: COpaquePointer?): Int = method(self, 15).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiID3D10InfoQueue_16(self: COpaquePointer?): Int = method(self, 16).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiID3D10InfoQueue_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiID3D10InfoQueue_18(self: COpaquePointer?): Unit = method(self, 18).toCPointer<CFunction<(Long) -> Unit>>()!!(address(self))

private fun abiID3D10InfoQueue_19(self: COpaquePointer?): UInt = method(self, 19).toCPointer<CFunction<(Long) -> Int>>()!!(address(self)).toUInt()

private fun abiID3D10InfoQueue_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiID3D10InfoQueue_21(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiID3D10InfoQueue_22(self: COpaquePointer?): Unit = method(self, 22).toCPointer<CFunction<(Long) -> Unit>>()!!(address(self))

private fun abiID3D10InfoQueue_23(self: COpaquePointer?): Int = method(self, 23).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiID3D10InfoQueue_24(self: COpaquePointer?): Int = method(self, 24).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiID3D10InfoQueue_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiID3D10InfoQueue_26(self: COpaquePointer?): Unit = method(self, 26).toCPointer<CFunction<(Long) -> Unit>>()!!(address(self))

private fun abiID3D10InfoQueue_27(self: COpaquePointer?): UInt = method(self, 27).toCPointer<CFunction<(Long) -> Int>>()!!(address(self)).toUInt()

private fun abiID3D10InfoQueue_28(self: COpaquePointer?, a0: Int, a1: Int, a2: Int, a3: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Int, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, a2, address(a3))

private fun abiID3D10InfoQueue_29(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiID3D10InfoQueue_30(self: COpaquePointer?, a0: Int, a1: Int): Int = method(self, 30).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1)

private fun abiID3D10InfoQueue_31(self: COpaquePointer?, a0: Int, a1: Int): Int = method(self, 31).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1)

private fun abiID3D10InfoQueue_32(self: COpaquePointer?, a0: Int, a1: Int): Int = method(self, 32).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1)

private fun abiID3D10InfoQueue_33(self: COpaquePointer?, a0: Int): Int = method(self, 33).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiID3D10InfoQueue_34(self: COpaquePointer?, a0: Int): Int = method(self, 34).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiID3D10InfoQueue_35(self: COpaquePointer?, a0: Int): Int = method(self, 35).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiID3D10InfoQueue_36(self: COpaquePointer?, a0: Int): Unit = method(self, 36).toCPointer<CFunction<(Long, Int) -> Unit>>()!!(address(self), a0)

private fun abiID3D10InfoQueue_37(self: COpaquePointer?): Int = method(self, 37).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class ID3D10InfoQueue(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetMessageCountLimit(MessageCountLimit: ULong): Int = checkHresult(abiID3D10InfoQueue_3(ptr, MessageCountLimit))
    fun ClearStoredMessages(): Unit = abiID3D10InfoQueue_4(ptr)
    fun GetMessage(MessageIndex: ULong, pMessage: CPointer<*>?, pMessageByteLength: CPointer<*>?): Int = checkHresult(abiID3D10InfoQueue_5(ptr, MessageIndex, pMessage, pMessageByteLength))
    fun GetMessage(MessageIndex: ULong, pMessage: CValuesRef<*>?, pMessageByteLength: CValuesRef<*>?): Int = memScoped { GetMessage(MessageIndex, pMessage?.getPointer(this), pMessageByteLength?.getPointer(this)) }
    fun GetNumMessagesAllowedByStorageFilter(): ULong = abiID3D10InfoQueue_6(ptr)
    fun GetNumMessagesDeniedByStorageFilter(): ULong = abiID3D10InfoQueue_7(ptr)
    fun GetNumStoredMessages(): ULong = abiID3D10InfoQueue_8(ptr)
    fun GetNumStoredMessagesAllowedByRetrievalFilter(): ULong = abiID3D10InfoQueue_9(ptr)
    fun GetNumMessagesDiscardedByMessageCountLimit(): ULong = abiID3D10InfoQueue_10(ptr)
    fun GetMessageCountLimit(): ULong = abiID3D10InfoQueue_11(ptr)
    fun AddStorageFilterEntries(pFilter: CPointer<*>?): Int = checkHresult(abiID3D10InfoQueue_12(ptr, pFilter))
    fun AddStorageFilterEntries(pFilter: CValuesRef<*>?): Int = memScoped { AddStorageFilterEntries(pFilter?.getPointer(this)) }
    fun GetStorageFilter(pFilter: CPointer<*>?, pFilterByteLength: CPointer<*>?): Int = checkHresult(abiID3D10InfoQueue_13(ptr, pFilter, pFilterByteLength))
    fun GetStorageFilter(pFilter: CValuesRef<*>?, pFilterByteLength: CValuesRef<*>?): Int = memScoped { GetStorageFilter(pFilter?.getPointer(this), pFilterByteLength?.getPointer(this)) }
    fun ClearStorageFilter(): Unit = abiID3D10InfoQueue_14(ptr)
    fun PushEmptyStorageFilter(): Int = checkHresult(abiID3D10InfoQueue_15(ptr))
    fun PushCopyOfStorageFilter(): Int = checkHresult(abiID3D10InfoQueue_16(ptr))
    fun PushStorageFilter(pFilter: CPointer<*>?): Int = checkHresult(abiID3D10InfoQueue_17(ptr, pFilter))
    fun PushStorageFilter(pFilter: CValuesRef<*>?): Int = memScoped { PushStorageFilter(pFilter?.getPointer(this)) }
    fun PopStorageFilter(): Unit = abiID3D10InfoQueue_18(ptr)
    fun GetStorageFilterStackSize(): UInt = abiID3D10InfoQueue_19(ptr)
    fun AddRetrievalFilterEntries(pFilter: CPointer<*>?): Int = checkHresult(abiID3D10InfoQueue_20(ptr, pFilter))
    fun AddRetrievalFilterEntries(pFilter: CValuesRef<*>?): Int = memScoped { AddRetrievalFilterEntries(pFilter?.getPointer(this)) }
    fun GetRetrievalFilter(pFilter: CPointer<*>?, pFilterByteLength: CPointer<*>?): Int = checkHresult(abiID3D10InfoQueue_21(ptr, pFilter, pFilterByteLength))
    fun GetRetrievalFilter(pFilter: CValuesRef<*>?, pFilterByteLength: CValuesRef<*>?): Int = memScoped { GetRetrievalFilter(pFilter?.getPointer(this), pFilterByteLength?.getPointer(this)) }
    fun ClearRetrievalFilter(): Unit = abiID3D10InfoQueue_22(ptr)
    fun PushEmptyRetrievalFilter(): Int = checkHresult(abiID3D10InfoQueue_23(ptr))
    fun PushCopyOfRetrievalFilter(): Int = checkHresult(abiID3D10InfoQueue_24(ptr))
    fun PushRetrievalFilter(pFilter: CPointer<*>?): Int = checkHresult(abiID3D10InfoQueue_25(ptr, pFilter))
    fun PushRetrievalFilter(pFilter: CValuesRef<*>?): Int = memScoped { PushRetrievalFilter(pFilter?.getPointer(this)) }
    fun PopRetrievalFilter(): Unit = abiID3D10InfoQueue_26(ptr)
    fun GetRetrievalFilterStackSize(): UInt = abiID3D10InfoQueue_27(ptr)
    fun AddMessage(Category: Int, Severity: Int, ID: Int, pDescription: CPointer<*>?): Int = checkHresult(abiID3D10InfoQueue_28(ptr, Category, Severity, ID, pDescription))
    fun AddMessage(Category: Int, Severity: Int, ID: Int, pDescription: CValuesRef<*>?): Int = memScoped { AddMessage(Category, Severity, ID, pDescription?.getPointer(this)) }
    fun AddApplicationMessage(Severity: Int, pDescription: CPointer<*>?): Int = checkHresult(abiID3D10InfoQueue_29(ptr, Severity, pDescription))
    fun AddApplicationMessage(Severity: Int, pDescription: CValuesRef<*>?): Int = memScoped { AddApplicationMessage(Severity, pDescription?.getPointer(this)) }
    fun SetBreakOnCategory(Category: Int, bEnable: Int): Int = checkHresult(abiID3D10InfoQueue_30(ptr, Category, bEnable))
    fun SetBreakOnSeverity(Severity: Int, bEnable: Int): Int = checkHresult(abiID3D10InfoQueue_31(ptr, Severity, bEnable))
    fun SetBreakOnID(ID: Int, bEnable: Int): Int = checkHresult(abiID3D10InfoQueue_32(ptr, ID, bEnable))
    fun GetBreakOnCategory(Category: Int): Int = abiID3D10InfoQueue_33(ptr, Category)
    fun GetBreakOnSeverity(Severity: Int): Int = abiID3D10InfoQueue_34(ptr, Severity)
    fun GetBreakOnID(ID: Int): Int = abiID3D10InfoQueue_35(ptr, ID)
    fun SetMuteDebugOutput(bMute: Int): Unit = abiID3D10InfoQueue_36(ptr, bMute)
    fun GetMuteDebugOutput(): Int = abiID3D10InfoQueue_37(ptr)

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1b940b17u, 0x2642u, 0x4d1fu, 0xab1fb99bad0c395fuL)
    }
}

interface ID3D10InfoQueueImpl {
    fun SetMessageCountLimit(MessageCountLimit: ULong): Int
    fun GetMessage(MessageIndex: ULong, pMessage: COpaquePointer?, pMessageByteLength: COpaquePointer?): Int
    fun AddStorageFilterEntries(pFilter: COpaquePointer?): Int
    fun GetStorageFilter(pFilter: COpaquePointer?, pFilterByteLength: COpaquePointer?): Int
    fun PushEmptyStorageFilter(): Int
    fun PushCopyOfStorageFilter(): Int
    fun PushStorageFilter(pFilter: COpaquePointer?): Int
    fun AddRetrievalFilterEntries(pFilter: COpaquePointer?): Int
    fun GetRetrievalFilter(pFilter: COpaquePointer?, pFilterByteLength: COpaquePointer?): Int
    fun PushEmptyRetrievalFilter(): Int
    fun PushCopyOfRetrievalFilter(): Int
    fun PushRetrievalFilter(pFilter: COpaquePointer?): Int
    fun AddMessage(Category: Int, Severity: Int, ID: Int, pDescription: COpaquePointer?): Int
    fun AddApplicationMessage(Severity: Int, pDescription: COpaquePointer?): Int
    fun SetBreakOnCategory(Category: Int, bEnable: Int): Int
    fun SetBreakOnSeverity(Severity: Int, bEnable: Int): Int
    fun SetBreakOnID(ID: Int, bEnable: Int): Int
    fun GetBreakOnCategory(Category: Int): Int
    fun GetBreakOnSeverity(Severity: Int): Int
    fun GetBreakOnID(ID: Int): Int
    fun GetMuteDebugOutput(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1b940b17u, 0x2642u, 0x4d1fu, 0xab1fb99bad0c395fuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x1b940b17u, 0x2642u, 0x4d1fu, 0xab1fb99bad0c395fuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ID3D10InfoQueueImpl).SetMessageCountLimit(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID3D10InfoQueueImpl).GetMessage(a0, a1, a2) } },
                null,
                null,
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID3D10InfoQueueImpl).AddStorageFilterEntries(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID3D10InfoQueueImpl).GetStorageFilter(a0, a1) } },
                null,
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID3D10InfoQueueImpl).PushEmptyStorageFilter() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID3D10InfoQueueImpl).PushCopyOfStorageFilter() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID3D10InfoQueueImpl).PushStorageFilter(a0) } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID3D10InfoQueueImpl).AddRetrievalFilterEntries(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID3D10InfoQueueImpl).GetRetrievalFilter(a0, a1) } },
                null,
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID3D10InfoQueueImpl).PushEmptyRetrievalFilter() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID3D10InfoQueueImpl).PushCopyOfRetrievalFilter() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID3D10InfoQueueImpl).PushRetrievalFilter(a0) } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as ID3D10InfoQueueImpl).AddMessage(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ID3D10InfoQueueImpl).AddApplicationMessage(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int -> implemented(self) { (it as ID3D10InfoQueueImpl).SetBreakOnCategory(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int -> implemented(self) { (it as ID3D10InfoQueueImpl).SetBreakOnSeverity(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int -> implemented(self) { (it as ID3D10InfoQueueImpl).SetBreakOnID(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ID3D10InfoQueueImpl).GetBreakOnCategory(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ID3D10InfoQueueImpl).GetBreakOnSeverity(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ID3D10InfoQueueImpl).GetBreakOnID(a0) } },
                null,
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID3D10InfoQueueImpl).GetMuteDebugOutput() } },
            ))
        }
    }
}

open class ID3D10InputLayout(ptr: COpaquePointer) : ID3D10DeviceChild(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9b7e4c0bu, 0x342cu, 0x4106u, 0xa19f4f2704f689f0uL)
    }
}

interface ID3D10InputLayoutImpl : ID3D10DeviceChildImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9b7e4c0bu, 0x342cu, 0x4106u, 0xa19f4f2704f689f0uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x9b7e4c0bu, 0x342cu, 0x4106u, 0xa19f4f2704f689f0uL), guidOf(0x9b7e4c00u, 0x342cu, 0x4106u, 0xa19f4f2704f689f0uL)), listOf(
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID3D10InputLayoutImpl).GetPrivateData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ID3D10InputLayoutImpl).SetPrivateData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID3D10InputLayoutImpl).SetPrivateDataInterface(a0, a1) } },
            ))
        }
    }
}

private fun abiID3D10Multithread_3(self: COpaquePointer?): Unit = method(self, 3).toCPointer<CFunction<(Long) -> Unit>>()!!(address(self))

private fun abiID3D10Multithread_4(self: COpaquePointer?): Unit = method(self, 4).toCPointer<CFunction<(Long) -> Unit>>()!!(address(self))

private fun abiID3D10Multithread_5(self: COpaquePointer?, a0: Int): Int = method(self, 5).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiID3D10Multithread_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class ID3D10Multithread(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Enter(): Unit = abiID3D10Multithread_3(ptr)
    fun Leave(): Unit = abiID3D10Multithread_4(ptr)
    fun SetMultithreadProtected(bMTProtect: Int): Int = abiID3D10Multithread_5(ptr, bMTProtect)
    fun GetMultithreadProtected(): Int = abiID3D10Multithread_6(ptr)

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9b7e4e00u, 0x342cu, 0x4106u, 0xa19f4f2704f689f0uL)
    }
}

interface ID3D10MultithreadImpl {
    fun SetMultithreadProtected(bMTProtect: Int): Int
    fun GetMultithreadProtected(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9b7e4e00u, 0x342cu, 0x4106u, 0xa19f4f2704f689f0uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x9b7e4e00u, 0x342cu, 0x4106u, 0xa19f4f2704f689f0uL)), listOf(
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ID3D10MultithreadImpl).SetMultithreadProtected(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID3D10MultithreadImpl).GetMultithreadProtected() } },
            ))
        }
    }
}

open class ID3D10PixelShader(ptr: COpaquePointer) : ID3D10DeviceChild(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4968b601u, 0x9d00u, 0x4cdeu, 0x83468e7f675819b6uL)
    }
}

interface ID3D10PixelShaderImpl : ID3D10DeviceChildImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4968b601u, 0x9d00u, 0x4cdeu, 0x83468e7f675819b6uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x4968b601u, 0x9d00u, 0x4cdeu, 0x83468e7f675819b6uL), guidOf(0x9b7e4c00u, 0x342cu, 0x4106u, 0xa19f4f2704f689f0uL)), listOf(
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID3D10PixelShaderImpl).GetPrivateData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ID3D10PixelShaderImpl).SetPrivateData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID3D10PixelShaderImpl).SetPrivateDataInterface(a0, a1) } },
            ))
        }
    }
}

open class ID3D10Predicate(ptr: COpaquePointer) : ID3D10Query(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9b7e4c10u, 0x342cu, 0x4106u, 0xa19f4f2704f689f0uL)
    }
}

interface ID3D10PredicateImpl : ID3D10QueryImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9b7e4c10u, 0x342cu, 0x4106u, 0xa19f4f2704f689f0uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x9b7e4c10u, 0x342cu, 0x4106u, 0xa19f4f2704f689f0uL), guidOf(0x9b7e4c0eu, 0x342cu, 0x4106u, 0xa19f4f2704f689f0uL), guidOf(0x9b7e4c0du, 0x342cu, 0x4106u, 0xa19f4f2704f689f0uL), guidOf(0x9b7e4c00u, 0x342cu, 0x4106u, 0xa19f4f2704f689f0uL)), listOf(
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID3D10PredicateImpl).GetPrivateData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ID3D10PredicateImpl).SetPrivateData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID3D10PredicateImpl).SetPrivateDataInterface(a0, a1) } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt -> implemented(self) { (it as ID3D10PredicateImpl).GetData(a0, a1, a2) } },
                null,
                null,
            ))
        }
    }
}

private fun abiID3D10Query_11(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 11).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

open class ID3D10Query(ptr: COpaquePointer) : ID3D10Asynchronous(ptr) {
    fun GetDesc(pDesc: CPointer<*>?): Unit = abiID3D10Query_11(ptr, pDesc)
    fun GetDesc(pDesc: CValuesRef<*>?): Unit = memScoped { GetDesc(pDesc?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9b7e4c0eu, 0x342cu, 0x4106u, 0xa19f4f2704f689f0uL)
    }
}

interface ID3D10QueryImpl : ID3D10AsynchronousImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9b7e4c0eu, 0x342cu, 0x4106u, 0xa19f4f2704f689f0uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x9b7e4c0eu, 0x342cu, 0x4106u, 0xa19f4f2704f689f0uL), guidOf(0x9b7e4c0du, 0x342cu, 0x4106u, 0xa19f4f2704f689f0uL), guidOf(0x9b7e4c00u, 0x342cu, 0x4106u, 0xa19f4f2704f689f0uL)), listOf(
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID3D10QueryImpl).GetPrivateData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ID3D10QueryImpl).SetPrivateData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID3D10QueryImpl).SetPrivateDataInterface(a0, a1) } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt -> implemented(self) { (it as ID3D10QueryImpl).GetData(a0, a1, a2) } },
                null,
                null,
            ))
        }
    }
}

private fun abiID3D10RasterizerState_7(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 7).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

open class ID3D10RasterizerState(ptr: COpaquePointer) : ID3D10DeviceChild(ptr) {
    fun GetDesc(pDesc: CPointer<*>?): Unit = abiID3D10RasterizerState_7(ptr, pDesc)
    fun GetDesc(pDesc: CValuesRef<*>?): Unit = memScoped { GetDesc(pDesc?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa2a07292u, 0x89afu, 0x4345u, 0xbe2ec53d9fbb6e9fuL)
    }
}

interface ID3D10RasterizerStateImpl : ID3D10DeviceChildImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa2a07292u, 0x89afu, 0x4345u, 0xbe2ec53d9fbb6e9fuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa2a07292u, 0x89afu, 0x4345u, 0xbe2ec53d9fbb6e9fuL), guidOf(0x9b7e4c00u, 0x342cu, 0x4106u, 0xa19f4f2704f689f0uL)), listOf(
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID3D10RasterizerStateImpl).GetPrivateData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ID3D10RasterizerStateImpl).SetPrivateData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID3D10RasterizerStateImpl).SetPrivateDataInterface(a0, a1) } },
                null,
            ))
        }
    }
}

private fun abiID3D10RenderTargetView_8(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 8).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

open class ID3D10RenderTargetView(ptr: COpaquePointer) : ID3D10View(ptr) {
    fun GetDesc(pDesc: CPointer<*>?): Unit = abiID3D10RenderTargetView_8(ptr, pDesc)
    fun GetDesc(pDesc: CValuesRef<*>?): Unit = memScoped { GetDesc(pDesc?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9b7e4c08u, 0x342cu, 0x4106u, 0xa19f4f2704f689f0uL)
    }
}

interface ID3D10RenderTargetViewImpl : ID3D10ViewImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9b7e4c08u, 0x342cu, 0x4106u, 0xa19f4f2704f689f0uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x9b7e4c08u, 0x342cu, 0x4106u, 0xa19f4f2704f689f0uL), guidOf(0xc902b03fu, 0x60a7u, 0x49bau, 0x99362a3ab37a7e33uL), guidOf(0x9b7e4c00u, 0x342cu, 0x4106u, 0xa19f4f2704f689f0uL)), listOf(
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID3D10RenderTargetViewImpl).GetPrivateData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ID3D10RenderTargetViewImpl).SetPrivateData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID3D10RenderTargetViewImpl).SetPrivateDataInterface(a0, a1) } },
                null,
                null,
            ))
        }
    }
}

private fun abiID3D10Resource_7(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 7).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

private fun abiID3D10Resource_8(self: COpaquePointer?, a0: UInt): Unit = method(self, 8).toCPointer<CFunction<(Long, Int) -> Unit>>()!!(address(self), a0.toInt())

private fun abiID3D10Resource_9(self: COpaquePointer?): UInt = method(self, 9).toCPointer<CFunction<(Long) -> Int>>()!!(address(self)).toUInt()

open class ID3D10Resource(ptr: COpaquePointer) : ID3D10DeviceChild(ptr) {
    fun GetType(rType: CPointer<*>?): Unit = abiID3D10Resource_7(ptr, rType)
    fun GetType(rType: CValuesRef<*>?): Unit = memScoped { GetType(rType?.getPointer(this)) }
    fun SetEvictionPriority(EvictionPriority: UInt): Unit = abiID3D10Resource_8(ptr, EvictionPriority)
    fun GetEvictionPriority(): UInt = abiID3D10Resource_9(ptr)

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9b7e4c01u, 0x342cu, 0x4106u, 0xa19f4f2704f689f0uL)
    }
}

interface ID3D10ResourceImpl : ID3D10DeviceChildImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9b7e4c01u, 0x342cu, 0x4106u, 0xa19f4f2704f689f0uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x9b7e4c01u, 0x342cu, 0x4106u, 0xa19f4f2704f689f0uL), guidOf(0x9b7e4c00u, 0x342cu, 0x4106u, 0xa19f4f2704f689f0uL)), listOf(
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID3D10ResourceImpl).GetPrivateData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ID3D10ResourceImpl).SetPrivateData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID3D10ResourceImpl).SetPrivateDataInterface(a0, a1) } },
                null,
                null,
                null,
            ))
        }
    }
}

private fun abiID3D10SamplerState_7(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 7).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

open class ID3D10SamplerState(ptr: COpaquePointer) : ID3D10DeviceChild(ptr) {
    fun GetDesc(pDesc: CPointer<*>?): Unit = abiID3D10SamplerState_7(ptr, pDesc)
    fun GetDesc(pDesc: CValuesRef<*>?): Unit = memScoped { GetDesc(pDesc?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9b7e4c0cu, 0x342cu, 0x4106u, 0xa19f4f2704f689f0uL)
    }
}

interface ID3D10SamplerStateImpl : ID3D10DeviceChildImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9b7e4c0cu, 0x342cu, 0x4106u, 0xa19f4f2704f689f0uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x9b7e4c0cu, 0x342cu, 0x4106u, 0xa19f4f2704f689f0uL), guidOf(0x9b7e4c00u, 0x342cu, 0x4106u, 0xa19f4f2704f689f0uL)), listOf(
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID3D10SamplerStateImpl).GetPrivateData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ID3D10SamplerStateImpl).SetPrivateData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID3D10SamplerStateImpl).SetPrivateDataInterface(a0, a1) } },
                null,
            ))
        }
    }
}

private fun abiID3D10ShaderReflection_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiID3D10ShaderReflection_4(self: COpaquePointer?, a0: UInt): COpaquePointer? = method(self, 4).toCPointer<CFunction<(Long, Int) -> Long>>()!!(address(self), a0.toInt()).toCPointer<COpaque>()

private fun abiID3D10ShaderReflection_5(self: COpaquePointer?, a0: CPointer<*>?): COpaquePointer? = method(self, 5).toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(self), address(a0)).toCPointer<COpaque>()

private fun abiID3D10ShaderReflection_6(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiID3D10ShaderReflection_7(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiID3D10ShaderReflection_8(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

open class ID3D10ShaderReflection(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetDesc(pDesc: CPointer<*>?): Int = checkHresult(abiID3D10ShaderReflection_3(ptr, pDesc))
    fun GetDesc(pDesc: CValuesRef<*>?): Int = memScoped { GetDesc(pDesc?.getPointer(this)) }
    fun GetConstantBufferByIndex(Index: UInt): COpaquePointer? = abiID3D10ShaderReflection_4(ptr, Index)
    fun GetConstantBufferByName(Name: CPointer<*>?): COpaquePointer? = abiID3D10ShaderReflection_5(ptr, Name)
    fun GetConstantBufferByName(Name: CValuesRef<*>?): COpaquePointer? = memScoped { GetConstantBufferByName(Name?.getPointer(this)) }
    fun GetResourceBindingDesc(ResourceIndex: UInt, pDesc: CPointer<*>?): Int = checkHresult(abiID3D10ShaderReflection_6(ptr, ResourceIndex, pDesc))
    fun GetResourceBindingDesc(ResourceIndex: UInt, pDesc: CValuesRef<*>?): Int = memScoped { GetResourceBindingDesc(ResourceIndex, pDesc?.getPointer(this)) }
    fun GetInputParameterDesc(ParameterIndex: UInt, pDesc: CPointer<*>?): Int = checkHresult(abiID3D10ShaderReflection_7(ptr, ParameterIndex, pDesc))
    fun GetInputParameterDesc(ParameterIndex: UInt, pDesc: CValuesRef<*>?): Int = memScoped { GetInputParameterDesc(ParameterIndex, pDesc?.getPointer(this)) }
    fun GetOutputParameterDesc(ParameterIndex: UInt, pDesc: CPointer<*>?): Int = checkHresult(abiID3D10ShaderReflection_8(ptr, ParameterIndex, pDesc))
    fun GetOutputParameterDesc(ParameterIndex: UInt, pDesc: CValuesRef<*>?): Int = memScoped { GetOutputParameterDesc(ParameterIndex, pDesc?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd40e20b6u, 0xf8f7u, 0x42adu, 0xab204baf8f15dfaauL)
    }
}

interface ID3D10ShaderReflectionImpl {
    fun GetDesc(pDesc: COpaquePointer?): Int
    fun GetResourceBindingDesc(ResourceIndex: UInt, pDesc: COpaquePointer?): Int
    fun GetInputParameterDesc(ParameterIndex: UInt, pDesc: COpaquePointer?): Int
    fun GetOutputParameterDesc(ParameterIndex: UInt, pDesc: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd40e20b6u, 0xf8f7u, 0x42adu, 0xab204baf8f15dfaauL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd40e20b6u, 0xf8f7u, 0x42adu, 0xab204baf8f15dfaauL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID3D10ShaderReflectionImpl).GetDesc(a0) } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ID3D10ShaderReflectionImpl).GetResourceBindingDesc(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ID3D10ShaderReflectionImpl).GetInputParameterDesc(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ID3D10ShaderReflectionImpl).GetOutputParameterDesc(a0, a1) } },
            ))
        }
    }
}

private fun abiID3D10ShaderReflection1_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiID3D10ShaderReflection1_4(self: COpaquePointer?, a0: UInt): COpaquePointer? = method(self, 4).toCPointer<CFunction<(Long, Int) -> Long>>()!!(address(self), a0.toInt()).toCPointer<COpaque>()

private fun abiID3D10ShaderReflection1_5(self: COpaquePointer?, a0: CPointer<*>?): COpaquePointer? = method(self, 5).toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(self), address(a0)).toCPointer<COpaque>()

private fun abiID3D10ShaderReflection1_6(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiID3D10ShaderReflection1_7(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiID3D10ShaderReflection1_8(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiID3D10ShaderReflection1_9(self: COpaquePointer?, a0: CPointer<*>?): COpaquePointer? = method(self, 9).toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(self), address(a0)).toCPointer<COpaque>()

private fun abiID3D10ShaderReflection1_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiID3D10ShaderReflection1_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiID3D10ShaderReflection1_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiID3D10ShaderReflection1_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiID3D10ShaderReflection1_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiID3D10ShaderReflection1_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiID3D10ShaderReflection1_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiID3D10ShaderReflection1_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ID3D10ShaderReflection1(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetDesc(pDesc: CPointer<*>?): Int = checkHresult(abiID3D10ShaderReflection1_3(ptr, pDesc))
    fun GetDesc(pDesc: CValuesRef<*>?): Int = memScoped { GetDesc(pDesc?.getPointer(this)) }
    fun GetConstantBufferByIndex(Index: UInt): COpaquePointer? = abiID3D10ShaderReflection1_4(ptr, Index)
    fun GetConstantBufferByName(Name: CPointer<*>?): COpaquePointer? = abiID3D10ShaderReflection1_5(ptr, Name)
    fun GetConstantBufferByName(Name: CValuesRef<*>?): COpaquePointer? = memScoped { GetConstantBufferByName(Name?.getPointer(this)) }
    fun GetResourceBindingDesc(ResourceIndex: UInt, pDesc: CPointer<*>?): Int = checkHresult(abiID3D10ShaderReflection1_6(ptr, ResourceIndex, pDesc))
    fun GetResourceBindingDesc(ResourceIndex: UInt, pDesc: CValuesRef<*>?): Int = memScoped { GetResourceBindingDesc(ResourceIndex, pDesc?.getPointer(this)) }
    fun GetInputParameterDesc(ParameterIndex: UInt, pDesc: CPointer<*>?): Int = checkHresult(abiID3D10ShaderReflection1_7(ptr, ParameterIndex, pDesc))
    fun GetInputParameterDesc(ParameterIndex: UInt, pDesc: CValuesRef<*>?): Int = memScoped { GetInputParameterDesc(ParameterIndex, pDesc?.getPointer(this)) }
    fun GetOutputParameterDesc(ParameterIndex: UInt, pDesc: CPointer<*>?): Int = checkHresult(abiID3D10ShaderReflection1_8(ptr, ParameterIndex, pDesc))
    fun GetOutputParameterDesc(ParameterIndex: UInt, pDesc: CValuesRef<*>?): Int = memScoped { GetOutputParameterDesc(ParameterIndex, pDesc?.getPointer(this)) }
    fun GetVariableByName(Name: CPointer<*>?): COpaquePointer? = abiID3D10ShaderReflection1_9(ptr, Name)
    fun GetVariableByName(Name: CValuesRef<*>?): COpaquePointer? = memScoped { GetVariableByName(Name?.getPointer(this)) }
    fun GetResourceBindingDescByName(Name: CPointer<*>?, pDesc: CPointer<*>?): Int = checkHresult(abiID3D10ShaderReflection1_10(ptr, Name, pDesc))
    fun GetResourceBindingDescByName(Name: CValuesRef<*>?, pDesc: CValuesRef<*>?): Int = memScoped { GetResourceBindingDescByName(Name?.getPointer(this), pDesc?.getPointer(this)) }
    fun GetMovInstructionCount(pCount: CPointer<*>?): Int = checkHresult(abiID3D10ShaderReflection1_11(ptr, pCount))
    fun GetMovInstructionCount(pCount: CValuesRef<*>?): Int = memScoped { GetMovInstructionCount(pCount?.getPointer(this)) }
    fun GetMovcInstructionCount(pCount: CPointer<*>?): Int = checkHresult(abiID3D10ShaderReflection1_12(ptr, pCount))
    fun GetMovcInstructionCount(pCount: CValuesRef<*>?): Int = memScoped { GetMovcInstructionCount(pCount?.getPointer(this)) }
    fun GetConversionInstructionCount(pCount: CPointer<*>?): Int = checkHresult(abiID3D10ShaderReflection1_13(ptr, pCount))
    fun GetConversionInstructionCount(pCount: CValuesRef<*>?): Int = memScoped { GetConversionInstructionCount(pCount?.getPointer(this)) }
    fun GetBitwiseInstructionCount(pCount: CPointer<*>?): Int = checkHresult(abiID3D10ShaderReflection1_14(ptr, pCount))
    fun GetBitwiseInstructionCount(pCount: CValuesRef<*>?): Int = memScoped { GetBitwiseInstructionCount(pCount?.getPointer(this)) }
    fun GetGSInputPrimitive(pPrim: CPointer<*>?): Int = checkHresult(abiID3D10ShaderReflection1_15(ptr, pPrim))
    fun GetGSInputPrimitive(pPrim: CValuesRef<*>?): Int = memScoped { GetGSInputPrimitive(pPrim?.getPointer(this)) }
    fun IsLevel9Shader(pbLevel9Shader: CPointer<*>?): Int = checkHresult(abiID3D10ShaderReflection1_16(ptr, pbLevel9Shader))
    fun IsLevel9Shader(pbLevel9Shader: CValuesRef<*>?): Int = memScoped { IsLevel9Shader(pbLevel9Shader?.getPointer(this)) }
    fun IsSampleFrequencyShader(pbSampleFrequency: CPointer<*>?): Int = checkHresult(abiID3D10ShaderReflection1_17(ptr, pbSampleFrequency))
    fun IsSampleFrequencyShader(pbSampleFrequency: CValuesRef<*>?): Int = memScoped { IsSampleFrequencyShader(pbSampleFrequency?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc3457783u, 0xa846u, 0x47ceu, 0x9520cea6f66e7447uL)
    }
}

interface ID3D10ShaderReflection1Impl {
    fun GetDesc(pDesc: COpaquePointer?): Int
    fun GetResourceBindingDesc(ResourceIndex: UInt, pDesc: COpaquePointer?): Int
    fun GetInputParameterDesc(ParameterIndex: UInt, pDesc: COpaquePointer?): Int
    fun GetOutputParameterDesc(ParameterIndex: UInt, pDesc: COpaquePointer?): Int
    fun GetResourceBindingDescByName(Name: COpaquePointer?, pDesc: COpaquePointer?): Int
    fun GetMovInstructionCount(pCount: COpaquePointer?): Int
    fun GetMovcInstructionCount(pCount: COpaquePointer?): Int
    fun GetConversionInstructionCount(pCount: COpaquePointer?): Int
    fun GetBitwiseInstructionCount(pCount: COpaquePointer?): Int
    fun GetGSInputPrimitive(pPrim: COpaquePointer?): Int
    fun IsLevel9Shader(pbLevel9Shader: COpaquePointer?): Int
    fun IsSampleFrequencyShader(pbSampleFrequency: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc3457783u, 0xa846u, 0x47ceu, 0x9520cea6f66e7447uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc3457783u, 0xa846u, 0x47ceu, 0x9520cea6f66e7447uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID3D10ShaderReflection1Impl).GetDesc(a0) } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ID3D10ShaderReflection1Impl).GetResourceBindingDesc(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ID3D10ShaderReflection1Impl).GetInputParameterDesc(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ID3D10ShaderReflection1Impl).GetOutputParameterDesc(a0, a1) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID3D10ShaderReflection1Impl).GetResourceBindingDescByName(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID3D10ShaderReflection1Impl).GetMovInstructionCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID3D10ShaderReflection1Impl).GetMovcInstructionCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID3D10ShaderReflection1Impl).GetConversionInstructionCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID3D10ShaderReflection1Impl).GetBitwiseInstructionCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID3D10ShaderReflection1Impl).GetGSInputPrimitive(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID3D10ShaderReflection1Impl).IsLevel9Shader(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID3D10ShaderReflection1Impl).IsSampleFrequencyShader(a0) } },
            ))
        }
    }
}

private fun abiID3D10ShaderReflectionConstantBuffer_0(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 0).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiID3D10ShaderReflectionConstantBuffer_1(self: COpaquePointer?, a0: UInt): COpaquePointer? = method(self, 1).toCPointer<CFunction<(Long, Int) -> Long>>()!!(address(self), a0.toInt()).toCPointer<COpaque>()

private fun abiID3D10ShaderReflectionConstantBuffer_2(self: COpaquePointer?, a0: CPointer<*>?): COpaquePointer? = method(self, 2).toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(self), address(a0)).toCPointer<COpaque>()

open class ID3D10ShaderReflectionConstantBuffer(ptr: COpaquePointer) : ComObject(ptr) {
    fun GetDesc(pDesc: CPointer<*>?): Int = checkHresult(abiID3D10ShaderReflectionConstantBuffer_0(ptr, pDesc))
    fun GetDesc(pDesc: CValuesRef<*>?): Int = memScoped { GetDesc(pDesc?.getPointer(this)) }
    fun GetVariableByIndex(Index: UInt): COpaquePointer? = abiID3D10ShaderReflectionConstantBuffer_1(ptr, Index)
    fun GetVariableByName(Name: CPointer<*>?): COpaquePointer? = abiID3D10ShaderReflectionConstantBuffer_2(ptr, Name)
    fun GetVariableByName(Name: CValuesRef<*>?): COpaquePointer? = memScoped { GetVariableByName(Name?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x66c66a94u, 0xddddu, 0x4b62u, 0xa66af0da33c2b4d0uL)
    }
}

interface ID3D10ShaderReflectionConstantBufferImpl {
    fun GetDesc(pDesc: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x66c66a94u, 0xddddu, 0x4b62u, 0xa66af0da33c2b4d0uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x66c66a94u, 0xddddu, 0x4b62u, 0xa66af0da33c2b4d0uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID3D10ShaderReflectionConstantBufferImpl).GetDesc(a0) } },
                null,
                null,
            ))
        }
    }
}

private fun abiID3D10ShaderReflectionType_0(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 0).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiID3D10ShaderReflectionType_1(self: COpaquePointer?, a0: UInt): COpaquePointer? = method(self, 1).toCPointer<CFunction<(Long, Int) -> Long>>()!!(address(self), a0.toInt()).toCPointer<COpaque>()

private fun abiID3D10ShaderReflectionType_2(self: COpaquePointer?, a0: CPointer<*>?): COpaquePointer? = method(self, 2).toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(self), address(a0)).toCPointer<COpaque>()

private fun abiID3D10ShaderReflectionType_3(self: COpaquePointer?, a0: UInt): COpaquePointer? = method(self, 3).toCPointer<CFunction<(Long, Int) -> Long>>()!!(address(self), a0.toInt()).toCPointer<COpaque>()

open class ID3D10ShaderReflectionType(ptr: COpaquePointer) : ComObject(ptr) {
    fun GetDesc(pDesc: CPointer<*>?): Int = checkHresult(abiID3D10ShaderReflectionType_0(ptr, pDesc))
    fun GetDesc(pDesc: CValuesRef<*>?): Int = memScoped { GetDesc(pDesc?.getPointer(this)) }
    fun GetMemberTypeByIndex(Index: UInt): COpaquePointer? = abiID3D10ShaderReflectionType_1(ptr, Index)
    fun GetMemberTypeByName(Name: CPointer<*>?): COpaquePointer? = abiID3D10ShaderReflectionType_2(ptr, Name)
    fun GetMemberTypeByName(Name: CValuesRef<*>?): COpaquePointer? = memScoped { GetMemberTypeByName(Name?.getPointer(this)) }
    fun GetMemberTypeName(Index: UInt): COpaquePointer? = abiID3D10ShaderReflectionType_3(ptr, Index)

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc530ad7du, 0x9b16u, 0x4395u, 0xa979ba2ecff83adduL)
    }
}

interface ID3D10ShaderReflectionTypeImpl {
    fun GetDesc(pDesc: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc530ad7du, 0x9b16u, 0x4395u, 0xa979ba2ecff83adduL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc530ad7du, 0x9b16u, 0x4395u, 0xa979ba2ecff83adduL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID3D10ShaderReflectionTypeImpl).GetDesc(a0) } },
                null,
                null,
                null,
            ))
        }
    }
}

private fun abiID3D10ShaderReflectionVariable_0(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 0).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiID3D10ShaderReflectionVariable_1(self: COpaquePointer?): COpaquePointer? = method(self, 1).toCPointer<CFunction<(Long) -> Long>>()!!(address(self)).toCPointer<COpaque>()

open class ID3D10ShaderReflectionVariable(ptr: COpaquePointer) : ComObject(ptr) {
    fun GetDesc(pDesc: CPointer<*>?): Int = checkHresult(abiID3D10ShaderReflectionVariable_0(ptr, pDesc))
    fun GetDesc(pDesc: CValuesRef<*>?): Int = memScoped { GetDesc(pDesc?.getPointer(this)) }
    fun GetType(): COpaquePointer? = abiID3D10ShaderReflectionVariable_1(ptr)

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1bf63c95u, 0x2650u, 0x405du, 0x99c13636bd1da0a1uL)
    }
}

interface ID3D10ShaderReflectionVariableImpl {
    fun GetDesc(pDesc: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1bf63c95u, 0x2650u, 0x405du, 0x99c13636bd1da0a1uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x1bf63c95u, 0x2650u, 0x405du, 0x99c13636bd1da0a1uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID3D10ShaderReflectionVariableImpl).GetDesc(a0) } },
                null,
            ))
        }
    }
}

private fun abiID3D10ShaderResourceView_8(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 8).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

open class ID3D10ShaderResourceView(ptr: COpaquePointer) : ID3D10View(ptr) {
    fun GetDesc(pDesc: CPointer<*>?): Unit = abiID3D10ShaderResourceView_8(ptr, pDesc)
    fun GetDesc(pDesc: CValuesRef<*>?): Unit = memScoped { GetDesc(pDesc?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9b7e4c07u, 0x342cu, 0x4106u, 0xa19f4f2704f689f0uL)
    }
}

interface ID3D10ShaderResourceViewImpl : ID3D10ViewImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9b7e4c07u, 0x342cu, 0x4106u, 0xa19f4f2704f689f0uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x9b7e4c07u, 0x342cu, 0x4106u, 0xa19f4f2704f689f0uL), guidOf(0xc902b03fu, 0x60a7u, 0x49bau, 0x99362a3ab37a7e33uL), guidOf(0x9b7e4c00u, 0x342cu, 0x4106u, 0xa19f4f2704f689f0uL)), listOf(
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID3D10ShaderResourceViewImpl).GetPrivateData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ID3D10ShaderResourceViewImpl).SetPrivateData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID3D10ShaderResourceViewImpl).SetPrivateDataInterface(a0, a1) } },
                null,
                null,
            ))
        }
    }
}

private fun abiID3D10ShaderResourceView1_9(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 9).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

open class ID3D10ShaderResourceView1(ptr: COpaquePointer) : ID3D10ShaderResourceView(ptr) {
    fun GetDesc1(pDesc: CPointer<*>?): Unit = abiID3D10ShaderResourceView1_9(ptr, pDesc)
    fun GetDesc1(pDesc: CValuesRef<*>?): Unit = memScoped { GetDesc1(pDesc?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9b7e4c87u, 0x342cu, 0x4106u, 0xa19f4f2704f689f0uL)
    }
}

interface ID3D10ShaderResourceView1Impl : ID3D10ShaderResourceViewImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9b7e4c87u, 0x342cu, 0x4106u, 0xa19f4f2704f689f0uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x9b7e4c87u, 0x342cu, 0x4106u, 0xa19f4f2704f689f0uL), guidOf(0x9b7e4c07u, 0x342cu, 0x4106u, 0xa19f4f2704f689f0uL), guidOf(0xc902b03fu, 0x60a7u, 0x49bau, 0x99362a3ab37a7e33uL), guidOf(0x9b7e4c00u, 0x342cu, 0x4106u, 0xa19f4f2704f689f0uL)), listOf(
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID3D10ShaderResourceView1Impl).GetPrivateData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ID3D10ShaderResourceView1Impl).SetPrivateData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID3D10ShaderResourceView1Impl).SetPrivateDataInterface(a0, a1) } },
                null,
                null,
                null,
            ))
        }
    }
}

private fun abiID3D10StateBlock_3(self: COpaquePointer?): Int = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiID3D10StateBlock_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiID3D10StateBlock_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiID3D10StateBlock_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ID3D10StateBlock(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Capture(): Int = checkHresult(abiID3D10StateBlock_3(ptr))
    fun Apply(): Int = checkHresult(abiID3D10StateBlock_4(ptr))
    fun ReleaseAllDeviceObjects(): Int = checkHresult(abiID3D10StateBlock_5(ptr))
    fun GetDevice(ppDevice: CPointer<*>?): Int = checkHresult(abiID3D10StateBlock_6(ptr, ppDevice))
    fun GetDevice(ppDevice: CValuesRef<*>?): Int = memScoped { GetDevice(ppDevice?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x803425au, 0x57f5u, 0x4dd6u, 0x9465a87570834a08uL)
    }
}

interface ID3D10StateBlockImpl {
    fun Capture(): Int
    fun Apply(): Int
    fun ReleaseAllDeviceObjects(): Int
    fun GetDevice(ppDevice: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x803425au, 0x57f5u, 0x4dd6u, 0x9465a87570834a08uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x803425au, 0x57f5u, 0x4dd6u, 0x9465a87570834a08uL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID3D10StateBlockImpl).Capture() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID3D10StateBlockImpl).Apply() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID3D10StateBlockImpl).ReleaseAllDeviceObjects() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID3D10StateBlockImpl).GetDevice(a0) } },
            ))
        }
    }
}

private fun abiID3D10SwitchToRef_3(self: COpaquePointer?, a0: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiID3D10SwitchToRef_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class ID3D10SwitchToRef(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetUseRef(UseRef: Int): Int = abiID3D10SwitchToRef_3(ptr, UseRef)
    fun GetUseRef(): Int = abiID3D10SwitchToRef_4(ptr)

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9b7e4e02u, 0x342cu, 0x4106u, 0xa19f4f2704f689f0uL)
    }
}

interface ID3D10SwitchToRefImpl {
    fun SetUseRef(UseRef: Int): Int
    fun GetUseRef(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9b7e4e02u, 0x342cu, 0x4106u, 0xa19f4f2704f689f0uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x9b7e4e02u, 0x342cu, 0x4106u, 0xa19f4f2704f689f0uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ID3D10SwitchToRefImpl).SetUseRef(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID3D10SwitchToRefImpl).GetUseRef() } },
            ))
        }
    }
}

private fun abiID3D10Texture1D_10(self: COpaquePointer?, a0: UInt, a1: Int, a2: UInt, a3: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1, a2.toInt(), address(a3))

private fun abiID3D10Texture1D_11(self: COpaquePointer?, a0: UInt): Unit = method(self, 11).toCPointer<CFunction<(Long, Int) -> Unit>>()!!(address(self), a0.toInt())

private fun abiID3D10Texture1D_12(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 12).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

open class ID3D10Texture1D(ptr: COpaquePointer) : ID3D10Resource(ptr) {
    fun Map(Subresource: UInt, MapType: Int, MapFlags: UInt, ppData: CPointer<*>?): Int = checkHresult(abiID3D10Texture1D_10(ptr, Subresource, MapType, MapFlags, ppData))
    fun Map(Subresource: UInt, MapType: Int, MapFlags: UInt, ppData: CValuesRef<*>?): Int = memScoped { Map(Subresource, MapType, MapFlags, ppData?.getPointer(this)) }
    fun Unmap(Subresource: UInt): Unit = abiID3D10Texture1D_11(ptr, Subresource)
    fun GetDesc(pDesc: CPointer<*>?): Unit = abiID3D10Texture1D_12(ptr, pDesc)
    fun GetDesc(pDesc: CValuesRef<*>?): Unit = memScoped { GetDesc(pDesc?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9b7e4c03u, 0x342cu, 0x4106u, 0xa19f4f2704f689f0uL)
    }
}

interface ID3D10Texture1DImpl : ID3D10ResourceImpl {
    fun Map(Subresource: UInt, MapType: Int, MapFlags: UInt, ppData: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9b7e4c03u, 0x342cu, 0x4106u, 0xa19f4f2704f689f0uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x9b7e4c03u, 0x342cu, 0x4106u, 0xa19f4f2704f689f0uL), guidOf(0x9b7e4c01u, 0x342cu, 0x4106u, 0xa19f4f2704f689f0uL), guidOf(0x9b7e4c00u, 0x342cu, 0x4106u, 0xa19f4f2704f689f0uL)), listOf(
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID3D10Texture1DImpl).GetPrivateData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ID3D10Texture1DImpl).SetPrivateData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID3D10Texture1DImpl).SetPrivateDataInterface(a0, a1) } },
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: Int, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as ID3D10Texture1DImpl).Map(a0, a1, a2, a3) } },
                null,
                null,
            ))
        }
    }
}

private fun abiID3D10Texture2D_10(self: COpaquePointer?, a0: UInt, a1: Int, a2: UInt, a3: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1, a2.toInt(), address(a3))

private fun abiID3D10Texture2D_11(self: COpaquePointer?, a0: UInt): Unit = method(self, 11).toCPointer<CFunction<(Long, Int) -> Unit>>()!!(address(self), a0.toInt())

private fun abiID3D10Texture2D_12(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 12).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

open class ID3D10Texture2D(ptr: COpaquePointer) : ID3D10Resource(ptr) {
    fun Map(Subresource: UInt, MapType: Int, MapFlags: UInt, pMappedTex2D: CPointer<*>?): Int = checkHresult(abiID3D10Texture2D_10(ptr, Subresource, MapType, MapFlags, pMappedTex2D))
    fun Map(Subresource: UInt, MapType: Int, MapFlags: UInt, pMappedTex2D: CValuesRef<*>?): Int = memScoped { Map(Subresource, MapType, MapFlags, pMappedTex2D?.getPointer(this)) }
    fun Unmap(Subresource: UInt): Unit = abiID3D10Texture2D_11(ptr, Subresource)
    fun GetDesc(pDesc: CPointer<*>?): Unit = abiID3D10Texture2D_12(ptr, pDesc)
    fun GetDesc(pDesc: CValuesRef<*>?): Unit = memScoped { GetDesc(pDesc?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9b7e4c04u, 0x342cu, 0x4106u, 0xa19f4f2704f689f0uL)
    }
}

interface ID3D10Texture2DImpl : ID3D10ResourceImpl {
    fun Map(Subresource: UInt, MapType: Int, MapFlags: UInt, pMappedTex2D: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9b7e4c04u, 0x342cu, 0x4106u, 0xa19f4f2704f689f0uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x9b7e4c04u, 0x342cu, 0x4106u, 0xa19f4f2704f689f0uL), guidOf(0x9b7e4c01u, 0x342cu, 0x4106u, 0xa19f4f2704f689f0uL), guidOf(0x9b7e4c00u, 0x342cu, 0x4106u, 0xa19f4f2704f689f0uL)), listOf(
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID3D10Texture2DImpl).GetPrivateData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ID3D10Texture2DImpl).SetPrivateData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID3D10Texture2DImpl).SetPrivateDataInterface(a0, a1) } },
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: Int, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as ID3D10Texture2DImpl).Map(a0, a1, a2, a3) } },
                null,
                null,
            ))
        }
    }
}

private fun abiID3D10Texture3D_10(self: COpaquePointer?, a0: UInt, a1: Int, a2: UInt, a3: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1, a2.toInt(), address(a3))

private fun abiID3D10Texture3D_11(self: COpaquePointer?, a0: UInt): Unit = method(self, 11).toCPointer<CFunction<(Long, Int) -> Unit>>()!!(address(self), a0.toInt())

private fun abiID3D10Texture3D_12(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 12).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

open class ID3D10Texture3D(ptr: COpaquePointer) : ID3D10Resource(ptr) {
    fun Map(Subresource: UInt, MapType: Int, MapFlags: UInt, pMappedTex3D: CPointer<*>?): Int = checkHresult(abiID3D10Texture3D_10(ptr, Subresource, MapType, MapFlags, pMappedTex3D))
    fun Map(Subresource: UInt, MapType: Int, MapFlags: UInt, pMappedTex3D: CValuesRef<*>?): Int = memScoped { Map(Subresource, MapType, MapFlags, pMappedTex3D?.getPointer(this)) }
    fun Unmap(Subresource: UInt): Unit = abiID3D10Texture3D_11(ptr, Subresource)
    fun GetDesc(pDesc: CPointer<*>?): Unit = abiID3D10Texture3D_12(ptr, pDesc)
    fun GetDesc(pDesc: CValuesRef<*>?): Unit = memScoped { GetDesc(pDesc?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9b7e4c05u, 0x342cu, 0x4106u, 0xa19f4f2704f689f0uL)
    }
}

interface ID3D10Texture3DImpl : ID3D10ResourceImpl {
    fun Map(Subresource: UInt, MapType: Int, MapFlags: UInt, pMappedTex3D: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9b7e4c05u, 0x342cu, 0x4106u, 0xa19f4f2704f689f0uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x9b7e4c05u, 0x342cu, 0x4106u, 0xa19f4f2704f689f0uL), guidOf(0x9b7e4c01u, 0x342cu, 0x4106u, 0xa19f4f2704f689f0uL), guidOf(0x9b7e4c00u, 0x342cu, 0x4106u, 0xa19f4f2704f689f0uL)), listOf(
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID3D10Texture3DImpl).GetPrivateData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ID3D10Texture3DImpl).SetPrivateData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID3D10Texture3DImpl).SetPrivateDataInterface(a0, a1) } },
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: Int, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as ID3D10Texture3DImpl).Map(a0, a1, a2, a3) } },
                null,
                null,
            ))
        }
    }
}

open class ID3D10VertexShader(ptr: COpaquePointer) : ID3D10DeviceChild(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9b7e4c0au, 0x342cu, 0x4106u, 0xa19f4f2704f689f0uL)
    }
}

interface ID3D10VertexShaderImpl : ID3D10DeviceChildImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9b7e4c0au, 0x342cu, 0x4106u, 0xa19f4f2704f689f0uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x9b7e4c0au, 0x342cu, 0x4106u, 0xa19f4f2704f689f0uL), guidOf(0x9b7e4c00u, 0x342cu, 0x4106u, 0xa19f4f2704f689f0uL)), listOf(
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID3D10VertexShaderImpl).GetPrivateData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ID3D10VertexShaderImpl).SetPrivateData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID3D10VertexShaderImpl).SetPrivateDataInterface(a0, a1) } },
            ))
        }
    }
}

private fun abiID3D10View_7(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 7).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

open class ID3D10View(ptr: COpaquePointer) : ID3D10DeviceChild(ptr) {
    fun GetResource(ppResource: CPointer<*>?): Unit = abiID3D10View_7(ptr, ppResource)
    fun GetResource(ppResource: CValuesRef<*>?): Unit = memScoped { GetResource(ppResource?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc902b03fu, 0x60a7u, 0x49bau, 0x99362a3ab37a7e33uL)
    }
}

interface ID3D10ViewImpl : ID3D10DeviceChildImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc902b03fu, 0x60a7u, 0x49bau, 0x99362a3ab37a7e33uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc902b03fu, 0x60a7u, 0x49bau, 0x99362a3ab37a7e33uL), guidOf(0x9b7e4c00u, 0x342cu, 0x4106u, 0xa19f4f2704f689f0uL)), listOf(
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID3D10ViewImpl).GetPrivateData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ID3D10ViewImpl).SetPrivateData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID3D10ViewImpl).SetPrivateDataInterface(a0, a1) } },
                null,
            ))
        }
    }
}

