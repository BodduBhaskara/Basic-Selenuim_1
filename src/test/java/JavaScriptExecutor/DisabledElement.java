package JavaScriptExecutor;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DisabledElement {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();

		driver.manage().window().maximize();

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://www.oracle.com/java/technologies/javase-jdk23-doc-downloads.html");

		driver.findElement(By.linkText("jdk-23.0.2_doc-all.zip")).click();
		
//		identify the disable Element
		
		WebElement disabledElement = driver.findElement(By.linkText("Download jdk-23.0.2_doc-all.zip"));
//		by using js u can click the hidden element
		JavascriptExecutor js = (JavascriptExecutor) driver;

		js.executeScript("arguments[0].click()", disabledElement);

		Thread.sleep(4000);

	}

}
