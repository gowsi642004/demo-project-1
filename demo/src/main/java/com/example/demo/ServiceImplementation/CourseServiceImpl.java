package com.example.demo.ServiceImplementation;
import java.util.List;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import com.example.demo.Dto.Coursedto;
import com.example.demo.Entity.Course;
import com.example.demo.Exception.ResourceAlreadyExist;
import com.example.demo.Exception.ResourceNotFoundException;
import com.example.demo.Repository.CourseRepository;
import com.example.demo.Service.CourseService;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor

public class CourseServiceImpl implements CourseService{

    private final CourseRepository courseRepository;
    private final ModelMapper modelMapper;

    @Override
    public Coursedto createCourse(Coursedto coursedto) {

    
      //  Optional< Course >isExist = courseRepository.findByCourseName(coursedto.getCourseName());

       if (courseRepository.findByCourseName(coursedto.getCourseName()).isPresent()) {

            throw new ResourceAlreadyExist("course", "Course Name");
       }
       
     coursedto.setApproved(false); 
   
       Course course = modelMapper.map(coursedto, Course.class);

     Course savCourse =  courseRepository.save(course);

       return modelMapper.map(savCourse,Coursedto.class);
         
    }


    @Override
    public void deleteCourse(Long id) {
      

      Course course2 = courseRepository.findById(id)
      .orElseThrow(()-> new ResourceNotFoundException("Instructor", "Course", "Course ID"));

      courseRepository.delete(course2);
      
    }

    @Override
public Coursedto getCourseById(Long id) {

    Course course = courseRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Course", "id", id.toString()));

    return modelMapper.map(course, Coursedto.class);
}

    @Override
    public List<Coursedto> displayCourse() {
   
      List <Course> courses = courseRepository.findAll();

      return courses.stream().map(course -> modelMapper.map(course, Coursedto.class)).toList();
    }

    @Override
    public Coursedto searchCourse(String courseName)  {

      
       Course course2 = courseRepository.findByCourseName(courseName)
      .orElseThrow(()-> new ResourceNotFoundException("Instructor", "Course", "Course Name"));
   
      Coursedto coursedto2 = modelMapper.map(course2, Coursedto.class);

      return coursedto2;
        
    }
    

    @Override
    public Coursedto updateCourse(Long id, Coursedto coursedto) {
        Course course = courseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Course", "id", id.toString()));

        course.setCourseName(coursedto.getCourseName());
        course.setDescription(coursedto.getDescription());
        course.setDuration(coursedto.getDuration());
        course.setMediaUrl(coursedto.getMediaUrl());
        course.setApproved(coursedto.isApproved());

        Course updatedCourse = courseRepository.save(course);
        return modelMapper.map(updatedCourse, Coursedto.class);
    
    }


    @Override
    public Coursedto approveCourse(Long courseId) {
        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new RuntimeException("Course not found"));

        course.setApproved(true);
        Course course2 = courseRepository.save(course);
        return modelMapper.map(course2, Coursedto.class);
    }

      @Override
    public List<Coursedto> getApprovedCourses() {

      List <Course> courses = courseRepository.findByApprovedTrue();
      
        return courses.stream().map(course -> modelMapper.map(course, Coursedto.class)).toList();
    }


     

     
      
  



  
}
