package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomePage {

    private WebDriver driver;
    private WebDriverWait wait;

    public HomePage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    // Locators
    By searchInput = By.xpath("//input[@type='search']");
    By autoCompleteOption = By.xpath("//li[contains(.,'كيف تنضم')]");
    By searchButton = By.xpath("//div[contains(@class,'search-button')]//a");
    By joinUsButton = By.xpath("//button[contains(@class,'navbar_btn_signup') and normalize-space(.)='انضم لنا']");
    By joinAsStudent = By.xpath("//div[contains(@class,'btn') and contains(normalize-space(),'انضم لنا كطالب')]");
    By allCoursesLink = By.xpath("//*[contains(text(),'دوراتنا التدريبية')]");

    public void openAllCourses() {
        wait.until(ExpectedConditions.elementToBeClickable(allCoursesLink)).click();
    }

    public void clickJoinUsButton() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(joinUsButton)).click();
        driver.findElement(joinAsStudent).click();
    }

    public void searchAndSelectFromAutoComplete(String keyword) {

        WebElement input = wait.until(
                ExpectedConditions.elementToBeClickable(searchInput)
        );
        input.clear();
        input.sendKeys(keyword);

        WebElement option = wait.until(
                ExpectedConditions.presenceOfElementLocated(autoCompleteOption)
        );

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].click();", option);

        driver.findElement(searchButton).click();
    }
}
