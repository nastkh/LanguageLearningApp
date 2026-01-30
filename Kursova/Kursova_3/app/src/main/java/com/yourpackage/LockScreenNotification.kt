val notificationManager = getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
val notificationChannelId = "LearningAppChannel"

val notification = NotificationCompat.Builder(this, notificationChannelId)
    .setContentTitle("Learn English!")
    .setContentText("Window: Open the window and let some fresh air in.")
    .setSmallIcon(R.drawable.ic_notification)
    .build()

notificationManager.notify(1, notification)
