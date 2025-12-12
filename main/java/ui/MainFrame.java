package ui;

import javax.swing.*;
import java.awt.*;
import java.util.function.Consumer;

/**
 * MainFrame - Central application frame with full UI-Model integration
 * 
 * This class manages navigation and integrates all UI pages with the Model
 * layer.
 */
public class MainFrame extends JFrame {

    private CardLayout cardLayout;
    private JPanel mainPanel;

    private LoginPage loginPage;
    private RegisterPage registerPage;
    private MainDashboard dashboardPage;
    private CreateTaskPage createTaskPage;
    private CreateProjectPage createProjectPage;
    private AssignTaskPage assignTaskPage;
    private CompleteTaskPage completeTaskPage;
    private UpcomingTasksPage upcomingTasksPage;

    public MainFrame() {
        // Load sample data for testing
        util.SampleDataLoader.loadSampleData();

        initializeFrame();
        createCardLayout();
        createAllPages();
        setupNavigationCallbacks();
        addPagesToMainPanel();
        showLoginPage();
    }

    private void initializeFrame() {
        setTitle("Task Manager");
        setSize(900, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
    }

    private void createCardLayout() {
        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);
        add(mainPanel);
    }

    private void createAllPages() {
        loginPage = new LoginPage();
        registerPage = new RegisterPage();
        dashboardPage = new MainDashboard();
        createTaskPage = new CreateTaskPage();
        createProjectPage = new CreateProjectPage();
        assignTaskPage = new AssignTaskPage();
        completeTaskPage = new CompleteTaskPage();
        upcomingTasksPage = new UpcomingTasksPage();
    }

    private void setupNavigationCallbacks() {
        Consumer<String> navigation = pageName -> {
            cardLayout.show(mainPanel, pageName);

            // Refresh data when navigating to pages that need fresh database data
            if (pageName.equals("assignTask")) {
                assignTaskPage.refreshData();
            } else if (pageName.equals("completeTask")) {
                completeTaskPage.refreshData();
            } else if (pageName.equals("upcomingTasks")) {
                upcomingTasksPage.refreshData();
            }
        };

        // LoginPage - Create Account button
        loginPage.getCreateAccountButton().addActionListener(e -> cardLayout.show(mainPanel, "register"));

        // LoginPage - Login button with authentication
        loginPage.getLoginButton().addActionListener(e -> {
            String username = loginPage.getUsernameField().getText().trim();
            String password = new String(loginPage.getPasswordField().getPassword());

            if (username.isEmpty() || password.isEmpty()) {
                JOptionPane.showMessageDialog(loginPage,
                        "Please enter both username and password", "Validation Error",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (dao.UserDAO.validate(username, password)) {
                loginPage.getPasswordField().setText("");
                cardLayout.show(mainPanel, "dashboard");
            } else {
                JOptionPane.showMessageDialog(loginPage,
                        "Invalid username or password", "Login Failed",
                        JOptionPane.ERROR_MESSAGE);
                loginPage.getPasswordField().setText("");
            }
        });

        // RegisterPage - Back to Login button
        registerPage.getBackToLoginButton().addActionListener(e -> cardLayout.show(mainPanel, "login"));

        // RegisterPage - Create Account button with user registration
        registerPage.getCreateAccountButton().addActionListener(e -> {
            String username = registerPage.getUsernameField().getText().trim();
            String email = registerPage.getEmailField().getText().trim();
            String password = new String(registerPage.getPasswordField().getPassword());
            String confirmPassword = new String(registerPage.getConfirmPasswordField().getPassword());

            if (username.isEmpty() || email.isEmpty() || password.isEmpty() || confirmPassword.isEmpty()) {
                JOptionPane.showMessageDialog(registerPage,
                        "Please fill in all fields", "Validation Error",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (!password.equals(confirmPassword)) {
                JOptionPane.showMessageDialog(registerPage,
                        "Passwords do not match", "Validation Error",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (dao.UserDAO.findByUsername(username) != null) {
                JOptionPane.showMessageDialog(registerPage,
                        "Username already exists", "Registration Error",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            model.User newUser = new model.User(username, email, password);
            int userId = dao.UserDAO.insert(newUser);

            if (userId > 0) {
                JOptionPane.showMessageDialog(registerPage,
                        "Account created successfully! Please login.", "Success",
                        JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(registerPage,
                        "Failed to create account. Please try again.", "Error",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            registerPage.getUsernameField().setText("");
            registerPage.getEmailField().setText("");
            registerPage.getPasswordField().setText("");
            registerPage.getConfirmPasswordField().setText("");

            cardLayout.show(mainPanel, "login");
        });

        // Pass navigation callback to other pages
        dashboardPage.setNavigationCallback(navigation);
        createTaskPage.setNavigationCallback(navigation);
        createProjectPage.setNavigationCallback(navigation);
        assignTaskPage.setNavigationCallback(navigation);
        completeTaskPage.setNavigationCallback(navigation);
        upcomingTasksPage.setNavigationCallback(navigation);

        // Integrate remaining pages with DataManager
        IntegrationHelper.integrateAssignTaskPage(assignTaskPage);
        IntegrationHelper.integrateCompleteTaskPage(completeTaskPage);
        IntegrationHelper.integrateUpcomingTasksPage(upcomingTasksPage);
    }

    private void addPagesToMainPanel() {
        mainPanel.add(loginPage, "login");
        mainPanel.add(registerPage, "register");
        mainPanel.add(dashboardPage, "dashboard");
        mainPanel.add(createTaskPage, "createTask");
        mainPanel.add(createProjectPage, "createProject");
        mainPanel.add(assignTaskPage, "assignTask");
        mainPanel.add(completeTaskPage, "completeTask");
        mainPanel.add(upcomingTasksPage, "upcomingTasks");
    }

    private void showLoginPage() {
        cardLayout.show(mainPanel, "login");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MainFrame().setVisible(true));
    }
}
