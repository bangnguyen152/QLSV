package QLSV;

public class Person {
    protected String hoTen;
    protected String ngaySinh;
    protected String diaChi;
    protected String soDt;
    protected String gioiTinh;

    public Person() {
    }

    public Person(String hoTen, String ngaySinh, String diaChi, String soDt, String gioiTinh) {
        this.hoTen = hoTen;
        this.ngaySinh = ngaySinh;
        this.diaChi = diaChi;
        this.soDt = soDt;
        this.gioiTinh = gioiTinh;
    }

    public String getHoTen() {
        return hoTen;
    }

    public void setHoTen(String hoTen) {
        this.hoTen = hoTen;
    }

    public String getNgaySinh() {
        return ngaySinh;
    }

    public void setNgaySinh(String ngaySinh) {
        this.ngaySinh = ngaySinh;
    }

    public String getDiaChi() {
        return diaChi;
    }

    public void setDiaChi(String diaChi) {
        this.diaChi = diaChi;
    }

    public String getSoDt() {
        return soDt;
    }

    public void setSoDt(String soDt) {
        this.soDt = soDt;
    }

    public String getGioiTinh() {
        return gioiTinh;
    }

    public void setGioiTinh(String gioiTinh) {
        this.gioiTinh = gioiTinh;
    }

    public void nhapTT() {
        this.hoTen = ConsoleUI.readNonEmpty("  Họ tên: ");
        this.ngaySinh = ConsoleUI.readNonEmpty("  Ngày sinh (dd/MM/yyyy): ");
        this.diaChi = ConsoleUI.readNonEmpty("  Địa chỉ: ");
        this.gioiTinh = ConsoleUI.readNonEmpty("  Giới tính: ");
        this.soDt = ConsoleUI.readNonEmpty("  Số ĐT: ");
    }
}
