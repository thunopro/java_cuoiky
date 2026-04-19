package exception;

/**
 * check lỗi liên quan đến thông tin đăng nhập
 */
public class InvalidCredentialException extends Exception {
    
    // Trong trường hợp không có message
    public InvalidCredentialException() {
        super();
    }

    // dùng trong trường hợp có msg cụ thể
    public InvalidCredentialException(String message) {
        super(message);
    }
}