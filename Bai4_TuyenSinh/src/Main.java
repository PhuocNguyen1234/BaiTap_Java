import java.util.Scanner;
import Class.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        TuyenSinh dsTuyenSinh_132 = new TuyenSinh();
        System.out.println("Nhap vao danh sach thi sinh ");
        dsTuyenSinh_132.NhapDanhSach(sc);

        System.out.println("Danh sach thi sinh du thi:");
        dsTuyenSinh_132.HienThiDanhSach();
        System.out.print("Nhap so bao danh can tim: ");
        int soBaoDanh_132 = sc.nextInt();
        sc.nextLine();
        dsTuyenSinh_132.TimKiemThiSinh(soBaoDanh_132);
        sc.close();
    }
}