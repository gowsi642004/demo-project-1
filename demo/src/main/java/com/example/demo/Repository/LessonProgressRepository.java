package com.example.demo.Repository;
import com.example.demo.Entity.Course;
import com.example.demo.Entity.Lesson;
import com.example.demo.Entity.LessonProgress;
import com.example.demo.Entity.User;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LessonProgressRepository extends JpaRepository<LessonProgress, Long> {


       boolean existsByLessonAndUser(Lesson lesson, User user);

    long countByUserAndCompletedTrue(User user);

    long countByUserAndLesson_CourseAndCompletedTrue(User user, Course course);

    Optional<LessonProgress> findByLessonAndUser(Lesson lesson, User user);

    List<LessonProgress> findByUserAndLesson_Course_IdAndCompletedTrue(User user, Long courseId);
  
}
