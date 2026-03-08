package Bai2;

import java.util.Scanner;

public class UserSystem {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        try {
            System.out.print("Nhập năm sinh của bạn: ");
            String birthYearStr = scanner.nextLine();

            int birthYear = Integer.parseInt(birthYearStr);
            int currentYear = 2025;
            int age = currentYear - birthYear;

            System.out.println("Tuổi của bạn là: " + age);
        }
        catch (NumberFormatException e) {
            System.out.println("Lỗi: Vui lòng nhập năm sinh bằng số!");
        }
        try {
            System.out.print("Nhập tổng số người dùng: ");
            int totalUsers = scanner.nextInt();

            System.out.print("Nhập số nhóm muốn chia: ");
            int groups = scanner.nextInt();

            int usersPerGroup = totalUsers / groups;

            System.out.println("Mỗi nhóm có: " + usersPerGroup + " người.");
        }
        catch (ArithmeticException e) {
            System.out.println("Không thể chia cho 0!");
        }
        System.out.println("Chương trình vẫn tiếp tục chạy bình thường.");
        scanner.close();
        System.out.println("Thực hiện dọn dẹp tài nguyên trong finally...");
    }
}