package lk.ijse.driving_school_orm.dao.custom;

import lk.ijse.driving_school_orm.dao.CrudDAO;
import lk.ijse.driving_school_orm.entity.Courses;
import lk.ijse.driving_school_orm.entity.Student;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public interface CourseDAO extends CrudDAO<Courses> {
    String getNextId() throws SQLException;
    Courses find(String selectedCourseId) throws SQLException;
    boolean delete(String selectedCourseId) throws SQLException;

    Optional<Courses> findById(String courseId);
}



