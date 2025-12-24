package todolist;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class PhoneBook {
    public static void main(String[] args) {
        List<contact> contacts = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n=== Quản lý Danh bạ Điện thoại ===");
            System.out.println("1. Thêm liên hệ");
            System.out.println("2. Hiển thị danh sách");
            System.out.println("3. Sửa liên hệ");
            System.out.println("4. Xóa liên hệ");
            System.out.println("0. Thoát");
            System.out.print("Chọn chức năng: ");
            choice = scanner.nextInt();
            scanner.nextLine(); // Đọc bỏ dòng mới

            switch (choice) {
                case 1:
                    System.out.print("Nhập tên: ");
                    String name = scanner.nextLine();
                    System.out.print("Nhập số điện thoại: ");
                    String phone = scanner.nextLine();
                    contacts.add(new contact(name, phone));
                    System.out.println("Đã thêm liên hệ!");
                    break;
                case 2:
                    System.out.println("\nDanh sách liên hệ:");
                    if (contacts.isEmpty()) {
                        System.out.println("Danh bạ rỗng.");
                    } else {
                        for (int i = 0; i < contacts.size(); i++) {
                            System.out.println((i + 1) + ". " + contacts.get(i));
                        }
                    }
                    break;
                case 3:
                    System.out.print("Nhập số thứ tự liên hệ cần sửa: ");
                    int indexToEdit = scanner.nextInt();
                    scanner.nextLine();
                    if (indexToEdit > 0 && indexToEdit <= contacts.size()) {
                        contact c = contacts.get(indexToEdit - 1);
                        System.out.print("Nhập tên mới (nhấn Enter để giữ nguyên): ");
                        String newName = scanner.nextLine();
                        if (!newName.trim().isEmpty()) {
                            c.setName(newName);
                        }
                        System.out.print("Nhập số điện thoại mới (nhấn Enter để giữ nguyên): ");
                        String newPhone = scanner.nextLine();
                        if (!newPhone.trim().isEmpty()) {
                            c.setPhoneNumber(newPhone);
                        }
                        System.out.println("Đã cập nhật liên hệ!");
                    } else {
                        System.out.println("Số thứ tự không hợp lệ.");
                    }
                    break;
                case 4:
                    System.out.print("Nhập số thứ tự liên hệ cần xóa: ");
                    int indexToDelete = scanner.nextInt();
                    scanner.nextLine();
                    if (indexToDelete > 0 && indexToDelete <= contacts.size()) {
                        contacts.remove(indexToDelete - 1);
                        System.out.println("Đã xóa liên hệ!");
                    } else {
                        System.out.println("Số thứ tự không hợp lệ.");
                    }
                    break;
                case 0:
                    System.out.println("Thoát chương trình.");
                    break;
                default:
                    System.out.println("Chức năng không hợp lệ!");
            }
        } while (choice != 0);

        scanner.close();
    }
}