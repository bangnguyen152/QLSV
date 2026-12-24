package QLSV;

public class MonHoc {
    protected String maMH;
    protected String tenMh;
    protected int soTC;

    public MonHoc() {
    }

    public MonHoc(String maMH, String tenMh, int soTC) {
        this.maMH = maMH;
        this.tenMh = tenMh;
        this.soTC = soTC;
    }

    public String getMaMH() {
        return maMH;
    }

    public void setMaMH(String maMH) {
        this.maMH = maMH;
    }

    public String getTenMh() {
        return tenMh;
    }

    public void setTenMH(String tenMh) {
        this.tenMh = tenMh;
    }

    public int getSoTC() {
        return soTC;
    }

    public void setSoTC(int soTC) {
        this.soTC = soTC;
    }

    public void nhapTTMon() {
        this.maMH = ConsoleUI.readNonEmpty("  Mã môn học: ");
        this.tenMh = ConsoleUI.readNonEmpty("  Tên môn học: ");
        this.soTC = ConsoleUI.readInt("  Số tín chỉ (1-15): ", 1, 15);
    }
}
