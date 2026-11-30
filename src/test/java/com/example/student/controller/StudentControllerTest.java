package com.example.student.controller;

import com.example.student.student.controller.StudentController;
import com.example.student.student.dto.StudentRequest;
import com.example.student.student.dto.StudentUpdateRequest;
import com.example.student.student.service.StudentService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class StudentControllerTest {

    @Mock
    private StudentService studentService;

    @InjectMocks
    private StudentController studentController;

    // 1. Ручка получения всех студентов
    @Test
    @DisplayName("GET /api/v1/student")
    void testFindAll() {
        studentController.findAll();

        // Проверяем, что контроллер дернул сервис
        verify(studentService).findAll();
    }

    // 2. Ручка поиска студента по ID
    @Test
    @DisplayName("GET /api/v1/student/{id}")
    void testFindById() {
        Long id = 1L;

        studentController.findStudentById(id);

        verify(studentService).findById(id);
    }

    // 3. Ручка получения полной инфы по ID
    @Test
    @DisplayName("GET /api/v1/student/info/{id}")
    void testGetFullInfoById() {
        Long id = 1L;

        studentController.getFullInfoById(id);

        verify(studentService).findById(id);
    }

    // 4. Ручка создания студента
    @Test
    @DisplayName("POST /api/v1/student/save")
    void testCreateStudent() {
        StudentRequest request = new StudentRequest();

        studentController.createStudent(request);

        verify(studentService).save(request);
    }

    // 5. Ручка обновления студента
    @Test
    @DisplayName("PUT /api/v1/student/{id}")
    void testUpdateStudent() {
        Long id = 1L;
        StudentUpdateRequest request = new StudentUpdateRequest();

        studentController.updateStudent(id, request);

        verify(studentService).update(id, request);
    }

    // 6. Ручка удаления студента
    @Test
    @DisplayName("DELETE /api/v1/student/{id}")
    void testDeleteStudentById() {
        Long id = 1L;

        studentController.deleteStudentById(id);

        verify(studentService).deleteById(id);
    }
}
