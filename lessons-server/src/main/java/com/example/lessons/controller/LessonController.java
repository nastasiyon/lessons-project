package com.example.lessons.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class LessonController {

    @Autowired
    private com.example.lessons.repository.LessonRepository repository;

    @GetMapping("/")
    public String list(Model model) {
        model.addAttribute("lessons", repository.findAll());
        return "list";
    }

    @GetMapping("/new")
    @PreAuthorize("hasRole('ADMIN')")
    public String showCreateForm(Model model) {
        model.addAttribute("lesson", new com.example.lessons.model.Lesson());
        return "form";
    }

    @PostMapping("/save")
    @PreAuthorize("hasRole('ADMIN')")
    public String save(@ModelAttribute com.example.lessons.model.Lesson lesson) {
        repository.save(lesson);
        return "redirect:/";
    }

    @GetMapping("/edit/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public String showEditForm(@PathVariable Long id, Model model) {
        com.example.lessons.model.Lesson lesson = repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid lesson Id:" + id));
        model.addAttribute("lesson", lesson);
        return "form";
    }

    @GetMapping("/delete/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public String delete(@PathVariable Long id) {
        repository.deleteById(id);
        return "redirect:/";
    }
}