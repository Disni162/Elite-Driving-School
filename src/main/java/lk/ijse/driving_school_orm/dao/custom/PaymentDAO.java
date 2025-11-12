//package lk.ijse.driving_school_orm.dao.custom;
//
//import lk.ijse.driving_school_orm.dao.CrudDAO;
//import lk.ijse.driving_school_orm.entity.Payment;
//
//import java.math.BigDecimal;
//import java.sql.SQLException;
//import java.util.List;
//import java.util.Optional;
//
//public interface PaymentDAO  extends CrudDAO<Payment> {
//
//    String getNextId() throws SQLException;
//    List<String> getAllIds() throws SQLException;
//    List<String> getAllStudentIds() throws SQLException;
//
//    Optional<Payment> findById(String id) throws SQLException;
//    Payment find(String selectedPaymentId) throws SQLException;
//
//
//
//}
