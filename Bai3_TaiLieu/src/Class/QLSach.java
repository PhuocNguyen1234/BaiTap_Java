package Class;
import java.util.ArrayList;
import java.util.Scanner;
public class QLSach {
    private ArrayList<TaiLieu> dstl_132;
    public QLSach(){
        dstl_132 = new ArrayList<>(10);
    }
    public void ThemTaiLieu(TaiLieu tl){
        dstl_132.add(tl);
    }
    public void NhapDanhSach(Scanner sc) {
        int chon;
        String stop;
        TaiLieu tl;
        do {
            System.out.println("Chon loai tai lieu can nhap");
            System.out.println("Lua chon: 1-Sach, 2-Bao, 3-Tap chi");
            chon = sc.nextInt();
            sc.nextLine();
            switch (chon) {
                case 1:
                    tl = new Sach();
                    break;
                case 2:
                    tl = new Bao();
                    break;
                default:
                    tl = new TapChi();
                    break;
            }
            tl.NhapThongTin(sc);
            ThemTaiLieu(tl);
            System.out.print("Ban co muon nhap tiep khong (c/k): ");
            stop = sc.nextLine();
        } while (stop.equals("c"));
    }
    public void TimKiemTheoMaTL(String ma){
        boolean timThay = false;
        for(TaiLieu tl: dstl_132){
            if(tl.getMaTaiLieu_132().equals(ma)){
                System.out.println("Da tim thay, thong tin chi tiet:");
                tl.HienThiThongTin();
                timThay = true;
            }
        }
        if(!timThay){
            System.out.println("Khong tim thay");
        }
    }
    public void TimKiemTheoLoaiTL(String loai){
        for(TaiLieu tl: dstl_132){
            if(loai.equals("Sach")&&(tl instanceof Sach)){
                tl.HienThiThongTin();
            } else if (loai.equals("Tap chi")&&(tl instanceof TapChi)) {
                tl.HienThiThongTin();
            }else if (loai.equals("Bao")&&(tl instanceof Bao)) {
                tl.HienThiThongTin();
            }
        }
    }
}
