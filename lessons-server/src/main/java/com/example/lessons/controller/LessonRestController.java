package com.example.lessons.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/lessons")
public class LessonRestController {

    @Autowired
    private com.example.lessons.repository.LessonRepository repository;

    @GetMapping
    public List<com.example.lessons.model.Lesson> getAll() {
        return repository.findAll();
    }

    @PostMapping
    public com.example.lessons.model.Lesson create(@RequestBody com.example.lessons.model.Lesson lesson) {
        return repository.save(lesson);
    }

    @PutMapping("/{id}")
    public ResponseEntity<com.example.lessons.model.Lesson> update(@PathVariable Long id, @RequestBody com.example.lessons.model.Lesson updatedLesson) {
        return repository.findById(id)
                .map(lesson -> {
                    lesson.setSubject(updatedLesson.getSubject());
                    lesson.setTeacher(updatedLesson.getTeacher());
                    lesson.setWeekday(updatedLesson.getWeekday());
                    return ResponseEntity.ok(repository.save(lesson));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        repository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}