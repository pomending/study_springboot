package com.example.demo.dao;

import java.util.List;

import com.example.demo.vo.DeptVO;

public interface DeptDAO {
    
    List<DeptVO> selectAll();
    DeptVO selectOne(int deptno);

    int insertDept(DeptVO vo);
    int deleteDept(int deptno);
    int updateDept(DeptVO vo);

}
