import java.util.Scanner;
import Class.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        QLSach qls_132 = new QLSach();
        qls_132.NhapDanhSach(sc);
        System.out.println("Nhap vao loai tai lieu can tim: ");
        String loai_132 = sc.nextLine();
        qls_132.TimKiemTheoLoaiTL(loai_132);
        System.out.println("Nhap vao ma tai lieu can tim: ");
        String ma_132 = sc.nextLine();
        qls_132.TimKiemTheoMaTL(ma_132);
        sc.close();
    }
}