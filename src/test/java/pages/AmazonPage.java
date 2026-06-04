package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class AmazonPage {

    WebDriver driver;
    WebDriverWait wait;

    public AmazonPage(WebDriver driver) {

        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    private By searchBox =
            By.id("twotabsearchtextbox");

    private By searchButton =
            By.id("nav-search-submit-button");


    private By firstProductName =
            By.xpath("(//div[@data-component-type='s-search-result']//h2)[1]");

    // First Product Price
    private By firstProductPrice =
            By.xpath("(//span[@class='a-price-whole'])[1]");

    // First Product Rating
    private By firstProductRating =
            By.xpath("(//span[contains(@class,'a-icon-alt')])[1]");

    // First Product Reviews
    private By firstProductReviews =
            By.xpath("(//a[contains(@href,'customerReviews')]//span)[1]");

    public boolean isSearchBoxDisplayed() {

        return wait.until(
                        ExpectedConditions.visibilityOfElementLocated(searchBox))
                .isDisplayed();
    }

    public boolean isSearchBoxEnabled() {

        return driver.findElement(searchBox).isEnabled();
    }

    public boolean isSearchButtonDisplayed() {

        return driver.findElement(searchButton).isDisplayed();
    }

    public boolean isSearchButtonEnabled() {

        return driver.findElement(searchButton).isEnabled();
    }

    public void searchProduct(String product) {

        driver.get("https://www.amazon.com");

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(searchBox));

        driver.findElement(searchBox).clear();

        driver.findElement(searchBox).sendKeys(product);

        driver.findElement(searchButton).click();
    }

    public boolean isSearchResultDisplayed() {

        try {

            wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            firstProductName));

            return true;

        } catch (Exception e) {

            return false;
        }
    }

    public String getProductName() {

        return wait.until(
                        ExpectedConditions.visibilityOfElementLocated(
                                firstProductName))
                .getText();
    }

    public String getPrice() {

        return wait.until(
                        ExpectedConditions.visibilityOfElementLocated(
                                firstProductPrice))
                .getText();
    }

    public String getRating() {

        return wait.until(
                        ExpectedConditions.visibilityOfElementLocated(
                                firstProductRating))
                .getText();
    }

    public String getReviews() {

        return wait.until(
                        ExpectedConditions.visibilityOfElementLocated(
                                firstProductReviews))
                .getText();
    }
}