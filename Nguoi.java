import java.util.Scanner;

/**
 * Lop Nguoi quan ly thong tin ca nhan cua moi can bo giao vien
 */
public class Nguoi {
    protected String hoTen;
    protected String ngaySinh;
    protected String queQuan;

    // Constructor mac dinh
    public Nguoi() {
        this.hoTen = "";
        this.ngaySinh = "";
        this.queQuan = "";
    }

    // Constructor co tham so
    public Nguoi(String hoTen, String ngaySinh, String queQuan) {
        this.hoTen = hoTen;
        this.ngaySinh = ngaySinh;
        this.queQuan = queQuan;
    }

    // Phuong thuc nhap thong tin ca nhan
    public void nhapThongTin() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Nhap thong tin ca nhan:");
        System.out.print("Ho va ten: ");
        this.hoTen = scanner.nextLine();
        System.out.print("Ngay sinh (dd/mm/yyyy): ");
        this.ngaySinh = scanner.nextLine();
        System.out.print("Que quan: ");
        this.queQuan = scanner.nextLine();
    }

    // Phuong thuc hien thi thong tin ca nhan
    public void hienThiThongTin() {
        System.out.println("Ho va ten: " + hoTen);
        System.out.println("Ngay sinh: " + ngaySinh);
        System.out.println("Que quan: " + queQuan);
    }

    // Getter methods
    public String getHoTen() {
        return hoTen;
    }

    public String getNgaySinh() {
        return ngaySinh;
    }

    public String getQueQuan() {
        return queQuan;
    }

    // Setter methods
    public void setHoTen(String hoTen) {
        this.hoTen = hoTen;
    }

    public void setNgaySinh(String ngaySinh) {
        this.ngaySinh = ngaySinh;
    }

    public void setQueQuan(String queQuan) {
        this.queQuan = queQuan;
    }
}