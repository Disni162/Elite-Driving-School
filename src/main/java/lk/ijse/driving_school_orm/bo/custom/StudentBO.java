package lk.ijse.driving_school_orm.bo.custom;

import lk.ijse.driving_school_orm.bo.SuperBO;
import lk.ijse.driving_school_orm.dto.StudentDTO;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.List;

public interface StudentBO extends SuperBO {
    List<StudentDTO> getAllStudent() throws SQLException;

    boolean saveStudent(StudentDTO dto) throws SQLException;

    boolean updateStudent(StudentDTO dto) throws SQLException;

    boolean deleteStudent(String id) throws SQLException;

    String getNextId() throws SQLException;

    BigDecimal getTotalCourseFeeByStudent(String studentId);

    List<String> getAllStudentIds();
}
