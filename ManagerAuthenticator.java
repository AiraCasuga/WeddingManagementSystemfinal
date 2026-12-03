import java.util.Arrays;

public final class ManagerAuthenticator {
    private static final String USERNAME = "group 1";
    private static final char[] PASSWORD = "adminadmin".toCharArray();

    private ManagerAuthenticator() {
    }

    public static boolean authenticate(String username, char[] password) {
        return USERNAME.equals(username) && Arrays.equals(PASSWORD, password);
    }
}
