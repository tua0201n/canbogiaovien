public class CBGV {
    private Nguoi nguoi_2138;
    private double luongCung_2138;
    private double thuong_2138;
    private double phat_2138;

    public CBGV(Nguoi nguoi_2138, double luongCung_2138, double thuong_2138, double phat_2138) {
        this.nguoi_2138 = nguoi_2138;
        this.luongCung_2138 = luongCung_2138;
        this.thuong_2138 = thuong_2138;
        this.phat_2138 = phat_2138;
    }

    public double tinhLuongThucLinh_2138() {
        return luongCung_2138 + thuong_2138 - phat_2138;
    }

    public void hienThiThongTin_2138() {
        nguoi_2138.hienThiThongTin_2138();
        System.out.printf("Lương cứng: %.2f, Thưởng: %.2f, Phạt: %.2f, Lương thực lĩnh: %.2f%n",
                luongCung_2138, thuong_2138, phat_2138, tinhLuongThucLinh_2138());
    }
}