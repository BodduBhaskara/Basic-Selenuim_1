package Relative_locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.locators.RelativeLocator;

public class FB_Above_Below_ToRightof {
	public static void main(String[] args) throws InterruptedException {
//		launch the browser
		WebDriver driver=new EdgeDriver();
//		maimize
		driver.manage().window().maximize();
//		navigate to an application
		driver.get("https://www.facebook.com/");
		
//		identifty the password tf
		WebElement pswd=driver.findElement(By.name("pass"));
		
//		identifty the username TF and Pss the text in it
		
		WebElement un=driver.findElement(RelativeLocator.with(By.tagName("input")).above(pswd));
		
		un.sendKeys("java");
		pswd.sendKeys("1234");
//		identify the login button
		driver.findElement(RelativeLocator.with(By.tagName("span")).below(un)).click();
		
		Thread.sleep(3000);
		
//	 quit the browser
		driver.quit();
		
		
		
		
	}

}
