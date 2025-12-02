import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class Test {
    private static PhongBan pb = new PhongBan("PB01", "Phong Ke Toan"); 
    private static QuanLyNhanVien quanly = new QuanLyNhanVien();
    private static Scanner sc = new Scanner(System.in);
    public static void main (String[] args) {
        khoiTao();
        Menu();
    }

    private static void khoiTao() {
        System.out.println("===== KHOI TAO VA THEM NHAN VIEN =====");
        try{
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        Date ngay = sdf.parse("10/02/2012");
        ThongTinNhanVien tt = new ThongTinNhanVien("BC01","Tran Huyen Trang","0493012345");
        PhongBan pb = new PhongBan("PB01","Phong Ke Toan");
        NhanVienBC BC01 = new NhanVienBC(tt,ngay,6000000,pb,1.0);
        Date Ngay = sdf.parse("30/07/2018");
        ThongTinNhanVien TT = new ThongTinNhanVien("HD01","Pham Vu","0493012346");
        PhongBan PB = new PhongBan("PB02","Phong Du An");
        NhanVienHD HD01 = new NhanVienHD(TT,Ngay,6000000,PB,5000000);
        quanly.themNV(BC01);
        quanly.themNV(HD01);
        } catch (ParseException e) {
            e.printStackTrace();
        }
    }

    private static void Menu() {
        while (true) {
            System.out.println("\n===== MENU QUAN LY NHAN VIEN =====");
            System.out.println("1. Them nhan vien moi (Bien che / Hop dong)");
            System.out.println("2. Tim kiem nhan vien theo ten");
            System.out.println("3. Tim kiem nhan vien theo ten phong ban");
            System.out.println("4. Cap nhat nhan vien");
            System.out.println("5. Xoa nhan vien theo ma");
            System.out.println("6. Loc nhan vien (theo loai nhan vien: Bien che/ Hop dong)");
            System.out.println("7. Hien thi toan bo danh sach nhan vien");
            System.out.println("8. Sap xep nhan vien theo ten");
            System.out.println("9. Tinh tong luong cua tat ca nhan vien");
            System.out.println("10. Doc file");
            System.out.println("11. Ghi file");
            System.out.println("0. Thoat chuong trinh");
            System.out.print("Chon chuc nang: ");

        try {
                int luaChon = Integer.parseInt(sc.nextLine());
                switch (luaChon) {
                    case 1:
                        themNV();
                        break;
                    case 2:
                        timKiemNV();
                        break;
                    case 3:
                        timKiemPB();
                        break;
                    case 4:
                        capNhatPB();
                        break;
                    case 5:
                        xoaNV();
                        break;
                    case 6:
                        locNV();
                        break;
                    case 7:
                        quanly.xuatDS();
                        break;
                    case 8:
                        quanly.sapXepTheoTen();
                        System.out.println("Da sap xep xong!");
                        break;
                    case 9:
                        System.out.printf("Tong luong cua toan bo nhan vien la: %.0f\n", quanly.tinhTongLuong());
                    break;
                    case 10:
                        quanly.ReadData(sc, pb);
                        break;
                    case 11:
                        quanly.WriteData(pb);
                        break;
                    case 0:
                        System.out.println("Dang thoat chuong trinh...");
                        return; 
                    default:
                        System.out.println("Lua chon khong hop le. Vui long chon lai.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Vui long nhap so.");
            }
        }
    }

    private static void themNV() {
    try {
        int loai;
        while (true) {
            System.out.println("Nhap loai nhan vien (1. Bien che / 2. Hop dong): ");
            try {
                loai = Integer.parseInt(sc.nextLine());
                if (loai == 1 || loai == 2) break;
                System.out.println("Chi duoc nhap 1 hoac 2!");
            } catch (Exception e) {
                System.out.println("Vui long nhap so!");
            }
        }

        String ma;
        while (true) {
        System.out.print("Nhap ma nhan vien: ");
        ma = sc.nextLine();
        if(quanly.tonTaiMaNV(ma)) {
            System.out.println("Ma nhan vien da ton tai. Nhap lai!");
        } else {
            break;
        }
    }
        System.out.print("Nhap ten nhan vien: ");
        String ten = sc.nextLine();
        String socc;
        while (true) {
        System.out.print("Nhap so cancuoc: ");
        socc = sc.nextLine();
        if(quanly.tonTaiSoCC(socc)) {
            System.out.println("So can cuoc da ton tai. Nhap lai!");
        } else {
            break;
        }
    }

        ThongTinNhanVien tt = new ThongTinNhanVien(ma, ten, socc);

        System.out.print("Nhap ngay vao lam (dd/MM/yyyy): ");
        String ngayvao = sc.nextLine();
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        sdf.setLenient(false);
        Date ngayVao = sdf.parse(ngayvao);
        System.out.print("Nhap luong co ban: ");
        double luongCB = Double.parseDouble(sc.nextLine());

        System.out.print("Nhap ma phong ban: ");
        String maPB = sc.nextLine();
        System.out.print("Nhap ten phong ban: ");
        String tenPB = sc.nextLine();
        PhongBan pb = new PhongBan(maPB, tenPB);

        if (loai == 1) {
            System.out.print("Nhap he so luong: ");
            double hsl = Double.parseDouble(sc.nextLine());
            NhanVienBC nv = new NhanVienBC(tt, ngayVao, luongCB, pb, hsl);
            quanly.themNV(nv);
        } else {
            System.out.print("Nhap muc luong: ");
            double ml = Double.parseDouble(sc.nextLine());
            NhanVienHD nv = new NhanVienHD(tt, ngayVao, luongCB, pb, ml);
            quanly.themNV(nv);
        } 
    } catch (Exception e) {
        System.out.println("Loi nhap du lieu! Hay nhap lai.");
    }
}

    private static void timKiemNV() {
        System.out.print("Nhap ten nhan vien can tim: ");
        String ten = sc.nextLine();

        NhanVien nv = quanly.timKiemNV(ten);
        if (nv != null) {
            nv.Xuat();
        } else {
            System.out.println("Khong tim thay nhan vien!");
        }
    }
    private static void timKiemPB() {
        System.out.print("Nhap ten phong ban: ");
        String tenPB = sc.nextLine();
        quanly.hienThiNhanVienTheoPB(tenPB);
    }

    private static void capNhatPB() {
        System.out.print("Nhap ma nhan vien can cap nhat: ");
        String maNV = sc.nextLine();
        System.out.print("Nhap ma phong ban moi: ");
        String maPBMoi = sc.nextLine();
        System.out.print("Nhap ten phong ban moi: ");
        String tenPBMoi = sc.nextLine();

        boolean daCN = quanly.capNhatTheoNV(maNV, maPBMoi, tenPBMoi);
        if (daCN) System.out.println("Cap nhat thanh cong!");
        else System.out.println("Khong tim thay phong ban!");
    }

    private static void xoaNV() {
        System.out.print("Nhap ma nhan vien muon xoa: ");
        String ma = sc.nextLine();

        boolean daX = quanly.xoaNV(ma);
        if (daX) System.out.println("Da xoa nhan vien!");
        else System.out.println("Khong tim thay nhan vien!");
    }

    private static void locNV() {
        System.out.println("Nhap loai nhan vien muon loc (BC / HD): ");
        String loaiNV = sc.nextLine();

        boolean timThay = quanly.locNV(loaiNV);
        if(!timThay) {
            System.out.println("Khong tim thay nhan vien loai " + loaiNV);  
        }
    }   
}