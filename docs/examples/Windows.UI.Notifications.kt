import windows.data.xml.dom.XmlDocument
import windows.runtime.WindowsException
import windows.ui.notifications.ToastNotification
import windows.ui.notifications.ToastNotificationManager

val powerShell = "{1AC14E77-02E7-4E5D-B744-2EB1AE5198B7}\\WindowsPowerShell\\v1.0\\powershell.exe"

val backupDone = """
    <toast>
      <visual>
        <binding template="ToastGeneric">
          <text>Backup finished</text>
          <text>2418 files copied to D:\Backup</text>
        </binding>
      </visual>
    </toast>
"""

fun main() {
    try {
        notify(backupDone)
        println("notification sent")
    } catch (e: WindowsException) {
        println("cannot show the notification: ${e.message}")
    }
}

fun notify(xml: String) {
    val document = XmlDocument()
    val toast = try {
        document.loadXml(xml)
        ToastNotification(document)
    } finally {
        document.release()
    }
    try {
        val notifier = ToastNotificationManager.createToastNotifier(powerShell)!!
        try {
            notifier.show(toast)
        } finally {
            notifier.release()
        }
    } finally {
        toast.release()
    }
}
