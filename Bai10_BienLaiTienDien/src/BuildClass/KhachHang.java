package BuildClass;

import java.util.Scanner;

public class KhachHang {
	protected String tenChuHo_132;
	protected int soNha_132;
	protected String maCongTo_132;

	public KhachHang() {

	}

	public KhachHang(String tenChuHo_132, int soNha_132, String maCongTo_132) {
		this.tenChuHo_132 = tenChuHo_132;
		this.soNha_132 = soNha_132;
		this.maCongTo_132 = maCongTo_132;
	}

	public void NhapThongTin(Scanner sc) {
		System.out.print("\tNhap ten chu ho: ");
		tenChuHo_132 = sc.nextLine();
		System.out.print("\tNhap so nha: ");
		soNha_132 = sc.nextInt();
		sc.nextLine();
		System.out.print("\tNhap ma cong to: ");
		maCongTo_132 = sc.nextLine();
	}

	public void HienThiThongTin() {
		System.out.println("\tTen chu ho: " + tenChuHo_132);
		System.out.println("\tSo nha: " + soNha_132);
		System.out.println("\tMa cong to: " + maCongTo_132);
	}
}
