package com.example.demo.Controller;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import com.example.demo.Dto.Lessondto;
import com.example.demo.Service.LessonResourceService;
import com.example.demo.Service.LessonService;
import lombok.AllArgsConstructor;

@Controller
@RequestMapping("instructor/resources")
@AllArgsConstructor
public class LessonResourceController {

    private final LessonResourceService lessonResourceService;
    private final LessonService lessonService;


@GetMapping("/lesson/{lessonId}")
public String viewResources(@PathVariable Long lessonId, Model model) {

    model.addAttribute("resources", lessonResourceService.getResourcesByLesson(lessonId));
    model.addAttribute("lessonId", lessonId);

    Lessondto lesson = lessonService.getLessonById(lessonId);
    model.addAttribute("courseId", lesson.getCourseId());

    return "instructor/lesson-resources";
}

@GetMapping("/new/{lessonId}")
public String showUploadForm(@PathVariable Long lessonId, Model model) {

    model.addAttribute("lessonId", lessonId);
    return "instructor/lesson-form-resource";
}

@PostMapping("/upload")
public String uploadResource(@RequestParam Long lessonId, @RequestParam String fileUrl) {

    lessonResourceService.saveUploadcareFile(lessonId, fileUrl);

    return "redirect:/instructor/resources/lesson/" + lessonId;
}

@GetMapping("/delete/{id}")
public String deleteResource(@PathVariable Long id, @RequestParam Long lessonId) {

    //  return "Reached Controller";
  
    lessonResourceService.deleteResource(id);
    return "redirect:/instructor/resources/lesson/" + lessonId;
}
    
}
