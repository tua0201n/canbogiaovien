import java.util.ArrayList;
import java.util.Scanner;

public class QuanLyCBGV {
    private ArrayList<CBGV> danhSach_2138 = new ArrayList<>();

    public void nhapCBGV_2138(Scanner sc_2138) {
        System.out.print("Nhập số cán bộ giáo viên: ");
        int n_2138 = sc_2138.nextInt();
        sc_2138.nextLine();

        for (int i_2138 = 0; i_2138 < n_2138; i_2138++) {
            System.out.println("\nCán bộ giáo viên thứ " + (i_2138 + 1));
            System.out.print("Họ tên: ");
            String hoTen_2138 = sc_2138.nextLine();
            System.out.print("Ngày sinh: ");
            String ngaySinh_2138 = sc_2138.nextLine();
            System.out.print("Quê quán: ");
            String queQuan_2138 = sc_2138.nextLine();

            System.out.print("Lương cứng: ");
            double luongCung_2138 = sc_2138.nextDouble();
            System.out.print("Thưởng: ");
            double thuong_2138 = sc_2138.nextDouble();
            System.out.print("Phạt: ");
            double phat_2138 = sc_2138.nextDouble();
            sc_2138.nextLine();

            Nguoi nguoi_2138 = new Nguoi(hoTen_2138, ngaySinh_2138, queQuan_2138);
            danhSach_2138.add(new CBGV(nguoi_2138, luongCung_2138, thuong_2138, phat_2138));
        }
    }

    public void hienThiTatCa_2138() {
        for (CBGV gv_2138 : danhSach_2138) {
            gv_2138.hienThiThongTin_2138();
            System.out.println("-----------------");
        }
    }

    // Danh sách giáo viên có lương > 8 triệu
    public void hienThiLuongCao_2138() {
        for (CBGV gv_2138 : danhSach_2138) {
            if (gv_2138.tinhLuongThucLinh_2138() > 8000000) {
                gv_2138.hienThiThongTin_2138();
                System.out.println("-----------------");
            }
        }
    }
}