package todolist;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class class1 {
    public static void main(String[] args) {
        List<String> todoList = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n--- Todo List ---");
            System.out.println("1. Thêm công việc");
            System.out.println("2. Hiển thị danh sách");
            System.out.println("3. Xóa công việc");
            System.out.println("0. Thoát");
            System.out.print("Chọn chức năng: ");
            choice = scanner.nextInt();
            scanner.nextLine(); // để xử lý dòng mới sau số

            switch (choice) {
                case 1:
                    System.out.print("Nhập công việc: ");
                    String task = scanner.nextLine();
                    todoList.add(task);
                    break;
                case 2:
                    System.out.println("\nDanh sách công việc:");
                    for (int i = 0; i < todoList.size(); i++) {
                        System.out.println((i + 1) + ". " + todoList.get(i));
                    }
                    break;
                case 3:
                    System.out.print("Nhập số thứ tự công việc cần xóa: ");
                    int index = scanner.nextInt();
                    scanner.nextLine();
                    if (index > 0 && index <= todoList.size()) {
                        todoList.remove(index - 1);
                        System.out.println("Đã xóa thành công!");
                    } else {
                        System.out.println("Số thứ tự không hợp lệ!");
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