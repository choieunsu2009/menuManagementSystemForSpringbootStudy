package com.example.menumanagementsystem.controler;

import com.example.menumanagementsystem.dto.MenuForm;
import com.example.menumanagementsystem.entity.MenuEntity;
import com.example.menumanagementsystem.repository.MenuRepo;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Slf4j
@Controller
public class MainControler {
    @Autowired
    MenuRepo menuRepo;

    // split GET
    // entry point
    @GetMapping("/")
    public String test(){
        return "main";
    }

    // CRUD 중 Read
    // DB에 저장된 모든 메뉴 화면에 표시
    @GetMapping("/list")
    public String menuList(Model model){
        Iterable<MenuEntity> menuEntities = menuRepo.findAll();
        model.addAttribute("menuList", menuEntities);
        return "list";
    }

    // 파라미터로 딸려온 id 로 DB에서 찾아 화면에 표시
    @GetMapping("/menu/{id}")
    public String menuDESC(@PathVariable Long id, Model model){
        // DB 에서 id(PK)로 데이터 찾아오기 => menu 변수에 MenuEntity 자료형으로
        MenuEntity menu = menuRepo.findById(id).orElse(null);
        model.addAttribute("menu", menu);
        return "menuDesc";
    }

    // CRUD 중 Update
    // 파라미터로 딸려온 id 로 DB에서 찾아 화면에 표시
    @GetMapping("/menu/edit/{id}")
    public String editDisplay(@PathVariable Long id, Model model){
        // menuDESC 코드에서 탐색하는 과정과 동일
        MenuEntity menu = menuRepo.findById(id).orElse(null);
        model.addAttribute("menu", menu);
        return "editForm";
    }


    // CRUD 중 Create
    // 접속 시 메뉴 추가 화면으로 이동
    @GetMapping("/add")
    public String menuAddForm(){
        return "addForm";
    }


    // split POST

    // CRUD 중 Create
    // /add 에서 보낸 요청 처리
    @PostMapping("/api/addmenu")
    public String addMenuApi(MenuForm form){
        MenuEntity menu = form.toEntity();
        MenuEntity saved = menuRepo.save(menu);
        log.info("새로운 메뉴 등록됨 : " + saved.toString());
        return "redirect:/menu/" + saved.getId();
    }

    // CRUD 중 Update
    @PostMapping("/api/edit")
    public String editMenuApi(MenuForm form){
        MenuEntity menuEntity = form.toEntity();
        MenuEntity target = menuRepo.findById(menuEntity.getId()).orElse(null);
        if (target != null) {
            menuRepo.save(menuEntity);
            log.warn("메뉴 수정됨 : " + menuEntity.toString());
        }

        return "redirect:/menu/" + menuEntity.getId();
    }

    // CRUD 중 Delete
    @PostMapping("/api/delete/{id}")
    public String deleteMenuApi(@PathVariable Long id){
        MenuEntity target = menuRepo.findById(id).orElse(null);
        if (target != null) {
            log.warn("메뉴 삭제됨 : " + target.toString());
            menuRepo.delete(target);
        }
        return "redirect:/list";
    }
}
