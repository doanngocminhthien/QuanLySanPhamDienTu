public class DienThoai extends SanPham {
    private String heDieuHanh;
    private int ram;
    private int cameraMP;

    

    @Override
    public void nhap() {
        super.nhap();
        System.out.print("Nhap HDH: ");
        heDieuHanh = scanner.nextLine();
        System.out.print("Nhap RAM (GB): ");
        ram = scanner.nextInt();
        System.out.print("Nhap Camera (MP): ");
        cameraMP = scanner.nextInt();
        scanner.nextLine();
    }

    @Override
    public void xuat() {
        super.xuat();
        System.out.printf(", HDH: %s, RAM: %dGB, Camera: %dMP, Thue: %.0f\n", 
            heDieuHanh, ram, cameraMP, tinhThue());
    }

    @Override
    public double tinhThue() {
       
        return giaBan * 0.10;
    }

    @Override
    public double tinhGiaVon() {
        
        return giaBan / 1.5;
    }
}