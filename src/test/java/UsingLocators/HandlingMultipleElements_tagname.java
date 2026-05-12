package UsingLocators;



import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class HandlingMultipleElements_tagname {

	public static void main(String[] args) throws InterruptedException {
//		launch the browser
		WebDriver driver= new EdgeDriver();
//		maximuze the browser
		driver.manage().window().minimize();
//		navigate to an application
		driver.get("https://www.facebook.com/");
		
		Thread.sleep(3000);
//		Identrify all the links on the webpage
		List<WebElement> links =driver.findElements(By.tagName("a")) ;
		
			for (WebElement ele:links) {
				System.out.println(ele.getText());
		}
//			close the browser
			driver.quit();
	}

}
