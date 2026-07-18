package com.example.demo.Configuration;
import java.util.Set;
import java.util.stream.Collectors;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import com.example.demo.Entity.User;
import com.example.demo.Repository.UserRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {

    private final UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {

        User user = userRepository.findByEmail(email) .orElseThrow(() -> new UsernameNotFoundException("User not found"));

//         System.out.println(user.getEmail());
// System.out.println(user.getPassword());
// System.out.println(user.getRoles());

        Set<SimpleGrantedAuthority> authorities =  user.getRoles()  .stream()
                 .map(role -> new SimpleGrantedAuthority( role.getName() )) .collect(Collectors.toSet());
      
         return new org.springframework.security.core.userdetails.User(
                user.getEmail(),
                user.getPassword(),
                authorities );
    }
}


// public class CustomUserDetailsService implements UserDetailsService {
//     private UserRepository userRepository;
//     @Override
//     public UserDetails loadUserByUsername(String nameOrEmail) throws UsernameNotFoundException {  
//          User user = userRepository.findByNameOrEmail(nameOrEmail, nameOrEmail)
//                 .orElseThrow(() -> new UsernameNotFoundException("User not exists by Username or Email"));
//         Set<SimpleGrantedAuthority> authorities = user.getRoles().stream()
//                 .map(role -> new SimpleGrantedAuthority(role.getName()))
//                 .collect(Collectors.toSet());
//         org.springframework.security.core.userdetails.User _user =
//                 new org.springframework.security.core.userdetails.User(
//                         nameOrEmail,
//                         user.getPassword(),
//                         authorities
//                 );        return _user;    } }

