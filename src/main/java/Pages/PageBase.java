package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class PageBase {
    protected WebDriver driver;
    protected WebDriverWait wait;

    public PageBase(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver,this);
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void closePopup() {
        try {
            WebElement closePopup = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//button[@aria-label='Dismiss sign in information.']")));
            closePopup.click();
        } catch (TimeoutException e) {
            // Popup not found, continuing. (print statement removed)
        }
    }
}