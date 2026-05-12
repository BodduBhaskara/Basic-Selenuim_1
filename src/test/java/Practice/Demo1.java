package Practice;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.Scanner;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class Demo1 {

	public static void main(String[] args) throws InterruptedException, IOException {
		WebDriver driver = new EdgeDriver();

		driver.manage().window().maximize();
		driver.get("https://www.flipkart.com/");

		Thread.sleep(3000);
		driver.findElement(By.xpath("//span[@class='b3wTlE']")).click();
		Scanner sc = new Scanner(System.in);
		System.out.print("Search :");
		String search = sc.next();

		driver.findElement(By.name("q")).sendKeys(search + Keys.ENTER);

		List<WebElement> list = driver.findElements(By.xpath("//div[@class='QSCKDh dLgFEE']//div[@class='jIjQ8S']"));

		TakesScreenshot ts = (TakesScreenshot) driver;

		int count = 0;
		for (WebElement li : list) {
			Thread.sleep(3000);
			if (count == 2) {

				System.out.println(li.getText());

				File src = ts.getScreenshotAs(OutputType.FILE);
				
				File dest = new File("./screenshot/FlipKart.png");
				FileUtils.copyFile(src, dest);
				Thread.sleep(3000);
			}

			count++;

		}

		

		driver.quit();

	}

}
