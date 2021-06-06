package com.example.notesapp

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.fragment.findNavController
import com.example.notesapp.databinding.FragmentDescriptionBinding

class NoteDetailFragment : Fragment() {

    private var _binding: FragmentDescriptionBinding? = null

    private val binding get() = _binding!!

    var position: Int = 0
    var itemlist = ArrayList<NoteModel>()
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentDescriptionBinding.inflate(inflater, container, false)
        if (arguments?.getParcelableArrayList<NoteModel>("bundleArray") != null ) {
            itemlist = arguments?.getParcelableArrayList<NoteModel>("bundleArray") as ArrayList<NoteModel>
        }
        if (arguments?.getInt("position") != null) {
            position = arguments?.getInt("position")!!
        }
        val note = position?.let { itemlist?.get(it) }
        if (note != null) {
            binding.editTextViewTitle.setText(note.title)
        }
        if (note != null) {
            binding.editTextViewDescription.setText(note.description)
        }
        return binding.root
    }
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.buttonSave.setOnClickListener {
            val note = NoteModel(title = binding.editTextViewTitle.text.toString())
            note.description = binding.editTextViewDescription.text.toString()
            itemlist[position] = note
            val bundle = Bundle()
            bundle.putParcelableArrayList("itemlist", itemlist)
            bundle.putInt("position", position)
            findNavController().navigate(R.id.action_SecondFragment_to_FirstFragment, bundle)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}