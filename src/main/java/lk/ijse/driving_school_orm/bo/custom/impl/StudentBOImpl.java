//package lk.ijse.driving_school_orm.bo.custom.impl;
//
//import lk.ijse.driving_school_orm.bo.BOFactory;
//import lk.ijse.driving_school_orm.bo.BOTypes;
//import lk.ijse.driving_school_orm.bo.custom.StudentBO;
//import lk.ijse.driving_school_orm.bo.util.EntityDTOConverter;
//import lk.ijse.driving_school_orm.dao.CrudDAO;
//import lk.ijse.driving_school_orm.dao.DAOFactory;
//import lk.ijse.driving_school_orm.dao.DAOTypes;
//import lk.ijse.driving_school_orm.dao.custom.StudentDAO;
//import lk.ijse.driving_school_orm.dto.StudentDTO;
//import lk.ijse.driving_school_orm.entity.Student;
//
//import java.math.BigDecimal;
//import java.sql.SQLException;
//import java.util.ArrayList;
//import java.util.List;
//
//public class StudentBOImpl implements StudentBO {
//    private final EntityDTOConverter entityDTOConverter = new EntityDTOConverter();
//    private final StudentDAO studentDAO = DAOFactory.getInstance().getDAO(DAOTypes.Student);
//    @Override
//    public List<StudentDTO> getAllStudent() throws SQLException {
//        List<Student> students;
//        students = studentDAO.getAll();
//
//        List<StudentDTO> studentDTOS = new ArrayList<>();
//        for (Student student : students) {
//            studentDTOS.add(entityDTOConverter.getStudentDTO(student));
//        }
//
//        return studentDTOS;
//    }
//
//    @Override
//    public boolean saveStudent(StudentDTO dto) throws SQLException {
//        Student student = entityDTOConverter.getStudent(dto);
//        return studentDAO.save(student);
//    }
//
//    @Override
//    public boolean updateStudent(StudentDTO dto) throws SQLException {
//        Student student = entityDTOConverter.getStudent(dto);
//        return studentDAO.update(student);
//    }
//
//    @Override
//    public boolean deleteStudent(String id) throws SQLException {
//        return studentDAO.delete(id);
//    }
//
//    @Override
//    public String getNextId() throws SQLException {
//        String lastID = studentDAO.getNextId();
//        char tableChar ='S';
//        if(lastID != null){
//            String lastNumberString = lastID.substring(1);
//            int lastNumber = Integer.parseInt(lastNumberString);
//            int nextId = lastNumber + 1;
//            return String.format(tableChar + "%03d", nextId);
//        }
//        return tableChar + "001";
//    }
//
//    @Override
//    public BigDecimal getTotalCourseFeeByStudent(String studentId) {
//        return null;
//    }
//
//    @Override
//    public List<String> getAllStudentIds() {
//        return List.of();
//    }
//}

package lk.ijse.driving_school_orm.bo.custom.impl;

import lk.ijse.driving_school_orm.bo.custom.StudentBO;
import lk.ijse.driving_school_orm.bo.util.EntityDTOConverter;
import lk.ijse.driving_school_orm.dao.DAOFactory;
import lk.ijse.driving_school_orm.dao.DAOTypes;
import lk.ijse.driving_school_orm.dao.custom.StudentDAO;
import lk.ijse.driving_school_orm.dto.StudentDTO;
import lk.ijse.driving_school_orm.entity.Student;
import lk.ijse.driving_school_orm.config.FactoryConfiguration;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class StudentBOImpl implements StudentBO {

    private final EntityDTOConverter entityDTOConverter = new EntityDTOConverter();
    private final StudentDAO studentDAO = DAOFactory.getInstance().getDAO(DAOTypes.Student);

    @Override
    public List<StudentDTO> getAllStudent() throws SQLException {
        try (Session session = FactoryConfiguration.getInstance().getSession()) {
            List<Student> students = studentDAO.getAll();
            List<StudentDTO> studentDTOS = new ArrayList<>();
            for (Student student : students) {
                studentDTOS.add(entityDTOConverter.getStudentDTO(student));
            }
            return studentDTOS;
        } catch (Exception e) {
            throw new SQLException(e);
        }
    }

    @Override
    public boolean saveStudent(StudentDTO dto) throws SQLException {
        Transaction tx = null;
        try (Session session = FactoryConfiguration.getInstance().getSession()) {
            tx = session.beginTransaction();

            Student student = entityDTOConverter.getStudent(dto);
            studentDAO.save(student);

            tx.commit();
            return true;
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            throw new SQLException("Failed to save student", e);
        }
    }

    @Override
    public boolean updateStudent(StudentDTO dto) throws SQLException {
        Transaction tx = null;
        try (Session session = FactoryConfiguration.getInstance().getSession()) {
            tx = session.beginTransaction();

            Student student = entityDTOConverter.getStudent(dto);
            studentDAO.update(student);

            tx.commit();
            return true;
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            throw new SQLException("Failed to update student", e);
        }
    }

    @Override
    public boolean deleteStudent(String id) throws SQLException {
        Transaction tx = null;
        try (Session session = FactoryConfiguration.getInstance().getSession()) {
            tx = session.beginTransaction();

            studentDAO.delete(id);

            tx.commit();
            return true;
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            throw new SQLException("Failed to delete student", e);
        }
    }

    @Override
    public String getNextId() throws SQLException {
        String lastID = studentDAO.getNextId();
        char tableChar ='S';
        if(lastID != null){
            String lastNumberString = lastID.substring(1);
            int lastNumber = Integer.parseInt(lastNumberString);
            int nextId = lastNumber + 1;
            return String.format(tableChar + "%03d", nextId);
        }
        return tableChar + "001";
    }

    @Override
    public BigDecimal getTotalCourseFeeByStudent(String studentId) {
        return null;
    }

    @Override
    public List<String> getAllStudentIds() {
        return List.of();
    }
}

