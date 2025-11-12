//package lk.ijse.driving_school_orm.entity;
//
//import jakarta.persistence.*;
//import lombok.AllArgsConstructor;
//import lombok.Data;
//import lombok.NoArgsConstructor;
//
//import java.math.BigDecimal;
//import java.time.LocalDate;
//import java.time.LocalDateTime;
//
//@NoArgsConstructor
//@AllArgsConstructor
//@Data
//@Entity
//@Table(name = "payments")
//public class Payment {
//
//    @Id
//    private String payment_id;
//
//    @ManyToOne
//    @JoinColumn(name = "student_id")
//    private Student student;
//
//    @Column(nullable = false)
//    private double fee;
//
//    @Column(name = "payment_date")
//    private LocalDate paymentDate;
//
//    @Column(nullable = false)
//    private String paymentMethod;
//
//    @Column(nullable = false)
//    private String paymentStatus;
//
//}
