package Class;
import java.util.Date;
import java.util.Scanner;
public class HoDan extends Nguoi {
	private int soNguoi_132;
	private int soNha_132;
	private Nguoi[] list_132;
	public HoDan() {
		list_132 = new Nguoi[10];
	}
	public HoDan(String hoTen_132, Date ngaySinh_132, String ngheNghiep_132, int soNguoi_132, int soNha_132) {
		super(hoTen_132, ngaySinh_132, ngheNghiep_132);
		this.soNguoi_132 = soNguoi_132;
		this.soNha_132 = soNha_132;
	}
	public void NhapThongTin(Scanner sc) {
		System.out.print("\tNhap so nguoi: ");
		soNguoi_132 = sc.nextInt();
		sc.nextLine();
		System.out.print("\tNhap so nha: ");
		soNha_132 = sc.nextInt();
		sc.nextLine();
		System.out.println("\tNhap thong tin cho tung nguoi trong ho:");
		for (int i = 0; i < soNguoi_132; i++) {
			System.out.println("Nguoi thu " + (i + 1) + " la:");
			list_132[i] = new Nguoi();
			list_132[i].NhapThongTin(sc);
		}
	}
	public void HienThiThongTin() {
		System.out.println("\tSo nguoi: " + soNguoi_132);
		System.out.println("\tSo nha: " + soNha_132);
		System.out.println("\tThong tin cua tung nguoi trong gia dinh:");
		for (int i = 0; i < soNguoi_132; i++) {
			System.out.println("Nguoi thu " + (i + 1) + " la:");
			list_132[i].HienThiThongTin();
		}
	}
	public Nguoi[] getList() {
		return list_132;
	}
	public int getSoNguoi() {
		return soNguoi_132;
	}
}
