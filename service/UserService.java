package service;

import entity.Banker;
import entity.User;

public interface UserService {
    boolean createAccount(User user);
    void createBankerAccount(Banker banker);
    void changePassword(String newPassword);
    boolean validNewAccount(User user);
    User login(String account, String password);
    User getUserByAccount(String account);
}
