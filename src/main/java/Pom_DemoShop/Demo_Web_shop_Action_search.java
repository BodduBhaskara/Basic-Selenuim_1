package Pom_DemoShop;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Demo_Web_shop_Action_search {
	
//	Declare
	@FindBy(id="small-searchterms")
	private WebElement searchTF;
	
	@FindBy(xpath="//input[@class='button-1 search-box-button']")
	private WebElement searchbtn;
	
	@FindBy(id="As")
	private WebElement As_checkBox;
	
	
//	Initialize
	
	public Demo_Web_shop_Action_search(WebDriver driver) {
		PageFactory.initElements(driver,this);
	}

	//utilize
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
