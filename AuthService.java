/** Checks the fixed demonstration login credentials. */
public class AuthService {

    private static final String USERNAME = "admin";
    private static final String PASSWORD = "admin123";

    /** @return true only if both username and password match. */
    public boolean login(String user, String pass) {
        if (user == null || pass == null) return false;
        return USERNAME.equals(user.trim()) && PASSWORD.equals(pass);
    }
}
