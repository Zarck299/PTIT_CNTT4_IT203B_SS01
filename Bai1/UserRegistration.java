package Bai1;

import java.util.Scanner;

public class UserRegistration {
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
            System.out.println("Lỗi: Vui lòng nhập năm sinh bằng số (ví dụ: 2000).");
        } 
        finally {
            scanner.close();
            System.out.println("Thực hiện dọn dẹp tài nguyên trong finally...");
        }
    }
}