package Class;
import java.util.ArrayList;
import java.util.Scanner;
public class TuyenSinh {
	private ArrayList<ThiSinh> dsts_132;
	public TuyenSinh() {
		dsts_132 = new ArrayList<ThiSinh>(10);
	}
	public void ThemThiSinh(ThiSinh ts_132) {
		dsts_132.add(ts_132);
	}
	public void NhapDanhSach(Scanner sc) {
		ThiSinh ts_132;
		int chon_132;
		System.out.print("Nhap vao so luong thi sinh: ");
		int n_132 = sc.nextInt();
		sc.nextLine();
		for (int i_132 = 0; i_132 < n_132; i_132++) {
			System.out.println("Thi sinh thuoc khoi nao (1-KhoiA; 2-KhoiB; 3-KhoiC): ");
			chon_132 = sc.nextInt();

			switch (chon_132) {
			case 1:
				ts_132 = new KhoiA("Toan", "Ly", "Hoa");
				break;
			case 2:
				ts_132 = new KhoiB("Toan", "Hoa", "Sinh");
				break;
			case 3:
				ts_132 = new KhoiC("Van", "Su", "Dia");
				break;
			default:
				ts_132 = new KhoiA("Toan", "Ly", "Hoa");
				break;
			}
			ts_132.NhapThongTin(sc);
			ThemThiSinh(ts_132);
		}
	}
	public void HienThiDanhSach() {
		int n_132 = dsts_132.size();
		for (int i_132 = 0; i_132 < n_132; i_132++) {
			System.out.println("Thi sinh thu " + (i_132 + 1) + " la:");
			dsts_132.get(i_132).HienThiThongTin();
		}
	}
	public void TimKiemThiSinh(int soBaoDanh) {
		for (ThiSinh ts_132 : dsts_132) {
			if (ts_132.getSoBD_132() == soBaoDanh) {
				ts_132.HienThiThongTin();
			}
		}
	}
}
