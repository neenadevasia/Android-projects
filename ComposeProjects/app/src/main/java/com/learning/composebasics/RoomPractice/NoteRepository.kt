package com.learning.composebasics.RoomPractice

class NoteRepository(private val dao: NoteDao) {

    val notes = dao.observeAll()

    suspend fun add(text: String){
        val cleaned = text.trim()
        if(cleaned.isEmpty()) return
        dao.insert(Note(text = cleaned))
    }

    suspend fun delete(id: Long) = dao.deleteById(id)
    suspend fun deleteAll() = dao.deleteAll()
}