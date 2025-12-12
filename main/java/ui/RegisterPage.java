package ui;

import javax.swing.*;
import java.awt.*;

/**
 * RegisterPage - A modern registration UI panel for Task Manager application
 * 
 * This class provides a visually appealing registration interface with:
 * - Custom color palette matching LoginPage
 * - Centered layout with proper spacing
 * - Username, email, password, and confirm password input fields
 * - Styled create account and back to login buttons
 * 
 * Note: This is UI-only, no registration logic included
 */
public class RegisterPage extends JPanel {

    // ========== Custom Color Palette ==========
    private static final Color PRIMARY_COLOR = new Color(28, 52, 82); // #1c3452
    private static final Color SECONDARY_COLOR = new Color(191, 210, 216); // #bfd2d8
    private static final Color ACCENT_COLOR = new Color(233, 211, 133); // #e9d385
    private static final Color EXTRA_COLOR_1 = new Color(255, 29, 37); // #ff1d025
    private static final Color EXTRA_COLOR_2 = new Color(125, 170, 42); // #7daa2a

    // ========== UI Components ==========
    private JTextField usernameField;
    private JTextField emailField;
    private JPasswordField passwordField;
    private JPasswordField confirmPasswordField;
    private JButton createAccountButton;
    private JButton backToLoginButton;

    /**
     * Constructor - Initializes and configures the registration page UI
     */
    public RegisterPage() {
        initializeComponents();
        setupLayout();
        applyTheme();
    }

    /**
     * Initialize all UI components
     */
    private void initializeComponents() {
        // Username field
        usernameField = new JTextField(20);
        usernameField.setMaximumSize(new Dimension(300, 35));
        usernameField.setFont(new Font("Arial", Font.PLAIN, 14));
        usernameField.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Email field
        emailField = new JTextField(20);
        emailField.setMaximumSize(new Dimension(300, 35));
        emailField.setFont(new Font("Arial", Font.PLAIN, 14));
        emailField.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Password field
        passwordField = new JPasswordField(20);
        passwordField.setMaximumSize(new Dimension(300, 35));
        passwordField.setFont(new Font("Arial", Font.PLAIN, 14));
        passwordField.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Confirm Password field
        confirmPasswordField = new JPasswordField(20);
        confirmPasswordField.setMaximumSize(new Dimension(300, 35));
        confirmPasswordField.setFont(new Font("Arial", Font.PLAIN, 14));
        confirmPasswordField.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Create Account button - styled with primary color
        createAccountButton = new JButton("Create Account");
        createAccountButton.setFont(new Font("Arial", Font.BOLD, 16));
        createAccountButton.setBackground(PRIMARY_COLOR);
        createAccountButton.setForeground(Color.WHITE);
        createAccountButton.setFocusPainted(false);
        createAccountButton.setBorderPainted(false);
        createAccountButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        createAccountButton.setMaximumSize(new Dimension(300, 40));
        createAccountButton.setCursor(new Cursor(Cursor.HAND_CURSOR));

        // Back to Login button - styled with accent color
        backToLoginButton = new JButton("Back to Login");
        backToLoginButton.setFont(new Font("Arial", Font.PLAIN, 14));
        backToLoginButton.setBackground(ACCENT_COLOR);
        backToLoginButton.setForeground(PRIMARY_COLOR);
        backToLoginButton.setFocusPainted(false);
        backToLoginButton.setBorderPainted(false);
        backToLoginButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        backToLoginButton.setMaximumSize(new Dimension(300, 35));
        backToLoginButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    /**
     * Setup the layout with proper spacing and centering
     */
    private void setupLayout() {
        // Use BoxLayout for vertical stacking with center alignment
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));

        // Add vertical glue to push content to center
        add(Box.createVerticalGlue());

        // ========== Title Section ==========
        JLabel titleLabel = new JLabel("Create Account");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 28));
        titleLabel.setForeground(PRIMARY_COLOR);
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        add(titleLabel);
        add(Box.createRigidArea(new Dimension(0, 40))); // Spacing after title

        // ========== Username Section ==========
        JLabel usernameLabel = new JLabel("Username:");
        usernameLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        usernameLabel.setForeground(PRIMARY_COLOR);
        usernameLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        add(usernameLabel);
        add(Box.createRigidArea(new Dimension(0, 8))); // Small spacing
        add(usernameField);
        add(Box.createRigidArea(new Dimension(0, 20))); // Spacing between fields

        // ========== Email Section ==========
        JLabel emailLabel = new JLabel("Email:");
        emailLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        emailLabel.setForeground(PRIMARY_COLOR);
        emailLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        add(emailLabel);
        add(Box.createRigidArea(new Dimension(0, 8))); // Small spacing
        add(emailField);
        add(Box.createRigidArea(new Dimension(0, 20))); // Spacing between fields

        // ========== Password Section ==========
        JLabel passwordLabel = new JLabel("Password:");
        passwordLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        passwordLabel.setForeground(PRIMARY_COLOR);
        passwordLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        add(passwordLabel);
        add(Box.createRigidArea(new Dimension(0, 8))); // Small spacing
        add(passwordField);
        add(Box.createRigidArea(new Dimension(0, 20))); // Spacing between fields

        // ========== Confirm Password Section ==========
        JLabel confirmPasswordLabel = new JLabel("Confirm Password:");
        confirmPasswordLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        confirmPasswordLabel.setForeground(PRIMARY_COLOR);
        confirmPasswordLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        add(confirmPasswordLabel);
        add(Box.createRigidArea(new Dimension(0, 8))); // Small spacing
        add(confirmPasswordField);
        add(Box.createRigidArea(new Dimension(0, 30))); // Spacing before buttons

        // ========== Create Account Button ==========
        add(createAccountButton);
        add(Box.createRigidArea(new Dimension(0, 15))); // Spacing between buttons

        // ========== Back to Login Button ==========
        add(backToLoginButton);

        // Add vertical glue to push content to center
        add(Box.createVerticalGlue());

        // Add margins around the main panel
        setBorder(BorderFactory.createEmptyBorder(50, 50, 50, 50));
    }

    /**
     * Apply the custom theme colors to the panel
     */
    private void applyTheme() {
        // Set panel background to secondary color
        setBackground(SECONDARY_COLOR);

        // Add hover effects for buttons (optional enhancement)
        addButtonHoverEffects();
    }

    /**
     * Add hover effects to buttons for better UX
     * Changes button appearance when mouse enters/exits
     */
    private void addButtonHoverEffects() {
        // Create Account button hover effect
        createAccountButton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                createAccountButton.setBackground(PRIMARY_COLOR.brighter());
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                createAccountButton.setBackground(PRIMARY_COLOR);
            }
        });

        // Back to Login button hover effect
        backToLoginButton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                backToLoginButton.setBackground(ACCENT_COLOR.brighter());
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                backToLoginButton.setBackground(ACCENT_COLOR);
            }
        });
    }

    // ========== Getter Methods (for future use) ==========

    /**
     * Get the username field component
     * 
     * @return JTextField for username input
     */
    public JTextField getUsernameField() {
        return usernameField;
    }

    /**
     * Get the email field component
     * 
     * @return JTextField for email input
     */
    public JTextField getEmailField() {
        return emailField;
    }

    /**
     * Get the password field component
     * 
     * @return JPasswordField for password input
     */
    public JPasswordField getPasswordField() {
        return passwordField;
    }

    /**
     * Get the confirm password field component
     * 
     * @return JPasswordField for confirm password input
     */
    public JPasswordField getConfirmPasswordField() {
        return confirmPasswordField;
    }

    /**
     * Get the create account button component
     * 
     * @return JButton for create account action
     */
    public JButton getCreateAccountButton() {
        return createAccountButton;
    }

    /**
     * Get the back to login button component
     * 
     * @return JButton for back to login action
     */
    public JButton getBackToLoginButton() {
        return backToLoginButton;
    }

    // ========== Demo Main Method (for testing) ==========

    /**
     * Main method to demonstrate the RegisterPage UI
     * Creates a JFrame and displays the registration panel
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Task Manager - Create Account");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(500, 700);
            frame.setLocationRelativeTo(null); // Center on screen

            // Add the RegisterPage panel
            frame.add(new RegisterPage());

            frame.setVisible(true);
        });
    }
}
