package com.example.simpletas.viewmodel

import androidx.arch.core.executor.testing.InstantTaskExecutorRule
import com.example.simpletas.data.Task
import com.example.simpletas.data.TaskRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.TestCoroutineDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runBlockingTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.mockito.Mock
import org.mockito.MockitoAnnotations
import org.mockito.kotlin.verify
import org.mockito.kotlin.whenever

@ExperimentalCoroutinesApi
class TaskListViewModelTest {

    @get:Rule
    val instantTaskExecutorRule = InstantTaskExecutorRule()

    @Mock
    private lateinit var mockTaskRepository: TaskRepository

    private lateinit var taskListViewModel: TaskListViewModel

    private val testDispatcher = TestCoroutineDispatcher()

    @Before
    fun setup() {
        MockitoAnnotations.openMocks(this)
        Dispatchers.setMain(testDispatcher)
        taskListViewModel = TaskListViewModel(mockTaskRepository)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
        testDispatcher.cleanupTestCoroutines()
    }

    @Test
    fun `getAllTasks returns tasks from repository`() = testDispatcher.runBlockingTest {
        val tasks = listOf(Task(1, "Test Task", null, 0, 0, false))
        whenever(mockTaskRepository.getAllTasks()).thenReturn(flowOf(tasks))

        val result = taskListViewModel.allTasks.first()

        assert(result == tasks)
        verify(mockTaskRepository).getAllTasks()
    }

    @Test
    fun `insertTask calls repository insertTask`() = testDispatcher.runBlockingTest {
        val task = Task(1, "New Task", null, 0, 0, false)
        taskListViewModel.insertTask(task)
        verify(mockTaskRepository).insertTask(task)
    }

    @Test
    fun `updateTask calls repository updateTask`() = testDispatcher.runBlockingTest {
        val task = Task(1, "Updated Task", null, 0, 0, true)
        taskListViewModel.updateTask(task)
        verify(mockTaskRepository).updateTask(task)
    }

    @Test
    fun `deleteTask calls repository deleteTask`() = testDispatcher.runBlockingTest {
        val task = Task(1, "Deleted Task", null, 0, 0, false)
        taskListViewModel.deleteTask(task)
        verify(mockTaskRepository).deleteTask(task)
    }
}