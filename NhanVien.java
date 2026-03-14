import java.util.Scanner;

public class NhanVien {
    protected String maNV;
    protected String hoTen;
    protected double luongCoBan;

    Scanner sc = new Scanner(System.in);

    public void nhapThongTin() {
        System.out.print("Nhap ma NV: ");
        maNV = sc.nextLine();

        System.out.print("Nhap ho ten: ");
        hoTen = sc.nextLine();

        System.out.print("Nhap luong co ban: ");
        luongCoBan = sc.nextDouble();
        sc.nextLine();
    }

    public void hienThiThongTin() {
        System.out.println("Ma NV: " + maNV);
        System.out.println("Ho ten: " + hoTen);
        System.out.println("Luong co ban: " + luongCoBan);
    }

    public double tinhLuong() {
        return 0;
    }
    public class NhanVienPartTime extends NhanVien {
    private int soGioLam;
    private double luongMoiGio;

    @Override
    public void nhapThongTin() {
        super.nhapThongTin();
        System.out.print("Nhap so gio lam: ");
        soGioLam = sc.nextInt();

        System.out.print("Nhap luong moi gio: ");
        luongMoiGio = sc.nextDouble();
        sc.nextLine();
    }

    @Override
    public void hienThiThongTin() {
        super.hienThiThongTin();
        System.out.println("So gio lam: " + soGioLam);
        System.out.println("Luong moi gio: " + luongMoiGio);
        System.out.println("Luong: " + tinhLuong());
    }

    @Override
    public double tinhLuong() {
        return soGioLam * luongMoiGio;
    }
    }
    
}
