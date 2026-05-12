package FrameWorks;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SwitchToFrame {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new EdgeDriver();

		driver.manage().window().maximize();

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://www.hyrtutorials.com/p/frames-practice.html");

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
//		swith to frame 1
		driver.switchTo().frame("frm1");

		WebElement ele = driver
				.findElement(By.xpath("//h1[@class='post-title entry-title'and contains(text(),'downs')]"));

		System.out.println(ele.getText());

//	go to main page
		driver.switchTo().defaultContent();
		WebElement ele2 = driver.findElement(By.xpath("//h1[@itemprop='name']"));
		System.out.println(ele2.getText());

//switch to frame 2

		driver.switchTo().frame("frm2");

		WebElement ele3 = driver.findElement(By.name("fName"));

		ele3.sendKeys("Bhaskara");

		driver.quit();

	}

}
