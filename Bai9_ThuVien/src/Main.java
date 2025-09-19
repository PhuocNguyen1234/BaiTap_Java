import java.util.Scanner;
import Class.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        QuanLy ql_132 = new QuanLy();

        ql_132.NhapDanhSach(sc);

        System.out.println("Danh sach sinh vien tra sach vao cuoi thang:");
        ql_132.HienThiDanhSachTraCuoiThang();

        sc.close();
    }
}