package com.example.demo.ServiceImplementation;
import java.time.LocalDateTime;
import java.util.UUID;
import org.springframework.stereotype.Service;
import com.example.demo.Entity.Course;
import com.example.demo.Entity.Payment;
import com.example.demo.Entity.User;
import com.example.demo.Repository.CourseRepository;
import com.example.demo.Repository.PaymentRepository;
import com.example.demo.Service.PaymentService;
import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class PaymentServiceImpl implements PaymentService {

    private final CourseRepository courseRepository;
    private final PaymentRepository paymentRepository;
    
@Override
    public Payment makePayment(Long courseId, User user, String paymentMethod) {

         Course course = courseRepository.findById(courseId)  .orElseThrow(() -> new RuntimeException("Course not found"));

    Payment payment = new Payment();

    payment.setCourse(course);
    payment.setUser(user);
    payment.setAmount(course.getPrice());
    payment.setPaymentMethod(paymentMethod);
    payment.setPaymentStatus("SUCCESS");
    payment.setPaymentDate(LocalDateTime.now());
    payment.setTransactionId(
            "TXN-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase()
    );

    return paymentRepository.save(payment);
    }


    
}
