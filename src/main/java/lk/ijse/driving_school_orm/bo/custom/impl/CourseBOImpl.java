//package lk.ijse.driving_school_orm.bo.custom.impl;
//
//import lk.ijse.driving_school_orm.bo.custom.CourseBO;
//import lk.ijse.driving_school_orm.bo.util.EntityDTOConverter;
//import lk.ijse.driving_school_orm.dao.DAOFactory;
//import lk.ijse.driving_school_orm.dao.DAOTypes;
//import lk.ijse.driving_school_orm.dao.custom.CourseDAO;
//import lk.ijse.driving_school_orm.dto.CourseDTO;
//import lk.ijse.driving_school_orm.dto.StudentDTO;
//import lk.ijse.driving_school_orm.entity.Courses;
//import lk.ijse.driving_school_orm.entity.Student;
//
//import java.sql.SQLException;
//import java.util.ArrayList;
//import java.util.List;
//
//public class CourseBOImpl  implements CourseBO {
//    private final EntityDTOConverter entityDTOConverter = new EntityDTOConverter();
//    private final CourseDAO courseDAO= DAOFactory.getInstance().getDAO(DAOTypes.Course);
//
//
//    @Override
//    public List<CourseDTO> getAllCourses() throws SQLException {
//        List<Courses> courses;
//        courses = courseDAO.getAll();
//
//        List<CourseDTO> courseDTOS = new ArrayList<>();
//        for (Courses courses1 : courses) {
//            courseDTOS.add(entityDTOConverter.getCourseDTO(courses1));
//        }
//
//        return courseDTOS;
//    }
//
//
//    @Override
//    public boolean saveCourses(CourseDTO courseDTO) throws SQLException {
//        Courses courses = entityDTOConverter.getCourse(courseDTO);
//        return courseDAO.save(courses);
//    }
//
//    @Override
//    public boolean updateCourses(CourseDTO courseDTO) throws SQLException {
//        Courses courses = entityDTOConverter.getCourse(courseDTO);
//        return courseDAO.update(courses);
//    }
//
//    @Override
//    public boolean deleteCourses(String id) throws SQLException {
//        return courseDAO.delete(id);
//    }
//
//    @Override
//    public String getNextId() throws SQLException {
//        String lastID = courseDAO.getNextId();
//        char tableChar ='C';
//        if(lastID != null){
//            String lastNumberString = lastID.substring(1);
//            int lastNumber = Integer.parseInt(lastNumberString);
//            int nextId = lastNumber + 1;
//            return String.format(tableChar + "%03d", nextId);
//        }
//        return tableChar + "001";
//    }
//
//}

package lk.ijse.driving_school_orm.bo.custom.impl;

import lk.ijse.driving_school_orm.bo.custom.CourseBO;
import lk.ijse.driving_school_orm.bo.util.EntityDTOConverter;
import lk.ijse.driving_school_orm.dao.DAOFactory;
import lk.ijse.driving_school_orm.dao.DAOTypes;
import lk.ijse.driving_school_orm.dao.custom.CourseDAO;
import lk.ijse.driving_school_orm.dto.CourseDTO;
import lk.ijse.driving_school_orm.entity.Courses;
import lk.ijse.driving_school_orm.config.FactoryConfiguration;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CourseBOImpl implements CourseBO {

    private final EntityDTOConverter entityDTOConverter = new EntityDTOConverter();
    private final CourseDAO courseDAO = DAOFactory.getInstance().getDAO(DAOTypes.Course);

    @Override
    public List<CourseDTO> getAllCourses() throws SQLException {
        try (Session session = FactoryConfiguration.getInstance().getSession()) {
            List<Courses> courses = courseDAO.getAll();
            List<CourseDTO> courseDTOS = new ArrayList<>();
            for (Courses c : courses) {
                courseDTOS.add(entityDTOConverter.getCourseDTO(c));
            }
            return courseDTOS;
        } catch (Exception e) {
            throw new SQLException(e);
        }
    }

    @Override
    public boolean saveCourses(CourseDTO courseDTO) throws SQLException {
        Transaction tx = null;
        try (Session session = FactoryConfiguration.getInstance().getSession()) {
            tx = session.beginTransaction();

            Courses courses = entityDTOConverter.getCourse(courseDTO);
            courseDAO.save(courses);

            tx.commit();
            return true;
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            throw new SQLException("Failed to save course", e);
        }
    }

    @Override
    public boolean updateCourses(CourseDTO courseDTO) throws SQLException {
        Transaction tx = null;
        try (Session session = FactoryConfiguration.getInstance().getSession()) {
            tx = session.beginTransaction();

            Courses courses = entityDTOConverter.getCourse(courseDTO);
            courseDAO.update(courses);

            tx.commit();
            return true;
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            throw new SQLException("Failed to update course", e);
        }
    }

    @Override
    public boolean deleteCourses(String id) throws SQLException {
        Transaction tx = null;
        try (Session session = FactoryConfiguration.getInstance().getSession()) {
            tx = session.beginTransaction();

            courseDAO.delete(id);

            tx.commit();
            return true;
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            throw new SQLException("Failed to delete course", e);
        }
    }

    @Override
    public String getNextId() throws SQLException {
        String lastID = courseDAO.getNextId();
        char tableChar ='C';
        if(lastID != null){
            String lastNumberString = lastID.substring(1);
            int lastNumber = Integer.parseInt(lastNumberString);
            int nextId = lastNumber + 1;
            return String.format(tableChar + "%03d", nextId);
        }
        return tableChar + "001";
    }
}

