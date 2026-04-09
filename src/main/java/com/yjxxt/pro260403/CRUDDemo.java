package com.yjxxt.pro260403;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * @author harry
 * @data 2026/4/3
 * @description
 */
public class CRUDDemo {
    public void addEmp(Emp emp) {
        String sql = "INSERT INTO emp (empno, ename, job, sal) VALUES (?, ?, ?, ?)";
        Connection conn = null;
        PreparedStatement ps = null;
        try {
            conn = JDBCUtils.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setInt(1, emp.getEmpno());
            ps.setString(2, emp.getEname());
            ps.setString(3, emp.getJob());
            ps.setDouble(4, emp.getSal());
            int rows = ps.executeUpdate();
            System.out.println("插入了" + rows + "条记录");
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            JDBCUtils.close(ps, conn);
        }
    }
    // 删除
    public void deleteEmp(int empno) {
        String sql = "DELETE FROM emp WHERE empno = ?";
        try (Connection conn = JDBCUtils.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, empno);
            int rows = ps.executeUpdate();
            System.out.println("删除了" + rows + "条记录");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void updateEmp(Emp emp) {
        String sql = "UPDATE emp SET ename = ?, job = ?, sal = ? WHERE empno = ?";
        try (Connection conn = JDBCUtils.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, emp.getEname());
            ps.setString(2, emp.getJob());
            ps.setDouble(3, emp.getSal());
            ps.setInt(4, emp.getEmpno());
            int rows = ps.executeUpdate();
            System.out.println("修改了" + rows + "条记录");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public Emp getEmpById(int empno) {
        String sql = "SELECT empno, ename, job, sal FROM emp WHERE empno = ?";
        try (Connection conn = JDBCUtils.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, empno);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Emp emp = new Emp();
                    emp.setEmpno(rs.getInt("empno"));
                    emp.setEname(rs.getString("ename"));
                    emp.setJob(rs.getString("job"));
                    emp.setSal(rs.getDouble("sal"));
                    return emp;
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
    public List<Emp> getAllEmps() {
        List<Emp> list = new ArrayList<>();
        String sql = "SELECT * FROM emp";
        try(Connection conn = JDBCUtils.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()){
            while (rs.next()){
                Emp emp = new Emp();
                emp.setEmpno(rs.getInt("empno"));
                emp.setEname(rs.getString("ename"));
                emp.setJob(rs.getString("job"));
                emp.setSal(rs.getDouble("sal"));
                list.add(emp);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
    public List<Emp> getEmpsByPage(int pageNum, int pageSize){
        List<Emp> list = new ArrayList<>();
        String sql = "SELECT * FROM emp LIMIT ?, ?";
        try (Connection conn = JDBCUtils.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)){
            ps.setInt(1, (pageNum - 1) * pageSize);
            ps.setInt(2, pageSize);
            try (ResultSet rs = ps.executeQuery()){
                while (rs.next()){
                    Emp emp = new Emp();
                    emp.setEmpno(rs.getInt("empno"));
                    emp.setEname(rs.getString("ename"));
                    emp.setJob(rs.getString("job"));
                    emp.setSal(rs.getDouble("sal"));
                    list.add(emp);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
}
