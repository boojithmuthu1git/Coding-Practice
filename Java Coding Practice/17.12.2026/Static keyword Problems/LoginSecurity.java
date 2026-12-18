public class LoginSecurity {
    static final int MAX_ATTEMPTS = 3;

    static {
        System.out.println("Security policy loaded. Maximum attempts: " + MAX_ATTEMPTS);
    }

    String username;
    String password;
    int failedAttempts = 0;
    boolean locked = false;

    LoginSecurity(String username, String password) {
        this.username = username;
        this.password = password;
    }

    boolean canAttemptLogin() {
        return !locked && failedAttempts < MAX_ATTEMPTS;
    }

    void login(String enteredPassword) {
        if (!canAttemptLogin()) {
            System.out.println(username + ": account is locked. Login denied.");
            return;
        }

        if (password.equals(enteredPassword)) {
            System.out.println(username + ": login successful.");
            failedAttempts = 0;
        } else {
            failedAttempts++;
            System.out.println(username + ": incorrect password. Attempts used: "
                    + failedAttempts);
            if (failedAttempts >= MAX_ATTEMPTS) {
                locked = true;
                System.out.println(username + ": account locked.");
            }
        }
    }

    static boolean isEligibleForLogin(LoginSecurity user) {
        return user.canAttemptLogin();
    }

    public static void main(String[] args) {
        LoginSecurity user1 = new LoginSecurity("arun", "pass123");
        LoginSecurity user2 = new LoginSecurity("bala", "hello");
        LoginSecurity user3 = new LoginSecurity("divya", "java");

        user1.login("pass123"); // Successful login
        user2.login("wrong");
        user2.login("wrong");
        user2.login("wrong");   // Account becomes locked
        user2.login("hello");   // Still denied
        user3.login("wrong");

        System.out.println("Can arun attempt login? " + isEligibleForLogin(user1));
        System.out.println("Can bala attempt login? " + isEligibleForLogin(user2));
        System.out.println("Can divya attempt login? " + isEligibleForLogin(user3));
    }
}
