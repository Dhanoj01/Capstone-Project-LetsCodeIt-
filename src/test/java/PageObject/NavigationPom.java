package PageObject;

import java.time.Duration; // ✅ Correct import

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class NavigationPom {

    public WebDriver ldriver;

    public NavigationPom(WebDriver rdriver) {
        ldriver = rdriver;
        PageFactory.initElements(ldriver, this);
    }

    @FindBy(linkText = "HOME")
    WebElement HomeLink;

    @FindBy(xpath = "//a[@href='/courses']")
    WebElement AllCourseLink;
    
    @FindBy(linkText = "INTERVIEW")
    WebElement InterviewLink;
    
    @FindBy(linkText = "SUPPORT")
    WebElement SupportLink;
    
    @FindBy(linkText = "BLOG")
    WebElement BlogLink;
    
    

    public void clickOnHomeLink() {
        WebDriverWait wait = new WebDriverWait(ldriver, Duration.ofSeconds(10)); // ✅ Corrected Duration usage
        WebElement homeLink = wait.until(ExpectedConditions.elementToBeClickable(HomeLink));
        homeLink.click();
    }

    public void clickOnAllCourseButton() {
        AllCourseLink.click();
    }
    
    public void clickInterviewLink() {
        InterviewLink.click();
    } 
    
    public void clickOnSupportLink() {
        SupportLink.click();
    } 
    
    public void clickOnBlogLink() {
        BlogLink.click();
    }
}
