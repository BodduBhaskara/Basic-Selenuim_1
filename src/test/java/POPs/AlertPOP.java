package POPs;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class AlertPOP {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new EdgeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

		driver.get("https://the-internet.herokuapp.com/javascript_alerts");

//js alert		
		driver.findElement(By.xpath("//button[text()='Click for JS Alert']")).click();

		Alert al = driver.switchTo().alert();
		Thread.sleep(3000);

		al.accept();

//	js confirm	
		driver.findElement(By.xpath("//button[text()='Click for JS Confirm']")).click();

		al = driver.switchTo().alert();
		Thread.sleep(3000);
		System.out.println(al.getText());
		al.accept();

//		js promt
		driver.findElement(By.xpath("//button[text()='Click for JS Prompt']")).click();

		al = driver.switchTo().alert();
		Thread.sleep(3000);
		System.out.println(al.getText());
		al.sendKeys("java");
		Thread.sleep(3000);
		al.accept();
		Thread.sleep(3000);
		driver.quit();
	}

}
