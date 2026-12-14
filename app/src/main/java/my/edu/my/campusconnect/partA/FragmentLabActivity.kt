
package my.edu.my.campusconnect.partA

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import my.edu.my.campusconnect.R
import my.edu.my.campusconnect.databinding.ActivityFragmentLabBinding

class FragmentLabActivity : AppCompatActivity() {

    private lateinit var binding: ActivityFragmentLabBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityFragmentLabBinding.inflate(layoutInflater)
        setContentView(binding.root)

        title = "A5 - Fragments and ViewModel"

        if (savedInstanceState == null) {
            supportFragmentManager.beginTransaction()
                .replace(
                    R.id.fcvHeader,
                    HeaderFragment.newInstance("Fragment Communication Lab")
                )
                .commit()
        }
    }
}
