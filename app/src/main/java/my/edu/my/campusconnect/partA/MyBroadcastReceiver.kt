
package my.edu.my.campusconnect.partA

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.util.Log
import android.widget.Toast

class MyBroadcastReceiver : BroadcastReceiver() {

    override fun onReceive(context: Context, intent: Intent) {

        val message = intent.getStringExtra("message")
            ?: "No message received"

        Log.d("LAB", "Broadcast received: $message")

        Toast.makeText(
            context,
            "Broadcast: $message",
            Toast.LENGTH_SHORT
        ).show()
    }
}
