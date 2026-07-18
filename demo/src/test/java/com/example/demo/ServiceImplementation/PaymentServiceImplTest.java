package com.example.demo.ServiceImplementation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.example.demo.Entity.Course;
import com.example.demo.Entity.Payment;
import com.example.demo.Entity.User;
import com.example.demo.Repository.CourseRepository;
import com.example.demo.Repository.PaymentRepository;

@ExtendWith(MockitoExtension.class)
class PaymentServiceImplTest {

    @Mock
    private CourseRepository courseRepository;

    @Mock
    private PaymentRepository paymentRepository;

    @InjectMocks
    private PaymentServiceImpl paymentService;

    private Course course;
    private User user;

    @BeforeEach
    void setUp() {
        course = new Course();
        course.setId(1L);
        course.setCourseName("Spring Boot Basics");
        course.setPrice(49.99);

        user = new User();
        user.setId(2L);
        user.setName("Alice");
        user.setEmail("alice@example.com");
    }

    @Test
    void makePayment_shouldCreatePaymentWithSuccessStatus() {
        Payment savedPayment = new Payment();
        savedPayment.setId(10L);
        savedPayment.setCourse(course);
        savedPayment.setUser(user);
        savedPayment.setAmount(course.getPrice());
        savedPayment.setPaymentMethod("CARD");
        savedPayment.setPaymentStatus("SUCCESS");

        when(courseRepository.findById(1L)).thenReturn(Optional.of(course));
        when(paymentRepository.save(org.mockito.ArgumentMatchers.any(Payment.class))).thenReturn(savedPayment);

        Payment result = paymentService.makePayment(1L, user, "CARD");

        assertNotNull(result);
        assertEquals("SUCCESS", result.getPaymentStatus());
        assertEquals("CARD", result.getPaymentMethod());
        assertEquals(course.getPrice(), result.getAmount());
        verify(paymentRepository).save(org.mockito.ArgumentMatchers.any(Payment.class));
    }

    @Test
    void makePayment_shouldThrowWhenCourseNotFound() {
        when(courseRepository.findById(99L)).thenReturn(Optional.empty());

        RuntimeException exception = assertThrows(RuntimeException.class,
                () -> paymentService.makePayment(99L, user, "CARD"));

        assertEquals("Course not found", exception.getMessage());
    }
}

