package lk.ijse.driving_school_orm.dao.custom;

import lk.ijse.driving_school_orm.dao.CrudDAO;
import lk.ijse.driving_school_orm.entity.Instructor;
import lk.ijse.driving_school_orm.entity.Lesson;

import java.sql.SQLException;
import java.util.List;

public interface LessonDAO extends CrudDAO<Lesson> {
    String getNextId() throws SQLException;
    Lesson find(String LessonId) throws SQLException;

    List<Lesson> getAll() throws SQLException;

    String getLastId() throws SQLException;
}
