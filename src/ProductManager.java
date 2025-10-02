import java.io.*;
import java.util.*;

public class ProductManager {
    private static final String FILE_NAME = "sanpham.txt";

    // Thêm sản phẩm vào file
    public void themSanPham(SanPham sp) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME, true))) {
            bw.write(sp.toString());
            bw.newLine();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Đọc danh sách sản phẩm từ file
    public List<SanPham> docFile() {
        List<SanPham> ds = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = br.readLine()) != null) {
                SanPham sp = SanPham.fromString(line);
                if (sp != null) ds.add(sp);
            }
        } catch (IOException e) {
            // Nếu file chưa tồn tại thì bỏ qua
        }
        return ds;
    }

    // Hiển thị tất cả sản phẩm
    public void hienThiSanPham() {
        List<SanPham> ds = docFile();
        if (ds.isEmpty()) {
            System.out.println("Chưa có sản phẩm nào!");
        } else {
            for (SanPham sp : ds) {
                System.out.println(sp.toString());
            }
        }
    }

    // Tìm kiếm sản phẩm theo mã
    public void timKiemSanPham(String maSP) {
        List<SanPham> ds = docFile();
        for (SanPham sp : ds) {
            if (sp.getMaSanPham().equalsIgnoreCase(maSP)) {
                System.out.println("Tìm thấy: " + sp);
                return;
            }
        }
        System.out.println("Không tìm thấy sản phẩm có mã: " + maSP);
    }
}
