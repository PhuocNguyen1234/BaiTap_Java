package Class;
import java.util.Scanner;
public class ThiSinh {
	private int soBD_132;
	private String hoTen_132;
	private String diaChi_132;
	private String dienUuTien_132;
	public ThiSinh() {}
	public ThiSinh(int soBD_132, String hoTen_132, String diaChi_132, String dienUuTien_132) {
		this.soBD_132 = soBD_132;
		this.hoTen_132 = hoTen_132;
		this.diaChi_132 = diaChi_132;
		this.dienUuTien_132 = dienUuTien_132;
	}
	public void NhapThongTin(Scanner sc) {
		System.out.print("\tNhap so bao danh: ");
		soBD_132 = sc.nextInt();
		sc.nextLine();
		System.out.print("\tNhap ho ten: ");
		hoTen_132 = sc.nextLine();
		System.out.print("\tNhap dia chi: ");
		diaChi_132 = sc.nextLine();
		System.out.print("\tNhap dien uu tien: ");
		dienUuTien_132 = sc.nextLine();
	}
	public void HienThiThongTin() {
		System.out.println("\tSo bao danh: " + soBD_132);
		System.out.println("\tHo ten: " + hoTen_132);
		System.out.println("\tDia chi: " + diaChi_132);
		System.out.println("\tDien uu tien: " + dienUuTien_132);
	}
	public int getSoBD_132() {
		return soBD_132;
	}
}
