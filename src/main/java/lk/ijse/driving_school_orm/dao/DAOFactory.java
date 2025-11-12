package lk.ijse.driving_school_orm.dao;

import lk.ijse.driving_school_orm.bo.custom.impl.LessonBOImpl;
import lk.ijse.driving_school_orm.dao.custom.impl.*;

public class DAOFactory {
    private static DAOFactory daoFactory;

    private DAOFactory() {
    }

    public static DAOFactory getInstance() {
        return daoFactory == null ? (daoFactory = new DAOFactory()) : daoFactory;
    }

    public <T extends SuperDAO> T getDAO(DAOTypes daoType) {
        return switch (daoType) {
            case Student -> (T) new StudentDAOIMPL();
            case Course -> (T) new CourseDAOImpl();
            case Instructor -> (T) new InstructorDAOImpl();
            case Lessons -> (T)new LessonDAOImpl();
            case Enroll -> (T) new EnrollDAOImpl();
//            case Payment -> (T) new PaymentDAOImpl();
            case User -> (T) new UserDAOImpl();
        };
    }
}
