package Bai3;

import java.util.Scanner;

class User {
    private int age;
    public void setAge(int age) {
        if (age < 0) {
            throw new IllegalArgumentException("Tuổi không thể âm!");
        }
        this.age = age;
    }
    public int getAge() {
        return age;
    }
}
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        User user = new User();
        try {
            System.out.print("Nhập tuổi của người dùng: ");
            int age = scanner.nextInt();
            user.setAge(age);
            System.out.println("Tuổi hợp lệ: " + user.getAge());
        } catch (IllegalArgumentException e) {
            System.out.println("Lỗi: " + e.getMessage());
        } finally {
            scanner.close();
            System.out.println("Thực hiện dọn dẹp tài nguyên trong finally...");
        }
        System.out.println("Chương trình kết thúc.");
    }
}