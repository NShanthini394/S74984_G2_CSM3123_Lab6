
package my.edu.my.campusconnect.partB

import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.content.ServiceConnection
import android.os.Bundle
import android.os.IBinder
import android.os.Process
import android.util.Log
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import my.edu.my.campusconnect.databinding.ActivityBoundServiceBinding

class BoundServiceActivity : AppCompatActivity() {

    private lateinit var binding: ActivityBoundServiceBinding

    private var service: CounterService? = null

    private var bound = false

    // ITEM 2: ServiceConnection
    private val connection = object : ServiceConnection {

        override fun onServiceConnected(
            name: ComponentName?,
            binder: IBinder?
        ) {

            val localBinder = binder as CounterService.LocalBinder

            service = localBinder.getService()

            bound = true

            Log.d("LAB", "binder class = ${binder.javaClass.name}")

            binding.tvStatus.text =
                "Bound. Service PID: ${service?.pid()}, My PID: ${Process.myPid()}"
        }

        override fun onServiceDisconnected(name: ComponentName?) {

            service = null

            binding.tvStatus.text = "Disconnected"
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityBoundServiceBinding.inflate(layoutInflater)

        setContentView(binding.root)

        title = "B1 - Bound Service"

        // Get next number from service
        binding.btnNext.setOnClickListener {

            val s = service

            if (s != null) {

                binding.tvNumber.text = "Number: ${s.nextNumber()}"

            } else {

                Toast.makeText(
                    this,
                    "Not bound yet",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }

        // Start the service
        binding.btnStart.setOnClickListener {

            startService(
                Intent(this, CounterService::class.java)
            )
        }

        // Stop the started service
        binding.btnStop.setOnClickListener {

            stopService(
                Intent(this, CounterService::class.java)
            )
        }

        // Test 1000 local service method calls
        binding.btnLoop.setOnClickListener {

            val s = service ?: return@setOnClickListener

            val t0 = System.nanoTime()

            repeat(1000) {
                s.nextNumber()
            }

            val elapsed =
                (System.nanoTime() - t0) / 1000

            binding.tvNumber.text =
                "1000 local calls: $elapsed microseconds"
        }
    }

    // ITEM 3: Bind to service
    override fun onStart() {
        super.onStart()

        bound = bindService(
            Intent(this, CounterService::class.java),
            connection,
            Context.BIND_AUTO_CREATE
        )
    }

    // Disconnect when activity stops
    override fun onStop() {
        super.onStop()

        if (bound) {

            unbindService(connection)

            bound = false

            service = null
        }
    }
}
