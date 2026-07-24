package com.hackathon.taskmanager.repository;

import com.hackathon.taskmanager.model.Task;
import com.hackathon.taskmanager.model.TaskPriority;
import com.hackathon.taskmanager.model.TaskStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {

    List<Task> findByStatus(TaskStatus status);

    List<Task> findByPriority(TaskPriority priority);

    List<Task> findByAssignedTo(String assignedTo);

    @Query("SELECT t FROM Task t WHERE t.status != 'DONE' AND t.status != 'CANCELLED' ORDER BY t.priority DESC")
    List<Task> findActiveTasks();

    @Query("SELECT t FROM Task t WHERE t.assignedTo = :assignee AND t.status = :status")
    List<Task> findByAssigneeAndStatus(@Param("assignee") String assignee, @Param("status") TaskStatus status);

    @Query("SELECT COUNT(t) FROM Task t WHERE t.status = :status")
    long countByStatus(@Param("status") TaskStatus status);
}
