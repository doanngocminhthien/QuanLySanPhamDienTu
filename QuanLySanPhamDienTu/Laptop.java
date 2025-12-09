public class Laptop extends SanPham {
    private String chipCPU;
    private String oCung;
    private double kichThuocMH;

 

    @Override
    public void nhap() {
        super.nhap();
        System.out.print("Nhap chip CPU: ");
        chipCPU = scanner.nextLine();
        System.out.print("Nhap o cung: ");
        oCung = scanner.nextLine();
        System.out.print("Nhap kich thuoc man hinh (inch): ");
        kichThuocMH = scanner.nextDouble();
        scanner.nextLine();
    }

    @Override
    public void xuat() {
        super.xuat();
        System.out.printf(", CPU: %s, O Cung: %s, Man hinh: %.1f inch, Thue: %.0f\n", 
            chipCPU, oCung, kichThuocMH, tinhThue());
    }

    @Override
    public double tinhThue() {
        
        return giaBan * 0.08;
    }

    @Override
    public double tinhGiaVon() {
     
        return giaBan / 1.4;
    }
}