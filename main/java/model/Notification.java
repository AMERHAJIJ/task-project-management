package model;

/**
 * Notification - Interface for sending notifications
 * 
 * This interface defines the contract for notification systems.
 * Can be implemented for email notifications, SMS, push notifications, etc.
 * May be used for deadline reminders and task updates in the future.
 */
public interface Notification {

    /**
     * Sends a notification message
     * 
     * @param message The message content to send
     */
    void send(String message);
}
