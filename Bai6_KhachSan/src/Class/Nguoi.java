package Class;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;
public class Nguoi {
	protected String hoTen_132;
	protected Date ngaySinh_132;
	protected int CMND_132;
	public Nguoi() {}
	public Nguoi(String hoTen_132, Date ngaySinh_132, int CMND_132) {
		this.hoTen_132 = hoTen_132;
		this.ngaySinh_132 = ngaySinh_132;
		this.CMND_132 = CMND_132;
	}
	
	public void NhapThongTin(Scanner sc) {
		System.out.print("\tNhap ho ten: ");
		hoTen_132 = sc.nextLine();
		System.out.print("\tNhap ngay sinh: ");
		String strDate = sc.nextLine();
		ngaySinh_132 = strToDate(strDate);
		System.out.print("\tNhap CMND: ");
		CMND_132 = sc.nextInt();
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
		System.out.println("\tCMND_132: " + CMND_132);
	}

	public int getCMND_132() {
		return CMND_132;
	}
}
