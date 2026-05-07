package tests;

import com.microsoft.playwright.Page;

public class LoginTest {

    private Page page;

    public LoginTest(Page page) {
        this.page = page;
    }

    /* ================= LOCATORS ================= */

    private String usernameField = "//input[@placeholder='Email']";
    private String passwordField = "//input[contains(@type,'password')]";
    private String loginButton = "//div[contains(@role,'button')]/span";

    /* ================= ACTION ================= */

    public void login(String inputEmail, String inputPassword) {

        page.fill(usernameField, inputEmail);
        page.fill(passwordField, inputPassword);
        page.click(loginButton);

        // optional: wait for navigation or dashboard element
        page.waitForLoadState();
    }
}