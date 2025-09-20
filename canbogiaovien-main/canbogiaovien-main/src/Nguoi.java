public class Nguoi {
    private String hoTen_2138;
    private String ngaySinh_2138;
    private String queQuan_2138;

    public Nguoi(String hoTen_2138, String ngaySinh_2138, String queQuan_2138) {
        this.hoTen_2138 = hoTen_2138;
        this.ngaySinh_2138 = ngaySinh_2138;
        this.queQuan_2138 = queQuan_2138;
    }

    public String getHoTen_2138() { return hoTen_2138; }
    public String getNgaySinh_2138() { return ngaySinh_2138; }
    public String getQueQuan_2138() { return queQuan_2138; }

    public void hienThiThongTin_2138() {
        System.out.printf("Họ tên: %s, Ngày sinh: %s, Quê quán: %s%n",
                hoTen_2138, ngaySinh_2138, queQuan_2138);
    }
}