import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        PhanSo ps1_132 = new PhanSo();
        PhanSo ps2_132 = new PhanSo();
        PhanSo psTinh_132 = new PhanSo();
        System.out.println("Nhap vao phan so thu 1 ");
        ps1_132.Nhap(sc);
        System.out.println("Nhap vao phan so thu 2 ");
        ps2_132.Nhap(sc);
        System.out.println("Hai phan so da nhap la ");
        System.out.print("Phan so 1: ");
        ps1_132.Xuat();
        System.out.print("Phan so 2: ");
        ps2_132.Xuat();
        sc.close();
        System.out.println("Thuc hien cac phep toan");
        //Cong phan so
        psTinh_132 = ps1_132.CongPhanSo(ps2_132);
        psTinh_132.ToiGianPS();
        System.out.print("Tong hai phan so la: ");
        psTinh_132.Xuat();
        //Nhan phan so
        psTinh_132 = ps1_132.NhanPhanSo(ps2_132);
        psTinh_132.ToiGianPS();
        System.out.print("Tich hai phan so la: ");
        psTinh_132.Xuat();
        //Tru phan so
        psTinh_132 = ps1_132.TruPhanSo(ps2_132);
        psTinh_132.ToiGianPS();
        System.out.print("Hieu hai phan so la: ");
        psTinh_132.Xuat();
        //Chia phan so
        psTinh_132 = ps1_132.ChiaPhanSo(ps2_132);
        psTinh_132.ToiGianPS();
        System.out.print("Thuong hai phan so la: ");
        psTinh_132.Xuat();
    }
}