package Using_WebElememtMethods_Deom_Web_shop;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

import Pom_DemoShop.Demo_Web_shop_Validation;

public class Validation {

	public static void main(String[] args) throws InterruptedException {
		
//		launch the browser
		WebDriver driver = new EdgeDriver();
//		maximize the browser
		driver.manage().window().maximize();
//		navigate to an application
		driver.get("https://demowebshop.tricentis.com/");

		Demo_Web_shop_Validation demo = new Demo_Web_shop_Validation(driver);
		
//Text field is displayed enter valve
		WebElement ele = demo.getSearchTF();
		if (ele.isDisplayed()) {
			demo.getSearchTF().sendKeys("java");
			System.out.println("java is entred in the text field");
		} else {
			System.out.println("Search contain is n   ot displayed");
		}
		Thread.sleep(3000);
		
//search button  is enabled or disabled then enter the button
		
		ele = demo.getSearchbtn();

		if (ele.isEnabled()) {
			demo.getSearchbtn().click();
			System.out.println("Search button is clicked");
		} else {
			System.out.println("Search button is not enabled");
		}
		
		Thread.sleep(3000);
		
//  check box is selected or not 
		
		WebElement checkbox = demo.getAs_checkBox();

		checkbox.click();
		Thread.sleep(3000);
		
		if (checkbox.isSelected()) {
			System.out.println("check box is clicked");
		} else {
			System.out.println("Check box is not selected");
		}

		driver.quit();
	}

}
