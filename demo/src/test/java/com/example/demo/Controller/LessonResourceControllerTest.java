package com.example.demo.Controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

import com.example.demo.Dto.Lessondto;
import com.example.demo.Service.LessonResourceService;
import com.example.demo.Service.LessonService;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import org.springframework.ui.Model;

import java.util.List;

@ExtendWith(MockitoExtension.class)
class LessonResourceControllerTest {

    @Mock
    private LessonResourceService lessonResourceService;

    @Mock
    private LessonService lessonService;

    @Mock
    private Model model;

    @InjectMocks
    private LessonResourceController lessonResourceController;

    @Test
    void testViewResources() {

        Long lessonId = 1L;

        Lessondto lesson = new Lessondto();
        lesson.setCourseId(10L);

        when(lessonResourceService.getResourcesByLesson(lessonId))
                .thenReturn(List.of());

        when(lessonService.getLessonById(lessonId))
                .thenReturn(lesson);

        String view =
                lessonResourceController.viewResources(lessonId, model);

        assertEquals("instructor/lesson-resources", view);

        verify(model).addAttribute("resources", List.of());
        verify(model).addAttribute("lessonId", lessonId);
        verify(model).addAttribute("courseId", 10L);

        System.out.println("✅ testViewResources PASSED");
    }

    @Test
    void testShowUploadForm() {

        Long lessonId = 5L;

        String view =
                lessonResourceController.showUploadForm(lessonId, model);

        assertEquals("instructor/lesson-form-resource", view);

        verify(model).addAttribute("lessonId", lessonId);

        System.out.println("✅ testShowUploadForm PASSED");
    }

    @Test
    void testUploadResource() {

        Long lessonId = 2L;

        String view =
                lessonResourceController.uploadResource(
                        lessonId,
                        "https://uploadcare.com/file.pdf");

        verify(lessonResourceService)
                .saveUploadcareFile(
                        lessonId,
                        "https://uploadcare.com/file.pdf");

        assertEquals(
                "redirect:/instructor/resources/lesson/2",
                view);

        System.out.println("✅ testUploadResource PASSED");
    }

    @Test
    void testDeleteResource() {

        Long resourceId = 1L;
        Long lessonId = 5L;

        String view =
                lessonResourceController.deleteResource(
                        resourceId,
                        lessonId);

        verify(lessonResourceService).deleteResource(resourceId);

        assertEquals(
                "redirect:/instructor/resources/lesson/5",
                view);

        System.out.println("✅ testDeleteResource PASSED");
    }

}