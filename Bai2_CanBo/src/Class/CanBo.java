package Class;
import java.util.Scanner;
public class CanBo {
    private String hoTen_132;
    private String ngaySinh_132;
    private String gioiTinh_132;
    private String diaChi_132;
    public CanBo(){};
    public CanBo(String hoTen_132, String ngaySinh_132, String gioiTinh_132,
                 String diaChi_132){
        this.hoTen_132 = hoTen_132;
        this.ngaySinh_132 = ngaySinh_132;
        this.gioiTinh_132 = gioiTinh_132;
        this.diaChi_132 = diaChi_132;
    }
    public void NhapThongTin(Scanner sc){
        System.out.print("Nhap ho ten: ");
        hoTen_132 = sc.nextLine();
        System.out.print("Nhap ngay sinh: ");
        ngaySinh_132 = sc.nextLine();
        System.out.print("Nhap gioi tinh: ");
        gioiTinh_132 = sc.nextLine();
        System.out.print("Nhap dia chi: ");
        diaChi_132 = sc.nextLine();
    }
    public void HienThiThongTin(){
        System.out.println("\tHo ten: "+hoTen_132);
        System.out.println("\tNgay sinh: "+ngaySinh_132);
        System.out.println("\tGioi tinh: "+gioiTinh_132);
        System.out.println("\tDia chi: "+diaChi_132);
    }
    public String gethoTen_132(){
        return this.hoTen_132;
    }
}
