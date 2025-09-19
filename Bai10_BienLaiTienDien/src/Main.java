import BuildClass.QuanLy;

import java.util.Scanner;
import BuildClass.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        QuanLy ql_132 = new QuanLy();
        ql_132.NhapDanhSach(sc);

        System.out.println("Danh sach bien lai cua cac ho gia dinh la:");
        ql_132.HienThiDanhSach();

        sc.close();
    }
}