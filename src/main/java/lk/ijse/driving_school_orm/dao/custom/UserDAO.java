package lk.ijse.driving_school_orm.dao.custom;

import lk.ijse.driving_school_orm.dao.CrudDAO;
import lk.ijse.driving_school_orm.entity.User;

import java.sql.SQLException;
import java.util.Optional;

public interface UserDAO extends CrudDAO<User> {
    String getNextId() throws SQLException;
    Optional<User> searchById(String s) throws SQLException;


//    List<String> getAllIds() throws SQLException;

//    Optional<User> findById(String id) throws SQLException;
}
