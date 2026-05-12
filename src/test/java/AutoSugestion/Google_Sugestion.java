package AutoSugestion;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.opentelemetry.exporter.logging.SystemOutLogRecordExporter;

public class Google_Sugestion {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new EdgeDriver();
		driver.manage().window().maximize();

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

		driver.get("https://www.google.com/");

		driver.findElement(By.name("q")).sendKeys("laptop");

		List<WebElement> list = driver.findElements(By.xpath("//ul[@jsname='bw4e9b']/li"));

		Thread.sleep(2000);
		
		for (WebElement li:list) {
			System.out.println(li.getText());
			
		}
		
		for (WebElement lis:list) {
			if(lis.getText().contains("bag")) {
				lis.click();
				Thread.sleep(3000);
				break;
			}
		}
		
		driver.quit();
		
		
	}
}