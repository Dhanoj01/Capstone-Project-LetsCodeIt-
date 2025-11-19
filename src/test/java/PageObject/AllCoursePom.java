package PageObject;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.io.IOException;
import java.time.Duration;


public class AllCoursePom {

    WebDriver driver;
    WebDriverWait wait;

    // Constructor
    public AllCoursePom(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10)); // Initialize WebDriverWait
        PageFactory.initElements(driver, this);
    }

    // **Web Elements**
    @FindBy(linkText = "ALL COURSES")
    WebElement allCoursesLink;

    @FindBy(linkText = "ALL COURSES")
    WebElement pageTitle;

    @FindBy(className = "categories")
    WebElement categoryDropdown;

    @FindBy(id = "search")
    WebElement searchBox;

    @FindBy(xpath = "//*[@id=\"search\"]/div/button/i")
    WebElement searchButton;

    // **Methods for Actions**
    public void goToAllCourses() {
        allCoursesLink.click();
    }

    public String getPageTitle() {
        return pageTitle.getText();
    }

    public void selectCategory(String category) {
        Select select = new Select(categoryDropdown);
        select.selectByVisibleText(category);
    }

    public void searchCourse(String courseName) throws InterruptedException {
    	
    	   if (!searchBox.isDisplayed()) {
    	        System.out.println("⚠️ Search box is not displayed!");
    	    }
    	    if (!searchBox.isEnabled()) {
    	        System.out.println("⚠️ Search box is not enabled!");
    	    }
    	 wait.until(ExpectedConditions.visibilityOf(searchBox));  // Wait for visibility
         wait.until(ExpectedConditions.elementToBeClickable(searchBox));  // Ensure it's clickable
    	 Thread.sleep(5000);
        searchBox.sendKeys(courseName);
        searchButton.click();
    }
    
    public void takeScreenshot(String filePath) {
        TakesScreenshot ts = (TakesScreenshot) driver;
        File srcFile = ts.getScreenshotAs(OutputType.FILE);
        File destFile = new File(filePath);
        try {
            FileUtils.copyFile(srcFile, destFile);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
