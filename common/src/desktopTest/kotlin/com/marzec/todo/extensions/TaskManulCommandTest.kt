package com.marzec.todo.extensions

import com.marzec.todo.model.Task
import kotlinx.datetime.LocalDateTime
import kotlin.test.Test
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class TaskManulCommandTest {

    @Test
    fun detectsCommandInRootDescription() {
        assertTrue(task("Implement /manul command").containsManulCommand())
    }

    @Test
    fun detectsCommandInNestedSubtasks() {
        val task = task(
            description = "Parent task",
            subTasks = listOf(
                task(
                    description = "Child task",
                    subTasks = listOf(task("Grandchild task with /manul"))
                )
            )
        )

        assertTrue(task.containsManulCommand())
    }

    @Test
    fun ignoresTasksWithoutCommandInTheirTree() {
        val task = task(
            description = "Parent task",
            subTasks = listOf(task("Child task"), task("Another child"))
        )

        assertFalse(task.containsManulCommand())
    }

    private fun task(
        description: String,
        subTasks: List<Task> = emptyList(),
        id: Int = 1
    ) = Task(
        id = id,
        description = description,
        addedTime = LocalDateTime(2025, 1, 1, 0, 0),
        modifiedTime = LocalDateTime(2025, 1, 1, 0, 0),
        parentTaskId = null,
        subTasks = subTasks,
        isToDo = true,
        priority = 0,
        scheduler = null,
        expirationDate = null,
        shares = emptyList(),
        ownerId = null
    )
}
