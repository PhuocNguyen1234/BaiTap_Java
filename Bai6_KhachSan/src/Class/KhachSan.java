package Class;

import java.util.ArrayList;
import java.util.Scanner;

public class KhachSan {
	private ArrayList<KhachTro> ds_132;
	public KhachSan() {
		ds_132 = new ArrayList<KhachTro>(10);
	}
	public void ThemKhachTro(KhachTro kt_132) {
		ds_132.add(kt_132);
	}
	public void NhapDanhSach(Scanner sc) {
		KhachTro khach_132;
		System.out.print("Nhap vao so luong khach: ");
		int n = sc.nextInt();
		sc.nextLine();
		System.out.println("Nhap vao thong tin khach tro:");
		for (int i_132 = 0; i_132 < n; i_132++) {
			System.out.println("Khach tro thu " + (i_132 + 1) + " la:");
			khach_132 = new KhachTro();
			khach_132.NhapThongTin(sc);
			ThemKhachTro(khach_132);
		}
	}
	public void HienThiDanhSach() {
		for (KhachTro khach_132 : ds_132) {
			khach_132.HienThiThongTin();
		}
	}
	public double TinhTien(int CMND_132) {
		double tien_132 = 0;

		for (KhachTro khach_132 : ds_132) {
			if (khach_132.getCMND_132() == CMND_132) {
				tien_132 = khach_132.getSoNgayTro_132() * khach_132.getGiaPhong_132();
			}
		}
		return tien_132;
	}
}
