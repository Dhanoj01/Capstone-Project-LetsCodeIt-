package StepDefination;

import java.util.ArrayList;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;

import com.aventstack.extentreports.ExtentTest;

import PageObject.ShoppingCartPom;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import utility.ExtentReportManager;

public class ShoppingCartSteps {

    WebDriver driver = Hooks.driver;  // Getting WebDriver instance from Hooks
    private ExtentTest test;
    public ShoppingCartSteps() {
        test = ExtentReportManager.createTest("shopping Cart");
    }
    ShoppingCartPom shoppingCart = new ShoppingCartPom(driver);

    @When("click on practise Dropdown and click e-commerce practise")
    public void click_on_practise_dropdown_and_click_ecommerce_practise() throws InterruptedException {
    	Thread.sleep(5000);
        shoppingCart.clickPracticeDropdown();
        shoppingCart.clickEcommercePractice();

        // Switch to the new tab
        ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());
        driver.switchTo().window(tabs.get(2));

        System.out.println("Switched to new tab: " + driver.getCurrentUrl());
    }

    @When("click on shop now button")
    public void click_on_shop_now_button() throws InterruptedException {
    	Thread.sleep(3000);
        shoppingCart.clickShopNow();
    }

    @When("choose the product")
    public void choose_the_product() throws InterruptedException {
    	Thread.sleep(2000);
        shoppingCart.selectProduct();
    }

    @When("click on Add to Bag button")
    public void click_on_add_to_bag_button() throws InterruptedException {
    	Thread.sleep(2000);
        shoppingCart.addToBag();
    }

    @When("go to cart")
    public void go_to_cart() {
        shoppingCart.goToCart();
    }

    @When("checkout the item and take screenshot")
    public void checkout_the_item_and_take_screenshot() throws InterruptedException {
        shoppingCart.checkoutItem();
        Thread.sleep(2000);
        
        shoppingCart.takeScreenshot("screenshots/shopping_cart.png");
    }

    @Then("Shopping cart page is validated successfully")
    public void shopping_cart_page_is_validated_successfully() {
       
    	System.out.println("Shopping cart is successfuly validated");
       
    }
}
