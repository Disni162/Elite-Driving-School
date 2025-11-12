package lk.ijse.driving_school_orm.dto;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
public class InstructorDTO {
    private String id;
    private String name;
    private String address;
    private String contact;
}
