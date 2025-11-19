package PageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPom {


	WebDriver ldriver;

	public LoginPom(WebDriver rdriver) {
		ldriver = rdriver;
		PageFactory.initElements(rdriver,this);
	}
	
	
	
	@FindBy(id = "email")
	WebElement Email;

	@FindBy(id="login-password")
	WebElement password;

	@FindBy(id= "login")
	WebElement LoginBtn;
	
	@FindBy(xpath="//*[@id=\"navbar-inverse-collapse\"]/div/div/a")
	WebElement SigInBtn;

	
	
   public void clickOnSignButton() {
		SigInBtn.click();

	}	
   
   public void  enterEmail() {
		
		Email.sendKeys("dhanojkumarsingh9@gmail.com");
	}

	public void   enterPassword() {
		password.sendKeys("abc@123");
	}

	public void clickOnLoginButton() {
		LoginBtn.click();

	}
	

}

