import java.util.Scanner;

public class Main 
{
    public static void main(String[] args)
    {
        QuanLySanPham manager = new QuanLySanPham();
        Scanner scanner = new Scanner(System.in);
        int choice;

        do 
        {
            System.out.println("\n========== MENU QUAN LY SAN PHAM ==========");
            System.out.println("1. Nhap san pham moi");
            System.out.println("2. Hien thi danh sach san pham");
            System.out.println("3. Tim kiem san pham theo ma");
            System.out.println("4. Xoa san pham theo ma");
            System.out.println("5. Thong ke tong quan");
            System.out.println("0. Thoat chuong trinh");
            System.out.print("Chon chuc nang: ");
            
            try 
            {
                choice = scanner.nextInt();
                scanner.nextLine();

                switch (choice) 
                {
                    case 1:
                        manager.nhapSP();
                        break;
                    case 2:
                        manager.xuatSP();
                        break;
                    case 3:
                        System.out.print("Nhap ma san pham can tim: ");
                        String findCode = scanner.nextLine();
                        SanPham foundSP = manager.timSP(findCode);
                        if (foundSP != null) {
                            System.out.println("Đa tim thay san pham:");
                            foundSP.xuat();
                        } else {
                            System.out.println("Khong tim thay san pham nay.");
                        }
                        break;
                    case 4:
                        System.out.print("Nhap ma san pham can xoa: ");
                        String deleteCode = scanner.nextLine();
                        manager.xoaSP(deleteCode);
                        break;
                    case 5:
                        manager.thongKe();
                        break;
                    case 0:
                        System.out.println("Dang thoat chuong trinh. Tam biet!");
                        break;
                    default:
                        System.out.println("Lua chon khong hop le. Vui long chon lai.");
                }
            } catch (java.util.InputMismatchException e) 
            {
                System.out.println("Loi: Đau vao khong hop le. Vui long nhap so.");
                scanner.nextLine(); 
                choice = -1;
            }

        } while (choice != 0);
        
        scanner.close();
    }
}
