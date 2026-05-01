package com.motiur.service;

// In imports ki wajah se hi red lines aa rahi thi
import com.motiur.entity.Project;
import com.motiur.entity.Task;
import com.motiur.repo.ProjectRepository;
import com.motiur.repo.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ProjectService {

    @Autowired
    private ProjectRepository projectRepository;

    @Autowired
    private TaskRepository taskRepository;

    // 1. Naya project create karne ke liye
    public Project createProject(Project project) {
        return projectRepository.save(project);
    }

    // 2. Saare projects fetch karne ke liye (Dashboard ke liye)
    public List<Project> getAllProjects() {
        return projectRepository.findAll();
    }

    // 3. Kisi specific project ko ID se dhundne ke liye
    public Project getProjectById(Long id) {
        return projectRepository.findById(id).orElse(null);
    }

    // 4. Nayi task assign karne ke liye
    public Task assignTask(Task task) {
        return taskRepository.save(task);
    }

    // 5. User ke basis par tasks dhundne ke liye
    public List<Task> getTasksByUser(String username) {
        // Is method ko TaskRepository mein define karna zaroori hai
        return taskRepository.findByAssignedToUsername(username);
    }
}