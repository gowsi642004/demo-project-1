package com.example.demo.Entity;
import java.util.List;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "courses")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Course {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private String courseName;
    @Column(nullable = false)
    private String description;
    @Column(nullable = false)
    private String duration;
     @Column(nullable = false)
    private String mediaUrl;
    @Column(nullable = false)
private Double price;


   private boolean approved = false;

       @OneToMany(mappedBy = "course")
    private List<Enrollment> enrollments;

    @OneToMany(mappedBy = "course", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
   private List<Lesson> lessons;

   @ManyToOne
@JoinColumn(name = "instructor_id")
private User instructor;
     
  //  @JoinColumn(name = "students_id")
  //  @ManyToOne
  //  private User students;

   // @JoinColumn(name = "lessons_id")
  // @OneToMany
  //  private List<Lesson>lessons;

}
