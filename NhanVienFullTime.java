public class NhanVienFullTime extends NhanVien {
    private double heSoLuong;

    @Override
    public void nhapThongTin() {
        super.nhapThongTin();
        System.out.print("Nhap he so luong: ");
        heSoLuong = sc.nextDouble();
        sc.nextLine();
    }

    @Override
    public void hienThiThongTin() {
        super.hienThiThongTin();
        System.out.println("He so luong: " + heSoLuong);
        System.out.println("Luong: " + tinhLuong());
    }

    @Override
    public double tinhLuong() {
        return luongCoBan * heSoLuong;
    }
}