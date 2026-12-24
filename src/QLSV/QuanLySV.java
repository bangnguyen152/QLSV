package QLSV;

import java.util.ArrayList;
import java.util.List;

public class QuanLySV {
    private final List<SinhVien> arrSinhVien = new ArrayList<>();

    public QuanLySV() {
    }

    public SinhVien findById(String maSV) {
        if (maSV == null) {
            return null;
        }
        for (SinhVien sv : arrSinhVien) {
            if (maSV.equalsIgnoreCase(sv.getMaSV())) {
                return sv;
            }
        }
        return null;
    }

    public void add() {
        String maSV = ConsoleUI.readNonEmpty("  Mã sinh viên: ");
        if (findById(maSV) != null) {
            ConsoleUI.printWarning("Mã sinh viên '" + maSV + "' đã tồn tại!");
            return;
        }
        String hoTen = ConsoleUI.readNonEmpty("  Họ tên: ");
        String lop = ConsoleUI.readNonEmpty("  Lớp: ");
        String ngaySinh = ConsoleUI.readNonEmpty("  Ngày sinh (dd/MM/yyyy): ");
        String diaChi = ConsoleUI.readNonEmpty("  Địa chỉ: ");
        String soDt = ConsoleUI.readNonEmpty("  Số ĐT: ");
        String gioiTinh = ConsoleUI.readNonEmpty("  Giới tính: ");

        arrSinhVien.add(new SinhVien(maSV, hoTen, lop, ngaySinh, diaChi, soDt, gioiTinh));
        ConsoleUI.printSuccess("Đã thêm sinh viên " + hoTen + " (" + maSV + ").");
    }

    public void edit(String maSV) {
        SinhVien sv = findById(maSV);
        if (sv == null) {
            ConsoleUI.printWarning("Không tìm thấy sinh viên có mã '" + maSV + "'.");
            return;
        }
        System.out.println("  Cập nhật thông tin cho: " + sv.getHoTen() + " (" + sv.getMaSV() + ")");
        sv.setHoTen(ConsoleUI.readNonEmpty("  Họ tên mới: "));
        sv.setLop(ConsoleUI.readNonEmpty("  Lớp mới: "));
        sv.setNgaySinh(ConsoleUI.readNonEmpty("  Ngày sinh mới (dd/MM/yyyy): "));
        sv.setDiaChi(ConsoleUI.readNonEmpty("  Địa chỉ mới: "));
        sv.setGioiTinh(ConsoleUI.readNonEmpty("  Giới tính mới: "));
        sv.setSoDt(ConsoleUI.readNonEmpty("  Số ĐT mới: "));
        ConsoleUI.printSuccess("Đã cập nhật hồ sơ sinh viên " + sv.getMaSV() + ".");
    }

    public void delete(String maSV) {
        SinhVien sv = findById(maSV);
        if (sv == null) {
            ConsoleUI.printWarning("Không tìm thấy sinh viên có mã '" + maSV + "'.");
            return;
        }
        arrSinhVien.remove(sv);
        ConsoleUI.printSuccess("Đã xoá sinh viên " + sv.getHoTen() + " (" + sv.getMaSV() + ").");
    }

    public void show() {
        if (arrSinhVien.isEmpty()) {
            ConsoleUI.printWarning("Danh sách sinh viên đang trống.");
            return;
        }
        ConsoleUI.printDivider(106);
        System.out.printf("%-10s | %-20s | %-10s | %-12s | %-18s | %-9s | %-12s%n",
                "Mã SV", "Họ Tên", "Lớp", "Ngày Sinh", "Địa Chỉ", "Giới Tính", "SĐT");
        ConsoleUI.printDivider(106);
        for (SinhVien sv : arrSinhVien) {
            System.out.printf("%-10s | %-20s | %-10s | %-12s | %-18s | %-9s | %-12s%n",
                    sv.getMaSV(), sv.getHoTen(), sv.getLop(), sv.getNgaySinh(),
                    sv.getDiaChi(), sv.getGioiTinh(), sv.getSoDt());
        }
        ConsoleUI.printDivider(106);
        System.out.println("Tổng số: " + arrSinhVien.size() + " sinh viên.");
    }

    public String nhapMaSV() {
        return ConsoleUI.readNonEmpty("  Nhập mã sinh viên: ");
    }

    public List<SinhVien> getArrSinhVien() {
        return arrSinhVien;
    }
}
