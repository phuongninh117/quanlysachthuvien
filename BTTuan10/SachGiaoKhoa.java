public class SachGiaoKhoa extends Sach {

    public SachGiaoKhoa(String maSach, String tenSach,
                        String nhaXuatBan, double donGia, int soLuong) {
        super(maSach, tenSach, nhaXuatBan, donGia, soLuong);
    }

    @Override
    public double tinhThanhTien() {
        return donGia * soLuong;
    }

    @Override
    public void xuat() {
        System.out.println("\n--- SACH GIAO KHOA ---");
        super.xuat();
    }
}
