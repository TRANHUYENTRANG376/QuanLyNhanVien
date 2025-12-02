import java.util.Scanner;

public class ThongTinNhanVien {
    private String maNV;
    private String hoTen;
    private String soCCCD;

    public ThongTinNhanVien() {}

    public ThongTinNhanVien(String maNV, String hoTen, String soCCCD) {
        this.maNV = maNV;
        this.hoTen = hoTen;
        this.soCCCD = soCCCD;
    }

    public String getMaNV() {
        return maNV;
    }
    public void setMaNV(String maNV) {
        this.maNV = maNV;
    }
    public String getHoTen() {
        return hoTen;
    }
    public void setHoTen(String hoTen) {
        this.hoTen = hoTen;
    }
    public String getSoCCCD() {
        return soCCCD;
    }
    public void setSoCCCD(String soCCCD) {
        this.soCCCD = soCCCD;
    }

    public void Nhap(Scanner sc) {
        System.out.print("Nhap ma nhan vien: ");
        maNV =sc.nextLine();
        System.out.print("Nhap ho ten: ");
        hoTen =sc.nextLine();
        System.out.print("Nhap so can cuoc: ");
        soCCCD =sc.nextLine();
    }

    public void Xuat(){
        System.out.println("Ma nhan vien la: " + maNV);
        System.out.println("Ho ten la: " + hoTen);
        System.out.println("So can cuoc la: " + soCCCD);
    }
}
