package org.example;

import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
public class TaskController {

    private final TaskService taskService;

    public TaskController (TaskService taskService)
    {
        this.taskService = taskService;
    }

    @PostMapping ("/post")
    public Task post(@RequestBody Task task)
    {
     return taskService.post(task);
    }

    @GetMapping ("/getAll")
    public List<Task> getAll()
    {
        return taskService.getAll();
    }

    @GetMapping ("/get/{id}")
    public Task getId(@PathVariable Integer id)
    {
        return taskService.getId(id);
    }

    @PutMapping ("/put/{id}")
    public Task put(@PathVariable Integer id,
                    @RequestBody Task task)
    {
        return taskService.put(id, task);
    }

    @DeleteMapping ("/delete/{id}")
    public String delete(@PathVariable Integer id)
    {
        return taskService.delete(id);
    }

    @PatchMapping ("/patch/{id}")
    public Task patch(@PathVariable Integer id,
                      @RequestBody Boolean completion)
    {
        return taskService.patch(id,completion);
    }

}
