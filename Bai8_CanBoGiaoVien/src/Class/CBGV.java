package Class;
import java.util.Scanner;
public class CBGV extends Nguoi {
	private double luongCung_132;
	private double thuong_132;
	private double phat_132;
	private double luongThucLinh_132;
	public CBGV() {}
	public void NhapThongTin(Scanner sc) {
		super.NhapThongTin(sc);
		System.out.print("\tNhap luong cung: ");
		luongCung_132 = sc.nextDouble();
		sc.nextLine();
		System.out.print("\tNhap thuong: ");
		thuong_132 = sc.nextDouble();
		sc.nextLine();
		System.out.print("\tNhap phat: ");
		phat_132 = sc.nextDouble();
		sc.nextLine();
		luongThucLinh_132 = luongCung_132 + thuong_132 - phat_132;
	}
	public void HienThiThongTin() {
		super.HienThiThongTin();
		System.out.println("\tLuong cung: " + luongCung_132);
		System.out.println("\tThuong: " + thuong_132);
		System.out.println("\tPhat: " + phat_132);
		System.out.println("\tLuong thuc linh: " + luongThucLinh_132);
	}
	public double getLuongThucLinh_132() {
		return luongThucLinh_132;
	}
}
