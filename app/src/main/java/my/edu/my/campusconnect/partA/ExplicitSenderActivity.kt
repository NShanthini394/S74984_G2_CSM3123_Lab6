
package my.edu.my.campusconnect.partA

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import my.edu.my.campusconnect.databinding.ActivityExplicitSenderBinding

class ExplicitSenderActivity : AppCompatActivity() {

    private lateinit var binding: ActivityExplicitSenderBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityExplicitSenderBinding.inflate(layoutInflater)
        setContentView(binding.root)

        title = "Explicit Intent Sender"

        binding.btnSend.setOnClickListener {

            // Create an explicit Intent
            val intent = Intent(
                this,
                ExplicitReceiverActivity::class.java
            )

            // Pass name to receiver
            intent.putExtra(
                ExplicitReceiverActivity.EXTRA_NAME,
                binding.etName.text.toString()
            )

            // Pass student year to receiver
            intent.putExtra(
                ExplicitReceiverActivity.EXTRA_YEAR,
                2
            )

            // Open receiver Activity
            startActivity(intent)
        }
    }
}
