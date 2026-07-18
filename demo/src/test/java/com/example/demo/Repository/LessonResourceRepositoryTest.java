package com.example.demo.Repository;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.ActiveProfiles;

import com.example.demo.Entity.Course;
import com.example.demo.Entity.Lesson;
import com.example.demo.Entity.LessonResource;

@DataJpaTest
@ActiveProfiles("test")
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.ANY)
class LessonResourceRepositoryTest {

    @Autowired
    private LessonResourceRepository lessonResourceRepository;

    @Autowired
    private LessonRepository lessonRepository;

    @Autowired
    private CourseRepository courseRepository;

    @BeforeEach
    void setUp() {
        Course course = new Course();
        course.setCourseName("Spring Boot Basics");
        course.setDescription("Intro course");
        course.setDuration("4 weeks");
        course.setMediaUrl("https://example.com/spring.mp4");
        course.setPrice(99.0);
        course.setApproved(true);
        course = courseRepository.save(course);

        Lesson lesson = new Lesson();
        lesson.setTitle("Intro Lesson");
        lesson.setContent("Hello world");
        lesson.setCourse(course);
        lesson = lessonRepository.save(lesson);

        LessonResource resource = new LessonResource();
        resource.setFileName("notes.pdf");
        resource.setFilePath("/files/notes.pdf");
        resource.setFileType("pdf");
        resource.setLesson(lesson);
        lessonResourceRepository.save(resource);
    }

    @Test
    void testFindByLessonId() {
        Lesson lesson = lessonRepository.findAll().get(0);
        List<LessonResource> resources = lessonResourceRepository.findByLessonId(lesson.getId());

        assertFalse(resources.isEmpty());
        assertEquals(1, resources.size());
        assertEquals("notes.pdf", resources.get(0).getFileName());
    }
}
