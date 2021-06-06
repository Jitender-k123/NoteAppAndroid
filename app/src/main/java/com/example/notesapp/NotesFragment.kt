package com.example.notesapp

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.fragment.findNavController
import com.example.notesapp.databinding.FragmentNotesBinding
import android.widget.ArrayAdapter

class NotesFragment : Fragment() {
    private var _binding: FragmentNotesBinding? = null
    private val binding get() = _binding!!
    var itemlist = ArrayList<NoteModel>()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentNotesBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        if (arguments?.getParcelableArrayList<NoteModel>("itemlist") != null ) {
            itemlist = arguments?.getParcelableArrayList<NoteModel>("itemlist") as ArrayList<NoteModel>
        }
        val adapter = activity?.let {
            ArrayAdapter<NoteModel>(
                it,
                android.R.layout.simple_list_item_multiple_choice,
                itemlist
            )
        }
        binding.listView.adapter =  adapter
        if (adapter != null) {
            adapter.notifyDataSetChanged()
        }

        binding.add.setOnClickListener {
            var title = binding.editText.text.toString()
            if (title.count() == 0) {
                title = "New Note"
            }
            val note = NoteModel(title = title)
            note.description = ""
            itemlist.add(note)
            binding.listView.adapter =  adapter
            if (adapter != null) {
                adapter.notifyDataSetChanged()
            }
            binding.editText.text.clear()
        }
        if (adapter != null) {
            binding.clear.setOnClickListener {
                itemlist.clear()
                adapter.notifyDataSetChanged()
            }
        }
        binding.listView.setOnItemClickListener { adapterView, view, i, l ->
            val bundle = Bundle()
            bundle.putParcelableArrayList("bundleArray", itemlist)
            bundle.putInt("position", i)
            findNavController().navigate(R.id.action_FirstFragment_to_SecondFragment, bundle)
        }

        if (adapter != null) {
            binding.delete.setOnClickListener {
                val position: android.util.SparseBooleanArray = binding.listView.checkedItemPositions
                val count = binding.listView.count
                var item = count - 1
                while (item >= 0) {
                    if (position.get(item))
                    {
                        if (adapter != null) {
                            adapter.remove(itemlist.get(item))
                        }
                    }
                    item--
                }
                position.clear()
                adapter.notifyDataSetChanged()
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}