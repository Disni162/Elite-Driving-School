package lk.ijse.driving_school_orm.dao.custom.impl;

import lk.ijse.driving_school_orm.config.FactoryConfiguration;
import lk.ijse.driving_school_orm.dao.custom.LessonDAO;
import lk.ijse.driving_school_orm.entity.Lesson;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.sql.SQLException;
import java.util.List;

public class LessonDAOImpl implements LessonDAO {

    private final FactoryConfiguration factoryConfiguration = FactoryConfiguration.getInstance();

    @Override
    public String getNextId() throws SQLException {
        Session session = factoryConfiguration.getSession();
        try {
            Query<String> query = session.createQuery(
                    "SELECT l.Lesson_id FROM Lesson l ORDER BY l.Lesson_id DESC",
                    String.class
            ).setMaxResults(1);

            List<String> ids = query.list();
            if (ids.isEmpty()) {
                return null;
            }
            return ids.get(0);
        } finally {
            session.close();
        }
    }

    @Override
    public Lesson find(String lessonId) throws SQLException {
        Session session = factoryConfiguration.getSession();
        try {
            return session.get(Lesson.class, lessonId);
        } catch (Exception e) {
           e.printStackTrace();
           throw new SQLException("Failed to find LessonId"+ lessonId,e);
        }finally {
            if (session != null) {
                session.close();
            }
        }
    }

    @Override
    public List<Lesson> getAll() throws SQLException {
        Session session = factoryConfiguration.getSession();
        Transaction transaction=null;
        try {
            transaction = session.beginTransaction();
            Query<Lesson> query = session.createQuery("from Lesson", Lesson.class);
            List<Lesson> lessonsList = query.list();
            transaction.commit();
            return lessonsList;
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            throw e;

        }finally {
            session.close();
        }
    }

    @Override
    public String getLastId() throws SQLException {
        Session session = factoryConfiguration.getSession();
        try {
            Query<String> query = session.createQuery(
                    "SELECT Lesson_id FROM Lesson ORDER BY Lesson_id DESC",
                    String.class
            ).setMaxResults(1);

            List<String> ids = query.list();
            if (ids.isEmpty()) {
                return null;
            }
            return ids.get(0);
        } finally {
            session.close();
        }}

    @Override
    public boolean save(Lesson lesson) throws SQLException {
        if(lesson.getStatus() == null && lesson.getCourses() == null && lesson.getInstructor() == null) {
            System.out.println("-----------------------------------------------------------------------------------------------");
            System.out.println("Lesson student & course & instructor null");
        }
        Session session = factoryConfiguration.getSession();
        Transaction transaction=session.beginTransaction();
        try {
            session.persist(lesson);
            transaction.commit();
            return true;
        }catch (Exception e) {
            transaction.rollback();
            return false;
        }finally {
            session.close();
        }

    }

    @Override
    public boolean update(Lesson lesson) throws SQLException {
        Session session = factoryConfiguration.getSession();
        Transaction transaction=session.beginTransaction();
        try {
            session.merge(lesson);
            transaction.commit();
            return true;
        }catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
            return false;
        }finally {
            session.close();
        }
    }

    @Override
    public boolean delete(String id) throws SQLException {
        Session session = factoryConfiguration.getSession();
        Transaction transaction=session.beginTransaction();

        try {
            Lesson lesson = session.get(Lesson.class, id);
            if (lesson != null) {
                if (lesson.getStudent() != null) {
                    lesson.getStudent().getLessons().remove(lesson);
                    lesson.setStudent(null);
                }
                if (lesson.getInstructor() != null) {
                    lesson.getInstructor().getLessons().remove(lesson);
                    lesson.setInstructor(null);
                }
                if (lesson.getCourses() != null) {
                    lesson.getCourses().getLessons().remove(lesson);
                    lesson.setCourses(null);
                }
                session.remove(lesson);
                transaction.commit();
                return true;
            }
            return false;
        }catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
            return false;
        }finally {
            session.close();
        }
    }
}
