package com.example.student.service;

import com.example.student.student.exception.EntityNotFoundException;
import com.example.student.student.mapper.StudentMapper;
import com.example.student.student.repository.StudentRepository;
import com.example.student.student.service.impl.StudentServiceImpl;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Collections;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class StudentServiceImplTest {

    @Mock
    private StudentRepository studentRepository;

    @Mock
    private StudentMapper studentMapper;

    @InjectMocks
    private StudentServiceImpl studentService;


    @Test
    @DisplayName("1. findAll - вызов репозитория")
    void testFindAll() {
        when(studentRepository.findAll()).thenReturn(Collections.emptyList());

        studentService.findAll();

        verify(studentRepository).findAll();
    }


    @Test
    @DisplayName("2. deleteById - удаление по ID")
    void testDeleteById() {
        Long id = 1L;

        studentService.deleteById(id);

        verify(studentRepository).deleteById(id);
    }


    @Test
    @DisplayName("3. findById - студент не найден")
    void testFindByIdNotFound() {
        Long id = 1L;
        when(studentRepository.findById(id)).thenReturn(Optional.empty());

        assertThrows(EntityNotFoundException.class, () -> studentService.findById(id));

        verify(studentRepository).findById(id);
    }
}
