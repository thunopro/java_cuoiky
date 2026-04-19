package util;

import model.User;

public class UserSession {
    // Đảm bảo chỉ có một instance của UserSession tồn tại trong toàn bộ ứng dụng (Singleton)
    private static UserSession instance;
    private User currentUser; // Có thể thay đổi thành User nếu có lớp User

    private UserSession() {
        // Private constructor để ngăn tạo instance từ bên ngoài
    }

    // hàm lấy instance của UserSession
    public static UserSession getInstance() {
        if (instance == null) {
            instance = new UserSession();
        }
        return instance;
    }

    //  gán người dùng hiện tại
    public void setCurrentUser(User user) {
        this.currentUser = user;
    }

    // lấy người dùng hiện tại
    public User getCurrentUser() {
        return currentUser;}
    
    // khi đăng xuất phải xoá ngừoi dùng khỏi session
    public void clearSession() {
        this.currentUser = null;
    }
}
