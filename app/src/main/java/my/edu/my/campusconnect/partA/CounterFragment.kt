
package my.edu.my.campusconnect.partA

import android.os.Bundle
import android.view.View
import android.widget.Button
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import my.edu.my.campusconnect.R

class CounterFragment : Fragment(R.layout.fragment_counter) {

    private val shared: SharedViewModel by activityViewModels()

    override fun onViewCreated(
        view: View,
        savedInstanceState: Bundle?
    ) {
        super.onViewCreated(view, savedInstanceState)

        val btnPlus = view.findViewById<Button>(R.id.btnPlus)

        btnPlus.setOnClickListener {
            shared.increment()
        }
    }
}
