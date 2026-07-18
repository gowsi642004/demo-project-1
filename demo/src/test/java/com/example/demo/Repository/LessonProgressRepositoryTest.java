package com.example.demo.Repository;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.ActiveProfiles;

import com.example.demo.Entity.Course;
import com.example.demo.Entity.Lesson;
import com.example.demo.Entity.LessonProgress;
import com.example.demo.Entity.Role;
import com.example.demo.Entity.User;

@DataJpaTest
@ActiveProfiles("test")
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.ANY)
class LessonProgressRepositoryTest {

    @Autowired
    private LessonProgressRepository lessonProgressRepository;

    @Autowired
    private LessonRepository lessonRepository;

    @Autowired
    private CourseRepository courseRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RoleRepository roleRepository;

    private User user;
    private Lesson lesson;

    @BeforeEach
    void setUp() {
        Role role = new Role();
        role.setName("ROLE_STUDENT");
        role = roleRepository.save(role);

        user = new User();
        user.setName("Alice");
        user.setEmail("alice@example.com");
        user.setPassword("123456");
        user.getRoles().add(role);
        user = userRepository.save(user);

        Course course = new Course();
        course.setCourseName("Spring Boot Basics");
        course.setDescription("Intro course");
        course.setDuration("4 weeks");
        course.setMediaUrl("https://example.com/spring.mp4");
        course.setPrice(99.0);
        course.setApproved(true);
        course = courseRepository.save(course);

        lesson = new Lesson();
        lesson.setTitle("Intro Lesson");
        lesson.setContent("Hello world");
        lesson.setCourse(course);
        lesson = lessonRepository.save(lesson);

        LessonProgress progress = new LessonProgress();
        progress.setLesson(lesson);
        progress.setUser(user);
        progress.setCompleted(true);
        progress.setCompletedAt(LocalDateTime.now());
        lessonProgressRepository.save(progress);
    }

    @Test
    void testExistsByLessonAndUser() {
        assertTrue(lessonProgressRepository.existsByLessonAndUser(lesson, user));
    }

    @Test
    void testFindByLessonAndUser() {
        Optional<LessonProgress> foundProgress = lessonProgressRepository.findByLessonAndUser(lesson, user);

        assertTrue(foundProgress.isPresent());
        assertTrue(foundProgress.get().isCompleted());
    }

    @Test
    void testCountAndFindByCourse() {
        long completedCount = lessonProgressRepository.countByUserAndCompletedTrue(user);
        long completedForCourse = lessonProgressRepository.countByUserAndLesson_CourseAndCompletedTrue(user, lesson.getCourse());
        List<LessonProgress> completedLessons = lessonProgressRepository.findByUserAndLesson_Course_IdAndCompletedTrue(user, lesson.getCourse().getId());

        assertEquals(1, completedCount);
        assertEquals(1, completedForCourse);
        assertFalse(completedLessons.isEmpty());
    }
}
