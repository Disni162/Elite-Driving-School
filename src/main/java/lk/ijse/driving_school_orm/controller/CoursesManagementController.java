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
import lk.ijse.driving_school_orm.dto.CourseDTO;
import lk.ijse.driving_school_orm.dto.StudentDTO;
import lk.ijse.driving_school_orm.dto.tm.CourseTM;
import lk.ijse.driving_school_orm.dto.tm.StudentTM;

import java.net.URL;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;
import java.util.ResourceBundle;

public class CoursesManagementController implements Initializable {

    @FXML
    private TableColumn<CourseTM, String > CourseIdColumn;

    @FXML
    private TableColumn<CourseTM , String> CourseNameColumn;

    @FXML
    private TableView<CourseTM> CourseTable;

    @FXML
    private VBox CustVbox;

    @FXML
    private TableColumn<CourseTM, String> DurationColumn;

    @FXML
    private TableColumn<CourseTM, Double> FeeColumn;

    @FXML
    private AnchorPane anc1;

    @FXML
    private Button btnCoursedelete;

    @FXML
    private Button btnCoursesave;

    @FXML
    private Button btnCourseupdate;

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
    private TextField txtCourseFee;

    @FXML
    private TextField txtCourseId;

    @FXML
    private TextField txtCourseName;

    @FXML
    private TextField txtDuration;


    @FXML
    void GoToDeleteOnAction(ActionEvent event) {
        String id = txtCourseId.getText();

        if(id.isEmpty()){
            new Alert(Alert.AlertType.ERROR, "Please Enter Course ID").show();
            return;
        }

        try {
            if(courseBO.deleteCourses(id)){
                new Alert(Alert.AlertType.INFORMATION, "Course Deleted").show();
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

        btnCoursesave.setDisable(false);
        btnCourseupdate.setDisable(true);
        btnCoursedelete.setDisable(true);

        txtCourseName.clear();
        txtDuration.clear();
        txtCourseFee.clear();

    }

    @FXML
    void GoToSaveOnAction(ActionEvent event) {
      String courseId = txtCourseId.getText();
      String courseName = txtCourseName.getText();
      String duration = txtDuration.getText();
      String fee =txtCourseFee.getText();

      if (courseId.isEmpty() || courseName.isEmpty() || duration.isEmpty() ||  fee.isEmpty()) {
          new Alert(Alert.AlertType.ERROR, "Please fill all fields").show();
          return;
      }

      Double feeDouble ;
      try{
          feeDouble = Double.parseDouble(fee);
      }catch (NumberFormatException e){
          new Alert(Alert.AlertType.ERROR, "Enter valid number for fee").show();
          return;
      }

      CourseDTO courseDTO = new CourseDTO();

      courseDTO.setId(courseId);
      courseDTO.setName(courseName);
      courseDTO.setDuration(duration);
      courseDTO.setFee(String.valueOf(feeDouble));


      try{

          boolean isSaved =  courseBO.saveCourses(courseDTO);
          if(isSaved){
              new Alert(Alert.AlertType.INFORMATION, "Saved").show();
              loadAllCourses();
          }
      }catch (SQLException e){
          e.printStackTrace();
          new Alert(Alert.AlertType.ERROR, "Something went wrong").show();
      }
    }

    private void loadAllCourses() {
        try {
            List<CourseDTO> allcourses = courseBO.getAllCourses();
            List<CourseDTO> oblist = FXCollections.observableArrayList(allcourses);

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private final CourseBO courseBO = BOFactory.getInstance().getBO(BOTypes.Courses);
    @FXML
    void GoToUpdateOnAction(ActionEvent event) {
        String id = txtCourseId.getText();
        String  name= txtCourseName.getText();
        String duration = txtDuration.getText();
        String fee = txtCourseFee.getText();



        if (id.isEmpty() && name.isEmpty()) {
            new Alert(Alert.AlertType.ERROR, "Please enter Course ID And Name to Update", ButtonType.OK).show();
            return;
        }

        CourseDTO courseDTO = new CourseDTO();
        courseDTO.setId(id);
        courseDTO.setName(name);
        courseDTO.setDuration(duration);
        courseDTO.setFee(fee);


        try {
            if (courseBO.updateCourses(courseDTO)) {
                new Alert(Alert.AlertType.INFORMATION, "Course Update").show();
                loadTableData();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }


    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        loadNextID();
      CourseIdColumn.setCellValueFactory(new PropertyValueFactory<>("id"));
      CourseNameColumn.setCellValueFactory(new PropertyValueFactory<>("name"));
        DurationColumn.setCellValueFactory(new PropertyValueFactory<>("duration"));
        FeeColumn.setCellValueFactory(new PropertyValueFactory<>("fee"));

        loadTableData();
    }


    private void loadTableData() {
        try {
            List<CourseDTO> courseDTOS = courseBO.getAllCourses();

            ObservableList<CourseTM> list = FXCollections.observableArrayList();
            for (CourseDTO courseDTO : courseDTOS) {
                CourseTM courseTM = new CourseTM(
                        courseDTO.getId(),
                        courseDTO.getName(),
                        courseDTO.getDuration(),
                        courseDTO.getFee()

                );
                System.out.println(courseDTO.getId());
                System.out.println(courseDTO.getName());
                System.out.println(courseDTO.getDuration());
                System.out.println(courseDTO.getFee());


                list.add(courseTM);
            }
            CourseTable.setItems(list);
        } catch (Exception e) {
            e.printStackTrace();
        }

    }


    private void loadNextID() {
        try {
            txtCourseId.setText(courseBO.getNextId());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void tableLoadOnclick(MouseEvent mouseEvent) {
        CourseTM selected = CourseTable.getSelectionModel().getSelectedItem();
        if (selected != null) {
            txtCourseId.setText(selected.getId());
            txtCourseName.setText(selected.getName());
            txtDuration.setText(selected.getDuration());
            txtCourseFee.setText(selected.getFee());


            btnCoursesave.setDisable(true);
            btnCourseupdate.setDisable(false);
            btnCoursedelete.setDisable(false);
        }
    }
}






