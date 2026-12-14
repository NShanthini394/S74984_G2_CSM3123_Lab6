
package my.edu.my.campusconnect.partA

import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import my.edu.my.campusconnect.R

class DisplayFragment : Fragment(R.layout.fragment_display) {

    private val shared: SharedViewModel by activityViewModels()

    override fun onViewCreated(
        view: View,
        savedInstanceState: Bundle?
    ) {
        super.onViewCreated(view, savedInstanceState)

        val tvNote = view.findViewById<TextView>(R.id.tvNote)
        val tvCount = view.findViewById<TextView>(R.id.tvCount)

        parentFragmentManager.setFragmentResultListener(
            "note_request",
            viewLifecycleOwner
        ) { _, bundle ->

            val note = bundle.getString("note") ?: ""

            tvNote.text = "Note: $note"
        }

        shared.count.observe(viewLifecycleOwner) { count ->
            tvCount.text = "Count: $count"
        }
    }
}
