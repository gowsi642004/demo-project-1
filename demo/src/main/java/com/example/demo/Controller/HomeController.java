package com.example.demo.Controller;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.validation.BindingResult;
import com.example.demo.Dto.Userdto;
import com.example.demo.Service.CourseService;
import com.example.demo.Service.UserService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;

@Controller
// @RequestMapping("/index")
@AllArgsConstructor
public class HomeController {

    private final CourseService courseService;
    private final UserService userService;

     @GetMapping("/")
   public String home(Model model) {
    model.addAttribute("courses", courseService.getApprovedCourses());
    return "index";
  }

  @GetMapping("/courses3")
    public String courses3(Model model) {
        model.addAttribute("courses", courseService.getApprovedCourses());
        return "courses3";
    }

  @GetMapping("/login")
   public String LoginPage(Model model) {
    model.addAttribute("courses", courseService.getApprovedCourses());
    return "login";
  }

      @GetMapping("/register")
    public String registerPage(Model model) {

        model.addAttribute("user", new Userdto());
        return "register";
    }

    @PostMapping("/register")
    public String register(@Valid @ModelAttribute("user") Userdto userdto, BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return "register";
        }

        userService.createUser(userdto);
        return "redirect:/login";
    }

  
}
