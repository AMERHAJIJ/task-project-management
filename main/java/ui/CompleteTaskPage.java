package ui;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.awt.geom.RoundRectangle2D;
import java.util.function.Consumer;

/**
 * CompleteTaskPage - Modern Flat Admin Dashboard UI for Task Completion
 * 
 * This class provides a modern admin-style interface with:
 * - Centered card panel with rounded corners and shadow effect
 * - Task selection dropdown
 * - Info panel that displays task details
 * - Navigation callback support for page switching
 * - Consistent color theme matching the application
 * 
 * Note: This is UI-only, no completion logic included yet
 */
public class CompleteTaskPage extends JPanel {

    // ========== Custom Color Palette ==========
    private static final Color PRIMARY_COLOR = new Color(28, 52, 82); // #1c3452
    private static final Color SECONDARY_COLOR = new Color(191, 210, 216); // #bfd2d8
    private static final Color ACCENT_COLOR = new Color(233, 211, 133); // #e9d385
    private static final Color EXTRA_COLOR_1 = new Color(255, 29, 37); // #ff1d025
    private static final Color EXTRA_COLOR_2 = new Color(125, 170, 42); // #7daa2a

    // Card and info panel backgrounds
    private static final Color CARD_BACKGROUND = new Color(215, 226, 229); // #d7e2e5
    private static final Color INFO_PANEL_BACKGROUND = new Color(240, 245, 247); // Very light

    // ========== UI Components ==========
    private JComboBox<String> taskComboBox;
    private JPanel taskInfoPanel;
    private JButton markCompletedButton;
    private JButton backToDashboardButton;

    // Info panel labels (for updating later)
    private JLabel taskPriorityLabel;
    private JLabel taskDeadlineLabel;
    private JLabel taskEstimatedTimeLabel;
    private JLabel taskStatusLabel;

    // ========== Navigation Callback ==========
    private Consumer<String> navigationCallback;

    /**
     * Constructor - Initializes and configures the complete task page UI
     */
    public CompleteTaskPage() {
        initializeComponents();
        setupLayout();
        applyTheme();
        setupNavigation();
    }

    /**
     * Set the navigation callback for page switching
     * 
     * @param callback Consumer that accepts page name (e.g., "dashboard")
     */
    public void setNavigationCallback(Consumer<String> callback) {
        this.navigationCallback = callback;
    }

    /**
     * Initialize all UI components with modern flat style
     */
    private void initializeComponents() {
        // Task ComboBox - modern flat style
        String[] taskPlaceholder = { "Select a task..." };
        taskComboBox = new JComboBox<>(taskPlaceholder);
        taskComboBox.setFont(new Font("Arial", Font.PLAIN, 14));
        taskComboBox.setPreferredSize(new Dimension(420, 35));
        taskComboBox.setBackground(Color.WHITE);

        // Create task info panel
        taskInfoPanel = createTaskInfoPanel();

        // Mark as Completed button - modern flat style with primary color
        markCompletedButton = new JButton("Mark as Completed");
        markCompletedButton.setFont(new Font("Arial", Font.BOLD, 15));
        markCompletedButton.setBackground(PRIMARY_COLOR);
        markCompletedButton.setForeground(Color.WHITE);
        markCompletedButton.setFocusPainted(false);
        markCompletedButton.setBorderPainted(false);
        markCompletedButton.setPreferredSize(new Dimension(200, 42));
        markCompletedButton.setCursor(new Cursor(Cursor.HAND_CURSOR));

        // Back to Dashboard button - modern flat style with accent color
        backToDashboardButton = new JButton("Back to Dashboard");
        backToDashboardButton.setFont(new Font("Arial", Font.PLAIN, 14));
        backToDashboardButton.setBackground(ACCENT_COLOR);
        backToDashboardButton.setForeground(PRIMARY_COLOR);
        backToDashboardButton.setFocusPainted(false);
        backToDashboardButton.setBorderPainted(false);
        backToDashboardButton.setPreferredSize(new Dimension(200, 42));
        backToDashboardButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    /**
     * Create the Task Info Panel with placeholder data
     * 
     * @return Styled info panel for task details
     */
    private JPanel createTaskInfoPanel() {
        JPanel infoPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                // Draw rounded rectangle background
                g2.setColor(getBackground());
                g2.fill(new RoundRectangle2D.Float(0, 0, getWidth(), getHeight(), 15, 15));

                // Draw subtle border
                g2.setColor(new Color(200, 200, 200));
                g2.setStroke(new BasicStroke(1));
                g2.draw(new RoundRectangle2D.Float(0, 0, getWidth() - 1, getHeight() - 1, 15, 15));

                g2.dispose();
            }
        };

        infoPanel.setLayout(new BoxLayout(infoPanel, BoxLayout.Y_AXIS));
        infoPanel.setBackground(INFO_PANEL_BACKGROUND);
        infoPanel.setBorder(new EmptyBorder(12, 15, 12, 15));
        infoPanel.setOpaque(false);
        infoPanel.setPreferredSize(new Dimension(420, 105));
        infoPanel.setMaximumSize(new Dimension(420, 105));

        // Title
        JLabel titleLabel = new JLabel("Task Information");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 12));
        titleLabel.setForeground(PRIMARY_COLOR);
        titleLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        infoPanel.add(titleLabel);
        infoPanel.add(Box.createRigidArea(new Dimension(0, 8)));

        // Info labels
        taskPriorityLabel = createInfoLabel("Priority: ---");
        taskDeadlineLabel = createInfoLabel("Deadline: ---");
        taskEstimatedTimeLabel = createInfoLabel("Estimated Time: ---");
        taskStatusLabel = createInfoLabel("Status: ---");

        infoPanel.add(taskPriorityLabel);
        infoPanel.add(Box.createRigidArea(new Dimension(0, 4)));
        infoPanel.add(taskDeadlineLabel);
        infoPanel.add(Box.createRigidArea(new Dimension(0, 4)));
        infoPanel.add(taskEstimatedTimeLabel);
        infoPanel.add(Box.createRigidArea(new Dimension(0, 4)));
        infoPanel.add(taskStatusLabel);

        return infoPanel;
    }

    /**
     * Create a styled info label
     * 
     * @param text The label text
     * @return Styled JLabel
     */
    private JLabel createInfoLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("Arial", Font.PLAIN, 12));
        label.setForeground(new Color(60, 60, 60));
        label.setAlignmentX(Component.LEFT_ALIGNMENT);
        return label;
    }

    /**
     * Setup the layout with centered card panel
     */
    private void setupLayout() {
        // ========== Outer Container (Page Background) ==========
        setLayout(new GridBagLayout());
        setBackground(SECONDARY_COLOR);
        setBorder(new EmptyBorder(40, 40, 40, 40));

        // ========== Create the Card Panel ==========
        JPanel cardPanel = createCardPanel();

        // Center the card panel
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.CENTER;

        add(cardPanel, gbc);
    }

    /**
     * Create the main card panel with rounded corners and shadow effect
     * 
     * @return Styled card panel
     */
    private JPanel createCardPanel() {
        // Custom panel with rounded corners
        JPanel card = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                // Draw shadow effect (multiple layers for depth)
                for (int i = 8; i > 0; i--) {
                    g2.setColor(new Color(0, 0, 0, 5));
                    g2.fill(new RoundRectangle2D.Float(i, i, getWidth() - i * 2, getHeight() - i * 2, 20, 20));
                }

                // Draw card background
                g2.setColor(getBackground());
                g2.fill(new RoundRectangle2D.Float(0, 0, getWidth(), getHeight(), 20, 20));

                g2.dispose();
            }
        };

        card.setLayout(new BorderLayout(0, 20));
        card.setBackground(CARD_BACKGROUND);
        card.setBorder(new EmptyBorder(35, 40, 35, 40));
        card.setPreferredSize(new Dimension(540, 450));
        card.setOpaque(false); // Make transparent so custom painting shows

        // ========== Card Title Section ==========
        JLabel titleLabel = new JLabel("Complete Task");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 28));
        titleLabel.setForeground(PRIMARY_COLOR);
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);

        card.add(titleLabel, BorderLayout.NORTH);

        // ========== Card Form Section ==========
        JPanel formPanel = createFormPanel();
        card.add(formPanel, BorderLayout.CENTER);

        // ========== Card Buttons Section ==========
        JPanel buttonsPanel = createButtonsPanel();
        card.add(buttonsPanel, BorderLayout.SOUTH);

        return card;
    }

    /**
     * Create the form panel with task selection and info panel
     * 
     * @return Form panel with fields
     */
    private JPanel createFormPanel() {
        JPanel formPanel = new JPanel();
        formPanel.setLayout(new BoxLayout(formPanel, BoxLayout.Y_AXIS));
        formPanel.setOpaque(false);

        // ========== Task Selection Section ==========
        JLabel taskLabel = new JLabel("Select Task:");
        taskLabel.setFont(new Font("Arial", Font.BOLD, 13));
        taskLabel.setForeground(PRIMARY_COLOR);
        taskLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        taskComboBox.setAlignmentX(Component.LEFT_ALIGNMENT);
        taskInfoPanel.setAlignmentX(Component.LEFT_ALIGNMENT);

        formPanel.add(taskLabel);
        formPanel.add(Box.createRigidArea(new Dimension(0, 6)));
        formPanel.add(taskComboBox);
        formPanel.add(Box.createRigidArea(new Dimension(0, 12)));
        formPanel.add(taskInfoPanel);

        return formPanel;
    }

    /**
     * Create the buttons panel
     * 
     * @return Panel with action buttons
     */
    private JPanel createButtonsPanel() {
        JPanel buttonsPanel = new JPanel();
        buttonsPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 15, 0));
        buttonsPanel.setOpaque(false);

        buttonsPanel.add(markCompletedButton);
        buttonsPanel.add(backToDashboardButton);

        return buttonsPanel;
    }

    /**
     * Apply the custom theme colors and effects
     */
    private void applyTheme() {
        // Add hover effects for buttons
        addButtonHoverEffects();
    }

    /**
     * Add hover effects to buttons for better UX
     */
    private void addButtonHoverEffects() {
        // Mark as Completed button hover effect
        markCompletedButton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                markCompletedButton.setBackground(PRIMARY_COLOR.brighter());
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                markCompletedButton.setBackground(PRIMARY_COLOR);
            }
        });

        // Back to Dashboard button hover effect
        backToDashboardButton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                backToDashboardButton.setBackground(ACCENT_COLOR.brighter());
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                backToDashboardButton.setBackground(ACCENT_COLOR);
            }
        });
    }

    /**
     * Setup navigation logic for buttons
     */
    private void setupNavigation() {
        // Back to Dashboard button action
        backToDashboardButton.addActionListener(e -> {
            if (navigationCallback != null) {
                navigationCallback.accept("dashboard");
            }
        });

        // Mark as Completed button action is handled by IntegrationHelper
    }

    // ========== Getter Methods (for future use) ==========

    public JComboBox<String> getTaskComboBox() {
        return taskComboBox;
    }

    public JButton getMarkCompletedButton() {
        return markCompletedButton;
    }

    public JButton getBackToDashboardButton() {
        return backToDashboardButton;
    }

    // Method to update task info panel (for future use)
    public void updateTaskInfo(String priority, String deadline, String estimatedTime, String status) {
        taskPriorityLabel.setText("Priority: " + priority);
        taskDeadlineLabel.setText("Deadline: " + deadline);
        taskEstimatedTimeLabel.setText("Estimated Time: " + estimatedTime);
        taskStatusLabel.setText("Status: " + status);
    }

    /**
     * Refresh data from database
     */
    public void refreshData() {
        IntegrationHelper.refreshCompleteTaskDropdown(this);
    }

    // ========== Demo Main Method (for testing) ==========

    /**
     * Main method to demonstrate the CompleteTaskPage UI
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Task Manager - Complete Task");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(800, 650);
            frame.setLocationRelativeTo(null);

            CompleteTaskPage page = new CompleteTaskPage();

            // Test navigation callback
            page.setNavigationCallback(destination -> {
                System.out.println("Navigate to: " + destination);
            });

            frame.add(page);
            frame.setVisible(true);
        });
    }
}
