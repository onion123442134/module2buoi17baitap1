import java.io.Serializable;

public class SanPham implements Serializable {
    private String maSanPham;
    private String tenSanPham;
    private double gia;
    private String hangSanXuat;
    private String moTa;

    public SanPham(String maSanPham, String tenSanPham, double gia, String hangSanXuat, String moTa) {
        this.maSanPham = maSanPham;
        this.tenSanPham = tenSanPham;
        this.gia = gia;
        this.hangSanXuat = hangSanXuat;
        this.moTa = moTa;
    }

    public String getMaSanPham() {
        return maSanPham;
    }

    @Override
    public String toString() {
        return maSanPham + "," + tenSanPham + "," + gia + "," + hangSanXuat + "," + moTa;
    }

    // Tạo sản phẩm từ 1 dòng text (CSV)
    public static SanPham fromString(String line) {
        String[] parts = line.split(",");
        if (parts.length == 5) {
            return new SanPham(parts[0], parts[1], Double.parseDouble(parts[2]), parts[3], parts[4]);
        }
        return null;
    }
}
