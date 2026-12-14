@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.ui.applicationsettings

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIAccountsSettingsPaneStatics2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAccountsSettingsPaneStatics2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAccountsSettingsPaneStatics3_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAccountsSettingsPaneStatics3_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAccountsSettingsPaneStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAccountsSettingsPaneStatics_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class AccountsSettingsPane(ptr: COpaquePointer) : Inspectable(ptr) {
    fun onAccountCommandsRequested(handler: (windows.ui.applicationsettings.AccountsSettingsPane?, windows.ui.applicationsettings.AccountsSettingsPaneCommandsRequestedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 6, 7, delegate2(guidOf(0x69b8847eu, 0x7d72u, 0x5a15u, 0xbc1c4ca39c93b162uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.applicationsettings.AccountsSettingsPane(it) }
            val p1 = lent(a1) { windows.ui.applicationsettings.AccountsSettingsPaneCommandsRequestedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x81ea942cu, 0x4f09u, 0x4406u, 0xa538838d9b14b7e6uL)
        suspend fun showManageAccountsAsync(): Unit {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIAccountsSettingsPaneStatics2_6(factory("Windows.UI.ApplicationSettings.AccountsSettingsPane", guidOf(0xd21df7c2u, 0xce0du, 0x484fu, 0xb8e8e823c215765euL)), out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
                results(op, 8)
            }
        }
    
        suspend fun showAddAccountAsync(): Unit {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIAccountsSettingsPaneStatics2_7(factory("Windows.UI.ApplicationSettings.AccountsSettingsPane", guidOf(0xd21df7c2u, 0xce0du, 0x484fu, 0xb8e8e823c215765euL)), out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
                results(op, 8)
            }
        }
    
        suspend fun showManageAccountsForUserAsync(user: windows.system.User?): Unit {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIAccountsSettingsPaneStatics3_6(factory("Windows.UI.ApplicationSettings.AccountsSettingsPane", guidOf(0x8410458u, 0xa2bau, 0x4c6fu, 0xb4ac48f514331216uL)), user?.ptr, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
                results(op, 8)
            }
        }
    
        suspend fun showAddAccountForUserAsync(user: windows.system.User?): Unit {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIAccountsSettingsPaneStatics3_7(factory("Windows.UI.ApplicationSettings.AccountsSettingsPane", guidOf(0x8410458u, 0xa2bau, 0x4c6fu, 0xb4ac48f514331216uL)), user?.ptr, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
                results(op, 8)
            }
        }
    
        fun getForCurrentView(): windows.ui.applicationsettings.AccountsSettingsPane? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAccountsSettingsPaneStatics_6(factory("Windows.UI.ApplicationSettings.AccountsSettingsPane", guidOf(0x561f8b60u, 0xb0ecu, 0x4150u, 0xa8dc208ee44b068auL)), out.ptr))
            out.value?.let { windows.ui.applicationsettings.AccountsSettingsPane(it) }
        }
    
        fun show(): Unit = memScoped {
            checkHresult(abiIAccountsSettingsPaneStatics_7(factory("Windows.UI.ApplicationSettings.AccountsSettingsPane", guidOf(0x561f8b60u, 0xb0ecu, 0x4150u, 0xa8dc208ee44b068auL))))
            Unit
        }
    
    }
}

val IID_IVector_WebAccountProviderCommand: CValue<GUID> get() = guidOf(0xd376abf3u, 0xf0c1u, 0x5233u, 0x9f42de531884963euL)

private fun abiIVector_1_6_20578(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_7_20579(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_WebAccountProviderCommand: CValue<GUID> get() = guidOf(0xb2d19260u, 0x1827u, 0x5d88u, 0xb9489688cfcd63aeuL)

private fun abiIVectorView_1_6_20580(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_20581(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_WebAccountProviderCommand(ptr: COpaquePointer) : ComVector<windows.ui.applicationsettings.WebAccountProviderCommand?>(ptr) {
    override operator fun get(index: UInt): windows.ui.applicationsettings.WebAccountProviderCommand? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_20580(ptr, index, out.ptr))
        out.value?.let { windows.ui.applicationsettings.WebAccountProviderCommand(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_20581(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb2d19260u, 0x1827u, 0x5d88u, 0xb9489688cfcd63aeuL)
    }
}

private fun abiIVector_1_8_20582(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_10_20583(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_11_20584(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_12_20585(self: COpaquePointer?, a0: UInt): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIVector_1_13_20586(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_14_20587(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIVector_1_15_20588(self: COpaquePointer?): Int = method(self, 15).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class IVector_WebAccountProviderCommand(ptr: COpaquePointer) : ComVector<windows.ui.applicationsettings.WebAccountProviderCommand?>(ptr) {
    override operator fun get(index: UInt): windows.ui.applicationsettings.WebAccountProviderCommand? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_20578(ptr, index, out.ptr))
        out.value?.let { windows.ui.applicationsettings.WebAccountProviderCommand(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_20579(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.ui.applicationsettings.IVectorView_WebAccountProviderCommand? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_20582(ptr, out.ptr))
        out.value?.let { windows.ui.applicationsettings.IVectorView_WebAccountProviderCommand(it) }
    }
    operator fun set(index: UInt, value0: windows.ui.applicationsettings.WebAccountProviderCommand?): Unit = memScoped {
        checkHresult(abiIVector_1_10_20583(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.ui.applicationsettings.WebAccountProviderCommand?): Unit = memScoped {
        checkHresult(abiIVector_1_11_20584(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_20585(ptr, index))
        Unit
    }
    fun append(value0: windows.ui.applicationsettings.WebAccountProviderCommand?): Unit = memScoped {
        checkHresult(abiIVector_1_13_20586(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_20587(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_20588(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd376abf3u, 0xf0c1u, 0x5233u, 0x9f42de531884963euL)
    }
}

private fun abiIAccountsSettingsPaneCommandsRequestedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVector_WebAccountCommand: CValue<GUID> get() = guidOf(0x64e864c8u, 0x7fefu, 0x5df5u, 0xa62450b577f48554uL)

val IID_IVectorView_WebAccountCommand: CValue<GUID> get() = guidOf(0x207eaa3eu, 0x5ec9u, 0x5bd4u, 0xa1d273179a8128a8uL)

class IVectorView_WebAccountCommand(ptr: COpaquePointer) : ComVector<windows.ui.applicationsettings.WebAccountCommand?>(ptr) {
    override operator fun get(index: UInt): windows.ui.applicationsettings.WebAccountCommand? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_20580(ptr, index, out.ptr))
        out.value?.let { windows.ui.applicationsettings.WebAccountCommand(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_20581(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x207eaa3eu, 0x5ec9u, 0x5bd4u, 0xa1d273179a8128a8uL)
    }
}

class IVector_WebAccountCommand(ptr: COpaquePointer) : ComVector<windows.ui.applicationsettings.WebAccountCommand?>(ptr) {
    override operator fun get(index: UInt): windows.ui.applicationsettings.WebAccountCommand? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_20578(ptr, index, out.ptr))
        out.value?.let { windows.ui.applicationsettings.WebAccountCommand(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_20579(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.ui.applicationsettings.IVectorView_WebAccountCommand? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_20582(ptr, out.ptr))
        out.value?.let { windows.ui.applicationsettings.IVectorView_WebAccountCommand(it) }
    }
    operator fun set(index: UInt, value0: windows.ui.applicationsettings.WebAccountCommand?): Unit = memScoped {
        checkHresult(abiIVector_1_10_20583(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.ui.applicationsettings.WebAccountCommand?): Unit = memScoped {
        checkHresult(abiIVector_1_11_20584(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_20585(ptr, index))
        Unit
    }
    fun append(value0: windows.ui.applicationsettings.WebAccountCommand?): Unit = memScoped {
        checkHresult(abiIVector_1_13_20586(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_20587(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_20588(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x64e864c8u, 0x7fefu, 0x5df5u, 0xa62450b577f48554uL)
    }
}

private fun abiIAccountsSettingsPaneCommandsRequestedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVector_CredentialCommand: CValue<GUID> get() = guidOf(0xb6af1cb5u, 0xf60eu, 0x5b08u, 0xb3122eb51135cfc6uL)

val IID_IVectorView_CredentialCommand: CValue<GUID> get() = guidOf(0x95cc1bbau, 0xc279u, 0x5ee5u, 0xa52478012b7fe17euL)

class IVectorView_CredentialCommand(ptr: COpaquePointer) : ComVector<windows.ui.applicationsettings.CredentialCommand?>(ptr) {
    override operator fun get(index: UInt): windows.ui.applicationsettings.CredentialCommand? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_20580(ptr, index, out.ptr))
        out.value?.let { windows.ui.applicationsettings.CredentialCommand(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_20581(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x95cc1bbau, 0xc279u, 0x5ee5u, 0xa52478012b7fe17euL)
    }
}

class IVector_CredentialCommand(ptr: COpaquePointer) : ComVector<windows.ui.applicationsettings.CredentialCommand?>(ptr) {
    override operator fun get(index: UInt): windows.ui.applicationsettings.CredentialCommand? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_20578(ptr, index, out.ptr))
        out.value?.let { windows.ui.applicationsettings.CredentialCommand(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_20579(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.ui.applicationsettings.IVectorView_CredentialCommand? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_20582(ptr, out.ptr))
        out.value?.let { windows.ui.applicationsettings.IVectorView_CredentialCommand(it) }
    }
    operator fun set(index: UInt, value0: windows.ui.applicationsettings.CredentialCommand?): Unit = memScoped {
        checkHresult(abiIVector_1_10_20583(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.ui.applicationsettings.CredentialCommand?): Unit = memScoped {
        checkHresult(abiIVector_1_11_20584(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_20585(ptr, index))
        Unit
    }
    fun append(value0: windows.ui.applicationsettings.CredentialCommand?): Unit = memScoped {
        checkHresult(abiIVector_1_13_20586(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_20587(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_20588(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb6af1cb5u, 0xf60eu, 0x5b08u, 0xb3122eb51135cfc6uL)
    }
}

private fun abiIAccountsSettingsPaneCommandsRequestedEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVector_SettingsCommand: CValue<GUID> get() = guidOf(0x10bd9cddu, 0x3767u, 0x5e96u, 0x9022f00f9cbd6241uL)

val IID_IVectorView_SettingsCommand: CValue<GUID> get() = guidOf(0x67b64d17u, 0x4245u, 0x5d7cu, 0xbfb46b68dd525877uL)

class IVectorView_SettingsCommand(ptr: COpaquePointer) : ComVector<windows.ui.applicationsettings.SettingsCommand?>(ptr) {
    override operator fun get(index: UInt): windows.ui.applicationsettings.SettingsCommand? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_20580(ptr, index, out.ptr))
        out.value?.let { windows.ui.applicationsettings.SettingsCommand(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_20581(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x67b64d17u, 0x4245u, 0x5d7cu, 0xbfb46b68dd525877uL)
    }
}

class IVector_SettingsCommand(ptr: COpaquePointer) : ComVector<windows.ui.applicationsettings.SettingsCommand?>(ptr) {
    override operator fun get(index: UInt): windows.ui.applicationsettings.SettingsCommand? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_20578(ptr, index, out.ptr))
        out.value?.let { windows.ui.applicationsettings.SettingsCommand(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_20579(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.ui.applicationsettings.IVectorView_SettingsCommand? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_20582(ptr, out.ptr))
        out.value?.let { windows.ui.applicationsettings.IVectorView_SettingsCommand(it) }
    }
    operator fun set(index: UInt, value0: windows.ui.applicationsettings.SettingsCommand?): Unit = memScoped {
        checkHresult(abiIVector_1_10_20583(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.ui.applicationsettings.SettingsCommand?): Unit = memScoped {
        checkHresult(abiIVector_1_11_20584(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_20585(ptr, index))
        Unit
    }
    fun append(value0: windows.ui.applicationsettings.SettingsCommand?): Unit = memScoped {
        checkHresult(abiIVector_1_13_20586(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_20587(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_20588(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x10bd9cddu, 0x3767u, 0x5e96u, 0x9022f00f9cbd6241uL)
    }
}

private fun abiIAccountsSettingsPaneCommandsRequestedEventArgs_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAccountsSettingsPaneCommandsRequestedEventArgs_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAccountsSettingsPaneCommandsRequestedEventArgs_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAccountsSettingsPaneCommandsRequestedEventArgs_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAccountsSettingsPaneCommandsRequestedEventArgs2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AccountsSettingsPaneCommandsRequestedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val webAccountProviderCommands: windows.ui.applicationsettings.IVector_WebAccountProviderCommand? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAccountsSettingsPaneCommandsRequestedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.ui.applicationsettings.IVector_WebAccountProviderCommand(it) }
    }
    val webAccountCommands: windows.ui.applicationsettings.IVector_WebAccountCommand? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAccountsSettingsPaneCommandsRequestedEventArgs_7(ptr, out.ptr))
        out.value?.let { windows.ui.applicationsettings.IVector_WebAccountCommand(it) }
    }
    val credentialCommands: windows.ui.applicationsettings.IVector_CredentialCommand? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAccountsSettingsPaneCommandsRequestedEventArgs_8(ptr, out.ptr))
        out.value?.let { windows.ui.applicationsettings.IVector_CredentialCommand(it) }
    }
    val commands: windows.ui.applicationsettings.IVector_SettingsCommand? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAccountsSettingsPaneCommandsRequestedEventArgs_9(ptr, out.ptr))
        out.value?.let { windows.ui.applicationsettings.IVector_SettingsCommand(it) }
    }
    var headerText: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAccountsSettingsPaneCommandsRequestedEventArgs_10(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIAccountsSettingsPaneCommandsRequestedEventArgs_11(ptr, h0))
        }
    fun getDeferral(): windows.ui.applicationsettings.AccountsSettingsPaneEventDeferral? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAccountsSettingsPaneCommandsRequestedEventArgs_12(ptr, out.ptr))
        out.value?.let { windows.ui.applicationsettings.AccountsSettingsPaneEventDeferral(it) }
    }
    val user: windows.system.User? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAccountsSettingsPaneCommandsRequestedEventArgs2_6(query(this@AccountsSettingsPaneCommandsRequestedEventArgs.ptr, guidOf(0x362f7badu, 0x4e37u, 0x4967u, 0x8c40e78ee7a1e5bbuL)), out.ptr))
        out.value?.let { windows.system.User(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3b68c099u, 0xdb19u, 0x45d0u, 0x9abf95d3773c9330uL)
    }
}

private fun abiIAccountsSettingsPaneEventDeferral_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class AccountsSettingsPaneEventDeferral(ptr: COpaquePointer) : Inspectable(ptr) {
    fun complete(): Unit = memScoped {
        checkHresult(abiIAccountsSettingsPaneEventDeferral_6(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcbf25d3fu, 0xe5bau, 0x40efu, 0x93da65e096e5fb04uL)
    }
}

private fun abiICredentialCommand_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICredentialCommandFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiICredentialCommandFactory_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

class CredentialCommand(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(passwordCredential: windows.security.credentials.PasswordCredential?) : this(newCredentialCommand0(passwordCredential))
    constructor(passwordCredential: windows.security.credentials.PasswordCredential?, deleted: (windows.ui.applicationsettings.CredentialCommand?) -> Unit) : this(newCredentialCommand1(passwordCredential, deleted))
    val passwordCredential: windows.security.credentials.PasswordCredential? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICredentialCommand_6(ptr, out.ptr))
        out.value?.let { windows.security.credentials.PasswordCredential(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa5f665e6u, 0x6143u, 0x4a7au, 0xa971b017ba978ce2uL)
    }
}

private fun newCredentialCommand0(passwordCredential: windows.security.credentials.PasswordCredential?): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiICredentialCommandFactory_6(factory("Windows.UI.ApplicationSettings.CredentialCommand", guidOf(0x27e88c17u, 0xbc3eu, 0x4b80u, 0x94954ed720e48a91uL)), passwordCredential?.ptr, out.ptr))
    out.value!!
}

private fun newCredentialCommand1(passwordCredential: windows.security.credentials.PasswordCredential?, deleted: (windows.ui.applicationsettings.CredentialCommand?) -> Unit): COpaquePointer = memScoped {
    val d1 = delegate1(guidOf(0x61c0e185u, 0x977u, 0x4678u, 0xb4e298727afbeed9uL)) { a0 ->
        val p0 = lent(a0) { windows.ui.applicationsettings.CredentialCommand(it) }
        deleted(p0)
        p0?.release()
    }
    defer { releaseRef(d1) }
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiICredentialCommandFactory_7(factory("Windows.UI.ApplicationSettings.CredentialCommand", guidOf(0x27e88c17u, 0xbc3eu, 0x4b80u, 0x94954ed720e48a91uL)), passwordCredential?.ptr, d1, out.ptr))
    out.value!!
}

private fun abiIUICommand_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUICommand_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUICommand_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUICommand_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISettingsCommandFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiISettingsCommandStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SettingsCommand(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(settingsCommandId: Inspectable?, label: String, handler0: (windows.ui.popups.IUICommand?) -> Unit) : this(newSettingsCommand0(settingsCommandId, label, handler0))
    var label: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUICommand_6(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIUICommand_7(ptr, h0))
        }
    var id: Inspectable?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUICommand_10(ptr, out.ptr))
        out.value?.let { Inspectable(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIUICommand_11(ptr, value?.ptr))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4ff93a75u, 0x4145u, 0x47ffu, 0xac7fdff1c1fa5b0fuL)
        val accountsCommand: windows.ui.applicationsettings.SettingsCommand? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISettingsCommandStatics_6(factory("Windows.UI.ApplicationSettings.SettingsCommand", guidOf(0x749ae954u, 0x2f69u, 0x4b17u, 0x8abad05ce5778e46uL)), out.ptr))
            out.value?.let { windows.ui.applicationsettings.SettingsCommand(it) }
        }
    
    }
}

private fun newSettingsCommand0(settingsCommandId: Inspectable?, label: String, handler0: (windows.ui.popups.IUICommand?) -> Unit): COpaquePointer = memScoped {
    val h1 = hstringOf(label)
    val d2 = delegate1(guidOf(0xdaf77a4fu, 0xc27au, 0x4298u, 0x9ac62922c45e7da6uL)) { a0 ->
        val p0 = lent(a0) { windows.ui.popups.IUICommand(it) }
        handler0(p0)
        p0?.release()
    }
    defer { releaseRef(d2) }
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiISettingsCommandFactory_6(factory("Windows.UI.ApplicationSettings.SettingsCommand", guidOf(0x68e15b33u, 0x1c83u, 0x433au, 0xaa5aceeea5bd4764uL)), settingsCommandId?.ptr, h1, d2, out.ptr))
    out.value!!
}

object SettingsEdgeLocation {
    const val Right: Int = 0
    const val Left: Int = 1
}

private fun abiISettingsPaneStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISettingsPaneStatics_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiISettingsPaneStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SettingsPane(ptr: COpaquePointer) : Inspectable(ptr) {
    fun onCommandsRequested(handler: (windows.ui.applicationsettings.SettingsPane?, windows.ui.applicationsettings.SettingsPaneCommandsRequestedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 6, 7, delegate2(guidOf(0xf39a56a2u, 0x7db1u, 0x5c48u, 0x9e137dc485a4a99euL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.applicationsettings.SettingsPane(it) }
            val p1 = lent(a1) { windows.ui.applicationsettings.SettingsPaneCommandsRequestedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb1cd0932u, 0x4570u, 0x4c69u, 0x8d3889446561ace0uL)
        fun getForCurrentView(): windows.ui.applicationsettings.SettingsPane? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISettingsPaneStatics_6(factory("Windows.UI.ApplicationSettings.SettingsPane", guidOf(0x1c6a52c5u, 0xff19u, 0x471bu, 0xba6bf8f35694ad9auL)), out.ptr))
            out.value?.let { windows.ui.applicationsettings.SettingsPane(it) }
        }
    
        fun show(): Unit = memScoped {
            checkHresult(abiISettingsPaneStatics_7(factory("Windows.UI.ApplicationSettings.SettingsPane", guidOf(0x1c6a52c5u, 0xff19u, 0x471bu, 0xba6bf8f35694ad9auL))))
            Unit
        }
    
        val edge: Int get() = memScoped {
            val out = alloc<IntVar>()
            checkHresult(abiISettingsPaneStatics_8(factory("Windows.UI.ApplicationSettings.SettingsPane", guidOf(0x1c6a52c5u, 0xff19u, 0x471bu, 0xba6bf8f35694ad9auL)), out.ptr))
            out.value
        }
    
    }
}

private fun abiISettingsPaneCommandsRequest_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SettingsPaneCommandsRequest(ptr: COpaquePointer) : Inspectable(ptr) {
    val applicationCommands: windows.ui.applicationsettings.IVector_SettingsCommand? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISettingsPaneCommandsRequest_6(ptr, out.ptr))
        out.value?.let { windows.ui.applicationsettings.IVector_SettingsCommand(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x44df23aeu, 0x5d6eu, 0x4068u, 0xa168f47643182114uL)
    }
}

private fun abiISettingsPaneCommandsRequestedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SettingsPaneCommandsRequestedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val request: windows.ui.applicationsettings.SettingsPaneCommandsRequest? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISettingsPaneCommandsRequestedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.ui.applicationsettings.SettingsPaneCommandsRequest(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x205f5d24u, 0x1b48u, 0x4629u, 0xa6ca2fdfedafb75duL)
    }
}

object SupportedWebAccountActions {
    const val None: Int = 0
    const val Reconnect: Int = 1
    const val Remove: Int = 2
    const val ViewDetails: Int = 4
    const val Manage: Int = 8
    const val More: Int = 16
}

object WebAccountAction {
    const val Reconnect: Int = 0
    const val Remove: Int = 1
    const val ViewDetails: Int = 2
    const val Manage: Int = 3
    const val More: Int = 4
}

private fun abiIWebAccountCommand_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebAccountCommand_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebAccountCommandFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3))

class WebAccountCommand(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(webAccount: windows.security.credentials.WebAccount?, invoked: (windows.ui.applicationsettings.WebAccountCommand?, windows.ui.applicationsettings.WebAccountInvokedArgs?) -> Unit, actions: UInt) : this(newWebAccountCommand0(webAccount, invoked, actions))
    val webAccount: windows.security.credentials.WebAccount? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWebAccountCommand_6(ptr, out.ptr))
        out.value?.let { windows.security.credentials.WebAccount(it) }
    }
    val actions: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIWebAccountCommand_8(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcaa39398u, 0x9cfau, 0x4246u, 0xb0c4a913a3896541uL)
    }
}

private fun newWebAccountCommand0(webAccount: windows.security.credentials.WebAccount?, invoked: (windows.ui.applicationsettings.WebAccountCommand?, windows.ui.applicationsettings.WebAccountInvokedArgs?) -> Unit, actions: UInt): COpaquePointer = memScoped {
    val d1 = delegate2(guidOf(0x1ee6e459u, 0x1705u, 0x4a9au, 0xb599a0c3d6921973uL)) { a0, a1 ->
        val p0 = lent(a0) { windows.ui.applicationsettings.WebAccountCommand(it) }
        val p1 = lent(a1) { windows.ui.applicationsettings.WebAccountInvokedArgs(it) }
        invoked(p0, p1)
        p0?.release()
        p1?.release()
    }
    defer { releaseRef(d1) }
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIWebAccountCommandFactory_6(factory("Windows.UI.ApplicationSettings.WebAccountCommand", guidOf(0xbfa6cdffu, 0x2f2du, 0x42f5u, 0x81de1d56bafc496duL)), webAccount?.ptr, d1, actions, out.ptr))
    out.value!!
}

private fun abiIWebAccountInvokedArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class WebAccountInvokedArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val action: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIWebAccountInvokedArgs_6(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe7abcc40u, 0xa1d8u, 0x4c5du, 0x9a7f1d34b2f90ad2uL)
    }
}

private fun abiIWebAccountProviderCommand_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWebAccountProviderCommandFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

class WebAccountProviderCommand(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(webAccountProvider: windows.security.credentials.WebAccountProvider?, invoked: (windows.ui.applicationsettings.WebAccountProviderCommand?) -> Unit) : this(newWebAccountProviderCommand0(webAccountProvider, invoked))
    val webAccountProvider: windows.security.credentials.WebAccountProvider? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIWebAccountProviderCommand_6(ptr, out.ptr))
        out.value?.let { windows.security.credentials.WebAccountProvider(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd69bdd9au, 0xa0a6u, 0x4e9bu, 0x88dcc71e757a3501uL)
    }
}

private fun newWebAccountProviderCommand0(webAccountProvider: windows.security.credentials.WebAccountProvider?, invoked: (windows.ui.applicationsettings.WebAccountProviderCommand?) -> Unit): COpaquePointer = memScoped {
    val d1 = delegate1(guidOf(0xb7de5527u, 0x4c8fu, 0x42ddu, 0x84da5ec493abdb9auL)) { a0 ->
        val p0 = lent(a0) { windows.ui.applicationsettings.WebAccountProviderCommand(it) }
        invoked(p0)
        p0?.release()
    }
    defer { releaseRef(d1) }
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIWebAccountProviderCommandFactory_6(factory("Windows.UI.ApplicationSettings.WebAccountProviderCommand", guidOf(0xd5658a1bu, 0xb176u, 0x4776u, 0x8469a9d3ff0b3f59uL)), webAccountProvider?.ptr, d1, out.ptr))
    out.value!!
}

