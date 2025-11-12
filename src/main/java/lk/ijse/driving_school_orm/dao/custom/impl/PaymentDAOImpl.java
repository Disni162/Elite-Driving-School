//package lk.ijse.driving_school_orm.dao.custom.impl;
//
//import lk.ijse.driving_school_orm.config.FactoryConfiguration;
//import lk.ijse.driving_school_orm.dao.custom.PaymentDAO;
//import lk.ijse.driving_school_orm.entity.Payment;
//import org.hibernate.Session;
//import org.hibernate.Transaction;
//import org.hibernate.query.Query;
//
//import java.math.BigDecimal;
//import java.sql.SQLException;
//import java.util.List;
//import java.util.Optional;
//
//
//public class PaymentDAOImpl  implements PaymentDAO {
//    private final FactoryConfiguration factoryConfiguration = FactoryConfiguration.getInstance();
//
//    @Override
//    public String getNextId() throws SQLException {
//        String lastId = getLastId();
//        if (lastId == null) {
//            return "P001";
//        } else {
//            int num = Integer.parseInt(lastId.replace("P", ""));
//            num++;
//            return String.format("P%03d", num);
//        }
//    }
//
//    @Override
//    public List<String> getAllIds() throws SQLException {
//        Session session = factoryConfiguration.getSession();
//        try {
//            Query<String> query = session.createQuery(
//                    "SELECT p.payment_id FROM Payment p",
//                    String.class
//            );
//            return query.list();
//        } finally {
//            session.close();
//        }
//    }
//
//    @Override
//    public List<String> getAllStudentIds() throws SQLException {
//        Session session = factoryConfiguration.getSession();
//        try {
//            Query<String> query = session.createQuery(
//                    "SELECT s.id FROM Student s",
//                    String.class
//            );
//            return query.list();
//        } finally {
//            session.close();
//        }
//
//
//    }
//
//    @Override
//    public Optional<Payment> findById(String id) throws SQLException {
//        Session session = factoryConfiguration.getSession();
//        try {
//            Payment payment = session.get(Payment.class, id);
//            return Optional.ofNullable(payment);
//        } finally {
//            session.close();
//        }
//    }
//
//    @Override
//    public Payment find(String selectedPaymentId) throws SQLException {
//        return null;
//    }
//
//    @Override
//    public List<Payment> getAll() throws SQLException {
//        Session session = factoryConfiguration.getSession();
//        Transaction tx = session.beginTransaction();
//        try {
//            Query<Payment> query = session.createQuery("FROM Payment ", Payment.class);
//            List<Payment> list = query.getResultList(); // fully executed while session open
//            tx.commit();
//            return list;
//        } catch (Exception e) {
//            if (tx != null) tx.rollback();
//            throw e;
//        } finally {
//            session.close();
//        }
//    }
//
//    @Override
//    public String getLastId() throws SQLException {
//        Session session = factoryConfiguration.getSession();
//        try {
//            Query<String> query = session.createQuery(
//                    "SELECT p.payment_id FROM Payment p ORDER BY p.payment_id DESC",
//                    String.class
//            ).setMaxResults(1);
//            List<String> list = query.list();
//            return list.isEmpty() ? null : list.get(0);
//        } finally {
//            session.close();
//        }
//    }
//
//    @Override
//    public boolean save(Payment payment) throws SQLException {
//        Session session = factoryConfiguration.getSession();
//        Transaction tx = session.beginTransaction();
//        try {
//            session.persist(payment);
//            tx.commit();
//            return true;
//        } catch (Exception e) {
//            if (tx != null) tx.rollback();
//            e.printStackTrace();
//            return false;
//        } finally {
//            session.close();
//        }
//    }
//
//    @Override
//    public boolean update(Payment payment) throws SQLException {
//        Session session = factoryConfiguration.getSession();
//        Transaction tx = session.beginTransaction();
//        try {
//            session.merge(payment);
//            tx.commit();
//            return true;
//        } catch (Exception e) {
//            if (tx != null) tx.rollback();
//            e.printStackTrace();
//            return false;
//        } finally {
//            session.close();
//        }
//    }
//
//    @Override
//    public boolean delete(String id) throws SQLException {
//        Session session = factoryConfiguration.getSession();
//        Transaction tx = session.beginTransaction();
//        try {
//            Payment payment = session.get(Payment.class, id);
//            if (payment != null) {
//                session.delete(payment);
//                tx.commit();
//                return true;
//            }
//            return false;
//        } catch (Exception e) {
//            if (tx != null) tx.rollback();
//            e.printStackTrace();
//            return false;
//        } finally {
//            session.close();
//        }
//    }
//}
