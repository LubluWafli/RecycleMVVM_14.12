package com.example.dz_2511

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class ListViewModel : ViewModel() {
    private val repository = ListRepository()
    val items: LiveData<List<ListItem>> = repository.items

    fun updateItemTitle(position: Int, newTitle: String) {
        repository.updateItemTitle(position, newTitle)
    }

    fun updateItemDescription(position: Int, newDescription: String) {
        repository.updateItemDescription(position, newDescription)
    }

    fun addNumberItem() {
        repository.addNumberItem()
    }

    fun clearItemDescription(position: Int) {
        repository.updateItemDescription(position, "")
    }
}