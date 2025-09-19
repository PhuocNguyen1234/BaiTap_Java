package Class;
import java.util.Scanner;
public class TapChi extends TaiLieu{
    private int soBanPhatHanh_132;
    private int thangPhatHanh_132;
    public TapChi() {}
    public TapChi(String maTaiLieu, String tenNXB, int soBanPhatHanh, int soBanPhatHanh_132, int thangPhatHanh_132) {
        super(maTaiLieu, tenNXB, soBanPhatHanh);
        this.soBanPhatHanh_132 = soBanPhatHanh_132;
        this.thangPhatHanh_132 = thangPhatHanh_132;
    }
    public void NhapThongTin(Scanner sc){
        super.NhapThongTin(sc);
        System.out.print("\tNhap vao so phat hanh: ");
        soBanPhatHanh_132= sc.nextInt();
        System.out.print("\tNhap vao thang phat hanh: ");
        thangPhatHanh_132 = sc.nextInt();
        sc.nextLine();
    }
    public void HienThiThongTin(){
        super.HienThiThongTin();
        System.out.println("Ten tac gia: "+soBanPhatHanh_132);
        System.out.println("So trang: "+thangPhatHanh_132);
    }
}
