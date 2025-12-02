import java.util.Scanner;

public interface IReadWrite {
    public String FileName="NHANVIEN.txt";
    public void ReadData(Scanner sc, PhongBan pb);
    public void WriteData(PhongBan pb);
}
