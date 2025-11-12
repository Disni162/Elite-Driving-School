package lk.ijse.driving_school_orm.dao.custom.impl;

import lk.ijse.driving_school_orm.config.FactoryConfiguration;
import lk.ijse.driving_school_orm.dao.custom.InstructorDAO;
import lk.ijse.driving_school_orm.entity.Courses;
import lk.ijse.driving_school_orm.entity.Instructor;
import lk.ijse.driving_school_orm.entity.Student;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public class InstructorDAOImpl  implements InstructorDAO {
    private FactoryConfiguration factoryConfiguration = FactoryConfiguration.getInstance();

    @Override
    public String getNextId() throws SQLException {
        Session session  = factoryConfiguration.getSession();
        try{
            Query<String> query = session.createQuery("SELECT id FROM Instructor   ORDER BY id DESC" , String.class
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
    public Instructor find(String InstructorId) throws SQLException {
        return null;
    }

    @Override
    public List<Instructor> getAll() throws SQLException {
        Session session = factoryConfiguration.getSession();
        try {
            Query<Instructor> query = session.createQuery("from Instructor ", Instructor.class);
            List<Instructor> instructorList = query.list();
            return instructorList;
        } finally {
            session.close();
        }
    }

    @Override
    public Optional<Instructor> findById(String instructorId) {
        Session session = factoryConfiguration.getSession();
        Transaction transaction = session.beginTransaction();

        try {
            Instructor instructor = session.get(Instructor.class, instructorId);
            return Optional.ofNullable(instructor);
        } catch (Exception e) {
            e.printStackTrace();
            transaction.rollback();
        } finally {
            session.close();
        }
        return Optional.empty();
    }


    @Override
    public String getLastId() throws SQLException {
        Session session = factoryConfiguration.getSession();
        try {
            Query<String> query = session.createQuery(
                    "SELECT  instructor_id    FROM Instructor instructor ORDER BY instructor_id DESC",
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
    public boolean save(Instructor instructor) throws SQLException {
        Session session = null;
        Transaction x = null;

        try{
            session = factoryConfiguration.getSession();
            x = session.beginTransaction();

            session.persist(instructor);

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
    public boolean update(Instructor instructor) throws SQLException {
        Session session = null;
        Transaction x = null;

        try{
            session = factoryConfiguration.getSession();
            x = session.beginTransaction();

            Instructor updatedInstructor = session.get(Instructor.class , instructor.getInstructor_id());
            updatedInstructor.setInstructor_name(instructor.getInstructor_name());
            updatedInstructor.setInstuctorAddress(instructor.getInstuctorAddress());
            updatedInstructor.setContact(instructor.getContact());

            session.merge(updatedInstructor);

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

           Instructor deleteInstructor = session.get(Instructor.class, id);

            if (deleteInstructor == null) {
                x.rollback();
                return false;
            }
            deleteInstructor.getLessons().clear();
            session.remove(deleteInstructor);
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

