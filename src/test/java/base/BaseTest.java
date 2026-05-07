package base;

import com.microsoft.playwright.*;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import utils.ConfigManager;

public class BaseTest {

    protected Playwright playwright;
    protected Browser browser;
    protected BrowserContext context;
    protected Page page;

    @BeforeMethod
    public void setup() {

        String browserName = ConfigManager.get("browser");
        String url = ConfigManager.get("url");

        if (browserName == null || url == null) {
            throw new RuntimeException("Browser or URL missing in config file");
        }

        playwright = Playwright.create();

        BrowserType browserType;

        switch (browserName.toLowerCase()) {
            case "chrome":
            case "chromium":
                browserType = playwright.chromium();
                break;
            case "firefox":
                browserType = playwright.firefox();
                break;
            case "webkit":
                browserType = playwright.webkit();
                break;
            default:
                throw new RuntimeException("Invalid browser: " + browserName);
        }

        browser = browserType.launch(
                new BrowserType.LaunchOptions()
                        .setHeadless(false)
        );

        context = browser.newContext();
        page = context.newPage();

        page.navigate(url);
    }

    @AfterMethod
    public void tearDown() {

        if (context != null) context.close();
        if (browser != null) browser.close();
        if (playwright != null) playwright.close();
    }
}