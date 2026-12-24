# QLSV — Hệ thống Quản lý Sinh viên (Java OOP)

Ứng dụng console quản lý sinh viên, giảng viên, môn học, đăng ký tín chỉ và bảng điểm được xây dựng bằng **Java** theo hướng đối tượng (**OOP**).

## Tính năng chính

- **Quản lý Sinh viên & Giảng viên:** Thêm mới sinh viên/giảng viên, chỉnh sửa và xoá hồ sơ theo mã sinh viên, hiển thị danh sách dạng bảng.
- **Quản lý Môn học & Đăng ký học:** Tạo môn học mới (mã môn, tên môn, số tín chỉ), đăng ký môn học theo sinh viên và tra cứu danh sách môn đã đăng ký.
- **Quản lý Điểm & Học bổng:**
  - Nhập điểm theo mã sinh viên.
  - Tra cứu bảng điểm theo mã sinh viên hoặc mã môn học.
  - Lọc danh sách sinh viên **Qua môn** / **Thi lại** theo môn học.
  - Lọc danh sách sinh viên đủ điều kiện **Học bổng** (`GPA > 7.5`).

## Cấu trúc dự án

```text
QLSV/
└── src/
    └── QLSV/
        ├── Main.java            # Điểm vào chương trình & menu phân nhóm (13 chức năng)
        ├── ConsoleUI.java       # Giao diện CLI màu ANSI, bảng kẻ khung & bộ đọc input an toàn
        ├── Person.java          # Lớp cơ sở (Họ tên, ngày sinh, giới tính, địa chỉ, SĐT)
        ├── SinhVien.java        # Lớp Sinh viên (kế thừa Person, thêm mã SV & lớp)
        ├── Teacher.java         # Lớp Giảng viên (kế thừa Person, thêm mã GV & khoa)
        ├── QuanLySV.java        # Nghiệp vụ thêm / sửa / xoá / hiển thị sinh viên
        ├── MonHoc.java          # Thông tin môn học & số tín chỉ
        ├── Subject.java         # Điểm số và trạng thái Qua Môn / Thi Lại
        ├── Mark.java            # Bảng điểm theo sinh viên & tính GPA
        └── DangKiMonHoc.java    # Liên kết đăng ký môn học (SV - Môn học - Giảng viên)
```

## Yêu cầu & Cách chạy

- **Yêu cầu:** JDK 17 trở lên (`javac` và `java` đã có trong `PATH`).

```bash
# 1. Clone repository
git clone https://github.com/bangnguyen152/QLSV.git
cd QLSV

# 2. Biên dịch mã nguồn
javac -encoding UTF-8 -d out src/QLSV/*.java

# 3. Chạy chương trình
java -cp out QLSV.Main
```

## Giấy phép

Phát hành theo giấy phép [MIT](LICENSE).
