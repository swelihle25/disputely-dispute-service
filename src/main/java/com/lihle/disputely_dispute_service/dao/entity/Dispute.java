//package com.lihle.disputely_dispute_service.dao.entity;
//
//import jakarta.persistence.*;
//import lombok.Data;
//
//import java.time.LocalDateTime;
//
//@Data
//@Entity
//@Table(name = "disputes")
//public class Dispute {
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Long id;
//
//    private String transactionReference;
//    private String accountNumber;
//    private String reason;
//    private String status; // PENDING, APPROVED, REJECTED
//    private LocalDateTime disputedAt;
//
//    public Dispute() {}
//
//    public Dispute(String transactionReference, String accountNumber, String reason, String status) {
//        this.transactionReference = transactionReference;
//        this.accountNumber = accountNumber;
//        this.reason = reason;
//        this.status = status;
//        this.disputedAt = LocalDateTime.now();
//    }
//}
