
package tests;

import base.BaseTest;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CourseDetailsPage;
import pages.CoursesPage;
import pages.HomePage;
import pages.SignUpPage;

public class SearchTests extends BaseTest {

    @Test
    public void verifySearchWithValidKeyword() {
        HomePage home = new HomePage(driver, wait);
        home.searchAndSelectFromAutoComplete("كيف تنضم إلى البنك");
        wait.until(ExpectedConditions.titleContains("كيف"));
        Assert.assertTrue(driver.getTitle().contains("كيف تنضم إلى البنك"));
    }

    @Test
    public void verifyOpenCourseDetailsPage() {
        HomePage homePage = new HomePage(driver, wait);
        CoursesPage coursesPage = new CoursesPage(driver, wait);
        CourseDetailsPage courseDetailsPage = new CourseDetailsPage(driver, wait);
        homePage.openAllCourses();
        coursesPage.openAnyCourse();
        Assert.assertTrue(courseDetailsPage.isCourseDetailsPageOpened(), "Course details page did not open");
        Assert.assertTrue(courseDetailsPage.isAboutCourseSectionDisplayed(), "'حول الدورة التدريبية' section is not displayed");
    }

    @Test
    public void verifyOpenRegistrationPag() {
        HomePage homePage = new HomePage(driver, wait);
        homePage.clickJoinUsButton();
        Assert.assertTrue(driver.getCurrentUrl().contains("/signup"));
    }

    @Test
    public void verifyRegisterWithEmptyUsername() {
        HomePage homePage = new HomePage(driver, wait);
        SignUpPage signUpPage = new SignUpPage(driver, wait);
        homePage.clickJoinUsButton();
        signUpPage.fillRegestrationData();
        Assert.assertTrue(signUpPage.isErrorMessageDisplayed(), "'اسم المستخدم مطلوب' Error message is not displayed");
    }
}
