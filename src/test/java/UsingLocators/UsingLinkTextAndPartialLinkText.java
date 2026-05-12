package UsingLocators;

import org.openqa.selenium.By;
import org.openqa.selenium.edge.EdgeDriver;

public class UsingLinkTextAndPartialLinkText {

	public static void main(String[] args) throws InterruptedException {
//		launch the browser
		EdgeDriver driver = new EdgeDriver();
//		maximize the window
		driver.manage().window().maximize();
//		naviate the to an appln
		driver.navigate().to("https://www.facebook.com/");
		Thread.sleep(3000);
//		identifty the forgot password link and click on it
		driver.findElement(By.linkText("Forgotten password?")).click();
		
//		identifty the forgot account link and click on it
		driver.findElement(By.partialLinkText("account")).click();
		Thread.sleep(3000);
//		quit the browser
		driver.quit();
	}

}
