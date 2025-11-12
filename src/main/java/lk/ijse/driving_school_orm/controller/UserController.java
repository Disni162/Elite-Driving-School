package lk.ijse.driving_school_orm.controller;

import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.VBox;
import lk.ijse.driving_school_orm.bo.BOFactory;
import lk.ijse.driving_school_orm.bo.BOTypes;
import lk.ijse.driving_school_orm.bo.custom.UserBo;
import lk.ijse.driving_school_orm.dto.UserDto;
import lk.ijse.driving_school_orm.dto.tm.UserTM;
import org.springframework.security.crypto.bcrypt.BCrypt;


import java.net.URL;
import java.sql.SQLException;
import java.util.List;
import java.util.ResourceBundle;
import java.util.stream.Collectors;

public class UserController implements Initializable {

    private final UserBo userBo = BOFactory.getInstance().getBO(BOTypes.User);

    @FXML
    private VBox CustVbox;

    @FXML
    private Button btndelete, btnsave, btnupdate;

    @FXML
    private ComboBox<String> cmbRole;

    @FXML
    private TableView<UserTM> table;

    @FXML
    private TableColumn<UserTM, String> colUsername, colEmail, colRole;

    @FXML
    private TextField txtUsername, txtPassword, txtEmail;


    @FXML
    void GoToSaveOnAction(ActionEvent event) {
        String userName = txtUsername.getText();
        String password = txtPassword.getText();
        String role = cmbRole.getValue();
        String email = txtEmail.getText();
        String emailRegex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$";

        if (userName.isEmpty() || password.isEmpty() || role == null || email.isEmpty()) {
            new Alert(Alert.AlertType.ERROR, "Please fill all the fields").show();
            return;
        }

        if (!email.matches(emailRegex)) {
            new Alert(Alert.AlertType.ERROR, "Invalid Email").show();
            return;
        }

        String enPassword = BCrypt.hashpw(password, BCrypt.gensalt(12));
        UserDto dto = new UserDto(userName, enPassword, role, email);

        try {
            boolean isSaved = userBo.save(dto);
            if (isSaved) {
                new Alert(Alert.AlertType.INFORMATION, "User Saved Successfully").show();
                resetPage();
            } else {
                new Alert(Alert.AlertType.WARNING, "Save Failed").show();
            }
        } catch (SQLException e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Something went wrong").show();
        }
    }


    @FXML
    void GoToUpdateOnAction(ActionEvent event) {
        String userName = txtUsername.getText();
        String password = txtPassword.getText();
        String role = cmbRole.getValue();
        String email = txtEmail.getText();

        if (userName.isEmpty() || password.isEmpty() || role == null || email.isEmpty()) {
            new Alert(Alert.AlertType.ERROR, "Please fill all fields").show();
            return;
        }

        String enPassword = BCrypt.hashpw(password, BCrypt.gensalt(12));
        UserDto dto = new UserDto(userName, enPassword, role, email);

        try {
            boolean updated = userBo.update(dto);
            if (updated) {
                new Alert(Alert.AlertType.INFORMATION, "User Updated Successfully").show();
                resetPage();
            } else {
                new Alert(Alert.AlertType.WARNING, "Update Failed").show();
            }
        } catch (SQLException e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Something went wrong").show();
        }
    }


    @FXML
    void GoToDeleteOnAction(ActionEvent event) {
        String id = txtUsername.getText();
        if (id.isEmpty()) {
            new Alert(Alert.AlertType.WARNING, "Enter User Name").show();
            return;
        }

        try {
            if (userBo.delete(id)) {
                new Alert(Alert.AlertType.INFORMATION, "User Deleted").show();
                resetPage();
            } else {
                new Alert(Alert.AlertType.WARNING, "Delete Failed").show();
            }
        } catch (SQLException e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Something went wrong").show();
        }
    }


    @FXML
    void loadTableOnClicked(MouseEvent event) {
        UserTM selected = table.getSelectionModel().getSelectedItem();
        if (selected != null) {
            txtUsername.setText(selected.getUserName());
            txtPassword.setText(""); // Don't show hashed password
            txtEmail.setText(selected.getEmail());
            cmbRole.setValue(selected.getRole());

            btnsave.setDisable(true);
            btndelete.setDisable(false);
            btnupdate.setDisable(false);
        }
    }


    private void resetPage() {
        try {
            loadTableData();
        } catch (SQLException e) {
            e.printStackTrace();
        }

        txtUsername.clear();
        txtPassword.clear();
        txtEmail.clear();
        cmbRole.setValue(null);

        btnsave.setDisable(false);
        btndelete.setDisable(true);
        btnupdate.setDisable(true);
    }


    private void loadTableData() throws SQLException {
        List<UserTM> tmList = userBo.getAll()
                .stream()
                .map(dto -> new UserTM(dto.getUserName(), "", dto.getEmail(), dto.getRole()))
                .collect(Collectors.toList());

        table.setItems(FXCollections.observableArrayList(tmList));
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        try {

            loadTableData();
        } catch (SQLException e) {
            e.printStackTrace();
        }

        // Disable buttons initially
        btndelete.setDisable(true);
        btnupdate.setDisable(true);


        cmbRole.getItems().addAll("Admin", "Instructor", "Student");
    }

    public void GoToUpadateOnAction(ActionEvent actionEvent) {
    }
}
