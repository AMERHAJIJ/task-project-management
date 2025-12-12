package ui;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.awt.geom.RoundRectangle2D;
import java.util.function.Consumer;

/**
 * CreateProjectPage - Modern Flat Admin Dashboard UI for Project Creation
 * 
 * This class provides a modern admin-style interface with:
 * - Centered card panel with rounded corners and shadow effect
 * - Clean, flat design with professional spacing
 * - Navigation callback support for page switching
 * - Consistent color theme matching the application
 * 
 * Note: This is UI-only, no save logic included yet
 */
public class CreateProjectPage extends JPanel {

    // ========== Custom Color Palette ==========
    private static final Color PRIMARY_COLOR = new Color(28, 52, 82); // #1c3452
    private static final Color SECONDARY_COLOR = new Color(191, 210, 216); // #bfd2d8
    private static final Color ACCENT_COLOR = new Color(233, 211, 133); // #e9d385
    private static final Color EXTRA_COLOR_1 = new Color(255, 29, 37); // #ff1d025
    private static final Color EXTRA_COLOR_2 = new Color(125, 170, 42); // #7daa2a

    // Card background - very light variant of secondary
    private static final Color CARD_BACKGROUND = new Color(215, 226, 229); // #d7e2e5

    // ========== UI Components ==========
    private JTextField projectNameField;
    private JTextArea descriptionArea;
    private JButton createProjectButton;
    private JButton backToDashboardButton;

    // ========== Navigation Callback ==========
    private Consumer<String> navigationCallback;

    /**
     * Constructor - Initializes and configures the create project page UI
     */
    public CreateProjectPage() {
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
        // Project Name field - modern flat style
        projectNameField = new JTextField();
        projectNameField.setFont(new Font("Arial", Font.PLAIN, 14));
        projectNameField.setPreferredSize(new Dimension(380, 35));
        projectNameField.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(new Color(200, 200, 200), 1),
                new EmptyBorder(5, 10, 5, 10)));

        // Description area - modern flat style with scroll pane
        descriptionArea = new JTextArea(6, 30);
        descriptionArea.setFont(new Font("Arial", Font.PLAIN, 14));
        descriptionArea.setLineWrap(true);
        descriptionArea.setWrapStyleWord(true);
        descriptionArea.setBorder(new EmptyBorder(5, 10, 5, 10));

        // Create Project button - modern flat style with primary color
        createProjectButton = new JButton("Create Project");
        createProjectButton.setFont(new Font("Arial", Font.BOLD, 15));
        createProjectButton.setBackground(PRIMARY_COLOR);
        createProjectButton.setForeground(Color.WHITE);
        createProjectButton.setFocusPainted(false);
        createProjectButton.setBorderPainted(false);
        createProjectButton.setPreferredSize(new Dimension(180, 42));
        createProjectButton.setCursor(new Cursor(Cursor.HAND_CURSOR));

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
        card.setPreferredSize(new Dimension(500, 450));
        card.setOpaque(false); // Make transparent so custom painting shows

        // ========== Card Title Section ==========
        JLabel titleLabel = new JLabel("Create New Project");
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

        // Project Name
        formPanel.add(createFieldSection("Project Name:", projectNameField));
        formPanel.add(Box.createRigidArea(new Dimension(0, 18)));

        // Description
        JScrollPane descriptionScrollPane = new JScrollPane(descriptionArea);
        descriptionScrollPane.setPreferredSize(new Dimension(380, 130));
        descriptionScrollPane.setBorder(new LineBorder(new Color(200, 200, 200), 1));
        formPanel.add(createFieldSection("Description:", descriptionScrollPane));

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

        buttonsPanel.add(createProjectButton);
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
        // Create Project button hover effect
        createProjectButton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                createProjectButton.setBackground(PRIMARY_COLOR.brighter());
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                createProjectButton.setBackground(PRIMARY_COLOR);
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

        // Create Project button action - Create and save project to DataManager
        createProjectButton.addActionListener(e -> {
            // Read input fields
            String name = projectNameField.getText().trim();
            String description = descriptionArea.getText().trim();

            // Validate required field
            if (name.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                        "Project name is required",
                        "Validation Error",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            // Create new project
            model.Project project = new model.Project(name, description);

            // Add to database via ProjectDAO
            int projectId = dao.ProjectDAO.insert(project);

            if (projectId > 0) {

                // Show success message
                JOptionPane.showMessageDialog(this,
                        "Project created successfully!",
                        "Success",
                        JOptionPane.INFORMATION_MESSAGE);

                // Clear fields
                projectNameField.setText("");
                descriptionArea.setText("");

                // Navigate back to dashboard
                if (navigationCallback != null) {
                    navigationCallback.accept("dashboard");
                }
            } else {
                JOptionPane.showMessageDialog(this,
                        "Failed to create project. Please try again.",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        });
    }

    // ========== Getter Methods (for future use) ==========

    public JTextField getProjectNameField() {
        return projectNameField;
    }

    public JTextArea getDescriptionArea() {
        return descriptionArea;
    }

    public JButton getCreateProjectButton() {
        return createProjectButton;
    }

    public JButton getBackToDashboardButton() {
        return backToDashboardButton;
    }

    // ========== Demo Main Method (for testing) ==========

    /**
     * Main method to demonstrate the CreateProjectPage UI
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Task Manager - Create Project");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(800, 650);
            frame.setLocationRelativeTo(null);

            CreateProjectPage page = new CreateProjectPage();

            // Test navigation callback
            page.setNavigationCallback(destination -> {
                System.out.println("Navigate to: " + destination);
            });

            frame.add(page);
            frame.setVisible(true);
        });
    }
}
