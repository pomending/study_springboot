package com.example.demo.dao;

import java.util.List;

import com.example.demo.vo.DeptVO;

public interface DeptDAO {
    //부서목록 조회
    List<DeptVO> selectAll();
}
