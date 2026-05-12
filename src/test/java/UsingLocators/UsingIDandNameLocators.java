package UsingLocators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class UsingIDandNameLocators {

	public static void main(String[] args) throws InterruptedException {
//		launch the browser
		WebDriver driver = new EdgeDriver();

//		maximize the window
		driver.manage().window().maximize();
//		navigate to an application
		driver.navigate().to("https://www.facebook.com/");
		Thread.sleep(3000);

//		identify username text field and pass the text
		driver.findElement(By.id("email")).sendKeys("Bhaskara");
//		identify password text field and pass the text
		driver.findElement(By.name("pass")).sendKeys("123456");
		Thread.sleep(3000);
//		identify login button and click on it
		driver.findElement(By.name("login")).click();
//		close the browser
		driver.quit();

	}

}
