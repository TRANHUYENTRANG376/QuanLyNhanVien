import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Scanner;

public abstract class NhanVien implements IPhuCap, ILuong {
    protected Date ngayVaoLam;
    protected double luongCoBan;
    protected PhongBan phongBan;
    protected ThongTinNhanVien thongTin;

public NhanVien() {
    this.thongTin = new ThongTinNhanVien();
}

public NhanVien(Date ngayVaoLam, double luongCoBan, PhongBan phongBan, ThongTinNhanVien thongTin) {
    this.ngayVaoLam = ngayVaoLam;
    this.luongCoBan = luongCoBan;
    this.phongBan = phongBan;
    this.thongTin = thongTin;
}

public Date getNgayVaoLam() {
    return ngayVaoLam;
}
public void setNgayVaoLam(Date ngayVaoLam) {
    this.ngayVaoLam = ngayVaoLam;
}
public double getLuongCoBan() {
    return luongCoBan;
}
public void setLuongCoBan(double luongCoBan) {
    this.luongCoBan = luongCoBan;
}
public PhongBan getPhongBan() {
    return phongBan;
}
public void setPhongBan(PhongBan phongBan) {
    this.phongBan = phongBan;
}
public ThongTinNhanVien getThongTin() {
    return thongTin;
}
public void setThongTin(ThongTinNhanVien thongTin) {
    this.thongTin = thongTin;
}

public void Nhap(Scanner sc) {
    thongTin.Nhap(sc);
    try {
        System.out.print("Nhap ngay vao lam: ");
        SimpleDateFormat d=new SimpleDateFormat("dd/MM/yyyy");
        this.ngayVaoLam = d.parse(sc.nextLine());
    } catch(Exception e) {
        System.out.println("Loi dinh dang ngay!");
    }
    System.out.print("Nhap luong co ban: ");
    luongCoBan = Double.parseDouble(sc.nextLine());
}

public void Xuat() {
    thongTin.Xuat();
    SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
    System.out.println("Ngay vao lam la: " + sdf.format(ngayVaoLam));
    System.out.println("Luong co ban la: " + luongCoBan);
    System.out.println("Ma phong ban la: " + phongBan.getMaPB());
    System.out.println("Ten phong ban la: " + phongBan.getTenPB());
}

public int tinhThamNien() {
        Calendar now = Calendar.getInstance();
        Calendar vaoLam = Calendar.getInstance();
        vaoLam.setTime(ngayVaoLam);
        int nam = now.get(Calendar.YEAR) - vaoLam.get(Calendar.YEAR);
        if(now.get(Calendar.DAY_OF_YEAR) < vaoLam.get(Calendar.DAY_OF_YEAR))
            nam--;
        return nam;
    }

public abstract double tinhPhuCap();

public abstract double tinhLuong();
}
