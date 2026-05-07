package pages;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.LoadState;
import com.microsoft.playwright.options.SelectOption;

public class CWTPage {

    private Page page;

    public CWTPage(Page page) {
        this.page = page;
    }

    /* ================= LOCATORS ================= */

    private Locator pricingModule() {
        return page.locator("(//div[@class='middle'])[2]");
    }

    private Locator pricingMenu() {
        return page.locator("#btn");
    }

    private Locator cwtMenu() {
        return page.locator("#viewBill");
    }

    private Locator cwtSelectBtn() {
        return page.locator("//li[.//text()[normalize-space()='CWT']]//button[normalize-space()='Select']");
    }

    private Locator selectBaseRatesheet() {
        return page.locator("(//dx-select-box//input[@role='combobox'])[1]");
    }

    private Locator customerInfoInput() {
        return page.locator("//input[@formcontrolname='customerName']");
    }

    private Locator shipperInput() {
        return page.locator("//input[@formcontrolname='nameofShipper']");
    }

    private Locator rateSheetDropdown() {
        return page.locator("//input[@placeholder='Select RateSheet']");
    }

    private Locator originCityInput() {
        return page.locator("(//input[@name='undefined'])[1]");
    }

    private Locator destCityInput() {
        return page.locator("(//input[@name='undefined'])[2]");
    }

    private Locator quantityInput() {
        return page.locator("//input[@formcontrolname='qty']");
    }

    private Locator unitTypeDropdown() {
        return page.locator("//label[text()='Unit Type']/following::select[1]");
    }

    private Locator piecesInput() {
        return page.locator("//input[@formcontrolname='pieces']");
    }

    private Locator declaredWeightInput() {
        return page.locator("//input[@id='inputWeight']");
    }

    private Locator lengthInput() {
        return page.locator("//input[@formcontrolname='length']");
    }

    private Locator widthInput() {
        return page.locator("//input[@formcontrolname='weight']");
    }

    private Locator heightInput() {
        return page.locator("//input[@formcontrolname='height']");
    }

    private Locator stackableDropdown() {
        return page.locator("//label[normalize-space()='Stackable']/following::select[1]");
    }

    private Locator calculateBtn() {
        return page.locator("#calculate");
    }

    private Locator firstSuggestion() {
        return page.locator("//div[@role='option']").first();
    }

    /* ================= GENERIC METHODS ================= */

    public void selectFromDropdown(String label, String value) {
        Locator dropdown = page.locator("//label[normalize-space()='" + label + "']/following::dx-select-box//input");
        dropdown.click();

        Locator option = page.locator(
                "//div[contains(@class,'dx-overlay-content')]//div[@role='option']//div[normalize-space()='" + value + "']"
        );
        option.click();
    }

    public void selectAutoSuggestion(Locator input, String value) {
        input.fill(value);
        page.locator("//div[@role='option']//div[contains(normalize-space(),'" + value + "')]")
                .first()
                .click();
    }

    /* ================= NAVIGATION ================= */

    public Page clickOnPricingModule(BrowserContext context) {

        Page newPage = context.waitForPage(() -> {
            pricingModule().click();
        });

        newPage.waitForLoadState(LoadState.LOAD);
        return newPage;
    }

    public void clickOnPricingMenu() {
        pricingMenu().click();
    }

    public void clickCwtMenu() {
        cwtMenu().click();
    }

    public void clickCwtOption() {
        cwtSelectBtn().click();
    }

    /* ================= FORM ACTIONS ================= */

    public void selectBaseRateSheet(String value) {
        selectBaseRatesheet().fill(value);
        firstSuggestion().click();
    }

    public void enterCustomerInfo(String value) {
        customerInfoInput().fill(value);
        firstSuggestion().click();
    }

    public void enterShipper(String value) {
        shipperInput().fill(value);
    }

    public void selectRateSheet(String value) {
        rateSheetDropdown().fill(value);
        firstSuggestion().click();
    }

    public void selectExpress(boolean value) {
        page.locator("(//input[@id='stampCheckbox0'])[1]")
                .setChecked(value);
    }

    public void selectXDock(boolean value) {
        page.locator("(//input[@id='stampCheckbox1'])[1]")
                .setChecked(value);
    }

    public void enterOrigin(String value) {
        selectAutoSuggestion(originCityInput(), value);
    }

    public void enterDestination(String value) {
        selectAutoSuggestion(destCityInput(), value);
    }

    public void enterQuantity(String qty) {
        quantityInput().fill(qty);
    }

    public void selectUnitType(String unitType) {
        unitTypeDropdown().selectOption(new SelectOption().setLabel(unitType));
    }

    public void enterPieces(String pieces) {
        piecesInput().fill(pieces);
    }

    public void enterDeclaredWeight(String weight) {
        declaredWeightInput().fill(weight);
    }

    public void enterDimensions(String l, String w, String h) {
        lengthInput().fill(l);
        widthInput().fill(w);
        heightInput().fill(h);
    }

    public void selectStackable(String value) {
        stackableDropdown().selectOption(new SelectOption().setLabel(value));
    }

    public void clickCalculate() {
        calculateBtn().click();
        page.waitForLoadState(LoadState.NETWORKIDLE);
    }

    /* ================= BUSINESS METHOD ================= */

    public void enterCWTData(String baseRateSheetName, String customerInfo, String nameofShipper,
                            String rateSheetName, boolean express,
                            boolean xdock, String originCity, String destCity, String qty,
                            String unitType, String pieces, String decWeight,
                            String length, String width, String height, String stackable) {

        selectBaseRateSheet(baseRateSheetName);
        enterCustomerInfo(customerInfo);
        enterShipper(nameofShipper);
        selectRateSheet(rateSheetName);

        selectExpress(express);
        selectXDock(xdock);

        enterOrigin(originCity);
        enterDestination(destCity);

        enterQuantity(qty);
        selectUnitType(unitType);

        enterPieces(pieces);
        enterDeclaredWeight(decWeight);

        enterDimensions(length, width, height);

        selectStackable(stackable);

        clickCalculate();
    }
}