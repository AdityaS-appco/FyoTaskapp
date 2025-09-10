package com.example.simpletas.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.CheckBox
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.simpletas.R
import com.example.simpletas.data.Task
import java.text.SimpleDateFormat
import java.util.*

class TaskAdapter(private val onItemClick: (Task) -> Unit, private val onTaskCheck: (Task, Boolean) -> Unit) :
    ListAdapter<Task, TaskAdapter.TaskViewHolder>(TaskDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TaskViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_task, parent, false)
        return TaskViewHolder(view)
    }

    override fun onBindViewHolder(holder: TaskViewHolder, position: Int) {
        val task = getItem(position)
        holder.bind(task)
    }

    inner class TaskViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val titleTextView: TextView = itemView.findViewById(R.id.textViewTaskTitle)
        private val timestampTextView: TextView = itemView.findViewById(R.id.textViewTaskTimestamp)
        private val doneCheckBox: CheckBox = itemView.findViewById(R.id.checkBoxTaskDone)

        fun bind(task: Task) {
            titleTextView.text = task.title
            val dateFormat = SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.getDefault())
            timestampTextView.text = "Created: ${dateFormat.format(Date(task.createdAt))}"
            doneCheckBox.isChecked = task.isDone

            itemView.setOnClickListener { onItemClick(task) }
            doneCheckBox.setOnCheckedChangeListener { _, isChecked ->
                onTaskCheck(task, isChecked)
            }
        }
    }

    class TaskDiffCallback : DiffUtil.ItemCallback<Task>() {
        override fun areItemsTheSame(oldItem: Task, newItem: Task): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: Task, newItem: Task): Boolean {
            return oldItem == newItem
        }
    }
}