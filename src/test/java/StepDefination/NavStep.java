package StepDefination;

import java.time.Duration;
import org.openqa.selenium.WebDriver;
import com.aventstack.extentreports.ExtentTest;
import PageObject.NavigationPom;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import utility.ExtentReportManager;

public class NavStep {

	public WebDriver driver;
	public NavigationPom navigationpg;
	private ExtentTest test;
	   

	public NavStep() {
		this.driver = Hooks.driver;
		test = ExtentReportManager.createTest("practise page");  
		navigationpg = new NavigationPom(driver);
	}

	@When("Navigate to home page")
	public void navigate_to_home_page() throws InterruptedException {
		Thread.sleep(5000);
		System.out.println("user is in home");
		navigationpg.clickOnHomeLink();
	}

	@When("Navigate to All Course")
	public void navigate_to_all_course() throws InterruptedException {
		Thread.sleep(5000);
		navigationpg.clickOnAllCourseButton();
		System.out.println("user is in all course");

	}
	
	@When("Navigate to Interview Section")
	public void navigate_to_interview_section() {
	    try {
			Thread.sleep(2000);
		} catch (InterruptedException e) {
	
			e.printStackTrace();
		}
	    navigationpg.clickInterviewLink();
	}

	@When("Navigate to Support Section")
	public void navigate_to_support_section() throws InterruptedException {
		Thread.sleep(2000);
	    navigationpg.clickOnSupportLink();
	}

	@When("Navigate to Blog")
	public void navigate_to_blog() {
		try {
			Thread.sleep(2000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	    navigationpg.clickOnBlogLink();
	}

	@Then("Successfully navigation validated")
	public void successfully_navigation_validated() {
		System.out.println("User successfully navigated.");
	}
}
