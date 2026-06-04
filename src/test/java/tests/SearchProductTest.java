package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.AmazonPage;
import utils.ScreenshotUtil;

public class SearchProductTest extends BaseTest {

    AmazonPage amazonPage;

    @Test(priority = 1)
    public void TC001_VerifySearchBoxDisplayed() {

        amazonPage = new AmazonPage(driver);

        Assert.assertTrue(
                amazonPage.isSearchBoxDisplayed());

        ScreenshotUtil.captureScreenshot(
                driver,
                "PASS_TC001_VerifySearchBoxDisplayed");
    }

    @Test(priority = 2)
    public void TC002_VerifySearchBoxEnabled() {

        amazonPage = new AmazonPage(driver);

        Assert.assertTrue(
                amazonPage.isSearchBoxEnabled());

        ScreenshotUtil.captureScreenshot(
                driver,
                "PASS_TC002_VerifySearchBoxEnabled");
    }

    @Test(priority = 3)
    public void TC003_VerifySearchButtonDisplayed() {

        amazonPage = new AmazonPage(driver);

        Assert.assertTrue(
                amazonPage.isSearchButtonDisplayed());

        ScreenshotUtil.captureScreenshot(
                driver,
                "PASS_TC003_VerifySearchButtonDisplayed");
    }

    @Test(priority = 4)
    public void TC004_SearchDumbbells() {

        amazonPage = new AmazonPage(driver);

        amazonPage.searchProduct("Dumbbells");

        Assert.assertTrue(
                amazonPage.isSearchResultDisplayed());

        ScreenshotUtil.captureScreenshot(
                driver,
                "PASS_TC004_SearchDumbbells");
    }

    @Test(priority = 5)
    public void TC005_SearchTreadmill() {

        amazonPage = new AmazonPage(driver);

        amazonPage.searchProduct("Treadmill");

        Assert.assertTrue(
                amazonPage.isSearchResultDisplayed());

        ScreenshotUtil.captureScreenshot(
                driver,
                "PASS_TC005_SearchTreadmill");
    }

    @Test(priority = 6)
    public void TC006_SearchYogaMat() {

        amazonPage = new AmazonPage(driver);

        amazonPage.searchProduct("Yoga Mat");

        Assert.assertTrue(
                amazonPage.isSearchResultDisplayed());

        ScreenshotUtil.captureScreenshot(
                driver,
                "PASS_TC006_SearchYogaMat");
    }

    @Test(priority = 7)
    public void TC007_SearchExerciseBike() {

        amazonPage = new AmazonPage(driver);

        amazonPage.searchProduct("Exercise Bike");

        Assert.assertTrue(
                amazonPage.isSearchResultDisplayed());

        ScreenshotUtil.captureScreenshot(
                driver,
                "PASS_TC007_SearchExerciseBike");
    }

    @Test(priority = 8)
    public void TC008_SearchInvalidProduct() {

        amazonPage = new AmazonPage(driver);

        amazonPage.searchProduct("InvalidXYZ123");

        ScreenshotUtil.captureScreenshot(
                driver,
                "PASS_TC008_SearchInvalidProduct");
    }

    @Test(priority = 9)
    public void TC009_SearchSpecialCharacters() {

        amazonPage = new AmazonPage(driver);

        amazonPage.searchProduct("@@@###");

        ScreenshotUtil.captureScreenshot(
                driver,
                "PASS_TC009_SearchSpecialCharacters");
    }

    @Test(priority = 10)
    public void TC010_VerifySearchResultsDisplayed() {

        amazonPage = new AmazonPage(driver);

        amazonPage.searchProduct("Resistance Bands");

        Assert.assertTrue(
                amazonPage.isSearchResultDisplayed());

        ScreenshotUtil.captureScreenshot(
                driver,
                "PASS_TC010_SearchResultsDisplayed");
    }
}