package lk.ijse.driving_school_orm.bo.custom;

import lk.ijse.driving_school_orm.bo.SuperBO;
import lk.ijse.driving_school_orm.dto.CourseDTO;
import lk.ijse.driving_school_orm.dto.EnrollDTO;
import lk.ijse.driving_school_orm.dto.InstructorDTO;

import java.sql.SQLException;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public interface EnrollBO extends SuperBO {
    List<EnrollDTO> getAllEnroll() throws SQLException;

    boolean saveEnroll(EnrollDTO enrollDTO) throws SQLException;

    String getNextId() throws SQLException;

    boolean deleteEnroll(String id) throws SQLException;

    boolean updateEnroll(EnrollDTO enrollDTO)throws SQLException;



    Optional<EnrollDTO> findById(String enrollId);

    Optional<CourseDTO> getCourseById(String courseId);



}
