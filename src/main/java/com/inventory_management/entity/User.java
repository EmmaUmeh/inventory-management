package com.inventory_management.entity;

import jakarta.persistence.*;

@Entity
@Table(name= "users")
public class User extends Base {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long userId;
    private String firstname;
    private String lastname;
    private String emailAddress;
    private String password;
    private String status;
//    @Column(nullable = false, updatable = false)

}
