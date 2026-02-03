package com.learn.myactivity.presentation.activity

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.learn.myactivity.data.model.MyActivity
import com.learn.myactivity.data.repository.ActivityRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class ActivityViewModel(
    private val repository: ActivityRepository
) : ViewModel() {

    private val _activities = MutableStateFlow<List<MyActivity>>(emptyList())
    val activities = _activities.asStateFlow()

    init {
        loadActivities()
    }

    private fun loadActivities() {
        viewModelScope.launch {
            repository.getActivities().collect {
                _activities.value = it
            }
        }
    }

    fun addActivity(activity: MyActivity) {
        viewModelScope.launch {
            repository.addActivity(activity)
            loadActivities()
        }
    }

    fun deleteActivity(id: String) {
        viewModelScope.launch {
            repository.deleteActivity(id)
            loadActivities()
        }
    }
    fun updateActivity(activity: MyActivity) {
        viewModelScope.launch {
            repository.updateActivity(activity)
            loadActivities()
        }
    }

}
