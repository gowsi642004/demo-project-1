

package com.example.demo.Service;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;



@ExtendWith(MockitoExtension.class)
class EmailServiceTest {

    @Mock
    private JavaMailSender mailSender;

    @InjectMocks
    private EmailService emailService;

    @Test
    void testSendResetPasswordEmail() {

        emailService.sendResetPasswordEmail(
                "test@gmail.com",
                "http://localhost:8080/reset-password?token=123");

        verify(mailSender, times(1))
        .send(any(SimpleMailMessage.class));

System.out.println("✅ Reset Password Email Test Passed");

    }

    @Test
    void testSendEnrollmentEmail() {

        emailService.sendEnrollmentEmail(
                "student@gmail.com",
                "John",
                "Java Programming");

                verify(mailSender, times(1))
        .send(any(SimpleMailMessage.class));

System.out.println("✅ Enrollment Email Test Passed");
    }

}