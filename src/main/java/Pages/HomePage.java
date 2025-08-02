package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import java.time.Duration;
import java.util.List;

public class HomePage extends PageBase{

    public HomePage(WebDriver driver) {
        super(driver);
    }
    @FindBy (id=":rh:")
    WebElement destinationInput;

    @FindBy (xpath= "//button[@data-testid='searchbox-dates-container']\n")
    WebElement datesSelectionButton;

    @FindBy(xpath = "//button[@type='submit']")
    WebElement searchButton;

    @FindBy(xpath="//button[@aria-label='Next month']")
    WebElement nextMonthArrowButton;

    @FindBy(xpath="//h3[@aria-live='polite']")
    WebElement currentMonthDisplay;

    @FindBy(xpath="(//tbody)[1]//tr/td/span")
    List<WebElement> calendarDays;

    public void selectDates(String checkInMonthYear, String checkInDayValue, String checkOutMonthYear, String checkOutDayValue) {
        datesSelectionButton.click();

        while (true) {
            String month = currentMonthDisplay.getText();
            if (checkInMonthYear.equals(month)) {
                break;
            } else {
                nextMonthArrowButton.click();
            }
        }

        for (WebElement day : calendarDays) {
            String dayText = day.getText();
            if (checkInDayValue.equals(dayText)) {
                day.click();
                break;
            }
        }

        while (true) {
            String month = currentMonthDisplay.getText();
            if (checkOutMonthYear.equals(month)) {
                break;
            } else {
                nextMonthArrowButton.click();
            }
        }

        for (WebElement endDay : calendarDays) {
            String dayText = endDay.getText();
            if (checkOutDayValue.equals(dayText)) {
                endDay.click();
                break;
            }
        }
    }

    public void enterLocation(String locationText) {
        destinationInput.sendKeys(locationText);
    }

    public void clickSearchButton() {
        searchButton.click();
    }

    public void performHotelSearch(String checkInMonthYear, String checkInDayValue, String checkOutMonthYear, String checkOutDayValue, String locationText) {
        super.closePopup();
        this.enterLocation(locationText);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        this.selectDates(checkInMonthYear, checkInDayValue, checkOutMonthYear, checkOutDayValue);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        this.clickSearchButton();
    }
}