@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.graphics.direct3d

import kotlinx.cinterop.*
import windows.runtime.*

const val D3D_FL9_1_REQ_TEXTURE1D_U_DIMENSION: UInt = 0x800u

const val D3D_FL9_3_REQ_TEXTURE1D_U_DIMENSION: UInt = 0x1000u

const val D3D_FL9_1_REQ_TEXTURE2D_U_OR_V_DIMENSION: UInt = 0x800u

const val D3D_FL9_3_REQ_TEXTURE2D_U_OR_V_DIMENSION: UInt = 0x1000u

const val D3D_FL9_1_REQ_TEXTURECUBE_DIMENSION: UInt = 0x200u

const val D3D_FL9_3_REQ_TEXTURECUBE_DIMENSION: UInt = 0x1000u

const val D3D_FL9_1_REQ_TEXTURE3D_U_V_OR_W_DIMENSION: UInt = 0x100u

const val D3D_FL9_1_DEFAULT_MAX_ANISOTROPY: UInt = 0x2u

const val D3D_FL9_1_IA_PRIMITIVE_MAX_COUNT: UInt = 0xffffu

const val D3D_FL9_2_IA_PRIMITIVE_MAX_COUNT: UInt = 0xfffffu

const val D3D_FL9_1_SIMULTANEOUS_RENDER_TARGET_COUNT: UInt = 0x1u

const val D3D_FL9_3_SIMULTANEOUS_RENDER_TARGET_COUNT: UInt = 0x4u

const val D3D_FL9_1_MAX_TEXTURE_REPEAT: UInt = 0x80u

const val D3D_FL9_2_MAX_TEXTURE_REPEAT: UInt = 0x800u

const val D3D_FL9_3_MAX_TEXTURE_REPEAT: UInt = 0x2000u

const val D3D_SHADER_FEATURE_DOUBLES: UInt = 0x1u

const val D3D_SHADER_FEATURE_COMPUTE_SHADERS_PLUS_RAW_AND_STRUCTURED_BUFFERS_VIA_SHADER_4_X: UInt = 0x2u

const val D3D_SHADER_FEATURE_UAVS_AT_EVERY_STAGE: UInt = 0x4u

const val D3D_SHADER_FEATURE_64_UAVS: UInt = 0x8u

const val D3D_SHADER_FEATURE_MINIMUM_PRECISION: UInt = 0x10u

const val D3D_SHADER_FEATURE_11_1_DOUBLE_EXTENSIONS: UInt = 0x20u

const val D3D_SHADER_FEATURE_11_1_SHADER_EXTENSIONS: UInt = 0x40u

const val D3D_SHADER_FEATURE_LEVEL_9_COMPARISON_FILTERING: UInt = 0x80u

const val D3D_SHADER_FEATURE_TILED_RESOURCES: UInt = 0x100u

const val D3D_SHADER_FEATURE_STENCIL_REF: UInt = 0x200u

const val D3D_SHADER_FEATURE_INNER_COVERAGE: UInt = 0x400u

const val D3D_SHADER_FEATURE_TYPED_UAV_LOAD_ADDITIONAL_FORMATS: UInt = 0x800u

const val D3D_SHADER_FEATURE_ROVS: UInt = 0x1000u

const val D3D_SHADER_FEATURE_VIEWPORT_AND_RT_ARRAY_INDEX_FROM_ANY_SHADER_FEEDING_RASTERIZER: UInt = 0x2000u

const val D3D_SHADER_FEATURE_WAVE_OPS: UInt = 0x4000u

const val D3D_SHADER_FEATURE_INT64_OPS: UInt = 0x8000u

const val D3D_SHADER_FEATURE_VIEW_ID: UInt = 0x10000u

const val D3D_SHADER_FEATURE_BARYCENTRICS: UInt = 0x20000u

const val D3D_SHADER_FEATURE_NATIVE_16BIT_OPS: UInt = 0x40000u

const val D3D_SHADER_FEATURE_SHADING_RATE: UInt = 0x80000u

const val D3D_SHADER_FEATURE_RAYTRACING_TIER_1_1: UInt = 0x100000u

const val D3D_SHADER_FEATURE_SAMPLER_FEEDBACK: UInt = 0x200000u

const val D3D_SHADER_FEATURE_ATOMIC_INT64_ON_TYPED_RESOURCE: UInt = 0x400000u

const val D3D_SHADER_FEATURE_ATOMIC_INT64_ON_GROUP_SHARED: UInt = 0x800000u

const val D3D_SHADER_FEATURE_DERIVATIVES_IN_MESH_AND_AMPLIFICATION_SHADERS: UInt = 0x1000000u

const val D3D_SHADER_FEATURE_RESOURCE_DESCRIPTOR_HEAP_INDEXING: UInt = 0x2000000u

const val D3D_SHADER_FEATURE_SAMPLER_DESCRIPTOR_HEAP_INDEXING: UInt = 0x4000000u

const val D3D_SHADER_FEATURE_WAVE_MMA: UInt = 0x8000000u

const val D3D_SHADER_FEATURE_ATOMIC_INT64_ON_DESCRIPTOR_HEAP_RESOURCE: UInt = 0x10000000u

const val D3D_SHADER_FEATURE_ADVANCED_TEXTURE_OPS: UInt = 0x20000000u

const val D3D_SHADER_FEATURE_WRITEABLE_MSAA_TEXTURES: UInt = 0x40000000u

const val D3D_SHADER_FEATURE_SAMPLE_CMP_GRADIENT_OR_BIAS: UInt = 0x80000000u

val WKPDID_D3DDebugObjectName: CValue<GUID> get() = guidOf(0x429b8c22u, 0x9188u, 0x4b0cu, 0x8742acb0bf85c200uL)

val WKPDID_D3DDebugObjectNameW: CValue<GUID> get() = guidOf(0x4cca5fd8u, 0x921fu, 0x42c8u, 0x856670caf2a9b741uL)

val WKPDID_CommentStringW: CValue<GUID> get() = guidOf(0xd0149dc0u, 0x90e8u, 0x4ec8u, 0x8144e900ad266bb2uL)

val WKPDID_D3D12UniqueObjectId: CValue<GUID> get() = guidOf(0x1b39de15u, 0xec04u, 0x4baeu, 0xba4d8cef79fc04c1uL)

const val D3D_COMPONENT_MASK_X: UInt = 0x1u

const val D3D_COMPONENT_MASK_Y: UInt = 0x2u

const val D3D_COMPONENT_MASK_Z: UInt = 0x4u

const val D3D_COMPONENT_MASK_W: UInt = 0x8u

val D3D_TEXTURE_LAYOUT_ROW_MAJOR: CValue<GUID> get() = guidOf(0xb5dc234fu, 0x72bbu, 0x4becu, 0x97058cf258df6b6cuL)

val D3D_TEXTURE_LAYOUT_64KB_STANDARD_SWIZZLE: CValue<GUID> get() = guidOf(0x4c0f29e3u, 0x3f5fu, 0x4d35u, 0x84c9bc0983b62c28uL)

val CLSID_D3DShaderCacheInstallerFactory: CValue<GUID> get() = guidOf(0x16195a0bu, 0x607cu, 0x41f1u, 0xbf03c7694d60a8d4uL)

class D3DMATRIX(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 4)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(64, 4)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(64, 4)

            var _11: Float
                get() = memberAt<FloatVar>(0L).value
                set(value) {
                    memberAt<FloatVar>(0L).value = value
                }
            var _12: Float
                get() = memberAt<FloatVar>(4L).value
                set(value) {
                    memberAt<FloatVar>(4L).value = value
                }
            var _13: Float
                get() = memberAt<FloatVar>(8L).value
                set(value) {
                    memberAt<FloatVar>(8L).value = value
                }
            var _14: Float
                get() = memberAt<FloatVar>(12L).value
                set(value) {
                    memberAt<FloatVar>(12L).value = value
                }
            var _21: Float
                get() = memberAt<FloatVar>(16L).value
                set(value) {
                    memberAt<FloatVar>(16L).value = value
                }
            var _22: Float
                get() = memberAt<FloatVar>(20L).value
                set(value) {
                    memberAt<FloatVar>(20L).value = value
                }
            var _23: Float
                get() = memberAt<FloatVar>(24L).value
                set(value) {
                    memberAt<FloatVar>(24L).value = value
                }
            var _24: Float
                get() = memberAt<FloatVar>(28L).value
                set(value) {
                    memberAt<FloatVar>(28L).value = value
                }
            var _31: Float
                get() = memberAt<FloatVar>(32L).value
                set(value) {
                    memberAt<FloatVar>(32L).value = value
                }
            var _32: Float
                get() = memberAt<FloatVar>(36L).value
                set(value) {
                    memberAt<FloatVar>(36L).value = value
                }
            var _33: Float
                get() = memberAt<FloatVar>(40L).value
                set(value) {
                    memberAt<FloatVar>(40L).value = value
                }
            var _34: Float
                get() = memberAt<FloatVar>(44L).value
                set(value) {
                    memberAt<FloatVar>(44L).value = value
                }
            var _41: Float
                get() = memberAt<FloatVar>(48L).value
                set(value) {
                    memberAt<FloatVar>(48L).value = value
                }
            var _42: Float
                get() = memberAt<FloatVar>(52L).value
                set(value) {
                    memberAt<FloatVar>(52L).value = value
                }
            var _43: Float
                get() = memberAt<FloatVar>(56L).value
                set(value) {
                    memberAt<FloatVar>(56L).value = value
                }
            var _44: Float
                get() = memberAt<FloatVar>(60L).value
                set(value) {
                    memberAt<FloatVar>(60L).value = value
                }
        }

        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
        val m: CPointer<FloatVar> get() = arrayMemberAt(0L)
    }

    val Anonymous: _Anonymous_e__Union get() = memberAt(0L)
}

class D3DVECTOR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var x: Float
        get() = memberAt<FloatVar>(0L).value
        set(value) {
            memberAt<FloatVar>(0L).value = value
        }
    var y: Float
        get() = memberAt<FloatVar>(4L).value
        set(value) {
            memberAt<FloatVar>(4L).value = value
        }
    var z: Float
        get() = memberAt<FloatVar>(8L).value
        set(value) {
            memberAt<FloatVar>(8L).value = value
        }
}

typealias D3D_CBUFFER_TYPE = Int

const val D3D_CT_CBUFFER: Int = 0

const val D3D_CT_TBUFFER: Int = 1

const val D3D_CT_INTERFACE_POINTERS: Int = 2

const val D3D_CT_RESOURCE_BIND_INFO: Int = 3

const val D3D10_CT_CBUFFER: Int = 0

const val D3D10_CT_TBUFFER: Int = 1

const val D3D11_CT_CBUFFER: Int = 0

const val D3D11_CT_TBUFFER: Int = 1

const val D3D11_CT_INTERFACE_POINTERS: Int = 2

const val D3D11_CT_RESOURCE_BIND_INFO: Int = 3

typealias D3D_DRIVER_TYPE = Int

const val D3D_DRIVER_TYPE_UNKNOWN: Int = 0

const val D3D_DRIVER_TYPE_HARDWARE: Int = 1

const val D3D_DRIVER_TYPE_REFERENCE: Int = 2

const val D3D_DRIVER_TYPE_NULL: Int = 3

const val D3D_DRIVER_TYPE_SOFTWARE: Int = 4

const val D3D_DRIVER_TYPE_WARP: Int = 5

typealias D3D_FEATURE_LEVEL = Int

const val D3D_FEATURE_LEVEL_1_0_GENERIC: Int = 256

const val D3D_FEATURE_LEVEL_1_0_CORE: Int = 4096

const val D3D_FEATURE_LEVEL_9_1: Int = 37120

const val D3D_FEATURE_LEVEL_9_2: Int = 37376

const val D3D_FEATURE_LEVEL_9_3: Int = 37632

const val D3D_FEATURE_LEVEL_10_0: Int = 40960

const val D3D_FEATURE_LEVEL_10_1: Int = 41216

const val D3D_FEATURE_LEVEL_11_0: Int = 45056

const val D3D_FEATURE_LEVEL_11_1: Int = 45312

const val D3D_FEATURE_LEVEL_12_0: Int = 49152

const val D3D_FEATURE_LEVEL_12_1: Int = 49408

const val D3D_FEATURE_LEVEL_12_2: Int = 49664

typealias D3D_FORMAT_COMPONENT_INTERPRETATION = Int

const val D3DFCI_TYPELESS: Int = 0

const val D3DFCI_FLOAT: Int = -4

const val D3DFCI_SNORM: Int = -3

const val D3DFCI_UNORM: Int = -2

const val D3DFCI_SINT: Int = -1

const val D3DFCI_UINT: Int = 1

const val D3DFCI_UNORM_SRGB: Int = 2

const val D3DFCI_BIASED_FIXED_2_8: Int = 3

typealias D3D_FORMAT_COMPONENT_NAME = Int

const val D3DFCN_R: Int = -4

const val D3DFCN_G: Int = -3

const val D3DFCN_B: Int = -2

const val D3DFCN_A: Int = -1

const val D3DFCN_D: Int = 0

const val D3DFCN_S: Int = 1

const val D3DFCN_X: Int = 2

typealias D3D_FORMAT_LAYOUT = Int

const val D3DFL_STANDARD: Int = 0

const val D3DFL_CUSTOM: Int = -1

typealias D3D_FORMAT_TYPE_LEVEL = Int

const val D3DFTL_NO_TYPE: Int = 0

const val D3DFTL_PARTIAL_TYPE: Int = -2

const val D3DFTL_FULL_TYPE: Int = -1

typealias D3D_INCLUDE_TYPE = Int

const val D3D_INCLUDE_LOCAL: Int = 0

const val D3D_INCLUDE_SYSTEM: Int = 1

const val D3D10_INCLUDE_LOCAL: Int = 0

const val D3D10_INCLUDE_SYSTEM: Int = 1

typealias D3D_INTERPOLATION_MODE = Int

const val D3D_INTERPOLATION_UNDEFINED: Int = 0

const val D3D_INTERPOLATION_CONSTANT: Int = 1

const val D3D_INTERPOLATION_LINEAR: Int = 2

const val D3D_INTERPOLATION_LINEAR_CENTROID: Int = 3

const val D3D_INTERPOLATION_LINEAR_NOPERSPECTIVE: Int = 4

const val D3D_INTERPOLATION_LINEAR_NOPERSPECTIVE_CENTROID: Int = 5

const val D3D_INTERPOLATION_LINEAR_SAMPLE: Int = 6

const val D3D_INTERPOLATION_LINEAR_NOPERSPECTIVE_SAMPLE: Int = 7

typealias D3D_MIN_PRECISION = Int

const val D3D_MIN_PRECISION_DEFAULT: Int = 0

const val D3D_MIN_PRECISION_FLOAT_16: Int = 1

const val D3D_MIN_PRECISION_FLOAT_2_8: Int = 2

const val D3D_MIN_PRECISION_RESERVED: Int = 3

const val D3D_MIN_PRECISION_SINT_16: Int = 4

const val D3D_MIN_PRECISION_UINT_16: Int = 5

const val D3D_MIN_PRECISION_ANY_16: Int = 240

const val D3D_MIN_PRECISION_ANY_10: Int = 241

typealias D3D_NAME = Int

const val D3D_NAME_UNDEFINED: Int = 0

const val D3D_NAME_POSITION: Int = 1

const val D3D_NAME_CLIP_DISTANCE: Int = 2

const val D3D_NAME_CULL_DISTANCE: Int = 3

const val D3D_NAME_RENDER_TARGET_ARRAY_INDEX: Int = 4

const val D3D_NAME_VIEWPORT_ARRAY_INDEX: Int = 5

const val D3D_NAME_VERTEX_ID: Int = 6

const val D3D_NAME_PRIMITIVE_ID: Int = 7

const val D3D_NAME_INSTANCE_ID: Int = 8

const val D3D_NAME_IS_FRONT_FACE: Int = 9

const val D3D_NAME_SAMPLE_INDEX: Int = 10

const val D3D_NAME_FINAL_QUAD_EDGE_TESSFACTOR: Int = 11

const val D3D_NAME_FINAL_QUAD_INSIDE_TESSFACTOR: Int = 12

const val D3D_NAME_FINAL_TRI_EDGE_TESSFACTOR: Int = 13

const val D3D_NAME_FINAL_TRI_INSIDE_TESSFACTOR: Int = 14

const val D3D_NAME_FINAL_LINE_DETAIL_TESSFACTOR: Int = 15

const val D3D_NAME_FINAL_LINE_DENSITY_TESSFACTOR: Int = 16

const val D3D_NAME_BARYCENTRICS: Int = 23

const val D3D_NAME_SHADINGRATE: Int = 24

const val D3D_NAME_CULLPRIMITIVE: Int = 25

const val D3D_NAME_TARGET: Int = 64

const val D3D_NAME_DEPTH: Int = 65

const val D3D_NAME_COVERAGE: Int = 66

const val D3D_NAME_DEPTH_GREATER_EQUAL: Int = 67

const val D3D_NAME_DEPTH_LESS_EQUAL: Int = 68

const val D3D_NAME_STENCIL_REF: Int = 69

const val D3D_NAME_INNER_COVERAGE: Int = 70

const val D3D10_NAME_UNDEFINED: Int = 0

const val D3D10_NAME_POSITION: Int = 1

const val D3D10_NAME_CLIP_DISTANCE: Int = 2

const val D3D10_NAME_CULL_DISTANCE: Int = 3

const val D3D10_NAME_RENDER_TARGET_ARRAY_INDEX: Int = 4

const val D3D10_NAME_VIEWPORT_ARRAY_INDEX: Int = 5

const val D3D10_NAME_VERTEX_ID: Int = 6

const val D3D10_NAME_PRIMITIVE_ID: Int = 7

const val D3D10_NAME_INSTANCE_ID: Int = 8

const val D3D10_NAME_IS_FRONT_FACE: Int = 9

const val D3D10_NAME_SAMPLE_INDEX: Int = 10

const val D3D10_NAME_TARGET: Int = 64

const val D3D10_NAME_DEPTH: Int = 65

const val D3D10_NAME_COVERAGE: Int = 66

const val D3D11_NAME_FINAL_QUAD_EDGE_TESSFACTOR: Int = 11

const val D3D11_NAME_FINAL_QUAD_INSIDE_TESSFACTOR: Int = 12

const val D3D11_NAME_FINAL_TRI_EDGE_TESSFACTOR: Int = 13

const val D3D11_NAME_FINAL_TRI_INSIDE_TESSFACTOR: Int = 14

const val D3D11_NAME_FINAL_LINE_DETAIL_TESSFACTOR: Int = 15

const val D3D11_NAME_FINAL_LINE_DENSITY_TESSFACTOR: Int = 16

const val D3D11_NAME_DEPTH_GREATER_EQUAL: Int = 67

const val D3D11_NAME_DEPTH_LESS_EQUAL: Int = 68

const val D3D11_NAME_STENCIL_REF: Int = 69

const val D3D11_NAME_INNER_COVERAGE: Int = 70

const val D3D12_NAME_BARYCENTRICS: Int = 23

const val D3D12_NAME_SHADINGRATE: Int = 24

const val D3D12_NAME_CULLPRIMITIVE: Int = 25

typealias D3D_PARAMETER_FLAGS = Int

const val D3D_PF_NONE: Int = 0

const val D3D_PF_IN: Int = 1

const val D3D_PF_OUT: Int = 2

typealias D3D_PRIMITIVE = Int

const val D3D_PRIMITIVE_UNDEFINED: Int = 0

const val D3D_PRIMITIVE_POINT: Int = 1

const val D3D_PRIMITIVE_LINE: Int = 2

const val D3D_PRIMITIVE_TRIANGLE: Int = 3

const val D3D_PRIMITIVE_LINE_ADJ: Int = 6

const val D3D_PRIMITIVE_TRIANGLE_ADJ: Int = 7

const val D3D_PRIMITIVE_1_CONTROL_POINT_PATCH: Int = 8

const val D3D_PRIMITIVE_2_CONTROL_POINT_PATCH: Int = 9

const val D3D_PRIMITIVE_3_CONTROL_POINT_PATCH: Int = 10

const val D3D_PRIMITIVE_4_CONTROL_POINT_PATCH: Int = 11

const val D3D_PRIMITIVE_5_CONTROL_POINT_PATCH: Int = 12

const val D3D_PRIMITIVE_6_CONTROL_POINT_PATCH: Int = 13

const val D3D_PRIMITIVE_7_CONTROL_POINT_PATCH: Int = 14

const val D3D_PRIMITIVE_8_CONTROL_POINT_PATCH: Int = 15

const val D3D_PRIMITIVE_9_CONTROL_POINT_PATCH: Int = 16

const val D3D_PRIMITIVE_10_CONTROL_POINT_PATCH: Int = 17

const val D3D_PRIMITIVE_11_CONTROL_POINT_PATCH: Int = 18

const val D3D_PRIMITIVE_12_CONTROL_POINT_PATCH: Int = 19

const val D3D_PRIMITIVE_13_CONTROL_POINT_PATCH: Int = 20

const val D3D_PRIMITIVE_14_CONTROL_POINT_PATCH: Int = 21

const val D3D_PRIMITIVE_15_CONTROL_POINT_PATCH: Int = 22

const val D3D_PRIMITIVE_16_CONTROL_POINT_PATCH: Int = 23

const val D3D_PRIMITIVE_17_CONTROL_POINT_PATCH: Int = 24

const val D3D_PRIMITIVE_18_CONTROL_POINT_PATCH: Int = 25

const val D3D_PRIMITIVE_19_CONTROL_POINT_PATCH: Int = 26

const val D3D_PRIMITIVE_20_CONTROL_POINT_PATCH: Int = 27

const val D3D_PRIMITIVE_21_CONTROL_POINT_PATCH: Int = 28

const val D3D_PRIMITIVE_22_CONTROL_POINT_PATCH: Int = 29

const val D3D_PRIMITIVE_23_CONTROL_POINT_PATCH: Int = 30

const val D3D_PRIMITIVE_24_CONTROL_POINT_PATCH: Int = 31

const val D3D_PRIMITIVE_25_CONTROL_POINT_PATCH: Int = 32

const val D3D_PRIMITIVE_26_CONTROL_POINT_PATCH: Int = 33

const val D3D_PRIMITIVE_27_CONTROL_POINT_PATCH: Int = 34

const val D3D_PRIMITIVE_28_CONTROL_POINT_PATCH: Int = 35

const val D3D_PRIMITIVE_29_CONTROL_POINT_PATCH: Int = 36

const val D3D_PRIMITIVE_30_CONTROL_POINT_PATCH: Int = 37

const val D3D_PRIMITIVE_31_CONTROL_POINT_PATCH: Int = 38

const val D3D_PRIMITIVE_32_CONTROL_POINT_PATCH: Int = 39

const val D3D10_PRIMITIVE_UNDEFINED: Int = 0

const val D3D10_PRIMITIVE_POINT: Int = 1

const val D3D10_PRIMITIVE_LINE: Int = 2

const val D3D10_PRIMITIVE_TRIANGLE: Int = 3

const val D3D10_PRIMITIVE_LINE_ADJ: Int = 6

const val D3D10_PRIMITIVE_TRIANGLE_ADJ: Int = 7

const val D3D11_PRIMITIVE_UNDEFINED: Int = 0

const val D3D11_PRIMITIVE_POINT: Int = 1

const val D3D11_PRIMITIVE_LINE: Int = 2

const val D3D11_PRIMITIVE_TRIANGLE: Int = 3

const val D3D11_PRIMITIVE_LINE_ADJ: Int = 6

const val D3D11_PRIMITIVE_TRIANGLE_ADJ: Int = 7

const val D3D11_PRIMITIVE_1_CONTROL_POINT_PATCH: Int = 8

const val D3D11_PRIMITIVE_2_CONTROL_POINT_PATCH: Int = 9

const val D3D11_PRIMITIVE_3_CONTROL_POINT_PATCH: Int = 10

const val D3D11_PRIMITIVE_4_CONTROL_POINT_PATCH: Int = 11

const val D3D11_PRIMITIVE_5_CONTROL_POINT_PATCH: Int = 12

const val D3D11_PRIMITIVE_6_CONTROL_POINT_PATCH: Int = 13

const val D3D11_PRIMITIVE_7_CONTROL_POINT_PATCH: Int = 14

const val D3D11_PRIMITIVE_8_CONTROL_POINT_PATCH: Int = 15

const val D3D11_PRIMITIVE_9_CONTROL_POINT_PATCH: Int = 16

const val D3D11_PRIMITIVE_10_CONTROL_POINT_PATCH: Int = 17

const val D3D11_PRIMITIVE_11_CONTROL_POINT_PATCH: Int = 18

const val D3D11_PRIMITIVE_12_CONTROL_POINT_PATCH: Int = 19

const val D3D11_PRIMITIVE_13_CONTROL_POINT_PATCH: Int = 20

const val D3D11_PRIMITIVE_14_CONTROL_POINT_PATCH: Int = 21

const val D3D11_PRIMITIVE_15_CONTROL_POINT_PATCH: Int = 22

const val D3D11_PRIMITIVE_16_CONTROL_POINT_PATCH: Int = 23

const val D3D11_PRIMITIVE_17_CONTROL_POINT_PATCH: Int = 24

const val D3D11_PRIMITIVE_18_CONTROL_POINT_PATCH: Int = 25

const val D3D11_PRIMITIVE_19_CONTROL_POINT_PATCH: Int = 26

const val D3D11_PRIMITIVE_20_CONTROL_POINT_PATCH: Int = 27

const val D3D11_PRIMITIVE_21_CONTROL_POINT_PATCH: Int = 28

const val D3D11_PRIMITIVE_22_CONTROL_POINT_PATCH: Int = 29

const val D3D11_PRIMITIVE_23_CONTROL_POINT_PATCH: Int = 30

const val D3D11_PRIMITIVE_24_CONTROL_POINT_PATCH: Int = 31

const val D3D11_PRIMITIVE_25_CONTROL_POINT_PATCH: Int = 32

const val D3D11_PRIMITIVE_26_CONTROL_POINT_PATCH: Int = 33

const val D3D11_PRIMITIVE_27_CONTROL_POINT_PATCH: Int = 34

const val D3D11_PRIMITIVE_28_CONTROL_POINT_PATCH: Int = 35

const val D3D11_PRIMITIVE_29_CONTROL_POINT_PATCH: Int = 36

const val D3D11_PRIMITIVE_30_CONTROL_POINT_PATCH: Int = 37

const val D3D11_PRIMITIVE_31_CONTROL_POINT_PATCH: Int = 38

const val D3D11_PRIMITIVE_32_CONTROL_POINT_PATCH: Int = 39

typealias D3D_PRIMITIVE_TOPOLOGY = Int

const val D3D_PRIMITIVE_TOPOLOGY_UNDEFINED: Int = 0

const val D3D_PRIMITIVE_TOPOLOGY_POINTLIST: Int = 1

const val D3D_PRIMITIVE_TOPOLOGY_LINELIST: Int = 2

const val D3D_PRIMITIVE_TOPOLOGY_LINESTRIP: Int = 3

const val D3D_PRIMITIVE_TOPOLOGY_TRIANGLELIST: Int = 4

const val D3D_PRIMITIVE_TOPOLOGY_TRIANGLESTRIP: Int = 5

const val D3D_PRIMITIVE_TOPOLOGY_TRIANGLEFAN: Int = 6

const val D3D_PRIMITIVE_TOPOLOGY_LINELIST_ADJ: Int = 10

const val D3D_PRIMITIVE_TOPOLOGY_LINESTRIP_ADJ: Int = 11

const val D3D_PRIMITIVE_TOPOLOGY_TRIANGLELIST_ADJ: Int = 12

const val D3D_PRIMITIVE_TOPOLOGY_TRIANGLESTRIP_ADJ: Int = 13

const val D3D_PRIMITIVE_TOPOLOGY_1_CONTROL_POINT_PATCHLIST: Int = 33

const val D3D_PRIMITIVE_TOPOLOGY_2_CONTROL_POINT_PATCHLIST: Int = 34

const val D3D_PRIMITIVE_TOPOLOGY_3_CONTROL_POINT_PATCHLIST: Int = 35

const val D3D_PRIMITIVE_TOPOLOGY_4_CONTROL_POINT_PATCHLIST: Int = 36

const val D3D_PRIMITIVE_TOPOLOGY_5_CONTROL_POINT_PATCHLIST: Int = 37

const val D3D_PRIMITIVE_TOPOLOGY_6_CONTROL_POINT_PATCHLIST: Int = 38

const val D3D_PRIMITIVE_TOPOLOGY_7_CONTROL_POINT_PATCHLIST: Int = 39

const val D3D_PRIMITIVE_TOPOLOGY_8_CONTROL_POINT_PATCHLIST: Int = 40

const val D3D_PRIMITIVE_TOPOLOGY_9_CONTROL_POINT_PATCHLIST: Int = 41

const val D3D_PRIMITIVE_TOPOLOGY_10_CONTROL_POINT_PATCHLIST: Int = 42

const val D3D_PRIMITIVE_TOPOLOGY_11_CONTROL_POINT_PATCHLIST: Int = 43

const val D3D_PRIMITIVE_TOPOLOGY_12_CONTROL_POINT_PATCHLIST: Int = 44

const val D3D_PRIMITIVE_TOPOLOGY_13_CONTROL_POINT_PATCHLIST: Int = 45

const val D3D_PRIMITIVE_TOPOLOGY_14_CONTROL_POINT_PATCHLIST: Int = 46

const val D3D_PRIMITIVE_TOPOLOGY_15_CONTROL_POINT_PATCHLIST: Int = 47

const val D3D_PRIMITIVE_TOPOLOGY_16_CONTROL_POINT_PATCHLIST: Int = 48

const val D3D_PRIMITIVE_TOPOLOGY_17_CONTROL_POINT_PATCHLIST: Int = 49

const val D3D_PRIMITIVE_TOPOLOGY_18_CONTROL_POINT_PATCHLIST: Int = 50

const val D3D_PRIMITIVE_TOPOLOGY_19_CONTROL_POINT_PATCHLIST: Int = 51

const val D3D_PRIMITIVE_TOPOLOGY_20_CONTROL_POINT_PATCHLIST: Int = 52

const val D3D_PRIMITIVE_TOPOLOGY_21_CONTROL_POINT_PATCHLIST: Int = 53

const val D3D_PRIMITIVE_TOPOLOGY_22_CONTROL_POINT_PATCHLIST: Int = 54

const val D3D_PRIMITIVE_TOPOLOGY_23_CONTROL_POINT_PATCHLIST: Int = 55

const val D3D_PRIMITIVE_TOPOLOGY_24_CONTROL_POINT_PATCHLIST: Int = 56

const val D3D_PRIMITIVE_TOPOLOGY_25_CONTROL_POINT_PATCHLIST: Int = 57

const val D3D_PRIMITIVE_TOPOLOGY_26_CONTROL_POINT_PATCHLIST: Int = 58

const val D3D_PRIMITIVE_TOPOLOGY_27_CONTROL_POINT_PATCHLIST: Int = 59

const val D3D_PRIMITIVE_TOPOLOGY_28_CONTROL_POINT_PATCHLIST: Int = 60

const val D3D_PRIMITIVE_TOPOLOGY_29_CONTROL_POINT_PATCHLIST: Int = 61

const val D3D_PRIMITIVE_TOPOLOGY_30_CONTROL_POINT_PATCHLIST: Int = 62

const val D3D_PRIMITIVE_TOPOLOGY_31_CONTROL_POINT_PATCHLIST: Int = 63

const val D3D_PRIMITIVE_TOPOLOGY_32_CONTROL_POINT_PATCHLIST: Int = 64

const val D3D10_PRIMITIVE_TOPOLOGY_UNDEFINED: Int = 0

const val D3D10_PRIMITIVE_TOPOLOGY_POINTLIST: Int = 1

const val D3D10_PRIMITIVE_TOPOLOGY_LINELIST: Int = 2

const val D3D10_PRIMITIVE_TOPOLOGY_LINESTRIP: Int = 3

const val D3D10_PRIMITIVE_TOPOLOGY_TRIANGLELIST: Int = 4

const val D3D10_PRIMITIVE_TOPOLOGY_TRIANGLESTRIP: Int = 5

const val D3D10_PRIMITIVE_TOPOLOGY_LINELIST_ADJ: Int = 10

const val D3D10_PRIMITIVE_TOPOLOGY_LINESTRIP_ADJ: Int = 11

const val D3D10_PRIMITIVE_TOPOLOGY_TRIANGLELIST_ADJ: Int = 12

const val D3D10_PRIMITIVE_TOPOLOGY_TRIANGLESTRIP_ADJ: Int = 13

const val D3D11_PRIMITIVE_TOPOLOGY_UNDEFINED: Int = 0

const val D3D11_PRIMITIVE_TOPOLOGY_POINTLIST: Int = 1

const val D3D11_PRIMITIVE_TOPOLOGY_LINELIST: Int = 2

const val D3D11_PRIMITIVE_TOPOLOGY_LINESTRIP: Int = 3

const val D3D11_PRIMITIVE_TOPOLOGY_TRIANGLELIST: Int = 4

const val D3D11_PRIMITIVE_TOPOLOGY_TRIANGLESTRIP: Int = 5

const val D3D11_PRIMITIVE_TOPOLOGY_LINELIST_ADJ: Int = 10

const val D3D11_PRIMITIVE_TOPOLOGY_LINESTRIP_ADJ: Int = 11

const val D3D11_PRIMITIVE_TOPOLOGY_TRIANGLELIST_ADJ: Int = 12

const val D3D11_PRIMITIVE_TOPOLOGY_TRIANGLESTRIP_ADJ: Int = 13

const val D3D11_PRIMITIVE_TOPOLOGY_1_CONTROL_POINT_PATCHLIST: Int = 33

const val D3D11_PRIMITIVE_TOPOLOGY_2_CONTROL_POINT_PATCHLIST: Int = 34

const val D3D11_PRIMITIVE_TOPOLOGY_3_CONTROL_POINT_PATCHLIST: Int = 35

const val D3D11_PRIMITIVE_TOPOLOGY_4_CONTROL_POINT_PATCHLIST: Int = 36

const val D3D11_PRIMITIVE_TOPOLOGY_5_CONTROL_POINT_PATCHLIST: Int = 37

const val D3D11_PRIMITIVE_TOPOLOGY_6_CONTROL_POINT_PATCHLIST: Int = 38

const val D3D11_PRIMITIVE_TOPOLOGY_7_CONTROL_POINT_PATCHLIST: Int = 39

const val D3D11_PRIMITIVE_TOPOLOGY_8_CONTROL_POINT_PATCHLIST: Int = 40

const val D3D11_PRIMITIVE_TOPOLOGY_9_CONTROL_POINT_PATCHLIST: Int = 41

const val D3D11_PRIMITIVE_TOPOLOGY_10_CONTROL_POINT_PATCHLIST: Int = 42

const val D3D11_PRIMITIVE_TOPOLOGY_11_CONTROL_POINT_PATCHLIST: Int = 43

const val D3D11_PRIMITIVE_TOPOLOGY_12_CONTROL_POINT_PATCHLIST: Int = 44

const val D3D11_PRIMITIVE_TOPOLOGY_13_CONTROL_POINT_PATCHLIST: Int = 45

const val D3D11_PRIMITIVE_TOPOLOGY_14_CONTROL_POINT_PATCHLIST: Int = 46

const val D3D11_PRIMITIVE_TOPOLOGY_15_CONTROL_POINT_PATCHLIST: Int = 47

const val D3D11_PRIMITIVE_TOPOLOGY_16_CONTROL_POINT_PATCHLIST: Int = 48

const val D3D11_PRIMITIVE_TOPOLOGY_17_CONTROL_POINT_PATCHLIST: Int = 49

const val D3D11_PRIMITIVE_TOPOLOGY_18_CONTROL_POINT_PATCHLIST: Int = 50

const val D3D11_PRIMITIVE_TOPOLOGY_19_CONTROL_POINT_PATCHLIST: Int = 51

const val D3D11_PRIMITIVE_TOPOLOGY_20_CONTROL_POINT_PATCHLIST: Int = 52

const val D3D11_PRIMITIVE_TOPOLOGY_21_CONTROL_POINT_PATCHLIST: Int = 53

const val D3D11_PRIMITIVE_TOPOLOGY_22_CONTROL_POINT_PATCHLIST: Int = 54

const val D3D11_PRIMITIVE_TOPOLOGY_23_CONTROL_POINT_PATCHLIST: Int = 55

const val D3D11_PRIMITIVE_TOPOLOGY_24_CONTROL_POINT_PATCHLIST: Int = 56

const val D3D11_PRIMITIVE_TOPOLOGY_25_CONTROL_POINT_PATCHLIST: Int = 57

const val D3D11_PRIMITIVE_TOPOLOGY_26_CONTROL_POINT_PATCHLIST: Int = 58

const val D3D11_PRIMITIVE_TOPOLOGY_27_CONTROL_POINT_PATCHLIST: Int = 59

const val D3D11_PRIMITIVE_TOPOLOGY_28_CONTROL_POINT_PATCHLIST: Int = 60

const val D3D11_PRIMITIVE_TOPOLOGY_29_CONTROL_POINT_PATCHLIST: Int = 61

const val D3D11_PRIMITIVE_TOPOLOGY_30_CONTROL_POINT_PATCHLIST: Int = 62

const val D3D11_PRIMITIVE_TOPOLOGY_31_CONTROL_POINT_PATCHLIST: Int = 63

const val D3D11_PRIMITIVE_TOPOLOGY_32_CONTROL_POINT_PATCHLIST: Int = 64

typealias D3D_REGISTER_COMPONENT_TYPE = Int

const val D3D_REGISTER_COMPONENT_UNKNOWN: Int = 0

const val D3D_REGISTER_COMPONENT_UINT32: Int = 1

const val D3D_REGISTER_COMPONENT_SINT32: Int = 2

const val D3D_REGISTER_COMPONENT_FLOAT32: Int = 3

const val D3D_REGISTER_COMPONENT_UINT16: Int = 4

const val D3D_REGISTER_COMPONENT_SINT16: Int = 5

const val D3D_REGISTER_COMPONENT_FLOAT16: Int = 6

const val D3D_REGISTER_COMPONENT_UINT64: Int = 7

const val D3D_REGISTER_COMPONENT_SINT64: Int = 8

const val D3D_REGISTER_COMPONENT_FLOAT64: Int = 9

const val D3D10_REGISTER_COMPONENT_UNKNOWN: Int = 0

const val D3D10_REGISTER_COMPONENT_UINT32: Int = 1

const val D3D10_REGISTER_COMPONENT_SINT32: Int = 2

const val D3D10_REGISTER_COMPONENT_FLOAT32: Int = 3

const val D3D10_REGISTER_COMPONENT_UINT16: Int = 4

const val D3D10_REGISTER_COMPONENT_SINT16: Int = 5

const val D3D10_REGISTER_COMPONENT_FLOAT16: Int = 6

const val D3D10_REGISTER_COMPONENT_UINT64: Int = 7

const val D3D10_REGISTER_COMPONENT_SINT64: Int = 8

const val D3D10_REGISTER_COMPONENT_FLOAT64: Int = 9

typealias D3D_RESOURCE_RETURN_TYPE = Int

const val D3D_RETURN_TYPE_UNORM: Int = 1

const val D3D_RETURN_TYPE_SNORM: Int = 2

const val D3D_RETURN_TYPE_SINT: Int = 3

const val D3D_RETURN_TYPE_UINT: Int = 4

const val D3D_RETURN_TYPE_FLOAT: Int = 5

const val D3D_RETURN_TYPE_MIXED: Int = 6

const val D3D_RETURN_TYPE_DOUBLE: Int = 7

const val D3D_RETURN_TYPE_CONTINUED: Int = 8

const val D3D10_RETURN_TYPE_UNORM: Int = 1

const val D3D10_RETURN_TYPE_SNORM: Int = 2

const val D3D10_RETURN_TYPE_SINT: Int = 3

const val D3D10_RETURN_TYPE_UINT: Int = 4

const val D3D10_RETURN_TYPE_FLOAT: Int = 5

const val D3D10_RETURN_TYPE_MIXED: Int = 6

const val D3D11_RETURN_TYPE_UNORM: Int = 1

const val D3D11_RETURN_TYPE_SNORM: Int = 2

const val D3D11_RETURN_TYPE_SINT: Int = 3

const val D3D11_RETURN_TYPE_UINT: Int = 4

const val D3D11_RETURN_TYPE_FLOAT: Int = 5

const val D3D11_RETURN_TYPE_MIXED: Int = 6

const val D3D11_RETURN_TYPE_DOUBLE: Int = 7

const val D3D11_RETURN_TYPE_CONTINUED: Int = 8

class D3D_SHADER_CACHE_APPLICATION_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var pExeFilename: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    val Version: D3D_VERSION_NUMBER get() = memberAt(16L)
    var pEngineName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    val EngineVersion: D3D_VERSION_NUMBER get() = memberAt(32L)
}

typealias D3D_SHADER_CACHE_APP_REGISTRATION_SCOPE = Int

const val D3D_SHADER_CACHE_APP_REGISTRATION_SCOPE_USER: Int = 0

const val D3D_SHADER_CACHE_APP_REGISTRATION_SCOPE_SYSTEM: Int = 1

class D3D_SHADER_CACHE_COMPILER_PROPERTIES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(288, 8)

    val szAdapterFamily: CPointer<UShortVar> get() = arrayMemberAt(0L)
    var MinimumABISupportVersion: ULong
        get() = memberAt<ULongVar>(256L).value
        set(value) {
            memberAt<ULongVar>(256L).value = value
        }
    var MaximumABISupportVersion: ULong
        get() = memberAt<ULongVar>(264L).value
        set(value) {
            memberAt<ULongVar>(264L).value = value
        }
    val CompilerVersion: D3D_VERSION_NUMBER get() = memberAt(272L)
    val ApplicationProfileVersion: D3D_VERSION_NUMBER get() = memberAt(280L)
}

class D3D_SHADER_CACHE_PSDB_PROPERTIES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var pAdapterFamily: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pPsdbPath: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

typealias D3D_SHADER_CACHE_TARGET_FLAGS = Int

const val D3D_SHADER_CACHE_TARGET_FLAG_NONE: Int = 0

typealias D3D_SHADER_CBUFFER_FLAGS = Int

const val D3D_CBF_USERPACKED: Int = 1

const val D3D10_CBF_USERPACKED: Int = 1

typealias D3D_SHADER_INPUT_FLAGS = Int

const val D3D_SIF_USERPACKED: Int = 1

const val D3D_SIF_COMPARISON_SAMPLER: Int = 2

const val D3D_SIF_TEXTURE_COMPONENT_0: Int = 4

const val D3D_SIF_TEXTURE_COMPONENT_1: Int = 8

const val D3D_SIF_TEXTURE_COMPONENTS: Int = 12

const val D3D_SIF_UNUSED: Int = 16

const val D3D10_SIF_USERPACKED: Int = 1

const val D3D10_SIF_COMPARISON_SAMPLER: Int = 2

const val D3D10_SIF_TEXTURE_COMPONENT_0: Int = 4

const val D3D10_SIF_TEXTURE_COMPONENT_1: Int = 8

const val D3D10_SIF_TEXTURE_COMPONENTS: Int = 12

typealias D3D_SHADER_INPUT_TYPE = Int

const val D3D_SIT_CBUFFER: Int = 0

const val D3D_SIT_TBUFFER: Int = 1

const val D3D_SIT_TEXTURE: Int = 2

const val D3D_SIT_SAMPLER: Int = 3

const val D3D_SIT_UAV_RWTYPED: Int = 4

const val D3D_SIT_STRUCTURED: Int = 5

const val D3D_SIT_UAV_RWSTRUCTURED: Int = 6

const val D3D_SIT_BYTEADDRESS: Int = 7

const val D3D_SIT_UAV_RWBYTEADDRESS: Int = 8

const val D3D_SIT_UAV_APPEND_STRUCTURED: Int = 9

const val D3D_SIT_UAV_CONSUME_STRUCTURED: Int = 10

const val D3D_SIT_UAV_RWSTRUCTURED_WITH_COUNTER: Int = 11

const val D3D_SIT_RTACCELERATIONSTRUCTURE: Int = 12

const val D3D_SIT_UAV_FEEDBACKTEXTURE: Int = 13

const val D3D10_SIT_CBUFFER: Int = 0

const val D3D10_SIT_TBUFFER: Int = 1

const val D3D10_SIT_TEXTURE: Int = 2

const val D3D10_SIT_SAMPLER: Int = 3

const val D3D11_SIT_UAV_RWTYPED: Int = 4

const val D3D11_SIT_STRUCTURED: Int = 5

const val D3D11_SIT_UAV_RWSTRUCTURED: Int = 6

const val D3D11_SIT_BYTEADDRESS: Int = 7

const val D3D11_SIT_UAV_RWBYTEADDRESS: Int = 8

const val D3D11_SIT_UAV_APPEND_STRUCTURED: Int = 9

const val D3D11_SIT_UAV_CONSUME_STRUCTURED: Int = 10

const val D3D11_SIT_UAV_RWSTRUCTURED_WITH_COUNTER: Int = 11

class D3D_SHADER_MACRO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var Name: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var Definition: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

typealias D3D_SHADER_VARIABLE_CLASS = Int

const val D3D_SVC_SCALAR: Int = 0

const val D3D_SVC_VECTOR: Int = 1

const val D3D_SVC_MATRIX_ROWS: Int = 2

const val D3D_SVC_MATRIX_COLUMNS: Int = 3

const val D3D_SVC_OBJECT: Int = 4

const val D3D_SVC_STRUCT: Int = 5

const val D3D_SVC_INTERFACE_CLASS: Int = 6

const val D3D_SVC_INTERFACE_POINTER: Int = 7

const val D3D10_SVC_SCALAR: Int = 0

const val D3D10_SVC_VECTOR: Int = 1

const val D3D10_SVC_MATRIX_ROWS: Int = 2

const val D3D10_SVC_MATRIX_COLUMNS: Int = 3

const val D3D10_SVC_OBJECT: Int = 4

const val D3D10_SVC_STRUCT: Int = 5

const val D3D11_SVC_INTERFACE_CLASS: Int = 6

const val D3D11_SVC_INTERFACE_POINTER: Int = 7

typealias D3D_SHADER_VARIABLE_FLAGS = Int

const val D3D_SVF_USERPACKED: Int = 1

const val D3D_SVF_USED: Int = 2

const val D3D_SVF_INTERFACE_POINTER: Int = 4

const val D3D_SVF_INTERFACE_PARAMETER: Int = 8

const val D3D10_SVF_USERPACKED: Int = 1

const val D3D10_SVF_USED: Int = 2

const val D3D11_SVF_INTERFACE_POINTER: Int = 4

const val D3D11_SVF_INTERFACE_PARAMETER: Int = 8

typealias D3D_SHADER_VARIABLE_TYPE = Int

const val D3D_SVT_VOID: Int = 0

const val D3D_SVT_BOOL: Int = 1

const val D3D_SVT_INT: Int = 2

const val D3D_SVT_FLOAT: Int = 3

const val D3D_SVT_STRING: Int = 4

const val D3D_SVT_TEXTURE: Int = 5

const val D3D_SVT_TEXTURE1D: Int = 6

const val D3D_SVT_TEXTURE2D: Int = 7

const val D3D_SVT_TEXTURE3D: Int = 8

const val D3D_SVT_TEXTURECUBE: Int = 9

const val D3D_SVT_SAMPLER: Int = 10

const val D3D_SVT_SAMPLER1D: Int = 11

const val D3D_SVT_SAMPLER2D: Int = 12

const val D3D_SVT_SAMPLER3D: Int = 13

const val D3D_SVT_SAMPLERCUBE: Int = 14

const val D3D_SVT_PIXELSHADER: Int = 15

const val D3D_SVT_VERTEXSHADER: Int = 16

const val D3D_SVT_PIXELFRAGMENT: Int = 17

const val D3D_SVT_VERTEXFRAGMENT: Int = 18

const val D3D_SVT_UINT: Int = 19

const val D3D_SVT_UINT8: Int = 20

const val D3D_SVT_GEOMETRYSHADER: Int = 21

const val D3D_SVT_RASTERIZER: Int = 22

const val D3D_SVT_DEPTHSTENCIL: Int = 23

const val D3D_SVT_BLEND: Int = 24

const val D3D_SVT_BUFFER: Int = 25

const val D3D_SVT_CBUFFER: Int = 26

const val D3D_SVT_TBUFFER: Int = 27

const val D3D_SVT_TEXTURE1DARRAY: Int = 28

const val D3D_SVT_TEXTURE2DARRAY: Int = 29

const val D3D_SVT_RENDERTARGETVIEW: Int = 30

const val D3D_SVT_DEPTHSTENCILVIEW: Int = 31

const val D3D_SVT_TEXTURE2DMS: Int = 32

const val D3D_SVT_TEXTURE2DMSARRAY: Int = 33

const val D3D_SVT_TEXTURECUBEARRAY: Int = 34

const val D3D_SVT_HULLSHADER: Int = 35

const val D3D_SVT_DOMAINSHADER: Int = 36

const val D3D_SVT_INTERFACE_POINTER: Int = 37

const val D3D_SVT_COMPUTESHADER: Int = 38

const val D3D_SVT_DOUBLE: Int = 39

const val D3D_SVT_RWTEXTURE1D: Int = 40

const val D3D_SVT_RWTEXTURE1DARRAY: Int = 41

const val D3D_SVT_RWTEXTURE2D: Int = 42

const val D3D_SVT_RWTEXTURE2DARRAY: Int = 43

const val D3D_SVT_RWTEXTURE3D: Int = 44

const val D3D_SVT_RWBUFFER: Int = 45

const val D3D_SVT_BYTEADDRESS_BUFFER: Int = 46

const val D3D_SVT_RWBYTEADDRESS_BUFFER: Int = 47

const val D3D_SVT_STRUCTURED_BUFFER: Int = 48

const val D3D_SVT_RWSTRUCTURED_BUFFER: Int = 49

const val D3D_SVT_APPEND_STRUCTURED_BUFFER: Int = 50

const val D3D_SVT_CONSUME_STRUCTURED_BUFFER: Int = 51

const val D3D_SVT_MIN8FLOAT: Int = 52

const val D3D_SVT_MIN10FLOAT: Int = 53

const val D3D_SVT_MIN16FLOAT: Int = 54

const val D3D_SVT_MIN12INT: Int = 55

const val D3D_SVT_MIN16INT: Int = 56

const val D3D_SVT_MIN16UINT: Int = 57

const val D3D_SVT_INT16: Int = 58

const val D3D_SVT_UINT16: Int = 59

const val D3D_SVT_FLOAT16: Int = 60

const val D3D_SVT_INT64: Int = 61

const val D3D_SVT_UINT64: Int = 62

const val D3D10_SVT_VOID: Int = 0

const val D3D10_SVT_BOOL: Int = 1

const val D3D10_SVT_INT: Int = 2

const val D3D10_SVT_FLOAT: Int = 3

const val D3D10_SVT_STRING: Int = 4

const val D3D10_SVT_TEXTURE: Int = 5

const val D3D10_SVT_TEXTURE1D: Int = 6

const val D3D10_SVT_TEXTURE2D: Int = 7

const val D3D10_SVT_TEXTURE3D: Int = 8

const val D3D10_SVT_TEXTURECUBE: Int = 9

const val D3D10_SVT_SAMPLER: Int = 10

const val D3D10_SVT_SAMPLER1D: Int = 11

const val D3D10_SVT_SAMPLER2D: Int = 12

const val D3D10_SVT_SAMPLER3D: Int = 13

const val D3D10_SVT_SAMPLERCUBE: Int = 14

const val D3D10_SVT_PIXELSHADER: Int = 15

const val D3D10_SVT_VERTEXSHADER: Int = 16

const val D3D10_SVT_PIXELFRAGMENT: Int = 17

const val D3D10_SVT_VERTEXFRAGMENT: Int = 18

const val D3D10_SVT_UINT: Int = 19

const val D3D10_SVT_UINT8: Int = 20

const val D3D10_SVT_GEOMETRYSHADER: Int = 21

const val D3D10_SVT_RASTERIZER: Int = 22

const val D3D10_SVT_DEPTHSTENCIL: Int = 23

const val D3D10_SVT_BLEND: Int = 24

const val D3D10_SVT_BUFFER: Int = 25

const val D3D10_SVT_CBUFFER: Int = 26

const val D3D10_SVT_TBUFFER: Int = 27

const val D3D10_SVT_TEXTURE1DARRAY: Int = 28

const val D3D10_SVT_TEXTURE2DARRAY: Int = 29

const val D3D10_SVT_RENDERTARGETVIEW: Int = 30

const val D3D10_SVT_DEPTHSTENCILVIEW: Int = 31

const val D3D10_SVT_TEXTURE2DMS: Int = 32

const val D3D10_SVT_TEXTURE2DMSARRAY: Int = 33

const val D3D10_SVT_TEXTURECUBEARRAY: Int = 34

const val D3D11_SVT_HULLSHADER: Int = 35

const val D3D11_SVT_DOMAINSHADER: Int = 36

const val D3D11_SVT_INTERFACE_POINTER: Int = 37

const val D3D11_SVT_COMPUTESHADER: Int = 38

const val D3D11_SVT_DOUBLE: Int = 39

const val D3D11_SVT_RWTEXTURE1D: Int = 40

const val D3D11_SVT_RWTEXTURE1DARRAY: Int = 41

const val D3D11_SVT_RWTEXTURE2D: Int = 42

const val D3D11_SVT_RWTEXTURE2DARRAY: Int = 43

const val D3D11_SVT_RWTEXTURE3D: Int = 44

const val D3D11_SVT_RWBUFFER: Int = 45

const val D3D11_SVT_BYTEADDRESS_BUFFER: Int = 46

const val D3D11_SVT_RWBYTEADDRESS_BUFFER: Int = 47

const val D3D11_SVT_STRUCTURED_BUFFER: Int = 48

const val D3D11_SVT_RWSTRUCTURED_BUFFER: Int = 49

const val D3D11_SVT_APPEND_STRUCTURED_BUFFER: Int = 50

const val D3D11_SVT_CONSUME_STRUCTURED_BUFFER: Int = 51

typealias D3D_SRV_DIMENSION = Int

const val D3D_SRV_DIMENSION_UNKNOWN: Int = 0

const val D3D_SRV_DIMENSION_BUFFER: Int = 1

const val D3D_SRV_DIMENSION_TEXTURE1D: Int = 2

const val D3D_SRV_DIMENSION_TEXTURE1DARRAY: Int = 3

const val D3D_SRV_DIMENSION_TEXTURE2D: Int = 4

const val D3D_SRV_DIMENSION_TEXTURE2DARRAY: Int = 5

const val D3D_SRV_DIMENSION_TEXTURE2DMS: Int = 6

const val D3D_SRV_DIMENSION_TEXTURE2DMSARRAY: Int = 7

const val D3D_SRV_DIMENSION_TEXTURE3D: Int = 8

const val D3D_SRV_DIMENSION_TEXTURECUBE: Int = 9

const val D3D_SRV_DIMENSION_TEXTURECUBEARRAY: Int = 10

const val D3D_SRV_DIMENSION_BUFFEREX: Int = 11

const val D3D10_SRV_DIMENSION_UNKNOWN: Int = 0

const val D3D10_SRV_DIMENSION_BUFFER: Int = 1

const val D3D10_SRV_DIMENSION_TEXTURE1D: Int = 2

const val D3D10_SRV_DIMENSION_TEXTURE1DARRAY: Int = 3

const val D3D10_SRV_DIMENSION_TEXTURE2D: Int = 4

const val D3D10_SRV_DIMENSION_TEXTURE2DARRAY: Int = 5

const val D3D10_SRV_DIMENSION_TEXTURE2DMS: Int = 6

const val D3D10_SRV_DIMENSION_TEXTURE2DMSARRAY: Int = 7

const val D3D10_SRV_DIMENSION_TEXTURE3D: Int = 8

const val D3D10_SRV_DIMENSION_TEXTURECUBE: Int = 9

const val D3D10_1_SRV_DIMENSION_UNKNOWN: Int = 0

const val D3D10_1_SRV_DIMENSION_BUFFER: Int = 1

const val D3D10_1_SRV_DIMENSION_TEXTURE1D: Int = 2

const val D3D10_1_SRV_DIMENSION_TEXTURE1DARRAY: Int = 3

const val D3D10_1_SRV_DIMENSION_TEXTURE2D: Int = 4

const val D3D10_1_SRV_DIMENSION_TEXTURE2DARRAY: Int = 5

const val D3D10_1_SRV_DIMENSION_TEXTURE2DMS: Int = 6

const val D3D10_1_SRV_DIMENSION_TEXTURE2DMSARRAY: Int = 7

const val D3D10_1_SRV_DIMENSION_TEXTURE3D: Int = 8

const val D3D10_1_SRV_DIMENSION_TEXTURECUBE: Int = 9

const val D3D10_1_SRV_DIMENSION_TEXTURECUBEARRAY: Int = 10

const val D3D11_SRV_DIMENSION_UNKNOWN: Int = 0

const val D3D11_SRV_DIMENSION_BUFFER: Int = 1

const val D3D11_SRV_DIMENSION_TEXTURE1D: Int = 2

const val D3D11_SRV_DIMENSION_TEXTURE1DARRAY: Int = 3

const val D3D11_SRV_DIMENSION_TEXTURE2D: Int = 4

const val D3D11_SRV_DIMENSION_TEXTURE2DARRAY: Int = 5

const val D3D11_SRV_DIMENSION_TEXTURE2DMS: Int = 6

const val D3D11_SRV_DIMENSION_TEXTURE2DMSARRAY: Int = 7

const val D3D11_SRV_DIMENSION_TEXTURE3D: Int = 8

const val D3D11_SRV_DIMENSION_TEXTURECUBE: Int = 9

const val D3D11_SRV_DIMENSION_TEXTURECUBEARRAY: Int = 10

const val D3D11_SRV_DIMENSION_BUFFEREX: Int = 11

typealias D3D_TESSELLATOR_DOMAIN = Int

const val D3D_TESSELLATOR_DOMAIN_UNDEFINED: Int = 0

const val D3D_TESSELLATOR_DOMAIN_ISOLINE: Int = 1

const val D3D_TESSELLATOR_DOMAIN_TRI: Int = 2

const val D3D_TESSELLATOR_DOMAIN_QUAD: Int = 3

const val D3D11_TESSELLATOR_DOMAIN_UNDEFINED: Int = 0

const val D3D11_TESSELLATOR_DOMAIN_ISOLINE: Int = 1

const val D3D11_TESSELLATOR_DOMAIN_TRI: Int = 2

const val D3D11_TESSELLATOR_DOMAIN_QUAD: Int = 3

typealias D3D_TESSELLATOR_OUTPUT_PRIMITIVE = Int

const val D3D_TESSELLATOR_OUTPUT_UNDEFINED: Int = 0

const val D3D_TESSELLATOR_OUTPUT_POINT: Int = 1

const val D3D_TESSELLATOR_OUTPUT_LINE: Int = 2

const val D3D_TESSELLATOR_OUTPUT_TRIANGLE_CW: Int = 3

const val D3D_TESSELLATOR_OUTPUT_TRIANGLE_CCW: Int = 4

const val D3D11_TESSELLATOR_OUTPUT_UNDEFINED: Int = 0

const val D3D11_TESSELLATOR_OUTPUT_POINT: Int = 1

const val D3D11_TESSELLATOR_OUTPUT_LINE: Int = 2

const val D3D11_TESSELLATOR_OUTPUT_TRIANGLE_CW: Int = 3

const val D3D11_TESSELLATOR_OUTPUT_TRIANGLE_CCW: Int = 4

typealias D3D_TESSELLATOR_PARTITIONING = Int

const val D3D_TESSELLATOR_PARTITIONING_UNDEFINED: Int = 0

const val D3D_TESSELLATOR_PARTITIONING_INTEGER: Int = 1

const val D3D_TESSELLATOR_PARTITIONING_POW2: Int = 2

const val D3D_TESSELLATOR_PARTITIONING_FRACTIONAL_ODD: Int = 3

const val D3D_TESSELLATOR_PARTITIONING_FRACTIONAL_EVEN: Int = 4

const val D3D11_TESSELLATOR_PARTITIONING_UNDEFINED: Int = 0

const val D3D11_TESSELLATOR_PARTITIONING_INTEGER: Int = 1

const val D3D11_TESSELLATOR_PARTITIONING_POW2: Int = 2

const val D3D11_TESSELLATOR_PARTITIONING_FRACTIONAL_ODD: Int = 3

const val D3D11_TESSELLATOR_PARTITIONING_FRACTIONAL_EVEN: Int = 4

class D3D_VERSION_NUMBER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var Version: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    val VersionParts: CPointer<UShortVar> get() = arrayMemberAt(0L)
}

private fun abiID3DBlob_3(self: COpaquePointer?): COpaquePointer? = method(self, 3).toCPointer<CFunction<(Long) -> Long>>()!!(address(self)).toCPointer<COpaque>()

private fun abiID3DBlob_4(self: COpaquePointer?): ULong = method(self, 4).toCPointer<CFunction<(Long) -> Long>>()!!(address(self)).toULong()

open class ID3DBlob(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetBufferPointer(): COpaquePointer? = abiID3DBlob_3(ptr)
    fun GetBufferSize(): ULong = abiID3DBlob_4(ptr)

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8ba5fb08u, 0x5195u, 0x40e2u, 0xac580d989c3a0102uL)
    }
}

interface ID3DBlobImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8ba5fb08u, 0x5195u, 0x40e2u, 0xac580d989c3a0102uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x8ba5fb08u, 0x5195u, 0x40e2u, 0xac580d989c3a0102uL)), listOf(
                null,
                null,
            ))
        }
    }
}

private fun abiID3DDestructionNotifier_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiID3DDestructionNotifier_4(self: COpaquePointer?, a0: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class ID3DDestructionNotifier(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun RegisterDestructionCallback(callbackFn: CPointer<*>?, pData: CPointer<*>?, pCallbackID: CPointer<*>?): Int = checkHresult(abiID3DDestructionNotifier_3(ptr, callbackFn, pData, pCallbackID))
    fun RegisterDestructionCallback(callbackFn: CValuesRef<*>?, pData: CValuesRef<*>?, pCallbackID: CValuesRef<*>?): Int = memScoped { RegisterDestructionCallback(callbackFn?.getPointer(this), pData?.getPointer(this), pCallbackID?.getPointer(this)) }
    fun UnregisterDestructionCallback(callbackID: UInt): Int = checkHresult(abiID3DDestructionNotifier_4(ptr, callbackID))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa06eb39au, 0x50dau, 0x425bu, 0x8c314eecd6c270f3uL)
    }
}

interface ID3DDestructionNotifierImpl {
    fun RegisterDestructionCallback(callbackFn: COpaquePointer?, pData: COpaquePointer?, pCallbackID: COpaquePointer?): Int
    fun UnregisterDestructionCallback(callbackID: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa06eb39au, 0x50dau, 0x425bu, 0x8c314eecd6c270f3uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa06eb39au, 0x50dau, 0x425bu, 0x8c314eecd6c270f3uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID3DDestructionNotifierImpl).RegisterDestructionCallback(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ID3DDestructionNotifierImpl).UnregisterDestructionCallback(a0) } },
            ))
        }
    }
}

private fun abiID3DInclude_0(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 0).toCPointer<CFunction<(Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2), address(a3), address(a4))

private fun abiID3DInclude_1(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 1).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ID3DInclude(ptr: COpaquePointer) : ComObject(ptr) {
    fun Open(IncludeType: Int, pFileName: CPointer<*>?, pParentData: CPointer<*>?, ppData: CPointer<*>?, pBytes: CPointer<*>?): Int = checkHresult(abiID3DInclude_0(ptr, IncludeType, pFileName, pParentData, ppData, pBytes))
    fun Open(IncludeType: Int, pFileName: CValuesRef<*>?, pParentData: CValuesRef<*>?, ppData: CValuesRef<*>?, pBytes: CValuesRef<*>?): Int = memScoped { Open(IncludeType, pFileName?.getPointer(this), pParentData?.getPointer(this), ppData?.getPointer(this), pBytes?.getPointer(this)) }
    fun Close(pData: CPointer<*>?): Int = checkHresult(abiID3DInclude_1(ptr, pData))
    fun Close(pData: CValuesRef<*>?): Int = memScoped { Close(pData?.getPointer(this)) }
}

private fun abiID3DShaderCacheApplication_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiID3DShaderCacheApplication_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiID3DShaderCacheApplication_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3), address(a4), address(a5))

private fun abiID3DShaderCacheApplication_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiID3DShaderCacheApplication_7(self: COpaquePointer?): UInt = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self)).toUInt()

private fun abiID3DShaderCacheApplication_8(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiID3DShaderCacheApplication_9(self: COpaquePointer?, a0: Int): UInt = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0).toUInt()

private fun abiID3DShaderCacheApplication_10(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: Int): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2)

private fun abiID3DShaderCacheApplication_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ID3DShaderCacheApplication(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetExePath(pExePath: CPointer<*>?): Int = checkHresult(abiID3DShaderCacheApplication_3(ptr, pExePath))
    fun GetExePath(pExePath: CValuesRef<*>?): Int = memScoped { GetExePath(pExePath?.getPointer(this)) }
    fun GetDesc(pApplicationDesc: CPointer<*>?): Int = checkHresult(abiID3DShaderCacheApplication_4(ptr, pApplicationDesc))
    fun GetDesc(pApplicationDesc: CValuesRef<*>?): Int = memScoped { GetDesc(pApplicationDesc?.getPointer(this)) }
    fun RegisterComponent(pName: CPointer<*>?, pStateObjectDBPath: CPointer<*>?, NumPSDB: UInt, pPSDBs: CPointer<*>?, riid: CPointer<*>?, ppvComponent: CPointer<*>?): Int = checkHresult(abiID3DShaderCacheApplication_5(ptr, pName, pStateObjectDBPath, NumPSDB, pPSDBs, riid, ppvComponent))
    fun RegisterComponent(pName: CValuesRef<*>?, pStateObjectDBPath: CValuesRef<*>?, NumPSDB: UInt, pPSDBs: CValuesRef<*>?, riid: CValuesRef<*>?, ppvComponent: CValuesRef<*>?): Int = memScoped { RegisterComponent(pName?.getPointer(this), pStateObjectDBPath?.getPointer(this), NumPSDB, pPSDBs?.getPointer(this), riid?.getPointer(this), ppvComponent?.getPointer(this)) }
    fun RemoveComponent(pComponent: CPointer<*>?): Int = checkHresult(abiID3DShaderCacheApplication_6(ptr, pComponent))
    fun RemoveComponent(pComponent: CValuesRef<*>?): Int = memScoped { RemoveComponent(pComponent?.getPointer(this)) }
    fun GetComponentCount(): UInt = abiID3DShaderCacheApplication_7(ptr)
    fun GetComponent(index: UInt, riid: CPointer<*>?, ppvComponent: CPointer<*>?): Int = checkHresult(abiID3DShaderCacheApplication_8(ptr, index, riid, ppvComponent))
    fun GetComponent(index: UInt, riid: CValuesRef<*>?, ppvComponent: CValuesRef<*>?): Int = memScoped { GetComponent(index, riid?.getPointer(this), ppvComponent?.getPointer(this)) }
    fun GetPrecompileTargetCount(flags: Int): UInt = abiID3DShaderCacheApplication_9(ptr, flags)
    fun GetPrecompileTargets(ArraySize: UInt, pArray: CPointer<*>?, flags: Int): Int = checkHresult(abiID3DShaderCacheApplication_10(ptr, ArraySize, pArray, flags))
    fun GetPrecompileTargets(ArraySize: UInt, pArray: CValuesRef<*>?, flags: Int): Int = memScoped { GetPrecompileTargets(ArraySize, pArray?.getPointer(this), flags) }
    fun GetInstallerName(pInstallerName: CPointer<*>?): Int = checkHresult(abiID3DShaderCacheApplication_11(ptr, pInstallerName))
    fun GetInstallerName(pInstallerName: CValuesRef<*>?): Int = memScoped { GetInstallerName(pInstallerName?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfc688ee2u, 0x1b35u, 0x4913u, 0x93be1ca3fa7df39euL)
    }
}

interface ID3DShaderCacheApplicationImpl {
    fun GetExePath(pExePath: COpaquePointer?): Int
    fun GetDesc(pApplicationDesc: COpaquePointer?): Int
    fun RegisterComponent(pName: COpaquePointer?, pStateObjectDBPath: COpaquePointer?, NumPSDB: UInt, pPSDBs: COpaquePointer?, riid: COpaquePointer?, ppvComponent: COpaquePointer?): Int
    fun RemoveComponent(pComponent: COpaquePointer?): Int
    fun GetComponent(index: UInt, riid: COpaquePointer?, ppvComponent: COpaquePointer?): Int
    fun GetPrecompileTargets(ArraySize: UInt, pArray: COpaquePointer?, flags: Int): Int
    fun GetInstallerName(pInstallerName: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfc688ee2u, 0x1b35u, 0x4913u, 0x93be1ca3fa7df39euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xfc688ee2u, 0x1b35u, 0x4913u, 0x93be1ca3fa7df39euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID3DShaderCacheApplicationImpl).GetExePath(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID3DShaderCacheApplicationImpl).GetDesc(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as ID3DShaderCacheApplicationImpl).RegisterComponent(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID3DShaderCacheApplicationImpl).RemoveComponent(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID3DShaderCacheApplicationImpl).GetComponent(a0, a1, a2) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: Int -> implemented(self) { (it as ID3DShaderCacheApplicationImpl).GetPrecompileTargets(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID3DShaderCacheApplicationImpl).GetInstallerName(a0) } },
            ))
        }
    }
}

private fun abiID3DShaderCacheComponent_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiID3DShaderCacheComponent_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiID3DShaderCacheComponent_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiID3DShaderCacheComponent_6(self: COpaquePointer?): UInt = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self)).toUInt()

private fun abiID3DShaderCacheComponent_7(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

open class ID3DShaderCacheComponent(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetComponentName(pName: CPointer<*>?): Int = checkHresult(abiID3DShaderCacheComponent_3(ptr, pName))
    fun GetComponentName(pName: CValuesRef<*>?): Int = memScoped { GetComponentName(pName?.getPointer(this)) }
    fun GetStateObjectDatabasePath(pPath: CPointer<*>?): Int = checkHresult(abiID3DShaderCacheComponent_4(ptr, pPath))
    fun GetStateObjectDatabasePath(pPath: CValuesRef<*>?): Int = memScoped { GetStateObjectDatabasePath(pPath?.getPointer(this)) }
    fun GetPrecompiledCachePath(pAdapterFamily: CPointer<*>?, pPath: CPointer<*>?): Int = checkHresult(abiID3DShaderCacheComponent_5(ptr, pAdapterFamily, pPath))
    fun GetPrecompiledCachePath(pAdapterFamily: CValuesRef<*>?, pPath: CValuesRef<*>?): Int = memScoped { GetPrecompiledCachePath(pAdapterFamily?.getPointer(this), pPath?.getPointer(this)) }
    fun GetPrecompiledShaderDatabaseCount(): UInt = abiID3DShaderCacheComponent_6(ptr)
    fun GetPrecompiledShaderDatabases(ArraySize: UInt, pPSDBs: CPointer<*>?): Int = checkHresult(abiID3DShaderCacheComponent_7(ptr, ArraySize, pPSDBs))
    fun GetPrecompiledShaderDatabases(ArraySize: UInt, pPSDBs: CValuesRef<*>?): Int = memScoped { GetPrecompiledShaderDatabases(ArraySize, pPSDBs?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xeed1bf00u, 0xf5c7u, 0x4cf7u, 0x885cd0f9c0cb4828uL)
    }
}

interface ID3DShaderCacheComponentImpl {
    fun GetComponentName(pName: COpaquePointer?): Int
    fun GetStateObjectDatabasePath(pPath: COpaquePointer?): Int
    fun GetPrecompiledCachePath(pAdapterFamily: COpaquePointer?, pPath: COpaquePointer?): Int
    fun GetPrecompiledShaderDatabases(ArraySize: UInt, pPSDBs: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xeed1bf00u, 0xf5c7u, 0x4cf7u, 0x885cd0f9c0cb4828uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xeed1bf00u, 0xf5c7u, 0x4cf7u, 0x885cd0f9c0cb4828uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID3DShaderCacheComponentImpl).GetComponentName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID3DShaderCacheComponentImpl).GetStateObjectDatabasePath(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID3DShaderCacheComponentImpl).GetPrecompiledCachePath(a0, a1) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ID3DShaderCacheComponentImpl).GetPrecompiledShaderDatabases(a0, a1) } },
            ))
        }
    }
}

private fun abiID3DShaderCacheExplorer_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

open class ID3DShaderCacheExplorer(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetApplicationFromExePath(pFullExePath: CPointer<*>?, riid: CPointer<*>?, ppvApp: CPointer<*>?): Int = checkHresult(abiID3DShaderCacheExplorer_3(ptr, pFullExePath, riid, ppvApp))
    fun GetApplicationFromExePath(pFullExePath: CValuesRef<*>?, riid: CValuesRef<*>?, ppvApp: CValuesRef<*>?): Int = memScoped { GetApplicationFromExePath(pFullExePath?.getPointer(this), riid?.getPointer(this), ppvApp?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x90432322u, 0x32f5u, 0x487fu, 0x9264e9390fa58b2auL)
    }
}

interface ID3DShaderCacheExplorerImpl {
    fun GetApplicationFromExePath(pFullExePath: COpaquePointer?, riid: COpaquePointer?, ppvApp: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x90432322u, 0x32f5u, 0x487fu, 0x9264e9390fa58b2auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x90432322u, 0x32f5u, 0x487fu, 0x9264e9390fa58b2auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID3DShaderCacheExplorerImpl).GetApplicationFromExePath(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiID3DShaderCacheInstaller_3(self: COpaquePointer?): Int = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiID3DShaderCacheInstaller_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiID3DShaderCacheInstaller_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiID3DShaderCacheInstaller_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiID3DShaderCacheInstaller_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiID3DShaderCacheInstaller_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiID3DShaderCacheInstaller_9(self: COpaquePointer?): UInt = method(self, 9).toCPointer<CFunction<(Long) -> Int>>()!!(address(self)).toUInt()

private fun abiID3DShaderCacheInstaller_10(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiID3DShaderCacheInstaller_11(self: COpaquePointer?): Int = method(self, 11).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiID3DShaderCacheInstaller_12(self: COpaquePointer?): UInt = method(self, 12).toCPointer<CFunction<(Long) -> Int>>()!!(address(self)).toUInt()

private fun abiID3DShaderCacheInstaller_13(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: Int): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), a3)

open class ID3DShaderCacheInstaller(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun RegisterDriverUpdateListener(): Int = checkHresult(abiID3DShaderCacheInstaller_3(ptr))
    fun UnregisterDriverUpdateListener(): Int = checkHresult(abiID3DShaderCacheInstaller_4(ptr))
    fun RegisterServiceDriverUpdateTrigger(hServiceHandle: CPointer<*>?): Int = checkHresult(abiID3DShaderCacheInstaller_5(ptr, hServiceHandle))
    fun RegisterServiceDriverUpdateTrigger(hServiceHandle: CValuesRef<*>?): Int = memScoped { RegisterServiceDriverUpdateTrigger(hServiceHandle?.getPointer(this)) }
    fun UnregisterServiceDriverUpdateTrigger(hServiceHandle: CPointer<*>?): Int = checkHresult(abiID3DShaderCacheInstaller_6(ptr, hServiceHandle))
    fun UnregisterServiceDriverUpdateTrigger(hServiceHandle: CValuesRef<*>?): Int = memScoped { UnregisterServiceDriverUpdateTrigger(hServiceHandle?.getPointer(this)) }
    fun RegisterApplication(pExePath: CPointer<*>?, pApplicationDesc: CPointer<*>?, riid: CPointer<*>?, ppvApp: CPointer<*>?): Int = checkHresult(abiID3DShaderCacheInstaller_7(ptr, pExePath, pApplicationDesc, riid, ppvApp))
    fun RegisterApplication(pExePath: CValuesRef<*>?, pApplicationDesc: CValuesRef<*>?, riid: CValuesRef<*>?, ppvApp: CValuesRef<*>?): Int = memScoped { RegisterApplication(pExePath?.getPointer(this), pApplicationDesc?.getPointer(this), riid?.getPointer(this), ppvApp?.getPointer(this)) }
    fun RemoveApplication(pApplication: CPointer<*>?): Int = checkHresult(abiID3DShaderCacheInstaller_8(ptr, pApplication))
    fun RemoveApplication(pApplication: CValuesRef<*>?): Int = memScoped { RemoveApplication(pApplication?.getPointer(this)) }
    fun GetApplicationCount(): UInt = abiID3DShaderCacheInstaller_9(ptr)
    fun GetApplication(index: UInt, riid: CPointer<*>?, ppvApp: CPointer<*>?): Int = checkHresult(abiID3DShaderCacheInstaller_10(ptr, index, riid, ppvApp))
    fun GetApplication(index: UInt, riid: CValuesRef<*>?, ppvApp: CValuesRef<*>?): Int = memScoped { GetApplication(index, riid?.getPointer(this), ppvApp?.getPointer(this)) }
    fun ClearAllState(): Int = checkHresult(abiID3DShaderCacheInstaller_11(ptr))
    fun GetMaxPrecompileTargetCount(): UInt = abiID3DShaderCacheInstaller_12(ptr)
    fun GetPrecompileTargets(pApplicationDesc: CPointer<*>?, pArraySize: CPointer<*>?, pArray: CPointer<*>?, flags: Int): Int = checkHresult(abiID3DShaderCacheInstaller_13(ptr, pApplicationDesc, pArraySize, pArray, flags))
    fun GetPrecompileTargets(pApplicationDesc: CValuesRef<*>?, pArraySize: CValuesRef<*>?, pArray: CValuesRef<*>?, flags: Int): Int = memScoped { GetPrecompileTargets(pApplicationDesc?.getPointer(this), pArraySize?.getPointer(this), pArray?.getPointer(this), flags) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbbe30de1u, 0x6318u, 0x4526u, 0xae17776693191bb4uL)
    }
}

interface ID3DShaderCacheInstallerImpl {
    fun RegisterDriverUpdateListener(): Int
    fun UnregisterDriverUpdateListener(): Int
    fun RegisterServiceDriverUpdateTrigger(hServiceHandle: COpaquePointer?): Int
    fun UnregisterServiceDriverUpdateTrigger(hServiceHandle: COpaquePointer?): Int
    fun RegisterApplication(pExePath: COpaquePointer?, pApplicationDesc: COpaquePointer?, riid: COpaquePointer?, ppvApp: COpaquePointer?): Int
    fun RemoveApplication(pApplication: COpaquePointer?): Int
    fun GetApplication(index: UInt, riid: COpaquePointer?, ppvApp: COpaquePointer?): Int
    fun ClearAllState(): Int
    fun GetPrecompileTargets(pApplicationDesc: COpaquePointer?, pArraySize: COpaquePointer?, pArray: COpaquePointer?, flags: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbbe30de1u, 0x6318u, 0x4526u, 0xae17776693191bb4uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xbbe30de1u, 0x6318u, 0x4526u, 0xae17776693191bb4uL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID3DShaderCacheInstallerImpl).RegisterDriverUpdateListener() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID3DShaderCacheInstallerImpl).UnregisterDriverUpdateListener() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID3DShaderCacheInstallerImpl).RegisterServiceDriverUpdateTrigger(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID3DShaderCacheInstallerImpl).UnregisterServiceDriverUpdateTrigger(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ID3DShaderCacheInstallerImpl).RegisterApplication(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID3DShaderCacheInstallerImpl).RemoveApplication(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID3DShaderCacheInstallerImpl).GetApplication(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID3DShaderCacheInstallerImpl).ClearAllState() } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: Int -> implemented(self) { (it as ID3DShaderCacheInstallerImpl).GetPrecompileTargets(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiID3DShaderCacheInstallerClient_0(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 0).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiID3DShaderCacheInstallerClient_1(self: COpaquePointer?): Int = method(self, 1).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiID3DShaderCacheInstallerClient_2(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 2).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ID3DShaderCacheInstallerClient(ptr: COpaquePointer) : ComObject(ptr) {
    fun GetInstallerName(pNameLength: CPointer<*>?, pName: CPointer<*>?): Int = checkHresult(abiID3DShaderCacheInstallerClient_0(ptr, pNameLength, pName))
    fun GetInstallerName(pNameLength: CValuesRef<*>?, pName: CValuesRef<*>?): Int = memScoped { GetInstallerName(pNameLength?.getPointer(this), pName?.getPointer(this)) }
    fun GetInstallerScope(): Int = abiID3DShaderCacheInstallerClient_1(ptr)
    fun HandleDriverUpdate(pInstaller: CPointer<*>?): Int = checkHresult(abiID3DShaderCacheInstallerClient_2(ptr, pInstaller))
    fun HandleDriverUpdate(pInstaller: CValuesRef<*>?): Int = memScoped { HandleDriverUpdate(pInstaller?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa16ee930u, 0xd9f6u, 0x4222u, 0xa514244473e5d266uL)
    }
}

interface ID3DShaderCacheInstallerClientImpl {
    fun GetInstallerName(pNameLength: COpaquePointer?, pName: COpaquePointer?): Int
    fun GetInstallerScope(): Int
    fun HandleDriverUpdate(pInstaller: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa16ee930u, 0xd9f6u, 0x4222u, 0xa514244473e5d266uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa16ee930u, 0xd9f6u, 0x4222u, 0xa514244473e5d266uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID3DShaderCacheInstallerClientImpl).GetInstallerName(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID3DShaderCacheInstallerClientImpl).GetInstallerScope() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID3DShaderCacheInstallerClientImpl).HandleDriverUpdate(a0) } },
            ))
        }
    }
}

private fun abiID3DShaderCacheInstallerFactory_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiID3DShaderCacheInstallerFactory_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

open class ID3DShaderCacheInstallerFactory(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun CreateInstaller(pClient: CPointer<*>?, riid: CPointer<*>?, ppvInstaller: CPointer<*>?): Int = checkHresult(abiID3DShaderCacheInstallerFactory_3(ptr, pClient, riid, ppvInstaller))
    fun CreateInstaller(pClient: CValuesRef<*>?, riid: CValuesRef<*>?, ppvInstaller: CValuesRef<*>?): Int = memScoped { CreateInstaller(pClient?.getPointer(this), riid?.getPointer(this), ppvInstaller?.getPointer(this)) }
    fun CreateExplorer(pUnknown: CPointer<*>?, riid: CPointer<*>?, ppvExplorer: CPointer<*>?): Int = checkHresult(abiID3DShaderCacheInstallerFactory_4(ptr, pUnknown, riid, ppvExplorer))
    fun CreateExplorer(pUnknown: CValuesRef<*>?, riid: CValuesRef<*>?, ppvExplorer: CValuesRef<*>?): Int = memScoped { CreateExplorer(pUnknown?.getPointer(this), riid?.getPointer(this), ppvExplorer?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9b2dfe4u, 0x840fu, 0x401au, 0x804c0dd8aadc9e9fuL)
    }
}

interface ID3DShaderCacheInstallerFactoryImpl {
    fun CreateInstaller(pClient: COpaquePointer?, riid: COpaquePointer?, ppvInstaller: COpaquePointer?): Int
    fun CreateExplorer(pUnknown: COpaquePointer?, riid: COpaquePointer?, ppvExplorer: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9b2dfe4u, 0x840fu, 0x401au, 0x804c0dd8aadc9e9fuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x9b2dfe4u, 0x840fu, 0x401au, 0x804c0dd8aadc9e9fuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID3DShaderCacheInstallerFactoryImpl).CreateInstaller(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID3DShaderCacheInstallerFactoryImpl).CreateExplorer(a0, a1, a2) } },
            ))
        }
    }
}

