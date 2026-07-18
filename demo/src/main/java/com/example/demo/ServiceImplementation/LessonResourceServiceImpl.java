package com.example.demo.ServiceImplementation;
import java.util.List;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import com.example.demo.Dto.LessonResourcedto;
import com.example.demo.Entity.Lesson;
import com.example.demo.Entity.LessonResource;
import com.example.demo.Repository.LessonRepository;
import com.example.demo.Repository.LessonResourceRepository;
import com.example.demo.Service.LessonResourceService;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class LessonResourceServiceImpl implements LessonResourceService {

    private final LessonRepository lessonRepository;
    private final LessonResourceRepository lessonResourceRepository;
    private final ModelMapper modelMapper;

    @Override
    public List<LessonResourcedto> getResourcesByLesson(Long lessonId) {
        
         return lessonResourceRepository.findByLessonId(lessonId) .stream() .map(resource -> modelMapper.map(resource, LessonResourcedto.class)) .toList();

    }

    @Override
    public void deleteResource(Long id) {

       LessonResource resource = lessonResourceRepository.findById(id).orElseThrow(() -> new RuntimeException("Resource not found"));

    System.out.println("Found resource: " + resource.getId());

    lessonResourceRepository.delete(resource);
    lessonResourceRepository.flush();

    System.out.println("Deleted resource");
    
    }

    @Override
    public void saveUploadcareFile(Long lessonId, String fileUrl) {
       
      Lesson lesson = lessonRepository.findById(lessonId).orElseThrow(() -> new RuntimeException("Lesson not found"));

    LessonResource resource = new LessonResource();

    resource.setLesson(lesson);
    resource.setFilePath(fileUrl);
    resource.setFileName("Uploaded Resource");
    resource.setFileType("Cloud File");

    lessonResourceRepository.save(resource);
        
    }


}
