package Syncgronizatoin;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class Implicity_wait {

	public static void main(String[] args) throws InterruptedException {
//		launch browser
		WebDriver driver=new EdgeDriver();
		
//		maximize the browser
		
		driver.manage().window().maximize();
//		implicit wait 
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
//		navigate to an application
		
		driver.get("https://www.shoppersstack.com/");
		
		WebElement ele=driver.findElement(By.id("loginBtn"));
		ele.click();
		Thread.sleep(3000);
		driver.quit();
	


	}

}
