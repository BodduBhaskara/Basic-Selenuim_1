package Syncgronizatoin;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class StopperStack {

	public static void main(String[] args) throws InterruptedException {
//		launch browser
		WebDriver driver=new EdgeDriver();
		
//		maximize the browser
		
		driver.manage().window().maximize();
//		navigate to an application
		
		driver.get("https://www.shoppersstack.com/");
		Thread.sleep(3000);
		WebElement ele=driver.findElement(By.id("loginBtn"));
		ele.click();
		Thread.sleep(3000);
		driver.quit();
	}

}
