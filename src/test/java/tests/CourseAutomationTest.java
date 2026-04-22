package tests;

import org.testng.annotations.Test;

import base.BaseTest;
import pages.HomePage;
import pages.SearchResultsPage;
import pages.BusinessPage;
import pages.ContactSalesPage;

public class CourseAutomationTest extends BaseTest {

    @Test
    public void automateCourseraContactSalesFlow() {

        // 1. Search Web Development courses
        HomePage homePage = new HomePage(driver);
        homePage.searchWebDevelopment(driver);

        // 2. Extract courses & language filters
        SearchResultsPage resultsPage = new SearchResultsPage(driver);
        resultsPage.extractCourses();
        resultsPage.applyLanguageFilter(driver);

        // 3. Navigate to For Businesses
        BusinessPage businessPage = new BusinessPage(driver);
        businessPage.goToBusiness(driver);

        // 4. Validate Contact Sales form & take final screenshot
        ContactSalesPage contactSalesPage = new ContactSalesPage(driver);
        contactSalesPage.fillFormAndValidate(driver);
    }
}