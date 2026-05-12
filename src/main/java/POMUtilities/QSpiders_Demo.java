package POMUtilities;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class QSpiders_Demo {

//	declare

	@FindBy(xpath = "//p[text()='UI Testing Concepts']")
	private WebElement UITesting;

	@FindBy(xpath = "//h1[text()='Register']")
	private WebElement Header;

	@FindBy(id = "name")
	private WebElement loginName;
	@FindBy(name = "email")
	private WebElement EmailId;
	@FindBy(id = "password")
	private WebElement Password;

//	initlizer by using constructor 

	public QSpiders_Demo(WebDriver driver) {

		PageFactory.initElements(driver, this);

	}
//	Utilizer

	public WebElement getHeader() {
		return Header;
	}

	public WebElement getLoginName() {
		return loginName;
	}

	public WebElement getEmailId() {
		return EmailId;
	}

	public WebElement getPassword() {
		return Password;
	}

	public WebElement getUITesting() {
		return UITesting;
	}

}
