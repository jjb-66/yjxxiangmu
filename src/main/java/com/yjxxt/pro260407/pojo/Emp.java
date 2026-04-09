package com.yjxxt.pro260407.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author harry
 * @data 2026/4/8
 * @description
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Emp {
    private Integer empno;
    private String ename;
    private String job;
    private Double sal;
    private Integer deptno;
    private Dept dept;
}
