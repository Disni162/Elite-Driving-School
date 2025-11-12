package lk.ijse.driving_school_orm.bo.custom.impl;

import lk.ijse.driving_school_orm.bo.custom.InstructorBO;
import lk.ijse.driving_school_orm.bo.util.EntityDTOConverter;
import lk.ijse.driving_school_orm.dao.DAOFactory;
import lk.ijse.driving_school_orm.dao.DAOTypes;
import lk.ijse.driving_school_orm.dao.custom.InstructorDAO;
import lk.ijse.driving_school_orm.dao.custom.StudentDAO;
import lk.ijse.driving_school_orm.dto.InstructorDTO;
import lk.ijse.driving_school_orm.dto.StudentDTO;
import lk.ijse.driving_school_orm.entity.Instructor;
import lk.ijse.driving_school_orm.entity.Student;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class InstructorBOImpl implements InstructorBO {

    private final EntityDTOConverter entityDTOConverter = new EntityDTOConverter();
    private final InstructorDAO instructorDAO = DAOFactory.getInstance().getDAO(DAOTypes.Instructor);

    @Override
    public List<InstructorDTO> getAllInstructors() throws SQLException {
        List<Instructor> instructors;
        instructors = instructorDAO.getAll();

        List<InstructorDTO> instructorDTOS = new ArrayList<>();
        for (Instructor instructor : instructors) {
            instructorDTOS.add(entityDTOConverter.getInstructorDTO(instructor));
        }

        return instructorDTOS;
    }

    @Override
    public boolean saveInstructors(InstructorDTO dto) throws SQLException {
        Instructor instructor = entityDTOConverter.getInstructor(dto);
        return instructorDAO.save(instructor);
    }

    @Override
    public boolean updateInstructors(InstructorDTO dto) throws SQLException {
        Instructor instructor = entityDTOConverter.getInstructor(dto);
        return instructorDAO.update(instructor);
    }

    @Override
    public boolean deleteInstructors(String id) throws SQLException {
        return instructorDAO.delete(id);
    }

    @Override
    public String getNextId() throws SQLException {
        String lastID = instructorDAO.getNextId();
        char tableChar ='I';
        if(lastID != null){
            String lastNumberString = lastID.substring(1);
            int lastNumber = Integer.parseInt(lastNumberString);
            int nextId = lastNumber + 1;
            return String.format(tableChar + "%03d", nextId);
        }
        return tableChar + "001";
    }
    }

