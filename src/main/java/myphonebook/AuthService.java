package myphonebook;

public class AuthService {
    private User authorizedUser; // COMPOSITION — has-a User

    public AuthService() {
        this.authorizedUser = new User("admin", "1234");
    }

    public static boolean login(String u, String p) {
        return u.equals("admin") && p.equals("1234");
    }
}