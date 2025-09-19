package Class;
import java.util.ArrayList;
import java.util.Scanner;
public class QLHS {
	private ArrayList<HocSinh> dshs_132;
	public QLHS() {
		dshs_132 = new ArrayList<HocSinh>(10);
	}
	public void themHS(HocSinh hs_132) {
		dshs_132.add(hs_132);
	}
	public void NhapDanhSachHS(Scanner sc) {
		HocSinh hs_132;
		System.out.println("Nhap vao so luong hoc sinh ");
		int n_132 = sc.nextInt();
		System.out.println("Nhap thong tin cho hoc sinh trong danh sach:");
		for (int i_132 = 0; i_132 < n_132; i_132++) {
			System.out.println("\tHoc sinh thu " + (i_132 + 1) + " la:");
			sc.nextLine();
			hs_132 = new HocSinh();
			hs_132.NhapThongTin(sc);

			themHS(hs_132);
		}
	}
	public void HienThiDanhSach() {
		int n_132 = dshs_132.size();
		for (int i_132 = 0; i_132 < n_132; i_132++) {
			System.out.println("\tHoc sinh thu " + (i_132 + 1) + " la:");
			dshs_132.get(i_132).HienThiThongTin();
		}
	}
	public void TimKiemThongTin(int nam, String que) {
		for (HocSinh hs_132 : dshs_132) {
			if ((hs_132.getNgaySinh_132().getYear() + 1900 == nam) && (que.equals(hs_132.getQueQuan_132()))) {
				hs_132.HienThiThongTin();
			}
		}
	}
	public void TimKiemThongTin(String lop) {
		for (HocSinh hs_132 : dshs_132) {
			if (lop.equals(hs_132.getLop_132())) {
				hs_132.HienThiThongTin();
			}
		}
	}
}
