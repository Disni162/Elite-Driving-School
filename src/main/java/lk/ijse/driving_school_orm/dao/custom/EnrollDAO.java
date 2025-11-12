package lk.ijse.driving_school_orm.dao.custom;

import lk.ijse.driving_school_orm.dao.CrudDAO;
import lk.ijse.driving_school_orm.entity.Enroll;
import lk.ijse.driving_school_orm.entity.Instructor;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public interface EnrollDAO extends CrudDAO<Enroll> {
    String getNextId() throws SQLException;
    Enroll find(String EnrollId) throws SQLException;

    List<Enroll> getAll() throws SQLException;

    Optional<Enroll> findById(String enrollId) throws SQLException;

    boolean save(Enroll enroll);

    boolean update(Enroll enroll);

    boolean delete(String id);


}
