import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<NhanVien> danhSach = new ArrayList<>();

        System.out.print("Nhap so luong nhan vien: ");
        int n = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < n; i++) {
            System.out.println("\n1. Nhan vien FullTime");
            System.out.println("2. Nhan vien PartTime");
            System.out.print("Chon loai: ");
            int loai = sc.nextInt();
            sc.nextLine();

            NhanVien nv;

            if (loai == 1) {
                nv = new NhanVienFullTime();
            } else {
                nv = new NhanVienPartTime();
            }

            nv.nhapThongTin();
            danhSach.add(nv);
        }

        System.out.println("\n===== DANH SACH NHAN VIEN =====");

        for (NhanVien nv : danhSach) {
            nv.hienThiThongTin();
            System.out.println("-------------------");
        }
    }
}