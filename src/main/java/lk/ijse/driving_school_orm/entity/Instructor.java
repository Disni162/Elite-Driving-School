package lk.ijse.driving_school_orm.entity;

import jakarta.persistence.*;
import lk.ijse.driving_school_orm.entity.Lesson;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name="instructors")
public class Instructor {


    @Id
    private String instructor_id;

    @Column(nullable = false)
    private String instructor_name;

    @Column
    public String InstuctorAddress;

    @Column(unique = true,nullable = false)
    private String contact;


    @OneToMany(mappedBy = "instructor" , cascade = CascadeType.REMOVE, fetch = FetchType.EAGER , orphanRemoval = true)
    private List<Lesson> lessons = new ArrayList<>();



}