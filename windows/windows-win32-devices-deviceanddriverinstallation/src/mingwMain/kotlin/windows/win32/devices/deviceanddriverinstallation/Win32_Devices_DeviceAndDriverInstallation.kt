@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.devices.deviceanddriverinstallation

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(575)

const val NUM_CM_PROB_V1: UInt = 0x25u

const val NUM_CM_PROB_V2: UInt = 0x32u

const val NUM_CM_PROB_V3: UInt = 0x33u

const val NUM_CM_PROB_V4: UInt = 0x34u

const val NUM_CM_PROB_V5: UInt = 0x35u

const val NUM_CM_PROB_V6: UInt = 0x36u

const val NUM_CM_PROB_V7: UInt = 0x37u

const val NUM_CM_PROB_V8: UInt = 0x39u

const val NUM_CM_PROB_V9: UInt = 0x3au

const val NUM_CM_PROB: UInt = 0x3au

const val LCPRI_FORCECONFIG: UInt = 0x0u

const val LCPRI_BOOTCONFIG: UInt = 0x1u

const val LCPRI_DESIRED: UInt = 0x2000u

const val LCPRI_NORMAL: UInt = 0x3000u

const val LCPRI_LASTBESTCONFIG: UInt = 0x3fffu

const val LCPRI_SUBOPTIMAL: UInt = 0x5000u

const val LCPRI_LASTSOFTCONFIG: UInt = 0x7fffu

const val LCPRI_RESTART: UInt = 0x8000u

const val LCPRI_REBOOT: UInt = 0x9000u

const val LCPRI_POWEROFF: UInt = 0xa000u

const val LCPRI_HARDRECONFIG: UInt = 0xc000u

const val LCPRI_HARDWIRED: UInt = 0xe000u

const val LCPRI_IMPOSSIBLE: UInt = 0xf000u

const val LCPRI_DISABLED: UInt = 0xffffu

const val MAX_LCPRI: UInt = 0xffffu

const val CM_DEVICE_PANEL_SIDE_UNKNOWN: UInt = 0x0u

const val CM_DEVICE_PANEL_SIDE_TOP: UInt = 0x1u

const val CM_DEVICE_PANEL_SIDE_BOTTOM: UInt = 0x2u

const val CM_DEVICE_PANEL_SIDE_LEFT: UInt = 0x3u

const val CM_DEVICE_PANEL_SIDE_RIGHT: UInt = 0x4u

const val CM_DEVICE_PANEL_SIDE_FRONT: UInt = 0x5u

const val CM_DEVICE_PANEL_SIDE_BACK: UInt = 0x6u

const val CM_DEVICE_PANEL_EDGE_UNKNOWN: UInt = 0x0u

const val CM_DEVICE_PANEL_EDGE_TOP: UInt = 0x1u

const val CM_DEVICE_PANEL_EDGE_BOTTOM: UInt = 0x2u

const val CM_DEVICE_PANEL_EDGE_LEFT: UInt = 0x3u

const val CM_DEVICE_PANEL_EDGE_RIGHT: UInt = 0x4u

const val CM_DEVICE_PANEL_SHAPE_UNKNOWN: UInt = 0x0u

const val CM_DEVICE_PANEL_SHAPE_RECTANGLE: UInt = 0x1u

const val CM_DEVICE_PANEL_SHAPE_OVAL: UInt = 0x2u

const val CM_DEVICE_PANEL_ORIENTATION_HORIZONTAL: UInt = 0x0u

const val CM_DEVICE_PANEL_ORIENTATION_VERTICAL: UInt = 0x1u

const val CM_DEVICE_PANEL_JOINT_TYPE_UNKNOWN: UInt = 0x0u

const val CM_DEVICE_PANEL_JOINT_TYPE_PLANAR: UInt = 0x1u

const val CM_DEVICE_PANEL_JOINT_TYPE_HINGE: UInt = 0x2u

const val CM_DEVICE_PANEL_JOINT_TYPE_PIVOT: UInt = 0x3u

const val CM_DEVICE_PANEL_JOINT_TYPE_SWIVEL: UInt = 0x4u

val GUID_DEVCLASS_1394: CValue<GUID> get() = guidOf(0x6bdd1fc1u, 0x810fu, 0x11d0u, 0xbec708002be2092fuL)

val GUID_DEVCLASS_1394DEBUG: CValue<GUID> get() = guidOf(0x66f250d6u, 0x7801u, 0x4a64u, 0xb139eea80a450b24uL)

val GUID_DEVCLASS_61883: CValue<GUID> get() = guidOf(0x7ebefbc0u, 0x3200u, 0x11d2u, 0xb4c200a0c9697d07uL)

val GUID_DEVCLASS_ADAPTER: CValue<GUID> get() = guidOf(0x4d36e964u, 0xe325u, 0x11ceu, 0xbfc108002be10318uL)

val GUID_DEVCLASS_APMSUPPORT: CValue<GUID> get() = guidOf(0xd45b1c18u, 0xc8fau, 0x11d1u, 0x9f770000f805f530uL)

val GUID_DEVCLASS_AUDIOPROCESSINGOBJECT: CValue<GUID> get() = guidOf(0x5989fce8u, 0x9cd0u, 0x467du, 0x8a6a5419e31529d4uL)

val GUID_DEVCLASS_AVC: CValue<GUID> get() = guidOf(0xc06ff265u, 0xae09u, 0x48f0u, 0x812c16753d7cba83uL)

val GUID_DEVCLASS_BATTERY: CValue<GUID> get() = guidOf(0x72631e54u, 0x78a4u, 0x11d0u, 0xbcf700aa00b7b32auL)

val GUID_DEVCLASS_BIOMETRIC: CValue<GUID> get() = guidOf(0x53d29ef7u, 0x377cu, 0x4d14u, 0x864beb3a85769359uL)

val GUID_DEVCLASS_BLUETOOTH: CValue<GUID> get() = guidOf(0xe0cbf06cu, 0xcd8bu, 0x4647u, 0xbb8a263b43f0f974uL)

val GUID_DEVCLASS_CAMERA: CValue<GUID> get() = guidOf(0xca3e7ab9u, 0xb4c3u, 0x4ae6u, 0x8251579ef933890fuL)

val GUID_DEVCLASS_CDROM: CValue<GUID> get() = guidOf(0x4d36e965u, 0xe325u, 0x11ceu, 0xbfc108002be10318uL)

val GUID_DEVCLASS_COMPUTEACCELERATOR: CValue<GUID> get() = guidOf(0xf01a9d53u, 0x3ff6u, 0x48d2u, 0x9f97c8a7004be10cuL)

val GUID_DEVCLASS_COMPUTER: CValue<GUID> get() = guidOf(0x4d36e966u, 0xe325u, 0x11ceu, 0xbfc108002be10318uL)

val GUID_DEVCLASS_DECODER: CValue<GUID> get() = guidOf(0x6bdd1fc2u, 0x810fu, 0x11d0u, 0xbec708002be2092fuL)

val GUID_DEVCLASS_DISKDRIVE: CValue<GUID> get() = guidOf(0x4d36e967u, 0xe325u, 0x11ceu, 0xbfc108002be10318uL)

val GUID_DEVCLASS_DISPLAY: CValue<GUID> get() = guidOf(0x4d36e968u, 0xe325u, 0x11ceu, 0xbfc108002be10318uL)

val GUID_DEVCLASS_DOT4: CValue<GUID> get() = guidOf(0x48721b56u, 0x6795u, 0x11d2u, 0xb1a80080c72e74a2uL)

val GUID_DEVCLASS_DOT4PRINT: CValue<GUID> get() = guidOf(0x49ce6ac8u, 0x6f86u, 0x11d2u, 0xb1e50080c72e74a2uL)

val GUID_DEVCLASS_EHSTORAGESILO: CValue<GUID> get() = guidOf(0x9da2b80fu, 0xf89fu, 0x4a49u, 0xa5c2511b085b9e8auL)

val GUID_DEVCLASS_ENUM1394: CValue<GUID> get() = guidOf(0xc459df55u, 0xdb08u, 0x11d1u, 0xb00900a0c9081ff6uL)

val GUID_DEVCLASS_EXTENSION: CValue<GUID> get() = guidOf(0xe2f84ce7u, 0x8efau, 0x411cu, 0xaa6997454ca4cb57uL)

val GUID_DEVCLASS_FDC: CValue<GUID> get() = guidOf(0x4d36e969u, 0xe325u, 0x11ceu, 0xbfc108002be10318uL)

val GUID_DEVCLASS_FIRMWARE: CValue<GUID> get() = guidOf(0xf2e7dd72u, 0x6468u, 0x4e36u, 0xb6f16488f42c1b52uL)

val GUID_DEVCLASS_FLOPPYDISK: CValue<GUID> get() = guidOf(0x4d36e980u, 0xe325u, 0x11ceu, 0xbfc108002be10318uL)

val GUID_DEVCLASS_GENERIC: CValue<GUID> get() = guidOf(0xff494df1u, 0xc4edu, 0x4facu, 0x9b3f3786f6e91e7euL)

val GUID_DEVCLASS_GPS: CValue<GUID> get() = guidOf(0x6bdd1fc3u, 0x810fu, 0x11d0u, 0xbec708002be2092fuL)

val GUID_DEVCLASS_HDC: CValue<GUID> get() = guidOf(0x4d36e96au, 0xe325u, 0x11ceu, 0xbfc108002be10318uL)

val GUID_DEVCLASS_HIDCLASS: CValue<GUID> get() = guidOf(0x745a17a0u, 0x74d3u, 0x11d0u, 0xb6fe00a0c90f57dauL)

val GUID_DEVCLASS_HOLOGRAPHIC: CValue<GUID> get() = guidOf(0xd612553du, 0x6b1u, 0x49cau, 0x8938e39ef80eb16fuL)

val GUID_DEVCLASS_I3C: CValue<GUID> get() = guidOf(0x13cfe1b1u, 0x6b17u, 0x424cu, 0xac3f16ace8733898uL)

val GUID_DEVCLASS_IMAGE: CValue<GUID> get() = guidOf(0x6bdd1fc6u, 0x810fu, 0x11d0u, 0xbec708002be2092fuL)

val GUID_DEVCLASS_INFINIBAND: CValue<GUID> get() = guidOf(0x30ef7132u, 0xd858u, 0x4a0cu, 0xac24b9028a5cca3fuL)

val GUID_DEVCLASS_INFRARED: CValue<GUID> get() = guidOf(0x6bdd1fc5u, 0x810fu, 0x11d0u, 0xbec708002be2092fuL)

val GUID_DEVCLASS_KEYBOARD: CValue<GUID> get() = guidOf(0x4d36e96bu, 0xe325u, 0x11ceu, 0xbfc108002be10318uL)

val GUID_DEVCLASS_LEGACYDRIVER: CValue<GUID> get() = guidOf(0x8ecc055du, 0x47fu, 0x11d1u, 0xa5370000f8753ed1uL)

val GUID_DEVCLASS_MEDIA: CValue<GUID> get() = guidOf(0x4d36e96cu, 0xe325u, 0x11ceu, 0xbfc108002be10318uL)

val GUID_DEVCLASS_MEDIUM_CHANGER: CValue<GUID> get() = guidOf(0xce5939aeu, 0xebdeu, 0x11d0u, 0xb1810000f8753ec4uL)

val GUID_DEVCLASS_MEMORY: CValue<GUID> get() = guidOf(0x5099944au, 0xf6b9u, 0x4057u, 0xa0568c550228544cuL)

val GUID_DEVCLASS_MIDIENDPOINT: CValue<GUID> get() = guidOf(0x762ec895u, 0xf9c4u, 0x4107u, 0xa81a08d8e437c3e5uL)

val GUID_DEVCLASS_MODEM: CValue<GUID> get() = guidOf(0x4d36e96du, 0xe325u, 0x11ceu, 0xbfc108002be10318uL)

val GUID_DEVCLASS_MONITOR: CValue<GUID> get() = guidOf(0x4d36e96eu, 0xe325u, 0x11ceu, 0xbfc108002be10318uL)

val GUID_DEVCLASS_MOUSE: CValue<GUID> get() = guidOf(0x4d36e96fu, 0xe325u, 0x11ceu, 0xbfc108002be10318uL)

val GUID_DEVCLASS_MTD: CValue<GUID> get() = guidOf(0x4d36e970u, 0xe325u, 0x11ceu, 0xbfc108002be10318uL)

val GUID_DEVCLASS_MULTIFUNCTION: CValue<GUID> get() = guidOf(0x4d36e971u, 0xe325u, 0x11ceu, 0xbfc108002be10318uL)

val GUID_DEVCLASS_MULTIPORTSERIAL: CValue<GUID> get() = guidOf(0x50906cb8u, 0xba12u, 0x11d1u, 0xbf5d0000f805f530uL)

val GUID_DEVCLASS_NET: CValue<GUID> get() = guidOf(0x4d36e972u, 0xe325u, 0x11ceu, 0xbfc108002be10318uL)

val GUID_DEVCLASS_NETCLIENT: CValue<GUID> get() = guidOf(0x4d36e973u, 0xe325u, 0x11ceu, 0xbfc108002be10318uL)

val GUID_DEVCLASS_NETDRIVER: CValue<GUID> get() = guidOf(0x87ef9ad1u, 0x8f70u, 0x49eeu, 0xb215ab1fcadcbe3cuL)

val GUID_DEVCLASS_NETSERVICE: CValue<GUID> get() = guidOf(0x4d36e974u, 0xe325u, 0x11ceu, 0xbfc108002be10318uL)

val GUID_DEVCLASS_NETTRANS: CValue<GUID> get() = guidOf(0x4d36e975u, 0xe325u, 0x11ceu, 0xbfc108002be10318uL)

val GUID_DEVCLASS_NETUIO: CValue<GUID> get() = guidOf(0x78912bc1u, 0xcb8eu, 0x4b28u, 0xa329f322ebadbe0fuL)

val GUID_DEVCLASS_NODRIVER: CValue<GUID> get() = guidOf(0x4d36e976u, 0xe325u, 0x11ceu, 0xbfc108002be10318uL)

val GUID_DEVCLASS_PCMCIA: CValue<GUID> get() = guidOf(0x4d36e977u, 0xe325u, 0x11ceu, 0xbfc108002be10318uL)

val GUID_DEVCLASS_PNPPRINTERS: CValue<GUID> get() = guidOf(0x4658ee7eu, 0xf050u, 0x11d1u, 0xb6bd00c04fa372a7uL)

val GUID_DEVCLASS_PORTS: CValue<GUID> get() = guidOf(0x4d36e978u, 0xe325u, 0x11ceu, 0xbfc108002be10318uL)

val GUID_DEVCLASS_PRIMITIVE: CValue<GUID> get() = guidOf(0x242681d1u, 0xeed3u, 0x41d2u, 0xa1ef1468fc843106uL)

val GUID_DEVCLASS_PRINTER: CValue<GUID> get() = guidOf(0x4d36e979u, 0xe325u, 0x11ceu, 0xbfc108002be10318uL)

val GUID_DEVCLASS_PRINTERUPGRADE: CValue<GUID> get() = guidOf(0x4d36e97au, 0xe325u, 0x11ceu, 0xbfc108002be10318uL)

val GUID_DEVCLASS_PRINTQUEUE: CValue<GUID> get() = guidOf(0x1ed2bbf9u, 0x11f0u, 0x4084u, 0xb21fad83a8e6dcdcuL)

val GUID_DEVCLASS_PROCESSOR: CValue<GUID> get() = guidOf(0x50127dc3u, 0xf36u, 0x415eu, 0xa6cc4cb3be910b65uL)

val GUID_DEVCLASS_PROXIMITY: CValue<GUID> get() = guidOf(0x5630831cu, 0x6c9u, 0x4856u, 0xb327f5d32586e060uL)

val GUID_DEVCLASS_SBP2: CValue<GUID> get() = guidOf(0xd48179beu, 0xec20u, 0x11d1u, 0xb6b800c04fa372a7uL)

val GUID_DEVCLASS_SCMDISK: CValue<GUID> get() = guidOf(0x53966cb1u, 0x4d46u, 0x4166u, 0xbf23c522403cd495uL)

val GUID_DEVCLASS_SCMVOLUME: CValue<GUID> get() = guidOf(0x53ccb149u, 0xe543u, 0x4c84u, 0xb6e0bce4f6b7e806uL)

val GUID_DEVCLASS_SCSIADAPTER: CValue<GUID> get() = guidOf(0x4d36e97bu, 0xe325u, 0x11ceu, 0xbfc108002be10318uL)

val GUID_DEVCLASS_SDHOST: CValue<GUID> get() = guidOf(0xa0a588a4u, 0xc46fu, 0x4b37u, 0xb7eac82fe89870c6uL)

val GUID_DEVCLASS_SECURITYACCELERATOR: CValue<GUID> get() = guidOf(0x268c95a1u, 0xedfeu, 0x11d3u, 0x95c30010dc4050a5uL)

val GUID_DEVCLASS_SECURITYDEVICES: CValue<GUID> get() = guidOf(0xd94ee5d8u, 0xd189u, 0x4994u, 0x83d2f68d7d41b0e6uL)

val GUID_DEVCLASS_SENSOR: CValue<GUID> get() = guidOf(0x5175d334u, 0xc371u, 0x4806u, 0xb3ba71fd53c9258duL)

val GUID_DEVCLASS_SIDESHOW: CValue<GUID> get() = guidOf(0x997b5d8du, 0xc442u, 0x4f2eu, 0xbaf39c8e671e9e21uL)

val GUID_DEVCLASS_SMARTCARDREADER: CValue<GUID> get() = guidOf(0x50dd5230u, 0xba8au, 0x11d1u, 0xbf5d0000f805f530uL)

val GUID_DEVCLASS_SMRDISK: CValue<GUID> get() = guidOf(0x53487c23u, 0x680fu, 0x4585u, 0xacc31f10d6777e82uL)

val GUID_DEVCLASS_SMRVOLUME: CValue<GUID> get() = guidOf(0x53b3cf03u, 0x8f5au, 0x4788u, 0x91b6d19ed9fcccbfuL)

val GUID_DEVCLASS_SOFTWARECOMPONENT: CValue<GUID> get() = guidOf(0x5c4c3332u, 0x344du, 0x483cu, 0x8739259e934c9cc8uL)

val GUID_DEVCLASS_SOFTWAREDEVICE: CValue<GUID> get() = guidOf(0x62f9c741u, 0xb25au, 0x46ceu, 0xb54c9bccce08b6f2uL)

val GUID_DEVCLASS_SOUND: CValue<GUID> get() = guidOf(0x4d36e97cu, 0xe325u, 0x11ceu, 0xbfc108002be10318uL)

val GUID_DEVCLASS_SYSTEM: CValue<GUID> get() = guidOf(0x4d36e97du, 0xe325u, 0x11ceu, 0xbfc108002be10318uL)

val GUID_DEVCLASS_TAPEDRIVE: CValue<GUID> get() = guidOf(0x6d807884u, 0x7d21u, 0x11cfu, 0x801c08002be10318uL)

val GUID_DEVCLASS_THERMAL: CValue<GUID> get() = guidOf(0xca301ce1u, 0x74fcu, 0x45eau, 0xa557461ef48b9e37uL)

val GUID_DEVCLASS_UNKNOWN: CValue<GUID> get() = guidOf(0x4d36e97eu, 0xe325u, 0x11ceu, 0xbfc108002be10318uL)

val GUID_DEVCLASS_UCM: CValue<GUID> get() = guidOf(0xe6f1aa1cu, 0x7f3bu, 0x4473u, 0xb2e8c97d8ac71d53uL)

val GUID_DEVCLASS_USB: CValue<GUID> get() = guidOf(0x36fc9e60u, 0xc465u, 0x11cfu, 0x8056444553540000uL)

val GUID_DEVCLASS_USBDEVICE: CValue<GUID> get() = guidOf(0x88bae032u, 0x5a81u, 0x49f0u, 0xbc3da4ff138216d6uL)

val GUID_DEVCLASS_USBFUNCTIONCONTROLLER: CValue<GUID> get() = guidOf(0xbbbe8734u, 0x8fau, 0x4966u, 0xb6a64e5ad010cdd7uL)

val GUID_DEVCLASS_VOLUME: CValue<GUID> get() = guidOf(0x71a27cddu, 0x812au, 0x11d0u, 0xbec708002be2092fuL)

val GUID_DEVCLASS_VOLUMESNAPSHOT: CValue<GUID> get() = guidOf(0x533c5b84u, 0xec70u, 0x11d2u, 0x950500c04f79deafuL)

val GUID_DEVCLASS_WCEUSBS: CValue<GUID> get() = guidOf(0x25dbce51u, 0x6c8fu, 0x4a72u, 0x8a6db54c2b4fc835uL)

val GUID_DEVCLASS_WPD: CValue<GUID> get() = guidOf(0xeec5ad98u, 0x8080u, 0x425fu, 0x922adabf3de3f69auL)

val GUID_DEVCLASS_FSFILTER_TOP: CValue<GUID> get() = guidOf(0xb369baf4u, 0x5568u, 0x4e82u, 0xa87ea93eb16bca87uL)

val GUID_DEVCLASS_FSFILTER_ACTIVITYMONITOR: CValue<GUID> get() = guidOf(0xb86dff51u, 0xa31eu, 0x4bacu, 0xb3cfe8cfe75c9fc2uL)

val GUID_DEVCLASS_FSFILTER_UNDELETE: CValue<GUID> get() = guidOf(0xfe8f1572u, 0xc67au, 0x48c0u, 0xbbac0b5c6d66cafbuL)

val GUID_DEVCLASS_FSFILTER_ANTIVIRUS: CValue<GUID> get() = guidOf(0xb1d1a169u, 0xc54fu, 0x4379u, 0x81dbbee7d88d7454uL)

val GUID_DEVCLASS_FSFILTER_REPLICATION: CValue<GUID> get() = guidOf(0x48d3ebc4u, 0x4cf8u, 0x48ffu, 0xb8699c68ad42eb9fuL)

val GUID_DEVCLASS_FSFILTER_CONTINUOUSBACKUP: CValue<GUID> get() = guidOf(0x71aa14f8u, 0x6fadu, 0x4622u, 0xad7792bb9d7e6947uL)

val GUID_DEVCLASS_FSFILTER_CONTENTSCREENER: CValue<GUID> get() = guidOf(0x3e3f0674u, 0xc83cu, 0x4558u, 0xbb269820e1eba5c5uL)

val GUID_DEVCLASS_FSFILTER_QUOTAMANAGEMENT: CValue<GUID> get() = guidOf(0x8503c911u, 0xa6c7u, 0x4919u, 0x8f795028f5866b0cuL)

val GUID_DEVCLASS_FSFILTER_SYSTEMRECOVERY: CValue<GUID> get() = guidOf(0x2db15374u, 0x706eu, 0x4131u, 0xa0c7d7c78eb0289auL)

val GUID_DEVCLASS_FSFILTER_CFSMETADATASERVER: CValue<GUID> get() = guidOf(0xcdcf0939u, 0xb75bu, 0x4630u, 0xbf7680f7ba655884uL)

val GUID_DEVCLASS_FSFILTER_HSM: CValue<GUID> get() = guidOf(0xd546500au, 0x2aebu, 0x45f6u, 0x9482f4b1799c3177uL)

val GUID_DEVCLASS_FSFILTER_COMPRESSION: CValue<GUID> get() = guidOf(0xf3586bafu, 0xb5aau, 0x49b5u, 0x8d6c0569284c639fuL)

val GUID_DEVCLASS_FSFILTER_ENCRYPTION: CValue<GUID> get() = guidOf(0xa0a701c0u, 0xa511u, 0x42ffu, 0xaa6c06dc0395576fuL)

val GUID_DEVCLASS_FSFILTER_VIRTUALIZATION: CValue<GUID> get() = guidOf(0xf75a86c0u, 0x10d8u, 0x4c3au, 0xb233ed60e4cdfaacuL)

val GUID_DEVCLASS_FSFILTER_PHYSICALQUOTAMANAGEMENT: CValue<GUID> get() = guidOf(0x6a0a8e78u, 0xbba6u, 0x4fc4u, 0xa7091e33cd09d67euL)

val GUID_DEVCLASS_FSFILTER_OPENFILEBACKUP: CValue<GUID> get() = guidOf(0xf8ecafa6u, 0x66d1u, 0x41a5u, 0x899b66585d7216b7uL)

val GUID_DEVCLASS_FSFILTER_SECURITYENHANCER: CValue<GUID> get() = guidOf(0xd02bc3dau, 0xc8eu, 0x4945u, 0x9bd5f1883c226c8cuL)

val GUID_DEVCLASS_FSFILTER_COPYPROTECTION: CValue<GUID> get() = guidOf(0x89786ff1u, 0x9c12u, 0x402fu, 0x9c9e17753c7f4375uL)

val GUID_DEVCLASS_FSFILTER_BOTTOM: CValue<GUID> get() = guidOf(0x37765ea0u, 0x5958u, 0x4fc9u, 0xb04b2fdfef97e59euL)

val GUID_DEVCLASS_FSFILTER_SYSTEM: CValue<GUID> get() = guidOf(0x5d1b9aaau, 0x1e2u, 0x46afu, 0x849f272b3f324c46uL)

val GUID_DEVCLASS_FSFILTER_INFRASTRUCTURE: CValue<GUID> get() = guidOf(0xe55fa6f9u, 0x128cu, 0x4d04u, 0xabab630c74b1453auL)

const val LINE_LEN: UInt = 0x100u

const val MAX_INF_STRING_LENGTH: UInt = 0x1000u

const val MAX_INF_SECTION_NAME_LENGTH: UInt = 0xffu

const val MAX_TITLE_LEN: UInt = 0x3cu

const val MAX_INSTRUCTION_LEN: UInt = 0x100u

const val MAX_LABEL_LEN: UInt = 0x1eu

const val MAX_SERVICE_NAME_LEN: UInt = 0x100u

const val MAX_SUBTITLE_LEN: UInt = 0x100u

const val SP_MAX_MACHINENAME_LENGTH: UInt = 0x107u

const val SP_ALTPLATFORM_FLAGS_VERSION_RANGE: UInt = 0x1u

const val SP_ALTPLATFORM_FLAGS_SUITE_MASK: UInt = 0x2u

const val DIRID_ABSOLUTE: Int = -1

const val DIRID_ABSOLUTE_16BIT: UInt = 0xffffu

const val DIRID_NULL: UInt = 0x0u

const val DIRID_SRCPATH: UInt = 0x1u

const val DIRID_WINDOWS: UInt = 0xau

const val DIRID_SYSTEM: UInt = 0xbu

const val DIRID_DRIVERS: UInt = 0xcu

const val DIRID_IOSUBSYS: UInt = 0xcu

const val DIRID_DRIVER_STORE: UInt = 0xdu

const val DIRID_INF: UInt = 0x11u

const val DIRID_HELP: UInt = 0x12u

const val DIRID_FONTS: UInt = 0x14u

const val DIRID_VIEWERS: UInt = 0x15u

const val DIRID_COLOR: UInt = 0x17u

const val DIRID_APPS: UInt = 0x18u

const val DIRID_SHARED: UInt = 0x19u

const val DIRID_BOOT: UInt = 0x1eu

const val DIRID_SYSTEM16: UInt = 0x32u

const val DIRID_SPOOL: UInt = 0x33u

const val DIRID_SPOOLDRIVERS: UInt = 0x34u

const val DIRID_USERPROFILE: UInt = 0x35u

const val DIRID_LOADER: UInt = 0x36u

const val DIRID_PRINTPROCESSOR: UInt = 0x37u

const val DIRID_DEFAULT: UInt = 0xbu

const val DIRID_COMMON_STARTMENU: UInt = 0x4016u

const val DIRID_COMMON_PROGRAMS: UInt = 0x4017u

const val DIRID_COMMON_STARTUP: UInt = 0x4018u

const val DIRID_COMMON_DESKTOPDIRECTORY: UInt = 0x4019u

const val DIRID_COMMON_FAVORITES: UInt = 0x401fu

const val DIRID_COMMON_APPDATA: UInt = 0x4023u

const val DIRID_PROGRAM_FILES: UInt = 0x4026u

const val DIRID_SYSTEM_X86: UInt = 0x4029u

const val DIRID_PROGRAM_FILES_X86: UInt = 0x402au

const val DIRID_PROGRAM_FILES_COMMON: UInt = 0x402bu

const val DIRID_PROGRAM_FILES_COMMONX86: UInt = 0x402cu

const val DIRID_COMMON_TEMPLATES: UInt = 0x402du

const val DIRID_COMMON_DOCUMENTS: UInt = 0x402eu

const val DIRID_USER: UInt = 0x8000u

const val SPFILENOTIFY_STARTQUEUE: UInt = 0x1u

const val SPFILENOTIFY_ENDQUEUE: UInt = 0x2u

const val SPFILENOTIFY_STARTSUBQUEUE: UInt = 0x3u

const val SPFILENOTIFY_ENDSUBQUEUE: UInt = 0x4u

const val SPFILENOTIFY_STARTDELETE: UInt = 0x5u

const val SPFILENOTIFY_ENDDELETE: UInt = 0x6u

const val SPFILENOTIFY_DELETEERROR: UInt = 0x7u

const val SPFILENOTIFY_STARTRENAME: UInt = 0x8u

const val SPFILENOTIFY_ENDRENAME: UInt = 0x9u

const val SPFILENOTIFY_RENAMEERROR: UInt = 0xau

const val SPFILENOTIFY_STARTCOPY: UInt = 0xbu

const val SPFILENOTIFY_ENDCOPY: UInt = 0xcu

const val SPFILENOTIFY_COPYERROR: UInt = 0xdu

const val SPFILENOTIFY_NEEDMEDIA: UInt = 0xeu

const val SPFILENOTIFY_QUEUESCAN: UInt = 0xfu

const val SPFILENOTIFY_CABINETINFO: UInt = 0x10u

const val SPFILENOTIFY_FILEINCABINET: UInt = 0x11u

const val SPFILENOTIFY_NEEDNEWCABINET: UInt = 0x12u

const val SPFILENOTIFY_FILEEXTRACTED: UInt = 0x13u

const val SPFILENOTIFY_FILEOPDELAYED: UInt = 0x14u

const val SPFILENOTIFY_STARTBACKUP: UInt = 0x15u

const val SPFILENOTIFY_BACKUPERROR: UInt = 0x16u

const val SPFILENOTIFY_ENDBACKUP: UInt = 0x17u

const val SPFILENOTIFY_QUEUESCAN_EX: UInt = 0x18u

const val SPFILENOTIFY_STARTREGISTRATION: UInt = 0x19u

const val SPFILENOTIFY_ENDREGISTRATION: UInt = 0x20u

const val SPFILENOTIFY_QUEUESCAN_SIGNERINFO: UInt = 0x40u

const val SPFILENOTIFY_LANGMISMATCH: UInt = 0x10000u

const val SPFILENOTIFY_TARGETEXISTS: UInt = 0x20000u

const val SPFILENOTIFY_TARGETNEWER: UInt = 0x40000u

const val FILEOP_RENAME: UInt = 0x1u

const val FILEOP_BACKUP: UInt = 0x3u

const val FILEOP_ABORT: UInt = 0x0u

const val FILEOP_DOIT: UInt = 0x1u

const val FILEOP_SKIP: UInt = 0x2u

const val FILEOP_RETRY: UInt = 0x1u

const val FILEOP_NEWPATH: UInt = 0x4u

const val COPYFLG_WARN_IF_SKIP: UInt = 0x1u

const val COPYFLG_NOSKIP: UInt = 0x2u

const val COPYFLG_NOVERSIONCHECK: UInt = 0x4u

const val COPYFLG_FORCE_FILE_IN_USE: UInt = 0x8u

const val COPYFLG_NO_OVERWRITE: UInt = 0x10u

const val COPYFLG_NO_VERSION_DIALOG: UInt = 0x20u

const val COPYFLG_OVERWRITE_OLDER_ONLY: UInt = 0x40u

const val COPYFLG_PROTECTED_WINDOWS_DRIVER_FILE: UInt = 0x100u

const val COPYFLG_REPLACEONLY: UInt = 0x400u

const val COPYFLG_NODECOMP: UInt = 0x800u

const val COPYFLG_REPLACE_BOOT_FILE: UInt = 0x1000u

const val COPYFLG_NOPRUNE: UInt = 0x2000u

const val COPYFLG_IN_USE_TRY_RENAME: UInt = 0x4000u

const val DELFLG_IN_USE: UInt = 0x1u

const val DELFLG_IN_USE1: UInt = 0x10000u

const val SPREG_SUCCESS: UInt = 0x0u

const val SPREG_LOADLIBRARY: UInt = 0x1u

const val SPREG_GETPROCADDR: UInt = 0x2u

const val SPREG_REGSVR: UInt = 0x3u

const val SPREG_DLLINSTALL: UInt = 0x4u

const val SPREG_TIMEOUT: UInt = 0x5u

const val SPREG_UNKNOWN: UInt = 0xffffffffu

const val SPINT_ACTIVE: UInt = 0x1u

const val SPINT_DEFAULT: UInt = 0x2u

const val SPINT_REMOVED: UInt = 0x4u

const val SPID_ACTIVE: UInt = 0x1u

const val SPID_DEFAULT: UInt = 0x2u

const val SPID_REMOVED: UInt = 0x4u

const val ENABLECLASS_QUERY: UInt = 0x0u

const val ENABLECLASS_SUCCESS: UInt = 0x1u

const val ENABLECLASS_FAILURE: UInt = 0x2u

const val MAX_INSTALLWIZARD_DYNAPAGES: UInt = 0x14u

const val NDW_INSTALLFLAG_DIDFACTDEFS: UInt = 0x1u

const val NDW_INSTALLFLAG_HARDWAREALLREADYIN: UInt = 0x2u

const val NDW_INSTALLFLAG_NEEDSHUTDOWN: UInt = 0x200u

const val NDW_INSTALLFLAG_EXPRESSINTRO: UInt = 0x400u

const val NDW_INSTALLFLAG_SKIPISDEVINSTALLED: UInt = 0x800u

const val NDW_INSTALLFLAG_NODETECTEDDEVS: UInt = 0x1000u

const val NDW_INSTALLFLAG_INSTALLSPECIFIC: UInt = 0x2000u

const val NDW_INSTALLFLAG_SKIPCLASSLIST: UInt = 0x4000u

const val NDW_INSTALLFLAG_CI_PICKED_OEM: UInt = 0x8000u

const val NDW_INSTALLFLAG_PCMCIAMODE: UInt = 0x10000u

const val NDW_INSTALLFLAG_PCMCIADEVICE: UInt = 0x20000u

const val NDW_INSTALLFLAG_USERCANCEL: UInt = 0x40000u

const val NDW_INSTALLFLAG_KNOWNCLASS: UInt = 0x80000u

const val DYNAWIZ_FLAG_PAGESADDED: UInt = 0x1u

const val DYNAWIZ_FLAG_ANALYZE_HANDLECONFLICT: UInt = 0x8u

const val DYNAWIZ_FLAG_INSTALLDET_NEXT: UInt = 0x2u

const val DYNAWIZ_FLAG_INSTALLDET_PREV: UInt = 0x4u

const val MIN_IDD_DYNAWIZ_RESOURCE_ID: UInt = 0x2710u

const val MAX_IDD_DYNAWIZ_RESOURCE_ID: UInt = 0x2af8u

const val IDD_DYNAWIZ_FIRSTPAGE: UInt = 0x2710u

const val IDD_DYNAWIZ_SELECT_PREVPAGE: UInt = 0x2711u

const val IDD_DYNAWIZ_SELECT_NEXTPAGE: UInt = 0x2712u

const val IDD_DYNAWIZ_ANALYZE_PREVPAGE: UInt = 0x2713u

const val IDD_DYNAWIZ_ANALYZE_NEXTPAGE: UInt = 0x2714u

const val IDD_DYNAWIZ_SELECTDEV_PAGE: UInt = 0x2719u

const val IDD_DYNAWIZ_ANALYZEDEV_PAGE: UInt = 0x271au

const val IDD_DYNAWIZ_INSTALLDETECTEDDEVS_PAGE: UInt = 0x271bu

const val IDD_DYNAWIZ_SELECTCLASS_PAGE: UInt = 0x271cu

const val IDD_DYNAWIZ_INSTALLDETECTED_PREVPAGE: UInt = 0x2716u

const val IDD_DYNAWIZ_INSTALLDETECTED_NEXTPAGE: UInt = 0x2717u

const val IDD_DYNAWIZ_INSTALLDETECTED_NODEVS: UInt = 0x2718u

const val DRIVER_HARDWAREID_RANK: UInt = 0xfffu

const val DRIVER_HARDWAREID_MASK: UInt = 0x80000fffu

const val DRIVER_UNTRUSTED_RANK: UInt = 0x80000000u

const val DRIVER_W9X_SUSPECT_RANK: UInt = 0xc0000000u

const val DRIVER_COMPATID_RANK: UInt = 0x3fffu

const val DRIVER_UNTRUSTED_HARDWAREID_RANK: UInt = 0x8fffu

const val DRIVER_UNTRUSTED_COMPATID_RANK: UInt = 0xbfffu

const val DRIVER_W9X_SUSPECT_HARDWAREID_RANK: UInt = 0xcfffu

const val DRIVER_W9X_SUSPECT_COMPATID_RANK: UInt = 0xffffu

const val SPPSR_SELECT_DEVICE_RESOURCES: UInt = 0x1u

const val SPPSR_ENUM_BASIC_DEVICE_PROPERTIES: UInt = 0x2u

const val SPPSR_ENUM_ADV_DEVICE_PROPERTIES: UInt = 0x3u

const val INFINFO_INF_SPEC_IS_HINF: UInt = 0x1u

const val INFINFO_INF_NAME_IS_ABSOLUTE: UInt = 0x2u

const val INFINFO_DEFAULT_SEARCH: UInt = 0x3u

const val INFINFO_REVERSE_DEFAULT_SEARCH: UInt = 0x4u

const val INFINFO_INF_PATH_LIST_SEARCH: UInt = 0x5u

const val SRCLIST_TEMPORARY: UInt = 0x1u

const val SRCLIST_NOBROWSE: UInt = 0x2u

const val SRCLIST_SYSTEM: UInt = 0x10u

const val SRCLIST_USER: UInt = 0x20u

const val SRCLIST_SYSIFADMIN: UInt = 0x40u

const val SRCLIST_SUBDIRS: UInt = 0x100u

const val SRCLIST_APPEND: UInt = 0x200u

const val SRCLIST_NOSTRIPPLATFORM: UInt = 0x400u

const val IDF_NOBROWSE: UInt = 0x1u

const val IDF_NOSKIP: UInt = 0x2u

const val IDF_NODETAILS: UInt = 0x4u

const val IDF_NOCOMPRESSED: UInt = 0x8u

const val IDF_CHECKFIRST: UInt = 0x100u

const val IDF_NOBEEP: UInt = 0x200u

const val IDF_NOFOREGROUND: UInt = 0x400u

const val IDF_WARNIFSKIP: UInt = 0x800u

const val IDF_NOREMOVABLEMEDIAPROMPT: UInt = 0x1000u

const val IDF_USEDISKNAMEASPROMPT: UInt = 0x2000u

const val IDF_OEMDISK: UInt = 0x80000000u

const val DPROMPT_SUCCESS: UInt = 0x0u

const val DPROMPT_CANCEL: UInt = 0x1u

const val DPROMPT_SKIPFILE: UInt = 0x2u

const val DPROMPT_BUFFERTOOSMALL: UInt = 0x3u

const val DPROMPT_OUTOFMEMORY: UInt = 0x4u

const val SETDIRID_NOT_FULL_PATH: UInt = 0x1u

const val SRCINFO_PATH: UInt = 0x1u

const val SRCINFO_TAGFILE: UInt = 0x2u

const val SRCINFO_DESCRIPTION: UInt = 0x3u

const val SRCINFO_FLAGS: UInt = 0x4u

const val SRCINFO_TAGFILE2: UInt = 0x5u

const val SRC_FLAGS_CABFILE: UInt = 0x10u

const val SP_FLAG_CABINETCONTINUATION: UInt = 0x800u

const val SP_BACKUP_BACKUPPASS: UInt = 0x1u

const val SP_BACKUP_DEMANDPASS: UInt = 0x2u

const val SP_BACKUP_SPECIAL: UInt = 0x4u

const val SP_BACKUP_BOOTFILE: UInt = 0x8u

const val SPQ_DELAYED_COPY: UInt = 0x1u

const val SPQ_FLAG_BACKUP_AWARE: UInt = 0x1u

const val SPQ_FLAG_ABORT_IF_UNSIGNED: UInt = 0x2u

const val SPQ_FLAG_FILES_MODIFIED: UInt = 0x4u

const val SPQ_FLAG_DO_SHUFFLEMOVE: UInt = 0x8u

const val SPQ_FLAG_VALID: UInt = 0xfu

const val SPOST_MAX: UInt = 0x3u

const val SUOI_FORCEDELETE: UInt = 0x1u

const val SUOI_INTERNAL1: UInt = 0x2u

const val SPDSL_IGNORE_DISK: UInt = 0x1u

const val SPDSL_DISALLOW_NEGATIVE_ADJUST: UInt = 0x2u

const val SPFILEQ_FILE_IN_USE: UInt = 0x1u

const val SPFILEQ_REBOOT_RECOMMENDED: UInt = 0x2u

const val SPFILEQ_REBOOT_IN_PROGRESS: UInt = 0x4u

const val FLG_ADDREG_DELREG_BIT: UInt = 0x8000u

const val FLG_ADDREG_BINVALUETYPE: UInt = 0x1u

const val FLG_ADDREG_NOCLOBBER: UInt = 0x2u

const val FLG_ADDREG_DELVAL: UInt = 0x4u

const val FLG_ADDREG_APPEND: UInt = 0x8u

const val FLG_ADDREG_KEYONLY: UInt = 0x10u

const val FLG_ADDREG_OVERWRITEONLY: UInt = 0x20u

const val FLG_ADDREG_64BITKEY: UInt = 0x1000u

const val FLG_ADDREG_KEYONLY_COMMON: UInt = 0x2000u

const val FLG_ADDREG_32BITKEY: UInt = 0x4000u

const val FLG_ADDREG_TYPE_SZ: UInt = 0x0u

const val FLG_ADDREG_TYPE_MULTI_SZ: UInt = 0x10000u

const val FLG_ADDREG_TYPE_EXPAND_SZ: UInt = 0x20000u

const val FLG_DELREG_VALUE: UInt = 0x0u

const val FLG_DELREG_TYPE_SZ: UInt = 0x0u

const val FLG_DELREG_TYPE_MULTI_SZ: UInt = 0x10000u

const val FLG_DELREG_TYPE_EXPAND_SZ: UInt = 0x20000u

const val FLG_DELREG_64BITKEY: UInt = 0x1000u

const val FLG_DELREG_KEYONLY_COMMON: UInt = 0x2000u

const val FLG_DELREG_32BITKEY: UInt = 0x4000u

const val FLG_DELREG_OPERATION_MASK: UInt = 0xfeu

const val FLG_BITREG_CLEARBITS: UInt = 0x0u

const val FLG_BITREG_SETBITS: UInt = 0x1u

const val FLG_BITREG_64BITKEY: UInt = 0x1000u

const val FLG_BITREG_32BITKEY: UInt = 0x4000u

const val FLG_INI2REG_64BITKEY: UInt = 0x1000u

const val FLG_INI2REG_32BITKEY: UInt = 0x4000u

const val FLG_REGSVR_DLLREGISTER: UInt = 0x1u

const val FLG_REGSVR_DLLINSTALL: UInt = 0x2u

const val FLG_PROFITEM_CURRENTUSER: UInt = 0x1u

const val FLG_PROFITEM_DELETE: UInt = 0x2u

const val FLG_PROFITEM_GROUP: UInt = 0x4u

const val FLG_PROFITEM_CSIDL: UInt = 0x8u

const val FLG_ADDPROPERTY_NOCLOBBER: UInt = 0x1u

const val FLG_ADDPROPERTY_OVERWRITEONLY: UInt = 0x2u

const val FLG_ADDPROPERTY_APPEND: UInt = 0x4u

const val FLG_ADDPROPERTY_OR: UInt = 0x8u

const val FLG_ADDPROPERTY_AND: UInt = 0x10u

const val FLG_DELPROPERTY_MULTI_SZ_DELSTRING: UInt = 0x1u

const val SPINST_LOGCONFIG: UInt = 0x1u

const val SPINST_INIFILES: UInt = 0x2u

const val SPINST_REGISTRY: UInt = 0x4u

const val SPINST_INI2REG: UInt = 0x8u

const val SPINST_FILES: UInt = 0x10u

const val SPINST_BITREG: UInt = 0x20u

const val SPINST_REGSVR: UInt = 0x40u

const val SPINST_UNREGSVR: UInt = 0x80u

const val SPINST_PROFILEITEMS: UInt = 0x100u

const val SPINST_COPYINF: UInt = 0x200u

const val SPINST_PROPERTIES: UInt = 0x400u

const val SPINST_ALL: UInt = 0x7ffu

const val SPINST_SINGLESECTION: UInt = 0x10000u

const val SPINST_LOGCONFIG_IS_FORCED: UInt = 0x20000u

const val SPINST_LOGCONFIGS_ARE_OVERRIDES: UInt = 0x40000u

const val SPINST_REGISTERCALLBACKAWARE: UInt = 0x80000u

const val SPINST_DEVICEINSTALL: UInt = 0x100000u

const val SPFILELOG_SYSTEMLOG: UInt = 0x1u

const val SPFILELOG_FORCENEW: UInt = 0x2u

const val SPFILELOG_QUERYONLY: UInt = 0x4u

const val SPFILELOG_OEMFILE: UInt = 0x1u

const val LogSevInformation: UInt = 0x0u

const val LogSevWarning: UInt = 0x1u

const val LogSevError: UInt = 0x2u

const val LogSevFatalError: UInt = 0x3u

const val LogSevMaximum: UInt = 0x4u

const val DIOD_INHERIT_CLASSDRVS: UInt = 0x2u

const val DIOD_CANCEL_REMOVE: UInt = 0x4u

const val DIODI_NO_ADD: UInt = 0x1u

const val SPRDI_FIND_DUPS: UInt = 0x1u

const val SPDIT_NODRIVER: UInt = 0x0u

const val DIBCI_NOINSTALLCLASS: UInt = 0x1u

const val DIBCI_NODISPLAYCLASS: UInt = 0x2u

const val DIOCR_INSTALLER: UInt = 0x1u

const val DIOCR_INTERFACE: UInt = 0x2u

const val DIREG_DEV: UInt = 0x1u

const val DIREG_DRV: UInt = 0x2u

const val DIREG_BOTH: UInt = 0x4u

const val DICLASSPROP_INSTALLER: UInt = 0x1u

const val DICLASSPROP_INTERFACE: UInt = 0x2u

const val SPCRP_UPPERFILTERS: UInt = 0x11u

const val SPCRP_LOWERFILTERS: UInt = 0x12u

const val SPCRP_SECURITY: UInt = 0x17u

const val SPCRP_SECURITY_SDS: UInt = 0x18u

const val SPCRP_DEVTYPE: UInt = 0x19u

const val SPCRP_EXCLUSIVE: UInt = 0x1au

const val SPCRP_CHARACTERISTICS: UInt = 0x1bu

const val SPCRP_MAXIMUM_PROPERTY: UInt = 0x1cu

const val DMI_MASK: UInt = 0x1u

const val DMI_BKCOLOR: UInt = 0x2u

const val DMI_USERECT: UInt = 0x4u

const val DIGCDP_FLAG_BASIC: UInt = 0x1u

const val DIGCDP_FLAG_ADVANCED: UInt = 0x2u

const val DIGCDP_FLAG_REMOTE_BASIC: UInt = 0x3u

const val DIGCDP_FLAG_REMOTE_ADVANCED: UInt = 0x4u

const val IDI_RESOURCEFIRST: UInt = 0x9fu

const val IDI_RESOURCE: UInt = 0x9fu

const val IDI_RESOURCELAST: UInt = 0xa1u

const val IDI_RESOURCEOVERLAYFIRST: UInt = 0xa1u

const val IDI_RESOURCEOVERLAYLAST: UInt = 0xa1u

const val IDI_CONFLICT: UInt = 0xa1u

const val IDI_CLASSICON_OVERLAYFIRST: UInt = 0x1f4u

const val IDI_CLASSICON_OVERLAYLAST: UInt = 0x1f6u

const val IDI_PROBLEM_OVL: UInt = 0x1f4u

const val IDI_DISABLED_OVL: UInt = 0x1f5u

const val IDI_FORCED_OVL: UInt = 0x1f6u

const val SPWPT_SELECTDEVICE: UInt = 0x1u

const val SPWP_USE_DEVINFO_DATA: UInt = 0x1u

const val SIGNERSCORE_UNKNOWN: UInt = 0xff000000u

const val SIGNERSCORE_W9X_SUSPECT: UInt = 0xc0000000u

const val SIGNERSCORE_UNSIGNED: UInt = 0x80000000u

const val SIGNERSCORE_AUTHENTICODE: UInt = 0xf000000u

const val SIGNERSCORE_WHQL: UInt = 0xd000005u

const val SIGNERSCORE_UNCLASSIFIED: UInt = 0xd000004u

const val SIGNERSCORE_INBOX: UInt = 0xd000003u

const val SIGNERSCORE_LOGO_STANDARD: UInt = 0xd000002u

const val SIGNERSCORE_LOGO_PREMIUM: UInt = 0xd000001u

const val SIGNERSCORE_MASK: UInt = 0xff000000u

const val SIGNERSCORE_SIGNED_MASK: UInt = 0xf0000000u

const val DICUSTOMDEVPROP_MERGE_MULTISZ: UInt = 0x1u

const val SCWMI_CLOBBER_SECURITY: UInt = 0x1u

const val MAX_DEVICE_ID_LEN: UInt = 0xc8u

const val MAX_DEVNODE_ID_LEN: UInt = 0xc8u

const val MAX_GUID_STRING_LEN: UInt = 0x27u

const val MAX_CLASS_NAME_LEN: UInt = 0x20u

const val MAX_PROFILE_LEN: UInt = 0x50u

const val MAX_CONFIG_VALUE: UInt = 0x270fu

const val MAX_INSTANCE_VALUE: UInt = 0x270fu

const val MAX_MEM_REGISTERS: UInt = 0x9u

const val MAX_IO_PORTS: UInt = 0x14u

const val MAX_IRQS: UInt = 0x7u

const val MAX_DMA_CHANNELS: UInt = 0x7u

const val DWORD_MAX: UInt = 0xffffffffu

const val CONFIGMG_VERSION: UInt = 0x400u

const val IO_ALIAS_10_BIT_DECODE: UInt = 0x4u

const val IO_ALIAS_12_BIT_DECODE: UInt = 0x10u

const val IO_ALIAS_16_BIT_DECODE: UInt = 0x0u

const val IO_ALIAS_POSITIVE_DECODE: UInt = 0xffu

const val IOA_Local: UInt = 0xffu

const val CM_RESDES_WIDTH_DEFAULT: UInt = 0x0u

const val CM_RESDES_WIDTH_32: UInt = 0x1u

const val CM_RESDES_WIDTH_64: UInt = 0x2u

const val CM_RESDES_WIDTH_BITS: UInt = 0x3u

const val PCD_MAX_MEMORY: UInt = 0x2u

const val PCD_MAX_IO: UInt = 0x2u

const val mPMF_AUDIO_ENABLE: UInt = 0x8u

const val CM_HWPI_NOT_DOCKABLE: UInt = 0x0u

const val CM_HWPI_UNDOCKED: UInt = 0x1u

const val CM_HWPI_DOCKED: UInt = 0x2u

const val CM_ADD_RANGE_ADDIFCONFLICT: UInt = 0x0u

const val CM_ADD_RANGE_DONOTADDIFCONFLICT: UInt = 0x1u

const val CM_ADD_RANGE_BITS: UInt = 0x1u

const val LOG_CONF_BITS: UInt = 0x7u

const val PRIORITY_EQUAL_FIRST: UInt = 0x8u

const val PRIORITY_EQUAL_LAST: UInt = 0x0u

const val PRIORITY_BIT: UInt = 0x8u

const val RegDisposition_OpenAlways: UInt = 0x0u

const val RegDisposition_OpenExisting: UInt = 0x1u

const val RegDisposition_Bits: UInt = 0x1u

const val CM_ADD_ID_HARDWARE: UInt = 0x0u

const val CM_ADD_ID_COMPATIBLE: UInt = 0x1u

const val CM_ADD_ID_BITS: UInt = 0x1u

const val CM_CREATE_DEVNODE_NORMAL: UInt = 0x0u

const val CM_CREATE_DEVNODE_NO_WAIT_INSTALL: UInt = 0x1u

const val CM_CREATE_DEVNODE_PHANTOM: UInt = 0x2u

const val CM_CREATE_DEVNODE_GENERATE_ID: UInt = 0x4u

const val CM_CREATE_DEVNODE_DO_NOT_INSTALL: UInt = 0x8u

const val CM_CREATE_DEVNODE_BITS: UInt = 0xfu

const val CM_CREATE_DEVINST_NORMAL: UInt = 0x0u

const val CM_CREATE_DEVINST_NO_WAIT_INSTALL: UInt = 0x1u

const val CM_CREATE_DEVINST_PHANTOM: UInt = 0x2u

const val CM_CREATE_DEVINST_GENERATE_ID: UInt = 0x4u

const val CM_CREATE_DEVINST_DO_NOT_INSTALL: UInt = 0x8u

const val CM_CREATE_DEVINST_BITS: UInt = 0xfu

const val CM_DELETE_CLASS_ONLY: UInt = 0x0u

const val CM_DELETE_CLASS_SUBKEYS: UInt = 0x1u

const val CM_DELETE_CLASS_INTERFACE: UInt = 0x2u

const val CM_DELETE_CLASS_BITS: UInt = 0x3u

const val CM_DETECT_NEW_PROFILE: UInt = 0x1u

const val CM_DETECT_CRASHED: UInt = 0x2u

const val CM_DETECT_HWPROF_FIRST_BOOT: UInt = 0x4u

const val CM_DETECT_RUN: UInt = 0x80000000u

const val CM_DETECT_BITS: UInt = 0x80000007u

const val CM_DISABLE_POLITE: UInt = 0x0u

const val CM_DISABLE_ABSOLUTE: UInt = 0x1u

const val CM_DISABLE_HARDWARE: UInt = 0x2u

const val CM_DISABLE_UI_NOT_OK: UInt = 0x4u

const val CM_DISABLE_PERSIST: UInt = 0x8u

const val CM_DISABLE_BITS: UInt = 0xfu

const val CM_GETIDLIST_FILTER_NONE: UInt = 0x0u

const val CM_GETIDLIST_FILTER_ENUMERATOR: UInt = 0x1u

const val CM_GETIDLIST_FILTER_SERVICE: UInt = 0x2u

const val CM_GETIDLIST_FILTER_EJECTRELATIONS: UInt = 0x4u

const val CM_GETIDLIST_FILTER_REMOVALRELATIONS: UInt = 0x8u

const val CM_GETIDLIST_FILTER_POWERRELATIONS: UInt = 0x10u

const val CM_GETIDLIST_FILTER_BUSRELATIONS: UInt = 0x20u

const val CM_GETIDLIST_DONOTGENERATE: UInt = 0x10000040u

const val CM_GETIDLIST_FILTER_BITS: UInt = 0x1000007fu

const val CM_GETIDLIST_FILTER_TRANSPORTRELATIONS: UInt = 0x80u

const val CM_GETIDLIST_FILTER_PRESENT: UInt = 0x100u

const val CM_GETIDLIST_FILTER_CLASS: UInt = 0x200u

const val CM_DRP_DEVICEDESC: UInt = 0x1u

const val CM_DRP_HARDWAREID: UInt = 0x2u

const val CM_DRP_COMPATIBLEIDS: UInt = 0x3u

const val CM_DRP_UNUSED0: UInt = 0x4u

const val CM_DRP_SERVICE: UInt = 0x5u

const val CM_DRP_UNUSED1: UInt = 0x6u

const val CM_DRP_UNUSED2: UInt = 0x7u

const val CM_DRP_CLASS: UInt = 0x8u

const val CM_DRP_CLASSGUID: UInt = 0x9u

const val CM_DRP_DRIVER: UInt = 0xau

const val CM_DRP_CONFIGFLAGS: UInt = 0xbu

const val CM_DRP_MFG: UInt = 0xcu

const val CM_DRP_FRIENDLYNAME: UInt = 0xdu

const val CM_DRP_LOCATION_INFORMATION: UInt = 0xeu

const val CM_DRP_PHYSICAL_DEVICE_OBJECT_NAME: UInt = 0xfu

const val CM_DRP_CAPABILITIES: UInt = 0x10u

const val CM_DRP_UI_NUMBER: UInt = 0x11u

const val CM_DRP_UPPERFILTERS: UInt = 0x12u

const val CM_CRP_UPPERFILTERS: UInt = 0x12u

const val CM_DRP_LOWERFILTERS: UInt = 0x13u

const val CM_CRP_LOWERFILTERS: UInt = 0x13u

const val CM_DRP_BUSTYPEGUID: UInt = 0x14u

const val CM_DRP_LEGACYBUSTYPE: UInt = 0x15u

const val CM_DRP_BUSNUMBER: UInt = 0x16u

const val CM_DRP_ENUMERATOR_NAME: UInt = 0x17u

const val CM_DRP_SECURITY: UInt = 0x18u

const val CM_CRP_SECURITY: UInt = 0x18u

const val CM_DRP_SECURITY_SDS: UInt = 0x19u

const val CM_CRP_SECURITY_SDS: UInt = 0x19u

const val CM_DRP_DEVTYPE: UInt = 0x1au

const val CM_CRP_DEVTYPE: UInt = 0x1au

const val CM_DRP_EXCLUSIVE: UInt = 0x1bu

const val CM_CRP_EXCLUSIVE: UInt = 0x1bu

const val CM_DRP_CHARACTERISTICS: UInt = 0x1cu

const val CM_CRP_CHARACTERISTICS: UInt = 0x1cu

const val CM_DRP_ADDRESS: UInt = 0x1du

const val CM_DRP_UI_NUMBER_DESC_FORMAT: UInt = 0x1eu

const val CM_DRP_DEVICE_POWER_DATA: UInt = 0x1fu

const val CM_DRP_REMOVAL_POLICY: UInt = 0x20u

const val CM_DRP_REMOVAL_POLICY_HW_DEFAULT: UInt = 0x21u

const val CM_DRP_REMOVAL_POLICY_OVERRIDE: UInt = 0x22u

const val CM_DRP_INSTALL_STATE: UInt = 0x23u

const val CM_DRP_LOCATION_PATHS: UInt = 0x24u

const val CM_DRP_BASE_CONTAINERID: UInt = 0x25u

const val CM_DRP_MIN: UInt = 0x1u

const val CM_CRP_MIN: UInt = 0x1u

const val CM_DRP_MAX: UInt = 0x25u

const val CM_CRP_MAX: UInt = 0x25u

const val CM_OPEN_CLASS_KEY_INSTALLER: UInt = 0x0u

const val CM_OPEN_CLASS_KEY_INTERFACE: UInt = 0x1u

const val CM_OPEN_CLASS_KEY_BITS: UInt = 0x1u

const val CM_REMOVE_UI_OK: UInt = 0x0u

const val CM_REMOVE_UI_NOT_OK: UInt = 0x1u

const val CM_REMOVE_NO_RESTART: UInt = 0x2u

const val CM_REMOVE_DISABLE: UInt = 0x4u

const val CM_REMOVE_BITS: UInt = 0x7u

const val CM_QUERY_REMOVE_UI_OK: UInt = 0x0u

const val CM_QUERY_REMOVE_UI_NOT_OK: UInt = 0x1u

const val CM_REGISTER_DEVICE_DRIVER_STATIC: UInt = 0x0u

const val CM_REGISTER_DEVICE_DRIVER_DISABLEABLE: UInt = 0x1u

const val CM_REGISTER_DEVICE_DRIVER_REMOVABLE: UInt = 0x2u

const val CM_REGISTER_DEVICE_DRIVER_BITS: UInt = 0x3u

const val CM_REGISTRY_HARDWARE: UInt = 0x0u

const val CM_REGISTRY_SOFTWARE: UInt = 0x1u

const val CM_REGISTRY_USER: UInt = 0x100u

const val CM_REGISTRY_CONFIG: UInt = 0x200u

const val CM_REGISTRY_BITS: UInt = 0x301u

const val CM_SET_DEVNODE_PROBLEM_NORMAL: UInt = 0x0u

const val CM_SET_DEVNODE_PROBLEM_OVERRIDE: UInt = 0x1u

const val CM_SET_DEVNODE_PROBLEM_BITS: UInt = 0x1u

const val CM_SET_DEVINST_PROBLEM_NORMAL: UInt = 0x0u

const val CM_SET_DEVINST_PROBLEM_OVERRIDE: UInt = 0x1u

const val CM_SET_DEVINST_PROBLEM_BITS: UInt = 0x1u

const val CM_SET_HW_PROF_FLAGS_UI_NOT_OK: UInt = 0x1u

const val CM_SET_HW_PROF_FLAGS_BITS: UInt = 0x1u

const val CM_SETUP_DEVNODE_READY: UInt = 0x0u

const val CM_SETUP_DEVINST_READY: UInt = 0x0u

const val CM_SETUP_DOWNLOAD: UInt = 0x1u

const val CM_SETUP_WRITE_LOG_CONFS: UInt = 0x2u

const val CM_SETUP_PROP_CHANGE: UInt = 0x3u

const val CM_SETUP_DEVNODE_RESET: UInt = 0x4u

const val CM_SETUP_DEVINST_RESET: UInt = 0x4u

const val CM_SETUP_DEVNODE_CONFIG: UInt = 0x5u

const val CM_SETUP_DEVINST_CONFIG: UInt = 0x5u

const val CM_SETUP_DEVNODE_CONFIG_CLASS: UInt = 0x6u

const val CM_SETUP_DEVINST_CONFIG_CLASS: UInt = 0x6u

const val CM_SETUP_DEVNODE_CONFIG_EXTENSIONS: UInt = 0x7u

const val CM_SETUP_DEVINST_CONFIG_EXTENSIONS: UInt = 0x7u

const val CM_SETUP_DEVNODE_CONFIG_RESET: UInt = 0x8u

const val CM_SETUP_DEVINST_CONFIG_RESET: UInt = 0x8u

const val CM_SETUP_BITS: UInt = 0xfu

const val CM_QUERY_ARBITRATOR_RAW: UInt = 0x0u

const val CM_QUERY_ARBITRATOR_TRANSLATED: UInt = 0x1u

const val CM_QUERY_ARBITRATOR_BITS: UInt = 0x1u

const val CM_CUSTOMDEVPROP_MERGE_MULTISZ: UInt = 0x1u

const val CM_CUSTOMDEVPROP_BITS: UInt = 0x1u

const val CM_NAME_ATTRIBUTE_NAME_RETRIEVED_FROM_DEVICE: UInt = 0x1u

const val CM_NAME_ATTRIBUTE_USER_ASSIGNED_NAME: UInt = 0x2u

const val CM_CLASS_PROPERTY_INSTALLER: UInt = 0x0u

const val CM_CLASS_PROPERTY_INTERFACE: UInt = 0x1u

const val CM_CLASS_PROPERTY_BITS: UInt = 0x1u

const val CM_NOTIFY_FILTER_FLAG_ALL_INTERFACE_CLASSES: UInt = 0x1u

const val CM_NOTIFY_FILTER_FLAG_ALL_DEVICE_INSTANCES: UInt = 0x2u

const val CM_GLOBAL_STATE_CAN_DO_UI: UInt = 0x1u

const val CM_GLOBAL_STATE_ON_BIG_STACK: UInt = 0x2u

const val CM_GLOBAL_STATE_SERVICES_AVAILABLE: UInt = 0x4u

const val CM_GLOBAL_STATE_SHUTTING_DOWN: UInt = 0x8u

const val CM_GLOBAL_STATE_DETECTION_PENDING: UInt = 0x10u

const val CM_GLOBAL_STATE_REBOOT_REQUIRED: UInt = 0x20u

const val MAX_KEY_LEN: UInt = 0x64u

const val SZ_KEY_OPTIONDESC: String = "OptionDesc"

const val SZ_KEY_LDIDOEM: String = "LdidOEM"

const val SZ_KEY_SRCDISKFILES: String = "SourceDisksFiles"

const val SZ_KEY_SRCDISKNAMES: String = "SourceDisksNames"

const val SZ_KEY_STRINGS: String = "Strings"

const val SZ_KEY_DESTDIRS: String = "DestinationDirs"

const val SZ_KEY_LAYOUT_FILE: String = "LayoutFile"

const val SZ_KEY_DEFDESTDIR: String = "DefaultDestDir"

const val SZ_KEY_LFN_SECTION: String = "VarLDID.LFN"

const val SZ_KEY_SFN_SECTION: String = "VarLDID.SFN"

const val SZ_KEY_UPDATEINIS: String = "UpdateInis"

const val SZ_KEY_UPDATEINIFIELDS: String = "UpdateIniFields"

const val SZ_KEY_INI2REG: String = "Ini2Reg"

const val SZ_KEY_COPYFILES: String = "CopyFiles"

const val SZ_KEY_RENFILES: String = "RenFiles"

const val SZ_KEY_DELFILES: String = "DelFiles"

const val SZ_KEY_ADDREG: String = "AddReg"

const val SZ_KEY_ADDREGNOCLOBBER: String = "AddRegNoClobber"

const val SZ_KEY_DELREG: String = "DelReg"

const val SZ_KEY_BITREG: String = "BitReg"

const val SZ_KEY_COPYINF: String = "CopyINF"

const val SZ_KEY_LOGCONFIG: String = "LogConfig"

const val SZ_KEY_ADDSERVICE: String = "AddService"

const val SZ_KEY_DELSERVICE: String = "DelService"

const val SZ_KEY_ADDTRIGGER: String = "AddTrigger"

const val SZ_KEY_FAILUREACTIONS: String = "FailureActions"

const val SZ_KEY_ADDINTERFACE: String = "AddInterface"

const val SZ_KEY_ADDIME: String = "AddIme"

const val SZ_KEY_DELIME: String = "DelIme"

const val SZ_KEY_REGSVR: String = "RegisterDlls"

const val SZ_KEY_UNREGSVR: String = "UnregisterDlls"

const val SZ_KEY_PROFILEITEMS: String = "ProfileItems"

const val SZ_KEY_MODULES: String = "Modules"

const val SZ_KEY_DEFAULTOPTION: String = "DefaultOption"

const val SZ_KEY_LISTOPTIONS: String = "ListOptions"

const val SZ_KEY_CLEANONLY: String = "CleanOnly"

const val SZ_KEY_UPGRADEONLY: String = "UpgradeOnly"

const val SZ_KEY_EXCLUDEID: String = "ExcludeId"

const val SZ_KEY_ADDPOWERSETTING: String = "AddPowerSetting"

const val SZ_KEY_ADDPROP: String = "AddProperty"

const val SZ_KEY_DELPROP: String = "DelProperty"

const val SZ_KEY_FEATURESCORE: String = "FeatureScore"

const val SZ_KEY_ADDEVENTPROVIDER: String = "AddEventProvider"

const val SZ_KEY_ADDCOMSERVER: String = "AddComServer"

const val SZ_KEY_ADDCOMCLASS: String = "AddComClass"

const val SZ_KEY_ADDCHANNEL: String = "AddChannel"

const val SZ_KEY_IMPORTCHANNEL: String = "ImportChannel"

const val SZ_KEY_ADDAUTOLOGGER: String = "AddAutoLogger"

const val SZ_KEY_UPDATEAUTOLOGGER: String = "UpdateAutoLogger"

const val SZ_KEY_ADDAUTOLOGGERPROVIDER: String = "AddAutoLoggerProvider"

const val SZ_KEY_ADDFILTER: String = "AddFilter"

const val SZ_KEY_FILTERLEVEL: String = "FilterLevel"

const val SZ_KEY_FILTERPOSITION: String = "FilterPosition"

const val SZ_KEY_ADDCOMPONENT: String = "AddComponent"

const val SZ_KEY_PHASE1: String = "Phase1"

const val SZ_KEY_HARDWARE: String = "Hardware"

const val INFSTR_KEY_CONFIGPRIORITY: String = "ConfigPriority"

const val MAX_PRIORITYSTR_LEN: UInt = 0x10u

const val INFSTR_CFGPRI_HARDWIRED: String = "HARDWIRED"

const val INFSTR_CFGPRI_DESIRED: String = "DESIRED"

const val INFSTR_CFGPRI_NORMAL: String = "NORMAL"

const val INFSTR_CFGPRI_SUBOPTIMAL: String = "SUBOPTIMAL"

const val INFSTR_CFGPRI_DISABLED: String = "DISABLED"

const val INFSTR_CFGPRI_RESTART: String = "RESTART"

const val INFSTR_CFGPRI_REBOOT: String = "REBOOT"

const val INFSTR_CFGPRI_POWEROFF: String = "POWEROFF"

const val INFSTR_CFGPRI_HARDRECONFIG: String = "HARDRECONFIG"

const val INFSTR_CFGPRI_FORCECONFIG: String = "FORCECONFIG"

const val INFSTR_CFGTYPE_BASIC: String = "BASIC"

const val INFSTR_CFGTYPE_FORCED: String = "FORCED"

const val INFSTR_CFGTYPE_OVERRIDE: String = "OVERRIDE"

const val INFSTR_KEY_MEMCONFIG: String = "MemConfig"

const val INFSTR_KEY_MEMLARGECONFIG: String = "MemLargeConfig"

const val INFSTR_KEY_IOCONFIG: String = "IOConfig"

const val INFSTR_KEY_IRQCONFIG: String = "IRQConfig"

const val INFSTR_KEY_DMACONFIG: String = "DMAConfig"

const val INFSTR_KEY_PCCARDCONFIG: String = "PcCardConfig"

const val INFSTR_KEY_MFCARDCONFIG: String = "MfCardConfig"

const val INFSTR_SECT_CLASS_INSTALL: String = "ClassInstall"

const val INFSTR_SECT_CLASS_INSTALL_32: String = "ClassInstall32"

const val INFSTR_SECT_DEFAULT_INSTALL: String = "DefaultInstall"

const val INFSTR_SECT_DEFAULT_UNINSTALL: String = "DefaultUninstall"

const val INFSTR_SECT_INTERFACE_INSTALL_32: String = "InterfaceInstall32"

const val INFSTR_SECT_VERSION: String = "Version"

const val INFSTR_KEY_PROVIDER: String = "Provider"

const val INFSTR_KEY_SIGNATURE: String = "Signature"

const val INFSTR_KEY_DRIVERSET: String = "DriverSet"

const val MAX_INF_FLAG: UInt = 0x14u

const val INFSTR_KEY_HARDWARE_CLASS: String = "Class"

const val INFSTR_KEY_HARDWARE_CLASSGUID: String = "ClassGUID"

const val INFSTR_KEY_NOSETUPINF: String = "NoSetupInf"

const val INFSTR_KEY_FROMINET: String = "FromINet"

const val INFSTR_KEY_CATALOGFILE: String = "CatalogFile"

const val INFSTR_KEY_PNPLOCKDOWN: String = "PnpLockDown"

const val INFSTR_KEY_EXTENSIONID: String = "ExtensionId"

const val INFSTR_SECT_MFG: String = "Manufacturer"

const val INFSTR_SECT_TARGETCOMPUTERS: String = "TargetComputers"

const val INFSTR_SECT_EXTENSIONCONTRACTS: String = "ExtensionContracts"

const val INFSTR_KEY_CLASS: String = "Class"

const val INFSTR_KEY_CLASSGUID: String = "ClassGUID"

const val INFSTR_RESTART: String = "Restart"

const val INFSTR_REBOOT: String = "Reboot"

const val INFSTR_KEY_DISPLAYNAME: String = "DisplayName"

const val INFSTR_KEY_SERVICETYPE: String = "ServiceType"

const val INFSTR_KEY_STARTTYPE: String = "StartType"

const val INFSTR_KEY_ERRORCONTROL: String = "ErrorControl"

const val INFSTR_KEY_SERVICEBINARY: String = "ServiceBinary"

const val INFSTR_KEY_LOADORDERGROUP: String = "LoadOrderGroup"

const val INFSTR_KEY_DEPENDENCIES: String = "Dependencies"

const val INFSTR_KEY_REQUIREDPRIVILEGES: String = "RequiredPrivileges"

const val INFSTR_KEY_STARTNAME: String = "StartName"

const val INFSTR_KEY_SECURITY: String = "Security"

const val INFSTR_KEY_DESCRIPTION: String = "Description"

const val INFSTR_KEY_SERVICESIDTYPE: String = "ServiceSidType"

const val INFSTR_KEY_DELAYEDAUTOSTART: String = "DelayedAutoStart"

const val INFSTR_KEY_BOOTFLAGS: String = "BootFlags"

const val INFSTR_KEY_TRIGGER_TYPE: String = "TriggerType"

const val INFSTR_KEY_ACTION: String = "Action"

const val INFSTR_KEY_SUB_TYPE: String = "SubType"

const val INFSTR_KEY_DATA_ITEM: String = "DataItem"

const val INFSTR_KEY_RESET_PERIOD: String = "ResetPeriod"

const val INFSTR_KEY_NON_CRASH_FAILURES: String = "NonCrashFailures"

const val INFSTR_KEY_FAILURE_ACTION: String = "Action"

const val INFSTR_KEY_PROVIDER_NAME: String = "ProviderName"

const val INFSTR_KEY_RESOURCE_FILE: String = "ResourceFile"

const val INFSTR_KEY_MESSAGE_FILE: String = "MessageFile"

const val INFSTR_KEY_PARAMETER_FILE: String = "ParameterFile"

const val INFSTR_KEY_COM_SERVER_TYPE: String = "ServerType"

const val INFSTR_KEY_COM_SERVER_BINARY: String = "ServerBinary"

const val INFSTR_KEY_COM_SERVER_BINARY_WOW64: String = "ServerBinaryWow64"

const val INFSTR_KEY_COM_SERVER_ADD_COM_CLASS: String = "AddComClass"

const val INFSTR_KEY_COM_CLASS_THREADING_MODEL: String = "ThreadingModel"

const val INFSTR_KEY_COM_CLASS_DESCRIPTION: String = "Description"

const val INFSTR_KEY_COMPONENTIDS: String = "ComponentIds"

const val INFSTR_KEY_CHANNEL_ACCESS: String = "Access"

const val INFSTR_KEY_CHANNEL_ISOLATION: String = "Isolation"

const val INFSTR_KEY_CHANNEL_ENABLED: String = "Enabled"

const val INFSTR_KEY_CHANNEL_VALUE: String = "Value"

const val INFSTR_KEY_LOGGING_MAXSIZE: String = "LoggingMaxSize"

const val INFSTR_KEY_LOGGING_RETENTION: String = "LoggingRetention"

const val INFSTR_KEY_LOGGING_AUTOBACKUP: String = "LoggingAutoBackup"

const val INFSTR_KEY_START: String = "Start"

const val INFSTR_KEY_BUFFER_SIZE: String = "BufferSize"

const val INFSTR_KEY_CLOCK_TYPE: String = "ClockType"

const val INFSTR_KEY_DISABLE_REALTIME_PERSISTENCE: String = "DisableRealtimePersistence"

const val INFSTR_KEY_FILE_NAME: String = "FileName"

const val INFSTR_KEY_FILE_MAX: String = "FileMax"

const val INFSTR_KEY_FLUSH_TIMER: String = "FlushTimer"

const val INFSTR_KEY_LOG_FILE_MODE: String = "LogFileMode"

const val INFSTR_KEY_MAX_FILE_SIZE: String = "MaxFileSize"

const val INFSTR_KEY_MAXIMUM_BUFFERS: String = "MaximumBuffers"

const val INFSTR_KEY_MINIMUM_BUFFERS: String = "MinimumBuffers"

const val INFSTR_KEY_ENABLED: String = "Enabled"

const val INFSTR_KEY_ENABLE_FLAGS: String = "EnableFlags"

const val INFSTR_KEY_ENABLE_LEVEL: String = "EnableLevel"

const val INFSTR_KEY_ENABLE_PROPERTY: String = "EnableProperty"

const val INFSTR_KEY_MATCH_ANY_KEYWORD: String = "MatchAnyKeyword"

const val INFSTR_KEY_MATCH_ALL_KEYWORD: String = "MatchAllKeyword"

const val INFSTR_SECT_DETMODULES: String = "Det.Modules"

const val INFSTR_SECT_DETCLASSINFO: String = "Det.ClassInfo"

const val INFSTR_SECT_MANUALDEV: String = "Det.ManualDev"

const val INFSTR_SECT_AVOIDCFGSYSDEV: String = "Det.AvoidCfgSysDev"

const val INFSTR_SECT_REGCFGSYSDEV: String = "Det.RegCfgSysDev"

const val INFSTR_SECT_DEVINFS: String = "Det.DevINFs"

const val INFSTR_SECT_AVOIDINIDEV: String = "Det.AvoidIniDev"

const val INFSTR_SECT_AVOIDENVDEV: String = "Det.AvoidEnvDev"

const val INFSTR_SECT_REGINIDEV: String = "Det.RegIniDev"

const val INFSTR_SECT_REGENVDEV: String = "Det.RegEnvDev"

const val INFSTR_SECT_HPOMNIBOOK: String = "Det.HPOmnibook"

const val INFSTR_SECT_FORCEHWVERIFY: String = "Det.ForceHWVerify"

const val INFSTR_SECT_DETOPTIONS: String = "Det.Options"

const val INFSTR_SECT_BADPNPBIOS: String = "BadPnpBios"

const val INFSTR_SECT_GOODACPIBIOS: String = "GoodACPIBios"

const val INFSTR_SECT_BADACPIBIOS: String = "BadACPIBios"

const val INFSTR_SECT_BADROUTINGTABLEBIOS: String = "BadPCIIRQRoutingTableBios"

const val INFSTR_SECT_BADPMCALLBIOS: String = "BadProtectedModeCallBios"

const val INFSTR_SECT_BADRMCALLBIOS: String = "BadRealModeCallBios"

const val INFSTR_SECT_MACHINEIDBIOS: String = "MachineIDBios"

const val INFSTR_SECT_BADDISKBIOS: String = "BadDiskBios"

const val INFSTR_SECT_BADDSBIOS: String = "BadDSBios"

const val INFSTR_KEY_DETPARAMS: String = "Params"

const val INFSTR_KEY_SKIPLIST: String = "SkipList"

const val INFSTR_KEY_DETECTLIST: String = "DetectList"

const val INFSTR_KEY_EXCLUDERES: String = "ExcludeRes"

const val INFSTR_SUBKEY_LOGCONFIG: String = "LogConfig"

const val INFSTR_SUBKEY_DET: String = "Det"

const val INFSTR_SUBKEY_FACTDEF: String = "FactDef"

const val INFSTR_SUBKEY_POSSIBLEDUPS: String = "PosDup"

const val INFSTR_SUBKEY_NORESOURCEDUPS: String = "NoResDup"

const val INFSTR_SUBKEY_HW: String = "Hw"

const val INFSTR_SUBKEY_CTL: String = "CTL"

const val INFSTR_SUBKEY_SERVICES: String = "Services"

const val INFSTR_SUBKEY_SOFTWARE: String = "Software"

const val INFSTR_SUBKEY_INTERFACES: String = "Interfaces"

const val INFSTR_SUBKEY_COINSTALLERS: String = "CoInstallers"

const val INFSTR_SUBKEY_LOGCONFIGOVERRIDE: String = "LogConfigOverride"

const val INFSTR_SUBKEY_WMI: String = "WMI"

const val INFSTR_SUBKEY_EVENTS: String = "Events"

const val INFSTR_SUBKEY_COM: String = "COM"

const val INFSTR_SUBKEY_FILTERS: String = "Filters"

const val INFSTR_SUBKEY_COMPONENTS: String = "Components"

const val INFSTR_CONTROLFLAGS_SECTION: String = "ControlFlags"

const val INFSTR_KEY_COPYFILESONLY: String = "CopyFilesOnly"

const val INFSTR_KEY_EXCLUDEFROMSELECT: String = "ExcludeFromSelect"

const val INFSTR_KEY_ALWAYSEXCLUDEFROMSELECT: String = "AlwaysExcludeFromSelect"

const val INFSTR_KEY_INTERACTIVEINSTALL: String = "InteractiveInstall"

const val INFSTR_KEY_REQUESTADDITIONALSOFTWARE: String = "RequestAdditionalSoftware"

const val INFSTR_PLATFORM_WIN: String = "Win"

const val INFSTR_PLATFORM_NT: String = "NT"

const val INFSTR_PLATFORM_NTX86: String = "NTx86"

const val INFSTR_PLATFORM_NTMIPS: String = "NTMIPS"

const val INFSTR_PLATFORM_NTALPHA: String = "NTAlpha"

const val INFSTR_PLATFORM_NTPPC: String = "NTPPC"

const val INFSTR_PLATFORM_NTIA64: String = "NTIA64"

const val INFSTR_PLATFORM_NTAXP64: String = "NTAXP64"

const val INFSTR_PLATFORM_NTAMD64: String = "NTAMD64"

const val INFSTR_PLATFORM_NTARM: String = "NTARM"

const val INFSTR_PLATFORM_NTARM64: String = "NTARM64"

const val MAX_INFSTR_STRKEY_LEN: UInt = 0x20u

const val INFSTR_STRKEY_DRVDESC: String = "DriverDesc"

const val INFSTR_DRIVERSELECT_SECTION: String = "DriverSelect"

const val INFSTR_DRIVERSELECT_FUNCTIONS: String = "DriverSelectFunctions"

const val INFSTR_DRIVERVERSION_SECTION: String = "DriverVer"

const val INFSTR_SOFTWAREVERSION_SECTION: String = "SoftwareVersion"

const val INFSTR_SECT_CFGSYS: String = "ConfigSysDrivers"

const val INFSTR_SECT_AUTOEXECBAT: String = "AutoexecBatDrivers"

const val INFSTR_SECT_SYSINI: String = "SystemIniDrivers"

const val INFSTR_SECT_SYSINIDRV: String = "SystemIniDriversLine"

const val INFSTR_SECT_WININIRUN: String = "WinIniRunLine"

const val INFSTR_KEY_PATH: String = "Path"

const val INFSTR_KEY_NAME: String = "Name"

const val INFSTR_KEY_IO: String = "IO"

const val INFSTR_KEY_MEM: String = "Mem"

const val INFSTR_KEY_IRQ: String = "IRQ"

const val INFSTR_KEY_DMA: String = "DMA"

const val INFSTR_BUS_ISA: String = "BUS_ISA"

const val INFSTR_BUS_EISA: String = "BUS_EISA"

const val INFSTR_BUS_MCA: String = "BUS_MCA"

const val INFSTR_BUS_ALL: String = "BUS_ALL"

const val INFSTR_RISK_NONE: String = "RISK_NONE"

const val INFSTR_RISK_VERYLOW: String = "RISK_VERYLOW"

const val INFSTR_RISK_BIOSROMRD: String = "RISK_BIOSROMRD"

const val INFSTR_RISK_QUERYDRV: String = "RISK_QUERYDRV"

const val INFSTR_RISK_SWINT: String = "RISK_SWINT"

const val INFSTR_RISK_LOW: String = "RISK_LOW"

const val INFSTR_RISK_DELICATE: String = "RISK_DELICATE"

const val INFSTR_RISK_MEMRD: String = "RISK_MEMRD"

const val INFSTR_RISK_IORD: String = "RISK_IORD"

const val INFSTR_RISK_MEMWR: String = "RISK_MEMWR"

const val INFSTR_RISK_IOWR: String = "RISK_IOWR"

const val INFSTR_RISK_UNRELIABLE: String = "RISK_UNRELIABLE"

const val INFSTR_RISK_VERYHIGH: String = "RISK_VERYHIGH"

const val INFSTR_CLASS_SAFEEXCL: String = "SAFE_EXCL"

const val INFSTR_SECT_DISPLAY_CLEANUP: String = "DisplayCleanup"

val GUID_HWPROFILE_QUERY_CHANGE: CValue<GUID> get() = guidOf(0xcb3a4001u, 0x46f0u, 0x11d0u, 0xb08f00609713053fuL)

val GUID_HWPROFILE_CHANGE_CANCELLED: CValue<GUID> get() = guidOf(0xcb3a4002u, 0x46f0u, 0x11d0u, 0xb08f00609713053fuL)

val GUID_HWPROFILE_CHANGE_COMPLETE: CValue<GUID> get() = guidOf(0xcb3a4003u, 0x46f0u, 0x11d0u, 0xb08f00609713053fuL)

val GUID_DEVICE_INTERFACE_ARRIVAL: CValue<GUID> get() = guidOf(0xcb3a4004u, 0x46f0u, 0x11d0u, 0xb08f00609713053fuL)

val GUID_DEVICE_INTERFACE_REMOVAL: CValue<GUID> get() = guidOf(0xcb3a4005u, 0x46f0u, 0x11d0u, 0xb08f00609713053fuL)

val GUID_TARGET_DEVICE_QUERY_REMOVE: CValue<GUID> get() = guidOf(0xcb3a4006u, 0x46f0u, 0x11d0u, 0xb08f00609713053fuL)

val GUID_TARGET_DEVICE_REMOVE_CANCELLED: CValue<GUID> get() = guidOf(0xcb3a4007u, 0x46f0u, 0x11d0u, 0xb08f00609713053fuL)

val GUID_TARGET_DEVICE_REMOVE_COMPLETE: CValue<GUID> get() = guidOf(0xcb3a4008u, 0x46f0u, 0x11d0u, 0xb08f00609713053fuL)

val GUID_PNP_CUSTOM_NOTIFICATION: CValue<GUID> get() = guidOf(0xaca73f8eu, 0x8d23u, 0x11d1u, 0xac7d0000f87571d0uL)

val GUID_PNP_POWER_NOTIFICATION: CValue<GUID> get() = guidOf(0xc2cf0660u, 0xeb7au, 0x11d1u, 0xbd7f0000f87571d0uL)

val GUID_PNP_POWER_SETTING_CHANGE: CValue<GUID> get() = guidOf(0x29c69b3eu, 0xc79au, 0x43bfu, 0xbbdea932fa1bea7euL)

val GUID_TARGET_DEVICE_TRANSPORT_RELATIONS_CHANGED: CValue<GUID> get() = guidOf(0xfcf528f6u, 0xa82fu, 0x47b1u, 0xad3a8050594cad28uL)

val GUID_KERNEL_SOFT_RESTART_PREPARE: CValue<GUID> get() = guidOf(0xde373defu, 0xa85cu, 0x4f76u, 0x8cbff96bea8bd10fuL)

val GUID_KERNEL_SOFT_RESTART_CANCEL: CValue<GUID> get() = guidOf(0x31d737e7u, 0x8c0bu, 0x468au, 0x956e9f433ec358fbuL)

val GUID_RECOVERY_PCI_PREPARE_SHUTDOWN: CValue<GUID> get() = guidOf(0x90d889deu, 0x8704u, 0x44cfu, 0x8115ed8528d2b2dauL)

val GUID_RECOVERY_NVMED_PREPARE_SHUTDOWN: CValue<GUID> get() = guidOf(0x4b9770eau, 0xbde7u, 0x400bu, 0xa9b94f684f54cc2auL)

val GUID_KERNEL_SOFT_RESTART_FINALIZE: CValue<GUID> get() = guidOf(0x20e91abdu, 0x350au, 0x4d4fu, 0x857799c81507473auL)

val GUID_KERNEL_SOFT_RESTART_PRE_COMPLETE: CValue<GUID> get() = guidOf(0xaf855082u, 0x530bu, 0x4a85u, 0xb5a6120b63089451uL)

val GUID_CXL_INTERFACE: CValue<GUID> get() = guidOf(0x2e09f4eau, 0xf674u, 0x4716u, 0x8c8e45887658065fuL)

val GUID_BUS_INTERFACE_STANDARD: CValue<GUID> get() = guidOf(0x496b8280u, 0x6f25u, 0x11d0u, 0xbeaf08002be2092fuL)

val GUID_PCI_BUS_INTERFACE_STANDARD: CValue<GUID> get() = guidOf(0x496b8281u, 0x6f25u, 0x11d0u, 0xbeaf08002be2092fuL)

val GUID_PCI_BUS_INTERFACE_STANDARD2: CValue<GUID> get() = guidOf(0xde94e966u, 0xfdffu, 0x4c9cu, 0x99986747b150e74cuL)

val GUID_ARBITER_INTERFACE_STANDARD: CValue<GUID> get() = guidOf(0xe644f185u, 0x8c0eu, 0x11d0u, 0xbecf08002be2092fuL)

val GUID_TRANSLATOR_INTERFACE_STANDARD: CValue<GUID> get() = guidOf(0x6c154a92u, 0xaacfu, 0x11d0u, 0x8d2a00a0c906b244uL)

val GUID_ACPI_INTERFACE_STANDARD: CValue<GUID> get() = guidOf(0xb091a08au, 0xba97u, 0x11d0u, 0xbd1400aa00b7b32auL)

val GUID_INT_ROUTE_INTERFACE_STANDARD: CValue<GUID> get() = guidOf(0x70941bf4u, 0x73u, 0x11d1u, 0xa09e00c04fc340b1uL)

val GUID_PCMCIA_BUS_INTERFACE_STANDARD: CValue<GUID> get() = guidOf(0x76173af0u, 0xc504u, 0x11d1u, 0x947f00c04fb960eeuL)

val GUID_ACPI_REGS_INTERFACE_STANDARD: CValue<GUID> get() = guidOf(0x6141966u, 0x7245u, 0x6369u, 0x462e4e656c736f6euL)

val GUID_LEGACY_DEVICE_DETECTION_STANDARD: CValue<GUID> get() = guidOf(0x50feb0deu, 0x596au, 0x11d2u, 0xa5b80000f81a4619uL)

val GUID_PCI_DEVICE_PRESENT_INTERFACE: CValue<GUID> get() = guidOf(0xd1b82c26u, 0xbf49u, 0x45efu, 0xb21671cbd7889b57uL)

val GUID_MF_ENUMERATION_INTERFACE: CValue<GUID> get() = guidOf(0xaeb895f0u, 0x5586u, 0x11d1u, 0x8d8400a0c906b244uL)

val GUID_REENUMERATE_SELF_INTERFACE_STANDARD: CValue<GUID> get() = guidOf(0x2aeb0243u, 0x6a6eu, 0x486bu, 0x82fcd815f6b97006uL)

val GUID_AGP_TARGET_BUS_INTERFACE_STANDARD: CValue<GUID> get() = guidOf(0xb15cfce8u, 0x6d1u, 0x4d37u, 0x9d4cbedde0c2a6ffuL)

val GUID_ACPI_CMOS_INTERFACE_STANDARD: CValue<GUID> get() = guidOf(0x3a8d0384u, 0x6505u, 0x40cau, 0xbc3956c15f8c5feduL)

val GUID_ACPI_PORT_RANGES_INTERFACE_STANDARD: CValue<GUID> get() = guidOf(0xf14f609bu, 0xcbbdu, 0x4957u, 0xa674bc00213f1c97uL)

val GUID_ACPI_INTERFACE_STANDARD2: CValue<GUID> get() = guidOf(0xe8695f63u, 0x1831u, 0x4870u, 0xa8cf9c2f03f9dcb5uL)

val GUID_PNP_LOCATION_INTERFACE: CValue<GUID> get() = guidOf(0x70211b0eu, 0xafbu, 0x47dbu, 0xafc1410bf842497auL)

val GUID_PCI_EXPRESS_LINK_QUIESCENT_INTERFACE: CValue<GUID> get() = guidOf(0x146cd41cu, 0xdae3u, 0x4437u, 0x8aff2af3f038099buL)

val GUID_PCI_EXPRESS_ROOT_PORT_INTERFACE: CValue<GUID> get() = guidOf(0x83a7734au, 0x84c7u, 0x4161u, 0x9a986000ed0c4a33uL)

val GUID_MSIX_TABLE_CONFIG_INTERFACE: CValue<GUID> get() = guidOf(0x1a6a460bu, 0x194fu, 0x455du, 0xb34bb84c5b05712buL)

val GUID_D3COLD_SUPPORT_INTERFACE: CValue<GUID> get() = guidOf(0xb38290e5u, 0x3cd0u, 0x4f9du, 0x9937f5fe2b44d47auL)

val GUID_PROCESSOR_PCC_INTERFACE_STANDARD: CValue<GUID> get() = guidOf(0x37b17e9au, 0xc21cu, 0x4296u, 0x972d11c4b32b28f0uL)

val GUID_PCI_VIRTUALIZATION_INTERFACE: CValue<GUID> get() = guidOf(0x64897b47u, 0x3a4au, 0x4d75u, 0xbc7489dd6c078293uL)

val GUID_PCC_INTERFACE_STANDARD: CValue<GUID> get() = guidOf(0x3ee8ba63u, 0xf59u, 0x4a24u, 0x8a4535808bdd1249uL)

val GUID_PCC_INTERFACE_INTERNAL: CValue<GUID> get() = guidOf(0x7cce62ceu, 0xc189u, 0x4814u, 0xa6a712112089e938uL)

val GUID_THERMAL_COOLING_INTERFACE: CValue<GUID> get() = guidOf(0xecbe47a8u, 0xc498u, 0x4bb9u, 0xbd70e867e0940d22uL)

val GUID_PCI_LINK_CONFIG_INTERFACE: CValue<GUID> get() = guidOf(0x67593984u, 0x7cc0u, 0x4760u, 0x8d01cbffd2d080f7uL)

val GUID_POWER_LIMIT_INTERFACE: CValue<GUID> get() = guidOf(0x3b96f4f2u, 0xce49u, 0x44d1u, 0x91f8652b8121e93auL)

val GUID_DMA_CACHE_COHERENCY_INTERFACE: CValue<GUID> get() = guidOf(0xb520f7fau, 0x8a5au, 0x4e40u, 0xa3f66be1e162d935uL)

val GUID_DEVICE_RESET_INTERFACE_STANDARD: CValue<GUID> get() = guidOf(0x649fdf26u, 0x3bc0u, 0x4813u, 0xad247e0c1eda3fa3uL)

val GUID_IOMMU_BUS_INTERFACE: CValue<GUID> get() = guidOf(0x1efee0b2u, 0xd278u, 0x4ae4u, 0xbddc1b34dd648043uL)

val GUID_PCI_SECURITY_INTERFACE: CValue<GUID> get() = guidOf(0x6e7f1451u, 0x199eu, 0x4accu, 0xba2d762b4edf4674uL)

val GUID_SCM_BUS_INTERFACE: CValue<GUID> get() = guidOf(0x25944783u, 0xce79u, 0x4232u, 0x815e4a30014e8eb4uL)

val GUID_SECURE_DRIVER_INTERFACE: CValue<GUID> get() = guidOf(0x370f67e1u, 0x4ff5u, 0x4a94u, 0x9a3506c5d9cc30e2uL)

val GUID_SDEV_IDENTIFIER_INTERFACE: CValue<GUID> get() = guidOf(0x49d67af8u, 0x916cu, 0x4ee8u, 0x9df1889f17d21e91uL)

val GUID_SCM_BUS_NVD_INTERFACE: CValue<GUID> get() = guidOf(0x8de064ffu, 0xb630u, 0x42e4u, 0x88ea6f24c8641175uL)

val GUID_SCM_BUS_LD_INTERFACE: CValue<GUID> get() = guidOf(0x9b89307du, 0xd76bu, 0x4f48u, 0xb18654041ae92e8duL)

val GUID_SCM_PHYSICAL_NVDIMM_INTERFACE: CValue<GUID> get() = guidOf(0x79c21bu, 0x917eu, 0x405eu, 0xa9ce0732b5bbcebduL)

val GUID_PNP_EXTENDED_ADDRESS_INTERFACE: CValue<GUID> get() = guidOf(0xb8e992ecu, 0xa797u, 0x4dc4u, 0x884684d041707446uL)

val GUID_D3COLD_AUX_POWER_AND_TIMING_INTERFACE: CValue<GUID> get() = guidOf(0x44d8aau, 0xf664u, 0x4588u, 0x9ffc2afeaf5950b9uL)

val GUID_PCI_FPGA_CONTROL_INTERFACE: CValue<GUID> get() = guidOf(0x2df3f7a8u, 0xb9b3u, 0x4063u, 0x9215b5d14a0b266euL)

val GUID_PCI_PTM_CONTROL_INTERFACE: CValue<GUID> get() = guidOf(0x348a5ebbu, 0xba24u, 0x44b7u, 0x9916285687735117uL)

val GUID_BUS_RESOURCE_UPDATE_INTERFACE: CValue<GUID> get() = guidOf(0x27d0102du, 0xbfb2u, 0x4164u, 0x81dddbb82f968b48uL)

val GUID_NPEM_CONTROL_INTERFACE: CValue<GUID> get() = guidOf(0x4d95573du, 0xb774u, 0x488au, 0xb1204f284a9eff51uL)

val GUID_PCI_ATS_INTERFACE: CValue<GUID> get() = guidOf(0x10a7fe8u, 0x96f5u, 0x4943u, 0xbedf95e651b93412uL)

val GUID_MTM_BUS_INTERFACE: CValue<GUID> get() = guidOf(0x9b81ce9u, 0x9e67u, 0x4e37u, 0x9289c6ecc3001972uL)

val GUID_PCI_DOE_INTERFACE: CValue<GUID> get() = guidOf(0x631801ecu, 0x40bdu, 0x474du, 0x89d20fd9d7b3d6a9uL)

val GUID_BUS_TYPE_INTERNAL: CValue<GUID> get() = guidOf(0x1530ea73u, 0x86bu, 0x11d1u, 0xa09f00c04fc340b1uL)

val GUID_BUS_TYPE_PCMCIA: CValue<GUID> get() = guidOf(0x9343630u, 0xaf9fu, 0x11d0u, 0x92e90000f81e1b30uL)

val GUID_BUS_TYPE_PCI: CValue<GUID> get() = guidOf(0xc8ebdfb0u, 0xb510u, 0x11d0u, 0x80e500a0c92542e3uL)

val GUID_BUS_TYPE_ISAPNP: CValue<GUID> get() = guidOf(0xe676f854u, 0xd87du, 0x11d0u, 0x92b200a0c9055fc5uL)

val GUID_BUS_TYPE_EISA: CValue<GUID> get() = guidOf(0xddc35509u, 0xf3fcu, 0x11d0u, 0xa5370000f8753ed1uL)

val GUID_BUS_TYPE_MCA: CValue<GUID> get() = guidOf(0x1c75997au, 0xdc33u, 0x11d0u, 0x92b200a0c9055fc5uL)

val GUID_BUS_TYPE_SERENUM: CValue<GUID> get() = guidOf(0x77114a87u, 0x8944u, 0x11d1u, 0xbd9000a0c906be2duL)

val GUID_BUS_TYPE_USB: CValue<GUID> get() = guidOf(0x9d7debbcu, 0xc85du, 0x11d1u, 0x9eb4006008c3a19auL)

val GUID_BUS_TYPE_LPTENUM: CValue<GUID> get() = guidOf(0xc4ca1000u, 0x2ddcu, 0x11d5u, 0xa17a00c04f60524duL)

val GUID_BUS_TYPE_USBPRINT: CValue<GUID> get() = guidOf(0x441ee000u, 0x4342u, 0x11d5u, 0xa18400c04f60524duL)

val GUID_BUS_TYPE_DOT4PRT: CValue<GUID> get() = guidOf(0x441ee001u, 0x4342u, 0x11d5u, 0xa18400c04f60524duL)

val GUID_BUS_TYPE_1394: CValue<GUID> get() = guidOf(0xf74e73ebu, 0x9ac5u, 0x45ebu, 0xbe4d772cc71ddfb3uL)

val GUID_BUS_TYPE_HID: CValue<GUID> get() = guidOf(0xeeaf37d0u, 0x1963u, 0x47c4u, 0xaa4872476db7cf49uL)

val GUID_BUS_TYPE_AVC: CValue<GUID> get() = guidOf(0xc06ff265u, 0xae09u, 0x48f0u, 0x812c16753d7cba83uL)

val GUID_BUS_TYPE_IRDA: CValue<GUID> get() = guidOf(0x7ae17dc1u, 0xc944u, 0x44d6u, 0x881f4c2e61053bc1uL)

val GUID_BUS_TYPE_SD: CValue<GUID> get() = guidOf(0xe700cc04u, 0x4036u, 0x4e89u, 0x957989ebf45f00cduL)

val GUID_BUS_TYPE_ACPI: CValue<GUID> get() = guidOf(0xd7b46895u, 0x1au, 0x4942u, 0x891fa7d46610a843uL)

val GUID_BUS_TYPE_SW_DEVICE: CValue<GUID> get() = guidOf(0x6d10322u, 0x7de0u, 0x4cefu, 0x8e25197d0e7442e2uL)

val GUID_BUS_TYPE_SCM: CValue<GUID> get() = guidOf(0x375a5912u, 0x804cu, 0x45aau, 0xbdc2fdd25a1d9512uL)

val GUID_POWER_DEVICE_ENABLE: CValue<GUID> get() = guidOf(0x827c0a6fu, 0xfeb0u, 0x11d0u, 0xbd2600aa00b7b32auL)

val GUID_POWER_DEVICE_TIMEOUTS: CValue<GUID> get() = guidOf(0xa45da735u, 0xfeb0u, 0x11d0u, 0xbd2600aa00b7b32auL)

val GUID_POWER_DEVICE_WAKE_ENABLE: CValue<GUID> get() = guidOf(0xa9546a82u, 0xfeb0u, 0x11d0u, 0xbd2600aa00b7b32auL)

val GUID_WUDF_DEVICE_HOST_PROBLEM: CValue<GUID> get() = guidOf(0xc43d25bdu, 0x9346u, 0x40eeu, 0xa2d2d70c15f8b75buL)

val GUID_PARTITION_UNIT_INTERFACE_STANDARD: CValue<GUID> get() = guidOf(0x52363f5bu, 0xd891u, 0x429bu, 0x8195aec5fef6853cuL)

val GUID_QUERY_CRASHDUMP_FUNCTIONS: CValue<GUID> get() = guidOf(0x9cc6b8ffu, 0x32e2u, 0x4834u, 0xb1deb32ef8880a4buL)

fun SetupGetInfInformationA(InfSpec: CPointer<*>?, SearchControl: UInt, ReturnBuffer: CPointer<*>?, ReturnBufferSize: UInt, RequiredSize: CPointer<*>?): Int = proc(procs, 0, "SETUPAPI.dll", "SetupGetInfInformationA").toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(InfSpec), SearchControl.toInt(), address(ReturnBuffer), ReturnBufferSize.toInt(), address(RequiredSize))

fun SetupGetInfInformationA(InfSpec: CValuesRef<*>?, SearchControl: UInt, ReturnBuffer: CValuesRef<*>?, ReturnBufferSize: UInt, RequiredSize: CValuesRef<*>?): Int = memScoped { SetupGetInfInformationA(InfSpec?.getPointer(this), SearchControl, ReturnBuffer?.getPointer(this), ReturnBufferSize, RequiredSize?.getPointer(this)) }

fun SetupGetInfInformationW(InfSpec: CPointer<*>?, SearchControl: UInt, ReturnBuffer: CPointer<*>?, ReturnBufferSize: UInt, RequiredSize: CPointer<*>?): Int = proc(procs, 1, "SETUPAPI.dll", "SetupGetInfInformationW").toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(InfSpec), SearchControl.toInt(), address(ReturnBuffer), ReturnBufferSize.toInt(), address(RequiredSize))

fun SetupGetInfInformationW(InfSpec: CValuesRef<*>?, SearchControl: UInt, ReturnBuffer: CValuesRef<*>?, ReturnBufferSize: UInt, RequiredSize: CValuesRef<*>?): Int = memScoped { SetupGetInfInformationW(InfSpec?.getPointer(this), SearchControl, ReturnBuffer?.getPointer(this), ReturnBufferSize, RequiredSize?.getPointer(this)) }

fun SetupQueryInfFileInformationA(InfInformation: CPointer<*>?, InfIndex: UInt, ReturnBuffer: CPointer<*>?, ReturnBufferSize: UInt, RequiredSize: CPointer<*>?): Int = proc(procs, 2, "SETUPAPI.dll", "SetupQueryInfFileInformationA").toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(InfInformation), InfIndex.toInt(), address(ReturnBuffer), ReturnBufferSize.toInt(), address(RequiredSize))

fun SetupQueryInfFileInformationA(InfInformation: CValuesRef<*>?, InfIndex: UInt, ReturnBuffer: CValuesRef<*>?, ReturnBufferSize: UInt, RequiredSize: CValuesRef<*>?): Int = memScoped { SetupQueryInfFileInformationA(InfInformation?.getPointer(this), InfIndex, ReturnBuffer?.getPointer(this), ReturnBufferSize, RequiredSize?.getPointer(this)) }

fun SetupQueryInfFileInformationW(InfInformation: CPointer<*>?, InfIndex: UInt, ReturnBuffer: CPointer<*>?, ReturnBufferSize: UInt, RequiredSize: CPointer<*>?): Int = proc(procs, 3, "SETUPAPI.dll", "SetupQueryInfFileInformationW").toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(InfInformation), InfIndex.toInt(), address(ReturnBuffer), ReturnBufferSize.toInt(), address(RequiredSize))

fun SetupQueryInfFileInformationW(InfInformation: CValuesRef<*>?, InfIndex: UInt, ReturnBuffer: CValuesRef<*>?, ReturnBufferSize: UInt, RequiredSize: CValuesRef<*>?): Int = memScoped { SetupQueryInfFileInformationW(InfInformation?.getPointer(this), InfIndex, ReturnBuffer?.getPointer(this), ReturnBufferSize, RequiredSize?.getPointer(this)) }

fun SetupQueryInfOriginalFileInformationA(InfInformation: CPointer<*>?, InfIndex: UInt, AlternatePlatformInfo: CPointer<*>?, OriginalFileInfo: CPointer<*>?): Int = proc(procs, 4, "SETUPAPI.dll", "SetupQueryInfOriginalFileInformationA").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(InfInformation), InfIndex.toInt(), address(AlternatePlatformInfo), address(OriginalFileInfo))

fun SetupQueryInfOriginalFileInformationA(InfInformation: CValuesRef<*>?, InfIndex: UInt, AlternatePlatformInfo: CValuesRef<*>?, OriginalFileInfo: CValuesRef<*>?): Int = memScoped { SetupQueryInfOriginalFileInformationA(InfInformation?.getPointer(this), InfIndex, AlternatePlatformInfo?.getPointer(this), OriginalFileInfo?.getPointer(this)) }

fun SetupQueryInfOriginalFileInformationW(InfInformation: CPointer<*>?, InfIndex: UInt, AlternatePlatformInfo: CPointer<*>?, OriginalFileInfo: CPointer<*>?): Int = proc(procs, 5, "SETUPAPI.dll", "SetupQueryInfOriginalFileInformationW").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(InfInformation), InfIndex.toInt(), address(AlternatePlatformInfo), address(OriginalFileInfo))

fun SetupQueryInfOriginalFileInformationW(InfInformation: CValuesRef<*>?, InfIndex: UInt, AlternatePlatformInfo: CValuesRef<*>?, OriginalFileInfo: CValuesRef<*>?): Int = memScoped { SetupQueryInfOriginalFileInformationW(InfInformation?.getPointer(this), InfIndex, AlternatePlatformInfo?.getPointer(this), OriginalFileInfo?.getPointer(this)) }

fun SetupQueryInfVersionInformationA(InfInformation: CPointer<*>?, InfIndex: UInt, Key: CPointer<*>?, ReturnBuffer: CPointer<*>?, ReturnBufferSize: UInt, RequiredSize: CPointer<*>?): Int = proc(procs, 6, "SETUPAPI.dll", "SetupQueryInfVersionInformationA").toCPointer<CFunction<(Long, Int, Long, Long, Int, Long) -> Int>>()!!(address(InfInformation), InfIndex.toInt(), address(Key), address(ReturnBuffer), ReturnBufferSize.toInt(), address(RequiredSize))

fun SetupQueryInfVersionInformationA(InfInformation: CValuesRef<*>?, InfIndex: UInt, Key: CValuesRef<*>?, ReturnBuffer: CValuesRef<*>?, ReturnBufferSize: UInt, RequiredSize: CValuesRef<*>?): Int = memScoped { SetupQueryInfVersionInformationA(InfInformation?.getPointer(this), InfIndex, Key?.getPointer(this), ReturnBuffer?.getPointer(this), ReturnBufferSize, RequiredSize?.getPointer(this)) }

fun SetupQueryInfVersionInformationW(InfInformation: CPointer<*>?, InfIndex: UInt, Key: CPointer<*>?, ReturnBuffer: CPointer<*>?, ReturnBufferSize: UInt, RequiredSize: CPointer<*>?): Int = proc(procs, 7, "SETUPAPI.dll", "SetupQueryInfVersionInformationW").toCPointer<CFunction<(Long, Int, Long, Long, Int, Long) -> Int>>()!!(address(InfInformation), InfIndex.toInt(), address(Key), address(ReturnBuffer), ReturnBufferSize.toInt(), address(RequiredSize))

fun SetupQueryInfVersionInformationW(InfInformation: CValuesRef<*>?, InfIndex: UInt, Key: CValuesRef<*>?, ReturnBuffer: CValuesRef<*>?, ReturnBufferSize: UInt, RequiredSize: CValuesRef<*>?): Int = memScoped { SetupQueryInfVersionInformationW(InfInformation?.getPointer(this), InfIndex, Key?.getPointer(this), ReturnBuffer?.getPointer(this), ReturnBufferSize, RequiredSize?.getPointer(this)) }

fun SetupGetInfDriverStoreLocationA(FileName: CPointer<*>?, AlternatePlatformInfo: CPointer<*>?, LocaleName: CPointer<*>?, ReturnBuffer: CPointer<*>?, ReturnBufferSize: UInt, RequiredSize: CPointer<*>?): Int = proc(procs, 8, "SETUPAPI.dll", "SetupGetInfDriverStoreLocationA").toCPointer<CFunction<(Long, Long, Long, Long, Int, Long) -> Int>>()!!(address(FileName), address(AlternatePlatformInfo), address(LocaleName), address(ReturnBuffer), ReturnBufferSize.toInt(), address(RequiredSize))

fun SetupGetInfDriverStoreLocationA(FileName: CValuesRef<*>?, AlternatePlatformInfo: CValuesRef<*>?, LocaleName: CValuesRef<*>?, ReturnBuffer: CValuesRef<*>?, ReturnBufferSize: UInt, RequiredSize: CValuesRef<*>?): Int = memScoped { SetupGetInfDriverStoreLocationA(FileName?.getPointer(this), AlternatePlatformInfo?.getPointer(this), LocaleName?.getPointer(this), ReturnBuffer?.getPointer(this), ReturnBufferSize, RequiredSize?.getPointer(this)) }

fun SetupGetInfDriverStoreLocationW(FileName: CPointer<*>?, AlternatePlatformInfo: CPointer<*>?, LocaleName: CPointer<*>?, ReturnBuffer: CPointer<*>?, ReturnBufferSize: UInt, RequiredSize: CPointer<*>?): Int = proc(procs, 9, "SETUPAPI.dll", "SetupGetInfDriverStoreLocationW").toCPointer<CFunction<(Long, Long, Long, Long, Int, Long) -> Int>>()!!(address(FileName), address(AlternatePlatformInfo), address(LocaleName), address(ReturnBuffer), ReturnBufferSize.toInt(), address(RequiredSize))

fun SetupGetInfDriverStoreLocationW(FileName: CValuesRef<*>?, AlternatePlatformInfo: CValuesRef<*>?, LocaleName: CValuesRef<*>?, ReturnBuffer: CValuesRef<*>?, ReturnBufferSize: UInt, RequiredSize: CValuesRef<*>?): Int = memScoped { SetupGetInfDriverStoreLocationW(FileName?.getPointer(this), AlternatePlatformInfo?.getPointer(this), LocaleName?.getPointer(this), ReturnBuffer?.getPointer(this), ReturnBufferSize, RequiredSize?.getPointer(this)) }

fun SetupGetInfPublishedNameA(DriverStoreLocation: CPointer<*>?, ReturnBuffer: CPointer<*>?, ReturnBufferSize: UInt, RequiredSize: CPointer<*>?): Int = proc(procs, 10, "SETUPAPI.dll", "SetupGetInfPublishedNameA").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(DriverStoreLocation), address(ReturnBuffer), ReturnBufferSize.toInt(), address(RequiredSize))

fun SetupGetInfPublishedNameA(DriverStoreLocation: CValuesRef<*>?, ReturnBuffer: CValuesRef<*>?, ReturnBufferSize: UInt, RequiredSize: CValuesRef<*>?): Int = memScoped { SetupGetInfPublishedNameA(DriverStoreLocation?.getPointer(this), ReturnBuffer?.getPointer(this), ReturnBufferSize, RequiredSize?.getPointer(this)) }

fun SetupGetInfPublishedNameW(DriverStoreLocation: CPointer<*>?, ReturnBuffer: CPointer<*>?, ReturnBufferSize: UInt, RequiredSize: CPointer<*>?): Int = proc(procs, 11, "SETUPAPI.dll", "SetupGetInfPublishedNameW").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(DriverStoreLocation), address(ReturnBuffer), ReturnBufferSize.toInt(), address(RequiredSize))

fun SetupGetInfPublishedNameW(DriverStoreLocation: CValuesRef<*>?, ReturnBuffer: CValuesRef<*>?, ReturnBufferSize: UInt, RequiredSize: CValuesRef<*>?): Int = memScoped { SetupGetInfPublishedNameW(DriverStoreLocation?.getPointer(this), ReturnBuffer?.getPointer(this), ReturnBufferSize, RequiredSize?.getPointer(this)) }

fun SetupGetInfFileListA(DirectoryPath: CPointer<*>?, InfStyle: UInt, ReturnBuffer: CPointer<*>?, ReturnBufferSize: UInt, RequiredSize: CPointer<*>?): Int = proc(procs, 12, "SETUPAPI.dll", "SetupGetInfFileListA").toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(DirectoryPath), InfStyle.toInt(), address(ReturnBuffer), ReturnBufferSize.toInt(), address(RequiredSize))

fun SetupGetInfFileListA(DirectoryPath: CValuesRef<*>?, InfStyle: UInt, ReturnBuffer: CValuesRef<*>?, ReturnBufferSize: UInt, RequiredSize: CValuesRef<*>?): Int = memScoped { SetupGetInfFileListA(DirectoryPath?.getPointer(this), InfStyle, ReturnBuffer?.getPointer(this), ReturnBufferSize, RequiredSize?.getPointer(this)) }

fun SetupGetInfFileListW(DirectoryPath: CPointer<*>?, InfStyle: UInt, ReturnBuffer: CPointer<*>?, ReturnBufferSize: UInt, RequiredSize: CPointer<*>?): Int = proc(procs, 13, "SETUPAPI.dll", "SetupGetInfFileListW").toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(DirectoryPath), InfStyle.toInt(), address(ReturnBuffer), ReturnBufferSize.toInt(), address(RequiredSize))

fun SetupGetInfFileListW(DirectoryPath: CValuesRef<*>?, InfStyle: UInt, ReturnBuffer: CValuesRef<*>?, ReturnBufferSize: UInt, RequiredSize: CValuesRef<*>?): Int = memScoped { SetupGetInfFileListW(DirectoryPath?.getPointer(this), InfStyle, ReturnBuffer?.getPointer(this), ReturnBufferSize, RequiredSize?.getPointer(this)) }

fun SetupOpenInfFileW(FileName: CPointer<*>?, InfClass: CPointer<*>?, InfStyle: UInt, ErrorLine: CPointer<*>?): COpaquePointer? = proc(procs, 14, "SETUPAPI.dll", "SetupOpenInfFileW").toCPointer<CFunction<(Long, Long, Int, Long) -> Long>>()!!(address(FileName), address(InfClass), InfStyle.toInt(), address(ErrorLine)).toCPointer<COpaque>()

fun SetupOpenInfFileW(FileName: CValuesRef<*>?, InfClass: CValuesRef<*>?, InfStyle: UInt, ErrorLine: CValuesRef<*>?): COpaquePointer? = memScoped { SetupOpenInfFileW(FileName?.getPointer(this), InfClass?.getPointer(this), InfStyle, ErrorLine?.getPointer(this)) }

fun SetupOpenInfFileA(FileName: CPointer<*>?, InfClass: CPointer<*>?, InfStyle: UInt, ErrorLine: CPointer<*>?): COpaquePointer? = proc(procs, 15, "SETUPAPI.dll", "SetupOpenInfFileA").toCPointer<CFunction<(Long, Long, Int, Long) -> Long>>()!!(address(FileName), address(InfClass), InfStyle.toInt(), address(ErrorLine)).toCPointer<COpaque>()

fun SetupOpenInfFileA(FileName: CValuesRef<*>?, InfClass: CValuesRef<*>?, InfStyle: UInt, ErrorLine: CValuesRef<*>?): COpaquePointer? = memScoped { SetupOpenInfFileA(FileName?.getPointer(this), InfClass?.getPointer(this), InfStyle, ErrorLine?.getPointer(this)) }

fun SetupOpenMasterInf(): COpaquePointer? = proc(procs, 16, "SETUPAPI.dll", "SetupOpenMasterInf").toCPointer<CFunction<() -> Long>>()!!().toCPointer<COpaque>()

fun SetupOpenAppendInfFileW(FileName: CPointer<*>?, InfHandle: CPointer<*>?, ErrorLine: CPointer<*>?): Int = proc(procs, 17, "SETUPAPI.dll", "SetupOpenAppendInfFileW").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(FileName), address(InfHandle), address(ErrorLine))

fun SetupOpenAppendInfFileW(FileName: CValuesRef<*>?, InfHandle: CValuesRef<*>?, ErrorLine: CValuesRef<*>?): Int = memScoped { SetupOpenAppendInfFileW(FileName?.getPointer(this), InfHandle?.getPointer(this), ErrorLine?.getPointer(this)) }

fun SetupOpenAppendInfFileA(FileName: CPointer<*>?, InfHandle: CPointer<*>?, ErrorLine: CPointer<*>?): Int = proc(procs, 18, "SETUPAPI.dll", "SetupOpenAppendInfFileA").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(FileName), address(InfHandle), address(ErrorLine))

fun SetupOpenAppendInfFileA(FileName: CValuesRef<*>?, InfHandle: CValuesRef<*>?, ErrorLine: CValuesRef<*>?): Int = memScoped { SetupOpenAppendInfFileA(FileName?.getPointer(this), InfHandle?.getPointer(this), ErrorLine?.getPointer(this)) }

fun SetupCloseInfFile(InfHandle: CPointer<*>?): Unit = proc(procs, 19, "SETUPAPI.dll", "SetupCloseInfFile").toCPointer<CFunction<(Long) -> Unit>>()!!(address(InfHandle))

fun SetupCloseInfFile(InfHandle: CValuesRef<*>?): Unit = memScoped { SetupCloseInfFile(InfHandle?.getPointer(this)) }

fun SetupFindFirstLineA(InfHandle: CPointer<*>?, Section: CPointer<*>?, Key: CPointer<*>?, Context: CPointer<*>?): Int = proc(procs, 20, "SETUPAPI.dll", "SetupFindFirstLineA").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(InfHandle), address(Section), address(Key), address(Context))

fun SetupFindFirstLineA(InfHandle: CValuesRef<*>?, Section: CValuesRef<*>?, Key: CValuesRef<*>?, Context: CValuesRef<*>?): Int = memScoped { SetupFindFirstLineA(InfHandle?.getPointer(this), Section?.getPointer(this), Key?.getPointer(this), Context?.getPointer(this)) }

fun SetupFindFirstLineW(InfHandle: CPointer<*>?, Section: CPointer<*>?, Key: CPointer<*>?, Context: CPointer<*>?): Int = proc(procs, 21, "SETUPAPI.dll", "SetupFindFirstLineW").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(InfHandle), address(Section), address(Key), address(Context))

fun SetupFindFirstLineW(InfHandle: CValuesRef<*>?, Section: CValuesRef<*>?, Key: CValuesRef<*>?, Context: CValuesRef<*>?): Int = memScoped { SetupFindFirstLineW(InfHandle?.getPointer(this), Section?.getPointer(this), Key?.getPointer(this), Context?.getPointer(this)) }

fun SetupFindNextLine(ContextIn: CPointer<*>?, ContextOut: CPointer<*>?): Int = proc(procs, 22, "SETUPAPI.dll", "SetupFindNextLine").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(ContextIn), address(ContextOut))

fun SetupFindNextLine(ContextIn: CValuesRef<*>?, ContextOut: CValuesRef<*>?): Int = memScoped { SetupFindNextLine(ContextIn?.getPointer(this), ContextOut?.getPointer(this)) }

fun SetupFindNextMatchLineA(ContextIn: CPointer<*>?, Key: CPointer<*>?, ContextOut: CPointer<*>?): Int = proc(procs, 23, "SETUPAPI.dll", "SetupFindNextMatchLineA").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(ContextIn), address(Key), address(ContextOut))

fun SetupFindNextMatchLineA(ContextIn: CValuesRef<*>?, Key: CValuesRef<*>?, ContextOut: CValuesRef<*>?): Int = memScoped { SetupFindNextMatchLineA(ContextIn?.getPointer(this), Key?.getPointer(this), ContextOut?.getPointer(this)) }

fun SetupFindNextMatchLineW(ContextIn: CPointer<*>?, Key: CPointer<*>?, ContextOut: CPointer<*>?): Int = proc(procs, 24, "SETUPAPI.dll", "SetupFindNextMatchLineW").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(ContextIn), address(Key), address(ContextOut))

fun SetupFindNextMatchLineW(ContextIn: CValuesRef<*>?, Key: CValuesRef<*>?, ContextOut: CValuesRef<*>?): Int = memScoped { SetupFindNextMatchLineW(ContextIn?.getPointer(this), Key?.getPointer(this), ContextOut?.getPointer(this)) }

fun SetupGetLineByIndexA(InfHandle: CPointer<*>?, Section: CPointer<*>?, Index: UInt, Context: CPointer<*>?): Int = proc(procs, 25, "SETUPAPI.dll", "SetupGetLineByIndexA").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(InfHandle), address(Section), Index.toInt(), address(Context))

fun SetupGetLineByIndexA(InfHandle: CValuesRef<*>?, Section: CValuesRef<*>?, Index: UInt, Context: CValuesRef<*>?): Int = memScoped { SetupGetLineByIndexA(InfHandle?.getPointer(this), Section?.getPointer(this), Index, Context?.getPointer(this)) }

fun SetupGetLineByIndexW(InfHandle: CPointer<*>?, Section: CPointer<*>?, Index: UInt, Context: CPointer<*>?): Int = proc(procs, 26, "SETUPAPI.dll", "SetupGetLineByIndexW").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(InfHandle), address(Section), Index.toInt(), address(Context))

fun SetupGetLineByIndexW(InfHandle: CValuesRef<*>?, Section: CValuesRef<*>?, Index: UInt, Context: CValuesRef<*>?): Int = memScoped { SetupGetLineByIndexW(InfHandle?.getPointer(this), Section?.getPointer(this), Index, Context?.getPointer(this)) }

fun SetupGetLineCountA(InfHandle: CPointer<*>?, Section: CPointer<*>?): Int = proc(procs, 27, "SETUPAPI.dll", "SetupGetLineCountA").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(InfHandle), address(Section))

fun SetupGetLineCountA(InfHandle: CValuesRef<*>?, Section: CValuesRef<*>?): Int = memScoped { SetupGetLineCountA(InfHandle?.getPointer(this), Section?.getPointer(this)) }

fun SetupGetLineCountW(InfHandle: CPointer<*>?, Section: CPointer<*>?): Int = proc(procs, 28, "SETUPAPI.dll", "SetupGetLineCountW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(InfHandle), address(Section))

fun SetupGetLineCountW(InfHandle: CValuesRef<*>?, Section: CValuesRef<*>?): Int = memScoped { SetupGetLineCountW(InfHandle?.getPointer(this), Section?.getPointer(this)) }

fun SetupGetLineTextA(Context: CPointer<*>?, InfHandle: CPointer<*>?, Section: CPointer<*>?, Key: CPointer<*>?, ReturnBuffer: CPointer<*>?, ReturnBufferSize: UInt, RequiredSize: CPointer<*>?): Int = proc(procs, 29, "SETUPAPI.dll", "SetupGetLineTextA").toCPointer<CFunction<(Long, Long, Long, Long, Long, Int, Long) -> Int>>()!!(address(Context), address(InfHandle), address(Section), address(Key), address(ReturnBuffer), ReturnBufferSize.toInt(), address(RequiredSize))

fun SetupGetLineTextA(Context: CValuesRef<*>?, InfHandle: CValuesRef<*>?, Section: CValuesRef<*>?, Key: CValuesRef<*>?, ReturnBuffer: CValuesRef<*>?, ReturnBufferSize: UInt, RequiredSize: CValuesRef<*>?): Int = memScoped { SetupGetLineTextA(Context?.getPointer(this), InfHandle?.getPointer(this), Section?.getPointer(this), Key?.getPointer(this), ReturnBuffer?.getPointer(this), ReturnBufferSize, RequiredSize?.getPointer(this)) }

fun SetupGetLineTextW(Context: CPointer<*>?, InfHandle: CPointer<*>?, Section: CPointer<*>?, Key: CPointer<*>?, ReturnBuffer: CPointer<*>?, ReturnBufferSize: UInt, RequiredSize: CPointer<*>?): Int = proc(procs, 30, "SETUPAPI.dll", "SetupGetLineTextW").toCPointer<CFunction<(Long, Long, Long, Long, Long, Int, Long) -> Int>>()!!(address(Context), address(InfHandle), address(Section), address(Key), address(ReturnBuffer), ReturnBufferSize.toInt(), address(RequiredSize))

fun SetupGetLineTextW(Context: CValuesRef<*>?, InfHandle: CValuesRef<*>?, Section: CValuesRef<*>?, Key: CValuesRef<*>?, ReturnBuffer: CValuesRef<*>?, ReturnBufferSize: UInt, RequiredSize: CValuesRef<*>?): Int = memScoped { SetupGetLineTextW(Context?.getPointer(this), InfHandle?.getPointer(this), Section?.getPointer(this), Key?.getPointer(this), ReturnBuffer?.getPointer(this), ReturnBufferSize, RequiredSize?.getPointer(this)) }

fun SetupGetFieldCount(Context: CPointer<*>?): UInt = proc(procs, 31, "SETUPAPI.dll", "SetupGetFieldCount").toCPointer<CFunction<(Long) -> Int>>()!!(address(Context)).toUInt()

fun SetupGetFieldCount(Context: CValuesRef<*>?): UInt = memScoped { SetupGetFieldCount(Context?.getPointer(this)) }

fun SetupGetStringFieldA(Context: CPointer<*>?, FieldIndex: UInt, ReturnBuffer: CPointer<*>?, ReturnBufferSize: UInt, RequiredSize: CPointer<*>?): Int = proc(procs, 32, "SETUPAPI.dll", "SetupGetStringFieldA").toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(Context), FieldIndex.toInt(), address(ReturnBuffer), ReturnBufferSize.toInt(), address(RequiredSize))

fun SetupGetStringFieldA(Context: CValuesRef<*>?, FieldIndex: UInt, ReturnBuffer: CValuesRef<*>?, ReturnBufferSize: UInt, RequiredSize: CValuesRef<*>?): Int = memScoped { SetupGetStringFieldA(Context?.getPointer(this), FieldIndex, ReturnBuffer?.getPointer(this), ReturnBufferSize, RequiredSize?.getPointer(this)) }

fun SetupGetStringFieldW(Context: CPointer<*>?, FieldIndex: UInt, ReturnBuffer: CPointer<*>?, ReturnBufferSize: UInt, RequiredSize: CPointer<*>?): Int = proc(procs, 33, "SETUPAPI.dll", "SetupGetStringFieldW").toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(Context), FieldIndex.toInt(), address(ReturnBuffer), ReturnBufferSize.toInt(), address(RequiredSize))

fun SetupGetStringFieldW(Context: CValuesRef<*>?, FieldIndex: UInt, ReturnBuffer: CValuesRef<*>?, ReturnBufferSize: UInt, RequiredSize: CValuesRef<*>?): Int = memScoped { SetupGetStringFieldW(Context?.getPointer(this), FieldIndex, ReturnBuffer?.getPointer(this), ReturnBufferSize, RequiredSize?.getPointer(this)) }

fun SetupGetIntField(Context: CPointer<*>?, FieldIndex: UInt, IntegerValue: CPointer<*>?): Int = proc(procs, 34, "SETUPAPI.dll", "SetupGetIntField").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(Context), FieldIndex.toInt(), address(IntegerValue))

fun SetupGetIntField(Context: CValuesRef<*>?, FieldIndex: UInt, IntegerValue: CValuesRef<*>?): Int = memScoped { SetupGetIntField(Context?.getPointer(this), FieldIndex, IntegerValue?.getPointer(this)) }

fun SetupGetMultiSzFieldA(Context: CPointer<*>?, FieldIndex: UInt, ReturnBuffer: CPointer<*>?, ReturnBufferSize: UInt, RequiredSize: CPointer<*>?): Int = proc(procs, 35, "SETUPAPI.dll", "SetupGetMultiSzFieldA").toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(Context), FieldIndex.toInt(), address(ReturnBuffer), ReturnBufferSize.toInt(), address(RequiredSize))

fun SetupGetMultiSzFieldA(Context: CValuesRef<*>?, FieldIndex: UInt, ReturnBuffer: CValuesRef<*>?, ReturnBufferSize: UInt, RequiredSize: CValuesRef<*>?): Int = memScoped { SetupGetMultiSzFieldA(Context?.getPointer(this), FieldIndex, ReturnBuffer?.getPointer(this), ReturnBufferSize, RequiredSize?.getPointer(this)) }

fun SetupGetMultiSzFieldW(Context: CPointer<*>?, FieldIndex: UInt, ReturnBuffer: CPointer<*>?, ReturnBufferSize: UInt, RequiredSize: CPointer<*>?): Int = proc(procs, 36, "SETUPAPI.dll", "SetupGetMultiSzFieldW").toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(Context), FieldIndex.toInt(), address(ReturnBuffer), ReturnBufferSize.toInt(), address(RequiredSize))

fun SetupGetMultiSzFieldW(Context: CValuesRef<*>?, FieldIndex: UInt, ReturnBuffer: CValuesRef<*>?, ReturnBufferSize: UInt, RequiredSize: CValuesRef<*>?): Int = memScoped { SetupGetMultiSzFieldW(Context?.getPointer(this), FieldIndex, ReturnBuffer?.getPointer(this), ReturnBufferSize, RequiredSize?.getPointer(this)) }

fun SetupGetBinaryField(Context: CPointer<*>?, FieldIndex: UInt, ReturnBuffer: CPointer<*>?, ReturnBufferSize: UInt, RequiredSize: CPointer<*>?): Int = proc(procs, 37, "SETUPAPI.dll", "SetupGetBinaryField").toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(Context), FieldIndex.toInt(), address(ReturnBuffer), ReturnBufferSize.toInt(), address(RequiredSize))

fun SetupGetBinaryField(Context: CValuesRef<*>?, FieldIndex: UInt, ReturnBuffer: CValuesRef<*>?, ReturnBufferSize: UInt, RequiredSize: CValuesRef<*>?): Int = memScoped { SetupGetBinaryField(Context?.getPointer(this), FieldIndex, ReturnBuffer?.getPointer(this), ReturnBufferSize, RequiredSize?.getPointer(this)) }

fun SetupGetFileCompressionInfoA(SourceFileName: CPointer<*>?, ActualSourceFileName: CPointer<*>?, SourceFileSize: CPointer<*>?, TargetFileSize: CPointer<*>?, CompressionType: CPointer<*>?): UInt = proc(procs, 38, "SETUPAPI.dll", "SetupGetFileCompressionInfoA").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(SourceFileName), address(ActualSourceFileName), address(SourceFileSize), address(TargetFileSize), address(CompressionType)).toUInt()

fun SetupGetFileCompressionInfoA(SourceFileName: CValuesRef<*>?, ActualSourceFileName: CValuesRef<*>?, SourceFileSize: CValuesRef<*>?, TargetFileSize: CValuesRef<*>?, CompressionType: CValuesRef<*>?): UInt = memScoped { SetupGetFileCompressionInfoA(SourceFileName?.getPointer(this), ActualSourceFileName?.getPointer(this), SourceFileSize?.getPointer(this), TargetFileSize?.getPointer(this), CompressionType?.getPointer(this)) }

fun SetupGetFileCompressionInfoW(SourceFileName: CPointer<*>?, ActualSourceFileName: CPointer<*>?, SourceFileSize: CPointer<*>?, TargetFileSize: CPointer<*>?, CompressionType: CPointer<*>?): UInt = proc(procs, 39, "SETUPAPI.dll", "SetupGetFileCompressionInfoW").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(SourceFileName), address(ActualSourceFileName), address(SourceFileSize), address(TargetFileSize), address(CompressionType)).toUInt()

fun SetupGetFileCompressionInfoW(SourceFileName: CValuesRef<*>?, ActualSourceFileName: CValuesRef<*>?, SourceFileSize: CValuesRef<*>?, TargetFileSize: CValuesRef<*>?, CompressionType: CValuesRef<*>?): UInt = memScoped { SetupGetFileCompressionInfoW(SourceFileName?.getPointer(this), ActualSourceFileName?.getPointer(this), SourceFileSize?.getPointer(this), TargetFileSize?.getPointer(this), CompressionType?.getPointer(this)) }

fun SetupGetFileCompressionInfoExA(SourceFileName: CPointer<*>?, ActualSourceFileNameBuffer: CPointer<*>?, ActualSourceFileNameBufferLen: UInt, RequiredBufferLen: CPointer<*>?, SourceFileSize: CPointer<*>?, TargetFileSize: CPointer<*>?, CompressionType: CPointer<*>?): Int = proc(procs, 40, "SETUPAPI.dll", "SetupGetFileCompressionInfoExA").toCPointer<CFunction<(Long, Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(SourceFileName), address(ActualSourceFileNameBuffer), ActualSourceFileNameBufferLen.toInt(), address(RequiredBufferLen), address(SourceFileSize), address(TargetFileSize), address(CompressionType))

fun SetupGetFileCompressionInfoExA(SourceFileName: CValuesRef<*>?, ActualSourceFileNameBuffer: CValuesRef<*>?, ActualSourceFileNameBufferLen: UInt, RequiredBufferLen: CValuesRef<*>?, SourceFileSize: CValuesRef<*>?, TargetFileSize: CValuesRef<*>?, CompressionType: CValuesRef<*>?): Int = memScoped { SetupGetFileCompressionInfoExA(SourceFileName?.getPointer(this), ActualSourceFileNameBuffer?.getPointer(this), ActualSourceFileNameBufferLen, RequiredBufferLen?.getPointer(this), SourceFileSize?.getPointer(this), TargetFileSize?.getPointer(this), CompressionType?.getPointer(this)) }

fun SetupGetFileCompressionInfoExW(SourceFileName: CPointer<*>?, ActualSourceFileNameBuffer: CPointer<*>?, ActualSourceFileNameBufferLen: UInt, RequiredBufferLen: CPointer<*>?, SourceFileSize: CPointer<*>?, TargetFileSize: CPointer<*>?, CompressionType: CPointer<*>?): Int = proc(procs, 41, "SETUPAPI.dll", "SetupGetFileCompressionInfoExW").toCPointer<CFunction<(Long, Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(SourceFileName), address(ActualSourceFileNameBuffer), ActualSourceFileNameBufferLen.toInt(), address(RequiredBufferLen), address(SourceFileSize), address(TargetFileSize), address(CompressionType))

fun SetupGetFileCompressionInfoExW(SourceFileName: CValuesRef<*>?, ActualSourceFileNameBuffer: CValuesRef<*>?, ActualSourceFileNameBufferLen: UInt, RequiredBufferLen: CValuesRef<*>?, SourceFileSize: CValuesRef<*>?, TargetFileSize: CValuesRef<*>?, CompressionType: CValuesRef<*>?): Int = memScoped { SetupGetFileCompressionInfoExW(SourceFileName?.getPointer(this), ActualSourceFileNameBuffer?.getPointer(this), ActualSourceFileNameBufferLen, RequiredBufferLen?.getPointer(this), SourceFileSize?.getPointer(this), TargetFileSize?.getPointer(this), CompressionType?.getPointer(this)) }

fun SetupDecompressOrCopyFileA(SourceFileName: CPointer<*>?, TargetFileName: CPointer<*>?, CompressionType: CPointer<*>?): UInt = proc(procs, 42, "SETUPAPI.dll", "SetupDecompressOrCopyFileA").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(SourceFileName), address(TargetFileName), address(CompressionType)).toUInt()

fun SetupDecompressOrCopyFileA(SourceFileName: CValuesRef<*>?, TargetFileName: CValuesRef<*>?, CompressionType: CValuesRef<*>?): UInt = memScoped { SetupDecompressOrCopyFileA(SourceFileName?.getPointer(this), TargetFileName?.getPointer(this), CompressionType?.getPointer(this)) }

fun SetupDecompressOrCopyFileW(SourceFileName: CPointer<*>?, TargetFileName: CPointer<*>?, CompressionType: CPointer<*>?): UInt = proc(procs, 43, "SETUPAPI.dll", "SetupDecompressOrCopyFileW").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(SourceFileName), address(TargetFileName), address(CompressionType)).toUInt()

fun SetupDecompressOrCopyFileW(SourceFileName: CValuesRef<*>?, TargetFileName: CValuesRef<*>?, CompressionType: CValuesRef<*>?): UInt = memScoped { SetupDecompressOrCopyFileW(SourceFileName?.getPointer(this), TargetFileName?.getPointer(this), CompressionType?.getPointer(this)) }

fun SetupGetSourceFileLocationA(InfHandle: CPointer<*>?, InfContext: CPointer<*>?, FileName: CPointer<*>?, SourceId: CPointer<*>?, ReturnBuffer: CPointer<*>?, ReturnBufferSize: UInt, RequiredSize: CPointer<*>?): Int = proc(procs, 44, "SETUPAPI.dll", "SetupGetSourceFileLocationA").toCPointer<CFunction<(Long, Long, Long, Long, Long, Int, Long) -> Int>>()!!(address(InfHandle), address(InfContext), address(FileName), address(SourceId), address(ReturnBuffer), ReturnBufferSize.toInt(), address(RequiredSize))

fun SetupGetSourceFileLocationA(InfHandle: CValuesRef<*>?, InfContext: CValuesRef<*>?, FileName: CValuesRef<*>?, SourceId: CValuesRef<*>?, ReturnBuffer: CValuesRef<*>?, ReturnBufferSize: UInt, RequiredSize: CValuesRef<*>?): Int = memScoped { SetupGetSourceFileLocationA(InfHandle?.getPointer(this), InfContext?.getPointer(this), FileName?.getPointer(this), SourceId?.getPointer(this), ReturnBuffer?.getPointer(this), ReturnBufferSize, RequiredSize?.getPointer(this)) }

fun SetupGetSourceFileLocationW(InfHandle: CPointer<*>?, InfContext: CPointer<*>?, FileName: CPointer<*>?, SourceId: CPointer<*>?, ReturnBuffer: CPointer<*>?, ReturnBufferSize: UInt, RequiredSize: CPointer<*>?): Int = proc(procs, 45, "SETUPAPI.dll", "SetupGetSourceFileLocationW").toCPointer<CFunction<(Long, Long, Long, Long, Long, Int, Long) -> Int>>()!!(address(InfHandle), address(InfContext), address(FileName), address(SourceId), address(ReturnBuffer), ReturnBufferSize.toInt(), address(RequiredSize))

fun SetupGetSourceFileLocationW(InfHandle: CValuesRef<*>?, InfContext: CValuesRef<*>?, FileName: CValuesRef<*>?, SourceId: CValuesRef<*>?, ReturnBuffer: CValuesRef<*>?, ReturnBufferSize: UInt, RequiredSize: CValuesRef<*>?): Int = memScoped { SetupGetSourceFileLocationW(InfHandle?.getPointer(this), InfContext?.getPointer(this), FileName?.getPointer(this), SourceId?.getPointer(this), ReturnBuffer?.getPointer(this), ReturnBufferSize, RequiredSize?.getPointer(this)) }

fun SetupGetSourceFileSizeA(InfHandle: CPointer<*>?, InfContext: CPointer<*>?, FileName: CPointer<*>?, Section: CPointer<*>?, FileSize: CPointer<*>?, RoundingFactor: UInt): Int = proc(procs, 46, "SETUPAPI.dll", "SetupGetSourceFileSizeA").toCPointer<CFunction<(Long, Long, Long, Long, Long, Int) -> Int>>()!!(address(InfHandle), address(InfContext), address(FileName), address(Section), address(FileSize), RoundingFactor.toInt())

fun SetupGetSourceFileSizeA(InfHandle: CValuesRef<*>?, InfContext: CValuesRef<*>?, FileName: CValuesRef<*>?, Section: CValuesRef<*>?, FileSize: CValuesRef<*>?, RoundingFactor: UInt): Int = memScoped { SetupGetSourceFileSizeA(InfHandle?.getPointer(this), InfContext?.getPointer(this), FileName?.getPointer(this), Section?.getPointer(this), FileSize?.getPointer(this), RoundingFactor) }

fun SetupGetSourceFileSizeW(InfHandle: CPointer<*>?, InfContext: CPointer<*>?, FileName: CPointer<*>?, Section: CPointer<*>?, FileSize: CPointer<*>?, RoundingFactor: UInt): Int = proc(procs, 47, "SETUPAPI.dll", "SetupGetSourceFileSizeW").toCPointer<CFunction<(Long, Long, Long, Long, Long, Int) -> Int>>()!!(address(InfHandle), address(InfContext), address(FileName), address(Section), address(FileSize), RoundingFactor.toInt())

fun SetupGetSourceFileSizeW(InfHandle: CValuesRef<*>?, InfContext: CValuesRef<*>?, FileName: CValuesRef<*>?, Section: CValuesRef<*>?, FileSize: CValuesRef<*>?, RoundingFactor: UInt): Int = memScoped { SetupGetSourceFileSizeW(InfHandle?.getPointer(this), InfContext?.getPointer(this), FileName?.getPointer(this), Section?.getPointer(this), FileSize?.getPointer(this), RoundingFactor) }

fun SetupGetTargetPathA(InfHandle: CPointer<*>?, InfContext: CPointer<*>?, Section: CPointer<*>?, ReturnBuffer: CPointer<*>?, ReturnBufferSize: UInt, RequiredSize: CPointer<*>?): Int = proc(procs, 48, "SETUPAPI.dll", "SetupGetTargetPathA").toCPointer<CFunction<(Long, Long, Long, Long, Int, Long) -> Int>>()!!(address(InfHandle), address(InfContext), address(Section), address(ReturnBuffer), ReturnBufferSize.toInt(), address(RequiredSize))

fun SetupGetTargetPathA(InfHandle: CValuesRef<*>?, InfContext: CValuesRef<*>?, Section: CValuesRef<*>?, ReturnBuffer: CValuesRef<*>?, ReturnBufferSize: UInt, RequiredSize: CValuesRef<*>?): Int = memScoped { SetupGetTargetPathA(InfHandle?.getPointer(this), InfContext?.getPointer(this), Section?.getPointer(this), ReturnBuffer?.getPointer(this), ReturnBufferSize, RequiredSize?.getPointer(this)) }

fun SetupGetTargetPathW(InfHandle: CPointer<*>?, InfContext: CPointer<*>?, Section: CPointer<*>?, ReturnBuffer: CPointer<*>?, ReturnBufferSize: UInt, RequiredSize: CPointer<*>?): Int = proc(procs, 49, "SETUPAPI.dll", "SetupGetTargetPathW").toCPointer<CFunction<(Long, Long, Long, Long, Int, Long) -> Int>>()!!(address(InfHandle), address(InfContext), address(Section), address(ReturnBuffer), ReturnBufferSize.toInt(), address(RequiredSize))

fun SetupGetTargetPathW(InfHandle: CValuesRef<*>?, InfContext: CValuesRef<*>?, Section: CValuesRef<*>?, ReturnBuffer: CValuesRef<*>?, ReturnBufferSize: UInt, RequiredSize: CValuesRef<*>?): Int = memScoped { SetupGetTargetPathW(InfHandle?.getPointer(this), InfContext?.getPointer(this), Section?.getPointer(this), ReturnBuffer?.getPointer(this), ReturnBufferSize, RequiredSize?.getPointer(this)) }

fun SetupSetSourceListA(Flags: UInt, SourceList: CPointer<*>?, SourceCount: UInt): Int = proc(procs, 50, "SETUPAPI.dll", "SetupSetSourceListA").toCPointer<CFunction<(Int, Long, Int) -> Int>>()!!(Flags.toInt(), address(SourceList), SourceCount.toInt())

fun SetupSetSourceListA(Flags: UInt, SourceList: CValuesRef<*>?, SourceCount: UInt): Int = memScoped { SetupSetSourceListA(Flags, SourceList?.getPointer(this), SourceCount) }

fun SetupSetSourceListW(Flags: UInt, SourceList: CPointer<*>?, SourceCount: UInt): Int = proc(procs, 51, "SETUPAPI.dll", "SetupSetSourceListW").toCPointer<CFunction<(Int, Long, Int) -> Int>>()!!(Flags.toInt(), address(SourceList), SourceCount.toInt())

fun SetupSetSourceListW(Flags: UInt, SourceList: CValuesRef<*>?, SourceCount: UInt): Int = memScoped { SetupSetSourceListW(Flags, SourceList?.getPointer(this), SourceCount) }

fun SetupCancelTemporarySourceList(): Int = proc(procs, 52, "SETUPAPI.dll", "SetupCancelTemporarySourceList").toCPointer<CFunction<() -> Int>>()!!()

fun SetupAddToSourceListA(Flags: UInt, Source: CPointer<*>?): Int = proc(procs, 53, "SETUPAPI.dll", "SetupAddToSourceListA").toCPointer<CFunction<(Int, Long) -> Int>>()!!(Flags.toInt(), address(Source))

fun SetupAddToSourceListA(Flags: UInt, Source: CValuesRef<*>?): Int = memScoped { SetupAddToSourceListA(Flags, Source?.getPointer(this)) }

fun SetupAddToSourceListW(Flags: UInt, Source: CPointer<*>?): Int = proc(procs, 54, "SETUPAPI.dll", "SetupAddToSourceListW").toCPointer<CFunction<(Int, Long) -> Int>>()!!(Flags.toInt(), address(Source))

fun SetupAddToSourceListW(Flags: UInt, Source: CValuesRef<*>?): Int = memScoped { SetupAddToSourceListW(Flags, Source?.getPointer(this)) }

fun SetupRemoveFromSourceListA(Flags: UInt, Source: CPointer<*>?): Int = proc(procs, 55, "SETUPAPI.dll", "SetupRemoveFromSourceListA").toCPointer<CFunction<(Int, Long) -> Int>>()!!(Flags.toInt(), address(Source))

fun SetupRemoveFromSourceListA(Flags: UInt, Source: CValuesRef<*>?): Int = memScoped { SetupRemoveFromSourceListA(Flags, Source?.getPointer(this)) }

fun SetupRemoveFromSourceListW(Flags: UInt, Source: CPointer<*>?): Int = proc(procs, 56, "SETUPAPI.dll", "SetupRemoveFromSourceListW").toCPointer<CFunction<(Int, Long) -> Int>>()!!(Flags.toInt(), address(Source))

fun SetupRemoveFromSourceListW(Flags: UInt, Source: CValuesRef<*>?): Int = memScoped { SetupRemoveFromSourceListW(Flags, Source?.getPointer(this)) }

fun SetupQuerySourceListA(Flags: UInt, List: CPointer<*>?, Count: CPointer<*>?): Int = proc(procs, 57, "SETUPAPI.dll", "SetupQuerySourceListA").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(Flags.toInt(), address(List), address(Count))

fun SetupQuerySourceListA(Flags: UInt, List: CValuesRef<*>?, Count: CValuesRef<*>?): Int = memScoped { SetupQuerySourceListA(Flags, List?.getPointer(this), Count?.getPointer(this)) }

fun SetupQuerySourceListW(Flags: UInt, List: CPointer<*>?, Count: CPointer<*>?): Int = proc(procs, 58, "SETUPAPI.dll", "SetupQuerySourceListW").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(Flags.toInt(), address(List), address(Count))

fun SetupQuerySourceListW(Flags: UInt, List: CValuesRef<*>?, Count: CValuesRef<*>?): Int = memScoped { SetupQuerySourceListW(Flags, List?.getPointer(this), Count?.getPointer(this)) }

fun SetupFreeSourceListA(List: CPointer<*>?, Count: UInt): Int = proc(procs, 59, "SETUPAPI.dll", "SetupFreeSourceListA").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(List), Count.toInt())

fun SetupFreeSourceListA(List: CValuesRef<*>?, Count: UInt): Int = memScoped { SetupFreeSourceListA(List?.getPointer(this), Count) }

fun SetupFreeSourceListW(List: CPointer<*>?, Count: UInt): Int = proc(procs, 60, "SETUPAPI.dll", "SetupFreeSourceListW").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(List), Count.toInt())

fun SetupFreeSourceListW(List: CValuesRef<*>?, Count: UInt): Int = memScoped { SetupFreeSourceListW(List?.getPointer(this), Count) }

fun SetupPromptForDiskA(hwndParent: CPointer<*>?, DialogTitle: CPointer<*>?, DiskName: CPointer<*>?, PathToSource: CPointer<*>?, FileSought: CPointer<*>?, TagFile: CPointer<*>?, DiskPromptStyle: UInt, PathBuffer: CPointer<*>?, PathBufferSize: UInt, PathRequiredSize: CPointer<*>?): UInt = proc(procs, 61, "SETUPAPI.dll", "SetupPromptForDiskA").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Int, Long, Int, Long) -> Int>>()!!(address(hwndParent), address(DialogTitle), address(DiskName), address(PathToSource), address(FileSought), address(TagFile), DiskPromptStyle.toInt(), address(PathBuffer), PathBufferSize.toInt(), address(PathRequiredSize)).toUInt()

fun SetupPromptForDiskA(hwndParent: CValuesRef<*>?, DialogTitle: CValuesRef<*>?, DiskName: CValuesRef<*>?, PathToSource: CValuesRef<*>?, FileSought: CValuesRef<*>?, TagFile: CValuesRef<*>?, DiskPromptStyle: UInt, PathBuffer: CValuesRef<*>?, PathBufferSize: UInt, PathRequiredSize: CValuesRef<*>?): UInt = memScoped { SetupPromptForDiskA(hwndParent?.getPointer(this), DialogTitle?.getPointer(this), DiskName?.getPointer(this), PathToSource?.getPointer(this), FileSought?.getPointer(this), TagFile?.getPointer(this), DiskPromptStyle, PathBuffer?.getPointer(this), PathBufferSize, PathRequiredSize?.getPointer(this)) }

fun SetupPromptForDiskW(hwndParent: CPointer<*>?, DialogTitle: CPointer<*>?, DiskName: CPointer<*>?, PathToSource: CPointer<*>?, FileSought: CPointer<*>?, TagFile: CPointer<*>?, DiskPromptStyle: UInt, PathBuffer: CPointer<*>?, PathBufferSize: UInt, PathRequiredSize: CPointer<*>?): UInt = proc(procs, 62, "SETUPAPI.dll", "SetupPromptForDiskW").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Int, Long, Int, Long) -> Int>>()!!(address(hwndParent), address(DialogTitle), address(DiskName), address(PathToSource), address(FileSought), address(TagFile), DiskPromptStyle.toInt(), address(PathBuffer), PathBufferSize.toInt(), address(PathRequiredSize)).toUInt()

fun SetupPromptForDiskW(hwndParent: CValuesRef<*>?, DialogTitle: CValuesRef<*>?, DiskName: CValuesRef<*>?, PathToSource: CValuesRef<*>?, FileSought: CValuesRef<*>?, TagFile: CValuesRef<*>?, DiskPromptStyle: UInt, PathBuffer: CValuesRef<*>?, PathBufferSize: UInt, PathRequiredSize: CValuesRef<*>?): UInt = memScoped { SetupPromptForDiskW(hwndParent?.getPointer(this), DialogTitle?.getPointer(this), DiskName?.getPointer(this), PathToSource?.getPointer(this), FileSought?.getPointer(this), TagFile?.getPointer(this), DiskPromptStyle, PathBuffer?.getPointer(this), PathBufferSize, PathRequiredSize?.getPointer(this)) }

fun SetupCopyErrorA(hwndParent: CPointer<*>?, DialogTitle: CPointer<*>?, DiskName: CPointer<*>?, PathToSource: CPointer<*>?, SourceFile: CPointer<*>?, TargetPathFile: CPointer<*>?, Win32ErrorCode: UInt, Style: UInt, PathBuffer: CPointer<*>?, PathBufferSize: UInt, PathRequiredSize: CPointer<*>?): UInt = proc(procs, 63, "SETUPAPI.dll", "SetupCopyErrorA").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Int, Int, Long, Int, Long) -> Int>>()!!(address(hwndParent), address(DialogTitle), address(DiskName), address(PathToSource), address(SourceFile), address(TargetPathFile), Win32ErrorCode.toInt(), Style.toInt(), address(PathBuffer), PathBufferSize.toInt(), address(PathRequiredSize)).toUInt()

fun SetupCopyErrorA(hwndParent: CValuesRef<*>?, DialogTitle: CValuesRef<*>?, DiskName: CValuesRef<*>?, PathToSource: CValuesRef<*>?, SourceFile: CValuesRef<*>?, TargetPathFile: CValuesRef<*>?, Win32ErrorCode: UInt, Style: UInt, PathBuffer: CValuesRef<*>?, PathBufferSize: UInt, PathRequiredSize: CValuesRef<*>?): UInt = memScoped { SetupCopyErrorA(hwndParent?.getPointer(this), DialogTitle?.getPointer(this), DiskName?.getPointer(this), PathToSource?.getPointer(this), SourceFile?.getPointer(this), TargetPathFile?.getPointer(this), Win32ErrorCode, Style, PathBuffer?.getPointer(this), PathBufferSize, PathRequiredSize?.getPointer(this)) }

fun SetupCopyErrorW(hwndParent: CPointer<*>?, DialogTitle: CPointer<*>?, DiskName: CPointer<*>?, PathToSource: CPointer<*>?, SourceFile: CPointer<*>?, TargetPathFile: CPointer<*>?, Win32ErrorCode: UInt, Style: UInt, PathBuffer: CPointer<*>?, PathBufferSize: UInt, PathRequiredSize: CPointer<*>?): UInt = proc(procs, 64, "SETUPAPI.dll", "SetupCopyErrorW").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Int, Int, Long, Int, Long) -> Int>>()!!(address(hwndParent), address(DialogTitle), address(DiskName), address(PathToSource), address(SourceFile), address(TargetPathFile), Win32ErrorCode.toInt(), Style.toInt(), address(PathBuffer), PathBufferSize.toInt(), address(PathRequiredSize)).toUInt()

fun SetupCopyErrorW(hwndParent: CValuesRef<*>?, DialogTitle: CValuesRef<*>?, DiskName: CValuesRef<*>?, PathToSource: CValuesRef<*>?, SourceFile: CValuesRef<*>?, TargetPathFile: CValuesRef<*>?, Win32ErrorCode: UInt, Style: UInt, PathBuffer: CValuesRef<*>?, PathBufferSize: UInt, PathRequiredSize: CValuesRef<*>?): UInt = memScoped { SetupCopyErrorW(hwndParent?.getPointer(this), DialogTitle?.getPointer(this), DiskName?.getPointer(this), PathToSource?.getPointer(this), SourceFile?.getPointer(this), TargetPathFile?.getPointer(this), Win32ErrorCode, Style, PathBuffer?.getPointer(this), PathBufferSize, PathRequiredSize?.getPointer(this)) }

fun SetupRenameErrorA(hwndParent: CPointer<*>?, DialogTitle: CPointer<*>?, SourceFile: CPointer<*>?, TargetFile: CPointer<*>?, Win32ErrorCode: UInt, Style: UInt): UInt = proc(procs, 65, "SETUPAPI.dll", "SetupRenameErrorA").toCPointer<CFunction<(Long, Long, Long, Long, Int, Int) -> Int>>()!!(address(hwndParent), address(DialogTitle), address(SourceFile), address(TargetFile), Win32ErrorCode.toInt(), Style.toInt()).toUInt()

fun SetupRenameErrorA(hwndParent: CValuesRef<*>?, DialogTitle: CValuesRef<*>?, SourceFile: CValuesRef<*>?, TargetFile: CValuesRef<*>?, Win32ErrorCode: UInt, Style: UInt): UInt = memScoped { SetupRenameErrorA(hwndParent?.getPointer(this), DialogTitle?.getPointer(this), SourceFile?.getPointer(this), TargetFile?.getPointer(this), Win32ErrorCode, Style) }

fun SetupRenameErrorW(hwndParent: CPointer<*>?, DialogTitle: CPointer<*>?, SourceFile: CPointer<*>?, TargetFile: CPointer<*>?, Win32ErrorCode: UInt, Style: UInt): UInt = proc(procs, 66, "SETUPAPI.dll", "SetupRenameErrorW").toCPointer<CFunction<(Long, Long, Long, Long, Int, Int) -> Int>>()!!(address(hwndParent), address(DialogTitle), address(SourceFile), address(TargetFile), Win32ErrorCode.toInt(), Style.toInt()).toUInt()

fun SetupRenameErrorW(hwndParent: CValuesRef<*>?, DialogTitle: CValuesRef<*>?, SourceFile: CValuesRef<*>?, TargetFile: CValuesRef<*>?, Win32ErrorCode: UInt, Style: UInt): UInt = memScoped { SetupRenameErrorW(hwndParent?.getPointer(this), DialogTitle?.getPointer(this), SourceFile?.getPointer(this), TargetFile?.getPointer(this), Win32ErrorCode, Style) }

fun SetupDeleteErrorA(hwndParent: CPointer<*>?, DialogTitle: CPointer<*>?, File: CPointer<*>?, Win32ErrorCode: UInt, Style: UInt): UInt = proc(procs, 67, "SETUPAPI.dll", "SetupDeleteErrorA").toCPointer<CFunction<(Long, Long, Long, Int, Int) -> Int>>()!!(address(hwndParent), address(DialogTitle), address(File), Win32ErrorCode.toInt(), Style.toInt()).toUInt()

fun SetupDeleteErrorA(hwndParent: CValuesRef<*>?, DialogTitle: CValuesRef<*>?, File: CValuesRef<*>?, Win32ErrorCode: UInt, Style: UInt): UInt = memScoped { SetupDeleteErrorA(hwndParent?.getPointer(this), DialogTitle?.getPointer(this), File?.getPointer(this), Win32ErrorCode, Style) }

fun SetupDeleteErrorW(hwndParent: CPointer<*>?, DialogTitle: CPointer<*>?, File: CPointer<*>?, Win32ErrorCode: UInt, Style: UInt): UInt = proc(procs, 68, "SETUPAPI.dll", "SetupDeleteErrorW").toCPointer<CFunction<(Long, Long, Long, Int, Int) -> Int>>()!!(address(hwndParent), address(DialogTitle), address(File), Win32ErrorCode.toInt(), Style.toInt()).toUInt()

fun SetupDeleteErrorW(hwndParent: CValuesRef<*>?, DialogTitle: CValuesRef<*>?, File: CValuesRef<*>?, Win32ErrorCode: UInt, Style: UInt): UInt = memScoped { SetupDeleteErrorW(hwndParent?.getPointer(this), DialogTitle?.getPointer(this), File?.getPointer(this), Win32ErrorCode, Style) }

fun SetupBackupErrorA(hwndParent: CPointer<*>?, DialogTitle: CPointer<*>?, SourceFile: CPointer<*>?, TargetFile: CPointer<*>?, Win32ErrorCode: UInt, Style: UInt): UInt = proc(procs, 69, "SETUPAPI.dll", "SetupBackupErrorA").toCPointer<CFunction<(Long, Long, Long, Long, Int, Int) -> Int>>()!!(address(hwndParent), address(DialogTitle), address(SourceFile), address(TargetFile), Win32ErrorCode.toInt(), Style.toInt()).toUInt()

fun SetupBackupErrorA(hwndParent: CValuesRef<*>?, DialogTitle: CValuesRef<*>?, SourceFile: CValuesRef<*>?, TargetFile: CValuesRef<*>?, Win32ErrorCode: UInt, Style: UInt): UInt = memScoped { SetupBackupErrorA(hwndParent?.getPointer(this), DialogTitle?.getPointer(this), SourceFile?.getPointer(this), TargetFile?.getPointer(this), Win32ErrorCode, Style) }

fun SetupBackupErrorW(hwndParent: CPointer<*>?, DialogTitle: CPointer<*>?, SourceFile: CPointer<*>?, TargetFile: CPointer<*>?, Win32ErrorCode: UInt, Style: UInt): UInt = proc(procs, 70, "SETUPAPI.dll", "SetupBackupErrorW").toCPointer<CFunction<(Long, Long, Long, Long, Int, Int) -> Int>>()!!(address(hwndParent), address(DialogTitle), address(SourceFile), address(TargetFile), Win32ErrorCode.toInt(), Style.toInt()).toUInt()

fun SetupBackupErrorW(hwndParent: CValuesRef<*>?, DialogTitle: CValuesRef<*>?, SourceFile: CValuesRef<*>?, TargetFile: CValuesRef<*>?, Win32ErrorCode: UInt, Style: UInt): UInt = memScoped { SetupBackupErrorW(hwndParent?.getPointer(this), DialogTitle?.getPointer(this), SourceFile?.getPointer(this), TargetFile?.getPointer(this), Win32ErrorCode, Style) }

fun SetupSetDirectoryIdA(InfHandle: CPointer<*>?, Id: UInt, Directory: CPointer<*>?): Int = proc(procs, 71, "SETUPAPI.dll", "SetupSetDirectoryIdA").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(InfHandle), Id.toInt(), address(Directory))

fun SetupSetDirectoryIdA(InfHandle: CValuesRef<*>?, Id: UInt, Directory: CValuesRef<*>?): Int = memScoped { SetupSetDirectoryIdA(InfHandle?.getPointer(this), Id, Directory?.getPointer(this)) }

fun SetupSetDirectoryIdW(InfHandle: CPointer<*>?, Id: UInt, Directory: CPointer<*>?): Int = proc(procs, 72, "SETUPAPI.dll", "SetupSetDirectoryIdW").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(InfHandle), Id.toInt(), address(Directory))

fun SetupSetDirectoryIdW(InfHandle: CValuesRef<*>?, Id: UInt, Directory: CValuesRef<*>?): Int = memScoped { SetupSetDirectoryIdW(InfHandle?.getPointer(this), Id, Directory?.getPointer(this)) }

fun SetupSetDirectoryIdExA(InfHandle: CPointer<*>?, Id: UInt, Directory: CPointer<*>?, Flags: UInt, Reserved1: UInt, Reserved2: CPointer<*>?): Int = proc(procs, 73, "SETUPAPI.dll", "SetupSetDirectoryIdExA").toCPointer<CFunction<(Long, Int, Long, Int, Int, Long) -> Int>>()!!(address(InfHandle), Id.toInt(), address(Directory), Flags.toInt(), Reserved1.toInt(), address(Reserved2))

fun SetupSetDirectoryIdExA(InfHandle: CValuesRef<*>?, Id: UInt, Directory: CValuesRef<*>?, Flags: UInt, Reserved1: UInt, Reserved2: CValuesRef<*>?): Int = memScoped { SetupSetDirectoryIdExA(InfHandle?.getPointer(this), Id, Directory?.getPointer(this), Flags, Reserved1, Reserved2?.getPointer(this)) }

fun SetupSetDirectoryIdExW(InfHandle: CPointer<*>?, Id: UInt, Directory: CPointer<*>?, Flags: UInt, Reserved1: UInt, Reserved2: CPointer<*>?): Int = proc(procs, 74, "SETUPAPI.dll", "SetupSetDirectoryIdExW").toCPointer<CFunction<(Long, Int, Long, Int, Int, Long) -> Int>>()!!(address(InfHandle), Id.toInt(), address(Directory), Flags.toInt(), Reserved1.toInt(), address(Reserved2))

fun SetupSetDirectoryIdExW(InfHandle: CValuesRef<*>?, Id: UInt, Directory: CValuesRef<*>?, Flags: UInt, Reserved1: UInt, Reserved2: CValuesRef<*>?): Int = memScoped { SetupSetDirectoryIdExW(InfHandle?.getPointer(this), Id, Directory?.getPointer(this), Flags, Reserved1, Reserved2?.getPointer(this)) }

fun SetupGetSourceInfoA(InfHandle: CPointer<*>?, SourceId: UInt, InfoDesired: UInt, ReturnBuffer: CPointer<*>?, ReturnBufferSize: UInt, RequiredSize: CPointer<*>?): Int = proc(procs, 75, "SETUPAPI.dll", "SetupGetSourceInfoA").toCPointer<CFunction<(Long, Int, Int, Long, Int, Long) -> Int>>()!!(address(InfHandle), SourceId.toInt(), InfoDesired.toInt(), address(ReturnBuffer), ReturnBufferSize.toInt(), address(RequiredSize))

fun SetupGetSourceInfoA(InfHandle: CValuesRef<*>?, SourceId: UInt, InfoDesired: UInt, ReturnBuffer: CValuesRef<*>?, ReturnBufferSize: UInt, RequiredSize: CValuesRef<*>?): Int = memScoped { SetupGetSourceInfoA(InfHandle?.getPointer(this), SourceId, InfoDesired, ReturnBuffer?.getPointer(this), ReturnBufferSize, RequiredSize?.getPointer(this)) }

fun SetupGetSourceInfoW(InfHandle: CPointer<*>?, SourceId: UInt, InfoDesired: UInt, ReturnBuffer: CPointer<*>?, ReturnBufferSize: UInt, RequiredSize: CPointer<*>?): Int = proc(procs, 76, "SETUPAPI.dll", "SetupGetSourceInfoW").toCPointer<CFunction<(Long, Int, Int, Long, Int, Long) -> Int>>()!!(address(InfHandle), SourceId.toInt(), InfoDesired.toInt(), address(ReturnBuffer), ReturnBufferSize.toInt(), address(RequiredSize))

fun SetupGetSourceInfoW(InfHandle: CValuesRef<*>?, SourceId: UInt, InfoDesired: UInt, ReturnBuffer: CValuesRef<*>?, ReturnBufferSize: UInt, RequiredSize: CValuesRef<*>?): Int = memScoped { SetupGetSourceInfoW(InfHandle?.getPointer(this), SourceId, InfoDesired, ReturnBuffer?.getPointer(this), ReturnBufferSize, RequiredSize?.getPointer(this)) }

fun SetupInstallFileA(InfHandle: CPointer<*>?, InfContext: CPointer<*>?, SourceFile: CPointer<*>?, SourcePathRoot: CPointer<*>?, DestinationName: CPointer<*>?, CopyStyle: UInt, CopyMsgHandler: CPointer<*>?, Context: CPointer<*>?): Int = proc(procs, 77, "SETUPAPI.dll", "SetupInstallFileA").toCPointer<CFunction<(Long, Long, Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(InfHandle), address(InfContext), address(SourceFile), address(SourcePathRoot), address(DestinationName), CopyStyle.toInt(), address(CopyMsgHandler), address(Context))

fun SetupInstallFileA(InfHandle: CValuesRef<*>?, InfContext: CValuesRef<*>?, SourceFile: CValuesRef<*>?, SourcePathRoot: CValuesRef<*>?, DestinationName: CValuesRef<*>?, CopyStyle: UInt, CopyMsgHandler: CValuesRef<*>?, Context: CValuesRef<*>?): Int = memScoped { SetupInstallFileA(InfHandle?.getPointer(this), InfContext?.getPointer(this), SourceFile?.getPointer(this), SourcePathRoot?.getPointer(this), DestinationName?.getPointer(this), CopyStyle, CopyMsgHandler?.getPointer(this), Context?.getPointer(this)) }

fun SetupInstallFileW(InfHandle: CPointer<*>?, InfContext: CPointer<*>?, SourceFile: CPointer<*>?, SourcePathRoot: CPointer<*>?, DestinationName: CPointer<*>?, CopyStyle: UInt, CopyMsgHandler: CPointer<*>?, Context: CPointer<*>?): Int = proc(procs, 78, "SETUPAPI.dll", "SetupInstallFileW").toCPointer<CFunction<(Long, Long, Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(InfHandle), address(InfContext), address(SourceFile), address(SourcePathRoot), address(DestinationName), CopyStyle.toInt(), address(CopyMsgHandler), address(Context))

fun SetupInstallFileW(InfHandle: CValuesRef<*>?, InfContext: CValuesRef<*>?, SourceFile: CValuesRef<*>?, SourcePathRoot: CValuesRef<*>?, DestinationName: CValuesRef<*>?, CopyStyle: UInt, CopyMsgHandler: CValuesRef<*>?, Context: CValuesRef<*>?): Int = memScoped { SetupInstallFileW(InfHandle?.getPointer(this), InfContext?.getPointer(this), SourceFile?.getPointer(this), SourcePathRoot?.getPointer(this), DestinationName?.getPointer(this), CopyStyle, CopyMsgHandler?.getPointer(this), Context?.getPointer(this)) }

fun SetupInstallFileExA(InfHandle: CPointer<*>?, InfContext: CPointer<*>?, SourceFile: CPointer<*>?, SourcePathRoot: CPointer<*>?, DestinationName: CPointer<*>?, CopyStyle: UInt, CopyMsgHandler: CPointer<*>?, Context: CPointer<*>?, FileWasInUse: CPointer<*>?): Int = proc(procs, 79, "SETUPAPI.dll", "SetupInstallFileExA").toCPointer<CFunction<(Long, Long, Long, Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(InfHandle), address(InfContext), address(SourceFile), address(SourcePathRoot), address(DestinationName), CopyStyle.toInt(), address(CopyMsgHandler), address(Context), address(FileWasInUse))

fun SetupInstallFileExA(InfHandle: CValuesRef<*>?, InfContext: CValuesRef<*>?, SourceFile: CValuesRef<*>?, SourcePathRoot: CValuesRef<*>?, DestinationName: CValuesRef<*>?, CopyStyle: UInt, CopyMsgHandler: CValuesRef<*>?, Context: CValuesRef<*>?, FileWasInUse: CValuesRef<*>?): Int = memScoped { SetupInstallFileExA(InfHandle?.getPointer(this), InfContext?.getPointer(this), SourceFile?.getPointer(this), SourcePathRoot?.getPointer(this), DestinationName?.getPointer(this), CopyStyle, CopyMsgHandler?.getPointer(this), Context?.getPointer(this), FileWasInUse?.getPointer(this)) }

fun SetupInstallFileExW(InfHandle: CPointer<*>?, InfContext: CPointer<*>?, SourceFile: CPointer<*>?, SourcePathRoot: CPointer<*>?, DestinationName: CPointer<*>?, CopyStyle: UInt, CopyMsgHandler: CPointer<*>?, Context: CPointer<*>?, FileWasInUse: CPointer<*>?): Int = proc(procs, 80, "SETUPAPI.dll", "SetupInstallFileExW").toCPointer<CFunction<(Long, Long, Long, Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(InfHandle), address(InfContext), address(SourceFile), address(SourcePathRoot), address(DestinationName), CopyStyle.toInt(), address(CopyMsgHandler), address(Context), address(FileWasInUse))

fun SetupInstallFileExW(InfHandle: CValuesRef<*>?, InfContext: CValuesRef<*>?, SourceFile: CValuesRef<*>?, SourcePathRoot: CValuesRef<*>?, DestinationName: CValuesRef<*>?, CopyStyle: UInt, CopyMsgHandler: CValuesRef<*>?, Context: CValuesRef<*>?, FileWasInUse: CValuesRef<*>?): Int = memScoped { SetupInstallFileExW(InfHandle?.getPointer(this), InfContext?.getPointer(this), SourceFile?.getPointer(this), SourcePathRoot?.getPointer(this), DestinationName?.getPointer(this), CopyStyle, CopyMsgHandler?.getPointer(this), Context?.getPointer(this), FileWasInUse?.getPointer(this)) }

fun SetupOpenFileQueue(): COpaquePointer? = proc(procs, 81, "SETUPAPI.dll", "SetupOpenFileQueue").toCPointer<CFunction<() -> Long>>()!!().toCPointer<COpaque>()

fun SetupCloseFileQueue(QueueHandle: CPointer<*>?): Int = proc(procs, 82, "SETUPAPI.dll", "SetupCloseFileQueue").toCPointer<CFunction<(Long) -> Int>>()!!(address(QueueHandle))

fun SetupCloseFileQueue(QueueHandle: CValuesRef<*>?): Int = memScoped { SetupCloseFileQueue(QueueHandle?.getPointer(this)) }

fun SetupSetFileQueueAlternatePlatformA(QueueHandle: CPointer<*>?, AlternatePlatformInfo: CPointer<*>?, AlternateDefaultCatalogFile: CPointer<*>?): Int = proc(procs, 83, "SETUPAPI.dll", "SetupSetFileQueueAlternatePlatformA").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(QueueHandle), address(AlternatePlatformInfo), address(AlternateDefaultCatalogFile))

fun SetupSetFileQueueAlternatePlatformA(QueueHandle: CValuesRef<*>?, AlternatePlatformInfo: CValuesRef<*>?, AlternateDefaultCatalogFile: CValuesRef<*>?): Int = memScoped { SetupSetFileQueueAlternatePlatformA(QueueHandle?.getPointer(this), AlternatePlatformInfo?.getPointer(this), AlternateDefaultCatalogFile?.getPointer(this)) }

fun SetupSetFileQueueAlternatePlatformW(QueueHandle: CPointer<*>?, AlternatePlatformInfo: CPointer<*>?, AlternateDefaultCatalogFile: CPointer<*>?): Int = proc(procs, 84, "SETUPAPI.dll", "SetupSetFileQueueAlternatePlatformW").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(QueueHandle), address(AlternatePlatformInfo), address(AlternateDefaultCatalogFile))

fun SetupSetFileQueueAlternatePlatformW(QueueHandle: CValuesRef<*>?, AlternatePlatformInfo: CValuesRef<*>?, AlternateDefaultCatalogFile: CValuesRef<*>?): Int = memScoped { SetupSetFileQueueAlternatePlatformW(QueueHandle?.getPointer(this), AlternatePlatformInfo?.getPointer(this), AlternateDefaultCatalogFile?.getPointer(this)) }

fun SetupSetPlatformPathOverrideA(Override: CPointer<*>?): Int = proc(procs, 85, "SETUPAPI.dll", "SetupSetPlatformPathOverrideA").toCPointer<CFunction<(Long) -> Int>>()!!(address(Override))

fun SetupSetPlatformPathOverrideA(Override: CValuesRef<*>?): Int = memScoped { SetupSetPlatformPathOverrideA(Override?.getPointer(this)) }

fun SetupSetPlatformPathOverrideW(Override: CPointer<*>?): Int = proc(procs, 86, "SETUPAPI.dll", "SetupSetPlatformPathOverrideW").toCPointer<CFunction<(Long) -> Int>>()!!(address(Override))

fun SetupSetPlatformPathOverrideW(Override: CValuesRef<*>?): Int = memScoped { SetupSetPlatformPathOverrideW(Override?.getPointer(this)) }

fun SetupQueueCopyA(QueueHandle: CPointer<*>?, SourceRootPath: CPointer<*>?, SourcePath: CPointer<*>?, SourceFilename: CPointer<*>?, SourceDescription: CPointer<*>?, SourceTagfile: CPointer<*>?, TargetDirectory: CPointer<*>?, TargetFilename: CPointer<*>?, CopyStyle: UInt): Int = proc(procs, 87, "SETUPAPI.dll", "SetupQueueCopyA").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long, Long, Int) -> Int>>()!!(address(QueueHandle), address(SourceRootPath), address(SourcePath), address(SourceFilename), address(SourceDescription), address(SourceTagfile), address(TargetDirectory), address(TargetFilename), CopyStyle.toInt())

fun SetupQueueCopyA(QueueHandle: CValuesRef<*>?, SourceRootPath: CValuesRef<*>?, SourcePath: CValuesRef<*>?, SourceFilename: CValuesRef<*>?, SourceDescription: CValuesRef<*>?, SourceTagfile: CValuesRef<*>?, TargetDirectory: CValuesRef<*>?, TargetFilename: CValuesRef<*>?, CopyStyle: UInt): Int = memScoped { SetupQueueCopyA(QueueHandle?.getPointer(this), SourceRootPath?.getPointer(this), SourcePath?.getPointer(this), SourceFilename?.getPointer(this), SourceDescription?.getPointer(this), SourceTagfile?.getPointer(this), TargetDirectory?.getPointer(this), TargetFilename?.getPointer(this), CopyStyle) }

fun SetupQueueCopyW(QueueHandle: CPointer<*>?, SourceRootPath: CPointer<*>?, SourcePath: CPointer<*>?, SourceFilename: CPointer<*>?, SourceDescription: CPointer<*>?, SourceTagfile: CPointer<*>?, TargetDirectory: CPointer<*>?, TargetFilename: CPointer<*>?, CopyStyle: UInt): Int = proc(procs, 88, "SETUPAPI.dll", "SetupQueueCopyW").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long, Long, Int) -> Int>>()!!(address(QueueHandle), address(SourceRootPath), address(SourcePath), address(SourceFilename), address(SourceDescription), address(SourceTagfile), address(TargetDirectory), address(TargetFilename), CopyStyle.toInt())

fun SetupQueueCopyW(QueueHandle: CValuesRef<*>?, SourceRootPath: CValuesRef<*>?, SourcePath: CValuesRef<*>?, SourceFilename: CValuesRef<*>?, SourceDescription: CValuesRef<*>?, SourceTagfile: CValuesRef<*>?, TargetDirectory: CValuesRef<*>?, TargetFilename: CValuesRef<*>?, CopyStyle: UInt): Int = memScoped { SetupQueueCopyW(QueueHandle?.getPointer(this), SourceRootPath?.getPointer(this), SourcePath?.getPointer(this), SourceFilename?.getPointer(this), SourceDescription?.getPointer(this), SourceTagfile?.getPointer(this), TargetDirectory?.getPointer(this), TargetFilename?.getPointer(this), CopyStyle) }

fun SetupQueueCopyIndirectA(CopyParams: CPointer<*>?): Int = proc(procs, 89, "SETUPAPI.dll", "SetupQueueCopyIndirectA").toCPointer<CFunction<(Long) -> Int>>()!!(address(CopyParams))

fun SetupQueueCopyIndirectA(CopyParams: CValuesRef<*>?): Int = memScoped { SetupQueueCopyIndirectA(CopyParams?.getPointer(this)) }

fun SetupQueueCopyIndirectW(CopyParams: CPointer<*>?): Int = proc(procs, 90, "SETUPAPI.dll", "SetupQueueCopyIndirectW").toCPointer<CFunction<(Long) -> Int>>()!!(address(CopyParams))

fun SetupQueueCopyIndirectW(CopyParams: CValuesRef<*>?): Int = memScoped { SetupQueueCopyIndirectW(CopyParams?.getPointer(this)) }

fun SetupQueueDefaultCopyA(QueueHandle: CPointer<*>?, InfHandle: CPointer<*>?, SourceRootPath: CPointer<*>?, SourceFilename: CPointer<*>?, TargetFilename: CPointer<*>?, CopyStyle: UInt): Int = proc(procs, 91, "SETUPAPI.dll", "SetupQueueDefaultCopyA").toCPointer<CFunction<(Long, Long, Long, Long, Long, Int) -> Int>>()!!(address(QueueHandle), address(InfHandle), address(SourceRootPath), address(SourceFilename), address(TargetFilename), CopyStyle.toInt())

fun SetupQueueDefaultCopyA(QueueHandle: CValuesRef<*>?, InfHandle: CValuesRef<*>?, SourceRootPath: CValuesRef<*>?, SourceFilename: CValuesRef<*>?, TargetFilename: CValuesRef<*>?, CopyStyle: UInt): Int = memScoped { SetupQueueDefaultCopyA(QueueHandle?.getPointer(this), InfHandle?.getPointer(this), SourceRootPath?.getPointer(this), SourceFilename?.getPointer(this), TargetFilename?.getPointer(this), CopyStyle) }

fun SetupQueueDefaultCopyW(QueueHandle: CPointer<*>?, InfHandle: CPointer<*>?, SourceRootPath: CPointer<*>?, SourceFilename: CPointer<*>?, TargetFilename: CPointer<*>?, CopyStyle: UInt): Int = proc(procs, 92, "SETUPAPI.dll", "SetupQueueDefaultCopyW").toCPointer<CFunction<(Long, Long, Long, Long, Long, Int) -> Int>>()!!(address(QueueHandle), address(InfHandle), address(SourceRootPath), address(SourceFilename), address(TargetFilename), CopyStyle.toInt())

fun SetupQueueDefaultCopyW(QueueHandle: CValuesRef<*>?, InfHandle: CValuesRef<*>?, SourceRootPath: CValuesRef<*>?, SourceFilename: CValuesRef<*>?, TargetFilename: CValuesRef<*>?, CopyStyle: UInt): Int = memScoped { SetupQueueDefaultCopyW(QueueHandle?.getPointer(this), InfHandle?.getPointer(this), SourceRootPath?.getPointer(this), SourceFilename?.getPointer(this), TargetFilename?.getPointer(this), CopyStyle) }

fun SetupQueueCopySectionA(QueueHandle: CPointer<*>?, SourceRootPath: CPointer<*>?, InfHandle: CPointer<*>?, ListInfHandle: CPointer<*>?, Section: CPointer<*>?, CopyStyle: UInt): Int = proc(procs, 93, "SETUPAPI.dll", "SetupQueueCopySectionA").toCPointer<CFunction<(Long, Long, Long, Long, Long, Int) -> Int>>()!!(address(QueueHandle), address(SourceRootPath), address(InfHandle), address(ListInfHandle), address(Section), CopyStyle.toInt())

fun SetupQueueCopySectionA(QueueHandle: CValuesRef<*>?, SourceRootPath: CValuesRef<*>?, InfHandle: CValuesRef<*>?, ListInfHandle: CValuesRef<*>?, Section: CValuesRef<*>?, CopyStyle: UInt): Int = memScoped { SetupQueueCopySectionA(QueueHandle?.getPointer(this), SourceRootPath?.getPointer(this), InfHandle?.getPointer(this), ListInfHandle?.getPointer(this), Section?.getPointer(this), CopyStyle) }

fun SetupQueueCopySectionW(QueueHandle: CPointer<*>?, SourceRootPath: CPointer<*>?, InfHandle: CPointer<*>?, ListInfHandle: CPointer<*>?, Section: CPointer<*>?, CopyStyle: UInt): Int = proc(procs, 94, "SETUPAPI.dll", "SetupQueueCopySectionW").toCPointer<CFunction<(Long, Long, Long, Long, Long, Int) -> Int>>()!!(address(QueueHandle), address(SourceRootPath), address(InfHandle), address(ListInfHandle), address(Section), CopyStyle.toInt())

fun SetupQueueCopySectionW(QueueHandle: CValuesRef<*>?, SourceRootPath: CValuesRef<*>?, InfHandle: CValuesRef<*>?, ListInfHandle: CValuesRef<*>?, Section: CValuesRef<*>?, CopyStyle: UInt): Int = memScoped { SetupQueueCopySectionW(QueueHandle?.getPointer(this), SourceRootPath?.getPointer(this), InfHandle?.getPointer(this), ListInfHandle?.getPointer(this), Section?.getPointer(this), CopyStyle) }

fun SetupQueueDeleteA(QueueHandle: CPointer<*>?, PathPart1: CPointer<*>?, PathPart2: CPointer<*>?): Int = proc(procs, 95, "SETUPAPI.dll", "SetupQueueDeleteA").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(QueueHandle), address(PathPart1), address(PathPart2))

fun SetupQueueDeleteA(QueueHandle: CValuesRef<*>?, PathPart1: CValuesRef<*>?, PathPart2: CValuesRef<*>?): Int = memScoped { SetupQueueDeleteA(QueueHandle?.getPointer(this), PathPart1?.getPointer(this), PathPart2?.getPointer(this)) }

fun SetupQueueDeleteW(QueueHandle: CPointer<*>?, PathPart1: CPointer<*>?, PathPart2: CPointer<*>?): Int = proc(procs, 96, "SETUPAPI.dll", "SetupQueueDeleteW").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(QueueHandle), address(PathPart1), address(PathPart2))

fun SetupQueueDeleteW(QueueHandle: CValuesRef<*>?, PathPart1: CValuesRef<*>?, PathPart2: CValuesRef<*>?): Int = memScoped { SetupQueueDeleteW(QueueHandle?.getPointer(this), PathPart1?.getPointer(this), PathPart2?.getPointer(this)) }

fun SetupQueueDeleteSectionA(QueueHandle: CPointer<*>?, InfHandle: CPointer<*>?, ListInfHandle: CPointer<*>?, Section: CPointer<*>?): Int = proc(procs, 97, "SETUPAPI.dll", "SetupQueueDeleteSectionA").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(QueueHandle), address(InfHandle), address(ListInfHandle), address(Section))

fun SetupQueueDeleteSectionA(QueueHandle: CValuesRef<*>?, InfHandle: CValuesRef<*>?, ListInfHandle: CValuesRef<*>?, Section: CValuesRef<*>?): Int = memScoped { SetupQueueDeleteSectionA(QueueHandle?.getPointer(this), InfHandle?.getPointer(this), ListInfHandle?.getPointer(this), Section?.getPointer(this)) }

fun SetupQueueDeleteSectionW(QueueHandle: CPointer<*>?, InfHandle: CPointer<*>?, ListInfHandle: CPointer<*>?, Section: CPointer<*>?): Int = proc(procs, 98, "SETUPAPI.dll", "SetupQueueDeleteSectionW").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(QueueHandle), address(InfHandle), address(ListInfHandle), address(Section))

fun SetupQueueDeleteSectionW(QueueHandle: CValuesRef<*>?, InfHandle: CValuesRef<*>?, ListInfHandle: CValuesRef<*>?, Section: CValuesRef<*>?): Int = memScoped { SetupQueueDeleteSectionW(QueueHandle?.getPointer(this), InfHandle?.getPointer(this), ListInfHandle?.getPointer(this), Section?.getPointer(this)) }

fun SetupQueueRenameA(QueueHandle: CPointer<*>?, SourcePath: CPointer<*>?, SourceFilename: CPointer<*>?, TargetPath: CPointer<*>?, TargetFilename: CPointer<*>?): Int = proc(procs, 99, "SETUPAPI.dll", "SetupQueueRenameA").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(QueueHandle), address(SourcePath), address(SourceFilename), address(TargetPath), address(TargetFilename))

fun SetupQueueRenameA(QueueHandle: CValuesRef<*>?, SourcePath: CValuesRef<*>?, SourceFilename: CValuesRef<*>?, TargetPath: CValuesRef<*>?, TargetFilename: CValuesRef<*>?): Int = memScoped { SetupQueueRenameA(QueueHandle?.getPointer(this), SourcePath?.getPointer(this), SourceFilename?.getPointer(this), TargetPath?.getPointer(this), TargetFilename?.getPointer(this)) }

fun SetupQueueRenameW(QueueHandle: CPointer<*>?, SourcePath: CPointer<*>?, SourceFilename: CPointer<*>?, TargetPath: CPointer<*>?, TargetFilename: CPointer<*>?): Int = proc(procs, 100, "SETUPAPI.dll", "SetupQueueRenameW").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(QueueHandle), address(SourcePath), address(SourceFilename), address(TargetPath), address(TargetFilename))

fun SetupQueueRenameW(QueueHandle: CValuesRef<*>?, SourcePath: CValuesRef<*>?, SourceFilename: CValuesRef<*>?, TargetPath: CValuesRef<*>?, TargetFilename: CValuesRef<*>?): Int = memScoped { SetupQueueRenameW(QueueHandle?.getPointer(this), SourcePath?.getPointer(this), SourceFilename?.getPointer(this), TargetPath?.getPointer(this), TargetFilename?.getPointer(this)) }

fun SetupQueueRenameSectionA(QueueHandle: CPointer<*>?, InfHandle: CPointer<*>?, ListInfHandle: CPointer<*>?, Section: CPointer<*>?): Int = proc(procs, 101, "SETUPAPI.dll", "SetupQueueRenameSectionA").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(QueueHandle), address(InfHandle), address(ListInfHandle), address(Section))

fun SetupQueueRenameSectionA(QueueHandle: CValuesRef<*>?, InfHandle: CValuesRef<*>?, ListInfHandle: CValuesRef<*>?, Section: CValuesRef<*>?): Int = memScoped { SetupQueueRenameSectionA(QueueHandle?.getPointer(this), InfHandle?.getPointer(this), ListInfHandle?.getPointer(this), Section?.getPointer(this)) }

fun SetupQueueRenameSectionW(QueueHandle: CPointer<*>?, InfHandle: CPointer<*>?, ListInfHandle: CPointer<*>?, Section: CPointer<*>?): Int = proc(procs, 102, "SETUPAPI.dll", "SetupQueueRenameSectionW").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(QueueHandle), address(InfHandle), address(ListInfHandle), address(Section))

fun SetupQueueRenameSectionW(QueueHandle: CValuesRef<*>?, InfHandle: CValuesRef<*>?, ListInfHandle: CValuesRef<*>?, Section: CValuesRef<*>?): Int = memScoped { SetupQueueRenameSectionW(QueueHandle?.getPointer(this), InfHandle?.getPointer(this), ListInfHandle?.getPointer(this), Section?.getPointer(this)) }

fun SetupCommitFileQueueA(Owner: CPointer<*>?, QueueHandle: CPointer<*>?, MsgHandler: CPointer<*>?, Context: CPointer<*>?): Int = proc(procs, 103, "SETUPAPI.dll", "SetupCommitFileQueueA").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(Owner), address(QueueHandle), address(MsgHandler), address(Context))

fun SetupCommitFileQueueA(Owner: CValuesRef<*>?, QueueHandle: CValuesRef<*>?, MsgHandler: CValuesRef<*>?, Context: CValuesRef<*>?): Int = memScoped { SetupCommitFileQueueA(Owner?.getPointer(this), QueueHandle?.getPointer(this), MsgHandler?.getPointer(this), Context?.getPointer(this)) }

fun SetupCommitFileQueueW(Owner: CPointer<*>?, QueueHandle: CPointer<*>?, MsgHandler: CPointer<*>?, Context: CPointer<*>?): Int = proc(procs, 104, "SETUPAPI.dll", "SetupCommitFileQueueW").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(Owner), address(QueueHandle), address(MsgHandler), address(Context))

fun SetupCommitFileQueueW(Owner: CValuesRef<*>?, QueueHandle: CValuesRef<*>?, MsgHandler: CValuesRef<*>?, Context: CValuesRef<*>?): Int = memScoped { SetupCommitFileQueueW(Owner?.getPointer(this), QueueHandle?.getPointer(this), MsgHandler?.getPointer(this), Context?.getPointer(this)) }

fun SetupScanFileQueueA(FileQueue: CPointer<*>?, Flags: UInt, Window: CPointer<*>?, CallbackRoutine: CPointer<*>?, CallbackContext: CPointer<*>?, Result: CPointer<*>?): Int = proc(procs, 105, "SETUPAPI.dll", "SetupScanFileQueueA").toCPointer<CFunction<(Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(FileQueue), Flags.toInt(), address(Window), address(CallbackRoutine), address(CallbackContext), address(Result))

fun SetupScanFileQueueA(FileQueue: CValuesRef<*>?, Flags: UInt, Window: CValuesRef<*>?, CallbackRoutine: CValuesRef<*>?, CallbackContext: CValuesRef<*>?, Result: CValuesRef<*>?): Int = memScoped { SetupScanFileQueueA(FileQueue?.getPointer(this), Flags, Window?.getPointer(this), CallbackRoutine?.getPointer(this), CallbackContext?.getPointer(this), Result?.getPointer(this)) }

fun SetupScanFileQueueW(FileQueue: CPointer<*>?, Flags: UInt, Window: CPointer<*>?, CallbackRoutine: CPointer<*>?, CallbackContext: CPointer<*>?, Result: CPointer<*>?): Int = proc(procs, 106, "SETUPAPI.dll", "SetupScanFileQueueW").toCPointer<CFunction<(Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(FileQueue), Flags.toInt(), address(Window), address(CallbackRoutine), address(CallbackContext), address(Result))

fun SetupScanFileQueueW(FileQueue: CValuesRef<*>?, Flags: UInt, Window: CValuesRef<*>?, CallbackRoutine: CValuesRef<*>?, CallbackContext: CValuesRef<*>?, Result: CValuesRef<*>?): Int = memScoped { SetupScanFileQueueW(FileQueue?.getPointer(this), Flags, Window?.getPointer(this), CallbackRoutine?.getPointer(this), CallbackContext?.getPointer(this), Result?.getPointer(this)) }

fun SetupGetFileQueueCount(FileQueue: CPointer<*>?, SubQueueFileOp: UInt, NumOperations: CPointer<*>?): Int = proc(procs, 107, "SETUPAPI.dll", "SetupGetFileQueueCount").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(FileQueue), SubQueueFileOp.toInt(), address(NumOperations))

fun SetupGetFileQueueCount(FileQueue: CValuesRef<*>?, SubQueueFileOp: UInt, NumOperations: CValuesRef<*>?): Int = memScoped { SetupGetFileQueueCount(FileQueue?.getPointer(this), SubQueueFileOp, NumOperations?.getPointer(this)) }

fun SetupGetFileQueueFlags(FileQueue: CPointer<*>?, Flags: CPointer<*>?): Int = proc(procs, 108, "SETUPAPI.dll", "SetupGetFileQueueFlags").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(FileQueue), address(Flags))

fun SetupGetFileQueueFlags(FileQueue: CValuesRef<*>?, Flags: CValuesRef<*>?): Int = memScoped { SetupGetFileQueueFlags(FileQueue?.getPointer(this), Flags?.getPointer(this)) }

fun SetupSetFileQueueFlags(FileQueue: CPointer<*>?, FlagMask: UInt, Flags: UInt): Int = proc(procs, 109, "SETUPAPI.dll", "SetupSetFileQueueFlags").toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(FileQueue), FlagMask.toInt(), Flags.toInt())

fun SetupSetFileQueueFlags(FileQueue: CValuesRef<*>?, FlagMask: UInt, Flags: UInt): Int = memScoped { SetupSetFileQueueFlags(FileQueue?.getPointer(this), FlagMask, Flags) }

fun SetupCopyOEMInfA(SourceInfFileName: CPointer<*>?, OEMSourceMediaLocation: CPointer<*>?, OEMSourceMediaType: UInt, CopyStyle: UInt, DestinationInfFileName: CPointer<*>?, DestinationInfFileNameSize: UInt, RequiredSize: CPointer<*>?, DestinationInfFileNameComponent: CPointer<*>?): Int = proc(procs, 110, "SETUPAPI.dll", "SetupCopyOEMInfA").toCPointer<CFunction<(Long, Long, Int, Int, Long, Int, Long, Long) -> Int>>()!!(address(SourceInfFileName), address(OEMSourceMediaLocation), OEMSourceMediaType.toInt(), CopyStyle.toInt(), address(DestinationInfFileName), DestinationInfFileNameSize.toInt(), address(RequiredSize), address(DestinationInfFileNameComponent))

fun SetupCopyOEMInfA(SourceInfFileName: CValuesRef<*>?, OEMSourceMediaLocation: CValuesRef<*>?, OEMSourceMediaType: UInt, CopyStyle: UInt, DestinationInfFileName: CValuesRef<*>?, DestinationInfFileNameSize: UInt, RequiredSize: CValuesRef<*>?, DestinationInfFileNameComponent: CValuesRef<*>?): Int = memScoped { SetupCopyOEMInfA(SourceInfFileName?.getPointer(this), OEMSourceMediaLocation?.getPointer(this), OEMSourceMediaType, CopyStyle, DestinationInfFileName?.getPointer(this), DestinationInfFileNameSize, RequiredSize?.getPointer(this), DestinationInfFileNameComponent?.getPointer(this)) }

fun SetupCopyOEMInfW(SourceInfFileName: CPointer<*>?, OEMSourceMediaLocation: CPointer<*>?, OEMSourceMediaType: UInt, CopyStyle: UInt, DestinationInfFileName: CPointer<*>?, DestinationInfFileNameSize: UInt, RequiredSize: CPointer<*>?, DestinationInfFileNameComponent: CPointer<*>?): Int = proc(procs, 111, "SETUPAPI.dll", "SetupCopyOEMInfW").toCPointer<CFunction<(Long, Long, Int, Int, Long, Int, Long, Long) -> Int>>()!!(address(SourceInfFileName), address(OEMSourceMediaLocation), OEMSourceMediaType.toInt(), CopyStyle.toInt(), address(DestinationInfFileName), DestinationInfFileNameSize.toInt(), address(RequiredSize), address(DestinationInfFileNameComponent))

fun SetupCopyOEMInfW(SourceInfFileName: CValuesRef<*>?, OEMSourceMediaLocation: CValuesRef<*>?, OEMSourceMediaType: UInt, CopyStyle: UInt, DestinationInfFileName: CValuesRef<*>?, DestinationInfFileNameSize: UInt, RequiredSize: CValuesRef<*>?, DestinationInfFileNameComponent: CValuesRef<*>?): Int = memScoped { SetupCopyOEMInfW(SourceInfFileName?.getPointer(this), OEMSourceMediaLocation?.getPointer(this), OEMSourceMediaType, CopyStyle, DestinationInfFileName?.getPointer(this), DestinationInfFileNameSize, RequiredSize?.getPointer(this), DestinationInfFileNameComponent?.getPointer(this)) }

fun SetupUninstallOEMInfA(InfFileName: CPointer<*>?, Flags: UInt, Reserved: CPointer<*>?): Int = proc(procs, 112, "SETUPAPI.dll", "SetupUninstallOEMInfA").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(InfFileName), Flags.toInt(), address(Reserved))

fun SetupUninstallOEMInfA(InfFileName: CValuesRef<*>?, Flags: UInt, Reserved: CValuesRef<*>?): Int = memScoped { SetupUninstallOEMInfA(InfFileName?.getPointer(this), Flags, Reserved?.getPointer(this)) }

fun SetupUninstallOEMInfW(InfFileName: CPointer<*>?, Flags: UInt, Reserved: CPointer<*>?): Int = proc(procs, 113, "SETUPAPI.dll", "SetupUninstallOEMInfW").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(InfFileName), Flags.toInt(), address(Reserved))

fun SetupUninstallOEMInfW(InfFileName: CValuesRef<*>?, Flags: UInt, Reserved: CValuesRef<*>?): Int = memScoped { SetupUninstallOEMInfW(InfFileName?.getPointer(this), Flags, Reserved?.getPointer(this)) }

fun SetupUninstallNewlyCopiedInfs(FileQueue: CPointer<*>?, Flags: UInt, Reserved: CPointer<*>?): Int = proc(procs, 114, "SETUPAPI.dll", "SetupUninstallNewlyCopiedInfs").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(FileQueue), Flags.toInt(), address(Reserved))

fun SetupUninstallNewlyCopiedInfs(FileQueue: CValuesRef<*>?, Flags: UInt, Reserved: CValuesRef<*>?): Int = memScoped { SetupUninstallNewlyCopiedInfs(FileQueue?.getPointer(this), Flags, Reserved?.getPointer(this)) }

fun SetupCreateDiskSpaceListA(Reserved1: CPointer<*>?, Reserved2: UInt, Flags: UInt): COpaquePointer? = proc(procs, 115, "SETUPAPI.dll", "SetupCreateDiskSpaceListA").toCPointer<CFunction<(Long, Int, Int) -> Long>>()!!(address(Reserved1), Reserved2.toInt(), Flags.toInt()).toCPointer<COpaque>()

fun SetupCreateDiskSpaceListA(Reserved1: CValuesRef<*>?, Reserved2: UInt, Flags: UInt): COpaquePointer? = memScoped { SetupCreateDiskSpaceListA(Reserved1?.getPointer(this), Reserved2, Flags) }

fun SetupCreateDiskSpaceListW(Reserved1: CPointer<*>?, Reserved2: UInt, Flags: UInt): COpaquePointer? = proc(procs, 116, "SETUPAPI.dll", "SetupCreateDiskSpaceListW").toCPointer<CFunction<(Long, Int, Int) -> Long>>()!!(address(Reserved1), Reserved2.toInt(), Flags.toInt()).toCPointer<COpaque>()

fun SetupCreateDiskSpaceListW(Reserved1: CValuesRef<*>?, Reserved2: UInt, Flags: UInt): COpaquePointer? = memScoped { SetupCreateDiskSpaceListW(Reserved1?.getPointer(this), Reserved2, Flags) }

fun SetupDuplicateDiskSpaceListA(DiskSpace: CPointer<*>?, Reserved1: CPointer<*>?, Reserved2: UInt, Flags: UInt): COpaquePointer? = proc(procs, 117, "SETUPAPI.dll", "SetupDuplicateDiskSpaceListA").toCPointer<CFunction<(Long, Long, Int, Int) -> Long>>()!!(address(DiskSpace), address(Reserved1), Reserved2.toInt(), Flags.toInt()).toCPointer<COpaque>()

fun SetupDuplicateDiskSpaceListA(DiskSpace: CValuesRef<*>?, Reserved1: CValuesRef<*>?, Reserved2: UInt, Flags: UInt): COpaquePointer? = memScoped { SetupDuplicateDiskSpaceListA(DiskSpace?.getPointer(this), Reserved1?.getPointer(this), Reserved2, Flags) }

fun SetupDuplicateDiskSpaceListW(DiskSpace: CPointer<*>?, Reserved1: CPointer<*>?, Reserved2: UInt, Flags: UInt): COpaquePointer? = proc(procs, 118, "SETUPAPI.dll", "SetupDuplicateDiskSpaceListW").toCPointer<CFunction<(Long, Long, Int, Int) -> Long>>()!!(address(DiskSpace), address(Reserved1), Reserved2.toInt(), Flags.toInt()).toCPointer<COpaque>()

fun SetupDuplicateDiskSpaceListW(DiskSpace: CValuesRef<*>?, Reserved1: CValuesRef<*>?, Reserved2: UInt, Flags: UInt): COpaquePointer? = memScoped { SetupDuplicateDiskSpaceListW(DiskSpace?.getPointer(this), Reserved1?.getPointer(this), Reserved2, Flags) }

fun SetupDestroyDiskSpaceList(DiskSpace: CPointer<*>?): Int = proc(procs, 119, "SETUPAPI.dll", "SetupDestroyDiskSpaceList").toCPointer<CFunction<(Long) -> Int>>()!!(address(DiskSpace))

fun SetupDestroyDiskSpaceList(DiskSpace: CValuesRef<*>?): Int = memScoped { SetupDestroyDiskSpaceList(DiskSpace?.getPointer(this)) }

fun SetupQueryDrivesInDiskSpaceListA(DiskSpace: CPointer<*>?, ReturnBuffer: CPointer<*>?, ReturnBufferSize: UInt, RequiredSize: CPointer<*>?): Int = proc(procs, 120, "SETUPAPI.dll", "SetupQueryDrivesInDiskSpaceListA").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(DiskSpace), address(ReturnBuffer), ReturnBufferSize.toInt(), address(RequiredSize))

fun SetupQueryDrivesInDiskSpaceListA(DiskSpace: CValuesRef<*>?, ReturnBuffer: CValuesRef<*>?, ReturnBufferSize: UInt, RequiredSize: CValuesRef<*>?): Int = memScoped { SetupQueryDrivesInDiskSpaceListA(DiskSpace?.getPointer(this), ReturnBuffer?.getPointer(this), ReturnBufferSize, RequiredSize?.getPointer(this)) }

fun SetupQueryDrivesInDiskSpaceListW(DiskSpace: CPointer<*>?, ReturnBuffer: CPointer<*>?, ReturnBufferSize: UInt, RequiredSize: CPointer<*>?): Int = proc(procs, 121, "SETUPAPI.dll", "SetupQueryDrivesInDiskSpaceListW").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(DiskSpace), address(ReturnBuffer), ReturnBufferSize.toInt(), address(RequiredSize))

fun SetupQueryDrivesInDiskSpaceListW(DiskSpace: CValuesRef<*>?, ReturnBuffer: CValuesRef<*>?, ReturnBufferSize: UInt, RequiredSize: CValuesRef<*>?): Int = memScoped { SetupQueryDrivesInDiskSpaceListW(DiskSpace?.getPointer(this), ReturnBuffer?.getPointer(this), ReturnBufferSize, RequiredSize?.getPointer(this)) }

fun SetupQuerySpaceRequiredOnDriveA(DiskSpace: CPointer<*>?, DriveSpec: CPointer<*>?, SpaceRequired: CPointer<*>?, Reserved1: CPointer<*>?, Reserved2: UInt): Int = proc(procs, 122, "SETUPAPI.dll", "SetupQuerySpaceRequiredOnDriveA").toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Int>>()!!(address(DiskSpace), address(DriveSpec), address(SpaceRequired), address(Reserved1), Reserved2.toInt())

fun SetupQuerySpaceRequiredOnDriveA(DiskSpace: CValuesRef<*>?, DriveSpec: CValuesRef<*>?, SpaceRequired: CValuesRef<*>?, Reserved1: CValuesRef<*>?, Reserved2: UInt): Int = memScoped { SetupQuerySpaceRequiredOnDriveA(DiskSpace?.getPointer(this), DriveSpec?.getPointer(this), SpaceRequired?.getPointer(this), Reserved1?.getPointer(this), Reserved2) }

fun SetupQuerySpaceRequiredOnDriveW(DiskSpace: CPointer<*>?, DriveSpec: CPointer<*>?, SpaceRequired: CPointer<*>?, Reserved1: CPointer<*>?, Reserved2: UInt): Int = proc(procs, 123, "SETUPAPI.dll", "SetupQuerySpaceRequiredOnDriveW").toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Int>>()!!(address(DiskSpace), address(DriveSpec), address(SpaceRequired), address(Reserved1), Reserved2.toInt())

fun SetupQuerySpaceRequiredOnDriveW(DiskSpace: CValuesRef<*>?, DriveSpec: CValuesRef<*>?, SpaceRequired: CValuesRef<*>?, Reserved1: CValuesRef<*>?, Reserved2: UInt): Int = memScoped { SetupQuerySpaceRequiredOnDriveW(DiskSpace?.getPointer(this), DriveSpec?.getPointer(this), SpaceRequired?.getPointer(this), Reserved1?.getPointer(this), Reserved2) }

fun SetupAdjustDiskSpaceListA(DiskSpace: CPointer<*>?, DriveRoot: CPointer<*>?, Amount: Long, Reserved1: CPointer<*>?, Reserved2: UInt): Int = proc(procs, 124, "SETUPAPI.dll", "SetupAdjustDiskSpaceListA").toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Int>>()!!(address(DiskSpace), address(DriveRoot), Amount, address(Reserved1), Reserved2.toInt())

fun SetupAdjustDiskSpaceListA(DiskSpace: CValuesRef<*>?, DriveRoot: CValuesRef<*>?, Amount: Long, Reserved1: CValuesRef<*>?, Reserved2: UInt): Int = memScoped { SetupAdjustDiskSpaceListA(DiskSpace?.getPointer(this), DriveRoot?.getPointer(this), Amount, Reserved1?.getPointer(this), Reserved2) }

fun SetupAdjustDiskSpaceListW(DiskSpace: CPointer<*>?, DriveRoot: CPointer<*>?, Amount: Long, Reserved1: CPointer<*>?, Reserved2: UInt): Int = proc(procs, 125, "SETUPAPI.dll", "SetupAdjustDiskSpaceListW").toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Int>>()!!(address(DiskSpace), address(DriveRoot), Amount, address(Reserved1), Reserved2.toInt())

fun SetupAdjustDiskSpaceListW(DiskSpace: CValuesRef<*>?, DriveRoot: CValuesRef<*>?, Amount: Long, Reserved1: CValuesRef<*>?, Reserved2: UInt): Int = memScoped { SetupAdjustDiskSpaceListW(DiskSpace?.getPointer(this), DriveRoot?.getPointer(this), Amount, Reserved1?.getPointer(this), Reserved2) }

fun SetupAddToDiskSpaceListA(DiskSpace: CPointer<*>?, TargetFilespec: CPointer<*>?, FileSize: Long, Operation: UInt, Reserved1: CPointer<*>?, Reserved2: UInt): Int = proc(procs, 126, "SETUPAPI.dll", "SetupAddToDiskSpaceListA").toCPointer<CFunction<(Long, Long, Long, Int, Long, Int) -> Int>>()!!(address(DiskSpace), address(TargetFilespec), FileSize, Operation.toInt(), address(Reserved1), Reserved2.toInt())

fun SetupAddToDiskSpaceListA(DiskSpace: CValuesRef<*>?, TargetFilespec: CValuesRef<*>?, FileSize: Long, Operation: UInt, Reserved1: CValuesRef<*>?, Reserved2: UInt): Int = memScoped { SetupAddToDiskSpaceListA(DiskSpace?.getPointer(this), TargetFilespec?.getPointer(this), FileSize, Operation, Reserved1?.getPointer(this), Reserved2) }

fun SetupAddToDiskSpaceListW(DiskSpace: CPointer<*>?, TargetFilespec: CPointer<*>?, FileSize: Long, Operation: UInt, Reserved1: CPointer<*>?, Reserved2: UInt): Int = proc(procs, 127, "SETUPAPI.dll", "SetupAddToDiskSpaceListW").toCPointer<CFunction<(Long, Long, Long, Int, Long, Int) -> Int>>()!!(address(DiskSpace), address(TargetFilespec), FileSize, Operation.toInt(), address(Reserved1), Reserved2.toInt())

fun SetupAddToDiskSpaceListW(DiskSpace: CValuesRef<*>?, TargetFilespec: CValuesRef<*>?, FileSize: Long, Operation: UInt, Reserved1: CValuesRef<*>?, Reserved2: UInt): Int = memScoped { SetupAddToDiskSpaceListW(DiskSpace?.getPointer(this), TargetFilespec?.getPointer(this), FileSize, Operation, Reserved1?.getPointer(this), Reserved2) }

fun SetupAddSectionToDiskSpaceListA(DiskSpace: CPointer<*>?, InfHandle: CPointer<*>?, ListInfHandle: CPointer<*>?, SectionName: CPointer<*>?, Operation: UInt, Reserved1: CPointer<*>?, Reserved2: UInt): Int = proc(procs, 128, "SETUPAPI.dll", "SetupAddSectionToDiskSpaceListA").toCPointer<CFunction<(Long, Long, Long, Long, Int, Long, Int) -> Int>>()!!(address(DiskSpace), address(InfHandle), address(ListInfHandle), address(SectionName), Operation.toInt(), address(Reserved1), Reserved2.toInt())

fun SetupAddSectionToDiskSpaceListA(DiskSpace: CValuesRef<*>?, InfHandle: CValuesRef<*>?, ListInfHandle: CValuesRef<*>?, SectionName: CValuesRef<*>?, Operation: UInt, Reserved1: CValuesRef<*>?, Reserved2: UInt): Int = memScoped { SetupAddSectionToDiskSpaceListA(DiskSpace?.getPointer(this), InfHandle?.getPointer(this), ListInfHandle?.getPointer(this), SectionName?.getPointer(this), Operation, Reserved1?.getPointer(this), Reserved2) }

fun SetupAddSectionToDiskSpaceListW(DiskSpace: CPointer<*>?, InfHandle: CPointer<*>?, ListInfHandle: CPointer<*>?, SectionName: CPointer<*>?, Operation: UInt, Reserved1: CPointer<*>?, Reserved2: UInt): Int = proc(procs, 129, "SETUPAPI.dll", "SetupAddSectionToDiskSpaceListW").toCPointer<CFunction<(Long, Long, Long, Long, Int, Long, Int) -> Int>>()!!(address(DiskSpace), address(InfHandle), address(ListInfHandle), address(SectionName), Operation.toInt(), address(Reserved1), Reserved2.toInt())

fun SetupAddSectionToDiskSpaceListW(DiskSpace: CValuesRef<*>?, InfHandle: CValuesRef<*>?, ListInfHandle: CValuesRef<*>?, SectionName: CValuesRef<*>?, Operation: UInt, Reserved1: CValuesRef<*>?, Reserved2: UInt): Int = memScoped { SetupAddSectionToDiskSpaceListW(DiskSpace?.getPointer(this), InfHandle?.getPointer(this), ListInfHandle?.getPointer(this), SectionName?.getPointer(this), Operation, Reserved1?.getPointer(this), Reserved2) }

fun SetupAddInstallSectionToDiskSpaceListA(DiskSpace: CPointer<*>?, InfHandle: CPointer<*>?, LayoutInfHandle: CPointer<*>?, SectionName: CPointer<*>?, Reserved1: CPointer<*>?, Reserved2: UInt): Int = proc(procs, 130, "SETUPAPI.dll", "SetupAddInstallSectionToDiskSpaceListA").toCPointer<CFunction<(Long, Long, Long, Long, Long, Int) -> Int>>()!!(address(DiskSpace), address(InfHandle), address(LayoutInfHandle), address(SectionName), address(Reserved1), Reserved2.toInt())

fun SetupAddInstallSectionToDiskSpaceListA(DiskSpace: CValuesRef<*>?, InfHandle: CValuesRef<*>?, LayoutInfHandle: CValuesRef<*>?, SectionName: CValuesRef<*>?, Reserved1: CValuesRef<*>?, Reserved2: UInt): Int = memScoped { SetupAddInstallSectionToDiskSpaceListA(DiskSpace?.getPointer(this), InfHandle?.getPointer(this), LayoutInfHandle?.getPointer(this), SectionName?.getPointer(this), Reserved1?.getPointer(this), Reserved2) }

fun SetupAddInstallSectionToDiskSpaceListW(DiskSpace: CPointer<*>?, InfHandle: CPointer<*>?, LayoutInfHandle: CPointer<*>?, SectionName: CPointer<*>?, Reserved1: CPointer<*>?, Reserved2: UInt): Int = proc(procs, 131, "SETUPAPI.dll", "SetupAddInstallSectionToDiskSpaceListW").toCPointer<CFunction<(Long, Long, Long, Long, Long, Int) -> Int>>()!!(address(DiskSpace), address(InfHandle), address(LayoutInfHandle), address(SectionName), address(Reserved1), Reserved2.toInt())

fun SetupAddInstallSectionToDiskSpaceListW(DiskSpace: CValuesRef<*>?, InfHandle: CValuesRef<*>?, LayoutInfHandle: CValuesRef<*>?, SectionName: CValuesRef<*>?, Reserved1: CValuesRef<*>?, Reserved2: UInt): Int = memScoped { SetupAddInstallSectionToDiskSpaceListW(DiskSpace?.getPointer(this), InfHandle?.getPointer(this), LayoutInfHandle?.getPointer(this), SectionName?.getPointer(this), Reserved1?.getPointer(this), Reserved2) }

fun SetupRemoveFromDiskSpaceListA(DiskSpace: CPointer<*>?, TargetFilespec: CPointer<*>?, Operation: UInt, Reserved1: CPointer<*>?, Reserved2: UInt): Int = proc(procs, 132, "SETUPAPI.dll", "SetupRemoveFromDiskSpaceListA").toCPointer<CFunction<(Long, Long, Int, Long, Int) -> Int>>()!!(address(DiskSpace), address(TargetFilespec), Operation.toInt(), address(Reserved1), Reserved2.toInt())

fun SetupRemoveFromDiskSpaceListA(DiskSpace: CValuesRef<*>?, TargetFilespec: CValuesRef<*>?, Operation: UInt, Reserved1: CValuesRef<*>?, Reserved2: UInt): Int = memScoped { SetupRemoveFromDiskSpaceListA(DiskSpace?.getPointer(this), TargetFilespec?.getPointer(this), Operation, Reserved1?.getPointer(this), Reserved2) }

fun SetupRemoveFromDiskSpaceListW(DiskSpace: CPointer<*>?, TargetFilespec: CPointer<*>?, Operation: UInt, Reserved1: CPointer<*>?, Reserved2: UInt): Int = proc(procs, 133, "SETUPAPI.dll", "SetupRemoveFromDiskSpaceListW").toCPointer<CFunction<(Long, Long, Int, Long, Int) -> Int>>()!!(address(DiskSpace), address(TargetFilespec), Operation.toInt(), address(Reserved1), Reserved2.toInt())

fun SetupRemoveFromDiskSpaceListW(DiskSpace: CValuesRef<*>?, TargetFilespec: CValuesRef<*>?, Operation: UInt, Reserved1: CValuesRef<*>?, Reserved2: UInt): Int = memScoped { SetupRemoveFromDiskSpaceListW(DiskSpace?.getPointer(this), TargetFilespec?.getPointer(this), Operation, Reserved1?.getPointer(this), Reserved2) }

fun SetupRemoveSectionFromDiskSpaceListA(DiskSpace: CPointer<*>?, InfHandle: CPointer<*>?, ListInfHandle: CPointer<*>?, SectionName: CPointer<*>?, Operation: UInt, Reserved1: CPointer<*>?, Reserved2: UInt): Int = proc(procs, 134, "SETUPAPI.dll", "SetupRemoveSectionFromDiskSpaceListA").toCPointer<CFunction<(Long, Long, Long, Long, Int, Long, Int) -> Int>>()!!(address(DiskSpace), address(InfHandle), address(ListInfHandle), address(SectionName), Operation.toInt(), address(Reserved1), Reserved2.toInt())

fun SetupRemoveSectionFromDiskSpaceListA(DiskSpace: CValuesRef<*>?, InfHandle: CValuesRef<*>?, ListInfHandle: CValuesRef<*>?, SectionName: CValuesRef<*>?, Operation: UInt, Reserved1: CValuesRef<*>?, Reserved2: UInt): Int = memScoped { SetupRemoveSectionFromDiskSpaceListA(DiskSpace?.getPointer(this), InfHandle?.getPointer(this), ListInfHandle?.getPointer(this), SectionName?.getPointer(this), Operation, Reserved1?.getPointer(this), Reserved2) }

fun SetupRemoveSectionFromDiskSpaceListW(DiskSpace: CPointer<*>?, InfHandle: CPointer<*>?, ListInfHandle: CPointer<*>?, SectionName: CPointer<*>?, Operation: UInt, Reserved1: CPointer<*>?, Reserved2: UInt): Int = proc(procs, 135, "SETUPAPI.dll", "SetupRemoveSectionFromDiskSpaceListW").toCPointer<CFunction<(Long, Long, Long, Long, Int, Long, Int) -> Int>>()!!(address(DiskSpace), address(InfHandle), address(ListInfHandle), address(SectionName), Operation.toInt(), address(Reserved1), Reserved2.toInt())

fun SetupRemoveSectionFromDiskSpaceListW(DiskSpace: CValuesRef<*>?, InfHandle: CValuesRef<*>?, ListInfHandle: CValuesRef<*>?, SectionName: CValuesRef<*>?, Operation: UInt, Reserved1: CValuesRef<*>?, Reserved2: UInt): Int = memScoped { SetupRemoveSectionFromDiskSpaceListW(DiskSpace?.getPointer(this), InfHandle?.getPointer(this), ListInfHandle?.getPointer(this), SectionName?.getPointer(this), Operation, Reserved1?.getPointer(this), Reserved2) }

fun SetupRemoveInstallSectionFromDiskSpaceListA(DiskSpace: CPointer<*>?, InfHandle: CPointer<*>?, LayoutInfHandle: CPointer<*>?, SectionName: CPointer<*>?, Reserved1: CPointer<*>?, Reserved2: UInt): Int = proc(procs, 136, "SETUPAPI.dll", "SetupRemoveInstallSectionFromDiskSpaceListA").toCPointer<CFunction<(Long, Long, Long, Long, Long, Int) -> Int>>()!!(address(DiskSpace), address(InfHandle), address(LayoutInfHandle), address(SectionName), address(Reserved1), Reserved2.toInt())

fun SetupRemoveInstallSectionFromDiskSpaceListA(DiskSpace: CValuesRef<*>?, InfHandle: CValuesRef<*>?, LayoutInfHandle: CValuesRef<*>?, SectionName: CValuesRef<*>?, Reserved1: CValuesRef<*>?, Reserved2: UInt): Int = memScoped { SetupRemoveInstallSectionFromDiskSpaceListA(DiskSpace?.getPointer(this), InfHandle?.getPointer(this), LayoutInfHandle?.getPointer(this), SectionName?.getPointer(this), Reserved1?.getPointer(this), Reserved2) }

fun SetupRemoveInstallSectionFromDiskSpaceListW(DiskSpace: CPointer<*>?, InfHandle: CPointer<*>?, LayoutInfHandle: CPointer<*>?, SectionName: CPointer<*>?, Reserved1: CPointer<*>?, Reserved2: UInt): Int = proc(procs, 137, "SETUPAPI.dll", "SetupRemoveInstallSectionFromDiskSpaceListW").toCPointer<CFunction<(Long, Long, Long, Long, Long, Int) -> Int>>()!!(address(DiskSpace), address(InfHandle), address(LayoutInfHandle), address(SectionName), address(Reserved1), Reserved2.toInt())

fun SetupRemoveInstallSectionFromDiskSpaceListW(DiskSpace: CValuesRef<*>?, InfHandle: CValuesRef<*>?, LayoutInfHandle: CValuesRef<*>?, SectionName: CValuesRef<*>?, Reserved1: CValuesRef<*>?, Reserved2: UInt): Int = memScoped { SetupRemoveInstallSectionFromDiskSpaceListW(DiskSpace?.getPointer(this), InfHandle?.getPointer(this), LayoutInfHandle?.getPointer(this), SectionName?.getPointer(this), Reserved1?.getPointer(this), Reserved2) }

fun SetupIterateCabinetA(CabinetFile: CPointer<*>?, Reserved: UInt, MsgHandler: CPointer<*>?, Context: CPointer<*>?): Int = proc(procs, 138, "SETUPAPI.dll", "SetupIterateCabinetA").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(CabinetFile), Reserved.toInt(), address(MsgHandler), address(Context))

fun SetupIterateCabinetA(CabinetFile: CValuesRef<*>?, Reserved: UInt, MsgHandler: CValuesRef<*>?, Context: CValuesRef<*>?): Int = memScoped { SetupIterateCabinetA(CabinetFile?.getPointer(this), Reserved, MsgHandler?.getPointer(this), Context?.getPointer(this)) }

fun SetupIterateCabinetW(CabinetFile: CPointer<*>?, Reserved: UInt, MsgHandler: CPointer<*>?, Context: CPointer<*>?): Int = proc(procs, 139, "SETUPAPI.dll", "SetupIterateCabinetW").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(CabinetFile), Reserved.toInt(), address(MsgHandler), address(Context))

fun SetupIterateCabinetW(CabinetFile: CValuesRef<*>?, Reserved: UInt, MsgHandler: CValuesRef<*>?, Context: CValuesRef<*>?): Int = memScoped { SetupIterateCabinetW(CabinetFile?.getPointer(this), Reserved, MsgHandler?.getPointer(this), Context?.getPointer(this)) }

fun SetupPromptReboot(FileQueue: CPointer<*>?, Owner: CPointer<*>?, ScanOnly: Int): Int = proc(procs, 140, "SETUPAPI.dll", "SetupPromptReboot").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(FileQueue), address(Owner), ScanOnly)

fun SetupPromptReboot(FileQueue: CValuesRef<*>?, Owner: CValuesRef<*>?, ScanOnly: Int): Int = memScoped { SetupPromptReboot(FileQueue?.getPointer(this), Owner?.getPointer(this), ScanOnly) }

fun SetupInitDefaultQueueCallback(OwnerWindow: CPointer<*>?): COpaquePointer? = proc(procs, 141, "SETUPAPI.dll", "SetupInitDefaultQueueCallback").toCPointer<CFunction<(Long) -> Long>>()!!(address(OwnerWindow)).toCPointer<COpaque>()

fun SetupInitDefaultQueueCallback(OwnerWindow: CValuesRef<*>?): COpaquePointer? = memScoped { SetupInitDefaultQueueCallback(OwnerWindow?.getPointer(this)) }

fun SetupInitDefaultQueueCallbackEx(OwnerWindow: CPointer<*>?, AlternateProgressWindow: CPointer<*>?, ProgressMessage: UInt, Reserved1: UInt, Reserved2: CPointer<*>?): COpaquePointer? = proc(procs, 142, "SETUPAPI.dll", "SetupInitDefaultQueueCallbackEx").toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Long>>()!!(address(OwnerWindow), address(AlternateProgressWindow), ProgressMessage.toInt(), Reserved1.toInt(), address(Reserved2)).toCPointer<COpaque>()

fun SetupInitDefaultQueueCallbackEx(OwnerWindow: CValuesRef<*>?, AlternateProgressWindow: CValuesRef<*>?, ProgressMessage: UInt, Reserved1: UInt, Reserved2: CValuesRef<*>?): COpaquePointer? = memScoped { SetupInitDefaultQueueCallbackEx(OwnerWindow?.getPointer(this), AlternateProgressWindow?.getPointer(this), ProgressMessage, Reserved1, Reserved2?.getPointer(this)) }

fun SetupTermDefaultQueueCallback(Context: CPointer<*>?): Unit = proc(procs, 143, "SETUPAPI.dll", "SetupTermDefaultQueueCallback").toCPointer<CFunction<(Long) -> Unit>>()!!(address(Context))

fun SetupTermDefaultQueueCallback(Context: CValuesRef<*>?): Unit = memScoped { SetupTermDefaultQueueCallback(Context?.getPointer(this)) }

fun SetupDefaultQueueCallbackA(Context: CPointer<*>?, Notification: UInt, Param1: ULong, Param2: ULong): UInt = proc(procs, 144, "SETUPAPI.dll", "SetupDefaultQueueCallbackA").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(Context), Notification.toInt(), Param1.toLong(), Param2.toLong()).toUInt()

fun SetupDefaultQueueCallbackA(Context: CValuesRef<*>?, Notification: UInt, Param1: ULong, Param2: ULong): UInt = memScoped { SetupDefaultQueueCallbackA(Context?.getPointer(this), Notification, Param1, Param2) }

fun SetupDefaultQueueCallbackW(Context: CPointer<*>?, Notification: UInt, Param1: ULong, Param2: ULong): UInt = proc(procs, 145, "SETUPAPI.dll", "SetupDefaultQueueCallbackW").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(Context), Notification.toInt(), Param1.toLong(), Param2.toLong()).toUInt()

fun SetupDefaultQueueCallbackW(Context: CValuesRef<*>?, Notification: UInt, Param1: ULong, Param2: ULong): UInt = memScoped { SetupDefaultQueueCallbackW(Context?.getPointer(this), Notification, Param1, Param2) }

fun SetupInstallFromInfSectionA(Owner: CPointer<*>?, InfHandle: CPointer<*>?, SectionName: CPointer<*>?, Flags: UInt, RelativeKeyRoot: CPointer<*>?, SourceRootPath: CPointer<*>?, CopyFlags: UInt, MsgHandler: CPointer<*>?, Context: CPointer<*>?, DeviceInfoSet: Long, DeviceInfoData: CPointer<*>?): Int = proc(procs, 146, "SETUPAPI.dll", "SetupInstallFromInfSectionA").toCPointer<CFunction<(Long, Long, Long, Int, Long, Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(Owner), address(InfHandle), address(SectionName), Flags.toInt(), address(RelativeKeyRoot), address(SourceRootPath), CopyFlags.toInt(), address(MsgHandler), address(Context), DeviceInfoSet, address(DeviceInfoData))

fun SetupInstallFromInfSectionA(Owner: CValuesRef<*>?, InfHandle: CValuesRef<*>?, SectionName: CValuesRef<*>?, Flags: UInt, RelativeKeyRoot: CValuesRef<*>?, SourceRootPath: CValuesRef<*>?, CopyFlags: UInt, MsgHandler: CValuesRef<*>?, Context: CValuesRef<*>?, DeviceInfoSet: Long, DeviceInfoData: CValuesRef<*>?): Int = memScoped { SetupInstallFromInfSectionA(Owner?.getPointer(this), InfHandle?.getPointer(this), SectionName?.getPointer(this), Flags, RelativeKeyRoot?.getPointer(this), SourceRootPath?.getPointer(this), CopyFlags, MsgHandler?.getPointer(this), Context?.getPointer(this), DeviceInfoSet, DeviceInfoData?.getPointer(this)) }

fun SetupInstallFromInfSectionW(Owner: CPointer<*>?, InfHandle: CPointer<*>?, SectionName: CPointer<*>?, Flags: UInt, RelativeKeyRoot: CPointer<*>?, SourceRootPath: CPointer<*>?, CopyFlags: UInt, MsgHandler: CPointer<*>?, Context: CPointer<*>?, DeviceInfoSet: Long, DeviceInfoData: CPointer<*>?): Int = proc(procs, 147, "SETUPAPI.dll", "SetupInstallFromInfSectionW").toCPointer<CFunction<(Long, Long, Long, Int, Long, Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(Owner), address(InfHandle), address(SectionName), Flags.toInt(), address(RelativeKeyRoot), address(SourceRootPath), CopyFlags.toInt(), address(MsgHandler), address(Context), DeviceInfoSet, address(DeviceInfoData))

fun SetupInstallFromInfSectionW(Owner: CValuesRef<*>?, InfHandle: CValuesRef<*>?, SectionName: CValuesRef<*>?, Flags: UInt, RelativeKeyRoot: CValuesRef<*>?, SourceRootPath: CValuesRef<*>?, CopyFlags: UInt, MsgHandler: CValuesRef<*>?, Context: CValuesRef<*>?, DeviceInfoSet: Long, DeviceInfoData: CValuesRef<*>?): Int = memScoped { SetupInstallFromInfSectionW(Owner?.getPointer(this), InfHandle?.getPointer(this), SectionName?.getPointer(this), Flags, RelativeKeyRoot?.getPointer(this), SourceRootPath?.getPointer(this), CopyFlags, MsgHandler?.getPointer(this), Context?.getPointer(this), DeviceInfoSet, DeviceInfoData?.getPointer(this)) }

fun SetupInstallFilesFromInfSectionA(InfHandle: CPointer<*>?, LayoutInfHandle: CPointer<*>?, FileQueue: CPointer<*>?, SectionName: CPointer<*>?, SourceRootPath: CPointer<*>?, CopyFlags: UInt): Int = proc(procs, 148, "SETUPAPI.dll", "SetupInstallFilesFromInfSectionA").toCPointer<CFunction<(Long, Long, Long, Long, Long, Int) -> Int>>()!!(address(InfHandle), address(LayoutInfHandle), address(FileQueue), address(SectionName), address(SourceRootPath), CopyFlags.toInt())

fun SetupInstallFilesFromInfSectionA(InfHandle: CValuesRef<*>?, LayoutInfHandle: CValuesRef<*>?, FileQueue: CValuesRef<*>?, SectionName: CValuesRef<*>?, SourceRootPath: CValuesRef<*>?, CopyFlags: UInt): Int = memScoped { SetupInstallFilesFromInfSectionA(InfHandle?.getPointer(this), LayoutInfHandle?.getPointer(this), FileQueue?.getPointer(this), SectionName?.getPointer(this), SourceRootPath?.getPointer(this), CopyFlags) }

fun SetupInstallFilesFromInfSectionW(InfHandle: CPointer<*>?, LayoutInfHandle: CPointer<*>?, FileQueue: CPointer<*>?, SectionName: CPointer<*>?, SourceRootPath: CPointer<*>?, CopyFlags: UInt): Int = proc(procs, 149, "SETUPAPI.dll", "SetupInstallFilesFromInfSectionW").toCPointer<CFunction<(Long, Long, Long, Long, Long, Int) -> Int>>()!!(address(InfHandle), address(LayoutInfHandle), address(FileQueue), address(SectionName), address(SourceRootPath), CopyFlags.toInt())

fun SetupInstallFilesFromInfSectionW(InfHandle: CValuesRef<*>?, LayoutInfHandle: CValuesRef<*>?, FileQueue: CValuesRef<*>?, SectionName: CValuesRef<*>?, SourceRootPath: CValuesRef<*>?, CopyFlags: UInt): Int = memScoped { SetupInstallFilesFromInfSectionW(InfHandle?.getPointer(this), LayoutInfHandle?.getPointer(this), FileQueue?.getPointer(this), SectionName?.getPointer(this), SourceRootPath?.getPointer(this), CopyFlags) }

fun SetupInstallServicesFromInfSectionA(InfHandle: CPointer<*>?, SectionName: CPointer<*>?, Flags: UInt): Int = proc(procs, 150, "SETUPAPI.dll", "SetupInstallServicesFromInfSectionA").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(InfHandle), address(SectionName), Flags.toInt())

fun SetupInstallServicesFromInfSectionA(InfHandle: CValuesRef<*>?, SectionName: CValuesRef<*>?, Flags: UInt): Int = memScoped { SetupInstallServicesFromInfSectionA(InfHandle?.getPointer(this), SectionName?.getPointer(this), Flags) }

fun SetupInstallServicesFromInfSectionW(InfHandle: CPointer<*>?, SectionName: CPointer<*>?, Flags: UInt): Int = proc(procs, 151, "SETUPAPI.dll", "SetupInstallServicesFromInfSectionW").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(InfHandle), address(SectionName), Flags.toInt())

fun SetupInstallServicesFromInfSectionW(InfHandle: CValuesRef<*>?, SectionName: CValuesRef<*>?, Flags: UInt): Int = memScoped { SetupInstallServicesFromInfSectionW(InfHandle?.getPointer(this), SectionName?.getPointer(this), Flags) }

fun SetupInstallServicesFromInfSectionExA(InfHandle: CPointer<*>?, SectionName: CPointer<*>?, Flags: UInt, DeviceInfoSet: Long, DeviceInfoData: CPointer<*>?, Reserved1: CPointer<*>?, Reserved2: CPointer<*>?): Int = proc(procs, 152, "SETUPAPI.dll", "SetupInstallServicesFromInfSectionExA").toCPointer<CFunction<(Long, Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(InfHandle), address(SectionName), Flags.toInt(), DeviceInfoSet, address(DeviceInfoData), address(Reserved1), address(Reserved2))

fun SetupInstallServicesFromInfSectionExA(InfHandle: CValuesRef<*>?, SectionName: CValuesRef<*>?, Flags: UInt, DeviceInfoSet: Long, DeviceInfoData: CValuesRef<*>?, Reserved1: CValuesRef<*>?, Reserved2: CValuesRef<*>?): Int = memScoped { SetupInstallServicesFromInfSectionExA(InfHandle?.getPointer(this), SectionName?.getPointer(this), Flags, DeviceInfoSet, DeviceInfoData?.getPointer(this), Reserved1?.getPointer(this), Reserved2?.getPointer(this)) }

fun SetupInstallServicesFromInfSectionExW(InfHandle: CPointer<*>?, SectionName: CPointer<*>?, Flags: UInt, DeviceInfoSet: Long, DeviceInfoData: CPointer<*>?, Reserved1: CPointer<*>?, Reserved2: CPointer<*>?): Int = proc(procs, 153, "SETUPAPI.dll", "SetupInstallServicesFromInfSectionExW").toCPointer<CFunction<(Long, Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(InfHandle), address(SectionName), Flags.toInt(), DeviceInfoSet, address(DeviceInfoData), address(Reserved1), address(Reserved2))

fun SetupInstallServicesFromInfSectionExW(InfHandle: CValuesRef<*>?, SectionName: CValuesRef<*>?, Flags: UInt, DeviceInfoSet: Long, DeviceInfoData: CValuesRef<*>?, Reserved1: CValuesRef<*>?, Reserved2: CValuesRef<*>?): Int = memScoped { SetupInstallServicesFromInfSectionExW(InfHandle?.getPointer(this), SectionName?.getPointer(this), Flags, DeviceInfoSet, DeviceInfoData?.getPointer(this), Reserved1?.getPointer(this), Reserved2?.getPointer(this)) }

fun InstallHinfSectionA(Window: CPointer<*>?, ModuleHandle: CPointer<*>?, CommandLine: CPointer<*>?, ShowCommand: Int): Unit = proc(procs, 154, "SETUPAPI.dll", "InstallHinfSectionA").toCPointer<CFunction<(Long, Long, Long, Int) -> Unit>>()!!(address(Window), address(ModuleHandle), address(CommandLine), ShowCommand)

fun InstallHinfSectionA(Window: CValuesRef<*>?, ModuleHandle: CValuesRef<*>?, CommandLine: CValuesRef<*>?, ShowCommand: Int): Unit = memScoped { InstallHinfSectionA(Window?.getPointer(this), ModuleHandle?.getPointer(this), CommandLine?.getPointer(this), ShowCommand) }

fun InstallHinfSectionW(Window: CPointer<*>?, ModuleHandle: CPointer<*>?, CommandLine: CPointer<*>?, ShowCommand: Int): Unit = proc(procs, 155, "SETUPAPI.dll", "InstallHinfSectionW").toCPointer<CFunction<(Long, Long, Long, Int) -> Unit>>()!!(address(Window), address(ModuleHandle), address(CommandLine), ShowCommand)

fun InstallHinfSectionW(Window: CValuesRef<*>?, ModuleHandle: CValuesRef<*>?, CommandLine: CValuesRef<*>?, ShowCommand: Int): Unit = memScoped { InstallHinfSectionW(Window?.getPointer(this), ModuleHandle?.getPointer(this), CommandLine?.getPointer(this), ShowCommand) }

fun SetupInitializeFileLogA(LogFileName: CPointer<*>?, Flags: UInt): COpaquePointer? = proc(procs, 156, "SETUPAPI.dll", "SetupInitializeFileLogA").toCPointer<CFunction<(Long, Int) -> Long>>()!!(address(LogFileName), Flags.toInt()).toCPointer<COpaque>()

fun SetupInitializeFileLogA(LogFileName: CValuesRef<*>?, Flags: UInt): COpaquePointer? = memScoped { SetupInitializeFileLogA(LogFileName?.getPointer(this), Flags) }

fun SetupInitializeFileLogW(LogFileName: CPointer<*>?, Flags: UInt): COpaquePointer? = proc(procs, 157, "SETUPAPI.dll", "SetupInitializeFileLogW").toCPointer<CFunction<(Long, Int) -> Long>>()!!(address(LogFileName), Flags.toInt()).toCPointer<COpaque>()

fun SetupInitializeFileLogW(LogFileName: CValuesRef<*>?, Flags: UInt): COpaquePointer? = memScoped { SetupInitializeFileLogW(LogFileName?.getPointer(this), Flags) }

fun SetupTerminateFileLog(FileLogHandle: CPointer<*>?): Int = proc(procs, 158, "SETUPAPI.dll", "SetupTerminateFileLog").toCPointer<CFunction<(Long) -> Int>>()!!(address(FileLogHandle))

fun SetupTerminateFileLog(FileLogHandle: CValuesRef<*>?): Int = memScoped { SetupTerminateFileLog(FileLogHandle?.getPointer(this)) }

fun SetupLogFileA(FileLogHandle: CPointer<*>?, LogSectionName: CPointer<*>?, SourceFilename: CPointer<*>?, TargetFilename: CPointer<*>?, Checksum: UInt, DiskTagfile: CPointer<*>?, DiskDescription: CPointer<*>?, OtherInfo: CPointer<*>?, Flags: UInt): Int = proc(procs, 159, "SETUPAPI.dll", "SetupLogFileA").toCPointer<CFunction<(Long, Long, Long, Long, Int, Long, Long, Long, Int) -> Int>>()!!(address(FileLogHandle), address(LogSectionName), address(SourceFilename), address(TargetFilename), Checksum.toInt(), address(DiskTagfile), address(DiskDescription), address(OtherInfo), Flags.toInt())

fun SetupLogFileA(FileLogHandle: CValuesRef<*>?, LogSectionName: CValuesRef<*>?, SourceFilename: CValuesRef<*>?, TargetFilename: CValuesRef<*>?, Checksum: UInt, DiskTagfile: CValuesRef<*>?, DiskDescription: CValuesRef<*>?, OtherInfo: CValuesRef<*>?, Flags: UInt): Int = memScoped { SetupLogFileA(FileLogHandle?.getPointer(this), LogSectionName?.getPointer(this), SourceFilename?.getPointer(this), TargetFilename?.getPointer(this), Checksum, DiskTagfile?.getPointer(this), DiskDescription?.getPointer(this), OtherInfo?.getPointer(this), Flags) }

fun SetupLogFileW(FileLogHandle: CPointer<*>?, LogSectionName: CPointer<*>?, SourceFilename: CPointer<*>?, TargetFilename: CPointer<*>?, Checksum: UInt, DiskTagfile: CPointer<*>?, DiskDescription: CPointer<*>?, OtherInfo: CPointer<*>?, Flags: UInt): Int = proc(procs, 160, "SETUPAPI.dll", "SetupLogFileW").toCPointer<CFunction<(Long, Long, Long, Long, Int, Long, Long, Long, Int) -> Int>>()!!(address(FileLogHandle), address(LogSectionName), address(SourceFilename), address(TargetFilename), Checksum.toInt(), address(DiskTagfile), address(DiskDescription), address(OtherInfo), Flags.toInt())

fun SetupLogFileW(FileLogHandle: CValuesRef<*>?, LogSectionName: CValuesRef<*>?, SourceFilename: CValuesRef<*>?, TargetFilename: CValuesRef<*>?, Checksum: UInt, DiskTagfile: CValuesRef<*>?, DiskDescription: CValuesRef<*>?, OtherInfo: CValuesRef<*>?, Flags: UInt): Int = memScoped { SetupLogFileW(FileLogHandle?.getPointer(this), LogSectionName?.getPointer(this), SourceFilename?.getPointer(this), TargetFilename?.getPointer(this), Checksum, DiskTagfile?.getPointer(this), DiskDescription?.getPointer(this), OtherInfo?.getPointer(this), Flags) }

fun SetupRemoveFileLogEntryA(FileLogHandle: CPointer<*>?, LogSectionName: CPointer<*>?, TargetFilename: CPointer<*>?): Int = proc(procs, 161, "SETUPAPI.dll", "SetupRemoveFileLogEntryA").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(FileLogHandle), address(LogSectionName), address(TargetFilename))

fun SetupRemoveFileLogEntryA(FileLogHandle: CValuesRef<*>?, LogSectionName: CValuesRef<*>?, TargetFilename: CValuesRef<*>?): Int = memScoped { SetupRemoveFileLogEntryA(FileLogHandle?.getPointer(this), LogSectionName?.getPointer(this), TargetFilename?.getPointer(this)) }

fun SetupRemoveFileLogEntryW(FileLogHandle: CPointer<*>?, LogSectionName: CPointer<*>?, TargetFilename: CPointer<*>?): Int = proc(procs, 162, "SETUPAPI.dll", "SetupRemoveFileLogEntryW").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(FileLogHandle), address(LogSectionName), address(TargetFilename))

fun SetupRemoveFileLogEntryW(FileLogHandle: CValuesRef<*>?, LogSectionName: CValuesRef<*>?, TargetFilename: CValuesRef<*>?): Int = memScoped { SetupRemoveFileLogEntryW(FileLogHandle?.getPointer(this), LogSectionName?.getPointer(this), TargetFilename?.getPointer(this)) }

fun SetupQueryFileLogA(FileLogHandle: CPointer<*>?, LogSectionName: CPointer<*>?, TargetFilename: CPointer<*>?, DesiredInfo: Int, DataOut: CPointer<*>?, ReturnBufferSize: UInt, RequiredSize: CPointer<*>?): Int = proc(procs, 163, "SETUPAPI.dll", "SetupQueryFileLogA").toCPointer<CFunction<(Long, Long, Long, Int, Long, Int, Long) -> Int>>()!!(address(FileLogHandle), address(LogSectionName), address(TargetFilename), DesiredInfo, address(DataOut), ReturnBufferSize.toInt(), address(RequiredSize))

fun SetupQueryFileLogA(FileLogHandle: CValuesRef<*>?, LogSectionName: CValuesRef<*>?, TargetFilename: CValuesRef<*>?, DesiredInfo: Int, DataOut: CValuesRef<*>?, ReturnBufferSize: UInt, RequiredSize: CValuesRef<*>?): Int = memScoped { SetupQueryFileLogA(FileLogHandle?.getPointer(this), LogSectionName?.getPointer(this), TargetFilename?.getPointer(this), DesiredInfo, DataOut?.getPointer(this), ReturnBufferSize, RequiredSize?.getPointer(this)) }

fun SetupQueryFileLogW(FileLogHandle: CPointer<*>?, LogSectionName: CPointer<*>?, TargetFilename: CPointer<*>?, DesiredInfo: Int, DataOut: CPointer<*>?, ReturnBufferSize: UInt, RequiredSize: CPointer<*>?): Int = proc(procs, 164, "SETUPAPI.dll", "SetupQueryFileLogW").toCPointer<CFunction<(Long, Long, Long, Int, Long, Int, Long) -> Int>>()!!(address(FileLogHandle), address(LogSectionName), address(TargetFilename), DesiredInfo, address(DataOut), ReturnBufferSize.toInt(), address(RequiredSize))

fun SetupQueryFileLogW(FileLogHandle: CValuesRef<*>?, LogSectionName: CValuesRef<*>?, TargetFilename: CValuesRef<*>?, DesiredInfo: Int, DataOut: CValuesRef<*>?, ReturnBufferSize: UInt, RequiredSize: CValuesRef<*>?): Int = memScoped { SetupQueryFileLogW(FileLogHandle?.getPointer(this), LogSectionName?.getPointer(this), TargetFilename?.getPointer(this), DesiredInfo, DataOut?.getPointer(this), ReturnBufferSize, RequiredSize?.getPointer(this)) }

fun SetupOpenLog(Erase: Int): Int = proc(procs, 165, "SETUPAPI.dll", "SetupOpenLog").toCPointer<CFunction<(Int) -> Int>>()!!(Erase)

fun SetupLogErrorA(MessageString: CPointer<*>?, Severity: UInt): Int = proc(procs, 166, "SETUPAPI.dll", "SetupLogErrorA").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(MessageString), Severity.toInt())

fun SetupLogErrorA(MessageString: CValuesRef<*>?, Severity: UInt): Int = memScoped { SetupLogErrorA(MessageString?.getPointer(this), Severity) }

fun SetupLogErrorW(MessageString: CPointer<*>?, Severity: UInt): Int = proc(procs, 167, "SETUPAPI.dll", "SetupLogErrorW").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(MessageString), Severity.toInt())

fun SetupLogErrorW(MessageString: CValuesRef<*>?, Severity: UInt): Int = memScoped { SetupLogErrorW(MessageString?.getPointer(this), Severity) }

fun SetupCloseLog(): Unit = proc(procs, 168, "SETUPAPI.dll", "SetupCloseLog").toCPointer<CFunction<() -> Unit>>()!!()

fun SetupGetThreadLogToken(): ULong = proc(procs, 169, "SETUPAPI.dll", "SetupGetThreadLogToken").toCPointer<CFunction<() -> Long>>()!!().toULong()

fun SetupSetThreadLogToken(LogToken: ULong): Unit = proc(procs, 170, "SETUPAPI.dll", "SetupSetThreadLogToken").toCPointer<CFunction<(Long) -> Unit>>()!!(LogToken.toLong())

fun SetupWriteTextLog(LogToken: ULong, Category: UInt, Flags: UInt, MessageStr: CPointer<*>?): Unit = proc(procs, 171, "SETUPAPI.dll", "SetupWriteTextLog").toCPointer<CFunction<(Long, Int, Int, Long) -> Unit>>()!!(LogToken.toLong(), Category.toInt(), Flags.toInt(), address(MessageStr))

fun SetupWriteTextLog(LogToken: ULong, Category: UInt, Flags: UInt, MessageStr: CValuesRef<*>?): Unit = memScoped { SetupWriteTextLog(LogToken, Category, Flags, MessageStr?.getPointer(this)) }

fun SetupWriteTextLogError(LogToken: ULong, Category: UInt, LogFlags: UInt, Error: UInt, MessageStr: CPointer<*>?): Unit = proc(procs, 172, "SETUPAPI.dll", "SetupWriteTextLogError").toCPointer<CFunction<(Long, Int, Int, Int, Long) -> Unit>>()!!(LogToken.toLong(), Category.toInt(), LogFlags.toInt(), Error.toInt(), address(MessageStr))

fun SetupWriteTextLogError(LogToken: ULong, Category: UInt, LogFlags: UInt, Error: UInt, MessageStr: CValuesRef<*>?): Unit = memScoped { SetupWriteTextLogError(LogToken, Category, LogFlags, Error, MessageStr?.getPointer(this)) }

fun SetupWriteTextLogInfLine(LogToken: ULong, Flags: UInt, InfHandle: CPointer<*>?, Context: CPointer<*>?): Unit = proc(procs, 173, "SETUPAPI.dll", "SetupWriteTextLogInfLine").toCPointer<CFunction<(Long, Int, Long, Long) -> Unit>>()!!(LogToken.toLong(), Flags.toInt(), address(InfHandle), address(Context))

fun SetupWriteTextLogInfLine(LogToken: ULong, Flags: UInt, InfHandle: CValuesRef<*>?, Context: CValuesRef<*>?): Unit = memScoped { SetupWriteTextLogInfLine(LogToken, Flags, InfHandle?.getPointer(this), Context?.getPointer(this)) }

fun SetupGetBackupInformationA(QueueHandle: CPointer<*>?, BackupParams: CPointer<*>?): Int = proc(procs, 174, "SETUPAPI.dll", "SetupGetBackupInformationA").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(QueueHandle), address(BackupParams))

fun SetupGetBackupInformationA(QueueHandle: CValuesRef<*>?, BackupParams: CValuesRef<*>?): Int = memScoped { SetupGetBackupInformationA(QueueHandle?.getPointer(this), BackupParams?.getPointer(this)) }

fun SetupGetBackupInformationW(QueueHandle: CPointer<*>?, BackupParams: CPointer<*>?): Int = proc(procs, 175, "SETUPAPI.dll", "SetupGetBackupInformationW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(QueueHandle), address(BackupParams))

fun SetupGetBackupInformationW(QueueHandle: CValuesRef<*>?, BackupParams: CValuesRef<*>?): Int = memScoped { SetupGetBackupInformationW(QueueHandle?.getPointer(this), BackupParams?.getPointer(this)) }

fun SetupPrepareQueueForRestoreA(QueueHandle: CPointer<*>?, BackupPath: CPointer<*>?, RestoreFlags: UInt): Int = proc(procs, 176, "SETUPAPI.dll", "SetupPrepareQueueForRestoreA").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(QueueHandle), address(BackupPath), RestoreFlags.toInt())

fun SetupPrepareQueueForRestoreA(QueueHandle: CValuesRef<*>?, BackupPath: CValuesRef<*>?, RestoreFlags: UInt): Int = memScoped { SetupPrepareQueueForRestoreA(QueueHandle?.getPointer(this), BackupPath?.getPointer(this), RestoreFlags) }

fun SetupPrepareQueueForRestoreW(QueueHandle: CPointer<*>?, BackupPath: CPointer<*>?, RestoreFlags: UInt): Int = proc(procs, 177, "SETUPAPI.dll", "SetupPrepareQueueForRestoreW").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(QueueHandle), address(BackupPath), RestoreFlags.toInt())

fun SetupPrepareQueueForRestoreW(QueueHandle: CValuesRef<*>?, BackupPath: CValuesRef<*>?, RestoreFlags: UInt): Int = memScoped { SetupPrepareQueueForRestoreW(QueueHandle?.getPointer(this), BackupPath?.getPointer(this), RestoreFlags) }

fun SetupSetNonInteractiveMode(NonInteractiveFlag: Int): Int = proc(procs, 178, "SETUPAPI.dll", "SetupSetNonInteractiveMode").toCPointer<CFunction<(Int) -> Int>>()!!(NonInteractiveFlag)

fun SetupGetNonInteractiveMode(): Int = proc(procs, 179, "SETUPAPI.dll", "SetupGetNonInteractiveMode").toCPointer<CFunction<() -> Int>>()!!()

fun SetupDiCreateDeviceInfoList(ClassGuid: CPointer<*>?, hwndParent: CPointer<*>?): Long = proc(procs, 180, "SETUPAPI.dll", "SetupDiCreateDeviceInfoList").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(ClassGuid), address(hwndParent))

fun SetupDiCreateDeviceInfoList(ClassGuid: CValuesRef<*>?, hwndParent: CValuesRef<*>?): Long = memScoped { SetupDiCreateDeviceInfoList(ClassGuid?.getPointer(this), hwndParent?.getPointer(this)) }

fun SetupDiCreateDeviceInfoListExA(ClassGuid: CPointer<*>?, hwndParent: CPointer<*>?, MachineName: CPointer<*>?, Reserved: CPointer<*>?): Long = proc(procs, 181, "SETUPAPI.dll", "SetupDiCreateDeviceInfoListExA").toCPointer<CFunction<(Long, Long, Long, Long) -> Long>>()!!(address(ClassGuid), address(hwndParent), address(MachineName), address(Reserved))

fun SetupDiCreateDeviceInfoListExA(ClassGuid: CValuesRef<*>?, hwndParent: CValuesRef<*>?, MachineName: CValuesRef<*>?, Reserved: CValuesRef<*>?): Long = memScoped { SetupDiCreateDeviceInfoListExA(ClassGuid?.getPointer(this), hwndParent?.getPointer(this), MachineName?.getPointer(this), Reserved?.getPointer(this)) }

fun SetupDiCreateDeviceInfoListExW(ClassGuid: CPointer<*>?, hwndParent: CPointer<*>?, MachineName: CPointer<*>?, Reserved: CPointer<*>?): Long = proc(procs, 182, "SETUPAPI.dll", "SetupDiCreateDeviceInfoListExW").toCPointer<CFunction<(Long, Long, Long, Long) -> Long>>()!!(address(ClassGuid), address(hwndParent), address(MachineName), address(Reserved))

fun SetupDiCreateDeviceInfoListExW(ClassGuid: CValuesRef<*>?, hwndParent: CValuesRef<*>?, MachineName: CValuesRef<*>?, Reserved: CValuesRef<*>?): Long = memScoped { SetupDiCreateDeviceInfoListExW(ClassGuid?.getPointer(this), hwndParent?.getPointer(this), MachineName?.getPointer(this), Reserved?.getPointer(this)) }

fun SetupDiGetDeviceInfoListClass(DeviceInfoSet: Long, ClassGuid: CPointer<*>?): Int = proc(procs, 183, "SETUPAPI.dll", "SetupDiGetDeviceInfoListClass").toCPointer<CFunction<(Long, Long) -> Int>>()!!(DeviceInfoSet, address(ClassGuid))

fun SetupDiGetDeviceInfoListClass(DeviceInfoSet: Long, ClassGuid: CValuesRef<*>?): Int = memScoped { SetupDiGetDeviceInfoListClass(DeviceInfoSet, ClassGuid?.getPointer(this)) }

fun SetupDiGetDeviceInfoListDetailA(DeviceInfoSet: Long, DeviceInfoSetDetailData: CPointer<*>?): Int = proc(procs, 184, "SETUPAPI.dll", "SetupDiGetDeviceInfoListDetailA").toCPointer<CFunction<(Long, Long) -> Int>>()!!(DeviceInfoSet, address(DeviceInfoSetDetailData))

fun SetupDiGetDeviceInfoListDetailA(DeviceInfoSet: Long, DeviceInfoSetDetailData: CValuesRef<*>?): Int = memScoped { SetupDiGetDeviceInfoListDetailA(DeviceInfoSet, DeviceInfoSetDetailData?.getPointer(this)) }

fun SetupDiGetDeviceInfoListDetailW(DeviceInfoSet: Long, DeviceInfoSetDetailData: CPointer<*>?): Int = proc(procs, 185, "SETUPAPI.dll", "SetupDiGetDeviceInfoListDetailW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(DeviceInfoSet, address(DeviceInfoSetDetailData))

fun SetupDiGetDeviceInfoListDetailW(DeviceInfoSet: Long, DeviceInfoSetDetailData: CValuesRef<*>?): Int = memScoped { SetupDiGetDeviceInfoListDetailW(DeviceInfoSet, DeviceInfoSetDetailData?.getPointer(this)) }

fun SetupDiCreateDeviceInfoA(DeviceInfoSet: Long, DeviceName: CPointer<*>?, ClassGuid: CPointer<*>?, DeviceDescription: CPointer<*>?, hwndParent: CPointer<*>?, CreationFlags: UInt, DeviceInfoData: CPointer<*>?): Int = proc(procs, 186, "SETUPAPI.dll", "SetupDiCreateDeviceInfoA").toCPointer<CFunction<(Long, Long, Long, Long, Long, Int, Long) -> Int>>()!!(DeviceInfoSet, address(DeviceName), address(ClassGuid), address(DeviceDescription), address(hwndParent), CreationFlags.toInt(), address(DeviceInfoData))

fun SetupDiCreateDeviceInfoA(DeviceInfoSet: Long, DeviceName: CValuesRef<*>?, ClassGuid: CValuesRef<*>?, DeviceDescription: CValuesRef<*>?, hwndParent: CValuesRef<*>?, CreationFlags: UInt, DeviceInfoData: CValuesRef<*>?): Int = memScoped { SetupDiCreateDeviceInfoA(DeviceInfoSet, DeviceName?.getPointer(this), ClassGuid?.getPointer(this), DeviceDescription?.getPointer(this), hwndParent?.getPointer(this), CreationFlags, DeviceInfoData?.getPointer(this)) }

fun SetupDiCreateDeviceInfoW(DeviceInfoSet: Long, DeviceName: CPointer<*>?, ClassGuid: CPointer<*>?, DeviceDescription: CPointer<*>?, hwndParent: CPointer<*>?, CreationFlags: UInt, DeviceInfoData: CPointer<*>?): Int = proc(procs, 187, "SETUPAPI.dll", "SetupDiCreateDeviceInfoW").toCPointer<CFunction<(Long, Long, Long, Long, Long, Int, Long) -> Int>>()!!(DeviceInfoSet, address(DeviceName), address(ClassGuid), address(DeviceDescription), address(hwndParent), CreationFlags.toInt(), address(DeviceInfoData))

fun SetupDiCreateDeviceInfoW(DeviceInfoSet: Long, DeviceName: CValuesRef<*>?, ClassGuid: CValuesRef<*>?, DeviceDescription: CValuesRef<*>?, hwndParent: CValuesRef<*>?, CreationFlags: UInt, DeviceInfoData: CValuesRef<*>?): Int = memScoped { SetupDiCreateDeviceInfoW(DeviceInfoSet, DeviceName?.getPointer(this), ClassGuid?.getPointer(this), DeviceDescription?.getPointer(this), hwndParent?.getPointer(this), CreationFlags, DeviceInfoData?.getPointer(this)) }

fun SetupDiOpenDeviceInfoA(DeviceInfoSet: Long, DeviceInstanceId: CPointer<*>?, hwndParent: CPointer<*>?, OpenFlags: UInt, DeviceInfoData: CPointer<*>?): Int = proc(procs, 188, "SETUPAPI.dll", "SetupDiOpenDeviceInfoA").toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(DeviceInfoSet, address(DeviceInstanceId), address(hwndParent), OpenFlags.toInt(), address(DeviceInfoData))

fun SetupDiOpenDeviceInfoA(DeviceInfoSet: Long, DeviceInstanceId: CValuesRef<*>?, hwndParent: CValuesRef<*>?, OpenFlags: UInt, DeviceInfoData: CValuesRef<*>?): Int = memScoped { SetupDiOpenDeviceInfoA(DeviceInfoSet, DeviceInstanceId?.getPointer(this), hwndParent?.getPointer(this), OpenFlags, DeviceInfoData?.getPointer(this)) }

fun SetupDiOpenDeviceInfoW(DeviceInfoSet: Long, DeviceInstanceId: CPointer<*>?, hwndParent: CPointer<*>?, OpenFlags: UInt, DeviceInfoData: CPointer<*>?): Int = proc(procs, 189, "SETUPAPI.dll", "SetupDiOpenDeviceInfoW").toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(DeviceInfoSet, address(DeviceInstanceId), address(hwndParent), OpenFlags.toInt(), address(DeviceInfoData))

fun SetupDiOpenDeviceInfoW(DeviceInfoSet: Long, DeviceInstanceId: CValuesRef<*>?, hwndParent: CValuesRef<*>?, OpenFlags: UInt, DeviceInfoData: CValuesRef<*>?): Int = memScoped { SetupDiOpenDeviceInfoW(DeviceInfoSet, DeviceInstanceId?.getPointer(this), hwndParent?.getPointer(this), OpenFlags, DeviceInfoData?.getPointer(this)) }

fun SetupDiGetDeviceInstanceIdA(DeviceInfoSet: Long, DeviceInfoData: CPointer<*>?, DeviceInstanceId: CPointer<*>?, DeviceInstanceIdSize: UInt, RequiredSize: CPointer<*>?): Int = proc(procs, 190, "SETUPAPI.dll", "SetupDiGetDeviceInstanceIdA").toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(DeviceInfoSet, address(DeviceInfoData), address(DeviceInstanceId), DeviceInstanceIdSize.toInt(), address(RequiredSize))

fun SetupDiGetDeviceInstanceIdA(DeviceInfoSet: Long, DeviceInfoData: CValuesRef<*>?, DeviceInstanceId: CValuesRef<*>?, DeviceInstanceIdSize: UInt, RequiredSize: CValuesRef<*>?): Int = memScoped { SetupDiGetDeviceInstanceIdA(DeviceInfoSet, DeviceInfoData?.getPointer(this), DeviceInstanceId?.getPointer(this), DeviceInstanceIdSize, RequiredSize?.getPointer(this)) }

fun SetupDiGetDeviceInstanceIdW(DeviceInfoSet: Long, DeviceInfoData: CPointer<*>?, DeviceInstanceId: CPointer<*>?, DeviceInstanceIdSize: UInt, RequiredSize: CPointer<*>?): Int = proc(procs, 191, "SETUPAPI.dll", "SetupDiGetDeviceInstanceIdW").toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(DeviceInfoSet, address(DeviceInfoData), address(DeviceInstanceId), DeviceInstanceIdSize.toInt(), address(RequiredSize))

fun SetupDiGetDeviceInstanceIdW(DeviceInfoSet: Long, DeviceInfoData: CValuesRef<*>?, DeviceInstanceId: CValuesRef<*>?, DeviceInstanceIdSize: UInt, RequiredSize: CValuesRef<*>?): Int = memScoped { SetupDiGetDeviceInstanceIdW(DeviceInfoSet, DeviceInfoData?.getPointer(this), DeviceInstanceId?.getPointer(this), DeviceInstanceIdSize, RequiredSize?.getPointer(this)) }

fun SetupDiDeleteDeviceInfo(DeviceInfoSet: Long, DeviceInfoData: CPointer<*>?): Int = proc(procs, 192, "SETUPAPI.dll", "SetupDiDeleteDeviceInfo").toCPointer<CFunction<(Long, Long) -> Int>>()!!(DeviceInfoSet, address(DeviceInfoData))

fun SetupDiDeleteDeviceInfo(DeviceInfoSet: Long, DeviceInfoData: CValuesRef<*>?): Int = memScoped { SetupDiDeleteDeviceInfo(DeviceInfoSet, DeviceInfoData?.getPointer(this)) }

fun SetupDiEnumDeviceInfo(DeviceInfoSet: Long, MemberIndex: UInt, DeviceInfoData: CPointer<*>?): Int = proc(procs, 193, "SETUPAPI.dll", "SetupDiEnumDeviceInfo").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(DeviceInfoSet, MemberIndex.toInt(), address(DeviceInfoData))

fun SetupDiEnumDeviceInfo(DeviceInfoSet: Long, MemberIndex: UInt, DeviceInfoData: CValuesRef<*>?): Int = memScoped { SetupDiEnumDeviceInfo(DeviceInfoSet, MemberIndex, DeviceInfoData?.getPointer(this)) }

fun SetupDiDestroyDeviceInfoList(DeviceInfoSet: Long): Int = proc(procs, 194, "SETUPAPI.dll", "SetupDiDestroyDeviceInfoList").toCPointer<CFunction<(Long) -> Int>>()!!(DeviceInfoSet)

fun SetupDiEnumDeviceInterfaces(DeviceInfoSet: Long, DeviceInfoData: CPointer<*>?, InterfaceClassGuid: CPointer<*>?, MemberIndex: UInt, DeviceInterfaceData: CPointer<*>?): Int = proc(procs, 195, "SETUPAPI.dll", "SetupDiEnumDeviceInterfaces").toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(DeviceInfoSet, address(DeviceInfoData), address(InterfaceClassGuid), MemberIndex.toInt(), address(DeviceInterfaceData))

fun SetupDiEnumDeviceInterfaces(DeviceInfoSet: Long, DeviceInfoData: CValuesRef<*>?, InterfaceClassGuid: CValuesRef<*>?, MemberIndex: UInt, DeviceInterfaceData: CValuesRef<*>?): Int = memScoped { SetupDiEnumDeviceInterfaces(DeviceInfoSet, DeviceInfoData?.getPointer(this), InterfaceClassGuid?.getPointer(this), MemberIndex, DeviceInterfaceData?.getPointer(this)) }

fun SetupDiCreateDeviceInterfaceA(DeviceInfoSet: Long, DeviceInfoData: CPointer<*>?, InterfaceClassGuid: CPointer<*>?, ReferenceString: CPointer<*>?, CreationFlags: UInt, DeviceInterfaceData: CPointer<*>?): Int = proc(procs, 196, "SETUPAPI.dll", "SetupDiCreateDeviceInterfaceA").toCPointer<CFunction<(Long, Long, Long, Long, Int, Long) -> Int>>()!!(DeviceInfoSet, address(DeviceInfoData), address(InterfaceClassGuid), address(ReferenceString), CreationFlags.toInt(), address(DeviceInterfaceData))

fun SetupDiCreateDeviceInterfaceA(DeviceInfoSet: Long, DeviceInfoData: CValuesRef<*>?, InterfaceClassGuid: CValuesRef<*>?, ReferenceString: CValuesRef<*>?, CreationFlags: UInt, DeviceInterfaceData: CValuesRef<*>?): Int = memScoped { SetupDiCreateDeviceInterfaceA(DeviceInfoSet, DeviceInfoData?.getPointer(this), InterfaceClassGuid?.getPointer(this), ReferenceString?.getPointer(this), CreationFlags, DeviceInterfaceData?.getPointer(this)) }

fun SetupDiCreateDeviceInterfaceW(DeviceInfoSet: Long, DeviceInfoData: CPointer<*>?, InterfaceClassGuid: CPointer<*>?, ReferenceString: CPointer<*>?, CreationFlags: UInt, DeviceInterfaceData: CPointer<*>?): Int = proc(procs, 197, "SETUPAPI.dll", "SetupDiCreateDeviceInterfaceW").toCPointer<CFunction<(Long, Long, Long, Long, Int, Long) -> Int>>()!!(DeviceInfoSet, address(DeviceInfoData), address(InterfaceClassGuid), address(ReferenceString), CreationFlags.toInt(), address(DeviceInterfaceData))

fun SetupDiCreateDeviceInterfaceW(DeviceInfoSet: Long, DeviceInfoData: CValuesRef<*>?, InterfaceClassGuid: CValuesRef<*>?, ReferenceString: CValuesRef<*>?, CreationFlags: UInt, DeviceInterfaceData: CValuesRef<*>?): Int = memScoped { SetupDiCreateDeviceInterfaceW(DeviceInfoSet, DeviceInfoData?.getPointer(this), InterfaceClassGuid?.getPointer(this), ReferenceString?.getPointer(this), CreationFlags, DeviceInterfaceData?.getPointer(this)) }

fun SetupDiOpenDeviceInterfaceA(DeviceInfoSet: Long, DevicePath: CPointer<*>?, OpenFlags: UInt, DeviceInterfaceData: CPointer<*>?): Int = proc(procs, 198, "SETUPAPI.dll", "SetupDiOpenDeviceInterfaceA").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(DeviceInfoSet, address(DevicePath), OpenFlags.toInt(), address(DeviceInterfaceData))

fun SetupDiOpenDeviceInterfaceA(DeviceInfoSet: Long, DevicePath: CValuesRef<*>?, OpenFlags: UInt, DeviceInterfaceData: CValuesRef<*>?): Int = memScoped { SetupDiOpenDeviceInterfaceA(DeviceInfoSet, DevicePath?.getPointer(this), OpenFlags, DeviceInterfaceData?.getPointer(this)) }

fun SetupDiOpenDeviceInterfaceW(DeviceInfoSet: Long, DevicePath: CPointer<*>?, OpenFlags: UInt, DeviceInterfaceData: CPointer<*>?): Int = proc(procs, 199, "SETUPAPI.dll", "SetupDiOpenDeviceInterfaceW").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(DeviceInfoSet, address(DevicePath), OpenFlags.toInt(), address(DeviceInterfaceData))

fun SetupDiOpenDeviceInterfaceW(DeviceInfoSet: Long, DevicePath: CValuesRef<*>?, OpenFlags: UInt, DeviceInterfaceData: CValuesRef<*>?): Int = memScoped { SetupDiOpenDeviceInterfaceW(DeviceInfoSet, DevicePath?.getPointer(this), OpenFlags, DeviceInterfaceData?.getPointer(this)) }

fun SetupDiGetDeviceInterfaceAlias(DeviceInfoSet: Long, DeviceInterfaceData: CPointer<*>?, AliasInterfaceClassGuid: CPointer<*>?, AliasDeviceInterfaceData: CPointer<*>?): Int = proc(procs, 200, "SETUPAPI.dll", "SetupDiGetDeviceInterfaceAlias").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(DeviceInfoSet, address(DeviceInterfaceData), address(AliasInterfaceClassGuid), address(AliasDeviceInterfaceData))

fun SetupDiGetDeviceInterfaceAlias(DeviceInfoSet: Long, DeviceInterfaceData: CValuesRef<*>?, AliasInterfaceClassGuid: CValuesRef<*>?, AliasDeviceInterfaceData: CValuesRef<*>?): Int = memScoped { SetupDiGetDeviceInterfaceAlias(DeviceInfoSet, DeviceInterfaceData?.getPointer(this), AliasInterfaceClassGuid?.getPointer(this), AliasDeviceInterfaceData?.getPointer(this)) }

fun SetupDiDeleteDeviceInterfaceData(DeviceInfoSet: Long, DeviceInterfaceData: CPointer<*>?): Int = proc(procs, 201, "SETUPAPI.dll", "SetupDiDeleteDeviceInterfaceData").toCPointer<CFunction<(Long, Long) -> Int>>()!!(DeviceInfoSet, address(DeviceInterfaceData))

fun SetupDiDeleteDeviceInterfaceData(DeviceInfoSet: Long, DeviceInterfaceData: CValuesRef<*>?): Int = memScoped { SetupDiDeleteDeviceInterfaceData(DeviceInfoSet, DeviceInterfaceData?.getPointer(this)) }

fun SetupDiRemoveDeviceInterface(DeviceInfoSet: Long, DeviceInterfaceData: CPointer<*>?): Int = proc(procs, 202, "SETUPAPI.dll", "SetupDiRemoveDeviceInterface").toCPointer<CFunction<(Long, Long) -> Int>>()!!(DeviceInfoSet, address(DeviceInterfaceData))

fun SetupDiRemoveDeviceInterface(DeviceInfoSet: Long, DeviceInterfaceData: CValuesRef<*>?): Int = memScoped { SetupDiRemoveDeviceInterface(DeviceInfoSet, DeviceInterfaceData?.getPointer(this)) }

fun SetupDiGetDeviceInterfaceDetailA(DeviceInfoSet: Long, DeviceInterfaceData: CPointer<*>?, DeviceInterfaceDetailData: CPointer<*>?, DeviceInterfaceDetailDataSize: UInt, RequiredSize: CPointer<*>?, DeviceInfoData: CPointer<*>?): Int = proc(procs, 203, "SETUPAPI.dll", "SetupDiGetDeviceInterfaceDetailA").toCPointer<CFunction<(Long, Long, Long, Int, Long, Long) -> Int>>()!!(DeviceInfoSet, address(DeviceInterfaceData), address(DeviceInterfaceDetailData), DeviceInterfaceDetailDataSize.toInt(), address(RequiredSize), address(DeviceInfoData))

fun SetupDiGetDeviceInterfaceDetailA(DeviceInfoSet: Long, DeviceInterfaceData: CValuesRef<*>?, DeviceInterfaceDetailData: CValuesRef<*>?, DeviceInterfaceDetailDataSize: UInt, RequiredSize: CValuesRef<*>?, DeviceInfoData: CValuesRef<*>?): Int = memScoped { SetupDiGetDeviceInterfaceDetailA(DeviceInfoSet, DeviceInterfaceData?.getPointer(this), DeviceInterfaceDetailData?.getPointer(this), DeviceInterfaceDetailDataSize, RequiredSize?.getPointer(this), DeviceInfoData?.getPointer(this)) }

fun SetupDiGetDeviceInterfaceDetailW(DeviceInfoSet: Long, DeviceInterfaceData: CPointer<*>?, DeviceInterfaceDetailData: CPointer<*>?, DeviceInterfaceDetailDataSize: UInt, RequiredSize: CPointer<*>?, DeviceInfoData: CPointer<*>?): Int = proc(procs, 204, "SETUPAPI.dll", "SetupDiGetDeviceInterfaceDetailW").toCPointer<CFunction<(Long, Long, Long, Int, Long, Long) -> Int>>()!!(DeviceInfoSet, address(DeviceInterfaceData), address(DeviceInterfaceDetailData), DeviceInterfaceDetailDataSize.toInt(), address(RequiredSize), address(DeviceInfoData))

fun SetupDiGetDeviceInterfaceDetailW(DeviceInfoSet: Long, DeviceInterfaceData: CValuesRef<*>?, DeviceInterfaceDetailData: CValuesRef<*>?, DeviceInterfaceDetailDataSize: UInt, RequiredSize: CValuesRef<*>?, DeviceInfoData: CValuesRef<*>?): Int = memScoped { SetupDiGetDeviceInterfaceDetailW(DeviceInfoSet, DeviceInterfaceData?.getPointer(this), DeviceInterfaceDetailData?.getPointer(this), DeviceInterfaceDetailDataSize, RequiredSize?.getPointer(this), DeviceInfoData?.getPointer(this)) }

fun SetupDiInstallDeviceInterfaces(DeviceInfoSet: Long, DeviceInfoData: CPointer<*>?): Int = proc(procs, 205, "SETUPAPI.dll", "SetupDiInstallDeviceInterfaces").toCPointer<CFunction<(Long, Long) -> Int>>()!!(DeviceInfoSet, address(DeviceInfoData))

fun SetupDiInstallDeviceInterfaces(DeviceInfoSet: Long, DeviceInfoData: CValuesRef<*>?): Int = memScoped { SetupDiInstallDeviceInterfaces(DeviceInfoSet, DeviceInfoData?.getPointer(this)) }

fun SetupDiSetDeviceInterfaceDefault(DeviceInfoSet: Long, DeviceInterfaceData: CPointer<*>?, Flags: UInt, Reserved: CPointer<*>?): Int = proc(procs, 206, "SETUPAPI.dll", "SetupDiSetDeviceInterfaceDefault").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(DeviceInfoSet, address(DeviceInterfaceData), Flags.toInt(), address(Reserved))

fun SetupDiSetDeviceInterfaceDefault(DeviceInfoSet: Long, DeviceInterfaceData: CValuesRef<*>?, Flags: UInt, Reserved: CValuesRef<*>?): Int = memScoped { SetupDiSetDeviceInterfaceDefault(DeviceInfoSet, DeviceInterfaceData?.getPointer(this), Flags, Reserved?.getPointer(this)) }

fun SetupDiRegisterDeviceInfo(DeviceInfoSet: Long, DeviceInfoData: CPointer<*>?, Flags: UInt, CompareProc: CPointer<*>?, CompareContext: CPointer<*>?, DupDeviceInfoData: CPointer<*>?): Int = proc(procs, 207, "SETUPAPI.dll", "SetupDiRegisterDeviceInfo").toCPointer<CFunction<(Long, Long, Int, Long, Long, Long) -> Int>>()!!(DeviceInfoSet, address(DeviceInfoData), Flags.toInt(), address(CompareProc), address(CompareContext), address(DupDeviceInfoData))

fun SetupDiRegisterDeviceInfo(DeviceInfoSet: Long, DeviceInfoData: CValuesRef<*>?, Flags: UInt, CompareProc: CValuesRef<*>?, CompareContext: CValuesRef<*>?, DupDeviceInfoData: CValuesRef<*>?): Int = memScoped { SetupDiRegisterDeviceInfo(DeviceInfoSet, DeviceInfoData?.getPointer(this), Flags, CompareProc?.getPointer(this), CompareContext?.getPointer(this), DupDeviceInfoData?.getPointer(this)) }

fun SetupDiBuildDriverInfoList(DeviceInfoSet: Long, DeviceInfoData: CPointer<*>?, DriverType: UInt): Int = proc(procs, 208, "SETUPAPI.dll", "SetupDiBuildDriverInfoList").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(DeviceInfoSet, address(DeviceInfoData), DriverType.toInt())

fun SetupDiBuildDriverInfoList(DeviceInfoSet: Long, DeviceInfoData: CValuesRef<*>?, DriverType: UInt): Int = memScoped { SetupDiBuildDriverInfoList(DeviceInfoSet, DeviceInfoData?.getPointer(this), DriverType) }

fun SetupDiCancelDriverInfoSearch(DeviceInfoSet: Long): Int = proc(procs, 209, "SETUPAPI.dll", "SetupDiCancelDriverInfoSearch").toCPointer<CFunction<(Long) -> Int>>()!!(DeviceInfoSet)

fun SetupDiEnumDriverInfoA(DeviceInfoSet: Long, DeviceInfoData: CPointer<*>?, DriverType: UInt, MemberIndex: UInt, DriverInfoData: CPointer<*>?): Int = proc(procs, 210, "SETUPAPI.dll", "SetupDiEnumDriverInfoA").toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(DeviceInfoSet, address(DeviceInfoData), DriverType.toInt(), MemberIndex.toInt(), address(DriverInfoData))

fun SetupDiEnumDriverInfoA(DeviceInfoSet: Long, DeviceInfoData: CValuesRef<*>?, DriverType: UInt, MemberIndex: UInt, DriverInfoData: CValuesRef<*>?): Int = memScoped { SetupDiEnumDriverInfoA(DeviceInfoSet, DeviceInfoData?.getPointer(this), DriverType, MemberIndex, DriverInfoData?.getPointer(this)) }

fun SetupDiEnumDriverInfoW(DeviceInfoSet: Long, DeviceInfoData: CPointer<*>?, DriverType: UInt, MemberIndex: UInt, DriverInfoData: CPointer<*>?): Int = proc(procs, 211, "SETUPAPI.dll", "SetupDiEnumDriverInfoW").toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(DeviceInfoSet, address(DeviceInfoData), DriverType.toInt(), MemberIndex.toInt(), address(DriverInfoData))

fun SetupDiEnumDriverInfoW(DeviceInfoSet: Long, DeviceInfoData: CValuesRef<*>?, DriverType: UInt, MemberIndex: UInt, DriverInfoData: CValuesRef<*>?): Int = memScoped { SetupDiEnumDriverInfoW(DeviceInfoSet, DeviceInfoData?.getPointer(this), DriverType, MemberIndex, DriverInfoData?.getPointer(this)) }

fun SetupDiGetSelectedDriverA(DeviceInfoSet: Long, DeviceInfoData: CPointer<*>?, DriverInfoData: CPointer<*>?): Int = proc(procs, 212, "SETUPAPI.dll", "SetupDiGetSelectedDriverA").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(DeviceInfoSet, address(DeviceInfoData), address(DriverInfoData))

fun SetupDiGetSelectedDriverA(DeviceInfoSet: Long, DeviceInfoData: CValuesRef<*>?, DriverInfoData: CValuesRef<*>?): Int = memScoped { SetupDiGetSelectedDriverA(DeviceInfoSet, DeviceInfoData?.getPointer(this), DriverInfoData?.getPointer(this)) }

fun SetupDiGetSelectedDriverW(DeviceInfoSet: Long, DeviceInfoData: CPointer<*>?, DriverInfoData: CPointer<*>?): Int = proc(procs, 213, "SETUPAPI.dll", "SetupDiGetSelectedDriverW").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(DeviceInfoSet, address(DeviceInfoData), address(DriverInfoData))

fun SetupDiGetSelectedDriverW(DeviceInfoSet: Long, DeviceInfoData: CValuesRef<*>?, DriverInfoData: CValuesRef<*>?): Int = memScoped { SetupDiGetSelectedDriverW(DeviceInfoSet, DeviceInfoData?.getPointer(this), DriverInfoData?.getPointer(this)) }

fun SetupDiSetSelectedDriverA(DeviceInfoSet: Long, DeviceInfoData: CPointer<*>?, DriverInfoData: CPointer<*>?): Int = proc(procs, 214, "SETUPAPI.dll", "SetupDiSetSelectedDriverA").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(DeviceInfoSet, address(DeviceInfoData), address(DriverInfoData))

fun SetupDiSetSelectedDriverA(DeviceInfoSet: Long, DeviceInfoData: CValuesRef<*>?, DriverInfoData: CValuesRef<*>?): Int = memScoped { SetupDiSetSelectedDriverA(DeviceInfoSet, DeviceInfoData?.getPointer(this), DriverInfoData?.getPointer(this)) }

fun SetupDiSetSelectedDriverW(DeviceInfoSet: Long, DeviceInfoData: CPointer<*>?, DriverInfoData: CPointer<*>?): Int = proc(procs, 215, "SETUPAPI.dll", "SetupDiSetSelectedDriverW").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(DeviceInfoSet, address(DeviceInfoData), address(DriverInfoData))

fun SetupDiSetSelectedDriverW(DeviceInfoSet: Long, DeviceInfoData: CValuesRef<*>?, DriverInfoData: CValuesRef<*>?): Int = memScoped { SetupDiSetSelectedDriverW(DeviceInfoSet, DeviceInfoData?.getPointer(this), DriverInfoData?.getPointer(this)) }

fun SetupDiGetDriverInfoDetailA(DeviceInfoSet: Long, DeviceInfoData: CPointer<*>?, DriverInfoData: CPointer<*>?, DriverInfoDetailData: CPointer<*>?, DriverInfoDetailDataSize: UInt, RequiredSize: CPointer<*>?): Int = proc(procs, 216, "SETUPAPI.dll", "SetupDiGetDriverInfoDetailA").toCPointer<CFunction<(Long, Long, Long, Long, Int, Long) -> Int>>()!!(DeviceInfoSet, address(DeviceInfoData), address(DriverInfoData), address(DriverInfoDetailData), DriverInfoDetailDataSize.toInt(), address(RequiredSize))

fun SetupDiGetDriverInfoDetailA(DeviceInfoSet: Long, DeviceInfoData: CValuesRef<*>?, DriverInfoData: CValuesRef<*>?, DriverInfoDetailData: CValuesRef<*>?, DriverInfoDetailDataSize: UInt, RequiredSize: CValuesRef<*>?): Int = memScoped { SetupDiGetDriverInfoDetailA(DeviceInfoSet, DeviceInfoData?.getPointer(this), DriverInfoData?.getPointer(this), DriverInfoDetailData?.getPointer(this), DriverInfoDetailDataSize, RequiredSize?.getPointer(this)) }

fun SetupDiGetDriverInfoDetailW(DeviceInfoSet: Long, DeviceInfoData: CPointer<*>?, DriverInfoData: CPointer<*>?, DriverInfoDetailData: CPointer<*>?, DriverInfoDetailDataSize: UInt, RequiredSize: CPointer<*>?): Int = proc(procs, 217, "SETUPAPI.dll", "SetupDiGetDriverInfoDetailW").toCPointer<CFunction<(Long, Long, Long, Long, Int, Long) -> Int>>()!!(DeviceInfoSet, address(DeviceInfoData), address(DriverInfoData), address(DriverInfoDetailData), DriverInfoDetailDataSize.toInt(), address(RequiredSize))

fun SetupDiGetDriverInfoDetailW(DeviceInfoSet: Long, DeviceInfoData: CValuesRef<*>?, DriverInfoData: CValuesRef<*>?, DriverInfoDetailData: CValuesRef<*>?, DriverInfoDetailDataSize: UInt, RequiredSize: CValuesRef<*>?): Int = memScoped { SetupDiGetDriverInfoDetailW(DeviceInfoSet, DeviceInfoData?.getPointer(this), DriverInfoData?.getPointer(this), DriverInfoDetailData?.getPointer(this), DriverInfoDetailDataSize, RequiredSize?.getPointer(this)) }

fun SetupDiDestroyDriverInfoList(DeviceInfoSet: Long, DeviceInfoData: CPointer<*>?, DriverType: UInt): Int = proc(procs, 218, "SETUPAPI.dll", "SetupDiDestroyDriverInfoList").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(DeviceInfoSet, address(DeviceInfoData), DriverType.toInt())

fun SetupDiDestroyDriverInfoList(DeviceInfoSet: Long, DeviceInfoData: CValuesRef<*>?, DriverType: UInt): Int = memScoped { SetupDiDestroyDriverInfoList(DeviceInfoSet, DeviceInfoData?.getPointer(this), DriverType) }

fun SetupDiGetClassDevsA(ClassGuid: CPointer<*>?, Enumerator: CPointer<*>?, hwndParent: CPointer<*>?, Flags: UInt): Long = proc(procs, 219, "SETUPAPI.dll", "SetupDiGetClassDevsA").toCPointer<CFunction<(Long, Long, Long, Int) -> Long>>()!!(address(ClassGuid), address(Enumerator), address(hwndParent), Flags.toInt())

fun SetupDiGetClassDevsA(ClassGuid: CValuesRef<*>?, Enumerator: CValuesRef<*>?, hwndParent: CValuesRef<*>?, Flags: UInt): Long = memScoped { SetupDiGetClassDevsA(ClassGuid?.getPointer(this), Enumerator?.getPointer(this), hwndParent?.getPointer(this), Flags) }

fun SetupDiGetClassDevsW(ClassGuid: CPointer<*>?, Enumerator: CPointer<*>?, hwndParent: CPointer<*>?, Flags: UInt): Long = proc(procs, 220, "SETUPAPI.dll", "SetupDiGetClassDevsW").toCPointer<CFunction<(Long, Long, Long, Int) -> Long>>()!!(address(ClassGuid), address(Enumerator), address(hwndParent), Flags.toInt())

fun SetupDiGetClassDevsW(ClassGuid: CValuesRef<*>?, Enumerator: CValuesRef<*>?, hwndParent: CValuesRef<*>?, Flags: UInt): Long = memScoped { SetupDiGetClassDevsW(ClassGuid?.getPointer(this), Enumerator?.getPointer(this), hwndParent?.getPointer(this), Flags) }

fun SetupDiGetClassDevsExA(ClassGuid: CPointer<*>?, Enumerator: CPointer<*>?, hwndParent: CPointer<*>?, Flags: UInt, DeviceInfoSet: Long, MachineName: CPointer<*>?, Reserved: CPointer<*>?): Long = proc(procs, 221, "SETUPAPI.dll", "SetupDiGetClassDevsExA").toCPointer<CFunction<(Long, Long, Long, Int, Long, Long, Long) -> Long>>()!!(address(ClassGuid), address(Enumerator), address(hwndParent), Flags.toInt(), DeviceInfoSet, address(MachineName), address(Reserved))

fun SetupDiGetClassDevsExA(ClassGuid: CValuesRef<*>?, Enumerator: CValuesRef<*>?, hwndParent: CValuesRef<*>?, Flags: UInt, DeviceInfoSet: Long, MachineName: CValuesRef<*>?, Reserved: CValuesRef<*>?): Long = memScoped { SetupDiGetClassDevsExA(ClassGuid?.getPointer(this), Enumerator?.getPointer(this), hwndParent?.getPointer(this), Flags, DeviceInfoSet, MachineName?.getPointer(this), Reserved?.getPointer(this)) }

fun SetupDiGetClassDevsExW(ClassGuid: CPointer<*>?, Enumerator: CPointer<*>?, hwndParent: CPointer<*>?, Flags: UInt, DeviceInfoSet: Long, MachineName: CPointer<*>?, Reserved: CPointer<*>?): Long = proc(procs, 222, "SETUPAPI.dll", "SetupDiGetClassDevsExW").toCPointer<CFunction<(Long, Long, Long, Int, Long, Long, Long) -> Long>>()!!(address(ClassGuid), address(Enumerator), address(hwndParent), Flags.toInt(), DeviceInfoSet, address(MachineName), address(Reserved))

fun SetupDiGetClassDevsExW(ClassGuid: CValuesRef<*>?, Enumerator: CValuesRef<*>?, hwndParent: CValuesRef<*>?, Flags: UInt, DeviceInfoSet: Long, MachineName: CValuesRef<*>?, Reserved: CValuesRef<*>?): Long = memScoped { SetupDiGetClassDevsExW(ClassGuid?.getPointer(this), Enumerator?.getPointer(this), hwndParent?.getPointer(this), Flags, DeviceInfoSet, MachineName?.getPointer(this), Reserved?.getPointer(this)) }

fun SetupDiGetINFClassA(InfName: CPointer<*>?, ClassGuid: CPointer<*>?, ClassName: CPointer<*>?, ClassNameSize: UInt, RequiredSize: CPointer<*>?): Int = proc(procs, 223, "SETUPAPI.dll", "SetupDiGetINFClassA").toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(InfName), address(ClassGuid), address(ClassName), ClassNameSize.toInt(), address(RequiredSize))

fun SetupDiGetINFClassA(InfName: CValuesRef<*>?, ClassGuid: CValuesRef<*>?, ClassName: CValuesRef<*>?, ClassNameSize: UInt, RequiredSize: CValuesRef<*>?): Int = memScoped { SetupDiGetINFClassA(InfName?.getPointer(this), ClassGuid?.getPointer(this), ClassName?.getPointer(this), ClassNameSize, RequiredSize?.getPointer(this)) }

fun SetupDiGetINFClassW(InfName: CPointer<*>?, ClassGuid: CPointer<*>?, ClassName: CPointer<*>?, ClassNameSize: UInt, RequiredSize: CPointer<*>?): Int = proc(procs, 224, "SETUPAPI.dll", "SetupDiGetINFClassW").toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(InfName), address(ClassGuid), address(ClassName), ClassNameSize.toInt(), address(RequiredSize))

fun SetupDiGetINFClassW(InfName: CValuesRef<*>?, ClassGuid: CValuesRef<*>?, ClassName: CValuesRef<*>?, ClassNameSize: UInt, RequiredSize: CValuesRef<*>?): Int = memScoped { SetupDiGetINFClassW(InfName?.getPointer(this), ClassGuid?.getPointer(this), ClassName?.getPointer(this), ClassNameSize, RequiredSize?.getPointer(this)) }

fun SetupDiBuildClassInfoList(Flags: UInt, ClassGuidList: CPointer<*>?, ClassGuidListSize: UInt, RequiredSize: CPointer<*>?): Int = proc(procs, 225, "SETUPAPI.dll", "SetupDiBuildClassInfoList").toCPointer<CFunction<(Int, Long, Int, Long) -> Int>>()!!(Flags.toInt(), address(ClassGuidList), ClassGuidListSize.toInt(), address(RequiredSize))

fun SetupDiBuildClassInfoList(Flags: UInt, ClassGuidList: CValuesRef<*>?, ClassGuidListSize: UInt, RequiredSize: CValuesRef<*>?): Int = memScoped { SetupDiBuildClassInfoList(Flags, ClassGuidList?.getPointer(this), ClassGuidListSize, RequiredSize?.getPointer(this)) }

fun SetupDiBuildClassInfoListExA(Flags: UInt, ClassGuidList: CPointer<*>?, ClassGuidListSize: UInt, RequiredSize: CPointer<*>?, MachineName: CPointer<*>?, Reserved: CPointer<*>?): Int = proc(procs, 226, "SETUPAPI.dll", "SetupDiBuildClassInfoListExA").toCPointer<CFunction<(Int, Long, Int, Long, Long, Long) -> Int>>()!!(Flags.toInt(), address(ClassGuidList), ClassGuidListSize.toInt(), address(RequiredSize), address(MachineName), address(Reserved))

fun SetupDiBuildClassInfoListExA(Flags: UInt, ClassGuidList: CValuesRef<*>?, ClassGuidListSize: UInt, RequiredSize: CValuesRef<*>?, MachineName: CValuesRef<*>?, Reserved: CValuesRef<*>?): Int = memScoped { SetupDiBuildClassInfoListExA(Flags, ClassGuidList?.getPointer(this), ClassGuidListSize, RequiredSize?.getPointer(this), MachineName?.getPointer(this), Reserved?.getPointer(this)) }

fun SetupDiBuildClassInfoListExW(Flags: UInt, ClassGuidList: CPointer<*>?, ClassGuidListSize: UInt, RequiredSize: CPointer<*>?, MachineName: CPointer<*>?, Reserved: CPointer<*>?): Int = proc(procs, 227, "SETUPAPI.dll", "SetupDiBuildClassInfoListExW").toCPointer<CFunction<(Int, Long, Int, Long, Long, Long) -> Int>>()!!(Flags.toInt(), address(ClassGuidList), ClassGuidListSize.toInt(), address(RequiredSize), address(MachineName), address(Reserved))

fun SetupDiBuildClassInfoListExW(Flags: UInt, ClassGuidList: CValuesRef<*>?, ClassGuidListSize: UInt, RequiredSize: CValuesRef<*>?, MachineName: CValuesRef<*>?, Reserved: CValuesRef<*>?): Int = memScoped { SetupDiBuildClassInfoListExW(Flags, ClassGuidList?.getPointer(this), ClassGuidListSize, RequiredSize?.getPointer(this), MachineName?.getPointer(this), Reserved?.getPointer(this)) }

fun SetupDiGetClassDescriptionA(ClassGuid: CPointer<*>?, ClassDescription: CPointer<*>?, ClassDescriptionSize: UInt, RequiredSize: CPointer<*>?): Int = proc(procs, 228, "SETUPAPI.dll", "SetupDiGetClassDescriptionA").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(ClassGuid), address(ClassDescription), ClassDescriptionSize.toInt(), address(RequiredSize))

fun SetupDiGetClassDescriptionA(ClassGuid: CValuesRef<*>?, ClassDescription: CValuesRef<*>?, ClassDescriptionSize: UInt, RequiredSize: CValuesRef<*>?): Int = memScoped { SetupDiGetClassDescriptionA(ClassGuid?.getPointer(this), ClassDescription?.getPointer(this), ClassDescriptionSize, RequiredSize?.getPointer(this)) }

fun SetupDiGetClassDescriptionW(ClassGuid: CPointer<*>?, ClassDescription: CPointer<*>?, ClassDescriptionSize: UInt, RequiredSize: CPointer<*>?): Int = proc(procs, 229, "SETUPAPI.dll", "SetupDiGetClassDescriptionW").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(ClassGuid), address(ClassDescription), ClassDescriptionSize.toInt(), address(RequiredSize))

fun SetupDiGetClassDescriptionW(ClassGuid: CValuesRef<*>?, ClassDescription: CValuesRef<*>?, ClassDescriptionSize: UInt, RequiredSize: CValuesRef<*>?): Int = memScoped { SetupDiGetClassDescriptionW(ClassGuid?.getPointer(this), ClassDescription?.getPointer(this), ClassDescriptionSize, RequiredSize?.getPointer(this)) }

fun SetupDiGetClassDescriptionExA(ClassGuid: CPointer<*>?, ClassDescription: CPointer<*>?, ClassDescriptionSize: UInt, RequiredSize: CPointer<*>?, MachineName: CPointer<*>?, Reserved: CPointer<*>?): Int = proc(procs, 230, "SETUPAPI.dll", "SetupDiGetClassDescriptionExA").toCPointer<CFunction<(Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(ClassGuid), address(ClassDescription), ClassDescriptionSize.toInt(), address(RequiredSize), address(MachineName), address(Reserved))

fun SetupDiGetClassDescriptionExA(ClassGuid: CValuesRef<*>?, ClassDescription: CValuesRef<*>?, ClassDescriptionSize: UInt, RequiredSize: CValuesRef<*>?, MachineName: CValuesRef<*>?, Reserved: CValuesRef<*>?): Int = memScoped { SetupDiGetClassDescriptionExA(ClassGuid?.getPointer(this), ClassDescription?.getPointer(this), ClassDescriptionSize, RequiredSize?.getPointer(this), MachineName?.getPointer(this), Reserved?.getPointer(this)) }

fun SetupDiGetClassDescriptionExW(ClassGuid: CPointer<*>?, ClassDescription: CPointer<*>?, ClassDescriptionSize: UInt, RequiredSize: CPointer<*>?, MachineName: CPointer<*>?, Reserved: CPointer<*>?): Int = proc(procs, 231, "SETUPAPI.dll", "SetupDiGetClassDescriptionExW").toCPointer<CFunction<(Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(ClassGuid), address(ClassDescription), ClassDescriptionSize.toInt(), address(RequiredSize), address(MachineName), address(Reserved))

fun SetupDiGetClassDescriptionExW(ClassGuid: CValuesRef<*>?, ClassDescription: CValuesRef<*>?, ClassDescriptionSize: UInt, RequiredSize: CValuesRef<*>?, MachineName: CValuesRef<*>?, Reserved: CValuesRef<*>?): Int = memScoped { SetupDiGetClassDescriptionExW(ClassGuid?.getPointer(this), ClassDescription?.getPointer(this), ClassDescriptionSize, RequiredSize?.getPointer(this), MachineName?.getPointer(this), Reserved?.getPointer(this)) }

fun SetupDiCallClassInstaller(InstallFunction: UInt, DeviceInfoSet: Long, DeviceInfoData: CPointer<*>?): Int = proc(procs, 232, "SETUPAPI.dll", "SetupDiCallClassInstaller").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(InstallFunction.toInt(), DeviceInfoSet, address(DeviceInfoData))

fun SetupDiCallClassInstaller(InstallFunction: UInt, DeviceInfoSet: Long, DeviceInfoData: CValuesRef<*>?): Int = memScoped { SetupDiCallClassInstaller(InstallFunction, DeviceInfoSet, DeviceInfoData?.getPointer(this)) }

fun SetupDiSelectDevice(DeviceInfoSet: Long, DeviceInfoData: CPointer<*>?): Int = proc(procs, 233, "SETUPAPI.dll", "SetupDiSelectDevice").toCPointer<CFunction<(Long, Long) -> Int>>()!!(DeviceInfoSet, address(DeviceInfoData))

fun SetupDiSelectDevice(DeviceInfoSet: Long, DeviceInfoData: CValuesRef<*>?): Int = memScoped { SetupDiSelectDevice(DeviceInfoSet, DeviceInfoData?.getPointer(this)) }

fun SetupDiSelectBestCompatDrv(DeviceInfoSet: Long, DeviceInfoData: CPointer<*>?): Int = proc(procs, 234, "SETUPAPI.dll", "SetupDiSelectBestCompatDrv").toCPointer<CFunction<(Long, Long) -> Int>>()!!(DeviceInfoSet, address(DeviceInfoData))

fun SetupDiSelectBestCompatDrv(DeviceInfoSet: Long, DeviceInfoData: CValuesRef<*>?): Int = memScoped { SetupDiSelectBestCompatDrv(DeviceInfoSet, DeviceInfoData?.getPointer(this)) }

fun SetupDiInstallDevice(DeviceInfoSet: Long, DeviceInfoData: CPointer<*>?): Int = proc(procs, 235, "SETUPAPI.dll", "SetupDiInstallDevice").toCPointer<CFunction<(Long, Long) -> Int>>()!!(DeviceInfoSet, address(DeviceInfoData))

fun SetupDiInstallDevice(DeviceInfoSet: Long, DeviceInfoData: CValuesRef<*>?): Int = memScoped { SetupDiInstallDevice(DeviceInfoSet, DeviceInfoData?.getPointer(this)) }

fun SetupDiInstallDriverFiles(DeviceInfoSet: Long, DeviceInfoData: CPointer<*>?): Int = proc(procs, 236, "SETUPAPI.dll", "SetupDiInstallDriverFiles").toCPointer<CFunction<(Long, Long) -> Int>>()!!(DeviceInfoSet, address(DeviceInfoData))

fun SetupDiInstallDriverFiles(DeviceInfoSet: Long, DeviceInfoData: CValuesRef<*>?): Int = memScoped { SetupDiInstallDriverFiles(DeviceInfoSet, DeviceInfoData?.getPointer(this)) }

fun SetupDiRegisterCoDeviceInstallers(DeviceInfoSet: Long, DeviceInfoData: CPointer<*>?): Int = proc(procs, 237, "SETUPAPI.dll", "SetupDiRegisterCoDeviceInstallers").toCPointer<CFunction<(Long, Long) -> Int>>()!!(DeviceInfoSet, address(DeviceInfoData))

fun SetupDiRegisterCoDeviceInstallers(DeviceInfoSet: Long, DeviceInfoData: CValuesRef<*>?): Int = memScoped { SetupDiRegisterCoDeviceInstallers(DeviceInfoSet, DeviceInfoData?.getPointer(this)) }

fun SetupDiRemoveDevice(DeviceInfoSet: Long, DeviceInfoData: CPointer<*>?): Int = proc(procs, 238, "SETUPAPI.dll", "SetupDiRemoveDevice").toCPointer<CFunction<(Long, Long) -> Int>>()!!(DeviceInfoSet, address(DeviceInfoData))

fun SetupDiRemoveDevice(DeviceInfoSet: Long, DeviceInfoData: CValuesRef<*>?): Int = memScoped { SetupDiRemoveDevice(DeviceInfoSet, DeviceInfoData?.getPointer(this)) }

fun SetupDiUnremoveDevice(DeviceInfoSet: Long, DeviceInfoData: CPointer<*>?): Int = proc(procs, 239, "SETUPAPI.dll", "SetupDiUnremoveDevice").toCPointer<CFunction<(Long, Long) -> Int>>()!!(DeviceInfoSet, address(DeviceInfoData))

fun SetupDiUnremoveDevice(DeviceInfoSet: Long, DeviceInfoData: CValuesRef<*>?): Int = memScoped { SetupDiUnremoveDevice(DeviceInfoSet, DeviceInfoData?.getPointer(this)) }

fun SetupDiRestartDevices(DeviceInfoSet: Long, DeviceInfoData: CPointer<*>?): Int = proc(procs, 240, "SETUPAPI.dll", "SetupDiRestartDevices").toCPointer<CFunction<(Long, Long) -> Int>>()!!(DeviceInfoSet, address(DeviceInfoData))

fun SetupDiRestartDevices(DeviceInfoSet: Long, DeviceInfoData: CValuesRef<*>?): Int = memScoped { SetupDiRestartDevices(DeviceInfoSet, DeviceInfoData?.getPointer(this)) }

fun SetupDiChangeState(DeviceInfoSet: Long, DeviceInfoData: CPointer<*>?): Int = proc(procs, 241, "SETUPAPI.dll", "SetupDiChangeState").toCPointer<CFunction<(Long, Long) -> Int>>()!!(DeviceInfoSet, address(DeviceInfoData))

fun SetupDiChangeState(DeviceInfoSet: Long, DeviceInfoData: CValuesRef<*>?): Int = memScoped { SetupDiChangeState(DeviceInfoSet, DeviceInfoData?.getPointer(this)) }

fun SetupDiInstallClassA(hwndParent: CPointer<*>?, InfFileName: CPointer<*>?, Flags: UInt, FileQueue: CPointer<*>?): Int = proc(procs, 242, "SETUPAPI.dll", "SetupDiInstallClassA").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(hwndParent), address(InfFileName), Flags.toInt(), address(FileQueue))

fun SetupDiInstallClassA(hwndParent: CValuesRef<*>?, InfFileName: CValuesRef<*>?, Flags: UInt, FileQueue: CValuesRef<*>?): Int = memScoped { SetupDiInstallClassA(hwndParent?.getPointer(this), InfFileName?.getPointer(this), Flags, FileQueue?.getPointer(this)) }

fun SetupDiInstallClassW(hwndParent: CPointer<*>?, InfFileName: CPointer<*>?, Flags: UInt, FileQueue: CPointer<*>?): Int = proc(procs, 243, "SETUPAPI.dll", "SetupDiInstallClassW").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(hwndParent), address(InfFileName), Flags.toInt(), address(FileQueue))

fun SetupDiInstallClassW(hwndParent: CValuesRef<*>?, InfFileName: CValuesRef<*>?, Flags: UInt, FileQueue: CValuesRef<*>?): Int = memScoped { SetupDiInstallClassW(hwndParent?.getPointer(this), InfFileName?.getPointer(this), Flags, FileQueue?.getPointer(this)) }

fun SetupDiInstallClassExA(hwndParent: CPointer<*>?, InfFileName: CPointer<*>?, Flags: UInt, FileQueue: CPointer<*>?, InterfaceClassGuid: CPointer<*>?, Reserved1: CPointer<*>?, Reserved2: CPointer<*>?): Int = proc(procs, 244, "SETUPAPI.dll", "SetupDiInstallClassExA").toCPointer<CFunction<(Long, Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(hwndParent), address(InfFileName), Flags.toInt(), address(FileQueue), address(InterfaceClassGuid), address(Reserved1), address(Reserved2))

fun SetupDiInstallClassExA(hwndParent: CValuesRef<*>?, InfFileName: CValuesRef<*>?, Flags: UInt, FileQueue: CValuesRef<*>?, InterfaceClassGuid: CValuesRef<*>?, Reserved1: CValuesRef<*>?, Reserved2: CValuesRef<*>?): Int = memScoped { SetupDiInstallClassExA(hwndParent?.getPointer(this), InfFileName?.getPointer(this), Flags, FileQueue?.getPointer(this), InterfaceClassGuid?.getPointer(this), Reserved1?.getPointer(this), Reserved2?.getPointer(this)) }

fun SetupDiInstallClassExW(hwndParent: CPointer<*>?, InfFileName: CPointer<*>?, Flags: UInt, FileQueue: CPointer<*>?, InterfaceClassGuid: CPointer<*>?, Reserved1: CPointer<*>?, Reserved2: CPointer<*>?): Int = proc(procs, 245, "SETUPAPI.dll", "SetupDiInstallClassExW").toCPointer<CFunction<(Long, Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(hwndParent), address(InfFileName), Flags.toInt(), address(FileQueue), address(InterfaceClassGuid), address(Reserved1), address(Reserved2))

fun SetupDiInstallClassExW(hwndParent: CValuesRef<*>?, InfFileName: CValuesRef<*>?, Flags: UInt, FileQueue: CValuesRef<*>?, InterfaceClassGuid: CValuesRef<*>?, Reserved1: CValuesRef<*>?, Reserved2: CValuesRef<*>?): Int = memScoped { SetupDiInstallClassExW(hwndParent?.getPointer(this), InfFileName?.getPointer(this), Flags, FileQueue?.getPointer(this), InterfaceClassGuid?.getPointer(this), Reserved1?.getPointer(this), Reserved2?.getPointer(this)) }

fun SetupDiOpenClassRegKey(ClassGuid: CPointer<*>?, samDesired: UInt): COpaquePointer? = proc(procs, 246, "SETUPAPI.dll", "SetupDiOpenClassRegKey").toCPointer<CFunction<(Long, Int) -> Long>>()!!(address(ClassGuid), samDesired.toInt()).toCPointer<COpaque>()

fun SetupDiOpenClassRegKey(ClassGuid: CValuesRef<*>?, samDesired: UInt): COpaquePointer? = memScoped { SetupDiOpenClassRegKey(ClassGuid?.getPointer(this), samDesired) }

fun SetupDiOpenClassRegKeyExA(ClassGuid: CPointer<*>?, samDesired: UInt, Flags: UInt, MachineName: CPointer<*>?, Reserved: CPointer<*>?): COpaquePointer? = proc(procs, 247, "SETUPAPI.dll", "SetupDiOpenClassRegKeyExA").toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Long>>()!!(address(ClassGuid), samDesired.toInt(), Flags.toInt(), address(MachineName), address(Reserved)).toCPointer<COpaque>()

fun SetupDiOpenClassRegKeyExA(ClassGuid: CValuesRef<*>?, samDesired: UInt, Flags: UInt, MachineName: CValuesRef<*>?, Reserved: CValuesRef<*>?): COpaquePointer? = memScoped { SetupDiOpenClassRegKeyExA(ClassGuid?.getPointer(this), samDesired, Flags, MachineName?.getPointer(this), Reserved?.getPointer(this)) }

fun SetupDiOpenClassRegKeyExW(ClassGuid: CPointer<*>?, samDesired: UInt, Flags: UInt, MachineName: CPointer<*>?, Reserved: CPointer<*>?): COpaquePointer? = proc(procs, 248, "SETUPAPI.dll", "SetupDiOpenClassRegKeyExW").toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Long>>()!!(address(ClassGuid), samDesired.toInt(), Flags.toInt(), address(MachineName), address(Reserved)).toCPointer<COpaque>()

fun SetupDiOpenClassRegKeyExW(ClassGuid: CValuesRef<*>?, samDesired: UInt, Flags: UInt, MachineName: CValuesRef<*>?, Reserved: CValuesRef<*>?): COpaquePointer? = memScoped { SetupDiOpenClassRegKeyExW(ClassGuid?.getPointer(this), samDesired, Flags, MachineName?.getPointer(this), Reserved?.getPointer(this)) }

fun SetupDiCreateDeviceInterfaceRegKeyA(DeviceInfoSet: Long, DeviceInterfaceData: CPointer<*>?, Reserved: UInt, samDesired: UInt, InfHandle: CPointer<*>?, InfSectionName: CPointer<*>?): COpaquePointer? = proc(procs, 249, "SETUPAPI.dll", "SetupDiCreateDeviceInterfaceRegKeyA").toCPointer<CFunction<(Long, Long, Int, Int, Long, Long) -> Long>>()!!(DeviceInfoSet, address(DeviceInterfaceData), Reserved.toInt(), samDesired.toInt(), address(InfHandle), address(InfSectionName)).toCPointer<COpaque>()

fun SetupDiCreateDeviceInterfaceRegKeyA(DeviceInfoSet: Long, DeviceInterfaceData: CValuesRef<*>?, Reserved: UInt, samDesired: UInt, InfHandle: CValuesRef<*>?, InfSectionName: CValuesRef<*>?): COpaquePointer? = memScoped { SetupDiCreateDeviceInterfaceRegKeyA(DeviceInfoSet, DeviceInterfaceData?.getPointer(this), Reserved, samDesired, InfHandle?.getPointer(this), InfSectionName?.getPointer(this)) }

fun SetupDiCreateDeviceInterfaceRegKeyW(DeviceInfoSet: Long, DeviceInterfaceData: CPointer<*>?, Reserved: UInt, samDesired: UInt, InfHandle: CPointer<*>?, InfSectionName: CPointer<*>?): COpaquePointer? = proc(procs, 250, "SETUPAPI.dll", "SetupDiCreateDeviceInterfaceRegKeyW").toCPointer<CFunction<(Long, Long, Int, Int, Long, Long) -> Long>>()!!(DeviceInfoSet, address(DeviceInterfaceData), Reserved.toInt(), samDesired.toInt(), address(InfHandle), address(InfSectionName)).toCPointer<COpaque>()

fun SetupDiCreateDeviceInterfaceRegKeyW(DeviceInfoSet: Long, DeviceInterfaceData: CValuesRef<*>?, Reserved: UInt, samDesired: UInt, InfHandle: CValuesRef<*>?, InfSectionName: CValuesRef<*>?): COpaquePointer? = memScoped { SetupDiCreateDeviceInterfaceRegKeyW(DeviceInfoSet, DeviceInterfaceData?.getPointer(this), Reserved, samDesired, InfHandle?.getPointer(this), InfSectionName?.getPointer(this)) }

fun SetupDiOpenDeviceInterfaceRegKey(DeviceInfoSet: Long, DeviceInterfaceData: CPointer<*>?, Reserved: UInt, samDesired: UInt): COpaquePointer? = proc(procs, 251, "SETUPAPI.dll", "SetupDiOpenDeviceInterfaceRegKey").toCPointer<CFunction<(Long, Long, Int, Int) -> Long>>()!!(DeviceInfoSet, address(DeviceInterfaceData), Reserved.toInt(), samDesired.toInt()).toCPointer<COpaque>()

fun SetupDiOpenDeviceInterfaceRegKey(DeviceInfoSet: Long, DeviceInterfaceData: CValuesRef<*>?, Reserved: UInt, samDesired: UInt): COpaquePointer? = memScoped { SetupDiOpenDeviceInterfaceRegKey(DeviceInfoSet, DeviceInterfaceData?.getPointer(this), Reserved, samDesired) }

fun SetupDiDeleteDeviceInterfaceRegKey(DeviceInfoSet: Long, DeviceInterfaceData: CPointer<*>?, Reserved: UInt): Int = proc(procs, 252, "SETUPAPI.dll", "SetupDiDeleteDeviceInterfaceRegKey").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(DeviceInfoSet, address(DeviceInterfaceData), Reserved.toInt())

fun SetupDiDeleteDeviceInterfaceRegKey(DeviceInfoSet: Long, DeviceInterfaceData: CValuesRef<*>?, Reserved: UInt): Int = memScoped { SetupDiDeleteDeviceInterfaceRegKey(DeviceInfoSet, DeviceInterfaceData?.getPointer(this), Reserved) }

fun SetupDiCreateDevRegKeyA(DeviceInfoSet: Long, DeviceInfoData: CPointer<*>?, Scope: UInt, HwProfile: UInt, KeyType: UInt, InfHandle: CPointer<*>?, InfSectionName: CPointer<*>?): COpaquePointer? = proc(procs, 253, "SETUPAPI.dll", "SetupDiCreateDevRegKeyA").toCPointer<CFunction<(Long, Long, Int, Int, Int, Long, Long) -> Long>>()!!(DeviceInfoSet, address(DeviceInfoData), Scope.toInt(), HwProfile.toInt(), KeyType.toInt(), address(InfHandle), address(InfSectionName)).toCPointer<COpaque>()

fun SetupDiCreateDevRegKeyA(DeviceInfoSet: Long, DeviceInfoData: CValuesRef<*>?, Scope: UInt, HwProfile: UInt, KeyType: UInt, InfHandle: CValuesRef<*>?, InfSectionName: CValuesRef<*>?): COpaquePointer? = memScoped { SetupDiCreateDevRegKeyA(DeviceInfoSet, DeviceInfoData?.getPointer(this), Scope, HwProfile, KeyType, InfHandle?.getPointer(this), InfSectionName?.getPointer(this)) }

fun SetupDiCreateDevRegKeyW(DeviceInfoSet: Long, DeviceInfoData: CPointer<*>?, Scope: UInt, HwProfile: UInt, KeyType: UInt, InfHandle: CPointer<*>?, InfSectionName: CPointer<*>?): COpaquePointer? = proc(procs, 254, "SETUPAPI.dll", "SetupDiCreateDevRegKeyW").toCPointer<CFunction<(Long, Long, Int, Int, Int, Long, Long) -> Long>>()!!(DeviceInfoSet, address(DeviceInfoData), Scope.toInt(), HwProfile.toInt(), KeyType.toInt(), address(InfHandle), address(InfSectionName)).toCPointer<COpaque>()

fun SetupDiCreateDevRegKeyW(DeviceInfoSet: Long, DeviceInfoData: CValuesRef<*>?, Scope: UInt, HwProfile: UInt, KeyType: UInt, InfHandle: CValuesRef<*>?, InfSectionName: CValuesRef<*>?): COpaquePointer? = memScoped { SetupDiCreateDevRegKeyW(DeviceInfoSet, DeviceInfoData?.getPointer(this), Scope, HwProfile, KeyType, InfHandle?.getPointer(this), InfSectionName?.getPointer(this)) }

fun SetupDiOpenDevRegKey(DeviceInfoSet: Long, DeviceInfoData: CPointer<*>?, Scope: UInt, HwProfile: UInt, KeyType: UInt, samDesired: UInt): COpaquePointer? = proc(procs, 255, "SETUPAPI.dll", "SetupDiOpenDevRegKey").toCPointer<CFunction<(Long, Long, Int, Int, Int, Int) -> Long>>()!!(DeviceInfoSet, address(DeviceInfoData), Scope.toInt(), HwProfile.toInt(), KeyType.toInt(), samDesired.toInt()).toCPointer<COpaque>()

fun SetupDiOpenDevRegKey(DeviceInfoSet: Long, DeviceInfoData: CValuesRef<*>?, Scope: UInt, HwProfile: UInt, KeyType: UInt, samDesired: UInt): COpaquePointer? = memScoped { SetupDiOpenDevRegKey(DeviceInfoSet, DeviceInfoData?.getPointer(this), Scope, HwProfile, KeyType, samDesired) }

fun SetupDiDeleteDevRegKey(DeviceInfoSet: Long, DeviceInfoData: CPointer<*>?, Scope: UInt, HwProfile: UInt, KeyType: UInt): Int = proc(procs, 256, "SETUPAPI.dll", "SetupDiDeleteDevRegKey").toCPointer<CFunction<(Long, Long, Int, Int, Int) -> Int>>()!!(DeviceInfoSet, address(DeviceInfoData), Scope.toInt(), HwProfile.toInt(), KeyType.toInt())

fun SetupDiDeleteDevRegKey(DeviceInfoSet: Long, DeviceInfoData: CValuesRef<*>?, Scope: UInt, HwProfile: UInt, KeyType: UInt): Int = memScoped { SetupDiDeleteDevRegKey(DeviceInfoSet, DeviceInfoData?.getPointer(this), Scope, HwProfile, KeyType) }

fun SetupDiGetHwProfileList(HwProfileList: CPointer<*>?, HwProfileListSize: UInt, RequiredSize: CPointer<*>?, CurrentlyActiveIndex: CPointer<*>?): Int = proc(procs, 257, "SETUPAPI.dll", "SetupDiGetHwProfileList").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(HwProfileList), HwProfileListSize.toInt(), address(RequiredSize), address(CurrentlyActiveIndex))

fun SetupDiGetHwProfileList(HwProfileList: CValuesRef<*>?, HwProfileListSize: UInt, RequiredSize: CValuesRef<*>?, CurrentlyActiveIndex: CValuesRef<*>?): Int = memScoped { SetupDiGetHwProfileList(HwProfileList?.getPointer(this), HwProfileListSize, RequiredSize?.getPointer(this), CurrentlyActiveIndex?.getPointer(this)) }

fun SetupDiGetHwProfileListExA(HwProfileList: CPointer<*>?, HwProfileListSize: UInt, RequiredSize: CPointer<*>?, CurrentlyActiveIndex: CPointer<*>?, MachineName: CPointer<*>?, Reserved: CPointer<*>?): Int = proc(procs, 258, "SETUPAPI.dll", "SetupDiGetHwProfileListExA").toCPointer<CFunction<(Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(HwProfileList), HwProfileListSize.toInt(), address(RequiredSize), address(CurrentlyActiveIndex), address(MachineName), address(Reserved))

fun SetupDiGetHwProfileListExA(HwProfileList: CValuesRef<*>?, HwProfileListSize: UInt, RequiredSize: CValuesRef<*>?, CurrentlyActiveIndex: CValuesRef<*>?, MachineName: CValuesRef<*>?, Reserved: CValuesRef<*>?): Int = memScoped { SetupDiGetHwProfileListExA(HwProfileList?.getPointer(this), HwProfileListSize, RequiredSize?.getPointer(this), CurrentlyActiveIndex?.getPointer(this), MachineName?.getPointer(this), Reserved?.getPointer(this)) }

fun SetupDiGetHwProfileListExW(HwProfileList: CPointer<*>?, HwProfileListSize: UInt, RequiredSize: CPointer<*>?, CurrentlyActiveIndex: CPointer<*>?, MachineName: CPointer<*>?, Reserved: CPointer<*>?): Int = proc(procs, 259, "SETUPAPI.dll", "SetupDiGetHwProfileListExW").toCPointer<CFunction<(Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(HwProfileList), HwProfileListSize.toInt(), address(RequiredSize), address(CurrentlyActiveIndex), address(MachineName), address(Reserved))

fun SetupDiGetHwProfileListExW(HwProfileList: CValuesRef<*>?, HwProfileListSize: UInt, RequiredSize: CValuesRef<*>?, CurrentlyActiveIndex: CValuesRef<*>?, MachineName: CValuesRef<*>?, Reserved: CValuesRef<*>?): Int = memScoped { SetupDiGetHwProfileListExW(HwProfileList?.getPointer(this), HwProfileListSize, RequiredSize?.getPointer(this), CurrentlyActiveIndex?.getPointer(this), MachineName?.getPointer(this), Reserved?.getPointer(this)) }

fun SetupDiGetDevicePropertyKeys(DeviceInfoSet: Long, DeviceInfoData: CPointer<*>?, PropertyKeyArray: CPointer<*>?, PropertyKeyCount: UInt, RequiredPropertyKeyCount: CPointer<*>?, Flags: UInt): Int = proc(procs, 260, "SETUPAPI.dll", "SetupDiGetDevicePropertyKeys").toCPointer<CFunction<(Long, Long, Long, Int, Long, Int) -> Int>>()!!(DeviceInfoSet, address(DeviceInfoData), address(PropertyKeyArray), PropertyKeyCount.toInt(), address(RequiredPropertyKeyCount), Flags.toInt())

fun SetupDiGetDevicePropertyKeys(DeviceInfoSet: Long, DeviceInfoData: CValuesRef<*>?, PropertyKeyArray: CValuesRef<*>?, PropertyKeyCount: UInt, RequiredPropertyKeyCount: CValuesRef<*>?, Flags: UInt): Int = memScoped { SetupDiGetDevicePropertyKeys(DeviceInfoSet, DeviceInfoData?.getPointer(this), PropertyKeyArray?.getPointer(this), PropertyKeyCount, RequiredPropertyKeyCount?.getPointer(this), Flags) }

fun SetupDiGetDevicePropertyW(DeviceInfoSet: Long, DeviceInfoData: CPointer<*>?, PropertyKey: CPointer<*>?, PropertyType: CPointer<*>?, PropertyBuffer: CPointer<*>?, PropertyBufferSize: UInt, RequiredSize: CPointer<*>?, Flags: UInt): Int = proc(procs, 261, "SETUPAPI.dll", "SetupDiGetDevicePropertyW").toCPointer<CFunction<(Long, Long, Long, Long, Long, Int, Long, Int) -> Int>>()!!(DeviceInfoSet, address(DeviceInfoData), address(PropertyKey), address(PropertyType), address(PropertyBuffer), PropertyBufferSize.toInt(), address(RequiredSize), Flags.toInt())

fun SetupDiGetDevicePropertyW(DeviceInfoSet: Long, DeviceInfoData: CValuesRef<*>?, PropertyKey: CValuesRef<*>?, PropertyType: CValuesRef<*>?, PropertyBuffer: CValuesRef<*>?, PropertyBufferSize: UInt, RequiredSize: CValuesRef<*>?, Flags: UInt): Int = memScoped { SetupDiGetDevicePropertyW(DeviceInfoSet, DeviceInfoData?.getPointer(this), PropertyKey?.getPointer(this), PropertyType?.getPointer(this), PropertyBuffer?.getPointer(this), PropertyBufferSize, RequiredSize?.getPointer(this), Flags) }

fun SetupDiSetDevicePropertyW(DeviceInfoSet: Long, DeviceInfoData: CPointer<*>?, PropertyKey: CPointer<*>?, PropertyType: UInt, PropertyBuffer: CPointer<*>?, PropertyBufferSize: UInt, Flags: UInt): Int = proc(procs, 262, "SETUPAPI.dll", "SetupDiSetDevicePropertyW").toCPointer<CFunction<(Long, Long, Long, Int, Long, Int, Int) -> Int>>()!!(DeviceInfoSet, address(DeviceInfoData), address(PropertyKey), PropertyType.toInt(), address(PropertyBuffer), PropertyBufferSize.toInt(), Flags.toInt())

fun SetupDiSetDevicePropertyW(DeviceInfoSet: Long, DeviceInfoData: CValuesRef<*>?, PropertyKey: CValuesRef<*>?, PropertyType: UInt, PropertyBuffer: CValuesRef<*>?, PropertyBufferSize: UInt, Flags: UInt): Int = memScoped { SetupDiSetDevicePropertyW(DeviceInfoSet, DeviceInfoData?.getPointer(this), PropertyKey?.getPointer(this), PropertyType, PropertyBuffer?.getPointer(this), PropertyBufferSize, Flags) }

fun SetupDiGetDeviceInterfacePropertyKeys(DeviceInfoSet: Long, DeviceInterfaceData: CPointer<*>?, PropertyKeyArray: CPointer<*>?, PropertyKeyCount: UInt, RequiredPropertyKeyCount: CPointer<*>?, Flags: UInt): Int = proc(procs, 263, "SETUPAPI.dll", "SetupDiGetDeviceInterfacePropertyKeys").toCPointer<CFunction<(Long, Long, Long, Int, Long, Int) -> Int>>()!!(DeviceInfoSet, address(DeviceInterfaceData), address(PropertyKeyArray), PropertyKeyCount.toInt(), address(RequiredPropertyKeyCount), Flags.toInt())

fun SetupDiGetDeviceInterfacePropertyKeys(DeviceInfoSet: Long, DeviceInterfaceData: CValuesRef<*>?, PropertyKeyArray: CValuesRef<*>?, PropertyKeyCount: UInt, RequiredPropertyKeyCount: CValuesRef<*>?, Flags: UInt): Int = memScoped { SetupDiGetDeviceInterfacePropertyKeys(DeviceInfoSet, DeviceInterfaceData?.getPointer(this), PropertyKeyArray?.getPointer(this), PropertyKeyCount, RequiredPropertyKeyCount?.getPointer(this), Flags) }

fun SetupDiGetDeviceInterfacePropertyW(DeviceInfoSet: Long, DeviceInterfaceData: CPointer<*>?, PropertyKey: CPointer<*>?, PropertyType: CPointer<*>?, PropertyBuffer: CPointer<*>?, PropertyBufferSize: UInt, RequiredSize: CPointer<*>?, Flags: UInt): Int = proc(procs, 264, "SETUPAPI.dll", "SetupDiGetDeviceInterfacePropertyW").toCPointer<CFunction<(Long, Long, Long, Long, Long, Int, Long, Int) -> Int>>()!!(DeviceInfoSet, address(DeviceInterfaceData), address(PropertyKey), address(PropertyType), address(PropertyBuffer), PropertyBufferSize.toInt(), address(RequiredSize), Flags.toInt())

fun SetupDiGetDeviceInterfacePropertyW(DeviceInfoSet: Long, DeviceInterfaceData: CValuesRef<*>?, PropertyKey: CValuesRef<*>?, PropertyType: CValuesRef<*>?, PropertyBuffer: CValuesRef<*>?, PropertyBufferSize: UInt, RequiredSize: CValuesRef<*>?, Flags: UInt): Int = memScoped { SetupDiGetDeviceInterfacePropertyW(DeviceInfoSet, DeviceInterfaceData?.getPointer(this), PropertyKey?.getPointer(this), PropertyType?.getPointer(this), PropertyBuffer?.getPointer(this), PropertyBufferSize, RequiredSize?.getPointer(this), Flags) }

fun SetupDiSetDeviceInterfacePropertyW(DeviceInfoSet: Long, DeviceInterfaceData: CPointer<*>?, PropertyKey: CPointer<*>?, PropertyType: UInt, PropertyBuffer: CPointer<*>?, PropertyBufferSize: UInt, Flags: UInt): Int = proc(procs, 265, "SETUPAPI.dll", "SetupDiSetDeviceInterfacePropertyW").toCPointer<CFunction<(Long, Long, Long, Int, Long, Int, Int) -> Int>>()!!(DeviceInfoSet, address(DeviceInterfaceData), address(PropertyKey), PropertyType.toInt(), address(PropertyBuffer), PropertyBufferSize.toInt(), Flags.toInt())

fun SetupDiSetDeviceInterfacePropertyW(DeviceInfoSet: Long, DeviceInterfaceData: CValuesRef<*>?, PropertyKey: CValuesRef<*>?, PropertyType: UInt, PropertyBuffer: CValuesRef<*>?, PropertyBufferSize: UInt, Flags: UInt): Int = memScoped { SetupDiSetDeviceInterfacePropertyW(DeviceInfoSet, DeviceInterfaceData?.getPointer(this), PropertyKey?.getPointer(this), PropertyType, PropertyBuffer?.getPointer(this), PropertyBufferSize, Flags) }

fun SetupDiGetClassPropertyKeys(ClassGuid: CPointer<*>?, PropertyKeyArray: CPointer<*>?, PropertyKeyCount: UInt, RequiredPropertyKeyCount: CPointer<*>?, Flags: UInt): Int = proc(procs, 266, "SETUPAPI.dll", "SetupDiGetClassPropertyKeys").toCPointer<CFunction<(Long, Long, Int, Long, Int) -> Int>>()!!(address(ClassGuid), address(PropertyKeyArray), PropertyKeyCount.toInt(), address(RequiredPropertyKeyCount), Flags.toInt())

fun SetupDiGetClassPropertyKeys(ClassGuid: CValuesRef<*>?, PropertyKeyArray: CValuesRef<*>?, PropertyKeyCount: UInt, RequiredPropertyKeyCount: CValuesRef<*>?, Flags: UInt): Int = memScoped { SetupDiGetClassPropertyKeys(ClassGuid?.getPointer(this), PropertyKeyArray?.getPointer(this), PropertyKeyCount, RequiredPropertyKeyCount?.getPointer(this), Flags) }

fun SetupDiGetClassPropertyKeysExW(ClassGuid: CPointer<*>?, PropertyKeyArray: CPointer<*>?, PropertyKeyCount: UInt, RequiredPropertyKeyCount: CPointer<*>?, Flags: UInt, MachineName: CPointer<*>?, Reserved: CPointer<*>?): Int = proc(procs, 267, "SETUPAPI.dll", "SetupDiGetClassPropertyKeysExW").toCPointer<CFunction<(Long, Long, Int, Long, Int, Long, Long) -> Int>>()!!(address(ClassGuid), address(PropertyKeyArray), PropertyKeyCount.toInt(), address(RequiredPropertyKeyCount), Flags.toInt(), address(MachineName), address(Reserved))

fun SetupDiGetClassPropertyKeysExW(ClassGuid: CValuesRef<*>?, PropertyKeyArray: CValuesRef<*>?, PropertyKeyCount: UInt, RequiredPropertyKeyCount: CValuesRef<*>?, Flags: UInt, MachineName: CValuesRef<*>?, Reserved: CValuesRef<*>?): Int = memScoped { SetupDiGetClassPropertyKeysExW(ClassGuid?.getPointer(this), PropertyKeyArray?.getPointer(this), PropertyKeyCount, RequiredPropertyKeyCount?.getPointer(this), Flags, MachineName?.getPointer(this), Reserved?.getPointer(this)) }

fun SetupDiGetClassPropertyW(ClassGuid: CPointer<*>?, PropertyKey: CPointer<*>?, PropertyType: CPointer<*>?, PropertyBuffer: CPointer<*>?, PropertyBufferSize: UInt, RequiredSize: CPointer<*>?, Flags: UInt): Int = proc(procs, 268, "SETUPAPI.dll", "SetupDiGetClassPropertyW").toCPointer<CFunction<(Long, Long, Long, Long, Int, Long, Int) -> Int>>()!!(address(ClassGuid), address(PropertyKey), address(PropertyType), address(PropertyBuffer), PropertyBufferSize.toInt(), address(RequiredSize), Flags.toInt())

fun SetupDiGetClassPropertyW(ClassGuid: CValuesRef<*>?, PropertyKey: CValuesRef<*>?, PropertyType: CValuesRef<*>?, PropertyBuffer: CValuesRef<*>?, PropertyBufferSize: UInt, RequiredSize: CValuesRef<*>?, Flags: UInt): Int = memScoped { SetupDiGetClassPropertyW(ClassGuid?.getPointer(this), PropertyKey?.getPointer(this), PropertyType?.getPointer(this), PropertyBuffer?.getPointer(this), PropertyBufferSize, RequiredSize?.getPointer(this), Flags) }

fun SetupDiGetClassPropertyExW(ClassGuid: CPointer<*>?, PropertyKey: CPointer<*>?, PropertyType: CPointer<*>?, PropertyBuffer: CPointer<*>?, PropertyBufferSize: UInt, RequiredSize: CPointer<*>?, Flags: UInt, MachineName: CPointer<*>?, Reserved: CPointer<*>?): Int = proc(procs, 269, "SETUPAPI.dll", "SetupDiGetClassPropertyExW").toCPointer<CFunction<(Long, Long, Long, Long, Int, Long, Int, Long, Long) -> Int>>()!!(address(ClassGuid), address(PropertyKey), address(PropertyType), address(PropertyBuffer), PropertyBufferSize.toInt(), address(RequiredSize), Flags.toInt(), address(MachineName), address(Reserved))

fun SetupDiGetClassPropertyExW(ClassGuid: CValuesRef<*>?, PropertyKey: CValuesRef<*>?, PropertyType: CValuesRef<*>?, PropertyBuffer: CValuesRef<*>?, PropertyBufferSize: UInt, RequiredSize: CValuesRef<*>?, Flags: UInt, MachineName: CValuesRef<*>?, Reserved: CValuesRef<*>?): Int = memScoped { SetupDiGetClassPropertyExW(ClassGuid?.getPointer(this), PropertyKey?.getPointer(this), PropertyType?.getPointer(this), PropertyBuffer?.getPointer(this), PropertyBufferSize, RequiredSize?.getPointer(this), Flags, MachineName?.getPointer(this), Reserved?.getPointer(this)) }

fun SetupDiSetClassPropertyW(ClassGuid: CPointer<*>?, PropertyKey: CPointer<*>?, PropertyType: UInt, PropertyBuffer: CPointer<*>?, PropertyBufferSize: UInt, Flags: UInt): Int = proc(procs, 270, "SETUPAPI.dll", "SetupDiSetClassPropertyW").toCPointer<CFunction<(Long, Long, Int, Long, Int, Int) -> Int>>()!!(address(ClassGuid), address(PropertyKey), PropertyType.toInt(), address(PropertyBuffer), PropertyBufferSize.toInt(), Flags.toInt())

fun SetupDiSetClassPropertyW(ClassGuid: CValuesRef<*>?, PropertyKey: CValuesRef<*>?, PropertyType: UInt, PropertyBuffer: CValuesRef<*>?, PropertyBufferSize: UInt, Flags: UInt): Int = memScoped { SetupDiSetClassPropertyW(ClassGuid?.getPointer(this), PropertyKey?.getPointer(this), PropertyType, PropertyBuffer?.getPointer(this), PropertyBufferSize, Flags) }

fun SetupDiSetClassPropertyExW(ClassGuid: CPointer<*>?, PropertyKey: CPointer<*>?, PropertyType: UInt, PropertyBuffer: CPointer<*>?, PropertyBufferSize: UInt, Flags: UInt, MachineName: CPointer<*>?, Reserved: CPointer<*>?): Int = proc(procs, 271, "SETUPAPI.dll", "SetupDiSetClassPropertyExW").toCPointer<CFunction<(Long, Long, Int, Long, Int, Int, Long, Long) -> Int>>()!!(address(ClassGuid), address(PropertyKey), PropertyType.toInt(), address(PropertyBuffer), PropertyBufferSize.toInt(), Flags.toInt(), address(MachineName), address(Reserved))

fun SetupDiSetClassPropertyExW(ClassGuid: CValuesRef<*>?, PropertyKey: CValuesRef<*>?, PropertyType: UInt, PropertyBuffer: CValuesRef<*>?, PropertyBufferSize: UInt, Flags: UInt, MachineName: CValuesRef<*>?, Reserved: CValuesRef<*>?): Int = memScoped { SetupDiSetClassPropertyExW(ClassGuid?.getPointer(this), PropertyKey?.getPointer(this), PropertyType, PropertyBuffer?.getPointer(this), PropertyBufferSize, Flags, MachineName?.getPointer(this), Reserved?.getPointer(this)) }

fun SetupDiGetDeviceRegistryPropertyA(DeviceInfoSet: Long, DeviceInfoData: CPointer<*>?, Property: UInt, PropertyRegDataType: CPointer<*>?, PropertyBuffer: CPointer<*>?, PropertyBufferSize: UInt, RequiredSize: CPointer<*>?): Int = proc(procs, 272, "SETUPAPI.dll", "SetupDiGetDeviceRegistryPropertyA").toCPointer<CFunction<(Long, Long, Int, Long, Long, Int, Long) -> Int>>()!!(DeviceInfoSet, address(DeviceInfoData), Property.toInt(), address(PropertyRegDataType), address(PropertyBuffer), PropertyBufferSize.toInt(), address(RequiredSize))

fun SetupDiGetDeviceRegistryPropertyA(DeviceInfoSet: Long, DeviceInfoData: CValuesRef<*>?, Property: UInt, PropertyRegDataType: CValuesRef<*>?, PropertyBuffer: CValuesRef<*>?, PropertyBufferSize: UInt, RequiredSize: CValuesRef<*>?): Int = memScoped { SetupDiGetDeviceRegistryPropertyA(DeviceInfoSet, DeviceInfoData?.getPointer(this), Property, PropertyRegDataType?.getPointer(this), PropertyBuffer?.getPointer(this), PropertyBufferSize, RequiredSize?.getPointer(this)) }

fun SetupDiGetDeviceRegistryPropertyW(DeviceInfoSet: Long, DeviceInfoData: CPointer<*>?, Property: UInt, PropertyRegDataType: CPointer<*>?, PropertyBuffer: CPointer<*>?, PropertyBufferSize: UInt, RequiredSize: CPointer<*>?): Int = proc(procs, 273, "SETUPAPI.dll", "SetupDiGetDeviceRegistryPropertyW").toCPointer<CFunction<(Long, Long, Int, Long, Long, Int, Long) -> Int>>()!!(DeviceInfoSet, address(DeviceInfoData), Property.toInt(), address(PropertyRegDataType), address(PropertyBuffer), PropertyBufferSize.toInt(), address(RequiredSize))

fun SetupDiGetDeviceRegistryPropertyW(DeviceInfoSet: Long, DeviceInfoData: CValuesRef<*>?, Property: UInt, PropertyRegDataType: CValuesRef<*>?, PropertyBuffer: CValuesRef<*>?, PropertyBufferSize: UInt, RequiredSize: CValuesRef<*>?): Int = memScoped { SetupDiGetDeviceRegistryPropertyW(DeviceInfoSet, DeviceInfoData?.getPointer(this), Property, PropertyRegDataType?.getPointer(this), PropertyBuffer?.getPointer(this), PropertyBufferSize, RequiredSize?.getPointer(this)) }

fun SetupDiGetClassRegistryPropertyA(ClassGuid: CPointer<*>?, Property: UInt, PropertyRegDataType: CPointer<*>?, PropertyBuffer: CPointer<*>?, PropertyBufferSize: UInt, RequiredSize: CPointer<*>?, MachineName: CPointer<*>?, Reserved: CPointer<*>?): Int = proc(procs, 274, "SETUPAPI.dll", "SetupDiGetClassRegistryPropertyA").toCPointer<CFunction<(Long, Int, Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(ClassGuid), Property.toInt(), address(PropertyRegDataType), address(PropertyBuffer), PropertyBufferSize.toInt(), address(RequiredSize), address(MachineName), address(Reserved))

fun SetupDiGetClassRegistryPropertyA(ClassGuid: CValuesRef<*>?, Property: UInt, PropertyRegDataType: CValuesRef<*>?, PropertyBuffer: CValuesRef<*>?, PropertyBufferSize: UInt, RequiredSize: CValuesRef<*>?, MachineName: CValuesRef<*>?, Reserved: CValuesRef<*>?): Int = memScoped { SetupDiGetClassRegistryPropertyA(ClassGuid?.getPointer(this), Property, PropertyRegDataType?.getPointer(this), PropertyBuffer?.getPointer(this), PropertyBufferSize, RequiredSize?.getPointer(this), MachineName?.getPointer(this), Reserved?.getPointer(this)) }

fun SetupDiGetClassRegistryPropertyW(ClassGuid: CPointer<*>?, Property: UInt, PropertyRegDataType: CPointer<*>?, PropertyBuffer: CPointer<*>?, PropertyBufferSize: UInt, RequiredSize: CPointer<*>?, MachineName: CPointer<*>?, Reserved: CPointer<*>?): Int = proc(procs, 275, "SETUPAPI.dll", "SetupDiGetClassRegistryPropertyW").toCPointer<CFunction<(Long, Int, Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(ClassGuid), Property.toInt(), address(PropertyRegDataType), address(PropertyBuffer), PropertyBufferSize.toInt(), address(RequiredSize), address(MachineName), address(Reserved))

fun SetupDiGetClassRegistryPropertyW(ClassGuid: CValuesRef<*>?, Property: UInt, PropertyRegDataType: CValuesRef<*>?, PropertyBuffer: CValuesRef<*>?, PropertyBufferSize: UInt, RequiredSize: CValuesRef<*>?, MachineName: CValuesRef<*>?, Reserved: CValuesRef<*>?): Int = memScoped { SetupDiGetClassRegistryPropertyW(ClassGuid?.getPointer(this), Property, PropertyRegDataType?.getPointer(this), PropertyBuffer?.getPointer(this), PropertyBufferSize, RequiredSize?.getPointer(this), MachineName?.getPointer(this), Reserved?.getPointer(this)) }

fun SetupDiSetDeviceRegistryPropertyA(DeviceInfoSet: Long, DeviceInfoData: CPointer<*>?, Property: UInt, PropertyBuffer: CPointer<*>?, PropertyBufferSize: UInt): Int = proc(procs, 276, "SETUPAPI.dll", "SetupDiSetDeviceRegistryPropertyA").toCPointer<CFunction<(Long, Long, Int, Long, Int) -> Int>>()!!(DeviceInfoSet, address(DeviceInfoData), Property.toInt(), address(PropertyBuffer), PropertyBufferSize.toInt())

fun SetupDiSetDeviceRegistryPropertyA(DeviceInfoSet: Long, DeviceInfoData: CValuesRef<*>?, Property: UInt, PropertyBuffer: CValuesRef<*>?, PropertyBufferSize: UInt): Int = memScoped { SetupDiSetDeviceRegistryPropertyA(DeviceInfoSet, DeviceInfoData?.getPointer(this), Property, PropertyBuffer?.getPointer(this), PropertyBufferSize) }

fun SetupDiSetDeviceRegistryPropertyW(DeviceInfoSet: Long, DeviceInfoData: CPointer<*>?, Property: UInt, PropertyBuffer: CPointer<*>?, PropertyBufferSize: UInt): Int = proc(procs, 277, "SETUPAPI.dll", "SetupDiSetDeviceRegistryPropertyW").toCPointer<CFunction<(Long, Long, Int, Long, Int) -> Int>>()!!(DeviceInfoSet, address(DeviceInfoData), Property.toInt(), address(PropertyBuffer), PropertyBufferSize.toInt())

fun SetupDiSetDeviceRegistryPropertyW(DeviceInfoSet: Long, DeviceInfoData: CValuesRef<*>?, Property: UInt, PropertyBuffer: CValuesRef<*>?, PropertyBufferSize: UInt): Int = memScoped { SetupDiSetDeviceRegistryPropertyW(DeviceInfoSet, DeviceInfoData?.getPointer(this), Property, PropertyBuffer?.getPointer(this), PropertyBufferSize) }

fun SetupDiSetClassRegistryPropertyA(ClassGuid: CPointer<*>?, Property: UInt, PropertyBuffer: CPointer<*>?, PropertyBufferSize: UInt, MachineName: CPointer<*>?, Reserved: CPointer<*>?): Int = proc(procs, 278, "SETUPAPI.dll", "SetupDiSetClassRegistryPropertyA").toCPointer<CFunction<(Long, Int, Long, Int, Long, Long) -> Int>>()!!(address(ClassGuid), Property.toInt(), address(PropertyBuffer), PropertyBufferSize.toInt(), address(MachineName), address(Reserved))

fun SetupDiSetClassRegistryPropertyA(ClassGuid: CValuesRef<*>?, Property: UInt, PropertyBuffer: CValuesRef<*>?, PropertyBufferSize: UInt, MachineName: CValuesRef<*>?, Reserved: CValuesRef<*>?): Int = memScoped { SetupDiSetClassRegistryPropertyA(ClassGuid?.getPointer(this), Property, PropertyBuffer?.getPointer(this), PropertyBufferSize, MachineName?.getPointer(this), Reserved?.getPointer(this)) }

fun SetupDiSetClassRegistryPropertyW(ClassGuid: CPointer<*>?, Property: UInt, PropertyBuffer: CPointer<*>?, PropertyBufferSize: UInt, MachineName: CPointer<*>?, Reserved: CPointer<*>?): Int = proc(procs, 279, "SETUPAPI.dll", "SetupDiSetClassRegistryPropertyW").toCPointer<CFunction<(Long, Int, Long, Int, Long, Long) -> Int>>()!!(address(ClassGuid), Property.toInt(), address(PropertyBuffer), PropertyBufferSize.toInt(), address(MachineName), address(Reserved))

fun SetupDiSetClassRegistryPropertyW(ClassGuid: CValuesRef<*>?, Property: UInt, PropertyBuffer: CValuesRef<*>?, PropertyBufferSize: UInt, MachineName: CValuesRef<*>?, Reserved: CValuesRef<*>?): Int = memScoped { SetupDiSetClassRegistryPropertyW(ClassGuid?.getPointer(this), Property, PropertyBuffer?.getPointer(this), PropertyBufferSize, MachineName?.getPointer(this), Reserved?.getPointer(this)) }

fun SetupDiGetDeviceInstallParamsA(DeviceInfoSet: Long, DeviceInfoData: CPointer<*>?, DeviceInstallParams: CPointer<*>?): Int = proc(procs, 280, "SETUPAPI.dll", "SetupDiGetDeviceInstallParamsA").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(DeviceInfoSet, address(DeviceInfoData), address(DeviceInstallParams))

fun SetupDiGetDeviceInstallParamsA(DeviceInfoSet: Long, DeviceInfoData: CValuesRef<*>?, DeviceInstallParams: CValuesRef<*>?): Int = memScoped { SetupDiGetDeviceInstallParamsA(DeviceInfoSet, DeviceInfoData?.getPointer(this), DeviceInstallParams?.getPointer(this)) }

fun SetupDiGetDeviceInstallParamsW(DeviceInfoSet: Long, DeviceInfoData: CPointer<*>?, DeviceInstallParams: CPointer<*>?): Int = proc(procs, 281, "SETUPAPI.dll", "SetupDiGetDeviceInstallParamsW").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(DeviceInfoSet, address(DeviceInfoData), address(DeviceInstallParams))

fun SetupDiGetDeviceInstallParamsW(DeviceInfoSet: Long, DeviceInfoData: CValuesRef<*>?, DeviceInstallParams: CValuesRef<*>?): Int = memScoped { SetupDiGetDeviceInstallParamsW(DeviceInfoSet, DeviceInfoData?.getPointer(this), DeviceInstallParams?.getPointer(this)) }

fun SetupDiGetClassInstallParamsA(DeviceInfoSet: Long, DeviceInfoData: CPointer<*>?, ClassInstallParams: CPointer<*>?, ClassInstallParamsSize: UInt, RequiredSize: CPointer<*>?): Int = proc(procs, 282, "SETUPAPI.dll", "SetupDiGetClassInstallParamsA").toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(DeviceInfoSet, address(DeviceInfoData), address(ClassInstallParams), ClassInstallParamsSize.toInt(), address(RequiredSize))

fun SetupDiGetClassInstallParamsA(DeviceInfoSet: Long, DeviceInfoData: CValuesRef<*>?, ClassInstallParams: CValuesRef<*>?, ClassInstallParamsSize: UInt, RequiredSize: CValuesRef<*>?): Int = memScoped { SetupDiGetClassInstallParamsA(DeviceInfoSet, DeviceInfoData?.getPointer(this), ClassInstallParams?.getPointer(this), ClassInstallParamsSize, RequiredSize?.getPointer(this)) }

fun SetupDiGetClassInstallParamsW(DeviceInfoSet: Long, DeviceInfoData: CPointer<*>?, ClassInstallParams: CPointer<*>?, ClassInstallParamsSize: UInt, RequiredSize: CPointer<*>?): Int = proc(procs, 283, "SETUPAPI.dll", "SetupDiGetClassInstallParamsW").toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(DeviceInfoSet, address(DeviceInfoData), address(ClassInstallParams), ClassInstallParamsSize.toInt(), address(RequiredSize))

fun SetupDiGetClassInstallParamsW(DeviceInfoSet: Long, DeviceInfoData: CValuesRef<*>?, ClassInstallParams: CValuesRef<*>?, ClassInstallParamsSize: UInt, RequiredSize: CValuesRef<*>?): Int = memScoped { SetupDiGetClassInstallParamsW(DeviceInfoSet, DeviceInfoData?.getPointer(this), ClassInstallParams?.getPointer(this), ClassInstallParamsSize, RequiredSize?.getPointer(this)) }

fun SetupDiSetDeviceInstallParamsA(DeviceInfoSet: Long, DeviceInfoData: CPointer<*>?, DeviceInstallParams: CPointer<*>?): Int = proc(procs, 284, "SETUPAPI.dll", "SetupDiSetDeviceInstallParamsA").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(DeviceInfoSet, address(DeviceInfoData), address(DeviceInstallParams))

fun SetupDiSetDeviceInstallParamsA(DeviceInfoSet: Long, DeviceInfoData: CValuesRef<*>?, DeviceInstallParams: CValuesRef<*>?): Int = memScoped { SetupDiSetDeviceInstallParamsA(DeviceInfoSet, DeviceInfoData?.getPointer(this), DeviceInstallParams?.getPointer(this)) }

fun SetupDiSetDeviceInstallParamsW(DeviceInfoSet: Long, DeviceInfoData: CPointer<*>?, DeviceInstallParams: CPointer<*>?): Int = proc(procs, 285, "SETUPAPI.dll", "SetupDiSetDeviceInstallParamsW").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(DeviceInfoSet, address(DeviceInfoData), address(DeviceInstallParams))

fun SetupDiSetDeviceInstallParamsW(DeviceInfoSet: Long, DeviceInfoData: CValuesRef<*>?, DeviceInstallParams: CValuesRef<*>?): Int = memScoped { SetupDiSetDeviceInstallParamsW(DeviceInfoSet, DeviceInfoData?.getPointer(this), DeviceInstallParams?.getPointer(this)) }

fun SetupDiSetClassInstallParamsA(DeviceInfoSet: Long, DeviceInfoData: CPointer<*>?, ClassInstallParams: CPointer<*>?, ClassInstallParamsSize: UInt): Int = proc(procs, 286, "SETUPAPI.dll", "SetupDiSetClassInstallParamsA").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(DeviceInfoSet, address(DeviceInfoData), address(ClassInstallParams), ClassInstallParamsSize.toInt())

fun SetupDiSetClassInstallParamsA(DeviceInfoSet: Long, DeviceInfoData: CValuesRef<*>?, ClassInstallParams: CValuesRef<*>?, ClassInstallParamsSize: UInt): Int = memScoped { SetupDiSetClassInstallParamsA(DeviceInfoSet, DeviceInfoData?.getPointer(this), ClassInstallParams?.getPointer(this), ClassInstallParamsSize) }

fun SetupDiSetClassInstallParamsW(DeviceInfoSet: Long, DeviceInfoData: CPointer<*>?, ClassInstallParams: CPointer<*>?, ClassInstallParamsSize: UInt): Int = proc(procs, 287, "SETUPAPI.dll", "SetupDiSetClassInstallParamsW").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(DeviceInfoSet, address(DeviceInfoData), address(ClassInstallParams), ClassInstallParamsSize.toInt())

fun SetupDiSetClassInstallParamsW(DeviceInfoSet: Long, DeviceInfoData: CValuesRef<*>?, ClassInstallParams: CValuesRef<*>?, ClassInstallParamsSize: UInt): Int = memScoped { SetupDiSetClassInstallParamsW(DeviceInfoSet, DeviceInfoData?.getPointer(this), ClassInstallParams?.getPointer(this), ClassInstallParamsSize) }

fun SetupDiGetDriverInstallParamsA(DeviceInfoSet: Long, DeviceInfoData: CPointer<*>?, DriverInfoData: CPointer<*>?, DriverInstallParams: CPointer<*>?): Int = proc(procs, 288, "SETUPAPI.dll", "SetupDiGetDriverInstallParamsA").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(DeviceInfoSet, address(DeviceInfoData), address(DriverInfoData), address(DriverInstallParams))

fun SetupDiGetDriverInstallParamsA(DeviceInfoSet: Long, DeviceInfoData: CValuesRef<*>?, DriverInfoData: CValuesRef<*>?, DriverInstallParams: CValuesRef<*>?): Int = memScoped { SetupDiGetDriverInstallParamsA(DeviceInfoSet, DeviceInfoData?.getPointer(this), DriverInfoData?.getPointer(this), DriverInstallParams?.getPointer(this)) }

fun SetupDiGetDriverInstallParamsW(DeviceInfoSet: Long, DeviceInfoData: CPointer<*>?, DriverInfoData: CPointer<*>?, DriverInstallParams: CPointer<*>?): Int = proc(procs, 289, "SETUPAPI.dll", "SetupDiGetDriverInstallParamsW").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(DeviceInfoSet, address(DeviceInfoData), address(DriverInfoData), address(DriverInstallParams))

fun SetupDiGetDriverInstallParamsW(DeviceInfoSet: Long, DeviceInfoData: CValuesRef<*>?, DriverInfoData: CValuesRef<*>?, DriverInstallParams: CValuesRef<*>?): Int = memScoped { SetupDiGetDriverInstallParamsW(DeviceInfoSet, DeviceInfoData?.getPointer(this), DriverInfoData?.getPointer(this), DriverInstallParams?.getPointer(this)) }

fun SetupDiSetDriverInstallParamsA(DeviceInfoSet: Long, DeviceInfoData: CPointer<*>?, DriverInfoData: CPointer<*>?, DriverInstallParams: CPointer<*>?): Int = proc(procs, 290, "SETUPAPI.dll", "SetupDiSetDriverInstallParamsA").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(DeviceInfoSet, address(DeviceInfoData), address(DriverInfoData), address(DriverInstallParams))

fun SetupDiSetDriverInstallParamsA(DeviceInfoSet: Long, DeviceInfoData: CValuesRef<*>?, DriverInfoData: CValuesRef<*>?, DriverInstallParams: CValuesRef<*>?): Int = memScoped { SetupDiSetDriverInstallParamsA(DeviceInfoSet, DeviceInfoData?.getPointer(this), DriverInfoData?.getPointer(this), DriverInstallParams?.getPointer(this)) }

fun SetupDiSetDriverInstallParamsW(DeviceInfoSet: Long, DeviceInfoData: CPointer<*>?, DriverInfoData: CPointer<*>?, DriverInstallParams: CPointer<*>?): Int = proc(procs, 291, "SETUPAPI.dll", "SetupDiSetDriverInstallParamsW").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(DeviceInfoSet, address(DeviceInfoData), address(DriverInfoData), address(DriverInstallParams))

fun SetupDiSetDriverInstallParamsW(DeviceInfoSet: Long, DeviceInfoData: CValuesRef<*>?, DriverInfoData: CValuesRef<*>?, DriverInstallParams: CValuesRef<*>?): Int = memScoped { SetupDiSetDriverInstallParamsW(DeviceInfoSet, DeviceInfoData?.getPointer(this), DriverInfoData?.getPointer(this), DriverInstallParams?.getPointer(this)) }

fun SetupDiLoadClassIcon(ClassGuid: CPointer<*>?, LargeIcon: CPointer<*>?, MiniIconIndex: CPointer<*>?): Int = proc(procs, 292, "SETUPAPI.dll", "SetupDiLoadClassIcon").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(ClassGuid), address(LargeIcon), address(MiniIconIndex))

fun SetupDiLoadClassIcon(ClassGuid: CValuesRef<*>?, LargeIcon: CValuesRef<*>?, MiniIconIndex: CValuesRef<*>?): Int = memScoped { SetupDiLoadClassIcon(ClassGuid?.getPointer(this), LargeIcon?.getPointer(this), MiniIconIndex?.getPointer(this)) }

fun SetupDiLoadDeviceIcon(DeviceInfoSet: Long, DeviceInfoData: CPointer<*>?, cxIcon: UInt, cyIcon: UInt, Flags: UInt, hIcon: CPointer<*>?): Int = proc(procs, 293, "SETUPAPI.dll", "SetupDiLoadDeviceIcon").toCPointer<CFunction<(Long, Long, Int, Int, Int, Long) -> Int>>()!!(DeviceInfoSet, address(DeviceInfoData), cxIcon.toInt(), cyIcon.toInt(), Flags.toInt(), address(hIcon))

fun SetupDiLoadDeviceIcon(DeviceInfoSet: Long, DeviceInfoData: CValuesRef<*>?, cxIcon: UInt, cyIcon: UInt, Flags: UInt, hIcon: CValuesRef<*>?): Int = memScoped { SetupDiLoadDeviceIcon(DeviceInfoSet, DeviceInfoData?.getPointer(this), cxIcon, cyIcon, Flags, hIcon?.getPointer(this)) }

fun SetupDiDrawMiniIcon(hdc: CPointer<*>?, rc: CValue<platform.windows.RECT>, MiniIconIndex: Int, Flags: UInt): Int = memScoped { proc(procs, 294, "SETUPAPI.dll", "SetupDiDrawMiniIcon").toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(hdc), byValue(rc.getPointer(this), sizeOf<platform.windows.RECT>()), MiniIconIndex, Flags.toInt()) }

fun SetupDiDrawMiniIcon(hdc: CValuesRef<*>?, rc: CValue<platform.windows.RECT>, MiniIconIndex: Int, Flags: UInt): Int = memScoped { SetupDiDrawMiniIcon(hdc?.getPointer(this), rc, MiniIconIndex, Flags) }

fun SetupDiGetClassBitmapIndex(ClassGuid: CPointer<*>?, MiniIconIndex: CPointer<*>?): Int = proc(procs, 295, "SETUPAPI.dll", "SetupDiGetClassBitmapIndex").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(ClassGuid), address(MiniIconIndex))

fun SetupDiGetClassBitmapIndex(ClassGuid: CValuesRef<*>?, MiniIconIndex: CValuesRef<*>?): Int = memScoped { SetupDiGetClassBitmapIndex(ClassGuid?.getPointer(this), MiniIconIndex?.getPointer(this)) }

fun SetupDiGetClassImageList(ClassImageListData: CPointer<*>?): Int = proc(procs, 296, "SETUPAPI.dll", "SetupDiGetClassImageList").toCPointer<CFunction<(Long) -> Int>>()!!(address(ClassImageListData))

fun SetupDiGetClassImageList(ClassImageListData: CValuesRef<*>?): Int = memScoped { SetupDiGetClassImageList(ClassImageListData?.getPointer(this)) }

fun SetupDiGetClassImageListExA(ClassImageListData: CPointer<*>?, MachineName: CPointer<*>?, Reserved: CPointer<*>?): Int = proc(procs, 297, "SETUPAPI.dll", "SetupDiGetClassImageListExA").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(ClassImageListData), address(MachineName), address(Reserved))

fun SetupDiGetClassImageListExA(ClassImageListData: CValuesRef<*>?, MachineName: CValuesRef<*>?, Reserved: CValuesRef<*>?): Int = memScoped { SetupDiGetClassImageListExA(ClassImageListData?.getPointer(this), MachineName?.getPointer(this), Reserved?.getPointer(this)) }

fun SetupDiGetClassImageListExW(ClassImageListData: CPointer<*>?, MachineName: CPointer<*>?, Reserved: CPointer<*>?): Int = proc(procs, 298, "SETUPAPI.dll", "SetupDiGetClassImageListExW").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(ClassImageListData), address(MachineName), address(Reserved))

fun SetupDiGetClassImageListExW(ClassImageListData: CValuesRef<*>?, MachineName: CValuesRef<*>?, Reserved: CValuesRef<*>?): Int = memScoped { SetupDiGetClassImageListExW(ClassImageListData?.getPointer(this), MachineName?.getPointer(this), Reserved?.getPointer(this)) }

fun SetupDiGetClassImageIndex(ClassImageListData: CPointer<*>?, ClassGuid: CPointer<*>?, ImageIndex: CPointer<*>?): Int = proc(procs, 299, "SETUPAPI.dll", "SetupDiGetClassImageIndex").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(ClassImageListData), address(ClassGuid), address(ImageIndex))

fun SetupDiGetClassImageIndex(ClassImageListData: CValuesRef<*>?, ClassGuid: CValuesRef<*>?, ImageIndex: CValuesRef<*>?): Int = memScoped { SetupDiGetClassImageIndex(ClassImageListData?.getPointer(this), ClassGuid?.getPointer(this), ImageIndex?.getPointer(this)) }

fun SetupDiDestroyClassImageList(ClassImageListData: CPointer<*>?): Int = proc(procs, 300, "SETUPAPI.dll", "SetupDiDestroyClassImageList").toCPointer<CFunction<(Long) -> Int>>()!!(address(ClassImageListData))

fun SetupDiDestroyClassImageList(ClassImageListData: CValuesRef<*>?): Int = memScoped { SetupDiDestroyClassImageList(ClassImageListData?.getPointer(this)) }

fun SetupDiGetClassDevPropertySheetsA(DeviceInfoSet: Long, DeviceInfoData: CPointer<*>?, PropertySheetHeader: CPointer<*>?, PropertySheetHeaderPageListSize: UInt, RequiredSize: CPointer<*>?, PropertySheetType: UInt): Int = proc(procs, 301, "SETUPAPI.dll", "SetupDiGetClassDevPropertySheetsA").toCPointer<CFunction<(Long, Long, Long, Int, Long, Int) -> Int>>()!!(DeviceInfoSet, address(DeviceInfoData), address(PropertySheetHeader), PropertySheetHeaderPageListSize.toInt(), address(RequiredSize), PropertySheetType.toInt())

fun SetupDiGetClassDevPropertySheetsA(DeviceInfoSet: Long, DeviceInfoData: CValuesRef<*>?, PropertySheetHeader: CValuesRef<*>?, PropertySheetHeaderPageListSize: UInt, RequiredSize: CValuesRef<*>?, PropertySheetType: UInt): Int = memScoped { SetupDiGetClassDevPropertySheetsA(DeviceInfoSet, DeviceInfoData?.getPointer(this), PropertySheetHeader?.getPointer(this), PropertySheetHeaderPageListSize, RequiredSize?.getPointer(this), PropertySheetType) }

fun SetupDiGetClassDevPropertySheetsW(DeviceInfoSet: Long, DeviceInfoData: CPointer<*>?, PropertySheetHeader: CPointer<*>?, PropertySheetHeaderPageListSize: UInt, RequiredSize: CPointer<*>?, PropertySheetType: UInt): Int = proc(procs, 302, "SETUPAPI.dll", "SetupDiGetClassDevPropertySheetsW").toCPointer<CFunction<(Long, Long, Long, Int, Long, Int) -> Int>>()!!(DeviceInfoSet, address(DeviceInfoData), address(PropertySheetHeader), PropertySheetHeaderPageListSize.toInt(), address(RequiredSize), PropertySheetType.toInt())

fun SetupDiGetClassDevPropertySheetsW(DeviceInfoSet: Long, DeviceInfoData: CValuesRef<*>?, PropertySheetHeader: CValuesRef<*>?, PropertySheetHeaderPageListSize: UInt, RequiredSize: CValuesRef<*>?, PropertySheetType: UInt): Int = memScoped { SetupDiGetClassDevPropertySheetsW(DeviceInfoSet, DeviceInfoData?.getPointer(this), PropertySheetHeader?.getPointer(this), PropertySheetHeaderPageListSize, RequiredSize?.getPointer(this), PropertySheetType) }

fun SetupDiAskForOEMDisk(DeviceInfoSet: Long, DeviceInfoData: CPointer<*>?): Int = proc(procs, 303, "SETUPAPI.dll", "SetupDiAskForOEMDisk").toCPointer<CFunction<(Long, Long) -> Int>>()!!(DeviceInfoSet, address(DeviceInfoData))

fun SetupDiAskForOEMDisk(DeviceInfoSet: Long, DeviceInfoData: CValuesRef<*>?): Int = memScoped { SetupDiAskForOEMDisk(DeviceInfoSet, DeviceInfoData?.getPointer(this)) }

fun SetupDiSelectOEMDrv(hwndParent: CPointer<*>?, DeviceInfoSet: Long, DeviceInfoData: CPointer<*>?): Int = proc(procs, 304, "SETUPAPI.dll", "SetupDiSelectOEMDrv").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hwndParent), DeviceInfoSet, address(DeviceInfoData))

fun SetupDiSelectOEMDrv(hwndParent: CValuesRef<*>?, DeviceInfoSet: Long, DeviceInfoData: CValuesRef<*>?): Int = memScoped { SetupDiSelectOEMDrv(hwndParent?.getPointer(this), DeviceInfoSet, DeviceInfoData?.getPointer(this)) }

fun SetupDiClassNameFromGuidA(ClassGuid: CPointer<*>?, ClassName: CPointer<*>?, ClassNameSize: UInt, RequiredSize: CPointer<*>?): Int = proc(procs, 305, "SETUPAPI.dll", "SetupDiClassNameFromGuidA").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(ClassGuid), address(ClassName), ClassNameSize.toInt(), address(RequiredSize))

fun SetupDiClassNameFromGuidA(ClassGuid: CValuesRef<*>?, ClassName: CValuesRef<*>?, ClassNameSize: UInt, RequiredSize: CValuesRef<*>?): Int = memScoped { SetupDiClassNameFromGuidA(ClassGuid?.getPointer(this), ClassName?.getPointer(this), ClassNameSize, RequiredSize?.getPointer(this)) }

fun SetupDiClassNameFromGuidW(ClassGuid: CPointer<*>?, ClassName: CPointer<*>?, ClassNameSize: UInt, RequiredSize: CPointer<*>?): Int = proc(procs, 306, "SETUPAPI.dll", "SetupDiClassNameFromGuidW").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(ClassGuid), address(ClassName), ClassNameSize.toInt(), address(RequiredSize))

fun SetupDiClassNameFromGuidW(ClassGuid: CValuesRef<*>?, ClassName: CValuesRef<*>?, ClassNameSize: UInt, RequiredSize: CValuesRef<*>?): Int = memScoped { SetupDiClassNameFromGuidW(ClassGuid?.getPointer(this), ClassName?.getPointer(this), ClassNameSize, RequiredSize?.getPointer(this)) }

fun SetupDiClassNameFromGuidExA(ClassGuid: CPointer<*>?, ClassName: CPointer<*>?, ClassNameSize: UInt, RequiredSize: CPointer<*>?, MachineName: CPointer<*>?, Reserved: CPointer<*>?): Int = proc(procs, 307, "SETUPAPI.dll", "SetupDiClassNameFromGuidExA").toCPointer<CFunction<(Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(ClassGuid), address(ClassName), ClassNameSize.toInt(), address(RequiredSize), address(MachineName), address(Reserved))

fun SetupDiClassNameFromGuidExA(ClassGuid: CValuesRef<*>?, ClassName: CValuesRef<*>?, ClassNameSize: UInt, RequiredSize: CValuesRef<*>?, MachineName: CValuesRef<*>?, Reserved: CValuesRef<*>?): Int = memScoped { SetupDiClassNameFromGuidExA(ClassGuid?.getPointer(this), ClassName?.getPointer(this), ClassNameSize, RequiredSize?.getPointer(this), MachineName?.getPointer(this), Reserved?.getPointer(this)) }

fun SetupDiClassNameFromGuidExW(ClassGuid: CPointer<*>?, ClassName: CPointer<*>?, ClassNameSize: UInt, RequiredSize: CPointer<*>?, MachineName: CPointer<*>?, Reserved: CPointer<*>?): Int = proc(procs, 308, "SETUPAPI.dll", "SetupDiClassNameFromGuidExW").toCPointer<CFunction<(Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(ClassGuid), address(ClassName), ClassNameSize.toInt(), address(RequiredSize), address(MachineName), address(Reserved))

fun SetupDiClassNameFromGuidExW(ClassGuid: CValuesRef<*>?, ClassName: CValuesRef<*>?, ClassNameSize: UInt, RequiredSize: CValuesRef<*>?, MachineName: CValuesRef<*>?, Reserved: CValuesRef<*>?): Int = memScoped { SetupDiClassNameFromGuidExW(ClassGuid?.getPointer(this), ClassName?.getPointer(this), ClassNameSize, RequiredSize?.getPointer(this), MachineName?.getPointer(this), Reserved?.getPointer(this)) }

fun SetupDiClassGuidsFromNameA(ClassName: CPointer<*>?, ClassGuidList: CPointer<*>?, ClassGuidListSize: UInt, RequiredSize: CPointer<*>?): Int = proc(procs, 309, "SETUPAPI.dll", "SetupDiClassGuidsFromNameA").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(ClassName), address(ClassGuidList), ClassGuidListSize.toInt(), address(RequiredSize))

fun SetupDiClassGuidsFromNameA(ClassName: CValuesRef<*>?, ClassGuidList: CValuesRef<*>?, ClassGuidListSize: UInt, RequiredSize: CValuesRef<*>?): Int = memScoped { SetupDiClassGuidsFromNameA(ClassName?.getPointer(this), ClassGuidList?.getPointer(this), ClassGuidListSize, RequiredSize?.getPointer(this)) }

fun SetupDiClassGuidsFromNameW(ClassName: CPointer<*>?, ClassGuidList: CPointer<*>?, ClassGuidListSize: UInt, RequiredSize: CPointer<*>?): Int = proc(procs, 310, "SETUPAPI.dll", "SetupDiClassGuidsFromNameW").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(ClassName), address(ClassGuidList), ClassGuidListSize.toInt(), address(RequiredSize))

fun SetupDiClassGuidsFromNameW(ClassName: CValuesRef<*>?, ClassGuidList: CValuesRef<*>?, ClassGuidListSize: UInt, RequiredSize: CValuesRef<*>?): Int = memScoped { SetupDiClassGuidsFromNameW(ClassName?.getPointer(this), ClassGuidList?.getPointer(this), ClassGuidListSize, RequiredSize?.getPointer(this)) }

fun SetupDiClassGuidsFromNameExA(ClassName: CPointer<*>?, ClassGuidList: CPointer<*>?, ClassGuidListSize: UInt, RequiredSize: CPointer<*>?, MachineName: CPointer<*>?, Reserved: CPointer<*>?): Int = proc(procs, 311, "SETUPAPI.dll", "SetupDiClassGuidsFromNameExA").toCPointer<CFunction<(Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(ClassName), address(ClassGuidList), ClassGuidListSize.toInt(), address(RequiredSize), address(MachineName), address(Reserved))

fun SetupDiClassGuidsFromNameExA(ClassName: CValuesRef<*>?, ClassGuidList: CValuesRef<*>?, ClassGuidListSize: UInt, RequiredSize: CValuesRef<*>?, MachineName: CValuesRef<*>?, Reserved: CValuesRef<*>?): Int = memScoped { SetupDiClassGuidsFromNameExA(ClassName?.getPointer(this), ClassGuidList?.getPointer(this), ClassGuidListSize, RequiredSize?.getPointer(this), MachineName?.getPointer(this), Reserved?.getPointer(this)) }

fun SetupDiClassGuidsFromNameExW(ClassName: CPointer<*>?, ClassGuidList: CPointer<*>?, ClassGuidListSize: UInt, RequiredSize: CPointer<*>?, MachineName: CPointer<*>?, Reserved: CPointer<*>?): Int = proc(procs, 312, "SETUPAPI.dll", "SetupDiClassGuidsFromNameExW").toCPointer<CFunction<(Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(ClassName), address(ClassGuidList), ClassGuidListSize.toInt(), address(RequiredSize), address(MachineName), address(Reserved))

fun SetupDiClassGuidsFromNameExW(ClassName: CValuesRef<*>?, ClassGuidList: CValuesRef<*>?, ClassGuidListSize: UInt, RequiredSize: CValuesRef<*>?, MachineName: CValuesRef<*>?, Reserved: CValuesRef<*>?): Int = memScoped { SetupDiClassGuidsFromNameExW(ClassName?.getPointer(this), ClassGuidList?.getPointer(this), ClassGuidListSize, RequiredSize?.getPointer(this), MachineName?.getPointer(this), Reserved?.getPointer(this)) }

fun SetupDiGetHwProfileFriendlyNameA(HwProfile: UInt, FriendlyName: CPointer<*>?, FriendlyNameSize: UInt, RequiredSize: CPointer<*>?): Int = proc(procs, 313, "SETUPAPI.dll", "SetupDiGetHwProfileFriendlyNameA").toCPointer<CFunction<(Int, Long, Int, Long) -> Int>>()!!(HwProfile.toInt(), address(FriendlyName), FriendlyNameSize.toInt(), address(RequiredSize))

fun SetupDiGetHwProfileFriendlyNameA(HwProfile: UInt, FriendlyName: CValuesRef<*>?, FriendlyNameSize: UInt, RequiredSize: CValuesRef<*>?): Int = memScoped { SetupDiGetHwProfileFriendlyNameA(HwProfile, FriendlyName?.getPointer(this), FriendlyNameSize, RequiredSize?.getPointer(this)) }

fun SetupDiGetHwProfileFriendlyNameW(HwProfile: UInt, FriendlyName: CPointer<*>?, FriendlyNameSize: UInt, RequiredSize: CPointer<*>?): Int = proc(procs, 314, "SETUPAPI.dll", "SetupDiGetHwProfileFriendlyNameW").toCPointer<CFunction<(Int, Long, Int, Long) -> Int>>()!!(HwProfile.toInt(), address(FriendlyName), FriendlyNameSize.toInt(), address(RequiredSize))

fun SetupDiGetHwProfileFriendlyNameW(HwProfile: UInt, FriendlyName: CValuesRef<*>?, FriendlyNameSize: UInt, RequiredSize: CValuesRef<*>?): Int = memScoped { SetupDiGetHwProfileFriendlyNameW(HwProfile, FriendlyName?.getPointer(this), FriendlyNameSize, RequiredSize?.getPointer(this)) }

fun SetupDiGetHwProfileFriendlyNameExA(HwProfile: UInt, FriendlyName: CPointer<*>?, FriendlyNameSize: UInt, RequiredSize: CPointer<*>?, MachineName: CPointer<*>?, Reserved: CPointer<*>?): Int = proc(procs, 315, "SETUPAPI.dll", "SetupDiGetHwProfileFriendlyNameExA").toCPointer<CFunction<(Int, Long, Int, Long, Long, Long) -> Int>>()!!(HwProfile.toInt(), address(FriendlyName), FriendlyNameSize.toInt(), address(RequiredSize), address(MachineName), address(Reserved))

fun SetupDiGetHwProfileFriendlyNameExA(HwProfile: UInt, FriendlyName: CValuesRef<*>?, FriendlyNameSize: UInt, RequiredSize: CValuesRef<*>?, MachineName: CValuesRef<*>?, Reserved: CValuesRef<*>?): Int = memScoped { SetupDiGetHwProfileFriendlyNameExA(HwProfile, FriendlyName?.getPointer(this), FriendlyNameSize, RequiredSize?.getPointer(this), MachineName?.getPointer(this), Reserved?.getPointer(this)) }

fun SetupDiGetHwProfileFriendlyNameExW(HwProfile: UInt, FriendlyName: CPointer<*>?, FriendlyNameSize: UInt, RequiredSize: CPointer<*>?, MachineName: CPointer<*>?, Reserved: CPointer<*>?): Int = proc(procs, 316, "SETUPAPI.dll", "SetupDiGetHwProfileFriendlyNameExW").toCPointer<CFunction<(Int, Long, Int, Long, Long, Long) -> Int>>()!!(HwProfile.toInt(), address(FriendlyName), FriendlyNameSize.toInt(), address(RequiredSize), address(MachineName), address(Reserved))

fun SetupDiGetHwProfileFriendlyNameExW(HwProfile: UInt, FriendlyName: CValuesRef<*>?, FriendlyNameSize: UInt, RequiredSize: CValuesRef<*>?, MachineName: CValuesRef<*>?, Reserved: CValuesRef<*>?): Int = memScoped { SetupDiGetHwProfileFriendlyNameExW(HwProfile, FriendlyName?.getPointer(this), FriendlyNameSize, RequiredSize?.getPointer(this), MachineName?.getPointer(this), Reserved?.getPointer(this)) }

fun SetupDiGetWizardPage(DeviceInfoSet: Long, DeviceInfoData: CPointer<*>?, InstallWizardData: CPointer<*>?, PageType: UInt, Flags: UInt): COpaquePointer? = proc(procs, 317, "SETUPAPI.dll", "SetupDiGetWizardPage").toCPointer<CFunction<(Long, Long, Long, Int, Int) -> Long>>()!!(DeviceInfoSet, address(DeviceInfoData), address(InstallWizardData), PageType.toInt(), Flags.toInt()).toCPointer<COpaque>()

fun SetupDiGetWizardPage(DeviceInfoSet: Long, DeviceInfoData: CValuesRef<*>?, InstallWizardData: CValuesRef<*>?, PageType: UInt, Flags: UInt): COpaquePointer? = memScoped { SetupDiGetWizardPage(DeviceInfoSet, DeviceInfoData?.getPointer(this), InstallWizardData?.getPointer(this), PageType, Flags) }

fun SetupDiGetSelectedDevice(DeviceInfoSet: Long, DeviceInfoData: CPointer<*>?): Int = proc(procs, 318, "SETUPAPI.dll", "SetupDiGetSelectedDevice").toCPointer<CFunction<(Long, Long) -> Int>>()!!(DeviceInfoSet, address(DeviceInfoData))

fun SetupDiGetSelectedDevice(DeviceInfoSet: Long, DeviceInfoData: CValuesRef<*>?): Int = memScoped { SetupDiGetSelectedDevice(DeviceInfoSet, DeviceInfoData?.getPointer(this)) }

fun SetupDiSetSelectedDevice(DeviceInfoSet: Long, DeviceInfoData: CPointer<*>?): Int = proc(procs, 319, "SETUPAPI.dll", "SetupDiSetSelectedDevice").toCPointer<CFunction<(Long, Long) -> Int>>()!!(DeviceInfoSet, address(DeviceInfoData))

fun SetupDiSetSelectedDevice(DeviceInfoSet: Long, DeviceInfoData: CValuesRef<*>?): Int = memScoped { SetupDiSetSelectedDevice(DeviceInfoSet, DeviceInfoData?.getPointer(this)) }

fun SetupDiGetActualModelsSectionA(Context: CPointer<*>?, AlternatePlatformInfo: CPointer<*>?, InfSectionWithExt: CPointer<*>?, InfSectionWithExtSize: UInt, RequiredSize: CPointer<*>?, Reserved: CPointer<*>?): Int = proc(procs, 320, "SETUPAPI.dll", "SetupDiGetActualModelsSectionA").toCPointer<CFunction<(Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(Context), address(AlternatePlatformInfo), address(InfSectionWithExt), InfSectionWithExtSize.toInt(), address(RequiredSize), address(Reserved))

fun SetupDiGetActualModelsSectionA(Context: CValuesRef<*>?, AlternatePlatformInfo: CValuesRef<*>?, InfSectionWithExt: CValuesRef<*>?, InfSectionWithExtSize: UInt, RequiredSize: CValuesRef<*>?, Reserved: CValuesRef<*>?): Int = memScoped { SetupDiGetActualModelsSectionA(Context?.getPointer(this), AlternatePlatformInfo?.getPointer(this), InfSectionWithExt?.getPointer(this), InfSectionWithExtSize, RequiredSize?.getPointer(this), Reserved?.getPointer(this)) }

fun SetupDiGetActualModelsSectionW(Context: CPointer<*>?, AlternatePlatformInfo: CPointer<*>?, InfSectionWithExt: CPointer<*>?, InfSectionWithExtSize: UInt, RequiredSize: CPointer<*>?, Reserved: CPointer<*>?): Int = proc(procs, 321, "SETUPAPI.dll", "SetupDiGetActualModelsSectionW").toCPointer<CFunction<(Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(Context), address(AlternatePlatformInfo), address(InfSectionWithExt), InfSectionWithExtSize.toInt(), address(RequiredSize), address(Reserved))

fun SetupDiGetActualModelsSectionW(Context: CValuesRef<*>?, AlternatePlatformInfo: CValuesRef<*>?, InfSectionWithExt: CValuesRef<*>?, InfSectionWithExtSize: UInt, RequiredSize: CValuesRef<*>?, Reserved: CValuesRef<*>?): Int = memScoped { SetupDiGetActualModelsSectionW(Context?.getPointer(this), AlternatePlatformInfo?.getPointer(this), InfSectionWithExt?.getPointer(this), InfSectionWithExtSize, RequiredSize?.getPointer(this), Reserved?.getPointer(this)) }

fun SetupDiGetActualSectionToInstallA(InfHandle: CPointer<*>?, InfSectionName: CPointer<*>?, InfSectionWithExt: CPointer<*>?, InfSectionWithExtSize: UInt, RequiredSize: CPointer<*>?, Extension: CPointer<*>?): Int = proc(procs, 322, "SETUPAPI.dll", "SetupDiGetActualSectionToInstallA").toCPointer<CFunction<(Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(InfHandle), address(InfSectionName), address(InfSectionWithExt), InfSectionWithExtSize.toInt(), address(RequiredSize), address(Extension))

fun SetupDiGetActualSectionToInstallA(InfHandle: CValuesRef<*>?, InfSectionName: CValuesRef<*>?, InfSectionWithExt: CValuesRef<*>?, InfSectionWithExtSize: UInt, RequiredSize: CValuesRef<*>?, Extension: CValuesRef<*>?): Int = memScoped { SetupDiGetActualSectionToInstallA(InfHandle?.getPointer(this), InfSectionName?.getPointer(this), InfSectionWithExt?.getPointer(this), InfSectionWithExtSize, RequiredSize?.getPointer(this), Extension?.getPointer(this)) }

fun SetupDiGetActualSectionToInstallW(InfHandle: CPointer<*>?, InfSectionName: CPointer<*>?, InfSectionWithExt: CPointer<*>?, InfSectionWithExtSize: UInt, RequiredSize: CPointer<*>?, Extension: CPointer<*>?): Int = proc(procs, 323, "SETUPAPI.dll", "SetupDiGetActualSectionToInstallW").toCPointer<CFunction<(Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(InfHandle), address(InfSectionName), address(InfSectionWithExt), InfSectionWithExtSize.toInt(), address(RequiredSize), address(Extension))

fun SetupDiGetActualSectionToInstallW(InfHandle: CValuesRef<*>?, InfSectionName: CValuesRef<*>?, InfSectionWithExt: CValuesRef<*>?, InfSectionWithExtSize: UInt, RequiredSize: CValuesRef<*>?, Extension: CValuesRef<*>?): Int = memScoped { SetupDiGetActualSectionToInstallW(InfHandle?.getPointer(this), InfSectionName?.getPointer(this), InfSectionWithExt?.getPointer(this), InfSectionWithExtSize, RequiredSize?.getPointer(this), Extension?.getPointer(this)) }

fun SetupDiGetActualSectionToInstallExA(InfHandle: CPointer<*>?, InfSectionName: CPointer<*>?, AlternatePlatformInfo: CPointer<*>?, InfSectionWithExt: CPointer<*>?, InfSectionWithExtSize: UInt, RequiredSize: CPointer<*>?, Extension: CPointer<*>?, Reserved: CPointer<*>?): Int = proc(procs, 324, "SETUPAPI.dll", "SetupDiGetActualSectionToInstallExA").toCPointer<CFunction<(Long, Long, Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(InfHandle), address(InfSectionName), address(AlternatePlatformInfo), address(InfSectionWithExt), InfSectionWithExtSize.toInt(), address(RequiredSize), address(Extension), address(Reserved))

fun SetupDiGetActualSectionToInstallExA(InfHandle: CValuesRef<*>?, InfSectionName: CValuesRef<*>?, AlternatePlatformInfo: CValuesRef<*>?, InfSectionWithExt: CValuesRef<*>?, InfSectionWithExtSize: UInt, RequiredSize: CValuesRef<*>?, Extension: CValuesRef<*>?, Reserved: CValuesRef<*>?): Int = memScoped { SetupDiGetActualSectionToInstallExA(InfHandle?.getPointer(this), InfSectionName?.getPointer(this), AlternatePlatformInfo?.getPointer(this), InfSectionWithExt?.getPointer(this), InfSectionWithExtSize, RequiredSize?.getPointer(this), Extension?.getPointer(this), Reserved?.getPointer(this)) }

fun SetupDiGetActualSectionToInstallExW(InfHandle: CPointer<*>?, InfSectionName: CPointer<*>?, AlternatePlatformInfo: CPointer<*>?, InfSectionWithExt: CPointer<*>?, InfSectionWithExtSize: UInt, RequiredSize: CPointer<*>?, Extension: CPointer<*>?, Reserved: CPointer<*>?): Int = proc(procs, 325, "SETUPAPI.dll", "SetupDiGetActualSectionToInstallExW").toCPointer<CFunction<(Long, Long, Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(InfHandle), address(InfSectionName), address(AlternatePlatformInfo), address(InfSectionWithExt), InfSectionWithExtSize.toInt(), address(RequiredSize), address(Extension), address(Reserved))

fun SetupDiGetActualSectionToInstallExW(InfHandle: CValuesRef<*>?, InfSectionName: CValuesRef<*>?, AlternatePlatformInfo: CValuesRef<*>?, InfSectionWithExt: CValuesRef<*>?, InfSectionWithExtSize: UInt, RequiredSize: CValuesRef<*>?, Extension: CValuesRef<*>?, Reserved: CValuesRef<*>?): Int = memScoped { SetupDiGetActualSectionToInstallExW(InfHandle?.getPointer(this), InfSectionName?.getPointer(this), AlternatePlatformInfo?.getPointer(this), InfSectionWithExt?.getPointer(this), InfSectionWithExtSize, RequiredSize?.getPointer(this), Extension?.getPointer(this), Reserved?.getPointer(this)) }

fun SetupEnumInfSectionsA(InfHandle: CPointer<*>?, Index: UInt, Buffer: CPointer<*>?, Size: UInt, SizeNeeded: CPointer<*>?): Int = proc(procs, 326, "SETUPAPI.dll", "SetupEnumInfSectionsA").toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(InfHandle), Index.toInt(), address(Buffer), Size.toInt(), address(SizeNeeded))

fun SetupEnumInfSectionsA(InfHandle: CValuesRef<*>?, Index: UInt, Buffer: CValuesRef<*>?, Size: UInt, SizeNeeded: CValuesRef<*>?): Int = memScoped { SetupEnumInfSectionsA(InfHandle?.getPointer(this), Index, Buffer?.getPointer(this), Size, SizeNeeded?.getPointer(this)) }

fun SetupEnumInfSectionsW(InfHandle: CPointer<*>?, Index: UInt, Buffer: CPointer<*>?, Size: UInt, SizeNeeded: CPointer<*>?): Int = proc(procs, 327, "SETUPAPI.dll", "SetupEnumInfSectionsW").toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(InfHandle), Index.toInt(), address(Buffer), Size.toInt(), address(SizeNeeded))

fun SetupEnumInfSectionsW(InfHandle: CValuesRef<*>?, Index: UInt, Buffer: CValuesRef<*>?, Size: UInt, SizeNeeded: CValuesRef<*>?): Int = memScoped { SetupEnumInfSectionsW(InfHandle?.getPointer(this), Index, Buffer?.getPointer(this), Size, SizeNeeded?.getPointer(this)) }

fun SetupVerifyInfFileA(InfName: CPointer<*>?, AltPlatformInfo: CPointer<*>?, InfSignerInfo: CPointer<*>?): Int = proc(procs, 328, "SETUPAPI.dll", "SetupVerifyInfFileA").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(InfName), address(AltPlatformInfo), address(InfSignerInfo))

fun SetupVerifyInfFileA(InfName: CValuesRef<*>?, AltPlatformInfo: CValuesRef<*>?, InfSignerInfo: CValuesRef<*>?): Int = memScoped { SetupVerifyInfFileA(InfName?.getPointer(this), AltPlatformInfo?.getPointer(this), InfSignerInfo?.getPointer(this)) }

fun SetupVerifyInfFileW(InfName: CPointer<*>?, AltPlatformInfo: CPointer<*>?, InfSignerInfo: CPointer<*>?): Int = proc(procs, 329, "SETUPAPI.dll", "SetupVerifyInfFileW").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(InfName), address(AltPlatformInfo), address(InfSignerInfo))

fun SetupVerifyInfFileW(InfName: CValuesRef<*>?, AltPlatformInfo: CValuesRef<*>?, InfSignerInfo: CValuesRef<*>?): Int = memScoped { SetupVerifyInfFileW(InfName?.getPointer(this), AltPlatformInfo?.getPointer(this), InfSignerInfo?.getPointer(this)) }

fun SetupDiGetCustomDevicePropertyA(DeviceInfoSet: Long, DeviceInfoData: CPointer<*>?, CustomPropertyName: CPointer<*>?, Flags: UInt, PropertyRegDataType: CPointer<*>?, PropertyBuffer: CPointer<*>?, PropertyBufferSize: UInt, RequiredSize: CPointer<*>?): Int = proc(procs, 330, "SETUPAPI.dll", "SetupDiGetCustomDevicePropertyA").toCPointer<CFunction<(Long, Long, Long, Int, Long, Long, Int, Long) -> Int>>()!!(DeviceInfoSet, address(DeviceInfoData), address(CustomPropertyName), Flags.toInt(), address(PropertyRegDataType), address(PropertyBuffer), PropertyBufferSize.toInt(), address(RequiredSize))

fun SetupDiGetCustomDevicePropertyA(DeviceInfoSet: Long, DeviceInfoData: CValuesRef<*>?, CustomPropertyName: CValuesRef<*>?, Flags: UInt, PropertyRegDataType: CValuesRef<*>?, PropertyBuffer: CValuesRef<*>?, PropertyBufferSize: UInt, RequiredSize: CValuesRef<*>?): Int = memScoped { SetupDiGetCustomDevicePropertyA(DeviceInfoSet, DeviceInfoData?.getPointer(this), CustomPropertyName?.getPointer(this), Flags, PropertyRegDataType?.getPointer(this), PropertyBuffer?.getPointer(this), PropertyBufferSize, RequiredSize?.getPointer(this)) }

fun SetupDiGetCustomDevicePropertyW(DeviceInfoSet: Long, DeviceInfoData: CPointer<*>?, CustomPropertyName: CPointer<*>?, Flags: UInt, PropertyRegDataType: CPointer<*>?, PropertyBuffer: CPointer<*>?, PropertyBufferSize: UInt, RequiredSize: CPointer<*>?): Int = proc(procs, 331, "SETUPAPI.dll", "SetupDiGetCustomDevicePropertyW").toCPointer<CFunction<(Long, Long, Long, Int, Long, Long, Int, Long) -> Int>>()!!(DeviceInfoSet, address(DeviceInfoData), address(CustomPropertyName), Flags.toInt(), address(PropertyRegDataType), address(PropertyBuffer), PropertyBufferSize.toInt(), address(RequiredSize))

fun SetupDiGetCustomDevicePropertyW(DeviceInfoSet: Long, DeviceInfoData: CValuesRef<*>?, CustomPropertyName: CValuesRef<*>?, Flags: UInt, PropertyRegDataType: CValuesRef<*>?, PropertyBuffer: CValuesRef<*>?, PropertyBufferSize: UInt, RequiredSize: CValuesRef<*>?): Int = memScoped { SetupDiGetCustomDevicePropertyW(DeviceInfoSet, DeviceInfoData?.getPointer(this), CustomPropertyName?.getPointer(this), Flags, PropertyRegDataType?.getPointer(this), PropertyBuffer?.getPointer(this), PropertyBufferSize, RequiredSize?.getPointer(this)) }

fun SetupConfigureWmiFromInfSectionA(InfHandle: CPointer<*>?, SectionName: CPointer<*>?, Flags: UInt): Int = proc(procs, 332, "SETUPAPI.dll", "SetupConfigureWmiFromInfSectionA").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(InfHandle), address(SectionName), Flags.toInt())

fun SetupConfigureWmiFromInfSectionA(InfHandle: CValuesRef<*>?, SectionName: CValuesRef<*>?, Flags: UInt): Int = memScoped { SetupConfigureWmiFromInfSectionA(InfHandle?.getPointer(this), SectionName?.getPointer(this), Flags) }

fun SetupConfigureWmiFromInfSectionW(InfHandle: CPointer<*>?, SectionName: CPointer<*>?, Flags: UInt): Int = proc(procs, 333, "SETUPAPI.dll", "SetupConfigureWmiFromInfSectionW").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(InfHandle), address(SectionName), Flags.toInt())

fun SetupConfigureWmiFromInfSectionW(InfHandle: CValuesRef<*>?, SectionName: CValuesRef<*>?, Flags: UInt): Int = memScoped { SetupConfigureWmiFromInfSectionW(InfHandle?.getPointer(this), SectionName?.getPointer(this), Flags) }

fun CM_Add_Empty_Log_Conf(plcLogConf: CPointer<*>?, dnDevInst: UInt, Priority: Int, ulFlags: UInt): UInt = proc(procs, 334, "CFGMGR32.dll", "CM_Add_Empty_Log_Conf").toCPointer<CFunction<(Long, Int, Int, Int) -> Int>>()!!(address(plcLogConf), dnDevInst.toInt(), Priority, ulFlags.toInt()).toUInt()

fun CM_Add_Empty_Log_Conf(plcLogConf: CValuesRef<*>?, dnDevInst: UInt, Priority: Int, ulFlags: UInt): UInt = memScoped { CM_Add_Empty_Log_Conf(plcLogConf?.getPointer(this), dnDevInst, Priority, ulFlags) }

fun CM_Add_Empty_Log_Conf_Ex(plcLogConf: CPointer<*>?, dnDevInst: UInt, Priority: Int, ulFlags: UInt, hMachine: Long): UInt = proc(procs, 335, "CFGMGR32.dll", "CM_Add_Empty_Log_Conf_Ex").toCPointer<CFunction<(Long, Int, Int, Int, Long) -> Int>>()!!(address(plcLogConf), dnDevInst.toInt(), Priority, ulFlags.toInt(), hMachine).toUInt()

fun CM_Add_Empty_Log_Conf_Ex(plcLogConf: CValuesRef<*>?, dnDevInst: UInt, Priority: Int, ulFlags: UInt, hMachine: Long): UInt = memScoped { CM_Add_Empty_Log_Conf_Ex(plcLogConf?.getPointer(this), dnDevInst, Priority, ulFlags, hMachine) }

fun CM_Add_IDA(dnDevInst: UInt, pszID: CPointer<*>?, ulFlags: UInt): UInt = proc(procs, 336, "CFGMGR32.dll", "CM_Add_IDA").toCPointer<CFunction<(Int, Long, Int) -> Int>>()!!(dnDevInst.toInt(), address(pszID), ulFlags.toInt()).toUInt()

fun CM_Add_IDA(dnDevInst: UInt, pszID: CValuesRef<*>?, ulFlags: UInt): UInt = memScoped { CM_Add_IDA(dnDevInst, pszID?.getPointer(this), ulFlags) }

fun CM_Add_IDW(dnDevInst: UInt, pszID: CPointer<*>?, ulFlags: UInt): UInt = proc(procs, 337, "CFGMGR32.dll", "CM_Add_IDW").toCPointer<CFunction<(Int, Long, Int) -> Int>>()!!(dnDevInst.toInt(), address(pszID), ulFlags.toInt()).toUInt()

fun CM_Add_IDW(dnDevInst: UInt, pszID: CValuesRef<*>?, ulFlags: UInt): UInt = memScoped { CM_Add_IDW(dnDevInst, pszID?.getPointer(this), ulFlags) }

fun CM_Add_ID_ExA(dnDevInst: UInt, pszID: CPointer<*>?, ulFlags: UInt, hMachine: Long): UInt = proc(procs, 338, "CFGMGR32.dll", "CM_Add_ID_ExA").toCPointer<CFunction<(Int, Long, Int, Long) -> Int>>()!!(dnDevInst.toInt(), address(pszID), ulFlags.toInt(), hMachine).toUInt()

fun CM_Add_ID_ExA(dnDevInst: UInt, pszID: CValuesRef<*>?, ulFlags: UInt, hMachine: Long): UInt = memScoped { CM_Add_ID_ExA(dnDevInst, pszID?.getPointer(this), ulFlags, hMachine) }

fun CM_Add_ID_ExW(dnDevInst: UInt, pszID: CPointer<*>?, ulFlags: UInt, hMachine: Long): UInt = proc(procs, 339, "CFGMGR32.dll", "CM_Add_ID_ExW").toCPointer<CFunction<(Int, Long, Int, Long) -> Int>>()!!(dnDevInst.toInt(), address(pszID), ulFlags.toInt(), hMachine).toUInt()

fun CM_Add_ID_ExW(dnDevInst: UInt, pszID: CValuesRef<*>?, ulFlags: UInt, hMachine: Long): UInt = memScoped { CM_Add_ID_ExW(dnDevInst, pszID?.getPointer(this), ulFlags, hMachine) }

fun CM_Add_Range(ullStartValue: ULong, ullEndValue: ULong, rlh: ULong, ulFlags: UInt): UInt = proc(procs, 340, "CFGMGR32.dll", "CM_Add_Range").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(ullStartValue.toLong(), ullEndValue.toLong(), rlh.toLong(), ulFlags.toInt()).toUInt()

fun CM_Add_Res_Des(prdResDes: CPointer<*>?, lcLogConf: ULong, ResourceID: UInt, ResourceData: CPointer<*>?, ResourceLen: UInt, ulFlags: UInt): UInt = proc(procs, 341, "CFGMGR32.dll", "CM_Add_Res_Des").toCPointer<CFunction<(Long, Long, Int, Long, Int, Int) -> Int>>()!!(address(prdResDes), lcLogConf.toLong(), ResourceID.toInt(), address(ResourceData), ResourceLen.toInt(), ulFlags.toInt()).toUInt()

fun CM_Add_Res_Des(prdResDes: CValuesRef<*>?, lcLogConf: ULong, ResourceID: UInt, ResourceData: CValuesRef<*>?, ResourceLen: UInt, ulFlags: UInt): UInt = memScoped { CM_Add_Res_Des(prdResDes?.getPointer(this), lcLogConf, ResourceID, ResourceData?.getPointer(this), ResourceLen, ulFlags) }

fun CM_Add_Res_Des_Ex(prdResDes: CPointer<*>?, lcLogConf: ULong, ResourceID: UInt, ResourceData: CPointer<*>?, ResourceLen: UInt, ulFlags: UInt, hMachine: Long): UInt = proc(procs, 342, "CFGMGR32.dll", "CM_Add_Res_Des_Ex").toCPointer<CFunction<(Long, Long, Int, Long, Int, Int, Long) -> Int>>()!!(address(prdResDes), lcLogConf.toLong(), ResourceID.toInt(), address(ResourceData), ResourceLen.toInt(), ulFlags.toInt(), hMachine).toUInt()

fun CM_Add_Res_Des_Ex(prdResDes: CValuesRef<*>?, lcLogConf: ULong, ResourceID: UInt, ResourceData: CValuesRef<*>?, ResourceLen: UInt, ulFlags: UInt, hMachine: Long): UInt = memScoped { CM_Add_Res_Des_Ex(prdResDes?.getPointer(this), lcLogConf, ResourceID, ResourceData?.getPointer(this), ResourceLen, ulFlags, hMachine) }

fun CM_Connect_MachineA(UNCServerName: CPointer<*>?, phMachine: CPointer<*>?): UInt = proc(procs, 343, "CFGMGR32.dll", "CM_Connect_MachineA").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(UNCServerName), address(phMachine)).toUInt()

fun CM_Connect_MachineA(UNCServerName: CValuesRef<*>?, phMachine: CValuesRef<*>?): UInt = memScoped { CM_Connect_MachineA(UNCServerName?.getPointer(this), phMachine?.getPointer(this)) }

fun CM_Connect_MachineW(UNCServerName: CPointer<*>?, phMachine: CPointer<*>?): UInt = proc(procs, 344, "CFGMGR32.dll", "CM_Connect_MachineW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(UNCServerName), address(phMachine)).toUInt()

fun CM_Connect_MachineW(UNCServerName: CValuesRef<*>?, phMachine: CValuesRef<*>?): UInt = memScoped { CM_Connect_MachineW(UNCServerName?.getPointer(this), phMachine?.getPointer(this)) }

fun CM_Create_DevNodeA(pdnDevInst: CPointer<*>?, pDeviceID: CPointer<*>?, dnParent: UInt, ulFlags: UInt): UInt = proc(procs, 345, "CFGMGR32.dll", "CM_Create_DevNodeA").toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(pdnDevInst), address(pDeviceID), dnParent.toInt(), ulFlags.toInt()).toUInt()

fun CM_Create_DevNodeA(pdnDevInst: CValuesRef<*>?, pDeviceID: CValuesRef<*>?, dnParent: UInt, ulFlags: UInt): UInt = memScoped { CM_Create_DevNodeA(pdnDevInst?.getPointer(this), pDeviceID?.getPointer(this), dnParent, ulFlags) }

fun CM_Create_DevNodeW(pdnDevInst: CPointer<*>?, pDeviceID: CPointer<*>?, dnParent: UInt, ulFlags: UInt): UInt = proc(procs, 346, "CFGMGR32.dll", "CM_Create_DevNodeW").toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(pdnDevInst), address(pDeviceID), dnParent.toInt(), ulFlags.toInt()).toUInt()

fun CM_Create_DevNodeW(pdnDevInst: CValuesRef<*>?, pDeviceID: CValuesRef<*>?, dnParent: UInt, ulFlags: UInt): UInt = memScoped { CM_Create_DevNodeW(pdnDevInst?.getPointer(this), pDeviceID?.getPointer(this), dnParent, ulFlags) }

fun CM_Create_DevNode_ExA(pdnDevInst: CPointer<*>?, pDeviceID: CPointer<*>?, dnParent: UInt, ulFlags: UInt, hMachine: Long): UInt = proc(procs, 347, "CFGMGR32.dll", "CM_Create_DevNode_ExA").toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(pdnDevInst), address(pDeviceID), dnParent.toInt(), ulFlags.toInt(), hMachine).toUInt()

fun CM_Create_DevNode_ExA(pdnDevInst: CValuesRef<*>?, pDeviceID: CValuesRef<*>?, dnParent: UInt, ulFlags: UInt, hMachine: Long): UInt = memScoped { CM_Create_DevNode_ExA(pdnDevInst?.getPointer(this), pDeviceID?.getPointer(this), dnParent, ulFlags, hMachine) }

fun CM_Create_DevNode_ExW(pdnDevInst: CPointer<*>?, pDeviceID: CPointer<*>?, dnParent: UInt, ulFlags: UInt, hMachine: Long): UInt = proc(procs, 348, "CFGMGR32.dll", "CM_Create_DevNode_ExW").toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(pdnDevInst), address(pDeviceID), dnParent.toInt(), ulFlags.toInt(), hMachine).toUInt()

fun CM_Create_DevNode_ExW(pdnDevInst: CValuesRef<*>?, pDeviceID: CValuesRef<*>?, dnParent: UInt, ulFlags: UInt, hMachine: Long): UInt = memScoped { CM_Create_DevNode_ExW(pdnDevInst?.getPointer(this), pDeviceID?.getPointer(this), dnParent, ulFlags, hMachine) }

fun CM_Create_Range_List(prlh: CPointer<*>?, ulFlags: UInt): UInt = proc(procs, 349, "CFGMGR32.dll", "CM_Create_Range_List").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(prlh), ulFlags.toInt()).toUInt()

fun CM_Create_Range_List(prlh: CValuesRef<*>?, ulFlags: UInt): UInt = memScoped { CM_Create_Range_List(prlh?.getPointer(this), ulFlags) }

fun CM_Delete_Class_Key(ClassGuid: CPointer<*>?, ulFlags: UInt): UInt = proc(procs, 350, "CFGMGR32.dll", "CM_Delete_Class_Key").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(ClassGuid), ulFlags.toInt()).toUInt()

fun CM_Delete_Class_Key(ClassGuid: CValuesRef<*>?, ulFlags: UInt): UInt = memScoped { CM_Delete_Class_Key(ClassGuid?.getPointer(this), ulFlags) }

fun CM_Delete_Class_Key_Ex(ClassGuid: CPointer<*>?, ulFlags: UInt, hMachine: Long): UInt = proc(procs, 351, "CFGMGR32.dll", "CM_Delete_Class_Key_Ex").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(ClassGuid), ulFlags.toInt(), hMachine).toUInt()

fun CM_Delete_Class_Key_Ex(ClassGuid: CValuesRef<*>?, ulFlags: UInt, hMachine: Long): UInt = memScoped { CM_Delete_Class_Key_Ex(ClassGuid?.getPointer(this), ulFlags, hMachine) }

fun CM_Delete_DevNode_Key(dnDevNode: UInt, ulHardwareProfile: UInt, ulFlags: UInt): UInt = proc(procs, 352, "CFGMGR32.dll", "CM_Delete_DevNode_Key").toCPointer<CFunction<(Int, Int, Int) -> Int>>()!!(dnDevNode.toInt(), ulHardwareProfile.toInt(), ulFlags.toInt()).toUInt()

fun CM_Delete_DevNode_Key_Ex(dnDevNode: UInt, ulHardwareProfile: UInt, ulFlags: UInt, hMachine: Long): UInt = proc(procs, 353, "CFGMGR32.dll", "CM_Delete_DevNode_Key_Ex").toCPointer<CFunction<(Int, Int, Int, Long) -> Int>>()!!(dnDevNode.toInt(), ulHardwareProfile.toInt(), ulFlags.toInt(), hMachine).toUInt()

fun CM_Delete_Range(ullStartValue: ULong, ullEndValue: ULong, rlh: ULong, ulFlags: UInt): UInt = proc(procs, 354, "CFGMGR32.dll", "CM_Delete_Range").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(ullStartValue.toLong(), ullEndValue.toLong(), rlh.toLong(), ulFlags.toInt()).toUInt()

fun CM_Detect_Resource_Conflict(dnDevInst: UInt, ResourceID: UInt, ResourceData: CPointer<*>?, ResourceLen: UInt, pbConflictDetected: CPointer<*>?, ulFlags: UInt): UInt = proc(procs, 355, "CFGMGR32.dll", "CM_Detect_Resource_Conflict").toCPointer<CFunction<(Int, Int, Long, Int, Long, Int) -> Int>>()!!(dnDevInst.toInt(), ResourceID.toInt(), address(ResourceData), ResourceLen.toInt(), address(pbConflictDetected), ulFlags.toInt()).toUInt()

fun CM_Detect_Resource_Conflict(dnDevInst: UInt, ResourceID: UInt, ResourceData: CValuesRef<*>?, ResourceLen: UInt, pbConflictDetected: CValuesRef<*>?, ulFlags: UInt): UInt = memScoped { CM_Detect_Resource_Conflict(dnDevInst, ResourceID, ResourceData?.getPointer(this), ResourceLen, pbConflictDetected?.getPointer(this), ulFlags) }

fun CM_Detect_Resource_Conflict_Ex(dnDevInst: UInt, ResourceID: UInt, ResourceData: CPointer<*>?, ResourceLen: UInt, pbConflictDetected: CPointer<*>?, ulFlags: UInt, hMachine: Long): UInt = proc(procs, 356, "CFGMGR32.dll", "CM_Detect_Resource_Conflict_Ex").toCPointer<CFunction<(Int, Int, Long, Int, Long, Int, Long) -> Int>>()!!(dnDevInst.toInt(), ResourceID.toInt(), address(ResourceData), ResourceLen.toInt(), address(pbConflictDetected), ulFlags.toInt(), hMachine).toUInt()

fun CM_Detect_Resource_Conflict_Ex(dnDevInst: UInt, ResourceID: UInt, ResourceData: CValuesRef<*>?, ResourceLen: UInt, pbConflictDetected: CValuesRef<*>?, ulFlags: UInt, hMachine: Long): UInt = memScoped { CM_Detect_Resource_Conflict_Ex(dnDevInst, ResourceID, ResourceData?.getPointer(this), ResourceLen, pbConflictDetected?.getPointer(this), ulFlags, hMachine) }

fun CM_Disable_DevNode(dnDevInst: UInt, ulFlags: UInt): UInt = proc(procs, 357, "CFGMGR32.dll", "CM_Disable_DevNode").toCPointer<CFunction<(Int, Int) -> Int>>()!!(dnDevInst.toInt(), ulFlags.toInt()).toUInt()

fun CM_Disable_DevNode_Ex(dnDevInst: UInt, ulFlags: UInt, hMachine: Long): UInt = proc(procs, 358, "CFGMGR32.dll", "CM_Disable_DevNode_Ex").toCPointer<CFunction<(Int, Int, Long) -> Int>>()!!(dnDevInst.toInt(), ulFlags.toInt(), hMachine).toUInt()

fun CM_Disconnect_Machine(hMachine: Long): UInt = proc(procs, 359, "CFGMGR32.dll", "CM_Disconnect_Machine").toCPointer<CFunction<(Long) -> Int>>()!!(hMachine).toUInt()

fun CM_Dup_Range_List(rlhOld: ULong, rlhNew: ULong, ulFlags: UInt): UInt = proc(procs, 360, "CFGMGR32.dll", "CM_Dup_Range_List").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(rlhOld.toLong(), rlhNew.toLong(), ulFlags.toInt()).toUInt()

fun CM_Enable_DevNode(dnDevInst: UInt, ulFlags: UInt): UInt = proc(procs, 361, "CFGMGR32.dll", "CM_Enable_DevNode").toCPointer<CFunction<(Int, Int) -> Int>>()!!(dnDevInst.toInt(), ulFlags.toInt()).toUInt()

fun CM_Enable_DevNode_Ex(dnDevInst: UInt, ulFlags: UInt, hMachine: Long): UInt = proc(procs, 362, "CFGMGR32.dll", "CM_Enable_DevNode_Ex").toCPointer<CFunction<(Int, Int, Long) -> Int>>()!!(dnDevInst.toInt(), ulFlags.toInt(), hMachine).toUInt()

fun CM_Enumerate_Classes(ulClassIndex: UInt, ClassGuid: CPointer<*>?, ulFlags: UInt): UInt = proc(procs, 363, "CFGMGR32.dll", "CM_Enumerate_Classes").toCPointer<CFunction<(Int, Long, Int) -> Int>>()!!(ulClassIndex.toInt(), address(ClassGuid), ulFlags.toInt()).toUInt()

fun CM_Enumerate_Classes(ulClassIndex: UInt, ClassGuid: CValuesRef<*>?, ulFlags: UInt): UInt = memScoped { CM_Enumerate_Classes(ulClassIndex, ClassGuid?.getPointer(this), ulFlags) }

fun CM_Enumerate_Classes_Ex(ulClassIndex: UInt, ClassGuid: CPointer<*>?, ulFlags: UInt, hMachine: Long): UInt = proc(procs, 364, "CFGMGR32.dll", "CM_Enumerate_Classes_Ex").toCPointer<CFunction<(Int, Long, Int, Long) -> Int>>()!!(ulClassIndex.toInt(), address(ClassGuid), ulFlags.toInt(), hMachine).toUInt()

fun CM_Enumerate_Classes_Ex(ulClassIndex: UInt, ClassGuid: CValuesRef<*>?, ulFlags: UInt, hMachine: Long): UInt = memScoped { CM_Enumerate_Classes_Ex(ulClassIndex, ClassGuid?.getPointer(this), ulFlags, hMachine) }

fun CM_Enumerate_EnumeratorsA(ulEnumIndex: UInt, Buffer: CPointer<*>?, pulLength: CPointer<*>?, ulFlags: UInt): UInt = proc(procs, 365, "CFGMGR32.dll", "CM_Enumerate_EnumeratorsA").toCPointer<CFunction<(Int, Long, Long, Int) -> Int>>()!!(ulEnumIndex.toInt(), address(Buffer), address(pulLength), ulFlags.toInt()).toUInt()

fun CM_Enumerate_EnumeratorsA(ulEnumIndex: UInt, Buffer: CValuesRef<*>?, pulLength: CValuesRef<*>?, ulFlags: UInt): UInt = memScoped { CM_Enumerate_EnumeratorsA(ulEnumIndex, Buffer?.getPointer(this), pulLength?.getPointer(this), ulFlags) }

fun CM_Enumerate_EnumeratorsW(ulEnumIndex: UInt, Buffer: CPointer<*>?, pulLength: CPointer<*>?, ulFlags: UInt): UInt = proc(procs, 366, "CFGMGR32.dll", "CM_Enumerate_EnumeratorsW").toCPointer<CFunction<(Int, Long, Long, Int) -> Int>>()!!(ulEnumIndex.toInt(), address(Buffer), address(pulLength), ulFlags.toInt()).toUInt()

fun CM_Enumerate_EnumeratorsW(ulEnumIndex: UInt, Buffer: CValuesRef<*>?, pulLength: CValuesRef<*>?, ulFlags: UInt): UInt = memScoped { CM_Enumerate_EnumeratorsW(ulEnumIndex, Buffer?.getPointer(this), pulLength?.getPointer(this), ulFlags) }

fun CM_Enumerate_Enumerators_ExA(ulEnumIndex: UInt, Buffer: CPointer<*>?, pulLength: CPointer<*>?, ulFlags: UInt, hMachine: Long): UInt = proc(procs, 367, "CFGMGR32.dll", "CM_Enumerate_Enumerators_ExA").toCPointer<CFunction<(Int, Long, Long, Int, Long) -> Int>>()!!(ulEnumIndex.toInt(), address(Buffer), address(pulLength), ulFlags.toInt(), hMachine).toUInt()

fun CM_Enumerate_Enumerators_ExA(ulEnumIndex: UInt, Buffer: CValuesRef<*>?, pulLength: CValuesRef<*>?, ulFlags: UInt, hMachine: Long): UInt = memScoped { CM_Enumerate_Enumerators_ExA(ulEnumIndex, Buffer?.getPointer(this), pulLength?.getPointer(this), ulFlags, hMachine) }

fun CM_Enumerate_Enumerators_ExW(ulEnumIndex: UInt, Buffer: CPointer<*>?, pulLength: CPointer<*>?, ulFlags: UInt, hMachine: Long): UInt = proc(procs, 368, "CFGMGR32.dll", "CM_Enumerate_Enumerators_ExW").toCPointer<CFunction<(Int, Long, Long, Int, Long) -> Int>>()!!(ulEnumIndex.toInt(), address(Buffer), address(pulLength), ulFlags.toInt(), hMachine).toUInt()

fun CM_Enumerate_Enumerators_ExW(ulEnumIndex: UInt, Buffer: CValuesRef<*>?, pulLength: CValuesRef<*>?, ulFlags: UInt, hMachine: Long): UInt = memScoped { CM_Enumerate_Enumerators_ExW(ulEnumIndex, Buffer?.getPointer(this), pulLength?.getPointer(this), ulFlags, hMachine) }

fun CM_Find_Range(pullStart: CPointer<*>?, ullStart: ULong, ulLength: UInt, ullAlignment: ULong, ullEnd: ULong, rlh: ULong, ulFlags: UInt): UInt = proc(procs, 369, "CFGMGR32.dll", "CM_Find_Range").toCPointer<CFunction<(Long, Long, Int, Long, Long, Long, Int) -> Int>>()!!(address(pullStart), ullStart.toLong(), ulLength.toInt(), ullAlignment.toLong(), ullEnd.toLong(), rlh.toLong(), ulFlags.toInt()).toUInt()

fun CM_Find_Range(pullStart: CValuesRef<*>?, ullStart: ULong, ulLength: UInt, ullAlignment: ULong, ullEnd: ULong, rlh: ULong, ulFlags: UInt): UInt = memScoped { CM_Find_Range(pullStart?.getPointer(this), ullStart, ulLength, ullAlignment, ullEnd, rlh, ulFlags) }

fun CM_First_Range(rlh: ULong, pullStart: CPointer<*>?, pullEnd: CPointer<*>?, preElement: CPointer<*>?, ulFlags: UInt): UInt = proc(procs, 370, "CFGMGR32.dll", "CM_First_Range").toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Int>>()!!(rlh.toLong(), address(pullStart), address(pullEnd), address(preElement), ulFlags.toInt()).toUInt()

fun CM_First_Range(rlh: ULong, pullStart: CValuesRef<*>?, pullEnd: CValuesRef<*>?, preElement: CValuesRef<*>?, ulFlags: UInt): UInt = memScoped { CM_First_Range(rlh, pullStart?.getPointer(this), pullEnd?.getPointer(this), preElement?.getPointer(this), ulFlags) }

fun CM_Free_Log_Conf(lcLogConfToBeFreed: ULong, ulFlags: UInt): UInt = proc(procs, 371, "CFGMGR32.dll", "CM_Free_Log_Conf").toCPointer<CFunction<(Long, Int) -> Int>>()!!(lcLogConfToBeFreed.toLong(), ulFlags.toInt()).toUInt()

fun CM_Free_Log_Conf_Ex(lcLogConfToBeFreed: ULong, ulFlags: UInt, hMachine: Long): UInt = proc(procs, 372, "CFGMGR32.dll", "CM_Free_Log_Conf_Ex").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(lcLogConfToBeFreed.toLong(), ulFlags.toInt(), hMachine).toUInt()

fun CM_Free_Log_Conf_Handle(lcLogConf: ULong): UInt = proc(procs, 373, "CFGMGR32.dll", "CM_Free_Log_Conf_Handle").toCPointer<CFunction<(Long) -> Int>>()!!(lcLogConf.toLong()).toUInt()

fun CM_Free_Range_List(rlh: ULong, ulFlags: UInt): UInt = proc(procs, 374, "CFGMGR32.dll", "CM_Free_Range_List").toCPointer<CFunction<(Long, Int) -> Int>>()!!(rlh.toLong(), ulFlags.toInt()).toUInt()

fun CM_Free_Res_Des(prdResDes: CPointer<*>?, rdResDes: ULong, ulFlags: UInt): UInt = proc(procs, 375, "CFGMGR32.dll", "CM_Free_Res_Des").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(prdResDes), rdResDes.toLong(), ulFlags.toInt()).toUInt()

fun CM_Free_Res_Des(prdResDes: CValuesRef<*>?, rdResDes: ULong, ulFlags: UInt): UInt = memScoped { CM_Free_Res_Des(prdResDes?.getPointer(this), rdResDes, ulFlags) }

fun CM_Free_Res_Des_Ex(prdResDes: CPointer<*>?, rdResDes: ULong, ulFlags: UInt, hMachine: Long): UInt = proc(procs, 376, "CFGMGR32.dll", "CM_Free_Res_Des_Ex").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(prdResDes), rdResDes.toLong(), ulFlags.toInt(), hMachine).toUInt()

fun CM_Free_Res_Des_Ex(prdResDes: CValuesRef<*>?, rdResDes: ULong, ulFlags: UInt, hMachine: Long): UInt = memScoped { CM_Free_Res_Des_Ex(prdResDes?.getPointer(this), rdResDes, ulFlags, hMachine) }

fun CM_Free_Res_Des_Handle(rdResDes: ULong): UInt = proc(procs, 377, "CFGMGR32.dll", "CM_Free_Res_Des_Handle").toCPointer<CFunction<(Long) -> Int>>()!!(rdResDes.toLong()).toUInt()

fun CM_Get_Child(pdnDevInst: CPointer<*>?, dnDevInst: UInt, ulFlags: UInt): UInt = proc(procs, 378, "CFGMGR32.dll", "CM_Get_Child").toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(pdnDevInst), dnDevInst.toInt(), ulFlags.toInt()).toUInt()

fun CM_Get_Child(pdnDevInst: CValuesRef<*>?, dnDevInst: UInt, ulFlags: UInt): UInt = memScoped { CM_Get_Child(pdnDevInst?.getPointer(this), dnDevInst, ulFlags) }

fun CM_Get_Child_Ex(pdnDevInst: CPointer<*>?, dnDevInst: UInt, ulFlags: UInt, hMachine: Long): UInt = proc(procs, 379, "CFGMGR32.dll", "CM_Get_Child_Ex").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(pdnDevInst), dnDevInst.toInt(), ulFlags.toInt(), hMachine).toUInt()

fun CM_Get_Child_Ex(pdnDevInst: CValuesRef<*>?, dnDevInst: UInt, ulFlags: UInt, hMachine: Long): UInt = memScoped { CM_Get_Child_Ex(pdnDevInst?.getPointer(this), dnDevInst, ulFlags, hMachine) }

fun CM_Get_Class_NameA(ClassGuid: CPointer<*>?, Buffer: CPointer<*>?, pulLength: CPointer<*>?, ulFlags: UInt): UInt = proc(procs, 380, "CFGMGR32.dll", "CM_Get_Class_NameA").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(ClassGuid), address(Buffer), address(pulLength), ulFlags.toInt()).toUInt()

fun CM_Get_Class_NameA(ClassGuid: CValuesRef<*>?, Buffer: CValuesRef<*>?, pulLength: CValuesRef<*>?, ulFlags: UInt): UInt = memScoped { CM_Get_Class_NameA(ClassGuid?.getPointer(this), Buffer?.getPointer(this), pulLength?.getPointer(this), ulFlags) }

fun CM_Get_Class_NameW(ClassGuid: CPointer<*>?, Buffer: CPointer<*>?, pulLength: CPointer<*>?, ulFlags: UInt): UInt = proc(procs, 381, "CFGMGR32.dll", "CM_Get_Class_NameW").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(ClassGuid), address(Buffer), address(pulLength), ulFlags.toInt()).toUInt()

fun CM_Get_Class_NameW(ClassGuid: CValuesRef<*>?, Buffer: CValuesRef<*>?, pulLength: CValuesRef<*>?, ulFlags: UInt): UInt = memScoped { CM_Get_Class_NameW(ClassGuid?.getPointer(this), Buffer?.getPointer(this), pulLength?.getPointer(this), ulFlags) }

fun CM_Get_Class_Name_ExA(ClassGuid: CPointer<*>?, Buffer: CPointer<*>?, pulLength: CPointer<*>?, ulFlags: UInt, hMachine: Long): UInt = proc(procs, 382, "CFGMGR32.dll", "CM_Get_Class_Name_ExA").toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(ClassGuid), address(Buffer), address(pulLength), ulFlags.toInt(), hMachine).toUInt()

fun CM_Get_Class_Name_ExA(ClassGuid: CValuesRef<*>?, Buffer: CValuesRef<*>?, pulLength: CValuesRef<*>?, ulFlags: UInt, hMachine: Long): UInt = memScoped { CM_Get_Class_Name_ExA(ClassGuid?.getPointer(this), Buffer?.getPointer(this), pulLength?.getPointer(this), ulFlags, hMachine) }

fun CM_Get_Class_Name_ExW(ClassGuid: CPointer<*>?, Buffer: CPointer<*>?, pulLength: CPointer<*>?, ulFlags: UInt, hMachine: Long): UInt = proc(procs, 383, "CFGMGR32.dll", "CM_Get_Class_Name_ExW").toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(ClassGuid), address(Buffer), address(pulLength), ulFlags.toInt(), hMachine).toUInt()

fun CM_Get_Class_Name_ExW(ClassGuid: CValuesRef<*>?, Buffer: CValuesRef<*>?, pulLength: CValuesRef<*>?, ulFlags: UInt, hMachine: Long): UInt = memScoped { CM_Get_Class_Name_ExW(ClassGuid?.getPointer(this), Buffer?.getPointer(this), pulLength?.getPointer(this), ulFlags, hMachine) }

fun CM_Get_Class_Key_NameA(ClassGuid: CPointer<*>?, pszKeyName: CPointer<*>?, pulLength: CPointer<*>?, ulFlags: UInt): UInt = proc(procs, 384, "CFGMGR32.dll", "CM_Get_Class_Key_NameA").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(ClassGuid), address(pszKeyName), address(pulLength), ulFlags.toInt()).toUInt()

fun CM_Get_Class_Key_NameA(ClassGuid: CValuesRef<*>?, pszKeyName: CValuesRef<*>?, pulLength: CValuesRef<*>?, ulFlags: UInt): UInt = memScoped { CM_Get_Class_Key_NameA(ClassGuid?.getPointer(this), pszKeyName?.getPointer(this), pulLength?.getPointer(this), ulFlags) }

fun CM_Get_Class_Key_NameW(ClassGuid: CPointer<*>?, pszKeyName: CPointer<*>?, pulLength: CPointer<*>?, ulFlags: UInt): UInt = proc(procs, 385, "CFGMGR32.dll", "CM_Get_Class_Key_NameW").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(ClassGuid), address(pszKeyName), address(pulLength), ulFlags.toInt()).toUInt()

fun CM_Get_Class_Key_NameW(ClassGuid: CValuesRef<*>?, pszKeyName: CValuesRef<*>?, pulLength: CValuesRef<*>?, ulFlags: UInt): UInt = memScoped { CM_Get_Class_Key_NameW(ClassGuid?.getPointer(this), pszKeyName?.getPointer(this), pulLength?.getPointer(this), ulFlags) }

fun CM_Get_Class_Key_Name_ExA(ClassGuid: CPointer<*>?, pszKeyName: CPointer<*>?, pulLength: CPointer<*>?, ulFlags: UInt, hMachine: Long): UInt = proc(procs, 386, "CFGMGR32.dll", "CM_Get_Class_Key_Name_ExA").toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(ClassGuid), address(pszKeyName), address(pulLength), ulFlags.toInt(), hMachine).toUInt()

fun CM_Get_Class_Key_Name_ExA(ClassGuid: CValuesRef<*>?, pszKeyName: CValuesRef<*>?, pulLength: CValuesRef<*>?, ulFlags: UInt, hMachine: Long): UInt = memScoped { CM_Get_Class_Key_Name_ExA(ClassGuid?.getPointer(this), pszKeyName?.getPointer(this), pulLength?.getPointer(this), ulFlags, hMachine) }

fun CM_Get_Class_Key_Name_ExW(ClassGuid: CPointer<*>?, pszKeyName: CPointer<*>?, pulLength: CPointer<*>?, ulFlags: UInt, hMachine: Long): UInt = proc(procs, 387, "CFGMGR32.dll", "CM_Get_Class_Key_Name_ExW").toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(ClassGuid), address(pszKeyName), address(pulLength), ulFlags.toInt(), hMachine).toUInt()

fun CM_Get_Class_Key_Name_ExW(ClassGuid: CValuesRef<*>?, pszKeyName: CValuesRef<*>?, pulLength: CValuesRef<*>?, ulFlags: UInt, hMachine: Long): UInt = memScoped { CM_Get_Class_Key_Name_ExW(ClassGuid?.getPointer(this), pszKeyName?.getPointer(this), pulLength?.getPointer(this), ulFlags, hMachine) }

fun CM_Get_Depth(pulDepth: CPointer<*>?, dnDevInst: UInt, ulFlags: UInt): UInt = proc(procs, 388, "CFGMGR32.dll", "CM_Get_Depth").toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(pulDepth), dnDevInst.toInt(), ulFlags.toInt()).toUInt()

fun CM_Get_Depth(pulDepth: CValuesRef<*>?, dnDevInst: UInt, ulFlags: UInt): UInt = memScoped { CM_Get_Depth(pulDepth?.getPointer(this), dnDevInst, ulFlags) }

fun CM_Get_Depth_Ex(pulDepth: CPointer<*>?, dnDevInst: UInt, ulFlags: UInt, hMachine: Long): UInt = proc(procs, 389, "CFGMGR32.dll", "CM_Get_Depth_Ex").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(pulDepth), dnDevInst.toInt(), ulFlags.toInt(), hMachine).toUInt()

fun CM_Get_Depth_Ex(pulDepth: CValuesRef<*>?, dnDevInst: UInt, ulFlags: UInt, hMachine: Long): UInt = memScoped { CM_Get_Depth_Ex(pulDepth?.getPointer(this), dnDevInst, ulFlags, hMachine) }

fun CM_Get_Device_IDA(dnDevInst: UInt, Buffer: CPointer<*>?, BufferLen: UInt, ulFlags: UInt): UInt = proc(procs, 390, "CFGMGR32.dll", "CM_Get_Device_IDA").toCPointer<CFunction<(Int, Long, Int, Int) -> Int>>()!!(dnDevInst.toInt(), address(Buffer), BufferLen.toInt(), ulFlags.toInt()).toUInt()

fun CM_Get_Device_IDA(dnDevInst: UInt, Buffer: CValuesRef<*>?, BufferLen: UInt, ulFlags: UInt): UInt = memScoped { CM_Get_Device_IDA(dnDevInst, Buffer?.getPointer(this), BufferLen, ulFlags) }

fun CM_Get_Device_IDW(dnDevInst: UInt, Buffer: CPointer<*>?, BufferLen: UInt, ulFlags: UInt): UInt = proc(procs, 391, "CFGMGR32.dll", "CM_Get_Device_IDW").toCPointer<CFunction<(Int, Long, Int, Int) -> Int>>()!!(dnDevInst.toInt(), address(Buffer), BufferLen.toInt(), ulFlags.toInt()).toUInt()

fun CM_Get_Device_IDW(dnDevInst: UInt, Buffer: CValuesRef<*>?, BufferLen: UInt, ulFlags: UInt): UInt = memScoped { CM_Get_Device_IDW(dnDevInst, Buffer?.getPointer(this), BufferLen, ulFlags) }

fun CM_Get_Device_ID_ExA(dnDevInst: UInt, Buffer: CPointer<*>?, BufferLen: UInt, ulFlags: UInt, hMachine: Long): UInt = proc(procs, 392, "CFGMGR32.dll", "CM_Get_Device_ID_ExA").toCPointer<CFunction<(Int, Long, Int, Int, Long) -> Int>>()!!(dnDevInst.toInt(), address(Buffer), BufferLen.toInt(), ulFlags.toInt(), hMachine).toUInt()

fun CM_Get_Device_ID_ExA(dnDevInst: UInt, Buffer: CValuesRef<*>?, BufferLen: UInt, ulFlags: UInt, hMachine: Long): UInt = memScoped { CM_Get_Device_ID_ExA(dnDevInst, Buffer?.getPointer(this), BufferLen, ulFlags, hMachine) }

fun CM_Get_Device_ID_ExW(dnDevInst: UInt, Buffer: CPointer<*>?, BufferLen: UInt, ulFlags: UInt, hMachine: Long): UInt = proc(procs, 393, "CFGMGR32.dll", "CM_Get_Device_ID_ExW").toCPointer<CFunction<(Int, Long, Int, Int, Long) -> Int>>()!!(dnDevInst.toInt(), address(Buffer), BufferLen.toInt(), ulFlags.toInt(), hMachine).toUInt()

fun CM_Get_Device_ID_ExW(dnDevInst: UInt, Buffer: CValuesRef<*>?, BufferLen: UInt, ulFlags: UInt, hMachine: Long): UInt = memScoped { CM_Get_Device_ID_ExW(dnDevInst, Buffer?.getPointer(this), BufferLen, ulFlags, hMachine) }

fun CM_Get_Device_ID_ListA(pszFilter: CPointer<*>?, Buffer: CPointer<*>?, BufferLen: UInt, ulFlags: UInt): UInt = proc(procs, 394, "CFGMGR32.dll", "CM_Get_Device_ID_ListA").toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(pszFilter), address(Buffer), BufferLen.toInt(), ulFlags.toInt()).toUInt()

fun CM_Get_Device_ID_ListA(pszFilter: CValuesRef<*>?, Buffer: CValuesRef<*>?, BufferLen: UInt, ulFlags: UInt): UInt = memScoped { CM_Get_Device_ID_ListA(pszFilter?.getPointer(this), Buffer?.getPointer(this), BufferLen, ulFlags) }

fun CM_Get_Device_ID_ListW(pszFilter: CPointer<*>?, Buffer: CPointer<*>?, BufferLen: UInt, ulFlags: UInt): UInt = proc(procs, 395, "CFGMGR32.dll", "CM_Get_Device_ID_ListW").toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(pszFilter), address(Buffer), BufferLen.toInt(), ulFlags.toInt()).toUInt()

fun CM_Get_Device_ID_ListW(pszFilter: CValuesRef<*>?, Buffer: CValuesRef<*>?, BufferLen: UInt, ulFlags: UInt): UInt = memScoped { CM_Get_Device_ID_ListW(pszFilter?.getPointer(this), Buffer?.getPointer(this), BufferLen, ulFlags) }

fun CM_Get_Device_ID_List_ExA(pszFilter: CPointer<*>?, Buffer: CPointer<*>?, BufferLen: UInt, ulFlags: UInt, hMachine: Long): UInt = proc(procs, 396, "CFGMGR32.dll", "CM_Get_Device_ID_List_ExA").toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(pszFilter), address(Buffer), BufferLen.toInt(), ulFlags.toInt(), hMachine).toUInt()

fun CM_Get_Device_ID_List_ExA(pszFilter: CValuesRef<*>?, Buffer: CValuesRef<*>?, BufferLen: UInt, ulFlags: UInt, hMachine: Long): UInt = memScoped { CM_Get_Device_ID_List_ExA(pszFilter?.getPointer(this), Buffer?.getPointer(this), BufferLen, ulFlags, hMachine) }

fun CM_Get_Device_ID_List_ExW(pszFilter: CPointer<*>?, Buffer: CPointer<*>?, BufferLen: UInt, ulFlags: UInt, hMachine: Long): UInt = proc(procs, 397, "CFGMGR32.dll", "CM_Get_Device_ID_List_ExW").toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(pszFilter), address(Buffer), BufferLen.toInt(), ulFlags.toInt(), hMachine).toUInt()

fun CM_Get_Device_ID_List_ExW(pszFilter: CValuesRef<*>?, Buffer: CValuesRef<*>?, BufferLen: UInt, ulFlags: UInt, hMachine: Long): UInt = memScoped { CM_Get_Device_ID_List_ExW(pszFilter?.getPointer(this), Buffer?.getPointer(this), BufferLen, ulFlags, hMachine) }

fun CM_Get_Device_ID_List_SizeA(pulLen: CPointer<*>?, pszFilter: CPointer<*>?, ulFlags: UInt): UInt = proc(procs, 398, "CFGMGR32.dll", "CM_Get_Device_ID_List_SizeA").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(pulLen), address(pszFilter), ulFlags.toInt()).toUInt()

fun CM_Get_Device_ID_List_SizeA(pulLen: CValuesRef<*>?, pszFilter: CValuesRef<*>?, ulFlags: UInt): UInt = memScoped { CM_Get_Device_ID_List_SizeA(pulLen?.getPointer(this), pszFilter?.getPointer(this), ulFlags) }

fun CM_Get_Device_ID_List_SizeW(pulLen: CPointer<*>?, pszFilter: CPointer<*>?, ulFlags: UInt): UInt = proc(procs, 399, "CFGMGR32.dll", "CM_Get_Device_ID_List_SizeW").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(pulLen), address(pszFilter), ulFlags.toInt()).toUInt()

fun CM_Get_Device_ID_List_SizeW(pulLen: CValuesRef<*>?, pszFilter: CValuesRef<*>?, ulFlags: UInt): UInt = memScoped { CM_Get_Device_ID_List_SizeW(pulLen?.getPointer(this), pszFilter?.getPointer(this), ulFlags) }

fun CM_Get_Device_ID_List_Size_ExA(pulLen: CPointer<*>?, pszFilter: CPointer<*>?, ulFlags: UInt, hMachine: Long): UInt = proc(procs, 400, "CFGMGR32.dll", "CM_Get_Device_ID_List_Size_ExA").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(pulLen), address(pszFilter), ulFlags.toInt(), hMachine).toUInt()

fun CM_Get_Device_ID_List_Size_ExA(pulLen: CValuesRef<*>?, pszFilter: CValuesRef<*>?, ulFlags: UInt, hMachine: Long): UInt = memScoped { CM_Get_Device_ID_List_Size_ExA(pulLen?.getPointer(this), pszFilter?.getPointer(this), ulFlags, hMachine) }

fun CM_Get_Device_ID_List_Size_ExW(pulLen: CPointer<*>?, pszFilter: CPointer<*>?, ulFlags: UInt, hMachine: Long): UInt = proc(procs, 401, "CFGMGR32.dll", "CM_Get_Device_ID_List_Size_ExW").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(pulLen), address(pszFilter), ulFlags.toInt(), hMachine).toUInt()

fun CM_Get_Device_ID_List_Size_ExW(pulLen: CValuesRef<*>?, pszFilter: CValuesRef<*>?, ulFlags: UInt, hMachine: Long): UInt = memScoped { CM_Get_Device_ID_List_Size_ExW(pulLen?.getPointer(this), pszFilter?.getPointer(this), ulFlags, hMachine) }

fun CM_Get_Device_ID_Size(pulLen: CPointer<*>?, dnDevInst: UInt, ulFlags: UInt): UInt = proc(procs, 402, "CFGMGR32.dll", "CM_Get_Device_ID_Size").toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(pulLen), dnDevInst.toInt(), ulFlags.toInt()).toUInt()

fun CM_Get_Device_ID_Size(pulLen: CValuesRef<*>?, dnDevInst: UInt, ulFlags: UInt): UInt = memScoped { CM_Get_Device_ID_Size(pulLen?.getPointer(this), dnDevInst, ulFlags) }

fun CM_Get_Device_ID_Size_Ex(pulLen: CPointer<*>?, dnDevInst: UInt, ulFlags: UInt, hMachine: Long): UInt = proc(procs, 403, "CFGMGR32.dll", "CM_Get_Device_ID_Size_Ex").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(pulLen), dnDevInst.toInt(), ulFlags.toInt(), hMachine).toUInt()

fun CM_Get_Device_ID_Size_Ex(pulLen: CValuesRef<*>?, dnDevInst: UInt, ulFlags: UInt, hMachine: Long): UInt = memScoped { CM_Get_Device_ID_Size_Ex(pulLen?.getPointer(this), dnDevInst, ulFlags, hMachine) }

fun CM_Get_DevNode_PropertyW(dnDevInst: UInt, PropertyKey: CPointer<*>?, PropertyType: CPointer<*>?, PropertyBuffer: CPointer<*>?, PropertyBufferSize: CPointer<*>?, ulFlags: UInt): UInt = proc(procs, 404, "CFGMGR32.dll", "CM_Get_DevNode_PropertyW").toCPointer<CFunction<(Int, Long, Long, Long, Long, Int) -> Int>>()!!(dnDevInst.toInt(), address(PropertyKey), address(PropertyType), address(PropertyBuffer), address(PropertyBufferSize), ulFlags.toInt()).toUInt()

fun CM_Get_DevNode_PropertyW(dnDevInst: UInt, PropertyKey: CValuesRef<*>?, PropertyType: CValuesRef<*>?, PropertyBuffer: CValuesRef<*>?, PropertyBufferSize: CValuesRef<*>?, ulFlags: UInt): UInt = memScoped { CM_Get_DevNode_PropertyW(dnDevInst, PropertyKey?.getPointer(this), PropertyType?.getPointer(this), PropertyBuffer?.getPointer(this), PropertyBufferSize?.getPointer(this), ulFlags) }

fun CM_Get_DevNode_Property_ExW(dnDevInst: UInt, PropertyKey: CPointer<*>?, PropertyType: CPointer<*>?, PropertyBuffer: CPointer<*>?, PropertyBufferSize: CPointer<*>?, ulFlags: UInt, hMachine: Long): UInt = proc(procs, 405, "CFGMGR32.dll", "CM_Get_DevNode_Property_ExW").toCPointer<CFunction<(Int, Long, Long, Long, Long, Int, Long) -> Int>>()!!(dnDevInst.toInt(), address(PropertyKey), address(PropertyType), address(PropertyBuffer), address(PropertyBufferSize), ulFlags.toInt(), hMachine).toUInt()

fun CM_Get_DevNode_Property_ExW(dnDevInst: UInt, PropertyKey: CValuesRef<*>?, PropertyType: CValuesRef<*>?, PropertyBuffer: CValuesRef<*>?, PropertyBufferSize: CValuesRef<*>?, ulFlags: UInt, hMachine: Long): UInt = memScoped { CM_Get_DevNode_Property_ExW(dnDevInst, PropertyKey?.getPointer(this), PropertyType?.getPointer(this), PropertyBuffer?.getPointer(this), PropertyBufferSize?.getPointer(this), ulFlags, hMachine) }

fun CM_Get_DevNode_Property_Keys(dnDevInst: UInt, PropertyKeyArray: CPointer<*>?, PropertyKeyCount: CPointer<*>?, ulFlags: UInt): UInt = proc(procs, 406, "CFGMGR32.dll", "CM_Get_DevNode_Property_Keys").toCPointer<CFunction<(Int, Long, Long, Int) -> Int>>()!!(dnDevInst.toInt(), address(PropertyKeyArray), address(PropertyKeyCount), ulFlags.toInt()).toUInt()

fun CM_Get_DevNode_Property_Keys(dnDevInst: UInt, PropertyKeyArray: CValuesRef<*>?, PropertyKeyCount: CValuesRef<*>?, ulFlags: UInt): UInt = memScoped { CM_Get_DevNode_Property_Keys(dnDevInst, PropertyKeyArray?.getPointer(this), PropertyKeyCount?.getPointer(this), ulFlags) }

fun CM_Get_DevNode_Property_Keys_Ex(dnDevInst: UInt, PropertyKeyArray: CPointer<*>?, PropertyKeyCount: CPointer<*>?, ulFlags: UInt, hMachine: Long): UInt = proc(procs, 407, "CFGMGR32.dll", "CM_Get_DevNode_Property_Keys_Ex").toCPointer<CFunction<(Int, Long, Long, Int, Long) -> Int>>()!!(dnDevInst.toInt(), address(PropertyKeyArray), address(PropertyKeyCount), ulFlags.toInt(), hMachine).toUInt()

fun CM_Get_DevNode_Property_Keys_Ex(dnDevInst: UInt, PropertyKeyArray: CValuesRef<*>?, PropertyKeyCount: CValuesRef<*>?, ulFlags: UInt, hMachine: Long): UInt = memScoped { CM_Get_DevNode_Property_Keys_Ex(dnDevInst, PropertyKeyArray?.getPointer(this), PropertyKeyCount?.getPointer(this), ulFlags, hMachine) }

fun CM_Get_DevNode_Registry_PropertyA(dnDevInst: UInt, ulProperty: UInt, pulRegDataType: CPointer<*>?, Buffer: CPointer<*>?, pulLength: CPointer<*>?, ulFlags: UInt): UInt = proc(procs, 408, "CFGMGR32.dll", "CM_Get_DevNode_Registry_PropertyA").toCPointer<CFunction<(Int, Int, Long, Long, Long, Int) -> Int>>()!!(dnDevInst.toInt(), ulProperty.toInt(), address(pulRegDataType), address(Buffer), address(pulLength), ulFlags.toInt()).toUInt()

fun CM_Get_DevNode_Registry_PropertyA(dnDevInst: UInt, ulProperty: UInt, pulRegDataType: CValuesRef<*>?, Buffer: CValuesRef<*>?, pulLength: CValuesRef<*>?, ulFlags: UInt): UInt = memScoped { CM_Get_DevNode_Registry_PropertyA(dnDevInst, ulProperty, pulRegDataType?.getPointer(this), Buffer?.getPointer(this), pulLength?.getPointer(this), ulFlags) }

fun CM_Get_DevNode_Registry_PropertyW(dnDevInst: UInt, ulProperty: UInt, pulRegDataType: CPointer<*>?, Buffer: CPointer<*>?, pulLength: CPointer<*>?, ulFlags: UInt): UInt = proc(procs, 409, "CFGMGR32.dll", "CM_Get_DevNode_Registry_PropertyW").toCPointer<CFunction<(Int, Int, Long, Long, Long, Int) -> Int>>()!!(dnDevInst.toInt(), ulProperty.toInt(), address(pulRegDataType), address(Buffer), address(pulLength), ulFlags.toInt()).toUInt()

fun CM_Get_DevNode_Registry_PropertyW(dnDevInst: UInt, ulProperty: UInt, pulRegDataType: CValuesRef<*>?, Buffer: CValuesRef<*>?, pulLength: CValuesRef<*>?, ulFlags: UInt): UInt = memScoped { CM_Get_DevNode_Registry_PropertyW(dnDevInst, ulProperty, pulRegDataType?.getPointer(this), Buffer?.getPointer(this), pulLength?.getPointer(this), ulFlags) }

fun CM_Get_DevNode_Registry_Property_ExA(dnDevInst: UInt, ulProperty: UInt, pulRegDataType: CPointer<*>?, Buffer: CPointer<*>?, pulLength: CPointer<*>?, ulFlags: UInt, hMachine: Long): UInt = proc(procs, 410, "CFGMGR32.dll", "CM_Get_DevNode_Registry_Property_ExA").toCPointer<CFunction<(Int, Int, Long, Long, Long, Int, Long) -> Int>>()!!(dnDevInst.toInt(), ulProperty.toInt(), address(pulRegDataType), address(Buffer), address(pulLength), ulFlags.toInt(), hMachine).toUInt()

fun CM_Get_DevNode_Registry_Property_ExA(dnDevInst: UInt, ulProperty: UInt, pulRegDataType: CValuesRef<*>?, Buffer: CValuesRef<*>?, pulLength: CValuesRef<*>?, ulFlags: UInt, hMachine: Long): UInt = memScoped { CM_Get_DevNode_Registry_Property_ExA(dnDevInst, ulProperty, pulRegDataType?.getPointer(this), Buffer?.getPointer(this), pulLength?.getPointer(this), ulFlags, hMachine) }

fun CM_Get_DevNode_Registry_Property_ExW(dnDevInst: UInt, ulProperty: UInt, pulRegDataType: CPointer<*>?, Buffer: CPointer<*>?, pulLength: CPointer<*>?, ulFlags: UInt, hMachine: Long): UInt = proc(procs, 411, "CFGMGR32.dll", "CM_Get_DevNode_Registry_Property_ExW").toCPointer<CFunction<(Int, Int, Long, Long, Long, Int, Long) -> Int>>()!!(dnDevInst.toInt(), ulProperty.toInt(), address(pulRegDataType), address(Buffer), address(pulLength), ulFlags.toInt(), hMachine).toUInt()

fun CM_Get_DevNode_Registry_Property_ExW(dnDevInst: UInt, ulProperty: UInt, pulRegDataType: CValuesRef<*>?, Buffer: CValuesRef<*>?, pulLength: CValuesRef<*>?, ulFlags: UInt, hMachine: Long): UInt = memScoped { CM_Get_DevNode_Registry_Property_ExW(dnDevInst, ulProperty, pulRegDataType?.getPointer(this), Buffer?.getPointer(this), pulLength?.getPointer(this), ulFlags, hMachine) }

fun CM_Get_DevNode_Custom_PropertyA(dnDevInst: UInt, pszCustomPropertyName: CPointer<*>?, pulRegDataType: CPointer<*>?, Buffer: CPointer<*>?, pulLength: CPointer<*>?, ulFlags: UInt): UInt = proc(procs, 412, "CFGMGR32.dll", "CM_Get_DevNode_Custom_PropertyA").toCPointer<CFunction<(Int, Long, Long, Long, Long, Int) -> Int>>()!!(dnDevInst.toInt(), address(pszCustomPropertyName), address(pulRegDataType), address(Buffer), address(pulLength), ulFlags.toInt()).toUInt()

fun CM_Get_DevNode_Custom_PropertyA(dnDevInst: UInt, pszCustomPropertyName: CValuesRef<*>?, pulRegDataType: CValuesRef<*>?, Buffer: CValuesRef<*>?, pulLength: CValuesRef<*>?, ulFlags: UInt): UInt = memScoped { CM_Get_DevNode_Custom_PropertyA(dnDevInst, pszCustomPropertyName?.getPointer(this), pulRegDataType?.getPointer(this), Buffer?.getPointer(this), pulLength?.getPointer(this), ulFlags) }

fun CM_Get_DevNode_Custom_PropertyW(dnDevInst: UInt, pszCustomPropertyName: CPointer<*>?, pulRegDataType: CPointer<*>?, Buffer: CPointer<*>?, pulLength: CPointer<*>?, ulFlags: UInt): UInt = proc(procs, 413, "CFGMGR32.dll", "CM_Get_DevNode_Custom_PropertyW").toCPointer<CFunction<(Int, Long, Long, Long, Long, Int) -> Int>>()!!(dnDevInst.toInt(), address(pszCustomPropertyName), address(pulRegDataType), address(Buffer), address(pulLength), ulFlags.toInt()).toUInt()

fun CM_Get_DevNode_Custom_PropertyW(dnDevInst: UInt, pszCustomPropertyName: CValuesRef<*>?, pulRegDataType: CValuesRef<*>?, Buffer: CValuesRef<*>?, pulLength: CValuesRef<*>?, ulFlags: UInt): UInt = memScoped { CM_Get_DevNode_Custom_PropertyW(dnDevInst, pszCustomPropertyName?.getPointer(this), pulRegDataType?.getPointer(this), Buffer?.getPointer(this), pulLength?.getPointer(this), ulFlags) }

fun CM_Get_DevNode_Custom_Property_ExA(dnDevInst: UInt, pszCustomPropertyName: CPointer<*>?, pulRegDataType: CPointer<*>?, Buffer: CPointer<*>?, pulLength: CPointer<*>?, ulFlags: UInt, hMachine: Long): UInt = proc(procs, 414, "CFGMGR32.dll", "CM_Get_DevNode_Custom_Property_ExA").toCPointer<CFunction<(Int, Long, Long, Long, Long, Int, Long) -> Int>>()!!(dnDevInst.toInt(), address(pszCustomPropertyName), address(pulRegDataType), address(Buffer), address(pulLength), ulFlags.toInt(), hMachine).toUInt()

fun CM_Get_DevNode_Custom_Property_ExA(dnDevInst: UInt, pszCustomPropertyName: CValuesRef<*>?, pulRegDataType: CValuesRef<*>?, Buffer: CValuesRef<*>?, pulLength: CValuesRef<*>?, ulFlags: UInt, hMachine: Long): UInt = memScoped { CM_Get_DevNode_Custom_Property_ExA(dnDevInst, pszCustomPropertyName?.getPointer(this), pulRegDataType?.getPointer(this), Buffer?.getPointer(this), pulLength?.getPointer(this), ulFlags, hMachine) }

fun CM_Get_DevNode_Custom_Property_ExW(dnDevInst: UInt, pszCustomPropertyName: CPointer<*>?, pulRegDataType: CPointer<*>?, Buffer: CPointer<*>?, pulLength: CPointer<*>?, ulFlags: UInt, hMachine: Long): UInt = proc(procs, 415, "CFGMGR32.dll", "CM_Get_DevNode_Custom_Property_ExW").toCPointer<CFunction<(Int, Long, Long, Long, Long, Int, Long) -> Int>>()!!(dnDevInst.toInt(), address(pszCustomPropertyName), address(pulRegDataType), address(Buffer), address(pulLength), ulFlags.toInt(), hMachine).toUInt()

fun CM_Get_DevNode_Custom_Property_ExW(dnDevInst: UInt, pszCustomPropertyName: CValuesRef<*>?, pulRegDataType: CValuesRef<*>?, Buffer: CValuesRef<*>?, pulLength: CValuesRef<*>?, ulFlags: UInt, hMachine: Long): UInt = memScoped { CM_Get_DevNode_Custom_Property_ExW(dnDevInst, pszCustomPropertyName?.getPointer(this), pulRegDataType?.getPointer(this), Buffer?.getPointer(this), pulLength?.getPointer(this), ulFlags, hMachine) }

fun CM_Get_DevNode_Status(pulStatus: CPointer<*>?, pulProblemNumber: CPointer<*>?, dnDevInst: UInt, ulFlags: UInt): UInt = proc(procs, 416, "CFGMGR32.dll", "CM_Get_DevNode_Status").toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(pulStatus), address(pulProblemNumber), dnDevInst.toInt(), ulFlags.toInt()).toUInt()

fun CM_Get_DevNode_Status(pulStatus: CValuesRef<*>?, pulProblemNumber: CValuesRef<*>?, dnDevInst: UInt, ulFlags: UInt): UInt = memScoped { CM_Get_DevNode_Status(pulStatus?.getPointer(this), pulProblemNumber?.getPointer(this), dnDevInst, ulFlags) }

fun CM_Get_DevNode_Status_Ex(pulStatus: CPointer<*>?, pulProblemNumber: CPointer<*>?, dnDevInst: UInt, ulFlags: UInt, hMachine: Long): UInt = proc(procs, 417, "CFGMGR32.dll", "CM_Get_DevNode_Status_Ex").toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(pulStatus), address(pulProblemNumber), dnDevInst.toInt(), ulFlags.toInt(), hMachine).toUInt()

fun CM_Get_DevNode_Status_Ex(pulStatus: CValuesRef<*>?, pulProblemNumber: CValuesRef<*>?, dnDevInst: UInt, ulFlags: UInt, hMachine: Long): UInt = memScoped { CM_Get_DevNode_Status_Ex(pulStatus?.getPointer(this), pulProblemNumber?.getPointer(this), dnDevInst, ulFlags, hMachine) }

fun CM_Get_First_Log_Conf(plcLogConf: CPointer<*>?, dnDevInst: UInt, ulFlags: UInt): UInt = proc(procs, 418, "CFGMGR32.dll", "CM_Get_First_Log_Conf").toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(plcLogConf), dnDevInst.toInt(), ulFlags.toInt()).toUInt()

fun CM_Get_First_Log_Conf(plcLogConf: CValuesRef<*>?, dnDevInst: UInt, ulFlags: UInt): UInt = memScoped { CM_Get_First_Log_Conf(plcLogConf?.getPointer(this), dnDevInst, ulFlags) }

fun CM_Get_First_Log_Conf_Ex(plcLogConf: CPointer<*>?, dnDevInst: UInt, ulFlags: UInt, hMachine: Long): UInt = proc(procs, 419, "CFGMGR32.dll", "CM_Get_First_Log_Conf_Ex").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(plcLogConf), dnDevInst.toInt(), ulFlags.toInt(), hMachine).toUInt()

fun CM_Get_First_Log_Conf_Ex(plcLogConf: CValuesRef<*>?, dnDevInst: UInt, ulFlags: UInt, hMachine: Long): UInt = memScoped { CM_Get_First_Log_Conf_Ex(plcLogConf?.getPointer(this), dnDevInst, ulFlags, hMachine) }

fun CM_Get_Global_State(pulState: CPointer<*>?, ulFlags: UInt): UInt = proc(procs, 420, "CFGMGR32.dll", "CM_Get_Global_State").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(pulState), ulFlags.toInt()).toUInt()

fun CM_Get_Global_State(pulState: CValuesRef<*>?, ulFlags: UInt): UInt = memScoped { CM_Get_Global_State(pulState?.getPointer(this), ulFlags) }

fun CM_Get_Global_State_Ex(pulState: CPointer<*>?, ulFlags: UInt, hMachine: Long): UInt = proc(procs, 421, "CFGMGR32.dll", "CM_Get_Global_State_Ex").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(pulState), ulFlags.toInt(), hMachine).toUInt()

fun CM_Get_Global_State_Ex(pulState: CValuesRef<*>?, ulFlags: UInt, hMachine: Long): UInt = memScoped { CM_Get_Global_State_Ex(pulState?.getPointer(this), ulFlags, hMachine) }

fun CM_Get_Hardware_Profile_InfoA(ulIndex: UInt, pHWProfileInfo: CPointer<*>?, ulFlags: UInt): UInt = proc(procs, 422, "CFGMGR32.dll", "CM_Get_Hardware_Profile_InfoA").toCPointer<CFunction<(Int, Long, Int) -> Int>>()!!(ulIndex.toInt(), address(pHWProfileInfo), ulFlags.toInt()).toUInt()

fun CM_Get_Hardware_Profile_InfoA(ulIndex: UInt, pHWProfileInfo: CValuesRef<*>?, ulFlags: UInt): UInt = memScoped { CM_Get_Hardware_Profile_InfoA(ulIndex, pHWProfileInfo?.getPointer(this), ulFlags) }

fun CM_Get_Hardware_Profile_Info_ExA(ulIndex: UInt, pHWProfileInfo: CPointer<*>?, ulFlags: UInt, hMachine: Long): UInt = proc(procs, 423, "CFGMGR32.dll", "CM_Get_Hardware_Profile_Info_ExA").toCPointer<CFunction<(Int, Long, Int, Long) -> Int>>()!!(ulIndex.toInt(), address(pHWProfileInfo), ulFlags.toInt(), hMachine).toUInt()

fun CM_Get_Hardware_Profile_Info_ExA(ulIndex: UInt, pHWProfileInfo: CValuesRef<*>?, ulFlags: UInt, hMachine: Long): UInt = memScoped { CM_Get_Hardware_Profile_Info_ExA(ulIndex, pHWProfileInfo?.getPointer(this), ulFlags, hMachine) }

fun CM_Get_Hardware_Profile_InfoW(ulIndex: UInt, pHWProfileInfo: CPointer<*>?, ulFlags: UInt): UInt = proc(procs, 424, "CFGMGR32.dll", "CM_Get_Hardware_Profile_InfoW").toCPointer<CFunction<(Int, Long, Int) -> Int>>()!!(ulIndex.toInt(), address(pHWProfileInfo), ulFlags.toInt()).toUInt()

fun CM_Get_Hardware_Profile_InfoW(ulIndex: UInt, pHWProfileInfo: CValuesRef<*>?, ulFlags: UInt): UInt = memScoped { CM_Get_Hardware_Profile_InfoW(ulIndex, pHWProfileInfo?.getPointer(this), ulFlags) }

fun CM_Get_Hardware_Profile_Info_ExW(ulIndex: UInt, pHWProfileInfo: CPointer<*>?, ulFlags: UInt, hMachine: Long): UInt = proc(procs, 425, "CFGMGR32.dll", "CM_Get_Hardware_Profile_Info_ExW").toCPointer<CFunction<(Int, Long, Int, Long) -> Int>>()!!(ulIndex.toInt(), address(pHWProfileInfo), ulFlags.toInt(), hMachine).toUInt()

fun CM_Get_Hardware_Profile_Info_ExW(ulIndex: UInt, pHWProfileInfo: CValuesRef<*>?, ulFlags: UInt, hMachine: Long): UInt = memScoped { CM_Get_Hardware_Profile_Info_ExW(ulIndex, pHWProfileInfo?.getPointer(this), ulFlags, hMachine) }

fun CM_Get_HW_Prof_FlagsA(pDeviceID: CPointer<*>?, ulHardwareProfile: UInt, pulValue: CPointer<*>?, ulFlags: UInt): UInt = proc(procs, 426, "CFGMGR32.dll", "CM_Get_HW_Prof_FlagsA").toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(pDeviceID), ulHardwareProfile.toInt(), address(pulValue), ulFlags.toInt()).toUInt()

fun CM_Get_HW_Prof_FlagsA(pDeviceID: CValuesRef<*>?, ulHardwareProfile: UInt, pulValue: CValuesRef<*>?, ulFlags: UInt): UInt = memScoped { CM_Get_HW_Prof_FlagsA(pDeviceID?.getPointer(this), ulHardwareProfile, pulValue?.getPointer(this), ulFlags) }

fun CM_Get_HW_Prof_FlagsW(pDeviceID: CPointer<*>?, ulHardwareProfile: UInt, pulValue: CPointer<*>?, ulFlags: UInt): UInt = proc(procs, 427, "CFGMGR32.dll", "CM_Get_HW_Prof_FlagsW").toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(pDeviceID), ulHardwareProfile.toInt(), address(pulValue), ulFlags.toInt()).toUInt()

fun CM_Get_HW_Prof_FlagsW(pDeviceID: CValuesRef<*>?, ulHardwareProfile: UInt, pulValue: CValuesRef<*>?, ulFlags: UInt): UInt = memScoped { CM_Get_HW_Prof_FlagsW(pDeviceID?.getPointer(this), ulHardwareProfile, pulValue?.getPointer(this), ulFlags) }

fun CM_Get_HW_Prof_Flags_ExA(pDeviceID: CPointer<*>?, ulHardwareProfile: UInt, pulValue: CPointer<*>?, ulFlags: UInt, hMachine: Long): UInt = proc(procs, 428, "CFGMGR32.dll", "CM_Get_HW_Prof_Flags_ExA").toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(pDeviceID), ulHardwareProfile.toInt(), address(pulValue), ulFlags.toInt(), hMachine).toUInt()

fun CM_Get_HW_Prof_Flags_ExA(pDeviceID: CValuesRef<*>?, ulHardwareProfile: UInt, pulValue: CValuesRef<*>?, ulFlags: UInt, hMachine: Long): UInt = memScoped { CM_Get_HW_Prof_Flags_ExA(pDeviceID?.getPointer(this), ulHardwareProfile, pulValue?.getPointer(this), ulFlags, hMachine) }

fun CM_Get_HW_Prof_Flags_ExW(pDeviceID: CPointer<*>?, ulHardwareProfile: UInt, pulValue: CPointer<*>?, ulFlags: UInt, hMachine: Long): UInt = proc(procs, 429, "CFGMGR32.dll", "CM_Get_HW_Prof_Flags_ExW").toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(pDeviceID), ulHardwareProfile.toInt(), address(pulValue), ulFlags.toInt(), hMachine).toUInt()

fun CM_Get_HW_Prof_Flags_ExW(pDeviceID: CValuesRef<*>?, ulHardwareProfile: UInt, pulValue: CValuesRef<*>?, ulFlags: UInt, hMachine: Long): UInt = memScoped { CM_Get_HW_Prof_Flags_ExW(pDeviceID?.getPointer(this), ulHardwareProfile, pulValue?.getPointer(this), ulFlags, hMachine) }

fun CM_Get_Device_Interface_AliasA(pszDeviceInterface: CPointer<*>?, AliasInterfaceGuid: CPointer<*>?, pszAliasDeviceInterface: CPointer<*>?, pulLength: CPointer<*>?, ulFlags: UInt): UInt = proc(procs, 430, "CFGMGR32.dll", "CM_Get_Device_Interface_AliasA").toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Int>>()!!(address(pszDeviceInterface), address(AliasInterfaceGuid), address(pszAliasDeviceInterface), address(pulLength), ulFlags.toInt()).toUInt()

fun CM_Get_Device_Interface_AliasA(pszDeviceInterface: CValuesRef<*>?, AliasInterfaceGuid: CValuesRef<*>?, pszAliasDeviceInterface: CValuesRef<*>?, pulLength: CValuesRef<*>?, ulFlags: UInt): UInt = memScoped { CM_Get_Device_Interface_AliasA(pszDeviceInterface?.getPointer(this), AliasInterfaceGuid?.getPointer(this), pszAliasDeviceInterface?.getPointer(this), pulLength?.getPointer(this), ulFlags) }

fun CM_Get_Device_Interface_AliasW(pszDeviceInterface: CPointer<*>?, AliasInterfaceGuid: CPointer<*>?, pszAliasDeviceInterface: CPointer<*>?, pulLength: CPointer<*>?, ulFlags: UInt): UInt = proc(procs, 431, "CFGMGR32.dll", "CM_Get_Device_Interface_AliasW").toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Int>>()!!(address(pszDeviceInterface), address(AliasInterfaceGuid), address(pszAliasDeviceInterface), address(pulLength), ulFlags.toInt()).toUInt()

fun CM_Get_Device_Interface_AliasW(pszDeviceInterface: CValuesRef<*>?, AliasInterfaceGuid: CValuesRef<*>?, pszAliasDeviceInterface: CValuesRef<*>?, pulLength: CValuesRef<*>?, ulFlags: UInt): UInt = memScoped { CM_Get_Device_Interface_AliasW(pszDeviceInterface?.getPointer(this), AliasInterfaceGuid?.getPointer(this), pszAliasDeviceInterface?.getPointer(this), pulLength?.getPointer(this), ulFlags) }

fun CM_Get_Device_Interface_Alias_ExA(pszDeviceInterface: CPointer<*>?, AliasInterfaceGuid: CPointer<*>?, pszAliasDeviceInterface: CPointer<*>?, pulLength: CPointer<*>?, ulFlags: UInt, hMachine: Long): UInt = proc(procs, 432, "CFGMGR32.dll", "CM_Get_Device_Interface_Alias_ExA").toCPointer<CFunction<(Long, Long, Long, Long, Int, Long) -> Int>>()!!(address(pszDeviceInterface), address(AliasInterfaceGuid), address(pszAliasDeviceInterface), address(pulLength), ulFlags.toInt(), hMachine).toUInt()

fun CM_Get_Device_Interface_Alias_ExA(pszDeviceInterface: CValuesRef<*>?, AliasInterfaceGuid: CValuesRef<*>?, pszAliasDeviceInterface: CValuesRef<*>?, pulLength: CValuesRef<*>?, ulFlags: UInt, hMachine: Long): UInt = memScoped { CM_Get_Device_Interface_Alias_ExA(pszDeviceInterface?.getPointer(this), AliasInterfaceGuid?.getPointer(this), pszAliasDeviceInterface?.getPointer(this), pulLength?.getPointer(this), ulFlags, hMachine) }

fun CM_Get_Device_Interface_Alias_ExW(pszDeviceInterface: CPointer<*>?, AliasInterfaceGuid: CPointer<*>?, pszAliasDeviceInterface: CPointer<*>?, pulLength: CPointer<*>?, ulFlags: UInt, hMachine: Long): UInt = proc(procs, 433, "CFGMGR32.dll", "CM_Get_Device_Interface_Alias_ExW").toCPointer<CFunction<(Long, Long, Long, Long, Int, Long) -> Int>>()!!(address(pszDeviceInterface), address(AliasInterfaceGuid), address(pszAliasDeviceInterface), address(pulLength), ulFlags.toInt(), hMachine).toUInt()

fun CM_Get_Device_Interface_Alias_ExW(pszDeviceInterface: CValuesRef<*>?, AliasInterfaceGuid: CValuesRef<*>?, pszAliasDeviceInterface: CValuesRef<*>?, pulLength: CValuesRef<*>?, ulFlags: UInt, hMachine: Long): UInt = memScoped { CM_Get_Device_Interface_Alias_ExW(pszDeviceInterface?.getPointer(this), AliasInterfaceGuid?.getPointer(this), pszAliasDeviceInterface?.getPointer(this), pulLength?.getPointer(this), ulFlags, hMachine) }

fun CM_Get_Device_Interface_ListA(InterfaceClassGuid: CPointer<*>?, pDeviceID: CPointer<*>?, Buffer: CPointer<*>?, BufferLen: UInt, ulFlags: UInt): UInt = proc(procs, 434, "CFGMGR32.dll", "CM_Get_Device_Interface_ListA").toCPointer<CFunction<(Long, Long, Long, Int, Int) -> Int>>()!!(address(InterfaceClassGuid), address(pDeviceID), address(Buffer), BufferLen.toInt(), ulFlags.toInt()).toUInt()

fun CM_Get_Device_Interface_ListA(InterfaceClassGuid: CValuesRef<*>?, pDeviceID: CValuesRef<*>?, Buffer: CValuesRef<*>?, BufferLen: UInt, ulFlags: UInt): UInt = memScoped { CM_Get_Device_Interface_ListA(InterfaceClassGuid?.getPointer(this), pDeviceID?.getPointer(this), Buffer?.getPointer(this), BufferLen, ulFlags) }

fun CM_Get_Device_Interface_ListW(InterfaceClassGuid: CPointer<*>?, pDeviceID: CPointer<*>?, Buffer: CPointer<*>?, BufferLen: UInt, ulFlags: UInt): UInt = proc(procs, 435, "CFGMGR32.dll", "CM_Get_Device_Interface_ListW").toCPointer<CFunction<(Long, Long, Long, Int, Int) -> Int>>()!!(address(InterfaceClassGuid), address(pDeviceID), address(Buffer), BufferLen.toInt(), ulFlags.toInt()).toUInt()

fun CM_Get_Device_Interface_ListW(InterfaceClassGuid: CValuesRef<*>?, pDeviceID: CValuesRef<*>?, Buffer: CValuesRef<*>?, BufferLen: UInt, ulFlags: UInt): UInt = memScoped { CM_Get_Device_Interface_ListW(InterfaceClassGuid?.getPointer(this), pDeviceID?.getPointer(this), Buffer?.getPointer(this), BufferLen, ulFlags) }

fun CM_Get_Device_Interface_List_ExA(InterfaceClassGuid: CPointer<*>?, pDeviceID: CPointer<*>?, Buffer: CPointer<*>?, BufferLen: UInt, ulFlags: UInt, hMachine: Long): UInt = proc(procs, 436, "CFGMGR32.dll", "CM_Get_Device_Interface_List_ExA").toCPointer<CFunction<(Long, Long, Long, Int, Int, Long) -> Int>>()!!(address(InterfaceClassGuid), address(pDeviceID), address(Buffer), BufferLen.toInt(), ulFlags.toInt(), hMachine).toUInt()

fun CM_Get_Device_Interface_List_ExA(InterfaceClassGuid: CValuesRef<*>?, pDeviceID: CValuesRef<*>?, Buffer: CValuesRef<*>?, BufferLen: UInt, ulFlags: UInt, hMachine: Long): UInt = memScoped { CM_Get_Device_Interface_List_ExA(InterfaceClassGuid?.getPointer(this), pDeviceID?.getPointer(this), Buffer?.getPointer(this), BufferLen, ulFlags, hMachine) }

fun CM_Get_Device_Interface_List_ExW(InterfaceClassGuid: CPointer<*>?, pDeviceID: CPointer<*>?, Buffer: CPointer<*>?, BufferLen: UInt, ulFlags: UInt, hMachine: Long): UInt = proc(procs, 437, "CFGMGR32.dll", "CM_Get_Device_Interface_List_ExW").toCPointer<CFunction<(Long, Long, Long, Int, Int, Long) -> Int>>()!!(address(InterfaceClassGuid), address(pDeviceID), address(Buffer), BufferLen.toInt(), ulFlags.toInt(), hMachine).toUInt()

fun CM_Get_Device_Interface_List_ExW(InterfaceClassGuid: CValuesRef<*>?, pDeviceID: CValuesRef<*>?, Buffer: CValuesRef<*>?, BufferLen: UInt, ulFlags: UInt, hMachine: Long): UInt = memScoped { CM_Get_Device_Interface_List_ExW(InterfaceClassGuid?.getPointer(this), pDeviceID?.getPointer(this), Buffer?.getPointer(this), BufferLen, ulFlags, hMachine) }

fun CM_Get_Device_Interface_List_SizeA(pulLen: CPointer<*>?, InterfaceClassGuid: CPointer<*>?, pDeviceID: CPointer<*>?, ulFlags: UInt): UInt = proc(procs, 438, "CFGMGR32.dll", "CM_Get_Device_Interface_List_SizeA").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(pulLen), address(InterfaceClassGuid), address(pDeviceID), ulFlags.toInt()).toUInt()

fun CM_Get_Device_Interface_List_SizeA(pulLen: CValuesRef<*>?, InterfaceClassGuid: CValuesRef<*>?, pDeviceID: CValuesRef<*>?, ulFlags: UInt): UInt = memScoped { CM_Get_Device_Interface_List_SizeA(pulLen?.getPointer(this), InterfaceClassGuid?.getPointer(this), pDeviceID?.getPointer(this), ulFlags) }

fun CM_Get_Device_Interface_List_SizeW(pulLen: CPointer<*>?, InterfaceClassGuid: CPointer<*>?, pDeviceID: CPointer<*>?, ulFlags: UInt): UInt = proc(procs, 439, "CFGMGR32.dll", "CM_Get_Device_Interface_List_SizeW").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(pulLen), address(InterfaceClassGuid), address(pDeviceID), ulFlags.toInt()).toUInt()

fun CM_Get_Device_Interface_List_SizeW(pulLen: CValuesRef<*>?, InterfaceClassGuid: CValuesRef<*>?, pDeviceID: CValuesRef<*>?, ulFlags: UInt): UInt = memScoped { CM_Get_Device_Interface_List_SizeW(pulLen?.getPointer(this), InterfaceClassGuid?.getPointer(this), pDeviceID?.getPointer(this), ulFlags) }

fun CM_Get_Device_Interface_List_Size_ExA(pulLen: CPointer<*>?, InterfaceClassGuid: CPointer<*>?, pDeviceID: CPointer<*>?, ulFlags: UInt, hMachine: Long): UInt = proc(procs, 440, "CFGMGR32.dll", "CM_Get_Device_Interface_List_Size_ExA").toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(pulLen), address(InterfaceClassGuid), address(pDeviceID), ulFlags.toInt(), hMachine).toUInt()

fun CM_Get_Device_Interface_List_Size_ExA(pulLen: CValuesRef<*>?, InterfaceClassGuid: CValuesRef<*>?, pDeviceID: CValuesRef<*>?, ulFlags: UInt, hMachine: Long): UInt = memScoped { CM_Get_Device_Interface_List_Size_ExA(pulLen?.getPointer(this), InterfaceClassGuid?.getPointer(this), pDeviceID?.getPointer(this), ulFlags, hMachine) }

fun CM_Get_Device_Interface_List_Size_ExW(pulLen: CPointer<*>?, InterfaceClassGuid: CPointer<*>?, pDeviceID: CPointer<*>?, ulFlags: UInt, hMachine: Long): UInt = proc(procs, 441, "CFGMGR32.dll", "CM_Get_Device_Interface_List_Size_ExW").toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(pulLen), address(InterfaceClassGuid), address(pDeviceID), ulFlags.toInt(), hMachine).toUInt()

fun CM_Get_Device_Interface_List_Size_ExW(pulLen: CValuesRef<*>?, InterfaceClassGuid: CValuesRef<*>?, pDeviceID: CValuesRef<*>?, ulFlags: UInt, hMachine: Long): UInt = memScoped { CM_Get_Device_Interface_List_Size_ExW(pulLen?.getPointer(this), InterfaceClassGuid?.getPointer(this), pDeviceID?.getPointer(this), ulFlags, hMachine) }

fun CM_Get_Device_Interface_PropertyW(pszDeviceInterface: CPointer<*>?, PropertyKey: CPointer<*>?, PropertyType: CPointer<*>?, PropertyBuffer: CPointer<*>?, PropertyBufferSize: CPointer<*>?, ulFlags: UInt): UInt = proc(procs, 442, "CFGMGR32.dll", "CM_Get_Device_Interface_PropertyW").toCPointer<CFunction<(Long, Long, Long, Long, Long, Int) -> Int>>()!!(address(pszDeviceInterface), address(PropertyKey), address(PropertyType), address(PropertyBuffer), address(PropertyBufferSize), ulFlags.toInt()).toUInt()

fun CM_Get_Device_Interface_PropertyW(pszDeviceInterface: CValuesRef<*>?, PropertyKey: CValuesRef<*>?, PropertyType: CValuesRef<*>?, PropertyBuffer: CValuesRef<*>?, PropertyBufferSize: CValuesRef<*>?, ulFlags: UInt): UInt = memScoped { CM_Get_Device_Interface_PropertyW(pszDeviceInterface?.getPointer(this), PropertyKey?.getPointer(this), PropertyType?.getPointer(this), PropertyBuffer?.getPointer(this), PropertyBufferSize?.getPointer(this), ulFlags) }

fun CM_Get_Device_Interface_Property_ExW(pszDeviceInterface: CPointer<*>?, PropertyKey: CPointer<*>?, PropertyType: CPointer<*>?, PropertyBuffer: CPointer<*>?, PropertyBufferSize: CPointer<*>?, ulFlags: UInt, hMachine: Long): UInt = proc(procs, 443, "CFGMGR32.dll", "CM_Get_Device_Interface_Property_ExW").toCPointer<CFunction<(Long, Long, Long, Long, Long, Int, Long) -> Int>>()!!(address(pszDeviceInterface), address(PropertyKey), address(PropertyType), address(PropertyBuffer), address(PropertyBufferSize), ulFlags.toInt(), hMachine).toUInt()

fun CM_Get_Device_Interface_Property_ExW(pszDeviceInterface: CValuesRef<*>?, PropertyKey: CValuesRef<*>?, PropertyType: CValuesRef<*>?, PropertyBuffer: CValuesRef<*>?, PropertyBufferSize: CValuesRef<*>?, ulFlags: UInt, hMachine: Long): UInt = memScoped { CM_Get_Device_Interface_Property_ExW(pszDeviceInterface?.getPointer(this), PropertyKey?.getPointer(this), PropertyType?.getPointer(this), PropertyBuffer?.getPointer(this), PropertyBufferSize?.getPointer(this), ulFlags, hMachine) }

fun CM_Get_Device_Interface_Property_KeysW(pszDeviceInterface: CPointer<*>?, PropertyKeyArray: CPointer<*>?, PropertyKeyCount: CPointer<*>?, ulFlags: UInt): UInt = proc(procs, 444, "CFGMGR32.dll", "CM_Get_Device_Interface_Property_KeysW").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(pszDeviceInterface), address(PropertyKeyArray), address(PropertyKeyCount), ulFlags.toInt()).toUInt()

fun CM_Get_Device_Interface_Property_KeysW(pszDeviceInterface: CValuesRef<*>?, PropertyKeyArray: CValuesRef<*>?, PropertyKeyCount: CValuesRef<*>?, ulFlags: UInt): UInt = memScoped { CM_Get_Device_Interface_Property_KeysW(pszDeviceInterface?.getPointer(this), PropertyKeyArray?.getPointer(this), PropertyKeyCount?.getPointer(this), ulFlags) }

fun CM_Get_Device_Interface_Property_Keys_ExW(pszDeviceInterface: CPointer<*>?, PropertyKeyArray: CPointer<*>?, PropertyKeyCount: CPointer<*>?, ulFlags: UInt, hMachine: Long): UInt = proc(procs, 445, "CFGMGR32.dll", "CM_Get_Device_Interface_Property_Keys_ExW").toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(pszDeviceInterface), address(PropertyKeyArray), address(PropertyKeyCount), ulFlags.toInt(), hMachine).toUInt()

fun CM_Get_Device_Interface_Property_Keys_ExW(pszDeviceInterface: CValuesRef<*>?, PropertyKeyArray: CValuesRef<*>?, PropertyKeyCount: CValuesRef<*>?, ulFlags: UInt, hMachine: Long): UInt = memScoped { CM_Get_Device_Interface_Property_Keys_ExW(pszDeviceInterface?.getPointer(this), PropertyKeyArray?.getPointer(this), PropertyKeyCount?.getPointer(this), ulFlags, hMachine) }

fun CM_Get_Log_Conf_Priority(lcLogConf: ULong, pPriority: CPointer<*>?, ulFlags: UInt): UInt = proc(procs, 446, "CFGMGR32.dll", "CM_Get_Log_Conf_Priority").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(lcLogConf.toLong(), address(pPriority), ulFlags.toInt()).toUInt()

fun CM_Get_Log_Conf_Priority(lcLogConf: ULong, pPriority: CValuesRef<*>?, ulFlags: UInt): UInt = memScoped { CM_Get_Log_Conf_Priority(lcLogConf, pPriority?.getPointer(this), ulFlags) }

fun CM_Get_Log_Conf_Priority_Ex(lcLogConf: ULong, pPriority: CPointer<*>?, ulFlags: UInt, hMachine: Long): UInt = proc(procs, 447, "CFGMGR32.dll", "CM_Get_Log_Conf_Priority_Ex").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(lcLogConf.toLong(), address(pPriority), ulFlags.toInt(), hMachine).toUInt()

fun CM_Get_Log_Conf_Priority_Ex(lcLogConf: ULong, pPriority: CValuesRef<*>?, ulFlags: UInt, hMachine: Long): UInt = memScoped { CM_Get_Log_Conf_Priority_Ex(lcLogConf, pPriority?.getPointer(this), ulFlags, hMachine) }

fun CM_Get_Next_Log_Conf(plcLogConf: CPointer<*>?, lcLogConf: ULong, ulFlags: UInt): UInt = proc(procs, 448, "CFGMGR32.dll", "CM_Get_Next_Log_Conf").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(plcLogConf), lcLogConf.toLong(), ulFlags.toInt()).toUInt()

fun CM_Get_Next_Log_Conf(plcLogConf: CValuesRef<*>?, lcLogConf: ULong, ulFlags: UInt): UInt = memScoped { CM_Get_Next_Log_Conf(plcLogConf?.getPointer(this), lcLogConf, ulFlags) }

fun CM_Get_Next_Log_Conf_Ex(plcLogConf: CPointer<*>?, lcLogConf: ULong, ulFlags: UInt, hMachine: Long): UInt = proc(procs, 449, "CFGMGR32.dll", "CM_Get_Next_Log_Conf_Ex").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(plcLogConf), lcLogConf.toLong(), ulFlags.toInt(), hMachine).toUInt()

fun CM_Get_Next_Log_Conf_Ex(plcLogConf: CValuesRef<*>?, lcLogConf: ULong, ulFlags: UInt, hMachine: Long): UInt = memScoped { CM_Get_Next_Log_Conf_Ex(plcLogConf?.getPointer(this), lcLogConf, ulFlags, hMachine) }

fun CM_Get_Parent(pdnDevInst: CPointer<*>?, dnDevInst: UInt, ulFlags: UInt): UInt = proc(procs, 450, "CFGMGR32.dll", "CM_Get_Parent").toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(pdnDevInst), dnDevInst.toInt(), ulFlags.toInt()).toUInt()

fun CM_Get_Parent(pdnDevInst: CValuesRef<*>?, dnDevInst: UInt, ulFlags: UInt): UInt = memScoped { CM_Get_Parent(pdnDevInst?.getPointer(this), dnDevInst, ulFlags) }

fun CM_Get_Parent_Ex(pdnDevInst: CPointer<*>?, dnDevInst: UInt, ulFlags: UInt, hMachine: Long): UInt = proc(procs, 451, "CFGMGR32.dll", "CM_Get_Parent_Ex").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(pdnDevInst), dnDevInst.toInt(), ulFlags.toInt(), hMachine).toUInt()

fun CM_Get_Parent_Ex(pdnDevInst: CValuesRef<*>?, dnDevInst: UInt, ulFlags: UInt, hMachine: Long): UInt = memScoped { CM_Get_Parent_Ex(pdnDevInst?.getPointer(this), dnDevInst, ulFlags, hMachine) }

fun CM_Get_Res_Des_Data(rdResDes: ULong, Buffer: CPointer<*>?, BufferLen: UInt, ulFlags: UInt): UInt = proc(procs, 452, "CFGMGR32.dll", "CM_Get_Res_Des_Data").toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(rdResDes.toLong(), address(Buffer), BufferLen.toInt(), ulFlags.toInt()).toUInt()

fun CM_Get_Res_Des_Data(rdResDes: ULong, Buffer: CValuesRef<*>?, BufferLen: UInt, ulFlags: UInt): UInt = memScoped { CM_Get_Res_Des_Data(rdResDes, Buffer?.getPointer(this), BufferLen, ulFlags) }

fun CM_Get_Res_Des_Data_Ex(rdResDes: ULong, Buffer: CPointer<*>?, BufferLen: UInt, ulFlags: UInt, hMachine: Long): UInt = proc(procs, 453, "CFGMGR32.dll", "CM_Get_Res_Des_Data_Ex").toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(rdResDes.toLong(), address(Buffer), BufferLen.toInt(), ulFlags.toInt(), hMachine).toUInt()

fun CM_Get_Res_Des_Data_Ex(rdResDes: ULong, Buffer: CValuesRef<*>?, BufferLen: UInt, ulFlags: UInt, hMachine: Long): UInt = memScoped { CM_Get_Res_Des_Data_Ex(rdResDes, Buffer?.getPointer(this), BufferLen, ulFlags, hMachine) }

fun CM_Get_Res_Des_Data_Size(pulSize: CPointer<*>?, rdResDes: ULong, ulFlags: UInt): UInt = proc(procs, 454, "CFGMGR32.dll", "CM_Get_Res_Des_Data_Size").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(pulSize), rdResDes.toLong(), ulFlags.toInt()).toUInt()

fun CM_Get_Res_Des_Data_Size(pulSize: CValuesRef<*>?, rdResDes: ULong, ulFlags: UInt): UInt = memScoped { CM_Get_Res_Des_Data_Size(pulSize?.getPointer(this), rdResDes, ulFlags) }

fun CM_Get_Res_Des_Data_Size_Ex(pulSize: CPointer<*>?, rdResDes: ULong, ulFlags: UInt, hMachine: Long): UInt = proc(procs, 455, "CFGMGR32.dll", "CM_Get_Res_Des_Data_Size_Ex").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(pulSize), rdResDes.toLong(), ulFlags.toInt(), hMachine).toUInt()

fun CM_Get_Res_Des_Data_Size_Ex(pulSize: CValuesRef<*>?, rdResDes: ULong, ulFlags: UInt, hMachine: Long): UInt = memScoped { CM_Get_Res_Des_Data_Size_Ex(pulSize?.getPointer(this), rdResDes, ulFlags, hMachine) }

fun CM_Get_Sibling(pdnDevInst: CPointer<*>?, dnDevInst: UInt, ulFlags: UInt): UInt = proc(procs, 456, "CFGMGR32.dll", "CM_Get_Sibling").toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(pdnDevInst), dnDevInst.toInt(), ulFlags.toInt()).toUInt()

fun CM_Get_Sibling(pdnDevInst: CValuesRef<*>?, dnDevInst: UInt, ulFlags: UInt): UInt = memScoped { CM_Get_Sibling(pdnDevInst?.getPointer(this), dnDevInst, ulFlags) }

fun CM_Get_Sibling_Ex(pdnDevInst: CPointer<*>?, dnDevInst: UInt, ulFlags: UInt, hMachine: Long): UInt = proc(procs, 457, "CFGMGR32.dll", "CM_Get_Sibling_Ex").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(pdnDevInst), dnDevInst.toInt(), ulFlags.toInt(), hMachine).toUInt()

fun CM_Get_Sibling_Ex(pdnDevInst: CValuesRef<*>?, dnDevInst: UInt, ulFlags: UInt, hMachine: Long): UInt = memScoped { CM_Get_Sibling_Ex(pdnDevInst?.getPointer(this), dnDevInst, ulFlags, hMachine) }

fun CM_Get_Version(): UShort = proc(procs, 458, "CFGMGR32.dll", "CM_Get_Version").toCPointer<CFunction<() -> Int>>()!!().toUShort()

fun CM_Get_Version_Ex(hMachine: Long): UShort = proc(procs, 459, "CFGMGR32.dll", "CM_Get_Version_Ex").toCPointer<CFunction<(Long) -> Int>>()!!(hMachine).toUShort()

fun CM_Is_Version_Available(wVersion: UShort): Int = proc(procs, 460, "CFGMGR32.dll", "CM_Is_Version_Available").toCPointer<CFunction<(Int) -> Int>>()!!(wVersion.toInt())

fun CM_Is_Version_Available_Ex(wVersion: UShort, hMachine: Long): Int = proc(procs, 461, "CFGMGR32.dll", "CM_Is_Version_Available_Ex").toCPointer<CFunction<(Int, Long) -> Int>>()!!(wVersion.toInt(), hMachine)

fun CM_Intersect_Range_List(rlhOld1: ULong, rlhOld2: ULong, rlhNew: ULong, ulFlags: UInt): UInt = proc(procs, 462, "CFGMGR32.dll", "CM_Intersect_Range_List").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(rlhOld1.toLong(), rlhOld2.toLong(), rlhNew.toLong(), ulFlags.toInt()).toUInt()

fun CM_Invert_Range_List(rlhOld: ULong, rlhNew: ULong, ullMaxValue: ULong, ulFlags: UInt): UInt = proc(procs, 463, "CFGMGR32.dll", "CM_Invert_Range_List").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(rlhOld.toLong(), rlhNew.toLong(), ullMaxValue.toLong(), ulFlags.toInt()).toUInt()

fun CM_Locate_DevNodeA(pdnDevInst: CPointer<*>?, pDeviceID: CPointer<*>?, ulFlags: UInt): UInt = proc(procs, 464, "CFGMGR32.dll", "CM_Locate_DevNodeA").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(pdnDevInst), address(pDeviceID), ulFlags.toInt()).toUInt()

fun CM_Locate_DevNodeA(pdnDevInst: CValuesRef<*>?, pDeviceID: CValuesRef<*>?, ulFlags: UInt): UInt = memScoped { CM_Locate_DevNodeA(pdnDevInst?.getPointer(this), pDeviceID?.getPointer(this), ulFlags) }

fun CM_Locate_DevNodeW(pdnDevInst: CPointer<*>?, pDeviceID: CPointer<*>?, ulFlags: UInt): UInt = proc(procs, 465, "CFGMGR32.dll", "CM_Locate_DevNodeW").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(pdnDevInst), address(pDeviceID), ulFlags.toInt()).toUInt()

fun CM_Locate_DevNodeW(pdnDevInst: CValuesRef<*>?, pDeviceID: CValuesRef<*>?, ulFlags: UInt): UInt = memScoped { CM_Locate_DevNodeW(pdnDevInst?.getPointer(this), pDeviceID?.getPointer(this), ulFlags) }

fun CM_Locate_DevNode_ExA(pdnDevInst: CPointer<*>?, pDeviceID: CPointer<*>?, ulFlags: UInt, hMachine: Long): UInt = proc(procs, 466, "CFGMGR32.dll", "CM_Locate_DevNode_ExA").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(pdnDevInst), address(pDeviceID), ulFlags.toInt(), hMachine).toUInt()

fun CM_Locate_DevNode_ExA(pdnDevInst: CValuesRef<*>?, pDeviceID: CValuesRef<*>?, ulFlags: UInt, hMachine: Long): UInt = memScoped { CM_Locate_DevNode_ExA(pdnDevInst?.getPointer(this), pDeviceID?.getPointer(this), ulFlags, hMachine) }

fun CM_Locate_DevNode_ExW(pdnDevInst: CPointer<*>?, pDeviceID: CPointer<*>?, ulFlags: UInt, hMachine: Long): UInt = proc(procs, 467, "CFGMGR32.dll", "CM_Locate_DevNode_ExW").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(pdnDevInst), address(pDeviceID), ulFlags.toInt(), hMachine).toUInt()

fun CM_Locate_DevNode_ExW(pdnDevInst: CValuesRef<*>?, pDeviceID: CValuesRef<*>?, ulFlags: UInt, hMachine: Long): UInt = memScoped { CM_Locate_DevNode_ExW(pdnDevInst?.getPointer(this), pDeviceID?.getPointer(this), ulFlags, hMachine) }

fun CM_Merge_Range_List(rlhOld1: ULong, rlhOld2: ULong, rlhNew: ULong, ulFlags: UInt): UInt = proc(procs, 468, "CFGMGR32.dll", "CM_Merge_Range_List").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(rlhOld1.toLong(), rlhOld2.toLong(), rlhNew.toLong(), ulFlags.toInt()).toUInt()

fun CM_Modify_Res_Des(prdResDes: CPointer<*>?, rdResDes: ULong, ResourceID: UInt, ResourceData: CPointer<*>?, ResourceLen: UInt, ulFlags: UInt): UInt = proc(procs, 469, "CFGMGR32.dll", "CM_Modify_Res_Des").toCPointer<CFunction<(Long, Long, Int, Long, Int, Int) -> Int>>()!!(address(prdResDes), rdResDes.toLong(), ResourceID.toInt(), address(ResourceData), ResourceLen.toInt(), ulFlags.toInt()).toUInt()

fun CM_Modify_Res_Des(prdResDes: CValuesRef<*>?, rdResDes: ULong, ResourceID: UInt, ResourceData: CValuesRef<*>?, ResourceLen: UInt, ulFlags: UInt): UInt = memScoped { CM_Modify_Res_Des(prdResDes?.getPointer(this), rdResDes, ResourceID, ResourceData?.getPointer(this), ResourceLen, ulFlags) }

fun CM_Modify_Res_Des_Ex(prdResDes: CPointer<*>?, rdResDes: ULong, ResourceID: UInt, ResourceData: CPointer<*>?, ResourceLen: UInt, ulFlags: UInt, hMachine: Long): UInt = proc(procs, 470, "CFGMGR32.dll", "CM_Modify_Res_Des_Ex").toCPointer<CFunction<(Long, Long, Int, Long, Int, Int, Long) -> Int>>()!!(address(prdResDes), rdResDes.toLong(), ResourceID.toInt(), address(ResourceData), ResourceLen.toInt(), ulFlags.toInt(), hMachine).toUInt()

fun CM_Modify_Res_Des_Ex(prdResDes: CValuesRef<*>?, rdResDes: ULong, ResourceID: UInt, ResourceData: CValuesRef<*>?, ResourceLen: UInt, ulFlags: UInt, hMachine: Long): UInt = memScoped { CM_Modify_Res_Des_Ex(prdResDes?.getPointer(this), rdResDes, ResourceID, ResourceData?.getPointer(this), ResourceLen, ulFlags, hMachine) }

fun CM_Move_DevNode(dnFromDevInst: UInt, dnToDevInst: UInt, ulFlags: UInt): UInt = proc(procs, 471, "CFGMGR32.dll", "CM_Move_DevNode").toCPointer<CFunction<(Int, Int, Int) -> Int>>()!!(dnFromDevInst.toInt(), dnToDevInst.toInt(), ulFlags.toInt()).toUInt()

fun CM_Move_DevNode_Ex(dnFromDevInst: UInt, dnToDevInst: UInt, ulFlags: UInt, hMachine: Long): UInt = proc(procs, 472, "CFGMGR32.dll", "CM_Move_DevNode_Ex").toCPointer<CFunction<(Int, Int, Int, Long) -> Int>>()!!(dnFromDevInst.toInt(), dnToDevInst.toInt(), ulFlags.toInt(), hMachine).toUInt()

fun CM_Next_Range(preElement: CPointer<*>?, pullStart: CPointer<*>?, pullEnd: CPointer<*>?, ulFlags: UInt): UInt = proc(procs, 473, "CFGMGR32.dll", "CM_Next_Range").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(preElement), address(pullStart), address(pullEnd), ulFlags.toInt()).toUInt()

fun CM_Next_Range(preElement: CValuesRef<*>?, pullStart: CValuesRef<*>?, pullEnd: CValuesRef<*>?, ulFlags: UInt): UInt = memScoped { CM_Next_Range(preElement?.getPointer(this), pullStart?.getPointer(this), pullEnd?.getPointer(this), ulFlags) }

fun CM_Get_Next_Res_Des(prdResDes: CPointer<*>?, rdResDes: ULong, ForResource: UInt, pResourceID: CPointer<*>?, ulFlags: UInt): UInt = proc(procs, 474, "CFGMGR32.dll", "CM_Get_Next_Res_Des").toCPointer<CFunction<(Long, Long, Int, Long, Int) -> Int>>()!!(address(prdResDes), rdResDes.toLong(), ForResource.toInt(), address(pResourceID), ulFlags.toInt()).toUInt()

fun CM_Get_Next_Res_Des(prdResDes: CValuesRef<*>?, rdResDes: ULong, ForResource: UInt, pResourceID: CValuesRef<*>?, ulFlags: UInt): UInt = memScoped { CM_Get_Next_Res_Des(prdResDes?.getPointer(this), rdResDes, ForResource, pResourceID?.getPointer(this), ulFlags) }

fun CM_Get_Next_Res_Des_Ex(prdResDes: CPointer<*>?, rdResDes: ULong, ForResource: UInt, pResourceID: CPointer<*>?, ulFlags: UInt, hMachine: Long): UInt = proc(procs, 475, "CFGMGR32.dll", "CM_Get_Next_Res_Des_Ex").toCPointer<CFunction<(Long, Long, Int, Long, Int, Long) -> Int>>()!!(address(prdResDes), rdResDes.toLong(), ForResource.toInt(), address(pResourceID), ulFlags.toInt(), hMachine).toUInt()

fun CM_Get_Next_Res_Des_Ex(prdResDes: CValuesRef<*>?, rdResDes: ULong, ForResource: UInt, pResourceID: CValuesRef<*>?, ulFlags: UInt, hMachine: Long): UInt = memScoped { CM_Get_Next_Res_Des_Ex(prdResDes?.getPointer(this), rdResDes, ForResource, pResourceID?.getPointer(this), ulFlags, hMachine) }

fun CM_Open_Class_KeyA(ClassGuid: CPointer<*>?, pszClassName: CPointer<*>?, samDesired: UInt, Disposition: UInt, phkClass: CPointer<*>?, ulFlags: UInt): UInt = proc(procs, 476, "CFGMGR32.dll", "CM_Open_Class_KeyA").toCPointer<CFunction<(Long, Long, Int, Int, Long, Int) -> Int>>()!!(address(ClassGuid), address(pszClassName), samDesired.toInt(), Disposition.toInt(), address(phkClass), ulFlags.toInt()).toUInt()

fun CM_Open_Class_KeyA(ClassGuid: CValuesRef<*>?, pszClassName: CValuesRef<*>?, samDesired: UInt, Disposition: UInt, phkClass: CValuesRef<*>?, ulFlags: UInt): UInt = memScoped { CM_Open_Class_KeyA(ClassGuid?.getPointer(this), pszClassName?.getPointer(this), samDesired, Disposition, phkClass?.getPointer(this), ulFlags) }

fun CM_Open_Class_KeyW(ClassGuid: CPointer<*>?, pszClassName: CPointer<*>?, samDesired: UInt, Disposition: UInt, phkClass: CPointer<*>?, ulFlags: UInt): UInt = proc(procs, 477, "CFGMGR32.dll", "CM_Open_Class_KeyW").toCPointer<CFunction<(Long, Long, Int, Int, Long, Int) -> Int>>()!!(address(ClassGuid), address(pszClassName), samDesired.toInt(), Disposition.toInt(), address(phkClass), ulFlags.toInt()).toUInt()

fun CM_Open_Class_KeyW(ClassGuid: CValuesRef<*>?, pszClassName: CValuesRef<*>?, samDesired: UInt, Disposition: UInt, phkClass: CValuesRef<*>?, ulFlags: UInt): UInt = memScoped { CM_Open_Class_KeyW(ClassGuid?.getPointer(this), pszClassName?.getPointer(this), samDesired, Disposition, phkClass?.getPointer(this), ulFlags) }

fun CM_Open_Class_Key_ExA(ClassGuid: CPointer<*>?, pszClassName: CPointer<*>?, samDesired: UInt, Disposition: UInt, phkClass: CPointer<*>?, ulFlags: UInt, hMachine: Long): UInt = proc(procs, 478, "CFGMGR32.dll", "CM_Open_Class_Key_ExA").toCPointer<CFunction<(Long, Long, Int, Int, Long, Int, Long) -> Int>>()!!(address(ClassGuid), address(pszClassName), samDesired.toInt(), Disposition.toInt(), address(phkClass), ulFlags.toInt(), hMachine).toUInt()

fun CM_Open_Class_Key_ExA(ClassGuid: CValuesRef<*>?, pszClassName: CValuesRef<*>?, samDesired: UInt, Disposition: UInt, phkClass: CValuesRef<*>?, ulFlags: UInt, hMachine: Long): UInt = memScoped { CM_Open_Class_Key_ExA(ClassGuid?.getPointer(this), pszClassName?.getPointer(this), samDesired, Disposition, phkClass?.getPointer(this), ulFlags, hMachine) }

fun CM_Open_Class_Key_ExW(ClassGuid: CPointer<*>?, pszClassName: CPointer<*>?, samDesired: UInt, Disposition: UInt, phkClass: CPointer<*>?, ulFlags: UInt, hMachine: Long): UInt = proc(procs, 479, "CFGMGR32.dll", "CM_Open_Class_Key_ExW").toCPointer<CFunction<(Long, Long, Int, Int, Long, Int, Long) -> Int>>()!!(address(ClassGuid), address(pszClassName), samDesired.toInt(), Disposition.toInt(), address(phkClass), ulFlags.toInt(), hMachine).toUInt()

fun CM_Open_Class_Key_ExW(ClassGuid: CValuesRef<*>?, pszClassName: CValuesRef<*>?, samDesired: UInt, Disposition: UInt, phkClass: CValuesRef<*>?, ulFlags: UInt, hMachine: Long): UInt = memScoped { CM_Open_Class_Key_ExW(ClassGuid?.getPointer(this), pszClassName?.getPointer(this), samDesired, Disposition, phkClass?.getPointer(this), ulFlags, hMachine) }

fun CM_Open_DevNode_Key(dnDevNode: UInt, samDesired: UInt, ulHardwareProfile: UInt, Disposition: UInt, phkDevice: CPointer<*>?, ulFlags: UInt): UInt = proc(procs, 480, "CFGMGR32.dll", "CM_Open_DevNode_Key").toCPointer<CFunction<(Int, Int, Int, Int, Long, Int) -> Int>>()!!(dnDevNode.toInt(), samDesired.toInt(), ulHardwareProfile.toInt(), Disposition.toInt(), address(phkDevice), ulFlags.toInt()).toUInt()

fun CM_Open_DevNode_Key(dnDevNode: UInt, samDesired: UInt, ulHardwareProfile: UInt, Disposition: UInt, phkDevice: CValuesRef<*>?, ulFlags: UInt): UInt = memScoped { CM_Open_DevNode_Key(dnDevNode, samDesired, ulHardwareProfile, Disposition, phkDevice?.getPointer(this), ulFlags) }

fun CM_Open_DevNode_Key_Ex(dnDevNode: UInt, samDesired: UInt, ulHardwareProfile: UInt, Disposition: UInt, phkDevice: CPointer<*>?, ulFlags: UInt, hMachine: Long): UInt = proc(procs, 481, "CFGMGR32.dll", "CM_Open_DevNode_Key_Ex").toCPointer<CFunction<(Int, Int, Int, Int, Long, Int, Long) -> Int>>()!!(dnDevNode.toInt(), samDesired.toInt(), ulHardwareProfile.toInt(), Disposition.toInt(), address(phkDevice), ulFlags.toInt(), hMachine).toUInt()

fun CM_Open_DevNode_Key_Ex(dnDevNode: UInt, samDesired: UInt, ulHardwareProfile: UInt, Disposition: UInt, phkDevice: CValuesRef<*>?, ulFlags: UInt, hMachine: Long): UInt = memScoped { CM_Open_DevNode_Key_Ex(dnDevNode, samDesired, ulHardwareProfile, Disposition, phkDevice?.getPointer(this), ulFlags, hMachine) }

fun CM_Open_Device_Interface_KeyA(pszDeviceInterface: CPointer<*>?, samDesired: UInt, Disposition: UInt, phkDeviceInterface: CPointer<*>?, ulFlags: UInt): UInt = proc(procs, 482, "CFGMGR32.dll", "CM_Open_Device_Interface_KeyA").toCPointer<CFunction<(Long, Int, Int, Long, Int) -> Int>>()!!(address(pszDeviceInterface), samDesired.toInt(), Disposition.toInt(), address(phkDeviceInterface), ulFlags.toInt()).toUInt()

fun CM_Open_Device_Interface_KeyA(pszDeviceInterface: CValuesRef<*>?, samDesired: UInt, Disposition: UInt, phkDeviceInterface: CValuesRef<*>?, ulFlags: UInt): UInt = memScoped { CM_Open_Device_Interface_KeyA(pszDeviceInterface?.getPointer(this), samDesired, Disposition, phkDeviceInterface?.getPointer(this), ulFlags) }

fun CM_Open_Device_Interface_KeyW(pszDeviceInterface: CPointer<*>?, samDesired: UInt, Disposition: UInt, phkDeviceInterface: CPointer<*>?, ulFlags: UInt): UInt = proc(procs, 483, "CFGMGR32.dll", "CM_Open_Device_Interface_KeyW").toCPointer<CFunction<(Long, Int, Int, Long, Int) -> Int>>()!!(address(pszDeviceInterface), samDesired.toInt(), Disposition.toInt(), address(phkDeviceInterface), ulFlags.toInt()).toUInt()

fun CM_Open_Device_Interface_KeyW(pszDeviceInterface: CValuesRef<*>?, samDesired: UInt, Disposition: UInt, phkDeviceInterface: CValuesRef<*>?, ulFlags: UInt): UInt = memScoped { CM_Open_Device_Interface_KeyW(pszDeviceInterface?.getPointer(this), samDesired, Disposition, phkDeviceInterface?.getPointer(this), ulFlags) }

fun CM_Open_Device_Interface_Key_ExA(pszDeviceInterface: CPointer<*>?, samDesired: UInt, Disposition: UInt, phkDeviceInterface: CPointer<*>?, ulFlags: UInt, hMachine: Long): UInt = proc(procs, 484, "CFGMGR32.dll", "CM_Open_Device_Interface_Key_ExA").toCPointer<CFunction<(Long, Int, Int, Long, Int, Long) -> Int>>()!!(address(pszDeviceInterface), samDesired.toInt(), Disposition.toInt(), address(phkDeviceInterface), ulFlags.toInt(), hMachine).toUInt()

fun CM_Open_Device_Interface_Key_ExA(pszDeviceInterface: CValuesRef<*>?, samDesired: UInt, Disposition: UInt, phkDeviceInterface: CValuesRef<*>?, ulFlags: UInt, hMachine: Long): UInt = memScoped { CM_Open_Device_Interface_Key_ExA(pszDeviceInterface?.getPointer(this), samDesired, Disposition, phkDeviceInterface?.getPointer(this), ulFlags, hMachine) }

fun CM_Open_Device_Interface_Key_ExW(pszDeviceInterface: CPointer<*>?, samDesired: UInt, Disposition: UInt, phkDeviceInterface: CPointer<*>?, ulFlags: UInt, hMachine: Long): UInt = proc(procs, 485, "CFGMGR32.dll", "CM_Open_Device_Interface_Key_ExW").toCPointer<CFunction<(Long, Int, Int, Long, Int, Long) -> Int>>()!!(address(pszDeviceInterface), samDesired.toInt(), Disposition.toInt(), address(phkDeviceInterface), ulFlags.toInt(), hMachine).toUInt()

fun CM_Open_Device_Interface_Key_ExW(pszDeviceInterface: CValuesRef<*>?, samDesired: UInt, Disposition: UInt, phkDeviceInterface: CValuesRef<*>?, ulFlags: UInt, hMachine: Long): UInt = memScoped { CM_Open_Device_Interface_Key_ExW(pszDeviceInterface?.getPointer(this), samDesired, Disposition, phkDeviceInterface?.getPointer(this), ulFlags, hMachine) }

fun CM_Delete_Device_Interface_KeyA(pszDeviceInterface: CPointer<*>?, ulFlags: UInt): UInt = proc(procs, 486, "CFGMGR32.dll", "CM_Delete_Device_Interface_KeyA").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(pszDeviceInterface), ulFlags.toInt()).toUInt()

fun CM_Delete_Device_Interface_KeyA(pszDeviceInterface: CValuesRef<*>?, ulFlags: UInt): UInt = memScoped { CM_Delete_Device_Interface_KeyA(pszDeviceInterface?.getPointer(this), ulFlags) }

fun CM_Delete_Device_Interface_KeyW(pszDeviceInterface: CPointer<*>?, ulFlags: UInt): UInt = proc(procs, 487, "CFGMGR32.dll", "CM_Delete_Device_Interface_KeyW").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(pszDeviceInterface), ulFlags.toInt()).toUInt()

fun CM_Delete_Device_Interface_KeyW(pszDeviceInterface: CValuesRef<*>?, ulFlags: UInt): UInt = memScoped { CM_Delete_Device_Interface_KeyW(pszDeviceInterface?.getPointer(this), ulFlags) }

fun CM_Delete_Device_Interface_Key_ExA(pszDeviceInterface: CPointer<*>?, ulFlags: UInt, hMachine: Long): UInt = proc(procs, 488, "CFGMGR32.dll", "CM_Delete_Device_Interface_Key_ExA").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(pszDeviceInterface), ulFlags.toInt(), hMachine).toUInt()

fun CM_Delete_Device_Interface_Key_ExA(pszDeviceInterface: CValuesRef<*>?, ulFlags: UInt, hMachine: Long): UInt = memScoped { CM_Delete_Device_Interface_Key_ExA(pszDeviceInterface?.getPointer(this), ulFlags, hMachine) }

fun CM_Delete_Device_Interface_Key_ExW(pszDeviceInterface: CPointer<*>?, ulFlags: UInt, hMachine: Long): UInt = proc(procs, 489, "CFGMGR32.dll", "CM_Delete_Device_Interface_Key_ExW").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(pszDeviceInterface), ulFlags.toInt(), hMachine).toUInt()

fun CM_Delete_Device_Interface_Key_ExW(pszDeviceInterface: CValuesRef<*>?, ulFlags: UInt, hMachine: Long): UInt = memScoped { CM_Delete_Device_Interface_Key_ExW(pszDeviceInterface?.getPointer(this), ulFlags, hMachine) }

fun CM_Query_Arbitrator_Free_Data(pData: CPointer<*>?, DataLen: UInt, dnDevInst: UInt, ResourceID: UInt, ulFlags: UInt): UInt = proc(procs, 490, "CFGMGR32.dll", "CM_Query_Arbitrator_Free_Data").toCPointer<CFunction<(Long, Int, Int, Int, Int) -> Int>>()!!(address(pData), DataLen.toInt(), dnDevInst.toInt(), ResourceID.toInt(), ulFlags.toInt()).toUInt()

fun CM_Query_Arbitrator_Free_Data(pData: CValuesRef<*>?, DataLen: UInt, dnDevInst: UInt, ResourceID: UInt, ulFlags: UInt): UInt = memScoped { CM_Query_Arbitrator_Free_Data(pData?.getPointer(this), DataLen, dnDevInst, ResourceID, ulFlags) }

fun CM_Query_Arbitrator_Free_Data_Ex(pData: CPointer<*>?, DataLen: UInt, dnDevInst: UInt, ResourceID: UInt, ulFlags: UInt, hMachine: Long): UInt = proc(procs, 491, "CFGMGR32.dll", "CM_Query_Arbitrator_Free_Data_Ex").toCPointer<CFunction<(Long, Int, Int, Int, Int, Long) -> Int>>()!!(address(pData), DataLen.toInt(), dnDevInst.toInt(), ResourceID.toInt(), ulFlags.toInt(), hMachine).toUInt()

fun CM_Query_Arbitrator_Free_Data_Ex(pData: CValuesRef<*>?, DataLen: UInt, dnDevInst: UInt, ResourceID: UInt, ulFlags: UInt, hMachine: Long): UInt = memScoped { CM_Query_Arbitrator_Free_Data_Ex(pData?.getPointer(this), DataLen, dnDevInst, ResourceID, ulFlags, hMachine) }

fun CM_Query_Arbitrator_Free_Size(pulSize: CPointer<*>?, dnDevInst: UInt, ResourceID: UInt, ulFlags: UInt): UInt = proc(procs, 492, "CFGMGR32.dll", "CM_Query_Arbitrator_Free_Size").toCPointer<CFunction<(Long, Int, Int, Int) -> Int>>()!!(address(pulSize), dnDevInst.toInt(), ResourceID.toInt(), ulFlags.toInt()).toUInt()

fun CM_Query_Arbitrator_Free_Size(pulSize: CValuesRef<*>?, dnDevInst: UInt, ResourceID: UInt, ulFlags: UInt): UInt = memScoped { CM_Query_Arbitrator_Free_Size(pulSize?.getPointer(this), dnDevInst, ResourceID, ulFlags) }

fun CM_Query_Arbitrator_Free_Size_Ex(pulSize: CPointer<*>?, dnDevInst: UInt, ResourceID: UInt, ulFlags: UInt, hMachine: Long): UInt = proc(procs, 493, "CFGMGR32.dll", "CM_Query_Arbitrator_Free_Size_Ex").toCPointer<CFunction<(Long, Int, Int, Int, Long) -> Int>>()!!(address(pulSize), dnDevInst.toInt(), ResourceID.toInt(), ulFlags.toInt(), hMachine).toUInt()

fun CM_Query_Arbitrator_Free_Size_Ex(pulSize: CValuesRef<*>?, dnDevInst: UInt, ResourceID: UInt, ulFlags: UInt, hMachine: Long): UInt = memScoped { CM_Query_Arbitrator_Free_Size_Ex(pulSize?.getPointer(this), dnDevInst, ResourceID, ulFlags, hMachine) }

fun CM_Query_Remove_SubTree(dnAncestor: UInt, ulFlags: UInt): UInt = proc(procs, 494, "CFGMGR32.dll", "CM_Query_Remove_SubTree").toCPointer<CFunction<(Int, Int) -> Int>>()!!(dnAncestor.toInt(), ulFlags.toInt()).toUInt()

fun CM_Query_Remove_SubTree_Ex(dnAncestor: UInt, ulFlags: UInt, hMachine: Long): UInt = proc(procs, 495, "CFGMGR32.dll", "CM_Query_Remove_SubTree_Ex").toCPointer<CFunction<(Int, Int, Long) -> Int>>()!!(dnAncestor.toInt(), ulFlags.toInt(), hMachine).toUInt()

fun CM_Query_And_Remove_SubTreeA(dnAncestor: UInt, pVetoType: CPointer<*>?, pszVetoName: CPointer<*>?, ulNameLength: UInt, ulFlags: UInt): UInt = proc(procs, 496, "CFGMGR32.dll", "CM_Query_And_Remove_SubTreeA").toCPointer<CFunction<(Int, Long, Long, Int, Int) -> Int>>()!!(dnAncestor.toInt(), address(pVetoType), address(pszVetoName), ulNameLength.toInt(), ulFlags.toInt()).toUInt()

fun CM_Query_And_Remove_SubTreeA(dnAncestor: UInt, pVetoType: CValuesRef<*>?, pszVetoName: CValuesRef<*>?, ulNameLength: UInt, ulFlags: UInt): UInt = memScoped { CM_Query_And_Remove_SubTreeA(dnAncestor, pVetoType?.getPointer(this), pszVetoName?.getPointer(this), ulNameLength, ulFlags) }

fun CM_Query_And_Remove_SubTreeW(dnAncestor: UInt, pVetoType: CPointer<*>?, pszVetoName: CPointer<*>?, ulNameLength: UInt, ulFlags: UInt): UInt = proc(procs, 497, "CFGMGR32.dll", "CM_Query_And_Remove_SubTreeW").toCPointer<CFunction<(Int, Long, Long, Int, Int) -> Int>>()!!(dnAncestor.toInt(), address(pVetoType), address(pszVetoName), ulNameLength.toInt(), ulFlags.toInt()).toUInt()

fun CM_Query_And_Remove_SubTreeW(dnAncestor: UInt, pVetoType: CValuesRef<*>?, pszVetoName: CValuesRef<*>?, ulNameLength: UInt, ulFlags: UInt): UInt = memScoped { CM_Query_And_Remove_SubTreeW(dnAncestor, pVetoType?.getPointer(this), pszVetoName?.getPointer(this), ulNameLength, ulFlags) }

fun CM_Query_And_Remove_SubTree_ExA(dnAncestor: UInt, pVetoType: CPointer<*>?, pszVetoName: CPointer<*>?, ulNameLength: UInt, ulFlags: UInt, hMachine: Long): UInt = proc(procs, 498, "CFGMGR32.dll", "CM_Query_And_Remove_SubTree_ExA").toCPointer<CFunction<(Int, Long, Long, Int, Int, Long) -> Int>>()!!(dnAncestor.toInt(), address(pVetoType), address(pszVetoName), ulNameLength.toInt(), ulFlags.toInt(), hMachine).toUInt()

fun CM_Query_And_Remove_SubTree_ExA(dnAncestor: UInt, pVetoType: CValuesRef<*>?, pszVetoName: CValuesRef<*>?, ulNameLength: UInt, ulFlags: UInt, hMachine: Long): UInt = memScoped { CM_Query_And_Remove_SubTree_ExA(dnAncestor, pVetoType?.getPointer(this), pszVetoName?.getPointer(this), ulNameLength, ulFlags, hMachine) }

fun CM_Query_And_Remove_SubTree_ExW(dnAncestor: UInt, pVetoType: CPointer<*>?, pszVetoName: CPointer<*>?, ulNameLength: UInt, ulFlags: UInt, hMachine: Long): UInt = proc(procs, 499, "CFGMGR32.dll", "CM_Query_And_Remove_SubTree_ExW").toCPointer<CFunction<(Int, Long, Long, Int, Int, Long) -> Int>>()!!(dnAncestor.toInt(), address(pVetoType), address(pszVetoName), ulNameLength.toInt(), ulFlags.toInt(), hMachine).toUInt()

fun CM_Query_And_Remove_SubTree_ExW(dnAncestor: UInt, pVetoType: CValuesRef<*>?, pszVetoName: CValuesRef<*>?, ulNameLength: UInt, ulFlags: UInt, hMachine: Long): UInt = memScoped { CM_Query_And_Remove_SubTree_ExW(dnAncestor, pVetoType?.getPointer(this), pszVetoName?.getPointer(this), ulNameLength, ulFlags, hMachine) }

fun CM_Request_Device_EjectA(dnDevInst: UInt, pVetoType: CPointer<*>?, pszVetoName: CPointer<*>?, ulNameLength: UInt, ulFlags: UInt): UInt = proc(procs, 500, "CFGMGR32.dll", "CM_Request_Device_EjectA").toCPointer<CFunction<(Int, Long, Long, Int, Int) -> Int>>()!!(dnDevInst.toInt(), address(pVetoType), address(pszVetoName), ulNameLength.toInt(), ulFlags.toInt()).toUInt()

fun CM_Request_Device_EjectA(dnDevInst: UInt, pVetoType: CValuesRef<*>?, pszVetoName: CValuesRef<*>?, ulNameLength: UInt, ulFlags: UInt): UInt = memScoped { CM_Request_Device_EjectA(dnDevInst, pVetoType?.getPointer(this), pszVetoName?.getPointer(this), ulNameLength, ulFlags) }

fun CM_Request_Device_Eject_ExA(dnDevInst: UInt, pVetoType: CPointer<*>?, pszVetoName: CPointer<*>?, ulNameLength: UInt, ulFlags: UInt, hMachine: Long): UInt = proc(procs, 501, "CFGMGR32.dll", "CM_Request_Device_Eject_ExA").toCPointer<CFunction<(Int, Long, Long, Int, Int, Long) -> Int>>()!!(dnDevInst.toInt(), address(pVetoType), address(pszVetoName), ulNameLength.toInt(), ulFlags.toInt(), hMachine).toUInt()

fun CM_Request_Device_Eject_ExA(dnDevInst: UInt, pVetoType: CValuesRef<*>?, pszVetoName: CValuesRef<*>?, ulNameLength: UInt, ulFlags: UInt, hMachine: Long): UInt = memScoped { CM_Request_Device_Eject_ExA(dnDevInst, pVetoType?.getPointer(this), pszVetoName?.getPointer(this), ulNameLength, ulFlags, hMachine) }

fun CM_Request_Device_EjectW(dnDevInst: UInt, pVetoType: CPointer<*>?, pszVetoName: CPointer<*>?, ulNameLength: UInt, ulFlags: UInt): UInt = proc(procs, 502, "CFGMGR32.dll", "CM_Request_Device_EjectW").toCPointer<CFunction<(Int, Long, Long, Int, Int) -> Int>>()!!(dnDevInst.toInt(), address(pVetoType), address(pszVetoName), ulNameLength.toInt(), ulFlags.toInt()).toUInt()

fun CM_Request_Device_EjectW(dnDevInst: UInt, pVetoType: CValuesRef<*>?, pszVetoName: CValuesRef<*>?, ulNameLength: UInt, ulFlags: UInt): UInt = memScoped { CM_Request_Device_EjectW(dnDevInst, pVetoType?.getPointer(this), pszVetoName?.getPointer(this), ulNameLength, ulFlags) }

fun CM_Request_Device_Eject_ExW(dnDevInst: UInt, pVetoType: CPointer<*>?, pszVetoName: CPointer<*>?, ulNameLength: UInt, ulFlags: UInt, hMachine: Long): UInt = proc(procs, 503, "CFGMGR32.dll", "CM_Request_Device_Eject_ExW").toCPointer<CFunction<(Int, Long, Long, Int, Int, Long) -> Int>>()!!(dnDevInst.toInt(), address(pVetoType), address(pszVetoName), ulNameLength.toInt(), ulFlags.toInt(), hMachine).toUInt()

fun CM_Request_Device_Eject_ExW(dnDevInst: UInt, pVetoType: CValuesRef<*>?, pszVetoName: CValuesRef<*>?, ulNameLength: UInt, ulFlags: UInt, hMachine: Long): UInt = memScoped { CM_Request_Device_Eject_ExW(dnDevInst, pVetoType?.getPointer(this), pszVetoName?.getPointer(this), ulNameLength, ulFlags, hMachine) }

fun CM_Reenumerate_DevNode(dnDevInst: UInt, ulFlags: UInt): UInt = proc(procs, 504, "CFGMGR32.dll", "CM_Reenumerate_DevNode").toCPointer<CFunction<(Int, Int) -> Int>>()!!(dnDevInst.toInt(), ulFlags.toInt()).toUInt()

fun CM_Reenumerate_DevNode_Ex(dnDevInst: UInt, ulFlags: UInt, hMachine: Long): UInt = proc(procs, 505, "CFGMGR32.dll", "CM_Reenumerate_DevNode_Ex").toCPointer<CFunction<(Int, Int, Long) -> Int>>()!!(dnDevInst.toInt(), ulFlags.toInt(), hMachine).toUInt()

fun CM_Register_Device_InterfaceA(dnDevInst: UInt, InterfaceClassGuid: CPointer<*>?, pszReference: CPointer<*>?, pszDeviceInterface: CPointer<*>?, pulLength: CPointer<*>?, ulFlags: UInt): UInt = proc(procs, 506, "CFGMGR32.dll", "CM_Register_Device_InterfaceA").toCPointer<CFunction<(Int, Long, Long, Long, Long, Int) -> Int>>()!!(dnDevInst.toInt(), address(InterfaceClassGuid), address(pszReference), address(pszDeviceInterface), address(pulLength), ulFlags.toInt()).toUInt()

fun CM_Register_Device_InterfaceA(dnDevInst: UInt, InterfaceClassGuid: CValuesRef<*>?, pszReference: CValuesRef<*>?, pszDeviceInterface: CValuesRef<*>?, pulLength: CValuesRef<*>?, ulFlags: UInt): UInt = memScoped { CM_Register_Device_InterfaceA(dnDevInst, InterfaceClassGuid?.getPointer(this), pszReference?.getPointer(this), pszDeviceInterface?.getPointer(this), pulLength?.getPointer(this), ulFlags) }

fun CM_Register_Device_InterfaceW(dnDevInst: UInt, InterfaceClassGuid: CPointer<*>?, pszReference: CPointer<*>?, pszDeviceInterface: CPointer<*>?, pulLength: CPointer<*>?, ulFlags: UInt): UInt = proc(procs, 507, "CFGMGR32.dll", "CM_Register_Device_InterfaceW").toCPointer<CFunction<(Int, Long, Long, Long, Long, Int) -> Int>>()!!(dnDevInst.toInt(), address(InterfaceClassGuid), address(pszReference), address(pszDeviceInterface), address(pulLength), ulFlags.toInt()).toUInt()

fun CM_Register_Device_InterfaceW(dnDevInst: UInt, InterfaceClassGuid: CValuesRef<*>?, pszReference: CValuesRef<*>?, pszDeviceInterface: CValuesRef<*>?, pulLength: CValuesRef<*>?, ulFlags: UInt): UInt = memScoped { CM_Register_Device_InterfaceW(dnDevInst, InterfaceClassGuid?.getPointer(this), pszReference?.getPointer(this), pszDeviceInterface?.getPointer(this), pulLength?.getPointer(this), ulFlags) }

fun CM_Register_Device_Interface_ExA(dnDevInst: UInt, InterfaceClassGuid: CPointer<*>?, pszReference: CPointer<*>?, pszDeviceInterface: CPointer<*>?, pulLength: CPointer<*>?, ulFlags: UInt, hMachine: Long): UInt = proc(procs, 508, "CFGMGR32.dll", "CM_Register_Device_Interface_ExA").toCPointer<CFunction<(Int, Long, Long, Long, Long, Int, Long) -> Int>>()!!(dnDevInst.toInt(), address(InterfaceClassGuid), address(pszReference), address(pszDeviceInterface), address(pulLength), ulFlags.toInt(), hMachine).toUInt()

fun CM_Register_Device_Interface_ExA(dnDevInst: UInt, InterfaceClassGuid: CValuesRef<*>?, pszReference: CValuesRef<*>?, pszDeviceInterface: CValuesRef<*>?, pulLength: CValuesRef<*>?, ulFlags: UInt, hMachine: Long): UInt = memScoped { CM_Register_Device_Interface_ExA(dnDevInst, InterfaceClassGuid?.getPointer(this), pszReference?.getPointer(this), pszDeviceInterface?.getPointer(this), pulLength?.getPointer(this), ulFlags, hMachine) }

fun CM_Register_Device_Interface_ExW(dnDevInst: UInt, InterfaceClassGuid: CPointer<*>?, pszReference: CPointer<*>?, pszDeviceInterface: CPointer<*>?, pulLength: CPointer<*>?, ulFlags: UInt, hMachine: Long): UInt = proc(procs, 509, "CFGMGR32.dll", "CM_Register_Device_Interface_ExW").toCPointer<CFunction<(Int, Long, Long, Long, Long, Int, Long) -> Int>>()!!(dnDevInst.toInt(), address(InterfaceClassGuid), address(pszReference), address(pszDeviceInterface), address(pulLength), ulFlags.toInt(), hMachine).toUInt()

fun CM_Register_Device_Interface_ExW(dnDevInst: UInt, InterfaceClassGuid: CValuesRef<*>?, pszReference: CValuesRef<*>?, pszDeviceInterface: CValuesRef<*>?, pulLength: CValuesRef<*>?, ulFlags: UInt, hMachine: Long): UInt = memScoped { CM_Register_Device_Interface_ExW(dnDevInst, InterfaceClassGuid?.getPointer(this), pszReference?.getPointer(this), pszDeviceInterface?.getPointer(this), pulLength?.getPointer(this), ulFlags, hMachine) }

fun CM_Set_DevNode_Problem_Ex(dnDevInst: UInt, ulProblem: UInt, ulFlags: UInt, hMachine: Long): UInt = proc(procs, 510, "CFGMGR32.dll", "CM_Set_DevNode_Problem_Ex").toCPointer<CFunction<(Int, Int, Int, Long) -> Int>>()!!(dnDevInst.toInt(), ulProblem.toInt(), ulFlags.toInt(), hMachine).toUInt()

fun CM_Set_DevNode_Problem(dnDevInst: UInt, ulProblem: UInt, ulFlags: UInt): UInt = proc(procs, 511, "CFGMGR32.dll", "CM_Set_DevNode_Problem").toCPointer<CFunction<(Int, Int, Int) -> Int>>()!!(dnDevInst.toInt(), ulProblem.toInt(), ulFlags.toInt()).toUInt()

fun CM_Unregister_Device_InterfaceA(pszDeviceInterface: CPointer<*>?, ulFlags: UInt): UInt = proc(procs, 512, "CFGMGR32.dll", "CM_Unregister_Device_InterfaceA").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(pszDeviceInterface), ulFlags.toInt()).toUInt()

fun CM_Unregister_Device_InterfaceA(pszDeviceInterface: CValuesRef<*>?, ulFlags: UInt): UInt = memScoped { CM_Unregister_Device_InterfaceA(pszDeviceInterface?.getPointer(this), ulFlags) }

fun CM_Unregister_Device_InterfaceW(pszDeviceInterface: CPointer<*>?, ulFlags: UInt): UInt = proc(procs, 513, "CFGMGR32.dll", "CM_Unregister_Device_InterfaceW").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(pszDeviceInterface), ulFlags.toInt()).toUInt()

fun CM_Unregister_Device_InterfaceW(pszDeviceInterface: CValuesRef<*>?, ulFlags: UInt): UInt = memScoped { CM_Unregister_Device_InterfaceW(pszDeviceInterface?.getPointer(this), ulFlags) }

fun CM_Unregister_Device_Interface_ExA(pszDeviceInterface: CPointer<*>?, ulFlags: UInt, hMachine: Long): UInt = proc(procs, 514, "CFGMGR32.dll", "CM_Unregister_Device_Interface_ExA").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(pszDeviceInterface), ulFlags.toInt(), hMachine).toUInt()

fun CM_Unregister_Device_Interface_ExA(pszDeviceInterface: CValuesRef<*>?, ulFlags: UInt, hMachine: Long): UInt = memScoped { CM_Unregister_Device_Interface_ExA(pszDeviceInterface?.getPointer(this), ulFlags, hMachine) }

fun CM_Unregister_Device_Interface_ExW(pszDeviceInterface: CPointer<*>?, ulFlags: UInt, hMachine: Long): UInt = proc(procs, 515, "CFGMGR32.dll", "CM_Unregister_Device_Interface_ExW").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(pszDeviceInterface), ulFlags.toInt(), hMachine).toUInt()

fun CM_Unregister_Device_Interface_ExW(pszDeviceInterface: CValuesRef<*>?, ulFlags: UInt, hMachine: Long): UInt = memScoped { CM_Unregister_Device_Interface_ExW(pszDeviceInterface?.getPointer(this), ulFlags, hMachine) }

fun CM_Register_Device_Driver(dnDevInst: UInt, ulFlags: UInt): UInt = proc(procs, 516, "CFGMGR32.dll", "CM_Register_Device_Driver").toCPointer<CFunction<(Int, Int) -> Int>>()!!(dnDevInst.toInt(), ulFlags.toInt()).toUInt()

fun CM_Register_Device_Driver_Ex(dnDevInst: UInt, ulFlags: UInt, hMachine: Long): UInt = proc(procs, 517, "CFGMGR32.dll", "CM_Register_Device_Driver_Ex").toCPointer<CFunction<(Int, Int, Long) -> Int>>()!!(dnDevInst.toInt(), ulFlags.toInt(), hMachine).toUInt()

fun CM_Remove_SubTree(dnAncestor: UInt, ulFlags: UInt): UInt = proc(procs, 518, "CFGMGR32.dll", "CM_Remove_SubTree").toCPointer<CFunction<(Int, Int) -> Int>>()!!(dnAncestor.toInt(), ulFlags.toInt()).toUInt()

fun CM_Remove_SubTree_Ex(dnAncestor: UInt, ulFlags: UInt, hMachine: Long): UInt = proc(procs, 519, "CFGMGR32.dll", "CM_Remove_SubTree_Ex").toCPointer<CFunction<(Int, Int, Long) -> Int>>()!!(dnAncestor.toInt(), ulFlags.toInt(), hMachine).toUInt()

fun CM_Set_DevNode_PropertyW(dnDevInst: UInt, PropertyKey: CPointer<*>?, PropertyType: UInt, PropertyBuffer: CPointer<*>?, PropertyBufferSize: UInt, ulFlags: UInt): UInt = proc(procs, 520, "CFGMGR32.dll", "CM_Set_DevNode_PropertyW").toCPointer<CFunction<(Int, Long, Int, Long, Int, Int) -> Int>>()!!(dnDevInst.toInt(), address(PropertyKey), PropertyType.toInt(), address(PropertyBuffer), PropertyBufferSize.toInt(), ulFlags.toInt()).toUInt()

fun CM_Set_DevNode_PropertyW(dnDevInst: UInt, PropertyKey: CValuesRef<*>?, PropertyType: UInt, PropertyBuffer: CValuesRef<*>?, PropertyBufferSize: UInt, ulFlags: UInt): UInt = memScoped { CM_Set_DevNode_PropertyW(dnDevInst, PropertyKey?.getPointer(this), PropertyType, PropertyBuffer?.getPointer(this), PropertyBufferSize, ulFlags) }

fun CM_Set_DevNode_Property_ExW(dnDevInst: UInt, PropertyKey: CPointer<*>?, PropertyType: UInt, PropertyBuffer: CPointer<*>?, PropertyBufferSize: UInt, ulFlags: UInt, hMachine: Long): UInt = proc(procs, 521, "CFGMGR32.dll", "CM_Set_DevNode_Property_ExW").toCPointer<CFunction<(Int, Long, Int, Long, Int, Int, Long) -> Int>>()!!(dnDevInst.toInt(), address(PropertyKey), PropertyType.toInt(), address(PropertyBuffer), PropertyBufferSize.toInt(), ulFlags.toInt(), hMachine).toUInt()

fun CM_Set_DevNode_Property_ExW(dnDevInst: UInt, PropertyKey: CValuesRef<*>?, PropertyType: UInt, PropertyBuffer: CValuesRef<*>?, PropertyBufferSize: UInt, ulFlags: UInt, hMachine: Long): UInt = memScoped { CM_Set_DevNode_Property_ExW(dnDevInst, PropertyKey?.getPointer(this), PropertyType, PropertyBuffer?.getPointer(this), PropertyBufferSize, ulFlags, hMachine) }

fun CM_Set_DevNode_Registry_PropertyA(dnDevInst: UInt, ulProperty: UInt, Buffer: CPointer<*>?, ulLength: UInt, ulFlags: UInt): UInt = proc(procs, 522, "CFGMGR32.dll", "CM_Set_DevNode_Registry_PropertyA").toCPointer<CFunction<(Int, Int, Long, Int, Int) -> Int>>()!!(dnDevInst.toInt(), ulProperty.toInt(), address(Buffer), ulLength.toInt(), ulFlags.toInt()).toUInt()

fun CM_Set_DevNode_Registry_PropertyA(dnDevInst: UInt, ulProperty: UInt, Buffer: CValuesRef<*>?, ulLength: UInt, ulFlags: UInt): UInt = memScoped { CM_Set_DevNode_Registry_PropertyA(dnDevInst, ulProperty, Buffer?.getPointer(this), ulLength, ulFlags) }

fun CM_Set_DevNode_Registry_PropertyW(dnDevInst: UInt, ulProperty: UInt, Buffer: CPointer<*>?, ulLength: UInt, ulFlags: UInt): UInt = proc(procs, 523, "CFGMGR32.dll", "CM_Set_DevNode_Registry_PropertyW").toCPointer<CFunction<(Int, Int, Long, Int, Int) -> Int>>()!!(dnDevInst.toInt(), ulProperty.toInt(), address(Buffer), ulLength.toInt(), ulFlags.toInt()).toUInt()

fun CM_Set_DevNode_Registry_PropertyW(dnDevInst: UInt, ulProperty: UInt, Buffer: CValuesRef<*>?, ulLength: UInt, ulFlags: UInt): UInt = memScoped { CM_Set_DevNode_Registry_PropertyW(dnDevInst, ulProperty, Buffer?.getPointer(this), ulLength, ulFlags) }

fun CM_Set_DevNode_Registry_Property_ExA(dnDevInst: UInt, ulProperty: UInt, Buffer: CPointer<*>?, ulLength: UInt, ulFlags: UInt, hMachine: Long): UInt = proc(procs, 524, "CFGMGR32.dll", "CM_Set_DevNode_Registry_Property_ExA").toCPointer<CFunction<(Int, Int, Long, Int, Int, Long) -> Int>>()!!(dnDevInst.toInt(), ulProperty.toInt(), address(Buffer), ulLength.toInt(), ulFlags.toInt(), hMachine).toUInt()

fun CM_Set_DevNode_Registry_Property_ExA(dnDevInst: UInt, ulProperty: UInt, Buffer: CValuesRef<*>?, ulLength: UInt, ulFlags: UInt, hMachine: Long): UInt = memScoped { CM_Set_DevNode_Registry_Property_ExA(dnDevInst, ulProperty, Buffer?.getPointer(this), ulLength, ulFlags, hMachine) }

fun CM_Set_DevNode_Registry_Property_ExW(dnDevInst: UInt, ulProperty: UInt, Buffer: CPointer<*>?, ulLength: UInt, ulFlags: UInt, hMachine: Long): UInt = proc(procs, 525, "CFGMGR32.dll", "CM_Set_DevNode_Registry_Property_ExW").toCPointer<CFunction<(Int, Int, Long, Int, Int, Long) -> Int>>()!!(dnDevInst.toInt(), ulProperty.toInt(), address(Buffer), ulLength.toInt(), ulFlags.toInt(), hMachine).toUInt()

fun CM_Set_DevNode_Registry_Property_ExW(dnDevInst: UInt, ulProperty: UInt, Buffer: CValuesRef<*>?, ulLength: UInt, ulFlags: UInt, hMachine: Long): UInt = memScoped { CM_Set_DevNode_Registry_Property_ExW(dnDevInst, ulProperty, Buffer?.getPointer(this), ulLength, ulFlags, hMachine) }

fun CM_Set_Device_Interface_PropertyW(pszDeviceInterface: CPointer<*>?, PropertyKey: CPointer<*>?, PropertyType: UInt, PropertyBuffer: CPointer<*>?, PropertyBufferSize: UInt, ulFlags: UInt): UInt = proc(procs, 526, "CFGMGR32.dll", "CM_Set_Device_Interface_PropertyW").toCPointer<CFunction<(Long, Long, Int, Long, Int, Int) -> Int>>()!!(address(pszDeviceInterface), address(PropertyKey), PropertyType.toInt(), address(PropertyBuffer), PropertyBufferSize.toInt(), ulFlags.toInt()).toUInt()

fun CM_Set_Device_Interface_PropertyW(pszDeviceInterface: CValuesRef<*>?, PropertyKey: CValuesRef<*>?, PropertyType: UInt, PropertyBuffer: CValuesRef<*>?, PropertyBufferSize: UInt, ulFlags: UInt): UInt = memScoped { CM_Set_Device_Interface_PropertyW(pszDeviceInterface?.getPointer(this), PropertyKey?.getPointer(this), PropertyType, PropertyBuffer?.getPointer(this), PropertyBufferSize, ulFlags) }

fun CM_Set_Device_Interface_Property_ExW(pszDeviceInterface: CPointer<*>?, PropertyKey: CPointer<*>?, PropertyType: UInt, PropertyBuffer: CPointer<*>?, PropertyBufferSize: UInt, ulFlags: UInt, hMachine: Long): UInt = proc(procs, 527, "CFGMGR32.dll", "CM_Set_Device_Interface_Property_ExW").toCPointer<CFunction<(Long, Long, Int, Long, Int, Int, Long) -> Int>>()!!(address(pszDeviceInterface), address(PropertyKey), PropertyType.toInt(), address(PropertyBuffer), PropertyBufferSize.toInt(), ulFlags.toInt(), hMachine).toUInt()

fun CM_Set_Device_Interface_Property_ExW(pszDeviceInterface: CValuesRef<*>?, PropertyKey: CValuesRef<*>?, PropertyType: UInt, PropertyBuffer: CValuesRef<*>?, PropertyBufferSize: UInt, ulFlags: UInt, hMachine: Long): UInt = memScoped { CM_Set_Device_Interface_Property_ExW(pszDeviceInterface?.getPointer(this), PropertyKey?.getPointer(this), PropertyType, PropertyBuffer?.getPointer(this), PropertyBufferSize, ulFlags, hMachine) }

fun CM_Is_Dock_Station_Present(pbPresent: CPointer<*>?): UInt = proc(procs, 528, "CFGMGR32.dll", "CM_Is_Dock_Station_Present").toCPointer<CFunction<(Long) -> Int>>()!!(address(pbPresent)).toUInt()

fun CM_Is_Dock_Station_Present(pbPresent: CValuesRef<*>?): UInt = memScoped { CM_Is_Dock_Station_Present(pbPresent?.getPointer(this)) }

fun CM_Is_Dock_Station_Present_Ex(pbPresent: CPointer<*>?, hMachine: Long): UInt = proc(procs, 529, "CFGMGR32.dll", "CM_Is_Dock_Station_Present_Ex").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pbPresent), hMachine).toUInt()

fun CM_Is_Dock_Station_Present_Ex(pbPresent: CValuesRef<*>?, hMachine: Long): UInt = memScoped { CM_Is_Dock_Station_Present_Ex(pbPresent?.getPointer(this), hMachine) }

fun CM_Request_Eject_PC(): UInt = proc(procs, 530, "CFGMGR32.dll", "CM_Request_Eject_PC").toCPointer<CFunction<() -> Int>>()!!().toUInt()

fun CM_Request_Eject_PC_Ex(hMachine: Long): UInt = proc(procs, 531, "CFGMGR32.dll", "CM_Request_Eject_PC_Ex").toCPointer<CFunction<(Long) -> Int>>()!!(hMachine).toUInt()

fun CM_Set_HW_Prof_FlagsA(pDeviceID: CPointer<*>?, ulConfig: UInt, ulValue: UInt, ulFlags: UInt): UInt = proc(procs, 532, "CFGMGR32.dll", "CM_Set_HW_Prof_FlagsA").toCPointer<CFunction<(Long, Int, Int, Int) -> Int>>()!!(address(pDeviceID), ulConfig.toInt(), ulValue.toInt(), ulFlags.toInt()).toUInt()

fun CM_Set_HW_Prof_FlagsA(pDeviceID: CValuesRef<*>?, ulConfig: UInt, ulValue: UInt, ulFlags: UInt): UInt = memScoped { CM_Set_HW_Prof_FlagsA(pDeviceID?.getPointer(this), ulConfig, ulValue, ulFlags) }

fun CM_Set_HW_Prof_FlagsW(pDeviceID: CPointer<*>?, ulConfig: UInt, ulValue: UInt, ulFlags: UInt): UInt = proc(procs, 533, "CFGMGR32.dll", "CM_Set_HW_Prof_FlagsW").toCPointer<CFunction<(Long, Int, Int, Int) -> Int>>()!!(address(pDeviceID), ulConfig.toInt(), ulValue.toInt(), ulFlags.toInt()).toUInt()

fun CM_Set_HW_Prof_FlagsW(pDeviceID: CValuesRef<*>?, ulConfig: UInt, ulValue: UInt, ulFlags: UInt): UInt = memScoped { CM_Set_HW_Prof_FlagsW(pDeviceID?.getPointer(this), ulConfig, ulValue, ulFlags) }

fun CM_Set_HW_Prof_Flags_ExA(pDeviceID: CPointer<*>?, ulConfig: UInt, ulValue: UInt, ulFlags: UInt, hMachine: Long): UInt = proc(procs, 534, "CFGMGR32.dll", "CM_Set_HW_Prof_Flags_ExA").toCPointer<CFunction<(Long, Int, Int, Int, Long) -> Int>>()!!(address(pDeviceID), ulConfig.toInt(), ulValue.toInt(), ulFlags.toInt(), hMachine).toUInt()

fun CM_Set_HW_Prof_Flags_ExA(pDeviceID: CValuesRef<*>?, ulConfig: UInt, ulValue: UInt, ulFlags: UInt, hMachine: Long): UInt = memScoped { CM_Set_HW_Prof_Flags_ExA(pDeviceID?.getPointer(this), ulConfig, ulValue, ulFlags, hMachine) }

fun CM_Set_HW_Prof_Flags_ExW(pDeviceID: CPointer<*>?, ulConfig: UInt, ulValue: UInt, ulFlags: UInt, hMachine: Long): UInt = proc(procs, 535, "CFGMGR32.dll", "CM_Set_HW_Prof_Flags_ExW").toCPointer<CFunction<(Long, Int, Int, Int, Long) -> Int>>()!!(address(pDeviceID), ulConfig.toInt(), ulValue.toInt(), ulFlags.toInt(), hMachine).toUInt()

fun CM_Set_HW_Prof_Flags_ExW(pDeviceID: CValuesRef<*>?, ulConfig: UInt, ulValue: UInt, ulFlags: UInt, hMachine: Long): UInt = memScoped { CM_Set_HW_Prof_Flags_ExW(pDeviceID?.getPointer(this), ulConfig, ulValue, ulFlags, hMachine) }

fun CM_Setup_DevNode(dnDevInst: UInt, ulFlags: UInt): UInt = proc(procs, 536, "CFGMGR32.dll", "CM_Setup_DevNode").toCPointer<CFunction<(Int, Int) -> Int>>()!!(dnDevInst.toInt(), ulFlags.toInt()).toUInt()

fun CM_Setup_DevNode_Ex(dnDevInst: UInt, ulFlags: UInt, hMachine: Long): UInt = proc(procs, 537, "CFGMGR32.dll", "CM_Setup_DevNode_Ex").toCPointer<CFunction<(Int, Int, Long) -> Int>>()!!(dnDevInst.toInt(), ulFlags.toInt(), hMachine).toUInt()

fun CM_Test_Range_Available(ullStartValue: ULong, ullEndValue: ULong, rlh: ULong, ulFlags: UInt): UInt = proc(procs, 538, "CFGMGR32.dll", "CM_Test_Range_Available").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(ullStartValue.toLong(), ullEndValue.toLong(), rlh.toLong(), ulFlags.toInt()).toUInt()

fun CM_Uninstall_DevNode(dnDevInst: UInt, ulFlags: UInt): UInt = proc(procs, 539, "CFGMGR32.dll", "CM_Uninstall_DevNode").toCPointer<CFunction<(Int, Int) -> Int>>()!!(dnDevInst.toInt(), ulFlags.toInt()).toUInt()

fun CM_Uninstall_DevNode_Ex(dnDevInst: UInt, ulFlags: UInt, hMachine: Long): UInt = proc(procs, 540, "CFGMGR32.dll", "CM_Uninstall_DevNode_Ex").toCPointer<CFunction<(Int, Int, Long) -> Int>>()!!(dnDevInst.toInt(), ulFlags.toInt(), hMachine).toUInt()

fun CM_Run_Detection(ulFlags: UInt): UInt = proc(procs, 541, "CFGMGR32.dll", "CM_Run_Detection").toCPointer<CFunction<(Int) -> Int>>()!!(ulFlags.toInt()).toUInt()

fun CM_Run_Detection_Ex(ulFlags: UInt, hMachine: Long): UInt = proc(procs, 542, "CFGMGR32.dll", "CM_Run_Detection_Ex").toCPointer<CFunction<(Int, Long) -> Int>>()!!(ulFlags.toInt(), hMachine).toUInt()

fun CM_Set_HW_Prof(ulHardwareProfile: UInt, ulFlags: UInt): UInt = proc(procs, 543, "CFGMGR32.dll", "CM_Set_HW_Prof").toCPointer<CFunction<(Int, Int) -> Int>>()!!(ulHardwareProfile.toInt(), ulFlags.toInt()).toUInt()

fun CM_Set_HW_Prof_Ex(ulHardwareProfile: UInt, ulFlags: UInt, hMachine: Long): UInt = proc(procs, 544, "CFGMGR32.dll", "CM_Set_HW_Prof_Ex").toCPointer<CFunction<(Int, Int, Long) -> Int>>()!!(ulHardwareProfile.toInt(), ulFlags.toInt(), hMachine).toUInt()

fun CM_Query_Resource_Conflict_List(pclConflictList: CPointer<*>?, dnDevInst: UInt, ResourceID: UInt, ResourceData: CPointer<*>?, ResourceLen: UInt, ulFlags: UInt, hMachine: Long): UInt = proc(procs, 545, "CFGMGR32.dll", "CM_Query_Resource_Conflict_List").toCPointer<CFunction<(Long, Int, Int, Long, Int, Int, Long) -> Int>>()!!(address(pclConflictList), dnDevInst.toInt(), ResourceID.toInt(), address(ResourceData), ResourceLen.toInt(), ulFlags.toInt(), hMachine).toUInt()

fun CM_Query_Resource_Conflict_List(pclConflictList: CValuesRef<*>?, dnDevInst: UInt, ResourceID: UInt, ResourceData: CValuesRef<*>?, ResourceLen: UInt, ulFlags: UInt, hMachine: Long): UInt = memScoped { CM_Query_Resource_Conflict_List(pclConflictList?.getPointer(this), dnDevInst, ResourceID, ResourceData?.getPointer(this), ResourceLen, ulFlags, hMachine) }

fun CM_Free_Resource_Conflict_Handle(clConflictList: ULong): UInt = proc(procs, 546, "CFGMGR32.dll", "CM_Free_Resource_Conflict_Handle").toCPointer<CFunction<(Long) -> Int>>()!!(clConflictList.toLong()).toUInt()

fun CM_Get_Resource_Conflict_Count(clConflictList: ULong, pulCount: CPointer<*>?): UInt = proc(procs, 547, "CFGMGR32.dll", "CM_Get_Resource_Conflict_Count").toCPointer<CFunction<(Long, Long) -> Int>>()!!(clConflictList.toLong(), address(pulCount)).toUInt()

fun CM_Get_Resource_Conflict_Count(clConflictList: ULong, pulCount: CValuesRef<*>?): UInt = memScoped { CM_Get_Resource_Conflict_Count(clConflictList, pulCount?.getPointer(this)) }

fun CM_Get_Resource_Conflict_DetailsA(clConflictList: ULong, ulIndex: UInt, pConflictDetails: CPointer<*>?): UInt = proc(procs, 548, "CFGMGR32.dll", "CM_Get_Resource_Conflict_DetailsA").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(clConflictList.toLong(), ulIndex.toInt(), address(pConflictDetails)).toUInt()

fun CM_Get_Resource_Conflict_DetailsA(clConflictList: ULong, ulIndex: UInt, pConflictDetails: CValuesRef<*>?): UInt = memScoped { CM_Get_Resource_Conflict_DetailsA(clConflictList, ulIndex, pConflictDetails?.getPointer(this)) }

fun CM_Get_Resource_Conflict_DetailsW(clConflictList: ULong, ulIndex: UInt, pConflictDetails: CPointer<*>?): UInt = proc(procs, 549, "CFGMGR32.dll", "CM_Get_Resource_Conflict_DetailsW").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(clConflictList.toLong(), ulIndex.toInt(), address(pConflictDetails)).toUInt()

fun CM_Get_Resource_Conflict_DetailsW(clConflictList: ULong, ulIndex: UInt, pConflictDetails: CValuesRef<*>?): UInt = memScoped { CM_Get_Resource_Conflict_DetailsW(clConflictList, ulIndex, pConflictDetails?.getPointer(this)) }

fun CM_Get_Class_PropertyW(ClassGUID: CPointer<*>?, PropertyKey: CPointer<*>?, PropertyType: CPointer<*>?, PropertyBuffer: CPointer<*>?, PropertyBufferSize: CPointer<*>?, ulFlags: UInt): UInt = proc(procs, 550, "CFGMGR32.dll", "CM_Get_Class_PropertyW").toCPointer<CFunction<(Long, Long, Long, Long, Long, Int) -> Int>>()!!(address(ClassGUID), address(PropertyKey), address(PropertyType), address(PropertyBuffer), address(PropertyBufferSize), ulFlags.toInt()).toUInt()

fun CM_Get_Class_PropertyW(ClassGUID: CValuesRef<*>?, PropertyKey: CValuesRef<*>?, PropertyType: CValuesRef<*>?, PropertyBuffer: CValuesRef<*>?, PropertyBufferSize: CValuesRef<*>?, ulFlags: UInt): UInt = memScoped { CM_Get_Class_PropertyW(ClassGUID?.getPointer(this), PropertyKey?.getPointer(this), PropertyType?.getPointer(this), PropertyBuffer?.getPointer(this), PropertyBufferSize?.getPointer(this), ulFlags) }

fun CM_Get_Class_Property_ExW(ClassGUID: CPointer<*>?, PropertyKey: CPointer<*>?, PropertyType: CPointer<*>?, PropertyBuffer: CPointer<*>?, PropertyBufferSize: CPointer<*>?, ulFlags: UInt, hMachine: Long): UInt = proc(procs, 551, "CFGMGR32.dll", "CM_Get_Class_Property_ExW").toCPointer<CFunction<(Long, Long, Long, Long, Long, Int, Long) -> Int>>()!!(address(ClassGUID), address(PropertyKey), address(PropertyType), address(PropertyBuffer), address(PropertyBufferSize), ulFlags.toInt(), hMachine).toUInt()

fun CM_Get_Class_Property_ExW(ClassGUID: CValuesRef<*>?, PropertyKey: CValuesRef<*>?, PropertyType: CValuesRef<*>?, PropertyBuffer: CValuesRef<*>?, PropertyBufferSize: CValuesRef<*>?, ulFlags: UInt, hMachine: Long): UInt = memScoped { CM_Get_Class_Property_ExW(ClassGUID?.getPointer(this), PropertyKey?.getPointer(this), PropertyType?.getPointer(this), PropertyBuffer?.getPointer(this), PropertyBufferSize?.getPointer(this), ulFlags, hMachine) }

fun CM_Get_Class_Property_Keys(ClassGUID: CPointer<*>?, PropertyKeyArray: CPointer<*>?, PropertyKeyCount: CPointer<*>?, ulFlags: UInt): UInt = proc(procs, 552, "CFGMGR32.dll", "CM_Get_Class_Property_Keys").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(ClassGUID), address(PropertyKeyArray), address(PropertyKeyCount), ulFlags.toInt()).toUInt()

fun CM_Get_Class_Property_Keys(ClassGUID: CValuesRef<*>?, PropertyKeyArray: CValuesRef<*>?, PropertyKeyCount: CValuesRef<*>?, ulFlags: UInt): UInt = memScoped { CM_Get_Class_Property_Keys(ClassGUID?.getPointer(this), PropertyKeyArray?.getPointer(this), PropertyKeyCount?.getPointer(this), ulFlags) }

fun CM_Get_Class_Property_Keys_Ex(ClassGUID: CPointer<*>?, PropertyKeyArray: CPointer<*>?, PropertyKeyCount: CPointer<*>?, ulFlags: UInt, hMachine: Long): UInt = proc(procs, 553, "CFGMGR32.dll", "CM_Get_Class_Property_Keys_Ex").toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(ClassGUID), address(PropertyKeyArray), address(PropertyKeyCount), ulFlags.toInt(), hMachine).toUInt()

fun CM_Get_Class_Property_Keys_Ex(ClassGUID: CValuesRef<*>?, PropertyKeyArray: CValuesRef<*>?, PropertyKeyCount: CValuesRef<*>?, ulFlags: UInt, hMachine: Long): UInt = memScoped { CM_Get_Class_Property_Keys_Ex(ClassGUID?.getPointer(this), PropertyKeyArray?.getPointer(this), PropertyKeyCount?.getPointer(this), ulFlags, hMachine) }

fun CM_Set_Class_PropertyW(ClassGUID: CPointer<*>?, PropertyKey: CPointer<*>?, PropertyType: UInt, PropertyBuffer: CPointer<*>?, PropertyBufferSize: UInt, ulFlags: UInt): UInt = proc(procs, 554, "CFGMGR32.dll", "CM_Set_Class_PropertyW").toCPointer<CFunction<(Long, Long, Int, Long, Int, Int) -> Int>>()!!(address(ClassGUID), address(PropertyKey), PropertyType.toInt(), address(PropertyBuffer), PropertyBufferSize.toInt(), ulFlags.toInt()).toUInt()

fun CM_Set_Class_PropertyW(ClassGUID: CValuesRef<*>?, PropertyKey: CValuesRef<*>?, PropertyType: UInt, PropertyBuffer: CValuesRef<*>?, PropertyBufferSize: UInt, ulFlags: UInt): UInt = memScoped { CM_Set_Class_PropertyW(ClassGUID?.getPointer(this), PropertyKey?.getPointer(this), PropertyType, PropertyBuffer?.getPointer(this), PropertyBufferSize, ulFlags) }

fun CM_Set_Class_Property_ExW(ClassGUID: CPointer<*>?, PropertyKey: CPointer<*>?, PropertyType: UInt, PropertyBuffer: CPointer<*>?, PropertyBufferSize: UInt, ulFlags: UInt, hMachine: Long): UInt = proc(procs, 555, "CFGMGR32.dll", "CM_Set_Class_Property_ExW").toCPointer<CFunction<(Long, Long, Int, Long, Int, Int, Long) -> Int>>()!!(address(ClassGUID), address(PropertyKey), PropertyType.toInt(), address(PropertyBuffer), PropertyBufferSize.toInt(), ulFlags.toInt(), hMachine).toUInt()

fun CM_Set_Class_Property_ExW(ClassGUID: CValuesRef<*>?, PropertyKey: CValuesRef<*>?, PropertyType: UInt, PropertyBuffer: CValuesRef<*>?, PropertyBufferSize: UInt, ulFlags: UInt, hMachine: Long): UInt = memScoped { CM_Set_Class_Property_ExW(ClassGUID?.getPointer(this), PropertyKey?.getPointer(this), PropertyType, PropertyBuffer?.getPointer(this), PropertyBufferSize, ulFlags, hMachine) }

fun CM_Get_Class_Registry_PropertyA(ClassGuid: CPointer<*>?, ulProperty: UInt, pulRegDataType: CPointer<*>?, Buffer: CPointer<*>?, pulLength: CPointer<*>?, ulFlags: UInt, hMachine: Long): UInt = proc(procs, 556, "CFGMGR32.dll", "CM_Get_Class_Registry_PropertyA").toCPointer<CFunction<(Long, Int, Long, Long, Long, Int, Long) -> Int>>()!!(address(ClassGuid), ulProperty.toInt(), address(pulRegDataType), address(Buffer), address(pulLength), ulFlags.toInt(), hMachine).toUInt()

fun CM_Get_Class_Registry_PropertyA(ClassGuid: CValuesRef<*>?, ulProperty: UInt, pulRegDataType: CValuesRef<*>?, Buffer: CValuesRef<*>?, pulLength: CValuesRef<*>?, ulFlags: UInt, hMachine: Long): UInt = memScoped { CM_Get_Class_Registry_PropertyA(ClassGuid?.getPointer(this), ulProperty, pulRegDataType?.getPointer(this), Buffer?.getPointer(this), pulLength?.getPointer(this), ulFlags, hMachine) }

fun CM_Get_Class_Registry_PropertyW(ClassGuid: CPointer<*>?, ulProperty: UInt, pulRegDataType: CPointer<*>?, Buffer: CPointer<*>?, pulLength: CPointer<*>?, ulFlags: UInt, hMachine: Long): UInt = proc(procs, 557, "CFGMGR32.dll", "CM_Get_Class_Registry_PropertyW").toCPointer<CFunction<(Long, Int, Long, Long, Long, Int, Long) -> Int>>()!!(address(ClassGuid), ulProperty.toInt(), address(pulRegDataType), address(Buffer), address(pulLength), ulFlags.toInt(), hMachine).toUInt()

fun CM_Get_Class_Registry_PropertyW(ClassGuid: CValuesRef<*>?, ulProperty: UInt, pulRegDataType: CValuesRef<*>?, Buffer: CValuesRef<*>?, pulLength: CValuesRef<*>?, ulFlags: UInt, hMachine: Long): UInt = memScoped { CM_Get_Class_Registry_PropertyW(ClassGuid?.getPointer(this), ulProperty, pulRegDataType?.getPointer(this), Buffer?.getPointer(this), pulLength?.getPointer(this), ulFlags, hMachine) }

fun CM_Set_Class_Registry_PropertyA(ClassGuid: CPointer<*>?, ulProperty: UInt, Buffer: CPointer<*>?, ulLength: UInt, ulFlags: UInt, hMachine: Long): UInt = proc(procs, 558, "CFGMGR32.dll", "CM_Set_Class_Registry_PropertyA").toCPointer<CFunction<(Long, Int, Long, Int, Int, Long) -> Int>>()!!(address(ClassGuid), ulProperty.toInt(), address(Buffer), ulLength.toInt(), ulFlags.toInt(), hMachine).toUInt()

fun CM_Set_Class_Registry_PropertyA(ClassGuid: CValuesRef<*>?, ulProperty: UInt, Buffer: CValuesRef<*>?, ulLength: UInt, ulFlags: UInt, hMachine: Long): UInt = memScoped { CM_Set_Class_Registry_PropertyA(ClassGuid?.getPointer(this), ulProperty, Buffer?.getPointer(this), ulLength, ulFlags, hMachine) }

fun CM_Set_Class_Registry_PropertyW(ClassGuid: CPointer<*>?, ulProperty: UInt, Buffer: CPointer<*>?, ulLength: UInt, ulFlags: UInt, hMachine: Long): UInt = proc(procs, 559, "CFGMGR32.dll", "CM_Set_Class_Registry_PropertyW").toCPointer<CFunction<(Long, Int, Long, Int, Int, Long) -> Int>>()!!(address(ClassGuid), ulProperty.toInt(), address(Buffer), ulLength.toInt(), ulFlags.toInt(), hMachine).toUInt()

fun CM_Set_Class_Registry_PropertyW(ClassGuid: CValuesRef<*>?, ulProperty: UInt, Buffer: CValuesRef<*>?, ulLength: UInt, ulFlags: UInt, hMachine: Long): UInt = memScoped { CM_Set_Class_Registry_PropertyW(ClassGuid?.getPointer(this), ulProperty, Buffer?.getPointer(this), ulLength, ulFlags, hMachine) }

fun CMP_WaitNoPendingInstallEvents(dwTimeout: UInt): UInt = proc(procs, 560, "CFGMGR32.dll", "CMP_WaitNoPendingInstallEvents").toCPointer<CFunction<(Int) -> Int>>()!!(dwTimeout.toInt()).toUInt()

fun CM_Register_Notification(pFilter: CPointer<*>?, pContext: CPointer<*>?, pCallback: CPointer<*>?, pNotifyContext: CPointer<*>?): UInt = proc(procs, 561, "CFGMGR32.dll", "CM_Register_Notification").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(pFilter), address(pContext), address(pCallback), address(pNotifyContext)).toUInt()

fun CM_Register_Notification(pFilter: CValuesRef<*>?, pContext: CValuesRef<*>?, pCallback: CValuesRef<*>?, pNotifyContext: CValuesRef<*>?): UInt = memScoped { CM_Register_Notification(pFilter?.getPointer(this), pContext?.getPointer(this), pCallback?.getPointer(this), pNotifyContext?.getPointer(this)) }

fun CM_Unregister_Notification(NotifyContext: CPointer<*>?): UInt = proc(procs, 562, "CFGMGR32.dll", "CM_Unregister_Notification").toCPointer<CFunction<(Long) -> Int>>()!!(address(NotifyContext)).toUInt()

fun CM_Unregister_Notification(NotifyContext: CValuesRef<*>?): UInt = memScoped { CM_Unregister_Notification(NotifyContext?.getPointer(this)) }

fun CM_MapCrToWin32Err(CmReturnCode: UInt, DefaultErr: UInt): UInt = proc(procs, 563, "CFGMGR32.dll", "CM_MapCrToWin32Err").toCPointer<CFunction<(Int, Int) -> Int>>()!!(CmReturnCode.toInt(), DefaultErr.toInt()).toUInt()

fun UpdateDriverForPlugAndPlayDevicesA(hwndParent: CPointer<*>?, HardwareId: CPointer<*>?, FullInfPath: CPointer<*>?, InstallFlags: UInt, bRebootRequired: CPointer<*>?): Int = proc(procs, 564, "newdev.dll", "UpdateDriverForPlugAndPlayDevicesA").toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(hwndParent), address(HardwareId), address(FullInfPath), InstallFlags.toInt(), address(bRebootRequired))

fun UpdateDriverForPlugAndPlayDevicesA(hwndParent: CValuesRef<*>?, HardwareId: CValuesRef<*>?, FullInfPath: CValuesRef<*>?, InstallFlags: UInt, bRebootRequired: CValuesRef<*>?): Int = memScoped { UpdateDriverForPlugAndPlayDevicesA(hwndParent?.getPointer(this), HardwareId?.getPointer(this), FullInfPath?.getPointer(this), InstallFlags, bRebootRequired?.getPointer(this)) }

fun UpdateDriverForPlugAndPlayDevicesW(hwndParent: CPointer<*>?, HardwareId: CPointer<*>?, FullInfPath: CPointer<*>?, InstallFlags: UInt, bRebootRequired: CPointer<*>?): Int = proc(procs, 565, "newdev.dll", "UpdateDriverForPlugAndPlayDevicesW").toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(hwndParent), address(HardwareId), address(FullInfPath), InstallFlags.toInt(), address(bRebootRequired))

fun UpdateDriverForPlugAndPlayDevicesW(hwndParent: CValuesRef<*>?, HardwareId: CValuesRef<*>?, FullInfPath: CValuesRef<*>?, InstallFlags: UInt, bRebootRequired: CValuesRef<*>?): Int = memScoped { UpdateDriverForPlugAndPlayDevicesW(hwndParent?.getPointer(this), HardwareId?.getPointer(this), FullInfPath?.getPointer(this), InstallFlags, bRebootRequired?.getPointer(this)) }

fun DiInstallDevice(hwndParent: CPointer<*>?, DeviceInfoSet: Long, DeviceInfoData: CPointer<*>?, DriverInfoData: CPointer<*>?, Flags: UInt, NeedReboot: CPointer<*>?): Int = proc(procs, 566, "newdev.dll", "DiInstallDevice").toCPointer<CFunction<(Long, Long, Long, Long, Int, Long) -> Int>>()!!(address(hwndParent), DeviceInfoSet, address(DeviceInfoData), address(DriverInfoData), Flags.toInt(), address(NeedReboot))

fun DiInstallDevice(hwndParent: CValuesRef<*>?, DeviceInfoSet: Long, DeviceInfoData: CValuesRef<*>?, DriverInfoData: CValuesRef<*>?, Flags: UInt, NeedReboot: CValuesRef<*>?): Int = memScoped { DiInstallDevice(hwndParent?.getPointer(this), DeviceInfoSet, DeviceInfoData?.getPointer(this), DriverInfoData?.getPointer(this), Flags, NeedReboot?.getPointer(this)) }

fun DiInstallDriverW(hwndParent: CPointer<*>?, InfPath: CPointer<*>?, Flags: UInt, NeedReboot: CPointer<*>?): Int = proc(procs, 567, "newdev.dll", "DiInstallDriverW").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(hwndParent), address(InfPath), Flags.toInt(), address(NeedReboot))

fun DiInstallDriverW(hwndParent: CValuesRef<*>?, InfPath: CValuesRef<*>?, Flags: UInt, NeedReboot: CValuesRef<*>?): Int = memScoped { DiInstallDriverW(hwndParent?.getPointer(this), InfPath?.getPointer(this), Flags, NeedReboot?.getPointer(this)) }

fun DiInstallDriverA(hwndParent: CPointer<*>?, InfPath: CPointer<*>?, Flags: UInt, NeedReboot: CPointer<*>?): Int = proc(procs, 568, "newdev.dll", "DiInstallDriverA").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(hwndParent), address(InfPath), Flags.toInt(), address(NeedReboot))

fun DiInstallDriverA(hwndParent: CValuesRef<*>?, InfPath: CValuesRef<*>?, Flags: UInt, NeedReboot: CValuesRef<*>?): Int = memScoped { DiInstallDriverA(hwndParent?.getPointer(this), InfPath?.getPointer(this), Flags, NeedReboot?.getPointer(this)) }

fun DiUninstallDevice(hwndParent: CPointer<*>?, DeviceInfoSet: Long, DeviceInfoData: CPointer<*>?, Flags: UInt, NeedReboot: CPointer<*>?): Int = proc(procs, 569, "newdev.dll", "DiUninstallDevice").toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(hwndParent), DeviceInfoSet, address(DeviceInfoData), Flags.toInt(), address(NeedReboot))

fun DiUninstallDevice(hwndParent: CValuesRef<*>?, DeviceInfoSet: Long, DeviceInfoData: CValuesRef<*>?, Flags: UInt, NeedReboot: CValuesRef<*>?): Int = memScoped { DiUninstallDevice(hwndParent?.getPointer(this), DeviceInfoSet, DeviceInfoData?.getPointer(this), Flags, NeedReboot?.getPointer(this)) }

fun DiUninstallDriverW(hwndParent: CPointer<*>?, InfPath: CPointer<*>?, Flags: UInt, NeedReboot: CPointer<*>?): Int = proc(procs, 570, "newdev.dll", "DiUninstallDriverW").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(hwndParent), address(InfPath), Flags.toInt(), address(NeedReboot))

fun DiUninstallDriverW(hwndParent: CValuesRef<*>?, InfPath: CValuesRef<*>?, Flags: UInt, NeedReboot: CValuesRef<*>?): Int = memScoped { DiUninstallDriverW(hwndParent?.getPointer(this), InfPath?.getPointer(this), Flags, NeedReboot?.getPointer(this)) }

fun DiUninstallDriverA(hwndParent: CPointer<*>?, InfPath: CPointer<*>?, Flags: UInt, NeedReboot: CPointer<*>?): Int = proc(procs, 571, "newdev.dll", "DiUninstallDriverA").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(hwndParent), address(InfPath), Flags.toInt(), address(NeedReboot))

fun DiUninstallDriverA(hwndParent: CValuesRef<*>?, InfPath: CValuesRef<*>?, Flags: UInt, NeedReboot: CValuesRef<*>?): Int = memScoped { DiUninstallDriverA(hwndParent?.getPointer(this), InfPath?.getPointer(this), Flags, NeedReboot?.getPointer(this)) }

fun DiShowUpdateDevice(hwndParent: CPointer<*>?, DeviceInfoSet: Long, DeviceInfoData: CPointer<*>?, Flags: UInt, NeedReboot: CPointer<*>?): Int = proc(procs, 572, "newdev.dll", "DiShowUpdateDevice").toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(hwndParent), DeviceInfoSet, address(DeviceInfoData), Flags.toInt(), address(NeedReboot))

fun DiShowUpdateDevice(hwndParent: CValuesRef<*>?, DeviceInfoSet: Long, DeviceInfoData: CValuesRef<*>?, Flags: UInt, NeedReboot: CValuesRef<*>?): Int = memScoped { DiShowUpdateDevice(hwndParent?.getPointer(this), DeviceInfoSet, DeviceInfoData?.getPointer(this), Flags, NeedReboot?.getPointer(this)) }

fun DiRollbackDriver(DeviceInfoSet: Long, DeviceInfoData: CPointer<*>?, hwndParent: CPointer<*>?, Flags: UInt, NeedReboot: CPointer<*>?): Int = proc(procs, 573, "newdev.dll", "DiRollbackDriver").toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(DeviceInfoSet, address(DeviceInfoData), address(hwndParent), Flags.toInt(), address(NeedReboot))

fun DiRollbackDriver(DeviceInfoSet: Long, DeviceInfoData: CValuesRef<*>?, hwndParent: CValuesRef<*>?, Flags: UInt, NeedReboot: CValuesRef<*>?): Int = memScoped { DiRollbackDriver(DeviceInfoSet, DeviceInfoData?.getPointer(this), hwndParent?.getPointer(this), Flags, NeedReboot?.getPointer(this)) }

fun DiShowUpdateDriver(hwndParent: CPointer<*>?, FilePath: CPointer<*>?, Flags: UInt, NeedReboot: CPointer<*>?): Int = proc(procs, 574, "newdev.dll", "DiShowUpdateDriver").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(hwndParent), address(FilePath), Flags.toInt(), address(NeedReboot))

fun DiShowUpdateDriver(hwndParent: CValuesRef<*>?, FilePath: CValuesRef<*>?, Flags: UInt, NeedReboot: CValuesRef<*>?): Int = memScoped { DiShowUpdateDriver(hwndParent?.getPointer(this), FilePath?.getPointer(this), Flags, NeedReboot?.getPointer(this)) }

class BUSNUMBER_DES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 1)

    var BUSD_Count: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var BUSD_Type: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var BUSD_Flags: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var BUSD_Alloc_Base: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var BUSD_Alloc_End: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class BUSNUMBER_RANGE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 1)

    var BUSR_Min: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var BUSR_Max: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var BUSR_nBusNumbers: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var BUSR_Flags: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

class BUSNUMBER_RESOURCE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(36, 1)

    val BusNumber_Header: BUSNUMBER_DES get() = memberAt(0L)
    val BusNumber_Data: CPointer<BUSNUMBER_RANGE> get() = arrayMemberAt(20L)
}

class CABINET_INFO_A(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var CabinetPath: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var CabinetFile: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var DiskName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var SetId: UShort
        get() = memberAt<UShortVar>(24L).value
        set(value) {
            memberAt<UShortVar>(24L).value = value
        }
    var CabinetNumber: UShort
        get() = memberAt<UShortVar>(26L).value
        set(value) {
            memberAt<UShortVar>(26L).value = value
        }
}

class CABINET_INFO_W(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var CabinetPath: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var CabinetFile: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var DiskName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var SetId: UShort
        get() = memberAt<UShortVar>(24L).value
        set(value) {
            memberAt<UShortVar>(24L).value = value
        }
    var CabinetNumber: UShort
        get() = memberAt<UShortVar>(26L).value
        set(value) {
            memberAt<UShortVar>(26L).value = value
        }
}

typealias CM_CDFLAGS = UInt

const val CM_CDFLAGS_DRIVER: UInt = 0x1u

const val CM_CDFLAGS_ROOT_OWNED: UInt = 0x2u

const val CM_CDFLAGS_RESERVED: UInt = 0x4u

typealias CM_CDMASK = UInt

const val CM_CDMASK_DEVINST: UInt = 0x1u

const val CM_CDMASK_RESDES: UInt = 0x2u

const val CM_CDMASK_FLAGS: UInt = 0x4u

const val CM_CDMASK_DESCRIPTION: UInt = 0x8u

const val CM_CDMASK_VALID: UInt = 0xfu

typealias CM_DEVCAP = UInt

const val CM_DEVCAP_LOCKSUPPORTED: UInt = 0x1u

const val CM_DEVCAP_EJECTSUPPORTED: UInt = 0x2u

const val CM_DEVCAP_REMOVABLE: UInt = 0x4u

const val CM_DEVCAP_DOCKDEVICE: UInt = 0x8u

const val CM_DEVCAP_UNIQUEID: UInt = 0x10u

const val CM_DEVCAP_SILENTINSTALL: UInt = 0x20u

const val CM_DEVCAP_RAWDEVICEOK: UInt = 0x40u

const val CM_DEVCAP_SURPRISEREMOVALOK: UInt = 0x80u

const val CM_DEVCAP_HARDWAREDISABLED: UInt = 0x100u

const val CM_DEVCAP_NONDYNAMIC: UInt = 0x200u

const val CM_DEVCAP_SECUREDEVICE: UInt = 0x400u

typealias CM_DEVNODE_STATUS_FLAGS = UInt

const val DN_CHANGEABLE_FLAGS: UInt = 0x61bb62c0u

const val DN_ROOT_ENUMERATED: UInt = 0x1u

const val DN_DRIVER_LOADED: UInt = 0x2u

const val DN_ENUM_LOADED: UInt = 0x4u

const val DN_STARTED: UInt = 0x8u

const val DN_MANUAL: UInt = 0x10u

const val DN_NEED_TO_ENUM: UInt = 0x20u

const val DN_NOT_FIRST_TIME: UInt = 0x40u

const val DN_HARDWARE_ENUM: UInt = 0x80u

const val DN_LIAR: UInt = 0x100u

const val DN_HAS_MARK: UInt = 0x200u

const val DN_HAS_PROBLEM: UInt = 0x400u

const val DN_FILTERED: UInt = 0x800u

const val DN_MOVED: UInt = 0x1000u

const val DN_DISABLEABLE: UInt = 0x2000u

const val DN_REMOVABLE: UInt = 0x4000u

const val DN_PRIVATE_PROBLEM: UInt = 0x8000u

const val DN_MF_PARENT: UInt = 0x10000u

const val DN_MF_CHILD: UInt = 0x20000u

const val DN_WILL_BE_REMOVED: UInt = 0x40000u

const val DN_NOT_FIRST_TIMEE: UInt = 0x80000u

const val DN_STOP_FREE_RES: UInt = 0x100000u

const val DN_REBAL_CANDIDATE: UInt = 0x200000u

const val DN_BAD_PARTIAL: UInt = 0x400000u

const val DN_NT_ENUMERATOR: UInt = 0x800000u

const val DN_NT_DRIVER: UInt = 0x1000000u

const val DN_NEEDS_LOCKING: UInt = 0x2000000u

const val DN_ARM_WAKEUP: UInt = 0x4000000u

const val DN_APM_ENUMERATOR: UInt = 0x8000000u

const val DN_APM_DRIVER: UInt = 0x10000000u

const val DN_SILENT_INSTALL: UInt = 0x20000000u

const val DN_NO_SHOW_IN_DM: UInt = 0x40000000u

const val DN_BOOT_LOG_PROB: UInt = 0x80000000u

const val DN_NEED_RESTART: UInt = 0x100u

const val DN_DRIVER_BLOCKED: UInt = 0x40u

const val DN_LEGACY_DRIVER: UInt = 0x1000u

const val DN_CHILD_WITH_INVALID_ID: UInt = 0x200u

const val DN_DEVICE_DISCONNECTED: UInt = 0x2000000u

const val DN_QUERY_REMOVE_PENDING: UInt = 0x10000u

const val DN_QUERY_REMOVE_ACTIVE: UInt = 0x20000u

typealias CM_ENUMERATE_FLAGS = UInt

const val CM_ENUMERATE_CLASSES_INSTALLER: UInt = 0x0u

const val CM_ENUMERATE_CLASSES_INTERFACE: UInt = 0x1u

const val CM_ENUMERATE_CLASSES_BITS: UInt = 0x1u

typealias CM_GET_DEVICE_INTERFACE_LIST_FLAGS = UInt

const val CM_GET_DEVICE_INTERFACE_LIST_PRESENT: UInt = 0x0u

const val CM_GET_DEVICE_INTERFACE_LIST_ALL_DEVICES: UInt = 0x1u

const val CM_GET_DEVICE_INTERFACE_LIST_BITS: UInt = 0x1u

typealias CM_INSTALL_STATE = UInt

const val CM_INSTALL_STATE_INSTALLED: UInt = 0x0u

const val CM_INSTALL_STATE_NEEDS_REINSTALL: UInt = 0x1u

const val CM_INSTALL_STATE_FAILED_INSTALL: UInt = 0x2u

const val CM_INSTALL_STATE_FINISH_INSTALL: UInt = 0x3u

typealias CM_LOCATE_DEVNODE_FLAGS = UInt

const val CM_LOCATE_DEVNODE_NORMAL: UInt = 0x0u

const val CM_LOCATE_DEVNODE_PHANTOM: UInt = 0x1u

const val CM_LOCATE_DEVNODE_CANCELREMOVE: UInt = 0x2u

const val CM_LOCATE_DEVNODE_NOVALIDATION: UInt = 0x4u

const val CM_LOCATE_DEVNODE_BITS: UInt = 0x7u

typealias CM_LOG_CONF = UInt

const val BASIC_LOG_CONF: UInt = 0x0u

const val FILTERED_LOG_CONF: UInt = 0x1u

const val ALLOC_LOG_CONF: UInt = 0x2u

const val BOOT_LOG_CONF: UInt = 0x3u

const val FORCED_LOG_CONF: UInt = 0x4u

const val OVERRIDE_LOG_CONF: UInt = 0x5u

const val NUM_LOG_CONF: UInt = 0x6u

typealias CM_NOTIFY_ACTION = Int

const val CM_NOTIFY_ACTION_DEVICEINTERFACEARRIVAL: Int = 0

const val CM_NOTIFY_ACTION_DEVICEINTERFACEREMOVAL: Int = 1

const val CM_NOTIFY_ACTION_DEVICEQUERYREMOVE: Int = 2

const val CM_NOTIFY_ACTION_DEVICEQUERYREMOVEFAILED: Int = 3

const val CM_NOTIFY_ACTION_DEVICEREMOVEPENDING: Int = 4

const val CM_NOTIFY_ACTION_DEVICEREMOVECOMPLETE: Int = 5

const val CM_NOTIFY_ACTION_DEVICECUSTOMEVENT: Int = 6

const val CM_NOTIFY_ACTION_DEVICEINSTANCEENUMERATED: Int = 7

const val CM_NOTIFY_ACTION_DEVICEINSTANCESTARTED: Int = 8

const val CM_NOTIFY_ACTION_DEVICEINSTANCEREMOVED: Int = 9

const val CM_NOTIFY_ACTION_MAX: Int = 10

class CM_NOTIFY_EVENT_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(36, 4)

    class _u_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(28, 4)

        class _DeviceInterface_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(20, 4)

            val ClassGuid: GUID get() = memberAt(0L)
            val SymbolicLink: CPointer<UShortVar> get() = arrayMemberAt(16L)
        }

        class _DeviceHandle_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(28, 4)

            val EventGuid: GUID get() = memberAt(0L)
            var NameOffset: Int
                get() = memberAt<IntVar>(16L).value
                set(value) {
                    memberAt<IntVar>(16L).value = value
                }
            var DataSize: UInt
                get() = memberAt<UIntVar>(20L).value
                set(value) {
                    memberAt<UIntVar>(20L).value = value
                }
            val Data: CPointer<UByteVar> get() = arrayMemberAt(24L)
        }

        class _DeviceInstance_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(2, 2)

            val InstanceId: CPointer<UShortVar> get() = arrayMemberAt(0L)
        }

        val DeviceInterface: _DeviceInterface_e__Struct get() = memberAt(0L)
        val DeviceHandle: _DeviceHandle_e__Struct get() = memberAt(0L)
        val DeviceInstance: _DeviceInstance_e__Struct get() = memberAt(0L)
    }

    var FilterType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var Reserved: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val u: _u_e__Union get() = memberAt(8L)
}

class CM_NOTIFY_FILTER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(416, 8)

    class _u_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(400, 8)

        class _DeviceInterface_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(16, 4)

            val ClassGuid: GUID get() = memberAt(0L)
        }

        class _DeviceHandle_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(8, 8)

            var hTarget: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(0L).value
                set(value) {
                    memberAt<COpaquePointerVar>(0L).value = value
                }
        }

        class _DeviceInstance_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(400, 2)

            val InstanceId: CPointer<UShortVar> get() = arrayMemberAt(0L)
        }

        val DeviceInterface: _DeviceInterface_e__Struct get() = memberAt(0L)
        val DeviceHandle: _DeviceHandle_e__Struct get() = memberAt(0L)
        val DeviceInstance: _DeviceInstance_e__Struct get() = memberAt(0L)
    }

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var FilterType: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var Reserved: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    val u: _u_e__Union get() = memberAt(16L)
}

typealias CM_NOTIFY_FILTER_TYPE = Int

const val CM_NOTIFY_FILTER_TYPE_DEVICEINTERFACE: Int = 0

const val CM_NOTIFY_FILTER_TYPE_DEVICEHANDLE: Int = 1

const val CM_NOTIFY_FILTER_TYPE_DEVICEINSTANCE: Int = 2

const val CM_NOTIFY_FILTER_TYPE_MAX: Int = 3

typealias CM_PROB = UInt

const val CM_PROB_NOT_CONFIGURED: UInt = 0x1u

const val CM_PROB_DEVLOADER_FAILED: UInt = 0x2u

const val CM_PROB_OUT_OF_MEMORY: UInt = 0x3u

const val CM_PROB_ENTRY_IS_WRONG_TYPE: UInt = 0x4u

const val CM_PROB_LACKED_ARBITRATOR: UInt = 0x5u

const val CM_PROB_BOOT_CONFIG_CONFLICT: UInt = 0x6u

const val CM_PROB_FAILED_FILTER: UInt = 0x7u

const val CM_PROB_DEVLOADER_NOT_FOUND: UInt = 0x8u

const val CM_PROB_INVALID_DATA: UInt = 0x9u

const val CM_PROB_FAILED_START: UInt = 0xau

const val CM_PROB_LIAR: UInt = 0xbu

const val CM_PROB_NORMAL_CONFLICT: UInt = 0xcu

const val CM_PROB_NOT_VERIFIED: UInt = 0xdu

const val CM_PROB_NEED_RESTART: UInt = 0xeu

const val CM_PROB_REENUMERATION: UInt = 0xfu

const val CM_PROB_PARTIAL_LOG_CONF: UInt = 0x10u

const val CM_PROB_UNKNOWN_RESOURCE: UInt = 0x11u

const val CM_PROB_REINSTALL: UInt = 0x12u

const val CM_PROB_REGISTRY: UInt = 0x13u

const val CM_PROB_VXDLDR: UInt = 0x14u

const val CM_PROB_WILL_BE_REMOVED: UInt = 0x15u

const val CM_PROB_DISABLED: UInt = 0x16u

const val CM_PROB_DEVLOADER_NOT_READY: UInt = 0x17u

const val CM_PROB_DEVICE_NOT_THERE: UInt = 0x18u

const val CM_PROB_MOVED: UInt = 0x19u

const val CM_PROB_TOO_EARLY: UInt = 0x1au

const val CM_PROB_NO_VALID_LOG_CONF: UInt = 0x1bu

const val CM_PROB_FAILED_INSTALL: UInt = 0x1cu

const val CM_PROB_HARDWARE_DISABLED: UInt = 0x1du

const val CM_PROB_CANT_SHARE_IRQ: UInt = 0x1eu

const val CM_PROB_FAILED_ADD: UInt = 0x1fu

const val CM_PROB_DISABLED_SERVICE: UInt = 0x20u

const val CM_PROB_TRANSLATION_FAILED: UInt = 0x21u

const val CM_PROB_NO_SOFTCONFIG: UInt = 0x22u

const val CM_PROB_BIOS_TABLE: UInt = 0x23u

const val CM_PROB_IRQ_TRANSLATION_FAILED: UInt = 0x24u

const val CM_PROB_FAILED_DRIVER_ENTRY: UInt = 0x25u

const val CM_PROB_DRIVER_FAILED_PRIOR_UNLOAD: UInt = 0x26u

const val CM_PROB_DRIVER_FAILED_LOAD: UInt = 0x27u

const val CM_PROB_DRIVER_SERVICE_KEY_INVALID: UInt = 0x28u

const val CM_PROB_LEGACY_SERVICE_NO_DEVICES: UInt = 0x29u

const val CM_PROB_DUPLICATE_DEVICE: UInt = 0x2au

const val CM_PROB_FAILED_POST_START: UInt = 0x2bu

const val CM_PROB_HALTED: UInt = 0x2cu

const val CM_PROB_PHANTOM: UInt = 0x2du

const val CM_PROB_SYSTEM_SHUTDOWN: UInt = 0x2eu

const val CM_PROB_HELD_FOR_EJECT: UInt = 0x2fu

const val CM_PROB_DRIVER_BLOCKED: UInt = 0x30u

const val CM_PROB_REGISTRY_TOO_LARGE: UInt = 0x31u

const val CM_PROB_SETPROPERTIES_FAILED: UInt = 0x32u

const val CM_PROB_WAITING_ON_DEPENDENCY: UInt = 0x33u

const val CM_PROB_UNSIGNED_DRIVER: UInt = 0x34u

const val CM_PROB_USED_BY_DEBUGGER: UInt = 0x35u

const val CM_PROB_DEVICE_RESET: UInt = 0x36u

const val CM_PROB_CONSOLE_LOCKED: UInt = 0x37u

const val CM_PROB_NEED_CLASS_CONFIG: UInt = 0x38u

const val CM_PROB_GUEST_ASSIGNMENT_FAILED: UInt = 0x39u

typealias CM_REENUMERATE_FLAGS = UInt

const val CM_REENUMERATE_NORMAL: UInt = 0x0u

const val CM_REENUMERATE_SYNCHRONOUS: UInt = 0x1u

const val CM_REENUMERATE_RETRY_INSTALLATION: UInt = 0x2u

const val CM_REENUMERATE_ASYNCHRONOUS: UInt = 0x4u

const val CM_REENUMERATE_BITS: UInt = 0x7u

typealias CM_REMOVAL_POLICY = UInt

const val CM_REMOVAL_POLICY_EXPECT_NO_REMOVAL: UInt = 0x1u

const val CM_REMOVAL_POLICY_EXPECT_ORDERLY_REMOVAL: UInt = 0x2u

const val CM_REMOVAL_POLICY_EXPECT_SURPRISE_REMOVAL: UInt = 0x3u

typealias CM_RESTYPE = UInt

const val ResType_All: UInt = 0x0u

const val ResType_None: UInt = 0x0u

const val ResType_Mem: UInt = 0x1u

const val ResType_IO: UInt = 0x2u

const val ResType_DMA: UInt = 0x3u

const val ResType_IRQ: UInt = 0x4u

const val ResType_DoNotUse: UInt = 0x5u

const val ResType_BusNumber: UInt = 0x6u

const val ResType_MemLarge: UInt = 0x7u

const val ResType_MAX: UInt = 0x7u

const val ResType_Ignored_Bit: UInt = 0x8000u

const val ResType_ClassSpecific: UInt = 0xffffu

const val ResType_Reserved: UInt = 0x8000u

const val ResType_DevicePrivate: UInt = 0x8001u

const val ResType_PcCardConfig: UInt = 0x8002u

const val ResType_MfCardConfig: UInt = 0x8003u

const val ResType_Connection: UInt = 0x8004u

class COINSTALLER_CONTEXT_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var PostProcessing: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var InstallResult: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var PrivateData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

typealias CONFIGRET = UInt

const val CR_SUCCESS: UInt = 0x0u

const val CR_DEFAULT: UInt = 0x1u

const val CR_OUT_OF_MEMORY: UInt = 0x2u

const val CR_INVALID_POINTER: UInt = 0x3u

const val CR_INVALID_FLAG: UInt = 0x4u

const val CR_INVALID_DEVNODE: UInt = 0x5u

const val CR_INVALID_DEVINST: UInt = 0x5u

const val CR_INVALID_RES_DES: UInt = 0x6u

const val CR_INVALID_LOG_CONF: UInt = 0x7u

const val CR_INVALID_ARBITRATOR: UInt = 0x8u

const val CR_INVALID_NODELIST: UInt = 0x9u

const val CR_DEVNODE_HAS_REQS: UInt = 0xau

const val CR_DEVINST_HAS_REQS: UInt = 0xau

const val CR_INVALID_RESOURCEID: UInt = 0xbu

const val CR_DLVXD_NOT_FOUND: UInt = 0xcu

const val CR_NO_SUCH_DEVNODE: UInt = 0xdu

const val CR_NO_SUCH_DEVINST: UInt = 0xdu

const val CR_NO_MORE_LOG_CONF: UInt = 0xeu

const val CR_NO_MORE_RES_DES: UInt = 0xfu

const val CR_ALREADY_SUCH_DEVNODE: UInt = 0x10u

const val CR_ALREADY_SUCH_DEVINST: UInt = 0x10u

const val CR_INVALID_RANGE_LIST: UInt = 0x11u

const val CR_INVALID_RANGE: UInt = 0x12u

const val CR_FAILURE: UInt = 0x13u

const val CR_NO_SUCH_LOGICAL_DEV: UInt = 0x14u

const val CR_CREATE_BLOCKED: UInt = 0x15u

const val CR_NOT_SYSTEM_VM: UInt = 0x16u

const val CR_REMOVE_VETOED: UInt = 0x17u

const val CR_APM_VETOED: UInt = 0x18u

const val CR_INVALID_LOAD_TYPE: UInt = 0x19u

const val CR_BUFFER_SMALL: UInt = 0x1au

const val CR_NO_ARBITRATOR: UInt = 0x1bu

const val CR_NO_REGISTRY_HANDLE: UInt = 0x1cu

const val CR_REGISTRY_ERROR: UInt = 0x1du

const val CR_INVALID_DEVICE_ID: UInt = 0x1eu

const val CR_INVALID_DATA: UInt = 0x1fu

const val CR_INVALID_API: UInt = 0x20u

const val CR_DEVLOADER_NOT_READY: UInt = 0x21u

const val CR_NEED_RESTART: UInt = 0x22u

const val CR_NO_MORE_HW_PROFILES: UInt = 0x23u

const val CR_DEVICE_NOT_THERE: UInt = 0x24u

const val CR_NO_SUCH_VALUE: UInt = 0x25u

const val CR_WRONG_TYPE: UInt = 0x26u

const val CR_INVALID_PRIORITY: UInt = 0x27u

const val CR_NOT_DISABLEABLE: UInt = 0x28u

const val CR_FREE_RESOURCES: UInt = 0x29u

const val CR_QUERY_VETOED: UInt = 0x2au

const val CR_CANT_SHARE_IRQ: UInt = 0x2bu

const val CR_NO_DEPENDENT: UInt = 0x2cu

const val CR_SAME_RESOURCES: UInt = 0x2du

const val CR_NO_SUCH_REGISTRY_KEY: UInt = 0x2eu

const val CR_INVALID_MACHINENAME: UInt = 0x2fu

const val CR_REMOTE_COMM_FAILURE: UInt = 0x30u

const val CR_MACHINE_UNAVAILABLE: UInt = 0x31u

const val CR_NO_CM_SERVICES: UInt = 0x32u

const val CR_ACCESS_DENIED: UInt = 0x33u

const val CR_CALL_NOT_IMPLEMENTED: UInt = 0x34u

const val CR_INVALID_PROPERTY: UInt = 0x35u

const val CR_DEVICE_INTERFACE_ACTIVE: UInt = 0x36u

const val CR_NO_SUCH_DEVICE_INTERFACE: UInt = 0x37u

const val CR_INVALID_REFERENCE_STRING: UInt = 0x38u

const val CR_INVALID_CONFLICT_LIST: UInt = 0x39u

const val CR_INVALID_INDEX: UInt = 0x3au

const val CR_INVALID_STRUCTURE_SIZE: UInt = 0x3bu

const val NUM_CR_RESULTS: UInt = 0x3cu

class CONFLICT_DETAILS_A(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(288, 8)

    var CD_ulSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var CD_ulMask: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var CD_dnDevInst: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var CD_rdResDes: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var CD_ulFlags: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    val CD_szDescription: CPointer<ByteVar> get() = arrayMemberAt(28L)
}

class CONFLICT_DETAILS_W(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(552, 8)

    var CD_ulSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var CD_ulMask: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var CD_dnDevInst: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var CD_rdResDes: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var CD_ulFlags: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    val CD_szDescription: CPointer<UShortVar> get() = arrayMemberAt(28L)
}

class CONNECTION_DES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 1)

    var COND_Type: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var COND_Flags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var COND_Class: UByte
        get() = memberAt<UByteVar>(8L).value
        set(value) {
            memberAt<UByteVar>(8L).value = value
        }
    var COND_ClassType: UByte
        get() = memberAt<UByteVar>(9L).value
        set(value) {
            memberAt<UByteVar>(9L).value = value
        }
    var COND_Reserved1: UByte
        get() = memberAt<UByteVar>(10L).value
        set(value) {
            memberAt<UByteVar>(10L).value = value
        }
    var COND_Reserved2: UByte
        get() = memberAt<UByteVar>(11L).value
        set(value) {
            memberAt<UByteVar>(11L).value = value
        }
    var COND_Id: Long
        get() = memberAt<LongVar>(12L).value
        set(value) {
            memberAt<LongVar>(12L).value = value
        }
}

class CONNECTION_RESOURCE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 1)

    val Connection_Header: CONNECTION_DES get() = memberAt(0L)
}

class CS_DES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(33, 1)

    var CSD_SignatureLength: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var CSD_LegacyDataOffset: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var CSD_LegacyDataSize: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var CSD_Flags: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    val CSD_ClassGuid: GUID get() = memberAt(16L)
    val CSD_Signature: CPointer<UByteVar> get() = arrayMemberAt(32L)
}

class CS_RESOURCE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(33, 1)

    val CS_Header: CS_DES get() = memberAt(0L)
}

typealias DD_FLAGS = UInt

const val mDD_Width: UInt = 0x3u

const val fDD_BYTE: UInt = 0x0u

const val fDD_WORD: UInt = 0x1u

const val fDD_DWORD: UInt = 0x2u

const val fDD_BYTE_AND_WORD: UInt = 0x3u

const val mDD_BusMaster: UInt = 0x4u

const val fDD_NoBusMaster: UInt = 0x0u

const val fDD_BusMaster: UInt = 0x4u

const val mDD_Type: UInt = 0x18u

const val fDD_TypeStandard: UInt = 0x0u

const val fDD_TypeA: UInt = 0x8u

const val fDD_TypeB: UInt = 0x10u

const val fDD_TypeF: UInt = 0x18u

class DEVPRIVATE_DES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 1)

    var PD_Count: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var PD_Type: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var PD_Data1: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var PD_Data2: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var PD_Data3: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var PD_Flags: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
}

class DEVPRIVATE_RANGE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 1)

    var PR_Data1: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var PR_Data2: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var PR_Data3: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class DEVPRIVATE_RESOURCE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(36, 1)

    val PRV_Header: DEVPRIVATE_DES get() = memberAt(0L)
    val PRV_Data: CPointer<DEVPRIVATE_RANGE> get() = arrayMemberAt(24L)
}

typealias DIINSTALLDEVICE_FLAGS = UInt

const val DIIDFLAG_SHOWSEARCHUI: UInt = 0x1u

const val DIIDFLAG_NOFINISHINSTALLUI: UInt = 0x2u

const val DIIDFLAG_INSTALLNULLDRIVER: UInt = 0x4u

const val DIIDFLAG_INSTALLCOPYINFDRIVERS: UInt = 0x8u

const val DIIDFLAG_BITS: UInt = 0xfu

typealias DIINSTALLDRIVER_FLAGS = UInt

const val DIIRFLAG_BITS: UInt = 0x6au

const val DIIRFLAG_SYSTEM_BITS: UInt = 0x7fu

const val DIIRFLAG_INF_ALREADY_COPIED: UInt = 0x1u

const val DIIRFLAG_FORCE_INF: UInt = 0x2u

const val DIIRFLAG_HW_USING_THE_INF: UInt = 0x4u

const val DIIRFLAG_HOTPATCH: UInt = 0x8u

const val DIIRFLAG_NOBACKUP: UInt = 0x10u

const val DIIRFLAG_PRE_CONFIGURE_INF: UInt = 0x20u

const val DIIRFLAG_INSTALL_AS_SET: UInt = 0x40u

typealias DIROLLBACKDRIVER_FLAGS = UInt

const val ROLLBACK_FLAG_NO_UI: UInt = 0x1u

const val ROLLBACK_BITS: UInt = 0x1u

typealias DIUNINSTALLDRIVER_FLAGS = UInt

const val DIURFLAG_VALID: UInt = 0x3u

const val DIURFLAG_NO_REMOVE_INF: UInt = 0x1u

const val DIURFLAG_RESERVED: UInt = 0x2u

typealias DI_FUNCTION = UInt

const val DIF_SELECTDEVICE: UInt = 0x1u

const val DIF_INSTALLDEVICE: UInt = 0x2u

const val DIF_ASSIGNRESOURCES: UInt = 0x3u

const val DIF_PROPERTIES: UInt = 0x4u

const val DIF_REMOVE: UInt = 0x5u

const val DIF_FIRSTTIMESETUP: UInt = 0x6u

const val DIF_FOUNDDEVICE: UInt = 0x7u

const val DIF_SELECTCLASSDRIVERS: UInt = 0x8u

const val DIF_VALIDATECLASSDRIVERS: UInt = 0x9u

const val DIF_INSTALLCLASSDRIVERS: UInt = 0xau

const val DIF_CALCDISKSPACE: UInt = 0xbu

const val DIF_DESTROYPRIVATEDATA: UInt = 0xcu

const val DIF_VALIDATEDRIVER: UInt = 0xdu

const val DIF_DETECT: UInt = 0xfu

const val DIF_INSTALLWIZARD: UInt = 0x10u

const val DIF_DESTROYWIZARDDATA: UInt = 0x11u

const val DIF_PROPERTYCHANGE: UInt = 0x12u

const val DIF_ENABLECLASS: UInt = 0x13u

const val DIF_DETECTVERIFY: UInt = 0x14u

const val DIF_INSTALLDEVICEFILES: UInt = 0x15u

const val DIF_UNREMOVE: UInt = 0x16u

const val DIF_SELECTBESTCOMPATDRV: UInt = 0x17u

const val DIF_ALLOW_INSTALL: UInt = 0x18u

const val DIF_REGISTERDEVICE: UInt = 0x19u

const val DIF_NEWDEVICEWIZARD_PRESELECT: UInt = 0x1au

const val DIF_NEWDEVICEWIZARD_SELECT: UInt = 0x1bu

const val DIF_NEWDEVICEWIZARD_PREANALYZE: UInt = 0x1cu

const val DIF_NEWDEVICEWIZARD_POSTANALYZE: UInt = 0x1du

const val DIF_NEWDEVICEWIZARD_FINISHINSTALL: UInt = 0x1eu

const val DIF_UNUSED1: UInt = 0x1fu

const val DIF_INSTALLINTERFACES: UInt = 0x20u

const val DIF_DETECTCANCEL: UInt = 0x21u

const val DIF_REGISTER_COINSTALLERS: UInt = 0x22u

const val DIF_ADDPROPERTYPAGE_ADVANCED: UInt = 0x23u

const val DIF_ADDPROPERTYPAGE_BASIC: UInt = 0x24u

const val DIF_RESERVED1: UInt = 0x25u

const val DIF_TROUBLESHOOTER: UInt = 0x26u

const val DIF_POWERMESSAGEWAKE: UInt = 0x27u

const val DIF_ADDREMOTEPROPERTYPAGE_ADVANCED: UInt = 0x28u

const val DIF_UPDATEDRIVER_UI: UInt = 0x29u

const val DIF_FINISHINSTALL_ACTION: UInt = 0x2au

const val DIF_RESERVED2: UInt = 0x30u

const val DIF_MOVEDEVICE: UInt = 0xeu

class DMA_DES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 1)

    var DD_Count: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var DD_Type: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var DD_Flags: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var DD_Alloc_Chan: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

class DMA_RANGE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 1)

    var DR_Min: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var DR_Max: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var DR_Flags: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class DMA_RESOURCE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(28, 1)

    val DMA_Header: DMA_DES get() = memberAt(0L)
    val DMA_Data: CPointer<DMA_RANGE> get() = arrayMemberAt(16L)
}

class FILEPATHS_A(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var Target: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var Source: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var Win32Error: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
}

class FILEPATHS_SIGNERINFO_A(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var Target: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var Source: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var Win32Error: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var DigitalSigner: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var Version: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var CatalogFile: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
}

class FILEPATHS_SIGNERINFO_W(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var Target: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var Source: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var Win32Error: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var DigitalSigner: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var Version: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var CatalogFile: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
}

class FILEPATHS_W(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var Target: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var Source: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var Win32Error: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
}

typealias FILE_COMPRESSION_TYPE = UInt

const val FILE_COMPRESSION_NONE: UInt = 0x0u

const val FILE_COMPRESSION_WINLZA: UInt = 0x1u

const val FILE_COMPRESSION_MSZIP: UInt = 0x2u

const val FILE_COMPRESSION_NTCAB: UInt = 0x3u

class FILE_IN_CABINET_INFO_A(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(288, 8)

    var NameInCabinet: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var FileSize: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var Win32Error: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var DosDate: UShort
        get() = memberAt<UShortVar>(16L).value
        set(value) {
            memberAt<UShortVar>(16L).value = value
        }
    var DosTime: UShort
        get() = memberAt<UShortVar>(18L).value
        set(value) {
            memberAt<UShortVar>(18L).value = value
        }
    var DosAttribs: UShort
        get() = memberAt<UShortVar>(20L).value
        set(value) {
            memberAt<UShortVar>(20L).value = value
        }
    val FullTargetName: CPointer<ByteVar> get() = arrayMemberAt(22L)
}

class FILE_IN_CABINET_INFO_W(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(544, 8)

    var NameInCabinet: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var FileSize: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var Win32Error: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var DosDate: UShort
        get() = memberAt<UShortVar>(16L).value
        set(value) {
            memberAt<UShortVar>(16L).value = value
        }
    var DosTime: UShort
        get() = memberAt<UShortVar>(18L).value
        set(value) {
            memberAt<UShortVar>(18L).value = value
        }
    var DosAttribs: UShort
        get() = memberAt<UShortVar>(20L).value
        set(value) {
            memberAt<UShortVar>(20L).value = value
        }
    val FullTargetName: CPointer<UShortVar> get() = arrayMemberAt(22L)
}

typealias HCMNOTIFICATION = COpaquePointer?

typealias HDEVINFO = Long

class HWPROFILEINFO_A(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(88, 1)

    var HWPI_ulHWProfile: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val HWPI_szFriendlyName: CPointer<ByteVar> get() = arrayMemberAt(4L)
    var HWPI_dwFlags: UInt
        get() = memberAt<UIntVar>(84L).value
        set(value) {
            memberAt<UIntVar>(84L).value = value
        }
}

class HWPROFILEINFO_W(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(168, 1)

    var HWPI_ulHWProfile: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val HWPI_szFriendlyName: CPointer<UShortVar> get() = arrayMemberAt(4L)
    var HWPI_dwFlags: UInt
        get() = memberAt<UIntVar>(164L).value
        set(value) {
            memberAt<UIntVar>(164L).value = value
        }
}

class INFCONTEXT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var Inf: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var CurrentInf: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var Section: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var Line: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
}

typealias INF_STYLE = UInt

const val INF_STYLE_NONE: UInt = 0x0u

const val INF_STYLE_OLDNT: UInt = 0x1u

const val INF_STYLE_WIN4: UInt = 0x2u

const val INF_STYLE_CACHE_ENABLE: UInt = 0x10u

const val INF_STYLE_CACHE_DISABLE: UInt = 0x20u

const val INF_STYLE_CACHE_IGNORE: UInt = 0x40u

typealias IOD_DESFLAGS = UInt

const val fIOD_PortType: UInt = 0x1u

const val fIOD_Memory: UInt = 0x0u

const val fIOD_IO: UInt = 0x1u

const val fIOD_DECODE: UInt = 0xfcu

const val fIOD_10_BIT_DECODE: UInt = 0x4u

const val fIOD_12_BIT_DECODE: UInt = 0x8u

const val fIOD_16_BIT_DECODE: UInt = 0x10u

const val fIOD_POSITIVE_DECODE: UInt = 0x20u

const val fIOD_PASSIVE_DECODE: UInt = 0x40u

const val fIOD_WINDOW_DECODE: UInt = 0x80u

const val fIOD_PORT_BAR: UInt = 0x100u

class IO_DES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(28, 1)

    var IOD_Count: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var IOD_Type: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var IOD_Alloc_Base: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var IOD_Alloc_End: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var IOD_DesFlags: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
}

class IO_RANGE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 1)

    var IOR_Align: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var IOR_nPorts: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var IOR_Min: ULong
        get() = memberAt<ULongVar>(12L).value
        set(value) {
            memberAt<ULongVar>(12L).value = value
        }
    var IOR_Max: ULong
        get() = memberAt<ULongVar>(20L).value
        set(value) {
            memberAt<ULongVar>(20L).value = value
        }
    var IOR_RangeFlags: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var IOR_Alias: ULong
        get() = memberAt<ULongVar>(32L).value
        set(value) {
            memberAt<ULongVar>(32L).value = value
        }
}

class IO_RESOURCE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(68, 1)

    val IO_Header: IO_DES get() = memberAt(0L)
    val IO_Data: CPointer<IO_RANGE> get() = arrayMemberAt(28L)
}

typealias IRQD_FLAGS = UInt

const val mIRQD_Share: UInt = 0x1u

const val fIRQD_Exclusive: UInt = 0x0u

const val fIRQD_Share: UInt = 0x1u

const val fIRQD_Share_Bit: UInt = 0x0u

const val fIRQD_Level_Bit: UInt = 0x1u

const val mIRQD_Edge_Level: UInt = 0x2u

const val fIRQD_Level: UInt = 0x0u

const val fIRQD_Edge: UInt = 0x2u

class IRQ_DES_32(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 1)

    var IRQD_Count: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var IRQD_Type: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var IRQD_Flags: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var IRQD_Alloc_Num: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var IRQD_Affinity: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class IRQ_DES_64(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 1)

    var IRQD_Count: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var IRQD_Type: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var IRQD_Flags: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var IRQD_Alloc_Num: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var IRQD_Affinity: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
}

class IRQ_RANGE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 1)

    var IRQR_Min: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var IRQR_Max: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var IRQR_Flags: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class IRQ_RESOURCE_32(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 1)

    val IRQ_Header: IRQ_DES_32 get() = memberAt(0L)
    val IRQ_Data: CPointer<IRQ_RANGE> get() = arrayMemberAt(20L)
}

class IRQ_RESOURCE_64(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(36, 1)

    val IRQ_Header: IRQ_DES_64 get() = memberAt(0L)
    val IRQ_Data: CPointer<IRQ_RANGE> get() = arrayMemberAt(24L)
}

typealias MD_FLAGS = UInt

const val mMD_MemoryType: UInt = 0x1u

const val fMD_MemoryType: UInt = 0x1u

const val fMD_ROM: UInt = 0x0u

const val fMD_RAM: UInt = 0x1u

const val mMD_32_24: UInt = 0x2u

const val fMD_32_24: UInt = 0x2u

const val fMD_24: UInt = 0x0u

const val fMD_32: UInt = 0x2u

const val mMD_Prefetchable: UInt = 0x4u

const val fMD_Prefetchable: UInt = 0x4u

const val fMD_Pref: UInt = 0x4u

const val fMD_PrefetchDisallowed: UInt = 0x0u

const val fMD_PrefetchAllowed: UInt = 0x4u

const val mMD_Readable: UInt = 0x8u

const val fMD_Readable: UInt = 0x8u

const val fMD_ReadAllowed: UInt = 0x0u

const val fMD_ReadDisallowed: UInt = 0x8u

const val mMD_CombinedWrite: UInt = 0x10u

const val fMD_CombinedWrite: UInt = 0x10u

const val fMD_CombinedWriteDisallowed: UInt = 0x0u

const val fMD_CombinedWriteAllowed: UInt = 0x10u

const val mMD_Cacheable: UInt = 0x20u

const val fMD_NonCacheable: UInt = 0x0u

const val fMD_Cacheable: UInt = 0x20u

const val fMD_WINDOW_DECODE: UInt = 0x40u

const val fMD_MEMORY_BAR: UInt = 0x80u

class MEM_DES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 1)

    var MD_Count: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var MD_Type: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var MD_Alloc_Base: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var MD_Alloc_End: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var MD_Flags: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var MD_Reserved: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
}

class MEM_LARGE_DES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 1)

    var MLD_Count: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var MLD_Type: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var MLD_Alloc_Base: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var MLD_Alloc_End: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var MLD_Flags: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var MLD_Reserved: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
}

class MEM_LARGE_RANGE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 1)

    var MLR_Align: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var MLR_nBytes: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var MLR_Min: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var MLR_Max: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
    var MLR_Flags: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var MLR_Reserved: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
}

class MEM_LARGE_RESOURCE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 1)

    val MEM_LARGE_Header: MEM_LARGE_DES get() = memberAt(0L)
    val MEM_LARGE_Data: CPointer<MEM_LARGE_RANGE> get() = arrayMemberAt(32L)
}

class MEM_RANGE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(36, 1)

    var MR_Align: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var MR_nBytes: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var MR_Min: ULong
        get() = memberAt<ULongVar>(12L).value
        set(value) {
            memberAt<ULongVar>(12L).value = value
        }
    var MR_Max: ULong
        get() = memberAt<ULongVar>(20L).value
        set(value) {
            memberAt<ULongVar>(20L).value = value
        }
    var MR_Flags: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var MR_Reserved: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
}

class MEM_RESOURCE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(68, 1)

    val MEM_Header: MEM_DES get() = memberAt(0L)
    val MEM_Data: CPointer<MEM_RANGE> get() = arrayMemberAt(32L)
}

class MFCARD_DES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 1)

    var PMF_Count: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var PMF_Type: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var PMF_Flags: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var PMF_ConfigOptions: UByte
        get() = memberAt<UByteVar>(12L).value
        set(value) {
            memberAt<UByteVar>(12L).value = value
        }
    var PMF_IoResourceIndex: UByte
        get() = memberAt<UByteVar>(13L).value
        set(value) {
            memberAt<UByteVar>(13L).value = value
        }
    val PMF_Reserved: CPointer<UByteVar> get() = arrayMemberAt(14L)
    var PMF_ConfigRegisterBase: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class MFCARD_RESOURCE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 1)

    val MfCard_Header: MFCARD_DES get() = memberAt(0L)
}

typealias OEM_SOURCE_MEDIA_TYPE = UInt

const val SPOST_NONE: UInt = 0x0u

const val SPOST_PATH: UInt = 0x1u

const val SPOST_URL: UInt = 0x2u

class PCCARD_DES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(38, 1)

    var PCD_Count: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var PCD_Type: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var PCD_Flags: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var PCD_ConfigIndex: UByte
        get() = memberAt<UByteVar>(12L).value
        set(value) {
            memberAt<UByteVar>(12L).value = value
        }
    val PCD_Reserved: CPointer<UByteVar> get() = arrayMemberAt(13L)
    var PCD_MemoryCardBase1: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var PCD_MemoryCardBase2: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    val PCD_MemoryCardBase: CPointer<UIntVar> get() = arrayMemberAt(24L)
    val PCD_MemoryFlags: CPointer<UShortVar> get() = arrayMemberAt(32L)
    val PCD_IoFlags: CPointer<UByteVar> get() = arrayMemberAt(36L)
}

class PCCARD_RESOURCE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(38, 1)

    val PcCard_Header: PCCARD_DES get() = memberAt(0L)
}

typealias PCD_FLAGS = UInt

const val mPCD_IO_8_16: UInt = 0x1u

const val fPCD_IO_8: UInt = 0x0u

const val fPCD_IO_16: UInt = 0x1u

const val mPCD_MEM_8_16: UInt = 0x2u

const val fPCD_MEM_8: UInt = 0x0u

const val fPCD_MEM_16: UInt = 0x2u

const val mPCD_MEM_A_C: UInt = 0xcu

const val fPCD_MEM1_A: UInt = 0x4u

const val fPCD_MEM2_A: UInt = 0x8u

const val fPCD_IO_ZW_8: UInt = 0x10u

const val fPCD_IO_SRC_16: UInt = 0x20u

const val fPCD_IO_WS_16: UInt = 0x40u

const val mPCD_MEM_WS: UInt = 0x300u

const val fPCD_MEM_WS_ONE: UInt = 0x100u

const val fPCD_MEM_WS_TWO: UInt = 0x200u

const val fPCD_MEM_WS_THREE: UInt = 0x300u

const val fPCD_MEM_A: UInt = 0x4u

const val fPCD_ATTRIBUTES_PER_WINDOW: UInt = 0x8000u

const val fPCD_IO1_16: UInt = 0x10000u

const val fPCD_IO1_ZW_8: UInt = 0x20000u

const val fPCD_IO1_SRC_16: UInt = 0x40000u

const val fPCD_IO1_WS_16: UInt = 0x80000u

const val fPCD_IO2_16: UInt = 0x100000u

const val fPCD_IO2_ZW_8: UInt = 0x200000u

const val fPCD_IO2_SRC_16: UInt = 0x400000u

const val fPCD_IO2_WS_16: UInt = 0x800000u

const val mPCD_MEM1_WS: UInt = 0x3000000u

const val fPCD_MEM1_WS_ONE: UInt = 0x1000000u

const val fPCD_MEM1_WS_TWO: UInt = 0x2000000u

const val fPCD_MEM1_WS_THREE: UInt = 0x3000000u

const val fPCD_MEM1_16: UInt = 0x4000000u

const val mPCD_MEM2_WS: UInt = 0x30000000u

const val fPCD_MEM2_WS_ONE: UInt = 0x10000000u

const val fPCD_MEM2_WS_TWO: UInt = 0x20000000u

const val fPCD_MEM2_WS_THREE: UInt = 0x30000000u

const val fPCD_MEM2_16: UInt = 0x40000000u

typealias PMF_FLAGS = UInt

const val fPMF_AUDIO_ENABLE: UInt = 0x8u

typealias PNP_VETO_TYPE = Int

const val PNP_VetoTypeUnknown: Int = 0

const val PNP_VetoLegacyDevice: Int = 1

const val PNP_VetoPendingClose: Int = 2

const val PNP_VetoWindowsApp: Int = 3

const val PNP_VetoWindowsService: Int = 4

const val PNP_VetoOutstandingOpen: Int = 5

const val PNP_VetoDevice: Int = 6

const val PNP_VetoDriver: Int = 7

const val PNP_VetoIllegalDeviceRequest: Int = 8

const val PNP_VetoInsufficientPower: Int = 9

const val PNP_VetoNonDisableable: Int = 10

const val PNP_VetoLegacyDriver: Int = 11

const val PNP_VetoInsufficientRights: Int = 12

const val PNP_VetoAlreadyRemoved: Int = 13

typealias SETUPSCANFILEQUEUE_FLAGS = UInt

const val SPQ_SCAN_FILE_PRESENCE: UInt = 0x1u

const val SPQ_SCAN_FILE_VALIDITY: UInt = 0x2u

const val SPQ_SCAN_USE_CALLBACK: UInt = 0x4u

const val SPQ_SCAN_USE_CALLBACKEX: UInt = 0x8u

const val SPQ_SCAN_INFORM_USER: UInt = 0x10u

const val SPQ_SCAN_PRUNE_COPY_QUEUE: UInt = 0x20u

const val SPQ_SCAN_USE_CALLBACK_SIGNERINFO: UInt = 0x40u

const val SPQ_SCAN_PRUNE_DELREN: UInt = 0x80u

const val SPQ_SCAN_FILE_PRESENCE_WITHOUT_SOURCE: UInt = 0x100u

const val SPQ_SCAN_FILE_COMPARISON: UInt = 0x200u

const val SPQ_SCAN_ACTIVATE_DRP: UInt = 0x400u

const val SPQ_SCAN_USE_OEM_CATALOGS: UInt = 0x800u

typealias SETUP_DI_DEVICE_CONFIGURATION_FLAGS = UInt

const val CONFIGFLAG_DISABLED: UInt = 0x1u

const val CONFIGFLAG_REMOVED: UInt = 0x2u

const val CONFIGFLAG_MANUAL_INSTALL: UInt = 0x4u

const val CONFIGFLAG_IGNORE_BOOT_LC: UInt = 0x8u

const val CONFIGFLAG_NET_BOOT: UInt = 0x10u

const val CONFIGFLAG_REINSTALL: UInt = 0x20u

const val CONFIGFLAG_FAILEDINSTALL: UInt = 0x40u

const val CONFIGFLAG_CANTSTOPACHILD: UInt = 0x80u

const val CONFIGFLAG_OKREMOVEROM: UInt = 0x100u

const val CONFIGFLAG_NOREMOVEEXIT: UInt = 0x200u

const val CONFIGFLAG_FINISH_INSTALL: UInt = 0x400u

const val CONFIGFLAG_NEEDS_FORCED_CONFIG: UInt = 0x800u

const val CONFIGFLAG_NETBOOT_CARD: UInt = 0x1000u

const val CONFIGFLAG_PARTIAL_LOG_CONF: UInt = 0x2000u

const val CONFIGFLAG_SUPPRESS_SURPRISE: UInt = 0x4000u

const val CONFIGFLAG_VERIFY_HARDWARE: UInt = 0x8000u

const val CONFIGFLAG_FINISHINSTALL_UI: UInt = 0x10000u

const val CONFIGFLAG_FINISHINSTALL_ACTION: UInt = 0x20000u

const val CONFIGFLAG_BOOT_DEVICE: UInt = 0x40000u

const val CONFIGFLAG_NEEDS_CLASS_CONFIG: UInt = 0x80000u

typealias SETUP_DI_DEVICE_CREATION_FLAGS = UInt

const val DICD_GENERATE_ID: UInt = 0x1u

const val DICD_INHERIT_CLASSDRVS: UInt = 0x2u

typealias SETUP_DI_DEVICE_INSTALL_FLAGS = UInt

const val DI_SHOWOEM: UInt = 0x1u

const val DI_SHOWCOMPAT: UInt = 0x2u

const val DI_SHOWCLASS: UInt = 0x4u

const val DI_SHOWALL: UInt = 0x7u

const val DI_NOVCP: UInt = 0x8u

const val DI_DIDCOMPAT: UInt = 0x10u

const val DI_DIDCLASS: UInt = 0x20u

const val DI_AUTOASSIGNRES: UInt = 0x40u

const val DI_NEEDRESTART: UInt = 0x80u

const val DI_NEEDREBOOT: UInt = 0x100u

const val DI_NOBROWSE: UInt = 0x200u

const val DI_MULTMFGS: UInt = 0x400u

const val DI_DISABLED: UInt = 0x800u

const val DI_GENERALPAGE_ADDED: UInt = 0x1000u

const val DI_RESOURCEPAGE_ADDED: UInt = 0x2000u

const val DI_PROPERTIES_CHANGE: UInt = 0x4000u

const val DI_INF_IS_SORTED: UInt = 0x8000u

const val DI_ENUMSINGLEINF: UInt = 0x10000u

const val DI_DONOTCALLCONFIGMG: UInt = 0x20000u

const val DI_INSTALLDISABLED: UInt = 0x40000u

const val DI_COMPAT_FROM_CLASS: UInt = 0x80000u

const val DI_CLASSINSTALLPARAMS: UInt = 0x100000u

const val DI_NODI_DEFAULTACTION: UInt = 0x200000u

const val DI_QUIETINSTALL: UInt = 0x800000u

const val DI_NOFILECOPY: UInt = 0x1000000u

const val DI_FORCECOPY: UInt = 0x2000000u

const val DI_DRIVERPAGE_ADDED: UInt = 0x4000000u

const val DI_USECI_SELECTSTRINGS: UInt = 0x8000000u

const val DI_OVERRIDE_INFFLAGS: UInt = 0x10000000u

const val DI_PROPS_NOCHANGEUSAGE: UInt = 0x20000000u

const val DI_NOSELECTICONS: UInt = 0x40000000u

const val DI_NOWRITE_IDS: UInt = 0x80000000u

const val DI_UNREMOVEDEVICE_CONFIGSPECIFIC: UInt = 0x2u

typealias SETUP_DI_DEVICE_INSTALL_FLAGS_EX = UInt

const val DI_FLAGSEX_RESERVED2: UInt = 0x1u

const val DI_FLAGSEX_RESERVED3: UInt = 0x2u

const val DI_FLAGSEX_CI_FAILED: UInt = 0x4u

const val DI_FLAGSEX_FINISHINSTALL_ACTION: UInt = 0x8u

const val DI_FLAGSEX_DIDINFOLIST: UInt = 0x10u

const val DI_FLAGSEX_DIDCOMPATINFO: UInt = 0x20u

const val DI_FLAGSEX_FILTERCLASSES: UInt = 0x40u

const val DI_FLAGSEX_SETFAILEDINSTALL: UInt = 0x80u

const val DI_FLAGSEX_DEVICECHANGE: UInt = 0x100u

const val DI_FLAGSEX_ALWAYSWRITEIDS: UInt = 0x200u

const val DI_FLAGSEX_PROPCHANGE_PENDING: UInt = 0x400u

const val DI_FLAGSEX_ALLOWEXCLUDEDDRVS: UInt = 0x800u

const val DI_FLAGSEX_NOUIONQUERYREMOVE: UInt = 0x1000u

const val DI_FLAGSEX_USECLASSFORCOMPAT: UInt = 0x2000u

const val DI_FLAGSEX_RESERVED4: UInt = 0x4000u

const val DI_FLAGSEX_NO_DRVREG_MODIFY: UInt = 0x8000u

const val DI_FLAGSEX_IN_SYSTEM_SETUP: UInt = 0x10000u

const val DI_FLAGSEX_INET_DRIVER: UInt = 0x20000u

const val DI_FLAGSEX_APPENDDRIVERLIST: UInt = 0x40000u

const val DI_FLAGSEX_PREINSTALLBACKUP: UInt = 0x80000u

const val DI_FLAGSEX_BACKUPONREPLACE: UInt = 0x100000u

const val DI_FLAGSEX_DRIVERLIST_FROM_URL: UInt = 0x200000u

const val DI_FLAGSEX_RESERVED1: UInt = 0x400000u

const val DI_FLAGSEX_EXCLUDE_OLD_INET_DRIVERS: UInt = 0x800000u

const val DI_FLAGSEX_POWERPAGE_ADDED: UInt = 0x1000000u

const val DI_FLAGSEX_FILTERSIMILARDRIVERS: UInt = 0x2000000u

const val DI_FLAGSEX_INSTALLEDDRIVER: UInt = 0x4000000u

const val DI_FLAGSEX_NO_CLASSLIST_NODE_MERGE: UInt = 0x8000000u

const val DI_FLAGSEX_ALTPLATFORM_DRVSEARCH: UInt = 0x10000000u

const val DI_FLAGSEX_RESTART_DEVICE_ONLY: UInt = 0x20000000u

const val DI_FLAGSEX_RECURSIVESEARCH: UInt = 0x40000000u

const val DI_FLAGSEX_SEARCH_PUBLISHED_INFS: UInt = 0x80000000u

typealias SETUP_DI_DRIVER_INSTALL_FLAGS = UInt

const val DNF_DUPDESC: UInt = 0x1u

const val DNF_OLDDRIVER: UInt = 0x2u

const val DNF_EXCLUDEFROMLIST: UInt = 0x4u

const val DNF_NODRIVER: UInt = 0x8u

const val DNF_LEGACYINF: UInt = 0x10u

const val DNF_CLASS_DRIVER: UInt = 0x20u

const val DNF_COMPATIBLE_DRIVER: UInt = 0x40u

const val DNF_INET_DRIVER: UInt = 0x80u

const val DNF_UNUSED1: UInt = 0x100u

const val DNF_UNUSED2: UInt = 0x200u

const val DNF_OLD_INET_DRIVER: UInt = 0x400u

const val DNF_BAD_DRIVER: UInt = 0x800u

const val DNF_DUPPROVIDER: UInt = 0x1000u

const val DNF_INF_IS_SIGNED: UInt = 0x2000u

const val DNF_OEM_F6_INF: UInt = 0x4000u

const val DNF_DUPDRIVERVER: UInt = 0x8000u

const val DNF_BASIC_DRIVER: UInt = 0x10000u

const val DNF_AUTHENTICODE_SIGNED: UInt = 0x20000u

const val DNF_INSTALLEDDRIVER: UInt = 0x40000u

const val DNF_ALWAYSEXCLUDEFROMLIST: UInt = 0x80000u

const val DNF_INBOX_DRIVER: UInt = 0x100000u

const val DNF_REQUESTADDITIONALSOFTWARE: UInt = 0x200000u

const val DNF_UNUSED_22: UInt = 0x400000u

const val DNF_UNUSED_23: UInt = 0x800000u

const val DNF_UNUSED_24: UInt = 0x1000000u

const val DNF_UNUSED_25: UInt = 0x2000000u

const val DNF_UNUSED_26: UInt = 0x4000000u

const val DNF_UNUSED_27: UInt = 0x8000000u

const val DNF_UNUSED_28: UInt = 0x10000000u

const val DNF_UNUSED_29: UInt = 0x20000000u

const val DNF_UNUSED_30: UInt = 0x40000000u

const val DNF_UNUSED_31: UInt = 0x80000000u

typealias SETUP_DI_DRIVER_TYPE = UInt

const val SPDIT_CLASSDRIVER: UInt = 0x1u

const val SPDIT_COMPATDRIVER: UInt = 0x2u

typealias SETUP_DI_GET_CLASS_DEVS_FLAGS = UInt

const val DIGCF_DEFAULT: UInt = 0x1u

const val DIGCF_PRESENT: UInt = 0x2u

const val DIGCF_ALLCLASSES: UInt = 0x4u

const val DIGCF_PROFILE: UInt = 0x8u

const val DIGCF_DEVICEINTERFACE: UInt = 0x10u

const val DIGCF_INTERFACEDEVICE: UInt = 0x10u

typealias SETUP_DI_PROPERTY_CHANGE_SCOPE = UInt

const val DICS_FLAG_GLOBAL: UInt = 0x1u

const val DICS_FLAG_CONFIGSPECIFIC: UInt = 0x2u

const val DICS_FLAG_CONFIGGENERAL: UInt = 0x4u

typealias SETUP_DI_REGISTRY_PROPERTY = UInt

const val SPDRP_DEVICEDESC: UInt = 0x0u

const val SPDRP_HARDWAREID: UInt = 0x1u

const val SPDRP_COMPATIBLEIDS: UInt = 0x2u

const val SPDRP_UNUSED0: UInt = 0x3u

const val SPDRP_SERVICE: UInt = 0x4u

const val SPDRP_UNUSED1: UInt = 0x5u

const val SPDRP_UNUSED2: UInt = 0x6u

const val SPDRP_CLASS: UInt = 0x7u

const val SPDRP_CLASSGUID: UInt = 0x8u

const val SPDRP_DRIVER: UInt = 0x9u

const val SPDRP_CONFIGFLAGS: UInt = 0xau

const val SPDRP_MFG: UInt = 0xbu

const val SPDRP_FRIENDLYNAME: UInt = 0xcu

const val SPDRP_LOCATION_INFORMATION: UInt = 0xdu

const val SPDRP_PHYSICAL_DEVICE_OBJECT_NAME: UInt = 0xeu

const val SPDRP_CAPABILITIES: UInt = 0xfu

const val SPDRP_UI_NUMBER: UInt = 0x10u

const val SPDRP_UPPERFILTERS: UInt = 0x11u

const val SPDRP_LOWERFILTERS: UInt = 0x12u

const val SPDRP_BUSTYPEGUID: UInt = 0x13u

const val SPDRP_LEGACYBUSTYPE: UInt = 0x14u

const val SPDRP_BUSNUMBER: UInt = 0x15u

const val SPDRP_ENUMERATOR_NAME: UInt = 0x16u

const val SPDRP_SECURITY: UInt = 0x17u

const val SPDRP_SECURITY_SDS: UInt = 0x18u

const val SPDRP_DEVTYPE: UInt = 0x19u

const val SPDRP_EXCLUSIVE: UInt = 0x1au

const val SPDRP_CHARACTERISTICS: UInt = 0x1bu

const val SPDRP_ADDRESS: UInt = 0x1cu

const val SPDRP_UI_NUMBER_DESC_FORMAT: UInt = 0x1du

const val SPDRP_DEVICE_POWER_DATA: UInt = 0x1eu

const val SPDRP_REMOVAL_POLICY: UInt = 0x1fu

const val SPDRP_REMOVAL_POLICY_HW_DEFAULT: UInt = 0x20u

const val SPDRP_REMOVAL_POLICY_OVERRIDE: UInt = 0x21u

const val SPDRP_INSTALL_STATE: UInt = 0x22u

const val SPDRP_LOCATION_PATHS: UInt = 0x23u

const val SPDRP_BASE_CONTAINERID: UInt = 0x24u

const val SPDRP_MAXIMUM_PROPERTY: UInt = 0x25u

typealias SETUP_DI_REMOVE_DEVICE_SCOPE = UInt

const val DI_REMOVEDEVICE_GLOBAL: UInt = 0x1u

const val DI_REMOVEDEVICE_CONFIGSPECIFIC: UInt = 0x2u

typealias SETUP_DI_STATE_CHANGE = UInt

const val DICS_ENABLE: UInt = 0x1u

const val DICS_DISABLE: UInt = 0x2u

const val DICS_PROPCHANGE: UInt = 0x3u

const val DICS_START: UInt = 0x4u

const val DICS_STOP: UInt = 0x5u

typealias SETUP_FILE_OPERATION = UInt

const val FILEOP_DELETE: UInt = 0x2u

const val FILEOP_COPY: UInt = 0x0u

class SOURCE_MEDIA_A(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var Reserved: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var Tagfile: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var Description: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var SourcePath: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var SourceFile: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
}

class SOURCE_MEDIA_W(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var Reserved: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var Tagfile: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var Description: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var SourcePath: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var SourceFile: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
}

typealias SPSVCINST_FLAGS = UInt

const val SPSVCINST_TAGTOFRONT: UInt = 0x1u

const val SPSVCINST_ASSOCSERVICE: UInt = 0x2u

const val SPSVCINST_DELETEEVENTLOGENTRY: UInt = 0x4u

const val SPSVCINST_NOCLOBBER_DISPLAYNAME: UInt = 0x8u

const val SPSVCINST_NOCLOBBER_STARTTYPE: UInt = 0x10u

const val SPSVCINST_NOCLOBBER_ERRORCONTROL: UInt = 0x20u

const val SPSVCINST_NOCLOBBER_LOADORDERGROUP: UInt = 0x40u

const val SPSVCINST_NOCLOBBER_DEPENDENCIES: UInt = 0x80u

const val SPSVCINST_NOCLOBBER_DESCRIPTION: UInt = 0x100u

const val SPSVCINST_STOPSERVICE: UInt = 0x200u

const val SPSVCINST_CLOBBER_SECURITY: UInt = 0x400u

const val SPSVCINST_STARTSERVICE: UInt = 0x800u

const val SPSVCINST_NOCLOBBER_REQUIREDPRIVILEGES: UInt = 0x1000u

const val SPSVCINST_NOCLOBBER_TRIGGERS: UInt = 0x2000u

const val SPSVCINST_NOCLOBBER_SERVICESIDTYPE: UInt = 0x4000u

const val SPSVCINST_NOCLOBBER_DELAYEDAUTOSTART: UInt = 0x8000u

const val SPSVCINST_UNIQUE_NAME: UInt = 0x10000u

const val SPSVCINST_NOCLOBBER_FAILUREACTIONS: UInt = 0x20000u

const val SPSVCINST_NOCLOBBER_BOOTFLAGS: UInt = 0x40000u

class SP_ALTPLATFORM_INFO_V1(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Platform: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var MajorVersion: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var MinorVersion: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var ProcessorArchitecture: UShort
        get() = memberAt<UShortVar>(16L).value
        set(value) {
            memberAt<UShortVar>(16L).value = value
        }
    var Reserved: UShort
        get() = memberAt<UShortVar>(18L).value
        set(value) {
            memberAt<UShortVar>(18L).value = value
        }
}

class SP_ALTPLATFORM_INFO_V2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(28, 4)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(2, 1)

        var Reserved: UShort
            get() = memberAt<UShortVar>(0L).value
            set(value) {
                memberAt<UShortVar>(0L).value = value
            }
        var Flags: UShort
            get() = memberAt<UShortVar>(0L).value
            set(value) {
                memberAt<UShortVar>(0L).value = value
            }
    }

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Platform: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var MajorVersion: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var MinorVersion: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var ProcessorArchitecture: UShort
        get() = memberAt<UShortVar>(16L).value
        set(value) {
            memberAt<UShortVar>(16L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(18L)
    var FirstValidatedMajorVersion: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var FirstValidatedMinorVersion: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
}

class SP_ALTPLATFORM_INFO_V3(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(36, 4)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(2, 1)

        var Reserved: UShort
            get() = memberAt<UShortVar>(0L).value
            set(value) {
                memberAt<UShortVar>(0L).value = value
            }
        var Flags: UShort
            get() = memberAt<UShortVar>(0L).value
            set(value) {
                memberAt<UShortVar>(0L).value = value
            }
    }

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Platform: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var MajorVersion: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var MinorVersion: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var ProcessorArchitecture: UShort
        get() = memberAt<UShortVar>(16L).value
        set(value) {
            memberAt<UShortVar>(16L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(18L)
    var FirstValidatedMajorVersion: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var FirstValidatedMinorVersion: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var ProductType: UByte
        get() = memberAt<UByteVar>(28L).value
        set(value) {
            memberAt<UByteVar>(28L).value = value
        }
    var SuiteMask: UShort
        get() = memberAt<UShortVar>(30L).value
        set(value) {
            memberAt<UShortVar>(30L).value = value
        }
    var BuildNumber: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
}

class SP_BACKUP_QUEUE_PARAMS_V1_A(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(268, 4)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val FullInfPath: CPointer<ByteVar> get() = arrayMemberAt(4L)
    var FilenameOffset: Int
        get() = memberAt<IntVar>(264L).value
        set(value) {
            memberAt<IntVar>(264L).value = value
        }
}

class SP_BACKUP_QUEUE_PARAMS_V1_W(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(528, 4)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val FullInfPath: CPointer<UShortVar> get() = arrayMemberAt(4L)
    var FilenameOffset: Int
        get() = memberAt<IntVar>(524L).value
        set(value) {
            memberAt<IntVar>(524L).value = value
        }
}

class SP_BACKUP_QUEUE_PARAMS_V2_A(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(528, 4)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val FullInfPath: CPointer<ByteVar> get() = arrayMemberAt(4L)
    var FilenameOffset: Int
        get() = memberAt<IntVar>(264L).value
        set(value) {
            memberAt<IntVar>(264L).value = value
        }
    val ReinstallInstance: CPointer<ByteVar> get() = arrayMemberAt(268L)
}

class SP_BACKUP_QUEUE_PARAMS_V2_W(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1048, 4)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val FullInfPath: CPointer<UShortVar> get() = arrayMemberAt(4L)
    var FilenameOffset: Int
        get() = memberAt<IntVar>(524L).value
        set(value) {
            memberAt<IntVar>(524L).value = value
        }
    val ReinstallInstance: CPointer<UShortVar> get() = arrayMemberAt(528L)
}

class SP_CLASSIMAGELIST_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ImageList: Long
        get() = memberAt<LongVar>(8L).value
        set(value) {
            memberAt<LongVar>(8L).value = value
        }
    var Reserved: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
}

class SP_CLASSINSTALL_HEADER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var InstallFunction: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

typealias SP_COPY_STYLE = UInt

const val SP_COPY_DELETESOURCE: UInt = 0x1u

const val SP_COPY_REPLACEONLY: UInt = 0x2u

const val SP_COPY_NEWER: UInt = 0x4u

const val SP_COPY_NEWER_OR_SAME: UInt = 0x4u

const val SP_COPY_NOOVERWRITE: UInt = 0x8u

const val SP_COPY_NODECOMP: UInt = 0x10u

const val SP_COPY_LANGUAGEAWARE: UInt = 0x20u

const val SP_COPY_SOURCE_ABSOLUTE: UInt = 0x40u

const val SP_COPY_SOURCEPATH_ABSOLUTE: UInt = 0x80u

const val SP_COPY_IN_USE_NEEDS_REBOOT: UInt = 0x100u

const val SP_COPY_FORCE_IN_USE: UInt = 0x200u

const val SP_COPY_NOSKIP: UInt = 0x400u

const val SP_COPY_FORCE_NOOVERWRITE: UInt = 0x1000u

const val SP_COPY_FORCE_NEWER: UInt = 0x2000u

const val SP_COPY_WARNIFSKIP: UInt = 0x4000u

const val SP_COPY_NOBROWSE: UInt = 0x8000u

const val SP_COPY_NEWER_ONLY: UInt = 0x10000u

const val SP_COPY_RESERVED: UInt = 0x20000u

const val SP_COPY_OEMINF_CATALOG_ONLY: UInt = 0x40000u

const val SP_COPY_REPLACE_BOOT_FILE: UInt = 0x80000u

const val SP_COPY_NOPRUNE: UInt = 0x100000u

const val SP_COPY_OEM_F6_INF: UInt = 0x200000u

const val SP_COPY_ALREADYDECOMP: UInt = 0x400000u

const val SP_COPY_WINDOWS_SIGNED: UInt = 0x1000000u

const val SP_COPY_PNPLOCKED: UInt = 0x2000000u

const val SP_COPY_IN_USE_TRY_RENAME: UInt = 0x4000000u

const val SP_COPY_INBOX_INF: UInt = 0x8000000u

const val SP_COPY_HARDLINK: UInt = 0x10000000u

class SP_DETECTDEVICE_PARAMS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    val ClassInstallHeader: SP_CLASSINSTALL_HEADER get() = memberAt(0L)
    var DetectProgressNotify: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var ProgressNotifyParam: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class SP_DEVICE_INTERFACE_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val InterfaceClassGuid: GUID get() = memberAt(4L)
    var Flags: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var Reserved: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
}

class SP_DEVICE_INTERFACE_DETAIL_DATA_A(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val DevicePath: CPointer<ByteVar> get() = arrayMemberAt(4L)
}

class SP_DEVICE_INTERFACE_DETAIL_DATA_W(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val DevicePath: CPointer<UShortVar> get() = arrayMemberAt(4L)
}

class SP_DEVINFO_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val ClassGuid: GUID get() = memberAt(4L)
    var DevInst: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var Reserved: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
}

class SP_DEVINFO_LIST_DETAIL_DATA_A(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(296, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val ClassGuid: GUID get() = memberAt(4L)
    var RemoteMachineHandle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    val RemoteMachineName: CPointer<ByteVar> get() = arrayMemberAt(32L)
}

class SP_DEVINFO_LIST_DETAIL_DATA_W(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(560, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val ClassGuid: GUID get() = memberAt(4L)
    var RemoteMachineHandle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    val RemoteMachineName: CPointer<UShortVar> get() = arrayMemberAt(32L)
}

class SP_DEVINSTALL_PARAMS_A(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(320, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var FlagsEx: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var hwndParent: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var InstallMsgHandler: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var InstallMsgHandlerContext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var FileQueue: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var ClassInstallReserved: ULong
        get() = memberAt<ULongVar>(48L).value
        set(value) {
            memberAt<ULongVar>(48L).value = value
        }
    var Reserved: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    val DriverPath: CPointer<ByteVar> get() = arrayMemberAt(60L)
}

class SP_DEVINSTALL_PARAMS_W(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(584, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var FlagsEx: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var hwndParent: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var InstallMsgHandler: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var InstallMsgHandlerContext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var FileQueue: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var ClassInstallReserved: ULong
        get() = memberAt<ULongVar>(48L).value
        set(value) {
            memberAt<ULongVar>(48L).value = value
        }
    var Reserved: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    val DriverPath: CPointer<UShortVar> get() = arrayMemberAt(60L)
}

class SP_DRVINFO_DATA_V1_A(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(784, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var DriverType: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Reserved: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    val Description: CPointer<ByteVar> get() = arrayMemberAt(16L)
    val MfgName: CPointer<ByteVar> get() = arrayMemberAt(272L)
    val ProviderName: CPointer<ByteVar> get() = arrayMemberAt(528L)
}

class SP_DRVINFO_DATA_V1_W(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1552, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var DriverType: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Reserved: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    val Description: CPointer<UShortVar> get() = arrayMemberAt(16L)
    val MfgName: CPointer<UShortVar> get() = arrayMemberAt(528L)
    val ProviderName: CPointer<UShortVar> get() = arrayMemberAt(1040L)
}

class SP_DRVINFO_DATA_V2_A(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(800, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var DriverType: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Reserved: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    val Description: CPointer<ByteVar> get() = arrayMemberAt(16L)
    val MfgName: CPointer<ByteVar> get() = arrayMemberAt(272L)
    val ProviderName: CPointer<ByteVar> get() = arrayMemberAt(528L)
    val DriverDate: platform.windows.FILETIME get() = memberAt(784L)
    var DriverVersion: ULong
        get() = memberAt<ULongVar>(792L).value
        set(value) {
            memberAt<ULongVar>(792L).value = value
        }
}

class SP_DRVINFO_DATA_V2_W(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1568, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var DriverType: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Reserved: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    val Description: CPointer<UShortVar> get() = arrayMemberAt(16L)
    val MfgName: CPointer<UShortVar> get() = arrayMemberAt(528L)
    val ProviderName: CPointer<UShortVar> get() = arrayMemberAt(1040L)
    val DriverDate: platform.windows.FILETIME get() = memberAt(1552L)
    var DriverVersion: ULong
        get() = memberAt<ULongVar>(1560L).value
        set(value) {
            memberAt<ULongVar>(1560L).value = value
        }
}

class SP_DRVINFO_DETAIL_DATA_A(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(808, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val InfDate: platform.windows.FILETIME get() = memberAt(4L)
    var CompatIDsOffset: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var CompatIDsLength: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var Reserved: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
    val SectionName: CPointer<ByteVar> get() = arrayMemberAt(32L)
    val InfFileName: CPointer<ByteVar> get() = arrayMemberAt(288L)
    val DrvDescription: CPointer<ByteVar> get() = arrayMemberAt(548L)
    val HardwareID: CPointer<ByteVar> get() = arrayMemberAt(804L)
}

class SP_DRVINFO_DETAIL_DATA_W(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1584, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val InfDate: platform.windows.FILETIME get() = memberAt(4L)
    var CompatIDsOffset: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var CompatIDsLength: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var Reserved: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
    val SectionName: CPointer<UShortVar> get() = arrayMemberAt(32L)
    val InfFileName: CPointer<UShortVar> get() = arrayMemberAt(544L)
    val DrvDescription: CPointer<UShortVar> get() = arrayMemberAt(1064L)
    val HardwareID: CPointer<UShortVar> get() = arrayMemberAt(1576L)
}

class SP_DRVINSTALL_PARAMS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Rank: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var PrivateData: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var Reserved: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
}

class SP_ENABLECLASS_PARAMS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(28, 4)

    val ClassInstallHeader: SP_CLASSINSTALL_HEADER get() = memberAt(0L)
    val ClassGuid: GUID get() = memberAt(8L)
    var EnableMessage: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
}

class SP_FILE_COPY_PARAMS_A(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(96, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var QueueHandle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var SourceRootPath: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var SourcePath: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var SourceFilename: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var SourceDescription: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var SourceTagfile: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var TargetDirectory: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var TargetFilename: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var CopyStyle: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
    var LayoutInf: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
    var SecurityDescriptor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(88L).value
        set(value) {
            memberAt<COpaquePointerVar>(88L).value = value
        }
}

class SP_FILE_COPY_PARAMS_W(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(96, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var QueueHandle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var SourceRootPath: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var SourcePath: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var SourceFilename: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var SourceDescription: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var SourceTagfile: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var TargetDirectory: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var TargetFilename: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var CopyStyle: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
    var LayoutInf: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
    var SecurityDescriptor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(88L).value
        set(value) {
            memberAt<COpaquePointerVar>(88L).value = value
        }
}

class SP_INF_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var InfStyle: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var InfCount: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val VersionData: CPointer<UByteVar> get() = arrayMemberAt(8L)
}

class SP_INF_SIGNER_INFO_V1_A(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(784, 4)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val CatalogFile: CPointer<ByteVar> get() = arrayMemberAt(4L)
    val DigitalSigner: CPointer<ByteVar> get() = arrayMemberAt(264L)
    val DigitalSignerVersion: CPointer<ByteVar> get() = arrayMemberAt(524L)
}

class SP_INF_SIGNER_INFO_V1_W(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1564, 4)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val CatalogFile: CPointer<UShortVar> get() = arrayMemberAt(4L)
    val DigitalSigner: CPointer<UShortVar> get() = arrayMemberAt(524L)
    val DigitalSignerVersion: CPointer<UShortVar> get() = arrayMemberAt(1044L)
}

class SP_INF_SIGNER_INFO_V2_A(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(788, 4)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val CatalogFile: CPointer<ByteVar> get() = arrayMemberAt(4L)
    val DigitalSigner: CPointer<ByteVar> get() = arrayMemberAt(264L)
    val DigitalSignerVersion: CPointer<ByteVar> get() = arrayMemberAt(524L)
    var SignerScore: UInt
        get() = memberAt<UIntVar>(784L).value
        set(value) {
            memberAt<UIntVar>(784L).value = value
        }
}

class SP_INF_SIGNER_INFO_V2_W(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1568, 4)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val CatalogFile: CPointer<UShortVar> get() = arrayMemberAt(4L)
    val DigitalSigner: CPointer<UShortVar> get() = arrayMemberAt(524L)
    val DigitalSignerVersion: CPointer<UShortVar> get() = arrayMemberAt(1044L)
    var SignerScore: UInt
        get() = memberAt<UIntVar>(1564L).value
        set(value) {
            memberAt<UIntVar>(1564L).value = value
        }
}

class SP_INSTALLWIZARD_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(208, 8)

    val ClassInstallHeader: SP_CLASSINSTALL_HEADER get() = memberAt(0L)
    var Flags: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val DynamicPages: CPointer<COpaquePointerVar> get() = arrayMemberAt(16L)
    var NumDynamicPages: UInt
        get() = memberAt<UIntVar>(176L).value
        set(value) {
            memberAt<UIntVar>(176L).value = value
        }
    var DynamicPageFlags: UInt
        get() = memberAt<UIntVar>(180L).value
        set(value) {
            memberAt<UIntVar>(180L).value = value
        }
    var PrivateFlags: UInt
        get() = memberAt<UIntVar>(184L).value
        set(value) {
            memberAt<UIntVar>(184L).value = value
        }
    var PrivateData: Long
        get() = memberAt<LongVar>(192L).value
        set(value) {
            memberAt<LongVar>(192L).value = value
        }
    var hwndWizardDlg: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(200L).value
        set(value) {
            memberAt<COpaquePointerVar>(200L).value = value
        }
}

class SP_NEWDEVICEWIZARD_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(192, 8)

    val ClassInstallHeader: SP_CLASSINSTALL_HEADER get() = memberAt(0L)
    var Flags: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val DynamicPages: CPointer<COpaquePointerVar> get() = arrayMemberAt(16L)
    var NumDynamicPages: UInt
        get() = memberAt<UIntVar>(176L).value
        set(value) {
            memberAt<UIntVar>(176L).value = value
        }
    var hwndWizardDlg: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(184L).value
        set(value) {
            memberAt<COpaquePointerVar>(184L).value = value
        }
}

class SP_ORIGINAL_FILE_INFO_A(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(524, 4)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val OriginalInfName: CPointer<ByteVar> get() = arrayMemberAt(4L)
    val OriginalCatalogName: CPointer<ByteVar> get() = arrayMemberAt(264L)
}

class SP_ORIGINAL_FILE_INFO_W(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1044, 4)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val OriginalInfName: CPointer<UShortVar> get() = arrayMemberAt(4L)
    val OriginalCatalogName: CPointer<UShortVar> get() = arrayMemberAt(524L)
}

class SP_POWERMESSAGEWAKE_PARAMS_A(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(520, 4)

    val ClassInstallHeader: SP_CLASSINSTALL_HEADER get() = memberAt(0L)
    val PowerMessageWake: CPointer<ByteVar> get() = arrayMemberAt(8L)
}

class SP_POWERMESSAGEWAKE_PARAMS_W(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1032, 4)

    val ClassInstallHeader: SP_CLASSINSTALL_HEADER get() = memberAt(0L)
    val PowerMessageWake: CPointer<UShortVar> get() = arrayMemberAt(8L)
}

class SP_PROPCHANGE_PARAMS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    val ClassInstallHeader: SP_CLASSINSTALL_HEADER get() = memberAt(0L)
    var StateChange: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var Scope: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var HwProfile: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class SP_PROPSHEETPAGE_REQUEST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var PageRequested: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var DeviceInfoSet: Long
        get() = memberAt<LongVar>(8L).value
        set(value) {
            memberAt<LongVar>(8L).value = value
        }
    var DeviceInfoData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class SP_REGISTER_CONTROL_STATUSA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var FileName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var Win32Error: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var FailureCode: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
}

class SP_REGISTER_CONTROL_STATUSW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var FileName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var Win32Error: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var FailureCode: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
}

class SP_REMOVEDEVICE_PARAMS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    val ClassInstallHeader: SP_CLASSINSTALL_HEADER get() = memberAt(0L)
    var Scope: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var HwProfile: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

class SP_SELECTDEVICE_PARAMS_A(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(612, 4)

    val ClassInstallHeader: SP_CLASSINSTALL_HEADER get() = memberAt(0L)
    val Title: CPointer<ByteVar> get() = arrayMemberAt(8L)
    val Instructions: CPointer<ByteVar> get() = arrayMemberAt(68L)
    val ListLabel: CPointer<ByteVar> get() = arrayMemberAt(324L)
    val SubTitle: CPointer<ByteVar> get() = arrayMemberAt(354L)
    val Reserved: CPointer<UByteVar> get() = arrayMemberAt(610L)
}

class SP_SELECTDEVICE_PARAMS_W(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1212, 4)

    val ClassInstallHeader: SP_CLASSINSTALL_HEADER get() = memberAt(0L)
    val Title: CPointer<UShortVar> get() = arrayMemberAt(8L)
    val Instructions: CPointer<UShortVar> get() = arrayMemberAt(128L)
    val ListLabel: CPointer<UShortVar> get() = arrayMemberAt(640L)
    val SubTitle: CPointer<UShortVar> get() = arrayMemberAt(700L)
}

class SP_TROUBLESHOOTER_PARAMS_A(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(528, 4)

    val ClassInstallHeader: SP_CLASSINSTALL_HEADER get() = memberAt(0L)
    val ChmFile: CPointer<ByteVar> get() = arrayMemberAt(8L)
    val HtmlTroubleShooter: CPointer<ByteVar> get() = arrayMemberAt(268L)
}

class SP_TROUBLESHOOTER_PARAMS_W(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1048, 4)

    val ClassInstallHeader: SP_CLASSINSTALL_HEADER get() = memberAt(0L)
    val ChmFile: CPointer<UShortVar> get() = arrayMemberAt(8L)
    val HtmlTroubleShooter: CPointer<UShortVar> get() = arrayMemberAt(528L)
}

class SP_UNREMOVEDEVICE_PARAMS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    val ClassInstallHeader: SP_CLASSINSTALL_HEADER get() = memberAt(0L)
    var Scope: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var HwProfile: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

typealias SetupFileLogInfo = Int

const val SetupFileLogSourceFilename: Int = 0

const val SetupFileLogChecksum: Int = 1

const val SetupFileLogDiskTagfile: Int = 2

const val SetupFileLogDiskDescription: Int = 3

const val SetupFileLogOtherInfo: Int = 4

const val SetupFileLogMax: Int = 5

typealias UPDATEDRIVERFORPLUGANDPLAYDEVICES_FLAGS = UInt

const val INSTALLFLAG_FORCE: UInt = 0x1u

const val INSTALLFLAG_READONLY: UInt = 0x2u

const val INSTALLFLAG_NONINTERACTIVE: UInt = 0x4u

const val INSTALLFLAG_BITS: UInt = 0x7u

