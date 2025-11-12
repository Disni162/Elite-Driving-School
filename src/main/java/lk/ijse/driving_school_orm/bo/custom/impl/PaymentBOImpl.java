//package lk.ijse.driving_school_orm.bo.custom.impl;
//
//import lk.ijse.driving_school_orm.bo.custom.PaymentBO;
//import lk.ijse.driving_school_orm.bo.util.EntityDTOConverter;
//import lk.ijse.driving_school_orm.dao.DAOFactory;
//import lk.ijse.driving_school_orm.dao.DAOTypes;
//import lk.ijse.driving_school_orm.dao.custom.EnrollDAO;
//import lk.ijse.driving_school_orm.dao.custom.PaymentDAO;
//import lk.ijse.driving_school_orm.dao.custom.StudentDAO;
//import lk.ijse.driving_school_orm.dto.PaymentDto;
//import lk.ijse.driving_school_orm.dto.StudentDTO;
//import lk.ijse.driving_school_orm.dto.tm.EnrollTM;
//import lk.ijse.driving_school_orm.entity.Payment;
//import lk.ijse.driving_school_orm.entity.Student;
//
//import java.math.BigDecimal;
//import java.sql.SQLException;
//import java.util.ArrayList;
//import java.util.List;
//import java.util.stream.Collectors;
//
//public class PaymentBOImpl implements PaymentBO {
//
//    private final PaymentDAO paymentDAO = DAOFactory.getInstance().getDAO(DAOTypes.Payment);
//    private final EntityDTOConverter entityDTOConverter = new EntityDTOConverter();
//
//    private final StudentDAO studentDAO = DAOFactory.getInstance().getDAO(DAOTypes.Student);
//    @Override
//    public List<PaymentDto> getAllPayment() throws SQLException {
//        List<Payment> payments = paymentDAO.getAll();
//        return payments.stream()
//                .map(entityDTOConverter::getPaymentDTO)
//                .collect(Collectors.toList());
//    }
//
//    @Override
//    public boolean savePayment(PaymentDto dto) throws SQLException {
//        Payment payment = entityDTOConverter.getPayment(dto);
//        Student student = studentDAO.find(dto.getStudent_id());
//        payment.setStudent(student);
//        boolean isSaved = paymentDAO.save(payment);
//        System.out.println("Payment saved: " + isSaved);
//        return isSaved;
//    }
//
//    @Override
//    public boolean updatePayment(PaymentDto dto) throws SQLException {
//        Payment payment = entityDTOConverter.getPayment(dto);
//        Student student = studentDAO.find(dto.getStudent_id());
//        payment.setStudent(student);
//        return paymentDAO.update(payment);
//    }
//
//    @Override
//    public boolean deletePayment(String id) throws SQLException {
//        return paymentDAO.delete(id);
//    }
//
//    @Override
//    public String getNextId() throws SQLException {
//        String lastId = paymentDAO.getNextId();
//        char tableChar = 'P';
//        if (lastId != null) {
//            String lastIdNumberString = lastId.substring(1);
//            int lastIdNumber = Integer.parseInt(lastIdNumberString);
//            int nextIdNumber = lastIdNumber + 1;
//            return String.format(tableChar + "%03d", nextIdNumber);
//        }
//        return tableChar + "001";
//    }
//
//    @Override
//    public List<String> getAllStudentIds() throws SQLException {
//        return paymentDAO.getAllStudentIds();
//    }
//}
