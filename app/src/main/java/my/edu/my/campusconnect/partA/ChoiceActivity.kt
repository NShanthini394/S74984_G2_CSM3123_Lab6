
package my.edu.my.campusconnect.partA

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import my.edu.my.campusconnect.databinding.ActivityChoiceBinding

class ChoiceActivity : AppCompatActivity() {

    companion object {
        const val EXTRA_CHOICE = "extra_choice"
    }

    private lateinit var binding: ActivityChoiceBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityChoiceBinding.inflate(layoutInflater)
        setContentView(binding.root)

        title = "Choose an Option"

        binding.btnA.setOnClickListener {
            reply("Option A")
        }

        binding.btnB.setOnClickListener {
            reply("Option B")
        }
    }

    private fun reply(choice: String) {

        val resultIntent = Intent().apply {
            putExtra(EXTRA_CHOICE, choice)
        }

        setResult(RESULT_OK, resultIntent)

        finish()
    }
}
