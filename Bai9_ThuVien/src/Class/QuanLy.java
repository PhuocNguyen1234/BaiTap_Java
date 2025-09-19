package Class;

import java.util.ArrayList;
import java.util.Scanner;

public class QuanLy {
	private ArrayList<TheMuon> ds_132;
	public QuanLy() {
		ds_132 = new ArrayList<TheMuon>(10);
	}
	public void ThemTheMuon(TheMuon theMuon_132) {
		ds_132.add(theMuon_132);
	}
	public void NhapDanhSach(Scanner sc) {
		TheMuon theMuon_132;
		System.out.print("Nhap vao so luong the muon: ");
		int n = sc.nextInt();
		sc.nextLine();
		System.out.println("Nhap vao danh sach:");
		for (int i = 0; i < n; i++) {
			System.out.println("The muon thu " + (i + 1) + " la:");
			theMuon_132 = new TheMuon();
			theMuon_132.NhapThongTin(sc);
			ThemTheMuon(theMuon_132);
		}
	}
	public void HienThiDanhSachTraCuoiThang() {
		for (TheMuon the : ds_132) {
			if (the.getHanTra_132().getDate() == 31 || the.getHanTra_132().getDate() == 30) {
				the.HienThiThongTin();
			}
		}
	}
}
