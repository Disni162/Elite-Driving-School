package lk.ijse.driving_school_orm.dto.tm;

import lk.ijse.driving_school_orm.dto.CourseDTO;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@Getter
@Setter
@NoArgsConstructor
public class CourseTM extends CourseDTO {
    private String id;
    private String name;
    private String duration;
    private String fee;
}
