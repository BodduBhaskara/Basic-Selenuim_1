package Pom_DemoShop;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Demo_Web_shop_Action {
	//declaration
	
	@FindBy(xpath="//a[@class='ico-login']")
	private WebElement login;
	
	@FindBy(name="Email")
	private WebElement email;
	
	@FindBy(id="Password")
	private WebElement id;
	
	@FindBy(xpath="//input[@class='button-1 login-button']")
	private WebElement loginButton;
	
	
	
//initialization
	
	public Demo_Web_shop_Action(WebDriver driver) {
		PageFactory.initElements(driver,this);
	}	
	
//	utilization
	
	public void getLogin() {
		 login.click();
	}

	public void getEmail(String Email) {
		 email.sendKeys(Email);
	}

	public void getId(String pswd) {
		 id.sendKeys(pswd);
	}

	public void getEmailClear() {
		 email.clear();
	}
	public void getEmail2pass(String Email) {
		 email.sendKeys(Email);
	}
	public void getLoginButton() {
		 loginButton.click();
	}

	
}
