package Tests;

import Pages.HomePage;
import org.testng.annotations.Test;

import java.time.Duration;

public class HomePageTest extends TestBase {
    String checkInMonth = "October 2025";
    String checkOutMonth = "October 2025";
    String startDateValue = "1";
    String endDateValue = "15";
    String locationText = "Alexandria";

    HomePage homePage;

    @Test
    public void userCanSearchSuccessfully() {
        homePage = new HomePage(driver);
        homePage.performHotelSearch(checkInMonth, startDateValue, checkOutMonth, endDateValue, locationText);
    }
}