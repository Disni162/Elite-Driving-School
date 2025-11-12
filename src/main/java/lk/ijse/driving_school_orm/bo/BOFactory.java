package lk.ijse.driving_school_orm.bo;

//import lk.ijse.driving_school_orm.bo.custom.impl.CourseBOImpl;
import lk.ijse.driving_school_orm.bo.custom.impl.*;
import lk.ijse.driving_school_orm.bo.custom.impl.InstructorBOImpl;

//import static lk.ijse.driving_school_orm.dao.DAOTypes.Payment;

public class BOFactory {
    private static BOFactory boFactory;

    private BOFactory() {
    }

    public static BOFactory getInstance() {
        return boFactory == null ? (boFactory = new BOFactory()) : boFactory;
    }

    @SuppressWarnings("unchecked")
    public <T extends SuperBO> T getBO(BOTypes boType) {
        return switch (boType) {
            case Student -> (T) new StudentBOImpl();
            case Courses -> (T) new CourseBOImpl();
            case Instructor -> (T) new InstructorBOImpl();
            case Lessons -> (T) new LessonBOImpl();
            case Enroll -> (T) new EnrollBOImpl();
//            case Payment ->(T) new PaymentBOImpl();
            case User -> (T) new UserBOImpl();
        };
    }
}
