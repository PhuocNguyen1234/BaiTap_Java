package Class;
import java.util.Date;
import java.util.Scanner;
public class KhachTro extends Nguoi {
	private int soNgayTro_132;
	private String loaiPhong_132;
	private double giaPhong_132;
	public KhachTro() {

	}
	public KhachTro(String hoTen_132, Date ngaySinh_132, int CMND_132,
					String loaiPhong_132, double giaPhong_132) {
		this.hoTen_132 = hoTen_132;
		this.CMND_132 = CMND_132;
		this.soNgayTro_132 = soNgayTro_132;
		this.loaiPhong_132 = loaiPhong_132;
		this.giaPhong_132 = giaPhong_132;
	}
	public void NhapThongTin(Scanner sc) {
		super.NhapThongTin(sc);
		System.out.print("\tNhap so ngay tro: ");
		soNgayTro_132 = sc.nextInt();
		sc.nextLine();
		System.out.print("\tNhap loai phong: ");
		loaiPhong_132 = sc.nextLine();
		System.out.print("\tNhap gia phong: ");
		giaPhong_132 = sc.nextDouble();
		sc.nextLine();
	}
	public void HienThiThongTin() {
		super.HienThiThongTin();
		System.out.println("\tSo ngay tro: " + soNgayTro_132);
		System.out.println("\tLoai phong: " + loaiPhong_132);
		System.out.println("\tGia phong: " + giaPhong_132);
	}
	public int getSoNgayTro_132() {
		return soNgayTro_132;
	}
	public double getGiaPhong_132() {
		return giaPhong_132;
	}
}
