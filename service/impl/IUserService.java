package service.impl;

import contains.AppContains;
import entity.Banker;
import entity.User;
import repository.UserRepository;
import service.BankService;
import service.UserService;
import util.Helper;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class IUserService implements UserService {
    UserRepository userRepository = new UserRepository();
    BankService bankService = new IBankService();

    @Override
    public boolean createAccount(User user) {
        if(validNewAccount(user)){
            userRepository.createAccount(user);
            System.out.println("[system]: Tao tai khoan thanh cong.");
            String timeStamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
            String logMessage = String.format("[%s] [SUCCESS] TAO TAI KHOAN THANH CONG - Account: %s", timeStamp, user.getAccount());
            bankService.saveSystemLog(logMessage);
            return true;
        }
        return false;
    }

    @Override
    public void createBankerAccount(Banker banker) {
        if(validNewAccount(banker)){
            userRepository.createAccount(banker);
            System.out.println("[system]: Tao tai khoan banker thanh cong.");
            String timeStamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
            String logMessage = String.format("[%s] [SUCCESS] TAO TAI KHOAN BANKER - Account: %s, EmployeeId: %s", 
                timeStamp, banker.getAccount(), banker.getEmployeeId());
            bankService.saveSystemLog(logMessage);
        }
    }

    @Override
    public void changePassword(String newPassword) {
        // Implementation for changing password - needs current user context
        System.out.println("Chuc nang doi mat khau chua duoc trien khai day du.");
    }

    @Override
    public User login(String account, String password) {
        User user = userRepository.login(account, password);
        String timeStamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        
        if (user != null) {
            String logMessage = String.format("[%s] [LOGIN] DANG NHAP THANH CONG - Account: %s", timeStamp, account);
            bankService.saveSystemLog(logMessage);
            return user;
        } else {
            User lockedUser = userRepository.getUserByAccount(account);
            if (lockedUser != null && lockedUser.isLocked()) {
                System.out.println("Tai khoan da bi khoa. Vui long lien he admin.");
            }
            String logMessage = String.format("[%s] [LOGIN_FAILED] DANG NHAP THAT BAI - Account: %s", timeStamp, account);
            bankService.saveSystemLog(logMessage);
            return null;
        }
    }

    @Override
    public User getUserByAccount(String account) {
        return userRepository.getUserByAccount(account);
    }

    public boolean validNewAccount(User user) {
        if(user.getPassword().length() < 6 || user.getPassword().isEmpty()){
            System.out.println("Mat khau khong duoc de trong va phai co it nhat 6 ki tu.");
            return false;
        }

        if(user.getAccount().length() < 6 || user.getAccount().isEmpty()){
            System.out.println("Tai khoan khong duoc de trong va phai co it nhat 6 ki tu.");
            return false;
        }

        if (user.getAccount().matches(".*\\d.*")) {
            System.out.println("Tai khoan khong duoc phep chua ky tu so.");
            return false;
        }

        if (userRepository.isAccountExists(user.getAccount())) {
            System.out.println("Tai khoan: " + user.getAccount() + " da duoc su dung, vui long thu lai.");
            return false;
        }
        
        return true;
    }
}
