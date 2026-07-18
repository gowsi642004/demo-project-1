package com.example.demo.Service;
import java.util.List;
import org.springframework.stereotype.Service;
import com.example.demo.Dto.Enrollmentdto;
import com.example.demo.Dto.StudentCoursedto;
import com.example.demo.Entity.Course;
import com.example.demo.Entity.User;


@Service
public interface EnrollmentService {


      List< Enrollmentdto> getStudentEnrollments(User user);

     void enrollCourse(Long courseId, User user);

      List<Enrollmentdto> getStudentsByCourse(Long courseId);

      List<StudentCoursedto> getMyCourses(User user);

      Course getEnrolledCourse(Long courseId, User user);

}

