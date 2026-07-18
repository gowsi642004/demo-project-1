package com.example.demo.Controller;
import com.example.demo.Dto.Userdto;
import com.example.demo.Entity.User;
import com.example.demo.Repository.UserRepository;
import com.example.demo.Service.EmailService;
import com.example.demo.Service.UserService;
import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;
    private final UserRepository userRepository;
    private final EmailService emailService;
    private final PasswordEncoder passwordEncoder;


    @GetMapping("/forgot-password")
    public String forgotPasswordPage() {
        return "forgot-password";
    }

    @PostMapping("/forgot-password")
    public String sendResetLink(@RequestParam String email, Model model) {

        Optional<User> optionalUser = userRepository.findByEmail(email);

        if (optionalUser.isEmpty()) {

            model.addAttribute("error", "Email not found.");
            return "forgot-password";
        }

        User user = optionalUser.get();

        String token = UUID.randomUUID().toString();

        user.setResetToken(token);
        user.setTokenExpiry(LocalDateTime.now().plusMinutes(15));

        userRepository.save(user);

        String resetLink =  "http://localhost:8081/reset-password?token=" + token;

        emailService.sendResetPasswordEmail(user.getEmail(), resetLink);

        model.addAttribute("success",  "Reset password link sent successfully to your email.");

        return "forgot-password";
    }

    @GetMapping("/profile")
    public String profile(Authentication authentication,Model model){

        Userdto user = userService.getUserbyEmail(authentication.getName());

        model.addAttribute("user", user);

        return "profile";
    }

    @GetMapping("/reset-password")
public String resetPasswordPage(@RequestParam String token,
                                Model model) {

    Optional<User> optionalUser =
            userRepository.findByResetToken(token);

    if (optionalUser.isEmpty()) {

        model.addAttribute("error",
                "Invalid reset link.");

        return "forgot-password";
    }

    User user = optionalUser.get();

    if (user.getTokenExpiry().isBefore(LocalDateTime.now())) {

        model.addAttribute("error",
                "Reset link has expired.");

        return "forgot-password";
    }

    model.addAttribute("token", token);

    return "reset-password";
}

@PostMapping("/reset-password")
public String resetPassword(@RequestParam String token,
                            @RequestParam String password,
                            Model model) {

    Optional<User> optionalUser =
            userRepository.findByResetToken(token);

    if (optionalUser.isEmpty()) {

        model.addAttribute("error",
                "Invalid token.");

        return "forgot-password";
    }

    User user = optionalUser.get();

    user.setPassword(passwordEncoder.encode(password));

    user.setResetToken(null);

    user.setTokenExpiry(null);

    userRepository.save(user);

    return "redirect:/login?resetSuccess";
}

    @PostMapping("/profile/update")
public String updateProfile(@ModelAttribute Userdto userdto, Authentication authentication) {

    Userdto currentUser = userService.getUserbyEmail(authentication.getName());

    userdto.setId(currentUser.getId()); // Ignore any ID coming from the browser

    userService.updateProfile(userdto);

    return "redirect:/profile?success";
}

@PostMapping("/profile/delete")
public String deleteProfile(Authentication authentication) {

    String email = authentication.getName();

    userService.deleteUserByEmail(email);

    return "redirect:/login?deleted";
}
}