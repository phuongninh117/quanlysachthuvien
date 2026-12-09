import java.util.ArrayList;

public class DSSach {
    private ArrayList<Sach> danhSach = new ArrayList<>();

    public void themSach(Sach s) {
        danhSach.add(s);
    }

    public void hienThiDanhSach() {
        for (Sach s : danhSach) {
            System.out.println("\n----------------------");
            System.out.println("Loai sach: " + s.getLoaiSach());
            s.hienThi();
        }
    }

    public double tongTienSachGiaoKhoa() {
        double tong = 0;

        for (Sach s : danhSach) {
            if (s instanceof SachGiaoKhoa) {
                tong += s.tinhThanhTien();
            }
        }

        return tong;
    }

    public double tongTienSachThamKhao() {
        double tong = 0;

        for (Sach s : danhSach) {
            if (s instanceof SachThamKhao) {
                tong += s.tinhThanhTien();
            }
        }

        return tong;
    }

    public double tongTienTatCaSach() {
        double tong = 0;

        for (Sach s : danhSach) {
            tong += s.tinhThanhTien();
        }

        return tong;
    }

    public void thongKe() {
        System.out.println("\n===== THONG KE TONG TIEN =====");

        System.out.println("Tong tien sach giao khoa: "
                + tongTienSachGiaoKhoa());

        System.out.println("Tong tien sach tham khao: "
                + tongTienSachThamKhao());

        System.out.println("Tong tien tat ca sach: "
                + tongTienTatCaSach());
    }
}
