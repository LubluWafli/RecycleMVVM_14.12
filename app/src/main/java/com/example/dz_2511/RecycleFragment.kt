package com.example.dz_2511

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.dz_2511.databinding.FragmentRecycleBinding

class RecycleFragment : Fragment(), ListAdapter.OnItemClickListener {

    private var _binding: FragmentRecycleBinding? = null
    private val binding get() = _binding!!

    private lateinit var adapter: ListAdapter
    private val viewModel: ListViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentRecycleBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        adapter = ListAdapter()
        adapter.setOnItemClickListener(this)

        binding.recyclerView.layoutManager = LinearLayoutManager(requireContext())
        binding.recyclerView.adapter = adapter

        viewModel.items.observe(viewLifecycleOwner) { items ->
            adapter.setItems(items)
        }

        binding.fab.setOnClickListener {
            viewModel.addNumberItem()
            binding.recyclerView.smoothScrollToPosition(adapter.itemCount - 1)
        }
    }

    override fun onItemClick(position: Int, item: ListItem, currentDescription: String) {
        showSimpleDescriptionEdit(position, currentDescription)
    }

    override fun onTitleClick(position: Int, item: ListItem, currentTitle: String) {
        showSimpleRenameDialog(position, currentTitle)
    }

    private fun showSimpleRenameDialog(position: Int, currentTitle: String) {
        val editText = android.widget.EditText(requireContext()).apply {
            setText(currentTitle)
            setSelection(currentTitle.length)
            hint = "Введите новое название"
        }

        android.app.AlertDialog.Builder(requireContext())
            .setTitle("Переименовать элемент")
            .setView(editText)
            .setPositiveButton("Сохранить") { _, _ ->
                val newTitle = editText.text.toString().trim()
                if (newTitle.isNotEmpty()) {
                    viewModel.updateItemTitle(position, newTitle)
                    Toast.makeText(
                        requireContext(),
                        "Переименовано: $newTitle",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }
            .setNegativeButton("Отмена", null)
            .show()
    }

    private fun showSimpleDescriptionEdit(position: Int, currentDescription: String) {
        val editText = android.widget.EditText(requireContext()).apply {
            setText(currentDescription)
            setSelection(currentDescription.length)
            hint = "Введите описание"
        }

        android.app.AlertDialog.Builder(requireContext())
            .setTitle("Изменить описание")
            .setMessage("Введите новое описание для элемента:")
            .setView(editText)
            .setPositiveButton("Сохранить") { _, _ ->
                val newDescription = editText.text.toString().trim()
                viewModel.updateItemDescription(position, newDescription)
                Toast.makeText(
                    requireContext(),
                    "Описание обновлено",
                    Toast.LENGTH_SHORT
                ).show()
            }
            .setNegativeButton("Отмена", null)
            .setNeutralButton("Очистить") { _, _ ->
                viewModel.clearItemDescription(position)
            }
            .show()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}