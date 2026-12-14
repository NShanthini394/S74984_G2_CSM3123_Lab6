
package my.edu.my.campusconnect.partA

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import androidx.fragment.app.Fragment
import my.edu.my.campusconnect.R

class InputFragment : Fragment(R.layout.fragment_input) {

    override fun onViewCreated(
        view: View,
        savedInstanceState: Bundle?
    ) {
        super.onViewCreated(view, savedInstanceState)

        val etNote = view.findViewById<EditText>(R.id.etNote)
        val btnSendNote = view.findViewById<Button>(R.id.btnSendNote)

        btnSendNote.setOnClickListener {

            val note = etNote.text.toString()

            // Send note using Fragment Result API
            parentFragmentManager.setFragmentResult(
                "note_request",
                Bundle().apply {
                    putString("note", note)
                }
            )
        }
    }
}
