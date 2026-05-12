package UsingXpathLocators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class using_XpathFuntions {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
//		launch the bowser
		WebDriver driver=new EdgeDriver();
		
//		maiximize the window
		
		driver.manage().window().maximize();
//		navigate to an application
		driver.get("https://www.flipkart.com/");
		Thread.sleep(3000);
//		close the X icon
		driver.findElement(By.xpath("//span[text()='✕']")).click();
		
	//		identify the search text field and pass the text
		driver.findElement(By.xpath("//input[starts-with(@placeholder,'Search')]")).sendKeys("bags");
		Thread.sleep(3000);
//		identifyt the search icond and click on it
//		handling svg tags
		driver.findElement(By.xpath("//*[name()='svg'][@width='24']")).click();
//		close the browser
		driver.quit();

		
		
		
	}

}
