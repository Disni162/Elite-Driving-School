package lk.ijse.driving_school_orm.controller;

import jakarta.persistence.Table;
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
import lk.ijse.driving_school_orm.bo.custom.StudentBO;
import lk.ijse.driving_school_orm.dao.custom.StudentDAO;
import lk.ijse.driving_school_orm.dto.StudentDTO;
import lk.ijse.driving_school_orm.dto.tm.StudentTM;
import lk.ijse.driving_school_orm.entity.Student;

import java.net.URL;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;
import java.util.ResourceBundle;

import static java.util.Arrays.stream;

public class StudentManagementController implements Initializable {
    private final StudentBO studentBO = BOFactory.getInstance().getBO(BOTypes.Student);
    @FXML
    public ComboBox<String>combox;

    @FXML
    public TableColumn<StudentTM , String > tbcourse;
    @FXML
    private TableColumn<StudentTM, String> ContactColumn;

    @FXML
    private VBox CustVbox;

    @FXML
    private DatePicker Date;

    @FXML
    private TableColumn<StudentTM, LocalDate> DateColumn;

    @FXML
    private TableColumn<StudentTM, LocalDate> RegDateColumn;

    @FXML
    private TableColumn<StudentTM, String> StudentIdColumn;

    @FXML
    private TableView<StudentTM> Table;

    @FXML
    private AnchorPane anc1;

    @FXML
    private AnchorPane anc2;

    @FXML
    private Button btnAdd;

    @FXML
    private Button btndelete;

    @FXML
    private Button btnsave;

    @FXML
    private Button btnupdate;

    @FXML
    private Label labCustDash;

    @FXML
    private Label lbl1stname;

    @FXML
    private Label lbl2ndName;

    @FXML
    private Label lbladdress;

    @FXML
    private Label lblcontact;

    @FXML
    private Label lblcustId;

    @FXML
    private ImageView logo1;

    @FXML
    private TableColumn<StudentTM ,String > nameColumn;

    @FXML
    private TextField txtContact;

    @FXML
    private DatePicker txtRegDate;

    @FXML
    private TextField txtStudentId;

    @FXML
    private TextField txtStudentName;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        loadNextID();

        StudentIdColumn.setCellValueFactory(new PropertyValueFactory<>("student_id"));
        nameColumn.setCellValueFactory(new PropertyValueFactory<>("name"));
        ContactColumn.setCellValueFactory(new PropertyValueFactory<>("contact"));
        DateColumn.setCellValueFactory(new PropertyValueFactory<>("dob"));
        RegDateColumn.setCellValueFactory(new PropertyValueFactory<>("registration_date"));

        loadTableData();

        try {
            combox.setItems(FXCollections.observableArrayList("Car", "Bike", "Bus", "Lorry"));

            resetPage();

        } catch (Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Fail To Load Student").show();
        }
    }

    private void resetPage() {
        loadNextID();
        loadTableData();

        btnsave.setDisable(false);
        btnupdate.setDisable(true);
        btndelete.setDisable(true);

        txtStudentName.clear();
        txtContact.clear();

    }

    private void loadTableData() {
        try {
            List<StudentDTO> studentDTOS = studentBO.getAllStudent();

            ObservableList<StudentTM> list = FXCollections.observableArrayList();
            for (StudentDTO studentDTO : studentDTOS) {
                StudentTM studentTM = new StudentTM(
                        studentDTO.getStudent_id(),
                        studentDTO.getName(),
                        studentDTO.getDob(),
                        studentDTO.getContact(),
                        studentDTO.getRegistration_date()
                );
                System.out.println(studentDTO.getStudent_id());
                System.out.println(studentDTO.getName());
                System.out.println(studentDTO.getContact());
                System.out.println(studentDTO.getDob());
                System.out.println(studentDTO.getRegistration_date());

                list.add(studentTM);
            }
            Table.setItems(list);
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    private void loadNextID() {
        try {
            txtStudentId.setText(studentBO.getNextId());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void GoToDeleteOnAction(ActionEvent actionEvent) {
        String studentId = txtStudentId.getText();

        if(studentId.isEmpty()){
            new Alert(Alert.AlertType.ERROR, "Please Enter Student ID").show();
            return;
        }

        try {
            if(studentBO.deleteStudent(studentId)){
                new Alert(Alert.AlertType.INFORMATION, "Student Deleted").show();
                loadTableData();
                resetPage();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void GoToUpdateOnAction(ActionEvent actionEvent) {
        String studentId = txtStudentId.getText();
        String studentName = txtStudentName.getText();
        String contact = txtContact.getText();
        LocalDate regDate = txtRegDate.getValue();
        LocalDate dob = Date.getValue();
        String phonePattern = "^(?:\\+94|0)(7\\d{8})$";

        if (studentId.isEmpty() && studentName.isEmpty()) {
            new Alert(Alert.AlertType.ERROR, "Please enter Student ID And Name to Update", ButtonType.OK).show();
            return;
        }

        if(!contact.matches(phonePattern)){
            new Alert(Alert.AlertType.ERROR , "Contact number is not valid").show();
            return;
        }



        StudentDTO studentDTO = new StudentDTO();
        studentDTO.setContact(contact);
        studentDTO.setName(studentName);
        studentDTO.setDob(dob);
        studentDTO.setRegistration_date(regDate);
        studentDTO.setStudent_id(studentId);

        try {
            if (studentBO.updateStudent(studentDTO)) {
                new Alert(Alert.AlertType.INFORMATION, "Student Update").show();
                loadTableData();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

    }

    public void GoToSaveOnAction(ActionEvent actionEvent) {
        String studentId = txtStudentId.getText();
        String studentName = txtStudentName.getText();
        String contact = txtContact.getText();
        LocalDate regDate = txtRegDate.getValue();
        LocalDate dob = Date.getValue();
        String phonePattern = "^(?:\\+94|0)(7\\d{8})$";

        if (studentId.isEmpty() && studentName.isEmpty() && contact.isEmpty() && regDate == null && dob == null) {
            new Alert(Alert.AlertType.ERROR, "Please fill all the fields", ButtonType.OK).show();
            return;
        }

        if (!contact.matches(phonePattern)) {
            new Alert(Alert.AlertType.ERROR, "Enter Valid Contact number").show();
            return;
        }

        StudentDTO studentDTO = new StudentDTO();
        studentDTO.setContact(contact);
        studentDTO.setName(studentName);
        studentDTO.setDob(dob);
        studentDTO.setRegistration_date(regDate);
        studentDTO.setStudent_id(studentId);

        try {
            if (studentBO.saveStudent(studentDTO)) {
                new Alert(Alert.AlertType.INFORMATION, "Student Saved").show();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }


    }
   @FXML
    public void tableLoadOnclick(MouseEvent mouseEvent) {
        StudentTM selected = Table.getSelectionModel().getSelectedItem();
        if (selected != null) {
            txtStudentId.setText(selected.getStudent_id());
            txtStudentName.setText(selected.getName());
            txtContact.setText(selected.getContact());
            Date.setValue(selected.getDob());
            txtRegDate.setValue(selected.getRegistration_date());
            combox.setItems(FXCollections.observableArrayList(selected.getContact()));

            btnsave.setDisable(true);
            btnupdate.setDisable(false);
            btndelete.setDisable(false);
        }
    }


}


