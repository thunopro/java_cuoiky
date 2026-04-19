package service;

import exception.AuthException;
import model.SystemLog;
import model.User;
import repository.LogRepository;
import repository.UserRepository;
import util.UserSession;
import util.ValidatorUtil;
import exception.InvalidCredentialException;


public class AuthService {
    private UserRepository userRepo = new UserRepository();
    private LogRepository logRepo = new LogRepository();

    /**
     * Hàm đăng nhập người dùng
     * @param username Tên đăng nhập
     * @param password Mật khẩu
     * @return Object User nếu đăng nhập thành công
     * @throws AuthException Nếu tài khoản không tồn tại hoặc mật khẩu sai
     */
    public User login(String username, String password) throws AuthException {
        // Check 1: Tìm user theo username
        User user = userRepo.findByUsername(username);
        
        if (user == null) {
            throw new AuthException("Tài khoản không tồn tại");
        }
        
        // Check 2: So sánh password (plain text)
        if (!user.getPassword().equals(password)) {
            // Ghi log lỗi đăng nhập
            SystemLog failLog = new SystemLog(username, "LOGIN_FAIL", "Sai mật khẩu");
            logRepo.save(failLog);
            throw new AuthException("Sai mật khẩu");
        }
        
        // Đăng nhập thành công
        // Ghi log thành công
        SystemLog successLog = new SystemLog(username, "LOGIN", "Đăng nhập thành công");
        logRepo.save(successLog);
        
        // Lưu phiên người dùng
        UserSession.getInstance().setCurrentUser(user);
        
        return user;
    }

    /**
     * Hàm đăng xuất người dùng
     */
    public void logout() {
        // Lấy user hiện tại từ Session
        User currentUser = UserSession.getInstance().getCurrentUser();
        
        if (currentUser != null) {
            // Ghi log đăng xuất
            SystemLog logoutLog = new SystemLog(currentUser.getUsername(), "LOGOUT", "Đăng xuất");
            logRepo.save(logoutLog);
        }
        
        // Xóa session
        UserSession.getInstance().clearSession();
    }
    /**
     * Hàm xử lý Đăng ký tài khoản mới
     */
    public void registerUser(String username, String password, String role) throws InvalidCredentialException {
        
        // check xem đã điền tên chưa
        if (username == null || username.trim().isEmpty()) {
            throw new InvalidCredentialException("Please enter a username.");
        }

        // gọi validator đánh giá mật khẩu
        String strength = ValidatorUtil.evaluateCredentialStrength(password);

        // 3. Tiến hành lưu xuống Database
        boolean isSuccess = userRepo.insertUser(username, password, role);
        
        if (!isSuccess) {
            throw new InvalidCredentialException("Username already exists. Please choose a different username."); // Bẫy lỗi trùng username
        }

        // In ra console để theo dõi độ mạnh mật khẩu (FR-2.4)
        System.out.println("Account created for username: " + username + " with password strength: " + strength);
    }
}
