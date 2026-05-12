package Using_WebElememtMethods_Deom_Web_shop;

import org.openqa.selenium.WebElement;

import GenericUtilities.WebDriverUtilites;
import Pom_DemoShop.Demo_Web_shop_Action;


public class Action {

	public static void main(String[] args) throws InterruptedException {
		WebDriverUtilites wutil=new WebDriverUtilites();
		
		wutil.launchTheBrowser();
		
		wutil.maximizeMethod();
		wutil.getMethod("https://demowebshop.tricentis.com/");
		Thread.sleep(3000);
		
		Demo_Web_shop_Action demo=new Demo_Web_shop_Action(wutil.driver);
		demo.getLogin();
		Thread.sleep(3000);
		demo.getEmail("java");
		Thread.sleep(3000);
		demo.getId("1233");
		Thread.sleep(3000);
		demo.getEmailClear();
		Thread.sleep(3000);
		demo.getEmail2pass("Selenuim");
		
		
		Thread.sleep(3000);
		
		wutil.quitMethod();
		
	}

}
