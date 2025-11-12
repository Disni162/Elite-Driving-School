package lk.ijse.driving_school_orm.bo.custom;

import lk.ijse.driving_school_orm.bo.SuperBO;
import lk.ijse.driving_school_orm.dto.UserDto;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public interface UserBo extends SuperBO {
    List<UserDto> getAll() throws SQLException;

    boolean save(UserDto dto) throws SQLException;

    boolean update(UserDto dto) throws SQLException;

    boolean delete(String id) throws SQLException;

    String getNextId() throws SQLException;
    UserDto findById(String id) throws SQLException;




}
