package com.example.demo.Controller;
import java.security.Principal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import com.example.demo.Dto.CourseProgressdto;
import com.example.demo.Entity.Course;
import com.example.demo.Entity.Payment;
import com.example.demo.Entity.User;
import com.example.demo.Exception.ResourceNotFoundException;
import com.example.demo.Repository.CourseRepository;
import com.example.demo.Repository.PaymentRepository;
import com.example.demo.Repository.UserRepository;
import com.example.demo.Service.CourseService;
import com.example.demo.Service.EmailService;
import com.example.demo.Service.EnrollmentService;
import com.example.demo.Service.LessonProgressService;
import com.example.demo.Service.LessonService;
import lombok.RequiredArgsConstructor;

@Controller
@RequestMapping("/student")
@RequiredArgsConstructor
public class StudentController {

    private final CourseService courseService;
    private final EnrollmentService enrollmentService;
    private final UserRepository userRepository;
    private final CourseRepository courseRepository;
    private final LessonService lessonService;
    private final LessonProgressService lessonProgressService;
    private final EmailService emailService;
    private final PaymentRepository paymentRepository;

@GetMapping("/dashboard")
public String studentDashboard(Model model, Principal principal) {

    User user = userRepository.findByEmail(principal.getName())
            .orElseThrow(() -> new RuntimeException("User not found"));

    List<CourseProgressdto> progressList =
            lessonProgressService.getStudentProgress(user);

    model.addAttribute("progressList", progressList);

    // Dashboard statistics
    int enrolledCourses = progressList.size();

    long totalLessons = progressList.stream()
            .mapToLong(CourseProgressdto::getTotalLessons)
            .sum();

    long completedLessons = progressList.stream()
            .mapToLong(CourseProgressdto::getCompletedLessons)
            .sum();

    long remainingLessons = totalLessons - completedLessons;

    int overallProgress = totalLessons == 0
            ? 0
            : (int) ((completedLessons * 100) / totalLessons);

    model.addAttribute("enrolledCourses", enrolledCourses);
    model.addAttribute("totalLessons", totalLessons);
    model.addAttribute("completedLessons", completedLessons);
    model.addAttribute("remainingLessons", remainingLessons);
    model.addAttribute("overallProgress", overallProgress);

    return "student/dashboard";
}

@GetMapping("/courses")
public String browseCourses(Model model) {

    model.addAttribute("courses", courseService.displayCourse());
    return "student/browse-courses";
}

@GetMapping("/courses/search")
public String searchCourse(@RequestParam String courseName, Model model) {

    model.addAttribute("courses", List.of(courseService.searchCourse(courseName)));
    return "student/browse-courses";
}

@PostMapping("/enroll/{courseId}")
public String enrollCourse(@PathVariable Long courseId, Principal principal) {

    User user = userRepository.findByEmail(principal.getName()).orElseThrow(() -> new RuntimeException("User not found"));
    enrollmentService.enrollCourse(courseId, user);
    return "redirect:/student/my-courses";
}

@GetMapping("/student/payment/{courseId}")
public String paymentPage(@PathVariable Long courseId,   Model model){

    Course course =  courseRepository.findById(courseId).orElseThrow(()-> new ResourceNotFoundException("user", "course", "course ID"));

    model.addAttribute("course",course);

    return "student/payment";
}

@PostMapping("/payment")
public String processPayment(@RequestParam Long courseId,  @RequestParam String paymentMethod,  Principal principal) {

    User user = userRepository.findByEmail(principal.getName()) .orElseThrow(() -> new RuntimeException("User not found"));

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

    paymentRepository.save(payment);
    enrollmentService.enrollCourse(courseId, user);

emailService.sendEnrollmentEmail(   user.getEmail(),   course.getCourseName(),   user.getName());

    return "redirect:/student/my-courses?paymentSuccess";
}

@GetMapping("/my-courses")
public String myCourses(Model model, Principal principal) {

    User user = userRepository.findByEmail(principal.getName()).orElseThrow(() -> new RuntimeException("User not found"));
    model.addAttribute("courses", enrollmentService.getMyCourses(user));

    return "student/my-courses";
}

@GetMapping("/course/{courseId}")
public String viewCourse(@PathVariable Long courseId, Principal principal, Model model) {

    User user = userRepository.findByEmail(principal.getName()) .orElseThrow(() -> new RuntimeException("User not found"));
    Course course = enrollmentService.getEnrolledCourse(courseId, user);

    model.addAttribute("course", course);
    model.addAttribute("lessons", lessonService.getLessonsByCourse(courseId));
    model.addAttribute( "completedLessons", lessonProgressService.getCompletedLessonIds(user, courseId) );

    return "student/course-details";
}


@PostMapping("/lesson/{lessonId}/complete")
public String completeLesson(@PathVariable Long lessonId, @RequestParam Long courseId, Principal principal) {

    User user = userRepository.findByEmail(principal.getName()) .orElseThrow(() -> new RuntimeException("User not found"));

    lessonProgressService.markCompleted(lessonId, user);

    return "redirect:/student/course/" + courseId;
}


}


