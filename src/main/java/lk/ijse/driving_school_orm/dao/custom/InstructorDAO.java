package lk.ijse.driving_school_orm.dao.custom;

import lk.ijse.driving_school_orm.dao.CrudDAO;
import lk.ijse.driving_school_orm.entity.Instructor;
import lk.ijse.driving_school_orm.entity.Student;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public interface InstructorDAO extends CrudDAO<Instructor> {
    String getNextId() throws SQLException;
    Instructor find(String InstructorId) throws SQLException;

    List<Instructor> getAll() throws SQLException;

    Optional<Instructor> findById(String instructorId);
}
