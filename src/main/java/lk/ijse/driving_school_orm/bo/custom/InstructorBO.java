package lk.ijse.driving_school_orm.bo.custom;

import lk.ijse.driving_school_orm.bo.SuperBO;
import lk.ijse.driving_school_orm.dto.InstructorDTO;
import lk.ijse.driving_school_orm.dto.StudentDTO;

import java.sql.SQLException;
import java.util.List;

public interface InstructorBO extends SuperBO {
    List<InstructorDTO> getAllInstructors() throws SQLException;

    boolean saveInstructors(InstructorDTO dto) throws SQLException;

    boolean updateInstructors(InstructorDTO dto) throws SQLException;

    boolean deleteInstructors(String id) throws SQLException;

    String getNextId() throws SQLException;

}
