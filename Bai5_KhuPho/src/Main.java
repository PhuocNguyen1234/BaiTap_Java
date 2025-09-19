import java.util.Scanner;
import Class.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        KhuPho qlkp_132 = new KhuPho();

        qlkp_132.NhapDanhSach(sc);

        System.out.println("Danh sach ho dan co nguoi 80 tuoi la:");
        qlkp_132.TimKiemThongTin();
    }
}