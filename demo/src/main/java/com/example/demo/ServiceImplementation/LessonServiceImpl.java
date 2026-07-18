package com.example.demo.ServiceImplementation;
import java.util.List;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import com.example.demo.Dto.Lessondto;
import com.example.demo.Entity.Course;
import com.example.demo.Entity.Lesson;
import com.example.demo.Repository.CourseRepository;
import com.example.demo.Repository.LessonRepository;
import com.example.demo.Service.LessonService;
import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class LessonServiceImpl implements LessonService{

     private CourseRepository courseRepository;
     private LessonRepository lessonRepository;
     private ModelMapper modelMapper;


     @Override
   public Lessondto getLessonById(Long id) {
     
          Lesson lesson = lessonRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Lesson not found"));

       Lessondto dto = modelMapper.map(lesson, Lessondto.class);
    dto.setCourseId(lesson.getCourse().getId());
     return dto;

   //  return modelMapper.map(lesson, Lessondto.class);
   }

     @Override
     public Lessondto createLesson(Lessondto lessondto) {
       
        Course course = courseRepository .findById(lessondto.getCourseId()).orElseThrow();

        Lesson lesson = new Lesson();

        lesson.setTitle(lessondto.getTitle());
        lesson.setContent(lessondto.getContent());
        lesson.setCourse(course);

        Lesson saved = lessonRepository.save(lesson);

        return modelMapper.map(saved, Lessondto.class);
     }

     @Override
     public void deleteLesson(Long id) {
         lessonRepository.deleteById(id);
        
     }

     @Override
     public List<Lessondto> getLessonsByCourseId(Long courseId) {
      
           return lessonRepository.findByCourseId(courseId) .stream() .map(lesson -> modelMapper.map(lesson, Lessondto.class)) .toList();
     }

     @Override
     public Lessondto updateLesson(Long id, Lessondto lessondto) {
       
          Lesson lesson = lessonRepository.findById(id) .orElseThrow();

        lesson.setTitle(lessondto.getTitle());
        lesson.setContent(lessondto.getContent());

        Lesson updated = lessonRepository.save(lesson);

        return modelMapper.map(updated, Lessondto.class);
     }

     @Override
     public List<Lesson> getLessonsByCourse(Long courseId) {
     
      return lessonRepository.findByCourseId(courseId);
     }

     @Override
     public List<Lesson> getAllLessons() {
   

        return lessonRepository.findAll();

     }


 
   
    
    
    }



   