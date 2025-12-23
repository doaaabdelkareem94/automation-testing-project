package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CourseDetailsPage {

    private WebDriver driver;
    private WebDriverWait wait;

    public CourseDetailsPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    private By aboutCourseSection = By.xpath("//*[contains(text(),'حول الدورة التدريبية')]");

    public boolean isCourseDetailsPageOpened() {
        return wait.until(ExpectedConditions.urlContains("details/course"));
    }

    public boolean isAboutCourseSectionDisplayed() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(aboutCourseSection)
        ).isDisplayed();
    }
}
