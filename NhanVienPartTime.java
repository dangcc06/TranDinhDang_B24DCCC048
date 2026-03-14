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