package Class;
import java.util.Scanner;
public class SinhVien {
	protected String hoTen_132;
	protected String maSV_132;
	protected String ngaySinh_132;
	protected String lop_132;

	public SinhVien() {}
	public SinhVien(String hoTen_132, String maSV_132, String ngaySinh_132, String lop_132) {
		this.hoTen_132 = hoTen_132;
		this.maSV_132 = maSV_132;
		this.ngaySinh_132 = ngaySinh_132;
		this.lop_132 = lop_132;
	}
	public void NhapThongTin(Scanner sc) {
		System.out.print("\tNhap ho ten: ");
		hoTen_132 = sc.nextLine();
		System.out.print("\tNhap ma sinh vien: ");
		maSV_132 = sc.nextLine();
		System.out.print("\tNhap ngay sinh: ");
		ngaySinh_132 = sc.nextLine();
		System.out.print("\tNhap lop: ");
		lop_132 = sc.nextLine();
	}
	public void HienThiThongTin() {
		System.out.println("\tHo ten: " + hoTen_132);
		System.out.println("\tNgay sinh: " + ngaySinh_132);
		System.out.println("\tMa sinh vien: " + maSV_132);
		System.out.println("\tLop: " + lop_132);
	}
}
