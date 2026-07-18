
package com.example.demo.Controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

import java.util.List;

import com.example.demo.Dto.Coursedto;
import com.example.demo.Repository.EnrollmentRepository;
import com.example.demo.Service.CourseService;
import com.example.demo.Service.EnrollmentService;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.ui.Model;

@ExtendWith(MockitoExtension.class)
class InstructorControllerTest {

    @Mock
    private EnrollmentService enrollmentService;

    @Mock
    private EnrollmentRepository enrollmentRepository;

    @Mock
    private CourseService courseService;

    @Mock
    private Model model;

    @InjectMocks
    private InstructorController instructorController;

    @Test
    void testDashboard() {

        when(courseService.displayCourse()).thenReturn(List.of(new Coursedto()));
        when(enrollmentRepository.count()).thenReturn(5L);

        String view = instructorController.listCourses(model);

        assertEquals("instructor/dashboard", view);

        System.out.println("✓ Dashboard Test Passed");
    }

    @Test
    void testCreateForm() {

        String view = instructorController.createForm(model);

        assertEquals("instructor/create-course", view);

        System.out.println("✓ Create Form Test Passed");
    }

    @Test
    void testEditCourse() {

        Coursedto dto = new Coursedto();
        dto.setId(1L);

        when(courseService.displayCourse()).thenReturn(List.of(dto));

        String view = instructorController.edit(1L, model);

        assertEquals("instructor/create-course", view);

        System.out.println("✓ Edit Course Test Passed");
    }

    @Test
    void testSaveCourse() {

        Coursedto dto = new Coursedto();

        String view = instructorController.save(dto);

        verify(courseService).createCourse(dto);

        assertEquals("redirect:/instructor/course?success=created", view);

        System.out.println("✓ Save Course Test Passed");
    }

    @Test
    void testCourses() {

        when(courseService.displayCourse()).thenReturn(List.of(new Coursedto()));

        String view = instructorController.courses1(model);

        assertEquals("instructor/instructor-courses", view);

        System.out.println("✓ View Courses Test Passed");
    }

    @Test
    void testUpdateCourse() {

        Coursedto dto = new Coursedto();
        dto.setId(1L);

        String view = instructorController.update(dto);

        verify(courseService).updateCourse(1L, dto);

        assertEquals("redirect:/instructor/course?success=updated", view);

        System.out.println("✓ Update Course Test Passed");
    }

    @Test
    void testViewStudents() {

        when(enrollmentService.getStudentsByCourse(1L))
                .thenReturn(List.of());

        String view = instructorController.viewStudents(1L, model);

        assertEquals("instructor/course-students", view);

        System.out.println("✓ View Students Test Passed");
    }

}