
package com.example.demo.Controller;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

import java.time.LocalDateTime;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.ui.Model;

import com.example.demo.Dto.Userdto;
import com.example.demo.Entity.User;
import com.example.demo.Repository.UserRepository;
import com.example.demo.Service.EmailService;
import com.example.demo.Service.UserService;

@ExtendWith(MockitoExtension.class)
class UserControllerTest {

    @Mock
    private UserService userService;

    @Mock
    private UserRepository userRepository;

    @Mock
    private EmailService emailService;

    @Mock
    private PasswordEncoder passwordEncoder;

    @Mock
    private Model model;

    @Mock
    private Authentication authentication;

    @InjectMocks
    private UserController userController;

    @Test
    void testForgotPasswordPage() {

        String page = userController.forgotPasswordPage();

        assertEquals("forgot-password", page);

        System.out.println("✓ Forgot Password Page Test Passed");
    }

    @Test
    void testSendResetLinkSuccess() {

        User user = new User();
        user.setEmail("test@gmail.com");

        when(userRepository.findByEmail("test@gmail.com"))
                .thenReturn(Optional.of(user));

        String page = userController.sendResetLink("test@gmail.com", model);

        assertEquals("forgot-password", page);

        verify(userRepository).save(any(User.class));
        verify(emailService).sendResetPasswordEmail(anyString(), anyString());

        System.out.println("✓ Send Reset Link Test Passed");
    }

    @Test
    void testProfile() {

        Userdto dto = new Userdto();

        when(authentication.getName()).thenReturn("test@gmail.com");
        when(userService.getUserbyEmail("test@gmail.com")).thenReturn(dto);

        String page = userController.profile(authentication, model);

        assertEquals("profile", page);

        verify(model).addAttribute("user", dto);

        System.out.println("✓ Profile Test Passed");
    }

    @Test
    void testResetPasswordPage() {

        User user = new User();
        user.setResetToken("abc123");
        user.setTokenExpiry(LocalDateTime.now().plusMinutes(10));

        when(userRepository.findByResetToken("abc123"))
                .thenReturn(Optional.of(user));

        String page = userController.resetPasswordPage("abc123", model);

        assertEquals("reset-password", page);

        System.out.println("✓ Reset Password Page Test Passed");
    }

    @Test
    void testResetPassword() {

        User user = new User();
        user.setResetToken("abc123");

        when(userRepository.findByResetToken("abc123"))
                .thenReturn(Optional.of(user));

        when(passwordEncoder.encode("123456"))
                .thenReturn("encodedPassword");

        String page = userController.resetPassword("abc123", "123456", model);

        assertEquals("redirect:/login?resetSuccess", page);

        verify(userRepository).save(user);

        System.out.println("✓ Reset Password Test Passed");
    }

    @Test
    void testUpdateProfile() {

        Userdto current = new Userdto();
        current.setId(1L);

        Userdto updated = new Userdto();

        when(authentication.getName()).thenReturn("test@gmail.com");
        when(userService.getUserbyEmail("test@gmail.com"))
                .thenReturn(current);

        String page = userController.updateProfile(updated, authentication);

        assertEquals("redirect:/profile?success", page);

        verify(userService).updateProfile(updated);

        System.out.println("✓ Update Profile Test Passed");
    }

    @Test
    void testDeleteProfile() {

        when(authentication.getName()).thenReturn("test@gmail.com");

        String page = userController.deleteProfile(authentication);

        assertEquals("redirect:/login?deleted", page);

        verify(userService).deleteUserByEmail("test@gmail.com");

        System.out.println("✓ Delete Profile Test Passed");
    }

}