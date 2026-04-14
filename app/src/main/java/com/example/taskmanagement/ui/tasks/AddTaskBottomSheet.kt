package com.example.taskmanagement.ui.tasks

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import androidx.fragment.app.viewModels
import com.example.taskmanagement.data.local.entities.TaskGroupEntity
import com.example.taskmanagement.databinding.FragmentAddTaskBinding
import com.example.taskmanagement.ui.home.HomeViewModel
import com.google.android.material.bottomsheet.BottomSheetDialogFragment
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class AddTaskBottomSheet : BottomSheetDialogFragment() {

    private var _binding: FragmentAddTaskBinding? = null
    private val binding get() = _binding!!
    
    private val viewModel: HomeViewModel by viewModels()
    private var groups: List<TaskGroupEntity> = emptyList()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentAddTaskBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Setup Groups Spinner (Simple example)
        // In a real app, observe groups from ViewModel
        
        binding.btnSave.setOnClickListener {
            val name = binding.etTaskName.text.toString()
            if (name.isNotEmpty()) {
                // For now, hardcode groupId 1 and current date
                viewModel.addTask(name, 1, System.currentTimeMillis() + 86400000)
                dismiss()
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
