package com.example.demo.Repository;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.demo.Entity.Course;
import com.example.demo.Entity.Enrollment;
import com.example.demo.Entity.User;

public interface EnrollmentRepository extends JpaRepository <Enrollment,Long>{
    

      boolean existsByUserAndCourse(User user, Course course);

     List<Enrollment> findByUser(User user);

    Optional<Enrollment> findByUserAndCourse_Id(User user, Long courseId);

    List<Enrollment> findByCourse(Course course);

    long countByUser(User user);
}
