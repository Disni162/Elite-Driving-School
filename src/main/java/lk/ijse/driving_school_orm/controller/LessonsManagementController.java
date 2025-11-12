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
import lk.ijse.driving_school_orm.bo.BOFactory;
import lk.ijse.driving_school_orm.bo.BOTypes;
import lk.ijse.driving_school_orm.bo.custom.CourseBO;
import lk.ijse.driving_school_orm.bo.custom.InstructorBO;
import lk.ijse.driving_school_orm.bo.custom.LessonBO;
import lk.ijse.driving_school_orm.bo.custom.StudentBO;
import lk.ijse.driving_school_orm.dto.LessonDTO;
import lk.ijse.driving_school_orm.dto.tm.LessonTM;

import java.net.URL;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Optional;
import java.util.ResourceBundle;
import java.util.stream.Collectors;

public class LessonsManagementController  implements Initializable {
    private final LessonBO lessonBO = BOFactory.getInstance().getBO(BOTypes.Lessons);
    private final InstructorBO instructorBO = BOFactory.getInstance().getBO(BOTypes.Instructor);
    private final CourseBO courseBO = BOFactory.getInstance().getBO(BOTypes.Courses);
    private final StudentBO studentBO = BOFactory.getInstance().getBO(BOTypes.Student);
    @FXML
    private TableColumn<?, ?> CourseIdColumn;

    @FXML
    private VBox CustVbox;

    @FXML
    private TableColumn<?, ?> InstructorIdColumn;

    @FXML
    private TableView<LessonTM> Table;

    @FXML
    private AnchorPane anc1;

    @FXML
    private Button btnLessondelete;

    @FXML
    private Button btnLessonsave;

    @FXML
    private Button btnLessonupdate;

    @FXML
    private ComboBox<String> cmbCourseId;

    @FXML
    private ComboBox<String> cmbInstructorId;

    @FXML
    private ComboBox<String> cmbStudentId;

    @FXML
    private Label labCustDash;

    @FXML
    private Label lbl1stname;

    @FXML
    private Label lbl2ndName;

    @FXML
    private Label lblcontact;

    @FXML
    private Label lblcontact1;

    @FXML
    private Label lblcontact2;

    @FXML
    private Label lblcontact21;

    @FXML
    private Label lblcustId;

    @FXML
    private TableColumn<LessonTM, String> lessonIdColumn;


    @FXML
    private TableColumn<LessonTM, String> lessonStudentColumn;


    @FXML
    private ImageView logo1;

    @FXML
    private TableColumn<LessonTM, LocalDate> txtDateColumn;

    @FXML
    private TextField txtLessonId;

    @FXML
    private TextField txtStatus;

    @FXML
    private TableColumn<LessonTM, String> txtStatusColumn;

    @FXML
    private TableColumn<LessonTM, LocalTime> txtTimeColumn;

    @FXML
    private DatePicker txtdate;

    @FXML
    private TextField txttime;

    @FXML
    void CourseOnAction(ActionEvent event) {
        System.out.println("Selected Course ID: " + cmbCourseId.getValue());
    }
    @FXML
    void InstructorOnAction(ActionEvent event) {
        System.out.println("Selected Instructor ID: " + cmbInstructorId.getValue());
    }

    @FXML
    void StudentOnAction(ActionEvent event) {
        System.out.println("Selected Student ID: " + cmbStudentId.getValue());
    }





    @FXML
    void GoToSaveOnAction(ActionEvent event) {
        String lessonId = txtLessonId.getText();
        String studentId = cmbStudentId.getValue();
        String instructorId = cmbInstructorId.getValue();
        String courseId = cmbCourseId.getValue();
        LocalDate date = txtdate.getValue();
        String timeText = txttime.getText().trim();
        String status = txtStatus.getText();


        if (lessonId.isEmpty() || studentId == null || instructorId == null || courseId == null
                || date == null || timeText.isEmpty() || status.isEmpty()) {
            new Alert(Alert.AlertType.WARNING, "Please fill in all fields", ButtonType.OK).show();
            return;
        }


        if (!timeText.matches("([01]\\d|2[0-3]):[0-5]\\d")) {
            new Alert(Alert.AlertType.WARNING, "Invalid time format. Please use HH:mm (e.g., 09:30)").show();
            return;
        }

        LocalTime time = LocalTime.parse(timeText, DateTimeFormatter.ofPattern("HH:mm"));


        LessonDTO lessonDTO = new LessonDTO(lessonId, studentId, instructorId, courseId, date, time, status);


        try {
            if (lessonBO.saveLesson(lessonDTO)) {
                loadTableData();
                resetPage();
                new Alert(Alert.AlertType.INFORMATION, "Lesson saved successfully.").show();
            } else {
                new Alert(Alert.AlertType.ERROR, "Lesson not saved. Please check IDs and try again.").show();
            }
        } catch (Exception e) {
            e.printStackTrace();
//            new Alert(Alert.AlertType.ERROR, "Error while saving lesson.").show();
        }
    }


    private LocalTime parseTime(String input) {
        try {

            if (!input.matches("([01]\\d|2[0-3]):[0-5]\\d")) {
                return null; // invalid format
            }
            return LocalTime.parse(input, DateTimeFormatter.ofPattern("HH:mm"));
        } catch (Exception e) {
            return null;
        }
    }


    private void resetPage() throws SQLException {
        loadNextID();
        loadTableData();

        cmbStudentId.getSelectionModel().clearSelection();
        cmbInstructorId.getSelectionModel().clearSelection();
        cmbCourseId.getSelectionModel().clearSelection();

        txtdate.setValue(LocalDate.now());
        txttime.clear();
        txtStatus.clear();
        Table.getSelectionModel().clearSelection();

        btnLessonsave.setDisable(false);
        btnLessonupdate.setDisable(true);
        btnLessondelete.setDisable(true);
    }

    private void loadTableData() throws SQLException {
        List<LessonTM> tmList = lessonBO.getAllLesson()
                .stream()
                .map(dto -> new LessonTM(
                        dto.getLessonId(),
                        dto.getStudentId(),
                        dto.getInstructorId(),
                        dto.getCourseId(),
                        dto.getDate(),
                        dto.getTime(),
                        dto.getStatus()
                ))
                .collect(Collectors.toList());
        Table.setItems(FXCollections.observableArrayList(tmList).sorted());
    }

    private void loadNextID() throws SQLException {
        txtLessonId.setText(lessonBO.getNextId());

    }

    @FXML
    void GoToUpdateOnAction(ActionEvent event) {
        try {
            String lessonId = txtLessonId.getText();

            LocalTime time = parseTime(txttime.getText().trim());
            if (time == null) {
                new Alert(Alert.AlertType.WARNING, "Invalid time format. Please use HH:mm (e.g., 09:30 or 17:45)").show();
                return;
            }
            String studentId = cmbStudentId.getValue();
            String instructorID = cmbInstructorId.getValue();
            String courseID = cmbCourseId.getValue();
            LocalDate date = txtdate.getValue();
            String status = txtStatus.getText();

            if (lessonId.isEmpty() || studentId == null || courseID == null || instructorID == null || date == null || status.isEmpty()) {
                new Alert(Alert.AlertType.WARNING, "Please fill in all fields.").show();
                return;
            }

            LessonDTO lessonDTO = new LessonDTO(
                    lessonId,
                    studentId,
                    instructorID,
                    courseID,
                    date,
                    time,
                    status
            );

            if (lessonBO.updateLesson(lessonDTO)) {
                resetPage();
                new Alert(Alert.AlertType.INFORMATION, "Lesson updated successfully.").show();
            } else {
                new Alert(Alert.AlertType.WARNING, "Lesson update failed.").show();
            }
        } catch (Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Error while updating lesson.").show();
        }
    }


    @FXML
    void GoTodeleteOnAction(ActionEvent event) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION, "Are you sure you want to delete this lesson?", ButtonType.YES, ButtonType.NO);
        Optional<ButtonType> result = alert.showAndWait();
        if (result.isPresent() && result.get() == ButtonType.YES) {
            try {
                String lessonId = txtLessonId.getText();
                if (lessonBO.deleteLesson(lessonId)) {
                    resetPage();
                    new Alert(Alert.AlertType.INFORMATION, "Lesson deleted successfully.").show();
                } else {
                    new Alert(Alert.AlertType.ERROR, "Lesson could not be deleted.").show();
                }
            } catch (Exception e) {
                e.printStackTrace();
                new Alert(Alert.AlertType.ERROR, "Error while deleting lesson.").show();
            }
        }
    }

    @FXML
    void tableLoadOnclick(MouseEvent event) throws SQLException {
        LessonTM selected = Table.getSelectionModel().getSelectedItem();
        if (selected != null) {
            txtLessonId.setText(selected.getLessonId());
            cmbStudentId.setValue(selected.getStudentId());
            cmbInstructorId.setValue(selected.getInstructorId());
            cmbCourseId.setValue(selected.getCourseId());
            txtdate.setValue(selected.getDate());
            txttime.setText(selected.getTime() != null ? selected.getTime().format(DateTimeFormatter.ofPattern("HH:mm")) : "");
            txtStatus.setText(selected.getStatus());

            btnLessonsave.setDisable(true);
            btnLessonupdate.setDisable(false);
            btnLessondelete.setDisable(false);
        }
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

        lessonIdColumn.setCellValueFactory(new PropertyValueFactory<>("lessonId"));
        lessonStudentColumn.setCellValueFactory(new PropertyValueFactory<>("studentId"));
        InstructorIdColumn.setCellValueFactory(new PropertyValueFactory<>("instructorId"));
        CourseIdColumn.setCellValueFactory(new PropertyValueFactory<>("courseId"));
        txtDateColumn.setCellValueFactory(new PropertyValueFactory<>("date"));
        txtTimeColumn.setCellValueFactory(new PropertyValueFactory<>("time"));
        txtStatusColumn.setCellValueFactory(new PropertyValueFactory<>("status"));


        txtdate.setConverter(new javafx.util.StringConverter<>() {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

            @Override
            public String toString(LocalDate date) {
                return date != null ? formatter.format(date) : "";
            }

            @Override
            public LocalDate fromString(String string) {
                return (string != null && !string.isEmpty()) ? LocalDate.parse(string, formatter) : null;
            }
        });


        loadComboBoxes();
        try {
            resetPage();
        } catch (Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Failed to load lesson data.").show();
        }

    }

    private void loadComboBoxes() {
        try {
            cmbStudentId.setItems(FXCollections.observableArrayList(
                    studentBO.getAllStudent().stream()
                            .map(dto -> dto.getStudent_id())
                            .sorted()
                            .collect(Collectors.toList())
            ));
            cmbInstructorId.setItems(FXCollections.observableArrayList(
                    instructorBO.getAllInstructors().stream()
                            .map(dto -> dto.getId())
                            .sorted()
                            .collect(Collectors.toList())
            ));

            cmbCourseId.setItems(FXCollections.observableArrayList(
                    courseBO.getAllCourses().stream()
                            .map(dto -> dto.getId())
                            .sorted()
                            .collect(Collectors.toList())
            ));




        } catch (Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Failed to load combo box data.").show();
        }
    }
}
