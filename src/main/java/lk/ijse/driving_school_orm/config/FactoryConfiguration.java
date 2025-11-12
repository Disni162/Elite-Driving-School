package lk.ijse.driving_school_orm.config;

import lk.ijse.driving_school_orm.entity.*;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
//import lk.ijse.driving_school_orm.entity;
//import lk.ijse.supermarketfx.entity.Order;
//import lk.ijse.supermarketfx.entity.OrderDetail;

public class FactoryConfiguration {
    private static FactoryConfiguration factoryConfiguration;
    private SessionFactory sessionFactory;

    private FactoryConfiguration() {
        Configuration configuration = new Configuration();
        configuration.configure();

        configuration.addAnnotatedClass(User.class);
        configuration.addAnnotatedClass(Student.class);
        configuration.addAnnotatedClass(Enroll.class);
        configuration.addAnnotatedClass(Instructor.class);
        configuration.addAnnotatedClass(Lesson.class);
//        configuration.addAnnotatedClass(Payment.class);
        configuration.addAnnotatedClass(Courses.class);


        sessionFactory = configuration.buildSessionFactory();

    }
    public static FactoryConfiguration getInstance() {

        return factoryConfiguration == null?
                factoryConfiguration = new FactoryConfiguration() :
                factoryConfiguration;

    }
    public Session getSession() {
        return sessionFactory.openSession();
    }
}
