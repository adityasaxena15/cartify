package com.sample.cartify.entity;



// for authntication we need place to store username password role etccc

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
public class UserEntity {
@Id
    @GeneratedValue
    private Long id;

    private String username;
    private String password;
    private String role;
    }

