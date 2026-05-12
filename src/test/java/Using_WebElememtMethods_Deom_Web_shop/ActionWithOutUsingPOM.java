package Using_WebElememtMethods_Deom_Web_shop;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class ActionWithOutUsingPOM {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new EdgeDriver();

		driver.manage().window().maximize();

		driver.get("https://demowebshop.tricentis.com/");

		WebElement ele = driver.findElement(By.xpath("//input[@value='Search store']"));
		ele.sendKeys("toy");

		ele.findElement(By.xpath("//input[@type='submit']")).submit();

		Thread.sleep(3000);

		WebElement ele2 = driver.findElement(By.xpath("//input[@name='Q']"));

		ele2.clear();

		Thread.sleep(3000);

		ele2.sendKeys("toy");
		Thread.sleep(3000);

		ele2.findElement(By.xpath("//input[@type='submit']")).submit();
		driver.quit();
	}

}
