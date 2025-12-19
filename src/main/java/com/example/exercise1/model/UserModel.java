package com.example.exercise1.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity //create database schema in mysql
@NoArgsConstructor
@AllArgsConstructor
@Data
public class UserModel {
    @Id //create primary key
    private int id;
    private String name;
}
