import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class QuanLySanPham implements IQuanLySanPham {
    private List<SanPham> danhSachSP;
    private final Scanner scanner = new Scanner(System.in);

    public QuanLySanPham() {
        this.danhSachSP = new ArrayList<>();
    }

    @Override
    public void nhapSP() {
        System.out.println("\n--- NHAP SAN PHAM MOI ---");
        System.out.println("1. Đien Thoai | 2. Laptop | 0. Huy");
        System.out.print("Chon loai san pham: ");
        int choice = scanner.nextInt();
        scanner.nextLine();

        SanPham sp = null;
        if (choice == 1) {
            sp = new DienThoai();
        } else if (choice == 2) {
            sp = new Laptop();
        } else {
            System.out.println("Huy bo nhap.");
            return;
        }

        sp.nhap();
        danhSachSP.add(sp);
        System.out.println(" Them san pham thanh cong!");
    }

    @Override
    public void xuatSP() {
        if (danhSachSP.isEmpty()) {
            System.out.println("Danh sach san pham trong.");
            return;
        }
        System.out.println("\n--- DANH SACH SAN PHAM ---");
        for (SanPham sp : danhSachSP) {
            sp.xuat();
        }
    }

    @Override
    public SanPham timSP(String maSP) {
        for (SanPham sp : danhSachSP) {
            if (sp.getMaSP().equalsIgnoreCase(maSP)) {
                return sp;
            }
        }
        return null;
    }

    @Override
    public void xoaSP(String maSP) {
        SanPham sp = timSP(maSP);
        if (sp != null) {
            danhSachSP.remove(sp);
            System.out.println(" Xoa san pham co ma " + maSP + " thanh cong.");
        } else {
            System.out.println(" Khong tim thay san pham co ma " + maSP + ".");
        }
    }

    @Override
    public double tinhTongTonKho() {
        double tongGiaTri = 0;
        for (SanPham sp : danhSachSP) {
            tongGiaTri += sp.getGiaBan();
        }
        return tongGiaTri;
    }

    @Override
    public void thongKe() {
        long countDT = danhSachSP.stream().filter(s -> s instanceof DienThoai).count();
        long countLT = danhSachSP.size() - countDT;
        System.out.println("\n--- THONG KE ---");
        System.out.println("Tong so san pham: " + danhSachSP.size());
        System.out.println(" - So luong Dien Thoai: " + countDT);
        System.out.println(" - So luong Laptop: " + countLT);
        System.out.printf(" - Tong gia tri ton kho (Gia Ban): %.0f\n", tinhTongTonKho());
    }

   
    @Override
    public void readData() {}

    @Override
    public void writeData() {}
}