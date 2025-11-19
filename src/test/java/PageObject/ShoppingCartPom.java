package PageObject;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ShoppingCartPom {

    public WebDriver ldriver;

    public ShoppingCartPom(WebDriver rdriver) {
        ldriver = rdriver;
        PageFactory.initElements(ldriver, this);
    }

    // ✅ Locators
    @FindBy(linkText = "PRACTICE")
    WebElement practiceDropdown;

    @FindBy(linkText = "eCommerce Practice")
    WebElement ecommercePracticeLink;

    @FindBy(xpath = "//button[text()='shop now']")
    WebElement shopNowButton;

    @FindBy(xpath = "//img[@src='/products/woman1.jpeg']")
    WebElement firstProduct;

    @FindBy(xpath = "//button[text()='Add to Bag']")
    WebElement addToBagButton;

    @FindBy(xpath = "//button[@aria-label='Cart']")
    WebElement cartButton;

    @FindBy(xpath = "//button[text()='checkout']")
    WebElement checkoutButton;
    
    @FindBy(xpath = "//button[text()='checkout']")
    WebElement finallCheckoutButton;


    // ✅ Actions
    public void clickPracticeDropdown() {
        practiceDropdown.click();
    }

    public void clickEcommercePractice() {
        ecommercePracticeLink.click();
    }

    public void clickShopNow() {
        shopNowButton.click();
    }

    public void selectProduct() {
        firstProduct.click();
    }

    public void addToBag() {
        addToBagButton.click();
    }

    public void goToCart() {
        cartButton.click();
    }

    public void checkoutItem() throws InterruptedException {
        checkoutButton.click();
        Thread.sleep(2000);
        finallCheckoutButton.click();
    }

   

    public void takeScreenshot(String filePath) {
        TakesScreenshot ts = (TakesScreenshot) ldriver;
        File srcFile = ts.getScreenshotAs(OutputType.FILE);
        File destFile = new File(filePath);
        try {
            FileUtils.copyFile(srcFile, destFile);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
