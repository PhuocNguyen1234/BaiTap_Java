import java.util.Scanner;
import Class.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        QLHS list_132=new QLHS();

        list_132.NhapDanhSachHS(sc);

        System.out.println("Nhung hoc sinh sinh nam 1985 va que Thai Nguyen la:");
        list_132.TimKiemThongTin(1985, "Thai Nguyen");

        System.out.println("Nhung hoc sinh hoc lop 10A1 la");
        list_132.TimKiemThongTin("10A1");

        sc.close();
    }
}