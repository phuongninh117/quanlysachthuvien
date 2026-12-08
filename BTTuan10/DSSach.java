import java.util.ArrayList;

public class DSSach {
    private ArrayList<Sach> ds = new ArrayList<>();

    // Them sach
    public void themSach(Sach s) {
        if (timSach(s.getMaSach()) != null) {
            System.out.println("Ma sach da ton tai!");
            return;
        }

        ds.add(s);
        System.out.println("Them sach thanh cong!");
    }

    // Tim sach theo ma
    public Sach timSach(String maSach) {
        for (Sach s : ds) {
            if (s.getMaSach().equalsIgnoreCase(maSach)) {
                return s;
            }
        }
        return null;
    }

    // Xoa sach
    public void xoaSach(String maSach) {
        Sach s = timSach(maSach);

        if (s != null) {
            ds.remove(s);
            System.out.println("Xoa sach thanh cong!");
        } else {
            System.out.println("Khong tim thay sach!");
        }
    }

    // Cap nhat sach
    public void capNhatSach(String maSach, String tenSach,
                            String nhaXuatBan, double donGia, int soLuong) {
        Sach s = timSach(maSach);

        if (s != null) {
            s.setTenSach(tenSach);
            s.setNhaXuatBan(nhaXuatBan);
            s.setDonGia(donGia);
            s.setSoLuong(soLuong);

            System.out.println("Cap nhat thanh cong!");
        } else {
            System.out.println("Khong tim thay sach!");
        }
    }

    // Xuat danh sach
    public void hienThiDanhSach() {
        if (ds.isEmpty()) {
            System.out.println("Danh sach rong!");
            return;
        }

        for (Sach s : ds) {
            s.xuat();
        }
    }

    // Thong ke theo loai sach
    public void thongKe() {
        int demSGK = 0;
        int demSTK = 0;

        double tongTienSGK = 0;
        double tongTienSTK = 0;

        for (Sach s : ds) {
            if (s instanceof SachGiaoKhoa) {
                demSGK++;
                tongTienSGK += s.tinhThanhTien();
            } else if (s instanceof SachThamKhao) {
                demSTK++;
                tongTienSTK += s.tinhThanhTien();
            }
        }

        System.out.println("\n===== THONG KE SACH =====");
        System.out.println("So sach giao khoa: " + demSGK);
        System.out.println("Tong tien sach giao khoa: " + tongTienSGK);

        System.out.println("So sach tham khao: " + demSTK);
        System.out.println("Tong tien sach tham khao: " + tongTienSTK);

        System.out.println("Tong so sach: " + ds.size());
    }
}