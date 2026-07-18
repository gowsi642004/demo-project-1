package com.example.demo.Service;
import java.util.List;
import java.util.Set;

import org.springframework.stereotype.Service;

import com.example.demo.Dto.CourseProgressdto;
import com.example.demo.Entity.Course;
import com.example.demo.Entity.User;


@Service
public interface LessonProgressService {

    void markCompleted(Long lessonId, User user);

boolean isCompleted(Long lessonId, User user);

long completedLessons(User user, Course course);

Set<Long> getCompletedLessonIds(User user, Long courseId);

List<CourseProgressdto> getStudentProgress(User user);
    
}
