package entity;

import util.Helper;

/*
 * User class
 */
public class User {
    private String userName;
    private String account;
    private String password;
    private double balance;
    private String bankCode;
    private boolean isLocked = false;
    private String role = "USER";


    public User(String userName, String account, String password) {
        this.userName = userName.trim();
        this.account = account.trim();
        this.password = password.trim();
        this.role = "USER";
        this.balance = 0;
        this.isLocked = false;
        this.bankCode = Helper.generateBankCode();
    }

    public String mapUserToFile(){
        return userName + '|' + account + '|' + password + '|' + balance +
                '|' + bankCode + '|' + isLocked + '|' + role;
    }

    public boolean isLocked() {
        return isLocked;
    }

    public void setLocked(boolean locked) {
        isLocked = locked;
    }

    public String getBankCode() {
        return bankCode;
    }

    public void setBankCode(String bankCode) {
        this.bankCode = bankCode;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getAccount() {
        return account;
    }

    public void setAccount(String account) {
        this.account = account;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }
}
