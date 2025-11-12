package lk.ijse.driving_school_orm.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class AdminDashboardController {

    public javafx.scene.layout.AnchorPane mainanckercontainer;
    @FXML
    private AnchorPane AnchorPane;

    @FXML
    private AnchorPane anc1;

    @FXML
    private AnchorPane anc2;

    @FXML
    private Button btnBack;

    @FXML
    private Button btnCourse;

    @FXML
    private Button btnInstructor;

    @FXML
    private Button btnLesson;

    @FXML
    private Button btnPayment;

    @FXML
    private Button btnStudent;

    @FXML
    private Button btnUser;

    @FXML
    private ImageView image;

    @FXML
    private ImageView imgLogo;

    @FXML
    private ImageView logo1;

    @FXML
    void onActionCourse(ActionEvent event) {
   navigateTo("/view/CoursesManagement.fxml");
    }

    @FXML
    void onActionInstuctor(ActionEvent event) {
navigateTo("/view/InstructorsManagement.fxml");
    }

    @FXML
    void onActionLesson(ActionEvent event) {
    navigateTo("/view/LessonsManagement.fxml");
    }

    @FXML
    void onActionPayment(ActionEvent event) {
    navigateTo("/view/Payment.fxml");
    }

    @FXML
    void onActionStudent(ActionEvent event) {
    navigateTo("/view/StudentManagement.fxml");
    }

    @FXML
    void onActionUser(ActionEvent event) {
    navigateTo("/view/User.fxml");
    }
    @FXML
    private Button btnEnroll;


    @FXML
    void onActionEnroll(ActionEvent event) {
    navigateTo("/view/Enroll.fxml");
    }

    private void navigateTo(String path) {
        try {
            anc1.getChildren().clear();


            AnchorPane anchorPane = FXMLLoader.load(getClass().getResource(path));

            anchorPane.prefWidthProperty().bind(anc1.widthProperty());
            anchorPane.prefHeightProperty().bind(anc1.heightProperty());

            anc1.getChildren().add(anchorPane);
        } catch (IOException e) {
            new Alert(Alert.AlertType.ERROR, "Page not found..!").show();
            e.printStackTrace();
        }
    }

}

