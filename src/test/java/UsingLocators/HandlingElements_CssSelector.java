package UsingLocators;

import org.openqa.selenium.By;

import GenericUtilities.WebDriverUtilites;

public class HandlingElements_CssSelector {

	public static void main(String[] args) throws InterruptedException {
		WebDriverUtilites wutil=new WebDriverUtilites();
//		launch the browser
		wutil.launchTheBrowser();
//		maximize the window
		
		wutil.maximizeMethod();
//		naviagte to an application
		wutil.getMethod("https://www.facebook.com/");
		Thread.sleep(3000);
//		identifyt the username
		wutil.driver.findElement(By.cssSelector("input[data-testid='royal-email']")).sendKeys("Bhaskara");
//			identifyt the pasword
		wutil.driver.findElement(By.cssSelector("input[data-testid='royal-pass']")).sendKeys("Bhaskara123");
		Thread.sleep(3000);
//		identify the login button and click on it
		wutil.driver.findElement(By.cssSelector("button[data-testid='royal-login-button']")).click();
		Thread.sleep(3000);
//	close the browser
		wutil.quitMethod();
	}

}
