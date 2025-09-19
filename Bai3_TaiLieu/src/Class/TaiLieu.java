package Class;
import java.util.Scanner;
public class TaiLieu {
    private String maTaiLieu_132;
    private String tenNXB_132;
    private int soBanPhatHanh_132;
    public TaiLieu(){};
    public TaiLieu(String maTaiLieu_132, String tenNXB_132, int soBanPhatHanh_132) {
        this.maTaiLieu_132 = maTaiLieu_132;
        this.tenNXB_132 = tenNXB_132;
        this.soBanPhatHanh_132 = soBanPhatHanh_132;
    }
    public void NhapThongTin(Scanner sc){
        System.out.print("\tNhap ma tai lieu: ");
        maTaiLieu_132 = sc.nextLine();
        System.out.print("\tNhap ten NXB: ");
        tenNXB_132 = sc.nextLine();
        System.out.print("\tNhap so ban phat hanh: ");
        soBanPhatHanh_132 = sc.nextInt();
        sc.nextLine();
    }
    public void HienThiThongTin(){
        System.out.println("\tMa tai lieu: "+maTaiLieu_132);
        System.out.println("\tTen NXB: "+tenNXB_132);
        System.out.println("\tSo ban phat hanh: "+soBanPhatHanh_132);
    }
    public String getMaTaiLieu_132(){
        return this.maTaiLieu_132;
    }
}
