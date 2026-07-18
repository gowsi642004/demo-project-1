package com.example.demo.ServiceImplementation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.modelmapper.ModelMapper;

import com.example.demo.Dto.Lessondto;
import com.example.demo.Entity.Course;
import com.example.demo.Entity.Lesson;
import com.example.demo.Repository.CourseRepository;
import com.example.demo.Repository.LessonRepository;

@ExtendWith(MockitoExtension.class)
class LessonServiceImplTest {

    @Mock
    private CourseRepository courseRepository;

    @Mock
    private LessonRepository lessonRepository;

    @Mock
    private ModelMapper modelMapper;

    @InjectMocks
    private LessonServiceImpl lessonService;

    private Course course;
    private Lesson lesson;
    private Lessondto inputDto;

    @BeforeEach
    void setUp() {
        course = new Course();
        course.setId(1L);
        course.setCourseName("Spring Boot Basics");

        lesson = new Lesson();
        lesson.setId(10L);
        lesson.setTitle("Intro Lesson");
        lesson.setContent("Lesson content");
        lesson.setCourse(course);

        inputDto = new Lessondto();
        inputDto.setCourseId(1L);
        inputDto.setTitle("Intro Lesson");
        inputDto.setContent("Lesson content");
    }

    @Test
    void createLesson_shouldSaveLessonAndReturnDto() {
        Lessondto expectedDto = new Lessondto();
        expectedDto.setId(10L);
        expectedDto.setTitle("Intro Lesson");
        expectedDto.setCourseId(1L);

        when(courseRepository.findById(1L)).thenReturn(Optional.of(course));
        when(lessonRepository.save(any(Lesson.class))).thenReturn(lesson);
        when(modelMapper.map(lesson, Lessondto.class)).thenReturn(expectedDto);

        Lessondto result = lessonService.createLesson(inputDto);

        assertNotNull(result);
        assertEquals("Intro Lesson", result.getTitle());
        assertEquals(1L, result.getCourseId());
        verify(lessonRepository).save(any(Lesson.class));
    }

    @Test
    void getLessonById_shouldReturnDtoWithCourseId() {
        Lessondto expectedDto = new Lessondto();
        expectedDto.setId(10L);
        expectedDto.setTitle("Intro Lesson");
        expectedDto.setCourseId(1L);

        when(lessonRepository.findById(10L)).thenReturn(Optional.of(lesson));
        when(modelMapper.map(lesson, Lessondto.class)).thenReturn(expectedDto);

        Lessondto result = lessonService.getLessonById(10L);

        assertNotNull(result);
        assertEquals(10L, result.getId());
        assertEquals(1L, result.getCourseId());
    }

    @Test
    void getLessonsByCourseId_shouldReturnMappedDtos() {
        Lesson secondLesson = new Lesson();
        secondLesson.setId(11L);
        secondLesson.setTitle("Second Lesson");
        secondLesson.setContent("More content");
        secondLesson.setCourse(course);

        Lessondto dto1 = new Lessondto();
        dto1.setId(10L);
        dto1.setTitle("Intro Lesson");

        Lessondto dto2 = new Lessondto();
        dto2.setId(11L);
        dto2.setTitle("Second Lesson");

        when(lessonRepository.findByCourseId(1L)).thenReturn(List.of(lesson, secondLesson));
        when(modelMapper.map(lesson, Lessondto.class)).thenReturn(dto1);
        when(modelMapper.map(secondLesson, Lessondto.class)).thenReturn(dto2);

        List<Lessondto> result = lessonService.getLessonsByCourseId(1L);

        assertEquals(2, result.size());
        assertEquals("Intro Lesson", result.get(0).getTitle());
        assertEquals("Second Lesson", result.get(1).getTitle());
    }

    @Test
    void updateLesson_shouldUpdateLessonAndReturnDto() {
        Lessondto updatedDto = new Lessondto();
        updatedDto.setTitle("Updated Lesson");
        updatedDto.setContent("Updated content");

        when(lessonRepository.findById(10L)).thenReturn(Optional.of(lesson));
        when(lessonRepository.save(lesson)).thenReturn(lesson);
        when(modelMapper.map(lesson, Lessondto.class)).thenReturn(updatedDto);

        Lessondto result = lessonService.updateLesson(10L, updatedDto);

        assertNotNull(result);
        assertEquals("Updated Lesson", result.getTitle());
        assertEquals("Updated content", result.getContent());
    }

    @Test
    void deleteLesson_shouldCallRepositoryDeleteById() {
        lessonService.deleteLesson(10L);

        verify(lessonRepository).deleteById(10L);
    }
}

