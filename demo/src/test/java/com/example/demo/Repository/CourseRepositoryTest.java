package com.example.demo.Repository;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.ActiveProfiles;

import com.example.demo.Entity.Course;

@DataJpaTest
@ActiveProfiles("test")
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.ANY)
class CourseRepositoryTest {

    @Autowired
    private CourseRepository courseRepository;

    @BeforeEach
    void setUp() {
        Course approvedCourse = new Course();
        approvedCourse.setCourseName("Spring Boot Basics");
        approvedCourse.setDescription("Intro course");
        approvedCourse.setDuration("4 weeks");
        approvedCourse.setMediaUrl("https://example.com/spring.mp4");
        approvedCourse.setPrice(99.0);
        approvedCourse.setApproved(true);
        courseRepository.save(approvedCourse);

        Course pendingCourse = new Course();
        pendingCourse.setCourseName("Advanced Java");
        pendingCourse.setDescription("Advanced course");
        pendingCourse.setDuration("6 weeks");
        pendingCourse.setMediaUrl("https://example.com/java.mp4");
        pendingCourse.setPrice(129.0);
        pendingCourse.setApproved(false);
        courseRepository.save(pendingCourse);
    }

    @Test
    void testFindByCourseName() {
        Optional<Course> foundCourse = courseRepository.findByCourseName("Spring Boot Basics");

        assertTrue(foundCourse.isPresent());
        assertEquals("Spring Boot Basics", foundCourse.get().getCourseName());
    }

    @Test
    void testFindByApprovedTrue() {
        List<Course> approvedCourses = courseRepository.findByApprovedTrue();

        assertFalse(approvedCourses.isEmpty());
        assertEquals(1, approvedCourses.size());
        assertTrue(approvedCourses.get(0).isApproved());
    }

    @Test
    void testCountByApprovedTrueAndFalse() {
        assertEquals(1, courseRepository.countByApprovedTrue());
        assertEquals(1, courseRepository.countByApprovedFalse());
    }
}
