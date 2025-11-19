package StepDefination;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.aventstack.extentreports.ExtentTest;

import PageObject.AllCoursePom;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import utility.ExtentReportManager;

public class AllCourseStep {

    WebDriver driver = Hooks.driver;  // Getting WebDriver instance from Hooks
    private ExtentTest test;

    public AllCourseStep() {
        test = ExtentReportManager.createTest("All Course");
    }
    AllCoursePom allCoursePage = new AllCoursePom(driver);
    

    @When("navigate to all course page")
    public void navigate_to_all_course_page() throws InterruptedException {
    	Thread.sleep(5000);
        allCoursePage.goToAllCourses();
    }

    @When("verify the page title {string}")
    public void verify_the_page_title(String expectedTitle) {
        String actualTitle = allCoursePage.getPageTitle();

        // Convert both expected and actual titles to lowerCase before comparison
        Assert.assertEquals("Title validation failed!", expectedTitle.toLowerCase(), actualTitle.toLowerCase());
    }

    @When("go to Category Dropdown and choose to Software Development")
    public void go_to_category_dropdown_and_choose_software_development() throws InterruptedException {
    		Thread.sleep(5000);
        allCoursePage.selectCategory("Software Development");
    }

    @When("Go to search course and search JavaScript")
    public void go_to_search_course_and_search_JavaScript() throws InterruptedException {
    	
    	Thread.sleep(2000);
      // allCoursePage.searchCourse("JavaScript");
       System.out.println("element is disabled"); 
    	// driver.findElement(By.xpath("//*[@id=\"search\"]")).sendKeys("JavaScript");
       driver.findElement(By.xpath("//input[@placeholder='Search Course']")).sendKeys("javascript");
       driver.findElement(By.xpath("//button[@type='submit']")).click();
       Thread.sleep(2000);
       allCoursePage.takeScreenshot("screenshots/all_course_page.png");

    }

    @Then("All Course Page is validated successfully")
    public void all_course_page_is_validated_successfully() {
        System.out.println(" All Course Page Validated Successfully!");
    }
}
