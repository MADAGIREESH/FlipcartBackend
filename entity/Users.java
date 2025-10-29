//package com.springboot.entity;
//
//import java.sql.Timestamp;
//import jakarta.persistence.*;
//import lombok.AllArgsConstructor;
//import lombok.Data;
//import lombok.NoArgsConstructor;
//
//@Entity
//@Table(name = "users")
//@Data
//@NoArgsConstructor
//@AllArgsConstructor
//public class Users {
//
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    @Column(name = "userid")
//    private int userid;
//
//    @Column(name = "userName", nullable = false, length = 100)
//    private String userName;
//
//    @Column(name = "password", nullable = false, length = 255)
//    private String password;
//
//    @Column(name = "email", nullable = false, unique = true, length = 150)
//    private String email;
//
//    @Column(name = "mobile", length = 15)
//    private String mobile;
//
//    @Column(name = "role", length = 50)
//    private String role = "USER";
//
//    @Column(name = "created_at")
//    private Timestamp createdAt = new Timestamp(System.currentTimeMillis());
//}
//
//
//
//
//





package com.springboot.entity;

import java.sql.Timestamp;

import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "users")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Users {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "userid")
    private int userid;
    
    @Column(name = "username")
    private String username;
    
    @Column(name = "password")
    private String password;
    
    @Column(name = "email")
    private String email;
    
    @Column(name = "mobile")
    private String mobile;
    
    @Column(name = "role")
    private String role = "USER";
    @CreationTimestamp
    @Column(name = "createdat")
    private Timestamp createdat= new Timestamp(System.currentTimeMillis());
}
