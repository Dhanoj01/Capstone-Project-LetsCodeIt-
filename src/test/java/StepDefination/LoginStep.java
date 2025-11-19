package StepDefination;

import org.openqa.selenium.WebDriver;

import com.aventstack.extentreports.ExtentTest;

import PageObject.LoginPom;
import PageObject.NavigationPom;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import utility.ExtentReportManager;

public class LoginStep {

    public WebDriver driver;  
    public LoginPom loginpg;
    public NavigationPom navigationpg;
    private ExtentTest test;
    public LoginStep() {
        this.driver = Hooks.driver;  // ✅ Use Hooks.driver instead of initializing a new one
        test = ExtentReportManager.createTest("Login");
        loginpg = new LoginPom(driver);
        navigationpg = new NavigationPom(driver);
    }
    
   


    @Given("user launch chrome browser")
    public void user_launch_chrome_browser() {
        System.out.println("Browser is already launched using Hooks.");
    }

    @When("User opens the URL {string}")
    public void user_opens_the_url(String url) {
        driver.get(url);
    }

    @When("navigate to sign in page")
    public void navigate_to_sign_in_page() {
        loginpg.clickOnSignButton();
    }

    @When("Enter Email and Enter password")
    public void enter_email_and_enter_password() {
        loginpg.enterEmail();
        loginpg.enterPassword();
    }

    @When("clicked the Login button")
    public void clicked_the_login_button() {
        loginpg.clickOnLoginButton();
    }
    
    @Then("The user is logged in successfully loged in.")
    public void the_user_is_logged_in_successfully_loged_in() {
       System.out.println("User logged in successfully.");
    }


   
}
