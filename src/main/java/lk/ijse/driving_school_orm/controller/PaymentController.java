package lk.ijse.driving_school_orm.controller;

import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.VBox;
//import lk.ijse.driving_school_orm.bo.BOFactory;
//import lk.ijse.driving_school_orm.bo.BOTypes;
//import lk.ijse.driving_school_orm.bo.custom.PaymentBO;
//import lk.ijse.driving_school_orm.bo.custom.StudentBO;
//import lk.ijse.driving_school_orm.dto.PaymentDto;
//import lk.ijse.driving_school_orm.dto.StudentDTO;
//import lk.ijse.driving_school_orm.dto.tm.PaymentTM;

import java.net.URL;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.ResourceBundle;
import java.util.stream.Collectors;

public class PaymentController implements Initializable {
//    private final PaymentBO paymentBO = BOFactory.getInstance().getBO(BOTypes.Payment);
//    private final StudentBO studentBO = BOFactory.getInstance().getBO(BOTypes.Student);


    @FXML
    private VBox CustVbox;

    @FXML
    private AnchorPane anc1;

    @FXML
    private AnchorPane anc2;

    @FXML
    private Button btndelete;

    @FXML
    private Button btnsave;

    @FXML
    private Button btnupdate;

    @FXML
    private ComboBox<?> cmbmethod;

    @FXML
    private ComboBox<?> cmbstatus;

    @FXML
    private ComboBox<?> cmbstudentId;

    @FXML
    private TableColumn<?,?> colMethod;

    @FXML
    private TableColumn<?,?> colPaymentId;

    @FXML
    private TableColumn<?,?> colStatus;

    @FXML
    private TableColumn<?,?> colStudentId;

    @FXML
    private TableColumn<?,?> colfee;

    @FXML
    private TableColumn<?,?> colpaymentDate;

    @FXML
    private DatePicker datepicker;

    @FXML
    private Label labCustDash;

    @FXML
    private TextField lbPId;

    @FXML
    private Label lbl1stname;

    @FXML
    private Label lbl2ndName;

    @FXML
    private Label lbladdress;

    @FXML
    private Label lblcontact;

    @FXML
    private Label lblcontact1;

    @FXML
    private Label lblcustId;

    @FXML
    private ImageView logo1;

    @FXML
    private TableView<?> table;

    @FXML
    private TextField txtfee;

    @FXML
    void GoToDeleteOnAction(ActionEvent event) {
//        Alert alert = new Alert(Alert.AlertType.CONFIRMATION,
//                "Are you sure to delete this payment?", ButtonType.YES, ButtonType.NO);
//        Optional<ButtonType> result = alert.showAndWait();
//
//        if (result.isPresent() && result.get() == ButtonType.YES) {
//            try {
//                String paymentId = lbPId.getText();
//                boolean isDeleted = PaymentBO.deletePayment(paymentId);
//                if (isDeleted) {
//                    resetPage();
//                    new Alert(Alert.AlertType.INFORMATION, "Payment Deleted Successfully").show();
//                } else {
//                    new Alert(Alert.AlertType.ERROR, "Delete Failed").show();
//                }
//            } catch (Exception e) {
//                e.printStackTrace();
//                new Alert(Alert.AlertType.ERROR, "Error occurred").show();
//            }
//        }
    }

    private void resetPage() {
//        loadNextID();
//        loadTableData();
//        loadStudentIds();
//
//        btnsave.setDisable(false);
//        btndelete.setDisable(true);
//        btnupdate.setDisable(true);
//
//        cmbstudentId.setValue(null);
//        cmbmethod.setValue(null);
//        cmbstatus.setValue(null);
//        txtfee.clear();
//        datepicker.setValue(null);
    }

//    private void loadStudentIds() {
//        try {
//            List<String> studentIds = paymentBO.getAllStudentIds();
//            cmbstudentId.setItems(FXCollections.observableArrayList(studentIds).sorted());
//        } catch (SQLException e) {
//            e.printStackTrace();
//            new Alert(Alert.AlertType.ERROR, "Failed to load student IDs").show();
//        }
//    }

//    private void loadTableData() {
//        List<PaymentTM> tmList = paymentBO.getAllPayment()
//                .stream()
//                .map(dto -> new PaymentTM(
//                        dto.getPayment_id(),
//                        dto.getStudent_id(),
//                        dto.getFee(),
//                        dto.getPaymentDate(),
//                        dto.getPaymentMethod(),
//                        dto.getPaymentStatus()
//                ))
//                .collect(Collectors.toList());
//
//        table.setItems(FXCollections.observableArrayList(tmList).sorted());
//    }

//    private void loadNextID() throws SQLException {
//        String nextID = paymentBO.getNextId();
//        lbPId.setText(nextID);
//    }

    @FXML
    void GoToSaveOnAction(ActionEvent event) {
//        String paymentId = lbPId.getText();
//        String studentId = cmbstudentId.getValue();
//        String method = cmbmethod.getValue();
//        String status = cmbstatus.getValue();
//        LocalDate paymentDate = datepicker.getValue();
//        double fee;
//
//        try {
//            fee = Double.parseDouble(txtfee.getText());
//        } catch (NumberFormatException e) {
//            new Alert(Alert.AlertType.ERROR, "Invalid amount").show();
//            return;
//        }
//
//        if (studentId == null || method == null || status == null || paymentDate == null) {
//            new Alert(Alert.AlertType.WARNING, "Please fill all fields").show();
//            return;
//        }
//
//        try {
//            // get student details
//            StudentDTO student = StudentBO.searchStudent(studentId);
//            if (student == null) {
//                new Alert(Alert.AlertType.ERROR, "Student not found").show();
//                return;
//            }
//
//            // Build DTO including StudentId (your BO will handle mapping to entity with @ManyToOne)
//            PaymentDto dto = new PaymentDto(paymentId, student.getStudent_id(), fee, paymentDate, method, status);
//
//            boolean isSaved = PaymentBO.savePayment(dto);
//            if (isSaved) {
//                resetPage();
//                new Alert(Alert.AlertType.INFORMATION, "Payment Saved Successfully").show();
//            } else {
//                new Alert(Alert.AlertType.WARNING, "Save Failed").show();
//            }
//        } catch (Exception e) {
//            e.printStackTrace();
//            new Alert(Alert.AlertType.ERROR, "Something went wrong").show();
//        }
    }

    @FXML
    void GoToUpdateOnAction(ActionEvent event) {
//        String paymentId = lbPId.getText();
//        String studentId = cmbstudentId.getValue();
//        String method = (String) cmbmethod.getValue();
//        String status = (String) cmbstatus.getValue();
//        LocalDate paymentDate = datepicker.getValue();
//        double fee;
//
//        try {
//            fee = Double.parseDouble(txtfee.getText());
//        } catch (NumberFormatException e) {
//            new Alert(Alert.AlertType.ERROR, "Invalid amount").show();
//            return;
//        }
//
//        if (paymentId.isEmpty() || studentId == null) {
//            new Alert(Alert.AlertType.WARNING, "Payment ID and Student ID are required").show();
//            return;
//        }
//
//        PaymentDto dto = new PaymentDto(paymentId, studentId, fee, paymentDate, method, status);
//
//        try {
//            boolean isUpdated = paymentBO.updatePayment(dto);
//            if (isUpdated) {
//                resetPage();
//                new Alert(Alert.AlertType.INFORMATION, "Payment Updated Successfully").show();
//            } else {
//                new Alert(Alert.AlertType.WARNING, "Update Failed").show();
//            }
//        } catch (Exception e) {
//            e.printStackTrace();
//            new Alert(Alert.AlertType.ERROR, "Something went wrong").show();
//        }
    }

    @FXML
    void tblOnMouseClick(MouseEvent event) {


    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
//        colPaymentId.setCellValueFactory(new PropertyValueFactory<>("payment_id"));
//        colStudentId.setCellValueFactory(new PropertyValueFactory<>("student_id"));
//        colfee.setCellValueFactory(new PropertyValueFactory<>("fee"));
//        colpaymentDate.setCellValueFactory(new PropertyValueFactory<>("paymentDate"));
//        colMethod.setCellValueFactory(new PropertyValueFactory<>("paymentMethod"));
//        colStatus.setCellValueFactory(new PropertyValueFactory<>("paymentStatus"));
//
//        cmbmethod.setItems(FXCollections.observableArrayList("Cash", "Card", "Online").sorted());
//        cmbstatus.setItems(FXCollections.observableArrayList("Paid", "Pending"));
//
//        try {
//            resetPage();
//        } catch (SQLException e) {
//            e.printStackTrace();
//            new Alert(Alert.AlertType.ERROR, "Failed to load payments").show();
//        }
//    }
    }
}
