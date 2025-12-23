package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.util.List;

public class CoursesPage {

    private WebDriver driver;
    private WebDriverWait wait;

    public CoursesPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    private By courseCards = By.xpath("//div[contains(@class,'course-card')]");

    public void openAnyCourse() {
        List<WebElement> courses = wait.until(
                ExpectedConditions.visibilityOfAllElementsLocatedBy(courseCards)
        );
        courses.get(0).click(); // click first available course
    }
}
