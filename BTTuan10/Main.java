import java.util.Scanner;

public class Main {
    static Scanner sc = new Scanner(System.in);
    static DSSach ds = new DSSach();

    public static String nhapChuoi(String thongBao) {
        System.out.print(thongBao);
        return sc.nextLine();
    }

    public static double nhapDouble(String thongBao) {
        System.out.print(thongBao);
        return Double.parseDouble(sc.nextLine());
    }

    public static int nhapInt(String thongBao) {
        System.out.print(thongBao);
        return Integer.parseInt(sc.nextLine());
    }

    // Nhap thong tin sach
    public static Sach nhapSach() {
        System.out.println("\n1. Sach giao khoa");
        System.out.println("2. Sach tham khao");

        int loai = nhapInt("Chon loai sach: ");

        String ma = nhapChuoi("Nhap ma sach: ");
        String ten = nhapChuoi("Nhap ten sach: ");
        String nxb = nhapChuoi("Nhap nha xuat ban: ");
        double gia = nhapDouble("Nhap don gia: ");
        int sl = nhapInt("Nhap so luong: ");

        if (loai == 1) {
            return new SachGiaoKhoa(ma, ten, nxb, gia, sl);
        } else if (loai == 2) {
            return new SachThamKhao(ma, ten, nxb, gia, sl);
        } else {
            System.out.println("Loai sach khong hop le!");
            return null;
        }
    }

    public static void main(String[] args) {
        int chon;

        do {
            System.out.println("\n========== QUAN LY SACH THU VIEN ==========");
            System.out.println("1. Them sach");
            System.out.println("2. Xoa sach");
            System.out.println("3. Cap nhat sach");
            System.out.println("4. Hien thi danh sach");
            System.out.println("5. Thong ke theo loai sach");
            System.out.println("0. Thoat");

            chon = nhapInt("Nhap lua chon: ");

            switch (chon) {
                case 1:
                    Sach s = nhapSach();
                    if (s != null) {
                        ds.themSach(s);
                    }
                    break;

                case 2:
                    String maXoa = nhapChuoi("Nhap ma sach can xoa: ");
                    ds.xoaSach(maXoa);
                    break;

                case 3:
                    String maSua = nhapChuoi("Nhap ma sach can sua: ");
                    String ten = nhapChuoi("Nhap ten sach moi: ");
                    String nxb = nhapChuoi("Nhap nha xuat ban moi: ");
                    double gia = nhapDouble("Nhap don gia moi: ");
                    int sl = nhapInt("Nhap so luong moi: ");

                    ds.capNhatSach(maSua, ten, nxb, gia, sl);
                    break;

                case 4:
                    ds.hienThiDanhSach();
                    break;

                case 5:
                    ds.thongKe();
                    break;

                case 0:
                    System.out.println("Ket thuc chuong trinh!");
                    break;

                default:
                    System.out.println("Lua chon khong hop le!");
            }

        } while (chon != 0);
    }
}
