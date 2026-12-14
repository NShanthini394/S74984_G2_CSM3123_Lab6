package my.edu.my.campusconnect.partA

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import my.edu.my.campusconnect.databinding.ActivityShareReceiverBinding

class ShareReceiverActivity : AppCompatActivity() {

    private lateinit var binding: ActivityShareReceiverBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityShareReceiverBinding.inflate(layoutInflater)
        setContentView(binding.root)

        title = "Share Receiver"

        // Get incoming shared Intent
        val receivedIntent = intent

        // Get shared text
        var text = receivedIntent.getStringExtra(Intent.EXTRA_TEXT)

        // Limit text to 500 characters
        if (text != null && text.length > 500) {
            text = text.substring(0, 500)
        }

        // Validate incoming Intent
        if (
            Intent.ACTION_SEND == receivedIntent.action &&
            !text.isNullOrBlank()
        ) {

            binding.tvShared.text = text

        } else {

            binding.tvShared.text = "Nothing valid to show"
        }

        // Close receiver Activity
        binding.btnDone.setOnClickListener {
            finish()
        }
    }
}
