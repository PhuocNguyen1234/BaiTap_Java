package BuildClass;

import java.util.ArrayList;
import java.util.Scanner;

public class QuanLy {
	private ArrayList<BienLai> ds_132;

	public QuanLy() {
		ds_132 = new ArrayList<BienLai>(10);
	}

	public void ThemBienLai(BienLai bienLai_132) {
		ds_132.add(bienLai_132);
	}

	public void NhapDanhSach(Scanner sc) {
		BienLai bienLai_132;
		System.out.print("Nhap vao so luong bien lai: ");
		int n_132 = sc.nextInt();
		sc.nextLine();
		System.out.println("Nhap vao danh sach bien lai:");
		for (int i_132 = 0; i_132 < n_132; i_132++) {
			System.out.println("Bien lai thu " + (i_132 + 1) + " la:");
			bienLai_132 = new BienLai();
			bienLai_132.NhapThongTin(sc);

			ThemBienLai(bienLai_132);
		}
	}

	public void HienThiDanhSach() {
		for (int i_132 = 0; i_132 < ds_132.size(); i_132++) {
			System.out.println("Bien lai thu " + (i_132 + 1) + " la:");
			ds_132.get(i_132).HienThiThongTin();
			System.out.println();
		}
	}
}
