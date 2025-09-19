import java.util.ArrayList;
import java.util.Scanner;

/**
 * Lop Main de quan ly danh sach can bo giao vien
 */
public class QuanLyLuongCBGV {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<CBGV> danhSachCBGV = new ArrayList<>();

        System.out.println("=== QUAN LY LUONG CAN BO GIAO VIEN ===");
        System.out.print("Nhap so luong can bo giao vien: ");
        int soLuong = scanner.nextInt();
        scanner.nextLine(); // Doc dong enter con lai

        // Nhap thong tin cho tung can bo giao vien
        for (int i = 0; i < soLuong; i++) {
            System.out.println("\nNhap thong tin can bo giao vien thu " + (i + 1) + ":");
            CBGV cbgv = new CBGV();
            cbgv.nhapThongTin();
            danhSachCBGV.add(cbgv);
        }

        // Hien thi danh sach tat ca can bo giao vien
        System.out.println("\n=== DANH SACH TAT CA CAN BO GIAO VIEN ===");
        for (int i = 0; i < danhSachCBGV.size(); i++) {
            System.out.println("Can bo giao vien thu " + (i + 1) + ":");
            danhSachCBGV.get(i).hienThiThongTin();
        }

        // Loc va hien thi danh sach can bo co luong thuc linh >= 8 trieu
        System.out.println("\n=== DANH SACH CAN BO CO LUONG THUC LINH >= 8 TRIEU ===");
        ArrayList<CBGV> danhSachLuongCao = locCBGVLuongCao(danhSachCBGV, 8000000);

        if (danhSachLuongCao.isEmpty()) {
            System.out.println("Khong co can bo nao co luong thuc linh >= 8 trieu.");
        } else {
            System.out.println("Co " + danhSachLuongCao.size() + " can bo co luong thuc linh >= 8 trieu:");
            for (int i = 0; i < danhSachLuongCao.size(); i++) {
                System.out.println("Can bo thu " + (i + 1) + ":");
                danhSachLuongCao.get(i).hienThiThongTin();
            }
        }

        scanner.close();
    }

    /**
     * Phuong thuc loc danh sach can bo giao vien co luong thuc linh >= muc luong
     * chi dinh
     * 
     * @param danhSach Danh sach can bo giao vien
     * @param mucLuong Muc luong toi thieu de loc
     * @return Danh sach can bo giao vien co luong >= mucLuong
     */
    public static ArrayList<CBGV> locCBGVLuongCao(ArrayList<CBGV> danhSach, double mucLuong) {
        ArrayList<CBGV> ketQua = new ArrayList<>();
        for (CBGV cbgv : danhSach) {
            if (cbgv.tinhLuongThucLinh() >= mucLuong) {
                ketQua.add(cbgv);
            }
        }
        return ketQua;
    }
}