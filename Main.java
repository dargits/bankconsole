import entity.User;
import service.UserService;
import service.BankService;
import service.impl.IUserService;
import service.impl.IBankService;
import util.Helper;

import java.util.Scanner;

public class Main {
    static Scanner scanner = new Scanner(System.in);
    static UserService userService = new IUserService();
    static BankService bankService = new IBankService();
    static User currentUser = null;
    
    public static void main(String[] args) {
        System.out.println("  CHAO MUNG DEN VOI BANK CONSOLE  ");
        System.out.println();

        initMenu();
    }

    public static void initMenu() {
        int choice = 1;
        while(choice != 0){
            if (currentUser == null) {
                // Menu cho nguoi chua dang nhap
                System.out.println("=====================================");
                System.out.println("       VUI LONG CHON CHUC NANG       ");
                System.out.println("=====================================");
                System.out.println(" [1] Dang nhap");
                System.out.println(" [2] Dang ky tai khoan");
                System.out.println(" [0] Thoat he thong");
                System.out.println("=====================================");
                System.out.print("Nhap lua chon cua ban: ");

                choice = scanner.nextInt();
                scanner.nextLine();
                switch (choice){
                    case 1:
                        loginMenu();
                        break;
                    case 2:
                        createAcccountMenu();
                        break;
                    case 0:
                        System.out.println("Cam on ban da su dung dich vu!");
                        break;
                    default:
                        System.out.println("Lua chon khong hop le!");
                }
            } else {
                // Menu cho nguoi da dang nhap
                System.out.println("=====================================");
                System.out.println("    XIN CHAO " + currentUser.getUserName().toUpperCase());
                System.out.println("=====================================");
                System.out.println(" [1] Xem so du");
                System.out.println(" [2] Nap tien");
                System.out.println(" [3] Rut tien");
                System.out.println(" [4] Chuyen tien");
                System.out.println(" [5] Xem lich su giao dich");
                System.out.println(" [6] Dang xuat");
                System.out.println(" [0] Thoat he thong");
                System.out.println("=====================================");
                System.out.print("Nhap lua chon cua ban: ");

                choice = scanner.nextInt();
                scanner.nextLine();
                switch (choice){
                    case 1:
                        checkBalanceMenu();
                        break;
                    case 2:
                        depositMoneyMenu();
                        break;
                    case 3:
                        withDraw();
                        break;
                    case 4:
                       transferMoneyMenu();
                        break;
                    case 5:
                        viewTranferHistory();
                        break;
                    case 6:
                        logout();
                        break;
                    case 0:
                        System.out.println("Cam on ban da su dung dich vu!");
                        break;
                    default:
                        System.out.println("Lua chon khong hop le!");
                }
            }
        }
    }

    public static void createAcccountMenu(){
        boolean run = true;

        while (run) {
            System.out.println("Ten hien thi: ");
            String userName = scanner.nextLine();
            System.out.println("Tai khoan [Tai khoan dung de dang nhap]: ");
            String account = scanner.nextLine();
            System.out.println("Mat khau: ");
            String password = scanner.nextLine();
            User user = new User(userName.trim(), account.trim(), password.trim());

            run = !userService.createAccount(user);
        }
    }

    public static void loginMenu() {
        if (currentUser != null) {
            System.out.println("Ban da dang nhap roi! Tai khoan: " + currentUser.getAccount());
            return;
        }

        System.out.print("Tai khoan: ");
        String account = scanner.nextLine().trim();
        System.out.print("Mat khau: ");
        String password = scanner.nextLine().trim();

        currentUser = userService.login(account, password);
        if (currentUser != null) {
            System.out.println("Dang nhap thanh cong! Chao mung " + currentUser.getUserName());
        } else {
            System.out.println("Tai khoan hoac mat khau khong dung!");
        }
    }

    public static void viewTranferHistory(){
        bankService.viewTranferHistory(userService.getUserByAccount(currentUser.getAccount()));
    }

    public static void checkBalanceMenu() {
        if (currentUser == null) {
            System.out.println("Vui long dang nhap truoc!");
            return;
        }

        // Cap nhat thong tin user moi nhat tu file
        currentUser = userService.getUserByAccount(currentUser.getAccount());
        if (currentUser != null) {
            System.out.println("=====================================");
            System.out.println("        THONG TIN TAI KHOAN         ");
            System.out.println("=====================================");
            System.out.println("Ten hien thi: " + currentUser.getUserName());
            System.out.println("Tai khoan: " + currentUser.getAccount());
            System.out.println("Ma ngan hang: " + currentUser.getBankCode());
            System.out.println("So du hien tai: " + String.format("%.0f", currentUser.getBalance()) + " VND");
            System.out.println("=====================================");
        }
    }

    public static void depositMoneyMenu() {
        if (currentUser == null) {
            System.out.println("Vui long dang nhap truoc!");
            return;
        }

        // Cap nhat thong tin user moi nhat
        currentUser = userService.getUserByAccount(currentUser.getAccount());
        
        System.out.println("=====================================");
        System.out.println("            NAP TIEN                ");
        System.out.println("=====================================");
        System.out.println("So du hien tai: " + String.format("%.0f", currentUser.getBalance()) + " VND");
        System.out.print("Nhap so tien can nap: ");
        double amount = scanner.nextDouble();
        scanner.nextLine();

        if (bankService.depositMoney(currentUser, amount)) {
            // Cap nhat lai thong tin user sau khi nap tien
            currentUser = userService.getUserByAccount(currentUser.getAccount());
        }
    }

    public static void withDraw() {
        if (currentUser == null) {
            System.out.println("Vui long dang nhap truoc!");
            return;
        }

        // Cap nhat thong tin user moi nhat
        currentUser = userService.getUserByAccount(currentUser.getAccount());

        System.out.println("=====================================");
        System.out.println("            RUT TIEN                 ");
        System.out.println("=====================================");
        System.out.println("So du hien tai: " + String.format("%.0f", currentUser.getBalance()) + " VND");
        System.out.print("Nhap so tien can rut: ");
        double amount = scanner.nextDouble();
        scanner.nextLine();

        if (bankService.withDraw(currentUser, amount)) {
            // Cap nhat lai thong tin user sau khi rut tien
            currentUser = userService.getUserByAccount(currentUser.getAccount());
        }
    }

    public static void transferMoneyMenu() {
        if (currentUser == null) {
            System.out.println("Vui long dang nhap truoc!");
            return;
        }

        // Cap nhat thong tin user moi nhat
        currentUser = userService.getUserByAccount(currentUser.getAccount());
        
        System.out.println("=====================================");
        System.out.println("            CHUYEN TIEN             ");
        System.out.println("=====================================");
        System.out.println("So du hien tai: " + String.format("%.0f", currentUser.getBalance()) + " VND");
        System.out.print("Nhap ma ngan hang nguoi nhan: ");
        String toBankCode = scanner.nextLine().trim();
        System.out.print("Nhap so tien can chuyen: ");
        double amount = scanner.nextDouble();
        scanner.nextLine();

        if (bankService.tranferMoney(currentUser, toBankCode, amount)) {
            // Cap nhat lai thong tin user sau khi chuyen tien
            currentUser = userService.getUserByAccount(currentUser.getAccount());
            System.out.println("Chuyen tien thanh cong!");
            System.out.println("So du moi: " + String.format("%.0f", currentUser.getBalance()) + " VND");
        }
    }

    public static void logout() {
        if (currentUser != null) {
            System.out.println("Dang xuat thanh cong! Tam biet " + currentUser.getUserName());
            currentUser = null;
        }
    }
}