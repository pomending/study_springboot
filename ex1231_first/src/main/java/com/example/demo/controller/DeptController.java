package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.demo.dao.DeptDAO;
import com.example.demo.vo.DeptVO;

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

    //부서등록 폼으로 이동
    @GetMapping("/add")
    public String getAddDept() {
        return "dept_add";
    }

    @PostMapping("/add")
    public String postAddDept( DeptVO vo ){
        deptDAO.insertDept(vo);
        return "redirect:list";
    }

    @GetMapping("/delete")
    public String getDeleteDept( int deptno ){
        deptDAO.deleteDept(deptno);
        return "redirect:list";
    }

    @GetMapping("/update")
    public String getUpdateDept( Model model, int deptno ){
        model.addAttribute("vo", deptDAO.selectOne(deptno));
        return "dept_update";
    }

    @PostMapping("/update")
    public String postUpdateDept( DeptVO vo ){
        deptDAO.updateDept(vo);
        return "redirect:list";
    }

}
