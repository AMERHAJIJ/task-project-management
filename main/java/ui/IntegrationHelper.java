package ui;

import javax.swing.*;
import model.*;
import java.util.List;
import java.util.ArrayList;
import java.util.stream.Collectors;

/**
 * IntegrationHelper - Helper class for integrating remaining UI pages
 */
public class IntegrationHelper {

    // Store references to tasks and projects for mapping
    private static List<model.Task> assignTasksList = new ArrayList<>();
    private static List<model.Project> assignProjectsList = new ArrayList<>();
    private static List<model.Task> completeTasksList = new ArrayList<>();

    /**
     * Integrate AssignTaskPage with DataManager
     */
    public static void integrateAssignTaskPage(AssignTaskPage page) {
        refreshAssignTaskDropdowns(page);

        page.getTaskComboBox().addActionListener(e -> {
            int selectedIndex = page.getTaskComboBox().getSelectedIndex();
            if (selectedIndex >= 0 && selectedIndex < assignTasksList.size()) {
                model.Task selected = assignTasksList.get(selectedIndex);
                String priority = selected.getPriority();
                String deadline = selected.getDeadline() != null ? selected.getDeadline().toString() : "No deadline";
                String estimatedTime = selected instanceof model.TimedTask
                        ? ((model.TimedTask) selected).getEstimatedHours() + "h"
                        : "N/A";

                page.updateTaskInfo(priority, deadline, estimatedTime);
            }
        });

        page.getProjectComboBox().addActionListener(e -> {
            int selectedIndex = page.getProjectComboBox().getSelectedIndex();
            if (selectedIndex >= 0 && selectedIndex < assignProjectsList.size()) {
                model.Project selected = assignProjectsList.get(selectedIndex);
                int taskCount = dao.ProjectDAO.getTaskCount(selected.getId());
                page.updateProjectInfo(
                        String.valueOf(taskCount),
                        selected.getDescription() != null ? selected.getDescription() : "No description");
            }
        });

        page.getAssignButton().addActionListener(e -> {
            int taskIndex = page.getTaskComboBox().getSelectedIndex();
            int projectIndex = page.getProjectComboBox().getSelectedIndex();

            if (taskIndex < 0 || projectIndex < 0) {
                JOptionPane.showMessageDialog(page,
                        "Please select both task and project",
                        "Validation Error",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            model.Task task = assignTasksList.get(taskIndex);
            model.Project project = assignProjectsList.get(projectIndex);

            boolean success = dao.TaskDAO.assignToProject(task.getId(), project.getId());

            if (success) {

                JOptionPane.showMessageDialog(page,
                        "Task assigned successfully!",
                        "Success",
                        JOptionPane.INFORMATION_MESSAGE);

                refreshAssignTaskDropdowns(page);
            } else {
                JOptionPane.showMessageDialog(page,
                        "Failed to assign task. Please try again.",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        });
    }

    public static void refreshAssignTaskDropdowns(AssignTaskPage page) {
        assignTasksList = dao.TaskDAO.getAll();
        assignProjectsList = dao.ProjectDAO.getAll();

        String[] taskNames = assignTasksList.stream()
                .map(t -> t.getTitle())
                .toArray(String[]::new);

        String[] projectNames = assignProjectsList.stream()
                .map(p -> p.getName())
                .toArray(String[]::new);

        DefaultComboBoxModel<String> taskModel = new DefaultComboBoxModel<>(taskNames);
        page.getTaskComboBox().setModel(taskModel);

        DefaultComboBoxModel<String> projectModel = new DefaultComboBoxModel<>(projectNames);
        page.getProjectComboBox().setModel(projectModel);
    }

    /**
     * Integrate CompleteTaskPage with DataManager
     */
    public static void integrateCompleteTaskPage(CompleteTaskPage page) {
        refreshCompleteTaskDropdown(page);

        page.getTaskComboBox().addActionListener(e -> {
            int selectedIndex = page.getTaskComboBox().getSelectedIndex();
            if (selectedIndex >= 0 && selectedIndex < completeTasksList.size()) {
                model.Task selected = completeTasksList.get(selectedIndex);
                String priority = selected.getPriority();
                String deadline = selected.getDeadline() != null ? selected.getDeadline().toString() : "No deadline";
                String estimatedTime = selected instanceof model.TimedTask
                        ? ((model.TimedTask) selected).getEstimatedHours() + "h"
                        : "N/A";
                String status = selected.isCompleted() ? "Completed" : "Pending";

                page.updateTaskInfo(priority, deadline, estimatedTime, status);
            }
        });

        page.getMarkCompletedButton().addActionListener(e -> {
            int selectedIndex = page.getTaskComboBox().getSelectedIndex();

            if (selectedIndex < 0) {
                JOptionPane.showMessageDialog(page,
                        "Please select a task",
                        "Validation Error",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            model.Task task = completeTasksList.get(selectedIndex);
            boolean success = dao.TaskDAO.markCompleted(task.getId());

            if (success) {

                JOptionPane.showMessageDialog(page,
                        "Task marked as completed!",
                        "Success",
                        JOptionPane.INFORMATION_MESSAGE);

                refreshCompleteTaskDropdown(page);
            } else {
                JOptionPane.showMessageDialog(page,
                        "Failed to mark task as completed. Please try again.",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        });
    }

    public static void refreshCompleteTaskDropdown(CompleteTaskPage page) {
        completeTasksList = dao.TaskDAO.getAll().stream()
                .filter(t -> !t.isCompleted())
                .collect(Collectors.toList());

        String[] taskNames = completeTasksList.stream()
                .map(t -> t.getTitle())
                .toArray(String[]::new);

        DefaultComboBoxModel<String> model = new DefaultComboBoxModel<>(taskNames);
        page.getTaskComboBox().setModel(model);
    }

    /**
     * Integrate UpcomingTasksPage with DataManager
     */
    public static void integrateUpcomingTasksPage(UpcomingTasksPage page) {
        refreshUpcomingTasksTable(page, 7);

        page.getFilterComboBox().addActionListener(e -> {
            String selected = (String) page.getFilterComboBox().getSelectedItem();
            int days = 7;

            if (selected != null) {
                if (selected.equals("Next 3 days")) {
                    days = 3;
                } else if (selected.equals("Next 7 days")) {
                    days = 7;
                } else if (selected.equals("Next 30 days")) {
                    days = 30;
                }
            }

            refreshUpcomingTasksTable(page, days);
        });
    }

    public static void refreshUpcomingTasksTable(UpcomingTasksPage page, int days) {
        List<model.Task> upcomingTasks = dao.TaskDAO.getUpcomingTasks(days);

        page.getTableModel().setRowCount(0);

        for (model.Task task : upcomingTasks) {
            String projectName = task.getProject() != null ? task.getProject().getName() : "None";
            String deadline = task.getDeadline() != null ? task.getDeadline().toString() : "No deadline";

            page.getTableModel().addRow(new Object[] {
                    task.getTitle(),
                    task.getPriority(),
                    deadline,
                    projectName
            });
        }
    }
}
