import java.sql.Connection;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        String choice;
        Scanner sc = new Scanner(System.in);
        StudentDao student = new StudentDao();
        while (true) {
            System.out.println("==========Menu==========");
            System.out.println("1. Danh sách sinh viên");
            System.out.println("2. Thêm mới sinh viên");
            System.out.println("3. Lấy thông tin sinh viên theo student_id.");
            System.out.println("4. Cập nhật thông tin sinh viên.");
            System.out.println("5. Xóa sinh viên");
            System.out.println("6. Tìm kiếm sinh viên theo full_name (Tìm gần đúng)");
            System.out.println("7. Thoát");
            System.out.print("Nhập lựa chọn của bạn: ");

            choice = sc.nextLine();
            switch (choice) {
                case "1":
                    student.get_all_student();
                    break;
                case "2":
                    System.out.println("Nhập vào tên sinh viên: ");
                    String full_name = sc.nextLine();
                    System.out.println("Nhập vào ngày sinh sinh viên: ");
                    String birth_date = sc.nextLine();
                    System.out.println("Nhập vào email sinh viên: ");
                    String email = sc.nextLine();
                    System.out.println("Nhập vào địa chỉ sinh viên: ");
                    String address = sc.nextLine();
                    System.out.println("Nhập vào chuyên ngành sinh viên: ");
                    String major = sc.nextLine();
                    System.out.println("Nhập vào GPA sinh viên: ");
                    double gpa = sc.nextDouble();
                    student.create_student(full_name, birth_date, email, address, major, gpa);
                    break;
                case "3":
                    System.out.println("Nhap vao id sinh vien can tim: ");
                    int id_search = Integer.parseInt(sc.nextLine());
                    student.get_student(id_search);
                    break;
                case "4": // Cập nhật
                    System.out.print("Nhập ID cần sửa: ");
                    int idUpdate = Integer.parseInt(sc.nextLine());
                    System.out.print("Tên mới: ");
                    String nameU = sc.nextLine();
                    System.out.print("Ngày sinh (yyyy-mm-dd): ");
                    String dateU = sc.nextLine();
                    System.out.print("Email: ");
                    String emailU = sc.nextLine();
                    System.out.print("Địa chỉ: ");
                    String addU = sc.nextLine();
                    System.out.print("Chuyên ngành: ");
                    String mjU = sc.nextLine();
                    System.out.print("GPA: ");
                    double gpaU = Double.parseDouble(sc.nextLine());
                    student.update_student(idUpdate, nameU, dateU, emailU, addU, mjU, gpaU);
                    break;
                case "5": // Xóa
                    System.out.print("Nhập ID xóa: "); int idDelete = Integer.parseInt(sc.nextLine());
                    student.delete_student(idDelete);
                    break;
                case "6": // Tìm kiếm
                    System.out.print("Nhập tên cần tìm: "); String nameS = sc.nextLine();
                    student.search_by_name(nameS);
                    break;
                    case "7":
                    System.out.println("Thoat chuong trinh!");
                    System.exit(1);
                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }
        }
    }
}