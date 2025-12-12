package util;

import model.*;
import java.time.LocalDate;

/**
 * SampleDataLoader - Creates sample data for testing the application
 */
public class SampleDataLoader {

        public static void loadSampleData() {
                // Check if sample data already exists (check for admin user)
                if (dao.UserDAO.findByUsername("admin") != null) {
                        System.out.println("✅ Sample data already exists, skipping data load...");

                        // Get statistics from database
                        int totalTasks = dao.TaskDAO.getAll().size();
                        long completedTasksCount = dao.TaskDAO.getAll().stream().filter(Task::isCompleted).count();
                        int completedTasks = (int) completedTasksCount;
                        int pendingTasks = totalTasks - completedTasks;
                        int totalProjects = dao.ProjectDAO.getAll().size();

                        System.out.println("Tasks: " + totalTasks + " total (" + completedTasks + " completed, "
                                        + pendingTasks + " pending), Projects: " + totalProjects);
                        return;
                }

                System.out.println("Loading sample data...");

                // Create sample users and insert into MySQL
                User user1 = new User("admin", "admin@taskmanager.com", "admin123");
                User user2 = new User("john", "john@example.com", "password");

                int user1Id = dao.UserDAO.insert(user1);
                int user2Id = dao.UserDAO.insert(user2);

                // Create sample projects and insert into MySQL
                Project webProject = new Project("Website Redesign", "Redesign company website with modern UI");
                Project mobileApp = new Project("Mobile App", "Develop iOS and Android mobile application");
                Project marketing = new Project("Marketing Campaign", "Q1 2024 marketing campaign planning");

                int webProjectId = dao.ProjectDAO.insert(webProject);
                int mobileAppId = dao.ProjectDAO.insert(mobileApp);
                int marketingId = dao.ProjectDAO.insert(marketing);

                // Set IDs for later use
                webProject.setId(webProjectId);
                mobileApp.setId(mobileAppId);
                marketing.setId(marketingId);

                // Create sample tasks and insert into MySQL
                Task task1 = new TimedTask(
                                "Design Homepage",
                                "Create mockups for new homepage design",
                                "High",
                                LocalDate.now().plusDays(5),
                                8);

                Task task2 = new Task(
                                "Write Documentation",
                                "Document API endpoints and usage",
                                "Medium",
                                LocalDate.now().plusDays(10));

                Task task3 = new TimedTask(
                                "Implement Login System",
                                "Build secure authentication system",
                                "High",
                                LocalDate.now().plusDays(3),
                                16);

                Task task4 = new Task(
                                "Database Migration",
                                "Migrate from MySQL to PostgreSQL",
                                "Low",
                                LocalDate.now().plusDays(20));

                Task task5 = new TimedTask(
                                "Create Landing Page",
                                "Design and implement marketing landing page",
                                "Medium",
                                LocalDate.now().plusDays(7),
                                12);

                // Insert tasks into MySQL
                int task1Id = dao.TaskDAO.insert(task1);
                int task2Id = dao.TaskDAO.insert(task2);
                int task3Id = dao.TaskDAO.insert(task3);
                int task4Id = dao.TaskDAO.insert(task4);
                int task5Id = dao.TaskDAO.insert(task5);

                // Set IDs for tasks
                task1.setId(task1Id);
                task2.setId(task2Id);
                task3.setId(task3Id);
                task4.setId(task4Id);
                task5.setId(task5Id);

                // Assign some tasks to projects in MySQL
                dao.TaskDAO.assignToProject(task1Id, webProjectId);
                dao.TaskDAO.assignToProject(task3Id, webProjectId);
                dao.TaskDAO.assignToProject(task5Id, marketingId);

                // Get statistics from database
                int totalTasks = dao.TaskDAO.getAll().size();
                long completedTasksCount = dao.TaskDAO.getAll().stream().filter(Task::isCompleted).count();
                int completedTasks = (int) completedTasksCount;
                int pendingTasks = totalTasks - (int) completedTasks;
                int totalProjects = dao.ProjectDAO.getAll().size();
                int totalUsers = (user1Id > 0 && user2Id > 0) ? 2 : 0;

                System.out.println("✅ Sample data loaded successfully!");
                System.out.println("Tasks: " + totalTasks + " total (" + completedTasks + " completed, " + pendingTasks
                                + " pending), Projects: " + totalProjects + ", Users: " + totalUsers);
        }
}
