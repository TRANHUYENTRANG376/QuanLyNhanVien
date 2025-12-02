import java.text.Collator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class QuanLyNhanVien implements IQuanLyNhanVien, IReadWrite {
    private List<NhanVien> dsNhanVien;
    private List<PhongBan> dsPhongBan;

    public QuanLyNhanVien() {
        dsNhanVien = new ArrayList<>();
        dsPhongBan = new ArrayList<>();
    }

    @Override
    public void themNV(NhanVien nv) {
        dsNhanVien.add(nv);
        System.out.println("Da them nhan vien: " + nv.getThongTin().getHoTen());
    }

    public boolean tonTaiMaNV(String ma) {
        for (NhanVien nv : dsNhanVien) {
            if (nv.getThongTin().getMaNV().equalsIgnoreCase(ma)) return true;
        }
        return false;
    }

    public boolean tonTaiSoCC(String socc) {
        for (NhanVien nv : dsNhanVien) {
            if (nv.getThongTin().getSoCCCD().equalsIgnoreCase(socc)) return true;
        }
        return false;
    }

    @Override
    public NhanVien timKiemNV(String hoTen) {
        for (NhanVien nv : dsNhanVien) {
            if (nv.getThongTin().getHoTen().equalsIgnoreCase(hoTen)) {
                return nv;
            }
        }
        return null;
    }

    @Override
    public PhongBan timKiemTheoPB(String tenPB) {
        for (NhanVien nv : dsNhanVien) {
            if (nv.getPhongBan().getTenPB().equalsIgnoreCase(tenPB)) {
                return nv.getPhongBan();
            }
        }
        return null;
    }

    @Override
    public void hienThiNhanVienTheoPB(String tenPB) {
        boolean found = false;
        for (NhanVien nv : dsNhanVien) {
            if (nv.getPhongBan().getTenPB().equalsIgnoreCase(tenPB)) {
                nv.Xuat(); 
                found = true;
            }
        }
        if (!found) {
            System.out.println("Khong tim thay phong ban!");
        }
    }

    @Override
    public boolean capNhatTheoNV(String maNV, String maPBMoi, String tenPBMoi) {
        for (NhanVien nv: dsNhanVien) {
            if (nv.getThongTin().getMaNV().equalsIgnoreCase(maNV)) {
                PhongBan pbMoi = new PhongBan(maPBMoi, tenPBMoi);
                nv.setPhongBan(pbMoi);
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean xoaNV(String maNV) {
        NhanVien nvCanXoa = null;
        for (NhanVien nv : dsNhanVien) {
            if (nv.getThongTin().getMaNV().equals(maNV)) {
                nvCanXoa = nv;
                break;
            }
        }
        if (nvCanXoa != null) {
            dsNhanVien.remove(nvCanXoa);
            System.out.println("Dang xoa nhan vien co ma: " + maNV);
            return true;
        } else {
            System.out.println("Khong tim thay nhan vien co ma: " + maNV);
            return false;
        }
    }

   @Override
    public boolean locNV(String loaiNV) {
        boolean timThay = false;
        for (NhanVien nv : dsNhanVien) {
            if (loaiNV.equalsIgnoreCase("BC") && nv instanceof NhanVienBC) {
                nv.Xuat(); 
                timThay = true;
            } else if (loaiNV.equalsIgnoreCase("HD") && nv instanceof NhanVienHD) {
                nv.Xuat(); 
                timThay = true;
            }
        }
        return timThay;
    }

    public void xuatDS() {
    if (dsNhanVien.isEmpty()) {
        System.out.println("Danh sach hien dang rong.");
        return;
    }
    System.out.println("\n--- DANH SACH TAT CA NHAN VIEN (Tong: " + dsNhanVien.size() + " nguoi) ---");
    for (NhanVien nv : dsNhanVien) {
        nv.Xuat();
        System.out.printf("Luong uoc tinh la: %.0f\n", nv.tinhLuong());
        System.out.println("--------------------------");
    }
}

    @Override
    public void sapXepTheoTen() {
        Collator collator = Collator.getInstance(new Locale("vi", "VN"));
        collator.setStrength(Collator.PRIMARY); 
        Collections.sort(dsNhanVien, new Comparator<NhanVien>() {
            @Override
            public int compare(NhanVien nv1, NhanVien nv2) {
                String[] arr1 = nv1.getThongTin().getHoTen().split("\\s+");
                String[] arr2 = nv2.getThongTin().getHoTen().split("\\s+");
                String tenCuoi1 = arr1[arr1.length - 1];
                String tenCuoi2 = arr2[arr2.length - 1];
                return collator.compare(tenCuoi1, tenCuoi2);
                }
            });

        System.out.println("Da sap xep nhan vien theo ten.");
        System.out.println("===== DANH SACH TEN NHAN VIEN DA SAP XEP =====");
        for (NhanVien nv : dsNhanVien) {
            System.out.println(nv.getThongTin().getHoTen());
        }
    }

    @Override
    public double tinhTongLuong() {
        double tong = 0;
        for (NhanVien nv : dsNhanVien) {
            tong += nv.tinhLuong(); 
        }
        return tong;
    }

 @Override
public void ReadData(Scanner sc, PhongBan pb) {
    System.out.print("Nhap so luong nhan vien muon them: ");
    int n;
    while (true) {
        try {
            n = Integer.parseInt(sc.nextLine());
            if (n > 0) break;
            System.out.print("Nhap so luong > 0: ");
        } catch (NumberFormatException e) {
            System.out.print("Nhap so luong hop le: ");
        }
    }

    for (int i = 0; i < n; i++) {
        System.out.println("\n--- Nhap nhan vien thu " + (i + 1) + " ---");
        int loai;
        while (true) {
            System.out.print("Chon loai nhan vien (1. Hop dong, 2. Bien che): ");
            try {
                loai = Integer.parseInt(sc.nextLine());
                if (loai == 1 || loai == 2) break;
                System.out.println("Vui long nhap 1 hoac 2!");
            } catch (NumberFormatException e) {
                System.out.println("Nhap so nguyen 1 hoac 2!");
            }
        }
        NhanVien nv;
        if (loai == 1) {
            nv = new NhanVienHD();
        } else { 
            nv = new NhanVienBC();
        }

        nv.Nhap(sc);
        pb.themNV(nv);
        themNV(nv);
    }
}


    @Override 
    public void WriteData(PhongBan pb) {
        System.out.println("====== DANH SACH NHAN VIEN PHONG: " + pb.getTenPB() + " =====");
        for (NhanVien nv : pb.getDsNhanVien()) {
            nv.Xuat(); 
            System.out.println("----------------------");
        } 
    } 
}

