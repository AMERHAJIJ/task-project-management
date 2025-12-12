package ui;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.awt.geom.RoundRectangle2D;
import java.util.function.Consumer;

/**
 * CreateTaskPage - Modern Flat Admin Dashboard UI for Task Creation
 * 
 * This class provides a modern admin-style interface with:
 * - Centered card panel with rounded corners and shadow effect
 * - Clean, flat design with professional spacing
 * - Navigation callback support for page switching
 * - Consistent color theme matching the application
 * 
 * Note: This is UI-only, no save logic included yet
 */
public class CreateTaskPage extends JPanel {

    // ========== Custom Color Palette ==========
    private static final Color PRIMARY_COLOR = new Color(28, 52, 82); // #1c3452
    private static final Color SECONDARY_COLOR = new Color(191, 210, 216); // #bfd2d8
    private static final Color ACCENT_COLOR = new Color(233, 211, 133); // #e9d385
    private static final Color EXTRA_COLOR_1 = new Color(255, 29, 37); // #ff1d025
    private static final Color EXTRA_COLOR_2 = new Color(125, 170, 42); // #7daa2a

    // Card background - very light variant of secondary
    private static final Color CARD_BACKGROUND = new Color(215, 226, 229); // #d7e2e5

    // ========== UI Components ==========
    private JTextField taskTitleField;
    private JTextArea descriptionArea;
    private JComboBox<String> priorityComboBox;
    private JSpinner deadlineSpinner;
    private JTextField estimatedTimeField;
    private JButton saveTaskButton;
    private JButton backToDashboardButton;

    // ========== Navigation Callback ==========
    private Consumer<String> navigationCallback;

    /**
     * Constructor - Initializes and configures the create task page UI
     */
    public CreateTaskPage() {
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
        // Task Title field - modern flat style
        taskTitleField = new JTextField();
        taskTitleField.setFont(new Font("Arial", Font.PLAIN, 14));
        taskTitleField.setPreferredSize(new Dimension(380, 35));
        taskTitleField.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(new Color(200, 200, 200), 1),
                new EmptyBorder(5, 10, 5, 10)));

        // Description area - modern flat style with scroll pane
        descriptionArea = new JTextArea(4, 30);
        descriptionArea.setFont(new Font("Arial", Font.PLAIN, 14));
        descriptionArea.setLineWrap(true);
        descriptionArea.setWrapStyleWord(true);
        descriptionArea.setBorder(new EmptyBorder(5, 10, 5, 10));

        // Priority combo box - modern flat style
        String[] priorities = { "Low", "Medium", "High" };
        priorityComboBox = new JComboBox<>(priorities);
        priorityComboBox.setFont(new Font("Arial", Font.PLAIN, 14));
        priorityComboBox.setPreferredSize(new Dimension(380, 35));
        priorityComboBox.setBackground(Color.WHITE);

        // Deadline spinner - modern date picker with English locale
        SpinnerDateModel dateModel = new SpinnerDateModel();
        deadlineSpinner = new JSpinner(dateModel);
        deadlineSpinner.setFont(new Font("Arial", Font.PLAIN, 14));
        deadlineSpinner.setPreferredSize(new Dimension(380, 35));

        // Force English locale and digits
        JSpinner.DateEditor dateEditor = new JSpinner.DateEditor(deadlineSpinner, "yyyy-MM-dd");
        dateEditor.getFormat().setLenient(false);
        dateEditor.getFormat().setDateFormatSymbols(new java.text.DateFormatSymbols(java.util.Locale.US));
        deadlineSpinner.setEditor(dateEditor);
        deadlineSpinner.setLocale(java.util.Locale.US);

        // Estimated Time field - modern flat style
        estimatedTimeField = new JTextField();
        estimatedTimeField.setFont(new Font("Arial", Font.PLAIN, 14));
        estimatedTimeField.setPreferredSize(new Dimension(380, 35));
        estimatedTimeField.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(new Color(200, 200, 200), 1),
                new EmptyBorder(5, 10, 5, 10)));

        // Save Task button - modern flat style with primary color
        saveTaskButton = new JButton("Save Task");
        saveTaskButton.setFont(new Font("Arial", Font.BOLD, 15));
        saveTaskButton.setBackground(PRIMARY_COLOR);
        saveTaskButton.setForeground(Color.WHITE);
        saveTaskButton.setFocusPainted(false);
        saveTaskButton.setBorderPainted(false);
        saveTaskButton.setPreferredSize(new Dimension(180, 42));
        saveTaskButton.setCursor(new Cursor(Cursor.HAND_CURSOR));

        // Back to Dashboard button - modern flat style with accent color
        backToDashboardButton = new JButton("Back to Dashboard");
        backToDashboardButton.setFont(new Font("Arial", Font.PLAIN, 14));
        backToDashboardButton.setBackground(ACCENT_COLOR);
        backToDashboardButton.setForeground(PRIMARY_COLOR);
        backToDashboardButton.setFocusPainted(false);
        backToDashboardButton.setBorderPainted(false);
        backToDashboardButton.setPreferredSize(new Dimension(180, 42));
        backToDashboardButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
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
        card.setPreferredSize(new Dimension(500, 600));
        card.setOpaque(false); // Make transparent so custom painting shows

        // ========== Card Title Section ==========
        JLabel titleLabel = new JLabel("Create New Task");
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
     * Create the form panel with all input fields
     * 
     * @return Form panel with fields
     */
    private JPanel createFormPanel() {
        JPanel formPanel = new JPanel();
        formPanel.setLayout(new BoxLayout(formPanel, BoxLayout.Y_AXIS));
        formPanel.setOpaque(false);

        // Task Title
        formPanel.add(createFieldSection("Task Title:", taskTitleField));
        formPanel.add(Box.createRigidArea(new Dimension(0, 15)));

        // Description
        JScrollPane descriptionScrollPane = new JScrollPane(descriptionArea);
        descriptionScrollPane.setPreferredSize(new Dimension(380, 90));
        descriptionScrollPane.setBorder(new LineBorder(new Color(200, 200, 200), 1));
        formPanel.add(createFieldSection("Description:", descriptionScrollPane));
        formPanel.add(Box.createRigidArea(new Dimension(0, 15)));

        // Priority
        formPanel.add(createFieldSection("Priority:", priorityComboBox));
        formPanel.add(Box.createRigidArea(new Dimension(0, 15)));

        // Deadline
        formPanel.add(createFieldSection("Deadline:", deadlineSpinner));
        formPanel.add(Box.createRigidArea(new Dimension(0, 15)));

        // Estimated Time
        formPanel.add(createFieldSection("Estimated Time (hours):", estimatedTimeField));

        return formPanel;
    }

    /**
     * Create a field section with label and input component
     * 
     * @param labelText The label text
     * @param component The input component
     * @return Panel containing label and component
     */
    private JPanel createFieldSection(String labelText, JComponent component) {
        JPanel section = new JPanel();
        section.setLayout(new BoxLayout(section, BoxLayout.Y_AXIS));
        section.setOpaque(false);

        JLabel label = new JLabel(labelText);
        label.setFont(new Font("Arial", Font.BOLD, 13));
        label.setForeground(PRIMARY_COLOR);
        label.setAlignmentX(Component.LEFT_ALIGNMENT);

        component.setAlignmentX(Component.LEFT_ALIGNMENT);

        section.add(label);
        section.add(Box.createRigidArea(new Dimension(0, 6)));
        section.add(component);

        return section;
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

        buttonsPanel.add(saveTaskButton);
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
        // Save Task button hover effect
        saveTaskButton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                saveTaskButton.setBackground(PRIMARY_COLOR.brighter());
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                saveTaskButton.setBackground(PRIMARY_COLOR);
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

        // Save Task button action - Create and save task to DataManager
        saveTaskButton.addActionListener(e -> {
            // Read input fields
            String title = taskTitleField.getText().trim();
            String description = descriptionArea.getText().trim();
            String priority = (String) priorityComboBox.getSelectedItem();
            String estimatedTimeStr = estimatedTimeField.getText().trim();

            // Validate required fields
            if (title.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                        "Task title is required",
                        "Validation Error",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (priority == null) {
                JOptionPane.showMessageDialog(this,
                        "Please select a priority",
                        "Validation Error",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            // Get deadline from spinner (optional) - convert to LocalDate with English
            // locale
            java.time.LocalDate deadline = null;
            if (deadlineSpinner.getValue() != null) {
                java.util.Date selectedDate = (java.util.Date) deadlineSpinner.getValue();
                deadline = java.time.Instant.ofEpochMilli(selectedDate.getTime())
                        .atZone(java.time.ZoneId.systemDefault())
                        .toLocalDate();
            }

            // Create Task or TimedTask based on estimated hours
            model.Task task;
            if (!estimatedTimeStr.isEmpty()) {
                try {
                    int hours = Integer.parseInt(estimatedTimeStr);
                    if (hours > 0) {
                        // Create TimedTask
                        task = new model.TimedTask(title, description, priority, deadline, hours);
                    } else {
                        // Create regular Task
                        task = new model.Task(title, description, priority, deadline);
                    }
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(this,
                            "Estimated time must be a valid number",
                            "Validation Error",
                            JOptionPane.ERROR_MESSAGE);
                    return;
                }
            } else {
                // Create regular Task
                task = new model.Task(title, description, priority, deadline);
            }

            // Add task to database via TaskDAO
            int taskId = dao.TaskDAO.insert(task);

            if (taskId > 0) {

                // Show success message
                JOptionPane.showMessageDialog(this,
                        "Task created successfully!",
                        "Success",
                        JOptionPane.INFORMATION_MESSAGE);

                // Clear all fields
                taskTitleField.setText("");
                descriptionArea.setText("");
                priorityComboBox.setSelectedIndex(0);
                deadlineSpinner.setValue(new java.util.Date());
                estimatedTimeField.setText("");

                // Navigate back to dashboard
                if (navigationCallback != null) {
                    navigationCallback.accept("dashboard");
                }
            } else {
                JOptionPane.showMessageDialog(this,
                        "Failed to create task. Please try again.",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        });
    }

    // ========== Getter Methods (for future use) ==========

    public JTextField getTaskTitleField() {
        return taskTitleField;
    }

    public JTextArea getDescriptionArea() {
        return descriptionArea;
    }

    public JComboBox<String> getPriorityComboBox() {
        return priorityComboBox;
    }

    public JSpinner getDeadlineSpinner() {
        return deadlineSpinner;
    }

    public JTextField getEstimatedTimeField() {
        return estimatedTimeField;
    }

    public JButton getSaveTaskButton() {
        return saveTaskButton;
    }

    public JButton getBackToDashboardButton() {
        return backToDashboardButton;
    }

    // ========== Demo Main Method (for testing) ==========

    /**
     * Main method to demonstrate the CreateTaskPage UI
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Task Manager - Create Task");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(800, 750);
            frame.setLocationRelativeTo(null);

            CreateTaskPage page = new CreateTaskPage();

            // Test navigation callback
            page.setNavigationCallback(destination -> {
                System.out.println("Navigate to: " + destination);
            });

            frame.add(page);
            frame.setVisible(true);
        });
    }
}
