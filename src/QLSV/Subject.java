package QLSV;

public class Subject extends MonHoc {
    private float diem;
    private String tinhTrang;

    public Subject() {
    }

    public Subject(String maMH, String tenMh, int soTC, float diem) {
        super(maMH, tenMh, soTC);
        setDiem(diem);
    }

    public Subject(String maMH, String tenMh, int soTC, float diem, String tinhTrang) {
        super(maMH, tenMh, soTC);
        this.diem = diem;
        this.tinhTrang = tinhTrang;
    }

    public float getDiem() {
        return diem;
    }

    public void setDiem(float diem) {
        this.diem = diem;
        this.tinhTrang = (diem <= 4.0f) ? "Thi Lại" : "Qua Môn";
    }

    public String getTinhTrang() {
        return tinhTrang;
    }

    public void setTinhTrang(String tinhTrang) {
        this.tinhTrang = tinhTrang;
    }

    public void nhapTT() {
        this.maMH = ConsoleUI.readNonEmpty("    Mã môn học: ");
        this.tenMh = ConsoleUI.readNonEmpty("    Tên môn học: ");
        this.soTC = ConsoleUI.readInt("    Số tín chỉ (1-15): ", 1, 15);
        setDiem(ConsoleUI.readFloat("    Điểm (0.0 - 10.0): ", 0.0f, 10.0f));
    }
}
