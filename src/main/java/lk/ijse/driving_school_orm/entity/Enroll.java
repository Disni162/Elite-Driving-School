package lk.ijse.driving_school_orm.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.util.List;

@Table(name = "enroll")
@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Enroll {
        @Id
        private String id;

        @Column(nullable = false)
        private Double fee;

        @Column(nullable = false)
        private LocalDate date;


        @ManyToOne
        @JoinColumn(name = "student_id",nullable = false)
        private Student student;

        @ManyToOne
        @JoinColumn(name = "course_id",nullable = false)
        private Courses course;

        @Column(nullable = false)
        private String method;

        @Column(nullable = false)
        private String status;


}
