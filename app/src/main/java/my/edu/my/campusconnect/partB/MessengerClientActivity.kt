
package my.edu.my.campusconnect.partB

import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.content.ServiceConnection
import android.os.Bundle
import android.os.Handler
import android.os.IBinder
import android.os.Looper
import android.os.Message
import android.os.Messenger
import android.os.Process
import android.os.RemoteException
import android.os.SystemClock
import android.util.Log
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import my.edu.my.campusconnect.databinding.ActivityMessengerClientBinding

class MessengerClientActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMessengerClientBinding

    private var serviceMessenger: Messenger? = null
    private var bound = false

    private var pending = 0
    private var t0 = 0L

    // Client Messenger receives replies from the service
    private val clientMessenger = Messenger(
        object : Handler(Looper.getMainLooper()) {

            override fun handleMessage(msg: Message) {

                if (msg.what != MessengerService.MSG_REPLY) {
                    return
                }

                if (pending > 0) {

                    pending--

                    if (pending == 0) {

                        val elapsed =
                            SystemClock.elapsedRealtime() - t0

                        binding.tvReply.text =
                            "1000 round trips: $elapsed ms"
                    }

                } else {

                    val text = msg.data.getString(
                        MessengerService.KEY_TEXT
                    )

                    val servicePid = msg.data.getInt(
                        MessengerService.KEY_PID
                    )

                    binding.tvReply.text =
                        "$text\n" +
                                "Service PID: $servicePid\n" +
                                "My PID: ${Process.myPid()}"
                }
            }
        }
    )

    // Connect to MessengerService
    private val connection = object : ServiceConnection {

        override fun onServiceConnected(
            name: ComponentName?,
            binder: IBinder?
        ) {

            if (binder == null) return

            serviceMessenger = Messenger(binder)

            bound = true

            Log.d(
                "LAB",
                "binder class = ${binder.javaClass.name}"
            )

            binding.tvStatus.text = "Connected to MessengerService"
        }

        override fun onServiceDisconnected(
            name: ComponentName?
        ) {

            serviceMessenger = null
            bound = false

            binding.tvStatus.text = "Disconnected"
        }
    }

    // Send message to remote service
    private fun send(text: String): Boolean {

        val messenger = serviceMessenger ?: return false

        val msg = Message.obtain(
            null,
            MessengerService.MSG_HELLO
        ).apply {

            data = Bundle().apply {
                putString(
                    MessengerService.KEY_TEXT,
                    text
                )
            }

            replyTo = clientMessenger
        }

        return try {

            messenger.send(msg)
            true

        } catch (e: RemoteException) {

            binding.tvStatus.text = "Send failed"
            false
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMessengerClientBinding.inflate(layoutInflater)

        setContentView(binding.root)

        title = "B2 - Messenger IPC"

        // Send one message
        binding.btnSend.setOnClickListener {

            val text = binding.etText.text.toString()

            if (text.isBlank()) {

                Toast.makeText(
                    this,
                    "Please enter a message",
                    Toast.LENGTH_SHORT
                ).show()

            } else if (!send(text)) {

                binding.tvStatus.text = "Service not connected"
            }
        }

        // Benchmark 1000 round trips
        binding.btnBench.setOnClickListener {

            if (serviceMessenger == null) {

                binding.tvStatus.text = "Service not connected"
                return@setOnClickListener
            }

            pending = 1000

            t0 = SystemClock.elapsedRealtime()

            binding.tvReply.text = "Running benchmark..."

            for (i in 0 until 1000) {

                if (!send("ping $i")) {

                    pending = 0
                    binding.tvReply.text = "Benchmark failed"
                    break
                }
            }
        }
    }

    override fun onStart() {
        super.onStart()

        bound = bindService(
            Intent(this, MessengerService::class.java),
            connection,
            Context.BIND_AUTO_CREATE
        )

        if (!bound) {
            binding.tvStatus.text = "Unable to bind service"
        }
    }

    override fun onStop() {
        super.onStop()

        if (bound) {

            unbindService(connection)

            bound = false
            serviceMessenger = null
        }
    }
}
