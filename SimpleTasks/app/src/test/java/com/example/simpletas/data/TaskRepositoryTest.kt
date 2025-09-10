package com.example.simpletas.data

import com.example.simpletas.data.Task
import com.example.simpletas.data.TaskDao
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.runBlocking
import org.junit.Before
import org.junit.Test
import org.mockito.Mock
import org.mockito.MockitoAnnotations
import org.mockito.kotlin.verify
import org.mockito.kotlin.whenever

class TaskRepositoryTest {

    @Mock
    private lateinit var mockTaskDao: TaskDao

    private lateinit var taskRepository: TaskRepository

    @Before
    fun setup() {
        MockitoAnnotations.openMocks(this)
        taskRepository = TaskRepository(mockTaskDao)
    }

    @Test
    fun `getAllTasks returns tasks from dao`() = runBlocking {
        val tasks = listOf(Task(1, "Test Task", null, 0, 0, false))
        whenever(mockTaskDao.getAllTasks()).thenReturn(flowOf(tasks))

        val result = taskRepository.getAllTasks()

        verify(mockTaskDao).getAllTasks()
    }

    @Test
    fun `insertTask calls dao insertTask`() = runBlocking {
        val task = Task(1, "New Task", null, 0, 0, false)
        taskRepository.insertTask(task)
        verify(mockTaskDao).insertTask(task)
    }

    @Test
    fun `updateTask calls dao updateTask`() = runBlocking {
        val task = Task(1, "Updated Task", null, 0, 0, true)
        taskRepository.updateTask(task)
        verify(mockTaskDao).updateTask(task)
    }

    @Test
    fun `deleteTask calls dao deleteTask`() = runBlocking {
        val task = Task(1, "Deleted Task", null, 0, 0, false)
        taskRepository.deleteTask(task)
        verify(mockTaskDao).deleteTask(task)
    }
}