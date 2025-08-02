package Tests;

import Data.ExcelReader;
import Pages.DetailsPage;
import Pages.HomePage;
import Pages.LastPage;
import Pages.SearchResults;
import org.testng.Assert; // This import is technically not needed if all hard asserts are removed, but can stay if you plan to use hard asserts elsewhere.
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert; // Import SoftAssert

import java.io.IOException;
import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Locale; // For month parsing

public class DetailsTest extends TestBase {

    @DataProvider(name = "excelData")
    public Object[][] readExcel() {
        return ExcelReader.getExcelData("Sheet1");
    }

    @Test(dataProvider = "excelData")
    public void detailsTest(String checkInDay, String checkInMonth, String checkInYear,
                            String checkOutDay, String checkOutMonth, String checkOutYear,
                            String location, String quantity, String bedPreference) {

        SoftAssert softAssert = new SoftAssert(); // Create SoftAssert instance

        // Original parsing for Excel data cleanup
        checkInDay = checkInDay.split("\\.")[0];
        checkInYear = checkInYear.split("\\.")[0];
        checkOutDay = checkOutDay.split("\\.")[0];
        checkOutYear = checkOutYear.split("\\.")[0];
        quantity = quantity.split("\\.")[0];

        HomePage homePage = new HomePage(driver);
        homePage.performHotelSearch(checkInMonth + " " + checkInYear, checkInDay,
                checkOutMonth + " " + checkInYear, checkOutDay, location);

        SearchResults searchResultsPage = new SearchResults(driver);
        searchResultsPage.searchForTolipHotel();

        DetailsPage detailsPage = new DetailsPage(driver);

        // Change existing assertion to soft assertion
        String actualHotelName = detailsPage.completeRoomSelection(quantity, bedPreference);
        softAssert.assertEquals(actualHotelName, "Tolip Hotel Alexandria", "Hotel Name displayed after selection mismatch.");

        LastPage lastPage = new LastPage(driver);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5)); // Ensure the page is loaded after redirection

        List<String> bookingDetails = lastPage.getAndPrintBookingDetails();

        // Extracting values from bookingDetails list based on their order in LastPage.java
        String actualCheckinDateRaw = bookingDetails.get(0).replace("Check-in Date: ", "");
        String actualCheckoutDateRaw = bookingDetails.get(1).replace("Check-out Date: ", "");
        String actualAdults = bookingDetails.get(2).replace("Number of Adults: ", "");
        String actualRooms = bookingDetails.get(3).replace("Number of Rooms: ", "");
        String actualHotelNameFromBooking = bookingDetails.get(4).replace("Hotel Name: ", "");

        // --- Date Formatting for Comparison (Expected vs. Actual) ---
        // Expected format from utag_data is "YYYY-MM-DD"
        DateTimeFormatter monthFormatter = DateTimeFormatter.ofPattern("MMMM", Locale.ENGLISH);
        int monthIn = LocalDate.parse(checkInMonth, monthFormatter).getMonthValue();
        int monthOut = LocalDate.parse(checkOutMonth, monthFormatter).getMonthValue();

        String expectedCheckinDateFormatted = String.format("%s-%02d-%02d", checkInYear, monthIn, Integer.parseInt(checkInDay));
        String expectedCheckoutDateFormatted = String.format("%s-%02d-%02d", checkOutYear, monthOut, Integer.parseInt(checkOutDay));

        // --- Inferred Adults from Bed Preference ---
        // Assuming "2 single beds" or "large double bed" both imply 2 adults for a room booking
        String expectedAdults;
        if (bedPreference.equalsIgnoreCase("2 single beds") || bedPreference.equalsIgnoreCase("large double bed")) {
            expectedAdults = "2";
        } else {
            expectedAdults = "1"; // Default for other cases, if applicable
        }

        // --- Soft Assertions for Booking Details from LastPage ---
        softAssert.assertEquals(actualCheckinDateRaw, expectedCheckinDateFormatted, "Check-in Date mismatch in booking details.");
        softAssert.assertEquals(actualCheckoutDateRaw, expectedCheckoutDateFormatted, "Check-out Date mismatch in booking details.");
        softAssert.assertEquals(actualAdults, expectedAdults, "Number of Adults mismatch in booking details.");
        softAssert.assertEquals(actualRooms, quantity, "Number of Rooms mismatch in booking details.");
        softAssert.assertEquals(actualHotelNameFromBooking, "Tolip Hotel Alexandria", "Hotel Name mismatch in booking details.");


        softAssert.assertAll();
    }
}