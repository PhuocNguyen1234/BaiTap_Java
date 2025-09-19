package Class;

import java.util.Scanner;

public class KhoiA extends ThiSinh {
	private String monMot_132;
	private String monHai_132;
	private String monBa_132;
	public KhoiA() {

	}
	public KhoiA(String monMot_132, String monHai_132, String monBa_132) {
		this.monMot_132 = monMot_132;
		this.monHai_132 = monHai_132;
		this.monBa_132 = monBa_132;
	}
	public void NhapThongTin(Scanner sc) {
		super.NhapThongTin(sc);
		System.out.print("\tNhap mon 1: ");
		monMot_132 = sc.nextLine();
		System.out.print("\tNhap mon 2: ");
		monHai_132 = sc.nextLine();
		System.out.print("\tNhap mon 3: ");
		monBa_132 = sc.nextLine();
	}
	public void HienThiThongTin() {
		super.HienThiThongTin();
		System.out.println("\tTo hop mon thi: " + monMot_132 + " - " + monHai_132 +
				" - " + monBa_132);
	}
}
