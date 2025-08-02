package Pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;

public class SearchResults extends PageBase {

    public SearchResults(WebDriver driver) {
        super(driver);
    }

    @FindBy(xpath = "//*[@alt='Tolip Hotel Alexandria']")
    WebElement tolipHotelImage;

    @FindBy(xpath = "//a[contains(@href, 'royal-tulip-alexandria') and contains(@data-testid, 'availability')]")
    WebElement seeAvailabilityButton;

    public void searchForTolipHotel() {
        JavascriptExecutor jse = (JavascriptExecutor) driver;
        jse.executeScript("arguments[0].scrollIntoView(true);", tolipHotelImage);

        super.closePopup();

        wait.until(ExpectedConditions.elementToBeClickable(seeAvailabilityButton));

        try {
            seeAvailabilityButton.click();
        } catch (ElementClickInterceptedException e) {
            jse.executeScript("arguments[0].click();", seeAvailabilityButton);
        }
    }
}