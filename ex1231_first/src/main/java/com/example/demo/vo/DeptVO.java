package com.example.demo.vo;

import org.apache.ibatis.type.Alias;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data //setter & getter를 자동으로 생성
@AllArgsConstructor //모든 인자를 받는 생성자
@NoArgsConstructor //인자가 없는 기본 생성자
@Alias("dept")
public class DeptVO {
    private int deptno;
    private String dname;
    private String loc;
}
