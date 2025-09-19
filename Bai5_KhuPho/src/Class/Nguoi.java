package Class;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class Nguoi {
	private String hoTen_132;
	private Date ngaySinh_132;
	private String ngheNghiep_132;
	public Nguoi() {

	}
	public Nguoi(String hoTen_132, Date ngaySinh_132, String ngheNghiep_132) {
		this.hoTen_132 = hoTen_132;
		this.ngaySinh_132 = ngaySinh_132;
		this.ngheNghiep_132 = ngheNghiep_132;
	}
	public void NhapThongTin(Scanner sc) {
		System.out.print("\tNhap ho ten: ");
		hoTen_132 = sc.nextLine();
		System.out.print("\tNhap ngay sinh: ");
		String strDate = sc.nextLine();
		ngaySinh_132 = strToDate(strDate);
		System.out.print("\tNhap nghe nghiep: ");
		ngheNghiep_132 = sc.nextLine();
	}
	// ham thuc hien chuyen string sang date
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
		System.out.println("\tNgay sinh: " + dateToString(ngaySinh_132));
		System.out.println("\tNghe nghiep: " + ngheNghiep_132);
	}

	// ham chuyen dinh dang tu date sang String
	private String dateToString(Date date) {
		SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");

		String strDate = sdf.format(date);

		return strDate;
	}

	public Date getNgaySinh() {
		return ngaySinh_132;
	}
}
