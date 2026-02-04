package mini_project;

public class StudentManager {
    private Student[] students;
    private int count;

    public StudentManager(int size) {
        students = new Student[size];
        count = 0;
    }

    public boolean themSinhVien(Student s) {
        if (count >= students.length) return false;
        if (timTheoMa(s.getMaSV()) != -1) return false;
        students[count++] = s;
        return true;
    }

    public void hienThiDanhSach() {
        if (count == 0) {
            System.out.println("Danh sach rong");
            return;
        }
        System.out.printf("%-10s %-20s %-5s %-10s %-8s %-10s%n",
                "MaSV", "HoTen", "Tuoi", "GioiTinh", "DiemTB", "XepLoai");
        for (int i = 0; i < count; i++) {
            Student s = students[i];
            System.out.printf("%-10s %-20s %-5d %-10s %-8.2f %-10s%n",
                    s.getMaSV(), s.getHoTen(), s.getTuoi(),
                    s.getGioiTinh(), s.getDiemTB(), s.getXepLoai());
        }
    }

    public void timTheoTen(String key) {
        boolean found = false;
        for (int i = 0; i < count; i++) {
            if (students[i].getHoTen().toLowerCase().contains(key.toLowerCase())) {
                Student s = students[i];
                System.out.printf("%s | %s | %.2f | %s%n",
                        s.getMaSV(), s.getHoTen(), s.getDiemTB(), s.getXepLoai());
                found = true;
            }
        }
        if (!found) System.out.println("Khong tim thay");
    }

    public int timTheoMa(String ma) {
        for (int i = 0; i < count; i++) {
            if (students[i].getMaSV().equalsIgnoreCase(ma)) return i;
        }
        return -1;
    }

    public boolean capNhat(String ma, String ten, int tuoi,
                           double toan, double ly, double hoa) {
        int idx = timTheoMa(ma);
        if (idx == -1) return false;
        Student s = students[idx];
        s.setHoTen(ten);
        s.setTuoi(tuoi);
        s.setDiemToan(toan);
        s.setDiemLy(ly);
        s.setDiemHoa(hoa);
        return true;
    }

    public boolean xoaSinhVien(String ma) {
        int idx = timTheoMa(ma);
        if (idx == -1) return false;
        for (int i = idx; i < count - 1; i++) {
            students[i] = students[i + 1];
        }
        students[--count] = null;
        return true;
    }

    public void sapXepTheoDiemTB() {
        for (int i = 0; i < count - 1; i++) {
            for (int j = 0; j < count - i - 1; j++) {
                if (students[j].getDiemTB() < students[j + 1].getDiemTB()) {
                    Student temp = students[j];
                    students[j] = students[j + 1];
                    students[j + 1] = temp;
                }
            }
        }
    }

    public void sapXepTheoTen() {
        for (int i = 0; i < count - 1; i++) {
            int min = i;
            for (int j = i + 1; j < count; j++) {
                if (students[j].getHoTen()
                        .compareToIgnoreCase(students[min].getHoTen()) < 0) {
                    min = j;
                }
            }
            Student temp = students[i];
            students[i] = students[min];
            students[min] = temp;
        }
    }

    public void thongKe() {
        int gioi = 0, kha = 0, tb = 0, yeu = 0;
        Student max = students[0];
        Student min = students[0];
        double tong = 0;

        for (int i = 0; i < count; i++) {
            Student s = students[i];
            tong += s.getDiemTB();
            if (s.getXepLoai().equals("Gioi")) gioi++;
            else if (s.getXepLoai().equals("Kha")) kha++;
            else if (s.getXepLoai().equals("Trung binh")) tb++;
            else yeu++;

            if (s.getDiemTB() > max.getDiemTB()) max = s;
            if (s.getDiemTB() < min.getDiemTB()) min = s;
        }

        System.out.println("Gioi: " + gioi);
        System.out.println("Kha: " + kha);
        System.out.println("Trung binh: " + tb);
        System.out.println("Yeu: " + yeu);
        System.out.println("Cao nhat: " + max.getHoTen() + " " + max.getDiemTB());
        System.out.println("Thap nhat: " + min.getHoTen() + " " + min.getDiemTB());
        System.out.printf("Diem TB chung: %.2f%n", tong / count);
    }
}
