 package com.example.demo.Controller;
import java.util.Collection;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import com.example.demo.Configuration.JwtUtil;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final JwtUtil jwtUtil;
 

    @PostMapping("/authenticate")
public String login(@RequestParam String email,@RequestParam String password,HttpServletResponse response) {
    
    Authentication authentication = authenticationManager.authenticate(
            new UsernamePasswordAuthenticationToken(email, password) );

    if (authentication.isAuthenticated()) {

        String token = jwtUtil.generateToken(email);

        Cookie jwtCookie = new Cookie("jwt", token);
        jwtCookie.setHttpOnly(true);
        jwtCookie.setPath("/");
        // Optional: jwtCookie.setMaxAge(24 * 60 * 60); // 1 day

        response.addCookie(jwtCookie);

        Collection<? extends GrantedAuthority> authorities = authentication.getAuthorities();

        for (GrantedAuthority authority : authorities) {

            if (authority.getAuthority().equals("ROLE_ADMIN")) {
                return "redirect:/admin/dashboard";
            }

            if (authority.getAuthority().equals("ROLE_INSTRUCTOR")) {
                return "redirect:/instructor/dashboard";
            }

            if (authority.getAuthority().equals("ROLE_STUDENT")) {
                return "redirect:/student/dashboard";
            }
        }

        return "redirect:/";
    }

    return "redirect:/login?error";
}

}