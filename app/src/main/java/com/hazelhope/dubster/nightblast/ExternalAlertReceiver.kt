package com.hazelhope.dubster.nightblast

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent

class ExternalAlertReceiver : BroadcastReceiver() {

    override fun onReceive(context: Context, intent: Intent) {
        if (intent.action != "com.hazelhope.dubster.nightblast.SHOW_ALERT") {
            return
        }

        val message = intent.getStringExtra("MESSAGE") ?: "Oops"
        val priority = intent.getIntExtra("PRIORITY", 0)

        val activityIntent = Intent(context, Alert::class.java).apply {
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            putExtra("MESSAGE", message)
            putExtra("SENDER", "_EXTERNAL")
            putExtra("PRIORITY", priority)
        }
        context.startActivity(activityIntent)
    }
}