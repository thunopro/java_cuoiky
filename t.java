import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class t {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/recruitment_db";
        String user = "root";
        String pass = "123456";

        System.out.println("--- BẮT ĐẦU KIỂM TRA KẾT NỐI ---");

        try {
            // 1. Kiểm tra nạp Driver
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("✅ 1. Nạp Driver thành công.");

            // 2. Thử kết nối
            Connection conn = DriverManager.getConnection(url, user, pass);
            if (conn != null) {
                System.out.println("✅ 2. Kết nối Database thành công!");
                conn.close();
            }
        } catch (ClassNotFoundException e) {
            System.err.println("❌ LỖI: Không tìm thấy file .jar của MySQL Driver!");
            System.err.println("Hãy đảm bảo file mysql-connector-j-8.3.0.jar đang ở cùng thư mục này.");
        } catch (SQLException e) {
            System.err.println("❌ LỖI DATABASE: " + e.getMessage());
            System.err.println("Gợi ý: Kiểm tra xem MySQL đã bật chưa, mật khẩu đúng chưa, hoặc DB 'recruitment_db' đã tạo chưa.");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}