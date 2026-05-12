package POMUtilities;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class QSpiders_Demo1 {
//	declare
	
	@FindBy(xpath="//p[text()='UI Testing Concepts']")
	private WebElement UITesting;
	
	@FindBy(xpath="//h1[text()='Register']")
	private WebElement Header;
	
	@FindBy(name="name")
	private WebElement LoginName;
	@FindBy(name="email")
	private WebElement EmailId; 
	@FindBy(id="password")
	private WebElement Password;
	
//	initlizer by using constructor 
	
	public QSpiders_Demo1(WebDriver driver) { 
		
		PageFactory.initElements(driver,this);
		
	}
//	Utilizer

	public String getHeader() {
		 return Header.getText();
	}

	public void getLoginName(String url) {
		 LoginName.sendKeys(url);
	}

	public void getEmailId(String email) {
		 EmailId.sendKeys(email);
	}

	public void getPassword(String pass) {
		 Password.sendKeys(pass);
	}
	
	public void getUITesting() {
		 UITesting.click();;
	}
	
//	Business logic
	public void login (String login,String mail,String password ) {
		 LoginName.sendKeys(login);
		 EmailId.sendKeys(mail);
		 Password.sendKeys(password);

	}
	
	
}



