package Bai6;

import java.util.Scanner;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
class Logger {

    public static void logError(String message) {
        String time = LocalDateTime.now()
                .format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));

        System.out.println("[ERROR] " + time + " - " + message);
    }
}
class InvalidAgeException extends Exception {

    public InvalidAgeException(String msg) {
        super(msg);
    }
}
class User {
    private String name;
    private int age;
    public void setName(String name) {
        this.name = name;
    }
    public void setAge(int age) throws InvalidAgeException {
        if (age < 0) {
            throw new InvalidAgeException("Tuổi không thể âm!");
        }
        this.age = age;
    }
    public int getAge() {
        return age;
    }
    public String getName() {
        return name;
    }
}
class FileService {
    public static void saveToFile(User user) throws IOException {
        System.out.println("Đang lưu dữ liệu người dùng...");
        throw new IOException("Không thể ghi dữ liệu vào file.");
    }
    public static void processUserData(User user) throws IOException {
        System.out.println("Đang xử lý dữ liệu người dùng...");

        saveToFile(user);
    }
}
public class UserManagementSystem {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        User user = new User();
        try {
            System.out.print("Nhập tên người dùng: ");
            String name = scanner.nextLine();
            user.setName(name);
            if (user.getName() != null) {
                System.out.println("Xin chào: " + user.getName());
            }
            System.out.print("Nhập năm sinh: ");
            String birthYearStr = scanner.nextLine();
            int birthYear = Integer.parseInt(birthYearStr);
            int currentYear = 2025;
            int age = currentYear - birthYear;
            user.setAge(age);
            System.out.println("Tuổi người dùng: " + user.getAge());
        }
        catch (NumberFormatException e) {
            Logger.logError("Sai định dạng số: " + e.getMessage());
        }
        catch (InvalidAgeException e) {
            Logger.logError("Lỗi nghiệp vụ tuổi: " + e.getMessage());
        }
        try {
            System.out.print("Nhập tổng số người: ");
            int totalUsers = scanner.nextInt();
            System.out.print("Nhập số nhóm: ");
            int groups = scanner.nextInt();
            int usersPerGroup = totalUsers / groups;
            System.out.println("Mỗi nhóm có: " + usersPerGroup + " người");

        }
        catch (ArithmeticException e) {

            Logger.logError("Không thể chia cho 0.");
        }
        try {

            FileService.processUserData(user);
        }
        catch (IOException e) {

            Logger.logError("Lỗi hệ thống khi ghi file: " + e.getMessage());
        }
        finally {
            scanner.close();
            System.out.println("Dọn dẹp tài nguyên trong finally...");
        }
        System.out.println("Chương trình kết thúc an toàn.");
    }
}