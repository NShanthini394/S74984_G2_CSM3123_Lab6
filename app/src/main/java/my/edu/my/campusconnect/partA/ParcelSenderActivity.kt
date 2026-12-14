
package my.edu.my.campusconnect.partA

import android.content.Intent
import android.os.Bundle
import android.os.Parcel
import androidx.appcompat.app.AppCompatActivity
import my.edu.my.campusconnect.databinding.ActivityParcelSenderBinding

class ParcelSenderActivity : AppCompatActivity() {

    private lateinit var binding: ActivityParcelSenderBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityParcelSenderBinding.inflate(layoutInflater)
        setContentView(binding.root)

        title = "Parcelable and Size Limit"

        // 1. Send complete Student object using Parcelable
        binding.btnParcel.setOnClickListener {

            val intent = Intent(
                this,
                StudentDetailActivity::class.java
            )

            intent.putExtra(
                StudentDetailActivity.EXTRA_STUDENT,
                Student("Aina", "S12345", 3.65)
            )

            startActivity(intent)
        }

        // 2. Send only Student ID
        binding.btnId.setOnClickListener {

            val intent = Intent(
                this,
                StudentDetailActivity::class.java
            )

            intent.putExtra(
                StudentDetailActivity.EXTRA_ID,
                2
            )

            startActivity(intent)
        }

        // 3. Benchmark Parcelable vs Serializable
        binding.btnBench.setOnClickListener {

            binding.tvResult.text = benchmark()
        }

        // 4. Demonstrate large Intent data
        binding.btnTooBig.setOnClickListener {

            binding.tvResult.text =
                "Sending a 2 MB object. This may cause TransactionTooLargeException."

            val intent = Intent(
                this,
                StudentDetailActivity::class.java
            )

            intent.putExtra(
                "blob",
                ByteArray(2 * 1024 * 1024)
            )

            startActivity(intent)
        }
    }

    // Compare Parcelable and Serializable
    private fun benchmark(): String {

        val p = Student("Aina", "S12345", 3.65)

        val s = StudentS("Aina", "S12345", 3.65)

        fun timeMs(write: (Parcel) -> Unit): Long {

            val t0 = System.nanoTime()

            repeat(5000) {

                val parcel = Parcel.obtain()

                try {
                    write(parcel)
                } finally {
                    parcel.recycle()
                }
            }

            return (System.nanoTime() - t0) / 1_000_000
        }

        // Warm-up runs
        timeMs { it.writeParcelable(p, 0) }
        timeMs { it.writeSerializable(s) }

        // Actual benchmark
        val parcelMs = timeMs {
            it.writeParcelable(p, 0)
        }

        val serialMs = timeMs {
            it.writeSerializable(s)
        }

        return "Parcelable: $parcelMs ms\n" +
                "Serializable: $serialMs ms\n" +
                "(5000 writes)"
    }
}
