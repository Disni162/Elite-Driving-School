package lk.ijse.driving_school_orm.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
import lk.ijse.driving_school_orm.bo.BOFactory;
import lk.ijse.driving_school_orm.bo.BOTypes;
import lk.ijse.driving_school_orm.bo.custom.UserBo;
import lk.ijse.driving_school_orm.dto.UserDto;
import org.springframework.security.crypto.bcrypt.BCrypt;

public class LoginController {

    private UserBo userBO = BOFactory.getInstance().getBO(BOTypes.User);

    @FXML
    private Label Lblusername;

    @FXML
    private TextField Txtuser;

    @FXML
    private AnchorPane ancPane2;

    @FXML
    private AnchorPane anc1;

    @FXML
    private AnchorPane loginAnc;
    @FXML
    private Button btnLogin;


    @FXML
    private Label lblPassword;

    @FXML
    private Label lbtitle;

    @FXML
    private PasswordField txtPassword;





    @FXML
    void btnLog(ActionEvent event) {


        String username = Txtuser.getText();
        String password = txtPassword.getText();

        if (username.isEmpty() || password.isEmpty()) {
            new Alert(Alert.AlertType.ERROR, "User Name or Password is Empty!").show();
            return;
        }

        try {
            UserDto userDTO = userBO.findById(username);

            if (userDTO == null) {
                new Alert(Alert.AlertType.ERROR, "User not found!").show();
                return;
            }


            if (!BCrypt.checkpw(password, userDTO.getPassword())) {
                new Alert(Alert.AlertType.ERROR, "Wrong username or password!").show();
                return;
            }


            navigateTo("/view/AdminDashboard.fxml");

        } catch (Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Something went wrong!").show();
        }
    }


    private void navigateTo(String path) {
        try {
            loginAnc.getChildren().clear();

            Parent root = FXMLLoader.load(getClass().getResource(path));
            loginAnc.getChildren().add(root);
        } catch (Exception e) {
            e.printStackTrace();
            showAlert("Failed to load the dashboard.");
        }
    }

    private void showAlert(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Login Error");
        alert.setContentText(message);
        alert.show();
    }
    public void linkGoToForgetPassword(ActionEvent event) {
    }
    }


