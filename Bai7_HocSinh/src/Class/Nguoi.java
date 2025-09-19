package Class;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;
public class Nguoi {
	protected String hoTen_132;
	protected Date ngaySinh_132;
	protected String queQuan_132;
	public Nguoi() {}
	public Nguoi(String hoTen_132, Date ngaySinh_132, String queQuan_132) {
		this.hoTen_132 = hoTen_132;
		this.ngaySinh_132 = ngaySinh_132;
		this.queQuan_132 = queQuan_132;
	}
	public void NhapThongTin(Scanner sc) {
		System.out.print("\tNhap ho ten: ");
		hoTen_132 = sc.nextLine();
		System.out.print("\tNhap ngay sinh: ");
		String strDate = sc.nextLine();
		ngaySinh_132 = strToDate(strDate);
		System.out.print("\tNhap que quan: ");
		queQuan_132 = sc.nextLine();
	}
	private Date strToDate(String strDate) {
		Date date = null;
		SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
		try {
			date = sdf.parse(strDate);
		} catch (ParseException e) {
			System.out.println("Loi dinh dang ngay thang!");
		}
		return date;
	}
	public void HienThiThongTin() {
		System.out.println("\tHo ten: " + hoTen_132);
		System.out.println("\tNgay sinh: " + ngaySinh_132);
		System.out.println("\tQue quan: " + queQuan_132);
	}
	public String getQueQuan_132() {
		return queQuan_132;
	}
	public Date getNgaySinh_132() {
		return ngaySinh_132;
	}
}
