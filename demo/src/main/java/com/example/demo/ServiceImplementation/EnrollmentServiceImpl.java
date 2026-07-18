package com.example.demo.ServiceImplementation;
import java.time.LocalDateTime;
import java.util.List;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import com.example.demo.Dto.Enrollmentdto;
import com.example.demo.Dto.StudentCoursedto;
import com.example.demo.Entity.Course;
import com.example.demo.Entity.Enrollment;
import com.example.demo.Entity.User;
import com.example.demo.Exception.ResourceAlreadyExist;
import com.example.demo.Exception.ResourceNotFoundException;
import com.example.demo.Repository.CourseRepository;
import com.example.demo.Repository.EnrollmentRepository;
import com.example.demo.Service.EmailService;
import com.example.demo.Service.EnrollmentService;
import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class EnrollmentServiceImpl implements EnrollmentService {

    private EnrollmentRepository enrollmentRepository;
    private CourseRepository courseRepository;
    private ModelMapper modelMapper;
    private EmailService emailService;


       @Override
       public List<Enrollmentdto> getStudentsByCourse(Long courseId) {

        Course course = courseRepository.findById(courseId)
        .orElseThrow(()-> new ResourceNotFoundException("user", "course", "courseID"));
           
        List <Enrollment> enrollments = enrollmentRepository.findByCourse(course);

        // return enrollments.stream().map(enrollment -> modelMapper.map(enrollment,Enrollmentdto.class)).toList();

         return enrollments.stream().map(enrollment -> {

        Enrollmentdto dto = new Enrollmentdto();

        dto.setCourseId(course.getId());
        dto.setCourseTitle(course.getCourseName());

        dto.setStudentName(enrollment.getUser().getName());
        dto.setStudentEmail(enrollment.getUser().getEmail());
        dto.setEnrolledAt(enrollment.getEnrolledAt());

        return dto;

    }).toList();

       }


       @Override
       public void enrollCourse(Long courseId, User user) {
       
          Course course = courseRepository.findById(courseId)
                .orElseThrow(()-> new ResourceNotFoundException("user", "course", "courseID"));

        if (!course.isApproved()) {
            throw new RuntimeException("Course is not approved yet");
        }

        boolean alreadyEnrolled =  enrollmentRepository.existsByUserAndCourse(user, course);

        if (alreadyEnrolled) {
            throw new ResourceAlreadyExist("Enrollment", "course");
        }

        Enrollment enrollment = new Enrollment();
        enrollment.setUser(user);
        enrollment.setCourse(course);
        enrollment.setEnrolledAt(LocalDateTime.now());

        enrollmentRepository.save(enrollment);

        emailService.sendEnrollmentEmail(
        user.getEmail(),
        user.getName(),
        course.getCourseName());
         
       }

       @Override
       public List< Enrollmentdto> getStudentEnrollments(User user) {

            List<Enrollment> enrollments = enrollmentRepository.findByUser(user);

         return enrollments.stream() .map(enrollment -> modelMapper.map(enrollment, Enrollmentdto.class)) .toList();

       }


       @Override
       public List<StudentCoursedto> getMyCourses(User user) {
       

    List<Enrollment> enrollments = enrollmentRepository.findByUser(user);

    return enrollments.stream().map(enrollment -> {

        Course course = enrollment.getCourse();

        StudentCoursedto dto = new StudentCoursedto();

        dto.setCourseId(course.getId());
        dto.setCourseName(course.getCourseName());
        dto.setDescription(course.getDescription());
        dto.setDuration(course.getDuration());
        dto.setMediaUrl(course.getMediaUrl());

        return dto; }).toList();
    
    }


       @Override
       public Course getEnrolledCourse(Long courseId, User user) {
      
            Enrollment enrollment = enrollmentRepository .findByUserAndCourse_Id(user, courseId) .orElseThrow(() -> new RuntimeException("You are not enrolled in this course"));
            return enrollment.getCourse();

        }
     
    }


      



    

