package QLSV;

public class Teacher extends Person {
    private String maGV;
    private String khoa;

    public Teacher() {
    }

    public Teacher(String maGV, String hoTen, String ngaySinh, String diaChi, String soDt, String gioiTinh, String khoa) {
        super(hoTen, ngaySinh, diaChi, soDt, gioiTinh);
        this.maGV = maGV;
        this.khoa = khoa;
    }

    public String getMaGV() {
        return maGV;
    }

    public void setMaGV(String maGV) {
        this.maGV = maGV;
    }

    public String getKhoa() {
        return khoa;
    }

    public void setKhoa(String khoa) {
        this.khoa = khoa;
    }

    @Override
    public void nhapTT() {
        this.maGV = ConsoleUI.readNonEmpty("  Mã GV: ");
        this.khoa = ConsoleUI.readNonEmpty("  Khoa: ");
        super.nhapTT();
    }
}
