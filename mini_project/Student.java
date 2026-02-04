package mini_project;

public class Student {
    private String maSV;
    private String hoTen;
    private int tuoi;
    private String gioiTinh;
    private double diemToan;
    private double diemLy;
    private double diemHoa;
    private double diemTB;
    private String xepLoai;

    public Student(String maSV, String hoTen, int tuoi, String gioiTinh,
                   double diemToan, double diemLy, double diemHoa) {
        this.maSV = maSV;
        this.hoTen = hoTen;
        this.tuoi = tuoi;
        this.gioiTinh = gioiTinh;
        this.diemToan = diemToan;
        this.diemLy = diemLy;
        this.diemHoa = diemHoa;
        tinhDiemTB();
        xepLoai();
    }

    public String getMaSV() {
        return maSV;
    }

    public String getHoTen() {
        return hoTen;
    }

    public void setHoTen(String hoTen) {
        this.hoTen = hoTen;
    }

    public int getTuoi() {
        return tuoi;
    }

    public void setTuoi(int tuoi) {
        this.tuoi = tuoi;
    }

    public String getGioiTinh() {
        return gioiTinh;
    }

    public void setGioiTinh(String gioiTinh) {
        this.gioiTinh = gioiTinh;
    }

    public double getDiemToan() {
        return diemToan;
    }

    public void setDiemToan(double diemToan) {
        this.diemToan = diemToan;
        tinhDiemTB();
        xepLoai();
    }

    public double getDiemLy() {
        return diemLy;
    }

    public void setDiemLy(double diemLy) {
        this.diemLy = diemLy;
        tinhDiemTB();
        xepLoai();
    }

    public double getDiemHoa() {
        return diemHoa;
    }

    public void setDiemHoa(double diemHoa) {
        this.diemHoa = diemHoa;
        tinhDiemTB();
        xepLoai();
    }

    public double getDiemTB() {
        return diemTB;
    }

    public String getXepLoai() {
        return xepLoai;
    }

    private void tinhDiemTB() {
        diemTB = (diemToan + diemLy + diemHoa) / 3;
    }

    private void xepLoai() {
        if (diemTB >= 8.0 && diemToan >= 6.5 && diemLy >= 6.5 && diemHoa >= 6.5) {
            xepLoai = "Gioi";
        } else if (diemTB >= 6.5 && diemToan >= 5 && diemLy >= 5 && diemHoa >= 5) {
            xepLoai = "Kha";
        } else if (diemTB >= 5.0 && diemToan >= 3.5 && diemLy >= 3.5 && diemHoa >= 3.5) {
            xepLoai = "Trung binh";
        } else {
            xepLoai = "Yeu";
        }
    }
}

