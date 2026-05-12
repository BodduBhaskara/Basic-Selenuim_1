package Syncgronizatoin;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Explicit_wait {

	public static void main(String[] args) throws InterruptedException {
//		launch browser
		WebDriver driver=new EdgeDriver();
		
//		maximize the browser
		
		driver.manage().window().maximize();
//		implicit wait 
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
//		navigate to an application
		
		driver.get("https://www.shoppersstack.com/");
//		Explicity wait
	
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
		wait.until(ExpectedConditions.titleContains("ShoppersStack"));
//		Identify the login button
		
		WebElement login=driver.findElement(By.id("loginBtn"));
		
//		wait until element is visible on the webpage
		wait.until(ExpectedConditions.visibilityOf(login));
		
//		wait until element is clickable on the webpage
		wait.until(ExpectedConditions.elementToBeClickable(login));
		
		login.click();
		Thread.sleep(3000);
		driver.quit();
	


	}

}
