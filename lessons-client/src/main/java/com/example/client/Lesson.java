package com.example.client;

import javafx.beans.property.*;

public class Lesson {
    private final LongProperty id = new SimpleLongProperty();
    private final StringProperty subject = new SimpleStringProperty();
    private final StringProperty teacher = new SimpleStringProperty();
    private final StringProperty weekday = new SimpleStringProperty();

    public Lesson() {}

    // Property методы
    public LongProperty idProperty() { return id; }
    public StringProperty subjectProperty() { return subject; }
    public StringProperty teacherProperty() { return teacher; }
    public StringProperty weekdayProperty() { return weekday; }

    // Геттеры и сеттеры
    public long getId() { return id.get(); }
    public void setId(long id) { this.id.set(id); }

    public String getSubject() { return subject.get(); }
    public void setSubject(String subject) { this.subject.set(subject); }

    public String getTeacher() { return teacher.get(); }
    public void setTeacher(String teacher) { this.teacher.set(teacher); }

    public String getWeekday() { return weekday.get(); }
    public void setWeekday(String weekday) { this.weekday.set(weekday); }
}