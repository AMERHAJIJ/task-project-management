package model;

import java.time.LocalDate;

/**
 * TimedTask - Represents a task with estimated hours
 * 
 * This class extends Task to add time estimation functionality,
 * allowing tasks to track how many hours they are expected to take.
 */
public class TimedTask extends Task {

    // ========== Fields ==========

    /**
     * The estimated number of hours required to complete this task
     */
    private int estimatedHours;

    // ========== Constructors ==========

    /**
     * Default constructor
     */
    public TimedTask() {
        super();
        this.estimatedHours = 0;
    }

    /**
     * Constructor with task information and estimated hours
     * 
     * @param title          The task title
     * @param description    The task description
     * @param priority       The priority level ("Low", "Medium", "High")
     * @param deadline       The deadline date
     * @param estimatedHours The estimated hours to complete
     */
    public TimedTask(String title, String description, String priority, LocalDate deadline, int estimatedHours) {
        super(title, description, priority, deadline);
        this.estimatedHours = estimatedHours;
    }

    // ========== Getters and Setters ==========

    public int getEstimatedHours() {
        return estimatedHours;
    }

    public void setEstimatedHours(int estimatedHours) {
        this.estimatedHours = estimatedHours;
    }

    // ========== Overridden Methods ==========

    /**
     * Returns a string representation of the timed task
     * Includes the task title and estimated hours
     * 
     * @return The task title with estimated time
     */
    @Override
    public String toString() {
        return super.toString() + " (" + estimatedHours + "h)";
    }
}
