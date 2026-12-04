package com.example.demo.Controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.*;

import java.util.ArrayList;
import java.util.Set;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.validation.BeanPropertyBindingResult;
import org.springframework.validation.BindingResult;
import org.springframework.ui.Model;

import jakarta.validation.Validation;
import jakarta.validation.Validator;

import com.example.demo.Dto.Userdto;
import com.example.demo.Service.CourseService;
import com.example.demo.Service.UserService;

class HomeControllerTest {

    @InjectMocks
    private HomeController homeController;

    @Mock
    private CourseService courseService;

    @Mock
    private UserService userService;

    @Mock
    private Model model;

    @BeforeEach
    void setUp() {

        MockitoAnnotations.openMocks(this);
        System.out.println("========== HomeController Test Started ==========");
    }

    @Test
    void testHome() {

        when(courseService.getApprovedCourses()).thenReturn(new ArrayList<>());

        String view = homeController.home(model);

        assertEquals("index", view);

        verify(model).addAttribute("courses", courseService.getApprovedCourses());

        System.out.println("✓ home() Passed");
    }

    @Test
    void testCourses3() {

        when(courseService.getApprovedCourses()).thenReturn(new ArrayList<>());

        String view = homeController.courses3(model);

        assertEquals("courses3", view);

        verify(model).addAttribute("courses", courseService.getApprovedCourses());

        System.out.println("✓ courses3() Passed");
    }

    @Test
    void testLoginPage() {

        when(courseService.getApprovedCourses()).thenReturn(new ArrayList<>());

        String view = homeController.LoginPage(model);

        assertEquals("login", view);

        verify(model).addAttribute("courses", courseService.getApprovedCourses());

        System.out.println("✓ LoginPage() Passed");
    }

    @Test
    void testRegisterPage() {

        String view = homeController.registerPage(model);

        assertEquals("register", view);

        verify(model).addAttribute(eq("user"), any(Userdto.class));

        System.out.println("✓ registerPage() Passed");
    }

    @Test
    void testRegister() {

        Userdto user = new Userdto();
        user.setName("John Doe");
        user.setEmail("john@example.com");
        user.setPassword("password");
        user.setRole("ROLE_STUDENT");
        BindingResult bindingResult = new BeanPropertyBindingResult(user, "user");

        String view = homeController.register(user, bindingResult);

        verify(userService).createUser(user);

        assertEquals("redirect:/login", view);

        System.out.println("✓ register() Passed");
    }

    @Test
    void testRegisterReturnsFormWhenValidationFails() {
        Userdto user = new Userdto();
        BindingResult bindingResult = new BeanPropertyBindingResult(user, "user");
        bindingResult.rejectValue("email", "Email", "Enter a valid email address.");

        String view = homeController.register(user, bindingResult);

        assertEquals("register", view);
        verifyNoInteractions(userService);
    }

    @Test
    void testRegistrationFieldsAreValidated() {
        try (var factory = Validation.buildDefaultValidatorFactory()) {
            Validator validator = factory.getValidator();

            Set<String> invalidFields = validator.validate(new Userdto()).stream()
                    .map(error -> error.getPropertyPath().toString())
                    .collect(java.util.stream.Collectors.toSet());

            assertTrue(invalidFields.containsAll(Set.of("name", "email", "password", "role")));
        }
    }

}