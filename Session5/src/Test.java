import java.util.Scanner;
import java.util.regex.Pattern;
public class Test {
    static String[] MssvList = new String[100];
    static int size = 0;

    static final String MssvRegex = "^B\\d{7}$";

    static void main(String[] args) {
      Scanner scanner = new Scanner(System.in);
      int choice = 0;

      do {
          showMenu();
          System.out.print("Chọn chức năng: ");
          choice = scanner.nextInt();
          scanner.nextLine();

          switch (choice) {
              case 1:
                  hienThiDanhSach(scanner);
                  break;
              case 2:
                  themMSSV(scanner);
                  break;
              case 3:
                  capNhatMSSV(scanner);
                  break;
              case 4:
                  xoaMSSV(scanner);
                  break;
              case 5:
                  timKiemMSSV(scanner);
                  break;
              case 6:
                  System.out.println("Thoát chương trình");
                  break;
              default:
                  System.out.println("Lựa chọn không hợp lệ");
          }
      }while (choice != 6);

    }
    static void showMenu() {
        System.out.println("====== QUẢN LÝ MÃ SỐ SINH VIÊN ======");
        System.out.println("1. Hiển thị danh sách MSSV");
        System.out.println("2. Thêm MSSV mới");
        System.out.println("3. Cập nhật MSSV theo index");
        System.out.println("4. Xóa MSSV");
        System.out.println("5. Tìm kiếm MSSV (Regex)");
        System.out.println("6.Thoát");
    }
    static void hienThiDanhSach(Scanner scanner){
        if (size == 0) {
            System.out.println("Danh sách MSSV rỗng");
            return;
        }

        System.out.println("STT\tMSSV");
        for (int i = 0; i < size; i++) {
            System.out.println((i + 1) + "\t" + MssvList[i]);
        }
    }
    static void themMSSV(Scanner scanner) {
        if (size >= 100) {
            System.out.println("Mảng đã đầy");
            return;
        }

        String mssv;
        do {
            System.out.print("Nhập MSSV mới: ");
            mssv = scanner.nextLine();
            if (!Pattern.matches(MssvRegex, mssv)) {
                System.out.println("Phải có B ở đầu");
            }
        } while (!Pattern.matches(MssvRegex, mssv));

        MssvList[size] = mssv;
        size++;
        System.out.println("Thêm MSSV thành công");
    }
    static void capNhatMSSV(Scanner scanner) {
        if (size == 0) {
            System.out.println("Danh sách rỗng");
            return;
        }

        System.out.print("Nhập index cần sửa (0 - " + (size - 1) + "): ");
        int index = scanner.nextInt();
        scanner.nextLine();

        if (index < 0 || index >= size) {
            System.out.println("Index không hợp lệ");
            return;
        }

        String newMSSV;
        do {
            System.out.print("Nhập MSSV mới: ");
            newMSSV = scanner.nextLine();
            if (!Pattern.matches(MssvRegex, newMSSV)) {
                System.out.println("Phải có B ở đầu");
            }
        } while (!Pattern.matches(MssvRegex, newMSSV));

        MssvList[index] = newMSSV;
        System.out.println("Cập nhật thành công");
    }
    static void xoaMSSV(Scanner scanner){
        if (size == 0) {
            System.out.println("Danh sách rỗng");
            return;
        }

        System.out.print("Nhập MSSV cần xóa: ");
        String mssv = scanner.nextLine();

        int foundIndex = -1;
        for (int i = 0; i < size; i++) {
            if (MssvList[i].equalsIgnoreCase(mssv)) {
                foundIndex = i;
                break;
            }
        }

        if (foundIndex == -1) {
            System.out.println("Không có MSSV");
            return;
        }

        for (int i = foundIndex; i < size - 1; i++) {
            MssvList[i] = MssvList[i + 1];
        }
        MssvList[size - 1] = null;
        size--;

        System.out.println("Xóa MSSV thành công");
    }
    static void timKiemMSSV(Scanner scanner) {
        if (size == 0) {
            System.out.println("Danh sách rỗng");
            return;
        }

        System.out.print("Nhập chuỗi cần tìm: ");
        String keyword = scanner.nextLine().toLowerCase();

        boolean found = false;
        for (int i = 0; i < size; i++) {
            if (MssvList[i].toLowerCase().contains(keyword)) {
                System.out.println("STT " + (i + 1) + ": " + MssvList[i]);
                found = true;
            }
        }

        if (!found) {
            System.out.println("Không có MSSV nào phù hợp");
        }
    }
}