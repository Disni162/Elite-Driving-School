package lk.ijse.driving_school_orm.dto;

import lombok.*;

import java.time.LocalDate;
import java.time.LocalTime;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
public class LessonDTO {
    private String LessonId;
    private String StudentId;
    private String InstructorId;
    private String CourseId;
    private LocalDate date;
    private LocalTime time;
    private String status;


}
