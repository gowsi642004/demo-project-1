package com.example.demo.Service;

import java.util.List;
import org.springframework.stereotype.Service;
import com.example.demo.Dto.Userdto;

@Service
public interface UserService {

    Userdto createUser(Userdto userdto);

    Userdto getUserbyEmail (String email);

    // Userdto updateUser (Userdto userdto);

    Userdto updateUserRole(Long userId, String roleName);

    Userdto updateProfile(Userdto userdto);

    List<Userdto> getAllUsers();

    void deleteUserByEmail(String email);
 
}
