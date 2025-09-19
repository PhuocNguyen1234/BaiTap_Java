package BuildClass;

import java.util.Scanner;

public class BienLai extends KhachHang {
	private int chiSoMoi_132;
	private int chiSoCu_132;
	private double tien_132;

	public BienLai() {

	}

	public BienLai(int chiSoMoi_132, int chiSoCu_132, double tien_132) {
		this.chiSoMoi_132 = chiSoMoi_132;
		this.chiSoCu_132 = chiSoCu_132;
		this.tien_132 = tien_132;
	}

	public BienLai(String tenChuHo_132, int chiSoMoi_132,
				   int chiSoCu_132, double tien_132) {
		this.tenChuHo_132 = tenChuHo_132;
		this.chiSoMoi_132 = chiSoMoi_132;
		this.chiSoCu_132 = chiSoCu_132;
		this.tien_132 = tien_132;
	}


	public void NhapThongTin(Scanner sc) {
		super.NhapThongTin(sc);
		System.out.print("\tNhap chi so moi: ");
		chiSoMoi_132 = sc.nextInt();
		sc.nextLine();
		System.out.print("\tNhap chi so cu: ");
		chiSoCu_132 = sc.nextInt();
		sc.nextLine();
		tien_132 = (chiSoMoi_132 - chiSoCu_132) * 750;
	}

	public void HienThiThongTin() {
		super.HienThiThongTin();
		System.out.println("\tChi so moi: " + chiSoMoi_132);
		System.out.println("\tChi so cu: " + chiSoCu_132);
		System.out.println("\tTien: : " + tien_132);
	}
}
