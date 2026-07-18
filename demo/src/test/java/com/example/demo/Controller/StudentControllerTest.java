
package com.example.demo.Controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

import java.security.Principal;
import java.util.List;
import java.util.Optional;
import java.util.Set;

import com.example.demo.Dto.CourseProgressdto;
import com.example.demo.Dto.Coursedto;
import com.example.demo.Entity.Course;
import com.example.demo.Entity.User;
import com.example.demo.Repository.CourseRepository;
import com.example.demo.Repository.PaymentRepository;
import com.example.demo.Repository.UserRepository;
import com.example.demo.Service.CourseService;
import com.example.demo.Service.EmailService;
import com.example.demo.Service.EnrollmentService;
import com.example.demo.Service.LessonProgressService;
import com.example.demo.Service.LessonService;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.ui.Model;

@ExtendWith(MockitoExtension.class)
class StudentControllerTest {

    @Mock
    private CourseService courseService;

    @Mock
    private EnrollmentService enrollmentService;

    @Mock
    private UserRepository userRepository;

    @Mock
    private CourseRepository courseRepository;

    @Mock
    private LessonService lessonService;

    @Mock
    private LessonProgressService lessonProgressService;

    @Mock
    private EmailService emailService;

    @Mock
    private PaymentRepository paymentRepository;

    @Mock
    private Model model;

    @Mock
    private Principal principal;

    @InjectMocks
    private StudentController studentController;

    @Test
    void testStudentDashboard() {

        User user = new User();
        user.setEmail("student@gmail.com");

        CourseProgressdto progress = new CourseProgressdto();
        progress.setCompletedLessons(5);
        progress.setTotalLessons(10);

        when(principal.getName()).thenReturn("student@gmail.com");
        when(userRepository.findByEmail("student@gmail.com"))
                .thenReturn(Optional.of(user));
        when(lessonProgressService.getStudentProgress(user))
                .thenReturn(List.of(progress));

        String view = studentController.studentDashboard(model, principal);

        assertEquals("student/dashboard", view);

        System.out.println("✓ Student Dashboard Test Passed");
    }

    @Test
    void testBrowseCourses() {

        when(courseService.displayCourse())
                .thenReturn(List.of(new Coursedto()));

        String view = studentController.browseCourses(model);

        assertEquals("student/browse-courses", view);

        verify(courseService).displayCourse();

        System.out.println("✓ Browse Courses Test Passed");
    }

    @Test
    void testSearchCourse() {

        Coursedto dto = new Coursedto();

        when(courseService.searchCourse("Java"))
                .thenReturn(dto);

        String view = studentController.searchCourse("Java", model);

        assertEquals("student/browse-courses", view);

        verify(courseService).searchCourse("Java");

        System.out.println("✓ Search Course Test Passed");
    }

    @Test
    void testEnrollCourse() {

        User user = new User();

        when(principal.getName()).thenReturn("student@gmail.com");
        when(userRepository.findByEmail("student@gmail.com"))
                .thenReturn(Optional.of(user));

        String view = studentController.enrollCourse(1L, principal);

        verify(enrollmentService).enrollCourse(1L, user);

        assertEquals("redirect:/student/my-courses", view);

        System.out.println("✓ Enroll Course Test Passed");
    }

    @Test
    void testPaymentPage() {

        Course course = new Course();

        when(courseRepository.findById(1L))
                .thenReturn(Optional.of(course));

        String view = studentController.paymentPage(1L, model);

        assertEquals("student/payment", view);

        verify(courseRepository).findById(1L);

        System.out.println("✓ Payment Page Test Passed");
    }
@Test
void testProcessPayment() {

    User user = new User();
    user.setEmail("student@gmail.com");
    user.setName("John");

    Course course = new Course();
    course.setId(1L);
    course.setCourseName("Java Programming");
    course.setPrice(999.0);

    when(principal.getName()).thenReturn("student@gmail.com");
    when(userRepository.findByEmail("student@gmail.com"))
            .thenReturn(Optional.of(user));
    when(courseRepository.findById(1L))
            .thenReturn(Optional.of(course));

    String view = studentController.processPayment(
            1L,
            "UPI",
            principal);

    verify(paymentRepository).save(any());
    verify(enrollmentService).enrollCourse(1L, user);
    verify(emailService).sendEnrollmentEmail(
            user.getEmail(),
            course.getCourseName(),
            user.getName());

    assertEquals("redirect:/student/my-courses?paymentSuccess", view);

    System.out.println("✓ Process Payment Test Passed");
}

@Test
void testMyCourses() {

    User user = new User();

    when(principal.getName()).thenReturn("student@gmail.com");
    when(userRepository.findByEmail("student@gmail.com"))
            .thenReturn(Optional.of(user));

    when(enrollmentService.getMyCourses(user))
            .thenReturn(List.of());

    String view = studentController.myCourses(model, principal);

    assertEquals("student/my-courses", view);

    verify(enrollmentService).getMyCourses(user);

    System.out.println("✓ My Courses Test Passed");
}

@Test
void testViewCourse() {

    User user = new User();

    Course course = new Course();

    when(principal.getName()).thenReturn("student@gmail.com");
    when(userRepository.findByEmail("student@gmail.com"))
            .thenReturn(Optional.of(user));

    when(enrollmentService.getEnrolledCourse(1L, user))
            .thenReturn(course);

    when(lessonService.getLessonsByCourse(1L))
            .thenReturn(List.of());

    when(lessonProgressService.getCompletedLessonIds(user, 1L))
            .thenReturn(Set.of());

    String view = studentController.viewCourse(
            1L,
            principal,
            model);

    assertEquals("student/course-details", view);

    System.out.println("✓ View Course Test Passed");
}

@Test
void testCompleteLesson() {

    User user = new User();

    when(principal.getName()).thenReturn("student@gmail.com");
    when(userRepository.findByEmail("student@gmail.com"))
            .thenReturn(Optional.of(user));

    String view = studentController.completeLesson(
            5L,
            1L,
            principal);

    verify(lessonProgressService)
            .markCompleted(5L, user);

    assertEquals("redirect:/student/course/1", view);

    System.out.println("✓ Complete Lesson Test Passed");
}
}