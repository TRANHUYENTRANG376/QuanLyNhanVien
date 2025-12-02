
public interface IQuanLyNhanVien {
    void themNV(NhanVien nv);
    boolean tonTaiMaNV(String ma);
    boolean tonTaiSoCC(String socc);
    NhanVien timKiemNV(String tenNV);
    PhongBan timKiemTheoPB(String tenPB);
    void hienThiNhanVienTheoPB(String tenPB);
    boolean capNhatTheoNV(String maNV, String maPBMoi, String tenPBMoi);
    boolean xoaNV(String maNV);
    boolean locNV(String loaiNV);
    void xuatDS();
    void sapXepTheoTen();
    double tinhTongLuong();
}
