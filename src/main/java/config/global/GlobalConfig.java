package config.global;

import utilities.JavaHelpers;

public class GlobalConfig {
    private static final String GLOBAL_CONFIG_PROPERTIES = "src/main/resources/global-config.properties";
    public static final String BROWSER_NAME = JavaHelpers.getPropertyValue(GLOBAL_CONFIG_PROPERTIES, "browserName");
    public static final boolean HEADLESS = Boolean.parseBoolean(JavaHelpers.getPropertyValue(GLOBAL_CONFIG_PROPERTIES, "headless"));
    public static final boolean DEV_TOOLS = Boolean.parseBoolean(JavaHelpers.getPropertyValue(GLOBAL_CONFIG_PROPERTIES, "devTools"));
    public static final double SLOW_MO = Double.parseDouble(JavaHelpers.getPropertyValue(GLOBAL_CONFIG_PROPERTIES, "slowMo"));
    public static final boolean SET_ACCEPT_DOWNLOAD = Boolean.parseBoolean(JavaHelpers.getPropertyValue(GLOBAL_CONFIG_PROPERTIES, "setAcceptDownload"));
    public static final boolean SET_VIDEO_RECORD = Boolean.parseBoolean(JavaHelpers.getPropertyValue(GLOBAL_CONFIG_PROPERTIES, "setVideoRecord"));
    public static final boolean SET_TRACING = Boolean.parseBoolean(JavaHelpers.getPropertyValue(GLOBAL_CONFIG_PROPERTIES, "setTracing"));

    // Determine screen size: prefer explicit config (screenWidth/screenHeight), then CI defaults, then host screen size
    private static int parseIntOrDefault(String value, int defaultValue) {
        try {
            if (value == null || value.isBlank()) return defaultValue;
            return Integer.parseInt(value.trim());
        } catch (Exception e) {
            return defaultValue;
        }
    }

    private static final boolean IS_CI = Boolean.parseBoolean(JavaHelpers.getPropertyValue(GLOBAL_CONFIG_PROPERTIES, "ci/cd"));
    private static final int CI_WIDTH = 1920;
    private static final int CI_HEIGHT = 1080;

    private static final int CONFIG_SCREEN_WIDTH = parseIntOrDefault(JavaHelpers.getPropertyValue(GLOBAL_CONFIG_PROPERTIES, "screenWidth"), -1);
    private static final int CONFIG_SCREEN_HEIGHT = parseIntOrDefault(JavaHelpers.getPropertyValue(GLOBAL_CONFIG_PROPERTIES, "screenHeight"), -1);

    public static final int SCREEN_WIDTH = CONFIG_SCREEN_WIDTH > 0 ? CONFIG_SCREEN_WIDTH : (IS_CI ? CI_WIDTH : JavaHelpers.getScreenWidth());
    public static final int SCREEN_HEIGHT = CONFIG_SCREEN_HEIGHT > 0 ? CONFIG_SCREEN_HEIGHT : (IS_CI ? CI_HEIGHT : JavaHelpers.getScreenHeight());

    public static final double DEFAULT_NAVIGATION_TIMEOUT = Double.parseDouble(JavaHelpers.getPropertyValue(GLOBAL_CONFIG_PROPERTIES, "defaultNavigationTimeout"));
    public static final double DEFAULT_TIMEOUT = Double.parseDouble(JavaHelpers.getPropertyValue(GLOBAL_CONFIG_PROPERTIES, "defaultTimeout"));

}
