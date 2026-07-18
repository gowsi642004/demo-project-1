
package com.example.demo.Controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

import java.util.List;

import com.example.demo.Dto.Lessondto;
import com.example.demo.Service.CourseService;
import com.example.demo.Service.LessonService;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.ui.Model;

@ExtendWith(MockitoExtension.class)
class LessonControllerTest {

    @Mock
    private LessonService lessonService;

    @Mock
    private CourseService courseService;

    @Mock
    private Model model;

    @InjectMocks
    private LessonController lessonController;

    @Test
    void testManageLessons() {

        when(courseService.displayCourse()).thenReturn(List.of());

        String view = lessonController.manageLessons(model);

        assertEquals("instructor/manage-lessons", view);

        System.out.println("✓ Manage Lessons Test Passed");
    }

    @Test
    void testShowLessons() {

        when(lessonService.getLessonsByCourseId(1L))
                .thenReturn(List.of());

        String view = lessonController.showLessons(1L, model);

        assertEquals("instructor/instructor-lessons", view);

        verify(lessonService).getLessonsByCourseId(1L);

        System.out.println("✓ Show Lessons Test Passed");
    }

    @Test
    void testAddLessonForm() {

        String view = lessonController.addLessonForm(1L, model);

        assertEquals("instructor/lesson-form", view);

        System.out.println("✓ Add Lesson Form Test Passed");
    }

    @Test
    void testEditLesson() {

        Lessondto dto = new Lessondto();
        dto.setId(1L);

        when(lessonService.getLessonById(1L))
                .thenReturn(dto);

        String view = lessonController.editLesson(1L, model);

        assertEquals("instructor/lesson-form", view);

        verify(lessonService).getLessonById(1L);

        System.out.println("✓ Edit Lesson Test Passed");
    }

    @Test
    void testSaveLesson() {

        Lessondto dto = new Lessondto();
        dto.setCourseId(1L);

        String view = lessonController.saveLesson(dto);

        verify(lessonService).createLesson(dto);

        assertEquals("redirect:/instructor/lessons/course/1", view);

        System.out.println("✓ Save Lesson Test Passed");
    }

    @Test
    void testUpdateLesson() {

        Lessondto dto = new Lessondto();
        dto.setId(1L);
        dto.setCourseId(1L);

        String view = lessonController.updateLesson(dto);

        verify(lessonService).updateLesson(1L, dto);

        assertEquals("redirect:/instructor/lessons/course/1", view);

        System.out.println("✓ Update Lesson Test Passed");
    }

    @Test
    void testDeleteLesson() {

        String view = lessonController.deleteLesson(1L, 1L);

        verify(lessonService).deleteLesson(1L);

        assertEquals("redirect:/instructor/lessons/course/1", view);

        System.out.println("✓ Delete Lesson Test Passed");
    }

}