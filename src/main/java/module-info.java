module lk.ijse.driving_school_orm {
    requires javafx.controls;
    requires javafx.fxml;
    requires static lombok;
    requires net.sf.jasperreports.core;
    requires java.mail;
    requires jakarta.persistence;
    requires org.hibernate.orm.core;
    requires java.naming;
    requires spring.security.crypto;

    opens lk.ijse.driving_school_orm.config to jakarta.persistence;
    opens lk.ijse.driving_school_orm.entity to org.hibernate.orm.core;

    opens lk.ijse.driving_school_orm.controller to javafx.fxml;
    opens lk.ijse.driving_school_orm.dto.tm;
    opens lk.ijse.driving_school_orm.dto;
    opens lk.ijse.driving_school_orm.bo;
    opens lk.ijse.driving_school_orm.dao;


    exports lk.ijse.driving_school_orm;
    opens lk.ijse.driving_school_orm;
}