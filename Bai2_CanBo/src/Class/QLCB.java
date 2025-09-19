package Class;
import java.util.ArrayList;
import java.util.Scanner;
public class QLCB {
    private ArrayList<CanBo> dscb_132;
    public QLCB(){
        dscb_132 = new ArrayList<>(10);
    }
    public void ThemCanBo(CanBo cb_132){
        dscb_132.add(cb_132);
    }
    public void NhapDanhSach(Scanner sc){
        CanBo cb_132 = new CanBo();
        System.out.print("Nhap vao so luong can bo: ");
        int n = sc.nextInt();
        sc.nextLine();
        for(int i=0; i<n; i++){
            System.out.println("Lan nhap thu: "+(i+1));
            System.out.println("Lua chon: 1-Ky su, 2-Nhan vien, 3-Cong nhan");
            int chon = sc.nextInt();
            sc.nextLine();
            switch (chon){
                case 1:
                    cb_132 = new KySu();
                    break;
                case 2:
                    cb_132 = new NhanVien();
                    break;
                default:
                    cb_132 = new CongNhan();
                    break;
            }
            cb_132.NhapThongTin(sc);
            this.ThemCanBo(cb_132);
        }
    }
    public void TimKiemCanBo(String hoTen){
        boolean timThay = false;
        for(CanBo cb: dscb_132){
            if(hoTen.equals(cb.gethoTen_132())){
                System.out.println("Da tim thay, thong tin chi tiet:");
                cb.HienThiThongTin();
                timThay = true;
            }
        }
        if(!timThay){
            System.out.println("Khong tim thay");
        }
    }
}
