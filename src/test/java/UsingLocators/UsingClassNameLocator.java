package UsingLocators;

import org.openqa.selenium.By;

import GenericUtilities.WebDriverUtilites;

public class UsingClassNameLocator {

	public static void main(String[] args) throws InterruptedException {
		WebDriverUtilites wutl=new WebDriverUtilites();
//		launch the browser
		wutl.launchTheBrowser();
		
//		maximum the window
		wutl.maximizeMethod();
		
//		launch the browser
		wutl.navigateToMethod("https://www.facebook.com/");
		
//		identifyt the username using class attribute
		wutl.driver.findElement(By.className("inputtext")).sendKeys("Bhaskara");
		
//		identifyt the password using class attribute
		wutl.driver.findElement(By.className("_9npi")).sendKeys("Bhaskara");
//	 	identify  login btn 
		wutl.driver.findElement(By.className("_4jy1")).click();
		Thread.sleep(30000);
//		close the browser
		wutl.quitMethod();
	}

}
