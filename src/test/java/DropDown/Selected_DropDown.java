package DropDown;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.opentelemetry.exporter.logging.SystemOutLogRecordExporter;

public class Selected_DropDown {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new EdgeDriver();

		driver.manage().window().maximize();

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://www.hyrtutorials.com/p/frames-practice.html");

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
//		swith to frame 1
		driver.switchTo().frame("frm1");

		WebElement dropdown = driver.findElement(By.id("selectnav1"));
		Select se = new Select(dropdown);

		if (se.isMultiple()) {
			List<WebElement> list = se.getAllSelectedOptions();
			for (WebElement li : list) {
				System.out.println(li.getText());
			}

		} else {

			se.selectByVisibleText("-- TestNG");
			WebElement first = se.getFirstSelectedOption();
			System.out.println(first.getText());
			Thread.sleep(3000);
			
//			se.selectByVisibleText("-- Automation Testing");
//			WebElement second = se.getFirstSelectedOption();
//			System.out.println(second.getText());
//			
			
			
		}

		driver.quit();
	}

}
