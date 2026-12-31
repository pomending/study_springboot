package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.example.demo.dao.DeptDAO;

import lombok.RequiredArgsConstructor;


@Controller
//컨트롤러에 final로 지정된 객체를 자동으로 메모리 할당
@RequiredArgsConstructor
public class DeptController {

    private final DeptDAO deptDAO;

    @GetMapping( value={"/", "/list"} )
    public String getDeptList(Model model){
        model.addAttribute("deptList", deptDAO.selectAll());
        return "dept_list";
    }

    @GetMapping("/add")
    public String getAddDept() {
        return "dept_add";
    }
    
    
}
