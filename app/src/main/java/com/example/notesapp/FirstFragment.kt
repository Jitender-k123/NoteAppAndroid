package com.example.notesapp

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.fragment.findNavController
import com.example.notesapp.databinding.FragmentFirstBinding
import android.widget.ArrayAdapter
/**
 * A simple [Fragment] subclass as the default destination in the navigation.
 */
class FirstFragment : Fragment() {
    private var _binding: FragmentFirstBinding? = null

    // This property is only valid between onCreateView and
    // onDestroyView.
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentFirstBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.buttonFirst.setOnClickListener {
            findNavController().navigate(R.id.action_FirstFragment_to_SecondFragment)
        }

        // Initializing the array lists and the adapter
        var itemlist = kotlin.collections.arrayListOf<NoteModel>()
        val adapter = activity?.let {
            ArrayAdapter<NoteModel>(
                it,
                android.R.layout.simple_list_item_multiple_choice,
                itemlist
            )
        }
        // Adding the items to the list when the add button is pressed
        binding.add.setOnClickListener {
            val note = NoteModel(title = binding.editText.text.toString())
            itemlist.add(note)
            binding.listView.adapter =  adapter
            if (adapter != null) {
                adapter.notifyDataSetChanged()
            }
            // This is because every time when you add the item the input space or the eidt text space will be cleared
            binding.editText.text.clear()
        }
        // Clearing all the items in the list when the clear button is pressed
        if (adapter != null) {
            binding.clear.setOnClickListener {
                itemlist.clear()
                adapter.notifyDataSetChanged()
            }
        }
        // Adding the toast message to the list when an item on the list is pressed
        binding.listView.setOnItemClickListener { adapterView, view, i, l ->
            android.widget.Toast.makeText(getActivity()?.getApplicationContext(),
                "You Selected the item --> "+itemlist.get(i).title,
                android.widget.Toast.LENGTH_SHORT).show()
        }
        // Selecting and Deleting the items from the list when the delete button is pressed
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