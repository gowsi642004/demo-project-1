package com.example.demo.Controller;
import java.util.List;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import com.example.demo.Dto.Coursedto;
import com.example.demo.Repository.EnrollmentRepository;
import com.example.demo.Service.CourseService;
import com.example.demo.Service.EnrollmentService;
import lombok.AllArgsConstructor;

@Controller
@RequestMapping("/instructor")
@AllArgsConstructor
public class InstructorController {

       private final EnrollmentService enrollmentService;
       private final EnrollmentRepository enrollmentRepository;
       private final CourseService courseService;
    

         @GetMapping("/dashboard")
public String listCourses(Model model) {

    List<Coursedto> courses = courseService.displayCourse();

    model.addAttribute("courses", courses);
    model.addAttribute("totalCourses", courses.size());
    model.addAttribute("approvedCourses",courses.stream().filter(coursedto -> coursedto.isApproved()).count()); // filter(Coursedto  ::isApproved).count());
    model.addAttribute("pendingCourses", courses.stream().filter(course -> !course.isApproved()).count());
    model.addAttribute("totalStudents", enrollmentRepository.count());

    return "instructor/dashboard";
}


    @GetMapping("/courses/new")
public String createForm(Model model) {

    model.addAttribute("course", new Coursedto());
    model.addAttribute("pageTitle", "Create Course");
    model.addAttribute("buttonText", "Create Course");
    model.addAttribute("action", "/instructor/courses");

    return "instructor/create-course";
}

@GetMapping("/courses/edit/{id}")
public String edit(@PathVariable Long id, Model model) {

    Coursedto course = courseService.displayCourse().stream().filter(c -> c.getId().equals(id)).findFirst().orElseThrow();

    model.addAttribute("course", course);
    model.addAttribute("pageTitle", "Update Course");
    model.addAttribute("buttonText", "Update Course");
    model.addAttribute("action", "/instructor/update");

    return "instructor/create-course";
}

@PostMapping("/courses")
public String save(@ModelAttribute Coursedto coursedto) {

    courseService.createCourse(coursedto);
    return "redirect:/instructor/course?success=created";
}

      @GetMapping("/course")
    public String courses1(Model model){

          List<Coursedto> courses = courseService.displayCourse();
         model.addAttribute("courses", courses);

        return "instructor/instructor-courses";
    }

    @PostMapping("/update")
    public String update(@ModelAttribute Coursedto dto) {
        courseService.updateCourse(dto.getId(), dto);
        return "redirect:/instructor/course?success=updated";
    }

    @GetMapping("/course/{courseId}/students")
    public String viewStudents(@PathVariable Long courseId, Model model) {
        model.addAttribute("students", enrollmentService.getStudentsByCourse(courseId));
        return "instructor/course-students";
    }

  
}