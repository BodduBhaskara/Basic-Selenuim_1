package Pom_DemoShop;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Demo_Web_shop_Validation {

	@FindBy(xpath = "//input[@value='Search store']")
	private WebElement searchTF;

	@FindBy(xpath = "//input[@value='Search']")
	private WebElement searchbtn;
	
	@FindBy(id="As")
	private WebElement As_checkBox;

	// initialization

	public Demo_Web_shop_Validation(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	public WebElement getSearchTF() {
		return searchTF;
	}

	public WebElement getSearchbtn() {
		return searchbtn;
	}
	
	public WebElement getAs_checkBox() {
		return As_checkBox;
	}

}
