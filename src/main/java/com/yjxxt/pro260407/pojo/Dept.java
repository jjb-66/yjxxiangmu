package com.yjxxt.pro260407.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * @author harry
 * @data 2026/4/8
 * @description
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Dept {
    private Integer deptno;
    private String dname;
    private String loc;
    // ⼀个部⻔对应多个员⼯（⼀对多）
    private List<Emp> emps;

}
