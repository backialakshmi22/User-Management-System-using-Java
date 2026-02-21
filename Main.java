import java.util.Scanner;
import service.UserService;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        UserService service = new UserService();

        System.out.println("Enter username:");
        String u = sc.nextLine();
        System.out.println("Enter password:");
        String p = sc.nextLine();
        service.registerUser(u, p);

        System.out.println("Enter username:");
        u = sc.nextLine();
        System.out.println("Enter password:");
        p = sc.nextLine();
        service.loginUser(u, p);
    }
}