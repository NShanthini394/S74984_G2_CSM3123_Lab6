
package my.edu.my.campusconnect.partA

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import my.edu.my.campusconnect.databinding.ActivityBroadcastBinding

class BroadcastActivity : AppCompatActivity() {

    private lateinit var binding: ActivityBroadcastBinding

    private val receiver = MyBroadcastReceiver()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityBroadcastBinding.inflate(layoutInflater)
        setContentView(binding.root)

        title = "A6 - Broadcast Receiver"

        binding.btnSend.setOnClickListener {

            val intent = Intent("my.edu.my.campusconnect.CUSTOM_BROADCAST")

            intent.setPackage(packageName)

            intent.putExtra(
                "message",
                "Hello from CampusConnect!"
            )

            sendBroadcast(intent)
        }
    }

    override fun onStart() {
        super.onStart()

        val filter = android.content.IntentFilter(
            "my.edu.my.campusconnect.CUSTOM_BROADCAST"
        )

        registerReceiver(
            receiver,
            filter,
            RECEIVER_NOT_EXPORTED
        )
    }

    override fun onStop() {
        super.onStop()

        unregisterReceiver(receiver)
    }
}
