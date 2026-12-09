public class SachGiaoKhoa extends Sach {
    private String tinhTrang;

    public SachGiaoKhoa(String maSach, String tenSach,
                        String nhaXuatBan, double donGia,
                        int soLuong, String tinhTrang) {
        super(maSach, tenSach, nhaXuatBan, donGia, soLuong);
        this.tinhTrang = tinhTrang;
    }

    @Override
    public String getLoaiSach() {
        return "Sach giao khoa";
    }

    @Override
    public double tinhThanhTien() {
        return donGia * soLuong;
    }

    @Override
    public void hienThi() {
        super.hienThi();
        System.out.println("Tinh trang: " + tinhTrang);
    }
}
