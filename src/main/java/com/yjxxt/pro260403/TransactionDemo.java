package com.yjxxt.pro260403;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

/**
 * @author harry
 * @data 2026/4/8
 * @description
 */
public class TransactionDemo {
    public static void transfer(int fromId, int toId, double amount) {
        Connection conn = null;
        PreparedStatement ps1 = null;
        PreparedStatement ps2 = null;
        try {
            conn = JDBCUtils.getConnection();
            // 关闭⾃动提交，开启事务
            conn.setAutoCommit(false);
            // 扣钱
            String sql1 = "UPDATE account SET balance = balance - ? WHERE id = ?";
            ps1 = conn.prepareStatement(sql1);
            ps1.setDouble(1, amount);
            ps1.setInt(2, fromId);
            ps1.executeUpdate();
            // 模拟异常
            // int i = 1 / 0;
            // 加钱
            String sql2 = "UPDATE account SET balance = balance + ? WHERE id = ?";
            ps2 = conn.prepareStatement(sql2);
            ps2.setDouble(1, amount);
            ps2.setInt(2, toId);
            ps2.executeUpdate();
            // 提交事务
            conn.commit();
            System.out.println("转账成功");
        } catch (Exception e) {
            // 回滚事务
            try {
                if (conn != null) {
                    conn.rollback();
                    System.out.println("转账失败，事务回滚");
                }
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
            e.printStackTrace();
        } finally {
            // 恢复⾃动提交
            try {
                if (conn != null) {
                    conn.setAutoCommit(true);
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
            JDBCUtils.close(ps1, null);
            JDBCUtils.close(ps2, conn);
        }
    }
    public static void main(String[] args) {
        transfer(1, 2, 100);
    }
}
