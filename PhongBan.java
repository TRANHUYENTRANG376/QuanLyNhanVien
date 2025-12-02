import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class PhongBan {
    private String maPB;
    private String tenPB;
    private List<NhanVien> dsNhanVien;

public PhongBan() {
    dsNhanVien = new ArrayList<>();
}

public PhongBan(String maPB, String tenPB) {
    this.maPB = maPB;
    this.tenPB = tenPB;
    dsNhanVien = new ArrayList<>();
}

public String getMaPB() {
    return maPB;
}
public void setMaPB(String maPB) {
    this.maPB = maPB;
}
public String getTenPB() {
    return tenPB;
}
public void setTenPB(String tenPB) {
    this.tenPB = tenPB;
}
public List<NhanVien> getDsNhanVien() {
    return dsNhanVien;
}
public void themNV(NhanVien nv) {
    if(nv != null) {
        nv.setPhongBan(this);
        dsNhanVien.add(nv);
    }
}

public void Nhap(Scanner sc) {
    System.out.print("Nhap ma phong ban");
    maPB = sc.nextLine();
    System.out.print("Nhap ten phong ban");
    tenPB = sc.nextLine();
}

public void Xuat() {
    System.out.println("Ma phong ban la: " + maPB);
    System.out.println("Ten phong ban la: " + tenPB);
    System.out.println("So luong nhan vien la: " + dsNhanVien.size());
}
}

