package org.example;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskService {

    private final TaskRepository taskRepository;

    public TaskService (TaskRepository taskRepository)
    {
    this.taskRepository = taskRepository;
    }

    public Task post(Task task)
    {
        return taskRepository.save(task);
    }

    public List<Task> getAll()
    {
        return taskRepository.findAll();
    }

    public Task getId(Integer id)
    {
        return taskRepository.findById(id).orElse(null);
    }

    public Task put(Integer id , Task task)
    {
        Task t1 = taskRepository.findById(id).orElse(null);

        if(t1 == null)
        {
            return null;
        }

        t1.setName(task.getName());
        t1.setTask(task.getTask());
        t1.setDescription(task.getDescription());
        t1.setCompletion(task.getCompletion());

        return taskRepository.save(t1);
    }

    public String delete(Integer id)
    {
        Task t1 = taskRepository.findById(id).orElse(null);

        if(t1 == null)
        {
            return "not found";
        }

        taskRepository.deleteById(id);

        return "Deleted";

    }
    public Task patch(Integer id, boolean completion) {
        Task t1 = taskRepository.findById(id).orElse(null);

        if (t1 == null) {
            return null;
        }

        t1.setCompletion(completion);
        return taskRepository.save(t1);
    }
}
