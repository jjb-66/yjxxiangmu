package com.yjxxt.pro260319;

/**
 * @author harry
 * @data 2026/3/19
 * @description
 */
public class BankAccount {
    // 私有属性：封装
    private String accountNo;
    private String password;
    private double balance;
//protectd：给子类使用的
    protected String bankName;
//public 对外提供服务的
    public BankAccount(String accountNo, String password, double balance)
    {
        this.accountNo = accountNo;
        this.password = password;
        this.balance = balance;
        this.bankName = "中国银行";
    }
    // 公共⽅法：对外接口
    public double getBalance(String password) {
        if (checkPassword(password)) {
            return balance;
        }
        return -1;
    }
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            log("存款：" + amount);
        }
    }
    public boolean withdraw(String password, double amount) {
        if (!checkPassword(password)) {
            log("取款失败：密码错误");
            return false;
        }
        if (amount > balance) {
            log("取款失败：余额不足");
            return false;
        }
        balance -= amount;
        log("取款：" + amount);
        return true;
    }
    private boolean checkPassword(String pwd) {
        return this.password.equals(pwd);
    }
    private void log(String msg) {
        System.out.println("[" + accountNo + "] " + msg);
    }
    protected void changeBank(String newBank) {
        this.bankName = newBank;
        log("银行更名为：" + newBank);
    }
}