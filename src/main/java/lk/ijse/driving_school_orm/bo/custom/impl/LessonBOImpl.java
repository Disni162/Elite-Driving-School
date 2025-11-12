package lk.ijse.driving_school_orm.bo.custom.impl;

import lk.ijse.driving_school_orm.bo.custom.LessonBO;
import lk.ijse.driving_school_orm.bo.util.EntityDTOConverter;
import lk.ijse.driving_school_orm.dao.DAOFactory;
import lk.ijse.driving_school_orm.dao.DAOTypes;
import lk.ijse.driving_school_orm.dao.custom.CourseDAO;
import lk.ijse.driving_school_orm.dao.custom.InstructorDAO;
import lk.ijse.driving_school_orm.dao.custom.LessonDAO;
import lk.ijse.driving_school_orm.dao.custom.StudentDAO;
import lk.ijse.driving_school_orm.dto.InstructorDTO;
import lk.ijse.driving_school_orm.dto.LessonDTO;
import lk.ijse.driving_school_orm.entity.Courses;
import lk.ijse.driving_school_orm.entity.Instructor;
import lk.ijse.driving_school_orm.entity.Lesson;
import lk.ijse.driving_school_orm.entity.Student;
import org.hibernate.query.Query;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class LessonBOImpl implements LessonBO {
    private final EntityDTOConverter entityDTOConverter = new EntityDTOConverter();
    private final LessonDAO lessonDAO = DAOFactory.getInstance().getDAO(DAOTypes.Lessons);
    private final StudentDAO studentDAO = DAOFactory.getInstance().getDAO(DAOTypes.Student);
    private final InstructorDAO instructorDAO = DAOFactory.getInstance().getDAO(DAOTypes.Instructor);
    private final CourseDAO courseDAO = DAOFactory.getInstance().getDAO(DAOTypes.Course);

    @Override
    public List<LessonDTO> getAllLesson() throws SQLException {
//        List<Lesson> lessons = lessonDAO.getAll();
//        List<LessonDTO> lessonDTOS = new ArrayList<>();
//
//        for (Lesson lesson : lessons) {
//            LessonDTO lessonDTO = new LessonDTO();
//
//            Optional<Student> student = studentDAO.findById(lesson.getStudent().getStudent_id());
//            Optional<Instructor> instructor = instructorDAO.findById(lesson.getInstructor().getInstructor_id());
//            Optional<Courses>courses = courseDAO.findById(lesson.getCourses().getCourse_id());
//
//            lessonDTO.setLessonId(lesson.getLesson_id());
//            lessonDTO.setStatus(lesson.getStatus());
//            lessonDTO.setTime(lesson.getTime());
//            lessonDTO.setDate(lesson.getDate());
//
//            lessonDTO.setStudentId(student.get().getStudent_id());
//            lessonDTO.setInstructorId(instructor.get().getInstructor_id());
//            lessonDTO.setCourseId(courses.get().getCourse_id());
//
//            lessonDTOS.add(lessonDTO);
//        }
//
//        return lessonDTOS;
        List<Lesson> lessons;
        lessons = lessonDAO.getAll();

        List<LessonDTO> lessonDTOS = new ArrayList<>();

        for (Lesson lesson : lessons) {
            LessonDTO dto = entityDTOConverter.getLessonDTO(lesson);

            dto.setStudentId(lesson.getStudent().getStudent_id());
            dto.setInstructorId(lesson.getInstructor().getInstructor_id());
            dto.setCourseId(lesson.getCourses().getCourse_id());

            lessonDTOS.add(dto);
        }


        return lessonDTOS;
    }

    @Override
    public boolean saveLesson(LessonDTO dto) throws SQLException {
//        Optional<Student> student = studentDAO.findById(dto.getStudentId());
//        Optional<Instructor> instructor = instructorDAO.findById(dto.getInstructorId());
//        Optional<Courses> course = courseDAO.findById(dto.getCourseId());
//
//        Lesson lesson = entityDTOConverter.getLesson(dto);
//        lesson.setStudent(student.get());
//        lesson.setInstructor(instructor.get());
//        lesson.setCourses(course.get());
//        return lessonDAO.save(lesson);
//        Lesson lesson = entityDTOConverter.getLesson(dto);
//        return lessonDAO.save(lesson);

        Optional<Student> studentOpt = studentDAO.findById(dto.getStudentId());
        Optional<Instructor> instructorOpt = instructorDAO.findById(dto.getInstructorId());
        Optional<Courses> courseOpt = courseDAO.findById(dto.getCourseId());

        if (studentOpt.isEmpty()) {
            throw new SQLException("Student ID " + dto.getStudentId() + " not found");
        }
        if (instructorOpt.isEmpty()) {
            throw new SQLException("Instructor ID " + dto.getInstructorId() + " not found");
        }
        if (courseOpt.isEmpty()) {
            throw new SQLException("Course ID " + dto.getCourseId() + " not found");
        }

        System.out.println("=====================================================================================");
        System.out.println(studentOpt.get().getStudent_id());
        System.out.println(studentOpt.get().getName());
        System.out.println(studentOpt.get().getDob());

        System.out.println(instructorOpt.get().getInstructor_id());
        System.out.println(instructorOpt.get().getInstructor_name());
        System.out.println(instructorOpt.get().getInstuctorAddress());
        System.out.println(instructorOpt.get().getContact());

        System.out.println(courseOpt.get().getCourse_id());
        System.out.println(courseOpt.get().getCourse_name());
        System.out.println(courseOpt.get().getDuration());

        Lesson lesson = entityDTOConverter.getLesson(dto);
        lesson.setStudent(studentOpt.get());
        lesson.setInstructor(instructorOpt.get());
        lesson.setCourses(courseOpt.get());

        return lessonDAO.save(lesson);
    }

    @Override
    public boolean updateLesson(LessonDTO dto) throws SQLException {
        Optional<Student> student = studentDAO.findById(dto.getStudentId());
        Optional<Instructor> instructor = instructorDAO.findById(dto.getInstructorId());
        Optional<Courses> course = courseDAO.findById(dto.getCourseId());

        Lesson lesson = entityDTOConverter.getLesson(dto);
        lesson.setStudent(student.get());
        lesson.setInstructor(instructor.get());
        lesson.setCourses(course.get());
        return lessonDAO.update(lesson);
    }

    @Override
    public boolean deleteLesson(String id) throws SQLException {
        return lessonDAO.delete(id);
    }

    @Override
    public String getNextId() throws SQLException {
        String lastID = lessonDAO.getNextId();
        char tableChar ='L';
        if(lastID != null){
            String lastNumberString = lastID.substring(1);
            int lastNumber = Integer.parseInt(lastNumberString);
            int nextId = lastNumber + 1;
            return String.format(tableChar + "%03d", nextId);
        }
        return tableChar + "001";
    }

}
