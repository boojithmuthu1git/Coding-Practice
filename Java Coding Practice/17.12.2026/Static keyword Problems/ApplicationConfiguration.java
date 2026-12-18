public class ApplicationConfiguration {
    static final String APP_NAME;
    static final String VERSION;
    static final int MAX_USER_SESSIONS;

    static {
        APP_NAME = "CampusConnect";
        VERSION = "2.1";
        MAX_USER_SESSIONS = 500;
        System.out.println("Application configuration loaded.");
    }

    static void displayConfiguration() {
        System.out.println("Application: " + APP_NAME);
        System.out.println("Version: " + VERSION);
        System.out.println("Maximum user sessions: " + MAX_USER_SESSIONS);
    }

    static boolean supportsVersion(String requestedVersion) {
        return VERSION.equals(requestedVersion);
    }

    public static void main(String[] args) {
        displayConfiguration();
        System.out.println("Supports version 2.1? " + supportsVersion("2.1"));
        System.out.println("Supports version 1.0? " + supportsVersion("1.0"));
    }
}
