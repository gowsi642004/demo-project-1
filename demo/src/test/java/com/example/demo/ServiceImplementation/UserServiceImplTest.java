package com.example.demo.ServiceImplementation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.List;
import java.util.Optional;
import java.util.Set;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.modelmapper.ModelMapper;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.example.demo.Dto.Userdto;
import com.example.demo.Entity.Role;
import com.example.demo.Entity.User;
import com.example.demo.Repository.RoleRepository;
import com.example.demo.Repository.UserRepository;

@ExtendWith(MockitoExtension.class)
class UserServiceImplTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private RoleRepository roleRepository;

    @Mock
    private ModelMapper modelMapper;

    @Mock
    private PasswordEncoder passwordEncoder;

    @InjectMocks
    private UserServiceImpl userService;

    private User user;
    private Role role;

    @BeforeEach
    void setUp() {
        role = new Role();
        role.setId(1L);
        role.setName("ROLE_STUDENT");

        user = new User();
        user.setId(1L);
        user.setName("John");
        user.setEmail("john@example.com");
        user.setPassword("encodedPassword");
        user.setRoles(Set.of(role));
    }

    @Test
    void createUser_shouldSaveUserAndReturnDto() {
        Userdto input = new Userdto();
        input.setName("John");
        input.setEmail("john@example.com");
        input.setPassword("123456");
        input.setRole("ROLE_STUDENT");

        when(userRepository.existsByEmail(input.getEmail())).thenReturn(false);
        when(passwordEncoder.encode("123456")).thenReturn("encodedPassword");
        when(roleRepository.findByName("ROLE_STUDENT")).thenReturn(Optional.of(role));
        when(userRepository.save(any(User.class))).thenReturn(user);

        Userdto result = userService.createUser(input);

        assertNotNull(result);
        assertEquals("John", result.getName());
        assertEquals("john@example.com", result.getEmail());
        assertEquals("ROLE_STUDENT", result.getRole());
        verify(userRepository).save(any(User.class));
    }

    @Test
    void createUser_shouldThrowWhenEmailAlreadyExists() {
        Userdto input = new Userdto();
        input.setEmail("john@example.com");

        when(userRepository.existsByEmail(input.getEmail())).thenReturn(true);

        RuntimeException exception = assertThrows(RuntimeException.class, () -> userService.createUser(input));

        assertEquals("User already exists with this email", exception.getMessage());
    }

    @Test
    void getUserByEmail_shouldReturnMappedDto() {
        when(userRepository.findByEmail("john@example.com")).thenReturn(Optional.of(user));
        when(modelMapper.map(user, Userdto.class)).thenReturn(new Userdto());

        Userdto result = userService.getUserbyEmail("john@example.com");

        assertNotNull(result);
        verify(userRepository).findByEmail("john@example.com");
    }

    @Test
    void getAllUsers_shouldReturnDtos() {
        when(userRepository.findAll()).thenReturn(List.of(user));

        List<Userdto> result = userService.getAllUsers();

        assertEquals(1, result.size());
        assertEquals("John", result.get(0).getName());
    }

    @Test
    void updateUserRole_shouldUpdateAndReturnDto() {
        when(userRepository.findById(1L)).thenReturn(Optional.of(user));
        when(roleRepository.findByName("ROLE_ADMIN")).thenReturn(Optional.of(role));
        when(userRepository.save(any(User.class))).thenReturn(user);

        Userdto result = userService.updateUserRole(1L, "ROLE_ADMIN");

        assertNotNull(result);
        assertEquals("ROLE_STUDENT", result.getRole());
    }
}
