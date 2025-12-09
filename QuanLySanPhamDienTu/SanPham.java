import java.util.Date;
import java.util.Scanner;

public abstract class SanPham {
    protected String maSP;
    protected String tenSP;
    protected Date ngaySX;
    protected double giaBan;
    protected static final Scanner scanner = new Scanner(System.in);

    public SanPham() {
        this.ngaySX = new Date(); 
    }

  
    public SanPham(String maSP, String tenSP, double giaBan) {
        this.maSP = maSP;
        this.tenSP = tenSP;
        this.ngaySX = new Date();
        this.giaBan = giaBan;
    }

    public void nhap() {
        System.out.print("Nhap ma san pham: ");
        maSP = scanner.nextLine();
        System.out.print("Nhap ten san pham: ");
        tenSP = scanner.nextLine();
        System.out.print("Nhap gia ban: ");
        giaBan = scanner.nextDouble();
        scanner.nextLine(); 
    }

    public void xuat() {
        System.out.printf("Ma: %s, Ten: %s, Gia Ban: %.0f, Ngay SX: %s", 
            maSP, tenSP, giaBan, ngaySX.toString());
    }

    public abstract double tinhThue();
    public abstract double tinhGiaVon();

   
    public String getMaSP() {
        return maSP;
    }

    public double getGiaBan() {
        return giaBan;
    }
}