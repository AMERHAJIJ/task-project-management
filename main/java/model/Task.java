package model;

import java.time.LocalDate;

/**
 * Task - Represents a basic task in the Task Management System
 * 
 * This class encapsulates all information related to a task including
 * its title, description, priority level, deadline, completion status,
 * and optional project assignment.
 */
public class Task {

    // ========== Fields ==========

    /**
     * The unique database ID for this task
     */
    private int id;

    /**
     * The title/name of the task
     */
    private String title;

    /**
     * Detailed description of what the task involves
     */
    private String description;

    /**
     * Priority level of the task: "Low", "Medium", or "High"
     */
    private String priority;

    /**
     * The deadline by which the task should be completed
     */
    private LocalDate deadline;

    /**
     * Indicates whether the task has been completed
     */
    private boolean completed;

    /**
     * The project this task is assigned to (optional, can be null)
     */
    private Project project;

    // ========== Constructors ==========

    /**
     * Default constructor
     */
    public Task() {
        this.completed = false;
    }

    /**
     * Constructor with basic task information
     * 
     * @param title       The task title
     * @param description The task description
     * @param priority    The priority level ("Low", "Medium", "High")
     * @param deadline    The deadline date
     */
    public Task(String title, String description, String priority, LocalDate deadline) {
        this.title = title;
        this.description = description;
        this.priority = priority;
        this.deadline = deadline;
        this.completed = false;
        this.project = null;
    }

    // ========== Getters and Setters ==========

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getPriority() {
        return priority;
    }

    public void setPriority(String priority) {
        this.priority = priority;
    }

    public LocalDate getDeadline() {
        return deadline;
    }

    public void setDeadline(LocalDate deadline) {
        this.deadline = deadline;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void setCompleted(boolean completed) {
        this.completed = completed;
    }

    public Project getProject() {
        return project;
    }

    public void setProject(Project project) {
        this.project = project;
    }

    // ========== Business Methods ==========

    /**
     * Marks this task as completed
     */
    public void markCompleted() {
        this.completed = true;
    }

    /**
     * Returns a string representation of the task
     * 
     * @return The task title
     */
    @Override
    public String toString() {
        return title;
    }
}
