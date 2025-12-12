package model;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

/**
 * Deadline - Helper class for managing and checking deadlines
 * 
 * This class provides utility methods for working with task deadlines,
 * including checking if a deadline is upcoming within a specified range.
 */
public class Deadline {

    // ========== Fields ==========

    /**
     * The deadline date
     */
    private LocalDate date;

    // ========== Constructors ==========

    /**
     * Default constructor
     */
    public Deadline() {
    }

    /**
     * Constructor with deadline date
     * 
     * @param date The deadline date
     */
    public Deadline(LocalDate date) {
        this.date = date;
    }

    // ========== Getters and Setters ==========

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    // ========== Business Methods ==========

    /**
     * Checks if the deadline is upcoming within the specified number of days
     * 
     * @param days The number of days to check ahead
     * @return true if the deadline is within the specified range, false otherwise
     */
    public boolean isUpcoming(int days) {
        if (date == null) {
            return false;
        }

        LocalDate today = LocalDate.now();
        LocalDate futureDate = today.plusDays(days);

        // Check if deadline is between today and futureDate (inclusive)
        return !date.isBefore(today) && !date.isAfter(futureDate);
    }

    /**
     * Gets the number of days until the deadline
     * 
     * @return The number of days (negative if past due)
     */
    public long getDaysUntil() {
        if (date == null) {
            return 0;
        }
        return ChronoUnit.DAYS.between(LocalDate.now(), date);
    }

    /**
     * Checks if the deadline has passed
     * 
     * @return true if the deadline is in the past
     */
    public boolean isPastDue() {
        if (date == null) {
            return false;
        }
        return date.isBefore(LocalDate.now());
    }

    /**
     * Returns a string representation of the deadline
     * 
     * @return The deadline date as a string
     */
    @Override
    public String toString() {
        return date != null ? date.toString() : "No deadline";
    }
}
