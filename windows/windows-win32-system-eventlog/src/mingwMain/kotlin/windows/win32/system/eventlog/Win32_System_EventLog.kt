@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.system.eventlog

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(55)

const val EVT_VARIANT_TYPE_MASK: UInt = 0x7fu

const val EVT_VARIANT_TYPE_ARRAY: UInt = 0x80u

const val EVT_READ_ACCESS: UInt = 0x1u

const val EVT_WRITE_ACCESS: UInt = 0x2u

const val EVT_CLEAR_ACCESS: UInt = 0x4u

const val EVT_ALL_ACCESS: UInt = 0x7u

fun EvtOpenSession(LoginClass: Int, Login: CPointer<*>?, Timeout: UInt, Flags: UInt): Long = proc(procs, 0, "wevtapi.dll", "EvtOpenSession").toCPointer<CFunction<(Int, Long, Int, Int) -> Long>>()!!(LoginClass, address(Login), Timeout.toInt(), Flags.toInt())

fun EvtOpenSession(LoginClass: Int, Login: CValuesRef<*>?, Timeout: UInt, Flags: UInt): Long = memScoped { EvtOpenSession(LoginClass, Login?.getPointer(this), Timeout, Flags) }

fun EvtClose(Object: Long): Int = proc(procs, 1, "wevtapi.dll", "EvtClose").toCPointer<CFunction<(Long) -> Int>>()!!(Object)

fun EvtCancel(Object: Long): Int = proc(procs, 2, "wevtapi.dll", "EvtCancel").toCPointer<CFunction<(Long) -> Int>>()!!(Object)

fun EvtGetExtendedStatus(BufferSize: UInt, Buffer: CPointer<*>?, BufferUsed: CPointer<*>?): UInt = proc(procs, 3, "wevtapi.dll", "EvtGetExtendedStatus").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(BufferSize.toInt(), address(Buffer), address(BufferUsed)).toUInt()

fun EvtGetExtendedStatus(BufferSize: UInt, Buffer: CValuesRef<*>?, BufferUsed: CValuesRef<*>?): UInt = memScoped { EvtGetExtendedStatus(BufferSize, Buffer?.getPointer(this), BufferUsed?.getPointer(this)) }

fun EvtQuery(Session: Long, Path: CPointer<*>?, Query: CPointer<*>?, Flags: UInt): Long = proc(procs, 4, "wevtapi.dll", "EvtQuery").toCPointer<CFunction<(Long, Long, Long, Int) -> Long>>()!!(Session, address(Path), address(Query), Flags.toInt())

fun EvtQuery(Session: Long, Path: CValuesRef<*>?, Query: CValuesRef<*>?, Flags: UInt): Long = memScoped { EvtQuery(Session, Path?.getPointer(this), Query?.getPointer(this), Flags) }

fun EvtNext(ResultSet: Long, EventsSize: UInt, Events: CPointer<*>?, Timeout: UInt, Flags: UInt, Returned: CPointer<*>?): Int = proc(procs, 5, "wevtapi.dll", "EvtNext").toCPointer<CFunction<(Long, Int, Long, Int, Int, Long) -> Int>>()!!(ResultSet, EventsSize.toInt(), address(Events), Timeout.toInt(), Flags.toInt(), address(Returned))

fun EvtNext(ResultSet: Long, EventsSize: UInt, Events: CValuesRef<*>?, Timeout: UInt, Flags: UInt, Returned: CValuesRef<*>?): Int = memScoped { EvtNext(ResultSet, EventsSize, Events?.getPointer(this), Timeout, Flags, Returned?.getPointer(this)) }

fun EvtSeek(ResultSet: Long, Position: Long, Bookmark: Long, Timeout: UInt, Flags: UInt): Int = proc(procs, 6, "wevtapi.dll", "EvtSeek").toCPointer<CFunction<(Long, Long, Long, Int, Int) -> Int>>()!!(ResultSet, Position, Bookmark, Timeout.toInt(), Flags.toInt())

fun EvtSubscribe(Session: Long, SignalEvent: CPointer<*>?, ChannelPath: CPointer<*>?, Query: CPointer<*>?, Bookmark: Long, Context: CPointer<*>?, Callback: CPointer<*>?, Flags: UInt): Long = proc(procs, 7, "wevtapi.dll", "EvtSubscribe").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long, Int) -> Long>>()!!(Session, address(SignalEvent), address(ChannelPath), address(Query), Bookmark, address(Context), address(Callback), Flags.toInt())

fun EvtSubscribe(Session: Long, SignalEvent: CValuesRef<*>?, ChannelPath: CValuesRef<*>?, Query: CValuesRef<*>?, Bookmark: Long, Context: CValuesRef<*>?, Callback: CValuesRef<*>?, Flags: UInt): Long = memScoped { EvtSubscribe(Session, SignalEvent?.getPointer(this), ChannelPath?.getPointer(this), Query?.getPointer(this), Bookmark, Context?.getPointer(this), Callback?.getPointer(this), Flags) }

fun EvtCreateRenderContext(ValuePathsCount: UInt, ValuePaths: CPointer<*>?, Flags: UInt): Long = proc(procs, 8, "wevtapi.dll", "EvtCreateRenderContext").toCPointer<CFunction<(Int, Long, Int) -> Long>>()!!(ValuePathsCount.toInt(), address(ValuePaths), Flags.toInt())

fun EvtCreateRenderContext(ValuePathsCount: UInt, ValuePaths: CValuesRef<*>?, Flags: UInt): Long = memScoped { EvtCreateRenderContext(ValuePathsCount, ValuePaths?.getPointer(this), Flags) }

fun EvtRender(Context: Long, Fragment: Long, Flags: UInt, BufferSize: UInt, Buffer: CPointer<*>?, BufferUsed: CPointer<*>?, PropertyCount: CPointer<*>?): Int = proc(procs, 9, "wevtapi.dll", "EvtRender").toCPointer<CFunction<(Long, Long, Int, Int, Long, Long, Long) -> Int>>()!!(Context, Fragment, Flags.toInt(), BufferSize.toInt(), address(Buffer), address(BufferUsed), address(PropertyCount))

fun EvtRender(Context: Long, Fragment: Long, Flags: UInt, BufferSize: UInt, Buffer: CValuesRef<*>?, BufferUsed: CValuesRef<*>?, PropertyCount: CValuesRef<*>?): Int = memScoped { EvtRender(Context, Fragment, Flags, BufferSize, Buffer?.getPointer(this), BufferUsed?.getPointer(this), PropertyCount?.getPointer(this)) }

fun EvtFormatMessage(PublisherMetadata: Long, Event: Long, MessageId: UInt, ValueCount: UInt, Values: CPointer<*>?, Flags: UInt, BufferSize: UInt, Buffer: CPointer<*>?, BufferUsed: CPointer<*>?): Int = proc(procs, 10, "wevtapi.dll", "EvtFormatMessage").toCPointer<CFunction<(Long, Long, Int, Int, Long, Int, Int, Long, Long) -> Int>>()!!(PublisherMetadata, Event, MessageId.toInt(), ValueCount.toInt(), address(Values), Flags.toInt(), BufferSize.toInt(), address(Buffer), address(BufferUsed))

fun EvtFormatMessage(PublisherMetadata: Long, Event: Long, MessageId: UInt, ValueCount: UInt, Values: CValuesRef<*>?, Flags: UInt, BufferSize: UInt, Buffer: CValuesRef<*>?, BufferUsed: CValuesRef<*>?): Int = memScoped { EvtFormatMessage(PublisherMetadata, Event, MessageId, ValueCount, Values?.getPointer(this), Flags, BufferSize, Buffer?.getPointer(this), BufferUsed?.getPointer(this)) }

fun EvtOpenLog(Session: Long, Path: CPointer<*>?, Flags: UInt): Long = proc(procs, 11, "wevtapi.dll", "EvtOpenLog").toCPointer<CFunction<(Long, Long, Int) -> Long>>()!!(Session, address(Path), Flags.toInt())

fun EvtOpenLog(Session: Long, Path: CValuesRef<*>?, Flags: UInt): Long = memScoped { EvtOpenLog(Session, Path?.getPointer(this), Flags) }

fun EvtGetLogInfo(Log: Long, PropertyId: Int, PropertyValueBufferSize: UInt, PropertyValueBuffer: CPointer<*>?, PropertyValueBufferUsed: CPointer<*>?): Int = proc(procs, 12, "wevtapi.dll", "EvtGetLogInfo").toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(Log, PropertyId, PropertyValueBufferSize.toInt(), address(PropertyValueBuffer), address(PropertyValueBufferUsed))

fun EvtGetLogInfo(Log: Long, PropertyId: Int, PropertyValueBufferSize: UInt, PropertyValueBuffer: CValuesRef<*>?, PropertyValueBufferUsed: CValuesRef<*>?): Int = memScoped { EvtGetLogInfo(Log, PropertyId, PropertyValueBufferSize, PropertyValueBuffer?.getPointer(this), PropertyValueBufferUsed?.getPointer(this)) }

fun EvtClearLog(Session: Long, ChannelPath: CPointer<*>?, TargetFilePath: CPointer<*>?, Flags: UInt): Int = proc(procs, 13, "wevtapi.dll", "EvtClearLog").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(Session, address(ChannelPath), address(TargetFilePath), Flags.toInt())

fun EvtClearLog(Session: Long, ChannelPath: CValuesRef<*>?, TargetFilePath: CValuesRef<*>?, Flags: UInt): Int = memScoped { EvtClearLog(Session, ChannelPath?.getPointer(this), TargetFilePath?.getPointer(this), Flags) }

fun EvtExportLog(Session: Long, Path: CPointer<*>?, Query: CPointer<*>?, TargetFilePath: CPointer<*>?, Flags: UInt): Int = proc(procs, 14, "wevtapi.dll", "EvtExportLog").toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Int>>()!!(Session, address(Path), address(Query), address(TargetFilePath), Flags.toInt())

fun EvtExportLog(Session: Long, Path: CValuesRef<*>?, Query: CValuesRef<*>?, TargetFilePath: CValuesRef<*>?, Flags: UInt): Int = memScoped { EvtExportLog(Session, Path?.getPointer(this), Query?.getPointer(this), TargetFilePath?.getPointer(this), Flags) }

fun EvtArchiveExportedLog(Session: Long, LogFilePath: CPointer<*>?, Locale: UInt, Flags: UInt): Int = proc(procs, 15, "wevtapi.dll", "EvtArchiveExportedLog").toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(Session, address(LogFilePath), Locale.toInt(), Flags.toInt())

fun EvtArchiveExportedLog(Session: Long, LogFilePath: CValuesRef<*>?, Locale: UInt, Flags: UInt): Int = memScoped { EvtArchiveExportedLog(Session, LogFilePath?.getPointer(this), Locale, Flags) }

fun EvtOpenChannelEnum(Session: Long, Flags: UInt): Long = proc(procs, 16, "wevtapi.dll", "EvtOpenChannelEnum").toCPointer<CFunction<(Long, Int) -> Long>>()!!(Session, Flags.toInt())

fun EvtNextChannelPath(ChannelEnum: Long, ChannelPathBufferSize: UInt, ChannelPathBuffer: CPointer<*>?, ChannelPathBufferUsed: CPointer<*>?): Int = proc(procs, 17, "wevtapi.dll", "EvtNextChannelPath").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(ChannelEnum, ChannelPathBufferSize.toInt(), address(ChannelPathBuffer), address(ChannelPathBufferUsed))

fun EvtNextChannelPath(ChannelEnum: Long, ChannelPathBufferSize: UInt, ChannelPathBuffer: CValuesRef<*>?, ChannelPathBufferUsed: CValuesRef<*>?): Int = memScoped { EvtNextChannelPath(ChannelEnum, ChannelPathBufferSize, ChannelPathBuffer?.getPointer(this), ChannelPathBufferUsed?.getPointer(this)) }

fun EvtOpenChannelConfig(Session: Long, ChannelPath: CPointer<*>?, Flags: UInt): Long = proc(procs, 18, "wevtapi.dll", "EvtOpenChannelConfig").toCPointer<CFunction<(Long, Long, Int) -> Long>>()!!(Session, address(ChannelPath), Flags.toInt())

fun EvtOpenChannelConfig(Session: Long, ChannelPath: CValuesRef<*>?, Flags: UInt): Long = memScoped { EvtOpenChannelConfig(Session, ChannelPath?.getPointer(this), Flags) }

fun EvtSaveChannelConfig(ChannelConfig: Long, Flags: UInt): Int = proc(procs, 19, "wevtapi.dll", "EvtSaveChannelConfig").toCPointer<CFunction<(Long, Int) -> Int>>()!!(ChannelConfig, Flags.toInt())

fun EvtSetChannelConfigProperty(ChannelConfig: Long, PropertyId: Int, Flags: UInt, PropertyValue: CPointer<*>?): Int = proc(procs, 20, "wevtapi.dll", "EvtSetChannelConfigProperty").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(ChannelConfig, PropertyId, Flags.toInt(), address(PropertyValue))

fun EvtSetChannelConfigProperty(ChannelConfig: Long, PropertyId: Int, Flags: UInt, PropertyValue: CValuesRef<*>?): Int = memScoped { EvtSetChannelConfigProperty(ChannelConfig, PropertyId, Flags, PropertyValue?.getPointer(this)) }

fun EvtGetChannelConfigProperty(ChannelConfig: Long, PropertyId: Int, Flags: UInt, PropertyValueBufferSize: UInt, PropertyValueBuffer: CPointer<*>?, PropertyValueBufferUsed: CPointer<*>?): Int = proc(procs, 21, "wevtapi.dll", "EvtGetChannelConfigProperty").toCPointer<CFunction<(Long, Int, Int, Int, Long, Long) -> Int>>()!!(ChannelConfig, PropertyId, Flags.toInt(), PropertyValueBufferSize.toInt(), address(PropertyValueBuffer), address(PropertyValueBufferUsed))

fun EvtGetChannelConfigProperty(ChannelConfig: Long, PropertyId: Int, Flags: UInt, PropertyValueBufferSize: UInt, PropertyValueBuffer: CValuesRef<*>?, PropertyValueBufferUsed: CValuesRef<*>?): Int = memScoped { EvtGetChannelConfigProperty(ChannelConfig, PropertyId, Flags, PropertyValueBufferSize, PropertyValueBuffer?.getPointer(this), PropertyValueBufferUsed?.getPointer(this)) }

fun EvtOpenPublisherEnum(Session: Long, Flags: UInt): Long = proc(procs, 22, "wevtapi.dll", "EvtOpenPublisherEnum").toCPointer<CFunction<(Long, Int) -> Long>>()!!(Session, Flags.toInt())

fun EvtNextPublisherId(PublisherEnum: Long, PublisherIdBufferSize: UInt, PublisherIdBuffer: CPointer<*>?, PublisherIdBufferUsed: CPointer<*>?): Int = proc(procs, 23, "wevtapi.dll", "EvtNextPublisherId").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(PublisherEnum, PublisherIdBufferSize.toInt(), address(PublisherIdBuffer), address(PublisherIdBufferUsed))

fun EvtNextPublisherId(PublisherEnum: Long, PublisherIdBufferSize: UInt, PublisherIdBuffer: CValuesRef<*>?, PublisherIdBufferUsed: CValuesRef<*>?): Int = memScoped { EvtNextPublisherId(PublisherEnum, PublisherIdBufferSize, PublisherIdBuffer?.getPointer(this), PublisherIdBufferUsed?.getPointer(this)) }

fun EvtOpenPublisherMetadata(Session: Long, PublisherId: CPointer<*>?, LogFilePath: CPointer<*>?, Locale: UInt, Flags: UInt): Long = proc(procs, 24, "wevtapi.dll", "EvtOpenPublisherMetadata").toCPointer<CFunction<(Long, Long, Long, Int, Int) -> Long>>()!!(Session, address(PublisherId), address(LogFilePath), Locale.toInt(), Flags.toInt())

fun EvtOpenPublisherMetadata(Session: Long, PublisherId: CValuesRef<*>?, LogFilePath: CValuesRef<*>?, Locale: UInt, Flags: UInt): Long = memScoped { EvtOpenPublisherMetadata(Session, PublisherId?.getPointer(this), LogFilePath?.getPointer(this), Locale, Flags) }

fun EvtGetPublisherMetadataProperty(PublisherMetadata: Long, PropertyId: Int, Flags: UInt, PublisherMetadataPropertyBufferSize: UInt, PublisherMetadataPropertyBuffer: CPointer<*>?, PublisherMetadataPropertyBufferUsed: CPointer<*>?): Int = proc(procs, 25, "wevtapi.dll", "EvtGetPublisherMetadataProperty").toCPointer<CFunction<(Long, Int, Int, Int, Long, Long) -> Int>>()!!(PublisherMetadata, PropertyId, Flags.toInt(), PublisherMetadataPropertyBufferSize.toInt(), address(PublisherMetadataPropertyBuffer), address(PublisherMetadataPropertyBufferUsed))

fun EvtGetPublisherMetadataProperty(PublisherMetadata: Long, PropertyId: Int, Flags: UInt, PublisherMetadataPropertyBufferSize: UInt, PublisherMetadataPropertyBuffer: CValuesRef<*>?, PublisherMetadataPropertyBufferUsed: CValuesRef<*>?): Int = memScoped { EvtGetPublisherMetadataProperty(PublisherMetadata, PropertyId, Flags, PublisherMetadataPropertyBufferSize, PublisherMetadataPropertyBuffer?.getPointer(this), PublisherMetadataPropertyBufferUsed?.getPointer(this)) }

fun EvtOpenEventMetadataEnum(PublisherMetadata: Long, Flags: UInt): Long = proc(procs, 26, "wevtapi.dll", "EvtOpenEventMetadataEnum").toCPointer<CFunction<(Long, Int) -> Long>>()!!(PublisherMetadata, Flags.toInt())

fun EvtNextEventMetadata(EventMetadataEnum: Long, Flags: UInt): Long = proc(procs, 27, "wevtapi.dll", "EvtNextEventMetadata").toCPointer<CFunction<(Long, Int) -> Long>>()!!(EventMetadataEnum, Flags.toInt())

fun EvtGetEventMetadataProperty(EventMetadata: Long, PropertyId: Int, Flags: UInt, EventMetadataPropertyBufferSize: UInt, EventMetadataPropertyBuffer: CPointer<*>?, EventMetadataPropertyBufferUsed: CPointer<*>?): Int = proc(procs, 28, "wevtapi.dll", "EvtGetEventMetadataProperty").toCPointer<CFunction<(Long, Int, Int, Int, Long, Long) -> Int>>()!!(EventMetadata, PropertyId, Flags.toInt(), EventMetadataPropertyBufferSize.toInt(), address(EventMetadataPropertyBuffer), address(EventMetadataPropertyBufferUsed))

fun EvtGetEventMetadataProperty(EventMetadata: Long, PropertyId: Int, Flags: UInt, EventMetadataPropertyBufferSize: UInt, EventMetadataPropertyBuffer: CValuesRef<*>?, EventMetadataPropertyBufferUsed: CValuesRef<*>?): Int = memScoped { EvtGetEventMetadataProperty(EventMetadata, PropertyId, Flags, EventMetadataPropertyBufferSize, EventMetadataPropertyBuffer?.getPointer(this), EventMetadataPropertyBufferUsed?.getPointer(this)) }

fun EvtGetObjectArraySize(ObjectArray: Long, ObjectArraySize: CPointer<*>?): Int = proc(procs, 29, "wevtapi.dll", "EvtGetObjectArraySize").toCPointer<CFunction<(Long, Long) -> Int>>()!!(ObjectArray, address(ObjectArraySize))

fun EvtGetObjectArraySize(ObjectArray: Long, ObjectArraySize: CValuesRef<*>?): Int = memScoped { EvtGetObjectArraySize(ObjectArray, ObjectArraySize?.getPointer(this)) }

fun EvtGetObjectArrayProperty(ObjectArray: Long, PropertyId: UInt, ArrayIndex: UInt, Flags: UInt, PropertyValueBufferSize: UInt, PropertyValueBuffer: CPointer<*>?, PropertyValueBufferUsed: CPointer<*>?): Int = proc(procs, 30, "wevtapi.dll", "EvtGetObjectArrayProperty").toCPointer<CFunction<(Long, Int, Int, Int, Int, Long, Long) -> Int>>()!!(ObjectArray, PropertyId.toInt(), ArrayIndex.toInt(), Flags.toInt(), PropertyValueBufferSize.toInt(), address(PropertyValueBuffer), address(PropertyValueBufferUsed))

fun EvtGetObjectArrayProperty(ObjectArray: Long, PropertyId: UInt, ArrayIndex: UInt, Flags: UInt, PropertyValueBufferSize: UInt, PropertyValueBuffer: CValuesRef<*>?, PropertyValueBufferUsed: CValuesRef<*>?): Int = memScoped { EvtGetObjectArrayProperty(ObjectArray, PropertyId, ArrayIndex, Flags, PropertyValueBufferSize, PropertyValueBuffer?.getPointer(this), PropertyValueBufferUsed?.getPointer(this)) }

fun EvtGetQueryInfo(QueryOrSubscription: Long, PropertyId: Int, PropertyValueBufferSize: UInt, PropertyValueBuffer: CPointer<*>?, PropertyValueBufferUsed: CPointer<*>?): Int = proc(procs, 31, "wevtapi.dll", "EvtGetQueryInfo").toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(QueryOrSubscription, PropertyId, PropertyValueBufferSize.toInt(), address(PropertyValueBuffer), address(PropertyValueBufferUsed))

fun EvtGetQueryInfo(QueryOrSubscription: Long, PropertyId: Int, PropertyValueBufferSize: UInt, PropertyValueBuffer: CValuesRef<*>?, PropertyValueBufferUsed: CValuesRef<*>?): Int = memScoped { EvtGetQueryInfo(QueryOrSubscription, PropertyId, PropertyValueBufferSize, PropertyValueBuffer?.getPointer(this), PropertyValueBufferUsed?.getPointer(this)) }

fun EvtCreateBookmark(BookmarkXml: CPointer<*>?): Long = proc(procs, 32, "wevtapi.dll", "EvtCreateBookmark").toCPointer<CFunction<(Long) -> Long>>()!!(address(BookmarkXml))

fun EvtCreateBookmark(BookmarkXml: CValuesRef<*>?): Long = memScoped { EvtCreateBookmark(BookmarkXml?.getPointer(this)) }

fun EvtUpdateBookmark(Bookmark: Long, Event: Long): Int = proc(procs, 33, "wevtapi.dll", "EvtUpdateBookmark").toCPointer<CFunction<(Long, Long) -> Int>>()!!(Bookmark, Event)

fun EvtGetEventInfo(Event: Long, PropertyId: Int, PropertyValueBufferSize: UInt, PropertyValueBuffer: CPointer<*>?, PropertyValueBufferUsed: CPointer<*>?): Int = proc(procs, 34, "wevtapi.dll", "EvtGetEventInfo").toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(Event, PropertyId, PropertyValueBufferSize.toInt(), address(PropertyValueBuffer), address(PropertyValueBufferUsed))

fun EvtGetEventInfo(Event: Long, PropertyId: Int, PropertyValueBufferSize: UInt, PropertyValueBuffer: CValuesRef<*>?, PropertyValueBufferUsed: CValuesRef<*>?): Int = memScoped { EvtGetEventInfo(Event, PropertyId, PropertyValueBufferSize, PropertyValueBuffer?.getPointer(this), PropertyValueBufferUsed?.getPointer(this)) }

fun ClearEventLogA(hEventLog: CPointer<*>?, lpBackupFileName: CPointer<*>?): Int = proc(procs, 35, "ADVAPI32.dll", "ClearEventLogA").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hEventLog), address(lpBackupFileName))

fun ClearEventLogA(hEventLog: CValuesRef<*>?, lpBackupFileName: CValuesRef<*>?): Int = memScoped { ClearEventLogA(hEventLog?.getPointer(this), lpBackupFileName?.getPointer(this)) }

fun ClearEventLogW(hEventLog: CPointer<*>?, lpBackupFileName: CPointer<*>?): Int = proc(procs, 36, "ADVAPI32.dll", "ClearEventLogW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hEventLog), address(lpBackupFileName))

fun ClearEventLogW(hEventLog: CValuesRef<*>?, lpBackupFileName: CValuesRef<*>?): Int = memScoped { ClearEventLogW(hEventLog?.getPointer(this), lpBackupFileName?.getPointer(this)) }

fun BackupEventLogA(hEventLog: CPointer<*>?, lpBackupFileName: CPointer<*>?): Int = proc(procs, 37, "ADVAPI32.dll", "BackupEventLogA").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hEventLog), address(lpBackupFileName))

fun BackupEventLogA(hEventLog: CValuesRef<*>?, lpBackupFileName: CValuesRef<*>?): Int = memScoped { BackupEventLogA(hEventLog?.getPointer(this), lpBackupFileName?.getPointer(this)) }

fun BackupEventLogW(hEventLog: CPointer<*>?, lpBackupFileName: CPointer<*>?): Int = proc(procs, 38, "ADVAPI32.dll", "BackupEventLogW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hEventLog), address(lpBackupFileName))

fun BackupEventLogW(hEventLog: CValuesRef<*>?, lpBackupFileName: CValuesRef<*>?): Int = memScoped { BackupEventLogW(hEventLog?.getPointer(this), lpBackupFileName?.getPointer(this)) }

fun CloseEventLog(hEventLog: CPointer<*>?): Int = proc(procs, 39, "ADVAPI32.dll", "CloseEventLog").toCPointer<CFunction<(Long) -> Int>>()!!(address(hEventLog))

fun CloseEventLog(hEventLog: CValuesRef<*>?): Int = memScoped { CloseEventLog(hEventLog?.getPointer(this)) }

fun DeregisterEventSource(hEventLog: CPointer<*>?): Int = proc(procs, 40, "ADVAPI32.dll", "DeregisterEventSource").toCPointer<CFunction<(Long) -> Int>>()!!(address(hEventLog))

fun DeregisterEventSource(hEventLog: CValuesRef<*>?): Int = memScoped { DeregisterEventSource(hEventLog?.getPointer(this)) }

fun NotifyChangeEventLog(hEventLog: CPointer<*>?, hEvent: CPointer<*>?): Int = proc(procs, 41, "ADVAPI32.dll", "NotifyChangeEventLog").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hEventLog), address(hEvent))

fun NotifyChangeEventLog(hEventLog: CValuesRef<*>?, hEvent: CValuesRef<*>?): Int = memScoped { NotifyChangeEventLog(hEventLog?.getPointer(this), hEvent?.getPointer(this)) }

fun GetNumberOfEventLogRecords(hEventLog: CPointer<*>?, NumberOfRecords: CPointer<*>?): Int = proc(procs, 42, "ADVAPI32.dll", "GetNumberOfEventLogRecords").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hEventLog), address(NumberOfRecords))

fun GetNumberOfEventLogRecords(hEventLog: CValuesRef<*>?, NumberOfRecords: CValuesRef<*>?): Int = memScoped { GetNumberOfEventLogRecords(hEventLog?.getPointer(this), NumberOfRecords?.getPointer(this)) }

fun GetOldestEventLogRecord(hEventLog: CPointer<*>?, OldestRecord: CPointer<*>?): Int = proc(procs, 43, "ADVAPI32.dll", "GetOldestEventLogRecord").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hEventLog), address(OldestRecord))

fun GetOldestEventLogRecord(hEventLog: CValuesRef<*>?, OldestRecord: CValuesRef<*>?): Int = memScoped { GetOldestEventLogRecord(hEventLog?.getPointer(this), OldestRecord?.getPointer(this)) }

fun OpenEventLogA(lpUNCServerName: CPointer<*>?, lpSourceName: CPointer<*>?): COpaquePointer? = proc(procs, 44, "ADVAPI32.dll", "OpenEventLogA").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(lpUNCServerName), address(lpSourceName)).toCPointer<COpaque>()

fun OpenEventLogA(lpUNCServerName: CValuesRef<*>?, lpSourceName: CValuesRef<*>?): COpaquePointer? = memScoped { OpenEventLogA(lpUNCServerName?.getPointer(this), lpSourceName?.getPointer(this)) }

fun OpenEventLogW(lpUNCServerName: CPointer<*>?, lpSourceName: CPointer<*>?): COpaquePointer? = proc(procs, 45, "ADVAPI32.dll", "OpenEventLogW").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(lpUNCServerName), address(lpSourceName)).toCPointer<COpaque>()

fun OpenEventLogW(lpUNCServerName: CValuesRef<*>?, lpSourceName: CValuesRef<*>?): COpaquePointer? = memScoped { OpenEventLogW(lpUNCServerName?.getPointer(this), lpSourceName?.getPointer(this)) }

fun RegisterEventSourceA(lpUNCServerName: CPointer<*>?, lpSourceName: CPointer<*>?): COpaquePointer? = proc(procs, 46, "ADVAPI32.dll", "RegisterEventSourceA").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(lpUNCServerName), address(lpSourceName)).toCPointer<COpaque>()

fun RegisterEventSourceA(lpUNCServerName: CValuesRef<*>?, lpSourceName: CValuesRef<*>?): COpaquePointer? = memScoped { RegisterEventSourceA(lpUNCServerName?.getPointer(this), lpSourceName?.getPointer(this)) }

fun RegisterEventSourceW(lpUNCServerName: CPointer<*>?, lpSourceName: CPointer<*>?): COpaquePointer? = proc(procs, 47, "ADVAPI32.dll", "RegisterEventSourceW").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(lpUNCServerName), address(lpSourceName)).toCPointer<COpaque>()

fun RegisterEventSourceW(lpUNCServerName: CValuesRef<*>?, lpSourceName: CValuesRef<*>?): COpaquePointer? = memScoped { RegisterEventSourceW(lpUNCServerName?.getPointer(this), lpSourceName?.getPointer(this)) }

fun OpenBackupEventLogA(lpUNCServerName: CPointer<*>?, lpFileName: CPointer<*>?): COpaquePointer? = proc(procs, 48, "ADVAPI32.dll", "OpenBackupEventLogA").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(lpUNCServerName), address(lpFileName)).toCPointer<COpaque>()

fun OpenBackupEventLogA(lpUNCServerName: CValuesRef<*>?, lpFileName: CValuesRef<*>?): COpaquePointer? = memScoped { OpenBackupEventLogA(lpUNCServerName?.getPointer(this), lpFileName?.getPointer(this)) }

fun OpenBackupEventLogW(lpUNCServerName: CPointer<*>?, lpFileName: CPointer<*>?): COpaquePointer? = proc(procs, 49, "ADVAPI32.dll", "OpenBackupEventLogW").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(lpUNCServerName), address(lpFileName)).toCPointer<COpaque>()

fun OpenBackupEventLogW(lpUNCServerName: CValuesRef<*>?, lpFileName: CValuesRef<*>?): COpaquePointer? = memScoped { OpenBackupEventLogW(lpUNCServerName?.getPointer(this), lpFileName?.getPointer(this)) }

fun ReadEventLogA(hEventLog: CPointer<*>?, dwReadFlags: UInt, dwRecordOffset: UInt, lpBuffer: CPointer<*>?, nNumberOfBytesToRead: UInt, pnBytesRead: CPointer<*>?, pnMinNumberOfBytesNeeded: CPointer<*>?): Int = proc(procs, 50, "ADVAPI32.dll", "ReadEventLogA").toCPointer<CFunction<(Long, Int, Int, Long, Int, Long, Long) -> Int>>()!!(address(hEventLog), dwReadFlags.toInt(), dwRecordOffset.toInt(), address(lpBuffer), nNumberOfBytesToRead.toInt(), address(pnBytesRead), address(pnMinNumberOfBytesNeeded))

fun ReadEventLogA(hEventLog: CValuesRef<*>?, dwReadFlags: UInt, dwRecordOffset: UInt, lpBuffer: CValuesRef<*>?, nNumberOfBytesToRead: UInt, pnBytesRead: CValuesRef<*>?, pnMinNumberOfBytesNeeded: CValuesRef<*>?): Int = memScoped { ReadEventLogA(hEventLog?.getPointer(this), dwReadFlags, dwRecordOffset, lpBuffer?.getPointer(this), nNumberOfBytesToRead, pnBytesRead?.getPointer(this), pnMinNumberOfBytesNeeded?.getPointer(this)) }

fun ReadEventLogW(hEventLog: CPointer<*>?, dwReadFlags: UInt, dwRecordOffset: UInt, lpBuffer: CPointer<*>?, nNumberOfBytesToRead: UInt, pnBytesRead: CPointer<*>?, pnMinNumberOfBytesNeeded: CPointer<*>?): Int = proc(procs, 51, "ADVAPI32.dll", "ReadEventLogW").toCPointer<CFunction<(Long, Int, Int, Long, Int, Long, Long) -> Int>>()!!(address(hEventLog), dwReadFlags.toInt(), dwRecordOffset.toInt(), address(lpBuffer), nNumberOfBytesToRead.toInt(), address(pnBytesRead), address(pnMinNumberOfBytesNeeded))

fun ReadEventLogW(hEventLog: CValuesRef<*>?, dwReadFlags: UInt, dwRecordOffset: UInt, lpBuffer: CValuesRef<*>?, nNumberOfBytesToRead: UInt, pnBytesRead: CValuesRef<*>?, pnMinNumberOfBytesNeeded: CValuesRef<*>?): Int = memScoped { ReadEventLogW(hEventLog?.getPointer(this), dwReadFlags, dwRecordOffset, lpBuffer?.getPointer(this), nNumberOfBytesToRead, pnBytesRead?.getPointer(this), pnMinNumberOfBytesNeeded?.getPointer(this)) }

fun ReportEventA(hEventLog: CPointer<*>?, wType: UShort, wCategory: UShort, dwEventID: UInt, lpUserSid: CPointer<*>?, wNumStrings: UShort, dwDataSize: UInt, lpStrings: CPointer<*>?, lpRawData: CPointer<*>?): Int = proc(procs, 52, "ADVAPI32.dll", "ReportEventA").toCPointer<CFunction<(Long, Int, Int, Int, Long, Int, Int, Long, Long) -> Int>>()!!(address(hEventLog), wType.toInt(), wCategory.toInt(), dwEventID.toInt(), address(lpUserSid), wNumStrings.toInt(), dwDataSize.toInt(), address(lpStrings), address(lpRawData))

fun ReportEventA(hEventLog: CValuesRef<*>?, wType: UShort, wCategory: UShort, dwEventID: UInt, lpUserSid: CValuesRef<*>?, wNumStrings: UShort, dwDataSize: UInt, lpStrings: CValuesRef<*>?, lpRawData: CValuesRef<*>?): Int = memScoped { ReportEventA(hEventLog?.getPointer(this), wType, wCategory, dwEventID, lpUserSid?.getPointer(this), wNumStrings, dwDataSize, lpStrings?.getPointer(this), lpRawData?.getPointer(this)) }

fun ReportEventW(hEventLog: CPointer<*>?, wType: UShort, wCategory: UShort, dwEventID: UInt, lpUserSid: CPointer<*>?, wNumStrings: UShort, dwDataSize: UInt, lpStrings: CPointer<*>?, lpRawData: CPointer<*>?): Int = proc(procs, 53, "ADVAPI32.dll", "ReportEventW").toCPointer<CFunction<(Long, Int, Int, Int, Long, Int, Int, Long, Long) -> Int>>()!!(address(hEventLog), wType.toInt(), wCategory.toInt(), dwEventID.toInt(), address(lpUserSid), wNumStrings.toInt(), dwDataSize.toInt(), address(lpStrings), address(lpRawData))

fun ReportEventW(hEventLog: CValuesRef<*>?, wType: UShort, wCategory: UShort, dwEventID: UInt, lpUserSid: CValuesRef<*>?, wNumStrings: UShort, dwDataSize: UInt, lpStrings: CValuesRef<*>?, lpRawData: CValuesRef<*>?): Int = memScoped { ReportEventW(hEventLog?.getPointer(this), wType, wCategory, dwEventID, lpUserSid?.getPointer(this), wNumStrings, dwDataSize, lpStrings?.getPointer(this), lpRawData?.getPointer(this)) }

fun GetEventLogInformation(hEventLog: CPointer<*>?, dwInfoLevel: UInt, lpBuffer: CPointer<*>?, cbBufSize: UInt, pcbBytesNeeded: CPointer<*>?): Int = proc(procs, 54, "ADVAPI32.dll", "GetEventLogInformation").toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(hEventLog), dwInfoLevel.toInt(), address(lpBuffer), cbBufSize.toInt(), address(pcbBytesNeeded))

fun GetEventLogInformation(hEventLog: CValuesRef<*>?, dwInfoLevel: UInt, lpBuffer: CValuesRef<*>?, cbBufSize: UInt, pcbBytesNeeded: CValuesRef<*>?): Int = memScoped { GetEventLogInformation(hEventLog?.getPointer(this), dwInfoLevel, lpBuffer?.getPointer(this), cbBufSize, pcbBytesNeeded?.getPointer(this)) }

class EVENTLOGRECORD(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 4)

    var Length: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Reserved: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var RecordNumber: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var TimeGenerated: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var TimeWritten: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var EventID: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var EventType: UShort
        get() = memberAt<UShortVar>(24L).value
        set(value) {
            memberAt<UShortVar>(24L).value = value
        }
    var NumStrings: UShort
        get() = memberAt<UShortVar>(26L).value
        set(value) {
            memberAt<UShortVar>(26L).value = value
        }
    var EventCategory: UShort
        get() = memberAt<UShortVar>(28L).value
        set(value) {
            memberAt<UShortVar>(28L).value = value
        }
    var ReservedFlags: UShort
        get() = memberAt<UShortVar>(30L).value
        set(value) {
            memberAt<UShortVar>(30L).value = value
        }
    var ClosingRecordNumber: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var StringOffset: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var UserSidLength: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var UserSidOffset: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var DataLength: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var DataOffset: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
}

class EVENTLOG_FULL_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var dwFull: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class EVENTSFORLOGFILE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(576, 4)

    var ulSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val szLogicalLogFile: CPointer<UShortVar> get() = arrayMemberAt(4L)
    var ulNumRecords: UInt
        get() = memberAt<UIntVar>(516L).value
        set(value) {
            memberAt<UIntVar>(516L).value = value
        }
    val pEventLogRecords: CPointer<EVENTLOGRECORD> get() = arrayMemberAt(520L)
}

typealias EVT_CHANNEL_CLOCK_TYPE = Int

const val EvtChannelClockTypeSystemTime: Int = 0

const val EvtChannelClockTypeQPC: Int = 1

typealias EVT_CHANNEL_CONFIG_PROPERTY_ID = Int

const val EvtChannelConfigEnabled: Int = 0

const val EvtChannelConfigIsolation: Int = 1

const val EvtChannelConfigType: Int = 2

const val EvtChannelConfigOwningPublisher: Int = 3

const val EvtChannelConfigClassicEventlog: Int = 4

const val EvtChannelConfigAccess: Int = 5

const val EvtChannelLoggingConfigRetention: Int = 6

const val EvtChannelLoggingConfigAutoBackup: Int = 7

const val EvtChannelLoggingConfigMaxSize: Int = 8

const val EvtChannelLoggingConfigLogFilePath: Int = 9

const val EvtChannelPublishingConfigLevel: Int = 10

const val EvtChannelPublishingConfigKeywords: Int = 11

const val EvtChannelPublishingConfigControlGuid: Int = 12

const val EvtChannelPublishingConfigBufferSize: Int = 13

const val EvtChannelPublishingConfigMinBuffers: Int = 14

const val EvtChannelPublishingConfigMaxBuffers: Int = 15

const val EvtChannelPublishingConfigLatency: Int = 16

const val EvtChannelPublishingConfigClockType: Int = 17

const val EvtChannelPublishingConfigSidType: Int = 18

const val EvtChannelPublisherList: Int = 19

const val EvtChannelPublishingConfigFileMax: Int = 20

const val EvtChannelConfigPropertyIdEND: Int = 21

typealias EVT_CHANNEL_ISOLATION_TYPE = Int

const val EvtChannelIsolationTypeApplication: Int = 0

const val EvtChannelIsolationTypeSystem: Int = 1

const val EvtChannelIsolationTypeCustom: Int = 2

typealias EVT_CHANNEL_REFERENCE_FLAGS = UInt

const val EvtChannelReferenceImported: UInt = 0x1u

typealias EVT_CHANNEL_SID_TYPE = Int

const val EvtChannelSidTypeNone: Int = 0

const val EvtChannelSidTypePublishing: Int = 1

typealias EVT_CHANNEL_TYPE = Int

const val EvtChannelTypeAdmin: Int = 0

const val EvtChannelTypeOperational: Int = 1

const val EvtChannelTypeAnalytic: Int = 2

const val EvtChannelTypeDebug: Int = 3

typealias EVT_EVENT_METADATA_PROPERTY_ID = Int

const val EventMetadataEventID: Int = 0

const val EventMetadataEventVersion: Int = 1

const val EventMetadataEventChannel: Int = 2

const val EventMetadataEventLevel: Int = 3

const val EventMetadataEventOpcode: Int = 4

const val EventMetadataEventTask: Int = 5

const val EventMetadataEventKeyword: Int = 6

const val EventMetadataEventMessageID: Int = 7

const val EventMetadataEventTemplate: Int = 8

const val EvtEventMetadataPropertyIdEND: Int = 9

typealias EVT_EVENT_PROPERTY_ID = Int

const val EvtEventQueryIDs: Int = 0

const val EvtEventPath: Int = 1

const val EvtEventPropertyIdEND: Int = 2

typealias EVT_EXPORTLOG_FLAGS = UInt

const val EvtExportLogChannelPath: UInt = 0x1u

const val EvtExportLogFilePath: UInt = 0x2u

const val EvtExportLogTolerateQueryErrors: UInt = 0x1000u

const val EvtExportLogOverwrite: UInt = 0x2000u

typealias EVT_FORMAT_MESSAGE_FLAGS = UInt

const val EvtFormatMessageEvent: UInt = 0x1u

const val EvtFormatMessageLevel: UInt = 0x2u

const val EvtFormatMessageTask: UInt = 0x3u

const val EvtFormatMessageOpcode: UInt = 0x4u

const val EvtFormatMessageKeyword: UInt = 0x5u

const val EvtFormatMessageChannel: UInt = 0x6u

const val EvtFormatMessageProvider: UInt = 0x7u

const val EvtFormatMessageId: UInt = 0x8u

const val EvtFormatMessageXml: UInt = 0x9u

typealias EVT_HANDLE = Long

typealias EVT_LOGIN_CLASS = Int

const val EvtRpcLogin: Int = 1

typealias EVT_LOG_PROPERTY_ID = Int

const val EvtLogCreationTime: Int = 0

const val EvtLogLastAccessTime: Int = 1

const val EvtLogLastWriteTime: Int = 2

const val EvtLogFileSize: Int = 3

const val EvtLogAttributes: Int = 4

const val EvtLogNumberOfLogRecords: Int = 5

const val EvtLogOldestRecordNumber: Int = 6

const val EvtLogFull: Int = 7

typealias EVT_OPEN_LOG_FLAGS = UInt

const val EvtOpenChannelPath: UInt = 0x1u

const val EvtOpenFilePath: UInt = 0x2u

typealias EVT_PUBLISHER_METADATA_PROPERTY_ID = Int

const val EvtPublisherMetadataPublisherGuid: Int = 0

const val EvtPublisherMetadataResourceFilePath: Int = 1

const val EvtPublisherMetadataParameterFilePath: Int = 2

const val EvtPublisherMetadataMessageFilePath: Int = 3

const val EvtPublisherMetadataHelpLink: Int = 4

const val EvtPublisherMetadataPublisherMessageID: Int = 5

const val EvtPublisherMetadataChannelReferences: Int = 6

const val EvtPublisherMetadataChannelReferencePath: Int = 7

const val EvtPublisherMetadataChannelReferenceIndex: Int = 8

const val EvtPublisherMetadataChannelReferenceID: Int = 9

const val EvtPublisherMetadataChannelReferenceFlags: Int = 10

const val EvtPublisherMetadataChannelReferenceMessageID: Int = 11

const val EvtPublisherMetadataLevels: Int = 12

const val EvtPublisherMetadataLevelName: Int = 13

const val EvtPublisherMetadataLevelValue: Int = 14

const val EvtPublisherMetadataLevelMessageID: Int = 15

const val EvtPublisherMetadataTasks: Int = 16

const val EvtPublisherMetadataTaskName: Int = 17

const val EvtPublisherMetadataTaskEventGuid: Int = 18

const val EvtPublisherMetadataTaskValue: Int = 19

const val EvtPublisherMetadataTaskMessageID: Int = 20

const val EvtPublisherMetadataOpcodes: Int = 21

const val EvtPublisherMetadataOpcodeName: Int = 22

const val EvtPublisherMetadataOpcodeValue: Int = 23

const val EvtPublisherMetadataOpcodeMessageID: Int = 24

const val EvtPublisherMetadataKeywords: Int = 25

const val EvtPublisherMetadataKeywordName: Int = 26

const val EvtPublisherMetadataKeywordValue: Int = 27

const val EvtPublisherMetadataKeywordMessageID: Int = 28

const val EvtPublisherMetadataPropertyIdEND: Int = 29

typealias EVT_QUERY_FLAGS = UInt

const val EvtQueryChannelPath: UInt = 0x1u

const val EvtQueryFilePath: UInt = 0x2u

const val EvtQueryForwardDirection: UInt = 0x100u

const val EvtQueryReverseDirection: UInt = 0x200u

const val EvtQueryTolerateQueryErrors: UInt = 0x1000u

typealias EVT_QUERY_PROPERTY_ID = Int

const val EvtQueryNames: Int = 0

const val EvtQueryStatuses: Int = 1

const val EvtQueryPropertyIdEND: Int = 2

typealias EVT_RENDER_CONTEXT_FLAGS = UInt

const val EvtRenderContextValues: UInt = 0x0u

const val EvtRenderContextSystem: UInt = 0x1u

const val EvtRenderContextUser: UInt = 0x2u

typealias EVT_RENDER_FLAGS = UInt

const val EvtRenderEventValues: UInt = 0x0u

const val EvtRenderEventXml: UInt = 0x1u

const val EvtRenderBookmark: UInt = 0x2u

class EVT_RPC_LOGIN(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var Server: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var User: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var Domain: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var Password: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
}

typealias EVT_RPC_LOGIN_FLAGS = UInt

const val EvtRpcLoginAuthDefault: UInt = 0x0u

const val EvtRpcLoginAuthNegotiate: UInt = 0x1u

const val EvtRpcLoginAuthKerberos: UInt = 0x2u

const val EvtRpcLoginAuthNTLM: UInt = 0x3u

typealias EVT_SEEK_FLAGS = UInt

const val EvtSeekRelativeToFirst: UInt = 0x1u

const val EvtSeekRelativeToLast: UInt = 0x2u

const val EvtSeekRelativeToCurrent: UInt = 0x3u

const val EvtSeekRelativeToBookmark: UInt = 0x4u

const val EvtSeekOriginMask: UInt = 0x7u

const val EvtSeekStrict: UInt = 0x10000u

typealias EVT_SUBSCRIBE_FLAGS = UInt

const val EvtSubscribeToFutureEvents: UInt = 0x1u

const val EvtSubscribeStartAtOldestRecord: UInt = 0x2u

const val EvtSubscribeStartAfterBookmark: UInt = 0x3u

const val EvtSubscribeOriginMask: UInt = 0x3u

const val EvtSubscribeTolerateQueryErrors: UInt = 0x1000u

const val EvtSubscribeStrict: UInt = 0x10000u

typealias EVT_SUBSCRIBE_NOTIFY_ACTION = Int

const val EvtSubscribeActionError: Int = 0

const val EvtSubscribeActionDeliver: Int = 1

typealias EVT_SYSTEM_PROPERTY_ID = Int

const val EvtSystemProviderName: Int = 0

const val EvtSystemProviderGuid: Int = 1

const val EvtSystemEventID: Int = 2

const val EvtSystemQualifiers: Int = 3

const val EvtSystemLevel: Int = 4

const val EvtSystemTask: Int = 5

const val EvtSystemOpcode: Int = 6

const val EvtSystemKeywords: Int = 7

const val EvtSystemTimeCreated: Int = 8

const val EvtSystemEventRecordId: Int = 9

const val EvtSystemActivityID: Int = 10

const val EvtSystemRelatedActivityID: Int = 11

const val EvtSystemProcessID: Int = 12

const val EvtSystemThreadID: Int = 13

const val EvtSystemChannel: Int = 14

const val EvtSystemComputer: Int = 15

const val EvtSystemUserID: Int = 16

const val EvtSystemVersion: Int = 17

const val EvtSystemPropertyIdEND: Int = 18

class EVT_VARIANT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var BooleanVal: Int
            get() = memberAt<IntVar>(0L).value
            set(value) {
                memberAt<IntVar>(0L).value = value
            }
        var SByteVal: Byte
            get() = memberAt<ByteVar>(0L).value
            set(value) {
                memberAt<ByteVar>(0L).value = value
            }
        var Int16Val: Short
            get() = memberAt<ShortVar>(0L).value
            set(value) {
                memberAt<ShortVar>(0L).value = value
            }
        var Int32Val: Int
            get() = memberAt<IntVar>(0L).value
            set(value) {
                memberAt<IntVar>(0L).value = value
            }
        var Int64Val: Long
            get() = memberAt<LongVar>(0L).value
            set(value) {
                memberAt<LongVar>(0L).value = value
            }
        var ByteVal: UByte
            get() = memberAt<UByteVar>(0L).value
            set(value) {
                memberAt<UByteVar>(0L).value = value
            }
        var UInt16Val: UShort
            get() = memberAt<UShortVar>(0L).value
            set(value) {
                memberAt<UShortVar>(0L).value = value
            }
        var UInt32Val: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        var UInt64Val: ULong
            get() = memberAt<ULongVar>(0L).value
            set(value) {
                memberAt<ULongVar>(0L).value = value
            }
        var SingleVal: Float
            get() = memberAt<FloatVar>(0L).value
            set(value) {
                memberAt<FloatVar>(0L).value = value
            }
        var DoubleVal: Double
            get() = memberAt<DoubleVar>(0L).value
            set(value) {
                memberAt<DoubleVar>(0L).value = value
            }
        var FileTimeVal: ULong
            get() = memberAt<ULongVar>(0L).value
            set(value) {
                memberAt<ULongVar>(0L).value = value
            }
        var SysTimeVal: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var GuidVal: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var StringVal: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var AnsiStringVal: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var BinaryVal: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var SidVal: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var SizeTVal: ULong
            get() = memberAt<ULongVar>(0L).value
            set(value) {
                memberAt<ULongVar>(0L).value = value
            }
        var BooleanArr: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var SByteArr: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var Int16Arr: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var Int32Arr: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var Int64Arr: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var ByteArr: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var UInt16Arr: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var UInt32Arr: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var UInt64Arr: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var SingleArr: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var DoubleArr: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var FileTimeArr: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var SysTimeArr: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var GuidArr: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var StringArr: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var AnsiStringArr: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var SidArr: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var SizeTArr: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var EvtHandleVal: Long
            get() = memberAt<LongVar>(0L).value
            set(value) {
                memberAt<LongVar>(0L).value = value
            }
        var XmlVal: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var XmlValArr: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
    }

    val Anonymous: _Anonymous_e__Union get() = memberAt(0L)
    var Count: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var Type: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

typealias EVT_VARIANT_TYPE = Int

const val EvtVarTypeNull: Int = 0

const val EvtVarTypeString: Int = 1

const val EvtVarTypeAnsiString: Int = 2

const val EvtVarTypeSByte: Int = 3

const val EvtVarTypeByte: Int = 4

const val EvtVarTypeInt16: Int = 5

const val EvtVarTypeUInt16: Int = 6

const val EvtVarTypeInt32: Int = 7

const val EvtVarTypeUInt32: Int = 8

const val EvtVarTypeInt64: Int = 9

const val EvtVarTypeUInt64: Int = 10

const val EvtVarTypeSingle: Int = 11

const val EvtVarTypeDouble: Int = 12

const val EvtVarTypeBoolean: Int = 13

const val EvtVarTypeBinary: Int = 14

const val EvtVarTypeGuid: Int = 15

const val EvtVarTypeSizeT: Int = 16

const val EvtVarTypeFileTime: Int = 17

const val EvtVarTypeSysTime: Int = 18

const val EvtVarTypeSid: Int = 19

const val EvtVarTypeHexInt32: Int = 20

const val EvtVarTypeHexInt64: Int = 21

const val EvtVarTypeEvtHandle: Int = 32

const val EvtVarTypeEvtXml: Int = 35

typealias READ_EVENT_LOG_READ_FLAGS = UInt

const val EVENTLOG_SEEK_READ: UInt = 0x2u

const val EVENTLOG_SEQUENTIAL_READ: UInt = 0x1u

const val EVENTLOG_FORWARDS_READ: UInt = 0x4u

const val EVENTLOG_BACKWARDS_READ: UInt = 0x8u

typealias REPORT_EVENT_TYPE = UShort

const val EVENTLOG_SUCCESS: UShort = 0u

const val EVENTLOG_AUDIT_FAILURE: UShort = 16u

const val EVENTLOG_AUDIT_SUCCESS: UShort = 8u

const val EVENTLOG_ERROR_TYPE: UShort = 1u

const val EVENTLOG_INFORMATION_TYPE: UShort = 4u

const val EVENTLOG_WARNING_TYPE: UShort = 2u

