package Class;
import java.util.ArrayList;
import java.util.Date;
import java.util.Scanner;
public class KhuPho {
	private ArrayList<HoDan> dshd_132;
	public KhuPho() {
		dshd_132 = new ArrayList<HoDan>(10);
	}
	public void ThemHoDan(HoDan hoDan_132) {
		dshd_132.add(hoDan_132);
	}
	public void NhapDanhSach(Scanner sc) {
		HoDan hoDan_132;
		System.out.print("Nhap vao so ho dan: ");
		int soHoDan_132 = sc.nextInt();
		sc.nextLine();
		System.out.println("Nhap vao thong tin cho tung ho dan:");
		for (int i_132 = 0; i_132 < soHoDan_132; i_132++) {
			System.out.println("Ho dan thu " + (i_132 + 1) + " la:");
			hoDan_132 = new HoDan();
			hoDan_132.NhapThongTin(sc);
			ThemHoDan(hoDan_132);
		}
	}
	public void HienThiDanhSach() {
		int n_132 = dshd_132.size();

		for (int i_132 = 0; i_132 < n_132; i_132++) {
			System.out.println("Ho dan thu " + (i_132 + 1) + " la:");
			dshd_132.get(i_132).HienThiThongTin();
		}
	}
	public void TimKiemThongTin() {
		// lay ra duoc nam hien tai
		Date now = new Date();
		int namHienTai = now.getYear() + 1900;
		Nguoi[] dstv_132 = null;
		for (HoDan hoDan_132 : dshd_132) {
			dstv_132 = hoDan_132.getList();
			for (int i_132 = 0; i_132 < hoDan_132.getSoNguoi(); i_132++) {
				if (namHienTai - (dstv_132[i_132].getNgaySinh().getYear() + 1900) == 80) {
					hoDan_132.HienThiThongTin();
				}
			}
		}
	}
}
