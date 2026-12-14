@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.ui.xaml.controls.maps

import kotlinx.cinterop.*
import windows.runtime.*

class CustomMapTileDataSource(ptr: COpaquePointer) : Inspectable(ptr) {
    fun onBitmapRequested(handler: (windows.ui.xaml.controls.maps.CustomMapTileDataSource?, windows.ui.xaml.controls.maps.MapTileBitmapRequestedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 6, 7, delegate2(guidOf(0x8d2d9655u, 0x2f82u, 0x5271u, 0x9e95a2db39d872f0uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.xaml.controls.maps.CustomMapTileDataSource(it) }
            val p1 = lent(a1) { windows.ui.xaml.controls.maps.MapTileBitmapRequestedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x65da384au, 0x2db1u, 0x4be1u, 0xb1553d0c9ecf4799uL)
    }
}

private fun abiIHttpMapTileDataSource_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpMapTileDataSource_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IMap_String_String: CValue<GUID> get() = guidOf(0xf6d1f700u, 0x49c2u, 0x52aeu, 0x8154826f9908773cuL)

private fun abiIMap_2_6_28756(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMap_2_7_28757(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMap_2_8_28758(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IMapView_String_String: CValue<GUID> get() = guidOf(0xac7f26f2u, 0xfeb7u, 0x5b2au, 0x8ac4345bc62caedeuL)

private fun abiIMapView_2_6_28759(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMapView_2_7_28760(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapView_2_8_28761(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class IMapView_String_String(ptr: COpaquePointer) : Inspectable(ptr) {
    fun lookup(key: String): String = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapView_2_6_28759(ptr, h0, out.ptr))
        takeHstring(out.value)
    }
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMapView_2_7_28760(ptr, out.ptr))
        out.value
    }
    operator fun contains(key: String): Boolean = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<UByteVar>()
        checkHresult(abiIMapView_2_8_28761(ptr, h0, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xac7f26f2u, 0xfeb7u, 0x5b2au, 0x8ac4345bc62caedeuL)
    }
}

private fun abiIMap_2_9_28762(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMap_2_10_28763(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIMap_2_11_28764(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMap_2_12_28765(self: COpaquePointer?): Int = method(self, 12).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class IMap_String_String(ptr: COpaquePointer) : Inspectable(ptr) {
    fun lookup(key: String): String = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMap_2_6_28756(ptr, h0, out.ptr))
        takeHstring(out.value)
    }
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMap_2_7_28757(ptr, out.ptr))
        out.value
    }
    operator fun contains(key: String): Boolean = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<UByteVar>()
        checkHresult(abiIMap_2_8_28758(ptr, h0, out.ptr))
        out.value.toInt() != 0
    }
    fun getView(): windows.ui.xaml.controls.maps.IMapView_String_String? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMap_2_9_28762(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.controls.maps.IMapView_String_String(it) }
    }
    fun insert(key: String, value0: String): Boolean = memScoped {
        val h0 = hstringOf(key)
        val h1 = hstringOf(value0)
        val out = alloc<UByteVar>()
        checkHresult(abiIMap_2_10_28763(ptr, h0, h1, out.ptr))
        out.value.toInt() != 0
    }
    fun remove(key: String): Unit = memScoped {
        val h0 = hstringOf(key)
        checkHresult(abiIMap_2_11_28764(ptr, h0))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIMap_2_12_28765(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf6d1f700u, 0x49c2u, 0x52aeu, 0x8154826f9908773cuL)
    }
}

private fun abiIHttpMapTileDataSource_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpMapTileDataSource_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHttpMapTileDataSource_10(self: COpaquePointer?, a0: UByte): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

class HttpMapTileDataSource(ptr: COpaquePointer) : Inspectable(ptr) {
    var uriFormatString: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHttpMapTileDataSource_6(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIHttpMapTileDataSource_7(ptr, h0))
        }
    val additionalRequestHeaders: windows.ui.xaml.controls.maps.IMap_String_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHttpMapTileDataSource_8(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.controls.maps.IMap_String_String(it) }
    }
    var allowCaching: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIHttpMapTileDataSource_9(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIHttpMapTileDataSource_10(ptr, (if (value) 1 else 0).toUByte()))
        }
    fun onUriRequested(handler: (windows.ui.xaml.controls.maps.HttpMapTileDataSource?, windows.ui.xaml.controls.maps.MapTileUriRequestedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 11, 12, delegate2(guidOf(0x4933a19au, 0xccu, 0x5c21u, 0xa3dfb68f9939f6efuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.xaml.controls.maps.HttpMapTileDataSource(it) }
            val p1 = lent(a1) { windows.ui.xaml.controls.maps.MapTileUriRequestedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9d03cb5cu, 0xfd79u, 0x4795u, 0x87be7e54ca0b37d0uL)
    }
}

private fun abiILocalMapTileDataSource_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILocalMapTileDataSource_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class LocalMapTileDataSource(ptr: COpaquePointer) : Inspectable(ptr) {
    var uriFormatString: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILocalMapTileDataSource_6(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiILocalMapTileDataSource_7(ptr, h0))
        }
    fun onUriRequested(handler: (windows.ui.xaml.controls.maps.LocalMapTileDataSource?, windows.ui.xaml.controls.maps.MapTileUriRequestedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 8, 9, delegate2(guidOf(0x76752fc4u, 0xb240u, 0x502cu, 0x9098622c6c36e6a3uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.xaml.controls.maps.LocalMapTileDataSource(it) }
            val p1 = lent(a1) { windows.ui.xaml.controls.maps.MapTileUriRequestedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x616257b5u, 0x9108u, 0x4f12u, 0x8bf4bb3c8f6274e5uL)
    }
}

private fun abiIMapActualCameraChangedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapActualCameraChangedEventArgs2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MapActualCameraChangedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Controls.Maps.MapActualCameraChangedEventArgs"))
    val camera: windows.ui.xaml.controls.maps.MapCamera? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapActualCameraChangedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.controls.maps.MapCamera(it) }
    }
    val changeReason: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMapActualCameraChangedEventArgs2_6(query(this@MapActualCameraChangedEventArgs.ptr, guidOf(0x7ba4c7e5u, 0x10dcu, 0x455au, 0x9d041d72fb6d9b93uL)), out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdaa080dau, 0xb7f4u, 0x422cu, 0xa618bbaa7c1d814cuL)
    }
}

private fun abiIMapActualCameraChangingEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapActualCameraChangingEventArgs2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MapActualCameraChangingEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Controls.Maps.MapActualCameraChangingEventArgs"))
    val camera: windows.ui.xaml.controls.maps.MapCamera? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapActualCameraChangingEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.controls.maps.MapCamera(it) }
    }
    val changeReason: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMapActualCameraChangingEventArgs2_6(query(this@MapActualCameraChangingEventArgs.ptr, guidOf(0xf2867897u, 0x40acu, 0x4e8au, 0xa927510f3846a47euL)), out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6b0dbed6u, 0x93f7u, 0x4682u, 0x8de5a47a1cc7a945uL)
    }
}

object MapAnimationKind {
    const val Default: Int = 0
    const val None: Int = 1
    const val Linear: Int = 2
    const val Bow: Int = 3
}

private fun abiIMapBillboard_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapBillboard_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapBillboard_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapBillboard_9(self: COpaquePointer?, a0: Long): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIMapBillboard_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapBillboard_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapBillboard_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapBillboard_13(self: COpaquePointer?, a0: Int): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIMapBillboard_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapBillboardStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapBillboardStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapBillboardStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapBillboardFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class MapBillboard(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(camera: windows.ui.xaml.controls.maps.MapCamera?) : this(newMapBillboard0(camera))
    var location: windows.devices.geolocation.Geopoint?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapBillboard_6(ptr, out.ptr))
        out.value?.let { windows.devices.geolocation.Geopoint(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIMapBillboard_7(ptr, value?.ptr))
        }
    var normalizedAnchorPoint: windows.foundation.Point
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIMapBillboard_8(ptr, out))
        windows.foundation.Point.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIMapBillboard_9(ptr, byValue(s0, 8L)))
        }
    var image: windows.storage.streams.IRandomAccessStreamReference?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapBillboard_10(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IRandomAccessStreamReference(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x33ee3134u, 0x1dd6u, 0x4e3au, 0x8067d1c162e8642buL)) }
            checkHresult(abiIMapBillboard_11(ptr, q0))
        }
    var collisionBehaviorDesired: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMapBillboard_12(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIMapBillboard_13(ptr, value))
        }
    val referenceCamera: windows.ui.xaml.controls.maps.MapCamera? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapBillboard_14(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.controls.maps.MapCamera(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1694259du, 0xae2u, 0x4f42u, 0xa02e292ca835d39duL)
        val locationProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapBillboardStatics_6(factory("Windows.UI.Xaml.Controls.Maps.MapBillboard", guidOf(0xfdf839feu, 0xe1f7u, 0x4fb0u, 0x88877da68c647333uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val normalizedAnchorPointProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapBillboardStatics_7(factory("Windows.UI.Xaml.Controls.Maps.MapBillboard", guidOf(0xfdf839feu, 0xe1f7u, 0x4fb0u, 0x88877da68c647333uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val collisionBehaviorDesiredProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapBillboardStatics_8(factory("Windows.UI.Xaml.Controls.Maps.MapBillboard", guidOf(0xfdf839feu, 0xe1f7u, 0x4fb0u, 0x88877da68c647333uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
    }
}

private fun newMapBillboard0(camera: windows.ui.xaml.controls.maps.MapCamera?): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIMapBillboardFactory_6(factory("Windows.UI.Xaml.Controls.Maps.MapBillboard", guidOf(0xbe45a4c5u, 0x8f09u, 0x4b86u, 0xae28783740eb8b31uL)), camera?.ptr, out.ptr))
    out.value!!
}

private fun abiIMapCamera_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapCamera_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapCamera_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapCamera_9(self: COpaquePointer?, a0: Double): Int = method(self, 9).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIMapCamera_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapCamera_11(self: COpaquePointer?, a0: Double): Int = method(self, 11).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIMapCamera_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapCamera_13(self: COpaquePointer?, a0: Double): Int = method(self, 13).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIMapCamera_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapCamera_15(self: COpaquePointer?, a0: Double): Int = method(self, 15).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIMapCameraFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMapCameraFactory_7(self: COpaquePointer?, a0: CPointer<*>?, a1: Double, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Double, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIMapCameraFactory_8(self: COpaquePointer?, a0: CPointer<*>?, a1: Double, a2: Double, a3: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Double, Double, Long) -> Int>>()!!(address(self), address(a0), a1, a2, address(a3))

private fun abiIMapCameraFactory_9(self: COpaquePointer?, a0: CPointer<*>?, a1: Double, a2: Double, a3: Double, a4: Double, a5: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Double, Double, Double, Double, Long) -> Int>>()!!(address(self), address(a0), a1, a2, a3, a4, address(a5))

class MapCamera(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(location: windows.devices.geolocation.Geopoint?) : this(newMapCamera0(location))
    constructor(location: windows.devices.geolocation.Geopoint?, headingInDegrees: Double) : this(newMapCamera1(location, headingInDegrees))
    constructor(location: windows.devices.geolocation.Geopoint?, headingInDegrees: Double, pitchInDegrees: Double) : this(newMapCamera2(location, headingInDegrees, pitchInDegrees))
    constructor(location: windows.devices.geolocation.Geopoint?, headingInDegrees: Double, pitchInDegrees: Double, rollInDegrees: Double, fieldOfViewInDegrees: Double) : this(newMapCamera3(location, headingInDegrees, pitchInDegrees, rollInDegrees, fieldOfViewInDegrees))
    var location: windows.devices.geolocation.Geopoint?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapCamera_6(ptr, out.ptr))
        out.value?.let { windows.devices.geolocation.Geopoint(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIMapCamera_7(ptr, value?.ptr))
        }
    var heading: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIMapCamera_8(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIMapCamera_9(ptr, value))
        }
    var pitch: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIMapCamera_10(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIMapCamera_11(ptr, value))
        }
    var roll: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIMapCamera_12(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIMapCamera_13(ptr, value))
        }
    var fieldOfView: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIMapCamera_14(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIMapCamera_15(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x53a6b623u, 0xc0f8u, 0x4d8bu, 0xad1ea59598ea840buL)
    }
}

private fun newMapCamera0(location: windows.devices.geolocation.Geopoint?): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIMapCameraFactory_6(factory("Windows.UI.Xaml.Controls.Maps.MapCamera", guidOf(0xea3b0f16u, 0x83afu, 0x4aceu, 0x8e7110ad9f1e9e7fuL)), location?.ptr, out.ptr))
    out.value!!
}

private fun newMapCamera1(location: windows.devices.geolocation.Geopoint?, headingInDegrees: Double): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIMapCameraFactory_7(factory("Windows.UI.Xaml.Controls.Maps.MapCamera", guidOf(0xea3b0f16u, 0x83afu, 0x4aceu, 0x8e7110ad9f1e9e7fuL)), location?.ptr, headingInDegrees, out.ptr))
    out.value!!
}

private fun newMapCamera2(location: windows.devices.geolocation.Geopoint?, headingInDegrees: Double, pitchInDegrees: Double): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIMapCameraFactory_8(factory("Windows.UI.Xaml.Controls.Maps.MapCamera", guidOf(0xea3b0f16u, 0x83afu, 0x4aceu, 0x8e7110ad9f1e9e7fuL)), location?.ptr, headingInDegrees, pitchInDegrees, out.ptr))
    out.value!!
}

private fun newMapCamera3(location: windows.devices.geolocation.Geopoint?, headingInDegrees: Double, pitchInDegrees: Double, rollInDegrees: Double, fieldOfViewInDegrees: Double): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIMapCameraFactory_9(factory("Windows.UI.Xaml.Controls.Maps.MapCamera", guidOf(0xea3b0f16u, 0x83afu, 0x4aceu, 0x8e7110ad9f1e9e7fuL)), location?.ptr, headingInDegrees, pitchInDegrees, rollInDegrees, fieldOfViewInDegrees, out.ptr))
    out.value!!
}

object MapCameraChangeReason {
    const val System: Int = 0
    const val UserInteraction: Int = 1
    const val Programmatic: Int = 2
}

object MapColorScheme {
    const val Light: Int = 0
    const val Dark: Int = 1
}

private fun abiIMapContextRequestedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapContextRequestedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_MapElement: CValue<GUID> get() = guidOf(0xcec120d8u, 0xea73u, 0x5aa3u, 0x914a37dd2554f686uL)

private fun abiIVectorView_1_6_28804(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_28805(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_MapElement(ptr: COpaquePointer) : ComVector<windows.ui.xaml.controls.maps.MapElement?>(ptr) {
    override operator fun get(index: UInt): windows.ui.xaml.controls.maps.MapElement? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_28804(ptr, index, out.ptr))
        out.value?.let { windows.ui.xaml.controls.maps.MapElement(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_28805(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcec120d8u, 0xea73u, 0x5aa3u, 0x914a37dd2554f686uL)
    }
}

private fun abiIMapContextRequestedEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MapContextRequestedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Controls.Maps.MapContextRequestedEventArgs"))
    val position: windows.foundation.Point get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIMapContextRequestedEventArgs_6(ptr, out))
        windows.foundation.Point.read(out)
    }
    val location: windows.devices.geolocation.Geopoint? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapContextRequestedEventArgs_7(ptr, out.ptr))
        out.value?.let { windows.devices.geolocation.Geopoint(it) }
    }
    val mapElements: windows.ui.xaml.controls.maps.IVectorView_MapElement? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapContextRequestedEventArgs_8(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.controls.maps.IVectorView_MapElement(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfdd1b423u, 0xc961u, 0x4df2u, 0xbb5782ee0f0bb591uL)
    }
}

private fun abiIMapControl_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapControl_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVector_DependencyObject: CValue<GUID> get() = guidOf(0x771b857eu, 0xab5cu, 0x5db8u, 0xa021397c92cdc44cuL)

private fun abiIVector_1_6_28809(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_7_28810(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_DependencyObject: CValue<GUID> get() = guidOf(0xfe750d77u, 0x1307u, 0x5df2u, 0xa0211c7a8d6b80aduL)

class IVectorView_DependencyObject(ptr: COpaquePointer) : ComVector<windows.ui.xaml.DependencyObject?>(ptr) {
    override operator fun get(index: UInt): windows.ui.xaml.DependencyObject? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_28804(ptr, index, out.ptr))
        out.value?.let { windows.ui.xaml.DependencyObject(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_28805(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfe750d77u, 0x1307u, 0x5df2u, 0xa0211c7a8d6b80aduL)
    }
}

private fun abiIVector_1_8_28811(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_10_28812(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_11_28813(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_12_28814(self: COpaquePointer?, a0: UInt): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIVector_1_13_28815(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_14_28816(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIVector_1_15_28817(self: COpaquePointer?): Int = method(self, 15).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class IVector_DependencyObject(ptr: COpaquePointer) : ComVector<windows.ui.xaml.DependencyObject?>(ptr) {
    override operator fun get(index: UInt): windows.ui.xaml.DependencyObject? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_28809(ptr, index, out.ptr))
        out.value?.let { windows.ui.xaml.DependencyObject(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_28810(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.ui.xaml.controls.maps.IVectorView_DependencyObject? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_28811(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.controls.maps.IVectorView_DependencyObject(it) }
    }
    operator fun set(index: UInt, value0: windows.ui.xaml.DependencyObject?): Unit = memScoped {
        checkHresult(abiIVector_1_10_28812(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.ui.xaml.DependencyObject?): Unit = memScoped {
        checkHresult(abiIVector_1_11_28813(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_28814(ptr, index))
        Unit
    }
    fun append(value0: windows.ui.xaml.DependencyObject?): Unit = memScoped {
        checkHresult(abiIVector_1_13_28815(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_28816(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_28817(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x771b857eu, 0xab5cu, 0x5db8u, 0xa021397c92cdc44cuL)
    }
}

private fun abiIMapControl_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapControl_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapControl_10(self: COpaquePointer?, a0: Int): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIMapControl_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapControl_12(self: COpaquePointer?, a0: Double): Int = method(self, 12).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIMapControl_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapControl_14(self: COpaquePointer?, a0: Double): Int = method(self, 14).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIMapControl_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapControl_16(self: COpaquePointer?, a0: UByte): Int = method(self, 16).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIMapControl_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapControl_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapControl_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapControl_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapControl_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapControl_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapControl_23(self: COpaquePointer?, a0: UByte): Int = method(self, 23).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIMapControl_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapControl_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapControl_26(self: COpaquePointer?, a0: Int): Int = method(self, 26).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIMapControl_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapControl_28(self: COpaquePointer?, a0: UByte): Int = method(self, 28).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIMapControl_29(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapControl_30(self: COpaquePointer?, a0: Long): Int = method(self, 30).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIMapControl_31(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapControl_32(self: COpaquePointer?, a0: Int): Int = method(self, 32).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIMapControl_33(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 33).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapControl_34(self: COpaquePointer?, a0: Double): Int = method(self, 34).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

val IID_IVector_MapElement: CValue<GUID> get() = guidOf(0x2773f2du, 0xbb17u, 0x56fdu, 0x96cc89f1c47f9e11uL)

class IVector_MapElement(ptr: COpaquePointer) : ComVector<windows.ui.xaml.controls.maps.MapElement?>(ptr) {
    override operator fun get(index: UInt): windows.ui.xaml.controls.maps.MapElement? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_28809(ptr, index, out.ptr))
        out.value?.let { windows.ui.xaml.controls.maps.MapElement(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_28810(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.ui.xaml.controls.maps.IVectorView_MapElement? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_28811(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.controls.maps.IVectorView_MapElement(it) }
    }
    operator fun set(index: UInt, value0: windows.ui.xaml.controls.maps.MapElement?): Unit = memScoped {
        checkHresult(abiIVector_1_10_28812(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.ui.xaml.controls.maps.MapElement?): Unit = memScoped {
        checkHresult(abiIVector_1_11_28813(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_28814(ptr, index))
        Unit
    }
    fun append(value0: windows.ui.xaml.controls.maps.MapElement?): Unit = memScoped {
        checkHresult(abiIVector_1_13_28815(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_28816(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_28817(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2773f2du, 0xbb17u, 0x56fdu, 0x96cc89f1c47f9e11uL)
    }
}

private fun abiIMapControl_35(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 35).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVector_MapRouteView: CValue<GUID> get() = guidOf(0x8ce513b4u, 0xa7du, 0x5553u, 0xb73579cd5a7fee3fuL)

val IID_IVectorView_MapRouteView: CValue<GUID> get() = guidOf(0xbdbb45eau, 0xc73u, 0x56bcu, 0xa3753f2a7beb6f2euL)

class IVectorView_MapRouteView(ptr: COpaquePointer) : ComVector<windows.ui.xaml.controls.maps.MapRouteView?>(ptr) {
    override operator fun get(index: UInt): windows.ui.xaml.controls.maps.MapRouteView? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_28804(ptr, index, out.ptr))
        out.value?.let { windows.ui.xaml.controls.maps.MapRouteView(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_28805(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbdbb45eau, 0xc73u, 0x56bcu, 0xa3753f2a7beb6f2euL)
    }
}

class IVector_MapRouteView(ptr: COpaquePointer) : ComVector<windows.ui.xaml.controls.maps.MapRouteView?>(ptr) {
    override operator fun get(index: UInt): windows.ui.xaml.controls.maps.MapRouteView? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_28809(ptr, index, out.ptr))
        out.value?.let { windows.ui.xaml.controls.maps.MapRouteView(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_28810(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.ui.xaml.controls.maps.IVectorView_MapRouteView? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_28811(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.controls.maps.IVectorView_MapRouteView(it) }
    }
    operator fun set(index: UInt, value0: windows.ui.xaml.controls.maps.MapRouteView?): Unit = memScoped {
        checkHresult(abiIVector_1_10_28812(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.ui.xaml.controls.maps.MapRouteView?): Unit = memScoped {
        checkHresult(abiIVector_1_11_28813(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_28814(ptr, index))
        Unit
    }
    fun append(value0: windows.ui.xaml.controls.maps.MapRouteView?): Unit = memScoped {
        checkHresult(abiIVector_1_13_28815(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_28816(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_28817(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8ce513b4u, 0xa7du, 0x5553u, 0xb73579cd5a7fee3fuL)
    }
}

private fun abiIMapControl_36(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 36).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVector_MapTileSource: CValue<GUID> get() = guidOf(0x19f78a46u, 0x2c65u, 0x5f94u, 0xbf5b963347a0a318uL)

val IID_IVectorView_MapTileSource: CValue<GUID> get() = guidOf(0xde7aa182u, 0x8e17u, 0x5565u, 0x9a9d94a4ff25364auL)

class IVectorView_MapTileSource(ptr: COpaquePointer) : ComVector<windows.ui.xaml.controls.maps.MapTileSource?>(ptr) {
    override operator fun get(index: UInt): windows.ui.xaml.controls.maps.MapTileSource? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_28804(ptr, index, out.ptr))
        out.value?.let { windows.ui.xaml.controls.maps.MapTileSource(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_28805(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xde7aa182u, 0x8e17u, 0x5565u, 0x9a9d94a4ff25364auL)
    }
}

class IVector_MapTileSource(ptr: COpaquePointer) : ComVector<windows.ui.xaml.controls.maps.MapTileSource?>(ptr) {
    override operator fun get(index: UInt): windows.ui.xaml.controls.maps.MapTileSource? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_28809(ptr, index, out.ptr))
        out.value?.let { windows.ui.xaml.controls.maps.MapTileSource(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_28810(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.ui.xaml.controls.maps.IVectorView_MapTileSource? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_28811(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.controls.maps.IVectorView_MapTileSource(it) }
    }
    operator fun set(index: UInt, value0: windows.ui.xaml.controls.maps.MapTileSource?): Unit = memScoped {
        checkHresult(abiIVector_1_10_28812(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.ui.xaml.controls.maps.MapTileSource?): Unit = memScoped {
        checkHresult(abiIVector_1_11_28813(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_28814(ptr, index))
        Unit
    }
    fun append(value0: windows.ui.xaml.controls.maps.MapTileSource?): Unit = memScoped {
        checkHresult(abiIVector_1_13_28815(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_28816(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_28817(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x19f78a46u, 0x2c65u, 0x5f94u, 0xbf5b963347a0a318uL)
    }
}

private fun abiIMapControl_37(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 37).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapControl_56(self: COpaquePointer?, a0: Long, a1: CPointer<*>?): Int = method(self, 56).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1))

val IID_IReference_Thickness: CValue<GUID> get() = guidOf(0xa19f7ba8u, 0xd8cdu, 0x5df2u, 0xab44fefd26644484uL)

private fun abiIReference_1_6_28849(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IReference_Thickness(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: windows.ui.xaml.Thickness get() = memScoped {
        val out = allocArray<LongVar>(4)
        checkHresult(abiIReference_1_6_28849(ptr, out))
        windows.ui.xaml.Thickness.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa19f7ba8u, 0xd8cdu, 0x5df2u, 0xab44fefd26644484uL)
    }
}

val IID_IAsyncOperation_Boolean: CValue<GUID> get() = guidOf(0xcdb5efb3u, 0x5788u, 0x509du, 0x9be171ccb8a3362auL)

private fun abiIMapControl_60(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int, a3: CPointer<*>?): Int = method(self, 60).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2, address(a3))

private fun abiIMapControl_61(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 61).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IReference_Double: CValue<GUID> get() = guidOf(0x2f2d6c29u, 0x5473u, 0x5f3eu, 0x92e796572bb990e2uL)

class IReference_Double(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIReference_1_6_28849(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2f2d6c29u, 0x5473u, 0x5f3eu, 0x92e796572bb990e2uL)
    }
}

private fun abiIMapControl_62(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 62).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIMapControl_63(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 63).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4))

private fun abiIMapControl_64(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: Int, a5: CPointer<*>?): Int = method(self, 64).toCPointer<CFunction<(Long, Long, Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), a4, address(a5))

private fun abiIMapControl2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapControl2_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIMapControl2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapControl2_9(self: COpaquePointer?, a0: UByte): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIMapControl2_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapControl2_11(self: COpaquePointer?, a0: Int): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIMapControl2_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapControl2_13(self: COpaquePointer?, a0: Int): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIMapControl2_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapControl2_15(self: COpaquePointer?, a0: Int): Int = method(self, 15).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIMapControl2_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapControl2_17(self: COpaquePointer?, a0: Int): Int = method(self, 17).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIMapControl2_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapControl2_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapControl2_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapControl2_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapControl2_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapControl2_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapControl2_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapControl2_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapControl2_40(self: COpaquePointer?, a0: Double): Int = method(self, 40).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIMapControl2_41(self: COpaquePointer?): Int = method(self, 41).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIMapControl2_42(self: COpaquePointer?, a0: Double): Int = method(self, 42).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIMapControl2_43(self: COpaquePointer?): Int = method(self, 43).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIMapControl2_44(self: COpaquePointer?, a0: Double): Int = method(self, 44).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIMapControl2_45(self: COpaquePointer?): Int = method(self, 45).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIMapControl2_46(self: COpaquePointer?, a0: Double, a1: CPointer<*>?): Int = method(self, 46).toCPointer<CFunction<(Long, Double, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIMapControl2_47(self: COpaquePointer?, a0: Double, a1: CPointer<*>?): Int = method(self, 47).toCPointer<CFunction<(Long, Double, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIMapControl2_48(self: COpaquePointer?, a0: Double, a1: CPointer<*>?): Int = method(self, 48).toCPointer<CFunction<(Long, Double, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIMapControl2_49(self: COpaquePointer?, a0: Double, a1: CPointer<*>?): Int = method(self, 49).toCPointer<CFunction<(Long, Double, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIMapControl2_50(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 50).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapControl2_51(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 51).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapControl2_52(self: COpaquePointer?, a0: Double, a1: CPointer<*>?): Int = method(self, 52).toCPointer<CFunction<(Long, Double, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIMapControl2_53(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 53).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMapControl2_54(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 54).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIMapControl4_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapControl4_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIMapControl4_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapControl4_9(self: COpaquePointer?, a0: UByte): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIMapControl4_10(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIMapControl5_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapControl5_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIMapControl5_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapControl5_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapControl5_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapControl5_11(self: COpaquePointer?, a0: Long): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIMapControl5_14(self: COpaquePointer?, a0: Long, a1: Double, a2: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Double, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

private fun abiIMapControl5_16(self: COpaquePointer?, a0: Double, a1: Double): Int = method(self, 16).toCPointer<CFunction<(Long, Double, Double) -> Int>>()!!(address(self), a0, a1)

private fun abiIMapControl5_17(self: COpaquePointer?): Int = method(self, 17).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIMapControl5_18(self: COpaquePointer?, a0: Double, a1: Double, a2: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Double, Double, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

private fun abiIMapControl5_19(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IVector_MapLayer: CValue<GUID> get() = guidOf(0x62782500u, 0xa9ccu, 0x57f1u, 0xb81b6ebcc9212245uL)

val IID_IVectorView_MapLayer: CValue<GUID> get() = guidOf(0x963326b9u, 0x6770u, 0x52f1u, 0xb6c6519441f873c3uL)

class IVectorView_MapLayer(ptr: COpaquePointer) : ComVector<windows.ui.xaml.controls.maps.MapLayer?>(ptr) {
    override operator fun get(index: UInt): windows.ui.xaml.controls.maps.MapLayer? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_28804(ptr, index, out.ptr))
        out.value?.let { windows.ui.xaml.controls.maps.MapLayer(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_28805(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x963326b9u, 0x6770u, 0x52f1u, 0xb6c6519441f873c3uL)
    }
}

class IVector_MapLayer(ptr: COpaquePointer) : ComVector<windows.ui.xaml.controls.maps.MapLayer?>(ptr) {
    override operator fun get(index: UInt): windows.ui.xaml.controls.maps.MapLayer? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_28809(ptr, index, out.ptr))
        out.value?.let { windows.ui.xaml.controls.maps.MapLayer(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_28810(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.ui.xaml.controls.maps.IVectorView_MapLayer? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_28811(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.controls.maps.IVectorView_MapLayer(it) }
    }
    operator fun set(index: UInt, value0: windows.ui.xaml.controls.maps.MapLayer?): Unit = memScoped {
        checkHresult(abiIVector_1_10_28812(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.ui.xaml.controls.maps.MapLayer?): Unit = memScoped {
        checkHresult(abiIVector_1_11_28813(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_28814(ptr, index))
        Unit
    }
    fun append(value0: windows.ui.xaml.controls.maps.MapLayer?): Unit = memScoped {
        checkHresult(abiIVector_1_13_28815(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_28816(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_28817(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x62782500u, 0xa9ccu, 0x57f1u, 0xb81b6ebcc9212245uL)
    }
}

private fun abiIMapControl6_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapControl6_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapControl7_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapControl7_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapControl8_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapControl8_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapControl8_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapControl8_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapControlStatics5_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapControlStatics5_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapControlStatics5_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapControlStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapControlStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapControlStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapControlStatics_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapControlStatics_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapControlStatics_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapControlStatics_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapControlStatics_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapControlStatics_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapControlStatics_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapControlStatics_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapControlStatics_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapControlStatics_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapControlStatics_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapControlStatics_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapControlStatics_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapControlStatics_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapControlStatics_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapControlStatics_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapControlStatics_25(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMapControlStatics_26(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMapControlStatics_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapControlStatics_28(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMapControlStatics_29(self: COpaquePointer?, a0: CPointer<*>?, a1: Long): Int = method(self, 29).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1)

private fun abiIMapControlStatics7_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapControlStatics4_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapControlStatics4_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapControlStatics8_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapControlStatics8_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapControlStatics8_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapControlStatics8_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapControlStatics6_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapControlStatics2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapControlStatics2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapControlStatics2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapControlStatics2_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapControlStatics2_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapControlStatics2_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapControlStatics2_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapControlStatics2_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapControlStatics2_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MapControl(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Controls.Maps.MapControl"))
    var center: windows.devices.geolocation.Geopoint?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapControl_6(ptr, out.ptr))
        out.value?.let { windows.devices.geolocation.Geopoint(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIMapControl_7(ptr, value?.ptr))
        }
    val children: windows.ui.xaml.controls.maps.IVector_DependencyObject? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapControl_8(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.controls.maps.IVector_DependencyObject(it) }
    }
    var colorScheme: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMapControl_9(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIMapControl_10(ptr, value))
        }
    var desiredPitch: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIMapControl_11(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIMapControl_12(ptr, value))
        }
    var heading: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIMapControl_13(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIMapControl_14(ptr, value))
        }
    var landmarksVisible: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMapControl_15(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIMapControl_16(ptr, (if (value) 1 else 0).toUByte()))
        }
    val loadingStatus: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMapControl_17(ptr, out.ptr))
        out.value
    }
    var mapServiceToken: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapControl_18(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIMapControl_19(ptr, h0))
        }
    val maxZoomLevel: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIMapControl_20(ptr, out.ptr))
        out.value
    }
    val minZoomLevel: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIMapControl_21(ptr, out.ptr))
        out.value
    }
    var pedestrianFeaturesVisible: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMapControl_22(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIMapControl_23(ptr, (if (value) 1 else 0).toUByte()))
        }
    val pitch: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIMapControl_24(ptr, out.ptr))
        out.value
    }
    var style: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMapControl_25(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIMapControl_26(ptr, value))
        }
    var trafficFlowVisible: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMapControl_27(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIMapControl_28(ptr, (if (value) 1 else 0).toUByte()))
        }
    var transformOrigin: windows.foundation.Point
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIMapControl_29(ptr, out))
        windows.foundation.Point.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIMapControl_30(ptr, byValue(s0, 8L)))
        }
    var watermarkMode: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMapControl_31(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIMapControl_32(ptr, value))
        }
    var zoomLevel: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIMapControl_33(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIMapControl_34(ptr, value))
        }
    val mapElements: windows.ui.xaml.controls.maps.IVector_MapElement? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapControl_35(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.controls.maps.IVector_MapElement(it) }
    }
    val routes: windows.ui.xaml.controls.maps.IVector_MapRouteView? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapControl_36(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.controls.maps.IVector_MapRouteView(it) }
    }
    val tileSources: windows.ui.xaml.controls.maps.IVector_MapTileSource? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapControl_37(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.controls.maps.IVector_MapTileSource(it) }
    }
    fun onCenterChanged(handler: (windows.ui.xaml.controls.maps.MapControl?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 38, 39, delegate2(guidOf(0xf250dd93u, 0xe636u, 0x51efu, 0xbc93ee78d431a6bduL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.xaml.controls.maps.MapControl(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onHeadingChanged(handler: (windows.ui.xaml.controls.maps.MapControl?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 40, 41, delegate2(guidOf(0xf250dd93u, 0xe636u, 0x51efu, 0xbc93ee78d431a6bduL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.xaml.controls.maps.MapControl(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onLoadingStatusChanged(handler: (windows.ui.xaml.controls.maps.MapControl?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 42, 43, delegate2(guidOf(0xf250dd93u, 0xe636u, 0x51efu, 0xbc93ee78d431a6bduL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.xaml.controls.maps.MapControl(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onMapDoubleTapped(handler: (windows.ui.xaml.controls.maps.MapControl?, windows.ui.xaml.controls.maps.MapInputEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 44, 45, delegate2(guidOf(0xb92f6816u, 0x4d0au, 0x52c2u, 0x986894b5c942007euL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.xaml.controls.maps.MapControl(it) }
            val p1 = lent(a1) { windows.ui.xaml.controls.maps.MapInputEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onMapHolding(handler: (windows.ui.xaml.controls.maps.MapControl?, windows.ui.xaml.controls.maps.MapInputEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 46, 47, delegate2(guidOf(0xb92f6816u, 0x4d0au, 0x52c2u, 0x986894b5c942007euL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.xaml.controls.maps.MapControl(it) }
            val p1 = lent(a1) { windows.ui.xaml.controls.maps.MapInputEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onMapTapped(handler: (windows.ui.xaml.controls.maps.MapControl?, windows.ui.xaml.controls.maps.MapInputEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 48, 49, delegate2(guidOf(0xb92f6816u, 0x4d0au, 0x52c2u, 0x986894b5c942007euL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.xaml.controls.maps.MapControl(it) }
            val p1 = lent(a1) { windows.ui.xaml.controls.maps.MapInputEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onPitchChanged(handler: (windows.ui.xaml.controls.maps.MapControl?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 50, 51, delegate2(guidOf(0xf250dd93u, 0xe636u, 0x51efu, 0xbc93ee78d431a6bduL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.xaml.controls.maps.MapControl(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onTransformOriginChanged(handler: (windows.ui.xaml.controls.maps.MapControl?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 52, 53, delegate2(guidOf(0xf250dd93u, 0xe636u, 0x51efu, 0xbc93ee78d431a6bduL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.xaml.controls.maps.MapControl(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onZoomLevelChanged(handler: (windows.ui.xaml.controls.maps.MapControl?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 54, 55, delegate2(guidOf(0xf250dd93u, 0xe636u, 0x51efu, 0xbc93ee78d431a6bduL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.xaml.controls.maps.MapControl(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun findMapElementsAtOffset(offset: windows.foundation.Point): windows.ui.xaml.controls.maps.IVectorView_MapElement? = memScoped {
        val s0 = allocArray<LongVar>(1)
        offset.write(s0)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapControl_56(ptr, byValue(s0, 8L), out.ptr))
        out.value?.let { windows.ui.xaml.controls.maps.IVectorView_MapElement(it) }
    }
    suspend fun trySetViewBoundsAsync(bounds: windows.devices.geolocation.GeoboundingBox?, margin: Inspectable?, animation: Int): Boolean {
        val operation = memScoped {
            val q1 = margin?.let { query(it.ptr, guidOf(0xa19f7ba8u, 0xd8cdu, 0x5df2u, 0xab44fefd26644484uL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapControl_60(ptr, bounds?.ptr, q1, animation, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xc1d3d1a2u, 0xae17u, 0x5a5fu, 0xb5a2bdcc8844889auL)) { op ->
            memScoped {
                val out = alloc<UByteVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value.toInt() != 0
            }
        }
    }
    suspend fun trySetViewAsync(center: windows.devices.geolocation.Geopoint?): Boolean {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapControl_61(ptr, center?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xc1d3d1a2u, 0xae17u, 0x5a5fu, 0xb5a2bdcc8844889auL)) { op ->
            memScoped {
                val out = alloc<UByteVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value.toInt() != 0
            }
        }
    }
    suspend fun trySetViewAsync(center: windows.devices.geolocation.Geopoint?, zoomLevel: Inspectable?): Boolean {
        val operation = memScoped {
            val q1 = zoomLevel?.let { query(it.ptr, guidOf(0x2f2d6c29u, 0x5473u, 0x5f3eu, 0x92e796572bb990e2uL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapControl_62(ptr, center?.ptr, q1, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xc1d3d1a2u, 0xae17u, 0x5a5fu, 0xb5a2bdcc8844889auL)) { op ->
            memScoped {
                val out = alloc<UByteVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value.toInt() != 0
            }
        }
    }
    suspend fun trySetViewAsync(center: windows.devices.geolocation.Geopoint?, zoomLevel: Inspectable?, heading: Inspectable?, desiredPitch: Inspectable?): Boolean {
        val operation = memScoped {
            val q1 = zoomLevel?.let { query(it.ptr, guidOf(0x2f2d6c29u, 0x5473u, 0x5f3eu, 0x92e796572bb990e2uL)) }
            val q2 = heading?.let { query(it.ptr, guidOf(0x2f2d6c29u, 0x5473u, 0x5f3eu, 0x92e796572bb990e2uL)) }
            val q3 = desiredPitch?.let { query(it.ptr, guidOf(0x2f2d6c29u, 0x5473u, 0x5f3eu, 0x92e796572bb990e2uL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapControl_63(ptr, center?.ptr, q1, q2, q3, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xc1d3d1a2u, 0xae17u, 0x5a5fu, 0xb5a2bdcc8844889auL)) { op ->
            memScoped {
                val out = alloc<UByteVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value.toInt() != 0
            }
        }
    }
    suspend fun trySetViewAsync(center: windows.devices.geolocation.Geopoint?, zoomLevel: Inspectable?, heading: Inspectable?, desiredPitch: Inspectable?, animation: Int): Boolean {
        val operation = memScoped {
            val q1 = zoomLevel?.let { query(it.ptr, guidOf(0x2f2d6c29u, 0x5473u, 0x5f3eu, 0x92e796572bb990e2uL)) }
            val q2 = heading?.let { query(it.ptr, guidOf(0x2f2d6c29u, 0x5473u, 0x5f3eu, 0x92e796572bb990e2uL)) }
            val q3 = desiredPitch?.let { query(it.ptr, guidOf(0x2f2d6c29u, 0x5473u, 0x5f3eu, 0x92e796572bb990e2uL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapControl_64(ptr, center?.ptr, q1, q2, q3, animation, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xc1d3d1a2u, 0xae17u, 0x5a5fu, 0xb5a2bdcc8844889auL)) { op ->
            memScoped {
                val out = alloc<UByteVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value.toInt() != 0
            }
        }
    }
    var businessLandmarksVisible: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMapControl2_6(query(this@MapControl.ptr, guidOf(0xe1fd644du, 0x96ecu, 0x4065u, 0xb0f075281da3654duL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIMapControl2_7(query(this@MapControl.ptr, guidOf(0xe1fd644du, 0x96ecu, 0x4065u, 0xb0f075281da3654duL)), (if (value) 1 else 0).toUByte()))
        }
    var transitFeaturesVisible: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMapControl2_8(query(this@MapControl.ptr, guidOf(0xe1fd644du, 0x96ecu, 0x4065u, 0xb0f075281da3654duL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIMapControl2_9(query(this@MapControl.ptr, guidOf(0xe1fd644du, 0x96ecu, 0x4065u, 0xb0f075281da3654duL)), (if (value) 1 else 0).toUByte()))
        }
    var panInteractionMode: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMapControl2_10(query(this@MapControl.ptr, guidOf(0xe1fd644du, 0x96ecu, 0x4065u, 0xb0f075281da3654duL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIMapControl2_11(query(this@MapControl.ptr, guidOf(0xe1fd644du, 0x96ecu, 0x4065u, 0xb0f075281da3654duL)), value))
        }
    var rotateInteractionMode: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMapControl2_12(query(this@MapControl.ptr, guidOf(0xe1fd644du, 0x96ecu, 0x4065u, 0xb0f075281da3654duL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIMapControl2_13(query(this@MapControl.ptr, guidOf(0xe1fd644du, 0x96ecu, 0x4065u, 0xb0f075281da3654duL)), value))
        }
    var tiltInteractionMode: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMapControl2_14(query(this@MapControl.ptr, guidOf(0xe1fd644du, 0x96ecu, 0x4065u, 0xb0f075281da3654duL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIMapControl2_15(query(this@MapControl.ptr, guidOf(0xe1fd644du, 0x96ecu, 0x4065u, 0xb0f075281da3654duL)), value))
        }
    var zoomInteractionMode: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMapControl2_16(query(this@MapControl.ptr, guidOf(0xe1fd644du, 0x96ecu, 0x4065u, 0xb0f075281da3654duL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIMapControl2_17(query(this@MapControl.ptr, guidOf(0xe1fd644du, 0x96ecu, 0x4065u, 0xb0f075281da3654duL)), value))
        }
    val is3DSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMapControl2_18(query(this@MapControl.ptr, guidOf(0xe1fd644du, 0x96ecu, 0x4065u, 0xb0f075281da3654duL)), out.ptr))
        out.value.toInt() != 0
    }
    val isStreetsideSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMapControl2_19(query(this@MapControl.ptr, guidOf(0xe1fd644du, 0x96ecu, 0x4065u, 0xb0f075281da3654duL)), out.ptr))
        out.value.toInt() != 0
    }
    var scene: windows.ui.xaml.controls.maps.MapScene?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapControl2_20(query(this@MapControl.ptr, guidOf(0xe1fd644du, 0x96ecu, 0x4065u, 0xb0f075281da3654duL)), out.ptr))
        out.value?.let { windows.ui.xaml.controls.maps.MapScene(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIMapControl2_21(query(this@MapControl.ptr, guidOf(0xe1fd644du, 0x96ecu, 0x4065u, 0xb0f075281da3654duL)), value?.ptr))
        }
    val actualCamera: windows.ui.xaml.controls.maps.MapCamera? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapControl2_22(query(this@MapControl.ptr, guidOf(0xe1fd644du, 0x96ecu, 0x4065u, 0xb0f075281da3654duL)), out.ptr))
        out.value?.let { windows.ui.xaml.controls.maps.MapCamera(it) }
    }
    val targetCamera: windows.ui.xaml.controls.maps.MapCamera? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapControl2_23(query(this@MapControl.ptr, guidOf(0xe1fd644du, 0x96ecu, 0x4065u, 0xb0f075281da3654duL)), out.ptr))
        out.value?.let { windows.ui.xaml.controls.maps.MapCamera(it) }
    }
    var customExperience: windows.ui.xaml.controls.maps.MapCustomExperience?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapControl2_24(query(this@MapControl.ptr, guidOf(0xe1fd644du, 0x96ecu, 0x4065u, 0xb0f075281da3654duL)), out.ptr))
        out.value?.let { windows.ui.xaml.controls.maps.MapCustomExperience(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIMapControl2_25(query(this@MapControl.ptr, guidOf(0xe1fd644du, 0x96ecu, 0x4065u, 0xb0f075281da3654duL)), value?.ptr))
        }
    fun onMapElementClick(handler: (windows.ui.xaml.controls.maps.MapControl?, windows.ui.xaml.controls.maps.MapElementClickEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@MapControl.ptr, guidOf(0xe1fd644du, 0x96ecu, 0x4065u, 0xb0f075281da3654duL)), 26, 27, delegate2(guidOf(0x4c7821a1u, 0xd570u, 0x597du, 0xacc7068853c4ab27uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.xaml.controls.maps.MapControl(it) }
            val p1 = lent(a1) { windows.ui.xaml.controls.maps.MapElementClickEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onMapElementPointerEntered(handler: (windows.ui.xaml.controls.maps.MapControl?, windows.ui.xaml.controls.maps.MapElementPointerEnteredEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@MapControl.ptr, guidOf(0xe1fd644du, 0x96ecu, 0x4065u, 0xb0f075281da3654duL)), 28, 29, delegate2(guidOf(0xca2638e5u, 0x7c33u, 0x5b90u, 0x9b66273731fc7091uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.xaml.controls.maps.MapControl(it) }
            val p1 = lent(a1) { windows.ui.xaml.controls.maps.MapElementPointerEnteredEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onMapElementPointerExited(handler: (windows.ui.xaml.controls.maps.MapControl?, windows.ui.xaml.controls.maps.MapElementPointerExitedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@MapControl.ptr, guidOf(0xe1fd644du, 0x96ecu, 0x4065u, 0xb0f075281da3654duL)), 30, 31, delegate2(guidOf(0xf6a7bfd1u, 0x2c79u, 0x5191u, 0xb38275b141d18846uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.xaml.controls.maps.MapControl(it) }
            val p1 = lent(a1) { windows.ui.xaml.controls.maps.MapElementPointerExitedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onActualCameraChanged(handler: (windows.ui.xaml.controls.maps.MapControl?, windows.ui.xaml.controls.maps.MapActualCameraChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@MapControl.ptr, guidOf(0xe1fd644du, 0x96ecu, 0x4065u, 0xb0f075281da3654duL)), 32, 33, delegate2(guidOf(0x1b536ae0u, 0x8b0u, 0x5c54u, 0xbb30679e6a875d61uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.xaml.controls.maps.MapControl(it) }
            val p1 = lent(a1) { windows.ui.xaml.controls.maps.MapActualCameraChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onActualCameraChanging(handler: (windows.ui.xaml.controls.maps.MapControl?, windows.ui.xaml.controls.maps.MapActualCameraChangingEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@MapControl.ptr, guidOf(0xe1fd644du, 0x96ecu, 0x4065u, 0xb0f075281da3654duL)), 34, 35, delegate2(guidOf(0x78bfb71bu, 0x2d80u, 0x50e1u, 0xa2e9e5667ff89ef2uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.xaml.controls.maps.MapControl(it) }
            val p1 = lent(a1) { windows.ui.xaml.controls.maps.MapActualCameraChangingEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onTargetCameraChanged(handler: (windows.ui.xaml.controls.maps.MapControl?, windows.ui.xaml.controls.maps.MapTargetCameraChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@MapControl.ptr, guidOf(0xe1fd644du, 0x96ecu, 0x4065u, 0xb0f075281da3654duL)), 36, 37, delegate2(guidOf(0x2671c2ddu, 0xe212u, 0x5e43u, 0x80e2ab6ff3f3086cuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.xaml.controls.maps.MapControl(it) }
            val p1 = lent(a1) { windows.ui.xaml.controls.maps.MapTargetCameraChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onCustomExperienceChanged(handler: (windows.ui.xaml.controls.maps.MapControl?, windows.ui.xaml.controls.maps.MapCustomExperienceChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@MapControl.ptr, guidOf(0xe1fd644du, 0x96ecu, 0x4065u, 0xb0f075281da3654duL)), 38, 39, delegate2(guidOf(0x272cf26fu, 0x18dau, 0x599eu, 0x896f3bfbf6fb1326uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.xaml.controls.maps.MapControl(it) }
            val p1 = lent(a1) { windows.ui.xaml.controls.maps.MapCustomExperienceChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun startContinuousRotate(rateInDegreesPerSecond: Double): Unit = memScoped {
        checkHresult(abiIMapControl2_40(query(this@MapControl.ptr, guidOf(0xe1fd644du, 0x96ecu, 0x4065u, 0xb0f075281da3654duL)), rateInDegreesPerSecond))
        Unit
    }
    fun stopContinuousRotate(): Unit = memScoped {
        checkHresult(abiIMapControl2_41(query(this@MapControl.ptr, guidOf(0xe1fd644du, 0x96ecu, 0x4065u, 0xb0f075281da3654duL))))
        Unit
    }
    fun startContinuousTilt(rateInDegreesPerSecond: Double): Unit = memScoped {
        checkHresult(abiIMapControl2_42(query(this@MapControl.ptr, guidOf(0xe1fd644du, 0x96ecu, 0x4065u, 0xb0f075281da3654duL)), rateInDegreesPerSecond))
        Unit
    }
    fun stopContinuousTilt(): Unit = memScoped {
        checkHresult(abiIMapControl2_43(query(this@MapControl.ptr, guidOf(0xe1fd644du, 0x96ecu, 0x4065u, 0xb0f075281da3654duL))))
        Unit
    }
    fun startContinuousZoom(rateOfChangePerSecond: Double): Unit = memScoped {
        checkHresult(abiIMapControl2_44(query(this@MapControl.ptr, guidOf(0xe1fd644du, 0x96ecu, 0x4065u, 0xb0f075281da3654duL)), rateOfChangePerSecond))
        Unit
    }
    fun stopContinuousZoom(): Unit = memScoped {
        checkHresult(abiIMapControl2_45(query(this@MapControl.ptr, guidOf(0xe1fd644du, 0x96ecu, 0x4065u, 0xb0f075281da3654duL))))
        Unit
    }
    suspend fun tryRotateAsync(degrees: Double): Boolean {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapControl2_46(query(this@MapControl.ptr, guidOf(0xe1fd644du, 0x96ecu, 0x4065u, 0xb0f075281da3654duL)), degrees, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xc1d3d1a2u, 0xae17u, 0x5a5fu, 0xb5a2bdcc8844889auL)) { op ->
            memScoped {
                val out = alloc<UByteVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value.toInt() != 0
            }
        }
    }
    suspend fun tryRotateToAsync(angleInDegrees: Double): Boolean {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapControl2_47(query(this@MapControl.ptr, guidOf(0xe1fd644du, 0x96ecu, 0x4065u, 0xb0f075281da3654duL)), angleInDegrees, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xc1d3d1a2u, 0xae17u, 0x5a5fu, 0xb5a2bdcc8844889auL)) { op ->
            memScoped {
                val out = alloc<UByteVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value.toInt() != 0
            }
        }
    }
    suspend fun tryTiltAsync(degrees: Double): Boolean {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapControl2_48(query(this@MapControl.ptr, guidOf(0xe1fd644du, 0x96ecu, 0x4065u, 0xb0f075281da3654duL)), degrees, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xc1d3d1a2u, 0xae17u, 0x5a5fu, 0xb5a2bdcc8844889auL)) { op ->
            memScoped {
                val out = alloc<UByteVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value.toInt() != 0
            }
        }
    }
    suspend fun tryTiltToAsync(angleInDegrees: Double): Boolean {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapControl2_49(query(this@MapControl.ptr, guidOf(0xe1fd644du, 0x96ecu, 0x4065u, 0xb0f075281da3654duL)), angleInDegrees, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xc1d3d1a2u, 0xae17u, 0x5a5fu, 0xb5a2bdcc8844889auL)) { op ->
            memScoped {
                val out = alloc<UByteVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value.toInt() != 0
            }
        }
    }
    suspend fun tryZoomInAsync(): Boolean {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapControl2_50(query(this@MapControl.ptr, guidOf(0xe1fd644du, 0x96ecu, 0x4065u, 0xb0f075281da3654duL)), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xc1d3d1a2u, 0xae17u, 0x5a5fu, 0xb5a2bdcc8844889auL)) { op ->
            memScoped {
                val out = alloc<UByteVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value.toInt() != 0
            }
        }
    }
    suspend fun tryZoomOutAsync(): Boolean {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapControl2_51(query(this@MapControl.ptr, guidOf(0xe1fd644du, 0x96ecu, 0x4065u, 0xb0f075281da3654duL)), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xc1d3d1a2u, 0xae17u, 0x5a5fu, 0xb5a2bdcc8844889auL)) { op ->
            memScoped {
                val out = alloc<UByteVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value.toInt() != 0
            }
        }
    }
    suspend fun tryZoomToAsync(zoomLevel: Double): Boolean {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapControl2_52(query(this@MapControl.ptr, guidOf(0xe1fd644du, 0x96ecu, 0x4065u, 0xb0f075281da3654duL)), zoomLevel, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xc1d3d1a2u, 0xae17u, 0x5a5fu, 0xb5a2bdcc8844889auL)) { op ->
            memScoped {
                val out = alloc<UByteVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value.toInt() != 0
            }
        }
    }
    suspend fun trySetSceneAsync(scene: windows.ui.xaml.controls.maps.MapScene?): Boolean {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapControl2_53(query(this@MapControl.ptr, guidOf(0xe1fd644du, 0x96ecu, 0x4065u, 0xb0f075281da3654duL)), scene?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xc1d3d1a2u, 0xae17u, 0x5a5fu, 0xb5a2bdcc8844889auL)) { op ->
            memScoped {
                val out = alloc<UByteVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value.toInt() != 0
            }
        }
    }
    suspend fun trySetSceneAsync(scene: windows.ui.xaml.controls.maps.MapScene?, animationKind: Int): Boolean {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapControl2_54(query(this@MapControl.ptr, guidOf(0xe1fd644du, 0x96ecu, 0x4065u, 0xb0f075281da3654duL)), scene?.ptr, animationKind, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xc1d3d1a2u, 0xae17u, 0x5a5fu, 0xb5a2bdcc8844889auL)) { op ->
            memScoped {
                val out = alloc<UByteVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value.toInt() != 0
            }
        }
    }
    fun onMapRightTapped(handler: (windows.ui.xaml.controls.maps.MapControl?, windows.ui.xaml.controls.maps.MapRightTappedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@MapControl.ptr, guidOf(0x586328f8u, 0x8cddu, 0x40aeu, 0x9338af2a7be845e5uL)), 6, 7, delegate2(guidOf(0xefc52f2du, 0xad6bu, 0x59afu, 0xa0f02253d434414fuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.xaml.controls.maps.MapControl(it) }
            val p1 = lent(a1) { windows.ui.xaml.controls.maps.MapRightTappedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    var businessLandmarksEnabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMapControl4_6(query(this@MapControl.ptr, guidOf(0x68f132au, 0x1817u, 0x466du, 0xb7ce419b3f8e248buL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIMapControl4_7(query(this@MapControl.ptr, guidOf(0x68f132au, 0x1817u, 0x466du, 0xb7ce419b3f8e248buL)), (if (value) 1 else 0).toUByte()))
        }
    var transitFeaturesEnabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMapControl4_8(query(this@MapControl.ptr, guidOf(0x68f132au, 0x1817u, 0x466du, 0xb7ce419b3f8e248buL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIMapControl4_9(query(this@MapControl.ptr, guidOf(0x68f132au, 0x1817u, 0x466du, 0xb7ce419b3f8e248buL)), (if (value) 1 else 0).toUByte()))
        }
    fun getVisibleRegion(region: Int): windows.devices.geolocation.Geopath? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapControl4_10(query(this@MapControl.ptr, guidOf(0x68f132au, 0x1817u, 0x466du, 0xb7ce419b3f8e248buL)), region, out.ptr))
        out.value?.let { windows.devices.geolocation.Geopath(it) }
    }
    var mapProjection: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMapControl5_6(query(this@MapControl.ptr, guidOf(0xdd9b0ffdu, 0x7823u, 0x46a2u, 0x82c965ddac4f365fuL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIMapControl5_7(query(this@MapControl.ptr, guidOf(0xdd9b0ffdu, 0x7823u, 0x46a2u, 0x82c965ddac4f365fuL)), value))
        }
    var styleSheet: windows.ui.xaml.controls.maps.MapStyleSheet?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapControl5_8(query(this@MapControl.ptr, guidOf(0xdd9b0ffdu, 0x7823u, 0x46a2u, 0x82c965ddac4f365fuL)), out.ptr))
        out.value?.let { windows.ui.xaml.controls.maps.MapStyleSheet(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIMapControl5_9(query(this@MapControl.ptr, guidOf(0xdd9b0ffdu, 0x7823u, 0x46a2u, 0x82c965ddac4f365fuL)), value?.ptr))
        }
    var viewPadding: windows.ui.xaml.Thickness
        get() = memScoped {
        val out = allocArray<LongVar>(4)
        checkHresult(abiIMapControl5_10(query(this@MapControl.ptr, guidOf(0xdd9b0ffdu, 0x7823u, 0x46a2u, 0x82c965ddac4f365fuL)), out))
        windows.ui.xaml.Thickness.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(4)
            value.write(s0)
            checkHresult(abiIMapControl5_11(query(this@MapControl.ptr, guidOf(0xdd9b0ffdu, 0x7823u, 0x46a2u, 0x82c965ddac4f365fuL)), byValue(s0, 32L)))
        }
    fun onMapContextRequested(handler: (windows.ui.xaml.controls.maps.MapControl?, windows.ui.xaml.controls.maps.MapContextRequestedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@MapControl.ptr, guidOf(0xdd9b0ffdu, 0x7823u, 0x46a2u, 0x82c965ddac4f365fuL)), 12, 13, delegate2(guidOf(0xe5239641u, 0xba1fu, 0x5d89u, 0xaae1c7b499a47b0cuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.xaml.controls.maps.MapControl(it) }
            val p1 = lent(a1) { windows.ui.xaml.controls.maps.MapContextRequestedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun findMapElementsAtOffset(offset: windows.foundation.Point, radius: Double): windows.ui.xaml.controls.maps.IVectorView_MapElement? = memScoped {
        val s0 = allocArray<LongVar>(1)
        offset.write(s0)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapControl5_14(query(this@MapControl.ptr, guidOf(0xdd9b0ffdu, 0x7823u, 0x46a2u, 0x82c965ddac4f365fuL)), byValue(s0, 8L), radius, out.ptr))
        out.value?.let { windows.ui.xaml.controls.maps.IVectorView_MapElement(it) }
    }
    fun startContinuousPan(horizontalPixelsPerSecond: Double, verticalPixelsPerSecond: Double): Unit = memScoped {
        checkHresult(abiIMapControl5_16(query(this@MapControl.ptr, guidOf(0xdd9b0ffdu, 0x7823u, 0x46a2u, 0x82c965ddac4f365fuL)), horizontalPixelsPerSecond, verticalPixelsPerSecond))
        Unit
    }
    fun stopContinuousPan(): Unit = memScoped {
        checkHresult(abiIMapControl5_17(query(this@MapControl.ptr, guidOf(0xdd9b0ffdu, 0x7823u, 0x46a2u, 0x82c965ddac4f365fuL))))
        Unit
    }
    suspend fun tryPanAsync(horizontalPixels: Double, verticalPixels: Double): Boolean {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapControl5_18(query(this@MapControl.ptr, guidOf(0xdd9b0ffdu, 0x7823u, 0x46a2u, 0x82c965ddac4f365fuL)), horizontalPixels, verticalPixels, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xc1d3d1a2u, 0xae17u, 0x5a5fu, 0xb5a2bdcc8844889auL)) { op ->
            memScoped {
                val out = alloc<UByteVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value.toInt() != 0
            }
        }
    }
    suspend fun tryPanToAsync(location: windows.devices.geolocation.Geopoint?): Boolean {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapControl5_19(query(this@MapControl.ptr, guidOf(0xdd9b0ffdu, 0x7823u, 0x46a2u, 0x82c965ddac4f365fuL)), location?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xc1d3d1a2u, 0xae17u, 0x5a5fu, 0xb5a2bdcc8844889auL)) { op ->
            memScoped {
                val out = alloc<UByteVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value.toInt() != 0
            }
        }
    }
    var layers: windows.ui.xaml.controls.maps.IVector_MapLayer?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapControl6_6(query(this@MapControl.ptr, guidOf(0xb0da89a2u, 0x1041u, 0x4beau, 0xb88a12ac9a82e0e2uL)), out.ptr))
        out.value?.let { windows.ui.xaml.controls.maps.IVector_MapLayer(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x62782500u, 0xa9ccu, 0x57f1u, 0xb81b6ebcc9212245uL)) }
            checkHresult(abiIMapControl6_7(query(this@MapControl.ptr, guidOf(0xb0da89a2u, 0x1041u, 0x4beau, 0xb88a12ac9a82e0e2uL)), q0))
        }
    var region: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapControl7_6(query(this@MapControl.ptr, guidOf(0xd86e453u, 0xc1fu, 0x4f7eu, 0xae664ad0b4987857uL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIMapControl7_7(query(this@MapControl.ptr, guidOf(0xd86e453u, 0xc1fu, 0x4f7eu, 0xae664ad0b4987857uL)), h0))
        }
    val canTiltDown: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMapControl8_6(query(this@MapControl.ptr, guidOf(0x9e9c46u, 0x724du, 0x53cau, 0x94217a48fc731523uL)), out.ptr))
        out.value.toInt() != 0
    }
    val canTiltUp: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMapControl8_7(query(this@MapControl.ptr, guidOf(0x9e9c46u, 0x724du, 0x53cau, 0x94217a48fc731523uL)), out.ptr))
        out.value.toInt() != 0
    }
    val canZoomIn: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMapControl8_8(query(this@MapControl.ptr, guidOf(0x9e9c46u, 0x724du, 0x53cau, 0x94217a48fc731523uL)), out.ptr))
        out.value.toInt() != 0
    }
    val canZoomOut: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMapControl8_9(query(this@MapControl.ptr, guidOf(0x9e9c46u, 0x724du, 0x53cau, 0x94217a48fc731523uL)), out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x42d0b851u, 0x5256u, 0x4747u, 0x9e6c0d11e966141euL)
        val mapProjectionProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapControlStatics5_6(factory("Windows.UI.Xaml.Controls.Maps.MapControl", guidOf(0x9626f00u, 0xb7ddu, 0x4189u, 0xa7f7830c412deea3uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val styleSheetProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapControlStatics5_7(factory("Windows.UI.Xaml.Controls.Maps.MapControl", guidOf(0x9626f00u, 0xb7ddu, 0x4189u, 0xa7f7830c412deea3uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val viewPaddingProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapControlStatics5_8(factory("Windows.UI.Xaml.Controls.Maps.MapControl", guidOf(0x9626f00u, 0xb7ddu, 0x4189u, 0xa7f7830c412deea3uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val centerProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapControlStatics_6(factory("Windows.UI.Xaml.Controls.Maps.MapControl", guidOf(0xc2c61795u, 0x2147u, 0x4f0au, 0x942a5493a85de807uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val childrenProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapControlStatics_7(factory("Windows.UI.Xaml.Controls.Maps.MapControl", guidOf(0xc2c61795u, 0x2147u, 0x4f0au, 0x942a5493a85de807uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val colorSchemeProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapControlStatics_8(factory("Windows.UI.Xaml.Controls.Maps.MapControl", guidOf(0xc2c61795u, 0x2147u, 0x4f0au, 0x942a5493a85de807uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val desiredPitchProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapControlStatics_9(factory("Windows.UI.Xaml.Controls.Maps.MapControl", guidOf(0xc2c61795u, 0x2147u, 0x4f0au, 0x942a5493a85de807uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val headingProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapControlStatics_10(factory("Windows.UI.Xaml.Controls.Maps.MapControl", guidOf(0xc2c61795u, 0x2147u, 0x4f0au, 0x942a5493a85de807uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val landmarksVisibleProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapControlStatics_11(factory("Windows.UI.Xaml.Controls.Maps.MapControl", guidOf(0xc2c61795u, 0x2147u, 0x4f0au, 0x942a5493a85de807uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val loadingStatusProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapControlStatics_12(factory("Windows.UI.Xaml.Controls.Maps.MapControl", guidOf(0xc2c61795u, 0x2147u, 0x4f0au, 0x942a5493a85de807uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val mapServiceTokenProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapControlStatics_13(factory("Windows.UI.Xaml.Controls.Maps.MapControl", guidOf(0xc2c61795u, 0x2147u, 0x4f0au, 0x942a5493a85de807uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val pedestrianFeaturesVisibleProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapControlStatics_14(factory("Windows.UI.Xaml.Controls.Maps.MapControl", guidOf(0xc2c61795u, 0x2147u, 0x4f0au, 0x942a5493a85de807uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val pitchProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapControlStatics_15(factory("Windows.UI.Xaml.Controls.Maps.MapControl", guidOf(0xc2c61795u, 0x2147u, 0x4f0au, 0x942a5493a85de807uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val styleProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapControlStatics_16(factory("Windows.UI.Xaml.Controls.Maps.MapControl", guidOf(0xc2c61795u, 0x2147u, 0x4f0au, 0x942a5493a85de807uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val trafficFlowVisibleProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapControlStatics_17(factory("Windows.UI.Xaml.Controls.Maps.MapControl", guidOf(0xc2c61795u, 0x2147u, 0x4f0au, 0x942a5493a85de807uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val transformOriginProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapControlStatics_18(factory("Windows.UI.Xaml.Controls.Maps.MapControl", guidOf(0xc2c61795u, 0x2147u, 0x4f0au, 0x942a5493a85de807uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val watermarkModeProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapControlStatics_19(factory("Windows.UI.Xaml.Controls.Maps.MapControl", guidOf(0xc2c61795u, 0x2147u, 0x4f0au, 0x942a5493a85de807uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val zoomLevelProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapControlStatics_20(factory("Windows.UI.Xaml.Controls.Maps.MapControl", guidOf(0xc2c61795u, 0x2147u, 0x4f0au, 0x942a5493a85de807uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val mapElementsProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapControlStatics_21(factory("Windows.UI.Xaml.Controls.Maps.MapControl", guidOf(0xc2c61795u, 0x2147u, 0x4f0au, 0x942a5493a85de807uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val routesProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapControlStatics_22(factory("Windows.UI.Xaml.Controls.Maps.MapControl", guidOf(0xc2c61795u, 0x2147u, 0x4f0au, 0x942a5493a85de807uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val tileSourcesProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapControlStatics_23(factory("Windows.UI.Xaml.Controls.Maps.MapControl", guidOf(0xc2c61795u, 0x2147u, 0x4f0au, 0x942a5493a85de807uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val locationProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapControlStatics_24(factory("Windows.UI.Xaml.Controls.Maps.MapControl", guidOf(0xc2c61795u, 0x2147u, 0x4f0au, 0x942a5493a85de807uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        fun getLocation(element: windows.ui.xaml.DependencyObject?): windows.devices.geolocation.Geopoint? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapControlStatics_25(factory("Windows.UI.Xaml.Controls.Maps.MapControl", guidOf(0xc2c61795u, 0x2147u, 0x4f0au, 0x942a5493a85de807uL)), element?.ptr, out.ptr))
            out.value?.let { windows.devices.geolocation.Geopoint(it) }
        }
    
        fun setLocation(element: windows.ui.xaml.DependencyObject?, value0: windows.devices.geolocation.Geopoint?): Unit = memScoped {
            checkHresult(abiIMapControlStatics_26(factory("Windows.UI.Xaml.Controls.Maps.MapControl", guidOf(0xc2c61795u, 0x2147u, 0x4f0au, 0x942a5493a85de807uL)), element?.ptr, value0?.ptr))
            Unit
        }
    
        val normalizedAnchorPointProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapControlStatics_27(factory("Windows.UI.Xaml.Controls.Maps.MapControl", guidOf(0xc2c61795u, 0x2147u, 0x4f0au, 0x942a5493a85de807uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        fun getNormalizedAnchorPoint(element: windows.ui.xaml.DependencyObject?): windows.foundation.Point = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiIMapControlStatics_28(factory("Windows.UI.Xaml.Controls.Maps.MapControl", guidOf(0xc2c61795u, 0x2147u, 0x4f0au, 0x942a5493a85de807uL)), element?.ptr, out))
            windows.foundation.Point.read(out)
        }
    
        fun setNormalizedAnchorPoint(element: windows.ui.xaml.DependencyObject?, value0: windows.foundation.Point): Unit = memScoped {
            val s1 = allocArray<LongVar>(1)
            value0.write(s1)
            checkHresult(abiIMapControlStatics_29(factory("Windows.UI.Xaml.Controls.Maps.MapControl", guidOf(0xc2c61795u, 0x2147u, 0x4f0au, 0x942a5493a85de807uL)), element?.ptr, byValue(s1, 8L)))
            Unit
        }
    
        val regionProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapControlStatics7_6(factory("Windows.UI.Xaml.Controls.Maps.MapControl", guidOf(0x55f1ac4du, 0x72c2u, 0x46b2u, 0xb7ae790260be641buL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val businessLandmarksEnabledProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapControlStatics4_6(factory("Windows.UI.Xaml.Controls.Maps.MapControl", guidOf(0xfe785d97u, 0x5d13u, 0x4fa1u, 0xbf1d84061768c183uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val transitFeaturesEnabledProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapControlStatics4_7(factory("Windows.UI.Xaml.Controls.Maps.MapControl", guidOf(0xfe785d97u, 0x5d13u, 0x4fa1u, 0xbf1d84061768c183uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val canTiltDownProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapControlStatics8_6(factory("Windows.UI.Xaml.Controls.Maps.MapControl", guidOf(0xadb7a7b0u, 0x605u, 0x592cu, 0xbf9dd10bdc2be47buL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val canTiltUpProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapControlStatics8_7(factory("Windows.UI.Xaml.Controls.Maps.MapControl", guidOf(0xadb7a7b0u, 0x605u, 0x592cu, 0xbf9dd10bdc2be47buL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val canZoomInProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapControlStatics8_8(factory("Windows.UI.Xaml.Controls.Maps.MapControl", guidOf(0xadb7a7b0u, 0x605u, 0x592cu, 0xbf9dd10bdc2be47buL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val canZoomOutProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapControlStatics8_9(factory("Windows.UI.Xaml.Controls.Maps.MapControl", guidOf(0xadb7a7b0u, 0x605u, 0x592cu, 0xbf9dd10bdc2be47buL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val layersProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapControlStatics6_6(factory("Windows.UI.Xaml.Controls.Maps.MapControl", guidOf(0x3ccfdd7fu, 0x24d1u, 0x40a2u, 0x8351b3063a8c95a4uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val businessLandmarksVisibleProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapControlStatics2_6(factory("Windows.UI.Xaml.Controls.Maps.MapControl", guidOf(0x4852b93u, 0xb446u, 0x4d31u, 0x97521ec69a5996aeuL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val transitFeaturesVisibleProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapControlStatics2_7(factory("Windows.UI.Xaml.Controls.Maps.MapControl", guidOf(0x4852b93u, 0xb446u, 0x4d31u, 0x97521ec69a5996aeuL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val panInteractionModeProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapControlStatics2_8(factory("Windows.UI.Xaml.Controls.Maps.MapControl", guidOf(0x4852b93u, 0xb446u, 0x4d31u, 0x97521ec69a5996aeuL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val rotateInteractionModeProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapControlStatics2_9(factory("Windows.UI.Xaml.Controls.Maps.MapControl", guidOf(0x4852b93u, 0xb446u, 0x4d31u, 0x97521ec69a5996aeuL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val tiltInteractionModeProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapControlStatics2_10(factory("Windows.UI.Xaml.Controls.Maps.MapControl", guidOf(0x4852b93u, 0xb446u, 0x4d31u, 0x97521ec69a5996aeuL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val zoomInteractionModeProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapControlStatics2_11(factory("Windows.UI.Xaml.Controls.Maps.MapControl", guidOf(0x4852b93u, 0xb446u, 0x4d31u, 0x97521ec69a5996aeuL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val is3DSupportedProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapControlStatics2_12(factory("Windows.UI.Xaml.Controls.Maps.MapControl", guidOf(0x4852b93u, 0xb446u, 0x4d31u, 0x97521ec69a5996aeuL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val isStreetsideSupportedProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapControlStatics2_13(factory("Windows.UI.Xaml.Controls.Maps.MapControl", guidOf(0x4852b93u, 0xb446u, 0x4d31u, 0x97521ec69a5996aeuL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val sceneProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapControlStatics2_14(factory("Windows.UI.Xaml.Controls.Maps.MapControl", guidOf(0x4852b93u, 0xb446u, 0x4d31u, 0x97521ec69a5996aeuL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
    }
}

val IID_IVectorView_LocalLocation: CValue<GUID> get() = guidOf(0x619192f2u, 0x4f9du, 0x5629u, 0xab01b18512503d73uL)

class IVectorView_LocalLocation(ptr: COpaquePointer) : ComVector<windows.services.maps.localsearch.LocalLocation?>(ptr) {
    override operator fun get(index: UInt): windows.services.maps.localsearch.LocalLocation? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_28804(ptr, index, out.ptr))
        out.value?.let { windows.services.maps.localsearch.LocalLocation(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_28805(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x619192f2u, 0x4f9du, 0x5629u, 0xab01b18512503d73uL)
    }
}

private fun abiIMapControlBusinessLandmarkClickEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MapControlBusinessLandmarkClickEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Controls.Maps.MapControlBusinessLandmarkClickEventArgs"))
    val localLocations: windows.ui.xaml.controls.maps.IVectorView_LocalLocation? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapControlBusinessLandmarkClickEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.controls.maps.IVectorView_LocalLocation(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5e464922u, 0x4a1au, 0x4797u, 0xbeb75cf7754cb867uL)
    }
}

private fun abiIMapControlBusinessLandmarkPointerEnteredEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MapControlBusinessLandmarkPointerEnteredEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Controls.Maps.MapControlBusinessLandmarkPointerEnteredEventArgs"))
    val localLocations: windows.ui.xaml.controls.maps.IVectorView_LocalLocation? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapControlBusinessLandmarkPointerEnteredEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.controls.maps.IVectorView_LocalLocation(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5e4081a6u, 0xea98u, 0x4f95u, 0x8caf5b42696ff504uL)
    }
}

private fun abiIMapControlBusinessLandmarkPointerExitedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MapControlBusinessLandmarkPointerExitedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Controls.Maps.MapControlBusinessLandmarkPointerExitedEventArgs"))
    val localLocations: windows.ui.xaml.controls.maps.IVectorView_LocalLocation? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapControlBusinessLandmarkPointerExitedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.controls.maps.IVectorView_LocalLocation(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2bb52cafu, 0xf24au, 0x46d0u, 0xb46365f719731057uL)
    }
}

private fun abiIMapControlBusinessLandmarkRightTappedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MapControlBusinessLandmarkRightTappedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Controls.Maps.MapControlBusinessLandmarkRightTappedEventArgs"))
    val localLocations: windows.ui.xaml.controls.maps.IVectorView_LocalLocation? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapControlBusinessLandmarkRightTappedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.controls.maps.IVectorView_LocalLocation(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x59ab8ae7u, 0xf184u, 0x4ab1u, 0xb0b035c8bf0654b2uL)
    }
}

private fun abiIMapControlDataHelperFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMapControlDataHelperStatics_6(self: COpaquePointer?, a0: UByte, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

class MapControlDataHelper(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(map: windows.ui.xaml.controls.maps.MapControl?) : this(newMapControlDataHelper0(map))
    fun onBusinessLandmarkClick(handler: (windows.ui.xaml.controls.maps.MapControl?, windows.ui.xaml.controls.maps.MapControlBusinessLandmarkClickEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 6, 7, delegate2(guidOf(0x3a9d75c2u, 0xa41bu, 0x5708u, 0x8c1b8e7c26e857d0uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.xaml.controls.maps.MapControl(it) }
            val p1 = lent(a1) { windows.ui.xaml.controls.maps.MapControlBusinessLandmarkClickEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onTransitFeatureClick(handler: (windows.ui.xaml.controls.maps.MapControl?, windows.ui.xaml.controls.maps.MapControlTransitFeatureClickEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 8, 9, delegate2(guidOf(0x3ec75af0u, 0x1679u, 0x53ffu, 0xbb0c376b8c441980uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.xaml.controls.maps.MapControl(it) }
            val p1 = lent(a1) { windows.ui.xaml.controls.maps.MapControlTransitFeatureClickEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onBusinessLandmarkRightTapped(handler: (windows.ui.xaml.controls.maps.MapControl?, windows.ui.xaml.controls.maps.MapControlBusinessLandmarkRightTappedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 10, 11, delegate2(guidOf(0xe3634a54u, 0x5edu, 0x5e39u, 0x9d8a03857f0ba0e7uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.xaml.controls.maps.MapControl(it) }
            val p1 = lent(a1) { windows.ui.xaml.controls.maps.MapControlBusinessLandmarkRightTappedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onTransitFeatureRightTapped(handler: (windows.ui.xaml.controls.maps.MapControl?, windows.ui.xaml.controls.maps.MapControlTransitFeatureRightTappedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 12, 13, delegate2(guidOf(0xa18b47d7u, 0x6326u, 0x5fc1u, 0x8a4088af91bb0589uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.xaml.controls.maps.MapControl(it) }
            val p1 = lent(a1) { windows.ui.xaml.controls.maps.MapControlTransitFeatureRightTappedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onBusinessLandmarkPointerEntered(handler: (windows.ui.xaml.controls.maps.MapControl?, windows.ui.xaml.controls.maps.MapControlBusinessLandmarkPointerEnteredEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@MapControlDataHelper.ptr, guidOf(0x59ce429eu, 0x562fu, 0x4c21u, 0xa6740f11decf0fb3uL)), 6, 7, delegate2(guidOf(0xfd7dabeau, 0x14u, 0x5a30u, 0x9a59bd4126a2ffb7uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.xaml.controls.maps.MapControl(it) }
            val p1 = lent(a1) { windows.ui.xaml.controls.maps.MapControlBusinessLandmarkPointerEnteredEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onTransitFeaturePointerEntered(handler: (windows.ui.xaml.controls.maps.MapControl?, windows.ui.xaml.controls.maps.MapControlTransitFeaturePointerEnteredEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@MapControlDataHelper.ptr, guidOf(0x59ce429eu, 0x562fu, 0x4c21u, 0xa6740f11decf0fb3uL)), 8, 9, delegate2(guidOf(0x166ea60bu, 0xab70u, 0x580cu, 0xbb702f79ee214ceauL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.xaml.controls.maps.MapControl(it) }
            val p1 = lent(a1) { windows.ui.xaml.controls.maps.MapControlTransitFeaturePointerEnteredEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onBusinessLandmarkPointerExited(handler: (windows.ui.xaml.controls.maps.MapControl?, windows.ui.xaml.controls.maps.MapControlBusinessLandmarkPointerExitedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@MapControlDataHelper.ptr, guidOf(0x59ce429eu, 0x562fu, 0x4c21u, 0xa6740f11decf0fb3uL)), 10, 11, delegate2(guidOf(0xc4574b81u, 0xa192u, 0x5810u, 0xb0d9cc99230fdcdcuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.xaml.controls.maps.MapControl(it) }
            val p1 = lent(a1) { windows.ui.xaml.controls.maps.MapControlBusinessLandmarkPointerExitedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onTransitFeaturePointerExited(handler: (windows.ui.xaml.controls.maps.MapControl?, windows.ui.xaml.controls.maps.MapControlTransitFeaturePointerExitedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@MapControlDataHelper.ptr, guidOf(0x59ce429eu, 0x562fu, 0x4c21u, 0xa6740f11decf0fb3uL)), 12, 13, delegate2(guidOf(0x7553fcf8u, 0xa4c2u, 0x5cc1u, 0x9a3cf0b36b756068uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.xaml.controls.maps.MapControl(it) }
            val p1 = lent(a1) { windows.ui.xaml.controls.maps.MapControlTransitFeaturePointerExitedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8bb0f09cu, 0x14abu, 0x486cu, 0x9de55a5def0205a2uL)
        fun createMapControl(rasterRenderMode: Boolean): windows.ui.xaml.controls.maps.MapControl? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapControlDataHelperStatics_6(factory("Windows.UI.Xaml.Controls.Maps.MapControlDataHelper", guidOf(0x7a6632d6u, 0xe944u, 0x4110u, 0x83cf314d0722e2e5uL)), (if (rasterRenderMode) 1 else 0).toUByte(), out.ptr))
            out.value?.let { windows.ui.xaml.controls.maps.MapControl(it) }
        }
    
    }
}

private fun newMapControlDataHelper0(map: windows.ui.xaml.controls.maps.MapControl?): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIMapControlDataHelperFactory_6(factory("Windows.UI.Xaml.Controls.Maps.MapControlDataHelper", guidOf(0x3b70aa8eu, 0x2efu, 0x469cu, 0xbbafdc2158d4289buL)), map?.ptr, out.ptr))
    out.value!!
}

private fun abiIMapControlTransitFeatureClickEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapControlTransitFeatureClickEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IMapView_String_Object: CValue<GUID> get() = guidOf(0xbb78502au, 0xf79du, 0x54fau, 0x92c990c5039fdf7euL)

class IMapView_String_Object(ptr: COpaquePointer) : Inspectable(ptr) {
    fun lookup(key: String): Inspectable? = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapView_2_6_28759(ptr, h0, out.ptr))
        out.value?.let { Inspectable(it) }
    }
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMapView_2_7_28760(ptr, out.ptr))
        out.value
    }
    operator fun contains(key: String): Boolean = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<UByteVar>()
        checkHresult(abiIMapView_2_8_28761(ptr, h0, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbb78502au, 0xf79du, 0x54fau, 0x92c990c5039fdf7euL)
    }
}

private fun abiIMapControlTransitFeatureClickEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MapControlTransitFeatureClickEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Controls.Maps.MapControlTransitFeatureClickEventArgs"))
    val displayName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapControlTransitFeatureClickEventArgs_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val location: windows.devices.geolocation.Geopoint? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapControlTransitFeatureClickEventArgs_7(ptr, out.ptr))
        out.value?.let { windows.devices.geolocation.Geopoint(it) }
    }
    val transitProperties: windows.ui.xaml.controls.maps.IMapView_String_Object? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapControlTransitFeatureClickEventArgs_8(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.controls.maps.IMapView_String_Object(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x76179969u, 0xb765u, 0x4622u, 0xb08a3072745a4541uL)
    }
}

private fun abiIMapControlTransitFeaturePointerEnteredEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapControlTransitFeaturePointerEnteredEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapControlTransitFeaturePointerEnteredEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MapControlTransitFeaturePointerEnteredEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Controls.Maps.MapControlTransitFeaturePointerEnteredEventArgs"))
    val displayName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapControlTransitFeaturePointerEnteredEventArgs_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val location: windows.devices.geolocation.Geopoint? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapControlTransitFeaturePointerEnteredEventArgs_7(ptr, out.ptr))
        out.value?.let { windows.devices.geolocation.Geopoint(it) }
    }
    val transitProperties: windows.ui.xaml.controls.maps.IMapView_String_Object? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapControlTransitFeaturePointerEnteredEventArgs_8(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.controls.maps.IMapView_String_Object(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x73911a4eu, 0xec4fu, 0x479eu, 0x94a136e081d0d897uL)
    }
}

private fun abiIMapControlTransitFeaturePointerExitedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapControlTransitFeaturePointerExitedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapControlTransitFeaturePointerExitedEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MapControlTransitFeaturePointerExitedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Controls.Maps.MapControlTransitFeaturePointerExitedEventArgs"))
    val displayName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapControlTransitFeaturePointerExitedEventArgs_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val location: windows.devices.geolocation.Geopoint? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapControlTransitFeaturePointerExitedEventArgs_7(ptr, out.ptr))
        out.value?.let { windows.devices.geolocation.Geopoint(it) }
    }
    val transitProperties: windows.ui.xaml.controls.maps.IMapView_String_Object? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapControlTransitFeaturePointerExitedEventArgs_8(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.controls.maps.IMapView_String_Object(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6a11258du, 0x448du, 0x44e7u, 0xbc69d13d497154e9uL)
    }
}

private fun abiIMapControlTransitFeatureRightTappedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapControlTransitFeatureRightTappedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapControlTransitFeatureRightTappedEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MapControlTransitFeatureRightTappedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Controls.Maps.MapControlTransitFeatureRightTappedEventArgs"))
    val displayName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapControlTransitFeatureRightTappedEventArgs_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val location: windows.devices.geolocation.Geopoint? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapControlTransitFeatureRightTappedEventArgs_7(ptr, out.ptr))
        out.value?.let { windows.devices.geolocation.Geopoint(it) }
    }
    val transitProperties: windows.ui.xaml.controls.maps.IMapView_String_Object? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapControlTransitFeatureRightTappedEventArgs_8(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.controls.maps.IMapView_String_Object(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xaea1cc49u, 0xa729u, 0x4eaeu, 0xa59a3ec9a125a028uL)
    }
}

class MapCustomExperience(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x64592866u, 0x14a3u, 0x4e5fu, 0x88838e9c500eeedeuL)
    }
}

class MapCustomExperienceChangedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Controls.Maps.MapCustomExperienceChangedEventArgs"))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb9e6fb9bu, 0x8fc1u, 0x4042u, 0xac34a61b38bb7514uL)
    }
}

private fun abiIMapElement_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapElement_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIMapElement_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapElement_9(self: COpaquePointer?, a0: UByte): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIMapElement2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapElement2_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIMapElement3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapElement3_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapElement3_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapElement3_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapElement3_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapElement3_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapElement4_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapElement4_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIMapElementStatics4_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapElementStatics2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapElementStatics3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapElementStatics3_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapElementStatics3_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapElementStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapElementStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MapElement(ptr: COpaquePointer) : Inspectable(ptr) {
    var zIndex: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMapElement_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIMapElement_7(ptr, value))
        }
    var visible: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMapElement_8(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIMapElement_9(ptr, (if (value) 1 else 0).toUByte()))
        }
    var mapTabIndex: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMapElement2_6(query(this@MapElement.ptr, guidOf(0x6619f261u, 0xfba6u, 0x4964u, 0xa7fff1af63ab9cb0uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIMapElement2_7(query(this@MapElement.ptr, guidOf(0x6619f261u, 0xfba6u, 0x4964u, 0xa7fff1af63ab9cb0uL)), value))
        }
    var mapStyleSheetEntry: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapElement3_6(query(this@MapElement.ptr, guidOf(0x13efbc59u, 0x45edu, 0x48b4u, 0x93ade3f78f8cf218uL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIMapElement3_7(query(this@MapElement.ptr, guidOf(0x13efbc59u, 0x45edu, 0x48b4u, 0x93ade3f78f8cf218uL)), h0))
        }
    var mapStyleSheetEntryState: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapElement3_8(query(this@MapElement.ptr, guidOf(0x13efbc59u, 0x45edu, 0x48b4u, 0x93ade3f78f8cf218uL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIMapElement3_9(query(this@MapElement.ptr, guidOf(0x13efbc59u, 0x45edu, 0x48b4u, 0x93ade3f78f8cf218uL)), h0))
        }
    var tag: Inspectable?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapElement3_10(query(this@MapElement.ptr, guidOf(0x13efbc59u, 0x45edu, 0x48b4u, 0x93ade3f78f8cf218uL)), out.ptr))
        out.value?.let { Inspectable(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIMapElement3_11(query(this@MapElement.ptr, guidOf(0x13efbc59u, 0x45edu, 0x48b4u, 0x93ade3f78f8cf218uL)), value?.ptr))
        }
    var isEnabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMapElement4_6(query(this@MapElement.ptr, guidOf(0x645883b6u, 0x1fc1u, 0x4cebu, 0x93bddc2c960072e9uL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIMapElement4_7(query(this@MapElement.ptr, guidOf(0x645883b6u, 0x1fc1u, 0x4cebu, 0x93bddc2c960072e9uL)), (if (value) 1 else 0).toUByte()))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd61fc4dfu, 0xb245u, 0x47f2u, 0x9ac243c058b1c903uL)
        val isEnabledProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapElementStatics4_6(factory("Windows.UI.Xaml.Controls.Maps.MapElement", guidOf(0xa4296f0bu, 0xdff8u, 0x467cu, 0x93156f6db93ee2bauL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val mapTabIndexProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapElementStatics2_6(factory("Windows.UI.Xaml.Controls.Maps.MapElement", guidOf(0x9bf72f30u, 0x80feu, 0x4f30u, 0xbcc1fa894050f676uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val mapStyleSheetEntryProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapElementStatics3_6(factory("Windows.UI.Xaml.Controls.Maps.MapElement", guidOf(0xe11ee92fu, 0x9742u, 0x49aau, 0xaad82e466bff3796uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val mapStyleSheetEntryStateProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapElementStatics3_7(factory("Windows.UI.Xaml.Controls.Maps.MapElement", guidOf(0xe11ee92fu, 0x9742u, 0x49aau, 0xaad82e466bff3796uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val tagProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapElementStatics3_8(factory("Windows.UI.Xaml.Controls.Maps.MapElement", guidOf(0xe11ee92fu, 0x9742u, 0x49aau, 0xaad82e466bff3796uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val zIndexProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapElementStatics_6(factory("Windows.UI.Xaml.Controls.Maps.MapElement", guidOf(0xe8c71cf2u, 0xbfefu, 0x4b49u, 0x8e9941b5e3789fd2uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val visibleProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapElementStatics_7(factory("Windows.UI.Xaml.Controls.Maps.MapElement", guidOf(0xe8c71cf2u, 0xbfefu, 0x4b49u, 0x8e9941b5e3789fd2uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
    }
}

private fun abiIMapElement3D_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapElement3D_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapElement3D_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapElement3D_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapElement3D_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapElement3D_11(self: COpaquePointer?, a0: Double): Int = method(self, 11).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIMapElement3D_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapElement3D_13(self: COpaquePointer?, a0: Double): Int = method(self, 13).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIMapElement3D_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapElement3D_15(self: COpaquePointer?, a0: Double): Int = method(self, 15).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIMapElement3D_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapElement3D_17(self: COpaquePointer?, a0: Long): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIMapElement3DStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapElement3DStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapElement3DStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapElement3DStatics_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapElement3DStatics_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MapElement3D(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Controls.Maps.MapElement3D"))
    var location: windows.devices.geolocation.Geopoint?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapElement3D_6(ptr, out.ptr))
        out.value?.let { windows.devices.geolocation.Geopoint(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIMapElement3D_7(ptr, value?.ptr))
        }
    var model: windows.ui.xaml.controls.maps.MapModel3D?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapElement3D_8(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.controls.maps.MapModel3D(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIMapElement3D_9(ptr, value?.ptr))
        }
    var heading: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIMapElement3D_10(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIMapElement3D_11(ptr, value))
        }
    var pitch: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIMapElement3D_12(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIMapElement3D_13(ptr, value))
        }
    var roll: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIMapElement3D_14(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIMapElement3D_15(ptr, value))
        }
    var scale: windows.foundation.numerics.Vector3
        get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiIMapElement3D_16(ptr, out))
        windows.foundation.numerics.Vector3.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(2)
            value.write(s0)
            checkHresult(abiIMapElement3D_17(ptr, byValue(s0, 12L)))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x827af8d5u, 0x3843u, 0x48e2u, 0xbd000f0644fbe6a5uL)
        val locationProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapElement3DStatics_6(factory("Windows.UI.Xaml.Controls.Maps.MapElement3D", guidOf(0x6128011au, 0x450fu, 0x442au, 0xb9d9aa815c71907auL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val headingProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapElement3DStatics_7(factory("Windows.UI.Xaml.Controls.Maps.MapElement3D", guidOf(0x6128011au, 0x450fu, 0x442au, 0xb9d9aa815c71907auL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val pitchProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapElement3DStatics_8(factory("Windows.UI.Xaml.Controls.Maps.MapElement3D", guidOf(0x6128011au, 0x450fu, 0x442au, 0xb9d9aa815c71907auL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val rollProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapElement3DStatics_9(factory("Windows.UI.Xaml.Controls.Maps.MapElement3D", guidOf(0x6128011au, 0x450fu, 0x442au, 0xb9d9aa815c71907auL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val scaleProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapElement3DStatics_10(factory("Windows.UI.Xaml.Controls.Maps.MapElement3D", guidOf(0x6128011au, 0x450fu, 0x442au, 0xb9d9aa815c71907auL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
    }
}

private fun abiIMapElementClickEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapElementClickEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapElementClickEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MapElementClickEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Controls.Maps.MapElementClickEventArgs"))
    val position: windows.foundation.Point get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIMapElementClickEventArgs_6(ptr, out))
        windows.foundation.Point.read(out)
    }
    val location: windows.devices.geolocation.Geopoint? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapElementClickEventArgs_7(ptr, out.ptr))
        out.value?.let { windows.devices.geolocation.Geopoint(it) }
    }
    val mapElements: windows.ui.xaml.controls.maps.IVector_MapElement? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapElementClickEventArgs_8(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.controls.maps.IVector_MapElement(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x40168a11u, 0xd080u, 0x4519u, 0x99a13149fb8999d0uL)
    }
}

object MapElementCollisionBehavior {
    const val Hide: Int = 0
    const val RemainVisible: Int = 1
}

private fun abiIMapElementPointerEnteredEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapElementPointerEnteredEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapElementPointerEnteredEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MapElementPointerEnteredEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Controls.Maps.MapElementPointerEnteredEventArgs"))
    val position: windows.foundation.Point get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIMapElementPointerEnteredEventArgs_6(ptr, out))
        windows.foundation.Point.read(out)
    }
    val location: windows.devices.geolocation.Geopoint? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapElementPointerEnteredEventArgs_7(ptr, out.ptr))
        out.value?.let { windows.devices.geolocation.Geopoint(it) }
    }
    val mapElement: windows.ui.xaml.controls.maps.MapElement? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapElementPointerEnteredEventArgs_8(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.controls.maps.MapElement(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xab85dd4eu, 0x91d7u, 0x4b31u, 0x8f0ad390c7d3a2efuL)
    }
}

private fun abiIMapElementPointerExitedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapElementPointerExitedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapElementPointerExitedEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MapElementPointerExitedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Controls.Maps.MapElementPointerExitedEventArgs"))
    val position: windows.foundation.Point get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIMapElementPointerExitedEventArgs_6(ptr, out))
        windows.foundation.Point.read(out)
    }
    val location: windows.devices.geolocation.Geopoint? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapElementPointerExitedEventArgs_7(ptr, out.ptr))
        out.value?.let { windows.devices.geolocation.Geopoint(it) }
    }
    val mapElement: windows.ui.xaml.controls.maps.MapElement? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapElementPointerExitedEventArgs_8(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.controls.maps.MapElement(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc1a45af9u, 0x60c9u, 0x4679u, 0x911920abc75d931fuL)
    }
}

private fun abiIMapElementsLayer_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapElementsLayer_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapElementsLayerStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MapElementsLayer(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Controls.Maps.MapElementsLayer"))
    var mapElements: windows.ui.xaml.controls.maps.IVector_MapElement?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapElementsLayer_6(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.controls.maps.IVector_MapElement(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x2773f2du, 0xbb17u, 0x56fdu, 0x96cc89f1c47f9e11uL)) }
            checkHresult(abiIMapElementsLayer_7(ptr, q0))
        }
    fun onMapElementClick(handler: (windows.ui.xaml.controls.maps.MapElementsLayer?, windows.ui.xaml.controls.maps.MapElementsLayerClickEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 8, 9, delegate2(guidOf(0xd3ee3faau, 0x6a6fu, 0x576au, 0x9900528e8eba9286uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.xaml.controls.maps.MapElementsLayer(it) }
            val p1 = lent(a1) { windows.ui.xaml.controls.maps.MapElementsLayerClickEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onMapElementPointerEntered(handler: (windows.ui.xaml.controls.maps.MapElementsLayer?, windows.ui.xaml.controls.maps.MapElementsLayerPointerEnteredEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 10, 11, delegate2(guidOf(0x3622cf53u, 0x117cu, 0x5605u, 0xb142fe47d874e26buL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.xaml.controls.maps.MapElementsLayer(it) }
            val p1 = lent(a1) { windows.ui.xaml.controls.maps.MapElementsLayerPointerEnteredEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onMapElementPointerExited(handler: (windows.ui.xaml.controls.maps.MapElementsLayer?, windows.ui.xaml.controls.maps.MapElementsLayerPointerExitedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 12, 13, delegate2(guidOf(0xd54471d2u, 0x3ddu, 0x5698u, 0xa92f5fac8a5e7668uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.xaml.controls.maps.MapElementsLayer(it) }
            val p1 = lent(a1) { windows.ui.xaml.controls.maps.MapElementsLayerPointerExitedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onMapContextRequested(handler: (windows.ui.xaml.controls.maps.MapElementsLayer?, windows.ui.xaml.controls.maps.MapElementsLayerContextRequestedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 14, 15, delegate2(guidOf(0xd4c7ecedu, 0x5053u, 0x5d3cu, 0x8cfafb19dbde4a3auL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.xaml.controls.maps.MapElementsLayer(it) }
            val p1 = lent(a1) { windows.ui.xaml.controls.maps.MapElementsLayerContextRequestedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xde79689au, 0x1efu, 0x46f4u, 0xac607c200b552610uL)
        val mapElementsProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapElementsLayerStatics_6(factory("Windows.UI.Xaml.Controls.Maps.MapElementsLayer", guidOf(0x34005727u, 0xf509u, 0x4d28u, 0x9180911c03411d74uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
    }
}

private fun abiIMapElementsLayerClickEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapElementsLayerClickEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapElementsLayerClickEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MapElementsLayerClickEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Controls.Maps.MapElementsLayerClickEventArgs"))
    val position: windows.foundation.Point get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIMapElementsLayerClickEventArgs_6(ptr, out))
        windows.foundation.Point.read(out)
    }
    val location: windows.devices.geolocation.Geopoint? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapElementsLayerClickEventArgs_7(ptr, out.ptr))
        out.value?.let { windows.devices.geolocation.Geopoint(it) }
    }
    val mapElements: windows.ui.xaml.controls.maps.IVector_MapElement? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapElementsLayerClickEventArgs_8(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.controls.maps.IVector_MapElement(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2ca7cf66u, 0xaf1bu, 0x4c05u, 0x8c85f74ae3d4677fuL)
    }
}

private fun abiIMapElementsLayerContextRequestedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapElementsLayerContextRequestedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapElementsLayerContextRequestedEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MapElementsLayerContextRequestedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Controls.Maps.MapElementsLayerContextRequestedEventArgs"))
    val position: windows.foundation.Point get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIMapElementsLayerContextRequestedEventArgs_6(ptr, out))
        windows.foundation.Point.read(out)
    }
    val location: windows.devices.geolocation.Geopoint? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapElementsLayerContextRequestedEventArgs_7(ptr, out.ptr))
        out.value?.let { windows.devices.geolocation.Geopoint(it) }
    }
    val mapElements: windows.ui.xaml.controls.maps.IVectorView_MapElement? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapElementsLayerContextRequestedEventArgs_8(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.controls.maps.IVectorView_MapElement(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xda45d0b3u, 0x7a0eu, 0x4758u, 0x808b3a637627eb0duL)
    }
}

private fun abiIMapElementsLayerPointerEnteredEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapElementsLayerPointerEnteredEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapElementsLayerPointerEnteredEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MapElementsLayerPointerEnteredEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Controls.Maps.MapElementsLayerPointerEnteredEventArgs"))
    val position: windows.foundation.Point get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIMapElementsLayerPointerEnteredEventArgs_6(ptr, out))
        windows.foundation.Point.read(out)
    }
    val location: windows.devices.geolocation.Geopoint? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapElementsLayerPointerEnteredEventArgs_7(ptr, out.ptr))
        out.value?.let { windows.devices.geolocation.Geopoint(it) }
    }
    val mapElement: windows.ui.xaml.controls.maps.MapElement? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapElementsLayerPointerEnteredEventArgs_8(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.controls.maps.MapElement(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x757fc032u, 0x4694u, 0x4404u, 0x8c89348b6b76c5e6uL)
    }
}

private fun abiIMapElementsLayerPointerExitedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapElementsLayerPointerExitedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapElementsLayerPointerExitedEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MapElementsLayerPointerExitedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Controls.Maps.MapElementsLayerPointerExitedEventArgs"))
    val position: windows.foundation.Point get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIMapElementsLayerPointerExitedEventArgs_6(ptr, out))
        windows.foundation.Point.read(out)
    }
    val location: windows.devices.geolocation.Geopoint? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapElementsLayerPointerExitedEventArgs_7(ptr, out.ptr))
        out.value?.let { windows.devices.geolocation.Geopoint(it) }
    }
    val mapElement: windows.ui.xaml.controls.maps.MapElement? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapElementsLayerPointerExitedEventArgs_8(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.controls.maps.MapElement(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x92f3c6adu, 0x3edu, 0x4c39u, 0xaf202a07ee1ccea6uL)
    }
}

private fun abiIMapIcon_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapIcon_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapIcon_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapIcon_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapIcon_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapIcon_11(self: COpaquePointer?, a0: Long): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIMapIcon_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapIcon_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapIcon2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapIcon2_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIMapIconStatics2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapIconStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapIconStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapIconStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MapIcon(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Controls.Maps.MapIcon"))
    var location: windows.devices.geolocation.Geopoint?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapIcon_6(ptr, out.ptr))
        out.value?.let { windows.devices.geolocation.Geopoint(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIMapIcon_7(ptr, value?.ptr))
        }
    var title: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapIcon_8(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIMapIcon_9(ptr, h0))
        }
    var normalizedAnchorPoint: windows.foundation.Point
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIMapIcon_10(ptr, out))
        windows.foundation.Point.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIMapIcon_11(ptr, byValue(s0, 8L)))
        }
    var image: windows.storage.streams.IRandomAccessStreamReference?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapIcon_12(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IRandomAccessStreamReference(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x33ee3134u, 0x1dd6u, 0x4e3au, 0x8067d1c162e8642buL)) }
            checkHresult(abiIMapIcon_13(ptr, q0))
        }
    var collisionBehaviorDesired: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMapIcon2_6(query(this@MapIcon.ptr, guidOf(0x611254b9u, 0xd8aau, 0x4bbdu, 0xa316badf06911d63uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIMapIcon2_7(query(this@MapIcon.ptr, guidOf(0x611254b9u, 0xd8aau, 0x4bbdu, 0xa316badf06911d63uL)), value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd2096872u, 0x23d9u, 0x4a2bu, 0x8be069f3a85482abuL)
        val collisionBehaviorDesiredProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapIconStatics2_6(factory("Windows.UI.Xaml.Controls.Maps.MapIcon", guidOf(0xff4c306au, 0xcf76u, 0x46abu, 0xa12fb603b986c696uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val locationProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapIconStatics_6(factory("Windows.UI.Xaml.Controls.Maps.MapIcon", guidOf(0xdcbc9e56u, 0x1190u, 0x4b5du, 0x9e56e5b6724aa328uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val titleProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapIconStatics_7(factory("Windows.UI.Xaml.Controls.Maps.MapIcon", guidOf(0xdcbc9e56u, 0x1190u, 0x4b5du, 0x9e56e5b6724aa328uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val normalizedAnchorPointProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapIconStatics_8(factory("Windows.UI.Xaml.Controls.Maps.MapIcon", guidOf(0xdcbc9e56u, 0x1190u, 0x4b5du, 0x9e56e5b6724aa328uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
    }
}

private fun abiIMapInputEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapInputEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MapInputEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Controls.Maps.MapInputEventArgs"))
    val position: windows.foundation.Point get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIMapInputEventArgs_6(ptr, out))
        windows.foundation.Point.read(out)
    }
    val location: windows.devices.geolocation.Geopoint? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapInputEventArgs_7(ptr, out.ptr))
        out.value?.let { windows.devices.geolocation.Geopoint(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9fc503a0u, 0xa8a2u, 0x4394u, 0x92e92247764f2f49uL)
    }
}

object MapInteractionMode {
    const val Auto: Int = 0
    const val Disabled: Int = 1
    const val GestureOnly: Int = 2
    const val PointerAndKeyboard: Int = 2
    const val ControlOnly: Int = 3
    const val GestureAndControl: Int = 4
    const val PointerKeyboardAndControl: Int = 4
    const val PointerOnly: Int = 5
}

private fun abiIMapItemsControl_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapItemsControl_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapItemsControl_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapItemsControl_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapItemsControl_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapItemsControlStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapItemsControlStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapItemsControlStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MapItemsControl(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Controls.Maps.MapItemsControl"))
    var itemsSource: Inspectable?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapItemsControl_6(ptr, out.ptr))
        out.value?.let { Inspectable(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIMapItemsControl_7(ptr, value?.ptr))
        }
    val items: windows.ui.xaml.controls.maps.IVector_DependencyObject? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapItemsControl_8(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.controls.maps.IVector_DependencyObject(it) }
    }
    var itemTemplate: windows.ui.xaml.DataTemplate?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapItemsControl_9(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.DataTemplate(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIMapItemsControl_10(ptr, value?.ptr))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x94c2c4d3u, 0xb335u, 0x42c5u, 0xb660e6a07ec3bddcuL)
        val itemsSourceProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapItemsControlStatics_6(factory("Windows.UI.Xaml.Controls.Maps.MapItemsControl", guidOf(0x33a859c7u, 0x789bu, 0x425cu, 0x8a0a32385896cb4auL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val itemsProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapItemsControlStatics_7(factory("Windows.UI.Xaml.Controls.Maps.MapItemsControl", guidOf(0x33a859c7u, 0x789bu, 0x425cu, 0x8a0a32385896cb4auL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val itemTemplateProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapItemsControlStatics_8(factory("Windows.UI.Xaml.Controls.Maps.MapItemsControl", guidOf(0x33a859c7u, 0x789bu, 0x425cu, 0x8a0a32385896cb4auL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
    }
}

private fun abiIMapLayer_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapLayer_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIMapLayer_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapLayer_9(self: COpaquePointer?, a0: UByte): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIMapLayer_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapLayer_11(self: COpaquePointer?, a0: Int): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIMapLayerStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapLayerStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapLayerStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MapLayer(ptr: COpaquePointer) : Inspectable(ptr) {
    var mapTabIndex: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMapLayer_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIMapLayer_7(ptr, value))
        }
    var visible: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMapLayer_8(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIMapLayer_9(ptr, (if (value) 1 else 0).toUByte()))
        }
    var zIndex: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMapLayer_10(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIMapLayer_11(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6d0ff9c1u, 0xa14du, 0x4f97u, 0x8f5746715b57683auL)
        val mapTabIndexProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapLayerStatics_6(factory("Windows.UI.Xaml.Controls.Maps.MapLayer", guidOf(0x9ca4a26bu, 0x5db9u, 0x4f0cu, 0xbdd5b1bffdcce946uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val visibleProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapLayerStatics_7(factory("Windows.UI.Xaml.Controls.Maps.MapLayer", guidOf(0x9ca4a26bu, 0x5db9u, 0x4f0cu, 0xbdd5b1bffdcce946uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val zIndexProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapLayerStatics_8(factory("Windows.UI.Xaml.Controls.Maps.MapLayer", guidOf(0x9ca4a26bu, 0x5db9u, 0x4f0cu, 0xbdd5b1bffdcce946uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
    }
}

object MapLoadingStatus {
    const val Loading: Int = 0
    const val Loaded: Int = 1
    const val DataUnavailable: Int = 2
    const val DownloadedMapsManagerUnavailable: Int = 3
}

val IID_IAsyncOperation_MapModel3D: CValue<GUID> get() = guidOf(0xcf0240fu, 0x7f78u, 0x535bu, 0x850cfe6231759064uL)

private fun abiIMapModel3DStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMapModel3DStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

class MapModel3D(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf8c541a1u, 0xca27u, 0x4968u, 0xa2bf9c20f06a0468uL)
        suspend fun createFrom3MFAsync(source: Inspectable?): windows.ui.xaml.controls.maps.MapModel3D? {
            val operation = memScoped {
                val q0 = source?.let { query(it.ptr, guidOf(0x33ee3134u, 0x1dd6u, 0x4e3au, 0x8067d1c162e8642buL)) }
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIMapModel3DStatics_6(factory("Windows.UI.Xaml.Controls.Maps.MapModel3D", guidOf(0x4834a480u, 0x8e56u, 0x4b0fu, 0x872d7ead103187cduL)), q0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x60ef194bu, 0xdbe0u, 0x5911u, 0xb725ecc5de298782uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.ui.xaml.controls.maps.MapModel3D(it) }
                }
            }
        }
    
        suspend fun createFrom3MFAsync(source: Inspectable?, shadingOption: Int): windows.ui.xaml.controls.maps.MapModel3D? {
            val operation = memScoped {
                val q0 = source?.let { query(it.ptr, guidOf(0x33ee3134u, 0x1dd6u, 0x4e3au, 0x8067d1c162e8642buL)) }
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIMapModel3DStatics_7(factory("Windows.UI.Xaml.Controls.Maps.MapModel3D", guidOf(0x4834a480u, 0x8e56u, 0x4b0fu, 0x872d7ead103187cduL)), q0, shadingOption, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x60ef194bu, 0xdbe0u, 0x5911u, 0xb725ecc5de298782uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.ui.xaml.controls.maps.MapModel3D(it) }
                }
            }
        }
    
    }
}

object MapModel3DShadingOption {
    const val Default: Int = 0
    const val Flat: Int = 1
    const val Smooth: Int = 2
}

object MapPanInteractionMode {
    const val Auto: Int = 0
    const val Disabled: Int = 1
}

private fun abiIMapPolygon_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapPolygon_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapPolygon_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapPolygon_9(self: COpaquePointer?, a0: Long): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIMapPolygon_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapPolygon_11(self: COpaquePointer?, a0: Double): Int = method(self, 11).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIMapPolygon_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapPolygon_13(self: COpaquePointer?, a0: UByte): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIMapPolygon_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapPolygon_15(self: COpaquePointer?, a0: Long): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

val IID_IVector_Geopath: CValue<GUID> get() = guidOf(0x7ca97e6du, 0x6893u, 0x5672u, 0xa0c7625c5090381euL)

val IID_IVectorView_Geopath: CValue<GUID> get() = guidOf(0xa83321cbu, 0x1b54u, 0x5f68u, 0x92344a824d33e371uL)

class IVectorView_Geopath(ptr: COpaquePointer) : ComVector<windows.devices.geolocation.Geopath?>(ptr) {
    override operator fun get(index: UInt): windows.devices.geolocation.Geopath? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_28804(ptr, index, out.ptr))
        out.value?.let { windows.devices.geolocation.Geopath(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_28805(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa83321cbu, 0x1b54u, 0x5f68u, 0x92344a824d33e371uL)
    }
}

class IVector_Geopath(ptr: COpaquePointer) : ComVector<windows.devices.geolocation.Geopath?>(ptr) {
    override operator fun get(index: UInt): windows.devices.geolocation.Geopath? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_28809(ptr, index, out.ptr))
        out.value?.let { windows.devices.geolocation.Geopath(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_28810(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.ui.xaml.controls.maps.IVectorView_Geopath? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_28811(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.controls.maps.IVectorView_Geopath(it) }
    }
    operator fun set(index: UInt, value0: windows.devices.geolocation.Geopath?): Unit = memScoped {
        checkHresult(abiIVector_1_10_28812(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.devices.geolocation.Geopath?): Unit = memScoped {
        checkHresult(abiIVector_1_11_28813(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_28814(ptr, index))
        Unit
    }
    fun append(value0: windows.devices.geolocation.Geopath?): Unit = memScoped {
        checkHresult(abiIVector_1_13_28815(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_28816(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_28817(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7ca97e6du, 0x6893u, 0x5672u, 0xa0c7625c5090381euL)
    }
}

private fun abiIMapPolygon2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapPolygonStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapPolygonStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapPolygonStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MapPolygon(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Controls.Maps.MapPolygon"))
    var path: windows.devices.geolocation.Geopath?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapPolygon_6(ptr, out.ptr))
        out.value?.let { windows.devices.geolocation.Geopath(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIMapPolygon_7(ptr, value?.ptr))
        }
    var strokeColor: windows.ui.Color
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIMapPolygon_8(ptr, out))
        windows.ui.Color.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIMapPolygon_9(ptr, byValue(s0, 4L)))
        }
    var strokeThickness: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIMapPolygon_10(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIMapPolygon_11(ptr, value))
        }
    var strokeDashed: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMapPolygon_12(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIMapPolygon_13(ptr, (if (value) 1 else 0).toUByte()))
        }
    var fillColor: windows.ui.Color
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIMapPolygon_14(ptr, out))
        windows.ui.Color.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIMapPolygon_15(ptr, byValue(s0, 4L)))
        }
    val paths: windows.ui.xaml.controls.maps.IVector_Geopath? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapPolygon2_6(query(this@MapPolygon.ptr, guidOf(0x96c8a11eu, 0x636bu, 0x4018u, 0x9c2eacc9122a01b2uL)), out.ptr))
        out.value?.let { windows.ui.xaml.controls.maps.IVector_Geopath(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xabda2285u, 0x4926u, 0x4c3au, 0xa5f919df7f69db3duL)
        val pathProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapPolygonStatics_6(factory("Windows.UI.Xaml.Controls.Maps.MapPolygon", guidOf(0x37f573beu, 0x97bu, 0x424cu, 0x87cc2ee042fda6d2uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val strokeThicknessProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapPolygonStatics_7(factory("Windows.UI.Xaml.Controls.Maps.MapPolygon", guidOf(0x37f573beu, 0x97bu, 0x424cu, 0x87cc2ee042fda6d2uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val strokeDashedProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapPolygonStatics_8(factory("Windows.UI.Xaml.Controls.Maps.MapPolygon", guidOf(0x37f573beu, 0x97bu, 0x424cu, 0x87cc2ee042fda6d2uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
    }
}

private fun abiIMapPolyline_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapPolyline_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapPolyline_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapPolyline_9(self: COpaquePointer?, a0: Long): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIMapPolyline_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapPolyline_11(self: COpaquePointer?, a0: Double): Int = method(self, 11).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIMapPolyline_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapPolyline_13(self: COpaquePointer?, a0: UByte): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIMapPolylineStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapPolylineStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MapPolyline(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Controls.Maps.MapPolyline"))
    var path: windows.devices.geolocation.Geopath?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapPolyline_6(ptr, out.ptr))
        out.value?.let { windows.devices.geolocation.Geopath(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIMapPolyline_7(ptr, value?.ptr))
        }
    var strokeColor: windows.ui.Color
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIMapPolyline_8(ptr, out))
        windows.ui.Color.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIMapPolyline_9(ptr, byValue(s0, 4L)))
        }
    var strokeThickness: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIMapPolyline_10(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIMapPolyline_11(ptr, value))
        }
    var strokeDashed: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMapPolyline_12(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIMapPolyline_13(ptr, (if (value) 1 else 0).toUByte()))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfbad24a2u, 0x24dfu, 0x4a86u, 0x8ffa0f8f4d9ec17duL)
        val pathProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapPolylineStatics_6(factory("Windows.UI.Xaml.Controls.Maps.MapPolyline", guidOf(0x61fde44bu, 0x1ddfu, 0x4303u, 0xb809ec87f58ad065uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val strokeDashedProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapPolylineStatics_7(factory("Windows.UI.Xaml.Controls.Maps.MapPolyline", guidOf(0x61fde44bu, 0x1ddfu, 0x4303u, 0xb809ec87f58ad065uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
    }
}

object MapProjection {
    const val WebMercator: Int = 0
    const val Globe: Int = 1
}

private fun abiIMapRightTappedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapRightTappedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MapRightTappedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Controls.Maps.MapRightTappedEventArgs"))
    val position: windows.foundation.Point get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIMapRightTappedEventArgs_6(ptr, out))
        windows.foundation.Point.read(out)
    }
    val location: windows.devices.geolocation.Geopoint? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapRightTappedEventArgs_7(ptr, out.ptr))
        out.value?.let { windows.devices.geolocation.Geopoint(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x20943171u, 0x6fe8u, 0x40a6u, 0xad0e297379b575a7uL)
    }
}

private fun abiIMapRouteView_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapRouteView_7(self: COpaquePointer?, a0: Long): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIMapRouteView_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapRouteView_9(self: COpaquePointer?, a0: Long): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIMapRouteView_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MapRouteView(ptr: COpaquePointer) : Inspectable(ptr) {
    var routeColor: windows.ui.Color
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIMapRouteView_6(ptr, out))
        windows.ui.Color.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIMapRouteView_7(ptr, byValue(s0, 4L)))
        }
    var outlineColor: windows.ui.Color
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIMapRouteView_8(ptr, out))
        windows.ui.Color.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIMapRouteView_9(ptr, byValue(s0, 4L)))
        }
    val route: windows.services.maps.MapRoute? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapRouteView_10(ptr, out.ptr))
        out.value?.let { windows.services.maps.MapRoute(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x740eaec5u, 0xbaccu, 0x41e1u, 0xa67edd6513832049uL)
    }
}

private fun abiIMapScene_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapSceneStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMapSceneStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: Double, a2: Double, a3: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Double, Double, Long) -> Int>>()!!(address(self), address(a0), a1, a2, address(a3))

private fun abiIMapSceneStatics_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMapSceneStatics_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMapSceneStatics_10(self: COpaquePointer?, a0: CPointer<*>?, a1: Double, a2: Double, a3: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Double, Double, Long) -> Int>>()!!(address(self), address(a0), a1, a2, address(a3))

private fun abiIMapSceneStatics_11(self: COpaquePointer?, a0: CPointer<*>?, a1: Double, a2: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Double, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIMapSceneStatics_12(self: COpaquePointer?, a0: CPointer<*>?, a1: Double, a2: Double, a3: Double, a4: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Double, Double, Double, Long) -> Int>>()!!(address(self), address(a0), a1, a2, a3, address(a4))

val IID_IIterable_Geopoint: CValue<GUID> get() = guidOf(0xe7617fc9u, 0x2cc7u, 0x5bd1u, 0xbc5af47260834ed8uL)

val IID_IIterator_Geopoint: CValue<GUID> get() = guidOf(0x88225b39u, 0x8be9u, 0x5c03u, 0x97148f1642d8a43fuL)

private fun abiIIterator_1_6_29112(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_7_29113(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_8_29114(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterator_Geopoint(ptr: COpaquePointer) : ComIterator<windows.devices.geolocation.Geopoint?>(ptr) {
    override val current: windows.devices.geolocation.Geopoint? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_29112(ptr, out.ptr))
        out.value?.let { windows.devices.geolocation.Geopoint(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_29113(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_29114(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x88225b39u, 0x8be9u, 0x5c03u, 0x97148f1642d8a43fuL)
    }
}

private fun abiIIterable_1_6_29115(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterable_Geopoint(ptr: COpaquePointer) : ComIterable<windows.devices.geolocation.Geopoint?>(ptr) {
    override fun first(): windows.ui.xaml.controls.maps.IIterator_Geopoint? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_29115(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.controls.maps.IIterator_Geopoint(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe7617fc9u, 0x2cc7u, 0x5bd1u, 0xbc5af47260834ed8uL)
    }
}

private fun abiIMapSceneStatics_13(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMapSceneStatics_14(self: COpaquePointer?, a0: CPointer<*>?, a1: Double, a2: Double, a3: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Double, Double, Long) -> Int>>()!!(address(self), address(a0), a1, a2, address(a3))

class MapScene(ptr: COpaquePointer) : Inspectable(ptr) {
    val targetCamera: windows.ui.xaml.controls.maps.MapCamera? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapScene_6(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.controls.maps.MapCamera(it) }
    }
    fun onTargetCameraChanged(handler: (windows.ui.xaml.controls.maps.MapScene?, windows.ui.xaml.controls.maps.MapTargetCameraChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 7, 8, delegate2(guidOf(0x766ed4a8u, 0xe810u, 0x5f78u, 0xbc969aff9f58cfcauL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.xaml.controls.maps.MapScene(it) }
            val p1 = lent(a1) { windows.ui.xaml.controls.maps.MapTargetCameraChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8bba10a9u, 0x50e7u, 0x482cu, 0x9789c688b178ac24uL)
        fun createFromBoundingBox(bounds: windows.devices.geolocation.GeoboundingBox?): windows.ui.xaml.controls.maps.MapScene? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapSceneStatics_6(factory("Windows.UI.Xaml.Controls.Maps.MapScene", guidOf(0x3e4ad6cu, 0x86ecu, 0x44d9u, 0x9597fb75b7deba0auL)), bounds?.ptr, out.ptr))
            out.value?.let { windows.ui.xaml.controls.maps.MapScene(it) }
        }
    
        fun createFromBoundingBox(bounds: windows.devices.geolocation.GeoboundingBox?, headingInDegrees: Double, pitchInDegrees: Double): windows.ui.xaml.controls.maps.MapScene? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapSceneStatics_7(factory("Windows.UI.Xaml.Controls.Maps.MapScene", guidOf(0x3e4ad6cu, 0x86ecu, 0x44d9u, 0x9597fb75b7deba0auL)), bounds?.ptr, headingInDegrees, pitchInDegrees, out.ptr))
            out.value?.let { windows.ui.xaml.controls.maps.MapScene(it) }
        }
    
        fun createFromCamera(camera: windows.ui.xaml.controls.maps.MapCamera?): windows.ui.xaml.controls.maps.MapScene? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapSceneStatics_8(factory("Windows.UI.Xaml.Controls.Maps.MapScene", guidOf(0x3e4ad6cu, 0x86ecu, 0x44d9u, 0x9597fb75b7deba0auL)), camera?.ptr, out.ptr))
            out.value?.let { windows.ui.xaml.controls.maps.MapScene(it) }
        }
    
        fun createFromLocation(location: windows.devices.geolocation.Geopoint?): windows.ui.xaml.controls.maps.MapScene? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapSceneStatics_9(factory("Windows.UI.Xaml.Controls.Maps.MapScene", guidOf(0x3e4ad6cu, 0x86ecu, 0x44d9u, 0x9597fb75b7deba0auL)), location?.ptr, out.ptr))
            out.value?.let { windows.ui.xaml.controls.maps.MapScene(it) }
        }
    
        fun createFromLocation(location: windows.devices.geolocation.Geopoint?, headingInDegrees: Double, pitchInDegrees: Double): windows.ui.xaml.controls.maps.MapScene? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapSceneStatics_10(factory("Windows.UI.Xaml.Controls.Maps.MapScene", guidOf(0x3e4ad6cu, 0x86ecu, 0x44d9u, 0x9597fb75b7deba0auL)), location?.ptr, headingInDegrees, pitchInDegrees, out.ptr))
            out.value?.let { windows.ui.xaml.controls.maps.MapScene(it) }
        }
    
        fun createFromLocationAndRadius(location: windows.devices.geolocation.Geopoint?, radiusInMeters: Double): windows.ui.xaml.controls.maps.MapScene? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapSceneStatics_11(factory("Windows.UI.Xaml.Controls.Maps.MapScene", guidOf(0x3e4ad6cu, 0x86ecu, 0x44d9u, 0x9597fb75b7deba0auL)), location?.ptr, radiusInMeters, out.ptr))
            out.value?.let { windows.ui.xaml.controls.maps.MapScene(it) }
        }
    
        fun createFromLocationAndRadius(location: windows.devices.geolocation.Geopoint?, radiusInMeters: Double, headingInDegrees: Double, pitchInDegrees: Double): windows.ui.xaml.controls.maps.MapScene? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapSceneStatics_12(factory("Windows.UI.Xaml.Controls.Maps.MapScene", guidOf(0x3e4ad6cu, 0x86ecu, 0x44d9u, 0x9597fb75b7deba0auL)), location?.ptr, radiusInMeters, headingInDegrees, pitchInDegrees, out.ptr))
            out.value?.let { windows.ui.xaml.controls.maps.MapScene(it) }
        }
    
        fun createFromLocations(locations: Inspectable?): windows.ui.xaml.controls.maps.MapScene? = memScoped {
            val q0 = locations?.let { query(it.ptr, guidOf(0xe7617fc9u, 0x2cc7u, 0x5bd1u, 0xbc5af47260834ed8uL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapSceneStatics_13(factory("Windows.UI.Xaml.Controls.Maps.MapScene", guidOf(0x3e4ad6cu, 0x86ecu, 0x44d9u, 0x9597fb75b7deba0auL)), q0, out.ptr))
            out.value?.let { windows.ui.xaml.controls.maps.MapScene(it) }
        }
    
        fun createFromLocations(locations: Inspectable?, headingInDegrees: Double, pitchInDegrees: Double): windows.ui.xaml.controls.maps.MapScene? = memScoped {
            val q0 = locations?.let { query(it.ptr, guidOf(0xe7617fc9u, 0x2cc7u, 0x5bd1u, 0xbc5af47260834ed8uL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapSceneStatics_14(factory("Windows.UI.Xaml.Controls.Maps.MapScene", guidOf(0x3e4ad6cu, 0x86ecu, 0x44d9u, 0x9597fb75b7deba0auL)), q0, headingInDegrees, pitchInDegrees, out.ptr))
            out.value?.let { windows.ui.xaml.controls.maps.MapScene(it) }
        }
    
    }
}

object MapStyle {
    const val None: Int = 0
    const val Road: Int = 1
    const val Aerial: Int = 2
    const val AerialWithRoads: Int = 3
    const val Terrain: Int = 4
    const val Aerial3D: Int = 5
    const val Aerial3DWithRoads: Int = 6
    const val Custom: Int = 7
}

private fun abiIMapStyleSheetStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapStyleSheetStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapStyleSheetStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapStyleSheetStatics_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapStyleSheetStatics_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapStyleSheetStatics_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IIterable_MapStyleSheet: CValue<GUID> get() = guidOf(0x5483d88u, 0x841cu, 0x5a0eu, 0xb9c75d828d9f2affuL)

val IID_IIterator_MapStyleSheet: CValue<GUID> get() = guidOf(0xe6c727e5u, 0x6a18u, 0x5333u, 0xaa6a266e8c8bdd51uL)

class IIterator_MapStyleSheet(ptr: COpaquePointer) : ComIterator<windows.ui.xaml.controls.maps.MapStyleSheet?>(ptr) {
    override val current: windows.ui.xaml.controls.maps.MapStyleSheet? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_29112(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.controls.maps.MapStyleSheet(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_29113(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_29114(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe6c727e5u, 0x6a18u, 0x5333u, 0xaa6a266e8c8bdd51uL)
    }
}

class IIterable_MapStyleSheet(ptr: COpaquePointer) : ComIterable<windows.ui.xaml.controls.maps.MapStyleSheet?>(ptr) {
    override fun first(): windows.ui.xaml.controls.maps.IIterator_MapStyleSheet? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_29115(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.controls.maps.IIterator_MapStyleSheet(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5483d88u, 0x841cu, 0x5a0eu, 0xb9c75d828d9f2affuL)
    }
}

private fun abiIMapStyleSheetStatics_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMapStyleSheetStatics_13(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class MapStyleSheet(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xae54b2bfu, 0x8991u, 0x42edu, 0x8d5820473deede1duL)
        fun aerial(): windows.ui.xaml.controls.maps.MapStyleSheet? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapStyleSheetStatics_6(factory("Windows.UI.Xaml.Controls.Maps.MapStyleSheet", guidOf(0xabbd00adu, 0xa1cu, 0x4335u, 0x82f461d936aa197duL)), out.ptr))
            out.value?.let { windows.ui.xaml.controls.maps.MapStyleSheet(it) }
        }
    
        fun aerialWithOverlay(): windows.ui.xaml.controls.maps.MapStyleSheet? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapStyleSheetStatics_7(factory("Windows.UI.Xaml.Controls.Maps.MapStyleSheet", guidOf(0xabbd00adu, 0xa1cu, 0x4335u, 0x82f461d936aa197duL)), out.ptr))
            out.value?.let { windows.ui.xaml.controls.maps.MapStyleSheet(it) }
        }
    
        fun roadLight(): windows.ui.xaml.controls.maps.MapStyleSheet? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapStyleSheetStatics_8(factory("Windows.UI.Xaml.Controls.Maps.MapStyleSheet", guidOf(0xabbd00adu, 0xa1cu, 0x4335u, 0x82f461d936aa197duL)), out.ptr))
            out.value?.let { windows.ui.xaml.controls.maps.MapStyleSheet(it) }
        }
    
        fun roadDark(): windows.ui.xaml.controls.maps.MapStyleSheet? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapStyleSheetStatics_9(factory("Windows.UI.Xaml.Controls.Maps.MapStyleSheet", guidOf(0xabbd00adu, 0xa1cu, 0x4335u, 0x82f461d936aa197duL)), out.ptr))
            out.value?.let { windows.ui.xaml.controls.maps.MapStyleSheet(it) }
        }
    
        fun roadHighContrastLight(): windows.ui.xaml.controls.maps.MapStyleSheet? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapStyleSheetStatics_10(factory("Windows.UI.Xaml.Controls.Maps.MapStyleSheet", guidOf(0xabbd00adu, 0xa1cu, 0x4335u, 0x82f461d936aa197duL)), out.ptr))
            out.value?.let { windows.ui.xaml.controls.maps.MapStyleSheet(it) }
        }
    
        fun roadHighContrastDark(): windows.ui.xaml.controls.maps.MapStyleSheet? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapStyleSheetStatics_11(factory("Windows.UI.Xaml.Controls.Maps.MapStyleSheet", guidOf(0xabbd00adu, 0xa1cu, 0x4335u, 0x82f461d936aa197duL)), out.ptr))
            out.value?.let { windows.ui.xaml.controls.maps.MapStyleSheet(it) }
        }
    
        fun combine(styleSheets: Inspectable?): windows.ui.xaml.controls.maps.MapStyleSheet? = memScoped {
            val q0 = styleSheets?.let { query(it.ptr, guidOf(0x5483d88u, 0x841cu, 0x5a0eu, 0xb9c75d828d9f2affuL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapStyleSheetStatics_12(factory("Windows.UI.Xaml.Controls.Maps.MapStyleSheet", guidOf(0xabbd00adu, 0xa1cu, 0x4335u, 0x82f461d936aa197duL)), q0, out.ptr))
            out.value?.let { windows.ui.xaml.controls.maps.MapStyleSheet(it) }
        }
    
        fun parseFromJson(styleAsJson: String): windows.ui.xaml.controls.maps.MapStyleSheet? = memScoped {
            val h0 = hstringOf(styleAsJson)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapStyleSheetStatics_13(factory("Windows.UI.Xaml.Controls.Maps.MapStyleSheet", guidOf(0xabbd00adu, 0xa1cu, 0x4335u, 0x82f461d936aa197duL)), h0, out.ptr))
            out.value?.let { windows.ui.xaml.controls.maps.MapStyleSheet(it) }
        }
    
    }
}

private fun abiIMapStyleSheetEntriesStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapStyleSheetEntriesStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapStyleSheetEntriesStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapStyleSheetEntriesStatics_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapStyleSheetEntriesStatics_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapStyleSheetEntriesStatics_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapStyleSheetEntriesStatics_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapStyleSheetEntriesStatics_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapStyleSheetEntriesStatics_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapStyleSheetEntriesStatics_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapStyleSheetEntriesStatics_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapStyleSheetEntriesStatics_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapStyleSheetEntriesStatics_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapStyleSheetEntriesStatics_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapStyleSheetEntriesStatics_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapStyleSheetEntriesStatics_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapStyleSheetEntriesStatics_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapStyleSheetEntriesStatics_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapStyleSheetEntriesStatics_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapStyleSheetEntriesStatics_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapStyleSheetEntriesStatics_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapStyleSheetEntriesStatics_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapStyleSheetEntriesStatics_28(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapStyleSheetEntriesStatics_29(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapStyleSheetEntriesStatics_30(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapStyleSheetEntriesStatics_31(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapStyleSheetEntriesStatics_32(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 32).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapStyleSheetEntriesStatics_33(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 33).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapStyleSheetEntriesStatics_34(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 34).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapStyleSheetEntriesStatics_35(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 35).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapStyleSheetEntriesStatics_36(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 36).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapStyleSheetEntriesStatics_37(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 37).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapStyleSheetEntriesStatics_38(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 38).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapStyleSheetEntriesStatics_39(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 39).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapStyleSheetEntriesStatics_40(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 40).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapStyleSheetEntriesStatics_41(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 41).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapStyleSheetEntriesStatics_42(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 42).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapStyleSheetEntriesStatics_43(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 43).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapStyleSheetEntriesStatics_44(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 44).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapStyleSheetEntriesStatics_45(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 45).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapStyleSheetEntriesStatics_46(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 46).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapStyleSheetEntriesStatics_47(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 47).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapStyleSheetEntriesStatics_48(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 48).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapStyleSheetEntriesStatics_49(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 49).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapStyleSheetEntriesStatics_50(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 50).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapStyleSheetEntriesStatics_51(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 51).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapStyleSheetEntriesStatics_52(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 52).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapStyleSheetEntriesStatics_53(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 53).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapStyleSheetEntriesStatics_54(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 54).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapStyleSheetEntriesStatics_55(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 55).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapStyleSheetEntriesStatics_56(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 56).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapStyleSheetEntriesStatics_57(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 57).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapStyleSheetEntriesStatics_58(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 58).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapStyleSheetEntriesStatics_59(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 59).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapStyleSheetEntriesStatics_60(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 60).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapStyleSheetEntriesStatics_61(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 61).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapStyleSheetEntriesStatics_62(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 62).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapStyleSheetEntriesStatics_63(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 63).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapStyleSheetEntriesStatics_64(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 64).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapStyleSheetEntriesStatics_65(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 65).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapStyleSheetEntriesStatics_66(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 66).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapStyleSheetEntriesStatics_67(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 67).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapStyleSheetEntriesStatics_68(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 68).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapStyleSheetEntriesStatics_69(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 69).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MapStyleSheetEntries(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val area: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapStyleSheetEntriesStatics_6(factory("Windows.UI.Xaml.Controls.Maps.MapStyleSheetEntries", guidOf(0xc9636345u, 0xef1au, 0x41a4u, 0xa757bd4f43e1e4d1uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val airport: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapStyleSheetEntriesStatics_7(factory("Windows.UI.Xaml.Controls.Maps.MapStyleSheetEntries", guidOf(0xc9636345u, 0xef1au, 0x41a4u, 0xa757bd4f43e1e4d1uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val cemetery: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapStyleSheetEntriesStatics_8(factory("Windows.UI.Xaml.Controls.Maps.MapStyleSheetEntries", guidOf(0xc9636345u, 0xef1au, 0x41a4u, 0xa757bd4f43e1e4d1uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val continent: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapStyleSheetEntriesStatics_9(factory("Windows.UI.Xaml.Controls.Maps.MapStyleSheetEntries", guidOf(0xc9636345u, 0xef1au, 0x41a4u, 0xa757bd4f43e1e4d1uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val education: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapStyleSheetEntriesStatics_10(factory("Windows.UI.Xaml.Controls.Maps.MapStyleSheetEntries", guidOf(0xc9636345u, 0xef1au, 0x41a4u, 0xa757bd4f43e1e4d1uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val indigenousPeoplesReserve: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapStyleSheetEntriesStatics_11(factory("Windows.UI.Xaml.Controls.Maps.MapStyleSheetEntries", guidOf(0xc9636345u, 0xef1au, 0x41a4u, 0xa757bd4f43e1e4d1uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val island: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapStyleSheetEntriesStatics_12(factory("Windows.UI.Xaml.Controls.Maps.MapStyleSheetEntries", guidOf(0xc9636345u, 0xef1au, 0x41a4u, 0xa757bd4f43e1e4d1uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val medical: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapStyleSheetEntriesStatics_13(factory("Windows.UI.Xaml.Controls.Maps.MapStyleSheetEntries", guidOf(0xc9636345u, 0xef1au, 0x41a4u, 0xa757bd4f43e1e4d1uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val military: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapStyleSheetEntriesStatics_14(factory("Windows.UI.Xaml.Controls.Maps.MapStyleSheetEntries", guidOf(0xc9636345u, 0xef1au, 0x41a4u, 0xa757bd4f43e1e4d1uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val nautical: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapStyleSheetEntriesStatics_15(factory("Windows.UI.Xaml.Controls.Maps.MapStyleSheetEntries", guidOf(0xc9636345u, 0xef1au, 0x41a4u, 0xa757bd4f43e1e4d1uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val neighborhood: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapStyleSheetEntriesStatics_16(factory("Windows.UI.Xaml.Controls.Maps.MapStyleSheetEntries", guidOf(0xc9636345u, 0xef1au, 0x41a4u, 0xa757bd4f43e1e4d1uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val runway: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapStyleSheetEntriesStatics_17(factory("Windows.UI.Xaml.Controls.Maps.MapStyleSheetEntries", guidOf(0xc9636345u, 0xef1au, 0x41a4u, 0xa757bd4f43e1e4d1uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val sand: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapStyleSheetEntriesStatics_18(factory("Windows.UI.Xaml.Controls.Maps.MapStyleSheetEntries", guidOf(0xc9636345u, 0xef1au, 0x41a4u, 0xa757bd4f43e1e4d1uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val shoppingCenter: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapStyleSheetEntriesStatics_19(factory("Windows.UI.Xaml.Controls.Maps.MapStyleSheetEntries", guidOf(0xc9636345u, 0xef1au, 0x41a4u, 0xa757bd4f43e1e4d1uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val stadium: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapStyleSheetEntriesStatics_20(factory("Windows.UI.Xaml.Controls.Maps.MapStyleSheetEntries", guidOf(0xc9636345u, 0xef1au, 0x41a4u, 0xa757bd4f43e1e4d1uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val vegetation: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapStyleSheetEntriesStatics_21(factory("Windows.UI.Xaml.Controls.Maps.MapStyleSheetEntries", guidOf(0xc9636345u, 0xef1au, 0x41a4u, 0xa757bd4f43e1e4d1uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val forest: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapStyleSheetEntriesStatics_22(factory("Windows.UI.Xaml.Controls.Maps.MapStyleSheetEntries", guidOf(0xc9636345u, 0xef1au, 0x41a4u, 0xa757bd4f43e1e4d1uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val golfCourse: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapStyleSheetEntriesStatics_23(factory("Windows.UI.Xaml.Controls.Maps.MapStyleSheetEntries", guidOf(0xc9636345u, 0xef1au, 0x41a4u, 0xa757bd4f43e1e4d1uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val park: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapStyleSheetEntriesStatics_24(factory("Windows.UI.Xaml.Controls.Maps.MapStyleSheetEntries", guidOf(0xc9636345u, 0xef1au, 0x41a4u, 0xa757bd4f43e1e4d1uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val playingField: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapStyleSheetEntriesStatics_25(factory("Windows.UI.Xaml.Controls.Maps.MapStyleSheetEntries", guidOf(0xc9636345u, 0xef1au, 0x41a4u, 0xa757bd4f43e1e4d1uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val reserve: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapStyleSheetEntriesStatics_26(factory("Windows.UI.Xaml.Controls.Maps.MapStyleSheetEntries", guidOf(0xc9636345u, 0xef1au, 0x41a4u, 0xa757bd4f43e1e4d1uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val point: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapStyleSheetEntriesStatics_27(factory("Windows.UI.Xaml.Controls.Maps.MapStyleSheetEntries", guidOf(0xc9636345u, 0xef1au, 0x41a4u, 0xa757bd4f43e1e4d1uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val naturalPoint: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapStyleSheetEntriesStatics_28(factory("Windows.UI.Xaml.Controls.Maps.MapStyleSheetEntries", guidOf(0xc9636345u, 0xef1au, 0x41a4u, 0xa757bd4f43e1e4d1uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val peak: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapStyleSheetEntriesStatics_29(factory("Windows.UI.Xaml.Controls.Maps.MapStyleSheetEntries", guidOf(0xc9636345u, 0xef1au, 0x41a4u, 0xa757bd4f43e1e4d1uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val volcanicPeak: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapStyleSheetEntriesStatics_30(factory("Windows.UI.Xaml.Controls.Maps.MapStyleSheetEntries", guidOf(0xc9636345u, 0xef1au, 0x41a4u, 0xa757bd4f43e1e4d1uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val waterPoint: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapStyleSheetEntriesStatics_31(factory("Windows.UI.Xaml.Controls.Maps.MapStyleSheetEntries", guidOf(0xc9636345u, 0xef1au, 0x41a4u, 0xa757bd4f43e1e4d1uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val pointOfInterest: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapStyleSheetEntriesStatics_32(factory("Windows.UI.Xaml.Controls.Maps.MapStyleSheetEntries", guidOf(0xc9636345u, 0xef1au, 0x41a4u, 0xa757bd4f43e1e4d1uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val business: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapStyleSheetEntriesStatics_33(factory("Windows.UI.Xaml.Controls.Maps.MapStyleSheetEntries", guidOf(0xc9636345u, 0xef1au, 0x41a4u, 0xa757bd4f43e1e4d1uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val foodPoint: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapStyleSheetEntriesStatics_34(factory("Windows.UI.Xaml.Controls.Maps.MapStyleSheetEntries", guidOf(0xc9636345u, 0xef1au, 0x41a4u, 0xa757bd4f43e1e4d1uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val populatedPlace: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapStyleSheetEntriesStatics_35(factory("Windows.UI.Xaml.Controls.Maps.MapStyleSheetEntries", guidOf(0xc9636345u, 0xef1au, 0x41a4u, 0xa757bd4f43e1e4d1uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val capital: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapStyleSheetEntriesStatics_36(factory("Windows.UI.Xaml.Controls.Maps.MapStyleSheetEntries", guidOf(0xc9636345u, 0xef1au, 0x41a4u, 0xa757bd4f43e1e4d1uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val adminDistrictCapital: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapStyleSheetEntriesStatics_37(factory("Windows.UI.Xaml.Controls.Maps.MapStyleSheetEntries", guidOf(0xc9636345u, 0xef1au, 0x41a4u, 0xa757bd4f43e1e4d1uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val countryRegionCapital: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapStyleSheetEntriesStatics_38(factory("Windows.UI.Xaml.Controls.Maps.MapStyleSheetEntries", guidOf(0xc9636345u, 0xef1au, 0x41a4u, 0xa757bd4f43e1e4d1uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val roadShield: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapStyleSheetEntriesStatics_39(factory("Windows.UI.Xaml.Controls.Maps.MapStyleSheetEntries", guidOf(0xc9636345u, 0xef1au, 0x41a4u, 0xa757bd4f43e1e4d1uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val roadExit: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapStyleSheetEntriesStatics_40(factory("Windows.UI.Xaml.Controls.Maps.MapStyleSheetEntries", guidOf(0xc9636345u, 0xef1au, 0x41a4u, 0xa757bd4f43e1e4d1uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val transit: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapStyleSheetEntriesStatics_41(factory("Windows.UI.Xaml.Controls.Maps.MapStyleSheetEntries", guidOf(0xc9636345u, 0xef1au, 0x41a4u, 0xa757bd4f43e1e4d1uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val political: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapStyleSheetEntriesStatics_42(factory("Windows.UI.Xaml.Controls.Maps.MapStyleSheetEntries", guidOf(0xc9636345u, 0xef1au, 0x41a4u, 0xa757bd4f43e1e4d1uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val countryRegion: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapStyleSheetEntriesStatics_43(factory("Windows.UI.Xaml.Controls.Maps.MapStyleSheetEntries", guidOf(0xc9636345u, 0xef1au, 0x41a4u, 0xa757bd4f43e1e4d1uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val adminDistrict: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapStyleSheetEntriesStatics_44(factory("Windows.UI.Xaml.Controls.Maps.MapStyleSheetEntries", guidOf(0xc9636345u, 0xef1au, 0x41a4u, 0xa757bd4f43e1e4d1uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val district: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapStyleSheetEntriesStatics_45(factory("Windows.UI.Xaml.Controls.Maps.MapStyleSheetEntries", guidOf(0xc9636345u, 0xef1au, 0x41a4u, 0xa757bd4f43e1e4d1uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val structure: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapStyleSheetEntriesStatics_46(factory("Windows.UI.Xaml.Controls.Maps.MapStyleSheetEntries", guidOf(0xc9636345u, 0xef1au, 0x41a4u, 0xa757bd4f43e1e4d1uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val building: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapStyleSheetEntriesStatics_47(factory("Windows.UI.Xaml.Controls.Maps.MapStyleSheetEntries", guidOf(0xc9636345u, 0xef1au, 0x41a4u, 0xa757bd4f43e1e4d1uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val educationBuilding: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapStyleSheetEntriesStatics_48(factory("Windows.UI.Xaml.Controls.Maps.MapStyleSheetEntries", guidOf(0xc9636345u, 0xef1au, 0x41a4u, 0xa757bd4f43e1e4d1uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val medicalBuilding: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapStyleSheetEntriesStatics_49(factory("Windows.UI.Xaml.Controls.Maps.MapStyleSheetEntries", guidOf(0xc9636345u, 0xef1au, 0x41a4u, 0xa757bd4f43e1e4d1uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val transitBuilding: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapStyleSheetEntriesStatics_50(factory("Windows.UI.Xaml.Controls.Maps.MapStyleSheetEntries", guidOf(0xc9636345u, 0xef1au, 0x41a4u, 0xa757bd4f43e1e4d1uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val transportation: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapStyleSheetEntriesStatics_51(factory("Windows.UI.Xaml.Controls.Maps.MapStyleSheetEntries", guidOf(0xc9636345u, 0xef1au, 0x41a4u, 0xa757bd4f43e1e4d1uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val road: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapStyleSheetEntriesStatics_52(factory("Windows.UI.Xaml.Controls.Maps.MapStyleSheetEntries", guidOf(0xc9636345u, 0xef1au, 0x41a4u, 0xa757bd4f43e1e4d1uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val controlledAccessHighway: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapStyleSheetEntriesStatics_53(factory("Windows.UI.Xaml.Controls.Maps.MapStyleSheetEntries", guidOf(0xc9636345u, 0xef1au, 0x41a4u, 0xa757bd4f43e1e4d1uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val highSpeedRamp: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapStyleSheetEntriesStatics_54(factory("Windows.UI.Xaml.Controls.Maps.MapStyleSheetEntries", guidOf(0xc9636345u, 0xef1au, 0x41a4u, 0xa757bd4f43e1e4d1uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val highway: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapStyleSheetEntriesStatics_55(factory("Windows.UI.Xaml.Controls.Maps.MapStyleSheetEntries", guidOf(0xc9636345u, 0xef1au, 0x41a4u, 0xa757bd4f43e1e4d1uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val majorRoad: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapStyleSheetEntriesStatics_56(factory("Windows.UI.Xaml.Controls.Maps.MapStyleSheetEntries", guidOf(0xc9636345u, 0xef1au, 0x41a4u, 0xa757bd4f43e1e4d1uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val arterialRoad: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapStyleSheetEntriesStatics_57(factory("Windows.UI.Xaml.Controls.Maps.MapStyleSheetEntries", guidOf(0xc9636345u, 0xef1au, 0x41a4u, 0xa757bd4f43e1e4d1uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val street: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapStyleSheetEntriesStatics_58(factory("Windows.UI.Xaml.Controls.Maps.MapStyleSheetEntries", guidOf(0xc9636345u, 0xef1au, 0x41a4u, 0xa757bd4f43e1e4d1uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val ramp: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapStyleSheetEntriesStatics_59(factory("Windows.UI.Xaml.Controls.Maps.MapStyleSheetEntries", guidOf(0xc9636345u, 0xef1au, 0x41a4u, 0xa757bd4f43e1e4d1uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val unpavedStreet: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapStyleSheetEntriesStatics_60(factory("Windows.UI.Xaml.Controls.Maps.MapStyleSheetEntries", guidOf(0xc9636345u, 0xef1au, 0x41a4u, 0xa757bd4f43e1e4d1uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val tollRoad: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapStyleSheetEntriesStatics_61(factory("Windows.UI.Xaml.Controls.Maps.MapStyleSheetEntries", guidOf(0xc9636345u, 0xef1au, 0x41a4u, 0xa757bd4f43e1e4d1uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val railway: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapStyleSheetEntriesStatics_62(factory("Windows.UI.Xaml.Controls.Maps.MapStyleSheetEntries", guidOf(0xc9636345u, 0xef1au, 0x41a4u, 0xa757bd4f43e1e4d1uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val trail: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapStyleSheetEntriesStatics_63(factory("Windows.UI.Xaml.Controls.Maps.MapStyleSheetEntries", guidOf(0xc9636345u, 0xef1au, 0x41a4u, 0xa757bd4f43e1e4d1uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val waterRoute: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapStyleSheetEntriesStatics_64(factory("Windows.UI.Xaml.Controls.Maps.MapStyleSheetEntries", guidOf(0xc9636345u, 0xef1au, 0x41a4u, 0xa757bd4f43e1e4d1uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val water: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapStyleSheetEntriesStatics_65(factory("Windows.UI.Xaml.Controls.Maps.MapStyleSheetEntries", guidOf(0xc9636345u, 0xef1au, 0x41a4u, 0xa757bd4f43e1e4d1uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val river: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapStyleSheetEntriesStatics_66(factory("Windows.UI.Xaml.Controls.Maps.MapStyleSheetEntries", guidOf(0xc9636345u, 0xef1au, 0x41a4u, 0xa757bd4f43e1e4d1uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val routeLine: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapStyleSheetEntriesStatics_67(factory("Windows.UI.Xaml.Controls.Maps.MapStyleSheetEntries", guidOf(0xc9636345u, 0xef1au, 0x41a4u, 0xa757bd4f43e1e4d1uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val walkingRoute: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapStyleSheetEntriesStatics_68(factory("Windows.UI.Xaml.Controls.Maps.MapStyleSheetEntries", guidOf(0xc9636345u, 0xef1au, 0x41a4u, 0xa757bd4f43e1e4d1uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val drivingRoute: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapStyleSheetEntriesStatics_69(factory("Windows.UI.Xaml.Controls.Maps.MapStyleSheetEntries", guidOf(0xc9636345u, 0xef1au, 0x41a4u, 0xa757bd4f43e1e4d1uL)), out.ptr))
            takeHstring(out.value)
        }
    
    }
}

private fun abiIMapStyleSheetEntryStatesStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapStyleSheetEntryStatesStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapStyleSheetEntryStatesStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MapStyleSheetEntryStates(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val disabled: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapStyleSheetEntryStatesStatics_6(factory("Windows.UI.Xaml.Controls.Maps.MapStyleSheetEntryStates", guidOf(0x23ac5532u, 0x866du, 0x4bfau, 0xb48139bea1de3506uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val hover: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapStyleSheetEntryStatesStatics_7(factory("Windows.UI.Xaml.Controls.Maps.MapStyleSheetEntryStates", guidOf(0x23ac5532u, 0x866du, 0x4bfau, 0xb48139bea1de3506uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val selected: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapStyleSheetEntryStatesStatics_8(factory("Windows.UI.Xaml.Controls.Maps.MapStyleSheetEntryStates", guidOf(0x23ac5532u, 0x866du, 0x4bfau, 0xb48139bea1de3506uL)), out.ptr))
            takeHstring(out.value)
        }
    
    }
}

private fun abiIMapTargetCameraChangedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapTargetCameraChangedEventArgs2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MapTargetCameraChangedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Controls.Maps.MapTargetCameraChangedEventArgs"))
    val camera: windows.ui.xaml.controls.maps.MapCamera? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapTargetCameraChangedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.controls.maps.MapCamera(it) }
    }
    val changeReason: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMapTargetCameraChangedEventArgs2_6(query(this@MapTargetCameraChangedEventArgs.ptr, guidOf(0x97c0b332u, 0xf2b6u, 0x460bu, 0x8d91ac020a2383dduL)), out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdbf00472u, 0xe953u, 0x4fa8u, 0x97d0ea86359057cfuL)
    }
}

object MapTileAnimationState {
    const val Stopped: Int = 0
    const val Paused: Int = 1
    const val Playing: Int = 2
}

private fun abiIMapTileBitmapRequest_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapTileBitmapRequest_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapTileBitmapRequest_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MapTileBitmapRequest(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Controls.Maps.MapTileBitmapRequest"))
    var pixelData: windows.storage.streams.IRandomAccessStreamReference?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapTileBitmapRequest_6(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IRandomAccessStreamReference(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x33ee3134u, 0x1dd6u, 0x4e3au, 0x8067d1c162e8642buL)) }
            checkHresult(abiIMapTileBitmapRequest_7(ptr, q0))
        }
    fun getDeferral(): windows.ui.xaml.controls.maps.MapTileBitmapRequestDeferral? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapTileBitmapRequest_8(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.controls.maps.MapTileBitmapRequestDeferral(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x46733fbcu, 0xd89du, 0x472bu, 0xb5f6d7066b0584f4uL)
    }
}

private fun abiIMapTileBitmapRequestDeferral_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class MapTileBitmapRequestDeferral(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Controls.Maps.MapTileBitmapRequestDeferral"))
    fun complete(): Unit = memScoped {
        checkHresult(abiIMapTileBitmapRequestDeferral_6(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfe370542u, 0xa4acu, 0x4efau, 0x96650490b0cafdd2uL)
    }
}

private fun abiIMapTileBitmapRequestedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapTileBitmapRequestedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapTileBitmapRequestedEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapTileBitmapRequestedEventArgs_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapTileBitmapRequestedEventArgs2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MapTileBitmapRequestedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Controls.Maps.MapTileBitmapRequestedEventArgs"))
    val x: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMapTileBitmapRequestedEventArgs_6(ptr, out.ptr))
        out.value
    }
    val y: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMapTileBitmapRequestedEventArgs_7(ptr, out.ptr))
        out.value
    }
    val zoomLevel: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMapTileBitmapRequestedEventArgs_8(ptr, out.ptr))
        out.value
    }
    val request: windows.ui.xaml.controls.maps.MapTileBitmapRequest? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapTileBitmapRequestedEventArgs_9(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.controls.maps.MapTileBitmapRequest(it) }
    }
    val frameIndex: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMapTileBitmapRequestedEventArgs2_6(query(this@MapTileBitmapRequestedEventArgs.ptr, guidOf(0x261d114u, 0x246au, 0x5296u, 0xbc85590f53aa39c8uL)), out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x337f691du, 0x9b02u, 0x4aa2u, 0x8b1ecc4d91719bf3uL)
    }
}

class MapTileDataSource(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc03d9f5eu, 0xbe1fu, 0x4c69u, 0x996979467a513c38uL)
    }
}

object MapTileLayer {
    const val LabelOverlay: Int = 0
    const val RoadOverlay: Int = 1
    const val AreaOverlay: Int = 2
    const val BackgroundOverlay: Int = 3
    const val BackgroundReplacement: Int = 4
}

private fun abiIMapTileSource_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapTileSource_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapTileSource_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapTileSource_9(self: COpaquePointer?, a0: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIMapTileSource_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

data class MapZoomLevelRange(val min: Double, val max: Double) {
    fun write(memory: COpaquePointer) {
        fieldAt<DoubleVar>(memory, 0L).value = min
        fieldAt<DoubleVar>(memory, 8L).value = max
    }

    companion object {
        fun read(memory: COpaquePointer): MapZoomLevelRange = MapZoomLevelRange(fieldAt<DoubleVar>(memory, 0L).value, fieldAt<DoubleVar>(memory, 8L).value)
    }
}

private fun abiIMapTileSource_11(self: COpaquePointer?, a0: Long): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIMapTileSource_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapTileSource_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapTileSource_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapTileSource_15(self: COpaquePointer?, a0: UByte): Int = method(self, 15).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIMapTileSource_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapTileSource_17(self: COpaquePointer?, a0: UByte): Int = method(self, 17).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIMapTileSource_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapTileSource_19(self: COpaquePointer?, a0: UByte): Int = method(self, 19).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIMapTileSource_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapTileSource_21(self: COpaquePointer?, a0: UByte): Int = method(self, 21).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIMapTileSource_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapTileSource_23(self: COpaquePointer?, a0: Int): Int = method(self, 23).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIMapTileSource_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapTileSource_25(self: COpaquePointer?, a0: Int): Int = method(self, 25).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIMapTileSource_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapTileSource_27(self: COpaquePointer?, a0: UByte): Int = method(self, 27).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIMapTileSource2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapTileSource2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapTileSource2_8(self: COpaquePointer?, a0: UByte): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIMapTileSource2_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapTileSource2_10(self: COpaquePointer?, a0: Int): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIMapTileSource2_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapTileSource2_12(self: COpaquePointer?, a0: Long): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIMapTileSource2_13(self: COpaquePointer?): Int = method(self, 13).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIMapTileSource2_14(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIMapTileSource2_15(self: COpaquePointer?): Int = method(self, 15).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIMapTileSourceStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapTileSourceStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapTileSourceStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapTileSourceStatics_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapTileSourceStatics_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapTileSourceStatics_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapTileSourceStatics_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapTileSourceStatics_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapTileSourceStatics_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapTileSourceStatics_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapTileSourceStatics_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapTileSourceStatics2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapTileSourceStatics2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapTileSourceStatics2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapTileSourceStatics2_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MapTileSource(ptr: COpaquePointer) : Inspectable(ptr) {
    var dataSource: windows.ui.xaml.controls.maps.MapTileDataSource?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapTileSource_6(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.controls.maps.MapTileDataSource(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIMapTileSource_7(ptr, value?.ptr))
        }
    var layer: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMapTileSource_8(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIMapTileSource_9(ptr, value))
        }
    var zoomLevelRange: windows.ui.xaml.controls.maps.MapZoomLevelRange
        get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiIMapTileSource_10(ptr, out))
        windows.ui.xaml.controls.maps.MapZoomLevelRange.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(2)
            value.write(s0)
            checkHresult(abiIMapTileSource_11(ptr, byValue(s0, 16L)))
        }
    var bounds: windows.devices.geolocation.GeoboundingBox?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapTileSource_12(ptr, out.ptr))
        out.value?.let { windows.devices.geolocation.GeoboundingBox(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIMapTileSource_13(ptr, value?.ptr))
        }
    var allowOverstretch: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMapTileSource_14(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIMapTileSource_15(ptr, (if (value) 1 else 0).toUByte()))
        }
    var isFadingEnabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMapTileSource_16(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIMapTileSource_17(ptr, (if (value) 1 else 0).toUByte()))
        }
    var isTransparencyEnabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMapTileSource_18(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIMapTileSource_19(ptr, (if (value) 1 else 0).toUByte()))
        }
    var isRetryEnabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMapTileSource_20(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIMapTileSource_21(ptr, (if (value) 1 else 0).toUByte()))
        }
    var zIndex: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMapTileSource_22(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIMapTileSource_23(ptr, value))
        }
    var tilePixelSize: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMapTileSource_24(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIMapTileSource_25(ptr, value))
        }
    var visible: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMapTileSource_26(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIMapTileSource_27(ptr, (if (value) 1 else 0).toUByte()))
        }
    val animationState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMapTileSource2_6(query(this@MapTileSource.ptr, guidOf(0x8e65ebbdu, 0x4095u, 0x5c15u, 0x99f11260b4e8b0a9uL)), out.ptr))
        out.value
    }
    var autoPlay: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMapTileSource2_7(query(this@MapTileSource.ptr, guidOf(0x8e65ebbdu, 0x4095u, 0x5c15u, 0x99f11260b4e8b0a9uL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIMapTileSource2_8(query(this@MapTileSource.ptr, guidOf(0x8e65ebbdu, 0x4095u, 0x5c15u, 0x99f11260b4e8b0a9uL)), (if (value) 1 else 0).toUByte()))
        }
    var frameCount: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMapTileSource2_9(query(this@MapTileSource.ptr, guidOf(0x8e65ebbdu, 0x4095u, 0x5c15u, 0x99f11260b4e8b0a9uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIMapTileSource2_10(query(this@MapTileSource.ptr, guidOf(0x8e65ebbdu, 0x4095u, 0x5c15u, 0x99f11260b4e8b0a9uL)), value))
        }
    var frameDuration: windows.foundation.TimeSpan
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIMapTileSource2_11(query(this@MapTileSource.ptr, guidOf(0x8e65ebbdu, 0x4095u, 0x5c15u, 0x99f11260b4e8b0a9uL)), out))
        windows.foundation.TimeSpan.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIMapTileSource2_12(query(this@MapTileSource.ptr, guidOf(0x8e65ebbdu, 0x4095u, 0x5c15u, 0x99f11260b4e8b0a9uL)), byValue(s0, 8L)))
        }
    fun pause(): Unit = memScoped {
        checkHresult(abiIMapTileSource2_13(query(this@MapTileSource.ptr, guidOf(0x8e65ebbdu, 0x4095u, 0x5c15u, 0x99f11260b4e8b0a9uL))))
        Unit
    }
    fun play(): Unit = memScoped {
        checkHresult(abiIMapTileSource2_14(query(this@MapTileSource.ptr, guidOf(0x8e65ebbdu, 0x4095u, 0x5c15u, 0x99f11260b4e8b0a9uL))))
        Unit
    }
    fun stop(): Unit = memScoped {
        checkHresult(abiIMapTileSource2_15(query(this@MapTileSource.ptr, guidOf(0x8e65ebbdu, 0x4095u, 0x5c15u, 0x99f11260b4e8b0a9uL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x88a76e4eu, 0x2fdfu, 0x4567u, 0x92551100519c8d62uL)
        val dataSourceProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapTileSourceStatics_6(factory("Windows.UI.Xaml.Controls.Maps.MapTileSource", guidOf(0x93fcc93cu, 0x7035u, 0x4603u, 0x99b1e659921b6093uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val layerProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapTileSourceStatics_7(factory("Windows.UI.Xaml.Controls.Maps.MapTileSource", guidOf(0x93fcc93cu, 0x7035u, 0x4603u, 0x99b1e659921b6093uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val zoomLevelRangeProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapTileSourceStatics_8(factory("Windows.UI.Xaml.Controls.Maps.MapTileSource", guidOf(0x93fcc93cu, 0x7035u, 0x4603u, 0x99b1e659921b6093uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val boundsProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapTileSourceStatics_9(factory("Windows.UI.Xaml.Controls.Maps.MapTileSource", guidOf(0x93fcc93cu, 0x7035u, 0x4603u, 0x99b1e659921b6093uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val allowOverstretchProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapTileSourceStatics_10(factory("Windows.UI.Xaml.Controls.Maps.MapTileSource", guidOf(0x93fcc93cu, 0x7035u, 0x4603u, 0x99b1e659921b6093uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val isFadingEnabledProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapTileSourceStatics_11(factory("Windows.UI.Xaml.Controls.Maps.MapTileSource", guidOf(0x93fcc93cu, 0x7035u, 0x4603u, 0x99b1e659921b6093uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val isTransparencyEnabledProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapTileSourceStatics_12(factory("Windows.UI.Xaml.Controls.Maps.MapTileSource", guidOf(0x93fcc93cu, 0x7035u, 0x4603u, 0x99b1e659921b6093uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val isRetryEnabledProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapTileSourceStatics_13(factory("Windows.UI.Xaml.Controls.Maps.MapTileSource", guidOf(0x93fcc93cu, 0x7035u, 0x4603u, 0x99b1e659921b6093uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val zIndexProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapTileSourceStatics_14(factory("Windows.UI.Xaml.Controls.Maps.MapTileSource", guidOf(0x93fcc93cu, 0x7035u, 0x4603u, 0x99b1e659921b6093uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val tilePixelSizeProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapTileSourceStatics_15(factory("Windows.UI.Xaml.Controls.Maps.MapTileSource", guidOf(0x93fcc93cu, 0x7035u, 0x4603u, 0x99b1e659921b6093uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val visibleProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapTileSourceStatics_16(factory("Windows.UI.Xaml.Controls.Maps.MapTileSource", guidOf(0x93fcc93cu, 0x7035u, 0x4603u, 0x99b1e659921b6093uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val animationStateProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapTileSourceStatics2_6(factory("Windows.UI.Xaml.Controls.Maps.MapTileSource", guidOf(0x75cdd47eu, 0x669cu, 0x50fdu, 0xad855ea5174cf59buL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val autoPlayProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapTileSourceStatics2_7(factory("Windows.UI.Xaml.Controls.Maps.MapTileSource", guidOf(0x75cdd47eu, 0x669cu, 0x50fdu, 0xad855ea5174cf59buL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val frameCountProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapTileSourceStatics2_8(factory("Windows.UI.Xaml.Controls.Maps.MapTileSource", guidOf(0x75cdd47eu, 0x669cu, 0x50fdu, 0xad855ea5174cf59buL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val frameDurationProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapTileSourceStatics2_9(factory("Windows.UI.Xaml.Controls.Maps.MapTileSource", guidOf(0x75cdd47eu, 0x669cu, 0x50fdu, 0xad855ea5174cf59buL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
    }
}

private fun abiIMapTileUriRequest_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapTileUriRequest_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapTileUriRequest_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MapTileUriRequest(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Controls.Maps.MapTileUriRequest"))
    var uri: windows.foundation.Uri?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapTileUriRequest_6(ptr, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIMapTileUriRequest_7(ptr, value?.ptr))
        }
    fun getDeferral(): windows.ui.xaml.controls.maps.MapTileUriRequestDeferral? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapTileUriRequest_8(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.controls.maps.MapTileUriRequestDeferral(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x17402335u, 0x3127u, 0x45b8u, 0x87a799f87d4e2745uL)
    }
}

private fun abiIMapTileUriRequestDeferral_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class MapTileUriRequestDeferral(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Controls.Maps.MapTileUriRequestDeferral"))
    fun complete(): Unit = memScoped {
        checkHresult(abiIMapTileUriRequestDeferral_6(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc117ade0u, 0xbf3eu, 0x4c51u, 0x8faa4b593cf68eb2uL)
    }
}

private fun abiIMapTileUriRequestedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapTileUriRequestedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapTileUriRequestedEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapTileUriRequestedEventArgs_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapTileUriRequestedEventArgs2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MapTileUriRequestedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Controls.Maps.MapTileUriRequestedEventArgs"))
    val x: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMapTileUriRequestedEventArgs_6(ptr, out.ptr))
        out.value
    }
    val y: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMapTileUriRequestedEventArgs_7(ptr, out.ptr))
        out.value
    }
    val zoomLevel: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMapTileUriRequestedEventArgs_8(ptr, out.ptr))
        out.value
    }
    val request: windows.ui.xaml.controls.maps.MapTileUriRequest? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapTileUriRequestedEventArgs_9(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.controls.maps.MapTileUriRequest(it) }
    }
    val frameIndex: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMapTileUriRequestedEventArgs2_6(query(this@MapTileUriRequestedEventArgs.ptr, guidOf(0x2302185du, 0x33b5u, 0x5a55u, 0x92f574a86a22efa6uL)), out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd2147b43u, 0x1bbfu, 0x4b98u, 0x8dd3b7834e407e0duL)
    }
}

object MapVisibleRegionKind {
    const val Near: Int = 0
    const val Full: Int = 1
}

object MapWatermarkMode {
    const val Automatic: Int = 0
    const val On: Int = 1
}

private fun abiIStreetsideExperience_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStreetsideExperience_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIStreetsideExperience_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStreetsideExperience_9(self: COpaquePointer?, a0: UByte): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIStreetsideExperience_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStreetsideExperience_11(self: COpaquePointer?, a0: UByte): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIStreetsideExperience_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStreetsideExperience_13(self: COpaquePointer?, a0: UByte): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIStreetsideExperience_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStreetsideExperience_15(self: COpaquePointer?, a0: UByte): Int = method(self, 15).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIStreetsideExperience_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStreetsideExperience_17(self: COpaquePointer?, a0: UByte): Int = method(self, 17).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIStreetsideExperienceFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIStreetsideExperienceFactory_7(self: COpaquePointer?, a0: CPointer<*>?, a1: Double, a2: Double, a3: Double, a4: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Double, Double, Double, Long) -> Int>>()!!(address(self), address(a0), a1, a2, a3, address(a4))

class StreetsideExperience(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(panorama: windows.ui.xaml.controls.maps.StreetsidePanorama?) : this(newStreetsideExperience0(panorama))
    constructor(panorama: windows.ui.xaml.controls.maps.StreetsidePanorama?, headingInDegrees: Double, pitchInDegrees: Double, fieldOfViewInDegrees: Double) : this(newStreetsideExperience1(panorama, headingInDegrees, pitchInDegrees, fieldOfViewInDegrees))
    var addressTextVisible: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIStreetsideExperience_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIStreetsideExperience_7(ptr, (if (value) 1 else 0).toUByte()))
        }
    var cursorVisible: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIStreetsideExperience_8(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIStreetsideExperience_9(ptr, (if (value) 1 else 0).toUByte()))
        }
    var overviewMapVisible: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIStreetsideExperience_10(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIStreetsideExperience_11(ptr, (if (value) 1 else 0).toUByte()))
        }
    var streetLabelsVisible: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIStreetsideExperience_12(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIStreetsideExperience_13(ptr, (if (value) 1 else 0).toUByte()))
        }
    var exitButtonVisible: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIStreetsideExperience_14(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIStreetsideExperience_15(ptr, (if (value) 1 else 0).toUByte()))
        }
    var zoomButtonsVisible: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIStreetsideExperience_16(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIStreetsideExperience_17(ptr, (if (value) 1 else 0).toUByte()))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa558aec9u, 0xe30cu, 0x46c8u, 0x8116484691675558uL)
    }
}

private fun newStreetsideExperience0(panorama: windows.ui.xaml.controls.maps.StreetsidePanorama?): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIStreetsideExperienceFactory_6(factory("Windows.UI.Xaml.Controls.Maps.StreetsideExperience", guidOf(0x7a5bcf3cu, 0x649eu, 0x4342u, 0x999568a6cf5961a7uL)), panorama?.ptr, out.ptr))
    out.value!!
}

private fun newStreetsideExperience1(panorama: windows.ui.xaml.controls.maps.StreetsidePanorama?, headingInDegrees: Double, pitchInDegrees: Double, fieldOfViewInDegrees: Double): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIStreetsideExperienceFactory_7(factory("Windows.UI.Xaml.Controls.Maps.StreetsideExperience", guidOf(0x7a5bcf3cu, 0x649eu, 0x4342u, 0x999568a6cf5961a7uL)), panorama?.ptr, headingInDegrees, pitchInDegrees, fieldOfViewInDegrees, out.ptr))
    out.value!!
}

private fun abiIStreetsidePanorama_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_StreetsidePanorama: CValue<GUID> get() = guidOf(0x6ad8ea47u, 0x6670u, 0x51d8u, 0xa1db33fe75491f0cuL)

private fun abiIStreetsidePanoramaStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIStreetsidePanoramaStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: Double, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Double, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

class StreetsidePanorama(ptr: COpaquePointer) : Inspectable(ptr) {
    val location: windows.devices.geolocation.Geopoint? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStreetsidePanorama_6(ptr, out.ptr))
        out.value?.let { windows.devices.geolocation.Geopoint(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6fe00fd8u, 0xad60u, 0x4664u, 0xb539b1069f16c5afuL)
        suspend fun findNearbyAsync(location: windows.devices.geolocation.Geopoint?): windows.ui.xaml.controls.maps.StreetsidePanorama? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIStreetsidePanoramaStatics_6(factory("Windows.UI.Xaml.Controls.Maps.StreetsidePanorama", guidOf(0xd3b47f69u, 0x54b3u, 0x4ec5u, 0xb2a04f8204576507uL)), location?.ptr, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xf6f3b17cu, 0x4527u, 0x5528u, 0x86aa1cf1fb78a5ebuL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.ui.xaml.controls.maps.StreetsidePanorama(it) }
                }
            }
        }
    
        suspend fun findNearbyAsync(location: windows.devices.geolocation.Geopoint?, radiusInMeters: Double): windows.ui.xaml.controls.maps.StreetsidePanorama? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIStreetsidePanoramaStatics_7(factory("Windows.UI.Xaml.Controls.Maps.StreetsidePanorama", guidOf(0xd3b47f69u, 0x54b3u, 0x4ec5u, 0xb2a04f8204576507uL)), location?.ptr, radiusInMeters, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xf6f3b17cu, 0x4527u, 0x5528u, 0x86aa1cf1fb78a5ebuL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.ui.xaml.controls.maps.StreetsidePanorama(it) }
                }
            }
        }
    
    }
}

