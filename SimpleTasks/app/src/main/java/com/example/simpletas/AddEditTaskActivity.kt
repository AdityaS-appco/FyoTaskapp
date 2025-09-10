package com.example.simpletas

import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.example.simpletas.data.Task
import com.example.simpletas.databinding.ActivityAddEditTaskBinding
import com.example.simpletas.viewmodel.AddEditTaskViewModel
import dagger.hilt.android.AndroidEntryPoint
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch
import java.util.Date
import android.view.View

@AndroidEntryPoint
class AddEditTaskActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAddEditTaskBinding
    private val addEditTaskViewModel: AddEditTaskViewModel by viewModels()
    private var taskId: Int = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAddEditTaskBinding.inflate(layoutInflater)
        setContentView(binding.root)

        taskId = intent.getIntExtra("task_id", 0)
        if (taskId != 0) {
            addEditTaskViewModel.loadTask(taskId)
            binding.buttonDelete.visibility = View.VISIBLE
        }

        lifecycleScope.launch {
            addEditTaskViewModel.task.collectLatest { task ->
                task?.let {
                    binding.editTextTitle.setText(it.title)
                    binding.editTextDetails.setText(it.details)
                }
            }
        }

        binding.buttonSave.setOnClickListener {
            saveTask()
        }

        binding.buttonDelete.setOnClickListener {
            deleteTask()
        }
    }

    private fun saveTask() {
        val title = binding.editTextTitle.text.toString().trim()
        val details = binding.editTextDetails.text.toString().trim()

        if (title.isEmpty()) {
            binding.editTextTitle.error = "Title cannot be empty"
            return
        }

        val currentTime = Date().time

        if (taskId == 0) {
            // New task
            val newTask = Task(title = title, details = details, createdAt = currentTime, updatedAt = currentTime, isDone = false)
            addEditTaskViewModel.insertTask(newTask)
        } else {
            // Existing task
            val updatedTask = addEditTaskViewModel.task.value?.copy(
                title = title,
                details = details,
                updatedAt = currentTime
            )
            updatedTask?.let { addEditTaskViewModel.updateTask(it) }
        }
        finish()
    }

    private fun deleteTask() {
        addEditTaskViewModel.task.value?.let { task ->
            addEditTaskViewModel.deleteTask(task)
        }
        finish()
    }
}