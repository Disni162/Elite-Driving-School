package lk.ijse.driving_school_orm.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@Getter
@Setter
@NoArgsConstructor
public class CourseDTO {
    private String id;
    private String name;
    private String duration;
    private String fee;

    public CourseDTO(String courseId, String courseName, String duration, double fee) {
    }

    public Object getCourse_id() {
        return id;
    }
}
