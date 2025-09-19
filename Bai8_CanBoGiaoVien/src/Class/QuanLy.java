package Class;
import java.util.ArrayList;
import java.util.Scanner;
public class QuanLy {
	private ArrayList<CBGV> ds_132;
	public QuanLy() {
		ds_132 = new ArrayList<CBGV>(10);
	}
	public void ThemCBGV(CBGV canBo_132) {
		ds_132.add(canBo_132);
	}
	public void NhapDanhSach(Scanner sc) {
		CBGV canBo_132;
		System.out.print("Nhap vao so luong can bo: ");
		int n_132 = sc.nextInt();
		sc.nextLine();
		System.out.println("Nhap vao danh sach:");
		for (int i_132 = 0; i_132 < n_132; i_132++) {
			System.out.println("Can bo thu " + (i_132 + 1) + " la:");
			canBo_132 = new CBGV();
			canBo_132.NhapThongTin(sc);
			ThemCBGV(canBo_132);
		}
	}
	public void HienThiDanhSach() {
		for (CBGV cb_132 : ds_132) {
			cb_132.HienThiThongTin();
		}
	}
	public void TimKiem(double luong_132) {
		for (CBGV cb_132 : ds_132) {
			if (cb_132.getLuongThucLinh_132() >= luong_132) {
				cb_132.HienThiThongTin();
			}
		}
	}
}
