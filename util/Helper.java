package util;

import java.io.*;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/*
 * Thu muc chua cac ham huu ich cho app
 */
public class Helper {

    // Ham sinh bankcode ngau nhien
    public static String generateBankCode(){
        StringBuilder bankCode = new StringBuilder();
        Random random = new Random();
        for(int i = 0 ; i < 7 ; i++){
            int piece = random.nextInt(0,10);
            bankCode.append(piece);
        }
        return bankCode.toString();
    }

    // Ham sinh ma nhan vien
    public static String generateEmployeeId(){
        StringBuilder employeeId = new StringBuilder();
        String alpha = "qwertyuiopasdfghjklzxcvbnm";
        Random random = new Random();
        for(int i = 0 ; i < 6 ; i++){
            char piece = alpha.charAt(random.nextInt(0, alpha.length()));
            employeeId.append(piece);
        }
        return employeeId.toString();
    }

    public static boolean writeFile(String filePath, String data, boolean append) { // tham so thu 3 xac dinh kieu ghi de hoac thay the hoan toan
        // Tham số thứ 2 của FileWriter: false = ghi đè, true = ghi tiếp (append)
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath, append))) {
            writer.write(data);
            writer.newLine();
            return true;
        } catch (IOException e) {
            System.err.println("Loi khi ghi file: " + e.getMessage());
            return false;
        }
    }



    public static List<String> readFileToList(String filePath) {
        List<String> lines = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                lines.add(line);
            }
            return lines;
        } catch (IOException e) {
            System.err.println("Loi khi doc file: " + e.getMessage());
            return lines;
        }
    }
}
