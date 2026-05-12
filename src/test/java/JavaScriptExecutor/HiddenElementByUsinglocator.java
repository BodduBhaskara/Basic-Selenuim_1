package JavaScriptExecutor;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class HiddenElementByUsinglocator {
	
	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new EdgeDriver();

		driver.manage().window().maximize();

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		driver.get("https://www.facebook.com/reg/?entry_point=login&next=");

		driver.findElement(By.xpath("//span[text()='Select your gender']/../../../..")).click();
		
		driver.findElement(By.xpath("//div[text()='Custom']")).click();

		WebElement hiddelement = driver.findElement(By.xpath("//label[text()='Gender (optional)']/../input"));
		
		hiddelement.click();
		
		JavascriptExecutor js = (JavascriptExecutor) driver;

		js.executeScript("arguments[0].value='spider 123456879';", hiddelement);

	}

}
