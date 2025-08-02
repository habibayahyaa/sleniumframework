package Tests;

import Pages.HomePage;
import Pages.SearchResults;
import org.testng.annotations.Test;

import java.time.Duration;

public class SearchResultsTest extends TestBase{
    HomePage homePage;
    SearchResults searchResultsPage;
    String checkInMonth = "October 2025";
    String checkOutMonth = "October 2025";
    String startDateValue = "1";
    String endDateValue = "15";
    String locationText = "Alexandria";

    @Test
    public void searchTolipHotel() {
        homePage = new HomePage(driver);
        searchResultsPage = new SearchResults(driver);

        homePage.performHotelSearch(checkInMonth, startDateValue, checkOutMonth, endDateValue, locationText);
        searchResultsPage.searchForTolipHotel();
    }
}