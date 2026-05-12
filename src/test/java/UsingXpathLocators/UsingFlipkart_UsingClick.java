package UsingXpathLocators;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class UsingFlipkart_UsingClick {

	public static void main(String[] args) throws InterruptedException {
//		launch the bowser
		WebDriver driver=new EdgeDriver();
		
//		maximize the browser
		driver.manage().window().maximize();
//		navigate to an application
		driver.get("https://www.flipkart.com/");
		Thread.sleep(3000);
		
//		identify the search text field and pass the text
		driver.findElement(By.name("q")).sendKeys("ASUS Vivobook 16"+Keys.ENTER);
		
		
		
		
//		close the browser
		driver.quit();


	}

}
