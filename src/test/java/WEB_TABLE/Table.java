package WEB_TABLE;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Table {
	public static void main(String[] args) {

		WebDriver driver = new EdgeDriver();

		driver.manage().window().maximize();

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

		driver.get("https://testautomationpractice.blogspot.com/");

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		
		wait.until(ExpectedConditions.titleContains("Automation Testing Practice"));
		System.out.println(driver.getTitle());

		driver.findElement(By.xpath("//a[@href='#'][text()='2']")).click();

		List<WebElement> row = driver.findElements(By.xpath("//table[@name='BookTable']//tr"));

		List<WebElement> column = driver.findElements(By.xpath("//table[@name='BookTable']//th"));

		for (int r = 1; r <= 1; r++) {

			for (int c = 1; c <= column.size(); c++) {
				WebElement col = driver
						.findElement(By.xpath("//table[@name='BookTable']//tr[" + r + "]/th[" + c + "]"));
				System.out.print(col.getText() + " \t");
			}

			System.out.println();
		}

		for (int r = 2; r <= row.size(); r++) {

			for (int c = 1; c <= column.size(); c++) {
				WebElement col = driver
						.findElement(By.xpath("//table[@name='BookTable']//tr[" + r + "]/td[" + c + "]"));
				System.out.print(col.getText() + "\t");
			}

			System.out.println();
		}

		driver.quit();
	}

}
