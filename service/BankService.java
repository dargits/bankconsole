package service;


import contains.AppContains;
import entity.User;

public interface BankService {
    boolean tranferMoney(User user, String toCodeBank, double money);

    boolean unlockAccount(String account);

    void saveSystemLog(String log);

    void saveTranferHistory(String tranferDetail);

    void viewTranferHistory(User user);
    
    boolean depositMoney(User user, double amount);

    boolean withDraw(User user, double money);
}
