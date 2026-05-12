package UsingXpathLocators;

import org.openqa.selenium.By;

import GenericUtilities.WebDriverUtilites;

public class UsingAttibutes_Text {

	public static void main(String[] args) throws InterruptedException {
		WebDriverUtilites wutil = new WebDriverUtilites();
//		launch the browser
		wutil.launchTheBrowser();
//		maximize the window

		wutil.maximizeMethod();
//		naviagte to an application
		wutil.getMethod("https://demoapps.qspiders.com/ui?scenario=1");
		Thread.sleep(3000);

//identify name Tf and pass the text by using attributes
		wutil.driver.findElement(By.xpath("//input[@placeholder='Enter your name']")).sendKeys("Bhaskara");

//	identify email ID Tf and pass the text by using attributes	
		wutil.driver.findElement(By.xpath("//input[@placeholder='Enter Your Email']")).sendKeys("Bhaskara123@123");

////	identify password ID Tf and pass the text by using attributes	
		wutil.driver.findElement(By.xpath("//input[@placeholder='Enter your password']")).sendKeys("Bhaskara123");
		Thread.sleep(3000);
//identify the register btn and click on it by using text namex 
		wutil.driver.findElement(By.xpath("//button[text()='Register']")).click();
		Thread.sleep(3000);
//close the browser;
		wutil.quitMethod();
	}

}
