package com.example.menumanagementsystem.dto;

import com.example.menumanagementsystem.entity.MenuEntity;
import lombok.AllArgsConstructor;
import lombok.ToString;


// DTO는 계층간 데이터 운반 도와줌 => 숨기려고(어려운 말로 은닉화)

@AllArgsConstructor
@ToString
public class MenuForm {
    private Long id;
    private String  menuName;
    private Long price;

    public MenuEntity toEntity(){return new MenuEntity(id, menuName, price);}
}
