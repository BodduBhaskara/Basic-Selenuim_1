package UsingXpathLocators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class UsingXpathBy_Contains {

	public static void main(String[] args) throws InterruptedException {
//		launch the browser
		WebDriver driver= new EdgeDriver();
//		maximize the browsers 
		driver.manage().window().maximize();
//		navigate to application
		driver.get("https://www.facebook.com/");
//		Enter the text field and pass the 
//		by using XpathContains _ using Attribute
		driver.findElement(By.xpath("//input[contains(@autocomplete,'webauthn')]")).sendKeys("Bhaskara");
//			Enter the password field and pass the 
//		by using XpathContains _ using Attribute
		driver.findElement(By.xpath("//input[contains(@data-testid,'pass')]")).sendKeys("Bhaskara123");
		
		Thread.sleep(3000);
//		Enter the login button field and click on it
//	by using XpathContains _ using Text
		driver.findElement(By.xpath("//button[contains(text(),'in')]")).click();
		Thread.sleep(3000);
//		close the browser
		driver.quit();
	}

}
