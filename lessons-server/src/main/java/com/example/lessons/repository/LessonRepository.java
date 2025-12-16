package com.example.lessons.repository;

import org.springframework.data.jpa.repository.JpaRepository;

public interface LessonRepository extends JpaRepository<com.example.lessons.model.Lesson, Long> {
}