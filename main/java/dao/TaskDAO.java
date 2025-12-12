package dao;

import database.Database;
import model.Project;
import model.Task;
import model.TimedTask;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * TaskDAO - Data Access Object for Task entity
 * 
 * This class handles all database operations related to tasks including
 * CRUD operations, task assignment, completion, and filtering.
 */
public class TaskDAO {

    /**
     * Insert a new task into the database
     * Handles both Task and TimedTask objects
     * 
     * @param task The task to insert
     * @return The generated task ID, or -1 if insertion failed
     */
    public static int insert(Task task) {
        String sql = "INSERT INTO tasks (title, description, priority, deadline, estimated_hours, completed, project_id) VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = Database.getConnection();
                PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            pstmt.setString(1, task.getTitle());
            pstmt.setString(2, task.getDescription());
            pstmt.setString(3, task.getPriority());

            // Handle deadline (can be null)
            if (task.getDeadline() != null) {
                pstmt.setDate(4, Date.valueOf(task.getDeadline()));
            } else {
                pstmt.setNull(4, Types.DATE);
            }

            // Handle estimated hours (0 for regular Task, > 0 for TimedTask)
            int estimatedHours = 0;
            if (task instanceof TimedTask) {
                estimatedHours = ((TimedTask) task).getEstimatedHours();
            }
            pstmt.setInt(5, estimatedHours);

            pstmt.setBoolean(6, task.isCompleted());

            // Handle project_id (can be null)
            if (task.getProject() != null) {
                pstmt.setInt(7, task.getProject().getId());
            } else {
                pstmt.setNull(7, Types.INTEGER);
            }

            int affectedRows = pstmt.executeUpdate();

            if (affectedRows > 0) {
                try (ResultSet generatedKeys = pstmt.getGeneratedKeys()) {
                    if (generatedKeys.next()) {
                        int taskId = generatedKeys.getInt(1);
                        task.setId(taskId);
                        return taskId;
                    }
                }
            }
        } catch (SQLException e) {
            System.err.println("Error inserting task: " + e.getMessage());
            e.printStackTrace();
        }

        return -1;
    }

    /**
     * Update an existing task in the database
     * 
     * @param task The task to update
     * @return true if update was successful, false otherwise
     */
    public static boolean update(Task task) {
        String sql = "UPDATE tasks SET title = ?, description = ?, priority = ?, deadline = ?, estimated_hours = ?, completed = ?, project_id = ? WHERE id = ?";

        try (Connection conn = Database.getConnection();
                PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, task.getTitle());
            pstmt.setString(2, task.getDescription());
            pstmt.setString(3, task.getPriority());

            if (task.getDeadline() != null) {
                pstmt.setDate(4, Date.valueOf(task.getDeadline()));
            } else {
                pstmt.setNull(4, Types.DATE);
            }

            int estimatedHours = 0;
            if (task instanceof TimedTask) {
                estimatedHours = ((TimedTask) task).getEstimatedHours();
            }
            pstmt.setInt(5, estimatedHours);

            pstmt.setBoolean(6, task.isCompleted());

            if (task.getProject() != null) {
                pstmt.setInt(7, task.getProject().getId());
            } else {
                pstmt.setNull(7, Types.INTEGER);
            }

            pstmt.setInt(8, task.getId());

            int affectedRows = pstmt.executeUpdate();
            return affectedRows > 0;
        } catch (SQLException e) {
            System.err.println("Error updating task: " + e.getMessage());
            e.printStackTrace();
        }

        return false;
    }

    /**
     * Delete a task from the database
     * 
     * @param id The task ID to delete
     * @return true if deletion was successful, false otherwise
     */
    public static boolean delete(int id) {
        String sql = "DELETE FROM tasks WHERE id = ?";

        try (Connection conn = Database.getConnection();
                PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);

            int affectedRows = pstmt.executeUpdate();
            return affectedRows > 0;
        } catch (SQLException e) {
            System.err.println("Error deleting task: " + e.getMessage());
            e.printStackTrace();
        }

        return false;
    }

    /**
     * Get all tasks from the database
     * 
     * @return List of all tasks
     */
    public static List<Task> getAll() {
        List<Task> tasks = new ArrayList<>();
        String sql = "SELECT t.id, t.title, t.description, t.priority, t.deadline, t.estimated_hours, t.completed, t.project_id, "
                +
                "p.name as project_name, p.description as project_description " +
                "FROM tasks t LEFT JOIN projects p ON t.project_id = p.id";

        try (Connection conn = Database.getConnection();
                Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Task task = createTaskFromResultSet(rs);
                tasks.add(task);
            }
        } catch (SQLException e) {
            System.err.println("Error getting all tasks: " + e.getMessage());
            e.printStackTrace();
        }

        return tasks;
    }

    /**
     * Find a task by ID
     * 
     * @param id The task ID to search for
     * @return The Task object if found, null otherwise
     */
    public static Task findById(int id) {
        String sql = "SELECT t.id, t.title, t.description, t.priority, t.deadline, t.estimated_hours, t.completed, t.project_id, "
                +
                "p.name as project_name, p.description as project_description " +
                "FROM tasks t LEFT JOIN projects p ON t.project_id = p.id WHERE t.id = ?";

        try (Connection conn = Database.getConnection();
                PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);

            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return createTaskFromResultSet(rs);
                }
            }
        } catch (SQLException e) {
            System.err.println("Error finding task: " + e.getMessage());
            e.printStackTrace();
        }

        return null;
    }

    /**
     * Get all tasks for a specific project
     * 
     * @param projectId The project ID
     * @return List of tasks for the project
     */
    public static List<Task> getByProjectId(int projectId) {
        List<Task> tasks = new ArrayList<>();
        String sql = "SELECT t.id, t.title, t.description, t.priority, t.deadline, t.estimated_hours, t.completed, t.project_id, "
                +
                "p.name as project_name, p.description as project_description " +
                "FROM tasks t LEFT JOIN projects p ON t.project_id = p.id WHERE t.project_id = ?";

        try (Connection conn = Database.getConnection();
                PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, projectId);

            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    Task task = createTaskFromResultSet(rs);
                    tasks.add(task);
                }
            }
        } catch (SQLException e) {
            System.err.println("Error getting tasks by project: " + e.getMessage());
            e.printStackTrace();
        }

        return tasks;
    }

    /**
     * Mark a task as completed
     * 
     * @param taskId The task ID to mark as completed
     * @return true if successful, false otherwise
     */
    public static boolean markCompleted(int taskId) {
        String sql = "UPDATE tasks SET completed = TRUE WHERE id = ?";

        try (Connection conn = Database.getConnection();
                PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, taskId);

            int affectedRows = pstmt.executeUpdate();
            return affectedRows > 0;
        } catch (SQLException e) {
            System.err.println("Error marking task completed: " + e.getMessage());
            e.printStackTrace();
        }

        return false;
    }

    /**
     * Assign a task to a project
     * 
     * @param taskId    The task ID
     * @param projectId The project ID
     * @return true if successful, false otherwise
     */
    public static boolean assignToProject(int taskId, int projectId) {
        String sql = "UPDATE tasks SET project_id = ? WHERE id = ?";

        try (Connection conn = Database.getConnection();
                PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, projectId);
            pstmt.setInt(2, taskId);

            int affectedRows = pstmt.executeUpdate();
            return affectedRows > 0;
        } catch (SQLException e) {
            System.err.println("Error assigning task to project: " + e.getMessage());
            e.printStackTrace();
        }

        return false;
    }

    /**
     * Get upcoming tasks within the specified number of days
     * 
     * @param days The number of days to look ahead
     * @return List of upcoming tasks
     */
    public static List<Task> getUpcomingTasks(int days) {
        List<Task> tasks = new ArrayList<>();
        String sql = "SELECT t.id, t.title, t.description, t.priority, t.deadline, t.estimated_hours, t.completed, t.project_id, "
                +
                "p.name as project_name, p.description as project_description " +
                "FROM tasks t LEFT JOIN projects p ON t.project_id = p.id " +
                "WHERE t.deadline IS NOT NULL AND t.deadline >= CURDATE() AND t.deadline <= DATE_ADD(CURDATE(), INTERVAL ? DAY) "
                +
                "AND t.completed = FALSE " +
                "ORDER BY t.deadline ASC";

        try (Connection conn = Database.getConnection();
                PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, days);

            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    Task task = createTaskFromResultSet(rs);
                    tasks.add(task);
                }
            }
        } catch (SQLException e) {
            System.err.println("Error getting upcoming tasks: " + e.getMessage());
            e.printStackTrace();
        }

        return tasks;
    }

    /**
     * Helper method to create a Task object from a ResultSet
     * Determines whether to create a Task or TimedTask based on estimated_hours
     * 
     * @param rs The ResultSet containing task data
     * @return Task or TimedTask object
     * @throws SQLException if there's an error reading from ResultSet
     */
    private static Task createTaskFromResultSet(ResultSet rs) throws SQLException {
        int id = rs.getInt("id");
        String title = rs.getString("title");
        String description = rs.getString("description");
        String priority = rs.getString("priority");

        Date deadlineDate = rs.getDate("deadline");
        LocalDate deadline = (deadlineDate != null) ? deadlineDate.toLocalDate() : null;

        int estimatedHours = rs.getInt("estimated_hours");
        boolean completed = rs.getBoolean("completed");

        // Create Task or TimedTask based on estimated_hours
        Task task;
        if (estimatedHours > 0) {
            task = new TimedTask(title, description, priority, deadline, estimatedHours);
        } else {
            task = new Task(title, description, priority, deadline);
        }

        task.setId(id);
        task.setCompleted(completed);

        // Set project if exists
        int projectId = rs.getInt("project_id");
        if (!rs.wasNull()) {
            String projectName = rs.getString("project_name");
            String projectDescription = rs.getString("project_description");

            Project project = new Project(projectName, projectDescription);
            project.setId(projectId);
            task.setProject(project);
        }

        return task;
    }
}
