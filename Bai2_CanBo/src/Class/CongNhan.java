package Class;
import java.util.Scanner;
public class CongNhan extends CanBo{
    private String bac_132;
    public CongNhan(){};
    public CongNhan(String hoTen, String ngaySinh, String gioiTinh, String diaChi,
                    String bac_132){
        super(hoTen, ngaySinh, gioiTinh, diaChi);
        this.bac_132 = bac_132;
    }
    public void NhapThongTin(Scanner sc) {
        super.NhapThongTin(sc);
        System.out.println("\tNhap vao bac_132: ");
        bac_132 = sc.nextLine();
    }
    public void HienThiThongTin(){
        super.HienThiThongTin();
        System.out.println("bac_132: "+bac_132);
    }
}
