public class Main {
    public static void main(String[] args) {

        DSSach ds = new DSSach();

        ds.themSach(new SachGiaoKhoa(
                "SGK01", "Toan 12", "NXB Giao Duc",
                20000, 10, "Moi"));

        ds.themSach(new SachGiaoKhoa(
                "SGK02", "Van 12", "NXB Giao Duc",
                30000, 5, "Cu"));

        ds.themSach(new SachThamKhao(
                "STK01", "Lap trinh Java", "NXB Tre",
                50000, 4, 10000));

        ds.themSach(new SachThamKhao(
                "STK02", "Co so du lieu", "NXB Tre",
                60000, 3, 15000));

        System.out.println("===== DANH SACH TAT CA SACH =====");
        ds.hienThiDanhSach();

        ds.thongKe();
    }
}
