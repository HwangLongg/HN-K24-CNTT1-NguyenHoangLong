import java.util.Scanner;

public class StudentManager {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int maxSize = 100;
        String[] studentList = new String[maxSize];
        int currentSize = 0;
        int choice = -1;
        String mssvRegex = "^[Bb]\\d{7}$";


        while (choice != 0) {
            System.out.println("\n--- HỆ THỐNG QUẢN LÝ MSSV ---");
            System.out.println("1. Hiển thị danh sách");
            System.out.println("2. Thêm mới MSSV");
            System.out.println("3. Cập nhật MSSV");
            System.out.println("4. Xóa MSSV");
            System.out.println("5. Tìm kiếm MSSV");
            System.out.println("0. Thoát");
            System.out.print("Lựa chọn của bạn: ");


            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (Exception e) {
                choice = -1;
            }


            if (choice == 1) {
                // 1. hiển thị
                if (currentSize == 0) {
                    System.out.println("Danh sách hiện đang trống.");
                } else {
                    System.out.println("\nDANH SÁCH SINH VIÊN:");
                    for (int i = 0; i < currentSize; i++) {
                        System.out.println((i + 1) + ". " + studentList[i]);
                    }
                }

            } else if (choice == 2) {
                // 2. thêm mới
                if (currentSize >= maxSize) {
                    System.out.println("Mảng đã đầy, không thể thêm mới!");
                } else {
                    String newId = "";
                    while (true) {
                        System.out.print("Nhập MSSV mới (Ví dụ B2101234): ");
                        newId = scanner.nextLine();
                        if (newId.matches(mssvRegex)) {
                            break;
                        } else {
                            System.out.println("Sai định dạng! Phải bắt đầu bằng B và có 7 chữ số.");
                        }
                    }
                    studentList[currentSize] = newId.toUpperCase();
                    currentSize++;
                    System.out.println("Thêm thành công!");
                }

            } else if (choice == 3) {
                // 3. cập nhật
                if (currentSize == 0) {
                    System.out.println("Danh sách trống, không có gì để cập nhật.");
                } else {
                    System.out.print("Nhập STT cần sửa (1 - " + currentSize + "): ");
                    int updateIndex = Integer.parseInt(scanner.nextLine()) - 1;

                    if (updateIndex >= 0 && updateIndex < currentSize) {
                        String updatedId = "";
                        while (true) {
                            System.out.print("Nhập MSSV mới cho vị trí này: ");
                            updatedId = scanner.nextLine();
                            if (updatedId.matches(mssvRegex)) {
                                break;
                            } else {
                                System.out.println("Sai định dạng!");
                            }
                        }
                        studentList[updateIndex] = updatedId.toUpperCase();
                        System.out.println("Cập nhật thành công!");
                    } else {
                        System.out.println("Vị trí không hợp lệ.");
                    }
                }

            } else if (choice == 4) {
                // 4. xoá. và dồn mảng
                System.out.print("Nhập MSSV cụ thể cần xóa: ");
                String idToDelete = scanner.nextLine();
                int foundIndex = -1;


                for (int i = 0; i < currentSize; i++) {
                    if (studentList[i].equalsIgnoreCase(idToDelete)) {
                        foundIndex = i;
                        break;
                    }
                }

                if (foundIndex != -1) {


                    for (int i = foundIndex; i < currentSize - 1; i++) {
                        studentList[i] = studentList[i + 1];
                    }
                    studentList[currentSize - 1] = null;
                    currentSize--;
                    System.out.println("Đã xóa và dồn mảng thành công.");
                } else {
                    System.out.println("Không tìm thấy MSSV này.");
                }

            } else if (choice == 5) {
                // 5. tìm kiếm
                System.out.print("Nhập chuỗi ký tự bất kỳ để tìm kiếm: ");
                String keyword = scanner.nextLine().toLowerCase();
                boolean isFound = false;

                System.out.println("KẾT QUẢ TÌM KIẾM:");
                for (int i = 0; i < currentSize; i++) {
                    if (studentList[i].toLowerCase().contains(keyword)) {
                        System.out.println("- " + studentList[i]);
                        isFound = true;
                    }
                }
                if (!isFound) System.out.println("Không có kết quả nào chứa chuỗi vừa nhập.");

            } else if (choice == 0) {
                System.out.println("Đang thoát... Tạm biệt!");
            } else {
                System.out.println("Lựa chọn không hợp lệ!");
            }
        }
    }
}