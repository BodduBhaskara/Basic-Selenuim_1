package POM_FB;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class FBLoginPage {
//	Declare
	@FindBy(xpath="//span[text()='Log in to Facebook']")
	private WebElement header;
	
	@FindBy(name="email")
	private WebElement emailTf;
	@FindBy(name="pass")
	private WebElement pswdTf;
	@FindBy(xpath="//span[text()='Log in']")
	private WebElement loginbtn;
	@FindBy(xpath="//span[text()='Forgotten password?']")
	private WebElement forgotpassword;
	
//	initializating
	public FBLoginPage(WebDriver driver) {
		PageFactory.initElements(driver,this);
		
	} 
//	utilize

	public WebElement getHeader() {
		return header;
	}

	public WebElement getEmailTf() {
		return emailTf;
	}

	public WebElement getPswdTf() {
		return pswdTf;
	}

	public WebElement getLoginbtn() {
		return loginbtn;
	}

	public WebElement getForgotpassword() {
		return forgotpassword;
	}
	

}
