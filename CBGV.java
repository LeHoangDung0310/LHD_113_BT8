import java.util.Scanner;
import java.text.DecimalFormat;

/**
 * Lop CBGV (Can Bo Giao Vien) ke thua tu lop Nguoi
 */
public class CBGV extends Nguoi {
    private double luongCung;
    private double thuong;
    private double phat;

    // Constructor mac dinh
    public CBGV() {
        super();
        this.luongCung = 0;
        this.thuong = 0;
        this.phat = 0;
    }

    // Constructor co tham so
    public CBGV(String hoTen, String ngaySinh, String queQuan, double luongCung, double thuong, double phat) {
        super(hoTen, ngaySinh, queQuan);
        this.luongCung = luongCung;
        this.thuong = thuong;
        this.phat = phat;
    }

    // Phuong thuc nhap thong tin ca nhan va luong
    @Override
    public void nhapThongTin() {
        Scanner scanner = new Scanner(System.in);
        super.nhapThongTin(); // Goi phuong thuc nhap thong tin ca nhan tu lop cha
        System.out.println("Nhap thong tin luong:");
        System.out.print("Luong cung (VND): ");
        this.luongCung = scanner.nextDouble();
        System.out.print("Thuong (VND): ");
        this.thuong = scanner.nextDouble();
        System.out.print("Phat (VND): ");
        this.phat = scanner.nextDouble();
    }

    // Phuong thuc hien thi thong tin ca nhan va luong
    @Override
    public void hienThiThongTin() {
        DecimalFormat df = new DecimalFormat("#,###");
        System.out.println("----------------------------------------");
        super.hienThiThongTin(); // Goi phuong thuc hien thi thong tin ca nhan tu lop cha
        System.out.println("Luong cung: " + df.format(luongCung) + " VND");
        System.out.println("Thuong: " + df.format(thuong) + " VND");
        System.out.println("Phat: " + df.format(phat) + " VND");
        System.out.println("Luong thuc linh: " + df.format(tinhLuongThucLinh()) + " VND");
        System.out.println("----------------------------------------");
    }

    // Phuong thuc tinh luong thuc linh
    // Cong thuc: Luong thuc linh = Luong cung + thuong - phat
    public double tinhLuongThucLinh() {
        return luongCung + thuong - phat;
    }

    // Getter methods
    public double getLuongCung() {
        return luongCung;
    }

    public double getThuong() {
        return thuong;
    }

    public double getPhat() {
        return phat;
    }

    // Setter methods
    public void setLuongCung(double luongCung) {
        this.luongCung = luongCung;
    }

    public void setThuong(double thuong) {
        this.thuong = thuong;
    }

    public void setPhat(double phat) {
        this.phat = phat;
    }
}