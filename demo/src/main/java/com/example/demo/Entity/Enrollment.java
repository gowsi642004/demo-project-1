package com.example.demo.Entity;
import java.time.LocalDateTime;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table (name = "enrollment")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Enrollment {

    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)

    private Long id;

    @JoinColumn(name="user_id")
    @ManyToOne
     private User user;

    @JoinColumn(name ="course_id") 
    @ManyToOne
    private Course course;

      private LocalDateTime enrolledAt ;
   
}

// = LocalDateTime.now();
 // @JoinTable ( name="EnrollStudents",
    //     joinColumns =  @JoinColumn (name="student_id", referencedColumnName="id"),
    //     inverseJoinColumns =  @JoinColumn(name="course_id", referencedColumnName = "id"))
    //    @ManyToOne
    //  private Course course;
    //  @ManyToOne
    //   private User students;

