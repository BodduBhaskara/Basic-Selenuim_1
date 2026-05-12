package Pom_DemoShop;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.Rectangle;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Demo_Web_shop_Getter {

//decleration

	@FindBy(xpath = "//a[@class='ico-login']")
	private WebElement login;


//initialization

	public Demo_Web_shop_Getter(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	
//	utilizastion

	public WebElement getLogin() {
		return login;
	}

}
