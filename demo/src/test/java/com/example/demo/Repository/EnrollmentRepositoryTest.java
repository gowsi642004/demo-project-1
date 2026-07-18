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
import com.example.demo.Entity.Enrollment;
import com.example.demo.Entity.Role;
import com.example.demo.Entity.User;

@DataJpaTest
@ActiveProfiles("test")
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.ANY)
class EnrollmentRepositoryTest {

    @Autowired
    private EnrollmentRepository enrollmentRepository;

    @Autowired
    private CourseRepository courseRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RoleRepository roleRepository;

    private User user;
    private Course course;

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

        course = new Course();
        course.setCourseName("Spring Boot Basics");
        course.setDescription("Intro course");
        course.setDuration("4 weeks");
        course.setMediaUrl("https://example.com/spring.mp4");
        course.setPrice(99.0);
        course.setApproved(true);
        course = courseRepository.save(course);

        Enrollment enrollment = new Enrollment();
        enrollment.setUser(user);
        enrollment.setCourse(course);
        enrollment.setEnrolledAt(LocalDateTime.now());
        enrollmentRepository.save(enrollment);
    }

    @Test
    void testExistsByUserAndCourse() {
        assertTrue(enrollmentRepository.existsByUserAndCourse(user, course));
    }

    @Test
    void testFindByUserAndCourseId() {
        Optional<Enrollment> foundEnrollment = enrollmentRepository.findByUserAndCourse_Id(user, course.getId());

        assertTrue(foundEnrollment.isPresent());
        assertEquals(course.getId(), foundEnrollment.get().getCourse().getId());
    }

    @Test
    void testFindByUserAndCourse() {
        List<Enrollment> userEnrollments = enrollmentRepository.findByUser(user);
        List<Enrollment> courseEnrollments = enrollmentRepository.findByCourse(course);

        assertFalse(userEnrollments.isEmpty());
        assertFalse(courseEnrollments.isEmpty());
        assertEquals(1, enrollmentRepository.countByUser(user));
    }
}
