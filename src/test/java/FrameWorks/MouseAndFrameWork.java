package FrameWorks;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class MouseAndFrameWork {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new EdgeDriver();

		driver.manage().window().maximize();

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://www.hyrtutorials.com");

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.titleContains("H Y R Tutorials - H Y R Tutorials"));

		Actions mouse = new Actions(driver);
//		hover to Selenium Practice
		WebElement ele = driver.findElement(By.xpath("//a[text()='Selenium Practice']"));
		wait.until(ExpectedConditions.visibilityOf(ele));
		mouse.moveToElement(ele).perform();
//	 	hover  frame site
		ele = driver.findElement(By.xpath("//a[text()='Frames Practice']"));
		wait.until(ExpectedConditions.visibilityOf(ele));
		mouse.moveToElement(ele).perform();
		mouse.doubleClick(ele).perform();

//		swith to frame 1
		driver.switchTo().frame("frm1");

		WebElement ele2 = driver
				.findElement(By.xpath("//h1[@class='post-title entry-title'and contains(text(),'downs')]"));

		System.out.println(ele2.getText());

//	go to main page
		driver.switchTo().defaultContent();
		WebElement ele3 = driver.findElement(By.xpath("//h1[@itemprop='name']"));
		System.out.println(ele3.getText());

//switch to frame 2

		driver.switchTo().frame("frm2");

		WebElement ele4 = driver.findElement(By.name("fName"));
		
		if (ele4.isDisplayed()) {
			ele4.sendKeys("Bhaskara");
			System.out.println("Name Text field  is  displayed ");
		} else {
			System.out.println("Name Text field is not displayed ");
		}
		Thread.sleep(3000);

		driver.quit();

	}

}
