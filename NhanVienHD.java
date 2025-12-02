import java.util.Date;
import java.util.Scanner;

public class NhanVienHD extends NhanVien {
    private double mucLuong;

    public NhanVienHD() {
        super();
    }

    public NhanVienHD(ThongTinNhanVien tt, Date ngayVaoLam, double luongCoBan, PhongBan pb, double mucLuong) {
        super(ngayVaoLam, luongCoBan, pb, tt); 
        this.mucLuong = mucLuong;
    }

    public double getMucLuong() {
        return mucLuong;
    }
    public void setMucLuong(double mucLuong) {
        this.mucLuong = mucLuong;
    }

    @Override
    public void Nhap(Scanner sc) {
        super.Nhap(sc);
        System.out.print("Nhap muc luong: ");
        mucLuong = Double.parseDouble(sc.nextLine());
    }

    @Override
    public void Xuat() {
        System.out.println("[Hop dong]");
        super.Xuat();
        System.out.println("Muc luong la: " + mucLuong);
    }

    @Override
    public double tinhPhuCap() {
        double phuCapThamNien;

        int sonam=tinhThamNien();
        if(sonam>=2)
            phuCapThamNien=200000;
        else
            phuCapThamNien=100000;

        return 0.10 * (mucLuong + phuCapThamNien);
    }

    @Override
    public double tinhLuong() {
        return luongCoBan + mucLuong + tinhPhuCap();
    }
}
