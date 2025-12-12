package ui;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.awt.geom.RoundRectangle2D;
import java.util.function.Consumer;

/**
 * UpcomingTasksPage - Modern Flat Admin Dashboard UI for Viewing Upcoming Tasks
 * 
 * This class provides a modern admin-style interface with:
 * - Centered card panel with rounded corners and shadow effect
 * - Filter dropdown to select time range
 * - Modern JTable displaying upcoming tasks
 * - Navigation callback support for page switching
 * - Consistent color theme matching the application
 * 
 * Note: This is UI-only, no data loading logic included yet
 */
public class UpcomingTasksPage extends JPanel {

    // ========== Custom Color Palette ==========
    private static final Color PRIMARY_COLOR = new Color(28, 52, 82); // #1c3452
    private static final Color SECONDARY_COLOR = new Color(191, 210, 216); // #bfd2d8
    private static final Color ACCENT_COLOR = new Color(233, 211, 133); // #e9d385
    private static final Color EXTRA_COLOR_1 = new Color(255, 29, 37); // #ff1d025
    private static final Color EXTRA_COLOR_2 = new Color(125, 170, 42); // #7daa2a

    // Card and table backgrounds
    private static final Color CARD_BACKGROUND = new Color(215, 226, 229); // #d7e2e5
    private static final Color TABLE_HEADER_BACKGROUND = new Color(170, 190, 200); // Darker secondary

    // ========== UI Components ==========
    private JComboBox<String> filterComboBox;
    private JTable tasksTable;
    private DefaultTableModel tableModel;
    private JButton backToDashboardButton;

    // ========== Navigation Callback ==========
    private Consumer<String> navigationCallback;

    /**
     * Constructor - Initializes and configures the upcoming tasks page UI
     */
    public UpcomingTasksPage() {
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
        // Filter ComboBox - modern flat style
        String[] filterOptions = { "Next 3 days", "Next 7 days", "Next 30 days" };
        filterComboBox = new JComboBox<>(filterOptions);
        filterComboBox.setFont(new Font("Arial", Font.PLAIN, 14));
        filterComboBox.setPreferredSize(new Dimension(150, 32));
        filterComboBox.setBackground(Color.WHITE);

        // Create table with sample data
        createTasksTable();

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
     * Create the tasks table with sample placeholder data
     */
    private void createTasksTable() {
        // Define column names
        String[] columnNames = { "Task Title", "Priority", "Deadline", "Project" };

        // Create sample data (placeholder)
        Object[][] sampleData = {
                { "Complete UI Design", "High", "2025-01-15", "Web App" },
                { "Write Documentation", "Medium", "2025-01-18", "API Project" },
                { "Code Review", "Low", "2025-01-20", "Mobile App" },
                { "Database Migration", "High", "2025-01-22", "Backend" },
                { "Testing Phase", "Medium", "2025-01-25", "Web App" }
        };

        // Create table model (non-editable)
        tableModel = new DefaultTableModel(sampleData, columnNames) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Make table non-editable
            }
        };

        // Create table
        tasksTable = new JTable(tableModel);
        tasksTable.setFont(new Font("Arial", Font.PLAIN, 13));
        tasksTable.setRowHeight(30);
        tasksTable.setBackground(Color.WHITE);
        tasksTable.setSelectionBackground(ACCENT_COLOR);
        tasksTable.setSelectionForeground(PRIMARY_COLOR);
        tasksTable.setShowGrid(true);
        tasksTable.setGridColor(new Color(230, 230, 230)); // Soft grid lines

        // Style table header
        JTableHeader header = tasksTable.getTableHeader();
        header.setFont(new Font("Arial", Font.BOLD, 13));
        header.setBackground(TABLE_HEADER_BACKGROUND);
        header.setForeground(PRIMARY_COLOR);
        header.setPreferredSize(new Dimension(header.getWidth(), 35));

        // Set column widths
        tasksTable.getColumnModel().getColumn(0).setPreferredWidth(250); // Task Title
        tasksTable.getColumnModel().getColumn(1).setPreferredWidth(100); // Priority
        tasksTable.getColumnModel().getColumn(2).setPreferredWidth(120); // Deadline
        tasksTable.getColumnModel().getColumn(3).setPreferredWidth(180); // Project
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
        card.setBorder(new EmptyBorder(30, 35, 30, 35));
        card.setPreferredSize(new Dimension(750, 550));
        card.setOpaque(false); // Make transparent so custom painting shows

        // ========== Card Title Section ==========
        JLabel titleLabel = new JLabel("Upcoming Tasks");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 28));
        titleLabel.setForeground(PRIMARY_COLOR);
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);

        card.add(titleLabel, BorderLayout.NORTH);

        // ========== Card Content Section ==========
        JPanel contentPanel = createContentPanel();
        card.add(contentPanel, BorderLayout.CENTER);

        // ========== Card Buttons Section ==========
        JPanel buttonsPanel = createButtonsPanel();
        card.add(buttonsPanel, BorderLayout.SOUTH);

        return card;
    }

    /**
     * Create the content panel with filter bar and table
     * 
     * @return Content panel
     */
    private JPanel createContentPanel() {
        JPanel contentPanel = new JPanel();
        contentPanel.setLayout(new BorderLayout(0, 15));
        contentPanel.setOpaque(false);

        // ========== Filter Bar Section ==========
        JPanel filterPanel = createFilterPanel();
        contentPanel.add(filterPanel, BorderLayout.NORTH);

        // ========== Table Section ==========
        JScrollPane tableScrollPane = new JScrollPane(tasksTable);
        tableScrollPane.setPreferredSize(new Dimension(680, 320));
        tableScrollPane.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200), 1));
        tableScrollPane.getViewport().setBackground(Color.WHITE);

        contentPanel.add(tableScrollPane, BorderLayout.CENTER);

        return contentPanel;
    }

    /**
     * Create the filter panel with label and dropdown
     * 
     * @return Filter panel
     */
    private JPanel createFilterPanel() {
        JPanel filterPanel = new JPanel();
        filterPanel.setLayout(new FlowLayout(FlowLayout.LEFT, 10, 0));
        filterPanel.setOpaque(false);

        JLabel filterLabel = new JLabel("Show tasks due in:");
        filterLabel.setFont(new Font("Arial", Font.BOLD, 13));
        filterLabel.setForeground(PRIMARY_COLOR);

        filterPanel.add(filterLabel);
        filterPanel.add(filterComboBox);

        return filterPanel;
    }

    /**
     * Create the buttons panel
     * 
     * @return Panel with action buttons
     */
    private JPanel createButtonsPanel() {
        JPanel buttonsPanel = new JPanel();
        buttonsPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 0, 0));
        buttonsPanel.setOpaque(false);

        buttonsPanel.add(backToDashboardButton);

        return buttonsPanel;
    }

    /**
     * Apply the custom theme colors and effects
     */
    private void applyTheme() {
        // Add hover effect for button
        addButtonHoverEffect();
    }

    /**
     * Add hover effect to back button for better UX
     */
    private void addButtonHoverEffect() {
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

        // Filter ComboBox action (placeholder for now)
        filterComboBox.addActionListener(e -> {
            // TODO: Add filter logic in future
            String selectedFilter = (String) filterComboBox.getSelectedItem();
            System.out.println("Filter changed to: " + selectedFilter);
        });
    }

    // ========== Getter Methods (for future use) ==========

    public JComboBox<String> getFilterComboBox() {
        return filterComboBox;
    }

    public JTable getTasksTable() {
        return tasksTable;
    }

    public DefaultTableModel getTableModel() {
        return tableModel;
    }

    public JButton getBackToDashboardButton() {
        return backToDashboardButton;
    }

    /**
     * Refresh data from database
     */
    public void refreshData() {
        IntegrationHelper.refreshUpcomingTasksTable(this, 7);
    }

    // ========== Demo Main Method (for testing) ==========

    /**
     * Main method to demonstrate the UpcomingTasksPage UI
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Task Manager - Upcoming Tasks");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(900, 750);
            frame.setLocationRelativeTo(null);

            UpcomingTasksPage page = new UpcomingTasksPage();

            // Test navigation callback
            page.setNavigationCallback(destination -> {
                System.out.println("Navigate to: " + destination);
            });

            frame.add(page);
            frame.setVisible(true);
        });
    }
}
