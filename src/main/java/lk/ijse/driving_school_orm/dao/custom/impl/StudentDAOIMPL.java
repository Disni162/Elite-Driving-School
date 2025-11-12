package lk.ijse.driving_school_orm.dao.custom.impl;

import lk.ijse.driving_school_orm.config.FactoryConfiguration;
import lk.ijse.driving_school_orm.dao.custom.StudentDAO;
import lk.ijse.driving_school_orm.entity.Lesson;
import lk.ijse.driving_school_orm.entity.Student;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public class StudentDAOIMPL implements StudentDAO {
    private FactoryConfiguration factoryConfiguration = FactoryConfiguration.getInstance();
    @Override
    public String getNextId() throws SQLException {
        Session session  = factoryConfiguration.getSession();
        try{
            Query<String> query = session.createQuery("SELECT s.id FROM Student  s ORDER BY s.id DESC" , String.class
            ).setMaxResults(1);
            List<String> ids = query.list();
            if(ids.isEmpty()){
                return null;
            }
            return ids.get(0);
        }finally{
            session.close();
        }
    }

    @Override
    public Student find(String selectedStudentId) throws SQLException {
        return null;
    }

    @Override
    public List<Student> getAll() throws SQLException {
        Session session = factoryConfiguration.getSession();
        try {
            Query<Student> query = session.createQuery("from Student ", Student.class);
            List<Student> studentList = query.list();
            return studentList;
        } finally {
            session.close();
        }

    }

    @Override
    public Optional<Student> findById(String studentId) {
        Session session = factoryConfiguration.getSession();
        try {
            Student student = session.get(Student.class, studentId);
            return Optional.ofNullable(student);
        }finally {
            session.close();
        }
    }

    @Override
    public String getLastId() throws SQLException {
        Session session = factoryConfiguration.getSession();
        try {
            Query<String> query = session.createQuery(
                    "SELECT     student_id FROM Student student ORDER BY student_id DESC",
                    String.class
            ).setMaxResults(1);
            List<String> list = query.list();
            if (list.isEmpty()) {
                return null;
            }
            return list.get(0);
        } finally {
            session.close();
        }

    }

    @Override
    public boolean save(Student student) throws SQLException {
        Session session = null;
        Transaction x = null;

        try{
            session = factoryConfiguration.getSession();
            x = session.beginTransaction();

            session.persist(student);

            x.commit();
            return true;
        }catch (Exception e){
            e.printStackTrace();
            if(x == null){
                x.rollback();
            }
            return false;
        }finally{
            if(session != null){
                session.close();
            }
        }
    }

    @Override
    public boolean update(Student student) throws SQLException {
        Session session = null;
        Transaction x = null;

        try{
            session = factoryConfiguration.getSession();
            x = session.beginTransaction();

            Student updatedStudent = session.get(Student.class , student.getStudent_id());
            updatedStudent.setContact(student.getContact());
            updatedStudent.setName(student.getName());
            updatedStudent.setRegistration_date(student.getRegistration_date());
            updatedStudent.setDob(student.getDob());

            session.merge(updatedStudent);

            x.commit();
            return true;
        }catch (Exception e){
            e.printStackTrace();
            if(x == null){
                x.rollback();
            }
            return false;
        }finally{
            if(session != null){
                session.close();
            }
        }
    }

    @Override
    public boolean delete(String id) throws SQLException {
        Session session = null;
        Transaction x = null;

        try {
            session = factoryConfiguration.getSession();
            x = session.beginTransaction();

            Student deleteStudent = session.get(Student.class, id);

            if (deleteStudent == null) {
                x.rollback();
                return false;
            }

            session.remove(deleteStudent);
            x.commit();
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            if (x == null) {
                x.rollback();
            }
            return false;
        } finally {
            if (session != null) {
                session.close();
            }
        }
    }
}
