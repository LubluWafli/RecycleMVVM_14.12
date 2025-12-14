package com.example.dz_2511

import androidx.lifecycle.MutableLiveData

class ListRepository {
    val items = MutableLiveData<List<ListItem>>()
    private val itemsList = mutableListOf<ListItem>()

    init {
        loadInitialData()
    }

    private fun loadInitialData() {
        for (i in 1..10) {
            itemsList.add(ListItem(
                id = i,
                title = "Предмет $i",
                type = ItemType.NUMBER,
                description = ""
            ))
        }

        for (i in 11..20) {
            itemsList.add(ListItem(
                id = i,
                title = "Предмет $i",
                type = ItemType.IMAGE,
                description = ""
            ))
        }
        items.value = itemsList
    }

    fun updateItemTitle(position: Int, newTitle: String) {
        if (position in itemsList.indices) {
            itemsList[position] = itemsList[position].copy(title = newTitle)
            items.value = itemsList
        }
    }

    fun updateItemDescription(position: Int, newDescription: String) {
        if (position in itemsList.indices) {
            itemsList[position] = itemsList[position].copy(description = newDescription)
            items.value = itemsList
        }
    }

    fun addNumberItem() {
        val newId = itemsList.size + 1
        itemsList.add(ListItem(
            id = newId,
            title = "Предмет $newId (добавлен)",
            type = ItemType.NUMBER,
            description = ""
        ))
        items.value = itemsList
    }
}