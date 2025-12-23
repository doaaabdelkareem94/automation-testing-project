package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class SignUpPage {
    private WebDriver driver;
    private WebDriverWait wait;

    By name = By.id("name");
    By username = By.id("username");
    By countryList = By.id("country-select");
    By countryItem = By.xpath("//li[@role='option' and normalize-space(.)='مصر']");
    By genderList = By.id("gender-select");
    By genderItem = By.xpath("//li[@role='option' and normalize-space(.)='ذكر']");
    By governmentList = By.id("government-select");
    By governmentItem = By.xpath("//li[@role='option' and normalize-space(.)='القاهرة']");
    By email = By.id("email");
    By phoneNumber = By.id("phone_number");
    By password = By.id("password");
    By confirmPassword = By.id("confirmPassword");
    By createButton = By.cssSelector("button.signup--btn");
    By errorMessage = By.xpath("//*[contains(text(),'اسم المستخدم مطلوب')]");

    public SignUpPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    public void fillRegestrationData() {

        wait.until(ExpectedConditions.visibilityOfElementLocated(name)).sendKeys("Doaa");

        wait.until(ExpectedConditions.elementToBeClickable(countryList)).click();
        wait.until(ExpectedConditions.elementToBeClickable(countryItem)).click();

        wait.until(ExpectedConditions.elementToBeClickable(genderList)).click();
        wait.until(ExpectedConditions.elementToBeClickable(genderItem)).click();

        wait.until(ExpectedConditions.elementToBeClickable(governmentList)).click();
        wait.until(ExpectedConditions.elementToBeClickable(governmentItem)).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(email)).sendKeys("Doaa@test.com");

        wait.until(ExpectedConditions.visibilityOfElementLocated(phoneNumber)).sendKeys("0123456789");

        wait.until(ExpectedConditions.visibilityOfElementLocated(password)).sendKeys("P@ssw0rd");

        wait.until(ExpectedConditions.visibilityOfElementLocated(confirmPassword)).sendKeys("P@ssw0rd");

        WebElement acceptLabel = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//input[@id='accept']/ancestor::label")
                )
        );
        acceptLabel.click();

        // ---- SAFE SUBMIT CLICK ----
        safeClick(createButton);
    }

    private void safeClick(By locator) {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

        // استنى أي overlay يختفي
        wait.until(driver ->
                driver.findElements(
                        By.cssSelector(".MuiBackdrop-root, .MuiSnackbar-root, .MuiDialog-root")
                ).stream().noneMatch(WebElement::isDisplayed)
        );

        WebElement element = wait.until(
                ExpectedConditions.presenceOfElementLocated(locator)
        );

        // Scroll للعنصر
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block:'center'});",
                element
        );

        // JS Click (حل نهائي)
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].click();",
                element
        );
    }

    public boolean isErrorMessageDisplayed() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(errorMessage)
        ).isDisplayed();
    }


}
