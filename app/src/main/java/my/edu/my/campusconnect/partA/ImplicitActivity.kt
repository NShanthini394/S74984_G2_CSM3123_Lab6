
package my.edu.my.campusconnect.partA

import android.content.ActivityNotFoundException
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import my.edu.my.campusconnect.databinding.ActivityImplicitBinding

class ImplicitActivity : AppCompatActivity() {

    private lateinit var binding: ActivityImplicitBinding

    private val umtSite =
        Uri.parse("https://www.umt.edu.my")

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityImplicitBinding.inflate(layoutInflater)
        setContentView(binding.root)

        title = "Implicit Intent"

        // 1. Open UMT website
        binding.btnWeb.setOnClickListener {
            launchSafely(
                Intent(Intent.ACTION_VIEW, umtSite)
            )
        }

        // 2. Open map application
        binding.btnMap.setOnClickListener {

            val geo = Uri.parse(
                "geo:0,0?q=" + Uri.encode(
                    "Universiti Malaysia Terengganu"
                )
            )

            launchSafely(
                Intent(Intent.ACTION_VIEW, geo)
            )
        }

        // 3. Share text using Android chooser
        binding.btnShare.setOnClickListener {

            val send = Intent(Intent.ACTION_SEND).apply {
                type = "text/plain"

                putExtra(
                    Intent.EXTRA_TEXT,
                    "Join the CampusConnect lab today!"
                )
            }

            startActivity(
                Intent.createChooser(send, "Share via")
            )
        }

        // 4. Open email application
        binding.btnEmail.setOnClickListener {

            val mail = Intent(Intent.ACTION_SENDTO).apply {

                data = Uri.parse("mailto:")

                putExtra(
                    Intent.EXTRA_EMAIL,
                    arrayOf("lecturer@example.com")
                )

                putExtra(
                    Intent.EXTRA_SUBJECT,
                    "Lab A2"
                )
            }

            launchSafely(mail)
        }

        // 5. Check whether a browser is visible
        binding.btnCheck.setOnClickListener {

            val web = Intent(
                Intent.ACTION_VIEW,
                umtSite
            )

            val found = web.resolveActivity(packageManager) != null

            binding.tvResult.text =
                if (found) {
                    "A browser is visible"
                } else {
                    "No visible app"
                }
        }
    }

    // Safely launch an implicit Intent
    private fun launchSafely(intent: Intent) {

        try {
            startActivity(intent)

        } catch (e: ActivityNotFoundException) {

            binding.tvResult.text =
                "No app can handle: ${intent.action}"
        }
    }
}
