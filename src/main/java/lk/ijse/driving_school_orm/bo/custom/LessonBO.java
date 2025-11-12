package lk.ijse.driving_school_orm.bo.custom;

import lk.ijse.driving_school_orm.bo.SuperBO;
import lk.ijse.driving_school_orm.dto.LessonDTO;
import lk.ijse.driving_school_orm.dto.StudentDTO;

import java.sql.SQLException;
import java.util.List;

public interface LessonBO  extends SuperBO {
    List<LessonDTO> getAllLesson() throws SQLException;

    boolean saveLesson(LessonDTO dto) throws SQLException;

    boolean updateLesson(LessonDTO dto) throws SQLException;

    boolean deleteLesson(String id) throws SQLException;

    String getNextId() throws SQLException;
}
