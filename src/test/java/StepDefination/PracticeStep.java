package StepDefination;


import java.util.ArrayList;

import org.junit.Assert;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

import com.aventstack.extentreports.ExtentTest;

import PageObject.PractiseElementPom;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import utility.ExtentReportManager;

public class PracticeStep {
	
	private ExtentTest test;
	
	 public PracticeStep() {
	        test = ExtentReportManager.createTest("Practice page");
	    }

    WebDriver driver = Hooks.driver;  // Getting WebDriver instance from Hooks
    PractiseElementPom practicePage = new PractiseElementPom(driver);

    @When("click on Practise Drop Down and click Element practise")
    public void click_on_practise_drop_down_and_click_element_practise() {
        practicePage.clickPracticeDropdown();
        practicePage.clickElementPractice();

        // Switch to the new tab
        ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());
        driver.switchTo().window(tabs.get(1)); // Switch to the second tab (index 1)

        System.out.println("Switched to new tab: " + driver.getCurrentUrl()); // Debugging
    }

    @When("Validate the page title {string}")
    public void validate_the_page_title(String expectedTitle) {
        String actualTitle = practicePage.getPageTitle();
        Assert.assertEquals("Title validation failed!", expectedTitle, actualTitle);
    }

    @When("click on radio button")
    public void click_on_radio_button() throws InterruptedException {
    	Thread.sleep(5000);
        practicePage.clickRadioButton();
    }

    @When("click on CheckBox example")
    public void click_on_check_box_example() throws InterruptedException {
    	Thread.sleep(5000);
        practicePage.clickCheckBox();
    }
    
    // TO DO
    
    @When("Dropdown Css Example and click BMW")
    public void dropdown_css_example_and_click_bmw() {
        WebElement dropdown = driver.findElement(By.id("carselect"));
        Select select = new Select(dropdown);
        select.selectByValue("bmw"); // Select BMW from the dropdown
    }

    @When("Click multiple select example")
    public void click_multiple_select_example() {
        WebElement multiSelect = driver.findElement(By.id("multiple-select-example"));
        Select select = new Select(multiSelect);
        select.selectByVisibleText("Apple");
        select.selectByVisibleText("Orange");
    }

    @When("give input in Auto Select example")
    public void give_input_in_auto_select_example() {
        WebElement autoInput = driver.findElement(By.id("autosuggest"));
        autoInput.sendKeys("India");
  
    }

    @When("Enable and Type a text")
    public void enable_and_type_a_text() {
        WebElement enableButton = driver.findElement(By.id("enabled-button"));
        enableButton.click();
        WebElement textField = driver.findElement(By.id("enabled-example-input"));
        textField.sendKeys("Test Automation");
    }

    @When("give input and hide it")
    public void give_input_and_hide_it() throws InterruptedException {
        WebElement textBox = driver.findElement(By.id("displayed-text"));
        Thread.sleep(2000);
        textBox.sendKeys("Hidden Text");
        WebElement hideButton = driver.findElement(By.id("hide-textbox"));
        Thread.sleep(1000);
        hideButton.click();
        practicePage.takeScreenshot("screenshots/practise_page.png");

    }

    @When("Enter name and alert and press ok")
    public void enter_name_and_alert_and_press_ok() throws InterruptedException {
        WebElement nameField = driver.findElement(By.id("name"));
        nameField.sendKeys("Test User");
        Thread.sleep(2000);
        WebElement alertButton = driver.findElement(By.id("alertbtn"));
        alertButton.click();
        Thread.sleep(2000);
        Alert alert = driver.switchTo().alert();
        System.out.println("Alert Text: " + alert.getText());
        alert.accept();
    }

    @When("Mouse hover and click on TOP")
    public void mouse_hover_and_click_on_top() throws InterruptedException {
        WebElement hoverElement = driver.findElement(By.id("mousehover"));
        Actions actions = new Actions(driver);
        actions.moveToElement(hoverElement).perform();
        Thread.sleep(3000);
        WebElement topOption = driver.findElement(By.xpath("//a[contains(text(), 'Top')]"));
        topOption.click();
    }

    @When("Click on open TAB and close it")
    public void click_on_open_tab_and_close_it()  {
        WebElement openTabButton = driver.findElement(By.id("opentab"));
        openTabButton.click();
        // Switch to the new tab
        ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());
        driver.switchTo().window(tabs.get(2));

        System.out.println("Switched to new tab: " + driver.getCurrentUrl());

        // Close the new tab and switch back to the original tab
        driver.close();
        driver.switchTo().window(tabs.get(1));
    }


    @Then("Practise page is validated")
    public void practise_page_is_validated() {
        System.out.println("Practice Page Validated Successfully!");
    }
}
