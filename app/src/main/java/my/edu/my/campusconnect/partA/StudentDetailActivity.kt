
package my.edu.my.campusconnect.partA

import android.os.Build
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import my.edu.my.campusconnect.databinding.ActivityStudentDetailBinding

class StudentDetailActivity : AppCompatActivity() {

    companion object {
        const val EXTRA_STUDENT = "extra_student"
        const val EXTRA_ID = "extra_id"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val binding = ActivityStudentDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        title = "Student Details"

        // Receive Parcelable Student object
        val student: Student? =
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                intent.getParcelableExtra(
                    EXTRA_STUDENT,
                    Student::class.java
                )
            } else {
                @Suppress("DEPRECATION")
                intent.getParcelableExtra(EXTRA_STUDENT)
            }

        // If no Student object, retrieve using ID
        val result = student ?: StudentRepository.find(
            intent.getIntExtra(EXTRA_ID, -1)
        )

        // Display student details
        binding.tvDetail.text = result?.let {
            "${it.name}\n${it.matric}\nCGPA ${it.cgpa}"
        } ?: "Student not found"
    }
}
