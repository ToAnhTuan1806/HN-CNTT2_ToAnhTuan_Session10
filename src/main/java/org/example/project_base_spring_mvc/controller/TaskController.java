package org.example.project_base_spring_mvc.controller;

import jakarta.validation.Valid;
import org.example.project_base_spring_mvc.model.TaskItem;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Controller
@RequestMapping("/tasks")
public class TaskController {
    private List<TaskItem> taskList=new ArrayList<>();

    public TaskController() {
        TaskItem t1=new TaskItem();
        t1.setId(UUID.randomUUID().toString());
        t1.setTitle("Lam bai tap java");
        t1.setDeadline(LocalDate.now().plusDays(5));
        t1.setPriority("HIGH");

        TaskItem t2=new TaskItem();
        t2.setId(UUID.randomUUID().toString());
        t2.setTitle("Hoc Spring mvc");
        t2.setDeadline(LocalDate.now().plusDays(5));
        t2.setPriority("MEDIUM");

        taskList.add(t1);
        taskList.add(t2);
    }

    @GetMapping
    public String listTakes(Model model) {
        model.addAttribute("taskList",taskList);
        return "task-list";
    }

    @GetMapping("/add")
    public String showForm(Model model) {
        model.addAttribute("taskItem",new TaskItem());
        return "task-form";
    }

    @PostMapping("/add")
    public String addTask(@Valid @ModelAttribute("taskItem") TaskItem taskItem, BindingResult result, Model model) {
        if(result.hasErrors()){
            return "task-form";
        }
        taskItem.setId(UUID.randomUUID().toString());
        taskList.add(taskItem);
        return "redirect:/tasks";
    }
}
