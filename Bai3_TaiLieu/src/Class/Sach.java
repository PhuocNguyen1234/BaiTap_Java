package Class;
import java.util.Scanner;
public class Sach extends TaiLieu{
    private String tacGia_132;
    private int soTrang_132;
    public Sach() {}
    public Sach(String maTaiLieu, String tenNXB, int soBanPhatHanh, String tacGia_132, int soTrang_132) {
        super(maTaiLieu, tenNXB, soBanPhatHanh);
        this.tacGia_132 = tacGia_132;
        this.soTrang_132 = soTrang_132;
    }
    public void NhapThongTin(Scanner sc){
        super.NhapThongTin(sc);
        System.out.print("\tNhap vao ten tac gia: ");
        tacGia_132 = sc.nextLine();
        System.out.print("\tNhap vao so trang: ");
        soTrang_132 = sc.nextInt();
        sc.nextLine();
    }
    public void HienThiThongTin(){
        super.HienThiThongTin();
        System.out.println("Ten tac gia: "+tacGia_132);
        System.out.println("So trang: "+soTrang_132);
    }
}
