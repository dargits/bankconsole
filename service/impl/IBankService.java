package service.impl;

import contains.AppContains;
import entity.User;
import repository.BankRepository;
import repository.UserRepository;
import service.BankService;
import util.Helper;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class IBankService implements BankService {
    BankRepository bankRepository = new BankRepository();
    UserRepository userRepository = new UserRepository();

    @Override
    public boolean tranferMoney(User user, String toCodeBank, double money) {
        if(user.getBankCode().equals(toCodeBank)){
            System.out.println("Tai khoan nhan tien khong duoc trung, vui long kiem tra lai.");
            return false;
        }
        if(money > user.getBalance()){
            System.out.println("Tai khoan cua ban khong du so du.");
            return false;
        }
        if(money < 10000){
            System.out.println("Han muc chuyen toi thieu la 10000 vnd.");
            return false;
        }

        // Tim nguoi nhan
        User receiver = userRepository.getUserByBankCode(toCodeBank);
        if(receiver == null) {
            System.out.println("Khong tim thay tai khoan nhan voi ma: " + toCodeBank);
            return false;
        }

        if(receiver.isLocked()) {
            System.out.println("Tai khoan nhan da bi khoa, khong the chuyen tien.");
            return false;
        }

        // Thuc hien chuyen tien
        user.setBalance(user.getBalance() - money);
        receiver.setBalance(receiver.getBalance() + money);

        // Cap nhat vao file
        userRepository.updateUser(user);
        userRepository.updateUser(receiver);

        // Ghi log chuyen tien
        String timeStamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        String transferDetail = String.format("[%s] CHUYEN TIEN - Tu: %s (%s) -> Den: %s (%s) - So tien: %.0f VND", 
            timeStamp, user.getAccount(), user.getBankCode(), receiver.getAccount(), receiver.getBankCode(), money);
        
        saveTranferHistory(transferDetail);
        saveSystemLog(transferDetail);

        return true;
    }

    @Override
    public boolean unlockAccount(String account) {
        return true;
    }

    @Override
    public void saveSystemLog(String log) {
        bankRepository.saveSystemLog(log);
    }

    @Override
    public void saveTranferHistory(String tranferDetail) {
        bankRepository.saveTranferHistory(tranferDetail);
    }

    @Override
    public void viewTranferHistory(User user) {
        List<String> tranfers = bankRepository.viewTranferHistory();
        List<String> userTranfers = new ArrayList<>();

        for(String tranfer : tranfers){
            if(tranfer.contains(user.getBankCode())){
                userTranfers.add(tranfer);
            }
        }
        if(userTranfers.isEmpty()){
            System.out.println("Tai khoan cua ban chua phat sinh giao dich.");
            return;
        }
        System.out.println("Lich su giao dich.");
        for(String tranfer : userTranfers){
            System.out.println(tranfer);
        }
    }

    @Override
    public boolean depositMoney(User user, double amount) {
        if(amount < 10000) {
            System.out.println("So tien nap toi thieu la 10,000 VND");
            return false;
        }
        
        if(amount > 50000000) {
            System.out.println("So tien nap toi da la 50,000,000 VND");
            return false;
        }
        
        // Cap nhat so du
        user.setBalance(user.getBalance() + amount);
        userRepository.updateUser(user);
        
        // Ghi log
        String timeStamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        String logMessage = String.format("[%s] [NAP TIEN] - Account: %s - So tien: %.0f VND - So du moi: %.0f VND", 
            timeStamp, user.getAccount(), amount, user.getBalance());
        saveSystemLog(logMessage);
        
        System.out.println("Nap tien thanh cong!");
        System.out.println("So du moi: " + String.format("%.0f", user.getBalance()) + " VND");
        
        return true;
    }

    @Override
    public boolean withDraw(User user, double money) {
        if(money < 100000) {
            System.out.println("So tien rut toi thieu la 100,000 VND");
            return false;
        }

        if(money > user.getBalance()) {
            System.out.println("So du cua ban khong du.");
            return false;
        }

        // Cap nhat so du
        user.setBalance(user.getBalance() - money);
        userRepository.updateUser(user);

        // Ghi log
        String timeStamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        String logMessage = String.format("[%s] [RUT TIEN] - Account: %s - So tien: %.0f VND - So du moi: %.0f VND",
                timeStamp, user.getAccount(), money, user.getBalance());
        saveSystemLog(logMessage);

        System.out.println("Rut tien thanh cong!");
        System.out.println("So du moi: " + String.format("%.0f", user.getBalance()) + " VND");

        return true;
    }
}
