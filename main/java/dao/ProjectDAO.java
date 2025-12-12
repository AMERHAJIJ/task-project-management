package dao;

import database.Database;
import model.Project;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * ProjectDAO - Data Access Object for Project entity
 * 
 * This class handles all database operations related to projects including
 * CRUD operations and project lookup.
 */
public class ProjectDAO {

    /**
     * Insert a new project into the database
     * 
     * @param project The project to insert
     * @return The generated project ID, or -1 if insertion failed
     */
    public static int insert(Project project) {
        String sql = "INSERT INTO projects (name, description) VALUES (?, ?)";

        try (Connection conn = Database.getConnection();
                PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            pstmt.setString(1, project.getName());
            pstmt.setString(2, project.getDescription());

            int affectedRows = pstmt.executeUpdate();

            if (affectedRows > 0) {
                try (ResultSet generatedKeys = pstmt.getGeneratedKeys()) {
                    if (generatedKeys.next()) {
                        int projectId = generatedKeys.getInt(1);
                        project.setId(projectId);
                        return projectId;
                    }
                }
            }
        } catch (SQLException e) {
            System.err.println("Error inserting project: " + e.getMessage());
            e.printStackTrace();
        }

        return -1;
    }

    /**
     * Update an existing project in the database
     * 
     * @param project The project to update
     * @return true if update was successful, false otherwise
     */
    public static boolean update(Project project) {
        String sql = "UPDATE projects SET name = ?, description = ? WHERE id = ?";

        try (Connection conn = Database.getConnection();
                PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, project.getName());
            pstmt.setString(2, project.getDescription());
            pstmt.setInt(3, project.getId());

            int affectedRows = pstmt.executeUpdate();
            return affectedRows > 0;
        } catch (SQLException e) {
            System.err.println("Error updating project: " + e.getMessage());
            e.printStackTrace();
        }

        return false;
    }

    /**
     * Delete a project from the database
     * 
     * @param id The project ID to delete
     * @return true if deletion was successful, false otherwise
     */
    public static boolean delete(int id) {
        String sql = "DELETE FROM projects WHERE id = ?";

        try (Connection conn = Database.getConnection();
                PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);

            int affectedRows = pstmt.executeUpdate();
            return affectedRows > 0;
        } catch (SQLException e) {
            System.err.println("Error deleting project: " + e.getMessage());
            e.printStackTrace();
        }

        return false;
    }

    /**
     * Get all projects from the database
     * 
     * @return List of all projects
     */
    public static List<Project> getAll() {
        List<Project> projects = new ArrayList<>();
        String sql = "SELECT id, name, description FROM projects";

        try (Connection conn = Database.getConnection();
                Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Project project = new Project();
                project.setId(rs.getInt("id"));
                project.setName(rs.getString("name"));
                project.setDescription(rs.getString("description"));
                projects.add(project);
            }
        } catch (SQLException e) {
            System.err.println("Error getting all projects: " + e.getMessage());
            e.printStackTrace();
        }

        return projects;
    }

    /**
     * Find a project by ID
     * 
     * @param id The project ID to search for
     * @return The Project object if found, null otherwise
     */
    public static Project findById(int id) {
        String sql = "SELECT id, name, description FROM projects WHERE id = ?";

        try (Connection conn = Database.getConnection();
                PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);

            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    Project project = new Project();
                    project.setId(rs.getInt("id"));
                    project.setName(rs.getString("name"));
                    project.setDescription(rs.getString("description"));
                    return project;
                }
            }
        } catch (SQLException e) {
            System.err.println("Error finding project: " + e.getMessage());
            e.printStackTrace();
        }

        return null;
    }

    /**
     * Get the number of tasks for a specific project
     * 
     * @param projectId The project ID
     * @return Number of tasks in the project
     */
    public static int getTaskCount(int projectId) {
        String sql = "SELECT COUNT(*) as count FROM tasks WHERE project_id = ?";

        try (Connection conn = Database.getConnection();
                PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, projectId);

            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt("count");
                }
            }
        } catch (SQLException e) {
            System.err.println("Error getting task count: " + e.getMessage());
            e.printStackTrace();
        }

        return 0;
    }
}
