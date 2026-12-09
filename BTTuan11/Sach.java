public abstract class Sach implements IThanhTien {
    protected String maSach;
    protected String tenSach;
    protected String nhaXuatBan;
    protected double donGia;
    protected int soLuong;

    public Sach(String maSach, String tenSach,
                String nhaXuatBan, double donGia, int soLuong) {
        this.maSach = maSach;
        this.tenSach = tenSach;
        this.nhaXuatBan = nhaXuatBan;
        this.donGia = donGia;
        this.soLuong = soLuong;
    }

    public String getMaSach() {
        return maSach;
    }

    public abstract String getLoaiSach();

    public void hienThi() {
        System.out.println("Ma sach: " + maSach);
        System.out.println("Ten sach: " + tenSach);
        System.out.println("Nha xuat ban: " + nhaXuatBan);
        System.out.println("Don gia: " + donGia);
        System.out.println("So luong: " + soLuong);
        System.out.println("Thanh tien: " + tinhThanhTien());
    }
}
