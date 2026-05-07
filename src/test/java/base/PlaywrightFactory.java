package base;

import java.util.Arrays;

import com.microsoft.playwright.*;
import utils.ConfigManager;

public class PlaywrightFactory {

    private static final ThreadLocal<Playwright> playwrightThread = new ThreadLocal<>();
    private static final ThreadLocal<Browser> browserThread = new ThreadLocal<>();
    private static final ThreadLocal<BrowserContext> contextThread = new ThreadLocal<>();
    private static final ThreadLocal<Page> pageThread = new ThreadLocal<>();

    public static void initBrowser() {

        String browserName = ConfigManager.get("browser");
        boolean headless = Boolean.parseBoolean(ConfigManager.get("headless"));

        Playwright playwright = Playwright.create();
        playwrightThread.set(playwright);
        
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
                throw new RuntimeException("❌ Invalid browser: " + browserName);
        }

        Browser browser = browserType.launch(
                new BrowserType.LaunchOptions()
                        .setHeadless(headless)
                        .setSlowMo(200)
                        .setArgs(Arrays.asList("--start-maximized"))
        );

        browserThread.set(browser);

        BrowserContext context = browser.newContext(
                new Browser.NewContextOptions()
                        .setViewportSize(1920, 1080)
        );

        contextThread.set(context);

        Page page = context.newPage();

        pageThread.set(page);

        page.navigate(ConfigManager.get("url"));
    }

    /* ================= GETTERS ================= */

    public static Playwright getPlaywright() {
        return playwrightThread.get();
    }

    public static Browser getBrowser() {
        return browserThread.get();
    }

    public static BrowserContext getContext() {
        return contextThread.get();
    }

    public static Page getPage() {
        return pageThread.get();
    }

    /* ================= CLOSE ================= */

    public static void tearDown() {

        if (pageThread.get() != null) {
            pageThread.get().close();
        }

        if (contextThread.get() != null) {
            contextThread.get().close();
        }

        if (browserThread.get() != null) {
            browserThread.get().close();
        }

        if (playwrightThread.get() != null) {
            playwrightThread.get().close();
        }
    }
}