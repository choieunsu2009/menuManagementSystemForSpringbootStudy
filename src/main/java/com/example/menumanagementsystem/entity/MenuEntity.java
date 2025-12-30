package com.example.menumanagementsystem.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.ToString;


// Entity는 DB 구조 명시해주는 놈임

@Entity
@AllArgsConstructor
@ToString
@Getter
public class MenuEntity {
    @Id
    @GeneratedValue
    private Long id;

    @Column
    private String  menuName;

    @Column
    private Long price;

    public MenuEntity(){}
}
