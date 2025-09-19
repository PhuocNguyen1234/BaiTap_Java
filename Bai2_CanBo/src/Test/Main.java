package Test;
import java.util.Scanner;
import Class.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        QLCB qlcb = new QLCB();
        qlcb.NhapDanhSach(sc);
        System.out.println("Nhap vao can bo can tim: ");
        String name = sc.nextLine();
        qlcb.TimKiemCanBo(name);
        sc.close();
    }
}