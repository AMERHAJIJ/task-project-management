package ui;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.geom.RoundRectangle2D;
import java.util.function.Consumer;

/**
 * MainDashboard - A modern dashboard UI panel for Task Manager application
 * 
 * This class provides a visually appealing dashboard with:
 * - Custom color palette matching LoginPage and RegisterPage
 * - 6 styled navigation cards arranged in a 2x3 grid
 * - Rounded corners and hover effects
 * - Modern card-based design
 * - Navigation callback support for page switching
 */
public class MainDashboard extends JPanel {

    // ========== Custom Color Palette ==========
    private static final Color PRIMARY_COLOR = new Color(28, 52, 82); // #1c3452
    private static final Color SECONDARY_COLOR = new Color(191, 210, 216); // #bfd2d8
    private static final Color ACCENT_COLOR = new Color(233, 211, 133); // #e9d385
    private static final Color EXTRA_COLOR_1 = new Color(255, 29, 37); // #ff1d025
    private static final Color EXTRA_COLOR_2 = new Color(125, 170, 42); // #7daa2a

    // Card color variations for visual interest
    private static final Color CARD_COLOR_1 = ACCENT_COLOR;
    private static final Color CARD_COLOR_2 = new Color(210, 225, 230); // Lighter variation
    private static final Color CARD_COLOR_3 = new Color(245, 235, 190); // Light accent variation

    // ========== UI Components ==========
    private JPanel createTaskCard;
    private JPanel createProjectCard;
    private JPanel assignTaskCard;
    private JPanel completeTaskCard;
    private JPanel upcomingTasksCard;
    private JPanel logoutCard;

    // ========== Navigation Callback ==========
    private Consumer<String> navigationCallback;

    /**
     * Constructor - Initializes and configures the dashboard UI
     */
    public MainDashboard() {
        initializeComponents();
        setupLayout();
        applyTheme();
        setupNavigation();
    }

    /**
     * Set the navigation callback for page switching
     * 
     * @param callback Consumer that accepts page name (e.g., "createTask")
     */
    public void setNavigationCallback(Consumer<String> callback) {
        this.navigationCallback = callback;
    }

    /**
     * Initialize all UI components including navigation cards
     */
    private void initializeComponents() {
        // Create all navigation cards
        createTaskCard = createNavigationCard("Create Task", "➕", CARD_COLOR_1);
        createProjectCard = createNavigationCard("Create Project", "📁", CARD_COLOR_2);
        assignTaskCard = createNavigationCard("Assign Task to Project", "🔗", CARD_COLOR_3);
        completeTaskCard = createNavigationCard("Complete Task", "✓", CARD_COLOR_1);
        upcomingTasksCard = createNavigationCard("Upcoming Tasks", "📅", CARD_COLOR_2);
        logoutCard = createNavigationCard("Logout", "🚪", new Color(255, 200, 200)); // Light red
    }

    /**
     * Create a styled navigation card with title, icon, and hover effects
     * 
     * @param title           The title text for the card
     * @param icon            The icon/emoji to display
     * @param backgroundColor The background color for the card
     * @return A styled JPanel representing the navigation card
     */
    private JPanel createNavigationCard(String title, String icon, Color backgroundColor) {
        // Create a custom rounded panel
        JPanel card = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                // Draw rounded rectangle background
                g2.setColor(getBackground());
                g2.fill(new RoundRectangle2D.Float(0, 0, getWidth(), getHeight(), 20, 20));

                // Draw subtle border
                g2.setColor(PRIMARY_COLOR.brighter());
                g2.setStroke(new BasicStroke(2));
                g2.draw(new RoundRectangle2D.Float(1, 1, getWidth() - 2, getHeight() - 2, 20, 20));

                g2.dispose();
            }
        };

        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(backgroundColor);
        card.setBorder(new EmptyBorder(20, 15, 20, 15));
        card.setCursor(new Cursor(Cursor.HAND_CURSOR));
        card.setOpaque(false); // Make transparent so custom painting shows

        // Icon label
        JLabel iconLabel = new JLabel(icon);
        iconLabel.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 36));
        iconLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Title label
        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 16));
        titleLabel.setForeground(PRIMARY_COLOR);
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Add vertical spacing
        card.add(Box.createVerticalGlue());
        card.add(iconLabel);
        card.add(Box.createRigidArea(new Dimension(0, 10)));
        card.add(titleLabel);
        card.add(Box.createVerticalGlue());

        // Add hover effect
        addCardHoverEffect(card, backgroundColor);

        return card;
    }

    /**
     * Add hover effect to a navigation card
     * Brightens the card when mouse enters, restores on exit
     * 
     * @param card          The card panel to add hover effect to
     * @param originalColor The original background color
     */
    private void addCardHoverEffect(JPanel card, Color originalColor) {
        card.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                card.setBackground(originalColor.brighter());
                card.repaint();
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                card.setBackground(originalColor);
                card.repaint();
            }
        });
    }

    /**
     * Setup the layout with title and navigation cards grid
     */
    private void setupLayout() {
        setLayout(new BorderLayout(0, 20));
        setBackground(SECONDARY_COLOR);
        setBorder(new EmptyBorder(30, 40, 30, 40));

        // ========== Title Section ==========
        JPanel titlePanel = new JPanel();
        titlePanel.setBackground(SECONDARY_COLOR);
        titlePanel.setLayout(new BoxLayout(titlePanel, BoxLayout.Y_AXIS));

        JLabel titleLabel = new JLabel("Task Manager Dashboard");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 32));
        titleLabel.setForeground(PRIMARY_COLOR);
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        titlePanel.add(titleLabel);
        add(titlePanel, BorderLayout.NORTH);

        // ========== Navigation Cards Grid Section ==========
        JPanel cardsPanel = new JPanel();
        cardsPanel.setLayout(new GridLayout(3, 2, 20, 20)); // 3 rows, 2 columns, 20px gaps
        cardsPanel.setBackground(SECONDARY_COLOR);

        // Add all navigation cards to the grid
        cardsPanel.add(createTaskCard);
        cardsPanel.add(createProjectCard);
        cardsPanel.add(assignTaskCard);
        cardsPanel.add(completeTaskCard);
        cardsPanel.add(upcomingTasksCard);
        cardsPanel.add(logoutCard);

        add(cardsPanel, BorderLayout.CENTER);
    }

    /**
     * Apply the custom theme colors to the panel
     */
    private void applyTheme() {
        // Background already set in setupLayout
        // Additional theme customizations can be added here
    }

    /**
     * Setup navigation logic for dashboard cards
     */
    private void setupNavigation() {
        // Create Task card click
        createTaskCard.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                if (navigationCallback != null) {
                    navigationCallback.accept("createTask");
                }
            }
        });

        // Create Project card click
        createProjectCard.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                if (navigationCallback != null) {
                    navigationCallback.accept("createProject");
                }
            }
        });

        // Assign Task card click
        assignTaskCard.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                if (navigationCallback != null) {
                    navigationCallback.accept("assignTask");
                }
            }
        });

        // Complete Task card click
        completeTaskCard.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                if (navigationCallback != null) {
                    navigationCallback.accept("completeTask");
                }
            }
        });

        // Upcoming Tasks card click
        upcomingTasksCard.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                if (navigationCallback != null) {
                    navigationCallback.accept("upcomingTasks");
                }
            }
        });

        // Logout card click
        logoutCard.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                if (navigationCallback != null) {
                    navigationCallback.accept("login");
                }
            }
        });
    }

    // ========== Getter Methods (for future navigation logic) ==========

    /**
     * Get the Create Task card
     * 
     * @return JPanel for Create Task card
     */
    public JPanel getCreateTaskCard() {
        return createTaskCard;
    }

    /**
     * Get the Create Project card
     * 
     * @return JPanel for Create Project card
     */
    public JPanel getCreateProjectCard() {
        return createProjectCard;
    }

    /**
     * Get the Assign Task card
     * 
     * @return JPanel for Assign Task card
     */
    public JPanel getAssignTaskCard() {
        return assignTaskCard;
    }

    /**
     * Get the Complete Task card
     * 
     * @return JPanel for Complete Task card
     */
    public JPanel getCompleteTaskCard() {
        return completeTaskCard;
    }

    /**
     * Get the Upcoming Tasks card
     * 
     * @return JPanel for Upcoming Tasks card
     */
    public JPanel getUpcomingTasksCard() {
        return upcomingTasksCard;
    }

    /**
     * Get the Logout card
     * 
     * @return JPanel for Logout card
     */
    public JPanel getLogoutCard() {
        return logoutCard;
    }

    // ========== Demo Main Method (for testing) ==========

    /**
     * Main method to demonstrate the MainDashboard UI
     * Creates a JFrame and displays the dashboard panel
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Task Manager - Dashboard");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(700, 750);
            frame.setLocationRelativeTo(null); // Center on screen

            // Add the MainDashboard panel
            frame.add(new MainDashboard());

            frame.setVisible(true);
        });
    }
}
