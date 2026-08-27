package factory;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Playwright;
import config.ConfigReader;

public class BrowserFactory {

    private BrowserFactory() { }

    public static Browser launch(Playwright pw) {
        String name = System.getProperty("browser", ConfigReader.get("browser"));
        boolean headless = ConfigReader.getBoolean("headless");
        int slowMo = ConfigReader.getInt("slowMo");

        BrowserType.LaunchOptions options = new BrowserType.LaunchOptions()
                .setHeadless(headless)
                .setSlowMo(slowMo);

        return switch (name.toLowerCase()) {
            case "firefox" -> pw.firefox().launch(options);
            case "webkit"  -> pw.webkit().launch(options);
            default        -> pw.chromium().launch(options);
        };
    }
}
