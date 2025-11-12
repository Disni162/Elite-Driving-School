package lk.ijse.driving_school_orm.bo.custom.impl;

import lk.ijse.driving_school_orm.bo.custom.UserBo;
import lk.ijse.driving_school_orm.bo.util.EntityDTOConverter;
import lk.ijse.driving_school_orm.dao.DAOFactory;
import lk.ijse.driving_school_orm.dao.DAOTypes;
import lk.ijse.driving_school_orm.dao.custom.StudentDAO;
import lk.ijse.driving_school_orm.dao.custom.UserDAO;
import lk.ijse.driving_school_orm.dto.UserDto;
import lk.ijse.driving_school_orm.entity.User;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class UserBOImpl implements UserBo {

    private final EntityDTOConverter entityDTOConverter = new EntityDTOConverter();
    private final UserDAO userDAO = DAOFactory.getInstance().getDAO(DAOTypes.User);
    @Override
    public List<UserDto> getAll() throws SQLException {
      return List.of();
    }

    @Override
    public boolean save(UserDto dto) throws SQLException {
        User user = entityDTOConverter.getUser(dto);
        return userDAO.save(user);
    }

    @Override
    public boolean update(UserDto dto) throws SQLException {
        User user = entityDTOConverter.getUser(dto);
        return userDAO.update(user);
    }

    @Override
    public boolean delete(String id) throws SQLException {
        return userDAO.delete(id);
    }

    @Override
    public String getNextId() throws SQLException {
        String lastId = userDAO.getNextId();
        char tableChar = 'U';
        if (lastId != null) {
            String lastIdNumberString = lastId.substring(1);
            int lastIdNumber = Integer.parseInt(lastIdNumberString);
            int nextIdNumber = lastIdNumber + 1;
            return String.format(tableChar + "%03d", nextIdNumber);
        }
        return tableChar + "001";
    }

    @Override
    public UserDto findById(String id) throws SQLException {
        Optional<User> optionalUser = userDAO.searchById(id);
        return optionalUser.map(entityDTOConverter::getUserDTO).orElse(null);
    }
}

