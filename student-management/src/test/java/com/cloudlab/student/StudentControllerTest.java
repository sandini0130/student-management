
package com.cloudlab.student;

import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class StudentControllerTest {

    private final StudentRepository repository =
            mock(StudentRepository.class);

    private final StudentController controller =
            new StudentController(repository);

    @Test
    void shouldReturnAllStudents() {

        Student student = new Student();
        student.setName("Test Student");

        when(repository.findAll())
                .thenReturn(List.of(student));

        assertEquals(1, controller.getAllStudents().size());
        assertEquals("Test Student",
                controller.getAllStudents().get(0).getName());
    }

    @Test
    void shouldReturnNotFoundForMissingStudent() {

        when(repository.findById(99L))
                .thenReturn(Optional.empty());

        assertEquals(404,
                controller.getStudent(99L)
                        .getStatusCode().value());
    }

    @Test
    void shouldCreateStudent() {

        Student student = new Student();
        student.setName("Test Student");
        student.setEmail("test@example.com");

        when(repository.save(student))
                .thenReturn(student);

        assertEquals(201,
                controller.createStudent(student)
                        .getStatusCode().value());

        verify(repository).save(student);
    }
}
