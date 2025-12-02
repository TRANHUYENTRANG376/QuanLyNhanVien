import java.util.Date;
import java.util.Scanner;

public class NhanVienBC extends NhanVien {
    private double heSoLuong;

    public NhanVienBC() {
        super();
    }

    public NhanVienBC(ThongTinNhanVien TT, Date ngayVaoLam, double luongCoBan, PhongBan PB, double heSoLuong) {
        super(ngayVaoLam, luongCoBan, PB, TT); 
        this.heSoLuong = heSoLuong;
    }

    public double getHeSoLuong() {
        return heSoLuong;
    }
    public void setHeSoLuong(double heSoLuong) {
        this.heSoLuong = heSoLuong;
    }

    @Override 
    public void Nhap(Scanner sc) {
        super.Nhap(sc);
        System.out.print("Nhap he so luong: ");
        heSoLuong = Double.parseDouble(sc.nextLine());
    }

    @Override
    public void Xuat() {
        System.out.println("[Bien che]");
        super.Xuat();
        System.out.println("He so luong la: " + heSoLuong);
    }

    @Override
    public double tinhPhuCap() {
        double phuCapThamNien;

        int sonam=tinhThamNien();
        if(sonam>=10)
            phuCapThamNien=500000;
        else 
            phuCapThamNien=200000;

        return 0.10 * (luongCoBan + phuCapThamNien);
    }

    @Override
    public double tinhLuong() {
        return heSoLuong * luongCoBan + tinhPhuCap();
    }
}