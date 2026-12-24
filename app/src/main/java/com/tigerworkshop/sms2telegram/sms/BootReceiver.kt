package com.tigerworkshop.sms2telegram.sms

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import com.tigerworkshop.sms2telegram.data.PendingMessageOutbox
import com.tigerworkshop.sms2telegram.data.SettingsRepository
import com.tigerworkshop.sms2telegram.data.TelegramDeliveryWorker

class BootReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        if (intent.action != Intent.ACTION_BOOT_COMPLETED &&
            intent.action != Intent.ACTION_MY_PACKAGE_REPLACED
        ) return

        val appContext = context.applicationContext
        val repository = SettingsRepository(appContext)
        val outbox = PendingMessageOutbox(appContext)
        if (repository.isForwardingEnabled() &&
            repository.loadSettings() != null &&
            outbox.pendingCount() > 0
        ) {
            TelegramDeliveryWorker.enqueue(appContext)
        }
    }
}
