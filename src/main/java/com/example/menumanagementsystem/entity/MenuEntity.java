package com.example.menumanagementsystem.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;


// Entity는 DB 구조 명시해주는 놈임

@Entity
@AllArgsConstructor
// @Getter, @Setter, @RequiredArgsConstructor, @ToString, @EqualsAndHashCode을 한꺼번에 설정
@Data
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
