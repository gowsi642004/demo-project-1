package com.example.demo.ServiceImplementation;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import com.example.demo.Entity.Lesson;
import com.example.demo.Dto.CourseProgressdto;
import com.example.demo.Dto.StudentCoursedto;
import com.example.demo.Entity.Course;
import com.example.demo.Entity.LessonProgress;
import com.example.demo.Entity.User;
import com.example.demo.Repository.LessonRepository;
import com.example.demo.Repository.CourseRepository;
import com.example.demo.Repository.LessonProgressRepository;
import com.example.demo.Service.EnrollmentService;
import com.example.demo.Service.LessonProgressService;
import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class LessonProgressServiceImpl implements LessonProgressService {

    private LessonProgressRepository lessonProgressRepository;
    private LessonRepository lessonRepository;
    private CourseRepository courseRepository;
    private EnrollmentService enrollmentService;


    @Override
    public Set<Long> getCompletedLessonIds(User user, Long courseId) {
       
         return lessonProgressRepository .findByUserAndLesson_Course_IdAndCompletedTrue(user, courseId) .stream() .map(progress -> progress.getLesson().getId()) .collect(Collectors.toSet());
    }

    @Override
    public long completedLessons(User user, Course course) {

        return lessonProgressRepository.countByUserAndLesson_CourseAndCompletedTrue(user, course);
    }

    @Override
    public boolean isCompleted(Long lessonId, User user) {
       
          Lesson lesson = lessonRepository.findById(lessonId).orElseThrow(() -> new RuntimeException("Lesson not found"));

        return lessonProgressRepository.existsByLessonAndUser(lesson, user);
    }
    
    @Override
    public void markCompleted(Long lessonId, User user) {

          Lesson lesson = lessonRepository.findById(lessonId) .orElseThrow(() -> new RuntimeException("Lesson not found"));

        if (lessonProgressRepository.existsByLessonAndUser(lesson, user)) {
            return;
        }

        LessonProgress progress = new LessonProgress();
        progress.setLesson(lesson);
        progress.setUser(user);
        progress.setCompleted(true);
        progress.setCompletedAt(LocalDateTime.now());

        lessonProgressRepository.save(progress);
        
    }

    @Override
public List<CourseProgressdto> getStudentProgress(User user) {

            List<StudentCoursedto> courses = enrollmentService.getMyCourses(user);

    List<CourseProgressdto> progressList =  new ArrayList<>();

            for (StudentCoursedto courseDto : courses) {

    Course course = courseRepository.findById(courseDto.getCourseId())  .orElseThrow(() -> new RuntimeException("Course not found"));

    long totalLessons = lessonRepository.countByCourse(course);

    long completedLessons =
            lessonProgressRepository.countByUserAndLesson_CourseAndCompletedTrue(user, course);

    int percentage = totalLessons == 0
            ? 0  : (int) ((completedLessons * 100) / totalLessons);

    progressList.add(
            new CourseProgressdto(
                    course.getId(),
                    course.getCourseName(),
                    completedLessons,
                    totalLessons,
                    percentage
            )
    );
}
//
    // for (Course course : courses) {

    //     long totalLessons =lessonRepository.countByCourse(course);
    //     long completedLessons =  lessonProgressRepository      .countByUserAndLesson_CourseAndCompletedTrue(user, course);

    //     int percentage = 0;

    //     if (totalLessons > 0) {   percentage =  (int)((completedLessons * 100) / totalLessons);  }

    //     progressList.add(     new CourseProgressdto(   course.getId(),  course.getCourseName(),      completedLessons,      totalLessons, percentage   )    );

    // }

    return progressList;

}

    
}
