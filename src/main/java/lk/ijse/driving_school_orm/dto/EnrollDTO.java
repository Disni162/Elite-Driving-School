package lk.ijse.driving_school_orm.dto;

import lombok.*;

import java.time.LocalDate;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
public class EnrollDTO {
    private String enrollId;
    private Double fee;
    private LocalDate enrollDate;
    private String studentId;
    private String courseId;
    private String method;
    private String status;





}
