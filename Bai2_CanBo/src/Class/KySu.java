package Class;
import java.util.Scanner;
public class KySu extends CanBo{
    private String nganhDaoTao_132;
    public KySu(){};
    public KySu(String hoTen, String ngaySinh, String gioiTinh, String diaChi,
                String nganhDaoTao_132){
        super(hoTen, ngaySinh, gioiTinh, diaChi);
        this.nganhDaoTao_132 = nganhDaoTao_132;
    }
    public void NhapThongTin(Scanner sc) {
        super.NhapThongTin(sc);
        System.out.print("Nganh dao tao: ");
        nganhDaoTao_132 = sc.nextLine();
    }
    public void HienThiThongTon(){
        super.HienThiThongTin();
        System.out.println("\tNganh dao tao: "+nganhDaoTao_132);
    }
}
