package UsingXpathLocators;

import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class UsingIndependentandDependent {

	public static void main(String[] args) throws InterruptedException {
		//launch the browser
		WebDriver driver=new EdgeDriver();
//		maximum the window
		driver.manage().window().maximize();
//		navigate to an application
		driver.get("https://www.amazon.in/");
		Thread.sleep(3000);
//		find the search path and enter the text field
		driver.findElement(By.id("twotabsearchtextbox")).sendKeys("asus vivo book 15");
		Thread.sleep(3000);
//		identifty the search icon and click on it
		
		driver.findElement(By.id("nav-search-submit-button")).click();
		Thread.sleep(3000);
//		identify the price details and using forword traversing and backward traversing

		WebElement price=driver.findElement(By.xpath("//span[contains(text(),'Vivobook 15, Smartchoice,Intel')]/../../../../div[contains(@class,'puisg-row puis-desktop-list-row')]/div/div/div/div/div/a/span/span/span[@class='a-price-whole']"));
		Thread.sleep(3000);
	System.out.println(price.getText());
//	close the browser
	driver.quit();
	
	
	
	
	}
	

}
