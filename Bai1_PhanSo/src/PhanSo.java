import java.util.Scanner;
public class PhanSo {
    private int tuSo_132;
    private int mauSo_132;
    public PhanSo(){}
    public PhanSo(int tuSo_132, int mauSo_132){
        this.tuSo_132 = tuSo_132;
        this.mauSo_132 = mauSo_132;
    }
    public void Nhap(Scanner sc){
        int a;
        int b;
        do{
            System.out.print("Nhap vao tu so: ");
            a = sc.nextInt();
            System.out.print(("Nhap vao mau so: "));
            b = sc.nextInt();
            if(b==0){
                System.out.print("Ban phai nhap mau so khac 0. Nhap lai");
            }else{
                tuSo_132 = a;
                mauSo_132 = b;
            }
        } while(b==0);
    }
    public void Xuat(){
        if(tuSo_132*mauSo_132 < 0){
            System.out.println("-"+Math.abs(tuSo_132)+"/"+Math.abs(mauSo_132));
        }
        if(tuSo_132*mauSo_132 > 0 && mauSo_132 != 1){
            System.out.println(tuSo_132+"/"+mauSo_132);
        }
        if(mauSo_132 == 1){
            System.out.println(tuSo_132);
        }
        if(tuSo_132 == 0){
            System.out.println("0");
        }
    }
    public PhanSo CongPhanSo(PhanSo ps2){
        int a = tuSo_132*ps2.mauSo_132 + ps2.tuSo_132*mauSo_132;
        int b = mauSo_132*ps2.mauSo_132;
        return new PhanSo(a, b);
    }
    public PhanSo TruPhanSo(PhanSo ps2){
        int a = tuSo_132*ps2.mauSo_132 - mauSo_132*ps2.tuSo_132;
        int b = mauSo_132*ps2.tuSo_132;
        return new PhanSo(a, b);
    }
    public PhanSo NhanPhanSo(PhanSo ps2){
        int a = tuSo_132*ps2.tuSo_132;
        int b = mauSo_132*ps2.mauSo_132;
        return new PhanSo(a, b);
    }
    public PhanSo ChiaPhanSo(PhanSo ps2){
        int a = tuSo_132*ps2.mauSo_132;
        int b = mauSo_132*ps2.tuSo_132;
        return new PhanSo(a, b);
    }
    //Ham tim uoc so chung lon nhat
    private int TimUocSoChung(int a, int b){
        int r = a%b;
        while (r != 0){
            a = b;
            b = r;
            r = a%b;
        }
        return b;
    }
    //Kiem tra phan so toi gian
    public boolean KiemTraToiGian(){
        if(TimUocSoChung(tuSo_132, mauSo_132) == 1){
            return true;
        }
        return false;
    }
    //Toi gian phan so
    public void ToiGianPS(){
        int x = TimUocSoChung(tuSo_132, mauSo_132);
        tuSo_132/=x;
        mauSo_132/=x;
    }
}
