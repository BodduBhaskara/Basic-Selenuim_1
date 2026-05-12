package Syncgronizatoin;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Example {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new EdgeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://www.facebook.com/");

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		wait.until(ExpectedConditions.titleContains("Facebook"));

		driver.findElement(By.name("email")).sendKeys("Java");

		driver.navigate().refresh();

		WebElement ele = driver.findElement(By.name("email"));

		// extra sleep i was writen
		wait.until(ExpectedConditions.visibilityOf(ele));

		ele.sendKeys("Selenuim");

		driver.findElement(By.name("pass")).sendKeys("@123");
//		ele = driver.findElement(By.xpath("//span[text()='Log in']"));
// clickable one type by using locator 
//		wait.until(ExpectedConditions.elementToBeClickable(driver.findElement(By.xpath("//span[text()='Log in']")))).click();
		
		
// clickable using webelement
		WebElement ele2 =driver.findElement(By.xpath("//span[text()='Log in']"));
		
		wait.until(ExpectedConditions.elementToBeClickable(ele2));
		ele2.click();
		Thread.sleep(3000);
		driver.quit();

	}

}
