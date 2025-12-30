package com.example.menumanagementsystem.repository;

import com.example.menumanagementsystem.entity.MenuEntity;
import org.jspecify.annotations.NullMarked;
import org.springframework.data.repository.CrudRepository;

import java.util.ArrayList;


// DB 담당
// TODO: MySQL 연결 해보기

public interface MenuRepo extends CrudRepository<MenuEntity, Long> {
    @Override
    @NullMarked
    ArrayList<MenuEntity> findAll();
}
