package lk.ijse.driving_school_orm.bo.util;

//import lk.ijse.driving_school_orm.dto.CourseDTO;
import lk.ijse.driving_school_orm.dto.*;
//import lk.ijse.driving_school_orm.entity.Courses;
import lk.ijse.driving_school_orm.entity.*;

import java.sql.SQLException;
import java.util.List;


public class EntityDTOConverter {

    public StudentDTO getStudentDTO(Student student) {
        StudentDTO studentDTO = new StudentDTO();
        studentDTO.setStudent_id(student.getStudent_id());
        studentDTO.setName(student.getName());
        studentDTO.setContact(student.getContact());
        studentDTO.setDob(student.getDob());
        studentDTO.setRegistration_date(student.getRegistration_date());

        return studentDTO;
    }

    public Student getStudent(StudentDTO studentDTO) {
        Student student = new Student();
        student.setStudent_id(studentDTO.getStudent_id());
        student.setName(studentDTO.getName());
        student.setContact(studentDTO.getContact());
        student.setDob(studentDTO.getDob());
        student.setRegistration_date(studentDTO.getRegistration_date());
        return student;
    }

    public InstructorDTO getInstructorDTO(Instructor instructor) {
        InstructorDTO instructorDTO = new InstructorDTO();
        instructorDTO.setId(instructor.getInstructor_id());
        instructorDTO.setName(instructor.getInstructor_name());
        instructorDTO.setContact(instructor.getContact());
        instructorDTO.setAddress(instructor.getInstuctorAddress());

        return instructorDTO;
    }

    public Instructor getInstructor(InstructorDTO instructorDTO) {
        Instructor instructor = new Instructor();
        instructor.setInstructor_id(instructorDTO.getId());
        instructor.setInstructor_name(instructorDTO.getName());
        instructor.setContact(instructorDTO.getContact());
        instructor.setInstuctorAddress(instructorDTO.getAddress());

        return instructor;
    }


    public CourseDTO getCourseDTO(Courses course) {
        CourseDTO courseDTO = new CourseDTO();
        courseDTO.setId(course.getCourse_id());
        courseDTO.setName(course.getCourse_name());
        courseDTO.setDuration(course.getDuration());
        courseDTO.setFee(String.valueOf(course.getFee()));

        return courseDTO;
    }


    public Courses getCourse(CourseDTO courseDTO) {
        Courses course = new Courses();
        course.setCourse_id(courseDTO.getId());
        course.setCourse_name(courseDTO.getName());
        course.setDuration(courseDTO.getDuration());
        course.setFee(Double.parseDouble(courseDTO.getFee()));
        return course;
    }

    public Lesson getLesson(LessonDTO lessonDTO) {
        Lesson lesson = new Lesson();
        lesson.setLesson_id(lessonDTO.getLessonId());
        lesson.setDate(lessonDTO.getDate());
        lesson.setTime(lessonDTO.getTime());
        lesson.setStatus(lessonDTO.getStatus());

        return lesson;
    }

    public LessonDTO getLessonDTO(Lesson lesson) {
        LessonDTO lessonDTO = new LessonDTO();
        lessonDTO.setLessonId(lesson.getLesson_id());
        lessonDTO.setDate(lesson.getDate());
        lessonDTO.setTime(lesson.getTime());
        lessonDTO.setStatus(lesson.getStatus());

        return lessonDTO;
    }

    public Enroll getEnroll(EnrollDTO enrollDTO) {
        Enroll enroll = new Enroll();
        enroll.setId(enrollDTO.getEnrollId());
        enroll.setFee(enrollDTO.getFee());
        enroll.setDate(enrollDTO.getEnrollDate());
        enroll.setMethod(enrollDTO.getMethod());
        enroll.setStatus(enrollDTO.getStatus());
        return enroll;
    }

    public EnrollDTO getEnrollDTO(Enroll enroll) {
        EnrollDTO enrollDTO = new EnrollDTO();
        enrollDTO.setEnrollId(enroll.getId());
        enrollDTO.setFee(enroll.getFee());
        enrollDTO.setEnrollDate(enroll.getDate());
        enrollDTO.setMethod(enroll.getMethod());
        enrollDTO.setStatus(enroll.getStatus());
        return enrollDTO;
    }

    public UserDto getUserDTO(User user) {
        UserDto dto = new UserDto();
        dto.setUserName(user.getUserName());
        dto.setPassword(user.getPassword());
        dto.setEmail(user.getEmail());
        dto.setRole(user.getRole());
        return dto;
    }

    public static User getUser(UserDto dto) {
        User user = new User();
        user.setUserName(dto.getUserName());
        user.setPassword(dto.getPassword());
        user.setEmail(dto.getEmail());
        user.setRole(dto.getRole());
        return user;
    }

//    public PaymentDto getPaymentDTO(Payment payment) {
//        PaymentDto dto = new PaymentDto();
//        dto.setPayment_id(payment.getPayment_id());
//        dto.setStudent_id(payment.getStudent().getStudent_id());
//        dto.setFee(payment.getFee());
//        dto.setPaymentDate(payment.getPaymentDate());
//        dto.setPaymentMethod(payment.getPaymentMethod());
//        dto.setPaymentStatus(payment.getPaymentStatus());
//        return dto;
//    }
//
//    public Payment getPayment(PaymentDto dto) {
//        Payment payment = new Payment();
//        payment.setPayment_id(dto.getPayment_id());
//        payment.setFee(dto.getFee());
//        payment.setPaymentDate(dto.getPaymentDate());
//        payment.setPaymentMethod(dto.getPaymentMethod());
//        payment.setPaymentStatus(dto.getPaymentStatus());
//        return payment;
//    }

}


