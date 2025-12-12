package ui;

import javax.swing.*;
import java.awt.*;

/**
 * LoginPage - A modern login UI panel for Task Manager application
 * 
 * This class provides a visually appealing login interface with:
 * - Custom color palette
 * - Centered layout with proper spacing
 * - Username and password input fields
 * - Styled login and create account buttons
 * 
 * Note: This is UI-only, no authentication logic included
 */
public class LoginPage extends JPanel {

    // ========== Custom Color Palyou ette ==========
    private static final Color PRIMARY_COLOR = new Color(28, 52, 82); // #1c3452
    private static final Color SECONDARY_COLOR = new Color(191, 210, 216); // #bfd2d8
    private static final Color ACCENT_COLOR = new Color(233, 211, 133); // #e9d385
    private static final Color EXTRA_COLOR_1 = new Color(255, 29, 37); // #ff1d025 (corrected from #ff1d025)
    private static final Color EXTRA_COLOR_2 = new Color(125, 170, 42); // #7daa2a

    // ========== UI Components ==========
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JButton loginButton;
    private JButton createAccountButton;

    /**
     * Constructor - Initializes and configures the login page UI
     */
    public LoginPage() {
        initializeComponents();
        setupLayout();
        applyTheme();
    }

    /**
     * Initialize all UI components
     */
    private void initializeComponents() {
        // Title label
        JLabel titleLabel = new JLabel("Task Manager Login");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 28));
        titleLabel.setForeground(PRIMARY_COLOR);
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Username field with label
        JLabel usernameLabel = new JLabel("Username:");
        usernameLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        usernameLabel.setForeground(PRIMARY_COLOR);
        usernameLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        usernameField = new JTextField(20);
        usernameField.setMaximumSize(new Dimension(300, 35));
        usernameField.setFont(new Font("Arial", Font.PLAIN, 14));
        usernameField.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Password field with label
        JLabel passwordLabel = new JLabel("Password:");
        passwordLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        passwordLabel.setForeground(PRIMARY_COLOR);
        passwordLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        passwordField = new JPasswordField(20);
        passwordField.setMaximumSize(new Dimension(300, 35));
        passwordField.setFont(new Font("Arial", Font.PLAIN, 14));
        passwordField.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Login button - styled with primary color
        loginButton = new JButton("Login");
        loginButton.setFont(new Font("Arial", Font.BOLD, 16));
        loginButton.setBackground(PRIMARY_COLOR);
        loginButton.setForeground(Color.WHITE);
        loginButton.setFocusPainted(false);
        loginButton.setBorderPainted(false);
        loginButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        loginButton.setMaximumSize(new Dimension(300, 40));
        loginButton.setCursor(new Cursor(Cursor.HAND_CURSOR));

        // Create Account button - styled with accent color
        createAccountButton = new JButton("Create Account");
        createAccountButton.setFont(new Font("Arial", Font.PLAIN, 14));
        createAccountButton.setBackground(ACCENT_COLOR);
        createAccountButton.setForeground(PRIMARY_COLOR);
        createAccountButton.setFocusPainted(false);
        createAccountButton.setBorderPainted(false);
        createAccountButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        createAccountButton.setMaximumSize(new Dimension(300, 35));
        createAccountButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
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
        JLabel titleLabel = new JLabel("Task Manager Login");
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

        // ========== Password Section ==========
        JLabel passwordLabel = new JLabel("Password:");
        passwordLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        passwordLabel.setForeground(PRIMARY_COLOR);
        passwordLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        add(passwordLabel);
        add(Box.createRigidArea(new Dimension(0, 8))); // Small spacing
        add(passwordField);
        add(Box.createRigidArea(new Dimension(0, 30))); // Spacing before buttons

        // ========== Login Button ==========
        add(loginButton);
        add(Box.createRigidArea(new Dimension(0, 15))); // Spacing between buttons

        // ========== Create Account Button ==========
        add(createAccountButton);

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
        // Login button hover effect
        loginButton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                loginButton.setBackground(PRIMARY_COLOR.brighter());
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                loginButton.setBackground(PRIMARY_COLOR);
            }
        });

        // Create Account button hover effect
        createAccountButton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                createAccountButton.setBackground(ACCENT_COLOR.brighter());
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                createAccountButton.setBackground(ACCENT_COLOR);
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
     * Get the password field component
     * 
     * @return JPasswordField for password input
     */
    public JPasswordField getPasswordField() {
        return passwordField;
    }

    /**
     * Get the login button component
     * 
     * @return JButton for login action
     */
    public JButton getLoginButton() {
        return loginButton;
    }

    /**
     * Get the create account button component
     * 
     * @return JButton for create account action
     */
    public JButton getCreateAccountButton() {
        return createAccountButton;
    }

    // ========== Demo Main Method (for testing) ==========

    /**
     * Main method to demonstrate the LoginPage UI
     * Creates a JFrame and displays the login panel
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Task Manager - Login");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(500, 600);
            frame.setLocationRelativeTo(null); // Center on screen

            // Add the LoginPage panel
            frame.add(new LoginPage());

            frame.setVisible(true);
        });
    }
}
