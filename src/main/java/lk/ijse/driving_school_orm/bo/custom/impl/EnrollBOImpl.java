package lk.ijse.driving_school_orm.bo.custom.impl;

import lk.ijse.driving_school_orm.bo.custom.EnrollBO;
import lk.ijse.driving_school_orm.bo.util.EntityDTOConverter;
import lk.ijse.driving_school_orm.dao.DAOFactory;
import lk.ijse.driving_school_orm.dao.DAOTypes;
import lk.ijse.driving_school_orm.dao.custom.CourseDAO;
import lk.ijse.driving_school_orm.dao.custom.EnrollDAO;
import lk.ijse.driving_school_orm.dao.custom.StudentDAO;
import lk.ijse.driving_school_orm.dto.CourseDTO;
import lk.ijse.driving_school_orm.dto.EnrollDTO;
import lk.ijse.driving_school_orm.entity.Courses;
import lk.ijse.driving_school_orm.entity.Enroll;
import lk.ijse.driving_school_orm.entity.Student;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class EnrollBOImpl implements EnrollBO {

    private final EntityDTOConverter entityDTOConverter = new EntityDTOConverter();
    private final EnrollDAO enrollDAO = DAOFactory.getInstance().getDAO(DAOTypes.Enroll);
    private final StudentDAO studentDAO = DAOFactory.getInstance().getDAO(DAOTypes.Student);
    private final CourseDAO courseDAO = DAOFactory.getInstance().getDAO(DAOTypes.Course);


    @Override
    public List<EnrollDTO> getAllEnroll() throws SQLException {List<Enroll> enrolls = enrollDAO.getAll();
        List<EnrollDTO> enrollDTOS = new ArrayList<>();

        for (Enroll enroll : enrolls) {
            EnrollDTO enrollDTO = entityDTOConverter.getEnrollDTO(enroll);

            enrollDTO.setStudentId(enroll.getStudent().getStudent_id());
            enrollDTO.setCourseId(enroll.getCourse().getCourse_id());

            enrollDTO.setMethod(enroll.getMethod());
            enrollDTO.setStatus(enroll.getStatus());

            enrollDTOS.add(enrollDTO);
        }
        return enrollDTOS;
    }

    @Override
    public boolean saveEnroll(EnrollDTO enrollDTO) {
        Optional<Student> student = studentDAO.findById(enrollDTO.getStudentId());
        Optional<Courses> course = courseDAO.findById(enrollDTO.getCourseId());

        Enroll enroll = entityDTOConverter.getEnroll(enrollDTO);


        enroll.setFee(enrollDTO.getFee());
        enroll.setDate(enrollDTO.getEnrollDate());


        enroll.setStudent(student.orElseThrow(() -> new RuntimeException("Student not found")));
        enroll.setCourse(course.orElseThrow(() -> new RuntimeException("Course not found")));


        enroll.setMethod(enrollDTO.getMethod());
        enroll.setStatus(enrollDTO.getStatus());

        return enrollDAO.save(enroll);
    }


    @Override
    public String getNextId() throws SQLException {
        String lastID = enrollDAO.getNextId();
        char tableChar = 'U';
        if (lastID != null) {
            String lastIdNumberString = lastID.substring(1);
            int lastIdNumber = Integer.parseInt(lastIdNumberString);
            int nextId = lastIdNumber + 1;
            return String.format( tableChar +"%03d", nextId);
        }
        return tableChar + "001";
    }

    @Override
    public boolean deleteEnroll(String id) {
        return enrollDAO.delete(id);
    }

    @Override
    public boolean updateEnroll(EnrollDTO enrollDTO) {
        Optional<Student> student = studentDAO.findById(enrollDTO.getStudentId());
        Optional<Courses> course = courseDAO.findById(enrollDTO.getCourseId());

        Enroll enroll = entityDTOConverter.getEnroll(enrollDTO);

        enroll.setStudent(student.get());
        enroll.setCourse(course.get());
        enroll.setMethod(enrollDTO.getMethod());
        enroll.setStatus(enrollDTO.getStatus());

        return enrollDAO.update(enroll);
    }





    @Override
    public Optional<EnrollDTO> findById(String enrollId) {
        try {
            Optional<Enroll> enrollOpt = enrollDAO.findById(enrollId);
            return enrollOpt.map(enroll -> new EnrollDTO(
                    enroll.getId(),
                    enroll.getFee(),
                    enroll.getDate(),
                    enroll.getStudent().getStudent_id(),
                    enroll.getCourse().getCourse_id(),
                    enroll.getMethod(),
                    enroll.getStatus()
                        ));
        } catch (SQLException e) {
            e.printStackTrace();
            return Optional.empty();
        }
    }

    @Override
    public Optional<CourseDTO> getCourseById(String courseId) {
        Optional<Courses> courseOpt = courseDAO.findById(courseId);
        if (courseOpt.isPresent()) {
            Courses c = courseOpt.get();
            return Optional.of(new CourseDTO(((Courses) c).getCourse_id(), c.getCourse_name(), c.getDuration(), c.getFee()));
        }
        return Optional.empty();
    }




}
