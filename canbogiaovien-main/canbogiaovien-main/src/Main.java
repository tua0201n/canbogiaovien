import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc_2138 = new Scanner(System.in);
        QuanLyCBGV qlcb_2138 = new QuanLyCBGV();

        while (true) {
            System.out.println("\n===== MENU CÁN BỘ GIÁO VIÊN =====");
            System.out.println("1. Nhập danh sách cán bộ giáo viên");
            System.out.println("2. Hiển thị tất cả cán bộ giáo viên");
            System.out.println("3. Hiển thị cán bộ giáo viên có lương > 8 triệu");
            System.out.println("4. Thoát");
            System.out.print("Chọn chức năng: ");

            int chon_2138 = sc_2138.nextInt();
            sc_2138.nextLine();

            switch (chon_2138) {
                case 1 -> qlcb_2138.nhapCBGV_2138(sc_2138);
                case 2 -> qlcb_2138.hienThiTatCa_2138();
                case 3 -> qlcb_2138.hienThiLuongCao_2138();
                case 4 -> {
                    System.out.println("Thoát chương trình.");
                    sc_2138.close();
                    return;
                }
                default -> System.out.println("❗ Lựa chọn không hợp lệ!");
            }
        }
    }
}