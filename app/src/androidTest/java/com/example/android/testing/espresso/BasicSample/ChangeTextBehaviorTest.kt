package com.example.android.testing.espresso.BasicSample

import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.*
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers.*
import androidx.test.ext.junit.rules.ActivityScenarioRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.filters.LargeTest
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
@LargeTest
class ChangeTextBehaviorTest {// side comment , sorry for late submission ... again

    @get:Rule
    var activityRule = ActivityScenarioRule(MainActivity::class.java)


    @Test()
    fun changeText_sameActivity_foodTest() {
        val favoriteFood = "xinkali"
        onView(withId(R.id.editTextUserInput))
            .perform(typeText(favoriteFood), closeSoftKeyboard())
        onView(withId(R.id.changeTextBt)).perform(click())
        onView(withId(R.id.textToBeChanged))
            .check(matches(withText(favoriteFood)))
    }
    //why can't i add description !!!!
    @Test
    fun changeText_newActivity_movieTest() {
        val favoriteMovie = "indeginous bastards "
        val worseMoveiOfAllTime = "the new snow white move"

        onView(withId(R.id.editTextUserInput))
            .perform(typeText(favoriteMovie), closeSoftKeyboard())

        onView(withId(R.id.changeTextBt)).perform(click())

        onView(withId(R.id.textToBeChanged))
            .check(matches(withText(favoriteMovie)))

        onView(withId(R.id.editTextUserInput))
            .perform(clearText(), typeText(worseMoveiOfAllTime), closeSoftKeyboard())
        onView(withId(R.id.activityChangeTextBtn)).perform(click())

        onView(withId(R.id.show_text_view))
            .check(matches(withText(worseMoveiOfAllTime)))
    }
}
