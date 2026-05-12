package Syncgronizatoin;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.WebDriverWait;

public class FulentWait {

	public static void main(String[] args) throws InterruptedException {
//		launch browser
		WebDriver driver=new EdgeDriver();
		
//		maximize the browser
		
		driver.manage().window().maximize();
//		implicit wait 
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
//		navigate to an application
		
		driver.get("https://www.shoppersstack.com/");

		WebElement login=driver.findElement(By.id("loginBtn"));
//		fluent  wait
		FluentWait<WebDriver>wait=new FluentWait<WebDriver>(driver);
		
		wait.withTimeout(Duration.ofSeconds(10));

		wait.pollingEvery(Duration.ofSeconds(1));
		wait.ignoring(Exception.class);
		
		wait.until(ExpectedConditions.visibilityOf(login));

		login.click();
		Thread.sleep(3000);
		driver.quit();
	}
}
