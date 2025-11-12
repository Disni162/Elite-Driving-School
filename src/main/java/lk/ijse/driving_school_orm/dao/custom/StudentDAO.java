package lk.ijse.driving_school_orm.dao.custom;

import lk.ijse.driving_school_orm.dao.CrudDAO;
import lk.ijse.driving_school_orm.entity.Student;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public interface StudentDAO extends CrudDAO<Student> {
    String getNextId() throws SQLException;
    Student find(String selectedStudentId) throws SQLException;

    List<Student> getAll() throws SQLException;

    Optional<Student> findById(String studentId);
}
