package lk.ijse.driving_school_orm.dao.custom.impl;

import lk.ijse.driving_school_orm.config.FactoryConfiguration;
import lk.ijse.driving_school_orm.dao.custom.EnrollDAO;
import lk.ijse.driving_school_orm.entity.Courses;
import lk.ijse.driving_school_orm.entity.Enroll;
import lk.ijse.driving_school_orm.entity.Instructor;
import lk.ijse.driving_school_orm.entity.Student;
import org.hibernate.Session;
import org.hibernate.SharedSessionContract;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;



public class EnrollDAOImpl implements EnrollDAO {
    private FactoryConfiguration factoryConfiguration = FactoryConfiguration.getInstance();

    @Override
    public String getNextId() throws SQLException {
        Session session = factoryConfiguration.getSession();
        try {
            Query<String> query = session.createQuery("SELECT e.id FROM Enroll e ORDER BY e.id DESC",
                    String.class
            ).setMaxResults(1);
            List<String> ids = query.list();
            if (ids.isEmpty()) {
                return null;
            }
            return ids.get(0);
        }finally {
            session.close();
        }
    }

    @Override
    public Enroll find(String EnrollId) throws SQLException {
        return null;
    }

    @Override
    public List<Enroll> getAll() throws SQLException {
        Session session = factoryConfiguration.getSession();
        Transaction tx = session.beginTransaction();
        try {
            List<Enroll> list = session.createQuery("FROM Enroll", Enroll.class).list();
            tx.commit();
            return list;
        } catch (Exception e) {
            tx.rollback();
            throw e;
        } finally {
            session.close();
        }
    }

    @Override
    public String getLastId() throws SQLException {
        Session session = factoryConfiguration.getSession();
        try {
            Query<String> query = session.createQuery(
                    "SELECT id FROM Enroll enroll ORDER BY id DESC",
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
    public Optional<Enroll> findById(String enrollId) throws SQLException {
        Session session = factoryConfiguration.getSession();
        try {
            Enroll enroll = session.get(Enroll.class, enrollId);
            return Optional.ofNullable(enroll);
        } finally {
            session.close();
        }
    }

    @Override
    public boolean save(Enroll enroll) {
        Session session = factoryConfiguration.getSession();
        Transaction transaction = session.beginTransaction();
        try {
            session.persist(enroll);
            transaction.commit();
            return true;
        } catch (Exception e) {
            transaction.rollback();
            return false;
        } finally {
            session.close();
        }
    }

    @Override
    public boolean update(Enroll enroll) {
        Session session = factoryConfiguration.getSession();
        Transaction tx = session.beginTransaction();
        try {
            session.merge(enroll);
            tx.commit();
            return true;
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
            return false;
        } finally {
            session.close();
        }
    }

    @Override
    public boolean delete(String id) {
        Session session = null;
        Transaction tx = null;

        try {
            session = factoryConfiguration.getSession();
            tx = session.beginTransaction();

            Enroll enroll = session.get(Enroll.class, id);

            if (enroll != null) {

                if (enroll.getStudent() != null) {
                    Student student = enroll.getStudent();
                    student.getEnrolls().remove(enroll);
                    enroll.setStudent(null);
                }


                if (enroll.getCourse() != null) {
                    Courses course = enroll.getCourse();
                    course.getEnrolls().remove(enroll);
                    enroll.setCourse(null);
                }

                session.remove(enroll);
                tx.commit();
                return true;
            }

            return false;
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
            return false;
        } finally {
            if (session != null) session.close();
        }
    }




}
