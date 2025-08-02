package Pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;

import java.time.Duration;

public class DetailsPage extends PageBase {

    public DetailsPage(WebDriver driver) {
        super(driver);
    }

    @FindBy(id = "hprt_nos_select_78883120_386871369_0_33_0_131741")
    WebElement roomQuantityDropdown;

    @FindBy(xpath = "//h2[text()='Tolip Hotel Alexandria']")
    WebElement hotelNameElement;

    @FindBy(xpath = "//input[@type='radio' and @value='1' and @name='bedPreference_78883120']")
    WebElement singleBedsRadioButton;

    @FindBy(xpath = "//input[@type='radio' and @value='2' and @name='bedPreference_786871369']")
    WebElement largeDoubleBedRadioButton;

    @FindBy(xpath = "//span[normalize-space(text())='Special Offer - Deluxe Room with City View - Egyptians and Residents Only']")
    WebElement specialOfferLabel;

    public void selectRoomQuantity(String quantity) {
        wait.until(ExpectedConditions.visibilityOf(roomQuantityDropdown));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", roomQuantityDropdown);
        Select amountSelect = new Select(roomQuantityDropdown);
        int index = Integer.parseInt(quantity);
        amountSelect.selectByIndex(index);
    }

    public void selectBedPreference(String bedPreference) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", specialOfferLabel);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

        if (bedPreference.equalsIgnoreCase("2 single beds")) {
            singleBedsRadioButton.click();
        } else {
            largeDoubleBedRadioButton.click();
        }
    }

    public String completeRoomSelection(String quantity, String bedPreference) {
        String originalWindow = driver.getWindowHandle();
        wait.until(driver -> driver.getWindowHandles().size() > 1);

        for (String windowHandle : driver.getWindowHandles()) {
            if (!windowHandle.equals(originalWindow)) {
                driver.switchTo().window(windowHandle);
                break;
            }
        }

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

        String name = hotelNameElement.getText();

        selectBedPreference(bedPreference);
        selectRoomQuantity(quantity);

        By spinnerLocator = By.cssSelector("button[data-popover-content-id='submit_cta_holder_button_tooltip'] .bui-button__loader .bui-spinner");
        By reserveButtonBy = By.cssSelector("button.txp-bui-main-pp.bui-button--primary.js-reservation-button");

        try {
            wait.until(ExpectedConditions.invisibilityOfElementLocated(spinnerLocator));
        } catch (TimeoutException e) {
            // Spinner did not disappear within the timeout. Proceeding with button click anyway.
        }

        WebElement finalReserveBtn = null;
        try {
            finalReserveBtn = wait.until(ExpectedConditions.elementToBeClickable(reserveButtonBy));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", finalReserveBtn);
            finalReserveBtn.click();
        } catch (TimeoutException e) {
            try {
                finalReserveBtn = wait.until(ExpectedConditions.presenceOfElementLocated(reserveButtonBy));
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", finalReserveBtn);
                ((JavascriptExecutor) driver).executeScript("arguments[0].click();", finalReserveBtn);
            } catch (Exception jsClickException) {
                throw new RuntimeException("Failed to click reservation button after multiple attempts.", jsClickException);
            }
        }
        return name;
    }
}