public interface IQuanLySanPham {
    void nhapSP();
    void xuatSP();
    void xoaSP(String maSP);
    SanPham timSP(String maSP);
    double tinhTongTonKho(); 
    void thongKe();
    void readData();
    void writeData();
}