package lk.ijse.driving_school_orm.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "students")
public class Student {
    @Id
    private String student_id;

    @Column( nullable = false)
    private String name;

    @Column(unique = true, nullable = false)
    private String contact;

    @Column( nullable = false)
    private LocalDate dob;

    @Column( nullable = false)
    private LocalDate registration_date;

//    @OneToMany(mappedBy = "student", cascade = CascadeType.ALL, fetch = FetchType.EAGER , orphanRemoval = true)
//    private List<Payment> payments = new ArrayList<>();


    @OneToMany(mappedBy = "student",cascade = CascadeType.ALL , fetch = FetchType.EAGER , orphanRemoval = true)
    private List<Lesson> lessons = new ArrayList<>();

    @OneToMany(mappedBy = "student", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Enroll> enrolls = new ArrayList<>();

}
