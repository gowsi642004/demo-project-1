
// package com.example.demo.Repository;
// import static org.junit.jupiter.api.Assertions.*;
// import java.time.LocalDateTime;
// import java.util.HashSet;
// import java.util.Optional;
// import java.util.Set;
// import org.junit.jupiter.api.BeforeEach;
// import org.junit.jupiter.api.Test;
// import org.springframework.beans.factory.annotation.Autowired;
// import com.example.demo.Entity.Role;
// import com.example.demo.Entity.User;
// import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
// import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

// @DataJpaTest
// @AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.ANY)
// class UserRepositoryTest {

//     @Autowired
//     private UserRepository userRepository;

//     @Autowired
//     private RoleRepository roleRepository;

//     private User user;

//     @BeforeEach
//     void setUp() {

//         System.out.println("========== Setting up UserRepository Test ==========");

//         Role role = new Role();
//         role.setName("ROLE_STUDENT");
//         role = roleRepository.save(role);

//         Set<Role> roles = new HashSet<>();
//         roles.add(role);

//         user = new User();
//         user.setName("John");
//         user.setEmail("john@example.com");
//         user.setPassword("123456");
//         user.setResetToken("RESET123");
//         user.setTokenExpiry(LocalDateTime.now().plusMinutes(15));
//         user.setRoles(roles);

//         userRepository.save(user);
//     }

//     @Test
//     void testFindByEmail() {

//         System.out.println("Running testFindByEmail()");

//         Optional<User> foundUser = userRepository.findByEmail("john@example.com");

//         assertTrue(foundUser.isPresent());
//         assertEquals("John", foundUser.get().getName());

//         System.out.println("✓ testFindByEmail Passed");
//     }

//     @Test
//     void testFindByName() {

//         System.out.println("Running testFindByName()");

//         Optional<User> foundUser = userRepository.findByName("John");

//         assertTrue(foundUser.isPresent());
//         assertEquals("john@example.com", foundUser.get().getEmail());

//         System.out.println("✓ testFindByName Passed");
//     }

//     @Test
//     void testExistsByEmail() {

//         System.out.println("Running testExistsByEmail()");

//         boolean exists = userRepository.existsByEmail("john@example.com");

//         assertTrue(exists);

//         System.out.println("✓ testExistsByEmail Passed");
//     }

//     @Test
//     void testCountByRolesName() {

//         System.out.println("Running testCountByRolesName()");

//         long count = userRepository.countByRoles_Name("ROLE_STUDENT");

//         assertEquals(1, count);

//         System.out.println("✓ testCountByRolesName Passed");
//     }

//     @Test
//     void testFindByResetToken() {

//         System.out.println("Running testFindByResetToken()");

//         Optional<User> foundUser = userRepository.findByResetToken("RESET123");

//         assertTrue(foundUser.isPresent());
//         assertEquals("john@example.com", foundUser.get().getEmail());

//         System.out.println("✓ testFindByResetToken Passed");
//     }

// }

package com.example.demo.Repository;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Optional;
import java.util.Set;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.ActiveProfiles;
import com.example.demo.Entity.Role;
import com.example.demo.Entity.User;

@DataJpaTest
@ActiveProfiles("test")
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.ANY)
class UserRepositoryTest {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RoleRepository roleRepository;

    @BeforeEach
    void setUp() {
        Role role = new Role();
        role.setName("ROLE_STUDENT");
        role = roleRepository.save(role);

        Set<Role> roles = new HashSet<>();
        roles.add(role);

        User user = new User();
        user.setName("John");
        user.setEmail("john@example.com");
        user.setPassword("123456");
        user.setResetToken("RESET123");
        user.setTokenExpiry(LocalDateTime.now().plusMinutes(15));
        user.setRoles(roles);

        userRepository.save(user);
    }

    @Test
    void testFindByEmail() {
        Optional<User> foundUser = userRepository.findByEmail("john@example.com");

        assertTrue(foundUser.isPresent());
        assertEquals("John", foundUser.get().getName());
    }

    @Test
    void testFindByName() {
        Optional<User> foundUser = userRepository.findByName("John");

        assertTrue(foundUser.isPresent());
        assertEquals("john@example.com", foundUser.get().getEmail());
    }

    @Test
    void testExistsByEmail() {
        boolean exists = userRepository.existsByEmail("john@example.com");
        assertTrue(exists);
    }

    @Test
    void testCountByRolesName() {
        long count = userRepository.countByRoles_Name("ROLE_STUDENT");
        assertEquals(1, count);
    }

    @Test
    void testFindByResetToken() {
        Optional<User> foundUser = userRepository.findByResetToken("RESET123");

        assertTrue(foundUser.isPresent());
        assertEquals("john@example.com", foundUser.get().getEmail());
    }
}