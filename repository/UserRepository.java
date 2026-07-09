package repository;

import contains.AppContains;
import entity.User;
import util.Helper;

import java.util.List;

public class UserRepository {
    final String filePath = AppContains.SYS_PATH_USER;

    public void createAccount(User user){
        Helper.writeFile(filePath, user.mapUserToFile(),true);
    }

    public User getUserByAccount(String account) {
        List<String> users = Helper.readFileToList(filePath);
        if (users == null) {
            return null;
        }

        for (String row : users) {
            String[] data = row.split("\\|");
            if (data.length >= 7) {
                String userAccount = data[1].trim();
                
                if (userAccount.equals(account)) {
                    String userName = data[0].trim();
                    String password = data[2].trim();
                    double balance = Double.parseDouble(data[3].trim());
                    String bankCode = data[4].trim();
                    boolean isLocked = Boolean.parseBoolean(data[5].trim());
                    String role = data[6].trim();
                    
                    User user = new User(userName, userAccount, password);
                    user.setBalance(balance);
                    user.setBankCode(bankCode);
                    user.setLocked(isLocked);
                    user.setRole(role);
                    
                    return user;
                }
            }
        }
        
        return null;
    }

    public User getUserByBankCode(String bankCode) {
        List<String> users = Helper.readFileToList(filePath);
        if (users == null) {
            return null;
        }

        for (String row : users) {
            String[] data = row.split("\\|");
            if (data.length >= 7) {
                String userBankCode = data[4].trim();
                
                if (userBankCode.equals(bankCode)) {
                    String userName = data[0].trim();
                    String account = data[1].trim();
                    String password = data[2].trim();
                    double balance = Double.parseDouble(data[3].trim());
                    boolean isLocked = Boolean.parseBoolean(data[5].trim());
                    String role = data[6].trim();
                    
                    User user = new User(userName, account, password);
                    user.setBalance(balance);
                    user.setBankCode(userBankCode);
                    user.setLocked(isLocked);
                    user.setRole(role);
                    
                    return user;
                }
            }
        }
        
        return null;
    }

    public void updateUser(User user) {
        List<String> users = Helper.readFileToList(filePath);
        if (users == null) {
            return;
        }

        boolean found = false;
        for (int i = 0; i < users.size(); i++) {
            String row = users.get(i);
            String[] data = row.split("\\|");
            if (data.length >= 2 && data[1].trim().equals(user.getAccount())) {
                users.set(i, user.mapUserToFile());
                found = true;
                break;
            }
        }

        if (!found) {
            return; // khong tim thay user, khong ghi lai file
        }

        // Ghi toan bo noi dung 1 lan, tranh sinh dong trong thua
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < users.size(); i++) {
            String line = users.get(i);
            if (line == null || line.trim().isEmpty()) {
                continue; // bo luon dong trong neu co san trong data cu
            }
            sb.append(line);
            if (i < users.size() - 1) {
                sb.append(System.lineSeparator());
            }
        }

        Helper.writeFile(filePath, sb.toString(), false); // overwrite 1 lan duy nhat
    }

    public boolean isAccountExists(String account) {
        List<String> users = Helper.readFileToList(filePath);
        if (users == null) {
            return false;
        }

        for (String row : users) {
            String[] data = row.split("\\|");
            if (data.length > 1) {
                String userAccount = data[1].trim();
                if (userAccount.equals(account)) {
                    return true;
                }
            }
        }
        return false;
    }

    public User login(String account, String password) {
        List<String> users = Helper.readFileToList(filePath);
        if (users == null) {
            return null;
        }

        for (String row : users) {
            String[] data = row.split("\\|");
            if (data.length >= 7) {
                String userAccount = data[1].trim();
                String userPassword = data[2].trim();
                
                if (userAccount.equals(account) && userPassword.equals(password)) {
                    String userName = data[0].trim();
                    double balance = Double.parseDouble(data[3].trim());
                    String bankCode = data[4].trim();
                    boolean isLocked = Boolean.parseBoolean(data[5].trim());
                    String role = data[6].trim();
                    
                    if (isLocked) {
                        return null; // tai khoan bi khoa
                    }
                    
                    User user = new User(userName, userAccount, userPassword);
                    user.setBalance(balance);
                    user.setBankCode(bankCode);
                    user.setLocked(isLocked);
                    user.setRole(role);
                    
                    return user;
                }
            }
        }
        
        return null;
    }
}
