package com.example.demo.Service;

import java.util.List;
import org.springframework.stereotype.Service;

import com.example.demo.Dto.Coursedto;


@Service
public interface CourseService {

   Coursedto createCourse (Coursedto coursedto);

     Coursedto approveCourse(Long courseId);

    void deleteCourse(Long id);

     List< Coursedto >displayCourse ();

    Coursedto searchCourse (String courseName);

      List<Coursedto> getApprovedCourses();

      Coursedto updateCourse(Long id, Coursedto coursedto);

      Coursedto getCourseById(Long id);

  

    
}
