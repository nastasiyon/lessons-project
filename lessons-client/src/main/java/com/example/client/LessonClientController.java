package com.example.client;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import org.springframework.http.*;
import org.springframework.web.client.RestTemplate;

import java.util.Arrays;

public class LessonClientController {

    @FXML private TableView<Lesson> tableView;
    @FXML private TableColumn<Lesson, Long> idColumn;
    @FXML private TableColumn<Lesson, String> subjectColumn;
    @FXML private TableColumn<Lesson, String> teacherColumn;
    @FXML private TableColumn<Lesson, String> weekdayColumn;

    @FXML private TextField subjectField;
    @FXML private TextField teacherField;
    @FXML private TextField weekdayField;

    private final RestTemplate restTemplate = new RestTemplate();
    private final String API_URL = "http://localhost:8080/api/lessons";

    @FXML
    private void initialize() {
        // Привязка колонок к свойствам модели Lesson
        idColumn.setCellValueFactory(cellData -> cellData.getValue().idProperty().asObject());
        subjectColumn.setCellValueFactory(cellData -> cellData.getValue().subjectProperty());
        teacherColumn.setCellValueFactory(cellData -> cellData.getValue().teacherProperty());
        weekdayColumn.setCellValueFactory(cellData -> cellData.getValue().weekdayProperty());

        loadLessons();
    }

    private void loadLessons() {
        try {
            ResponseEntity<Lesson[]> response = restTemplate.getForEntity(API_URL, Lesson[].class);
            Lesson[] lessons = response.getBody();
            ObservableList<Lesson> data = FXCollections.observableArrayList(
                    lessons != null ? Arrays.asList(lessons) : FXCollections.emptyObservableList()
            );
            tableView.setItems(data);
        } catch (Exception e) {
            System.out.println("Ошибка загрузки данных: " + e.getMessage());
            e.printStackTrace();
        }
    }

    @FXML
    private void addLesson() {
        Lesson lesson = new Lesson();
        lesson.setSubject(subjectField.getText().trim());
        lesson.setTeacher(teacherField.getText().trim());
        lesson.setWeekday(weekdayField.getText().trim());

        if (lesson.getSubject().isEmpty() || lesson.getTeacher().isEmpty() || lesson.getWeekday().isEmpty()) {
            System.out.println("Заполните все поля!");
            return;
        }

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        HttpEntity<Lesson> entity = new HttpEntity<>(lesson, headers);

        try {
            restTemplate.postForEntity(API_URL, entity, Lesson.class);
            loadLessons();
            clearFields();
        } catch (Exception e) {
            System.out.println("Ошибка добавления: " + e.getMessage());
            e.printStackTrace();
        }
    }

    @FXML
    private void updateLesson() {
        Lesson selected = tableView.getSelectionModel().getSelectedItem();
        if (selected == null) {
            System.out.println("Выберите занятие для обновления!");
            return;
        }

        selected.setSubject(subjectField.getText().trim());
        selected.setTeacher(teacherField.getText().trim());
        selected.setWeekday(weekdayField.getText().trim());

        try {
            restTemplate.put(API_URL + "/" + selected.getId(), selected);
            loadLessons();
            clearFields();
        } catch (Exception e) {
            System.out.println("Ошибка обновления: " + e.getMessage());
            e.printStackTrace();
        }
    }

    @FXML
    private void deleteLesson() {
        Lesson selected = tableView.getSelectionModel().getSelectedItem();
        if (selected == null) {
            System.out.println("Выберите занятие для удаления!");
            return;
        }

        try {
            restTemplate.delete(API_URL + "/" + selected.getId());
            loadLessons();
        } catch (Exception e) {
            System.out.println("Ошибка удаления: " + e.getMessage());
            e.printStackTrace();
        }
    }

    @FXML
    private void selectLesson() {
        Lesson selected = tableView.getSelectionModel().getSelectedItem();
        if (selected != null) {
            subjectField.setText(selected.getSubject());
            teacherField.setText(selected.getTeacher());
            weekdayField.setText(selected.getWeekday());
        }
    }

    private void clearFields() {
        subjectField.clear();
        teacherField.clear();
        weekdayField.clear();
        tableView.getSelectionModel().clearSelection();
    }
}