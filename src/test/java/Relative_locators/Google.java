package Relative_locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.locators.RelativeLocator;

public class Google {

	public static void main(String[] args) throws InterruptedException {
//		launch the browser
		WebDriver driver = new EdgeDriver();
//		maimize
		driver.manage().window().maximize();
//		navigate to an application
		driver.get("https://www.google.com/");

//		identifty the searbar tf
		WebElement bar = driver.findElement(By.id("APjFqb"));

//		identify the Google search below of search bar
		WebElement search = driver.findElement(RelativeLocator.with(By.tagName("input")));

//	identify the telugu below of search bar
		WebElement telugu = driver.findElement(RelativeLocator.with(By.linkText("తెలుగు")));

//		marathi
		driver.findElement(RelativeLocator.with(By.tagName("a")).toRightOf(telugu)).click();
		Thread.sleep(3000);
//	tulu
		WebElement telug1 = driver.findElement(RelativeLocator.with(By.linkText("తెలుగు")));
		WebElement tulu = driver.findElement(RelativeLocator.with(By.tagName("a")).toLeftOf(telug1));
		tulu.click();
		Thread.sleep(3000);

		driver.quit();

	}

}
