package Class;
import java.util.Scanner;
public class HocSinh extends Nguoi {
	private String lop_132;
	private String khoaHoc_132;
	private String kyHoc_132;
	public HocSinh() {}
	public HocSinh(String hoTen_132, String lop_132, String khoaHoc_132,
				   String kyHoc_132) {
		this.hoTen_132 = hoTen_132;
		this.lop_132 = lop_132;
		this.khoaHoc_132 = khoaHoc_132;
		this.kyHoc_132 = kyHoc_132;
	}
	public void NhapThongTin(Scanner sc) {
		super.NhapThongTin(sc);
		System.out.print("\tNhap lop: ");
		lop_132 = sc.nextLine();
		System.out.print("\tNhap khoa hoc: ");
		khoaHoc_132 = sc.nextLine();
		System.out.print("\tNhap ky hoc: ");
		kyHoc_132 = sc.nextLine();
	}
	public void HienThiThongTin() {
		super.HienThiThongTin();
		System.out.println("\tLop: " + lop_132);
		System.out.println("\tKhoa hoc: " + khoaHoc_132);
		System.out.println("\tKy hoc: " + kyHoc_132);
	}
	public String getLop_132() {
		return lop_132;
	}
}
