package JavaScriptExecutor;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.Point;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ScrollDown_and_SS {

	public static void main(String[] args) throws IOException, InterruptedException {
		WebDriver driver = new ChromeDriver();

		driver.manage().window().maximize();

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://www.amazon.in/");

		driver.findElement(By.id("twotabsearchtextbox")).sendKeys("asus bag");
		driver.findElement(By.id("nav-search-submit-button")).click();

		WebElement ele = driver.findElement(By.xpath("//span[contains(text(),'Asus Laptop Bag 18 Lt ')]"));
		

// create a java script reference

		JavascriptExecutor js = (JavascriptExecutor) driver;

//by using locators scroll down

		Point p = ele.getLocation();
		int x = p.getX();
		int y = p.getY();
		Thread.sleep(3000);

		js.executeScript("window.scrollBy(" + x + "," + y + ")");
//		js.executeScript("window.scrollBy(0,5000 )");
		
		//screen short
				Thread.sleep(3000);
				TakesScreenshot ts = (TakesScreenshot) driver;
				File src = ts.getScreenshotAs(OutputType.FILE);

				File dest = new File("./screenshot/screenshot.png");
				FileUtils.copyFile(src, dest);

//by using webelement scroll down

		WebElement ele2 = driver
				.findElement(By.xpath("//span[contains(text(),'Lenovo 16-inch Value Lite Backpack, Comfortable')]"));

		js.executeScript("arguments[1].scrollIntoView(true);", ele, ele2);

		Thread.sleep(3000);

		driver.quit();

	}

}
