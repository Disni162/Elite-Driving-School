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
import lk.ijse.driving_school_orm.bo.custom.InstructorBO;
import lk.ijse.driving_school_orm.dto.InstructorDTO;
import lk.ijse.driving_school_orm.dto.StudentDTO;
import lk.ijse.driving_school_orm.dto.tm.InstructorTM;
import lk.ijse.driving_school_orm.dto.tm.StudentTM;

import java.net.URL;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;
import java.util.ResourceBundle;

public class InstructorsManagementController implements Initializable {
private final InstructorBO instructorBO = BOFactory.getInstance().getBO(BOTypes.Instructor);
    @FXML
    private AnchorPane AnchorPane;

    @FXML
    private VBox CustVbox;

    @FXML
    private TableColumn<InstructorTM, String> Instuctor1stNameColumn;

    @FXML
    private TableColumn<InstructorTM, String> InstuctorAddressColumn;

    @FXML
    private TableColumn<InstructorTM, String> InstuctorContactColumn;

    @FXML
    private TableColumn<InstructorTM, String> InstuctorIdColumn;

    @FXML
    private TableView<InstructorTM> Table;

    @FXML
    private AnchorPane anc2;

    @FXML
    private Button btnInstuctordelete;

    @FXML
    private Button btnInstuctorsave;

    @FXML
    private Button btnInstuctorupdate;

    @FXML
    private Label labCustDash;

    @FXML
    private Label lbl1stname;

    @FXML
    private Label lbladdress;

    @FXML
    private Label lblcontact;

    @FXML
    private Label lblcustId;

    @FXML
    private ImageView logo1;

    @FXML
    private TextField txtFirstName;

    @FXML
    private TextField txtInstuctorAddress;

    @FXML
    private TextField txtInstuctorContact;

    @FXML
    private TextField txtInstuctorId;


    @FXML
    void GoToDeleteOnAction(ActionEvent event) {
        String id = txtInstuctorId.getText();

        if(id.isEmpty()){
            new Alert(Alert.AlertType.ERROR, "Please Enter Instructor ID").show();
            return;
        }

        try {
            if(instructorBO.deleteInstructors(id)){
                new Alert(Alert.AlertType.INFORMATION, "Instructor Deleted").show();
                loadTableData();
                resetPage();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private void resetPage() {
        loadNextID();
        loadTableData();

        btnInstuctorsave.setDisable(false);
        btnInstuctorupdate.setDisable(true);
        btnInstuctordelete.setDisable(true);

        txtFirstName.clear();
        txtInstuctorAddress.clear();
        txtInstuctorContact.clear();
    }

    private void loadNextID() {
        try {
            txtInstuctorId.setText(instructorBO.getNextId());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    void GoToSaveOnAction(ActionEvent event ){
        String id = txtInstuctorId.getText();
        String name = txtFirstName.getText();
        String address = txtInstuctorAddress.getText();
        String contact = txtInstuctorContact.getText();
        String phonePattern = "^(?:\\+94|0)(7\\d{8})$";

        if (id.isEmpty() && name.isEmpty() && address.isEmpty() && contact.isEmpty()) {
            new Alert(Alert.AlertType.ERROR, "Please fill all the fields", ButtonType.OK).show();
            return;
        }

        if (!contact.matches(phonePattern)) {
            new Alert(Alert.AlertType.ERROR, "Enter Valid Contact number").show();
            return;
        }

        InstructorDTO instructorDTO = new InstructorDTO();
        instructorDTO.setName(name);
        instructorDTO.setAddress(address);
        instructorDTO.setContact(contact);
        instructorDTO.setId(id);

        try {
            if (instructorBO.saveInstructors(instructorDTO)) {
                new Alert(Alert.AlertType.INFORMATION, "Instructer Saved").show();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }




    }

    @FXML
    void GoToUpdateOnAction(ActionEvent event) {
        String id= txtInstuctorId.getText();
        String name = txtFirstName.getText();
        String address = txtInstuctorAddress.getText();
        String contact = txtInstuctorContact.getText();
        String phonePattern = "^(?:\\+94|0)(7\\d{8})$";

        if (id.isEmpty() && name.isEmpty()) {
            new Alert(Alert.AlertType.ERROR, "Please enter Instructor ID And Name to Update", ButtonType.OK).show();
            return;
        }

        if(!contact.matches(phonePattern)){
            new Alert(Alert.AlertType.ERROR , "Contact number is not valid").show();
            return;
        }



        InstructorDTO instructorDTO = new InstructorDTO();
        instructorDTO.setId(id);
        instructorDTO.setName(name);
        instructorDTO.setAddress(address);
        instructorDTO.setContact(contact);

        try {
            if (instructorBO.updateInstructors(instructorDTO)) {
                new Alert(Alert.AlertType.INFORMATION, "Instructor Update").show();
                loadTableData();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private void loadTableData() {
        try {
            List<InstructorDTO> instructorDTOS = instructorBO.getAllInstructors();

            ObservableList<InstructorTM> list = FXCollections.observableArrayList();
            for (InstructorDTO instructorDTO : instructorDTOS) {
                InstructorTM instructorTM = new InstructorTM(
                        instructorDTO.getId(),
                        instructorDTO.getName(),
                        instructorDTO.getAddress(),
                        instructorDTO.getContact()
                );
                System.out.println(instructorDTO.getId());
                System.out.println(instructorDTO.getName());
                System.out.println(instructorDTO.getAddress());
                System.out.println(instructorDTO.getContact());


                list.add(instructorTM);
            }
            Table.setItems(list);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void tableLoadOnclick(MouseEvent mouseEvent) {
        InstructorTM selected = Table.getSelectionModel().getSelectedItem();
        if (selected != null) {
            txtInstuctorId.setText(selected.getId());
            txtFirstName.setText(selected.getName());
            txtInstuctorAddress.setText(selected.getAddress());
            txtInstuctorContact.setText(selected.getContact());


            btnInstuctorsave.setDisable(true);
            btnInstuctorupdate.setDisable(false);
            btnInstuctordelete.setDisable(false);
        }
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        loadNextID();
        InstuctorIdColumn.setCellValueFactory(new PropertyValueFactory<>("id"));
        Instuctor1stNameColumn.setCellValueFactory(new PropertyValueFactory<>("name"));
        InstuctorAddressColumn.setCellValueFactory(new PropertyValueFactory<>("address"));
        InstuctorContactColumn.setCellValueFactory(new PropertyValueFactory<>("contact"));

        loadTableData();
    }
}
