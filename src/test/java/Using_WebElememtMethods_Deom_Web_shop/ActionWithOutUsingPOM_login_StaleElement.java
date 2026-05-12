package Using_WebElememtMethods_Deom_Web_shop;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class ActionWithOutUsingPOM_login_StaleElement {

	public static void main(String[] args) throws InterruptedException {

//		launch the browser
		WebDriver driver = new EdgeDriver();

		driver.manage().window().maximize();
//navigate to an application
		driver.get("https://demowebshop.tricentis.com/");
//click on login button
		WebElement ele = driver.findElement(By.xpath("//a[@class='ico-login']"));

		ele.click();
//		stale element exception	
//	ele.findElement(By.name("Email")).sendKeys("java");
		
//		driver.findElement() → searches entire page

//     element.findElement() → searches inside that element only
//		
//		for satle Element we can Use this 
//		driver.findElement(By.name("Email")).sendKeys("java");

//other page is open  and pass the login text field
		WebElement ele2 = driver.findElement(By.name("Email"));

		ele2.sendKeys("java");

//		not getting
//		ele2.findElement(By.name("Password"));
		Thread.sleep(3000);

//		pass the password text field
		ele2.findElement(By.xpath("//input[@class='password']")).sendKeys("1224");

		Thread.sleep(3000);

//		clear the login text field
		ele2.clear();

		Thread.sleep(3000);
//		pass the login text field
		ele2.sendKeys("Seleneum");
		Thread.sleep(3000);

		driver.quit();

	}

}
