package com.example.demo.Controller;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import com.example.demo.Dto.Lessondto;
import com.example.demo.Service.CourseService;
import com.example.demo.Service.LessonService;
import lombok.AllArgsConstructor;

@Controller
@AllArgsConstructor
@RequestMapping("/instructor")
public class LessonController {

       private final LessonService lessonService;
       private final CourseService courseService;


        @GetMapping("/lessons")
  public String manageLessons(Model model) {

    model.addAttribute("courses", courseService.displayCourse());
    return "instructor/manage-lessons";
}

@GetMapping("/lessons/course/{courseId}")
public String showLessons(  @PathVariable Long courseId,  Model model) {

    model.addAttribute( "lessons", lessonService.getLessonsByCourseId(courseId) );
    model.addAttribute( "courseId", courseId );
    return "instructor/instructor-lessons";

}

@GetMapping("/lessons/add/{courseId}")
public String addLessonForm(  @PathVariable Long courseId,  Model model) {

    Lessondto lesson = new Lessondto();
    lesson.setCourseId(courseId);

    model.addAttribute("lesson", lesson);
    model.addAttribute("pageTitle", "Add Lesson");
    model.addAttribute("action", "/instructor/lessons/save");

      return "instructor/lesson-form";

}

@GetMapping("/lessons/edit/{id}")
public String editLesson(@PathVariable Long id, Model model) {

    Lessondto lesson = lessonService.getLessonById(id);

    model.addAttribute("lesson", lesson);
    model.addAttribute("pageTitle", "Update Lesson");
    model.addAttribute("action", "/instructor/lessons/update");

    return "instructor/lesson-form";
}


@PostMapping("/lessons/save")
public String saveLesson(@ModelAttribute("lesson") Lessondto lesson) {

    lessonService.createLesson(lesson);
    return "redirect:/instructor/lessons/course/" + lesson.getCourseId();
}

@PostMapping("/lessons/update")
public String updateLesson(@ModelAttribute("lesson") Lessondto lesson) {

    lessonService.updateLesson(lesson.getId(), lesson);
    return "redirect:/instructor/lessons/course/" + lesson.getCourseId();
}

@PostMapping("/lessons/delete/{id}")
public String deleteLesson(@PathVariable Long id, @RequestParam Long courseId) {

    lessonService.deleteLesson(id);
    return "redirect:/instructor/lessons/course/" + courseId;
}




    
}
