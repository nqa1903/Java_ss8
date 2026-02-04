package mini_project;
import java.util.Scanner;

public class MiniProject {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        StudentManager manager = new StudentManager(100);
        int choice;

        do {
            System.out.println("===== QUAN LY SINH VIEN =====");
            System.out.println("1. Them sinh vien");
            System.out.println("2. Hien thi danh sach");
            System.out.println("3. Tim kiem");
            System.out.println("4. Cap nhat");
            System.out.println("5. Xoa");
            System.out.println("6. Sap xep");
            System.out.println("7. Thong ke");
            System.out.println("9. Thoat");
            System.out.print("Chon: ");

            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    them(manager);
                    break;
                case 2:
                    manager.hienThiDanhSach();
                    break;
                case 3:
                    System.out.print("Nhap ten: ");
                    manager.timTheoTen(sc.nextLine());
                    break;
                case 4:
                    capNhat(manager);
                    break;
                case 5:
                    System.out.print("Nhap ma: ");
                    System.out.println(manager.xoaSinhVien(sc.nextLine())
                            ? "Da xoa" : "Khong tim thay");
                    break;
                case 6:
                    System.out.println("1. Theo diem");
                    System.out.println("2. Theo ten");
                    int c = Integer.parseInt(sc.nextLine());
                    if (c == 1) manager.sapXepTheoDiemTB();
                    else manager.sapXepTheoTen();
                    break;
                case 7:
                    manager.thongKe();
                    break;
            }
        } while (choice != 9);
    }

    static void them(StudentManager m) {
        System.out.print("Ma SV: ");
        String ma = sc.nextLine();
        System.out.print("Ho ten: ");
        String ten = sc.nextLine();
        System.out.print("Tuoi: ");
        int tuoi = Integer.parseInt(sc.nextLine());
        System.out.print("Gioi tinh: ");
        String gt = sc.nextLine();
        System.out.print("Toan: ");
        double toan = Double.parseDouble(sc.nextLine());
        System.out.print("Ly: ");
        double ly = Double.parseDouble(sc.nextLine());
        System.out.print("Hoa: ");
        double hoa = Double.parseDouble(sc.nextLine());

        Student s = new Student(ma, ten, tuoi, gt, toan, ly, hoa);
        System.out.println(m.themSinhVien(s) ? "Thanh cong" : "That bai");
    }

    static void capNhat(StudentManager m) {
        System.out.print("Nhap ma: ");
        String ma = sc.nextLine();
        System.out.print("Ten moi: ");
        String ten = sc.nextLine();
        System.out.print("Tuoi moi: ");
        int tuoi = Integer.parseInt(sc.nextLine());
        System.out.print("Toan: ");
        double toan = Double.parseDouble(sc.nextLine());
        System.out.print("Ly: ");
        double ly = Double.parseDouble(sc.nextLine());
        System.out.print("Hoa: ");
        double hoa = Double.parseDouble(sc.nextLine());

        System.out.println(m.capNhat(ma, ten, tuoi, toan, ly, hoa)
                ? "Da cap nhat" : "Khong tim thay");
    }
}
