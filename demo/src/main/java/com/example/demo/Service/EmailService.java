
package com.example.demo.Service;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;
import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class EmailService {

    private JavaMailSender mailSender;

      public void sendResetPasswordEmail(String toEmail, String resetLink) {

        SimpleMailMessage message = new SimpleMailMessage();

        message.setTo(toEmail);
        message.setSubject("Reset Your LMS Password");

        message.setText(
                "Hello,\n\n"
                + "Click the link below to reset your password:\n\n"
                + resetLink
                + "\n\nThis link expires in 15 minutes.\n\n"
                + "Regards,\nLMS Team");

        mailSender.send(message);
    }

    public void sendEnrollmentEmail(
        String toEmail,
        String studentName,
        String courseName) {

    SimpleMailMessage message = new SimpleMailMessage();

    message.setTo(toEmail);

    message.setSubject("Course Enrollment Confirmation");

    message.setText(
            "Dear " + studentName + ",\n\n"
            + "Congratulations!\n\n"
            + "You have successfully enrolled in:\n\n"
            + courseName + "\n\n"
            + "Happy Learning!\n\n"
            + "Regards,\n"
            + "LMS Team");

    mailSender.send(message);
}

}