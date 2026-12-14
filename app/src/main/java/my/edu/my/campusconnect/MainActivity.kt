
package my.edu.my.campusconnect

import android.content.Intent
import android.os.Bundle
import android.widget.LinearLayout
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton

import my.edu.my.campusconnect.partA.ExplicitSenderActivity
import my.edu.my.campusconnect.partA.ImplicitActivity
import my.edu.my.campusconnect.partA.ParcelSenderActivity
import my.edu.my.campusconnect.partA.ResultApiActivity
import my.edu.my.campusconnect.partA.FragmentLabActivity
import my.edu.my.campusconnect.partA.BroadcastActivity

import my.edu.my.campusconnect.partB.BoundServiceActivity
import my.edu.my.campusconnect.partB.MessengerClientActivity

import my.edu.my.campusconnect.partC.RetrofitActivity
import my.edu.my.campusconnect.partC.WebSocketActivity
import my.edu.my.campusconnect.partC.ShortRangeActivity

import my.edu.my.campusconnect.partD.PhoneActivity
import my.edu.my.campusconnect.partD.SmsActivity

import my.edu.my.campusconnect.partE.ToastSnackbarActivity
import my.edu.my.campusconnect.partE.DialogActivity
import my.edu.my.campusconnect.partE.NotificationActivity

class MainActivity : AppCompatActivity() {

    private lateinit var labList: LinearLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_main)

        title = "CampusConnect Labs"

        labList = findViewById(R.id.labList)

        // A1 - Explicit Intent
        addLabButton(
            "A1 - Explicit Intent (Slide 5.2)",
            ExplicitSenderActivity::class.java
        )

        // A2 - Implicit Intent
        addLabButton(
            "A2 - Implicit Intent (Slide 5.2)",
            ImplicitActivity::class.java
        )

        // A3 - Parcelable and Size Limit
        addLabButton(
            "A3 - Parcelable and Size Limit (Slide 5.3)",
            ParcelSenderActivity::class.java
        )

        // A4 - Activity Result API
        addLabButton(
            "A4 - Activity Result API (Slide 5.4)",
            ResultApiActivity::class.java
        )

        // A5 - Fragments and ViewModel
        addLabButton(
            "A5 - Fragments and ViewModel (Slide 5.5)",
            FragmentLabActivity::class.java
        )

        // A6 - Broadcast
        addLabButton(
            "A6 - Broadcast (Slide 5.6)",
            BroadcastActivity::class.java
        )

        // B1 - Bound Service
        addLabButton(
            "B1 - Bound Service (Slide 5.8)",
            BoundServiceActivity::class.java
        )

        //B2 - Messenger IPC
        addLabButton(
            "B2 - Messenger IPC (Slide 5.9)",
            MessengerClientActivity::class.java
        )

        //C1 - HTTP/REST Retrofit
        addLabButton(
            "C1 - HTTP/REST Retrofit",
            RetrofitActivity::class.java
        )

        //C2 - WebSocket
        addLabButton(
            "C2 - WebSocket",
            WebSocketActivity::class.java
        )

        //C3 - Short-range Radios
        addLabButton(
            "C3 - Short-range Radios",
            ShortRangeActivity::class.java
        )

        //D1 - Phone Calls
        addLabButton(
            "D1 - Phone Calls",
            PhoneActivity::class.java
        )

        //D2 - SMS
        addLabButton(
            "D2 - SMS",
            SmsActivity::class.java
        )

        //E1 - Toast and Snackbar
        addLabButton(
            "E1 - Toast and Snackbar",
            ToastSnackbarActivity::class.java
        )

        //E2 - Dialogs
        addLabButton(
            "E2 - Dialogs",
            DialogActivity::class.java
        )

        //E3 - Notification
        addLabButton(
            "E3 - Notification",
            NotificationActivity::class.java
        )
    }

    private fun addLabButton(
        buttonText: String,
        targetActivity: Class<*>
    ) {

        val button = MaterialButton(this)

        button.text = buttonText
        button.isAllCaps = false

        val params = LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            LinearLayout.LayoutParams.WRAP_CONTENT
        )

        params.setMargins(0, 0, 0, 16)

        button.layoutParams = params

        button.setOnClickListener {

            val intent = Intent(
                this@MainActivity,
                targetActivity
            )

            startActivity(intent)
        }

        labList.addView(button)
    }
}
