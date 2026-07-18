package com.example.demo.ServiceImplementation;
import java.util.List;
import java.util.Set;
import com.example.demo.Dto.Userdto;
import com.example.demo.Entity.Role;
import com.example.demo.Entity.User;
import com.example.demo.Exception.ResourceNotFoundException;
import com.example.demo.Repository.RoleRepository;
import com.example.demo.Repository.UserRepository;
import com.example.demo.Service.UserService;
import lombok.AllArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor

public class UserServiceImpl implements UserService{

    private  UserRepository userRepository;
    private RoleRepository roleRepository;
     private ModelMapper modelMapper;
     private PasswordEncoder passwordEncoder;

    @Override
    public Userdto createUser(Userdto userdto) {

         if (userRepository.existsByEmail(userdto.getEmail())) {
        throw new RuntimeException("User already exists with this email"); }

    User user = new User();

    user.setName(userdto.getName());
    user.setEmail(userdto.getEmail());
    user.setPassword(passwordEncoder.encode(userdto.getPassword()));

    Role role1 = roleRepository.findByName(userdto.getRole()) .orElseThrow(() -> new RuntimeException("Role not found"));
    user.setRoles(Set.of(role1));

    User savedUser = userRepository.save(user);

    // return modelMapper.map(savedUser, Userdto.class);

    Userdto dto = new Userdto();

dto.setId(savedUser.getId());
dto.setName(savedUser.getName());
dto.setEmail(savedUser.getEmail());

dto.setRole( savedUser.getRoles() .stream() .findFirst().map(role -> role.getName()).orElse(""));

return dto;

    }


       @Override
    public Userdto getUserbyEmail (String email) {

        User user = userRepository.findByEmail( email)
          .orElseThrow(()-> new ResourceNotFoundException("user" , "Email" , "Email ID "));

        return modelMapper.map (user,Userdto.class);
     }

    @Override
    public List<Userdto> getAllUsers() {
       
        // List <User> users =  userRepository.findAll();
        // return users.stream().map( user-> modelMapper.map(user, Userdto.class)).toList();

         List<User> users = userRepository.findAll();

    return users.stream().map(user -> {

        Userdto dto = new Userdto();
        dto.setId(user.getId());
        dto.setName(user.getName());
        dto.setEmail(user.getEmail());

        String role = user.getRoles().stream().findFirst().map(r -> r.getName()).orElse("");

        dto.setRole(role);
        return dto;

    }).toList();

    }

     @Override
public void deleteUserByEmail(String email) {

    User user = userRepository.findByEmail(email) .orElseThrow(() ->     new RuntimeException("User not found"));
    userRepository.delete(user);
}


        @Override
        public Userdto updateUserRole(Long userId, String roleName) {
        

              User user = userRepository.findById(userId)
            .orElseThrow(() -> new ResourceNotFoundException("User", "id", "userId"));

             Role role = roleRepository.findByName(roleName)
            .orElseThrow(() -> new RuntimeException("Role not found"));

    user.setRoles(Set.of(role));

    User updatedUser = userRepository.save(user);

    Userdto dto = new Userdto();
    dto.setId(updatedUser.getId());
    dto.setName(updatedUser.getName());
    dto.setEmail(updatedUser.getEmail());
    dto.setRole(role.getName());

    return dto;
      
}


        @Override
        public Userdto updateProfile(Userdto userdto) {
          
              User user = userRepository.findById(userdto.getId()) .orElseThrow(() -> new ResourceNotFoundException("User", "Id", userdto.getId().toString()));

    // if (!user.getEmail().equals(userdto.getEmail())
    //         && userRepository.existsByEmail(userdto.getEmail())) {
    //     throw new RuntimeException("Email already exists.");
    // }

    // user.setName(userdto.getName());
    // user.setEmail(userdto.getEmail());
user.setName(userdto.getName());

// Keep the existing email
user.setEmail(user.getEmail());

    if (userdto.getPassword() != null && !userdto.getPassword().isBlank()) {
        user.setPassword(passwordEncoder.encode(userdto.getPassword()));
    }

    User updatedUser = userRepository.save(user);

    return modelMapper.map(updatedUser, Userdto.class);

        }

   
}



