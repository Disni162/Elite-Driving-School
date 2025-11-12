package lk.ijse.driving_school_orm.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.VBox;
import lk.ijse.driving_school_orm.bo.BOFactory;
import lk.ijse.driving_school_orm.bo.BOTypes;
import lk.ijse.driving_school_orm.bo.custom.CourseBO;
import lk.ijse.driving_school_orm.bo.custom.EnrollBO;
import lk.ijse.driving_school_orm.bo.custom.StudentBO;
import lk.ijse.driving_school_orm.dto.EnrollDTO;
import lk.ijse.driving_school_orm.dto.InstructorDTO;
import lk.ijse.driving_school_orm.dto.tm.EnrollTM;
import lk.ijse.driving_school_orm.dto.tm.InstructorTM;

import java.net.URL;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.ResourceBundle;
import java.util.stream.Collectors;

public class EnrollController implements Initializable {


    private final CourseBO courseBO = BOFactory.getInstance().getBO(BOTypes.Courses);
    private final StudentBO studentBO = BOFactory.getInstance().getBO(BOTypes.Student);
    private final EnrollBO enrollBO = BOFactory.getInstance().getBO(BOTypes.Enroll);

    @FXML
    private VBox CustVbox;

    @FXML
    private AnchorPane anc1;

    @FXML
    private AnchorPane anc2;

    @FXML
    private Button btnDelete;

    @FXML
    private Button btnSave;

    @FXML
    private Button btnUpdate;

    @FXML
    private ComboBox<String> cmbCourseId;

    @FXML
    private ComboBox<String> cmbMethod;

    @FXML
    private ComboBox<String> cmbStatus;

    @FXML
    private ComboBox<String> cmbstudentId;

    @FXML
    private TableColumn<EnrollTM, LocalDate> colDate;

    @FXML
    private TableColumn<EnrollTM, String> colEnrollId;

    @FXML
    private TableColumn<EnrollTM, Double> colFee;

    @FXML
    private TableColumn<EnrollTM, String> colMethod;

    @FXML
    private TableColumn<EnrollTM, String> colStatus;

    @FXML
    private TableColumn<EnrollTM, String> colStudentId;

    @FXML
    private TableColumn<EnrollTM, String> colCourseId;

    @FXML
    private DatePicker dpDate;

    @FXML
    private Label labCustDash;

    @FXML
    private Label lbl1stname;

    @FXML
    private Label lbl2ndName;

    @FXML
    private TextField lblEnrollId;

    @FXML
    private Label lbladdress;

    @FXML
    private Label lblcontact;

    @FXML
    private Label lblcontact1;

    @FXML
    private Label lblcontact2;

    @FXML
    private Label lblcustId;

    @FXML
    private ImageView logo1;

    @FXML
    private TableView<EnrollTM> tblEnrollments;

    @FXML
    private TextField txtFee;

    @FXML
    void GoToDeleteOnAction(ActionEvent event) {
        EnrollTM selected = tblEnrollments.getSelectionModel().getSelectedItem();
        if (selected == null) {
            new Alert(Alert.AlertType.WARNING, "Please select an enrollment to delete.").show();
            return;
        }
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION,
                "Are you sure you want to delete enrollment " + selected.getEnrollId() + "?",
                ButtonType.YES, ButtonType.NO);
        Optional<ButtonType> result = alert.showAndWait();

        if (result.isPresent() && result.get() == ButtonType.YES) {
            try {
                boolean isDeleted = enrollBO.deleteEnroll(selected.getEnrollId());
                if (isDeleted) {
                    resetPage();
                    new Alert(Alert.AlertType.INFORMATION, "Enrollment deleted successfully").show();
                } else {
                    new Alert(Alert.AlertType.ERROR, "Enrollment could not be deleted").show();
                }
            } catch (Exception e) {
                e.printStackTrace();
                new Alert(Alert.AlertType.ERROR, "Error while deleting enrollment: " + e.getMessage()).show();
            }
        }
    }

    @FXML
    void GoToSaveOnAction(ActionEvent event) {
        System.out.println("Save button clicked!");
        String enrollId = lblEnrollId.getText();
        LocalDate enrollDate = dpDate.getValue();
        Double fee;

        try {
            fee = Double.parseDouble(txtFee.getText());
        } catch (NumberFormatException e) {
            new Alert(Alert.AlertType.WARNING, "Please enter a valid fee.").show();
            return;
        }

        String studentId = cmbstudentId.getValue();
        String courseId = cmbCourseId.getValue();
        String method = cmbMethod.getValue();
        String status = cmbStatus.getValue();

        if (enrollId.isEmpty() || enrollDate == null || studentId == null || courseId == null || method == null || status == null) {
            new Alert(Alert.AlertType.WARNING, "Please fill in all fields.").show();
            return;
        }

        EnrollDTO enrollDTO = new EnrollDTO(enrollId, fee, enrollDate, studentId, courseId, method, status);
        try {
            boolean isSaved = enrollBO.saveEnroll(enrollDTO);
            if (isSaved) {
                resetPage();
                new Alert(Alert.AlertType.INFORMATION, "Enrollment Saved").show();
            } else {
                new Alert(Alert.AlertType.ERROR, "Enrollment not saved").show();
            }
        } catch (Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Something went wrong").show();
        }
    }

    private void resetPage() throws SQLException {
        loadNextID();
        loadTableData();

        btnSave.setDisable(false);
        btnDelete.setDisable(true);
        btnUpdate.setDisable(true);

        dpDate.setValue(null);
        txtFee.clear();
        cmbstudentId.getSelectionModel().clearSelection();
        cmbCourseId.getSelectionModel().clearSelection();
        cmbMethod.getSelectionModel().clearSelection();
        cmbStatus.getSelectionModel().clearSelection();
    }

    private void loadTableData() {

        try {
            List<EnrollDTO> enrollDTOS = enrollBO.getAllEnroll();

            ObservableList<EnrollTM> list = FXCollections.observableArrayList();
            for (EnrollDTO enrollDTO : enrollDTOS) {
                EnrollTM enrollTM = new EnrollTM(
                        enrollDTO.getEnrollId(),
                        enrollDTO.getFee(),
                        enrollDTO.getEnrollDate(),
                        enrollDTO.getStudentId(),
                        enrollDTO.getCourseId(),
                        enrollDTO.getMethod(),
                        enrollDTO.getStatus()
                );


                System.out.println("ID: " + enrollDTO.getEnrollId());
                System.out.println("Fee: " + enrollDTO.getFee());
                System.out.println("Date: " + enrollDTO.getEnrollDate());
                System.out.println("Student: " + enrollDTO.getStudentId());
                System.out.println("Course: " + enrollDTO.getCourseId());
                System.out.println("Method: " + enrollDTO.getMethod());
                System.out.println("Status: " + enrollDTO.getStatus());

                list.add(enrollTM);
            }
            tblEnrollments.setItems(list);

        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    private void loadNextID() throws SQLException {
        String nextID = enrollBO.getNextId();
        lblEnrollId.setText(nextID);
    }



    @FXML
    void GoToUpdateOnAction(ActionEvent event) {
        String enrollId = lblEnrollId.getText();
        LocalDate enrollDate = dpDate.getValue();
        Double fee;

        try {
            fee = Double.parseDouble(txtFee.getText());
        } catch (NumberFormatException e) {
            new Alert(Alert.AlertType.WARNING, "Please enter a valid fee.").show();
            return;
        }

        String studentId = cmbstudentId.getValue();
        String courseId = cmbCourseId.getValue();
        String method = cmbMethod.getValue();
        String status = cmbStatus.getValue();

        if (enrollId.isEmpty() || studentId == null || courseId == null || method == null || status == null || enrollDate == null) {
            new Alert(Alert.AlertType.WARNING, "Please fill in all fields.").show();
            return;
        }

        EnrollDTO enrollDTO = new EnrollDTO(enrollId,fee, enrollDate, studentId, courseId, method, status);
        try {
            boolean isUpdated = enrollBO.updateEnroll(enrollDTO);
            if (isUpdated) {
                resetPage();
                new Alert(Alert.AlertType.INFORMATION, "Enrollment updated successfully.").show();
            } else {
                new Alert(Alert.AlertType.WARNING, "Enrollment update failed.").show();
            }
        } catch (Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Something went wrong while updating enrollment.").show();
        }

    }

    @FXML
    void tblOnMouseClick(MouseEvent event) {
        EnrollTM selectedItem = tblEnrollments.getSelectionModel().getSelectedItem();
        if (selectedItem != null) {
            lblEnrollId.setText(selectedItem.getEnrollId());
            txtFee.setText(String.valueOf(selectedItem.getFee()));
            dpDate.setValue((selectedItem.getEnrollDate()));
            cmbstudentId.setValue(selectedItem.getStudentId());
            cmbCourseId.setValue(selectedItem.getCourseId());
            cmbMethod.setValue(selectedItem.getMethod());
            cmbStatus.setValue(selectedItem.getStatus());

            btnSave.setDisable(true);
            btnDelete.setDisable(false);
            btnUpdate.setDisable(false);
        }
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        colEnrollId.setCellValueFactory(new PropertyValueFactory<>("enrollId"));
        colFee.setCellValueFactory(new PropertyValueFactory<>("fee"));
        colDate.setCellValueFactory(new PropertyValueFactory<>("enrollDate"));
        colStudentId.setCellValueFactory(new PropertyValueFactory<>("studentId"));
        colCourseId.setCellValueFactory(new PropertyValueFactory<>("courseId"));
        colMethod.setCellValueFactory(new PropertyValueFactory<>("method"));
        colStatus.setCellValueFactory(new PropertyValueFactory<>("status"));

        try {
            cmbstudentId.setItems(FXCollections.observableArrayList(
                    studentBO.getAllStudent().stream().map(dto -> dto.getStudent_id()).collect(Collectors.toList())
            ));
            cmbCourseId.setItems(FXCollections.observableArrayList(
                    courseBO.getAllCourses().stream()
                            .map(dto -> String.valueOf(dto.getCourse_id()))
                            .collect(Collectors.toList())
            ));


            cmbMethod.setItems(FXCollections.observableArrayList("Cash", "Card", "Bank Transfer"));


            cmbStatus.setItems(FXCollections.observableArrayList("PENDING", "SUCCESS", "FAILED"));

            resetPage();
        } catch (Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Failed to load enrollment data.").show();
        }


    }







}

