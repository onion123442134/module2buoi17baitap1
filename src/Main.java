import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ProductManager pm = new ProductManager();

        while (true) {
            System.out.println("\n--- MENU ---");
            System.out.println("1. Thêm sản phẩm");
            System.out.println("2. Hiển thị sản phẩm");
            System.out.println("3. Tìm kiếm sản phẩm theo mã");
            System.out.println("0. Thoát");
            System.out.print("Chọn: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Nhập mã sản phẩm: ");
                    String ma = sc.nextLine();
                    System.out.print("Nhập tên sản phẩm: ");
                    String ten = sc.nextLine();
                    System.out.print("Nhập giá: ");
                    double gia = sc.nextDouble(); sc.nextLine();
                    System.out.print("Nhập hãng sản xuất: ");
                    String hang = sc.nextLine();
                    System.out.print("Nhập mô tả: ");
                    String moTa = sc.nextLine();

                    SanPham sp = new SanPham(ma, ten, gia, hang, moTa);
                    pm.themSanPham(sp);
                    break;
                case 2:
                    pm.hienThiSanPham();
                    break;
                case 3:
                    System.out.print("Nhập mã cần tìm: ");
                    String maTim = sc.nextLine();
                    pm.timKiemSanPham(maTim);
                    break;
                case 0:
                    System.out.println("Thoát chương trình.");
                    return;
                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }
        }
    }
}
