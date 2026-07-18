package com.example.demo.Controller;
import com.example.demo.Dto.Coursedto;
import com.example.demo.Repository.CourseRepository;
import com.example.demo.Repository.UserRepository;
import com.example.demo.Service.CourseService;
import com.example.demo.Service.UserService;
import lombok.AllArgsConstructor;
import java.util.List;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/admin")
@AllArgsConstructor
public class AdminController {

    private UserRepository userRepository;
    private CourseService courseService;
    private UserService userService;
    private CourseRepository courseRepository;

    @GetMapping("/dashboard")
public String adminDashboard(Model model) {

     model.addAttribute("totalUsers", userRepository.count());
    model.addAttribute("totalCourses", courseRepository.count());
    model.addAttribute("approvedCourses", courseRepository.countByApprovedTrue());
    model.addAttribute("pendingCourses", courseRepository.countByApprovedFalse());
    return "admin/dashboard";
}

    @GetMapping("/courses")
    public String courses(Model model) {
       
         List<Coursedto> courses = courseService.displayCourse();
         model.addAttribute("courses", courses);
        model.addAttribute("totalCourses", courses.size());
        model.addAttribute("approvedCount", courses.stream().filter(c -> c.isApproved()).count());
        model.addAttribute("pendingCount",courses.stream().filter(c -> !c.isApproved()).count());
        return "admin/admin-courses";
    }


     @PostMapping("/approve/{id}")
    public String approve(@PathVariable Long id) {
        courseService.approveCourse(id);
        return "redirect:/admin/courses";
    }
    
@GetMapping("/courses/approve/{id}")
public String approveCourse(@PathVariable Long id) {
    courseService.approveCourse(id);
    return "redirect:/admin/courses";
}

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        courseService.deleteCourse(id);
        return "redirect:/admin/dashboard";
    }

    @GetMapping("/users")
    public String viewUsers(Model model) {

        model.addAttribute("users", userService.getAllUsers());
        return "admin/users";
    }

    @PostMapping("/users/update-role")
public String updateRole(@RequestParam Long userId, @RequestParam String role) {

    userService.updateUserRole(userId, role);
    return "redirect:/admin/users";
}


}



  


  


   



  
   


