

package com.example.demo.Controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.ui.Model;

import com.example.demo.Dto.Coursedto;
import com.example.demo.Dto.Userdto;
import com.example.demo.Repository.CourseRepository;
import com.example.demo.Repository.UserRepository;
import com.example.demo.Service.CourseService;
import com.example.demo.Service.UserService;

class AdminControllerTest {

    @InjectMocks
    private AdminController adminController;

    @Mock
    private UserRepository userRepository;

    @Mock
    private CourseRepository courseRepository;

    @Mock
    private CourseService courseService;

    @Mock
    private UserService userService;

    @Mock
    private Model model;

    @BeforeEach
    void setUp() {

        MockitoAnnotations.openMocks(this);
        System.out.println("========== AdminController Test Started ==========");
    }

    @Test
    void testAdminDashboard() {

        when(userRepository.count()).thenReturn(5L);
        when(courseRepository.count()).thenReturn(8L);
        when(courseRepository.countByApprovedTrue()).thenReturn(6L);
        when(courseRepository.countByApprovedFalse()).thenReturn(2L);

        String view = adminController.adminDashboard(model);

        assertEquals("admin/dashboard", view);

        verify(model).addAttribute("totalUsers", 5L);
        verify(model).addAttribute("totalCourses", 8L);
        verify(model).addAttribute("approvedCourses", 6L);
        verify(model).addAttribute("pendingCourses", 2L);

        System.out.println("✓ adminDashboard Passed");
    }

    @Test
    void testCourses() {

        List<Coursedto> list = new ArrayList<>();

        Coursedto c1 = new Coursedto();
        c1.setApproved(true);

        Coursedto c2 = new Coursedto();
        c2.setApproved(false);

        list.add(c1);
        list.add(c2);

        when(courseService.displayCourse()).thenReturn(list);

        String view = adminController.courses(model);

        assertEquals("admin/admin-courses", view);

        verify(model).addAttribute("courses", list);
        verify(model).addAttribute("totalCourses", 2);

        System.out.println("✓ courses Passed");
    }

    @Test
    void testApprove() {

        String view = adminController.approve(1L);

        verify(courseService).approveCourse(1L);

        assertEquals("redirect:/admin/courses", view);

        System.out.println("✓ approve Passed");
    }

    @Test
    void testApproveCourse() {

        String view = adminController.approveCourse(1L);

        verify(courseService).approveCourse(1L);

        assertEquals("redirect:/admin/courses", view);

        System.out.println("✓ approveCourse Passed");
    }

    @Test
    void testDelete() {

        String view = adminController.delete(1L);

        verify(courseService).deleteCourse(1L);

        assertEquals("redirect:/admin/dashboard", view);

        System.out.println("✓ delete Passed");
    }

    @Test
    void testViewUsers() {

        List<Userdto> users = new ArrayList<>();

        when(userService.getAllUsers()).thenReturn(users);

        String view = adminController.viewUsers(model);

        assertEquals("admin/users", view);

        verify(model).addAttribute("users", users);

        System.out.println("✓ viewUsers Passed");
    }

    @Test
    void testUpdateRole() {

        String view = adminController.updateRole(1L, "ROLE_ADMIN");

        verify(userService).updateUserRole(1L, "ROLE_ADMIN");

        assertEquals("redirect:/admin/users", view);

        System.out.println("✓ updateRole Passed");
    }

}
