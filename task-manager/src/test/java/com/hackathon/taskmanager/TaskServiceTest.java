package com.hackathon.taskmanager;

import com.hackathon.taskmanager.dto.TaskRequest;
import com.hackathon.taskmanager.dto.TaskResponse;
import com.hackathon.taskmanager.model.TaskPriority;
import com.hackathon.taskmanager.model.TaskStatus;
import com.hackathon.taskmanager.service.TaskService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Transactional
class TaskServiceTest {

    @Autowired
    private TaskService taskService;

    @Test
    void contextLoads() {
    }

    @Test
    void shouldCreateTask() {
        TaskRequest request = new TaskRequest();
        request.setTitle("Test Task");
        request.setDescription("A test task description");
        request.setPriority(TaskPriority.HIGH);

        TaskResponse response = taskService.createTask(request);

        assertNotNull(response.getId());
        assertEquals("Test Task", response.getTitle());
        assertEquals(TaskPriority.HIGH, response.getPriority());
        assertEquals(TaskStatus.TODO, response.getStatus());
    }

    @Test
    void shouldGetAllTasks() {
        List<TaskResponse> tasks = taskService.getAllTasks();
        assertNotNull(tasks);
        assertFalse(tasks.isEmpty());
    }

    @Test
    void shouldGetTaskById() {
        TaskRequest request = new TaskRequest();
        request.setTitle("Find Me Task");
        request.setDescription("Task to be found");
        TaskResponse created = taskService.createTask(request);

        TaskResponse found = taskService.getTaskById(created.getId());

        assertEquals(created.getId(), found.getId());
        assertEquals("Find Me Task", found.getTitle());
    }

    @Test
    void shouldUpdateTask() {
        TaskRequest createReq = new TaskRequest();
        createReq.setTitle("Original Title");
        TaskResponse created = taskService.createTask(createReq);

        TaskRequest updateReq = new TaskRequest();
        updateReq.setTitle("Updated Title");
        updateReq.setStatus(TaskStatus.IN_PROGRESS);
        TaskResponse updated = taskService.updateTask(created.getId(), updateReq);

        assertEquals("Updated Title", updated.getTitle());
        assertEquals(TaskStatus.IN_PROGRESS, updated.getStatus());
    }

    @Test
    void shouldDeleteTask() {
        TaskRequest request = new TaskRequest();
        request.setTitle("Delete Me");
        TaskResponse created = taskService.createTask(request);

        taskService.deleteTask(created.getId());

        assertThrows(Exception.class, () -> taskService.getTaskById(created.getId()));
    }

    @Test
    void shouldGetTaskStatistics() {
        var stats = taskService.getTaskStatistics();
        assertNotNull(stats);
        assertTrue(stats.containsKey("TOTAL"));
        assertTrue(stats.get("TOTAL") > 0);
    }
}
