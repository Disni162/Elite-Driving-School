package lk.ijse.driving_school_orm.dao.custom.impl;

import lk.ijse.driving_school_orm.bo.BOFactory;
import lk.ijse.driving_school_orm.bo.BOTypes;
import lk.ijse.driving_school_orm.bo.custom.UserBo;
import lk.ijse.driving_school_orm.config.FactoryConfiguration;
import lk.ijse.driving_school_orm.dao.custom.UserDAO;
import lk.ijse.driving_school_orm.entity.User;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public class UserDAOImpl implements UserDAO {


    @Override
    public String getNextId() throws SQLException {
        try (Session session = FactoryConfiguration.getInstance().getSession()) {
            String hql = "SELECT u.userName FROM User u ORDER BY u.userName DESC";
            Query<String> query = session.createQuery(hql, String.class).setMaxResults(1);
            String lastId = query.uniqueResult();
            if (lastId != null) {
                int num = Integer.parseInt(lastId.substring(1)) + 1;
                return String.format("U%03d", num);
            } else {
                return "U001";
            }
        } catch (Exception e) {
            throw new SQLException(e);
        }
    }

    @Override
    public Optional<User> searchById(String s) throws SQLException {
        try (Session session = FactoryConfiguration.getInstance().getSession()) {
            User user = session.get(User.class, s);
            return Optional.ofNullable(user);
        } catch (Exception e) {
            throw new SQLException(e);
        }
    }

    @Override
    public List<User> getAll() throws SQLException {
        try (Session session = FactoryConfiguration.getInstance().getSession()) {
            return session.createQuery("FROM User", User.class).list();
        } catch (Exception e) {
            throw new SQLException(e);
        }
    }

    @Override
    public String getLastId() throws SQLException {
        return "";
    }

    @Override
    public boolean save(User user) throws SQLException {
        Transaction tx = null;
        try (Session session = FactoryConfiguration.getInstance().getSession()) {
            tx = session.beginTransaction();
            session.save(user);
            tx.commit();
            return true;
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            throw new SQLException(e);
        }
    }

    @Override
    public boolean update(User user) throws SQLException {
        Transaction tx = null;
        try (Session session = FactoryConfiguration.getInstance().getSession()) {
            tx = session.beginTransaction();
            session.update(user);
            tx.commit();
            return true;
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            throw new SQLException(e);
        }
    }

    @Override
    public boolean delete(String id) throws SQLException {
        Transaction tx = null;
        try (Session session = FactoryConfiguration.getInstance().getSession()) {
            tx = session.beginTransaction();
            User user = session.get(User.class, id);
            if (user != null) {
                session.delete(user);
                tx.commit();
                return true;
            }
            return false;
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            throw new SQLException(e);
        }
    }
}
