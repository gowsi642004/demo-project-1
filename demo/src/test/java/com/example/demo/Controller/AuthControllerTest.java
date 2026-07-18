
package com.example.demo.Controller;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import com.example.demo.Configuration.JwtUtil;
import jakarta.servlet.http.HttpServletResponse;

@ExtendWith(MockitoExtension.class)
class AuthControllerTest {

    @Mock
    private AuthenticationManager authenticationManager;

    @Mock
    private JwtUtil jwtUtil;

    @Mock
    private HttpServletResponse response;

    @InjectMocks
    private AuthController authController;

    @Test
    void testAdminLogin() {

        Authentication authentication =
                new UsernamePasswordAuthenticationToken(
                        "admin@gmail.com",
                        "123",
                        List.of(new SimpleGrantedAuthority("ROLE_ADMIN"))
                );

        when(authenticationManager.authenticate(any()))
                .thenReturn(authentication);

        when(jwtUtil.generateToken("admin@gmail.com"))
                .thenReturn("jwt-token");

        String result = authController.login(
                "admin@gmail.com",
                "123",
                response);

        assertEquals("redirect:/admin/dashboard", result);

        verify(response).addCookie(any());

        System.out.println("✅ Admin Login Test Passed");
    }

    @Test
    void testInstructorLogin() {

        Authentication authentication =
                new UsernamePasswordAuthenticationToken(
                        "instructor@gmail.com",
                        "123",
                        List.of(new SimpleGrantedAuthority("ROLE_INSTRUCTOR"))
                );

        when(authenticationManager.authenticate(any()))
                .thenReturn(authentication);

        when(jwtUtil.generateToken("instructor@gmail.com"))
                .thenReturn("jwt-token");

        String result = authController.login(
                "instructor@gmail.com",
                "123",
                response);

        assertEquals("redirect:/instructor/dashboard", result);

        verify(response).addCookie(any());

        System.out.println("✅ Instructor Login Test Passed");
    }

    @Test
    void testStudentLogin() {

        Authentication authentication =
                new UsernamePasswordAuthenticationToken(
                        "student@gmail.com",
                        "123",
                        List.of(new SimpleGrantedAuthority("ROLE_STUDENT"))
                );

        when(authenticationManager.authenticate(any()))
                .thenReturn(authentication);

        when(jwtUtil.generateToken("student@gmail.com"))
                .thenReturn("jwt-token");

        String result = authController.login(
                "student@gmail.com",
                "123",
                response);

        assertEquals("redirect:/student/dashboard", result);

        verify(response).addCookie(any());

        System.out.println("✅ Student Login Test Passed");
    }

    @Test
    void testLoginFailure() {

        Authentication authentication =
                new UsernamePasswordAuthenticationToken(
                        "user@gmail.com",
                        "123"
                );

        when(authenticationManager.authenticate(any()))
                .thenReturn(authentication);

        String result = authController.login(
                "user@gmail.com",
                "123",
                response);

        assertEquals("redirect:/login?error", result);

        System.out.println("✅ Login Failure Test Passed");
    }
}