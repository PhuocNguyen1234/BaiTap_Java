package Class;
import java.util.Scanner;
public class Nguoi {
	protected String hoTen_132;
	protected String ngaySinh_132;
	protected String queQuan_132;
	public Nguoi() {}
	public Nguoi(String hoTen_132, String ngaySinh_132, String queQuan_132) {
		this.hoTen_132 = hoTen_132;
		this.ngaySinh_132 = ngaySinh_132;
		this.queQuan_132 = queQuan_132;
	}
	public void NhapThongTin(Scanner sc) {
		System.out.print("\tNhap ho ten: ");
		hoTen_132 = sc.nextLine();
		System.out.print("\tNhap ngay sinh: ");
		ngaySinh_132 = sc.nextLine();
		System.out.print("\tNhap que quan: ");
		queQuan_132 = sc.nextLine();
	}
	public void HienThiThongTin() {
		System.out.println("\tHo ten: " + hoTen_132);
		System.out.println("\tNgay sinh: " + ngaySinh_132);
		System.out.println("\tQue quan: " + queQuan_132);
	}
}
