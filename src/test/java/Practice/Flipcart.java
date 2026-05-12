package Practice;

import java.awt.RenderingHints.Key;
import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.List;
import java.util.Set;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.edge.EdgeDriver;

public class Flipcart {

	public static void main(String[] args) throws InterruptedException, IOException {
		WebDriver driver = new EdgeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

		driver.get("https://www.flipkart.com/");
		driver.findElement(By.className("b3wTlE")).click();
		WebElement ele = driver.findElement(By.name("q"));
		ele.sendKeys("mobile");

		List<WebElement> list = driver.findElements(By.xpath("//li[@class=\"Swx5kP\"]/div/a/div[2]"));

		for (WebElement li : list) {
			System.out.println(li.getText());

		}
		
		Thread.sleep(3000);
//enter
		ele.sendKeys(Keys.ENTER);

		Thread.sleep(3000);
		List<WebElement> l2 = driver.findElements(By.xpath("//div[@class=\"col col-7-12\"]//div[@class=\"RG5Slk\"]"));

		int count = 0;
		for (WebElement li : l2) {
			if (count == 2) {
				li.click();
				Thread.sleep(3000);
			}

			count++;
		}
//Tab handle
		Set<String> child = driver.getWindowHandles();

		for (String s : child) {
			driver.switchTo().window(s);

		}

//	take Screen shot webriver refrence
		TakesScreenshot ts = (TakesScreenshot) driver;
//	call the SS Method
		File src = ts.getScreenshotAs(OutputType.FILE);
//	create a new file for loaction
		File dest = new File("./screenshot/mobile.png");
//	copy the scr and store in dest
//
		FileUtils.copyFile(src, dest);
//	
		Thread.sleep(3000);
//
		driver.quit();

	}

}
