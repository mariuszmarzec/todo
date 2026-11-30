package com.marzec.todo.screen.addsubtask.model

import com.marzec.todo.model.Task
import kotlinx.datetime.LocalDateTime
import kotlin.test.Test
import kotlin.test.assertEquals

class AddSubTaskStoreTest {

    @Test
    fun localTasksWithoutOwnerAreAvailableWhenAddingSubtask() {
        val tasks = listOf(
            task(id = 1),
            task(id = 2),
            task(id = 3)
        )

        val result = tasks.filterAvailableForSubtask(
            rootId = 1,
            currentUserId = 1
        )

        assertEquals(listOf(2, 3), result.map { it.id })
    }

    @Test
    fun tasksOwnedByAnotherUserAreExcluded() {
        val tasks = listOf(
            task(id = 1),
            task(id = 2, ownerId = 2),
            task(id = 3, ownerId = 1)
        )

        val result = tasks.filterAvailableForSubtask(
            rootId = 1,
            currentUserId = 1
        )

        assertEquals(listOf(3), result.map { it.id })
    }

    private fun task(
        id: Int,
        ownerId: Int? = null
    ) = Task(
        id = id,
        description = "Task $id",
        addedTime = LocalDateTime.parse("2026-11-30T10:00:00"),
        modifiedTime = LocalDateTime.parse("2026-11-30T10:00:00"),
        parentTaskId = null,
        subTasks = emptyList(),
        isToDo = true,
        priority = 1,
        scheduler = null,
        expirationDate = null,
        shares = emptyList(),
        ownerId = ownerId
    )
}
