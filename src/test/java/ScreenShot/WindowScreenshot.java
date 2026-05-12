package ScreenShot;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.google.common.io.Files;

public class WindowScreenshot {

	public static void main(String[] args) throws IOException {

		WebDriver driver = new EdgeDriver();

		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

		driver.get("https://www.amazon.in/");
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

		wait.until(ExpectedConditions.titleContains(
				"Online Shopping site in India: Shop Online for Mobiles, Books, Watches, Shoes and More - Amazon.in"));

//		take Screen shot webriver refrence
		TakesScreenshot ts = (TakesScreenshot) driver;
//		call the SS Method
		File src = ts.getScreenshotAs(OutputType.FILE);
//		create a new file for loaction
		File dest = new File("./screenshot/screenshot.png");
//		copy the scr and store in dest

		FileUtils.copyFile(src, dest);

		driver.quit();

	}

}
