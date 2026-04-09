package com.yjxxt.mapper;

import com.yjxxt.pro260407.pojo.Emp;

import java.util.List;
import java.util.Map;

/**
 * @author harry
 * @data 2026/4/8
 * @description
 */
public interface EmpMapper {
    Emp findById(Integer empno);
    List<Emp> findAll();
    int insert(Emp emp);
    int update(Emp emp);
    int delete(Integer empno);
    List<Emp> findByCondition(Map<String, Object> params);
    // 动态更新
    int dynamicUpdate(Emp emp);
    // 批量插⼊
    int batchInsert(List<Emp> list);
    // IN查询
    List<Emp> findByDeptnos(List<Integer> deptnos);
}
