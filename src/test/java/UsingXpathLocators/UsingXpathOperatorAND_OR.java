package UsingXpathLocators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class UsingXpathOperatorAND_OR {

	public static void main(String[] args) throws InterruptedException {
//		Launch the Browser
		WebDriver driver= new EdgeDriver();
		
//		Maximum the driver
		driver.manage().window().maximize();
//	Navigate to an	Application
		driver.get("https://www.facebook.com/");
		Thread.sleep(3000);
		
//		identify the username and pass text field by using[And_operator]
		driver.findElement(By.xpath("//input[@dir='ltr' and @type='text']")).sendKeys("Bhaskara");
		
//		identify the password and pass text field by using[or_operator]
		driver.findElement(By.xpath("//input[@type='password' or @name='pass']")).sendKeys("Bhaskara123");
		Thread.sleep(3000);
//		identify the login button and click on it
		driver.findElement(By.xpath("//span[contains(@class,'x1lliihq') and text()='Log in']")).click();
		Thread.sleep(3000);
				
//				close the browser
				driver.quit();
		
	}

}
