package QLSV;

import java.util.ArrayList;
import java.util.List;

public class Main {
    private static final List<Mark> markList = new ArrayList<>();
    private static final List<DangKiMonHoc> registrationList = new ArrayList<>();
    private static final List<Teacher> teacherList = new ArrayList<>();
    private static final List<MonHoc> courseList = new ArrayList<>();
    private static final QuanLySV quanLySV = new QuanLySV();

    public static void main(String[] args) {
        boolean running = true;
        while (running) {
            showMenu();
            int choice = ConsoleUI.readInt("Chọn chức năng (0-13): ", 0, 13);
            switch (choice) {
                case 1 -> addNewStudentOrTeacher();
                case 2 -> editProfile();
                case 3 -> deleteStudent();
                case 4 -> {
                    ConsoleUI.printSection("Danh sách Sinh viên");
                    quanLySV.show();
                }
                case 5 -> showProfileTeacher();
                case 6 -> insertMark();
                case 7 -> checkByIdStudent();
                case 8 -> checkByIdSubject();
                case 9 -> listPassOrFail();
                case 10 -> checkHocBong();
                case 11 -> insertSubject();
                case 12 -> dangKiMonHoc();
                case 13 -> inTTDangKi();
                case 0 -> {
                    running = false;
                    ConsoleUI.printSuccess("Đã thoát chương trình QLSV. Hẹn gặp lại!");
                }
                default -> running = false;
            }
            if (running) {
                ConsoleUI.pause();
            }
        }
    }

    public static void showMenu() {
        ConsoleUI.printHeader("HỆ THỐNG QUẢN LÝ SINH VIÊN (QLSV — JAVA OOP)");
        System.out.println(ConsoleUI.BOLD + "  [Hồ sơ Sinh viên & Giảng viên]" + ConsoleUI.RESET);
        System.out.println("   1. Thêm sinh viên / giảng viên");
        System.out.println("   2. Sửa thông tin sinh viên theo mã SV");
        System.out.println("   3. Xoá sinh viên theo mã SV");
        System.out.println("   4. Xem danh sách sinh viên");
        System.out.println("   5. Xem danh sách giảng viên");
        System.out.println();
        System.out.println(ConsoleUI.BOLD + "  [Điểm số & Học bổng]" + ConsoleUI.RESET);
        System.out.println("   6. Nhập bảng điểm theo mã SV");
        System.out.println("   7. Xem bảng điểm theo mã SV");
        System.out.println("   8. Xem bảng điểm theo mã môn học");
        System.out.println("   9. Lọc danh sách Qua môn / Thi lại");
        System.out.println("  10. Danh sách học bổng (GPA > 7.5)");
        System.out.println();
        System.out.println(ConsoleUI.BOLD + "  [Môn học & Đăng ký tín chỉ]" + ConsoleUI.RESET);
        System.out.println("  11. Tạo môn học mới");
        System.out.println("  12. Đăng ký môn học");
        System.out.println("  13. Tra cứu môn học đã đăng ký theo mã SV");
        System.out.println();
        System.out.println(ConsoleUI.DIM + "   0. Thoát chương trình" + ConsoleUI.RESET);
        ConsoleUI.printDivider(64);
    }

    private static void addNewStudentOrTeacher() {
        ConsoleUI.printSection("Thêm mới Hồ sơ");
        System.out.println("  1. Thêm Sinh viên");
        System.out.println("  2. Thêm Giảng viên");
        int choice = ConsoleUI.readInt("  Chọn loại (1-2): ", 1, 2);
        if (choice == 1) {
            quanLySV.add();
        } else {
            Teacher teacher = new Teacher();
            teacher.nhapTT();
            for (Teacher existing : teacherList) {
                if (teacher.getMaGV().equalsIgnoreCase(existing.getMaGV())) {
                    ConsoleUI.printWarning("Mã giảng viên '" + teacher.getMaGV() + "' đã tồn tại!");
                    return;
                }
            }
            teacherList.add(teacher);
            ConsoleUI.printSuccess("Đã thêm giảng viên " + teacher.getHoTen() + " (" + teacher.getMaGV() + ").");
        }
    }

    private static void editProfile() {
        ConsoleUI.printSection("Sửa thông tin Sinh viên");
        String maSV = quanLySV.nhapMaSV();
        quanLySV.edit(maSV);
    }

    private static void deleteStudent() {
        ConsoleUI.printSection("Xoá Sinh viên");
        String maSV = quanLySV.nhapMaSV();
        quanLySV.delete(maSV);
    }

    private static void showProfileTeacher() {
        ConsoleUI.printSection("Danh sách Giảng viên");
        if (teacherList.isEmpty()) {
            ConsoleUI.printWarning("Danh sách giảng viên đang trống.");
            return;
        }
        ConsoleUI.printDivider(106);
        System.out.printf("%-10s | %-20s | %-9s | %-12s | %-18s | %-12s | %-12s%n",
                "Mã GV", "Họ Tên", "Giới Tính", "Ngày Sinh", "Địa Chỉ", "SĐT", "Khoa");
        ConsoleUI.printDivider(106);
        for (Teacher gv : teacherList) {
            System.out.printf("%-10s | %-20s | %-9s | %-12s | %-18s | %-12s | %-12s%n",
                    gv.getMaGV(), gv.getHoTen(), gv.getGioiTinh(), gv.getNgaySinh(),
                    gv.getDiaChi(), gv.getSoDt(), gv.getKhoa());
        }
        ConsoleUI.printDivider(106);
        System.out.println("Tổng số: " + teacherList.size() + " giảng viên.");
    }

    private static void insertMark() {
        ConsoleUI.printSection("Nhập bảng điểm");
        Mark mark = new Mark();
        mark.nhapTT();
        markList.removeIf(existing -> mark.getMaSv().equalsIgnoreCase(existing.getMaSv()));
        markList.add(mark);
        ConsoleUI.printSuccess(String.format("Đã lưu bảng điểm cho SV %s (GPA: %.2f).", mark.getMaSv(), mark.GPA()));
    }

    private static void insertSubject() {
        ConsoleUI.printSection("Tạo Môn học mới");
        MonHoc monHoc = new MonHoc();
        monHoc.nhapTTMon();
        for (MonHoc existing : courseList) {
            if (monHoc.getMaMH().equalsIgnoreCase(existing.getMaMH())) {
                ConsoleUI.printWarning("Mã môn học '" + monHoc.getMaMH() + "' đã tồn tại!");
                return;
            }
        }
        courseList.add(monHoc);
        ConsoleUI.printSuccess("Đã tạo môn học " + monHoc.getTenMh() + " (" + monHoc.getMaMH() + ").");
    }

    private static void dangKiMonHoc() {
        ConsoleUI.printSection("Đăng ký Môn học");
        while (true) {
            String option = ConsoleUI.readLine("  Tiếp tục đăng ký học? (Y/N): ");
            if (option.equalsIgnoreCase("Y")) {
                DangKiMonHoc dk = new DangKiMonHoc();
                dk.DKi();
                registrationList.add(dk);
                ConsoleUI.printSuccess("Đã đăng ký môn " + dk.getMaMH() + " cho SV " + dk.getMaSV() + ".");
            } else {
                break;
            }
        }
    }

    private static void inTTDangKi() {
        ConsoleUI.printSection("Danh sách Môn học đã đăng ký");
        String maSV = ConsoleUI.readNonEmpty("  Nhập mã SV: ");
        boolean found = false;
        ConsoleUI.printDivider(64);
        System.out.printf("%-12s | %-20s | %-8s | %-18s%n", "Mã MH", "Tên Môn Học", "Số TC", "Giảng Viên");
        ConsoleUI.printDivider(64);
        for (DangKiMonHoc dk : registrationList) {
            if (maSV.equalsIgnoreCase(dk.getMaSV())) {
                found = true;
                System.out.printf("%-12s | %-20s | %-8d | %-18s%n",
                        dk.getMaMH(),
                        findCourseName(dk.getMaMH()),
                        findCourseCredits(dk.getMaMH()),
                        findTeacherName(dk.getMaGV()));
            }
        }
        ConsoleUI.printDivider(64);
        if (!found) {
            ConsoleUI.printWarning("Sinh viên '" + maSV + "' chưa đăng ký môn học nào.");
        }
    }

    private static String findCourseName(String maMH) {
        for (MonHoc m : courseList) {
            if (maMH.equalsIgnoreCase(m.getMaMH())) {
                return m.getTenMh();
            }
        }
        return "(Chưa có tên)";
    }

    private static int findCourseCredits(String maMH) {
        for (MonHoc m : courseList) {
            if (maMH.equalsIgnoreCase(m.getMaMH())) {
                return m.getSoTC();
            }
        }
        return 0;
    }

    private static String findTeacherName(String maGV) {
        for (Teacher gv : teacherList) {
            if (maGV.equalsIgnoreCase(gv.getMaGV())) {
                return gv.getHoTen();
            }
        }
        return maGV;
    }

    private static void checkByIdStudent() {
        ConsoleUI.printSection("Tra cứu bảng điểm theo Mã SV");
        String maSV = ConsoleUI.readNonEmpty("  Nhập mã SV: ");
        boolean found = false;
        ConsoleUI.printDivider(74);
        System.out.printf("%-10s | %-10s | %-20s | %-6s | %-6s | %-10s%n",
                "Mã SV", "Mã MH", "Tên Môn Học", "Số TC", "Điểm", "Tình Trạng");
        ConsoleUI.printDivider(74);
        for (Mark mark : markList) {
            if (maSV.equalsIgnoreCase(mark.getMaSv())) {
                found = true;
                for (Subject sub : mark.getMonList()) {
                    System.out.printf("%-10s | %-10s | %-20s | %-6d | %-6.2f | %-10s%n",
                            mark.getMaSv(), sub.getMaMH(), sub.getTenMh(),
                            sub.getSoTC(), sub.getDiem(), sub.getTinhTrang());
                }
                ConsoleUI.printDivider(74);
                System.out.printf("GPA tích luỹ của %s: %.2f%n", mark.getMaSv(), mark.GPA());
            }
        }
        if (!found) {
            ConsoleUI.printWarning("Chưa có dữ liệu điểm cho sinh viên '" + maSV + "'.");
        }
    }

    private static void checkByIdSubject() {
        ConsoleUI.printSection("Tra cứu bảng điểm theo Mã Môn học");
        String maMH = ConsoleUI.readNonEmpty("  Nhập mã MH: ");
        boolean found = false;
        ConsoleUI.printDivider(70);
        System.out.printf("%-10s | %-10s | %-20s | %-8s | %-10s%n",
                "Mã SV", "Mã MH", "Tên Môn Học", "Điểm", "Tình Trạng");
        ConsoleUI.printDivider(70);
        for (Mark mark : markList) {
            for (Subject sub : mark.getMonList()) {
                if (maMH.equalsIgnoreCase(sub.getMaMH())) {
                    found = true;
                    System.out.printf("%-10s | %-10s | %-20s | %-8.2f | %-10s%n",
                            mark.getMaSv(), sub.getMaMH(), sub.getTenMh(),
                            sub.getDiem(), sub.getTinhTrang());
                }
            }
        }
        ConsoleUI.printDivider(70);
        if (!found) {
            ConsoleUI.printWarning("Không tìm thấy điểm cho môn học '" + maMH + "'.");
        }
    }

    private static void listPassOrFail() {
        ConsoleUI.printSection("Lọc danh sách Qua môn / Thi lại");
        String maMH = ConsoleUI.readNonEmpty("  Nhập mã MH: ");
        System.out.println("  1. Thi Lại (Điểm <= 4.0)");
        System.out.println("  2. Qua Môn (Điểm > 4.0)");
        int chon = ConsoleUI.readInt("  Chọn trạng thái (1-2): ", 1, 2);
        String targetStatus = (chon == 1) ? "Thi Lại" : "Qua Môn";

        boolean found = false;
        ConsoleUI.printDivider(64);
        System.out.printf("%-10s | %-10s | %-22s | %-8s%n", "Mã SV", "Mã MH", "Tên Môn Học", "Điểm");
        ConsoleUI.printDivider(64);
        for (Mark mark : markList) {
            for (Subject sub : mark.getMonList()) {
                if (targetStatus.equals(sub.getTinhTrang()) && maMH.equalsIgnoreCase(sub.getMaMH())) {
                    found = true;
                    System.out.printf("%-10s | %-10s | %-22s | %-8.2f%n",
                            mark.getMaSv(), sub.getMaMH(), sub.getTenMh(), sub.getDiem());
                }
            }
        }
        ConsoleUI.printDivider(64);
        if (!found) {
            ConsoleUI.printWarning("Không có sinh viên nào thuộc trạng thái '" + targetStatus + "' ở môn " + maMH + ".");
        }
    }

    private static void checkHocBong() {
        ConsoleUI.printSection("Danh sách Sinh viên đạt Học bổng (GPA > 7.5)");
        boolean found = false;
        ConsoleUI.printDivider(76);
        System.out.printf("%-10s | %-22s | %-10s | %-12s | %-8s%n",
                "Mã SV", "Họ Tên", "Lớp", "SĐT", "GPA");
        ConsoleUI.printDivider(76);
        for (Mark mark : markList) {
            float gpa = mark.GPA();
            if (gpa > 7.5f) {
                found = true;
                SinhVien sv = quanLySV.findById(mark.getMaSv());
                if (sv != null) {
                    System.out.printf("%-10s | %-22s | %-10s | %-12s | %-8.2f%n",
                            sv.getMaSV(), sv.getHoTen(), sv.getLop(), sv.getSoDt(), gpa);
                } else {
                    System.out.printf("%-10s | %-22s | %-10s | %-12s | %-8.2f%n",
                            mark.getMaSv(), "(Chưa nhập hồ sơ)", "-", "-", gpa);
                }
            }
        }
        ConsoleUI.printDivider(76);
        if (!found) {
            ConsoleUI.printWarning("Chưa có sinh viên nào đạt điều kiện học bổng (GPA > 7.5).");
        }
    }
}
