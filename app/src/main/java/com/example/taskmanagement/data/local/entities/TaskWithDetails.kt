package com.example.taskmanagement.data.local.entities

import androidx.room.Embedded
import androidx.room.Relation

data class TaskWithGroup(
    @Embedded val task: TaskEntity,
    @Relation(
        parentColumn = "groupId",
        entityColumn = "id"
    )
    val group: TaskGroupEntity
)

data class TaskWithNotes(
    @Embedded val task: TaskEntity,
    @Relation(
        parentColumn = "id",
        entityColumn = "taskId"
    )
    val notes: List<NoteEntity>
)
