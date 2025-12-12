package model;

/**
 * User - Represents a user account in the Task Management System
 * 
 * This class stores user credentials and information for login/registration.
 * Note: This is a simple model without encryption or real authentication.
 */
public class User {

    // ========== Fields ==========

    /**
     * The unique database ID for this user
     */
    private int id;

    /**
     * The unique username for this user
     */
    private String username;

    /**
     * The user's email address
     */
    private String email;

    /**
     * The user's password (stored as plain text for simplicity)
     * In a real application, this should be hashed
     */
    private String password;

    // ========== Constructors ==========

    /**
     * Default constructor
     */
    public User() {
    }

    /**
     * Constructor with user information
     * 
     * @param username The username
     * @param email    The email address
     * @param password The password
     */
    public User(String username, String email, String password) {
        this.username = username;
        this.email = email;
        this.password = password;
    }

    // ========== Getters and Setters ==========

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    /**
     * Returns a string representation of the user
     * 
     * @return The username
     */
    @Override
    public String toString() {
        return username;
    }
}
