package tests;

import com.microsoft.playwright.Page;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;

import java.nio.file.Paths;
import java.util.Map;

import base.BaseTest;
import pages.CWTPage;
import utils.ConfigManager;
import utils.ExcelReader;
import utils.ExtentManager;

import com.aventstack.extentreports.*;

public class CWTTest extends BaseTest {

    private static ExtentReports extent = ExtentManager.getInstance();

    private String getValue(Map<String, String> data, String key) {
        String value = data.get(key);
        if (value == null || value.trim().isEmpty()) {
            throw new RuntimeException("❌ Missing data: " + key);
        }
        return value.trim();
    }

    @Test(dataProvider = "PricingAutomateData", dataProviderClass = ExcelReader.class)
    public void calculateCWT(Map<String, String> data) {

        String testName = "CWT_" + data.get("CustomerInfo");
        ExtentTest test = extent.createTest(testName);

        LoginTest login = new LoginTest(page);
        CWTPage cwtPage = new CWTPage(page);

        try {

            /* ===== LOGIN ===== */
            test.info("Starting Login...");
            login.login(
                    ConfigManager.get("inputEmail"),
                    ConfigManager.get("inputPassword")
            );
            test.pass("Login successful");

            /* ===== NAVIGATION ===== */
            test.info("Navigating to CWT...");

            Page newPage = cwtPage.clickOnPricingModule(context);
            cwtPage = new CWTPage(newPage); // switch to new tab

            cwtPage.clickOnPricingMenu();
            cwtPage.clickCwtMenu();
            cwtPage.clickCwtOption();

            test.pass("Navigation completed");

            /* ===== DATA ===== */
            String baseRate = getValue(data, "BaseRateSheetName");
            String customer = getValue(data, "CustomerInfo");
            String shipper = getValue(data, "NameofShipper");
            String rateSheet = getValue(data, "RateSheetName");

            boolean express = Boolean.parseBoolean(getValue(data, "EXPRESS"));
            boolean xdock = Boolean.parseBoolean(getValue(data, "XDOCK"));

            String origin = getValue(data, "OriginCity");
            String dest = getValue(data, "DestCity");

            String qty = getValue(data, "Qty");
            String unitType = getValue(data, "UnitType");
            String pieces = getValue(data, "Pieces");
            String weight = getValue(data, "DecWeight");

            String length = getValue(data, "Length");
            String width = getValue(data, "Width");
            String height = getValue(data, "Height");

            String stackable = getValue(data, "Stackable");

            /* ===== ACTION ===== */
            test.info("Entering CWT data...");

            cwtPage.enterCWTData(
                    baseRate, customer, shipper, rateSheet,
                    express, xdock, origin, dest, qty,
                    unitType, pieces, weight,
                    length, width, height, stackable
            );

            test.pass("CWT calculation completed");

        } catch (Exception e) {

            // ✅ Playwright Screenshot (no util needed)
            String screenshotPath = "screenshots/" + testName + ".png";

            page.screenshot(new Page.ScreenshotOptions()
                    .setPath(Paths.get(screenshotPath))
                    .setFullPage(true));

            test.fail(e.getMessage())
                .addScreenCaptureFromPath(screenshotPath);

            throw e;
        }
    }

    @AfterMethod
    public void tearDownReport() {
        extent.flush();
    }
}