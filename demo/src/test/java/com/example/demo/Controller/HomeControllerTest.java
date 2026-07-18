package com.example.demo.Controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

import java.util.ArrayList;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.ui.Model;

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

        String view = homeController.register(user);

        verify(userService).createUser(user);

        assertEquals("redirect:/login", view);

        System.out.println("✓ register() Passed");
    }

}