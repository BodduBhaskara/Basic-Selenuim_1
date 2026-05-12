package POPs;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ChildBrowser {
 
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

//	 	hover  Window Handles
		WebElement ele2 = driver.findElement(By.xpath("//a[text()='Window Handles']"));
		wait.until(ExpectedConditions.visibilityOf(ele2));
		mouse.moveToElement(ele2).perform();
		mouse.doubleClick(ele2).perform();

//	 parent window
		String parent = driver.getWindowHandle();

		driver.findElement(By.id("newWindowBtn")).click();

		Set<String> child = driver.getWindowHandles();

		for (String s : child) {
			driver.switchTo().window(s);

		}

		WebElement cprint = driver.findElement(By.xpath("//h1[@itemprop='name']"));
		System.out.println(cprint.getText());

		Thread.sleep(3000);

		driver.switchTo().window(parent);

		String pprint = driver.findElement(By.xpath("//h1[@itemprop='name']")).getText();
		System.out.println(pprint);
		
		
//		got to new tab
		driver.findElement(By.id("newTabBtn")).click();


		Set<String> c1 = driver.getWindowHandles();

		for (String s1 : c1) {
			if (!s1.equals(parent)) {
			driver.switchTo().window(s1);
			}
		}

		driver.findElement(By.id("alertBox")).click();

		Thread.sleep(3000);
		driver.quit();
	}

}
