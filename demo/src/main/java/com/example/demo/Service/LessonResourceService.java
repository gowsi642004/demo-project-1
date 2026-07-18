
package com.example.demo.Service;
import java.util.List;
import com.example.demo.Dto.LessonResourcedto;

public interface LessonResourceService {

    List<LessonResourcedto> getResourcesByLesson(Long lessonId);

    void deleteResource(Long id);

    void saveUploadcareFile(Long lessonId, String fileUrl);
}
