package com.example.demo.Service;
import java.util.List;
import org.springframework.stereotype.Service;
import com.example.demo.Dto.Lessondto;
import com.example.demo.Entity.Lesson;


@Service
public interface LessonService {

    Lessondto createLesson(Lessondto lessondto);

    Lessondto updateLesson(Long id, Lessondto lessondto);

    void deleteLesson(Long id);

    List<Lessondto> getLessonsByCourseId(Long courseId);
   
    Lessondto getLessonById (Long id);

    List<Lesson> getLessonsByCourse(Long courseId);

     List<Lesson> getAllLessons ();

    //  Long countLessonsForStudent(Long courseId, Long studentId);

    //  countByCourseIn(List<Course> courses);
  
}
