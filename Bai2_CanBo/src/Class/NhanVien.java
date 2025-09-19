package Class;
import java.util.Scanner;
public class NhanVien extends CanBo{
    private String congViec;
    public NhanVien(){};
    public NhanVien(String hoTen, String ngaySinh, String gioiTinh, String diaChi,
                    String congViec){
        super(hoTen, ngaySinh, gioiTinh, diaChi);
        this.congViec = congViec;
    }
    public void NhapThongTin(Scanner sc){
        super.NhapThongTin(sc);
        System.out.print("\tNhap vao cong viec");
        congViec = sc.nextLine();
    }
    public void HienThiThongTin(){
        super.HienThiThongTin();
        System.out.println("Cong viec: "+congViec);
    }
}
