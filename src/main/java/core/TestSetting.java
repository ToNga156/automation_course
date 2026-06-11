package core;

import io.github.cdimascio.dotenv.Dotenv;

public class TestSetting {

    private static final Dotenv dotenv = Dotenv.configure()
            .ignoreIfMalformed()
            .ignoreIfMissing()
            .load();

    public static String getBrowser() {

        return dotenv.get(
                "BROWSER",
                "chrome"
        );
    }

    public static String getRunMode() {

        return dotenv.get(
                "RUN_MODE",
                "local"
        );
    }

    public static String getGridUrl() {

        return dotenv.get("GRID_URL");
    }

    public static boolean isRemote() {

        return getRunMode()
                .equalsIgnoreCase("grid");
    }

    public static String getBaseUrl() {

        return dotenv.get("BASE_URL");
    }

    public static String getUsername() {

        return dotenv.get("USERNAME");
    }

    public static String getPassword() {

        return dotenv.get("PASSWORD");
    }
}