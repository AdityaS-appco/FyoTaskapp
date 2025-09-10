package com.example.simpletas

import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.*
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers.*
import androidx.test.ext.junit.rules.ActivityScenarioRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.simpletas.view.MainActivity
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class AddTaskFlowTest {

    @get:Rule
    val activityRule = ActivityScenarioRule(MainActivity::class.java)

    @Test
    fun testAddTask() {
        // Click on the FAB to add a new task
        onView(withId(com.example.simpletas.R.id.fab_add_task)).perform(click())

        // Type in the task title
        onView(withId(com.example.simpletas.R.id.edit_text_task_title)).perform(typeText("New Task"), closeSoftKeyboard())

        // Type in the task details
        onView(withId(com.example.simpletas.R.id.edit_text_task_details)).perform(typeText("Task Details"), closeSoftKeyboard())

        // Click on the save button
        onView(withId(com.example.simpletas.R.id.button_save_task)).perform(click())

        // Verify that the new task is displayed in the list
        onView(withText("New Task")).check(matches(isDisplayed()))
    }
}