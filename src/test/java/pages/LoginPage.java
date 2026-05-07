package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class LoginPage {

    private final Page page;

    public LoginPage(Page page) {
        this.page = page;
    }

    /* ================= LOCATORS ================= */

    private Locator usernameField() {
        return page.locator("//input[@placeholder='Email']");
    }

    private Locator passwordField() {
        return page.locator("//input[contains(@type,'password')]");
    }

    private Locator loginButton() {
        return page.locator("//div[contains(@role,'button')]/span");
    }

    /* ================= ACTIONS ================= */

    public void enterUsername(String username) {
        usernameField().fill(username);
    }

    public void enterPassword(String password) {
        passwordField().fill(password);
    }

    public void clickLogin() {
        loginButton().click();
    }

    /* ================= BUSINESS METHOD ================= */

    public void login(String username, String password) {

        enterUsername(username);
        enterPassword(password);

        clickLogin();

        // Optional wait after login
        page.waitForLoadState();
    }
}