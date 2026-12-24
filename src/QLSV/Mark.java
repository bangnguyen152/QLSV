package QLSV;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Mark {
    private String maSv;
    private final List<Subject> monList = new ArrayList<>();

    public Mark() {
    }

    public Mark(String maSv) {
        this.maSv = maSv;
    }

    public String getMaSv() {
        return maSv;
    }

    public void setMaSv(String maSv) {
        this.maSv = maSv;
    }

    public List<Subject> getMonList() {
        return Collections.unmodifiableList(monList);
    }

    public void addSubject(Subject subject) {
        if (subject != null) {
            monList.add(subject);
        }
    }

    public void nhapTT() {
        this.maSv = ConsoleUI.readNonEmpty("  Nhập mã SV: ");
        int soMon = ConsoleUI.readInt("  Nhập số môn đã ĐK (1-20): ", 1, 20);
        monList.clear();
        for (int i = 0; i < soMon; i++) {
            System.out.println("  -- Môn thứ " + (i + 1) + " --");
            Subject subject = new Subject();
            subject.nhapTT();
            monList.add(subject);
        }
    }

    public float GPA() {
        float weightedSum = 0.0f;
        int totalCredits = 0;
        for (Subject subject : monList) {
            weightedSum += subject.getDiem() * subject.getSoTC();
            totalCredits += subject.getSoTC();
        }
        return totalCredits == 0 ? 0.0f : weightedSum / totalCredits;
    }
}
