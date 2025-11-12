package lk.ijse.driving_school_orm.dao.custom.impl;

import lk.ijse.driving_school_orm.config.FactoryConfiguration;
import lk.ijse.driving_school_orm.dao.custom.CourseDAO;
import lk.ijse.driving_school_orm.entity.Courses;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public class CourseDAOImpl implements CourseDAO {
   private final FactoryConfiguration factoryConfiguration = FactoryConfiguration.getInstance();
    @Override
    public String getNextId() throws SQLException {
        Session session = factoryConfiguration.getSession();
        try {
            Query<String> query = session.createQuery(
                    "SELECT course_id FROM Courses ORDER BY course_id DESC"
                    , String.class
            ).setMaxResults(1);
            List<String> list = query.list();
            if (list.isEmpty()) {
                return null;
            }
            return list.get(0);
        }finally {
            session.close();
        }
    }

    @Override
    public Courses find(String selectedCourseId) throws SQLException {
        return null;
    }

    @Override
    public List<Courses> getAll() throws SQLException {
        Session session = factoryConfiguration.getSession();
        try {
            Query<Courses> query =session.createQuery(
                    "FROM Courses ",
                    Courses.class
            );
            return query.list();
        }finally {
            session.close();
        }
    }

    @Override
    public String getLastId() throws SQLException {
       Session session = factoryConfiguration.getSession();
       try {
           Query<String> query = session.createQuery(
                   "SELECT course_id FROM Courses ORDER BY course_id DESC"
                   , String.class
           ).setMaxResults(1);
           List<String> list = query.list();
           if (list.isEmpty()) {
               return null;
           }
           return list.get(0);
       }finally {
           session.close();
       }
    }

    @Override
    public boolean save(Courses courses) throws SQLException {

        Session session = null;
        Transaction transaction = null;
        try {
            session = factoryConfiguration.getSession();
            transaction = session.beginTransaction();

            session.persist(courses);
            transaction.commit();
            System.out.println("DAO true");
            return true;
        }catch (Exception e){
            if (transaction != null) {
                transaction.rollback();
            }
            System.out.println("DAO false");
            e.printStackTrace();
            return false;
        }finally {
            if (session != null) {
                session.close();
            }
        }
    }

    @Override
    public boolean update(Courses courses) throws SQLException {
        Session session = null;
        Transaction transaction = null;
        try {
            session = factoryConfiguration.getSession();
            transaction = session.beginTransaction();

            Courses updatedCourses = session.get(Courses.class,courses.getCourse_id());

            if (updatedCourses == null) {
                transaction.rollback();
                return false;
            }

            updatedCourses.setCourse_id(courses.getCourse_id());
            updatedCourses.setCourse_name(courses.getCourse_name());
            updatedCourses.setDuration(courses.getDuration());
            updatedCourses.setFee(courses.getFee());
            session.merge(updatedCourses);

            transaction.commit();
            System.out.println("DAO true");
            return true;
        }catch (Exception e){
            if (transaction != null) {
                transaction.rollback();
            }
            System.out.println("DAO false");
            e.printStackTrace();
            return false;
        }finally {
            if (session != null) {
                session.close();
            }
        }

    }

    @Override
    public boolean delete(String CourseId) throws SQLException {
        Session session = null;
        Transaction transaction = null;

        try {
            session = factoryConfiguration.getSession();
            transaction = session.beginTransaction();

            Courses deleteCourses = session.get(Courses.class,CourseId);

            if (deleteCourses == null) {
                transaction.rollback();
                return false;
            }
            session.remove(deleteCourses);

            transaction.commit();
            System.out.println("DAO true");
            return true;
        }catch (Exception e){
            if (transaction != null) {
                transaction.rollback();
            }
            System.out.println("DAO false");
            e.printStackTrace();
            return false;
        }finally {
            if (session != null) {
                session.close();
            }
        }
    }

    @Override
    public Optional<Courses> findById(String courseId) {
        Session session = factoryConfiguration.getSession();
        Transaction transaction = session.beginTransaction();

        try {
            Courses courses = session.get(Courses.class, courseId);
            return Optional.ofNullable(courses);
        } catch (Exception e) {
            e.printStackTrace();
            transaction.rollback();
        } finally {
            session.close();
        }
        return Optional.empty();
    }
}
