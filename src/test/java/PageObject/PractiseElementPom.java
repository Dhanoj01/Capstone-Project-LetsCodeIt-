package PageObject;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class PractiseElementPom {

    public WebDriver ldriver;

    public PractiseElementPom(WebDriver rdriver) {
        ldriver = rdriver;
        PageFactory.initElements(ldriver, this);
    }

    // ✅ Locators
    @FindBy(linkText = "PRACTICE")
    WebElement practiceDropdown;

    @FindBy(css = "a.dynamic-link[href='/practice']")
    WebElement elementPracticeLink;

    @FindBy(css = "h1[data-uniqid='1621702280245']")
    WebElement pageTitle;

    @FindBy(css = "input#bmwradio")
    WebElement radioButton;

    @FindBy(css = "input#bmwcheck")
    WebElement checkBox;
    
    // TO DO
    
    @FindBy(id = "carselect")
    WebElement dropdown;

    @FindBy(id = "multiple-select-example")
    WebElement multiSelect;

    @FindBy(id = "autosuggest")
    WebElement autoSuggestInput;

    @FindBy(id = "enabled-button")
    WebElement enableButton;

    @FindBy(id = "enabled-example-input")
    WebElement enabledTextBox;

    @FindBy(id = "displayed-text")
    WebElement displayedTextBox;

    @FindBy(id = "hide-textbox")
    WebElement hideButton;

    @FindBy(id = "name")
    WebElement nameField;

    @FindBy(id = "alertbtn")
    WebElement alertButton;

    @FindBy(id = "mousehover")
    WebElement mouseHoverElement;

    @FindBy(xpath = "//a[contains(text(), 'Top')]")
    WebElement topOption;

    @FindBy(id = "opentab")
    WebElement openTabButton;

    // ✅ Actions
    public void clickPracticeDropdown() {
        practiceDropdown.click();
    }

    public void clickElementPractice() {
        elementPracticeLink.click();
    }

    public String getPageTitle() {
        return pageTitle.getText();
    }

    public void clickRadioButton() {
        radioButton.click();
    }

    public void clickCheckBox() {
        checkBox.click();
    }
    
    //TO DO
    public void selectDropdownBMW() {
        Select select = new Select(dropdown);
        select.selectByValue("bmw");
    }

    public void selectMultipleOptions() {
        Select select = new Select(multiSelect);
        select.selectByVisibleText("Apple");
        select.selectByVisibleText("Orange");
    }

    public void enterAutoSuggest(String text) {
        autoSuggestInput.sendKeys(text);
        WebElement suggestion = ldriver.findElement(By.xpath("//li[contains(text(), 'India')]"));
        suggestion.click();
    }

    public void enableAndTypeText(String text) {
        enableButton.click();
        enabledTextBox.sendKeys(text);
    }

    public void hideText(String text) {
        displayedTextBox.sendKeys(text);
        hideButton.click();
    }

    public void handleAlert(String inputText) {
        nameField.sendKeys(inputText);
        alertButton.click();
        Alert alert = ldriver.switchTo().alert();
        System.out.println("Alert Text: " + alert.getText());
        alert.accept();
    }

    public void mouseHoverAndClickTop() {
        Actions actions = new Actions(ldriver);
        actions.moveToElement(mouseHoverElement).perform();
        topOption.click();
    }

    public void openAndCloseTab() {
        openTabButton.click();
        ArrayList<String> tabs = new ArrayList<>(ldriver.getWindowHandles());
        ldriver.switchTo().window(tabs.get(1)); // Switch to new tab
        System.out.println("Switched to new tab: " + ldriver.getCurrentUrl());
        ldriver.close(); // Close new tab
        ldriver.switchTo().window(tabs.get(0)); // Switch back to original tab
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

