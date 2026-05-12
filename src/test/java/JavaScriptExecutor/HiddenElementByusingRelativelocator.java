package JavaScriptExecutor;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.locators.RelativeLocator;

public class HiddenElementByusingRelativelocator {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();

		driver.manage().window().maximize();

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://www.facebook.com/reg/?entry_point=login&next=");

		driver.findElement(By.id("_R_mad6p4jikacppb6amH2_")).click();

		driver.findElement(By.xpath("//div[text()='Custom']")).click();
		WebElement ref = driver.findElement(By.xpath("//span[text()='Your pronoun is visible to everyone']"));

		WebElement hiddelement = driver.findElement(RelativeLocator.with(By.tagName("input")).below(ref));
		hiddelement.click();
		JavascriptExecutor js = (JavascriptExecutor) driver;

		js.executeScript("arguments[0].value= 'spider 123456879'; ", hiddelement);

	}

}
