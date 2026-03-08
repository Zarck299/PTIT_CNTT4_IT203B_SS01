package Bai4;

import java.io.IOException;

public class Main {
    public static void saveToFile() throws IOException {
        System.out.println("Đang lưu dữ liệu vào file...");
        
        throw new IOException("Lỗi khi ghi dữ liệu vào file!");
    }
    public static void processUserData() throws IOException {
        System.out.println("Đang xử lý dữ liệu người dùng...");
        saveToFile();
    }
    public static void main(String[] args) {

        try {
            System.out.println("Bắt đầu chương trình...");
            processUserData();
        } catch (IOException e) {
            System.out.println("Đã xảy ra lỗi khi xử lý file: " + e.getMessage());
        }
        System.out.println("Chương trình vẫn tiếp tục chạy bình thường.");
    }
}