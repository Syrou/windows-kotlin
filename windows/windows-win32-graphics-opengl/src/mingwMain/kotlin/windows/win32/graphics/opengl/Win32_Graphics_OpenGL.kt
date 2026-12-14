@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.graphics.opengl

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(412)

const val GL_VERSION_1_1: UInt = 0x1u

const val GL_ACCUM: UInt = 0x100u

const val GL_LOAD: UInt = 0x101u

const val GL_RETURN: UInt = 0x102u

const val GL_MULT: UInt = 0x103u

const val GL_ADD: UInt = 0x104u

const val GL_NEVER: UInt = 0x200u

const val GL_LESS: UInt = 0x201u

const val GL_EQUAL: UInt = 0x202u

const val GL_LEQUAL: UInt = 0x203u

const val GL_GREATER: UInt = 0x204u

const val GL_NOTEQUAL: UInt = 0x205u

const val GL_GEQUAL: UInt = 0x206u

const val GL_ALWAYS: UInt = 0x207u

const val GL_CURRENT_BIT: UInt = 0x1u

const val GL_POINT_BIT: UInt = 0x2u

const val GL_LINE_BIT: UInt = 0x4u

const val GL_POLYGON_BIT: UInt = 0x8u

const val GL_POLYGON_STIPPLE_BIT: UInt = 0x10u

const val GL_PIXEL_MODE_BIT: UInt = 0x20u

const val GL_LIGHTING_BIT: UInt = 0x40u

const val GL_FOG_BIT: UInt = 0x80u

const val GL_DEPTH_BUFFER_BIT: UInt = 0x100u

const val GL_ACCUM_BUFFER_BIT: UInt = 0x200u

const val GL_STENCIL_BUFFER_BIT: UInt = 0x400u

const val GL_VIEWPORT_BIT: UInt = 0x800u

const val GL_TRANSFORM_BIT: UInt = 0x1000u

const val GL_ENABLE_BIT: UInt = 0x2000u

const val GL_COLOR_BUFFER_BIT: UInt = 0x4000u

const val GL_HINT_BIT: UInt = 0x8000u

const val GL_EVAL_BIT: UInt = 0x10000u

const val GL_LIST_BIT: UInt = 0x20000u

const val GL_TEXTURE_BIT: UInt = 0x40000u

const val GL_SCISSOR_BIT: UInt = 0x80000u

const val GL_ALL_ATTRIB_BITS: UInt = 0xfffffu

const val GL_POINTS: UInt = 0x0u

const val GL_LINES: UInt = 0x1u

const val GL_LINE_LOOP: UInt = 0x2u

const val GL_LINE_STRIP: UInt = 0x3u

const val GL_TRIANGLES: UInt = 0x4u

const val GL_TRIANGLE_STRIP: UInt = 0x5u

const val GL_TRIANGLE_FAN: UInt = 0x6u

const val GL_QUADS: UInt = 0x7u

const val GL_QUAD_STRIP: UInt = 0x8u

const val GL_POLYGON: UInt = 0x9u

const val GL_ZERO: UInt = 0x0u

const val GL_ONE: UInt = 0x1u

const val GL_SRC_COLOR: UInt = 0x300u

const val GL_ONE_MINUS_SRC_COLOR: UInt = 0x301u

const val GL_SRC_ALPHA: UInt = 0x302u

const val GL_ONE_MINUS_SRC_ALPHA: UInt = 0x303u

const val GL_DST_ALPHA: UInt = 0x304u

const val GL_ONE_MINUS_DST_ALPHA: UInt = 0x305u

const val GL_DST_COLOR: UInt = 0x306u

const val GL_ONE_MINUS_DST_COLOR: UInt = 0x307u

const val GL_SRC_ALPHA_SATURATE: UInt = 0x308u

const val GL_TRUE: UInt = 0x1u

const val GL_FALSE: UInt = 0x0u

const val GL_CLIP_PLANE0: UInt = 0x3000u

const val GL_CLIP_PLANE1: UInt = 0x3001u

const val GL_CLIP_PLANE2: UInt = 0x3002u

const val GL_CLIP_PLANE3: UInt = 0x3003u

const val GL_CLIP_PLANE4: UInt = 0x3004u

const val GL_CLIP_PLANE5: UInt = 0x3005u

const val GL_BYTE: UInt = 0x1400u

const val GL_UNSIGNED_BYTE: UInt = 0x1401u

const val GL_SHORT: UInt = 0x1402u

const val GL_UNSIGNED_SHORT: UInt = 0x1403u

const val GL_INT: UInt = 0x1404u

const val GL_UNSIGNED_INT: UInt = 0x1405u

const val GL_FLOAT: UInt = 0x1406u

const val GL_2_BYTES: UInt = 0x1407u

const val GL_3_BYTES: UInt = 0x1408u

const val GL_4_BYTES: UInt = 0x1409u

const val GL_DOUBLE: UInt = 0x140au

const val GL_NONE: UInt = 0x0u

const val GL_FRONT_LEFT: UInt = 0x400u

const val GL_FRONT_RIGHT: UInt = 0x401u

const val GL_BACK_LEFT: UInt = 0x402u

const val GL_BACK_RIGHT: UInt = 0x403u

const val GL_FRONT: UInt = 0x404u

const val GL_BACK: UInt = 0x405u

const val GL_LEFT: UInt = 0x406u

const val GL_RIGHT: UInt = 0x407u

const val GL_FRONT_AND_BACK: UInt = 0x408u

const val GL_AUX0: UInt = 0x409u

const val GL_AUX1: UInt = 0x40au

const val GL_AUX2: UInt = 0x40bu

const val GL_AUX3: UInt = 0x40cu

const val GL_NO_ERROR: UInt = 0x0u

const val GL_INVALID_ENUM: UInt = 0x500u

const val GL_INVALID_VALUE: UInt = 0x501u

const val GL_INVALID_OPERATION: UInt = 0x502u

const val GL_STACK_OVERFLOW: UInt = 0x503u

const val GL_STACK_UNDERFLOW: UInt = 0x504u

const val GL_OUT_OF_MEMORY: UInt = 0x505u

const val GL_2D: UInt = 0x600u

const val GL_3D: UInt = 0x601u

const val GL_3D_COLOR: UInt = 0x602u

const val GL_3D_COLOR_TEXTURE: UInt = 0x603u

const val GL_4D_COLOR_TEXTURE: UInt = 0x604u

const val GL_PASS_THROUGH_TOKEN: UInt = 0x700u

const val GL_POINT_TOKEN: UInt = 0x701u

const val GL_LINE_TOKEN: UInt = 0x702u

const val GL_POLYGON_TOKEN: UInt = 0x703u

const val GL_BITMAP_TOKEN: UInt = 0x704u

const val GL_DRAW_PIXEL_TOKEN: UInt = 0x705u

const val GL_COPY_PIXEL_TOKEN: UInt = 0x706u

const val GL_LINE_RESET_TOKEN: UInt = 0x707u

const val GL_EXP: UInt = 0x800u

const val GL_EXP2: UInt = 0x801u

const val GL_CW: UInt = 0x900u

const val GL_CCW: UInt = 0x901u

const val GL_COEFF: UInt = 0xa00u

const val GL_ORDER: UInt = 0xa01u

const val GL_DOMAIN: UInt = 0xa02u

const val GL_CURRENT_COLOR: UInt = 0xb00u

const val GL_CURRENT_INDEX: UInt = 0xb01u

const val GL_CURRENT_NORMAL: UInt = 0xb02u

const val GL_CURRENT_TEXTURE_COORDS: UInt = 0xb03u

const val GL_CURRENT_RASTER_COLOR: UInt = 0xb04u

const val GL_CURRENT_RASTER_INDEX: UInt = 0xb05u

const val GL_CURRENT_RASTER_TEXTURE_COORDS: UInt = 0xb06u

const val GL_CURRENT_RASTER_POSITION: UInt = 0xb07u

const val GL_CURRENT_RASTER_POSITION_VALID: UInt = 0xb08u

const val GL_CURRENT_RASTER_DISTANCE: UInt = 0xb09u

const val GL_POINT_SMOOTH: UInt = 0xb10u

const val GL_POINT_SIZE: UInt = 0xb11u

const val GL_POINT_SIZE_RANGE: UInt = 0xb12u

const val GL_POINT_SIZE_GRANULARITY: UInt = 0xb13u

const val GL_LINE_SMOOTH: UInt = 0xb20u

const val GL_LINE_WIDTH: UInt = 0xb21u

const val GL_LINE_WIDTH_RANGE: UInt = 0xb22u

const val GL_LINE_WIDTH_GRANULARITY: UInt = 0xb23u

const val GL_LINE_STIPPLE: UInt = 0xb24u

const val GL_LINE_STIPPLE_PATTERN: UInt = 0xb25u

const val GL_LINE_STIPPLE_REPEAT: UInt = 0xb26u

const val GL_LIST_MODE: UInt = 0xb30u

const val GL_MAX_LIST_NESTING: UInt = 0xb31u

const val GL_LIST_BASE: UInt = 0xb32u

const val GL_LIST_INDEX: UInt = 0xb33u

const val GL_POLYGON_MODE: UInt = 0xb40u

const val GL_POLYGON_SMOOTH: UInt = 0xb41u

const val GL_POLYGON_STIPPLE: UInt = 0xb42u

const val GL_EDGE_FLAG: UInt = 0xb43u

const val GL_CULL_FACE: UInt = 0xb44u

const val GL_CULL_FACE_MODE: UInt = 0xb45u

const val GL_FRONT_FACE: UInt = 0xb46u

const val GL_LIGHTING: UInt = 0xb50u

const val GL_LIGHT_MODEL_LOCAL_VIEWER: UInt = 0xb51u

const val GL_LIGHT_MODEL_TWO_SIDE: UInt = 0xb52u

const val GL_LIGHT_MODEL_AMBIENT: UInt = 0xb53u

const val GL_SHADE_MODEL: UInt = 0xb54u

const val GL_COLOR_MATERIAL_FACE: UInt = 0xb55u

const val GL_COLOR_MATERIAL_PARAMETER: UInt = 0xb56u

const val GL_COLOR_MATERIAL: UInt = 0xb57u

const val GL_FOG: UInt = 0xb60u

const val GL_FOG_INDEX: UInt = 0xb61u

const val GL_FOG_DENSITY: UInt = 0xb62u

const val GL_FOG_START: UInt = 0xb63u

const val GL_FOG_END: UInt = 0xb64u

const val GL_FOG_MODE: UInt = 0xb65u

const val GL_FOG_COLOR: UInt = 0xb66u

const val GL_DEPTH_RANGE: UInt = 0xb70u

const val GL_DEPTH_TEST: UInt = 0xb71u

const val GL_DEPTH_WRITEMASK: UInt = 0xb72u

const val GL_DEPTH_CLEAR_VALUE: UInt = 0xb73u

const val GL_DEPTH_FUNC: UInt = 0xb74u

const val GL_ACCUM_CLEAR_VALUE: UInt = 0xb80u

const val GL_STENCIL_TEST: UInt = 0xb90u

const val GL_STENCIL_CLEAR_VALUE: UInt = 0xb91u

const val GL_STENCIL_FUNC: UInt = 0xb92u

const val GL_STENCIL_VALUE_MASK: UInt = 0xb93u

const val GL_STENCIL_FAIL: UInt = 0xb94u

const val GL_STENCIL_PASS_DEPTH_FAIL: UInt = 0xb95u

const val GL_STENCIL_PASS_DEPTH_PASS: UInt = 0xb96u

const val GL_STENCIL_REF: UInt = 0xb97u

const val GL_STENCIL_WRITEMASK: UInt = 0xb98u

const val GL_MATRIX_MODE: UInt = 0xba0u

const val GL_NORMALIZE: UInt = 0xba1u

const val GL_VIEWPORT: UInt = 0xba2u

const val GL_MODELVIEW_STACK_DEPTH: UInt = 0xba3u

const val GL_PROJECTION_STACK_DEPTH: UInt = 0xba4u

const val GL_TEXTURE_STACK_DEPTH: UInt = 0xba5u

const val GL_MODELVIEW_MATRIX: UInt = 0xba6u

const val GL_PROJECTION_MATRIX: UInt = 0xba7u

const val GL_TEXTURE_MATRIX: UInt = 0xba8u

const val GL_ATTRIB_STACK_DEPTH: UInt = 0xbb0u

const val GL_CLIENT_ATTRIB_STACK_DEPTH: UInt = 0xbb1u

const val GL_ALPHA_TEST: UInt = 0xbc0u

const val GL_ALPHA_TEST_FUNC: UInt = 0xbc1u

const val GL_ALPHA_TEST_REF: UInt = 0xbc2u

const val GL_DITHER: UInt = 0xbd0u

const val GL_BLEND_DST: UInt = 0xbe0u

const val GL_BLEND_SRC: UInt = 0xbe1u

const val GL_BLEND: UInt = 0xbe2u

const val GL_LOGIC_OP_MODE: UInt = 0xbf0u

const val GL_INDEX_LOGIC_OP: UInt = 0xbf1u

const val GL_COLOR_LOGIC_OP: UInt = 0xbf2u

const val GL_AUX_BUFFERS: UInt = 0xc00u

const val GL_DRAW_BUFFER: UInt = 0xc01u

const val GL_READ_BUFFER: UInt = 0xc02u

const val GL_SCISSOR_BOX: UInt = 0xc10u

const val GL_SCISSOR_TEST: UInt = 0xc11u

const val GL_INDEX_CLEAR_VALUE: UInt = 0xc20u

const val GL_INDEX_WRITEMASK: UInt = 0xc21u

const val GL_COLOR_CLEAR_VALUE: UInt = 0xc22u

const val GL_COLOR_WRITEMASK: UInt = 0xc23u

const val GL_INDEX_MODE: UInt = 0xc30u

const val GL_RGBA_MODE: UInt = 0xc31u

const val GL_DOUBLEBUFFER: UInt = 0xc32u

const val GL_STEREO: UInt = 0xc33u

const val GL_RENDER_MODE: UInt = 0xc40u

const val GL_PERSPECTIVE_CORRECTION_HINT: UInt = 0xc50u

const val GL_POINT_SMOOTH_HINT: UInt = 0xc51u

const val GL_LINE_SMOOTH_HINT: UInt = 0xc52u

const val GL_POLYGON_SMOOTH_HINT: UInt = 0xc53u

const val GL_FOG_HINT: UInt = 0xc54u

const val GL_TEXTURE_GEN_S: UInt = 0xc60u

const val GL_TEXTURE_GEN_T: UInt = 0xc61u

const val GL_TEXTURE_GEN_R: UInt = 0xc62u

const val GL_TEXTURE_GEN_Q: UInt = 0xc63u

const val GL_PIXEL_MAP_I_TO_I: UInt = 0xc70u

const val GL_PIXEL_MAP_S_TO_S: UInt = 0xc71u

const val GL_PIXEL_MAP_I_TO_R: UInt = 0xc72u

const val GL_PIXEL_MAP_I_TO_G: UInt = 0xc73u

const val GL_PIXEL_MAP_I_TO_B: UInt = 0xc74u

const val GL_PIXEL_MAP_I_TO_A: UInt = 0xc75u

const val GL_PIXEL_MAP_R_TO_R: UInt = 0xc76u

const val GL_PIXEL_MAP_G_TO_G: UInt = 0xc77u

const val GL_PIXEL_MAP_B_TO_B: UInt = 0xc78u

const val GL_PIXEL_MAP_A_TO_A: UInt = 0xc79u

const val GL_PIXEL_MAP_I_TO_I_SIZE: UInt = 0xcb0u

const val GL_PIXEL_MAP_S_TO_S_SIZE: UInt = 0xcb1u

const val GL_PIXEL_MAP_I_TO_R_SIZE: UInt = 0xcb2u

const val GL_PIXEL_MAP_I_TO_G_SIZE: UInt = 0xcb3u

const val GL_PIXEL_MAP_I_TO_B_SIZE: UInt = 0xcb4u

const val GL_PIXEL_MAP_I_TO_A_SIZE: UInt = 0xcb5u

const val GL_PIXEL_MAP_R_TO_R_SIZE: UInt = 0xcb6u

const val GL_PIXEL_MAP_G_TO_G_SIZE: UInt = 0xcb7u

const val GL_PIXEL_MAP_B_TO_B_SIZE: UInt = 0xcb8u

const val GL_PIXEL_MAP_A_TO_A_SIZE: UInt = 0xcb9u

const val GL_UNPACK_SWAP_BYTES: UInt = 0xcf0u

const val GL_UNPACK_LSB_FIRST: UInt = 0xcf1u

const val GL_UNPACK_ROW_LENGTH: UInt = 0xcf2u

const val GL_UNPACK_SKIP_ROWS: UInt = 0xcf3u

const val GL_UNPACK_SKIP_PIXELS: UInt = 0xcf4u

const val GL_UNPACK_ALIGNMENT: UInt = 0xcf5u

const val GL_PACK_SWAP_BYTES: UInt = 0xd00u

const val GL_PACK_LSB_FIRST: UInt = 0xd01u

const val GL_PACK_ROW_LENGTH: UInt = 0xd02u

const val GL_PACK_SKIP_ROWS: UInt = 0xd03u

const val GL_PACK_SKIP_PIXELS: UInt = 0xd04u

const val GL_PACK_ALIGNMENT: UInt = 0xd05u

const val GL_MAP_COLOR: UInt = 0xd10u

const val GL_MAP_STENCIL: UInt = 0xd11u

const val GL_INDEX_SHIFT: UInt = 0xd12u

const val GL_INDEX_OFFSET: UInt = 0xd13u

const val GL_RED_SCALE: UInt = 0xd14u

const val GL_RED_BIAS: UInt = 0xd15u

const val GL_ZOOM_X: UInt = 0xd16u

const val GL_ZOOM_Y: UInt = 0xd17u

const val GL_GREEN_SCALE: UInt = 0xd18u

const val GL_GREEN_BIAS: UInt = 0xd19u

const val GL_BLUE_SCALE: UInt = 0xd1au

const val GL_BLUE_BIAS: UInt = 0xd1bu

const val GL_ALPHA_SCALE: UInt = 0xd1cu

const val GL_ALPHA_BIAS: UInt = 0xd1du

const val GL_DEPTH_SCALE: UInt = 0xd1eu

const val GL_DEPTH_BIAS: UInt = 0xd1fu

const val GL_MAX_EVAL_ORDER: UInt = 0xd30u

const val GL_MAX_LIGHTS: UInt = 0xd31u

const val GL_MAX_CLIP_PLANES: UInt = 0xd32u

const val GL_MAX_TEXTURE_SIZE: UInt = 0xd33u

const val GL_MAX_PIXEL_MAP_TABLE: UInt = 0xd34u

const val GL_MAX_ATTRIB_STACK_DEPTH: UInt = 0xd35u

const val GL_MAX_MODELVIEW_STACK_DEPTH: UInt = 0xd36u

const val GL_MAX_NAME_STACK_DEPTH: UInt = 0xd37u

const val GL_MAX_PROJECTION_STACK_DEPTH: UInt = 0xd38u

const val GL_MAX_TEXTURE_STACK_DEPTH: UInt = 0xd39u

const val GL_MAX_VIEWPORT_DIMS: UInt = 0xd3au

const val GL_MAX_CLIENT_ATTRIB_STACK_DEPTH: UInt = 0xd3bu

const val GL_SUBPIXEL_BITS: UInt = 0xd50u

const val GL_INDEX_BITS: UInt = 0xd51u

const val GL_RED_BITS: UInt = 0xd52u

const val GL_GREEN_BITS: UInt = 0xd53u

const val GL_BLUE_BITS: UInt = 0xd54u

const val GL_ALPHA_BITS: UInt = 0xd55u

const val GL_DEPTH_BITS: UInt = 0xd56u

const val GL_STENCIL_BITS: UInt = 0xd57u

const val GL_ACCUM_RED_BITS: UInt = 0xd58u

const val GL_ACCUM_GREEN_BITS: UInt = 0xd59u

const val GL_ACCUM_BLUE_BITS: UInt = 0xd5au

const val GL_ACCUM_ALPHA_BITS: UInt = 0xd5bu

const val GL_NAME_STACK_DEPTH: UInt = 0xd70u

const val GL_AUTO_NORMAL: UInt = 0xd80u

const val GL_MAP1_COLOR_4: UInt = 0xd90u

const val GL_MAP1_INDEX: UInt = 0xd91u

const val GL_MAP1_NORMAL: UInt = 0xd92u

const val GL_MAP1_TEXTURE_COORD_1: UInt = 0xd93u

const val GL_MAP1_TEXTURE_COORD_2: UInt = 0xd94u

const val GL_MAP1_TEXTURE_COORD_3: UInt = 0xd95u

const val GL_MAP1_TEXTURE_COORD_4: UInt = 0xd96u

const val GL_MAP1_VERTEX_3: UInt = 0xd97u

const val GL_MAP1_VERTEX_4: UInt = 0xd98u

const val GL_MAP2_COLOR_4: UInt = 0xdb0u

const val GL_MAP2_INDEX: UInt = 0xdb1u

const val GL_MAP2_NORMAL: UInt = 0xdb2u

const val GL_MAP2_TEXTURE_COORD_1: UInt = 0xdb3u

const val GL_MAP2_TEXTURE_COORD_2: UInt = 0xdb4u

const val GL_MAP2_TEXTURE_COORD_3: UInt = 0xdb5u

const val GL_MAP2_TEXTURE_COORD_4: UInt = 0xdb6u

const val GL_MAP2_VERTEX_3: UInt = 0xdb7u

const val GL_MAP2_VERTEX_4: UInt = 0xdb8u

const val GL_MAP1_GRID_DOMAIN: UInt = 0xdd0u

const val GL_MAP1_GRID_SEGMENTS: UInt = 0xdd1u

const val GL_MAP2_GRID_DOMAIN: UInt = 0xdd2u

const val GL_MAP2_GRID_SEGMENTS: UInt = 0xdd3u

const val GL_TEXTURE_1D: UInt = 0xde0u

const val GL_TEXTURE_2D: UInt = 0xde1u

const val GL_FEEDBACK_BUFFER_POINTER: UInt = 0xdf0u

const val GL_FEEDBACK_BUFFER_SIZE: UInt = 0xdf1u

const val GL_FEEDBACK_BUFFER_TYPE: UInt = 0xdf2u

const val GL_SELECTION_BUFFER_POINTER: UInt = 0xdf3u

const val GL_SELECTION_BUFFER_SIZE: UInt = 0xdf4u

const val GL_TEXTURE_WIDTH: UInt = 0x1000u

const val GL_TEXTURE_HEIGHT: UInt = 0x1001u

const val GL_TEXTURE_INTERNAL_FORMAT: UInt = 0x1003u

const val GL_TEXTURE_BORDER_COLOR: UInt = 0x1004u

const val GL_TEXTURE_BORDER: UInt = 0x1005u

const val GL_DONT_CARE: UInt = 0x1100u

const val GL_FASTEST: UInt = 0x1101u

const val GL_NICEST: UInt = 0x1102u

const val GL_LIGHT0: UInt = 0x4000u

const val GL_LIGHT1: UInt = 0x4001u

const val GL_LIGHT2: UInt = 0x4002u

const val GL_LIGHT3: UInt = 0x4003u

const val GL_LIGHT4: UInt = 0x4004u

const val GL_LIGHT5: UInt = 0x4005u

const val GL_LIGHT6: UInt = 0x4006u

const val GL_LIGHT7: UInt = 0x4007u

const val GL_AMBIENT: UInt = 0x1200u

const val GL_DIFFUSE: UInt = 0x1201u

const val GL_SPECULAR: UInt = 0x1202u

const val GL_POSITION: UInt = 0x1203u

const val GL_SPOT_DIRECTION: UInt = 0x1204u

const val GL_SPOT_EXPONENT: UInt = 0x1205u

const val GL_SPOT_CUTOFF: UInt = 0x1206u

const val GL_CONSTANT_ATTENUATION: UInt = 0x1207u

const val GL_LINEAR_ATTENUATION: UInt = 0x1208u

const val GL_QUADRATIC_ATTENUATION: UInt = 0x1209u

const val GL_COMPILE: UInt = 0x1300u

const val GL_COMPILE_AND_EXECUTE: UInt = 0x1301u

const val GL_CLEAR: UInt = 0x1500u

const val GL_AND: UInt = 0x1501u

const val GL_AND_REVERSE: UInt = 0x1502u

const val GL_COPY: UInt = 0x1503u

const val GL_AND_INVERTED: UInt = 0x1504u

const val GL_NOOP: UInt = 0x1505u

const val GL_XOR: UInt = 0x1506u

const val GL_OR: UInt = 0x1507u

const val GL_NOR: UInt = 0x1508u

const val GL_EQUIV: UInt = 0x1509u

const val GL_INVERT: UInt = 0x150au

const val GL_OR_REVERSE: UInt = 0x150bu

const val GL_COPY_INVERTED: UInt = 0x150cu

const val GL_OR_INVERTED: UInt = 0x150du

const val GL_NAND: UInt = 0x150eu

const val GL_SET: UInt = 0x150fu

const val GL_EMISSION: UInt = 0x1600u

const val GL_SHININESS: UInt = 0x1601u

const val GL_AMBIENT_AND_DIFFUSE: UInt = 0x1602u

const val GL_COLOR_INDEXES: UInt = 0x1603u

const val GL_MODELVIEW: UInt = 0x1700u

const val GL_PROJECTION: UInt = 0x1701u

const val GL_TEXTURE: UInt = 0x1702u

const val GL_COLOR: UInt = 0x1800u

const val GL_DEPTH: UInt = 0x1801u

const val GL_STENCIL: UInt = 0x1802u

const val GL_COLOR_INDEX: UInt = 0x1900u

const val GL_STENCIL_INDEX: UInt = 0x1901u

const val GL_DEPTH_COMPONENT: UInt = 0x1902u

const val GL_RED: UInt = 0x1903u

const val GL_GREEN: UInt = 0x1904u

const val GL_BLUE: UInt = 0x1905u

const val GL_ALPHA: UInt = 0x1906u

const val GL_RGB: UInt = 0x1907u

const val GL_RGBA: UInt = 0x1908u

const val GL_LUMINANCE: UInt = 0x1909u

const val GL_LUMINANCE_ALPHA: UInt = 0x190au

const val GL_BITMAP: UInt = 0x1a00u

const val GL_POINT: UInt = 0x1b00u

const val GL_LINE: UInt = 0x1b01u

const val GL_FILL: UInt = 0x1b02u

const val GL_RENDER: UInt = 0x1c00u

const val GL_FEEDBACK: UInt = 0x1c01u

const val GL_SELECT: UInt = 0x1c02u

const val GL_FLAT: UInt = 0x1d00u

const val GL_SMOOTH: UInt = 0x1d01u

const val GL_KEEP: UInt = 0x1e00u

const val GL_REPLACE: UInt = 0x1e01u

const val GL_INCR: UInt = 0x1e02u

const val GL_DECR: UInt = 0x1e03u

const val GL_VENDOR: UInt = 0x1f00u

const val GL_RENDERER: UInt = 0x1f01u

const val GL_VERSION: UInt = 0x1f02u

const val GL_EXTENSIONS: UInt = 0x1f03u

const val GL_S: UInt = 0x2000u

const val GL_T: UInt = 0x2001u

const val GL_R: UInt = 0x2002u

const val GL_Q: UInt = 0x2003u

const val GL_MODULATE: UInt = 0x2100u

const val GL_DECAL: UInt = 0x2101u

const val GL_TEXTURE_ENV_MODE: UInt = 0x2200u

const val GL_TEXTURE_ENV_COLOR: UInt = 0x2201u

const val GL_TEXTURE_ENV: UInt = 0x2300u

const val GL_EYE_LINEAR: UInt = 0x2400u

const val GL_OBJECT_LINEAR: UInt = 0x2401u

const val GL_SPHERE_MAP: UInt = 0x2402u

const val GL_TEXTURE_GEN_MODE: UInt = 0x2500u

const val GL_OBJECT_PLANE: UInt = 0x2501u

const val GL_EYE_PLANE: UInt = 0x2502u

const val GL_NEAREST: UInt = 0x2600u

const val GL_LINEAR: UInt = 0x2601u

const val GL_NEAREST_MIPMAP_NEAREST: UInt = 0x2700u

const val GL_LINEAR_MIPMAP_NEAREST: UInt = 0x2701u

const val GL_NEAREST_MIPMAP_LINEAR: UInt = 0x2702u

const val GL_LINEAR_MIPMAP_LINEAR: UInt = 0x2703u

const val GL_TEXTURE_MAG_FILTER: UInt = 0x2800u

const val GL_TEXTURE_MIN_FILTER: UInt = 0x2801u

const val GL_TEXTURE_WRAP_S: UInt = 0x2802u

const val GL_TEXTURE_WRAP_T: UInt = 0x2803u

const val GL_CLAMP: UInt = 0x2900u

const val GL_REPEAT: UInt = 0x2901u

const val GL_CLIENT_PIXEL_STORE_BIT: UInt = 0x1u

const val GL_CLIENT_VERTEX_ARRAY_BIT: UInt = 0x2u

const val GL_CLIENT_ALL_ATTRIB_BITS: UInt = 0xffffffffu

const val GL_POLYGON_OFFSET_FACTOR: UInt = 0x8038u

const val GL_POLYGON_OFFSET_UNITS: UInt = 0x2a00u

const val GL_POLYGON_OFFSET_POINT: UInt = 0x2a01u

const val GL_POLYGON_OFFSET_LINE: UInt = 0x2a02u

const val GL_POLYGON_OFFSET_FILL: UInt = 0x8037u

const val GL_ALPHA4: UInt = 0x803bu

const val GL_ALPHA8: UInt = 0x803cu

const val GL_ALPHA12: UInt = 0x803du

const val GL_ALPHA16: UInt = 0x803eu

const val GL_LUMINANCE4: UInt = 0x803fu

const val GL_LUMINANCE8: UInt = 0x8040u

const val GL_LUMINANCE12: UInt = 0x8041u

const val GL_LUMINANCE16: UInt = 0x8042u

const val GL_LUMINANCE4_ALPHA4: UInt = 0x8043u

const val GL_LUMINANCE6_ALPHA2: UInt = 0x8044u

const val GL_LUMINANCE8_ALPHA8: UInt = 0x8045u

const val GL_LUMINANCE12_ALPHA4: UInt = 0x8046u

const val GL_LUMINANCE12_ALPHA12: UInt = 0x8047u

const val GL_LUMINANCE16_ALPHA16: UInt = 0x8048u

const val GL_INTENSITY: UInt = 0x8049u

const val GL_INTENSITY4: UInt = 0x804au

const val GL_INTENSITY8: UInt = 0x804bu

const val GL_INTENSITY12: UInt = 0x804cu

const val GL_INTENSITY16: UInt = 0x804du

const val GL_R3_G3_B2: UInt = 0x2a10u

const val GL_RGB4: UInt = 0x804fu

const val GL_RGB5: UInt = 0x8050u

const val GL_RGB8: UInt = 0x8051u

const val GL_RGB10: UInt = 0x8052u

const val GL_RGB12: UInt = 0x8053u

const val GL_RGB16: UInt = 0x8054u

const val GL_RGBA2: UInt = 0x8055u

const val GL_RGBA4: UInt = 0x8056u

const val GL_RGB5_A1: UInt = 0x8057u

const val GL_RGBA8: UInt = 0x8058u

const val GL_RGB10_A2: UInt = 0x8059u

const val GL_RGBA12: UInt = 0x805au

const val GL_RGBA16: UInt = 0x805bu

const val GL_TEXTURE_RED_SIZE: UInt = 0x805cu

const val GL_TEXTURE_GREEN_SIZE: UInt = 0x805du

const val GL_TEXTURE_BLUE_SIZE: UInt = 0x805eu

const val GL_TEXTURE_ALPHA_SIZE: UInt = 0x805fu

const val GL_TEXTURE_LUMINANCE_SIZE: UInt = 0x8060u

const val GL_TEXTURE_INTENSITY_SIZE: UInt = 0x8061u

const val GL_PROXY_TEXTURE_1D: UInt = 0x8063u

const val GL_PROXY_TEXTURE_2D: UInt = 0x8064u

const val GL_TEXTURE_PRIORITY: UInt = 0x8066u

const val GL_TEXTURE_RESIDENT: UInt = 0x8067u

const val GL_TEXTURE_BINDING_1D: UInt = 0x8068u

const val GL_TEXTURE_BINDING_2D: UInt = 0x8069u

const val GL_VERTEX_ARRAY: UInt = 0x8074u

const val GL_NORMAL_ARRAY: UInt = 0x8075u

const val GL_COLOR_ARRAY: UInt = 0x8076u

const val GL_INDEX_ARRAY: UInt = 0x8077u

const val GL_TEXTURE_COORD_ARRAY: UInt = 0x8078u

const val GL_EDGE_FLAG_ARRAY: UInt = 0x8079u

const val GL_VERTEX_ARRAY_SIZE: UInt = 0x807au

const val GL_VERTEX_ARRAY_TYPE: UInt = 0x807bu

const val GL_VERTEX_ARRAY_STRIDE: UInt = 0x807cu

const val GL_NORMAL_ARRAY_TYPE: UInt = 0x807eu

const val GL_NORMAL_ARRAY_STRIDE: UInt = 0x807fu

const val GL_COLOR_ARRAY_SIZE: UInt = 0x8081u

const val GL_COLOR_ARRAY_TYPE: UInt = 0x8082u

const val GL_COLOR_ARRAY_STRIDE: UInt = 0x8083u

const val GL_INDEX_ARRAY_TYPE: UInt = 0x8085u

const val GL_INDEX_ARRAY_STRIDE: UInt = 0x8086u

const val GL_TEXTURE_COORD_ARRAY_SIZE: UInt = 0x8088u

const val GL_TEXTURE_COORD_ARRAY_TYPE: UInt = 0x8089u

const val GL_TEXTURE_COORD_ARRAY_STRIDE: UInt = 0x808au

const val GL_EDGE_FLAG_ARRAY_STRIDE: UInt = 0x808cu

const val GL_VERTEX_ARRAY_POINTER: UInt = 0x808eu

const val GL_NORMAL_ARRAY_POINTER: UInt = 0x808fu

const val GL_COLOR_ARRAY_POINTER: UInt = 0x8090u

const val GL_INDEX_ARRAY_POINTER: UInt = 0x8091u

const val GL_TEXTURE_COORD_ARRAY_POINTER: UInt = 0x8092u

const val GL_EDGE_FLAG_ARRAY_POINTER: UInt = 0x8093u

const val GL_V2F: UInt = 0x2a20u

const val GL_V3F: UInt = 0x2a21u

const val GL_C4UB_V2F: UInt = 0x2a22u

const val GL_C4UB_V3F: UInt = 0x2a23u

const val GL_C3F_V3F: UInt = 0x2a24u

const val GL_N3F_V3F: UInt = 0x2a25u

const val GL_C4F_N3F_V3F: UInt = 0x2a26u

const val GL_T2F_V3F: UInt = 0x2a27u

const val GL_T4F_V4F: UInt = 0x2a28u

const val GL_T2F_C4UB_V3F: UInt = 0x2a29u

const val GL_T2F_C3F_V3F: UInt = 0x2a2au

const val GL_T2F_N3F_V3F: UInt = 0x2a2bu

const val GL_T2F_C4F_N3F_V3F: UInt = 0x2a2cu

const val GL_T4F_C4F_N3F_V4F: UInt = 0x2a2du

const val GL_EXT_vertex_array: UInt = 0x1u

const val GL_EXT_bgra: UInt = 0x1u

const val GL_EXT_paletted_texture: UInt = 0x1u

const val GL_WIN_swap_hint: UInt = 0x1u

const val GL_WIN_draw_range_elements: UInt = 0x1u

const val GL_VERTEX_ARRAY_EXT: UInt = 0x8074u

const val GL_NORMAL_ARRAY_EXT: UInt = 0x8075u

const val GL_COLOR_ARRAY_EXT: UInt = 0x8076u

const val GL_INDEX_ARRAY_EXT: UInt = 0x8077u

const val GL_TEXTURE_COORD_ARRAY_EXT: UInt = 0x8078u

const val GL_EDGE_FLAG_ARRAY_EXT: UInt = 0x8079u

const val GL_VERTEX_ARRAY_SIZE_EXT: UInt = 0x807au

const val GL_VERTEX_ARRAY_TYPE_EXT: UInt = 0x807bu

const val GL_VERTEX_ARRAY_STRIDE_EXT: UInt = 0x807cu

const val GL_VERTEX_ARRAY_COUNT_EXT: UInt = 0x807du

const val GL_NORMAL_ARRAY_TYPE_EXT: UInt = 0x807eu

const val GL_NORMAL_ARRAY_STRIDE_EXT: UInt = 0x807fu

const val GL_NORMAL_ARRAY_COUNT_EXT: UInt = 0x8080u

const val GL_COLOR_ARRAY_SIZE_EXT: UInt = 0x8081u

const val GL_COLOR_ARRAY_TYPE_EXT: UInt = 0x8082u

const val GL_COLOR_ARRAY_STRIDE_EXT: UInt = 0x8083u

const val GL_COLOR_ARRAY_COUNT_EXT: UInt = 0x8084u

const val GL_INDEX_ARRAY_TYPE_EXT: UInt = 0x8085u

const val GL_INDEX_ARRAY_STRIDE_EXT: UInt = 0x8086u

const val GL_INDEX_ARRAY_COUNT_EXT: UInt = 0x8087u

const val GL_TEXTURE_COORD_ARRAY_SIZE_EXT: UInt = 0x8088u

const val GL_TEXTURE_COORD_ARRAY_TYPE_EXT: UInt = 0x8089u

const val GL_TEXTURE_COORD_ARRAY_STRIDE_EXT: UInt = 0x808au

const val GL_TEXTURE_COORD_ARRAY_COUNT_EXT: UInt = 0x808bu

const val GL_EDGE_FLAG_ARRAY_STRIDE_EXT: UInt = 0x808cu

const val GL_EDGE_FLAG_ARRAY_COUNT_EXT: UInt = 0x808du

const val GL_VERTEX_ARRAY_POINTER_EXT: UInt = 0x808eu

const val GL_NORMAL_ARRAY_POINTER_EXT: UInt = 0x808fu

const val GL_COLOR_ARRAY_POINTER_EXT: UInt = 0x8090u

const val GL_INDEX_ARRAY_POINTER_EXT: UInt = 0x8091u

const val GL_TEXTURE_COORD_ARRAY_POINTER_EXT: UInt = 0x8092u

const val GL_EDGE_FLAG_ARRAY_POINTER_EXT: UInt = 0x8093u

const val GL_DOUBLE_EXT: UInt = 0x140au

const val GL_BGR_EXT: UInt = 0x80e0u

const val GL_BGRA_EXT: UInt = 0x80e1u

const val GL_COLOR_TABLE_FORMAT_EXT: UInt = 0x80d8u

const val GL_COLOR_TABLE_WIDTH_EXT: UInt = 0x80d9u

const val GL_COLOR_TABLE_RED_SIZE_EXT: UInt = 0x80dau

const val GL_COLOR_TABLE_GREEN_SIZE_EXT: UInt = 0x80dbu

const val GL_COLOR_TABLE_BLUE_SIZE_EXT: UInt = 0x80dcu

const val GL_COLOR_TABLE_ALPHA_SIZE_EXT: UInt = 0x80ddu

const val GL_COLOR_TABLE_LUMINANCE_SIZE_EXT: UInt = 0x80deu

const val GL_COLOR_TABLE_INTENSITY_SIZE_EXT: UInt = 0x80dfu

const val GL_COLOR_INDEX1_EXT: UInt = 0x80e2u

const val GL_COLOR_INDEX2_EXT: UInt = 0x80e3u

const val GL_COLOR_INDEX4_EXT: UInt = 0x80e4u

const val GL_COLOR_INDEX8_EXT: UInt = 0x80e5u

const val GL_COLOR_INDEX12_EXT: UInt = 0x80e6u

const val GL_COLOR_INDEX16_EXT: UInt = 0x80e7u

const val GL_MAX_ELEMENTS_VERTICES_WIN: UInt = 0x80e8u

const val GL_MAX_ELEMENTS_INDICES_WIN: UInt = 0x80e9u

const val GL_PHONG_WIN: UInt = 0x80eau

const val GL_PHONG_HINT_WIN: UInt = 0x80ebu

const val GL_FOG_SPECULAR_TEXTURE_WIN: UInt = 0x80ecu

const val GL_LOGIC_OP: UInt = 0xbf1u

const val GL_TEXTURE_COMPONENTS: UInt = 0x1003u

const val GLU_VERSION_1_1: UInt = 0x1u

const val GLU_VERSION_1_2: UInt = 0x1u

const val GLU_INVALID_ENUM: UInt = 0x18a24u

const val GLU_INVALID_VALUE: UInt = 0x18a25u

const val GLU_OUT_OF_MEMORY: UInt = 0x18a26u

const val GLU_INCOMPATIBLE_GL_VERSION: UInt = 0x18a27u

const val GLU_VERSION: UInt = 0x189c0u

const val GLU_EXTENSIONS: UInt = 0x189c1u

const val GLU_TRUE: UInt = 0x1u

const val GLU_FALSE: UInt = 0x0u

const val GLU_SMOOTH: UInt = 0x186a0u

const val GLU_FLAT: UInt = 0x186a1u

const val GLU_NONE: UInt = 0x186a2u

const val GLU_POINT: UInt = 0x186aau

const val GLU_LINE: UInt = 0x186abu

const val GLU_FILL: UInt = 0x186acu

const val GLU_SILHOUETTE: UInt = 0x186adu

const val GLU_OUTSIDE: UInt = 0x186b4u

const val GLU_INSIDE: UInt = 0x186b5u

const val GLU_TESS_WINDING_RULE: UInt = 0x1872cu

const val GLU_TESS_BOUNDARY_ONLY: UInt = 0x1872du

const val GLU_TESS_TOLERANCE: UInt = 0x1872eu

const val GLU_TESS_WINDING_ODD: UInt = 0x18722u

const val GLU_TESS_WINDING_NONZERO: UInt = 0x18723u

const val GLU_TESS_WINDING_POSITIVE: UInt = 0x18724u

const val GLU_TESS_WINDING_NEGATIVE: UInt = 0x18725u

const val GLU_TESS_WINDING_ABS_GEQ_TWO: UInt = 0x18726u

const val GLU_TESS_BEGIN: UInt = 0x18704u

const val GLU_TESS_VERTEX: UInt = 0x18705u

const val GLU_TESS_END: UInt = 0x18706u

const val GLU_TESS_ERROR: UInt = 0x18707u

const val GLU_TESS_EDGE_FLAG: UInt = 0x18708u

const val GLU_TESS_COMBINE: UInt = 0x18709u

const val GLU_TESS_BEGIN_DATA: UInt = 0x1870au

const val GLU_TESS_VERTEX_DATA: UInt = 0x1870bu

const val GLU_TESS_END_DATA: UInt = 0x1870cu

const val GLU_TESS_ERROR_DATA: UInt = 0x1870du

const val GLU_TESS_EDGE_FLAG_DATA: UInt = 0x1870eu

const val GLU_TESS_COMBINE_DATA: UInt = 0x1870fu

const val GLU_TESS_ERROR1: UInt = 0x18737u

const val GLU_TESS_ERROR2: UInt = 0x18738u

const val GLU_TESS_ERROR3: UInt = 0x18739u

const val GLU_TESS_ERROR4: UInt = 0x1873au

const val GLU_TESS_ERROR5: UInt = 0x1873bu

const val GLU_TESS_ERROR6: UInt = 0x1873cu

const val GLU_TESS_ERROR7: UInt = 0x1873du

const val GLU_TESS_ERROR8: UInt = 0x1873eu

const val GLU_TESS_MISSING_BEGIN_POLYGON: UInt = 0x18737u

const val GLU_TESS_MISSING_BEGIN_CONTOUR: UInt = 0x18738u

const val GLU_TESS_MISSING_END_POLYGON: UInt = 0x18739u

const val GLU_TESS_MISSING_END_CONTOUR: UInt = 0x1873au

const val GLU_TESS_COORD_TOO_LARGE: UInt = 0x1873bu

const val GLU_TESS_NEED_COMBINE_CALLBACK: UInt = 0x1873cu

const val GLU_AUTO_LOAD_MATRIX: UInt = 0x18768u

const val GLU_CULLING: UInt = 0x18769u

const val GLU_SAMPLING_TOLERANCE: UInt = 0x1876bu

const val GLU_DISPLAY_MODE: UInt = 0x1876cu

const val GLU_PARAMETRIC_TOLERANCE: UInt = 0x1876au

const val GLU_SAMPLING_METHOD: UInt = 0x1876du

const val GLU_U_STEP: UInt = 0x1876eu

const val GLU_V_STEP: UInt = 0x1876fu

const val GLU_PATH_LENGTH: UInt = 0x18777u

const val GLU_PARAMETRIC_ERROR: UInt = 0x18778u

const val GLU_DOMAIN_DISTANCE: UInt = 0x18779u

const val GLU_MAP1_TRIM_2: UInt = 0x18772u

const val GLU_MAP1_TRIM_3: UInt = 0x18773u

const val GLU_OUTLINE_POLYGON: UInt = 0x18790u

const val GLU_OUTLINE_PATCH: UInt = 0x18791u

const val GLU_NURBS_ERROR1: UInt = 0x1879bu

const val GLU_NURBS_ERROR2: UInt = 0x1879cu

const val GLU_NURBS_ERROR3: UInt = 0x1879du

const val GLU_NURBS_ERROR4: UInt = 0x1879eu

const val GLU_NURBS_ERROR5: UInt = 0x1879fu

const val GLU_NURBS_ERROR6: UInt = 0x187a0u

const val GLU_NURBS_ERROR7: UInt = 0x187a1u

const val GLU_NURBS_ERROR8: UInt = 0x187a2u

const val GLU_NURBS_ERROR9: UInt = 0x187a3u

const val GLU_NURBS_ERROR10: UInt = 0x187a4u

const val GLU_NURBS_ERROR11: UInt = 0x187a5u

const val GLU_NURBS_ERROR12: UInt = 0x187a6u

const val GLU_NURBS_ERROR13: UInt = 0x187a7u

const val GLU_NURBS_ERROR14: UInt = 0x187a8u

const val GLU_NURBS_ERROR15: UInt = 0x187a9u

const val GLU_NURBS_ERROR16: UInt = 0x187aau

const val GLU_NURBS_ERROR17: UInt = 0x187abu

const val GLU_NURBS_ERROR18: UInt = 0x187acu

const val GLU_NURBS_ERROR19: UInt = 0x187adu

const val GLU_NURBS_ERROR20: UInt = 0x187aeu

const val GLU_NURBS_ERROR21: UInt = 0x187afu

const val GLU_NURBS_ERROR22: UInt = 0x187b0u

const val GLU_NURBS_ERROR23: UInt = 0x187b1u

const val GLU_NURBS_ERROR24: UInt = 0x187b2u

const val GLU_NURBS_ERROR25: UInt = 0x187b3u

const val GLU_NURBS_ERROR26: UInt = 0x187b4u

const val GLU_NURBS_ERROR27: UInt = 0x187b5u

const val GLU_NURBS_ERROR28: UInt = 0x187b6u

const val GLU_NURBS_ERROR29: UInt = 0x187b7u

const val GLU_NURBS_ERROR30: UInt = 0x187b8u

const val GLU_NURBS_ERROR31: UInt = 0x187b9u

const val GLU_NURBS_ERROR32: UInt = 0x187bau

const val GLU_NURBS_ERROR33: UInt = 0x187bbu

const val GLU_NURBS_ERROR34: UInt = 0x187bcu

const val GLU_NURBS_ERROR35: UInt = 0x187bdu

const val GLU_NURBS_ERROR36: UInt = 0x187beu

const val GLU_NURBS_ERROR37: UInt = 0x187bfu

const val GLU_CW: UInt = 0x18718u

const val GLU_CCW: UInt = 0x18719u

const val GLU_INTERIOR: UInt = 0x1871au

const val GLU_EXTERIOR: UInt = 0x1871bu

const val GLU_UNKNOWN: UInt = 0x1871cu

const val GLU_BEGIN: UInt = 0x18704u

const val GLU_VERTEX: UInt = 0x18705u

const val GLU_END: UInt = 0x18706u

const val GLU_ERROR: UInt = 0x18707u

const val GLU_EDGE_FLAG: UInt = 0x18708u

fun ChoosePixelFormat(hdc: CPointer<*>?, ppfd: CPointer<*>?): Int = proc(procs, 0, "GDI32.dll", "ChoosePixelFormat").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hdc), address(ppfd))

fun ChoosePixelFormat(hdc: CValuesRef<*>?, ppfd: CValuesRef<*>?): Int = memScoped { ChoosePixelFormat(hdc?.getPointer(this), ppfd?.getPointer(this)) }

fun DescribePixelFormat(hdc: CPointer<*>?, iPixelFormat: Int, nBytes: UInt, ppfd: CPointer<*>?): Int = proc(procs, 1, "GDI32.dll", "DescribePixelFormat").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(hdc), iPixelFormat, nBytes.toInt(), address(ppfd))

fun DescribePixelFormat(hdc: CValuesRef<*>?, iPixelFormat: Int, nBytes: UInt, ppfd: CValuesRef<*>?): Int = memScoped { DescribePixelFormat(hdc?.getPointer(this), iPixelFormat, nBytes, ppfd?.getPointer(this)) }

fun GetPixelFormat(hdc: CPointer<*>?): Int = proc(procs, 2, "GDI32.dll", "GetPixelFormat").toCPointer<CFunction<(Long) -> Int>>()!!(address(hdc))

fun GetPixelFormat(hdc: CValuesRef<*>?): Int = memScoped { GetPixelFormat(hdc?.getPointer(this)) }

fun SetPixelFormat(hdc: CPointer<*>?, format: Int, ppfd: CPointer<*>?): Int = proc(procs, 3, "GDI32.dll", "SetPixelFormat").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(hdc), format, address(ppfd))

fun SetPixelFormat(hdc: CValuesRef<*>?, format: Int, ppfd: CValuesRef<*>?): Int = memScoped { SetPixelFormat(hdc?.getPointer(this), format, ppfd?.getPointer(this)) }

fun GetEnhMetaFilePixelFormat(hemf: CPointer<*>?, cbBuffer: UInt, ppfd: CPointer<*>?): UInt = proc(procs, 4, "GDI32.dll", "GetEnhMetaFilePixelFormat").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(hemf), cbBuffer.toInt(), address(ppfd)).toUInt()

fun GetEnhMetaFilePixelFormat(hemf: CValuesRef<*>?, cbBuffer: UInt, ppfd: CValuesRef<*>?): UInt = memScoped { GetEnhMetaFilePixelFormat(hemf?.getPointer(this), cbBuffer, ppfd?.getPointer(this)) }

fun wglCopyContext(param0: CPointer<*>?, param1: CPointer<*>?, param2: UInt): Int = proc(procs, 5, "OPENGL32.dll", "wglCopyContext").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(param0), address(param1), param2.toInt())

fun wglCopyContext(param0: CValuesRef<*>?, param1: CValuesRef<*>?, param2: UInt): Int = memScoped { wglCopyContext(param0?.getPointer(this), param1?.getPointer(this), param2) }

fun wglCreateContext(param0: CPointer<*>?): COpaquePointer? = proc(procs, 6, "OPENGL32.dll", "wglCreateContext").toCPointer<CFunction<(Long) -> Long>>()!!(address(param0)).toCPointer<COpaque>()

fun wglCreateContext(param0: CValuesRef<*>?): COpaquePointer? = memScoped { wglCreateContext(param0?.getPointer(this)) }

fun wglCreateLayerContext(param0: CPointer<*>?, param1: Int): COpaquePointer? = proc(procs, 7, "OPENGL32.dll", "wglCreateLayerContext").toCPointer<CFunction<(Long, Int) -> Long>>()!!(address(param0), param1).toCPointer<COpaque>()

fun wglCreateLayerContext(param0: CValuesRef<*>?, param1: Int): COpaquePointer? = memScoped { wglCreateLayerContext(param0?.getPointer(this), param1) }

fun wglDeleteContext(param0: CPointer<*>?): Int = proc(procs, 8, "OPENGL32.dll", "wglDeleteContext").toCPointer<CFunction<(Long) -> Int>>()!!(address(param0))

fun wglDeleteContext(param0: CValuesRef<*>?): Int = memScoped { wglDeleteContext(param0?.getPointer(this)) }

fun wglGetCurrentContext(): COpaquePointer? = proc(procs, 9, "OPENGL32.dll", "wglGetCurrentContext").toCPointer<CFunction<() -> Long>>()!!().toCPointer<COpaque>()

fun wglGetCurrentDC(): COpaquePointer? = proc(procs, 10, "OPENGL32.dll", "wglGetCurrentDC").toCPointer<CFunction<() -> Long>>()!!().toCPointer<COpaque>()

fun wglGetProcAddress(param0: CPointer<*>?): COpaquePointer? = proc(procs, 11, "OPENGL32.dll", "wglGetProcAddress").toCPointer<CFunction<(Long) -> Long>>()!!(address(param0)).toCPointer<COpaque>()

fun wglGetProcAddress(param0: CValuesRef<*>?): COpaquePointer? = memScoped { wglGetProcAddress(param0?.getPointer(this)) }

fun wglMakeCurrent(param0: CPointer<*>?, param1: CPointer<*>?): Int = proc(procs, 12, "OPENGL32.dll", "wglMakeCurrent").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(param0), address(param1))

fun wglMakeCurrent(param0: CValuesRef<*>?, param1: CValuesRef<*>?): Int = memScoped { wglMakeCurrent(param0?.getPointer(this), param1?.getPointer(this)) }

fun wglShareLists(param0: CPointer<*>?, param1: CPointer<*>?): Int = proc(procs, 13, "OPENGL32.dll", "wglShareLists").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(param0), address(param1))

fun wglShareLists(param0: CValuesRef<*>?, param1: CValuesRef<*>?): Int = memScoped { wglShareLists(param0?.getPointer(this), param1?.getPointer(this)) }

fun wglUseFontBitmapsA(param0: CPointer<*>?, param1: UInt, param2: UInt, param3: UInt): Int = proc(procs, 14, "OPENGL32.dll", "wglUseFontBitmapsA").toCPointer<CFunction<(Long, Int, Int, Int) -> Int>>()!!(address(param0), param1.toInt(), param2.toInt(), param3.toInt())

fun wglUseFontBitmapsA(param0: CValuesRef<*>?, param1: UInt, param2: UInt, param3: UInt): Int = memScoped { wglUseFontBitmapsA(param0?.getPointer(this), param1, param2, param3) }

fun wglUseFontBitmapsW(param0: CPointer<*>?, param1: UInt, param2: UInt, param3: UInt): Int = proc(procs, 15, "OPENGL32.dll", "wglUseFontBitmapsW").toCPointer<CFunction<(Long, Int, Int, Int) -> Int>>()!!(address(param0), param1.toInt(), param2.toInt(), param3.toInt())

fun wglUseFontBitmapsW(param0: CValuesRef<*>?, param1: UInt, param2: UInt, param3: UInt): Int = memScoped { wglUseFontBitmapsW(param0?.getPointer(this), param1, param2, param3) }

fun SwapBuffers(param0: CPointer<*>?): Int = proc(procs, 16, "GDI32.dll", "SwapBuffers").toCPointer<CFunction<(Long) -> Int>>()!!(address(param0))

fun SwapBuffers(param0: CValuesRef<*>?): Int = memScoped { SwapBuffers(param0?.getPointer(this)) }

fun wglUseFontOutlinesA(param0: CPointer<*>?, param1: UInt, param2: UInt, param3: UInt, param4: Float, param5: Float, param6: Int, param7: CPointer<*>?): Int = proc(procs, 17, "OPENGL32.dll", "wglUseFontOutlinesA").toCPointer<CFunction<(Long, Int, Int, Int, Float, Float, Int, Long) -> Int>>()!!(address(param0), param1.toInt(), param2.toInt(), param3.toInt(), param4, param5, param6, address(param7))

fun wglUseFontOutlinesA(param0: CValuesRef<*>?, param1: UInt, param2: UInt, param3: UInt, param4: Float, param5: Float, param6: Int, param7: CValuesRef<*>?): Int = memScoped { wglUseFontOutlinesA(param0?.getPointer(this), param1, param2, param3, param4, param5, param6, param7?.getPointer(this)) }

fun wglUseFontOutlinesW(param0: CPointer<*>?, param1: UInt, param2: UInt, param3: UInt, param4: Float, param5: Float, param6: Int, param7: CPointer<*>?): Int = proc(procs, 18, "OPENGL32.dll", "wglUseFontOutlinesW").toCPointer<CFunction<(Long, Int, Int, Int, Float, Float, Int, Long) -> Int>>()!!(address(param0), param1.toInt(), param2.toInt(), param3.toInt(), param4, param5, param6, address(param7))

fun wglUseFontOutlinesW(param0: CValuesRef<*>?, param1: UInt, param2: UInt, param3: UInt, param4: Float, param5: Float, param6: Int, param7: CValuesRef<*>?): Int = memScoped { wglUseFontOutlinesW(param0?.getPointer(this), param1, param2, param3, param4, param5, param6, param7?.getPointer(this)) }

fun wglDescribeLayerPlane(param0: CPointer<*>?, param1: Int, param2: Int, param3: UInt, param4: CPointer<*>?): Int = proc(procs, 19, "OPENGL32.dll", "wglDescribeLayerPlane").toCPointer<CFunction<(Long, Int, Int, Int, Long) -> Int>>()!!(address(param0), param1, param2, param3.toInt(), address(param4))

fun wglDescribeLayerPlane(param0: CValuesRef<*>?, param1: Int, param2: Int, param3: UInt, param4: CValuesRef<*>?): Int = memScoped { wglDescribeLayerPlane(param0?.getPointer(this), param1, param2, param3, param4?.getPointer(this)) }

fun wglSetLayerPaletteEntries(param0: CPointer<*>?, param1: Int, param2: Int, param3: Int, param4: CPointer<*>?): Int = proc(procs, 20, "OPENGL32.dll", "wglSetLayerPaletteEntries").toCPointer<CFunction<(Long, Int, Int, Int, Long) -> Int>>()!!(address(param0), param1, param2, param3, address(param4))

fun wglSetLayerPaletteEntries(param0: CValuesRef<*>?, param1: Int, param2: Int, param3: Int, param4: CValuesRef<*>?): Int = memScoped { wglSetLayerPaletteEntries(param0?.getPointer(this), param1, param2, param3, param4?.getPointer(this)) }

fun wglGetLayerPaletteEntries(param0: CPointer<*>?, param1: Int, param2: Int, param3: Int, param4: CPointer<*>?): Int = proc(procs, 21, "OPENGL32.dll", "wglGetLayerPaletteEntries").toCPointer<CFunction<(Long, Int, Int, Int, Long) -> Int>>()!!(address(param0), param1, param2, param3, address(param4))

fun wglGetLayerPaletteEntries(param0: CValuesRef<*>?, param1: Int, param2: Int, param3: Int, param4: CValuesRef<*>?): Int = memScoped { wglGetLayerPaletteEntries(param0?.getPointer(this), param1, param2, param3, param4?.getPointer(this)) }

fun wglRealizeLayerPalette(param0: CPointer<*>?, param1: Int, param2: Int): Int = proc(procs, 22, "OPENGL32.dll", "wglRealizeLayerPalette").toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(param0), param1, param2)

fun wglRealizeLayerPalette(param0: CValuesRef<*>?, param1: Int, param2: Int): Int = memScoped { wglRealizeLayerPalette(param0?.getPointer(this), param1, param2) }

fun wglSwapLayerBuffers(param0: CPointer<*>?, param1: UInt): Int = proc(procs, 23, "OPENGL32.dll", "wglSwapLayerBuffers").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(param0), param1.toInt())

fun wglSwapLayerBuffers(param0: CValuesRef<*>?, param1: UInt): Int = memScoped { wglSwapLayerBuffers(param0?.getPointer(this), param1) }

fun glAccum(op0: UInt, value0: Float): Unit = proc(procs, 24, "OPENGL32.dll", "glAccum").toCPointer<CFunction<(Int, Float) -> Unit>>()!!(op0.toInt(), value0)

fun glAlphaFunc(func: UInt, ref: Float): Unit = proc(procs, 25, "OPENGL32.dll", "glAlphaFunc").toCPointer<CFunction<(Int, Float) -> Unit>>()!!(func.toInt(), ref)

fun glAreTexturesResident(n: Int, textures: CPointer<*>?, residences: CPointer<*>?): UByte = proc(procs, 26, "OPENGL32.dll", "glAreTexturesResident").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(n, address(textures), address(residences)).toUByte()

fun glAreTexturesResident(n: Int, textures: CValuesRef<*>?, residences: CValuesRef<*>?): UByte = memScoped { glAreTexturesResident(n, textures?.getPointer(this), residences?.getPointer(this)) }

fun glArrayElement(i: Int): Unit = proc(procs, 27, "OPENGL32.dll", "glArrayElement").toCPointer<CFunction<(Int) -> Unit>>()!!(i)

fun glBegin(mode: UInt): Unit = proc(procs, 28, "OPENGL32.dll", "glBegin").toCPointer<CFunction<(Int) -> Unit>>()!!(mode.toInt())

fun glBindTexture(target: UInt, texture: UInt): Unit = proc(procs, 29, "OPENGL32.dll", "glBindTexture").toCPointer<CFunction<(Int, Int) -> Unit>>()!!(target.toInt(), texture.toInt())

fun glBitmap(width: Int, height: Int, xorig: Float, yorig: Float, xmove: Float, ymove: Float, bitmap: CPointer<*>?): Unit = proc(procs, 30, "OPENGL32.dll", "glBitmap").toCPointer<CFunction<(Int, Int, Float, Float, Float, Float, Long) -> Unit>>()!!(width, height, xorig, yorig, xmove, ymove, address(bitmap))

fun glBitmap(width: Int, height: Int, xorig: Float, yorig: Float, xmove: Float, ymove: Float, bitmap: CValuesRef<*>?): Unit = memScoped { glBitmap(width, height, xorig, yorig, xmove, ymove, bitmap?.getPointer(this)) }

fun glBlendFunc(sfactor: UInt, dfactor: UInt): Unit = proc(procs, 31, "OPENGL32.dll", "glBlendFunc").toCPointer<CFunction<(Int, Int) -> Unit>>()!!(sfactor.toInt(), dfactor.toInt())

fun glCallList(list: UInt): Unit = proc(procs, 32, "OPENGL32.dll", "glCallList").toCPointer<CFunction<(Int) -> Unit>>()!!(list.toInt())

fun glCallLists(n: Int, type: UInt, lists: CPointer<*>?): Unit = proc(procs, 33, "OPENGL32.dll", "glCallLists").toCPointer<CFunction<(Int, Int, Long) -> Unit>>()!!(n, type.toInt(), address(lists))

fun glCallLists(n: Int, type: UInt, lists: CValuesRef<*>?): Unit = memScoped { glCallLists(n, type, lists?.getPointer(this)) }

fun glClear(mask: UInt): Unit = proc(procs, 34, "OPENGL32.dll", "glClear").toCPointer<CFunction<(Int) -> Unit>>()!!(mask.toInt())

fun glClearAccum(red: Float, green: Float, blue: Float, alpha: Float): Unit = proc(procs, 35, "OPENGL32.dll", "glClearAccum").toCPointer<CFunction<(Float, Float, Float, Float) -> Unit>>()!!(red, green, blue, alpha)

fun glClearColor(red: Float, green: Float, blue: Float, alpha: Float): Unit = proc(procs, 36, "OPENGL32.dll", "glClearColor").toCPointer<CFunction<(Float, Float, Float, Float) -> Unit>>()!!(red, green, blue, alpha)

fun glClearDepth(depth: Double): Unit = proc(procs, 37, "OPENGL32.dll", "glClearDepth").toCPointer<CFunction<(Double) -> Unit>>()!!(depth)

fun glClearIndex(c: Float): Unit = proc(procs, 38, "OPENGL32.dll", "glClearIndex").toCPointer<CFunction<(Float) -> Unit>>()!!(c)

fun glClearStencil(s: Int): Unit = proc(procs, 39, "OPENGL32.dll", "glClearStencil").toCPointer<CFunction<(Int) -> Unit>>()!!(s)

fun glClipPlane(plane: UInt, equation: CPointer<*>?): Unit = proc(procs, 40, "OPENGL32.dll", "glClipPlane").toCPointer<CFunction<(Int, Long) -> Unit>>()!!(plane.toInt(), address(equation))

fun glClipPlane(plane: UInt, equation: CValuesRef<*>?): Unit = memScoped { glClipPlane(plane, equation?.getPointer(this)) }

fun glColor3b(red: Byte, green: Byte, blue: Byte): Unit = proc(procs, 41, "OPENGL32.dll", "glColor3b").toCPointer<CFunction<(Int, Int, Int) -> Unit>>()!!(red.toInt(), green.toInt(), blue.toInt())

fun glColor3bv(v: CPointer<*>?): Unit = proc(procs, 42, "OPENGL32.dll", "glColor3bv").toCPointer<CFunction<(Long) -> Unit>>()!!(address(v))

fun glColor3bv(v: CValuesRef<*>?): Unit = memScoped { glColor3bv(v?.getPointer(this)) }

fun glColor3d(red: Double, green: Double, blue: Double): Unit = proc(procs, 43, "OPENGL32.dll", "glColor3d").toCPointer<CFunction<(Double, Double, Double) -> Unit>>()!!(red, green, blue)

fun glColor3dv(v: CPointer<*>?): Unit = proc(procs, 44, "OPENGL32.dll", "glColor3dv").toCPointer<CFunction<(Long) -> Unit>>()!!(address(v))

fun glColor3dv(v: CValuesRef<*>?): Unit = memScoped { glColor3dv(v?.getPointer(this)) }

fun glColor3f(red: Float, green: Float, blue: Float): Unit = proc(procs, 45, "OPENGL32.dll", "glColor3f").toCPointer<CFunction<(Float, Float, Float) -> Unit>>()!!(red, green, blue)

fun glColor3fv(v: CPointer<*>?): Unit = proc(procs, 46, "OPENGL32.dll", "glColor3fv").toCPointer<CFunction<(Long) -> Unit>>()!!(address(v))

fun glColor3fv(v: CValuesRef<*>?): Unit = memScoped { glColor3fv(v?.getPointer(this)) }

fun glColor3i(red: Int, green: Int, blue: Int): Unit = proc(procs, 47, "OPENGL32.dll", "glColor3i").toCPointer<CFunction<(Int, Int, Int) -> Unit>>()!!(red, green, blue)

fun glColor3iv(v: CPointer<*>?): Unit = proc(procs, 48, "OPENGL32.dll", "glColor3iv").toCPointer<CFunction<(Long) -> Unit>>()!!(address(v))

fun glColor3iv(v: CValuesRef<*>?): Unit = memScoped { glColor3iv(v?.getPointer(this)) }

fun glColor3s(red: Short, green: Short, blue: Short): Unit = proc(procs, 49, "OPENGL32.dll", "glColor3s").toCPointer<CFunction<(Int, Int, Int) -> Unit>>()!!(red.toInt(), green.toInt(), blue.toInt())

fun glColor3sv(v: CPointer<*>?): Unit = proc(procs, 50, "OPENGL32.dll", "glColor3sv").toCPointer<CFunction<(Long) -> Unit>>()!!(address(v))

fun glColor3sv(v: CValuesRef<*>?): Unit = memScoped { glColor3sv(v?.getPointer(this)) }

fun glColor3ub(red: UByte, green: UByte, blue: UByte): Unit = proc(procs, 51, "OPENGL32.dll", "glColor3ub").toCPointer<CFunction<(Int, Int, Int) -> Unit>>()!!(red.toInt(), green.toInt(), blue.toInt())

fun glColor3ubv(v: CPointer<*>?): Unit = proc(procs, 52, "OPENGL32.dll", "glColor3ubv").toCPointer<CFunction<(Long) -> Unit>>()!!(address(v))

fun glColor3ubv(v: CValuesRef<*>?): Unit = memScoped { glColor3ubv(v?.getPointer(this)) }

fun glColor3ui(red: UInt, green: UInt, blue: UInt): Unit = proc(procs, 53, "OPENGL32.dll", "glColor3ui").toCPointer<CFunction<(Int, Int, Int) -> Unit>>()!!(red.toInt(), green.toInt(), blue.toInt())

fun glColor3uiv(v: CPointer<*>?): Unit = proc(procs, 54, "OPENGL32.dll", "glColor3uiv").toCPointer<CFunction<(Long) -> Unit>>()!!(address(v))

fun glColor3uiv(v: CValuesRef<*>?): Unit = memScoped { glColor3uiv(v?.getPointer(this)) }

fun glColor3us(red: UShort, green: UShort, blue: UShort): Unit = proc(procs, 55, "OPENGL32.dll", "glColor3us").toCPointer<CFunction<(Int, Int, Int) -> Unit>>()!!(red.toInt(), green.toInt(), blue.toInt())

fun glColor3usv(v: CPointer<*>?): Unit = proc(procs, 56, "OPENGL32.dll", "glColor3usv").toCPointer<CFunction<(Long) -> Unit>>()!!(address(v))

fun glColor3usv(v: CValuesRef<*>?): Unit = memScoped { glColor3usv(v?.getPointer(this)) }

fun glColor4b(red: Byte, green: Byte, blue: Byte, alpha: Byte): Unit = proc(procs, 57, "OPENGL32.dll", "glColor4b").toCPointer<CFunction<(Int, Int, Int, Int) -> Unit>>()!!(red.toInt(), green.toInt(), blue.toInt(), alpha.toInt())

fun glColor4bv(v: CPointer<*>?): Unit = proc(procs, 58, "OPENGL32.dll", "glColor4bv").toCPointer<CFunction<(Long) -> Unit>>()!!(address(v))

fun glColor4bv(v: CValuesRef<*>?): Unit = memScoped { glColor4bv(v?.getPointer(this)) }

fun glColor4d(red: Double, green: Double, blue: Double, alpha: Double): Unit = proc(procs, 59, "OPENGL32.dll", "glColor4d").toCPointer<CFunction<(Double, Double, Double, Double) -> Unit>>()!!(red, green, blue, alpha)

fun glColor4dv(v: CPointer<*>?): Unit = proc(procs, 60, "OPENGL32.dll", "glColor4dv").toCPointer<CFunction<(Long) -> Unit>>()!!(address(v))

fun glColor4dv(v: CValuesRef<*>?): Unit = memScoped { glColor4dv(v?.getPointer(this)) }

fun glColor4f(red: Float, green: Float, blue: Float, alpha: Float): Unit = proc(procs, 61, "OPENGL32.dll", "glColor4f").toCPointer<CFunction<(Float, Float, Float, Float) -> Unit>>()!!(red, green, blue, alpha)

fun glColor4fv(v: CPointer<*>?): Unit = proc(procs, 62, "OPENGL32.dll", "glColor4fv").toCPointer<CFunction<(Long) -> Unit>>()!!(address(v))

fun glColor4fv(v: CValuesRef<*>?): Unit = memScoped { glColor4fv(v?.getPointer(this)) }

fun glColor4i(red: Int, green: Int, blue: Int, alpha: Int): Unit = proc(procs, 63, "OPENGL32.dll", "glColor4i").toCPointer<CFunction<(Int, Int, Int, Int) -> Unit>>()!!(red, green, blue, alpha)

fun glColor4iv(v: CPointer<*>?): Unit = proc(procs, 64, "OPENGL32.dll", "glColor4iv").toCPointer<CFunction<(Long) -> Unit>>()!!(address(v))

fun glColor4iv(v: CValuesRef<*>?): Unit = memScoped { glColor4iv(v?.getPointer(this)) }

fun glColor4s(red: Short, green: Short, blue: Short, alpha: Short): Unit = proc(procs, 65, "OPENGL32.dll", "glColor4s").toCPointer<CFunction<(Int, Int, Int, Int) -> Unit>>()!!(red.toInt(), green.toInt(), blue.toInt(), alpha.toInt())

fun glColor4sv(v: CPointer<*>?): Unit = proc(procs, 66, "OPENGL32.dll", "glColor4sv").toCPointer<CFunction<(Long) -> Unit>>()!!(address(v))

fun glColor4sv(v: CValuesRef<*>?): Unit = memScoped { glColor4sv(v?.getPointer(this)) }

fun glColor4ub(red: UByte, green: UByte, blue: UByte, alpha: UByte): Unit = proc(procs, 67, "OPENGL32.dll", "glColor4ub").toCPointer<CFunction<(Int, Int, Int, Int) -> Unit>>()!!(red.toInt(), green.toInt(), blue.toInt(), alpha.toInt())

fun glColor4ubv(v: CPointer<*>?): Unit = proc(procs, 68, "OPENGL32.dll", "glColor4ubv").toCPointer<CFunction<(Long) -> Unit>>()!!(address(v))

fun glColor4ubv(v: CValuesRef<*>?): Unit = memScoped { glColor4ubv(v?.getPointer(this)) }

fun glColor4ui(red: UInt, green: UInt, blue: UInt, alpha: UInt): Unit = proc(procs, 69, "OPENGL32.dll", "glColor4ui").toCPointer<CFunction<(Int, Int, Int, Int) -> Unit>>()!!(red.toInt(), green.toInt(), blue.toInt(), alpha.toInt())

fun glColor4uiv(v: CPointer<*>?): Unit = proc(procs, 70, "OPENGL32.dll", "glColor4uiv").toCPointer<CFunction<(Long) -> Unit>>()!!(address(v))

fun glColor4uiv(v: CValuesRef<*>?): Unit = memScoped { glColor4uiv(v?.getPointer(this)) }

fun glColor4us(red: UShort, green: UShort, blue: UShort, alpha: UShort): Unit = proc(procs, 71, "OPENGL32.dll", "glColor4us").toCPointer<CFunction<(Int, Int, Int, Int) -> Unit>>()!!(red.toInt(), green.toInt(), blue.toInt(), alpha.toInt())

fun glColor4usv(v: CPointer<*>?): Unit = proc(procs, 72, "OPENGL32.dll", "glColor4usv").toCPointer<CFunction<(Long) -> Unit>>()!!(address(v))

fun glColor4usv(v: CValuesRef<*>?): Unit = memScoped { glColor4usv(v?.getPointer(this)) }

fun glColorMask(red: UByte, green: UByte, blue: UByte, alpha: UByte): Unit = proc(procs, 73, "OPENGL32.dll", "glColorMask").toCPointer<CFunction<(Int, Int, Int, Int) -> Unit>>()!!(red.toInt(), green.toInt(), blue.toInt(), alpha.toInt())

fun glColorMaterial(face: UInt, mode: UInt): Unit = proc(procs, 74, "OPENGL32.dll", "glColorMaterial").toCPointer<CFunction<(Int, Int) -> Unit>>()!!(face.toInt(), mode.toInt())

fun glColorPointer(size: Int, type: UInt, stride: Int, pointer: CPointer<*>?): Unit = proc(procs, 75, "OPENGL32.dll", "glColorPointer").toCPointer<CFunction<(Int, Int, Int, Long) -> Unit>>()!!(size, type.toInt(), stride, address(pointer))

fun glColorPointer(size: Int, type: UInt, stride: Int, pointer: CValuesRef<*>?): Unit = memScoped { glColorPointer(size, type, stride, pointer?.getPointer(this)) }

fun glCopyPixels(x: Int, y: Int, width: Int, height: Int, type: UInt): Unit = proc(procs, 76, "OPENGL32.dll", "glCopyPixels").toCPointer<CFunction<(Int, Int, Int, Int, Int) -> Unit>>()!!(x, y, width, height, type.toInt())

fun glCopyTexImage1D(target: UInt, level: Int, internalFormat: UInt, x: Int, y: Int, width: Int, border: Int): Unit = proc(procs, 77, "OPENGL32.dll", "glCopyTexImage1D").toCPointer<CFunction<(Int, Int, Int, Int, Int, Int, Int) -> Unit>>()!!(target.toInt(), level, internalFormat.toInt(), x, y, width, border)

fun glCopyTexImage2D(target: UInt, level: Int, internalFormat: UInt, x: Int, y: Int, width: Int, height: Int, border: Int): Unit = proc(procs, 78, "OPENGL32.dll", "glCopyTexImage2D").toCPointer<CFunction<(Int, Int, Int, Int, Int, Int, Int, Int) -> Unit>>()!!(target.toInt(), level, internalFormat.toInt(), x, y, width, height, border)

fun glCopyTexSubImage1D(target: UInt, level: Int, xoffset: Int, x: Int, y: Int, width: Int): Unit = proc(procs, 79, "OPENGL32.dll", "glCopyTexSubImage1D").toCPointer<CFunction<(Int, Int, Int, Int, Int, Int) -> Unit>>()!!(target.toInt(), level, xoffset, x, y, width)

fun glCopyTexSubImage2D(target: UInt, level: Int, xoffset: Int, yoffset: Int, x: Int, y: Int, width: Int, height: Int): Unit = proc(procs, 80, "OPENGL32.dll", "glCopyTexSubImage2D").toCPointer<CFunction<(Int, Int, Int, Int, Int, Int, Int, Int) -> Unit>>()!!(target.toInt(), level, xoffset, yoffset, x, y, width, height)

fun glCullFace(mode: UInt): Unit = proc(procs, 81, "OPENGL32.dll", "glCullFace").toCPointer<CFunction<(Int) -> Unit>>()!!(mode.toInt())

fun glDeleteLists(list: UInt, range: Int): Unit = proc(procs, 82, "OPENGL32.dll", "glDeleteLists").toCPointer<CFunction<(Int, Int) -> Unit>>()!!(list.toInt(), range)

fun glDeleteTextures(n: Int, textures: CPointer<*>?): Unit = proc(procs, 83, "OPENGL32.dll", "glDeleteTextures").toCPointer<CFunction<(Int, Long) -> Unit>>()!!(n, address(textures))

fun glDeleteTextures(n: Int, textures: CValuesRef<*>?): Unit = memScoped { glDeleteTextures(n, textures?.getPointer(this)) }

fun glDepthFunc(func: UInt): Unit = proc(procs, 84, "OPENGL32.dll", "glDepthFunc").toCPointer<CFunction<(Int) -> Unit>>()!!(func.toInt())

fun glDepthMask(flag: UByte): Unit = proc(procs, 85, "OPENGL32.dll", "glDepthMask").toCPointer<CFunction<(Int) -> Unit>>()!!(flag.toInt())

fun glDepthRange(zNear: Double, zFar: Double): Unit = proc(procs, 86, "OPENGL32.dll", "glDepthRange").toCPointer<CFunction<(Double, Double) -> Unit>>()!!(zNear, zFar)

fun glDisable(cap: UInt): Unit = proc(procs, 87, "OPENGL32.dll", "glDisable").toCPointer<CFunction<(Int) -> Unit>>()!!(cap.toInt())

fun glDisableClientState(array: UInt): Unit = proc(procs, 88, "OPENGL32.dll", "glDisableClientState").toCPointer<CFunction<(Int) -> Unit>>()!!(array.toInt())

fun glDrawArrays(mode: UInt, first: Int, count: Int): Unit = proc(procs, 89, "OPENGL32.dll", "glDrawArrays").toCPointer<CFunction<(Int, Int, Int) -> Unit>>()!!(mode.toInt(), first, count)

fun glDrawBuffer(mode: UInt): Unit = proc(procs, 90, "OPENGL32.dll", "glDrawBuffer").toCPointer<CFunction<(Int) -> Unit>>()!!(mode.toInt())

fun glDrawElements(mode: UInt, count: Int, type: UInt, indices: CPointer<*>?): Unit = proc(procs, 91, "OPENGL32.dll", "glDrawElements").toCPointer<CFunction<(Int, Int, Int, Long) -> Unit>>()!!(mode.toInt(), count, type.toInt(), address(indices))

fun glDrawElements(mode: UInt, count: Int, type: UInt, indices: CValuesRef<*>?): Unit = memScoped { glDrawElements(mode, count, type, indices?.getPointer(this)) }

fun glDrawPixels(width: Int, height: Int, format: UInt, type: UInt, pixels: CPointer<*>?): Unit = proc(procs, 92, "OPENGL32.dll", "glDrawPixels").toCPointer<CFunction<(Int, Int, Int, Int, Long) -> Unit>>()!!(width, height, format.toInt(), type.toInt(), address(pixels))

fun glDrawPixels(width: Int, height: Int, format: UInt, type: UInt, pixels: CValuesRef<*>?): Unit = memScoped { glDrawPixels(width, height, format, type, pixels?.getPointer(this)) }

fun glEdgeFlag(flag: UByte): Unit = proc(procs, 93, "OPENGL32.dll", "glEdgeFlag").toCPointer<CFunction<(Int) -> Unit>>()!!(flag.toInt())

fun glEdgeFlagPointer(stride: Int, pointer: CPointer<*>?): Unit = proc(procs, 94, "OPENGL32.dll", "glEdgeFlagPointer").toCPointer<CFunction<(Int, Long) -> Unit>>()!!(stride, address(pointer))

fun glEdgeFlagPointer(stride: Int, pointer: CValuesRef<*>?): Unit = memScoped { glEdgeFlagPointer(stride, pointer?.getPointer(this)) }

fun glEdgeFlagv(flag: CPointer<*>?): Unit = proc(procs, 95, "OPENGL32.dll", "glEdgeFlagv").toCPointer<CFunction<(Long) -> Unit>>()!!(address(flag))

fun glEdgeFlagv(flag: CValuesRef<*>?): Unit = memScoped { glEdgeFlagv(flag?.getPointer(this)) }

fun glEnable(cap: UInt): Unit = proc(procs, 96, "OPENGL32.dll", "glEnable").toCPointer<CFunction<(Int) -> Unit>>()!!(cap.toInt())

fun glEnableClientState(array: UInt): Unit = proc(procs, 97, "OPENGL32.dll", "glEnableClientState").toCPointer<CFunction<(Int) -> Unit>>()!!(array.toInt())

fun glEnd(): Unit = proc(procs, 98, "OPENGL32.dll", "glEnd").toCPointer<CFunction<() -> Unit>>()!!()

fun glEndList(): Unit = proc(procs, 99, "OPENGL32.dll", "glEndList").toCPointer<CFunction<() -> Unit>>()!!()

fun glEvalCoord1d(u: Double): Unit = proc(procs, 100, "OPENGL32.dll", "glEvalCoord1d").toCPointer<CFunction<(Double) -> Unit>>()!!(u)

fun glEvalCoord1dv(u: CPointer<*>?): Unit = proc(procs, 101, "OPENGL32.dll", "glEvalCoord1dv").toCPointer<CFunction<(Long) -> Unit>>()!!(address(u))

fun glEvalCoord1dv(u: CValuesRef<*>?): Unit = memScoped { glEvalCoord1dv(u?.getPointer(this)) }

fun glEvalCoord1f(u: Float): Unit = proc(procs, 102, "OPENGL32.dll", "glEvalCoord1f").toCPointer<CFunction<(Float) -> Unit>>()!!(u)

fun glEvalCoord1fv(u: CPointer<*>?): Unit = proc(procs, 103, "OPENGL32.dll", "glEvalCoord1fv").toCPointer<CFunction<(Long) -> Unit>>()!!(address(u))

fun glEvalCoord1fv(u: CValuesRef<*>?): Unit = memScoped { glEvalCoord1fv(u?.getPointer(this)) }

fun glEvalCoord2d(u: Double, v: Double): Unit = proc(procs, 104, "OPENGL32.dll", "glEvalCoord2d").toCPointer<CFunction<(Double, Double) -> Unit>>()!!(u, v)

fun glEvalCoord2dv(u: CPointer<*>?): Unit = proc(procs, 105, "OPENGL32.dll", "glEvalCoord2dv").toCPointer<CFunction<(Long) -> Unit>>()!!(address(u))

fun glEvalCoord2dv(u: CValuesRef<*>?): Unit = memScoped { glEvalCoord2dv(u?.getPointer(this)) }

fun glEvalCoord2f(u: Float, v: Float): Unit = proc(procs, 106, "OPENGL32.dll", "glEvalCoord2f").toCPointer<CFunction<(Float, Float) -> Unit>>()!!(u, v)

fun glEvalCoord2fv(u: CPointer<*>?): Unit = proc(procs, 107, "OPENGL32.dll", "glEvalCoord2fv").toCPointer<CFunction<(Long) -> Unit>>()!!(address(u))

fun glEvalCoord2fv(u: CValuesRef<*>?): Unit = memScoped { glEvalCoord2fv(u?.getPointer(this)) }

fun glEvalMesh1(mode: UInt, i1: Int, i2: Int): Unit = proc(procs, 108, "OPENGL32.dll", "glEvalMesh1").toCPointer<CFunction<(Int, Int, Int) -> Unit>>()!!(mode.toInt(), i1, i2)

fun glEvalMesh2(mode: UInt, i1: Int, i2: Int, j1: Int, j2: Int): Unit = proc(procs, 109, "OPENGL32.dll", "glEvalMesh2").toCPointer<CFunction<(Int, Int, Int, Int, Int) -> Unit>>()!!(mode.toInt(), i1, i2, j1, j2)

fun glEvalPoint1(i: Int): Unit = proc(procs, 110, "OPENGL32.dll", "glEvalPoint1").toCPointer<CFunction<(Int) -> Unit>>()!!(i)

fun glEvalPoint2(i: Int, j: Int): Unit = proc(procs, 111, "OPENGL32.dll", "glEvalPoint2").toCPointer<CFunction<(Int, Int) -> Unit>>()!!(i, j)

fun glFeedbackBuffer(size: Int, type: UInt, buffer: CPointer<*>?): Unit = proc(procs, 112, "OPENGL32.dll", "glFeedbackBuffer").toCPointer<CFunction<(Int, Int, Long) -> Unit>>()!!(size, type.toInt(), address(buffer))

fun glFeedbackBuffer(size: Int, type: UInt, buffer: CValuesRef<*>?): Unit = memScoped { glFeedbackBuffer(size, type, buffer?.getPointer(this)) }

fun glFinish(): Unit = proc(procs, 113, "OPENGL32.dll", "glFinish").toCPointer<CFunction<() -> Unit>>()!!()

fun glFlush(): Unit = proc(procs, 114, "OPENGL32.dll", "glFlush").toCPointer<CFunction<() -> Unit>>()!!()

fun glFogf(pname: UInt, param1: Float): Unit = proc(procs, 115, "OPENGL32.dll", "glFogf").toCPointer<CFunction<(Int, Float) -> Unit>>()!!(pname.toInt(), param1)

fun glFogfv(pname: UInt, params: CPointer<*>?): Unit = proc(procs, 116, "OPENGL32.dll", "glFogfv").toCPointer<CFunction<(Int, Long) -> Unit>>()!!(pname.toInt(), address(params))

fun glFogfv(pname: UInt, params: CValuesRef<*>?): Unit = memScoped { glFogfv(pname, params?.getPointer(this)) }

fun glFogi(pname: UInt, param1: Int): Unit = proc(procs, 117, "OPENGL32.dll", "glFogi").toCPointer<CFunction<(Int, Int) -> Unit>>()!!(pname.toInt(), param1)

fun glFogiv(pname: UInt, params: CPointer<*>?): Unit = proc(procs, 118, "OPENGL32.dll", "glFogiv").toCPointer<CFunction<(Int, Long) -> Unit>>()!!(pname.toInt(), address(params))

fun glFogiv(pname: UInt, params: CValuesRef<*>?): Unit = memScoped { glFogiv(pname, params?.getPointer(this)) }

fun glFrontFace(mode: UInt): Unit = proc(procs, 119, "OPENGL32.dll", "glFrontFace").toCPointer<CFunction<(Int) -> Unit>>()!!(mode.toInt())

fun glFrustum(left: Double, right: Double, bottom: Double, top: Double, zNear: Double, zFar: Double): Unit = proc(procs, 120, "OPENGL32.dll", "glFrustum").toCPointer<CFunction<(Double, Double, Double, Double, Double, Double) -> Unit>>()!!(left, right, bottom, top, zNear, zFar)

fun glGenLists(range: Int): UInt = proc(procs, 121, "OPENGL32.dll", "glGenLists").toCPointer<CFunction<(Int) -> Int>>()!!(range).toUInt()

fun glGenTextures(n: Int, textures: CPointer<*>?): Unit = proc(procs, 122, "OPENGL32.dll", "glGenTextures").toCPointer<CFunction<(Int, Long) -> Unit>>()!!(n, address(textures))

fun glGenTextures(n: Int, textures: CValuesRef<*>?): Unit = memScoped { glGenTextures(n, textures?.getPointer(this)) }

fun glGetBooleanv(pname: UInt, params: CPointer<*>?): Unit = proc(procs, 123, "OPENGL32.dll", "glGetBooleanv").toCPointer<CFunction<(Int, Long) -> Unit>>()!!(pname.toInt(), address(params))

fun glGetBooleanv(pname: UInt, params: CValuesRef<*>?): Unit = memScoped { glGetBooleanv(pname, params?.getPointer(this)) }

fun glGetClipPlane(plane: UInt, equation: CPointer<*>?): Unit = proc(procs, 124, "OPENGL32.dll", "glGetClipPlane").toCPointer<CFunction<(Int, Long) -> Unit>>()!!(plane.toInt(), address(equation))

fun glGetClipPlane(plane: UInt, equation: CValuesRef<*>?): Unit = memScoped { glGetClipPlane(plane, equation?.getPointer(this)) }

fun glGetDoublev(pname: UInt, params: CPointer<*>?): Unit = proc(procs, 125, "OPENGL32.dll", "glGetDoublev").toCPointer<CFunction<(Int, Long) -> Unit>>()!!(pname.toInt(), address(params))

fun glGetDoublev(pname: UInt, params: CValuesRef<*>?): Unit = memScoped { glGetDoublev(pname, params?.getPointer(this)) }

fun glGetError(): UInt = proc(procs, 126, "OPENGL32.dll", "glGetError").toCPointer<CFunction<() -> Int>>()!!().toUInt()

fun glGetFloatv(pname: UInt, params: CPointer<*>?): Unit = proc(procs, 127, "OPENGL32.dll", "glGetFloatv").toCPointer<CFunction<(Int, Long) -> Unit>>()!!(pname.toInt(), address(params))

fun glGetFloatv(pname: UInt, params: CValuesRef<*>?): Unit = memScoped { glGetFloatv(pname, params?.getPointer(this)) }

fun glGetIntegerv(pname: UInt, params: CPointer<*>?): Unit = proc(procs, 128, "OPENGL32.dll", "glGetIntegerv").toCPointer<CFunction<(Int, Long) -> Unit>>()!!(pname.toInt(), address(params))

fun glGetIntegerv(pname: UInt, params: CValuesRef<*>?): Unit = memScoped { glGetIntegerv(pname, params?.getPointer(this)) }

fun glGetLightfv(light: UInt, pname: UInt, params: CPointer<*>?): Unit = proc(procs, 129, "OPENGL32.dll", "glGetLightfv").toCPointer<CFunction<(Int, Int, Long) -> Unit>>()!!(light.toInt(), pname.toInt(), address(params))

fun glGetLightfv(light: UInt, pname: UInt, params: CValuesRef<*>?): Unit = memScoped { glGetLightfv(light, pname, params?.getPointer(this)) }

fun glGetLightiv(light: UInt, pname: UInt, params: CPointer<*>?): Unit = proc(procs, 130, "OPENGL32.dll", "glGetLightiv").toCPointer<CFunction<(Int, Int, Long) -> Unit>>()!!(light.toInt(), pname.toInt(), address(params))

fun glGetLightiv(light: UInt, pname: UInt, params: CValuesRef<*>?): Unit = memScoped { glGetLightiv(light, pname, params?.getPointer(this)) }

fun glGetMapdv(target: UInt, query: UInt, v: CPointer<*>?): Unit = proc(procs, 131, "OPENGL32.dll", "glGetMapdv").toCPointer<CFunction<(Int, Int, Long) -> Unit>>()!!(target.toInt(), query.toInt(), address(v))

fun glGetMapdv(target: UInt, query: UInt, v: CValuesRef<*>?): Unit = memScoped { glGetMapdv(target, query, v?.getPointer(this)) }

fun glGetMapfv(target: UInt, query: UInt, v: CPointer<*>?): Unit = proc(procs, 132, "OPENGL32.dll", "glGetMapfv").toCPointer<CFunction<(Int, Int, Long) -> Unit>>()!!(target.toInt(), query.toInt(), address(v))

fun glGetMapfv(target: UInt, query: UInt, v: CValuesRef<*>?): Unit = memScoped { glGetMapfv(target, query, v?.getPointer(this)) }

fun glGetMapiv(target: UInt, query: UInt, v: CPointer<*>?): Unit = proc(procs, 133, "OPENGL32.dll", "glGetMapiv").toCPointer<CFunction<(Int, Int, Long) -> Unit>>()!!(target.toInt(), query.toInt(), address(v))

fun glGetMapiv(target: UInt, query: UInt, v: CValuesRef<*>?): Unit = memScoped { glGetMapiv(target, query, v?.getPointer(this)) }

fun glGetMaterialfv(face: UInt, pname: UInt, params: CPointer<*>?): Unit = proc(procs, 134, "OPENGL32.dll", "glGetMaterialfv").toCPointer<CFunction<(Int, Int, Long) -> Unit>>()!!(face.toInt(), pname.toInt(), address(params))

fun glGetMaterialfv(face: UInt, pname: UInt, params: CValuesRef<*>?): Unit = memScoped { glGetMaterialfv(face, pname, params?.getPointer(this)) }

fun glGetMaterialiv(face: UInt, pname: UInt, params: CPointer<*>?): Unit = proc(procs, 135, "OPENGL32.dll", "glGetMaterialiv").toCPointer<CFunction<(Int, Int, Long) -> Unit>>()!!(face.toInt(), pname.toInt(), address(params))

fun glGetMaterialiv(face: UInt, pname: UInt, params: CValuesRef<*>?): Unit = memScoped { glGetMaterialiv(face, pname, params?.getPointer(this)) }

fun glGetPixelMapfv(map: UInt, values: CPointer<*>?): Unit = proc(procs, 136, "OPENGL32.dll", "glGetPixelMapfv").toCPointer<CFunction<(Int, Long) -> Unit>>()!!(map.toInt(), address(values))

fun glGetPixelMapfv(map: UInt, values: CValuesRef<*>?): Unit = memScoped { glGetPixelMapfv(map, values?.getPointer(this)) }

fun glGetPixelMapuiv(map: UInt, values: CPointer<*>?): Unit = proc(procs, 137, "OPENGL32.dll", "glGetPixelMapuiv").toCPointer<CFunction<(Int, Long) -> Unit>>()!!(map.toInt(), address(values))

fun glGetPixelMapuiv(map: UInt, values: CValuesRef<*>?): Unit = memScoped { glGetPixelMapuiv(map, values?.getPointer(this)) }

fun glGetPixelMapusv(map: UInt, values: CPointer<*>?): Unit = proc(procs, 138, "OPENGL32.dll", "glGetPixelMapusv").toCPointer<CFunction<(Int, Long) -> Unit>>()!!(map.toInt(), address(values))

fun glGetPixelMapusv(map: UInt, values: CValuesRef<*>?): Unit = memScoped { glGetPixelMapusv(map, values?.getPointer(this)) }

fun glGetPointerv(pname: UInt, params: CPointer<*>?): Unit = proc(procs, 139, "OPENGL32.dll", "glGetPointerv").toCPointer<CFunction<(Int, Long) -> Unit>>()!!(pname.toInt(), address(params))

fun glGetPointerv(pname: UInt, params: CValuesRef<*>?): Unit = memScoped { glGetPointerv(pname, params?.getPointer(this)) }

fun glGetPolygonStipple(mask: CPointer<*>?): Unit = proc(procs, 140, "OPENGL32.dll", "glGetPolygonStipple").toCPointer<CFunction<(Long) -> Unit>>()!!(address(mask))

fun glGetPolygonStipple(mask: CValuesRef<*>?): Unit = memScoped { glGetPolygonStipple(mask?.getPointer(this)) }

fun glGetString(name: UInt): COpaquePointer? = proc(procs, 141, "OPENGL32.dll", "glGetString").toCPointer<CFunction<(Int) -> Long>>()!!(name.toInt()).toCPointer<COpaque>()

fun glGetTexEnvfv(target: UInt, pname: UInt, params: CPointer<*>?): Unit = proc(procs, 142, "OPENGL32.dll", "glGetTexEnvfv").toCPointer<CFunction<(Int, Int, Long) -> Unit>>()!!(target.toInt(), pname.toInt(), address(params))

fun glGetTexEnvfv(target: UInt, pname: UInt, params: CValuesRef<*>?): Unit = memScoped { glGetTexEnvfv(target, pname, params?.getPointer(this)) }

fun glGetTexEnviv(target: UInt, pname: UInt, params: CPointer<*>?): Unit = proc(procs, 143, "OPENGL32.dll", "glGetTexEnviv").toCPointer<CFunction<(Int, Int, Long) -> Unit>>()!!(target.toInt(), pname.toInt(), address(params))

fun glGetTexEnviv(target: UInt, pname: UInt, params: CValuesRef<*>?): Unit = memScoped { glGetTexEnviv(target, pname, params?.getPointer(this)) }

fun glGetTexGendv(coord: UInt, pname: UInt, params: CPointer<*>?): Unit = proc(procs, 144, "OPENGL32.dll", "glGetTexGendv").toCPointer<CFunction<(Int, Int, Long) -> Unit>>()!!(coord.toInt(), pname.toInt(), address(params))

fun glGetTexGendv(coord: UInt, pname: UInt, params: CValuesRef<*>?): Unit = memScoped { glGetTexGendv(coord, pname, params?.getPointer(this)) }

fun glGetTexGenfv(coord: UInt, pname: UInt, params: CPointer<*>?): Unit = proc(procs, 145, "OPENGL32.dll", "glGetTexGenfv").toCPointer<CFunction<(Int, Int, Long) -> Unit>>()!!(coord.toInt(), pname.toInt(), address(params))

fun glGetTexGenfv(coord: UInt, pname: UInt, params: CValuesRef<*>?): Unit = memScoped { glGetTexGenfv(coord, pname, params?.getPointer(this)) }

fun glGetTexGeniv(coord: UInt, pname: UInt, params: CPointer<*>?): Unit = proc(procs, 146, "OPENGL32.dll", "glGetTexGeniv").toCPointer<CFunction<(Int, Int, Long) -> Unit>>()!!(coord.toInt(), pname.toInt(), address(params))

fun glGetTexGeniv(coord: UInt, pname: UInt, params: CValuesRef<*>?): Unit = memScoped { glGetTexGeniv(coord, pname, params?.getPointer(this)) }

fun glGetTexImage(target: UInt, level: Int, format: UInt, type: UInt, pixels: CPointer<*>?): Unit = proc(procs, 147, "OPENGL32.dll", "glGetTexImage").toCPointer<CFunction<(Int, Int, Int, Int, Long) -> Unit>>()!!(target.toInt(), level, format.toInt(), type.toInt(), address(pixels))

fun glGetTexImage(target: UInt, level: Int, format: UInt, type: UInt, pixels: CValuesRef<*>?): Unit = memScoped { glGetTexImage(target, level, format, type, pixels?.getPointer(this)) }

fun glGetTexLevelParameterfv(target: UInt, level: Int, pname: UInt, params: CPointer<*>?): Unit = proc(procs, 148, "OPENGL32.dll", "glGetTexLevelParameterfv").toCPointer<CFunction<(Int, Int, Int, Long) -> Unit>>()!!(target.toInt(), level, pname.toInt(), address(params))

fun glGetTexLevelParameterfv(target: UInt, level: Int, pname: UInt, params: CValuesRef<*>?): Unit = memScoped { glGetTexLevelParameterfv(target, level, pname, params?.getPointer(this)) }

fun glGetTexLevelParameteriv(target: UInt, level: Int, pname: UInt, params: CPointer<*>?): Unit = proc(procs, 149, "OPENGL32.dll", "glGetTexLevelParameteriv").toCPointer<CFunction<(Int, Int, Int, Long) -> Unit>>()!!(target.toInt(), level, pname.toInt(), address(params))

fun glGetTexLevelParameteriv(target: UInt, level: Int, pname: UInt, params: CValuesRef<*>?): Unit = memScoped { glGetTexLevelParameteriv(target, level, pname, params?.getPointer(this)) }

fun glGetTexParameterfv(target: UInt, pname: UInt, params: CPointer<*>?): Unit = proc(procs, 150, "OPENGL32.dll", "glGetTexParameterfv").toCPointer<CFunction<(Int, Int, Long) -> Unit>>()!!(target.toInt(), pname.toInt(), address(params))

fun glGetTexParameterfv(target: UInt, pname: UInt, params: CValuesRef<*>?): Unit = memScoped { glGetTexParameterfv(target, pname, params?.getPointer(this)) }

fun glGetTexParameteriv(target: UInt, pname: UInt, params: CPointer<*>?): Unit = proc(procs, 151, "OPENGL32.dll", "glGetTexParameteriv").toCPointer<CFunction<(Int, Int, Long) -> Unit>>()!!(target.toInt(), pname.toInt(), address(params))

fun glGetTexParameteriv(target: UInt, pname: UInt, params: CValuesRef<*>?): Unit = memScoped { glGetTexParameteriv(target, pname, params?.getPointer(this)) }

fun glHint(target: UInt, mode: UInt): Unit = proc(procs, 152, "OPENGL32.dll", "glHint").toCPointer<CFunction<(Int, Int) -> Unit>>()!!(target.toInt(), mode.toInt())

fun glIndexMask(mask: UInt): Unit = proc(procs, 153, "OPENGL32.dll", "glIndexMask").toCPointer<CFunction<(Int) -> Unit>>()!!(mask.toInt())

fun glIndexPointer(type: UInt, stride: Int, pointer: CPointer<*>?): Unit = proc(procs, 154, "OPENGL32.dll", "glIndexPointer").toCPointer<CFunction<(Int, Int, Long) -> Unit>>()!!(type.toInt(), stride, address(pointer))

fun glIndexPointer(type: UInt, stride: Int, pointer: CValuesRef<*>?): Unit = memScoped { glIndexPointer(type, stride, pointer?.getPointer(this)) }

fun glIndexd(c: Double): Unit = proc(procs, 155, "OPENGL32.dll", "glIndexd").toCPointer<CFunction<(Double) -> Unit>>()!!(c)

fun glIndexdv(c: CPointer<*>?): Unit = proc(procs, 156, "OPENGL32.dll", "glIndexdv").toCPointer<CFunction<(Long) -> Unit>>()!!(address(c))

fun glIndexdv(c: CValuesRef<*>?): Unit = memScoped { glIndexdv(c?.getPointer(this)) }

fun glIndexf(c: Float): Unit = proc(procs, 157, "OPENGL32.dll", "glIndexf").toCPointer<CFunction<(Float) -> Unit>>()!!(c)

fun glIndexfv(c: CPointer<*>?): Unit = proc(procs, 158, "OPENGL32.dll", "glIndexfv").toCPointer<CFunction<(Long) -> Unit>>()!!(address(c))

fun glIndexfv(c: CValuesRef<*>?): Unit = memScoped { glIndexfv(c?.getPointer(this)) }

fun glIndexi(c: Int): Unit = proc(procs, 159, "OPENGL32.dll", "glIndexi").toCPointer<CFunction<(Int) -> Unit>>()!!(c)

fun glIndexiv(c: CPointer<*>?): Unit = proc(procs, 160, "OPENGL32.dll", "glIndexiv").toCPointer<CFunction<(Long) -> Unit>>()!!(address(c))

fun glIndexiv(c: CValuesRef<*>?): Unit = memScoped { glIndexiv(c?.getPointer(this)) }

fun glIndexs(c: Short): Unit = proc(procs, 161, "OPENGL32.dll", "glIndexs").toCPointer<CFunction<(Int) -> Unit>>()!!(c.toInt())

fun glIndexsv(c: CPointer<*>?): Unit = proc(procs, 162, "OPENGL32.dll", "glIndexsv").toCPointer<CFunction<(Long) -> Unit>>()!!(address(c))

fun glIndexsv(c: CValuesRef<*>?): Unit = memScoped { glIndexsv(c?.getPointer(this)) }

fun glIndexub(c: UByte): Unit = proc(procs, 163, "OPENGL32.dll", "glIndexub").toCPointer<CFunction<(Int) -> Unit>>()!!(c.toInt())

fun glIndexubv(c: CPointer<*>?): Unit = proc(procs, 164, "OPENGL32.dll", "glIndexubv").toCPointer<CFunction<(Long) -> Unit>>()!!(address(c))

fun glIndexubv(c: CValuesRef<*>?): Unit = memScoped { glIndexubv(c?.getPointer(this)) }

fun glInitNames(): Unit = proc(procs, 165, "OPENGL32.dll", "glInitNames").toCPointer<CFunction<() -> Unit>>()!!()

fun glInterleavedArrays(format: UInt, stride: Int, pointer: CPointer<*>?): Unit = proc(procs, 166, "OPENGL32.dll", "glInterleavedArrays").toCPointer<CFunction<(Int, Int, Long) -> Unit>>()!!(format.toInt(), stride, address(pointer))

fun glInterleavedArrays(format: UInt, stride: Int, pointer: CValuesRef<*>?): Unit = memScoped { glInterleavedArrays(format, stride, pointer?.getPointer(this)) }

fun glIsEnabled(cap: UInt): UByte = proc(procs, 167, "OPENGL32.dll", "glIsEnabled").toCPointer<CFunction<(Int) -> Int>>()!!(cap.toInt()).toUByte()

fun glIsList(list: UInt): UByte = proc(procs, 168, "OPENGL32.dll", "glIsList").toCPointer<CFunction<(Int) -> Int>>()!!(list.toInt()).toUByte()

fun glIsTexture(texture: UInt): UByte = proc(procs, 169, "OPENGL32.dll", "glIsTexture").toCPointer<CFunction<(Int) -> Int>>()!!(texture.toInt()).toUByte()

fun glLightModelf(pname: UInt, param1: Float): Unit = proc(procs, 170, "OPENGL32.dll", "glLightModelf").toCPointer<CFunction<(Int, Float) -> Unit>>()!!(pname.toInt(), param1)

fun glLightModelfv(pname: UInt, params: CPointer<*>?): Unit = proc(procs, 171, "OPENGL32.dll", "glLightModelfv").toCPointer<CFunction<(Int, Long) -> Unit>>()!!(pname.toInt(), address(params))

fun glLightModelfv(pname: UInt, params: CValuesRef<*>?): Unit = memScoped { glLightModelfv(pname, params?.getPointer(this)) }

fun glLightModeli(pname: UInt, param1: Int): Unit = proc(procs, 172, "OPENGL32.dll", "glLightModeli").toCPointer<CFunction<(Int, Int) -> Unit>>()!!(pname.toInt(), param1)

fun glLightModeliv(pname: UInt, params: CPointer<*>?): Unit = proc(procs, 173, "OPENGL32.dll", "glLightModeliv").toCPointer<CFunction<(Int, Long) -> Unit>>()!!(pname.toInt(), address(params))

fun glLightModeliv(pname: UInt, params: CValuesRef<*>?): Unit = memScoped { glLightModeliv(pname, params?.getPointer(this)) }

fun glLightf(light: UInt, pname: UInt, param2: Float): Unit = proc(procs, 174, "OPENGL32.dll", "glLightf").toCPointer<CFunction<(Int, Int, Float) -> Unit>>()!!(light.toInt(), pname.toInt(), param2)

fun glLightfv(light: UInt, pname: UInt, params: CPointer<*>?): Unit = proc(procs, 175, "OPENGL32.dll", "glLightfv").toCPointer<CFunction<(Int, Int, Long) -> Unit>>()!!(light.toInt(), pname.toInt(), address(params))

fun glLightfv(light: UInt, pname: UInt, params: CValuesRef<*>?): Unit = memScoped { glLightfv(light, pname, params?.getPointer(this)) }

fun glLighti(light: UInt, pname: UInt, param2: Int): Unit = proc(procs, 176, "OPENGL32.dll", "glLighti").toCPointer<CFunction<(Int, Int, Int) -> Unit>>()!!(light.toInt(), pname.toInt(), param2)

fun glLightiv(light: UInt, pname: UInt, params: CPointer<*>?): Unit = proc(procs, 177, "OPENGL32.dll", "glLightiv").toCPointer<CFunction<(Int, Int, Long) -> Unit>>()!!(light.toInt(), pname.toInt(), address(params))

fun glLightiv(light: UInt, pname: UInt, params: CValuesRef<*>?): Unit = memScoped { glLightiv(light, pname, params?.getPointer(this)) }

fun glLineStipple(factor: Int, pattern: UShort): Unit = proc(procs, 178, "OPENGL32.dll", "glLineStipple").toCPointer<CFunction<(Int, Int) -> Unit>>()!!(factor, pattern.toInt())

fun glLineWidth(width: Float): Unit = proc(procs, 179, "OPENGL32.dll", "glLineWidth").toCPointer<CFunction<(Float) -> Unit>>()!!(width)

fun glListBase(base: UInt): Unit = proc(procs, 180, "OPENGL32.dll", "glListBase").toCPointer<CFunction<(Int) -> Unit>>()!!(base.toInt())

fun glLoadIdentity(): Unit = proc(procs, 181, "OPENGL32.dll", "glLoadIdentity").toCPointer<CFunction<() -> Unit>>()!!()

fun glLoadMatrixd(m: CPointer<*>?): Unit = proc(procs, 182, "OPENGL32.dll", "glLoadMatrixd").toCPointer<CFunction<(Long) -> Unit>>()!!(address(m))

fun glLoadMatrixd(m: CValuesRef<*>?): Unit = memScoped { glLoadMatrixd(m?.getPointer(this)) }

fun glLoadMatrixf(m: CPointer<*>?): Unit = proc(procs, 183, "OPENGL32.dll", "glLoadMatrixf").toCPointer<CFunction<(Long) -> Unit>>()!!(address(m))

fun glLoadMatrixf(m: CValuesRef<*>?): Unit = memScoped { glLoadMatrixf(m?.getPointer(this)) }

fun glLoadName(name: UInt): Unit = proc(procs, 184, "OPENGL32.dll", "glLoadName").toCPointer<CFunction<(Int) -> Unit>>()!!(name.toInt())

fun glLogicOp(opcode: UInt): Unit = proc(procs, 185, "OPENGL32.dll", "glLogicOp").toCPointer<CFunction<(Int) -> Unit>>()!!(opcode.toInt())

fun glMap1d(target: UInt, u1: Double, u2: Double, stride: Int, order: Int, points: CPointer<*>?): Unit = proc(procs, 186, "OPENGL32.dll", "glMap1d").toCPointer<CFunction<(Int, Double, Double, Int, Int, Long) -> Unit>>()!!(target.toInt(), u1, u2, stride, order, address(points))

fun glMap1d(target: UInt, u1: Double, u2: Double, stride: Int, order: Int, points: CValuesRef<*>?): Unit = memScoped { glMap1d(target, u1, u2, stride, order, points?.getPointer(this)) }

fun glMap1f(target: UInt, u1: Float, u2: Float, stride: Int, order: Int, points: CPointer<*>?): Unit = proc(procs, 187, "OPENGL32.dll", "glMap1f").toCPointer<CFunction<(Int, Float, Float, Int, Int, Long) -> Unit>>()!!(target.toInt(), u1, u2, stride, order, address(points))

fun glMap1f(target: UInt, u1: Float, u2: Float, stride: Int, order: Int, points: CValuesRef<*>?): Unit = memScoped { glMap1f(target, u1, u2, stride, order, points?.getPointer(this)) }

fun glMap2d(target: UInt, u1: Double, u2: Double, ustride: Int, uorder: Int, v1: Double, v2: Double, vstride: Int, vorder: Int, points: CPointer<*>?): Unit = proc(procs, 188, "OPENGL32.dll", "glMap2d").toCPointer<CFunction<(Int, Double, Double, Int, Int, Double, Double, Int, Int, Long) -> Unit>>()!!(target.toInt(), u1, u2, ustride, uorder, v1, v2, vstride, vorder, address(points))

fun glMap2d(target: UInt, u1: Double, u2: Double, ustride: Int, uorder: Int, v1: Double, v2: Double, vstride: Int, vorder: Int, points: CValuesRef<*>?): Unit = memScoped { glMap2d(target, u1, u2, ustride, uorder, v1, v2, vstride, vorder, points?.getPointer(this)) }

fun glMap2f(target: UInt, u1: Float, u2: Float, ustride: Int, uorder: Int, v1: Float, v2: Float, vstride: Int, vorder: Int, points: CPointer<*>?): Unit = proc(procs, 189, "OPENGL32.dll", "glMap2f").toCPointer<CFunction<(Int, Float, Float, Int, Int, Float, Float, Int, Int, Long) -> Unit>>()!!(target.toInt(), u1, u2, ustride, uorder, v1, v2, vstride, vorder, address(points))

fun glMap2f(target: UInt, u1: Float, u2: Float, ustride: Int, uorder: Int, v1: Float, v2: Float, vstride: Int, vorder: Int, points: CValuesRef<*>?): Unit = memScoped { glMap2f(target, u1, u2, ustride, uorder, v1, v2, vstride, vorder, points?.getPointer(this)) }

fun glMapGrid1d(un: Int, u1: Double, u2: Double): Unit = proc(procs, 190, "OPENGL32.dll", "glMapGrid1d").toCPointer<CFunction<(Int, Double, Double) -> Unit>>()!!(un, u1, u2)

fun glMapGrid1f(un: Int, u1: Float, u2: Float): Unit = proc(procs, 191, "OPENGL32.dll", "glMapGrid1f").toCPointer<CFunction<(Int, Float, Float) -> Unit>>()!!(un, u1, u2)

fun glMapGrid2d(un: Int, u1: Double, u2: Double, vn: Int, v1: Double, v2: Double): Unit = proc(procs, 192, "OPENGL32.dll", "glMapGrid2d").toCPointer<CFunction<(Int, Double, Double, Int, Double, Double) -> Unit>>()!!(un, u1, u2, vn, v1, v2)

fun glMapGrid2f(un: Int, u1: Float, u2: Float, vn: Int, v1: Float, v2: Float): Unit = proc(procs, 193, "OPENGL32.dll", "glMapGrid2f").toCPointer<CFunction<(Int, Float, Float, Int, Float, Float) -> Unit>>()!!(un, u1, u2, vn, v1, v2)

fun glMaterialf(face: UInt, pname: UInt, param2: Float): Unit = proc(procs, 194, "OPENGL32.dll", "glMaterialf").toCPointer<CFunction<(Int, Int, Float) -> Unit>>()!!(face.toInt(), pname.toInt(), param2)

fun glMaterialfv(face: UInt, pname: UInt, params: CPointer<*>?): Unit = proc(procs, 195, "OPENGL32.dll", "glMaterialfv").toCPointer<CFunction<(Int, Int, Long) -> Unit>>()!!(face.toInt(), pname.toInt(), address(params))

fun glMaterialfv(face: UInt, pname: UInt, params: CValuesRef<*>?): Unit = memScoped { glMaterialfv(face, pname, params?.getPointer(this)) }

fun glMateriali(face: UInt, pname: UInt, param2: Int): Unit = proc(procs, 196, "OPENGL32.dll", "glMateriali").toCPointer<CFunction<(Int, Int, Int) -> Unit>>()!!(face.toInt(), pname.toInt(), param2)

fun glMaterialiv(face: UInt, pname: UInt, params: CPointer<*>?): Unit = proc(procs, 197, "OPENGL32.dll", "glMaterialiv").toCPointer<CFunction<(Int, Int, Long) -> Unit>>()!!(face.toInt(), pname.toInt(), address(params))

fun glMaterialiv(face: UInt, pname: UInt, params: CValuesRef<*>?): Unit = memScoped { glMaterialiv(face, pname, params?.getPointer(this)) }

fun glMatrixMode(mode: UInt): Unit = proc(procs, 198, "OPENGL32.dll", "glMatrixMode").toCPointer<CFunction<(Int) -> Unit>>()!!(mode.toInt())

fun glMultMatrixd(m: CPointer<*>?): Unit = proc(procs, 199, "OPENGL32.dll", "glMultMatrixd").toCPointer<CFunction<(Long) -> Unit>>()!!(address(m))

fun glMultMatrixd(m: CValuesRef<*>?): Unit = memScoped { glMultMatrixd(m?.getPointer(this)) }

fun glMultMatrixf(m: CPointer<*>?): Unit = proc(procs, 200, "OPENGL32.dll", "glMultMatrixf").toCPointer<CFunction<(Long) -> Unit>>()!!(address(m))

fun glMultMatrixf(m: CValuesRef<*>?): Unit = memScoped { glMultMatrixf(m?.getPointer(this)) }

fun glNewList(list: UInt, mode: UInt): Unit = proc(procs, 201, "OPENGL32.dll", "glNewList").toCPointer<CFunction<(Int, Int) -> Unit>>()!!(list.toInt(), mode.toInt())

fun glNormal3b(nx: Byte, ny: Byte, nz: Byte): Unit = proc(procs, 202, "OPENGL32.dll", "glNormal3b").toCPointer<CFunction<(Int, Int, Int) -> Unit>>()!!(nx.toInt(), ny.toInt(), nz.toInt())

fun glNormal3bv(v: CPointer<*>?): Unit = proc(procs, 203, "OPENGL32.dll", "glNormal3bv").toCPointer<CFunction<(Long) -> Unit>>()!!(address(v))

fun glNormal3bv(v: CValuesRef<*>?): Unit = memScoped { glNormal3bv(v?.getPointer(this)) }

fun glNormal3d(nx: Double, ny: Double, nz: Double): Unit = proc(procs, 204, "OPENGL32.dll", "glNormal3d").toCPointer<CFunction<(Double, Double, Double) -> Unit>>()!!(nx, ny, nz)

fun glNormal3dv(v: CPointer<*>?): Unit = proc(procs, 205, "OPENGL32.dll", "glNormal3dv").toCPointer<CFunction<(Long) -> Unit>>()!!(address(v))

fun glNormal3dv(v: CValuesRef<*>?): Unit = memScoped { glNormal3dv(v?.getPointer(this)) }

fun glNormal3f(nx: Float, ny: Float, nz: Float): Unit = proc(procs, 206, "OPENGL32.dll", "glNormal3f").toCPointer<CFunction<(Float, Float, Float) -> Unit>>()!!(nx, ny, nz)

fun glNormal3fv(v: CPointer<*>?): Unit = proc(procs, 207, "OPENGL32.dll", "glNormal3fv").toCPointer<CFunction<(Long) -> Unit>>()!!(address(v))

fun glNormal3fv(v: CValuesRef<*>?): Unit = memScoped { glNormal3fv(v?.getPointer(this)) }

fun glNormal3i(nx: Int, ny: Int, nz: Int): Unit = proc(procs, 208, "OPENGL32.dll", "glNormal3i").toCPointer<CFunction<(Int, Int, Int) -> Unit>>()!!(nx, ny, nz)

fun glNormal3iv(v: CPointer<*>?): Unit = proc(procs, 209, "OPENGL32.dll", "glNormal3iv").toCPointer<CFunction<(Long) -> Unit>>()!!(address(v))

fun glNormal3iv(v: CValuesRef<*>?): Unit = memScoped { glNormal3iv(v?.getPointer(this)) }

fun glNormal3s(nx: Short, ny: Short, nz: Short): Unit = proc(procs, 210, "OPENGL32.dll", "glNormal3s").toCPointer<CFunction<(Int, Int, Int) -> Unit>>()!!(nx.toInt(), ny.toInt(), nz.toInt())

fun glNormal3sv(v: CPointer<*>?): Unit = proc(procs, 211, "OPENGL32.dll", "glNormal3sv").toCPointer<CFunction<(Long) -> Unit>>()!!(address(v))

fun glNormal3sv(v: CValuesRef<*>?): Unit = memScoped { glNormal3sv(v?.getPointer(this)) }

fun glNormalPointer(type: UInt, stride: Int, pointer: CPointer<*>?): Unit = proc(procs, 212, "OPENGL32.dll", "glNormalPointer").toCPointer<CFunction<(Int, Int, Long) -> Unit>>()!!(type.toInt(), stride, address(pointer))

fun glNormalPointer(type: UInt, stride: Int, pointer: CValuesRef<*>?): Unit = memScoped { glNormalPointer(type, stride, pointer?.getPointer(this)) }

fun glOrtho(left: Double, right: Double, bottom: Double, top: Double, zNear: Double, zFar: Double): Unit = proc(procs, 213, "OPENGL32.dll", "glOrtho").toCPointer<CFunction<(Double, Double, Double, Double, Double, Double) -> Unit>>()!!(left, right, bottom, top, zNear, zFar)

fun glPassThrough(token: Float): Unit = proc(procs, 214, "OPENGL32.dll", "glPassThrough").toCPointer<CFunction<(Float) -> Unit>>()!!(token)

fun glPixelMapfv(map: UInt, mapsize: Int, values: CPointer<*>?): Unit = proc(procs, 215, "OPENGL32.dll", "glPixelMapfv").toCPointer<CFunction<(Int, Int, Long) -> Unit>>()!!(map.toInt(), mapsize, address(values))

fun glPixelMapfv(map: UInt, mapsize: Int, values: CValuesRef<*>?): Unit = memScoped { glPixelMapfv(map, mapsize, values?.getPointer(this)) }

fun glPixelMapuiv(map: UInt, mapsize: Int, values: CPointer<*>?): Unit = proc(procs, 216, "OPENGL32.dll", "glPixelMapuiv").toCPointer<CFunction<(Int, Int, Long) -> Unit>>()!!(map.toInt(), mapsize, address(values))

fun glPixelMapuiv(map: UInt, mapsize: Int, values: CValuesRef<*>?): Unit = memScoped { glPixelMapuiv(map, mapsize, values?.getPointer(this)) }

fun glPixelMapusv(map: UInt, mapsize: Int, values: CPointer<*>?): Unit = proc(procs, 217, "OPENGL32.dll", "glPixelMapusv").toCPointer<CFunction<(Int, Int, Long) -> Unit>>()!!(map.toInt(), mapsize, address(values))

fun glPixelMapusv(map: UInt, mapsize: Int, values: CValuesRef<*>?): Unit = memScoped { glPixelMapusv(map, mapsize, values?.getPointer(this)) }

fun glPixelStoref(pname: UInt, param1: Float): Unit = proc(procs, 218, "OPENGL32.dll", "glPixelStoref").toCPointer<CFunction<(Int, Float) -> Unit>>()!!(pname.toInt(), param1)

fun glPixelStorei(pname: UInt, param1: Int): Unit = proc(procs, 219, "OPENGL32.dll", "glPixelStorei").toCPointer<CFunction<(Int, Int) -> Unit>>()!!(pname.toInt(), param1)

fun glPixelTransferf(pname: UInt, param1: Float): Unit = proc(procs, 220, "OPENGL32.dll", "glPixelTransferf").toCPointer<CFunction<(Int, Float) -> Unit>>()!!(pname.toInt(), param1)

fun glPixelTransferi(pname: UInt, param1: Int): Unit = proc(procs, 221, "OPENGL32.dll", "glPixelTransferi").toCPointer<CFunction<(Int, Int) -> Unit>>()!!(pname.toInt(), param1)

fun glPixelZoom(xfactor: Float, yfactor: Float): Unit = proc(procs, 222, "OPENGL32.dll", "glPixelZoom").toCPointer<CFunction<(Float, Float) -> Unit>>()!!(xfactor, yfactor)

fun glPointSize(size: Float): Unit = proc(procs, 223, "OPENGL32.dll", "glPointSize").toCPointer<CFunction<(Float) -> Unit>>()!!(size)

fun glPolygonMode(face: UInt, mode: UInt): Unit = proc(procs, 224, "OPENGL32.dll", "glPolygonMode").toCPointer<CFunction<(Int, Int) -> Unit>>()!!(face.toInt(), mode.toInt())

fun glPolygonOffset(factor: Float, units: Float): Unit = proc(procs, 225, "OPENGL32.dll", "glPolygonOffset").toCPointer<CFunction<(Float, Float) -> Unit>>()!!(factor, units)

fun glPolygonStipple(mask: CPointer<*>?): Unit = proc(procs, 226, "OPENGL32.dll", "glPolygonStipple").toCPointer<CFunction<(Long) -> Unit>>()!!(address(mask))

fun glPolygonStipple(mask: CValuesRef<*>?): Unit = memScoped { glPolygonStipple(mask?.getPointer(this)) }

fun glPopAttrib(): Unit = proc(procs, 227, "OPENGL32.dll", "glPopAttrib").toCPointer<CFunction<() -> Unit>>()!!()

fun glPopClientAttrib(): Unit = proc(procs, 228, "OPENGL32.dll", "glPopClientAttrib").toCPointer<CFunction<() -> Unit>>()!!()

fun glPopMatrix(): Unit = proc(procs, 229, "OPENGL32.dll", "glPopMatrix").toCPointer<CFunction<() -> Unit>>()!!()

fun glPopName(): Unit = proc(procs, 230, "OPENGL32.dll", "glPopName").toCPointer<CFunction<() -> Unit>>()!!()

fun glPrioritizeTextures(n: Int, textures: CPointer<*>?, priorities: CPointer<*>?): Unit = proc(procs, 231, "OPENGL32.dll", "glPrioritizeTextures").toCPointer<CFunction<(Int, Long, Long) -> Unit>>()!!(n, address(textures), address(priorities))

fun glPrioritizeTextures(n: Int, textures: CValuesRef<*>?, priorities: CValuesRef<*>?): Unit = memScoped { glPrioritizeTextures(n, textures?.getPointer(this), priorities?.getPointer(this)) }

fun glPushAttrib(mask: UInt): Unit = proc(procs, 232, "OPENGL32.dll", "glPushAttrib").toCPointer<CFunction<(Int) -> Unit>>()!!(mask.toInt())

fun glPushClientAttrib(mask: UInt): Unit = proc(procs, 233, "OPENGL32.dll", "glPushClientAttrib").toCPointer<CFunction<(Int) -> Unit>>()!!(mask.toInt())

fun glPushMatrix(): Unit = proc(procs, 234, "OPENGL32.dll", "glPushMatrix").toCPointer<CFunction<() -> Unit>>()!!()

fun glPushName(name: UInt): Unit = proc(procs, 235, "OPENGL32.dll", "glPushName").toCPointer<CFunction<(Int) -> Unit>>()!!(name.toInt())

fun glRasterPos2d(x: Double, y: Double): Unit = proc(procs, 236, "OPENGL32.dll", "glRasterPos2d").toCPointer<CFunction<(Double, Double) -> Unit>>()!!(x, y)

fun glRasterPos2dv(v: CPointer<*>?): Unit = proc(procs, 237, "OPENGL32.dll", "glRasterPos2dv").toCPointer<CFunction<(Long) -> Unit>>()!!(address(v))

fun glRasterPos2dv(v: CValuesRef<*>?): Unit = memScoped { glRasterPos2dv(v?.getPointer(this)) }

fun glRasterPos2f(x: Float, y: Float): Unit = proc(procs, 238, "OPENGL32.dll", "glRasterPos2f").toCPointer<CFunction<(Float, Float) -> Unit>>()!!(x, y)

fun glRasterPos2fv(v: CPointer<*>?): Unit = proc(procs, 239, "OPENGL32.dll", "glRasterPos2fv").toCPointer<CFunction<(Long) -> Unit>>()!!(address(v))

fun glRasterPos2fv(v: CValuesRef<*>?): Unit = memScoped { glRasterPos2fv(v?.getPointer(this)) }

fun glRasterPos2i(x: Int, y: Int): Unit = proc(procs, 240, "OPENGL32.dll", "glRasterPos2i").toCPointer<CFunction<(Int, Int) -> Unit>>()!!(x, y)

fun glRasterPos2iv(v: CPointer<*>?): Unit = proc(procs, 241, "OPENGL32.dll", "glRasterPos2iv").toCPointer<CFunction<(Long) -> Unit>>()!!(address(v))

fun glRasterPos2iv(v: CValuesRef<*>?): Unit = memScoped { glRasterPos2iv(v?.getPointer(this)) }

fun glRasterPos2s(x: Short, y: Short): Unit = proc(procs, 242, "OPENGL32.dll", "glRasterPos2s").toCPointer<CFunction<(Int, Int) -> Unit>>()!!(x.toInt(), y.toInt())

fun glRasterPos2sv(v: CPointer<*>?): Unit = proc(procs, 243, "OPENGL32.dll", "glRasterPos2sv").toCPointer<CFunction<(Long) -> Unit>>()!!(address(v))

fun glRasterPos2sv(v: CValuesRef<*>?): Unit = memScoped { glRasterPos2sv(v?.getPointer(this)) }

fun glRasterPos3d(x: Double, y: Double, z: Double): Unit = proc(procs, 244, "OPENGL32.dll", "glRasterPos3d").toCPointer<CFunction<(Double, Double, Double) -> Unit>>()!!(x, y, z)

fun glRasterPos3dv(v: CPointer<*>?): Unit = proc(procs, 245, "OPENGL32.dll", "glRasterPos3dv").toCPointer<CFunction<(Long) -> Unit>>()!!(address(v))

fun glRasterPos3dv(v: CValuesRef<*>?): Unit = memScoped { glRasterPos3dv(v?.getPointer(this)) }

fun glRasterPos3f(x: Float, y: Float, z: Float): Unit = proc(procs, 246, "OPENGL32.dll", "glRasterPos3f").toCPointer<CFunction<(Float, Float, Float) -> Unit>>()!!(x, y, z)

fun glRasterPos3fv(v: CPointer<*>?): Unit = proc(procs, 247, "OPENGL32.dll", "glRasterPos3fv").toCPointer<CFunction<(Long) -> Unit>>()!!(address(v))

fun glRasterPos3fv(v: CValuesRef<*>?): Unit = memScoped { glRasterPos3fv(v?.getPointer(this)) }

fun glRasterPos3i(x: Int, y: Int, z: Int): Unit = proc(procs, 248, "OPENGL32.dll", "glRasterPos3i").toCPointer<CFunction<(Int, Int, Int) -> Unit>>()!!(x, y, z)

fun glRasterPos3iv(v: CPointer<*>?): Unit = proc(procs, 249, "OPENGL32.dll", "glRasterPos3iv").toCPointer<CFunction<(Long) -> Unit>>()!!(address(v))

fun glRasterPos3iv(v: CValuesRef<*>?): Unit = memScoped { glRasterPos3iv(v?.getPointer(this)) }

fun glRasterPos3s(x: Short, y: Short, z: Short): Unit = proc(procs, 250, "OPENGL32.dll", "glRasterPos3s").toCPointer<CFunction<(Int, Int, Int) -> Unit>>()!!(x.toInt(), y.toInt(), z.toInt())

fun glRasterPos3sv(v: CPointer<*>?): Unit = proc(procs, 251, "OPENGL32.dll", "glRasterPos3sv").toCPointer<CFunction<(Long) -> Unit>>()!!(address(v))

fun glRasterPos3sv(v: CValuesRef<*>?): Unit = memScoped { glRasterPos3sv(v?.getPointer(this)) }

fun glRasterPos4d(x: Double, y: Double, z: Double, w: Double): Unit = proc(procs, 252, "OPENGL32.dll", "glRasterPos4d").toCPointer<CFunction<(Double, Double, Double, Double) -> Unit>>()!!(x, y, z, w)

fun glRasterPos4dv(v: CPointer<*>?): Unit = proc(procs, 253, "OPENGL32.dll", "glRasterPos4dv").toCPointer<CFunction<(Long) -> Unit>>()!!(address(v))

fun glRasterPos4dv(v: CValuesRef<*>?): Unit = memScoped { glRasterPos4dv(v?.getPointer(this)) }

fun glRasterPos4f(x: Float, y: Float, z: Float, w: Float): Unit = proc(procs, 254, "OPENGL32.dll", "glRasterPos4f").toCPointer<CFunction<(Float, Float, Float, Float) -> Unit>>()!!(x, y, z, w)

fun glRasterPos4fv(v: CPointer<*>?): Unit = proc(procs, 255, "OPENGL32.dll", "glRasterPos4fv").toCPointer<CFunction<(Long) -> Unit>>()!!(address(v))

fun glRasterPos4fv(v: CValuesRef<*>?): Unit = memScoped { glRasterPos4fv(v?.getPointer(this)) }

fun glRasterPos4i(x: Int, y: Int, z: Int, w: Int): Unit = proc(procs, 256, "OPENGL32.dll", "glRasterPos4i").toCPointer<CFunction<(Int, Int, Int, Int) -> Unit>>()!!(x, y, z, w)

fun glRasterPos4iv(v: CPointer<*>?): Unit = proc(procs, 257, "OPENGL32.dll", "glRasterPos4iv").toCPointer<CFunction<(Long) -> Unit>>()!!(address(v))

fun glRasterPos4iv(v: CValuesRef<*>?): Unit = memScoped { glRasterPos4iv(v?.getPointer(this)) }

fun glRasterPos4s(x: Short, y: Short, z: Short, w: Short): Unit = proc(procs, 258, "OPENGL32.dll", "glRasterPos4s").toCPointer<CFunction<(Int, Int, Int, Int) -> Unit>>()!!(x.toInt(), y.toInt(), z.toInt(), w.toInt())

fun glRasterPos4sv(v: CPointer<*>?): Unit = proc(procs, 259, "OPENGL32.dll", "glRasterPos4sv").toCPointer<CFunction<(Long) -> Unit>>()!!(address(v))

fun glRasterPos4sv(v: CValuesRef<*>?): Unit = memScoped { glRasterPos4sv(v?.getPointer(this)) }

fun glReadBuffer(mode: UInt): Unit = proc(procs, 260, "OPENGL32.dll", "glReadBuffer").toCPointer<CFunction<(Int) -> Unit>>()!!(mode.toInt())

fun glReadPixels(x: Int, y: Int, width: Int, height: Int, format: UInt, type: UInt, pixels: CPointer<*>?): Unit = proc(procs, 261, "OPENGL32.dll", "glReadPixels").toCPointer<CFunction<(Int, Int, Int, Int, Int, Int, Long) -> Unit>>()!!(x, y, width, height, format.toInt(), type.toInt(), address(pixels))

fun glReadPixels(x: Int, y: Int, width: Int, height: Int, format: UInt, type: UInt, pixels: CValuesRef<*>?): Unit = memScoped { glReadPixels(x, y, width, height, format, type, pixels?.getPointer(this)) }

fun glRectd(x1: Double, y1: Double, x2: Double, y2: Double): Unit = proc(procs, 262, "OPENGL32.dll", "glRectd").toCPointer<CFunction<(Double, Double, Double, Double) -> Unit>>()!!(x1, y1, x2, y2)

fun glRectdv(v1: CPointer<*>?, v2: CPointer<*>?): Unit = proc(procs, 263, "OPENGL32.dll", "glRectdv").toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(v1), address(v2))

fun glRectdv(v1: CValuesRef<*>?, v2: CValuesRef<*>?): Unit = memScoped { glRectdv(v1?.getPointer(this), v2?.getPointer(this)) }

fun glRectf(x1: Float, y1: Float, x2: Float, y2: Float): Unit = proc(procs, 264, "OPENGL32.dll", "glRectf").toCPointer<CFunction<(Float, Float, Float, Float) -> Unit>>()!!(x1, y1, x2, y2)

fun glRectfv(v1: CPointer<*>?, v2: CPointer<*>?): Unit = proc(procs, 265, "OPENGL32.dll", "glRectfv").toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(v1), address(v2))

fun glRectfv(v1: CValuesRef<*>?, v2: CValuesRef<*>?): Unit = memScoped { glRectfv(v1?.getPointer(this), v2?.getPointer(this)) }

fun glRecti(x1: Int, y1: Int, x2: Int, y2: Int): Unit = proc(procs, 266, "OPENGL32.dll", "glRecti").toCPointer<CFunction<(Int, Int, Int, Int) -> Unit>>()!!(x1, y1, x2, y2)

fun glRectiv(v1: CPointer<*>?, v2: CPointer<*>?): Unit = proc(procs, 267, "OPENGL32.dll", "glRectiv").toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(v1), address(v2))

fun glRectiv(v1: CValuesRef<*>?, v2: CValuesRef<*>?): Unit = memScoped { glRectiv(v1?.getPointer(this), v2?.getPointer(this)) }

fun glRects(x1: Short, y1: Short, x2: Short, y2: Short): Unit = proc(procs, 268, "OPENGL32.dll", "glRects").toCPointer<CFunction<(Int, Int, Int, Int) -> Unit>>()!!(x1.toInt(), y1.toInt(), x2.toInt(), y2.toInt())

fun glRectsv(v1: CPointer<*>?, v2: CPointer<*>?): Unit = proc(procs, 269, "OPENGL32.dll", "glRectsv").toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(v1), address(v2))

fun glRectsv(v1: CValuesRef<*>?, v2: CValuesRef<*>?): Unit = memScoped { glRectsv(v1?.getPointer(this), v2?.getPointer(this)) }

fun glRenderMode(mode: UInt): Int = proc(procs, 270, "OPENGL32.dll", "glRenderMode").toCPointer<CFunction<(Int) -> Int>>()!!(mode.toInt())

fun glRotated(angle: Double, x: Double, y: Double, z: Double): Unit = proc(procs, 271, "OPENGL32.dll", "glRotated").toCPointer<CFunction<(Double, Double, Double, Double) -> Unit>>()!!(angle, x, y, z)

fun glRotatef(angle: Float, x: Float, y: Float, z: Float): Unit = proc(procs, 272, "OPENGL32.dll", "glRotatef").toCPointer<CFunction<(Float, Float, Float, Float) -> Unit>>()!!(angle, x, y, z)

fun glScaled(x: Double, y: Double, z: Double): Unit = proc(procs, 273, "OPENGL32.dll", "glScaled").toCPointer<CFunction<(Double, Double, Double) -> Unit>>()!!(x, y, z)

fun glScalef(x: Float, y: Float, z: Float): Unit = proc(procs, 274, "OPENGL32.dll", "glScalef").toCPointer<CFunction<(Float, Float, Float) -> Unit>>()!!(x, y, z)

fun glScissor(x: Int, y: Int, width: Int, height: Int): Unit = proc(procs, 275, "OPENGL32.dll", "glScissor").toCPointer<CFunction<(Int, Int, Int, Int) -> Unit>>()!!(x, y, width, height)

fun glSelectBuffer(size: Int, buffer: CPointer<*>?): Unit = proc(procs, 276, "OPENGL32.dll", "glSelectBuffer").toCPointer<CFunction<(Int, Long) -> Unit>>()!!(size, address(buffer))

fun glSelectBuffer(size: Int, buffer: CValuesRef<*>?): Unit = memScoped { glSelectBuffer(size, buffer?.getPointer(this)) }

fun glShadeModel(mode: UInt): Unit = proc(procs, 277, "OPENGL32.dll", "glShadeModel").toCPointer<CFunction<(Int) -> Unit>>()!!(mode.toInt())

fun glStencilFunc(func: UInt, ref: Int, mask: UInt): Unit = proc(procs, 278, "OPENGL32.dll", "glStencilFunc").toCPointer<CFunction<(Int, Int, Int) -> Unit>>()!!(func.toInt(), ref, mask.toInt())

fun glStencilMask(mask: UInt): Unit = proc(procs, 279, "OPENGL32.dll", "glStencilMask").toCPointer<CFunction<(Int) -> Unit>>()!!(mask.toInt())

fun glStencilOp(fail: UInt, zfail: UInt, zpass: UInt): Unit = proc(procs, 280, "OPENGL32.dll", "glStencilOp").toCPointer<CFunction<(Int, Int, Int) -> Unit>>()!!(fail.toInt(), zfail.toInt(), zpass.toInt())

fun glTexCoord1d(s: Double): Unit = proc(procs, 281, "OPENGL32.dll", "glTexCoord1d").toCPointer<CFunction<(Double) -> Unit>>()!!(s)

fun glTexCoord1dv(v: CPointer<*>?): Unit = proc(procs, 282, "OPENGL32.dll", "glTexCoord1dv").toCPointer<CFunction<(Long) -> Unit>>()!!(address(v))

fun glTexCoord1dv(v: CValuesRef<*>?): Unit = memScoped { glTexCoord1dv(v?.getPointer(this)) }

fun glTexCoord1f(s: Float): Unit = proc(procs, 283, "OPENGL32.dll", "glTexCoord1f").toCPointer<CFunction<(Float) -> Unit>>()!!(s)

fun glTexCoord1fv(v: CPointer<*>?): Unit = proc(procs, 284, "OPENGL32.dll", "glTexCoord1fv").toCPointer<CFunction<(Long) -> Unit>>()!!(address(v))

fun glTexCoord1fv(v: CValuesRef<*>?): Unit = memScoped { glTexCoord1fv(v?.getPointer(this)) }

fun glTexCoord1i(s: Int): Unit = proc(procs, 285, "OPENGL32.dll", "glTexCoord1i").toCPointer<CFunction<(Int) -> Unit>>()!!(s)

fun glTexCoord1iv(v: CPointer<*>?): Unit = proc(procs, 286, "OPENGL32.dll", "glTexCoord1iv").toCPointer<CFunction<(Long) -> Unit>>()!!(address(v))

fun glTexCoord1iv(v: CValuesRef<*>?): Unit = memScoped { glTexCoord1iv(v?.getPointer(this)) }

fun glTexCoord1s(s: Short): Unit = proc(procs, 287, "OPENGL32.dll", "glTexCoord1s").toCPointer<CFunction<(Int) -> Unit>>()!!(s.toInt())

fun glTexCoord1sv(v: CPointer<*>?): Unit = proc(procs, 288, "OPENGL32.dll", "glTexCoord1sv").toCPointer<CFunction<(Long) -> Unit>>()!!(address(v))

fun glTexCoord1sv(v: CValuesRef<*>?): Unit = memScoped { glTexCoord1sv(v?.getPointer(this)) }

fun glTexCoord2d(s: Double, t: Double): Unit = proc(procs, 289, "OPENGL32.dll", "glTexCoord2d").toCPointer<CFunction<(Double, Double) -> Unit>>()!!(s, t)

fun glTexCoord2dv(v: CPointer<*>?): Unit = proc(procs, 290, "OPENGL32.dll", "glTexCoord2dv").toCPointer<CFunction<(Long) -> Unit>>()!!(address(v))

fun glTexCoord2dv(v: CValuesRef<*>?): Unit = memScoped { glTexCoord2dv(v?.getPointer(this)) }

fun glTexCoord2f(s: Float, t: Float): Unit = proc(procs, 291, "OPENGL32.dll", "glTexCoord2f").toCPointer<CFunction<(Float, Float) -> Unit>>()!!(s, t)

fun glTexCoord2fv(v: CPointer<*>?): Unit = proc(procs, 292, "OPENGL32.dll", "glTexCoord2fv").toCPointer<CFunction<(Long) -> Unit>>()!!(address(v))

fun glTexCoord2fv(v: CValuesRef<*>?): Unit = memScoped { glTexCoord2fv(v?.getPointer(this)) }

fun glTexCoord2i(s: Int, t: Int): Unit = proc(procs, 293, "OPENGL32.dll", "glTexCoord2i").toCPointer<CFunction<(Int, Int) -> Unit>>()!!(s, t)

fun glTexCoord2iv(v: CPointer<*>?): Unit = proc(procs, 294, "OPENGL32.dll", "glTexCoord2iv").toCPointer<CFunction<(Long) -> Unit>>()!!(address(v))

fun glTexCoord2iv(v: CValuesRef<*>?): Unit = memScoped { glTexCoord2iv(v?.getPointer(this)) }

fun glTexCoord2s(s: Short, t: Short): Unit = proc(procs, 295, "OPENGL32.dll", "glTexCoord2s").toCPointer<CFunction<(Int, Int) -> Unit>>()!!(s.toInt(), t.toInt())

fun glTexCoord2sv(v: CPointer<*>?): Unit = proc(procs, 296, "OPENGL32.dll", "glTexCoord2sv").toCPointer<CFunction<(Long) -> Unit>>()!!(address(v))

fun glTexCoord2sv(v: CValuesRef<*>?): Unit = memScoped { glTexCoord2sv(v?.getPointer(this)) }

fun glTexCoord3d(s: Double, t: Double, r: Double): Unit = proc(procs, 297, "OPENGL32.dll", "glTexCoord3d").toCPointer<CFunction<(Double, Double, Double) -> Unit>>()!!(s, t, r)

fun glTexCoord3dv(v: CPointer<*>?): Unit = proc(procs, 298, "OPENGL32.dll", "glTexCoord3dv").toCPointer<CFunction<(Long) -> Unit>>()!!(address(v))

fun glTexCoord3dv(v: CValuesRef<*>?): Unit = memScoped { glTexCoord3dv(v?.getPointer(this)) }

fun glTexCoord3f(s: Float, t: Float, r: Float): Unit = proc(procs, 299, "OPENGL32.dll", "glTexCoord3f").toCPointer<CFunction<(Float, Float, Float) -> Unit>>()!!(s, t, r)

fun glTexCoord3fv(v: CPointer<*>?): Unit = proc(procs, 300, "OPENGL32.dll", "glTexCoord3fv").toCPointer<CFunction<(Long) -> Unit>>()!!(address(v))

fun glTexCoord3fv(v: CValuesRef<*>?): Unit = memScoped { glTexCoord3fv(v?.getPointer(this)) }

fun glTexCoord3i(s: Int, t: Int, r: Int): Unit = proc(procs, 301, "OPENGL32.dll", "glTexCoord3i").toCPointer<CFunction<(Int, Int, Int) -> Unit>>()!!(s, t, r)

fun glTexCoord3iv(v: CPointer<*>?): Unit = proc(procs, 302, "OPENGL32.dll", "glTexCoord3iv").toCPointer<CFunction<(Long) -> Unit>>()!!(address(v))

fun glTexCoord3iv(v: CValuesRef<*>?): Unit = memScoped { glTexCoord3iv(v?.getPointer(this)) }

fun glTexCoord3s(s: Short, t: Short, r: Short): Unit = proc(procs, 303, "OPENGL32.dll", "glTexCoord3s").toCPointer<CFunction<(Int, Int, Int) -> Unit>>()!!(s.toInt(), t.toInt(), r.toInt())

fun glTexCoord3sv(v: CPointer<*>?): Unit = proc(procs, 304, "OPENGL32.dll", "glTexCoord3sv").toCPointer<CFunction<(Long) -> Unit>>()!!(address(v))

fun glTexCoord3sv(v: CValuesRef<*>?): Unit = memScoped { glTexCoord3sv(v?.getPointer(this)) }

fun glTexCoord4d(s: Double, t: Double, r: Double, q: Double): Unit = proc(procs, 305, "OPENGL32.dll", "glTexCoord4d").toCPointer<CFunction<(Double, Double, Double, Double) -> Unit>>()!!(s, t, r, q)

fun glTexCoord4dv(v: CPointer<*>?): Unit = proc(procs, 306, "OPENGL32.dll", "glTexCoord4dv").toCPointer<CFunction<(Long) -> Unit>>()!!(address(v))

fun glTexCoord4dv(v: CValuesRef<*>?): Unit = memScoped { glTexCoord4dv(v?.getPointer(this)) }

fun glTexCoord4f(s: Float, t: Float, r: Float, q: Float): Unit = proc(procs, 307, "OPENGL32.dll", "glTexCoord4f").toCPointer<CFunction<(Float, Float, Float, Float) -> Unit>>()!!(s, t, r, q)

fun glTexCoord4fv(v: CPointer<*>?): Unit = proc(procs, 308, "OPENGL32.dll", "glTexCoord4fv").toCPointer<CFunction<(Long) -> Unit>>()!!(address(v))

fun glTexCoord4fv(v: CValuesRef<*>?): Unit = memScoped { glTexCoord4fv(v?.getPointer(this)) }

fun glTexCoord4i(s: Int, t: Int, r: Int, q: Int): Unit = proc(procs, 309, "OPENGL32.dll", "glTexCoord4i").toCPointer<CFunction<(Int, Int, Int, Int) -> Unit>>()!!(s, t, r, q)

fun glTexCoord4iv(v: CPointer<*>?): Unit = proc(procs, 310, "OPENGL32.dll", "glTexCoord4iv").toCPointer<CFunction<(Long) -> Unit>>()!!(address(v))

fun glTexCoord4iv(v: CValuesRef<*>?): Unit = memScoped { glTexCoord4iv(v?.getPointer(this)) }

fun glTexCoord4s(s: Short, t: Short, r: Short, q: Short): Unit = proc(procs, 311, "OPENGL32.dll", "glTexCoord4s").toCPointer<CFunction<(Int, Int, Int, Int) -> Unit>>()!!(s.toInt(), t.toInt(), r.toInt(), q.toInt())

fun glTexCoord4sv(v: CPointer<*>?): Unit = proc(procs, 312, "OPENGL32.dll", "glTexCoord4sv").toCPointer<CFunction<(Long) -> Unit>>()!!(address(v))

fun glTexCoord4sv(v: CValuesRef<*>?): Unit = memScoped { glTexCoord4sv(v?.getPointer(this)) }

fun glTexCoordPointer(size: Int, type: UInt, stride: Int, pointer: CPointer<*>?): Unit = proc(procs, 313, "OPENGL32.dll", "glTexCoordPointer").toCPointer<CFunction<(Int, Int, Int, Long) -> Unit>>()!!(size, type.toInt(), stride, address(pointer))

fun glTexCoordPointer(size: Int, type: UInt, stride: Int, pointer: CValuesRef<*>?): Unit = memScoped { glTexCoordPointer(size, type, stride, pointer?.getPointer(this)) }

fun glTexEnvf(target: UInt, pname: UInt, param2: Float): Unit = proc(procs, 314, "OPENGL32.dll", "glTexEnvf").toCPointer<CFunction<(Int, Int, Float) -> Unit>>()!!(target.toInt(), pname.toInt(), param2)

fun glTexEnvfv(target: UInt, pname: UInt, params: CPointer<*>?): Unit = proc(procs, 315, "OPENGL32.dll", "glTexEnvfv").toCPointer<CFunction<(Int, Int, Long) -> Unit>>()!!(target.toInt(), pname.toInt(), address(params))

fun glTexEnvfv(target: UInt, pname: UInt, params: CValuesRef<*>?): Unit = memScoped { glTexEnvfv(target, pname, params?.getPointer(this)) }

fun glTexEnvi(target: UInt, pname: UInt, param2: Int): Unit = proc(procs, 316, "OPENGL32.dll", "glTexEnvi").toCPointer<CFunction<(Int, Int, Int) -> Unit>>()!!(target.toInt(), pname.toInt(), param2)

fun glTexEnviv(target: UInt, pname: UInt, params: CPointer<*>?): Unit = proc(procs, 317, "OPENGL32.dll", "glTexEnviv").toCPointer<CFunction<(Int, Int, Long) -> Unit>>()!!(target.toInt(), pname.toInt(), address(params))

fun glTexEnviv(target: UInt, pname: UInt, params: CValuesRef<*>?): Unit = memScoped { glTexEnviv(target, pname, params?.getPointer(this)) }

fun glTexGend(coord: UInt, pname: UInt, param2: Double): Unit = proc(procs, 318, "OPENGL32.dll", "glTexGend").toCPointer<CFunction<(Int, Int, Double) -> Unit>>()!!(coord.toInt(), pname.toInt(), param2)

fun glTexGendv(coord: UInt, pname: UInt, params: CPointer<*>?): Unit = proc(procs, 319, "OPENGL32.dll", "glTexGendv").toCPointer<CFunction<(Int, Int, Long) -> Unit>>()!!(coord.toInt(), pname.toInt(), address(params))

fun glTexGendv(coord: UInt, pname: UInt, params: CValuesRef<*>?): Unit = memScoped { glTexGendv(coord, pname, params?.getPointer(this)) }

fun glTexGenf(coord: UInt, pname: UInt, param2: Float): Unit = proc(procs, 320, "OPENGL32.dll", "glTexGenf").toCPointer<CFunction<(Int, Int, Float) -> Unit>>()!!(coord.toInt(), pname.toInt(), param2)

fun glTexGenfv(coord: UInt, pname: UInt, params: CPointer<*>?): Unit = proc(procs, 321, "OPENGL32.dll", "glTexGenfv").toCPointer<CFunction<(Int, Int, Long) -> Unit>>()!!(coord.toInt(), pname.toInt(), address(params))

fun glTexGenfv(coord: UInt, pname: UInt, params: CValuesRef<*>?): Unit = memScoped { glTexGenfv(coord, pname, params?.getPointer(this)) }

fun glTexGeni(coord: UInt, pname: UInt, param2: Int): Unit = proc(procs, 322, "OPENGL32.dll", "glTexGeni").toCPointer<CFunction<(Int, Int, Int) -> Unit>>()!!(coord.toInt(), pname.toInt(), param2)

fun glTexGeniv(coord: UInt, pname: UInt, params: CPointer<*>?): Unit = proc(procs, 323, "OPENGL32.dll", "glTexGeniv").toCPointer<CFunction<(Int, Int, Long) -> Unit>>()!!(coord.toInt(), pname.toInt(), address(params))

fun glTexGeniv(coord: UInt, pname: UInt, params: CValuesRef<*>?): Unit = memScoped { glTexGeniv(coord, pname, params?.getPointer(this)) }

fun glTexImage1D(target: UInt, level: Int, internalformat: Int, width: Int, border: Int, format: UInt, type: UInt, pixels: CPointer<*>?): Unit = proc(procs, 324, "OPENGL32.dll", "glTexImage1D").toCPointer<CFunction<(Int, Int, Int, Int, Int, Int, Int, Long) -> Unit>>()!!(target.toInt(), level, internalformat, width, border, format.toInt(), type.toInt(), address(pixels))

fun glTexImage1D(target: UInt, level: Int, internalformat: Int, width: Int, border: Int, format: UInt, type: UInt, pixels: CValuesRef<*>?): Unit = memScoped { glTexImage1D(target, level, internalformat, width, border, format, type, pixels?.getPointer(this)) }

fun glTexImage2D(target: UInt, level: Int, internalformat: Int, width: Int, height: Int, border: Int, format: UInt, type: UInt, pixels: CPointer<*>?): Unit = proc(procs, 325, "OPENGL32.dll", "glTexImage2D").toCPointer<CFunction<(Int, Int, Int, Int, Int, Int, Int, Int, Long) -> Unit>>()!!(target.toInt(), level, internalformat, width, height, border, format.toInt(), type.toInt(), address(pixels))

fun glTexImage2D(target: UInt, level: Int, internalformat: Int, width: Int, height: Int, border: Int, format: UInt, type: UInt, pixels: CValuesRef<*>?): Unit = memScoped { glTexImage2D(target, level, internalformat, width, height, border, format, type, pixels?.getPointer(this)) }

fun glTexParameterf(target: UInt, pname: UInt, param2: Float): Unit = proc(procs, 326, "OPENGL32.dll", "glTexParameterf").toCPointer<CFunction<(Int, Int, Float) -> Unit>>()!!(target.toInt(), pname.toInt(), param2)

fun glTexParameterfv(target: UInt, pname: UInt, params: CPointer<*>?): Unit = proc(procs, 327, "OPENGL32.dll", "glTexParameterfv").toCPointer<CFunction<(Int, Int, Long) -> Unit>>()!!(target.toInt(), pname.toInt(), address(params))

fun glTexParameterfv(target: UInt, pname: UInt, params: CValuesRef<*>?): Unit = memScoped { glTexParameterfv(target, pname, params?.getPointer(this)) }

fun glTexParameteri(target: UInt, pname: UInt, param2: Int): Unit = proc(procs, 328, "OPENGL32.dll", "glTexParameteri").toCPointer<CFunction<(Int, Int, Int) -> Unit>>()!!(target.toInt(), pname.toInt(), param2)

fun glTexParameteriv(target: UInt, pname: UInt, params: CPointer<*>?): Unit = proc(procs, 329, "OPENGL32.dll", "glTexParameteriv").toCPointer<CFunction<(Int, Int, Long) -> Unit>>()!!(target.toInt(), pname.toInt(), address(params))

fun glTexParameteriv(target: UInt, pname: UInt, params: CValuesRef<*>?): Unit = memScoped { glTexParameteriv(target, pname, params?.getPointer(this)) }

fun glTexSubImage1D(target: UInt, level: Int, xoffset: Int, width: Int, format: UInt, type: UInt, pixels: CPointer<*>?): Unit = proc(procs, 330, "OPENGL32.dll", "glTexSubImage1D").toCPointer<CFunction<(Int, Int, Int, Int, Int, Int, Long) -> Unit>>()!!(target.toInt(), level, xoffset, width, format.toInt(), type.toInt(), address(pixels))

fun glTexSubImage1D(target: UInt, level: Int, xoffset: Int, width: Int, format: UInt, type: UInt, pixels: CValuesRef<*>?): Unit = memScoped { glTexSubImage1D(target, level, xoffset, width, format, type, pixels?.getPointer(this)) }

fun glTexSubImage2D(target: UInt, level: Int, xoffset: Int, yoffset: Int, width: Int, height: Int, format: UInt, type: UInt, pixels: CPointer<*>?): Unit = proc(procs, 331, "OPENGL32.dll", "glTexSubImage2D").toCPointer<CFunction<(Int, Int, Int, Int, Int, Int, Int, Int, Long) -> Unit>>()!!(target.toInt(), level, xoffset, yoffset, width, height, format.toInt(), type.toInt(), address(pixels))

fun glTexSubImage2D(target: UInt, level: Int, xoffset: Int, yoffset: Int, width: Int, height: Int, format: UInt, type: UInt, pixels: CValuesRef<*>?): Unit = memScoped { glTexSubImage2D(target, level, xoffset, yoffset, width, height, format, type, pixels?.getPointer(this)) }

fun glTranslated(x: Double, y: Double, z: Double): Unit = proc(procs, 332, "OPENGL32.dll", "glTranslated").toCPointer<CFunction<(Double, Double, Double) -> Unit>>()!!(x, y, z)

fun glTranslatef(x: Float, y: Float, z: Float): Unit = proc(procs, 333, "OPENGL32.dll", "glTranslatef").toCPointer<CFunction<(Float, Float, Float) -> Unit>>()!!(x, y, z)

fun glVertex2d(x: Double, y: Double): Unit = proc(procs, 334, "OPENGL32.dll", "glVertex2d").toCPointer<CFunction<(Double, Double) -> Unit>>()!!(x, y)

fun glVertex2dv(v: CPointer<*>?): Unit = proc(procs, 335, "OPENGL32.dll", "glVertex2dv").toCPointer<CFunction<(Long) -> Unit>>()!!(address(v))

fun glVertex2dv(v: CValuesRef<*>?): Unit = memScoped { glVertex2dv(v?.getPointer(this)) }

fun glVertex2f(x: Float, y: Float): Unit = proc(procs, 336, "OPENGL32.dll", "glVertex2f").toCPointer<CFunction<(Float, Float) -> Unit>>()!!(x, y)

fun glVertex2fv(v: CPointer<*>?): Unit = proc(procs, 337, "OPENGL32.dll", "glVertex2fv").toCPointer<CFunction<(Long) -> Unit>>()!!(address(v))

fun glVertex2fv(v: CValuesRef<*>?): Unit = memScoped { glVertex2fv(v?.getPointer(this)) }

fun glVertex2i(x: Int, y: Int): Unit = proc(procs, 338, "OPENGL32.dll", "glVertex2i").toCPointer<CFunction<(Int, Int) -> Unit>>()!!(x, y)

fun glVertex2iv(v: CPointer<*>?): Unit = proc(procs, 339, "OPENGL32.dll", "glVertex2iv").toCPointer<CFunction<(Long) -> Unit>>()!!(address(v))

fun glVertex2iv(v: CValuesRef<*>?): Unit = memScoped { glVertex2iv(v?.getPointer(this)) }

fun glVertex2s(x: Short, y: Short): Unit = proc(procs, 340, "OPENGL32.dll", "glVertex2s").toCPointer<CFunction<(Int, Int) -> Unit>>()!!(x.toInt(), y.toInt())

fun glVertex2sv(v: CPointer<*>?): Unit = proc(procs, 341, "OPENGL32.dll", "glVertex2sv").toCPointer<CFunction<(Long) -> Unit>>()!!(address(v))

fun glVertex2sv(v: CValuesRef<*>?): Unit = memScoped { glVertex2sv(v?.getPointer(this)) }

fun glVertex3d(x: Double, y: Double, z: Double): Unit = proc(procs, 342, "OPENGL32.dll", "glVertex3d").toCPointer<CFunction<(Double, Double, Double) -> Unit>>()!!(x, y, z)

fun glVertex3dv(v: CPointer<*>?): Unit = proc(procs, 343, "OPENGL32.dll", "glVertex3dv").toCPointer<CFunction<(Long) -> Unit>>()!!(address(v))

fun glVertex3dv(v: CValuesRef<*>?): Unit = memScoped { glVertex3dv(v?.getPointer(this)) }

fun glVertex3f(x: Float, y: Float, z: Float): Unit = proc(procs, 344, "OPENGL32.dll", "glVertex3f").toCPointer<CFunction<(Float, Float, Float) -> Unit>>()!!(x, y, z)

fun glVertex3fv(v: CPointer<*>?): Unit = proc(procs, 345, "OPENGL32.dll", "glVertex3fv").toCPointer<CFunction<(Long) -> Unit>>()!!(address(v))

fun glVertex3fv(v: CValuesRef<*>?): Unit = memScoped { glVertex3fv(v?.getPointer(this)) }

fun glVertex3i(x: Int, y: Int, z: Int): Unit = proc(procs, 346, "OPENGL32.dll", "glVertex3i").toCPointer<CFunction<(Int, Int, Int) -> Unit>>()!!(x, y, z)

fun glVertex3iv(v: CPointer<*>?): Unit = proc(procs, 347, "OPENGL32.dll", "glVertex3iv").toCPointer<CFunction<(Long) -> Unit>>()!!(address(v))

fun glVertex3iv(v: CValuesRef<*>?): Unit = memScoped { glVertex3iv(v?.getPointer(this)) }

fun glVertex3s(x: Short, y: Short, z: Short): Unit = proc(procs, 348, "OPENGL32.dll", "glVertex3s").toCPointer<CFunction<(Int, Int, Int) -> Unit>>()!!(x.toInt(), y.toInt(), z.toInt())

fun glVertex3sv(v: CPointer<*>?): Unit = proc(procs, 349, "OPENGL32.dll", "glVertex3sv").toCPointer<CFunction<(Long) -> Unit>>()!!(address(v))

fun glVertex3sv(v: CValuesRef<*>?): Unit = memScoped { glVertex3sv(v?.getPointer(this)) }

fun glVertex4d(x: Double, y: Double, z: Double, w: Double): Unit = proc(procs, 350, "OPENGL32.dll", "glVertex4d").toCPointer<CFunction<(Double, Double, Double, Double) -> Unit>>()!!(x, y, z, w)

fun glVertex4dv(v: CPointer<*>?): Unit = proc(procs, 351, "OPENGL32.dll", "glVertex4dv").toCPointer<CFunction<(Long) -> Unit>>()!!(address(v))

fun glVertex4dv(v: CValuesRef<*>?): Unit = memScoped { glVertex4dv(v?.getPointer(this)) }

fun glVertex4f(x: Float, y: Float, z: Float, w: Float): Unit = proc(procs, 352, "OPENGL32.dll", "glVertex4f").toCPointer<CFunction<(Float, Float, Float, Float) -> Unit>>()!!(x, y, z, w)

fun glVertex4fv(v: CPointer<*>?): Unit = proc(procs, 353, "OPENGL32.dll", "glVertex4fv").toCPointer<CFunction<(Long) -> Unit>>()!!(address(v))

fun glVertex4fv(v: CValuesRef<*>?): Unit = memScoped { glVertex4fv(v?.getPointer(this)) }

fun glVertex4i(x: Int, y: Int, z: Int, w: Int): Unit = proc(procs, 354, "OPENGL32.dll", "glVertex4i").toCPointer<CFunction<(Int, Int, Int, Int) -> Unit>>()!!(x, y, z, w)

fun glVertex4iv(v: CPointer<*>?): Unit = proc(procs, 355, "OPENGL32.dll", "glVertex4iv").toCPointer<CFunction<(Long) -> Unit>>()!!(address(v))

fun glVertex4iv(v: CValuesRef<*>?): Unit = memScoped { glVertex4iv(v?.getPointer(this)) }

fun glVertex4s(x: Short, y: Short, z: Short, w: Short): Unit = proc(procs, 356, "OPENGL32.dll", "glVertex4s").toCPointer<CFunction<(Int, Int, Int, Int) -> Unit>>()!!(x.toInt(), y.toInt(), z.toInt(), w.toInt())

fun glVertex4sv(v: CPointer<*>?): Unit = proc(procs, 357, "OPENGL32.dll", "glVertex4sv").toCPointer<CFunction<(Long) -> Unit>>()!!(address(v))

fun glVertex4sv(v: CValuesRef<*>?): Unit = memScoped { glVertex4sv(v?.getPointer(this)) }

fun glVertexPointer(size: Int, type: UInt, stride: Int, pointer: CPointer<*>?): Unit = proc(procs, 358, "OPENGL32.dll", "glVertexPointer").toCPointer<CFunction<(Int, Int, Int, Long) -> Unit>>()!!(size, type.toInt(), stride, address(pointer))

fun glVertexPointer(size: Int, type: UInt, stride: Int, pointer: CValuesRef<*>?): Unit = memScoped { glVertexPointer(size, type, stride, pointer?.getPointer(this)) }

fun glViewport(x: Int, y: Int, width: Int, height: Int): Unit = proc(procs, 359, "OPENGL32.dll", "glViewport").toCPointer<CFunction<(Int, Int, Int, Int) -> Unit>>()!!(x, y, width, height)

fun gluErrorString(errCode: UInt): COpaquePointer? = proc(procs, 360, "GLU32.dll", "gluErrorString").toCPointer<CFunction<(Int) -> Long>>()!!(errCode.toInt()).toCPointer<COpaque>()

fun gluErrorUnicodeStringEXT(errCode: UInt): COpaquePointer? = proc(procs, 361, "GLU32.dll", "gluErrorUnicodeStringEXT").toCPointer<CFunction<(Int) -> Long>>()!!(errCode.toInt()).toCPointer<COpaque>()

fun gluGetString(name: UInt): COpaquePointer? = proc(procs, 362, "GLU32.dll", "gluGetString").toCPointer<CFunction<(Int) -> Long>>()!!(name.toInt()).toCPointer<COpaque>()

fun gluOrtho2D(left: Double, right: Double, bottom: Double, top: Double): Unit = proc(procs, 363, "GLU32.dll", "gluOrtho2D").toCPointer<CFunction<(Double, Double, Double, Double) -> Unit>>()!!(left, right, bottom, top)

fun gluPerspective(fovy: Double, aspect: Double, zNear: Double, zFar: Double): Unit = proc(procs, 364, "GLU32.dll", "gluPerspective").toCPointer<CFunction<(Double, Double, Double, Double) -> Unit>>()!!(fovy, aspect, zNear, zFar)

fun gluPickMatrix(x: Double, y: Double, width: Double, height: Double, viewport: CPointer<*>?): Unit = proc(procs, 365, "GLU32.dll", "gluPickMatrix").toCPointer<CFunction<(Double, Double, Double, Double, Long) -> Unit>>()!!(x, y, width, height, address(viewport))

fun gluPickMatrix(x: Double, y: Double, width: Double, height: Double, viewport: CValuesRef<*>?): Unit = memScoped { gluPickMatrix(x, y, width, height, viewport?.getPointer(this)) }

fun gluLookAt(eyex: Double, eyey: Double, eyez: Double, centerx: Double, centery: Double, centerz: Double, upx: Double, upy: Double, upz: Double): Unit = proc(procs, 366, "GLU32.dll", "gluLookAt").toCPointer<CFunction<(Double, Double, Double, Double, Double, Double, Double, Double, Double) -> Unit>>()!!(eyex, eyey, eyez, centerx, centery, centerz, upx, upy, upz)

fun gluProject(objx: Double, objy: Double, objz: Double, modelMatrix: CPointer<*>?, projMatrix: CPointer<*>?, viewport: CPointer<*>?, winx: CPointer<*>?, winy: CPointer<*>?, winz: CPointer<*>?): Int = proc(procs, 367, "GLU32.dll", "gluProject").toCPointer<CFunction<(Double, Double, Double, Long, Long, Long, Long, Long, Long) -> Int>>()!!(objx, objy, objz, address(modelMatrix), address(projMatrix), address(viewport), address(winx), address(winy), address(winz))

fun gluProject(objx: Double, objy: Double, objz: Double, modelMatrix: CValuesRef<*>?, projMatrix: CValuesRef<*>?, viewport: CValuesRef<*>?, winx: CValuesRef<*>?, winy: CValuesRef<*>?, winz: CValuesRef<*>?): Int = memScoped { gluProject(objx, objy, objz, modelMatrix?.getPointer(this), projMatrix?.getPointer(this), viewport?.getPointer(this), winx?.getPointer(this), winy?.getPointer(this), winz?.getPointer(this)) }

fun gluUnProject(winx: Double, winy: Double, winz: Double, modelMatrix: CPointer<*>?, projMatrix: CPointer<*>?, viewport: CPointer<*>?, objx: CPointer<*>?, objy: CPointer<*>?, objz: CPointer<*>?): Int = proc(procs, 368, "GLU32.dll", "gluUnProject").toCPointer<CFunction<(Double, Double, Double, Long, Long, Long, Long, Long, Long) -> Int>>()!!(winx, winy, winz, address(modelMatrix), address(projMatrix), address(viewport), address(objx), address(objy), address(objz))

fun gluUnProject(winx: Double, winy: Double, winz: Double, modelMatrix: CValuesRef<*>?, projMatrix: CValuesRef<*>?, viewport: CValuesRef<*>?, objx: CValuesRef<*>?, objy: CValuesRef<*>?, objz: CValuesRef<*>?): Int = memScoped { gluUnProject(winx, winy, winz, modelMatrix?.getPointer(this), projMatrix?.getPointer(this), viewport?.getPointer(this), objx?.getPointer(this), objy?.getPointer(this), objz?.getPointer(this)) }

fun gluScaleImage(format: UInt, widthin: Int, heightin: Int, typein: UInt, datain: CPointer<*>?, widthout: Int, heightout: Int, typeout: UInt, dataout: CPointer<*>?): Int = proc(procs, 369, "GLU32.dll", "gluScaleImage").toCPointer<CFunction<(Int, Int, Int, Int, Long, Int, Int, Int, Long) -> Int>>()!!(format.toInt(), widthin, heightin, typein.toInt(), address(datain), widthout, heightout, typeout.toInt(), address(dataout))

fun gluScaleImage(format: UInt, widthin: Int, heightin: Int, typein: UInt, datain: CValuesRef<*>?, widthout: Int, heightout: Int, typeout: UInt, dataout: CValuesRef<*>?): Int = memScoped { gluScaleImage(format, widthin, heightin, typein, datain?.getPointer(this), widthout, heightout, typeout, dataout?.getPointer(this)) }

fun gluBuild1DMipmaps(target: UInt, components: Int, width: Int, format: UInt, type: UInt, data: CPointer<*>?): Int = proc(procs, 370, "GLU32.dll", "gluBuild1DMipmaps").toCPointer<CFunction<(Int, Int, Int, Int, Int, Long) -> Int>>()!!(target.toInt(), components, width, format.toInt(), type.toInt(), address(data))

fun gluBuild1DMipmaps(target: UInt, components: Int, width: Int, format: UInt, type: UInt, data: CValuesRef<*>?): Int = memScoped { gluBuild1DMipmaps(target, components, width, format, type, data?.getPointer(this)) }

fun gluBuild2DMipmaps(target: UInt, components: Int, width: Int, height: Int, format: UInt, type: UInt, data: CPointer<*>?): Int = proc(procs, 371, "GLU32.dll", "gluBuild2DMipmaps").toCPointer<CFunction<(Int, Int, Int, Int, Int, Int, Long) -> Int>>()!!(target.toInt(), components, width, height, format.toInt(), type.toInt(), address(data))

fun gluBuild2DMipmaps(target: UInt, components: Int, width: Int, height: Int, format: UInt, type: UInt, data: CValuesRef<*>?): Int = memScoped { gluBuild2DMipmaps(target, components, width, height, format, type, data?.getPointer(this)) }

fun gluNewQuadric(): COpaquePointer? = proc(procs, 372, "GLU32.dll", "gluNewQuadric").toCPointer<CFunction<() -> Long>>()!!().toCPointer<COpaque>()

fun gluDeleteQuadric(state: CPointer<*>?): Unit = proc(procs, 373, "GLU32.dll", "gluDeleteQuadric").toCPointer<CFunction<(Long) -> Unit>>()!!(address(state))

fun gluDeleteQuadric(state: CValuesRef<*>?): Unit = memScoped { gluDeleteQuadric(state?.getPointer(this)) }

fun gluQuadricNormals(quadObject: CPointer<*>?, normals: UInt): Unit = proc(procs, 374, "GLU32.dll", "gluQuadricNormals").toCPointer<CFunction<(Long, Int) -> Unit>>()!!(address(quadObject), normals.toInt())

fun gluQuadricNormals(quadObject: CValuesRef<*>?, normals: UInt): Unit = memScoped { gluQuadricNormals(quadObject?.getPointer(this), normals) }

fun gluQuadricTexture(quadObject: CPointer<*>?, textureCoords: UByte): Unit = proc(procs, 375, "GLU32.dll", "gluQuadricTexture").toCPointer<CFunction<(Long, Int) -> Unit>>()!!(address(quadObject), textureCoords.toInt())

fun gluQuadricTexture(quadObject: CValuesRef<*>?, textureCoords: UByte): Unit = memScoped { gluQuadricTexture(quadObject?.getPointer(this), textureCoords) }

fun gluQuadricOrientation(quadObject: CPointer<*>?, orientation: UInt): Unit = proc(procs, 376, "GLU32.dll", "gluQuadricOrientation").toCPointer<CFunction<(Long, Int) -> Unit>>()!!(address(quadObject), orientation.toInt())

fun gluQuadricOrientation(quadObject: CValuesRef<*>?, orientation: UInt): Unit = memScoped { gluQuadricOrientation(quadObject?.getPointer(this), orientation) }

fun gluQuadricDrawStyle(quadObject: CPointer<*>?, drawStyle: UInt): Unit = proc(procs, 377, "GLU32.dll", "gluQuadricDrawStyle").toCPointer<CFunction<(Long, Int) -> Unit>>()!!(address(quadObject), drawStyle.toInt())

fun gluQuadricDrawStyle(quadObject: CValuesRef<*>?, drawStyle: UInt): Unit = memScoped { gluQuadricDrawStyle(quadObject?.getPointer(this), drawStyle) }

fun gluCylinder(qobj: CPointer<*>?, baseRadius: Double, topRadius: Double, height: Double, slices: Int, stacks: Int): Unit = proc(procs, 378, "GLU32.dll", "gluCylinder").toCPointer<CFunction<(Long, Double, Double, Double, Int, Int) -> Unit>>()!!(address(qobj), baseRadius, topRadius, height, slices, stacks)

fun gluCylinder(qobj: CValuesRef<*>?, baseRadius: Double, topRadius: Double, height: Double, slices: Int, stacks: Int): Unit = memScoped { gluCylinder(qobj?.getPointer(this), baseRadius, topRadius, height, slices, stacks) }

fun gluDisk(qobj: CPointer<*>?, innerRadius: Double, outerRadius: Double, slices: Int, loops: Int): Unit = proc(procs, 379, "GLU32.dll", "gluDisk").toCPointer<CFunction<(Long, Double, Double, Int, Int) -> Unit>>()!!(address(qobj), innerRadius, outerRadius, slices, loops)

fun gluDisk(qobj: CValuesRef<*>?, innerRadius: Double, outerRadius: Double, slices: Int, loops: Int): Unit = memScoped { gluDisk(qobj?.getPointer(this), innerRadius, outerRadius, slices, loops) }

fun gluPartialDisk(qobj: CPointer<*>?, innerRadius: Double, outerRadius: Double, slices: Int, loops: Int, startAngle: Double, sweepAngle: Double): Unit = proc(procs, 380, "GLU32.dll", "gluPartialDisk").toCPointer<CFunction<(Long, Double, Double, Int, Int, Double, Double) -> Unit>>()!!(address(qobj), innerRadius, outerRadius, slices, loops, startAngle, sweepAngle)

fun gluPartialDisk(qobj: CValuesRef<*>?, innerRadius: Double, outerRadius: Double, slices: Int, loops: Int, startAngle: Double, sweepAngle: Double): Unit = memScoped { gluPartialDisk(qobj?.getPointer(this), innerRadius, outerRadius, slices, loops, startAngle, sweepAngle) }

fun gluSphere(qobj: CPointer<*>?, radius: Double, slices: Int, stacks: Int): Unit = proc(procs, 381, "GLU32.dll", "gluSphere").toCPointer<CFunction<(Long, Double, Int, Int) -> Unit>>()!!(address(qobj), radius, slices, stacks)

fun gluSphere(qobj: CValuesRef<*>?, radius: Double, slices: Int, stacks: Int): Unit = memScoped { gluSphere(qobj?.getPointer(this), radius, slices, stacks) }

fun gluQuadricCallback(qobj: CPointer<*>?, which: UInt, fn: Long): Unit = proc(procs, 382, "GLU32.dll", "gluQuadricCallback").toCPointer<CFunction<(Long, Int, Long) -> Unit>>()!!(address(qobj), which.toInt(), fn)

fun gluQuadricCallback(qobj: CValuesRef<*>?, which: UInt, fn: Long): Unit = memScoped { gluQuadricCallback(qobj?.getPointer(this), which, fn) }

fun gluNewTess(): COpaquePointer? = proc(procs, 383, "GLU32.dll", "gluNewTess").toCPointer<CFunction<() -> Long>>()!!().toCPointer<COpaque>()

fun gluDeleteTess(tess: CPointer<*>?): Unit = proc(procs, 384, "GLU32.dll", "gluDeleteTess").toCPointer<CFunction<(Long) -> Unit>>()!!(address(tess))

fun gluDeleteTess(tess: CValuesRef<*>?): Unit = memScoped { gluDeleteTess(tess?.getPointer(this)) }

fun gluTessBeginPolygon(tess: CPointer<*>?, polygon_data: CPointer<*>?): Unit = proc(procs, 385, "GLU32.dll", "gluTessBeginPolygon").toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(tess), address(polygon_data))

fun gluTessBeginPolygon(tess: CValuesRef<*>?, polygon_data: CValuesRef<*>?): Unit = memScoped { gluTessBeginPolygon(tess?.getPointer(this), polygon_data?.getPointer(this)) }

fun gluTessBeginContour(tess: CPointer<*>?): Unit = proc(procs, 386, "GLU32.dll", "gluTessBeginContour").toCPointer<CFunction<(Long) -> Unit>>()!!(address(tess))

fun gluTessBeginContour(tess: CValuesRef<*>?): Unit = memScoped { gluTessBeginContour(tess?.getPointer(this)) }

fun gluTessVertex(tess: CPointer<*>?, coords: CPointer<*>?, data: CPointer<*>?): Unit = proc(procs, 387, "GLU32.dll", "gluTessVertex").toCPointer<CFunction<(Long, Long, Long) -> Unit>>()!!(address(tess), address(coords), address(data))

fun gluTessVertex(tess: CValuesRef<*>?, coords: CValuesRef<*>?, data: CValuesRef<*>?): Unit = memScoped { gluTessVertex(tess?.getPointer(this), coords?.getPointer(this), data?.getPointer(this)) }

fun gluTessEndContour(tess: CPointer<*>?): Unit = proc(procs, 388, "GLU32.dll", "gluTessEndContour").toCPointer<CFunction<(Long) -> Unit>>()!!(address(tess))

fun gluTessEndContour(tess: CValuesRef<*>?): Unit = memScoped { gluTessEndContour(tess?.getPointer(this)) }

fun gluTessEndPolygon(tess: CPointer<*>?): Unit = proc(procs, 389, "GLU32.dll", "gluTessEndPolygon").toCPointer<CFunction<(Long) -> Unit>>()!!(address(tess))

fun gluTessEndPolygon(tess: CValuesRef<*>?): Unit = memScoped { gluTessEndPolygon(tess?.getPointer(this)) }

fun gluTessProperty(tess: CPointer<*>?, which: UInt, value0: Double): Unit = proc(procs, 390, "GLU32.dll", "gluTessProperty").toCPointer<CFunction<(Long, Int, Double) -> Unit>>()!!(address(tess), which.toInt(), value0)

fun gluTessProperty(tess: CValuesRef<*>?, which: UInt, value0: Double): Unit = memScoped { gluTessProperty(tess?.getPointer(this), which, value0) }

fun gluTessNormal(tess: CPointer<*>?, x: Double, y: Double, z: Double): Unit = proc(procs, 391, "GLU32.dll", "gluTessNormal").toCPointer<CFunction<(Long, Double, Double, Double) -> Unit>>()!!(address(tess), x, y, z)

fun gluTessNormal(tess: CValuesRef<*>?, x: Double, y: Double, z: Double): Unit = memScoped { gluTessNormal(tess?.getPointer(this), x, y, z) }

fun gluTessCallback(tess: CPointer<*>?, which: UInt, fn: Long): Unit = proc(procs, 392, "GLU32.dll", "gluTessCallback").toCPointer<CFunction<(Long, Int, Long) -> Unit>>()!!(address(tess), which.toInt(), fn)

fun gluTessCallback(tess: CValuesRef<*>?, which: UInt, fn: Long): Unit = memScoped { gluTessCallback(tess?.getPointer(this), which, fn) }

fun gluGetTessProperty(tess: CPointer<*>?, which: UInt, value0: CPointer<*>?): Unit = proc(procs, 393, "GLU32.dll", "gluGetTessProperty").toCPointer<CFunction<(Long, Int, Long) -> Unit>>()!!(address(tess), which.toInt(), address(value0))

fun gluGetTessProperty(tess: CValuesRef<*>?, which: UInt, value0: CValuesRef<*>?): Unit = memScoped { gluGetTessProperty(tess?.getPointer(this), which, value0?.getPointer(this)) }

fun gluNewNurbsRenderer(): COpaquePointer? = proc(procs, 394, "GLU32.dll", "gluNewNurbsRenderer").toCPointer<CFunction<() -> Long>>()!!().toCPointer<COpaque>()

fun gluDeleteNurbsRenderer(nobj: CPointer<*>?): Unit = proc(procs, 395, "GLU32.dll", "gluDeleteNurbsRenderer").toCPointer<CFunction<(Long) -> Unit>>()!!(address(nobj))

fun gluDeleteNurbsRenderer(nobj: CValuesRef<*>?): Unit = memScoped { gluDeleteNurbsRenderer(nobj?.getPointer(this)) }

fun gluBeginSurface(nobj: CPointer<*>?): Unit = proc(procs, 396, "GLU32.dll", "gluBeginSurface").toCPointer<CFunction<(Long) -> Unit>>()!!(address(nobj))

fun gluBeginSurface(nobj: CValuesRef<*>?): Unit = memScoped { gluBeginSurface(nobj?.getPointer(this)) }

fun gluBeginCurve(nobj: CPointer<*>?): Unit = proc(procs, 397, "GLU32.dll", "gluBeginCurve").toCPointer<CFunction<(Long) -> Unit>>()!!(address(nobj))

fun gluBeginCurve(nobj: CValuesRef<*>?): Unit = memScoped { gluBeginCurve(nobj?.getPointer(this)) }

fun gluEndCurve(nobj: CPointer<*>?): Unit = proc(procs, 398, "GLU32.dll", "gluEndCurve").toCPointer<CFunction<(Long) -> Unit>>()!!(address(nobj))

fun gluEndCurve(nobj: CValuesRef<*>?): Unit = memScoped { gluEndCurve(nobj?.getPointer(this)) }

fun gluEndSurface(nobj: CPointer<*>?): Unit = proc(procs, 399, "GLU32.dll", "gluEndSurface").toCPointer<CFunction<(Long) -> Unit>>()!!(address(nobj))

fun gluEndSurface(nobj: CValuesRef<*>?): Unit = memScoped { gluEndSurface(nobj?.getPointer(this)) }

fun gluBeginTrim(nobj: CPointer<*>?): Unit = proc(procs, 400, "GLU32.dll", "gluBeginTrim").toCPointer<CFunction<(Long) -> Unit>>()!!(address(nobj))

fun gluBeginTrim(nobj: CValuesRef<*>?): Unit = memScoped { gluBeginTrim(nobj?.getPointer(this)) }

fun gluEndTrim(nobj: CPointer<*>?): Unit = proc(procs, 401, "GLU32.dll", "gluEndTrim").toCPointer<CFunction<(Long) -> Unit>>()!!(address(nobj))

fun gluEndTrim(nobj: CValuesRef<*>?): Unit = memScoped { gluEndTrim(nobj?.getPointer(this)) }

fun gluPwlCurve(nobj: CPointer<*>?, count: Int, array: CPointer<*>?, stride: Int, type: UInt): Unit = proc(procs, 402, "GLU32.dll", "gluPwlCurve").toCPointer<CFunction<(Long, Int, Long, Int, Int) -> Unit>>()!!(address(nobj), count, address(array), stride, type.toInt())

fun gluPwlCurve(nobj: CValuesRef<*>?, count: Int, array: CValuesRef<*>?, stride: Int, type: UInt): Unit = memScoped { gluPwlCurve(nobj?.getPointer(this), count, array?.getPointer(this), stride, type) }

fun gluNurbsCurve(nobj: CPointer<*>?, nknots: Int, knot: CPointer<*>?, stride: Int, ctlarray: CPointer<*>?, order: Int, type: UInt): Unit = proc(procs, 403, "GLU32.dll", "gluNurbsCurve").toCPointer<CFunction<(Long, Int, Long, Int, Long, Int, Int) -> Unit>>()!!(address(nobj), nknots, address(knot), stride, address(ctlarray), order, type.toInt())

fun gluNurbsCurve(nobj: CValuesRef<*>?, nknots: Int, knot: CValuesRef<*>?, stride: Int, ctlarray: CValuesRef<*>?, order: Int, type: UInt): Unit = memScoped { gluNurbsCurve(nobj?.getPointer(this), nknots, knot?.getPointer(this), stride, ctlarray?.getPointer(this), order, type) }

fun gluNurbsSurface(nobj: CPointer<*>?, sknot_count: Int, sknot: CPointer<*>?, tknot_count: Int, tknot: CPointer<*>?, s_stride: Int, t_stride: Int, ctlarray: CPointer<*>?, sorder: Int, torder: Int, type: UInt): Unit = proc(procs, 404, "GLU32.dll", "gluNurbsSurface").toCPointer<CFunction<(Long, Int, Long, Int, Long, Int, Int, Long, Int, Int, Int) -> Unit>>()!!(address(nobj), sknot_count, address(sknot), tknot_count, address(tknot), s_stride, t_stride, address(ctlarray), sorder, torder, type.toInt())

fun gluNurbsSurface(nobj: CValuesRef<*>?, sknot_count: Int, sknot: CValuesRef<*>?, tknot_count: Int, tknot: CValuesRef<*>?, s_stride: Int, t_stride: Int, ctlarray: CValuesRef<*>?, sorder: Int, torder: Int, type: UInt): Unit = memScoped { gluNurbsSurface(nobj?.getPointer(this), sknot_count, sknot?.getPointer(this), tknot_count, tknot?.getPointer(this), s_stride, t_stride, ctlarray?.getPointer(this), sorder, torder, type) }

fun gluLoadSamplingMatrices(nobj: CPointer<*>?, modelMatrix: CPointer<*>?, projMatrix: CPointer<*>?, viewport: CPointer<*>?): Unit = proc(procs, 405, "GLU32.dll", "gluLoadSamplingMatrices").toCPointer<CFunction<(Long, Long, Long, Long) -> Unit>>()!!(address(nobj), address(modelMatrix), address(projMatrix), address(viewport))

fun gluLoadSamplingMatrices(nobj: CValuesRef<*>?, modelMatrix: CValuesRef<*>?, projMatrix: CValuesRef<*>?, viewport: CValuesRef<*>?): Unit = memScoped { gluLoadSamplingMatrices(nobj?.getPointer(this), modelMatrix?.getPointer(this), projMatrix?.getPointer(this), viewport?.getPointer(this)) }

fun gluNurbsProperty(nobj: CPointer<*>?, property: UInt, value0: Float): Unit = proc(procs, 406, "GLU32.dll", "gluNurbsProperty").toCPointer<CFunction<(Long, Int, Float) -> Unit>>()!!(address(nobj), property.toInt(), value0)

fun gluNurbsProperty(nobj: CValuesRef<*>?, property: UInt, value0: Float): Unit = memScoped { gluNurbsProperty(nobj?.getPointer(this), property, value0) }

fun gluGetNurbsProperty(nobj: CPointer<*>?, property: UInt, value0: CPointer<*>?): Unit = proc(procs, 407, "GLU32.dll", "gluGetNurbsProperty").toCPointer<CFunction<(Long, Int, Long) -> Unit>>()!!(address(nobj), property.toInt(), address(value0))

fun gluGetNurbsProperty(nobj: CValuesRef<*>?, property: UInt, value0: CValuesRef<*>?): Unit = memScoped { gluGetNurbsProperty(nobj?.getPointer(this), property, value0?.getPointer(this)) }

fun gluNurbsCallback(nobj: CPointer<*>?, which: UInt, fn: Long): Unit = proc(procs, 408, "GLU32.dll", "gluNurbsCallback").toCPointer<CFunction<(Long, Int, Long) -> Unit>>()!!(address(nobj), which.toInt(), fn)

fun gluNurbsCallback(nobj: CValuesRef<*>?, which: UInt, fn: Long): Unit = memScoped { gluNurbsCallback(nobj?.getPointer(this), which, fn) }

fun gluBeginPolygon(tess: CPointer<*>?): Unit = proc(procs, 409, "GLU32.dll", "gluBeginPolygon").toCPointer<CFunction<(Long) -> Unit>>()!!(address(tess))

fun gluBeginPolygon(tess: CValuesRef<*>?): Unit = memScoped { gluBeginPolygon(tess?.getPointer(this)) }

fun gluNextContour(tess: CPointer<*>?, type: UInt): Unit = proc(procs, 410, "GLU32.dll", "gluNextContour").toCPointer<CFunction<(Long, Int) -> Unit>>()!!(address(tess), type.toInt())

fun gluNextContour(tess: CValuesRef<*>?, type: UInt): Unit = memScoped { gluNextContour(tess?.getPointer(this), type) }

fun gluEndPolygon(tess: CPointer<*>?): Unit = proc(procs, 411, "GLU32.dll", "gluEndPolygon").toCPointer<CFunction<(Long) -> Unit>>()!!(address(tess))

fun gluEndPolygon(tess: CValuesRef<*>?): Unit = memScoped { gluEndPolygon(tess?.getPointer(this)) }

class EMRPIXELFORMAT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 4)

    val emr: windows.win32.graphics.gdi.EMR get() = memberAt(0L)
    val pfd: PIXELFORMATDESCRIPTOR get() = memberAt(8L)
}

typealias GLUnurbs = Long

typealias GLUquadric = Long

typealias GLUtesselator = Long

class GLYPHMETRICSFLOAT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    var gmfBlackBoxX: Float
        get() = memberAt<FloatVar>(0L).value
        set(value) {
            memberAt<FloatVar>(0L).value = value
        }
    var gmfBlackBoxY: Float
        get() = memberAt<FloatVar>(4L).value
        set(value) {
            memberAt<FloatVar>(4L).value = value
        }
    val gmfptGlyphOrigin: POINTFLOAT get() = memberAt(8L)
    var gmfCellIncX: Float
        get() = memberAt<FloatVar>(16L).value
        set(value) {
            memberAt<FloatVar>(16L).value = value
        }
    var gmfCellIncY: Float
        get() = memberAt<FloatVar>(20L).value
        set(value) {
            memberAt<FloatVar>(20L).value = value
        }
}

typealias HGLRC = COpaquePointer?

class LAYERPLANEDESCRIPTOR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 4)

    var nSize: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var nVersion: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var iPixelType: UByte
        get() = memberAt<UByteVar>(8L).value
        set(value) {
            memberAt<UByteVar>(8L).value = value
        }
    var cColorBits: UByte
        get() = memberAt<UByteVar>(9L).value
        set(value) {
            memberAt<UByteVar>(9L).value = value
        }
    var cRedBits: UByte
        get() = memberAt<UByteVar>(10L).value
        set(value) {
            memberAt<UByteVar>(10L).value = value
        }
    var cRedShift: UByte
        get() = memberAt<UByteVar>(11L).value
        set(value) {
            memberAt<UByteVar>(11L).value = value
        }
    var cGreenBits: UByte
        get() = memberAt<UByteVar>(12L).value
        set(value) {
            memberAt<UByteVar>(12L).value = value
        }
    var cGreenShift: UByte
        get() = memberAt<UByteVar>(13L).value
        set(value) {
            memberAt<UByteVar>(13L).value = value
        }
    var cBlueBits: UByte
        get() = memberAt<UByteVar>(14L).value
        set(value) {
            memberAt<UByteVar>(14L).value = value
        }
    var cBlueShift: UByte
        get() = memberAt<UByteVar>(15L).value
        set(value) {
            memberAt<UByteVar>(15L).value = value
        }
    var cAlphaBits: UByte
        get() = memberAt<UByteVar>(16L).value
        set(value) {
            memberAt<UByteVar>(16L).value = value
        }
    var cAlphaShift: UByte
        get() = memberAt<UByteVar>(17L).value
        set(value) {
            memberAt<UByteVar>(17L).value = value
        }
    var cAccumBits: UByte
        get() = memberAt<UByteVar>(18L).value
        set(value) {
            memberAt<UByteVar>(18L).value = value
        }
    var cAccumRedBits: UByte
        get() = memberAt<UByteVar>(19L).value
        set(value) {
            memberAt<UByteVar>(19L).value = value
        }
    var cAccumGreenBits: UByte
        get() = memberAt<UByteVar>(20L).value
        set(value) {
            memberAt<UByteVar>(20L).value = value
        }
    var cAccumBlueBits: UByte
        get() = memberAt<UByteVar>(21L).value
        set(value) {
            memberAt<UByteVar>(21L).value = value
        }
    var cAccumAlphaBits: UByte
        get() = memberAt<UByteVar>(22L).value
        set(value) {
            memberAt<UByteVar>(22L).value = value
        }
    var cDepthBits: UByte
        get() = memberAt<UByteVar>(23L).value
        set(value) {
            memberAt<UByteVar>(23L).value = value
        }
    var cStencilBits: UByte
        get() = memberAt<UByteVar>(24L).value
        set(value) {
            memberAt<UByteVar>(24L).value = value
        }
    var cAuxBuffers: UByte
        get() = memberAt<UByteVar>(25L).value
        set(value) {
            memberAt<UByteVar>(25L).value = value
        }
    var iLayerPlane: UByte
        get() = memberAt<UByteVar>(26L).value
        set(value) {
            memberAt<UByteVar>(26L).value = value
        }
    var bReserved: UByte
        get() = memberAt<UByteVar>(27L).value
        set(value) {
            memberAt<UByteVar>(27L).value = value
        }
    var crTransparent: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
}

typealias PFD_FLAGS = UInt

const val PFD_DOUBLEBUFFER: UInt = 0x1u

const val PFD_STEREO: UInt = 0x2u

const val PFD_DRAW_TO_WINDOW: UInt = 0x4u

const val PFD_DRAW_TO_BITMAP: UInt = 0x8u

const val PFD_SUPPORT_GDI: UInt = 0x10u

const val PFD_SUPPORT_OPENGL: UInt = 0x20u

const val PFD_GENERIC_FORMAT: UInt = 0x40u

const val PFD_NEED_PALETTE: UInt = 0x80u

const val PFD_NEED_SYSTEM_PALETTE: UInt = 0x100u

const val PFD_SWAP_EXCHANGE: UInt = 0x200u

const val PFD_SWAP_COPY: UInt = 0x400u

const val PFD_SWAP_LAYER_BUFFERS: UInt = 0x800u

const val PFD_GENERIC_ACCELERATED: UInt = 0x1000u

const val PFD_SUPPORT_DIRECTDRAW: UInt = 0x2000u

const val PFD_DIRECT3D_ACCELERATED: UInt = 0x4000u

const val PFD_SUPPORT_COMPOSITION: UInt = 0x8000u

const val PFD_DEPTH_DONTCARE: UInt = 0x20000000u

const val PFD_DOUBLEBUFFER_DONTCARE: UInt = 0x40000000u

const val PFD_STEREO_DONTCARE: UInt = 0x80000000u

typealias PFD_LAYER_TYPE = Byte

const val PFD_UNDERLAY_PLANE: Byte = -1

const val PFD_MAIN_PLANE: Byte = 0

const val PFD_OVERLAY_PLANE: Byte = 1

typealias PFD_PIXEL_TYPE = UByte

const val PFD_TYPE_RGBA: UByte = 0u

const val PFD_TYPE_COLORINDEX: UByte = 1u

class PIXELFORMATDESCRIPTOR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 4)

    var nSize: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var nVersion: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var iPixelType: UByte
        get() = memberAt<UByteVar>(8L).value
        set(value) {
            memberAt<UByteVar>(8L).value = value
        }
    var cColorBits: UByte
        get() = memberAt<UByteVar>(9L).value
        set(value) {
            memberAt<UByteVar>(9L).value = value
        }
    var cRedBits: UByte
        get() = memberAt<UByteVar>(10L).value
        set(value) {
            memberAt<UByteVar>(10L).value = value
        }
    var cRedShift: UByte
        get() = memberAt<UByteVar>(11L).value
        set(value) {
            memberAt<UByteVar>(11L).value = value
        }
    var cGreenBits: UByte
        get() = memberAt<UByteVar>(12L).value
        set(value) {
            memberAt<UByteVar>(12L).value = value
        }
    var cGreenShift: UByte
        get() = memberAt<UByteVar>(13L).value
        set(value) {
            memberAt<UByteVar>(13L).value = value
        }
    var cBlueBits: UByte
        get() = memberAt<UByteVar>(14L).value
        set(value) {
            memberAt<UByteVar>(14L).value = value
        }
    var cBlueShift: UByte
        get() = memberAt<UByteVar>(15L).value
        set(value) {
            memberAt<UByteVar>(15L).value = value
        }
    var cAlphaBits: UByte
        get() = memberAt<UByteVar>(16L).value
        set(value) {
            memberAt<UByteVar>(16L).value = value
        }
    var cAlphaShift: UByte
        get() = memberAt<UByteVar>(17L).value
        set(value) {
            memberAt<UByteVar>(17L).value = value
        }
    var cAccumBits: UByte
        get() = memberAt<UByteVar>(18L).value
        set(value) {
            memberAt<UByteVar>(18L).value = value
        }
    var cAccumRedBits: UByte
        get() = memberAt<UByteVar>(19L).value
        set(value) {
            memberAt<UByteVar>(19L).value = value
        }
    var cAccumGreenBits: UByte
        get() = memberAt<UByteVar>(20L).value
        set(value) {
            memberAt<UByteVar>(20L).value = value
        }
    var cAccumBlueBits: UByte
        get() = memberAt<UByteVar>(21L).value
        set(value) {
            memberAt<UByteVar>(21L).value = value
        }
    var cAccumAlphaBits: UByte
        get() = memberAt<UByteVar>(22L).value
        set(value) {
            memberAt<UByteVar>(22L).value = value
        }
    var cDepthBits: UByte
        get() = memberAt<UByteVar>(23L).value
        set(value) {
            memberAt<UByteVar>(23L).value = value
        }
    var cStencilBits: UByte
        get() = memberAt<UByteVar>(24L).value
        set(value) {
            memberAt<UByteVar>(24L).value = value
        }
    var cAuxBuffers: UByte
        get() = memberAt<UByteVar>(25L).value
        set(value) {
            memberAt<UByteVar>(25L).value = value
        }
    var iLayerType: UByte
        get() = memberAt<UByteVar>(26L).value
        set(value) {
            memberAt<UByteVar>(26L).value = value
        }
    var bReserved: UByte
        get() = memberAt<UByteVar>(27L).value
        set(value) {
            memberAt<UByteVar>(27L).value = value
        }
    var dwLayerMask: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var dwVisibleMask: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var dwDamageMask: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
}

class POINTFLOAT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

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
}

