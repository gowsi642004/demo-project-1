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

@DataJpaTest
@ActiveProfiles("test")
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.ANY)
class LessonRepositoryTest {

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
        lessonRepository.save(lesson);
    }

    @Test
    void testFindByCourseCourseName() {
        List<Lesson> lessons = lessonRepository.findByCourse_CourseName("Spring Boot Basics");

        assertFalse(lessons.isEmpty());
        assertEquals(1, lessons.size());
        assertEquals("Intro Lesson", lessons.get(0).getTitle());
    }

    @Test
    void testFindByCourseId() {
        Course course = courseRepository.findByCourseName("Spring Boot Basics").orElseThrow();
        List<Lesson> lessons = lessonRepository.findByCourseId(course.getId());

        assertFalse(lessons.isEmpty());
        assertEquals(1, lessons.size());
    }

    @Test
    void testCountByCourse() {
        Course course = courseRepository.findByCourseName("Spring Boot Basics").orElseThrow();
        long count = lessonRepository.countByCourse(course);

        assertEquals(1, count);
    }
}
