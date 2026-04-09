package com.yjxxt.pro260407;

import com.yjxxt.mapper.EmpMapper;
import com.yjxxt.pro260407.pojo.Emp;
import org.apache.ibatis.io.Resources;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import org.apache.ibatis.session.SqlSessionFactoryBuilder;
import org.junit.Before;
import org.junit.Test;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @author harry
 * @data 2026/4/8
 * @description
 */
                     public class EmpMapperTest {
    private SqlSessionFactory sqlSessionFactory;
    @Before
    public void setUp() throws Exception {
        // 1. 读取配置⽂件
        InputStream inputStream = Resources.getResourceAsStream("mybatis-config.xml");
                // 2. 创建SqlSessionFactory
                sqlSessionFactory = new SqlSessionFactoryBuilder().build(inputStream);
    }
    @Test
    public void testFindById() {
        try (SqlSession session = sqlSessionFactory.openSession()) {
            // 3. 获取Mapper
            EmpMapper mapper = session.getMapper(EmpMapper.class);
            // 4. 执⾏查询
            Emp emp = mapper.findById(7369);
            System.out.println(emp);
        }
    }
    @Test
    public void testFindAll() {
        try (SqlSession session = sqlSessionFactory.openSession()) {
            EmpMapper mapper = session.getMapper(EmpMapper.class);
            List<Emp> list = mapper.findAll();
            list.forEach(System.out::println);
        }}
    @Test
    public void testInsert() {
        SqlSession session = sqlSessionFactory.openSession();
        try {
            EmpMapper mapper = session.getMapper(EmpMapper.class);
            Emp emp = new Emp(7777, "刘备", "MANAGER", 5000.0, 10);
            int rows = mapper.insert(emp);
            session.commit(); // 增删改需要提交事务
            System.out.println("插⼊了" + rows + "条记录");
        } catch (Exception e) {
            session.rollback();
            e.printStackTrace();
        } finally {
            session.close();
        }
    }
    @Test
    public void testDynamicQuery() {
        try (SqlSession session = sqlSessionFactory.openSession()) {
            EmpMapper mapper = session.getMapper(EmpMapper.class);
            Map<String, Object> params = new HashMap<>();
            params.put("job", "MANAGER");
            params.put("minSal", 2000.0);
            params.put("deptno", 10);
            List<Emp> list = mapper.findByCondition(params);
            list.forEach(System.out::println);
        }
    }
    @Test
    public void testBatchInsert() {
        SqlSession session = sqlSessionFactory.openSession();
        try {
            EmpMapper mapper = session.getMapper(EmpMapper.class);
            List<Emp> list = new ArrayList<>();
            list.add(new Emp(7777, "刘备", "MANAGER", 5000.0, 10));
            list.add(new Emp(7778, "关⽻", "SALESMAN", 4000.0, 20));
            list.add(new Emp(7779, "张⻜", "CLERK", 3000.0, 30));
            int rows = mapper.batchInsert(list);
            session.commit();
            System.out.println("批量插⼊了" + rows + "条记录");
        } catch (Exception e) {
            session.rollback();
            e.printStackTrace();
        } finally {
            session.close();
        }
    }
}
