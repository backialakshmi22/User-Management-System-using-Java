package service;
import dao.UserDAO;

public class UserService {
    private UserDAO dao = new UserDAO();

    public void registerUser(String u, String p) {
        dao.registerUser(u, p);
    }

    public void loginUser(String u, String p) {
        if (dao.loginUser(u, p)) {
            System.out.println("Login Successful!");
        } else {
            System.out.println("Invalid Username or Password!");
        }
    }
}