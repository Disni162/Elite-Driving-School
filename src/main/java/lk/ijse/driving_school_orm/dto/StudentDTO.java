package lk.ijse.driving_school_orm.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@AllArgsConstructor
@Getter
@Setter
@NoArgsConstructor
public class StudentDTO {
    private String  student_id;
    private String name;
    private LocalDate dob;
    private String contact;
    private LocalDate registration_date;
}
