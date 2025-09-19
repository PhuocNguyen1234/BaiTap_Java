package Class;
import java.util.Scanner;
public class Bao extends TaiLieu{
    private String ngayPhatHanh_132;
    public Bao() {}
    public Bao(String maTaiLieu, String tenNXB, int soBanPhatHanh, String ngayPhatHanh_132) {
        super(maTaiLieu, tenNXB, soBanPhatHanh);
        this.ngayPhatHanh_132 = ngayPhatHanh_132;
    }
    public void NhapThongTin(Scanner sc){
        super.NhapThongTin(sc);
        System.out.print("\tNhap vao ngay phat hanh: ");
        ngayPhatHanh_132 = sc.nextLine();
        sc.nextLine();
    }
    public void HienThiThongTin(){
        super.HienThiThongTin();
        System.out.println("Ten tac gia: "+ngayPhatHanh_132);
    }
}
