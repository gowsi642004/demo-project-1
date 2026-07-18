package com.example.demo.Entity;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name= "users")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
      @Column(nullable = false)
    private String name;
      @Column(nullable = false,unique = true)
    private String email;
   @Column(nullable = false)
    private String password;

    @Column(name = "reset_token")
private String resetToken;

@Column(name = "token_expiry")
private LocalDateTime tokenExpiry;

    @JoinTable (

         name="users_roles",
         joinColumns = @JoinColumn (name= "user_id",referencedColumnName = "id"),
         inverseJoinColumns = @JoinColumn (name = "roles_id", referencedColumnName = "id") 
    )
    @ManyToMany(fetch = FetchType.EAGER)
    private Set<Role> roles = new HashSet<>();

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
private List<Enrollment> enrollments;

  
    
}
