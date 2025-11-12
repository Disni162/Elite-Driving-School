package lk.ijse.driving_school_orm.bo.custom;

import lk.ijse.driving_school_orm.bo.SuperBO;
import lk.ijse.driving_school_orm.dto.CourseDTO;

import java.sql.SQLException;
import java.util.List;

public interface CourseBO extends SuperBO {




    List<CourseDTO> getAllCourses() throws SQLException  ;


    boolean saveCourses(CourseDTO courseDTO) throws SQLException ;
    boolean updateCourses(CourseDTO courseDTO) throws SQLException;
    boolean deleteCourses(String id) throws SQLException;

        String getNextId() throws SQLException;

}
