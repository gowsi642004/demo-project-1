package com.example.demo.Repository;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.demo.Entity.Course;
import com.example.demo.Entity.Lesson;

public interface LessonRepository extends JpaRepository<Lesson,Long> {

    List<Lesson> findByCourse_CourseName(String courseName);

    List<Lesson> findByCourseId(Long courseId);

    long countByCourseIn(List<Course> courses);

    long countByCourse(Course course);
}
