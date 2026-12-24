package QLSV;

public class DangKiMonHoc {
    private String maSV;
    private String maMH;
    private String maGV;

    public DangKiMonHoc() {
    }

    public DangKiMonHoc(String maSV, String maMH, String maGV) {
        this.maSV = maSV;
        this.maMH = maMH;
        this.maGV = maGV;
    }

    public String getMaSV() {
        return maSV;
    }

    public void setMaSV(String maSV) {
        this.maSV = maSV;
    }

    public String getMaMH() {
        return maMH;
    }

    public void setMaMH(String maMH) {
        this.maMH = maMH;
    }

    public String getMaGV() {
        return maGV;
    }

    public void setMaGV(String maGV) {
        this.maGV = maGV;
    }

    public void DKi() {
        this.maSV = ConsoleUI.readNonEmpty("  Nhập mã SV: ");
        this.maMH = ConsoleUI.readNonEmpty("  Nhập mã MH: ");
        this.maGV = ConsoleUI.readNonEmpty("  Nhập mã GV: ");
    }
}
