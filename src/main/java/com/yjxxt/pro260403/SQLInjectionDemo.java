package com.yjxxt.pro260403;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

/**
 * @author harry
 * @data 2026/4/3
 * @description
 */
public class SQLInjectionDemo {
    public static boolean unsafeLogin(String username, String password){
        String sql = "SELECT * FROM user WHERE username = '" + username + "' AND password = '" + password + "'";
        System.out.println("执行的sql：" + sql);
        try (Connection conn = JDBCUtils.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)){
            return rs.next();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
    public static boolean safeLogin(String username, String password){
        String sql = "SELECT * FROM user WHERE username = ? AND password = ?";
        try(Connection conn = JDBCUtils.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)){
            ps.setString(1, username);
            ps.setString(2, password);
            try(ResultSet rs = ps.executeQuery()){
                return rs.next();
            }
        }catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public static void main(String[] args) {
        String username = "admin";
        String password = "' OR '1'='1";
        System.out.println("===不安全登录===");
        boolean result1 = unsafeLogin(username, password);
        System.out.println("登录结果：" + result1);

        System.out.println("===安全登录===");
        boolean result2 = safeLogin(username, password);
        System.out.println("登录结果：" + result2);
    }
}
