package Using_WebElememtMethods_Deom_Web_shop;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.Rectangle;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

import GenericUtilities.WebDriverUtilites;
import Pom_DemoShop.Demo_Web_shop_Getter;

public class Getter {

	public static void main(String[] args) throws InterruptedException {
//		launch browser
		WebDriver driver=new EdgeDriver();
		
//		maximize the browser
		
		driver.manage().window().maximize();
//		navigate to an application
		
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(3000);
		
		Demo_Web_shop_Getter dwsg=new Demo_Web_shop_Getter(driver);
		
		WebElement login=dwsg.getLogin();
		
		String text=login.getText();
		
//		get text field
		System.out.println("Text :"+text);
		
//		get Attribute value

		
		String att=login.getAttribute("class");
		
		System.out.println("Attribute value :"+att);
		
//		get tage name
		String tag=login.getTagName();
		
		System.out.println("Tage name :"+tag);
		
//		get size
		Dimension size=login.getSize();
		
		System.out.println("Dimension :"+size);
		
//		get loation
		
		Point p=login.getLocation();
		System.out.println("Loaction "+p);
		
//		get Size and location
		Rectangle rec=login.getRect();
		
		System.out.println("x :"+rec.getX()+""+" y : "+ rec.getY());
		
		System.out.println("width :"+rec.getWidth()+""+" Height "+ rec.getHeight());
		
//		cssvalue 
		String css=login.getCssValue("color");
		System.out.println("colour :" +css);
		
//		close the bowser
		driver.quit();

	}

}
