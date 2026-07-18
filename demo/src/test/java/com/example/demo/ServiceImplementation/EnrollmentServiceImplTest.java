package com.example.demo.ServiceImplementation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.modelmapper.ModelMapper;

import com.example.demo.Dto.Enrollmentdto;
import com.example.demo.Dto.StudentCoursedto;
import com.example.demo.Entity.Course;
import com.example.demo.Entity.Enrollment;
import com.example.demo.Entity.User;
import com.example.demo.Exception.ResourceAlreadyExist;
import com.example.demo.Repository.CourseRepository;
import com.example.demo.Repository.EnrollmentRepository;
import com.example.demo.Service.EmailService;

@ExtendWith(MockitoExtension.class)
class EnrollmentServiceImplTest {

    @Mock
    private EnrollmentRepository enrollmentRepository;

    @Mock
    private CourseRepository courseRepository;

    @Mock
    private ModelMapper modelMapper;

    @Mock
    private EmailService emailService;

    @InjectMocks
    private EnrollmentServiceImpl enrollmentService;

    private Course course;
    private User user;
    private Enrollment enrollment;

    @BeforeEach
    void setUp() {
        course = new Course();
        course.setId(1L);
        course.setCourseName("Spring Boot Basics");
        course.setDescription("Intro course");
        course.setDuration("4 weeks");
        course.setMediaUrl("https://example.com/course");
        course.setApproved(true);

        user = new User();
        user.setId(2L);
        user.setName("Alice");
        user.setEmail("alice@example.com");

        enrollment = new Enrollment();
        enrollment.setId(10L);
        enrollment.setUser(user);
        enrollment.setCourse(course);
        enrollment.setEnrolledAt(LocalDateTime.now());
    }

    @Test
    void getStudentsByCourse_shouldReturnEnrollmentDtos() {
        Enrollmentdto dto = new Enrollmentdto();
        dto.setCourseId(1L);
        dto.setCourseTitle("Spring Boot Basics");
        dto.setStudentName("Alice");
        dto.setStudentEmail("alice@example.com");
        dto.setEnrolledAt(enrollment.getEnrolledAt());

        when(courseRepository.findById(1L)).thenReturn(Optional.of(course));
        when(enrollmentRepository.findByCourse(course)).thenReturn(List.of(enrollment));

        List<Enrollmentdto> result = enrollmentService.getStudentsByCourse(1L);

        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals("Alice", result.get(0).getStudentName());
        assertEquals("Spring Boot Basics", result.get(0).getCourseTitle());
    }

    @Test
    void enrollCourse_shouldSaveEnrollmentAndSendEmail() {
        when(courseRepository.findById(1L)).thenReturn(Optional.of(course));
        when(enrollmentRepository.existsByUserAndCourse(user, course)).thenReturn(false);

        enrollmentService.enrollCourse(1L, user);

        verify(enrollmentRepository).save(org.mockito.ArgumentMatchers.any(Enrollment.class));
        verify(emailService).sendEnrollmentEmail("alice@example.com", "Alice", "Spring Boot Basics");
    }

    @Test
    void enrollCourse_shouldThrowWhenCourseNotApproved() {
        course.setApproved(false);
        when(courseRepository.findById(1L)).thenReturn(Optional.of(course));

        RuntimeException exception = assertThrows(RuntimeException.class, () -> enrollmentService.enrollCourse(1L, user));

        assertEquals("Course is not approved yet", exception.getMessage());
    }

    @Test
    void enrollCourse_shouldThrowWhenAlreadyEnrolled() {
        when(courseRepository.findById(1L)).thenReturn(Optional.of(course));
        when(enrollmentRepository.existsByUserAndCourse(user, course)).thenReturn(true);

        ResourceAlreadyExist exception = assertThrows(ResourceAlreadyExist.class, () -> enrollmentService.enrollCourse(1L, user));

        assertEquals("Enrollment : The field value course is already exist", exception.getMessage());
    }

    @Test
    void getStudentEnrollments_shouldReturnMappedDtos() {
        Enrollmentdto dto = new Enrollmentdto();
        dto.setCourseId(1L);
        dto.setStudentName("Alice");

        when(enrollmentRepository.findByUser(user)).thenReturn(List.of(enrollment));
        when(modelMapper.map(enrollment, Enrollmentdto.class)).thenReturn(dto);

        List<Enrollmentdto> result = enrollmentService.getStudentEnrollments(user);

        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals("Alice", result.get(0).getStudentName());
    }

    @Test
    void getMyCourses_shouldReturnStudentCourseDtos() {
        StudentCoursedto dto = new StudentCoursedto();
        dto.setCourseId(1L);
        dto.setCourseName("Spring Boot Basics");

        when(enrollmentRepository.findByUser(user)).thenReturn(List.of(enrollment));

        List<StudentCoursedto> result = enrollmentService.getMyCourses(user);

        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals("Spring Boot Basics", result.get(0).getCourseName());
    }

    @Test
    void getEnrolledCourse_shouldReturnCourseWhenEnrollmentExists() {
        when(enrollmentRepository.findByUserAndCourse_Id(user, 1L)).thenReturn(Optional.of(enrollment));

        Course result = enrollmentService.getEnrolledCourse(1L, user);

        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertEquals("Spring Boot Basics", result.getCourseName());
    }
}

