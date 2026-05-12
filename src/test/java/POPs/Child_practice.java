package POPs;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriver.Window;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.edge.EdgeDriver;

public class Child_practice {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new EdgeDriver();

		driver.manage().window().maximize();

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://www.hyrtutorials.com/p/window-handles-practice.html");

		String p = driver.getWindowHandle();

//		child window
		driver.findElement(By.id("newWindowBtn")).click();

		Set<String> c = driver.getWindowHandles();

		for (String s : c) {
			driver.switchTo().window(s);

			WebElement cprint = driver.findElement(By.xpath("//h1[@itemprop='name']"));

			System.out.println(cprint.getText());
			Thread.sleep(3000);
		}

		Thread.sleep(3000);

		driver.switchTo().window(p);
//			new tab
		driver.findElement(By.id("newTabBtn")).click();

		Thread.sleep(3000);

		Set<String> c1 = driver.getWindowHandles();

		for (String s1 : c1) {
			driver.switchTo().window(s1);

		}
		Thread.sleep(3000);
		
		
//		driver.findElement(By.xpath("//div[text()='Close']"));
				
		
		Thread.sleep(3000);
		driver.findElement(By.id("alertBox")).click();
		Thread.sleep(3000);
		Alert al = driver.switchTo().alert();

		System.out.println(al.getText());

	}

}
