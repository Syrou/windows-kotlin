@file:OptIn(ExperimentalForeignApi::class)

import kotlin.coroutines.Continuation
import kotlin.coroutines.EmptyCoroutineContext
import kotlin.coroutines.startCoroutine
import kotlinx.cinterop.ExperimentalForeignApi
import windows.storage.KnownFolders
import windows.win32.foundation.CloseHandle
import windows.win32.system.threading.CreateEventW
import windows.win32.system.threading.INFINITE
import windows.win32.system.threading.SetEvent
import windows.win32.system.threading.WaitForSingleObject

fun main() {
    val done = CreateEventW(null, 1, 0, null)
    if (done == null) {
        println("cannot make an event to wait on")
        return
    }
    suspend { pictureNames() }.startCoroutine(Continuation(EmptyCoroutineContext) { result ->
        result.onSuccess { names -> println("${names.size} files in Pictures: ${names.take(10).joinToString()}") }
        result.onFailure { println("cannot read the Pictures library: ${it.message}") }
        SetEvent(done)
    })
    WaitForSingleObject(done, INFINITE)
    CloseHandle(done)
}

suspend fun pictureNames(): List<String> {
    val folder = KnownFolders.picturesLibrary ?: return emptyList()
    try {
        val files = folder.getFilesAsync() ?: return emptyList()
        try {
            return files.filterNotNull().map { file ->
                try {
                    file.name
                } finally {
                    file.release()
                }
            }
        } finally {
            files.release()
        }
    } finally {
        folder.release()
    }
}
