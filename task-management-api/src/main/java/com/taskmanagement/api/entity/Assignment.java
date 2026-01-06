package com.taskmanagement.api.entity;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import javax.persistence.*;
import javax.validation.constraints.Size;
import java.time.LocalDateTime;

/**
 * Assignment entity representing the relationship between users and tasks
 * 
 * @author Kayanja2023
 * @version 1.0
 * @since 2026-01-06
 */
@Entity
@Table(name = "assignments", 
    uniqueConstraints = {
        @UniqueConstraint(columnNames = {"task_id", "user_id"})
    },
    indexes = {
        @Index(name = "idx_assignment_task", columnList = "task_id"),
        @Index(name = "idx_assignment_user", columnList = "user_id"),
        @Index(name = "idx_assignment_assigned_at", columnList = "assigned_at")
    }
)
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Assignment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "task_id", nullable = false)
    private Task task;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(name = "assigned_at", nullable = false, updatable = false)
    private LocalDateTime assignedAt;

    @Column(name = "completed_at")
    private LocalDateTime completedAt;

    @Size(max = 1000, message = "Notes must not exceed 1000 characters")
    @Column(length = 1000)
    private String notes;

    @PrePersist
    protected void onCreate() {
        assignedAt = LocalDateTime.now();
    }

    /**
     * Mark the assignment as completed
     */
    public void markAsCompleted() {
        this.completedAt = LocalDateTime.now();
    }

    /**
     * Check if the assignment is completed
     * @return true if completed, false otherwise
     */
    public boolean isCompleted() {
        return completedAt != null;
    }

    /**
     * Reset the completion status
     */
    public void resetCompletion() {
        this.completedAt = null;
    }
}