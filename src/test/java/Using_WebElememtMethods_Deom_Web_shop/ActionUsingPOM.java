package Using_WebElememtMethods_Deom_Web_shop;

import GenericUtilities.WebDriverUtilites;
import Pom_DemoShop.Demo_Web_shop_Action_search;

public class ActionUsingPOM {

	public static void main(String[] args) throws InterruptedException {
		WebDriverUtilites wutil=new WebDriverUtilites();
//		launch the browser
		wutil.launchTheBrowser();
		
//		maximize the browser
		wutil.maximizeMethod();
		
//		navigate to an application
		wutil.getMethod("https://demowebshop.tricentis.com/");
		
//		
		Demo_Web_shop_Action_search demo=new Demo_Web_shop_Action_search(wutil.driver);
		
		
		demo.getSearchTF().sendKeys("Toy");
		
		Thread.sleep(3000);
		
		demo.getSearchTF().clear();
		
		Thread.sleep(3000);
		
		demo.getSearchTF().sendKeys("ToyStory2");
		
		Thread.sleep(3000);
		
		demo.getSearchbtn().click();
		
		Thread.sleep(3000);
		
		demo.getAs_checkBox().click();
		
		Thread.sleep(3000);
		
		wutil.quitMethod();
		
		
	}

}
