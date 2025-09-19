import java.util.Scanner;
import Class.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        KhachSan ql_132 = new KhachSan();

        ql_132.NhapDanhSach(sc);

        System.out.print("Nhap vao so CMND khach tro can tinh tien: ");
        int cmnd_132 = sc.nextInt();

        System.out.println("==> Tong tien la: " + ql_132.TinhTien(cmnd_132));

        sc.close();
    }
}