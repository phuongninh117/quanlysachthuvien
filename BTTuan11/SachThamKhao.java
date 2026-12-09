public class SachThamKhao extends Sach {
    private double thue;

    public SachThamKhao(String maSach, String tenSach,
                        String nhaXuatBan, double donGia,
                        int soLuong, double thue) {
        super(maSach, tenSach, nhaXuatBan, donGia, soLuong);
        this.thue = thue;
    }

    @Override
    public String getLoaiSach() {
        return "Sach tham khao";
    }

    @Override
    public void hienThi() {
        super.hienThi();
        System.out.println("Thue: " + thue);
    }

    @Override
    public double tinhThanhTien() {
        return donGia * soLuong + thue;
    }

}
