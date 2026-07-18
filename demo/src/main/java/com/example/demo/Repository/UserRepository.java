package com.example.demo.Repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.demo.Entity.User;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User,Long>{

     Optional <User> findByEmail(String email);

     Optional <User>findByName(String name);

       boolean existsByEmail(String email);

        long countByRoles_Name(String roleName);

        Optional<User> findByResetToken(String resetToken);
    
}



