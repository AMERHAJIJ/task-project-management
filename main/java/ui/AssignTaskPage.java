package ui;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.awt.geom.RoundRectangle2D;
import java.util.function.Consumer;

/**
 * AssignTaskPage - Modern Flat Admin Dashboard UI for Task Assignment
 * 
 * This class provides a modern admin-style interface with:
 * - Centered card panel with rounded corners and shadow effect
 * - Task and Project selection dropdowns
 * - Info panels that display details for selected items
 * - Navigation callback support for page switching
 * - Consistent color theme matching the application
 * 
 * Note: This is UI-only, no assignment logic included yet
 */
public class AssignTaskPage extends JPanel {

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
    private JComboBox<String> projectComboBox;
    private JPanel taskInfoPanel;
    private JPanel projectInfoPanel;
    private JButton assignButton;
    private JButton backToDashboardButton;

    // Info panel labels (for updating later)
    private JLabel taskPriorityLabel;
    private JLabel taskDeadlineLabel;
    private JLabel taskEstimatedTimeLabel;
    private JLabel projectTasksCountLabel;
    private JLabel projectDescriptionLabel;

    // ========== Navigation Callback ==========
    private Consumer<String> navigationCallback;

    /**
     * Constructor - Initializes and configures the assign task page UI
     */
    public AssignTaskPage() {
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
        taskComboBox.setPreferredSize(new Dimension(450, 35));
        taskComboBox.setBackground(Color.WHITE);

        // Project ComboBox - modern flat style
        String[] projectPlaceholder = { "Select a project..." };
        projectComboBox = new JComboBox<>(projectPlaceholder);
        projectComboBox.setFont(new Font("Arial", Font.PLAIN, 14));
        projectComboBox.setPreferredSize(new Dimension(450, 35));
        projectComboBox.setBackground(Color.WHITE);

        // Create info panels
        taskInfoPanel = createTaskInfoPanel();
        projectInfoPanel = createProjectInfoPanel();

        // Assign button - modern flat style with primary color
        assignButton = new JButton("Assign");
        assignButton.setFont(new Font("Arial", Font.BOLD, 15));
        assignButton.setBackground(PRIMARY_COLOR);
        assignButton.setForeground(Color.WHITE);
        assignButton.setFocusPainted(false);
        assignButton.setBorderPainted(false);
        assignButton.setPreferredSize(new Dimension(200, 42));
        assignButton.setCursor(new Cursor(Cursor.HAND_CURSOR));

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
        infoPanel.setPreferredSize(new Dimension(450, 90));
        infoPanel.setMaximumSize(new Dimension(450, 90));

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

        infoPanel.add(taskPriorityLabel);
        infoPanel.add(Box.createRigidArea(new Dimension(0, 4)));
        infoPanel.add(taskDeadlineLabel);
        infoPanel.add(Box.createRigidArea(new Dimension(0, 4)));
        infoPanel.add(taskEstimatedTimeLabel);

        return infoPanel;
    }

    /**
     * Create the Project Info Panel with placeholder data
     * 
     * @return Styled info panel for project details
     */
    private JPanel createProjectInfoPanel() {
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
        infoPanel.setPreferredSize(new Dimension(450, 75));
        infoPanel.setMaximumSize(new Dimension(450, 75));

        // Title
        JLabel titleLabel = new JLabel("Project Information");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 12));
        titleLabel.setForeground(PRIMARY_COLOR);
        titleLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        infoPanel.add(titleLabel);
        infoPanel.add(Box.createRigidArea(new Dimension(0, 8)));

        // Info labels
        projectTasksCountLabel = createInfoLabel("Tasks Count: ---");
        projectDescriptionLabel = createInfoLabel("Description: ---");

        infoPanel.add(projectTasksCountLabel);
        infoPanel.add(Box.createRigidArea(new Dimension(0, 4)));
        infoPanel.add(projectDescriptionLabel);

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
        card.setPreferredSize(new Dimension(570, 580));
        card.setOpaque(false); // Make transparent so custom painting shows

        // ========== Card Title Section ==========
        JLabel titleLabel = new JLabel("Assign Task to Project");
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
     * Create the form panel with selection dropdowns and info panels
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
        formPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        formPanel.add(taskInfoPanel);
        formPanel.add(Box.createRigidArea(new Dimension(0, 20)));

        // ========== Project Selection Section ==========
        JLabel projectLabel = new JLabel("Select Project:");
        projectLabel.setFont(new Font("Arial", Font.BOLD, 13));
        projectLabel.setForeground(PRIMARY_COLOR);
        projectLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        projectComboBox.setAlignmentX(Component.LEFT_ALIGNMENT);
        projectInfoPanel.setAlignmentX(Component.LEFT_ALIGNMENT);

        formPanel.add(projectLabel);
        formPanel.add(Box.createRigidArea(new Dimension(0, 6)));
        formPanel.add(projectComboBox);
        formPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        formPanel.add(projectInfoPanel);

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

        buttonsPanel.add(assignButton);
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
        // Assign button hover effect
        assignButton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                assignButton.setBackground(PRIMARY_COLOR.brighter());
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                assignButton.setBackground(PRIMARY_COLOR);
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

        // Assign button action is handled by IntegrationHelper
    }

    // ========== Getter Methods (for future use) ==========

    public JComboBox<String> getTaskComboBox() {
        return taskComboBox;
    }

    public JComboBox<String> getProjectComboBox() {
        return projectComboBox;
    }

    public JButton getAssignButton() {
        return assignButton;
    }

    public JButton getBackToDashboardButton() {
        return backToDashboardButton;
    }

    // Methods to update info panels (for future use)
    public void updateTaskInfo(String priority, String deadline, String estimatedTime) {
        taskPriorityLabel.setText("Priority: " + priority);
        taskDeadlineLabel.setText("Deadline: " + deadline);
        taskEstimatedTimeLabel.setText("Estimated Time: " + estimatedTime);
    }

    public void updateProjectInfo(String tasksCount, String description) {
        projectTasksCountLabel.setText("Tasks Count: " + tasksCount);
        projectDescriptionLabel.setText("Description: " + description);
    }

    /**
     * Refresh data from database
     */
    public void refreshData() {
        IntegrationHelper.refreshAssignTaskDropdowns(this);
    }

    // ========== Demo Main Method (for testing) ==========

    /**
     * Main method to demonstrate the AssignTaskPage UI
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Task Manager - Assign Task");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(800, 750);
            frame.setLocationRelativeTo(null);

            AssignTaskPage page = new AssignTaskPage();

            // Test navigation callback
            page.setNavigationCallback(destination -> {
                System.out.println("Navigate to: " + destination);
            });

            frame.add(page);
            frame.setVisible(true);
        });
    }
}
