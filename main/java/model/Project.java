package model;

import java.util.ArrayList;
import java.util.List;

/**
 * Project - Represents a project that can contain multiple tasks
 * 
 * This class manages a collection of tasks that belong to a specific project,
 * allowing for organization and grouping of related work items.
 */
public class Project {

    // ========== Fields ==========

    /**
     * The unique database ID for this project
     */
    private int id;

    /**
     * The name of the project
     */
    private String name;

    /**
     * Detailed description of the project
     */
    private String description;

    /**
     * List of tasks assigned to this project
     */
    private List<Task> tasks;

    // ========== Constructors ==========

    /**
     * Default constructor
     */
    public Project() {
        this.tasks = new ArrayList<>();
    }

    /**
     * Constructor with project information
     * 
     * @param name        The project name
     * @param description The project description
     */
    public Project(String name, String description) {
        this.name = name;
        this.description = description;
        this.tasks = new ArrayList<>();
    }

    // ========== Getters and Setters ==========

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public List<Task> getTasks() {
        return tasks;
    }

    public void setTasks(List<Task> tasks) {
        this.tasks = tasks;
    }

    // ========== Business Methods ==========

    /**
     * Adds a task to this project
     * Also sets the task's project reference to this project
     * 
     * @param task The task to add
     */
    public void addTask(Task task) {
        if (task != null && !tasks.contains(task)) {
            tasks.add(task);
            task.setProject(this);
        }
    }

    /**
     * Gets the number of tasks in this project
     * 
     * @return The count of tasks
     */
    public int getTaskCount() {
        return tasks.size();
    }

    /**
     * Returns a string representation of the project
     * 
     * @return The project name
     */
    @Override
    public String toString() {
        return name;
    }
}
