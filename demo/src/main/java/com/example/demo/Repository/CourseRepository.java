package com.example.demo.Repository;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.demo.Entity.Course;

public interface CourseRepository extends JpaRepository<Course, Long> {
    
     Optional <Course> findByCourseName (String courseName);

       List<Course> findByApprovedTrue();

    long countByApprovedTrue();

    long countByApprovedFalse();



    // List<Course> findByInstructor(User instructor);


     

    
}
